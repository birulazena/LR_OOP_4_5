package com.gihub.birulazena.lr4.export.modifier;

import com.gihub.birulazena.lr4.export.Exporter;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.security.Key;

public class CryptoDecorator extends ExporterDecorator {

    private static final String ALGORITHM = "AES";

    private static final byte[] SECRET_KEY = "MySuperSecretKey".getBytes();

    public CryptoDecorator(Exporter wrapper) {
        super(wrapper);
    }

    @Override
    public byte[] export(Object data) {
        byte[] dataToEncrypt = super.export(data);

        return encrypt(dataToEncrypt);
    }

    private byte[] encrypt(byte[] data) {
        try {
            Key key = new SecretKeySpec(SECRET_KEY, ALGORITHM);

            Cipher cipher = Cipher.getInstance(ALGORITHM);

            cipher.init(Cipher.ENCRYPT_MODE, key);

            return cipher.doFinal(data);
        } catch (Exception e) {
            throw new RuntimeException("Error encrypting data", e);
        }
    }
}

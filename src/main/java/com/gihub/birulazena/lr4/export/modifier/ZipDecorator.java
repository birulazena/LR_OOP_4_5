package com.gihub.birulazena.lr4.export.modifier;

import com.gihub.birulazena.lr4.export.Exporter;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

public class ZipDecorator extends ExporterDecorator {

    public ZipDecorator(Exporter exporter) {
        super(exporter);
    }

    @Override
    public byte[] export(Object data) {
        byte[] rawBytes = super.export(data);

        return compressToZip(rawBytes);
    }

    private byte[] compressToZip(byte[] data) {
        try (ByteArrayOutputStream baos = new ByteArrayOutputStream();
             ZipOutputStream zos = new ZipOutputStream(baos)) {

            ZipEntry entry = new ZipEntry("export_data");
            zos.putNextEntry(entry);

            zos.write(data);

            zos.closeEntry();
            zos.finish();

            return baos.toByteArray();
        } catch (IOException e) {
            throw new RuntimeException("Error compressing data to ZIP", e);
        }
    }
}

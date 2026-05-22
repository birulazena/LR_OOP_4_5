package com.gihub.birulazena.lr4.export.modifier;

import com.gihub.birulazena.lr4.export.Exporter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public abstract class ExporterDecorator implements Exporter {

    protected final Exporter wrapper;

    @Override
    public byte[] export(Object data) {
        return wrapper.export(data);
    }
}

package com.google.android.gms.internal.measurement;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
public class zzso extends FilterOutputStream {
    public zzso(OutputStream outputStream) {
        super(outputStream);
    }

    @Override
    public void write(byte[] bArr) throws IOException {
        this.out.write(bArr);
    }

    @Override
    public void write(byte[] bArr, int i, int i2) throws IOException {
        this.out.write(bArr, i, i2);
    }
}

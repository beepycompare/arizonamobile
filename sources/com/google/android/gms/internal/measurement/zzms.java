package com.google.android.gms.internal.measurement;

import androidx.collection.SieveCacheKt;
import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;
final class zzms extends InputStream {
    final zzacv zza;

    zzms(zzmu zzmuVar, zzacv zzacvVar) {
        this.zza = zzacvVar;
        Objects.requireNonNull(zzmuVar);
    }

    @Override
    public final int read() throws IOException {
        byte[] bArr = new byte[1];
        if (this.zza.zzK(bArr, 0, 1) == -1) {
            return -1;
        }
        return bArr[0];
    }

    @Override
    public final long skip(long j) throws IOException {
        if (j <= 0) {
            return 0L;
        }
        int i = j > SieveCacheKt.NodeLinkMask ? Integer.MAX_VALUE : (int) j;
        this.zza.zzL(i);
        return i;
    }

    @Override
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        return this.zza.zzK(bArr, i, i2);
    }
}

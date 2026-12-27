package com.google.android.gms.internal.measurement;

import androidx.concurrent.futures.AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
final class zzok implements Comparable {
    private static final AtomicReferenceFieldUpdater zzc = AtomicReferenceFieldUpdater.newUpdater(zzok.class, Object.class, "zzb");
    private final String zza;
    private volatile Object zzb;

    zzok(String str, byte[] bArr, byte[] bArr2) {
        this.zza = str;
        this.zzb = bArr;
    }

    @Override
    public final int compareTo(Object obj) {
        return this.zza.compareTo((String) obj);
    }

    final String zza() {
        return this.zza;
    }

    final void zzb(byte[] bArr, boolean z) {
        Object obj;
        byte[][] bArr2;
        int i = 0;
        do {
            obj = this.zzb;
            if (obj instanceof byte[]) {
                byte[] bArr3 = (byte[]) obj;
                if (Arrays.equals(bArr, bArr3)) {
                    return;
                }
                i = 1;
                bArr2 = new byte[][]{bArr3, bArr};
            } else {
                byte[][] bArr4 = (byte[][]) obj;
                while (true) {
                    int length = bArr4.length;
                    if (i < length) {
                        if (Arrays.equals(bArr, bArr4[i])) {
                            return;
                        }
                        i++;
                    } else {
                        bArr2 = (byte[][]) Arrays.copyOf(bArr4, length + 1);
                        bArr2[length] = bArr;
                        break;
                    }
                }
            }
        } while (!AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.m(zzc, this, obj, bArr2));
    }
}

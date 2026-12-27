package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.io.InputStream;
public final class zzst implements zzrt {
    private zzst() {
    }

    public static zzst zzb() {
        return new zzst();
    }

    public static final InputStream zzc(zzrs zzrsVar) throws IOException {
        return (InputStream) zzrsVar.zzc(zzrsVar.zza().zzd(zzrsVar.zzb())).get(0);
    }

    @Override
    public final Object zza(zzrs zzrsVar) throws IOException {
        return zzc(zzrsVar);
    }
}

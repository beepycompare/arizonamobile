package com.google.android.play.core.splitinstall;

import com.google.android.play.core.splitinstall.internal.zzcb;
import java.io.File;
public final class zzae implements zzcb {
    private final zzcb zza;

    public zzae(zzcb zzcbVar) {
        this.zza = zzcbVar;
    }

    @Override
    public final Object zza() {
        File file = (File) this.zza.zza();
        if (file == null) {
            return null;
        }
        return com.google.android.play.core.splitinstall.testing.zzaa.zza(file);
    }
}

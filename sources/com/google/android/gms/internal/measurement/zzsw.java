package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.io.OutputStream;
import java.util.List;
public final class zzsw implements zzrt {
    private zzro[] zza;

    private zzsw() {
    }

    public static zzsw zzb() {
        return new zzsw();
    }

    @Override
    public final Object zza(zzrs zzrsVar) throws IOException {
        List zzd = zzrsVar.zzd(zzrsVar.zza().zzj(zzrsVar.zzb()));
        zzro[] zzroVarArr = this.zza;
        if (zzroVarArr != null) {
            zzroVarArr[0].zza(zzd);
        }
        return (OutputStream) zzd.get(0);
    }

    public final zzsw zzc(zzro... zzroVarArr) {
        this.zza = zzroVarArr;
        return this;
    }
}

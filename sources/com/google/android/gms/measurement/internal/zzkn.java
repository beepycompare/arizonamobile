package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.Objects;
final class zzkn implements zzpo {
    final zzlj zza;

    zzkn(zzlj zzljVar) {
        Objects.requireNonNull(zzljVar);
        this.zza = zzljVar;
    }

    @Override
    public final void zza(String str, String str2, Bundle bundle) {
        boolean isEmpty = TextUtils.isEmpty(str);
        zzlj zzljVar = this.zza;
        if (!isEmpty) {
            zzljVar.zzH("auto", "_err", bundle, str);
        } else {
            zzljVar.zzA("auto", "_err", bundle);
        }
    }
}

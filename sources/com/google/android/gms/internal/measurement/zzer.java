package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Objects;
final class zzer extends zzeo {
    final Bundle zza;
    final Activity zzb;
    final zzey zzc;

    zzer(zzey zzeyVar, Bundle bundle, Activity activity) {
        super(zzeyVar.zza, true);
        this.zza = bundle;
        this.zzb = activity;
        Objects.requireNonNull(zzeyVar);
        this.zzc = zzeyVar;
    }

    @Override
    final void zza() throws RemoteException {
        Bundle bundle;
        Bundle bundle2 = this.zza;
        if (bundle2 != null) {
            bundle = new Bundle();
            if (bundle2.containsKey("com.google.app_measurement.screen_service")) {
                Object obj = bundle2.get("com.google.app_measurement.screen_service");
                if (obj instanceof Bundle) {
                    bundle.putBundle("com.google.app_measurement.screen_service", (Bundle) obj);
                }
            }
        } else {
            bundle = null;
        }
        Activity activity = this.zzb;
        ((zzcp) Preconditions.checkNotNull(this.zzc.zza.zzS())).onActivityCreatedByScionActivityInfo(zzdd.zza(activity), bundle, this.zzj);
    }
}

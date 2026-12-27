package com.google.firebase.analytics.connector.internal;

import android.os.Bundle;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.gms.measurement.internal.zzjm;
import com.miami.game.core.firebase.notification.NotificationStatsStore;
import java.util.Objects;
final class zzd implements AppMeasurementSdk.OnEventListener {
    final zze zza;

    public zzd(zze zzeVar) {
        Objects.requireNonNull(zzeVar);
        this.zza = zzeVar;
    }

    @Override
    public final void onEvent(String str, String str2, Bundle bundle, long j) {
        zze zzeVar = this.zza;
        if (zzeVar.zza.contains(str2)) {
            Bundle bundle2 = new Bundle();
            int i = zzc.zza;
            String zza = zzjm.zza(str2);
            if (zza != null) {
                str2 = zza;
            }
            bundle2.putString(NotificationStatsStore.KEY_EVENTS, str2);
            zzeVar.zzd().onMessageTriggered(2, bundle2);
        }
    }
}

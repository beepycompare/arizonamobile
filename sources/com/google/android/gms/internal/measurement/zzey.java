package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.util.Objects;
final class zzey implements Application.ActivityLifecycleCallbacks {
    final zzez zza;

    zzey(zzez zzezVar) {
        Objects.requireNonNull(zzezVar);
        this.zza = zzezVar;
    }

    @Override
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        this.zza.zzM(new zzer(this, bundle, activity));
    }

    @Override
    public final void onActivityDestroyed(Activity activity) {
        this.zza.zzM(new zzex(this, activity));
    }

    @Override
    public final void onActivityPaused(Activity activity) {
        this.zza.zzM(new zzeu(this, activity));
    }

    @Override
    public final void onActivityResumed(Activity activity) {
        this.zza.zzM(new zzet(this, activity));
    }

    @Override
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        zzcm zzcmVar = new zzcm();
        this.zza.zzM(new zzew(this, activity, zzcmVar));
        Bundle zze = zzcmVar.zze(50L);
        if (zze != null) {
            bundle.putAll(zze);
        }
    }

    @Override
    public final void onActivityStarted(Activity activity) {
        this.zza.zzM(new zzes(this, activity));
    }

    @Override
    public final void onActivityStopped(Activity activity) {
        this.zza.zzM(new zzev(this, activity));
    }
}

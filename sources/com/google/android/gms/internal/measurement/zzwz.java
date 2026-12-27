package com.google.android.gms.internal.measurement;

import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
public final class zzwz implements Runnable {
    final Ref.ObjectRef zza;
    final zzws zzb;
    final Runnable zzc;

    zzwz(Ref.ObjectRef objectRef, zzws zzwsVar, Runnable runnable) {
        this.zza = objectRef;
        this.zzb = zzwsVar;
        this.zzc = runnable;
    }

    @Override
    public final void run() {
        if (((zzxe) this.zza.element) == null) {
            zzws zzwsVar = this.zzb;
            Intrinsics.checkNotNull(zzwsVar, "null cannot be cast to non-null type com.google.apps.tiktok.tracing.Trace");
            Runnable runnable = this.zzc;
            zzws zzc = zzvy.zzc(zzvy.zzd(), zzwsVar);
            try {
                runnable.run();
                Unit unit = Unit.INSTANCE;
            } finally {
            }
        } else {
            throw null;
        }
    }

    public final String toString() {
        Runnable runnable = this.zzc;
        StringBuilder sb = new StringBuilder(runnable.toString().length() + 14);
        sb.append("propagating=[");
        sb.append(runnable);
        sb.append("]");
        return sb.toString();
    }
}

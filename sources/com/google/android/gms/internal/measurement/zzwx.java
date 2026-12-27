package com.google.android.gms.internal.measurement;

import com.google.common.util.concurrent.AsyncCallable;
import com.google.common.util.concurrent.ListenableFuture;
import kotlin.jvm.internal.Intrinsics;
public final class zzwx implements AsyncCallable {
    final zzws zza;
    final AsyncCallable zzb;

    zzwx(zzws zzwsVar, AsyncCallable asyncCallable) {
        this.zza = zzwsVar;
        this.zzb = asyncCallable;
    }

    @Override
    public final ListenableFuture call() {
        zzws zzwsVar = this.zza;
        Intrinsics.checkNotNull(zzwsVar);
        zzwq zzd = zzvy.zzd();
        zzws zzc = zzvy.zzc(zzd, zzwsVar);
        try {
            ListenableFuture call = this.zzb.call();
            zzvy.zzc(zzd, zzc);
            Intrinsics.checkNotNullExpressionValue(call, "wrapInTrace(...)");
            return call;
        } finally {
        }
    }

    public final String toString() {
        AsyncCallable asyncCallable = this.zzb;
        StringBuilder sb = new StringBuilder(asyncCallable.toString().length() + 14);
        sb.append("propagating=[");
        sb.append(asyncCallable);
        sb.append("]");
        return sb.toString();
    }
}

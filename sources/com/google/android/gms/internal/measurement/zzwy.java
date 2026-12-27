package com.google.android.gms.internal.measurement;

import com.google.common.util.concurrent.AsyncFunction;
import com.google.common.util.concurrent.ListenableFuture;
import kotlin.jvm.internal.Intrinsics;
public final class zzwy implements AsyncFunction {
    final zzws zza;
    final AsyncFunction zzb;

    zzwy(zzws zzwsVar, AsyncFunction asyncFunction) {
        this.zza = zzwsVar;
        this.zzb = asyncFunction;
    }

    @Override
    public final ListenableFuture apply(Object obj) {
        zzws zzwsVar = this.zza;
        Intrinsics.checkNotNull(zzwsVar);
        zzws zzc = zzvy.zzc(zzvy.zzd(), zzwsVar);
        try {
            ListenableFuture apply = this.zzb.apply(obj);
            if (apply != null) {
                return apply;
            }
            throw new IllegalStateException("AsyncFunction should return a ListenableFuture instead of null.");
        } finally {
        }
    }

    public final String toString() {
        AsyncFunction asyncFunction = this.zzb;
        StringBuilder sb = new StringBuilder(asyncFunction.toString().length() + 14);
        sb.append("propagating=[");
        sb.append(asyncFunction);
        sb.append("]");
        return sb.toString();
    }
}

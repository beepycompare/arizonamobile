package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import org.checkerframework.dataflow.qual.SideEffectFree;
public final class zzagv implements Supplier {
    private static final zzagv zza = new zzagv();
    private final Supplier zzb = Suppliers.ofInstance(new zzagx());

    @SideEffectFree
    public static long zza() {
        return zza.get().zza();
    }

    @Override
    public final zzagw get() {
        return (zzagw) this.zzb.get();
    }
}

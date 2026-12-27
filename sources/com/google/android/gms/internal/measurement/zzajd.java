package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import org.checkerframework.dataflow.qual.SideEffectFree;
public final class zzajd implements Supplier {
    private static final zzajd zza = new zzajd();
    private final Supplier zzb = Suppliers.ofInstance(new zzajf());

    @SideEffectFree
    public static boolean zza() {
        return zza.get().zza();
    }

    @Override
    public final zzaje get() {
        return (zzaje) this.zzb.get();
    }
}

package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import org.checkerframework.dataflow.qual.SideEffectFree;
public final class zzaii implements Supplier {
    private static final zzaii zza = new zzaii();
    private final Supplier zzb = Suppliers.ofInstance(new zzaik());

    @SideEffectFree
    public static boolean zza() {
        return zza.get().zza();
    }

    @Override
    public final zzaij get() {
        return (zzaij) this.zzb.get();
    }
}

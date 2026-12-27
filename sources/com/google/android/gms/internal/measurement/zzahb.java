package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import org.checkerframework.dataflow.qual.SideEffectFree;
public final class zzahb implements Supplier {
    private static final zzahb zza = new zzahb();
    private final Supplier zzb = Suppliers.ofInstance(new zzahd());

    @SideEffectFree
    public static boolean zza() {
        return zza.get().zza();
    }

    @Override
    public final zzahc get() {
        return (zzahc) this.zzb.get();
    }
}

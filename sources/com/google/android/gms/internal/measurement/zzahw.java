package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import org.checkerframework.dataflow.qual.SideEffectFree;
public final class zzahw implements Supplier {
    private static final zzahw zza = new zzahw();
    private final Supplier zzb = Suppliers.ofInstance(new zzahy());

    @SideEffectFree
    public static boolean zza() {
        return zza.get().zza();
    }

    @Override
    public final zzahx get() {
        return (zzahx) this.zzb.get();
    }
}

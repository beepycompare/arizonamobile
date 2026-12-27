package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import org.checkerframework.dataflow.qual.SideEffectFree;
public final class zzaio implements Supplier {
    private static final zzaio zza = new zzaio();
    private final Supplier zzb = Suppliers.ofInstance(new zzaiq());

    @SideEffectFree
    public static boolean zza() {
        return zza.get().zza();
    }

    @Override
    public final zzaip get() {
        return (zzaip) this.zzb.get();
    }
}

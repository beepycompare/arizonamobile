package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import org.checkerframework.dataflow.qual.SideEffectFree;
public final class zzaiu implements Supplier {
    private static final zzaiu zza = new zzaiu();
    private final Supplier zzb = Suppliers.ofInstance(new zzaiw());

    @SideEffectFree
    public static boolean zza() {
        return zza.get().zza();
    }

    @Override
    public final zzaiv get() {
        return (zzaiv) this.zzb.get();
    }
}

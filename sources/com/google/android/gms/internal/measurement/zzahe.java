package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import org.checkerframework.dataflow.qual.SideEffectFree;
public final class zzahe implements Supplier {
    private static final zzahe zza = new zzahe();
    private final Supplier zzb = Suppliers.ofInstance(new zzahg());

    @SideEffectFree
    public static String zza() {
        return zza.get().zza();
    }

    @SideEffectFree
    public static String zzb() {
        return zza.get().zzb();
    }

    @SideEffectFree
    public static String zzc() {
        return zza.get().zzc();
    }

    @Override
    public final zzahf get() {
        return (zzahf) this.zzb.get();
    }
}

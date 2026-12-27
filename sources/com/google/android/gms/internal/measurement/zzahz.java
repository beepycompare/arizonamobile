package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import org.checkerframework.dataflow.qual.SideEffectFree;
public final class zzahz implements Supplier {
    private static final zzahz zza = new zzahz();
    private final Supplier zzb = Suppliers.ofInstance(new zzaib());

    @SideEffectFree
    public static boolean zza() {
        return zza.get().zza();
    }

    @Override
    public final zzaia get() {
        return (zzaia) this.zzb.get();
    }
}

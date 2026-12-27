package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.pm.PackageManager;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import java.util.ArrayList;
import java.util.Collections;
public final class zzlj {
    private Context zza;
    private Supplier zzb;
    private Supplier zzc;
    private Supplier zzd;
    private Supplier zze;
    private Supplier zzf;

    private zzlj() {
        throw null;
    }

    zzlj(byte[] bArr) {
    }

    public final zzlj zza(Context context) {
        this.zza = context;
        return this;
    }

    public final zzlk zzb() {
        Supplier supplier;
        Preconditions.checkNotNull(this.zza);
        if (this.zzb == null) {
            supplier = zzlk.zzf;
            this.zzb = supplier;
        }
        if (this.zzc == null) {
            final Context context = this.zza;
            int i = zzlk.zza;
            this.zzc = Suppliers.memoize(new Supplier() {
                @Override
                public final Object get() {
                    int i2 = zzlk.zza;
                    return new zzmn(zzjx.zza(context));
                }
            });
        }
        if (this.zzd == null) {
            this.zzd = new Supplier() {
                @Override
                public final Object get() {
                    return zzlj.this.zzc();
                }
            };
        }
        if (this.zze == null) {
            Context context2 = this.zza;
            int i2 = zzlk.zza;
            final ArrayList arrayList = new ArrayList();
            Collections.addAll(arrayList, zzrx.zza(context2).zza(), new zzsd());
            this.zze = Suppliers.memoize(new Supplier() {
                @Override
                public final Object get() {
                    int i3 = zzlk.zza;
                    return new zzru(arrayList);
                }
            });
        }
        if (this.zzf == null) {
            this.zzf = new Supplier() {
                @Override
                public final Object get() {
                    return zzlj.this.zzd();
                }
            };
        }
        return new zzlk(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, null);
    }

    final Optional zzc() {
        return Optional.of(new zzqi(this.zzb, 10));
    }

    final Optional zzd() {
        Context context = this.zza;
        int i = zzlk.zza;
        try {
            return Optional.of(context.getPackageManager().getApplicationInfo("com.google.android.gms", 0));
        } catch (PackageManager.NameNotFoundException unused) {
            return Optional.absent();
        }
    }
}

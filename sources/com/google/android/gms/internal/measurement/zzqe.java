package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.util.Log;
import com.google.common.base.Preconditions;
import com.google.common.base.Supplier;
import com.google.common.util.concurrent.AsyncFunction;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
public final class zzqe {
    private final Context zza;
    private final Supplier zzb;
    private final Supplier zzc;
    private final Supplier zzd;
    private volatile int zze = 0;
    private final CopyOnWriteArrayList zzf = new CopyOnWriteArrayList();
    private final Object zzg = new Object();
    private volatile ListenableFuture zzh = null;

    public zzqe(Context context, Supplier supplier, Supplier supplier2, Supplier supplier3) {
        this.zza = context;
        this.zzb = supplier;
        this.zzc = supplier2;
        this.zzd = supplier3;
    }

    public final ListenableFuture zza(zzabz zzabzVar, boolean z, zzqc zzqcVar) {
        final ListenableFuture listenableFuture;
        final zzqm zzqmVar = (zzqm) this.zzc.get();
        if (zzqmVar == null && !z) {
            return Futures.immediateVoidFuture();
        }
        int zza = zzabzVar.zza();
        Preconditions.checkArgument(true);
        int i = 1 << zza;
        if ((this.zze & i) == 0) {
            CopyOnWriteArrayList copyOnWriteArrayList = this.zzf;
            synchronized (copyOnWriteArrayList) {
                int i2 = this.zze;
                if ((i2 & i) == 0) {
                    copyOnWriteArrayList.add(zzqcVar);
                    this.zze = i | i2;
                }
            }
        }
        ListenableFuture listenableFuture2 = this.zzh;
        if (listenableFuture2 == null) {
            synchronized (this.zzg) {
                listenableFuture = this.zzh;
                if (listenableFuture == null) {
                    if (zzqmVar == null) {
                        zzqmVar = zzqb.zza;
                    }
                    Context context = this.zza;
                    if (zzky.zzb(context)) {
                        zzpz zzpzVar = zzpz.zza;
                        Supplier supplier = this.zzb;
                        listenableFuture = Futures.transformAsync(zzky.zzd(context, Executors.callable(zzpzVar, null), (Executor) supplier.get()), new AsyncFunction() {
                            @Override
                            public final ListenableFuture apply(Object obj) {
                                return zzqe.this.zzb(zzqmVar, (Void) obj);
                            }
                        }, (Executor) supplier.get());
                        this.zzh = listenableFuture;
                    } else {
                        listenableFuture = (ListenableFuture) Preconditions.checkNotNull(((zzmj) this.zzd.get()).zze(new zzqd(this, zzqmVar)));
                        this.zzh = listenableFuture;
                    }
                    listenableFuture.addListener(new Runnable() {
                        @Override
                        public final void run() {
                            try {
                                Futures.getDone(ListenableFuture.this);
                            } catch (Exception e) {
                                Log.w("PhFlagUpdateRegistry", "Failed to register flag update listener which may lead to stale flags.", e);
                            }
                        }
                    }, (Executor) this.zzb.get());
                }
            }
            return listenableFuture;
        }
        return listenableFuture2;
    }

    final ListenableFuture zzb(zzqm zzqmVar, Void r3) {
        return (ListenableFuture) Preconditions.checkNotNull(((zzmj) this.zzd.get()).zze(new zzqd(this, zzqmVar)));
    }

    final CopyOnWriteArrayList zzc() {
        return this.zzf;
    }
}

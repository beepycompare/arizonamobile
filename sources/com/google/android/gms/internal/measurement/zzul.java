package com.google.android.gms.internal.measurement;

import com.google.common.util.concurrent.AsyncCallable;
import com.google.common.util.concurrent.AsyncFunction;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.MoreExecutors;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
final class zzul implements AsyncCallable {
    final zzut zza;
    private List zzb;

    zzul(zzut zzutVar, byte[] bArr) {
        Objects.requireNonNull(zzutVar);
        this.zza = zzutVar;
    }

    @Override
    public final ListenableFuture call() throws Exception {
        zzut zzutVar = this.zza;
        String zze = zzutVar.zze();
        String.valueOf(zze);
        zzwi zza = zzutVar.zzi().zza("Initialize ".concat(String.valueOf(zze)), zzxd.I_HAVE_PERMISSION_TO_USE_RESTRICTED_APIS);
        try {
            synchronized (zzutVar.zzh()) {
                if (this.zzb == null) {
                    this.zzb = zzutVar.zzj();
                    zzutVar.zzk(Collections.emptyList());
                }
            }
            ArrayList arrayList = new ArrayList(this.zzb.size());
            zzus zzusVar = new zzus(this.zza, null);
            for (AsyncFunction asyncFunction : this.zzb) {
                try {
                    arrayList.add(asyncFunction.apply(zzusVar));
                } catch (Exception e) {
                    arrayList.add(Futures.immediateFailedFuture(e));
                }
            }
            ListenableFuture call = Futures.whenAllSucceed(arrayList).call(new Callable() {
                @Override
                public final Object call() {
                    zzul.this.zza();
                    return null;
                }
            }, MoreExecutors.directExecutor());
            zza.zza(call);
            zza.close();
            return call;
        } catch (Throwable th) {
            try {
                zza.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    final Object zza() {
        synchronized (this.zza.zzh()) {
            this.zzb = null;
        }
        return null;
    }
}

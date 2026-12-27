package com.google.android.gms.internal.measurement;

import com.google.common.util.concurrent.AsyncFunction;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.MoreExecutors;
import java.io.IOException;
public final class zzvb extends zztf {
    private final zzafc zza;

    public zzvb(zzafc zzafcVar) {
        this.zza = zzafcVar;
    }

    @Override
    public final ListenableFuture zza(final IOException iOException, zztg zztgVar) {
        if (!(iOException.getCause() instanceof zzaeh)) {
            return Futures.immediateFailedFuture(iOException);
        }
        return Futures.catchingAsync(zztgVar.zza(Futures.immediateFuture(this.zza)), IOException.class, new AsyncFunction() {
            @Override
            public final ListenableFuture apply(Object obj) {
                IOException iOException2 = iOException;
                iOException2.addSuppressed((IOException) obj);
                throw iOException2;
            }
        }, MoreExecutors.directExecutor());
    }
}

package com.google.android.gms.internal.measurement;

import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.MoreExecutors;
import java.util.concurrent.ExecutionException;
final class zzpx {
    static void zza(final ListenableFuture listenableFuture) {
        listenableFuture.addListener(new Runnable() {
            @Override
            public final void run() {
                try {
                    Futures.getDone(ListenableFuture.this);
                } catch (ExecutionException e) {
                    zzrn.zzb().post(new Runnable() {
                        @Override
                        public final void run() {
                            throw new RuntimeException(e.getCause());
                        }
                    });
                }
            }
        }, MoreExecutors.directExecutor());
    }
}

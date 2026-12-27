package com.google.android.gms.internal.measurement;

import android.net.Uri;
import com.google.common.util.concurrent.AsyncFunction;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
final class zzts implements AsyncFunction {
    static final zzts zza = new zzts();

    private zzts() {
    }

    @Override
    public final ListenableFuture apply(Object obj) {
        Uri uri = (Uri) obj;
        return Futures.immediateFuture("");
    }
}

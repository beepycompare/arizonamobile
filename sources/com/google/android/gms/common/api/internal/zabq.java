package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.internal.BaseImplementation;
public final class zabq extends zaad {
    private final GoogleApi zaa;

    public zabq(GoogleApi googleApi) {
        super("Method is not supported by connectionless client. APIs supporting connectionless client must not call this method.");
        this.zaa = googleApi;
    }

    @Override
    public final <A extends Api.AnyClient, R extends Result, T extends BaseImplementation.ApiMethodImpl<R, A>> T enqueue(T t) {
        return (T) this.zaa.doRead((GoogleApi) t);
    }

    @Override
    public final <A extends Api.AnyClient, T extends BaseImplementation.ApiMethodImpl<? extends Result, A>> T execute(T t) {
        return (T) this.zaa.doWrite((GoogleApi) t);
    }

    @Override
    public final Context getContext() {
        return this.zaa.getApplicationContext();
    }

    @Override
    public final Looper getLooper() {
        return this.zaa.getLooper();
    }

    @Override
    public final void zao(zacs zacsVar) {
    }

    @Override
    public final void zap(zacs zacsVar) {
    }
}

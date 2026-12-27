package com.google.android.gms.common.internal;

import com.google.android.gms.common.api.Response;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.internal.PendingResultUtil;
final class zat implements PendingResultUtil.ResultConverter {
    final Response zaa;

    zat(Response response) {
        this.zaa = response;
    }

    @Override
    public final Object convert(Result result) {
        Response response = this.zaa;
        response.setResult(result);
        return response;
    }
}

package io.appmetrica.analytics.networkokhttp.impl;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import okhttp3.Response;
import okhttp3.ResponseBody;
public final class b extends Lambda implements Function0 {
    public final Response f1383a;

    public b(Response response) {
        super(0);
        this.f1383a = response;
    }

    @Override
    public final Object invoke() {
        ResponseBody body = this.f1383a.body();
        if (body != null) {
            return body.byteStream();
        }
        return null;
    }
}

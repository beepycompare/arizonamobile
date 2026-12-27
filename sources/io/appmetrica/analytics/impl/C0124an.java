package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.networktasks.internal.ConfigProvider;
import io.appmetrica.analytics.networktasks.internal.FullUrlFormer;
import io.appmetrica.analytics.networktasks.internal.RequestDataHolder;
import io.appmetrica.analytics.networktasks.internal.ResponseDataHolder;
import io.appmetrica.analytics.networktasks.internal.RetryPolicyConfig;
import io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask;
import javax.net.ssl.SSLSocketFactory;
public final class C0124an implements UnderlyingNetworkTask {
    public final C0176cn f896a;
    public Fm b;
    public EnumC0407lm c;
    public final RequestDataHolder d;
    public final ConfigProvider e;
    public final ResponseDataHolder f;
    public final FullUrlFormer g;
    public final C0614tm h;

    public C0124an(C0176cn c0176cn, FullUrlFormer<Dm> fullUrlFormer, RequestDataHolder requestDataHolder, ResponseDataHolder responseDataHolder, ConfigProvider<Dm> configProvider) {
        this(c0176cn, new C0614tm(), fullUrlFormer, requestDataHolder, responseDataHolder, configProvider);
    }

    @Override
    public final String description() {
        return "Startup task for component: " + this.f896a.f937a.f.toString();
    }

    @Override
    public final FullUrlFormer<?> getFullUrlFormer() {
        return this.g;
    }

    @Override
    public final RequestDataHolder getRequestDataHolder() {
        return this.d;
    }

    @Override
    public final ResponseDataHolder getResponseDataHolder() {
        return this.f;
    }

    @Override
    public final RetryPolicyConfig getRetryPolicyConfig() {
        return ((Dm) this.e.getConfig()).getRetryPolicyConfig();
    }

    @Override
    public final SSLSocketFactory getSslSocketFactory() {
        ((C0175cm) Na.I.z()).getClass();
        return null;
    }

    @Override
    public final boolean onCreateTask() {
        this.d.setHeader("Accept-Encoding", "encrypted");
        return this.f896a.g();
    }

    @Override
    public final void onPerformRequest() {
    }

    @Override
    public final void onPostRequestComplete(boolean z) {
        if (z) {
            return;
        }
        this.c = EnumC0407lm.PARSE;
    }

    @Override
    public final boolean onRequestComplete() {
        Fm handle = this.h.handle(this.f);
        this.b = handle;
        return handle != null;
    }

    @Override
    public final void onRequestError(Throwable th) {
        this.c = EnumC0407lm.NETWORK;
    }

    @Override
    public final void onShouldNotExecute() {
        this.c = EnumC0407lm.NETWORK;
    }

    @Override
    public final void onSuccessfulTaskFinished() {
        if (this.b == null || this.f.getResponseHeaders() == null) {
            return;
        }
        this.f896a.a(this.b, (Dm) this.e.getConfig(), this.f.getResponseHeaders());
    }

    @Override
    public final void onTaskAdded() {
    }

    @Override
    public final void onTaskFinished() {
    }

    @Override
    public final void onTaskRemoved() {
    }

    @Override
    public final void onUnsuccessfulTaskFinished() {
        if (this.c == null) {
            this.c = EnumC0407lm.UNKNOWN;
        }
        this.f896a.a(this.c);
    }

    public C0124an(C0176cn c0176cn, C0614tm c0614tm, FullUrlFormer fullUrlFormer, RequestDataHolder requestDataHolder, ResponseDataHolder responseDataHolder, ConfigProvider configProvider) {
        this.f896a = c0176cn;
        this.h = c0614tm;
        this.d = requestDataHolder;
        this.f = responseDataHolder;
        this.e = configProvider;
        this.g = fullUrlFormer;
        fullUrlFormer.setHosts(((Dm) configProvider.getConfig()).k());
    }
}

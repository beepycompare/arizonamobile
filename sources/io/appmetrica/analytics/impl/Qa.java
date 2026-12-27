package io.appmetrica.analytics.impl;

import android.content.Context;
import com.adjust.sdk.Constants;
import com.android.installreferrer.api.InstallReferrerClient;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.coreutils.internal.reflection.ReflectionUtils;
public final class Qa implements Hg {
    public final Context f736a;
    public final ICommonExecutor b;
    public final String c = Constants.REFERRER_API_GOOGLE;

    public Qa(Context context, ICommonExecutor iCommonExecutor) {
        this.f736a = context;
        this.b = iCommonExecutor;
    }

    @Override
    public final String a() {
        return this.c;
    }

    @Override
    public final void a(Dg dg) {
        if (ReflectionUtils.detectClassExists("com.android.installreferrer.api.InstallReferrerClient")) {
            Pa pa = new Pa(this.b);
            try {
                InstallReferrerClient build = InstallReferrerClient.newBuilder(this.f736a).build();
                build.startConnection(new Oa(pa, build, dg));
                return;
            } catch (Throwable th) {
                C0535qk c0535qk = Oj.f713a;
                c0535qk.getClass();
                c0535qk.a(new Pj("Failed to get referrer from Google Play referrer library", th));
                dg.a(new Jg("Failed to get referrer from Google Play referrer library", th));
                return;
            }
        }
        dg.a(new Jg("Google Play Install Referrer library is not detected", null, 2, null));
    }
}

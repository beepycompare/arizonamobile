package io.appmetrica.analytics.impl;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.text.TextUtils;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
import io.appmetrica.analytics.networktasks.internal.BaseRequestConfig;
public abstract class AbstractC0159c6 extends BaseRequestConfig.ComponentLoader {
    public final SafePackageManager f928a;

    public AbstractC0159c6(Context context, String str) {
        this(context, str, new SafePackageManager());
    }

    @Override
    public C0185d6 load(C0133b6 c0133b6) {
        C0185d6 c0185d6 = (C0185d6) super.load((AbstractC0159c6) c0133b6);
        String packageName = getContext().getPackageName();
        ApplicationInfo applicationInfo = this.f928a.getApplicationInfo(getContext(), getPackageName(), 0);
        if (applicationInfo != null) {
            int i = applicationInfo.flags;
            c0185d6.f946a = (i & 2) != 0 ? "1" : "0";
            c0185d6.b = (i & 1) == 0 ? "0" : "1";
        } else if (TextUtils.equals(packageName, getPackageName())) {
            c0185d6.f946a = (getContext().getApplicationInfo().flags & 2) != 0 ? "1" : "0";
            c0185d6.b = (getContext().getApplicationInfo().flags & 1) == 0 ? "0" : "1";
        } else {
            c0185d6.f946a = "0";
            c0185d6.b = "0";
        }
        Hm hm = c0133b6.f909a;
        c0185d6.c = hm;
        c0185d6.setRetryPolicyConfig(hm.t);
        return c0185d6;
    }

    public AbstractC0159c6(Context context, String str, SafePackageManager safePackageManager) {
        super(context, str);
        this.f928a = safePackageManager;
    }
}

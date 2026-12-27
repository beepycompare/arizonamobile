package io.appmetrica.analytics.coreutils.impl;

import android.content.Context;
import android.content.pm.PackageManager;
import io.appmetrica.analytics.coreutils.internal.AndroidUtils;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManagerHelperForR;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
public final class d extends Lambda implements Function0 {
    public final Context f345a;
    public final String b;

    public d(Context context, String str) {
        super(0);
        this.f345a = context;
        this.b = str;
    }

    @Override
    public final Object invoke() {
        PackageManager packageManager = this.f345a.getPackageManager();
        boolean isApiAchieved = AndroidUtils.isApiAchieved(30);
        String str = this.b;
        if (isApiAchieved) {
            return SafePackageManagerHelperForR.extractPackageInstaller(packageManager, str);
        }
        return packageManager.getInstallerPackageName(str);
    }
}

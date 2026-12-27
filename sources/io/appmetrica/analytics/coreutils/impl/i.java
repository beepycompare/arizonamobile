package io.appmetrica.analytics.coreutils.impl;

import android.content.Context;
import android.content.pm.PackageManager;
import io.appmetrica.analytics.coreutils.internal.AndroidUtils;
import io.appmetrica.analytics.coreutils.internal.services.PackageManagerUtilsTiramisu;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
public final class i extends Lambda implements Function0 {
    public final Context f347a;
    public final String b;

    public i(Context context, String str) {
        super(0);
        this.f347a = context;
        this.b = str;
    }

    @Override
    public final Object invoke() {
        PackageManager packageManager = this.f347a.getPackageManager();
        if (AndroidUtils.isApiAchieved(33)) {
            return PackageManagerUtilsTiramisu.INSTANCE.resolveContentProvider(packageManager, this.b);
        }
        return packageManager.resolveContentProvider(this.b, 128);
    }
}

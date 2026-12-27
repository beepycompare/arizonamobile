package io.appmetrica.analytics.network.internal;

import android.content.Context;
import android.os.Bundle;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
public class NetworkClientServiceLocator {
    private static volatile NetworkClientServiceLocator b;
    private final Bundle f1370a;

    NetworkClientServiceLocator(Bundle bundle) {
        this.f1370a = bundle;
    }

    public static NetworkClientServiceLocator getInstance() {
        return b;
    }

    public static void init(Context context) {
        init(context, new SafePackageManager());
    }

    public Bundle getApplicationMetaData() {
        return this.f1370a;
    }

    public static void init(Context context, SafePackageManager safePackageManager) {
        if (b == null) {
            synchronized (NetworkClientServiceLocator.class) {
                if (b == null) {
                    b = new NetworkClientServiceLocator(safePackageManager.getApplicationMetaData(context));
                }
            }
        }
    }
}

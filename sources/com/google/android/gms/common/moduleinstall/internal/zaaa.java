package com.google.android.gms.common.moduleinstall.internal;

import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.common.moduleinstall.InstallStatusListener;
import com.google.android.gms.common.moduleinstall.ModuleInstallStatusUpdate;
import java.util.Objects;
final class zaaa implements ListenerHolder.Notifier {
    final ModuleInstallStatusUpdate zaa;

    zaaa(zaab zaabVar, ModuleInstallStatusUpdate moduleInstallStatusUpdate) {
        this.zaa = moduleInstallStatusUpdate;
        Objects.requireNonNull(zaabVar);
    }

    @Override
    public final void notifyListener(Object obj) {
        ((InstallStatusListener) obj).onInstallStatusUpdated(this.zaa);
    }

    @Override
    public final void onNotifyListenerFailed() {
    }
}

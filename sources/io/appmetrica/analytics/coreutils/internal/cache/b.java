package io.appmetrica.analytics.coreutils.internal.cache;

import io.appmetrica.analytics.coreapi.internal.cache.UpdateConditionsChecker;
import io.appmetrica.analytics.locationapi.internal.ILastKnownUpdater;
public final class b implements Runnable {
    public final LocationDataCacheUpdateScheduler f364a;

    public b(LocationDataCacheUpdateScheduler locationDataCacheUpdateScheduler) {
        this.f364a = locationDataCacheUpdateScheduler;
    }

    @Override
    public final void run() {
        UpdateConditionsChecker updateConditionsChecker;
        a aVar;
        ILastKnownUpdater iLastKnownUpdater;
        updateConditionsChecker = this.f364a.c;
        if (updateConditionsChecker.shouldUpdate()) {
            aVar = this.f364a.d;
            iLastKnownUpdater = aVar.f363a.b;
            iLastKnownUpdater.updateLastKnown();
        }
    }
}

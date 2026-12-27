package io.appmetrica.analytics.coreutils.internal.cache;

import io.appmetrica.analytics.coreapi.internal.cache.UpdateConditionsChecker;
import io.appmetrica.analytics.locationapi.internal.ILastKnownUpdater;
public final class b implements Runnable {
    public final LocationDataCacheUpdateScheduler f361a;

    public b(LocationDataCacheUpdateScheduler locationDataCacheUpdateScheduler) {
        this.f361a = locationDataCacheUpdateScheduler;
    }

    @Override
    public final void run() {
        UpdateConditionsChecker updateConditionsChecker;
        a aVar;
        ILastKnownUpdater iLastKnownUpdater;
        updateConditionsChecker = this.f361a.c;
        if (updateConditionsChecker.shouldUpdate()) {
            aVar = this.f361a.d;
            iLastKnownUpdater = aVar.f360a.b;
            iLastKnownUpdater.updateLastKnown();
        }
    }
}

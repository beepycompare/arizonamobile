package io.appmetrica.analytics.coreutils.internal.cache;

import io.appmetrica.analytics.locationapi.internal.ILastKnownUpdater;
public final class a implements Runnable {
    public final LocationDataCacheUpdateScheduler f363a;

    public a(LocationDataCacheUpdateScheduler locationDataCacheUpdateScheduler) {
        this.f363a = locationDataCacheUpdateScheduler;
    }

    @Override
    public final void run() {
        ILastKnownUpdater iLastKnownUpdater;
        iLastKnownUpdater = this.f363a.b;
        iLastKnownUpdater.updateLastKnown();
    }
}

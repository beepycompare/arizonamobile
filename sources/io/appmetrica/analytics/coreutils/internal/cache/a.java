package io.appmetrica.analytics.coreutils.internal.cache;

import io.appmetrica.analytics.locationapi.internal.ILastKnownUpdater;
public final class a implements Runnable {
    public final LocationDataCacheUpdateScheduler f360a;

    public a(LocationDataCacheUpdateScheduler locationDataCacheUpdateScheduler) {
        this.f360a = locationDataCacheUpdateScheduler;
    }

    @Override
    public final void run() {
        ILastKnownUpdater iLastKnownUpdater;
        iLastKnownUpdater = this.f360a.b;
        iLastKnownUpdater.updateLastKnown();
    }
}

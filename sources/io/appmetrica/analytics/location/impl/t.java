package io.appmetrica.analytics.location.impl;

import android.location.Location;
import io.appmetrica.analytics.coreutils.internal.time.TimePassedChecker;
import io.appmetrica.analytics.locationapi.internal.LocationFilter;
import java.util.concurrent.CopyOnWriteArrayList;
public final class t {
    public LocationFilter f1347a;
    public Location d;
    public long e;
    public final CopyOnWriteArrayList c = new CopyOnWriteArrayList();
    public final TimePassedChecker b = new TimePassedChecker();

    public t(LocationFilter locationFilter) {
        this.f1347a = locationFilter;
    }
}

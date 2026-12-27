package io.appmetrica.analytics.location.impl;

import android.location.Location;
import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
public final class h implements Consumer {
    public final m f1337a;

    public h(m mVar) {
        this.f1337a = mVar;
    }

    @Override
    public final void consume(Location location) {
        if (location != null) {
            this.f1337a.updateData(location);
        }
    }
}

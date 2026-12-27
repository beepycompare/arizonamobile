package io.appmetrica.analytics.location.impl;

import android.location.Location;
import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
public final class h implements Consumer {
    public final m f1340a;

    public h(m mVar) {
        this.f1340a = mVar;
    }

    @Override
    public final void consume(Location location) {
        if (location != null) {
            this.f1340a.updateData(location);
        }
    }
}

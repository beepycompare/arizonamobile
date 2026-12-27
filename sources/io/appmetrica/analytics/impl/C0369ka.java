package io.appmetrica.analytics.impl;

import android.content.pm.FeatureInfo;
public final class C0369ka extends AbstractC0395la {
    @Override
    public final C0421ma b(FeatureInfo featureInfo) {
        return new C0421ma(featureInfo.name, -1, (featureInfo.flags & 1) != 0);
    }
}

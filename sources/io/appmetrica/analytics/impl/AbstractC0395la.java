package io.appmetrica.analytics.impl;

import android.content.pm.FeatureInfo;
public abstract class AbstractC0395la {
    public final C0421ma a(FeatureInfo featureInfo) {
        if (featureInfo.name == null) {
            int i = featureInfo.reqGlEsVersion;
            if (i == 0) {
                return b(featureInfo);
            }
            return new C0421ma("openGlFeature", i, (featureInfo.flags & 1) != 0);
        }
        return b(featureInfo);
    }

    public abstract C0421ma b(FeatureInfo featureInfo);
}

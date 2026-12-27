package com.google.android.gms.common.moduleinstall.internal;

import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import java.util.Comparator;
final class zab implements Comparator {
    static final zab zaa = new zab();

    private zab() {
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        Feature feature = (Feature) obj2;
        Feature feature2 = (Feature) obj;
        Parcelable.Creator<ApiFeatureRequest> creator = ApiFeatureRequest.CREATOR;
        if (!feature2.getName().equals(feature.getName())) {
            return feature2.getName().compareTo(feature.getName());
        }
        return Long.compare(feature2.getVersion(), feature.getVersion());
    }
}

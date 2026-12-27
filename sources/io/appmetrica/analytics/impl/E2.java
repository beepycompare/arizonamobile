package io.appmetrica.analytics.impl;

import android.content.Context;
import android.location.LocationManager;
import com.google.firebase.analytics.FirebaseAnalytics;
public final class E2 {
    public final LocationManager f524a;

    public E2(Context context) {
        this((LocationManager) context.getSystemService(FirebaseAnalytics.Param.LOCATION));
    }

    public E2(LocationManager locationManager) {
        this.f524a = locationManager;
    }
}

package io.appmetrica.analytics.gpllibrary.internal;

import android.location.LocationListener;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationResult;
class GplLocationCallback extends LocationCallback {
    private final LocationListener f401a;

    GplLocationCallback(LocationListener locationListener) {
        this.f401a = locationListener;
    }

    public void onLocationResult(LocationResult locationResult) {
        this.f401a.onLocationChanged(locationResult.getLastLocation());
    }
}

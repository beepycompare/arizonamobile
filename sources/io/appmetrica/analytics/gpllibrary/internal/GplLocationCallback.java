package io.appmetrica.analytics.gpllibrary.internal;

import android.location.LocationListener;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationResult;
class GplLocationCallback extends LocationCallback {
    private final LocationListener f404a;

    GplLocationCallback(LocationListener locationListener) {
        this.f404a = locationListener;
    }

    public void onLocationResult(LocationResult locationResult) {
        this.f404a.onLocationChanged(locationResult.getLastLocation());
    }
}

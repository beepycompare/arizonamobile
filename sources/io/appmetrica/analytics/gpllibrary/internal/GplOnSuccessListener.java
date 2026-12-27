package io.appmetrica.analytics.gpllibrary.internal;

import android.location.Location;
import android.location.LocationListener;
import com.google.android.gms.tasks.OnSuccessListener;
class GplOnSuccessListener implements OnSuccessListener<Location> {
    private final LocationListener f402a;

    GplOnSuccessListener(LocationListener locationListener) {
        this.f402a = locationListener;
    }

    @Override
    public void onSuccess(Location location) {
        this.f402a.onLocationChanged(location);
    }
}

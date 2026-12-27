package com.google.firebase.analytics;

import android.app.Activity;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.zzez;
public class GoogleAnalyticsServerPreviewActivity extends Activity {
    @Override
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        zzez.zza(this, null).zze(getIntent());
        finish();
    }
}

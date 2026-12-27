package com.google.android.gms.internal.measurement;

import android.net.Uri;
public final class zzuz {
    public static Uri zza(Uri uri, String str) {
        Uri.Builder buildUpon = uri.buildUpon();
        String path = uri.getPath();
        String.valueOf(path);
        return buildUpon.path(String.valueOf(path).concat(str)).build();
    }
}

package io.appmetrica.analytics.networktasks.impl;

import android.net.Uri;
import com.adjust.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;
public final class c {
    public final String f1391a;

    public c(String str) {
        this.f1391a = a(str);
    }

    public static String a(String str) {
        if (str == null || str.length() == 0) {
            return str;
        }
        Uri parse = Uri.parse(str);
        return Intrinsics.areEqual("http", parse.getScheme()) ? parse.buildUpon().scheme(Constants.SCHEME).build().toString() : str;
    }
}

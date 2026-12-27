package com.google.android.play.core.splitcompat;

import android.app.Application;
import android.content.Context;
public class SplitCompatApplication extends Application {
    @Override
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        SplitCompat.install(this);
    }
}

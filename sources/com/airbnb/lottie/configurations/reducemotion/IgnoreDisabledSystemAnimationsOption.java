package com.airbnb.lottie.configurations.reducemotion;

import android.content.Context;
public class IgnoreDisabledSystemAnimationsOption implements ReducedMotionOption {
    @Override
    public ReducedMotionMode getCurrentReducedMotionMode(Context context) {
        return ReducedMotionMode.STANDARD_MOTION;
    }
}

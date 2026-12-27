package com.google.android.gms.internal.measurement;

import android.os.SystemClock;
import com.google.common.base.Ticker;
final class zzxg extends Ticker {
    zzxg() {
    }

    @Override
    public final long read() {
        return SystemClock.elapsedRealtime() * 1000000;
    }
}

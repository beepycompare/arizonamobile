package com.google.android.gms.internal.measurement;

import android.os.SystemClock;
import com.google.common.base.Ticker;
final class zzxf extends Ticker {
    zzxf() {
    }

    @Override
    public final long read() {
        return SystemClock.elapsedRealtimeNanos();
    }
}

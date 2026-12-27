package com.google.android.play.core.splitcompat;

import java.util.concurrent.ThreadFactory;
final class zzc implements ThreadFactory {
    zzc() {
    }

    @Override
    public final Thread newThread(Runnable runnable) {
        return new Thread(runnable, "SplitCompatBackgroundThread");
    }
}

package io.appmetrica.analytics.impl;

import java.lang.Thread;
import java.util.concurrent.CopyOnWriteArrayList;
public final class C0151bo implements Thread.UncaughtExceptionHandler {
    public final CopyOnWriteArrayList f920a = new CopyOnWriteArrayList();

    @Override
    public final void uncaughtException(Thread thread, Throwable th) {
        for (Thread.UncaughtExceptionHandler uncaughtExceptionHandler : this.f920a) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        }
    }
}

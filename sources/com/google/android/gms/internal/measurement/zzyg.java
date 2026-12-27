package com.google.android.gms.internal.measurement;
public final class zzyg extends Exception {
    zzyg(Throwable th, zzyv zzyvVar, StackTraceElement[] stackTraceElementArr) {
        super(zzyvVar.toString(), th);
        setStackTrace(stackTraceElementArr);
    }

    @Override
    public final Throwable fillInStackTrace() {
        return this;
    }
}

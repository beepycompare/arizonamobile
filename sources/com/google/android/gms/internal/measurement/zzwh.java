package com.google.android.gms.internal.measurement;
final class zzwh implements Runnable {
    static final zzwh zza = new zzwh();

    private zzwh() {
    }

    @Override
    public final void run() {
        throw new IllegalStateException("Span was closed by an invalid call to SpanEndSignal.run()");
    }
}

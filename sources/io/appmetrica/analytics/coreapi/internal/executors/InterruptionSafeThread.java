package io.appmetrica.analytics.coreapi.internal.executors;
public class InterruptionSafeThread extends Thread implements IInterruptionSafeThread {
    private volatile boolean f324a;

    public InterruptionSafeThread() {
        this.f324a = true;
    }

    @Override
    public synchronized boolean isRunning() {
        return this.f324a;
    }

    @Override
    public synchronized void stopRunning() {
        this.f324a = false;
        interrupt();
    }

    public InterruptionSafeThread(Runnable runnable, String str) {
        super(runnable, str);
        this.f324a = true;
    }

    public InterruptionSafeThread(String str) {
        super(str);
        this.f324a = true;
    }

    public InterruptionSafeThread(Runnable runnable) {
        super(runnable);
        this.f324a = true;
    }
}

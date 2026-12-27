package io.appmetrica.analytics.coreapi.internal.executors;
public class InterruptionSafeThread extends Thread implements IInterruptionSafeThread {
    private volatile boolean f321a;

    public InterruptionSafeThread() {
        this.f321a = true;
    }

    @Override
    public synchronized boolean isRunning() {
        return this.f321a;
    }

    @Override
    public synchronized void stopRunning() {
        this.f321a = false;
        interrupt();
    }

    public InterruptionSafeThread(Runnable runnable, String str) {
        super(runnable, str);
        this.f321a = true;
    }

    public InterruptionSafeThread(String str) {
        super(str);
        this.f321a = true;
    }

    public InterruptionSafeThread(Runnable runnable) {
        super(runnable);
        this.f321a = true;
    }
}

package io.appmetrica.analytics.coreutils.internal.cache;
public abstract class SynchronizedDataCache<T> extends DataCache<T> {
    public SynchronizedDataCache(long j, long j2, String str) {
        super(j, j2, str);
    }

    @Override
    public synchronized T getData() {
        return (T) super.getData();
    }

    @Override
    public synchronized boolean shouldUpdate() {
        return super.shouldUpdate();
    }

    @Override
    public synchronized void updateData(T t) {
        super.updateData(t);
    }
}

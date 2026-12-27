package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.data.TempCacheStorage;
import java.util.Collection;
public final class Vn implements TempCacheStorage {
    public final TempCacheStorage f818a;

    public Vn(Context context, EnumC0641un enumC0641un, TempCacheStorage tempCacheStorage) {
        this.f818a = tempCacheStorage;
    }

    @Override
    public final TempCacheStorage.Entry get(String str) {
        return this.f818a.get(str);
    }

    @Override
    public final void put(String str, long j, byte[] bArr) {
        this.f818a.put(str, j, bArr);
    }

    @Override
    public final void remove(long j) {
        this.f818a.remove(j);
    }

    @Override
    public final void removeOlderThan(String str, long j) {
        this.f818a.removeOlderThan(str, j);
    }

    @Override
    public final Collection<TempCacheStorage.Entry> get(String str, int i) {
        return this.f818a.get(str, i);
    }
}

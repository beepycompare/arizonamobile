package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.modulesapi.internal.service.RemoteConfigMetaInfo;
public final class C0118ah implements RemoteConfigMetaInfo {
    public final long f895a;
    public final long b;

    public C0118ah(long j, long j2) {
        this.f895a = j;
        this.b = j2;
    }

    public final long a() {
        return this.f895a;
    }

    public final long b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0118ah) {
            C0118ah c0118ah = (C0118ah) obj;
            return this.f895a == c0118ah.f895a && this.b == c0118ah.b;
        }
        return false;
    }

    @Override
    public final long getFirstSendTime() {
        return this.f895a;
    }

    @Override
    public final long getLastUpdateTime() {
        return this.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Long.hashCode(this.f895a) * 31);
    }

    public final String toString() {
        return "RemoteConfigMetaInfoModel(firstSendTime=" + this.f895a + ", lastUpdateTime=" + this.b + ')';
    }

    public final C0118ah a(long j, long j2) {
        return new C0118ah(j, j2);
    }

    public static C0118ah a(C0118ah c0118ah, long j, long j2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = c0118ah.f895a;
        }
        if ((i & 2) != 0) {
            j2 = c0118ah.b;
        }
        c0118ah.getClass();
        return new C0118ah(j, j2);
    }
}

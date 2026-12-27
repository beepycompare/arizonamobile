package com.miami.game.core.connection.resolver;

import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\t\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/miami/game/core/connection/resolver/RemoteConfigFetchPolicy;", "", "<init>", "()V", "CACHE_SECONDS", "", "getCACHE_SECONDS", "()J", "RECOVERY_SECONDS", "getRECOVERY_SECONDS", "startupIntervalSeconds", "lastFetchMillis", "appUpdatedMillis", "nowMillis", "connection-resolver"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class RemoteConfigFetchPolicy {
    public static final RemoteConfigFetchPolicy INSTANCE = new RemoteConfigFetchPolicy();
    private static final long CACHE_SECONDS = TimeUnit.DAYS.toSeconds(7);
    private static final long RECOVERY_SECONDS = TimeUnit.HOURS.toSeconds(1);

    private RemoteConfigFetchPolicy() {
    }

    public final long getCACHE_SECONDS() {
        return CACHE_SECONDS;
    }

    public final long getRECOVERY_SECONDS() {
        return RECOVERY_SECONDS;
    }

    public final long startupIntervalSeconds(long j, long j2, long j3) {
        if (j2 <= j || j2 > j3) {
            return CACHE_SECONDS;
        }
        return 0L;
    }
}

package com.arizonagames.feature.minigames.fishinggame;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/arizonagames/feature/minigames/fishinggame/FishingCloseDto;", "", "sessionId", "", "reason", "", "<init>", "(JLjava/lang/String;)V", "getSessionId", "()J", "getReason", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "fishing-game"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class FishingCloseDto {
    private final String reason;
    private final long sessionId;

    public static FishingCloseDto copy$default(FishingCloseDto fishingCloseDto, long j, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            j = fishingCloseDto.sessionId;
        }
        if ((i & 2) != 0) {
            str = fishingCloseDto.reason;
        }
        return fishingCloseDto.copy(j, str);
    }

    public final long component1() {
        return this.sessionId;
    }

    public final String component2() {
        return this.reason;
    }

    public final FishingCloseDto copy(long j, String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        return new FishingCloseDto(j, reason);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FishingCloseDto) {
            FishingCloseDto fishingCloseDto = (FishingCloseDto) obj;
            return this.sessionId == fishingCloseDto.sessionId && Intrinsics.areEqual(this.reason, fishingCloseDto.reason);
        }
        return false;
    }

    public int hashCode() {
        return (Long.hashCode(this.sessionId) * 31) + this.reason.hashCode();
    }

    public String toString() {
        long j = this.sessionId;
        return "FishingCloseDto(sessionId=" + j + ", reason=" + this.reason + ")";
    }

    public FishingCloseDto(long j, String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.sessionId = j;
        this.reason = reason;
    }

    public final long getSessionId() {
        return this.sessionId;
    }

    public final String getReason() {
        return this.reason;
    }
}

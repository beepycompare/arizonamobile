package com.arizonagames.feature.minigames.fishcutting;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/arizonagames/feature/minigames/fishcutting/FishCuttingCloseDto;", "", "sessionId", "", "reason", "", "<init>", "(JLjava/lang/String;)V", "getSessionId", "()J", "getReason", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "fish-cutting"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class FishCuttingCloseDto {
    private final String reason;
    private final long sessionId;

    public static FishCuttingCloseDto copy$default(FishCuttingCloseDto fishCuttingCloseDto, long j, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            j = fishCuttingCloseDto.sessionId;
        }
        if ((i & 2) != 0) {
            str = fishCuttingCloseDto.reason;
        }
        return fishCuttingCloseDto.copy(j, str);
    }

    public final long component1() {
        return this.sessionId;
    }

    public final String component2() {
        return this.reason;
    }

    public final FishCuttingCloseDto copy(long j, String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        return new FishCuttingCloseDto(j, reason);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FishCuttingCloseDto) {
            FishCuttingCloseDto fishCuttingCloseDto = (FishCuttingCloseDto) obj;
            return this.sessionId == fishCuttingCloseDto.sessionId && Intrinsics.areEqual(this.reason, fishCuttingCloseDto.reason);
        }
        return false;
    }

    public int hashCode() {
        return (Long.hashCode(this.sessionId) * 31) + this.reason.hashCode();
    }

    public String toString() {
        long j = this.sessionId;
        return "FishCuttingCloseDto(sessionId=" + j + ", reason=" + this.reason + ")";
    }

    public FishCuttingCloseDto(long j, String reason) {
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

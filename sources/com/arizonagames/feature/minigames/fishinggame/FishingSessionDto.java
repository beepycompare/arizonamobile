package com.arizonagames.feature.minigames.fishinggame;

import kotlin.Metadata;
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/arizonagames/feature/minigames/fishinggame/FishingSessionDto;", "", "sessionId", "", "<init>", "(J)V", "getSessionId", "()J", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "fishing-game"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class FishingSessionDto {
    private final long sessionId;

    public static FishingSessionDto copy$default(FishingSessionDto fishingSessionDto, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = fishingSessionDto.sessionId;
        }
        return fishingSessionDto.copy(j);
    }

    public final long component1() {
        return this.sessionId;
    }

    public final FishingSessionDto copy(long j) {
        return new FishingSessionDto(j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FishingSessionDto) && this.sessionId == ((FishingSessionDto) obj).sessionId;
    }

    public int hashCode() {
        return Long.hashCode(this.sessionId);
    }

    public String toString() {
        return "FishingSessionDto(sessionId=" + this.sessionId + ")";
    }

    public FishingSessionDto(long j) {
        this.sessionId = j;
    }

    public final long getSessionId() {
        return this.sessionId;
    }
}

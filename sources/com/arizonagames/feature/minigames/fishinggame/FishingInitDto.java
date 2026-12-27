package com.arizonagames.feature.minigames.fishinggame;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J&\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0005HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/arizonagames/feature/minigames/fishinggame/FishingInitDto;", "", "sessionId", "", "difficulty", "", "<init>", "(Ljava/lang/Long;Ljava/lang/String;)V", "getSessionId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getDifficulty", "()Ljava/lang/String;", "component1", "component2", "copy", "(Ljava/lang/Long;Ljava/lang/String;)Lcom/arizonagames/feature/minigames/fishinggame/FishingInitDto;", "equals", "", "other", "hashCode", "", "toString", "fishing-game"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class FishingInitDto {
    private final String difficulty;
    private final Long sessionId;

    public FishingInitDto() {
        this(null, null, 3, null);
    }

    public static FishingInitDto copy$default(FishingInitDto fishingInitDto, Long l, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            l = fishingInitDto.sessionId;
        }
        if ((i & 2) != 0) {
            str = fishingInitDto.difficulty;
        }
        return fishingInitDto.copy(l, str);
    }

    public final Long component1() {
        return this.sessionId;
    }

    public final String component2() {
        return this.difficulty;
    }

    public final FishingInitDto copy(Long l, String str) {
        return new FishingInitDto(l, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FishingInitDto) {
            FishingInitDto fishingInitDto = (FishingInitDto) obj;
            return Intrinsics.areEqual(this.sessionId, fishingInitDto.sessionId) && Intrinsics.areEqual(this.difficulty, fishingInitDto.difficulty);
        }
        return false;
    }

    public int hashCode() {
        Long l = this.sessionId;
        int hashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.difficulty;
        return hashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        Long l = this.sessionId;
        return "FishingInitDto(sessionId=" + l + ", difficulty=" + this.difficulty + ")";
    }

    public FishingInitDto(Long l, String str) {
        this.sessionId = l;
        this.difficulty = str;
    }

    public FishingInitDto(Long l, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : l, (i & 2) != 0 ? null : str);
    }

    public final Long getSessionId() {
        return this.sessionId;
    }

    public final String getDifficulty() {
        return this.difficulty;
    }
}

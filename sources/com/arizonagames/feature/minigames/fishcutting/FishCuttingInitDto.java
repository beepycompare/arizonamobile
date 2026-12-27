package com.arizonagames.feature.minigames.fishcutting;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J2\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0005HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/arizonagames/feature/minigames/fishcutting/FishCuttingInitDto;", "", "sessionId", "", "difficulty", "", "fish", "Lcom/arizonagames/feature/minigames/fishcutting/FishCuttingFishDto;", "<init>", "(Ljava/lang/Long;Ljava/lang/String;Lcom/arizonagames/feature/minigames/fishcutting/FishCuttingFishDto;)V", "getSessionId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getDifficulty", "()Ljava/lang/String;", "getFish", "()Lcom/arizonagames/feature/minigames/fishcutting/FishCuttingFishDto;", "component1", "component2", "component3", "copy", "(Ljava/lang/Long;Ljava/lang/String;Lcom/arizonagames/feature/minigames/fishcutting/FishCuttingFishDto;)Lcom/arizonagames/feature/minigames/fishcutting/FishCuttingInitDto;", "equals", "", "other", "hashCode", "", "toString", "fish-cutting"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class FishCuttingInitDto {
    private final String difficulty;
    private final FishCuttingFishDto fish;
    private final Long sessionId;

    public FishCuttingInitDto() {
        this(null, null, null, 7, null);
    }

    public static FishCuttingInitDto copy$default(FishCuttingInitDto fishCuttingInitDto, Long l, String str, FishCuttingFishDto fishCuttingFishDto, int i, Object obj) {
        if ((i & 1) != 0) {
            l = fishCuttingInitDto.sessionId;
        }
        if ((i & 2) != 0) {
            str = fishCuttingInitDto.difficulty;
        }
        if ((i & 4) != 0) {
            fishCuttingFishDto = fishCuttingInitDto.fish;
        }
        return fishCuttingInitDto.copy(l, str, fishCuttingFishDto);
    }

    public final Long component1() {
        return this.sessionId;
    }

    public final String component2() {
        return this.difficulty;
    }

    public final FishCuttingFishDto component3() {
        return this.fish;
    }

    public final FishCuttingInitDto copy(Long l, String str, FishCuttingFishDto fishCuttingFishDto) {
        return new FishCuttingInitDto(l, str, fishCuttingFishDto);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FishCuttingInitDto) {
            FishCuttingInitDto fishCuttingInitDto = (FishCuttingInitDto) obj;
            return Intrinsics.areEqual(this.sessionId, fishCuttingInitDto.sessionId) && Intrinsics.areEqual(this.difficulty, fishCuttingInitDto.difficulty) && Intrinsics.areEqual(this.fish, fishCuttingInitDto.fish);
        }
        return false;
    }

    public int hashCode() {
        Long l = this.sessionId;
        int hashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.difficulty;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        FishCuttingFishDto fishCuttingFishDto = this.fish;
        return hashCode2 + (fishCuttingFishDto != null ? fishCuttingFishDto.hashCode() : 0);
    }

    public String toString() {
        Long l = this.sessionId;
        String str = this.difficulty;
        return "FishCuttingInitDto(sessionId=" + l + ", difficulty=" + str + ", fish=" + this.fish + ")";
    }

    public FishCuttingInitDto(Long l, String str, FishCuttingFishDto fishCuttingFishDto) {
        this.sessionId = l;
        this.difficulty = str;
        this.fish = fishCuttingFishDto;
    }

    public FishCuttingInitDto(Long l, String str, FishCuttingFishDto fishCuttingFishDto, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : l, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : fishCuttingFishDto);
    }

    public final Long getSessionId() {
        return this.sessionId;
    }

    public final String getDifficulty() {
        return this.difficulty;
    }

    public final FishCuttingFishDto getFish() {
        return this.fish;
    }
}

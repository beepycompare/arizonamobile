package com.arizonagames.feature.minigames.fishinggame;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J2\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0014\u0010\u0016\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0007HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/arizonagames/feature/minigames/fishinggame/FishingResultDto;", "", "accepted", "", "catch", "Lcom/arizonagames/feature/minigames/fishinggame/FishingCatchDto;", "reason", "", "<init>", "(Ljava/lang/Boolean;Lcom/arizonagames/feature/minigames/fishinggame/FishingCatchDto;Ljava/lang/String;)V", "getAccepted", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getCatch", "()Lcom/arizonagames/feature/minigames/fishinggame/FishingCatchDto;", "getReason", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "(Ljava/lang/Boolean;Lcom/arizonagames/feature/minigames/fishinggame/FishingCatchDto;Ljava/lang/String;)Lcom/arizonagames/feature/minigames/fishinggame/FishingResultDto;", "equals", "other", "hashCode", "", "toString", "fishing-game"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class FishingResultDto {
    private final Boolean accepted;
    private final FishingCatchDto f47catch;
    private final String reason;

    public FishingResultDto() {
        this(null, null, null, 7, null);
    }

    public static FishingResultDto copy$default(FishingResultDto fishingResultDto, Boolean bool, FishingCatchDto fishingCatchDto, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = fishingResultDto.accepted;
        }
        if ((i & 2) != 0) {
            fishingCatchDto = fishingResultDto.f47catch;
        }
        if ((i & 4) != 0) {
            str = fishingResultDto.reason;
        }
        return fishingResultDto.copy(bool, fishingCatchDto, str);
    }

    public final Boolean component1() {
        return this.accepted;
    }

    public final FishingCatchDto component2() {
        return this.f47catch;
    }

    public final String component3() {
        return this.reason;
    }

    public final FishingResultDto copy(Boolean bool, FishingCatchDto fishingCatchDto, String str) {
        return new FishingResultDto(bool, fishingCatchDto, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FishingResultDto) {
            FishingResultDto fishingResultDto = (FishingResultDto) obj;
            return Intrinsics.areEqual(this.accepted, fishingResultDto.accepted) && Intrinsics.areEqual(this.f47catch, fishingResultDto.f47catch) && Intrinsics.areEqual(this.reason, fishingResultDto.reason);
        }
        return false;
    }

    public int hashCode() {
        Boolean bool = this.accepted;
        int hashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        FishingCatchDto fishingCatchDto = this.f47catch;
        int hashCode2 = (hashCode + (fishingCatchDto == null ? 0 : fishingCatchDto.hashCode())) * 31;
        String str = this.reason;
        return hashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        Boolean bool = this.accepted;
        FishingCatchDto fishingCatchDto = this.f47catch;
        return "FishingResultDto(accepted=" + bool + ", catch=" + fishingCatchDto + ", reason=" + this.reason + ")";
    }

    public FishingResultDto(Boolean bool, FishingCatchDto fishingCatchDto, String str) {
        this.accepted = bool;
        this.f47catch = fishingCatchDto;
        this.reason = str;
    }

    public FishingResultDto(Boolean bool, FishingCatchDto fishingCatchDto, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : bool, (i & 2) != 0 ? null : fishingCatchDto, (i & 4) != 0 ? null : str);
    }

    public final Boolean getAccepted() {
        return this.accepted;
    }

    public final FishingCatchDto getCatch() {
        return this.f47catch;
    }

    public final String getReason() {
        return this.reason;
    }
}

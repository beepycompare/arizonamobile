package com.arizonagames.feature.minigames.fishinggame;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003JE\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\bHÆ\u0001J\u0014\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010 \u001a\u00020\bHÖ\u0081\u0004J\n\u0010!\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013¨\u0006\""}, d2 = {"Lcom/arizonagames/feature/minigames/fishinggame/FishingFinishDto;", "", "sessionId", "", "result", "", "elapsedMs", "hitsTotal", "", "hitsInZone", "hitsPrecise", "<init>", "(JLjava/lang/String;JIII)V", "getSessionId", "()J", "getResult", "()Ljava/lang/String;", "getElapsedMs", "getHitsTotal", "()I", "getHitsInZone", "getHitsPrecise", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "fishing-game"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class FishingFinishDto {
    private final long elapsedMs;
    private final int hitsInZone;
    private final int hitsPrecise;
    private final int hitsTotal;
    private final String result;
    private final long sessionId;

    public static FishingFinishDto copy$default(FishingFinishDto fishingFinishDto, long j, String str, long j2, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            j = fishingFinishDto.sessionId;
        }
        long j3 = j;
        if ((i4 & 2) != 0) {
            str = fishingFinishDto.result;
        }
        String str2 = str;
        if ((i4 & 4) != 0) {
            j2 = fishingFinishDto.elapsedMs;
        }
        long j4 = j2;
        if ((i4 & 8) != 0) {
            i = fishingFinishDto.hitsTotal;
        }
        return fishingFinishDto.copy(j3, str2, j4, i, (i4 & 16) != 0 ? fishingFinishDto.hitsInZone : i2, (i4 & 32) != 0 ? fishingFinishDto.hitsPrecise : i3);
    }

    public final long component1() {
        return this.sessionId;
    }

    public final String component2() {
        return this.result;
    }

    public final long component3() {
        return this.elapsedMs;
    }

    public final int component4() {
        return this.hitsTotal;
    }

    public final int component5() {
        return this.hitsInZone;
    }

    public final int component6() {
        return this.hitsPrecise;
    }

    public final FishingFinishDto copy(long j, String result, long j2, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(result, "result");
        return new FishingFinishDto(j, result, j2, i, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FishingFinishDto) {
            FishingFinishDto fishingFinishDto = (FishingFinishDto) obj;
            return this.sessionId == fishingFinishDto.sessionId && Intrinsics.areEqual(this.result, fishingFinishDto.result) && this.elapsedMs == fishingFinishDto.elapsedMs && this.hitsTotal == fishingFinishDto.hitsTotal && this.hitsInZone == fishingFinishDto.hitsInZone && this.hitsPrecise == fishingFinishDto.hitsPrecise;
        }
        return false;
    }

    public int hashCode() {
        return (((((((((Long.hashCode(this.sessionId) * 31) + this.result.hashCode()) * 31) + Long.hashCode(this.elapsedMs)) * 31) + Integer.hashCode(this.hitsTotal)) * 31) + Integer.hashCode(this.hitsInZone)) * 31) + Integer.hashCode(this.hitsPrecise);
    }

    public String toString() {
        long j = this.sessionId;
        String str = this.result;
        long j2 = this.elapsedMs;
        int i = this.hitsTotal;
        int i2 = this.hitsInZone;
        return "FishingFinishDto(sessionId=" + j + ", result=" + str + ", elapsedMs=" + j2 + ", hitsTotal=" + i + ", hitsInZone=" + i2 + ", hitsPrecise=" + this.hitsPrecise + ")";
    }

    public FishingFinishDto(long j, String result, long j2, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.sessionId = j;
        this.result = result;
        this.elapsedMs = j2;
        this.hitsTotal = i;
        this.hitsInZone = i2;
        this.hitsPrecise = i3;
    }

    public final long getSessionId() {
        return this.sessionId;
    }

    public final String getResult() {
        return this.result;
    }

    public final long getElapsedMs() {
        return this.elapsedMs;
    }

    public final int getHitsTotal() {
        return this.hitsTotal;
    }

    public final int getHitsInZone() {
        return this.hitsInZone;
    }

    public final int getHitsPrecise() {
        return this.hitsPrecise;
    }
}

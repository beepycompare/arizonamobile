package com.arizonagames.feature.minigames.fishcutting;

import com.arizonagames.feature.minigames.fishcutting.model.FishCuttingSession;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0080\b\u0018\u0000 %2\u00020\u0001:\u0001%B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\tHÆ\u0003J\t\u0010\u001d\u001a\u00020\tHÆ\u0003J\t\u0010\u001e\u001a\u00020\tHÆ\u0003JO\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\tHÆ\u0001J\u0014\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010#\u001a\u00020\tHÖ\u0081\u0004J\n\u0010$\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015¨\u0006&"}, d2 = {"Lcom/arizonagames/feature/minigames/fishcutting/FishCuttingFinishDto;", "", "sessionId", "", "result", "", "reason", "elapsedMs", "quality", "", "mistakes", "slashes", "<init>", "(JLjava/lang/String;Ljava/lang/String;JIII)V", "getSessionId", "()J", "getResult", "()Ljava/lang/String;", "getReason", "getElapsedMs", "getQuality", "()I", "getMistakes", "getSlashes", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "Companion", "fish-cutting"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class FishCuttingFinishDto {
    public static final Companion Companion = new Companion(null);
    private final long elapsedMs;
    private final int mistakes;
    private final int quality;
    private final String reason;
    private final String result;
    private final long sessionId;
    private final int slashes;

    public static FishCuttingFinishDto copy$default(FishCuttingFinishDto fishCuttingFinishDto, long j, String str, String str2, long j2, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            j = fishCuttingFinishDto.sessionId;
        }
        long j3 = j;
        if ((i4 & 2) != 0) {
            str = fishCuttingFinishDto.result;
        }
        String str3 = str;
        if ((i4 & 4) != 0) {
            str2 = fishCuttingFinishDto.reason;
        }
        return fishCuttingFinishDto.copy(j3, str3, str2, (i4 & 8) != 0 ? fishCuttingFinishDto.elapsedMs : j2, (i4 & 16) != 0 ? fishCuttingFinishDto.quality : i, (i4 & 32) != 0 ? fishCuttingFinishDto.mistakes : i2, (i4 & 64) != 0 ? fishCuttingFinishDto.slashes : i3);
    }

    public final long component1() {
        return this.sessionId;
    }

    public final String component2() {
        return this.result;
    }

    public final String component3() {
        return this.reason;
    }

    public final long component4() {
        return this.elapsedMs;
    }

    public final int component5() {
        return this.quality;
    }

    public final int component6() {
        return this.mistakes;
    }

    public final int component7() {
        return this.slashes;
    }

    public final FishCuttingFinishDto copy(long j, String result, String reason, long j2, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(reason, "reason");
        return new FishCuttingFinishDto(j, result, reason, j2, i, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FishCuttingFinishDto) {
            FishCuttingFinishDto fishCuttingFinishDto = (FishCuttingFinishDto) obj;
            return this.sessionId == fishCuttingFinishDto.sessionId && Intrinsics.areEqual(this.result, fishCuttingFinishDto.result) && Intrinsics.areEqual(this.reason, fishCuttingFinishDto.reason) && this.elapsedMs == fishCuttingFinishDto.elapsedMs && this.quality == fishCuttingFinishDto.quality && this.mistakes == fishCuttingFinishDto.mistakes && this.slashes == fishCuttingFinishDto.slashes;
        }
        return false;
    }

    public int hashCode() {
        return (((((((((((Long.hashCode(this.sessionId) * 31) + this.result.hashCode()) * 31) + this.reason.hashCode()) * 31) + Long.hashCode(this.elapsedMs)) * 31) + Integer.hashCode(this.quality)) * 31) + Integer.hashCode(this.mistakes)) * 31) + Integer.hashCode(this.slashes);
    }

    public String toString() {
        long j = this.sessionId;
        String str = this.result;
        String str2 = this.reason;
        long j2 = this.elapsedMs;
        int i = this.quality;
        int i2 = this.mistakes;
        return "FishCuttingFinishDto(sessionId=" + j + ", result=" + str + ", reason=" + str2 + ", elapsedMs=" + j2 + ", quality=" + i + ", mistakes=" + i2 + ", slashes=" + this.slashes + ")";
    }

    public FishCuttingFinishDto(long j, String result, String reason, long j2, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.sessionId = j;
        this.result = result;
        this.reason = reason;
        this.elapsedMs = j2;
        this.quality = i;
        this.mistakes = i2;
        this.slashes = i3;
    }

    public final long getSessionId() {
        return this.sessionId;
    }

    public final String getResult() {
        return this.result;
    }

    public final String getReason() {
        return this.reason;
    }

    public final long getElapsedMs() {
        return this.elapsedMs;
    }

    public final int getQuality() {
        return this.quality;
    }

    public final int getMistakes() {
        return this.mistakes;
    }

    public final int getSlashes() {
        return this.slashes;
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b¨\u0006\r"}, d2 = {"Lcom/arizonagames/feature/minigames/fishcutting/FishCuttingFinishDto$Companion;", "", "<init>", "()V", "of", "Lcom/arizonagames/feature/minigames/fishcutting/FishCuttingFinishDto;", "sessionId", "", "session", "Lcom/arizonagames/feature/minigames/fishcutting/model/FishCuttingSession;", "result", "", "reason", "fish-cutting"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final FishCuttingFinishDto of(long j, FishCuttingSession session, String result, String reason) {
            Intrinsics.checkNotNullParameter(session, "session");
            Intrinsics.checkNotNullParameter(result, "result");
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new FishCuttingFinishDto(j, result, reason, MathKt.roundToLong(session.getElapsed() * 1000.0d), MathKt.roundToInt(session.getQuality()), session.getErrors(), session.getSlashes());
        }
    }
}

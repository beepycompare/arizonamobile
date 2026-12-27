package com.arizonagames.feature.minigames.fishinggame;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000fJ.\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/arizonagames/feature/minigames/fishinggame/FishingSoundDto;", "", "sessionId", "", "sound", "", "volume", "", "<init>", "(JLjava/lang/String;Ljava/lang/Float;)V", "getSessionId", "()J", "getSound", "()Ljava/lang/String;", "getVolume", "()Ljava/lang/Float;", "Ljava/lang/Float;", "component1", "component2", "component3", "copy", "(JLjava/lang/String;Ljava/lang/Float;)Lcom/arizonagames/feature/minigames/fishinggame/FishingSoundDto;", "equals", "", "other", "hashCode", "", "toString", "fishing-game"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class FishingSoundDto {
    private final long sessionId;
    private final String sound;
    private final Float volume;

    public static FishingSoundDto copy$default(FishingSoundDto fishingSoundDto, long j, String str, Float f, int i, Object obj) {
        if ((i & 1) != 0) {
            j = fishingSoundDto.sessionId;
        }
        if ((i & 2) != 0) {
            str = fishingSoundDto.sound;
        }
        if ((i & 4) != 0) {
            f = fishingSoundDto.volume;
        }
        return fishingSoundDto.copy(j, str, f);
    }

    public final long component1() {
        return this.sessionId;
    }

    public final String component2() {
        return this.sound;
    }

    public final Float component3() {
        return this.volume;
    }

    public final FishingSoundDto copy(long j, String sound, Float f) {
        Intrinsics.checkNotNullParameter(sound, "sound");
        return new FishingSoundDto(j, sound, f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FishingSoundDto) {
            FishingSoundDto fishingSoundDto = (FishingSoundDto) obj;
            return this.sessionId == fishingSoundDto.sessionId && Intrinsics.areEqual(this.sound, fishingSoundDto.sound) && Intrinsics.areEqual((Object) this.volume, (Object) fishingSoundDto.volume);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((Long.hashCode(this.sessionId) * 31) + this.sound.hashCode()) * 31;
        Float f = this.volume;
        return hashCode + (f == null ? 0 : f.hashCode());
    }

    public String toString() {
        long j = this.sessionId;
        String str = this.sound;
        return "FishingSoundDto(sessionId=" + j + ", sound=" + str + ", volume=" + this.volume + ")";
    }

    public FishingSoundDto(long j, String sound, Float f) {
        Intrinsics.checkNotNullParameter(sound, "sound");
        this.sessionId = j;
        this.sound = sound;
        this.volume = f;
    }

    public FishingSoundDto(long j, String str, Float f, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, str, (i & 4) != 0 ? null : f);
    }

    public final long getSessionId() {
        return this.sessionId;
    }

    public final String getSound() {
        return this.sound;
    }

    public final Float getVolume() {
        return this.volume;
    }
}

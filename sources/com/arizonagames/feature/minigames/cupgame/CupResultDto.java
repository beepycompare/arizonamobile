package com.arizonagames.feature.minigames.cupgame;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001d\b\u0080\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0015J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\nHÆ\u0003JV\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\"J\u0014\u0010#\u001a\u00020\u00072\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010%\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010&\u001a\u00020\nHÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0017\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019¨\u0006'"}, d2 = {"Lcom/arizonagames/feature/minigames/cupgame/CupResultDto;", "", "gameId", "", "round", "", "correct", "", "position", "final", "", "reason", "<init>", "(Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "getGameId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getRound", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCorrect", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getPosition", "getFinal", "()Ljava/lang/String;", "getReason", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lcom/arizonagames/feature/minigames/cupgame/CupResultDto;", "equals", "other", "hashCode", "toString", "cup-game"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class CupResultDto {
    private final Boolean correct;
    private final String f46final;
    private final Long gameId;
    private final Integer position;
    private final String reason;
    private final Integer round;

    public CupResultDto() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static CupResultDto copy$default(CupResultDto cupResultDto, Long l, Integer num, Boolean bool, Integer num2, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            l = cupResultDto.gameId;
        }
        if ((i & 2) != 0) {
            num = cupResultDto.round;
        }
        if ((i & 4) != 0) {
            bool = cupResultDto.correct;
        }
        if ((i & 8) != 0) {
            num2 = cupResultDto.position;
        }
        if ((i & 16) != 0) {
            str = cupResultDto.f46final;
        }
        if ((i & 32) != 0) {
            str2 = cupResultDto.reason;
        }
        String str3 = str;
        String str4 = str2;
        return cupResultDto.copy(l, num, bool, num2, str3, str4);
    }

    public final Long component1() {
        return this.gameId;
    }

    public final Integer component2() {
        return this.round;
    }

    public final Boolean component3() {
        return this.correct;
    }

    public final Integer component4() {
        return this.position;
    }

    public final String component5() {
        return this.f46final;
    }

    public final String component6() {
        return this.reason;
    }

    public final CupResultDto copy(Long l, Integer num, Boolean bool, Integer num2, String str, String str2) {
        return new CupResultDto(l, num, bool, num2, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CupResultDto) {
            CupResultDto cupResultDto = (CupResultDto) obj;
            return Intrinsics.areEqual(this.gameId, cupResultDto.gameId) && Intrinsics.areEqual(this.round, cupResultDto.round) && Intrinsics.areEqual(this.correct, cupResultDto.correct) && Intrinsics.areEqual(this.position, cupResultDto.position) && Intrinsics.areEqual(this.f46final, cupResultDto.f46final) && Intrinsics.areEqual(this.reason, cupResultDto.reason);
        }
        return false;
    }

    public int hashCode() {
        Long l = this.gameId;
        int hashCode = (l == null ? 0 : l.hashCode()) * 31;
        Integer num = this.round;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.correct;
        int hashCode3 = (hashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num2 = this.position;
        int hashCode4 = (hashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.f46final;
        int hashCode5 = (hashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.reason;
        return hashCode5 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        Long l = this.gameId;
        Integer num = this.round;
        Boolean bool = this.correct;
        Integer num2 = this.position;
        String str = this.f46final;
        return "CupResultDto(gameId=" + l + ", round=" + num + ", correct=" + bool + ", position=" + num2 + ", final=" + str + ", reason=" + this.reason + ")";
    }

    public CupResultDto(Long l, Integer num, Boolean bool, Integer num2, String str, String str2) {
        this.gameId = l;
        this.round = num;
        this.correct = bool;
        this.position = num2;
        this.f46final = str;
        this.reason = str2;
    }

    public CupResultDto(Long l, Integer num, Boolean bool, Integer num2, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : l, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : bool, (i & 8) != 0 ? null : num2, (i & 16) != 0 ? null : str, (i & 32) != 0 ? null : str2);
    }

    public final Long getGameId() {
        return this.gameId;
    }

    public final Integer getRound() {
        return this.round;
    }

    public final Boolean getCorrect() {
        return this.correct;
    }

    public final Integer getPosition() {
        return this.position;
    }

    public final String getFinal() {
        return this.f46final;
    }

    public final String getReason() {
        return this.reason;
    }
}

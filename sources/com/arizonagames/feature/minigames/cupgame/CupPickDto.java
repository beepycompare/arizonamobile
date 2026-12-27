package com.arizonagames.feature.minigames.cupgame;

import kotlin.Metadata;
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/arizonagames/feature/minigames/cupgame/CupPickDto;", "", "gameId", "", "round", "", "position", "<init>", "(JII)V", "getGameId", "()J", "getRound", "()I", "getPosition", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "cup-game"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class CupPickDto {
    private final long gameId;
    private final int position;
    private final int round;

    public static CupPickDto copy$default(CupPickDto cupPickDto, long j, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            j = cupPickDto.gameId;
        }
        if ((i3 & 2) != 0) {
            i = cupPickDto.round;
        }
        if ((i3 & 4) != 0) {
            i2 = cupPickDto.position;
        }
        return cupPickDto.copy(j, i, i2);
    }

    public final long component1() {
        return this.gameId;
    }

    public final int component2() {
        return this.round;
    }

    public final int component3() {
        return this.position;
    }

    public final CupPickDto copy(long j, int i, int i2) {
        return new CupPickDto(j, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CupPickDto) {
            CupPickDto cupPickDto = (CupPickDto) obj;
            return this.gameId == cupPickDto.gameId && this.round == cupPickDto.round && this.position == cupPickDto.position;
        }
        return false;
    }

    public int hashCode() {
        return (((Long.hashCode(this.gameId) * 31) + Integer.hashCode(this.round)) * 31) + Integer.hashCode(this.position);
    }

    public String toString() {
        long j = this.gameId;
        int i = this.round;
        return "CupPickDto(gameId=" + j + ", round=" + i + ", position=" + this.position + ")";
    }

    public CupPickDto(long j, int i, int i2) {
        this.gameId = j;
        this.round = i;
        this.position = i2;
    }

    public final long getGameId() {
        return this.gameId;
    }

    public final int getPosition() {
        return this.position;
    }

    public final int getRound() {
        return this.round;
    }
}

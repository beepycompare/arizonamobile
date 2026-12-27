package com.arizonagames.feature.minigames.media.protocol;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B1\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003J8\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\f\u0010\nR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/arizonagames/feature/minigames/media/protocol/BoardEvent;", "", "boardId", "", "previousBoardId", "cards", "", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;)V", "getBoardId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPreviousBoardId", "getCards", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;)Lcom/arizonagames/feature/minigames/media/protocol/BoardEvent;", "equals", "", "other", "hashCode", "toString", "", "media"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class BoardEvent {
    private final Integer boardId;
    private final List<Integer> cards;
    private final Integer previousBoardId;

    public BoardEvent() {
        this(null, null, null, 7, null);
    }

    public static BoardEvent copy$default(BoardEvent boardEvent, Integer num, Integer num2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            num = boardEvent.boardId;
        }
        if ((i & 2) != 0) {
            num2 = boardEvent.previousBoardId;
        }
        if ((i & 4) != 0) {
            list = boardEvent.cards;
        }
        return boardEvent.copy(num, num2, list);
    }

    public final Integer component1() {
        return this.boardId;
    }

    public final Integer component2() {
        return this.previousBoardId;
    }

    public final List<Integer> component3() {
        return this.cards;
    }

    public final BoardEvent copy(Integer num, Integer num2, List<Integer> list) {
        return new BoardEvent(num, num2, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BoardEvent) {
            BoardEvent boardEvent = (BoardEvent) obj;
            return Intrinsics.areEqual(this.boardId, boardEvent.boardId) && Intrinsics.areEqual(this.previousBoardId, boardEvent.previousBoardId) && Intrinsics.areEqual(this.cards, boardEvent.cards);
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.boardId;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.previousBoardId;
        int hashCode2 = (hashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        List<Integer> list = this.cards;
        return hashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        Integer num = this.boardId;
        Integer num2 = this.previousBoardId;
        return "BoardEvent(boardId=" + num + ", previousBoardId=" + num2 + ", cards=" + this.cards + ")";
    }

    public BoardEvent(Integer num, Integer num2, List<Integer> list) {
        this.boardId = num;
        this.previousBoardId = num2;
        this.cards = list;
    }

    public BoardEvent(Integer num, Integer num2, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2, (i & 4) != 0 ? null : list);
    }

    public final Integer getBoardId() {
        return this.boardId;
    }

    public final Integer getPreviousBoardId() {
        return this.previousBoardId;
    }

    public final List<Integer> getCards() {
        return this.cards;
    }
}

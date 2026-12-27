package com.arizonagames.feature.minigames.media.protocol;

import kotlin.Metadata;
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/arizonagames/feature/minigames/media/protocol/RequestBoardRequest;", "", "boardId", "", "<init>", "(I)V", "getBoardId", "()I", "component1", "copy", "equals", "", "other", "hashCode", "toString", "", "media"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class RequestBoardRequest {
    private final int boardId;

    public static RequestBoardRequest copy$default(RequestBoardRequest requestBoardRequest, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = requestBoardRequest.boardId;
        }
        return requestBoardRequest.copy(i);
    }

    public final int component1() {
        return this.boardId;
    }

    public final RequestBoardRequest copy(int i) {
        return new RequestBoardRequest(i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof RequestBoardRequest) && this.boardId == ((RequestBoardRequest) obj).boardId;
    }

    public int hashCode() {
        return Integer.hashCode(this.boardId);
    }

    public String toString() {
        return "RequestBoardRequest(boardId=" + this.boardId + ")";
    }

    public RequestBoardRequest(int i) {
        this.boardId = i;
    }

    public final int getBoardId() {
        return this.boardId;
    }
}

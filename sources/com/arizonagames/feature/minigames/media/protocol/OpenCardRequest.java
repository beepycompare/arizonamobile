package com.arizonagames.feature.minigames.media.protocol;

import com.arizona.launcher.UpdateServiceContract;
import kotlin.Metadata;
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/arizonagames/feature/minigames/media/protocol/OpenCardRequest;", "", "boardId", "", "cardId", UpdateServiceContract.BundleKey.REQUEST_ID, "<init>", "(III)V", "getBoardId", "()I", "getCardId", "getRequestId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "media"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class OpenCardRequest {
    private final int boardId;
    private final int cardId;
    private final int requestId;

    public static OpenCardRequest copy$default(OpenCardRequest openCardRequest, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = openCardRequest.boardId;
        }
        if ((i4 & 2) != 0) {
            i2 = openCardRequest.cardId;
        }
        if ((i4 & 4) != 0) {
            i3 = openCardRequest.requestId;
        }
        return openCardRequest.copy(i, i2, i3);
    }

    public final int component1() {
        return this.boardId;
    }

    public final int component2() {
        return this.cardId;
    }

    public final int component3() {
        return this.requestId;
    }

    public final OpenCardRequest copy(int i, int i2, int i3) {
        return new OpenCardRequest(i, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OpenCardRequest) {
            OpenCardRequest openCardRequest = (OpenCardRequest) obj;
            return this.boardId == openCardRequest.boardId && this.cardId == openCardRequest.cardId && this.requestId == openCardRequest.requestId;
        }
        return false;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.boardId) * 31) + Integer.hashCode(this.cardId)) * 31) + Integer.hashCode(this.requestId);
    }

    public String toString() {
        int i = this.boardId;
        int i2 = this.cardId;
        return "OpenCardRequest(boardId=" + i + ", cardId=" + i2 + ", requestId=" + this.requestId + ")";
    }

    public OpenCardRequest(int i, int i2, int i3) {
        this.boardId = i;
        this.cardId = i2;
        this.requestId = i3;
    }

    public final int getBoardId() {
        return this.boardId;
    }

    public final int getCardId() {
        return this.cardId;
    }

    public final int getRequestId() {
        return this.requestId;
    }
}

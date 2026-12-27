package com.arizonagames.feature.minigames.media.model;

import kotlin.Metadata;
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\n\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/arizonagames/feature/minigames/media/model/MediaProgress;", "", "foundPairs", "", "totalPairs", "<init>", "(II)V", "getFoundPairs", "()I", "getTotalPairs", "percent", "getPercent", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "media"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class MediaProgress {
    private final int foundPairs;
    private final int totalPairs;

    public static MediaProgress copy$default(MediaProgress mediaProgress, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = mediaProgress.foundPairs;
        }
        if ((i3 & 2) != 0) {
            i2 = mediaProgress.totalPairs;
        }
        return mediaProgress.copy(i, i2);
    }

    public final int component1() {
        return this.foundPairs;
    }

    public final int component2() {
        return this.totalPairs;
    }

    public final MediaProgress copy(int i, int i2) {
        return new MediaProgress(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MediaProgress) {
            MediaProgress mediaProgress = (MediaProgress) obj;
            return this.foundPairs == mediaProgress.foundPairs && this.totalPairs == mediaProgress.totalPairs;
        }
        return false;
    }

    public int hashCode() {
        return (Integer.hashCode(this.foundPairs) * 31) + Integer.hashCode(this.totalPairs);
    }

    public String toString() {
        int i = this.foundPairs;
        return "MediaProgress(foundPairs=" + i + ", totalPairs=" + this.totalPairs + ")";
    }

    public MediaProgress(int i, int i2) {
        this.foundPairs = i;
        this.totalPairs = i2;
    }

    public final int getFoundPairs() {
        return this.foundPairs;
    }

    public final int getTotalPairs() {
        return this.totalPairs;
    }

    public final int getPercent() {
        int i = this.totalPairs;
        if (i > 0) {
            return (this.foundPairs * 100) / i;
        }
        return 0;
    }
}

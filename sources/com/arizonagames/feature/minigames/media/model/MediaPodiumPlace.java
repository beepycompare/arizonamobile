package com.arizonagames.feature.minigames.media.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/arizonagames/feature/minigames/media/model/MediaPodiumPlace;", "", "factionId", "", "factionName", "", "<init>", "(ILjava/lang/String;)V", "getFactionId", "()I", "getFactionName", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "media"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class MediaPodiumPlace {
    private final int factionId;
    private final String factionName;

    public static MediaPodiumPlace copy$default(MediaPodiumPlace mediaPodiumPlace, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = mediaPodiumPlace.factionId;
        }
        if ((i2 & 2) != 0) {
            str = mediaPodiumPlace.factionName;
        }
        return mediaPodiumPlace.copy(i, str);
    }

    public final int component1() {
        return this.factionId;
    }

    public final String component2() {
        return this.factionName;
    }

    public final MediaPodiumPlace copy(int i, String factionName) {
        Intrinsics.checkNotNullParameter(factionName, "factionName");
        return new MediaPodiumPlace(i, factionName);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MediaPodiumPlace) {
            MediaPodiumPlace mediaPodiumPlace = (MediaPodiumPlace) obj;
            return this.factionId == mediaPodiumPlace.factionId && Intrinsics.areEqual(this.factionName, mediaPodiumPlace.factionName);
        }
        return false;
    }

    public int hashCode() {
        return (Integer.hashCode(this.factionId) * 31) + this.factionName.hashCode();
    }

    public String toString() {
        int i = this.factionId;
        return "MediaPodiumPlace(factionId=" + i + ", factionName=" + this.factionName + ")";
    }

    public MediaPodiumPlace(int i, String factionName) {
        Intrinsics.checkNotNullParameter(factionName, "factionName");
        this.factionId = i;
        this.factionName = factionName;
    }

    public final int getFactionId() {
        return this.factionId;
    }

    public final String getFactionName() {
        return this.factionName;
    }
}

package com.arizonagames.feature.minigames.media.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/arizonagames/feature/minigames/media/model/MediaMyEdition;", "", "name", "", "editionId", "Lcom/arizonagames/feature/minigames/media/model/MediaEditionId;", "<init>", "(Ljava/lang/String;Lcom/arizonagames/feature/minigames/media/model/MediaEditionId;)V", "getName", "()Ljava/lang/String;", "getEditionId", "()Lcom/arizonagames/feature/minigames/media/model/MediaEditionId;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "media"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class MediaMyEdition {
    private final MediaEditionId editionId;
    private final String name;

    public static MediaMyEdition copy$default(MediaMyEdition mediaMyEdition, String str, MediaEditionId mediaEditionId, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mediaMyEdition.name;
        }
        if ((i & 2) != 0) {
            mediaEditionId = mediaMyEdition.editionId;
        }
        return mediaMyEdition.copy(str, mediaEditionId);
    }

    public final String component1() {
        return this.name;
    }

    public final MediaEditionId component2() {
        return this.editionId;
    }

    public final MediaMyEdition copy(String name, MediaEditionId editionId) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(editionId, "editionId");
        return new MediaMyEdition(name, editionId);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MediaMyEdition) {
            MediaMyEdition mediaMyEdition = (MediaMyEdition) obj;
            return Intrinsics.areEqual(this.name, mediaMyEdition.name) && this.editionId == mediaMyEdition.editionId;
        }
        return false;
    }

    public int hashCode() {
        return (this.name.hashCode() * 31) + this.editionId.hashCode();
    }

    public String toString() {
        String str = this.name;
        return "MediaMyEdition(name=" + str + ", editionId=" + this.editionId + ")";
    }

    public MediaMyEdition(String name, MediaEditionId editionId) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(editionId, "editionId");
        this.name = name;
        this.editionId = editionId;
    }

    public final String getName() {
        return this.name;
    }

    public final MediaEditionId getEditionId() {
        return this.editionId;
    }
}

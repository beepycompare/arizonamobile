package com.arizonagames.feature.minigames.media.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/arizonagames/feature/minigames/media/model/MediaEdition;", "", "editionId", "Lcom/arizonagames/feature/minigames/media/model/MediaEditionId;", "name", "", "stage", "Lcom/arizonagames/feature/minigames/media/model/MediaEditionStage;", "<init>", "(Lcom/arizonagames/feature/minigames/media/model/MediaEditionId;Ljava/lang/String;Lcom/arizonagames/feature/minigames/media/model/MediaEditionStage;)V", "getEditionId", "()Lcom/arizonagames/feature/minigames/media/model/MediaEditionId;", "getName", "()Ljava/lang/String;", "getStage", "()Lcom/arizonagames/feature/minigames/media/model/MediaEditionStage;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "media"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class MediaEdition {
    private final MediaEditionId editionId;
    private final String name;
    private final MediaEditionStage stage;

    public static MediaEdition copy$default(MediaEdition mediaEdition, MediaEditionId mediaEditionId, String str, MediaEditionStage mediaEditionStage, int i, Object obj) {
        if ((i & 1) != 0) {
            mediaEditionId = mediaEdition.editionId;
        }
        if ((i & 2) != 0) {
            str = mediaEdition.name;
        }
        if ((i & 4) != 0) {
            mediaEditionStage = mediaEdition.stage;
        }
        return mediaEdition.copy(mediaEditionId, str, mediaEditionStage);
    }

    public final MediaEditionId component1() {
        return this.editionId;
    }

    public final String component2() {
        return this.name;
    }

    public final MediaEditionStage component3() {
        return this.stage;
    }

    public final MediaEdition copy(MediaEditionId editionId, String name, MediaEditionStage stage) {
        Intrinsics.checkNotNullParameter(editionId, "editionId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(stage, "stage");
        return new MediaEdition(editionId, name, stage);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MediaEdition) {
            MediaEdition mediaEdition = (MediaEdition) obj;
            return this.editionId == mediaEdition.editionId && Intrinsics.areEqual(this.name, mediaEdition.name) && Intrinsics.areEqual(this.stage, mediaEdition.stage);
        }
        return false;
    }

    public int hashCode() {
        return (((this.editionId.hashCode() * 31) + this.name.hashCode()) * 31) + this.stage.hashCode();
    }

    public String toString() {
        MediaEditionId mediaEditionId = this.editionId;
        String str = this.name;
        return "MediaEdition(editionId=" + mediaEditionId + ", name=" + str + ", stage=" + this.stage + ")";
    }

    public MediaEdition(MediaEditionId editionId, String name, MediaEditionStage stage) {
        Intrinsics.checkNotNullParameter(editionId, "editionId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(stage, "stage");
        this.editionId = editionId;
        this.name = name;
        this.stage = stage;
    }

    public final MediaEditionId getEditionId() {
        return this.editionId;
    }

    public final String getName() {
        return this.name;
    }

    public final MediaEditionStage getStage() {
        return this.stage;
    }
}

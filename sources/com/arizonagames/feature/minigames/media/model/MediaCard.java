package com.arizonagames.feature.minigames.media.model;

import com.google.firebase.remoteconfig.RemoteConfigConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/arizonagames/feature/minigames/media/model/MediaCard;", "", RemoteConfigConstants.ResponseFieldKey.STATE, "Lcom/arizonagames/feature/minigames/media/model/MediaCardState;", "face", "Lcom/arizonagames/feature/minigames/media/model/MediaCardFace;", "<init>", "(Lcom/arizonagames/feature/minigames/media/model/MediaCardState;Lcom/arizonagames/feature/minigames/media/model/MediaCardFace;)V", "getState", "()Lcom/arizonagames/feature/minigames/media/model/MediaCardState;", "getFace", "()Lcom/arizonagames/feature/minigames/media/model/MediaCardFace;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "media"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class MediaCard {
    private final MediaCardFace face;
    private final MediaCardState state;

    public static MediaCard copy$default(MediaCard mediaCard, MediaCardState mediaCardState, MediaCardFace mediaCardFace, int i, Object obj) {
        if ((i & 1) != 0) {
            mediaCardState = mediaCard.state;
        }
        if ((i & 2) != 0) {
            mediaCardFace = mediaCard.face;
        }
        return mediaCard.copy(mediaCardState, mediaCardFace);
    }

    public final MediaCardState component1() {
        return this.state;
    }

    public final MediaCardFace component2() {
        return this.face;
    }

    public final MediaCard copy(MediaCardState state, MediaCardFace mediaCardFace) {
        Intrinsics.checkNotNullParameter(state, "state");
        return new MediaCard(state, mediaCardFace);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MediaCard) {
            MediaCard mediaCard = (MediaCard) obj;
            return this.state == mediaCard.state && Intrinsics.areEqual(this.face, mediaCard.face);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = this.state.hashCode() * 31;
        MediaCardFace mediaCardFace = this.face;
        return hashCode + (mediaCardFace == null ? 0 : mediaCardFace.hashCode());
    }

    public String toString() {
        MediaCardState mediaCardState = this.state;
        return "MediaCard(state=" + mediaCardState + ", face=" + this.face + ")";
    }

    public MediaCard(MediaCardState state, MediaCardFace mediaCardFace) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.state = state;
        this.face = mediaCardFace;
    }

    public MediaCard(MediaCardState mediaCardState, MediaCardFace mediaCardFace, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(mediaCardState, (i & 2) != 0 ? null : mediaCardFace);
    }

    public final MediaCardState getState() {
        return this.state;
    }

    public final MediaCardFace getFace() {
        return this.face;
    }
}

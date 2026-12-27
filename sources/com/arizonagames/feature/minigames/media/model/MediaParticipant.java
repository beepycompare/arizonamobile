package com.arizonagames.feature.minigames.media.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001J\u0014\u0010\u0018\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0011R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/arizonagames/feature/minigames/media/model/MediaParticipant;", "", "name", "", "playerId", "", "pairs", "isMe", "", "isLeader", "<init>", "(Ljava/lang/String;IIZZ)V", "getName", "()Ljava/lang/String;", "getPlayerId", "()I", "getPairs", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "media"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class MediaParticipant {
    private final boolean isLeader;
    private final boolean isMe;
    private final String name;
    private final int pairs;
    private final int playerId;

    public static MediaParticipant copy$default(MediaParticipant mediaParticipant, String str, int i, int i2, boolean z, boolean z2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = mediaParticipant.name;
        }
        if ((i3 & 2) != 0) {
            i = mediaParticipant.playerId;
        }
        if ((i3 & 4) != 0) {
            i2 = mediaParticipant.pairs;
        }
        if ((i3 & 8) != 0) {
            z = mediaParticipant.isMe;
        }
        if ((i3 & 16) != 0) {
            z2 = mediaParticipant.isLeader;
        }
        boolean z3 = z2;
        int i4 = i2;
        return mediaParticipant.copy(str, i, i4, z, z3);
    }

    public final String component1() {
        return this.name;
    }

    public final int component2() {
        return this.playerId;
    }

    public final int component3() {
        return this.pairs;
    }

    public final boolean component4() {
        return this.isMe;
    }

    public final boolean component5() {
        return this.isLeader;
    }

    public final MediaParticipant copy(String name, int i, int i2, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new MediaParticipant(name, i, i2, z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MediaParticipant) {
            MediaParticipant mediaParticipant = (MediaParticipant) obj;
            return Intrinsics.areEqual(this.name, mediaParticipant.name) && this.playerId == mediaParticipant.playerId && this.pairs == mediaParticipant.pairs && this.isMe == mediaParticipant.isMe && this.isLeader == mediaParticipant.isLeader;
        }
        return false;
    }

    public int hashCode() {
        return (((((((this.name.hashCode() * 31) + Integer.hashCode(this.playerId)) * 31) + Integer.hashCode(this.pairs)) * 31) + Boolean.hashCode(this.isMe)) * 31) + Boolean.hashCode(this.isLeader);
    }

    public String toString() {
        String str = this.name;
        int i = this.playerId;
        int i2 = this.pairs;
        boolean z = this.isMe;
        return "MediaParticipant(name=" + str + ", playerId=" + i + ", pairs=" + i2 + ", isMe=" + z + ", isLeader=" + this.isLeader + ")";
    }

    public MediaParticipant(String name, int i, int i2, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.playerId = i;
        this.pairs = i2;
        this.isMe = z;
        this.isLeader = z2;
    }

    public MediaParticipant(String str, int i, int i2, boolean z, boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, i2, (i3 & 8) != 0 ? false : z, (i3 & 16) != 0 ? false : z2);
    }

    public final String getName() {
        return this.name;
    }

    public final int getPlayerId() {
        return this.playerId;
    }

    public final int getPairs() {
        return this.pairs;
    }

    public final boolean isMe() {
        return this.isMe;
    }

    public final boolean isLeader() {
        return this.isLeader;
    }
}

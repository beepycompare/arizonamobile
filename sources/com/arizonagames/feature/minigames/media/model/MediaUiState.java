package com.arizonagames.feature.minigames.media.model;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b#\b\u0086\b\u0018\u00002\u00020\u0001Bu\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\t\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\t\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\t\u0010,\u001a\u00020\u0007HÆ\u0003J\u000f\u0010-\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\u000f\u0010.\u001a\b\u0012\u0004\u0012\u00020\f0\tHÆ\u0003J\u000f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u000e0\tHÆ\u0003J\t\u00100\u001a\u00020\u0010HÆ\u0003J\t\u00101\u001a\u00020\u0012HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0016HÆ\u0003J\u0083\u0001\u00104\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\t2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\t2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÆ\u0001J\u0014\u00105\u001a\u00020\u00122\b\u00106\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00107\u001a\u00020\u0010HÖ\u0081\u0004J\n\u00108\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\t¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\t¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010 R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010%R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)¨\u00069"}, d2 = {"Lcom/arizonagames/feature/minigames/media/model/MediaUiState;", "", TypedValues.CycleType.S_WAVE_PERIOD, "", "progress", "Lcom/arizonagames/feature/minigames/media/model/MediaProgress;", "myEdition", "Lcom/arizonagames/feature/minigames/media/model/MediaMyEdition;", "participants", "", "Lcom/arizonagames/feature/minigames/media/model/MediaParticipant;", "otherEditions", "Lcom/arizonagames/feature/minigames/media/model/MediaEdition;", "cards", "Lcom/arizonagames/feature/minigames/media/model/MediaCard;", "boardColumns", "", "isBoardLocked", "", "notice", "Lcom/arizonagames/feature/minigames/media/model/MediaNotice;", "result", "Lcom/arizonagames/feature/minigames/media/model/MediaResult;", "<init>", "(Ljava/lang/String;Lcom/arizonagames/feature/minigames/media/model/MediaProgress;Lcom/arizonagames/feature/minigames/media/model/MediaMyEdition;Ljava/util/List;Ljava/util/List;Ljava/util/List;IZLcom/arizonagames/feature/minigames/media/model/MediaNotice;Lcom/arizonagames/feature/minigames/media/model/MediaResult;)V", "getPeriod", "()Ljava/lang/String;", "getProgress", "()Lcom/arizonagames/feature/minigames/media/model/MediaProgress;", "getMyEdition", "()Lcom/arizonagames/feature/minigames/media/model/MediaMyEdition;", "getParticipants", "()Ljava/util/List;", "getOtherEditions", "getCards", "getBoardColumns", "()I", "()Z", "getNotice", "()Lcom/arizonagames/feature/minigames/media/model/MediaNotice;", "getResult", "()Lcom/arizonagames/feature/minigames/media/model/MediaResult;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "toString", "media"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class MediaUiState {
    private final int boardColumns;
    private final List<MediaCard> cards;
    private final boolean isBoardLocked;
    private final MediaMyEdition myEdition;
    private final MediaNotice notice;
    private final List<MediaEdition> otherEditions;
    private final List<MediaParticipant> participants;
    private final String period;
    private final MediaProgress progress;
    private final MediaResult result;

    public static MediaUiState copy$default(MediaUiState mediaUiState, String str, MediaProgress mediaProgress, MediaMyEdition mediaMyEdition, List list, List list2, List list3, int i, boolean z, MediaNotice mediaNotice, MediaResult mediaResult, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = mediaUiState.period;
        }
        if ((i2 & 2) != 0) {
            mediaProgress = mediaUiState.progress;
        }
        if ((i2 & 4) != 0) {
            mediaMyEdition = mediaUiState.myEdition;
        }
        List<MediaParticipant> list4 = list;
        if ((i2 & 8) != 0) {
            list4 = mediaUiState.participants;
        }
        List<MediaEdition> list5 = list2;
        if ((i2 & 16) != 0) {
            list5 = mediaUiState.otherEditions;
        }
        List<MediaCard> list6 = list3;
        if ((i2 & 32) != 0) {
            list6 = mediaUiState.cards;
        }
        if ((i2 & 64) != 0) {
            i = mediaUiState.boardColumns;
        }
        if ((i2 & 128) != 0) {
            z = mediaUiState.isBoardLocked;
        }
        if ((i2 & 256) != 0) {
            mediaNotice = mediaUiState.notice;
        }
        if ((i2 & 512) != 0) {
            mediaResult = mediaUiState.result;
        }
        MediaNotice mediaNotice2 = mediaNotice;
        MediaResult mediaResult2 = mediaResult;
        int i3 = i;
        boolean z2 = z;
        List list7 = list5;
        List list8 = list6;
        return mediaUiState.copy(str, mediaProgress, mediaMyEdition, list4, list7, list8, i3, z2, mediaNotice2, mediaResult2);
    }

    public final String component1() {
        return this.period;
    }

    public final MediaResult component10() {
        return this.result;
    }

    public final MediaProgress component2() {
        return this.progress;
    }

    public final MediaMyEdition component3() {
        return this.myEdition;
    }

    public final List<MediaParticipant> component4() {
        return this.participants;
    }

    public final List<MediaEdition> component5() {
        return this.otherEditions;
    }

    public final List<MediaCard> component6() {
        return this.cards;
    }

    public final int component7() {
        return this.boardColumns;
    }

    public final boolean component8() {
        return this.isBoardLocked;
    }

    public final MediaNotice component9() {
        return this.notice;
    }

    public final MediaUiState copy(String period, MediaProgress progress, MediaMyEdition myEdition, List<MediaParticipant> participants, List<MediaEdition> otherEditions, List<MediaCard> cards, int i, boolean z, MediaNotice mediaNotice, MediaResult mediaResult) {
        Intrinsics.checkNotNullParameter(period, "period");
        Intrinsics.checkNotNullParameter(progress, "progress");
        Intrinsics.checkNotNullParameter(myEdition, "myEdition");
        Intrinsics.checkNotNullParameter(participants, "participants");
        Intrinsics.checkNotNullParameter(otherEditions, "otherEditions");
        Intrinsics.checkNotNullParameter(cards, "cards");
        return new MediaUiState(period, progress, myEdition, participants, otherEditions, cards, i, z, mediaNotice, mediaResult);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MediaUiState) {
            MediaUiState mediaUiState = (MediaUiState) obj;
            return Intrinsics.areEqual(this.period, mediaUiState.period) && Intrinsics.areEqual(this.progress, mediaUiState.progress) && Intrinsics.areEqual(this.myEdition, mediaUiState.myEdition) && Intrinsics.areEqual(this.participants, mediaUiState.participants) && Intrinsics.areEqual(this.otherEditions, mediaUiState.otherEditions) && Intrinsics.areEqual(this.cards, mediaUiState.cards) && this.boardColumns == mediaUiState.boardColumns && this.isBoardLocked == mediaUiState.isBoardLocked && Intrinsics.areEqual(this.notice, mediaUiState.notice) && Intrinsics.areEqual(this.result, mediaUiState.result);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((((((((((((((this.period.hashCode() * 31) + this.progress.hashCode()) * 31) + this.myEdition.hashCode()) * 31) + this.participants.hashCode()) * 31) + this.otherEditions.hashCode()) * 31) + this.cards.hashCode()) * 31) + Integer.hashCode(this.boardColumns)) * 31) + Boolean.hashCode(this.isBoardLocked)) * 31;
        MediaNotice mediaNotice = this.notice;
        int hashCode2 = (hashCode + (mediaNotice == null ? 0 : mediaNotice.hashCode())) * 31;
        MediaResult mediaResult = this.result;
        return hashCode2 + (mediaResult != null ? mediaResult.hashCode() : 0);
    }

    public String toString() {
        String str = this.period;
        MediaProgress mediaProgress = this.progress;
        MediaMyEdition mediaMyEdition = this.myEdition;
        List<MediaParticipant> list = this.participants;
        List<MediaEdition> list2 = this.otherEditions;
        List<MediaCard> list3 = this.cards;
        int i = this.boardColumns;
        boolean z = this.isBoardLocked;
        MediaNotice mediaNotice = this.notice;
        return "MediaUiState(period=" + str + ", progress=" + mediaProgress + ", myEdition=" + mediaMyEdition + ", participants=" + list + ", otherEditions=" + list2 + ", cards=" + list3 + ", boardColumns=" + i + ", isBoardLocked=" + z + ", notice=" + mediaNotice + ", result=" + this.result + ")";
    }

    public MediaUiState(String period, MediaProgress progress, MediaMyEdition myEdition, List<MediaParticipant> participants, List<MediaEdition> otherEditions, List<MediaCard> cards, int i, boolean z, MediaNotice mediaNotice, MediaResult mediaResult) {
        Intrinsics.checkNotNullParameter(period, "period");
        Intrinsics.checkNotNullParameter(progress, "progress");
        Intrinsics.checkNotNullParameter(myEdition, "myEdition");
        Intrinsics.checkNotNullParameter(participants, "participants");
        Intrinsics.checkNotNullParameter(otherEditions, "otherEditions");
        Intrinsics.checkNotNullParameter(cards, "cards");
        this.period = period;
        this.progress = progress;
        this.myEdition = myEdition;
        this.participants = participants;
        this.otherEditions = otherEditions;
        this.cards = cards;
        this.boardColumns = i;
        this.isBoardLocked = z;
        this.notice = mediaNotice;
        this.result = mediaResult;
    }

    public MediaUiState(String str, MediaProgress mediaProgress, MediaMyEdition mediaMyEdition, List list, List list2, List list3, int i, boolean z, MediaNotice mediaNotice, MediaResult mediaResult, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        MediaResult mediaResult2;
        MediaUiState mediaUiState;
        String str2;
        MediaProgress mediaProgress2;
        MediaMyEdition mediaMyEdition2;
        List list4;
        List list5;
        List list6;
        int i3 = (i2 & 64) != 0 ? 4 : i;
        boolean z2 = (i2 & 128) != 0 ? false : z;
        MediaNotice mediaNotice2 = (i2 & 256) != 0 ? null : mediaNotice;
        if ((i2 & 512) != 0) {
            mediaResult2 = null;
            str2 = str;
            mediaProgress2 = mediaProgress;
            mediaMyEdition2 = mediaMyEdition;
            list4 = list;
            list5 = list2;
            list6 = list3;
            mediaUiState = this;
        } else {
            mediaResult2 = mediaResult;
            mediaUiState = this;
            str2 = str;
            mediaProgress2 = mediaProgress;
            mediaMyEdition2 = mediaMyEdition;
            list4 = list;
            list5 = list2;
            list6 = list3;
        }
        new MediaUiState(str2, mediaProgress2, mediaMyEdition2, list4, list5, list6, i3, z2, mediaNotice2, mediaResult2);
    }

    public final String getPeriod() {
        return this.period;
    }

    public final MediaProgress getProgress() {
        return this.progress;
    }

    public final MediaMyEdition getMyEdition() {
        return this.myEdition;
    }

    public final List<MediaParticipant> getParticipants() {
        return this.participants;
    }

    public final List<MediaEdition> getOtherEditions() {
        return this.otherEditions;
    }

    public final List<MediaCard> getCards() {
        return this.cards;
    }

    public final int getBoardColumns() {
        return this.boardColumns;
    }

    public final boolean isBoardLocked() {
        return this.isBoardLocked;
    }

    public final MediaNotice getNotice() {
        return this.notice;
    }

    public final MediaResult getResult() {
        return this.result;
    }
}

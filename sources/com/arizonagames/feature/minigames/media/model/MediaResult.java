package com.arizonagames.feature.minigames.media.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/arizonagames/feature/minigames/media/model/MediaResult;", "", "Victory", "Defeat", "Lcom/arizonagames/feature/minigames/media/model/MediaResult$Defeat;", "Lcom/arizonagames/feature/minigames/media/model/MediaResult$Victory;", "media"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface MediaResult {

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003JA\u0010\u001a\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010 \u001a\u00020!HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\n\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010¨\u0006\""}, d2 = {"Lcom/arizonagames/feature/minigames/media/model/MediaResult$Victory;", "Lcom/arizonagames/feature/minigames/media/model/MediaResult;", "podium", "", "Lcom/arizonagames/feature/minigames/media/model/MediaPodiumPlace;", "foundPairs", "", "reward", "", "factionReward", "ratingReward", "<init>", "(Ljava/util/List;IJJI)V", "getPodium", "()Ljava/util/List;", "getFoundPairs", "()I", "getReward", "()J", "getFactionReward", "getRatingReward", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "toString", "", "media"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Victory implements MediaResult {
        private final long factionReward;
        private final int foundPairs;
        private final List<MediaPodiumPlace> podium;
        private final int ratingReward;
        private final long reward;

        public static Victory copy$default(Victory victory, List list, int i, long j, long j2, int i2, int i3, Object obj) {
            List<MediaPodiumPlace> list2 = list;
            if ((i3 & 1) != 0) {
                list2 = victory.podium;
            }
            if ((i3 & 2) != 0) {
                i = victory.foundPairs;
            }
            if ((i3 & 4) != 0) {
                j = victory.reward;
            }
            if ((i3 & 8) != 0) {
                j2 = victory.factionReward;
            }
            if ((i3 & 16) != 0) {
                i2 = victory.ratingReward;
            }
            int i4 = i2;
            long j3 = j2;
            return victory.copy(list2, i, j, j3, i4);
        }

        public final List<MediaPodiumPlace> component1() {
            return this.podium;
        }

        public final int component2() {
            return this.foundPairs;
        }

        public final long component3() {
            return this.reward;
        }

        public final long component4() {
            return this.factionReward;
        }

        public final int component5() {
            return this.ratingReward;
        }

        public final Victory copy(List<MediaPodiumPlace> podium, int i, long j, long j2, int i2) {
            Intrinsics.checkNotNullParameter(podium, "podium");
            return new Victory(podium, i, j, j2, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Victory) {
                Victory victory = (Victory) obj;
                return Intrinsics.areEqual(this.podium, victory.podium) && this.foundPairs == victory.foundPairs && this.reward == victory.reward && this.factionReward == victory.factionReward && this.ratingReward == victory.ratingReward;
            }
            return false;
        }

        public int hashCode() {
            return (((((((this.podium.hashCode() * 31) + Integer.hashCode(this.foundPairs)) * 31) + Long.hashCode(this.reward)) * 31) + Long.hashCode(this.factionReward)) * 31) + Integer.hashCode(this.ratingReward);
        }

        public String toString() {
            List<MediaPodiumPlace> list = this.podium;
            int i = this.foundPairs;
            long j = this.reward;
            long j2 = this.factionReward;
            return "Victory(podium=" + list + ", foundPairs=" + i + ", reward=" + j + ", factionReward=" + j2 + ", ratingReward=" + this.ratingReward + ")";
        }

        public Victory(List<MediaPodiumPlace> podium, int i, long j, long j2, int i2) {
            Intrinsics.checkNotNullParameter(podium, "podium");
            this.podium = podium;
            this.foundPairs = i;
            this.reward = j;
            this.factionReward = j2;
            this.ratingReward = i2;
        }

        public final List<MediaPodiumPlace> getPodium() {
            return this.podium;
        }

        public final int getFoundPairs() {
            return this.foundPairs;
        }

        public final long getReward() {
            return this.reward;
        }

        public final long getFactionReward() {
            return this.factionReward;
        }

        public final int getRatingReward() {
            return this.ratingReward;
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/arizonagames/feature/minigames/media/model/MediaResult$Defeat;", "Lcom/arizonagames/feature/minigames/media/model/MediaResult;", "winnerName", "", "winnerEditionId", "Lcom/arizonagames/feature/minigames/media/model/MediaEditionId;", "<init>", "(Ljava/lang/String;Lcom/arizonagames/feature/minigames/media/model/MediaEditionId;)V", "getWinnerName", "()Ljava/lang/String;", "getWinnerEditionId", "()Lcom/arizonagames/feature/minigames/media/model/MediaEditionId;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "media"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Defeat implements MediaResult {
        private final MediaEditionId winnerEditionId;
        private final String winnerName;

        public static Defeat copy$default(Defeat defeat, String str, MediaEditionId mediaEditionId, int i, Object obj) {
            if ((i & 1) != 0) {
                str = defeat.winnerName;
            }
            if ((i & 2) != 0) {
                mediaEditionId = defeat.winnerEditionId;
            }
            return defeat.copy(str, mediaEditionId);
        }

        public final String component1() {
            return this.winnerName;
        }

        public final MediaEditionId component2() {
            return this.winnerEditionId;
        }

        public final Defeat copy(String winnerName, MediaEditionId mediaEditionId) {
            Intrinsics.checkNotNullParameter(winnerName, "winnerName");
            return new Defeat(winnerName, mediaEditionId);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Defeat) {
                Defeat defeat = (Defeat) obj;
                return Intrinsics.areEqual(this.winnerName, defeat.winnerName) && this.winnerEditionId == defeat.winnerEditionId;
            }
            return false;
        }

        public int hashCode() {
            int hashCode = this.winnerName.hashCode() * 31;
            MediaEditionId mediaEditionId = this.winnerEditionId;
            return hashCode + (mediaEditionId == null ? 0 : mediaEditionId.hashCode());
        }

        public String toString() {
            String str = this.winnerName;
            return "Defeat(winnerName=" + str + ", winnerEditionId=" + this.winnerEditionId + ")";
        }

        public Defeat(String winnerName, MediaEditionId mediaEditionId) {
            Intrinsics.checkNotNullParameter(winnerName, "winnerName");
            this.winnerName = winnerName;
            this.winnerEditionId = mediaEditionId;
        }

        public final MediaEditionId getWinnerEditionId() {
            return this.winnerEditionId;
        }

        public final String getWinnerName() {
            return this.winnerName;
        }
    }
}

package com.arizonagames.feature.minigames.media.model;

import kotlin.Metadata;
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/arizonagames/feature/minigames/media/model/MediaNotice;", "", "FieldCollected", "Away", "Lcom/arizonagames/feature/minigames/media/model/MediaNotice$Away;", "Lcom/arizonagames/feature/minigames/media/model/MediaNotice$FieldCollected;", "media"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface MediaNotice {

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/arizonagames/feature/minigames/media/model/MediaNotice$FieldCollected;", "Lcom/arizonagames/feature/minigames/media/model/MediaNotice;", "pairs", "", "<init>", "(I)V", "getPairs", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "media"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class FieldCollected implements MediaNotice {
        private final int pairs;

        public static FieldCollected copy$default(FieldCollected fieldCollected, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = fieldCollected.pairs;
            }
            return fieldCollected.copy(i);
        }

        public final int component1() {
            return this.pairs;
        }

        public final FieldCollected copy(int i) {
            return new FieldCollected(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof FieldCollected) && this.pairs == ((FieldCollected) obj).pairs;
        }

        public int hashCode() {
            return Integer.hashCode(this.pairs);
        }

        public String toString() {
            return "FieldCollected(pairs=" + this.pairs + ")";
        }

        public FieldCollected(int i) {
            this.pairs = i;
        }

        public final int getPairs() {
            return this.pairs;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/arizonagames/feature/minigames/media/model/MediaNotice$Away;", "Lcom/arizonagames/feature/minigames/media/model/MediaNotice;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "media"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Away implements MediaNotice {
        public static final Away INSTANCE = new Away();

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Away) {
                Away away = (Away) obj;
                return true;
            }
            return false;
        }

        public int hashCode() {
            return -1406636565;
        }

        public String toString() {
            return "Away";
        }

        private Away() {
        }
    }
}

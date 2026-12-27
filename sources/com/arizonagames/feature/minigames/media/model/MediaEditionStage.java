package com.arizonagames.feature.minigames.media.model;

import com.arizona.launcher.UpdateServiceContract;
import kotlin.Metadata;
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000 \b2\u00020\u0001:\u0003\u0006\u0007\bR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u0002\t\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/arizonagames/feature/minigames/media/model/MediaEditionStage;", "", "percent", "", "getPercent", "()I", "Reports", "Layout", "Companion", "Lcom/arizonagames/feature/minigames/media/model/MediaEditionStage$Layout;", "Lcom/arizonagames/feature/minigames/media/model/MediaEditionStage$Reports;", "media"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface MediaEditionStage {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final int DANGER_PERCENT = 80;

    int getPercent();

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0014\u0010\n\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/arizonagames/feature/minigames/media/model/MediaEditionStage$Reports;", "Lcom/arizonagames/feature/minigames/media/model/MediaEditionStage;", "collected", "", UpdateServiceContract.BundleKey.TOTAL, "<init>", "(II)V", "getCollected", "()I", "getTotal", "percent", "getPercent", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "media"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Reports implements MediaEditionStage {
        private final int collected;
        private final int total;

        public static Reports copy$default(Reports reports, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = reports.collected;
            }
            if ((i3 & 2) != 0) {
                i2 = reports.total;
            }
            return reports.copy(i, i2);
        }

        public final int component1() {
            return this.collected;
        }

        public final int component2() {
            return this.total;
        }

        public final Reports copy(int i, int i2) {
            return new Reports(i, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Reports) {
                Reports reports = (Reports) obj;
                return this.collected == reports.collected && this.total == reports.total;
            }
            return false;
        }

        public int hashCode() {
            return (Integer.hashCode(this.collected) * 31) + Integer.hashCode(this.total);
        }

        public String toString() {
            int i = this.collected;
            return "Reports(collected=" + i + ", total=" + this.total + ")";
        }

        public Reports(int i, int i2) {
            this.collected = i;
            this.total = i2;
        }

        public final int getCollected() {
            return this.collected;
        }

        public final int getTotal() {
            return this.total;
        }

        @Override
        public int getPercent() {
            int i = this.total;
            if (i > 0) {
                return (this.collected * 100) / i;
            }
            return 0;
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\b\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/arizonagames/feature/minigames/media/model/MediaEditionStage$Layout;", "Lcom/arizonagames/feature/minigames/media/model/MediaEditionStage;", "percent", "", "<init>", "(I)V", "getPercent", "()I", "isDanger", "", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "toString", "", "media"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Layout implements MediaEditionStage {
        private final int percent;

        public static Layout copy$default(Layout layout, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = layout.percent;
            }
            return layout.copy(i);
        }

        public final int component1() {
            return this.percent;
        }

        public final Layout copy(int i) {
            return new Layout(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Layout) && this.percent == ((Layout) obj).percent;
        }

        public int hashCode() {
            return Integer.hashCode(this.percent);
        }

        public String toString() {
            return "Layout(percent=" + this.percent + ")";
        }

        public Layout(int i) {
            this.percent = i;
        }

        @Override
        public int getPercent() {
            return this.percent;
        }

        public final boolean isDanger() {
            return getPercent() >= 80;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/arizonagames/feature/minigames/media/model/MediaEditionStage$Companion;", "", "<init>", "()V", "DANGER_PERCENT", "", "media"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        static final Companion $$INSTANCE = new Companion();
        public static final int DANGER_PERCENT = 80;

        private Companion() {
        }
    }
}

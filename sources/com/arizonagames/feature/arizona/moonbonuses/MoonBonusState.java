package com.arizonagames.feature.arizona.moonbonuses;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/arizonagames/feature/arizona/moonbonuses/MoonBonusState;", "", "<init>", "()V", "Locked", "Ready", "Active", "Lcom/arizonagames/feature/arizona/moonbonuses/MoonBonusState$Active;", "Lcom/arizonagames/feature/arizona/moonbonuses/MoonBonusState$Locked;", "Lcom/arizonagames/feature/arizona/moonbonuses/MoonBonusState$Ready;", "moon-bonuses"}, k = 1, mv = {2, 4, 0}, xi = 48)
public abstract class MoonBonusState {
    public MoonBonusState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/arizonagames/feature/arizona/moonbonuses/MoonBonusState$Locked;", "Lcom/arizonagames/feature/arizona/moonbonuses/MoonBonusState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "moon-bonuses"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Locked extends MoonBonusState {
        public static final Locked INSTANCE = new Locked();

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Locked) {
                Locked locked = (Locked) obj;
                return true;
            }
            return false;
        }

        public int hashCode() {
            return 511099645;
        }

        public String toString() {
            return "Locked";
        }

        private Locked() {
            super(null);
        }
    }

    private MoonBonusState() {
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/arizonagames/feature/arizona/moonbonuses/MoonBonusState$Ready;", "Lcom/arizonagames/feature/arizona/moonbonuses/MoonBonusState;", "count", "", "<init>", "(I)V", "getCount", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "moon-bonuses"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Ready extends MoonBonusState {
        private final int count;

        public static Ready copy$default(Ready ready, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = ready.count;
            }
            return ready.copy(i);
        }

        public final int component1() {
            return this.count;
        }

        public final Ready copy(int i) {
            return new Ready(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Ready) && this.count == ((Ready) obj).count;
        }

        public int hashCode() {
            return Integer.hashCode(this.count);
        }

        public String toString() {
            return "Ready(count=" + this.count + ")";
        }

        public Ready(int i) {
            super(null);
            this.count = i;
        }

        public final int getCount() {
            return this.count;
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/arizonagames/feature/arizona/moonbonuses/MoonBonusState$Active;", "Lcom/arizonagames/feature/arizona/moonbonuses/MoonBonusState;", "endsAtMs", "", "totalSec", "queued", "", "<init>", "(JJI)V", "getEndsAtMs", "()J", "getTotalSec", "getQueued", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "", "moon-bonuses"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Active extends MoonBonusState {
        private final long endsAtMs;
        private final int queued;
        private final long totalSec;

        public static Active copy$default(Active active, long j, long j2, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                j = active.endsAtMs;
            }
            long j3 = j;
            if ((i2 & 2) != 0) {
                j2 = active.totalSec;
            }
            long j4 = j2;
            if ((i2 & 4) != 0) {
                i = active.queued;
            }
            return active.copy(j3, j4, i);
        }

        public final long component1() {
            return this.endsAtMs;
        }

        public final long component2() {
            return this.totalSec;
        }

        public final int component3() {
            return this.queued;
        }

        public final Active copy(long j, long j2, int i) {
            return new Active(j, j2, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Active) {
                Active active = (Active) obj;
                return this.endsAtMs == active.endsAtMs && this.totalSec == active.totalSec && this.queued == active.queued;
            }
            return false;
        }

        public int hashCode() {
            return (((Long.hashCode(this.endsAtMs) * 31) + Long.hashCode(this.totalSec)) * 31) + Integer.hashCode(this.queued);
        }

        public String toString() {
            long j = this.endsAtMs;
            long j2 = this.totalSec;
            return "Active(endsAtMs=" + j + ", totalSec=" + j2 + ", queued=" + this.queued + ")";
        }

        public Active(long j, long j2, int i) {
            super(null);
            this.endsAtMs = j;
            this.totalSec = j2;
            this.queued = i;
        }

        public final long getEndsAtMs() {
            return this.endsAtMs;
        }

        public final int getQueued() {
            return this.queued;
        }

        public final long getTotalSec() {
            return this.totalSec;
        }
    }
}

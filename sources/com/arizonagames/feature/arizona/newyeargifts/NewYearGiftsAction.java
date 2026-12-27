package com.arizonagames.feature.arizona.newyeargifts;

import com.arizonagames.feature.arizona.giftnote.GiftNoteProtocol;
import com.google.gson.JsonObject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\b\b\t\n\u000b\f\r\u000e\u000fB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0001\b\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017¨\u0006\u0018"}, d2 = {"Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsAction;", "", "name", "", "<init>", "(Ljava/lang/String;)V", "toJson", "uiSession", "SelectGift", "OpenGift", "Claim", "Statistics", "StatisticsDetails", "ResetStatistics", "Close", "Back", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsAction$Back;", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsAction$Claim;", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsAction$Close;", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsAction$OpenGift;", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsAction$ResetStatistics;", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsAction$SelectGift;", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsAction$Statistics;", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsAction$StatisticsDetails;", "new-year-gifts"}, k = 1, mv = {2, 4, 0}, xi = 48)
public abstract class NewYearGiftsAction {
    private final String name;

    public NewYearGiftsAction(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsAction$SelectGift;", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsAction;", "giftKind", "", "<init>", "(I)V", "getGiftKind", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "new-year-gifts"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class SelectGift extends NewYearGiftsAction {
        private final int giftKind;

        public static SelectGift copy$default(SelectGift selectGift, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = selectGift.giftKind;
            }
            return selectGift.copy(i);
        }

        public final int component1() {
            return this.giftKind;
        }

        public final SelectGift copy(int i) {
            return new SelectGift(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof SelectGift) && this.giftKind == ((SelectGift) obj).giftKind;
        }

        public int hashCode() {
            return Integer.hashCode(this.giftKind);
        }

        public String toString() {
            return "SelectGift(giftKind=" + this.giftKind + ")";
        }

        public SelectGift(int i) {
            super("selectGift", null);
            this.giftKind = i;
        }

        public final int getGiftKind() {
            return this.giftKind;
        }
    }

    private NewYearGiftsAction(String str) {
        this.name = str;
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsAction$OpenGift;", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsAction;", "giftKind", "", "requestID", "", "<init>", "(ILjava/lang/String;)V", "getGiftKind", "()I", "getRequestID", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "new-year-gifts"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class OpenGift extends NewYearGiftsAction {
        private final int giftKind;
        private final String requestID;

        public static OpenGift copy$default(OpenGift openGift, int i, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = openGift.giftKind;
            }
            if ((i2 & 2) != 0) {
                str = openGift.requestID;
            }
            return openGift.copy(i, str);
        }

        public final int component1() {
            return this.giftKind;
        }

        public final String component2() {
            return this.requestID;
        }

        public final OpenGift copy(int i, String requestID) {
            Intrinsics.checkNotNullParameter(requestID, "requestID");
            return new OpenGift(i, requestID);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof OpenGift) {
                OpenGift openGift = (OpenGift) obj;
                return this.giftKind == openGift.giftKind && Intrinsics.areEqual(this.requestID, openGift.requestID);
            }
            return false;
        }

        public int hashCode() {
            return (Integer.hashCode(this.giftKind) * 31) + this.requestID.hashCode();
        }

        public String toString() {
            int i = this.giftKind;
            return "OpenGift(giftKind=" + i + ", requestID=" + this.requestID + ")";
        }

        public OpenGift(int i, String requestID) {
            super("openGift", null);
            Intrinsics.checkNotNullParameter(requestID, "requestID");
            this.giftKind = i;
            this.requestID = requestID;
        }

        public final int getGiftKind() {
            return this.giftKind;
        }

        public final String getRequestID() {
            return this.requestID;
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsAction$Claim;", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsAction;", "openingID", "", "slot", "", "<init>", "(JI)V", "getOpeningID", "()J", "getSlot", "()I", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "new-year-gifts"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Claim extends NewYearGiftsAction {
        private final long openingID;
        private final int slot;

        public static Claim copy$default(Claim claim, long j, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                j = claim.openingID;
            }
            if ((i2 & 2) != 0) {
                i = claim.slot;
            }
            return claim.copy(j, i);
        }

        public final long component1() {
            return this.openingID;
        }

        public final int component2() {
            return this.slot;
        }

        public final Claim copy(long j, int i) {
            return new Claim(j, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Claim) {
                Claim claim = (Claim) obj;
                return this.openingID == claim.openingID && this.slot == claim.slot;
            }
            return false;
        }

        public int hashCode() {
            return (Long.hashCode(this.openingID) * 31) + Integer.hashCode(this.slot);
        }

        public String toString() {
            long j = this.openingID;
            return "Claim(openingID=" + j + ", slot=" + this.slot + ")";
        }

        public Claim(long j, int i) {
            super("claim", null);
            this.openingID = j;
            this.slot = i;
        }

        public final long getOpeningID() {
            return this.openingID;
        }

        public final int getSlot() {
            return this.slot;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsAction$Statistics;", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsAction;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "new-year-gifts"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Statistics extends NewYearGiftsAction {
        public static final Statistics INSTANCE = new Statistics();

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Statistics) {
                Statistics statistics = (Statistics) obj;
                return true;
            }
            return false;
        }

        public int hashCode() {
            return 33348947;
        }

        public String toString() {
            return "Statistics";
        }

        private Statistics() {
            super("statistics", null);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsAction$StatisticsDetails;", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsAction;", "giftKind", "", "page", "<init>", "(II)V", "getGiftKind", "()I", "getPage", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "new-year-gifts"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class StatisticsDetails extends NewYearGiftsAction {
        private final int giftKind;
        private final int page;

        public static StatisticsDetails copy$default(StatisticsDetails statisticsDetails, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = statisticsDetails.giftKind;
            }
            if ((i3 & 2) != 0) {
                i2 = statisticsDetails.page;
            }
            return statisticsDetails.copy(i, i2);
        }

        public final int component1() {
            return this.giftKind;
        }

        public final int component2() {
            return this.page;
        }

        public final StatisticsDetails copy(int i, int i2) {
            return new StatisticsDetails(i, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof StatisticsDetails) {
                StatisticsDetails statisticsDetails = (StatisticsDetails) obj;
                return this.giftKind == statisticsDetails.giftKind && this.page == statisticsDetails.page;
            }
            return false;
        }

        public int hashCode() {
            return (Integer.hashCode(this.giftKind) * 31) + Integer.hashCode(this.page);
        }

        public String toString() {
            int i = this.giftKind;
            return "StatisticsDetails(giftKind=" + i + ", page=" + this.page + ")";
        }

        public StatisticsDetails(int i, int i2) {
            super("statisticsDetails", null);
            this.giftKind = i;
            this.page = i2;
        }

        public final int getGiftKind() {
            return this.giftKind;
        }

        public final int getPage() {
            return this.page;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsAction$ResetStatistics;", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsAction;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "new-year-gifts"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class ResetStatistics extends NewYearGiftsAction {
        public static final ResetStatistics INSTANCE = new ResetStatistics();

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof ResetStatistics) {
                ResetStatistics resetStatistics = (ResetStatistics) obj;
                return true;
            }
            return false;
        }

        public int hashCode() {
            return 1518044578;
        }

        public String toString() {
            return "ResetStatistics";
        }

        private ResetStatistics() {
            super("resetStatistics", null);
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsAction$Close;", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsAction;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "new-year-gifts"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Close extends NewYearGiftsAction {
        public static final Close INSTANCE = new Close();

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Close) {
                Close close = (Close) obj;
                return true;
            }
            return false;
        }

        public int hashCode() {
            return 407294920;
        }

        public String toString() {
            return "Close";
        }

        private Close() {
            super(GiftNoteProtocol.ACTION_CLOSE, null);
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsAction$Back;", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsAction;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "new-year-gifts"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Back extends NewYearGiftsAction {
        public static final Back INSTANCE = new Back();

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Back) {
                Back back = (Back) obj;
                return true;
            }
            return false;
        }

        public int hashCode() {
            return -1649470185;
        }

        public String toString() {
            return "Back";
        }

        private Back() {
            super("back", null);
        }
    }

    public final String toJson(String uiSession) {
        Intrinsics.checkNotNullParameter(uiSession, "uiSession");
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("version", (Number) 1);
        jsonObject.addProperty("uiSession", uiSession);
        jsonObject.addProperty("action", this.name);
        if (this instanceof SelectGift) {
            jsonObject.addProperty("giftKind", Integer.valueOf(((SelectGift) this).getGiftKind()));
        } else if (this instanceof OpenGift) {
            OpenGift openGift = (OpenGift) this;
            jsonObject.addProperty("giftKind", Integer.valueOf(openGift.getGiftKind()));
            jsonObject.addProperty("requestID", openGift.getRequestID());
        } else if (this instanceof Claim) {
            Claim claim = (Claim) this;
            jsonObject.addProperty("openingID", Long.valueOf(claim.getOpeningID()));
            jsonObject.addProperty("slot", Integer.valueOf(claim.getSlot()));
        } else if (this instanceof StatisticsDetails) {
            StatisticsDetails statisticsDetails = (StatisticsDetails) this;
            jsonObject.addProperty("giftKind", Integer.valueOf(statisticsDetails.getGiftKind()));
            jsonObject.addProperty("page", Integer.valueOf(statisticsDetails.getPage()));
        } else if (Intrinsics.areEqual(this, ResetStatistics.INSTANCE)) {
            jsonObject.addProperty("confirmed", (Boolean) true);
        } else if (!Intrinsics.areEqual(this, Statistics.INSTANCE) && !Intrinsics.areEqual(this, Close.INSTANCE) && !Intrinsics.areEqual(this, Back.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
        }
        String jsonObject2 = jsonObject.toString();
        Intrinsics.checkNotNullExpressionValue(jsonObject2, "toString(...)");
        return jsonObject2;
    }
}

package ru.mrlargha.commonui.elements.donate.presentation.models;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0011B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u000e\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0010j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u0012"}, d2 = {"Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionLotState;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "FUTURE", "LIVE", "FINISHING", "SOLD", "UNSOLD", "CANCELED", "isFinished", "", "()Z", "Companion", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class DonateAuctionLotState {
    private static final EnumEntries $ENTRIES;
    private static final DonateAuctionLotState[] $VALUES;
    public static final Companion Companion;
    private final String key;
    public static final DonateAuctionLotState FUTURE = new DonateAuctionLotState("FUTURE", 0, "future");
    public static final DonateAuctionLotState LIVE = new DonateAuctionLotState("LIVE", 1, "live");
    public static final DonateAuctionLotState FINISHING = new DonateAuctionLotState("FINISHING", 2, "finishing");
    public static final DonateAuctionLotState SOLD = new DonateAuctionLotState("SOLD", 3, "sold");
    public static final DonateAuctionLotState UNSOLD = new DonateAuctionLotState("UNSOLD", 4, "unsold");
    public static final DonateAuctionLotState CANCELED = new DonateAuctionLotState("CANCELED", 5, "canceled");

    private static final DonateAuctionLotState[] $values() {
        return new DonateAuctionLotState[]{FUTURE, LIVE, FINISHING, SOLD, UNSOLD, CANCELED};
    }

    public static EnumEntries<DonateAuctionLotState> getEntries() {
        return $ENTRIES;
    }

    public static DonateAuctionLotState valueOf(String str) {
        return (DonateAuctionLotState) Enum.valueOf(DonateAuctionLotState.class, str);
    }

    public static DonateAuctionLotState[] values() {
        return (DonateAuctionLotState[]) $VALUES.clone();
    }

    private DonateAuctionLotState(String str, int i, String str2) {
        this.key = str2;
    }

    public final String getKey() {
        return this.key;
    }

    static {
        DonateAuctionLotState[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        Companion = new Companion(null);
    }

    public final boolean isFinished() {
        return this == SOLD || this == UNSOLD || this == CANCELED;
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionLotState$Companion;", "", "<init>", "()V", "from", "Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionLotState;", "key", "", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final ru.mrlargha.commonui.elements.donate.presentation.models.DonateAuctionLotState from(java.lang.String r1) {
            /*
                r0 = this;
                if (r1 == 0) goto Le
                java.util.Locale r0 = java.util.Locale.ROOT
                java.lang.String r0 = r1.toLowerCase(r0)
                java.lang.String r1 = "toLowerCase(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
                goto Lf
            Le:
                r0 = 0
            Lf:
                if (r0 == 0) goto L5e
                int r1 = r0.hashCode()
                switch(r1) {
                    case -1263170109: goto L52;
                    case -123173735: goto L46;
                    case 3322092: goto L3a;
                    case 3536084: goto L2e;
                    case 476588369: goto L25;
                    case 591355503: goto L19;
                    default: goto L18;
                }
            L18:
                goto L5e
            L19:
                java.lang.String r1 = "finishing"
                boolean r0 = r0.equals(r1)
                if (r0 != 0) goto L22
                goto L5e
            L22:
                ru.mrlargha.commonui.elements.donate.presentation.models.DonateAuctionLotState r0 = ru.mrlargha.commonui.elements.donate.presentation.models.DonateAuctionLotState.FINISHING
                return r0
            L25:
                java.lang.String r1 = "cancelled"
                boolean r0 = r0.equals(r1)
                if (r0 != 0) goto L4f
                goto L5e
            L2e:
                java.lang.String r1 = "sold"
                boolean r0 = r0.equals(r1)
                if (r0 != 0) goto L37
                goto L5e
            L37:
                ru.mrlargha.commonui.elements.donate.presentation.models.DonateAuctionLotState r0 = ru.mrlargha.commonui.elements.donate.presentation.models.DonateAuctionLotState.SOLD
                return r0
            L3a:
                java.lang.String r1 = "live"
                boolean r0 = r0.equals(r1)
                if (r0 != 0) goto L43
                goto L5e
            L43:
                ru.mrlargha.commonui.elements.donate.presentation.models.DonateAuctionLotState r0 = ru.mrlargha.commonui.elements.donate.presentation.models.DonateAuctionLotState.LIVE
                return r0
            L46:
                java.lang.String r1 = "canceled"
                boolean r0 = r0.equals(r1)
                if (r0 != 0) goto L4f
                goto L5e
            L4f:
                ru.mrlargha.commonui.elements.donate.presentation.models.DonateAuctionLotState r0 = ru.mrlargha.commonui.elements.donate.presentation.models.DonateAuctionLotState.CANCELED
                return r0
            L52:
                java.lang.String r1 = "future"
                boolean r0 = r0.equals(r1)
                if (r0 != 0) goto L5b
                goto L5e
            L5b:
                ru.mrlargha.commonui.elements.donate.presentation.models.DonateAuctionLotState r0 = ru.mrlargha.commonui.elements.donate.presentation.models.DonateAuctionLotState.FUTURE
                return r0
            L5e:
                ru.mrlargha.commonui.elements.donate.presentation.models.DonateAuctionLotState r0 = ru.mrlargha.commonui.elements.donate.presentation.models.DonateAuctionLotState.UNSOLD
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.commonui.elements.donate.presentation.models.DonateAuctionLotState.Companion.from(java.lang.String):ru.mrlargha.commonui.elements.donate.presentation.models.DonateAuctionLotState");
        }
    }
}

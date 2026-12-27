package ru.mrlargha.commonui.elements.donate.presentation.models;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, d2 = {"Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionNoticeType;", "", "<init>", "(Ljava/lang/String;I)V", "INFO", "SUCCESS", "ERROR", "Companion", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class DonateAuctionNoticeType {
    private static final EnumEntries $ENTRIES;
    private static final DonateAuctionNoticeType[] $VALUES;
    public static final Companion Companion;
    public static final DonateAuctionNoticeType INFO = new DonateAuctionNoticeType("INFO", 0);
    public static final DonateAuctionNoticeType SUCCESS = new DonateAuctionNoticeType("SUCCESS", 1);
    public static final DonateAuctionNoticeType ERROR = new DonateAuctionNoticeType("ERROR", 2);

    private static final DonateAuctionNoticeType[] $values() {
        return new DonateAuctionNoticeType[]{INFO, SUCCESS, ERROR};
    }

    public static EnumEntries<DonateAuctionNoticeType> getEntries() {
        return $ENTRIES;
    }

    public static DonateAuctionNoticeType valueOf(String str) {
        return (DonateAuctionNoticeType) Enum.valueOf(DonateAuctionNoticeType.class, str);
    }

    public static DonateAuctionNoticeType[] values() {
        return (DonateAuctionNoticeType[]) $VALUES.clone();
    }

    private DonateAuctionNoticeType(String str, int i) {
    }

    static {
        DonateAuctionNoticeType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        Companion = new Companion(null);
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionNoticeType$Companion;", "", "<init>", "()V", "fromServer", "Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionNoticeType;", "type", "", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final DonateAuctionNoticeType fromServer(String str) {
            String str2;
            if (str != null) {
                str2 = str.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(str2, "toLowerCase(...)");
            } else {
                str2 = null;
            }
            if (str2 != null) {
                int hashCode = str2.hashCode();
                if (hashCode != -1867169789) {
                    return hashCode != 96784904 ? DonateAuctionNoticeType.ERROR : DonateAuctionNoticeType.ERROR;
                } else if (str2.equals("success")) {
                    return DonateAuctionNoticeType.SUCCESS;
                }
            }
            return DonateAuctionNoticeType.INFO;
        }
    }
}

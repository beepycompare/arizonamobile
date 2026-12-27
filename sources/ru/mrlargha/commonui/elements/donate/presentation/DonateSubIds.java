package ru.mrlargha.commonui.elements.donate.presentation;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0017\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019¨\u0006\u001a"}, d2 = {"Lru/mrlargha/commonui/elements/donate/presentation/DonateSubIds;", "", "subIds", "", "<init>", "(Ljava/lang/String;II)V", "getSubIds", "()I", "UPDATE_CATEGORY_LIST", "UPDATE_ITEM_LIST", "GET_DOP_INFO", "OPEN_CATEGORY", "PAYPASS_STATE", "AUCTION_CATEGORY", "AUCTION_STATE", "AUCTION_BIDS", "AUCTION_BID_ADDED", "AUCTION_BID_RESULT", "AUCTION_TOAST", "AUCTION_EXTENDED", "AUCTION_LOTS_CHANGED", "AUCTION_INFO", "ITEM_INIT", "DIALOG_INIT", "GET_BOOST", "CLAIM_PAYPASS_LEVEL", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class DonateSubIds {
    private static final EnumEntries $ENTRIES;
    private static final DonateSubIds[] $VALUES;
    private final int subIds;
    public static final DonateSubIds UPDATE_CATEGORY_LIST = new DonateSubIds("UPDATE_CATEGORY_LIST", 0, 0);
    public static final DonateSubIds UPDATE_ITEM_LIST = new DonateSubIds("UPDATE_ITEM_LIST", 1, 1);
    public static final DonateSubIds GET_DOP_INFO = new DonateSubIds("GET_DOP_INFO", 2, 2);
    public static final DonateSubIds OPEN_CATEGORY = new DonateSubIds("OPEN_CATEGORY", 3, 3);
    public static final DonateSubIds PAYPASS_STATE = new DonateSubIds("PAYPASS_STATE", 4, 5);
    public static final DonateSubIds AUCTION_CATEGORY = new DonateSubIds("AUCTION_CATEGORY", 5, 20);
    public static final DonateSubIds AUCTION_STATE = new DonateSubIds("AUCTION_STATE", 6, 21);
    public static final DonateSubIds AUCTION_BIDS = new DonateSubIds("AUCTION_BIDS", 7, 22);
    public static final DonateSubIds AUCTION_BID_ADDED = new DonateSubIds("AUCTION_BID_ADDED", 8, 23);
    public static final DonateSubIds AUCTION_BID_RESULT = new DonateSubIds("AUCTION_BID_RESULT", 9, 24);
    public static final DonateSubIds AUCTION_TOAST = new DonateSubIds("AUCTION_TOAST", 10, 25);
    public static final DonateSubIds AUCTION_EXTENDED = new DonateSubIds("AUCTION_EXTENDED", 11, 26);
    public static final DonateSubIds AUCTION_LOTS_CHANGED = new DonateSubIds("AUCTION_LOTS_CHANGED", 12, 27);
    public static final DonateSubIds AUCTION_INFO = new DonateSubIds("AUCTION_INFO", 13, 28);
    public static final DonateSubIds ITEM_INIT = new DonateSubIds("ITEM_INIT", 14, 3);
    public static final DonateSubIds DIALOG_INIT = new DonateSubIds("DIALOG_INIT", 15, 4);
    public static final DonateSubIds GET_BOOST = new DonateSubIds("GET_BOOST", 16, 6);
    public static final DonateSubIds CLAIM_PAYPASS_LEVEL = new DonateSubIds("CLAIM_PAYPASS_LEVEL", 17, 10);

    private static final DonateSubIds[] $values() {
        return new DonateSubIds[]{UPDATE_CATEGORY_LIST, UPDATE_ITEM_LIST, GET_DOP_INFO, OPEN_CATEGORY, PAYPASS_STATE, AUCTION_CATEGORY, AUCTION_STATE, AUCTION_BIDS, AUCTION_BID_ADDED, AUCTION_BID_RESULT, AUCTION_TOAST, AUCTION_EXTENDED, AUCTION_LOTS_CHANGED, AUCTION_INFO, ITEM_INIT, DIALOG_INIT, GET_BOOST, CLAIM_PAYPASS_LEVEL};
    }

    public static EnumEntries<DonateSubIds> getEntries() {
        return $ENTRIES;
    }

    public static DonateSubIds valueOf(String str) {
        return (DonateSubIds) Enum.valueOf(DonateSubIds.class, str);
    }

    public static DonateSubIds[] values() {
        return (DonateSubIds[]) $VALUES.clone();
    }

    private DonateSubIds(String str, int i, int i2) {
        this.subIds = i2;
    }

    public final int getSubIds() {
        return this.subIds;
    }

    static {
        DonateSubIds[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}

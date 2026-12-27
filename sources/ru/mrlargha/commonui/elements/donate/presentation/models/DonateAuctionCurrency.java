package ru.mrlargha.commonui.elements.donate.presentation.models;

import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000b"}, d2 = {"Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionCurrency;", "", TtmlNode.ATTR_ID, "", "<init>", "(Ljava/lang/String;II)V", "getId", "()I", "AZ_COINS", "RUB", "Companion", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class DonateAuctionCurrency {
    private static final EnumEntries $ENTRIES;
    private static final DonateAuctionCurrency[] $VALUES;
    public static final Companion Companion;
    private final int id;
    public static final DonateAuctionCurrency AZ_COINS = new DonateAuctionCurrency("AZ_COINS", 0, 0);
    public static final DonateAuctionCurrency RUB = new DonateAuctionCurrency("RUB", 1, 1);

    private static final DonateAuctionCurrency[] $values() {
        return new DonateAuctionCurrency[]{AZ_COINS, RUB};
    }

    public static EnumEntries<DonateAuctionCurrency> getEntries() {
        return $ENTRIES;
    }

    public static DonateAuctionCurrency valueOf(String str) {
        return (DonateAuctionCurrency) Enum.valueOf(DonateAuctionCurrency.class, str);
    }

    public static DonateAuctionCurrency[] values() {
        return (DonateAuctionCurrency[]) $VALUES.clone();
    }

    private DonateAuctionCurrency(String str, int i, int i2) {
        this.id = i2;
    }

    public final int getId() {
        return this.id;
    }

    static {
        DonateAuctionCurrency[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        Companion = new Companion(null);
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionCurrency$Companion;", "", "<init>", "()V", "from", "Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionCurrency;", TtmlNode.ATTR_ID, "", "(Ljava/lang/Integer;)Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionCurrency;", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final DonateAuctionCurrency from(Integer num) {
            Object obj;
            Iterator<E> it = DonateAuctionCurrency.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                int id = ((DonateAuctionCurrency) obj).getId();
                if (num != null && id == num.intValue()) {
                    break;
                }
            }
            DonateAuctionCurrency donateAuctionCurrency = (DonateAuctionCurrency) obj;
            return donateAuctionCurrency == null ? DonateAuctionCurrency.AZ_COINS : donateAuctionCurrency;
        }
    }
}

package ru.mrlargha.feature.battlepassWinter2025.data;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0080\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/data/BattlePassRatingPrizeStatus;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "IN_PRIZE_PLACES", "PENDING", "DELIVERED", "Companion", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class BattlePassRatingPrizeStatus {
    private static final EnumEntries $ENTRIES;
    private static final BattlePassRatingPrizeStatus[] $VALUES;
    public static final Companion Companion;
    private final int value;
    public static final BattlePassRatingPrizeStatus IN_PRIZE_PLACES = new BattlePassRatingPrizeStatus("IN_PRIZE_PLACES", 0, 1);
    public static final BattlePassRatingPrizeStatus PENDING = new BattlePassRatingPrizeStatus("PENDING", 1, 2);
    public static final BattlePassRatingPrizeStatus DELIVERED = new BattlePassRatingPrizeStatus("DELIVERED", 2, 3);

    private static final BattlePassRatingPrizeStatus[] $values() {
        return new BattlePassRatingPrizeStatus[]{IN_PRIZE_PLACES, PENDING, DELIVERED};
    }

    public static EnumEntries<BattlePassRatingPrizeStatus> getEntries() {
        return $ENTRIES;
    }

    public static BattlePassRatingPrizeStatus valueOf(String str) {
        return (BattlePassRatingPrizeStatus) Enum.valueOf(BattlePassRatingPrizeStatus.class, str);
    }

    public static BattlePassRatingPrizeStatus[] values() {
        return (BattlePassRatingPrizeStatus[]) $VALUES.clone();
    }

    private BattlePassRatingPrizeStatus(String str, int i, int i2) {
        this.value = i2;
    }

    public final int getValue() {
        return this.value;
    }

    static {
        BattlePassRatingPrizeStatus[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        Companion = new Companion(null);
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/data/BattlePassRatingPrizeStatus$Companion;", "", "<init>", "()V", "fromValue", "Lru/mrlargha/feature/battlepassWinter2025/data/BattlePassRatingPrizeStatus;", "value", "", "(Ljava/lang/Integer;)Lru/mrlargha/feature/battlepassWinter2025/data/BattlePassRatingPrizeStatus;", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final BattlePassRatingPrizeStatus fromValue(Integer num) {
            Object obj;
            Iterator<E> it = BattlePassRatingPrizeStatus.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                int value = ((BattlePassRatingPrizeStatus) obj).getValue();
                if (num != null && value == num.intValue()) {
                    break;
                }
            }
            return (BattlePassRatingPrizeStatus) obj;
        }
    }
}

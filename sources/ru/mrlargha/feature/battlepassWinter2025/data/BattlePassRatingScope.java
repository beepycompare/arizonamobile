package ru.mrlargha.feature.battlepassWinter2025.data;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0080\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000b"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/data/BattlePassRatingScope;", "", "filter", "", "<init>", "(Ljava/lang/String;II)V", "getFilter", "()I", "SERVER", "GLOBAL", "Companion", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class BattlePassRatingScope {
    private static final EnumEntries $ENTRIES;
    private static final BattlePassRatingScope[] $VALUES;
    public static final Companion Companion;
    private final int filter;
    public static final BattlePassRatingScope SERVER = new BattlePassRatingScope("SERVER", 0, 0);
    public static final BattlePassRatingScope GLOBAL = new BattlePassRatingScope("GLOBAL", 1, 1);

    private static final BattlePassRatingScope[] $values() {
        return new BattlePassRatingScope[]{SERVER, GLOBAL};
    }

    public static EnumEntries<BattlePassRatingScope> getEntries() {
        return $ENTRIES;
    }

    public static BattlePassRatingScope valueOf(String str) {
        return (BattlePassRatingScope) Enum.valueOf(BattlePassRatingScope.class, str);
    }

    public static BattlePassRatingScope[] values() {
        return (BattlePassRatingScope[]) $VALUES.clone();
    }

    private BattlePassRatingScope(String str, int i, int i2) {
        this.filter = i2;
    }

    public final int getFilter() {
        return this.filter;
    }

    static {
        BattlePassRatingScope[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        Companion = new Companion(null);
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/data/BattlePassRatingScope$Companion;", "", "<init>", "()V", "fromFilter", "Lru/mrlargha/feature/battlepassWinter2025/data/BattlePassRatingScope;", "filter", "", "(Ljava/lang/Integer;)Lru/mrlargha/feature/battlepassWinter2025/data/BattlePassRatingScope;", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final BattlePassRatingScope fromFilter(Integer num) {
            Object obj;
            Iterator<E> it = BattlePassRatingScope.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                int filter = ((BattlePassRatingScope) obj).getFilter();
                if (num != null && filter == num.intValue()) {
                    break;
                }
            }
            return (BattlePassRatingScope) obj;
        }
    }
}

package com.miami.game.core.settings;

import java.util.Iterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000b"}, d2 = {"Lcom/miami/game/core/settings/GameSeason;", "", "tag", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getTag", "()Ljava/lang/String;", "SUMMER", "WINTER", "Companion", "settings"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class GameSeason {
    private static final EnumEntries $ENTRIES;
    private static final GameSeason[] $VALUES;
    public static final Companion Companion;
    public static final GameSeason SUMMER = new GameSeason("SUMMER", 0, "summer");
    public static final GameSeason WINTER = new GameSeason("WINTER", 1, "winter");
    private final String tag;

    private static final GameSeason[] $values() {
        return new GameSeason[]{SUMMER, WINTER};
    }

    public static EnumEntries<GameSeason> getEntries() {
        return $ENTRIES;
    }

    public static GameSeason valueOf(String str) {
        return (GameSeason) Enum.valueOf(GameSeason.class, str);
    }

    public static GameSeason[] values() {
        return (GameSeason[]) $VALUES.clone();
    }

    private GameSeason(String str, int i, String str2) {
        this.tag = str2;
    }

    public final String getTag() {
        return this.tag;
    }

    static {
        GameSeason[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        Companion = new Companion(null);
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/miami/game/core/settings/GameSeason$Companion;", "", "<init>", "()V", "fromTag", "Lcom/miami/game/core/settings/GameSeason;", "value", "", "settings"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final GameSeason fromTag(String str) {
            String obj;
            Object obj2 = null;
            if (str == null || (obj = StringsKt.trim((CharSequence) str).toString()) == null) {
                return null;
            }
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String lowerCase = obj.toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (lowerCase == null) {
                return null;
            }
            Iterator<E> it = GameSeason.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((GameSeason) next).getTag(), lowerCase)) {
                    obj2 = next;
                    break;
                }
            }
            return (GameSeason) obj2;
        }
    }
}

package com.arizonagames.feature.minigames.fishcutting.model;

import java.util.Iterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import ru.mrlargha.feature.arizona.cases.pages.adapters.CasesSameCasesAdapter;
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0080\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\r"}, d2 = {"Lcom/arizonagames/feature/minigames/fishcutting/model/FishRoe;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "NONE", "RED", "BLACK", "GOLD", "Companion", "fish-cutting"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class FishRoe {
    private static final EnumEntries $ENTRIES;
    private static final FishRoe[] $VALUES;
    public static final Companion Companion;
    private final String key;
    public static final FishRoe NONE = new FishRoe("NONE", 0, "none");
    public static final FishRoe RED = new FishRoe("RED", 1, CasesSameCasesAdapter.NEW);
    public static final FishRoe BLACK = new FishRoe("BLACK", 2, "black");
    public static final FishRoe GOLD = new FishRoe("GOLD", 3, "gold");

    private static final FishRoe[] $values() {
        return new FishRoe[]{NONE, RED, BLACK, GOLD};
    }

    public static EnumEntries<FishRoe> getEntries() {
        return $ENTRIES;
    }

    public static FishRoe valueOf(String str) {
        return (FishRoe) Enum.valueOf(FishRoe.class, str);
    }

    public static FishRoe[] values() {
        return (FishRoe[]) $VALUES.clone();
    }

    private FishRoe(String str, int i, String str2) {
        this.key = str2;
    }

    public final String getKey() {
        return this.key;
    }

    static {
        FishRoe[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        Companion = new Companion(null);
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0010\u0010\b\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\t"}, d2 = {"Lcom/arizonagames/feature/minigames/fishcutting/model/FishRoe$Companion;", "", "<init>", "()V", "parse", "Lcom/arizonagames/feature/minigames/fishcutting/model/FishRoe;", "key", "", "from", "fish-cutting"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final FishRoe parse(String str) {
            Object obj;
            String obj2;
            Iterator<E> it = FishRoe.getEntries().iterator();
            while (true) {
                obj = null;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                String key = ((FishRoe) next).getKey();
                if (str != null && (obj2 = StringsKt.trim((CharSequence) str).toString()) != null) {
                    obj = obj2.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(obj, "toLowerCase(...)");
                }
                if (Intrinsics.areEqual(key, obj)) {
                    obj = next;
                    break;
                }
            }
            return (FishRoe) obj;
        }

        public final FishRoe from(String str) {
            FishRoe parse = parse(str);
            return parse == null ? FishRoe.NONE : parse;
        }
    }
}

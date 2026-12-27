package com.arizonagames.feature.arizona.newyeargifts;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.metadata.internal.metadata.jvm.deserialization.JvmProtoBufUtil;
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0080\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\r"}, d2 = {"Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsPage;", "", "backendName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getBackendName", "()Ljava/lang/String;", "MAIN", "OPENING", "STATISTICS", "STATISTICS_DETAILS", "Companion", "new-year-gifts"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class NewYearGiftsPage {
    private static final EnumEntries $ENTRIES;
    private static final NewYearGiftsPage[] $VALUES;
    public static final Companion Companion;
    public static final NewYearGiftsPage MAIN = new NewYearGiftsPage("MAIN", 0, JvmProtoBufUtil.DEFAULT_MODULE_NAME);
    public static final NewYearGiftsPage OPENING = new NewYearGiftsPage("OPENING", 1, "opening");
    public static final NewYearGiftsPage STATISTICS = new NewYearGiftsPage("STATISTICS", 2, "statistics");
    public static final NewYearGiftsPage STATISTICS_DETAILS = new NewYearGiftsPage("STATISTICS_DETAILS", 3, "statisticsDetails");
    private final String backendName;

    private static final NewYearGiftsPage[] $values() {
        return new NewYearGiftsPage[]{MAIN, OPENING, STATISTICS, STATISTICS_DETAILS};
    }

    public static EnumEntries<NewYearGiftsPage> getEntries() {
        return $ENTRIES;
    }

    public static NewYearGiftsPage valueOf(String str) {
        return (NewYearGiftsPage) Enum.valueOf(NewYearGiftsPage.class, str);
    }

    public static NewYearGiftsPage[] values() {
        return (NewYearGiftsPage[]) $VALUES.clone();
    }

    private NewYearGiftsPage(String str, int i, String str2) {
        this.backendName = str2;
    }

    public final String getBackendName() {
        return this.backendName;
    }

    static {
        NewYearGiftsPage[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        Companion = new Companion(null);
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsPage$Companion;", "", "<init>", "()V", "of", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsPage;", "name", "", "new-year-gifts"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final NewYearGiftsPage of(String str) {
            Object obj;
            Iterator<E> it = NewYearGiftsPage.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (Intrinsics.areEqual(((NewYearGiftsPage) obj).getBackendName(), str)) {
                    break;
                }
            }
            return (NewYearGiftsPage) obj;
        }
    }
}

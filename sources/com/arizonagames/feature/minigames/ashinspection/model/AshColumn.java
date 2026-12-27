package com.arizonagames.feature.minigames.ashinspection.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/arizonagames/feature/minigames/ashinspection/model/AshColumn;", "", "<init>", "(Ljava/lang/String;I)V", "CAUSE", "DAMAGE", "ash-inspection"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class AshColumn {
    private static final EnumEntries $ENTRIES;
    private static final AshColumn[] $VALUES;
    public static final AshColumn CAUSE = new AshColumn("CAUSE", 0);
    public static final AshColumn DAMAGE = new AshColumn("DAMAGE", 1);

    private static final AshColumn[] $values() {
        return new AshColumn[]{CAUSE, DAMAGE};
    }

    public static EnumEntries<AshColumn> getEntries() {
        return $ENTRIES;
    }

    public static AshColumn valueOf(String str) {
        return (AshColumn) Enum.valueOf(AshColumn.class, str);
    }

    public static AshColumn[] values() {
        return (AshColumn[]) $VALUES.clone();
    }

    private AshColumn(String str, int i) {
    }

    static {
        AshColumn[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}

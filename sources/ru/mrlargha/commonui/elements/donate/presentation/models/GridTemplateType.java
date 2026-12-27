package ru.mrlargha.commonui.elements.donate.presentation.models;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lru/mrlargha/commonui/elements/donate/presentation/models/GridTemplateType;", "", "type", "", "<init>", "(Ljava/lang/String;II)V", "getType", "()I", "MAIN", "GRID", "ROW", "PAYPASS", "AUCTION", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class GridTemplateType {
    private static final EnumEntries $ENTRIES;
    private static final GridTemplateType[] $VALUES;
    private final int type;
    public static final GridTemplateType MAIN = new GridTemplateType("MAIN", 0, -1);
    public static final GridTemplateType GRID = new GridTemplateType("GRID", 1, 0);
    public static final GridTemplateType ROW = new GridTemplateType("ROW", 2, 1);
    public static final GridTemplateType PAYPASS = new GridTemplateType("PAYPASS", 3, 2);
    public static final GridTemplateType AUCTION = new GridTemplateType("AUCTION", 4, 3);

    private static final GridTemplateType[] $values() {
        return new GridTemplateType[]{MAIN, GRID, ROW, PAYPASS, AUCTION};
    }

    public static EnumEntries<GridTemplateType> getEntries() {
        return $ENTRIES;
    }

    public static GridTemplateType valueOf(String str) {
        return (GridTemplateType) Enum.valueOf(GridTemplateType.class, str);
    }

    public static GridTemplateType[] values() {
        return (GridTemplateType[]) $VALUES.clone();
    }

    private GridTemplateType(String str, int i, int i2) {
        this.type = i2;
    }

    public final int getType() {
        return this.type;
    }

    static {
        GridTemplateType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}

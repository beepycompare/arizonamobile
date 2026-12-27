package com.arizona.launcher.updater.archive.orchestrator;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveContentOwnershipSource;", "", "<init>", "(Ljava/lang/String;I)V", "CURRENT", "DESIRED", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ArchiveContentOwnershipSource {
    private static final EnumEntries $ENTRIES;
    private static final ArchiveContentOwnershipSource[] $VALUES;
    public static final ArchiveContentOwnershipSource CURRENT = new ArchiveContentOwnershipSource("CURRENT", 0);
    public static final ArchiveContentOwnershipSource DESIRED = new ArchiveContentOwnershipSource("DESIRED", 1);

    private static final ArchiveContentOwnershipSource[] $values() {
        return new ArchiveContentOwnershipSource[]{CURRENT, DESIRED};
    }

    public static EnumEntries<ArchiveContentOwnershipSource> getEntries() {
        return $ENTRIES;
    }

    public static ArchiveContentOwnershipSource valueOf(String str) {
        return (ArchiveContentOwnershipSource) Enum.valueOf(ArchiveContentOwnershipSource.class, str);
    }

    public static ArchiveContentOwnershipSource[] values() {
        return (ArchiveContentOwnershipSource[]) $VALUES.clone();
    }

    private ArchiveContentOwnershipSource(String str, int i) {
    }

    static {
        ArchiveContentOwnershipSource[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}

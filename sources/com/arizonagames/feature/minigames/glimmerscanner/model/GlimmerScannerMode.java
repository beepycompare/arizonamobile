package com.arizonagames.feature.minigames.glimmerscanner.model;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\r"}, d2 = {"Lcom/arizonagames/feature/minigames/glimmerscanner/model/GlimmerScannerMode;", "", "backendValue", "", "<init>", "(Ljava/lang/String;II)V", "getBackendValue", "()I", "SEARCH", "FOUND", "RECORD", "PAUSE", "Companion", "glimmer-scanner"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class GlimmerScannerMode {
    private static final EnumEntries $ENTRIES;
    private static final GlimmerScannerMode[] $VALUES;
    public static final Companion Companion;
    private final int backendValue;
    public static final GlimmerScannerMode SEARCH = new GlimmerScannerMode("SEARCH", 0, 0);
    public static final GlimmerScannerMode FOUND = new GlimmerScannerMode("FOUND", 1, 1);
    public static final GlimmerScannerMode RECORD = new GlimmerScannerMode("RECORD", 2, 2);
    public static final GlimmerScannerMode PAUSE = new GlimmerScannerMode("PAUSE", 3, 3);

    private static final GlimmerScannerMode[] $values() {
        return new GlimmerScannerMode[]{SEARCH, FOUND, RECORD, PAUSE};
    }

    public static EnumEntries<GlimmerScannerMode> getEntries() {
        return $ENTRIES;
    }

    public static GlimmerScannerMode valueOf(String str) {
        return (GlimmerScannerMode) Enum.valueOf(GlimmerScannerMode.class, str);
    }

    public static GlimmerScannerMode[] values() {
        return (GlimmerScannerMode[]) $VALUES.clone();
    }

    private GlimmerScannerMode(String str, int i, int i2) {
        this.backendValue = i2;
    }

    public final int getBackendValue() {
        return this.backendValue;
    }

    static {
        GlimmerScannerMode[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        Companion = new Companion(null);
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"Lcom/arizonagames/feature/minigames/glimmerscanner/model/GlimmerScannerMode$Companion;", "", "<init>", "()V", "fromBackend", "Lcom/arizonagames/feature/minigames/glimmerscanner/model/GlimmerScannerMode;", "value", "", "(Ljava/lang/Integer;)Lcom/arizonagames/feature/minigames/glimmerscanner/model/GlimmerScannerMode;", "glimmer-scanner"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final GlimmerScannerMode fromBackend(Integer num) {
            Object obj;
            Iterator<E> it = GlimmerScannerMode.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                int backendValue = ((GlimmerScannerMode) obj).getBackendValue();
                if (num != null && backendValue == num.intValue()) {
                    break;
                }
            }
            return (GlimmerScannerMode) obj;
        }
    }
}

package com.arizonagames.feature.minigames.media.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/arizonagames/feature/minigames/media/model/MediaCardState;", "", "<init>", "(Ljava/lang/String;I)V", "HIDDEN", "OPENED", "MATCHED", "ERROR", "media"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class MediaCardState {
    private static final EnumEntries $ENTRIES;
    private static final MediaCardState[] $VALUES;
    public static final MediaCardState HIDDEN = new MediaCardState("HIDDEN", 0);
    public static final MediaCardState OPENED = new MediaCardState("OPENED", 1);
    public static final MediaCardState MATCHED = new MediaCardState("MATCHED", 2);
    public static final MediaCardState ERROR = new MediaCardState("ERROR", 3);

    private static final MediaCardState[] $values() {
        return new MediaCardState[]{HIDDEN, OPENED, MATCHED, ERROR};
    }

    public static EnumEntries<MediaCardState> getEntries() {
        return $ENTRIES;
    }

    public static MediaCardState valueOf(String str) {
        return (MediaCardState) Enum.valueOf(MediaCardState.class, str);
    }

    public static MediaCardState[] values() {
        return (MediaCardState[]) $VALUES.clone();
    }

    private MediaCardState(String str, int i) {
    }

    static {
        MediaCardState[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}

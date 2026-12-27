package com.arizonagames.feature.minigames.media.model;

import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lcom/arizonagames/feature/minigames/media/model/MediaEditionId;", "", "code", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getCode", "()Ljava/lang/String;", "LOS_SANTOS", "LAS_VENTURAS", "SAN_FIERRO", "Companion", "media"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class MediaEditionId {
    private static final EnumEntries $ENTRIES;
    private static final MediaEditionId[] $VALUES;
    public static final Companion Companion;
    private final String code;
    public static final MediaEditionId LOS_SANTOS = new MediaEditionId("LOS_SANTOS", 0, "ls");
    public static final MediaEditionId LAS_VENTURAS = new MediaEditionId("LAS_VENTURAS", 1, "lv");
    public static final MediaEditionId SAN_FIERRO = new MediaEditionId("SAN_FIERRO", 2, CmcdConfiguration.KEY_STREAMING_FORMAT);

    private static final MediaEditionId[] $values() {
        return new MediaEditionId[]{LOS_SANTOS, LAS_VENTURAS, SAN_FIERRO};
    }

    public static EnumEntries<MediaEditionId> getEntries() {
        return $ENTRIES;
    }

    public static MediaEditionId valueOf(String str) {
        return (MediaEditionId) Enum.valueOf(MediaEditionId.class, str);
    }

    public static MediaEditionId[] values() {
        return (MediaEditionId[]) $VALUES.clone();
    }

    private MediaEditionId(String str, int i, String str2) {
        this.code = str2;
    }

    public final String getCode() {
        return this.code;
    }

    static {
        MediaEditionId[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        Companion = new Companion(null);
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/arizonagames/feature/minigames/media/model/MediaEditionId$Companion;", "", "<init>", "()V", "fromCode", "Lcom/arizonagames/feature/minigames/media/model/MediaEditionId;", "code", "", "media"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final MediaEditionId fromCode(String str) {
            Object obj;
            Iterator<E> it = MediaEditionId.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (Intrinsics.areEqual(((MediaEditionId) obj).getCode(), str)) {
                    break;
                }
            }
            return (MediaEditionId) obj;
        }
    }
}

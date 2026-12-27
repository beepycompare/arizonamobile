package com.arizonagames.feature.arizona.giftnote;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/arizonagames/feature/arizona/giftnote/GiftNoteCloseDto;", "", "action", "", "<init>", "(Ljava/lang/String;)V", "getAction", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "gift-note"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class GiftNoteCloseDto {
    private final String action;

    public GiftNoteCloseDto() {
        this(null, 1, null);
    }

    public static GiftNoteCloseDto copy$default(GiftNoteCloseDto giftNoteCloseDto, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = giftNoteCloseDto.action;
        }
        return giftNoteCloseDto.copy(str);
    }

    public final String component1() {
        return this.action;
    }

    public final GiftNoteCloseDto copy(String action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return new GiftNoteCloseDto(action);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof GiftNoteCloseDto) && Intrinsics.areEqual(this.action, ((GiftNoteCloseDto) obj).action);
    }

    public int hashCode() {
        return this.action.hashCode();
    }

    public String toString() {
        return "GiftNoteCloseDto(action=" + this.action + ")";
    }

    public GiftNoteCloseDto(String action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.action = action;
    }

    public GiftNoteCloseDto(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? GiftNoteProtocol.ACTION_CLOSE : str);
    }

    public final String getAction() {
        return this.action;
    }
}

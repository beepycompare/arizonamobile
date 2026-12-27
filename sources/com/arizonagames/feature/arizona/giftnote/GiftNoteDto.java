package com.arizonagames.feature.arizona.giftnote;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/arizonagames/feature/arizona/giftnote/GiftNoteDto;", "", "text", "", "signature", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "getSignature", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "gift-note"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class GiftNoteDto {
    private final String signature;
    private final String text;

    public GiftNoteDto() {
        this(null, null, 3, null);
    }

    public static GiftNoteDto copy$default(GiftNoteDto giftNoteDto, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = giftNoteDto.text;
        }
        if ((i & 2) != 0) {
            str2 = giftNoteDto.signature;
        }
        return giftNoteDto.copy(str, str2);
    }

    public final String component1() {
        return this.text;
    }

    public final String component2() {
        return this.signature;
    }

    public final GiftNoteDto copy(String str, String str2) {
        return new GiftNoteDto(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GiftNoteDto) {
            GiftNoteDto giftNoteDto = (GiftNoteDto) obj;
            return Intrinsics.areEqual(this.text, giftNoteDto.text) && Intrinsics.areEqual(this.signature, giftNoteDto.signature);
        }
        return false;
    }

    public int hashCode() {
        String str = this.text;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.signature;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        String str = this.text;
        return "GiftNoteDto(text=" + str + ", signature=" + this.signature + ")";
    }

    public GiftNoteDto(String str, String str2) {
        this.text = str;
        this.signature = str2;
    }

    public GiftNoteDto(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
    }

    public final String getText() {
        return this.text;
    }

    public final String getSignature() {
        return this.signature;
    }
}

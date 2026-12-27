package com.arizonagames.feature.arizona.giftnote;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0080\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/arizonagames/feature/arizona/giftnote/GiftNoteContent;", "", "text", "", "signature", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "getSignature", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "gift-note"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class GiftNoteContent {
    public static final Companion Companion = new Companion(null);
    public static final String NO_SIGNATURE = "-";
    private final String signature;
    private final String text;

    public static GiftNoteContent copy$default(GiftNoteContent giftNoteContent, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = giftNoteContent.text;
        }
        if ((i & 2) != 0) {
            str2 = giftNoteContent.signature;
        }
        return giftNoteContent.copy(str, str2);
    }

    public final String component1() {
        return this.text;
    }

    public final String component2() {
        return this.signature;
    }

    public final GiftNoteContent copy(String text, String str) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new GiftNoteContent(text, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GiftNoteContent) {
            GiftNoteContent giftNoteContent = (GiftNoteContent) obj;
            return Intrinsics.areEqual(this.text, giftNoteContent.text) && Intrinsics.areEqual(this.signature, giftNoteContent.signature);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = this.text.hashCode() * 31;
        String str = this.signature;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        String str = this.text;
        return "GiftNoteContent(text=" + str + ", signature=" + this.signature + ")";
    }

    public GiftNoteContent(String text, String str) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
        this.signature = str;
    }

    public final String getText() {
        return this.text;
    }

    public final String getSignature() {
        return this.signature;
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/arizonagames/feature/arizona/giftnote/GiftNoteContent$Companion;", "", "<init>", "()V", "NO_SIGNATURE", "", "resolve", "Lcom/arizonagames/feature/arizona/giftnote/GiftNoteContent;", "dto", "Lcom/arizonagames/feature/arizona/giftnote/GiftNoteDto;", "fallbackText", "fallbackSignature", "gift-note"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final GiftNoteContent resolve(GiftNoteDto giftNoteDto, String fallbackText, String fallbackSignature) {
            String signature;
            String text;
            Intrinsics.checkNotNullParameter(fallbackText, "fallbackText");
            Intrinsics.checkNotNullParameter(fallbackSignature, "fallbackSignature");
            if (giftNoteDto != null && (text = giftNoteDto.getText()) != null) {
                if (StringsKt.isBlank(text)) {
                    text = null;
                }
                if (text != null) {
                    fallbackText = text;
                }
            }
            String obj = (giftNoteDto == null || (signature = giftNoteDto.getSignature()) == null) ? null : StringsKt.trim((CharSequence) signature).toString();
            if (obj != null && !Intrinsics.areEqual(obj, "")) {
                fallbackSignature = Intrinsics.areEqual(obj, "-") ? null : obj;
            }
            return new GiftNoteContent(fallbackText, fallbackSignature);
        }
    }
}

package ru.mrlargha.commonui.utils.emoji;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0016"}, d2 = {"Lru/mrlargha/commonui/utils/emoji/RichTextTimerState;", "", "text", "", "isDone", "", "showsEndText", "<init>", "(Ljava/lang/String;ZZ)V", "getText", "()Ljava/lang/String;", "()Z", "getShowsEndText", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class RichTextTimerState {
    private final boolean isDone;
    private final boolean showsEndText;
    private final String text;

    public static RichTextTimerState copy$default(RichTextTimerState richTextTimerState, String str, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = richTextTimerState.text;
        }
        if ((i & 2) != 0) {
            z = richTextTimerState.isDone;
        }
        if ((i & 4) != 0) {
            z2 = richTextTimerState.showsEndText;
        }
        return richTextTimerState.copy(str, z, z2);
    }

    public final String component1() {
        return this.text;
    }

    public final boolean component2() {
        return this.isDone;
    }

    public final boolean component3() {
        return this.showsEndText;
    }

    public final RichTextTimerState copy(String text, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new RichTextTimerState(text, z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RichTextTimerState) {
            RichTextTimerState richTextTimerState = (RichTextTimerState) obj;
            return Intrinsics.areEqual(this.text, richTextTimerState.text) && this.isDone == richTextTimerState.isDone && this.showsEndText == richTextTimerState.showsEndText;
        }
        return false;
    }

    public int hashCode() {
        return (((this.text.hashCode() * 31) + Boolean.hashCode(this.isDone)) * 31) + Boolean.hashCode(this.showsEndText);
    }

    public String toString() {
        String str = this.text;
        boolean z = this.isDone;
        return "RichTextTimerState(text=" + str + ", isDone=" + z + ", showsEndText=" + this.showsEndText + ")";
    }

    public RichTextTimerState(String text, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
        this.isDone = z;
        this.showsEndText = z2;
    }

    public final String getText() {
        return this.text;
    }

    public final boolean isDone() {
        return this.isDone;
    }

    public final boolean getShowsEndText() {
        return this.showsEndText;
    }
}

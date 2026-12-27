package ru.mrlargha.commonui.utils.emoji;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lru/mrlargha/commonui/utils/emoji/RichTextTimerSource;", "", "text", "", "timers", "", "Lru/mrlargha/commonui/utils/emoji/RichTextTimer;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getText", "()Ljava/lang/String;", "getTimers", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class RichTextTimerSource {
    private final String text;
    private final List<RichTextTimer> timers;

    public static RichTextTimerSource copy$default(RichTextTimerSource richTextTimerSource, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = richTextTimerSource.text;
        }
        if ((i & 2) != 0) {
            list = richTextTimerSource.timers;
        }
        return richTextTimerSource.copy(str, list);
    }

    public final String component1() {
        return this.text;
    }

    public final List<RichTextTimer> component2() {
        return this.timers;
    }

    public final RichTextTimerSource copy(String text, List<RichTextTimer> timers) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(timers, "timers");
        return new RichTextTimerSource(text, timers);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RichTextTimerSource) {
            RichTextTimerSource richTextTimerSource = (RichTextTimerSource) obj;
            return Intrinsics.areEqual(this.text, richTextTimerSource.text) && Intrinsics.areEqual(this.timers, richTextTimerSource.timers);
        }
        return false;
    }

    public int hashCode() {
        return (this.text.hashCode() * 31) + this.timers.hashCode();
    }

    public String toString() {
        String str = this.text;
        return "RichTextTimerSource(text=" + str + ", timers=" + this.timers + ")";
    }

    public RichTextTimerSource(String text, List<RichTextTimer> timers) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(timers, "timers");
        this.text = text;
        this.timers = timers;
    }

    public final String getText() {
        return this.text;
    }

    public final List<RichTextTimer> getTimers() {
        return this.timers;
    }
}

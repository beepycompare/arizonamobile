package ru.mrlargha.commonui.utils.emoji;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0007HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lru/mrlargha/commonui/utils/emoji/RichTextTimer;", "", "startSec", "", "countUp", "", "endText", "", "<init>", "(JZLjava/lang/String;)V", "getStartSec", "()J", "getCountUp", "()Z", "getEndText", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class RichTextTimer {
    private final boolean countUp;
    private final String endText;
    private final long startSec;

    public static RichTextTimer copy$default(RichTextTimer richTextTimer, long j, boolean z, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            j = richTextTimer.startSec;
        }
        if ((i & 2) != 0) {
            z = richTextTimer.countUp;
        }
        if ((i & 4) != 0) {
            str = richTextTimer.endText;
        }
        return richTextTimer.copy(j, z, str);
    }

    public final long component1() {
        return this.startSec;
    }

    public final boolean component2() {
        return this.countUp;
    }

    public final String component3() {
        return this.endText;
    }

    public final RichTextTimer copy(long j, boolean z, String endText) {
        Intrinsics.checkNotNullParameter(endText, "endText");
        return new RichTextTimer(j, z, endText);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RichTextTimer) {
            RichTextTimer richTextTimer = (RichTextTimer) obj;
            return this.startSec == richTextTimer.startSec && this.countUp == richTextTimer.countUp && Intrinsics.areEqual(this.endText, richTextTimer.endText);
        }
        return false;
    }

    public int hashCode() {
        return (((Long.hashCode(this.startSec) * 31) + Boolean.hashCode(this.countUp)) * 31) + this.endText.hashCode();
    }

    public String toString() {
        long j = this.startSec;
        boolean z = this.countUp;
        return "RichTextTimer(startSec=" + j + ", countUp=" + z + ", endText=" + this.endText + ")";
    }

    public RichTextTimer(long j, boolean z, String endText) {
        Intrinsics.checkNotNullParameter(endText, "endText");
        this.startSec = j;
        this.countUp = z;
        this.endText = endText;
    }

    public final long getStartSec() {
        return this.startSec;
    }

    public final boolean getCountUp() {
        return this.countUp;
    }

    public final String getEndText() {
        return this.endText;
    }
}

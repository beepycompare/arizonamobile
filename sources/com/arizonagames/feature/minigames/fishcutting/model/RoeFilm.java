package com.arizonagames.feature.minigames.fishcutting.model;

import androidx.media3.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/arizonagames/feature/minigames/fishcutting/model/RoeFilm;", "", TtmlNode.START, "Lcom/arizonagames/feature/minigames/fishcutting/model/BoardPoint;", TtmlNode.END, "cut", "", "<init>", "(Lcom/arizonagames/feature/minigames/fishcutting/model/BoardPoint;Lcom/arizonagames/feature/minigames/fishcutting/model/BoardPoint;Z)V", "getStart", "()Lcom/arizonagames/feature/minigames/fishcutting/model/BoardPoint;", "getEnd", "getCut", "()Z", "setCut", "(Z)V", "fish-cutting"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class RoeFilm {
    private boolean cut;
    private final BoardPoint end;
    private final BoardPoint start;

    public RoeFilm(BoardPoint start, BoardPoint end, boolean z) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(end, "end");
        this.start = start;
        this.end = end;
        this.cut = z;
    }

    public RoeFilm(BoardPoint boardPoint, BoardPoint boardPoint2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(boardPoint, boardPoint2, (i & 4) != 0 ? false : z);
    }

    public final boolean getCut() {
        return this.cut;
    }

    public final BoardPoint getEnd() {
        return this.end;
    }

    public final BoardPoint getStart() {
        return this.start;
    }

    public final void setCut(boolean z) {
        this.cut = z;
    }
}

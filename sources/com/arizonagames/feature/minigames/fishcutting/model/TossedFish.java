package com.arizonagames.feature.minigames.fishcutting.model;

import androidx.constraintlayout.motion.widget.Key;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/arizonagames/feature/minigames/fishcutting/model/TossedFish;", "Lcom/arizonagames/feature/minigames/fishcutting/model/FlyingBody;", "x", "", "y", "length", "velocityX", "velocityY", Key.ROTATION, "rotationSpeed", "lines", "", "Lcom/arizonagames/feature/minigames/fishcutting/model/CutLine;", "<init>", "(DDDDDDDLjava/util/List;)V", "getLength", "()D", "getLines", "()Ljava/util/List;", "fish-cutting"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class TossedFish extends FlyingBody {
    private final double length;
    private final List<CutLine> lines;

    public TossedFish(double d, double d2, double d3, double d4, double d5, double d6, double d7, List<CutLine> lines) {
        super(d, d2, d4, d5, d6, d7);
        Intrinsics.checkNotNullParameter(lines, "lines");
        this.length = d3;
        this.lines = lines;
    }

    public final double getLength() {
        return this.length;
    }

    public final List<CutLine> getLines() {
        return this.lines;
    }
}

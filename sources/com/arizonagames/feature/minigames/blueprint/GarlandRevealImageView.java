package com.arizonagames.feature.minigames.blueprint;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B+\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u001a\u0002\b\n¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0007J\u000e\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0007J\u0006\u0010\u0019\u001a\u00020\u0016J\u0010\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001cH\u0014R\u001e\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001e\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/arizonagames/feature/minigames/blueprint/GarlandRevealImageView;", "Landroidx/appcompat/widget/AppCompatImageView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lkotlin/jvm/JvmOverloads;", "value", "columns", "getColumns", "()I", "rows", "getRows", "revealed", "", "clipPath", "Landroid/graphics/Path;", "setGrid", "", "reveal", FirebaseAnalytics.Param.INDEX, "reset", "onDraw", "canvas", "Landroid/graphics/Canvas;", "blueprint"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class GarlandRevealImageView extends AppCompatImageView {
    private final Path clipPath;
    private int columns;
    private final Set<Integer> revealed;
    private int rows;

    public GarlandRevealImageView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public GarlandRevealImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public GarlandRevealImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.columns = 3;
        this.rows = 2;
        this.revealed = new LinkedHashSet();
        this.clipPath = new Path();
    }

    public GarlandRevealImageView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final int getColumns() {
        return this.columns;
    }

    public final int getRows() {
        return this.rows;
    }

    public final void setGrid(int i, int i2) {
        this.columns = i;
        this.rows = i2;
        this.revealed.clear();
        invalidate();
    }

    public final void reveal(int i) {
        if (this.revealed.add(Integer.valueOf(i))) {
            invalidate();
        }
    }

    public final void reset() {
        this.revealed.clear();
        invalidate();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.revealed.isEmpty()) {
            return;
        }
        float width = getWidth() / this.columns;
        float height = getHeight() / this.rows;
        this.clipPath.reset();
        for (Number number : this.revealed) {
            int intValue = number.intValue();
            int i = this.columns;
            int i2 = intValue % i;
            int i3 = intValue / i;
            this.clipPath.addRect(i2 * width, i3 * height, (i2 + 1) * width, (i3 + 1) * height, Path.Direction.CW);
        }
        int save = canvas.save();
        canvas.clipPath(this.clipPath);
        super.onDraw(canvas);
        canvas.restoreToCount(save);
    }
}

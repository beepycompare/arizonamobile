package com.arizonagames.feature.minigames.blueprint;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B+\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u001a\u0002\b\n¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0014R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/arizonagames/feature/minigames/blueprint/BlueprintGridPanelView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lkotlin/jvm/JvmOverloads;", "minorPaint", "Landroid/graphics/Paint;", "majorPaint", "borderPaint", "onDraw", "", "canvas", "Landroid/graphics/Canvas;", "Companion", "blueprint"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class BlueprintGridPanelView extends View {
    @Deprecated
    public static final int MAJOR_EVERY = 5;
    @Deprecated
    public static final float MINOR_CELLS_BY_HEIGHT = 30.0f;
    private final Paint borderPaint;
    private final Paint majorPaint;
    private final Paint minorPaint;
    private static final Companion Companion = new Companion(null);
    private static final int FILL_COLOR = Color.parseColor("#1E4FA6");
    private static final int MINOR_LINE_COLOR = Color.parseColor("#264E8FD9");
    private static final int MAJOR_LINE_COLOR = Color.parseColor("#4D7FB2F0");
    private static final int BORDER_COLOR = Color.parseColor("#9978A6E6");

    public BlueprintGridPanelView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public BlueprintGridPanelView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public BlueprintGridPanelView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        paint.setColor(MINOR_LINE_COLOR);
        this.minorPaint = paint;
        Paint paint2 = new Paint();
        paint2.setColor(MAJOR_LINE_COLOR);
        this.majorPaint = paint2;
        Paint paint3 = new Paint(1);
        paint3.setColor(BORDER_COLOR);
        paint3.setStyle(Paint.Style.STROKE);
        this.borderPaint = paint3;
    }

    public BlueprintGridPanelView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float width = getWidth();
        float height = getHeight();
        if (width <= 0.0f || height <= 0.0f) {
            return;
        }
        canvas.drawColor(FILL_COLOR);
        float f = height / 30.0f;
        float coerceAtLeast = RangesKt.coerceAtLeast(height / 400.0f, 1.0f);
        this.minorPaint.setStrokeWidth(coerceAtLeast);
        this.majorPaint.setStrokeWidth(1.5f * coerceAtLeast);
        int i = 0;
        float f2 = 0.0f;
        int i2 = 0;
        while (f2 <= width) {
            canvas.drawLine(f2, 0.0f, f2, height, i2 % 5 == 0 ? this.majorPaint : this.minorPaint);
            f2 += f;
            i2++;
        }
        float f3 = 0.0f;
        while (f3 <= height) {
            canvas.drawLine(0.0f, f3, width, f3, i % 5 == 0 ? this.majorPaint : this.minorPaint);
            f3 += f;
            i++;
        }
        float f4 = coerceAtLeast * 2.0f;
        this.borderPaint.setStrokeWidth(f4);
        float f5 = f4 / 2.0f;
        canvas.drawRect(f5, f5, width - f5, height - f5, this.borderPaint);
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\r\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\nR\u0011\u0010\u000f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\n¨\u0006\u0011"}, d2 = {"Lcom/arizonagames/feature/minigames/blueprint/BlueprintGridPanelView$Companion;", "", "<init>", "()V", "MINOR_CELLS_BY_HEIGHT", "", "MAJOR_EVERY", "", "FILL_COLOR", "getFILL_COLOR", "()I", "MINOR_LINE_COLOR", "getMINOR_LINE_COLOR", "MAJOR_LINE_COLOR", "getMAJOR_LINE_COLOR", "BORDER_COLOR", "getBORDER_COLOR", "blueprint"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int getFILL_COLOR() {
            return BlueprintGridPanelView.FILL_COLOR;
        }

        public final int getMINOR_LINE_COLOR() {
            return BlueprintGridPanelView.MINOR_LINE_COLOR;
        }

        public final int getMAJOR_LINE_COLOR() {
            return BlueprintGridPanelView.MAJOR_LINE_COLOR;
        }

        public final int getBORDER_COLOR() {
            return BlueprintGridPanelView.BORDER_COLOR;
        }
    }
}

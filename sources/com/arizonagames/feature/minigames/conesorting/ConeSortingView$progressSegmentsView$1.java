package com.arizonagames.feature.minigames.conesorting;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u000e"}, d2 = {"com/arizonagames/feature/minigames/conesorting/ConeSortingView$progressSegmentsView$1", "Landroid/view/View;", "segmentPaint", "Landroid/graphics/Paint;", "completed", "", "getCompleted", "()I", "setCompleted", "(I)V", "onDraw", "", "canvas", "Landroid/graphics/Canvas;", "cone-sorting"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ConeSortingView$progressSegmentsView$1 extends View {
    private int completed;
    private final Paint segmentPaint;
    final ConeSortingView this$0;

    ConeSortingView$progressSegmentsView$1(Context context, ConeSortingView coneSortingView) {
        super(context);
        this.this$0 = coneSortingView;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        this.segmentPaint = paint;
        setWillNotDraw(false);
        setImportantForAccessibility(2);
    }

    public final int getCompleted() {
        return this.completed;
    }

    public final void setCompleted(int i) {
        this.completed = i;
    }

    @Override
    protected void onDraw(Canvas canvas) {
        float f;
        float f2;
        int i;
        int i2;
        int i3;
        float f3;
        int i4;
        float f4;
        int argb;
        float f5;
        float f6;
        float f7;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        f = this.this$0.designScale;
        float f8 = f * 30.0f;
        f2 = this.this$0.designScale;
        float f9 = f2 * 6.0f;
        i = this.this$0.insetLeft;
        float width = getWidth() - i;
        i2 = this.this$0.insetRight;
        float max = Math.max(1.0f, width - i2);
        i3 = this.this$0.insetLeft;
        float f10 = i3 + max;
        f3 = this.this$0.designScale;
        float f11 = f10 - (f3 * 356.0f);
        i4 = this.this$0.insetTop;
        f4 = this.this$0.designScale;
        float f12 = i4 + (f4 * 139.0f);
        ConeSortingView coneSortingView = this.this$0;
        for (int i5 = 0; i5 < 4; i5++) {
            Paint paint = this.segmentPaint;
            if (i5 < this.completed) {
                argb = coneSortingView.config.getAppearance().getAccentColor();
            } else {
                argb = Color.argb(150, 210, 216, 220);
            }
            paint.setColor(argb);
            float f13 = f11 + (i5 * (f8 + f9));
            f5 = coneSortingView.designScale;
            f6 = coneSortingView.designScale;
            f7 = coneSortingView.designScale;
            canvas.drawRoundRect(f13, f12, f13 + f8, (f5 * 5.0f) + f12, f6 * 2.0f, f7 * 2.0f, this.segmentPaint);
        }
    }
}

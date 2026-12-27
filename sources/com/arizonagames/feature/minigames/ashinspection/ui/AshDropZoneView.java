package com.arizonagames.feature.minigames.ashinspection.ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import ru.mrlargha.commonui.R;
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0000\u0018\u0000 '2\u00020\u0001:\u0001'B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u001a\u0002\b\b¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0013J\u000e\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001cJ\u0006\u0010\u001d\u001a\u00020\u0018J\u0010\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020 H\u0014J\b\u0010!\u001a\u00020\u0018H\u0014J \u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020#2\u0006\u0010&\u001a\u00020\nH\u0002R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/arizonagames/feature/minigames/ashinspection/ui/AshDropZoneView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lkotlin/jvm/JvmOverloads;", "dash", "", "stroke", "corner", "borderPaint", "Landroid/graphics/Paint;", "fillPaint", "rect", "Landroid/graphics/RectF;", "hover", "", "error", "errorAnimator", "Landroid/animation/ValueAnimator;", "setHover", "", "value", "flashError", "durationMs", "", "resetState", "onDraw", "canvas", "Landroid/graphics/Canvas;", "onDetachedFromWindow", "blend", "", "from", TypedValues.TransitionType.S_TO, "t", "Companion", "ash-inspection"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class AshDropZoneView extends FrameLayout {
    private final Paint borderPaint;
    private final float corner;
    private final float dash;
    private float error;
    private ValueAnimator errorAnimator;
    private final Paint fillPaint;
    private boolean hover;
    private final RectF rect;
    private final float stroke;
    private static final Companion Companion = new Companion(null);
    private static final int NORMAL_BORDER = Color.rgb(166, 158, 145);
    private static final int HOVER_BORDER = Color.rgb(255, 140, 0);
    private static final int HOVER_FILL = Color.argb(46, 255, 140, 0);
    private static final int ERROR_BORDER = Color.rgb(214, 64, 52);
    private static final int ERROR_FILL = Color.argb(84, 250, 128, 114);

    public AshDropZoneView(Context context) {
        this(context, null, 2, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public AshDropZoneView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        float dimension = getResources().getDimension(R.dimen._2sdp);
        this.dash = dimension;
        float dimension2 = getResources().getDimension(R.dimen._1sdp) * 0.6f;
        this.stroke = dimension2;
        this.corner = getResources().getDimension(R.dimen._1sdp);
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(dimension2);
        paint.setPathEffect(new DashPathEffect(new float[]{dimension, 0.75f * dimension}, 0.0f));
        this.borderPaint = paint;
        this.fillPaint = new Paint(1);
        this.rect = new RectF();
        setWillNotDraw(false);
    }

    public AshDropZoneView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    public final void setHover(boolean z) {
        if (this.hover == z) {
            return;
        }
        this.hover = z;
        invalidate();
    }

    public final void flashError(long j) {
        ValueAnimator valueAnimator = this.errorAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(j);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                AshDropZoneView.flashError$lambda$0$0(AshDropZoneView.this, valueAnimator2);
            }
        });
        ofFloat.start();
        this.errorAnimator = ofFloat;
    }

    public static final void flashError$lambda$0$0(AshDropZoneView ashDropZoneView, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float floatValue = ((Float) animatedValue).floatValue();
        ashDropZoneView.error = floatValue < 0.2f ? floatValue / 0.2f : 1.0f - ((floatValue - 0.2f) / 0.8f);
        ashDropZoneView.invalidate();
    }

    public final void resetState() {
        ValueAnimator valueAnimator = this.errorAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.error = 0.0f;
        this.hover = false;
        invalidate();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        int i;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float f = this.stroke / 2.0f;
        this.rect.set(f, f, getWidth() - f, getHeight() - f);
        float f2 = this.error;
        int i2 = 0;
        if (f2 > 0.0f) {
            i2 = blend(0, ERROR_FILL, f2);
        } else if (this.hover) {
            i2 = HOVER_FILL;
        }
        if (Color.alpha(i2) > 0) {
            this.fillPaint.setColor(i2);
            RectF rectF = this.rect;
            float f3 = this.corner;
            canvas.drawRoundRect(rectF, f3, f3, this.fillPaint);
        }
        Paint paint = this.borderPaint;
        float f4 = this.error;
        if (f4 > 0.0f) {
            i = blend(NORMAL_BORDER, ERROR_BORDER, f4);
        } else {
            i = this.hover ? HOVER_BORDER : NORMAL_BORDER;
        }
        paint.setColor(i);
        RectF rectF2 = this.rect;
        float f5 = this.corner;
        canvas.drawRoundRect(rectF2, f5, f5, this.borderPaint);
        super.onDraw(canvas);
    }

    @Override
    protected void onDetachedFromWindow() {
        ValueAnimator valueAnimator = this.errorAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        super.onDetachedFromWindow();
    }

    private final int blend(int i, int i2, float f) {
        float coerceIn = RangesKt.coerceIn(f, 0.0f, 1.0f);
        return Color.argb((int) (Color.alpha(i) + ((Color.alpha(i2) - Color.alpha(i)) * coerceIn)), (int) (Color.red(i) + ((Color.red(i2) - Color.red(i)) * coerceIn)), (int) (Color.green(i) + ((Color.green(i2) - Color.green(i)) * coerceIn)), (int) (Color.blue(i) + ((Color.blue(i2) - Color.blue(i)) * coerceIn)));
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/arizonagames/feature/minigames/ashinspection/ui/AshDropZoneView$Companion;", "", "<init>", "()V", "NORMAL_BORDER", "", "getNORMAL_BORDER", "()I", "HOVER_BORDER", "getHOVER_BORDER", "HOVER_FILL", "getHOVER_FILL", "ERROR_BORDER", "getERROR_BORDER", "ERROR_FILL", "getERROR_FILL", "ash-inspection"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int getNORMAL_BORDER() {
            return AshDropZoneView.NORMAL_BORDER;
        }

        public final int getHOVER_BORDER() {
            return AshDropZoneView.HOVER_BORDER;
        }

        public final int getHOVER_FILL() {
            return AshDropZoneView.HOVER_FILL;
        }

        public final int getERROR_BORDER() {
            return AshDropZoneView.ERROR_BORDER;
        }

        public final int getERROR_FILL() {
            return AshDropZoneView.ERROR_FILL;
        }
    }
}

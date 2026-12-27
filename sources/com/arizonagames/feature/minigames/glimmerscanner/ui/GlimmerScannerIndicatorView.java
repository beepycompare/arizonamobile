package com.arizonagames.feature.minigames.glimmerscanner.ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.arizona.launcher.UpdateActivity;
import com.arizonagames.feature.arizona.santachase.SantaChaseIntroScreen;
import com.arizonagames.feature.minigames.glimmerscanner.model.GlimmerScannerMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 22\u00020\u0001:\u00012B+\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u001a\u0002\b\n¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u000eJ\b\u0010\u001e\u001a\u00020\u001bH\u0014J\b\u0010\u001f\u001a\u00020\u001bH\u0014J\u0018\u0010 \u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u0007H\u0014J\b\u0010#\u001a\u00020\u001bH\u0002J\u0010\u0010$\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020&H\u0014J0\u0010'\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020&2\u0006\u0010(\u001a\u00020\u00102\u0006\u0010)\u001a\u00020\u00102\u0006\u0010*\u001a\u00020\u00102\u0006\u0010+\u001a\u00020\u0007H\u0002J0\u0010,\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020&2\u0006\u0010(\u001a\u00020\u00102\u0006\u0010)\u001a\u00020\u00102\u0006\u0010*\u001a\u00020\u00102\u0006\u0010+\u001a\u00020\u0007H\u0002J0\u0010-\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020&2\u0006\u0010(\u001a\u00020\u00102\u0006\u0010)\u001a\u00020\u00102\u0006\u0010*\u001a\u00020\u00102\u0006\u0010+\u001a\u00020\u0007H\u0002J0\u0010.\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020&2\u0006\u0010(\u001a\u00020\u00102\u0006\u0010)\u001a\u00020\u00102\u0006\u0010*\u001a\u00020\u00102\u0006\u0010+\u001a\u00020\u0007H\u0002J\u0018\u0010/\u001a\u00020\u00072\u0006\u00100\u001a\u00020\u00072\u0006\u00101\u001a\u00020\u0007H\u0002R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/arizonagames/feature/minigames/glimmerscanner/ui/GlimmerScannerIndicatorView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lkotlin/jvm/JvmOverloads;", UpdateActivity.UPDATE_MODE, "Lcom/arizonagames/feature/minigames/glimmerscanner/model/GlimmerScannerMode;", "pulseMs", "", TypedValues.CycleType.S_WAVE_PHASE, "", "animator", "Landroid/animation/ValueAnimator;", "fillPaint", "Landroid/graphics/Paint;", "strokePaint", "glowPaint", "barPaint", "rect", "Landroid/graphics/RectF;", "render", "", "newMode", "newPulseMs", "onAttachedToWindow", "onDetachedFromWindow", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "startAnimation", "onDraw", "canvas", "Landroid/graphics/Canvas;", "drawSweep", "cx", "cy", "radius", SantaChaseIntroScreen.ANNOTATION_ACCENT, "drawPulse", "drawWave", "drawPause", "withAlpha", "color", "alpha", "Companion", "glimmer-scanner"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class GlimmerScannerIndicatorView extends View {
    private ValueAnimator animator;
    private final Paint barPaint;
    private final Paint fillPaint;
    private final Paint glowPaint;
    private GlimmerScannerMode mode;
    private float phase;
    private long pulseMs;
    private final RectF rect;
    private final Paint strokePaint;
    private static final Companion Companion = new Companion(null);
    private static final int TEAL = Color.parseColor("#1FD6E6");
    private static final int YELLOW = Color.parseColor("#F5C211");
    private static final int DARK = Color.parseColor("#0B1820");

    @Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
    public static final class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[GlimmerScannerMode.values().length];
            try {
                iArr[GlimmerScannerMode.SEARCH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GlimmerScannerMode.FOUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[GlimmerScannerMode.RECORD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[GlimmerScannerMode.PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public GlimmerScannerIndicatorView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public GlimmerScannerIndicatorView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public GlimmerScannerIndicatorView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mode = GlimmerScannerMode.SEARCH;
        this.pulseMs = 1500L;
        this.fillPaint = new Paint(1);
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        this.strokePaint = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.STROKE);
        this.glowPaint = paint2;
        Paint paint3 = new Paint(1);
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeCap(Paint.Cap.ROUND);
        this.barPaint = paint3;
        this.rect = new RectF();
    }

    public GlimmerScannerIndicatorView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final void render(GlimmerScannerMode newMode, long j) {
        Intrinsics.checkNotNullParameter(newMode, "newMode");
        boolean z = (newMode == this.mode && j == this.pulseMs && this.animator != null) ? false : true;
        this.mode = newMode;
        this.pulseMs = j;
        if (z && isAttachedToWindow()) {
            startAnimation();
        }
        invalidate();
    }

    @Override
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        startAnimation();
    }

    @Override
    protected void onDetachedFromWindow() {
        ValueAnimator valueAnimator = this.animator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.animator = null;
        super.onDetachedFromWindow();
    }

    @Override
    protected void onMeasure(int i, int i2) {
        int min = Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        setMeasuredDimension(min, min);
    }

    private final void startAnimation() {
        ValueAnimator valueAnimator = this.animator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (this.mode == GlimmerScannerMode.PAUSE) {
            this.animator = null;
            this.phase = 0.0f;
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(this.pulseMs);
        ofFloat.setRepeatCount(-1);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                GlimmerScannerIndicatorView.startAnimation$lambda$0$0(GlimmerScannerIndicatorView.this, valueAnimator2);
            }
        });
        ofFloat.start();
        this.animator = ofFloat;
    }

    public static final void startAnimation$lambda$0$0(GlimmerScannerIndicatorView glimmerScannerIndicatorView, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        glimmerScannerIndicatorView.phase = ((Float) animatedValue).floatValue();
        glimmerScannerIndicatorView.invalidate();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        int[] iArr;
        int i;
        int i2;
        float f;
        int i3;
        float f2;
        float f3;
        float f4;
        float f5;
        int i4;
        int withAlpha;
        Paint paint;
        GlimmerScannerIndicatorView glimmerScannerIndicatorView = this;
        Canvas canvas2 = canvas;
        Intrinsics.checkNotNullParameter(canvas2, "canvas");
        float width = glimmerScannerIndicatorView.getWidth() / 2.0f;
        float height = glimmerScannerIndicatorView.getHeight() / 2.0f;
        float min = Math.min(glimmerScannerIndicatorView.getWidth(), glimmerScannerIndicatorView.getHeight()) / 2.0f;
        float f6 = min * 0.035f;
        float f7 = min - (2.5f * f6);
        int i5 = (glimmerScannerIndicatorView.mode == GlimmerScannerMode.FOUND || glimmerScannerIndicatorView.mode == GlimmerScannerMode.PAUSE) ? YELLOW : TEAL;
        boolean z = glimmerScannerIndicatorView.mode == GlimmerScannerMode.FOUND;
        glimmerScannerIndicatorView.fillPaint.setColor(-16777216);
        Paint paint2 = glimmerScannerIndicatorView.fillPaint;
        if (z) {
            iArr = new int[]{glimmerScannerIndicatorView.withAlpha(i5, 255), glimmerScannerIndicatorView.withAlpha(i5, 210), glimmerScannerIndicatorView.withAlpha(i5, 140)};
            i = 2;
        } else {
            int i6 = DARK;
            i = 2;
            iArr = new int[]{glimmerScannerIndicatorView.withAlpha(i5, 70), glimmerScannerIndicatorView.withAlpha(i6, 235), glimmerScannerIndicatorView.withAlpha(i6, 235)};
        }
        paint2.setShader(new RadialGradient(width, height, f7, iArr, new float[]{0.0f, 0.6f, 1.0f}, Shader.TileMode.CLAMP));
        canvas2.drawCircle(width, height, f7, glimmerScannerIndicatorView.fillPaint);
        if (glimmerScannerIndicatorView.mode != GlimmerScannerMode.RECORD) {
            if (z) {
                withAlpha = glimmerScannerIndicatorView.withAlpha(DARK, 90);
            } else {
                withAlpha = glimmerScannerIndicatorView.withAlpha(i5, glimmerScannerIndicatorView.mode == GlimmerScannerMode.PAUSE ? 60 : 120);
            }
            int i7 = withAlpha;
            glimmerScannerIndicatorView.strokePaint.setColor(i7);
            glimmerScannerIndicatorView.strokePaint.setStrokeWidth(f6 * 0.5f);
            int i8 = 1;
            while (true) {
                paint = glimmerScannerIndicatorView.strokePaint;
                if (i8 >= 5) {
                    break;
                }
                canvas2.drawCircle(width, height, (i8 * f7) / 5.0f, paint);
                i8++;
            }
            int i9 = i;
            f = 0.5f;
            i3 = 3;
            i2 = i9;
            canvas2.drawLine(width - f7, height, width + f7, height, paint);
            f2 = width;
            f3 = height;
            canvas2 = canvas;
            canvas2.drawLine(f2, height - f7, width, height + f7, glimmerScannerIndicatorView.strokePaint);
            if (glimmerScannerIndicatorView.mode != GlimmerScannerMode.PAUSE) {
                glimmerScannerIndicatorView.fillPaint.setShader(null);
                glimmerScannerIndicatorView.fillPaint.setColor(i7);
                canvas2.drawCircle(f2, f3, 1.2f * f6, glimmerScannerIndicatorView.fillPaint);
            }
        } else {
            i2 = i;
            f = 0.5f;
            i3 = 3;
            f2 = width;
            f3 = height;
        }
        int i10 = WhenMappings.$EnumSwitchMapping$0[glimmerScannerIndicatorView.mode.ordinal()];
        if (i10 != 1) {
            if (i10 == i2) {
                f4 = f3;
                f5 = f7;
                i4 = i5;
                glimmerScannerIndicatorView.drawPulse(canvas2, f2, f4, f5, i4);
            } else if (i10 == i3) {
                f4 = f3;
                f5 = f7;
                i4 = i5;
                glimmerScannerIndicatorView.drawWave(canvas2, f2, f4, f5, i4);
            } else if (i10 != 4) {
                throw new NoWhenBranchMatchedException();
            } else {
                f4 = f3;
                f5 = f7;
                i4 = i5;
                glimmerScannerIndicatorView.drawPause(canvas2, f2, f4, f5, i4);
            }
            glimmerScannerIndicatorView = this;
            canvas2 = canvas;
        } else {
            f4 = f3;
            f5 = f7;
            i4 = i5;
            glimmerScannerIndicatorView.drawSweep(canvas2, f2, f4, f5, i4);
        }
        glimmerScannerIndicatorView.glowPaint.setColor(glimmerScannerIndicatorView.withAlpha(i4, 70));
        glimmerScannerIndicatorView.glowPaint.setStrokeWidth(3.0f * f6);
        float f8 = f5 + (f6 * f);
        canvas2.drawCircle(f2, f4, f8, glimmerScannerIndicatorView.glowPaint);
        glimmerScannerIndicatorView.strokePaint.setColor(i4);
        glimmerScannerIndicatorView.strokePaint.setStrokeWidth(f6);
        canvas2.drawCircle(f2, f4, f8, glimmerScannerIndicatorView.strokePaint);
    }

    private final void drawSweep(Canvas canvas, float f, float f2, float f3, int i) {
        this.fillPaint.setColor(-16777216);
        this.fillPaint.setShader(new SweepGradient(f, f2, new int[]{0, 0, withAlpha(i, 150)}, new float[]{0.0f, 0.75f, 1.0f}));
        canvas.save();
        canvas.rotate(this.phase * 360.0f, f, f2);
        canvas.drawCircle(f, f2, f3, this.fillPaint);
        canvas.restore();
        this.fillPaint.setShader(null);
    }

    private final void drawPulse(Canvas canvas, float f, float f2, float f3, int i) {
        this.strokePaint.setColor(withAlpha(-1, (int) ((1.0f - this.phase) * 160.0f)));
        this.strokePaint.setStrokeWidth(0.03f * f3);
        canvas.drawCircle(f, f2, f3 * this.phase, this.strokePaint);
    }

    private final void drawWave(Canvas canvas, float f, float f2, float f3, int i) {
        float f4 = (1.3f * f3) / 15.0f;
        this.barPaint.setStrokeWidth(f4 * 0.45f);
        float f5 = f - ((14.0f * f4) / 2.0f);
        for (int i2 = 0; i2 < 15; i2++) {
            float f6 = i2;
            float abs = 1.0f - (Math.abs(f6 - 7.0f) / 7.0f);
            float abs2 = ((0.42f * abs) + 0.08f) * f3 * ((Math.abs((float) Math.sin(((this.phase * 2.0f) + (0.17f * f6)) * 3.1415927f)) * 0.45f) + 0.55f);
            this.barPaint.setColor(withAlpha(i, (int) (140.0f + (115.0f * abs))));
            float f7 = f5 + (f6 * f4);
            canvas.drawLine(f7, f2 - abs2, f7, f2 + abs2, this.barPaint);
        }
    }

    private final void drawPause(Canvas canvas, float f, float f2, float f3, int i) {
        this.fillPaint.setShader(null);
        this.fillPaint.setColor(i);
        float f4 = 0.13f * f3;
        float f5 = 0.42f * f3;
        float f6 = f3 * 0.08f;
        float f7 = 0.3f * f4;
        float f8 = f - f6;
        float f9 = f5 / 2.0f;
        float f10 = f2 - f9;
        float f11 = f2 + f9;
        this.rect.set(f8 - f4, f10, f8, f11);
        canvas.drawRoundRect(this.rect, f7, f7, this.fillPaint);
        float f12 = f + f6;
        this.rect.set(f12, f10, f4 + f12, f11);
        canvas.drawRoundRect(this.rect, f7, f7, this.fillPaint);
    }

    private final int withAlpha(int i, int i2) {
        return Color.argb(RangesKt.coerceIn(i2, 0, 255), Color.red(i), Color.green(i), Color.blue(i));
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/arizonagames/feature/minigames/glimmerscanner/ui/GlimmerScannerIndicatorView$Companion;", "", "<init>", "()V", "TEAL", "", "getTEAL", "()I", "YELLOW", "getYELLOW", "DARK", "getDARK", "glimmer-scanner"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int getTEAL() {
            return GlimmerScannerIndicatorView.TEAL;
        }

        public final int getYELLOW() {
            return GlimmerScannerIndicatorView.YELLOW;
        }

        public final int getDARK() {
            return GlimmerScannerIndicatorView.DARK;
        }
    }
}

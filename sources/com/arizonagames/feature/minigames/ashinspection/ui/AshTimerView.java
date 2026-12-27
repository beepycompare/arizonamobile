package com.arizonagames.feature.minigames.ashinspection.ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.View;
import androidx.compose.runtime.ComposerKt;
import androidx.core.content.res.ResourcesCompat;
import com.arizona.launcher.UpdateServiceContract;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import ru.mrlargha.commonui.R;
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u001a\u0002\b\b¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\nJ\u0006\u0010\u0019\u001a\u00020\u0016J\u0010\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001cH\u0014J\b\u0010\u001d\u001a\u00020\u0016H\u0014R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/arizonagames/feature/minigames/ashinspection/ui/AshTimerView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lkotlin/jvm/JvmOverloads;", "totalMs", "", "remainingMs", "joltStartMs", "joltAnimator", "Landroid/animation/ValueAnimator;", "trackPaint", "Landroid/graphics/Paint;", "progressPaint", "textPaint", "arc", "Landroid/graphics/RectF;", "setTime", "", "remaining", UpdateServiceContract.BundleKey.TOTAL, "jolt", "onDraw", "canvas", "Landroid/graphics/Canvas;", "onDetachedFromWindow", "Companion", "ash-inspection"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class AshTimerView extends View {
    @Deprecated
    public static final long DANGER_MS = 10000;
    @Deprecated
    public static final long JOLT_MS = 400;
    @Deprecated
    public static final float STROKE_RATIO = 0.0625f;
    @Deprecated
    public static final float TEXT_RATIO = 0.3125f;
    private final RectF arc;
    private ValueAnimator joltAnimator;
    private long joltStartMs;
    private final Paint progressPaint;
    private long remainingMs;
    private final Paint textPaint;
    private long totalMs;
    private final Paint trackPaint;
    private static final Companion Companion = new Companion(null);
    private static final int COLOR_NORMAL = Color.rgb(253, (int) ComposerKt.reuseKey, 40);
    private static final int COLOR_DANGER = Color.rgb(250, 128, 114);

    public AshTimerView(Context context) {
        this(context, null, 2, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public AshTimerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.totalMs = 1L;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(Color.argb(26, 255, 255, 255));
        this.trackPaint = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        this.progressPaint = paint2;
        Paint paint3 = new Paint(1);
        paint3.setTextAlign(Paint.Align.CENTER);
        paint3.setTypeface(ResourcesCompat.getFont(context, R.font.heading_now_65_medium));
        this.textPaint = paint3;
        this.arc = new RectF();
    }

    public AshTimerView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    public final void setTime(long j, long j2) {
        long coerceAtLeast = RangesKt.coerceAtLeast(j2, 1L);
        this.totalMs = coerceAtLeast;
        this.remainingMs = RangesKt.coerceIn(j, 0L, coerceAtLeast);
        invalidate();
    }

    public final void jolt() {
        this.joltStartMs = SystemClock.uptimeMillis();
        ValueAnimator valueAnimator = this.joltAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(400L);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                AshTimerView.jolt$lambda$0$0(AshTimerView.this, valueAnimator2);
            }
        });
        ofFloat.start();
        this.joltAnimator = ofFloat;
    }

    public static final void jolt$lambda$0$0(AshTimerView ashTimerView, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float floatValue = ((Float) animatedValue).floatValue();
        ashTimerView.setTranslationX((float) (Math.sin(floatValue * 3.141592653589793d * 6.0d) * (1.0f - floatValue) * ashTimerView.getWidth() * 0.05999999865889549d));
        ashTimerView.invalidate();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float min = Math.min(getWidth(), getHeight());
        float f = 0.0625f * min;
        long uptimeMillis = SystemClock.uptimeMillis();
        long j = this.remainingMs;
        boolean z = j <= 10000;
        boolean z2 = uptimeMillis - this.joltStartMs < 400;
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float sin = (((!z || j <= 0) ? 0.0f : (float) ((Math.sin(uptimeMillis / 160.0d) + 1.0d) / 2.0d)) * 0.06f) + 1.0f;
        float f2 = ((min / 2.0f) - f) * sin;
        this.arc.set(width - f2, height - f2, width + f2, height + f2);
        this.trackPaint.setStrokeWidth(f);
        canvas.drawCircle(width, height, f2, this.trackPaint);
        this.progressPaint.setColor((z || z2) ? COLOR_DANGER : COLOR_NORMAL);
        this.progressPaint.setStrokeWidth(f);
        float f3 = (((float) this.remainingMs) * 360.0f) / ((float) this.totalMs);
        if (f3 > 0.0f) {
            canvas.drawArc(this.arc, -90.0f, f3, false, this.progressPaint);
        }
        int ceil = (int) Math.ceil(this.remainingMs / 1000.0d);
        this.textPaint.setColor((z || z2) ? COLOR_DANGER : -1);
        this.textPaint.setTextSize(min * 0.3125f * sin);
        String format = String.format("%d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(ceil / 60), Integer.valueOf(ceil % 60)}, 2));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        canvas.drawText(format, width, height - ((this.textPaint.ascent() + this.textPaint.descent()) / 2.0f), this.textPaint);
        if (z && this.remainingMs > 0 && isAttachedToWindow()) {
            postInvalidateOnAnimation();
        }
    }

    @Override
    protected void onDetachedFromWindow() {
        ValueAnimator valueAnimator = this.joltAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        super.onDetachedFromWindow();
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/arizonagames/feature/minigames/ashinspection/ui/AshTimerView$Companion;", "", "<init>", "()V", "DANGER_MS", "", "JOLT_MS", "STROKE_RATIO", "", "TEXT_RATIO", "COLOR_NORMAL", "", "getCOLOR_NORMAL", "()I", "COLOR_DANGER", "getCOLOR_DANGER", "ash-inspection"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int getCOLOR_NORMAL() {
            return AshTimerView.COLOR_NORMAL;
        }

        public final int getCOLOR_DANGER() {
            return AshTimerView.COLOR_DANGER;
        }
    }
}

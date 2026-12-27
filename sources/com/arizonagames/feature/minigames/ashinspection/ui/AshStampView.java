package com.arizonagames.feature.minigames.ashinspection.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import androidx.core.content.res.ResourcesCompat;
import androidx.media3.extractor.ts.TsExtractor;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt;
import ru.mrlargha.commonui.R;
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 *2\u00020\u0001:\u0001*B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u001a\u0002\b\b¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cJ\u0018\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001fH\u0014J\u0010\u0010!\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020#H\u0014J&\u0010$\u001a\u00020%2\u000e\b\u0002\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001a0'2\u000e\b\u0002\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001a0'J\u0006\u0010)\u001a\u00020\u001aR$\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/arizonagames/feature/minigames/ashinspection/ui/AshStampView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lkotlin/jvm/JvmOverloads;", "value", "", "text", "getText", "()Ljava/lang/String;", "setText", "(Ljava/lang/String;)V", "textPaint", "Landroid/graphics/Paint;", "borderPaint", "maskPaint", "mask", "Landroid/graphics/Bitmap;", "rect", "Landroid/graphics/RectF;", "maskRect", "setTextSizePx", "", "px", "", "onMeasure", "widthMeasureSpec", "", "heightMeasureSpec", "onDraw", "canvas", "Landroid/graphics/Canvas;", "slam", "Landroid/animation/AnimatorSet;", "onImpact", "Lkotlin/Function0;", "onEnd", "reset", "Companion", "ash-inspection"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class AshStampView extends View {
    @Deprecated
    public static final float BORDER_RATIO = 0.058607597f;
    @Deprecated
    public static final float CORNER_RATIO = 0.03822785f;
    @Deprecated
    public static final float HEIGHT_RATIO = 1.7832958f;
    @Deprecated
    public static final float PAD_H = 0.45f;
    @Deprecated
    public static final long SETTLE_MS = 140;
    @Deprecated
    public static final long SLAM_MS = 260;
    @Deprecated
    public static final float STAMP_ALPHA = 0.9f;
    private final Paint borderPaint;
    private final Bitmap mask;
    private final Paint maskPaint;
    private final RectF maskRect;
    private final RectF rect;
    private String text;
    private final Paint textPaint;
    private static final Companion Companion = new Companion(null);
    private static final int STAMP_COLOR = Color.rgb((int) TsExtractor.TS_STREAM_TYPE_AC4, 61, 50);

    public AshStampView(Context context) {
        this(context, null, 2, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public AshStampView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Object m9987constructorimpl;
        Intrinsics.checkNotNullParameter(context, "context");
        this.text = "";
        Paint paint = new Paint(1);
        int i = STAMP_COLOR;
        paint.setColor(i);
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setTypeface(ResourcesCompat.getFont(context, R.font.heading_now_66_bold));
        this.textPaint = paint;
        Paint paint2 = new Paint(1);
        paint2.setColor(i);
        paint2.setStyle(Paint.Style.STROKE);
        this.borderPaint = paint2;
        Paint paint3 = new Paint(2);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        this.maskPaint = paint3;
        try {
            Result.Companion companion = Result.Companion;
            AshStampView ashStampView = this;
            m9987constructorimpl = Result.m9987constructorimpl(BitmapFactory.decodeResource(getResources(), com.arizonagames.feature.minigames.ashinspection.R.drawable.ash_inspection_stamp_mask));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            m9987constructorimpl = Result.m9987constructorimpl(ResultKt.createFailure(th));
        }
        this.mask = (Bitmap) (Result.m9993isFailureimpl(m9987constructorimpl) ? null : m9987constructorimpl);
        this.rect = new RectF();
        this.maskRect = new RectF();
        this.textPaint.setTextSize(getResources().getDimension(R.dimen._12sdp));
        setAlpha(0.0f);
    }

    public AshStampView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    public final String getText() {
        return this.text;
    }

    public final void setText(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.text = value;
        requestLayout();
        invalidate();
    }

    public final void setTextSizePx(float f) {
        this.textPaint.setTextSize(f);
        requestLayout();
    }

    @Override
    protected void onMeasure(int i, int i2) {
        float textSize = this.textPaint.getTextSize();
        setMeasuredDimension(View.resolveSize(MathKt.roundToInt(this.textPaint.measureText(this.text) + (0.45f * textSize * 2.0f)), i), View.resolveSize(MathKt.roundToInt(textSize * 1.7832958f), i2));
    }

    @Override
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float width = getWidth();
        float height = getHeight();
        if (width <= 0.0f || height <= 0.0f) {
            return;
        }
        int saveLayer = canvas.saveLayer(0.0f, 0.0f, width, height, null);
        float f = 0.058607597f * height;
        this.borderPaint.setStrokeWidth(f);
        float f2 = f / 2.0f;
        this.rect.set(f2, f2, width - f2, height - f2);
        float f3 = 0.03822785f * height;
        canvas.drawRoundRect(this.rect, f3, f3, this.borderPaint);
        canvas.drawText(this.text, width / 2.0f, (height / 2.0f) - ((this.textPaint.ascent() + this.textPaint.descent()) / 2.0f), this.textPaint);
        Bitmap bitmap = this.mask;
        if (bitmap != null) {
            int max = Math.max(1, MathKt.roundToInt((width / height) / (bitmap.getWidth() / bitmap.getHeight())));
            float f4 = width / max;
            int i = 0;
            while (i < max) {
                i++;
                this.maskRect.set(i * f4, 0.0f, i * f4, height);
                canvas.drawBitmap(bitmap, (Rect) null, this.maskRect, this.maskPaint);
            }
        }
        canvas.restoreToCount(saveLayer);
    }

    public static AnimatorSet slam$default(AshStampView ashStampView, Function0 function0, Function0 function02, int i, Object obj) {
        if ((i & 1) != 0) {
            function0 = new Function0() {
                @Override
                public final Object invoke() {
                    Unit unit;
                    unit = Unit.INSTANCE;
                    return unit;
                }
            };
        }
        if ((i & 2) != 0) {
            function02 = new Function0() {
                @Override
                public final Object invoke() {
                    Unit unit;
                    unit = Unit.INSTANCE;
                    return unit;
                }
            };
        }
        return ashStampView.slam(function0, function02);
    }

    public final AnimatorSet slam(final Function0<Unit> onImpact, final Function0<Unit> onEnd) {
        Intrinsics.checkNotNullParameter(onImpact, "onImpact");
        Intrinsics.checkNotNullParameter(onEnd, "onEnd");
        setVisibility(0);
        setScaleX(1.8f);
        setScaleY(1.8f);
        setAlpha(0.0f);
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this, View.SCALE_X, 1.8f, 1.0f), ObjectAnimator.ofFloat(this, View.SCALE_Y, 1.8f, 1.0f), ObjectAnimator.ofFloat(this, View.ALPHA, 0.0f, 0.9f));
        animatorSet.setDuration(260L);
        animatorSet.setInterpolator(new AccelerateInterpolator(1.6f));
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this, View.SCALE_X, 0.94f, 1.0f), ObjectAnimator.ofFloat(this, View.SCALE_Y, 0.94f, 1.0f));
        animatorSet2.setDuration(140L);
        animatorSet2.setInterpolator(new OvershootInterpolator(3.0f));
        animatorSet.addListener(new AnimatorListenerAdapter() {
            @Override
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (Ref.BooleanRef.this.element) {
                    return;
                }
                onImpact.invoke();
            }
        });
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.playSequentially(animatorSet, animatorSet2);
        animatorSet3.addListener(new AnimatorListenerAdapter() {
            @Override
            public void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                Ref.BooleanRef.this.element = true;
            }

            @Override
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (Ref.BooleanRef.this.element) {
                    return;
                }
                onEnd.invoke();
            }
        });
        animatorSet3.start();
        return animatorSet3;
    }

    public final void reset() {
        animate().cancel();
        setVisibility(8);
        setAlpha(0.0f);
        setScaleX(1.0f);
        setScaleY(1.0f);
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/arizonagames/feature/minigames/ashinspection/ui/AshStampView$Companion;", "", "<init>", "()V", "STAMP_COLOR", "", "getSTAMP_COLOR", "()I", "STAMP_ALPHA", "", "HEIGHT_RATIO", "PAD_H", "BORDER_RATIO", "CORNER_RATIO", "SLAM_MS", "", "SETTLE_MS", "ash-inspection"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int getSTAMP_COLOR() {
            return AshStampView.STAMP_COLOR;
        }
    }
}

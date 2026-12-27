package com.arizonagames.feature.arizona.moonbonuses;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.content.res.ResourcesCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u001a\u0002\b\b¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\nH\u0014J\b\u0010\u0019\u001a\u00020\nH\u0016J\u0010\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001cH\u0014J\b\u0010\u001d\u001a\u00020\u0011H\u0002R$\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/arizonagames/feature/arizona/moonbonuses/MoonBonusBadgeView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lkotlin/jvm/JvmOverloads;", "value", "", "count", "getCount", "()I", "setCount", "(I)V", "unit", "", "backgroundPaint", "Landroid/graphics/Paint;", "textPaint", "onMeasure", "", "widthMeasureSpec", "heightMeasureSpec", "getBaseline", "onDraw", "canvas", "Landroid/graphics/Canvas;", "textBaseline", "Companion", "moon-bonuses"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class MoonBonusBadgeView extends View {
    @Deprecated
    public static final float HEIGHT_PX = 14.0f;
    @Deprecated
    public static final float MIN_WIDTH_PX = 17.0f;
    @Deprecated
    public static final float PADDING_PX = 4.0f;
    @Deprecated
    public static final float RADIUS_PX = 4.42f;
    @Deprecated
    public static final float TEXT_PX = 13.0f;
    private final Paint backgroundPaint;
    private int count;
    private final Paint textPaint;
    private final float unit;
    private static final Companion Companion = new Companion(null);
    private static final int BACKGROUND_COLOR = Color.rgb(255, 199, 0);
    private static final int TEXT_COLOR = Color.rgb(17, 17, 17);

    public MoonBonusBadgeView(Context context) {
        this(context, null, 2, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public MoonBonusBadgeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        float dimension = getResources().getDimension(ru.mrlargha.commonui.R.dimen._1sdp) * 0.4166667f;
        this.unit = dimension;
        Paint paint = new Paint(1);
        paint.setColor(BACKGROUND_COLOR);
        this.backgroundPaint = paint;
        Paint paint2 = new Paint(193);
        paint2.setColor(TEXT_COLOR);
        paint2.setTextSize(dimension * 13.0f);
        paint2.setTextAlign(Paint.Align.CENTER);
        paint2.setTypeface(ResourcesCompat.getFont(context, ru.mrlargha.commonui.R.font.heading_now_66_bold));
        this.textPaint = paint2;
    }

    public MoonBonusBadgeView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    public final int getCount() {
        return this.count;
    }

    public final void setCount(int i) {
        if (this.count != i) {
            this.count = i;
            requestLayout();
            invalidate();
        }
    }

    @Override
    protected void onMeasure(int i, int i2) {
        float measureText = this.textPaint.measureText(String.valueOf(this.count));
        float f = this.unit;
        setMeasuredDimension(View.resolveSize((int) Math.ceil(Math.max(17.0f * f, measureText + (f * 8.0f))), i), View.resolveSize((int) Math.ceil(this.unit * 14.0f), i2));
    }

    @Override
    public int getBaseline() {
        return MathKt.roundToInt(textBaseline());
    }

    @Override
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float f = this.unit * 4.42f;
        canvas.drawRoundRect(0.0f, 0.0f, getWidth(), getHeight(), f, f, this.backgroundPaint);
        canvas.drawText(String.valueOf(this.count), getWidth() / 2.0f, textBaseline(), this.textPaint);
    }

    private final float textBaseline() {
        return (getMeasuredHeight() + (this.textPaint.getTextSize() * 0.744f)) / 2.0f;
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/arizonagames/feature/arizona/moonbonuses/MoonBonusBadgeView$Companion;", "", "<init>", "()V", "MIN_WIDTH_PX", "", "HEIGHT_PX", "PADDING_PX", "RADIUS_PX", "TEXT_PX", "BACKGROUND_COLOR", "", "getBACKGROUND_COLOR", "()I", "TEXT_COLOR", "getTEXT_COLOR", "moon-bonuses"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int getBACKGROUND_COLOR() {
            return MoonBonusBadgeView.BACKGROUND_COLOR;
        }

        public final int getTEXT_COLOR() {
            return MoonBonusBadgeView.TEXT_COLOR;
        }
    }
}

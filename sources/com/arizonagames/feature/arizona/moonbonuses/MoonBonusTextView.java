package com.arizonagames.feature.arizona.moonbonuses;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u001a\u0002\b\b¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\f2\b\b\u0002\u0010$\u001a\u00020\fJ\u0018\u0010%\u001a\u00020\"2\u0006\u0010&\u001a\u00020\u00152\u0006\u0010'\u001a\u00020\u0015H\u0014J\b\u0010(\u001a\u00020\u0015H\u0016J\u0010\u0010)\u001a\u00020\"2\u0006\u0010*\u001a\u00020+H\u0014R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000f@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R$\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u00158F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR(\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u001b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006,"}, d2 = {"Lcom/arizonagames/feature/arizona/moonbonuses/MoonBonusTextView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lkotlin/jvm/JvmOverloads;", "paint", "Landroid/graphics/Paint;", "maxTextSize", "", "minTextSize", "value", "", "text", "getText", "()Ljava/lang/String;", "setText", "(Ljava/lang/String;)V", "", "textColor", "getTextColor", "()I", "setTextColor", "(I)V", "Landroid/graphics/Typeface;", "typeface", "getTypeface", "()Landroid/graphics/Typeface;", "setTypeface", "(Landroid/graphics/Typeface;)V", "setTextSize", "", "size", "min", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "getBaseline", "onDraw", "canvas", "Landroid/graphics/Canvas;", "moon-bonuses"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class MoonBonusTextView extends View {
    private float maxTextSize;
    private float minTextSize;
    private final Paint paint;
    private String text;

    public MoonBonusTextView(Context context) {
        this(context, null, 2, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public MoonBonusTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.paint = new Paint(193);
        this.text = "";
    }

    public MoonBonusTextView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    public final String getText() {
        return this.text;
    }

    public final void setText(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.text, value)) {
            return;
        }
        this.text = value;
        setContentDescription(value);
        requestLayout();
        invalidate();
    }

    public final int getTextColor() {
        return this.paint.getColor();
    }

    public final void setTextColor(int i) {
        if (this.paint.getColor() == i) {
            return;
        }
        this.paint.setColor(i);
        invalidate();
    }

    public final Typeface getTypeface() {
        return this.paint.getTypeface();
    }

    public final void setTypeface(Typeface typeface) {
        if (Intrinsics.areEqual(this.paint.getTypeface(), typeface)) {
            return;
        }
        this.paint.setTypeface(typeface);
        requestLayout();
        invalidate();
    }

    public static void setTextSize$default(MoonBonusTextView moonBonusTextView, float f, float f2, int i, Object obj) {
        if ((i & 2) != 0) {
            f2 = f;
        }
        moonBonusTextView.setTextSize(f, f2);
    }

    public final void setTextSize(float f, float f2) {
        this.maxTextSize = f;
        this.minTextSize = f2;
        requestLayout();
    }

    @Override
    protected void onMeasure(int i, int i2) {
        this.paint.setTextSize(this.maxTextSize);
        float measureText = this.paint.measureText(this.text);
        int size = View.MeasureSpec.getSize(i);
        if (View.MeasureSpec.getMode(i) != 0) {
            float f = size;
            if (measureText > f) {
                this.paint.setTextSize(RangesKt.coerceAtLeast((this.maxTextSize * f) / measureText, this.minTextSize));
            }
        }
        setMeasuredDimension(View.resolveSize((int) Math.ceil(this.paint.measureText(this.text)), i), View.resolveSize(MathKt.roundToInt(this.maxTextSize * 0.744f), i2));
    }

    @Override
    public int getBaseline() {
        return getMeasuredHeight();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        canvas.drawText(this.text, 0.0f, getHeight(), this.paint);
    }
}

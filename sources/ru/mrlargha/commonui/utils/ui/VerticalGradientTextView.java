package ru.mrlargha.commonui.utils.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.text.Layout;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.Log;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.media3.extractor.text.ttml.TtmlNode;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import ru.mrlargha.commonui.R;
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B+\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u001a\u0002\b\n¢\u0006\u0004\b\b\u0010\tJ*\u0010#\u001a\u00020\u001e2\b\u0010$\u001a\u0004\u0018\u00010\u001d2\u0006\u0010%\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\u0007H\u0014J\u0018\u0010(\u001a\u00020\u001e2\u0010\b\u0001\u0010)\u001a\u00020\f\"\u00020\u0007:\u0002\b\u0013J\b\u0010*\u001a\u00020\u001eH\u0002J\u0010\u0010+\u001a\u00020\u001e2\u0006\u0010,\u001a\u00020-H\u0014J\u0018\u0010.\u001a\u00020\u001e2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u000202H\u0002J\b\u00103\u001a\u00020\u0019H\u0002J\b\u00104\u001a\u00020\u000eH\u0002J\n\u00105\u001a\u0004\u0018\u00010\u000eH\u0002J\u0014\u00106\u001a\u0004\u0018\u00010\f2\b\u00107\u001a\u0004\u0018\u000108H\u0002R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u0012\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e\u0092\u0002\u0002\b\u0013¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\u001b\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u001d\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u00069"}, d2 = {"Lru/mrlargha/commonui/utils/ui/VerticalGradientTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lkotlin/jvm/JvmOverloads;", "gradientColors", "", "gradientShader", "Landroid/graphics/Shader;", "gradientTop", "", "gradientBottom", "strokeColor", "Landroidx/annotation/ColorInt;", "strokeWidthPx", "strokeShader", "shadowShader", "shadowShaderColor", "shadowBlur", "Landroid/graphics/BlurMaskFilter;", "shadowBlurRadius", "onTextUpdated", "Lkotlin/Function1;", "", "", "getOnTextUpdated", "()Lkotlin/jvm/functions/Function1;", "setOnTextUpdated", "(Lkotlin/jvm/functions/Function1;)V", "onTextChanged", "text", TtmlNode.START, "lengthBefore", "lengthAfter", "setGradientColors", "colors", "applyOpaqueTextColor", "onDraw", "canvas", "Landroid/graphics/Canvas;", "applyOutlineStyle", "textPaint", "Landroid/graphics/Paint;", "withStroke", "", "obtainShadowBlur", "obtainShadowShader", "obtainGradientShader", "parseColors", "raw", "", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class VerticalGradientTextView extends AppCompatTextView {
    private float gradientBottom;
    private int[] gradientColors;
    private Shader gradientShader;
    private float gradientTop;
    private Function1<? super CharSequence, Unit> onTextUpdated;
    private BlurMaskFilter shadowBlur;
    private float shadowBlurRadius;
    private Shader shadowShader;
    private int shadowShaderColor;
    private int strokeColor;
    private Shader strokeShader;
    private float strokeWidthPx;

    public VerticalGradientTextView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public VerticalGradientTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public VerticalGradientTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.VerticalGradientTextView);
        Intrinsics.checkNotNullExpressionValue(obtainStyledAttributes, "obtainStyledAttributes(...)");
        this.gradientColors = parseColors(obtainStyledAttributes.getString(R.styleable.VerticalGradientTextView_vgtColors));
        this.strokeColor = obtainStyledAttributes.getColor(R.styleable.VerticalGradientTextView_vgtStrokeColor, 0);
        this.strokeWidthPx = obtainStyledAttributes.getDimension(R.styleable.VerticalGradientTextView_vgtStrokeWidth, 0.0f) * 2.0f;
        obtainStyledAttributes.recycle();
        int i2 = this.strokeColor;
        this.strokeShader = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, i2, i2, Shader.TileMode.CLAMP);
        if (this.gradientColors != null) {
            applyOpaqueTextColor();
        }
    }

    public VerticalGradientTextView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 16842884 : i);
    }

    public final Function1<CharSequence, Unit> getOnTextUpdated() {
        return this.onTextUpdated;
    }

    public final void setOnTextUpdated(Function1<? super CharSequence, Unit> function1) {
        this.onTextUpdated = function1;
    }

    @Override
    protected void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        Function1<? super CharSequence, Unit> function1 = this.onTextUpdated;
        if (function1 != null) {
            function1.invoke(charSequence);
        }
    }

    public final void setGradientColors(int... colors) {
        Intrinsics.checkNotNullParameter(colors, "colors");
        this.gradientColors = colors.length > 1 ? colors : null;
        if (colors.length == 1) {
            setTextColor(colors[0]);
        } else {
            applyOpaqueTextColor();
        }
        this.gradientShader = null;
        invalidate();
    }

    private final void applyOpaqueTextColor() {
        if (getCurrentTextColor() != -1) {
            setTextColor(-1);
        }
    }

    @Override
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        TextPaint paint = getPaint();
        boolean z = false;
        boolean z2 = this.strokeWidthPx > 0.0f && Color.alpha(this.strokeColor) > 0;
        if (getShadowRadius() > 0.0f && Color.alpha(getShadowColor()) > 0) {
            z = true;
        }
        paint.clearShadowLayer();
        if (z) {
            Intrinsics.checkNotNull(paint);
            applyOutlineStyle(paint, z2);
            paint.setShader(obtainShadowShader());
            paint.setMaskFilter(obtainShadowBlur());
            int save = canvas.save();
            canvas.translate(getShadowDx(), getShadowDy());
            super.onDraw(canvas);
            canvas.restoreToCount(save);
            paint.setMaskFilter(null);
        }
        if (z2) {
            Intrinsics.checkNotNull(paint);
            applyOutlineStyle(paint, true);
            paint.setShader(this.strokeShader);
            super.onDraw(canvas);
        }
        paint.setStyle(Paint.Style.FILL);
        paint.setStrokeWidth(0.0f);
        paint.setShader(obtainGradientShader());
        super.onDraw(canvas);
    }

    private final void applyOutlineStyle(Paint paint, boolean z) {
        if (z) {
            paint.setStyle(Paint.Style.FILL_AND_STROKE);
            paint.setStrokeWidth(this.strokeWidthPx);
            paint.setStrokeJoin(Paint.Join.ROUND);
            return;
        }
        paint.setStyle(Paint.Style.FILL);
        paint.setStrokeWidth(0.0f);
    }

    private final BlurMaskFilter obtainShadowBlur() {
        float shadowRadius = getShadowRadius();
        BlurMaskFilter blurMaskFilter = this.shadowBlur;
        if (blurMaskFilter == null || shadowRadius != this.shadowBlurRadius) {
            this.shadowBlurRadius = shadowRadius;
            BlurMaskFilter blurMaskFilter2 = new BlurMaskFilter(shadowRadius, BlurMaskFilter.Blur.NORMAL);
            this.shadowBlur = blurMaskFilter2;
            return blurMaskFilter2;
        }
        return blurMaskFilter;
    }

    private final Shader obtainShadowShader() {
        int shadowColor = getShadowColor();
        if (this.shadowShader == null || shadowColor != this.shadowShaderColor) {
            this.shadowShaderColor = shadowColor;
            this.shadowShader = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, shadowColor, shadowColor, Shader.TileMode.CLAMP);
        }
        Shader shader = this.shadowShader;
        Intrinsics.checkNotNull(shader);
        return shader;
    }

    private final Shader obtainGradientShader() {
        Layout layout;
        int[] iArr = this.gradientColors;
        if (iArr == null || (layout = getLayout()) == null) {
            return null;
        }
        float totalPaddingTop = getTotalPaddingTop() + layout.getLineTop(0);
        float totalPaddingTop2 = getTotalPaddingTop() + layout.getLineBottom(layout.getLineCount() - 1);
        if (this.gradientShader == null || totalPaddingTop != this.gradientTop || totalPaddingTop2 != this.gradientBottom) {
            this.gradientTop = totalPaddingTop;
            this.gradientBottom = totalPaddingTop2;
            this.gradientShader = new LinearGradient(0.0f, totalPaddingTop, 0.0f, totalPaddingTop2, iArr, (float[]) null, Shader.TileMode.CLAMP);
        }
        return this.gradientShader;
    }

    private final int[] parseColors(String str) {
        String str2 = str;
        if (str2 != null && !StringsKt.isBlank(str2)) {
            try {
                List<String> split$default = StringsKt.split$default((CharSequence) str, new String[]{StringUtils.COMMA}, false, 0, 6, (Object) null);
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(split$default, 10));
                for (String str3 : split$default) {
                    arrayList.add(Integer.valueOf(Color.parseColor(StringsKt.trim((CharSequence) str3).toString())));
                }
                int[] intArray = CollectionsKt.toIntArray(arrayList);
                if (intArray.length > 1) {
                    return intArray;
                }
                return null;
            } catch (IllegalArgumentException e) {
                Log.e(this.getClass().getSimpleName(), "Invalid vgtColors: " + str, e);
            }
        }
        return null;
    }
}

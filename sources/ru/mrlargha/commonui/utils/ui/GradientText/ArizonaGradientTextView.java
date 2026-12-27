package ru.mrlargha.commonui.utils.ui.GradientText;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import ru.mrlargha.commonui.R;
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u001a\u0002\b\b¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0014J\u0012\u0010\u0011\u001a\u00020\u00122\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0002J\u0014\u0010\u0013\u001a\u00020\u000e2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lru/mrlargha/commonui/utils/ui/GradientText/ArizonaGradientTextView;", "Landroid/widget/TextView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lkotlin/jvm/JvmOverloads;", "colorArrayList", "", "textGradientDirection", "", "onDraw", "", "canvas", "Landroid/graphics/Canvas;", "rawAttributeIsVertical", "", "setColorList", "colorList", "", "", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ArizonaGradientTextView extends TextView {
    private int[] colorArrayList;
    private int textGradientDirection;

    public ArizonaGradientTextView(Context context) {
        this(context, null, 2, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public ArizonaGradientTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.colorArrayList = new int[]{Color.parseColor("#FCD80F"), Color.parseColor("#FF9112")};
        int i = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ArizonaGradientTextView, 0, 0);
        Intrinsics.checkNotNullExpressionValue(obtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            this.colorArrayList = new int[]{obtainStyledAttributes.getColor(R.styleable.ArizonaGradientTextView_startColor, this.colorArrayList[0]), obtainStyledAttributes.getColor(R.styleable.ArizonaGradientTextView_endColor, this.colorArrayList[1])};
            this.textGradientDirection = (obtainStyledAttributes.getInt(R.styleable.ArizonaGradientTextView_textGradientDirection, 0) == 1 || rawAttributeIsVertical(attributeSet)) ? 1 : i;
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public ArizonaGradientTextView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        LinearGradient linearGradient;
        CharSequence text;
        float f;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        TextPaint paint = getPaint();
        if (this.textGradientDirection == 1) {
            TransformationMethod transformationMethod = getTransformationMethod();
            if (transformationMethod == null || (text = transformationMethod.getTransformation(getText(), this)) == null) {
                text = getText();
            }
            String obj = text.toString();
            Rect rect = new Rect();
            if (obj.length() > 0) {
                paint.getTextBounds(obj, 0, obj.length(), rect);
            }
            if (getLayout() != null && getLayout().getLineCount() > 0) {
                f = getLayout().getLineBaseline(0);
            } else {
                f = -paint.getFontMetrics().ascent;
            }
            float f2 = rect.top + f;
            float f3 = rect.bottom + f;
            if (f3 <= f2) {
                Paint.FontMetrics fontMetrics = paint.getFontMetrics();
                f2 = fontMetrics.ascent + f;
                f3 = fontMetrics.descent + f;
            }
            float f4 = f2;
            if (f3 <= f4) {
                f3 = f4 + 1.0f;
            }
            linearGradient = new LinearGradient(0.0f, f4, 0.0f, f3, this.colorArrayList, (float[]) null, Shader.TileMode.CLAMP);
        } else {
            linearGradient = new LinearGradient(0.0f, 0.0f, paint.measureText(getText().toString()), getTextSize(), this.colorArrayList, (float[]) null, Shader.TileMode.CLAMP);
        }
        paint.setShader(linearGradient);
        super.onDraw(canvas);
    }

    private final boolean rawAttributeIsVertical(AttributeSet attributeSet) {
        int attributeCount;
        String attributeValue;
        if (attributeSet != null && (attributeCount = attributeSet.getAttributeCount()) > 0) {
            for (int i = 0; i < attributeCount; i++) {
                String attributeName = attributeSet.getAttributeName(i);
                if (attributeName != null && Intrinsics.areEqual(StringsKt.substringAfter$default(attributeName, (char) AbstractJsonLexerKt.COLON, (String) null, 2, (Object) null), "textGradientDirection") && (attributeValue = attributeSet.getAttributeValue(i)) != null && (Intrinsics.areEqual(attributeValue, "vertical") || Intrinsics.areEqual(attributeValue, "1"))) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public final void setColorList(List<String> colorList) {
        Intrinsics.checkNotNullParameter(colorList, "colorList");
        ArrayList arrayList = new ArrayList();
        for (String str : colorList) {
            arrayList.add(Integer.valueOf(Color.parseColor(str)));
        }
        this.colorArrayList = CollectionsKt.toIntArray(arrayList);
        invalidate();
    }
}

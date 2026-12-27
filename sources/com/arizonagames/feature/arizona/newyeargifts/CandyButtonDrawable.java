package com.arizonagames.feature.arizona.newyeargifts;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u0000 +2\u00020\u0001:\u0001+B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0014J\b\u0010\u0019\u001a\u00020\u0016H\u0002J\u0018\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u0014H\u0002J\u0010\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\u0010\u0010 \u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0010\u0010!\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020#H\u0016J\u0012\u0010$\u001a\u00020\u00162\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J\u0016\u0010'\u001a\u00020#H\u0017b\f\b(\u0012\b\b)\u0012\u0004\b\b(*R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/arizonagames/feature/arizona/newyeargifts/CandyButtonDrawable;", "Landroid/graphics/drawable/Drawable;", "<init>", "()V", "shadowPaint", "Landroid/graphics/Paint;", "stripeRedPaint", "stripeWhitePaint", "facePaint", "highlightPaint", "lowlightPaint", "outer", "Landroid/graphics/RectF;", "face", "shadow", "stripes", "Landroid/graphics/Path;", "highlight", "lowlight", "unit", "", "onBoundsChange", "", "bounds", "Landroid/graphics/Rect;", "setStripes", "setFaceEdge", "path", "dy", "draw", "canvas", "Landroid/graphics/Canvas;", "drawShadow", "setAlpha", "alpha", "", "setColorFilter", "colorFilter", "Landroid/graphics/ColorFilter;", "getOpacity", "Lkotlin/Deprecated;", "message", "Deprecated in Java", "Companion", "new-year-gifts"}, k = 1, mv = {2, 4, 0}, xi = 48)
final class CandyButtonDrawable extends Drawable {
    @Deprecated
    public static final float BORDER = 3.1f;
    private static final Companion Companion = new Companion(null);
    private static final int FACE_BOTTOM;
    @Deprecated
    public static final float FACE_RADIUS = 8.06f;
    private static final int FACE_TOP;
    @Deprecated
    public static final float HIGHLIGHT = 1.24f;
    @Deprecated
    public static final float LOWLIGHT = 1.86f;
    @Deprecated
    public static final float RADIUS = 11.0f;
    private static final int SHADOW_COLOR;
    @Deprecated
    public static final float SHADOW_DY = 3.72f;
    private static final List<Float> SHADOW_SPREADS;
    @Deprecated
    public static final float STRIPE_PERIOD_X = 13.75f;
    private final RectF face;
    private final Paint facePaint;
    private final Path highlight;
    private final Paint highlightPaint;
    private final Path lowlight;
    private final Paint lowlightPaint;
    private final RectF outer;
    private final RectF shadow;
    private final Paint shadowPaint = new Paint(1);
    private final Paint stripeRedPaint;
    private final Paint stripeWhitePaint;
    private final Path stripes;
    private float unit;

    @Override
    @Deprecated(message = "Deprecated in Java")
    public int getOpacity() {
        return -3;
    }

    @Override
    public void setAlpha(int i) {
    }

    @Override
    public void setColorFilter(ColorFilter colorFilter) {
    }

    public CandyButtonDrawable() {
        Paint paint = new Paint(1);
        paint.setColor(Color.rgb(232, 32, 42));
        this.stripeRedPaint = paint;
        Paint paint2 = new Paint(1);
        paint2.setColor(-1);
        this.stripeWhitePaint = paint2;
        this.facePaint = new Paint(1);
        Paint paint3 = new Paint(1);
        paint3.setColor(Color.argb(89, 255, 255, 255));
        this.highlightPaint = paint3;
        Paint paint4 = new Paint(1);
        paint4.setColor(Color.argb(89, 77, 0, 0));
        this.lowlightPaint = paint4;
        this.outer = new RectF();
        this.face = new RectF();
        this.shadow = new RectF();
        this.stripes = new Path();
        this.highlight = new Path();
        this.lowlight = new Path();
    }

    @Override
    protected void onBoundsChange(Rect bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        float height = bounds.height() / 42.16f;
        this.unit = height;
        if (height <= 0.0f) {
            return;
        }
        this.outer.set(bounds);
        this.face.set(this.outer);
        RectF rectF = this.face;
        float f = this.unit;
        rectF.inset(f * 3.1f, f * 3.1f);
        setStripes();
        this.facePaint.setShader(new LinearGradient(0.0f, this.face.top, 0.0f, this.face.bottom, FACE_TOP, FACE_BOTTOM, Shader.TileMode.CLAMP));
        setFaceEdge(this.highlight, this.unit * 1.24f);
        setFaceEdge(this.lowlight, this.unit * (-1.86f));
    }

    private final void setStripes() {
        this.stripes.reset();
        float f = this.unit * 13.75f;
        float height = this.outer.height();
        float f2 = f / 2.0f;
        for (float f3 = this.outer.left + f2; f3 < this.outer.right + height; f3 += f) {
            this.stripes.moveTo(f3, this.outer.top);
            float f4 = f3 + f2;
            this.stripes.lineTo(f4, this.outer.top);
            this.stripes.lineTo(f4 - height, this.outer.bottom);
            this.stripes.lineTo(f3 - height, this.outer.bottom);
            this.stripes.close();
        }
        Path path = new Path();
        RectF rectF = this.outer;
        float f5 = this.unit;
        path.addRoundRect(rectF, f5 * 11.0f, f5 * 11.0f, Path.Direction.CW);
        this.stripes.op(path, Path.Op.INTERSECT);
    }

    private final void setFaceEdge(Path path, float f) {
        float f2 = this.unit * 8.06f;
        Path path2 = new Path();
        path2.addRoundRect(this.face.left, this.face.top + f, this.face.right, this.face.bottom + f, f2, f2, Path.Direction.CW);
        path.reset();
        path.addRoundRect(this.face, f2, f2, Path.Direction.CW);
        path.op(path2, Path.Op.DIFFERENCE);
    }

    @Override
    public void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.unit <= 0.0f) {
            return;
        }
        drawShadow(canvas);
        float f = this.unit * 11.0f;
        canvas.drawRoundRect(this.outer, f, f, this.stripeRedPaint);
        canvas.drawPath(this.stripes, this.stripeWhitePaint);
        float f2 = this.unit * 8.06f;
        canvas.drawRoundRect(this.face, f2, f2, this.facePaint);
        canvas.drawPath(this.highlight, this.highlightPaint);
        canvas.drawPath(this.lowlight, this.lowlightPaint);
    }

    private final void drawShadow(Canvas canvas) {
        this.shadowPaint.setColor(SHADOW_COLOR);
        for (Float f : SHADOW_SPREADS) {
            float floatValue = f.floatValue() * this.unit;
            this.shadow.set(this.outer);
            float f2 = -floatValue;
            this.shadow.inset(f2, f2);
            this.shadow.offset(0.0f, this.unit * 3.72f);
            float coerceAtLeast = RangesKt.coerceAtLeast((this.unit * 11.0f) + floatValue, 0.0f);
            canvas.drawRoundRect(this.shadow, coerceAtLeast, coerceAtLeast, this.shadowPaint);
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0016\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013¨\u0006\u0018"}, d2 = {"Lcom/arizonagames/feature/arizona/newyeargifts/CandyButtonDrawable$Companion;", "", "<init>", "()V", "RADIUS", "", "BORDER", "FACE_RADIUS", "STRIPE_PERIOD_X", "HIGHLIGHT", "LOWLIGHT", "SHADOW_DY", "SHADOW_SPREADS", "", "getSHADOW_SPREADS", "()Ljava/util/List;", "FACE_TOP", "", "getFACE_TOP", "()I", "FACE_BOTTOM", "getFACE_BOTTOM", "SHADOW_COLOR", "getSHADOW_COLOR", "new-year-gifts"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<Float> getSHADOW_SPREADS() {
            return CandyButtonDrawable.SHADOW_SPREADS;
        }

        public final int getFACE_TOP() {
            return CandyButtonDrawable.FACE_TOP;
        }

        public final int getFACE_BOTTOM() {
            return CandyButtonDrawable.FACE_BOTTOM;
        }

        public final int getSHADOW_COLOR() {
            return CandyButtonDrawable.SHADOW_COLOR;
        }
    }

    static {
        float[] fArr = {1.86f, 1.32f, 1.01f, 0.78f, 0.58f, 0.4f, 0.24f, 0.08f};
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 8; i++) {
            float f = fArr[i];
            CollectionsKt.addAll(arrayList, CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(f * 4.34f), Float.valueOf((-f) * 4.34f)}));
        }
        SHADOW_SPREADS = CollectionsKt.sortedDescending(arrayList);
        FACE_TOP = Color.rgb(255, 74, 61);
        FACE_BOTTOM = Color.rgb(200, 16, 26);
        SHADOW_COLOR = Color.argb(6, 24, 29, 48);
    }
}

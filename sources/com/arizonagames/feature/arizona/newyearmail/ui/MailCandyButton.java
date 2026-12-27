package com.arizonagames.feature.arizona.newyearmail.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.mrlargha.commonui.R;
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 '2\u00020\u0001:\u0002&'B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u001a\u0002\b\b¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0018J(\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\u001eH\u0014J\b\u0010\"\u001a\u00020\u001aH\u0002J\u0010\u0010#\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020%H\u0014R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/arizonagames/feature/arizona/newyearmail/ui/MailCandyButton;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lkotlin/jvm/JvmOverloads;", "outerRadius", "", "innerRadius", "inset", "stripeWidth", "stripePaint", "Landroid/graphics/Paint;", "facePaint", "highlightPaint", "outerRect", "Landroid/graphics/RectF;", "innerRect", "highlightPath", "Landroid/graphics/Path;", "palette", "Lcom/arizonagames/feature/arizona/newyearmail/ui/MailCandyButton$Palette;", "applyPalette", "", "value", "onSizeChanged", "w", "", CmcdData.STREAMING_FORMAT_HLS, "oldw", "oldh", "rebuildShaders", "onDraw", "canvas", "Landroid/graphics/Canvas;", "Palette", "Companion", "new-year-mail"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class MailCandyButton extends FrameLayout {
    private final Paint facePaint;
    private final Paint highlightPaint;
    private final Path highlightPath;
    private final float innerRadius;
    private final RectF innerRect;
    private final float inset;
    private final float outerRadius;
    private final RectF outerRect;
    private Palette palette;
    private final Paint stripePaint;
    private final float stripeWidth;
    public static final Companion Companion = new Companion(null);
    private static final Palette NORMAL = new Palette(Color.parseColor("#E8202A"), Color.parseColor("#FF5448"), Color.parseColor("#CE121E"), Color.parseColor("#E8202A"));
    private static final Palette MIDNIGHT = new Palette(Color.parseColor("#B05CE8"), Color.parseColor("#C478FA"), Color.parseColor("#8030C4"), Color.parseColor("#B05CE8"));

    public MailCandyButton(Context context) {
        this(context, null, 2, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public MailCandyButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.outerRadius = getResources().getDimension(R.dimen._8sdp);
        this.innerRadius = getResources().getDimension(R.dimen._6sdp);
        this.inset = getResources().getDimension(R.dimen._1sdp) * 1.3f;
        this.stripeWidth = getResources().getDimension(R.dimen._3sdp);
        this.stripePaint = new Paint(1);
        this.facePaint = new Paint(1);
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(getResources().getDimension(R.dimen._1sdp) * 0.5f);
        paint.setColor(Color.argb(90, 255, 255, 255));
        this.highlightPaint = paint;
        this.outerRect = new RectF();
        this.innerRect = new RectF();
        this.highlightPath = new Path();
        Palette palette = NORMAL;
        this.palette = palette;
        setWillNotDraw(false);
        setOutlineProvider(new ViewOutlineProvider() {
            @Override
            public void getOutline(View view, Outline outline) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(outline, "outline");
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), MailCandyButton.this.outerRadius);
            }
        });
        setElevation(getResources().getDimension(R.dimen._5sdp));
        applyPalette(palette);
    }

    public MailCandyButton(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/arizonagames/feature/arizona/newyearmail/ui/MailCandyButton$Palette;", "", "stripe", "", "faceTop", "faceBottom", "glow", "<init>", "(IIII)V", "getStripe", "()I", "getFaceTop", "getFaceBottom", "getGlow", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "new-year-mail"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Palette {
        private final int faceBottom;
        private final int faceTop;
        private final int glow;
        private final int stripe;

        public static Palette copy$default(Palette palette, int i, int i2, int i3, int i4, int i5, Object obj) {
            if ((i5 & 1) != 0) {
                i = palette.stripe;
            }
            if ((i5 & 2) != 0) {
                i2 = palette.faceTop;
            }
            if ((i5 & 4) != 0) {
                i3 = palette.faceBottom;
            }
            if ((i5 & 8) != 0) {
                i4 = palette.glow;
            }
            return palette.copy(i, i2, i3, i4);
        }

        public final int component1() {
            return this.stripe;
        }

        public final int component2() {
            return this.faceTop;
        }

        public final int component3() {
            return this.faceBottom;
        }

        public final int component4() {
            return this.glow;
        }

        public final Palette copy(int i, int i2, int i3, int i4) {
            return new Palette(i, i2, i3, i4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Palette) {
                Palette palette = (Palette) obj;
                return this.stripe == palette.stripe && this.faceTop == palette.faceTop && this.faceBottom == palette.faceBottom && this.glow == palette.glow;
            }
            return false;
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.stripe) * 31) + Integer.hashCode(this.faceTop)) * 31) + Integer.hashCode(this.faceBottom)) * 31) + Integer.hashCode(this.glow);
        }

        public String toString() {
            int i = this.stripe;
            int i2 = this.faceTop;
            int i3 = this.faceBottom;
            return "Palette(stripe=" + i + ", faceTop=" + i2 + ", faceBottom=" + i3 + ", glow=" + this.glow + ")";
        }

        public Palette(int i, int i2, int i3, int i4) {
            this.stripe = i;
            this.faceTop = i2;
            this.faceBottom = i3;
            this.glow = i4;
        }

        public final int getFaceBottom() {
            return this.faceBottom;
        }

        public final int getFaceTop() {
            return this.faceTop;
        }

        public final int getGlow() {
            return this.glow;
        }

        public final int getStripe() {
            return this.stripe;
        }
    }

    public final void applyPalette(Palette value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.palette = value;
        if (Build.VERSION.SDK_INT >= 28) {
            setOutlineSpotShadowColor(value.getGlow());
            setOutlineAmbientShadowColor(value.getGlow());
        }
        rebuildShaders();
        invalidate();
    }

    @Override
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        rebuildShaders();
    }

    private final void rebuildShaders() {
        this.outerRect.set(0.0f, 0.0f, getWidth(), getHeight());
        RectF rectF = this.innerRect;
        float f = this.inset;
        rectF.set(f, f, getWidth() - this.inset, getHeight() - this.inset);
        float f2 = this.stripeWidth * 2.0f * 0.7071f;
        this.stripePaint.setShader(new LinearGradient(0.0f, 0.0f, f2, f2, new int[]{this.palette.getStripe(), this.palette.getStripe(), -1, -1}, new float[]{0.0f, 0.5f, 0.5f, 1.0f}, Shader.TileMode.REPEAT));
        this.facePaint.setShader(new LinearGradient(0.0f, this.innerRect.top, 0.0f, this.innerRect.bottom, this.palette.getFaceTop(), this.palette.getFaceBottom(), Shader.TileMode.CLAMP));
        this.highlightPath.reset();
        this.highlightPath.moveTo(this.innerRect.left + this.innerRadius, this.innerRect.top + this.highlightPaint.getStrokeWidth());
        this.highlightPath.lineTo(this.innerRect.right - this.innerRadius, this.innerRect.top + this.highlightPaint.getStrokeWidth());
    }

    @Override
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        RectF rectF = this.outerRect;
        float f = this.outerRadius;
        canvas.drawRoundRect(rectF, f, f, this.stripePaint);
        RectF rectF2 = this.innerRect;
        float f2 = this.innerRadius;
        canvas.drawRoundRect(rectF2, f2, f2, this.facePaint);
        canvas.drawPath(this.highlightPath, this.highlightPaint);
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/arizonagames/feature/arizona/newyearmail/ui/MailCandyButton$Companion;", "", "<init>", "()V", "NORMAL", "Lcom/arizonagames/feature/arizona/newyearmail/ui/MailCandyButton$Palette;", "getNORMAL", "()Lcom/arizonagames/feature/arizona/newyearmail/ui/MailCandyButton$Palette;", "MIDNIGHT", "getMIDNIGHT", "new-year-mail"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Palette getNORMAL() {
            return MailCandyButton.NORMAL;
        }

        public final Palette getMIDNIGHT() {
            return MailCandyButton.MIDNIGHT;
        }
    }
}

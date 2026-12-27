package com.arizonagames.feature.arizona.moonbonuses;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 -2\u00020\u0001:\u0002,-B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J \u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0018\u0010!\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u0003H\u0002J\u0018\u0010\"\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u0003H\u0002J\u0010\u0010#\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020 H\u0016J\u0012\u0010%\u001a\u00020\u001a2\b\u0010&\u001a\u0004\u0018\u00010'H\u0016J\u0016\u0010(\u001a\u00020 H\u0017b\f\b)\u0012\b\b*\u0012\u0004\b\b(+R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR$\u0010\r\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0005R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/arizonagames/feature/arizona/moonbonuses/MoonBonusCardBackground;", "Landroid/graphics/drawable/Drawable;", "unit", "", "<init>", "(F)V", "value", "Lcom/arizonagames/feature/arizona/moonbonuses/MoonBonusCardBackground$Style;", "style", "getStyle", "()Lcom/arizonagames/feature/arizona/moonbonuses/MoonBonusCardBackground$Style;", "setStyle", "(Lcom/arizonagames/feature/arizona/moonbonuses/MoonBonusCardBackground$Style;)V", "progress", "getProgress", "()F", "setProgress", "fillPaint", "Landroid/graphics/Paint;", "strokePaint", "progressPaint", "rect", "Landroid/graphics/RectF;", "clip", "Landroid/graphics/Path;", "draw", "", "canvas", "Landroid/graphics/Canvas;", "drawBorder", "radius", "color", "", "drawGlow", "drawProgress", "setAlpha", "alpha", "setColorFilter", "colorFilter", "Landroid/graphics/ColorFilter;", "getOpacity", "Lkotlin/Deprecated;", "message", "Deprecated in Java", "Style", "Companion", "moon-bonuses"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class MoonBonusCardBackground extends Drawable {
    @Deprecated
    public static final float BORDER = 2.2f;
    @Deprecated
    public static final float CORNER = 8.0f;
    @Deprecated
    public static final float GLOW_ALPHA = 0.32f;
    @Deprecated
    public static final float GLOW_STEP = 1.5f;
    @Deprecated
    public static final int GLOW_STEPS = 4;
    private final Path clip;
    private final Paint fillPaint;
    private float progress;
    private final Paint progressPaint;
    private final RectF rect;
    private final Paint strokePaint;
    private Style style = Style.LOCKED;
    private final float unit;
    private static final Companion Companion = new Companion(null);
    private static final int LOCKED_FILL = Color.argb(89, 0, 0, 0);
    private static final int READY_FILL = Color.argb(18, 255, 255, 255);
    private static final int READY_BORDER = Color.rgb(255, 199, 0);
    private static final int ACTIVE_FILL = Color.argb(191, 8, 20, 36);
    private static final int ACTIVE_BORDER = Color.rgb(63, 212, 255);
    private static final int[] PROGRESS_COLORS = {Color.argb(89, 63, 212, 255), Color.argb(128, 63, 212, 255), Color.argb(191, 63, 212, 255)};
    private static final float[] PROGRESS_STOPS = {0.0f, 0.85f, 1.0f};

    @Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
    public static final class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Style.values().length];
            try {
                iArr[Style.LOCKED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Style.READY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Style.ACTIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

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

    public MoonBonusCardBackground(float f) {
        this.unit = f;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        this.fillPaint = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.STROKE);
        this.strokePaint = paint2;
        Paint paint3 = new Paint(1);
        paint3.setStyle(Paint.Style.FILL);
        this.progressPaint = paint3;
        this.rect = new RectF();
        this.clip = new Path();
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/arizonagames/feature/arizona/moonbonuses/MoonBonusCardBackground$Style;", "", "<init>", "(Ljava/lang/String;I)V", "LOCKED", "READY", "ACTIVE", "moon-bonuses"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Style {
        private static final EnumEntries $ENTRIES;
        private static final Style[] $VALUES;
        public static final Style LOCKED = new Style("LOCKED", 0);
        public static final Style READY = new Style("READY", 1);
        public static final Style ACTIVE = new Style("ACTIVE", 2);

        private static final Style[] $values() {
            return new Style[]{LOCKED, READY, ACTIVE};
        }

        public static EnumEntries<Style> getEntries() {
            return $ENTRIES;
        }

        public static Style valueOf(String str) {
            return (Style) Enum.valueOf(Style.class, str);
        }

        public static Style[] values() {
            return (Style[]) $VALUES.clone();
        }

        static {
            Style[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private Style(String str, int i) {
        }
    }

    public final Style getStyle() {
        return this.style;
    }

    public final void setStyle(Style value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (this.style != value) {
            this.style = value;
            invalidateSelf();
        }
    }

    public final float getProgress() {
        return this.progress;
    }

    public final void setProgress(float f) {
        float coerceIn = RangesKt.coerceIn(f, 0.0f, 1.0f);
        if (this.progress == coerceIn) {
            return;
        }
        this.progress = coerceIn;
        invalidateSelf();
    }

    @Override
    public void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        this.rect.set(getBounds());
        if (this.rect.isEmpty()) {
            return;
        }
        float f = this.unit * 8.0f;
        int i = WhenMappings.$EnumSwitchMapping$0[this.style.ordinal()];
        if (i == 1) {
            this.fillPaint.setColor(LOCKED_FILL);
            canvas.drawRoundRect(this.rect, f, f, this.fillPaint);
        } else if (i == 2) {
            this.fillPaint.setColor(READY_FILL);
            canvas.drawRoundRect(this.rect, f, f, this.fillPaint);
            drawBorder(canvas, f, READY_BORDER);
        } else if (i != 3) {
            throw new NoWhenBranchMatchedException();
        } else {
            drawGlow(canvas, f);
            this.fillPaint.setColor(ACTIVE_FILL);
            canvas.drawRoundRect(this.rect, f, f, this.fillPaint);
            drawProgress(canvas, f);
            drawBorder(canvas, f, ACTIVE_BORDER);
        }
    }

    private final void drawBorder(Canvas canvas, float f, int i) {
        float f2 = this.unit * 2.2f;
        float f3 = f2 / 2.0f;
        this.strokePaint.setColor(i);
        this.strokePaint.setStrokeWidth(f2);
        float f4 = f - f3;
        canvas.drawRoundRect(new RectF(this.rect.left + f3, this.rect.top + f3, this.rect.right - f3, this.rect.bottom - f3), f4, f4, this.strokePaint);
    }

    private final void drawGlow(Canvas canvas, float f) {
        float f2 = this.unit * 1.5f;
        this.strokePaint.setStrokeWidth(1.6f * f2);
        for (int i = 1; i < 5; i++) {
            float f3 = i;
            float f4 = 1.0f - ((f3 - 1.0f) / 4.0f);
            this.strokePaint.setColor(Color.argb((int) (0.32f * f4 * f4 * 255.0f), 63, 212, 255));
            float f5 = (f3 * f2) - (f2 / 2.0f);
            float f6 = f5 + f;
            canvas.drawRoundRect(new RectF(this.rect.left - f5, this.rect.top - f5, this.rect.right + f5, this.rect.bottom + f5), f6, f6, this.strokePaint);
        }
    }

    private final void drawProgress(Canvas canvas, float f) {
        if (this.progress <= 0.0f) {
            return;
        }
        float width = this.rect.left + (this.rect.width() * this.progress);
        this.progressPaint.setShader(new LinearGradient(this.rect.left, 0.0f, width, 0.0f, PROGRESS_COLORS, PROGRESS_STOPS, Shader.TileMode.CLAMP));
        this.clip.reset();
        this.clip.addRoundRect(this.rect, f, f, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.clip);
        canvas.drawRect(this.rect.left, this.rect.top, width, this.rect.bottom, this.progressPaint);
        canvas.restore();
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u000b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0010\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\u0012\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0011\u0010\u0014\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\rR\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001a\u001a\u00020\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/arizonagames/feature/arizona/moonbonuses/MoonBonusCardBackground$Companion;", "", "<init>", "()V", "CORNER", "", "BORDER", "GLOW_STEP", "GLOW_STEPS", "", "GLOW_ALPHA", "LOCKED_FILL", "getLOCKED_FILL", "()I", "READY_FILL", "getREADY_FILL", "READY_BORDER", "getREADY_BORDER", "ACTIVE_FILL", "getACTIVE_FILL", "ACTIVE_BORDER", "getACTIVE_BORDER", "PROGRESS_COLORS", "", "getPROGRESS_COLORS", "()[I", "PROGRESS_STOPS", "", "getPROGRESS_STOPS", "()[F", "moon-bonuses"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int getLOCKED_FILL() {
            return MoonBonusCardBackground.LOCKED_FILL;
        }

        public final int getREADY_FILL() {
            return MoonBonusCardBackground.READY_FILL;
        }

        public final int getREADY_BORDER() {
            return MoonBonusCardBackground.READY_BORDER;
        }

        public final int getACTIVE_FILL() {
            return MoonBonusCardBackground.ACTIVE_FILL;
        }

        public final int getACTIVE_BORDER() {
            return MoonBonusCardBackground.ACTIVE_BORDER;
        }

        public final int[] getPROGRESS_COLORS() {
            return MoonBonusCardBackground.PROGRESS_COLORS;
        }

        public final float[] getPROGRESS_STOPS() {
            return MoonBonusCardBackground.PROGRESS_STOPS;
        }
    }
}

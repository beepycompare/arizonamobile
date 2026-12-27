package com.arizonagames.feature.arizona.newyearmail.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.motion.widget.Key;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.arizona.launcher.UpdateServiceContract;
import com.arizonagames.feature.arizona.newyearmail.R;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.random.RandomKt;
import kotlin.ranges.RangesKt;
@Metadata(d1 = {"\u0000{\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u001f\b\u0000\u0018\u0000 82\u00020\u0001:\u0003678B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u001a\u0002\b\b¢\u0006\u0004\b\u0006\u0010\u0007J(\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020$2\u0006\u0010'\u001a\u00020$H\u0014J\b\u0010(\u001a\u00020\"H\u0014J\b\u0010)\u001a\u00020\"H\u0014J\u0010\u0010*\u001a\u00020\"2\u0006\u0010+\u001a\u00020\u001dH\u0016J\u0012\u0010,\u001a\u00020\"2\b\b\u0002\u0010-\u001a\u00020\u001dH\u0002J\b\u0010.\u001a\u00020\"H\u0002J\b\u0010/\u001a\u00020\"H\u0002J\u0010\u00100\u001a\u00020\"2\u0006\u00101\u001a\u000202H\u0014J \u00103\u001a\u00020\u00142\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020$2\u0006\u00104\u001a\u00020\u001dH\u0002J \u00105\u001a\u00020\u00172\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020$2\u0006\u00104\u001a\u00020\u001dH\u0002R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u00140\u0013j\b\u0012\u0004\u0012\u00020\u0014`\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u00170\u0013j\b\u0012\u0004\u0012\u00020\u0017`\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010 ¨\u00069"}, d2 = {"Lcom/arizonagames/feature/arizona/newyearmail/ui/MailSnowView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lkotlin/jvm/JvmOverloads;", "density", "", "random", "Lkotlin/random/Random;", "flakePaint", "Landroid/graphics/Paint;", "envelopePaint", "envelopeRect", "Landroid/graphics/RectF;", "flakes", "Ljava/util/ArrayList;", "Lcom/arizonagames/feature/arizona/newyearmail/ui/MailSnowView$Flake;", "Lkotlin/collections/ArrayList;", "envelopes", "Lcom/arizonagames/feature/arizona/newyearmail/ui/MailSnowView$Envelope;", "envelopeBitmap", "Landroid/graphics/Bitmap;", "lastFrameMs", "", "running", "", TypedValues.AttributesType.S_FRAME, "com/arizonagames/feature/arizona/newyearmail/ui/MailSnowView$frame$1", "Lcom/arizonagames/feature/arizona/newyearmail/ui/MailSnowView$frame$1;", "onSizeChanged", "", "w", "", CmcdData.STREAMING_FORMAT_HLS, "oldw", "oldh", "onAttachedToWindow", "onDetachedFromWindow", "onVisibilityAggregated", "isVisible", "updateRunning", "visible", TtmlNode.START, "stop", "onDraw", "canvas", "Landroid/graphics/Canvas;", "newFlake", "randomY", "newEnvelope", "Flake", "Envelope", "Companion", "new-year-mail"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class MailSnowView extends View {
    private static final Companion Companion = new Companion(null);
    @Deprecated
    public static final int ENVELOPES = 4;
    @Deprecated
    public static final int FLAKES = 46;
    private final float density;
    private Bitmap envelopeBitmap;
    private final Paint envelopePaint;
    private final RectF envelopeRect;
    private final ArrayList<Envelope> envelopes;
    private final Paint flakePaint;
    private final ArrayList<Flake> flakes;
    private final MailSnowView$frame$1 frame;
    private long lastFrameMs;
    private final Random random;
    private boolean running;

    public MailSnowView(Context context) {
        this(context, null, 2, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public MailSnowView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.density = getResources().getDisplayMetrics().density;
        this.random = RandomKt.Random(SystemClock.uptimeMillis());
        Paint paint = new Paint(1);
        paint.setColor(-1);
        this.flakePaint = paint;
        Paint paint2 = new Paint(3);
        paint2.setAlpha(150);
        this.envelopePaint = paint2;
        this.envelopeRect = new RectF();
        this.flakes = new ArrayList<>();
        this.envelopes = new ArrayList<>();
        this.frame = new Runnable() {
            @Override
            public void run() {
                boolean z;
                z = MailSnowView.this.running;
                if (z) {
                    MailSnowView.this.invalidate();
                    MailSnowView.this.postOnAnimation(this);
                }
            }
        };
    }

    public MailSnowView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000f\b\u0002\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000eR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/arizonagames/feature/arizona/newyearmail/ui/MailSnowView$Flake;", "", "x", "", "y", "radius", UpdateServiceContract.BundleKey.SPEED, "swayAmplitude", "swayPhase", "alpha", "", "<init>", "(FFFFFFI)V", "getX", "()F", "setX", "(F)V", "getY", "setY", "getRadius", "getSpeed", "getSwayAmplitude", "getSwayPhase", "getAlpha", "()I", "new-year-mail"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Flake {
        private final int alpha;
        private final float radius;
        private final float speed;
        private final float swayAmplitude;
        private final float swayPhase;
        private float x;
        private float y;

        public Flake(float f, float f2, float f3, float f4, float f5, float f6, int i) {
            this.x = f;
            this.y = f2;
            this.radius = f3;
            this.speed = f4;
            this.swayAmplitude = f5;
            this.swayPhase = f6;
            this.alpha = i;
        }

        public final float getX() {
            return this.x;
        }

        public final void setX(float f) {
            this.x = f;
        }

        public final float getY() {
            return this.y;
        }

        public final void setY(float f) {
            this.y = f;
        }

        public final float getRadius() {
            return this.radius;
        }

        public final float getSpeed() {
            return this.speed;
        }

        public final float getSwayAmplitude() {
            return this.swayAmplitude;
        }

        public final float getSwayPhase() {
            return this.swayPhase;
        }

        public final int getAlpha() {
            return this.alpha;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0015\b\u0002\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\rR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/arizonagames/feature/arizona/newyearmail/ui/MailSnowView$Envelope;", "", "x", "", "y", "size", UpdateServiceContract.BundleKey.SPEED, Key.ROTATION, "spin", "swayPhase", "<init>", "(FFFFFFF)V", "getX", "()F", "setX", "(F)V", "getY", "setY", "getSize", "getSpeed", "getRotation", "setRotation", "getSpin", "getSwayPhase", "new-year-mail"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Envelope {
        private float rotation;
        private final float size;
        private final float speed;
        private final float spin;
        private final float swayPhase;
        private float x;
        private float y;

        public Envelope(float f, float f2, float f3, float f4, float f5, float f6, float f7) {
            this.x = f;
            this.y = f2;
            this.size = f3;
            this.speed = f4;
            this.rotation = f5;
            this.spin = f6;
            this.swayPhase = f7;
        }

        public final float getX() {
            return this.x;
        }

        public final void setX(float f) {
            this.x = f;
        }

        public final float getY() {
            return this.y;
        }

        public final void setY(float f) {
            this.y = f;
        }

        public final float getSize() {
            return this.size;
        }

        public final float getSpeed() {
            return this.speed;
        }

        public final float getRotation() {
            return this.rotation;
        }

        public final void setRotation(float f) {
            this.rotation = f;
        }

        public final float getSpin() {
            return this.spin;
        }

        public final float getSwayPhase() {
            return this.swayPhase;
        }
    }

    @Override
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i <= 0 || i2 <= 0) {
            return;
        }
        this.flakes.clear();
        for (int i5 = 0; i5 < 46; i5++) {
            this.flakes.add(newFlake(i, i2, true));
        }
        this.envelopes.clear();
        for (int i6 = 0; i6 < 4; i6++) {
            this.envelopes.add(newEnvelope(i, i2, true));
        }
    }

    @Override
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.envelopeBitmap == null) {
            this.envelopeBitmap = BitmapFactory.decodeResource(getResources(), R.drawable.new_year_mail_envelope);
        }
        updateRunning$default(this, false, 1, null);
    }

    @Override
    protected void onDetachedFromWindow() {
        stop();
        super.onDetachedFromWindow();
    }

    @Override
    public void onVisibilityAggregated(boolean z) {
        super.onVisibilityAggregated(z);
        updateRunning(z);
    }

    static void updateRunning$default(MailSnowView mailSnowView, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = mailSnowView.isShown();
        }
        mailSnowView.updateRunning(z);
    }

    private final void updateRunning(boolean z) {
        if (z && isAttachedToWindow()) {
            start();
        } else {
            stop();
        }
    }

    private final void start() {
        if (this.running) {
            return;
        }
        this.running = true;
        this.lastFrameMs = 0L;
        postOnAnimation(this.frame);
    }

    private final void stop() {
        this.running = false;
        removeCallbacks(this.frame);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        long uptimeMillis = SystemClock.uptimeMillis();
        long j = this.lastFrameMs;
        float coerceAtMost = j == 0 ? 0.0f : ((float) RangesKt.coerceAtMost(uptimeMillis - j, 50L)) / 1000.0f;
        this.lastFrameMs = uptimeMillis;
        int width = getWidth();
        int height = getHeight();
        if (width == 0 || height == 0) {
            return;
        }
        float f = ((float) uptimeMillis) / 1000.0f;
        int size = this.flakes.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            Flake flake = this.flakes.get(i);
            Intrinsics.checkNotNullExpressionValue(flake, "get(...)");
            Flake flake2 = flake;
            flake2.setY(flake2.getY() + (flake2.getSpeed() * coerceAtMost));
            if (flake2.getY() - flake2.getRadius() > height) {
                this.flakes.set(i, newFlake(width, height, false));
            }
            float x = flake2.getX() + (((float) Math.sin((0.8f * f) + flake2.getSwayPhase())) * flake2.getSwayAmplitude());
            this.flakePaint.setAlpha(flake2.getAlpha());
            canvas.drawCircle(x, flake2.getY(), flake2.getRadius(), this.flakePaint);
        }
        Bitmap bitmap = this.envelopeBitmap;
        if (bitmap == null) {
            return;
        }
        int size2 = this.envelopes.size();
        int i2 = 0;
        while (i2 < size2) {
            Envelope envelope = this.envelopes.get(i2);
            Intrinsics.checkNotNullExpressionValue(envelope, "get(...)");
            Envelope envelope2 = envelope;
            envelope2.setY(envelope2.getY() + (envelope2.getSpeed() * coerceAtMost));
            envelope2.setRotation(envelope2.getRotation() + (envelope2.getSpin() * coerceAtMost));
            if (envelope2.getY() - envelope2.getSize() > height) {
                this.envelopes.set(i2, newEnvelope(width, height, z));
            }
            float x2 = envelope2.getX() + (((float) Math.sin((0.6f * f) + envelope2.getSwayPhase())) * 10.0f * this.density);
            float size3 = envelope2.getSize() / 2.0f;
            canvas.save();
            canvas.rotate(envelope2.getRotation(), x2, envelope2.getY());
            this.envelopeRect.set(x2 - size3, envelope2.getY() - size3, x2 + size3, envelope2.getY() + size3);
            canvas.drawBitmap(bitmap, (Rect) null, this.envelopeRect, this.envelopePaint);
            canvas.restore();
            i2++;
            z = false;
        }
    }

    private final Flake newFlake(int i, int i2, boolean z) {
        float f;
        float nextFloat = this.random.nextFloat();
        float nextFloat2 = this.random.nextFloat() * i;
        float nextFloat3 = this.random.nextFloat();
        if (z) {
            f = i2;
        } else {
            nextFloat3 = (-nextFloat3) * i2;
            f = 0.2f;
        }
        float f2 = nextFloat3 * f;
        float f3 = this.density;
        return new Flake(nextFloat2, f2, ((2.2f * nextFloat) + 0.8f) * f3, ((36.0f * nextFloat) + 14.0f) * f3, ((this.random.nextFloat() * 10.0f) + 4.0f) * this.density, this.random.nextFloat() * 6.28f, (int) (70.0f + (nextFloat * 150.0f)));
    }

    private final Envelope newEnvelope(int i, int i2, boolean z) {
        float nextFloat = this.random.nextFloat() * i;
        float nextFloat2 = this.random.nextFloat();
        return new Envelope(nextFloat, z ? nextFloat2 * i2 : (((-nextFloat2) * i2) * 0.5f) - (this.density * 30.0f), ((this.random.nextFloat() * 8.0f) + 12.0f) * this.density, ((this.random.nextFloat() * 14.0f) + 16.0f) * this.density, this.random.nextFloat() * 360.0f, (this.random.nextFloat() - 0.5f) * 50.0f, this.random.nextFloat() * 6.28f);
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/arizonagames/feature/arizona/newyearmail/ui/MailSnowView$Companion;", "", "<init>", "()V", "FLAKES", "", "ENVELOPES", "new-year-mail"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

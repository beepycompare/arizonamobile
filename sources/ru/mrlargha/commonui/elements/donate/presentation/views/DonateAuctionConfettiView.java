package ru.mrlargha.commonui.elements.donate.presentation.views;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.RangesKt;
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001b2\u00020\u0001:\u0002\u001a\u001bB!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u001a\u0002\b\b¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0014\u001a\u00020\u0013J\b\u0010\u0015\u001a\u00020\u0013H\u0014J\b\u0010\u0016\u001a\u00020\u0013H\u0002J\u0010\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0019H\u0014R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lru/mrlargha/commonui/elements/donate/presentation/views/DonateAuctionConfettiView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lkotlin/jvm/JvmOverloads;", "paint", "Landroid/graphics/Paint;", "particles", "", "Lru/mrlargha/commonui/elements/donate/presentation/views/DonateAuctionConfettiView$Particle;", "animator", "Landroid/animation/ValueAnimator;", "timeSec", "", "play", "", "stop", "onDetachedFromWindow", "spawn", "onDraw", "canvas", "Landroid/graphics/Canvas;", "Particle", "Companion", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class DonateAuctionConfettiView extends View {
    @Deprecated
    public static final float DURATION_SEC = 2.6f;
    @Deprecated
    public static final float FADE_SEC = 0.6f;
    @Deprecated
    public static final float GRAVITY = 90.0f;
    @Deprecated
    public static final int PARTICLE_COUNT = 70;
    private ValueAnimator animator;
    private final Paint paint;
    private final List<Particle> particles;
    private float timeSec;
    private static final Companion Companion = new Companion(null);
    private static final int[] COLORS = {Color.parseColor("#FFC21A"), Color.parseColor("#FFE07A"), Color.parseColor("#E58A00"), Color.parseColor("#FFF3C4"), Color.parseColor("#B87400")};

    public DonateAuctionConfettiView(Context context) {
        this(context, null, 2, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public DonateAuctionConfettiView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.paint = new Paint(1);
        this.particles = new ArrayList();
        setClickable(false);
        setFocusable(false);
        setImportantForAccessibility(2);
    }

    public DonateAuctionConfettiView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0002\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lru/mrlargha/commonui/elements/donate/presentation/views/DonateAuctionConfettiView$Particle;", "", "startX", "", "startY", "speedX", "speedY", "size", "spin", "color", "", "round", "", "<init>", "(FFFFFFIZ)V", "getStartX", "()F", "getStartY", "getSpeedX", "getSpeedY", "getSize", "getSpin", "getColor", "()I", "getRound", "()Z", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Particle {
        private final int color;
        private final boolean round;
        private final float size;
        private final float speedX;
        private final float speedY;
        private final float spin;
        private final float startX;
        private final float startY;

        public Particle(float f, float f2, float f3, float f4, float f5, float f6, int i, boolean z) {
            this.startX = f;
            this.startY = f2;
            this.speedX = f3;
            this.speedY = f4;
            this.size = f5;
            this.spin = f6;
            this.color = i;
            this.round = z;
        }

        public final float getStartX() {
            return this.startX;
        }

        public final float getStartY() {
            return this.startY;
        }

        public final float getSpeedX() {
            return this.speedX;
        }

        public final float getSpeedY() {
            return this.speedY;
        }

        public final float getSize() {
            return this.size;
        }

        public final float getSpin() {
            return this.spin;
        }

        public final int getColor() {
            return this.color;
        }

        public final boolean getRound() {
            return this.round;
        }
    }

    public final void play() {
        if (getWidth() == 0 || getHeight() == 0) {
            post(new Runnable() {
                @Override
                public final void run() {
                    DonateAuctionConfettiView.play$lambda$0(DonateAuctionConfettiView.this);
                }
            });
            return;
        }
        stop();
        spawn();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 2.6f);
        ofFloat.setDuration(2600L);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                DonateAuctionConfettiView.play$lambda$1$0(DonateAuctionConfettiView.this, valueAnimator);
            }
        });
        ofFloat.addListener(new AnimatorListenerAdapter() {
            @Override
            public void onAnimationEnd(Animator animation) {
                List list;
                Intrinsics.checkNotNullParameter(animation, "animation");
                list = DonateAuctionConfettiView.this.particles;
                list.clear();
                DonateAuctionConfettiView.this.invalidate();
            }
        });
        ofFloat.start();
        this.animator = ofFloat;
    }

    static final void play$lambda$0(DonateAuctionConfettiView donateAuctionConfettiView) {
        if (donateAuctionConfettiView.getWidth() <= 0 || donateAuctionConfettiView.getHeight() <= 0) {
            return;
        }
        donateAuctionConfettiView.play();
    }

    public static final void play$lambda$1$0(DonateAuctionConfettiView donateAuctionConfettiView, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        donateAuctionConfettiView.timeSec = ((Float) animatedValue).floatValue();
        donateAuctionConfettiView.invalidate();
    }

    public final void stop() {
        ValueAnimator valueAnimator = this.animator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.animator = null;
        this.particles.clear();
        invalidate();
    }

    @Override
    protected void onDetachedFromWindow() {
        stop();
        super.onDetachedFromWindow();
    }

    private final void spawn() {
        float width = getWidth();
        float height = getHeight();
        float f = height / 100.0f;
        for (int i = 0; i < 70; i++) {
            double nextDouble = Random.Default.nextDouble(-2.9845130209103035d, -0.15707963267948966d);
            double nextFloat = (Random.Default.nextFloat() * 55.0f * f) + (25.0f * f);
            float sin = (float) (Math.sin(nextDouble) * nextFloat);
            float nextFloat2 = f * ((Random.Default.nextFloat() * 1.4f) + 0.8f);
            float nextFloat3 = (Random.Default.nextFloat() * 720.0f) - 360.0f;
            int[] iArr = COLORS;
            this.particles.add(new Particle(((Random.Default.nextFloat() * 0.6f) + 0.2f) * width, height * ((Random.Default.nextFloat() * 0.2f) + 0.15f), (float) (Math.cos(nextDouble) * nextFloat), sin, nextFloat2, nextFloat3, iArr[Random.Default.nextInt(iArr.length)], Random.Default.nextBoolean()));
        }
    }

    @Override
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (this.particles.isEmpty()) {
            return;
        }
        float height = (getHeight() / 100.0f) * 90.0f;
        float coerceIn = RangesKt.coerceIn((2.6f - this.timeSec) / 0.6f, 0.0f, 1.0f);
        for (Particle particle : this.particles) {
            float startX = particle.getStartX() + (particle.getSpeedX() * this.timeSec);
            float startY = particle.getStartY();
            float speedY = particle.getSpeedY();
            float f = this.timeSec;
            float f2 = startY + (speedY * f) + (((height * f) * f) / 2.0f);
            if (f2 <= getHeight() + particle.getSize()) {
                this.paint.setColor(particle.getColor());
                this.paint.setAlpha((int) (Color.alpha(particle.getColor()) * coerceIn));
                canvas.save();
                canvas.translate(startX, f2);
                canvas.rotate(particle.getSpin() * this.timeSec);
                if (particle.getRound()) {
                    canvas.drawCircle(0.0f, 0.0f, particle.getSize() / 2.0f, this.paint);
                } else {
                    canvas.drawRect((-particle.getSize()) / 2.0f, (-particle.getSize()) / 4.0f, particle.getSize() / 2.0f, particle.getSize() / 4.0f, this.paint);
                }
                canvas.restore();
            }
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lru/mrlargha/commonui/elements/donate/presentation/views/DonateAuctionConfettiView$Companion;", "", "<init>", "()V", "PARTICLE_COUNT", "", "DURATION_SEC", "", "FADE_SEC", "GRAVITY", "COLORS", "", "getCOLORS", "()[I", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int[] getCOLORS() {
            return DonateAuctionConfettiView.COLORS;
        }
    }
}

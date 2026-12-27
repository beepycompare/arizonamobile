package ru.mrlargha.commonui.elements.donate.utils;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.animation.DecelerateInterpolator;
import android.widget.TextView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lru/mrlargha/commonui/elements/donate/utils/DonateAuctionCounter;", "", "view", "Landroid/widget/TextView;", "durationMs", "", "<init>", "(Landroid/widget/TextView;J)V", "animator", "Landroid/animation/ValueAnimator;", "value", "set", "", TypedValues.AttributesType.S_TARGET, "animate", "", "reset", "Companion", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class DonateAuctionCounter {
    @Deprecated
    public static final long COUNTER_DURATION_MS = 500;
    private static final Companion Companion = new Companion(null);
    @Deprecated
    public static final long NO_VALUE = Long.MIN_VALUE;
    private ValueAnimator animator;
    private final long durationMs;
    private long value;
    private final TextView view;

    public DonateAuctionCounter(TextView view, long j) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.view = view;
        this.durationMs = j;
        this.value = Long.MIN_VALUE;
    }

    public DonateAuctionCounter(TextView textView, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(textView, (i & 2) != 0 ? 500L : j);
    }

    public final void set(final long j, boolean z) {
        if (j == this.value) {
            return;
        }
        ValueAnimator valueAnimator = this.animator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.animator = null;
        final long j2 = this.value;
        this.value = j;
        if (!z || j2 == Long.MIN_VALUE) {
            this.view.setText(DonateUtilsKt.formatWithSpaces(j));
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(this.durationMs);
        ofFloat.setInterpolator(new DecelerateInterpolator());
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                DonateAuctionCounter.set$lambda$0$0(DonateAuctionCounter.this, j2, j, valueAnimator2);
            }
        });
        ofFloat.addListener(new AnimatorListenerAdapter() {
            @Override
            public void onAnimationEnd(Animator animation) {
                TextView textView;
                Intrinsics.checkNotNullParameter(animation, "animation");
                textView = DonateAuctionCounter.this.view;
                textView.setText(DonateUtilsKt.formatWithSpaces(j));
            }
        });
        ofFloat.start();
        this.animator = ofFloat;
    }

    public static final void set$lambda$0$0(DonateAuctionCounter donateAuctionCounter, long j, long j2, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        donateAuctionCounter.view.setText(DonateUtilsKt.formatWithSpaces(j + (((float) (j2 - j)) * it.getAnimatedFraction())));
    }

    public final void reset() {
        ValueAnimator valueAnimator = this.animator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.animator = null;
        this.value = Long.MIN_VALUE;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lru/mrlargha/commonui/elements/donate/utils/DonateAuctionCounter$Companion;", "", "<init>", "()V", "NO_VALUE", "", "COUNTER_DURATION_MS", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

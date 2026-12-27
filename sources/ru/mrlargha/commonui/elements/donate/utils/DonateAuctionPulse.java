package ru.mrlargha.commonui.elements.donate.utils;

import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.media3.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\u000eJ\u000e\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lru/mrlargha/commonui/elements/donate/utils/DonateAuctionPulse;", "", "view", "Landroid/view/View;", "minAlpha", "", "maxScale", "halfPeriodMs", "", "<init>", "(Landroid/view/View;FFJ)V", "animator", "Landroid/animation/ObjectAnimator;", TtmlNode.START, "", "stop", "setRunning", "running", "", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class DonateAuctionPulse {
    private ObjectAnimator animator;
    private final long halfPeriodMs;
    private final float maxScale;
    private final float minAlpha;
    private final View view;

    public DonateAuctionPulse(View view, float f, float f2, long j) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.view = view;
        this.minAlpha = f;
        this.maxScale = f2;
        this.halfPeriodMs = j;
    }

    public final void start() {
        if (this.animator != null) {
            return;
        }
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(this.view, PropertyValuesHolder.ofFloat(View.ALPHA, 1.0f, this.minAlpha), PropertyValuesHolder.ofFloat(View.SCALE_X, 1.0f, this.maxScale), PropertyValuesHolder.ofFloat(View.SCALE_Y, 1.0f, this.maxScale));
        ofPropertyValuesHolder.setDuration(this.halfPeriodMs);
        ofPropertyValuesHolder.setRepeatCount(-1);
        ofPropertyValuesHolder.setRepeatMode(2);
        ofPropertyValuesHolder.setInterpolator(new AccelerateDecelerateInterpolator());
        ofPropertyValuesHolder.start();
        this.animator = ofPropertyValuesHolder;
    }

    public final void stop() {
        ObjectAnimator objectAnimator = this.animator;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        this.animator = null;
        this.view.setAlpha(1.0f);
        this.view.setScaleX(1.0f);
        this.view.setScaleY(1.0f);
    }

    public final void setRunning(boolean z) {
        if (z) {
            start();
        } else {
            stop();
        }
    }
}

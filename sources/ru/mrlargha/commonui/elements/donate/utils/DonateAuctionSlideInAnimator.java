package ru.mrlargha.commonui.elements.donate.utils;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.arizonagames.feature.minigames.fishinggame.FishingGameProtocol;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\fH\u0016J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\fH\u0016J\b\u0010\u0013\u001a\u00020\u0011H\u0016J\b\u0010\u0014\u001a\u00020\u0005H\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lru/mrlargha/commonui/elements/donate/utils/DonateAuctionSlideInAnimator;", "Landroidx/recyclerview/widget/DefaultItemAnimator;", "<init>", "()V", "animateAdds", "", "getAnimateAdds", "()Z", "setAnimateAdds", "(Z)V", "running", "", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/animation/ValueAnimator;", "animateAdd", "holder", "endAnimation", "", FishingGameProtocol.CATCH_TYPE_ITEM, "endAnimations", "isRunning", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class DonateAuctionSlideInAnimator extends DefaultItemAnimator {
    private boolean animateAdds;
    private final Map<RecyclerView.ViewHolder, ValueAnimator> running = new LinkedHashMap();

    public DonateAuctionSlideInAnimator() {
        setSupportsChangeAnimations(false);
    }

    public final boolean getAnimateAdds() {
        return this.animateAdds;
    }

    public final void setAnimateAdds(boolean z) {
        this.animateAdds = z;
    }

    @Override
    public boolean animateAdd(final RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        final View itemView = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        if (!this.animateAdds) {
            dispatchAddFinished(holder);
            return false;
        }
        endAnimation(holder);
        final float f = -RangesKt.coerceAtLeast(itemView.getHeight(), 1.0f);
        itemView.setTranslationY(f);
        itemView.setAlpha(0.0f);
        dispatchAddStarting(holder);
        Map<RecyclerView.ViewHolder, ValueAnimator> map = this.running;
        final ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(getAddDuration());
        ofFloat.setInterpolator(new DecelerateInterpolator());
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                DonateAuctionSlideInAnimator.animateAdd$lambda$0$0(itemView, f, valueAnimator);
            }
        });
        ofFloat.addListener(new AnimatorListenerAdapter() {
            @Override
            public void onAnimationEnd(Animator animation) {
                Map map2;
                Intrinsics.checkNotNullParameter(animation, "animation");
                itemView.setTranslationY(0.0f);
                itemView.setAlpha(1.0f);
                map2 = this.running;
                if (map2.remove(holder) != null) {
                    this.dispatchAddFinished(holder);
                    if (ofFloat.isRunning()) {
                        return;
                    }
                    this.dispatchAnimationsFinished();
                }
            }
        });
        ofFloat.start();
        map.put(holder, ofFloat);
        return false;
    }

    public static final void animateAdd$lambda$0$0(View view, float f, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        float animatedFraction = it.getAnimatedFraction();
        view.setTranslationY(f * (1.0f - animatedFraction));
        view.setAlpha(animatedFraction);
    }

    @Override
    public void endAnimation(RecyclerView.ViewHolder item) {
        Intrinsics.checkNotNullParameter(item, "item");
        ValueAnimator valueAnimator = this.running.get(item);
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        super.endAnimation(item);
    }

    @Override
    public void endAnimations() {
        for (ValueAnimator valueAnimator : CollectionsKt.toList(this.running.values())) {
            valueAnimator.cancel();
        }
        super.endAnimations();
    }

    @Override
    public boolean isRunning() {
        return !this.running.isEmpty() || super.isRunning();
    }
}

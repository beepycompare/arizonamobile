package ru.mrlargha.commonui.elements.donate.utils;

import android.view.MotionEvent;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u001a\u0014\u0010\u0005\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u001a\n\u0010\b\u001a\u00020\u0001*\u00020\u0002\u001a\u001e\u0010\t\u001a\u00020\u0001*\u00020\u0002H\u0007b\u0010\b\n\u0012\f\b\u000b\u0012\b\b\fJ\u0004\b\b(\f\"\u000e\u0010\r\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000f\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0010\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0011\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0012\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0013\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0014\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0015\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0016\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"playAuctionFlash", "", "Landroid/view/View;", "scale", "", "playAuctionPop", "totalMs", "", "resetAuctionPop", "setAuctionPressFeedback", "Landroid/annotation/SuppressLint;", "value", "ClickableViewAccessibility", "FLASH_START_ALPHA", "FLASH_UP_MS", "FLASH_DOWN_MS", "POP_TOTAL_MS", "POP_IN_MS", "POP_OUT_MS", "POP_START_SCALE", "PRESS_SCALE", "PRESS_IN_MS", "PRESS_OUT_MS", "CommonUI"}, k = 2, mv = {2, 4, 0}, xi = 48)
public final class DonateAuctionAnimationsKt {
    private static final long FLASH_DOWN_MS = 220;
    private static final float FLASH_START_ALPHA = 0.35f;
    private static final long FLASH_UP_MS = 160;
    private static final long POP_IN_MS = 220;
    private static final long POP_OUT_MS = 450;
    private static final float POP_START_SCALE = 0.6f;
    private static final long POP_TOTAL_MS = 2000;
    private static final long PRESS_IN_MS = 80;
    private static final long PRESS_OUT_MS = 140;
    private static final float PRESS_SCALE = 0.95f;

    public static void playAuctionFlash$default(View view, float f, int i, Object obj) {
        if ((i & 1) != 0) {
            f = 1.08f;
        }
        playAuctionFlash(view, f);
    }

    public static final void playAuctionFlash(final View view, float f) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.animate().cancel();
        view.setAlpha(0.35f);
        view.animate().alpha(1.0f).scaleX(f).scaleY(f).setStartDelay(0L).setDuration(160L).setInterpolator(new DecelerateInterpolator()).withEndAction(new Runnable() {
            @Override
            public final void run() {
                view.animate().scaleX(1.0f).scaleY(1.0f).setDuration(220L).start();
            }
        }).start();
    }

    public static void playAuctionPop$default(View view, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 2000;
        }
        playAuctionPop(view, j);
    }

    public static final void playAuctionPop(final View view, final long j) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.animate().cancel();
        view.setVisibility(0);
        view.setAlpha(0.0f);
        view.setScaleX(0.6f);
        view.setScaleY(0.6f);
        view.setTranslationY(0.0f);
        view.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setStartDelay(0L).setDuration(220L).setInterpolator(new DecelerateInterpolator()).withEndAction(new Runnable() {
            @Override
            public final void run() {
                r0.animate().alpha(0.0f).translationY((-r0.getHeight()) / 2.0f).setStartDelay(j - 670).setDuration(450L).withEndAction(new Runnable() {
                    @Override
                    public final void run() {
                        DonateAuctionAnimationsKt.resetAuctionPop(r1);
                    }
                }).start();
            }
        }).start();
    }

    public static final void resetAuctionPop(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.animate().cancel();
        view.setVisibility(4);
        view.setAlpha(1.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setTranslationY(0.0f);
    }

    public static final void setAuctionPressFeedback(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return DonateAuctionAnimationsKt.setAuctionPressFeedback$lambda$0(view2, motionEvent);
            }
        });
    }

    static final boolean setAuctionPressFeedback$lambda$0(View view, MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            if (view.isEnabled()) {
                view.animate().scaleX(PRESS_SCALE).scaleY(PRESS_SCALE).setStartDelay(0L).setDuration(80L).start();
                return false;
            }
            return false;
        } else if (actionMasked == 1 || actionMasked == 3) {
            view.animate().scaleX(1.0f).scaleY(1.0f).setStartDelay(0L).setDuration(140L).start();
            return false;
        } else {
            return false;
        }
    }
}

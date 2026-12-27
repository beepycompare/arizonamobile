package com.arizonagames.feature.minigames.media.ui;

import android.view.View;
import android.view.ViewGroup;
import com.arizonagames.feature.minigames.media.R;
import com.arizonagames.feature.minigames.media.databinding.MediaProgressBarBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\"\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\f\b\u0003\u0010\u0005\u001a\u00020\u0004:\u0002\b\u0006H\u0000¨\u0006\u0007"}, d2 = {"setProgress", "", "Lcom/arizonagames/feature/minigames/media/databinding/MediaProgressBarBinding;", "percent", "", "fillColor", "Landroidx/annotation/ColorRes;", "media"}, k = 2, mv = {2, 4, 0}, xi = 48)
public final class MediaProgressBarKt {
    public static void setProgress$default(MediaProgressBarBinding mediaProgressBarBinding, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = R.color.media_accent;
        }
        setProgress(mediaProgressBarBinding, i, i2);
    }

    public static final void setProgress(final MediaProgressBarBinding mediaProgressBarBinding, final int i, int i2) {
        Intrinsics.checkNotNullParameter(mediaProgressBarBinding, "<this>");
        mediaProgressBarBinding.progressFill.setBackground(mediaProgressBarBinding.getRoot().getContext().getColor(i2));
        CustomCardView root = mediaProgressBarBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        CustomCardView customCardView = root;
        if (customCardView.isLaidOut() && !customCardView.isLayoutRequested()) {
            CustomCardView progressFill = mediaProgressBarBinding.progressFill;
            Intrinsics.checkNotNullExpressionValue(progressFill, "progressFill");
            CustomCardView customCardView2 = progressFill;
            ViewGroup.LayoutParams layoutParams = customCardView2.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = (customCardView.getWidth() * RangesKt.coerceIn(i, 0, 100)) / 100;
                customCardView2.setLayoutParams(layoutParams);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        customCardView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() {
            @Override
            public void onLayoutChange(View view, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
                Intrinsics.checkNotNullParameter(view, "view");
                view.removeOnLayoutChangeListener(this);
                CustomCardView progressFill2 = MediaProgressBarBinding.this.progressFill;
                Intrinsics.checkNotNullExpressionValue(progressFill2, "progressFill");
                CustomCardView customCardView3 = progressFill2;
                ViewGroup.LayoutParams layoutParams2 = customCardView3.getLayoutParams();
                if (layoutParams2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
                layoutParams2.width = (view.getWidth() * RangesKt.coerceIn(i, 0, 100)) / 100;
                customCardView3.setLayoutParams(layoutParams2);
            }
        });
    }
}

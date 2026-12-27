package com.arizonagames.feature.minigames.media.ui;

import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, d2 = {"cropToBottom", "", "Landroid/widget/ImageView;", "media"}, k = 2, mv = {2, 4, 0}, xi = 48)
public final class BottomCropImageKt {
    public static final void cropToBottom(ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() {
            @Override
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                BottomCropImageKt.cropToBottom$lambda$0(view, i, i2, i3, i4, i5, i6, i7, i8);
            }
        });
    }

    static final void cropToBottom$lambda$0(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.ImageView");
        ImageView imageView = (ImageView) view;
        Drawable drawable = imageView.getDrawable();
        if (drawable == null) {
            return;
        }
        float width = imageView.getWidth();
        float height = imageView.getHeight();
        float intrinsicWidth = drawable.getIntrinsicWidth();
        float intrinsicHeight = drawable.getIntrinsicHeight();
        if (width <= 0.0f || height <= 0.0f || intrinsicWidth <= 0.0f || intrinsicHeight <= 0.0f) {
            return;
        }
        float max = Math.max(width / intrinsicWidth, height / intrinsicHeight);
        Matrix matrix = new Matrix();
        matrix.setScale(max, max);
        matrix.postTranslate((width - (intrinsicWidth * max)) / 2.0f, height - (intrinsicHeight * max));
        imageView.setImageMatrix(matrix);
    }
}

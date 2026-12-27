package ru.mrlargha.commonui.utils.ui;

import android.content.res.Resources;
import android.widget.ImageView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\u001a\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\f\b\u0001\u0010\u0003\u001a\u00020\u0004:\u0002\b\u0005¨\u0006\u0006"}, d2 = {"setLazyImageResource", "", "Landroid/widget/ImageView;", "resId", "", "Landroidx/annotation/DrawableRes;", "CommonUI"}, k = 2, mv = {2, 4, 0}, xi = 48)
public final class LazyBitmapDrawableKt {
    public static final void setLazyImageResource(ImageView imageView, int i) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        Resources resources = imageView.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        imageView.setImageDrawable(new LazyBitmapDrawable(resources, i));
    }
}

package com.arizonagames.feature.arizona.moonbonuses;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.media3.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a*\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\f\b\u0001\u0010\u0003\u001a\u00020\u0004:\u0002\b\u00052\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0000¨\u0006\b"}, d2 = {"decodeSharp", "Landroid/graphics/Bitmap;", "Landroid/content/res/Resources;", TtmlNode.ATTR_ID, "", "Landroidx/annotation/DrawableRes;", "width", "height", "moon-bonuses"}, k = 2, mv = {2, 4, 0}, xi = 48)
public final class MoonBonusImagesKt {
    public static final Bitmap decodeSharp(Resources resources, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(resources, "<this>");
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = false;
        Bitmap decodeResource = BitmapFactory.decodeResource(resources, i, options);
        while (decodeResource.getWidth() >= i2 * 2 && decodeResource.getHeight() >= i3 * 2) {
            decodeResource = Bitmap.createScaledBitmap(decodeResource, decodeResource.getWidth() / 2, decodeResource.getHeight() / 2, true);
        }
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(decodeResource, i2, i3, true);
        Intrinsics.checkNotNullExpressionValue(createScaledBitmap, "createScaledBitmap(...)");
        return createScaledBitmap;
    }
}

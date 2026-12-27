package ru.mrlargha.feature.battlepassWinter2025;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.core.content.ContextCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001a\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\f\b\u0001\u0010\u0003\u001a\u00020\u0004:\u0002\b\u0005H\u0000\"\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"setStretchedTexture", "", "Lru/mrlargha/commonui/utils/ui/CustomCardView;", "textureRes", "", "Landroidx/annotation/DrawableRes;", "FULL_ALPHA", "battle-pass"}, k = 2, mv = {2, 4, 0}, xi = 48)
public final class BattlePassTextureKt {
    private static final int FULL_ALPHA = 100;

    public static final void setStretchedTexture(final CustomCardView customCardView, int i) {
        Intrinsics.checkNotNullParameter(customCardView, "<this>");
        Drawable drawable = ContextCompat.getDrawable(customCardView.getContext(), i);
        if (drawable == null) {
            return;
        }
        Integer valueOf = Integer.valueOf(drawable.getIntrinsicWidth());
        if (valueOf.intValue() <= 0) {
            valueOf = null;
        }
        if (valueOf != null) {
            final int intValue = valueOf.intValue();
            Integer valueOf2 = Integer.valueOf(drawable.getIntrinsicHeight());
            Integer num = valueOf2.intValue() > 0 ? valueOf2 : null;
            if (num != null) {
                final int intValue2 = num.intValue();
                customCardView.setPattern(drawable);
                customCardView.setPatternTileMode(CustomCardView.PatternTileMode.CLAMP);
                customCardView.setPatternAlpha(100);
                setStretchedTexture$fit(customCardView, intValue, intValue2);
                customCardView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() {
                    @Override
                    public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                        BattlePassTextureKt.setStretchedTexture$lambda$2(CustomCardView.this, intValue, intValue2, view, i2, i3, i4, i5, i6, i7, i8, i9);
                    }
                });
            }
        }
    }

    private static final void setStretchedTexture$fit(CustomCardView customCardView, int i, int i2) {
        if (customCardView.getWidth() <= 0 || customCardView.getHeight() <= 0) {
            return;
        }
        customCardView.setPatternScale(customCardView.getWidth() / i, customCardView.getHeight() / i2);
    }

    static final void setStretchedTexture$lambda$2(CustomCardView customCardView, int i, int i2, View view, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        if (i5 - i3 == i9 - i7 && i6 - i4 == i10 - i8) {
            return;
        }
        setStretchedTexture$fit(customCardView, i, i2);
    }
}

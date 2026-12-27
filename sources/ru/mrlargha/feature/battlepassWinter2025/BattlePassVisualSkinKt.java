package ru.mrlargha.feature.battlepassWinter2025;

import android.content.Context;
import android.util.TypedValue;
import androidx.core.content.ContextCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a%\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\f\b\u0001\u0010\u0003\u001a\u00020\u0001:\u0002\b\u0004H\u0001b\u0002\b\u0006¢\u0006\u0002\u0010\u0005\u001a,\u0010\u0007\u001a\u00020\u0001*\u00020\u00022\f\b\u0001\u0010\u0003\u001a\u00020\u0001:\u0002\b\u00042\f\b\u0001\u0010\b\u001a\u00020\u0001:\u0002\b\tH\u0001b\u0002\b\u0006¨\u0006\n"}, d2 = {"resolveOptionalBattlePassColor", "", "Landroid/content/Context;", "attribute", "Landroidx/annotation/AttrRes;", "(Landroid/content/Context;I)Ljava/lang/Integer;", "Landroidx/annotation/ColorInt;", "resolveBattlePassColor", "fallback", "Landroidx/annotation/ColorRes;", "battle-pass"}, k = 2, mv = {2, 4, 0}, xi = 48)
public final class BattlePassVisualSkinKt {
    public static final Integer resolveOptionalBattlePassColor(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i, typedValue, true)) {
            if (typedValue.resourceId != 0) {
                return Integer.valueOf(ContextCompat.getColor(context, typedValue.resourceId));
            }
            return Integer.valueOf(typedValue.data);
        }
        return null;
    }

    public static final int resolveBattlePassColor(Context context, int i, int i2) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Integer resolveOptionalBattlePassColor = resolveOptionalBattlePassColor(context, i);
        return resolveOptionalBattlePassColor != null ? resolveOptionalBattlePassColor.intValue() : ContextCompat.getColor(context, i2);
    }
}

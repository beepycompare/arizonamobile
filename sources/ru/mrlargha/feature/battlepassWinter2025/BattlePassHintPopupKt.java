package ru.mrlargha.feature.battlepassWinter2025;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.PopupWindow;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
import ru.mrlargha.feature.battlepassWinter2025.databinding.WinterBattlepassRewardDescriptionPopupBinding;
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\u001a \u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000¨\u0006\b"}, d2 = {"showBattlePassHint", "Landroid/widget/PopupWindow;", "context", "Landroid/content/Context;", "anchor", "Landroid/view/View;", "text", "", "battle-pass"}, k = 2, mv = {2, 4, 0}, xi = 48)
public final class BattlePassHintPopupKt {
    public static final PopupWindow showBattlePassHint(Context context, View anchor, CharSequence text) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        Intrinsics.checkNotNullParameter(text, "text");
        WinterBattlepassRewardDescriptionPopupBinding inflate = WinterBattlepassRewardDescriptionPopupBinding.inflate(LayoutInflater.from(context));
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        CustomCardView root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        inflate.rewardDescriptionText.setText(text);
        root.measure(View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, 0));
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(ru.mrlargha.commonui.R.dimen._2sdp);
        final PopupWindow popupWindow = new PopupWindow((View) root, -2, -2, true);
        popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        popupWindow.setOutsideTouchable(true);
        popupWindow.setElevation(dimensionPixelSize);
        root.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                popupWindow.dismiss();
            }
        });
        popupWindow.showAsDropDown(anchor, (anchor.getWidth() - root.getMeasuredWidth()) / 2, -(anchor.getHeight() + root.getMeasuredHeight() + dimensionPixelSize));
        return popupWindow;
    }
}

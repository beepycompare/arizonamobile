package com.arizonagames.feature.arizona.newyeargifts.adapters;

import android.graphics.Color;
import kotlin.Metadata;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a\u0014\u0010\u0003\u001a\u00020\u0004*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"SELECTED_BACKGROUND", "", "SELECTED_BORDER", "setGiftSelected", "", "Lru/mrlargha/commonui/utils/ui/CustomCardView;", "selected", "", "new-year-gifts"}, k = 2, mv = {2, 4, 0}, xi = 48)
public final class NewYearGiftsSimilarAdapterKt {
    private static final int SELECTED_BACKGROUND = Color.parseColor("#14FFFFFF");
    private static final int SELECTED_BORDER = Color.parseColor("#26FFFFFF");

    public static final void setGiftSelected(CustomCardView customCardView, boolean z) {
        customCardView.setBackground(z ? SELECTED_BACKGROUND : 0);
        customCardView.setBorder(z ? SELECTED_BORDER : 0);
    }
}

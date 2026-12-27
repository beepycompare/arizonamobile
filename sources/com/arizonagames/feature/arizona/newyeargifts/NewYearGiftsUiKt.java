package com.arizonagames.feature.arizona.newyeargifts;

import android.graphics.Color;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.collection.SieveCacheKt;
import androidx.core.graphics.ColorUtils;
import com.arizonagames.feature.arizona.newyeargifts.databinding.NewYearGiftsMoneyRowBinding;
import com.arizonagames.feature.arizona.newyeargifts.databinding.NewYearGiftsPrizeItemBinding;
import java.math.BigInteger;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import ru.mrlargha.commonui.utils.ItemsInfo;
import ru.mrlargha.commonui.utils.UtilsKt;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
@Metadata(d1 = {"\u0000r\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0017\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0002\u0010\b\u001a\u001d\u0010\t\u001a\u0004\u0018\u00010\u00012\b\u0010\n\u001a\u0004\u0018\u00010\u0001H\u0001b\u0002\b\f¢\u0006\u0002\u0010\u000b\u001a\"\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0000\u001a\u0016\u0010\u0015\u001a\u00020\u000e*\u00020\u00162\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0000\u001a\u001b\u0010\u0017\u001a\u00020\u000e*\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0002\u0010\u0018\u001a\u0012\u0010\u0019\u001a\u00020\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003H\u0000\u001a\u0012\u0010\u001b\u001a\u00020\u00012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003H\u0000\u001a\u0012\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003H\u0000\u001a\u0016\u0010\u001e\u001a\u00020\u000e*\u00020\u00122\b\u0010\u001f\u001a\u0004\u0018\u00010\u0003H\u0000\u001a\u001c\u0010\"\u001a\u00020\u000e*\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u001dH\u0000\u001a\u0014\u0010'\u001a\u00020\u000e*\u00020(2\u0006\u0010)\u001a\u00020*H\u0000\u001a\u0014\u0010-\u001a\u00020\u000e*\u00020.2\u0006\u0010/\u001a\u00020\u001dH\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010 \u001a\u00020!X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010+\u001a\u00020,X\u0082T¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"CARD_BACKGROUND", "", "ITEMS_ARCHIVE_FOLDER", "", "iconScope", "Lkotlinx/coroutines/CoroutineScope;", "newYearItemName", "itemId", "(Ljava/lang/Integer;)Ljava/lang/String;", "newYearGiftNameImage", "giftKind", "(Ljava/lang/Integer;)Ljava/lang/Integer;", "Landroidx/annotation/DrawableRes;", "bindGiftName", "", "image", "Landroid/widget/ImageView;", "text", "Landroid/widget/TextView;", "gift", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGift;", "bindGift", "Lcom/arizonagames/feature/arizona/newyeargifts/databinding/NewYearGiftsGiftTitleBinding;", "loadNewYearItemIcon", "(Landroid/widget/ImageView;Ljava/lang/Integer;)V", "formatDecimal", "value", "pluralQuantity", "isZero", "", "bindAmountBadge", "amount", "NO_BREAK_SPACE", "", "bindPrize", "Lcom/arizonagames/feature/arizona/newyeargifts/databinding/NewYearGiftsPrizeItemBinding;", "prize", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftPrize;", "showRarityLabel", "bindMoney", "Lcom/arizonagames/feature/arizona/newyeargifts/databinding/NewYearGiftsMoneyRowBinding;", "money", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsMoney;", "DISABLED_ALPHA", "", "setActionEnabled", "Landroid/view/View;", "enabled", "new-year-gifts"}, k = 2, mv = {2, 4, 0}, xi = 48)
public final class NewYearGiftsUiKt {
    private static final float DISABLED_ALPHA = 0.4f;
    private static final String ITEMS_ARCHIVE_FOLDER = "items";
    private static final char NO_BREAK_SPACE = 160;
    private static final int CARD_BACKGROUND = Color.parseColor("#1A1C22");
    private static final CoroutineScope iconScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain().getImmediate()));

    public static final String newYearItemName(Integer num) {
        Object obj;
        String str = null;
        if (num != null) {
            int intValue = num.intValue();
            Iterator<T> it = UtilsKt.getItemsName().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (((ItemsInfo) obj).getId() == intValue) {
                    break;
                }
            }
            ItemsInfo itemsInfo = (ItemsInfo) obj;
            if (itemsInfo != null) {
                str = itemsInfo.getName();
            }
        }
        return str == null ? "" : str;
    }

    public static final Integer newYearGiftNameImage(Integer num) {
        if (num != null && num.intValue() == 0) {
            return Integer.valueOf(R.drawable.new_year_gifts_name_sock);
        }
        if (num != null && num.intValue() == 1) {
            return Integer.valueOf(R.drawable.new_year_gifts_name_bag);
        }
        if (num != null && num.intValue() == 2) {
            return Integer.valueOf(R.drawable.new_year_gifts_name_bow_box);
        }
        if (num != null && num.intValue() == 3) {
            return Integer.valueOf(R.drawable.new_year_gifts_name_festive_box);
        }
        if (num != null && num.intValue() == 4) {
            return Integer.valueOf(R.drawable.new_year_gifts_name_chest);
        }
        if (num != null && num.intValue() == 5) {
            return Integer.valueOf(R.drawable.new_year_gifts_name_sack);
        }
        if (num != null && num.intValue() == 6) {
            return Integer.valueOf(R.drawable.new_year_gifts_name_wonder);
        }
        return null;
    }

    public static final void bindGiftName(ImageView image, TextView text, NewYearGift newYearGift) {
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(text, "text");
        Integer newYearGiftNameImage = newYearGiftNameImage(newYearGift != null ? Integer.valueOf(newYearGift.getGiftKind()) : null);
        String newYearItemName = newYearItemName(newYearGift != null ? newYearGift.getItemId() : null);
        image.setVisibility(newYearGiftNameImage != null ? 0 : 8);
        image.setImageResource(newYearGiftNameImage != null ? newYearGiftNameImage.intValue() : 0);
        String str = newYearItemName;
        image.setContentDescription(str);
        text.setVisibility(newYearGiftNameImage == null ? 0 : 8);
        text.setText(str);
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void bindGift(com.arizonagames.feature.arizona.newyeargifts.databinding.NewYearGiftsGiftTitleBinding r4, com.arizonagames.feature.arizona.newyeargifts.NewYearGift r5) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            android.widget.ImageView r0 = r4.ivName
            java.lang.String r1 = "ivName"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            android.widget.TextView r1 = r4.tvName
            java.lang.String r2 = "tvName"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            bindGiftName(r0, r1, r5)
            android.widget.TextView r5 = r4.tvName
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r2)
            android.view.View r5 = (android.view.View) r5
            int r5 = r5.getVisibility()
            r0 = 0
            if (r5 != 0) goto L37
            android.widget.TextView r5 = r4.tvName
            java.lang.CharSequence r5 = r5.getText()
            java.lang.String r1 = "getText(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r1)
            int r5 = r5.length()
            if (r5 <= 0) goto L37
            r5 = 1
            goto L38
        L37:
            r5 = r0
        L38:
            android.widget.ImageView r1 = r4.ivSparkleLeft
            java.lang.String r2 = "ivSparkleLeft"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            android.view.View r1 = (android.view.View) r1
            r2 = 8
            if (r5 == 0) goto L47
            r3 = r0
            goto L48
        L47:
            r3 = r2
        L48:
            r1.setVisibility(r3)
            android.widget.ImageView r4 = r4.ivSparkleRight
            java.lang.String r1 = "ivSparkleRight"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r1)
            android.view.View r4 = (android.view.View) r4
            if (r5 == 0) goto L57
            goto L58
        L57:
            r0 = r2
        L58:
            r4.setVisibility(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizonagames.feature.arizona.newyeargifts.NewYearGiftsUiKt.bindGift(com.arizonagames.feature.arizona.newyeargifts.databinding.NewYearGiftsGiftTitleBinding, com.arizonagames.feature.arizona.newyeargifts.NewYearGift):void");
    }

    public static final void loadNewYearItemIcon(ImageView imageView, Integer num) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setTag(num);
        imageView.setImageDrawable(null);
        if (num == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(iconScope, null, null, new NewYearGiftsUiKt$loadNewYearItemIcon$1(imageView, num, null), 3, null);
    }

    public static final String formatDecimal(String str) {
        String obj = str != null ? StringsKt.trim((CharSequence) str).toString() : null;
        if (obj == null) {
            obj = "";
        }
        String str2 = obj;
        if (str2.length() == 0) {
            return "0";
        }
        boolean startsWith$default = StringsKt.startsWith$default((CharSequence) str2, '-', false, 2, (Object) null);
        String removePrefix = StringsKt.removePrefix(obj, (CharSequence) "-");
        String str3 = removePrefix;
        if (str3.length() == 0) {
            return obj;
        }
        for (int i = 0; i < str3.length(); i++) {
            if (!Character.isDigit(str3.charAt(i))) {
                return obj;
            }
        }
        String trimStart = StringsKt.trimStart(removePrefix, '0');
        String obj2 = StringsKt.reversed((CharSequence) CollectionsKt.joinToString$default(StringsKt.chunked(StringsKt.reversed((CharSequence) (trimStart.length() != 0 ? trimStart : "0")).toString(), 3), " ", null, null, 0, null, null, 62, null)).toString();
        return startsWith$default ? "-" + obj2 : obj2;
    }

    public static final int pluralQuantity(String str) {
        String obj;
        BigInteger bigIntegerOrNull;
        if (str == null || (obj = StringsKt.trim((CharSequence) str).toString()) == null || (bigIntegerOrNull = StringsKt.toBigIntegerOrNull(obj)) == null) {
            return 0;
        }
        BigInteger valueOf = BigInteger.valueOf(0L);
        Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
        BigInteger valueOf2 = BigInteger.valueOf(SieveCacheKt.NodeLinkMask);
        Intrinsics.checkNotNullExpressionValue(valueOf2, "valueOf(...)");
        BigInteger bigInteger = (BigInteger) RangesKt.coerceIn(bigIntegerOrNull, valueOf, valueOf2);
        if (bigInteger != null) {
            return bigInteger.intValue();
        }
        return 0;
    }

    public static final boolean isZero(String str) {
        String obj;
        BigInteger bigIntegerOrNull;
        return ((str == null || (obj = StringsKt.trim((CharSequence) str).toString()) == null || (bigIntegerOrNull = StringsKt.toBigIntegerOrNull(obj)) == null) ? 0 : bigIntegerOrNull.signum()) == 0;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void bindAmountBadge(android.widget.TextView r8, java.lang.String r9) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            r0 = 1
            r1 = 0
            if (r9 == 0) goto L2d
            r2 = r9
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            java.lang.CharSequence r2 = kotlin.text.StringsKt.trim(r2)
            java.lang.String r2 = r2.toString()
            java.math.BigInteger r2 = kotlin.text.StringsKt.toBigIntegerOrNull(r2)
            if (r2 == 0) goto L2d
            r3 = 1
            java.math.BigInteger r3 = java.math.BigInteger.valueOf(r3)
            java.lang.String r4 = "valueOf(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r4)
            int r2 = r2.compareTo(r3)
            if (r2 <= 0) goto L2d
            r2 = r0
            goto L2e
        L2d:
            r2 = r1
        L2e:
            r3 = r8
            android.view.View r3 = (android.view.View) r3
            if (r2 == 0) goto L35
            r4 = r1
            goto L37
        L35:
            r4 = 8
        L37:
            r3.setVisibility(r4)
            if (r2 != 0) goto L3d
            return
        L3d:
            int r2 = androidx.core.widget.TextViewCompat.getAutoSizeTextType(r8)
            if (r2 != 0) goto L64
            android.content.res.Resources r2 = r8.getResources()
            int r3 = ru.mrlargha.commonui.R.dimen._3sdp
            int r2 = r2.getDimensionPixelSize(r3)
            float r3 = r8.getTextSize()
            int r3 = (int) r3
            android.content.res.Resources r4 = r8.getResources()
            int r5 = ru.mrlargha.commonui.R.dimen._3sdp
            int r4 = r4.getDimensionPixelSize(r5)
            int r4 = r4 + r0
            int r3 = kotlin.ranges.RangesKt.coerceAtLeast(r3, r4)
            androidx.core.widget.TextViewCompat.setAutoSizeTextTypeUniformWithConfiguration(r8, r2, r3, r0, r1)
        L64:
            android.content.Context r0 = r8.getContext()
            int r1 = com.arizonagames.feature.arizona.newyeargifts.R.string.new_year_gifts_count_badge
            java.lang.String r2 = formatDecimal(r9)
            r6 = 4
            r7 = 0
            r3 = 32
            r4 = 160(0xa0, float:2.24E-43)
            r5 = 0
            java.lang.String r9 = kotlin.text.StringsKt.replace$default(r2, r3, r4, r5, r6, r7)
            java.lang.Object[] r9 = new java.lang.Object[]{r9}
            java.lang.String r9 = r0.getString(r1, r9)
            java.lang.CharSequence r9 = (java.lang.CharSequence) r9
            r8.setText(r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizonagames.feature.arizona.newyeargifts.NewYearGiftsUiKt.bindAmountBadge(android.widget.TextView, java.lang.String):void");
    }

    public static final void bindPrize(NewYearGiftsPrizeItemBinding newYearGiftsPrizeItemBinding, NewYearGiftPrize prize, boolean z) {
        Intrinsics.checkNotNullParameter(newYearGiftsPrizeItemBinding, "<this>");
        Intrinsics.checkNotNullParameter(prize, "prize");
        int color = prize.getRarity().getColor();
        CustomCardView card = newYearGiftsPrizeItemBinding.card;
        Intrinsics.checkNotNullExpressionValue(card, "card");
        CustomCardView.setBackground$default(card, ColorUtils.setAlphaComponent(color, 92), CARD_BACKGROUND, null, null, 12, null);
        newYearGiftsPrizeItemBinding.card.setBorder(ColorUtils.setAlphaComponent(color, 179));
        newYearGiftsPrizeItemBinding.rarityBar.setBackground(color);
        ImageView ivPrize = newYearGiftsPrizeItemBinding.ivPrize;
        Intrinsics.checkNotNullExpressionValue(ivPrize, "ivPrize");
        loadNewYearItemIcon(ivPrize, prize.getItemId());
        newYearGiftsPrizeItemBinding.tvName.setText(newYearItemName(prize.getItemId()));
        TextView tvRarity = newYearGiftsPrizeItemBinding.tvRarity;
        Intrinsics.checkNotNullExpressionValue(tvRarity, "tvRarity");
        tvRarity.setVisibility(z && prize.getRarity().getLabel().length() > 0 ? 0 : 8);
        newYearGiftsPrizeItemBinding.tvRarity.setText(prize.getRarity().getLabel());
        newYearGiftsPrizeItemBinding.tvRarity.setTextColor(color);
        TextView tvCount = newYearGiftsPrizeItemBinding.tvCount;
        Intrinsics.checkNotNullExpressionValue(tvCount, "tvCount");
        bindAmountBadge(tvCount, prize.getAmount());
    }

    public static final void bindMoney(NewYearGiftsMoneyRowBinding newYearGiftsMoneyRowBinding, NewYearGiftsMoney money) {
        Intrinsics.checkNotNullParameter(newYearGiftsMoneyRowBinding, "<this>");
        Intrinsics.checkNotNullParameter(money, "money");
        newYearGiftsMoneyRowBinding.tvAz.setText(formatDecimal(money.getAzCoins()));
        newYearGiftsMoneyRowBinding.tvDollars.setText(formatDecimal(money.getMoney()));
        newYearGiftsMoneyRowBinding.tvNg.setText(formatDecimal(money.getNgCoins()));
    }

    public static final void setActionEnabled(View view, boolean z) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setEnabled(z);
        view.setAlpha(z ? 1.0f : 0.4f);
    }
}

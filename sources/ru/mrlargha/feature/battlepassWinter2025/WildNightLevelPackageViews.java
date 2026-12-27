package ru.mrlargha.feature.battlepassWinter2025;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0080\b\u0018\u0000 32\u00020\u0001:\u000223BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0002\u0010!J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0007HÆ\u0003J\t\u0010%\u001a\u00020\u0007HÆ\u0003J\t\u0010&\u001a\u00020\u0007HÆ\u0003J\t\u0010'\u001a\u00020\u0007HÆ\u0003J\t\u0010(\u001a\u00020\u0007HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0007HÆ\u0003Jc\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u0007HÆ\u0001J\u0014\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010/\u001a\u00020\u001fHÖ\u0081\u0004J\n\u00100\u001a\u000201HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u0011\u0010\r\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015¨\u00064"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/WildNightLevelPackageViews;", "", "root", "Landroid/view/View;", "icon", "Landroid/widget/ImageView;", "countText", "Landroid/widget/TextView;", "descriptionText", "priceText", "basePriceText", "discountText", "buyButton", "buyText", "<init>", "(Landroid/view/View;Landroid/widget/ImageView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/view/View;Landroid/widget/TextView;)V", "getRoot", "()Landroid/view/View;", "getIcon", "()Landroid/widget/ImageView;", "getCountText", "()Landroid/widget/TextView;", "getDescriptionText", "getPriceText", "getBasePriceText", "getDiscountText", "getBuyButton", "getBuyText", "bind", "", FirebaseAnalytics.Param.INDEX, "", "count", "(ILjava/lang/Integer;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "", "Tier", "Companion", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class WildNightLevelPackageViews {
    private static final Companion Companion = new Companion(null);
    private static final List<Tier> LEVEL_PACKAGE_TIERS = CollectionsKt.listOf((Object[]) new Tier[]{new Tier(R.string.wild_night_level_package_silver, R.drawable.wild_night_level_ticket_5, R.color.wild_night_text), new Tier(R.string.wild_night_level_package_gold, R.drawable.wild_night_level_ticket_10, R.color.wild_night_tier_gold), new Tier(R.string.wild_night_level_package_influential, R.drawable.wild_night_level_ticket_20, R.color.wild_night_tier_influential), new Tier(R.string.wild_night_level_package_legendary, R.drawable.wild_night_level_ticket_90, R.color.wild_night_tier_legendary)});
    private final TextView basePriceText;
    private final View buyButton;
    private final TextView buyText;
    private final TextView countText;
    private final TextView descriptionText;
    private final TextView discountText;
    private final ImageView icon;
    private final TextView priceText;
    private final View root;

    public static WildNightLevelPackageViews copy$default(WildNightLevelPackageViews wildNightLevelPackageViews, View view, ImageView imageView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, View view2, TextView textView6, int i, Object obj) {
        if ((i & 1) != 0) {
            view = wildNightLevelPackageViews.root;
        }
        if ((i & 2) != 0) {
            imageView = wildNightLevelPackageViews.icon;
        }
        if ((i & 4) != 0) {
            textView = wildNightLevelPackageViews.countText;
        }
        if ((i & 8) != 0) {
            textView2 = wildNightLevelPackageViews.descriptionText;
        }
        if ((i & 16) != 0) {
            textView3 = wildNightLevelPackageViews.priceText;
        }
        if ((i & 32) != 0) {
            textView4 = wildNightLevelPackageViews.basePriceText;
        }
        if ((i & 64) != 0) {
            textView5 = wildNightLevelPackageViews.discountText;
        }
        if ((i & 128) != 0) {
            view2 = wildNightLevelPackageViews.buyButton;
        }
        if ((i & 256) != 0) {
            textView6 = wildNightLevelPackageViews.buyText;
        }
        View view3 = view2;
        TextView textView7 = textView6;
        TextView textView8 = textView4;
        TextView textView9 = textView5;
        TextView textView10 = textView3;
        TextView textView11 = textView;
        return wildNightLevelPackageViews.copy(view, imageView, textView11, textView2, textView10, textView8, textView9, view3, textView7);
    }

    public final View component1() {
        return this.root;
    }

    public final ImageView component2() {
        return this.icon;
    }

    public final TextView component3() {
        return this.countText;
    }

    public final TextView component4() {
        return this.descriptionText;
    }

    public final TextView component5() {
        return this.priceText;
    }

    public final TextView component6() {
        return this.basePriceText;
    }

    public final TextView component7() {
        return this.discountText;
    }

    public final View component8() {
        return this.buyButton;
    }

    public final TextView component9() {
        return this.buyText;
    }

    public final WildNightLevelPackageViews copy(View root, ImageView icon, TextView countText, TextView descriptionText, TextView priceText, TextView basePriceText, TextView discountText, View buyButton, TextView buyText) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(countText, "countText");
        Intrinsics.checkNotNullParameter(descriptionText, "descriptionText");
        Intrinsics.checkNotNullParameter(priceText, "priceText");
        Intrinsics.checkNotNullParameter(basePriceText, "basePriceText");
        Intrinsics.checkNotNullParameter(discountText, "discountText");
        Intrinsics.checkNotNullParameter(buyButton, "buyButton");
        Intrinsics.checkNotNullParameter(buyText, "buyText");
        return new WildNightLevelPackageViews(root, icon, countText, descriptionText, priceText, basePriceText, discountText, buyButton, buyText);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof WildNightLevelPackageViews) {
            WildNightLevelPackageViews wildNightLevelPackageViews = (WildNightLevelPackageViews) obj;
            return Intrinsics.areEqual(this.root, wildNightLevelPackageViews.root) && Intrinsics.areEqual(this.icon, wildNightLevelPackageViews.icon) && Intrinsics.areEqual(this.countText, wildNightLevelPackageViews.countText) && Intrinsics.areEqual(this.descriptionText, wildNightLevelPackageViews.descriptionText) && Intrinsics.areEqual(this.priceText, wildNightLevelPackageViews.priceText) && Intrinsics.areEqual(this.basePriceText, wildNightLevelPackageViews.basePriceText) && Intrinsics.areEqual(this.discountText, wildNightLevelPackageViews.discountText) && Intrinsics.areEqual(this.buyButton, wildNightLevelPackageViews.buyButton) && Intrinsics.areEqual(this.buyText, wildNightLevelPackageViews.buyText);
        }
        return false;
    }

    public int hashCode() {
        return (((((((((((((((this.root.hashCode() * 31) + this.icon.hashCode()) * 31) + this.countText.hashCode()) * 31) + this.descriptionText.hashCode()) * 31) + this.priceText.hashCode()) * 31) + this.basePriceText.hashCode()) * 31) + this.discountText.hashCode()) * 31) + this.buyButton.hashCode()) * 31) + this.buyText.hashCode();
    }

    public String toString() {
        View view = this.root;
        ImageView imageView = this.icon;
        TextView textView = this.countText;
        TextView textView2 = this.descriptionText;
        TextView textView3 = this.priceText;
        TextView textView4 = this.basePriceText;
        TextView textView5 = this.discountText;
        View view2 = this.buyButton;
        return "WildNightLevelPackageViews(root=" + view + ", icon=" + imageView + ", countText=" + textView + ", descriptionText=" + textView2 + ", priceText=" + textView3 + ", basePriceText=" + textView4 + ", discountText=" + textView5 + ", buyButton=" + view2 + ", buyText=" + this.buyText + ")";
    }

    public WildNightLevelPackageViews(View root, ImageView icon, TextView countText, TextView descriptionText, TextView priceText, TextView basePriceText, TextView discountText, View buyButton, TextView buyText) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(countText, "countText");
        Intrinsics.checkNotNullParameter(descriptionText, "descriptionText");
        Intrinsics.checkNotNullParameter(priceText, "priceText");
        Intrinsics.checkNotNullParameter(basePriceText, "basePriceText");
        Intrinsics.checkNotNullParameter(discountText, "discountText");
        Intrinsics.checkNotNullParameter(buyButton, "buyButton");
        Intrinsics.checkNotNullParameter(buyText, "buyText");
        this.root = root;
        this.icon = icon;
        this.countText = countText;
        this.descriptionText = descriptionText;
        this.priceText = priceText;
        this.basePriceText = basePriceText;
        this.discountText = discountText;
        this.buyButton = buyButton;
        this.buyText = buyText;
    }

    public final View getRoot() {
        return this.root;
    }

    public final ImageView getIcon() {
        return this.icon;
    }

    public final TextView getCountText() {
        return this.countText;
    }

    public final TextView getDescriptionText() {
        return this.descriptionText;
    }

    public final TextView getPriceText() {
        return this.priceText;
    }

    public final TextView getBasePriceText() {
        return this.basePriceText;
    }

    public final TextView getDiscountText() {
        return this.discountText;
    }

    public final View getBuyButton() {
        return this.buyButton;
    }

    public final TextView getBuyText() {
        return this.buyText;
    }

    public final void bind(int i, Integer num) {
        String string;
        String string2;
        if (num == null || num.intValue() <= 0) {
            num = null;
        }
        Context context = this.root.getContext();
        if (num == null) {
            this.countText.setText("");
            this.descriptionText.setText("");
            this.icon.setVisibility(8);
            return;
        }
        Tier tier = (Tier) CollectionsKt.getOrNull(LEVEL_PACKAGE_TIERS, i);
        TextView textView = this.countText;
        if (tier != null) {
            string = context.getString(tier.getName());
        } else {
            string = context.getString(R.string.wild_night_option_levels, num);
        }
        textView.setText(string);
        TextView textView2 = this.descriptionText;
        if (num.intValue() >= 90) {
            string2 = context.getString(R.string.wild_night_level_package_open_all);
        } else {
            string2 = context.getString(R.string.wild_night_level_package_open, num);
        }
        textView2.setText(string2);
        this.icon.setVisibility(tier != null ? 0 : 8);
        if (tier != null) {
            this.icon.setImageResource(tier.getTicket());
        }
        this.countText.setTextColor(ContextCompat.getColor(context, tier != null ? tier.getColor() : R.color.wild_night_text));
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/WildNightLevelPackageViews$Tier;", "", "name", "", "ticket", "color", "<init>", "(III)V", "getName", "()I", "getTicket", "getColor", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Tier {
        private final int color;
        private final int name;
        private final int ticket;

        public Tier(int i, int i2, int i3) {
            this.name = i;
            this.ticket = i2;
            this.color = i3;
        }

        public final int getColor() {
            return this.color;
        }

        public final int getName() {
            return this.name;
        }

        public final int getTicket() {
            return this.ticket;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/WildNightLevelPackageViews$Companion;", "", "<init>", "()V", "LEVEL_PACKAGE_TIERS", "", "Lru/mrlargha/feature/battlepassWinter2025/WildNightLevelPackageViews$Tier;", "getLEVEL_PACKAGE_TIERS", "()Ljava/util/List;", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<Tier> getLEVEL_PACKAGE_TIERS() {
            return WildNightLevelPackageViews.LEVEL_PACKAGE_TIERS;
        }
    }
}

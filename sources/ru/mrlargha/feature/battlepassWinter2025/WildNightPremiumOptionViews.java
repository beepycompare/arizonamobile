package ru.mrlargha.feature.battlepassWinter2025;

import android.view.View;
import android.widget.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004J\n\u0010 \u001a\u00020!HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006\""}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/WildNightPremiumOptionViews;", "", "root", "Landroid/view/View;", "levelsText", "Landroid/widget/TextView;", "priceText", "basePriceText", "discountText", "lockView", "<init>", "(Landroid/view/View;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/view/View;)V", "getRoot", "()Landroid/view/View;", "getLevelsText", "()Landroid/widget/TextView;", "getPriceText", "getBasePriceText", "getDiscountText", "getLockView", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class WildNightPremiumOptionViews {
    private final TextView basePriceText;
    private final TextView discountText;
    private final TextView levelsText;
    private final View lockView;
    private final TextView priceText;
    private final View root;

    public static WildNightPremiumOptionViews copy$default(WildNightPremiumOptionViews wildNightPremiumOptionViews, View view, TextView textView, TextView textView2, TextView textView3, TextView textView4, View view2, int i, Object obj) {
        if ((i & 1) != 0) {
            view = wildNightPremiumOptionViews.root;
        }
        if ((i & 2) != 0) {
            textView = wildNightPremiumOptionViews.levelsText;
        }
        if ((i & 4) != 0) {
            textView2 = wildNightPremiumOptionViews.priceText;
        }
        if ((i & 8) != 0) {
            textView3 = wildNightPremiumOptionViews.basePriceText;
        }
        if ((i & 16) != 0) {
            textView4 = wildNightPremiumOptionViews.discountText;
        }
        if ((i & 32) != 0) {
            view2 = wildNightPremiumOptionViews.lockView;
        }
        TextView textView5 = textView4;
        View view3 = view2;
        return wildNightPremiumOptionViews.copy(view, textView, textView2, textView3, textView5, view3);
    }

    public final View component1() {
        return this.root;
    }

    public final TextView component2() {
        return this.levelsText;
    }

    public final TextView component3() {
        return this.priceText;
    }

    public final TextView component4() {
        return this.basePriceText;
    }

    public final TextView component5() {
        return this.discountText;
    }

    public final View component6() {
        return this.lockView;
    }

    public final WildNightPremiumOptionViews copy(View root, TextView levelsText, TextView priceText, TextView basePriceText, TextView discountText, View lockView) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(levelsText, "levelsText");
        Intrinsics.checkNotNullParameter(priceText, "priceText");
        Intrinsics.checkNotNullParameter(basePriceText, "basePriceText");
        Intrinsics.checkNotNullParameter(discountText, "discountText");
        Intrinsics.checkNotNullParameter(lockView, "lockView");
        return new WildNightPremiumOptionViews(root, levelsText, priceText, basePriceText, discountText, lockView);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof WildNightPremiumOptionViews) {
            WildNightPremiumOptionViews wildNightPremiumOptionViews = (WildNightPremiumOptionViews) obj;
            return Intrinsics.areEqual(this.root, wildNightPremiumOptionViews.root) && Intrinsics.areEqual(this.levelsText, wildNightPremiumOptionViews.levelsText) && Intrinsics.areEqual(this.priceText, wildNightPremiumOptionViews.priceText) && Intrinsics.areEqual(this.basePriceText, wildNightPremiumOptionViews.basePriceText) && Intrinsics.areEqual(this.discountText, wildNightPremiumOptionViews.discountText) && Intrinsics.areEqual(this.lockView, wildNightPremiumOptionViews.lockView);
        }
        return false;
    }

    public int hashCode() {
        return (((((((((this.root.hashCode() * 31) + this.levelsText.hashCode()) * 31) + this.priceText.hashCode()) * 31) + this.basePriceText.hashCode()) * 31) + this.discountText.hashCode()) * 31) + this.lockView.hashCode();
    }

    public String toString() {
        View view = this.root;
        TextView textView = this.levelsText;
        TextView textView2 = this.priceText;
        TextView textView3 = this.basePriceText;
        TextView textView4 = this.discountText;
        return "WildNightPremiumOptionViews(root=" + view + ", levelsText=" + textView + ", priceText=" + textView2 + ", basePriceText=" + textView3 + ", discountText=" + textView4 + ", lockView=" + this.lockView + ")";
    }

    public WildNightPremiumOptionViews(View root, TextView levelsText, TextView priceText, TextView basePriceText, TextView discountText, View lockView) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(levelsText, "levelsText");
        Intrinsics.checkNotNullParameter(priceText, "priceText");
        Intrinsics.checkNotNullParameter(basePriceText, "basePriceText");
        Intrinsics.checkNotNullParameter(discountText, "discountText");
        Intrinsics.checkNotNullParameter(lockView, "lockView");
        this.root = root;
        this.levelsText = levelsText;
        this.priceText = priceText;
        this.basePriceText = basePriceText;
        this.discountText = discountText;
        this.lockView = lockView;
    }

    public final View getRoot() {
        return this.root;
    }

    public final TextView getLevelsText() {
        return this.levelsText;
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

    public final View getLockView() {
        return this.lockView;
    }
}

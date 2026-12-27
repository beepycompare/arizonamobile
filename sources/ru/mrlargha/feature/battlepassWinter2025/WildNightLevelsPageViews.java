package ru.mrlargha.feature.battlepassWinter2025;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0007R\u0011\u0010\u0015\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012¨\u0006\u0017"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/WildNightLevelsPageViews;", "", "root", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "getRoot", "()Landroid/view/View;", "packageViews", "Lru/mrlargha/feature/battlepassWinter2025/WildNightLevelPackageViews;", TtmlNode.ATTR_ID, "", "", "getPackageViews", "()Ljava/util/List;", "cooldownText", "Landroid/widget/TextView;", "getCooldownText", "()Landroid/widget/TextView;", "premiumAction", "getPremiumAction", "premiumActionText", "getPremiumActionText", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class WildNightLevelsPageViews {
    private final TextView cooldownText;
    private final List<WildNightLevelPackageViews> packageViews;
    private final View premiumAction;
    private final TextView premiumActionText;
    private final View root;

    public WildNightLevelsPageViews(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        this.root = root;
        this.packageViews = CollectionsKt.listOf((Object[]) new WildNightLevelPackageViews[]{packageViews(R.id.wild_night_level_package_10), packageViews(R.id.wild_night_level_package_20), packageViews(R.id.wild_night_level_package_30), packageViews(R.id.wild_night_level_package_90)});
        View findViewById = root.findViewById(R.id.wild_night_levels_cooldown);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        this.cooldownText = (TextView) findViewById;
        View findViewById2 = root.findViewById(R.id.wild_night_levels_premium_action);
        Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
        this.premiumAction = findViewById2;
        View findViewById3 = root.findViewById(R.id.wild_night_levels_premium_action_text);
        Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
        this.premiumActionText = (TextView) findViewById3;
    }

    public final View getRoot() {
        return this.root;
    }

    private final WildNightLevelPackageViews packageViews(int i) {
        View findViewById = this.root.findViewById(i);
        Intrinsics.checkNotNull(findViewById);
        View findViewById2 = findViewById.findViewById(R.id.wild_night_level_package_icon);
        Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
        ImageView imageView = (ImageView) findViewById2;
        View findViewById3 = findViewById.findViewById(R.id.wild_night_level_package_count);
        Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
        TextView textView = (TextView) findViewById3;
        View findViewById4 = findViewById.findViewById(R.id.wild_night_level_package_description);
        Intrinsics.checkNotNullExpressionValue(findViewById4, "findViewById(...)");
        TextView textView2 = (TextView) findViewById4;
        View findViewById5 = findViewById.findViewById(R.id.wild_night_level_package_price);
        Intrinsics.checkNotNullExpressionValue(findViewById5, "findViewById(...)");
        TextView textView3 = (TextView) findViewById5;
        View findViewById6 = findViewById.findViewById(R.id.wild_night_level_package_base_price);
        Intrinsics.checkNotNullExpressionValue(findViewById6, "findViewById(...)");
        TextView textView4 = (TextView) findViewById6;
        View findViewById7 = findViewById.findViewById(R.id.wild_night_level_package_discount);
        Intrinsics.checkNotNullExpressionValue(findViewById7, "findViewById(...)");
        TextView textView5 = (TextView) findViewById7;
        View findViewById8 = findViewById.findViewById(R.id.wild_night_level_package_buy);
        Intrinsics.checkNotNullExpressionValue(findViewById8, "findViewById(...)");
        View findViewById9 = findViewById.findViewById(R.id.wild_night_level_package_buy_text);
        Intrinsics.checkNotNullExpressionValue(findViewById9, "findViewById(...)");
        return new WildNightLevelPackageViews(findViewById, imageView, textView, textView2, textView3, textView4, textView5, findViewById8, (TextView) findViewById9);
    }

    public final List<WildNightLevelPackageViews> getPackageViews() {
        return this.packageViews;
    }

    public final TextView getCooldownText() {
        return this.cooldownText;
    }

    public final View getPremiumAction() {
        return this.premiumAction;
    }

    public final TextView getPremiumActionText() {
        return this.premiumActionText;
    }
}

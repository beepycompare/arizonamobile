package ru.mrlargha.feature.battlepassWinter2025;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007R\u0011\u0010\u0014\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\u0016\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0007R\u0011\u0010\u0018\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u000fR\u0011\u0010\u001a\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u000f¨\u0006\u001c"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/WildNightModalViews;", "", "root", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "getRoot", "()Landroid/view/View;", "image", "Landroid/widget/ImageView;", "getImage", "()Landroid/widget/ImageView;", "title", "Landroid/widget/TextView;", "getTitle", "()Landroid/widget/TextView;", "info", "getInfo", "acceptButton", "getAcceptButton", "acceptText", "getAcceptText", "closeButton", "getCloseButton", "closeText", "getCloseText", "discountTimer", "getDiscountTimer", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class WildNightModalViews {
    private final View acceptButton;
    private final TextView acceptText;
    private final View closeButton;
    private final TextView closeText;
    private final TextView discountTimer;
    private final ImageView image;
    private final TextView info;
    private final View root;
    private final TextView title;

    public WildNightModalViews(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        this.root = root;
        View findViewById = root.findViewById(R.id.wild_night_modal_image);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        this.image = (ImageView) findViewById;
        View findViewById2 = root.findViewById(R.id.wild_night_modal_title);
        Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
        this.title = (TextView) findViewById2;
        View findViewById3 = root.findViewById(R.id.wild_night_modal_info);
        Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
        this.info = (TextView) findViewById3;
        View findViewById4 = root.findViewById(R.id.wild_night_modal_accept);
        Intrinsics.checkNotNullExpressionValue(findViewById4, "findViewById(...)");
        this.acceptButton = findViewById4;
        View findViewById5 = root.findViewById(R.id.wild_night_modal_accept_text);
        Intrinsics.checkNotNullExpressionValue(findViewById5, "findViewById(...)");
        this.acceptText = (TextView) findViewById5;
        View findViewById6 = root.findViewById(R.id.wild_night_modal_close);
        Intrinsics.checkNotNullExpressionValue(findViewById6, "findViewById(...)");
        this.closeButton = findViewById6;
        View findViewById7 = root.findViewById(R.id.wild_night_modal_close_text);
        Intrinsics.checkNotNullExpressionValue(findViewById7, "findViewById(...)");
        this.closeText = (TextView) findViewById7;
        View findViewById8 = root.findViewById(R.id.wild_night_modal_discount_timer);
        Intrinsics.checkNotNullExpressionValue(findViewById8, "findViewById(...)");
        this.discountTimer = (TextView) findViewById8;
    }

    public final View getRoot() {
        return this.root;
    }

    public final ImageView getImage() {
        return this.image;
    }

    public final TextView getTitle() {
        return this.title;
    }

    public final TextView getInfo() {
        return this.info;
    }

    public final View getAcceptButton() {
        return this.acceptButton;
    }

    public final TextView getAcceptText() {
        return this.acceptText;
    }

    public final View getCloseButton() {
        return this.closeButton;
    }

    public final TextView getCloseText() {
        return this.closeText;
    }

    public final TextView getDiscountTimer() {
        return this.discountTimer;
    }
}

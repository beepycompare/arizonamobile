package com.arizonagames.feature.minigames.atm;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000bHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J[\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010%\u001a\u00020&HÖ\u0081\u0004J\n\u0010'\u001a\u00020(HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010¨\u0006)"}, d2 = {"Lcom/arizonagames/feature/minigames/atm/SlotViews;", "", TtmlNode.RUBY_CONTAINER, "Landroid/view/View;", "tray", TtmlNode.TAG_BODY, "Landroid/widget/ImageView;", "selectedOverlay", "counterText", "Landroid/widget/TextView;", "bills", "", "errorHint", "<init>", "(Landroid/view/View;Landroid/view/View;Landroid/widget/ImageView;Landroid/view/View;Landroid/widget/TextView;Ljava/util/List;Landroid/view/View;)V", "getContainer", "()Landroid/view/View;", "getTray", "getBody", "()Landroid/widget/ImageView;", "getSelectedOverlay", "getCounterText", "()Landroid/widget/TextView;", "getBills", "()Ljava/util/List;", "getErrorHint", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "", "atm"}, k = 1, mv = {2, 4, 0}, xi = 48)
final class SlotViews {
    private final List<ImageView> bills;
    private final ImageView body;
    private final View container;
    private final TextView counterText;
    private final View errorHint;
    private final View selectedOverlay;
    private final View tray;

    public static SlotViews copy$default(SlotViews slotViews, View view, View view2, ImageView imageView, View view3, TextView textView, List list, View view4, int i, Object obj) {
        if ((i & 1) != 0) {
            view = slotViews.container;
        }
        if ((i & 2) != 0) {
            view2 = slotViews.tray;
        }
        if ((i & 4) != 0) {
            imageView = slotViews.body;
        }
        if ((i & 8) != 0) {
            view3 = slotViews.selectedOverlay;
        }
        if ((i & 16) != 0) {
            textView = slotViews.counterText;
        }
        List<ImageView> list2 = list;
        if ((i & 32) != 0) {
            list2 = slotViews.bills;
        }
        if ((i & 64) != 0) {
            view4 = slotViews.errorHint;
        }
        List list3 = list2;
        View view5 = view4;
        TextView textView2 = textView;
        ImageView imageView2 = imageView;
        return slotViews.copy(view, view2, imageView2, view3, textView2, list3, view5);
    }

    public final View component1() {
        return this.container;
    }

    public final View component2() {
        return this.tray;
    }

    public final ImageView component3() {
        return this.body;
    }

    public final View component4() {
        return this.selectedOverlay;
    }

    public final TextView component5() {
        return this.counterText;
    }

    public final List<ImageView> component6() {
        return this.bills;
    }

    public final View component7() {
        return this.errorHint;
    }

    public final SlotViews copy(View container, View tray, ImageView body, View view, TextView textView, List<? extends ImageView> bills, View view2) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(tray, "tray");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(bills, "bills");
        return new SlotViews(container, tray, body, view, textView, bills, view2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SlotViews) {
            SlotViews slotViews = (SlotViews) obj;
            return Intrinsics.areEqual(this.container, slotViews.container) && Intrinsics.areEqual(this.tray, slotViews.tray) && Intrinsics.areEqual(this.body, slotViews.body) && Intrinsics.areEqual(this.selectedOverlay, slotViews.selectedOverlay) && Intrinsics.areEqual(this.counterText, slotViews.counterText) && Intrinsics.areEqual(this.bills, slotViews.bills) && Intrinsics.areEqual(this.errorHint, slotViews.errorHint);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((((this.container.hashCode() * 31) + this.tray.hashCode()) * 31) + this.body.hashCode()) * 31;
        View view = this.selectedOverlay;
        int hashCode2 = (hashCode + (view == null ? 0 : view.hashCode())) * 31;
        TextView textView = this.counterText;
        int hashCode3 = (((hashCode2 + (textView == null ? 0 : textView.hashCode())) * 31) + this.bills.hashCode()) * 31;
        View view2 = this.errorHint;
        return hashCode3 + (view2 != null ? view2.hashCode() : 0);
    }

    public String toString() {
        View view = this.container;
        View view2 = this.tray;
        ImageView imageView = this.body;
        View view3 = this.selectedOverlay;
        TextView textView = this.counterText;
        List<ImageView> list = this.bills;
        return "SlotViews(container=" + view + ", tray=" + view2 + ", body=" + imageView + ", selectedOverlay=" + view3 + ", counterText=" + textView + ", bills=" + list + ", errorHint=" + this.errorHint + ")";
    }

    public SlotViews(View container, View tray, ImageView body, View view, TextView textView, List<? extends ImageView> bills, View view2) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(tray, "tray");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(bills, "bills");
        this.container = container;
        this.tray = tray;
        this.body = body;
        this.selectedOverlay = view;
        this.counterText = textView;
        this.bills = bills;
        this.errorHint = view2;
    }

    public SlotViews(View view, View view2, ImageView imageView, View view3, TextView textView, List list, View view4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(view, view2, imageView, view3, textView, list, (i & 64) != 0 ? null : view4);
    }

    public final View getContainer() {
        return this.container;
    }

    public final View getTray() {
        return this.tray;
    }

    public final ImageView getBody() {
        return this.body;
    }

    public final View getSelectedOverlay() {
        return this.selectedOverlay;
    }

    public final TextView getCounterText() {
        return this.counterText;
    }

    public final List<ImageView> getBills() {
        return this.bills;
    }

    public final View getErrorHint() {
        return this.errorHint;
    }
}

package ru.mrlargha.commonui.elements.binder;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.RecyclerView;
import com.miami.game.core.settings.SettingsMenuDefaults;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ru.mrlargha.commonui.R;
import ru.mrlargha.commonui.elements.binder.CommandBinder;
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0005R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u000e\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lru/mrlargha/commonui/elements/binder/BinderSlot;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "parent", "Landroid/view/ViewGroup;", "layout", "", "fillCell", "", "<init>", "(Landroid/view/ViewGroup;IZ)V", "button", "Landroid/view/View;", "getButton", "()Landroid/view/View;", "pin", "Landroid/widget/ImageButton;", "kotlin.jvm.PlatformType", "prefs", "Landroid/content/SharedPreferences;", "bindPin", "", "host", "Lru/mrlargha/commonui/elements/binder/CommandBinder$BinderListener;", TtmlNode.ATTR_ID, "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class BinderSlot extends RecyclerView.ViewHolder {
    private final View button;
    private final ImageButton pin;
    private final SharedPreferences prefs;

    public BinderSlot(ViewGroup parent, int i, boolean z) {
        super(LayoutInflater.from(parent.getContext()).inflate(R.layout.binder_slot, parent, false));
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.pin = (ImageButton) this.itemView.findViewById(R.id.binder_pin);
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.prefs = SettingsMenuDefaults.prefs(context);
        View view = this.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.LinearLayout");
        LinearLayout linearLayout = (LinearLayout) view;
        View inflate = LayoutInflater.from(parent.getContext()).inflate(i, (ViewGroup) linearLayout, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.button = inflate;
        if (z) {
            linearLayout.getLayoutParams().width = -1;
            ViewGroup.LayoutParams layoutParams = inflate.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            layoutParams2.width = 0;
            layoutParams2.weight = 1.0f;
        }
        linearLayout.addView(inflate, 0);
    }

    public final View getButton() {
        return this.button;
    }

    public final void bindPin(final CommandBinder.BinderListener host, final int i) {
        Intrinsics.checkNotNullParameter(host, "host");
        ImageButton pin = this.pin;
        Intrinsics.checkNotNullExpressionValue(pin, "pin");
        pin.setVisibility(this.prefs.getBoolean(SettingsMenuDefaults.KEY_SHOW_BINDS_ON_SCREEN, false) ? 0 : 8);
        ImageButton pin2 = this.pin;
        Intrinsics.checkNotNullExpressionValue(pin2, "pin");
        if (pin2.getVisibility() == 0) {
            boolean z = (host.b_getBinderPins() & (1 << i)) != 0;
            this.pin.setAlpha(z ? 1.0f : 0.65f);
            this.pin.setRotation(z ? 0.0f : 35.0f);
            this.pin.setColorFilter(z ? -7604808 : -1);
            ImageButton imageButton = this.pin;
            imageButton.setContentDescription(imageButton.getContext().getString(z ? R.string.binder_move : R.string.binder_pin));
            this.pin.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    CommandBinder.BinderListener.this.b_editBinder(i);
                }
            });
        }
    }
}

package ru.mrlargha.event.adapters;

import android.content.Context;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.miami.game.core.connection.resolver.FirebaseConfigHelper;
import com.squareup.picasso.Callback;
import com.squareup.picasso.Picasso;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import ru.mrlargha.commonui.utils.PicassoLoadSafeKt;
import ru.mrlargha.commonui.utils.UtilsKt;
import ru.mrlargha.event.UtilKt;
import ru.mrlargha.event.data.AwardItemData;
import ru.mrlargha.feature.event.R;
import ru.mrlargha.feature.event.databinding.EventAwardItemBinding;
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u001a\b\u0002\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\u0004\b\t\u0010\nJ&\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0013J$\u0010\u0014\u001a\u00020\b*\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0014\u0010\u0016\u001a\u00020\b*\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0013H\u0002R \u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lru/mrlargha/event/adapters/LevelItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "onClaimItem", "Lkotlin/Function2;", "", "", "", "<init>", "(Landroid/view/View;Lkotlin/jvm/functions/Function2;)V", "binding", "Lru/mrlargha/feature/event/databinding/EventAwardItemBinding;", "bind", "award", "Lru/mrlargha/event/data/AwardItemData;", "position", FirebaseAnalytics.Param.LEVEL, "levelProgress", "", "bindTrack", "pos", "fill", FirebaseAnalytics.Event.SHARE, "event"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class LevelItemViewHolder extends RecyclerView.ViewHolder {
    private final EventAwardItemBinding binding;
    private final Function2<Boolean, Integer, Unit> onClaimItem;

    public LevelItemViewHolder(View itemView, Function2<? super Boolean, ? super Integer, Unit> onClaimItem) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(onClaimItem, "onClaimItem");
        this.onClaimItem = onClaimItem;
        EventAwardItemBinding bind = EventAwardItemBinding.bind(itemView);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.binding = bind;
    }

    public LevelItemViewHolder(View view, Function2 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(view, (i & 2) != 0 ? new Function2() {
            @Override
            public final Object invoke(Object obj, Object obj2) {
                Unit unit;
                ((Boolean) obj).booleanValue();
                ((Integer) obj2).intValue();
                unit = Unit.INSTANCE;
                return unit;
            }
        } : function2);
    }

    public final void bind(final AwardItemData award, int i, int i2, float f) {
        int i3;
        Intrinsics.checkNotNullParameter(award, "award");
        final int i4 = i + 1;
        Context context = this.itemView.getContext();
        final EventAwardItemBinding eventAwardItemBinding = this.binding;
        bindTrack(eventAwardItemBinding, i4, i2, f);
        eventAwardItemBinding.itemLevelNameUsually.setText(award.getTitle());
        if (Intrinsics.areEqual(award.getSysName(), "-1")) {
            Picasso.get().cancelRequest(eventAwardItemBinding.itemLevelIcUsually);
            eventAwardItemBinding.itemLevelIcUsually.setImageDrawable(null);
        } else if (UtilsKt.isArizonaType()) {
            final String eventDonateImageUrl = UtilKt.eventDonateImageUrl(award.getSysName());
            Picasso picasso = Picasso.get();
            Intrinsics.checkNotNullExpressionValue(picasso, "get(...)");
            PicassoLoadSafeKt.loadSafe(picasso, eventDonateImageUrl).into(eventAwardItemBinding.itemLevelIcUsually, new Callback() {
                @Override
                public void onSuccess() {
                }

                @Override
                public void onError(Exception exc) {
                    Picasso picasso2 = Picasso.get();
                    Intrinsics.checkNotNullExpressionValue(picasso2, "get(...)");
                    PicassoLoadSafeKt.loadSafe(picasso2, StringsKt.removeSuffix(eventDonateImageUrl, (CharSequence) ".webp") + ".gif").into(eventAwardItemBinding.itemLevelIcUsually);
                }
            });
        } else {
            Picasso picasso2 = Picasso.get();
            Intrinsics.checkNotNullExpressionValue(picasso2, "get(...)");
            PicassoLoadSafeKt.loadSafe(picasso2, FirebaseConfigHelper.getProjectResourceUrl$default(FirebaseConfigHelper.INSTANCE, false, 1, null) + "/systems/battlepass/items/" + award.getSysName() + ".webp").into(eventAwardItemBinding.itemLevelIcUsually);
        }
        eventAwardItemBinding.locked.setVisibility(8);
        eventAwardItemBinding.received.setVisibility(8);
        eventAwardItemBinding.button.setVisibility(8);
        eventAwardItemBinding.button.setOnClickListener(null);
        if (award.isAvailable() && i4 <= i2) {
            eventAwardItemBinding.button.setVisibility(0);
            eventAwardItemBinding.button.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    LevelItemViewHolder.bind$lambda$0$0(EventAwardItemBinding.this, award, this, i4, view);
                }
            });
            i3 = R.drawable.event_award_bg_available;
        } else if (i4 <= i2) {
            eventAwardItemBinding.received.setVisibility(0);
            i3 = R.drawable.event_award_bg_received;
        } else if (i4 == i2 + 1) {
            i3 = R.drawable.event_award_bg_next;
        } else {
            eventAwardItemBinding.locked.setVisibility(0);
            i3 = R.drawable.event_award_bg_locked;
        }
        eventAwardItemBinding.itemLevelUsuallyContainerFull.setBackgroundResource(i3);
        eventAwardItemBinding.levelText.setTextColor(i4 <= i2 ? ContextCompat.getColor(context, R.color.event_button_text) : -1);
    }

    public static final void bind$lambda$0$0(EventAwardItemBinding eventAwardItemBinding, AwardItemData awardItemData, LevelItemViewHolder levelItemViewHolder, int i, View view) {
        eventAwardItemBinding.button.setVisibility(4);
        awardItemData.setWasClicked(true);
        levelItemViewHolder.onClaimItem.invoke(false, Integer.valueOf(i));
    }

    private final void bindTrack(EventAwardItemBinding eventAwardItemBinding, int i, int i2, float f) {
        float coerceIn;
        eventAwardItemBinding.levelText.setText(String.valueOf(i));
        eventAwardItemBinding.levelText.setBackgroundResource(i <= i2 ? R.drawable.event_level_square_on : R.drawable.event_level_square_off);
        float f2 = 0.0f;
        if (i <= i2) {
            coerceIn = 1.0f;
        } else {
            coerceIn = i == i2 + 1 ? RangesKt.coerceIn((f * 2.0f) - 1.0f, 0.0f, 1.0f) : 0.0f;
        }
        if (i < i2) {
            f2 = 1.0f;
        } else if (i == i2) {
            f2 = RangesKt.coerceIn(f * 2.0f, 0.0f, 1.0f);
        }
        View viewBeforeLevel = eventAwardItemBinding.viewBeforeLevel;
        Intrinsics.checkNotNullExpressionValue(viewBeforeLevel, "viewBeforeLevel");
        fill(viewBeforeLevel, coerceIn);
        View viewAfterLevel = eventAwardItemBinding.viewAfterLevel;
        Intrinsics.checkNotNullExpressionValue(viewAfterLevel, "viewAfterLevel");
        fill(viewAfterLevel, f2);
    }

    private final void fill(View view, float f) {
        view.setVisibility(f > 0.0f ? 0 : 4);
        view.setPivotX(0.0f);
        view.setScaleX(f);
    }
}

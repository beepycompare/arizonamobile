package ru.mrlargha.event.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.RecyclerView;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.RequestCreator;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import ru.mrlargha.commonui.utils.PicassoLoadSafeKt;
import ru.mrlargha.event.UtilKt;
import ru.mrlargha.event.data.EventReward;
import ru.mrlargha.event.data.TraderData;
import ru.mrlargha.feature.event.R;
import ru.mrlargha.feature.event.databinding.EventPriseItemEventBinding;
import ru.mrlargha.feature.event.databinding.EventTraderItemBinding;
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001fB5\u0012\u0018\u0010\u0003\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\t¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0018\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0013H\u0016J\b\u0010\u0017\u001a\u00020\u0013H\u0016J\u0014\u0010\u0018\u001a\u00020\u00072\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\u001aJ\u0006\u0010\u001b\u001a\u00020\u0007J\u0017\u0010\u001c\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u001d\u001a\u00020\u0013H\u0002¢\u0006\u0002\u0010\u001eR \u0010\u0003\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lru/mrlargha/event/adapters/TradersAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lru/mrlargha/event/adapters/TradersAdapter$TraderViewHolder;", "onRewardInfo", "Lkotlin/Function2;", "", "Landroid/view/View;", "", "onMarkClick", "Lkotlin/Function1;", "Lru/mrlargha/event/data/TraderData;", "<init>", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V", "itemsList", "", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "holder", "position", "getItemCount", "addAllItems", "items", "", "clearList", "traderArt", TtmlNode.ATTR_ID, "(I)Ljava/lang/Integer;", "TraderViewHolder", "event"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class TradersAdapter extends RecyclerView.Adapter<TraderViewHolder> {
    private final List<TraderData> itemsList;
    private final Function1<TraderData, Unit> onMarkClick;
    private final Function2<String, View, Unit> onRewardInfo;

    public TradersAdapter(Function2<? super String, ? super View, Unit> onRewardInfo, Function1<? super TraderData, Unit> onMarkClick) {
        Intrinsics.checkNotNullParameter(onRewardInfo, "onRewardInfo");
        Intrinsics.checkNotNullParameter(onMarkClick, "onMarkClick");
        this.onRewardInfo = onRewardInfo;
        this.onMarkClick = onMarkClick;
        this.itemsList = new ArrayList();
    }

    @Override
    public TraderViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        EventTraderItemBinding bind = EventTraderItemBinding.bind(LayoutInflater.from(parent.getContext()).inflate(R.layout.event_trader_item, parent, false));
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        return new TraderViewHolder(bind);
    }

    @Override
    public void onBindViewHolder(TraderViewHolder holder, int i) {
        String str;
        String string;
        Intrinsics.checkNotNullParameter(holder, "holder");
        final TraderData traderData = (TraderData) CollectionsKt.getOrNull(this.itemsList, i);
        if (traderData == null) {
            return;
        }
        Context context = holder.itemView.getContext();
        EventTraderItemBinding binding = holder.getBinding();
        TextView textView = binding.title;
        String title = traderData.getTitle();
        if (title == null) {
            title = "";
        }
        textView.setText(title);
        TextView textView2 = binding.description;
        String description = traderData.getDescription();
        textView2.setText(description != null ? description : "");
        Integer traderArt = traderArt(traderData.getId());
        Picasso picasso = Picasso.get();
        Intrinsics.checkNotNullExpressionValue(picasso, "get(...)");
        String img = traderData.getImg();
        RequestCreator loadSafe = PicassoLoadSafeKt.loadSafe(picasso, img != null ? UtilKt.eventDonateImageUrl(img) : null);
        if (traderArt != null) {
            loadSafe.placeholder(traderArt.intValue()).error(traderArt.intValue());
        }
        loadSafe.into(binding.art);
        int i2 = 0;
        for (Object obj : CollectionsKt.listOf((Object[]) new EventPriseItemEventBinding[]{binding.item1, binding.item2, binding.item3})) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            EventPriseItemEventBinding eventPriseItemEventBinding = (EventPriseItemEventBinding) obj;
            List<EventReward> rewards = traderData.getRewards();
            EventReward eventReward = rewards != null ? (EventReward) CollectionsKt.getOrNull(rewards, i2) : null;
            eventPriseItemEventBinding.getRoot().setVisibility(eventReward != null ? 0 : 4);
            if (eventReward != null) {
                LinearLayout root = eventPriseItemEventBinding.getRoot();
                Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
                LinearLayout linearLayout = root;
                FrameLayout bg = eventPriseItemEventBinding.bg;
                Intrinsics.checkNotNullExpressionValue(bg, "bg");
                View rarity = eventPriseItemEventBinding.rarity;
                Intrinsics.checkNotNullExpressionValue(rarity, "rarity");
                ImageView imagePrise = eventPriseItemEventBinding.imagePrise;
                Intrinsics.checkNotNullExpressionValue(imagePrise, "imagePrise");
                UtilKt.bindEventReward(linearLayout, bg, rarity, imagePrise, eventReward.getImg(), eventReward.getColor(), eventReward.getName(), this.onRewardInfo);
            }
            i2 = i3;
        }
        if (traderData.getAvailable() == 1) {
            binding.action.setBackground(ContextCompat.getColor(context, R.color.event_main));
            binding.actionText.setText(context.getString(R.string.event_trader_mark_on_map));
            binding.actionText.setTextColor(ContextCompat.getColor(context, R.color.event_tab_selected_text));
            binding.actionText.setTextSize(0, context.getResources().getDimension(ru.mrlargha.commonui.R.dimen._9sdp));
            binding.action.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    TradersAdapter.onBindViewHolder$lambda$0$1(TradersAdapter.this, traderData, view);
                }
            });
            return;
        }
        binding.action.setBackground(ContextCompat.getColor(context, R.color.event_tab_unselected));
        TextView textView3 = binding.actionText;
        Integer year = traderData.getYear();
        if (year == null || (string = context.getString(R.string.event_trader_unavailable_year, Integer.valueOf(year.intValue()))) == null) {
            String string2 = context.getString(R.string.event_trader_unavailable);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            str = string2;
        } else {
            str = string;
        }
        textView3.setText(str);
        binding.actionText.setTextColor(ContextCompat.getColor(context, R.color.event_button_disabled_text));
        binding.actionText.setTextSize(0, context.getResources().getDimension(ru.mrlargha.commonui.R.dimen._8sdp));
        binding.action.setOnClickListener(null);
    }

    public static final void onBindViewHolder$lambda$0$1(TradersAdapter tradersAdapter, TraderData traderData, View view) {
        tradersAdapter.onMarkClick.invoke(traderData);
    }

    @Override
    public int getItemCount() {
        return this.itemsList.size();
    }

    public final void addAllItems(List<TraderData> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.itemsList.clear();
        this.itemsList.addAll(items);
        notifyDataSetChanged();
    }

    public final void clearList() {
        this.itemsList.clear();
        notifyDataSetChanged();
    }

    private final Integer traderArt(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return null;
                }
                return Integer.valueOf(R.drawable.event_trader_frankenstein);
            }
            return Integer.valueOf(R.drawable.event_trader_enid);
        }
        return Integer.valueOf(R.drawable.event_trader_heisenberg);
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lru/mrlargha/event/adapters/TradersAdapter$TraderViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lru/mrlargha/feature/event/databinding/EventTraderItemBinding;", "<init>", "(Lru/mrlargha/feature/event/databinding/EventTraderItemBinding;)V", "getBinding", "()Lru/mrlargha/feature/event/databinding/EventTraderItemBinding;", "event"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class TraderViewHolder extends RecyclerView.ViewHolder {
        private final EventTraderItemBinding binding;

        public TraderViewHolder(EventTraderItemBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.binding = binding;
        }

        public final EventTraderItemBinding getBinding() {
            return this.binding;
        }
    }
}

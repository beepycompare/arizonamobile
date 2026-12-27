package ru.mrlargha.event.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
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
import ru.mrlargha.event.data.ActivityData;
import ru.mrlargha.event.data.EventReward;
import ru.mrlargha.feature.event.R;
import ru.mrlargha.feature.event.databinding.EventActivityItemBinding;
import ru.mrlargha.feature.event.databinding.EventActivityRewardItemBinding;
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001fB5\u0012\u0018\u0010\u0003\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\t¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0018\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0013H\u0016J\b\u0010\u0017\u001a\u00020\u0013H\u0016J\u0014\u0010\u0018\u001a\u00020\u00072\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\u001aJ\u0006\u0010\u001b\u001a\u00020\u0007J\u0017\u0010\u001c\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u001d\u001a\u00020\u0013H\u0002¢\u0006\u0002\u0010\u001eR \u0010\u0003\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lru/mrlargha/event/adapters/ActivitiesAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lru/mrlargha/event/adapters/ActivitiesAdapter$ActivityViewHolder;", "onRewardInfo", "Lkotlin/Function2;", "", "Landroid/view/View;", "", "onActionClick", "Lkotlin/Function1;", "Lru/mrlargha/event/data/ActivityData;", "<init>", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V", "itemsList", "", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "holder", "position", "getItemCount", "addAllItems", "items", "", "clearList", "activityScene", TtmlNode.ATTR_ID, "(I)Ljava/lang/Integer;", "ActivityViewHolder", "event"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ActivitiesAdapter extends RecyclerView.Adapter<ActivityViewHolder> {
    private final List<ActivityData> itemsList;
    private final Function1<ActivityData, Unit> onActionClick;
    private final Function2<String, View, Unit> onRewardInfo;

    public ActivitiesAdapter(Function2<? super String, ? super View, Unit> onRewardInfo, Function1<? super ActivityData, Unit> onActionClick) {
        Intrinsics.checkNotNullParameter(onRewardInfo, "onRewardInfo");
        Intrinsics.checkNotNullParameter(onActionClick, "onActionClick");
        this.onRewardInfo = onRewardInfo;
        this.onActionClick = onActionClick;
        this.itemsList = new ArrayList();
    }

    @Override
    public ActivityViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        EventActivityItemBinding bind = EventActivityItemBinding.bind(LayoutInflater.from(parent.getContext()).inflate(R.layout.event_activity_item, parent, false));
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        return new ActivityViewHolder(bind);
    }

    @Override
    public void onBindViewHolder(ActivityViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        final ActivityData activityData = (ActivityData) CollectionsKt.getOrNull(this.itemsList, i);
        if (activityData == null) {
            return;
        }
        EventActivityItemBinding binding = holder.getBinding();
        Integer activityScene = activityScene(activityData.getId());
        Picasso picasso = Picasso.get();
        Intrinsics.checkNotNullExpressionValue(picasso, "get(...)");
        String backgroundImg = activityData.getBackgroundImg();
        RequestCreator loadSafe = PicassoLoadSafeKt.loadSafe(picasso, backgroundImg != null ? UtilKt.eventDonateImageUrl(backgroundImg) : null);
        if (activityScene != null) {
            loadSafe.placeholder(activityScene.intValue()).error(activityScene.intValue());
        }
        loadSafe.into(binding.scene);
        TextView textView = binding.title;
        String title = activityData.getTitle();
        if (title == null) {
            title = "";
        }
        textView.setText(title);
        TextView textView2 = binding.description;
        String description = activityData.getDescription();
        if (description == null) {
            description = "";
        }
        textView2.setText(description);
        binding.playersContainer.setVisibility(activityData.getPlayers() != null ? 0 : 8);
        TextView textView3 = binding.players;
        Integer players = activityData.getPlayers();
        String valueOf = players != null ? String.valueOf(players.intValue()) : null;
        if (valueOf == null) {
            valueOf = "";
        }
        textView3.setText(valueOf);
        int i2 = 0;
        for (Object obj : CollectionsKt.listOf((Object[]) new EventActivityRewardItemBinding[]{binding.reward1, binding.reward2, binding.reward3})) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            EventActivityRewardItemBinding eventActivityRewardItemBinding = (EventActivityRewardItemBinding) obj;
            List<EventReward> rewards = activityData.getRewards();
            EventReward eventReward = rewards != null ? (EventReward) CollectionsKt.getOrNull(rewards, i2) : null;
            eventActivityRewardItemBinding.getRoot().setVisibility(eventReward != null ? 0 : 8);
            if (eventReward != null) {
                FrameLayout root = eventActivityRewardItemBinding.getRoot();
                Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
                FrameLayout frameLayout = root;
                FrameLayout bg = eventActivityRewardItemBinding.bg;
                Intrinsics.checkNotNullExpressionValue(bg, "bg");
                View rarity = eventActivityRewardItemBinding.rarity;
                Intrinsics.checkNotNullExpressionValue(rarity, "rarity");
                ImageView imagePrise = eventActivityRewardItemBinding.imagePrise;
                Intrinsics.checkNotNullExpressionValue(imagePrise, "imagePrise");
                UtilKt.bindEventReward(frameLayout, bg, rarity, imagePrise, eventReward.getImg(), eventReward.getColor(), eventReward.getName(), this.onRewardInfo);
            }
            i2 = i3;
        }
        TextView textView4 = binding.actionText;
        String startTime = activityData.getStartTime();
        textView4.setText(startTime != null ? startTime : "");
        binding.action.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                ActivitiesAdapter.onBindViewHolder$lambda$0$1(ActivitiesAdapter.this, activityData, view);
            }
        });
    }

    public static final void onBindViewHolder$lambda$0$1(ActivitiesAdapter activitiesAdapter, ActivityData activityData, View view) {
        activitiesAdapter.onActionClick.invoke(activityData);
    }

    @Override
    public int getItemCount() {
        return this.itemsList.size();
    }

    public final void addAllItems(List<ActivityData> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.itemsList.clear();
        this.itemsList.addAll(items);
        notifyDataSetChanged();
    }

    public final void clearList() {
        this.itemsList.clear();
        notifyDataSetChanged();
    }

    private final Integer activityScene(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return null;
                    }
                    return Integer.valueOf(R.drawable.event_scene_werewolf);
                }
                return Integer.valueOf(R.drawable.event_scene_rift);
            }
            return Integer.valueOf(R.drawable.event_scene_plague);
        }
        return Integer.valueOf(R.drawable.event_scene_ship);
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lru/mrlargha/event/adapters/ActivitiesAdapter$ActivityViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lru/mrlargha/feature/event/databinding/EventActivityItemBinding;", "<init>", "(Lru/mrlargha/feature/event/databinding/EventActivityItemBinding;)V", "getBinding", "()Lru/mrlargha/feature/event/databinding/EventActivityItemBinding;", "event"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class ActivityViewHolder extends RecyclerView.ViewHolder {
        private final EventActivityItemBinding binding;

        public ActivityViewHolder(EventActivityItemBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.binding = binding;
        }

        public final EventActivityItemBinding getBinding() {
            return this.binding;
        }
    }
}

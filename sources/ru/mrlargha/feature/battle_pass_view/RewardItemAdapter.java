package ru.mrlargha.feature.battle_pass_view;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.arizonagames.feature.minigames.fishinggame.FishingGameProtocol;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.miami.game.core.connection.resolver.FirebaseConfigHelper;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import ru.mrlargha.commonui.utils.UtilsKt;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
import ru.mrlargha.feature.battle_pass_view.databinding.ItemRewardBinding;
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u001f2\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0002\u001e\u001fB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u000bJ\u0010\u0010\u0012\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u000bJ\u000e\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\rJ\u001c\u0010\u0015\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\tH\u0016J\u001c\u0010\u0019\u001a\u00020\u00102\n\u0010\u001a\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u001b\u001a\u00020\tH\u0016J\u000e\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lru/mrlargha/feature/battle_pass_view/RewardItemAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lru/mrlargha/feature/battle_pass_view/RewardResponse;", "Lru/mrlargha/feature/battle_pass_view/RewardItemAdapter$RewardItemViewHolder;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "type", "", "arizonaPath", "", "usesDynamicContract", "", "rodinaPath", "setPath", "", "path", "setRodinaPath", "setDynamicContract", "enabled", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "holder", "position", "setType", "int", "RewardItemViewHolder", "Companion", "battle-pass-view"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class RewardItemAdapter extends ListAdapter<RewardResponse, RewardItemViewHolder> {
    private static final String DEFAULT_IMAGE_PATH = "systems/battle_pass_sound/image/";
    private static final String RODINA_DEFAULT_IMAGE_PATH = "systems/training/image/";
    private String arizonaPath;
    private final Context context;
    private String rodinaPath;
    private int type;
    private boolean usesDynamicContract;
    public static final Companion Companion = new Companion(null);
    private static final RewardItemAdapter$Companion$COMPARATOR$1 COMPARATOR = new DiffUtil.ItemCallback<RewardResponse>() {
        @Override
        public boolean areItemsTheSame(RewardResponse oldItem, RewardResponse newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return oldItem.getSysName() == newItem.getSysName();
        }

        @Override
        public boolean areContentsTheSame(RewardResponse oldItem, RewardResponse newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    };

    public RewardItemAdapter(Context context) {
        super(COMPARATOR);
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.arizonaPath = DEFAULT_IMAGE_PATH;
    }

    public final void setPath(String str) {
        String str2 = str;
        if (str2 == null || str2.length() == 0) {
            return;
        }
        this.arizonaPath = str;
    }

    public final void setRodinaPath(String str) {
        String obj;
        String str2 = null;
        if (str != null && (obj = StringsKt.trim((CharSequence) str).toString()) != null && obj.length() > 0) {
            str2 = obj;
        }
        this.rodinaPath = str2;
    }

    public final void setDynamicContract(boolean z) {
        if (this.usesDynamicContract != z) {
            this.arizonaPath = DEFAULT_IMAGE_PATH;
        }
        this.usesDynamicContract = z;
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lru/mrlargha/feature/battle_pass_view/RewardItemAdapter$RewardItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lru/mrlargha/feature/battle_pass_view/databinding/ItemRewardBinding;", "context", "Landroid/content/Context;", "<init>", "(Lru/mrlargha/feature/battle_pass_view/RewardItemAdapter;Lru/mrlargha/feature/battle_pass_view/databinding/ItemRewardBinding;Landroid/content/Context;)V", "bind", "", FishingGameProtocol.CATCH_TYPE_ITEM, "Lru/mrlargha/feature/battle_pass_view/RewardResponse;", "type", "", "battle-pass-view"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public final class RewardItemViewHolder extends RecyclerView.ViewHolder {
        private final ItemRewardBinding binding;
        private final Context context;
        final RewardItemAdapter this$0;

        public RewardItemViewHolder(RewardItemAdapter rewardItemAdapter, ItemRewardBinding binding, Context context) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            Intrinsics.checkNotNullParameter(context, "context");
            this.this$0 = rewardItemAdapter;
            this.binding = binding;
            this.context = context;
        }

        public final void bind(RewardResponse item, int i) {
            String projectResourceUrl$default;
            String str;
            String str2;
            String info;
            Intrinsics.checkNotNullParameter(item, "item");
            ItemRewardBinding itemRewardBinding = this.binding;
            RewardItemAdapter rewardItemAdapter = this.this$0;
            int color = ContextCompat.getColor(this.context, ru.mrlargha.feature.battlepassWinter2025.R.color.battlepass5);
            if (rewardItemAdapter.usesDynamicContract) {
                List<String> colors = item.getColors();
                if (colors == null) {
                    colors = CollectionsKt.emptyList();
                }
                ArrayList arrayList = new ArrayList();
                for (String str3 : colors) {
                    Integer backendColorOrNull = RewardItemAdapterKt.toBackendColorOrNull(str3);
                    if (backendColorOrNull != null) {
                        arrayList.add(backendColorOrNull);
                    }
                }
                ArrayList arrayList2 = arrayList;
                if (arrayList2.size() >= 2) {
                    CustomCardView cvReward = itemRewardBinding.cvReward;
                    Intrinsics.checkNotNullExpressionValue(cvReward, "cvReward");
                    CustomCardView.setBackground$default(cvReward, CollectionsKt.toIntArray(arrayList2), null, null, 6, null);
                } else if (arrayList2.size() == 1) {
                    itemRewardBinding.cvReward.setBackground(((Number) arrayList2.get(0)).intValue());
                } else {
                    itemRewardBinding.cvReward.setBackground(color);
                }
            } else if (i == 13) {
                if (UtilsKt.isArizonaType()) {
                    itemRewardBinding.cvReward.setBackground(Color.parseColor("#86E1FF"));
                } else {
                    itemRewardBinding.cvReward.setBackground(Color.parseColor("#567A97"));
                }
            } else {
                itemRewardBinding.cvReward.setBackground(color);
            }
            if (UtilsKt.isArizonaType()) {
                projectResourceUrl$default = FirebaseConfigHelper.INSTANCE.getProjectResourceUrl(false);
            } else {
                projectResourceUrl$default = FirebaseConfigHelper.getProjectResourceUrl$default(FirebaseConfigHelper.INSTANCE, false, 1, null);
            }
            if (rewardItemAdapter.usesDynamicContract) {
                str2 = projectResourceUrl$default + StringsKt.removePrefix(rewardItemAdapter.arizonaPath, (CharSequence) "/");
            } else if (UtilsKt.isArizonaType()) {
                str2 = projectResourceUrl$default + StringsKt.removePrefix(rewardItemAdapter.arizonaPath, (CharSequence) "/");
            } else {
                String str4 = rewardItemAdapter.rodinaPath;
                if (str4 == null || (str = StringsKt.removePrefix(str4, (CharSequence) "/")) == null) {
                    str = RewardItemAdapter.RODINA_DEFAULT_IMAGE_PATH;
                }
                str2 = projectResourceUrl$default + str;
            }
            TextView textView = itemRewardBinding.tvRewardDesc;
            String title = item.getTitle();
            if (title == null) {
                title = "";
            }
            textView.setText(title);
            Glide.with(this.context).load(str2 + item.getSysName() + ".webp").override(this.context.getResources().getDimensionPixelSize(ru.mrlargha.commonui.R.dimen._30sdp)).fitCenter().diskCacheStrategy(DiskCacheStrategy.ALL).into(itemRewardBinding.ivReward);
            if (rewardItemAdapter.usesDynamicContract) {
                info = item.getDescription();
            } else {
                info = UtilsKt.isArizonaType() ? item.getInfo() : item.getDescription();
            }
            this.binding.tvDopInfo.setText(info != null ? info : "");
            TextView tvDopInfo = this.binding.tvDopInfo;
            Intrinsics.checkNotNullExpressionValue(tvDopInfo, "tvDopInfo");
            String str5 = info;
            tvDopInfo.setVisibility(!(str5 == null || StringsKt.isBlank(str5)) ? 0 : 8);
            if (UtilsKt.isArizonaType() || rewardItemAdapter.usesDynamicContract) {
                return;
            }
            List<String> colors2 = item.getColors();
            if (colors2 == null) {
                colors2 = CollectionsKt.emptyList();
            }
            ArrayList arrayList3 = new ArrayList();
            for (String str6 : colors2) {
                Integer backendColorOrNull2 = RewardItemAdapterKt.toBackendColorOrNull(str6);
                if (backendColorOrNull2 != null) {
                    arrayList3.add(backendColorOrNull2);
                }
            }
            ArrayList arrayList4 = arrayList3;
            if (arrayList4.size() >= 2) {
                CustomCardView cvReward2 = itemRewardBinding.cvReward;
                Intrinsics.checkNotNullExpressionValue(cvReward2, "cvReward");
                CustomCardView.setBackground$default(cvReward2, CollectionsKt.toIntArray(arrayList4), 90, null, 4, null);
            } else if (arrayList4.size() == 1) {
                itemRewardBinding.cvReward.setBackground(((Number) arrayList4.get(0)).intValue());
            }
        }
    }

    @Override
    public RewardItemViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ItemRewardBinding inflate = ItemRewardBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new RewardItemViewHolder(this, inflate, this.context);
    }

    @Override
    public void onBindViewHolder(RewardItemViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        RewardResponse item = getItem(i);
        Intrinsics.checkNotNullExpressionValue(item, "getItem(...)");
        holder.bind(item, this.type);
    }

    public final void setType(int i) {
        this.type = i;
        notifyDataSetChanged();
    }

    @Metadata(d1 = {"\u0000\u001b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\b\u0003*\u0001\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\t¨\u0006\n"}, d2 = {"Lru/mrlargha/feature/battle_pass_view/RewardItemAdapter$Companion;", "", "<init>", "()V", "DEFAULT_IMAGE_PATH", "", "RODINA_DEFAULT_IMAGE_PATH", "COMPARATOR", "ru/mrlargha/feature/battle_pass_view/RewardItemAdapter$Companion$COMPARATOR$1", "Lru/mrlargha/feature/battle_pass_view/RewardItemAdapter$Companion$COMPARATOR$1;", "battle-pass-view"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

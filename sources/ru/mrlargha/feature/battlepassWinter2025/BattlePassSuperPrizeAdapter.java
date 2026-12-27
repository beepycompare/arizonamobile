package ru.mrlargha.feature.battlepassWinter2025;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
import ru.mrlargha.feature.battlepassWinter2025.BattlePassSuperPrizeAdapter;
import ru.mrlargha.feature.battlepassWinter2025.data.RodinaSuperPrizeData;
import ru.mrlargha.feature.battlepassWinter2025.databinding.WinterBattlepassPinkSuperPrizeItemBinding;
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000  2\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002\u001f BR\u0012!\u0010\u0003\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b\u0012\u0018\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\t0\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0014\u0010\u0015\u001a\u00020\t2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013J\b\u0010\u0016\u001a\u00020\u0005H\u0016J\u001c\u0010\u0017\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0005H\u0016J\u001c\u0010\u001b\u001a\u00020\t2\n\u0010\u001c\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u0005H\u0016J\u0014\u0010\u001e\u001a\u00020\t2\n\u0010\u001c\u001a\u00060\u0002R\u00020\u0000H\u0016R)\u0010\u0003\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\t0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/BattlePassSuperPrizeAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lru/mrlargha/feature/battlepassWinter2025/BattlePassSuperPrizeAdapter$Holder;", "onPrizeClick", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", TtmlNode.ATTR_ID, "", "onOpenRating", "Lkotlin/Function0;", "showHint", "Lkotlin/Function2;", "Landroid/view/View;", "", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;)V", "items", "", "Lru/mrlargha/feature/battlepassWinter2025/data/RodinaSuperPrizeData;", "setData", "getItemCount", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "holder", "position", "onViewRecycled", "Holder", "Companion", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class BattlePassSuperPrizeAdapter extends RecyclerView.Adapter<Holder> {
    private static final Companion Companion = new Companion(null);
    @Deprecated
    public static final int STATE_AVAILABLE = 2;
    @Deprecated
    public static final int STATE_LOCKED = 0;
    @Deprecated
    public static final int STATE_NEEDS_PREMIUM = 1;
    @Deprecated
    public static final int STATE_RATING = 4;
    @Deprecated
    public static final int STATE_RECEIVED = 3;
    private List<RodinaSuperPrizeData> items;
    private final Function0<Unit> onOpenRating;
    private final Function1<Integer, Unit> onPrizeClick;
    private final Function2<View, CharSequence, Unit> showHint;

    public BattlePassSuperPrizeAdapter(Function1<? super Integer, Unit> onPrizeClick, Function0<Unit> onOpenRating, Function2<? super View, ? super CharSequence, Unit> showHint) {
        Intrinsics.checkNotNullParameter(onPrizeClick, "onPrizeClick");
        Intrinsics.checkNotNullParameter(onOpenRating, "onOpenRating");
        Intrinsics.checkNotNullParameter(showHint, "showHint");
        this.onPrizeClick = onPrizeClick;
        this.onOpenRating = onOpenRating;
        this.showHint = showHint;
        this.items = CollectionsKt.emptyList();
    }

    public final void setData(List<RodinaSuperPrizeData> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.items = items;
        notifyDataSetChanged();
    }

    @Override
    public int getItemCount() {
        return this.items.size();
    }

    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        WinterBattlepassPinkSuperPrizeItemBinding inflate = WinterBattlepassPinkSuperPrizeItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new Holder(this, inflate);
    }

    @Override
    public void onBindViewHolder(Holder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind(this.items.get(i));
    }

    @Override
    public void onViewRecycled(Holder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.cancelImageLoading();
        super.onViewRecycled((BattlePassSuperPrizeAdapter) holder);
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0006\u0010\u0012\u001a\u00020\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/BattlePassSuperPrizeAdapter$Holder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lru/mrlargha/feature/battlepassWinter2025/databinding/WinterBattlepassPinkSuperPrizeItemBinding;", "<init>", "(Lru/mrlargha/feature/battlepassWinter2025/BattlePassSuperPrizeAdapter;Lru/mrlargha/feature/battlepassWinter2025/databinding/WinterBattlepassPinkSuperPrizeItemBinding;)V", "context", "Landroid/content/Context;", "kotlin.jvm.PlatformType", "loadImageJob", "Lkotlinx/coroutines/Job;", "bind", "", "prize", "Lru/mrlargha/feature/battlepassWinter2025/data/RodinaSuperPrizeData;", "loadIcon", "itemId", "", "cancelImageLoading", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public final class Holder extends RecyclerView.ViewHolder {
        private final WinterBattlepassPinkSuperPrizeItemBinding binding;
        private final Context context;
        private Job loadImageJob;
        final BattlePassSuperPrizeAdapter this$0;

        public Holder(BattlePassSuperPrizeAdapter battlePassSuperPrizeAdapter, WinterBattlepassPinkSuperPrizeItemBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = battlePassSuperPrizeAdapter;
            this.binding = binding;
            this.context = binding.getRoot().getContext();
        }

        public final void bind(final RodinaSuperPrizeData prize) {
            Intrinsics.checkNotNullParameter(prize, "prize");
            WinterBattlepassPinkSuperPrizeItemBinding winterBattlepassPinkSuperPrizeItemBinding = this.binding;
            final BattlePassSuperPrizeAdapter battlePassSuperPrizeAdapter = this.this$0;
            cancelImageLoading();
            Integer state = prize.getState();
            int intValue = state != null ? state.intValue() : 0;
            final boolean z = intValue == 4;
            TextView textView = winterBattlepassPinkSuperPrizeItemBinding.superPrizeLabel;
            String label = prize.getLabel();
            if (label == null) {
                label = "";
            }
            textView.setText(label);
            TextView textView2 = winterBattlepassPinkSuperPrizeItemBinding.superPrizeName;
            String title = prize.getTitle();
            if (title == null) {
                title = "";
            }
            textView2.setText(title);
            Integer itemId = prize.getItemId();
            if (itemId == null || itemId.intValue() <= 0) {
                itemId = null;
            }
            TextView superPrizeQuestion = winterBattlepassPinkSuperPrizeItemBinding.superPrizeQuestion;
            Intrinsics.checkNotNullExpressionValue(superPrizeQuestion, "superPrizeQuestion");
            superPrizeQuestion.setVisibility(z && itemId == null ? 0 : 8);
            winterBattlepassPinkSuperPrizeItemBinding.superPrizeIcon.setImageDrawable(null);
            ImageView superPrizeIcon = winterBattlepassPinkSuperPrizeItemBinding.superPrizeIcon;
            Intrinsics.checkNotNullExpressionValue(superPrizeIcon, "superPrizeIcon");
            superPrizeIcon.setVisibility(itemId == null ? 4 : 0);
            if (itemId != null) {
                loadIcon(itemId.intValue());
            }
            Integer value = prize.getValue();
            int intValue2 = value != null ? value.intValue() : 0;
            CustomCardView superPrizeCountContainer = winterBattlepassPinkSuperPrizeItemBinding.superPrizeCountContainer;
            Intrinsics.checkNotNullExpressionValue(superPrizeCountContainer, "superPrizeCountContainer");
            superPrizeCountContainer.setVisibility(intValue2 > 0 && itemId != null ? 0 : 8);
            winterBattlepassPinkSuperPrizeItemBinding.superPrizeCount.setText(this.context.getString(R.string.battlepass_super_prize_count, Integer.valueOf(intValue2)));
            String description = prize.getDescription();
            final String str = description != null ? description : "";
            ImageView superPrizeInfo = winterBattlepassPinkSuperPrizeItemBinding.superPrizeInfo;
            Intrinsics.checkNotNullExpressionValue(superPrizeInfo, "superPrizeInfo");
            superPrizeInfo.setVisibility(!StringsKt.isBlank(str) ? 0 : 8);
            winterBattlepassPinkSuperPrizeItemBinding.superPrizeInfo.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    BattlePassSuperPrizeAdapter.Holder.bind$lambda$0$1(BattlePassSuperPrizeAdapter.this, str, view);
                }
            });
            View.OnClickListener onClickListener = new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    BattlePassSuperPrizeAdapter.Holder.bind$lambda$0$2(z, battlePassSuperPrizeAdapter, prize, view);
                }
            };
            winterBattlepassPinkSuperPrizeItemBinding.superPrizeCard.setOnClickListener(onClickListener);
            winterBattlepassPinkSuperPrizeItemBinding.superPrizeAction.setOnClickListener(onClickListener);
            CustomCardView superPrizeAction = winterBattlepassPinkSuperPrizeItemBinding.superPrizeAction;
            Intrinsics.checkNotNullExpressionValue(superPrizeAction, "superPrizeAction");
            superPrizeAction.setVisibility(intValue == 1 || intValue == 2 ? 0 : 8);
            winterBattlepassPinkSuperPrizeItemBinding.superPrizeActionText.setText(intValue == 2 ? R.string.battlepass_claim : R.string.battlepass_super_prize_buy_premium);
            LinearLayout superPrizeReceived = winterBattlepassPinkSuperPrizeItemBinding.superPrizeReceived;
            Intrinsics.checkNotNullExpressionValue(superPrizeReceived, "superPrizeReceived");
            superPrizeReceived.setVisibility(intValue == 3 ? 0 : 8);
            ImageView superPrizeLock = winterBattlepassPinkSuperPrizeItemBinding.superPrizeLock;
            Intrinsics.checkNotNullExpressionValue(superPrizeLock, "superPrizeLock");
            superPrizeLock.setVisibility(intValue == 0 ? 0 : 8);
        }

        public static final void bind$lambda$0$1(BattlePassSuperPrizeAdapter battlePassSuperPrizeAdapter, String str, View view) {
            Function2 function2 = battlePassSuperPrizeAdapter.showHint;
            Intrinsics.checkNotNull(view);
            function2.invoke(view, str);
        }

        public static final void bind$lambda$0$2(boolean z, BattlePassSuperPrizeAdapter battlePassSuperPrizeAdapter, RodinaSuperPrizeData rodinaSuperPrizeData, View view) {
            if (z) {
                battlePassSuperPrizeAdapter.onOpenRating.invoke();
                return;
            }
            Integer id = rodinaSuperPrizeData.getId();
            if (id != null) {
                battlePassSuperPrizeAdapter.onPrizeClick.invoke(id);
            }
        }

        private final void loadIcon(int i) {
            Job launch$default;
            launch$default = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new BattlePassSuperPrizeAdapter$Holder$loadIcon$1(i, this, null), 3, null);
            this.loadImageJob = launch$default;
        }

        public final void cancelImageLoading() {
            Job job = this.loadImageJob;
            if (job != null) {
                Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.loadImageJob = null;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/BattlePassSuperPrizeAdapter$Companion;", "", "<init>", "()V", "STATE_LOCKED", "", "STATE_NEEDS_PREMIUM", "STATE_AVAILABLE", "STATE_RECEIVED", "STATE_RATING", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

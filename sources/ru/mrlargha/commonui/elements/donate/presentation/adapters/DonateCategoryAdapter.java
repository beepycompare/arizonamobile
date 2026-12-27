package ru.mrlargha.commonui.elements.donate.presentation.adapters;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import ru.mrlargha.commonui.R;
import ru.mrlargha.commonui.databinding.DonateAuctionChipBinding;
import ru.mrlargha.commonui.databinding.DonateCategoryItemBinding;
import ru.mrlargha.commonui.elements.donate.presentation.adapters.DonateCategoryAdapter;
import ru.mrlargha.commonui.elements.donate.presentation.models.DonateAuctionCategory;
import ru.mrlargha.commonui.elements.donate.presentation.models.DonateCategoryModelUi;
import ru.mrlargha.commonui.elements.donate.presentation.models.GridTemplateType;
import ru.mrlargha.commonui.elements.donate.utils.DonateAuctionChipStyle;
import ru.mrlargha.commonui.elements.donate.utils.DonateAuctionPulse;
import ru.mrlargha.commonui.elements.donate.utils.DonateAuctionUtilsKt;
import ru.mrlargha.commonui.elements.donate.utils.DonateUtilsKt;
import ru.mrlargha.commonui.utils.emoji.ChatEmoji;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u0000 )2\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0002()B*\u0012!\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010\u0018\u001a\u00020\tJ\u0006\u0010\u0019\u001a\u00020\tJ\u000e\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u000fJ\u001c\u0010\u001c\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u000fH\u0016J\u001c\u0010 \u001a\u00020\t2\n\u0010!\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\"\u001a\u00020\u000fH\u0016J*\u0010 \u001a\u00020\t2\n\u0010!\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\"\u001a\u00020\u000f2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020%0$H\u0016J\u0010\u0010&\u001a\u00020\t2\b\u0010'\u001a\u0004\u0018\u00010\u0015R,\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lru/mrlargha/commonui/elements/donate/presentation/adapters/DonateCategoryAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lru/mrlargha/commonui/elements/donate/presentation/models/DonateCategoryModelUi;", "Lru/mrlargha/commonui/elements/donate/presentation/adapters/DonateCategoryAdapter$DonateCategoryViewHolder;", "onClick", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", CommonUrlParts.MODEL, "", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "getOnClick", "()Lkotlin/jvm/functions/Function1;", "selectItemPosition", "", "selectedCategoryId", "Ljava/lang/Integer;", "isRateCategory", "", "auctionCategory", "Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionCategory;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "rateCategory", "refreshSelectItem", "selectItemById", TtmlNode.ATTR_ID, "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "holder", "position", "payloads", "", "", "setAuctionCategory", "category", "DonateCategoryViewHolder", "Companion", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class DonateCategoryAdapter extends ListAdapter<DonateCategoryModelUi, DonateCategoryViewHolder> {
    private static final float BADGE_PULSE_ALPHA = 0.55f;
    private static final long BADGE_PULSE_HALF_PERIOD_MS = 900;
    private static final String PAYLOAD_AUCTION_BADGE = "auction_badge";
    private static final long SELECT_ANIMATION_DURATION = 500;
    private DonateAuctionCategory auctionCategory;
    private boolean isRateCategory;
    private final Function1<DonateCategoryModelUi, Unit> onClick;
    private final CoroutineScope scope;
    private int selectItemPosition;
    private Integer selectedCategoryId;
    public static final Companion Companion = new Companion(null);
    private static final DonateCategoryAdapter$Companion$diffUtilCallback$1 diffUtilCallback = new DiffUtil.ItemCallback<DonateCategoryModelUi>() {
        @Override
        public boolean areItemsTheSame(DonateCategoryModelUi oldItem, DonateCategoryModelUi newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }

        @Override
        public boolean areContentsTheSame(DonateCategoryModelUi oldItem, DonateCategoryModelUi newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return oldItem.getId() == newItem.getId();
        }
    };

    public final Function1<DonateCategoryModelUi, Unit> getOnClick() {
        return this.onClick;
    }

    @Override
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List list) {
        onBindViewHolder((DonateCategoryViewHolder) viewHolder, i, (List<Object>) list);
    }

    public DonateCategoryAdapter(Function1<? super DonateCategoryModelUi, Unit> onClick) {
        super(diffUtilCallback);
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.onClick = onClick;
        this.scope = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain());
    }

    public final void rateCategory() {
        this.isRateCategory = true;
    }

    public final void refreshSelectItem() {
        this.selectItemPosition = 0;
        this.selectedCategoryId = null;
        this.isRateCategory = false;
    }

    public final boolean selectItemById(int i) {
        List<DonateCategoryModelUi> currentList = getCurrentList();
        Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
        Iterator<DonateCategoryModelUi> it = currentList.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            }
            int id = it.next().getId();
            Integer num = this.selectedCategoryId;
            if (num != null && id == num.intValue()) {
                break;
            }
            i2++;
        }
        List<DonateCategoryModelUi> currentList2 = getCurrentList();
        Intrinsics.checkNotNullExpressionValue(currentList2, "getCurrentList(...)");
        Iterator<DonateCategoryModelUi> it2 = currentList2.iterator();
        int i3 = 0;
        while (true) {
            if (!it2.hasNext()) {
                i3 = -1;
                break;
            } else if (it2.next().getId() == i) {
                break;
            } else {
                i3++;
            }
        }
        this.selectedCategoryId = Integer.valueOf(i);
        if (i3 != -1) {
            this.selectItemPosition = i3;
        }
        if (i2 != -1) {
            notifyItemChanged(i2);
        }
        if (i3 != -1) {
            notifyItemChanged(i3);
        }
        return i3 != -1;
    }

    @Override
    public DonateCategoryViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        DonateCategoryItemBinding inflate = DonateCategoryItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new DonateCategoryViewHolder(this, inflate);
    }

    @Override
    public void onBindViewHolder(DonateCategoryViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        DonateCategoryModelUi donateCategoryModelUi = getCurrentList().get(i);
        Intrinsics.checkNotNullExpressionValue(donateCategoryModelUi, "get(...)");
        holder.onBind(donateCategoryModelUi, i);
    }

    public void onBindViewHolder(DonateCategoryViewHolder holder, int i, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            super.onBindViewHolder((DonateCategoryAdapter) holder, i, payloads);
            return;
        }
        List<Object> list = payloads;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (Object obj : list) {
                if (!Intrinsics.areEqual(obj, PAYLOAD_AUCTION_BADGE)) {
                    super.onBindViewHolder((DonateCategoryAdapter) holder, i, payloads);
                    return;
                }
            }
        }
        DonateCategoryModelUi donateCategoryModelUi = getCurrentList().get(i);
        Intrinsics.checkNotNullExpressionValue(donateCategoryModelUi, "get(...)");
        holder.bindAuctionBadge(donateCategoryModelUi);
    }

    public final void setAuctionCategory(DonateAuctionCategory donateAuctionCategory) {
        this.auctionCategory = donateAuctionCategory;
        List<DonateCategoryModelUi> currentList = getCurrentList();
        Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
        int i = 0;
        for (Object obj : currentList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            if (((DonateCategoryModelUi) obj).m11936getGridTemplateType() == GridTemplateType.AUCTION) {
                notifyItemChanged(i, PAYLOAD_AUCTION_BADGE);
            }
            i = i2;
        }
    }

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u0018\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002J\u0018\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0016\u0010\u0016\u001a\u00020\u000b2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0002J\u0010\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u0019H\u0002J\b\u0010\u001d\u001a\u00020\u000bH\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lru/mrlargha/commonui/elements/donate/presentation/adapters/DonateCategoryAdapter$DonateCategoryViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lru/mrlargha/commonui/databinding/DonateCategoryItemBinding;", "<init>", "(Lru/mrlargha/commonui/elements/donate/presentation/adapters/DonateCategoryAdapter;Lru/mrlargha/commonui/databinding/DonateCategoryItemBinding;)V", "getBinding", "()Lru/mrlargha/commonui/databinding/DonateCategoryItemBinding;", "badgePulse", "Lru/mrlargha/commonui/elements/donate/utils/DonateAuctionPulse;", "onBind", "", CommonUrlParts.MODEL, "Lru/mrlargha/commonui/elements/donate/presentation/models/DonateCategoryModelUi;", "position", "", "bindAuctionBadge", "initItem", "isStartAnimation", "checkSelectItem", "isSelectedItem", "", "setBorders", "transfusionColorList", "", "", "setupListeners", "setSelectItem", "color", "setDefaultItem", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public final class DonateCategoryViewHolder extends RecyclerView.ViewHolder {
        private final DonateAuctionPulse badgePulse;
        private final DonateCategoryItemBinding binding;
        final DonateCategoryAdapter this$0;

        public DonateCategoryViewHolder(DonateCategoryAdapter donateCategoryAdapter, DonateCategoryItemBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = donateCategoryAdapter;
            this.binding = binding;
            CustomCardView root = binding.auctionBadge.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            this.badgePulse = new DonateAuctionPulse(root, 0.55f, 1.0f, 900L);
        }

        public final DonateCategoryItemBinding getBinding() {
            return this.binding;
        }

        public final void onBind(DonateCategoryModelUi model, int i) {
            Intrinsics.checkNotNullParameter(model, "model");
            initItem(model, i);
            setupListeners(i);
        }

        public final void bindAuctionBadge(DonateCategoryModelUi model) {
            Intrinsics.checkNotNullParameter(model, "model");
            DonateCategoryItemBinding donateCategoryItemBinding = this.binding;
            DonateAuctionCategory donateAuctionCategory = this.this$0.auctionCategory;
            boolean z = true;
            boolean z2 = model.m11936getGridTemplateType() == GridTemplateType.AUCTION && donateAuctionCategory != null && (donateAuctionCategory.getLive() || donateAuctionCategory.getStartUnix() > 0);
            CustomCardView root = donateCategoryItemBinding.auctionBadge.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            root.setVisibility(z2 ? 0 : 8);
            this.badgePulse.setRunning(z2 && donateAuctionCategory != null && donateAuctionCategory.getLive());
            ImageView ivNewIc = donateCategoryItemBinding.ivNewIc;
            Intrinsics.checkNotNullExpressionValue(ivNewIc, "ivNewIc");
            ImageView imageView = ivNewIc;
            if (!model.isNew() || z2) {
                z = false;
            }
            imageView.setVisibility(z ? 0 : 8);
            if (!z2 || donateAuctionCategory == null) {
                return;
            }
            if (donateAuctionCategory.getLive()) {
                DonateAuctionChipBinding auctionBadge = donateCategoryItemBinding.auctionBadge;
                Intrinsics.checkNotNullExpressionValue(auctionBadge, "auctionBadge");
                DonateAuctionChipStyle donateAuctionChipStyle = DonateAuctionChipStyle.LIVE;
                String string = donateCategoryItemBinding.getRoot().getContext().getString(R.string.donate_auction_status_live);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                DonateAuctionUtilsKt.applyStyle(auctionBadge, donateAuctionChipStyle, string);
                return;
            }
            DonateAuctionChipBinding auctionBadge2 = donateCategoryItemBinding.auctionBadge;
            Intrinsics.checkNotNullExpressionValue(auctionBadge2, "auctionBadge");
            DonateAuctionChipStyle donateAuctionChipStyle2 = DonateAuctionChipStyle.TIMER_RED;
            Context context = donateCategoryItemBinding.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            DonateAuctionUtilsKt.applyStyle(auctionBadge2, donateAuctionChipStyle2, DonateAuctionUtilsKt.formatAuctionStartCountdown(context, DonateAuctionUtilsKt.auctionRemainingMs(donateAuctionCategory.getStartUnix(), donateAuctionCategory.getServerOffsetMs())));
        }

        private final void initItem(DonateCategoryModelUi donateCategoryModelUi, int i) {
            DonateCategoryItemBinding donateCategoryItemBinding = this.binding;
            donateCategoryItemBinding.tvCategoryTitle.setText(ChatEmoji.toSpannable$default(ChatEmoji.INSTANCE, donateCategoryModelUi.getTitle(), 0.0f, null, 3, null));
            bindAuctionBadge(donateCategoryModelUi);
            if (donateCategoryModelUi.m11936getGridTemplateType() == GridTemplateType.AUCTION) {
                donateCategoryItemBinding.ivItem.setImageResource(R.drawable.donate_auction_gavel);
            } else {
                ImageView ivItem = donateCategoryItemBinding.ivItem;
                Intrinsics.checkNotNullExpressionValue(ivItem, "ivItem");
                DonateUtilsKt.setImageCategorySdn(ivItem, donateCategoryModelUi.getImage());
            }
            ImageView ivCategoryBg = donateCategoryItemBinding.ivCategoryBg;
            Intrinsics.checkNotNullExpressionValue(ivCategoryBg, "ivCategoryBg");
            DonateUtilsKt.setBackgroundCategorySdn(ivCategoryBg, donateCategoryModelUi.getBackground());
            ImageView ivSelectBackground = donateCategoryItemBinding.ivSelectBackground;
            Intrinsics.checkNotNullExpressionValue(ivSelectBackground, "ivSelectBackground");
            ivSelectBackground.setVisibility(isSelectedItem(donateCategoryModelUi, i) ? 0 : 8);
            isStartAnimation(donateCategoryModelUi);
            checkSelectItem(donateCategoryModelUi, i);
        }

        private final void isStartAnimation(DonateCategoryModelUi donateCategoryModelUi) {
            DonateCategoryItemBinding donateCategoryItemBinding = this.binding;
            List<String> borderColor = donateCategoryModelUi.getBorderColor();
            if (borderColor != null && !borderColor.isEmpty()) {
                ImageView animationThumb = donateCategoryItemBinding.animationThumb;
                Intrinsics.checkNotNullExpressionValue(animationThumb, "animationThumb");
                animationThumb.setVisibility(0);
                Glide.with(donateCategoryItemBinding.animationThumb).load(Integer.valueOf(R.raw.donate_item_animation)).into(donateCategoryItemBinding.animationThumb);
                setBorders(donateCategoryModelUi.getBorderColor());
                return;
            }
            ImageView animationThumb2 = donateCategoryItemBinding.animationThumb;
            Intrinsics.checkNotNullExpressionValue(animationThumb2, "animationThumb");
            animationThumb2.setVisibility(8);
            setBorders(CollectionsKt.listOf((Object[]) new String[]{DonateUtilsKt.TRANSPARENT_COLOR, DonateUtilsKt.TRANSPARENT_COLOR}));
        }

        private final void checkSelectItem(DonateCategoryModelUi donateCategoryModelUi, int i) {
            if (isSelectedItem(donateCategoryModelUi, i)) {
                setSelectItem(donateCategoryModelUi.getHoverColor());
            } else {
                setDefaultItem();
            }
        }

        private final boolean isSelectedItem(DonateCategoryModelUi donateCategoryModelUi, int i) {
            Integer num = this.this$0.selectedCategoryId;
            return num != null ? num.intValue() == donateCategoryModelUi.getId() : i == this.this$0.selectItemPosition;
        }

        private final void setBorders(List<String> list) {
            DonateCategoryItemBinding donateCategoryItemBinding = this.binding;
            ImageView imageView = donateCategoryItemBinding.ivBorder;
            Context context = donateCategoryItemBinding.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            imageView.setImageDrawable(DonateUtilsKt.getGradientBorderDrawable(context, DonateUtilsKt.convertColorList(list)));
        }

        private final void setupListeners(int i) {
            final DonateCategoryItemBinding donateCategoryItemBinding = this.binding;
            final DonateCategoryAdapter donateCategoryAdapter = this.this$0;
            donateCategoryItemBinding.getRoot().setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    DonateCategoryAdapter.DonateCategoryViewHolder.setupListeners$lambda$0$0(DonateCategoryAdapter.DonateCategoryViewHolder.this, donateCategoryAdapter, donateCategoryItemBinding, view);
                }
            });
        }

        public static final void setupListeners$lambda$0$0(DonateCategoryViewHolder donateCategoryViewHolder, DonateCategoryAdapter donateCategoryAdapter, DonateCategoryItemBinding donateCategoryItemBinding, View view) {
            Integer valueOf = Integer.valueOf(donateCategoryViewHolder.getBindingAdapterPosition());
            if (valueOf.intValue() == -1) {
                valueOf = null;
            }
            if (valueOf != null) {
                int intValue = valueOf.intValue();
                List<DonateCategoryModelUi> currentList = donateCategoryAdapter.getCurrentList();
                Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
                DonateCategoryModelUi donateCategoryModelUi = (DonateCategoryModelUi) CollectionsKt.getOrNull(currentList, intValue);
                if (donateCategoryModelUi == null) {
                    return;
                }
                if (!donateCategoryViewHolder.isSelectedItem(donateCategoryModelUi, intValue) || donateCategoryAdapter.isRateCategory) {
                    donateCategoryAdapter.isRateCategory = false;
                    donateCategoryAdapter.selectItemById(donateCategoryModelUi.getId());
                    donateCategoryAdapter.getOnClick().invoke(donateCategoryModelUi);
                    BuildersKt__Builders_commonKt.launch$default(donateCategoryAdapter.scope, null, null, new DonateCategoryAdapter$DonateCategoryViewHolder$setupListeners$1$1$1(donateCategoryItemBinding, null), 3, null);
                }
            }
        }

        private final boolean setSelectItem(final String str) {
            final DonateCategoryItemBinding donateCategoryItemBinding = this.binding;
            return donateCategoryItemBinding.getRoot().post(new Runnable() {
                @Override
                public final void run() {
                    DonateCategoryAdapter.DonateCategoryViewHolder.setSelectItem$lambda$0$0(DonateCategoryItemBinding.this, str);
                }
            });
        }

        public static final void setSelectItem$lambda$0$0(final DonateCategoryItemBinding donateCategoryItemBinding, String str) {
            float width = donateCategoryItemBinding.getRoot().getWidth() / 2.0f;
            Context context = donateCategoryItemBinding.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Drawable selectCategoryDrawable = DonateUtilsKt.getSelectCategoryDrawable(context, str);
            if (selectCategoryDrawable != null) {
                donateCategoryItemBinding.ivSelectBackground.setImageDrawable(selectCategoryDrawable);
            }
            ImageView ivSelectBackground = donateCategoryItemBinding.ivSelectBackground;
            Intrinsics.checkNotNullExpressionValue(ivSelectBackground, "ivSelectBackground");
            DonateUtilsKt.setTranslateAnimation$default(ivSelectBackground, width, -width, 0L, 500L, false, new Function0() {
                @Override
                public final Object invoke() {
                    Unit selectItem$lambda$0$0$1;
                    selectItem$lambda$0$0$1 = DonateCategoryAdapter.DonateCategoryViewHolder.setSelectItem$lambda$0$0$1(DonateCategoryItemBinding.this);
                    return selectItem$lambda$0$0$1;
                }
            }, 20, null).start();
        }

        public static final Unit setSelectItem$lambda$0$0$1(DonateCategoryItemBinding donateCategoryItemBinding) {
            ImageView ivSelectBackground = donateCategoryItemBinding.ivSelectBackground;
            Intrinsics.checkNotNullExpressionValue(ivSelectBackground, "ivSelectBackground");
            ivSelectBackground.setVisibility(0);
            return Unit.INSTANCE;
        }

        private final void setDefaultItem() {
            DonateCategoryItemBinding donateCategoryItemBinding = this.binding;
            donateCategoryItemBinding.ivSelectBackground.setTranslationX(0.0f);
            ImageView ivSelectBackground = donateCategoryItemBinding.ivSelectBackground;
            Intrinsics.checkNotNullExpressionValue(ivSelectBackground, "ivSelectBackground");
            ivSelectBackground.setVisibility(8);
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\b\u0003*\u0001\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\r¨\u0006\u000e"}, d2 = {"Lru/mrlargha/commonui/elements/donate/presentation/adapters/DonateCategoryAdapter$Companion;", "", "<init>", "()V", "SELECT_ANIMATION_DURATION", "", "PAYLOAD_AUCTION_BADGE", "", "BADGE_PULSE_ALPHA", "", "BADGE_PULSE_HALF_PERIOD_MS", "diffUtilCallback", "ru/mrlargha/commonui/elements/donate/presentation/adapters/DonateCategoryAdapter$Companion$diffUtilCallback$1", "Lru/mrlargha/commonui/elements/donate/presentation/adapters/DonateCategoryAdapter$Companion$diffUtilCallback$1;", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

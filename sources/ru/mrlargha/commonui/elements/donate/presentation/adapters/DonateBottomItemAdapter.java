package ru.mrlargha.commonui.elements.donate.presentation.adapters;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import ru.mrlargha.commonui.R;
import ru.mrlargha.commonui.databinding.DonateDefaultItemBinding;
import ru.mrlargha.commonui.elements.donate.presentation.adapters.DonateBottomItemAdapter;
import ru.mrlargha.commonui.elements.donate.presentation.models.DonateBadgesModelUi;
import ru.mrlargha.commonui.elements.donate.presentation.models.DonateBlockType;
import ru.mrlargha.commonui.elements.donate.presentation.models.DonateItemModelUi;
import ru.mrlargha.commonui.elements.donate.presentation.models.DonateItemType;
import ru.mrlargha.commonui.elements.donate.presentation.models.DonatePriceCurrencyType;
import ru.mrlargha.commonui.elements.donate.utils.CustomGridLayoutManager;
import ru.mrlargha.commonui.elements.donate.utils.DonateUtilsKt;
import ru.mrlargha.commonui.utils.emoji.ChatEmoji;
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001a2\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0002\u0019\u001aBO\u0012!\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005\u0012#\u0010\u000b\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0002¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\u0004\b\r\u0010\u000eJ\u001c\u0010\u0012\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0006H\u0016J\u001c\u0010\u0016\u001a\u00020\n2\n\u0010\u0017\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0006H\u0016R,\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R.\u0010\u000b\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0002¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001b"}, d2 = {"Lru/mrlargha/commonui/elements/donate/presentation/adapters/DonateBottomItemAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lru/mrlargha/commonui/elements/donate/presentation/models/DonateItemModelUi;", "Lru/mrlargha/commonui/elements/donate/presentation/adapters/DonateBottomItemAdapter$DonateBottomItemViewHolder;", "onClick", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", TtmlNode.ATTR_ID, "", "openDialog", "itemModel", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "getOnClick", "()Lkotlin/jvm/functions/Function1;", "getOpenDialog", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "holder", "position", "DonateBottomItemViewHolder", "Companion", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class DonateBottomItemAdapter extends ListAdapter<DonateItemModelUi, DonateBottomItemViewHolder> {
    public static final Companion Companion = new Companion(null);
    private static final DonateBottomItemAdapter$Companion$diffUtilCallback$1 diffUtilCallback = new DiffUtil.ItemCallback<DonateItemModelUi>() {
        @Override
        public boolean areItemsTheSame(DonateItemModelUi oldItem, DonateItemModelUi newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }

        @Override
        public boolean areContentsTheSame(DonateItemModelUi oldItem, DonateItemModelUi newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return oldItem.getId() == newItem.getId();
        }
    };
    private final Function1<Integer, Unit> onClick;
    private final Function1<DonateItemModelUi, Unit> openDialog;

    public final Function1<Integer, Unit> getOnClick() {
        return this.onClick;
    }

    public final Function1<DonateItemModelUi, Unit> getOpenDialog() {
        return this.openDialog;
    }

    public DonateBottomItemAdapter(Function1<? super Integer, Unit> onClick, Function1<? super DonateItemModelUi, Unit> openDialog) {
        super(diffUtilCallback);
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Intrinsics.checkNotNullParameter(openDialog, "openDialog");
        this.onClick = onClick;
        this.openDialog = openDialog;
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u0010\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002J\u0010\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002J\u0017\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002¢\u0006\u0002\u0010\u0011J\u0016\u0010\u0012\u001a\u00020\u000b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0002J\u0010\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002J\u0010\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lru/mrlargha/commonui/elements/donate/presentation/adapters/DonateBottomItemAdapter$DonateBottomItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lru/mrlargha/commonui/databinding/DonateDefaultItemBinding;", "<init>", "(Lru/mrlargha/commonui/elements/donate/presentation/adapters/DonateBottomItemAdapter;Lru/mrlargha/commonui/databinding/DonateDefaultItemBinding;)V", "getBinding", "()Lru/mrlargha/commonui/databinding/DonateDefaultItemBinding;", "badgesAdapter", "Lru/mrlargha/commonui/elements/donate/presentation/adapters/DonateBadgesAdapter;", "onBind", "", CommonUrlParts.MODEL, "Lru/mrlargha/commonui/elements/donate/presentation/models/DonateItemModelUi;", "initItem", "initTitle", "setImageInfo", "(Lru/mrlargha/commonui/elements/donate/presentation/models/DonateItemModelUi;)Lkotlin/Unit;", "rvInit", "badges", "", "Lru/mrlargha/commonui/elements/donate/presentation/models/DonateBadgesModelUi;", "setButtonTitle", "checkBlockType", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public final class DonateBottomItemViewHolder extends RecyclerView.ViewHolder {
        private final DonateBadgesAdapter badgesAdapter;
        private final DonateDefaultItemBinding binding;
        final DonateBottomItemAdapter this$0;

        @Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
        public static final class WhenMappings {
            public static final int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[DonateBlockType.values().length];
                try {
                    iArr[DonateBlockType.CIRCLE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[DonateBlockType.LOCK.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[DonateBlockType.NONE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public DonateBottomItemViewHolder(DonateBottomItemAdapter donateBottomItemAdapter, DonateDefaultItemBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = donateBottomItemAdapter;
            this.binding = binding;
            this.badgesAdapter = new DonateBadgesAdapter();
        }

        public final DonateDefaultItemBinding getBinding() {
            return this.binding;
        }

        public final void onBind(DonateItemModelUi model) {
            Intrinsics.checkNotNullParameter(model, "model");
            CardView cardContainer = this.binding.cardContainer;
            Intrinsics.checkNotNullExpressionValue(cardContainer, "cardContainer");
            cardContainer.setVisibility(0);
            initItem(model);
        }

        private final void initItem(final DonateItemModelUi donateItemModelUi) {
            DonateDefaultItemBinding donateDefaultItemBinding = this.binding;
            final DonateBottomItemAdapter donateBottomItemAdapter = this.this$0;
            ImageView ivItemBg = donateDefaultItemBinding.ivItemBg;
            Intrinsics.checkNotNullExpressionValue(ivItemBg, "ivItemBg");
            DonateUtilsKt.setImageItemBgSdn(ivItemBg, donateItemModelUi.getBackground());
            if (donateItemModelUi.isGif()) {
                ImageView ivItem = donateDefaultItemBinding.ivItem;
                Intrinsics.checkNotNullExpressionValue(ivItem, "ivItem");
                DonateUtilsKt.setGifSdn(ivItem, donateItemModelUi.getImage());
            } else if (donateItemModelUi.getImage() >= 0) {
                ImageView ivItem2 = donateDefaultItemBinding.ivItem;
                Intrinsics.checkNotNullExpressionValue(ivItem2, "ivItem");
                DonateUtilsKt.setImageSdn(ivItem2, donateItemModelUi.getImage());
            }
            initTitle(donateItemModelUi);
            setImageInfo(donateItemModelUi);
            rvInit(donateItemModelUi.getBadges());
            setButtonTitle(donateItemModelUi);
            checkBlockType(donateItemModelUi);
            if (donateItemModelUi.getAnimation()) {
                ImageView animationThumb = donateDefaultItemBinding.animationThumb;
                Intrinsics.checkNotNullExpressionValue(animationThumb, "animationThumb");
                animationThumb.setVisibility(0);
                Intrinsics.checkNotNull(Glide.with(donateDefaultItemBinding.animationThumb).load(Integer.valueOf(R.raw.donate_item_animation)).into(donateDefaultItemBinding.animationThumb));
            } else {
                ImageView animationThumb2 = donateDefaultItemBinding.animationThumb;
                Intrinsics.checkNotNullExpressionValue(animationThumb2, "animationThumb");
                animationThumb2.setVisibility(8);
            }
            if (donateItemModelUi.getItemType() == DonateItemType.WI || donateItemModelUi.getItemType() == DonateItemType.RATE) {
                donateDefaultItemBinding.ivItem.setBackground(null);
                if (!StringsKt.isBlank(donateItemModelUi.getEffectColor())) {
                    donateDefaultItemBinding.cardContainer.setCardBackgroundColor(Color.parseColor(donateItemModelUi.getEffectColor()));
                }
            }
            donateDefaultItemBinding.btnBuy.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    DonateBottomItemAdapter.DonateBottomItemViewHolder.initItem$lambda$0$0(DonateItemModelUi.this, donateBottomItemAdapter, view);
                }
            });
        }

        public static final void initItem$lambda$0$0(DonateItemModelUi donateItemModelUi, DonateBottomItemAdapter donateBottomItemAdapter, View view) {
            if (donateItemModelUi.getItemType() == DonateItemType.RATE) {
                donateBottomItemAdapter.getOnClick().invoke(Integer.valueOf(donateItemModelUi.getId()));
                donateBottomItemAdapter.getOpenDialog().invoke(null);
            } else if (donateItemModelUi.getItemType() == DonateItemType.EXP) {
                donateBottomItemAdapter.getOnClick().invoke(Integer.valueOf(donateItemModelUi.getId()));
                donateBottomItemAdapter.getOpenDialog().invoke(donateItemModelUi);
            } else {
                donateBottomItemAdapter.getOnClick().invoke(Integer.valueOf(donateItemModelUi.getId()));
            }
        }

        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private final void initTitle(ru.mrlargha.commonui.elements.donate.presentation.models.DonateItemModelUi r9) {
            /*
                Method dump skipped, instructions count: 417
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.commonui.elements.donate.presentation.adapters.DonateBottomItemAdapter.DonateBottomItemViewHolder.initTitle(ru.mrlargha.commonui.elements.donate.presentation.models.DonateItemModelUi):void");
        }

        private final Unit setImageInfo(DonateItemModelUi donateItemModelUi) {
            DonateDefaultItemBinding donateDefaultItemBinding = this.binding;
            if (donateItemModelUi.getEffectColor().length() == 0) {
                donateDefaultItemBinding.ivItem.setBackground(null);
                return Unit.INSTANCE;
            }
            Context context = donateDefaultItemBinding.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Drawable itemEffectDrawable = DonateUtilsKt.getItemEffectDrawable(context, donateItemModelUi.getEffectColor());
            if (itemEffectDrawable != null) {
                donateDefaultItemBinding.ivItem.setBackground(itemEffectDrawable);
                return Unit.INSTANCE;
            }
            return null;
        }

        private final void rvInit(final List<DonateBadgesModelUi> list) {
            final DonateDefaultItemBinding donateDefaultItemBinding = this.binding;
            donateDefaultItemBinding.rvTags.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
                @Override
                public void onGlobalLayout() {
                    DonateBadgesAdapter donateBadgesAdapter;
                    DonateBadgesAdapter donateBadgesAdapter2;
                    DonateDefaultItemBinding.this.rvTags.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    RecyclerView recyclerView = DonateDefaultItemBinding.this.rvTags;
                    Context context = DonateDefaultItemBinding.this.getRoot().getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    recyclerView.setLayoutManager(new CustomGridLayoutManager(context));
                    RecyclerView recyclerView2 = DonateDefaultItemBinding.this.rvTags;
                    donateBadgesAdapter = this.badgesAdapter;
                    recyclerView2.setAdapter(donateBadgesAdapter);
                    donateBadgesAdapter2 = this.badgesAdapter;
                    donateBadgesAdapter2.submitList(list);
                }
            });
        }

        private final void setButtonTitle(DonateItemModelUi donateItemModelUi) {
            DonateDefaultItemBinding donateDefaultItemBinding = this.binding;
            donateDefaultItemBinding.tvOldPrice.setPaintFlags(16);
            Context context = donateDefaultItemBinding.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Drawable buttonsGradientDrawable = DonateUtilsKt.getButtonsGradientDrawable(context, donateItemModelUi.getColorButton());
            if (buttonsGradientDrawable != null) {
                donateDefaultItemBinding.btnBuy.setBackground(buttonsGradientDrawable);
            }
            donateDefaultItemBinding.ivMoneyIc.setImageResource(donateItemModelUi.getCurrencyType().getIcon());
            ImageView ivMoneyIc = donateDefaultItemBinding.ivMoneyIc;
            Intrinsics.checkNotNullExpressionValue(ivMoneyIc, "ivMoneyIc");
            ivMoneyIc.setVisibility(donateItemModelUi.getCurrencyType() != DonatePriceCurrencyType.NONE ? 0 : 8);
            ImageView ivMoneyIc2 = donateDefaultItemBinding.ivMoneyIc;
            Intrinsics.checkNotNullExpressionValue(ivMoneyIc2, "ivMoneyIc");
            ivMoneyIc2.setVisibility(donateItemModelUi.getTitleButton().length() == 0 ? 0 : 8);
            donateDefaultItemBinding.tvOldPrice.setText(ChatEmoji.toSpannable$default(ChatEmoji.INSTANCE, donateItemModelUi.getButtonTitle().getFirst(), 0.0f, null, 3, null));
            donateDefaultItemBinding.tvPrice.setText(ChatEmoji.toSpannable$default(ChatEmoji.INSTANCE, donateItemModelUi.getButtonTitle().getSecond(), 0.0f, null, 3, null));
        }

        private final void checkBlockType(DonateItemModelUi donateItemModelUi) {
            DonateDefaultItemBinding donateDefaultItemBinding = this.binding;
            int i = WhenMappings.$EnumSwitchMapping$0[donateItemModelUi.m11924getBlockType().ordinal()];
            if (i == 1) {
                LinearLayout blockContainer = donateDefaultItemBinding.blockContainer;
                Intrinsics.checkNotNullExpressionValue(blockContainer, "blockContainer");
                blockContainer.setVisibility(0);
                donateDefaultItemBinding.tvBlockReason.setText(ChatEmoji.toSpannable$default(ChatEmoji.INSTANCE, donateItemModelUi.getBlockTitle(), 0.0f, null, 3, null));
            } else if (i == 2) {
                LinearLayout blockContainer2 = donateDefaultItemBinding.blockContainer;
                Intrinsics.checkNotNullExpressionValue(blockContainer2, "blockContainer");
                blockContainer2.setVisibility(0);
                donateDefaultItemBinding.tvBlockReason.setText(ChatEmoji.toSpannable$default(ChatEmoji.INSTANCE, donateItemModelUi.getBlockTitle(), 0.0f, null, 3, null));
            } else if (i != 3) {
                throw new NoWhenBranchMatchedException();
            } else {
                LinearLayout blockContainer3 = donateDefaultItemBinding.blockContainer;
                Intrinsics.checkNotNullExpressionValue(blockContainer3, "blockContainer");
                blockContainer3.setVisibility(8);
            }
        }
    }

    @Override
    public DonateBottomItemViewHolder onCreateViewHolder(final ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        final DonateDefaultItemBinding inflate = DonateDefaultItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        parent.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
            @Override
            public void onGlobalLayout() {
                parent.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                ViewGroup.LayoutParams layoutParams = inflate.getRoot().getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.width = parent.getMeasuredWidth() / 4;
                inflate.getRoot().setLayoutParams(marginLayoutParams);
            }
        });
        return new DonateBottomItemViewHolder(this, inflate);
    }

    @Override
    public void onBindViewHolder(DonateBottomItemViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        DonateItemModelUi donateItemModelUi = getCurrentList().get(i);
        Intrinsics.checkNotNullExpressionValue(donateItemModelUi, "get(...)");
        holder.onBind(donateItemModelUi);
    }

    @Metadata(d1 = {"\u0000\u0013\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\b\u0003*\u0001\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0010\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"Lru/mrlargha/commonui/elements/donate/presentation/adapters/DonateBottomItemAdapter$Companion;", "", "<init>", "()V", "diffUtilCallback", "ru/mrlargha/commonui/elements/donate/presentation/adapters/DonateBottomItemAdapter$Companion$diffUtilCallback$1", "Lru/mrlargha/commonui/elements/donate/presentation/adapters/DonateBottomItemAdapter$Companion$diffUtilCallback$1;", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

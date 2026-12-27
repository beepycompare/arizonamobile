package com.arizonagames.feature.arizona.newyeargifts.pages;

import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.arizonagames.feature.arizona.newyeargifts.NewYearGift;
import com.arizonagames.feature.arizona.newyeargifts.NewYearGiftPrize;
import com.arizonagames.feature.arizona.newyeargifts.NewYearGiftsCandyButton;
import com.arizonagames.feature.arizona.newyeargifts.NewYearGiftsMainState;
import com.arizonagames.feature.arizona.newyeargifts.NewYearGiftsUiKt;
import com.arizonagames.feature.arizona.newyeargifts.adapters.NewYearGiftsMainPrizesAdapter;
import com.arizonagames.feature.arizona.newyeargifts.adapters.NewYearGiftsPrizesAdapter;
import com.arizonagames.feature.arizona.newyeargifts.adapters.NewYearGiftsSimilarAdapter;
import com.arizonagames.feature.arizona.newyeargifts.databinding.NewYearGiftsGiftTitleBinding;
import com.arizonagames.feature.arizona.newyeargifts.databinding.NewYearGiftsMainPageBinding;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.mrlargha.commonui.R;
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u0000 \"2\u00020\u0001:\u0001\"BZ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012!\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\n0\u0005\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\u0004\b\u000f\u0010\u0010J\u000e\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0018J\u0006\u0010\u001f\u001a\u00020\nJ\u0006\u0010 \u001a\u00020\nJ\u0006\u0010!\u001a\u00020\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R)\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\n0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\n0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001a@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\b\u001c\u0010\u001d¨\u0006#"}, d2 = {"Lcom/arizonagames/feature/arizona/newyeargifts/pages/NewYearGiftsMainPage;", "", "binding", "Lcom/arizonagames/feature/arizona/newyeargifts/databinding/NewYearGiftsMainPageBinding;", "onOpenGiftClick", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "giftKind", "", "onGiftKindClick", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGift;", "onPrizeClick", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftPrize;", "<init>", "(Lcom/arizonagames/feature/arizona/newyeargifts/databinding/NewYearGiftsMainPageBinding;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "giftsAdapter", "Lcom/arizonagames/feature/arizona/newyeargifts/adapters/NewYearGiftsSimilarAdapter;", "mainPrizesAdapter", "Lcom/arizonagames/feature/arizona/newyeargifts/adapters/NewYearGiftsMainPrizesAdapter;", "canWinAdapter", "Lcom/arizonagames/feature/arizona/newyeargifts/adapters/NewYearGiftsPrizesAdapter;", RemoteConfigConstants.ResponseFieldKey.STATE, "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsMainState;", "value", "", "isCanWinExpanded", "setCanWinExpanded", "(Z)V", "render", "collapseCanWin", "lockOpenButton", "refreshItems", "Companion", "new-year-gifts"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class NewYearGiftsMainPage {
    private static final Companion Companion = new Companion(null);
    @Deprecated
    public static final float EXPANDED_ARROW_ROTATION = 180.0f;
    @Deprecated
    public static final int MAIN_PRIZES_COUNT = 5;
    private final NewYearGiftsMainPageBinding binding;
    private final NewYearGiftsPrizesAdapter canWinAdapter;
    private final NewYearGiftsSimilarAdapter giftsAdapter;
    private boolean isCanWinExpanded;
    private final NewYearGiftsMainPrizesAdapter mainPrizesAdapter;
    private final Function1<NewYearGift, Unit> onGiftKindClick;
    private final Function1<Integer, Unit> onOpenGiftClick;
    private final Function1<NewYearGiftPrize, Unit> onPrizeClick;
    private NewYearGiftsMainState state;

    public NewYearGiftsMainPage(NewYearGiftsMainPageBinding binding, Function1<? super Integer, Unit> onOpenGiftClick, Function1<? super NewYearGift, Unit> onGiftKindClick, Function1<? super NewYearGiftPrize, Unit> onPrizeClick) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(onOpenGiftClick, "onOpenGiftClick");
        Intrinsics.checkNotNullParameter(onGiftKindClick, "onGiftKindClick");
        Intrinsics.checkNotNullParameter(onPrizeClick, "onPrizeClick");
        this.binding = binding;
        this.onOpenGiftClick = onOpenGiftClick;
        this.onGiftKindClick = onGiftKindClick;
        this.onPrizeClick = onPrizeClick;
        NewYearGiftsSimilarAdapter newYearGiftsSimilarAdapter = new NewYearGiftsSimilarAdapter(onGiftKindClick);
        this.giftsAdapter = newYearGiftsSimilarAdapter;
        NewYearGiftsMainPrizesAdapter newYearGiftsMainPrizesAdapter = new NewYearGiftsMainPrizesAdapter();
        this.mainPrizesAdapter = newYearGiftsMainPrizesAdapter;
        NewYearGiftsPrizesAdapter newYearGiftsPrizesAdapter = new NewYearGiftsPrizesAdapter(Integer.valueOf(R.dimen._76sdp), R.dimen._76sdp, onPrizeClick);
        this.canWinAdapter = newYearGiftsPrizesAdapter;
        binding.rvSimilarGifts.setAdapter(newYearGiftsSimilarAdapter);
        binding.rvMainPrizes.setAdapter(newYearGiftsMainPrizesAdapter);
        binding.rvCanWin.setAdapter(newYearGiftsPrizesAdapter);
        binding.btnOpenGift.tvText.setText(com.arizonagames.feature.arizona.newyeargifts.R.string.new_year_gifts_open_gift);
        binding.btnOpenGift.getRoot().setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                NewYearGiftsMainPage.lambda$0$0(NewYearGiftsMainPage.this, view);
            }
        });
        binding.canWinHeader.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                NewYearGiftsMainPage newYearGiftsMainPage = NewYearGiftsMainPage.this;
                newYearGiftsMainPage.setCanWinExpanded(!newYearGiftsMainPage.isCanWinExpanded);
            }
        });
        binding.canWinDim.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                NewYearGiftsMainPage.this.setCanWinExpanded(false);
            }
        });
    }

    public final void setCanWinExpanded(boolean z) {
        this.isCanWinExpanded = z;
        RecyclerView rvCanWin = this.binding.rvCanWin;
        Intrinsics.checkNotNullExpressionValue(rvCanWin, "rvCanWin");
        rvCanWin.setVisibility(z ? 0 : 8);
        View canWinDim = this.binding.canWinDim;
        Intrinsics.checkNotNullExpressionValue(canWinDim, "canWinDim");
        canWinDim.setVisibility(z ? 0 : 8);
        this.binding.ivCanWinArrow.setRotation(z ? 180.0f : 0.0f);
    }

    static final void lambda$0$0(NewYearGiftsMainPage newYearGiftsMainPage, View view) {
        NewYearGiftsMainState newYearGiftsMainState = newYearGiftsMainPage.state;
        if (newYearGiftsMainState == null || !newYearGiftsMainState.getCanOpen() || newYearGiftsMainState.getBusy()) {
            return;
        }
        newYearGiftsMainPage.onOpenGiftClick.invoke(Integer.valueOf(newYearGiftsMainState.getSelected().getGiftKind()));
    }

    public final void render(NewYearGiftsMainState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        NewYearGiftsMainPageBinding newYearGiftsMainPageBinding = this.binding;
        this.state = state;
        NewYearGiftsGiftTitleBinding giftTitle = newYearGiftsMainPageBinding.giftTitle;
        Intrinsics.checkNotNullExpressionValue(giftTitle, "giftTitle");
        NewYearGiftsUiKt.bindGift(giftTitle, state.getSelected());
        ImageView ivGift = newYearGiftsMainPageBinding.ivGift;
        Intrinsics.checkNotNullExpressionValue(ivGift, "ivGift");
        NewYearGiftsUiKt.loadNewYearItemIcon(ivGift, state.getSelected().getItemId());
        newYearGiftsMainPageBinding.tvLeftCount.setText(newYearGiftsMainPageBinding.getRoot().getContext().getString(com.arizonagames.feature.arizona.newyeargifts.R.string.new_year_gifts_left_count, NewYearGiftsUiKt.formatDecimal(state.getSelected().getCount())));
        NewYearGiftsCandyButton root = newYearGiftsMainPageBinding.btnOpenGift.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        NewYearGiftsUiKt.setActionEnabled(root, state.getCanOpen() && !state.getBusy());
        this.giftsAdapter.setEnabled(!state.getBusy());
        this.giftsAdapter.setSelectedKind(Integer.valueOf(state.getSelected().getGiftKind()));
        this.giftsAdapter.submitList(state.getGifts());
        this.mainPrizesAdapter.submitList(CollectionsKt.take(CollectionsKt.sortedWith(state.getPossiblePrizes(), new Comparator() {
            @Override
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((NewYearGiftPrize) t2).getRarity().getIndex()), Integer.valueOf(((NewYearGiftPrize) t).getRarity().getIndex()));
            }
        }), 5));
        this.canWinAdapter.submitList(state.getPossiblePrizes());
    }

    public final void collapseCanWin() {
        setCanWinExpanded(false);
    }

    public final void lockOpenButton() {
        NewYearGiftsCandyButton root = this.binding.btnOpenGift.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        NewYearGiftsUiKt.setActionEnabled(root, false);
    }

    public final void refreshItems() {
        NewYearGiftsMainState newYearGiftsMainState = this.state;
        if (newYearGiftsMainState != null) {
            render(newYearGiftsMainState);
        }
        NewYearGiftsSimilarAdapter newYearGiftsSimilarAdapter = this.giftsAdapter;
        newYearGiftsSimilarAdapter.notifyItemRangeChanged(0, newYearGiftsSimilarAdapter.getItemCount());
        NewYearGiftsMainPrizesAdapter newYearGiftsMainPrizesAdapter = this.mainPrizesAdapter;
        newYearGiftsMainPrizesAdapter.notifyItemRangeChanged(0, newYearGiftsMainPrizesAdapter.getItemCount());
        NewYearGiftsPrizesAdapter newYearGiftsPrizesAdapter = this.canWinAdapter;
        newYearGiftsPrizesAdapter.notifyItemRangeChanged(0, newYearGiftsPrizesAdapter.getItemCount());
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/arizonagames/feature/arizona/newyeargifts/pages/NewYearGiftsMainPage$Companion;", "", "<init>", "()V", "MAIN_PRIZES_COUNT", "", "EXPANDED_ARROW_ROTATION", "", "new-year-gifts"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

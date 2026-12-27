package com.arizonagames.feature.arizona.newyeargifts.pages;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.arizonagames.feature.arizona.newyeargifts.NewYearGift;
import com.arizonagames.feature.arizona.newyeargifts.NewYearGiftPrize;
import com.arizonagames.feature.arizona.newyeargifts.NewYearGiftsStatsDetails;
import com.arizonagames.feature.arizona.newyeargifts.NewYearGiftsStatsSummary;
import com.arizonagames.feature.arizona.newyeargifts.NewYearGiftsUiKt;
import com.arizonagames.feature.arizona.newyeargifts.adapters.NewYearGiftsPrizesAdapter;
import com.arizonagames.feature.arizona.newyeargifts.adapters.NewYearGiftsStatsGiftsAdapter;
import com.arizonagames.feature.arizona.newyeargifts.databinding.NewYearGiftsGiftTitleBinding;
import com.arizonagames.feature.arizona.newyeargifts.databinding.NewYearGiftsMoneyRowBinding;
import com.arizonagames.feature.arizona.newyeargifts.databinding.NewYearGiftsStatsDialogBinding;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.mrlargha.commonui.R;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 82\u00020\u0001:\u00018B\u0086\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00060\t\u00126\u0010\u000e\u001a2\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00060\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0016\u0010*\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010+\u001a\u00020\nJ\u000e\u0010,\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\nJ\u000e\u0010-\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001fJ\u000e\u0010.\u001a\u00020\n2\u0006\u0010/\u001a\u00020\nJ\u0006\u00100\u001a\u00020\u0006J\u0006\u00101\u001a\u00020\u0006J\u0010\u00102\u001a\u00020\u00062\u0006\u00103\u001a\u000204H\u0002J\b\u00105\u001a\u00020\u0006H\u0002J\b\u00106\u001a\u00020\u0006H\u0002J\u0006\u00107\u001a\u00020\u0006R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R)\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00060\tX\u0082\u0004¢\u0006\u0002\n\u0000R>\u0010\u000e\u001a2\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00060\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0013\u001a\n \u0015*\u0004\u0018\u00010\u00140\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001c\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001dR\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010&\u001a\u00020$2\u0006\u0010%\u001a\u00020$8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u00069"}, d2 = {"Lcom/arizonagames/feature/arizona/newyeargifts/pages/NewYearGiftsStatsDialog;", "", "binding", "Lcom/arizonagames/feature/arizona/newyeargifts/databinding/NewYearGiftsStatsDialogBinding;", "onBackClick", "Lkotlin/Function0;", "", "onResetClick", "onGiftKindClick", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "giftKind", "onNextPage", "Lkotlin/Function2;", "page", "<init>", "(Lcom/arizonagames/feature/arizona/newyeargifts/databinding/NewYearGiftsStatsDialogBinding;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "context", "Landroid/content/Context;", "kotlin.jvm.PlatformType", "giftsAdapter", "Lcom/arizonagames/feature/arizona/newyeargifts/adapters/NewYearGiftsStatsGiftsAdapter;", "prizesAdapter", "Lcom/arizonagames/feature/arizona/newyeargifts/adapters/NewYearGiftsPrizesAdapter;", "summary", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsStatsSummary;", "selectedKind", "Ljava/lang/Integer;", "details", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsStatsDetails;", "prizes", "", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftPrize;", "isPageLoading", "", "value", "isShown", "()Z", "setShown", "(Z)V", "renderSummary", "serverSelectedKind", "showDetailsLoading", "renderDetails", "selectedKindOr", "default", "reset", "refreshItems", "selectGift", "gift", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGift;", "renderSelectedGift", "requestNextPageIfNeeded", "checkNextPage", "Companion", "new-year-gifts"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class NewYearGiftsStatsDialog {
    private static final Companion Companion = new Companion(null);
    @Deprecated
    public static final int NEXT_PAGE_THRESHOLD = 5;
    private final NewYearGiftsStatsDialogBinding binding;
    private final Context context;
    private NewYearGiftsStatsDetails details;
    private final NewYearGiftsStatsGiftsAdapter giftsAdapter;
    private boolean isPageLoading;
    private final Function0<Unit> onBackClick;
    private final Function1<Integer, Unit> onGiftKindClick;
    private final Function2<Integer, Integer, Unit> onNextPage;
    private final Function0<Unit> onResetClick;
    private List<NewYearGiftPrize> prizes;
    private final NewYearGiftsPrizesAdapter prizesAdapter;
    private Integer selectedKind;
    private NewYearGiftsStatsSummary summary;

    public NewYearGiftsStatsDialog(NewYearGiftsStatsDialogBinding binding, Function0<Unit> onBackClick, Function0<Unit> onResetClick, Function1<? super Integer, Unit> onGiftKindClick, Function2<? super Integer, ? super Integer, Unit> onNextPage) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(onBackClick, "onBackClick");
        Intrinsics.checkNotNullParameter(onResetClick, "onResetClick");
        Intrinsics.checkNotNullParameter(onGiftKindClick, "onGiftKindClick");
        Intrinsics.checkNotNullParameter(onNextPage, "onNextPage");
        this.binding = binding;
        this.onBackClick = onBackClick;
        this.onResetClick = onResetClick;
        this.onGiftKindClick = onGiftKindClick;
        this.onNextPage = onNextPage;
        Context context = binding.getRoot().getContext();
        this.context = context;
        NewYearGiftsStatsGiftsAdapter newYearGiftsStatsGiftsAdapter = new NewYearGiftsStatsGiftsAdapter(new Function1() {
            @Override
            public final Object invoke(Object obj) {
                return NewYearGiftsStatsDialog.giftsAdapter$lambda$0(NewYearGiftsStatsDialog.this, (NewYearGift) obj);
            }
        });
        this.giftsAdapter = newYearGiftsStatsGiftsAdapter;
        NewYearGiftsPrizesAdapter newYearGiftsPrizesAdapter = new NewYearGiftsPrizesAdapter(null, R.dimen._72sdp, null, 4, null);
        this.prizesAdapter = newYearGiftsPrizesAdapter;
        this.prizes = CollectionsKt.emptyList();
        binding.rvGifts.setAdapter(newYearGiftsStatsGiftsAdapter);
        binding.rvPrizes.setAdapter(newYearGiftsPrizesAdapter);
        binding.rvPrizes.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                NewYearGiftsStatsDialog.this.requestNextPageIfNeeded();
            }
        });
        binding.btnBack.getRoot().setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                NewYearGiftsStatsDialog.this.onBackClick.invoke();
            }
        });
        binding.overlay.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                NewYearGiftsStatsDialog.this.onBackClick.invoke();
            }
        });
        binding.btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                NewYearGiftsStatsDialog.lambda$0$2(NewYearGiftsStatsDialog.this, view);
            }
        });
        binding.giftTitle.tvName.setTextSize(0, context.getResources().getDimension(R.dimen._19sdp));
        ImageView ivName = binding.giftTitle.ivName;
        Intrinsics.checkNotNullExpressionValue(ivName, "ivName");
        ImageView imageView = ivName;
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = context.getResources().getDimensionPixelSize(R.dimen._33sdp);
            imageView.setLayoutParams(layoutParams);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    static final Unit giftsAdapter$lambda$0(NewYearGiftsStatsDialog newYearGiftsStatsDialog, NewYearGift gift) {
        Intrinsics.checkNotNullParameter(gift, "gift");
        newYearGiftsStatsDialog.selectGift(gift);
        return Unit.INSTANCE;
    }

    static final void lambda$0$2(NewYearGiftsStatsDialog newYearGiftsStatsDialog, View view) {
        NewYearGiftsStatsSummary newYearGiftsStatsSummary = newYearGiftsStatsDialog.summary;
        if (newYearGiftsStatsSummary == null || !newYearGiftsStatsSummary.getCanReset() || newYearGiftsStatsSummary.getBusy()) {
            return;
        }
        newYearGiftsStatsDialog.onResetClick.invoke();
    }

    public final boolean isShown() {
        FrameLayout root = this.binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root.getVisibility() == 0;
    }

    public final void setShown(boolean z) {
        FrameLayout root = this.binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        root.setVisibility(z ? 0 : 8);
    }

    public final void renderSummary(NewYearGiftsStatsSummary summary, int i) {
        String string;
        Intrinsics.checkNotNullParameter(summary, "summary");
        NewYearGiftsStatsDialogBinding newYearGiftsStatsDialogBinding = this.binding;
        this.summary = summary;
        Integer num = this.selectedKind;
        if (num != null) {
            i = num.intValue();
        }
        this.selectedKind = Integer.valueOf(i);
        newYearGiftsStatsDialogBinding.tvOpenedGifts.setText(NewYearGiftsUiKt.formatDecimal(summary.getTotalOpened()));
        newYearGiftsStatsDialogBinding.tvReceivedPrizes.setText(NewYearGiftsUiKt.formatDecimal(summary.getTotalPrizes()));
        NewYearGiftsMoneyRowBinding earnedTotal = newYearGiftsStatsDialogBinding.earnedTotal;
        Intrinsics.checkNotNullExpressionValue(earnedTotal, "earnedTotal");
        NewYearGiftsUiKt.bindMoney(earnedTotal, summary.getEarned());
        NewYearGiftPrize bestPrize = summary.getBestPrize();
        ImageView ivBestPrize = newYearGiftsStatsDialogBinding.ivBestPrize;
        Intrinsics.checkNotNullExpressionValue(ivBestPrize, "ivBestPrize");
        NewYearGiftsUiKt.loadNewYearItemIcon(ivBestPrize, bestPrize != null ? bestPrize.getItemId() : null);
        newYearGiftsStatsDialogBinding.ivBestPrize.setBackgroundResource(bestPrize != null ? com.arizonagames.feature.arizona.newyeargifts.R.drawable.new_year_gifts_best_prize_slot : com.arizonagames.feature.arizona.newyeargifts.R.drawable.new_year_gifts_dashed_border);
        TextView textView = newYearGiftsStatsDialogBinding.tvBestPrize;
        if (bestPrize != null) {
            string = NewYearGiftsUiKt.newYearItemName(bestPrize.getItemId());
        } else {
            boolean isZero = NewYearGiftsUiKt.isZero(summary.getTotalOpened());
            Context context = this.context;
            if (isZero) {
                string = context.getString(com.arizonagames.feature.arizona.newyeargifts.R.string.new_year_gifts_best_prize_none);
            } else {
                string = context.getString(com.arizonagames.feature.arizona.newyeargifts.R.string.new_year_gifts_best_prize_unknown);
            }
        }
        textView.setText(string);
        CustomCardView btnReset = newYearGiftsStatsDialogBinding.btnReset;
        Intrinsics.checkNotNullExpressionValue(btnReset, "btnReset");
        NewYearGiftsUiKt.setActionEnabled(btnReset, summary.getCanReset() && !summary.getBusy());
        this.giftsAdapter.setEnabled(!summary.getBusy());
        this.giftsAdapter.setSelectedKind(Integer.valueOf(i));
        this.giftsAdapter.submitList(summary.getGifts());
        renderSelectedGift();
    }

    public final void showDetailsLoading(int i) {
        this.selectedKind = Integer.valueOf(i);
        this.giftsAdapter.setSelectedKind(Integer.valueOf(i));
        this.details = null;
        this.prizes = CollectionsKt.emptyList();
        this.isPageLoading = false;
        this.prizesAdapter.submitList(CollectionsKt.emptyList());
        this.binding.rvPrizes.scrollToPosition(0);
        renderSelectedGift();
    }

    public final void renderDetails(NewYearGiftsStatsDetails details) {
        List<NewYearGiftPrize> list;
        Intrinsics.checkNotNullParameter(details, "details");
        int giftKind = details.getGiftKind();
        Integer num = this.selectedKind;
        if (num != null && giftKind == num.intValue()) {
            NewYearGiftsStatsDetails newYearGiftsStatsDetails = this.details;
            if (details.getPage() > 0 && newYearGiftsStatsDetails != null && details.getPage() == newYearGiftsStatsDetails.getPage() + 1) {
                list = CollectionsKt.plus((Collection) this.prizes, (Iterable) details.getPrizes());
            } else if (details.getPage() == 0) {
                list = details.getPrizes();
            } else {
                list = this.prizes;
            }
            this.prizes = list;
            this.details = details;
            this.isPageLoading = false;
            this.prizesAdapter.submitList(list);
            renderSelectedGift();
        }
    }

    public final int selectedKindOr(int i) {
        Integer num = this.selectedKind;
        return num != null ? num.intValue() : i;
    }

    public final void reset() {
        this.summary = null;
        this.selectedKind = null;
        this.details = null;
        this.prizes = CollectionsKt.emptyList();
        this.isPageLoading = false;
        this.prizesAdapter.submitList(CollectionsKt.emptyList());
    }

    public final void refreshItems() {
        NewYearGiftsStatsGiftsAdapter newYearGiftsStatsGiftsAdapter = this.giftsAdapter;
        newYearGiftsStatsGiftsAdapter.notifyItemRangeChanged(0, newYearGiftsStatsGiftsAdapter.getItemCount());
        NewYearGiftsPrizesAdapter newYearGiftsPrizesAdapter = this.prizesAdapter;
        newYearGiftsPrizesAdapter.notifyItemRangeChanged(0, newYearGiftsPrizesAdapter.getItemCount());
        NewYearGiftsStatsSummary newYearGiftsStatsSummary = this.summary;
        if (newYearGiftsStatsSummary != null) {
            Integer num = this.selectedKind;
            renderSummary(newYearGiftsStatsSummary, num != null ? num.intValue() : 0);
        }
    }

    private final void selectGift(NewYearGift newYearGift) {
        int giftKind = newYearGift.getGiftKind();
        Integer num = this.selectedKind;
        if (num == null || giftKind != num.intValue() || this.details == null) {
            this.onGiftKindClick.invoke(Integer.valueOf(newYearGift.getGiftKind()));
        }
    }

    private final void renderSelectedGift() {
        NewYearGift newYearGift;
        List<NewYearGift> gifts;
        Object obj;
        NewYearGiftsStatsDialogBinding newYearGiftsStatsDialogBinding = this.binding;
        NewYearGiftsStatsSummary newYearGiftsStatsSummary = this.summary;
        if (newYearGiftsStatsSummary == null || (gifts = newYearGiftsStatsSummary.getGifts()) == null) {
            newYearGift = null;
        } else {
            Iterator<T> it = gifts.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                int giftKind = ((NewYearGift) obj).getGiftKind();
                Integer num = this.selectedKind;
                if (num != null && giftKind == num.intValue()) {
                    break;
                }
            }
            newYearGift = (NewYearGift) obj;
        }
        NewYearGiftsGiftTitleBinding giftTitle = newYearGiftsStatsDialogBinding.giftTitle;
        Intrinsics.checkNotNullExpressionValue(giftTitle, "giftTitle");
        NewYearGiftsUiKt.bindGift(giftTitle, newYearGift);
        ImageView ivGift = newYearGiftsStatsDialogBinding.ivGift;
        Intrinsics.checkNotNullExpressionValue(ivGift, "ivGift");
        NewYearGiftsUiKt.loadNewYearItemIcon(ivGift, newYearGift != null ? newYearGift.getItemId() : null);
        NewYearGiftsStatsDetails newYearGiftsStatsDetails = this.details;
        TextView tvDetailsLoading = newYearGiftsStatsDialogBinding.tvDetailsLoading;
        Intrinsics.checkNotNullExpressionValue(tvDetailsLoading, "tvDetailsLoading");
        tvDetailsLoading.setVisibility(newYearGiftsStatsDetails == null ? 0 : 8);
        if (newYearGiftsStatsDetails == null) {
            RecyclerView rvPrizes = newYearGiftsStatsDialogBinding.rvPrizes;
            Intrinsics.checkNotNullExpressionValue(rvPrizes, "rvPrizes");
            rvPrizes.setVisibility(8);
            LinearLayout emptyState = newYearGiftsStatsDialogBinding.emptyState;
            Intrinsics.checkNotNullExpressionValue(emptyState, "emptyState");
            emptyState.setVisibility(8);
            newYearGiftsStatsDialogBinding.tvPrizesCount.setText("");
            LinearLayout root = newYearGiftsStatsDialogBinding.earned.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            root.setVisibility(8);
            return;
        }
        LinearLayout root2 = newYearGiftsStatsDialogBinding.earned.getRoot();
        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
        root2.setVisibility(0);
        NewYearGiftsMoneyRowBinding earned = newYearGiftsStatsDialogBinding.earned;
        Intrinsics.checkNotNullExpressionValue(earned, "earned");
        NewYearGiftsUiKt.bindMoney(earned, newYearGiftsStatsDetails.getEarned());
        newYearGiftsStatsDialogBinding.tvPrizesCount.setText(this.context.getResources().getQuantityString(com.arizonagames.feature.arizona.newyeargifts.R.plurals.new_year_gifts_prizes_count, NewYearGiftsUiKt.pluralQuantity(newYearGiftsStatsDetails.getTotalPrizes()), NewYearGiftsUiKt.formatDecimal(newYearGiftsStatsDetails.getTotalPrizes())));
        RecyclerView rvPrizes2 = newYearGiftsStatsDialogBinding.rvPrizes;
        Intrinsics.checkNotNullExpressionValue(rvPrizes2, "rvPrizes");
        rvPrizes2.setVisibility(!this.prizes.isEmpty() ? 0 : 8);
        LinearLayout emptyState2 = newYearGiftsStatsDialogBinding.emptyState;
        Intrinsics.checkNotNullExpressionValue(emptyState2, "emptyState");
        emptyState2.setVisibility(this.prizes.isEmpty() ? 0 : 8);
    }

    public final void requestNextPageIfNeeded() {
        NewYearGiftsStatsDetails newYearGiftsStatsDetails = this.details;
        if (newYearGiftsStatsDetails == null || !newYearGiftsStatsDetails.getHasNext() || this.isPageLoading) {
            return;
        }
        RecyclerView.LayoutManager layoutManager = this.binding.rvPrizes.getLayoutManager();
        GridLayoutManager gridLayoutManager = layoutManager instanceof GridLayoutManager ? (GridLayoutManager) layoutManager : null;
        if (gridLayoutManager != null && gridLayoutManager.findLastVisibleItemPosition() >= this.prizesAdapter.getItemCount() - 5) {
            this.isPageLoading = true;
            this.onNextPage.invoke(Integer.valueOf(newYearGiftsStatsDetails.getGiftKind()), Integer.valueOf(newYearGiftsStatsDetails.getPage() + 1));
        }
    }

    public final void checkNextPage() {
        this.binding.rvPrizes.post(new Runnable() {
            @Override
            public final void run() {
                NewYearGiftsStatsDialog.this.requestNextPageIfNeeded();
            }
        });
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/arizonagames/feature/arizona/newyeargifts/pages/NewYearGiftsStatsDialog$Companion;", "", "<init>", "()V", "NEXT_PAGE_THRESHOLD", "", "new-year-gifts"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

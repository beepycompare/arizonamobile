package com.arizonagames.feature.arizona.newyeargifts.pages;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.graphics.ColorUtils;
import com.arizonagames.feature.arizona.newyeargifts.NewYearGiftPrize;
import com.arizonagames.feature.arizona.newyeargifts.NewYearGiftsCandyButton;
import com.arizonagames.feature.arizona.newyeargifts.NewYearGiftsOpenState;
import com.arizonagames.feature.arizona.newyeargifts.NewYearGiftsSlot;
import com.arizonagames.feature.arizona.newyeargifts.NewYearGiftsUiKt;
import com.arizonagames.feature.arizona.newyeargifts.R;
import com.arizonagames.feature.arizona.newyeargifts.databinding.NewYearGiftsClosedItemBinding;
import com.arizonagames.feature.arizona.newyeargifts.databinding.NewYearGiftsOpenPageBinding;
import com.arizonagames.feature.arizona.newyeargifts.databinding.NewYearGiftsPrizeBigItemBinding;
import com.arizonagames.feature.arizona.newyeargifts.databinding.NewYearGiftsPrizeItemBinding;
import com.arizonagames.feature.arizona.newyeargifts.databinding.NewYearGiftsWonderClosedItemBinding;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010#\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 N2\u00020\u0001:\u0001NBb\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012!\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\f\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\u0004\b\u0010\u0010\u0011J\u000e\u0010-\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0018J\u0006\u0010.\u001a\u00020\nJ\u0006\u0010/\u001a\u00020\nJ\u0010\u00100\u001a\u00020#2\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0010\u00101\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J6\u00102\u001a\u00020\n2\u0006\u00103\u001a\u00020 2\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u0002052\u0006\u00107\u001a\u00020#2\f\u00108\u001a\b\u0012\u0004\u0012\u00020\n0\fH\u0002J\b\u00109\u001a\u00020\nH\u0002J\b\u0010:\u001a\u00020\nH\u0002J\u0018\u0010;\u001a\u00020#2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020<H\u0002J\u0010\u0010=\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u001e\u0010>\u001a\u00020 2\u0006\u0010\u0017\u001a\u00020\u00182\f\u0010?\u001a\b\u0012\u0004\u0012\u00020<0@H\u0002J&\u0010A\u001a\u00020 2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020<2\f\b\u0001\u0010B\u001a\u00020\u0006:\u0002\bCH\u0002J\u0018\u0010D\u001a\u00020 2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020<H\u0002J\u001a\u0010E\u001a\u0004\u0018\u00010 2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020<H\u0002J \u0010F\u001a\u00020 2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020<2\u0006\u0010G\u001a\u00020\u000fH\u0002J \u0010H\u001a\u00020\n2\u0006\u00103\u001a\u00020 2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020<H\u0002J$\u0010I\u001a\u00020J2\f\b\u0001\u0010B\u001a\u00020\u0006:\u0002\bC2\f\b\u0001\u0010K\u001a\u00020\u0006:\u0002\bCH\u0002J\f\u0010L\u001a\u00020\n*\u00020MH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R)\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\n0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0012\u001a\n \u0014*\u0004\u0018\u00010\u00130\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\n \u0014*\u0004\u0018\u00010\u00160\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001bR\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00060\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020 0\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020 0\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010)\u001a\u00020#2\u0006\u0010(\u001a\u00020#@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006O"}, d2 = {"Lcom/arizonagames/feature/arizona/newyeargifts/pages/NewYearGiftsOpenPage;", "", "binding", "Lcom/arizonagames/feature/arizona/newyeargifts/databinding/NewYearGiftsOpenPageBinding;", "onClaimClick", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "slot", "", "onOpenAllClick", "Lkotlin/Function0;", "onTakeAllClick", "onPrizeClick", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftPrize;", "<init>", "(Lcom/arizonagames/feature/arizona/newyeargifts/databinding/NewYearGiftsOpenPageBinding;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "context", "Landroid/content/Context;", "kotlin.jvm.PlatformType", "inflater", "Landroid/view/LayoutInflater;", RemoteConfigConstants.ResponseFieldKey.STATE, "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsOpenState;", "openingID", "", "Ljava/lang/Long;", "revealedSlots", "", "closedViews", "", "Landroid/view/View;", "prizeViews", "isFlipping", "", "flipAnimator", "Landroid/animation/Animator;", "finishFlip", "Ljava/lang/Runnable;", "value", "isClaimLocked", "()Z", "setClaimLocked", "(Z)V", "render", "refreshItems", "reset", "isAllRevealed", "flipNext", "startFlip", "view", "from", "", TypedValues.TransitionType.S_TO, "isOpening", "onEnd", "cancelFlip", "onActionClick", "canClaim", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsSlot;", "buildCards", "createGrid", "slots", "", "createCard", "sizeRes", "Landroidx/annotation/DimenRes;", "createWonderCard", "revealedPrizeView", "createPrizeView", "reward", "bindClosedClick", "cardParams", "Landroid/widget/LinearLayout$LayoutParams;", "marginRes", "disableClipping", "Landroid/view/ViewGroup;", "Companion", "new-year-gifts"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class NewYearGiftsOpenPage {
    @Deprecated
    public static final int CLOSED_BACKGROUND_ALPHA = 77;
    @Deprecated
    public static final int CLOSED_BORDER_ALPHA = 153;
    @Deprecated
    public static final float FLIP_EDGE_ANGLE = 90.0f;
    @Deprecated
    public static final long FLIP_HALF_MS = 200;
    @Deprecated
    public static final long FLIP_PAUSE_MS = 100;
    @Deprecated
    public static final int GRID_COLUMNS = 2;
    @Deprecated
    public static final float QUESTION_TEXT_RATIO = 0.3f;
    @Deprecated
    public static final float WAITING_SLOT_ALPHA = 0.6f;
    private final NewYearGiftsOpenPageBinding binding;
    private final Map<Integer, View> closedViews;
    private final Context context;
    private final Runnable finishFlip;
    private Animator flipAnimator;
    private final LayoutInflater inflater;
    private boolean isClaimLocked;
    private boolean isFlipping;
    private final Function1<Integer, Unit> onClaimClick;
    private final Function0<Unit> onOpenAllClick;
    private final Function1<NewYearGiftPrize, Unit> onPrizeClick;
    private final Function0<Unit> onTakeAllClick;
    private Long openingID;
    private final Map<Integer, View> prizeViews;
    private final Set<Integer> revealedSlots;
    private NewYearGiftsOpenState state;
    private static final Companion Companion = new Companion(null);
    private static final int CLOSED_BACKGROUND = Color.parseColor("#1D1F26");

    public NewYearGiftsOpenPage(NewYearGiftsOpenPageBinding binding, Function1<? super Integer, Unit> onClaimClick, Function0<Unit> onOpenAllClick, Function0<Unit> onTakeAllClick, Function1<? super NewYearGiftPrize, Unit> onPrizeClick) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(onClaimClick, "onClaimClick");
        Intrinsics.checkNotNullParameter(onOpenAllClick, "onOpenAllClick");
        Intrinsics.checkNotNullParameter(onTakeAllClick, "onTakeAllClick");
        Intrinsics.checkNotNullParameter(onPrizeClick, "onPrizeClick");
        this.binding = binding;
        this.onClaimClick = onClaimClick;
        this.onOpenAllClick = onOpenAllClick;
        this.onTakeAllClick = onTakeAllClick;
        this.onPrizeClick = onPrizeClick;
        Context context = binding.getRoot().getContext();
        this.context = context;
        this.inflater = LayoutInflater.from(context);
        this.revealedSlots = new LinkedHashSet();
        this.closedViews = new LinkedHashMap();
        this.prizeViews = new LinkedHashMap();
        this.finishFlip = new Runnable() {
            @Override
            public final void run() {
                NewYearGiftsOpenPage.finishFlip$lambda$0(NewYearGiftsOpenPage.this);
            }
        };
        binding.btnAction.getRoot().setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                NewYearGiftsOpenPage.this.onActionClick();
            }
        });
        LinearLayout prizesContainer = binding.prizesContainer;
        Intrinsics.checkNotNullExpressionValue(prizesContainer, "prizesContainer");
        disableClipping(prizesContainer);
        ViewParent parent = binding.prizesContainer.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            disableClipping(viewGroup);
        }
    }

    static final void finishFlip$lambda$0(NewYearGiftsOpenPage newYearGiftsOpenPage) {
        newYearGiftsOpenPage.isFlipping = false;
        NewYearGiftsOpenState newYearGiftsOpenState = newYearGiftsOpenPage.state;
        if (newYearGiftsOpenState != null) {
            newYearGiftsOpenPage.render(newYearGiftsOpenState);
        }
    }

    public final boolean isClaimLocked() {
        return this.isClaimLocked;
    }

    public final void setClaimLocked(boolean z) {
        this.isClaimLocked = z;
        NewYearGiftsOpenState newYearGiftsOpenState = this.state;
        if (newYearGiftsOpenState != null) {
            render(newYearGiftsOpenState);
        }
    }

    public final void render(NewYearGiftsOpenState state) {
        int i;
        Intrinsics.checkNotNullParameter(state, "state");
        NewYearGiftsOpenPageBinding newYearGiftsOpenPageBinding = this.binding;
        this.state = state;
        Long l = this.openingID;
        long openingID = state.getOpeningID();
        if (l == null || l.longValue() != openingID) {
            cancelFlip();
            this.openingID = Long.valueOf(state.getOpeningID());
            this.revealedSlots.clear();
            this.prizeViews.clear();
            ArrayList<NewYearGiftsSlot> arrayList = new ArrayList();
            for (Object obj : state.getSlots()) {
                if (((NewYearGiftsSlot) obj).getReward() != null) {
                    arrayList.add(obj);
                }
            }
            for (NewYearGiftsSlot newYearGiftsSlot : arrayList) {
                this.revealedSlots.add(Integer.valueOf(newYearGiftsSlot.getSlot()));
            }
        }
        if (this.isFlipping) {
            return;
        }
        boolean isAllRevealed = isAllRevealed(state);
        ImageView ivGift = newYearGiftsOpenPageBinding.ivGift;
        Intrinsics.checkNotNullExpressionValue(ivGift, "ivGift");
        NewYearGiftsUiKt.loadNewYearItemIcon(ivGift, state.getGiftItemId());
        NewYearGiftsSlot wonderSlot = state.getWonderSlot();
        boolean z = true;
        int totalSlots = state.getTotalSlots();
        if (wonderSlot != null) {
            totalSlots--;
        }
        if (isAllRevealed) {
            newYearGiftsOpenPageBinding.tvTitle.setText(R.string.new_year_gifts_all_prizes);
            newYearGiftsOpenPageBinding.tvSubtitle.setText(this.context.getResources().getQuantityString(wonderSlot != null ? R.plurals.new_year_gifts_all_prizes_subtitle : R.plurals.new_year_gifts_inside_prizes, totalSlots, Integer.valueOf(totalSlots)));
            newYearGiftsOpenPageBinding.tvHint.setText(R.string.new_year_gifts_prizes_credited);
            newYearGiftsOpenPageBinding.btnAction.tvText.setText(R.string.new_year_gifts_take_all);
        } else {
            newYearGiftsOpenPageBinding.tvTitle.setText(R.string.new_year_gifts_open_title);
            newYearGiftsOpenPageBinding.tvSubtitle.setText(this.context.getResources().getQuantityString(wonderSlot != null ? R.plurals.new_year_gifts_inside_prizes_wonder : R.plurals.new_year_gifts_inside_prizes, totalSlots, Integer.valueOf(totalSlots)));
            TextView textView = newYearGiftsOpenPageBinding.tvHint;
            if (wonderSlot != null) {
                i = R.string.new_year_gifts_hint_wonder;
            } else {
                i = state.getTotalSlots() <= 1 ? R.string.new_year_gifts_hint_single : R.string.new_year_gifts_hint_many;
            }
            textView.setText(i);
            newYearGiftsOpenPageBinding.btnAction.tvText.setText(state.getTotalSlots() <= 1 ? R.string.new_year_gifts_open : R.string.new_year_gifts_open_all);
        }
        NewYearGiftsCandyButton root = newYearGiftsOpenPageBinding.btnAction.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        NewYearGiftsCandyButton newYearGiftsCandyButton = root;
        if (!isAllRevealed && (state.getCompleted() || state.getBusy() || this.isClaimLocked)) {
            z = false;
        }
        NewYearGiftsUiKt.setActionEnabled(newYearGiftsCandyButton, z);
        buildCards(state);
        flipNext(state);
    }

    public final void refreshItems() {
        this.prizeViews.clear();
        NewYearGiftsOpenState newYearGiftsOpenState = this.state;
        if (newYearGiftsOpenState != null) {
            render(newYearGiftsOpenState);
        }
    }

    public final void reset() {
        cancelFlip();
        this.state = null;
        this.openingID = null;
        this.revealedSlots.clear();
        this.closedViews.clear();
        this.prizeViews.clear();
        this.binding.prizesContainer.removeAllViews();
    }

    private final boolean isAllRevealed(NewYearGiftsOpenState newYearGiftsOpenState) {
        if (newYearGiftsOpenState.getCompleted()) {
            List<NewYearGiftsSlot> slots = newYearGiftsOpenState.getSlots();
            if ((slots instanceof Collection) && slots.isEmpty()) {
                return true;
            }
            for (NewYearGiftsSlot newYearGiftsSlot : slots) {
                if (newYearGiftsSlot.getReward() != null && !this.revealedSlots.contains(Integer.valueOf(newYearGiftsSlot.getSlot()))) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    private final void flipNext(NewYearGiftsOpenState newYearGiftsOpenState) {
        Object obj;
        NewYearGiftPrize reward;
        final View view;
        Iterator<T> it = newYearGiftsOpenState.getSlots().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            NewYearGiftsSlot newYearGiftsSlot = (NewYearGiftsSlot) obj;
            if (newYearGiftsSlot.getReward() != null && !this.revealedSlots.contains(Integer.valueOf(newYearGiftsSlot.getSlot()))) {
                break;
            }
        }
        NewYearGiftsSlot newYearGiftsSlot2 = (NewYearGiftsSlot) obj;
        if (newYearGiftsSlot2 == null || (reward = newYearGiftsSlot2.getReward()) == null || (view = this.closedViews.get(Integer.valueOf(newYearGiftsSlot2.getSlot()))) == null) {
            return;
        }
        ViewParent parent = view.getParent();
        final ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup == null) {
            return;
        }
        this.isFlipping = true;
        this.revealedSlots.add(Integer.valueOf(newYearGiftsSlot2.getSlot()));
        view.setOnClickListener(null);
        view.setAlpha(1.0f);
        final View createPrizeView = createPrizeView(newYearGiftsOpenState, newYearGiftsSlot2, reward);
        startFlip(view, 0.0f, 90.0f, false, new Function0() {
            @Override
            public final Object invoke() {
                return NewYearGiftsOpenPage.flipNext$lambda$1(viewGroup, view, createPrizeView, this);
            }
        });
    }

    static final Unit flipNext$lambda$1(ViewGroup viewGroup, View view, View view2, final NewYearGiftsOpenPage newYearGiftsOpenPage) {
        int indexOfChild = viewGroup.indexOfChild(view);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        viewGroup.removeViewAt(indexOfChild);
        viewGroup.addView(view2, indexOfChild, layoutParams);
        newYearGiftsOpenPage.startFlip(view2, -90.0f, 0.0f, true, new Function0() {
            @Override
            public final Object invoke() {
                Unit flipNext$lambda$1$0;
                flipNext$lambda$1$0 = NewYearGiftsOpenPage.flipNext$lambda$1$0(NewYearGiftsOpenPage.this);
                return flipNext$lambda$1$0;
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit flipNext$lambda$1$0(NewYearGiftsOpenPage newYearGiftsOpenPage) {
        newYearGiftsOpenPage.flipAnimator = null;
        newYearGiftsOpenPage.binding.getRoot().postDelayed(newYearGiftsOpenPage.finishFlip, 100L);
        return Unit.INSTANCE;
    }

    private final void startFlip(View view, float f, float f2, boolean z, final Function0<Unit> function0) {
        view.setRotationY(f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, View.ROTATION_Y, f, f2);
        ofFloat.setDuration(200L);
        ofFloat.setInterpolator(z ? new DecelerateInterpolator() : new AccelerateInterpolator());
        ofFloat.addListener(new AnimatorListenerAdapter() {
            private boolean isCancelled;

            @Override
            public void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.isCancelled = true;
            }

            @Override
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (this.isCancelled) {
                    return;
                }
                function0.invoke();
            }
        });
        ofFloat.start();
        this.flipAnimator = ofFloat;
    }

    private final void cancelFlip() {
        this.binding.getRoot().removeCallbacks(this.finishFlip);
        Animator animator = this.flipAnimator;
        if (animator != null) {
            animator.cancel();
        }
        this.flipAnimator = null;
        this.isFlipping = false;
    }

    public final void onActionClick() {
        NewYearGiftsOpenState newYearGiftsOpenState = this.state;
        if (newYearGiftsOpenState == null) {
            return;
        }
        if (newYearGiftsOpenState.getCompleted()) {
            if (this.isFlipping || !isAllRevealed(newYearGiftsOpenState)) {
                return;
            }
            this.onTakeAllClick.invoke();
        } else if (newYearGiftsOpenState.getBusy() || this.isClaimLocked) {
        } else {
            if (newYearGiftsOpenState.getTotalSlots() <= 1) {
                this.onClaimClick.invoke(Integer.valueOf(newYearGiftsOpenState.getNextSlot()));
            } else {
                this.onOpenAllClick.invoke();
            }
        }
    }

    private final boolean canClaim(NewYearGiftsOpenState newYearGiftsOpenState, NewYearGiftsSlot newYearGiftsSlot) {
        return (newYearGiftsOpenState.getCompleted() || newYearGiftsOpenState.getBusy() || this.isClaimLocked || newYearGiftsSlot.getReward() != null || newYearGiftsSlot.getSlot() != newYearGiftsOpenState.getNextSlot()) ? false : true;
    }

    private final void buildCards(NewYearGiftsOpenState newYearGiftsOpenState) {
        int i;
        LinearLayout prizesContainer = this.binding.prizesContainer;
        Intrinsics.checkNotNullExpressionValue(prizesContainer, "prizesContainer");
        prizesContainer.removeAllViews();
        this.closedViews.clear();
        NewYearGiftsSlot wonderSlot = newYearGiftsOpenState.getWonderSlot();
        ArrayList arrayList = new ArrayList();
        for (Object obj : newYearGiftsOpenState.getSlots()) {
            if (!Intrinsics.areEqual((NewYearGiftsSlot) obj, wonderSlot)) {
                arrayList.add(obj);
            }
        }
        ArrayList<NewYearGiftsSlot> arrayList2 = arrayList;
        if (wonderSlot == null) {
            if (arrayList2.size() <= 1) {
                i = ru.mrlargha.commonui.R.dimen._126sdp;
            } else if (arrayList2.size() <= 3) {
                i = ru.mrlargha.commonui.R.dimen._110sdp;
            } else {
                i = arrayList2.size() <= 4 ? ru.mrlargha.commonui.R.dimen._99sdp : ru.mrlargha.commonui.R.dimen._88sdp;
            }
            for (NewYearGiftsSlot newYearGiftsSlot : arrayList2) {
                prizesContainer.addView(createCard(newYearGiftsOpenState, newYearGiftsSlot, i), cardParams(i, ru.mrlargha.commonui.R.dimen._4sdp));
            }
            return;
        }
        Iterable withIndex = CollectionsKt.withIndex(arrayList2);
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : withIndex) {
            if (((IndexedValue) obj2).getIndex() % 4 < 2) {
                arrayList3.add(obj2);
            } else {
                arrayList4.add(obj2);
            }
        }
        Pair pair = new Pair(arrayList3, arrayList4);
        List list = (List) pair.component2();
        List<IndexedValue> list2 = (List) pair.component1();
        ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (IndexedValue indexedValue : list2) {
            arrayList5.add((NewYearGiftsSlot) indexedValue.getValue());
        }
        prizesContainer.addView(createGrid(newYearGiftsOpenState, arrayList5));
        prizesContainer.addView(createWonderCard(newYearGiftsOpenState, wonderSlot), cardParams(ru.mrlargha.commonui.R.dimen._131sdp, ru.mrlargha.commonui.R.dimen._6sdp));
        List<IndexedValue> list3 = list;
        ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
        for (IndexedValue indexedValue2 : list3) {
            arrayList6.add((NewYearGiftsSlot) indexedValue2.getValue());
        }
        prizesContainer.addView(createGrid(newYearGiftsOpenState, arrayList6));
    }

    private final View createGrid(NewYearGiftsOpenState newYearGiftsOpenState, List<NewYearGiftsSlot> list) {
        int i = ru.mrlargha.commonui.R.dimen._62sdp;
        LinearLayout linearLayout = new LinearLayout(this.context);
        linearLayout.setOrientation(1);
        disableClipping(linearLayout);
        for (List<NewYearGiftsSlot> list2 : CollectionsKt.chunked(list, 2)) {
            LinearLayout linearLayout2 = new LinearLayout(this.context);
            linearLayout2.setOrientation(0);
            disableClipping(linearLayout2);
            for (NewYearGiftsSlot newYearGiftsSlot : list2) {
                linearLayout2.addView(createCard(newYearGiftsOpenState, newYearGiftsSlot, i), cardParams(i, ru.mrlargha.commonui.R.dimen._4sdp));
            }
            linearLayout.addView(linearLayout2);
        }
        return linearLayout;
    }

    private final View createCard(NewYearGiftsOpenState newYearGiftsOpenState, NewYearGiftsSlot newYearGiftsSlot, int i) {
        View revealedPrizeView = revealedPrizeView(newYearGiftsOpenState, newYearGiftsSlot);
        if (revealedPrizeView != null) {
            return revealedPrizeView;
        }
        NewYearGiftsClosedItemBinding inflate = NewYearGiftsClosedItemBinding.inflate(this.inflater, this.binding.prizesContainer, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        int color = newYearGiftsSlot.getRarity().getColor();
        CustomCardView card = inflate.card;
        Intrinsics.checkNotNullExpressionValue(card, "card");
        CustomCardView.setBackground$default(card, ColorUtils.setAlphaComponent(color, 77), CLOSED_BACKGROUND, null, null, 12, null);
        inflate.card.setBorder(ColorUtils.setAlphaComponent(color, 153));
        inflate.rarityBar.setBackground(color);
        inflate.tvQuestion.setTextSize(0, this.context.getResources().getDimension(i) * 0.3f);
        CustomCardView root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        bindClosedClick(root, newYearGiftsOpenState, newYearGiftsSlot);
        CustomCardView root2 = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
        return root2;
    }

    private final View createWonderCard(NewYearGiftsOpenState newYearGiftsOpenState, NewYearGiftsSlot newYearGiftsSlot) {
        View revealedPrizeView = revealedPrizeView(newYearGiftsOpenState, newYearGiftsSlot);
        if (revealedPrizeView != null) {
            return revealedPrizeView;
        }
        NewYearGiftsWonderClosedItemBinding inflate = NewYearGiftsWonderClosedItemBinding.inflate(this.inflater, this.binding.prizesContainer, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        FrameLayout root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        bindClosedClick(root, newYearGiftsOpenState, newYearGiftsSlot);
        FrameLayout root2 = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
        return root2;
    }

    private final View revealedPrizeView(NewYearGiftsOpenState newYearGiftsOpenState, NewYearGiftsSlot newYearGiftsSlot) {
        NewYearGiftPrize reward = newYearGiftsSlot.getReward();
        if (reward != null) {
            if (!this.revealedSlots.contains(Integer.valueOf(newYearGiftsSlot.getSlot()))) {
                reward = null;
            }
            if (reward != null) {
                View view = this.prizeViews.get(Integer.valueOf(newYearGiftsSlot.getSlot()));
                if (view == null) {
                    view = createPrizeView(newYearGiftsOpenState, newYearGiftsSlot, reward);
                }
                ViewParent parent = view.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(view);
                }
                return view;
            }
        }
        return null;
    }

    private final View createPrizeView(NewYearGiftsOpenState newYearGiftsOpenState, NewYearGiftsSlot newYearGiftsSlot, final NewYearGiftPrize newYearGiftPrize) {
        CustomCardView root;
        boolean areEqual = Intrinsics.areEqual(newYearGiftsSlot, newYearGiftsOpenState.getWonderSlot());
        LayoutInflater layoutInflater = this.inflater;
        if (areEqual) {
            NewYearGiftsPrizeBigItemBinding inflate = NewYearGiftsPrizeBigItemBinding.inflate(layoutInflater, this.binding.prizesContainer, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            ImageView ivPrize = inflate.ivPrize;
            Intrinsics.checkNotNullExpressionValue(ivPrize, "ivPrize");
            NewYearGiftsUiKt.loadNewYearItemIcon(ivPrize, newYearGiftPrize.getItemId());
            inflate.tvName.setText(NewYearGiftsUiKt.newYearItemName(newYearGiftPrize.getItemId()));
            inflate.tvRarity.setText(newYearGiftPrize.getRarity().getLabel());
            root = inflate.getRoot();
        } else {
            NewYearGiftsPrizeItemBinding inflate2 = NewYearGiftsPrizeItemBinding.inflate(layoutInflater, this.binding.prizesContainer, false);
            Intrinsics.checkNotNullExpressionValue(inflate2, "inflate(...)");
            NewYearGiftsUiKt.bindPrize(inflate2, newYearGiftPrize, true);
            root = inflate2.getRoot();
        }
        Intrinsics.checkNotNull(root);
        root.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                NewYearGiftsOpenPage.this.onPrizeClick.invoke(newYearGiftPrize);
            }
        });
        this.prizeViews.put(Integer.valueOf(newYearGiftsSlot.getSlot()), root);
        return root;
    }

    private final void bindClosedClick(View view, NewYearGiftsOpenState newYearGiftsOpenState, final NewYearGiftsSlot newYearGiftsSlot) {
        this.closedViews.put(Integer.valueOf(newYearGiftsSlot.getSlot()), view);
        view.setAlpha((newYearGiftsSlot.getSlot() != newYearGiftsOpenState.getNextSlot() || newYearGiftsOpenState.getCompleted()) ? 0.6f : 1.0f);
        view.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                NewYearGiftsOpenPage.bindClosedClick$lambda$0(NewYearGiftsOpenPage.this, newYearGiftsSlot, view2);
            }
        });
    }

    static final void bindClosedClick$lambda$0(NewYearGiftsOpenPage newYearGiftsOpenPage, NewYearGiftsSlot newYearGiftsSlot, View view) {
        NewYearGiftsOpenState newYearGiftsOpenState = newYearGiftsOpenPage.state;
        if (newYearGiftsOpenState == null) {
            return;
        }
        if (newYearGiftsOpenState.getTotalSlots() <= 1) {
            newYearGiftsOpenPage.onActionClick();
        } else if (newYearGiftsOpenPage.canClaim(newYearGiftsOpenState, newYearGiftsSlot)) {
            newYearGiftsOpenPage.onClaimClick.invoke(Integer.valueOf(newYearGiftsSlot.getSlot()));
        }
    }

    private final LinearLayout.LayoutParams cardParams(int i, int i2) {
        int dimensionPixelSize = this.context.getResources().getDimensionPixelSize(i);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize);
        int dimensionPixelSize2 = this.context.getResources().getDimensionPixelSize(i2);
        layoutParams.setMargins(dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2);
        return layoutParams;
    }

    private final void disableClipping(ViewGroup viewGroup) {
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u000f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/arizonagames/feature/arizona/newyeargifts/pages/NewYearGiftsOpenPage$Companion;", "", "<init>", "()V", "FLIP_HALF_MS", "", "FLIP_PAUSE_MS", "FLIP_EDGE_ANGLE", "", "GRID_COLUMNS", "", "QUESTION_TEXT_RATIO", "WAITING_SLOT_ALPHA", "CLOSED_BACKGROUND_ALPHA", "CLOSED_BORDER_ALPHA", "CLOSED_BACKGROUND", "getCLOSED_BACKGROUND", "()I", "new-year-gifts"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int getCLOSED_BACKGROUND() {
            return NewYearGiftsOpenPage.CLOSED_BACKGROUND;
        }
    }
}

package ru.mrlargha.feature.rewards_screen;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import coil3.util.UtilsKt;
import com.arizona.common.utils.EasyAnimation;
import com.arizonagames.feature.arizona.santachase.SantaChaseIntroScreen;
import com.miami.game.core.connection.resolver.FirebaseConfigHelper;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
import ru.mrlargha.feature.rewards_screen.databinding.RewardsSetsCardBinding;
import ru.mrlargha.feature.rewards_screen.databinding.RewardsSetsPageBinding;
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 42\u00020\u0001:\u00014BV\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012!\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\b0\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\u000e\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001fJ\u0006\u0010 \u001a\u00020\bJ\u0010\u0010!\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\u001bH\u0002J\u0018\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\fH\u0002J\u0010\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020)H\u0002J\u0010\u0010+\u001a\u00020\b2\u0006\u0010,\u001a\u00020-H\u0002J\u0010\u0010.\u001a\u00020\b2\u0006\u0010/\u001a\u00020\u0016H\u0002J\u0010\u00100\u001a\u00020\b2\u0006\u0010/\u001a\u00020-H\u0002J\u001a\u00101\u001a\u00020\f2\b\u00102\u001a\u0004\u0018\u00010)2\u0006\u00103\u001a\u00020\fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R)\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0017\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001a\u001a\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001c¨\u00065"}, d2 = {"Lru/mrlargha/feature/rewards_screen/RewardSetsPage;", "", "activity", "Landroid/app/Activity;", "parent", "Landroid/view/ViewGroup;", "onBack", "Lkotlin/Function0;", "", "onClose", "onBuy", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "setId", "<init>", "(Landroid/app/Activity;Landroid/view/ViewGroup;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "binding", "Lru/mrlargha/feature/rewards_screen/databinding/RewardsSetsPageBinding;", "buyButtons", "", "Landroid/view/View;", "root", "getRoot", "()Landroid/view/View;", "isShown", "", "()Z", "show", "page", "Lru/mrlargha/feature/rewards_screen/RewardSetsPageInfo;", "hide", "setBuyEnabled", "enabled", "createCard", "Lru/mrlargha/feature/rewards_screen/databinding/RewardsSetsCardBinding;", "set", "Lru/mrlargha/feature/rewards_screen/RewardSetInfo;", SantaChaseIntroScreen.ANNOTATION_ACCENT, "resourceUrl", "", UtilsKt.SCHEME_FILE, "applyTopCrop", "imageView", "Landroid/widget/ImageView;", "roundInsideCard", "view", "roundAll", "parseColor", "value", "fallback", "Companion", "rewards-screen"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class RewardSetsPage {
    public static final Companion Companion = new Companion(null);
    private static final float DISABLED_ALPHA = 0.5f;
    private static final int MAX_ROWS = 4;
    private static final int MAX_SETS = 3;
    private final Activity activity;
    private final RewardsSetsPageBinding binding;
    private final List<View> buyButtons;
    private final Function0<Unit> onBack;
    private final Function1<Integer, Unit> onBuy;
    private final Function0<Unit> onClose;

    public RewardSetsPage(Activity activity, ViewGroup parent, Function0<Unit> onBack, Function0<Unit> onClose, Function1<? super Integer, Unit> onBuy) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        Intrinsics.checkNotNullParameter(onBuy, "onBuy");
        this.activity = activity;
        this.onBack = onBack;
        this.onClose = onClose;
        this.onBuy = onBuy;
        RewardsSetsPageBinding inflate = RewardsSetsPageBinding.inflate(activity.getLayoutInflater(), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        this.buyButtons = new ArrayList();
        getRoot().setVisibility(8);
        EasyAnimation easyAnimation = EasyAnimation.INSTANCE;
        CustomCardView setsBackButton = inflate.setsBackButton;
        Intrinsics.checkNotNullExpressionValue(setsBackButton, "setsBackButton");
        EasyAnimation.animateClick$default(easyAnimation, setsBackButton, 0L, null, new Function0() {
            @Override
            public final Object invoke() {
                return RewardSetsPage._init_$lambda$0(RewardSetsPage.this);
            }
        }, 3, null);
        EasyAnimation easyAnimation2 = EasyAnimation.INSTANCE;
        ImageView setsCloseButton = inflate.setsCloseButton;
        Intrinsics.checkNotNullExpressionValue(setsCloseButton, "setsCloseButton");
        EasyAnimation.animateClick$default(easyAnimation2, setsCloseButton, 0L, null, new Function0() {
            @Override
            public final Object invoke() {
                return RewardSetsPage._init_$lambda$1(RewardSetsPage.this);
            }
        }, 3, null);
    }

    public final View getRoot() {
        FrameLayout root = this.binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    static final Unit _init_$lambda$0(RewardSetsPage rewardSetsPage) {
        rewardSetsPage.onBack.invoke();
        return Unit.INSTANCE;
    }

    static final Unit _init_$lambda$1(RewardSetsPage rewardSetsPage) {
        rewardSetsPage.onClose.invoke();
        return Unit.INSTANCE;
    }

    public final boolean isShown() {
        return getRoot().getVisibility() == 0;
    }

    public final void show(RewardSetsPageInfo page) {
        Intrinsics.checkNotNullParameter(page, "page");
        List<RewardSetInfo> sets = page.getSets();
        if (sets == null) {
            sets = CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : sets) {
            if (((RewardSetInfo) obj).getId() != null) {
                arrayList.add(obj);
            }
        }
        List take = CollectionsKt.take(arrayList, 3);
        int parseColor = parseColor(page.getAccentColor(), this.activity.getColor(R.color.rewards_sets_accent_default));
        TextView textView = this.binding.setsTitle;
        String title = page.getTitle();
        if (title == null) {
            title = "";
        }
        textView.setText(title);
        TextView textView2 = this.binding.setsSubtitle;
        String subtitle = page.getSubtitle();
        textView2.setText(subtitle != null ? subtitle : "");
        TextView textView3 = this.binding.setsSubtitle;
        String subtitle2 = page.getSubtitle();
        textView3.setVisibility((subtitle2 == null || StringsKt.isBlank(subtitle2)) ? 8 : 0);
        this.binding.setsContainer.removeAllViews();
        this.buyButtons.clear();
        int dimensionPixelSize = this.activity.getResources().getDimensionPixelSize(ru.mrlargha.commonui.R.dimen._5sdp);
        int i = 0;
        for (Object obj2 : take) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            RewardsSetsCardBinding createCard = createCard((RewardSetInfo) obj2, parseColor);
            ViewGroup.LayoutParams layoutParams = createCard.getRoot().getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            layoutParams2.leftMargin = i == 0 ? 0 : dimensionPixelSize;
            layoutParams2.rightMargin = i == CollectionsKt.getLastIndex(take) ? 0 : dimensionPixelSize;
            this.binding.setsContainer.addView(createCard.getRoot());
            i = i2;
        }
        getRoot().setVisibility(0);
    }

    public final void hide() {
        getRoot().setVisibility(8);
    }

    private final void setBuyEnabled(boolean z) {
        for (View view : this.buyButtons) {
            view.setEnabled(z);
            view.setAlpha(z ? 1.0f : 0.5f);
        }
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final ru.mrlargha.feature.rewards_screen.databinding.RewardsSetsCardBinding createCard(ru.mrlargha.feature.rewards_screen.RewardSetInfo r18, int r19) {
        /*
            Method dump skipped, instructions count: 538
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.feature.rewards_screen.RewardSetsPage.createCard(ru.mrlargha.feature.rewards_screen.RewardSetInfo, int):ru.mrlargha.feature.rewards_screen.databinding.RewardsSetsCardBinding");
    }

    static final void createCard$lambda$0(RewardSetsPage rewardSetsPage, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.ImageView");
        rewardSetsPage.applyTopCrop((ImageView) view);
    }

    static final Unit createCard$lambda$4(RewardsSetsCardBinding rewardsSetsCardBinding, RewardSetsPage rewardSetsPage, int i) {
        if (rewardsSetsCardBinding.setBuyButton.isEnabled()) {
            rewardSetsPage.setBuyEnabled(false);
            rewardSetsPage.onBuy.invoke(Integer.valueOf(i));
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    private final String resourceUrl(String str) {
        return FirebaseConfigHelper.getProjectResourceUrl$default(FirebaseConfigHelper.INSTANCE, false, 1, null) + RewardsScreen.PATH + str;
    }

    public final void applyTopCrop(ImageView imageView) {
        Drawable drawable = imageView.getDrawable();
        if (drawable == null) {
            return;
        }
        int width = (imageView.getWidth() - imageView.getPaddingLeft()) - imageView.getPaddingRight();
        int height = (imageView.getHeight() - imageView.getPaddingTop()) - imageView.getPaddingBottom();
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (width <= 0 || height <= 0 || intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            return;
        }
        float f = width;
        float f2 = intrinsicWidth;
        float max = Math.max(f / f2, height / intrinsicHeight);
        imageView.setScaleType(ImageView.ScaleType.MATRIX);
        Matrix matrix = new Matrix();
        matrix.setScale(max, max);
        matrix.postTranslate((f - (f2 * max)) / 2.0f, 0.0f);
        imageView.setImageMatrix(matrix);
    }

    private final void roundInsideCard(View view) {
        final float dimension = this.activity.getResources().getDimension(ru.mrlargha.commonui.R.dimen._5sdp);
        view.setOutlineProvider(new ViewOutlineProvider() {
            @Override
            public void getOutline(View view2, Outline outline) {
                Intrinsics.checkNotNullParameter(view2, "view");
                Intrinsics.checkNotNullParameter(outline, "outline");
                outline.setRoundRect(0, 0, view2.getWidth(), view2.getHeight(), dimension);
            }
        });
        view.setClipToOutline(true);
    }

    private final void roundAll(ImageView imageView) {
        final float dimension = this.activity.getResources().getDimension(ru.mrlargha.commonui.R.dimen._3sdp);
        imageView.setOutlineProvider(new ViewOutlineProvider() {
            @Override
            public void getOutline(View view, Outline outline) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(outline, "outline");
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), dimension);
            }
        });
        imageView.setClipToOutline(true);
    }

    private final int parseColor(String str, int i) {
        Integer m9987constructorimpl;
        try {
            Result.Companion companion = Result.Companion;
            RewardSetsPage rewardSetsPage = this;
            m9987constructorimpl = Result.m9987constructorimpl(Integer.valueOf(Color.parseColor(str)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            m9987constructorimpl = Result.m9987constructorimpl(ResultKt.createFailure(th));
        }
        Integer valueOf = Integer.valueOf(i);
        if (Result.m9993isFailureimpl(m9987constructorimpl)) {
            m9987constructorimpl = valueOf;
        }
        return ((Number) m9987constructorimpl).intValue();
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lru/mrlargha/feature/rewards_screen/RewardSetsPage$Companion;", "", "<init>", "()V", "MAX_SETS", "", "MAX_ROWS", "DISABLED_ALPHA", "", "rewards-screen"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

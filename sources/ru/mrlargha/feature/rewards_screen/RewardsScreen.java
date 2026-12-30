package ru.mrlargha.feature.rewards_screen;

import android.app.Activity;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.CountDownTimer;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.OneShotPreDrawListener;
import androidx.core.widget.TextViewCompat;
import com.arizona.common.utils.EasyAnimation;
import com.arizonagames.feature.arizona.newyearmail.ui.MailCardAdapter;
import com.arizonagames.feature.minigames.ashinspection.AshInspectionProtocol;
import com.miami.game.core.connection.resolver.FirebaseConfigHelper;
import com.squareup.picasso.Picasso;
import io.appmetrica.analytics.impl.M2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import ru.mrlargha.commonui.core.SAMPUIElement;
import ru.mrlargha.commonui.core.UIElementAbstractSpawner;
import ru.mrlargha.commonui.core.UIElementID;
import ru.mrlargha.commonui.utils.MapperKt;
import ru.mrlargha.commonui.utils.PicassoLoadSafeKt;
import ru.mrlargha.commonui.utils.UtilsKt;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
import ru.mrlargha.feature.rewards_screen.databinding.RewardsLayoutBinding;
import ru.mrlargha.feature.rewards_screen.databinding.RewardsLayoutItemBinding;
import ru.mrlargha.feature.rewards_screen.databinding.RewardsPosterBinding;
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\f\u0018\u0000 S2\u00020\u0001:\u0002STB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u001bH\u0002J\u0018\u0010\u001f\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u0005H\u0002J\u0010\u0010\"\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020\u000fH\u0002J\b\u0010$\u001a\u00020\u001bH\u0002J\u0010\u0010%\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\b\u0010&\u001a\u00020\u001bH\u0002J\u0010\u0010'\u001a\u00020\u001b2\u0006\u0010(\u001a\u00020)H\u0002J\u0010\u0010*\u001a\u00020\u001b2\u0006\u0010+\u001a\u00020,H\u0002J\u0010\u0010-\u001a\u00020\u001b2\u0006\u0010.\u001a\u00020/H\u0002J\u0010\u00100\u001a\u00020\u001b2\u0006\u0010.\u001a\u00020/H\u0002J(\u00101\u001a\u00020\u001b2\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\u00052\u0006\u00107\u001a\u00020\u000fH\u0002J\u0019\u00108\u001a\u0004\u0018\u00010\u00052\b\u00109\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0002\u0010:J\u0010\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020\u0005H\u0002J\u001a\u0010>\u001a\u00020\u001b2\u0010\u0010?\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010@H\u0002J\u001e\u0010A\u001a\u00020B2\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00050@2\u0006\u0010C\u001a\u00020\u0015H\u0002J \u0010D\u001a\u00020\u001b2\u0006\u0010(\u001a\u00020)2\u0006\u0010E\u001a\u00020F2\u0006\u00109\u001a\u00020\u0005H\u0002J\u0010\u0010G\u001a\u00020\u000f2\u0006\u0010H\u001a\u00020IH\u0002J(\u0010J\u001a\u00020\u001b2\u0006\u0010K\u001a\u0002052\u0006\u0010L\u001a\u00020\u000f2\u0006\u0010M\u001a\u00020\u000f2\u0006\u00109\u001a\u00020\u0005H\u0002J\u0018\u0010N\u001a\u00020\u001b2\u0006\u0010O\u001a\u00020\u000f2\u0006\u0010P\u001a\u00020\u0005H\u0016J\u0010\u0010Q\u001a\u00020\u001b2\u0006\u0010O\u001a\u00020\u000fH\u0002J\b\u0010R\u001a\u00020\u001bH\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0017\u001a\n \u0019*\u0004\u0018\u00010\u00180\u0018X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006U"}, d2 = {"Lru/mrlargha/feature/rewards_screen/RewardsScreen;", "Lru/mrlargha/commonui/core/SAMPUIElement;", "targetActivity", "Landroid/app/Activity;", "backendID", "", "<init>", "(Landroid/app/Activity;I)V", "layout", "Landroidx/constraintlayout/widget/ConstraintLayout;", "binding", "Lru/mrlargha/feature/rewards_screen/databinding/RewardsLayoutBinding;", MailCardAdapter.PAYLOAD_TIMER, "Landroid/os/CountDownTimer;", "path", "", "setsPage", "Lru/mrlargha/feature/rewards_screen/RewardSetsPage;", "poster", "Lru/mrlargha/feature/rewards_screen/databinding/RewardsPosterBinding;", "posterTitleSize", "", "descriptionSize", "defaultTitleTypeface", "Landroid/graphics/Typeface;", "kotlin.jvm.PlatformType", "setVisibility", "", "visible", "", "initPoster", "fitPosterCard", "width", "height", "fitPosterTitle", "title", "fitDescription", "showPoster", "resetContent", "resetItem", "itemBinding", "Lru/mrlargha/feature/rewards_screen/databinding/RewardsLayoutItemBinding;", "clearImage", "imageView", "Landroid/widget/ImageView;", "setRewardScreenInfo", "info", "Lru/mrlargha/feature/rewards_screen/RewardsScreen$Companion$RewardScreenInfo;", "setPosterInfo", "startButtonTimer", "button", "Landroid/view/View;", "buttonText", "Landroid/widget/TextView;", "seconds", "buttonName", "parseColorOrNull", "color", "(Ljava/lang/String;)Ljava/lang/Integer;", "applyRewardsLayout", "Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;", "count", "applyButtonColors", "colors", "", "gradientBackground", "Landroid/graphics/drawable/GradientDrawable;", "radius", "setItemReward", "rewardItem", "Lru/mrlargha/feature/rewards_screen/RewardsScreen$Companion$RewardItem;", "formatTime", "millisUntilFinished", "", "colorizeTextView", "textView", "fullString", "subString", "onBackendMessageHandled", "data", "subId", "showSetsPage", "hideSetsPage", "Companion", "Spawner", "rewards-screen"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class RewardsScreen extends SAMPUIElement {
    private static final int CLICK_BUY_SET = 2;
    private static final int CLICK_CLOSE = 0;
    public static final Companion Companion = new Companion(null);
    private static final int MAX_REWARDS = 4;
    private static final float MIN_DESCRIPTION_SCALE = 0.65f;
    private static final float MIN_POSTER_SCALE = 0.3f;
    private static final float MIN_POSTER_TITLE_SCALE = 0.5f;
    public static final String PATH = "systems/reward_banner/";
    private static final float POSTER_BORDER_DESIGN_PX = 1.5f;
    private static final float POSTER_DESCRIPTION_LINE_HEIGHT = 1.3333334f;
    private static final float POSTER_PARAGRAPH_SPACING = 0.6666667f;
    private static final float POSTER_TITLE_FIT_STEP = 0.98f;
    private static final float POSTER_TITLE_LINE_HEIGHT = 0.9767442f;
    private static final float SDP_PER_DESIGN_PX = 0.2777778f;
    private static final float SHORT_REWARD_WIDTH_PERCENT = 0.2045f;
    private static final float SINGLE_REWARD_WIDTH_PERCENT = 0.5291f;
    private static final int SUB_BANNER = 0;
    private static final int SUB_SETS_PAGE = 1;
    private static final String TAG = "RewardsScreen";
    private static final int TYPE_PIXEL = 7;
    private final RewardsLayoutBinding binding;
    private final Typeface defaultTitleTypeface;
    private final float descriptionSize;
    private final ConstraintLayout layout;
    private final String path;
    private final RewardsPosterBinding poster;
    private final float posterTitleSize;
    private final RewardSetsPage setsPage;
    private CountDownTimer timer;

    public RewardsScreen(Activity targetActivity, final int i) {
        super(targetActivity, i);
        Intrinsics.checkNotNullParameter(targetActivity, "targetActivity");
        View inflate = targetActivity.getLayoutInflater().inflate(R.layout.rewards_layout, (ViewGroup) null);
        Intrinsics.checkNotNull(inflate, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        ConstraintLayout constraintLayout = (ConstraintLayout) inflate;
        this.layout = constraintLayout;
        RewardsLayoutBinding bind = RewardsLayoutBinding.bind(constraintLayout);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.binding = bind;
        this.path = PATH;
        RewardSetsPage rewardSetsPage = new RewardSetsPage(targetActivity, constraintLayout, new Function0() {
            @Override
            public final Object invoke() {
                return RewardsScreen.setsPage$lambda$0(RewardsScreen.this);
            }
        }, new Function0() {
            @Override
            public final Object invoke() {
                return RewardsScreen.setsPage$lambda$1(RewardsScreen.this, i);
            }
        }, new Function1() {
            @Override
            public final Object invoke(Object obj) {
                return RewardsScreen.setsPage$lambda$2(RewardsScreen.this, i, ((Integer) obj).intValue());
            }
        });
        this.setsPage = rewardSetsPage;
        RewardsPosterBinding poster = bind.poster;
        Intrinsics.checkNotNullExpressionValue(poster, "poster");
        this.poster = poster;
        this.posterTitleSize = poster.posterTitle.getTextSize();
        this.descriptionSize = bind.description.getTextSize();
        this.defaultTitleTypeface = bind.title.getTypeface();
        constraintLayout.setClickable(true);
        SAMPUIElement.addViewToConstraintLayout$default(this, constraintLayout, -1, -1, false, 8, null);
        constraintLayout.addView(rewardSetsPage.getRoot(), new ConstraintLayout.LayoutParams(-1, -1));
        EasyAnimation easyAnimation = EasyAnimation.INSTANCE;
        ImageView exitButton = bind.exitButton;
        Intrinsics.checkNotNullExpressionValue(exitButton, "exitButton");
        EasyAnimation.animateClick$default(easyAnimation, exitButton, 0L, null, new Function0() {
            @Override
            public final Object invoke() {
                return RewardsScreen.lambda$0$0(RewardsScreen.this, i);
            }
        }, 3, null);
        EasyAnimation easyAnimation2 = EasyAnimation.INSTANCE;
        LinearLayout actionButton = bind.actionButton;
        Intrinsics.checkNotNullExpressionValue(actionButton, "actionButton");
        EasyAnimation.animateClick$default(easyAnimation2, actionButton, 0L, null, new Function0() {
            @Override
            public final Object invoke() {
                return RewardsScreen.lambda$0$1(RewardsScreen.this, i);
            }
        }, 3, null);
        initPoster();
    }

    static final Unit setsPage$lambda$0(RewardsScreen rewardsScreen) {
        rewardsScreen.hideSetsPage();
        return Unit.INSTANCE;
    }

    static final Unit setsPage$lambda$1(RewardsScreen rewardsScreen, int i) {
        rewardsScreen.getNotifier().clickedWrapper(i, 0, 0);
        return Unit.INSTANCE;
    }

    static final Unit setsPage$lambda$2(RewardsScreen rewardsScreen, int i, int i2) {
        rewardsScreen.getNotifier().clickedWrapper(i, i2, 2);
        return Unit.INSTANCE;
    }

    @Override
    public void setVisibility(boolean z) {
        if (!z) {
            hideSetsPage();
        }
        super.setVisibility(z);
    }

    static final Unit lambda$0$0(RewardsScreen rewardsScreen, int i) {
        rewardsScreen.getNotifier().clickedWrapper(i, 0, 0);
        return Unit.INSTANCE;
    }

    static final Unit lambda$0$1(RewardsScreen rewardsScreen, int i) {
        rewardsScreen.getNotifier().clickedWrapper(i, 0, 1);
        return Unit.INSTANCE;
    }

    private final void initPoster() {
        RewardsPosterBinding rewardsPosterBinding = this.poster;
        EasyAnimation easyAnimation = EasyAnimation.INSTANCE;
        ImageView posterClose = rewardsPosterBinding.posterClose;
        Intrinsics.checkNotNullExpressionValue(posterClose, "posterClose");
        EasyAnimation.animateClick$default(easyAnimation, posterClose, 0L, null, new Function0() {
            @Override
            public final Object invoke() {
                Unit initPoster$lambda$0$0;
                initPoster$lambda$0$0 = RewardsScreen.initPoster$lambda$0$0(RewardsScreen.this);
                return initPoster$lambda$0$0;
            }
        }, 3, null);
        EasyAnimation easyAnimation2 = EasyAnimation.INSTANCE;
        FrameLayout posterButton = rewardsPosterBinding.posterButton;
        Intrinsics.checkNotNullExpressionValue(posterButton, "posterButton");
        EasyAnimation.animateClick$default(easyAnimation2, posterButton, 0L, null, new Function0() {
            @Override
            public final Object invoke() {
                Unit initPoster$lambda$0$1;
                initPoster$lambda$0$1 = RewardsScreen.initPoster$lambda$0$1(RewardsScreen.this);
                return initPoster$lambda$0$1;
            }
        }, 3, null);
        TextViewCompat.setLineHeight(rewardsPosterBinding.posterDescription, MathKt.roundToInt(rewardsPosterBinding.posterDescription.getTextSize() * POSTER_DESCRIPTION_LINE_HEIGHT));
        if (UtilsKt.isArizonaType()) {
            rewardsPosterBinding.posterCard.setForeground(new RewardsPosterBorderDrawable(getTargetActivity().getResources().getDimension(ru.mrlargha.commonui.R.dimen._1sdp) * SDP_PER_DESIGN_PX * 1.5f, getTargetActivity().getResources().getDimension(ru.mrlargha.commonui.R.dimen._4sdp)));
        }
        rewardsPosterBinding.getRoot().addOnLayoutChangeListener(new View.OnLayoutChangeListener() {
            @Override
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                RewardsScreen.initPoster$lambda$0$2(RewardsScreen.this, view, i, i2, i3, i4, i5, i6, i7, i8);
            }
        });
    }

    public static final Unit initPoster$lambda$0$0(RewardsScreen rewardsScreen) {
        rewardsScreen.getNotifier().clickedWrapper(rewardsScreen.getBackendID(), 0, 0);
        return Unit.INSTANCE;
    }

    public static final Unit initPoster$lambda$0$1(RewardsScreen rewardsScreen) {
        rewardsScreen.getNotifier().clickedWrapper(rewardsScreen.getBackendID(), 0, 1);
        return Unit.INSTANCE;
    }

    public static final void initPoster$lambda$0$2(RewardsScreen rewardsScreen, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        rewardsScreen.fitPosterCard(i3 - i, i4 - i2);
    }

    private final void fitPosterCard(int i, int i2) {
        CustomCardView posterCard = this.poster.posterCard;
        Intrinsics.checkNotNullExpressionValue(posterCard, "posterCard");
        float f = posterCard.getLayoutParams().width;
        float f2 = posterCard.getLayoutParams().height;
        if (i <= 0 || i2 <= 0 || f <= 0.0f || f2 <= 0.0f) {
            return;
        }
        float dimension = 2.0f * getTargetActivity().getResources().getDimension(ru.mrlargha.commonui.R.dimen._8sdp);
        float coerceAtLeast = RangesKt.coerceAtLeast(Math.min(1.0f, Math.min((i - dimension) / f, (i2 - dimension) / f2)), 0.3f);
        posterCard.setScaleX(coerceAtLeast);
        posterCard.setScaleY(coerceAtLeast);
    }

    private final void fitPosterTitle(String str) {
        TextView textView = this.poster.posterTitle;
        float f = this.poster.posterContent.getLayoutParams().width - 1.0f;
        TextPaint textPaint = new TextPaint(textView.getPaint());
        List<String> lines = StringsKt.lines(str);
        float f2 = this.posterTitleSize;
        float f3 = 0.5f * f2;
        while (f2 > f3 && fitPosterTitle$lambda$0$widestLine(textPaint, lines, f2) > f) {
            f2 = RangesKt.coerceAtLeast(f2 * POSTER_TITLE_FIT_STEP, f3);
        }
        textView.setTextSize(0, f2);
        TextViewCompat.setLineHeight(textView, MathKt.roundToInt(f2 * POSTER_TITLE_LINE_HEIGHT));
    }

    private static final float fitPosterTitle$lambda$0$widestLine(TextPaint textPaint, List<String> list, float f) {
        textPaint.setTextSize(f);
        Iterator<T> it = list.iterator();
        if (it.hasNext()) {
            float measureText = textPaint.measureText((String) it.next());
            while (it.hasNext()) {
                measureText = Math.max(measureText, textPaint.measureText((String) it.next()));
            }
            return measureText;
        }
        throw new NoSuchElementException();
    }

    private final void fitDescription() {
        final TextView textView = this.binding.description;
        textView.setTextSize(0, this.descriptionSize);
        Intrinsics.checkNotNull(textView);
        textView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() {
            @Override
            public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                Intrinsics.checkNotNullParameter(view, "view");
                view.removeOnLayoutChangeListener(this);
                Intrinsics.checkNotNull(textView);
                final TextView textView2 = textView;
                final TextView textView3 = textView;
                final RewardsScreen rewardsScreen = this;
                Intrinsics.checkNotNullExpressionValue(OneShotPreDrawListener.add(textView2, new Runnable() {
                    @Override
                    public final void run() {
                        float f;
                        float f2;
                        int fitDescription$lambda$0$0$0$textHeight;
                        if (textView3.getWidth() > 0) {
                            TextPaint textPaint = new TextPaint(textView3.getPaint());
                            f = rewardsScreen.descriptionSize;
                            float f3 = f * 0.65f;
                            f2 = rewardsScreen.descriptionSize;
                            while (f2 > f3) {
                                fitDescription$lambda$0$0$0$textHeight = RewardsScreen.fitDescription$lambda$0$0$0$textHeight(textPaint, textView3, f2);
                                if (fitDescription$lambda$0$0$0$textHeight <= textView3.getHeight()) {
                                    break;
                                }
                                f2 = RangesKt.coerceAtLeast(f2 - 1.0f, f3);
                            }
                            textView3.setTextSize(0, f2);
                        }
                    }
                }), "add(...)");
            }
        });
        textView.requestLayout();
    }

    public static final int fitDescription$lambda$0$0$0$textHeight(TextPaint textPaint, TextView textView, float f) {
        textPaint.setTextSize(f);
        return StaticLayout.Builder.obtain(textView.getText(), 0, textView.getText().length(), textPaint, textView.getWidth()).build().getHeight();
    }

    private final void showPoster(boolean z) {
        ConstraintLayout classicContent = this.binding.classicContent;
        Intrinsics.checkNotNullExpressionValue(classicContent, "classicContent");
        classicContent.setVisibility(!z ? 0 : 8);
        FrameLayout root = this.poster.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        root.setVisibility(z ? 0 : 8);
    }

    private final void resetContent() {
        RewardsLayoutBinding rewardsLayoutBinding = this.binding;
        CountDownTimer countDownTimer = this.timer;
        if (countDownTimer != null) {
            if (countDownTimer == null) {
                Intrinsics.throwUninitializedPropertyAccessException(MailCardAdapter.PAYLOAD_TIMER);
                countDownTimer = null;
            }
            countDownTimer.cancel();
        }
        ImageView layoutBg = rewardsLayoutBinding.layoutBg;
        Intrinsics.checkNotNullExpressionValue(layoutBg, "layoutBg");
        clearImage(layoutBg);
        rewardsLayoutBinding.title.setTypeface(this.defaultTitleTypeface);
        rewardsLayoutBinding.title.setText("");
        rewardsLayoutBinding.titleBadge.setVisibility(8);
        rewardsLayoutBinding.titleBadgeText.setText("");
        rewardsLayoutBinding.description.setText("");
        rewardsLayoutBinding.endDateContainer.setVisibility(8);
        rewardsLayoutBinding.endDateText.setText("");
        applyButtonColors(null);
        rewardsLayoutBinding.actionButtonTxt.setText("");
        for (RewardsLayoutItemBinding rewardsLayoutItemBinding : CollectionsKt.listOf((Object[]) new RewardsLayoutItemBinding[]{rewardsLayoutBinding.firstItem, rewardsLayoutBinding.firstLongItem, rewardsLayoutBinding.secondItem, rewardsLayoutBinding.secondLongItem})) {
            resetItem(rewardsLayoutItemBinding);
        }
        applyRewardsLayout(0);
        showPoster(false);
        ImageView posterBg = rewardsLayoutBinding.poster.posterBg;
        Intrinsics.checkNotNullExpressionValue(posterBg, "posterBg");
        clearImage(posterBg);
        rewardsLayoutBinding.poster.posterTitle.setText("");
        rewardsLayoutBinding.poster.posterDescription.setText("");
        rewardsLayoutBinding.poster.posterButtonText.setText("");
    }

    private final void resetItem(RewardsLayoutItemBinding rewardsLayoutItemBinding) {
        ImageView shortPrizeIc = rewardsLayoutItemBinding.shortPrizeIc;
        Intrinsics.checkNotNullExpressionValue(shortPrizeIc, "shortPrizeIc");
        clearImage(shortPrizeIc);
        rewardsLayoutItemBinding.shortPrizeTitle.setText("");
        rewardsLayoutItemBinding.shortPrizeDescription.setText("");
        rewardsLayoutItemBinding.shortPrizeTimeDescription.setText("");
        rewardsLayoutItemBinding.shortPrizeTimeContainer.setVisibility(8);
    }

    private final void clearImage(ImageView imageView) {
        Picasso.get().cancelRequest(imageView);
        imageView.setImageDrawable(null);
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void setRewardScreenInfo(ru.mrlargha.feature.rewards_screen.RewardsScreen.Companion.RewardScreenInfo r21) {
        /*
            Method dump skipped, instructions count: 510
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.feature.rewards_screen.RewardsScreen.setRewardScreenInfo(ru.mrlargha.feature.rewards_screen.RewardsScreen$Companion$RewardScreenInfo):void");
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void setPosterInfo(ru.mrlargha.feature.rewards_screen.RewardsScreen.Companion.RewardScreenInfo r14) {
        /*
            Method dump skipped, instructions count: 419
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.feature.rewards_screen.RewardsScreen.setPosterInfo(ru.mrlargha.feature.rewards_screen.RewardsScreen$Companion$RewardScreenInfo):void");
    }

    private final void startButtonTimer(final View view, final TextView textView, int i, final String str) {
        final Function0 function0 = new Function0() {
            @Override
            public final Object invoke() {
                return RewardsScreen.startButtonTimer$lambda$0(textView, str, view, this);
            }
        };
        if (i <= 0) {
            function0.invoke();
            return;
        }
        final long j = i * 1000;
        CountDownTimer start = new CountDownTimer(j) {
            @Override
            public void onTick(long j2) {
                Activity targetActivity;
                String formatTime;
                TextView textView2 = textView;
                targetActivity = this.getTargetActivity();
                int i2 = R.string.rewards_screen_available_in;
                formatTime = this.formatTime(j2);
                textView2.setText(targetActivity.getString(i2, new Object[]{formatTime}));
                view.setOnClickListener(null);
            }

            @Override
            public void onFinish() {
                function0.invoke();
            }
        }.start();
        Intrinsics.checkNotNullExpressionValue(start, "start(...)");
        this.timer = start;
    }

    static final Unit startButtonTimer$lambda$0(TextView textView, String str, View view, final RewardsScreen rewardsScreen) {
        textView.setText(str);
        EasyAnimation.animateClick$default(EasyAnimation.INSTANCE, view, 0L, null, new Function0() {
            @Override
            public final Object invoke() {
                Unit startButtonTimer$lambda$0$0;
                startButtonTimer$lambda$0$0 = RewardsScreen.startButtonTimer$lambda$0$0(RewardsScreen.this);
                return startButtonTimer$lambda$0$0;
            }
        }, 3, null);
        return Unit.INSTANCE;
    }

    public static final Unit startButtonTimer$lambda$0$0(RewardsScreen rewardsScreen) {
        rewardsScreen.getNotifier().clickedWrapper(rewardsScreen.getBackendID(), 0, 1);
        return Unit.INSTANCE;
    }

    private final Integer parseColorOrNull(String str) {
        String obj;
        Object mNconstructorimpl;
        if (str == null || (obj = StringsKt.trim((CharSequence) str).toString()) == null) {
            return null;
        }
        if (obj.length() <= 0) {
            obj = null;
        }
        if (obj != null) {
            if (!StringsKt.startsWith$default(obj, "#", false, 2, (Object) null)) {
                obj = "#" + obj;
            }
            try {
                Result.Companion companion = Result.Companion;
                RewardsScreen rewardsScreen = this;
                mNconstructorimpl = Result.mNconstructorimpl(Integer.valueOf(Color.parseColor(obj)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                mNconstructorimpl = Result.mNconstructorimpl(ResultKt.createFailure(th));
            }
            return Result.mNisFailureimpl(mNconstructorimpl) ? null : mNconstructorimpl;
        }
        return null;
    }

    private final ConstraintLayout.LayoutParams applyRewardsLayout(int i) {
        RewardsLayoutBinding rewardsLayoutBinding = this.binding;
        int i2 = 0;
        for (Object obj : CollectionsKt.listOf((Object[]) new ConstraintLayout[]{rewardsLayoutBinding.firstItemContainer, rewardsLayoutBinding.firstLongItemContainer, rewardsLayoutBinding.secondItemContainer, rewardsLayoutBinding.secondLongItemContainer})) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ((ConstraintLayout) obj).setVisibility(i2 < i ? 0 : 8);
            i2 = i3;
        }
        ViewGroup.LayoutParams layoutParams = rewardsLayoutBinding.firstItemContainer.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        layoutParams2.matchConstraintPercentWidth = i == 1 ? SINGLE_REWARD_WIDTH_PERCENT : SHORT_REWARD_WIDTH_PERCENT;
        rewardsLayoutBinding.firstItemContainer.setLayoutParams(layoutParams2);
        ViewGroup.LayoutParams layoutParams3 = rewardsLayoutBinding.actionButton.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
        layoutParams4.topToTop = (1 > i || i >= 3) ? R.id.action_button_top_line : R.id.prizes_second_top_line;
        rewardsLayoutBinding.actionButton.setLayoutParams(layoutParams4);
        return layoutParams4;
    }

    private final void applyButtonColors(List<String> list) {
        if (list == null) {
            list = CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            Integer parseColorOrNull = parseColorOrNull(str);
            if (parseColorOrNull != null) {
                arrayList.add(parseColorOrNull);
            }
        }
        ArrayList arrayList2 = arrayList;
        boolean isEmpty = arrayList2.isEmpty();
        RewardsLayoutBinding rewardsLayoutBinding = this.binding;
        if (isEmpty) {
            rewardsLayoutBinding.actionButton.setBackgroundResource(R.drawable.rewards_action_bg);
        } else {
            rewardsLayoutBinding.actionButton.setBackground(gradientBackground(arrayList2, getTargetActivity().getResources().getDimension(ru.mrlargha.commonui.R.dimen._6sdp)));
        }
    }

    private final GradientDrawable gradientBackground(List<Integer> list, float f) {
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, list.size() == 1 ? new int[]{list.get(0).intValue(), list.get(0).intValue()} : CollectionsKt.toIntArray(list));
        gradientDrawable.setCornerRadius(f);
        return gradientDrawable;
    }

    private final void setItemReward(RewardsLayoutItemBinding rewardsLayoutItemBinding, Companion.RewardItem rewardItem, int i) {
        Picasso picasso = Picasso.get();
        Intrinsics.checkNotNullExpressionValue(picasso, "get(...)");
        String image = rewardItem.getImage();
        String str = null;
        if (image != null) {
            if (!Boolean.valueOf(!StringsKt.isBlank(image)).booleanValue()) {
                image = null;
            }
            if (image != null) {
                str = FirebaseConfigHelper.getProjectResourceUrl$default(FirebaseConfigHelper.INSTANCE, false, 1, null) + this.path + "items/" + image;
            }
        }
        PicassoLoadSafeKt.loadSafe(picasso, str).into(rewardsLayoutItemBinding.shortPrizeIc);
        TextView textView = rewardsLayoutItemBinding.shortPrizeTitle;
        String title = rewardItem.getTitle();
        if (title == null) {
            title = "";
        }
        textView.setText(title);
        TextView textView2 = rewardsLayoutItemBinding.shortPrizeDescription;
        String value = rewardItem.getValue();
        textView2.setText(value != null ? value : "");
        String badge = rewardItem.getBadge();
        if (badge != null && badge.length() != 0) {
            rewardsLayoutItemBinding.shortPrizeTimeContainer.setVisibility(0);
            rewardsLayoutItemBinding.shortPrizeTimeContainer.setBackgroundTintList(ColorStateList.valueOf(i));
            rewardsLayoutItemBinding.shortPrizeTimeDescription.setText(rewardItem.getBadge());
        } else {
            rewardsLayoutItemBinding.shortPrizeTimeContainer.setVisibility(8);
        }
        rewardsLayoutItemBinding.shortPrizeIcContainer.setBackground(i);
        rewardsLayoutItemBinding.shortPrize.setBorder(i);
    }

    public final String formatTime(long j) {
        long j2 = j / 1000;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j2 / 60), Long.valueOf(j2 % 60)}, 2));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    private final void colorizeTextView(TextView textView, String str, String str2, int i) {
        String str3 = str;
        int indexOf$default = StringsKt.indexOf$default((CharSequence) str3, str2, 0, false, 6, (Object) null);
        if (str2.length() == 0 || indexOf$default < 0) {
            textView.setText(str3);
            return;
        }
        SpannableString spannableString = new SpannableString(str3);
        spannableString.setSpan(new ForegroundColorSpan(i), indexOf$default, str2.length() + indexOf$default, 33);
        textView.setText(spannableString);
    }

    @Override
    public void onBackendMessageHandled(String data, int i) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (i != 0) {
            if (i != 1) {
                return;
            }
            showSetsPage(data);
            return;
        }
        hideSetsPage();
        resetContent();
        setRewardScreenInfo((Companion.RewardScreenInfo) MapperKt.toModel(data, Companion.RewardScreenInfo.class));
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void showSetsPage(java.lang.String r5) {
        /*
            r4 = this;
            r0 = 0
            kotlin.Result$Companion r1 = kotlin.Result.Companion     // Catch: java.lang.Throwable -> L39
            r1 = r4
            ru.mrlargha.feature.rewards_screen.RewardsScreen r1 = (ru.mrlargha.feature.rewards_screen.RewardsScreen) r1     // Catch: java.lang.Throwable -> L39
            boolean r1 = ru.mrlargha.commonui.utils.MapperKt.isJsonValid(r5)     // Catch: java.lang.Throwable -> L39
            if (r1 == 0) goto L31
            java.lang.String r1 = "null"
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r1)     // Catch: java.lang.Throwable -> L39
            if (r1 != 0) goto L31
            java.lang.String r1 = "{}"
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r1)     // Catch: java.lang.Throwable -> L39
            if (r1 != 0) goto L31
            r1 = r5
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1     // Catch: java.lang.Throwable -> L39
            int r1 = r1.length()     // Catch: java.lang.Throwable -> L39
            if (r1 != 0) goto L26
            goto L31
        L26:
            com.google.gson.Gson r1 = ru.mrlargha.commonui.utils.MapperKt.getGson()     // Catch: com.google.gson.JsonParseException -> L31 java.lang.Throwable -> L39
            java.lang.Class<ru.mrlargha.feature.rewards_screen.RewardSetsPageInfo> r2 = ru.mrlargha.feature.rewards_screen.RewardSetsPageInfo.class
            java.lang.Object r5 = r1.fromJson(r5, r2)     // Catch: com.google.gson.JsonParseException -> L31 java.lang.Throwable -> L39
            goto L32
        L31:
            r5 = r0
        L32:
            ru.mrlargha.feature.rewards_screen.RewardSetsPageInfo r5 = (ru.mrlargha.feature.rewards_screen.RewardSetsPageInfo) r5     // Catch: java.lang.Throwable -> L39
            java.lang.Object r5 = kotlin.Result.mNconstructorimpl(r5)     // Catch: java.lang.Throwable -> L39
            goto L44
        L39:
            r5 = move-exception
            kotlin.Result$Companion r1 = kotlin.Result.Companion
            java.lang.Object r5 = kotlin.ResultKt.createFailure(r5)
            java.lang.Object r5 = kotlin.Result.mNconstructorimpl(r5)
        L44:
            java.lang.Throwable r1 = kotlin.Result.mNexceptionOrNullimpl(r5)
            java.lang.String r2 = "RewardsScreen"
            if (r1 == 0) goto L51
            java.lang.String r3 = "Invalid sets page payload"
            android.util.Log.w(r2, r3, r1)
        L51:
            boolean r1 = kotlin.Result.mNisFailureimpl(r5)
            if (r1 == 0) goto L58
            goto L59
        L58:
            r0 = r5
        L59:
            ru.mrlargha.feature.rewards_screen.RewardSetsPageInfo r0 = (ru.mrlargha.feature.rewards_screen.RewardSetsPageInfo) r0
            if (r0 == 0) goto L93
            java.util.List r5 = r0.getSets()
            if (r5 != 0) goto L67
            java.util.List r5 = kotlin.collections.CollectionsKt.emptyList()
        L67:
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            boolean r1 = r5 instanceof java.util.Collection
            if (r1 == 0) goto L77
            r1 = r5
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L77
            goto L93
        L77:
            java.util.Iterator r5 = r5.iterator()
        L7b:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L93
            java.lang.Object r1 = r5.next()
            ru.mrlargha.feature.rewards_screen.RewardSetInfo r1 = (ru.mrlargha.feature.rewards_screen.RewardSetInfo) r1
            java.lang.Integer r1 = r1.getId()
            if (r1 == 0) goto L7b
            ru.mrlargha.feature.rewards_screen.RewardSetsPage r4 = r4.setsPage
            r4.show(r0)
            return
        L93:
            java.lang.String r4 = "Sets page payload has no sets, staying on banner"
            android.util.Log.w(r2, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.feature.rewards_screen.RewardsScreen.showSetsPage(java.lang.String):void");
    }

    private final void hideSetsPage() {
        this.setsPage.hide();
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u000e\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0002\u001a\u001bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lru/mrlargha/feature/rewards_screen/RewardsScreen$Companion;", "", "<init>", "()V", "PATH", "", "TAG", "SUB_BANNER", "", "SUB_SETS_PAGE", "CLICK_CLOSE", "CLICK_BUY_SET", "MAX_REWARDS", "SHORT_REWARD_WIDTH_PERCENT", "", "SINGLE_REWARD_WIDTH_PERCENT", "TYPE_PIXEL", "MIN_DESCRIPTION_SCALE", "SDP_PER_DESIGN_PX", "POSTER_BORDER_DESIGN_PX", "POSTER_TITLE_LINE_HEIGHT", "POSTER_TITLE_FIT_STEP", "MIN_POSTER_TITLE_SCALE", "POSTER_DESCRIPTION_LINE_HEIGHT", "POSTER_PARAGRAPH_SPACING", "MIN_POSTER_SCALE", "RewardScreenInfo", "RewardItem", "rewards-screen"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B§\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\u0012\b\u0002\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\u0012\b\u0002\u0010\u0011\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\r¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0015J\u000b\u0010%\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0015J\u000b\u0010+\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0013\u0010,\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\rHÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0013\u0010/\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\rHÆ\u0003J®\u0001\u00100\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\u0012\b\u0002\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0012\b\u0002\u0010\u0011\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\rHÆ\u0001¢\u0006\u0002\u00101J\u0014\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00105\u001a\u00020\u0003HÖ\u0081\u0004J\n\u00106\u001a\u00020\u0005HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u001d\u0010\u0015R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u001b\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0018R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0018R\u001b\u0010\u0011\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b#\u0010 ¨\u00067"}, d2 = {"Lru/mrlargha/feature/rewards_screen/RewardsScreen$Companion$RewardScreenInfo;", "", "type", "", M2.g, "", "title", "titleHeaders", "buttonName", "description", AshInspectionProtocol.REASON_TIME, "color", "rewards", "", "Lru/mrlargha/feature/rewards_screen/RewardsScreen$Companion$RewardItem;", "endDateText", "titleBadge", "buttonColors", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getType", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getBackground", "()Ljava/lang/String;", "getTitle", "getTitleHeaders", "getButtonName", "getDescription", "getTime", "getColor", "getRewards", "()Ljava/util/List;", "getEndDateText", "getTitleBadge", "getButtonColors", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lru/mrlargha/feature/rewards_screen/RewardsScreen$Companion$RewardScreenInfo;", "equals", "", "other", "hashCode", "toString", "rewards-screen"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final class RewardScreenInfo {
            private final String background;
            private final List<String> buttonColors;
            private final String buttonName;
            private final String color;
            private final String description;
            private final String endDateText;
            private final List<RewardItem> rewards;
            private final Integer time;
            private final String title;
            private final String titleBadge;
            private final String titleHeaders;
            private final Integer type;

            public RewardScreenInfo() {
                this(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
            }

            public static RewardScreenInfo copy$default(RewardScreenInfo rewardScreenInfo, Integer num, String str, String str2, String str3, String str4, String str5, Integer num2, String str6, List list, String str7, String str8, List list2, int i, Object obj) {
                if ((i & 1) != 0) {
                    num = rewardScreenInfo.type;
                }
                if ((i & 2) != 0) {
                    str = rewardScreenInfo.background;
                }
                if ((i & 4) != 0) {
                    str2 = rewardScreenInfo.title;
                }
                if ((i & 8) != 0) {
                    str3 = rewardScreenInfo.titleHeaders;
                }
                if ((i & 16) != 0) {
                    str4 = rewardScreenInfo.buttonName;
                }
                if ((i & 32) != 0) {
                    str5 = rewardScreenInfo.description;
                }
                if ((i & 64) != 0) {
                    num2 = rewardScreenInfo.time;
                }
                if ((i & 128) != 0) {
                    str6 = rewardScreenInfo.color;
                }
                List<RewardItem> list3 = list;
                if ((i & 256) != 0) {
                    list3 = rewardScreenInfo.rewards;
                }
                if ((i & 512) != 0) {
                    str7 = rewardScreenInfo.endDateText;
                }
                if ((i & 1024) != 0) {
                    str8 = rewardScreenInfo.titleBadge;
                }
                List<String> list4 = list2;
                if ((i & 2048) != 0) {
                    list4 = rewardScreenInfo.buttonColors;
                }
                String str9 = str8;
                List list5 = list4;
                List list6 = list3;
                String str10 = str7;
                Integer num3 = num2;
                String str11 = str6;
                String str12 = str4;
                String str13 = str5;
                return rewardScreenInfo.copy(num, str, str2, str3, str12, str13, num3, str11, list6, str10, str9, list5);
            }

            public final Integer component1() {
                return this.type;
            }

            public final String component10() {
                return this.endDateText;
            }

            public final String component11() {
                return this.titleBadge;
            }

            public final List<String> component12() {
                return this.buttonColors;
            }

            public final String component2() {
                return this.background;
            }

            public final String component3() {
                return this.title;
            }

            public final String component4() {
                return this.titleHeaders;
            }

            public final String component5() {
                return this.buttonName;
            }

            public final String component6() {
                return this.description;
            }

            public final Integer component7() {
                return this.time;
            }

            public final String component8() {
                return this.color;
            }

            public final List<RewardItem> component9() {
                return this.rewards;
            }

            public final RewardScreenInfo copy(Integer num, String str, String str2, String str3, String str4, String str5, Integer num2, String str6, List<RewardItem> list, String str7, String str8, List<String> list2) {
                return new RewardScreenInfo(num, str, str2, str3, str4, str5, num2, str6, list, str7, str8, list2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof RewardScreenInfo) {
                    RewardScreenInfo rewardScreenInfo = (RewardScreenInfo) obj;
                    return Intrinsics.areEqual(this.type, rewardScreenInfo.type) && Intrinsics.areEqual(this.background, rewardScreenInfo.background) && Intrinsics.areEqual(this.title, rewardScreenInfo.title) && Intrinsics.areEqual(this.titleHeaders, rewardScreenInfo.titleHeaders) && Intrinsics.areEqual(this.buttonName, rewardScreenInfo.buttonName) && Intrinsics.areEqual(this.description, rewardScreenInfo.description) && Intrinsics.areEqual(this.time, rewardScreenInfo.time) && Intrinsics.areEqual(this.color, rewardScreenInfo.color) && Intrinsics.areEqual(this.rewards, rewardScreenInfo.rewards) && Intrinsics.areEqual(this.endDateText, rewardScreenInfo.endDateText) && Intrinsics.areEqual(this.titleBadge, rewardScreenInfo.titleBadge) && Intrinsics.areEqual(this.buttonColors, rewardScreenInfo.buttonColors);
                }
                return false;
            }

            public int hashCode() {
                Integer num = this.type;
                int hashCode = (num == null ? 0 : num.hashCode()) * 31;
                String str = this.background;
                int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
                String str2 = this.title;
                int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.titleHeaders;
                int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.buttonName;
                int hashCode5 = (hashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
                String str5 = this.description;
                int hashCode6 = (hashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
                Integer num2 = this.time;
                int hashCode7 = (hashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31;
                String str6 = this.color;
                int hashCode8 = (hashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
                List<RewardItem> list = this.rewards;
                int hashCode9 = (hashCode8 + (list == null ? 0 : list.hashCode())) * 31;
                String str7 = this.endDateText;
                int hashCode10 = (hashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
                String str8 = this.titleBadge;
                int hashCode11 = (hashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
                List<String> list2 = this.buttonColors;
                return hashCode11 + (list2 != null ? list2.hashCode() : 0);
            }

            public String toString() {
                Integer num = this.type;
                String str = this.background;
                String str2 = this.title;
                String str3 = this.titleHeaders;
                String str4 = this.buttonName;
                String str5 = this.description;
                Integer num2 = this.time;
                String str6 = this.color;
                List<RewardItem> list = this.rewards;
                String str7 = this.endDateText;
                String str8 = this.titleBadge;
                return "RewardScreenInfo(type=" + num + ", background=" + str + ", title=" + str2 + ", titleHeaders=" + str3 + ", buttonName=" + str4 + ", description=" + str5 + ", time=" + num2 + ", color=" + str6 + ", rewards=" + list + ", endDateText=" + str7 + ", titleBadge=" + str8 + ", buttonColors=" + this.buttonColors + ")";
            }

            public RewardScreenInfo(Integer num, String str, String str2, String str3, String str4, String str5, Integer num2, String str6, List<RewardItem> list, String str7, String str8, List<String> list2) {
                this.type = num;
                this.background = str;
                this.title = str2;
                this.titleHeaders = str3;
                this.buttonName = str4;
                this.description = str5;
                this.time = num2;
                this.color = str6;
                this.rewards = list;
                this.endDateText = str7;
                this.titleBadge = str8;
                this.buttonColors = list2;
            }

            public RewardScreenInfo(Integer num, String str, String str2, String str3, String str4, String str5, Integer num2, String str6, List list, String str7, String str8, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : num2, (i & 128) != 0 ? null : str6, (i & 256) != 0 ? null : list, (i & 512) != 0 ? null : str7, (i & 1024) != 0 ? null : str8, (i & 2048) != 0 ? null : list2);
            }

            public final Integer getType() {
                return this.type;
            }

            public final String getBackground() {
                return this.background;
            }

            public final String getTitle() {
                return this.title;
            }

            public final String getTitleHeaders() {
                return this.titleHeaders;
            }

            public final String getButtonName() {
                return this.buttonName;
            }

            public final String getDescription() {
                return this.description;
            }

            public final Integer getTime() {
                return this.time;
            }

            public final String getColor() {
                return this.color;
            }

            public final List<RewardItem> getRewards() {
                return this.rewards;
            }

            public final String getEndDateText() {
                return this.endDateText;
            }

            public final String getTitleBadge() {
                return this.titleBadge;
            }

            public final List<String> getButtonColors() {
                return this.buttonColors;
            }
        }

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lru/mrlargha/feature/rewards_screen/RewardsScreen$Companion$RewardItem;", "", "title", "", "value", "badge", "image", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getValue", "getBadge", "getImage", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "rewards-screen"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final class RewardItem {
            private final String badge;
            private final String image;
            private final String title;
            private final String value;

            public RewardItem() {
                this(null, null, null, null, 15, null);
            }

            public static RewardItem copy$default(RewardItem rewardItem, String str, String str2, String str3, String str4, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = rewardItem.title;
                }
                if ((i & 2) != 0) {
                    str2 = rewardItem.value;
                }
                if ((i & 4) != 0) {
                    str3 = rewardItem.badge;
                }
                if ((i & 8) != 0) {
                    str4 = rewardItem.image;
                }
                return rewardItem.copy(str, str2, str3, str4);
            }

            public final String component1() {
                return this.title;
            }

            public final String component2() {
                return this.value;
            }

            public final String component3() {
                return this.badge;
            }

            public final String component4() {
                return this.image;
            }

            public final RewardItem copy(String str, String str2, String str3, String str4) {
                return new RewardItem(str, str2, str3, str4);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof RewardItem) {
                    RewardItem rewardItem = (RewardItem) obj;
                    return Intrinsics.areEqual(this.title, rewardItem.title) && Intrinsics.areEqual(this.value, rewardItem.value) && Intrinsics.areEqual(this.badge, rewardItem.badge) && Intrinsics.areEqual(this.image, rewardItem.image);
                }
                return false;
            }

            public int hashCode() {
                String str = this.title;
                int hashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.value;
                int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.badge;
                int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.image;
                return hashCode3 + (str4 != null ? str4.hashCode() : 0);
            }

            public String toString() {
                String str = this.title;
                String str2 = this.value;
                String str3 = this.badge;
                return "RewardItem(title=" + str + ", value=" + str2 + ", badge=" + str3 + ", image=" + this.image + ")";
            }

            public RewardItem(String str, String str2, String str3, String str4) {
                this.title = str;
                this.value = str2;
                this.badge = str3;
                this.image = str4;
            }

            public RewardItem(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4);
            }

            public final String getTitle() {
                return this.title;
            }

            public final String getValue() {
                return this.value;
            }

            public final String getBadge() {
                return this.badge;
            }

            public final String getImage() {
                return this.image;
            }
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lru/mrlargha/feature/rewards_screen/RewardsScreen$Spawner;", "Lru/mrlargha/commonui/core/UIElementAbstractSpawner;", "<init>", "()V", "create", "Lru/mrlargha/commonui/core/SAMPUIElement;", "targetActivity", "Landroid/app/Activity;", "backendID", "", "correctIds", "", "Lru/mrlargha/commonui/core/UIElementID;", "getCorrectIds", "()Ljava/util/Set;", "rewards-screen"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Spawner extends UIElementAbstractSpawner {
        private final Set<UIElementID> correctIds = SetsKt.setOf(UIElementID.REWARDS_SCREEN);

        @Override
        public SAMPUIElement create(Activity targetActivity, int i) {
            Intrinsics.checkNotNullParameter(targetActivity, "targetActivity");
            return new RewardsScreen(targetActivity, i);
        }

        @Override
        public Set<UIElementID> getCorrectIds() {
            return this.correctIds;
        }
    }
}

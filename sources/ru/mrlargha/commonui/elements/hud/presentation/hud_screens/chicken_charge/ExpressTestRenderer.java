package ru.mrlargha.commonui.elements.hud.presentation.hud_screens.chicken_charge;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.arizona.launcher.UpdateServiceContract;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import ru.mrlargha.commonui.R;
import ru.mrlargha.commonui.core.SAMPUIElement;
import ru.mrlargha.commonui.databinding.HudElementChickenChargeExpressBinding;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 .2\u00020\u0001:\u0001.B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0017J\u000e\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u001aJ\u0006\u0010\u001b\u001a\u00020\u0011J\u0018\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001aH\u0002J\u0018\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\rH\u0002J\u0018\u0010 \u001a\u00020\u00112\u0006\u0010!\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\rH\u0002J\u0018\u0010\"\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\r2\u0006\u0010$\u001a\u00020\rH\u0002J\u0010\u0010%\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u001aH\u0002J\b\u0010&\u001a\u00020\u0011H\u0002J\u0018\u0010'\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020)H\u0002J\u0010\u0010*\u001a\u00020\r2\u0006\u0010+\u001a\u00020\rH\u0002J\u0014\u0010,\u001a\u00020)*\u00020-2\u0006\u0010!\u001a\u00020\rH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lru/mrlargha/commonui/elements/hud/presentation/hud_screens/chicken_charge/ExpressTestRenderer;", "", "binding", "Lru/mrlargha/commonui/databinding/HudElementChickenChargeExpressBinding;", "notifier", "Lru/mrlargha/commonui/core/SAMPUIElement;", "skin", "Lru/mrlargha/commonui/elements/hud/presentation/hud_screens/chicken_charge/ExpressSkin;", "<init>", "(Lru/mrlargha/commonui/databinding/HudElementChickenChargeExpressBinding;Lru/mrlargha/commonui/core/SAMPUIElement;Lru/mrlargha/commonui/elements/hud/presentation/hud_screens/chicken_charge/ExpressSkin;)V", "animator", "Lru/mrlargha/commonui/elements/hud/presentation/hud_screens/chicken_charge/PercentMover;", "lastStage", "", "lastStageTotal", "renderVersion", "showMain", "", "render", "data", "Lru/mrlargha/commonui/elements/hud/presentation/hud_screens/chicken_charge/StageState;", "showResult", CommonUrlParts.MODEL, "Lru/mrlargha/commonui/elements/hud/presentation/hud_screens/chicken_charge/HudChickenChargeResult;", "setVisible", "visible", "", "stopAnimations", "bindAction", "isMoving", "renderZone", "version", "positionPointer", "percent", "renderMarkers", "stage", UpdateServiceContract.BundleKey.TOTAL, "updatePointer", "notifyClose", "updateActionVisual", "alpha", "", "dimen", "resId", "percentToX", "Landroid/view/View;", "Companion", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ExpressTestRenderer {
    @Deprecated
    public static final int CLICK_CLOSE = 92;
    @Deprecated
    public static final int CLICK_START = 90;
    @Deprecated
    public static final int CLICK_STOP = 91;
    @Deprecated
    public static final float DISABLED_ALPHA = 0.2f;
    @Deprecated
    public static final float ENABLED_ALPHA = 1.0f;
    private final PercentMover animator;
    private final HudElementChickenChargeExpressBinding binding;
    private int lastStage;
    private int lastStageTotal;
    private final SAMPUIElement notifier;
    private int renderVersion;
    private final ExpressSkin skin;
    private static final Companion Companion = new Companion(null);
    private static final int MARKER_DONE_COLOR = Color.parseColor("#58B9A5");
    private static final int MARKER_CURRENT_COLOR = -1;
    private static final int MARKER_PENDING_COLOR = Color.parseColor("#3D8278");
    private static final int ACTION_START_BACKGROUND = Color.parseColor("#000B22");
    private static final int ACTION_START_BACKGROUND_SECOND = Color.parseColor("#1C692D");
    private static final int ACTION_START_BORDER = Color.parseColor("#50DA59");
    private static final int ACTION_STOP_BACKGROUND = Color.parseColor("#000B22");

    public ExpressTestRenderer(HudElementChickenChargeExpressBinding binding, SAMPUIElement notifier, ExpressSkin skin) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(notifier, "notifier");
        Intrinsics.checkNotNullParameter(skin, "skin");
        this.binding = binding;
        this.notifier = notifier;
        this.skin = skin;
        FrameLayout expressProgress = binding.expressProgress;
        Intrinsics.checkNotNullExpressionValue(expressProgress, "expressProgress");
        ImageView expressPointer = binding.expressPointer;
        Intrinsics.checkNotNullExpressionValue(expressPointer, "expressPointer");
        this.animator = new PercentMover(expressProgress, expressPointer);
    }

    public ExpressTestRenderer(HudElementChickenChargeExpressBinding hudElementChickenChargeExpressBinding, SAMPUIElement sAMPUIElement, ExpressSkin expressSkin, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(hudElementChickenChargeExpressBinding, sAMPUIElement, (i & 4) != 0 ? ExpressSkin.Companion.getEXPRESS() : expressSkin);
    }

    public final void showMain() {
        HudElementChickenChargeExpressBinding hudElementChickenChargeExpressBinding = this.binding;
        this.renderVersion++;
        this.animator.stop(false);
        this.lastStage = 0;
        this.lastStageTotal = 0;
        FrameLayout root = hudElementChickenChargeExpressBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        root.setVisibility(0);
        hudElementChickenChargeExpressBinding.expressHeader.setAlpha(1.0f);
        hudElementChickenChargeExpressBinding.expressProgress.setAlpha(1.0f);
        hudElementChickenChargeExpressBinding.expressAccuracy.setAlpha(1.0f);
        hudElementChickenChargeExpressBinding.expressRound.setText(this.skin.getRoundInitialRes());
        hudElementChickenChargeExpressBinding.expressInstruction.setText(this.skin.getInstructionIdleRes());
        hudElementChickenChargeExpressBinding.expressAccuracyValue.setText(R.string.chicken_charge_express_chance_initial);
        TextView expressResultSummary = hudElementChickenChargeExpressBinding.expressResultSummary;
        Intrinsics.checkNotNullExpressionValue(expressResultSummary, "expressResultSummary");
        expressResultSummary.setVisibility(8);
        TextView expressResultTitle = hudElementChickenChargeExpressBinding.expressResultTitle;
        Intrinsics.checkNotNullExpressionValue(expressResultTitle, "expressResultTitle");
        expressResultTitle.setVisibility(8);
        hudElementChickenChargeExpressBinding.expressMarkers.removeAllViews();
        LinearLayout expressMarkers = hudElementChickenChargeExpressBinding.expressMarkers;
        Intrinsics.checkNotNullExpressionValue(expressMarkers, "expressMarkers");
        expressMarkers.setVisibility(8);
        LinearLayout expressMarkers2 = hudElementChickenChargeExpressBinding.expressMarkers;
        Intrinsics.checkNotNullExpressionValue(expressMarkers2, "expressMarkers");
        LinearLayout linearLayout = expressMarkers2;
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = 0;
            linearLayout.setLayoutParams(layoutParams);
            hudElementChickenChargeExpressBinding.expressZone.setTranslationX(0.0f);
            FrameLayout expressZone = hudElementChickenChargeExpressBinding.expressZone;
            Intrinsics.checkNotNullExpressionValue(expressZone, "expressZone");
            FrameLayout frameLayout = expressZone;
            ViewGroup.LayoutParams layoutParams2 = frameLayout.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.width = 0;
                frameLayout.setLayoutParams(layoutParams2);
                hudElementChickenChargeExpressBinding.expressPointer.setTranslationX(0.0f);
                updatePointer(false);
                updateActionVisual(false, 1.0f);
                hudElementChickenChargeExpressBinding.expressActionHit.setEnabled(false);
                hudElementChickenChargeExpressBinding.expressActionHit.setClickable(false);
                hudElementChickenChargeExpressBinding.expressActionHit.setContentDescription(hudElementChickenChargeExpressBinding.getRoot().getContext().getString(this.skin.getStartDescriptionRes()));
                hudElementChickenChargeExpressBinding.expressCloseHit.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        ExpressTestRenderer.this.notifyClose();
                    }
                });
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    public final void render(StageState data) {
        Intrinsics.checkNotNullParameter(data, "data");
        HudElementChickenChargeExpressBinding hudElementChickenChargeExpressBinding = this.binding;
        boolean z = true;
        int i = this.renderVersion + 1;
        this.renderVersion = i;
        FrameLayout root = hudElementChickenChargeExpressBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        root.setVisibility(0);
        hudElementChickenChargeExpressBinding.expressHeader.setAlpha(1.0f);
        hudElementChickenChargeExpressBinding.expressProgress.setAlpha(1.0f);
        hudElementChickenChargeExpressBinding.expressAccuracy.setAlpha(1.0f);
        TextView expressResultSummary = hudElementChickenChargeExpressBinding.expressResultSummary;
        Intrinsics.checkNotNullExpressionValue(expressResultSummary, "expressResultSummary");
        expressResultSummary.setVisibility(8);
        TextView expressResultTitle = hudElementChickenChargeExpressBinding.expressResultTitle;
        Intrinsics.checkNotNullExpressionValue(expressResultTitle, "expressResultTitle");
        expressResultTitle.setVisibility(8);
        this.lastStage = data.getStage();
        this.lastStageTotal = data.getStageTotal();
        hudElementChickenChargeExpressBinding.expressRound.setText(hudElementChickenChargeExpressBinding.getRoot().getContext().getString(this.skin.getRoundFormatRes(), Integer.valueOf(data.getStage()), Integer.valueOf(data.getStageTotal())));
        renderMarkers(data.getStage(), data.getStageTotal());
        StageUserInfo stageUserInfo = (StageUserInfo) CollectionsKt.getOrNull(data.getInfoUser(), 0);
        hudElementChickenChargeExpressBinding.expressAccuracyValue.setText(hudElementChickenChargeExpressBinding.getRoot().getContext().getString(R.string.chicken_charge_chance_value, Integer.valueOf(stageUserInfo != null ? stageUserInfo.getChance() : 0)));
        renderZone(data, i);
        PercentMover percentMover = this.animator;
        if (stageUserInfo == null) {
            percentMover.stop(false);
            hudElementChickenChargeExpressBinding.expressPointer.setTranslationX(0.0f);
            hudElementChickenChargeExpressBinding.expressInstruction.setText(this.skin.getInstructionIdleRes());
            updatePointer(false);
            bindAction(data, false);
            return;
        }
        percentMover.setCurrentPercent(stageUserInfo.getCurrentPosition());
        positionPointer(stageUserInfo.getCurrentPosition(), i);
        if (stageUserInfo.getMoving() != 1 || data.isMyState() != 1) {
            z = false;
        }
        TextView textView = hudElementChickenChargeExpressBinding.expressInstruction;
        ExpressSkin expressSkin = this.skin;
        textView.setText(z ? expressSkin.getInstructionMovingRes() : expressSkin.getInstructionIdleRes());
        updatePointer(z);
        PercentMover percentMover2 = this.animator;
        if (z) {
            PercentMover.start$default(percentMover2, data.getSpeed(), 0L, 2, null);
        } else {
            percentMover2.stop(false);
        }
        bindAction(data, z);
        hudElementChickenChargeExpressBinding.expressCloseHit.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                ExpressTestRenderer.this.notifyClose();
            }
        });
    }

    public final void showResult(HudChickenChargeResult model) {
        Intrinsics.checkNotNullParameter(model, "model");
        HudElementChickenChargeExpressBinding hudElementChickenChargeExpressBinding = this.binding;
        this.renderVersion++;
        this.animator.stop(false);
        FrameLayout root = hudElementChickenChargeExpressBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        root.setVisibility(0);
        hudElementChickenChargeExpressBinding.expressHeader.setAlpha(this.skin.getResultContentAlpha());
        hudElementChickenChargeExpressBinding.expressProgress.setAlpha(this.skin.getResultContentAlpha());
        hudElementChickenChargeExpressBinding.expressAccuracy.setAlpha(this.skin.getResultContentAlpha());
        hudElementChickenChargeExpressBinding.expressAccuracyValue.setText(hudElementChickenChargeExpressBinding.getRoot().getContext().getString(R.string.chicken_charge_chance_value, Integer.valueOf(model.getChance())));
        boolean z = model.getSuccess() == 1;
        TextView textView = hudElementChickenChargeExpressBinding.expressResultSummary;
        Function5<Context, Boolean, Integer, Integer, Integer, String> summary = this.skin.getSummary();
        Context context = hudElementChickenChargeExpressBinding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        textView.setText(summary.invoke(context, Boolean.valueOf(z), Integer.valueOf(this.lastStage), Integer.valueOf(this.lastStageTotal), Integer.valueOf(model.getChance())));
        TextView textView2 = hudElementChickenChargeExpressBinding.expressResultTitle;
        Context context2 = hudElementChickenChargeExpressBinding.getRoot().getContext();
        ExpressSkin expressSkin = this.skin;
        textView2.setText(context2.getString(z ? expressSkin.getSuccessTitleRes() : expressSkin.getFailTitleRes()));
        TextView textView3 = hudElementChickenChargeExpressBinding.expressResultTitle;
        ExpressSkin expressSkin2 = this.skin;
        textView3.setTextColor(z ? expressSkin2.getResultSuccessColor() : expressSkin2.getResultFailColor());
        updatePointer(false);
        TextView expressResultSummary = hudElementChickenChargeExpressBinding.expressResultSummary;
        Intrinsics.checkNotNullExpressionValue(expressResultSummary, "expressResultSummary");
        expressResultSummary.setVisibility(0);
        TextView expressResultTitle = hudElementChickenChargeExpressBinding.expressResultTitle;
        Intrinsics.checkNotNullExpressionValue(expressResultTitle, "expressResultTitle");
        expressResultTitle.setVisibility(0);
        updateActionVisual(true, 1.0f);
        hudElementChickenChargeExpressBinding.expressActionHit.setEnabled(false);
        hudElementChickenChargeExpressBinding.expressActionHit.setClickable(false);
        hudElementChickenChargeExpressBinding.expressActionHit.setContentDescription(hudElementChickenChargeExpressBinding.getRoot().getContext().getString(this.skin.getStopDescriptionRes()));
        hudElementChickenChargeExpressBinding.expressCloseHit.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                ExpressTestRenderer.this.notifyClose();
            }
        });
    }

    public final void setVisible(boolean z) {
        FrameLayout root = this.binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        root.setVisibility(z ? 0 : 8);
    }

    public final void stopAnimations() {
        this.renderVersion++;
        this.animator.stop(false);
        this.binding.expressActionHit.setEnabled(false);
        this.binding.expressActionHit.setClickable(false);
    }

    private final void bindAction(final StageState stageState, boolean z) {
        HudElementChickenChargeExpressBinding hudElementChickenChargeExpressBinding = this.binding;
        boolean z2 = stageState.isMyState() == 1;
        updateActionVisual(z, z2 ? 1.0f : 0.2f);
        hudElementChickenChargeExpressBinding.expressActionHit.setEnabled(z2);
        hudElementChickenChargeExpressBinding.expressActionHit.setClickable(z2);
        View view = hudElementChickenChargeExpressBinding.expressActionHit;
        Context context = hudElementChickenChargeExpressBinding.getRoot().getContext();
        ExpressSkin expressSkin = this.skin;
        view.setContentDescription(context.getString(z ? expressSkin.getStopDescriptionRes() : expressSkin.getStartDescriptionRes()));
        hudElementChickenChargeExpressBinding.expressActionHit.setOnClickListener(null);
        if (z2) {
            if (z) {
                hudElementChickenChargeExpressBinding.expressActionHit.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view2) {
                        ExpressTestRenderer.bindAction$lambda$0$0(ExpressTestRenderer.this, stageState, view2);
                    }
                });
            } else {
                hudElementChickenChargeExpressBinding.expressActionHit.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view2) {
                        ExpressTestRenderer.bindAction$lambda$0$1(ExpressTestRenderer.this, view2);
                    }
                });
            }
        }
    }

    public static final void bindAction$lambda$0$0(ExpressTestRenderer expressTestRenderer, StageState stageState, View view) {
        float stop$default = PercentMover.stop$default(expressTestRenderer.animator, false, 1, null);
        float start = stageState.getWidth() != 0 ? ((stop$default - stageState.getStart()) / stageState.getWidth()) * 100.0f : 0.0f;
        expressTestRenderer.notifier.notifyClick(91, 91, MathKt.roundToInt(stop$default) + ", " + MathKt.roundToInt(start));
    }

    public static final void bindAction$lambda$0$1(ExpressTestRenderer expressTestRenderer, View view) {
        SAMPUIElement.notifyClick$default(expressTestRenderer.notifier, 90, 90, null, 4, null);
    }

    private final void renderZone(final StageState stageState, final int i) {
        final HudElementChickenChargeExpressBinding hudElementChickenChargeExpressBinding = this.binding;
        FrameLayout expressProgress = hudElementChickenChargeExpressBinding.expressProgress;
        Intrinsics.checkNotNullExpressionValue(expressProgress, "expressProgress");
        FrameLayout frameLayout = expressProgress;
        if (frameLayout.isLaidOut() && !frameLayout.isLayoutRequested()) {
            if (i == this.renderVersion) {
                float width = hudElementChickenChargeExpressBinding.expressProgress.getWidth();
                if (width > 0.0f) {
                    hudElementChickenChargeExpressBinding.expressZone.setTranslationX((stageState.getStart() * width) / 100.0f);
                    FrameLayout expressZone = hudElementChickenChargeExpressBinding.expressZone;
                    Intrinsics.checkNotNullExpressionValue(expressZone, "expressZone");
                    FrameLayout frameLayout2 = expressZone;
                    ViewGroup.LayoutParams layoutParams = frameLayout2.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.width = RangesKt.coerceAtLeast(MathKt.roundToInt((width * stageState.getWidth()) / 100.0f), 1);
                        frameLayout2.setLayoutParams(layoutParams);
                        return;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
                return;
            }
            return;
        }
        frameLayout.addOnLayoutChangeListener(new View.OnLayoutChangeListener() {
            @Override
            public void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                Intrinsics.checkNotNullParameter(view, "view");
                view.removeOnLayoutChangeListener(this);
                if (i == this.renderVersion) {
                    float width2 = hudElementChickenChargeExpressBinding.expressProgress.getWidth();
                    if (width2 > 0.0f) {
                        hudElementChickenChargeExpressBinding.expressZone.setTranslationX((stageState.getStart() * width2) / 100.0f);
                        FrameLayout expressZone2 = hudElementChickenChargeExpressBinding.expressZone;
                        Intrinsics.checkNotNullExpressionValue(expressZone2, "expressZone");
                        FrameLayout frameLayout3 = expressZone2;
                        ViewGroup.LayoutParams layoutParams2 = frameLayout3.getLayoutParams();
                        if (layoutParams2 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                        }
                        layoutParams2.width = RangesKt.coerceAtLeast(MathKt.roundToInt((width2 * stageState.getWidth()) / 100.0f), 1);
                        frameLayout3.setLayoutParams(layoutParams2);
                    }
                }
            }
        });
    }

    private final void positionPointer(final int i, final int i2) {
        final HudElementChickenChargeExpressBinding hudElementChickenChargeExpressBinding = this.binding;
        FrameLayout expressProgress = hudElementChickenChargeExpressBinding.expressProgress;
        Intrinsics.checkNotNullExpressionValue(expressProgress, "expressProgress");
        FrameLayout frameLayout = expressProgress;
        if (frameLayout.isLaidOut() && !frameLayout.isLayoutRequested()) {
            if (i2 == this.renderVersion) {
                ImageView imageView = hudElementChickenChargeExpressBinding.expressPointer;
                FrameLayout expressProgress2 = hudElementChickenChargeExpressBinding.expressProgress;
                Intrinsics.checkNotNullExpressionValue(expressProgress2, "expressProgress");
                imageView.setTranslationX(percentToX(expressProgress2, i));
                return;
            }
            return;
        }
        frameLayout.addOnLayoutChangeListener(new View.OnLayoutChangeListener() {
            @Override
            public void onLayoutChange(View view, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
                Intrinsics.checkNotNullParameter(view, "view");
                view.removeOnLayoutChangeListener(this);
                if (i2 == this.renderVersion) {
                    ImageView imageView2 = hudElementChickenChargeExpressBinding.expressPointer;
                    ExpressTestRenderer expressTestRenderer = this;
                    FrameLayout expressProgress3 = hudElementChickenChargeExpressBinding.expressProgress;
                    Intrinsics.checkNotNullExpressionValue(expressProgress3, "expressProgress");
                    imageView2.setTranslationX(expressTestRenderer.percentToX(expressProgress3, i));
                }
            }
        });
    }

    private final void renderMarkers(int i, int i2) {
        int i3;
        HudElementChickenChargeExpressBinding hudElementChickenChargeExpressBinding = this.binding;
        int coerceAtLeast = RangesKt.coerceAtLeast(i2, 1);
        if (hudElementChickenChargeExpressBinding.expressMarkers.getChildCount() != coerceAtLeast) {
            hudElementChickenChargeExpressBinding.expressMarkers.removeAllViews();
            for (int i4 = 0; i4 < coerceAtLeast; i4++) {
                View view = new View(hudElementChickenChargeExpressBinding.getRoot().getContext());
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(dimen(R.dimen._5sdp), dimen(R.dimen._2sdp));
                if (i4 > 0) {
                    layoutParams.setMarginStart(dimen(R.dimen._2sdp));
                }
                view.setLayoutParams(layoutParams);
                hudElementChickenChargeExpressBinding.expressMarkers.addView(view);
            }
        }
        LinearLayout expressMarkers = hudElementChickenChargeExpressBinding.expressMarkers;
        Intrinsics.checkNotNullExpressionValue(expressMarkers, "expressMarkers");
        LinearLayout linearLayout = expressMarkers;
        ViewGroup.LayoutParams layoutParams2 = linearLayout.getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.width = (dimen(R.dimen._5sdp) * coerceAtLeast) + (dimen(R.dimen._2sdp) * RangesKt.coerceAtLeast(coerceAtLeast - 1, 0));
            linearLayout.setLayoutParams(layoutParams2);
            LinearLayout expressMarkers2 = hudElementChickenChargeExpressBinding.expressMarkers;
            Intrinsics.checkNotNullExpressionValue(expressMarkers2, "expressMarkers");
            expressMarkers2.setVisibility(this.skin.getShowMarkers() ? 0 : 8);
            int coerceAtLeast2 = RangesKt.coerceAtLeast(i - 1, 0);
            int childCount = hudElementChickenChargeExpressBinding.expressMarkers.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                if (i5 < coerceAtLeast2) {
                    i3 = MARKER_DONE_COLOR;
                } else if (i5 == coerceAtLeast2) {
                    i3 = MARKER_CURRENT_COLOR;
                } else {
                    i3 = MARKER_PENDING_COLOR;
                }
                hudElementChickenChargeExpressBinding.expressMarkers.getChildAt(i5).setBackgroundColor(i3);
            }
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    private final void updatePointer(boolean z) {
        ExpressSkin expressSkin = this.skin;
        int pointerMovingRes = z ? expressSkin.getPointerMovingRes() : expressSkin.getPointerIdleRes();
        if (pointerMovingRes != 0) {
            this.binding.expressPointer.setImageResource(pointerMovingRes);
        }
    }

    public final void notifyClose() {
        SAMPUIElement.notifyClick$default(this.notifier, 92, 92, null, 4, null);
    }

    private final void updateActionVisual(boolean z, float f) {
        int i;
        int i2;
        HudElementChickenChargeExpressBinding hudElementChickenChargeExpressBinding = this.binding;
        CustomCardView expressActionBackground = hudElementChickenChargeExpressBinding.expressActionBackground;
        Intrinsics.checkNotNullExpressionValue(expressActionBackground, "expressActionBackground");
        CustomCardView.setBackground$default(expressActionBackground, !z ? ACTION_START_BACKGROUND : ACTION_STOP_BACKGROUND, !z ? ACTION_START_BACKGROUND_SECOND : this.skin.getActionStopBackgroundSecond(), null, null, 12, null);
        hudElementChickenChargeExpressBinding.expressActionBackground.setBorder(!z ? ACTION_START_BORDER : this.skin.getActionStopBorder());
        ImageView imageView = hudElementChickenChargeExpressBinding.expressActionIcon;
        if (!z) {
            i = R.drawable.hud_chicken_charge_express_start_icon;
        } else {
            i = R.drawable.hud_chicken_charge_express_stop_icon;
        }
        imageView.setImageResource(i);
        TextView textView = hudElementChickenChargeExpressBinding.expressActionLabel;
        if (!z) {
            i2 = R.string.chicken_charge_start;
        } else {
            i2 = R.string.chicken_charge_stop;
        }
        textView.setText(i2);
        hudElementChickenChargeExpressBinding.expressActionBackground.setAlpha(f);
        hudElementChickenChargeExpressBinding.expressActionIcon.setAlpha(f);
        hudElementChickenChargeExpressBinding.expressActionLabel.setAlpha(f);
    }

    private final int dimen(int i) {
        return this.binding.getRoot().getResources().getDimensionPixelSize(i);
    }

    public final float percentToX(View view, int i) {
        return (view.getWidth() * i) / 100.0f;
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0011\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0010\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\u0012\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0011\u0010\u0014\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\rR\u0011\u0010\u0016\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\rR\u0011\u0010\u0018\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\r¨\u0006\u001a"}, d2 = {"Lru/mrlargha/commonui/elements/hud/presentation/hud_screens/chicken_charge/ExpressTestRenderer$Companion;", "", "<init>", "()V", "CLICK_START", "", "CLICK_STOP", "CLICK_CLOSE", "ENABLED_ALPHA", "", "DISABLED_ALPHA", "MARKER_DONE_COLOR", "getMARKER_DONE_COLOR", "()I", "MARKER_CURRENT_COLOR", "getMARKER_CURRENT_COLOR", "MARKER_PENDING_COLOR", "getMARKER_PENDING_COLOR", "ACTION_START_BACKGROUND", "getACTION_START_BACKGROUND", "ACTION_START_BACKGROUND_SECOND", "getACTION_START_BACKGROUND_SECOND", "ACTION_START_BORDER", "getACTION_START_BORDER", "ACTION_STOP_BACKGROUND", "getACTION_STOP_BACKGROUND", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int getMARKER_DONE_COLOR() {
            return ExpressTestRenderer.MARKER_DONE_COLOR;
        }

        public final int getMARKER_CURRENT_COLOR() {
            return ExpressTestRenderer.MARKER_CURRENT_COLOR;
        }

        public final int getMARKER_PENDING_COLOR() {
            return ExpressTestRenderer.MARKER_PENDING_COLOR;
        }

        public final int getACTION_START_BACKGROUND() {
            return ExpressTestRenderer.ACTION_START_BACKGROUND;
        }

        public final int getACTION_START_BACKGROUND_SECOND() {
            return ExpressTestRenderer.ACTION_START_BACKGROUND_SECOND;
        }

        public final int getACTION_START_BORDER() {
            return ExpressTestRenderer.ACTION_START_BORDER;
        }

        public final int getACTION_STOP_BACKGROUND() {
            return ExpressTestRenderer.ACTION_STOP_BACKGROUND;
        }
    }
}

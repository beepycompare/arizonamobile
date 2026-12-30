package com.arizonagames.feature.minigames.atm;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.arizona.launcher.updater.apk.LauncherApkNetworkPolicy;
import com.arizonagames.feature.minigames.atm.databinding.AtmScreenBinding;
import com.arizonagames.feature.minigames.atm.databinding.AtmScreenChickenBinding;
import com.arizonagames.feature.minigames.atm.databinding.AtmScreenEvidenceBinding;
import com.arizonagames.feature.minigames.atm.databinding.AtmScreenLampsBinding;
import com.arizonagames.feature.minigames.atm.databinding.AtmScreenSealsBinding;
import com.google.gson.JsonParseException;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.random.Random;
import kotlin.ranges.RangesKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import ru.mrlargha.commonui.core.SAMPUIElement;
import ru.mrlargha.commonui.core.UIElementAbstractSpawner;
import ru.mrlargha.commonui.core.UIElementID;
import ru.mrlargha.commonui.core.cache.UIElementEvictionReason;
import ru.mrlargha.commonui.utils.MapperKt;
import ru.mrlargha.commonui.utils.MinigameSoundPlayer;
import ru.mrlargha.commonui.utils.MinigameSoundSet;
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 i2\u00020\u0001:\u0002hiB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010#\u001a\u00020$H\u0002J\b\u0010%\u001a\u00020$H\u0002J\u0018\u0010&\u001a\u00020$2\u0006\u0010'\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\"H\u0002J\b\u0010)\u001a\u00020$H\u0002J\u0018\u0010*\u001a\u00020$2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020,H\u0002J\u0018\u0010.\u001a\u00020$2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020,H\u0002J\b\u0010/\u001a\u00020,H\u0002J\u0018\u00100\u001a\u00020$2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020,H\u0002J\u0010\u00101\u001a\u00020$2\u0006\u0010'\u001a\u00020\u0013H\u0002J\u0014\u00102\u001a\u00020$2\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u0013H\u0002J\u0010\u00104\u001a\u00020$2\u0006\u0010'\u001a\u00020\u0013H\u0002J\n\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0002J\u0010\u00105\u001a\u00020$2\u0006\u0010'\u001a\u00020\u0013H\u0002J\u0010\u00106\u001a\u00020$2\u0006\u0010'\u001a\u00020\u0013H\u0002J\b\u00107\u001a\u00020$H\u0002J\b\u00108\u001a\u00020$H\u0002J&\u00109\u001a\u00020$2\u0006\u0010'\u001a\u00020\u00132\u0006\u0010:\u001a\u00020\u00192\f\u0010;\u001a\b\u0012\u0004\u0012\u00020$0<H\u0002J\u001e\u0010=\u001a\u00020$2\u0006\u0010:\u001a\u00020\u00192\f\u0010;\u001a\b\u0012\u0004\u0012\u00020$0<H\u0002J\u0010\u0010>\u001a\u00020$2\u0006\u0010'\u001a\u00020\u0013H\u0002J\u0010\u0010?\u001a\u00020$2\u0006\u0010'\u001a\u00020\u0013H\u0002J\u0014\u0010@\u001a\u00020$2\n\b\u0002\u0010A\u001a\u0004\u0018\u00010\u0013H\u0002J\b\u0010B\u001a\u00020$H\u0002J\u0016\u0010C\u001a\b\u0012\u0004\u0012\u00020,0D2\u0006\u0010E\u001a\u00020\u0005H\u0002J\u0010\u0010F\u001a\u00020G2\u0006\u0010'\u001a\u00020\u0013H\u0002J\u0010\u0010H\u001a\u00020$2\u0006\u0010'\u001a\u00020\u0013H\u0002J\b\u0010I\u001a\u00020$H\u0002J\b\u0010J\u001a\u00020$H\u0002J\u0010\u0010K\u001a\u00020$2\u0006\u0010L\u001a\u00020\u001cH\u0002J\u0018\u0010M\u001a\u00020$2\u0006\u0010N\u001a\u00020\u00052\u0006\u0010O\u001a\u00020\u0005H\u0002J \u0010P\u001a\u00020$2\u0006\u0010'\u001a\u00020\u00132\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020,H\u0002J\b\u0010Q\u001a\u00020$H\u0002J\u0010\u0010R\u001a\u00020$2\u0006\u0010S\u001a\u00020\u001cH\u0002J\b\u0010T\u001a\u00020$H\u0002J\u001a\u0010U\u001a\u0004\u0018\u00010\u00132\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020,H\u0002J\u001c\u0010V\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020,0W2\u0006\u0010X\u001a\u00020GH\u0002J\u0010\u0010Y\u001a\u00020\"2\u0006\u0010Z\u001a\u00020GH\u0002J\b\u0010[\u001a\u00020$H\u0002J\u0018\u0010\\\u001a\u00020$2\u0006\u0010]\u001a\u00020^2\u0006\u0010_\u001a\u00020\u0005H\u0016J\u0012\u0010`\u001a\u00020$2\b\u0010]\u001a\u0004\u0018\u00010aH\u0002J\u0010\u0010b\u001a\u00020$2\u0006\u0010\u0010\u001a\u00020\u0005H\u0002J\u0010\u0010c\u001a\u00020$2\u0006\u0010d\u001a\u00020\u001cH\u0016J\u0010\u0010e\u001a\u00020$2\u0006\u0010f\u001a\u00020gH\u0016R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00050\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00050\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u001a\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u001f0\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\"0!X\u0082.¢\u0006\u0002\n\u0000¨\u0006j"}, d2 = {"Lcom/arizonagames/feature/minigames/atm/AtmScreen;", "Lru/mrlargha/commonui/core/SAMPUIElement;", "targetActivity", "Landroid/app/Activity;", "backendID", "", "<init>", "(Landroid/app/Activity;I)V", "baseScreen", "Landroid/widget/FrameLayout;", "binding", "Lcom/arizonagames/feature/minigames/atm/MiniGameScreenViews;", "mainHandler", "Landroid/os/Handler;", "finishTarget", "successCount", "type", "sealInstalledCounts", "", "Lcom/arizonagames/feature/minigames/atm/BillNominal;", "lampSortedCounts", "lampSounds", "Lru/mrlargha/commonui/utils/MinigameSoundPlayer;", "currentDraggedNominal", "currentDraggedBillView", "Landroid/widget/ImageView;", "nextEvidenceNominal", "isDragging", "", "maxVisibleBillsInSlot", "slotStates", "Lcom/arizonagames/feature/minigames/atm/SlotState;", "slotViews", "", "Lcom/arizonagames/feature/minigames/atm/SlotViews;", "setupUi", "", "setupSlotsVisual", "setupSlot", "nominal", "slot", "setupTouchHandling", "tryStartDrag", "rawX", "", "rawY", "updateDraggedPosition", "dragLiftPx", "finishDrag", "onCorrectDrop", "onWrongDrop", "targetSlot", "onCorrectLampDrop", "refreshLampBulbs", "showLampWrongColorHint", "showLampsDone", "resetLampCounts", "animateBillToSlot", "dragView", "onEnd", "Lkotlin/Function0;", "animateBillFadeOut", "animateTrayCycle", "refreshSlotBills", "prepareNextEvidenceNominal", "excludedNominal", "hideEvidenceSourceWhileDragging", "randomEvidenceSlotRotations", "", "count", "getDropTargetBillView", "Landroid/view/View;", "selectSlotForNominal", "clearSelectedSlots", "updateProgress", "showStatus", "success", "flashStatusText", "textRes", "color", "createDragBillView", "removeDragBillView", "resetDragState", "removeView", "resetDragFlagsOnly", "findSlotUnderPoint", "getViewCenterOnScreen", "Lkotlin/Pair;", "view", "makeSlot", TtmlNode.RUBY_CONTAINER, "closeScreen", "onBackendMessageHandled", "data", "", "subId", "setData", "Lcom/arizonagames/feature/minigames/atm/AtmData;", "setType", "setVisibility", "visible", "onRemovedFromStore", "reason", "Lru/mrlargha/commonui/core/cache/UIElementEvictionReason;", "Spawner", "Companion", "atm"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class AtmScreen extends SAMPUIElement {
    private static final Companion Companion = new Companion(null);
    @Deprecated
    public static final long LAMP_HINT_HOLD_MS = 900;
    @Deprecated
    public static final int TYPE_LAMPS = 4;
    private final FrameLayout baseScreen;
    private MiniGameScreenViews binding;
    private ImageView currentDraggedBillView;
    private BillNominal currentDraggedNominal;
    private int finishTarget;
    private boolean isDragging;
    private final Map<BillNominal, Integer> lampSortedCounts;
    private MinigameSoundPlayer lampSounds;
    private final Handler mainHandler;
    private final int maxVisibleBillsInSlot;
    private BillNominal nextEvidenceNominal;
    private final Map<BillNominal, Integer> sealInstalledCounts;
    private Map<BillNominal, SlotState> slotStates;
    private Map<BillNominal, SlotViews> slotViews;
    private int successCount;
    private int type;

    @Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
    public static final class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BillNominal.values().length];
            try {
                iArr[BillNominal.ONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BillNominal.TEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BillNominal.FIFTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[BillNominal.HUNDRED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[BillNominal.EXTRA.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public AtmScreen(Activity targetActivity, int i) {
        super(targetActivity, i);
        Intrinsics.checkNotNullParameter(targetActivity, "targetActivity");
        View inflate = targetActivity.getLayoutInflater().inflate(R.layout.atm_screen_base_layout, (ViewGroup) null);
        Intrinsics.checkNotNull(inflate, "null cannot be cast to non-null type android.widget.FrameLayout");
        FrameLayout frameLayout = (FrameLayout) inflate;
        this.baseScreen = frameLayout;
        this.mainHandler = new Handler(Looper.getMainLooper());
        this.finishTarget = 50;
        this.sealInstalledCounts = MapsKt.mutableMapOf(TuplesKt.to(BillNominal.ONE, 0), TuplesKt.to(BillNominal.TEN, 0), TuplesKt.to(BillNominal.FIFTY, 0), TuplesKt.to(BillNominal.HUNDRED, 0));
        this.lampSortedCounts = MapsKt.mutableMapOf(TuplesKt.to(BillNominal.ONE, 0), TuplesKt.to(BillNominal.TEN, 0), TuplesKt.to(BillNominal.FIFTY, 0), TuplesKt.to(BillNominal.HUNDRED, 0));
        this.maxVisibleBillsInSlot = 4;
        this.slotStates = MapsKt.mutableMapOf(TuplesKt.to(BillNominal.ONE, new SlotState(BillNominal.ONE, R.drawable.atm_slot_1, R.drawable.atm_slot_1_selected, false, 0, 24, null)), TuplesKt.to(BillNominal.TEN, new SlotState(BillNominal.TEN, R.drawable.atm_slot_2, R.drawable.atm_slot_2_selected, false, 0, 24, null)), TuplesKt.to(BillNominal.FIFTY, new SlotState(BillNominal.FIFTY, R.drawable.atm_slot_3, R.drawable.atm_slot_3_selected, false, 0, 24, null)), TuplesKt.to(BillNominal.HUNDRED, new SlotState(BillNominal.HUNDRED, R.drawable.atm_slot_4, R.drawable.atm_slot_4_selected, false, 0, 24, null)));
        SAMPUIElement.addViewToConstraintLayout$default(this, frameLayout, -1, -1, false, 8, null);
    }

    private final void setupUi() {
        setupSlotsVisual();
        MiniGameScreenViews miniGameScreenViews = null;
        if (this.type == 3) {
            Map<BillNominal, SlotViews> map = this.slotViews;
            if (map == null) {
                Intrinsics.throwUninitializedPropertyAccessException("slotViews");
                map = null;
            }
            for (Map.Entry<BillNominal, SlotViews> entry : map.entrySet()) {
                BillNominal key = entry.getKey();
                TextView counterText = entry.getValue().getCounterText();
                if (counterText != null) {
                    counterText.setText(String.valueOf(this.sealInstalledCounts.get(key)));
                }
            }
        }
        if (this.type == 4) {
            Map<BillNominal, SlotViews> map2 = this.slotViews;
            if (map2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("slotViews");
                map2 = null;
            }
            for (BillNominal billNominal : map2.keySet()) {
                refreshLampBulbs(billNominal);
            }
        }
        updateProgress();
        MiniGameScreenViews miniGameScreenViews2 = this.binding;
        if (miniGameScreenViews2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            miniGameScreenViews = miniGameScreenViews2;
        }
        miniGameScreenViews.getStatusText().setText("");
    }

    private final void setupSlotsVisual() {
        List<Float> emptyList;
        if (this.type == 2) {
            Map<BillNominal, SlotViews> map = this.slotViews;
            if (map == null) {
                Intrinsics.throwUninitializedPropertyAccessException("slotViews");
                map = null;
            }
            emptyList = randomEvidenceSlotRotations(map.size());
        } else {
            emptyList = CollectionsKt.emptyList();
        }
        Map<BillNominal, SlotViews> map2 = this.slotViews;
        if (map2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("slotViews");
            map2 = null;
        }
        int i = 0;
        for (Object obj : map2.keySet()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            BillNominal billNominal = (BillNominal) obj;
            Map<BillNominal, SlotViews> map3 = this.slotViews;
            if (map3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("slotViews");
                map3 = null;
            }
            setupSlot(billNominal, (SlotViews) MapsKt.getValue(map3, billNominal));
            if (this.type == 2) {
                Map<BillNominal, SlotViews> map4 = this.slotViews;
                if (map4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("slotViews");
                    map4 = null;
                }
                ((SlotViews) MapsKt.getValue(map4, billNominal)).getBody().setRotation(((i < 0 || i >= emptyList.size()) ? Float.valueOf(0.0f) : emptyList.get(i)).floatValue());
            }
            i = i2;
        }
        clearSelectedSlots();
    }

    private final void setupSlot(BillNominal billNominal, SlotViews slotViews) {
        slotViews.getBody().setImageResource(((SlotState) MapsKt.getValue(this.slotStates, billNominal)).getDefaultDrawableRes());
        slotViews.getTray().setTranslationY(0.0f);
        View selectedOverlay = slotViews.getSelectedOverlay();
        if (selectedOverlay != null) {
            selectedOverlay.setVisibility(4);
        }
        for (ImageView imageView : slotViews.getBills()) {
            imageView.setImageResource(billNominal.billDrawableRes(this.type));
            imageView.setVisibility(4);
            imageView.setAlpha(1.0f);
            imageView.setScaleX(1.0f);
            imageView.setScaleY(1.0f);
        }
    }

    private final void setupTouchHandling() {
        MiniGameScreenViews miniGameScreenViews = this.binding;
        MiniGameScreenViews miniGameScreenViews2 = null;
        if (miniGameScreenViews == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            miniGameScreenViews = null;
        }
        miniGameScreenViews.getBagTouchArea().setOnTouchListener(new View.OnTouchListener() {
            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return AtmScreen.setupTouchHandling$lambda$0(AtmScreen.this, view, motionEvent);
            }
        });
        MiniGameScreenViews miniGameScreenViews3 = this.binding;
        if (miniGameScreenViews3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            miniGameScreenViews2 = miniGameScreenViews3;
        }
        miniGameScreenViews2.getRoot().setOnTouchListener(new View.OnTouchListener() {
            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return AtmScreen.setupTouchHandling$lambda$1(AtmScreen.this, view, motionEvent);
            }
        });
    }

    static final boolean setupTouchHandling$lambda$0(AtmScreen atmScreen, View view, MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            atmScreen.tryStartDrag(motionEvent.getRawX(), motionEvent.getRawY());
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                atmScreen.updateDraggedPosition(motionEvent.getRawX(), motionEvent.getRawY());
                return true;
            } else if (actionMasked != 3) {
                return false;
            }
        }
        atmScreen.finishDrag(motionEvent.getRawX(), motionEvent.getRawY());
        return true;
    }

    static final boolean setupTouchHandling$lambda$1(AtmScreen atmScreen, View view, MotionEvent motionEvent) {
        if (atmScreen.isDragging) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    atmScreen.updateDraggedPosition(motionEvent.getRawX(), motionEvent.getRawY());
                    return true;
                } else if (actionMasked != 3) {
                    return false;
                }
            }
            atmScreen.finishDrag(motionEvent.getRawX(), motionEvent.getRawY());
            return true;
        }
        return false;
    }

    private final void tryStartDrag(float f, float f2) {
        MinigameSoundPlayer lampSounds;
        BillNominal billNominal;
        if (this.isDragging) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.slotStates.values()) {
            if (!((SlotState) obj).isBusy()) {
                arrayList.add(obj);
            }
        }
        ArrayList<SlotState> arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        for (SlotState slotState : arrayList2) {
            arrayList3.add(slotState.getNominal());
        }
        ArrayList arrayList4 = arrayList3;
        if (arrayList4.isEmpty()) {
            showStatus(false);
            return;
        }
        BillNominal billNominal2 = (BillNominal) CollectionsKt.random(arrayList4, Random.Default);
        if (this.type == 2 && (billNominal = this.nextEvidenceNominal) != null) {
            if (!arrayList4.contains(billNominal)) {
                billNominal = null;
            }
            if (billNominal != null) {
                billNominal2 = billNominal;
            }
        }
        this.currentDraggedNominal = billNominal2;
        this.isDragging = true;
        createDragBillView(billNominal2, f, f2);
        selectSlotForNominal(billNominal2);
        if (this.type == 4 && (lampSounds = lampSounds()) != null) {
            lampSounds.playSound(R.raw.atm_lamp_take);
        }
        hideEvidenceSourceWhileDragging();
    }

    private final void updateDraggedPosition(float f, float f2) {
        ImageView imageView = this.currentDraggedBillView;
        if (imageView == null) {
            return;
        }
        imageView.setX(f - (imageView.getWidth() / 2.0f));
        imageView.setY((f2 - (imageView.getHeight() / 2.0f)) - dragLiftPx());
    }

    public final float dragLiftPx() {
        if (this.type == 4) {
            return getTargetActivity().getResources().getDimensionPixelSize(ru.mrlargha.commonui.R.dimen._30sdp);
        }
        return 0.0f;
    }

    private final void finishDrag(float f, float f2) {
        final BillNominal billNominal = this.currentDraggedNominal;
        ImageView imageView = this.currentDraggedBillView;
        clearSelectedSlots();
        if (!this.isDragging || billNominal == null || imageView == null) {
            resetDragState(true);
            prepareNextEvidenceNominal$default(this, null, 1, null);
            return;
        }
        final BillNominal findSlotUnderPoint = findSlotUnderPoint(f, f2 - dragLiftPx());
        if (findSlotUnderPoint == billNominal && !((SlotState) MapsKt.getValue(this.slotStates, findSlotUnderPoint)).isBusy()) {
            animateBillToSlot(billNominal, imageView, new Function0() {
                @Override
                public final Object invoke() {
                    return AtmScreen.finishDrag$lambda$0(AtmScreen.this, billNominal);
                }
            });
        } else {
            animateBillFadeOut(imageView, new Function0() {
                @Override
                public final Object invoke() {
                    return AtmScreen.finishDrag$lambda$1(AtmScreen.this, findSlotUnderPoint);
                }
            });
        }
    }

    static final Unit finishDrag$lambda$0(AtmScreen atmScreen, BillNominal billNominal) {
        atmScreen.onCorrectDrop(billNominal);
        return Unit.INSTANCE;
    }

    static final Unit finishDrag$lambda$1(AtmScreen atmScreen, BillNominal billNominal) {
        atmScreen.onWrongDrop(billNominal);
        return Unit.INSTANCE;
    }

    private final void onCorrectDrop(BillNominal billNominal) {
        if (this.type == 4) {
            onCorrectLampDrop(billNominal);
            return;
        }
        SlotState slotState = (SlotState) MapsKt.getValue(this.slotStates, billNominal);
        slotState.setBusy(true);
        slotState.setBillsCount(slotState.getBillsCount() + 1);
        if (this.type == 3) {
            Map<BillNominal, Integer> map = this.sealInstalledCounts;
            Integer num = map.get(billNominal);
            map.put(billNominal, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
            Map<BillNominal, SlotViews> map2 = this.slotViews;
            if (map2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("slotViews");
                map2 = null;
            }
            TextView counterText = ((SlotViews) MapsKt.getValue(map2, billNominal)).getCounterText();
            if (counterText != null) {
                counterText.setText(String.valueOf(this.sealInstalledCounts.get(billNominal)));
            }
        }
        refreshSlotBills(billNominal);
        this.successCount++;
        updateProgress();
        showStatus(true);
        removeDragBillView();
        resetDragFlagsOnly();
        prepareNextEvidenceNominal$default(this, null, 1, null);
        animateTrayCycle(billNominal);
        if (this.successCount >= this.finishTarget) {
            SAMPUIElement.notifyClick$default(this, 2, 2, null, 4, null);
        }
    }

    static void onWrongDrop$default(AtmScreen atmScreen, BillNominal billNominal, int i, Object obj) {
        if ((i & 1) != 0) {
            billNominal = null;
        }
        atmScreen.onWrongDrop(billNominal);
    }

    private final void onWrongDrop(BillNominal billNominal) {
        MinigameSoundPlayer lampSounds;
        if (this.type == 4 && (lampSounds = lampSounds()) != null) {
            lampSounds.playSound(R.raw.atm_lamp_wrong);
        }
        showStatus(false);
        resetDragState(true);
        prepareNextEvidenceNominal$default(this, null, 1, null);
        if (this.type != 4 || billNominal == null) {
            return;
        }
        showLampWrongColorHint(billNominal);
    }

    private final void onCorrectLampDrop(BillNominal billNominal) {
        Map<BillNominal, Integer> map = this.lampSortedCounts;
        Integer num = map.get(billNominal);
        map.put(billNominal, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
        refreshLampBulbs(billNominal);
        this.successCount++;
        updateProgress();
        showStatus(true);
        removeDragBillView();
        resetDragFlagsOnly();
        if (this.successCount >= this.finishTarget) {
            MinigameSoundPlayer lampSounds = lampSounds();
            if (lampSounds != null) {
                lampSounds.stopMusic();
                lampSounds.playSound(ru.mrlargha.commonui.R.raw.minigame_ny_success);
            }
            showLampsDone();
            SAMPUIElement.notifyClick$default(this, 2, 2, null, 4, null);
            return;
        }
        MinigameSoundPlayer lampSounds2 = lampSounds();
        if (lampSounds2 != null) {
            lampSounds2.playSound(R.raw.atm_lamp_correct);
        }
    }

    private final MinigameSoundPlayer lampSounds() {
        if (this.type != 4) {
            return null;
        }
        MinigameSoundPlayer minigameSoundPlayer = this.lampSounds;
        if (minigameSoundPlayer == null) {
            MinigameSoundPlayer minigameSoundPlayer2 = new MinigameSoundPlayer();
            minigameSoundPlayer2.useSoundSet(getTargetActivity(), new MinigameSoundSet(Integer.valueOf(R.raw.atm_lamps_music), null, null, null, null, null, null, null, CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.raw.atm_lamp_take), Integer.valueOf(R.raw.atm_lamp_correct), Integer.valueOf(R.raw.atm_lamp_wrong), Integer.valueOf(ru.mrlargha.commonui.R.raw.minigame_ny_success)}), LauncherApkNetworkPolicy.IPV6_UNIQUE_LOCAL_MASK, null));
            this.lampSounds = minigameSoundPlayer2;
            return minigameSoundPlayer2;
        }
        return minigameSoundPlayer;
    }

    private final void refreshLampBulbs(BillNominal billNominal) {
        Map<BillNominal, SlotViews> map = this.slotViews;
        if (map == null) {
            Intrinsics.throwUninitializedPropertyAccessException("slotViews");
            map = null;
        }
        SlotViews slotViews = map.get(billNominal);
        if (slotViews == null) {
            return;
        }
        Integer num = this.lampSortedCounts.get(billNominal);
        int coerceAtMost = RangesKt.coerceAtMost(num != null ? num.intValue() : 0, slotViews.getBills().size());
        int i = 0;
        for (Object obj : slotViews.getBills()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ImageView imageView = (ImageView) obj;
            imageView.setImageResource(billNominal.billDrawableRes(this.type));
            imageView.setVisibility(i < coerceAtMost ? 0 : 4);
            i = i2;
        }
    }

    private final void showLampWrongColorHint(BillNominal billNominal) {
        final View errorHint;
        Map<BillNominal, SlotViews> map = this.slotViews;
        if (map == null) {
            Intrinsics.throwUninitializedPropertyAccessException("slotViews");
            map = null;
        }
        SlotViews slotViews = map.get(billNominal);
        if (slotViews == null || (errorHint = slotViews.getErrorHint()) == null) {
            return;
        }
        errorHint.animate().cancel();
        errorHint.setAlpha(1.0f);
        errorHint.setVisibility(0);
        errorHint.animate().alpha(0.0f).setStartDelay(900L).setDuration(250L).withEndAction(new Runnable() {
            @Override
            public final void run() {
                errorHint.setVisibility(4);
            }
        }).start();
    }

    private final void showLampsDone() {
        MiniGameScreenViews miniGameScreenViews = this.binding;
        MiniGameScreenViews miniGameScreenViews2 = null;
        if (miniGameScreenViews == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            miniGameScreenViews = null;
        }
        miniGameScreenViews.getStatusText().animate().cancel();
        MiniGameScreenViews miniGameScreenViews3 = this.binding;
        if (miniGameScreenViews3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            miniGameScreenViews3 = null;
        }
        miniGameScreenViews3.getStatusText().setText(R.string.atm_lamps_done);
        MiniGameScreenViews miniGameScreenViews4 = this.binding;
        if (miniGameScreenViews4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            miniGameScreenViews4 = null;
        }
        miniGameScreenViews4.getStatusText().setTextColor(Color.parseColor("#B2FF60"));
        MiniGameScreenViews miniGameScreenViews5 = this.binding;
        if (miniGameScreenViews5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            miniGameScreenViews5 = null;
        }
        miniGameScreenViews5.getStatusText().setAlpha(1.0f);
        MiniGameScreenViews miniGameScreenViews6 = this.binding;
        if (miniGameScreenViews6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            miniGameScreenViews6 = null;
        }
        miniGameScreenViews6.getStatusText().setScaleX(1.0f);
        MiniGameScreenViews miniGameScreenViews7 = this.binding;
        if (miniGameScreenViews7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            miniGameScreenViews2 = miniGameScreenViews7;
        }
        miniGameScreenViews2.getStatusText().setScaleY(1.0f);
    }

    private final void resetLampCounts() {
        for (BillNominal billNominal : this.lampSortedCounts.keySet()) {
            this.lampSortedCounts.put(billNominal, 0);
        }
    }

    private final void animateBillToSlot(BillNominal billNominal, ImageView imageView, final Function0<Unit> function0) {
        Pair<Float, Float> viewCenterOnScreen = getViewCenterOnScreen(getDropTargetBillView(billNominal));
        imageView.animate().x(viewCenterOnScreen.getFirst().floatValue() - (imageView.getWidth() / 2.0f)).y(viewCenterOnScreen.getSecond().floatValue() - (imageView.getHeight() / 2.0f)).scaleX(0.88f).scaleY(0.88f).setDuration(220L).setInterpolator(new DecelerateInterpolator()).withEndAction(new Runnable() {
            @Override
            public final void run() {
                Function0.this.invoke();
            }
        }).start();
    }

    private final void animateBillFadeOut(ImageView imageView, final Function0<Unit> function0) {
        imageView.animate().alpha(0.0f).scaleX(0.82f).scaleY(0.82f).setDuration(140L).withEndAction(new Runnable() {
            @Override
            public final void run() {
                Function0.this.invoke();
            }
        }).start();
    }

    private final void animateTrayCycle(final BillNominal billNominal) {
        Map<BillNominal, SlotViews> map = this.slotViews;
        if (map == null) {
            Intrinsics.throwUninitializedPropertyAccessException("slotViews");
            map = null;
        }
        final SlotViews slotViews = (SlotViews) MapsKt.getValue(map, billNominal);
        final SlotState slotState = (SlotState) MapsKt.getValue(this.slotStates, billNominal);
        slotViews.getTray().animate().cancel();
        slotViews.getTray().animate().translationY(this.type == 3 ? 0.0f : (-slotViews.getTray().getHeight()) * 0.88f).setDuration(320L).setInterpolator(new AccelerateDecelerateInterpolator()).withEndAction(new Runnable() {
            @Override
            public final void run() {
                r0.mainHandler.postDelayed(new Runnable() {
                    @Override
                    public final void run() {
                        AtmScreen.animateTrayCycle$lambda$0$0(SlotState.this, r2, r3, r4);
                    }
                }, 5000L);
            }
        }).start();
    }

    public static final void animateTrayCycle$lambda$0$0(final SlotState slotState, final AtmScreen atmScreen, BillNominal billNominal, SlotViews slotViews) {
        slotState.setBillsCount(0);
        atmScreen.refreshSlotBills(billNominal);
        slotViews.getTray().animate().translationY(0.0f).setDuration(320L).setInterpolator(new AccelerateDecelerateInterpolator()).withEndAction(new Runnable() {
            @Override
            public final void run() {
                AtmScreen.animateTrayCycle$lambda$0$0$0(SlotState.this, atmScreen);
            }
        }).start();
    }

    public static final void animateTrayCycle$lambda$0$0$0(SlotState slotState, AtmScreen atmScreen) {
        slotState.setBusy(false);
        prepareNextEvidenceNominal$default(atmScreen, null, 1, null);
    }

    private final void refreshSlotBills(BillNominal billNominal) {
        Map<BillNominal, SlotViews> map = this.slotViews;
        if (map == null) {
            Intrinsics.throwUninitializedPropertyAccessException("slotViews");
            map = null;
        }
        int coerceAtMost = RangesKt.coerceAtMost(((SlotState) MapsKt.getValue(this.slotStates, billNominal)).getBillsCount(), this.maxVisibleBillsInSlot);
        int i = 0;
        for (Object obj : ((SlotViews) MapsKt.getValue(map, billNominal)).getBills()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ImageView imageView = (ImageView) obj;
            if (i < coerceAtMost) {
                imageView.setImageResource(billNominal.billDrawableRes(this.type));
                imageView.setVisibility(0);
            } else {
                imageView.setVisibility(4);
            }
            i = i2;
        }
    }

    public static void prepareNextEvidenceNominal$default(AtmScreen atmScreen, BillNominal billNominal, int i, Object obj) {
        if ((i & 1) != 0) {
            billNominal = null;
        }
        atmScreen.prepareNextEvidenceNominal(billNominal);
    }

    private final void prepareNextEvidenceNominal(BillNominal billNominal) {
        if (this.type != 2) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.slotStates.values()) {
            if (!((SlotState) obj).isBusy()) {
                arrayList.add(obj);
            }
        }
        ArrayList<SlotState> arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        for (SlotState slotState : arrayList2) {
            arrayList3.add(slotState.getNominal());
        }
        ArrayList arrayList4 = arrayList3;
        ArrayList arrayList5 = new ArrayList();
        for (Object obj2 : arrayList4) {
            if (((BillNominal) obj2) != billNominal) {
                arrayList5.add(obj2);
            }
        }
        ArrayList arrayList6 = arrayList5;
        if (!arrayList6.isEmpty()) {
            arrayList4 = arrayList6;
        }
        ArrayList arrayList7 = arrayList4;
        MiniGameScreenViews miniGameScreenViews = null;
        if (arrayList7.isEmpty()) {
            arrayList7 = null;
        }
        BillNominal billNominal2 = arrayList7 != null ? (BillNominal) CollectionsKt.random(arrayList7, Random.Default) : null;
        this.nextEvidenceNominal = billNominal2;
        MiniGameScreenViews miniGameScreenViews2 = this.binding;
        if (billNominal2 == null) {
            if (miniGameScreenViews2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                miniGameScreenViews = miniGameScreenViews2;
            }
            miniGameScreenViews.getSourceImage().setVisibility(4);
            return;
        }
        if (miniGameScreenViews2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            miniGameScreenViews2 = null;
        }
        miniGameScreenViews2.getSourceImage().setImageResource(billNominal2.billDrawableRes(this.type));
        MiniGameScreenViews miniGameScreenViews3 = this.binding;
        if (miniGameScreenViews3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            miniGameScreenViews = miniGameScreenViews3;
        }
        miniGameScreenViews.getSourceImage().setVisibility(0);
    }

    private final void hideEvidenceSourceWhileDragging() {
        if (this.type != 2) {
            return;
        }
        MiniGameScreenViews miniGameScreenViews = null;
        this.nextEvidenceNominal = null;
        MiniGameScreenViews miniGameScreenViews2 = this.binding;
        if (miniGameScreenViews2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            miniGameScreenViews = miniGameScreenViews2;
        }
        miniGameScreenViews.getSourceImage().setVisibility(4);
    }

    private final List<Float> randomEvidenceSlotRotations(int i) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        while (linkedHashSet.size() < i) {
            int nextInt = Random.Default.nextInt(-18, 19);
            if (nextInt <= -4 || nextInt >= 4) {
                linkedHashSet.add(Integer.valueOf(nextInt));
            }
        }
        LinkedHashSet<Number> linkedHashSet2 = linkedHashSet;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(linkedHashSet2, 10));
        for (Number number : linkedHashSet2) {
            arrayList.add(Float.valueOf(number.intValue()));
        }
        return arrayList;
    }

    private final View getDropTargetBillView(BillNominal billNominal) {
        Map<BillNominal, SlotViews> map = this.slotViews;
        if (map == null) {
            Intrinsics.throwUninitializedPropertyAccessException("slotViews");
            map = null;
        }
        SlotViews slotViews = (SlotViews) MapsKt.getValue(map, billNominal);
        SlotState slotState = (SlotState) MapsKt.getValue(this.slotStates, billNominal);
        if (this.type == 4) {
            Integer num = this.lampSortedCounts.get(billNominal);
            return slotViews.getBills().get(RangesKt.coerceIn(num != null ? num.intValue() : 0, 0, slotViews.getBills().size() - 1));
        }
        return slotViews.getBills().get(RangesKt.coerceAtMost(slotState.getBillsCount(), this.maxVisibleBillsInSlot - 1));
    }

    private final void selectSlotForNominal(BillNominal billNominal) {
        for (Map.Entry<BillNominal, SlotState> entry : this.slotStates.entrySet()) {
            BillNominal key = entry.getKey();
            SlotState value = entry.getValue();
            Map<BillNominal, SlotViews> map = this.slotViews;
            if (map == null) {
                Intrinsics.throwUninitializedPropertyAccessException("slotViews");
                map = null;
            }
            SlotViews slotViews = (SlotViews) MapsKt.getValue(map, key);
            slotViews.getBody().setImageResource(key == billNominal ? value.getSelectedDrawableRes() : value.getDefaultDrawableRes());
            View selectedOverlay = slotViews.getSelectedOverlay();
            if (selectedOverlay != null) {
                selectedOverlay.setVisibility(key == billNominal ? 0 : 4);
            }
        }
    }

    private final void clearSelectedSlots() {
        for (Map.Entry<BillNominal, SlotState> entry : this.slotStates.entrySet()) {
            BillNominal key = entry.getKey();
            SlotState value = entry.getValue();
            Map<BillNominal, SlotViews> map = this.slotViews;
            if (map == null) {
                Intrinsics.throwUninitializedPropertyAccessException("slotViews");
                map = null;
            }
            SlotViews slotViews = (SlotViews) MapsKt.getValue(map, key);
            slotViews.getBody().setImageResource(value.getDefaultDrawableRes());
            View selectedOverlay = slotViews.getSelectedOverlay();
            if (selectedOverlay != null) {
                selectedOverlay.setVisibility(4);
            }
        }
    }

    private final void updateProgress() {
        MiniGameScreenViews miniGameScreenViews = this.binding;
        if (miniGameScreenViews == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            miniGameScreenViews = null;
        }
        TextView progressText = miniGameScreenViews.getProgressText();
        int i = this.successCount;
        progressText.setText(i + "/" + this.finishTarget);
    }

    private final void showStatus(boolean z) {
        int parseColor;
        if (z) {
            parseColor = Color.parseColor("#A8FF57");
        } else {
            parseColor = Color.parseColor("#FF4A4A");
        }
        SAMPUIElement.notifyClick$default(this, this.successCount, 1, null, 4, null);
        int i = this.type;
        if (i == 4) {
            if (z) {
                return;
            }
            flashStatusText(R.string.atm_lamps_error, Color.parseColor("#FF3B45"));
            return;
        }
        MiniGameScreenViews miniGameScreenViews = this.binding;
        MiniGameScreenViews miniGameScreenViews2 = null;
        if (i == 2) {
            if (miniGameScreenViews == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                miniGameScreenViews = null;
            }
            miniGameScreenViews.getBgResult().setImageResource(0);
            MiniGameScreenViews miniGameScreenViews3 = this.binding;
            if (miniGameScreenViews3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                miniGameScreenViews3 = null;
            }
            miniGameScreenViews3.getBgResult().setBackgroundColor(Color.parseColor(z ? "#3377FF30" : "#33FF4A4A"));
        } else {
            if (miniGameScreenViews == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                miniGameScreenViews = null;
            }
            miniGameScreenViews.getBgResult().setBackgroundColor(0);
            MiniGameScreenViews miniGameScreenViews4 = this.binding;
            if (miniGameScreenViews4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                miniGameScreenViews4 = null;
            }
            miniGameScreenViews4.getBgResult().setImageResource(z ? R.drawable.atm_bg_success : R.drawable.atm_bg_error);
        }
        MiniGameScreenViews miniGameScreenViews5 = this.binding;
        if (miniGameScreenViews5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            miniGameScreenViews5 = null;
        }
        miniGameScreenViews5.getStatusText().animate().cancel();
        MiniGameScreenViews miniGameScreenViews6 = this.binding;
        if (miniGameScreenViews6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            miniGameScreenViews6 = null;
        }
        miniGameScreenViews6.getStatusText().setText(z ? "УСПЕШНО!" : "ОШИБКА!");
        MiniGameScreenViews miniGameScreenViews7 = this.binding;
        if (miniGameScreenViews7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            miniGameScreenViews7 = null;
        }
        miniGameScreenViews7.getStatusText().setTextColor(parseColor);
        MiniGameScreenViews miniGameScreenViews8 = this.binding;
        if (miniGameScreenViews8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            miniGameScreenViews8 = null;
        }
        miniGameScreenViews8.getStatusText().setAlpha(0.0f);
        MiniGameScreenViews miniGameScreenViews9 = this.binding;
        if (miniGameScreenViews9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            miniGameScreenViews9 = null;
        }
        miniGameScreenViews9.getStatusText().setScaleX(0.92f);
        MiniGameScreenViews miniGameScreenViews10 = this.binding;
        if (miniGameScreenViews10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            miniGameScreenViews10 = null;
        }
        miniGameScreenViews10.getStatusText().setScaleY(0.92f);
        MiniGameScreenViews miniGameScreenViews11 = this.binding;
        if (miniGameScreenViews11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            miniGameScreenViews11 = null;
        }
        miniGameScreenViews11.getStatusText().animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(120L).withEndAction(new Runnable() {
            @Override
            public final void run() {
                AtmScreen.showStatus$lambda$0(AtmScreen.this);
            }
        }).start();
        MiniGameScreenViews miniGameScreenViews12 = this.binding;
        if (miniGameScreenViews12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            miniGameScreenViews2 = miniGameScreenViews12;
        }
        miniGameScreenViews2.getBgResult().animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(120L).withEndAction(new Runnable() {
            @Override
            public final void run() {
                AtmScreen.showStatus$lambda$1(AtmScreen.this);
            }
        }).start();
    }

    static final void showStatus$lambda$0(AtmScreen atmScreen) {
        MiniGameScreenViews miniGameScreenViews = atmScreen.binding;
        if (miniGameScreenViews == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            miniGameScreenViews = null;
        }
        miniGameScreenViews.getStatusText().animate().alpha(0.0f).setStartDelay(700L).setDuration(250L).start();
    }

    static final void showStatus$lambda$1(AtmScreen atmScreen) {
        MiniGameScreenViews miniGameScreenViews = atmScreen.binding;
        if (miniGameScreenViews == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            miniGameScreenViews = null;
        }
        miniGameScreenViews.getBgResult().animate().alpha(0.0f).setStartDelay(700L).setDuration(250L).start();
    }

    private final void flashStatusText(int i, int i2) {
        MiniGameScreenViews miniGameScreenViews = this.binding;
        MiniGameScreenViews miniGameScreenViews2 = null;
        if (miniGameScreenViews == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            miniGameScreenViews = null;
        }
        miniGameScreenViews.getStatusText().animate().cancel();
        MiniGameScreenViews miniGameScreenViews3 = this.binding;
        if (miniGameScreenViews3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            miniGameScreenViews3 = null;
        }
        miniGameScreenViews3.getStatusText().setText(i);
        MiniGameScreenViews miniGameScreenViews4 = this.binding;
        if (miniGameScreenViews4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            miniGameScreenViews4 = null;
        }
        miniGameScreenViews4.getStatusText().setTextColor(i2);
        MiniGameScreenViews miniGameScreenViews5 = this.binding;
        if (miniGameScreenViews5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            miniGameScreenViews5 = null;
        }
        miniGameScreenViews5.getStatusText().setAlpha(0.0f);
        MiniGameScreenViews miniGameScreenViews6 = this.binding;
        if (miniGameScreenViews6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            miniGameScreenViews6 = null;
        }
        miniGameScreenViews6.getStatusText().setScaleX(0.92f);
        MiniGameScreenViews miniGameScreenViews7 = this.binding;
        if (miniGameScreenViews7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            miniGameScreenViews7 = null;
        }
        miniGameScreenViews7.getStatusText().setScaleY(0.92f);
        MiniGameScreenViews miniGameScreenViews8 = this.binding;
        if (miniGameScreenViews8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            miniGameScreenViews2 = miniGameScreenViews8;
        }
        miniGameScreenViews2.getStatusText().animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setStartDelay(0L).setDuration(120L).withEndAction(new Runnable() {
            @Override
            public final void run() {
                AtmScreen.flashStatusText$lambda$0(AtmScreen.this);
            }
        }).start();
    }

    static final void flashStatusText$lambda$0(AtmScreen atmScreen) {
        MiniGameScreenViews miniGameScreenViews = atmScreen.binding;
        if (miniGameScreenViews == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            miniGameScreenViews = null;
        }
        miniGameScreenViews.getStatusText().animate().alpha(0.0f).setStartDelay(700L).setDuration(250L).start();
    }

    private final void createDragBillView(BillNominal billNominal, final float f, final float f2) {
        FrameLayout.LayoutParams layoutParams;
        removeDragBillView();
        int i = this.type;
        if (i == 0) {
            layoutParams = new FrameLayout.LayoutParams(getTargetActivity().getResources().getDimensionPixelSize(ru.mrlargha.commonui.R.dimen._70sdp), getTargetActivity().getResources().getDimensionPixelSize(ru.mrlargha.commonui.R.dimen._140sdp));
        } else if (i == 1) {
            int i2 = WhenMappings.$EnumSwitchMapping$0[billNominal.ordinal()];
            if (i2 == 1) {
                layoutParams = new FrameLayout.LayoutParams(getTargetActivity().getResources().getDimensionPixelSize(ru.mrlargha.commonui.R.dimen._60sdp), getTargetActivity().getResources().getDimensionPixelSize(ru.mrlargha.commonui.R.dimen._60sdp));
            } else if (i2 == 2) {
                layoutParams = new FrameLayout.LayoutParams(getTargetActivity().getResources().getDimensionPixelSize(ru.mrlargha.commonui.R.dimen._50sdp), getTargetActivity().getResources().getDimensionPixelSize(ru.mrlargha.commonui.R.dimen._50sdp));
            } else if (i2 == 3) {
                layoutParams = new FrameLayout.LayoutParams(getTargetActivity().getResources().getDimensionPixelSize(ru.mrlargha.commonui.R.dimen._40sdp), getTargetActivity().getResources().getDimensionPixelSize(ru.mrlargha.commonui.R.dimen._40sdp));
            } else if (i2 == 4) {
                layoutParams = new FrameLayout.LayoutParams(getTargetActivity().getResources().getDimensionPixelSize(ru.mrlargha.commonui.R.dimen._30sdp), getTargetActivity().getResources().getDimensionPixelSize(ru.mrlargha.commonui.R.dimen._30sdp));
            } else if (i2 != 5) {
                throw new NoWhenBranchMatchedException();
            } else {
                layoutParams = new FrameLayout.LayoutParams(getTargetActivity().getResources().getDimensionPixelSize(ru.mrlargha.commonui.R.dimen._30sdp), getTargetActivity().getResources().getDimensionPixelSize(ru.mrlargha.commonui.R.dimen._30sdp));
            }
        } else if (i == 4) {
            layoutParams = new FrameLayout.LayoutParams(getTargetActivity().getResources().getDimensionPixelSize(ru.mrlargha.commonui.R.dimen._34sdp), getTargetActivity().getResources().getDimensionPixelSize(ru.mrlargha.commonui.R.dimen._40sdp));
        } else {
            layoutParams = new FrameLayout.LayoutParams(getTargetActivity().getResources().getDimensionPixelSize(ru.mrlargha.commonui.R.dimen._82sdp), getTargetActivity().getResources().getDimensionPixelSize(ru.mrlargha.commonui.R.dimen._82sdp));
        }
        final ImageView imageView = new ImageView(getTargetActivity());
        imageView.setImageResource(billNominal.billDrawableRes(this.type));
        imageView.setLayoutParams(layoutParams);
        imageView.setElevation(999.0f);
        imageView.setAlpha(1.0f);
        MiniGameScreenViews miniGameScreenViews = this.binding;
        if (miniGameScreenViews == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            miniGameScreenViews = null;
        }
        ImageView imageView2 = imageView;
        miniGameScreenViews.getDragLayer().addView(imageView2);
        if (imageView2.isLaidOut() && !imageView2.isLayoutRequested()) {
            imageView.setX(f - (imageView.getWidth() / 2.0f));
            imageView.setY((f2 - (imageView.getHeight() / 2.0f)) - dragLiftPx());
        } else {
            imageView2.addOnLayoutChangeListener(new View.OnLayoutChangeListener() {
                @Override
                public void onLayoutChange(View view, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    view.removeOnLayoutChangeListener(this);
                    ImageView imageView3 = imageView;
                    imageView3.setX(f - (imageView3.getWidth() / 2.0f));
                    ImageView imageView4 = imageView;
                    imageView4.setY((f2 - (imageView4.getHeight() / 2.0f)) - this.dragLiftPx());
                }
            });
        }
        this.currentDraggedBillView = imageView;
    }

    private final void removeDragBillView() {
        ImageView imageView = this.currentDraggedBillView;
        if (imageView != null) {
            ViewParent parent = imageView.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(imageView);
            }
        }
        this.currentDraggedBillView = null;
    }

    private final void resetDragState(boolean z) {
        this.isDragging = false;
        this.currentDraggedNominal = null;
        if (z) {
            removeDragBillView();
        }
    }

    private final void resetDragFlagsOnly() {
        this.isDragging = false;
        this.currentDraggedNominal = null;
    }

    private final BillNominal findSlotUnderPoint(float f, float f2) {
        int dimensionPixelSize = getTargetActivity().getResources().getDimensionPixelSize(ru.mrlargha.commonui.R.dimen._8sdp);
        Map<BillNominal, SlotViews> map = this.slotViews;
        if (map == null) {
            Intrinsics.throwUninitializedPropertyAccessException("slotViews");
            map = null;
        }
        for (Map.Entry<BillNominal, SlotViews> entry : map.entrySet()) {
            BillNominal key = entry.getKey();
            Rect rect = new Rect();
            entry.getValue().getContainer().getGlobalVisibleRect(rect);
            int i = -dimensionPixelSize;
            rect.inset(i, i);
            if (rect.contains(MathKt.roundToInt(f), MathKt.roundToInt(f2))) {
                return key;
            }
        }
        return null;
    }

    private final Pair<Float, Float> getViewCenterOnScreen(View view) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        return new Pair<>(Float.valueOf(iArr[0] + (view.getWidth() / 2.0f)), Float.valueOf(iArr[1] + (view.getHeight() / 2.0f)));
    }

    private final SlotViews makeSlot(View view) {
        View findViewById = view.findViewById(R.id.tray);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        View findViewById2 = view.findViewById(R.id.slotBody);
        Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
        return new SlotViews(view, findViewById, (ImageView) findViewById2, view.findViewById(R.id.slotSelectedOverlay), (TextView) view.findViewById(R.id.counterText), CollectionsKt.listOfNotNull((Object[]) new ImageView[]{view.findViewById(R.id.slotBill1), view.findViewById(R.id.slotBill2), view.findViewById(R.id.slotBill3), view.findViewById(R.id.slotBill4), view.findViewById(R.id.slotBill5), view.findViewById(R.id.slotBill6), view.findViewById(R.id.slotBill7), view.findViewById(R.id.slotBill8)}), view.findViewById(R.id.slotErrorHint));
    }

    public final void closeScreen() {
        SAMPUIElement.notifyClick$default(this, 0, 0, null, 4, null);
    }

    private final void setData(AtmData atmData) {
        if (atmData == null) {
            return;
        }
        if (atmData.getType() == 3 && (this.type != 3 || atmData.getCount() == 0)) {
            for (BillNominal billNominal : this.sealInstalledCounts.keySet()) {
                this.sealInstalledCounts.put(billNominal, 0);
            }
        }
        if (atmData.getType() == 4 && (this.type != 4 || atmData.getCount() == 0)) {
            resetLampCounts();
        }
        setType(atmData.getType());
        this.finishTarget = RangesKt.coerceAtLeast(atmData.getMaxCount(), 1);
        this.successCount = RangesKt.coerceAtMost(RangesKt.coerceAtLeast(atmData.getCount(), 0), this.finishTarget);
        updateProgress();
        if (this.type == 4 && this.successCount < this.finishTarget) {
            MinigameSoundPlayer lampSounds = lampSounds();
            if (lampSounds != null) {
                lampSounds.startMusic();
            }
        } else {
            MinigameSoundPlayer minigameSoundPlayer = this.lampSounds;
            if (minigameSoundPlayer != null) {
                minigameSoundPlayer.stopMusic();
            }
        }
        if (this.successCount >= this.finishTarget) {
            this.mainHandler.post(new Runnable() {
                @Override
                public final void run() {
                    AtmScreen.this.closeScreen();
                }
            });
        }
    }

    private final void setType(int i) {
        int i2 = i;
        i2 = (i2 < 0 || i2 >= 5) ? 0 : 0;
        if (this.type == 3 && i2 != 3) {
            for (BillNominal billNominal : this.sealInstalledCounts.keySet()) {
                this.sealInstalledCounts.put(billNominal, 0);
            }
        }
        this.type = i2;
        MiniGameScreenViews miniGameScreenViews = null;
        this.nextEvidenceNominal = null;
        if (i2 == 0) {
            View inflate = getTargetActivity().getLayoutInflater().inflate(R.layout.atm_screen, (ViewGroup) null);
            AtmScreenBinding bind = AtmScreenBinding.bind(inflate);
            Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
            this.binding = new AtmMiniGameScreenViews(bind);
            this.baseScreen.removeAllViews();
            this.baseScreen.addView(inflate, -1, -1);
            this.slotStates = MapsKt.mutableMapOf(TuplesKt.to(BillNominal.ONE, new SlotState(BillNominal.ONE, R.drawable.atm_slot_1, R.drawable.atm_slot_1_selected, false, 0, 24, null)), TuplesKt.to(BillNominal.TEN, new SlotState(BillNominal.TEN, R.drawable.atm_slot_2, R.drawable.atm_slot_2_selected, false, 0, 24, null)), TuplesKt.to(BillNominal.FIFTY, new SlotState(BillNominal.FIFTY, R.drawable.atm_slot_3, R.drawable.atm_slot_3_selected, false, 0, 24, null)), TuplesKt.to(BillNominal.HUNDRED, new SlotState(BillNominal.HUNDRED, R.drawable.atm_slot_4, R.drawable.atm_slot_4_selected, false, 0, 24, null)));
        } else if (i2 == 1) {
            View inflate2 = getTargetActivity().getLayoutInflater().inflate(R.layout.atm_screen_chicken, (ViewGroup) null);
            AtmScreenChickenBinding bind2 = AtmScreenChickenBinding.bind(inflate2);
            Intrinsics.checkNotNullExpressionValue(bind2, "bind(...)");
            this.binding = new AtmMiniGameScreenViewsChicken(bind2);
            this.baseScreen.removeAllViews();
            this.baseScreen.addView(inflate2, -1, -1);
            this.slotStates = MapsKt.mutableMapOf(TuplesKt.to(BillNominal.ONE, new SlotState(BillNominal.ONE, R.drawable.atm_slot_chicken, R.drawable.atm_slot_selected_chicken, false, 0, 24, null)), TuplesKt.to(BillNominal.TEN, new SlotState(BillNominal.TEN, R.drawable.atm_slot_chicken, R.drawable.atm_slot_selected_chicken, false, 0, 24, null)), TuplesKt.to(BillNominal.FIFTY, new SlotState(BillNominal.FIFTY, R.drawable.atm_slot_chicken, R.drawable.atm_slot_selected_chicken, false, 0, 24, null)), TuplesKt.to(BillNominal.HUNDRED, new SlotState(BillNominal.HUNDRED, R.drawable.atm_slot_chicken, R.drawable.atm_slot_selected_chicken, false, 0, 24, null)));
        } else if (i2 == 2) {
            View inflate3 = getTargetActivity().getLayoutInflater().inflate(R.layout.atm_screen_evidence, (ViewGroup) null);
            AtmScreenEvidenceBinding bind3 = AtmScreenEvidenceBinding.bind(inflate3);
            Intrinsics.checkNotNullExpressionValue(bind3, "bind(...)");
            this.binding = new AtmMiniGameScreenViewsEvidence(bind3);
            this.baseScreen.removeAllViews();
            this.baseScreen.addView(inflate3, -1, -1);
            this.slotStates = MapsKt.mutableMapOf(TuplesKt.to(BillNominal.ONE, new SlotState(BillNominal.ONE, R.drawable.atm_evidence_slot_1, R.drawable.atm_evidence_slot_1, false, 0, 24, null)), TuplesKt.to(BillNominal.TEN, new SlotState(BillNominal.TEN, R.drawable.atm_evidence_slot_2, R.drawable.atm_evidence_slot_2, false, 0, 24, null)), TuplesKt.to(BillNominal.FIFTY, new SlotState(BillNominal.FIFTY, R.drawable.atm_evidence_slot_3, R.drawable.atm_evidence_slot_3, false, 0, 24, null)), TuplesKt.to(BillNominal.HUNDRED, new SlotState(BillNominal.HUNDRED, R.drawable.atm_evidence_slot_4, R.drawable.atm_evidence_slot_4, false, 0, 24, null)), TuplesKt.to(BillNominal.EXTRA, new SlotState(BillNominal.EXTRA, R.drawable.atm_evidence_slot_5, R.drawable.atm_evidence_slot_5, false, 0, 24, null)));
        } else if (i2 == 3) {
            View inflate4 = getTargetActivity().getLayoutInflater().inflate(R.layout.atm_screen_seals, (ViewGroup) null);
            AtmScreenSealsBinding bind4 = AtmScreenSealsBinding.bind(inflate4);
            Intrinsics.checkNotNullExpressionValue(bind4, "bind(...)");
            this.binding = new AtmMiniGameScreenViewsSeals(bind4);
            this.baseScreen.removeAllViews();
            this.baseScreen.addView(inflate4, -1, -1);
            this.slotStates = MapsKt.mutableMapOf(TuplesKt.to(BillNominal.ONE, new SlotState(BillNominal.ONE, R.drawable.atm_seals_hose_red, R.drawable.atm_seals_hose_red, false, 0, 24, null)), TuplesKt.to(BillNominal.TEN, new SlotState(BillNominal.TEN, R.drawable.atm_seals_hose_blue, R.drawable.atm_seals_hose_blue, false, 0, 24, null)), TuplesKt.to(BillNominal.FIFTY, new SlotState(BillNominal.FIFTY, R.drawable.atm_seals_hose_yellow, R.drawable.atm_seals_hose_yellow, false, 0, 24, null)), TuplesKt.to(BillNominal.HUNDRED, new SlotState(BillNominal.HUNDRED, R.drawable.atm_seals_hose_green, R.drawable.atm_seals_hose_green, false, 0, 24, null)));
        } else if (i2 == 4) {
            View inflate5 = getTargetActivity().getLayoutInflater().inflate(R.layout.atm_screen_lamps, (ViewGroup) null);
            AtmScreenLampsBinding bind5 = AtmScreenLampsBinding.bind(inflate5);
            Intrinsics.checkNotNullExpressionValue(bind5, "bind(...)");
            this.binding = new AtmMiniGameScreenViewsLamps(bind5);
            this.baseScreen.removeAllViews();
            this.baseScreen.addView(inflate5, -1, -1);
            this.slotStates = MapsKt.mutableMapOf(TuplesKt.to(BillNominal.ONE, new SlotState(BillNominal.ONE, R.drawable.atm_lamps_box_red, R.drawable.atm_lamps_box_red, false, 0, 24, null)), TuplesKt.to(BillNominal.TEN, new SlotState(BillNominal.TEN, R.drawable.atm_lamps_box_blue, R.drawable.atm_lamps_box_blue, false, 0, 24, null)), TuplesKt.to(BillNominal.FIFTY, new SlotState(BillNominal.FIFTY, R.drawable.atm_lamps_box_gold, R.drawable.atm_lamps_box_gold, false, 0, 24, null)), TuplesKt.to(BillNominal.HUNDRED, new SlotState(BillNominal.HUNDRED, R.drawable.atm_lamps_box_green, R.drawable.atm_lamps_box_green, false, 0, 24, null)));
        }
        Pair[] pairArr = new Pair[4];
        BillNominal billNominal2 = BillNominal.ONE;
        MiniGameScreenViews miniGameScreenViews2 = this.binding;
        if (miniGameScreenViews2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            miniGameScreenViews2 = null;
        }
        pairArr[0] = TuplesKt.to(billNominal2, makeSlot(miniGameScreenViews2.getSlot1Container()));
        BillNominal billNominal3 = BillNominal.TEN;
        MiniGameScreenViews miniGameScreenViews3 = this.binding;
        if (miniGameScreenViews3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            miniGameScreenViews3 = null;
        }
        pairArr[1] = TuplesKt.to(billNominal3, makeSlot(miniGameScreenViews3.getSlot10Container()));
        BillNominal billNominal4 = BillNominal.FIFTY;
        MiniGameScreenViews miniGameScreenViews4 = this.binding;
        if (miniGameScreenViews4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            miniGameScreenViews4 = null;
        }
        pairArr[2] = TuplesKt.to(billNominal4, makeSlot(miniGameScreenViews4.getSlot50Container()));
        BillNominal billNominal5 = BillNominal.HUNDRED;
        MiniGameScreenViews miniGameScreenViews5 = this.binding;
        if (miniGameScreenViews5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            miniGameScreenViews5 = null;
        }
        pairArr[3] = TuplesKt.to(billNominal5, makeSlot(miniGameScreenViews5.getSlot100Container()));
        Map<BillNominal, SlotViews> mutableMapOf = MapsKt.mutableMapOf(pairArr);
        MiniGameScreenViews miniGameScreenViews6 = this.binding;
        if (miniGameScreenViews6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            miniGameScreenViews6 = null;
        }
        View slotExtraContainer = miniGameScreenViews6.getSlotExtraContainer();
        if (slotExtraContainer != null) {
            mutableMapOf.put(BillNominal.EXTRA, makeSlot(slotExtraContainer));
        }
        this.slotViews = mutableMapOf;
        if (i2 == 4) {
            Map mapOf = MapsKt.mapOf(TuplesKt.to(BillNominal.ONE, Integer.valueOf(R.string.atm_lamps_red)), TuplesKt.to(BillNominal.TEN, Integer.valueOf(R.string.atm_lamps_blue)), TuplesKt.to(BillNominal.FIFTY, Integer.valueOf(R.string.atm_lamps_yellow)), TuplesKt.to(BillNominal.HUNDRED, Integer.valueOf(R.string.atm_lamps_green)));
            for (Map.Entry<BillNominal, SlotViews> entry : mutableMapOf.entrySet()) {
                SlotViews value = entry.getValue();
                Integer num = (Integer) mapOf.get(entry.getKey());
                if (num != null) {
                    int intValue = num.intValue();
                    TextView textView = (TextView) value.getContainer().findViewById(R.id.slotLabel);
                    if (textView != null) {
                        textView.setText(intValue);
                    }
                }
            }
        }
        setupUi();
        prepareNextEvidenceNominal$default(this, null, 1, null);
        MiniGameScreenViews miniGameScreenViews7 = this.binding;
        if (miniGameScreenViews7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            miniGameScreenViews7 = null;
        }
        miniGameScreenViews7.getSourceImage().post(new Runnable() {
            @Override
            public final void run() {
                AtmScreen.prepareNextEvidenceNominal$default(AtmScreen.this, null, 1, null);
            }
        });
        setupTouchHandling();
        MiniGameScreenViews miniGameScreenViews8 = this.binding;
        if (miniGameScreenViews8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            miniGameScreenViews = miniGameScreenViews8;
        }
        miniGameScreenViews.getClose().setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                AtmScreen.this.closeScreen();
            }
        });
    }

    @Override
    public void setVisibility(boolean z) {
        super.setVisibility(z);
        if (z) {
            return;
        }
        MinigameSoundPlayer minigameSoundPlayer = this.lampSounds;
        if (minigameSoundPlayer != null) {
            minigameSoundPlayer.stopMusic();
        }
        if (this.slotViews == null) {
            this.baseScreen.removeAllViews();
            return;
        }
        if (this.type == 3) {
            for (BillNominal billNominal : this.sealInstalledCounts.keySet()) {
                this.sealInstalledCounts.put(billNominal, 0);
            }
        }
        if (this.type == 4) {
            resetLampCounts();
        }
        clearSelectedSlots();
        resetDragState(true);
        for (SlotState slotState : this.slotStates.values()) {
            slotState.setBusy(false);
            slotState.setBillsCount(0);
        }
        for (BillNominal billNominal2 : BillNominal.getEntries()) {
            Map<BillNominal, SlotViews> map = this.slotViews;
            if (map == null) {
                Intrinsics.throwUninitializedPropertyAccessException("slotViews");
                map = null;
            }
            SlotViews slotViews = map.get(billNominal2);
            if (slotViews != null) {
                slotViews.getTray().animate().cancel();
                slotViews.getTray().setTranslationY(0.0f);
                refreshSlotBills(billNominal2);
            }
        }
        this.baseScreen.removeAllViews();
    }

    @Override
    public void onRemovedFromStore(UIElementEvictionReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        MinigameSoundPlayer minigameSoundPlayer = this.lampSounds;
        if (minigameSoundPlayer != null) {
            minigameSoundPlayer.release();
        }
        this.lampSounds = null;
        super.onRemovedFromStore(reason);
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/arizonagames/feature/minigames/atm/AtmScreen$Spawner;", "Lru/mrlargha/commonui/core/UIElementAbstractSpawner;", "<init>", "()V", "create", "Lru/mrlargha/commonui/core/SAMPUIElement;", "targetActivity", "Landroid/app/Activity;", "backendID", "", "correctIds", "", "Lru/mrlargha/commonui/core/UIElementID;", "getCorrectIds", "()Ljava/util/Set;", "atm"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Spawner extends UIElementAbstractSpawner {
        private final Set<UIElementID> correctIds = SetsKt.setOf(UIElementID.ATM_MINIGAME);

        @Override
        public SAMPUIElement create(Activity targetActivity, int i) {
            Intrinsics.checkNotNullParameter(targetActivity, "targetActivity");
            return new AtmScreen(targetActivity, i);
        }

        @Override
        public Set<UIElementID> getCorrectIds() {
            return this.correctIds;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/arizonagames/feature/minigames/atm/AtmScreen$Companion;", "", "<init>", "()V", "TYPE_LAMPS", "", "LAMP_HINT_HOLD_MS", "", "atm"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Override
    public void onBackendMessageHandled(String data, int i) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (i == 0) {
            Object obj = null;
            if (MapperKt.isJsonValid(data) && !Intrinsics.areEqual(data, AbstractJsonLexerKt.NULL) && !Intrinsics.areEqual(data, "{}") && data.length() != 0) {
                try {
                    obj = MapperKt.getGson().fromJson(data, (Class<Object>) AtmData.class);
                } catch (JsonParseException unused) {
                }
            }
            setData((AtmData) obj);
        }
    }
}

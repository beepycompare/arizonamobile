package com.arizonagames.feature.minigames.ashinspection;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Outline;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewTreeObserver;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.arizona.launcher.updater.apk.LauncherApkNetworkPolicy;
import com.arizonagames.feature.minigames.ashinspection.AshInspectionScreen;
import com.arizonagames.feature.minigames.ashinspection.databinding.AshInspectionScreenBinding;
import com.arizonagames.feature.minigames.ashinspection.databinding.AshInspectionSlotBinding;
import com.arizonagames.feature.minigames.ashinspection.model.AshColumn;
import com.arizonagames.feature.minigames.ashinspection.model.AshFinding;
import com.arizonagames.feature.minigames.ashinspection.ui.AshActBoard;
import com.arizonagames.feature.minigames.ashinspection.ui.AshDropZoneView;
import com.arizonagames.feature.minigames.ashinspection.ui.AshSceneView;
import com.arizonagames.feature.minigames.ashinspection.ui.AshStampView;
import com.arizonagames.feature.minigames.ashinspection.ui.AshTimerView;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.JsonParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import ru.mrlargha.commonui.core.SAMPUIElement;
import ru.mrlargha.commonui.core.UIElementAbstractSpawner;
import ru.mrlargha.commonui.core.UIElementID;
import ru.mrlargha.commonui.core.cache.UIElementEvictionReason;
import ru.mrlargha.commonui.elements.donate.presentation.adapters.DonateAuctionLotsAdapter;
import ru.mrlargha.commonui.utils.MapperKt;
import ru.mrlargha.commonui.utils.MinigameSoundPlayer;
import ru.mrlargha.commonui.utils.MinigameSoundSet;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
@Metadata(d1 = {"\u0000±\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t*\u0001&\u0018\u0000 `2\u00020\u0001:\u0003^_`B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\u0005H\u0016J\u0012\u0010-\u001a\u00020)2\b\u0010.\u001a\u0004\u0018\u00010/H\u0002J\b\u00100\u001a\u00020)H\u0002J\u0010\u00101\u001a\u00020)2\u0006\u00102\u001a\u00020\u0005H\u0002J\u0010\u00103\u001a\u00020)2\u0006\u00102\u001a\u00020\u0005H\u0002J\u0010\u00104\u001a\u00020)2\u0006\u00102\u001a\u00020\u0005H\u0002J\u0010\u00105\u001a\u00020)2\u0006\u00106\u001a\u00020\u0005H\u0002J\u0018\u00107\u001a\u00020)2\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u000209H\u0002J\u0018\u0010;\u001a\u00020)2\u0006\u0010<\u001a\u00020\u001f2\u0006\u0010=\u001a\u00020>H\u0002J\b\u0010?\u001a\u00020)H\u0002J\b\u0010@\u001a\u00020\u0019H\u0002J\b\u0010A\u001a\u00020)H\u0002J \u0010B\u001a\u00020)2\u0006\u00106\u001a\u00020\u00052\u0006\u0010=\u001a\u00020>2\u0006\u0010C\u001a\u00020\u0019H\u0002J\u0010\u0010D\u001a\u00020)2\u0006\u0010E\u001a\u00020\u0005H\u0002J\b\u0010F\u001a\u00020)H\u0002J\b\u0010G\u001a\u00020)H\u0002J\b\u0010H\u001a\u00020)H\u0002J\b\u0010I\u001a\u00020)H\u0002J\u001a\u0010J\u001a\u00020)2\u0006\u0010K\u001a\u00020+2\b\u0010L\u001a\u0004\u0018\u00010+H\u0002J\b\u0010M\u001a\u00020)H\u0002J\u0010\u0010N\u001a\u00020)2\u0006\u0010O\u001a\u00020PH\u0016J\u0010\u0010Q\u001a\u00020)2\u0006\u0010L\u001a\u00020RH\u0016J\b\u0010S\u001a\u00020)H\u0002J\u001e\u0010T\u001a\u00020)2\u0006\u0010U\u001a\u00020V2\f\u0010W\u001a\b\u0012\u0004\u0012\u00020)0XH\u0002J\u001e\u0010Y\u001a\u00020)2\u0006\u0010C\u001a\u00020\u00192\f\u0010W\u001a\b\u0012\u0004\u0012\u00020)0XH\u0002J\u0010\u0010Z\u001a\u00020)2\u0006\u0010U\u001a\u00020VH\u0002J\u0010\u0010[\u001a\u00020)2\u0006\u0010U\u001a\u00020VH\u0002J\u0018\u0010\\\u001a\u00020)2\u0006\u0010U\u001a\u00020V2\u0006\u0010]\u001a\u000209H\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\u001f0\u001ej\b\u0012\u0004\u0012\u00020\u001f` X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010!\u001a\u0012\u0012\u0004\u0012\u00020\"0\u001ej\b\u0012\u0004\u0012\u00020\"` X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010#\u001a\u0012\u0012\u0004\u0012\u00020$0\u001ej\b\u0012\u0004\u0012\u00020$` X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u00020&X\u0082\u0004¢\u0006\u0004\n\u0002\u0010'¨\u0006a"}, d2 = {"Lcom/arizonagames/feature/minigames/ashinspection/AshInspectionScreen;", "Lru/mrlargha/commonui/core/SAMPUIElement;", "targetActivity", "Landroid/app/Activity;", "backendID", "", "<init>", "(Landroid/app/Activity;I)V", "binding", "Lcom/arizonagames/feature/minigames/ashinspection/databinding/AshInspectionScreenBinding;", "context", "Landroid/content/Context;", "kotlin.jvm.PlatformType", "handler", "Landroid/os/Handler;", "sounds", "Lru/mrlargha/commonui/utils/MinigameSoundPlayer;", "board", "Lcom/arizonagames/feature/minigames/ashinspection/ui/AshActBoard;", "session", "Lcom/arizonagames/feature/minigames/ashinspection/AshSession;", TypedValues.CycleType.S_WAVE_PHASE, "Lcom/arizonagames/feature/minigames/ashinspection/AshInspectionScreen$Phase;", "generation", "deadlineMs", "", "searchLeftMs", "foundCount", AshInspectionProtocol.REASON_ERRORS, "slots", "Ljava/util/ArrayList;", "Lcom/arizonagames/feature/minigames/ashinspection/databinding/AshInspectionSlotBinding;", "Lkotlin/collections/ArrayList;", "errorIcons", "Landroid/widget/ImageView;", "animators", "Landroid/animation/Animator;", DonateAuctionLotsAdapter.PAYLOAD_TICK, "com/arizonagames/feature/minigames/ashinspection/AshInspectionScreen$tick$1", "Lcom/arizonagames/feature/minigames/ashinspection/AshInspectionScreen$tick$1;", "onBackendMessageHandled", "", "data", "", "subId", TtmlNode.START, "dto", "Lcom/arizonagames/feature/minigames/ashinspection/AshInspectionStartDto;", "resetStageViews", "buildSlots", "count", "buildErrorIcons", "showStartHint", "handleTraceTap", FirebaseAnalytics.Param.INDEX, "handleMissTap", "x", "", "y", "fillSlot", "slot", "finding", "Lcom/arizonagames/feature/minigames/ashinspection/model/AshFinding;", "updateFoundCount", "remainingMs", "startTransition", "flyToCard", "delayMs", "handlePlacedCorrectly", "placedCount", "handlePlacedWrong", "showSuccess", "showErrorsFail", "onTimeUp", "sendResult", "result", "reason", "onCloseClick", "setVisibility", "visible", "", "onRemovedFromStore", "Lru/mrlargha/commonui/core/cache/UIElementEvictionReason;", "stopAll", "onNextPreDraw", "view", "Landroid/view/View;", "block", "Lkotlin/Function0;", "postGuarded", "fadeOut", "fadeIn", "shake", "amplitude", "Phase", "Spawner", "Companion", "ash-inspection"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class AshInspectionScreen extends SAMPUIElement {
    @Deprecated
    public static final long CROSS_OUT_MS = 450;
    @Deprecated
    public static final long FAIL_HOLD_MS = 2000;
    @Deprecated
    public static final long FLY_MS = 520;
    @Deprecated
    public static final long FLY_STAGGER_MS = 60;
    @Deprecated
    public static final long FOUND_LAST_DELAY_MS = 450;
    @Deprecated
    public static final long SHEET_SLIDE_MS = 450;
    @Deprecated
    public static final long STAGE_FADE_MS = 250;
    @Deprecated
    public static final long START_HINT_MS = 1500;
    @Deprecated
    public static final long SUCCESS_HOLD_MS = 1000;
    @Deprecated
    public static final long TICK_MS = 50;
    @Deprecated
    public static final long TIME_STAMP_DELAY_MS = 350;
    @Deprecated
    public static final long TRANSITION_MS = 800;
    @Deprecated
    public static final long WRONG_RETURN_MS = 520;
    private final ArrayList<Animator> animators;
    private final AshInspectionScreenBinding binding;
    private final AshActBoard board;
    private final Context context;
    private long deadlineMs;
    private final ArrayList<ImageView> errorIcons;
    private int errors;
    private int foundCount;
    private int generation;
    private final Handler handler;
    private Phase phase;
    private long searchLeftMs;
    private AshSession session;
    private final ArrayList<AshInspectionSlotBinding> slots;
    private final MinigameSoundPlayer sounds;
    private final AshInspectionScreen$tick$1 tick;
    private static final Companion Companion = new Companion(null);
    private static final int COLOR_ORANGE = Color.rgb(255, 140, 0);
    private static final int COLOR_SLOT_FOUND = Color.argb(90, 255, 140, 0);
    private static final int COLOR_ERROR_ON = Color.rgb(255, 82, 63);
    private static final int COLOR_ERROR_OFF = Color.rgb(114, 107, 104);

    public AshInspectionScreen(Activity targetActivity, int i) {
        super(targetActivity, i);
        Intrinsics.checkNotNullParameter(targetActivity, "targetActivity");
        AshInspectionScreenBinding inflate = AshInspectionScreenBinding.inflate(targetActivity.getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        Context context = inflate.getRoot().getContext();
        this.context = context;
        this.handler = new Handler(Looper.getMainLooper());
        MinigameSoundPlayer minigameSoundPlayer = new MinigameSoundPlayer();
        minigameSoundPlayer.useSoundSet(targetActivity, new MinigameSoundSet(Integer.valueOf(R.raw.ash_inspection_music), null, null, null, null, null, null, null, CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.raw.ash_inspection_flashlight), Integer.valueOf(R.raw.ash_inspection_trace_found), Integer.valueOf(R.raw.ash_inspection_trace_miss), Integer.valueOf(R.raw.ash_inspection_act_open), Integer.valueOf(R.raw.ash_inspection_card_ok), Integer.valueOf(R.raw.ash_inspection_card_wrong), Integer.valueOf(R.raw.ash_inspection_pen), Integer.valueOf(R.raw.ash_inspection_stamp), Integer.valueOf(R.raw.ash_inspection_success), Integer.valueOf(R.raw.ash_inspection_fail)}), LauncherApkNetworkPolicy.IPV6_UNIQUE_LOCAL_MASK, null));
        this.sounds = minigameSoundPlayer;
        LayoutInflater layoutInflater = targetActivity.getLayoutInflater();
        Intrinsics.checkNotNullExpressionValue(layoutInflater, "getLayoutInflater(...)");
        LinearLayout ashCards = inflate.ashCards;
        Intrinsics.checkNotNullExpressionValue(ashCards, "ashCards");
        FrameLayout ashDragLayer = inflate.ashDragLayer;
        Intrinsics.checkNotNullExpressionValue(ashDragLayer, "ashDragLayer");
        AshColumn ashColumn = AshColumn.CAUSE;
        AshDropZoneView ashZoneCause = inflate.ashZoneCause;
        Intrinsics.checkNotNullExpressionValue(ashZoneCause, "ashZoneCause");
        LinearLayout ashEntriesCause = inflate.ashEntriesCause;
        Intrinsics.checkNotNullExpressionValue(ashEntriesCause, "ashEntriesCause");
        TextView ashHintCause = inflate.ashHintCause;
        Intrinsics.checkNotNullExpressionValue(ashHintCause, "ashHintCause");
        AshColumn ashColumn2 = AshColumn.DAMAGE;
        AshDropZoneView ashZoneDamage = inflate.ashZoneDamage;
        Intrinsics.checkNotNullExpressionValue(ashZoneDamage, "ashZoneDamage");
        LinearLayout ashEntriesDamage = inflate.ashEntriesDamage;
        Intrinsics.checkNotNullExpressionValue(ashEntriesDamage, "ashEntriesDamage");
        TextView ashHintDamage = inflate.ashHintDamage;
        Intrinsics.checkNotNullExpressionValue(ashHintDamage, "ashHintDamage");
        this.board = new AshActBoard(layoutInflater, ashCards, ashDragLayer, MapsKt.mapOf(TuplesKt.to(ashColumn, new AshActBoard.Zone(ashZoneCause, ashEntriesCause, ashHintCause)), TuplesKt.to(ashColumn2, new AshActBoard.Zone(ashZoneDamage, ashEntriesDamage, ashHintDamage))), new AshActBoard.Listener() {
            @Override
            public void onDroppedCorrectly() {
                AshInspectionScreen.this.sounds.playSound(R.raw.ash_inspection_card_ok);
            }

            @Override
            public void onPlacedCorrectly(AshFinding finding, int i2) {
                Intrinsics.checkNotNullParameter(finding, "finding");
                AshInspectionScreen.this.handlePlacedCorrectly(i2);
            }

            @Override
            public void onPlacedWrong(AshFinding finding) {
                Intrinsics.checkNotNullParameter(finding, "finding");
                AshInspectionScreen.this.handlePlacedWrong();
            }
        });
        this.phase = Phase.IDLE;
        this.searchLeftMs = -1L;
        this.slots = new ArrayList<>();
        this.errorIcons = new ArrayList<>();
        this.animators = new ArrayList<>();
        this.tick = new Runnable() {
            @Override
            public void run() {
                AshInspectionScreen.Phase phase;
                long remainingMs;
                AshInspectionScreenBinding ashInspectionScreenBinding;
                AshSession ashSession;
                Handler handler;
                phase = AshInspectionScreen.this.phase;
                if (phase != AshInspectionScreen.Phase.SEARCH) {
                    return;
                }
                remainingMs = AshInspectionScreen.this.remainingMs();
                ashInspectionScreenBinding = AshInspectionScreen.this.binding;
                AshTimerView ashTimerView = ashInspectionScreenBinding.ashTimer;
                ashSession = AshInspectionScreen.this.session;
                ashTimerView.setTime(remainingMs, ashSession != null ? ashSession.getTimeMs() : 1L);
                int i2 = (remainingMs > 0L ? 1 : (remainingMs == 0L ? 0 : -1));
                AshInspectionScreen ashInspectionScreen = AshInspectionScreen.this;
                if (i2 <= 0) {
                    ashInspectionScreen.onTimeUp();
                    return;
                }
                handler = ashInspectionScreen.handler;
                handler.postDelayed(this, 50L);
            }
        };
        FrameLayout root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        SAMPUIElement.addViewToConstraintLayout$default(this, root, -1, -1, false, 8, null);
        inflate.ashScene.setListener(new AshSceneView.Listener() {
            @Override
            public void onTouchStart() {
                AshInspectionScreen.this.sounds.playSound(R.raw.ash_inspection_flashlight);
            }

            @Override
            public void onTraceTap(int i2) {
                AshInspectionScreen.this.handleTraceTap(i2);
            }

            @Override
            public void onMissTap(float f, float f2) {
                AshInspectionScreen.this.handleMissTap(f, f2);
            }
        });
        inflate.ashClose.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                AshInspectionScreen.this.onCloseClick();
            }
        });
        AshStampView ashStampView = inflate.ashStampSuccess;
        String string = context.getString(R.string.ash_inspection_stamp_success);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        ashStampView.setText(string);
        AshStampView ashStampView2 = inflate.ashStampTime;
        String string2 = context.getString(R.string.ash_inspection_stamp_time);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        ashStampView2.setText(string2);
        AshStampView ashStampView3 = inflate.ashStampErrors;
        String string3 = context.getString(R.string.ash_inspection_stamp_errors);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        ashStampView3.setText(string3);
        inflate.ashStampErrors.setTextSizePx(context.getResources().getDimension(ru.mrlargha.commonui.R.dimen._10sdp));
        inflate.ashStampTime.setTextSizePx(context.getResources().getDimension(ru.mrlargha.commonui.R.dimen._20sdp));
        final float dimension = context.getResources().getDimension(ru.mrlargha.commonui.R.dimen._13sdp);
        inflate.ashPanel.setOutlineProvider(new ViewOutlineProvider() {
            @Override
            public void getOutline(View view, Outline outline) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(outline, "outline");
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), dimension);
            }
        });
        inflate.ashPanel.setClipToOutline(true);
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/arizonagames/feature/minigames/ashinspection/AshInspectionScreen$Phase;", "", "<init>", "(Ljava/lang/String;I)V", "IDLE", "SEARCH", "TRANSITION", "ACT", "RESULT", "DONE", "ash-inspection"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Phase {
        private static final EnumEntries $ENTRIES;
        private static final Phase[] $VALUES;
        public static final Phase IDLE = new Phase("IDLE", 0);
        public static final Phase SEARCH = new Phase("SEARCH", 1);
        public static final Phase TRANSITION = new Phase("TRANSITION", 2);
        public static final Phase ACT = new Phase("ACT", 3);
        public static final Phase RESULT = new Phase("RESULT", 4);
        public static final Phase DONE = new Phase("DONE", 5);

        private static final Phase[] $values() {
            return new Phase[]{IDLE, SEARCH, TRANSITION, ACT, RESULT, DONE};
        }

        public static EnumEntries<Phase> getEntries() {
            return $ENTRIES;
        }

        public static Phase valueOf(String str) {
            return (Phase) Enum.valueOf(Phase.class, str);
        }

        public static Phase[] values() {
            return (Phase[]) $VALUES.clone();
        }

        static {
            Phase[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private Phase(String str, int i) {
        }
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void start(com.arizonagames.feature.minigames.ashinspection.AshInspectionStartDto r8) {
        /*
            Method dump skipped, instructions count: 441
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizonagames.feature.minigames.ashinspection.AshInspectionScreen.start(com.arizonagames.feature.minigames.ashinspection.AshInspectionStartDto):void");
    }

    private final void resetStageViews() {
        this.binding.ashStage2.setVisibility(8);
        this.binding.ashStage2.setAlpha(1.0f);
        this.binding.ashReport.setTranslationX(0.0f);
        this.binding.ashBackSheet.setTranslationX(0.0f);
        this.binding.ashPanel.setTranslationX(0.0f);
        LinearLayout ashSearchStatus = this.binding.ashSearchStatus;
        Intrinsics.checkNotNullExpressionValue(ashSearchStatus, "ashSearchStatus");
        CustomCardView ashBottomHint = this.binding.ashBottomHint;
        Intrinsics.checkNotNullExpressionValue(ashBottomHint, "ashBottomHint");
        for (ViewGroup viewGroup : CollectionsKt.listOf((Object[]) new ViewGroup[]{ashSearchStatus, ashBottomHint})) {
            viewGroup.animate().cancel();
            viewGroup.setVisibility(0);
            viewGroup.setAlpha(1.0f);
        }
        this.binding.ashReportStatus.animate().cancel();
        this.binding.ashReportStatus.setVisibility(8);
        this.binding.ashStartHint.animate().cancel();
        this.binding.ashStartHint.setAlpha(0.0f);
        this.binding.ashTimeResult.setVisibility(8);
        this.binding.ashTimeTryAgain.setAlpha(0.0f);
        this.binding.ashErrorsResult.setVisibility(8);
        this.binding.ashErrorsTryAgain.setAlpha(0.0f);
        this.binding.ashStampSuccess.reset();
        this.binding.ashStampTime.reset();
        this.binding.ashStampErrors.reset();
        this.binding.ashStampTime.setVisibility(0);
        this.binding.ashStampErrors.setVisibility(0);
        this.binding.ashCrossOut.reset();
        this.binding.ashDragLayer.removeAllViews();
    }

    private final void buildSlots(int i) {
        this.binding.ashSlots.removeAllViews();
        this.slots.clear();
        for (int i2 = 0; i2 < i; i2++) {
            AshInspectionSlotBinding inflate = AshInspectionSlotBinding.inflate(getTargetActivity().getLayoutInflater(), this.binding.ashSlots, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            if (i2 == 0) {
                ViewGroup.LayoutParams layoutParams = inflate.getRoot().getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                ((LinearLayout.LayoutParams) layoutParams).setMarginStart(0);
            }
            this.binding.ashSlots.addView(inflate.getRoot());
            this.slots.add(inflate);
        }
    }

    private final void buildErrorIcons(int i) {
        this.binding.ashErrorIcons.removeAllViews();
        this.errorIcons.clear();
        int dimensionPixelSize = this.context.getResources().getDimensionPixelSize(ru.mrlargha.commonui.R.dimen._11sdp);
        int dimensionPixelSize2 = this.context.getResources().getDimensionPixelSize(ru.mrlargha.commonui.R.dimen._6sdp);
        for (int i2 = 0; i2 < i; i2++) {
            ImageView imageView = new ImageView(this.context);
            imageView.setImageResource(R.drawable.ash_inspection_ic_cross);
            imageView.setColorFilter(COLOR_ERROR_OFF);
            imageView.setImportantForAccessibility(2);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize);
            if (i2 > 0) {
                layoutParams.setMarginStart(dimensionPixelSize2);
            }
            this.binding.ashErrorIcons.addView(imageView, layoutParams);
            this.errorIcons.add(imageView);
        }
    }

    private final void showStartHint(int i) {
        this.binding.ashStartHintText.setText(this.context.getResources().getQuantityString(R.plurals.ash_inspection_start_hint, i, Integer.valueOf(i)));
        this.binding.ashStartHint.animate().alpha(1.0f).setStartDelay(0L).setDuration(150L).withEndAction(new Runnable() {
            @Override
            public final void run() {
                AshInspectionScreen.this.binding.ashStartHint.animate().alpha(0.0f).setStartDelay(1500L).setDuration(250L).start();
            }
        }).start();
    }

    public final void handleTraceTap(int i) {
        AshPlacedFinding ashPlacedFinding;
        AshSession ashSession = this.session;
        if (ashSession == null || this.phase != Phase.SEARCH || (ashPlacedFinding = (AshPlacedFinding) CollectionsKt.getOrNull(ashSession.getFindings(), i)) == null) {
            return;
        }
        this.sounds.playSound(R.raw.ash_inspection_trace_found);
        this.binding.ashScene.markFound(i);
        AshInspectionSlotBinding ashInspectionSlotBinding = (AshInspectionSlotBinding) CollectionsKt.getOrNull(this.slots, this.foundCount);
        if (ashInspectionSlotBinding != null) {
            fillSlot(ashInspectionSlotBinding, ashPlacedFinding.getFinding());
        }
        this.foundCount++;
        updateFoundCount();
        if (this.foundCount >= ashSession.getFindings().size()) {
            this.searchLeftMs = remainingMs();
            this.phase = Phase.TRANSITION;
            this.binding.ashScene.setInputEnabled(false);
            postGuarded(450L, new Function0() {
                @Override
                public final Object invoke() {
                    return AshInspectionScreen.handleTraceTap$lambda$1(AshInspectionScreen.this);
                }
            });
        }
    }

    static final Unit handleTraceTap$lambda$1(AshInspectionScreen ashInspectionScreen) {
        ashInspectionScreen.startTransition();
        return Unit.INSTANCE;
    }

    public final void handleMissTap(float f, float f2) {
        AshSession ashSession = this.session;
        if (ashSession != null && this.phase == Phase.SEARCH) {
            this.sounds.playSound(R.raw.ash_inspection_trace_miss);
            this.binding.ashScene.showMiss(f, f2);
            this.deadlineMs -= ashSession.getPenaltyMs();
            this.binding.ashTimer.jolt();
            this.handler.removeCallbacks(this.tick);
            this.handler.post(this.tick);
        }
    }

    private final void fillSlot(AshInspectionSlotBinding ashInspectionSlotBinding, AshFinding ashFinding) {
        CustomCardView root = ashInspectionSlotBinding.getRoot();
        root.setBackground(COLOR_SLOT_FOUND);
        root.setBorder(COLOR_ORANGE);
        ashInspectionSlotBinding.ashSlotIcon.setImageResource(ashFinding.getCardIcon());
        ashInspectionSlotBinding.ashSlotIcon.setVisibility(0);
        ashInspectionSlotBinding.getRoot().setScaleX(0.7f);
        ashInspectionSlotBinding.getRoot().setScaleY(0.7f);
        ashInspectionSlotBinding.getRoot().animate().scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(new DecelerateInterpolator()).start();
    }

    private final void updateFoundCount() {
        List<AshPlacedFinding> findings;
        TextView textView = this.binding.ashFoundCount;
        Context context = this.context;
        int i = R.string.ash_inspection_found_count;
        Integer valueOf = Integer.valueOf(this.foundCount);
        AshSession ashSession = this.session;
        textView.setText(context.getString(i, valueOf, Integer.valueOf((ashSession == null || (findings = ashSession.getFindings()) == null) ? 4 : findings.size())));
    }

    public final long remainingMs() {
        return RangesKt.coerceAtLeast(this.deadlineMs - SystemClock.elapsedRealtime(), 0L);
    }

    private final void startTransition() {
        final AshSession ashSession = this.session;
        if (ashSession == null) {
            return;
        }
        this.handler.removeCallbacks(this.tick);
        this.sounds.playSound(R.raw.ash_inspection_act_open);
        this.binding.ashScene.flash();
        AshSceneView ashScene = this.binding.ashScene;
        Intrinsics.checkNotNullExpressionValue(ashScene, "ashScene");
        AshSceneView.setMode$default(ashScene, AshSceneView.Mode.BLURRED, false, 2, null);
        LinearLayout ashSearchStatus = this.binding.ashSearchStatus;
        Intrinsics.checkNotNullExpressionValue(ashSearchStatus, "ashSearchStatus");
        fadeOut(ashSearchStatus);
        CustomCardView ashBottomHint = this.binding.ashBottomHint;
        Intrinsics.checkNotNullExpressionValue(ashBottomHint, "ashBottomHint");
        fadeOut(ashBottomHint);
        this.binding.ashStartHint.animate().cancel();
        this.binding.ashStartHint.setAlpha(0.0f);
        LinearLayout ashReportStatus = this.binding.ashReportStatus;
        Intrinsics.checkNotNullExpressionValue(ashReportStatus, "ashReportStatus");
        fadeIn(ashReportStatus);
        this.binding.ashStage2.setAlpha(0.0f);
        this.binding.ashStage2.setVisibility(0);
        this.board.setCardsAlpha(0.0f);
        final int i = this.generation;
        FrameLayout ashStage2 = this.binding.ashStage2;
        Intrinsics.checkNotNullExpressionValue(ashStage2, "ashStage2");
        onNextPreDraw(ashStage2, new Function0() {
            @Override
            public final Object invoke() {
                return AshInspectionScreen.startTransition$lambda$0(i, this, ashSession);
            }
        });
    }

    static final Unit startTransition$lambda$0(int i, final AshInspectionScreen ashInspectionScreen, AshSession ashSession) {
        if (i != ashInspectionScreen.generation) {
            return Unit.INSTANCE;
        }
        ashInspectionScreen.binding.ashStage2.animate().alpha(1.0f).setDuration(250L).start();
        float width = ashInspectionScreen.binding.ashPanel.getWidth() * 0.55f;
        FrameLayout ashReport = ashInspectionScreen.binding.ashReport;
        Intrinsics.checkNotNullExpressionValue(ashReport, "ashReport");
        int i2 = 0;
        ImageView ashBackSheet = ashInspectionScreen.binding.ashBackSheet;
        Intrinsics.checkNotNullExpressionValue(ashBackSheet, "ashBackSheet");
        for (View view : CollectionsKt.listOf((Object[]) new View[]{ashReport, ashBackSheet})) {
            view.setTranslationX(width);
            view.animate().translationX(0.0f).setDuration(450L).setInterpolator(new DecelerateInterpolator(1.6f)).start();
        }
        for (Object obj : ashSession.getFindings()) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ashInspectionScreen.flyToCard(i2, ((AshPlacedFinding) obj).getFinding(), i2 * 60);
            i2 = i3;
        }
        ashInspectionScreen.postGuarded(800L, new Function0() {
            @Override
            public final Object invoke() {
                Unit startTransition$lambda$0$2;
                startTransition$lambda$0$2 = AshInspectionScreen.startTransition$lambda$0$2(AshInspectionScreen.this);
                return startTransition$lambda$0$2;
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit startTransition$lambda$0$2(AshInspectionScreen ashInspectionScreen) {
        ashInspectionScreen.phase = Phase.ACT;
        ashInspectionScreen.board.setInputEnabled(true);
        return Unit.INSTANCE;
    }

    private final void flyToCard(int i, final AshFinding ashFinding, long j) {
        PointF traceCenter = this.binding.ashScene.traceCenter(i);
        Rect cardIconRect = this.board.cardIconRect(ashFinding);
        if (traceCenter == null || cardIconRect == null) {
            this.board.revealCard(ashFinding);
            return;
        }
        int coerceAtLeast = RangesKt.coerceAtLeast((int) this.binding.ashScene.traceSize(i), 1);
        final ImageView imageView = new ImageView(this.context);
        imageView.setImageResource(ashFinding.getCardIcon());
        imageView.setImportantForAccessibility(2);
        float f = coerceAtLeast;
        float f2 = f / 2.0f;
        imageView.setTranslationX(traceCenter.x - f2);
        imageView.setTranslationY(traceCenter.y - f2);
        this.binding.ashDragLayer.addView(imageView, new FrameLayout.LayoutParams(coerceAtLeast, coerceAtLeast));
        float width = cardIconRect.width() / f;
        imageView.animate().translationX(cardIconRect.centerX() - f2).translationY(cardIconRect.centerY() - f2).scaleX(width).scaleY(width).setStartDelay(j).setDuration(520L).setInterpolator(new DecelerateInterpolator(1.4f)).withEndAction(new Runnable() {
            @Override
            public final void run() {
                AshInspectionScreen.flyToCard$lambda$1(AshInspectionScreen.this, imageView, ashFinding);
            }
        }).start();
    }

    static final void flyToCard$lambda$1(AshInspectionScreen ashInspectionScreen, ImageView imageView, AshFinding ashFinding) {
        ashInspectionScreen.binding.ashDragLayer.removeView(imageView);
        ashInspectionScreen.board.revealCard(ashFinding);
    }

    public final void handlePlacedCorrectly(int i) {
        AshSession ashSession = this.session;
        if (ashSession != null && this.phase == Phase.ACT) {
            this.sounds.playSound(R.raw.ash_inspection_pen);
            if (i >= ashSession.getFindings().size()) {
                this.phase = Phase.RESULT;
                this.board.setInputEnabled(false);
                showSuccess();
            }
        }
    }

    public final void handlePlacedWrong() {
        AshSession ashSession = this.session;
        if (ashSession != null && this.phase == Phase.ACT) {
            this.sounds.playSound(R.raw.ash_inspection_card_wrong);
            this.errors++;
            int i = 0;
            for (Object obj : this.errorIcons) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                ((ImageView) obj).setColorFilter(i < this.errors ? COLOR_ERROR_ON : COLOR_ERROR_OFF);
                i = i2;
            }
            ImageView imageView = (ImageView) CollectionsKt.getOrNull(this.errorIcons, this.errors - 1);
            if (imageView != null) {
                imageView.setScaleX(1.5f);
                imageView.setScaleY(1.5f);
                imageView.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
            }
            if (this.errors >= ashSession.getMaxErrors()) {
                this.phase = Phase.RESULT;
                this.board.setInputEnabled(false);
                postGuarded(520L, new Function0() {
                    @Override
                    public final Object invoke() {
                        return AshInspectionScreen.handlePlacedWrong$lambda$2(AshInspectionScreen.this);
                    }
                });
            }
        }
    }

    static final Unit handlePlacedWrong$lambda$2(AshInspectionScreen ashInspectionScreen) {
        ashInspectionScreen.showErrorsFail();
        return Unit.INSTANCE;
    }

    private final void showSuccess() {
        this.sounds.stopMusic();
        this.animators.add(this.binding.ashStampSuccess.slam(new Function0() {
            @Override
            public final Object invoke() {
                return AshInspectionScreen.showSuccess$lambda$0(AshInspectionScreen.this);
            }
        }, new Function0() {
            @Override
            public final Object invoke() {
                return AshInspectionScreen.showSuccess$lambda$1(AshInspectionScreen.this);
            }
        }));
    }

    static final Unit showSuccess$lambda$0(AshInspectionScreen ashInspectionScreen) {
        ashInspectionScreen.sounds.playSound(R.raw.ash_inspection_stamp);
        FrameLayout ashPanel = ashInspectionScreen.binding.ashPanel;
        Intrinsics.checkNotNullExpressionValue(ashPanel, "ashPanel");
        ashInspectionScreen.shake(ashPanel, ashInspectionScreen.context.getResources().getDimension(ru.mrlargha.commonui.R.dimen._2sdp));
        return Unit.INSTANCE;
    }

    static final Unit showSuccess$lambda$1(final AshInspectionScreen ashInspectionScreen) {
        ashInspectionScreen.sounds.playSound(R.raw.ash_inspection_success);
        ashInspectionScreen.postGuarded(1000L, new Function0() {
            @Override
            public final Object invoke() {
                Unit showSuccess$lambda$1$0;
                showSuccess$lambda$1$0 = AshInspectionScreen.showSuccess$lambda$1$0(AshInspectionScreen.this);
                return showSuccess$lambda$1$0;
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit showSuccess$lambda$1$0(AshInspectionScreen ashInspectionScreen) {
        ashInspectionScreen.sendResult("success", null);
        return Unit.INSTANCE;
    }

    private final void showErrorsFail() {
        this.sounds.stopMusic();
        this.sounds.playSound(R.raw.ash_inspection_fail);
        this.binding.ashCrossOut.play(450L);
        this.binding.ashErrorsResult.setVisibility(0);
        postGuarded(225L, new Function0() {
            @Override
            public final Object invoke() {
                return AshInspectionScreen.showErrorsFail$lambda$0(AshInspectionScreen.this);
            }
        });
        postGuarded(2000L, new Function0() {
            @Override
            public final Object invoke() {
                return AshInspectionScreen.showErrorsFail$lambda$1(AshInspectionScreen.this);
            }
        });
    }

    static final Unit showErrorsFail$lambda$0(final AshInspectionScreen ashInspectionScreen) {
        AshStampView ashStampErrors = ashInspectionScreen.binding.ashStampErrors;
        Intrinsics.checkNotNullExpressionValue(ashStampErrors, "ashStampErrors");
        ashInspectionScreen.animators.add(AshStampView.slam$default(ashStampErrors, new Function0() {
            @Override
            public final Object invoke() {
                Unit showErrorsFail$lambda$0$0;
                showErrorsFail$lambda$0$0 = AshInspectionScreen.showErrorsFail$lambda$0$0(AshInspectionScreen.this);
                return showErrorsFail$lambda$0$0;
            }
        }, null, 2, null));
        ashInspectionScreen.binding.ashErrorsTryAgain.animate().alpha(1.0f).setStartDelay(300L).setDuration(200L).start();
        return Unit.INSTANCE;
    }

    public static final Unit showErrorsFail$lambda$0$0(AshInspectionScreen ashInspectionScreen) {
        ashInspectionScreen.sounds.playSound(R.raw.ash_inspection_stamp);
        FrameLayout ashPanel = ashInspectionScreen.binding.ashPanel;
        Intrinsics.checkNotNullExpressionValue(ashPanel, "ashPanel");
        ashInspectionScreen.shake(ashPanel, ashInspectionScreen.context.getResources().getDimension(ru.mrlargha.commonui.R.dimen._2sdp));
        return Unit.INSTANCE;
    }

    static final Unit showErrorsFail$lambda$1(AshInspectionScreen ashInspectionScreen) {
        ashInspectionScreen.sendResult(AshInspectionProtocol.RESULT_FAIL, AshInspectionProtocol.REASON_ERRORS);
        return Unit.INSTANCE;
    }

    public final void onTimeUp() {
        if (this.phase != Phase.SEARCH) {
            return;
        }
        this.phase = Phase.RESULT;
        this.searchLeftMs = 0L;
        this.handler.removeCallbacks(this.tick);
        this.sounds.stopMusic();
        this.sounds.playSound(R.raw.ash_inspection_fail);
        AshTimerView ashTimerView = this.binding.ashTimer;
        AshSession ashSession = this.session;
        ashTimerView.setTime(0L, ashSession != null ? ashSession.getTimeMs() : 1L);
        this.binding.ashScene.setInputEnabled(false);
        AshSceneView ashScene = this.binding.ashScene;
        Intrinsics.checkNotNullExpressionValue(ashScene, "ashScene");
        AshSceneView.setMode$default(ashScene, AshSceneView.Mode.BLACKOUT, false, 2, null);
        LinearLayout ashSearchStatus = this.binding.ashSearchStatus;
        Intrinsics.checkNotNullExpressionValue(ashSearchStatus, "ashSearchStatus");
        fadeOut(ashSearchStatus);
        CustomCardView ashBottomHint = this.binding.ashBottomHint;
        Intrinsics.checkNotNullExpressionValue(ashBottomHint, "ashBottomHint");
        fadeOut(ashBottomHint);
        this.binding.ashStartHint.animate().cancel();
        this.binding.ashStartHint.setAlpha(0.0f);
        this.binding.ashTimeResult.setVisibility(0);
        postGuarded(350L, new Function0() {
            @Override
            public final Object invoke() {
                return AshInspectionScreen.onTimeUp$lambda$0(AshInspectionScreen.this);
            }
        });
        postGuarded(2000L, new Function0() {
            @Override
            public final Object invoke() {
                return AshInspectionScreen.onTimeUp$lambda$1(AshInspectionScreen.this);
            }
        });
    }

    static final Unit onTimeUp$lambda$0(final AshInspectionScreen ashInspectionScreen) {
        AshStampView ashStampTime = ashInspectionScreen.binding.ashStampTime;
        Intrinsics.checkNotNullExpressionValue(ashStampTime, "ashStampTime");
        ashInspectionScreen.animators.add(AshStampView.slam$default(ashStampTime, new Function0() {
            @Override
            public final Object invoke() {
                Unit onTimeUp$lambda$0$0;
                onTimeUp$lambda$0$0 = AshInspectionScreen.onTimeUp$lambda$0$0(AshInspectionScreen.this);
                return onTimeUp$lambda$0$0;
            }
        }, null, 2, null));
        ashInspectionScreen.binding.ashTimeTryAgain.animate().alpha(1.0f).setStartDelay(300L).setDuration(200L).start();
        return Unit.INSTANCE;
    }

    public static final Unit onTimeUp$lambda$0$0(AshInspectionScreen ashInspectionScreen) {
        ashInspectionScreen.sounds.playSound(R.raw.ash_inspection_stamp);
        return Unit.INSTANCE;
    }

    static final Unit onTimeUp$lambda$1(AshInspectionScreen ashInspectionScreen) {
        ashInspectionScreen.sendResult(AshInspectionProtocol.RESULT_FAIL, AshInspectionProtocol.REASON_TIME);
        return Unit.INSTANCE;
    }

    private final void sendResult(String str, String str2) {
        if (this.phase == Phase.DONE) {
            return;
        }
        this.phase = Phase.DONE;
        int i = this.foundCount;
        int i2 = this.errors;
        long j = this.searchLeftMs;
        if (j < 0) {
            j = remainingMs();
        }
        String json = MapperKt.getGson().toJson(new AshInspectionResultDto(str, str2, i, i2, (int) (j / 1000)));
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        notifyClick(0, 1, json);
    }

    public final void onCloseClick() {
        if (this.phase == Phase.IDLE) {
            return;
        }
        stopAll();
        this.sounds.stopMusic();
        this.phase = Phase.DONE;
        SAMPUIElement.notifyClick$default(this, 0, 0, null, 4, null);
    }

    @Override
    public void setVisibility(boolean z) {
        super.setVisibility(z);
        if (z) {
            return;
        }
        stopAll();
        this.sounds.stopMusic();
        this.phase = Phase.IDLE;
    }

    @Override
    public void onRemovedFromStore(UIElementEvictionReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        stopAll();
        this.sounds.release();
        this.binding.ashScene.release();
        super.onRemovedFromStore(reason);
    }

    private final void stopAll() {
        this.generation++;
        this.handler.removeCallbacksAndMessages(null);
        for (Animator animator : this.animators) {
            animator.cancel();
        }
        this.animators.clear();
        this.board.setInputEnabled(false);
        this.board.cancelDrag();
        this.binding.ashScene.setInputEnabled(false);
        this.binding.ashDragLayer.removeAllViews();
    }

    private final void onNextPreDraw(final View view, final Function0<Unit> function0) {
        view.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() {
            @Override
            public boolean onPreDraw() {
                if (view.getViewTreeObserver().isAlive()) {
                    view.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                function0.invoke();
                return true;
            }
        });
        view.invalidate();
    }

    private final void postGuarded(long j, final Function0<Unit> function0) {
        final int i = this.generation;
        this.handler.postDelayed(new Runnable() {
            @Override
            public final void run() {
                AshInspectionScreen.postGuarded$lambda$0(i, this, function0);
            }
        }, j);
    }

    static final void postGuarded$lambda$0(int i, AshInspectionScreen ashInspectionScreen, Function0 function0) {
        if (i == ashInspectionScreen.generation) {
            function0.invoke();
        }
    }

    private final void fadeOut(final View view) {
        view.animate().cancel();
        view.animate().alpha(0.0f).setDuration(200L).withEndAction(new Runnable() {
            @Override
            public final void run() {
                view.setVisibility(8);
            }
        }).start();
    }

    private final void fadeIn(View view) {
        view.animate().cancel();
        view.setAlpha(0.0f);
        view.setVisibility(0);
        view.animate().alpha(1.0f).setDuration(250L).start();
    }

    private final void shake(View view, float f) {
        float f2 = -f;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, View.TRANSLATION_X, 0.0f, f2, f, f2 * 0.6f, 0.6f * f, 0.0f);
        ofFloat.setDuration(260L);
        ofFloat.start();
        this.animators.add(ofFloat);
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/arizonagames/feature/minigames/ashinspection/AshInspectionScreen$Spawner;", "Lru/mrlargha/commonui/core/UIElementAbstractSpawner;", "<init>", "()V", "create", "Lru/mrlargha/commonui/core/SAMPUIElement;", "targetActivity", "Landroid/app/Activity;", "backendID", "", "correctIds", "", "Lru/mrlargha/commonui/core/UIElementID;", "getCorrectIds", "()Ljava/util/Set;", "ash-inspection"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Spawner extends UIElementAbstractSpawner {
        private final Set<UIElementID> correctIds = SetsKt.setOf(UIElementID.ARIZONA_ASH_INSPECTION);

        @Override
        public SAMPUIElement create(Activity targetActivity, int i) {
            Intrinsics.checkNotNullParameter(targetActivity, "targetActivity");
            return new AshInspectionScreen(targetActivity, i);
        }

        @Override
        public Set<UIElementID> getCorrectIds() {
            return this.correctIds;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\t\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\u0018\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0011\u0010\u001a\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015¨\u0006\u001c"}, d2 = {"Lcom/arizonagames/feature/minigames/ashinspection/AshInspectionScreen$Companion;", "", "<init>", "()V", "TICK_MS", "", "START_HINT_MS", "FOUND_LAST_DELAY_MS", "STAGE_FADE_MS", "SHEET_SLIDE_MS", "FLY_MS", "FLY_STAGGER_MS", "TRANSITION_MS", "WRONG_RETURN_MS", "SUCCESS_HOLD_MS", "FAIL_HOLD_MS", "CROSS_OUT_MS", "TIME_STAMP_DELAY_MS", "COLOR_ORANGE", "", "getCOLOR_ORANGE", "()I", "COLOR_SLOT_FOUND", "getCOLOR_SLOT_FOUND", "COLOR_ERROR_ON", "getCOLOR_ERROR_ON", "COLOR_ERROR_OFF", "getCOLOR_ERROR_OFF", "ash-inspection"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int getCOLOR_ORANGE() {
            return AshInspectionScreen.COLOR_ORANGE;
        }

        public final int getCOLOR_SLOT_FOUND() {
            return AshInspectionScreen.COLOR_SLOT_FOUND;
        }

        public final int getCOLOR_ERROR_ON() {
            return AshInspectionScreen.COLOR_ERROR_ON;
        }

        public final int getCOLOR_ERROR_OFF() {
            return AshInspectionScreen.COLOR_ERROR_OFF;
        }
    }

    @Override
    public void onBackendMessageHandled(String data, int i) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (i == 0) {
            Object obj = null;
            if (MapperKt.isJsonValid(data) && !Intrinsics.areEqual(data, AbstractJsonLexerKt.NULL) && !Intrinsics.areEqual(data, "{}") && data.length() != 0) {
                try {
                    obj = MapperKt.getGson().fromJson(data, (Class<Object>) AshInspectionStartDto.class);
                } catch (JsonParseException unused) {
                }
            }
            start((AshInspectionStartDto) obj);
        }
    }
}

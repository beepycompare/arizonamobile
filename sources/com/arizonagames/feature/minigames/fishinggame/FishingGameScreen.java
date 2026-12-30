package com.arizonagames.feature.minigames.fishinggame;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.PointF;
import android.os.SystemClock;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.arizona.launcher.UpdateServiceContract;
import com.arizonagames.feature.arizona.santachase.SantaChaseIntroScreen;
import com.arizonagames.feature.minigames.fishinggame.databinding.FishingGameScreenBinding;
import com.arizonagames.feature.minigames.fishinggame.databinding.FishingGameStatBinding;
import com.arizonagames.feature.minigames.fishinggame.model.FishingDifficulty;
import com.arizonagames.feature.minigames.fishinggame.model.FishingGame;
import com.arizonagames.feature.minigames.fishinggame.model.FishingOutcome;
import com.arizonagames.feature.minigames.fishinggame.model.FishingRarity;
import com.arizonagames.feature.minigames.fishinggame.model.FishingSound;
import com.arizonagames.feature.minigames.fishinggame.ui.FishingGaugeView;
import com.arizonagames.feature.minigames.fishinggame.ui.FishingRaysView;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.google.gson.JsonParseException;
import java.util.Arrays;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArrayDeque;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import ru.mrlargha.commonui.core.SAMPUIElement;
import ru.mrlargha.commonui.core.UIElementAbstractSpawner;
import ru.mrlargha.commonui.core.UIElementID;
import ru.mrlargha.commonui.core.cache.UIElementEvictionReason;
import ru.mrlargha.commonui.utils.MapperKt;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
@Metadata(d1 = {"\u0000Í\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001'\u0018\u0000 p2\u00020\u0001:\u0004mnopB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u001d2\u0006\u0010,\u001a\u00020\u0005H\u0016J\u0012\u0010-\u001a\u00020*2\b\u0010.\u001a\u0004\u0018\u00010/H\u0002J\u0010\u00100\u001a\u00020*2\u0006\u00101\u001a\u00020\u0016H\u0002J\u0010\u00102\u001a\u00020\u00182\u0006\u00103\u001a\u000204H\u0002J\b\u00105\u001a\u00020*H\u0002J\u0018\u00106\u001a\u00020*2\u0006\u00107\u001a\u00020\u00142\u0006\u00101\u001a\u00020\u0016H\u0002J\u0012\u00108\u001a\u00020*2\b\u0010.\u001a\u0004\u0018\u000109H\u0002J\u0018\u0010:\u001a\u00020*2\u0006\u00107\u001a\u00020\u00142\u0006\u00101\u001a\u00020\u0016H\u0002J\u0018\u0010;\u001a\u00020*2\u0006\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020\u001dH\u0002J\u0010\u0010?\u001a\u00020*2\u0006\u0010@\u001a\u00020AH\u0002J\u0018\u0010B\u001a\u00020*2\u0006\u00107\u001a\u00020\u00142\u0006\u00101\u001a\u00020\u0016H\u0002J\u0018\u0010C\u001a\u00020*2\u0006\u00107\u001a\u00020\u00142\u0006\u00101\u001a\u00020\u0016H\u0002J,\u0010D\u001a\u00020*2\u0006\u00107\u001a\u00020\u00142\b\u0010E\u001a\u0004\u0018\u00010F2\u0006\u00101\u001a\u00020\u00162\b\b\u0002\u0010G\u001a\u00020\u0018H\u0002J\u0010\u0010H\u001a\u00020*2\u0006\u0010I\u001a\u00020JH\u0002J\u0010\u0010K\u001a\u00020*2\u0006\u0010L\u001a\u00020\u0005H\u0002J\u0018\u0010M\u001a\u00020*2\u0006\u0010N\u001a\u00020O2\u0006\u0010P\u001a\u00020\u001dH\u0002J\b\u0010Q\u001a\u00020*H\u0002J\b\u0010R\u001a\u00020*H\u0002J\b\u0010S\u001a\u00020*H\u0002J\b\u0010T\u001a\u00020*H\u0002J\b\u0010U\u001a\u00020*H\u0002J\b\u0010V\u001a\u00020*H\u0002J\b\u0010W\u001a\u00020*H\u0002J\u0010\u0010X\u001a\u00020*2\u0006\u0010Y\u001a\u00020\u001dH\u0002J!\u0010Z\u001a\u00020*2\u0006\u0010[\u001a\u00020\\2\n\b\u0002\u0010]\u001a\u0004\u0018\u00010AH\u0002¢\u0006\u0002\u0010^J\u0010\u0010_\u001a\u00020*2\u0006\u0010`\u001a\u00020aH\u0002J\u001f\u0010b\u001a\u00020*2\u0006\u0010<\u001a\u00020c2\b\u0010d\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0002\u0010eJ\b\u0010f\u001a\u00020*H\u0002J\b\u0010g\u001a\u00020*H\u0002J\u0010\u0010h\u001a\u00020*2\u0006\u0010i\u001a\u00020\u0018H\u0016J\u0010\u0010j\u001a\u00020*2\u0006\u0010Y\u001a\u00020kH\u0016J\u0010\u0010l\u001a\u00020\u001d2\u0006\u0010P\u001a\u00020aH\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n \f*\u0004\u0018\u00010\u000e0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0004\n\u0002\u0010 R\u000e\u0010!\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00160%X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u00020'X\u0082\u0004¢\u0006\u0004\n\u0002\u0010(¨\u0006q"}, d2 = {"Lcom/arizonagames/feature/minigames/fishinggame/FishingGameScreen;", "Lru/mrlargha/commonui/core/SAMPUIElement;", "targetActivity", "Landroid/app/Activity;", "backendID", "", "<init>", "(Landroid/app/Activity;I)V", "binding", "Lcom/arizonagames/feature/minigames/fishinggame/databinding/FishingGameScreenBinding;", "context", "Landroid/content/Context;", "kotlin.jvm.PlatformType", "choreographer", "Landroid/view/Choreographer;", "imageScope", "Lkotlinx/coroutines/CoroutineScope;", RemoteConfigConstants.ResponseFieldKey.STATE, "Lcom/arizonagames/feature/minigames/fishinggame/FishingGameScreen$State;", "game", "Lcom/arizonagames/feature/minigames/fishinggame/model/FishingGame;", "sessionId", "", "closeSent", "", "modalAction", "Lcom/arizonagames/feature/minigames/fishinggame/FishingGameScreen$ModalAction;", "generation", "shownTension", "", "shownBite", "shownTimeLow", "Ljava/lang/Boolean;", "timeColor", "modalReadyAt", "creakLevel", "soundTimes", "Lkotlin/collections/ArrayDeque;", TypedValues.AttributesType.S_FRAME, "com/arizonagames/feature/minigames/fishinggame/FishingGameScreen$frame$1", "Lcom/arizonagames/feature/minigames/fishinggame/FishingGameScreen$frame$1;", "onBackendMessageHandled", "", "data", "subId", TtmlNode.START, "dto", "Lcom/arizonagames/feature/minigames/fishinggame/FishingInitDto;", "onFrame", "now", "onScreenTouch", "event", "Landroid/view/MotionEvent;", "hook", "onFinished", UpdateServiceContract.BundleKey.CURRENT, "onResult", "Lcom/arizonagames/feature/minigames/fishinggame/FishingResultDto;", "render", "setTextIfChanged", "view", "Landroid/widget/TextView;", "text", "placeFishMarker", "progress", "", "updateBiteTimer", "showBiteModal", "showFailModal", "outcome", "Lcom/arizonagames/feature/minigames/fishinggame/model/FishingOutcome;", "noSpace", "showCatchModal", "catch", "Lcom/arizonagames/feature/minigames/fishinggame/FishingCatchDto;", "applyAccent", SantaChaseIntroScreen.ANNOTATION_ACCENT, "bindStat", "stat", "Lcom/arizonagames/feature/minigames/fishinggame/databinding/FishingGameStatBinding;", "value", "resetModal", "showModal", "hideModal", "onModalButton", "onModalClose", "onCloseButton", "continueAfterResult", "sendClose", "reason", "sendSound", "sound", "Lcom/arizonagames/feature/minigames/fishinggame/model/FishingSound;", "volume", "(Lcom/arizonagames/feature/minigames/fishinggame/model/FishingSound;Ljava/lang/Float;)V", "updateCreak", "tension", "", "loadItemIcon", "Landroid/widget/ImageView;", "itemId", "(Landroid/widget/ImageView;Ljava/lang/Integer;)V", "startLoop", "stopLoop", "setVisibility", "visible", "onRemovedFromStore", "Lru/mrlargha/commonui/core/cache/UIElementEvictionReason;", "oneDecimal", "State", "ModalAction", "Spawner", "Companion", "fishing-game"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class FishingGameScreen extends SAMPUIElement {
    @Deprecated
    public static final int CREAK_LEVELS = 6;
    @Deprecated
    public static final float CREAK_MIN_VOLUME = 0.15f;
    @Deprecated
    public static final int CREAK_OFF = -1;
    @Deprecated
    public static final String ITEMS_ARCHIVE_FOLDER = "items";
    @Deprecated
    public static final int MAX_SOUNDS_PER_SECOND = 15;
    @Deprecated
    public static final long SOUND_WINDOW_MS = 1000;
    private final FishingGameScreenBinding binding;
    private final Choreographer choreographer;
    private boolean closeSent;
    private final Context context;
    private int creakLevel;
    private final FishingGameScreen$frame$1 frame;
    private FishingGame game;
    private int generation;
    private final CoroutineScope imageScope;
    private ModalAction modalAction;
    private long modalReadyAt;
    private long sessionId;
    private String shownBite;
    private String shownTension;
    private Boolean shownTimeLow;
    private final ArrayDeque<Long> soundTimes;
    private State state;
    private final int timeColor;
    private static final Companion Companion = new Companion(null);
    private static final int NEUTRAL_TINT = Color.rgb(29, 33, 37);

    @Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
    public static final class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;
        public static final int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[State.values().length];
            try {
                iArr[State.BITE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[State.PLAYING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ModalAction.values().length];
            try {
                iArr2[ModalAction.HOOK.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[ModalAction.CONTINUE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public FishingGameScreen(Activity targetActivity, int i) {
        super(targetActivity, i);
        Intrinsics.checkNotNullParameter(targetActivity, "targetActivity");
        FishingGameScreenBinding inflate = FishingGameScreenBinding.inflate(targetActivity.getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        Context context = inflate.getRoot().getContext();
        this.context = context;
        this.choreographer = Choreographer.getInstance();
        this.imageScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain().getImmediate()));
        this.state = State.IDLE;
        this.modalAction = ModalAction.CONTINUE;
        this.shownTension = "";
        this.shownBite = "";
        this.timeColor = inflate.fishingTime.fishingMetricValue.getCurrentTextColor();
        this.creakLevel = -1;
        this.soundTimes = new ArrayDeque<>();
        this.frame = new FishingGameScreen$frame$1(this);
        FrameLayout root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        SAMPUIElement.addViewToConstraintLayout$default(this, root, -1, -1, false, 8, null);
        FishingGaugeView fishingGaugeView = inflate.fishingGauge;
        String string = context.getString(R.string.fishing_game_gauge_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String upperCase = string.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        fishingGaugeView.setTitle(upperCase);
        inflate.fishingDistance.fishingMetricLabel.setText(R.string.fishing_game_distance);
        inflate.fishingTime.fishingMetricLabel.setText(R.string.fishing_game_time);
        inflate.fishingTension.fishingMetricLabel.setText(R.string.fishing_game_tension);
        inflate.fishingStatAccuracy.fishingStatLabel.setText(R.string.fishing_game_stat_accuracy);
        inflate.fishingStatPrecise.fishingStatLabel.setText(R.string.fishing_game_stat_precise);
        inflate.fishingStatTime.fishingStatLabel.setText(R.string.fishing_game_stat_time);
        inflate.fishingGameRoot.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return FishingGameScreen._init_$lambda$0(FishingGameScreen.this, view, motionEvent);
            }
        });
        inflate.fishingClose.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                FishingGameScreen.this.onCloseButton();
            }
        });
        inflate.fishingModalButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                FishingGameScreen.this.onModalButton();
            }
        });
        inflate.fishingModalClose.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                FishingGameScreen.this.onModalClose();
            }
        });
        final float dimension = context.getResources().getDimension(ru.mrlargha.commonui.R.dimen._4sdp);
        inflate.fishingModal.setOutlineProvider(new ViewOutlineProvider() {
            @Override
            public void getOutline(View view, Outline outline) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(outline, "outline");
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), dimension);
            }
        });
        inflate.fishingModal.setClipToOutline(true);
        CustomCardView customCardView = inflate.fishingModalGlow;
        Matrix matrix = new Matrix();
        matrix.setScale(0.5f, 0.36f);
        matrix.postTranslate(0.5f, 0.7f);
        customCardView.setRadialGradientTransform(matrix);
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/arizonagames/feature/minigames/fishinggame/FishingGameScreen$State;", "", "<init>", "(Ljava/lang/String;I)V", "IDLE", "BITE", "PLAYING", "WAIT_RESULT", "RESULT", "fishing-game"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class State {
        private static final EnumEntries $ENTRIES;
        private static final State[] $VALUES;
        public static final State IDLE = new State("IDLE", 0);
        public static final State BITE = new State("BITE", 1);
        public static final State PLAYING = new State("PLAYING", 2);
        public static final State WAIT_RESULT = new State("WAIT_RESULT", 3);
        public static final State RESULT = new State("RESULT", 4);

        private static final State[] $values() {
            return new State[]{IDLE, BITE, PLAYING, WAIT_RESULT, RESULT};
        }

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        static {
            State[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private State(String str, int i) {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/arizonagames/feature/minigames/fishinggame/FishingGameScreen$ModalAction;", "", "<init>", "(Ljava/lang/String;I)V", "HOOK", "CONTINUE", "fishing-game"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class ModalAction {
        private static final EnumEntries $ENTRIES;
        private static final ModalAction[] $VALUES;
        public static final ModalAction HOOK = new ModalAction("HOOK", 0);
        public static final ModalAction CONTINUE = new ModalAction("CONTINUE", 1);

        private static final ModalAction[] $values() {
            return new ModalAction[]{HOOK, CONTINUE};
        }

        public static EnumEntries<ModalAction> getEntries() {
            return $ENTRIES;
        }

        public static ModalAction valueOf(String str) {
            return (ModalAction) Enum.valueOf(ModalAction.class, str);
        }

        public static ModalAction[] values() {
            return (ModalAction[]) $VALUES.clone();
        }

        static {
            ModalAction[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private ModalAction(String str, int i) {
        }
    }

    static final boolean _init_$lambda$0(FishingGameScreen fishingGameScreen, View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNull(motionEvent);
        return fishingGameScreen.onScreenTouch(motionEvent);
    }

    @Override
    public void onBackendMessageHandled(String data, int i) {
        Intrinsics.checkNotNullParameter(data, "data");
        Object obj = null;
        if (i == 0) {
            if (MapperKt.isJsonValid(data) && !Intrinsics.areEqual(data, AbstractJsonLexerKt.NULL) && !Intrinsics.areEqual(data, "{}") && data.length() != 0) {
                try {
                    obj = MapperKt.getGson().fromJson(data, (Class<Object>) FishingInitDto.class);
                } catch (JsonParseException unused) {
                }
            }
            start((FishingInitDto) obj);
        } else if (i != 1) {
        } else {
            if (MapperKt.isJsonValid(data) && !Intrinsics.areEqual(data, AbstractJsonLexerKt.NULL) && !Intrinsics.areEqual(data, "{}") && data.length() != 0) {
                try {
                    obj = MapperKt.getGson().fromJson(data, (Class<Object>) FishingResultDto.class);
                } catch (JsonParseException unused2) {
                }
            }
            onResult((FishingResultDto) obj);
        }
    }

    private final void start(FishingInitDto fishingInitDto) {
        Long sessionId;
        stopLoop();
        long uptimeMillis = SystemClock.uptimeMillis();
        FishingGame fishingGame = new FishingGame(FishingDifficulty.Companion.from(fishingInitDto != null ? fishingInitDto.getDifficulty() : null), null, null, new FishingGameScreen$start$newGame$1(this), 6, null);
        fishingGame.begin(uptimeMillis);
        this.game = fishingGame;
        this.sessionId = (fishingInitDto == null || (sessionId = fishingInitDto.getSessionId()) == null) ? 0L : sessionId.longValue();
        this.closeSent = false;
        this.state = State.BITE;
        this.shownTension = "";
        this.shownBite = "";
        this.shownTimeLow = null;
        this.modalReadyAt = 0L;
        this.creakLevel = -1;
        this.soundTimes.clear();
        render(fishingGame, uptimeMillis);
        showBiteModal(fishingGame, uptimeMillis);
        startLoop();
    }

    public final void onFrame(long j) {
        FishingGame fishingGame = this.game;
        if (fishingGame == null) {
            return;
        }
        fishingGame.update(j);
        render(fishingGame, j);
        int i = WhenMappings.$EnumSwitchMapping$0[this.state.ordinal()];
        if (i == 1) {
            updateBiteTimer(fishingGame, j);
            if (fishingGame.getPhase() == FishingGame.Phase.FINISHED) {
                onFinished(fishingGame, j);
            }
        } else if (i != 2) {
        } else {
            if (fishingGame.getPhase() == FishingGame.Phase.FINISHED) {
                onFinished(fishingGame, j);
            } else {
                updateCreak(fishingGame.getTension());
            }
        }
    }

    private final boolean onScreenTouch(MotionEvent motionEvent) {
        FishingGame fishingGame;
        int actionMasked = motionEvent.getActionMasked();
        State state = this.state;
        if (actionMasked != 0) {
            return state == State.PLAYING;
        } else if (state == State.PLAYING && (fishingGame = this.game) != null) {
            long uptimeMillis = SystemClock.uptimeMillis();
            fishingGame.press(uptimeMillis);
            render(fishingGame, uptimeMillis);
            if (fishingGame.getPhase() == FishingGame.Phase.FINISHED) {
                onFinished(fishingGame, uptimeMillis);
            }
            return true;
        } else {
            return false;
        }
    }

    private final void hook() {
        FishingGame fishingGame = this.game;
        if (fishingGame == null) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        sendSound$default(this, FishingSound.CLICK, null, 2, null);
        if (!fishingGame.hook(uptimeMillis)) {
            onFinished(fishingGame, uptimeMillis);
            return;
        }
        this.state = State.PLAYING;
        hideModal();
        String json = MapperKt.getGson().toJson(new FishingSessionDto(this.sessionId));
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        notifyClick(0, 1, json);
        startLoop();
    }

    private final void onFinished(FishingGame fishingGame, long j) {
        FishingOutcome outcome;
        if ((this.state == State.BITE || this.state == State.PLAYING) && (outcome = fishingGame.getOutcome()) != null) {
            stopLoop();
            updateCreak(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
            render(fishingGame, j);
            String json = MapperKt.getGson().toJson(new FishingFinishDto(this.sessionId, outcome.getProtocolValue(), fishingGame.getElapsedMs(), fishingGame.getPresses(), fishingGame.getHits(), fishingGame.getPerfectHits()));
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            notifyClick(0, 2, json);
            if (outcome == FishingOutcome.WIN) {
                this.state = State.WAIT_RESULT;
                return;
            }
            this.state = State.RESULT;
            showFailModal$default(this, fishingGame, outcome, j, false, 8, null);
        }
    }

    private final void onResult(FishingResultDto fishingResultDto) {
        FishingGame fishingGame = this.game;
        if (fishingGame == null || this.state == State.IDLE || this.state == State.RESULT) {
            return;
        }
        stopLoop();
        updateCreak(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        this.state = State.RESULT;
        FishingCatchDto fishingCatchDto = fishingResultDto != null ? fishingResultDto.getCatch() : null;
        if ((fishingResultDto != null ? Intrinsics.areEqual((Object) fishingResultDto.getAccepted(), (Object) true) : false) && fishingCatchDto != null) {
            showCatchModal(fishingCatchDto);
        } else {
            showFailModal(fishingGame, null, SystemClock.uptimeMillis(), Intrinsics.areEqual(fishingResultDto != null ? fishingResultDto.getReason() : null, FishingGameProtocol.REJECT_INVENTORY));
        }
    }

    private final void render(FishingGame fishingGame, long j) {
        FishingGaugeView fishingGauge = this.binding.fishingGauge;
        Intrinsics.checkNotNullExpressionValue(fishingGauge, "fishingGauge");
        fishingGauge.setGame(fishingGame);
        TextView fishingMetricValue = this.binding.fishingDistance.fishingMetricValue;
        Intrinsics.checkNotNullExpressionValue(fishingMetricValue, "fishingMetricValue");
        String string = this.context.getString(R.string.fishing_game_distance_value, oneDecimal(fishingGame.getDistance()));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        setTextIfChanged(fishingMetricValue, string);
        TextView fishingMetricValue2 = this.binding.fishingTime.fishingMetricValue;
        Intrinsics.checkNotNullExpressionValue(fishingMetricValue2, "fishingMetricValue");
        String string2 = this.context.getString(R.string.fishing_game_seconds_value, oneDecimal(fishingGame.getTime()));
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        setTextIfChanged(fishingMetricValue2, string2);
        boolean z = fishingGame.getPhase() == FishingGame.Phase.PLAYING && fishingGame.getTime() < 5.0d;
        if (!Intrinsics.areEqual(Boolean.valueOf(z), this.shownTimeLow)) {
            this.shownTimeLow = Boolean.valueOf(z);
            fishingMetricValue2.setTextColor(z ? FishingGaugeView.Companion.tensionColor(100.0f) : this.timeColor);
        }
        float tension = (float) fishingGame.getTension();
        String string3 = this.context.getString(R.string.fishing_game_percent_value, Integer.valueOf(MathKt.roundToInt(fishingGame.getTension())));
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        if (!Intrinsics.areEqual(string3, this.shownTension)) {
            this.shownTension = string3;
            this.binding.fishingTension.fishingMetricValue.setText(string3);
            this.binding.fishingTension.fishingMetricValue.setTextColor(FishingGaugeView.Companion.tensionColor(tension));
        }
        placeFishMarker((float) fishingGame.getProgress());
        fishingGauge.invalidate();
    }

    private final void setTextIfChanged(TextView textView, String str) {
        CharSequence text = textView.getText();
        if (Intrinsics.areEqual(text != null ? text.toString() : null, str)) {
            return;
        }
        textView.setText(str);
    }

    private final void placeFishMarker(float f) {
        FrameLayout fishingDistanceTrack = this.binding.fishingDistanceTrack;
        Intrinsics.checkNotNullExpressionValue(fishingDistanceTrack, "fishingDistanceTrack");
        ImageView fishingFishMarker = this.binding.fishingFishMarker;
        Intrinsics.checkNotNullExpressionValue(fishingFishMarker, "fishingFishMarker");
        if (fishingDistanceTrack.getWidth() == 0) {
            return;
        }
        fishingFishMarker.setTranslationX(f * (fishingDistanceTrack.getWidth() - fishingFishMarker.getWidth()));
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        this.binding.fishingGauge.getLocationInWindow(iArr);
        fishingDistanceTrack.getLocationInWindow(iArr2);
        float translationX = ((iArr2[0] + fishingFishMarker.getTranslationX()) + (fishingFishMarker.getWidth() / 2.0f)) - iArr[0];
        float height = (iArr2[1] + (fishingDistanceTrack.getHeight() / 2.0f)) - iArr[1];
        PointF lineTarget = this.binding.fishingGauge.getLineTarget();
        if (lineTarget == null) {
            lineTarget = new PointF();
            this.binding.fishingGauge.setLineTarget(lineTarget);
        }
        lineTarget.set(translationX, height);
    }

    private final void updateBiteTimer(FishingGame fishingGame, long j) {
        String string = this.context.getString(R.string.fishing_game_bite_timer, Integer.valueOf((int) Math.ceil(fishingGame.biteLeftMs(j) / 1000.0d)));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (Intrinsics.areEqual(string, this.shownBite)) {
            return;
        }
        this.shownBite = string;
        this.binding.fishingModalTimer.setText(string);
    }

    private final void showBiteModal(FishingGame fishingGame, long j) {
        resetModal();
        this.modalAction = ModalAction.HOOK;
        this.binding.fishingModalHeader.setText(R.string.fishing_game_bite_title);
        this.binding.fishingModalText.setText(R.string.fishing_game_bite_text);
        TextView fishingModalText = this.binding.fishingModalText;
        Intrinsics.checkNotNullExpressionValue(fishingModalText, "fishingModalText");
        fishingModalText.setVisibility(0);
        TextView fishingModalTimer = this.binding.fishingModalTimer;
        Intrinsics.checkNotNullExpressionValue(fishingModalTimer, "fishingModalTimer");
        fishingModalTimer.setVisibility(0);
        updateBiteTimer(fishingGame, j);
        this.binding.fishingModalButtonLabel.setText(R.string.fishing_game_hook);
        showModal();
    }

    static void showFailModal$default(FishingGameScreen fishingGameScreen, FishingGame fishingGame, FishingOutcome fishingOutcome, long j, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        fishingGameScreen.showFailModal(fishingGame, fishingOutcome, j, z);
    }

    private final void showFailModal(FishingGame fishingGame, FishingOutcome fishingOutcome, long j, boolean z) {
        int i;
        int i2;
        resetModal();
        this.modalAction = ModalAction.CONTINUE;
        TextView textView = this.binding.fishingModalHeader;
        if (z) {
            i = R.string.fishing_game_no_space_title;
        } else {
            i = fishingOutcome == FishingOutcome.LINE ? R.string.fishing_game_line_title : R.string.fishing_game_escaped_title;
        }
        textView.setText(i);
        TextView textView2 = this.binding.fishingModalText;
        if (z) {
            i2 = R.string.fishing_game_no_space_text;
        } else if (fishingOutcome == FishingOutcome.LINE) {
            i2 = R.string.fishing_game_line_text;
        } else if (fishingOutcome == FishingOutcome.BITE) {
            i2 = R.string.fishing_game_escaped_bite;
        } else {
            i2 = fishingOutcome == FishingOutcome.ESCAPE ? R.string.fishing_game_escaped_time : R.string.fishing_game_escaped_rejected;
        }
        textView2.setText(i2);
        TextView fishingModalText = this.binding.fishingModalText;
        Intrinsics.checkNotNullExpressionValue(fishingModalText, "fishingModalText");
        fishingModalText.setVisibility(0);
        if (fishingOutcome != FishingOutcome.BITE) {
            FishingGameStatBinding fishingStatAccuracy = this.binding.fishingStatAccuracy;
            Intrinsics.checkNotNullExpressionValue(fishingStatAccuracy, "fishingStatAccuracy");
            String string = this.context.getString(R.string.fishing_game_percent_value, Integer.valueOf(fishingGame.getAccuracyPercent()));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            bindStat(fishingStatAccuracy, string);
            FishingGameStatBinding fishingStatPrecise = this.binding.fishingStatPrecise;
            Intrinsics.checkNotNullExpressionValue(fishingStatPrecise, "fishingStatPrecise");
            bindStat(fishingStatPrecise, String.valueOf(fishingGame.getPerfectHits()));
            FishingGameStatBinding fishingStatTime = this.binding.fishingStatTime;
            Intrinsics.checkNotNullExpressionValue(fishingStatTime, "fishingStatTime");
            String string2 = this.context.getString(R.string.fishing_game_seconds_value, oneDecimal(fishingGame.getElapsed()));
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            bindStat(fishingStatTime, string2);
            LinearLayout fishingModalStats = this.binding.fishingModalStats;
            Intrinsics.checkNotNullExpressionValue(fishingModalStats, "fishingModalStats");
            fishingModalStats.setVisibility(0);
        }
        this.binding.fishingModalButtonLabel.setText(R.string.fishing_game_cast_again);
        this.modalReadyAt = j + 600;
        showModal();
    }

    private final void showCatchModal(FishingCatchDto fishingCatchDto) {
        String str;
        String obj;
        resetModal();
        this.modalAction = ModalAction.CONTINUE;
        this.binding.fishingModalHeader.setText(R.string.fishing_game_catch_title);
        boolean areEqual = Intrinsics.areEqual(fishingCatchDto.getType(), FishingGameProtocol.CATCH_TYPE_ITEM);
        TextView textView = this.binding.fishingModalTitle;
        String name = fishingCatchDto.getName();
        String obj2 = name != null ? StringsKt.trim((CharSequence) name).toString() : null;
        String str2 = obj2;
        if (str2 == null || str2.length() == 0) {
            obj2 = null;
        }
        if (obj2 != null) {
            str = obj2;
        } else {
            String string = this.context.getString(R.string.fishing_game_item_fallback);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            str = string;
        }
        textView.setText(str);
        TextView fishingModalTitle = this.binding.fishingModalTitle;
        Intrinsics.checkNotNullExpressionValue(fishingModalTitle, "fishingModalTitle");
        fishingModalTitle.setVisibility(0);
        if (areEqual) {
            ImageView fishingModalItem = this.binding.fishingModalItem;
            Intrinsics.checkNotNullExpressionValue(fishingModalItem, "fishingModalItem");
            fishingModalItem.setVisibility(0);
            ImageView fishingModalItem2 = this.binding.fishingModalItem;
            Intrinsics.checkNotNullExpressionValue(fishingModalItem2, "fishingModalItem");
            loadItemIcon(fishingModalItem2, fishingCatchDto.getItemId());
        } else {
            FishingRarity from = FishingRarity.Companion.from(fishingCatchDto.getRarity(), Intrinsics.areEqual((Object) fishingCatchDto.getSpecial(), (Object) true));
            applyAccent(from.getAccent());
            CustomCardView fishingTagRarity = this.binding.fishingTagRarity;
            Intrinsics.checkNotNullExpressionValue(fishingTagRarity, "fishingTagRarity");
            CustomCardView.setBackground$default(fishingTagRarity, from.getTagStart(), from.getTagEnd(), 0, null, 8, null);
            this.binding.fishingTagRarityLabel.setText(from.getLabel());
            CustomCardView fishingTagTrophy = this.binding.fishingTagTrophy;
            Intrinsics.checkNotNullExpressionValue(fishingTagTrophy, "fishingTagTrophy");
            fishingTagTrophy.setVisibility(Intrinsics.areEqual((Object) fishingCatchDto.getTrophy(), (Object) true) ? 0 : 8);
            CustomCardView fishingTagNewSpecies = this.binding.fishingTagNewSpecies;
            Intrinsics.checkNotNullExpressionValue(fishingTagNewSpecies, "fishingTagNewSpecies");
            fishingTagNewSpecies.setVisibility(Intrinsics.areEqual((Object) fishingCatchDto.getNewSpecies(), (Object) true) ? 0 : 8);
            LinearLayout fishingModalTags = this.binding.fishingModalTags;
            Intrinsics.checkNotNullExpressionValue(fishingModalTags, "fishingModalTags");
            fishingModalTags.setVisibility(0);
            ImageView fishingModalFish = this.binding.fishingModalFish;
            Intrinsics.checkNotNullExpressionValue(fishingModalFish, "fishingModalFish");
            fishingModalFish.setVisibility(0);
            ImageView fishingModalFish2 = this.binding.fishingModalFish;
            Intrinsics.checkNotNullExpressionValue(fishingModalFish2, "fishingModalFish");
            loadItemIcon(fishingModalFish2, fishingCatchDto.getItemId());
            String description = fishingCatchDto.getDescription();
            if (description != null && (obj = StringsKt.trim((CharSequence) description).toString()) != null) {
                String str3 = obj.length() > 0 ? obj : null;
                if (str3 != null) {
                    this.binding.fishingModalText.setText(str3);
                    this.binding.fishingModalText.setTextAlignment(4);
                    TextView fishingModalText = this.binding.fishingModalText;
                    Intrinsics.checkNotNullExpressionValue(fishingModalText, "fishingModalText");
                    fishingModalText.setVisibility(0);
                }
            }
        }
        this.binding.fishingModalButtonLabel.setText(R.string.fishing_game_continue);
        this.modalReadyAt = SystemClock.uptimeMillis() + 400;
        showModal();
    }

    private final void applyAccent(int i) {
        CustomCardView fishingModalTint = this.binding.fishingModalTint;
        Intrinsics.checkNotNullExpressionValue(fishingModalTint, "fishingModalTint");
        CustomCardView.setBackground$default(fishingModalTint, i, Color.argb(0, Color.red(i), Color.green(i), Color.blue(i)), 90, null, 8, null);
        CustomCardView fishingModalGlow = this.binding.fishingModalGlow;
        Intrinsics.checkNotNullExpressionValue(fishingModalGlow, "fishingModalGlow");
        CustomCardView.setBackground$default(fishingModalGlow, Color.argb(128, Color.red(i), Color.green(i), Color.blue(i)), Color.argb(0, Color.red(i), Color.green(i), Color.blue(i)), null, null, 12, null);
        CustomCardView fishingModalGlow2 = this.binding.fishingModalGlow;
        Intrinsics.checkNotNullExpressionValue(fishingModalGlow2, "fishingModalGlow");
        fishingModalGlow2.setVisibility(0);
        FishingRaysView fishingModalRays = this.binding.fishingModalRays;
        Intrinsics.checkNotNullExpressionValue(fishingModalRays, "fishingModalRays");
        fishingModalRays.setVisibility(0);
    }

    private final void bindStat(FishingGameStatBinding fishingGameStatBinding, String str) {
        fishingGameStatBinding.fishingStatValue.setText(str);
    }

    private final void resetModal() {
        CustomCardView fishingModalTint = this.binding.fishingModalTint;
        Intrinsics.checkNotNullExpressionValue(fishingModalTint, "fishingModalTint");
        CustomCardView.setBackground$default(fishingModalTint, NEUTRAL_TINT, Color.argb(0, 29, 33, 37), 90, null, 8, null);
        CustomCardView fishingModalGlow = this.binding.fishingModalGlow;
        Intrinsics.checkNotNullExpressionValue(fishingModalGlow, "fishingModalGlow");
        fishingModalGlow.setVisibility(8);
        FishingRaysView fishingModalRays = this.binding.fishingModalRays;
        Intrinsics.checkNotNullExpressionValue(fishingModalRays, "fishingModalRays");
        fishingModalRays.setVisibility(8);
        TextView fishingModalTitle = this.binding.fishingModalTitle;
        Intrinsics.checkNotNullExpressionValue(fishingModalTitle, "fishingModalTitle");
        fishingModalTitle.setVisibility(8);
        LinearLayout fishingModalTags = this.binding.fishingModalTags;
        Intrinsics.checkNotNullExpressionValue(fishingModalTags, "fishingModalTags");
        fishingModalTags.setVisibility(8);
        ImageView fishingModalFish = this.binding.fishingModalFish;
        Intrinsics.checkNotNullExpressionValue(fishingModalFish, "fishingModalFish");
        fishingModalFish.setVisibility(8);
        this.binding.fishingModalFish.setImageDrawable(null);
        ImageView fishingModalItem = this.binding.fishingModalItem;
        Intrinsics.checkNotNullExpressionValue(fishingModalItem, "fishingModalItem");
        fishingModalItem.setVisibility(8);
        this.binding.fishingModalItem.setImageDrawable(null);
        TextView fishingModalText = this.binding.fishingModalText;
        Intrinsics.checkNotNullExpressionValue(fishingModalText, "fishingModalText");
        fishingModalText.setVisibility(8);
        this.binding.fishingModalText.setTextAlignment(5);
        TextView fishingModalTimer = this.binding.fishingModalTimer;
        Intrinsics.checkNotNullExpressionValue(fishingModalTimer, "fishingModalTimer");
        fishingModalTimer.setVisibility(8);
        LinearLayout fishingModalStats = this.binding.fishingModalStats;
        Intrinsics.checkNotNullExpressionValue(fishingModalStats, "fishingModalStats");
        fishingModalStats.setVisibility(8);
        this.binding.fishingModalButton.setEnabled(true);
        this.binding.fishingModalButton.setAlpha(1.0f);
    }

    private final void showModal() {
        FrameLayout fishingModalLayer = this.binding.fishingModalLayer;
        Intrinsics.checkNotNullExpressionValue(fishingModalLayer, "fishingModalLayer");
        fishingModalLayer.setVisibility(0);
    }

    private final void hideModal() {
        FrameLayout fishingModalLayer = this.binding.fishingModalLayer;
        Intrinsics.checkNotNullExpressionValue(fishingModalLayer, "fishingModalLayer");
        fishingModalLayer.setVisibility(8);
    }

    public final void onModalButton() {
        int i = WhenMappings.$EnumSwitchMapping$1[this.modalAction.ordinal()];
        if (i != 1) {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            continueAfterResult();
        } else if (this.state == State.BITE) {
            hook();
        }
    }

    public final void onModalClose() {
        int i = WhenMappings.$EnumSwitchMapping$1[this.modalAction.ordinal()];
        if (i == 1) {
            sendClose("cancelled");
        } else if (i != 2) {
            throw new NoWhenBranchMatchedException();
        } else {
            continueAfterResult();
        }
    }

    public final void onCloseButton() {
        if (this.state == State.RESULT) {
            continueAfterResult();
        } else {
            sendClose("cancelled");
        }
    }

    private final void continueAfterResult() {
        if (SystemClock.uptimeMillis() < this.modalReadyAt) {
            return;
        }
        sendClose("continue");
    }

    private final void sendClose(String str) {
        if (this.state == State.IDLE || this.closeSent) {
            return;
        }
        sendSound$default(this, FishingSound.CLICK, null, 2, null);
        this.closeSent = true;
        stopLoop();
        this.binding.fishingModalButton.setEnabled(false);
        this.binding.fishingModalButton.setAlpha(0.6f);
        String json = MapperKt.getGson().toJson(new FishingCloseDto(this.sessionId, str));
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        notifyClick(0, 3, json);
    }

    static void sendSound$default(FishingGameScreen fishingGameScreen, FishingSound fishingSound, Float f, int i, Object obj) {
        if ((i & 2) != 0) {
            f = null;
        }
        fishingGameScreen.sendSound(fishingSound, f);
    }

    private final void sendSound(FishingSound fishingSound, Float f) {
        if (this.state == State.IDLE || this.closeSent) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        if (f == null || f.floatValue() > 0.0f) {
            while (!this.soundTimes.isEmpty() && uptimeMillis - this.soundTimes.first().longValue() >= 1000) {
                this.soundTimes.removeFirst();
            }
            if (this.soundTimes.size() >= 15) {
                return;
            }
            this.soundTimes.addLast(Long.valueOf(uptimeMillis));
        }
        String json = MapperKt.getGson().toJson(new FishingSoundDto(this.sessionId, fishingSound.getKey(), f));
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        notifyClick(0, 4, json);
    }

    private final void updateCreak(double d) {
        int coerceIn = d <= 70.0d ? -1 : RangesKt.coerceIn((int) (((d - 70.0d) / 30.0d) * 6.0d), 0, 5);
        if (coerceIn == this.creakLevel) {
            return;
        }
        this.creakLevel = coerceIn;
        sendSound(FishingSound.TENSION, Float.valueOf(MathKt.roundToInt((coerceIn == -1 ? 0.0f : ((coerceIn * 0.85f) / 5.0f) + 0.15f) * 100.0f) / 100.0f));
    }

    private final void loadItemIcon(ImageView imageView, Integer num) {
        imageView.setTag(num);
        imageView.setImageDrawable(null);
        if (num != null) {
            BuildersKt__Builders_commonKt.launch$default(this.imageScope, null, null, new FishingGameScreen$loadItemIcon$1(imageView, num, null), 3, null);
        } else {
            imageView.setVisibility(8);
        }
    }

    private final void startLoop() {
        int i = this.generation + 1;
        this.generation = i;
        this.frame.setGen(i);
        this.choreographer.postFrameCallback(this.frame);
    }

    private final void stopLoop() {
        this.generation++;
        this.choreographer.removeFrameCallback(this.frame);
    }

    @Override
    public void setVisibility(boolean z) {
        super.setVisibility(z);
        if (z) {
            return;
        }
        stopLoop();
        hideModal();
        this.state = State.IDLE;
        this.game = null;
        this.binding.fishingGauge.setGame(null);
        this.creakLevel = -1;
    }

    @Override
    public void onRemovedFromStore(UIElementEvictionReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        stopLoop();
        JobKt__JobKt.cancelChildren$default(this.imageScope.getCoroutineContext(), (CancellationException) null, 1, (Object) null);
        super.onRemovedFromStore(reason);
    }

    private final String oneDecimal(double d) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format(Locale.getDefault(), "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/arizonagames/feature/minigames/fishinggame/FishingGameScreen$Spawner;", "Lru/mrlargha/commonui/core/UIElementAbstractSpawner;", "<init>", "()V", "create", "Lru/mrlargha/commonui/core/SAMPUIElement;", "targetActivity", "Landroid/app/Activity;", "backendID", "", "correctIds", "", "Lru/mrlargha/commonui/core/UIElementID;", "getCorrectIds", "()Ljava/util/Set;", "fishing-game"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Spawner extends UIElementAbstractSpawner {
        private final Set<UIElementID> correctIds = SetsKt.setOf(UIElementID.ARIZONA_FISHING_GAME);

        @Override
        public SAMPUIElement create(Activity targetActivity, int i) {
            Intrinsics.checkNotNullParameter(targetActivity, "targetActivity");
            return new FishingGameScreen(targetActivity, i);
        }

        @Override
        public Set<UIElementID> getCorrectIds() {
            return this.correctIds;
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u000e\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/arizonagames/feature/minigames/fishinggame/FishingGameScreen$Companion;", "", "<init>", "()V", "ITEMS_ARCHIVE_FOLDER", "", "CREAK_OFF", "", "CREAK_LEVELS", "CREAK_MIN_VOLUME", "", "MAX_SOUNDS_PER_SECOND", "SOUND_WINDOW_MS", "", "NEUTRAL_TINT", "getNEUTRAL_TINT", "()I", "fishing-game"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int getNEUTRAL_TINT() {
            return FishingGameScreen.NEUTRAL_TINT;
        }
    }
}

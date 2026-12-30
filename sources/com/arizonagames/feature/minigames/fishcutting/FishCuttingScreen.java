package com.arizonagames.feature.minigames.fishcutting;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.Choreographer;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.runtime.GapComposerKt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.arizona.launcher.UpdateServiceContract;
import com.arizonagames.feature.arizona.santachase.SantaChaseIntroScreen;
import com.arizonagames.feature.minigames.fishcutting.databinding.FishCuttingScreenBinding;
import com.arizonagames.feature.minigames.fishcutting.databinding.FishCuttingStatCellBinding;
import com.arizonagames.feature.minigames.fishcutting.model.BoardPoint;
import com.arizonagames.feature.minigames.fishcutting.model.CutEvent;
import com.arizonagames.feature.minigames.fishcutting.model.CutEventType;
import com.arizonagames.feature.minigames.fishcutting.model.CuttingEffect;
import com.arizonagames.feature.minigames.fishcutting.model.Difficulty;
import com.arizonagames.feature.minigames.fishcutting.model.DifficultySettings;
import com.arizonagames.feature.minigames.fishcutting.model.FailureReason;
import com.arizonagames.feature.minigames.fishcutting.model.FishCuttingRules;
import com.arizonagames.feature.minigames.fishcutting.model.FishCuttingSession;
import com.arizonagames.feature.minigames.fishcutting.model.FishKeys;
import com.arizonagames.feature.minigames.fishcutting.model.FishMeta;
import com.arizonagames.feature.minigames.fishcutting.model.FishMetaCatalog;
import com.arizonagames.feature.minigames.fishcutting.model.FishRoe;
import com.arizonagames.feature.minigames.fishcutting.model.FishStage;
import com.arizonagames.feature.minigames.fishcutting.model.GamePhase;
import com.arizonagames.feature.minigames.fishcutting.model.HeadStage;
import com.arizonagames.feature.minigames.fishcutting.model.ObstacleType;
import com.arizonagames.feature.minigames.fishcutting.model.PenaltyType;
import com.arizonagames.feature.minigames.fishcutting.model.RoeSac;
import com.arizonagames.feature.minigames.fishcutting.model.RoeStage;
import com.arizonagames.feature.minigames.fishcutting.model.TossedFish;
import com.arizonagames.feature.minigames.fishcutting.ui.CuttingRaysView;
import com.arizonagames.feature.minigames.fishcutting.ui.FishBoardView;
import com.google.firebase.messaging.Constants;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.gson.JsonParseException;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.math.MathKt;
import kotlin.random.Random;
import kotlin.random.RandomKt;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import ru.mrlargha.commonui.core.SAMPUIElement;
import ru.mrlargha.commonui.core.UIElementAbstractSpawner;
import ru.mrlargha.commonui.core.UIElementID;
import ru.mrlargha.commonui.core.cache.UIElementEvictionReason;
import ru.mrlargha.commonui.elements.donate.presentation.adapters.DonateAuctionLotsAdapter;
import ru.mrlargha.commonui.elements.hud.presentation.view.RodinaTrainSpeedGaugeView;
import ru.mrlargha.commonui.utils.MapperKt;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
@Metadata(d1 = {"\u0000Ý\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001:\u0018\u0000 ~2\u00020\u0001:\u0002}~B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020\u00162\u0006\u0010?\u001a\u00020\u0005H\u0016J\u0012\u0010@\u001a\u00020=2\b\u0010A\u001a\u0004\u0018\u00010BH\u0002J\b\u0010C\u001a\u00020=H\u0002J\u0010\u0010D\u001a\u00020=2\u0006\u0010E\u001a\u00020\u0012H\u0002J\u0010\u0010F\u001a\u00020=2\u0006\u0010G\u001a\u00020HH\u0002J \u0010I\u001a\u00020=2\u0006\u0010J\u001a\u00020H2\u0006\u0010K\u001a\u00020H2\u0006\u0010L\u001a\u00020MH\u0002J\b\u0010N\u001a\u00020=H\u0002J\"\u0010O\u001a\u00020=2\u0006\u0010E\u001a\u00020\u00122\u0006\u0010P\u001a\u00020\u00162\b\b\u0002\u0010Q\u001a\u00020\u0016H\u0002J\u0010\u0010R\u001a\u00020=2\u0006\u0010A\u001a\u00020SH\u0002J\u0012\u0010T\u001a\u00020=2\b\u0010A\u001a\u0004\u0018\u00010\u001bH\u0002J\b\u0010U\u001a\u00020=H\u0002J\n\u0010V\u001a\u0004\u0018\u00010\u0012H\u0002J\f\u0010W\u001a\u00020\u001d*\u00020\u0012H\u0002J\u0010\u0010X\u001a\u00020=2\u0006\u0010Y\u001a\u00020\u0016H\u0002J\u0012\u0010Z\u001a\u0004\u0018\u00010\u00162\u0006\u0010[\u001a\u00020$H\u0002J\u0010\u0010\\\u001a\u00020=2\u0006\u0010E\u001a\u00020\u0012H\u0002J\u0012\u0010]\u001a\u00020\u001d2\b\u0010A\u001a\u0004\u0018\u00010\u001bH\u0002J\u0010\u0010^\u001a\u00020=2\u0006\u0010_\u001a\u00020\u0018H\u0002J \u0010`\u001a\u00020=2\u0006\u0010a\u001a\u00020b2\u0006\u0010c\u001a\u00020\u00052\u0006\u0010d\u001a\u00020\u0016H\u0002J\u0017\u0010e\u001a\u00020=2\b\u0010f\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0002\u0010gJ*\u0010h\u001a\u00020=2\b\u0010A\u001a\u0004\u0018\u00010\u001b2\u0006\u0010i\u001a\u00020\u00052\u0006\u0010_\u001a\u00020\u00182\u0006\u0010j\u001a\u00020\u0005H\u0002J\u0010\u0010k\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0010\u0010l\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0018\u0010m\u001a\u00020=2\u0006\u0010n\u001a\u00020o2\u0006\u0010p\u001a\u00020\u0016H\u0002J\u0010\u0010q\u001a\u00020=2\u0006\u0010Q\u001a\u00020\u0016H\u0002J\b\u0010r\u001a\u00020=H\u0002J\b\u0010s\u001a\u00020=H\u0002J\b\u0010t\u001a\u00020=H\u0002J\u0010\u0010u\u001a\u00020=2\u0006\u0010v\u001a\u00020\u001dH\u0016J\u0010\u0010w\u001a\u00020=2\u0006\u0010Q\u001a\u00020xH\u0016J\u0014\u0010y\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020{0zH\u0002J\b\u0010|\u001a\u00020\u0014H\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n \f*\u0004\u0018\u00010\u00100\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000R&\u00101\u001a\r\u0012\t\u0012\u000703¢\u0006\u0002\b4028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b5\u00106R\u0010\u00109\u001a\u00020:X\u0082\u0004¢\u0006\u0004\n\u0002\u0010;¨\u0006\u007f"}, d2 = {"Lcom/arizonagames/feature/minigames/fishcutting/FishCuttingScreen;", "Lru/mrlargha/commonui/core/SAMPUIElement;", "targetActivity", "Landroid/app/Activity;", "backendID", "", "<init>", "(Landroid/app/Activity;I)V", "binding", "Lcom/arizonagames/feature/minigames/fishcutting/databinding/FishCuttingScreenBinding;", "context", "Landroid/content/Context;", "kotlin.jvm.PlatformType", "handler", "Landroid/os/Handler;", "choreographer", "Landroid/view/Choreographer;", "session", "Lcom/arizonagames/feature/minigames/fishcutting/model/FishCuttingSession;", "sessionId", "", "fishName", "", "roe", "Lcom/arizonagames/feature/minigames/fishcutting/model/FishRoe;", "openedAt", "result", "Lcom/arizonagames/feature/minigames/fishcutting/FishCuttingResultDto;", "reported", "", "closeSent", "readyAt", "generation", "lastPhase", "Lcom/arizonagames/feature/minigames/fishcutting/model/GamePhase;", "lastEffect", "Lcom/arizonagames/feature/minigames/fishcutting/model/CuttingEffect;", "lastFish", "Lcom/arizonagames/feature/minigames/fishcutting/model/TossedFish;", "lastSlash", "lastBellySound", "lastSpill", "lidPlayed", "soundLimiter", "Lcom/arizonagames/feature/minigames/fishcutting/FishCuttingSoundLimiter;", "lastFrame", "looping", TypedValues.AttributesType.S_FRAME, "Landroid/view/Choreographer$FrameCallback;", "steps", "", "Landroid/view/View;", "Lkotlin/jvm/internal/EnhancedNullability;", "getSteps", "()Ljava/util/List;", "steps$delegate", "Lkotlin/Lazy;", "boardListener", "com/arizonagames/feature/minigames/fishcutting/FishCuttingScreen$boardListener$1", "Lcom/arizonagames/feature/minigames/fishcutting/FishCuttingScreen$boardListener$1;", "onBackendMessageHandled", "", "data", "subId", "initialize", "dto", "Lcom/arizonagames/feature/minigames/fishcutting/FishCuttingInitDto;", DonateAuctionLotsAdapter.PAYLOAD_TICK, "sync", UpdateServiceContract.BundleKey.CURRENT, "pointerDown", "point", "Lcom/arizonagames/feature/minigames/fishcutting/model/BoardPoint;", "pointerMove", "from", TypedValues.TransitionType.S_TO, "seconds", "", "pointerUp", "report", "outcome", "reason", "sendFinish", "Lcom/arizonagames/feature/minigames/fishcutting/FishCuttingFinishDto;", "onResult", "dismiss", "activeSession", "isOver", "playSound", "sound", "effectSound", "effect", "renderStatus", "showResult", "showFailure", "resultRoe", "bindStat", "cell", "Lcom/arizonagames/feature/minigames/fishcutting/databinding/FishCuttingStatCellBinding;", Constants.ScionAnalytics.PARAM_LABEL, "value", "setResultAccent", SantaChaseIntroScreen.ANNOTATION_ACCENT, "(Ljava/lang/Integer;)V", "showSuccess", "jars", "quality", "jarTitle", "jarDrawable", "setTextIfChanged", "view", "Landroid/widget/TextView;", "text", "sendClose", "scheduleFrame", "stopLoop", "stopAll", "setVisibility", "visible", "onRemovedFromStore", "Lru/mrlargha/commonui/core/cache/UIElementEvictionReason;", "metaCatalog", "", "Lcom/arizonagames/feature/minigames/fishcutting/model/FishMeta;", "now", "Spawner", "Companion", "fish-cutting"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class FishCuttingScreen extends SAMPUIElement {
    @Deprecated
    public static final double FRESHNESS_DANGER_SECONDS = 5.0d;
    @Deprecated
    public static final double LID_AT_SECONDS = 0.65d;
    @Deprecated
    public static final long MIN_SUCCESS_NO_ROE_MS = 5000;
    @Deprecated
    public static final long MIN_SUCCESS_ROE_MS = 7500;
    @Deprecated
    public static final long SEND_SLACK_MS = 150;
    @Deprecated
    public static final long SLASH_THROTTLE_MS = 220;
    @Deprecated
    public static final long SPILL_THROTTLE_MS = 600;
    private static Map<String, FishMeta> metaCache;
    private final FishCuttingScreenBinding binding;
    private final FishCuttingScreen$boardListener$1 boardListener;
    private final Choreographer choreographer;
    private boolean closeSent;
    private final Context context;
    private String fishName;
    private final Choreographer.FrameCallback frame;
    private int generation;
    private final Handler handler;
    private long lastBellySound;
    private CuttingEffect lastEffect;
    private TossedFish lastFish;
    private long lastFrame;
    private GamePhase lastPhase;
    private long lastSlash;
    private long lastSpill;
    private boolean lidPlayed;
    private boolean looping;
    private long openedAt;
    private long readyAt;
    private boolean reported;
    private FishCuttingResultDto result;
    private FishRoe roe;
    private FishCuttingSession session;
    private long sessionId;
    private final FishCuttingSoundLimiter soundLimiter;
    private final Lazy steps$delegate;
    private static final Companion Companion = new Companion(null);
    private static final int JARS_TAG = Color.rgb(255, 208, 47);
    private static final int JARS_TAG_TEXT = Color.rgb(8, 10, 11);
    private static final int LOSE = Color.rgb(255, 67, 61);
    private static final int QUALITY_GOOD = Color.rgb(132, 255, 58);
    private static final int QUALITY_WARNING = Color.rgb(255, 208, 47);
    private static final int ACCENT_GOLD = Color.rgb(219, 161, 17);
    private static final int ACCENT_GREEN = Color.rgb((int) RodinaTrainSpeedGaugeView.MAX_SPEED_KMH, 255, 86);
    private static final int ACCENT_BLUE = Color.rgb(84, (int) GapComposerKt.nodeKey, 227);

    @Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
    public static final class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;
        public static final int[] $EnumSwitchMapping$1;
        public static final int[] $EnumSwitchMapping$2;
        public static final int[] $EnumSwitchMapping$3;

        static {
            int[] iArr = new int[CutEventType.values().length];
            try {
                iArr[CutEventType.PERFECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CutEventType.CUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CutEventType.FILM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[PenaltyType.values().length];
            try {
                iArr2[PenaltyType.OBSTACLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[PenaltyType.DROPPED_FISH.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[PenaltyType.MISSED_SLASH.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[PenaltyType.SLIPPED_KNIFE.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[PenaltyType.BILE.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[PenaltyType.CUT_SAC.ordinal()] = 6;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[PenaltyType.TORN_SAC.ordinal()] = 7;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[PenaltyType.CROOKED_CUT.ordinal()] = 8;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[PenaltyType.CROOKED_BELLY.ordinal()] = 9;
            } catch (NoSuchFieldError unused12) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[FishStage.values().length];
            try {
                iArr3[FishStage.HEAD.ordinal()] = 1;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[FishStage.BELLY.ordinal()] = 2;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr3[FishStage.ROE.ordinal()] = 3;
            } catch (NoSuchFieldError unused15) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[FishRoe.values().length];
            try {
                iArr4[FishRoe.RED.ordinal()] = 1;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr4[FishRoe.BLACK.ordinal()] = 2;
            } catch (NoSuchFieldError unused17) {
            }
            $EnumSwitchMapping$3 = iArr4;
        }
    }

    public FishCuttingScreen(Activity targetActivity, int i) {
        super(targetActivity, i);
        Intrinsics.checkNotNullParameter(targetActivity, "targetActivity");
        FishCuttingScreenBinding inflate = FishCuttingScreenBinding.inflate(targetActivity.getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        this.context = inflate.getRoot().getContext();
        this.handler = new Handler(Looper.getMainLooper());
        this.choreographer = Choreographer.getInstance();
        this.fishName = "";
        this.roe = FishRoe.NONE;
        this.lastPhase = GamePhase.START;
        this.soundLimiter = new FishCuttingSoundLimiter(0, 1, null);
        this.frame = new Choreographer.FrameCallback() {
            @Override
            public final void doFrame(long j) {
                FishCuttingScreen.frame$lambda$0(FishCuttingScreen.this, j);
            }
        };
        this.steps$delegate = LazyKt.lazy(new Function0() {
            @Override
            public final Object invoke() {
                List listOf;
                listOf = CollectionsKt.listOf((Object[]) new View[]{r0.binding.fishCuttingStep1, r0.binding.fishCuttingStep2, FishCuttingScreen.this.binding.fishCuttingStep3});
                return listOf;
            }
        });
        ?? r12 = new FishBoardView.Listener() {
            @Override
            public void onPointerDown(BoardPoint point) {
                Intrinsics.checkNotNullParameter(point, "point");
                FishCuttingScreen.this.pointerDown(point);
            }

            @Override
            public void onPointerMove(BoardPoint from, BoardPoint to, double d) {
                Intrinsics.checkNotNullParameter(from, "from");
                Intrinsics.checkNotNullParameter(to, "to");
                FishCuttingScreen.this.pointerMove(from, to, d);
            }

            @Override
            public void onPointerUp() {
                FishCuttingScreen.this.pointerUp();
            }
        };
        this.boardListener = r12;
        FrameLayout root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        SAMPUIElement.addViewToConstraintLayout$default(this, root, -1, -1, false, 8, null);
        inflate.fishCuttingBoard.setListener((FishBoardView.Listener) r12);
        inflate.fishCuttingClose.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                FishCuttingScreen.this.dismiss();
            }
        });
        inflate.fishCuttingModalButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                FishCuttingScreen.this.dismiss();
            }
        });
        inflate.fishCuttingModalClose.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                FishCuttingScreen.this.dismiss();
            }
        });
        for (View view : getSteps()) {
            view.setPivotX(0.0f);
        }
        this.binding.fishCuttingQualityLevel.setPivotX(0.0f);
        final float dimension = this.context.getResources().getDimension(ru.mrlargha.commonui.R.dimen._4sdp);
        this.binding.fishCuttingModal.setOutlineProvider(new ViewOutlineProvider() {
            @Override
            public void getOutline(View view2, Outline outline) {
                Intrinsics.checkNotNullParameter(view2, "view");
                Intrinsics.checkNotNullParameter(outline, "outline");
                outline.setRoundRect(0, 0, view2.getWidth(), view2.getHeight(), dimension);
            }
        });
        this.binding.fishCuttingModal.setClipToOutline(true);
        CustomCardView customCardView = this.binding.fishCuttingModalGlow;
        Matrix matrix = new Matrix();
        matrix.setScale(0.5f, 0.36f);
        matrix.postTranslate(0.5f, 0.7f);
        customCardView.setRadialGradientTransform(matrix);
    }

    static final void frame$lambda$0(FishCuttingScreen fishCuttingScreen, long j) {
        fishCuttingScreen.looping = false;
        fishCuttingScreen.tick();
    }

    private final List<View> getSteps() {
        return (List) this.steps$delegate.getValue();
    }

    @Override
    public void onBackendMessageHandled(String data, int i) {
        Intrinsics.checkNotNullParameter(data, "data");
        Object obj = null;
        if (i == 0) {
            if (MapperKt.isJsonValid(data) && !Intrinsics.areEqual(data, AbstractJsonLexerKt.NULL) && !Intrinsics.areEqual(data, "{}") && data.length() != 0) {
                try {
                    obj = MapperKt.getGson().fromJson(data, (Class<Object>) FishCuttingInitDto.class);
                } catch (JsonParseException unused) {
                }
            }
            initialize((FishCuttingInitDto) obj);
        } else if (i != 1) {
        } else {
            if (MapperKt.isJsonValid(data) && !Intrinsics.areEqual(data, AbstractJsonLexerKt.NULL) && !Intrinsics.areEqual(data, "{}") && data.length() != 0) {
                try {
                    obj = MapperKt.getGson().fromJson(data, (Class<Object>) FishCuttingResultDto.class);
                } catch (JsonParseException unused2) {
                }
            }
            onResult((FishCuttingResultDto) obj);
        }
    }

    private final void initialize(FishCuttingInitDto fishCuttingInitDto) {
        String name;
        Long sessionId;
        stopAll();
        long now = now();
        FishCuttingFishDto fish = fishCuttingInitDto != null ? fishCuttingInitDto.getFish() : null;
        String normalize = FishKeys.INSTANCE.normalize(fish != null ? fish.getKey() : null);
        FishMeta resolve = FishMetaCatalog.INSTANCE.resolve(metaCatalog(), normalize);
        if (resolve == null) {
            this.session = null;
            this.binding.fishCuttingBoard.clear();
            return;
        }
        this.roe = FishRoe.Companion.from(fish != null ? fish.getRoe() : null);
        this.sessionId = (fishCuttingInitDto == null || (sessionId = fishCuttingInitDto.getSessionId()) == null) ? 0L : sessionId.longValue();
        Difficulty from = Difficulty.Companion.from(fishCuttingInitDto != null ? fishCuttingInitDto.getDifficulty() : null);
        if (from == null) {
            from = Difficulty.EASY;
        }
        FishCuttingSession fishCuttingSession = new FishCuttingSession(normalize, this.roe, resolve, DifficultySettings.Companion.of(from), RandomKt.Random(this.sessionId ^ now));
        this.session = fishCuttingSession;
        String obj = (fish == null || (name = fish.getName()) == null) ? null : StringsKt.trim((CharSequence) name).toString();
        if (obj == null) {
            obj = "";
        }
        this.fishName = obj;
        this.openedAt = now;
        this.result = null;
        this.reported = false;
        this.closeSent = false;
        this.readyAt = 0L;
        this.lastPhase = GamePhase.START;
        this.lastEffect = null;
        this.lastFish = null;
        this.lastSlash = 0L;
        this.lastBellySound = 0L;
        this.lastSpill = 0L;
        this.lidPlayed = false;
        this.soundLimiter.reset();
        FrameLayout fishCuttingModalLayer = this.binding.fishCuttingModalLayer;
        Intrinsics.checkNotNullExpressionValue(fishCuttingModalLayer, "fishCuttingModalLayer");
        fishCuttingModalLayer.setVisibility(8);
        this.binding.fishCuttingModalButton.setEnabled(true);
        this.binding.fishCuttingModalButton.setAlpha(1.0f);
        this.binding.fishCuttingFishName.setText(this.fishName);
        this.binding.fishCuttingBoard.bind(fishCuttingSession);
        fishCuttingSession.start();
        sync(fishCuttingSession);
        renderStatus(fishCuttingSession);
        this.lastFrame = now;
        scheduleFrame();
    }

    private final void tick() {
        FishCuttingSession activeSession = activeSession();
        if (activeSession == null) {
            return;
        }
        long now = now();
        double max = Math.max((double) FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, (now - this.lastFrame) / 1000.0d);
        while (max > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && !isOver(activeSession)) {
            double min = Math.min(max, 0.05d);
            activeSession.advance(min);
            max -= min;
        }
        this.lastFrame = now;
        HeadStage head = activeSession.getHead();
        TossedFish fish = head != null ? head.getFish() : null;
        if (activeSession.getStage() == FishStage.HEAD && fish != null && fish != this.lastFish) {
            this.lastFish = fish;
            playSound(FishCuttingSound.TOSS);
        }
        RoeStage roeStage = activeSession.getRoeStage();
        if (activeSession.getStage() == FishStage.ROE && activeSession.getPhase() == GamePhase.PLAYING && roeStage != null && !roeStage.getEggs().isEmpty() && now - this.lastSpill > 600) {
            playSound(FishCuttingSound.SPILL);
            this.lastSpill = now;
        }
        if (activeSession.getPhase() == GamePhase.POURING && activeSession.getPhaseTime() <= 0.65d && !this.lidPlayed) {
            playSound(FishCuttingSound.LID);
            this.lidPlayed = true;
        }
        CuttingEffect effect = activeSession.getEffect();
        if (effect != null && effect != this.lastEffect) {
            this.lastEffect = effect;
            String effectSound = effectSound(effect);
            if (effectSound != null) {
                playSound(effectSound);
            }
        }
        sync(activeSession);
        renderStatus(activeSession);
        if (isOver(activeSession)) {
            return;
        }
        scheduleFrame();
    }

    private final void sync(FishCuttingSession fishCuttingSession) {
        FishCuttingScreen fishCuttingScreen;
        FishCuttingSession fishCuttingSession2;
        if (fishCuttingSession.getPhase() != this.lastPhase) {
            if (fishCuttingSession.getPhase() == GamePhase.FAILURE) {
                this.readyAt = now() + 600;
                fishCuttingScreen = this;
                fishCuttingSession2 = fishCuttingSession;
                report$default(fishCuttingScreen, fishCuttingSession2, FishCuttingProtocol.RESULT_FAILURE, null, 4, null);
                fishCuttingScreen.binding.fishCuttingBoard.setInputEnabled(false);
                fishCuttingScreen.showResult(new FishCuttingResultDto(false, 0, fishCuttingScreen.roe.getKey(), Integer.valueOf(MathKt.roundToInt(fishCuttingSession2.getQuality())), null, 16, null));
            } else {
                fishCuttingScreen = this;
                fishCuttingSession2 = fishCuttingSession;
                if (fishCuttingSession2.getPhase() == GamePhase.SUCCESS) {
                    report$default(fishCuttingScreen, fishCuttingSession2, "success", null, 4, null);
                } else if (fishCuttingSession2.getPhase() == GamePhase.BANNER && fishCuttingSession2.getStage() != FishStage.HEAD) {
                    fishCuttingScreen.playSound(FishCuttingSound.STAGE);
                } else if (fishCuttingSession2.getPhase() == GamePhase.POURING) {
                    fishCuttingScreen.playSound(FishCuttingSound.SPILL);
                }
            }
            fishCuttingScreen.lastPhase = fishCuttingSession2.getPhase();
        } else {
            fishCuttingScreen = this;
        }
        fishCuttingScreen.binding.fishCuttingBoard.invalidate();
    }

    public final void pointerDown(BoardPoint boardPoint) {
        RoeStage roeStage;
        RoeSac sac;
        FishCuttingSession activeSession = activeSession();
        if (activeSession == null) {
            return;
        }
        activeSession.pointerDown(boardPoint);
        if (activeSession.getStage() == FishStage.ROE && (roeStage = activeSession.getRoeStage()) != null && (sac = roeStage.getSac()) != null && sac.getGrabbed()) {
            playSound(FishCuttingSound.MISS);
        }
        sync(activeSession);
    }

    public final void pointerMove(BoardPoint boardPoint, BoardPoint boardPoint2, double d) {
        RoeStage roeStage;
        RoeSac sac;
        FishCuttingSession activeSession = activeSession();
        if (activeSession == null) {
            return;
        }
        long now = now();
        double bellyProgress = activeSession.getBellyProgress();
        double hypot = Math.hypot(boardPoint2.getX() - boardPoint.getX(), boardPoint2.getY() - boardPoint.getY()) / d;
        if (activeSession.getPhase() == GamePhase.PLAYING && activeSession.getStage() != FishStage.BELLY && hypot > 300.0d && now - this.lastSlash > 220 && ((roeStage = activeSession.getRoeStage()) == null || (sac = roeStage.getSac()) == null || !sac.getGrabbed())) {
            playSound(FishCuttingSound.SLASH);
            this.lastSlash = now;
        }
        for (CutEvent cutEvent : activeSession.pointerMove(boardPoint, boardPoint2, d)) {
            int i = WhenMappings.$EnumSwitchMapping$0[cutEvent.getType().ordinal()];
            if (i == 1) {
                playSound(FishCuttingSound.CUT);
                playSound(FishCuttingSound.PERFECT);
            } else if (i == 2) {
                playSound(FishCuttingSound.CUT);
            } else if (i != 3) {
                throw new NoWhenBranchMatchedException();
            } else {
                playSound(FishCuttingSound.FILM);
            }
        }
        if (activeSession.getBellyProgress() > bellyProgress && now - this.lastBellySound > 220) {
            playSound((String) CollectionsKt.random(FishCuttingSound.INSTANCE.getBELLY_CUTS(), Random.Default));
            this.lastBellySound = now;
        }
        sync(activeSession);
    }

    public final void pointerUp() {
        FishCuttingSession activeSession = activeSession();
        if (activeSession == null) {
            return;
        }
        activeSession.pointerUp();
        sync(activeSession);
    }

    static void report$default(FishCuttingScreen fishCuttingScreen, FishCuttingSession fishCuttingSession, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            FailureReason failureReason = fishCuttingSession.getFailureReason();
            str2 = failureReason != null ? failureReason.getKey() : null;
            if (str2 == null) {
                str2 = "";
            }
        }
        fishCuttingScreen.report(fishCuttingSession, str, str2);
    }

    private final void report(FishCuttingSession fishCuttingSession, String str, String str2) {
        long j;
        if (this.reported) {
            return;
        }
        this.reported = true;
        final FishCuttingFinishDto of = FishCuttingFinishDto.Companion.of(this.sessionId, fishCuttingSession, str, str2);
        if (Intrinsics.areEqual(str, "success")) {
            j = RangesKt.coerceAtLeast(((fishCuttingSession.getRoe() == FishRoe.NONE ? 5000L : MIN_SUCCESS_ROE_MS) + 150) - (now() - this.openedAt), 0L);
        } else {
            j = 0;
        }
        if (j == 0) {
            sendFinish(of);
            return;
        }
        final int i = this.generation;
        this.handler.postDelayed(new Runnable() {
            @Override
            public final void run() {
                FishCuttingScreen.report$lambda$0(i, this, of);
            }
        }, j);
    }

    static final void report$lambda$0(int i, FishCuttingScreen fishCuttingScreen, FishCuttingFinishDto fishCuttingFinishDto) {
        if (i == fishCuttingScreen.generation && fishCuttingScreen.result == null) {
            fishCuttingScreen.sendFinish(fishCuttingFinishDto);
        }
    }

    private final void sendFinish(FishCuttingFinishDto fishCuttingFinishDto) {
        String json = MapperKt.getGson().toJson(fishCuttingFinishDto);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        notifyClick(0, 1, json);
    }

    private final void onResult(FishCuttingResultDto fishCuttingResultDto) {
        if (this.session == null || this.result != null) {
            return;
        }
        this.result = fishCuttingResultDto == null ? new FishCuttingResultDto(null, null, null, null, null, 31, null) : fishCuttingResultDto;
        this.reported = true;
        this.generation++;
        this.handler.removeCallbacksAndMessages(null);
        stopLoop();
        this.binding.fishCuttingBoard.setInputEnabled(false);
        this.readyAt = now() + (showResult(fishCuttingResultDto) ? 600L : 400L);
    }

    public final void dismiss() {
        FishCuttingSession fishCuttingSession = this.session;
        if (fishCuttingSession == null || this.closeSent || now() < this.readyAt) {
            return;
        }
        if (fishCuttingSession.getPhase() == GamePhase.SUCCESS && this.result == null) {
            return;
        }
        playSound(FishCuttingSound.CLICK);
        if (this.result != null || isOver(fishCuttingSession)) {
            sendClose("continue");
            return;
        }
        report(fishCuttingSession, FishCuttingProtocol.RESULT_FAILURE, FailureReason.CLOSED.getKey());
        sendClose("cancelled");
    }

    private final FishCuttingSession activeSession() {
        FishCuttingSession fishCuttingSession = this.session;
        if (fishCuttingSession == null || this.closeSent || this.result != null) {
            return null;
        }
        return fishCuttingSession;
    }

    private final boolean isOver(FishCuttingSession fishCuttingSession) {
        return fishCuttingSession.getPhase() == GamePhase.SUCCESS || fishCuttingSession.getPhase() == GamePhase.FAILURE;
    }

    private final void playSound(String str) {
        if (this.session == null || this.closeSent || !this.soundLimiter.tryAcquire(now())) {
            return;
        }
        String json = MapperKt.getGson().toJson(new FishCuttingSoundDto(this.sessionId, str));
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        notifyClick(0, 3, json);
    }

    private final String effectSound(CuttingEffect cuttingEffect) {
        switch (WhenMappings.$EnumSwitchMapping$1[cuttingEffect.getType().ordinal()]) {
            case 1:
                return cuttingEffect.getObstacle() == ObstacleType.ICE ? FishCuttingSound.ICE : FishCuttingSound.HOOK;
            case 2:
                return FishCuttingSound.DROP;
            case 3:
                return FishCuttingSound.MISS;
            case 4:
                return FishCuttingSound.SLIP;
            case 5:
                return FishCuttingSound.BILE;
            case 6:
            case 7:
                return FishCuttingSound.TEAR;
            case 8:
            case 9:
                return null;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final void renderStatus(FishCuttingSession fishCuttingSession) {
        int i;
        int i2;
        String string;
        int number = fishCuttingSession.getStage().getNumber();
        int i3 = WhenMappings.$EnumSwitchMapping$2[fishCuttingSession.getStage().ordinal()];
        if (i3 == 1) {
            i = R.string.fish_cutting_stage_head;
        } else if (i3 == 2) {
            i = R.string.fish_cutting_stage_belly;
        } else if (i3 != 3) {
            throw new NoWhenBranchMatchedException();
        } else {
            i = R.string.fish_cutting_stage_roe;
        }
        int i4 = WhenMappings.$EnumSwitchMapping$2[fishCuttingSession.getStage().ordinal()];
        if (i4 == 1) {
            i2 = R.string.fish_cutting_hint_head;
        } else if (i4 == 2) {
            i2 = R.string.fish_cutting_hint_belly;
        } else if (i4 != 3) {
            throw new NoWhenBranchMatchedException();
        } else {
            i2 = R.string.fish_cutting_hint_roe;
        }
        TextView fishCuttingStageLabel = this.binding.fishCuttingStageLabel;
        Intrinsics.checkNotNullExpressionValue(fishCuttingStageLabel, "fishCuttingStageLabel");
        String string2 = this.context.getString(R.string.fish_cutting_stage, Integer.valueOf(number));
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        setTextIfChanged(fishCuttingStageLabel, string2);
        TextView fishCuttingStageValue = this.binding.fishCuttingStageValue;
        Intrinsics.checkNotNullExpressionValue(fishCuttingStageValue, "fishCuttingStageValue");
        String string3 = this.context.getString(i);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        setTextIfChanged(fishCuttingStageValue, string3);
        TextView fishCuttingInstruction = this.binding.fishCuttingInstruction;
        Intrinsics.checkNotNullExpressionValue(fishCuttingInstruction, "fishCuttingInstruction");
        String string4 = this.context.getString(i2);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        setTextIfChanged(fishCuttingInstruction, string4);
        double[] stageProgress = fishCuttingSession.stageProgress();
        int length = stageProgress.length;
        int i5 = 0;
        int i6 = 0;
        while (i5 < length) {
            getSteps().get(i6).setScaleX(RangesKt.coerceIn((float) stageProgress[i5], 0.0f, 1.0f));
            i5++;
            i6++;
        }
        double freshness = fishCuttingSession.getFreshness();
        TextView fishCuttingTimeValue = this.binding.fishCuttingTimeValue;
        Intrinsics.checkNotNullExpressionValue(fishCuttingTimeValue, "fishCuttingTimeValue");
        int i7 = (freshness > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (freshness == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1));
        Context context = this.context;
        if (i7 > 0) {
            int i8 = R.string.fish_cutting_seconds_value;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String format = String.format(Locale.getDefault(), "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(freshness)}, 1));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            string = context.getString(i8, format);
        } else {
            string = context.getString(R.string.fish_cutting_overtime, 6);
        }
        Intrinsics.checkNotNull(string);
        setTextIfChanged(fishCuttingTimeValue, string);
        this.binding.fishCuttingTimeValue.setTextColor(freshness < 5.0d ? LOSE : -1);
        double quality = fishCuttingSession.getQuality();
        TextView fishCuttingQualityValue = this.binding.fishCuttingQualityValue;
        Intrinsics.checkNotNullExpressionValue(fishCuttingQualityValue, "fishCuttingQualityValue");
        String string5 = this.context.getString(R.string.fish_cutting_percent_value, Integer.valueOf(MathKt.roundToInt(quality)));
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        setTextIfChanged(fishCuttingQualityValue, string5);
        int qualityColor = Companion.qualityColor(quality);
        this.binding.fishCuttingQualityValue.setTextColor(qualityColor);
        this.binding.fishCuttingQualityLevel.setBackgroundColor(qualityColor);
        this.binding.fishCuttingQualityLevel.setScaleX(RangesKt.coerceIn((float) (quality / 100.0d), 0.0f, 1.0f));
        TextView fishCuttingFishJars = this.binding.fishCuttingFishJars;
        Intrinsics.checkNotNullExpressionValue(fishCuttingFishJars, "fishCuttingFishJars");
        TextView textView = fishCuttingFishJars;
        textView.setVisibility(fishCuttingSession.getRoe() != FishRoe.NONE ? 0 : 8);
        if (textView.getVisibility() == 0) {
            int jarCount = FishCuttingRules.INSTANCE.jarCount(quality);
            String quantityString = this.context.getResources().getQuantityString(R.plurals.fish_cutting_hud_jars, jarCount, Integer.valueOf(jarCount));
            Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
            setTextIfChanged(fishCuttingFishJars, quantityString);
        }
    }

    private final boolean showResult(FishCuttingResultDto fishCuttingResultDto) {
        FishRoe fishRoe;
        int roundToInt;
        Integer quality;
        String roe;
        Integer jars;
        boolean areEqual = fishCuttingResultDto != null ? Intrinsics.areEqual((Object) fishCuttingResultDto.getAccepted(), (Object) true) : false;
        int coerceIn = RangesKt.coerceIn((fishCuttingResultDto == null || (jars = fishCuttingResultDto.getJars()) == null) ? 0 : jars.intValue(), 0, 3);
        if (fishCuttingResultDto == null || (roe = fishCuttingResultDto.getRoe()) == null || (fishRoe = FishRoe.Companion.from(roe)) == null) {
            fishRoe = this.roe;
        }
        if (fishCuttingResultDto == null || (quality = fishCuttingResultDto.getQuality()) == null) {
            FishCuttingSession fishCuttingSession = this.session;
            roundToInt = fishCuttingSession != null ? MathKt.roundToInt(fishCuttingSession.getQuality()) : 0;
        } else {
            roundToInt = quality.intValue();
        }
        boolean z = !areEqual || (coerceIn == 0 && fishRoe != FishRoe.NONE);
        if (z) {
            showFailure(fishRoe);
        } else {
            showSuccess(fishCuttingResultDto, coerceIn, fishRoe, roundToInt);
        }
        this.binding.fishCuttingModalButton.setEnabled(true);
        this.binding.fishCuttingModalButton.setAlpha(1.0f);
        FrameLayout fishCuttingModalLayer = this.binding.fishCuttingModalLayer;
        Intrinsics.checkNotNullExpressionValue(fishCuttingModalLayer, "fishCuttingModalLayer");
        fishCuttingModalLayer.setVisibility(0);
        return z;
    }

    private final void showFailure(FishRoe fishRoe) {
        int i;
        FishStage stage;
        FishCuttingSession fishCuttingSession = this.session;
        this.binding.fishCuttingModalHeader.setText(fishRoe != FishRoe.NONE ? R.string.fish_cutting_result_spoiled : R.string.fish_cutting_result_failed);
        setResultAccent(null);
        TextView fishCuttingResultTitle = this.binding.fishCuttingResultTitle;
        Intrinsics.checkNotNullExpressionValue(fishCuttingResultTitle, "fishCuttingResultTitle");
        fishCuttingResultTitle.setVisibility(8);
        CustomCardView fishCuttingResultTag = this.binding.fishCuttingResultTag;
        Intrinsics.checkNotNullExpressionValue(fishCuttingResultTag, "fishCuttingResultTag");
        fishCuttingResultTag.setVisibility(8);
        ImageView fishCuttingResultImage = this.binding.fishCuttingResultImage;
        Intrinsics.checkNotNullExpressionValue(fishCuttingResultImage, "fishCuttingResultImage");
        fishCuttingResultImage.setVisibility(8);
        CustomCardView fishCuttingResultFishCard = this.binding.fishCuttingResultFishCard;
        Intrinsics.checkNotNullExpressionValue(fishCuttingResultFishCard, "fishCuttingResultFishCard");
        fishCuttingResultFishCard.setVisibility(8);
        LinearLayout fishCuttingResultStats = this.binding.fishCuttingResultStats;
        Intrinsics.checkNotNullExpressionValue(fishCuttingResultStats, "fishCuttingResultStats");
        fishCuttingResultStats.setVisibility(8);
        TextView textView = this.binding.fishCuttingResultDescription;
        if ((fishCuttingSession != null ? fishCuttingSession.getFailureReason() : null) == FailureReason.FRESHNESS) {
            i = R.string.fish_cutting_reason_freshness;
        } else {
            i = R.string.fish_cutting_reason_mistakes;
        }
        textView.setText(i);
        TextView fishCuttingResultDescription = this.binding.fishCuttingResultDescription;
        Intrinsics.checkNotNullExpressionValue(fishCuttingResultDescription, "fishCuttingResultDescription");
        fishCuttingResultDescription.setVisibility(0);
        FishCuttingStatCellBinding fishCuttingFailureStage = this.binding.fishCuttingFailureStage;
        Intrinsics.checkNotNullExpressionValue(fishCuttingFailureStage, "fishCuttingFailureStage");
        int i2 = R.string.fish_cutting_stage_label;
        String string = this.context.getString(R.string.fish_cutting_stage_value, Integer.valueOf((fishCuttingSession == null || (stage = fishCuttingSession.getStage()) == null) ? 1 : stage.getNumber()));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        bindStat(fishCuttingFailureStage, i2, string);
        FishCuttingStatCellBinding fishCuttingFailureErrors = this.binding.fishCuttingFailureErrors;
        Intrinsics.checkNotNullExpressionValue(fishCuttingFailureErrors, "fishCuttingFailureErrors");
        bindStat(fishCuttingFailureErrors, R.string.fish_cutting_errors, String.valueOf(fishCuttingSession != null ? fishCuttingSession.getErrors() : 0));
        FishCuttingStatCellBinding fishCuttingFailureTime = this.binding.fishCuttingFailureTime;
        Intrinsics.checkNotNullExpressionValue(fishCuttingFailureTime, "fishCuttingFailureTime");
        int i3 = R.string.fish_cutting_time;
        Context context = this.context;
        int i4 = R.string.fish_cutting_seconds_value;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format(Locale.getDefault(), "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(fishCuttingSession != null ? fishCuttingSession.getElapsed() : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE)}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        String string2 = context.getString(i4, format);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        bindStat(fishCuttingFailureTime, i3, string2);
        LinearLayout fishCuttingFailureStats = this.binding.fishCuttingFailureStats;
        Intrinsics.checkNotNullExpressionValue(fishCuttingFailureStats, "fishCuttingFailureStats");
        fishCuttingFailureStats.setVisibility(0);
    }

    private final void bindStat(FishCuttingStatCellBinding fishCuttingStatCellBinding, int i, String str) {
        fishCuttingStatCellBinding.fishCuttingStatLabel.setText(i);
        fishCuttingStatCellBinding.fishCuttingStatValue.setText(str);
    }

    private final void setResultAccent(Integer num) {
        boolean z = num != null;
        CustomCardView fishCuttingModalTint = this.binding.fishCuttingModalTint;
        Intrinsics.checkNotNullExpressionValue(fishCuttingModalTint, "fishCuttingModalTint");
        fishCuttingModalTint.setVisibility(z ? 0 : 8);
        CuttingRaysView fishCuttingModalRays = this.binding.fishCuttingModalRays;
        Intrinsics.checkNotNullExpressionValue(fishCuttingModalRays, "fishCuttingModalRays");
        fishCuttingModalRays.setVisibility(z ? 0 : 8);
        CustomCardView fishCuttingModalGlow = this.binding.fishCuttingModalGlow;
        Intrinsics.checkNotNullExpressionValue(fishCuttingModalGlow, "fishCuttingModalGlow");
        fishCuttingModalGlow.setVisibility(z ? 0 : 8);
        if (num == null) {
            return;
        }
        CustomCardView fishCuttingModalTint2 = this.binding.fishCuttingModalTint;
        Intrinsics.checkNotNullExpressionValue(fishCuttingModalTint2, "fishCuttingModalTint");
        int intValue = num.intValue();
        Companion companion = Companion;
        CustomCardView.setBackground$default(fishCuttingModalTint2, intValue, companion.withAlpha(num.intValue(), 0), 90, null, 8, null);
        CustomCardView fishCuttingModalGlow2 = this.binding.fishCuttingModalGlow;
        Intrinsics.checkNotNullExpressionValue(fishCuttingModalGlow2, "fishCuttingModalGlow");
        CustomCardView.setBackground$default(fishCuttingModalGlow2, companion.withAlpha(num.intValue(), 128), companion.withAlpha(num.intValue(), 0), null, null, 12, null);
    }

    private final void showSuccess(FishCuttingResultDto fishCuttingResultDto, int i, FishRoe fishRoe, int i2) {
        int i3;
        this.binding.fishCuttingModalHeader.setText(R.string.fish_cutting_result_header);
        if (i == 2) {
            i3 = ACCENT_GREEN;
        } else if (i == 3) {
            i3 = ACCENT_GOLD;
        } else {
            i3 = ACCENT_BLUE;
        }
        setResultAccent(Integer.valueOf(i3));
        TextView fishCuttingResultDescription = this.binding.fishCuttingResultDescription;
        Intrinsics.checkNotNullExpressionValue(fishCuttingResultDescription, "fishCuttingResultDescription");
        fishCuttingResultDescription.setVisibility(8);
        LinearLayout fishCuttingFailureStats = this.binding.fishCuttingFailureStats;
        Intrinsics.checkNotNullExpressionValue(fishCuttingFailureStats, "fishCuttingFailureStats");
        fishCuttingFailureStats.setVisibility(8);
        TextView fishCuttingResultTitle = this.binding.fishCuttingResultTitle;
        Intrinsics.checkNotNullExpressionValue(fishCuttingResultTitle, "fishCuttingResultTitle");
        fishCuttingResultTitle.setVisibility(0);
        CustomCardView fishCuttingResultTag = this.binding.fishCuttingResultTag;
        Intrinsics.checkNotNullExpressionValue(fishCuttingResultTag, "fishCuttingResultTag");
        fishCuttingResultTag.setVisibility(0);
        ImageView fishCuttingResultImage = this.binding.fishCuttingResultImage;
        Intrinsics.checkNotNullExpressionValue(fishCuttingResultImage, "fishCuttingResultImage");
        fishCuttingResultImage.setVisibility(0);
        CustomCardView fishCuttingResultFishCard = this.binding.fishCuttingResultFishCard;
        Intrinsics.checkNotNullExpressionValue(fishCuttingResultFishCard, "fishCuttingResultFishCard");
        fishCuttingResultFishCard.setVisibility(0);
        LinearLayout fishCuttingResultStats = this.binding.fishCuttingResultStats;
        Intrinsics.checkNotNullExpressionValue(fishCuttingResultStats, "fishCuttingResultStats");
        fishCuttingResultStats.setVisibility(0);
        CustomCardView fishCuttingResultTag2 = this.binding.fishCuttingResultTag;
        Intrinsics.checkNotNullExpressionValue(fishCuttingResultTag2, "fishCuttingResultTag");
        TextView fishCuttingResultTagLabel = this.binding.fishCuttingResultTagLabel;
        Intrinsics.checkNotNullExpressionValue(fishCuttingResultTagLabel, "fishCuttingResultTagLabel");
        FishRoe fishRoe2 = FishRoe.NONE;
        FishCuttingScreenBinding fishCuttingScreenBinding = this.binding;
        if (fishRoe == fishRoe2) {
            fishCuttingScreenBinding.fishCuttingResultTitle.setText(R.string.fish_cutting_result_no_roe);
            fishCuttingResultTag2.setBackground(0);
            fishCuttingResultTagLabel.setTextColor(-1);
            fishCuttingResultTagLabel.setText(R.string.fish_cutting_no_roe);
            this.binding.fishCuttingResultImage.setImageResource(R.drawable.fish_cutting_dressed_fish);
        } else {
            fishCuttingScreenBinding.fishCuttingResultTitle.setText(this.context.getResources().getQuantityString(jarTitle(fishRoe), i));
            fishCuttingResultTag2.setBackground(JARS_TAG);
            fishCuttingResultTagLabel.setTextColor(JARS_TAG_TEXT);
            fishCuttingResultTagLabel.setText(this.context.getString(R.string.fish_cutting_jars_count, Integer.valueOf(i)));
            this.binding.fishCuttingResultImage.setImageResource(jarDrawable(fishRoe));
        }
        boolean z = fishRoe != FishRoe.NONE;
        ImageView fishCuttingResultFishIcon = this.binding.fishCuttingResultFishIcon;
        Intrinsics.checkNotNullExpressionValue(fishCuttingResultFishIcon, "fishCuttingResultFishIcon");
        fishCuttingResultFishIcon.setVisibility(z ? 0 : 8);
        this.binding.fishCuttingResultFishRow.setGravity(z ? 16 : 17);
        this.binding.fishCuttingResultFishName.setText(this.context.getString(R.string.fish_cutting_fish_name, this.fishName));
        boolean z2 = i > 0;
        ImageView fishCuttingResultJarIcon = this.binding.fishCuttingResultJarIcon;
        Intrinsics.checkNotNullExpressionValue(fishCuttingResultJarIcon, "fishCuttingResultJarIcon");
        fishCuttingResultJarIcon.setVisibility(z2 ? 0 : 8);
        if (z2) {
            this.binding.fishCuttingResultJarIcon.setImageResource(jarDrawable(fishRoe));
        }
        this.binding.fishCuttingResultJars.setText(String.valueOf(i));
        this.binding.fishCuttingResultQuality.setText(this.context.getString(R.string.fish_cutting_percent_value, Integer.valueOf(i2)));
        this.binding.fishCuttingResultQuality.setTextColor(Companion.qualityColor(i2));
        TextView fishCuttingResultClean = this.binding.fishCuttingResultClean;
        Intrinsics.checkNotNullExpressionValue(fishCuttingResultClean, "fishCuttingResultClean");
        fishCuttingResultClean.setVisibility(fishCuttingResultDto != null ? Intrinsics.areEqual((Object) fishCuttingResultDto.getClean(), (Object) true) : false ? 0 : 8);
    }

    private final int jarTitle(FishRoe fishRoe) {
        int i = WhenMappings.$EnumSwitchMapping$3[fishRoe.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return R.plurals.fish_cutting_jars_black;
            }
            return R.plurals.fish_cutting_jars_gold;
        }
        return R.plurals.fish_cutting_jars_red;
    }

    private final int jarDrawable(FishRoe fishRoe) {
        int i = WhenMappings.$EnumSwitchMapping$3[fishRoe.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return R.drawable.fish_cutting_jar_black;
            }
            return R.drawable.fish_cutting_jar_gold;
        }
        return R.drawable.fish_cutting_jar_red;
    }

    private final void setTextIfChanged(TextView textView, String str) {
        CharSequence text = textView.getText();
        if (Intrinsics.areEqual(text != null ? text.toString() : null, str)) {
            return;
        }
        textView.setText(str);
    }

    private final void sendClose(String str) {
        if (this.session == null || this.closeSent) {
            return;
        }
        this.closeSent = true;
        stopAll();
        this.binding.fishCuttingModalButton.setEnabled(false);
        this.binding.fishCuttingModalButton.setAlpha(0.6f);
        String json = MapperKt.getGson().toJson(new FishCuttingCloseDto(this.sessionId, str));
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        notifyClick(0, 2, json);
    }

    private final void scheduleFrame() {
        if (this.looping) {
            return;
        }
        this.looping = true;
        this.choreographer.postFrameCallback(this.frame);
    }

    private final void stopLoop() {
        if (this.looping) {
            this.choreographer.removeFrameCallback(this.frame);
            this.looping = false;
        }
    }

    private final void stopAll() {
        this.generation++;
        this.handler.removeCallbacksAndMessages(null);
        stopLoop();
        this.binding.fishCuttingBoard.setInputEnabled(false);
    }

    @Override
    public void setVisibility(boolean z) {
        super.setVisibility(z);
        if (z) {
            return;
        }
        stopAll();
        FrameLayout fishCuttingModalLayer = this.binding.fishCuttingModalLayer;
        Intrinsics.checkNotNullExpressionValue(fishCuttingModalLayer, "fishCuttingModalLayer");
        fishCuttingModalLayer.setVisibility(8);
        this.binding.fishCuttingBoard.clear();
        this.session = null;
    }

    @Override
    public void onRemovedFromStore(UIElementEvictionReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        stopAll();
        this.binding.fishCuttingBoard.clear();
        this.session = null;
        super.onRemovedFromStore(reason);
    }

    private final Map<String, FishMeta> metaCatalog() {
        Object mNconstructorimpl;
        Map<String, FishMeta> parse;
        Map<String, FishMeta> map = metaCache;
        if (map == null) {
            Map<String, FishMeta> map2 = null;
            try {
                Result.Companion companion = Result.Companion;
                FishCuttingScreen fishCuttingScreen = this;
                InputStream openRawResource = this.context.getResources().openRawResource(R.raw.fish_cutting_fish_meta);
                Intrinsics.checkNotNullExpressionValue(openRawResource, "openRawResource(...)");
                InputStreamReader inputStreamReader = new InputStreamReader(openRawResource, Charsets.UTF_8);
                BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
                String readText = TextStreamsKt.readText(bufferedReader);
                CloseableKt.closeFinally(bufferedReader, null);
                mNconstructorimpl = Result.mNconstructorimpl(readText);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                mNconstructorimpl = Result.mNconstructorimpl(ResultKt.createFailure(th));
            }
            if (Result.mNisFailureimpl(mNconstructorimpl)) {
                mNconstructorimpl = null;
            }
            String str = (String) mNconstructorimpl;
            if (str != null && (parse = FishMetaCatalog.INSTANCE.parse(str)) != null) {
                if (parse.isEmpty()) {
                    parse = null;
                }
                if (parse != null) {
                    metaCache = parse;
                    map2 = parse;
                }
            }
            return map2 == null ? MapsKt.emptyMap() : map2;
        }
        return map;
    }

    private final long now() {
        return SystemClock.uptimeMillis();
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/arizonagames/feature/minigames/fishcutting/FishCuttingScreen$Spawner;", "Lru/mrlargha/commonui/core/UIElementAbstractSpawner;", "<init>", "()V", "create", "Lru/mrlargha/commonui/core/SAMPUIElement;", "targetActivity", "Landroid/app/Activity;", "backendID", "", "correctIds", "", "Lru/mrlargha/commonui/core/UIElementID;", "getCorrectIds", "()Ljava/util/Set;", "fish-cutting"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Spawner extends UIElementAbstractSpawner {
        private final Set<UIElementID> correctIds = SetsKt.setOf(UIElementID.ARIZONA_FISH_CUTTING);

        @Override
        public SAMPUIElement create(Activity targetActivity, int i) {
            Intrinsics.checkNotNullParameter(targetActivity, "targetActivity");
            return new FishCuttingScreen(targetActivity, i);
        }

        @Override
        public Set<UIElementID> getCorrectIds() {
            return this.correctIds;
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0016\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010'\u001a\u00020\u00162\u0006\u0010(\u001a\u00020\u00162\u0006\u0010)\u001a\u00020\u0016J\u000e\u0010*\u001a\u00020\u00162\u0006\u0010+\u001a\u00020\u0013R(\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0019\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0011\u0010\u001b\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R\u0011\u0010\u001d\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u0011\u0010\u001f\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0018R\u0011\u0010!\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0018R\u0011\u0010#\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0018R\u0011\u0010%\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0018¨\u0006,"}, d2 = {"Lcom/arizonagames/feature/minigames/fishcutting/FishCuttingScreen$Companion;", "", "<init>", "()V", "metaCache", "", "", "Lcom/arizonagames/feature/minigames/fishcutting/model/FishMeta;", "getMetaCache", "()Ljava/util/Map;", "setMetaCache", "(Ljava/util/Map;)V", "MIN_SUCCESS_ROE_MS", "", "MIN_SUCCESS_NO_ROE_MS", "SEND_SLACK_MS", "SLASH_THROTTLE_MS", "SPILL_THROTTLE_MS", "LID_AT_SECONDS", "", "FRESHNESS_DANGER_SECONDS", "JARS_TAG", "", "getJARS_TAG", "()I", "JARS_TAG_TEXT", "getJARS_TAG_TEXT", "LOSE", "getLOSE", "QUALITY_GOOD", "getQUALITY_GOOD", "QUALITY_WARNING", "getQUALITY_WARNING", "ACCENT_GOLD", "getACCENT_GOLD", "ACCENT_GREEN", "getACCENT_GREEN", "ACCENT_BLUE", "getACCENT_BLUE", "withAlpha", "color", "alpha", "qualityColor", "quality", "fish-cutting"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Map<String, FishMeta> getMetaCache() {
            return FishCuttingScreen.metaCache;
        }

        public final void setMetaCache(Map<String, FishMeta> map) {
            FishCuttingScreen.metaCache = map;
        }

        public final int getJARS_TAG() {
            return FishCuttingScreen.JARS_TAG;
        }

        public final int getJARS_TAG_TEXT() {
            return FishCuttingScreen.JARS_TAG_TEXT;
        }

        public final int getLOSE() {
            return FishCuttingScreen.LOSE;
        }

        public final int getQUALITY_GOOD() {
            return FishCuttingScreen.QUALITY_GOOD;
        }

        public final int getQUALITY_WARNING() {
            return FishCuttingScreen.QUALITY_WARNING;
        }

        public final int getACCENT_GOLD() {
            return FishCuttingScreen.ACCENT_GOLD;
        }

        public final int getACCENT_GREEN() {
            return FishCuttingScreen.ACCENT_GREEN;
        }

        public final int getACCENT_BLUE() {
            return FishCuttingScreen.ACCENT_BLUE;
        }

        public final int withAlpha(int i, int i2) {
            return Color.argb(i2, Color.red(i), Color.green(i), Color.blue(i));
        }

        public final int qualityColor(double d) {
            if (d < 45.0d) {
                return getLOSE();
            }
            if (d >= 70.0d) {
                return getQUALITY_GOOD();
            }
            return getQUALITY_WARNING();
        }
    }
}

package com.arizonagames.feature.minigames.fishinggame.model;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.arizona.launcher.UpdateServiceContract;
import com.arizonagames.feature.minigames.ashinspection.AshInspectionProtocol;
import com.arizonagames.feature.minigames.fishinggame.model.FishingFeedback;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.random.Random;
import kotlin.ranges.RangesKt;
import ru.mrlargha.feature.arizona.cases.pages.adapters.CasesSameCasesAdapter;
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b-\b\u0000\u0018\u00002\u00020\u0001:\u0006\u0086\u0001\u0087\u0001\u0088\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010j\u001a\u00020\u000b2\u0006\u0010k\u001a\u00020!J\u000e\u0010l\u001a\u00020!2\u0006\u0010k\u001a\u00020!J\u000e\u0010m\u001a\u00020\\2\u0006\u0010k\u001a\u00020!J\u000e\u0010n\u001a\u00020\u000b2\u0006\u0010k\u001a\u00020!J\u000e\u0010o\u001a\u00020\u000b2\u0006\u0010k\u001a\u00020!J\u0018\u0010p\u001a\u00020\u00152\u0006\u0010q\u001a\u00020\u00152\u0006\u0010r\u001a\u00020\u0015H\u0002J\u001a\u0010s\u001a\u00020\\2\u0006\u00106\u001a\u00020\u00152\b\u0010t\u001a\u0004\u0018\u000108H\u0002J\u001a\u0010u\u001a\u00020\\2\u0006\u0010v\u001a\u0002082\b\u0010w\u001a\u0004\u0018\u000108H\u0002J\u0010\u0010x\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020LH\u0002J\b\u0010y\u001a\u00020\u000bH\u0002J\b\u0010z\u001a\u00020\u000bH\u0002J\u0010\u0010{\u001a\u00020\u000b2\u0006\u0010|\u001a\u00020)H\u0002J\b\u0010}\u001a\u00020\u000bH\u0002J\b\u0010~\u001a\u00020\u000bH\u0002J\u0011\u0010\u007f\u001a\u00020\u000b2\u0007\u0010\u0080\u0001\u001a\u00020\\H\u0002J\b\u0010o\u001a\u00020\u000bH\u0002J\t\u0010\u0081\u0001\u001a\u00020\u000bH\u0002J\u0012\u0010\u0082\u0001\u001a\u00020\u000b2\u0007\u0010\u0083\u0001\u001a\u00020\u0015H\u0002J\u0012\u0010\u0084\u0001\u001a\u00020\u000b2\u0007\u0010\u0085\u0001\u001a\u00020\u0015H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010&\u001a\u00020%2\u0006\u0010$\u001a\u00020%@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\"\u0010*\u001a\u0004\u0018\u00010)2\b\u0010$\u001a\u0004\u0018\u00010)@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u001e\u0010-\u001a\u00020\u00152\u0006\u0010$\u001a\u00020\u0015@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u001e\u00100\u001a\u00020\u00152\u0006\u0010$\u001a\u00020\u0015@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b1\u0010/R\u001e\u00102\u001a\u00020\u00152\u0006\u0010$\u001a\u00020\u0015@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b3\u0010/R\u001e\u00104\u001a\u00020\u00152\u0006\u0010$\u001a\u00020\u0015@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b5\u0010/R\u001e\u00106\u001a\u00020\u00152\u0006\u0010$\u001a\u00020\u0015@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b7\u0010/R\u001e\u00109\u001a\u0002082\u0006\u0010$\u001a\u000208@BX\u0086.¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\"\u0010<\u001a\u0004\u0018\u0001082\b\u0010$\u001a\u0004\u0018\u000108@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b=\u0010;R\"\u0010>\u001a\u0004\u0018\u0001082\b\u0010$\u001a\u0004\u0018\u000108@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b?\u0010;R\u001e\u0010A\u001a\u00020@2\u0006\u0010$\u001a\u00020@@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bB\u0010CR\u001e\u0010D\u001a\u00020@2\u0006\u0010$\u001a\u00020@@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bE\u0010CR\u001e\u0010F\u001a\u00020@2\u0006\u0010$\u001a\u00020@@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bG\u0010CR\u001e\u0010H\u001a\u00020@2\u0006\u0010$\u001a\u00020@@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bI\u0010CR\u001e\u0010J\u001a\u00020\u00152\u0006\u0010$\u001a\u00020\u0015@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bK\u0010/R\"\u0010M\u001a\u0004\u0018\u00010L2\b\u0010$\u001a\u0004\u0018\u00010L@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bN\u0010OR\u001e\u0010P\u001a\u00020\u00152\u0006\u0010$\u001a\u00020\u0015@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010/R\u001e\u0010R\u001a\u0012\u0012\u0004\u0012\u00020T0Sj\b\u0012\u0004\u0012\u00020T`UX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010V\u001a\b\u0012\u0004\u0012\u00020T0W8F¢\u0006\u0006\u001a\u0004\bX\u0010YR\u001e\u0010Z\u001a\u00020\u00152\u0006\u0010$\u001a\u00020\u0015@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b[\u0010/R\u001e\u0010]\u001a\u00020\\2\u0006\u0010$\u001a\u00020\\@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b^\u0010_R\u0011\u0010`\u001a\u0002088F¢\u0006\u0006\u001a\u0004\ba\u0010;R\u0011\u0010b\u001a\u00020\\8F¢\u0006\u0006\u001a\u0004\bb\u0010_R\u0011\u0010c\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\bd\u0010/R\u0011\u0010e\u001a\u00020@8F¢\u0006\u0006\u001a\u0004\bf\u0010CR\u0011\u0010g\u001a\u00020!8F¢\u0006\u0006\u001a\u0004\bh\u0010i¨\u0006\u0089\u0001"}, d2 = {"Lcom/arizonagames/feature/minigames/fishinggame/model/FishingGame;", "", "difficulty", "Lcom/arizonagames/feature/minigames/fishinggame/model/FishingDifficulty;", "random", "Lkotlin/random/Random;", "grace", "Lcom/arizonagames/feature/minigames/fishinggame/model/FishingInputGrace;", "playSound", "Lkotlin/Function1;", "Lcom/arizonagames/feature/minigames/fishinggame/model/FishingSound;", "", "<init>", "(Lcom/arizonagames/feature/minigames/fishinggame/model/FishingDifficulty;Lkotlin/random/Random;Lcom/arizonagames/feature/minigames/fishinggame/model/FishingInputGrace;Lkotlin/jvm/functions/Function1;)V", "getDifficulty", "()Lcom/arizonagames/feature/minigames/fishinggame/model/FishingDifficulty;", "config", "Lcom/arizonagames/feature/minigames/fishinggame/model/FishingRules;", "getConfig", "()Lcom/arizonagames/feature/minigames/fishinggame/model/FishingRules;", "swingPhase", "", "surge", UpdateServiceContract.BundleKey.SPEED, "nextSurge", "nextJerk", "history", "Lkotlin/collections/ArrayDeque;", "Lcom/arizonagames/feature/minigames/fishinggame/model/FishingGame$Sample;", "early", "Lcom/arizonagames/feature/minigames/fishinggame/model/FishingGame$Early;", "historySeconds", "biteStartedAt", "", "lastUpdateAt", "feedbackUntil", "value", "Lcom/arizonagames/feature/minigames/fishinggame/model/FishingGame$Phase;", TypedValues.CycleType.S_WAVE_PHASE, "getPhase", "()Lcom/arizonagames/feature/minigames/fishinggame/model/FishingGame$Phase;", "Lcom/arizonagames/feature/minigames/fishinggame/model/FishingOutcome;", "outcome", "getOutcome", "()Lcom/arizonagames/feature/minigames/fishinggame/model/FishingOutcome;", "elapsed", "getElapsed", "()D", "distance", "getDistance", AshInspectionProtocol.REASON_TIME, "getTime", "tension", "getTension", "angle", "getAngle", "Lcom/arizonagames/feature/minigames/fishinggame/model/FishingZone;", CasesSameCasesAdapter.TOP, "getGreen", "()Lcom/arizonagames/feature/minigames/fishinggame/model/FishingZone;", CasesSameCasesAdapter.NEW, "getRed", "blue", "getBlue", "", "combo", "getCombo", "()I", "hits", "getHits", "perfectHits", "getPerfectHits", "presses", "getPresses", "lockUntil", "getLockUntil", "Lcom/arizonagames/feature/minigames/fishinggame/model/FishingFeedback;", "feedback", "getFeedback", "()Lcom/arizonagames/feature/minigames/fishinggame/model/FishingFeedback;", "feedbackAt", "getFeedbackAt", "activeFlashes", "Ljava/util/ArrayList;", "Lcom/arizonagames/feature/minigames/fishinggame/model/FishingFlash;", "Lkotlin/collections/ArrayList;", "flashes", "", "getFlashes", "()Ljava/util/List;", "shakeUntil", "getShakeUntil", "", "warning", "getWarning", "()Z", CasesSameCasesAdapter.BENEFIT, "getYellow", "isLocked", "progress", "getProgress", "accuracyPercent", "getAccuracyPercent", "elapsedMs", "getElapsedMs", "()J", "begin", "now", "biteLeftMs", "hook", "update", "press", "range", "from", "until", "contains", "zone", "overlaps", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "showFeedback", "spawn", "settle", "finish", "result", "breakCombo", "miss", "hitGreen", "perfect", "resolveEarly", "step", "delta", "advance", "seconds", "Phase", "Sample", "Early", "fishing-game"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class FishingGame {
    private final ArrayList<FishingFlash> activeFlashes;
    private double angle;
    private long biteStartedAt;
    private FishingZone blue;
    private int combo;
    private final FishingRules config;
    private final FishingDifficulty difficulty;
    private double distance;
    private Early early;
    private double elapsed;
    private FishingFeedback feedback;
    private double feedbackAt;
    private double feedbackUntil;
    private final FishingInputGrace grace;
    private FishingZone green;
    private final ArrayDeque<Sample> history;
    private final double historySeconds;
    private int hits;
    private long lastUpdateAt;
    private double lockUntil;
    private double nextJerk;
    private double nextSurge;
    private FishingOutcome outcome;
    private int perfectHits;
    private Phase phase;
    private final Function1<FishingSound, Unit> playSound;
    private int presses;
    private final Random random;
    private FishingZone red;
    private double shakeUntil;
    private double speed;
    private double surge;
    private double swingPhase;
    private double tension;
    private double time;
    private boolean warning;

    @Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
    public static final class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Phase.values().length];
            try {
                iArr[Phase.BITE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Phase.PLAYING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Phase.FINISHED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public FishingGame(FishingDifficulty difficulty, Random random, FishingInputGrace grace, Function1<? super FishingSound, Unit> playSound) {
        Intrinsics.checkNotNullParameter(difficulty, "difficulty");
        Intrinsics.checkNotNullParameter(random, "random");
        Intrinsics.checkNotNullParameter(grace, "grace");
        Intrinsics.checkNotNullParameter(playSound, "playSound");
        this.difficulty = difficulty;
        this.random = random;
        this.grace = grace;
        this.playSound = playSound;
        FishingRules of = FishingRules.Companion.of(difficulty);
        this.config = of;
        this.swingPhase = range(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 6.283185307179586d);
        this.speed = 1.0d;
        this.nextSurge = range(2.0d, 4.0d);
        this.nextJerk = range(of.getJerkIntervalMin(), of.getJerkIntervalMax());
        this.history = new ArrayDeque<>();
        this.historySeconds = Math.max(grace.getLate(), grace.getCore());
        this.phase = Phase.BITE;
        this.distance = of.getDistance();
        this.time = of.getTime();
        this.angle = of.getAmplitude() * Math.sin(this.swingPhase);
        this.activeFlashes = new ArrayList<>();
        spawn();
    }

    public final FishingDifficulty getDifficulty() {
        return this.difficulty;
    }

    public FishingGame(FishingDifficulty fishingDifficulty, Random.Default r2, FishingInputGrace fishingInputGrace, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(fishingDifficulty, (i & 2) != 0 ? Random.Default : r2, (i & 4) != 0 ? FishingInputGrace.Companion.getMOBILE() : fishingInputGrace, (i & 8) != 0 ? new Function1() {
            @Override
            public final Object invoke(Object obj) {
                return FishingGame._init_$lambda$0((FishingSound) obj);
            }
        } : function1);
    }

    static final Unit _init_$lambda$0(FishingSound it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/arizonagames/feature/minigames/fishinggame/model/FishingGame$Phase;", "", "<init>", "(Ljava/lang/String;I)V", "BITE", "PLAYING", "FINISHED", "fishing-game"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Phase {
        private static final EnumEntries $ENTRIES;
        private static final Phase[] $VALUES;
        public static final Phase BITE = new Phase("BITE", 0);
        public static final Phase PLAYING = new Phase("PLAYING", 1);
        public static final Phase FINISHED = new Phase("FINISHED", 2);

        private static final Phase[] $values() {
            return new Phase[]{BITE, PLAYING, FINISHED};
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

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/arizonagames/feature/minigames/fishinggame/model/FishingGame$Sample;", "", AshInspectionProtocol.REASON_TIME, "", "angle", "<init>", "(DD)V", "getTime", "()D", "getAngle", "fishing-game"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Sample {
        private final double angle;
        private final double time;

        public Sample(double d, double d2) {
            this.time = d;
            this.angle = d2;
        }

        public final double getAngle() {
            return this.angle;
        }

        public final double getTime() {
            return this.time;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/arizonagames/feature/minigames/fishinggame/model/FishingGame$Early;", "", AshInspectionProtocol.REASON_TIME, "", "<init>", "(D)V", "getTime", "()D", CasesSameCasesAdapter.TOP, "", "getGreen", "()Z", "setGreen", "(Z)V", "fishing-game"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Early {
        private boolean green;
        private final double time;

        public Early(double d) {
            this.time = d;
        }

        public final double getTime() {
            return this.time;
        }

        public final boolean getGreen() {
            return this.green;
        }

        public final void setGreen(boolean z) {
            this.green = z;
        }
    }

    public final FishingRules getConfig() {
        return this.config;
    }

    public final Phase getPhase() {
        return this.phase;
    }

    public final FishingOutcome getOutcome() {
        return this.outcome;
    }

    public final double getElapsed() {
        return this.elapsed;
    }

    public final double getDistance() {
        return this.distance;
    }

    public final double getTime() {
        return this.time;
    }

    public final double getTension() {
        return this.tension;
    }

    public final double getAngle() {
        return this.angle;
    }

    public final FishingZone getGreen() {
        FishingZone fishingZone = this.green;
        if (fishingZone != null) {
            return fishingZone;
        }
        Intrinsics.throwUninitializedPropertyAccessException(CasesSameCasesAdapter.TOP);
        return null;
    }

    public final FishingZone getRed() {
        return this.red;
    }

    public final FishingZone getBlue() {
        return this.blue;
    }

    public final int getCombo() {
        return this.combo;
    }

    public final int getHits() {
        return this.hits;
    }

    public final int getPerfectHits() {
        return this.perfectHits;
    }

    public final int getPresses() {
        return this.presses;
    }

    public final double getLockUntil() {
        return this.lockUntil;
    }

    public final FishingFeedback getFeedback() {
        return this.feedback;
    }

    public final double getFeedbackAt() {
        return this.feedbackAt;
    }

    public final List<FishingFlash> getFlashes() {
        return this.activeFlashes;
    }

    public final double getShakeUntil() {
        return this.shakeUntil;
    }

    public final boolean getWarning() {
        return this.warning;
    }

    public final FishingZone getYellow() {
        return new FishingZone(getGreen().getCenter(), this.config.getYellow(), getGreen().getBorn(), FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 8, null);
    }

    public final boolean isLocked() {
        return this.elapsed < this.lockUntil;
    }

    public final double getProgress() {
        return RangesKt.coerceIn(1.0d - (this.distance / this.config.getDistance()), (double) FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 1.0d);
    }

    public final int getAccuracyPercent() {
        int i = this.presses;
        if (i == 0) {
            return 0;
        }
        return MathKt.roundToInt((this.hits * 100.0d) / i);
    }

    public final long getElapsedMs() {
        return MathKt.roundToLong(this.elapsed * 1000.0d);
    }

    public final void begin(long j) {
        this.biteStartedAt = j;
        this.lastUpdateAt = j;
    }

    public final long biteLeftMs(long j) {
        if (this.phase == Phase.BITE) {
            return RangesKt.coerceAtLeast(5000 - (j - this.biteStartedAt), 0L);
        }
        return 0L;
    }

    public final boolean hook(long j) {
        update(j);
        if (this.phase != Phase.BITE) {
            return false;
        }
        this.phase = Phase.PLAYING;
        this.lastUpdateAt = j;
        return true;
    }

    public final void update(long j) {
        int i = WhenMappings.$EnumSwitchMapping$0[this.phase.ordinal()];
        if (i == 1) {
            if (j - this.biteStartedAt >= 5000) {
                finish(FishingOutcome.BITE);
            }
        } else if (i != 2) {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            this.lastUpdateAt = j;
            advance(RangesKt.coerceAtLeast(j - this.lastUpdateAt, 0L) / 1000.0d);
        }
    }

    public final void press(long j) {
        update(j);
        if (this.phase != Phase.PLAYING) {
            return;
        }
        press();
    }

    private final double range(double d, double d2) {
        return d + (this.random.nextDouble() * (d2 - d));
    }

    private final boolean contains(double d, FishingZone fishingZone) {
        return fishingZone != null && Math.abs(d - fishingZone.getCenter()) <= fishingZone.getWidth() / 2.0d;
    }

    private final boolean overlaps(FishingZone fishingZone, FishingZone fishingZone2) {
        return fishingZone2 != null && Math.abs(fishingZone.getCenter() - fishingZone2.getCenter()) < ((fishingZone.getWidth() + fishingZone2.getWidth()) / 2.0d) + 1.0d;
    }

    private final void showFeedback(FishingFeedback fishingFeedback) {
        this.feedback = fishingFeedback;
        double d = this.elapsed;
        this.feedbackAt = d;
        this.feedbackUntil = d + 1.0d;
    }

    private final void spawn() {
        List listOf;
        double green = this.config.getGreen() * (this.combo >= 3 ? 1.2d : 1.0d);
        double d = green / 2.0d;
        double amplitude = (this.config.getAmplitude() - d) - 4.0d;
        FishingZone fishingZone = this.blue;
        if (fishingZone != null) {
            double width = ((fishingZone.getWidth() + green) / 2.0d) + 1.0d;
            listOf = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(Double.valueOf(-amplitude), Double.valueOf(fishingZone.getCenter() - width)), TuplesKt.to(Double.valueOf(fishingZone.getCenter() + width), Double.valueOf(amplitude))});
        } else {
            listOf = CollectionsKt.listOf(TuplesKt.to(Double.valueOf(-amplitude), Double.valueOf(amplitude)));
        }
        List<Pair<Double, Double>> spawn$available = spawn$available(listOf, this, 35.0d);
        if (spawn$available.isEmpty()) {
            spawn$available = spawn$available(listOf, this, d + 3.0d);
        }
        List<Pair<Double, Double>> list = spawn$available;
        Pair<Double, Double> pair = list.isEmpty() ? TuplesKt.to(Double.valueOf(-amplitude), Double.valueOf(amplitude)) : list.get(this.random.nextInt(list.size()));
        double range = range(pair.component1().doubleValue(), pair.component2().doubleValue());
        this.green = new FishingZone(range, green, this.elapsed, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 8, null);
        this.red = null;
        double d2 = Math.cos(this.swingPhase) < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? -1.0d : 1.0d;
        double d3 = (range - this.angle) * d2;
        if (d3 > 50.0d && this.random.nextDouble() < this.config.getRed()) {
            double range2 = range(22.0d, (d3 - d) - 9.0d);
            double d4 = this.elapsed;
            FishingZone fishingZone2 = new FishingZone(this.angle + (d2 * range2), 16.0d, d4, d4 + 6.0d);
            if (!overlaps(fishingZone2, this.blue)) {
                this.red = fishingZone2;
            }
        }
        if (this.blue == null && this.random.nextDouble() < this.config.getBlue()) {
            int i = 0;
            while (true) {
                if (i >= 8) {
                    break;
                }
                double range3 = range(-amplitude, amplitude);
                double d5 = this.elapsed;
                FishingZone fishingZone3 = new FishingZone(range3, 14.0d, d5, d5 + 5.0d);
                if (!overlaps(fishingZone3, getGreen()) && !overlaps(fishingZone3, this.red)) {
                    this.blue = fishingZone3;
                    break;
                }
                i++;
            }
        }
        this.history.clear();
        this.early = null;
    }

    private static final List<Pair<Double, Double>> spawn$available(List<Pair<Double, Double>> list, FishingGame fishingGame, double d) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            double doubleValue = ((Number) pair.component1()).doubleValue();
            double doubleValue2 = ((Number) pair.component2()).doubleValue();
            CollectionsKt.addAll(arrayList, CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(Double.valueOf(doubleValue), Double.valueOf(Math.min(doubleValue2, fishingGame.angle - d))), TuplesKt.to(Double.valueOf(Math.max(doubleValue, fishingGame.angle + d)), Double.valueOf(doubleValue2))}));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            Pair pair2 = (Pair) obj;
            if (((Number) pair2.component1()).doubleValue() <= ((Number) pair2.component2()).doubleValue()) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    private final void settle() {
        FishingOutcome fishingOutcome;
        this.distance = RangesKt.coerceIn(this.distance, (double) FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 10.0d + this.config.getDistance());
        double coerceIn = RangesKt.coerceIn(this.tension, (double) FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 100.0d);
        this.tension = coerceIn;
        if (this.distance == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            fishingOutcome = FishingOutcome.WIN;
        } else if (coerceIn == 100.0d) {
            fishingOutcome = FishingOutcome.LINE;
        } else {
            fishingOutcome = this.time <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? FishingOutcome.ESCAPE : null;
        }
        if (fishingOutcome != null) {
            finish(fishingOutcome);
        }
    }

    private final void finish(FishingOutcome fishingOutcome) {
        if (this.phase == Phase.FINISHED) {
            return;
        }
        this.phase = Phase.FINISHED;
        this.outcome = fishingOutcome;
        this.shakeUntil = this.elapsed;
    }

    private final void breakCombo() {
        this.combo = 0;
        getGreen().setWidth$fishing_game(this.config.getGreen());
        this.lockUntil = this.elapsed + 0.4d;
        settle();
    }

    private final void miss() {
        this.shakeUntil = this.elapsed + 0.12d;
        this.tension += this.config.getMiss();
        this.distance += 2.0d;
        showFeedback(FishingFeedback.Miss.INSTANCE);
        this.playSound.invoke(FishingSound.MISS);
        breakCombo();
    }

    private final void hitGreen(boolean z) {
        this.activeFlashes.add(new FishingFlash(getGreen().getCenter(), z ? FishingColor.YELLOW : FishingColor.GREEN, this.elapsed));
        double pull = this.config.getPull() * (z ? 2.0d : 1.0d);
        this.distance -= pull;
        this.hits++;
        this.combo++;
        this.playSound.invoke(FishingSound.REEL);
        if (z) {
            this.perfectHits++;
            this.tension -= 10.0d;
            this.playSound.invoke(FishingSound.PERFECT);
        }
        showFeedback(new FishingFeedback.Reel(pull, z));
        settle();
        if (this.outcome == null) {
            spawn();
        }
    }

    private final void press() {
        if (this.outcome == null && this.elapsed >= this.lockUntil && this.early == null) {
            this.presses++;
            FishingZone fishingZone = this.red;
            FishingZone fishingZone2 = this.blue;
            if (contains(this.angle, fishingZone)) {
                this.shakeUntil = this.elapsed + 0.3d;
                this.red = null;
                this.tension += 30.0d;
                showFeedback(new FishingFeedback.RedHit(30));
                this.playSound.invoke(FishingSound.RED_HIT);
                breakCombo();
            } else if (fishingZone2 != null && contains(this.angle, fishingZone2)) {
                this.activeFlashes.add(new FishingFlash(fishingZone2.getCenter(), FishingColor.BLUE, this.elapsed));
                this.blue = null;
                this.tension -= 25.0d;
                this.time += 1.5d;
                showFeedback(new FishingFeedback.Friction(25));
                this.playSound.invoke(FishingSound.BLUE_HIT);
                settle();
            } else if (press$lateHit(this, getGreen(), this.grace.getLate())) {
                hitGreen(press$lateHit(this, getYellow(), this.grace.getCore()));
            } else {
                this.early = new Early(this.elapsed);
            }
        }
    }

    private static final boolean press$lateHit(FishingGame fishingGame, FishingZone fishingZone, double d) {
        if (fishingGame.contains(fishingGame.angle, fishingZone)) {
            return true;
        }
        ArrayDeque<Sample> arrayDeque = fishingGame.history;
        if ((arrayDeque instanceof Collection) && arrayDeque.isEmpty()) {
            return false;
        }
        for (Sample sample : arrayDeque) {
            if (fishingGame.elapsed - sample.getTime() <= d && fishingGame.contains(sample.getAngle(), fishingZone)) {
                return true;
            }
        }
        return false;
    }

    private final void resolveEarly() {
        Early early = this.early;
        if (early == null) {
            return;
        }
        double time = this.elapsed - early.getTime();
        if (time <= this.grace.getEarly() && contains(this.angle, getYellow())) {
            this.early = null;
            hitGreen(true);
            return;
        }
        if (time <= this.grace.getEarly() && contains(this.angle, getGreen())) {
            early.setGreen(true);
        }
        if (time > this.grace.getEarly()) {
            this.early = null;
            if (early.getGreen()) {
                hitGreen(false);
            } else {
                miss();
            }
        }
    }

    private final void step(double d) {
        if (this.outcome != null) {
            return;
        }
        this.elapsed += d;
        CollectionsKt.removeAll((List) this.activeFlashes, new Function1() {
            @Override
            public final Object invoke(Object obj) {
                return Boolean.valueOf(FishingGame.step$lambda$0(FishingGame.this, (FishingFlash) obj));
            }
        });
        this.time = Math.max((double) FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, this.time - d);
        this.tension -= this.config.getDecay() * d;
        double d2 = this.nextJerk - d;
        this.nextJerk = d2;
        if (d2 <= 0.7d && !this.warning) {
            this.warning = true;
            this.playSound.invoke(FishingSound.JERK_WARNING);
        }
        if (this.nextJerk <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            this.shakeUntil = this.elapsed + 0.35d;
            this.warning = false;
            this.nextJerk = range(this.config.getJerkIntervalMin(), this.config.getJerkIntervalMax());
            this.distance += this.config.getJerkDistance();
            this.tension += this.config.getJerkTension();
            this.surge = 0.8d;
            showFeedback(new FishingFeedback.Jerk(this.config.getJerkDistance()));
            this.playSound.invoke(FishingSound.JERK);
        }
        double d3 = this.nextSurge - d;
        this.nextSurge = d3;
        if (d3 <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            this.nextSurge = range(2.0d, 4.5d);
            if (this.random.nextDouble() < this.config.getSurge()) {
                this.surge = Math.max(this.surge, 0.6d);
            }
        }
        double d4 = this.speed;
        this.speed = d4 + (((this.surge > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1.7d : 1.0d) - d4) * Math.min(1.0d, 6.0d * d));
        this.surge -= d;
        this.swingPhase += (6.283185307179586d / this.config.getPeriod()) * this.speed * d;
        this.angle = RangesKt.coerceIn((this.config.getAmplitude() * Math.sin(this.swingPhase)) + (this.config.getDrift() * Math.sin(this.elapsed * 0.55d)), -88.0d, 88.0d);
        this.history.addLast(new Sample(this.elapsed, this.angle));
        while (!this.history.isEmpty() && this.elapsed - this.history.first().getTime() > this.historySeconds) {
            this.history.removeFirst();
        }
        if (this.early != null) {
            resolveEarly();
            if (this.outcome != null) {
                return;
            }
        }
        FishingZone fishingZone = this.red;
        if (fishingZone != null) {
            if (contains(this.angle, fishingZone)) {
                fishingZone.setEntered$fishing_game(true);
            } else if (fishingZone.getEntered()) {
                this.red = null;
                showFeedback(FishingFeedback.Skipped.INSTANCE);
            } else if (this.elapsed >= fishingZone.getExpires()) {
                this.red = null;
            }
        }
        FishingZone fishingZone2 = this.blue;
        if (fishingZone2 != null && this.elapsed >= fishingZone2.getExpires()) {
            this.blue = null;
        }
        if (this.feedback != null && this.elapsed >= this.feedbackUntil) {
            this.feedback = null;
        }
        settle();
    }

    static final boolean step$lambda$0(FishingGame fishingGame, FishingFlash it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return fishingGame.elapsed - it.getStarted() >= 0.4d;
    }

    private final void advance(double d) {
        while (d > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && this.outcome == null) {
            double min = Math.min(d, 0.008333333333333333d);
            step(min);
            d -= min;
        }
    }
}

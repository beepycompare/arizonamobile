package com.arizonagames.feature.minigames.fishcutting.model;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.adjust.sdk.Constants;
import com.arizonagames.feature.minigames.ashinspection.AshInspectionProtocol;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.random.Random;
@Metadata(d1 = {"\u0000Î\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0013\n\u0002\b\u0003\b\u0000\u0018\u0000 y2\u00020\u0001:\u0001yB/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010^\u001a\u00020_2\u0006\u0010`\u001a\u000201J0\u0010a\u001a\u00020_2\u0006\u0010b\u001a\u00020c2\b\b\u0002\u0010d\u001a\u00020'2\n\b\u0002\u0010e\u001a\u0004\u0018\u00010f2\n\b\u0002\u0010g\u001a\u0004\u0018\u00010hJ\u000e\u0010i\u001a\u00020_2\u0006\u0010j\u001a\u00020\u001fJ\u0006\u0010k\u001a\u00020_J\u0006\u0010l\u001a\u00020_J\u000e\u0010m\u001a\u00020_2\u0006\u0010\u0016\u001a\u00020\u001fJ\u000e\u0010n\u001a\u00020_2\u0006\u0010o\u001a\u00020fJ$\u0010p\u001a\b\u0012\u0004\u0012\u00020q0B2\u0006\u0010r\u001a\u00020f2\u0006\u0010s\u001a\u00020f2\u0006\u0010j\u001a\u00020\u001fJ\u0006\u0010t\u001a\u00020_J\u0006\u0010u\u001a\u00020\u001fJ\u0006\u0010v\u001a\u00020wJ\b\u0010x\u001a\u00020_H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0017@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001e\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u001b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u001e\u0010 \u001a\u00020\u001f2\u0006\u0010\u0016\u001a\u00020\u001f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u001e\u0010#\u001a\u00020\u001f2\u0006\u0010\u0016\u001a\u00020\u001f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\"R\u001e\u0010%\u001a\u00020\u001f2\u0006\u0010\u0016\u001a\u00020\u001f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\"R\u001e\u0010(\u001a\u00020'2\u0006\u0010\u0016\u001a\u00020'@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u001e\u0010+\u001a\u00020'2\u0006\u0010\u0016\u001a\u00020'@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b,\u0010*R\u001e\u0010-\u001a\u00020'2\u0006\u0010\u0016\u001a\u00020'@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b.\u0010*R\u001e\u0010/\u001a\u00020\u001f2\u0006\u0010\u0016\u001a\u00020\u001f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\"R\"\u00102\u001a\u0004\u0018\u0001012\b\u0010\u0016\u001a\u0004\u0018\u000101@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u001e\u00105\u001a\u00020\u001f2\u0006\u0010\u0016\u001a\u00020\u001f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b6\u0010\"R\u001e\u00107\u001a\u00020\u001f2\u0006\u0010\u0016\u001a\u00020\u001f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b8\u0010\"R\"\u0010:\u001a\u0004\u0018\u0001092\b\u0010\u0016\u001a\u0004\u0018\u000109@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<R\"\u0010>\u001a\u0004\u0018\u00010=2\b\u0010\u0016\u001a\u0004\u0018\u00010=@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b?\u0010@R\u0017\u0010A\u001a\b\u0012\u0004\u0012\u00020C0B8F¢\u0006\u0006\u001a\u0004\bD\u0010ER\u001e\u0010G\u001a\u00020F2\u0006\u0010\u0016\u001a\u00020F@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bH\u0010IR\u0013\u0010J\u001a\u0004\u0018\u00010K8F¢\u0006\u0006\u001a\u0004\bL\u0010MR\u0013\u0010N\u001a\u0004\u0018\u00010O8F¢\u0006\u0006\u001a\u0004\bP\u0010QR\u0013\u0010R\u001a\u0004\u0018\u00010S8F¢\u0006\u0006\u001a\u0004\bT\u0010UR\u0011\u0010V\u001a\u00020'8F¢\u0006\u0006\u001a\u0004\bW\u0010*R\u001e\u0010X\u001a\u0012\u0012\u0004\u0012\u00020C0Yj\b\u0012\u0004\u0012\u00020C`ZX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010[\u001a\u00020\\X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u00020\\X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006z"}, d2 = {"Lcom/arizonagames/feature/minigames/fishcutting/model/FishCuttingSession;", "", "fishKey", "", "roe", "Lcom/arizonagames/feature/minigames/fishcutting/model/FishRoe;", Constants.REFERRER_API_META, "Lcom/arizonagames/feature/minigames/fishcutting/model/FishMeta;", "settings", "Lcom/arizonagames/feature/minigames/fishcutting/model/DifficultySettings;", "random", "Lkotlin/random/Random;", "<init>", "(Ljava/lang/String;Lcom/arizonagames/feature/minigames/fishcutting/model/FishRoe;Lcom/arizonagames/feature/minigames/fishcutting/model/FishMeta;Lcom/arizonagames/feature/minigames/fishcutting/model/DifficultySettings;Lkotlin/random/Random;)V", "getFishKey", "()Ljava/lang/String;", "getRoe", "()Lcom/arizonagames/feature/minigames/fishcutting/model/FishRoe;", "getMeta", "()Lcom/arizonagames/feature/minigames/fishcutting/model/FishMeta;", "getSettings", "()Lcom/arizonagames/feature/minigames/fishcutting/model/DifficultySettings;", "value", "Lcom/arizonagames/feature/minigames/fishcutting/model/GamePhase;", TypedValues.CycleType.S_WAVE_PHASE, "getPhase", "()Lcom/arizonagames/feature/minigames/fishcutting/model/GamePhase;", "Lcom/arizonagames/feature/minigames/fishcutting/model/FishStage;", "stage", "getStage", "()Lcom/arizonagames/feature/minigames/fishcutting/model/FishStage;", "", "freshness", "getFreshness", "()D", "quality", "getQuality", "elapsed", "getElapsed", "", AshInspectionProtocol.REASON_ERRORS, "getErrors", "()I", "linesCut", "getLinesCut", "filmsCut", "getFilmsCut", "bellyProgress", "getBellyProgress", "Lcom/arizonagames/feature/minigames/fishcutting/model/FailureReason;", "failureReason", "getFailureReason", "()Lcom/arizonagames/feature/minigames/fishcutting/model/FailureReason;", "phaseTime", "getPhaseTime", "boardTime", "getBoardTime", "Lcom/arizonagames/feature/minigames/fishcutting/model/CuttingEffect;", "effect", "getEffect", "()Lcom/arizonagames/feature/minigames/fishcutting/model/CuttingEffect;", "Lcom/arizonagames/feature/minigames/fishcutting/model/CuttingFeedback;", "feedback", "getFeedback", "()Lcom/arizonagames/feature/minigames/fishcutting/model/CuttingFeedback;", "trail", "", "Lcom/arizonagames/feature/minigames/fishcutting/model/TrailPoint;", "getTrail", "()Ljava/util/List;", "Lcom/arizonagames/feature/minigames/fishcutting/model/FishScene;", "scene", "getScene", "()Lcom/arizonagames/feature/minigames/fishcutting/model/FishScene;", TtmlNode.TAG_HEAD, "Lcom/arizonagames/feature/minigames/fishcutting/model/HeadStage;", "getHead", "()Lcom/arizonagames/feature/minigames/fishcutting/model/HeadStage;", "belly", "Lcom/arizonagames/feature/minigames/fishcutting/model/BellyStage;", "getBelly", "()Lcom/arizonagames/feature/minigames/fishcutting/model/BellyStage;", "roeStage", "Lcom/arizonagames/feature/minigames/fishcutting/model/RoeStage;", "getRoeStage", "()Lcom/arizonagames/feature/minigames/fishcutting/model/RoeStage;", "slashes", "getSlashes", "trailPoints", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "penalizer", "Lcom/arizonagames/feature/minigames/fishcutting/model/Penalize;", "ignorePenalty", AshInspectionProtocol.RESULT_FAIL, "", "reason", "penalize", "type", "Lcom/arizonagames/feature/minigames/fishcutting/model/PenaltyType;", "amount", "position", "Lcom/arizonagames/feature/minigames/fishcutting/model/BoardPoint;", "obstacle", "Lcom/arizonagames/feature/minigames/fishcutting/model/ObstacleType;", "advance", "seconds", "nextStage", TtmlNode.START, "setBellyProgress", "pointerDown", "point", "pointerMove", "Lcom/arizonagames/feature/minigames/fishcutting/model/CutEvent;", "from", TtmlNode.END, "pointerUp", "roeProgress", "stageProgress", "", "dropOldTrail", "Companion", "fish-cutting"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class FishCuttingSession {
    public static final Companion Companion = new Companion(null);
    public static final double TRAIL_SECONDS = 0.14d;
    private double bellyProgress;
    private double boardTime;
    private CuttingEffect effect;
    private double elapsed;
    private int errors;
    private FailureReason failureReason;
    private CuttingFeedback feedback;
    private int filmsCut;
    private final String fishKey;
    private double freshness;
    private final Penalize ignorePenalty;
    private int linesCut;
    private final FishMeta meta;
    private final Penalize penalizer;
    private GamePhase phase;
    private double phaseTime;
    private double quality;
    private final Random random;
    private final FishRoe roe;
    private FishScene scene;
    private final DifficultySettings settings;
    private FishStage stage;
    private final ArrayList<TrailPoint> trailPoints;

    public FishCuttingSession(String fishKey, FishRoe roe, FishMeta meta, DifficultySettings settings, Random random) {
        Intrinsics.checkNotNullParameter(fishKey, "fishKey");
        Intrinsics.checkNotNullParameter(roe, "roe");
        Intrinsics.checkNotNullParameter(meta, "meta");
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(random, "random");
        this.fishKey = fishKey;
        this.roe = roe;
        this.meta = meta;
        this.settings = settings;
        this.random = random;
        this.phase = GamePhase.START;
        this.stage = FishStage.HEAD;
        this.freshness = settings.getFreshness();
        this.quality = 100.0d;
        this.scene = new HeadStage(settings, meta, random);
        this.trailPoints = new ArrayList<>();
        this.penalizer = new FishCuttingSession$penalizer$1(this);
        this.ignorePenalty = new Penalize() {
            @Override
            public final void invoke(PenaltyType penaltyType, int i, BoardPoint boardPoint, ObstacleType obstacleType) {
                Intrinsics.checkNotNullParameter(penaltyType, "<unused var>");
            }
        };
    }

    public final String getFishKey() {
        return this.fishKey;
    }

    public final FishRoe getRoe() {
        return this.roe;
    }

    public final FishMeta getMeta() {
        return this.meta;
    }

    public final DifficultySettings getSettings() {
        return this.settings;
    }

    public final GamePhase getPhase() {
        return this.phase;
    }

    public final FishStage getStage() {
        return this.stage;
    }

    public final double getFreshness() {
        return this.freshness;
    }

    public final double getQuality() {
        return this.quality;
    }

    public final double getElapsed() {
        return this.elapsed;
    }

    public final int getErrors() {
        return this.errors;
    }

    public final int getLinesCut() {
        return this.linesCut;
    }

    public final int getFilmsCut() {
        return this.filmsCut;
    }

    public final double getBellyProgress() {
        return this.bellyProgress;
    }

    public final FailureReason getFailureReason() {
        return this.failureReason;
    }

    public final double getPhaseTime() {
        return this.phaseTime;
    }

    public final double getBoardTime() {
        return this.boardTime;
    }

    public final CuttingEffect getEffect() {
        return this.effect;
    }

    public final CuttingFeedback getFeedback() {
        return this.feedback;
    }

    public final List<TrailPoint> getTrail() {
        return this.trailPoints;
    }

    public final FishScene getScene() {
        return this.scene;
    }

    public final HeadStage getHead() {
        FishScene fishScene = this.scene;
        if (fishScene instanceof HeadStage) {
            return (HeadStage) fishScene;
        }
        return null;
    }

    public final BellyStage getBelly() {
        FishScene fishScene = this.scene;
        if (fishScene instanceof BellyStage) {
            return (BellyStage) fishScene;
        }
        return null;
    }

    public final RoeStage getRoeStage() {
        FishScene fishScene = this.scene;
        if (fishScene instanceof RoeStage) {
            return (RoeStage) fishScene;
        }
        return null;
    }

    public final int getSlashes() {
        return this.linesCut + this.filmsCut;
    }

    public final void fail(FailureReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.failureReason = reason;
        this.phase = GamePhase.FAILURE;
    }

    public static void penalize$default(FishCuttingSession fishCuttingSession, PenaltyType penaltyType, int i, BoardPoint boardPoint, ObstacleType obstacleType, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = penaltyType.getAmount();
        }
        if ((i2 & 4) != 0) {
            boardPoint = null;
        }
        if ((i2 & 8) != 0) {
            obstacleType = null;
        }
        fishCuttingSession.penalize(penaltyType, i, boardPoint, obstacleType);
    }

    public final void penalize(PenaltyType type, int i, BoardPoint boardPoint, ObstacleType obstacleType) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (this.phase != GamePhase.PLAYING || i <= 0) {
            return;
        }
        this.quality = Math.max((double) FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, this.quality - i);
        this.errors++;
        this.effect = new CuttingEffect(type, i, boardPoint, obstacleType, this.boardTime);
        if (this.quality == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            fail(FailureReason.QUALITY);
        }
    }

    public final void advance(double d) {
        HeadStage head;
        if (Math.abs(d) > Double.MAX_VALUE || d <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            return;
        }
        if (this.phase == GamePhase.BANNER || this.phase == GamePhase.TRANSITION || this.phase == GamePhase.POURING || this.phase == GamePhase.EMPTY) {
            this.elapsed += d;
        }
        if (this.phase == GamePhase.BANNER) {
            double d2 = this.phaseTime - d;
            this.phaseTime = d2;
            if (d2 <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                double d3 = -d2;
                this.phase = GamePhase.PLAYING;
                this.phaseTime = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                if (d3 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    this.elapsed -= d3;
                    advance(d3);
                }
            }
        } else if (this.phase == GamePhase.POURING || this.phase == GamePhase.EMPTY) {
            double d4 = this.phaseTime - d;
            this.phaseTime = d4;
            if (d4 <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                this.phase = GamePhase.SUCCESS;
                this.phaseTime = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            }
        } else if (this.phase == GamePhase.TRANSITION) {
            this.phaseTime -= d;
            this.boardTime += d;
            dropOldTrail();
            if (this.stage == FishStage.HEAD && (head = getHead()) != null) {
                head.update(d, this.ignorePenalty);
            }
            if (this.phaseTime <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && this.stage == FishStage.BELLY && this.roe == FishRoe.NONE) {
                this.phase = GamePhase.EMPTY;
                this.phaseTime = 1.6d;
            } else if (this.phaseTime <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                if (this.stage == FishStage.HEAD) {
                    this.stage = FishStage.BELLY;
                    this.scene = new BellyStage(this.settings, this.meta, this.random);
                } else {
                    this.stage = FishStage.ROE;
                    this.scene = new RoeStage(this.settings, this.meta, this.random);
                }
                this.phase = GamePhase.BANNER;
                this.phaseTime = 1.0d;
            }
        } else if (this.phase == GamePhase.PLAYING) {
            double max = Math.max((double) FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, d - this.freshness);
            this.elapsed += d;
            this.freshness = Math.max((double) FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, this.freshness - d);
            this.boardTime += d;
            dropOldTrail();
            if (max > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                double max2 = Math.max((double) FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, this.quality - (6.0d * max));
                this.quality = max2;
                if (max2 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    fail(FailureReason.FRESHNESS);
                    return;
                }
            }
            HeadStage head2 = getHead();
            RoeStage roeStage = getRoeStage();
            if (head2 != null) {
                head2.update(d, this.penalizer);
                TossedFish fish = head2.getFish();
                if (fish != null) {
                    List<CutLine> lines = fish.getLines();
                    if (!(lines instanceof Collection) || !lines.isEmpty()) {
                        for (CutLine cutLine : lines) {
                            if (!cutLine.getCut()) {
                                return;
                            }
                        }
                    }
                    this.linesCut = this.settings.getLines();
                    this.phase = GamePhase.TRANSITION;
                    this.phaseTime = 0.9d;
                }
            } else if (roeStage != null && roeStage.update(d, this.penalizer)) {
                this.phase = GamePhase.POURING;
                this.phaseTime = 1.6d;
            }
        }
    }

    public final void nextStage() {
        FishCuttingSession fishCuttingSession;
        if (this.phase != GamePhase.PLAYING || this.stage == FishStage.ROE) {
            return;
        }
        if (this.stage != FishStage.HEAD || this.linesCut >= this.settings.getLines()) {
            if (this.stage != FishStage.BELLY || this.bellyProgress >= 1.0d) {
                BellyStage belly = getBelly();
                if (this.stage != FishStage.BELLY || belly == null) {
                    fishCuttingSession = this;
                } else {
                    double accuracy = belly.getAccuracy();
                    BoardPoint boardPoint = new BoardPoint(579.5d, 168.0d);
                    this.feedback = new CuttingFeedback(FeedbackType.ACCURACY, MathKt.roundToInt(100.0d * accuracy), boardPoint, this.boardTime);
                    fishCuttingSession = this;
                    penalize$default(fishCuttingSession, PenaltyType.CROOKED_BELLY, MathKt.roundToInt((1.0d - accuracy) * PenaltyType.CROOKED_BELLY.getAmount()), boardPoint, null, 8, null);
                    if (fishCuttingSession.phase != GamePhase.PLAYING) {
                        return;
                    }
                }
                fishCuttingSession.phase = GamePhase.TRANSITION;
                fishCuttingSession.phaseTime = 0.9d;
            }
        }
    }

    public final void start() {
        if (this.phase == GamePhase.START) {
            this.phase = GamePhase.BANNER;
            this.phaseTime = 1.0d;
        }
    }

    public final void setBellyProgress(double d) {
        if (this.phase == GamePhase.PLAYING && this.stage == FishStage.BELLY && Math.abs(d) <= Double.MAX_VALUE) {
            this.bellyProgress = Math.max(this.bellyProgress, Math.min(1.0d, d));
        }
    }

    public final void pointerDown(BoardPoint point) {
        Intrinsics.checkNotNullParameter(point, "point");
        if (this.phase != GamePhase.PLAYING) {
            return;
        }
        FishScene fishScene = this.scene;
        if (fishScene instanceof HeadStage) {
            ((HeadStage) fishScene).beginSwipe();
        } else if (fishScene instanceof BellyStage) {
            ((BellyStage) fishScene).begin(point, this.boardTime);
        } else if (!(fishScene instanceof RoeStage)) {
            throw new NoWhenBranchMatchedException();
        } else {
            ((RoeStage) fishScene).grab(point);
        }
        this.trailPoints.clear();
        this.trailPoints.add(new TrailPoint(point.getX(), point.getY(), this.boardTime));
    }

    public final List<CutEvent> pointerMove(BoardPoint from, BoardPoint end, double d) {
        Object obj;
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(end, "end");
        if (this.phase != GamePhase.PLAYING || d <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            return CollectionsKt.emptyList();
        }
        double hypot = Math.hypot(end.getX() - from.getX(), end.getY() - from.getY()) / d;
        this.trailPoints.add(new TrailPoint(end.getX(), end.getY(), this.boardTime));
        FishScene fishScene = this.scene;
        if (fishScene instanceof HeadStage) {
            if (hypot > 300.0d) {
                List<CutEvent> slash = ((HeadStage) fishScene).slash(from, end, this.penalizer);
                Iterator<T> it = slash.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (((CutEvent) obj).getType() == CutEventType.PERFECT) {
                        break;
                    }
                }
                CutEvent cutEvent = (CutEvent) obj;
                if (cutEvent != null) {
                    this.feedback = new CuttingFeedback(FeedbackType.PERFECT, 0, cutEvent.getPosition(), this.boardTime);
                }
                return slash;
            }
        } else if (fishScene instanceof BellyStage) {
            BellyStage bellyStage = (BellyStage) fishScene;
            if (bellyStage.move(from, end, this.boardTime, this.penalizer)) {
                this.feedback = new CuttingFeedback(FeedbackType.CROOKED, 0, end, this.boardTime);
            }
            setBellyProgress(bellyStage.getProgress());
            if (this.bellyProgress >= 1.0d) {
                nextStage();
            }
        } else if (!(fishScene instanceof RoeStage)) {
            throw new NoWhenBranchMatchedException();
        } else {
            RoeStage roeStage = (RoeStage) fishScene;
            if (roeStage.getSac().getGrabbed()) {
                roeStage.move(end);
            } else if (hypot > 300.0d) {
                boolean slash2 = roeStage.slash(from, end, this.penalizer, this.boardTime);
                List<RoeFilm> films = roeStage.getFilms();
                int i = 0;
                if (!(films instanceof Collection) || !films.isEmpty()) {
                    for (RoeFilm roeFilm : films) {
                        if (roeFilm.getCut() && (i = i + 1) < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                }
                this.filmsCut = i;
                return slash2 ? CollectionsKt.listOf(new CutEvent(CutEventType.FILM, end)) : CollectionsKt.emptyList();
            }
        }
        return CollectionsKt.emptyList();
    }

    public final void pointerUp() {
        if (this.phase != GamePhase.PLAYING) {
            return;
        }
        FishScene fishScene = this.scene;
        if (fishScene instanceof HeadStage) {
            ((HeadStage) fishScene).endSwipe(this.penalizer);
        } else if (fishScene instanceof BellyStage) {
            ((BellyStage) fishScene).end();
        } else if (!(fishScene instanceof RoeStage)) {
            throw new NoWhenBranchMatchedException();
        } else {
            ((RoeStage) fishScene).release();
        }
    }

    public final double roeProgress() {
        RoeStage roeStage = getRoeStage();
        if (this.stage != FishStage.ROE || roeStage == null) {
            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }
        if (this.phase == GamePhase.POURING || this.phase == GamePhase.SUCCESS) {
            return 1.0d;
        }
        double films = (this.filmsCut / this.settings.getFilms()) * 0.4d;
        if (this.filmsCut < this.settings.getFilms()) {
            return films;
        }
        RoeSac sac = roeStage.getSac();
        RoeJar jar = roeStage.getJar();
        double hypot = Math.hypot(jar.getX() - sac.getHomeX(), jar.getY() - sac.getHomeY());
        return films + (CutGeometry.INSTANCE.clamp(1.0d - (Math.hypot(jar.getX() - sac.getX(), jar.getY() - sac.getY()) / hypot), FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 1.0d) * 0.6d);
    }

    public final double[] stageProgress() {
        int i;
        double lines;
        TossedFish fish;
        List<CutLine> lines2;
        if (this.stage.getNumber() > 1) {
            lines = 1.0d;
        } else {
            HeadStage head = getHead();
            if (head != null && (fish = head.getFish()) != null && (lines2 = fish.getLines()) != null) {
                List<CutLine> list = lines2;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    i = 0;
                    for (CutLine cutLine : list) {
                        if (cutLine.getCut() && (i = i + 1) < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                    lines = i / this.settings.getLines();
                }
            }
            i = 0;
            lines = i / this.settings.getLines();
        }
        return new double[]{lines, this.stage.getNumber() <= 2 ? this.bellyProgress : 1.0d, roeProgress()};
    }

    private final void dropOldTrail() {
        CollectionsKt.removeAll((List) this.trailPoints, new Function1() {
            @Override
            public final Object invoke(Object obj) {
                return Boolean.valueOf(FishCuttingSession.dropOldTrail$lambda$0(FishCuttingSession.this, (TrailPoint) obj));
            }
        });
    }

    static final boolean dropOldTrail$lambda$0(FishCuttingSession fishCuttingSession, TrailPoint it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return fishCuttingSession.boardTime - it.getTime() >= 0.14d;
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/arizonagames/feature/minigames/fishcutting/model/FishCuttingSession$Companion;", "", "<init>", "()V", "TRAIL_SECONDS", "", "fish-cutting"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

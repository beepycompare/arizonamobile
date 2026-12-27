package com.arizonagames.feature.minigames.fishcutting.model;

import androidx.media3.extractor.text.ttml.TtmlNode;
import com.adjust.sdk.Constants;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.random.Random;
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 /2\u00020\u0001:\u0002./B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010!\u001a\u00020\"H\u0002J\u0016\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u001d2\u0006\u0010%\u001a\u00020&J\u0006\u0010'\u001a\u00020\"J$\u0010(\u001a\b\u0012\u0004\u0012\u00020)0\u000f2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020+2\u0006\u0010%\u001a\u00020&J\u000e\u0010-\u001a\u00020\"2\u0006\u0010%\u001a\u00020&R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u000b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR*\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u000f8F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0013R\u001e\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u00150\u0018j\b\u0012\u0004\u0012\u00020\u0015`\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/arizonagames/feature/minigames/fishcutting/model/HeadStage;", "Lcom/arizonagames/feature/minigames/fishcutting/model/FishScene;", "settings", "Lcom/arizonagames/feature/minigames/fishcutting/model/DifficultySettings;", Constants.REFERRER_API_META, "Lcom/arizonagames/feature/minigames/fishcutting/model/FishMeta;", "random", "Lkotlin/random/Random;", "<init>", "(Lcom/arizonagames/feature/minigames/fishcutting/model/DifficultySettings;Lcom/arizonagames/feature/minigames/fishcutting/model/FishMeta;Lkotlin/random/Random;)V", "value", "Lcom/arizonagames/feature/minigames/fishcutting/model/TossedFish;", "fish", "getFish", "()Lcom/arizonagames/feature/minigames/fishcutting/model/TossedFish;", "", "Lcom/arizonagames/feature/minigames/fishcutting/model/Obstacle;", "obstacles", "getObstacles", "()Ljava/util/List;", "pieces", "Lcom/arizonagames/feature/minigames/fishcutting/model/FishPiece;", "getPieces", "piecesList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "retainedLines", "Lcom/arizonagames/feature/minigames/fishcutting/model/CutLine;", "nextToss", "", "slowMotion", "swipe", "Lcom/arizonagames/feature/minigames/fishcutting/model/HeadStage$Swipe;", "toss", "", "update", "seconds", "penalize", "Lcom/arizonagames/feature/minigames/fishcutting/model/Penalize;", "beginSwipe", "slash", "Lcom/arizonagames/feature/minigames/fishcutting/model/CutEvent;", TtmlNode.START, "Lcom/arizonagames/feature/minigames/fishcutting/model/BoardPoint;", TtmlNode.END, "endSwipe", "Swipe", "Companion", "fish-cutting"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class HeadStage implements FishScene {
    public static final double GILL = 0.29d;
    public static final double OBSTACLE_RADIUS = 34.0d;
    public static final double TAIL = -0.36d;
    private static final double TAU = 6.283185307179586d;
    private TossedFish fish;
    private final FishMeta meta;
    private double nextToss;
    private List<Obstacle> obstacles;
    private final ArrayList<FishPiece> piecesList;
    private final Random random;
    private List<CutLine> retainedLines;
    private final DifficultySettings settings;
    private double slowMotion;
    private Swipe swipe;
    public static final Companion Companion = new Companion(null);
    private static final double[] CUT_OFFSETS = {FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, -13.0d, 13.0d, -26.0d, 26.0d};

    public HeadStage(DifficultySettings settings, FishMeta meta, Random random) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(meta, "meta");
        Intrinsics.checkNotNullParameter(random, "random");
        this.settings = settings;
        this.meta = meta;
        this.random = random;
        this.obstacles = CollectionsKt.emptyList();
        this.piecesList = new ArrayList<>();
        this.slowMotion = 1.0d;
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u0001B'\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/arizonagames/feature/minigames/fishcutting/model/HeadStage$Swipe;", "", "hitFish", "", "cut", "position", "Lcom/arizonagames/feature/minigames/fishcutting/model/BoardPoint;", "<init>", "(ZZLcom/arizonagames/feature/minigames/fishcutting/model/BoardPoint;)V", "getHitFish", "()Z", "setHitFish", "(Z)V", "getCut", "setCut", "getPosition", "()Lcom/arizonagames/feature/minigames/fishcutting/model/BoardPoint;", "setPosition", "(Lcom/arizonagames/feature/minigames/fishcutting/model/BoardPoint;)V", "fish-cutting"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Swipe {
        private boolean cut;
        private boolean hitFish;
        private BoardPoint position;

        public Swipe() {
            this(false, false, null, 7, null);
        }

        public Swipe(boolean z, boolean z2, BoardPoint boardPoint) {
            this.hitFish = z;
            this.cut = z2;
            this.position = boardPoint;
        }

        public Swipe(boolean z, boolean z2, BoardPoint boardPoint, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? null : boardPoint);
        }

        public final boolean getCut() {
            return this.cut;
        }

        public final boolean getHitFish() {
            return this.hitFish;
        }

        public final BoardPoint getPosition() {
            return this.position;
        }

        public final void setCut(boolean z) {
            this.cut = z;
        }

        public final void setHitFish(boolean z) {
            this.hitFish = z;
        }

        public final void setPosition(BoardPoint boardPoint) {
            this.position = boardPoint;
        }
    }

    public final TossedFish getFish() {
        return this.fish;
    }

    public final List<Obstacle> getObstacles() {
        return this.obstacles;
    }

    public final List<FishPiece> getPieces() {
        return this.piecesList;
    }

    private final void toss() {
        double nextDouble = ((this.random.nextDouble() * 0.4d) + 0.3d) * 1159.0d;
        double d = -Math.sqrt((676.8272d - (((this.random.nextDouble() * 0.08d) + 0.24d) * 560.0d)) * 2.0d * this.settings.getGravity());
        double gravity = ((-2.0d) * d) / this.settings.getGravity();
        double nextDouble2 = ((this.random.nextDouble() * 0.5d) + 0.6d) * ((579.5d - nextDouble) / gravity);
        List<CutLine> list = this.retainedLines;
        if (list == null) {
            List createListBuilder = CollectionsKt.createListBuilder();
            createListBuilder.add(new CutLine(141.16619999999998d, false, 2, null));
            if (this.settings.getLines() > 1) {
                createListBuilder.add(new CutLine(-175.24079999999998d, false, 2, null));
            }
            list = CollectionsKt.build(createListBuilder);
        }
        this.fish = new TossedFish(nextDouble, 676.8272d, 486.78d, nextDouble2, d, (this.random.nextDouble() - 0.5d) * 0.3d, (this.random.nextDouble() - 0.5d) * 0.7d, list);
        this.retainedLines = null;
        this.piecesList.clear();
        int obstacles = this.settings.getObstacles();
        ArrayList arrayList = new ArrayList(obstacles);
        for (int i = 0; i < obstacles; i++) {
            double nextDouble3 = 1159.0d * ((this.random.nextDouble() * 0.6d) + 0.2d);
            arrayList.add(new Obstacle(nextDouble3, 696.8272d + (this.random.nextDouble() * 100.0d), ((579.5d - nextDouble3) / gravity) * ((this.random.nextDouble() * 0.9d) + 0.3d), d * ((this.random.nextDouble() * 0.17d) + 0.85d), this.random.nextDouble() * TAU, (this.random.nextDouble() - 0.5d) * 8.0d, 34.0d, i % 2 != 0 ? ObstacleType.ICE : ObstacleType.HOOK, false, 256, null));
        }
        this.obstacles = arrayList;
    }

    public final void update(double d, Penalize penalize) {
        boolean z;
        Intrinsics.checkNotNullParameter(penalize, "penalize");
        TossedFish tossedFish = this.fish;
        if (tossedFish == null) {
            double d2 = this.nextToss - d;
            this.nextToss = d2;
            if (d2 <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                toss();
                return;
            }
            return;
        }
        List<CutLine> lines = tossedFish.getLines();
        if (!(lines instanceof Collection) || !lines.isEmpty()) {
            Iterator<T> it = lines.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (!((CutLine) it.next()).getCut()) {
                    if (Math.abs(tossedFish.getVelocityY()) < 520.0d) {
                        z = true;
                    }
                }
            }
        }
        z = false;
        double d3 = this.slowMotion;
        double min = d3 + (((z ? 0.4d : 1.0d) - d3) * Math.min(1.0d, 10.0d * d));
        this.slowMotion = min;
        double d4 = d * min;
        tossedFish.step(this.settings.getGravity(), d4);
        for (Obstacle obstacle : this.obstacles) {
            obstacle.step(this.settings.getGravity(), d4);
        }
        for (FishPiece fishPiece : this.piecesList) {
            fishPiece.step(this.settings.getGravity(), d4);
        }
        if (tossedFish.getVelocityY() <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || tossedFish.getY() - (tossedFish.getLength() * 0.5d) <= 600.0d) {
            return;
        }
        List<CutLine> lines2 = tossedFish.getLines();
        if (!(lines2 instanceof Collection) || !lines2.isEmpty()) {
            Iterator<T> it2 = lines2.iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (!((CutLine) it2.next()).getCut()) {
                        penalize.invoke(PenaltyType.DROPPED_FISH, PenaltyType.DROPPED_FISH.getAmount(), new BoardPoint(579.5d, 480.0d), null);
                        this.retainedLines = tossedFish.getLines();
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        this.fish = null;
        this.obstacles = CollectionsKt.emptyList();
        this.nextToss = 0.6d;
    }

    public final void beginSwipe() {
        this.swipe = new Swipe(false, false, null, 7, null);
    }

    public final List<CutEvent> slash(BoardPoint boardPoint, BoardPoint boardPoint2, Penalize penalize) {
        Swipe swipe;
        FishProfile fishProfile;
        Iterator it;
        FishProfile fishProfile2;
        BoardPoint boardPoint3;
        TossedFish tossedFish;
        BoardPoint boardPoint4;
        BoardPoint start = boardPoint;
        BoardPoint end = boardPoint2;
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(end, "end");
        Intrinsics.checkNotNullParameter(penalize, "penalize");
        TossedFish tossedFish2 = this.fish;
        if (tossedFish2 != null && (swipe = this.swipe) != null) {
            ArrayList arrayList = new ArrayList();
            for (Obstacle obstacle : this.obstacles) {
                if (obstacle.getHit()) {
                    boardPoint3 = end;
                    tossedFish = tossedFish2;
                    boardPoint4 = start;
                } else {
                    CutGeometry cutGeometry = CutGeometry.INSTANCE;
                    double x = obstacle.getX();
                    double y = obstacle.getY();
                    double radius = obstacle.getRadius();
                    tossedFish = tossedFish2;
                    boardPoint3 = end;
                    boardPoint4 = boardPoint;
                    if (cutGeometry.intersectsCircle(boardPoint4, boardPoint3, x, y, radius)) {
                        obstacle.setHit(true);
                        penalize.invoke(PenaltyType.OBSTACLE, PenaltyType.OBSTACLE.getAmount(), new BoardPoint(obstacle.getX(), obstacle.getY()), obstacle.getType());
                    }
                }
                start = boardPoint4;
                end = boardPoint3;
                tossedFish2 = tossedFish;
            }
            BoardPoint boardPoint5 = end;
            TossedFish tossedFish3 = tossedFish2;
            BoardPoint boardPoint6 = start;
            Iterator it2 = tossedFish3.getLines().iterator();
            while (it2.hasNext()) {
                CutLine cutLine = (CutLine) it2.next();
                if (cutLine.getCut()) {
                    it = it2;
                } else {
                    fishProfile2 = CutGeometry.INSTANCE.fishProfile(this.meta, tossedFish3.getLength(), cutLine.getX(), (r18 & 8) != 0 ? 1.0d : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
                    double halfHeight = (fishProfile2.getHalfHeight() * 1.9d) + 24.0d;
                    double[] dArr = CUT_OFFSETS;
                    int length = dArr.length;
                    double d = 0.0d;
                    int i = 0;
                    SegmentHit segmentHit = null;
                    while (true) {
                        if (i >= length) {
                            it = it2;
                            break;
                        }
                        double d2 = dArr[i];
                        TossedFish tossedFish4 = tossedFish3;
                        BoardPoint worldPoint = CutGeometry.INSTANCE.toWorldPoint(tossedFish4, cutLine.getX() + d2, fishProfile2.getMiddle() - halfHeight);
                        BoardPoint worldPoint2 = CutGeometry.INSTANCE.toWorldPoint(tossedFish4, cutLine.getX() + d2, fishProfile2.getMiddle() + halfHeight);
                        it = it2;
                        SegmentHit intersectSegments = CutGeometry.INSTANCE.intersectSegments(boardPoint6, boardPoint5, worldPoint, worldPoint2);
                        d = Math.abs(d2);
                        if (intersectSegments != null) {
                            segmentHit = intersectSegments;
                            break;
                        }
                        i++;
                        segmentHit = intersectSegments;
                        it2 = it;
                    }
                    if (segmentHit != null) {
                        cutLine.setCut(true);
                        swipe.setCut(true);
                        this.piecesList.add(new FishPiece(tossedFish3.getX(), tossedFish3.getY(), tossedFish3.getLength(), tossedFish3.getVelocityX() + (cutLine.getX() > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 260 : -260), tossedFish3.getVelocityY() - 220.0d, tossedFish3.getRotation(), cutLine.getX() > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 5.0d : -5.0d, cutLine.getX() < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? (-tossedFish3.getLength()) / 2.0d : cutLine.getX(), cutLine.getX() < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? cutLine.getX() : tossedFish3.getLength() / 2.0d));
                        double max = Math.max(Math.abs(segmentHit.getLinePosition() - 0.5d) * 2.0d, 0.6d * (d / 26.0d));
                        boolean z = max < 0.45d;
                        int roundToInt = z ? 0 : MathKt.roundToInt(max * PenaltyType.CROOKED_CUT.getAmount());
                        if (roundToInt != 0) {
                            penalize.invoke(PenaltyType.CROOKED_CUT, roundToInt, segmentHit.getPoint(), null);
                        }
                        arrayList.add(new CutEvent(z ? CutEventType.PERFECT : CutEventType.CUT, segmentHit.getPoint()));
                    }
                }
                it2 = it;
            }
            fishProfile = CutGeometry.INSTANCE.fishProfile(this.meta, tossedFish3.getLength(), FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, (r18 & 8) != 0 ? 1.0d : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
            BoardPoint worldPoint3 = CutGeometry.INSTANCE.toWorldPoint(tossedFish3, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, fishProfile.getMiddle());
            if (CutGeometry.INSTANCE.intersectsCircle(boardPoint6, boardPoint2, worldPoint3.getX(), worldPoint3.getY(), tossedFish3.getLength() * 0.16d)) {
                swipe.setHitFish(true);
                swipe.setPosition(boardPoint2);
            }
            return arrayList;
        }
        return CollectionsKt.emptyList();
    }

    public final void endSwipe(Penalize penalize) {
        Intrinsics.checkNotNullParameter(penalize, "penalize");
        Swipe swipe = this.swipe;
        if (swipe != null && swipe.getHitFish() && !swipe.getCut()) {
            penalize.invoke(PenaltyType.MISSED_SLASH, PenaltyType.MISSED_SLASH.getAmount(), swipe.getPosition(), null);
        }
        this.swipe = null;
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u0013\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/arizonagames/feature/minigames/fishcutting/model/HeadStage$Companion;", "", "<init>", "()V", "GILL", "", "TAIL", "OBSTACLE_RADIUS", "TAU", "CUT_OFFSETS", "", "fish-cutting"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

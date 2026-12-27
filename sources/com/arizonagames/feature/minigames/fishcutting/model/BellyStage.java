package com.arizonagames.feature.minigames.fishcutting.model;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.adjust.sdk.Constants;
import com.arizonagames.feature.minigames.ashinspection.AshInspectionProtocol;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.random.Random;
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 B2\u00020\u0001:\u0001BB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u00105\u001a\u00020\u000b2\u0006\u00106\u001a\u00020\u000bJ\u0016\u00107\u001a\u00020\u00132\u0006\u00108\u001a\u00020#2\u0006\u00106\u001a\u00020\u000bJ\u0016\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020\u00132\u0006\u00106\u001a\u00020\u000bJ&\u0010<\u001a\u00020'2\u0006\u0010=\u001a\u00020\u00132\u0006\u0010>\u001a\u00020\u00132\u0006\u00106\u001a\u00020\u000b2\u0006\u0010?\u001a\u00020@J\u0006\u0010A\u001a\u00020:R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0010\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u000bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\rR\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00130\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001bR\u0019\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0\u00198F¢\u0006\u0006\u001a\u0004\b!\u0010\u001bR\u001e\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020#@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u001e\u0010(\u001a\u00020'2\u0006\u0010\"\u001a\u00020'@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\"\u0010+\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010 0,j\n\u0012\u0006\u0012\u0004\u0018\u00010 `-X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020#X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u00101\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b2\u0010\rR\u0011\u00103\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b4\u0010\r¨\u0006C"}, d2 = {"Lcom/arizonagames/feature/minigames/fishcutting/model/BellyStage;", "Lcom/arizonagames/feature/minigames/fishcutting/model/FishScene;", "settings", "Lcom/arizonagames/feature/minigames/fishcutting/model/DifficultySettings;", Constants.REFERRER_API_META, "Lcom/arizonagames/feature/minigames/fishcutting/model/FishMeta;", "random", "Lkotlin/random/Random;", "<init>", "(Lcom/arizonagames/feature/minigames/fishcutting/model/DifficultySettings;Lcom/arizonagames/feature/minigames/fishcutting/model/FishMeta;Lkotlin/random/Random;)V", "length", "", "getLength", "()D", "clipLeft", "getClipLeft", "clipWidth", "getClipWidth", "origin", "Lcom/arizonagames/feature/minigames/fishcutting/model/BoardPoint;", "getOrigin", "()Lcom/arizonagames/feature/minigames/fishcutting/model/BoardPoint;", "scaleY", "getScaleY", "path", "", "getPath", "()Ljava/util/List;", "spots", "Lcom/arizonagames/feature/minigames/fishcutting/model/BileSpot;", "getSpots", "cutLines", "Lcom/arizonagames/feature/minigames/fishcutting/model/BellyCutPoint;", "getCutLines", "value", "", "cutIndex", "getCutIndex", "()I", "", "cutActive", "getCutActive", "()Z", "lines", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "accuracySum", "samples", "crookedAt", "progress", "getProgress", "accuracy", "getAccuracy", "sway", AshInspectionProtocol.REASON_TIME, "pointAt", FirebaseAnalytics.Param.INDEX, "begin", "", "point", "move", TtmlNode.START, TypedValues.AttributesType.S_TARGET, "penalize", "Lcom/arizonagames/feature/minigames/fishcutting/model/Penalize;", TtmlNode.END, "Companion", "fish-cutting"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class BellyStage implements FishScene {
    public static final Companion Companion = new Companion(null);
    public static final int POINTS = 140;
    private static final int SEARCH_WINDOW = 16;
    private static final double START_RADIUS = 46.0d;
    private double accuracySum;
    private final double clipLeft;
    private final double clipWidth;
    private double crookedAt;
    private boolean cutActive;
    private int cutIndex;
    private final double length;
    private final ArrayList<BellyCutPoint> lines;
    private final BoardPoint origin;
    private final List<BoardPoint> path;
    private int samples;
    private final double scaleY;
    private final DifficultySettings settings;
    private final List<BileSpot> spots;

    public BellyStage(DifficultySettings settings, FishMeta meta, Random random) {
        double d;
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(meta, "meta");
        Intrinsics.checkNotNullParameter(random, "random");
        this.settings = settings;
        double d2 = 1.0d;
        this.scaleY = 1.0d;
        this.lines = new ArrayList<>();
        this.crookedAt = Double.NEGATIVE_INFINITY;
        FishLayout fishLayout$default = CutGeometry.fishLayout$default(CutGeometry.INSTANCE, meta, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 2, null);
        double length = fishLayout$default.getLength();
        this.length = length;
        this.clipLeft = fishLayout$default.getClipLeft();
        this.clipWidth = fishLayout$default.getClipWidth();
        this.origin = new BoardPoint((length * 0.03d) + 579.5d, 246.4d);
        double d3 = 3.141592653589793d;
        double nextDouble = random.nextDouble() * 3.141592653589793d * 2.0d;
        int i = 141;
        ArrayList arrayList = new ArrayList(141);
        int i2 = 0;
        while (true) {
            d = 140.0d;
            if (i2 >= i) {
                break;
            }
            double d4 = i2 / 140.0d;
            double x = (this.clipLeft + (this.clipWidth * (d2 - d4))) - this.origin.getX();
            ArrayList arrayList2 = arrayList;
            double d5 = d3;
            double d6 = d4 * d5;
            arrayList2.add(new BoardPoint(this.origin.getX() + x, this.origin.getY() + CutGeometry.INSTANCE.bellyPosition(meta, this.length, x, this.scaleY) + (Math.sin((2.4d * d6) + nextDouble) * this.settings.getCurve() * Math.sin(d6))));
            i2++;
            arrayList = arrayList2;
            i = i;
            d3 = d5;
            d2 = 1.0d;
        }
        this.path = arrayList;
        int bileSpots = this.settings.getBileSpots();
        ArrayList arrayList3 = new ArrayList(bileSpots);
        int i3 = 0;
        while (i3 < bileSpots) {
            int i4 = i3 + 1;
            int i5 = 1;
            BoardPoint boardPoint = this.path.get(MathKt.roundToInt(((i4 / (this.settings.getBileSpots() + 1)) + ((random.nextDouble() - 0.5d) * 0.1d)) * d));
            double nextDouble2 = 14.0d + (random.nextDouble() * 4.0d);
            double x2 = boardPoint.getX();
            double y = boardPoint.getY();
            if (i3 % 2 != 0) {
                i5 = -1;
            }
            arrayList3.add(new BileSpot(x2, y + (i5 * (this.settings.getGreenWidth() + nextDouble2 + 14.0d)), nextDouble2, false, 8, null));
            i3 = i4;
            d = 140.0d;
        }
        this.spots = arrayList3;
    }

    public final double getLength() {
        return this.length;
    }

    public final double getClipLeft() {
        return this.clipLeft;
    }

    public final double getClipWidth() {
        return this.clipWidth;
    }

    public final BoardPoint getOrigin() {
        return this.origin;
    }

    public final double getScaleY() {
        return this.scaleY;
    }

    public final List<BoardPoint> getPath() {
        return this.path;
    }

    public final List<BileSpot> getSpots() {
        return this.spots;
    }

    public final List<BellyCutPoint> getCutLines() {
        return this.lines;
    }

    public final int getCutIndex() {
        return this.cutIndex;
    }

    public final boolean getCutActive() {
        return this.cutActive;
    }

    public final double getProgress() {
        return this.cutIndex / 140.0d;
    }

    public final double getAccuracy() {
        int i = this.samples;
        if (i > 0) {
            return this.accuracySum / i;
        }
        return 1.0d;
    }

    public final double sway(double d) {
        return this.settings.getSway() ? Math.sin(d * 1.7d) * 7.0d : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
    }

    public final BoardPoint pointAt(int i, double d) {
        return new BoardPoint(this.path.get(i).getX(), this.path.get(i).getY() + sway(d));
    }

    public final void begin(BoardPoint point, double d) {
        Intrinsics.checkNotNullParameter(point, "point");
        BoardPoint pointAt = pointAt(this.cutIndex, d);
        if (Math.hypot(point.getX() - pointAt.getX(), point.getY() - pointAt.getY()) < START_RADIUS) {
            this.cutActive = true;
            this.lines.add(null);
            this.lines.add(new BellyCutPoint(point.getX(), point.getY(), 1.0d));
        }
    }

    public final boolean move(BoardPoint boardPoint, BoardPoint target, double d, Penalize penalize) {
        BoardPoint start = boardPoint;
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(penalize, "penalize");
        for (BileSpot bileSpot : this.spots) {
            double sway = sway(d) + bileSpot.getY();
            if (!bileSpot.getHit() && CutGeometry.INSTANCE.intersectsCircle(start, target, bileSpot.getX(), sway, bileSpot.getRadius())) {
                bileSpot.setHit(true);
                penalize.invoke(PenaltyType.BILE, PenaltyType.BILE.getAmount(), new BoardPoint(bileSpot.getX(), sway), null);
            }
            start = boardPoint;
        }
        if (!this.cutActive) {
            begin(target, d);
        }
        if (this.cutActive) {
            int i = this.cutIndex;
            int min = Math.min(this.path.size(), this.cutIndex + 16);
            double d2 = Double.POSITIVE_INFINITY;
            int i2 = i;
            while (i < min) {
                BoardPoint pointAt = pointAt(i, d);
                double hypot = Math.hypot(pointAt.getX() - target.getX(), pointAt.getY() - target.getY());
                if (hypot < d2) {
                    i2 = i;
                    d2 = hypot;
                }
                i++;
            }
            if (d2 > this.settings.getSlipDistance()) {
                this.cutActive = false;
                penalize.invoke(PenaltyType.SLIPPED_KNIFE, PenaltyType.SLIPPED_KNIFE.getAmount(), target, null);
                return false;
            }
            double max = 1.0d - Math.max((double) FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, Math.min(1.0d, (d2 - this.settings.getGreenWidth()) / (this.settings.getSlipDistance() - this.settings.getGreenWidth())));
            this.lines.add(new BellyCutPoint(target.getX(), target.getY(), max));
            this.cutIndex = i2;
            this.accuracySum += max;
            this.samples++;
            if (max >= 0.8d || d - this.crookedAt < 1.0d) {
                return false;
            }
            this.crookedAt = d;
            return true;
        }
        return false;
    }

    public final void end() {
        this.cutActive = false;
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/arizonagames/feature/minigames/fishcutting/model/BellyStage$Companion;", "", "<init>", "()V", "POINTS", "", "SEARCH_WINDOW", "START_RADIUS", "", "fish-cutting"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

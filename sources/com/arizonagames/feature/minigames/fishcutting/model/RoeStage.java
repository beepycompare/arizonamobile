package com.arizonagames.feature.minigames.fishcutting.model;

import androidx.media3.extractor.text.ttml.TtmlNode;
import com.adjust.sdk.Constants;
import com.arizonagames.feature.minigames.ashinspection.AshInspectionProtocol;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 :2\u00020\u0001:\u0001:B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ&\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u00132\u0006\u0010/\u001a\u00020\u00132\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u00020\u000bJ\u000e\u00103\u001a\u00020-2\u0006\u00104\u001a\u00020\u0013J\u000e\u00105\u001a\u0002062\u0006\u00104\u001a\u00020\u0013J\u0006\u00107\u001a\u000206J\u0016\u00108\u001a\u00020-2\u0006\u00109\u001a\u00020\u000b2\u0006\u00100\u001a\u000201R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0010\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u000bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\rR\u0011\u0010\u0018\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001c\u001a\u00020\u001d¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0017\u0010%\u001a\b\u0012\u0004\u0012\u00020&0!8F¢\u0006\u0006\u001a\u0004\b'\u0010$R\u001e\u0010(\u001a\u0012\u0012\u0004\u0012\u00020&0)j\b\u0012\u0004\u0012\u00020&`*X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006;"}, d2 = {"Lcom/arizonagames/feature/minigames/fishcutting/model/RoeStage;", "Lcom/arizonagames/feature/minigames/fishcutting/model/FishScene;", "settings", "Lcom/arizonagames/feature/minigames/fishcutting/model/DifficultySettings;", Constants.REFERRER_API_META, "Lcom/arizonagames/feature/minigames/fishcutting/model/FishMeta;", "random", "Lkotlin/random/Random;", "<init>", "(Lcom/arizonagames/feature/minigames/fishcutting/model/DifficultySettings;Lcom/arizonagames/feature/minigames/fishcutting/model/FishMeta;Lkotlin/random/Random;)V", "length", "", "getLength", "()D", "clipLeft", "getClipLeft", "clipWidth", "getClipWidth", "origin", "Lcom/arizonagames/feature/minigames/fishcutting/model/BoardPoint;", "getOrigin", "()Lcom/arizonagames/feature/minigames/fishcutting/model/BoardPoint;", "scaleY", "getScaleY", "sac", "Lcom/arizonagames/feature/minigames/fishcutting/model/RoeSac;", "getSac", "()Lcom/arizonagames/feature/minigames/fishcutting/model/RoeSac;", "jar", "Lcom/arizonagames/feature/minigames/fishcutting/model/RoeJar;", "getJar", "()Lcom/arizonagames/feature/minigames/fishcutting/model/RoeJar;", "films", "", "Lcom/arizonagames/feature/minigames/fishcutting/model/RoeFilm;", "getFilms", "()Ljava/util/List;", "eggs", "Lcom/arizonagames/feature/minigames/fishcutting/model/RoeEgg;", "getEggs", "eggList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "lastSacCut", "slash", "", TtmlNode.START, TtmlNode.END, "penalize", "Lcom/arizonagames/feature/minigames/fishcutting/model/Penalize;", AshInspectionProtocol.REASON_TIME, "grab", "point", "move", "", "release", "update", "seconds", "Companion", "fish-cutting"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class RoeStage implements FishScene {
    private static final Companion Companion = new Companion(null);
    private final double clipLeft;
    private final double clipWidth;
    private final ArrayList<RoeEgg> eggList;
    private final List<RoeFilm> films;
    private final RoeJar jar;
    private double lastSacCut;
    private final double length;
    private final BoardPoint origin;
    private final Random random;
    private final RoeSac sac;
    private final double scaleY;
    private final DifficultySettings settings;

    public RoeStage(DifficultySettings settings, FishMeta meta, Random random) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(meta, "meta");
        Intrinsics.checkNotNullParameter(random, "random");
        this.settings = settings;
        this.random = random;
        this.scaleY = 1.0d;
        this.jar = new RoeJar(1008.33d, 112.0d, 61.6d);
        this.eggList = new ArrayList<>();
        this.lastSacCut = Double.NEGATIVE_INFINITY;
        FishLayout fishLayout$default = CutGeometry.fishLayout$default(CutGeometry.INSTANCE, meta, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 2, null);
        double length = fishLayout$default.getLength();
        this.length = length;
        this.clipLeft = fishLayout$default.getClipLeft();
        this.clipWidth = fishLayout$default.getClipWidth();
        BoardPoint boardPoint = new BoardPoint((0.03d * length) + 579.5d, 246.4d);
        this.origin = boardPoint;
        double halfHeight = CutGeometry.INSTANCE.fishProfile(meta, length, (-length) * 0.02d, 1.0d).getHalfHeight();
        double bellyPosition = CutGeometry.INSTANCE.bellyPosition(meta, length, (-length) * 0.02d, 1.0d);
        double x = boardPoint.getX() - (length * 0.02d);
        double y = (boardPoint.getY() + bellyPosition) - (halfHeight * 0.1d);
        this.sac = new RoeSac(x, y, x, y, length * 0.1d, Math.min(0.05d * length, 0.34d * halfHeight));
        double x2 = boardPoint.getX() - (length * 0.015d);
        double y2 = (boardPoint.getY() + bellyPosition) - (0.12d * halfHeight);
        double[] filmAngles = Companion.filmAngles(settings.getFilms());
        ArrayList arrayList = new ArrayList(filmAngles.length);
        int length2 = filmAngles.length;
        int i = 0;
        while (i < length2) {
            double nextDouble = filmAngles[i] + ((this.random.nextDouble() - 0.5d) * 0.2d);
            double[] dArr = filmAngles;
            double d = y2;
            arrayList.add(new RoeFilm(new BoardPoint(x + (Math.cos(nextDouble) * this.sac.getRadiusX()), y + (Math.sin(nextDouble) * this.sac.getRadiusX() * 0.46d)), new BoardPoint((Math.cos(nextDouble) * this.length * 0.185d * 0.96d) + x2, d + (Math.sin(nextDouble) * halfHeight * 0.4d * 0.9d)), false, 4, null));
            i++;
            y2 = d;
            length2 = length2;
            filmAngles = dArr;
        }
        this.films = arrayList;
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

    public final RoeSac getSac() {
        return this.sac;
    }

    public final RoeJar getJar() {
        return this.jar;
    }

    public final List<RoeFilm> getFilms() {
        return this.films;
    }

    public final List<RoeEgg> getEggs() {
        return this.eggList;
    }

    public final boolean slash(BoardPoint boardPoint, BoardPoint boardPoint2, Penalize penalize, double d) {
        boolean z;
        BoardPoint start = boardPoint;
        BoardPoint end = boardPoint2;
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(end, "end");
        Intrinsics.checkNotNullParameter(penalize, "penalize");
        Iterator<T> it = this.films.iterator();
        int i = 0;
        boolean z2 = false;
        while (true) {
            z = true;
            if (!it.hasNext()) {
                break;
            }
            RoeFilm roeFilm = (RoeFilm) it.next();
            if (!roeFilm.getCut() && CutGeometry.INSTANCE.intersectSegments(start, end, roeFilm.getStart(), roeFilm.getEnd()) != null) {
                roeFilm.setCut(true);
                z2 = true;
            }
        }
        if (!z2 && !this.sac.getGrabbed()) {
            while (true) {
                if (i >= 7) {
                    break;
                }
                double d2 = i / 6.0d;
                double x = start.getX() + ((end.getX() - start.getX()) * d2);
                double y = start.getY() + ((end.getY() - start.getY()) * d2);
                boolean z3 = z;
                int i2 = i;
                if (Math.pow((x - this.sac.getX()) / this.sac.getRadiusX(), 2.0d) + Math.pow((y - this.sac.getY()) / this.sac.getRadiusY(), 2.0d) >= 0.5d) {
                    i = i2 + 1;
                    start = boardPoint;
                    end = boardPoint2;
                    z = z3;
                } else if (d - this.lastSacCut > 0.5d) {
                    this.lastSacCut = d;
                    RoeSac roeSac = this.sac;
                    roeSac.setTorn(roeSac.getTorn() + 1);
                    penalize.invoke(PenaltyType.CUT_SAC, PenaltyType.CUT_SAC.getAmount(), new BoardPoint(x, y), null);
                    return z2;
                }
            }
        }
        return z2;
    }

    public final boolean grab(BoardPoint point) {
        Intrinsics.checkNotNullParameter(point, "point");
        List<RoeFilm> list = this.films;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (RoeFilm roeFilm : list) {
                if (!roeFilm.getCut()) {
                    return false;
                }
            }
        }
        if (Math.pow((point.getX() - this.sac.getX()) / (this.sac.getRadiusX() + 18.0d), 2.0d) + Math.pow((point.getY() - this.sac.getY()) / (this.sac.getRadiusY() + 18.0d), 2.0d) >= 1.0d) {
            return false;
        }
        this.sac.setGrabbed(true);
        RoeSac roeSac = this.sac;
        roeSac.setOffsetX(roeSac.getX() - point.getX());
        RoeSac roeSac2 = this.sac;
        roeSac2.setOffsetY(roeSac2.getY() - point.getY());
        return true;
    }

    public final void move(BoardPoint point) {
        Intrinsics.checkNotNullParameter(point, "point");
        if (this.sac.getGrabbed()) {
            this.sac.setTargetX(point.getX() + this.sac.getOffsetX());
            this.sac.setTargetY(point.getY() + this.sac.getOffsetY());
        }
    }

    public final void release() {
        this.sac.setGrabbed(false);
    }

    public final boolean update(double d, Penalize penalize) {
        Intrinsics.checkNotNullParameter(penalize, "penalize");
        for (RoeEgg roeEgg : this.eggList) {
            roeEgg.setLife(roeEgg.getLife() - d);
            roeEgg.setVelocityY(roeEgg.getVelocityY() + (900.0d * d));
            roeEgg.setX(roeEgg.getX() + (roeEgg.getVelocityX() * d));
            roeEgg.setY(roeEgg.getY() + (roeEgg.getVelocityY() * d));
        }
        while (!this.eggList.isEmpty() && this.eggList.get(0).getLife() <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            this.eggList.remove(0);
        }
        double x = this.sac.getX();
        double y = this.sac.getY();
        boolean grabbed = this.sac.getGrabbed();
        RoeSac roeSac = this.sac;
        double targetX = grabbed ? roeSac.getTargetX() : roeSac.getHomeX();
        boolean grabbed2 = this.sac.getGrabbed();
        RoeSac roeSac2 = this.sac;
        double targetY = grabbed2 ? roeSac2.getTargetY() : roeSac2.getHomeY();
        double min = Math.min(1.0d, (this.sac.getGrabbed() ? 12 : 3) * d);
        RoeSac roeSac3 = this.sac;
        roeSac3.setX(roeSac3.getX() + ((targetX - this.sac.getX()) * min));
        RoeSac roeSac4 = this.sac;
        roeSac4.setY(roeSac4.getY() + ((targetY - this.sac.getY()) * min));
        double hypot = Math.hypot(this.sac.getX() - x, this.sac.getY() - y) / Math.max(d, 0.001d);
        double min2 = Math.min(0.3d, hypot / 1400.0d);
        if (hypot > 30.0d) {
            RoeSac roeSac5 = this.sac;
            roeSac5.setAngle(Math.atan2(roeSac5.getY() - y, this.sac.getX() - x));
        }
        RoeSac roeSac6 = this.sac;
        roeSac6.setWobbleSpeed(roeSac6.getWobbleSpeed() + ((((-this.sac.getWobble()) * 160.0d) - (this.sac.getWobbleSpeed() * 9.0d)) * d) + ((min2 - this.sac.getSquish()) * 6.0d));
        RoeSac roeSac7 = this.sac;
        roeSac7.setWobble(roeSac7.getWobble() + (this.sac.getWobbleSpeed() * d));
        RoeSac roeSac8 = this.sac;
        roeSac8.setSquish(roeSac8.getSquish() + ((min2 - this.sac.getSquish()) * Math.min(1.0d, 10.0d * d)));
        if (this.sac.getGrabbed()) {
            RoeSac roeSac9 = this.sac;
            roeSac9.setTension(roeSac9.getTension() + (Math.max((double) FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, hypot - this.settings.getSafeSpeed()) * this.settings.getTensionGrowth() * d));
        }
        RoeSac roeSac10 = this.sac;
        roeSac10.setTension(Math.max((double) FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, roeSac10.getTension() - (this.settings.getTensionDecay() * d)));
        if (this.sac.getGrabbed() && this.sac.getTension() > 55.0d && this.random.nextDouble() < (d * this.sac.getTension()) / 6.0d) {
            this.eggList.add(new RoeEgg(this.sac.getX() + ((this.random.nextDouble() - 0.5d) * this.sac.getRadiusX()), this.sac.getY() + this.sac.getRadiusY(), (this.random.nextDouble() - 0.5d) * 60.0d, (-this.random.nextDouble()) * 60.0d, (this.random.nextDouble() * 0.5d) + 0.7d));
        }
        if (this.sac.getTension() >= 100.0d) {
            this.sac.setTension(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
            this.sac.setGrabbed(false);
            RoeSac roeSac11 = this.sac;
            roeSac11.setTorn(roeSac11.getTorn() + 1);
            penalize.invoke(PenaltyType.TORN_SAC, PenaltyType.TORN_SAC.getAmount(), new BoardPoint(this.sac.getX(), this.sac.getY()), null);
        }
        if (!this.sac.getGrabbed() || Math.hypot(this.jar.getX() - this.sac.getX(), this.jar.getY() - this.sac.getY()) >= this.jar.getRadius() * 0.75d) {
            return false;
        }
        this.sac.setGrabbed(false);
        return true;
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0013\n\u0000\n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/arizonagames/feature/minigames/fishcutting/model/RoeStage$Companion;", "", "<init>", "()V", "filmAngles", "", "films", "", "fish-cutting"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final double[] filmAngles(int i) {
            return i != 2 ? i != 3 ? new double[]{2.741592653589793d, 3.541592653589793d, -0.4d, 0.4d} : new double[]{3.141592653589793d, -0.4d, 0.4d} : new double[]{3.141592653589793d, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE};
        }
    }
}

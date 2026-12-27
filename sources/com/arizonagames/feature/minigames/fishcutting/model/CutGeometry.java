package com.arizonagames.feature.minigames.fishcutting.model;

import androidx.media3.extractor.text.ttml.TtmlNode;
import com.adjust.sdk.Constants;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0013\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u0005J\u001e\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005J(\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00052\b\b\u0002\u0010\u0015\u001a\u00020\u0005J(\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00052\b\b\u0002\u0010\u0015\u001a\u00020\u0005J\u001e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0005J(\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u00182\u0006\u0010!\u001a\u00020\u0018J.\u0010\"\u001a\u00020#2\u0006\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u00182\u0006\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u0005¨\u0006'"}, d2 = {"Lcom/arizonagames/feature/minigames/fishcutting/model/CutGeometry;", "", "<init>", "()V", "clamp", "", "value", "min", "max", "fishLayout", "Lcom/arizonagames/feature/minigames/fishcutting/model/FishLayout;", Constants.REFERRER_API_META, "Lcom/arizonagames/feature/minigames/fishcutting/model/FishMeta;", "widthRatio", "interpolateProfile", "values", "", "length", "x", "fishProfile", "Lcom/arizonagames/feature/minigames/fishcutting/model/FishProfile;", "scaleY", "bellyPosition", "toWorldPoint", "Lcom/arizonagames/feature/minigames/fishcutting/model/BoardPoint;", "placed", "Lcom/arizonagames/feature/minigames/fishcutting/model/Placed;", "y", "intersectSegments", "Lcom/arizonagames/feature/minigames/fishcutting/model/SegmentHit;", TtmlNode.START, TtmlNode.END, "lineStart", "lineEnd", "intersectsCircle", "", "centerX", "centerY", "radius", "fish-cutting"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class CutGeometry {
    public static final CutGeometry INSTANCE = new CutGeometry();

    private CutGeometry() {
    }

    public final double clamp(double d, double d2, double d3) {
        return Math.max(d2, Math.min(d3, d));
    }

    public static FishLayout fishLayout$default(CutGeometry cutGeometry, FishMeta fishMeta, double d, int i, Object obj) {
        if ((i & 2) != 0) {
            d = 0.75d;
        }
        return cutGeometry.fishLayout(fishMeta, d);
    }

    public final FishLayout fishLayout(FishMeta meta, double d) {
        Intrinsics.checkNotNullParameter(meta, "meta");
        double min = Math.min(d * 1159.0d, 380.8d / meta.getAr());
        double d2 = (600.0d * min) / 869.25d;
        return new FishLayout(min, d2, 579.5d - (d2 / 2.0d));
    }

    public final double interpolateProfile(double[] values, double d, double d2) {
        Intrinsics.checkNotNullParameter(values, "values");
        int length = values.length;
        double d3 = length - 1;
        double clamp = clamp(((d2 / d) + 0.5d) * d3, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, d3);
        int min = Math.min(length - 2, (int) Math.floor(clamp));
        double d4 = clamp - min;
        return ((values[min] * (1.0d - d4)) + (values[min + 1] * d4)) * d;
    }

    public final FishProfile fishProfile(FishMeta meta, double d, double d2, double d3) {
        Intrinsics.checkNotNullParameter(meta, "meta");
        return new FishProfile(interpolateProfile(meta.getMid(), d, d2) * d3, interpolateProfile(meta.getHalf(), d, d2) * d3);
    }

    public final double bellyPosition(FishMeta meta, double d, double d2, double d3) {
        Intrinsics.checkNotNullParameter(meta, "meta");
        FishProfile fishProfile = fishProfile(meta, d, d2, d3);
        return fishProfile.getMiddle() + (fishProfile.getHalfHeight() * 0.42d);
    }

    public final BoardPoint toWorldPoint(Placed placed, double d, double d2) {
        Intrinsics.checkNotNullParameter(placed, "placed");
        double cos = Math.cos(placed.getRotation());
        double sin = Math.sin(placed.getRotation());
        return new BoardPoint((placed.getX() + (cos * d)) - (sin * d2), placed.getY() + (sin * d) + (cos * d2));
    }

    public final SegmentHit intersectSegments(BoardPoint start, BoardPoint end, BoardPoint lineStart, BoardPoint lineEnd) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(end, "end");
        Intrinsics.checkNotNullParameter(lineStart, "lineStart");
        Intrinsics.checkNotNullParameter(lineEnd, "lineEnd");
        double x = end.getX() - start.getX();
        double y = end.getY() - start.getY();
        double x2 = lineEnd.getX() - lineStart.getX();
        double y2 = lineEnd.getY() - lineStart.getY();
        double d = (x * y2) - (y * x2);
        if (Math.abs(d) < 1.0E-6d) {
            return null;
        }
        double x3 = lineStart.getX() - start.getX();
        double y3 = lineStart.getY() - start.getY();
        double d2 = ((y2 * x3) - (x2 * y3)) / d;
        double d3 = ((x3 * y) - (y3 * x)) / d;
        if (d2 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || d2 > 1.0d || d3 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || d3 > 1.0d) {
            return null;
        }
        return new SegmentHit(start.getX() + (x * d2), start.getY() + (y * d2), d3);
    }

    public final boolean intersectsCircle(BoardPoint start, BoardPoint end, double d, double d2, double d3) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(end, "end");
        double x = end.getX() - start.getX();
        double y = end.getY() - start.getY();
        Double valueOf = Double.valueOf((x * x) + (y * y));
        if (valueOf.doubleValue() == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            valueOf = null;
        }
        double clamp = clamp((((d - start.getX()) * x) + ((d2 - start.getY()) * y)) / (valueOf != null ? valueOf.doubleValue() : 1.0d), FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 1.0d);
        return Math.hypot((start.getX() + (x * clamp)) - d, (start.getY() + (y * clamp)) - d2) <= d3;
    }
}

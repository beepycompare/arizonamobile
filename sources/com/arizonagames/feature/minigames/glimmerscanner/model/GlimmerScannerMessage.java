package com.arizonagames.feature.minigames.glimmerscanner.model;

import com.arizonagames.feature.minigames.ashinspection.AshInspectionProtocol;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0010J>\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0017J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\r\u0010\u000bR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u000e\u0010\u000bR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001e"}, d2 = {"Lcom/arizonagames/feature/minigames/glimmerscanner/model/GlimmerScannerMessage;", "", RemoteConfigConstants.ResponseFieldKey.STATE, "", "distance", AshInspectionProtocol.REASON_TIME, "pulse", "", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Float;)V", "getState", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getDistance", "getTime", "getPulse", "()Ljava/lang/Float;", "Ljava/lang/Float;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Float;)Lcom/arizonagames/feature/minigames/glimmerscanner/model/GlimmerScannerMessage;", "equals", "", "other", "hashCode", "toString", "", "glimmer-scanner"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class GlimmerScannerMessage {
    private final Integer distance;
    private final Float pulse;
    private final Integer state;
    private final Integer time;

    public GlimmerScannerMessage() {
        this(null, null, null, null, 15, null);
    }

    public static GlimmerScannerMessage copy$default(GlimmerScannerMessage glimmerScannerMessage, Integer num, Integer num2, Integer num3, Float f, int i, Object obj) {
        if ((i & 1) != 0) {
            num = glimmerScannerMessage.state;
        }
        if ((i & 2) != 0) {
            num2 = glimmerScannerMessage.distance;
        }
        if ((i & 4) != 0) {
            num3 = glimmerScannerMessage.time;
        }
        if ((i & 8) != 0) {
            f = glimmerScannerMessage.pulse;
        }
        return glimmerScannerMessage.copy(num, num2, num3, f);
    }

    public final Integer component1() {
        return this.state;
    }

    public final Integer component2() {
        return this.distance;
    }

    public final Integer component3() {
        return this.time;
    }

    public final Float component4() {
        return this.pulse;
    }

    public final GlimmerScannerMessage copy(Integer num, Integer num2, Integer num3, Float f) {
        return new GlimmerScannerMessage(num, num2, num3, f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GlimmerScannerMessage) {
            GlimmerScannerMessage glimmerScannerMessage = (GlimmerScannerMessage) obj;
            return Intrinsics.areEqual(this.state, glimmerScannerMessage.state) && Intrinsics.areEqual(this.distance, glimmerScannerMessage.distance) && Intrinsics.areEqual(this.time, glimmerScannerMessage.time) && Intrinsics.areEqual((Object) this.pulse, (Object) glimmerScannerMessage.pulse);
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.state;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.distance;
        int hashCode2 = (hashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.time;
        int hashCode3 = (hashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Float f = this.pulse;
        return hashCode3 + (f != null ? f.hashCode() : 0);
    }

    public String toString() {
        Integer num = this.state;
        Integer num2 = this.distance;
        Integer num3 = this.time;
        return "GlimmerScannerMessage(state=" + num + ", distance=" + num2 + ", time=" + num3 + ", pulse=" + this.pulse + ")";
    }

    public GlimmerScannerMessage(Integer num, Integer num2, Integer num3, Float f) {
        this.state = num;
        this.distance = num2;
        this.time = num3;
        this.pulse = f;
    }

    public GlimmerScannerMessage(Integer num, Integer num2, Integer num3, Float f, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2, (i & 4) != 0 ? null : num3, (i & 8) != 0 ? null : f);
    }

    public final Integer getState() {
        return this.state;
    }

    public final Integer getDistance() {
        return this.distance;
    }

    public final Integer getTime() {
        return this.time;
    }

    public final Float getPulse() {
        return this.pulse;
    }
}

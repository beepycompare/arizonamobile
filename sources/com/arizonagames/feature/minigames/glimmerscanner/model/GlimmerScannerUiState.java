package com.arizonagames.feature.minigames.glimmerscanner.model;

import com.arizona.launcher.UpdateActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000  2\u00020\u0001:\u0001 B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0014J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J1\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006!"}, d2 = {"Lcom/arizonagames/feature/minigames/glimmerscanner/model/GlimmerScannerUiState;", "", UpdateActivity.UPDATE_MODE, "Lcom/arizonagames/feature/minigames/glimmerscanner/model/GlimmerScannerMode;", "distance", "", "timeSeconds", "pulseMs", "", "<init>", "(Lcom/arizonagames/feature/minigames/glimmerscanner/model/GlimmerScannerMode;IIJ)V", "getMode", "()Lcom/arizonagames/feature/minigames/glimmerscanner/model/GlimmerScannerMode;", "getDistance", "()I", "getTimeSeconds", "getPulseMs", "()J", "merge", "message", "Lcom/arizonagames/feature/minigames/glimmerscanner/model/GlimmerScannerMessage;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "Companion", "glimmer-scanner"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class GlimmerScannerUiState {
    public static final Companion Companion = new Companion(null);
    public static final long DEFAULT_PULSE_MS = 1500;
    private final int distance;
    private final GlimmerScannerMode mode;
    private final long pulseMs;
    private final int timeSeconds;

    public GlimmerScannerUiState() {
        this(null, 0, 0, 0L, 15, null);
    }

    public static GlimmerScannerUiState copy$default(GlimmerScannerUiState glimmerScannerUiState, GlimmerScannerMode glimmerScannerMode, int i, int i2, long j, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            glimmerScannerMode = glimmerScannerUiState.mode;
        }
        if ((i3 & 2) != 0) {
            i = glimmerScannerUiState.distance;
        }
        if ((i3 & 4) != 0) {
            i2 = glimmerScannerUiState.timeSeconds;
        }
        if ((i3 & 8) != 0) {
            j = glimmerScannerUiState.pulseMs;
        }
        int i4 = i2;
        return glimmerScannerUiState.copy(glimmerScannerMode, i, i4, j);
    }

    public final GlimmerScannerMode component1() {
        return this.mode;
    }

    public final int component2() {
        return this.distance;
    }

    public final int component3() {
        return this.timeSeconds;
    }

    public final long component4() {
        return this.pulseMs;
    }

    public final GlimmerScannerUiState copy(GlimmerScannerMode mode, int i, int i2, long j) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        return new GlimmerScannerUiState(mode, i, i2, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GlimmerScannerUiState) {
            GlimmerScannerUiState glimmerScannerUiState = (GlimmerScannerUiState) obj;
            return this.mode == glimmerScannerUiState.mode && this.distance == glimmerScannerUiState.distance && this.timeSeconds == glimmerScannerUiState.timeSeconds && this.pulseMs == glimmerScannerUiState.pulseMs;
        }
        return false;
    }

    public int hashCode() {
        return (((((this.mode.hashCode() * 31) + Integer.hashCode(this.distance)) * 31) + Integer.hashCode(this.timeSeconds)) * 31) + Long.hashCode(this.pulseMs);
    }

    public String toString() {
        GlimmerScannerMode glimmerScannerMode = this.mode;
        int i = this.distance;
        int i2 = this.timeSeconds;
        return "GlimmerScannerUiState(mode=" + glimmerScannerMode + ", distance=" + i + ", timeSeconds=" + i2 + ", pulseMs=" + this.pulseMs + ")";
    }

    public GlimmerScannerUiState(GlimmerScannerMode mode, int i, int i2, long j) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.mode = mode;
        this.distance = i;
        this.timeSeconds = i2;
        this.pulseMs = j;
    }

    public GlimmerScannerUiState(GlimmerScannerMode glimmerScannerMode, int i, int i2, long j, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? GlimmerScannerMode.SEARCH : glimmerScannerMode, (i3 & 2) != 0 ? 0 : i, (i3 & 4) != 0 ? 0 : i2, (i3 & 8) != 0 ? 1500L : j);
    }

    public final GlimmerScannerMode getMode() {
        return this.mode;
    }

    public final int getDistance() {
        return this.distance;
    }

    public final int getTimeSeconds() {
        return this.timeSeconds;
    }

    public final long getPulseMs() {
        return this.pulseMs;
    }

    public final GlimmerScannerUiState merge(GlimmerScannerMessage message) {
        long j;
        Intrinsics.checkNotNullParameter(message, "message");
        GlimmerScannerMode fromBackend = GlimmerScannerMode.Companion.fromBackend(message.getState());
        if (fromBackend == null) {
            fromBackend = this.mode;
        }
        GlimmerScannerMode glimmerScannerMode = fromBackend;
        Integer distance = message.getDistance();
        int intValue = distance != null ? distance.intValue() : this.distance;
        Integer time = message.getTime();
        int intValue2 = time != null ? time.intValue() : this.timeSeconds;
        Float pulse = message.getPulse();
        if (pulse != null) {
            if (pulse.floatValue() <= 0.0f) {
                pulse = null;
            }
            if (pulse != null) {
                j = pulse.floatValue() * 1000.0f;
                return copy(glimmerScannerMode, intValue, intValue2, j);
            }
        }
        j = this.pulseMs;
        return copy(glimmerScannerMode, intValue, intValue2, j);
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/arizonagames/feature/minigames/glimmerscanner/model/GlimmerScannerUiState$Companion;", "", "<init>", "()V", "DEFAULT_PULSE_MS", "", "glimmer-scanner"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

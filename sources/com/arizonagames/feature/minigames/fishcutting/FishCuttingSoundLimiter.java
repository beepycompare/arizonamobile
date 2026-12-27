package com.arizonagames.feature.minigames.fishcutting;

import kotlin.Metadata;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.internal.DefaultConstructorMarker;
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\bJ\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/arizonagames/feature/minigames/fishcutting/FishCuttingSoundLimiter;", "", "maxPerSecond", "", "<init>", "(I)V", "sent", "Lkotlin/collections/ArrayDeque;", "", "tryAcquire", "", "nowMs", "reset", "", "Companion", "fish-cutting"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class FishCuttingSoundLimiter {
    private static final Companion Companion = new Companion(null);
    @Deprecated
    public static final long WINDOW_MS = 1000;
    private final int maxPerSecond;
    private final ArrayDeque<Long> sent;

    public FishCuttingSoundLimiter() {
        this(0, 1, null);
    }

    public FishCuttingSoundLimiter(int i) {
        this.maxPerSecond = i;
        this.sent = new ArrayDeque<>();
    }

    public FishCuttingSoundLimiter(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 15 : i);
    }

    public final boolean tryAcquire(long j) {
        while (!this.sent.isEmpty() && j - this.sent.first().longValue() >= 1000) {
            this.sent.removeFirst();
        }
        if (this.sent.size() >= this.maxPerSecond) {
            return false;
        }
        this.sent.addLast(Long.valueOf(j));
        return true;
    }

    public final void reset() {
        this.sent.clear();
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/arizonagames/feature/minigames/fishcutting/FishCuttingSoundLimiter$Companion;", "", "<init>", "()V", "WINDOW_MS", "", "fish-cutting"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

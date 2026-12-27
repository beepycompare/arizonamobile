package ru.mrlargha.commonui.utils.emoji;

import android.os.SystemClock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u000eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\b\u001a\u00020\u0005J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005J\r\u0010\f\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\rR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lru/mrlargha/commonui/utils/emoji/RichTextTimerClock;", "", "<init>", "()V", "session", "Lru/mrlargha/commonui/utils/emoji/RichTextTimerClock$Session;", "now", "", "beginSession", "endSession", "", "ended", "startedAtForNewTimers", "startedAtForNewTimers$CommonUI", "Session", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class RichTextTimerClock {
    public static final RichTextTimerClock INSTANCE = new RichTextTimerClock();
    private static volatile Session session;

    private RichTextTimerClock() {
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R$\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\"\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lru/mrlargha/commonui/utils/emoji/RichTextTimerClock$Session;", "", "startedAt", "", "<init>", "(J)V", "getStartedAt", "()J", "value", "", "hasTimers", "getHasTimers", "()Z", "setHasTimers$CommonUI", "(Z)V", "onFirstTimer", "Lkotlin/Function0;", "", "getOnFirstTimer$CommonUI", "()Lkotlin/jvm/functions/Function0;", "setOnFirstTimer$CommonUI", "(Lkotlin/jvm/functions/Function0;)V", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Session {
        private volatile boolean hasTimers;
        private volatile Function0<Unit> onFirstTimer;
        private final long startedAt;

        public Session(long j) {
            this.startedAt = j;
        }

        public final long getStartedAt() {
            return this.startedAt;
        }

        public final boolean getHasTimers() {
            return this.hasTimers;
        }

        public final void setHasTimers$CommonUI(boolean z) {
            this.hasTimers = z;
        }

        public final Function0<Unit> getOnFirstTimer$CommonUI() {
            return this.onFirstTimer;
        }

        public final void setOnFirstTimer$CommonUI(Function0<Unit> function0) {
            this.onFirstTimer = function0;
        }
    }

    public final long now() {
        return SystemClock.elapsedRealtime();
    }

    public final Session beginSession() {
        Session session2 = new Session(now());
        session = session2;
        return session2;
    }

    public final void endSession(Session ended) {
        Intrinsics.checkNotNullParameter(ended, "ended");
        if (session == ended) {
            session = null;
        }
    }

    public final long startedAtForNewTimers$CommonUI() {
        Session session2 = session;
        if (session2 == null) {
            return now();
        }
        if (!session2.getHasTimers()) {
            session2.setHasTimers$CommonUI(true);
            Function0<Unit> onFirstTimer$CommonUI = session2.getOnFirstTimer$CommonUI();
            if (onFirstTimer$CommonUI != null) {
                onFirstTimer$CommonUI.invoke();
            }
        }
        return session2.getStartedAt();
    }
}

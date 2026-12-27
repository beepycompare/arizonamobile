package ru.mrlargha.commonui.utils;

import android.media.ToneGenerator;
import android.util.Log;
import com.adjust.sdk.Constants;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\f\u001a\u00020\u000bJ\u0006\u0010\r\u001a\u00020\u000bJ\u0006\u0010\u000e\u001a\u00020\u000bJ\u0006\u0010\u000f\u001a\u00020\u000bJ\u000e\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0013\u001a\u00020\u000bJ\u0006\u0010\u0014\u001a\u00020\u000bJ\u0018\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0012H\u0002J\"\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0005H\u0002J\u0018\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lru/mrlargha/commonui/utils/MinigameSoundPlayer;", "", "<init>", "()V", "toneGenerator", "Landroid/media/ToneGenerator;", "released", "", "soundDisabled", "failureLogged", "playClick", "", "playCorrect", "playError", "playStageComplete", "playGameComplete", "playSignal", FirebaseAnalytics.Param.INDEX, "", "stop", "release", "play", "tone", "durationMs", "disableAfterFailure", "operation", "", "error", "", "generator", "recordFailure", "Companion", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class MinigameSoundPlayer {
    private static final Companion Companion = new Companion(null);
    @Deprecated
    public static final String TAG = "MinigameSoundPlayer";
    @Deprecated
    public static final int VOLUME_PERCENT = 50;
    private boolean failureLogged;
    private boolean released;
    private boolean soundDisabled;
    private ToneGenerator toneGenerator;

    public final void playClick() {
        play(24, 50);
    }

    public final void playCorrect() {
        play(25, 100);
    }

    public final void playError() {
        play(26, 150);
    }

    public final void playStageComplete() {
        play(28, 200);
    }

    public final void playGameComplete() {
        play(25, Constants.MINIMAL_ERROR_STATUS_CODE);
    }

    public final void playSignal(int i) {
        int i2 = 1;
        if (i != 0) {
            if (i != 1) {
                i2 = 3;
                if (i != 2) {
                    if (i != 3) {
                        return;
                    }
                    i2 = 4;
                }
            } else {
                i2 = 2;
            }
        }
        play(i2, 150);
    }

    public final void stop() {
        ToneGenerator toneGenerator;
        Object m9975constructorimpl;
        if (this.released || this.soundDisabled || (toneGenerator = this.toneGenerator) == null) {
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
            MinigameSoundPlayer minigameSoundPlayer = this;
            toneGenerator.stopTone();
            m9975constructorimpl = Result.m9975constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            m9975constructorimpl = Result.m9975constructorimpl(ResultKt.createFailure(th));
        }
        Throwable m9978exceptionOrNullimpl = Result.m9978exceptionOrNullimpl(m9975constructorimpl);
        if (m9978exceptionOrNullimpl != null) {
            disableAfterFailure("stopTone", m9978exceptionOrNullimpl, toneGenerator);
        }
    }

    public final void release() {
        Object m9975constructorimpl;
        if (this.released && this.toneGenerator == null) {
            return;
        }
        this.released = true;
        ToneGenerator toneGenerator = this.toneGenerator;
        this.toneGenerator = null;
        if (toneGenerator == null) {
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
            MinigameSoundPlayer minigameSoundPlayer = this;
            toneGenerator.release();
            m9975constructorimpl = Result.m9975constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            m9975constructorimpl = Result.m9975constructorimpl(ResultKt.createFailure(th));
        }
        Throwable m9978exceptionOrNullimpl = Result.m9978exceptionOrNullimpl(m9975constructorimpl);
        if (m9978exceptionOrNullimpl != null) {
            recordFailure("release", m9978exceptionOrNullimpl);
        }
    }

    private final void play(int i, int i2) {
        Object m9975constructorimpl;
        Object m9975constructorimpl2;
        if (this.released || this.soundDisabled) {
            return;
        }
        ToneGenerator toneGenerator = this.toneGenerator;
        if (toneGenerator == null) {
            try {
                Result.Companion companion = Result.Companion;
                MinigameSoundPlayer minigameSoundPlayer = this;
                m9975constructorimpl = Result.m9975constructorimpl(new ToneGenerator(3, 50));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                m9975constructorimpl = Result.m9975constructorimpl(ResultKt.createFailure(th));
            }
            Throwable m9978exceptionOrNullimpl = Result.m9978exceptionOrNullimpl(m9975constructorimpl);
            if (m9978exceptionOrNullimpl != null) {
                disableAfterFailure("create", m9978exceptionOrNullimpl, null);
            }
            if (Result.m9981isFailureimpl(m9975constructorimpl)) {
                m9975constructorimpl = null;
            }
            toneGenerator = (ToneGenerator) m9975constructorimpl;
            if (toneGenerator != null) {
                this.toneGenerator = toneGenerator;
            } else {
                toneGenerator = null;
            }
            if (toneGenerator == null) {
                return;
            }
        }
        try {
            Result.Companion companion3 = Result.Companion;
            MinigameSoundPlayer minigameSoundPlayer2 = this;
            m9975constructorimpl2 = Result.m9975constructorimpl(Boolean.valueOf(toneGenerator.startTone(i, i2)));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            m9975constructorimpl2 = Result.m9975constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable m9978exceptionOrNullimpl2 = Result.m9978exceptionOrNullimpl(m9975constructorimpl2);
        if (m9978exceptionOrNullimpl2 != null) {
            disableAfterFailure("startTone", m9978exceptionOrNullimpl2, toneGenerator);
        }
    }

    private final void disableAfterFailure(String str, Throwable th, ToneGenerator toneGenerator) {
        this.soundDisabled = true;
        this.toneGenerator = null;
        recordFailure(str, th);
        if (toneGenerator != null) {
            try {
                Result.Companion companion = Result.Companion;
                MinigameSoundPlayer minigameSoundPlayer = this;
                toneGenerator.release();
                Result.m9975constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                Result.m9975constructorimpl(ResultKt.createFailure(th2));
            }
        }
    }

    private final void recordFailure(String str, Throwable th) {
        this.soundDisabled = true;
        if (this.failureLogged) {
            return;
        }
        this.failureLogged = true;
        Log.w(TAG, "ToneGenerator disabled after " + str + " failure", th);
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lru/mrlargha/commonui/utils/MinigameSoundPlayer$Companion;", "", "<init>", "()V", "TAG", "", "VOLUME_PERCENT", "", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

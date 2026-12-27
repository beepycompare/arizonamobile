package ru.mrlargha.commonui.utils;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.media.SoundPool;
import android.media.ToneGenerator;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Log;
import androidx.media3.common.MimeTypes;
import com.adjust.sdk.Constants;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\u0018\u0000 R2\u00020\u0001:\u0002QRB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u000b2\b\u0010(\u001a\u0004\u0018\u00010\rJ\u0006\u0010)\u001a\u00020&J\u0006\u0010*\u001a\u00020&J\u0006\u0010+\u001a\u00020&J\u0006\u0010,\u001a\u00020&J\u0006\u0010-\u001a\u00020&J\u0006\u0010.\u001a\u00020&J\u000e\u0010/\u001a\u00020&2\u0006\u00100\u001a\u00020\u0012J\u0014\u00101\u001a\u00020&2\f\b\u0001\u00102\u001a\u00020\u0012:\u0002\b\u001cJ\u0014\u00103\u001a\u00020&2\f\b\u0001\u00102\u001a\u00020\u0012:\u0002\b\u001cJ\u0006\u00104\u001a\u00020&J\u0006\u00105\u001a\u00020&J\u0006\u00106\u001a\u00020&J\b\u00107\u001a\u00020&H\u0002J\u0006\u00108\u001a\u00020&J\u0006\u00109\u001a\u00020&J\u0006\u0010:\u001a\u00020&J\u0010\u0010;\u001a\u00020&2\u0006\u0010'\u001a\u00020\u000bH\u0002J\b\u0010<\u001a\u00020&H\u0002J\b\u0010=\u001a\u00020&H\u0002J\u000f\u0010>\u001a\u0004\u0018\u00010?*\u00020\u000bH\u0082\u0010J/\u0010@\u001a\u00020&2\u0006\u0010A\u001a\u00020\u00122\u0006\u0010B\u001a\u00020\u00122\u0014\u0010C\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u00120DH\u0082\bJ\u0016\u0010E\u001a\u00020&2\f\b\u0001\u00102\u001a\u00020\u0012:\u0002\b\u001cH\u0002J\n\u0010F\u001a\u0004\u0018\u00010\u000fH\u0002J \u0010G\u001a\u0004\u0018\u00010\u001f2\u0006\u0010'\u001a\u00020\u000b2\f\b\u0001\u00102\u001a\u00020\u0012:\u0002\b\u001cH\u0002J\b\u0010H\u001a\u00020&H\u0002J\u0018\u0010I\u001a\u00020&2\u0006\u0010A\u001a\u00020\u00122\u0006\u0010B\u001a\u00020\u0012H\u0002J\"\u0010J\u001a\u00020&2\u0006\u0010K\u001a\u00020L2\u0006\u0010M\u001a\u00020N2\b\u0010O\u001a\u0004\u0018\u00010\u0005H\u0002J\u0018\u0010P\u001a\u00020&2\u0006\u0010K\u001a\u00020L2\u0006\u0010M\u001a\u00020NH\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\u0010\u001a\u001e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u0011j\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0012`\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00120\u0015j\b\u0012\u0004\u0012\u00020\u0012`\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0017\u001a\u001e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00180\u0011j\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0018`\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u001b\u001a\u00020\u00128\u0002@\u0002X\u0083\u000e\u0092\u0002\u0002\b\u001c¢\u0006\u0002\n\u0000R\u0017\u0010\u001d\u001a\u00020\u00128\u0002@\u0002X\u0083\u000e\u0092\u0002\u0002\b\u001c¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010 \u001a\u00020\u00128\u0002@\u0002X\u0083\u000e\u0092\u0002\u0002\b\u001c¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010#\u001a\b\u0018\u00010$R\u00020\u0000X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006S"}, d2 = {"Lru/mrlargha/commonui/utils/MinigameSoundPlayer;", "", "<init>", "()V", "toneGenerator", "Landroid/media/ToneGenerator;", "released", "", "soundDisabled", "failureLogged", "appContext", "Landroid/content/Context;", "soundSet", "Lru/mrlargha/commonui/utils/MinigameSoundSet;", "soundPool", "Landroid/media/SoundPool;", "sampleIds", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "loadedSamples", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "pendingPlays", "", "lastStreamId", "loopStreamId", "loopRes", "Landroidx/annotation/RawRes;", "pendingLoopRes", "musicPlayer", "Landroid/media/MediaPlayer;", "musicRes", "musicWanted", "hostStopped", "hostWatcher", "Lru/mrlargha/commonui/utils/MinigameSoundPlayer$HostWatcher;", "useSoundSet", "", "context", "set", "playClick", "playCorrect", "playError", "playStageComplete", "playGameComplete", "playGameFailed", "playSignal", FirebaseAnalytics.Param.INDEX, "playSound", "res", "startLoop", "stopLoop", "startMusic", "pauseMusic", "pausePlayer", "stopMusic", "stop", "release", "watchHost", "onHostStopped", "onHostStarted", "findActivity", "Landroid/app/Activity;", "playEvent", "tone", "durationMs", "pick", "Lkotlin/Function1;", "loadSample", "pool", "createMusic", "releaseMusic", "play", "disableAfterFailure", "operation", "", "error", "", "generator", "recordFailure", "HostWatcher", "Companion", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class MinigameSoundPlayer {
    private static final Companion Companion = new Companion(null);
    @Deprecated
    public static final float EFFECT_VOLUME = 1.0f;
    @Deprecated
    public static final int MAX_STREAMS = 4;
    @Deprecated
    public static final float MUSIC_VOLUME = 0.5f;
    @Deprecated
    public static final long PENDING_PLAY_MS = 1000;
    @Deprecated
    public static final String TAG = "MinigameSoundPlayer";
    @Deprecated
    public static final int VOLUME_PERCENT = 50;
    private Context appContext;
    private boolean failureLogged;
    private boolean hostStopped;
    private HostWatcher hostWatcher;
    private int lastStreamId;
    private int loopRes;
    private int loopStreamId;
    private MediaPlayer musicPlayer;
    private int musicRes;
    private boolean musicWanted;
    private int pendingLoopRes;
    private boolean released;
    private boolean soundDisabled;
    private SoundPool soundPool;
    private MinigameSoundSet soundSet;
    private ToneGenerator toneGenerator;
    private final HashMap<Integer, Integer> sampleIds = new HashMap<>();
    private final HashSet<Integer> loadedSamples = new HashSet<>();
    private final HashMap<Integer, Long> pendingPlays = new HashMap<>();

    public final void useSoundSet(Context context, MinigameSoundSet minigameSoundSet) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.released) {
            return;
        }
        stopMusic();
        stopLoop();
        this.soundSet = minigameSoundSet;
        if (minigameSoundSet == null) {
            return;
        }
        this.appContext = context.getApplicationContext();
        watchHost(context);
        for (Number number : minigameSoundSet.effects$CommonUI()) {
            loadSample(number.intValue());
        }
    }

    public final void playGameFailed() {
        Integer gameFailed;
        MinigameSoundSet minigameSoundSet = this.soundSet;
        if (minigameSoundSet == null || (gameFailed = minigameSoundSet.getGameFailed()) == null) {
            return;
        }
        playSound(gameFailed.intValue());
    }

    public final void playSignal(int i) {
        MinigameSoundSet minigameSoundSet = this.soundSet;
        if (minigameSoundSet != null) {
            Integer num = (Integer) CollectionsKt.getOrNull(minigameSoundSet.getSignals(), i);
            if (num != null) {
                playSound(num.intValue());
                return;
            }
            return;
        }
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

    public final void playSound(int i) {
        SoundPool soundPool;
        if (this.released || this.hostStopped || (soundPool = this.soundPool) == null) {
            return;
        }
        Integer num = this.sampleIds.get(Integer.valueOf(i));
        if (num == null) {
            loadSample(i);
            Integer num2 = this.sampleIds.get(Integer.valueOf(i));
            if (num2 != null) {
                this.pendingPlays.put(Integer.valueOf(num2.intValue()), Long.valueOf(SystemClock.uptimeMillis()));
                return;
            }
            return;
        }
        int intValue = num.intValue();
        if (!this.loadedSamples.contains(Integer.valueOf(intValue))) {
            this.pendingPlays.put(Integer.valueOf(intValue), Long.valueOf(SystemClock.uptimeMillis()));
        } else {
            this.lastStreamId = soundPool.play(intValue, 1.0f, 1.0f, 1, 0, 1.0f);
        }
    }

    public final void startLoop(int i) {
        if (this.released) {
            return;
        }
        if (this.loopStreamId == 0 || this.loopRes != i) {
            stopLoop();
            SoundPool soundPool = this.soundPool;
            if (soundPool == null) {
                return;
            }
            Integer num = this.sampleIds.get(Integer.valueOf(i));
            if (num == null) {
                this.pendingLoopRes = i;
                loadSample(i);
                return;
            }
            int intValue = num.intValue();
            if (!this.loadedSamples.contains(Integer.valueOf(intValue))) {
                this.pendingLoopRes = i;
                return;
            }
            this.loopStreamId = soundPool.play(intValue, 1.0f, 1.0f, 1, -1, 1.0f);
            this.loopRes = i;
            if (this.hostStopped) {
                soundPool.autoPause();
            }
        }
    }

    public final void stopLoop() {
        SoundPool soundPool;
        this.pendingLoopRes = 0;
        int i = this.loopStreamId;
        this.loopStreamId = 0;
        this.loopRes = 0;
        if (i == 0 || (soundPool = this.soundPool) == null) {
            return;
        }
        soundPool.stop(i);
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void startMusic() {
        /*
            r4 = this;
            boolean r0 = r4.released
            if (r0 == 0) goto L5
            goto L50
        L5:
            ru.mrlargha.commonui.utils.MinigameSoundSet r0 = r4.soundSet
            if (r0 == 0) goto L50
            java.lang.Integer r0 = r0.getMusic()
            if (r0 == 0) goto L50
            int r0 = r0.intValue()
            android.content.Context r1 = r4.appContext
            if (r1 != 0) goto L18
            goto L50
        L18:
            r2 = 1
            r4.musicWanted = r2
            boolean r2 = r4.hostStopped
            if (r2 == 0) goto L20
            goto L50
        L20:
            android.media.MediaPlayer r2 = r4.musicPlayer
            if (r2 == 0) goto L2c
            int r3 = r4.musicRes
            if (r3 != r0) goto L29
            goto L2a
        L29:
            r2 = 0
        L2a:
            if (r2 != 0) goto L33
        L2c:
            android.media.MediaPlayer r2 = r4.createMusic(r1, r0)
            if (r2 != 0) goto L33
            goto L50
        L33:
            boolean r0 = r2.isPlaying()
            if (r0 != 0) goto L50
            kotlin.Result$Companion r0 = kotlin.Result.Companion     // Catch: java.lang.Throwable -> L46
            ru.mrlargha.commonui.utils.MinigameSoundPlayer r4 = (ru.mrlargha.commonui.utils.MinigameSoundPlayer) r4     // Catch: java.lang.Throwable -> L46
            r2.start()     // Catch: java.lang.Throwable -> L46
            kotlin.Unit r4 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L46
            kotlin.Result.m9987constructorimpl(r4)     // Catch: java.lang.Throwable -> L46
            return
        L46:
            r4 = move-exception
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Object r4 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m9987constructorimpl(r4)
        L50:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.commonui.utils.MinigameSoundPlayer.startMusic():void");
    }

    public final void pauseMusic() {
        this.musicWanted = false;
        pausePlayer();
    }

    private final void pausePlayer() {
        MediaPlayer mediaPlayer = this.musicPlayer;
        if (mediaPlayer == null) {
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
            MinigameSoundPlayer minigameSoundPlayer = this;
            if (mediaPlayer.isPlaying()) {
                mediaPlayer.pause();
            }
            Result.m9987constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.m9987constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void stopMusic() {
        this.musicWanted = false;
        releaseMusic();
    }

    public final void stop() {
        ToneGenerator toneGenerator;
        Object m9987constructorimpl;
        SoundPool soundPool;
        int i = this.lastStreamId;
        this.lastStreamId = 0;
        if (i != 0 && (soundPool = this.soundPool) != null) {
            soundPool.stop(i);
        }
        if (this.released || this.soundDisabled || (toneGenerator = this.toneGenerator) == null) {
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
            MinigameSoundPlayer minigameSoundPlayer = this;
            toneGenerator.stopTone();
            m9987constructorimpl = Result.m9987constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            m9987constructorimpl = Result.m9987constructorimpl(ResultKt.createFailure(th));
        }
        Throwable m9990exceptionOrNullimpl = Result.m9990exceptionOrNullimpl(m9987constructorimpl);
        if (m9990exceptionOrNullimpl != null) {
            disableAfterFailure("stopTone", m9990exceptionOrNullimpl, toneGenerator);
        }
    }

    public final void release() {
        Object m9987constructorimpl;
        Object m9987constructorimpl2;
        if (this.released && this.toneGenerator == null && this.soundPool == null && this.musicPlayer == null) {
            return;
        }
        this.released = true;
        stopMusic();
        HostWatcher hostWatcher = this.hostWatcher;
        if (hostWatcher != null) {
            hostWatcher.unregister();
        }
        this.hostWatcher = null;
        SoundPool soundPool = this.soundPool;
        if (soundPool != null) {
            try {
                Result.Companion companion = Result.Companion;
                MinigameSoundPlayer minigameSoundPlayer = this;
                soundPool.release();
                m9987constructorimpl = Result.m9987constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                m9987constructorimpl = Result.m9987constructorimpl(ResultKt.createFailure(th));
            }
            Result.m9986boximpl(m9987constructorimpl);
        }
        this.soundPool = null;
        this.sampleIds.clear();
        this.loadedSamples.clear();
        this.pendingPlays.clear();
        this.lastStreamId = 0;
        this.loopStreamId = 0;
        this.loopRes = 0;
        this.pendingLoopRes = 0;
        this.soundSet = null;
        ToneGenerator toneGenerator = this.toneGenerator;
        this.toneGenerator = null;
        if (toneGenerator == null) {
            return;
        }
        try {
            Result.Companion companion3 = Result.Companion;
            MinigameSoundPlayer minigameSoundPlayer2 = this;
            toneGenerator.release();
            m9987constructorimpl2 = Result.m9987constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            m9987constructorimpl2 = Result.m9987constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable m9990exceptionOrNullimpl = Result.m9990exceptionOrNullimpl(m9987constructorimpl2);
        if (m9990exceptionOrNullimpl != null) {
            recordFailure("release", m9990exceptionOrNullimpl);
        }
    }

    private final void watchHost(Context context) {
        Activity findActivity = findActivity(context);
        if (findActivity == null) {
            return;
        }
        HostWatcher hostWatcher = this.hostWatcher;
        if (hostWatcher == null || !hostWatcher.isWatching(findActivity)) {
            HostWatcher hostWatcher2 = this.hostWatcher;
            if (hostWatcher2 != null) {
                hostWatcher2.unregister();
            }
            this.hostStopped = false;
            HostWatcher hostWatcher3 = new HostWatcher(this, findActivity);
            hostWatcher3.register();
            this.hostWatcher = hostWatcher3;
        }
    }

    public final void onHostStopped() {
        this.hostStopped = true;
        pausePlayer();
        SoundPool soundPool = this.soundPool;
        if (soundPool != null) {
            soundPool.autoPause();
        }
    }

    public final void onHostStarted() {
        this.hostStopped = false;
        SoundPool soundPool = this.soundPool;
        if (soundPool != null) {
            soundPool.autoResume();
        }
        if (this.musicWanted) {
            startMusic();
        }
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final android.app.Activity findActivity(android.content.Context r2) {
        /*
            r1 = this;
        L0:
            boolean r1 = r2 instanceof android.app.Activity
            if (r1 == 0) goto L7
            android.app.Activity r2 = (android.app.Activity) r2
            return r2
        L7:
            boolean r1 = r2 instanceof android.content.ContextWrapper
            r0 = 0
            if (r1 == 0) goto L15
            android.content.ContextWrapper r2 = (android.content.ContextWrapper) r2
            android.content.Context r2 = r2.getBaseContext()
            if (r2 == 0) goto L15
            goto L0
        L15:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.commonui.utils.MinigameSoundPlayer.findActivity(android.content.Context):android.app.Activity");
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\u0003J\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\u000eJ\u0010\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u0003H\u0016J\u001a\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u0003H\u0016J\u0018\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0015H\u0016R\u001c\u0010\u0006\u001a\u0010\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00030\u00030\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lru/mrlargha/commonui/utils/MinigameSoundPlayer$HostWatcher;", "Landroid/app/Application$ActivityLifecycleCallbacks;", "activity", "Landroid/app/Activity;", "<init>", "(Lru/mrlargha/commonui/utils/MinigameSoundPlayer;Landroid/app/Activity;)V", "host", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", MimeTypes.BASE_TYPE_APPLICATION, "Landroid/app/Application;", "isWatching", "", "register", "", "unregister", "onActivityStarted", "onActivityStopped", "onActivityDestroyed", "onActivityCreated", "savedInstanceState", "Landroid/os/Bundle;", "onActivityResumed", "onActivityPaused", "onActivitySaveInstanceState", "outState", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private final class HostWatcher implements Application.ActivityLifecycleCallbacks {
        private final Application application;
        private final WeakReference<Activity> host;
        final MinigameSoundPlayer this$0;

        @Override
        public void onActivityCreated(Activity activity, Bundle bundle) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override
        public void onActivityPaused(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override
        public void onActivityResumed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override
        public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(outState, "outState");
        }

        public HostWatcher(MinigameSoundPlayer minigameSoundPlayer, Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            this.this$0 = minigameSoundPlayer;
            this.host = new WeakReference<>(activity);
            this.application = activity.getApplication();
        }

        public final boolean isWatching(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            return this.host.get() == activity;
        }

        public final void register() {
            Application application = this.application;
            if (application != null) {
                application.registerActivityLifecycleCallbacks(this);
            }
        }

        public final void unregister() {
            Application application = this.application;
            if (application != null) {
                application.unregisterActivityLifecycleCallbacks(this);
            }
        }

        @Override
        public void onActivityStarted(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (isWatching(activity)) {
                this.this$0.onHostStarted();
            }
        }

        @Override
        public void onActivityStopped(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (isWatching(activity)) {
                this.this$0.onHostStopped();
            }
        }

        @Override
        public void onActivityDestroyed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (isWatching(activity)) {
                this.this$0.release();
            }
        }
    }

    private final void playEvent(int i, int i2, Function1<? super MinigameSoundSet, Integer> function1) {
        MinigameSoundSet minigameSoundSet = this.soundSet;
        if (minigameSoundSet == null) {
            play(i, i2);
            return;
        }
        Integer invoke = function1.invoke(minigameSoundSet);
        if (invoke != null) {
            playSound(invoke.intValue());
        }
    }

    private final void loadSample(int i) {
        Context context;
        SoundPool pool;
        Object m9987constructorimpl;
        if (this.released || this.sampleIds.containsKey(Integer.valueOf(i)) || (context = this.appContext) == null || (pool = pool()) == null) {
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
            MinigameSoundPlayer minigameSoundPlayer = this;
            m9987constructorimpl = Result.m9987constructorimpl(Integer.valueOf(pool.load(context, i, 1)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            m9987constructorimpl = Result.m9987constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9994isSuccessimpl(m9987constructorimpl)) {
            this.sampleIds.put(Integer.valueOf(i), Integer.valueOf(((Number) m9987constructorimpl).intValue()));
        }
        Throwable m9990exceptionOrNullimpl = Result.m9990exceptionOrNullimpl(m9987constructorimpl);
        if (m9990exceptionOrNullimpl != null) {
            Log.w(TAG, "Sound " + i + " failed to load", m9990exceptionOrNullimpl);
        }
    }

    private final SoundPool pool() {
        Object m9987constructorimpl;
        SoundPool soundPool = this.soundPool;
        if (soundPool == null) {
            try {
                Result.Companion companion = Result.Companion;
                MinigameSoundPlayer minigameSoundPlayer = this;
                final SoundPool build = new SoundPool.Builder().setMaxStreams(4).setAudioAttributes(new AudioAttributes.Builder().setUsage(14).setContentType(4).build()).build();
                build.setOnLoadCompleteListener(new SoundPool.OnLoadCompleteListener() {
                    @Override
                    public final void onLoadComplete(SoundPool soundPool2, int i, int i2) {
                        MinigameSoundPlayer.pool$lambda$0$0$0(MinigameSoundPlayer.this, build, soundPool2, i, i2);
                    }
                });
                m9987constructorimpl = Result.m9987constructorimpl(build);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                m9987constructorimpl = Result.m9987constructorimpl(ResultKt.createFailure(th));
            }
            Throwable m9990exceptionOrNullimpl = Result.m9990exceptionOrNullimpl(m9987constructorimpl);
            if (m9990exceptionOrNullimpl != null) {
                Log.w(TAG, "SoundPool unavailable", m9990exceptionOrNullimpl);
            }
            if (Result.m9993isFailureimpl(m9987constructorimpl)) {
                m9987constructorimpl = null;
            }
            SoundPool soundPool2 = (SoundPool) m9987constructorimpl;
            if (soundPool2 != null) {
                this.soundPool = soundPool2;
                return soundPool2;
            }
            return null;
        }
        return soundPool;
    }

    public static final void pool$lambda$0$0$0(MinigameSoundPlayer minigameSoundPlayer, SoundPool soundPool, SoundPool soundPool2, int i, int i2) {
        int i3;
        Integer num;
        if (i2 != 0) {
            return;
        }
        minigameSoundPlayer.loadedSamples.add(Integer.valueOf(i));
        Long remove = minigameSoundPlayer.pendingPlays.remove(Integer.valueOf(i));
        if (minigameSoundPlayer.hostStopped || remove == null || SystemClock.uptimeMillis() - remove.longValue() > 1000) {
            i3 = i;
        } else {
            i3 = i;
            minigameSoundPlayer.lastStreamId = soundPool.play(i3, 1.0f, 1.0f, 1, 0, 1.0f);
        }
        int i4 = minigameSoundPlayer.pendingLoopRes;
        if (i4 == 0 || (num = minigameSoundPlayer.sampleIds.get(Integer.valueOf(i4))) == null || num.intValue() != i3) {
            return;
        }
        minigameSoundPlayer.startLoop(i4);
    }

    private final MediaPlayer createMusic(Context context, int i) {
        Object m9987constructorimpl;
        releaseMusic();
        try {
            Result.Companion companion = Result.Companion;
            MinigameSoundPlayer minigameSoundPlayer = this;
            m9987constructorimpl = Result.m9987constructorimpl(MediaPlayer.create(context, i));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            m9987constructorimpl = Result.m9987constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9993isFailureimpl(m9987constructorimpl)) {
            m9987constructorimpl = null;
        }
        MediaPlayer mediaPlayer = (MediaPlayer) m9987constructorimpl;
        if (mediaPlayer == null) {
            return null;
        }
        mediaPlayer.setLooping(true);
        mediaPlayer.setVolume(0.5f, 0.5f);
        this.musicPlayer = mediaPlayer;
        this.musicRes = i;
        return mediaPlayer;
    }

    private final void releaseMusic() {
        MediaPlayer mediaPlayer = this.musicPlayer;
        if (mediaPlayer == null) {
            return;
        }
        this.musicPlayer = null;
        this.musicRes = 0;
        try {
            Result.Companion companion = Result.Companion;
            MinigameSoundPlayer minigameSoundPlayer = this;
            if (mediaPlayer.isPlaying()) {
                mediaPlayer.stop();
            }
            mediaPlayer.release();
            Result.m9987constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.m9987constructorimpl(ResultKt.createFailure(th));
        }
    }

    private final void play(int i, int i2) {
        Object m9987constructorimpl;
        Object m9987constructorimpl2;
        if (this.released || this.soundDisabled) {
            return;
        }
        ToneGenerator toneGenerator = this.toneGenerator;
        if (toneGenerator == null) {
            try {
                Result.Companion companion = Result.Companion;
                MinigameSoundPlayer minigameSoundPlayer = this;
                m9987constructorimpl = Result.m9987constructorimpl(new ToneGenerator(3, 50));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                m9987constructorimpl = Result.m9987constructorimpl(ResultKt.createFailure(th));
            }
            Throwable m9990exceptionOrNullimpl = Result.m9990exceptionOrNullimpl(m9987constructorimpl);
            if (m9990exceptionOrNullimpl != null) {
                disableAfterFailure("create", m9990exceptionOrNullimpl, null);
            }
            if (Result.m9993isFailureimpl(m9987constructorimpl)) {
                m9987constructorimpl = null;
            }
            toneGenerator = (ToneGenerator) m9987constructorimpl;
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
            m9987constructorimpl2 = Result.m9987constructorimpl(Boolean.valueOf(toneGenerator.startTone(i, i2)));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            m9987constructorimpl2 = Result.m9987constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable m9990exceptionOrNullimpl2 = Result.m9990exceptionOrNullimpl(m9987constructorimpl2);
        if (m9990exceptionOrNullimpl2 != null) {
            disableAfterFailure("startTone", m9990exceptionOrNullimpl2, toneGenerator);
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
                Result.m9987constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                Result.m9987constructorimpl(ResultKt.createFailure(th2));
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

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lru/mrlargha/commonui/utils/MinigameSoundPlayer$Companion;", "", "<init>", "()V", "TAG", "", "VOLUME_PERCENT", "", "MAX_STREAMS", "PENDING_PLAY_MS", "", "EFFECT_VOLUME", "", "MUSIC_VOLUME", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public final void playClick() {
        MinigameSoundSet minigameSoundSet = this.soundSet;
        if (minigameSoundSet != null) {
            Integer click = minigameSoundSet.getClick();
            if (click != null) {
                playSound(click.intValue());
                return;
            }
            return;
        }
        play(24, 50);
    }

    public final void playCorrect() {
        MinigameSoundSet minigameSoundSet = this.soundSet;
        if (minigameSoundSet != null) {
            Integer correct = minigameSoundSet.getCorrect();
            if (correct != null) {
                playSound(correct.intValue());
                return;
            }
            return;
        }
        play(25, 100);
    }

    public final void playError() {
        MinigameSoundSet minigameSoundSet = this.soundSet;
        if (minigameSoundSet != null) {
            Integer error = minigameSoundSet.getError();
            if (error != null) {
                playSound(error.intValue());
                return;
            }
            return;
        }
        play(26, 150);
    }

    public final void playStageComplete() {
        MinigameSoundSet minigameSoundSet = this.soundSet;
        if (minigameSoundSet != null) {
            Integer stageComplete = minigameSoundSet.getStageComplete();
            if (stageComplete != null) {
                playSound(stageComplete.intValue());
                return;
            }
            return;
        }
        play(28, 200);
    }

    public final void playGameComplete() {
        MinigameSoundSet minigameSoundSet = this.soundSet;
        if (minigameSoundSet != null) {
            Integer gameComplete = minigameSoundSet.getGameComplete();
            if (gameComplete != null) {
                playSound(gameComplete.intValue());
                return;
            }
            return;
        }
        play(25, Constants.MINIMAL_ERROR_STATUS_CODE);
    }
}

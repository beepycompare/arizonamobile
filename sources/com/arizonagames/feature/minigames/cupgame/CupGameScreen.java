package com.arizonagames.feature.minigames.cupgame;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.media3.extractor.ts.TsExtractor;
import com.arizona.launcher.UpdateServiceContract;
import com.arizona.launcher.updater.apk.LauncherApkNetworkPolicy;
import com.arizonagames.feature.minigames.cupgame.CupGameScreen;
import com.arizonagames.feature.minigames.cupgame.databinding.CupGameScreenBinding;
import com.arizonagames.feature.minigames.cupgame.model.CupRound;
import com.arizonagames.feature.minigames.cupgame.ui.CupTableView;
import com.google.firebase.messaging.Constants;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.google.gson.JsonParseException;
import java.util.Iterator;
import java.util.Set;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import ru.mrlargha.commonui.core.SAMPUIElement;
import ru.mrlargha.commonui.core.UIElementAbstractSpawner;
import ru.mrlargha.commonui.core.UIElementID;
import ru.mrlargha.commonui.core.cache.UIElementEvictionReason;
import ru.mrlargha.commonui.elements.donate.presentation.adapters.DonateAuctionLotsAdapter;
import ru.mrlargha.commonui.utils.MapperKt;
import ru.mrlargha.commonui.utils.MinigameSoundPlayer;
import ru.mrlargha.commonui.utils.MinigameSoundSet;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
@Metadata(d1 = {"\u0000\u0083\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u001f\u0018\u0000 M2\u00020\u0001:\u0003KLMB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u0005H\u0016J\u0012\u0010&\u001a\u00020\"2\b\u0010'\u001a\u0004\u0018\u00010\u0012H\u0002J\u0010\u0010(\u001a\u00020\"2\u0006\u0010'\u001a\u00020\u0012H\u0002J\u0010\u0010)\u001a\u00020\"2\u0006\u0010*\u001a\u00020\u0012H\u0002J\u0010\u0010+\u001a\u00020\"2\u0006\u0010*\u001a\u00020\u0012H\u0002J\u0010\u0010,\u001a\u00020\"2\u0006\u0010-\u001a\u00020\u0005H\u0002J\b\u0010.\u001a\u00020\"H\u0002J\u0012\u0010/\u001a\u00020\"2\b\u00100\u001a\u0004\u0018\u000101H\u0002J\u001e\u00102\u001a\u00020\"2\f\b\u0001\u00103\u001a\u00020\u0005:\u0002\b42\u0006\u00105\u001a\u00020\u0005H\u0002J\u0010\u00106\u001a\u00020\"2\u0006\u00107\u001a\u00020\u0005H\u0002J'\u00108\u001a\u00020\"2\u000e\b\u0001\u00109\u001a\u0004\u0018\u00010\u0005:\u0002\b42\b\b\u0002\u0010:\u001a\u00020\u001aH\u0002¢\u0006\u0002\u0010;J\u0010\u0010<\u001a\u00020\"2\u0006\u0010=\u001a\u00020\u0014H\u0002J\u001e\u0010>\u001a\u00020\"2\f\b\u0001\u0010?\u001a\u00020\u0005:\u0002\b42\u0006\u00105\u001a\u00020\u0005H\u0002J\b\u0010@\u001a\u00020\"H\u0002J\u001e\u0010A\u001a\u00020\"2\u0006\u0010B\u001a\u00020\u00142\f\u0010C\u001a\b\u0012\u0004\u0012\u00020\"0DH\u0002J\b\u0010E\u001a\u00020\"H\u0002J\u0010\u0010F\u001a\u00020\"2\u0006\u0010G\u001a\u00020\u001aH\u0016J\u0010\u0010H\u001a\u00020\"2\u0006\u0010I\u001a\u00020JH\u0016R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010 ¨\u0006N"}, d2 = {"Lcom/arizonagames/feature/minigames/cupgame/CupGameScreen;", "Lru/mrlargha/commonui/core/SAMPUIElement;", "targetActivity", "Landroid/app/Activity;", "backendID", "", "<init>", "(Landroid/app/Activity;I)V", "binding", "Lcom/arizonagames/feature/minigames/cupgame/databinding/CupGameScreenBinding;", "context", "Landroid/content/Context;", "kotlin.jvm.PlatformType", "handler", "Landroid/os/Handler;", RemoteConfigConstants.ResponseFieldKey.STATE, "Lcom/arizonagames/feature/minigames/cupgame/CupGameScreen$State;", "round", "Lcom/arizonagames/feature/minigames/cupgame/model/CupRound;", "gameId", "", "chosen", "Ljava/lang/Integer;", "phaseEndsAt", "resultShownAt", "closeSent", "", "generation", "sounds", "Lru/mrlargha/commonui/utils/MinigameSoundPlayer;", DonateAuctionLotsAdapter.PAYLOAD_TICK, "com/arizonagames/feature/minigames/cupgame/CupGameScreen$tick$1", "Lcom/arizonagames/feature/minigames/cupgame/CupGameScreen$tick$1;", "onBackendMessageHandled", "", "data", "", "subId", "onRound", "next", "startRound", "startShuffle", UpdateServiceContract.BundleKey.CURRENT, "startChoose", "onCupTapped", "position", "onChooseTimeout", "onResult", "dto", "Lcom/arizonagames/feature/minigames/cupgame/CupResultDto;", "finish", "hint", "Landroidx/annotation/StringRes;", "color", "showLights", "completed", "showTimer", Constants.ScionAnalytics.PARAM_LABEL, "hideBlock", "(Ljava/lang/Integer;Z)V", "showTimerValue", "leftMs", "showHint", "text", "sendClose", "postGuarded", "delayMs", "block", "Lkotlin/Function0;", "stopTimers", "setVisibility", "visible", "onRemovedFromStore", "reason", "Lru/mrlargha/commonui/core/cache/UIElementEvictionReason;", "State", "Spawner", "Companion", "cup-game"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class CupGameScreen extends SAMPUIElement {
    @Deprecated
    public static final long NEXT_ROUND_PAUSE_MS = 1000;
    @Deprecated
    public static final long TICK_MS = 100;
    @Deprecated
    public static final long WRONG_REVEAL_DELAY_MS = 600;
    private final CupGameScreenBinding binding;
    private Integer chosen;
    private boolean closeSent;
    private final Context context;
    private long gameId;
    private int generation;
    private final Handler handler;
    private long phaseEndsAt;
    private long resultShownAt;
    private CupRound round;
    private final MinigameSoundPlayer sounds;
    private State state;
    private final CupGameScreen$tick$1 tick;
    private static final Companion Companion = new Companion(null);
    private static final int HINT_NORMAL = -1;
    private static final int HINT_CORRECT = Color.rgb(178, 255, 96);
    private static final int HINT_WRONG = Color.rgb(255, 66, 69);
    private static final int LIGHT_ON = Color.rgb(178, 255, 96);
    private static final int LIGHT_OFF = Color.argb(89, 255, 255, 255);
    private static final int OUTLINE_PICK = Color.rgb(248, 215, 118);
    private static final int OUTLINE_CORRECT = Color.rgb((int) TsExtractor.TS_STREAM_TYPE_E_AC3, 230, 164);
    private static final int OUTLINE_WRONG = Color.rgb(255, 66, 69);

    public CupGameScreen(Activity targetActivity, int i) {
        super(targetActivity, i);
        Intrinsics.checkNotNullParameter(targetActivity, "targetActivity");
        CupGameScreenBinding inflate = CupGameScreenBinding.inflate(targetActivity.getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        this.context = inflate.getRoot().getContext();
        this.handler = new Handler(Looper.getMainLooper());
        this.state = State.IDLE;
        MinigameSoundPlayer minigameSoundPlayer = new MinigameSoundPlayer();
        minigameSoundPlayer.useSoundSet(targetActivity, new MinigameSoundSet(Integer.valueOf(R.raw.cup_game_music), null, null, null, null, null, null, null, CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.raw.cup_game_start), Integer.valueOf(R.raw.cup_game_lower), Integer.valueOf(R.raw.cup_game_move), Integer.valueOf(R.raw.cup_game_lift), Integer.valueOf(R.raw.cup_game_success), Integer.valueOf(R.raw.cup_game_fail)}), LauncherApkNetworkPolicy.IPV6_UNIQUE_LOCAL_MASK, null));
        this.sounds = minigameSoundPlayer;
        this.tick = new Runnable() {
            @Override
            public void run() {
                CupGameScreen.State state;
                long j;
                CupGameScreen.State state2;
                Handler handler;
                CupGameScreen.State state3;
                state = CupGameScreen.this.state;
                if (state != CupGameScreen.State.SHOW) {
                    state3 = CupGameScreen.this.state;
                    if (state3 != CupGameScreen.State.CHOOSE) {
                        return;
                    }
                }
                j = CupGameScreen.this.phaseEndsAt;
                long coerceAtLeast = RangesKt.coerceAtLeast(j - SystemClock.uptimeMillis(), 0L);
                CupGameScreen.this.showTimerValue(coerceAtLeast);
                state2 = CupGameScreen.this.state;
                if (state2 != CupGameScreen.State.CHOOSE || coerceAtLeast != 0) {
                    handler = CupGameScreen.this.handler;
                    handler.postDelayed(this, 100L);
                    return;
                }
                CupGameScreen.this.onChooseTimeout();
            }
        };
        FrameLayout root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        SAMPUIElement.addViewToConstraintLayout$default(this, root, -1, -1, false, 8, null);
        inflate.cupGameTable.setListener(new AnonymousClass1());
        inflate.cupGameClose.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                CupGameScreen.this.sendClose();
            }
        });
        inflate.cupGameFinishClose.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                CupGameScreen.this.sendClose();
            }
        });
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/arizonagames/feature/minigames/cupgame/CupGameScreen$State;", "", "<init>", "(Ljava/lang/String;I)V", "IDLE", "SHOW", "SHUFFLE", "CHOOSE", "WAIT_RESULT", "BETWEEN_ROUNDS", "FINAL", "cup-game"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class State {
        private static final EnumEntries $ENTRIES;
        private static final State[] $VALUES;
        public static final State IDLE = new State("IDLE", 0);
        public static final State SHOW = new State("SHOW", 1);
        public static final State SHUFFLE = new State("SHUFFLE", 2);
        public static final State CHOOSE = new State("CHOOSE", 3);
        public static final State WAIT_RESULT = new State("WAIT_RESULT", 4);
        public static final State BETWEEN_ROUNDS = new State("BETWEEN_ROUNDS", 5);
        public static final State FINAL = new State("FINAL", 6);

        private static final State[] $values() {
            return new State[]{IDLE, SHOW, SHUFFLE, CHOOSE, WAIT_RESULT, BETWEEN_ROUNDS, FINAL};
        }

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        static {
            State[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private State(String str, int i) {
        }
    }

    @Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
    static final class AnonymousClass1 implements CupTableView.Listener, FunctionAdapter {
        AnonymousClass1() {
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof CupTableView.Listener) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override
        public final Function<?> getFunctionDelegate() {
            return new FunctionReferenceImpl(1, CupGameScreen.this, CupGameScreen.class, "onCupTapped", "onCupTapped(I)V", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override
        public final void onCupTapped(int i) {
            CupGameScreen.this.onCupTapped(i);
        }
    }

    @Override
    public void onBackendMessageHandled(String data, int i) {
        Intrinsics.checkNotNullParameter(data, "data");
        Object obj = null;
        if (i == 0) {
            CupRound.Companion companion = CupRound.Companion;
            if (MapperKt.isJsonValid(data) && !Intrinsics.areEqual(data, AbstractJsonLexerKt.NULL) && !Intrinsics.areEqual(data, "{}") && data.length() != 0) {
                try {
                    obj = MapperKt.getGson().fromJson(data, (Class<Object>) CupRoundDto.class);
                } catch (JsonParseException unused) {
                }
            }
            onRound(companion.from((CupRoundDto) obj));
        } else if (i != 1) {
        } else {
            if (MapperKt.isJsonValid(data) && !Intrinsics.areEqual(data, AbstractJsonLexerKt.NULL) && !Intrinsics.areEqual(data, "{}") && data.length() != 0) {
                try {
                    obj = MapperKt.getGson().fromJson(data, (Class<Object>) CupResultDto.class);
                } catch (JsonParseException unused2) {
                }
            }
            onResult((CupResultDto) obj);
        }
    }

    private final void onRound(final CupRound cupRound) {
        if (cupRound == null) {
            return;
        }
        CupRound cupRound2 = this.round;
        if (this.state == State.BETWEEN_ROUNDS && cupRound2 != null && cupRound.getGameId() == cupRound2.getGameId() && cupRound.getRound() > cupRound2.getRound()) {
            long coerceAtLeast = RangesKt.coerceAtLeast((this.resultShownAt + 1000) - SystemClock.uptimeMillis(), 0L);
            stopTimers();
            postGuarded(coerceAtLeast, new Function0() {
                @Override
                public final Object invoke() {
                    return CupGameScreen.onRound$lambda$0(CupGameScreen.this, cupRound);
                }
            });
            return;
        }
        stopTimers();
        startRound(cupRound);
    }

    static final Unit onRound$lambda$0(CupGameScreen cupGameScreen, CupRound cupRound) {
        cupGameScreen.startRound(cupRound);
        return Unit.INSTANCE;
    }

    private final void startRound(final CupRound cupRound) {
        if (cupRound.getRound() == 1 || cupRound.getGameId() != this.gameId) {
            this.closeSent = false;
        }
        this.round = cupRound;
        this.gameId = cupRound.getGameId();
        this.chosen = null;
        CustomCardView cupGameFinishClose = this.binding.cupGameFinishClose;
        Intrinsics.checkNotNullExpressionValue(cupGameFinishClose, "cupGameFinishClose");
        cupGameFinishClose.setVisibility(8);
        this.binding.cupGameRoundValue.setText(this.context.getString(R.string.cup_game_round_value, Integer.valueOf(cupRound.getRound()), Integer.valueOf(cupRound.getRounds())));
        showLights(cupRound.getRound() - 1);
        this.sounds.startMusic();
        if (cupRound.getRound() == 1) {
            this.sounds.playSound(R.raw.cup_game_start);
        }
        this.state = State.SHOW;
        final CupTableView cupGameTable = this.binding.cupGameTable;
        Intrinsics.checkNotNullExpressionValue(cupGameTable, "cupGameTable");
        cupGameTable.resetCups(cupRound.getStartPosition());
        CupTableView.lift$default(cupGameTable, cupRound.getStartPosition(), true, 0L, 4, null);
        this.phaseEndsAt = SystemClock.uptimeMillis() + cupRound.getShowMs();
        showTimer$default(this, Integer.valueOf(R.string.cup_game_before_start), false, 2, null);
        showHint(R.string.cup_game_hint_show, HINT_NORMAL);
        this.handler.post(this.tick);
        postGuarded(RangesKt.coerceAtLeast(cupRound.getShowMs() - 320, 0L), new Function0() {
            @Override
            public final Object invoke() {
                return CupGameScreen.startRound$lambda$0(CupTableView.this, cupRound, this);
            }
        });
        postGuarded(cupRound.getShowMs(), new Function0() {
            @Override
            public final Object invoke() {
                return CupGameScreen.startRound$lambda$1(CupGameScreen.this, cupRound);
            }
        });
    }

    static final Unit startRound$lambda$0(CupTableView cupTableView, CupRound cupRound, CupGameScreen cupGameScreen) {
        CupTableView.lift$default(cupTableView, cupRound.getStartPosition(), false, 0L, 4, null);
        cupGameScreen.sounds.playSound(R.raw.cup_game_lower);
        return Unit.INSTANCE;
    }

    static final Unit startRound$lambda$1(CupGameScreen cupGameScreen, CupRound cupRound) {
        cupGameScreen.startShuffle(cupRound);
        return Unit.INSTANCE;
    }

    private final void startShuffle(final CupRound cupRound) {
        this.state = State.SHUFFLE;
        this.handler.removeCallbacks(this.tick);
        showTimer$default(this, null, false, 2, null);
        showHint(R.string.cup_game_hint_shuffle, HINT_NORMAL);
        CupTableView cupGameTable = this.binding.cupGameTable;
        Intrinsics.checkNotNullExpressionValue(cupGameTable, "cupGameTable");
        cupGameTable.setShardVisible(false);
        final int i = this.generation;
        cupGameTable.shuffle(cupRound.getSwaps(), cupRound.getSwapMs(), new Function0() {
            @Override
            public final Object invoke() {
                return CupGameScreen.startShuffle$lambda$0(i, this, cupRound);
            }
        });
        long coerceAtLeast = RangesKt.coerceAtLeast(cupRound.getSwapMs(), 120L);
        Iterator<Integer> it = CollectionsKt.getIndices(cupRound.getSwaps()).iterator();
        while (it.hasNext()) {
            postGuarded(((IntIterator) it).nextInt() * coerceAtLeast, new Function0() {
                @Override
                public final Object invoke() {
                    Unit startShuffle$lambda$1$0;
                    startShuffle$lambda$1$0 = CupGameScreen.startShuffle$lambda$1$0(CupGameScreen.this);
                    return startShuffle$lambda$1$0;
                }
            });
        }
    }

    static final Unit startShuffle$lambda$0(int i, CupGameScreen cupGameScreen, CupRound cupRound) {
        if (i == cupGameScreen.generation) {
            cupGameScreen.startChoose(cupRound);
        }
        return Unit.INSTANCE;
    }

    public static final Unit startShuffle$lambda$1$0(CupGameScreen cupGameScreen) {
        cupGameScreen.sounds.playSound(R.raw.cup_game_move);
        return Unit.INSTANCE;
    }

    private final void startChoose(CupRound cupRound) {
        this.state = State.CHOOSE;
        this.phaseEndsAt = SystemClock.uptimeMillis() + cupRound.getChooseMs();
        showTimer$default(this, Integer.valueOf(R.string.cup_game_before_choice), false, 2, null);
        showHint(R.string.cup_game_hint_choose, HINT_NORMAL);
        this.binding.cupGameTable.setChoosingEnabled(true);
        this.handler.post(this.tick);
    }

    public final void onCupTapped(int i) {
        CupRound cupRound = this.round;
        if (cupRound != null && this.state == State.CHOOSE) {
            this.state = State.WAIT_RESULT;
            this.chosen = Integer.valueOf(i);
            this.handler.removeCallbacks(this.tick);
            this.binding.cupGameTable.setChoosingEnabled(false);
            this.binding.cupGameTable.setOutline(i, Integer.valueOf(OUTLINE_PICK));
            this.sounds.playSound(R.raw.cup_game_lift);
            String json = MapperKt.getGson().toJson(new CupPickDto(cupRound.getGameId(), cupRound.getRound(), i));
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            notifyClick(0, 1, json);
        }
    }

    public final void onChooseTimeout() {
        CupRound cupRound = this.round;
        if (cupRound != null && this.state == State.CHOOSE) {
            this.state = State.WAIT_RESULT;
            this.binding.cupGameTable.setChoosingEnabled(false);
            String json = MapperKt.getGson().toJson(new CupTimeoutDto(cupRound.getGameId(), cupRound.getRound()));
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            notifyClick(0, 2, json);
        }
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void onResult(com.arizonagames.feature.minigames.cupgame.CupResultDto r11) {
        /*
            Method dump skipped, instructions count: 319
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizonagames.feature.minigames.cupgame.CupGameScreen.onResult(com.arizonagames.feature.minigames.cupgame.CupResultDto):void");
    }

    static final Unit onResult$lambda$2(CupTableView cupTableView, int i) {
        CupTableView.lift$default(cupTableView, i, true, 0L, 4, null);
        return Unit.INSTANCE;
    }

    private final void finish(int i, int i2) {
        this.state = State.FINAL;
        showHint(i, i2);
        CustomCardView cupGameFinishClose = this.binding.cupGameFinishClose;
        Intrinsics.checkNotNullExpressionValue(cupGameFinishClose, "cupGameFinishClose");
        cupGameFinishClose.setVisibility(0);
    }

    private final void showLights(int i) {
        int i2 = 0;
        for (Object obj : CollectionsKt.listOf((Object[]) new CustomCardView[]{this.binding.cupGameLight1, this.binding.cupGameLight2, this.binding.cupGameLight3})) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ((CustomCardView) obj).setBackground(i2 < i ? LIGHT_ON : LIGHT_OFF);
            i2 = i3;
        }
    }

    static void showTimer$default(CupGameScreen cupGameScreen, Integer num, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        cupGameScreen.showTimer(num, z);
    }

    private final void showTimer(Integer num, boolean z) {
        LinearLayout cupGameTimerBlock = this.binding.cupGameTimerBlock;
        Intrinsics.checkNotNullExpressionValue(cupGameTimerBlock, "cupGameTimerBlock");
        cupGameTimerBlock.setVisibility(!z ? 0 : 8);
        CupGameScreenBinding cupGameScreenBinding = this.binding;
        if (num == null) {
            cupGameScreenBinding.cupGameTimerLabel.setText(R.string.cup_game_shuffling);
            TextView cupGameTimerValue = this.binding.cupGameTimerValue;
            Intrinsics.checkNotNullExpressionValue(cupGameTimerValue, "cupGameTimerValue");
            cupGameTimerValue.setVisibility(8);
            return;
        }
        cupGameScreenBinding.cupGameTimerLabel.setText(num.intValue());
        TextView cupGameTimerValue2 = this.binding.cupGameTimerValue;
        Intrinsics.checkNotNullExpressionValue(cupGameTimerValue2, "cupGameTimerValue");
        cupGameTimerValue2.setVisibility(0);
        showTimerValue(RangesKt.coerceAtLeast(this.phaseEndsAt - SystemClock.uptimeMillis(), 0L));
    }

    public final void showTimerValue(long j) {
        int ceil = (int) Math.ceil(j / 1000.0d);
        String string = this.context.getString(R.string.cup_game_timer_value, Integer.valueOf(ceil / 60), Integer.valueOf(ceil % 60));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        CharSequence text = this.binding.cupGameTimerValue.getText();
        if (Intrinsics.areEqual(text != null ? text.toString() : null, string)) {
            return;
        }
        this.binding.cupGameTimerValue.setText(string);
    }

    private final void showHint(int i, int i2) {
        this.binding.cupGameHint.setText(i);
        this.binding.cupGameHint.setTextColor(i2);
    }

    public final void sendClose() {
        if (this.state == State.IDLE || this.closeSent) {
            return;
        }
        this.closeSent = true;
        String str = this.state == State.FINAL ? "finished" : "cancelled";
        stopTimers();
        this.binding.cupGameTable.stop();
        String json = MapperKt.getGson().toJson(new CupCloseDto(this.gameId, str));
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        notifyClick(0, 0, json);
    }

    private final void postGuarded(long j, final Function0<Unit> function0) {
        final int i = this.generation;
        this.handler.postDelayed(new Runnable() {
            @Override
            public final void run() {
                CupGameScreen.postGuarded$lambda$0(i, this, function0);
            }
        }, j);
    }

    static final void postGuarded$lambda$0(int i, CupGameScreen cupGameScreen, Function0 function0) {
        if (i == cupGameScreen.generation) {
            function0.invoke();
        }
    }

    private final void stopTimers() {
        this.generation++;
        this.handler.removeCallbacksAndMessages(null);
    }

    @Override
    public void setVisibility(boolean z) {
        super.setVisibility(z);
        if (z) {
            return;
        }
        stopTimers();
        this.sounds.stopMusic();
        this.binding.cupGameTable.stop();
        this.state = State.IDLE;
        this.round = null;
    }

    @Override
    public void onRemovedFromStore(UIElementEvictionReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        stopTimers();
        this.sounds.release();
        this.binding.cupGameTable.stop();
        super.onRemovedFromStore(reason);
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/arizonagames/feature/minigames/cupgame/CupGameScreen$Spawner;", "Lru/mrlargha/commonui/core/UIElementAbstractSpawner;", "<init>", "()V", "create", "Lru/mrlargha/commonui/core/SAMPUIElement;", "targetActivity", "Landroid/app/Activity;", "backendID", "", "correctIds", "", "Lru/mrlargha/commonui/core/UIElementID;", "getCorrectIds", "()Ljava/util/Set;", "cup-game"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Spawner extends UIElementAbstractSpawner {
        private final Set<UIElementID> correctIds = SetsKt.setOf(UIElementID.ARIZONA_CUP_GAME);

        @Override
        public SAMPUIElement create(Activity targetActivity, int i) {
            Intrinsics.checkNotNullParameter(targetActivity, "targetActivity");
            return new CupGameScreen(targetActivity, i);
        }

        @Override
        public Set<UIElementID> getCorrectIds() {
            return this.correctIds;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0011\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\tX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u000e\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0010\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000bR\u0011\u0010\u0012\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000bR\u0011\u0010\u0014\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000bR\u0011\u0010\u0016\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000bR\u0011\u0010\u0018\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/arizonagames/feature/minigames/cupgame/CupGameScreen$Companion;", "", "<init>", "()V", "TICK_MS", "", "NEXT_ROUND_PAUSE_MS", "WRONG_REVEAL_DELAY_MS", "HINT_NORMAL", "", "getHINT_NORMAL", "()I", "HINT_CORRECT", "getHINT_CORRECT", "HINT_WRONG", "getHINT_WRONG", "LIGHT_ON", "getLIGHT_ON", "LIGHT_OFF", "getLIGHT_OFF", "OUTLINE_PICK", "getOUTLINE_PICK", "OUTLINE_CORRECT", "getOUTLINE_CORRECT", "OUTLINE_WRONG", "getOUTLINE_WRONG", "cup-game"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int getHINT_NORMAL() {
            return CupGameScreen.HINT_NORMAL;
        }

        public final int getHINT_CORRECT() {
            return CupGameScreen.HINT_CORRECT;
        }

        public final int getHINT_WRONG() {
            return CupGameScreen.HINT_WRONG;
        }

        public final int getLIGHT_ON() {
            return CupGameScreen.LIGHT_ON;
        }

        public final int getLIGHT_OFF() {
            return CupGameScreen.LIGHT_OFF;
        }

        public final int getOUTLINE_PICK() {
            return CupGameScreen.OUTLINE_PICK;
        }

        public final int getOUTLINE_CORRECT() {
            return CupGameScreen.OUTLINE_CORRECT;
        }

        public final int getOUTLINE_WRONG() {
            return CupGameScreen.OUTLINE_WRONG;
        }
    }
}

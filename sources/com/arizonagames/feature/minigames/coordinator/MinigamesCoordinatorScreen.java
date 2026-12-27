package com.arizonagames.feature.minigames.coordinator;

import android.app.Activity;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.arizonagames.feature.minigames.conesorting.ConeSortingConfig;
import com.arizonagames.feature.minigames.conesorting.ConeSortingView;
import com.arizonagames.feature.minigames.firematch.FireMatchConfig;
import com.arizonagames.feature.minigames.firematch.FireMatchView;
import com.arizonagames.feature.minigames.powersequence.PowerSequenceConfig;
import com.arizonagames.feature.minigames.powersequence.PowerSequenceView;
import com.arizonagames.feature.minigames.safetynumbers.SafetyNumbersConfig;
import com.arizonagames.feature.minigames.safetynumbers.SafetyNumbersView;
import com.arizonagames.feature.minigames.wireconnection.WireConnectionConfig;
import com.arizonagames.feature.minigames.wireconnection.WireConnectionView;
import com.google.android.gms.common.Scopes;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;
import ru.mrlargha.commonui.core.SAMPUIElement;
import ru.mrlargha.commonui.core.UIElementAbstractSpawner;
import ru.mrlargha.commonui.core.UIElementID;
import ru.mrlargha.commonui.core.cache.UIElementEvictionReason;
import ru.mrlargha.commonui.minigames.Minigame;
import ru.mrlargha.commonui.utils.MinigameSoundPlayer;
import ru.mrlargha.commonui.utils.MinigameSoundSet;
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u0000 52\u00020\u0001:\u00042345B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0005H\u0016J\u0010\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u0013H\u0016J\b\u0010\u001b\u001a\u00020\u0013H\u0016J\u0010\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u0013H\u0016J)\u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010\"\u001a\u00020\u00152\u0006\u0010#\u001a\u00020\u00052\b\u0010$\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0002\u0010%J\u0010\u0010&\u001a\u00020\u00132\u0006\u0010'\u001a\u00020!H\u0002J\"\u0010(\u001a\u00020\u00132\u0006\u0010)\u001a\u00020\u00112\u0006\u0010*\u001a\u00020\u00192\b\b\u0002\u0010+\u001a\u00020\u0019H\u0002J\b\u0010,\u001a\u00020\u0013H\u0002J\b\u0010-\u001a\u00020\u0013H\u0002J\b\u0010.\u001a\u00020\u0013H\u0002J\u0018\u0010/\u001a\u00020\u00132\u0006\u00100\u001a\u00020\u000b2\u0006\u00101\u001a\u00020\u0019H\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00066"}, d2 = {"Lcom/arizonagames/feature/minigames/coordinator/MinigamesCoordinatorScreen;", "Lru/mrlargha/commonui/core/SAMPUIElement;", "targetActivity", "Landroid/app/Activity;", "backendID", "", "<init>", "(Landroid/app/Activity;I)V", "host", "Landroid/widget/FrameLayout;", "terminalInputBlocker", "Landroid/view/View;", "sharedSoundPlayer", "Lru/mrlargha/commonui/utils/MinigameSoundPlayer;", "generation", "", "currentAttempt", "Lcom/arizonagames/feature/minigames/coordinator/MinigamesCoordinatorScreen$Attempt;", "onBackendMessageHandled", "", "data", "", "subId", "setVisibility", "visible", "", "onEnterHiddenCache", "onLeaveHiddenCache", "onRemovedFromStore", "reason", "Lru/mrlargha/commonui/core/cache/UIElementEvictionReason;", "removeAllChildren", "createProfile", "Lcom/arizonagames/feature/minigames/coordinator/MinigamesCoordinatorScreen$GameProfile;", MinigamesCoordinatorScreen.GAME_ID_KEY, "visualType", MinigamesCoordinatorScreen.SEED_KEY, "(Ljava/lang/String;ILjava/lang/Integer;)Lcom/arizonagames/feature/minigames/coordinator/MinigamesCoordinatorScreen$GameProfile;", "replaceAttempt", Scopes.PROFILE, "finishAttempt", "attempt", "success", "closeLocally", "discardCurrentAttempt", "installTerminalInputBlocker", "removeTerminalInputBlocker", "setDescendantsInteractive", "view", "enabled", "Attempt", "GameProfile", "Spawner", "Companion", "coordinator"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class MinigamesCoordinatorScreen extends SAMPUIElement {
    private static final int CLICK_INDEX = 0;
    private static final int DEFAULT_VISUAL_TYPE = 0;
    private static final String FAIL_RESULT = "fail";
    private static final int FINISH_SUB_ID = 1;
    private static final String GAME_ID_KEY = "gameId";
    private static final int INITIALIZE_SUB_ID = 1;
    private static final String MOVES_KEY = "moves";
    private static final String RESULT_KEY = "result";
    private static final String SEED_KEY = "seed";
    private static final String SUCCESS_RESULT = "success";
    private static final String TAG = "MinigamesCoordinator";
    private static final String VISUAL_TYPE_KEY = "type";
    private Attempt currentAttempt;
    private long generation;
    private final FrameLayout host;
    private final MinigameSoundPlayer sharedSoundPlayer;
    private final View terminalInputBlocker;
    private static final Companion Companion = new Companion(null);
    private static final Map<String, MinigameType> PROFILE_TYPE_BY_GAME_ID = MapsKt.mapOf(TuplesKt.to("wireConnectionGame", MinigameType.wireConnectionGame), TuplesKt.to("sequenceMemoryGame", MinigameType.sequenceMemoryGame), TuplesKt.to("matchThreeGame", MinigameType.matchThreeGame), TuplesKt.to("itemsSortGame", MinigameType.itemsSortGame), TuplesKt.to("shulteGame", MinigameType.shulteGame));

    @Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
    public static final class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MinigameType.values().length];
            try {
                iArr[MinigameType.wireConnectionGame.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MinigameType.sequenceMemoryGame.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MinigameType.matchThreeGame.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[MinigameType.itemsSortGame.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[MinigameType.shulteGame.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static final boolean setDescendantsInteractive$lambda$0(View view, MotionEvent motionEvent) {
        return true;
    }

    public MinigamesCoordinatorScreen(Activity targetActivity, int i) {
        super(targetActivity, i);
        Intrinsics.checkNotNullParameter(targetActivity, "targetActivity");
        Activity activity = targetActivity;
        FrameLayout frameLayout = new FrameLayout(activity);
        frameLayout.setId(View.generateViewId());
        frameLayout.setBackgroundColor(0);
        this.host = frameLayout;
        View view = new View(activity);
        view.setBackgroundColor(0);
        view.setClickable(true);
        view.setFocusableInTouchMode(true);
        view.setOnKeyListener(new View.OnKeyListener() {
            @Override
            public final boolean onKey(View view2, int i2, KeyEvent keyEvent) {
                boolean terminalInputBlocker$lambda$0$0;
                terminalInputBlocker$lambda$0$0 = MinigamesCoordinatorScreen.terminalInputBlocker$lambda$0$0(view2, i2, keyEvent);
                return terminalInputBlocker$lambda$0$0;
            }
        });
        this.terminalInputBlocker = view;
        this.sharedSoundPlayer = new MinigameSoundPlayer();
        SAMPUIElement.addViewToConstraintLayout$default(this, frameLayout, -1, -1, false, 8, null);
    }

    public static final boolean terminalInputBlocker$lambda$0$0(View view, int i, KeyEvent keyEvent) {
        return Companion.isTerminalInputKey(i);
    }

    @Override
    public void onBackendMessageHandled(String data, int i) {
        Object m9987constructorimpl;
        String optString;
        Intrinsics.checkNotNullParameter(data, "data");
        if (i != 1) {
            Log.w(TAG, "Ignoring unknown minigame initialize subId=" + i);
            return;
        }
        discardCurrentAttempt();
        try {
            Result.Companion companion = Result.Companion;
            MinigamesCoordinatorScreen minigamesCoordinatorScreen = this;
            m9987constructorimpl = Result.m9987constructorimpl(new JSONObject(data));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            m9987constructorimpl = Result.m9987constructorimpl(ResultKt.createFailure(th));
        }
        Integer num = null;
        if (Result.m9993isFailureimpl(m9987constructorimpl)) {
            m9987constructorimpl = null;
        }
        JSONObject jSONObject = (JSONObject) m9987constructorimpl;
        String obj = (jSONObject == null || (optString = jSONObject.optString(GAME_ID_KEY)) == null) ? null : StringsKt.trim((CharSequence) optString).toString();
        if (obj == null) {
            obj = "";
        }
        int optInt = jSONObject != null ? jSONObject.optInt("type", 0) : 0;
        if (jSONObject != null) {
            Integer valueOf = Integer.valueOf(jSONObject.optInt(SEED_KEY, 0));
            if (valueOf.intValue() > 0) {
                num = valueOf;
            }
        }
        if (StringsKt.isBlank(obj)) {
            Log.w(TAG, "Ignoring blank minigame gameId");
            return;
        }
        GameProfile createProfile = createProfile(obj, optInt, num);
        if (createProfile == null) {
            Log.w(TAG, "Ignoring unsupported minigame gameId=" + obj);
        } else {
            replaceAttempt(createProfile);
        }
    }

    @Override
    public void setVisibility(boolean z) {
        super.setVisibility(z);
        Attempt attempt = this.currentAttempt;
        if (attempt == null) {
            return;
        }
        if (z) {
            if (attempt.getTerminal()) {
                return;
            }
            attempt.getMinigame().resumeGame();
            this.sharedSoundPlayer.startMusic();
            return;
        }
        this.sharedSoundPlayer.pauseMusic();
        if (attempt.getTerminal()) {
            discardCurrentAttempt();
        } else {
            attempt.getMinigame().pauseGame();
        }
    }

    @Override
    public void onEnterHiddenCache() {
        this.sharedSoundPlayer.pauseMusic();
        Attempt attempt = this.currentAttempt;
        if (attempt != null) {
            if (attempt.getTerminal()) {
                discardCurrentAttempt();
            } else {
                attempt.getMinigame().pauseGame();
            }
        }
    }

    @Override
    public void onLeaveHiddenCache() {
        Attempt attempt = this.currentAttempt;
        if (attempt == null || attempt.getTerminal()) {
            return;
        }
        attempt.getMinigame().resumeGame();
        this.sharedSoundPlayer.startMusic();
    }

    @Override
    public void onRemovedFromStore(UIElementEvictionReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        discardCurrentAttempt();
        this.sharedSoundPlayer.release();
        super.onRemovedFromStore(reason);
    }

    @Override
    public void removeAllChildren() {
        discardCurrentAttempt();
        this.host.removeAllViews();
    }

    private final GameProfile createProfile(String str, int i, Integer num) {
        Minigame wireConnectionView;
        MinigameType minigameType = PROFILE_TYPE_BY_GAME_ID.get(str);
        if (minigameType == null) {
            return null;
        }
        int i2 = WhenMappings.$EnumSwitchMapping$0[minigameType.ordinal()];
        if (i2 == 1) {
            wireConnectionView = new WireConnectionView(getTargetActivity(), null, WireConnectionConfig.Companion.forVisualType(i), this.sharedSoundPlayer, 2, null);
        } else if (i2 == 2) {
            wireConnectionView = new PowerSequenceView(getTargetActivity(), null, PowerSequenceConfig.Companion.forVisualType(i), this.sharedSoundPlayer, 2, null);
        } else if (i2 == 3) {
            wireConnectionView = new FireMatchView(getTargetActivity(), null, FireMatchConfig.Companion.forVisualType(i), this.sharedSoundPlayer, i == 1 ? num : null, 2, null);
        } else if (i2 == 4) {
            wireConnectionView = new ConeSortingView(getTargetActivity(), null, ConeSortingConfig.Companion.forVisualType(i), this.sharedSoundPlayer, 2, null);
        } else if (i2 != 5) {
            throw new NoWhenBranchMatchedException();
        } else {
            wireConnectionView = new SafetyNumbersView(getTargetActivity(), null, SafetyNumbersConfig.Companion.forVisualType(i), this.sharedSoundPlayer, 2, null);
        }
        return new GameProfile(minigameType, wireConnectionView, MinigameSoundsKt.minigameSoundSet(minigameType, i));
    }

    private final void replaceAttempt(GameProfile gameProfile) {
        Minigame minigame = gameProfile.getMinigame();
        MinigameType type = gameProfile.getType();
        long j = this.generation + 1;
        this.generation = j;
        final Attempt attempt = new Attempt(minigame, type, j, false, 8, null);
        this.currentAttempt = attempt;
        setDescendantsInteractive(gameProfile.getMinigame().getView(), true);
        gameProfile.getMinigame().setOnFinished(new Function1() {
            @Override
            public final Object invoke(Object obj) {
                return MinigamesCoordinatorScreen.replaceAttempt$lambda$0(MinigamesCoordinatorScreen.this, attempt, ((Boolean) obj).booleanValue());
            }
        });
        gameProfile.getMinigame().setOnCloseRequested(new Function0() {
            @Override
            public final Object invoke() {
                return MinigamesCoordinatorScreen.replaceAttempt$lambda$1(MinigamesCoordinatorScreen.this, attempt);
            }
        });
        this.sharedSoundPlayer.useSoundSet(getTargetActivity(), gameProfile.getSounds());
        this.host.addView(gameProfile.getMinigame().getView(), new FrameLayout.LayoutParams(-1, -1));
        gameProfile.getMinigame().restart();
        removeTerminalInputBlocker();
        if (!isOnScreen()) {
            setVisibility(true);
        }
        this.sharedSoundPlayer.startMusic();
        gameProfile.getMinigame().getView().setFocusableInTouchMode(true);
        gameProfile.getMinigame().getView().requestFocus();
    }

    static final Unit replaceAttempt$lambda$0(MinigamesCoordinatorScreen minigamesCoordinatorScreen, Attempt attempt, boolean z) {
        finishAttempt$default(minigamesCoordinatorScreen, attempt, z, false, 4, null);
        return Unit.INSTANCE;
    }

    static final Unit replaceAttempt$lambda$1(MinigamesCoordinatorScreen minigamesCoordinatorScreen, Attempt attempt) {
        minigamesCoordinatorScreen.finishAttempt(attempt, false, true);
        return Unit.INSTANCE;
    }

    static void finishAttempt$default(MinigamesCoordinatorScreen minigamesCoordinatorScreen, Attempt attempt, boolean z, boolean z2, int i, Object obj) {
        if ((i & 4) != 0) {
            z2 = false;
        }
        minigamesCoordinatorScreen.finishAttempt(attempt, z, z2);
    }

    private final void finishAttempt(Attempt attempt, boolean z, boolean z2) {
        if (this.currentAttempt == attempt && attempt.getGeneration() == this.generation && !attempt.getTerminal()) {
            attempt.setTerminal(true);
            attempt.getMinigame().setOnFinished(null);
            attempt.getMinigame().setOnCloseRequested(null);
            attempt.getMinigame().pauseGame();
            this.sharedSoundPlayer.stopMusic();
            setDescendantsInteractive(attempt.getMinigame().getView(), false);
            installTerminalInputBlocker();
            JSONObject put = new JSONObject().put(RESULT_KEY, z ? "success" : "fail");
            Minigame minigame = attempt.getMinigame();
            FireMatchView fireMatchView = minigame instanceof FireMatchView ? (FireMatchView) minigame : null;
            if (z && fireMatchView != null && fireMatchView.isSeeded()) {
                put.put(MOVES_KEY, fireMatchView.getMoves());
            }
            try {
                String jSONObject = put.toString();
                Intrinsics.checkNotNullExpressionValue(jSONObject, "toString(...)");
                notifyClick(0, 1, jSONObject);
            } finally {
                if (z2 && this.currentAttempt == attempt && attempt.getGeneration() == this.generation) {
                    setVisibility(false);
                }
            }
        }
    }

    private final void discardCurrentAttempt() {
        Attempt attempt = this.currentAttempt;
        if (attempt == null) {
            this.generation++;
            removeTerminalInputBlocker();
            return;
        }
        this.currentAttempt = null;
        this.generation++;
        attempt.getMinigame().setOnFinished(null);
        attempt.getMinigame().setOnCloseRequested(null);
        attempt.getMinigame().pauseGame();
        this.sharedSoundPlayer.stopMusic();
        this.host.removeView(attempt.getMinigame().getView());
        removeTerminalInputBlocker();
    }

    private final void installTerminalInputBlocker() {
        if (this.terminalInputBlocker.getParent() != null) {
            return;
        }
        this.host.addView(this.terminalInputBlocker, new FrameLayout.LayoutParams(-1, -1));
        this.terminalInputBlocker.requestFocus();
    }

    private final void removeTerminalInputBlocker() {
        ViewParent parent = this.terminalInputBlocker.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(this.terminalInputBlocker);
        }
    }

    private final void setDescendantsInteractive(View view, boolean z) {
        view.setEnabled(z);
        if (!z) {
            view.setClickable(false);
            view.setFocusable(false);
            view.setFocusableInTouchMode(false);
            view.setLongClickable(false);
            view.setOnClickListener(null);
            view.setOnLongClickListener(null);
            view.setOnTouchListener(new View.OnTouchListener() {
                @Override
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    return MinigamesCoordinatorScreen.setDescendantsInteractive$lambda$0(view2, motionEvent);
                }
            });
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
                setDescendantsInteractive(childAt, z);
            }
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\tHÆ\u0003J1\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0014\u0010\u001b\u001a\u00020\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020 HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006!"}, d2 = {"Lcom/arizonagames/feature/minigames/coordinator/MinigamesCoordinatorScreen$Attempt;", "", "minigame", "Lru/mrlargha/commonui/minigames/Minigame;", "type", "Lcom/arizonagames/feature/minigames/coordinator/MinigameType;", "generation", "", "terminal", "", "<init>", "(Lru/mrlargha/commonui/minigames/Minigame;Lcom/arizonagames/feature/minigames/coordinator/MinigameType;JZ)V", "getMinigame", "()Lru/mrlargha/commonui/minigames/Minigame;", "getType", "()Lcom/arizonagames/feature/minigames/coordinator/MinigameType;", "getGeneration", "()J", "getTerminal", "()Z", "setTerminal", "(Z)V", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "coordinator"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Attempt {
        private final long generation;
        private final Minigame minigame;
        private boolean terminal;
        private final MinigameType type;

        public static Attempt copy$default(Attempt attempt, Minigame minigame, MinigameType minigameType, long j, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                minigame = attempt.minigame;
            }
            if ((i & 2) != 0) {
                minigameType = attempt.type;
            }
            if ((i & 4) != 0) {
                j = attempt.generation;
            }
            if ((i & 8) != 0) {
                z = attempt.terminal;
            }
            boolean z2 = z;
            return attempt.copy(minigame, minigameType, j, z2);
        }

        public final Minigame component1() {
            return this.minigame;
        }

        public final MinigameType component2() {
            return this.type;
        }

        public final long component3() {
            return this.generation;
        }

        public final boolean component4() {
            return this.terminal;
        }

        public final Attempt copy(Minigame minigame, MinigameType type, long j, boolean z) {
            Intrinsics.checkNotNullParameter(minigame, "minigame");
            Intrinsics.checkNotNullParameter(type, "type");
            return new Attempt(minigame, type, j, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Attempt) {
                Attempt attempt = (Attempt) obj;
                return Intrinsics.areEqual(this.minigame, attempt.minigame) && this.type == attempt.type && this.generation == attempt.generation && this.terminal == attempt.terminal;
            }
            return false;
        }

        public int hashCode() {
            return (((((this.minigame.hashCode() * 31) + this.type.hashCode()) * 31) + Long.hashCode(this.generation)) * 31) + Boolean.hashCode(this.terminal);
        }

        public String toString() {
            Minigame minigame = this.minigame;
            MinigameType minigameType = this.type;
            long j = this.generation;
            return "Attempt(minigame=" + minigame + ", type=" + minigameType + ", generation=" + j + ", terminal=" + this.terminal + ")";
        }

        public Attempt(Minigame minigame, MinigameType type, long j, boolean z) {
            Intrinsics.checkNotNullParameter(minigame, "minigame");
            Intrinsics.checkNotNullParameter(type, "type");
            this.minigame = minigame;
            this.type = type;
            this.generation = j;
            this.terminal = z;
        }

        public Attempt(Minigame minigame, MinigameType minigameType, long j, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(minigame, minigameType, j, (i & 8) != 0 ? false : z);
        }

        public final Minigame getMinigame() {
            return this.minigame;
        }

        public final MinigameType getType() {
            return this.type;
        }

        public final long getGeneration() {
            return this.generation;
        }

        public final boolean getTerminal() {
            return this.terminal;
        }

        public final void setTerminal(boolean z) {
            this.terminal = z;
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/arizonagames/feature/minigames/coordinator/MinigamesCoordinatorScreen$GameProfile;", "", "type", "Lcom/arizonagames/feature/minigames/coordinator/MinigameType;", "minigame", "Lru/mrlargha/commonui/minigames/Minigame;", "sounds", "Lru/mrlargha/commonui/utils/MinigameSoundSet;", "<init>", "(Lcom/arizonagames/feature/minigames/coordinator/MinigameType;Lru/mrlargha/commonui/minigames/Minigame;Lru/mrlargha/commonui/utils/MinigameSoundSet;)V", "getType", "()Lcom/arizonagames/feature/minigames/coordinator/MinigameType;", "getMinigame", "()Lru/mrlargha/commonui/minigames/Minigame;", "getSounds", "()Lru/mrlargha/commonui/utils/MinigameSoundSet;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "coordinator"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class GameProfile {
        private final Minigame minigame;
        private final MinigameSoundSet sounds;
        private final MinigameType type;

        public static GameProfile copy$default(GameProfile gameProfile, MinigameType minigameType, Minigame minigame, MinigameSoundSet minigameSoundSet, int i, Object obj) {
            if ((i & 1) != 0) {
                minigameType = gameProfile.type;
            }
            if ((i & 2) != 0) {
                minigame = gameProfile.minigame;
            }
            if ((i & 4) != 0) {
                minigameSoundSet = gameProfile.sounds;
            }
            return gameProfile.copy(minigameType, minigame, minigameSoundSet);
        }

        public final MinigameType component1() {
            return this.type;
        }

        public final Minigame component2() {
            return this.minigame;
        }

        public final MinigameSoundSet component3() {
            return this.sounds;
        }

        public final GameProfile copy(MinigameType type, Minigame minigame, MinigameSoundSet minigameSoundSet) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(minigame, "minigame");
            return new GameProfile(type, minigame, minigameSoundSet);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof GameProfile) {
                GameProfile gameProfile = (GameProfile) obj;
                return this.type == gameProfile.type && Intrinsics.areEqual(this.minigame, gameProfile.minigame) && Intrinsics.areEqual(this.sounds, gameProfile.sounds);
            }
            return false;
        }

        public int hashCode() {
            int hashCode = ((this.type.hashCode() * 31) + this.minigame.hashCode()) * 31;
            MinigameSoundSet minigameSoundSet = this.sounds;
            return hashCode + (minigameSoundSet == null ? 0 : minigameSoundSet.hashCode());
        }

        public String toString() {
            MinigameType minigameType = this.type;
            Minigame minigame = this.minigame;
            return "GameProfile(type=" + minigameType + ", minigame=" + minigame + ", sounds=" + this.sounds + ")";
        }

        public GameProfile(MinigameType type, Minigame minigame, MinigameSoundSet minigameSoundSet) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(minigame, "minigame");
            this.type = type;
            this.minigame = minigame;
            this.sounds = minigameSoundSet;
        }

        public final MinigameType getType() {
            return this.type;
        }

        public final Minigame getMinigame() {
            return this.minigame;
        }

        public final MinigameSoundSet getSounds() {
            return this.sounds;
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/arizonagames/feature/minigames/coordinator/MinigamesCoordinatorScreen$Spawner;", "Lru/mrlargha/commonui/core/UIElementAbstractSpawner;", "<init>", "()V", "create", "Lru/mrlargha/commonui/core/SAMPUIElement;", "targetActivity", "Landroid/app/Activity;", "backendID", "", "correctIds", "", "Lru/mrlargha/commonui/core/UIElementID;", "getCorrectIds", "()Ljava/util/Set;", "coordinator"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Spawner extends UIElementAbstractSpawner {
        private final Set<UIElementID> correctIds = SetsKt.setOf(UIElementID.MINIGAMES_COORDINATOR);

        @Override
        public SAMPUIElement create(Activity targetActivity, int i) {
            Intrinsics.checkNotNullParameter(targetActivity, "targetActivity");
            return new MinigamesCoordinatorScreen(targetActivity, i);
        }

        @Override
        public Set<UIElementID> getCorrectIds() {
            return this.correctIds;
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0007H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/arizonagames/feature/minigames/coordinator/MinigamesCoordinatorScreen$Companion;", "", "<init>", "()V", "TAG", "", "INITIALIZE_SUB_ID", "", "FINISH_SUB_ID", "GAME_ID_KEY", "VISUAL_TYPE_KEY", "DEFAULT_VISUAL_TYPE", "SEED_KEY", "MOVES_KEY", "RESULT_KEY", "SUCCESS_RESULT", "FAIL_RESULT", "CLICK_INDEX", "PROFILE_TYPE_BY_GAME_ID", "", "Lcom/arizonagames/feature/minigames/coordinator/MinigameType;", "isTerminalInputKey", "", "keyCode", "coordinator"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean isTerminalInputKey(int i) {
            if (i == 62 || i == 66 || i == 96 || i == 99 || i == 111 || i == 160) {
                return true;
            }
            switch (i) {
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    return true;
                default:
                    return false;
            }
        }

        private Companion() {
        }
    }
}

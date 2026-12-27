package com.miami.game.core.settings.game_test;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.miami.game.core.settings.game_test.GameTestScriptRunner;
import com.miami.game.core.settings.game_test.GameTestStep;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.json.JSONArray;
import org.json.JSONObject;
@Metadata(d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u0000 _2\u00020\u0001:\u0004\\]^_B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u001dJ\u0006\u0010\u001e\u001a\u00020\u0019J\u000e\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u001dJ\u000e\u0010 \u001a\u00020\u00192\u0006\u0010!\u001a\u00020\fJ\u000e\u0010\"\u001a\u00020\u00192\u0006\u0010!\u001a\u00020\u000eJ\u0010\u0010#\u001a\u00020\u00192\u0006\u0010!\u001a\u00020\fH\u0002J\u0010\u0010$\u001a\u00020\u00192\u0006\u0010!\u001a\u00020\u000eH\u0002J\u001c\u0010%\u001a\u00020\u00192\f\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'H\u0082@¢\u0006\u0002\u0010)J\u0016\u0010*\u001a\u00020\u00192\u0006\u0010+\u001a\u00020,H\u0082@¢\u0006\u0002\u0010-J\u0016\u0010.\u001a\u00020\u00192\u0006\u0010+\u001a\u00020/H\u0082@¢\u0006\u0002\u00100J\u0016\u00101\u001a\u00020\u00192\u0006\u0010+\u001a\u000202H\u0082@¢\u0006\u0002\u00103J\u0016\u00104\u001a\u00020\u00192\u0006\u0010+\u001a\u000205H\u0082@¢\u0006\u0002\u00106J\u0016\u00107\u001a\u00020\u00192\u0006\u0010+\u001a\u000208H\u0082@¢\u0006\u0002\u00109J(\u0010:\u001a\u00020\u00192\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020>2\b\u0010?\u001a\u0004\u0018\u00010\u001dH\u0082@¢\u0006\u0002\u0010@J\u0018\u0010A\u001a\u0004\u0018\u00010\f2\u0006\u0010+\u001a\u000202H\u0082@¢\u0006\u0002\u00103JF\u0010A\u001a\u0004\u0018\u00010\f2\b\u0010B\u001a\u0004\u0018\u00010C2\u0006\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020E2\u0006\u0010G\u001a\u00020\u001d2\u0012\u0010H\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020E0IH\u0082@¢\u0006\u0002\u0010JJ\u0018\u0010K\u001a\u0004\u0018\u00010\u000e2\u0006\u0010+\u001a\u000205H\u0082@¢\u0006\u0002\u00106J\u0010\u0010L\u001a\u00020\u00192\u0006\u0010M\u001a\u00020NH\u0002J\u0010\u0010O\u001a\u00020\u00192\u0006\u0010P\u001a\u00020\u001dH\u0002J\b\u0010Q\u001a\u00020\u0019H\u0002J\u0018\u0010R\u001a\u00020\u00192\u0006\u0010M\u001a\u00020N2\u0006\u0010!\u001a\u00020\fH\u0002J\u0010\u0010S\u001a\u00020\u00192\u0006\u0010T\u001a\u00020EH\u0002J\u0018\u0010U\u001a\u00020E2\u0006\u0010+\u001a\u0002052\u0006\u0010!\u001a\u00020\u000eH\u0002J\u0010\u0010V\u001a\u00020\u001d2\u0006\u0010+\u001a\u000205H\u0002J\u0010\u0010W\u001a\u00020E2\u0006\u0010!\u001a\u00020\fH\u0002J\u0018\u0010X\u001a\u00020Y2\u0006\u0010Z\u001a\u00020\u001d2\u0006\u0010[\u001a\u00020YH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\u0017X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006`"}, d2 = {"Lcom/miami/game/core/settings/game_test/GameTestScriptRunner;", "", "runtime", "Lcom/miami/game/core/settings/game_test/GameTestRuntime;", "<init>", "(Lcom/miami/game/core/settings/game_test/GameTestRuntime;)V", "scope", "Lkotlinx/coroutines/CoroutineScope;", "activeJob", "Lkotlinx/coroutines/Job;", "recentBackendEvents", "Lkotlin/collections/ArrayDeque;", "Lcom/miami/game/core/settings/game_test/GameTestBackendEvent;", "recentVisibilityEvents", "Lcom/miami/game/core/settings/game_test/GameTestVisibilityEvent;", "pendingBackendMessageWaiters", "", "Lcom/miami/game/core/settings/game_test/GameTestScriptRunner$PendingBackendMessageWaiter;", "pendingVisibilityWaiters", "Lcom/miami/game/core/settings/game_test/GameTestScriptRunner$PendingVisibilityWaiter;", "activeBackendMessageListeners", "Lcom/miami/game/core/settings/game_test/GameTestScriptRunner$ActiveBackendMessageListener;", "listenerReactionJobs", "", TtmlNode.START, "", "script", "Lcom/miami/game/core/settings/game_test/GameTestScript;", "displayName", "", "cancel", "reason", "onBackendMessage", "event", "onVisibility", "handleBackendMessage", "handleVisibility", "executeSteps", "steps", "", "Lcom/miami/game/core/settings/game_test/GameTestStep;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "executeLoginAndSpawn", "step", "Lcom/miami/game/core/settings/game_test/GameTestStep$LoginAndSpawn;", "(Lcom/miami/game/core/settings/game_test/GameTestStep$LoginAndSpawn;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "executeBackendMessage", "Lcom/miami/game/core/settings/game_test/GameTestStep$BackendMessage;", "(Lcom/miami/game/core/settings/game_test/GameTestStep$BackendMessage;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "executeWaitBackendMessage", "Lcom/miami/game/core/settings/game_test/GameTestStep$WaitBackendMessage;", "(Lcom/miami/game/core/settings/game_test/GameTestStep$WaitBackendMessage;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "executeWaitVisibility", "Lcom/miami/game/core/settings/game_test/GameTestStep$WaitVisibility;", "(Lcom/miami/game/core/settings/game_test/GameTestStep$WaitVisibility;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "executeBackendFixture", "Lcom/miami/game/core/settings/game_test/GameTestStep$ReplayBackendFixture;", "(Lcom/miami/game/core/settings/game_test/GameTestStep$ReplayBackendFixture;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "replayFixture", "fixture", "Lcom/miami/game/core/settings/game_test/BackendFixture;", TypedValues.AttributesType.S_TARGET, "Lcom/miami/game/core/settings/game_test/BackendReplayTarget;", "providerOverride", "(Lcom/miami/game/core/settings/game_test/BackendFixture;Lcom/miami/game/core/settings/game_test/BackendReplayTarget;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "waitForBackendMessage", "timeoutMs", "", "includePast", "", "failOnTimeout", "description", "predicate", "Lkotlin/Function1;", "(Ljava/lang/Long;ZZLjava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "waitForVisibility", "registerBackendMessageListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/miami/game/core/settings/game_test/GameTestBackendMessageListener;", "removeBackendMessageListener", "name", "clearBackendMessageListeners", "launchListenerReaction", "clearScriptRuntimeState", "clearRecentEvents", "matchesVisibility", "describeVisibilityWait", "isSpawnOfferEvent", "resolveSpawnSelectionId", "", "rawMessage", "spawnIndex", "PendingBackendMessageWaiter", "PendingVisibilityWaiter", "ActiveBackendMessageListener", "Companion", "settings"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class GameTestScriptRunner {
    private static final String AUTHORIZATION_BACKEND_NAME = "AUTHORIZATION";
    private static final int AUTHORIZATION_INIT_SUB_ID = 0;
    private static final int AUTHORIZATION_SELECT_SPAWN_CLICK_ID = 6;
    private static final int AUTHORIZATION_SELECT_SPAWN_DATA_SUB_ID = 8;
    private static final int AUTHORIZATION_SELECT_SPAWN_SUB_ID = 0;
    private static final Companion Companion = new Companion(null);
    private static final int DEFAULT_SPAWN_ID = 0;
    private static final int MAX_RECENT_BACKEND_EVENTS = 100;
    private static final int MAX_RECENT_VISIBILITY_EVENTS = 50;
    private static final String SPAWN_SELECTION_BACKEND_NAME = "SPAWN_SELECTION";
    private static final int SPAWN_SELECTION_LIST_SUB_ID = 0;
    private static final int SPAWN_SELECTION_SELECT_SUB_ID = 0;
    private static final String TAG = "GameTestScriptRunner";
    private final List<ActiveBackendMessageListener> activeBackendMessageListeners;
    private Job activeJob;
    private final Set<Job> listenerReactionJobs;
    private final List<PendingBackendMessageWaiter> pendingBackendMessageWaiters;
    private final List<PendingVisibilityWaiter> pendingVisibilityWaiters;
    private final ArrayDeque<GameTestBackendEvent> recentBackendEvents;
    private final ArrayDeque<GameTestVisibilityEvent> recentVisibilityEvents;
    private final GameTestRuntime runtime;
    private final CoroutineScope scope;

    public GameTestScriptRunner(GameTestRuntime runtime) {
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        this.runtime = runtime;
        this.scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain().getImmediate()));
        this.recentBackendEvents = new ArrayDeque<>();
        this.recentVisibilityEvents = new ArrayDeque<>();
        this.pendingBackendMessageWaiters = new ArrayList();
        this.pendingVisibilityWaiters = new ArrayList();
        this.activeBackendMessageListeners = new ArrayList();
        this.listenerReactionJobs = new LinkedHashSet();
    }

    public static void start$default(GameTestScriptRunner gameTestScriptRunner, GameTestScript gameTestScript, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = gameTestScript.getName();
        }
        gameTestScriptRunner.start(gameTestScript, str);
    }

    public final void start(GameTestScript script, String displayName) {
        Job launch$default;
        Intrinsics.checkNotNullParameter(script, "script");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        cancel("runner start reset");
        launch$default = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new GameTestScriptRunner$start$1(this, displayName, script, null), 3, null);
        this.activeJob = launch$default;
    }

    public final void cancel() {
        cancel("unspecified");
    }

    public final void cancel(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (this.activeJob != null) {
            this.runtime.log("Cancelling active test script: " + reason);
        }
        Job job = this.activeJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.activeJob = null;
        clearScriptRuntimeState(true);
    }

    public final void onBackendMessage(GameTestBackendEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        BuildersKt__Builders_commonKt.launch$default(this.scope, Dispatchers.getMain(), null, new GameTestScriptRunner$onBackendMessage$1(this, event, null), 2, null);
    }

    public final void onVisibility(GameTestVisibilityEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        BuildersKt__Builders_commonKt.launch$default(this.scope, Dispatchers.getMain(), null, new GameTestScriptRunner$onVisibility$1(this, event, null), 2, null);
    }

    public final void handleBackendMessage(GameTestBackendEvent gameTestBackendEvent) {
        this.recentBackendEvents.add(gameTestBackendEvent);
        while (this.recentBackendEvents.size() > 100) {
            this.recentBackendEvents.removeFirst();
        }
        ArrayList<PendingBackendMessageWaiter> arrayList = new ArrayList();
        for (Object obj : this.pendingBackendMessageWaiters) {
            if (((PendingBackendMessageWaiter) obj).getMatches().invoke(gameTestBackendEvent).booleanValue()) {
                arrayList.add(obj);
            }
        }
        for (PendingBackendMessageWaiter pendingBackendMessageWaiter : arrayList) {
            if (this.pendingBackendMessageWaiters.remove(pendingBackendMessageWaiter)) {
                pendingBackendMessageWaiter.getDeferred().complete(gameTestBackendEvent);
            }
        }
        ArrayList<ActiveBackendMessageListener> arrayList2 = new ArrayList();
        for (Object obj2 : this.activeBackendMessageListeners) {
            if (((ActiveBackendMessageListener) obj2).getListener().getMatcher().matches(gameTestBackendEvent)) {
                arrayList2.add(obj2);
            }
        }
        for (ActiveBackendMessageListener activeBackendMessageListener : arrayList2) {
            if (this.activeBackendMessageListeners.contains(activeBackendMessageListener)) {
                if (activeBackendMessageListener.getListener().getOnce()) {
                    this.activeBackendMessageListeners.remove(activeBackendMessageListener);
                }
                launchListenerReaction(activeBackendMessageListener.getListener(), gameTestBackendEvent);
            }
        }
    }

    public final void handleVisibility(GameTestVisibilityEvent gameTestVisibilityEvent) {
        this.recentVisibilityEvents.add(gameTestVisibilityEvent);
        while (this.recentVisibilityEvents.size() > 50) {
            this.recentVisibilityEvents.removeFirst();
        }
        ArrayList<PendingVisibilityWaiter> arrayList = new ArrayList();
        for (Object obj : this.pendingVisibilityWaiters) {
            if (((PendingVisibilityWaiter) obj).getMatches().invoke(gameTestVisibilityEvent).booleanValue()) {
                arrayList.add(obj);
            }
        }
        for (PendingVisibilityWaiter pendingVisibilityWaiter : arrayList) {
            if (this.pendingVisibilityWaiters.remove(pendingVisibilityWaiter)) {
                pendingVisibilityWaiter.getDeferred().complete(gameTestVisibilityEvent);
            }
        }
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object executeSteps(java.util.List<? extends com.miami.game.core.settings.game_test.GameTestStep> r12, kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
        /*
            Method dump skipped, instructions count: 736
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.settings.game_test.GameTestScriptRunner.executeSteps(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object executeLoginAndSpawn(com.miami.game.core.settings.game_test.GameTestStep.LoginAndSpawn r21, kotlin.coroutines.Continuation<? super kotlin.Unit> r22) {
        /*
            Method dump skipped, instructions count: 409
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.settings.game_test.GameTestScriptRunner.executeLoginAndSpawn(com.miami.game.core.settings.game_test.GameTestStep$LoginAndSpawn, kotlin.coroutines.Continuation):java.lang.Object");
    }

    static final boolean executeLoginAndSpawn$lambda$0(GameTestBackendEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return StringsKt.equals(event.getBackendName(), AUTHORIZATION_BACKEND_NAME, true) && event.getSubId() == 0;
    }

    public final Object executeBackendMessage(GameTestStep.BackendMessage backendMessage, Continuation<? super Unit> continuation) {
        return replayFixture(new BackendFixture("inline_backend_message", backendMessage.getProvider(), null, CollectionsKt.listOf(new BackendFixtureEvent(backendMessage.getBackendId(), backendMessage.getBackendName(), backendMessage.getSubId(), backendMessage.getMessage(), 0L, 16, null)), 4, null), backendMessage.getTarget(), backendMessage.getProvider(), continuation);
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object executeWaitBackendMessage(com.miami.game.core.settings.game_test.GameTestStep.WaitBackendMessage r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.miami.game.core.settings.game_test.GameTestScriptRunner$executeWaitBackendMessage$1
            if (r0 == 0) goto L14
            r0 = r6
            com.miami.game.core.settings.game_test.GameTestScriptRunner$executeWaitBackendMessage$1 r0 = (com.miami.game.core.settings.game_test.GameTestScriptRunner$executeWaitBackendMessage$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.miami.game.core.settings.game_test.GameTestScriptRunner$executeWaitBackendMessage$1 r0 = new com.miami.game.core.settings.game_test.GameTestScriptRunner$executeWaitBackendMessage$1
            r0.<init>(r4, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r5 = r0.L$0
            com.miami.game.core.settings.game_test.GameTestStep$WaitBackendMessage r5 = (com.miami.game.core.settings.game_test.GameTestStep.WaitBackendMessage) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L44
        L2e:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L36:
            kotlin.ResultKt.throwOnFailure(r6)
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r6 = r4.waitForBackendMessage(r5, r0)
            if (r6 != r1) goto L44
            return r1
        L44:
            com.miami.game.core.settings.game_test.GameTestBackendEvent r6 = (com.miami.game.core.settings.game_test.GameTestBackendEvent) r6
            if (r6 == 0) goto L72
            com.miami.game.core.settings.game_test.GameTestRuntime r4 = r4.runtime
            java.lang.String r6 = r6.describe()
            com.miami.game.core.settings.game_test.BackendMessageMatcher r5 = r5.getMatcher()
            java.lang.String r5 = r5.describe()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Wait backend message matched: "
            r0.<init>(r1)
            java.lang.StringBuilder r6 = r0.append(r6)
            java.lang.String r0 = " for "
            java.lang.StringBuilder r6 = r6.append(r0)
            java.lang.StringBuilder r5 = r6.append(r5)
            java.lang.String r5 = r5.toString()
            r4.log(r5)
        L72:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.settings.game_test.GameTestScriptRunner.executeWaitBackendMessage(com.miami.game.core.settings.game_test.GameTestStep$WaitBackendMessage, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object executeWaitVisibility(com.miami.game.core.settings.game_test.GameTestStep.WaitVisibility r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.miami.game.core.settings.game_test.GameTestScriptRunner$executeWaitVisibility$1
            if (r0 == 0) goto L14
            r0 = r6
            com.miami.game.core.settings.game_test.GameTestScriptRunner$executeWaitVisibility$1 r0 = (com.miami.game.core.settings.game_test.GameTestScriptRunner$executeWaitVisibility$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.miami.game.core.settings.game_test.GameTestScriptRunner$executeWaitVisibility$1 r0 = new com.miami.game.core.settings.game_test.GameTestScriptRunner$executeWaitVisibility$1
            r0.<init>(r4, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r5 = r0.L$0
            com.miami.game.core.settings.game_test.GameTestStep$WaitVisibility r5 = (com.miami.game.core.settings.game_test.GameTestStep.WaitVisibility) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L44
        L2e:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L36:
            kotlin.ResultKt.throwOnFailure(r6)
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r6 = r4.waitForVisibility(r5, r0)
            if (r6 != r1) goto L44
            return r1
        L44:
            com.miami.game.core.settings.game_test.GameTestVisibilityEvent r6 = (com.miami.game.core.settings.game_test.GameTestVisibilityEvent) r6
            if (r6 == 0) goto L6e
            com.miami.game.core.settings.game_test.GameTestRuntime r0 = r4.runtime
            java.lang.String r6 = r6.describe()
            java.lang.String r4 = r4.describeVisibilityWait(r5)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r1 = "Wait visibility matched: "
            r5.<init>(r1)
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.String r6 = " for "
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.StringBuilder r4 = r5.append(r4)
            java.lang.String r4 = r4.toString()
            r0.log(r4)
        L6e:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.settings.game_test.GameTestScriptRunner.executeWaitVisibility(com.miami.game.core.settings.game_test.GameTestStep$WaitVisibility, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object executeBackendFixture(GameTestStep.ReplayBackendFixture replayBackendFixture, Continuation<? super Unit> continuation) {
        return replayFixture(this.runtime.loadBackendFixture(replayBackendFixture), replayBackendFixture.getTarget(), replayBackendFixture.getProvider(), continuation);
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object replayFixture(com.miami.game.core.settings.game_test.BackendFixture r12, com.miami.game.core.settings.game_test.BackendReplayTarget r13, java.lang.String r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
        /*
            Method dump skipped, instructions count: 220
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.settings.game_test.GameTestScriptRunner.replayFixture(com.miami.game.core.settings.game_test.BackendFixture, com.miami.game.core.settings.game_test.BackendReplayTarget, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object waitForBackendMessage(final GameTestStep.WaitBackendMessage waitBackendMessage, Continuation<? super GameTestBackendEvent> continuation) {
        return waitForBackendMessage(waitBackendMessage.getTimeoutMs(), waitBackendMessage.getIncludePast(), waitBackendMessage.getFailOnTimeout(), waitBackendMessage.getMatcher().describe(), new Function1() {
            @Override
            public final Object invoke(Object obj) {
                return Boolean.valueOf(GameTestScriptRunner.waitForBackendMessage$lambda$0(GameTestStep.WaitBackendMessage.this, (GameTestBackendEvent) obj));
            }
        }, continuation);
    }

    static final boolean waitForBackendMessage$lambda$0(GameTestStep.WaitBackendMessage waitBackendMessage, GameTestBackendEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return waitBackendMessage.getMatcher().matches(event);
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object waitForBackendMessage(java.lang.Long r9, boolean r10, boolean r11, java.lang.String r12, kotlin.jvm.functions.Function1<? super com.miami.game.core.settings.game_test.GameTestBackendEvent, java.lang.Boolean> r13, kotlin.coroutines.Continuation<? super com.miami.game.core.settings.game_test.GameTestBackendEvent> r14) {
        /*
            Method dump skipped, instructions count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.settings.game_test.GameTestScriptRunner.waitForBackendMessage(java.lang.Long, boolean, boolean, java.lang.String, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object waitForVisibility(final com.miami.game.core.settings.game_test.GameTestStep.WaitVisibility r10, kotlin.coroutines.Continuation<? super com.miami.game.core.settings.game_test.GameTestVisibilityEvent> r11) {
        /*
            Method dump skipped, instructions count: 303
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.settings.game_test.GameTestScriptRunner.waitForVisibility(com.miami.game.core.settings.game_test.GameTestStep$WaitVisibility, kotlin.coroutines.Continuation):java.lang.Object");
    }

    static final boolean waitForVisibility$lambda$0(GameTestScriptRunner gameTestScriptRunner, GameTestStep.WaitVisibility waitVisibility, GameTestVisibilityEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return gameTestScriptRunner.matchesVisibility(waitVisibility, event);
    }

    public final void registerBackendMessageListener(final GameTestBackendMessageListener gameTestBackendMessageListener) {
        CollectionsKt.removeAll((List) this.activeBackendMessageListeners, new Function1() {
            @Override
            public final Object invoke(Object obj) {
                return Boolean.valueOf(GameTestScriptRunner.registerBackendMessageListener$lambda$0(GameTestBackendMessageListener.this, (GameTestScriptRunner.ActiveBackendMessageListener) obj));
            }
        });
        this.activeBackendMessageListeners.add(new ActiveBackendMessageListener(gameTestBackendMessageListener));
        GameTestRuntime gameTestRuntime = this.runtime;
        String name = gameTestBackendMessageListener.getName();
        gameTestRuntime.log("Backend listener '" + name + "' registered: " + gameTestBackendMessageListener.getMatcher().describe());
    }

    static final boolean registerBackendMessageListener$lambda$0(GameTestBackendMessageListener gameTestBackendMessageListener, ActiveBackendMessageListener activeListener) {
        Intrinsics.checkNotNullParameter(activeListener, "activeListener");
        return Intrinsics.areEqual(activeListener.getListener().getName(), gameTestBackendMessageListener.getName());
    }

    private final void removeBackendMessageListener(final String str) {
        boolean removeAll = CollectionsKt.removeAll((List) this.activeBackendMessageListeners, new Function1() {
            @Override
            public final Object invoke(Object obj) {
                return Boolean.valueOf(GameTestScriptRunner.removeBackendMessageListener$lambda$0(str, (GameTestScriptRunner.ActiveBackendMessageListener) obj));
            }
        });
        GameTestRuntime gameTestRuntime = this.runtime;
        if (removeAll) {
            gameTestRuntime.log("Backend listener '" + str + "' removed");
        } else {
            gameTestRuntime.log("Backend listener '" + str + "' was not registered");
        }
    }

    static final boolean removeBackendMessageListener$lambda$0(String str, ActiveBackendMessageListener activeListener) {
        Intrinsics.checkNotNullParameter(activeListener, "activeListener");
        return Intrinsics.areEqual(activeListener.getListener().getName(), str);
    }

    private final void clearBackendMessageListeners() {
        if (this.activeBackendMessageListeners.isEmpty()) {
            return;
        }
        this.activeBackendMessageListeners.clear();
        this.runtime.log("Backend listeners cleared");
    }

    private final void launchListenerReaction(GameTestBackendMessageListener gameTestBackendMessageListener, GameTestBackendEvent gameTestBackendEvent) {
        final Job launch$default;
        Job job = this.activeJob;
        if (job == null || !job.isActive()) {
            return;
        }
        launch$default = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new GameTestScriptRunner$launchListenerReaction$job$1(this, gameTestBackendMessageListener, gameTestBackendEvent, null), 3, null);
        this.listenerReactionJobs.add(launch$default);
        launch$default.invokeOnCompletion(new Function1() {
            @Override
            public final Object invoke(Object obj) {
                return GameTestScriptRunner.launchListenerReaction$lambda$0(GameTestScriptRunner.this, launch$default, (Throwable) obj);
            }
        });
    }

    static final Unit launchListenerReaction$lambda$0(GameTestScriptRunner gameTestScriptRunner, Job job, Throwable th) {
        gameTestScriptRunner.listenerReactionJobs.remove(job);
        return Unit.INSTANCE;
    }

    public final void clearScriptRuntimeState(boolean z) {
        for (PendingBackendMessageWaiter pendingBackendMessageWaiter : CollectionsKt.toList(this.pendingBackendMessageWaiters)) {
            pendingBackendMessageWaiter.getDeferred().cancel(new CancellationException("Game test script stopped"));
        }
        this.pendingBackendMessageWaiters.clear();
        for (PendingVisibilityWaiter pendingVisibilityWaiter : CollectionsKt.toList(this.pendingVisibilityWaiters)) {
            pendingVisibilityWaiter.getDeferred().cancel(new CancellationException("Game test script stopped"));
        }
        this.pendingVisibilityWaiters.clear();
        this.activeBackendMessageListeners.clear();
        for (Job job : CollectionsKt.toList(this.listenerReactionJobs)) {
            job.cancel(new CancellationException("Game test script stopped"));
        }
        this.listenerReactionJobs.clear();
        if (z) {
            this.recentBackendEvents.clear();
            this.recentVisibilityEvents.clear();
        }
    }

    private final boolean matchesVisibility(GameTestStep.WaitVisibility waitVisibility, GameTestVisibilityEvent gameTestVisibilityEvent) {
        if (gameTestVisibilityEvent.getVisible() != waitVisibility.getVisible()) {
            return false;
        }
        if (waitVisibility.getBackendId() != null) {
            Integer backendId = waitVisibility.getBackendId();
            int backendId2 = gameTestVisibilityEvent.getBackendId();
            if (backendId == null || backendId.intValue() != backendId2) {
                return false;
            }
        }
        String backendName = waitVisibility.getBackendName();
        return backendName == null || StringsKt.isBlank(backendName) || StringsKt.equals(waitVisibility.getBackendName(), gameTestVisibilityEvent.getBackendName(), true);
    }

    private final String describeVisibilityWait(GameTestStep.WaitVisibility waitVisibility) {
        List createListBuilder = CollectionsKt.createListBuilder();
        Integer backendId = waitVisibility.getBackendId();
        if (backendId != null) {
            createListBuilder.add("backendId=" + backendId.intValue());
        }
        String backendName = waitVisibility.getBackendName();
        if (backendName != null) {
            createListBuilder.add("backendName=" + backendName);
        }
        createListBuilder.add("visible=" + waitVisibility.getVisible());
        return CollectionsKt.joinToString$default(CollectionsKt.build(createListBuilder), null, null, null, 0, null, null, 63, null);
    }

    public final boolean isSpawnOfferEvent(GameTestBackendEvent gameTestBackendEvent) {
        return (StringsKt.equals(gameTestBackendEvent.getBackendName(), AUTHORIZATION_BACKEND_NAME, true) && gameTestBackendEvent.getSubId() == 8) || (StringsKt.equals(gameTestBackendEvent.getBackendName(), SPAWN_SELECTION_BACKEND_NAME, true) && gameTestBackendEvent.getSubId() == 0);
    }

    private final int resolveSpawnSelectionId(String str, int i) {
        int m9987constructorimpl;
        try {
            Result.Companion companion = Result.Companion;
            GameTestScriptRunner gameTestScriptRunner = this;
            JSONArray jSONArray = new JSONArray(str);
            IntRange until = RangesKt.until(0, jSONArray.length());
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(until, 10));
            Iterator<Integer> it = until.iterator();
            while (it.hasNext()) {
                arrayList.add(jSONArray.getJSONObject(((IntIterator) it).nextInt()));
            }
            JSONObject jSONObject = (JSONObject) CollectionsKt.getOrNull(CollectionsKt.sortedWith(arrayList, new Comparator() {
                @Override
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Integer.valueOf(((JSONObject) t2).optInt("favorite", 0)), Integer.valueOf(((JSONObject) t).optInt("favorite", 0)));
                }
            }), i);
            m9987constructorimpl = Result.m9987constructorimpl(Integer.valueOf(jSONObject != null ? jSONObject.optInt(TtmlNode.ATTR_ID) : 0));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            m9987constructorimpl = Result.m9987constructorimpl(ResultKt.createFailure(th));
        }
        Throwable m9990exceptionOrNullimpl = Result.m9990exceptionOrNullimpl(m9987constructorimpl);
        if (m9990exceptionOrNullimpl != null) {
            GameTestRuntime gameTestRuntime = this.runtime;
            String message = m9990exceptionOrNullimpl.getMessage();
            if (message == null) {
                message = "";
            }
            gameTestRuntime.log("Failed to parse SPAWN_SELECTION list, falling back to id=0: " + message);
            m9987constructorimpl = 0;
        }
        return ((Number) m9987constructorimpl).intValue();
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\tHÆ\u0003J9\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\tHÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001b"}, d2 = {"Lcom/miami/game/core/settings/game_test/GameTestScriptRunner$PendingBackendMessageWaiter;", "", "description", "", "matches", "Lkotlin/Function1;", "Lcom/miami/game/core/settings/game_test/GameTestBackendEvent;", "", "deferred", "Lkotlinx/coroutines/CompletableDeferred;", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlinx/coroutines/CompletableDeferred;)V", "getDescription", "()Ljava/lang/String;", "getMatches", "()Lkotlin/jvm/functions/Function1;", "getDeferred", "()Lkotlinx/coroutines/CompletableDeferred;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "settings"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class PendingBackendMessageWaiter {
        private final CompletableDeferred<GameTestBackendEvent> deferred;
        private final String description;
        private final Function1<GameTestBackendEvent, Boolean> matches;

        public static PendingBackendMessageWaiter copy$default(PendingBackendMessageWaiter pendingBackendMessageWaiter, String str, Function1 function1, CompletableDeferred completableDeferred, int i, Object obj) {
            if ((i & 1) != 0) {
                str = pendingBackendMessageWaiter.description;
            }
            if ((i & 2) != 0) {
                function1 = pendingBackendMessageWaiter.matches;
            }
            if ((i & 4) != 0) {
                completableDeferred = pendingBackendMessageWaiter.deferred;
            }
            return pendingBackendMessageWaiter.copy(str, function1, completableDeferred);
        }

        public final String component1() {
            return this.description;
        }

        public final Function1<GameTestBackendEvent, Boolean> component2() {
            return this.matches;
        }

        public final CompletableDeferred<GameTestBackendEvent> component3() {
            return this.deferred;
        }

        public final PendingBackendMessageWaiter copy(String description, Function1<? super GameTestBackendEvent, Boolean> matches, CompletableDeferred<GameTestBackendEvent> deferred) {
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(matches, "matches");
            Intrinsics.checkNotNullParameter(deferred, "deferred");
            return new PendingBackendMessageWaiter(description, matches, deferred);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof PendingBackendMessageWaiter) {
                PendingBackendMessageWaiter pendingBackendMessageWaiter = (PendingBackendMessageWaiter) obj;
                return Intrinsics.areEqual(this.description, pendingBackendMessageWaiter.description) && Intrinsics.areEqual(this.matches, pendingBackendMessageWaiter.matches) && Intrinsics.areEqual(this.deferred, pendingBackendMessageWaiter.deferred);
            }
            return false;
        }

        public int hashCode() {
            return (((this.description.hashCode() * 31) + this.matches.hashCode()) * 31) + this.deferred.hashCode();
        }

        public String toString() {
            String str = this.description;
            Function1<GameTestBackendEvent, Boolean> function1 = this.matches;
            return "PendingBackendMessageWaiter(description=" + str + ", matches=" + function1 + ", deferred=" + this.deferred + ")";
        }

        public PendingBackendMessageWaiter(String description, Function1<? super GameTestBackendEvent, Boolean> matches, CompletableDeferred<GameTestBackendEvent> deferred) {
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(matches, "matches");
            Intrinsics.checkNotNullParameter(deferred, "deferred");
            this.description = description;
            this.matches = matches;
            this.deferred = deferred;
        }

        public final String getDescription() {
            return this.description;
        }

        public final Function1<GameTestBackendEvent, Boolean> getMatches() {
            return this.matches;
        }

        public final CompletableDeferred<GameTestBackendEvent> getDeferred() {
            return this.deferred;
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\tHÆ\u0003J9\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\tHÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001b"}, d2 = {"Lcom/miami/game/core/settings/game_test/GameTestScriptRunner$PendingVisibilityWaiter;", "", "description", "", "matches", "Lkotlin/Function1;", "Lcom/miami/game/core/settings/game_test/GameTestVisibilityEvent;", "", "deferred", "Lkotlinx/coroutines/CompletableDeferred;", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlinx/coroutines/CompletableDeferred;)V", "getDescription", "()Ljava/lang/String;", "getMatches", "()Lkotlin/jvm/functions/Function1;", "getDeferred", "()Lkotlinx/coroutines/CompletableDeferred;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "settings"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class PendingVisibilityWaiter {
        private final CompletableDeferred<GameTestVisibilityEvent> deferred;
        private final String description;
        private final Function1<GameTestVisibilityEvent, Boolean> matches;

        public static PendingVisibilityWaiter copy$default(PendingVisibilityWaiter pendingVisibilityWaiter, String str, Function1 function1, CompletableDeferred completableDeferred, int i, Object obj) {
            if ((i & 1) != 0) {
                str = pendingVisibilityWaiter.description;
            }
            if ((i & 2) != 0) {
                function1 = pendingVisibilityWaiter.matches;
            }
            if ((i & 4) != 0) {
                completableDeferred = pendingVisibilityWaiter.deferred;
            }
            return pendingVisibilityWaiter.copy(str, function1, completableDeferred);
        }

        public final String component1() {
            return this.description;
        }

        public final Function1<GameTestVisibilityEvent, Boolean> component2() {
            return this.matches;
        }

        public final CompletableDeferred<GameTestVisibilityEvent> component3() {
            return this.deferred;
        }

        public final PendingVisibilityWaiter copy(String description, Function1<? super GameTestVisibilityEvent, Boolean> matches, CompletableDeferred<GameTestVisibilityEvent> deferred) {
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(matches, "matches");
            Intrinsics.checkNotNullParameter(deferred, "deferred");
            return new PendingVisibilityWaiter(description, matches, deferred);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof PendingVisibilityWaiter) {
                PendingVisibilityWaiter pendingVisibilityWaiter = (PendingVisibilityWaiter) obj;
                return Intrinsics.areEqual(this.description, pendingVisibilityWaiter.description) && Intrinsics.areEqual(this.matches, pendingVisibilityWaiter.matches) && Intrinsics.areEqual(this.deferred, pendingVisibilityWaiter.deferred);
            }
            return false;
        }

        public int hashCode() {
            return (((this.description.hashCode() * 31) + this.matches.hashCode()) * 31) + this.deferred.hashCode();
        }

        public String toString() {
            String str = this.description;
            Function1<GameTestVisibilityEvent, Boolean> function1 = this.matches;
            return "PendingVisibilityWaiter(description=" + str + ", matches=" + function1 + ", deferred=" + this.deferred + ")";
        }

        public PendingVisibilityWaiter(String description, Function1<? super GameTestVisibilityEvent, Boolean> matches, CompletableDeferred<GameTestVisibilityEvent> deferred) {
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(matches, "matches");
            Intrinsics.checkNotNullParameter(deferred, "deferred");
            this.description = description;
            this.matches = matches;
            this.deferred = deferred;
        }

        public final String getDescription() {
            return this.description;
        }

        public final Function1<GameTestVisibilityEvent, Boolean> getMatches() {
            return this.matches;
        }

        public final CompletableDeferred<GameTestVisibilityEvent> getDeferred() {
            return this.deferred;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/miami/game/core/settings/game_test/GameTestScriptRunner$ActiveBackendMessageListener;", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/miami/game/core/settings/game_test/GameTestBackendMessageListener;", "<init>", "(Lcom/miami/game/core/settings/game_test/GameTestBackendMessageListener;)V", "getListener", "()Lcom/miami/game/core/settings/game_test/GameTestBackendMessageListener;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "settings"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class ActiveBackendMessageListener {
        private final GameTestBackendMessageListener listener;

        public static ActiveBackendMessageListener copy$default(ActiveBackendMessageListener activeBackendMessageListener, GameTestBackendMessageListener gameTestBackendMessageListener, int i, Object obj) {
            if ((i & 1) != 0) {
                gameTestBackendMessageListener = activeBackendMessageListener.listener;
            }
            return activeBackendMessageListener.copy(gameTestBackendMessageListener);
        }

        public final GameTestBackendMessageListener component1() {
            return this.listener;
        }

        public final ActiveBackendMessageListener copy(GameTestBackendMessageListener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            return new ActiveBackendMessageListener(listener);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ActiveBackendMessageListener) && Intrinsics.areEqual(this.listener, ((ActiveBackendMessageListener) obj).listener);
        }

        public int hashCode() {
            return this.listener.hashCode();
        }

        public String toString() {
            return "ActiveBackendMessageListener(listener=" + this.listener + ")";
        }

        public ActiveBackendMessageListener(GameTestBackendMessageListener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.listener = listener;
        }

        public final GameTestBackendMessageListener getListener() {
            return this.listener;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/miami/game/core/settings/game_test/GameTestScriptRunner$Companion;", "", "<init>", "()V", "TAG", "", "MAX_RECENT_BACKEND_EVENTS", "", "MAX_RECENT_VISIBILITY_EVENTS", "AUTHORIZATION_BACKEND_NAME", "SPAWN_SELECTION_BACKEND_NAME", "AUTHORIZATION_INIT_SUB_ID", "AUTHORIZATION_SELECT_SPAWN_DATA_SUB_ID", "AUTHORIZATION_SELECT_SPAWN_CLICK_ID", "AUTHORIZATION_SELECT_SPAWN_SUB_ID", "SPAWN_SELECTION_LIST_SUB_ID", "SPAWN_SELECTION_SELECT_SUB_ID", "DEFAULT_SPAWN_ID", "settings"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

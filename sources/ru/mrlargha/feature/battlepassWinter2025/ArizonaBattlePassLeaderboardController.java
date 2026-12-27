package ru.mrlargha.feature.battlepassWinter2025;

import android.content.Context;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.app.NotificationCompat;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.arizonagames.feature.arizona.giftnote.GiftNoteProtocol;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.google.gson.Gson;
import com.miami.game.core.firebase.notification.NotificationStatsPayloadFactory;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Function;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowCollector;
import okhttp3.ResponseBody;
import retrofit2.Response;
import ru.mrlargha.commonui.utils.LiveSessionSnapshot;
import ru.mrlargha.commonui.utils.TokenManagerKt;
import ru.mrlargha.commonui.utils.ui.ArizonaRetrofit;
import ru.mrlargha.feature.battlepassWinter2025.data.ArizonaLeaderboardError;
import ru.mrlargha.feature.battlepassWinter2025.data.ArizonaLeaderboardErrorBody;
import ru.mrlargha.feature.battlepassWinter2025.data.ArizonaLeaderboardReadiness;
import ru.mrlargha.feature.battlepassWinter2025.data.ArizonaLeaderboardResponse;
import ru.mrlargha.feature.battlepassWinter2025.data.ArizonaLeaderboardRow;
import ru.mrlargha.feature.battlepassWinter2025.data.ArizonaLeaderboardState;
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 T2\u00020\u0001:\u0003TUVB+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010%\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0015J\u0006\u0010&\u001a\u00020\tJ\u0006\u0010'\u001a\u00020\tJ\u0006\u0010(\u001a\u00020\tJ\u000e\u0010)\u001a\u00020\t2\u0006\u0010*\u001a\u00020\u001aJ\u0006\u0010+\u001a\u00020\tJ\u0006\u0010,\u001a\u00020\tJ\u0006\u0010-\u001a\u00020\tJ\u0016\u0010.\u001a\u00020\t2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\t00H\u0002J\u0012\u00101\u001a\u00020\t2\b\u00102\u001a\u0004\u0018\u00010 H\u0002J\u0010\u00103\u001a\u00020\t2\u0006\u00104\u001a\u00020\u0005H\u0002J\u001c\u00105\u001a\u00020\t2\b\b\u0002\u00104\u001a\u00020\u00052\b\b\u0002\u00106\u001a\u00020\u001aH\u0002J\b\u00107\u001a\u00020\tH\u0002J\u0012\u00108\u001a\u00020\t2\b\b\u0002\u00109\u001a\u00020\u001aH\u0002J\u0010\u0010:\u001a\u00020\t2\u0006\u00102\u001a\u00020 H\u0002J\u001e\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020\u00132\u0006\u0010>\u001a\u00020?H\u0082@¢\u0006\u0002\u0010@J\u0016\u0010A\u001a\u00020B2\f\u0010C\u001a\b\u0012\u0004\u0012\u00020E0DH\u0002J\u0012\u0010F\u001a\u0004\u0018\u00010G2\u0006\u0010H\u001a\u00020IH\u0002J\u0018\u0010J\u001a\u00020\t2\u0006\u0010>\u001a\u00020?2\u0006\u0010C\u001a\u00020EH\u0002J\u0010\u0010K\u001a\u00020\t2\u0006\u0010L\u001a\u00020BH\u0002J\b\u0010M\u001a\u00020\tH\u0002J\u0010\u0010N\u001a\u00020\u00132\u0006\u00102\u001a\u00020 H\u0002J\u0010\u0010O\u001a\u00020\u001a2\u0006\u0010>\u001a\u00020?H\u0002J\u0012\u0010P\u001a\u00020\u001a2\b\u00102\u001a\u0004\u0018\u00010 H\u0002J\b\u0010Q\u001a\u00020RH\u0002J\b\u0010S\u001a\u00020\tH\u0002R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0016R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006W"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/ArizonaBattlePassLeaderboardController;", "", "context", "Landroid/content/Context;", "backendId", "", "onState", "Lkotlin/Function1;", "Lru/mrlargha/feature/battlepassWinter2025/data/ArizonaLeaderboardState;", "", "<init>", "(Landroid/content/Context;ILkotlin/jvm/functions/Function1;)V", "scope", "Lkotlinx/coroutines/CoroutineScope;", "retrofit", "Lru/mrlargha/commonui/utils/ui/ArizonaRetrofit;", "gson", "Lcom/google/gson/Gson;", "api", "Lru/mrlargha/feature/battlepassWinter2025/ArizonaBattlePassLeaderboardApi;", "apiSessionRevision", "", "Ljava/lang/Long;", RemoteConfigConstants.ResponseFieldKey.STATE, "endSeason", "isGlobal", "", NotificationStatsPayloadFactory.API_EVENT_OPENED, "disposed", "generation", "observedSessionRevision", "observedSession", "Lru/mrlargha/commonui/utils/LiveSessionSnapshot;", "hasObservedSession", "requestJob", "Lkotlinx/coroutines/Job;", "pollJob", "updateSeason", TtmlNode.TEXT_EMPHASIS_MARK_OPEN, GiftNoteProtocol.ACTION_CLOSE, "dispose", "selectScope", ArizonaBattlePassLeaderboardController.GLOBAL_SCOPE, "previousPage", "nextPage", "retry", "dispatch", "action", "Lkotlin/Function0;", "onSessionChanged", "snapshot", "moveToPage", TypedValues.CycleType.S_WAVE_OFFSET, "clearRows", "keepServerName", "invalidateWork", "loadIfReady", "force", "startRequest", "loadPage", "Lru/mrlargha/feature/battlepassWinter2025/ArizonaBattlePassLeaderboardController$LoadResult;", NotificationCompat.CATEGORY_SERVICE, "requestContext", "Lru/mrlargha/feature/battlepassWinter2025/ArizonaBattlePassLeaderboardController$RequestContext;", "(Lru/mrlargha/feature/battlepassWinter2025/ArizonaBattlePassLeaderboardApi;Lru/mrlargha/feature/battlepassWinter2025/ArizonaBattlePassLeaderboardController$RequestContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "classifyError", "Lru/mrlargha/feature/battlepassWinter2025/data/ArizonaLeaderboardError;", "response", "Lretrofit2/Response;", "Lru/mrlargha/feature/battlepassWinter2025/data/ArizonaLeaderboardResponse;", "readErrorCode", "", TtmlNode.TAG_BODY, "Lokhttp3/ResponseBody;", "applySuccess", "applyFailure", "error", "schedulePolling", "serviceFor", "isCurrent", "isUsableSession", "readinessForContext", "Lru/mrlargha/feature/battlepassWinter2025/data/ArizonaLeaderboardReadiness;", "publishState", "Companion", "RequestContext", "LoadResult", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ArizonaBattlePassLeaderboardController {
    @Deprecated
    public static final String GLOBAL_SCOPE = "global";
    @Deprecated
    public static final String LOCAL_SCOPE = "local";
    @Deprecated
    public static final int MAX_OFFSET = 80;
    @Deprecated
    public static final int PAGE_SIZE = 20;
    @Deprecated
    public static final long POLL_DELAY_MILLIS = 600000;
    @Deprecated
    public static final String PROJECT = "arizona";
    private ArizonaBattlePassLeaderboardApi api;
    private Long apiSessionRevision;
    private boolean disposed;
    private long endSeason;
    private long generation;
    private final Gson gson;
    private boolean hasObservedSession;
    private boolean isGlobal;
    private LiveSessionSnapshot observedSession;
    private Long observedSessionRevision;
    private final Function1<ArizonaLeaderboardState, Unit> onState;
    private boolean opened;
    private Job pollJob;
    private Job requestJob;
    private final ArizonaRetrofit retrofit;
    private final CoroutineScope scope;
    private ArizonaLeaderboardState state;
    private static final Companion Companion = new Companion(null);
    private static final Set<ArizonaLeaderboardError> TEMPORARY_RETRY_ERRORS = SetsKt.setOf((Object[]) new ArizonaLeaderboardError[]{ArizonaLeaderboardError.NETWORK, ArizonaLeaderboardError.SERVER, ArizonaLeaderboardError.NOT_READY});

    public ArizonaBattlePassLeaderboardController(Context context, int i, Function1<? super ArizonaLeaderboardState, Unit> onState) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onState, "onState");
        this.onState = onState;
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain().getImmediate()));
        this.scope = CoroutineScope;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.retrofit = new ArizonaRetrofit(applicationContext, i);
        this.gson = new Gson();
        this.state = new ArizonaLeaderboardState(null, null, 0, 0, 0L, 0L, false, null, false, false, null, null, false, false, 16383, null);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScope, null, null, new AnonymousClass1(null), 3, null);
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/ArizonaBattlePassLeaderboardController$Companion;", "", "<init>", "()V", "PAGE_SIZE", "", "MAX_OFFSET", "POLL_DELAY_MILLIS", "", "PROJECT", "", "LOCAL_SCOPE", "GLOBAL_SCOPE", "TEMPORARY_RETRY_ERRORS", "", "Lru/mrlargha/feature/battlepassWinter2025/data/ArizonaLeaderboardError;", "getTEMPORARY_RETRY_ERRORS", "()Ljava/util/Set;", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Set<ArizonaLeaderboardError> getTEMPORARY_RETRY_ERRORS() {
            return ArizonaBattlePassLeaderboardController.TEMPORARY_RETRY_ERRORS;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
    @DebugMetadata(c = "ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassLeaderboardController$1", f = "ArizonaBattlePassLeaderboardController.kt", i = {}, l = {68}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ArizonaBattlePassLeaderboardController.this.publishState();
                this.label = 1;
                if (TokenManagerKt.getLiveSession().collect(new C00821(ArizonaBattlePassLeaderboardController.this), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            } else {
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
        static final class C00821 implements FlowCollector, FunctionAdapter {
            final ArizonaBattlePassLeaderboardController $tmp0;

            C00821(ArizonaBattlePassLeaderboardController arizonaBattlePassLeaderboardController) {
                this.$tmp0 = arizonaBattlePassLeaderboardController;
            }

            public final boolean equals(Object obj) {
                if ((obj instanceof FlowCollector) && (obj instanceof FunctionAdapter)) {
                    return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
                }
                return false;
            }

            @Override
            public final Function<?> getFunctionDelegate() {
                return new AdaptedFunctionReference(2, this.$tmp0, ArizonaBattlePassLeaderboardController.class, "onSessionChanged", "onSessionChanged(Lru/mrlargha/commonui/utils/LiveSessionSnapshot;)V", 4);
            }

            public final int hashCode() {
                return getFunctionDelegate().hashCode();
            }

            @Override
            public Object emit(Object obj, Continuation continuation) {
                return emit((LiveSessionSnapshot) obj, (Continuation<? super Unit>) continuation);
            }

            public final Object emit(LiveSessionSnapshot liveSessionSnapshot, Continuation<? super Unit> continuation) {
                this.$tmp0.onSessionChanged(liveSessionSnapshot);
                return Unit.INSTANCE;
            }
        }
    }

    public final void updateSeason(final long j) {
        dispatch(new Function0() {
            @Override
            public final Object invoke() {
                return ArizonaBattlePassLeaderboardController.updateSeason$lambda$0(j, this);
            }
        });
    }

    static final Unit updateSeason$lambda$0(long j, ArizonaBattlePassLeaderboardController arizonaBattlePassLeaderboardController) {
        long coerceAtLeast = RangesKt.coerceAtLeast(j, 0L);
        if (arizonaBattlePassLeaderboardController.endSeason == coerceAtLeast) {
            if (arizonaBattlePassLeaderboardController.opened && !arizonaBattlePassLeaderboardController.state.getLoading() && arizonaBattlePassLeaderboardController.state.getReadiness() == ArizonaLeaderboardReadiness.IDLE) {
                loadIfReady$default(arizonaBattlePassLeaderboardController, false, 1, null);
            }
            return Unit.INSTANCE;
        }
        arizonaBattlePassLeaderboardController.endSeason = coerceAtLeast;
        arizonaBattlePassLeaderboardController.invalidateWork();
        clearRows$default(arizonaBattlePassLeaderboardController, 0, false, 3, null);
        arizonaBattlePassLeaderboardController.publishState();
        loadIfReady$default(arizonaBattlePassLeaderboardController, false, 1, null);
        return Unit.INSTANCE;
    }

    public final void open() {
        dispatch(new Function0() {
            @Override
            public final Object invoke() {
                return ArizonaBattlePassLeaderboardController.open$lambda$0(ArizonaBattlePassLeaderboardController.this);
            }
        });
    }

    static final Unit open$lambda$0(ArizonaBattlePassLeaderboardController arizonaBattlePassLeaderboardController) {
        if (arizonaBattlePassLeaderboardController.opened) {
            if (!arizonaBattlePassLeaderboardController.state.getLoading() && arizonaBattlePassLeaderboardController.state.getReadiness() == ArizonaLeaderboardReadiness.IDLE) {
                loadIfReady$default(arizonaBattlePassLeaderboardController, false, 1, null);
            }
            return Unit.INSTANCE;
        }
        arizonaBattlePassLeaderboardController.opened = true;
        arizonaBattlePassLeaderboardController.state = ArizonaLeaderboardState.copy$default(arizonaBattlePassLeaderboardController.state, null, null, 0, 0, arizonaBattlePassLeaderboardController.endSeason, 0L, false, null, arizonaBattlePassLeaderboardController.isGlobal, false, null, arizonaBattlePassLeaderboardController.readinessForContext(), false, false, 12527, null);
        arizonaBattlePassLeaderboardController.publishState();
        loadIfReady$default(arizonaBattlePassLeaderboardController, false, 1, null);
        return Unit.INSTANCE;
    }

    public final void close() {
        dispatch(new Function0() {
            @Override
            public final Object invoke() {
                return ArizonaBattlePassLeaderboardController.close$lambda$0(ArizonaBattlePassLeaderboardController.this);
            }
        });
    }

    static final Unit close$lambda$0(ArizonaBattlePassLeaderboardController arizonaBattlePassLeaderboardController) {
        if (arizonaBattlePassLeaderboardController.opened) {
            arizonaBattlePassLeaderboardController.opened = false;
            arizonaBattlePassLeaderboardController.isGlobal = false;
            arizonaBattlePassLeaderboardController.invalidateWork();
            arizonaBattlePassLeaderboardController.state = ArizonaLeaderboardState.copy$default(arizonaBattlePassLeaderboardController.state, CollectionsKt.emptyList(), null, 0, 0, arizonaBattlePassLeaderboardController.endSeason, 0L, false, null, false, false, null, ArizonaLeaderboardReadiness.IDLE, false, false, 128, null);
            arizonaBattlePassLeaderboardController.publishState();
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    public final void dispose() {
        if (this.disposed) {
            return;
        }
        this.disposed = true;
        this.opened = false;
        Job job = this.requestJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Job job2 = this.pollJob;
        if (job2 != null) {
            Job.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        this.requestJob = null;
        this.pollJob = null;
        CoroutineScopeKt.cancel$default(this.scope, null, 1, null);
    }

    public final void selectScope(final boolean z) {
        dispatch(new Function0() {
            @Override
            public final Object invoke() {
                return ArizonaBattlePassLeaderboardController.selectScope$lambda$0(ArizonaBattlePassLeaderboardController.this, z);
            }
        });
    }

    static final Unit selectScope$lambda$0(ArizonaBattlePassLeaderboardController arizonaBattlePassLeaderboardController, boolean z) {
        if (arizonaBattlePassLeaderboardController.isGlobal == z) {
            return Unit.INSTANCE;
        }
        arizonaBattlePassLeaderboardController.isGlobal = z;
        if (!arizonaBattlePassLeaderboardController.opened) {
            arizonaBattlePassLeaderboardController.state = ArizonaLeaderboardState.copy$default(arizonaBattlePassLeaderboardController.state, null, null, 0, 0, 0L, 0L, false, null, z, false, null, null, false, false, 16127, null);
            arizonaBattlePassLeaderboardController.publishState();
            return Unit.INSTANCE;
        }
        arizonaBattlePassLeaderboardController.invalidateWork();
        clearRows$default(arizonaBattlePassLeaderboardController, 0, false, 3, null);
        arizonaBattlePassLeaderboardController.publishState();
        loadIfReady$default(arizonaBattlePassLeaderboardController, false, 1, null);
        return Unit.INSTANCE;
    }

    public final void previousPage() {
        dispatch(new Function0() {
            @Override
            public final Object invoke() {
                return ArizonaBattlePassLeaderboardController.previousPage$lambda$0(ArizonaBattlePassLeaderboardController.this);
            }
        });
    }

    static final Unit previousPage$lambda$0(ArizonaBattlePassLeaderboardController arizonaBattlePassLeaderboardController) {
        if (!arizonaBattlePassLeaderboardController.opened || arizonaBattlePassLeaderboardController.state.getLoading() || !arizonaBattlePassLeaderboardController.state.getHasPrevious()) {
            return Unit.INSTANCE;
        }
        arizonaBattlePassLeaderboardController.moveToPage(arizonaBattlePassLeaderboardController.state.getOffset() - 20);
        return Unit.INSTANCE;
    }

    public final void nextPage() {
        dispatch(new Function0() {
            @Override
            public final Object invoke() {
                return ArizonaBattlePassLeaderboardController.nextPage$lambda$0(ArizonaBattlePassLeaderboardController.this);
            }
        });
    }

    static final Unit nextPage$lambda$0(ArizonaBattlePassLeaderboardController arizonaBattlePassLeaderboardController) {
        if (!arizonaBattlePassLeaderboardController.opened || arizonaBattlePassLeaderboardController.state.getLoading() || !arizonaBattlePassLeaderboardController.state.getHasNext()) {
            return Unit.INSTANCE;
        }
        arizonaBattlePassLeaderboardController.moveToPage(arizonaBattlePassLeaderboardController.state.getOffset() + 20);
        return Unit.INSTANCE;
    }

    public final void retry() {
        dispatch(new Function0() {
            @Override
            public final Object invoke() {
                return ArizonaBattlePassLeaderboardController.retry$lambda$0(ArizonaBattlePassLeaderboardController.this);
            }
        });
    }

    static final Unit retry$lambda$0(ArizonaBattlePassLeaderboardController arizonaBattlePassLeaderboardController) {
        if (!arizonaBattlePassLeaderboardController.opened || arizonaBattlePassLeaderboardController.state.getLoading()) {
            return Unit.INSTANCE;
        }
        arizonaBattlePassLeaderboardController.loadIfReady(true);
        return Unit.INSTANCE;
    }

    private final void dispatch(Function0<Unit> function0) {
        if (this.disposed) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new ArizonaBattlePassLeaderboardController$dispatch$1(function0, null), 3, null);
    }

    public final void onSessionChanged(LiveSessionSnapshot liveSessionSnapshot) {
        Long valueOf = liveSessionSnapshot != null ? Long.valueOf(liveSessionSnapshot.getRevision()) : null;
        if (this.hasObservedSession && Intrinsics.areEqual(this.observedSessionRevision, valueOf)) {
            return;
        }
        LiveSessionSnapshot liveSessionSnapshot2 = this.observedSession;
        this.hasObservedSession = true;
        this.observedSessionRevision = valueOf;
        this.observedSession = liveSessionSnapshot;
        invalidateWork();
        if (liveSessionSnapshot == null || (liveSessionSnapshot2 != null && (liveSessionSnapshot2.getAccountId() != liveSessionSnapshot.getAccountId() || liveSessionSnapshot2.getServer() != liveSessionSnapshot.getServer()))) {
            this.endSeason = 0L;
        }
        this.api = null;
        this.apiSessionRevision = null;
        clearRows$default(this, 0, false, 1, null);
        publishState();
        loadIfReady$default(this, false, 1, null);
    }

    private final void moveToPage(int i) {
        invalidateWork();
        clearRows$default(this, RangesKt.coerceIn(i, 0, 80), false, 2, null);
        publishState();
        loadIfReady$default(this, false, 1, null);
    }

    static void clearRows$default(ArizonaBattlePassLeaderboardController arizonaBattlePassLeaderboardController, int i, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        if ((i2 & 2) != 0) {
            z = true;
        }
        arizonaBattlePassLeaderboardController.clearRows(i, z);
    }

    private final void clearRows(int i, boolean z) {
        ArizonaLeaderboardState arizonaLeaderboardState = this.state;
        List<ArizonaLeaderboardRow> emptyList = CollectionsKt.emptyList();
        long j = this.endSeason;
        String serverName = this.state.getServerName();
        if (!z) {
            serverName = null;
        }
        this.state = arizonaLeaderboardState.copy(emptyList, null, 0, i, j, 0L, false, serverName, this.isGlobal, false, null, this.opened ? readinessForContext() : ArizonaLeaderboardReadiness.IDLE, i > 0, false);
    }

    private final void invalidateWork() {
        this.generation++;
        Job job = this.requestJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Job job2 = this.pollJob;
        if (job2 != null) {
            Job.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        this.requestJob = null;
        this.pollJob = null;
    }

    static void loadIfReady$default(ArizonaBattlePassLeaderboardController arizonaBattlePassLeaderboardController, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        arizonaBattlePassLeaderboardController.loadIfReady(z);
    }

    public final void loadIfReady(boolean z) {
        if (!this.opened || this.disposed) {
            return;
        }
        LiveSessionSnapshot value = TokenManagerKt.getLiveSession().getValue();
        if (value == null || !isUsableSession(value)) {
            this.state = ArizonaLeaderboardState.copy$default(this.state, null, null, 0, 0, this.endSeason, 0L, false, null, this.isGlobal, false, null, ArizonaLeaderboardReadiness.WAITING_FOR_SESSION, false, false, 12527, null);
            publishState();
            return;
        }
        long j = this.endSeason;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        ArizonaLeaderboardState arizonaLeaderboardState = this.state;
        if (i <= 0) {
            this.state = ArizonaLeaderboardState.copy$default(arizonaLeaderboardState, null, null, 0, 0, j, 0L, false, null, this.isGlobal, false, null, ArizonaLeaderboardReadiness.WAITING_FOR_SEASON, false, false, 12527, null);
            publishState();
        } else if (!arizonaLeaderboardState.getLoading() || z) {
            startRequest(value);
        }
    }

    private final void startRequest(LiveSessionSnapshot liveSessionSnapshot) {
        Job launch$default;
        Job job = this.requestJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Job job2 = this.pollJob;
        if (job2 != null) {
            Job.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        this.generation++;
        RequestContext requestContext = new RequestContext(this.generation, liveSessionSnapshot.getRevision(), liveSessionSnapshot.getToken(), liveSessionSnapshot.getServer(), this.endSeason, this.isGlobal, RangesKt.coerceIn(this.state.getOffset(), 0, 80));
        this.state = ArizonaLeaderboardState.copy$default(this.state, null, null, 0, requestContext.getOffset(), requestContext.getEndSeason(), 0L, false, null, requestContext.isGlobal(), true, null, ArizonaLeaderboardReadiness.LOADING, requestContext.getOffset() > 0, false, 8423, null);
        publishState();
        launch$default = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new ArizonaBattlePassLeaderboardController$startRequest$1(this, requestContext, serviceFor(liveSessionSnapshot), null), 3, null);
        this.requestJob = launch$default;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object loadPage(ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassLeaderboardApi r12, ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassLeaderboardController.RequestContext r13, kotlin.coroutines.Continuation<? super ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassLeaderboardController.LoadResult> r14) {
        /*
            r11 = this;
            boolean r0 = r14 instanceof ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassLeaderboardController$loadPage$1
            if (r0 == 0) goto L14
            r0 = r14
            ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassLeaderboardController$loadPage$1 r0 = (ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassLeaderboardController$loadPage$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r14 = r0.label
            int r14 = r14 - r2
            r0.label = r14
            goto L19
        L14:
            ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassLeaderboardController$loadPage$1 r0 = new ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassLeaderboardController$loadPage$1
            r0.<init>(r11, r14)
        L19:
            r10 = r0
            java.lang.Object r14 = r10.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r10.label
            r2 = 1
            if (r1 == 0) goto L3b
            if (r1 != r2) goto L33
            java.lang.Object r12 = r10.L$1
            ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassLeaderboardController$RequestContext r12 = (ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassLeaderboardController.RequestContext) r12
            java.lang.Object r12 = r10.L$0
            ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassLeaderboardApi r12 = (ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassLeaderboardApi) r12
            kotlin.ResultKt.throwOnFailure(r14)
            goto L84
        L33:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L3b:
            kotlin.ResultKt.throwOnFailure(r14)
            java.lang.String r14 = r13.getToken()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Bearer "
            r1.<init>(r3)
            java.lang.StringBuilder r14 = r1.append(r14)
            java.lang.String r14 = r14.toString()
            int r4 = r13.getServer()
            long r5 = r13.getEndSeason()
            boolean r1 = r13.isGlobal()
            if (r1 == 0) goto L62
            java.lang.String r1 = "global"
            goto L64
        L62:
            java.lang.String r1 = "local"
        L64:
            r7 = r1
            int r8 = r13.getOffset()
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r12)
            r10.L$0 = r1
            java.lang.Object r13 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r13)
            r10.L$1 = r13
            r10.label = r2
            java.lang.String r3 = "arizona"
            r9 = 20
            r1 = r12
            r2 = r14
            java.lang.Object r14 = r1.getLeaderboard(r2, r3, r4, r5, r7, r8, r9, r10)
            if (r14 != r0) goto L84
            return r0
        L84:
            retrofit2.Response r14 = (retrofit2.Response) r14
            boolean r12 = r14.isSuccessful()
            if (r12 == 0) goto La6
            java.lang.Object r11 = r14.body()
            ru.mrlargha.feature.battlepassWinter2025.data.ArizonaLeaderboardResponse r11 = (ru.mrlargha.feature.battlepassWinter2025.data.ArizonaLeaderboardResponse) r11
            if (r11 == 0) goto L9c
            ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassLeaderboardController$LoadResult$Success r12 = new ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassLeaderboardController$LoadResult$Success
            r12.<init>(r11)
            ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassLeaderboardController$LoadResult r12 = (ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassLeaderboardController.LoadResult) r12
            return r12
        L9c:
            ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassLeaderboardController$LoadResult$Failure r11 = new ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassLeaderboardController$LoadResult$Failure
            ru.mrlargha.feature.battlepassWinter2025.data.ArizonaLeaderboardError r12 = ru.mrlargha.feature.battlepassWinter2025.data.ArizonaLeaderboardError.SERVER
            r11.<init>(r12)
            ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassLeaderboardController$LoadResult r11 = (ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassLeaderboardController.LoadResult) r11
            return r11
        La6:
            ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassLeaderboardController$LoadResult$Failure r12 = new ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassLeaderboardController$LoadResult$Failure
            ru.mrlargha.feature.battlepassWinter2025.data.ArizonaLeaderboardError r11 = r11.classifyError(r14)
            r12.<init>(r11)
            ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassLeaderboardController$LoadResult r12 = (ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassLeaderboardController.LoadResult) r12
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassLeaderboardController.loadPage(ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassLeaderboardApi, ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassLeaderboardController$RequestContext, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final ArizonaLeaderboardError classifyError(Response<ArizonaLeaderboardResponse> response) {
        ResponseBody errorBody = response.errorBody();
        String readErrorCode = errorBody != null ? readErrorCode(errorBody) : null;
        if (response.code() == 401 || response.code() == 403) {
            return ArizonaLeaderboardError.ACCESS_DENIED;
        }
        if (response.code() == 400) {
            return ArizonaLeaderboardError.INVALID_QUERY;
        }
        if (response.code() == 503 || Intrinsics.areEqual(readErrorCode, "BATTLEPASS_NOT_READY")) {
            return ArizonaLeaderboardError.NOT_READY;
        }
        return ArizonaLeaderboardError.SERVER;
    }

    private final String readErrorCode(ResponseBody responseBody) {
        Object m9987constructorimpl;
        try {
            Result.Companion companion = Result.Companion;
            ArizonaBattlePassLeaderboardController arizonaBattlePassLeaderboardController = this;
            ArizonaLeaderboardErrorBody arizonaLeaderboardErrorBody = (ArizonaLeaderboardErrorBody) this.gson.fromJson(responseBody.string(), (Class<Object>) ArizonaLeaderboardErrorBody.class);
            m9987constructorimpl = Result.m9987constructorimpl(arizonaLeaderboardErrorBody != null ? arizonaLeaderboardErrorBody.getCode() : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            m9987constructorimpl = Result.m9987constructorimpl(ResultKt.createFailure(th));
        }
        return Result.m9993isFailureimpl(m9987constructorimpl) ? null : m9987constructorimpl;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void applySuccess(ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassLeaderboardController.RequestContext r22, ru.mrlargha.feature.battlepassWinter2025.data.ArizonaLeaderboardResponse r23) {
        /*
            r21 = this;
            r0 = r21
            int r1 = r23.getOffset()
            r2 = 80
            r3 = 0
            int r8 = kotlin.ranges.RangesKt.coerceIn(r1, r3, r2)
            int r1 = r23.getTotal()
            r2 = 100
            int r7 = kotlin.ranges.RangesKt.coerceIn(r1, r3, r2)
            java.util.List r1 = r23.getRows()
            if (r1 != 0) goto L21
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
        L21:
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            r2 = 20
            java.util.List r5 = kotlin.collections.CollectionsKt.take(r1, r2)
            ru.mrlargha.feature.battlepassWinter2025.data.ArizonaLeaderboardState r4 = r0.state
            ru.mrlargha.feature.battlepassWinter2025.data.ArizonaLeaderboardRow r6 = r23.getViewer()
            long r1 = r23.getEndSeason()
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            r2 = r1
            java.lang.Number r2 = (java.lang.Number) r2
            long r9 = r2.longValue()
            r11 = 0
            int r2 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            r9 = 0
            if (r2 <= 0) goto L46
            goto L47
        L46:
            r1 = r9
        L47:
            if (r1 == 0) goto L4e
            long r1 = r1.longValue()
            goto L52
        L4e:
            long r1 = r22.getEndSeason()
        L52:
            long r11 = r23.getUpdatedAt()
            boolean r13 = r23.getFrozen()
            java.lang.String r10 = r23.getServerName()
            if (r10 == 0) goto L6c
            r14 = r10
            java.lang.CharSequence r14 = (java.lang.CharSequence) r14
            boolean r14 = kotlin.text.StringsKt.isBlank(r14)
            if (r14 != 0) goto L6a
            r9 = r10
        L6a:
            if (r9 != 0) goto L72
        L6c:
            ru.mrlargha.feature.battlepassWinter2025.data.ArizonaLeaderboardState r9 = r0.state
            java.lang.String r9 = r9.getServerName()
        L72:
            r14 = r9
            boolean r15 = r22.isGlobal()
            if (r7 != 0) goto L7c
            ru.mrlargha.feature.battlepassWinter2025.data.ArizonaLeaderboardReadiness r9 = ru.mrlargha.feature.battlepassWinter2025.data.ArizonaLeaderboardReadiness.EMPTY
            goto L7e
        L7c:
            ru.mrlargha.feature.battlepassWinter2025.data.ArizonaLeaderboardReadiness r9 = ru.mrlargha.feature.battlepassWinter2025.data.ArizonaLeaderboardReadiness.READY
        L7e:
            r18 = r9
            r9 = 1
            if (r8 <= 0) goto L86
            r19 = r9
            goto L88
        L86:
            r19 = r3
        L88:
            int r10 = r8 + 20
            if (r10 >= r7) goto L8f
            r20 = r9
            goto L91
        L8f:
            r20 = r3
        L91:
            r16 = 0
            r17 = 0
            r9 = r1
            ru.mrlargha.feature.battlepassWinter2025.data.ArizonaLeaderboardState r1 = r4.copy(r5, r6, r7, r8, r9, r11, r13, r14, r15, r16, r17, r18, r19, r20)
            r0.state = r1
            r0.publishState()
            boolean r1 = r23.getFrozen()
            if (r1 != 0) goto Lac
            boolean r1 = r0.opened
            if (r1 == 0) goto Lac
            r0.schedulePolling()
        Lac:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassLeaderboardController.applySuccess(ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassLeaderboardController$RequestContext, ru.mrlargha.feature.battlepassWinter2025.data.ArizonaLeaderboardResponse):void");
    }

    public final void applyFailure(ArizonaLeaderboardError arizonaLeaderboardError) {
        this.state = ArizonaLeaderboardState.copy$default(this.state, null, null, 0, 0, 0L, 0L, false, null, false, false, arizonaLeaderboardError, ArizonaLeaderboardReadiness.ERROR, false, false, 12799, null);
        publishState();
        if (this.opened && !this.state.getFrozen() && TEMPORARY_RETRY_ERRORS.contains(arizonaLeaderboardError)) {
            schedulePolling();
        }
    }

    private final void schedulePolling() {
        Job launch$default;
        Job job = this.pollJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        launch$default = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new ArizonaBattlePassLeaderboardController$schedulePolling$1(this, null), 3, null);
        this.pollJob = launch$default;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassLeaderboardApi serviceFor(ru.mrlargha.commonui.utils.LiveSessionSnapshot r9) {
        /*
            r8 = this;
            ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassLeaderboardApi r0 = r8.api
            if (r0 == 0) goto L15
            java.lang.Long r0 = r8.apiSessionRevision
            long r1 = r9.getRevision()
            if (r0 != 0) goto Ld
            goto L15
        Ld:
            long r3 = r0.longValue()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 == 0) goto L37
        L15:
            ru.mrlargha.commonui.utils.ui.ArizonaRetrofit r1 = r8.retrofit
            java.lang.Class<ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassLeaderboardApi> r2 = ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassLeaderboardApi.class
            int r0 = r9.getServer()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
            r6 = 6
            r7 = 0
            r3 = 0
            r4 = 0
            java.lang.Object r0 = ru.mrlargha.commonui.utils.ui.ArizonaRetrofit.createExplicitSession$default(r1, r2, r3, r4, r5, r6, r7)
            ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassLeaderboardApi r0 = (ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassLeaderboardApi) r0
            r8.api = r0
            long r0 = r9.getRevision()
            java.lang.Long r9 = java.lang.Long.valueOf(r0)
            r8.apiSessionRevision = r9
        L37:
            ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassLeaderboardApi r8 = r8.api
            if (r8 == 0) goto L3c
            return r8
        L3c:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r9 = "Required value was null."
            java.lang.String r9 = r9.toString()
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassLeaderboardController.serviceFor(ru.mrlargha.commonui.utils.LiveSessionSnapshot):ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassLeaderboardApi");
    }

    public final boolean isCurrent(RequestContext requestContext) {
        LiveSessionSnapshot value = TokenManagerKt.getLiveSession().getValue();
        return this.opened && !this.disposed && this.generation == requestContext.getGeneration() && value != null && value.getRevision() == requestContext.getSessionRevision() && this.endSeason == requestContext.getEndSeason() && this.isGlobal == requestContext.isGlobal();
    }

    private final boolean isUsableSession(LiveSessionSnapshot liveSessionSnapshot) {
        return (liveSessionSnapshot == null || StringsKt.isBlank(liveSessionSnapshot.getToken()) || liveSessionSnapshot.getServer() < 0) ? false : true;
    }

    private final ArizonaLeaderboardReadiness readinessForContext() {
        return !isUsableSession(TokenManagerKt.getLiveSession().getValue()) ? ArizonaLeaderboardReadiness.WAITING_FOR_SESSION : this.endSeason <= 0 ? ArizonaLeaderboardReadiness.WAITING_FOR_SEASON : ArizonaLeaderboardReadiness.READY;
    }

    public final void publishState() {
        this.onState.invoke(this.state);
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0082\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001c\u001a\u00020\bHÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u000bHÆ\u0003J\t\u0010\u001f\u001a\u00020\bHÆ\u0003JO\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\bHÆ\u0001J\u0014\u0010!\u001a\u00020\u000b2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010#\u001a\u00020\bHÖ\u0081\u0004J\n\u0010$\u001a\u00020\u0006HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0017R\u0011\u0010\f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015¨\u0006%"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/ArizonaBattlePassLeaderboardController$RequestContext;", "", "generation", "", "sessionRevision", "token", "", "server", "", "endSeason", "isGlobal", "", TypedValues.CycleType.S_WAVE_OFFSET, "<init>", "(JJLjava/lang/String;IJZI)V", "getGeneration", "()J", "getSessionRevision", "getToken", "()Ljava/lang/String;", "getServer", "()I", "getEndSeason", "()Z", "getOffset", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class RequestContext {
        private final long endSeason;
        private final long generation;
        private final boolean isGlobal;
        private final int offset;
        private final int server;
        private final long sessionRevision;
        private final String token;

        public static RequestContext copy$default(RequestContext requestContext, long j, long j2, String str, int i, long j3, boolean z, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                j = requestContext.generation;
            }
            long j4 = j;
            if ((i3 & 2) != 0) {
                j2 = requestContext.sessionRevision;
            }
            return requestContext.copy(j4, j2, (i3 & 4) != 0 ? requestContext.token : str, (i3 & 8) != 0 ? requestContext.server : i, (i3 & 16) != 0 ? requestContext.endSeason : j3, (i3 & 32) != 0 ? requestContext.isGlobal : z, (i3 & 64) != 0 ? requestContext.offset : i2);
        }

        public final long component1() {
            return this.generation;
        }

        public final long component2() {
            return this.sessionRevision;
        }

        public final String component3() {
            return this.token;
        }

        public final int component4() {
            return this.server;
        }

        public final long component5() {
            return this.endSeason;
        }

        public final boolean component6() {
            return this.isGlobal;
        }

        public final int component7() {
            return this.offset;
        }

        public final RequestContext copy(long j, long j2, String token, int i, long j3, boolean z, int i2) {
            Intrinsics.checkNotNullParameter(token, "token");
            return new RequestContext(j, j2, token, i, j3, z, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof RequestContext) {
                RequestContext requestContext = (RequestContext) obj;
                return this.generation == requestContext.generation && this.sessionRevision == requestContext.sessionRevision && Intrinsics.areEqual(this.token, requestContext.token) && this.server == requestContext.server && this.endSeason == requestContext.endSeason && this.isGlobal == requestContext.isGlobal && this.offset == requestContext.offset;
            }
            return false;
        }

        public int hashCode() {
            return (((((((((((Long.hashCode(this.generation) * 31) + Long.hashCode(this.sessionRevision)) * 31) + this.token.hashCode()) * 31) + Integer.hashCode(this.server)) * 31) + Long.hashCode(this.endSeason)) * 31) + Boolean.hashCode(this.isGlobal)) * 31) + Integer.hashCode(this.offset);
        }

        public String toString() {
            long j = this.generation;
            long j2 = this.sessionRevision;
            String str = this.token;
            int i = this.server;
            long j3 = this.endSeason;
            boolean z = this.isGlobal;
            return "RequestContext(generation=" + j + ", sessionRevision=" + j2 + ", token=" + str + ", server=" + i + ", endSeason=" + j3 + ", isGlobal=" + z + ", offset=" + this.offset + ")";
        }

        public RequestContext(long j, long j2, String token, int i, long j3, boolean z, int i2) {
            Intrinsics.checkNotNullParameter(token, "token");
            this.generation = j;
            this.sessionRevision = j2;
            this.token = token;
            this.server = i;
            this.endSeason = j3;
            this.isGlobal = z;
            this.offset = i2;
        }

        public final long getGeneration() {
            return this.generation;
        }

        public final long getSessionRevision() {
            return this.sessionRevision;
        }

        public final String getToken() {
            return this.token;
        }

        public final int getServer() {
            return this.server;
        }

        public final long getEndSeason() {
            return this.endSeason;
        }

        public final boolean isGlobal() {
            return this.isGlobal;
        }

        public final int getOffset() {
            return this.offset;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\br\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/ArizonaBattlePassLeaderboardController$LoadResult;", "", "Success", "Failure", "Lru/mrlargha/feature/battlepassWinter2025/ArizonaBattlePassLeaderboardController$LoadResult$Failure;", "Lru/mrlargha/feature/battlepassWinter2025/ArizonaBattlePassLeaderboardController$LoadResult$Success;", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private interface LoadResult {

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/ArizonaBattlePassLeaderboardController$LoadResult$Success;", "Lru/mrlargha/feature/battlepassWinter2025/ArizonaBattlePassLeaderboardController$LoadResult;", "response", "Lru/mrlargha/feature/battlepassWinter2025/data/ArizonaLeaderboardResponse;", "<init>", "(Lru/mrlargha/feature/battlepassWinter2025/data/ArizonaLeaderboardResponse;)V", "getResponse", "()Lru/mrlargha/feature/battlepassWinter2025/data/ArizonaLeaderboardResponse;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final class Success implements LoadResult {
            private final ArizonaLeaderboardResponse response;

            public static Success copy$default(Success success, ArizonaLeaderboardResponse arizonaLeaderboardResponse, int i, Object obj) {
                if ((i & 1) != 0) {
                    arizonaLeaderboardResponse = success.response;
                }
                return success.copy(arizonaLeaderboardResponse);
            }

            public final ArizonaLeaderboardResponse component1() {
                return this.response;
            }

            public final Success copy(ArizonaLeaderboardResponse response) {
                Intrinsics.checkNotNullParameter(response, "response");
                return new Success(response);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Success) && Intrinsics.areEqual(this.response, ((Success) obj).response);
            }

            public int hashCode() {
                return this.response.hashCode();
            }

            public String toString() {
                return "Success(response=" + this.response + ")";
            }

            public Success(ArizonaLeaderboardResponse response) {
                Intrinsics.checkNotNullParameter(response, "response");
                this.response = response;
            }

            public final ArizonaLeaderboardResponse getResponse() {
                return this.response;
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/ArizonaBattlePassLeaderboardController$LoadResult$Failure;", "Lru/mrlargha/feature/battlepassWinter2025/ArizonaBattlePassLeaderboardController$LoadResult;", "error", "Lru/mrlargha/feature/battlepassWinter2025/data/ArizonaLeaderboardError;", "<init>", "(Lru/mrlargha/feature/battlepassWinter2025/data/ArizonaLeaderboardError;)V", "getError", "()Lru/mrlargha/feature/battlepassWinter2025/data/ArizonaLeaderboardError;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final class Failure implements LoadResult {
            private final ArizonaLeaderboardError error;

            public static Failure copy$default(Failure failure, ArizonaLeaderboardError arizonaLeaderboardError, int i, Object obj) {
                if ((i & 1) != 0) {
                    arizonaLeaderboardError = failure.error;
                }
                return failure.copy(arizonaLeaderboardError);
            }

            public final ArizonaLeaderboardError component1() {
                return this.error;
            }

            public final Failure copy(ArizonaLeaderboardError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                return new Failure(error);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Failure) && this.error == ((Failure) obj).error;
            }

            public int hashCode() {
                return this.error.hashCode();
            }

            public String toString() {
                return "Failure(error=" + this.error + ")";
            }

            public Failure(ArizonaLeaderboardError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                this.error = error;
            }

            public final ArizonaLeaderboardError getError() {
                return this.error;
            }
        }
    }
}

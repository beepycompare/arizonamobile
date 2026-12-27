package com.miami.game.feature.download.screen.ui;

import android.content.Context;
import android.net.Uri;
import androidx.core.content.ContextCompat;
import com.arkivanov.decompose.ComponentContext;
import com.arkivanov.decompose.ComponentContextFactory;
import com.arkivanov.essenty.backhandler.BackHandler;
import com.arkivanov.essenty.instancekeeper.InstanceKeeper;
import com.arkivanov.essenty.lifecycle.Lifecycle;
import com.arkivanov.essenty.statekeeper.StateKeeper;
import com.miami.game.core.build.config.BuildConfigRepository;
import com.miami.game.core.decompose.utils.CoroutineFeature;
import com.miami.game.core.decompose.utils.CoroutineFeatureImpl;
import com.miami.game.core.decompose.utils.SharedEventFlow;
import com.miami.game.core.files.updater.domain.FilesUpdaterInteractor;
import com.miami.game.core.foreground.service.DownloadService;
import com.miami.game.core.local.repository.common.LocalRepository;
import com.miami.game.feature.download.screen.ui.model.DownloadExternalUiStateHolder;
import com.miami.game.feature.download.screen.ui.model.DownloadScreenUiAction;
import com.miami.game.feature.download.screen.ui.model.DownloadScreenUiState;
import dagger.assisted.Assisted;
import dagger.assisted.AssistedFactory;
import dagger.assisted.AssistedInject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import timber.log.Timber;
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001PB3\b\u0001\u0012\f\b\u0001\u0010\u0003\u001a\u00020\u0001:\u0002\b\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u001a\u0002\b\r¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010)\u001a\u00020\u001eH\u0002J\u000e\u0010*\u001a\u00020\u001e2\u0006\u0010+\u001a\u00020,J\b\u0010-\u001a\u00020\u001eH\u0002J\u000e\u0010.\u001a\u00020\u001eH\u0082@¢\u0006\u0002\u0010/J\b\u00100\u001a\u00020\u001eH\u0002J\u0014\u00101\u001a\u00020\u001e2\n\u00102\u001a\u000603j\u0002`4H\u0002J\u0010\u00105\u001a\u00020\u001e2\u0006\u00106\u001a\u00020\u0019H\u0002J\u0006\u00107\u001a\u00020\u001eR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR \u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010#\u001a\u00020$X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u0012\u00108\u001a\u000209X\u0096\u0005¢\u0006\u0006\u001a\u0004\b:\u0010;R\u0018\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00010=X\u0096\u0005¢\u0006\u0006\u001a\u0004\b>\u0010?R\u0012\u0010@\u001a\u00020AX\u0096\u0005¢\u0006\u0006\u001a\u0004\bB\u0010CR\u0012\u0010D\u001a\u00020EX\u0096\u0005¢\u0006\u0006\u001a\u0004\bF\u0010GR\u0012\u0010H\u001a\u00020IX\u0096\u0005¢\u0006\u0006\u001a\u0004\bJ\u0010KR\u0012\u0010L\u001a\u00020MX\u0096\u0005¢\u0006\u0006\u001a\u0004\bN\u0010OÊ\u0001\f\bR\u0012\b\bS\u0012\u0004\b\u0003\u0010\u0000¨\u0006Q"}, d2 = {"Lcom/miami/game/feature/download/screen/ui/DownloadScreenComponent;", "Lcom/arkivanov/decompose/ComponentContext;", "Lcom/miami/game/core/decompose/utils/CoroutineFeature;", "componentContext", "Ldagger/assisted/Assisted;", "filesUpdaterInteractor", "Lcom/miami/game/core/files/updater/domain/FilesUpdaterInteractor;", "buildConfigRepository", "Lcom/miami/game/core/build/config/BuildConfigRepository;", "localRepository", "Lcom/miami/game/core/local/repository/common/LocalRepository;", "<init>", "(Lcom/arkivanov/decompose/ComponentContext;Lcom/miami/game/core/files/updater/domain/FilesUpdaterInteractor;Lcom/miami/game/core/build/config/BuildConfigRepository;Lcom/miami/game/core/local/repository/common/LocalRepository;)V", "Ldagger/assisted/AssistedInject;", "videoUri", "Landroid/net/Uri;", "stateStore", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/miami/game/feature/download/screen/ui/model/DownloadScreenUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "uiAction", "Lcom/miami/game/core/decompose/utils/SharedEventFlow;", "Lcom/miami/game/feature/download/screen/ui/model/DownloadScreenUiAction;", "getUiAction", "()Lcom/miami/game/core/decompose/utils/SharedEventFlow;", "onRetry", "Lkotlin/Function0;", "", "getOnRetry", "()Lkotlin/jvm/functions/Function0;", "setOnRetry", "(Lkotlin/jvm/functions/Function0;)V", "errorMessage", "", "getErrorMessage", "()Ljava/lang/String;", "setErrorMessage", "(Ljava/lang/String;)V", "initVmState", "startService", "context", "Landroid/content/Context;", "observeExternal", "onStartDownloadGame", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onCancelDownloadGame", "handleError", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "emitUiAction", "action", "onSoundClick", "backHandler", "Lcom/arkivanov/essenty/backhandler/BackHandler;", "getBackHandler", "()Lcom/arkivanov/essenty/backhandler/BackHandler;", "componentContextFactory", "Lcom/arkivanov/decompose/ComponentContextFactory;", "getComponentContextFactory", "()Lcom/arkivanov/decompose/ComponentContextFactory;", "instanceKeeper", "Lcom/arkivanov/essenty/instancekeeper/InstanceKeeper;", "getInstanceKeeper", "()Lcom/arkivanov/essenty/instancekeeper/InstanceKeeper;", "lifecycle", "Lcom/arkivanov/essenty/lifecycle/Lifecycle;", "getLifecycle", "()Lcom/arkivanov/essenty/lifecycle/Lifecycle;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "getScope", "()Lkotlinx/coroutines/CoroutineScope;", "stateKeeper", "Lcom/arkivanov/essenty/statekeeper/StateKeeper;", "getStateKeeper", "()Lcom/arkivanov/essenty/statekeeper/StateKeeper;", "Factory", "download-screen", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class DownloadScreenComponent implements ComponentContext, CoroutineFeature {
    public static final int $stable = 8;
    private final ComponentContext $$delegate_0;
    private final CoroutineFeatureImpl $$delegate_1;
    private final BuildConfigRepository buildConfigRepository;
    private String errorMessage;
    private final FilesUpdaterInteractor filesUpdaterInteractor;
    private final LocalRepository localRepository;
    private Function0<Unit> onRetry;
    private final MutableStateFlow<DownloadScreenUiState> stateStore;
    private final SharedEventFlow<DownloadScreenUiAction> uiAction;
    private final StateFlow<DownloadScreenUiState> uiState;
    private final Uri videoUri;

    @AssistedFactory
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\bç\u0080\u0001\u0018\u00002\u00020\u0001J\u0011\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦\u0002Ê\u0001\u0002\b\u0007¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/miami/game/feature/download/screen/ui/DownloadScreenComponent$Factory;", "", "invoke", "Lcom/miami/game/feature/download/screen/ui/DownloadScreenComponent;", "componentContext", "Lcom/arkivanov/decompose/ComponentContext;", "download-screen", "Ldagger/assisted/AssistedFactory;"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public interface Factory {
        DownloadScreenComponent invoke(ComponentContext componentContext);
    }

    @Override
    public BackHandler getBackHandler() {
        return this.$$delegate_0.getBackHandler();
    }

    @Override
    public ComponentContextFactory<ComponentContext> getComponentContextFactory() {
        return this.$$delegate_0.getComponentContextFactory();
    }

    @Override
    public InstanceKeeper getInstanceKeeper() {
        return this.$$delegate_0.getInstanceKeeper();
    }

    @Override
    public Lifecycle getLifecycle() {
        return this.$$delegate_0.getLifecycle();
    }

    @Override
    public CoroutineScope getScope() {
        return this.$$delegate_1.getScope();
    }

    @Override
    public StateKeeper getStateKeeper() {
        return this.$$delegate_0.getStateKeeper();
    }

    @AssistedInject
    public DownloadScreenComponent(@Assisted ComponentContext componentContext, FilesUpdaterInteractor filesUpdaterInteractor, BuildConfigRepository buildConfigRepository, LocalRepository localRepository) {
        Intrinsics.checkNotNullParameter(componentContext, "componentContext");
        Intrinsics.checkNotNullParameter(filesUpdaterInteractor, "filesUpdaterInteractor");
        Intrinsics.checkNotNullParameter(buildConfigRepository, "buildConfigRepository");
        Intrinsics.checkNotNullParameter(localRepository, "localRepository");
        this.$$delegate_0 = componentContext;
        this.$$delegate_1 = new CoroutineFeatureImpl(componentContext);
        this.filesUpdaterInteractor = filesUpdaterInteractor;
        this.buildConfigRepository = buildConfigRepository;
        this.localRepository = localRepository;
        Uri parse = Uri.parse("asset:///downloading_video.webm");
        this.videoUri = parse;
        MutableStateFlow<DownloadScreenUiState> MutableStateFlow = StateFlowKt.MutableStateFlow(DownloadScreenUiState.Companion.initial(parse, buildConfigRepository.isArizona()));
        this.stateStore = MutableStateFlow;
        this.uiState = FlowKt.stateIn(FlowKt.asStateFlow(MutableStateFlow), getScope(), SharingStarted.Companion.getEagerly(), DownloadScreenUiState.Companion.initial(parse, buildConfigRepository.isArizona()));
        this.uiAction = new SharedEventFlow<>();
        this.onRetry = new Function0() {
            @Override
            public final Object invoke() {
                Unit unit;
                unit = Unit.INSTANCE;
                return unit;
            }
        };
        this.errorMessage = "";
        initVmState();
    }

    public final StateFlow<DownloadScreenUiState> getUiState() {
        return this.uiState;
    }

    public final SharedEventFlow<DownloadScreenUiAction> getUiAction() {
        return this.uiAction;
    }

    public final Function0<Unit> getOnRetry() {
        return this.onRetry;
    }

    public final void setOnRetry(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.onRetry = function0;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final void setErrorMessage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.errorMessage = str;
    }

    private final void initVmState() {
        Timber.Forest.d("initVmState", new Object[0]);
        BuildersKt__Builders_commonKt.launch$default(getScope(), null, null, new DownloadScreenComponent$initVmState$$inlined$launchSafe$default$1(null, this, this), 3, null);
    }

    public final void startService(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ContextCompat.startForegroundService(context, DownloadService.Companion.newIntent(context));
    }

    public final void observeExternal() {
        FlowKt.launchIn(FlowKt.onEach(DownloadExternalUiStateHolder.INSTANCE.getState(), new DownloadScreenComponent$observeExternal$1(this, null)), getScope());
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object onStartDownloadGame(kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.miami.game.feature.download.screen.ui.DownloadScreenComponent$onStartDownloadGame$1
            if (r0 == 0) goto L14
            r0 = r6
            com.miami.game.feature.download.screen.ui.DownloadScreenComponent$onStartDownloadGame$1 r0 = (com.miami.game.feature.download.screen.ui.DownloadScreenComponent$onStartDownloadGame$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.miami.game.feature.download.screen.ui.DownloadScreenComponent$onStartDownloadGame$1 r0 = new com.miami.game.feature.download.screen.ui.DownloadScreenComponent$onStartDownloadGame$1
            r0.<init>(r5, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4a
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            kotlin.ResultKt.throwOnFailure(r6)
            timber.log.Timber$Forest r6 = timber.log.Timber.Forest
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.String r4 = "onClickDownloadGame"
            r6.d(r4, r2)
            com.miami.game.core.files.updater.domain.FilesUpdaterInteractor r5 = r5.filesUpdaterInteractor
            r0.label = r3
            java.lang.Object r5 = r5.downloadGame(r0)
            if (r5 != r1) goto L4a
            return r1
        L4a:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.feature.download.screen.ui.DownloadScreenComponent.onStartDownloadGame(kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void onCancelDownloadGame() {
        Timber.Forest.d("onCancelDownloadGame", new Object[0]);
        BuildersKt__Builders_commonKt.launch$default(getScope(), null, null, new DownloadScreenComponent$onCancelDownloadGame$$inlined$launchSafe$default$1(null, this, this), 3, null);
    }

    public final void handleError(Exception exc) {
        Exception exc2 = exc;
        Timber.Forest.e(exc2);
        Timber.Forest.e(exc2);
        this.onRetry = new Function0() {
            @Override
            public final Object invoke() {
                return DownloadScreenComponent.handleError$lambda$0(DownloadScreenComponent.this);
            }
        };
        this.errorMessage = "";
        emitUiAction(DownloadScreenUiAction.NoNetworkError.INSTANCE);
    }

    static final Unit handleError$lambda$0(DownloadScreenComponent downloadScreenComponent) {
        downloadScreenComponent.initVmState();
        return Unit.INSTANCE;
    }

    private final void emitUiAction(DownloadScreenUiAction downloadScreenUiAction) {
        BuildersKt__Builders_commonKt.launch$default(getScope(), null, null, new DownloadScreenComponent$emitUiAction$1(this, downloadScreenUiAction, null), 3, null);
    }

    public final void onSoundClick() {
        BuildersKt__Builders_commonKt.launch$default(getScope(), null, null, new DownloadScreenComponent$onSoundClick$1(this, !this.stateStore.getValue().getSoundOn(), null), 3, null);
    }
}

package com.miami.game.feature.download.dialog.ui.common;

import android.content.res.Resources;
import android.net.Uri;
import androidx.constraintlayout.widget.ConstraintLayout;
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
import com.miami.game.core.external.navigation.model.ExternalNavigationAction;
import com.miami.game.core.privacy.privacyInteractor;
import com.miami.game.core.ui.utils.extensions.ExtensionsBrowseKt;
import com.miami.game.feature.download.dialog.ui.common.model.CommonDialogUiAction;
import com.miami.game.feature.download.dialog.ui.common.model.CommonDialogUiState;
import dagger.assisted.Assisted;
import dagger.assisted.AssistedFactory;
import dagger.assisted.AssistedInject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import timber.log.Timber;
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001BBA\b\u0001\u0012\f\b\u0001\u0010\u0003\u001a\u00020\u0001:\u0002\b\u0004\u0012\f\b\u0001\u0010\u0005\u001a\u00020\u0006:\u0002\b\u0004\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u001a\u0002\b\u000f¢\u0006\u0004\b\r\u0010\u000eJ\u0006\u0010!\u001a\u00020\"J\u0006\u0010#\u001a\u00020\"J\u0006\u0010$\u001a\u00020\"J\u0010\u0010%\u001a\u00020\"2\u0006\u0010&\u001a\u00020\u001bH\u0002J\u0006\u0010'\u001a\u00020\"J\u0006\u0010(\u001a\u00020\"J\u0010\u0010)\u001a\u00020\"2\u0006\u0010&\u001a\u00020\u001fH\u0002R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001a¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001dR\u0012\u0010*\u001a\u00020+X\u0096\u0005¢\u0006\u0006\u001a\u0004\b,\u0010-R\u0018\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00010/X\u0096\u0005¢\u0006\u0006\u001a\u0004\b0\u00101R\u0012\u00102\u001a\u000203X\u0096\u0005¢\u0006\u0006\u001a\u0004\b4\u00105R\u0012\u00106\u001a\u000207X\u0096\u0005¢\u0006\u0006\u001a\u0004\b8\u00109R\u0012\u0010:\u001a\u00020;X\u0096\u0005¢\u0006\u0006\u001a\u0004\b<\u0010=R\u0012\u0010>\u001a\u00020?X\u0096\u0005¢\u0006\u0006\u001a\u0004\b@\u0010AÊ\u0001\f\bD\u0012\b\bE\u0012\u0004\b\u0003\u0010\u0000¨\u0006C"}, d2 = {"Lcom/miami/game/feature/download/dialog/ui/common/CommonDialogComponent;", "Lcom/arkivanov/decompose/ComponentContext;", "Lcom/miami/game/core/decompose/utils/CoroutineFeature;", "componentContext", "Ldagger/assisted/Assisted;", "description", "", "resources", "Landroid/content/res/Resources;", "buildConfig", "Lcom/miami/game/core/build/config/BuildConfigRepository;", "privacyInteractor", "Lcom/miami/game/core/privacy/privacyInteractor;", "<init>", "(Lcom/arkivanov/decompose/ComponentContext;Ljava/lang/String;Landroid/content/res/Resources;Lcom/miami/game/core/build/config/BuildConfigRepository;Lcom/miami/game/core/privacy/privacyInteractor;)V", "Ldagger/assisted/AssistedInject;", "getDescription", "()Ljava/lang/String;", "stateStore", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/miami/game/feature/download/dialog/ui/common/model/CommonDialogUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "uiAction", "Lcom/miami/game/core/decompose/utils/SharedEventFlow;", "Lcom/miami/game/feature/download/dialog/ui/common/model/CommonDialogUiAction;", "getUiAction", "()Lcom/miami/game/core/decompose/utils/SharedEventFlow;", "externalNavigationAction", "Lcom/miami/game/core/external/navigation/model/ExternalNavigationAction;", "getExternalNavigationAction", "onConfirm", "", "onAccept", "onDismiss", "emitUiAction", "action", "openPolicy", "openTerms", "emitExternalNavigationAction", "backHandler", "Lcom/arkivanov/essenty/backhandler/BackHandler;", "getBackHandler", "()Lcom/arkivanov/essenty/backhandler/BackHandler;", "componentContextFactory", "Lcom/arkivanov/decompose/ComponentContextFactory;", "getComponentContextFactory", "()Lcom/arkivanov/decompose/ComponentContextFactory;", "instanceKeeper", "Lcom/arkivanov/essenty/instancekeeper/InstanceKeeper;", "getInstanceKeeper", "()Lcom/arkivanov/essenty/instancekeeper/InstanceKeeper;", "lifecycle", "Lcom/arkivanov/essenty/lifecycle/Lifecycle;", "getLifecycle", "()Lcom/arkivanov/essenty/lifecycle/Lifecycle;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "getScope", "()Lkotlinx/coroutines/CoroutineScope;", "stateKeeper", "Lcom/arkivanov/essenty/statekeeper/StateKeeper;", "getStateKeeper", "()Lcom/arkivanov/essenty/statekeeper/StateKeeper;", "Factory", "dialogs", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class CommonDialogComponent implements ComponentContext, CoroutineFeature {
    public static final int $stable = 8;
    private final ComponentContext $$delegate_0;
    private final CoroutineFeatureImpl $$delegate_1;
    private final BuildConfigRepository buildConfig;
    private final String description;
    private final SharedEventFlow<ExternalNavigationAction> externalNavigationAction;
    private final privacyInteractor privacyInteractor;
    private final Resources resources;
    private final MutableStateFlow<CommonDialogUiState> stateStore;
    private final SharedEventFlow<CommonDialogUiAction> uiAction;
    private final StateFlow<CommonDialogUiState> uiState;

    @AssistedFactory
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\bç\u0080\u0001\u0018\u00002\u00020\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H¦\u0002Ê\u0001\u0002\b\t¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/miami/game/feature/download/dialog/ui/common/CommonDialogComponent$Factory;", "", "invoke", "Lcom/miami/game/feature/download/dialog/ui/common/CommonDialogComponent;", "componentContext", "Lcom/arkivanov/decompose/ComponentContext;", "description", "", "dialogs", "Ldagger/assisted/AssistedFactory;"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public interface Factory {
        CommonDialogComponent invoke(ComponentContext componentContext, String str);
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
    public CommonDialogComponent(@Assisted ComponentContext componentContext, @Assisted String description, Resources resources, BuildConfigRepository buildConfig, privacyInteractor privacyInteractor) {
        Intrinsics.checkNotNullParameter(componentContext, "componentContext");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(resources, "resources");
        Intrinsics.checkNotNullParameter(buildConfig, "buildConfig");
        Intrinsics.checkNotNullParameter(privacyInteractor, "privacyInteractor");
        this.$$delegate_0 = componentContext;
        this.$$delegate_1 = new CoroutineFeatureImpl(componentContext);
        this.description = description;
        this.resources = resources;
        this.buildConfig = buildConfig;
        this.privacyInteractor = privacyInteractor;
        MutableStateFlow<CommonDialogUiState> MutableStateFlow = StateFlowKt.MutableStateFlow(CommonDialogUiState.Companion.initial(buildConfig.isArizona(), description));
        this.stateStore = MutableStateFlow;
        this.uiState = FlowKt.stateIn(FlowKt.asStateFlow(MutableStateFlow), getScope(), SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 5000L, 0L, 2, null), CommonDialogUiState.Companion.initial(buildConfig.isArizona(), description));
        this.uiAction = new SharedEventFlow<>();
        this.externalNavigationAction = new SharedEventFlow<>();
        BuildersKt__Builders_commonKt.launch$default(getScope(), null, null, new AnonymousClass1(null), 3, null);
    }

    public final String getDescription() {
        return this.description;
    }

    public final StateFlow<CommonDialogUiState> getUiState() {
        return this.uiState;
    }

    public final SharedEventFlow<CommonDialogUiAction> getUiAction() {
        return this.uiAction;
    }

    public final SharedEventFlow<ExternalNavigationAction> getExternalNavigationAction() {
        return this.externalNavigationAction;
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
    @DebugMetadata(c = "com.miami.game.feature.download.dialog.ui.common.CommonDialogComponent$1", f = "CommonDialogComponent.kt", i = {0, 0, 0}, l = {ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_BOTTOM_OF}, m = "invokeSuspend", n = {"$this$update$iv", "prevValue$iv", "it"}, nl = {ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF}, s = {"L$0", "L$2", "L$3"}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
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
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r18) {
            /*
                r17 = this;
                r0 = r17
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 0
                r4 = 1
                if (r2 == 0) goto L34
                if (r2 != r4) goto L2c
                int r2 = r0.I$0
                java.lang.Object r5 = r0.L$4
                com.miami.game.feature.download.dialog.ui.common.model.CommonDialogUiState r5 = (com.miami.game.feature.download.dialog.ui.common.model.CommonDialogUiState) r5
                java.lang.Object r6 = r0.L$3
                com.miami.game.feature.download.dialog.ui.common.model.CommonDialogUiState r6 = (com.miami.game.feature.download.dialog.ui.common.model.CommonDialogUiState) r6
                java.lang.Object r6 = r0.L$2
                java.lang.Object r7 = r0.L$1
                com.miami.game.feature.download.dialog.ui.common.CommonDialogComponent r7 = (com.miami.game.feature.download.dialog.ui.common.CommonDialogComponent) r7
                java.lang.Object r8 = r0.L$0
                kotlinx.coroutines.flow.MutableStateFlow r8 = (kotlinx.coroutines.flow.MutableStateFlow) r8
                kotlin.ResultKt.throwOnFailure(r18)
                r14 = r6
                r6 = r5
                r5 = r2
                r2 = r18
            L2a:
                r15 = r7
                goto L69
            L2c:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L34:
                kotlin.ResultKt.throwOnFailure(r18)
                com.miami.game.feature.download.dialog.ui.common.CommonDialogComponent r2 = com.miami.game.feature.download.dialog.ui.common.CommonDialogComponent.this
                kotlinx.coroutines.flow.MutableStateFlow r2 = com.miami.game.feature.download.dialog.ui.common.CommonDialogComponent.access$getStateStore$p(r2)
                com.miami.game.feature.download.dialog.ui.common.CommonDialogComponent r5 = com.miami.game.feature.download.dialog.ui.common.CommonDialogComponent.this
                r7 = r5
            L40:
                r8 = r2
                java.lang.Object r6 = r8.getValue()
                r5 = r6
                com.miami.game.feature.download.dialog.ui.common.model.CommonDialogUiState r5 = (com.miami.game.feature.download.dialog.ui.common.model.CommonDialogUiState) r5
                com.miami.game.core.privacy.privacyInteractor r2 = com.miami.game.feature.download.dialog.ui.common.CommonDialogComponent.access$getPrivacyInteractor$p(r7)
                r0.L$0 = r8
                r0.L$1 = r7
                r0.L$2 = r6
                java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
                r0.L$3 = r9
                r0.L$4 = r5
                r0.I$0 = r3
                r0.label = r4
                java.lang.Object r2 = r2.isPrivacyAccepted(r0)
                if (r2 != r1) goto L65
                return r1
            L65:
                r14 = r6
                r6 = r5
                r5 = r3
                goto L2a
            L69:
                if (r5 == 0) goto L6d
                r7 = r4
                goto L6e
            L6d:
                r7 = r3
            L6e:
                java.lang.Boolean r2 = (java.lang.Boolean) r2
                boolean r2 = r2.booleanValue()
                r12 = 29
                r13 = 0
                r9 = 0
                r10 = 0
                r11 = 0
                r16 = r8
                r8 = r2
                r2 = r16
                com.miami.game.feature.download.dialog.ui.common.model.CommonDialogUiState r5 = com.miami.game.feature.download.dialog.ui.common.model.CommonDialogUiState.copy$default(r6, r7, r8, r9, r10, r11, r12, r13)
                boolean r5 = r2.compareAndSet(r14, r5)
                if (r5 == 0) goto L8c
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L8c:
                r7 = r15
                goto L40
            */
            throw new UnsupportedOperationException("Method not decompiled: com.miami.game.feature.download.dialog.ui.common.CommonDialogComponent.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final void onConfirm() {
        Timber.Forest.d("onConfirm", new Object[0]);
        emitUiAction(CommonDialogUiAction.Confirm.INSTANCE);
    }

    public final void onAccept() {
        this.privacyInteractor.acceptPrivacy();
    }

    public final void onDismiss() {
        Timber.Forest.d("onDismiss", new Object[0]);
        emitUiAction(CommonDialogUiAction.Cancel.INSTANCE);
    }

    private final void emitUiAction(CommonDialogUiAction commonDialogUiAction) {
        BuildersKt__Builders_commonKt.launch$default(getScope(), null, null, new CommonDialogComponent$emitUiAction$1(this, commonDialogUiAction, null), 3, null);
    }

    public final void openPolicy() {
        Uri uriOrNull = ExtensionsBrowseKt.toUriOrNull(this.uiState.getValue().getPolicyLink());
        if (uriOrNull == null) {
            return;
        }
        emitExternalNavigationAction(new ExternalNavigationAction.OpenUri(uriOrNull));
    }

    public final void openTerms() {
        Uri uriOrNull = ExtensionsBrowseKt.toUriOrNull(this.uiState.getValue().getTermsLink());
        if (uriOrNull == null) {
            return;
        }
        emitExternalNavigationAction(new ExternalNavigationAction.OpenUri(uriOrNull));
    }

    private final void emitExternalNavigationAction(ExternalNavigationAction externalNavigationAction) {
        BuildersKt__Builders_commonKt.launch$default(getScope(), null, null, new CommonDialogComponent$emitExternalNavigationAction$1(this, externalNavigationAction, null), 3, null);
    }
}

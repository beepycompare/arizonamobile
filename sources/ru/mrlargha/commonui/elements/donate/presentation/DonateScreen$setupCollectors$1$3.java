package ru.mrlargha.commonui.elements.donate.presentation;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.List;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import ru.mrlargha.commonui.elements.donate.presentation.DonateScreen;
import ru.mrlargha.commonui.elements.donate.presentation.UiState;
import ru.mrlargha.commonui.elements.donate.presentation.models.DonatePayPassLevel;
import ru.mrlargha.commonui.elements.donate.presentation.pages.DonatePayPass;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "ru.mrlargha.commonui.elements.donate.presentation.DonateScreen$setupCollectors$1$3", f = "DonateScreen.kt", i = {}, l = {419}, m = "invokeSuspend", n = {}, nl = {429}, s = {}, v = 2)
final class DonateScreen$setupCollectors$1$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final long $currentSessionGeneration;
    final DonateStates $sessionStates;
    int label;
    final DonateScreen this$0;

    DonateScreen$setupCollectors$1$3(DonateStates donateStates, DonateScreen donateScreen, long j, Continuation<? super DonateScreen$setupCollectors$1$3> continuation) {
        super(2, continuation);
        this.$sessionStates = donateStates;
        this.this$0 = donateScreen;
        this.$currentSessionGeneration = j;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DonateScreen$setupCollectors$1$3(this.$sessionStates, this.this$0, this.$currentSessionGeneration, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((DonateScreen$setupCollectors$1$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
    @DebugMetadata(c = "ru.mrlargha.commonui.elements.donate.presentation.DonateScreen$setupCollectors$1$3$1", f = "DonateScreen.kt", i = {}, l = {TypedValues.CycleType.TYPE_EASING}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final long $currentSessionGeneration;
        final DonateStates $sessionStates;
        int label;
        final DonateScreen this$0;

        AnonymousClass1(DonateStates donateStates, DonateScreen donateScreen, long j, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$sessionStates = donateStates;
            this.this$0 = donateScreen;
            this.$currentSessionGeneration = j;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$sessionStates, this.this$0, this.$currentSessionGeneration, continuation);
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
                StateFlow<UiState<List<DonatePayPassLevel>>> payPassLevelsState = this.$sessionStates.getPayPassLevelsState();
                final DonateScreen donateScreen = this.this$0;
                final DonateStates donateStates = this.$sessionStates;
                final long j = this.$currentSessionGeneration;
                this.label = 1;
                if (payPassLevelsState.collect(new FlowCollector() {
                    @Override
                    public Object emit(Object obj2, Continuation continuation) {
                        return emit((UiState) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(UiState<? extends List<DonatePayPassLevel>> uiState, Continuation<? super Unit> continuation) {
                        boolean isCurrentSession;
                        Map map;
                        isCurrentSession = DonateScreen.this.isCurrentSession(donateStates, j);
                        if (isCurrentSession) {
                            map = DonateScreen.this.pages;
                            Object obj2 = map.get(DonateScreen.Pages.PAYPASS);
                            DonatePayPass donatePayPass = obj2 instanceof DonatePayPass ? (DonatePayPass) obj2 : null;
                            if (donatePayPass == null) {
                                return Unit.INSTANCE;
                            }
                            if (uiState instanceof UiState.Successful) {
                                donatePayPass.applyCatalog((List) ((UiState.Successful) uiState).getData());
                            } else if (!(uiState instanceof UiState.Error) && !(uiState instanceof UiState.Loading)) {
                                throw new NoWhenBranchMatchedException();
                            } else {
                                donatePayPass.applyCatalog(CollectionsKt.emptyList());
                            }
                            return Unit.INSTANCE;
                        }
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            } else {
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass1(this.$sessionStates, this.this$0, this.$currentSessionGeneration, null), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}

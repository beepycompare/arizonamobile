package com.miami.game.core.design.system.component.scaling_button;

import androidx.compose.foundation.gestures.PressGestureScope;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
final class ScalingButtonKt$ScalingButtonLong$1$1 implements PointerInputEventHandler {
    final Function0<Unit> $onClick;
    final Function0<Unit> $onLongClick;
    final MutableState<Boolean> $selected$delegate;

    ScalingButtonKt$ScalingButtonLong$1$1(Function0<Unit> function0, MutableState<Boolean> mutableState, Function0<Unit> function02) {
        this.$onLongClick = function0;
        this.$selected$delegate = mutableState;
        this.$onClick = function02;
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/PressGestureScope;", "it", "Landroidx/compose/ui/geometry/Offset;"}, k = 3, mv = {2, 4, 0}, xi = 48)
    @DebugMetadata(c = "com.miami.game.core.design.system.component.scaling_button.ScalingButtonKt$ScalingButtonLong$1$1$2", f = "ScalingButton.kt", i = {0}, l = {61}, m = "invokeSuspend", n = {"$this$detectTapGestures"}, nl = {63}, s = {"L$0"}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function3<PressGestureScope, Offset, Continuation<? super Unit>, Object> {
        final MutableState<Boolean> $selected$delegate;
        private Object L$0;
        int label;

        AnonymousClass2(MutableState<Boolean> mutableState, Continuation<? super AnonymousClass2> continuation) {
            super(3, continuation);
            this.$selected$delegate = mutableState;
        }

        @Override
        public Object invoke(PressGestureScope pressGestureScope, Offset offset, Continuation<? super Unit> continuation) {
            return m9848invoked4ec7I(pressGestureScope, offset.m5113unboximpl(), continuation);
        }

        public final Object m9848invoked4ec7I(PressGestureScope pressGestureScope, long j, Continuation<? super Unit> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$selected$delegate, continuation);
            anonymousClass2.L$0 = pressGestureScope;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            PressGestureScope pressGestureScope = (PressGestureScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ScalingButtonKt.ScalingButtonLong$lambda$2(this.$selected$delegate, true);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(pressGestureScope);
                    this.label = 1;
                    if (pressGestureScope.awaitRelease(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                } else {
                    ResultKt.throwOnFailure(obj);
                }
                ScalingButtonKt.ScalingButtonLong$lambda$2(this.$selected$delegate, false);
                this = Unit.INSTANCE;
                return this;
            } catch (Throwable th) {
                ScalingButtonKt.ScalingButtonLong$lambda$2(this.$selected$delegate, false);
                throw th;
            }
        }
    }

    @Override
    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        final Function0<Unit> function0 = this.$onLongClick;
        final Function0<Unit> function02 = this.$onClick;
        return TapGestureDetectorKt.detectTapGestures$default(pointerInputScope, null, new Function1() {
            @Override
            public final Object invoke(Object obj) {
                return ScalingButtonKt$ScalingButtonLong$1$1.invoke$lambda$0(Function0.this, (Offset) obj);
            }
        }, new AnonymousClass2(this.$selected$delegate, null), new Function1() {
            @Override
            public final Object invoke(Object obj) {
                return ScalingButtonKt$ScalingButtonLong$1$1.invoke$lambda$1(Function0.this, (Offset) obj);
            }
        }, continuation, 1, null);
    }

    static final Unit invoke$lambda$0(Function0 function0, Offset offset) {
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    static final Unit invoke$lambda$1(Function0 function0, Offset offset) {
        function0.invoke();
        return Unit.INSTANCE;
    }
}

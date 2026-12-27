package com.miami.game.core.design.system.component.scaling_button;

import androidx.compose.runtime.MutableState;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
final class ScalingButtonKt$ScalingButton$1$1 implements PointerInputEventHandler {
    final MutableState<Boolean> $selected$delegate;

    ScalingButtonKt$ScalingButton$1$1(MutableState<Boolean> mutableState) {
        this.$selected$delegate = mutableState;
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(androidx.compose.ui.input.pointer.PointerInputScope r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.miami.game.core.design.system.component.scaling_button.ScalingButtonKt$ScalingButton$1$1$invoke$1
            if (r0 == 0) goto L14
            r0 = r7
            com.miami.game.core.design.system.component.scaling_button.ScalingButtonKt$ScalingButton$1$1$invoke$1 r0 = (com.miami.game.core.design.system.component.scaling_button.ScalingButtonKt$ScalingButton$1$1$invoke$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.miami.game.core.design.system.component.scaling_button.ScalingButtonKt$ScalingButton$1$1$invoke$1 r0 = new com.miami.game.core.design.system.component.scaling_button.ScalingButtonKt$ScalingButton$1$1$invoke$1
            r0.<init>(r5, r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r6 = r0.L$0
            androidx.compose.ui.input.pointer.PointerInputScope r6 = (androidx.compose.ui.input.pointer.PointerInputScope) r6
            goto L33
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L33:
            kotlin.ResultKt.throwOnFailure(r7)
        L36:
            com.miami.game.core.design.system.component.scaling_button.ScalingButtonKt$ScalingButton$1$1$1 r7 = new com.miami.game.core.design.system.component.scaling_button.ScalingButtonKt$ScalingButton$1$1$1
            androidx.compose.runtime.MutableState<java.lang.Boolean> r2 = r5.$selected$delegate
            r4 = 0
            r7.<init>(r2, r4)
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            r0.L$0 = r6
            r0.label = r3
            java.lang.Object r7 = r6.awaitPointerEventScope(r7, r0)
            if (r7 != r1) goto L36
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.design.system.component.scaling_button.ScalingButtonKt$ScalingButton$1$1.invoke(androidx.compose.ui.input.pointer.PointerInputScope, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
    @DebugMetadata(c = "com.miami.game.core.design.system.component.scaling_button.ScalingButtonKt$ScalingButton$1$1$1", f = "ScalingButton.kt", i = {0, 1}, l = {31, 33}, m = "invokeSuspend", n = {"$this$awaitPointerEventScope", "$this$awaitPointerEventScope"}, nl = {32, 34}, s = {"L$0", "L$0"}, v = 2)
    static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
        final MutableState<Boolean> $selected$delegate;
        private Object L$0;
        int label;

        AnonymousClass1(MutableState<Boolean> mutableState, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$selected$delegate = mutableState;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$selected$delegate, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override
        public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = r9.L$0
                r1 = r0
                androidx.compose.ui.input.pointer.AwaitPointerEventScope r1 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r1
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r9.label
                r7 = 2
                r8 = 1
                if (r2 == 0) goto L23
                if (r2 == r8) goto L1f
                if (r2 != r7) goto L17
                kotlin.ResultKt.throwOnFailure(r10)
                goto L50
            L17:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L1f:
                kotlin.ResultKt.throwOnFailure(r10)
                goto L38
            L23:
                kotlin.ResultKt.throwOnFailure(r10)
                r4 = r9
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                r9.L$0 = r1
                r9.label = r8
                r2 = 0
                r3 = 0
                r5 = 2
                r6 = 0
                java.lang.Object r10 = androidx.compose.foundation.gestures.TapGestureDetectorKt.awaitFirstDown$default(r1, r2, r3, r4, r5, r6)
                if (r10 != r0) goto L38
                goto L4f
            L38:
                androidx.compose.runtime.MutableState<java.lang.Boolean> r10 = r9.$selected$delegate
                com.miami.game.core.design.system.component.scaling_button.ScalingButtonKt.access$ScalingButton$lambda$2(r10, r8)
                r10 = r9
                kotlin.coroutines.Continuation r10 = (kotlin.coroutines.Continuation) r10
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
                r9.L$0 = r2
                r9.label = r7
                r2 = 0
                java.lang.Object r10 = androidx.compose.foundation.gestures.TapGestureDetectorKt.waitForUpOrCancellation$default(r1, r2, r10, r8, r2)
                if (r10 != r0) goto L50
            L4f:
                return r0
            L50:
                androidx.compose.runtime.MutableState<java.lang.Boolean> r9 = r9.$selected$delegate
                r10 = 0
                com.miami.game.core.design.system.component.scaling_button.ScalingButtonKt.access$ScalingButton$lambda$2(r9, r10)
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.design.system.component.scaling_button.ScalingButtonKt$ScalingButton$1$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }
}

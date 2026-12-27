package com.miami.game.feature.home.ui.compose;

import androidx.compose.runtime.MutableState;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.miami.game.feature.home.ui.compose.PlayContentKt$PlayContent$1$1", f = "PlayContent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class PlayContentKt$PlayContent$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final MutableState<String> $checkingFilesState;
    private Object L$0;
    int label;

    PlayContentKt$PlayContent$1$1(MutableState<String> mutableState, Continuation<? super PlayContentKt$PlayContent$1$1> continuation) {
        super(2, continuation);
        this.$checkingFilesState = mutableState;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PlayContentKt$PlayContent$1$1 playContentKt$PlayContent$1$1 = new PlayContentKt$PlayContent$1$1(this.$checkingFilesState, continuation);
        playContentKt$PlayContent$1$1.L$0 = obj;
        return playContentKt$PlayContent$1$1;
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PlayContentKt$PlayContent$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
    @DebugMetadata(c = "com.miami.game.feature.home.ui.compose.PlayContentKt$PlayContent$1$1$1", f = "PlayContent.kt", i = {}, l = {46, 48, 50}, m = "invokeSuspend", n = {}, nl = {47, 49, ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final MutableState<String> $checkingFilesState;
        int label;

        AnonymousClass1(MutableState<String> mutableState, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$checkingFilesState = mutableState;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$checkingFilesState, continuation);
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
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r7.label
                r2 = 3
                r3 = 2
                r4 = 1
                r5 = 15000(0x3a98, double:7.411E-320)
                if (r1 == 0) goto L27
                if (r1 == r4) goto L23
                if (r1 == r3) goto L1f
                if (r1 != r2) goto L17
                kotlin.ResultKt.throwOnFailure(r8)
                goto L63
            L17:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1f:
                kotlin.ResultKt.throwOnFailure(r8)
                goto L50
            L23:
                kotlin.ResultKt.throwOnFailure(r8)
                goto L3d
            L27:
                kotlin.ResultKt.throwOnFailure(r8)
                androidx.compose.runtime.MutableState<java.lang.String> r8 = r7.$checkingFilesState
                java.lang.String r1 = "Проверка наличия обновления..."
                r8.setValue(r1)
                r8 = r7
                kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
                r7.label = r4
                java.lang.Object r8 = kotlinx.coroutines.DelayKt.delay(r5, r8)
                if (r8 != r0) goto L3d
                goto L62
            L3d:
                androidx.compose.runtime.MutableState<java.lang.String> r8 = r7.$checkingFilesState
                java.lang.String r1 = "Загружаем информацию обновления..."
                r8.setValue(r1)
                r8 = r7
                kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
                r7.label = r3
                java.lang.Object r8 = kotlinx.coroutines.DelayKt.delay(r5, r8)
                if (r8 != r0) goto L50
                goto L62
            L50:
                androidx.compose.runtime.MutableState<java.lang.String> r8 = r7.$checkingFilesState
                java.lang.String r1 = "Проверяем файлы обновления..."
                r8.setValue(r1)
                r8 = r7
                kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
                r7.label = r2
                java.lang.Object r8 = kotlinx.coroutines.DelayKt.delay(r5, r8)
                if (r8 != r0) goto L63
            L62:
                return r0
            L63:
                androidx.compose.runtime.MutableState<java.lang.String> r7 = r7.$checkingFilesState
                java.lang.String r8 = "Подготовка к обновлению..."
                r7.setValue(r8)
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.miami.game.feature.home.ui.compose.PlayContentKt$PlayContent$1$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AnonymousClass1(this.$checkingFilesState, null), 3, null);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

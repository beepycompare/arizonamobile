package ru.mrlargha.feature.mobile.presentation.page.rent;

import androidx.media3.extractor.ts.TsExtractor;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;
import ru.mrlargha.feature.mobile.databinding.MpArizonaRentAddPageBinding;
import ru.mrlargha.feature.mobile.presentation.page.rent.models.ArizonaRentCreateAdModel;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "ru.mrlargha.feature.mobile.presentation.page.rent.ArizonaRentAddPage$setupListeners$1$4$1$1", f = "ArizonaRentAddPage.kt", i = {}, l = {186, 192}, m = "invokeSuspend", n = {}, nl = {190, 196}, s = {}, v = 2)
final class ArizonaRentAddPage$setupListeners$1$4$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final EditTextCheckResult $result;
    final MpArizonaRentAddPageBinding $this_with;
    int label;
    final ArizonaRentAddPage this$0;

    ArizonaRentAddPage$setupListeners$1$4$1$1(EditTextCheckResult editTextCheckResult, ArizonaRentAddPage arizonaRentAddPage, MpArizonaRentAddPageBinding mpArizonaRentAddPageBinding, Continuation<? super ArizonaRentAddPage$setupListeners$1$4$1$1> continuation) {
        super(2, continuation);
        this.$result = editTextCheckResult;
        this.this$0 = arizonaRentAddPage;
        this.$this_with = mpArizonaRentAddPageBinding;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ArizonaRentAddPage$setupListeners$1$4$1$1(this.$result, this.this$0, this.$this_with, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ArizonaRentAddPage$setupListeners$1$4$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1c
            if (r1 == r3) goto L17
            if (r1 != r2) goto Lf
            goto L17
        Lf:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L17:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L95
        L1c:
            kotlin.ResultKt.throwOnFailure(r9)
            ru.mrlargha.feature.mobile.presentation.page.rent.EditTextCheckResult r9 = r8.$result
            ru.mrlargha.feature.mobile.presentation.page.rent.EditTextCheckResult r1 = ru.mrlargha.feature.mobile.presentation.page.rent.EditTextCheckResult.EMPTY_VALUE
            r4 = 0
            java.lang.String r5 = "descContainer"
            r6 = 0
            java.lang.String r7 = "tvDescError"
            if (r9 != r1) goto L5e
            ru.mrlargha.feature.mobile.presentation.page.rent.ArizonaRentAddPage r9 = r8.this$0
            ru.mrlargha.feature.mobile.databinding.MpArizonaRentAddPageBinding r1 = r8.$this_with
            ru.mrlargha.commonui.utils.ui.CustomCardView r1 = r1.descContainer
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r5)
            ru.mrlargha.feature.mobile.presentation.page.rent.ArizonaRentAddPage.access$isError(r9, r3, r1)
            ru.mrlargha.feature.mobile.databinding.MpArizonaRentAddPageBinding r9 = r8.$this_with
            android.widget.TextView r9 = r9.tvDescError
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r7)
            android.view.View r9 = (android.view.View) r9
            r9.setVisibility(r6)
            kotlinx.coroutines.CoroutineDispatcher r9 = kotlinx.coroutines.Dispatchers.getIO()
            kotlin.coroutines.CoroutineContext r9 = (kotlin.coroutines.CoroutineContext) r9
            ru.mrlargha.feature.mobile.presentation.page.rent.ArizonaRentAddPage$setupListeners$1$4$1$1$1 r1 = new ru.mrlargha.feature.mobile.presentation.page.rent.ArizonaRentAddPage$setupListeners$1$4$1$1$1
            ru.mrlargha.feature.mobile.presentation.page.rent.ArizonaRentAddPage r2 = r8.this$0
            r1.<init>(r2, r4)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r2 = r8
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            r8.label = r3
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r9, r1, r2)
            if (r8 != r0) goto L95
            goto L94
        L5e:
            ru.mrlargha.feature.mobile.databinding.MpArizonaRentAddPageBinding r9 = r8.$this_with
            android.widget.TextView r9 = r9.tvDescError
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r7)
            android.view.View r9 = (android.view.View) r9
            r1 = 8
            r9.setVisibility(r1)
            ru.mrlargha.feature.mobile.presentation.page.rent.ArizonaRentAddPage r9 = r8.this$0
            ru.mrlargha.feature.mobile.databinding.MpArizonaRentAddPageBinding r1 = r8.$this_with
            ru.mrlargha.commonui.utils.ui.CustomCardView r1 = r1.descContainer
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r5)
            ru.mrlargha.feature.mobile.presentation.page.rent.ArizonaRentAddPage.access$isError(r9, r6, r1)
            kotlinx.coroutines.CoroutineDispatcher r9 = kotlinx.coroutines.Dispatchers.getIO()
            kotlin.coroutines.CoroutineContext r9 = (kotlin.coroutines.CoroutineContext) r9
            ru.mrlargha.feature.mobile.presentation.page.rent.ArizonaRentAddPage$setupListeners$1$4$1$1$2 r1 = new ru.mrlargha.feature.mobile.presentation.page.rent.ArizonaRentAddPage$setupListeners$1$4$1$1$2
            ru.mrlargha.feature.mobile.presentation.page.rent.ArizonaRentAddPage r3 = r8.this$0
            ru.mrlargha.feature.mobile.databinding.MpArizonaRentAddPageBinding r5 = r8.$this_with
            r1.<init>(r3, r5, r4)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r3 = r8
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            r8.label = r2
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r9, r1, r3)
            if (r8 != r0) goto L95
        L94:
            return r0
        L95:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.feature.mobile.presentation.page.rent.ArizonaRentAddPage$setupListeners$1$4$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
    @DebugMetadata(c = "ru.mrlargha.feature.mobile.presentation.page.rent.ArizonaRentAddPage$setupListeners$1$4$1$1$1", f = "ArizonaRentAddPage.kt", i = {}, l = {187}, m = "invokeSuspend", n = {}, nl = {TsExtractor.TS_PACKET_SIZE}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final ArizonaRentAddPage this$0;

        AnonymousClass1(ArizonaRentAddPage arizonaRentAddPage, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = arizonaRentAddPage;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            MutableStateFlow mutableStateFlow;
            MutableStateFlow mutableStateFlow2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                mutableStateFlow = this.this$0.adState;
                mutableStateFlow2 = this.this$0.adState;
                this.label = 1;
                if (mutableStateFlow.emit(ArizonaRentCreateAdModel.copy$default((ArizonaRentCreateAdModel) mutableStateFlow2.getValue(), null, null, null, null, null, null, 59, null), this) == coroutine_suspended) {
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

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
    @DebugMetadata(c = "ru.mrlargha.feature.mobile.presentation.page.rent.ArizonaRentAddPage$setupListeners$1$4$1$1$2", f = "ArizonaRentAddPage.kt", i = {}, l = {193}, m = "invokeSuspend", n = {}, nl = {194}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final MpArizonaRentAddPageBinding $this_with;
        int label;
        final ArizonaRentAddPage this$0;

        AnonymousClass2(ArizonaRentAddPage arizonaRentAddPage, MpArizonaRentAddPageBinding mpArizonaRentAddPageBinding, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = arizonaRentAddPage;
            this.$this_with = mpArizonaRentAddPageBinding;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, this.$this_with, continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            MutableStateFlow mutableStateFlow;
            MutableStateFlow mutableStateFlow2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                mutableStateFlow = this.this$0.adState;
                mutableStateFlow2 = this.this$0.adState;
                this.label = 1;
                if (mutableStateFlow.emit(ArizonaRentCreateAdModel.copy$default((ArizonaRentCreateAdModel) mutableStateFlow2.getValue(), null, null, this.$this_with.tvDesc.getText().toString(), null, null, null, 59, null), this) == coroutine_suspended) {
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
}

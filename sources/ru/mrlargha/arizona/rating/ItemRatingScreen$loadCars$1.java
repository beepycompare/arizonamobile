package ru.mrlargha.arizona.rating;

import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "ru.mrlargha.arizona.rating.ItemRatingScreen$loadCars$1", f = "ItemRatingScreen.kt", i = {}, l = {231, 232}, m = "invokeSuspend", n = {}, nl = {232, 235}, s = {}, v = 2)
final class ItemRatingScreen$loadCars$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final ItemRatingScreen this$0;

    ItemRatingScreen$loadCars$1(ItemRatingScreen itemRatingScreen, Continuation<? super ItemRatingScreen$loadCars$1> continuation) {
        super(2, continuation);
        this.this$0 = itemRatingScreen;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ItemRatingScreen$loadCars$1(this.this$0, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ItemRatingScreen$loadCars$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r12.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L22
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r13)
            goto L63
        L12:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L1a:
            java.lang.Object r1 = r12.L$0
            ru.mrlargha.arizona.rating.ItemRatingScreen r1 = (ru.mrlargha.arizona.rating.ItemRatingScreen) r1
            kotlin.ResultKt.throwOnFailure(r13)
            goto L40
        L22:
            kotlin.ResultKt.throwOnFailure(r13)
            ru.mrlargha.arizona.rating.ItemRatingScreen r1 = r12.this$0
            ru.mrlargha.arizona.rating.RatingApi r4 = ru.mrlargha.arizona.rating.ItemRatingScreen.access$getApi$p(r1)
            r9 = r12
            kotlin.coroutines.Continuation r9 = (kotlin.coroutines.Continuation) r9
            r12.L$0 = r1
            r12.label = r3
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r10 = 15
            r11 = 0
            java.lang.Object r13 = ru.mrlargha.arizona.rating.RatingApi.getCarsList$default(r4, r5, r6, r7, r8, r9, r10, r11)
            if (r13 != r0) goto L40
            goto L62
        L40:
            java.util.List r13 = (java.util.List) r13
            ru.mrlargha.arizona.rating.ItemRatingScreen.access$setApiData$p(r1, r13)
            kotlinx.coroutines.MainCoroutineDispatcher r13 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r13 = (kotlin.coroutines.CoroutineContext) r13
            ru.mrlargha.arizona.rating.ItemRatingScreen$loadCars$1$1 r1 = new ru.mrlargha.arizona.rating.ItemRatingScreen$loadCars$1$1
            ru.mrlargha.arizona.rating.ItemRatingScreen r3 = r12.this$0
            r4 = 0
            r1.<init>(r3, r4)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r3 = r12
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            r12.L$0 = r4
            r12.label = r2
            java.lang.Object r12 = kotlinx.coroutines.BuildersKt.withContext(r13, r1, r3)
            if (r12 != r0) goto L63
        L62:
            return r0
        L63:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.arizona.rating.ItemRatingScreen$loadCars$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
    @DebugMetadata(c = "ru.mrlargha.arizona.rating.ItemRatingScreen$loadCars$1$1", f = "ItemRatingScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final ItemRatingScreen this$0;

        AnonymousClass1(ItemRatingScreen itemRatingScreen, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = itemRatingScreen;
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
            List list;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ItemRatingScreen itemRatingScreen = this.this$0;
            list = itemRatingScreen.apiData;
            itemRatingScreen.addData(list);
            return Unit.INSTANCE;
        }
    }
}

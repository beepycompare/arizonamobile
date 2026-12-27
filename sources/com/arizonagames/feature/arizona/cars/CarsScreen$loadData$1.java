package com.arizonagames.feature.arizona.cars;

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
import ru.mrlargha.arizona.cars.QualityType;
import ru.mrlargha.commonui.core.SAMPUIElement;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.arizonagames.feature.arizona.cars.CarsScreen$loadData$1", f = "CarsScreen.kt", i = {}, l = {232, 233, 234}, m = "invokeSuspend", n = {}, nl = {233, 234, 239}, s = {}, v = 2)
final class CarsScreen$loadData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final CarsScreen this$0;

    CarsScreen$loadData$1(CarsScreen carsScreen, Continuation<? super CarsScreen$loadData$1> continuation) {
        super(2, continuation);
        this.this$0 = carsScreen;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CarsScreen$loadData$1(this.this$0, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CarsScreen$loadData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
            r5 = 0
            if (r1 == 0) goto L2e
            if (r1 == r4) goto L26
            if (r1 == r3) goto L1e
            if (r1 != r2) goto L16
            kotlin.ResultKt.throwOnFailure(r8)
            goto L80
        L16:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1e:
            java.lang.Object r1 = r7.L$0
            com.arizonagames.feature.arizona.cars.CarsScreen r1 = (com.arizonagames.feature.arizona.cars.CarsScreen) r1
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5e
        L26:
            java.lang.Object r1 = r7.L$0
            com.arizonagames.feature.arizona.cars.CarsScreen r1 = (com.arizonagames.feature.arizona.cars.CarsScreen) r1
            kotlin.ResultKt.throwOnFailure(r8)
            goto L45
        L2e:
            kotlin.ResultKt.throwOnFailure(r8)
            com.arizonagames.feature.arizona.cars.CarsScreen r1 = r7.this$0
            ru.mrlargha.arizona.cars.CarsApi r8 = com.arizonagames.feature.arizona.cars.CarsScreen.access$getApi$p(r1)
            r6 = r7
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
            r7.L$0 = r1
            r7.label = r4
            java.lang.Object r8 = ru.mrlargha.arizona.cars.CarsApi.getQualityTypesCars$default(r8, r5, r6, r4, r5)
            if (r8 != r0) goto L45
            goto L7f
        L45:
            java.util.List r8 = (java.util.List) r8
            com.arizonagames.feature.arizona.cars.CarsScreen.access$setQualityTypeList$p(r1, r8)
            com.arizonagames.feature.arizona.cars.CarsScreen r1 = r7.this$0
            ru.mrlargha.arizona.cars.CarsApi r8 = com.arizonagames.feature.arizona.cars.CarsScreen.access$getApi$p(r1)
            r6 = r7
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
            r7.L$0 = r1
            r7.label = r3
            java.lang.Object r8 = ru.mrlargha.arizona.cars.CarsApi.getQualityBonusesCars$default(r8, r5, r6, r4, r5)
            if (r8 != r0) goto L5e
            goto L7f
        L5e:
            java.util.List r8 = (java.util.List) r8
            com.arizonagames.feature.arizona.cars.CarsScreen.access$setBonusType$p(r1, r8)
            kotlinx.coroutines.MainCoroutineDispatcher r8 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r8 = (kotlin.coroutines.CoroutineContext) r8
            com.arizonagames.feature.arizona.cars.CarsScreen$loadData$1$1 r1 = new com.arizonagames.feature.arizona.cars.CarsScreen$loadData$1$1
            com.arizonagames.feature.arizona.cars.CarsScreen r3 = r7.this$0
            r1.<init>(r3, r5)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r3 = r7
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            r7.L$0 = r5
            r7.label = r2
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r8, r1, r3)
            if (r7 != r0) goto L80
        L7f:
            return r0
        L80:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizonagames.feature.arizona.cars.CarsScreen$loadData$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
    @DebugMetadata(c = "com.arizonagames.feature.arizona.cars.CarsScreen$loadData$1$1", f = "CarsScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final CarsScreen this$0;

        AnonymousClass1(CarsScreen carsScreen, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = carsScreen;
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
            CarInfoSecondScreenListAdapter carInfoSecondScreenListAdapter;
            List<QualityType> list;
            CarInfoListAdapter carInfoListAdapter;
            List<QualityType> list2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            SAMPUIElement.notifyClick$default(this.this$0, 6, 6, null, 4, null);
            carInfoSecondScreenListAdapter = this.this$0.carInfoSecondScreenListAdapter;
            list = this.this$0.qualityTypeList;
            carInfoSecondScreenListAdapter.addQualities(list);
            carInfoListAdapter = this.this$0.carInfoListAdapter;
            list2 = this.this$0.qualityTypeList;
            carInfoListAdapter.addQualities(list2);
            return Unit.INSTANCE;
        }
    }
}

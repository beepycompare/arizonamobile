package com.arizonagames.feature.arizona.certificate;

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
@DebugMetadata(c = "com.arizonagames.feature.arizona.certificate.CertificateScreen$loadCarsBonus$1", f = "CertificateScreen.kt", i = {}, l = {311, 312}, m = "invokeSuspend", n = {}, nl = {312, 315}, s = {}, v = 2)
final class CertificateScreen$loadCarsBonus$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final CertificateScreen this$0;

    CertificateScreen$loadCarsBonus$1(CertificateScreen certificateScreen, Continuation<? super CertificateScreen$loadCarsBonus$1> continuation) {
        super(2, continuation);
        this.this$0 = certificateScreen;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CertificateScreen$loadCarsBonus$1(this.this$0, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CertificateScreen$loadCarsBonus$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L23
            if (r1 == r3) goto L1b
            if (r1 != r2) goto L13
            kotlin.ResultKt.throwOnFailure(r7)
            goto L5c
        L13:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1b:
            java.lang.Object r1 = r6.L$0
            com.arizonagames.feature.arizona.certificate.CertificateScreen r1 = (com.arizonagames.feature.arizona.certificate.CertificateScreen) r1
            kotlin.ResultKt.throwOnFailure(r7)
            goto L3a
        L23:
            kotlin.ResultKt.throwOnFailure(r7)
            com.arizonagames.feature.arizona.certificate.CertificateScreen r1 = r6.this$0
            ru.mrlargha.arizona.rating.CertificateApi r7 = com.arizonagames.feature.arizona.certificate.CertificateScreen.access$getApi$p(r1)
            r5 = r6
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            r6.L$0 = r1
            r6.label = r3
            java.lang.Object r7 = ru.mrlargha.arizona.rating.CertificateApi.getQualityBonusesCars$default(r7, r4, r5, r3, r4)
            if (r7 != r0) goto L3a
            goto L5b
        L3a:
            java.util.List r7 = (java.util.List) r7
            com.arizonagames.feature.arizona.certificate.CertificateScreen.access$setBonusType$p(r1, r7)
            kotlinx.coroutines.MainCoroutineDispatcher r7 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r7 = (kotlin.coroutines.CoroutineContext) r7
            com.arizonagames.feature.arizona.certificate.CertificateScreen$loadCarsBonus$1$1 r1 = new com.arizonagames.feature.arizona.certificate.CertificateScreen$loadCarsBonus$1$1
            com.arizonagames.feature.arizona.certificate.CertificateScreen r3 = r6.this$0
            r1.<init>(r3, r4)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r3 = r6
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            r6.L$0 = r4
            r6.label = r2
            java.lang.Object r6 = kotlinx.coroutines.BuildersKt.withContext(r7, r1, r3)
            if (r6 != r0) goto L5c
        L5b:
            return r0
        L5c:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizonagames.feature.arizona.certificate.CertificateScreen$loadCarsBonus$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
    @DebugMetadata(c = "com.arizonagames.feature.arizona.certificate.CertificateScreen$loadCarsBonus$1$1", f = "CertificateScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final CertificateScreen this$0;

        AnonymousClass1(CertificateScreen certificateScreen, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = certificateScreen;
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
            CertificateScreen certificateScreen = this.this$0;
            list = certificateScreen.bonuses;
            certificateScreen.setBonuses(list);
            return Unit.INSTANCE;
        }
    }
}

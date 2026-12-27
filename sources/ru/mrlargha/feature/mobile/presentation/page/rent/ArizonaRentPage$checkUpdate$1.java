package ru.mrlargha.feature.mobile.presentation.page.rent;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "ru.mrlargha.feature.mobile.presentation.page.rent.ArizonaRentPage$checkUpdate$1", f = "ArizonaRentPage.kt", i = {1}, l = {332, 347}, m = "invokeSuspend", n = {"data"}, nl = {333, 348}, s = {"L$0"}, v = 2)
final class ArizonaRentPage$checkUpdate$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final ArizonaRentPage this$0;

    ArizonaRentPage$checkUpdate$1(ArizonaRentPage arizonaRentPage, Continuation<? super ArizonaRentPage$checkUpdate$1> continuation) {
        super(2, continuation);
        this.this$0 = arizonaRentPage;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ArizonaRentPage$checkUpdate$1(this.this$0, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ArizonaRentPage$checkUpdate$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L23
            if (r1 == r3) goto L1f
            if (r1 != r2) goto L17
            java.lang.Object r0 = r5.L$0
            retrofit2.Response r0 = (retrofit2.Response) r0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L9d
        L17:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L1f:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L3c
        L23:
            kotlin.ResultKt.throwOnFailure(r6)
            ru.mrlargha.feature.mobile.presentation.page.rent.ArizonaRentPage r6 = r5.this$0
            ru.mrlargha.feature.mobile.data.remote.MobileRetrofitClient r6 = ru.mrlargha.feature.mobile.presentation.page.rent.ArizonaRentPage.access$getRetrofitClient$p(r6)
            ru.mrlargha.feature.mobile.data.remote.api_services.rent.MobileRentApiService r6 = r6.getRentApiService()
            r1 = r5
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r5.label = r3
            java.lang.Object r6 = r6.getAds(r1)
            if (r6 != r0) goto L3c
            goto L9c
        L3c:
            retrofit2.Response r6 = (retrofit2.Response) r6
            boolean r1 = r6.isSuccessful()
            if (r1 == 0) goto L81
            java.lang.Object r1 = r6.body()
            java.util.List r1 = (java.util.List) r1
            if (r1 == 0) goto L81
            ru.mrlargha.feature.mobile.presentation.page.rent.ArizonaRentPage r3 = r5.this$0
            r4 = r1
            java.util.Collection r4 = (java.util.Collection) r4
            boolean r4 = r4.isEmpty()
            if (r4 != 0) goto L81
            java.util.List r4 = ru.mrlargha.feature.mobile.presentation.page.rent.ArizonaRentPage.access$getAdList$p(r3)
            if (r4 != 0) goto L61
            ru.mrlargha.feature.mobile.presentation.page.rent.ArizonaRentPage.access$getAds(r3)
            goto L81
        L61:
            java.util.List r4 = ru.mrlargha.feature.mobile.presentation.page.rent.ArizonaRentPage.access$getAdList$p(r3)
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r1 != 0) goto L6f
            ru.mrlargha.feature.mobile.presentation.page.rent.ArizonaRentPage.access$hasUpdate(r3)
            goto L81
        L6f:
            ru.mrlargha.feature.mobile.databinding.MpArizonaRentPageBinding r1 = ru.mrlargha.feature.mobile.presentation.page.rent.ArizonaRentPage.access$getBinding$p(r3)
            ru.mrlargha.commonui.utils.ui.CustomCardView r1 = r1.btnUpdate
            java.lang.String r3 = "btnUpdate"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r3)
            android.view.View r1 = (android.view.View) r1
            r3 = 8
            r1.setVisibility(r3)
        L81:
            ru.mrlargha.feature.mobile.presentation.page.rent.ArizonaRentPage r1 = r5.this$0
            boolean r1 = ru.mrlargha.feature.mobile.presentation.page.rent.ArizonaRentPage.access$isOpen(r1)
            if (r1 == 0) goto La2
            r1 = r5
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r5.L$0 = r6
            r5.label = r2
            r2 = 5000(0x1388, double:2.4703E-320)
            java.lang.Object r6 = kotlinx.coroutines.DelayKt.delay(r2, r1)
            if (r6 != r0) goto L9d
        L9c:
            return r0
        L9d:
            ru.mrlargha.feature.mobile.presentation.page.rent.ArizonaRentPage r5 = r5.this$0
            ru.mrlargha.feature.mobile.presentation.page.rent.ArizonaRentPage.access$checkUpdate(r5)
        La2:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.feature.mobile.presentation.page.rent.ArizonaRentPage$checkUpdate$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

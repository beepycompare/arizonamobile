package ru.mrlargha.feature.mobile.presentation.page.rent_accessory.pages;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import ru.mrlargha.feature.battlepassWinter2025.roulette.RouletteView;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "ru.mrlargha.feature.mobile.presentation.page.rent_accessory.pages.MobileRentAccessoryMainPage$checkUpdate$1", f = "MobileRentAccessoryMainPage.kt", i = {0}, l = {RouletteView.DEFAULT_ROULETTE_WIDTH}, m = "invokeSuspend", n = {"$this$launch"}, nl = {281}, s = {"L$0"}, v = 2)
final class MobileRentAccessoryMainPage$checkUpdate$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private Object L$0;
    int label;
    final MobileRentAccessoryMainPage this$0;

    MobileRentAccessoryMainPage$checkUpdate$1(MobileRentAccessoryMainPage mobileRentAccessoryMainPage, Continuation<? super MobileRentAccessoryMainPage$checkUpdate$1> continuation) {
        super(2, continuation);
        this.this$0 = mobileRentAccessoryMainPage;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MobileRentAccessoryMainPage$checkUpdate$1 mobileRentAccessoryMainPage$checkUpdate$1 = new MobileRentAccessoryMainPage$checkUpdate$1(this.this$0, continuation);
        mobileRentAccessoryMainPage$checkUpdate$1.L$0 = obj;
        return mobileRentAccessoryMainPage$checkUpdate$1;
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MobileRentAccessoryMainPage$checkUpdate$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.L$0
            r1 = r0
            kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r8.label
            r7 = 1
            if (r2 == 0) goto L1c
            if (r2 != r7) goto L14
            kotlin.ResultKt.throwOnFailure(r9)
            goto L35
        L14:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L1c:
            kotlin.ResultKt.throwOnFailure(r9)
        L1f:
            boolean r9 = kotlinx.coroutines.CoroutineScopeKt.isActive(r1)
            if (r9 == 0) goto L47
            r9 = r8
            kotlin.coroutines.Continuation r9 = (kotlin.coroutines.Continuation) r9
            r8.L$0 = r1
            r8.label = r7
            r2 = 5000(0x1388, double:2.4703E-320)
            java.lang.Object r9 = kotlinx.coroutines.DelayKt.delay(r2, r9)
            if (r9 != r0) goto L35
            return r0
        L35:
            ru.mrlargha.feature.mobile.presentation.page.rent_accessory.pages.MobileRentAccessoryMainPage$checkUpdate$1$1 r9 = new ru.mrlargha.feature.mobile.presentation.page.rent_accessory.pages.MobileRentAccessoryMainPage$checkUpdate$1$1
            ru.mrlargha.feature.mobile.presentation.page.rent_accessory.pages.MobileRentAccessoryMainPage r2 = r8.this$0
            r3 = 0
            r9.<init>(r2, r3)
            r4 = r9
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r5 = 3
            r6 = 0
            r2 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r1, r2, r3, r4, r5, r6)
            goto L1f
        L47:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.feature.mobile.presentation.page.rent_accessory.pages.MobileRentAccessoryMainPage$checkUpdate$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
    @DebugMetadata(c = "ru.mrlargha.feature.mobile.presentation.page.rent_accessory.pages.MobileRentAccessoryMainPage$checkUpdate$1$1", f = "MobileRentAccessoryMainPage.kt", i = {1, 1}, l = {283, 287}, m = "invokeSuspend", n = {"ads", "it"}, nl = {282, 296}, s = {"L$0", "L$1"}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        int label;
        final MobileRentAccessoryMainPage this$0;

        AnonymousClass1(MobileRentAccessoryMainPage mobileRentAccessoryMainPage, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = mobileRentAccessoryMainPage;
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
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r7.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L27
                if (r1 == r3) goto L23
                if (r1 != r2) goto L1b
                java.lang.Object r0 = r7.L$1
                java.util.List r0 = (java.util.List) r0
                java.lang.Object r7 = r7.L$0
                retrofit2.Response r7 = (retrofit2.Response) r7
                kotlin.ResultKt.throwOnFailure(r8)
                goto L93
            L1b:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L23:
                kotlin.ResultKt.throwOnFailure(r8)
                goto L54
            L27:
                kotlin.ResultKt.throwOnFailure(r8)
                ru.mrlargha.feature.mobile.presentation.page.rent_accessory.pages.MobileRentAccessoryMainPage r8 = r7.this$0
                ru.mrlargha.feature.mobile.data.remote.MobileRetrofitClient r8 = ru.mrlargha.feature.mobile.presentation.page.rent_accessory.pages.MobileRentAccessoryMainPage.access$getRetrofitClient$p(r8)
                ru.mrlargha.feature.mobile.data.remote.api_services.rent_accessory.MobileRentAccessoryApiService r8 = r8.getRentAccessoryApiService()
                ru.mrlargha.feature.mobile.presentation.page.rent_accessory.pages.MobileRentAccessoryMainPage r1 = r7.this$0
                ru.mrlargha.feature.mobile.presentation.page.rent_accessory.RentAccessoryPage r1 = ru.mrlargha.feature.mobile.presentation.page.rent_accessory.pages.MobileRentAccessoryMainPage.access$getParentContainer$p(r1)
                android.app.Activity r1 = r1.getTargetActivity()
                android.content.Context r1 = (android.content.Context) r1
                ru.mrlargha.commonui.elements.hud.presentation.models.ServerInfoItem r1 = ru.mrlargha.commonui.utils.UtilsKt.getServerId(r1)
                int r1 = r1.getAccountId()
                r4 = r7
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                r7.label = r3
                java.lang.Object r8 = r8.getAds(r1, r4)
                if (r8 != r0) goto L54
                goto L92
            L54:
                retrofit2.Response r8 = (retrofit2.Response) r8
                boolean r1 = r8.isSuccessful()
                if (r1 == 0) goto L93
                java.lang.Object r1 = r8.body()
                java.util.List r1 = (java.util.List) r1
                if (r1 == 0) goto L93
                ru.mrlargha.feature.mobile.presentation.page.rent_accessory.pages.MobileRentAccessoryMainPage r3 = r7.this$0
                java.util.List r4 = ru.mrlargha.feature.mobile.presentation.page.rent_accessory.pages.MobileRentAccessoryMainPage.access$getCurrentAddsList$p(r3)
                boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r1)
                if (r4 != 0) goto L93
                kotlinx.coroutines.MainCoroutineDispatcher r4 = kotlinx.coroutines.Dispatchers.getMain()
                kotlin.coroutines.CoroutineContext r4 = (kotlin.coroutines.CoroutineContext) r4
                ru.mrlargha.feature.mobile.presentation.page.rent_accessory.pages.MobileRentAccessoryMainPage$checkUpdate$1$1$1$1 r5 = new ru.mrlargha.feature.mobile.presentation.page.rent_accessory.pages.MobileRentAccessoryMainPage$checkUpdate$1$1$1$1
                r6 = 0
                r5.<init>(r3, r6)
                kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
                java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                r7.L$0 = r8
                java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
                r7.L$1 = r8
                r7.label = r2
                java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r4, r5, r7)
                if (r7 != r0) goto L93
            L92:
                return r0
            L93:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.feature.mobile.presentation.page.rent_accessory.pages.MobileRentAccessoryMainPage$checkUpdate$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }
}

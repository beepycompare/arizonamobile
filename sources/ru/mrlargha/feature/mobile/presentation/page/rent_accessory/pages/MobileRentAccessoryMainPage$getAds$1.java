package ru.mrlargha.feature.mobile.presentation.page.rent_accessory.pages;

import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.media3.extractor.ts.TsExtractor;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.internal.ws.WebSocketProtocol;
import ru.mrlargha.feature.mobile.databinding.MobileRentAccessoryMainBinding;
import ru.mrlargha.feature.mobile.presentation.page.rent_accessory.RentAccessoryPage;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "ru.mrlargha.feature.mobile.presentation.page.rent_accessory.pages.MobileRentAccessoryMainPage$getAds$1", f = "MobileRentAccessoryMainPage.kt", i = {1, 1, 2}, l = {127, 131, 141}, m = "invokeSuspend", n = {"ads", "it", "ads"}, nl = {WebSocketProtocol.PAYLOAD_SHORT, TsExtractor.TS_STREAM_TYPE_DTS_UHD, 149}, s = {"L$0", "L$1", "L$0"}, v = 2)
final class MobileRentAccessoryMainPage$getAds$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    int label;
    final MobileRentAccessoryMainPage this$0;

    MobileRentAccessoryMainPage$getAds$1(MobileRentAccessoryMainPage mobileRentAccessoryMainPage, Continuation<? super MobileRentAccessoryMainPage$getAds$1> continuation) {
        super(2, continuation);
        this.this$0 = mobileRentAccessoryMainPage;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MobileRentAccessoryMainPage$getAds$1(this.this$0, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MobileRentAccessoryMainPage$getAds$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
            if (r1 == 0) goto L2b
            if (r1 == r4) goto L27
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            goto L1e
        L12:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1a:
            java.lang.Object r0 = r7.L$1
            java.util.List r0 = (java.util.List) r0
        L1e:
            java.lang.Object r7 = r7.L$0
            retrofit2.Response r7 = (retrofit2.Response) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto Lb1
        L27:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L58
        L2b:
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
            r5 = r7
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            r7.label = r4
            java.lang.Object r8 = r8.getAds(r1, r5)
            if (r8 != r0) goto L58
            goto Lb0
        L58:
            retrofit2.Response r8 = (retrofit2.Response) r8
            boolean r1 = r8.isSuccessful()
            r4 = 0
            if (r1 == 0) goto L90
            java.lang.Object r1 = r8.body()
            java.util.List r1 = (java.util.List) r1
            if (r1 == 0) goto Lb1
            ru.mrlargha.feature.mobile.presentation.page.rent_accessory.pages.MobileRentAccessoryMainPage r2 = r7.this$0
            ru.mrlargha.feature.mobile.presentation.page.rent_accessory.pages.MobileRentAccessoryMainPage.access$setCurrentAddsList$p(r2, r1)
            kotlinx.coroutines.MainCoroutineDispatcher r5 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r5 = (kotlin.coroutines.CoroutineContext) r5
            ru.mrlargha.feature.mobile.presentation.page.rent_accessory.pages.MobileRentAccessoryMainPage$getAds$1$1$1 r6 = new ru.mrlargha.feature.mobile.presentation.page.rent_accessory.pages.MobileRentAccessoryMainPage$getAds$1$1$1
            r6.<init>(r2, r4)
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r7.L$0 = r8
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r7.L$1 = r8
            r7.label = r3
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r5, r6, r7)
            if (r7 != r0) goto Lb1
            goto Lb0
        L90:
            kotlinx.coroutines.MainCoroutineDispatcher r1 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r1 = (kotlin.coroutines.CoroutineContext) r1
            ru.mrlargha.feature.mobile.presentation.page.rent_accessory.pages.MobileRentAccessoryMainPage$getAds$1$2 r3 = new ru.mrlargha.feature.mobile.presentation.page.rent_accessory.pages.MobileRentAccessoryMainPage$getAds$1$2
            ru.mrlargha.feature.mobile.presentation.page.rent_accessory.pages.MobileRentAccessoryMainPage r5 = r7.this$0
            r3.<init>(r5, r4)
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            r4 = r7
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r7.L$0 = r8
            r7.label = r2
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r1, r3, r4)
            if (r7 != r0) goto Lb1
        Lb0:
            return r0
        Lb1:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.feature.mobile.presentation.page.rent_accessory.pages.MobileRentAccessoryMainPage$getAds$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
    @DebugMetadata(c = "ru.mrlargha.feature.mobile.presentation.page.rent_accessory.pages.MobileRentAccessoryMainPage$getAds$1$2", f = "MobileRentAccessoryMainPage.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final MobileRentAccessoryMainPage this$0;

        AnonymousClass2(MobileRentAccessoryMainPage mobileRentAccessoryMainPage, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = mobileRentAccessoryMainPage;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            List list;
            RentAccessoryPage rentAccessoryPage;
            MobileRentAccessoryMainBinding mobileRentAccessoryMainBinding;
            MobileRentAccessoryMainBinding mobileRentAccessoryMainBinding2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                list = this.this$0.currentAddsList;
                if (list.isEmpty()) {
                    rentAccessoryPage = this.this$0.parentContainer;
                    rentAccessoryPage.navigatePage(RentAccessoryPage.Companion.RentAccessoryPages.NOT_DATA);
                    mobileRentAccessoryMainBinding = this.this$0.bindingPage;
                    LinearLayout mainContainer = mobileRentAccessoryMainBinding.mainContainer;
                    Intrinsics.checkNotNullExpressionValue(mainContainer, "mainContainer");
                    mainContainer.setVisibility(0);
                    mobileRentAccessoryMainBinding2 = this.this$0.bindingPage;
                    ProgressBar progressBar = mobileRentAccessoryMainBinding2.progressBar;
                    Intrinsics.checkNotNullExpressionValue(progressBar, "progressBar");
                    progressBar.setVisibility(8);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}

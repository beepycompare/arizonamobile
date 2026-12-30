package ru.mrlargha.arizonaui.mobile.presentation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "ru.mrlargha.arizonaui.mobile.presentation.MobilePhone$requestSpotifySnapshot$1", f = "MobilePhone.kt", i = {0}, l = {839}, m = "invokeSuspend", n = {"attempt"}, nl = {832}, s = {"I$0"}, v = 2)
final class MobilePhone$requestSpotifySnapshot$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    int label;
    final MobilePhone this$0;

    MobilePhone$requestSpotifySnapshot$1(MobilePhone mobilePhone, Continuation<? super MobilePhone$requestSpotifySnapshot$1> continuation) {
        super(2, continuation);
        this.this$0 = mobilePhone;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MobilePhone$requestSpotifySnapshot$1(this.this$0, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MobilePhone$requestSpotifySnapshot$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
            r2 = 1
            if (r1 == 0) goto L19
            if (r1 != r2) goto L11
            int r1 = r6.I$0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L56
        L11:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L19:
            kotlin.ResultKt.throwOnFailure(r7)
            r1 = r2
        L1d:
            r7 = 4
            java.lang.String r3 = "AZPotify"
            if (r1 >= r7) goto L58
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r4 = "onAppInit (22) sent, attempt "
            r7.<init>(r4)
            java.lang.StringBuilder r7 = r7.append(r1)
            java.lang.String r7 = r7.toString()
            android.util.Log.d(r3, r7)
            ru.mrlargha.arizonaui.mobile.presentation.MobilePhone r7 = r6.this$0
            ru.mrlargha.commonui.core.IBackendNotifier r7 = ru.mrlargha.arizonaui.mobile.presentation.MobilePhone.access$getSendFrontedMessage$p(r7)
            ru.mrlargha.commonui.core.UIElementID r3 = ru.mrlargha.commonui.core.UIElementID.ARIZONA_MOBILE_PHONE
            int r3 = r3.getId()
            r4 = 0
            r5 = 22
            r7.clickedWrapper(r3, r4, r5)
            r7 = r6
            kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
            r6.I$0 = r1
            r6.label = r2
            r3 = 1500(0x5dc, double:7.41E-321)
            java.lang.Object r7 = kotlinx.coroutines.DelayKt.delay(r3, r7)
            if (r7 != r0) goto L56
            return r0
        L56:
            int r1 = r1 + r2
            goto L1d
        L58:
            java.lang.String r6 = "onAppInit (22): no reply after 3 attempts"
            android.util.Log.w(r3, r6)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.arizonaui.mobile.presentation.MobilePhone$requestSpotifySnapshot$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

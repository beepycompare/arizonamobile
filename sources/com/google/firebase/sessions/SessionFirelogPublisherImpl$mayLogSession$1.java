package com.google.firebase.sessions;

import androidx.media3.extractor.ts.TsExtractor;
import com.arizonagames.feature.arizona.newyeargifts.pages.NewYearGiftsOpenPage;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import ru.mrlargha.commonui.elements.donate.presentation.views.DonateAuctionConfettiView;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.google.firebase.sessions.SessionFirelogPublisherImpl$mayLogSession$1", f = "SessionFirelogPublisher.kt", i = {2}, l = {DonateAuctionConfettiView.PARTICLE_COUNT, TsExtractor.TS_SYNC_BYTE, NewYearGiftsOpenPage.CLOSED_BACKGROUND_ALPHA}, m = "invokeSuspend", n = {"installationId"}, s = {"L$0"})
final class SessionFirelogPublisherImpl$mayLogSession$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final SessionDetails $sessionDetails;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    final SessionFirelogPublisherImpl this$0;

    SessionFirelogPublisherImpl$mayLogSession$1(SessionFirelogPublisherImpl sessionFirelogPublisherImpl, SessionDetails sessionDetails, Continuation<? super SessionFirelogPublisherImpl$mayLogSession$1> continuation) {
        super(2, continuation);
        this.this$0 = sessionFirelogPublisherImpl;
        this.$sessionDetails = sessionDetails;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SessionFirelogPublisherImpl$mayLogSession$1(this.this$0, this.$sessionDetails, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SessionFirelogPublisherImpl$mayLogSession$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r9.label
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L45
            if (r1 == r4) goto L41
            if (r1 == r3) goto L3d
            if (r1 != r2) goto L35
            java.lang.Object r0 = r9.L$5
            com.google.firebase.sessions.settings.SessionsSettings r0 = (com.google.firebase.sessions.settings.SessionsSettings) r0
            java.lang.Object r1 = r9.L$4
            com.google.firebase.sessions.SessionDetails r1 = (com.google.firebase.sessions.SessionDetails) r1
            java.lang.Object r2 = r9.L$3
            com.google.firebase.FirebaseApp r2 = (com.google.firebase.FirebaseApp) r2
            java.lang.Object r3 = r9.L$2
            com.google.firebase.sessions.SessionEvents r3 = (com.google.firebase.sessions.SessionEvents) r3
            java.lang.Object r4 = r9.L$1
            com.google.firebase.sessions.SessionFirelogPublisherImpl r4 = (com.google.firebase.sessions.SessionFirelogPublisherImpl) r4
            java.lang.Object r9 = r9.L$0
            com.google.firebase.sessions.InstallationId r9 = (com.google.firebase.sessions.InstallationId) r9
            kotlin.ResultKt.throwOnFailure(r10)
            r7 = r3
            r3 = r0
            r0 = r7
            r7 = r2
            r2 = r1
            r1 = r7
        L32:
            r7 = r4
            goto La7
        L35:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3d:
            kotlin.ResultKt.throwOnFailure(r10)
            goto L72
        L41:
            kotlin.ResultKt.throwOnFailure(r10)
            goto L56
        L45:
            kotlin.ResultKt.throwOnFailure(r10)
            com.google.firebase.sessions.SessionFirelogPublisherImpl r10 = r9.this$0
            r1 = r9
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r9.label = r4
            java.lang.Object r10 = com.google.firebase.sessions.SessionFirelogPublisherImpl.access$shouldLogSession(r10, r1)
            if (r10 != r0) goto L56
            goto L9f
        L56:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto Lb9
            com.google.firebase.sessions.InstallationId$Companion r10 = com.google.firebase.sessions.InstallationId.Companion
            com.google.firebase.sessions.SessionFirelogPublisherImpl r1 = r9.this$0
            com.google.firebase.installations.FirebaseInstallationsApi r1 = com.google.firebase.sessions.SessionFirelogPublisherImpl.access$getFirebaseInstallations$p(r1)
            r4 = r9
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r9.label = r3
            java.lang.Object r10 = r10.create(r1, r4)
            if (r10 != r0) goto L72
            goto L9f
        L72:
            com.google.firebase.sessions.InstallationId r10 = (com.google.firebase.sessions.InstallationId) r10
            com.google.firebase.sessions.SessionFirelogPublisherImpl r4 = r9.this$0
            com.google.firebase.sessions.SessionEvents r3 = com.google.firebase.sessions.SessionEvents.INSTANCE
            com.google.firebase.sessions.SessionFirelogPublisherImpl r1 = r9.this$0
            com.google.firebase.FirebaseApp r1 = com.google.firebase.sessions.SessionFirelogPublisherImpl.access$getFirebaseApp$p(r1)
            com.google.firebase.sessions.SessionDetails r5 = r9.$sessionDetails
            com.google.firebase.sessions.SessionFirelogPublisherImpl r6 = r9.this$0
            com.google.firebase.sessions.settings.SessionsSettings r6 = com.google.firebase.sessions.SessionFirelogPublisherImpl.access$getSessionSettings$p(r6)
            com.google.firebase.sessions.api.FirebaseSessionsDependencies r7 = com.google.firebase.sessions.api.FirebaseSessionsDependencies.INSTANCE
            r8 = r9
            kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
            r9.L$0 = r10
            r9.L$1 = r4
            r9.L$2 = r3
            r9.L$3 = r1
            r9.L$4 = r5
            r9.L$5 = r6
            r9.label = r2
            java.lang.Object r9 = r7.getRegisteredSubscribers$com_google_firebase_firebase_sessions(r8)
            if (r9 != r0) goto La0
        L9f:
            return r0
        La0:
            r0 = r10
            r10 = r9
            r9 = r0
            r0 = r3
            r2 = r5
            r3 = r6
            goto L32
        La7:
            r4 = r10
            java.util.Map r4 = (java.util.Map) r4
            java.lang.String r5 = r9.getFid()
            java.lang.String r6 = r9.getAuthToken()
            com.google.firebase.sessions.SessionEvent r9 = r0.buildSession(r1, r2, r3, r4, r5, r6)
            com.google.firebase.sessions.SessionFirelogPublisherImpl.access$attemptLoggingSessionEvent(r7, r9)
        Lb9:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.sessions.SessionFirelogPublisherImpl$mayLogSession$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

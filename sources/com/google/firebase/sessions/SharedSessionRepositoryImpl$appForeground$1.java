package com.google.firebase.sessions;

import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.google.firebase.sessions.SharedSessionRepositoryImpl$appForeground$1", f = "SharedSessionRepository.kt", i = {}, l = {142, 193}, m = "invokeSuspend", n = {}, s = {})
final class SharedSessionRepositoryImpl$appForeground$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final SessionData $sessionData;
    int label;
    final SharedSessionRepositoryImpl this$0;

    SharedSessionRepositoryImpl$appForeground$1(SharedSessionRepositoryImpl sharedSessionRepositoryImpl, SessionData sessionData, Continuation<? super SharedSessionRepositoryImpl$appForeground$1> continuation) {
        super(2, continuation);
        this.this$0 = sharedSessionRepositoryImpl;
        this.$sessionData = sessionData;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SharedSessionRepositoryImpl$appForeground$1(this.this$0, this.$sessionData, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SharedSessionRepositoryImpl$appForeground$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r9.label
            r2 = 2
            r3 = 1
            if (r0 == 0) goto L23
            if (r0 == r3) goto L1b
            if (r0 != r2) goto L13
            kotlin.ResultKt.throwOnFailure(r10)
            goto La0
        L13:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L1b:
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Exception -> L20
            goto La0
        L20:
            r0 = move-exception
            r10 = r0
            goto L42
        L23:
            kotlin.ResultKt.throwOnFailure(r10)
            com.google.firebase.sessions.SharedSessionRepositoryImpl r10 = r9.this$0     // Catch: java.lang.Exception -> L20
            androidx.datastore.core.DataStore r10 = com.google.firebase.sessions.SharedSessionRepositoryImpl.access$getSessionDataStore$p(r10)     // Catch: java.lang.Exception -> L20
            com.google.firebase.sessions.SharedSessionRepositoryImpl$appForeground$1$1 r0 = new com.google.firebase.sessions.SharedSessionRepositoryImpl$appForeground$1$1     // Catch: java.lang.Exception -> L20
            com.google.firebase.sessions.SharedSessionRepositoryImpl r4 = r9.this$0     // Catch: java.lang.Exception -> L20
            r5 = 0
            r0.<init>(r4, r5)     // Catch: java.lang.Exception -> L20
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0     // Catch: java.lang.Exception -> L20
            r4 = r9
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4     // Catch: java.lang.Exception -> L20
            r9.label = r3     // Catch: java.lang.Exception -> L20
            java.lang.Object r9 = r10.updateData(r0, r4)     // Catch: java.lang.Exception -> L20
            if (r9 != r1) goto La0
            goto L9f
        L42:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "App foregrounded, failed to update data. Message: "
            r0.<init>(r3)
            java.lang.String r10 = r10.getMessage()
            java.lang.StringBuilder r10 = r0.append(r10)
            java.lang.String r10 = r10.toString()
            java.lang.String r0 = "FirebaseSessions"
            android.util.Log.d(r0, r10)
            com.google.firebase.sessions.SharedSessionRepositoryImpl r10 = r9.this$0
            com.google.firebase.sessions.SessionData r0 = r9.$sessionData
            boolean r10 = com.google.firebase.sessions.SharedSessionRepositoryImpl.access$isSessionExpired(r10, r0)
            if (r10 == 0) goto La0
            com.google.firebase.sessions.SharedSessionRepositoryImpl r10 = r9.this$0
            com.google.firebase.sessions.SessionGenerator r10 = com.google.firebase.sessions.SharedSessionRepositoryImpl.access$getSessionGenerator$p(r10)
            com.google.firebase.sessions.SessionData r0 = r9.$sessionData
            com.google.firebase.sessions.SessionDetails r0 = r0.getSessionDetails()
            com.google.firebase.sessions.SessionDetails r4 = r10.generateNewSession(r0)
            com.google.firebase.sessions.SharedSessionRepositoryImpl r10 = r9.this$0
            com.google.firebase.sessions.SessionData r3 = r9.$sessionData
            r7 = 4
            r8 = 0
            r5 = 0
            r6 = 0
            com.google.firebase.sessions.SessionData r0 = com.google.firebase.sessions.SessionData.copy$default(r3, r4, r5, r6, r7, r8)
            r10.setLocalSessionData$com_google_firebase_firebase_sessions(r0)
            com.google.firebase.sessions.SharedSessionRepositoryImpl r10 = r9.this$0
            com.google.firebase.sessions.SessionFirelogPublisher r10 = com.google.firebase.sessions.SharedSessionRepositoryImpl.access$getSessionFirelogPublisher$p(r10)
            r10.mayLogSession(r4)
            com.google.firebase.sessions.SharedSessionRepositoryImpl r10 = r9.this$0
            java.lang.String r0 = r4.getSessionId()
            com.google.firebase.sessions.SharedSessionRepositoryImpl$NotificationType r3 = com.google.firebase.sessions.SharedSessionRepositoryImpl.NotificationType.FALLBACK
            r4 = r9
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r9.label = r2
            java.lang.Object r9 = com.google.firebase.sessions.SharedSessionRepositoryImpl.access$notifySubscribers(r10, r0, r3, r4)
            if (r9 != r1) goto La0
        L9f:
            return r1
        La0:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.sessions.SharedSessionRepositoryImpl$appForeground$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/google/firebase/sessions/SessionData;", "currentSessionData"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.google.firebase.sessions.SharedSessionRepositoryImpl$appForeground$1$1", f = "SharedSessionRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<SessionData, Continuation<? super SessionData>, Object> {
        Object L$0;
        int label;
        final SharedSessionRepositoryImpl this$0;

        AnonymousClass1(SharedSessionRepositoryImpl sharedSessionRepositoryImpl, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = sharedSessionRepositoryImpl;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override
        public final Object invoke(SessionData sessionData, Continuation<? super SessionData> continuation) {
            return ((AnonymousClass1) create(sessionData, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            boolean isSessionExpired;
            boolean isColdStart;
            boolean isMyProcessStale;
            Map<String, ProcessData> processDataMap;
            ProcessDataManager processDataManager;
            SessionFirelogPublisher sessionFirelogPublisher;
            ProcessDataManager processDataManager2;
            ProcessDataManager processDataManager3;
            ProcessDataManager processDataManager4;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                SessionData sessionData = (SessionData) this.L$0;
                isSessionExpired = this.this$0.isSessionExpired(sessionData);
                isColdStart = this.this$0.isColdStart(sessionData);
                isMyProcessStale = this.this$0.isMyProcessStale(sessionData);
                if (isColdStart) {
                    processDataManager4 = this.this$0.processDataManager;
                    processDataMap = processDataManager4.generateProcessDataMap();
                } else if (isMyProcessStale) {
                    processDataManager = this.this$0.processDataManager;
                    processDataMap = processDataManager.updateProcessDataMap(sessionData.getProcessDataMap());
                } else {
                    processDataMap = sessionData.getProcessDataMap();
                }
                SessionDetails sessionDetails = isColdStart ? null : sessionData.getSessionDetails();
                if (!isSessionExpired && !isColdStart) {
                    if (isMyProcessStale) {
                        processDataManager3 = this.this$0.processDataManager;
                        return SessionData.copy$default(sessionData, null, null, processDataManager3.updateProcessDataMap(processDataMap), 3, null);
                    }
                    return sessionData;
                }
                SessionDetails generateNewSession = this.this$0.sessionGenerator.generateNewSession(sessionDetails);
                sessionFirelogPublisher = this.this$0.sessionFirelogPublisher;
                sessionFirelogPublisher.mayLogSession(generateNewSession);
                processDataManager2 = this.this$0.processDataManager;
                processDataManager2.onSessionGenerated();
                return sessionData.copy(generateNewSession, null, processDataMap);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}

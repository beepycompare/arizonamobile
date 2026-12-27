package com.miami.game.core.firebase.notification;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import timber.log.Timber;
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/miami/game/core/firebase/notification/NotificationStatsTracker;", "", "context", "Landroid/content/Context;", "sender", "Lcom/miami/game/core/firebase/notification/NotificationStatsSender;", "<init>", "(Landroid/content/Context;Lcom/miami/game/core/firebase/notification/NotificationStatsSender;)V", "store", "Lcom/miami/game/core/firebase/notification/NotificationStatsStore;", "recordAndFlush", "", "event", "Lcom/miami/game/core/firebase/notification/NotificationInteractionEvent;", "flushPending", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "record", "Companion", "firebase-notification"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class NotificationStatsTracker {
    private static final Companion Companion = new Companion(null);
    private static final CoroutineScope SEND_SCOPE = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));
    private final NotificationStatsSender sender;
    private final NotificationStatsStore store;

    public NotificationStatsTracker(Context context, NotificationStatsSender sender) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sender, "sender");
        this.sender = sender;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.store = new NotificationStatsStore(applicationContext);
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public NotificationStatsTracker(android.content.Context r2, com.miami.game.core.firebase.notification.NotificationStatsSender r3, int r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
        /*
            r1 = this;
            r5 = 2
            r4 = r4 & r5
            if (r4 == 0) goto L15
            com.miami.game.core.firebase.notification.HttpNotificationStatsSender r3 = new com.miami.game.core.firebase.notification.HttpNotificationStatsSender
            android.content.Context r4 = r2.getApplicationContext()
            java.lang.String r0 = "getApplicationContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
            r0 = 0
            r3.<init>(r4, r0, r5, r0)
            com.miami.game.core.firebase.notification.NotificationStatsSender r3 = (com.miami.game.core.firebase.notification.NotificationStatsSender) r3
        L15:
            r1.<init>(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.firebase.notification.NotificationStatsTracker.<init>(android.content.Context, com.miami.game.core.firebase.notification.NotificationStatsSender, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    public final void recordAndFlush(NotificationInteractionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        record(event);
        BuildersKt__Builders_commonKt.launch$default(SEND_SCOPE, null, null, new NotificationStatsTracker$recordAndFlush$1(this, null), 3, null);
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object flushPending(kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.miami.game.core.firebase.notification.NotificationStatsTracker$flushPending$1
            if (r0 == 0) goto L14
            r0 = r6
            com.miami.game.core.firebase.notification.NotificationStatsTracker$flushPending$1 r0 = (com.miami.game.core.firebase.notification.NotificationStatsTracker$flushPending$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.miami.game.core.firebase.notification.NotificationStatsTracker$flushPending$1 r0 = new com.miami.game.core.firebase.notification.NotificationStatsTracker$flushPending$1
            r0.<init>(r5, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r1 = r0.L$1
            com.miami.game.core.firebase.notification.NotificationStatsTracker r1 = (com.miami.game.core.firebase.notification.NotificationStatsTracker) r1
            java.lang.Object r0 = r0.L$0
            java.util.List r0 = (java.util.List) r0
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Throwable -> L32
            goto L6a
        L32:
            r6 = move-exception
            goto L71
        L34:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3c:
            kotlin.ResultKt.throwOnFailure(r6)
            com.miami.game.core.firebase.notification.NotificationStatsStore r6 = r5.store
            java.util.List r6 = r6.pendingEvents()
            boolean r2 = r6.isEmpty()
            if (r2 == 0) goto L4e
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L4e:
            kotlin.Result$Companion r2 = kotlin.Result.Companion     // Catch: java.lang.Throwable -> L32
            r2 = r5
            com.miami.game.core.firebase.notification.NotificationStatsTracker r2 = (com.miami.game.core.firebase.notification.NotificationStatsTracker) r2     // Catch: java.lang.Throwable -> L32
            com.miami.game.core.firebase.notification.NotificationStatsSender r2 = r5.sender     // Catch: java.lang.Throwable -> L32
            java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)     // Catch: java.lang.Throwable -> L32
            r0.L$0 = r4     // Catch: java.lang.Throwable -> L32
            java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)     // Catch: java.lang.Throwable -> L32
            r0.L$1 = r4     // Catch: java.lang.Throwable -> L32
            r0.label = r3     // Catch: java.lang.Throwable -> L32
            java.lang.Object r6 = r2.send(r6, r0)     // Catch: java.lang.Throwable -> L32
            if (r6 != r1) goto L6a
            return r1
        L6a:
            java.util.Set r6 = (java.util.Set) r6     // Catch: java.lang.Throwable -> L32
            java.lang.Object r6 = kotlin.Result.m9987constructorimpl(r6)     // Catch: java.lang.Throwable -> L32
            goto L7b
        L71:
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Object r6 = kotlin.ResultKt.createFailure(r6)
            java.lang.Object r6 = kotlin.Result.m9987constructorimpl(r6)
        L7b:
            java.lang.Throwable r0 = kotlin.Result.m9990exceptionOrNullimpl(r6)
            if (r0 == 0) goto L8b
            timber.log.Timber$Forest r1 = timber.log.Timber.Forest
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.String r3 = "Failed to send notification stats"
            r1.w(r0, r3, r2)
        L8b:
            java.util.Set r0 = kotlin.collections.SetsKt.emptySet()
            boolean r1 = kotlin.Result.m9993isFailureimpl(r6)
            if (r1 == 0) goto L96
            r6 = r0
        L96:
            java.util.Set r6 = (java.util.Set) r6
            com.miami.game.core.firebase.notification.NotificationStatsStore r5 = r5.store
            r5.remove(r6)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.firebase.notification.NotificationStatsTracker.flushPending(kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void record(NotificationInteractionEvent notificationInteractionEvent) {
        this.store.append(notificationInteractionEvent);
        Timber.Forest forest = Timber.Forest;
        NotificationInteractionType type = notificationInteractionEvent.getType();
        forest.d("Notification stats event recorded: type=" + type + ", notifRef=" + notificationInteractionEvent.getNotifRef(), new Object[0]);
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/miami/game/core/firebase/notification/NotificationStatsTracker$Companion;", "", "<init>", "()V", "SEND_SCOPE", "Lkotlinx/coroutines/CoroutineScope;", "getSEND_SCOPE", "()Lkotlinx/coroutines/CoroutineScope;", "firebase-notification"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final CoroutineScope getSEND_SCOPE() {
            return NotificationStatsTracker.SEND_SCOPE;
        }
    }
}

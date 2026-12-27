package com.miami.game.core.firebase.notification;

import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import timber.log.Timber;
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.miami.game.core.firebase.notification.HttpNotificationStatsSender$send$2", f = "NotificationStatsSender.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class HttpNotificationStatsSender$send$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Set<? extends String>>, Object> {
    final List<NotificationInteractionEvent> $events;
    int label;
    final HttpNotificationStatsSender this$0;

    HttpNotificationStatsSender$send$2(List<NotificationInteractionEvent> list, HttpNotificationStatsSender httpNotificationStatsSender, Continuation<? super HttpNotificationStatsSender$send$2> continuation) {
        super(2, continuation);
        this.$events = list;
        this.this$0 = httpNotificationStatsSender;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HttpNotificationStatsSender$send$2(this.$events, this.this$0, continuation);
    }

    @Override
    public Object invoke(CoroutineScope coroutineScope, Continuation<? super Set<? extends String>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Set<String>>) continuation);
    }

    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Set<String>> continuation) {
        return ((HttpNotificationStatsSender$send$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Object m9987constructorimpl;
        NotificationStatsPayloadFactory notificationStatsPayloadFactory;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        List<NotificationInteractionEvent> list = this.$events;
        HttpNotificationStatsSender httpNotificationStatsSender = this.this$0;
        Set createSetBuilder = SetsKt.createSetBuilder();
        for (NotificationInteractionEvent notificationInteractionEvent : list) {
            try {
                Result.Companion companion = Result.Companion;
                notificationStatsPayloadFactory = httpNotificationStatsSender.payloadFactory;
                String jSONObject = notificationStatsPayloadFactory.create(notificationInteractionEvent).toString();
                Intrinsics.checkNotNullExpressionValue(jSONObject, "toString(...)");
                httpNotificationStatsSender.post(jSONObject);
                m9987constructorimpl = Result.m9987constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                m9987constructorimpl = Result.m9987constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9994isSuccessimpl(m9987constructorimpl)) {
                Unit unit = (Unit) m9987constructorimpl;
                createSetBuilder.add(notificationInteractionEvent.getEventId());
                Timber.Forest forest = Timber.Forest;
                NotificationInteractionType type = notificationInteractionEvent.getType();
                forest.d("Notification stats event sent: type=" + type + ", notifRef=" + notificationInteractionEvent.getNotifRef(), new Object[0]);
            }
            Throwable m9990exceptionOrNullimpl = Result.m9990exceptionOrNullimpl(m9987constructorimpl);
            if (m9990exceptionOrNullimpl != null) {
                Timber.Forest forest2 = Timber.Forest;
                NotificationInteractionType type2 = notificationInteractionEvent.getType();
                forest2.w(m9990exceptionOrNullimpl, "Failed to send notification stats event: type=" + type2 + ", notifRef=" + notificationInteractionEvent.getNotifRef(), new Object[0]);
            }
        }
        return SetsKt.build(createSetBuilder);
    }
}

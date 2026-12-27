package ru.mrlargha.event;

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
import ru.mrlargha.event.data.AwardItemData;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "ru.mrlargha.event.EventScreen$updateBpAwards$1", f = "EventScreen.kt", i = {2}, l = {432, 434, 444}, m = "invokeSuspend", n = {"pairList"}, nl = {932, 431, 447}, s = {"L$0"}, v = 2)
final class EventScreen$updateBpAwards$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final List<Integer> $awardsStatusList;
    Object L$0;
    int label;
    final EventScreen this$0;

    EventScreen$updateBpAwards$1(EventScreen eventScreen, List<Integer> list, Continuation<? super EventScreen$updateBpAwards$1> continuation) {
        super(2, continuation);
        this.this$0 = eventScreen;
        this.$awardsStatusList = list;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EventScreen$updateBpAwards$1(this.this$0, this.$awardsStatusList, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((EventScreen$updateBpAwards$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r10.label
            r2 = 3
            r3 = 2
            r4 = 0
            r5 = 1
            if (r1 == 0) goto L2b
            if (r1 == r5) goto L27
            if (r1 == r3) goto L23
            if (r1 != r2) goto L1b
            java.lang.Object r10 = r10.L$0
            java.util.List r10 = (java.util.List) r10
            kotlin.ResultKt.throwOnFailure(r11)
            goto Ld4
        L1b:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L23:
            kotlin.ResultKt.throwOnFailure(r11)
            goto L71
        L27:
            kotlin.ResultKt.throwOnFailure(r11)
            goto L53
        L2b:
            kotlin.ResultKt.throwOnFailure(r11)
            ru.mrlargha.event.EventScreen r11 = r10.this$0
            java.util.List r11 = ru.mrlargha.event.EventScreen.access$get_bpUsualData$p(r11)
            boolean r11 = r11.isEmpty()
            if (r11 == 0) goto L78
            boolean r11 = ru.mrlargha.commonui.utils.UtilsKt.isArizonaType()
            ru.mrlargha.event.EventScreen r1 = r10.this$0
            if (r11 == 0) goto L61
            ru.mrlargha.event.EventPassApi r11 = ru.mrlargha.event.EventScreen.access$getPassApi$p(r1)
            r1 = r10
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r10.label = r5
            java.lang.Object r11 = ru.mrlargha.event.EventPassApi.getRewards$default(r11, r4, r1, r5, r4)
            if (r11 != r0) goto L53
            goto Ld3
        L53:
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            ru.mrlargha.event.EventScreen$updateBpAwards$1$invokeSuspend$$inlined$sortedBy$1 r1 = new ru.mrlargha.event.EventScreen$updateBpAwards$1$invokeSuspend$$inlined$sortedBy$1
            r1.<init>()
            java.util.Comparator r1 = (java.util.Comparator) r1
            java.util.List r11 = kotlin.collections.CollectionsKt.sortedWith(r11, r1)
            goto L73
        L61:
            ru.mrlargha.event.EventApi r11 = ru.mrlargha.event.EventScreen.access$getApi$p(r1)
            r1 = r10
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r10.label = r3
            java.lang.Object r11 = r11.getDefaultBP(r1)
            if (r11 != r0) goto L71
            goto Ld3
        L71:
            java.util.List r11 = (java.util.List) r11
        L73:
            ru.mrlargha.event.EventScreen r1 = r10.this$0
            ru.mrlargha.event.EventScreen.access$set_bpUsualData$p(r1, r11)
        L78:
            ru.mrlargha.event.EventScreen r11 = r10.this$0
            java.util.List r11 = ru.mrlargha.event.EventScreen.access$get_bpUsualData$p(r11)
            r1 = r11
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.List<java.lang.Integer> r3 = r10.$awardsStatusList
            java.util.Iterator r1 = r1.iterator()
            r6 = 0
            r7 = r6
        L89:
            boolean r8 = r1.hasNext()
            if (r8 == 0) goto Lb3
            java.lang.Object r8 = r1.next()
            int r9 = r7 + 1
            if (r7 >= 0) goto L9a
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        L9a:
            ru.mrlargha.event.data.AwardItemData r8 = (ru.mrlargha.event.data.AwardItemData) r8
            java.lang.Object r7 = kotlin.collections.CollectionsKt.getOrNull(r3, r7)     // Catch: java.lang.Exception -> Lb1
            java.lang.Integer r7 = (java.lang.Integer) r7     // Catch: java.lang.Exception -> Lb1
            if (r7 != 0) goto La5
            goto Lad
        La5:
            int r7 = r7.intValue()     // Catch: java.lang.Exception -> Lb1
            if (r7 != 0) goto Lad
            r7 = r5
            goto Lae
        Lad:
            r7 = r6
        Lae:
            r8.setAvailableToReceive(r7)     // Catch: java.lang.Exception -> Lb1
        Lb1:
            r7 = r9
            goto L89
        Lb3:
            kotlinx.coroutines.MainCoroutineDispatcher r1 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r1 = (kotlin.coroutines.CoroutineContext) r1
            ru.mrlargha.event.EventScreen$updateBpAwards$1$2 r3 = new ru.mrlargha.event.EventScreen$updateBpAwards$1$2
            ru.mrlargha.event.EventScreen r5 = r10.this$0
            r3.<init>(r5, r11, r4)
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            r4 = r10
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)
            r10.L$0 = r11
            r10.label = r2
            java.lang.Object r10 = kotlinx.coroutines.BuildersKt.withContext(r1, r3, r4)
            if (r10 != r0) goto Ld4
        Ld3:
            return r0
        Ld4:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.event.EventScreen$updateBpAwards$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
    @DebugMetadata(c = "ru.mrlargha.event.EventScreen$updateBpAwards$1$2", f = "EventScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final List<AwardItemData> $pairList;
        int label;
        final EventScreen this$0;

        AnonymousClass2(EventScreen eventScreen, List<AwardItemData> list, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = eventScreen;
            this.$pairList = list;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, this.$pairList, continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.updateLevelItems(this.$pairList);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}

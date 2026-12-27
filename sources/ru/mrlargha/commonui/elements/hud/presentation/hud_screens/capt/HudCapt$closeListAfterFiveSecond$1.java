package ru.mrlargha.commonui.elements.hud.presentation.hud_screens.capt;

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
import ru.mrlargha.commonui.databinding.HudCaptBinding;
import ru.mrlargha.commonui.elements.hud.presentation.view.RodinaTrainSpeedGaugeView;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "ru.mrlargha.commonui.elements.hud.presentation.hud_screens.capt.HudCapt$closeListAfterFiveSecond$1", f = "HudCapt.kt", i = {0, 1}, l = {155, RodinaTrainSpeedGaugeView.MAX_SPEED_KMH}, m = "invokeSuspend", n = {"pastTime", "pastTime"}, nl = {RodinaTrainSpeedGaugeView.MAX_SPEED_KMH, 162}, s = {"I$0", "I$0"}, v = 2)
final class HudCapt$closeListAfterFiveSecond$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final HudCaptBinding $binding;
    final List<HudCaptItemModel> $itemList;
    int I$0;
    int label;

    HudCapt$closeListAfterFiveSecond$1(HudCaptBinding hudCaptBinding, List<HudCaptItemModel> list, Continuation<? super HudCapt$closeListAfterFiveSecond$1> continuation) {
        super(2, continuation);
        this.$binding = hudCaptBinding;
        this.$itemList = list;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HudCapt$closeListAfterFiveSecond$1(this.$binding, this.$itemList, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((HudCapt$closeListAfterFiveSecond$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L23
            if (r1 == r3) goto L1d
            if (r1 != r2) goto L15
            int r1 = r8.I$0
            kotlin.ResultKt.throwOnFailure(r9)
        L13:
            r9 = r1
            goto L27
        L15:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L1d:
            int r1 = r8.I$0
            kotlin.ResultKt.throwOnFailure(r9)
            goto L4f
        L23:
            kotlin.ResultKt.throwOnFailure(r9)
            r9 = 0
        L27:
            r1 = 5
            if (r9 > r1) goto L5f
            int r9 = r9 + 1
            if (r9 != r1) goto L4e
            kotlinx.coroutines.MainCoroutineDispatcher r1 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r1 = (kotlin.coroutines.CoroutineContext) r1
            ru.mrlargha.commonui.elements.hud.presentation.hud_screens.capt.HudCapt$closeListAfterFiveSecond$1$1 r4 = new ru.mrlargha.commonui.elements.hud.presentation.hud_screens.capt.HudCapt$closeListAfterFiveSecond$1$1
            ru.mrlargha.commonui.databinding.HudCaptBinding r5 = r8.$binding
            java.util.List<ru.mrlargha.commonui.elements.hud.presentation.hud_screens.capt.HudCaptItemModel> r6 = r8.$itemList
            r7 = 0
            r4.<init>(r5, r6, r7)
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r5 = r8
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            r8.I$0 = r9
            r8.label = r3
            java.lang.Object r1 = kotlinx.coroutines.BuildersKt.withContext(r1, r4, r5)
            if (r1 != r0) goto L4e
            goto L5e
        L4e:
            r1 = r9
        L4f:
            r9 = r8
            kotlin.coroutines.Continuation r9 = (kotlin.coroutines.Continuation) r9
            r8.I$0 = r1
            r8.label = r2
            r4 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r9 = kotlinx.coroutines.DelayKt.delay(r4, r9)
            if (r9 != r0) goto L13
        L5e:
            return r0
        L5f:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.commonui.elements.hud.presentation.hud_screens.capt.HudCapt$closeListAfterFiveSecond$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
    @DebugMetadata(c = "ru.mrlargha.commonui.elements.hud.presentation.hud_screens.capt.HudCapt$closeListAfterFiveSecond$1$1", f = "HudCapt.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final HudCaptBinding $binding;
        final List<HudCaptItemModel> $itemList;
        int label;

        AnonymousClass1(HudCaptBinding hudCaptBinding, List<HudCaptItemModel> list, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$binding = hudCaptBinding;
            this.$itemList = list;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$binding, this.$itemList, continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            HudCapt hudCapt = HudCapt.INSTANCE;
            HudCapt.isOpenList = false;
            HudCapt.INSTANCE.checkOpenList(this.$binding, this.$itemList);
            return Unit.INSTANCE;
        }
    }
}

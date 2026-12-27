package ru.mrlargha.feature.mobile.presentation.page.rent_accessory.adapters;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import ru.mrlargha.feature.mobile.databinding.MobileRentAccessoryItemBinding;
import ru.mrlargha.feature.mobile.presentation.page.rent_accessory.adapters.MobileRentAccessoryMainAdapter;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "ru.mrlargha.feature.mobile.presentation.page.rent_accessory.adapters.MobileRentAccessoryMainAdapter$MainViewHolder$startRentTimer$1$1", f = "MobileRentAccessoryMainAdapter.kt", i = {0, 0, 0}, l = {146}, m = "invokeSuspend", n = {"$this$launch", "leftTime", "days"}, nl = {148}, s = {"L$0", "J$0", "J$1"}, v = 2)
final class MobileRentAccessoryMainAdapter$MainViewHolder$startRentTimer$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final MobileRentAccessoryItemBinding $this_with;
    final long $timeRemainingMillis;
    long J$0;
    long J$1;
    private Object L$0;
    int label;
    final MobileRentAccessoryMainAdapter.MainViewHolder this$0;

    MobileRentAccessoryMainAdapter$MainViewHolder$startRentTimer$1$1(long j, MobileRentAccessoryItemBinding mobileRentAccessoryItemBinding, MobileRentAccessoryMainAdapter.MainViewHolder mainViewHolder, Continuation<? super MobileRentAccessoryMainAdapter$MainViewHolder$startRentTimer$1$1> continuation) {
        super(2, continuation);
        this.$timeRemainingMillis = j;
        this.$this_with = mobileRentAccessoryItemBinding;
        this.this$0 = mainViewHolder;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MobileRentAccessoryMainAdapter$MainViewHolder$startRentTimer$1$1 mobileRentAccessoryMainAdapter$MainViewHolder$startRentTimer$1$1 = new MobileRentAccessoryMainAdapter$MainViewHolder$startRentTimer$1$1(this.$timeRemainingMillis, this.$this_with, this.this$0, continuation);
        mobileRentAccessoryMainAdapter$MainViewHolder$startRentTimer$1$1.L$0 = obj;
        return mobileRentAccessoryMainAdapter$MainViewHolder$startRentTimer$1$1;
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MobileRentAccessoryMainAdapter$MainViewHolder$startRentTimer$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            java.lang.Object r0 = r14.L$0
            kotlinx.coroutines.CoroutineScope r0 = (kotlinx.coroutines.CoroutineScope) r0
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r14.label
            r3 = 1000(0x3e8, double:4.94E-321)
            r5 = 0
            r7 = 1
            if (r2 == 0) goto L21
            if (r2 != r7) goto L19
            long r8 = r14.J$0
            kotlin.ResultKt.throwOnFailure(r15)
            goto L75
        L19:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r15)
            throw r14
        L21:
            kotlin.ResultKt.throwOnFailure(r15)
            long r8 = r14.$timeRemainingMillis
        L26:
            boolean r15 = kotlinx.coroutines.CoroutineScopeKt.isActive(r0)
            if (r15 == 0) goto L9c
            int r15 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r15 <= 0) goto L9c
            java.util.concurrent.TimeUnit r15 = java.util.concurrent.TimeUnit.MILLISECONDS
            long r10 = r15.toDays(r8)
            int r15 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            ru.mrlargha.feature.mobile.databinding.MobileRentAccessoryItemBinding r2 = r14.$this_with
            if (r15 <= 0) goto L58
            android.widget.TextView r15 = r2.tvTime
            ru.mrlargha.feature.mobile.presentation.page.rent_accessory.adapters.MobileRentAccessoryMainAdapter$MainViewHolder r2 = r14.this$0
            android.content.Context r2 = ru.mrlargha.feature.mobile.presentation.page.rent_accessory.adapters.MobileRentAccessoryMainAdapter.MainViewHolder.access$getContext$p(r2)
            int r12 = ru.mrlargha.feature.mobile.R.string.mobile_days_count
            java.lang.Long r13 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r10)
            java.lang.Object[] r13 = new java.lang.Object[]{r13}
            java.lang.String r2 = r2.getString(r12, r13)
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            r15.setText(r2)
            goto L63
        L58:
            android.widget.TextView r15 = r2.tvTime
            java.lang.String r2 = ru.mrlargha.commonui.utils.TimeConverterKt.formatMillisToTime(r8)
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            r15.setText(r2)
        L63:
            r15 = r14
            kotlin.coroutines.Continuation r15 = (kotlin.coroutines.Continuation) r15
            r14.L$0 = r0
            r14.J$0 = r8
            r14.J$1 = r10
            r14.label = r7
            java.lang.Object r15 = kotlinx.coroutines.DelayKt.delay(r3, r15)
            if (r15 != r1) goto L75
            return r1
        L75:
            long r8 = r8 - r3
            int r15 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r15 > 0) goto L26
            ru.mrlargha.feature.mobile.databinding.MobileRentAccessoryItemBinding r15 = r14.$this_with
            ru.mrlargha.commonui.utils.ui.CustomCardView r15 = r15.timeContainer
            java.lang.String r2 = "timeContainer"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r15, r2)
            android.view.View r15 = (android.view.View) r15
            r2 = 8
            r15.setVisibility(r2)
            ru.mrlargha.feature.mobile.presentation.page.rent_accessory.adapters.MobileRentAccessoryMainAdapter$MainViewHolder r15 = r14.this$0
            kotlinx.coroutines.Job r15 = ru.mrlargha.feature.mobile.presentation.page.rent_accessory.adapters.MobileRentAccessoryMainAdapter.MainViewHolder.access$getRentTimerJob$p(r15)
            r2 = 0
            if (r15 == 0) goto L96
            kotlinx.coroutines.Job.DefaultImpls.cancel$default(r15, r2, r7, r2)
        L96:
            ru.mrlargha.feature.mobile.presentation.page.rent_accessory.adapters.MobileRentAccessoryMainAdapter$MainViewHolder r15 = r14.this$0
            ru.mrlargha.feature.mobile.presentation.page.rent_accessory.adapters.MobileRentAccessoryMainAdapter.MainViewHolder.access$setRentTimerJob$p(r15, r2)
            goto L26
        L9c:
            kotlin.Unit r14 = kotlin.Unit.INSTANCE
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.feature.mobile.presentation.page.rent_accessory.adapters.MobileRentAccessoryMainAdapter$MainViewHolder$startRentTimer$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

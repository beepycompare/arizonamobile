package ru.mrlargha.commonui.elements.donate.presentation.pages;

import androidx.viewpager2.widget.ViewPager2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "ru.mrlargha.commonui.elements.donate.presentation.pages.DonateMainPage$scrollThroughViewPager$1", f = "DonateMainPage.kt", i = {0}, l = {68}, m = "invokeSuspend", n = {"$this$launch"}, nl = {69}, s = {"L$0"}, v = 2)
final class DonateMainPage$scrollThroughViewPager$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final ViewPager2 $viewPager;
    private Object L$0;
    int label;

    DonateMainPage$scrollThroughViewPager$1(ViewPager2 viewPager2, Continuation<? super DonateMainPage$scrollThroughViewPager$1> continuation) {
        super(2, continuation);
        this.$viewPager = viewPager2;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DonateMainPage$scrollThroughViewPager$1 donateMainPage$scrollThroughViewPager$1 = new DonateMainPage$scrollThroughViewPager$1(this.$viewPager, continuation);
        donateMainPage$scrollThroughViewPager$1.L$0 = obj;
        return donateMainPage$scrollThroughViewPager$1;
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((DonateMainPage$scrollThroughViewPager$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = r6.L$0
            kotlinx.coroutines.CoroutineScope r0 = (kotlinx.coroutines.CoroutineScope) r0
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r6.label
            r3 = 1
            if (r2 == 0) goto L1b
            if (r2 != r3) goto L13
            kotlin.ResultKt.throwOnFailure(r7)
            goto L34
        L13:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1b:
            kotlin.ResultKt.throwOnFailure(r7)
        L1e:
            boolean r7 = kotlinx.coroutines.CoroutineScopeKt.isActive(r0)
            if (r7 == 0) goto L61
            r7 = r6
            kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
            r6.L$0 = r0
            r6.label = r3
            r4 = 8000(0x1f40, double:3.9525E-320)
            java.lang.Object r7 = kotlinx.coroutines.DelayKt.delay(r4, r7)
            if (r7 != r1) goto L34
            return r1
        L34:
            androidx.viewpager2.widget.ViewPager2 r7 = r6.$viewPager
            androidx.recyclerview.widget.RecyclerView$Adapter r7 = r7.getAdapter()
            if (r7 == 0) goto L5e
            int r7 = r7.getItemCount()
            r2 = 2
            if (r7 >= r2) goto L46
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L46:
            androidx.viewpager2.widget.ViewPager2 r2 = r6.$viewPager
            int r2 = r2.getCurrentItem()
            int r2 = r2 + r3
            if (r2 < r7) goto L51
            r7 = 0
            goto L58
        L51:
            androidx.viewpager2.widget.ViewPager2 r7 = r6.$viewPager
            int r7 = r7.getCurrentItem()
            int r7 = r7 + r3
        L58:
            androidx.viewpager2.widget.ViewPager2 r2 = r6.$viewPager
            r2.setCurrentItem(r7, r3)
            goto L1e
        L5e:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L61:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.commonui.elements.donate.presentation.pages.DonateMainPage$scrollThroughViewPager$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

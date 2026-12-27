package com.arkivanov.decompose.extensions.compose.pages;

import androidx.compose.foundation.pager.PagerState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.arkivanov.decompose.extensions.compose.pages.ChildPagesKt$ChildPages$10$1", f = "ChildPages.kt", i = {}, l = {168, 169, 170}, m = "invokeSuspend", n = {}, s = {})
final class ChildPagesKt$ChildPages$10$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final PagesScrollAnimation $scrollAnimation;
    final int $selectedIndex;
    final PagerState $state;
    int label;

    ChildPagesKt$ChildPages$10$1(PagerState pagerState, PagesScrollAnimation pagesScrollAnimation, int i, Continuation<? super ChildPagesKt$ChildPages$10$1> continuation) {
        super(2, continuation);
        this.$state = pagerState;
        this.$scrollAnimation = pagesScrollAnimation;
        this.$selectedIndex = i;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChildPagesKt$ChildPages$10$1(this.$state, this.$scrollAnimation, this.$selectedIndex, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ChildPagesKt$ChildPages$10$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r11.label
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L1e
            if (r1 == r4) goto L1a
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            goto L1a
        L12:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L1a:
            kotlin.ResultKt.throwOnFailure(r12)
            goto L7d
        L1e:
            kotlin.ResultKt.throwOnFailure(r12)
            androidx.compose.foundation.pager.PagerState r12 = r11.$state
            boolean r12 = r12.isScrollInProgress()
            if (r12 != 0) goto L7d
            com.arkivanov.decompose.extensions.compose.pages.PagesScrollAnimation r12 = r11.$scrollAnimation
            boolean r1 = r12 instanceof com.arkivanov.decompose.extensions.compose.pages.PagesScrollAnimation.Disabled
            if (r1 == 0) goto L42
            androidx.compose.foundation.pager.PagerState r5 = r11.$state
            int r6 = r11.$selectedIndex
            r8 = r11
            kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
            r11.label = r4
            r7 = 0
            r9 = 2
            r10 = 0
            java.lang.Object r11 = androidx.compose.foundation.pager.PagerState.scrollToPage$default(r5, r6, r7, r8, r9, r10)
            if (r11 != r0) goto L7d
            goto L76
        L42:
            boolean r1 = r12 instanceof com.arkivanov.decompose.extensions.compose.pages.PagesScrollAnimation.Default
            if (r1 == 0) goto L5a
            androidx.compose.foundation.pager.PagerState r4 = r11.$state
            int r5 = r11.$selectedIndex
            r8 = r11
            kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
            r11.label = r3
            r6 = 0
            r7 = 0
            r9 = 6
            r10 = 0
            java.lang.Object r11 = androidx.compose.foundation.pager.PagerState.animateScrollToPage$default(r4, r5, r6, r7, r8, r9, r10)
            if (r11 != r0) goto L7d
            goto L76
        L5a:
            boolean r1 = r12 instanceof com.arkivanov.decompose.extensions.compose.pages.PagesScrollAnimation.Custom
            if (r1 == 0) goto L77
            androidx.compose.foundation.pager.PagerState r3 = r11.$state
            int r4 = r11.$selectedIndex
            com.arkivanov.decompose.extensions.compose.pages.PagesScrollAnimation$Custom r12 = (com.arkivanov.decompose.extensions.compose.pages.PagesScrollAnimation.Custom) r12
            androidx.compose.animation.core.AnimationSpec r6 = r12.getSpec()
            r7 = r11
            kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
            r11.label = r2
            r5 = 0
            r8 = 2
            r9 = 0
            java.lang.Object r11 = androidx.compose.foundation.pager.PagerState.animateScrollToPage$default(r3, r4, r5, r6, r7, r8, r9)
            if (r11 != r0) goto L7d
        L76:
            return r0
        L77:
            kotlin.NoWhenBranchMatchedException r11 = new kotlin.NoWhenBranchMatchedException
            r11.<init>()
            throw r11
        L7d:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arkivanov.decompose.extensions.compose.pages.ChildPagesKt$ChildPages$10$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

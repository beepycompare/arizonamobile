package ru.mrlargha.commonui.elements.donate.presentation.pages;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "ru.mrlargha.commonui.elements.donate.presentation.pages.DonateAuctionPage$loadLots$1", f = "DonateAuctionPage.kt", i = {}, l = {1068, 1073}, m = "invokeSuspend", n = {}, nl = {1069, 1074}, s = {}, v = 2)
final class DonateAuctionPage$loadLots$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final boolean $reloadCatalog;
    int label;
    final DonateAuctionPage this$0;

    DonateAuctionPage$loadLots$1(boolean z, DonateAuctionPage donateAuctionPage, Continuation<? super DonateAuctionPage$loadLots$1> continuation) {
        super(2, continuation);
        this.$reloadCatalog = z;
        this.this$0 = donateAuctionPage;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DonateAuctionPage$loadLots$1(this.$reloadCatalog, this.this$0, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((DonateAuctionPage$loadLots$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 362
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.commonui.elements.donate.presentation.pages.DonateAuctionPage$loadLots$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

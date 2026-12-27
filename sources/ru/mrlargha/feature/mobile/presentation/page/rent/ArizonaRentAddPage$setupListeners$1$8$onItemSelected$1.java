package ru.mrlargha.feature.mobile.presentation.page.rent;

import com.arizona.launcher.updater.apk.LauncherApkNetworkPolicy;
import com.arizonagames.feature.minigames.fishinggame.FishingGameProtocol;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import ru.mrlargha.feature.mobile.databinding.MpArizonaRentAddPageBinding;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "ru.mrlargha.feature.mobile.presentation.page.rent.ArizonaRentAddPage$setupListeners$1$8$onItemSelected$1", f = "ArizonaRentAddPage.kt", i = {0, 1}, l = {LauncherApkNetworkPolicy.IPV6_UNIQUE_LOCAL_PREFIX, 269}, m = "invokeSuspend", n = {FishingGameProtocol.CATCH_TYPE_ITEM, FishingGameProtocol.CATCH_TYPE_ITEM}, nl = {257, 271}, s = {"L$0", "L$0"}, v = 2)
final class ArizonaRentAddPage$setupListeners$1$8$onItemSelected$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final MpArizonaRentAddPageBinding $this_with;
    Object L$0;
    int label;
    final ArizonaRentAddPage this$0;

    ArizonaRentAddPage$setupListeners$1$8$onItemSelected$1(MpArizonaRentAddPageBinding mpArizonaRentAddPageBinding, ArizonaRentAddPage arizonaRentAddPage, Continuation<? super ArizonaRentAddPage$setupListeners$1$8$onItemSelected$1> continuation) {
        super(2, continuation);
        this.$this_with = mpArizonaRentAddPageBinding;
        this.this$0 = arizonaRentAddPage;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ArizonaRentAddPage$setupListeners$1$8$onItemSelected$1(this.$this_with, this.this$0, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ArizonaRentAddPage$setupListeners$1$8$onItemSelected$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.feature.mobile.presentation.page.rent.ArizonaRentAddPage$setupListeners$1$8$onItemSelected$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

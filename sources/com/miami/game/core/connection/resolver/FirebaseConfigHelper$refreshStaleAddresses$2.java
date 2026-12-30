package com.miami.game.core.connection.resolver;

import androidx.media3.extractor.text.ttml.TtmlNode;
import com.arizonagames.feature.arizona.santachase.SantaChaseIntroScreen;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.miami.game.core.connection.resolver.FirebaseConfigHelper$refreshStaleAddresses$2", f = "FirebaseServerHandler.kt", i = {0, 1, 1}, l = {520, 238}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv", TtmlNode.ANNOTATION_POSITION_BEFORE}, nl = {521, SantaChaseIntroScreen.SHADE_BOTTOM_ALPHA}, s = {"L$0", "L$0", "L$1"}, v = 2)
final class FirebaseConfigHelper$refreshStaleAddresses$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    Object L$0;
    Object L$1;
    int label;

    FirebaseConfigHelper$refreshStaleAddresses$2(Continuation<? super FirebaseConfigHelper$refreshStaleAddresses$2> continuation) {
        super(2, continuation);
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FirebaseConfigHelper$refreshStaleAddresses$2(continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((FirebaseConfigHelper$refreshStaleAddresses$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.connection.resolver.FirebaseConfigHelper$refreshStaleAddresses$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

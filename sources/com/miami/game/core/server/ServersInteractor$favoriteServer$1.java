package com.miami.game.core.server;

import com.miami.game.core.server.model.ServerModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.miami.game.core.server.ServersInteractor$favoriteServer$1", f = "ServersInteractor.kt", i = {}, l = {169, 173}, m = "invokeSuspend", n = {}, nl = {173, 177}, s = {}, v = 2)
final class ServersInteractor$favoriteServer$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final ServerModel $serverModel;
    int label;
    final ServersInteractor this$0;

    ServersInteractor$favoriteServer$1(ServerModel serverModel, ServersInteractor serversInteractor, Continuation<? super ServersInteractor$favoriteServer$1> continuation) {
        super(2, continuation);
        this.$serverModel = serverModel;
        this.this$0 = serversInteractor;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ServersInteractor$favoriteServer$1(this.$serverModel, this.this$0, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ServersInteractor$favoriteServer$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1b
            if (r1 == r3) goto L17
            if (r1 != r2) goto Lf
            goto L17
        Lf:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L17:
            kotlin.ResultKt.throwOnFailure(r12)
            goto L5c
        L1b:
            kotlin.ResultKt.throwOnFailure(r12)
            com.miami.game.core.server.model.ServerModel r12 = r11.$serverModel
            boolean r12 = r12.isFavorite()
            com.miami.game.core.server.ServersInteractor r1 = r11.this$0
            if (r12 != 0) goto L42
            com.miami.game.core.server.data.FavoriteServerDatabase r12 = com.miami.game.core.server.ServersInteractor.access$getFavoriteServerDatabase$p(r1)
            com.miami.game.core.server.data.FavoriteServerDao r12 = r12.favoriteServerDAO()
            com.miami.game.core.server.model.ServerModel r1 = r11.$serverModel
            com.miami.game.core.server.data.FavoriteServerEntity r1 = com.miami.game.core.server.data.FavoriteServerEntityKt.toFavoriteEntity(r1)
            r2 = r11
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            r11.label = r3
            java.lang.Object r12 = r12.addFavorite(r1, r2)
            if (r12 != r0) goto L5c
            goto L5b
        L42:
            com.miami.game.core.server.data.FavoriteServerDatabase r12 = com.miami.game.core.server.ServersInteractor.access$getFavoriteServerDatabase$p(r1)
            com.miami.game.core.server.data.FavoriteServerDao r12 = r12.favoriteServerDAO()
            com.miami.game.core.server.model.ServerModel r1 = r11.$serverModel
            com.miami.game.core.server.data.FavoriteServerEntity r1 = com.miami.game.core.server.data.FavoriteServerEntityKt.toFavoriteEntity(r1)
            r3 = r11
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            r11.label = r2
            java.lang.Object r12 = r12.removeFromFavorite(r1, r3)
            if (r12 != r0) goto L5c
        L5b:
            return r0
        L5c:
            com.miami.game.core.server.ServersInteractor r12 = r11.this$0
            kotlinx.coroutines.flow.MutableStateFlow r12 = com.miami.game.core.server.ServersInteractor.access$getStateStore$p(r12)
            com.miami.game.core.server.model.ServerModel r1 = r11.$serverModel
        L64:
            java.lang.Object r11 = r12.getValue()
            r0 = r11
            com.miami.game.core.server.model.ServersState r0 = (com.miami.game.core.server.model.ServersState) r0
            r9 = 254(0xfe, float:3.56E-43)
            r10 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            com.miami.game.core.server.model.ServersState r0 = com.miami.game.core.server.model.ServersState.copy$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            boolean r11 = r12.compareAndSet(r11, r0)
            if (r11 == 0) goto L64
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.server.ServersInteractor$favoriteServer$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

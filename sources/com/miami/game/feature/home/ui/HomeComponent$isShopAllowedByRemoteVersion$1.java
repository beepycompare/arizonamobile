package com.miami.game.feature.home.ui;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.miami.game.feature.home.ui.HomeComponent", f = "HomeComponent.kt", i = {}, l = {117}, m = "isShopAllowedByRemoteVersion", n = {}, nl = {118}, s = {}, v = 2)
final class HomeComponent$isShopAllowedByRemoteVersion$1 extends ContinuationImpl {
    int label;
    Object result;
    final HomeComponent this$0;

    HomeComponent$isShopAllowedByRemoteVersion$1(HomeComponent homeComponent, Continuation<? super HomeComponent$isShopAllowedByRemoteVersion$1> continuation) {
        super(continuation);
        this.this$0 = homeComponent;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Object isShopAllowedByRemoteVersion;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        isShopAllowedByRemoteVersion = this.this$0.isShopAllowedByRemoteVersion(this);
        return isShopAllowedByRemoteVersion;
    }
}

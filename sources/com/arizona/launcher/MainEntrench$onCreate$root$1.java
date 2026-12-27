package com.arizona.launcher;

import com.arkivanov.decompose.ComponentContext;
import com.miami.game.core.app.root.nav.main.MainComponent;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
final class MainEntrench$onCreate$root$1 extends FunctionReferenceImpl implements Function1<ComponentContext, MainComponent> {
    MainEntrench$onCreate$root$1(Object obj) {
        super(1, obj, MainComponent.Factory.class, "invoke", "invoke(Lcom/arkivanov/decompose/ComponentContext;)Lcom/miami/game/core/app/root/nav/main/MainComponent;", 0);
    }

    @Override
    public final MainComponent invoke(ComponentContext p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((MainComponent.Factory) this.receiver).invoke(p0);
    }
}

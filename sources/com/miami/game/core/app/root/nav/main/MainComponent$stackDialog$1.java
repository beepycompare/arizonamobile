package com.miami.game.core.app.root.nav.main;

import com.arkivanov.decompose.ComponentContext;
import com.miami.game.core.app.root.nav.main.MainComponent;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
final class MainComponent$stackDialog$1 extends FunctionReferenceImpl implements Function2<MainComponent.DialogConfig, ComponentContext, MainComponent.DialogChild> {
    MainComponent$stackDialog$1(Object obj) {
        super(2, obj, MainComponent.class, "childDialog", "childDialog(Lcom/miami/game/core/app/root/nav/main/MainComponent$DialogConfig;Lcom/arkivanov/decompose/ComponentContext;)Lcom/miami/game/core/app/root/nav/main/MainComponent$DialogChild;", 0);
    }

    @Override
    public final MainComponent.DialogChild invoke(MainComponent.DialogConfig p0, ComponentContext p1) {
        MainComponent.DialogChild childDialog;
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        childDialog = ((MainComponent) this.receiver).childDialog(p0, p1);
        return childDialog;
    }
}

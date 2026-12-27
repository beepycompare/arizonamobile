package com.arkivanov.decompose.statekeeper;

import com.arkivanov.essenty.statekeeper.SerializableContainer;
import com.arkivanov.essenty.statekeeper.StateKeeperDispatcher;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
class ChildStateKeeperKt$child$3 extends FunctionReferenceImpl implements Function0<SerializableContainer> {
    ChildStateKeeperKt$child$3(Object obj) {
        super(0, obj, StateKeeperDispatcher.class, "save", "save()Lcom/arkivanov/essenty/statekeeper/SerializableContainer;", 0);
    }

    @Override
    public final SerializableContainer invoke() {
        return ((StateKeeperDispatcher) this.receiver).save();
    }
}

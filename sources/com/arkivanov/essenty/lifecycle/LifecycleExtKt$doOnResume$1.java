package com.arkivanov.essenty.lifecycle;

import com.arkivanov.essenty.lifecycle.Lifecycle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
@Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/arkivanov/essenty/lifecycle/LifecycleExtKt$doOnResume$1", "Lcom/arkivanov/essenty/lifecycle/Lifecycle$Callbacks;", "onResume", "", "lifecycle_release"}, k = 1, mv = {2, 1, 0}, xi = 176)
public final class LifecycleExtKt$doOnResume$1 implements Lifecycle.Callbacks {
    final Function0<Unit> $block;
    final boolean $isOneTime;
    final Lifecycle $this_doOnResume;

    public LifecycleExtKt$doOnResume$1(boolean z, Lifecycle lifecycle, Function0<Unit> function0) {
        this.$isOneTime = z;
        this.$this_doOnResume = lifecycle;
        this.$block = function0;
    }

    @Override
    public void onCreate() {
        Lifecycle.Callbacks.DefaultImpls.onCreate(this);
    }

    @Override
    public void onDestroy() {
        Lifecycle.Callbacks.DefaultImpls.onDestroy(this);
    }

    @Override
    public void onPause() {
        Lifecycle.Callbacks.DefaultImpls.onPause(this);
    }

    @Override
    public void onStart() {
        Lifecycle.Callbacks.DefaultImpls.onStart(this);
    }

    @Override
    public void onStop() {
        Lifecycle.Callbacks.DefaultImpls.onStop(this);
    }

    @Override
    public void onResume() {
        if (this.$isOneTime) {
            this.$this_doOnResume.unsubscribe(this);
        }
        this.$block.invoke();
    }
}

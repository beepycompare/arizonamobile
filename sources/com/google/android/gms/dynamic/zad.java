package com.google.android.gms.dynamic;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.Objects;
final class zad implements zah {
    final FrameLayout zaa;
    final LayoutInflater zab;
    final ViewGroup zac;
    final Bundle zad;
    final DeferredLifecycleHelper zae;

    zad(DeferredLifecycleHelper deferredLifecycleHelper, FrameLayout frameLayout, LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.zaa = frameLayout;
        this.zab = layoutInflater;
        this.zac = viewGroup;
        this.zad = bundle;
        Objects.requireNonNull(deferredLifecycleHelper);
        this.zae = deferredLifecycleHelper;
    }

    @Override
    public final int zaa() {
        return 2;
    }

    @Override
    public final void zab(LifecycleDelegate lifecycleDelegate) {
        FrameLayout frameLayout = this.zaa;
        frameLayout.removeAllViews();
        frameLayout.addView(this.zae.zaa().onCreateView(this.zab, this.zac, this.zad));
    }
}

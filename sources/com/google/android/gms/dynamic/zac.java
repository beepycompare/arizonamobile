package com.google.android.gms.dynamic;

import android.os.Bundle;
import java.util.Objects;
final class zac implements zah {
    final Bundle zaa;
    final DeferredLifecycleHelper zab;

    zac(DeferredLifecycleHelper deferredLifecycleHelper, Bundle bundle) {
        this.zaa = bundle;
        Objects.requireNonNull(deferredLifecycleHelper);
        this.zab = deferredLifecycleHelper;
    }

    @Override
    public final int zaa() {
        return 1;
    }

    @Override
    public final void zab(LifecycleDelegate lifecycleDelegate) {
        this.zab.zaa().onCreate(this.zaa);
    }
}

package com.google.android.gms.common.api.internal;

import java.lang.ref.WeakReference;
final class zaay extends zabr {
    private final WeakReference zaa;

    zaay(zaaz zaazVar) {
        this.zaa = new WeakReference(zaazVar);
    }

    @Override
    public final void zaa() {
        zaaz zaazVar = (zaaz) this.zaa.get();
        if (zaazVar == null) {
            return;
        }
        zaazVar.zai();
    }
}

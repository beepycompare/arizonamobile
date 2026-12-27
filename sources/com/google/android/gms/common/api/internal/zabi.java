package com.google.android.gms.common.api.internal;

import java.util.Objects;
final class zabi implements Runnable {
    final zabj zaa;

    zabi(zabj zabjVar) {
        Objects.requireNonNull(zabjVar);
        this.zaa = zabjVar;
    }

    @Override
    public final void run() {
        zabk zabkVar = this.zaa.zaa;
        String name = zabkVar.zaz().getClass().getName();
        String.valueOf(name);
        zabkVar.zaz().disconnect(String.valueOf(name).concat(" disconnecting because it was signed out."));
    }
}

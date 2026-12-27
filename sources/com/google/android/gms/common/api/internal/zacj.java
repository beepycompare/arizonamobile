package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.ConnectionResult;
import java.util.Objects;
final class zacj implements Runnable {
    final zacm zaa;

    zacj(zacm zacmVar) {
        Objects.requireNonNull(zacmVar);
        this.zaa = zacmVar;
    }

    @Override
    public final void run() {
        this.zaa.zaf().zaa(new ConnectionResult(4));
    }
}

package com.google.android.gms.common.api.internal;

import android.app.Dialog;
import java.util.Objects;
final class zan extends zabr {
    final Dialog zaa;
    final zao zab;

    zan(zao zaoVar, Dialog dialog) {
        this.zaa = dialog;
        Objects.requireNonNull(zaoVar);
        this.zab = zaoVar;
    }

    @Override
    public final void zaa() {
        this.zab.zaa.zag();
        Dialog dialog = this.zaa;
        if (dialog.isShowing()) {
            dialog.dismiss();
        }
    }
}

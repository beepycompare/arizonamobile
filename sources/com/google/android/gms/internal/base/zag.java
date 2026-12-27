package com.google.android.gms.internal.base;

import android.graphics.drawable.Drawable;
final class zag extends Drawable.ConstantState {
    int zaa;
    int zab;

    zag(zag zagVar) {
        if (zagVar != null) {
            this.zaa = zagVar.zaa;
            this.zab = zagVar.zab;
        }
    }

    @Override
    public final int getChangingConfigurations() {
        return this.zaa;
    }

    @Override
    public final Drawable newDrawable() {
        return new zah(this);
    }
}

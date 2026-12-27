package com.google.android.gms.internal.measurement;

import java.util.Random;
final class zzys extends ThreadLocal {
    zzys() {
    }

    @Override
    protected final Object initialValue() {
        return new Random();
    }
}

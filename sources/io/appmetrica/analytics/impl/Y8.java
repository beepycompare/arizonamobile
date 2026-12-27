package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ModuleEvent;
public abstract class Y8 {
    public static final int[] f861a;

    static {
        int[] iArr = new int[ModuleEvent.Category.values().length];
        try {
            iArr[ModuleEvent.Category.GENERAL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ModuleEvent.Category.SYSTEM.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f861a = iArr;
    }
}

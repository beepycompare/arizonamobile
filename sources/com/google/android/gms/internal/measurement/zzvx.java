package com.google.android.gms.internal.measurement;

import java.util.WeakHashMap;
final class zzvx extends ThreadLocal {
    zzvx() {
    }

    @Override
    protected final Object initialValue() {
        WeakHashMap weakHashMap;
        WeakHashMap weakHashMap2;
        zzwq zzwqVar = new zzwq(zzrn.zza(Thread.currentThread()));
        Thread currentThread = Thread.currentThread();
        weakHashMap = zzvy.zze;
        synchronized (weakHashMap) {
            weakHashMap2 = zzvy.zze;
            weakHashMap2.put(currentThread, zzwqVar);
        }
        return zzwqVar;
    }
}

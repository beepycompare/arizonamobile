package com.google.android.play.core.splitinstall.internal;

import android.util.Log;
import java.io.File;
final class zzbc implements zzar {
    zzbc() {
    }

    @Override
    public final boolean zza(Object obj, File file, File file2) {
        try {
            return !((Boolean) zzbk.zzf(Class.forName("dalvik.system.DexFile"), "isDexOptNeeded", Boolean.class, String.class, file.getPath())).booleanValue();
        } catch (ClassNotFoundException unused) {
            Log.e("SplitCompat", "Unexpected missing dalvik.system.DexFile.");
            return false;
        }
    }
}

package com.google.android.play.core.splitinstall.internal;

import java.io.File;
final class zzaq implements zzar {
    zzaq() {
    }

    @Override
    public final boolean zza(Object obj, File file, File file2) {
        return new File((String) zzbk.zzg(obj.getClass(), "optimizedPathFor", String.class, File.class, file, File.class, file2)).exists();
    }
}

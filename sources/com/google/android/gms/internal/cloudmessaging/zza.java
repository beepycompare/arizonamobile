package com.google.android.gms.internal.cloudmessaging;

import android.os.Build;
import androidx.compose.runtime.composer.linkbuffer.GroupFlagsKt;
public final class zza {
    public static final int zza;

    static {
        zza = Build.VERSION.SDK_INT >= 31 ? GroupFlagsKt.HasAuxSlotFlag : 0;
    }
}

package androidx.core.os;

import android.os.Build;
public final class BuildCompat$$ExternalSyntheticBackportWithForwarding0 {
    public static int m() {
        return Build.VERSION.SDK_INT < 36 ? Build.VERSION.SDK_INT * 100000 : Build.VERSION.SDK_INT_FULL;
    }
}

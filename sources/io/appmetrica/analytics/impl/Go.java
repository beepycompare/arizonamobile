package io.appmetrica.analytics.impl;

import android.util.SparseArray;
import java.util.HashMap;
public final class Go {
    public static final int[] c = {0, 1, 2, 3};
    public final SparseArray f572a = new SparseArray();
    public int b = 0;

    public Go(int[] iArr) {
        for (int i : iArr) {
            this.f572a.put(i, new HashMap());
        }
    }
}

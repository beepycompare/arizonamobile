package com.google.android.gms.internal.measurement;

import java.util.Comparator;
import java.util.Map;
final class zzaaz implements Comparator {
    zzaaz() {
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        return ((String) ((Map.Entry) obj).getKey()).compareTo((String) ((Map.Entry) obj2).getKey());
    }
}

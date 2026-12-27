package com.google.android.gms.internal.measurement;
enum zzabd {
    BOOLEAN,
    STRING,
    LONG,
    DOUBLE;

    static zzabd zza(Object obj) {
        if (obj instanceof String) {
            return STRING;
        }
        if (obj instanceof Boolean) {
            return BOOLEAN;
        }
        if (obj instanceof Long) {
            return LONG;
        }
        if (obj instanceof Double) {
            return DOUBLE;
        }
        String valueOf = String.valueOf(obj.getClass());
        String.valueOf(valueOf);
        throw new AssertionError("invalid tag type: ".concat(String.valueOf(valueOf)));
    }
}

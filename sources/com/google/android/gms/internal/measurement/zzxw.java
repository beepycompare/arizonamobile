package com.google.android.gms.internal.measurement;

import java.util.Map;
import java.util.Set;
final class zzxw extends zzyl {
    zzxw(String str, Class cls, boolean z) {
        super("tags", cls, false);
    }

    @Override
    public final void zzb(Object obj, zzyk zzykVar) {
        zzabe zzabeVar = (zzabe) obj;
        if (zzabeVar == null) {
            return;
        }
        for (Map.Entry entry : zzabeVar.zzb().entrySet()) {
            if (!((Set) entry.getValue()).isEmpty()) {
                for (Object obj2 : (Set) entry.getValue()) {
                    zzykVar.zza((String) entry.getKey(), obj2);
                }
            } else {
                zzykVar.zza((String) entry.getKey(), null);
            }
        }
    }
}

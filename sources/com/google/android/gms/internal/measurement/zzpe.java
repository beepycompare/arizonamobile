package com.google.android.gms.internal.measurement;

import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Function;
public final class zzpe {
    private final ConcurrentMap zza = new ConcurrentHashMap();

    private zzpe() {
    }

    private final void zzd(zzlk zzlkVar, zzon zzonVar) {
        zzql.zza(zzlkVar.zzc(), new zzqk() {
            @Override
            public final void zza(String str) {
                zzpe.this.zza(str);
            }
        }, new zzqj(this) {
        });
    }

    final void zza(String str) {
        zzoo zzooVar = (zzoo) this.zza.get(str);
        if (zzooVar != null) {
            zzooVar.zzc(zzpc.zza);
        }
    }

    public final boolean zzb(Collection collection) {
        boolean z = false;
        if (collection != null) {
            if (collection.isEmpty()) {
                return false;
            }
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                zzoo zzooVar = (zzoo) this.zza.get((String) it.next());
                if (zzooVar != null) {
                    z |= zzooVar.zzb();
                }
            }
        }
        return z;
    }

    public final zzoo zzc(final zzlk zzlkVar, final zzon zzonVar, String str) {
        final zzpd zzpdVar = new zzpd(null);
        zzoo zzooVar = (zzoo) this.zza.computeIfAbsent(zzonVar.zza(zzlkVar.zzc()), new Function(zzonVar, "", zzpdVar) {
            private final zzon zzb;
            private final zzpd zzc;

            {
                this.zzc = zzpdVar;
            }

            @Override
            public final Object apply(Object obj) {
                String str2 = (String) obj;
                zzoo zzooVar2 = new zzoo(new zzpg(zzlk.this, this.zzb, "", null), null);
                this.zzc.zzb(true);
                return zzooVar2;
            }
        });
        if (zzpdVar.zza()) {
            zzd(zzlkVar, zzonVar);
        }
        return zzooVar;
    }

    zzpe(byte[] bArr) {
    }
}

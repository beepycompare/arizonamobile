package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import com.google.common.hash.Hashing;
import com.google.common.io.BaseEncoding;
import java.io.File;
public final class zzmz {
    private final BaseEncoding zza = BaseEncoding.base64Url();
    private final Supplier zzb;
    private final Supplier zzc;

    public zzmz(final zzacr zzacrVar, final String str, String str2) {
        this.zzb = Suppliers.memoize(new Supplier() {
            @Override
            public final Object get() {
                return zzmz.this.zzb(zzacrVar);
            }
        });
        this.zzc = Suppliers.memoize(new Supplier(str, "") {
            private final String zzb;
            private final String zzc = "";

            @Override
            public final Object get() {
                return zzmz.this.zzc(this.zzb, this.zzc);
            }
        });
    }

    public final File zza() {
        String str = (String) this.zzb.get();
        String str2 = (String) this.zzc.get();
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(str2).length() + 3);
        sb.append(str);
        sb.append("/");
        sb.append(str2);
        sb.append(".pb");
        return new File(sb.toString());
    }

    final String zzb(zzacr zzacrVar) {
        return this.zza.encode(zzacrVar.zzm());
    }

    final String zzc(String str, String str2) {
        return this.zza.encode(Hashing.murmur3_128().newHasher().putBytes(str.getBytes()).putByte((byte) 0).putBytes("".getBytes()).hash().asBytes());
    }
}

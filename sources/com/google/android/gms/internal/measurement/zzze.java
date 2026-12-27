package com.google.android.gms.internal.measurement;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
public final class zzze {
    public static boolean zza(int i, zzyc zzycVar, StringBuilder sb) {
        if (i - 1 == 0 && zzycVar != zzyc.zza) {
            sb.append(zzycVar.zza());
            sb.append('.');
            sb.append(zzycVar.zzb());
            sb.append(AbstractJsonLexerKt.COLON);
            sb.append(zzycVar.zzc());
            return true;
        }
        return false;
    }
}

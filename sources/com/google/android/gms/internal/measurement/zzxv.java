package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
final class zzxv extends zzyl {
    zzxv(String str, Class cls, boolean z) {
        super("group_by", cls, true);
    }

    @Override
    public final void zza(Iterator it, zzyk zzykVar) {
        if (it.hasNext()) {
            Object next = it.next();
            if (!it.hasNext()) {
                zzykVar.zza(zzd(), next);
                return;
            }
            StringBuilder sb = new StringBuilder("[");
            sb.append(next);
            do {
                sb.append(AbstractJsonLexerKt.COMMA);
                sb.append(it.next());
            } while (it.hasNext());
            String zzd = zzd();
            sb.append(AbstractJsonLexerKt.END_LIST);
            zzykVar.zza(zzd, sb.toString());
        }
    }
}

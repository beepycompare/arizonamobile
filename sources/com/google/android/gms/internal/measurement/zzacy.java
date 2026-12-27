package com.google.android.gms.internal.measurement;

import java.io.IOException;
public final class zzacy extends IOException {
    zzacy() {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.");
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    zzacy(long r2, long r4, int r6, java.lang.Throwable r7) {
        /*
            r1 = this;
            java.util.Locale r0 = java.util.Locale.US
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            java.lang.Long r3 = java.lang.Long.valueOf(r4)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r6)
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r3, r4}
            java.lang.String r3 = "Pos: %d, limit: %d, len: %d"
            java.lang.String r2 = java.lang.String.format(r0, r3, r2)
            java.lang.String.valueOf(r2)
            java.lang.String r2 = java.lang.String.valueOf(r2)
            java.lang.String r3 = "CodedOutputStream was writing to a flat byte array and ran out of space.: "
            java.lang.String r2 = r3.concat(r2)
            r1.<init>(r2, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzacy.<init>(long, long, int, java.lang.Throwable):void");
    }

    zzacy(Throwable th) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.", th);
    }
}

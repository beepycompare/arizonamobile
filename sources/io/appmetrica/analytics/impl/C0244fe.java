package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.backport.Function;
public final class C0244fe implements Function {
    public final C0296he f984a;
    public final C0218ee b;

    public C0244fe(C0296he c0296he, C0218ee c0218ee) {
        this.f984a = c0296he;
        this.b = c0218ee;
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String apply(java.io.File r4) {
        /*
            r3 = this;
            r0 = 0
            java.lang.String r4 = r4.getAbsolutePath()     // Catch: java.lang.Throwable -> L41
            if (r4 == 0) goto L1d
            java.io.File r1 = new java.io.File     // Catch: java.lang.Throwable -> L41
            r1.<init>(r4)     // Catch: java.lang.Throwable -> L41
            java.io.FileInputStream r4 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L19
            r4.<init>(r1)     // Catch: java.lang.Throwable -> L19
            byte[] r1 = kotlin.io.ByteStreamsKt.readBytes(r4)     // Catch: java.lang.Throwable -> L1a
            io.appmetrica.analytics.impl.Oo.a(r4)     // Catch: java.lang.Throwable -> L41
            goto L1e
        L19:
            r4 = r0
        L1a:
            io.appmetrica.analytics.impl.Oo.a(r4)     // Catch: java.lang.Throwable -> L41
        L1d:
            r1 = r0
        L1e:
            if (r1 == 0) goto L41
            int r4 = r1.length     // Catch: java.lang.Throwable -> L41
            if (r4 != 0) goto L25
            r4 = 1
            goto L26
        L25:
            r4 = 0
        L26:
            if (r4 != 0) goto L29
            goto L2a
        L29:
            r1 = r0
        L2a:
            if (r1 == 0) goto L41
            io.appmetrica.analytics.impl.ee r4 = r3.b     // Catch: java.lang.Throwable -> L41
            io.appmetrica.analytics.impl.ke r2 = new io.appmetrica.analytics.impl.ke     // Catch: java.lang.Throwable -> L41
            io.appmetrica.analytics.impl.he r3 = r3.f984a     // Catch: java.lang.Throwable -> L41
            r2.<init>(r1, r3)     // Catch: java.lang.Throwable -> L41
            io.appmetrica.analytics.impl.l6 r3 = r4.fromModel(r2)     // Catch: java.lang.Throwable -> L41
            byte[] r3 = io.appmetrica.analytics.protobuf.nano.MessageNano.toByteArray(r3)     // Catch: java.lang.Throwable -> L41
            java.lang.String r0 = io.appmetrica.analytics.coreutils.internal.io.Base64Utils.compressBase64(r3)     // Catch: java.lang.Throwable -> L41
        L41:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C0244fe.apply(java.io.File):java.lang.String");
    }
}

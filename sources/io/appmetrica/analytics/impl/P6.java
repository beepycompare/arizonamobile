package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus;
import io.appmetrica.analytics.internal.IdentifiersResult;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt;
public final class P6 {
    public final C0666vm f720a = new C0666vm();
    public Map b = MapsKt.emptyMap();
    public Map c = MapsKt.emptyMap();
    public IdentifiersResult d;

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void a(io.appmetrica.analytics.internal.IdentifiersResult r9) {
        /*
            r8 = this;
            monitor-enter(r8)
            io.appmetrica.analytics.internal.IdentifiersResult r0 = r8.d     // Catch: java.lang.Throwable -> Lee
            r1 = 0
            if (r0 == 0) goto L9
            java.lang.String r0 = r0.id     // Catch: java.lang.Throwable -> Lee
            goto La
        L9:
            r0 = r1
        La:
            if (r0 == 0) goto L1f
            int r0 = r0.length()     // Catch: java.lang.Throwable -> Lee
            if (r0 != 0) goto L13
            goto L1f
        L13:
            java.lang.String r0 = r9.id     // Catch: java.lang.Throwable -> Lee
            if (r0 == 0) goto Lec
            int r0 = r0.length()     // Catch: java.lang.Throwable -> Lee
            if (r0 != 0) goto L1f
            goto Lec
        L1f:
            r8.d = r9     // Catch: java.lang.Throwable -> Lee
            java.lang.String r0 = r9.id     // Catch: java.lang.Throwable -> Lee
            if (r0 != 0) goto L27
            r2 = r1
            goto L54
        L27:
            java.util.HashMap r2 = new java.util.HashMap     // Catch: java.lang.Throwable -> Lee
            r2.<init>()     // Catch: java.lang.Throwable -> Lee
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L54
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L54
            java.util.Iterator r0 = r3.keys()     // Catch: java.lang.Throwable -> L54
        L35:
            boolean r4 = r0.hasNext()     // Catch: java.lang.Throwable -> L54
            if (r4 == 0) goto L54
            java.lang.Object r4 = r0.next()     // Catch: java.lang.Throwable -> L54
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Throwable -> L54
            org.json.JSONArray r5 = new org.json.JSONArray     // Catch: java.lang.Throwable -> L35
            java.lang.String r6 = r3.optString(r4)     // Catch: java.lang.Throwable -> L35
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L35
            java.util.ArrayList r5 = io.appmetrica.analytics.impl.Ib.a(r5)     // Catch: java.lang.Throwable -> L35
            if (r5 == 0) goto L35
            r2.put(r4, r5)     // Catch: java.lang.Throwable -> L35
            goto L35
        L54:
            if (r2 == 0) goto L9f
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap     // Catch: java.lang.Throwable -> Lee
            int r3 = r2.size()     // Catch: java.lang.Throwable -> Lee
            int r3 = kotlin.collections.MapsKt.mapCapacity(r3)     // Catch: java.lang.Throwable -> Lee
            r0.<init>(r3)     // Catch: java.lang.Throwable -> Lee
            java.util.Set r2 = r2.entrySet()     // Catch: java.lang.Throwable -> Lee
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> Lee
        L6b:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Throwable -> Lee
            if (r3 == 0) goto La3
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Throwable -> Lee
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3     // Catch: java.lang.Throwable -> Lee
            java.lang.Object r4 = r3.getKey()     // Catch: java.lang.Throwable -> Lee
            io.appmetrica.analytics.internal.IdentifiersResult r5 = new io.appmetrica.analytics.internal.IdentifiersResult     // Catch: java.lang.Throwable -> Lee
            java.lang.Object r3 = r3.getValue()     // Catch: java.lang.Throwable -> Lee
            java.util.List r3 = (java.util.List) r3     // Catch: java.lang.Throwable -> Lee
            boolean r6 = io.appmetrica.analytics.impl.Oo.a(r3)     // Catch: java.lang.Throwable -> Lee
            if (r6 == 0) goto L8b
            r6 = r1
            goto L90
        L8b:
            org.json.JSONArray r6 = new org.json.JSONArray     // Catch: java.lang.Throwable -> Lee
            r6.<init>(r3)     // Catch: java.lang.Throwable -> Lee
        L90:
            java.lang.String r3 = java.lang.String.valueOf(r6)     // Catch: java.lang.Throwable -> Lee
            io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus r6 = r9.status     // Catch: java.lang.Throwable -> Lee
            java.lang.String r7 = r9.errorExplanation     // Catch: java.lang.Throwable -> Lee
            r5.<init>(r3, r6, r7)     // Catch: java.lang.Throwable -> Lee
            r0.put(r4, r5)     // Catch: java.lang.Throwable -> Lee
            goto L6b
        L9f:
            java.util.Map r0 = kotlin.collections.MapsKt.emptyMap()     // Catch: java.lang.Throwable -> Lee
        La3:
            r8.c = r0     // Catch: java.lang.Throwable -> Lee
            java.util.LinkedHashMap r9 = new java.util.LinkedHashMap     // Catch: java.lang.Throwable -> Lee
            int r2 = r0.size()     // Catch: java.lang.Throwable -> Lee
            int r2 = kotlin.collections.MapsKt.mapCapacity(r2)     // Catch: java.lang.Throwable -> Lee
            r9.<init>(r2)     // Catch: java.lang.Throwable -> Lee
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> Lee
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> Lee
        Lba:
            boolean r2 = r0.hasNext()     // Catch: java.lang.Throwable -> Lee
            if (r2 == 0) goto Lea
            java.lang.Object r2 = r0.next()     // Catch: java.lang.Throwable -> Lee
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2     // Catch: java.lang.Throwable -> Lee
            java.lang.Object r3 = r2.getKey()     // Catch: java.lang.Throwable -> Lee
            java.lang.Object r2 = r2.getValue()     // Catch: java.lang.Throwable -> Lee
            io.appmetrica.analytics.internal.IdentifiersResult r2 = (io.appmetrica.analytics.internal.IdentifiersResult) r2     // Catch: java.lang.Throwable -> Lee
            java.lang.String r2 = r2.id     // Catch: java.lang.Throwable -> Lee
            if (r2 != 0) goto Ld5
            goto Ldf
        Ld5:
            org.json.JSONArray r4 = new org.json.JSONArray     // Catch: java.lang.Throwable -> Ldf
            r4.<init>(r2)     // Catch: java.lang.Throwable -> Ldf
            java.util.ArrayList r2 = io.appmetrica.analytics.impl.Ib.a(r4)     // Catch: java.lang.Throwable -> Ldf
            goto Le0
        Ldf:
            r2 = r1
        Le0:
            if (r2 != 0) goto Le6
            java.util.List r2 = kotlin.collections.CollectionsKt.emptyList()     // Catch: java.lang.Throwable -> Lee
        Le6:
            r9.put(r3, r2)     // Catch: java.lang.Throwable -> Lee
            goto Lba
        Lea:
            r8.b = r9     // Catch: java.lang.Throwable -> Lee
        Lec:
            monitor-exit(r8)
            return
        Lee:
            r9 = move-exception
            monitor-exit(r8)     // Catch: java.lang.Throwable -> Lee
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.P6.a(io.appmetrica.analytics.internal.IdentifiersResult):void");
    }

    public final synchronized void a(List list, HashMap hashMap) {
        IdentifierStatus identifierStatus;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            List list2 = (List) this.b.get(str);
            if (list2 != null && !list2.isEmpty()) {
                linkedHashMap.put(str, list2);
            }
        }
        C0666vm c0666vm = this.f720a;
        String a2 = Ib.a((Map) linkedHashMap);
        IdentifiersResult identifiersResult = this.d;
        if (identifiersResult == null || (identifierStatus = identifiersResult.status) == null) {
            identifierStatus = IdentifierStatus.UNKNOWN;
        }
        hashMap.put("appmetrica_custom_sdk_hosts", c0666vm.a(new IdentifiersResult(a2, identifierStatus, identifiersResult != null ? identifiersResult.errorExplanation : null)));
    }
}

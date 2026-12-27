package io.appmetrica.analytics.remotepermissions.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import io.appmetrica.analytics.remotepermissions.internal.config.FeatureConfig;
import java.util.ArrayList;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.text.Charsets;
public final class b implements ProtobufConverter {
    @Override
    public final e fromModel(FeatureConfig featureConfig) {
        e eVar = new e();
        Set<String> permittedPermissions = featureConfig.getPermittedPermissions();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(permittedPermissions, 10));
        for (String str : permittedPermissions) {
            arrayList.add(str.getBytes(Charsets.UTF_8));
        }
        eVar.f1429a = (byte[][]) arrayList.toArray(new byte[0]);
        return eVar;
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.appmetrica.analytics.remotepermissions.internal.config.FeatureConfig toModel(io.appmetrica.analytics.remotepermissions.impl.e r6) {
        /*
            r5 = this;
            byte[][] r5 = r6.f1429a
            if (r5 == 0) goto L23
            java.util.ArrayList r6 = new java.util.ArrayList
            int r0 = r5.length
            r6.<init>(r0)
            int r0 = r5.length
            r1 = 0
        Lc:
            if (r1 >= r0) goto L1d
            r2 = r5[r1]
            java.lang.String r3 = new java.lang.String
            java.nio.charset.Charset r4 = kotlin.text.Charsets.UTF_8
            r3.<init>(r2, r4)
            r6.add(r3)
            int r1 = r1 + 1
            goto Lc
        L1d:
            java.util.Set r5 = kotlin.collections.CollectionsKt.toSet(r6)
            if (r5 != 0) goto L27
        L23:
            java.util.Set r5 = kotlin.collections.SetsKt.emptySet()
        L27:
            io.appmetrica.analytics.remotepermissions.internal.config.FeatureConfig r6 = new io.appmetrica.analytics.remotepermissions.internal.config.FeatureConfig
            r6.<init>(r5)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.remotepermissions.impl.b.toModel(io.appmetrica.analytics.remotepermissions.impl.e):io.appmetrica.analytics.remotepermissions.internal.config.FeatureConfig");
    }
}

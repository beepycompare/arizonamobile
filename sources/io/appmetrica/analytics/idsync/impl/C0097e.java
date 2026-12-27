package io.appmetrica.analytics.idsync.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import io.appmetrica.analytics.idsync.internal.model.IdSyncConfig;
import java.util.ArrayList;
public final class C0097e implements ProtobufConverter {
    public final C f426a = new C();

    @Override
    public final m fromModel(IdSyncConfig idSyncConfig) {
        m mVar = new m();
        mVar.f434a = idSyncConfig.getEnabled();
        l lVar = new l();
        lVar.f433a = idSyncConfig.getLaunchDelay();
        int size = idSyncConfig.getRequests().size();
        k[] kVarArr = new k[size];
        for (int i = 0; i < size; i++) {
            kVarArr[i] = this.f426a.fromModel(idSyncConfig.getRequests().get(i));
        }
        lVar.b = kVarArr;
        mVar.b = lVar;
        return mVar;
    }

    @Override
    public final IdSyncConfig toModel(m mVar) {
        l lVar = mVar.b;
        if (lVar == null) {
            lVar = new l();
        }
        boolean z = mVar.f434a;
        long j = lVar.f433a;
        k[] kVarArr = lVar.b;
        ArrayList arrayList = new ArrayList(kVarArr.length);
        for (k kVar : kVarArr) {
            arrayList.add(this.f426a.toModel(kVar));
        }
        return new IdSyncConfig(z, j, arrayList);
    }
}

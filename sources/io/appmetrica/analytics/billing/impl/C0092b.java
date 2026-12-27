package io.appmetrica.analytics.billing.impl;

import io.appmetrica.analytics.billinginterface.internal.BillingInfo;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
public final class C0092b implements ProtobufConverter {
    public final i f264a;

    public C0092b() {
        this(null, 1, null);
    }

    @Override
    public final d fromModel(C0091a c0091a) {
        d dVar = new d();
        List<BillingInfo> list = c0091a.f263a;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (BillingInfo billingInfo : list) {
            arrayList.add(this.f264a.fromModel(billingInfo));
        }
        dVar.f266a = (c[]) arrayList.toArray(new c[0]);
        dVar.b = c0091a.b;
        return dVar;
    }

    public C0092b(i iVar) {
        this.f264a = iVar;
    }

    public C0092b(i iVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new i() : iVar);
    }

    @Override
    public final C0091a toModel(d dVar) {
        c[] cVarArr = dVar.f266a;
        ArrayList arrayList = new ArrayList(cVarArr.length);
        for (c cVar : cVarArr) {
            arrayList.add(this.f264a.toModel(cVar));
        }
        return new C0091a(arrayList, dVar.b);
    }
}

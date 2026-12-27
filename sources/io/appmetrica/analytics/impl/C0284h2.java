package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import io.appmetrica.analytics.coreapi.internal.permission.PermissionState;
import java.util.ArrayList;
public final class C0284h2 implements ProtobufConverter {
    public final I2 f1013a;

    public C0284h2() {
        this(new I2());
    }

    @Override
    public final C0361k2 fromModel(C0258g2 c0258g2) {
        C0361k2 c0361k2 = new C0361k2();
        c0361k2.f1068a = new C0335j2[c0258g2.f997a.size()];
        int i = 0;
        int i2 = 0;
        for (PermissionState permissionState : c0258g2.f997a) {
            C0335j2[] c0335j2Arr = c0361k2.f1068a;
            C0335j2 c0335j2 = new C0335j2();
            c0335j2.f1051a = permissionState.name;
            c0335j2.b = permissionState.granted;
            c0335j2Arr[i2] = c0335j2;
            i2++;
        }
        K2 k2 = c0258g2.b;
        if (k2 != null) {
            c0361k2.b = this.f1013a.fromModel(k2);
        }
        c0361k2.c = new String[c0258g2.c.size()];
        for (String str : c0258g2.c) {
            c0361k2.c[i] = str;
            i++;
        }
        return c0361k2;
    }

    public C0284h2(I2 i2) {
        this.f1013a = i2;
    }

    @Override
    public final C0258g2 toModel(C0361k2 c0361k2) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = 0;
        while (true) {
            C0335j2[] c0335j2Arr = c0361k2.f1068a;
            if (i2 >= c0335j2Arr.length) {
                break;
            }
            C0335j2 c0335j2 = c0335j2Arr[i2];
            arrayList.add(new PermissionState(c0335j2.f1051a, c0335j2.b));
            i2++;
        }
        C0310i2 c0310i2 = c0361k2.b;
        K2 model = c0310i2 != null ? this.f1013a.toModel(c0310i2) : null;
        ArrayList arrayList2 = new ArrayList();
        while (true) {
            String[] strArr = c0361k2.c;
            if (i < strArr.length) {
                arrayList2.add(strArr[i]);
                i++;
            } else {
                return new C0258g2(arrayList, model, arrayList2);
            }
        }
    }
}

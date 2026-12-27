package io.appmetrica.analytics.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
public final class E3 implements Do {
    @Override
    public final List<I3> invoke(List<I3> list, I3 i3) {
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (I3 i32 : list) {
                EnumC0393l8 enumC0393l8 = i32.b;
                EnumC0393l8 enumC0393l82 = i3.b;
                if (enumC0393l8 == enumC0393l82) {
                    if (enumC0393l82 == EnumC0393l8.d) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : list) {
                            if (((I3) obj).b != EnumC0393l8.d) {
                                arrayList.add(obj);
                            }
                        }
                        return CollectionsKt.plus((Collection<? extends I3>) arrayList, i3);
                    }
                    return null;
                }
            }
        }
        return CollectionsKt.plus((Collection<? extends I3>) list, i3);
    }
}

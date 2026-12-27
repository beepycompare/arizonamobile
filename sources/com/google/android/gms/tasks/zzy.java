package com.google.android.gms.tasks;

import java.util.ArrayList;
import java.util.Collection;
final class zzy implements Continuation {
    final Collection zza;

    zzy(Collection collection) {
        this.zza = collection;
    }

    @Override
    public final Object then(Task task) throws Exception {
        ArrayList arrayList = new ArrayList();
        for (Task task2 : this.zza) {
            arrayList.add(task2.getResult());
        }
        return arrayList;
    }
}

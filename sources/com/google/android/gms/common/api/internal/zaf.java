package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class zaf extends zad {
    public final zacd zab;

    public zaf(zacd zacdVar, TaskCompletionSource taskCompletionSource) {
        super(3, taskCompletionSource);
        this.zab = zacdVar;
    }

    @Override
    public final Feature[] zaa(zabk zabkVar) {
        return this.zab.zaa.getRequiredFeatures();
    }

    @Override
    public final boolean zab(zabk zabkVar) {
        return this.zab.zaa.zaa();
    }

    @Override
    public final int zac(zabk zabkVar) {
        return this.zab.zaa.zab();
    }

    @Override
    public final void zaf(zaaa zaaaVar, boolean z) {
    }

    @Override
    public final void zah(zabk zabkVar) throws RemoteException {
        zacd zacdVar = this.zab;
        RegisterListenerMethod registerListenerMethod = zacdVar.zaa;
        registerListenerMethod.registerListener(zabkVar.zaf(), this.zaa);
        ListenerHolder.ListenerKey listenerKey = registerListenerMethod.getListenerKey();
        if (listenerKey != null) {
            zabkVar.zag().put(listenerKey, zacdVar);
        }
    }
}

package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class zah extends zad {
    public final ListenerHolder.ListenerKey zab;

    public zah(ListenerHolder.ListenerKey listenerKey, TaskCompletionSource taskCompletionSource) {
        super(4, taskCompletionSource);
        this.zab = listenerKey;
    }

    @Override
    public final Feature[] zaa(zabk zabkVar) {
        zacd zacdVar = (zacd) zabkVar.zag().get(this.zab);
        if (zacdVar == null) {
            return null;
        }
        return zacdVar.zaa.getRequiredFeatures();
    }

    @Override
    public final boolean zab(zabk zabkVar) {
        zacd zacdVar = (zacd) zabkVar.zag().get(this.zab);
        return zacdVar != null && zacdVar.zaa.zaa();
    }

    @Override
    public final int zac(zabk zabkVar) {
        zacd zacdVar = (zacd) zabkVar.zag().get(this.zab);
        if (zacdVar != null) {
            return zacdVar.zaa.zab();
        }
        return -1;
    }

    @Override
    public final void zaf(zaaa zaaaVar, boolean z) {
    }

    @Override
    public final void zah(zabk zabkVar) throws RemoteException {
        zacd zacdVar = (zacd) zabkVar.zag().remove(this.zab);
        if (zacdVar != null) {
            zacdVar.zab.unregisterListener(zabkVar.zaf(), this.zaa);
            zacdVar.zaa.clearListener();
            return;
        }
        this.zaa.trySetResult(false);
    }
}

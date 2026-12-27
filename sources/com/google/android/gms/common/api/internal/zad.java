package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
abstract class zad extends zac {
    protected final TaskCompletionSource zaa;

    public zad(int i, TaskCompletionSource taskCompletionSource) {
        super(i);
        this.zaa = taskCompletionSource;
    }

    @Override
    public final void zad(Status status) {
        this.zaa.trySetException(new ApiException(status));
    }

    @Override
    public final void zae(Exception exc) {
        this.zaa.trySetException(exc);
    }

    @Override
    public void zaf(zaaa zaaaVar, boolean z) {
    }

    @Override
    public final void zag(zabk zabkVar) throws DeadObjectException {
        try {
            zah(zabkVar);
        } catch (DeadObjectException e) {
            zad(zai.zai(e));
            throw e;
        } catch (RemoteException e2) {
            zad(zai.zai(e2));
        } catch (RuntimeException e3) {
            this.zaa.trySetException(e3);
        }
    }

    protected abstract void zah(zabk zabkVar) throws RemoteException;
}

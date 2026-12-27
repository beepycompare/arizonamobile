package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class zag extends zac {
    private final TaskApiCall zaa;
    private final TaskCompletionSource zab;
    private final StatusExceptionMapper zad;

    public zag(int i, TaskApiCall taskApiCall, TaskCompletionSource taskCompletionSource, StatusExceptionMapper statusExceptionMapper) {
        super(i);
        this.zab = taskCompletionSource;
        this.zaa = taskApiCall;
        this.zad = statusExceptionMapper;
        if (i == 2 && taskApiCall.shouldAutoResolveMissingFeatures()) {
            throw new IllegalArgumentException("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
        }
    }

    @Override
    public final Feature[] zaa(zabk zabkVar) {
        return this.zaa.zaa();
    }

    @Override
    public final boolean zab(zabk zabkVar) {
        return this.zaa.shouldAutoResolveMissingFeatures();
    }

    @Override
    public final int zac(zabk zabkVar) {
        return this.zaa.zab();
    }

    @Override
    public final void zad(Status status) {
        this.zab.trySetException(this.zad.getException(status));
    }

    @Override
    public final void zae(Exception exc) {
        this.zab.trySetException(exc);
    }

    @Override
    public final void zaf(zaaa zaaaVar, boolean z) {
        zaaaVar.zab(this.zab, z);
    }

    @Override
    public final void zag(zabk zabkVar) throws DeadObjectException {
        try {
            this.zaa.doExecute(zabkVar.zaf(), this.zab);
        } catch (DeadObjectException e) {
            throw e;
        } catch (RemoteException e2) {
            zad(zai.zai(e2));
        } catch (RuntimeException e3) {
            this.zab.trySetException(e3);
        }
    }
}

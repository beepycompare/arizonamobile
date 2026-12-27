package com.google.android.gms.internal.measurement;

import android.os.IBinder;
import android.os.RemoteException;
public final class zzct extends zzbl implements zzcv {
    zzct(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IDynamiteUploadBatchesCallback");
    }

    @Override
    public final void zze() throws RemoteException {
        zzd(2, zza());
    }
}

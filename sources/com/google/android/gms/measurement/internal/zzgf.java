package com.google.android.gms.measurement.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
public final class zzgf extends com.google.android.gms.internal.measurement.zzbl implements zzgh {
    zzgf(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.internal.IUploadBatchesCallback");
    }

    @Override
    public final void zze(zzoq zzoqVar) throws RemoteException {
        Parcel zza = zza();
        com.google.android.gms.internal.measurement.zzbn.zzc(zza, zzoqVar);
        zzd(2, zza);
    }
}

package com.google.android.gms.internal.measurement;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
public abstract class zzkp extends zzbm implements zzkq {
    public zzkp() {
        super("com.google.android.gms.phenotype.internal.IGetStorageInfoCallbacks");
    }

    @Override
    protected final boolean zza(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i == 2) {
            byte[] createByteArray = parcel.createByteArray();
            zzbn.zzf(parcel);
            zzb((Status) zzbn.zzb(parcel, Status.CREATOR), createByteArray);
            return true;
        }
        return false;
    }
}

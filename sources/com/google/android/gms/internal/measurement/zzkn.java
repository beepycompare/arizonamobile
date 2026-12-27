package com.google.android.gms.internal.measurement;

import android.os.Parcel;
import android.os.RemoteException;
public abstract class zzkn extends zzbm implements zzko {
    public zzkn() {
        super("com.google.android.gms.phenotype.internal.IFlagUpdateListener");
    }

    @Override
    protected final boolean zza(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i == 2) {
            byte[] createByteArray = parcel.createByteArray();
            zzbn.zzf(parcel);
            zzb(createByteArray);
            return true;
        }
        return false;
    }
}

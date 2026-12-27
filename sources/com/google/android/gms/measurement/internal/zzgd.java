package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.RemoteException;
import java.util.ArrayList;
public abstract class zzgd extends com.google.android.gms.internal.measurement.zzbm implements zzge {
    public zzgd() {
        super("com.google.android.gms.measurement.internal.ITriggerUrisCallback");
    }

    @Override
    protected final boolean zza(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i == 2) {
            ArrayList createTypedArrayList = parcel.createTypedArrayList(zzoh.CREATOR);
            com.google.android.gms.internal.measurement.zzbn.zzf(parcel);
            zze(createTypedArrayList);
            return true;
        }
        return false;
    }
}

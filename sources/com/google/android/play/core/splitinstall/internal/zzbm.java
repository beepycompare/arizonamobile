package com.google.android.play.core.splitinstall.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;
public final class zzbm extends zzk implements zzbo {
    zzbm(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.splitinstall.protocol.ISplitInstallService");
    }

    @Override
    public final void zzc(String str, int i, Bundle bundle, zzbq zzbqVar) throws RemoteException {
        Parcel zza = zza();
        zza.writeString(str);
        zza.writeInt(i);
        zzm.zzc(zza, bundle);
        zza.writeStrongBinder(zzbqVar);
        zzb(4, zza);
    }

    @Override
    public final void zzd(String str, List list, Bundle bundle, zzbq zzbqVar) throws RemoteException {
        Parcel zza = zza();
        zza.writeString(str);
        zza.writeTypedList(list);
        zzm.zzc(zza, bundle);
        zza.writeStrongBinder(zzbqVar);
        zzb(8, zza);
    }

    @Override
    public final void zze(String str, List list, Bundle bundle, zzbq zzbqVar) throws RemoteException {
        Parcel zza = zza();
        zza.writeString(str);
        zza.writeTypedList(list);
        zzm.zzc(zza, bundle);
        zza.writeStrongBinder(zzbqVar);
        zzb(13, zza);
    }

    @Override
    public final void zzf(String str, List list, Bundle bundle, zzbq zzbqVar) throws RemoteException {
        Parcel zza = zza();
        zza.writeString(str);
        zza.writeTypedList(list);
        zzm.zzc(zza, bundle);
        zza.writeStrongBinder(zzbqVar);
        zzb(14, zza);
    }

    @Override
    public final void zzg(String str, List list, Bundle bundle, zzbq zzbqVar) throws RemoteException {
        Parcel zza = zza();
        zza.writeString(str);
        zza.writeTypedList(list);
        zzm.zzc(zza, bundle);
        zza.writeStrongBinder(zzbqVar);
        zzb(7, zza);
    }

    @Override
    public final void zzh(String str, int i, zzbq zzbqVar) throws RemoteException {
        Parcel zza = zza();
        zza.writeString(str);
        zza.writeInt(i);
        int i2 = zzm.zza;
        zza.writeStrongBinder(zzbqVar);
        zzb(5, zza);
    }

    @Override
    public final void zzi(String str, zzbq zzbqVar) throws RemoteException {
        Parcel zza = zza();
        zza.writeString(str);
        int i = zzm.zza;
        zza.writeStrongBinder(zzbqVar);
        zzb(6, zza);
    }

    @Override
    public final void zzj(String str, List list, Bundle bundle, zzbq zzbqVar) throws RemoteException {
        Parcel zza = zza();
        zza.writeString(str);
        zza.writeTypedList(list);
        zzm.zzc(zza, bundle);
        zza.writeStrongBinder(zzbqVar);
        zzb(2, zza);
    }
}

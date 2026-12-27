package com.google.android.play.core.splitinstall;
final class zzw implements Runnable {
    final SplitInstallSessionState zza;
    final int zzb;
    final int zzc;
    final zzx zzd;

    zzw(zzx zzxVar, SplitInstallSessionState splitInstallSessionState, int i, int i2) {
        this.zzd = zzxVar;
        this.zza = splitInstallSessionState;
        this.zzb = i;
        this.zzc = i2;
    }

    @Override
    public final void run() {
        zzx zzxVar = this.zzd;
        SplitInstallSessionState splitInstallSessionState = this.zza;
        zzxVar.zzk(new zza(splitInstallSessionState.sessionId(), this.zzb, this.zzc, splitInstallSessionState.bytesDownloaded(), splitInstallSessionState.totalBytesToDownload(), splitInstallSessionState.zzb(), splitInstallSessionState.zza(), splitInstallSessionState.resolutionIntent(), splitInstallSessionState.zzc()));
    }
}

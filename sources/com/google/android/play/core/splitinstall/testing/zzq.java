package com.google.android.play.core.splitinstall.testing;

import java.util.List;
final class zzq implements com.google.android.play.core.splitinstall.zzf {
    final List zza;
    final List zzb;
    final long zzc;
    final boolean zzd;
    final List zze;
    final FakeSplitInstallManager zzf;

    zzq(FakeSplitInstallManager fakeSplitInstallManager, List list, List list2, long j, boolean z, List list3) {
        this.zzf = fakeSplitInstallManager;
        this.zza = list;
        this.zzb = list2;
        this.zzc = j;
        this.zzd = z;
        this.zze = list3;
    }

    @Override
    public final void zza() {
        this.zzf.zzr(this.zza, this.zzb, this.zzc);
    }

    @Override
    public final void zzb(int i) {
        this.zzf.zzs(6, i, null, null, null, null, null);
    }

    @Override
    public final void zzc() {
        if (this.zzd) {
            return;
        }
        this.zzf.zzp(this.zze, this.zza, this.zzb, this.zzc, true);
    }
}

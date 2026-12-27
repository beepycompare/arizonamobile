package com.google.android.play.core.appupdate;
final class zzx extends AppUpdateOptions {
    private final int zza;
    private final boolean zzb;

    zzx(int i, boolean z, zzw zzwVar) {
        this.zza = i;
        this.zzb = z;
    }

    @Override
    public final boolean allowAssetPackDeletion() {
        return this.zzb;
    }

    @Override
    public final int appUpdateType() {
        return this.zza;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AppUpdateOptions) {
            AppUpdateOptions appUpdateOptions = (AppUpdateOptions) obj;
            if (this.zza == appUpdateOptions.appUpdateType() && this.zzb == appUpdateOptions.allowAssetPackDeletion()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (true != this.zzb ? 1237 : 1231) ^ ((this.zza ^ 1000003) * 1000003);
    }

    public final String toString() {
        int i = this.zza;
        boolean z = this.zzb;
        return "AppUpdateOptions{appUpdateType=" + i + ", allowAssetPackDeletion=" + z + "}";
    }
}

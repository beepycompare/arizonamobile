package com.google.android.play.core.splitinstall.testing;

import java.util.Map;
final class zzc extends zzv {
    private final Integer zzb;
    private final Map zzc;

    zzc(Integer num, Map map, zzb zzbVar) {
        this.zzb = num;
        this.zzc = map;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzv) {
            zzv zzvVar = (zzv) obj;
            Integer num = this.zzb;
            if (num != null ? num.equals(zzvVar.zza()) : zzvVar.zza() == null) {
                if (this.zzc.equals(zzvVar.zzb())) {
                    return true;
                }
            }
        }
        return false;
    }

    public final String toString() {
        Integer num = this.zzb;
        String valueOf = String.valueOf(this.zzc);
        return "LocalTestingConfig{defaultSplitInstallErrorCode=" + num + ", splitInstallErrorCodeByModule=" + valueOf + "}";
    }

    @Override
    public final Integer zza() {
        return this.zzb;
    }

    @Override
    public final Map zzb() {
        return this.zzc;
    }

    public final int hashCode() {
        Integer num = this.zzb;
        return this.zzc.hashCode() ^ (((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003);
    }
}

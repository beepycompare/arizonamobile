package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.gms.common.internal.Preconditions;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
public final class zzmb extends zzg {
    protected zzlu zza;
    private volatile zzlu zzb;
    private volatile zzlu zzc;
    private final Map zzd;
    private com.google.android.gms.internal.measurement.zzdd zze;
    private volatile boolean zzf;
    private volatile zzlu zzg;
    private zzlu zzh;
    private boolean zzi;
    private final Object zzj;

    public zzmb(zzic zzicVar) {
        super(zzicVar);
        this.zzj = new Object();
        this.zzd = new ConcurrentHashMap();
    }

    private final void zzx(String str, zzlu zzluVar, boolean z) {
        zzlu zzluVar2 = zzluVar;
        zzlu zzluVar3 = this.zzb == null ? this.zzc : this.zzb;
        if (zzluVar2.zzb == null) {
            zzluVar2 = new zzlu(zzluVar2.zza, str != null ? zzi(str, "Activity") : null, zzluVar2.zzc, zzluVar2.zze, zzluVar2.zzf, zzluVar2.zzg);
        }
        this.zzc = this.zzb;
        this.zzb = zzluVar2;
        zzic zzicVar = this.zzu;
        zzicVar.zzaX().zzj(new zzlw(this, zzluVar2, zzluVar3, zzicVar.zzba().elapsedRealtime(), z));
    }

    private final void zzy(zzlu zzluVar, boolean z, long j) {
        zzic zzicVar = this.zzu;
        zzic zzicVar2 = this.zzu;
        zzicVar2.zzw().zzc(zzicVar.zzba().elapsedRealtime());
        if (!zzicVar2.zzh().zzb.zzd(zzluVar != null && zzluVar.zzd, z, j) || zzluVar == null) {
            return;
        }
        zzluVar.zzd = false;
    }

    private final zzlu zzz(com.google.android.gms.internal.measurement.zzdd zzddVar) {
        Preconditions.checkNotNull(zzddVar);
        Integer valueOf = Integer.valueOf(zzddVar.zza);
        Map map = this.zzd;
        zzlu zzluVar = (zzlu) map.get(valueOf);
        if (zzluVar == null) {
            zzlu zzluVar2 = new zzlu(null, zzi(zzddVar.zzb, "Activity"), this.zzu.zzk().zzd());
            map.put(valueOf, zzluVar2);
            zzluVar = zzluVar2;
        }
        return this.zzg != null ? this.zzg : zzluVar;
    }

    @Override
    protected final boolean zze() {
        return false;
    }

    public final zzlu zzh(boolean z) {
        zzb();
        zzg();
        zzlu zzluVar = this.zza;
        return (z && zzluVar == null) ? this.zzh : zzluVar;
    }

    final String zzi(String str, String str2) {
        String str3;
        if (str == null) {
            return "Activity";
        }
        String[] split = str.split("\\.");
        int length = split.length;
        if (length > 0) {
            str3 = split[length - 1];
        } else {
            str3 = "";
        }
        zzic zzicVar = this.zzu;
        return str3.length() > zzicVar.zzc().zze(null, false) ? str3.substring(0, zzicVar.zzc().zze(null, false)) : str3;
    }

    public final void zzj(Bundle bundle, long j, long j2) {
        synchronized (this.zzj) {
            if (!this.zzi) {
                this.zzu.zzaW().zzh().zza("Cannot log screen view event when the app is in the background.");
                return;
            }
            String string = bundle.getString(FirebaseAnalytics.Param.SCREEN_NAME);
            if (string != null && (string.length() <= 0 || string.length() > this.zzu.zzc().zze(null, false))) {
                this.zzu.zzaW().zzh().zzb("Invalid screen name length for screen view. Length", Integer.valueOf(string.length()));
                return;
            }
            String string2 = bundle.getString(FirebaseAnalytics.Param.SCREEN_CLASS);
            if (string2 != null && (string2.length() <= 0 || string2.length() > this.zzu.zzc().zze(null, false))) {
                this.zzu.zzaW().zzh().zzb("Invalid screen class length for screen view. Length", Integer.valueOf(string2.length()));
                return;
            }
            if (string2 == null) {
                com.google.android.gms.internal.measurement.zzdd zzddVar = this.zze;
                if (zzddVar != null) {
                    string2 = zzi(zzddVar.zzb, "Activity");
                } else {
                    string2 = "Activity";
                }
            }
            zzlu zzluVar = this.zzb;
            if (this.zzf && zzluVar != null) {
                this.zzf = false;
                boolean equals = Objects.equals(zzluVar.zzb, string2);
                boolean equals2 = Objects.equals(zzluVar.zza, string);
                if (equals && equals2) {
                    this.zzu.zzaW().zzh().zza("Ignoring call to log screen view event with duplicate parameters.");
                    return;
                }
            }
            zzic zzicVar = this.zzu;
            zzicVar.zzaW().zzk().zzc("Logging screen view with name, class", string == null ? AbstractJsonLexerKt.NULL : string, string2 == null ? AbstractJsonLexerKt.NULL : string2);
            zzlu zzluVar2 = this.zzb == null ? this.zzc : this.zzb;
            zzlu zzluVar3 = new zzlu(string, string2, zzicVar.zzk().zzd(), true, j, j2);
            this.zzb = zzluVar3;
            this.zzc = zzluVar2;
            this.zzg = zzluVar3;
            zzicVar.zzaX().zzj(new zzlv(this, bundle, zzluVar3, zzluVar2, zzicVar.zzba().elapsedRealtime()));
        }
    }

    @Deprecated
    public final void zzk(com.google.android.gms.internal.measurement.zzdd zzddVar, String str, String str2) {
        zzic zzicVar = this.zzu;
        if (!zzicVar.zzc().zzv()) {
            zzicVar.zzaW().zzh().zza("setCurrentScreen cannot be called while screen reporting is disabled.");
            return;
        }
        zzlu zzluVar = this.zzb;
        if (zzluVar == null) {
            zzicVar.zzaW().zzh().zza("setCurrentScreen cannot be called while no activity active");
            return;
        }
        Map map = this.zzd;
        Integer valueOf = Integer.valueOf(zzddVar.zza);
        if (map.get(valueOf) == null) {
            zzicVar.zzaW().zzh().zza("setCurrentScreen must be called with an activity in the activity lifecycle");
            return;
        }
        if (str2 == null) {
            str2 = zzi(zzddVar.zzb, "Activity");
        }
        String str3 = zzluVar.zzb;
        String str4 = zzluVar.zza;
        boolean equals = Objects.equals(str3, str2);
        boolean equals2 = Objects.equals(str4, str);
        if (equals && equals2) {
            zzicVar.zzaW().zzh().zza("setCurrentScreen cannot be called with the same class and name");
        } else if (str != null && (str.length() <= 0 || str.length() > zzicVar.zzc().zze(null, false))) {
            zzicVar.zzaW().zzh().zzb("Invalid screen name length in setCurrentScreen. Length", Integer.valueOf(str.length()));
        } else if (str2 != null && (str2.length() <= 0 || str2.length() > zzicVar.zzc().zze(null, false))) {
            zzicVar.zzaW().zzh().zzb("Invalid class name length in setCurrentScreen. Length", Integer.valueOf(str2.length()));
        } else {
            zzicVar.zzaW().zzk().zzc("Setting current screen to name, class", str == null ? AbstractJsonLexerKt.NULL : str, str2);
            zzlu zzluVar2 = new zzlu(str, str2, zzicVar.zzk().zzd());
            map.put(valueOf, zzluVar2);
            zzx(zzddVar.zzb, zzluVar2, true);
        }
    }

    public final zzlu zzl() {
        return this.zzb;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final void zzm(com.google.android.gms.measurement.internal.zzlu r18, com.google.android.gms.measurement.internal.zzlu r19, long r20, boolean r22, android.os.Bundle r23) {
        /*
            Method dump skipped, instructions count: 252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzmb.zzm(com.google.android.gms.measurement.internal.zzlu, com.google.android.gms.measurement.internal.zzlu, long, boolean, android.os.Bundle):void");
    }

    public final void zzn(com.google.android.gms.internal.measurement.zzdd zzddVar, Bundle bundle) {
        Bundle bundle2;
        if (!this.zzu.zzc().zzv() || bundle == null || (bundle2 = bundle.getBundle("com.google.app_measurement.screen_service")) == null) {
            return;
        }
        this.zzd.put(Integer.valueOf(zzddVar.zza), new zzlu(bundle2.getString("name"), bundle2.getString("referrer_name"), bundle2.getLong(TtmlNode.ATTR_ID)));
    }

    public final void zzp(com.google.android.gms.internal.measurement.zzdd zzddVar) {
        Object obj = this.zzj;
        synchronized (obj) {
            this.zzi = true;
            if (!Objects.equals(zzddVar, this.zze)) {
                synchronized (obj) {
                    this.zze = zzddVar;
                    this.zzf = false;
                    zzic zzicVar = this.zzu;
                    if (zzicVar.zzc().zzv()) {
                        this.zzg = null;
                        zzicVar.zzaX().zzj(new zzma(this));
                    }
                }
            }
        }
        zzic zzicVar2 = this.zzu;
        if (!zzicVar2.zzc().zzv()) {
            this.zzb = this.zzg;
            zzicVar2.zzaX().zzj(new zzlx(this));
            return;
        }
        zzx(zzddVar.zzb, zzz(zzddVar), false);
        zzd zzw = this.zzu.zzw();
        zzic zzicVar3 = zzw.zzu;
        zzicVar3.zzaX().zzj(new zzc(zzw, zzicVar3.zzba().elapsedRealtime()));
    }

    public final void zzq(com.google.android.gms.internal.measurement.zzdd zzddVar) {
        synchronized (this.zzj) {
            this.zzi = false;
            this.zzf = true;
        }
        zzic zzicVar = this.zzu;
        long elapsedRealtime = zzicVar.zzba().elapsedRealtime();
        if (!zzicVar.zzc().zzv()) {
            this.zzb = null;
            zzicVar.zzaX().zzj(new zzly(this, elapsedRealtime));
            return;
        }
        zzlu zzz = zzz(zzddVar);
        this.zzc = this.zzb;
        this.zzb = null;
        zzicVar.zzaX().zzj(new zzlz(this, zzz, elapsedRealtime));
    }

    public final void zzs(com.google.android.gms.internal.measurement.zzdd zzddVar, Bundle bundle) {
        zzlu zzluVar;
        if (!this.zzu.zzc().zzv() || bundle == null || (zzluVar = (zzlu) this.zzd.get(Integer.valueOf(zzddVar.zza))) == null) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putLong(TtmlNode.ATTR_ID, zzluVar.zzc);
        bundle2.putString("name", zzluVar.zza);
        bundle2.putString("referrer_name", zzluVar.zzb);
        bundle.putBundle("com.google.app_measurement.screen_service", bundle2);
    }

    public final void zzt(com.google.android.gms.internal.measurement.zzdd zzddVar) {
        synchronized (this.zzj) {
            if (Objects.equals(this.zze, zzddVar)) {
                this.zze = null;
            }
        }
        if (this.zzu.zzc().zzv()) {
            this.zzd.remove(Integer.valueOf(zzddVar.zza));
        }
    }

    final void zzu(zzlu zzluVar, boolean z, long j) {
        zzy(zzluVar, false, j);
    }

    final zzlu zzv() {
        return this.zzh;
    }

    final void zzw(zzlu zzluVar) {
        this.zzh = null;
    }
}

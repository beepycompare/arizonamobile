package com.google.android.gms.internal.measurement;
final class zzagb extends zzafz {
    zzagb() {
    }

    @Override
    final void zza(Object obj, int i, long j) {
        ((zzaga) obj).zzk(i << 3, Long.valueOf(j));
    }

    @Override
    final void zzb(Object obj, int i, int i2) {
        ((zzaga) obj).zzk((i << 3) | 5, Integer.valueOf(i2));
    }

    @Override
    final void zzc(Object obj, int i, long j) {
        ((zzaga) obj).zzk((i << 3) | 1, Long.valueOf(j));
    }

    @Override
    final void zzd(Object obj, int i, zzacr zzacrVar) {
        ((zzaga) obj).zzk((i << 3) | 2, zzacrVar);
    }

    @Override
    final void zze(Object obj, int i, Object obj2) {
        ((zzaga) obj).zzk((i << 3) | 3, (zzaga) obj2);
    }

    @Override
    final Object zzf() {
        return zzaga.zzb();
    }

    @Override
    final Object zzg(Object obj) {
        zzaga zzagaVar = (zzaga) obj;
        zzagaVar.zzd();
        return zzagaVar;
    }

    @Override
    final Object zzh(Object obj) {
        zzadu zzaduVar = (zzadu) obj;
        zzaga zzagaVar = zzaduVar.zzc;
        if (zzagaVar == zzaga.zza()) {
            zzaga zzb = zzaga.zzb();
            zzaduVar.zzc = zzb;
            return zzb;
        }
        return zzagaVar;
    }

    @Override
    final void zzi(Object obj, Object obj2) {
        ((zzadu) obj).zzc = (zzaga) obj2;
    }

    @Override
    final void zzj(Object obj) {
        ((zzadu) obj).zzc.zzd();
    }
}

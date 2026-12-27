package com.google.android.gms.tasks;

import java.util.concurrent.Executor;
final class zzf<TResult, TContinuationResult> implements OnSuccessListener<TContinuationResult>, OnFailureListener, OnCanceledListener, zzq {
    private final Executor zza;
    private final Continuation zzb;
    private final zzw zzc;

    public zzf(Executor executor, Continuation continuation, zzw zzwVar) {
        this.zza = executor;
        this.zzb = continuation;
        this.zzc = zzwVar;
    }

    @Override
    public final void onCanceled() {
        this.zzc.zze();
    }

    @Override
    public final void onFailure(Exception exc) {
        this.zzc.zzc(exc);
    }

    @Override
    public final void onSuccess(TContinuationResult tcontinuationresult) {
        this.zzc.zza(tcontinuationresult);
    }

    @Override
    public final void zza(Task task) {
        this.zza.execute(new zze(this, task));
    }

    @Override
    public final void zzb() {
        throw new UnsupportedOperationException();
    }

    final Continuation zzc() {
        return this.zzb;
    }

    final zzw zzd() {
        return this.zzc;
    }
}

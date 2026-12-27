package com.google.android.gms.tasks;

import java.util.concurrent.Executor;
final class zzp<TResult, TContinuationResult> implements OnSuccessListener<TContinuationResult>, OnFailureListener, OnCanceledListener, zzq {
    private final Executor zza;
    private final SuccessContinuation zzb;
    private final zzw zzc;

    public zzp(Executor executor, SuccessContinuation successContinuation, zzw zzwVar) {
        this.zza = executor;
        this.zzb = successContinuation;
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
        this.zza.execute(new zzo(this, task));
    }

    @Override
    public final void zzb() {
        throw new UnsupportedOperationException();
    }

    final SuccessContinuation zzc() {
        return this.zzb;
    }
}

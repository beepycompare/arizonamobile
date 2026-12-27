package com.google.android.gms.common.api;

import com.google.android.gms.common.Feature;
public final class UnsupportedApiCallException extends UnsupportedOperationException {
    private final Feature zza;

    public UnsupportedApiCallException(Feature feature) {
        this.zza = feature;
    }

    @Override
    public String getMessage() {
        String valueOf = String.valueOf(this.zza);
        String.valueOf(valueOf);
        return "Missing ".concat(String.valueOf(valueOf));
    }
}

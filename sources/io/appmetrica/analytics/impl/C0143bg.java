package io.appmetrica.analytics.impl;

import android.content.ContentValues;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
public final class C0143bg implements Parcelable.Creator {
    @Override
    public final Object createFromParcel(Parcel parcel) {
        Bundle readBundle = parcel.readBundle(T6.class.getClassLoader());
        return new C0169cg((ContentValues) readBundle.getParcelable("CFG_KEY_PROCESS_ENVIRONMENT"), (ResultReceiver) readBundle.getParcelable("CFG_KEY_PROCESS_ENVIRONMENT_RECEIVER"));
    }

    @Override
    public final Object[] newArray(int i) {
        return new C0169cg[i];
    }
}

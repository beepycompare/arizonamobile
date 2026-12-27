package com.google.android.gms.internal.measurement;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
public final class zzjg implements Parcelable.Creator {
    @Override
    public final Object createFromParcel(Parcel parcel) {
        int validateObjectHeader = SafeParcelReader.validateObjectHeader(parcel);
        zzjo[] zzjoVarArr = null;
        int i = 0;
        String[] strArr = null;
        while (parcel.dataPosition() < validateObjectHeader) {
            int readHeader = SafeParcelReader.readHeader(parcel);
            int fieldId = SafeParcelReader.getFieldId(readHeader);
            if (fieldId == 2) {
                i = SafeParcelReader.readInt(parcel, readHeader);
            } else if (fieldId == 3) {
                zzjoVarArr = (zzjo[]) SafeParcelReader.createTypedArray(parcel, readHeader, zzjo.CREATOR);
            } else if (fieldId == 4) {
                strArr = SafeParcelReader.createStringArray(parcel, readHeader);
            } else {
                SafeParcelReader.skipUnknownField(parcel, readHeader);
            }
        }
        SafeParcelReader.ensureAtEnd(parcel, validateObjectHeader);
        return new zzjf(i, zzjoVarArr, strArr);
    }

    @Override
    public final Object[] newArray(int i) {
        return new zzjf[i];
    }
}

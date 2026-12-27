package io.appmetrica.analytics.impl;

import android.os.Parcel;
import android.os.Parcelable;
import io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus;
import kotlin.jvm.internal.Intrinsics;
public final class C0525qa implements Parcelable {
    public static final C0499pa CREATOR = new C0499pa();
    public final Boolean f1170a;
    public final IdentifierStatus b;
    public final String c;

    public C0525qa(Boolean bool, IdentifierStatus identifierStatus, String str) {
        this.f1170a = bool;
        this.b = identifierStatus;
        this.c = str;
    }

    @Override
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0525qa) {
            C0525qa c0525qa = (C0525qa) obj;
            return Intrinsics.areEqual(this.f1170a, c0525qa.f1170a) && this.b == c0525qa.b && Intrinsics.areEqual(this.c, c0525qa.c);
        }
        return false;
    }

    public final int hashCode() {
        Boolean bool = this.f1170a;
        int hashCode = (this.b.hashCode() + ((bool == null ? 0 : bool.hashCode()) * 31)) * 31;
        String str = this.c;
        return hashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "FeaturesInternal(sslPinning=" + this.f1170a + ", status=" + this.b + ", errorExplanation=" + this.c + ')';
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeValue(this.f1170a);
        parcel.writeString(this.b.getValue());
        parcel.writeString(this.c);
    }

    public C0525qa() {
        this(null, IdentifierStatus.UNKNOWN, null);
    }
}

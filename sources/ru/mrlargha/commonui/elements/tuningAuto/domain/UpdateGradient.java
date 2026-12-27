package ru.mrlargha.commonui.elements.tuningAuto.domain;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lru/mrlargha/commonui/elements/tuningAuto/domain/UpdateGradient;", "", "color1", "", "color2", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getColor1", "()Ljava/lang/String;", "getColor2", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class UpdateGradient {
    private final String color1;
    private final String color2;

    public static UpdateGradient copy$default(UpdateGradient updateGradient, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = updateGradient.color1;
        }
        if ((i & 2) != 0) {
            str2 = updateGradient.color2;
        }
        return updateGradient.copy(str, str2);
    }

    public final String component1() {
        return this.color1;
    }

    public final String component2() {
        return this.color2;
    }

    public final UpdateGradient copy(String color1, String color2) {
        Intrinsics.checkNotNullParameter(color1, "color1");
        Intrinsics.checkNotNullParameter(color2, "color2");
        return new UpdateGradient(color1, color2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof UpdateGradient) {
            UpdateGradient updateGradient = (UpdateGradient) obj;
            return Intrinsics.areEqual(this.color1, updateGradient.color1) && Intrinsics.areEqual(this.color2, updateGradient.color2);
        }
        return false;
    }

    public int hashCode() {
        return (this.color1.hashCode() * 31) + this.color2.hashCode();
    }

    public String toString() {
        String str = this.color1;
        return "UpdateGradient(color1=" + str + ", color2=" + this.color2 + ")";
    }

    public UpdateGradient(String color1, String color2) {
        Intrinsics.checkNotNullParameter(color1, "color1");
        Intrinsics.checkNotNullParameter(color2, "color2");
        this.color1 = color1;
        this.color2 = color2;
    }

    public final String getColor1() {
        return this.color1;
    }

    public final String getColor2() {
        return this.color2;
    }
}

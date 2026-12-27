package com.arizonagames.feature.minigames.ashinspection;

import com.arizona.launcher.UpdateServiceContract;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J=\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/arizonagames/feature/minigames/ashinspection/AshInspectionResultDto;", "", "result", "", "reason", "found", "", AshInspectionProtocol.REASON_ERRORS, UpdateServiceContract.BundleKey.TIME_LEFT, "<init>", "(Ljava/lang/String;Ljava/lang/String;III)V", "getResult", "()Ljava/lang/String;", "getReason", "getFound", "()I", "getErrors", "getTimeLeft", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "ash-inspection"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class AshInspectionResultDto {
    private final int errors;
    private final int found;
    private final String reason;
    private final String result;
    private final int timeLeft;

    public static AshInspectionResultDto copy$default(AshInspectionResultDto ashInspectionResultDto, String str, String str2, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = ashInspectionResultDto.result;
        }
        if ((i4 & 2) != 0) {
            str2 = ashInspectionResultDto.reason;
        }
        if ((i4 & 4) != 0) {
            i = ashInspectionResultDto.found;
        }
        if ((i4 & 8) != 0) {
            i2 = ashInspectionResultDto.errors;
        }
        if ((i4 & 16) != 0) {
            i3 = ashInspectionResultDto.timeLeft;
        }
        int i5 = i3;
        int i6 = i;
        return ashInspectionResultDto.copy(str, str2, i6, i2, i5);
    }

    public final String component1() {
        return this.result;
    }

    public final String component2() {
        return this.reason;
    }

    public final int component3() {
        return this.found;
    }

    public final int component4() {
        return this.errors;
    }

    public final int component5() {
        return this.timeLeft;
    }

    public final AshInspectionResultDto copy(String result, String str, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(result, "result");
        return new AshInspectionResultDto(result, str, i, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AshInspectionResultDto) {
            AshInspectionResultDto ashInspectionResultDto = (AshInspectionResultDto) obj;
            return Intrinsics.areEqual(this.result, ashInspectionResultDto.result) && Intrinsics.areEqual(this.reason, ashInspectionResultDto.reason) && this.found == ashInspectionResultDto.found && this.errors == ashInspectionResultDto.errors && this.timeLeft == ashInspectionResultDto.timeLeft;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = this.result.hashCode() * 31;
        String str = this.reason;
        return ((((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.found)) * 31) + Integer.hashCode(this.errors)) * 31) + Integer.hashCode(this.timeLeft);
    }

    public String toString() {
        String str = this.result;
        String str2 = this.reason;
        int i = this.found;
        int i2 = this.errors;
        return "AshInspectionResultDto(result=" + str + ", reason=" + str2 + ", found=" + i + ", errors=" + i2 + ", timeLeft=" + this.timeLeft + ")";
    }

    public AshInspectionResultDto(String result, String str, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.result = result;
        this.reason = str;
        this.found = i;
        this.errors = i2;
        this.timeLeft = i3;
    }

    public AshInspectionResultDto(String str, String str2, int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i4 & 2) != 0 ? null : str2, i, i2, i3);
    }

    public final String getResult() {
        return this.result;
    }

    public final String getReason() {
        return this.reason;
    }

    public final int getFound() {
        return this.found;
    }

    public final int getErrors() {
        return this.errors;
    }

    public final int getTimeLeft() {
        return this.timeLeft;
    }
}

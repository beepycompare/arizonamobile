package com.arizonagames.feature.arizona.newyearmail;

import com.google.firebase.remoteconfig.RemoteConfigConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0011J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0016JV\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0014\u0010 \u001a\u00020\n2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\"\u001a\u00020#HÖ\u0081\u0004J\n\u0010$\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016¨\u0006%"}, d2 = {"Lcom/arizonagames/feature/arizona/newyearmail/NewYearMailDeliveryDto;", "", RemoteConfigConstants.ResponseFieldKey.STATE, "", "nextAt", "nextIn", "", "until", "lastReceived", "remind", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getState", "()Ljava/lang/String;", "getNextAt", "getNextIn", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getUntil", "getLastReceived", "getRemind", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/arizonagames/feature/arizona/newyearmail/NewYearMailDeliveryDto;", "equals", "other", "hashCode", "", "toString", "new-year-mail"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class NewYearMailDeliveryDto {
    private final String lastReceived;
    private final String nextAt;
    private final Long nextIn;
    private final Boolean remind;
    private final String state;
    private final String until;

    public NewYearMailDeliveryDto() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static NewYearMailDeliveryDto copy$default(NewYearMailDeliveryDto newYearMailDeliveryDto, String str, String str2, Long l, String str3, String str4, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            str = newYearMailDeliveryDto.state;
        }
        if ((i & 2) != 0) {
            str2 = newYearMailDeliveryDto.nextAt;
        }
        if ((i & 4) != 0) {
            l = newYearMailDeliveryDto.nextIn;
        }
        if ((i & 8) != 0) {
            str3 = newYearMailDeliveryDto.until;
        }
        if ((i & 16) != 0) {
            str4 = newYearMailDeliveryDto.lastReceived;
        }
        if ((i & 32) != 0) {
            bool = newYearMailDeliveryDto.remind;
        }
        String str5 = str4;
        Boolean bool2 = bool;
        return newYearMailDeliveryDto.copy(str, str2, l, str3, str5, bool2);
    }

    public final String component1() {
        return this.state;
    }

    public final String component2() {
        return this.nextAt;
    }

    public final Long component3() {
        return this.nextIn;
    }

    public final String component4() {
        return this.until;
    }

    public final String component5() {
        return this.lastReceived;
    }

    public final Boolean component6() {
        return this.remind;
    }

    public final NewYearMailDeliveryDto copy(String str, String str2, Long l, String str3, String str4, Boolean bool) {
        return new NewYearMailDeliveryDto(str, str2, l, str3, str4, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NewYearMailDeliveryDto) {
            NewYearMailDeliveryDto newYearMailDeliveryDto = (NewYearMailDeliveryDto) obj;
            return Intrinsics.areEqual(this.state, newYearMailDeliveryDto.state) && Intrinsics.areEqual(this.nextAt, newYearMailDeliveryDto.nextAt) && Intrinsics.areEqual(this.nextIn, newYearMailDeliveryDto.nextIn) && Intrinsics.areEqual(this.until, newYearMailDeliveryDto.until) && Intrinsics.areEqual(this.lastReceived, newYearMailDeliveryDto.lastReceived) && Intrinsics.areEqual(this.remind, newYearMailDeliveryDto.remind);
        }
        return false;
    }

    public int hashCode() {
        String str = this.state;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.nextAt;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.nextIn;
        int hashCode3 = (hashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        String str3 = this.until;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.lastReceived;
        int hashCode5 = (hashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.remind;
        return hashCode5 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        String str = this.state;
        String str2 = this.nextAt;
        Long l = this.nextIn;
        String str3 = this.until;
        String str4 = this.lastReceived;
        return "NewYearMailDeliveryDto(state=" + str + ", nextAt=" + str2 + ", nextIn=" + l + ", until=" + str3 + ", lastReceived=" + str4 + ", remind=" + this.remind + ")";
    }

    public NewYearMailDeliveryDto(String str, String str2, Long l, String str3, String str4, Boolean bool) {
        this.state = str;
        this.nextAt = str2;
        this.nextIn = l;
        this.until = str3;
        this.lastReceived = str4;
        this.remind = bool;
    }

    public NewYearMailDeliveryDto(String str, String str2, Long l, String str3, String str4, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : l, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : bool);
    }

    public final String getState() {
        return this.state;
    }

    public final String getNextAt() {
        return this.nextAt;
    }

    public final Long getNextIn() {
        return this.nextIn;
    }

    public final String getUntil() {
        return this.until;
    }

    public final String getLastReceived() {
        return this.lastReceived;
    }

    public final Boolean getRemind() {
        return this.remind;
    }
}

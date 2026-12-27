package com.arizonagames.feature.arizona.newyearmail;

import com.google.firebase.remoteconfig.RemoteConfigConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0013J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u000bHÆ\u0003JL\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001¢\u0006\u0002\u0010 J\u0014\u0010!\u001a\u00020\u000b2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010#\u001a\u00020$HÖ\u0081\u0004J\n\u0010%\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006&"}, d2 = {"Lcom/arizonagames/feature/arizona/newyearmail/MailDelivery;", "", RemoteConfigConstants.ResponseFieldKey.STATE, "Lcom/arizonagames/feature/arizona/newyearmail/DeliveryState;", "nextAt", "", "nextAtMs", "", "until", "lastReceived", "remind", "", "<init>", "(Lcom/arizonagames/feature/arizona/newyearmail/DeliveryState;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Z)V", "getState", "()Lcom/arizonagames/feature/arizona/newyearmail/DeliveryState;", "getNextAt", "()Ljava/lang/String;", "getNextAtMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getUntil", "getLastReceived", "getRemind", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Lcom/arizonagames/feature/arizona/newyearmail/DeliveryState;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Z)Lcom/arizonagames/feature/arizona/newyearmail/MailDelivery;", "equals", "other", "hashCode", "", "toString", "new-year-mail"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class MailDelivery {
    private final String lastReceived;
    private final String nextAt;
    private final Long nextAtMs;
    private final boolean remind;
    private final DeliveryState state;
    private final String until;

    public static MailDelivery copy$default(MailDelivery mailDelivery, DeliveryState deliveryState, String str, Long l, String str2, String str3, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            deliveryState = mailDelivery.state;
        }
        if ((i & 2) != 0) {
            str = mailDelivery.nextAt;
        }
        if ((i & 4) != 0) {
            l = mailDelivery.nextAtMs;
        }
        if ((i & 8) != 0) {
            str2 = mailDelivery.until;
        }
        if ((i & 16) != 0) {
            str3 = mailDelivery.lastReceived;
        }
        if ((i & 32) != 0) {
            z = mailDelivery.remind;
        }
        String str4 = str3;
        boolean z2 = z;
        return mailDelivery.copy(deliveryState, str, l, str2, str4, z2);
    }

    public final DeliveryState component1() {
        return this.state;
    }

    public final String component2() {
        return this.nextAt;
    }

    public final Long component3() {
        return this.nextAtMs;
    }

    public final String component4() {
        return this.until;
    }

    public final String component5() {
        return this.lastReceived;
    }

    public final boolean component6() {
        return this.remind;
    }

    public final MailDelivery copy(DeliveryState state, String nextAt, Long l, String until, String lastReceived, boolean z) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(nextAt, "nextAt");
        Intrinsics.checkNotNullParameter(until, "until");
        Intrinsics.checkNotNullParameter(lastReceived, "lastReceived");
        return new MailDelivery(state, nextAt, l, until, lastReceived, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MailDelivery) {
            MailDelivery mailDelivery = (MailDelivery) obj;
            return this.state == mailDelivery.state && Intrinsics.areEqual(this.nextAt, mailDelivery.nextAt) && Intrinsics.areEqual(this.nextAtMs, mailDelivery.nextAtMs) && Intrinsics.areEqual(this.until, mailDelivery.until) && Intrinsics.areEqual(this.lastReceived, mailDelivery.lastReceived) && this.remind == mailDelivery.remind;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((this.state.hashCode() * 31) + this.nextAt.hashCode()) * 31;
        Long l = this.nextAtMs;
        return ((((((hashCode + (l == null ? 0 : l.hashCode())) * 31) + this.until.hashCode()) * 31) + this.lastReceived.hashCode()) * 31) + Boolean.hashCode(this.remind);
    }

    public String toString() {
        DeliveryState deliveryState = this.state;
        String str = this.nextAt;
        Long l = this.nextAtMs;
        String str2 = this.until;
        String str3 = this.lastReceived;
        return "MailDelivery(state=" + deliveryState + ", nextAt=" + str + ", nextAtMs=" + l + ", until=" + str2 + ", lastReceived=" + str3 + ", remind=" + this.remind + ")";
    }

    public MailDelivery(DeliveryState state, String nextAt, Long l, String until, String lastReceived, boolean z) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(nextAt, "nextAt");
        Intrinsics.checkNotNullParameter(until, "until");
        Intrinsics.checkNotNullParameter(lastReceived, "lastReceived");
        this.state = state;
        this.nextAt = nextAt;
        this.nextAtMs = l;
        this.until = until;
        this.lastReceived = lastReceived;
        this.remind = z;
    }

    public final DeliveryState getState() {
        return this.state;
    }

    public final String getNextAt() {
        return this.nextAt;
    }

    public final Long getNextAtMs() {
        return this.nextAtMs;
    }

    public final String getUntil() {
        return this.until;
    }

    public final String getLastReceived() {
        return this.lastReceived;
    }

    public final boolean getRemind() {
        return this.remind;
    }
}

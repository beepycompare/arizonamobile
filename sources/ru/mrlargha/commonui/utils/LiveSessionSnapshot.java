package ru.mrlargha.commonui.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\n\u0010\u0012\u001a\u00020\u0003H\u0096\u0080\u0004J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J1\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lru/mrlargha/commonui/utils/LiveSessionSnapshot;", "", "token", "", "server", "", "accountId", "revision", "", "<init>", "(Ljava/lang/String;IIJ)V", "getToken", "()Ljava/lang/String;", "getServer", "()I", "getAccountId", "getRevision", "()J", "toString", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class LiveSessionSnapshot {
    private final int accountId;
    private final long revision;
    private final int server;
    private final String token;

    public static LiveSessionSnapshot copy$default(LiveSessionSnapshot liveSessionSnapshot, String str, int i, int i2, long j, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = liveSessionSnapshot.token;
        }
        if ((i3 & 2) != 0) {
            i = liveSessionSnapshot.server;
        }
        if ((i3 & 4) != 0) {
            i2 = liveSessionSnapshot.accountId;
        }
        if ((i3 & 8) != 0) {
            j = liveSessionSnapshot.revision;
        }
        int i4 = i2;
        return liveSessionSnapshot.copy(str, i, i4, j);
    }

    public final String component1() {
        return this.token;
    }

    public final int component2() {
        return this.server;
    }

    public final int component3() {
        return this.accountId;
    }

    public final long component4() {
        return this.revision;
    }

    public final LiveSessionSnapshot copy(String token, int i, int i2, long j) {
        Intrinsics.checkNotNullParameter(token, "token");
        return new LiveSessionSnapshot(token, i, i2, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LiveSessionSnapshot) {
            LiveSessionSnapshot liveSessionSnapshot = (LiveSessionSnapshot) obj;
            return Intrinsics.areEqual(this.token, liveSessionSnapshot.token) && this.server == liveSessionSnapshot.server && this.accountId == liveSessionSnapshot.accountId && this.revision == liveSessionSnapshot.revision;
        }
        return false;
    }

    public int hashCode() {
        return (((((this.token.hashCode() * 31) + Integer.hashCode(this.server)) * 31) + Integer.hashCode(this.accountId)) * 31) + Long.hashCode(this.revision);
    }

    public LiveSessionSnapshot(String token, int i, int i2, long j) {
        Intrinsics.checkNotNullParameter(token, "token");
        this.token = token;
        this.server = i;
        this.accountId = i2;
        this.revision = j;
    }

    public final String getToken() {
        return this.token;
    }

    public final int getServer() {
        return this.server;
    }

    public final int getAccountId() {
        return this.accountId;
    }

    public final long getRevision() {
        return this.revision;
    }

    public String toString() {
        int i = this.server;
        int i2 = this.accountId;
        return "LiveSessionSnapshot(server=" + i + ", accountId=" + i2 + ", revision=" + this.revision + ")";
    }
}

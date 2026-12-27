package com.arizonagames.feature.minigames.media.protocol;

import com.arizona.launcher.UpdateServiceContract;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003JJ\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0019J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/arizonagames/feature/minigames/media/protocol/RivalDto;", "", "name", "", "emblem", "progress", "", UpdateServiceContract.BundleKey.TOTAL, "status", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getEmblem", "getProgress", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTotal", "getStatus", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)Lcom/arizonagames/feature/minigames/media/protocol/RivalDto;", "equals", "", "other", "hashCode", "toString", "media"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class RivalDto {
    private final String emblem;
    private final String name;
    private final Integer progress;
    private final String status;
    private final Integer total;

    public RivalDto() {
        this(null, null, null, null, null, 31, null);
    }

    public static RivalDto copy$default(RivalDto rivalDto, String str, String str2, Integer num, Integer num2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = rivalDto.name;
        }
        if ((i & 2) != 0) {
            str2 = rivalDto.emblem;
        }
        if ((i & 4) != 0) {
            num = rivalDto.progress;
        }
        if ((i & 8) != 0) {
            num2 = rivalDto.total;
        }
        if ((i & 16) != 0) {
            str3 = rivalDto.status;
        }
        String str4 = str3;
        Integer num3 = num;
        return rivalDto.copy(str, str2, num3, num2, str4);
    }

    public final String component1() {
        return this.name;
    }

    public final String component2() {
        return this.emblem;
    }

    public final Integer component3() {
        return this.progress;
    }

    public final Integer component4() {
        return this.total;
    }

    public final String component5() {
        return this.status;
    }

    public final RivalDto copy(String str, String str2, Integer num, Integer num2, String str3) {
        return new RivalDto(str, str2, num, num2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RivalDto) {
            RivalDto rivalDto = (RivalDto) obj;
            return Intrinsics.areEqual(this.name, rivalDto.name) && Intrinsics.areEqual(this.emblem, rivalDto.emblem) && Intrinsics.areEqual(this.progress, rivalDto.progress) && Intrinsics.areEqual(this.total, rivalDto.total) && Intrinsics.areEqual(this.status, rivalDto.status);
        }
        return false;
    }

    public int hashCode() {
        String str = this.name;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.emblem;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.progress;
        int hashCode3 = (hashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.total;
        int hashCode4 = (hashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str3 = this.status;
        return hashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        String str = this.name;
        String str2 = this.emblem;
        Integer num = this.progress;
        Integer num2 = this.total;
        return "RivalDto(name=" + str + ", emblem=" + str2 + ", progress=" + num + ", total=" + num2 + ", status=" + this.status + ")";
    }

    public RivalDto(String str, String str2, Integer num, Integer num2, String str3) {
        this.name = str;
        this.emblem = str2;
        this.progress = num;
        this.total = num2;
        this.status = str3;
    }

    public RivalDto(String str, String str2, Integer num, Integer num2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : num2, (i & 16) != 0 ? null : str3);
    }

    public final String getName() {
        return this.name;
    }

    public final String getEmblem() {
        return this.emblem;
    }

    public final Integer getProgress() {
        return this.progress;
    }

    public final Integer getTotal() {
        return this.total;
    }

    public final String getStatus() {
        return this.status;
    }
}

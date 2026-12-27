package com.arizonagames.feature.arizona.moonbonuses;

import androidx.media3.extractor.text.ttml.TtmlNode;
import com.arizona.launcher.UpdateServiceContract;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0011JJ\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020 HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000e\u0010\fR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000f\u0010\fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0013\u0010\u0011¨\u0006!"}, d2 = {"Lcom/arizonagames/feature/arizona/moonbonuses/MoonBonusDto;", "", "type", "", RemoteConfigConstants.ResponseFieldKey.STATE, "count", TtmlNode.LEFT, "", UpdateServiceContract.BundleKey.TOTAL, "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;)V", "getType", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getState", "getCount", "getLeft", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getTotal", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;)Lcom/arizonagames/feature/arizona/moonbonuses/MoonBonusDto;", "equals", "", "other", "hashCode", "toString", "", "moon-bonuses"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class MoonBonusDto {
    private final Integer count;
    private final Long left;
    private final Integer state;
    private final Long total;
    private final Integer type;

    public MoonBonusDto() {
        this(null, null, null, null, null, 31, null);
    }

    public static MoonBonusDto copy$default(MoonBonusDto moonBonusDto, Integer num, Integer num2, Integer num3, Long l, Long l2, int i, Object obj) {
        if ((i & 1) != 0) {
            num = moonBonusDto.type;
        }
        if ((i & 2) != 0) {
            num2 = moonBonusDto.state;
        }
        if ((i & 4) != 0) {
            num3 = moonBonusDto.count;
        }
        if ((i & 8) != 0) {
            l = moonBonusDto.left;
        }
        if ((i & 16) != 0) {
            l2 = moonBonusDto.total;
        }
        Long l3 = l2;
        Integer num4 = num3;
        return moonBonusDto.copy(num, num2, num4, l, l3);
    }

    public final Integer component1() {
        return this.type;
    }

    public final Integer component2() {
        return this.state;
    }

    public final Integer component3() {
        return this.count;
    }

    public final Long component4() {
        return this.left;
    }

    public final Long component5() {
        return this.total;
    }

    public final MoonBonusDto copy(Integer num, Integer num2, Integer num3, Long l, Long l2) {
        return new MoonBonusDto(num, num2, num3, l, l2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MoonBonusDto) {
            MoonBonusDto moonBonusDto = (MoonBonusDto) obj;
            return Intrinsics.areEqual(this.type, moonBonusDto.type) && Intrinsics.areEqual(this.state, moonBonusDto.state) && Intrinsics.areEqual(this.count, moonBonusDto.count) && Intrinsics.areEqual(this.left, moonBonusDto.left) && Intrinsics.areEqual(this.total, moonBonusDto.total);
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.type;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.state;
        int hashCode2 = (hashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.count;
        int hashCode3 = (hashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Long l = this.left;
        int hashCode4 = (hashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.total;
        return hashCode4 + (l2 != null ? l2.hashCode() : 0);
    }

    public String toString() {
        Integer num = this.type;
        Integer num2 = this.state;
        Integer num3 = this.count;
        Long l = this.left;
        return "MoonBonusDto(type=" + num + ", state=" + num2 + ", count=" + num3 + ", left=" + l + ", total=" + this.total + ")";
    }

    public MoonBonusDto(Integer num, Integer num2, Integer num3, Long l, Long l2) {
        this.type = num;
        this.state = num2;
        this.count = num3;
        this.left = l;
        this.total = l2;
    }

    public MoonBonusDto(Integer num, Integer num2, Integer num3, Long l, Long l2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2, (i & 4) != 0 ? null : num3, (i & 8) != 0 ? null : l, (i & 16) != 0 ? null : l2);
    }

    public final Integer getType() {
        return this.type;
    }

    public final Integer getState() {
        return this.state;
    }

    public final Integer getCount() {
        return this.count;
    }

    public final Long getLeft() {
        return this.left;
    }

    public final Long getTotal() {
        return this.total;
    }
}

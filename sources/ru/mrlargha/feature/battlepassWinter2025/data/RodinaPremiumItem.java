package ru.mrlargha.feature.battlepassWinter2025.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003J2\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0006HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/data/RodinaPremiumItem;", "", "itemId", "", "value", "title", "", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", "getItemId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getValue", "getTitle", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)Lru/mrlargha/feature/battlepassWinter2025/data/RodinaPremiumItem;", "equals", "", "other", "hashCode", "toString", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class RodinaPremiumItem {
    private final Integer itemId;
    private final String title;
    private final Integer value;

    public static RodinaPremiumItem copy$default(RodinaPremiumItem rodinaPremiumItem, Integer num, Integer num2, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            num = rodinaPremiumItem.itemId;
        }
        if ((i & 2) != 0) {
            num2 = rodinaPremiumItem.value;
        }
        if ((i & 4) != 0) {
            str = rodinaPremiumItem.title;
        }
        return rodinaPremiumItem.copy(num, num2, str);
    }

    public final Integer component1() {
        return this.itemId;
    }

    public final Integer component2() {
        return this.value;
    }

    public final String component3() {
        return this.title;
    }

    public final RodinaPremiumItem copy(Integer num, Integer num2, String str) {
        return new RodinaPremiumItem(num, num2, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RodinaPremiumItem) {
            RodinaPremiumItem rodinaPremiumItem = (RodinaPremiumItem) obj;
            return Intrinsics.areEqual(this.itemId, rodinaPremiumItem.itemId) && Intrinsics.areEqual(this.value, rodinaPremiumItem.value) && Intrinsics.areEqual(this.title, rodinaPremiumItem.title);
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.itemId;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.value;
        int hashCode2 = (hashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.title;
        return hashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        Integer num = this.itemId;
        Integer num2 = this.value;
        return "RodinaPremiumItem(itemId=" + num + ", value=" + num2 + ", title=" + this.title + ")";
    }

    public RodinaPremiumItem(Integer num, Integer num2, String str) {
        this.itemId = num;
        this.value = num2;
        this.title = str;
    }

    public final Integer getItemId() {
        return this.itemId;
    }

    public final Integer getValue() {
        return this.value;
    }

    public final String getTitle() {
        return this.title;
    }
}

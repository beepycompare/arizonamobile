package ru.mrlargha.feature.battlepassWinter2025.data;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\b\u0081\b\u0018\u00002\u00020\u0001B1\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005HÆ\u0003J9\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eÊ\u0001\u0002\b\u001b¨\u0006\u001a"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/data/ArizonaPremiumCard;", "", "title", "", "features", "", "Lru/mrlargha/feature/battlepassWinter2025/data/ArizonaPremiumFeature;", "prizes", "Lru/mrlargha/feature/battlepassWinter2025/data/ArizonaPremiumPrize;", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getTitle", "()Ljava/lang/String;", "getFeatures", "()Ljava/util/List;", "getPrizes", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "battle-pass", "Landroidx/annotation/Keep;"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ArizonaPremiumCard {
    private final List<ArizonaPremiumFeature> features;
    private final List<ArizonaPremiumPrize> prizes;
    private final String title;

    public static ArizonaPremiumCard copy$default(ArizonaPremiumCard arizonaPremiumCard, String str, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = arizonaPremiumCard.title;
        }
        if ((i & 2) != 0) {
            list = arizonaPremiumCard.features;
        }
        if ((i & 4) != 0) {
            list2 = arizonaPremiumCard.prizes;
        }
        return arizonaPremiumCard.copy(str, list, list2);
    }

    public final String component1() {
        return this.title;
    }

    public final List<ArizonaPremiumFeature> component2() {
        return this.features;
    }

    public final List<ArizonaPremiumPrize> component3() {
        return this.prizes;
    }

    public final ArizonaPremiumCard copy(String str, List<ArizonaPremiumFeature> list, List<ArizonaPremiumPrize> list2) {
        return new ArizonaPremiumCard(str, list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ArizonaPremiumCard) {
            ArizonaPremiumCard arizonaPremiumCard = (ArizonaPremiumCard) obj;
            return Intrinsics.areEqual(this.title, arizonaPremiumCard.title) && Intrinsics.areEqual(this.features, arizonaPremiumCard.features) && Intrinsics.areEqual(this.prizes, arizonaPremiumCard.prizes);
        }
        return false;
    }

    public int hashCode() {
        String str = this.title;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<ArizonaPremiumFeature> list = this.features;
        int hashCode2 = (hashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<ArizonaPremiumPrize> list2 = this.prizes;
        return hashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        String str = this.title;
        List<ArizonaPremiumFeature> list = this.features;
        return "ArizonaPremiumCard(title=" + str + ", features=" + list + ", prizes=" + this.prizes + ")";
    }

    public ArizonaPremiumCard(String str, List<ArizonaPremiumFeature> list, List<ArizonaPremiumPrize> list2) {
        this.title = str;
        this.features = list;
        this.prizes = list2;
    }

    public final String getTitle() {
        return this.title;
    }

    public final List<ArizonaPremiumFeature> getFeatures() {
        return this.features;
    }

    public final List<ArizonaPremiumPrize> getPrizes() {
        return this.prizes;
    }
}

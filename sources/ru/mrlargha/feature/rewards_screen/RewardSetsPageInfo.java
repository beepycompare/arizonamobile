package ru.mrlargha.feature.rewards_screen;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J?\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004R'\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0002¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR'\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR'\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR-\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006X\u0087\u0004\u0092\u0002\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lru/mrlargha/feature/rewards_screen/RewardSetsPageInfo;", "", "title", "", "subtitle", "accentColor", "sets", "", "Lru/mrlargha/feature/rewards_screen/RewardSetInfo;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getTitle", "()Ljava/lang/String;", "Lcom/google/gson/annotations/SerializedName;", "value", "getSubtitle", "getAccentColor", "accent_color", "getSets", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "rewards-screen"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class RewardSetsPageInfo {
    @SerializedName("accent_color")
    private final String accentColor;
    @SerializedName("sets")
    private final List<RewardSetInfo> sets;
    @SerializedName("subtitle")
    private final String subtitle;
    @SerializedName("title")
    private final String title;

    public static RewardSetsPageInfo copy$default(RewardSetsPageInfo rewardSetsPageInfo, String str, String str2, String str3, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = rewardSetsPageInfo.title;
        }
        if ((i & 2) != 0) {
            str2 = rewardSetsPageInfo.subtitle;
        }
        if ((i & 4) != 0) {
            str3 = rewardSetsPageInfo.accentColor;
        }
        if ((i & 8) != 0) {
            list = rewardSetsPageInfo.sets;
        }
        return rewardSetsPageInfo.copy(str, str2, str3, list);
    }

    public final String component1() {
        return this.title;
    }

    public final String component2() {
        return this.subtitle;
    }

    public final String component3() {
        return this.accentColor;
    }

    public final List<RewardSetInfo> component4() {
        return this.sets;
    }

    public final RewardSetsPageInfo copy(String str, String str2, String str3, List<RewardSetInfo> list) {
        return new RewardSetsPageInfo(str, str2, str3, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RewardSetsPageInfo) {
            RewardSetsPageInfo rewardSetsPageInfo = (RewardSetsPageInfo) obj;
            return Intrinsics.areEqual(this.title, rewardSetsPageInfo.title) && Intrinsics.areEqual(this.subtitle, rewardSetsPageInfo.subtitle) && Intrinsics.areEqual(this.accentColor, rewardSetsPageInfo.accentColor) && Intrinsics.areEqual(this.sets, rewardSetsPageInfo.sets);
        }
        return false;
    }

    public int hashCode() {
        String str = this.title;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subtitle;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.accentColor;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<RewardSetInfo> list = this.sets;
        return hashCode3 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        String str = this.title;
        String str2 = this.subtitle;
        String str3 = this.accentColor;
        return "RewardSetsPageInfo(title=" + str + ", subtitle=" + str2 + ", accentColor=" + str3 + ", sets=" + this.sets + ")";
    }

    public RewardSetsPageInfo(String str, String str2, String str3, List<RewardSetInfo> list) {
        this.title = str;
        this.subtitle = str2;
        this.accentColor = str3;
        this.sets = list;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getAccentColor() {
        return this.accentColor;
    }

    public final List<RewardSetInfo> getSets() {
        return this.sets;
    }
}

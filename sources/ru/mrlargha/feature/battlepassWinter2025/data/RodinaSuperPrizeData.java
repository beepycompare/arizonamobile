package ru.mrlargha.feature.battlepassWinter2025.data;

import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001BW\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003Jn\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\"J\u0014\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010&\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010'\u001a\u00020\u0005HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0013\u0010\u000fR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0014\u0010\u000fR\u0015\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0015\u0010\u000fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0017\u0010\u000fR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012¨\u0006("}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/data/RodinaSuperPrizeData;", "", TtmlNode.ATTR_ID, "", Constants.ScionAnalytics.PARAM_LABEL, "", FirebaseAnalytics.Param.LEVEL, "itemId", "value", "title", RemoteConfigConstants.ResponseFieldKey.STATE, "description", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "getId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getLabel", "()Ljava/lang/String;", "getLevel", "getItemId", "getValue", "getTitle", "getState", "getDescription", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lru/mrlargha/feature/battlepassWinter2025/data/RodinaSuperPrizeData;", "equals", "", "other", "hashCode", "toString", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class RodinaSuperPrizeData {
    private final String description;
    private final Integer id;
    private final Integer itemId;
    private final String label;
    private final Integer level;
    private final Integer state;
    private final String title;
    private final Integer value;

    public static RodinaSuperPrizeData copy$default(RodinaSuperPrizeData rodinaSuperPrizeData, Integer num, String str, Integer num2, Integer num3, Integer num4, String str2, Integer num5, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            num = rodinaSuperPrizeData.id;
        }
        if ((i & 2) != 0) {
            str = rodinaSuperPrizeData.label;
        }
        if ((i & 4) != 0) {
            num2 = rodinaSuperPrizeData.level;
        }
        if ((i & 8) != 0) {
            num3 = rodinaSuperPrizeData.itemId;
        }
        if ((i & 16) != 0) {
            num4 = rodinaSuperPrizeData.value;
        }
        if ((i & 32) != 0) {
            str2 = rodinaSuperPrizeData.title;
        }
        if ((i & 64) != 0) {
            num5 = rodinaSuperPrizeData.state;
        }
        if ((i & 128) != 0) {
            str3 = rodinaSuperPrizeData.description;
        }
        Integer num6 = num5;
        String str4 = str3;
        Integer num7 = num4;
        String str5 = str2;
        return rodinaSuperPrizeData.copy(num, str, num2, num3, num7, str5, num6, str4);
    }

    public final Integer component1() {
        return this.id;
    }

    public final String component2() {
        return this.label;
    }

    public final Integer component3() {
        return this.level;
    }

    public final Integer component4() {
        return this.itemId;
    }

    public final Integer component5() {
        return this.value;
    }

    public final String component6() {
        return this.title;
    }

    public final Integer component7() {
        return this.state;
    }

    public final String component8() {
        return this.description;
    }

    public final RodinaSuperPrizeData copy(Integer num, String str, Integer num2, Integer num3, Integer num4, String str2, Integer num5, String str3) {
        return new RodinaSuperPrizeData(num, str, num2, num3, num4, str2, num5, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RodinaSuperPrizeData) {
            RodinaSuperPrizeData rodinaSuperPrizeData = (RodinaSuperPrizeData) obj;
            return Intrinsics.areEqual(this.id, rodinaSuperPrizeData.id) && Intrinsics.areEqual(this.label, rodinaSuperPrizeData.label) && Intrinsics.areEqual(this.level, rodinaSuperPrizeData.level) && Intrinsics.areEqual(this.itemId, rodinaSuperPrizeData.itemId) && Intrinsics.areEqual(this.value, rodinaSuperPrizeData.value) && Intrinsics.areEqual(this.title, rodinaSuperPrizeData.title) && Intrinsics.areEqual(this.state, rodinaSuperPrizeData.state) && Intrinsics.areEqual(this.description, rodinaSuperPrizeData.description);
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.id;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.label;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.level;
        int hashCode3 = (hashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.itemId;
        int hashCode4 = (hashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.value;
        int hashCode5 = (hashCode4 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str2 = this.title;
        int hashCode6 = (hashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num5 = this.state;
        int hashCode7 = (hashCode6 + (num5 == null ? 0 : num5.hashCode())) * 31;
        String str3 = this.description;
        return hashCode7 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        Integer num = this.id;
        String str = this.label;
        Integer num2 = this.level;
        Integer num3 = this.itemId;
        Integer num4 = this.value;
        String str2 = this.title;
        Integer num5 = this.state;
        return "RodinaSuperPrizeData(id=" + num + ", label=" + str + ", level=" + num2 + ", itemId=" + num3 + ", value=" + num4 + ", title=" + str2 + ", state=" + num5 + ", description=" + this.description + ")";
    }

    public RodinaSuperPrizeData(Integer num, String str, Integer num2, Integer num3, Integer num4, String str2, Integer num5, String str3) {
        this.id = num;
        this.label = str;
        this.level = num2;
        this.itemId = num3;
        this.value = num4;
        this.title = str2;
        this.state = num5;
        this.description = str3;
    }

    public final Integer getId() {
        return this.id;
    }

    public final String getLabel() {
        return this.label;
    }

    public final Integer getLevel() {
        return this.level;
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

    public final Integer getState() {
        return this.state;
    }

    public final String getDescription() {
        return this.description;
    }
}

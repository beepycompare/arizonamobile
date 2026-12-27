package ru.mrlargha.feature.battlepassWinter2025.data;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b!\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\b\u0081\b\u0018\u00002\u00020\u0001Ba\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003Jz\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010%J\u0014\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010)\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010*\u001a\u00020\u0005HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0014\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0017\u0010\u0010R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013Ê\u0001\u0002\b,¨\u0006+"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/data/ArizonaSuperReward;", "", FirebaseAnalytics.Param.LEVEL, "", "title", "", "itemID", "sysName", "status", "pass", "image", Constants.ScionAnalytics.PARAM_LABEL, "description", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLevel", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTitle", "()Ljava/lang/String;", "getItemID", "getSysName", "getStatus", "getPass", "getImage", "getLabel", "getDescription", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lru/mrlargha/feature/battlepassWinter2025/data/ArizonaSuperReward;", "equals", "", "other", "hashCode", "toString", "battle-pass", "Landroidx/annotation/Keep;"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ArizonaSuperReward {
    private final String description;
    private final String image;
    private final Integer itemID;
    private final String label;
    private final Integer level;
    private final Integer pass;
    private final String status;
    private final String sysName;
    private final String title;

    public static ArizonaSuperReward copy$default(ArizonaSuperReward arizonaSuperReward, Integer num, String str, Integer num2, String str2, String str3, Integer num3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            num = arizonaSuperReward.level;
        }
        if ((i & 2) != 0) {
            str = arizonaSuperReward.title;
        }
        if ((i & 4) != 0) {
            num2 = arizonaSuperReward.itemID;
        }
        if ((i & 8) != 0) {
            str2 = arizonaSuperReward.sysName;
        }
        if ((i & 16) != 0) {
            str3 = arizonaSuperReward.status;
        }
        if ((i & 32) != 0) {
            num3 = arizonaSuperReward.pass;
        }
        if ((i & 64) != 0) {
            str4 = arizonaSuperReward.image;
        }
        if ((i & 128) != 0) {
            str5 = arizonaSuperReward.label;
        }
        if ((i & 256) != 0) {
            str6 = arizonaSuperReward.description;
        }
        String str7 = str5;
        String str8 = str6;
        Integer num4 = num3;
        String str9 = str4;
        String str10 = str3;
        Integer num5 = num2;
        return arizonaSuperReward.copy(num, str, num5, str2, str10, num4, str9, str7, str8);
    }

    public final Integer component1() {
        return this.level;
    }

    public final String component2() {
        return this.title;
    }

    public final Integer component3() {
        return this.itemID;
    }

    public final String component4() {
        return this.sysName;
    }

    public final String component5() {
        return this.status;
    }

    public final Integer component6() {
        return this.pass;
    }

    public final String component7() {
        return this.image;
    }

    public final String component8() {
        return this.label;
    }

    public final String component9() {
        return this.description;
    }

    public final ArizonaSuperReward copy(Integer num, String str, Integer num2, String str2, String str3, Integer num3, String str4, String str5, String str6) {
        return new ArizonaSuperReward(num, str, num2, str2, str3, num3, str4, str5, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ArizonaSuperReward) {
            ArizonaSuperReward arizonaSuperReward = (ArizonaSuperReward) obj;
            return Intrinsics.areEqual(this.level, arizonaSuperReward.level) && Intrinsics.areEqual(this.title, arizonaSuperReward.title) && Intrinsics.areEqual(this.itemID, arizonaSuperReward.itemID) && Intrinsics.areEqual(this.sysName, arizonaSuperReward.sysName) && Intrinsics.areEqual(this.status, arizonaSuperReward.status) && Intrinsics.areEqual(this.pass, arizonaSuperReward.pass) && Intrinsics.areEqual(this.image, arizonaSuperReward.image) && Intrinsics.areEqual(this.label, arizonaSuperReward.label) && Intrinsics.areEqual(this.description, arizonaSuperReward.description);
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.level;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.title;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.itemID;
        int hashCode3 = (hashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.sysName;
        int hashCode4 = (hashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.status;
        int hashCode5 = (hashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num3 = this.pass;
        int hashCode6 = (hashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str4 = this.image;
        int hashCode7 = (hashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.label;
        int hashCode8 = (hashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.description;
        return hashCode8 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        Integer num = this.level;
        String str = this.title;
        Integer num2 = this.itemID;
        String str2 = this.sysName;
        String str3 = this.status;
        Integer num3 = this.pass;
        String str4 = this.image;
        String str5 = this.label;
        return "ArizonaSuperReward(level=" + num + ", title=" + str + ", itemID=" + num2 + ", sysName=" + str2 + ", status=" + str3 + ", pass=" + num3 + ", image=" + str4 + ", label=" + str5 + ", description=" + this.description + ")";
    }

    public ArizonaSuperReward(Integer num, String str, Integer num2, String str2, String str3, Integer num3, String str4, String str5, String str6) {
        this.level = num;
        this.title = str;
        this.itemID = num2;
        this.sysName = str2;
        this.status = str3;
        this.pass = num3;
        this.image = str4;
        this.label = str5;
        this.description = str6;
    }

    public final Integer getLevel() {
        return this.level;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Integer getItemID() {
        return this.itemID;
    }

    public final String getSysName() {
        return this.sysName;
    }

    public final String getStatus() {
        return this.status;
    }

    public final Integer getPass() {
        return this.pass;
    }

    public final String getImage() {
        return this.image;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getDescription() {
        return this.description;
    }
}

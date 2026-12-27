package ru.mrlargha.commonui.elements.employmentNote.domain;

import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J_\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010$\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010%\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012¨\u0006&"}, d2 = {"Lru/mrlargha/commonui/elements/employmentNote/domain/FractionTasks;", "", TtmlNode.ATTR_ID, "", "title", "", "description", "type", "redwards", "", "Lru/mrlargha/commonui/elements/employmentNote/domain/RewardType;", "hint", "icon", "<init>", "(ILjava/lang/String;Ljava/lang/String;ILjava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()I", "getTitle", "()Ljava/lang/String;", "getDescription", "getType", "getRedwards", "()Ljava/util/List;", "getHint", "getIcon", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class FractionTasks {
    private final String description;
    private final String hint;
    private final String icon;
    private final int id;
    private final List<RewardType> redwards;
    private final String title;
    private final int type;

    public static FractionTasks copy$default(FractionTasks fractionTasks, int i, String str, String str2, int i2, List list, String str3, String str4, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = fractionTasks.id;
        }
        if ((i3 & 2) != 0) {
            str = fractionTasks.title;
        }
        if ((i3 & 4) != 0) {
            str2 = fractionTasks.description;
        }
        if ((i3 & 8) != 0) {
            i2 = fractionTasks.type;
        }
        List<RewardType> list2 = list;
        if ((i3 & 16) != 0) {
            list2 = fractionTasks.redwards;
        }
        if ((i3 & 32) != 0) {
            str3 = fractionTasks.hint;
        }
        if ((i3 & 64) != 0) {
            str4 = fractionTasks.icon;
        }
        String str5 = str3;
        String str6 = str4;
        List list3 = list2;
        String str7 = str2;
        return fractionTasks.copy(i, str, str7, i2, list3, str5, str6);
    }

    public final int component1() {
        return this.id;
    }

    public final String component2() {
        return this.title;
    }

    public final String component3() {
        return this.description;
    }

    public final int component4() {
        return this.type;
    }

    public final List<RewardType> component5() {
        return this.redwards;
    }

    public final String component6() {
        return this.hint;
    }

    public final String component7() {
        return this.icon;
    }

    public final FractionTasks copy(int i, String str, String str2, int i2, List<RewardType> list, String str3, String str4) {
        return new FractionTasks(i, str, str2, i2, list, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FractionTasks) {
            FractionTasks fractionTasks = (FractionTasks) obj;
            return this.id == fractionTasks.id && Intrinsics.areEqual(this.title, fractionTasks.title) && Intrinsics.areEqual(this.description, fractionTasks.description) && this.type == fractionTasks.type && Intrinsics.areEqual(this.redwards, fractionTasks.redwards) && Intrinsics.areEqual(this.hint, fractionTasks.hint) && Intrinsics.areEqual(this.icon, fractionTasks.icon);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.id) * 31;
        String str = this.title;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.description;
        int hashCode3 = (((hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Integer.hashCode(this.type)) * 31;
        List<RewardType> list = this.redwards;
        int hashCode4 = (hashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.hint;
        int hashCode5 = (hashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.icon;
        return hashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        int i = this.id;
        String str = this.title;
        String str2 = this.description;
        int i2 = this.type;
        List<RewardType> list = this.redwards;
        String str3 = this.hint;
        return "FractionTasks(id=" + i + ", title=" + str + ", description=" + str2 + ", type=" + i2 + ", redwards=" + list + ", hint=" + str3 + ", icon=" + this.icon + ")";
    }

    public FractionTasks(int i, String str, String str2, int i2, List<RewardType> list, String str3, String str4) {
        this.id = i;
        this.title = str;
        this.description = str2;
        this.type = i2;
        this.redwards = list;
        this.hint = str3;
        this.icon = str4;
    }

    public FractionTasks(int i, String str, String str2, int i2, List list, String str3, String str4, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i3 & 2) != 0 ? null : str, (i3 & 4) != 0 ? null : str2, i2, (i3 & 16) != 0 ? null : list, (i3 & 32) != 0 ? null : str3, (i3 & 64) != 0 ? null : str4);
    }

    public final int getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getDescription() {
        return this.description;
    }

    public final int getType() {
        return this.type;
    }

    public final List<RewardType> getRedwards() {
        return this.redwards;
    }

    public final String getHint() {
        return this.hint;
    }

    public final String getIcon() {
        return this.icon;
    }
}

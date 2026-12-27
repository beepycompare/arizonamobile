package ru.mrlargha.event.data;

import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0016J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u0011\u0010!\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003Jd\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010#J\u0014\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010'\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010(\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006)"}, d2 = {"Lru/mrlargha/event/data/TraderData;", "", TtmlNode.ATTR_ID, "", "img", "", "title", "description", "year", "available", "rewards", "", "Lru/mrlargha/event/data/EventReward;", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;ILjava/util/List;)V", "getId", "()I", "getImg", "()Ljava/lang/String;", "getTitle", "getDescription", "getYear", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getAvailable", "getRewards", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;ILjava/util/List;)Lru/mrlargha/event/data/TraderData;", "equals", "", "other", "hashCode", "toString", "event"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class TraderData {
    private final int available;
    private final String description;
    private final int id;
    private final String img;
    private final List<EventReward> rewards;
    private final String title;
    private final Integer year;

    public static TraderData copy$default(TraderData traderData, int i, String str, String str2, String str3, Integer num, int i2, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = traderData.id;
        }
        if ((i3 & 2) != 0) {
            str = traderData.img;
        }
        if ((i3 & 4) != 0) {
            str2 = traderData.title;
        }
        if ((i3 & 8) != 0) {
            str3 = traderData.description;
        }
        if ((i3 & 16) != 0) {
            num = traderData.year;
        }
        if ((i3 & 32) != 0) {
            i2 = traderData.available;
        }
        List<EventReward> list2 = list;
        if ((i3 & 64) != 0) {
            list2 = traderData.rewards;
        }
        int i4 = i2;
        List list3 = list2;
        Integer num2 = num;
        String str4 = str2;
        return traderData.copy(i, str, str4, str3, num2, i4, list3);
    }

    public final int component1() {
        return this.id;
    }

    public final String component2() {
        return this.img;
    }

    public final String component3() {
        return this.title;
    }

    public final String component4() {
        return this.description;
    }

    public final Integer component5() {
        return this.year;
    }

    public final int component6() {
        return this.available;
    }

    public final List<EventReward> component7() {
        return this.rewards;
    }

    public final TraderData copy(int i, String str, String str2, String str3, Integer num, int i2, List<EventReward> list) {
        return new TraderData(i, str, str2, str3, num, i2, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TraderData) {
            TraderData traderData = (TraderData) obj;
            return this.id == traderData.id && Intrinsics.areEqual(this.img, traderData.img) && Intrinsics.areEqual(this.title, traderData.title) && Intrinsics.areEqual(this.description, traderData.description) && Intrinsics.areEqual(this.year, traderData.year) && this.available == traderData.available && Intrinsics.areEqual(this.rewards, traderData.rewards);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.id) * 31;
        String str = this.img;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.title;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.description;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.year;
        int hashCode5 = (((hashCode4 + (num == null ? 0 : num.hashCode())) * 31) + Integer.hashCode(this.available)) * 31;
        List<EventReward> list = this.rewards;
        return hashCode5 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        int i = this.id;
        String str = this.img;
        String str2 = this.title;
        String str3 = this.description;
        Integer num = this.year;
        int i2 = this.available;
        return "TraderData(id=" + i + ", img=" + str + ", title=" + str2 + ", description=" + str3 + ", year=" + num + ", available=" + i2 + ", rewards=" + this.rewards + ")";
    }

    public TraderData(int i, String str, String str2, String str3, Integer num, int i2, List<EventReward> list) {
        this.id = i;
        this.img = str;
        this.title = str2;
        this.description = str3;
        this.year = num;
        this.available = i2;
        this.rewards = list;
    }

    public final int getId() {
        return this.id;
    }

    public final String getImg() {
        return this.img;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getDescription() {
        return this.description;
    }

    public final Integer getYear() {
        return this.year;
    }

    public final int getAvailable() {
        return this.available;
    }

    public final List<EventReward> getRewards() {
        return this.rewards;
    }
}

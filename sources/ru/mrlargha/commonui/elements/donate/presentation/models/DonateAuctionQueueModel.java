package ru.mrlargha.commonui.elements.donate.presentation.models;

import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b \b\u0086\b\u0018\u00002\u00020\u0001Bk\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0013J\u000b\u0010'\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010(\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0010\u0010)\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0010\u0010*\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u001bJ\u000b\u0010+\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010,\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0010\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u0010.\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010#J\u0086\u0001\u0010/\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÆ\u0001¢\u0006\u0002\u00100J\u0014\u00101\u001a\u00020\u000f2\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00103\u001a\u00020\u0003HÖ\u0081\u0004J\n\u00104\u001a\u00020\u0006HÖ\u0081\u0004R)\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0002¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R)\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0004¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0017\u0010\u0013R'\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004\u0092\u0002\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R)\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004\u0092\u0002\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0007¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR)\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004\u0092\u0002\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\t¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001d\u0010\u001bR)\u0010\n\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004\u0092\u0002\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\n¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001e\u0010\u001bR'\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004\u0092\u0002\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019R)\u0010\f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004\u0092\u0002\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\f¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b \u0010\u001bR)\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\r¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b!\u0010\u0013R)\u0010\u000e\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004\u0092\u0002\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u000e¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\"\u0010#¨\u00065"}, d2 = {"Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionQueueModel;", "", TtmlNode.ATTR_ID, "", "queuePos", RemoteConfigConstants.ResponseFieldKey.STATE, "", "startUnix", "", "endUnix", "finishedUnix", "winner", "bet", "betsCount", "youWinner", "", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Boolean;)V", "getId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "Lcom/google/gson/annotations/SerializedName;", "value", "getQueuePos", "getState", "()Ljava/lang/String;", "getStartUnix", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getEndUnix", "getFinishedUnix", "getWinner", "getBet", "getBetsCount", "getYouWinner", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Boolean;)Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionQueueModel;", "equals", "other", "hashCode", "toString", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class DonateAuctionQueueModel {
    @SerializedName("bet")
    private final Long bet;
    @SerializedName("betsCount")
    private final Integer betsCount;
    @SerializedName("endUnix")
    private final Long endUnix;
    @SerializedName("finishedUnix")
    private final Long finishedUnix;
    @SerializedName(TtmlNode.ATTR_ID)
    private final Integer id;
    @SerializedName("queuePos")
    private final Integer queuePos;
    @SerializedName("startUnix")
    private final Long startUnix;
    @SerializedName(RemoteConfigConstants.ResponseFieldKey.STATE)
    private final String state;
    @SerializedName("winner")
    private final String winner;
    @SerializedName("youWinner")
    private final Boolean youWinner;

    public static DonateAuctionQueueModel copy$default(DonateAuctionQueueModel donateAuctionQueueModel, Integer num, Integer num2, String str, Long l, Long l2, Long l3, String str2, Long l4, Integer num3, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            num = donateAuctionQueueModel.id;
        }
        if ((i & 2) != 0) {
            num2 = donateAuctionQueueModel.queuePos;
        }
        if ((i & 4) != 0) {
            str = donateAuctionQueueModel.state;
        }
        if ((i & 8) != 0) {
            l = donateAuctionQueueModel.startUnix;
        }
        if ((i & 16) != 0) {
            l2 = donateAuctionQueueModel.endUnix;
        }
        if ((i & 32) != 0) {
            l3 = donateAuctionQueueModel.finishedUnix;
        }
        if ((i & 64) != 0) {
            str2 = donateAuctionQueueModel.winner;
        }
        if ((i & 128) != 0) {
            l4 = donateAuctionQueueModel.bet;
        }
        if ((i & 256) != 0) {
            num3 = donateAuctionQueueModel.betsCount;
        }
        if ((i & 512) != 0) {
            bool = donateAuctionQueueModel.youWinner;
        }
        Integer num4 = num3;
        Boolean bool2 = bool;
        String str3 = str2;
        Long l5 = l4;
        Long l6 = l2;
        Long l7 = l3;
        return donateAuctionQueueModel.copy(num, num2, str, l, l6, l7, str3, l5, num4, bool2);
    }

    public final Integer component1() {
        return this.id;
    }

    public final Boolean component10() {
        return this.youWinner;
    }

    public final Integer component2() {
        return this.queuePos;
    }

    public final String component3() {
        return this.state;
    }

    public final Long component4() {
        return this.startUnix;
    }

    public final Long component5() {
        return this.endUnix;
    }

    public final Long component6() {
        return this.finishedUnix;
    }

    public final String component7() {
        return this.winner;
    }

    public final Long component8() {
        return this.bet;
    }

    public final Integer component9() {
        return this.betsCount;
    }

    public final DonateAuctionQueueModel copy(Integer num, Integer num2, String str, Long l, Long l2, Long l3, String str2, Long l4, Integer num3, Boolean bool) {
        return new DonateAuctionQueueModel(num, num2, str, l, l2, l3, str2, l4, num3, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DonateAuctionQueueModel) {
            DonateAuctionQueueModel donateAuctionQueueModel = (DonateAuctionQueueModel) obj;
            return Intrinsics.areEqual(this.id, donateAuctionQueueModel.id) && Intrinsics.areEqual(this.queuePos, donateAuctionQueueModel.queuePos) && Intrinsics.areEqual(this.state, donateAuctionQueueModel.state) && Intrinsics.areEqual(this.startUnix, donateAuctionQueueModel.startUnix) && Intrinsics.areEqual(this.endUnix, donateAuctionQueueModel.endUnix) && Intrinsics.areEqual(this.finishedUnix, donateAuctionQueueModel.finishedUnix) && Intrinsics.areEqual(this.winner, donateAuctionQueueModel.winner) && Intrinsics.areEqual(this.bet, donateAuctionQueueModel.bet) && Intrinsics.areEqual(this.betsCount, donateAuctionQueueModel.betsCount) && Intrinsics.areEqual(this.youWinner, donateAuctionQueueModel.youWinner);
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.id;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.queuePos;
        int hashCode2 = (hashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.state;
        int hashCode3 = (hashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.startUnix;
        int hashCode4 = (hashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.endUnix;
        int hashCode5 = (hashCode4 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.finishedUnix;
        int hashCode6 = (hashCode5 + (l3 == null ? 0 : l3.hashCode())) * 31;
        String str2 = this.winner;
        int hashCode7 = (hashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l4 = this.bet;
        int hashCode8 = (hashCode7 + (l4 == null ? 0 : l4.hashCode())) * 31;
        Integer num3 = this.betsCount;
        int hashCode9 = (hashCode8 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Boolean bool = this.youWinner;
        return hashCode9 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        Integer num = this.id;
        Integer num2 = this.queuePos;
        String str = this.state;
        Long l = this.startUnix;
        Long l2 = this.endUnix;
        Long l3 = this.finishedUnix;
        String str2 = this.winner;
        Long l4 = this.bet;
        Integer num3 = this.betsCount;
        return "DonateAuctionQueueModel(id=" + num + ", queuePos=" + num2 + ", state=" + str + ", startUnix=" + l + ", endUnix=" + l2 + ", finishedUnix=" + l3 + ", winner=" + str2 + ", bet=" + l4 + ", betsCount=" + num3 + ", youWinner=" + this.youWinner + ")";
    }

    public DonateAuctionQueueModel(Integer num, Integer num2, String str, Long l, Long l2, Long l3, String str2, Long l4, Integer num3, Boolean bool) {
        this.id = num;
        this.queuePos = num2;
        this.state = str;
        this.startUnix = l;
        this.endUnix = l2;
        this.finishedUnix = l3;
        this.winner = str2;
        this.bet = l4;
        this.betsCount = num3;
        this.youWinner = bool;
    }

    public final Integer getId() {
        return this.id;
    }

    public final Integer getQueuePos() {
        return this.queuePos;
    }

    public final String getState() {
        return this.state;
    }

    public final Long getStartUnix() {
        return this.startUnix;
    }

    public final Long getEndUnix() {
        return this.endUnix;
    }

    public final Long getFinishedUnix() {
        return this.finishedUnix;
    }

    public final String getWinner() {
        return this.winner;
    }

    public final Long getBet() {
        return this.bet;
    }

    public final Integer getBetsCount() {
        return this.betsCount;
    }

    public final Boolean getYouWinner() {
        return this.youWinner;
    }
}

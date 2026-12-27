package ru.mrlargha.commonui.elements.donate.presentation.models;

import com.arizonagames.feature.minigames.ashinspection.AshInspectionProtocol;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0014J>\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0014\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020\bHÖ\u0081\u0004J\n\u0010 \u001a\u00020\u0003HÖ\u0081\u0004R'\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0002¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR)\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004\u0092\u0002\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0004¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R)\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004\u0092\u0002\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0006¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0012\u0010\u0010R)\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004\u0092\u0002\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0007¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014¨\u0006!"}, d2 = {"Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionBidModel;", "", "name", "", "bet", "", AshInspectionProtocol.REASON_TIME, "self", "", "<init>", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;)V", "getName", "()Ljava/lang/String;", "Lcom/google/gson/annotations/SerializedName;", "value", "getBet", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getTime", "getSelf", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;)Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionBidModel;", "equals", "", "other", "hashCode", "toString", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class DonateAuctionBidModel {
    @SerializedName("bet")
    private final Long bet;
    @SerializedName("name")
    private final String name;
    @SerializedName("self")
    private final Integer self;
    @SerializedName(AshInspectionProtocol.REASON_TIME)
    private final Long time;

    public static DonateAuctionBidModel copy$default(DonateAuctionBidModel donateAuctionBidModel, String str, Long l, Long l2, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            str = donateAuctionBidModel.name;
        }
        if ((i & 2) != 0) {
            l = donateAuctionBidModel.bet;
        }
        if ((i & 4) != 0) {
            l2 = donateAuctionBidModel.time;
        }
        if ((i & 8) != 0) {
            num = donateAuctionBidModel.self;
        }
        return donateAuctionBidModel.copy(str, l, l2, num);
    }

    public final String component1() {
        return this.name;
    }

    public final Long component2() {
        return this.bet;
    }

    public final Long component3() {
        return this.time;
    }

    public final Integer component4() {
        return this.self;
    }

    public final DonateAuctionBidModel copy(String str, Long l, Long l2, Integer num) {
        return new DonateAuctionBidModel(str, l, l2, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DonateAuctionBidModel) {
            DonateAuctionBidModel donateAuctionBidModel = (DonateAuctionBidModel) obj;
            return Intrinsics.areEqual(this.name, donateAuctionBidModel.name) && Intrinsics.areEqual(this.bet, donateAuctionBidModel.bet) && Intrinsics.areEqual(this.time, donateAuctionBidModel.time) && Intrinsics.areEqual(this.self, donateAuctionBidModel.self);
        }
        return false;
    }

    public int hashCode() {
        String str = this.name;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.bet;
        int hashCode2 = (hashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.time;
        int hashCode3 = (hashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Integer num = this.self;
        return hashCode3 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        String str = this.name;
        Long l = this.bet;
        Long l2 = this.time;
        return "DonateAuctionBidModel(name=" + str + ", bet=" + l + ", time=" + l2 + ", self=" + this.self + ")";
    }

    public DonateAuctionBidModel(String str, Long l, Long l2, Integer num) {
        this.name = str;
        this.bet = l;
        this.time = l2;
        this.self = num;
    }

    public final String getName() {
        return this.name;
    }

    public final Long getBet() {
        return this.bet;
    }

    public final Long getTime() {
        return this.time;
    }

    public final Integer getSelf() {
        return this.self;
    }
}

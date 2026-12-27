package ru.mrlargha.commonui.elements.donate.presentation.models;

import com.arizona.launcher.UpdateServiceContract;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u0011\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003JD\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0019J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004R)\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0002¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR)\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0004¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u0010\u0010\fR)\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u0011\u0010\fR-\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006X\u0087\u0004\u0092\u0002\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionBidsModel;", "", "lotId", "", "reset", UpdateServiceContract.BundleKey.TOTAL, "bids", "", "Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionBidModel;", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;)V", "getLotId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "Lcom/google/gson/annotations/SerializedName;", "value", "getReset", "getTotal", "getBids", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;)Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionBidsModel;", "equals", "", "other", "hashCode", "toString", "", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class DonateAuctionBidsModel {
    @SerializedName("bids")
    private final List<DonateAuctionBidModel> bids;
    @SerializedName("lotId")
    private final Integer lotId;
    @SerializedName("reset")
    private final Integer reset;
    @SerializedName(UpdateServiceContract.BundleKey.TOTAL)
    private final Integer total;

    public static DonateAuctionBidsModel copy$default(DonateAuctionBidsModel donateAuctionBidsModel, Integer num, Integer num2, Integer num3, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            num = donateAuctionBidsModel.lotId;
        }
        if ((i & 2) != 0) {
            num2 = donateAuctionBidsModel.reset;
        }
        if ((i & 4) != 0) {
            num3 = donateAuctionBidsModel.total;
        }
        if ((i & 8) != 0) {
            list = donateAuctionBidsModel.bids;
        }
        return donateAuctionBidsModel.copy(num, num2, num3, list);
    }

    public final Integer component1() {
        return this.lotId;
    }

    public final Integer component2() {
        return this.reset;
    }

    public final Integer component3() {
        return this.total;
    }

    public final List<DonateAuctionBidModel> component4() {
        return this.bids;
    }

    public final DonateAuctionBidsModel copy(Integer num, Integer num2, Integer num3, List<DonateAuctionBidModel> list) {
        return new DonateAuctionBidsModel(num, num2, num3, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DonateAuctionBidsModel) {
            DonateAuctionBidsModel donateAuctionBidsModel = (DonateAuctionBidsModel) obj;
            return Intrinsics.areEqual(this.lotId, donateAuctionBidsModel.lotId) && Intrinsics.areEqual(this.reset, donateAuctionBidsModel.reset) && Intrinsics.areEqual(this.total, donateAuctionBidsModel.total) && Intrinsics.areEqual(this.bids, donateAuctionBidsModel.bids);
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.lotId;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.reset;
        int hashCode2 = (hashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.total;
        int hashCode3 = (hashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        List<DonateAuctionBidModel> list = this.bids;
        return hashCode3 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        Integer num = this.lotId;
        Integer num2 = this.reset;
        Integer num3 = this.total;
        return "DonateAuctionBidsModel(lotId=" + num + ", reset=" + num2 + ", total=" + num3 + ", bids=" + this.bids + ")";
    }

    public DonateAuctionBidsModel(Integer num, Integer num2, Integer num3, List<DonateAuctionBidModel> list) {
        this.lotId = num;
        this.reset = num2;
        this.total = num3;
        this.bids = list;
    }

    public final Integer getLotId() {
        return this.lotId;
    }

    public final Integer getReset() {
        return this.reset;
    }

    public final Integer getTotal() {
        return this.total;
    }

    public final List<DonateAuctionBidModel> getBids() {
        return this.bids;
    }
}

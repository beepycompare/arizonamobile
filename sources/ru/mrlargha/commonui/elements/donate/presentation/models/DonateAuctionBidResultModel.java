package ru.mrlargha.commonui.elements.donate.presentation.models;

import com.arizona.launcher.UpdateServiceContract;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0003J2\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0006HÖ\u0081\u0004R)\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0002¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR)\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u000e\u0010\nR'\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004\u0092\u0002\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionBidResultModel;", "", UpdateServiceContract.BundleKey.REQUEST_ID, "", "ok", "text", "", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", "getRequestId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "Lcom/google/gson/annotations/SerializedName;", "value", "getOk", "getText", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionBidResultModel;", "equals", "", "other", "hashCode", "toString", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class DonateAuctionBidResultModel {
    @SerializedName("ok")
    private final Integer ok;
    @SerializedName(UpdateServiceContract.BundleKey.REQUEST_ID)
    private final Integer requestId;
    @SerializedName("text")
    private final String text;

    public static DonateAuctionBidResultModel copy$default(DonateAuctionBidResultModel donateAuctionBidResultModel, Integer num, Integer num2, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            num = donateAuctionBidResultModel.requestId;
        }
        if ((i & 2) != 0) {
            num2 = donateAuctionBidResultModel.ok;
        }
        if ((i & 4) != 0) {
            str = donateAuctionBidResultModel.text;
        }
        return donateAuctionBidResultModel.copy(num, num2, str);
    }

    public final Integer component1() {
        return this.requestId;
    }

    public final Integer component2() {
        return this.ok;
    }

    public final String component3() {
        return this.text;
    }

    public final DonateAuctionBidResultModel copy(Integer num, Integer num2, String str) {
        return new DonateAuctionBidResultModel(num, num2, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DonateAuctionBidResultModel) {
            DonateAuctionBidResultModel donateAuctionBidResultModel = (DonateAuctionBidResultModel) obj;
            return Intrinsics.areEqual(this.requestId, donateAuctionBidResultModel.requestId) && Intrinsics.areEqual(this.ok, donateAuctionBidResultModel.ok) && Intrinsics.areEqual(this.text, donateAuctionBidResultModel.text);
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.requestId;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.ok;
        int hashCode2 = (hashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.text;
        return hashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        Integer num = this.requestId;
        Integer num2 = this.ok;
        return "DonateAuctionBidResultModel(requestId=" + num + ", ok=" + num2 + ", text=" + this.text + ")";
    }

    public DonateAuctionBidResultModel(Integer num, Integer num2, String str) {
        this.requestId = num;
        this.ok = num2;
        this.text = str;
    }

    public final Integer getRequestId() {
        return this.requestId;
    }

    public final Integer getOk() {
        return this.ok;
    }

    public final String getText() {
        return this.text;
    }
}

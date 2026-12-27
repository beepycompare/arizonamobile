package com.arizonagames.feature.arizona.bank;

import androidx.media3.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u000bHÆ\u0003JQ\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0014\u0010\u001f\u001a\u00020\u000b2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010!\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\"\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0016¨\u0006#"}, d2 = {"Lcom/arizonagames/feature/arizona/bank/BankLotteryRewardInfo;", "", TtmlNode.ATTR_ID, "", "name", "", "winner", "imgPath", "bgColor", "enchant", "isMine", "", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZ)V", "getId", "()I", "getName", "()Ljava/lang/String;", "getWinner", "getImgPath", "getBgColor", "getEnchant", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "bank"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class BankLotteryRewardInfo {
    private final String bgColor;
    private final int enchant;
    private final int id;
    private final String imgPath;
    private final boolean isMine;
    private final String name;
    private final String winner;

    public BankLotteryRewardInfo() {
        this(0, null, null, null, null, 0, false, 127, null);
    }

    public static BankLotteryRewardInfo copy$default(BankLotteryRewardInfo bankLotteryRewardInfo, int i, String str, String str2, String str3, String str4, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = bankLotteryRewardInfo.id;
        }
        if ((i3 & 2) != 0) {
            str = bankLotteryRewardInfo.name;
        }
        if ((i3 & 4) != 0) {
            str2 = bankLotteryRewardInfo.winner;
        }
        if ((i3 & 8) != 0) {
            str3 = bankLotteryRewardInfo.imgPath;
        }
        if ((i3 & 16) != 0) {
            str4 = bankLotteryRewardInfo.bgColor;
        }
        if ((i3 & 32) != 0) {
            i2 = bankLotteryRewardInfo.enchant;
        }
        if ((i3 & 64) != 0) {
            z = bankLotteryRewardInfo.isMine;
        }
        int i4 = i2;
        boolean z2 = z;
        String str5 = str4;
        String str6 = str2;
        return bankLotteryRewardInfo.copy(i, str, str6, str3, str5, i4, z2);
    }

    public final int component1() {
        return this.id;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.winner;
    }

    public final String component4() {
        return this.imgPath;
    }

    public final String component5() {
        return this.bgColor;
    }

    public final int component6() {
        return this.enchant;
    }

    public final boolean component7() {
        return this.isMine;
    }

    public final BankLotteryRewardInfo copy(int i, String name, String str, String imgPath, String bgColor, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(imgPath, "imgPath");
        Intrinsics.checkNotNullParameter(bgColor, "bgColor");
        return new BankLotteryRewardInfo(i, name, str, imgPath, bgColor, i2, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BankLotteryRewardInfo) {
            BankLotteryRewardInfo bankLotteryRewardInfo = (BankLotteryRewardInfo) obj;
            return this.id == bankLotteryRewardInfo.id && Intrinsics.areEqual(this.name, bankLotteryRewardInfo.name) && Intrinsics.areEqual(this.winner, bankLotteryRewardInfo.winner) && Intrinsics.areEqual(this.imgPath, bankLotteryRewardInfo.imgPath) && Intrinsics.areEqual(this.bgColor, bankLotteryRewardInfo.bgColor) && this.enchant == bankLotteryRewardInfo.enchant && this.isMine == bankLotteryRewardInfo.isMine;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((Integer.hashCode(this.id) * 31) + this.name.hashCode()) * 31;
        String str = this.winner;
        return ((((((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.imgPath.hashCode()) * 31) + this.bgColor.hashCode()) * 31) + Integer.hashCode(this.enchant)) * 31) + Boolean.hashCode(this.isMine);
    }

    public String toString() {
        int i = this.id;
        String str = this.name;
        String str2 = this.winner;
        String str3 = this.imgPath;
        String str4 = this.bgColor;
        int i2 = this.enchant;
        return "BankLotteryRewardInfo(id=" + i + ", name=" + str + ", winner=" + str2 + ", imgPath=" + str3 + ", bgColor=" + str4 + ", enchant=" + i2 + ", isMine=" + this.isMine + ")";
    }

    public BankLotteryRewardInfo(int i, String name, String str, String imgPath, String bgColor, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(imgPath, "imgPath");
        Intrinsics.checkNotNullParameter(bgColor, "bgColor");
        this.id = i;
        this.name = name;
        this.winner = str;
        this.imgPath = imgPath;
        this.bgColor = bgColor;
        this.enchant = i2;
        this.isMine = z;
    }

    public BankLotteryRewardInfo(int i, String str, String str2, String str3, String str4, int i2, boolean z, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? "" : str, (i3 & 4) != 0 ? null : str2, (i3 & 8) != 0 ? "" : str3, (i3 & 16) != 0 ? "" : str4, (i3 & 32) != 0 ? 0 : i2, (i3 & 64) != 0 ? false : z);
    }

    public final int getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getWinner() {
        return this.winner;
    }

    public final String getImgPath() {
        return this.imgPath;
    }

    public final String getBgColor() {
        return this.bgColor;
    }

    public final int getEnchant() {
        return this.enchant;
    }

    public final boolean isMine() {
        return this.isMine;
    }
}

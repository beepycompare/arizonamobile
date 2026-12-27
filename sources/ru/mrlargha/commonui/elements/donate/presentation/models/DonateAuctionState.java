package ru.mrlargha.commonui.elements.donate.presentation.models;

import androidx.compose.runtime.composer.linkbuffer.GroupFlagsKt;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\bZ\b\u0086\b\u0018\u00002\u00020\u0001Bß\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0013\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0011\u0012\u0006\u0010\u0015\u001a\u00020\u0011\u0012\u0006\u0010\u0016\u001a\u00020\u0005\u0012\u0006\u0010\u0017\u001a\u00020\u0005\u0012\u0006\u0010\u0018\u001a\u00020\u0011\u0012\u0006\u0010\u0019\u001a\u00020\u0011\u0012\u0006\u0010\u001a\u001a\u00020\u0011\u0012\u0006\u0010\u001b\u001a\u00020\n\u0012\u0006\u0010\u001c\u001a\u00020\u0005\u0012\u0006\u0010\u001d\u001a\u00020\u0011\u0012\u0006\u0010\u001e\u001a\u00020\u0005\u0012\u0006\u0010\u001f\u001a\u00020\u0005\u0012\u0006\u0010 \u001a\u00020\n\u0012\u0006\u0010!\u001a\u00020\u0011\u0012\u0006\u0010\"\u001a\u00020\u0011\u0012\u0006\u0010#\u001a\u00020\u0003¢\u0006\u0004\b$\u0010%J\t\u0010K\u001a\u00020\u0003HÆ\u0003J\t\u0010L\u001a\u00020\u0005HÆ\u0003J\t\u0010M\u001a\u00020\u0007HÆ\u0003J\t\u0010N\u001a\u00020\u0005HÆ\u0003J\t\u0010O\u001a\u00020\nHÆ\u0003J\t\u0010P\u001a\u00020\nHÆ\u0003J\t\u0010Q\u001a\u00020\rHÆ\u0003J\t\u0010R\u001a\u00020\u000fHÆ\u0003J\t\u0010S\u001a\u00020\u0011HÆ\u0003J\t\u0010T\u001a\u00020\u0011HÆ\u0003J\t\u0010U\u001a\u00020\u0011HÆ\u0003J\t\u0010V\u001a\u00020\u0011HÆ\u0003J\t\u0010W\u001a\u00020\u0011HÆ\u0003J\t\u0010X\u001a\u00020\u0005HÆ\u0003J\t\u0010Y\u001a\u00020\u0005HÆ\u0003J\t\u0010Z\u001a\u00020\u0011HÆ\u0003J\t\u0010[\u001a\u00020\u0011HÆ\u0003J\t\u0010\\\u001a\u00020\u0011HÆ\u0003J\t\u0010]\u001a\u00020\nHÆ\u0003J\t\u0010^\u001a\u00020\u0005HÆ\u0003J\t\u0010_\u001a\u00020\u0011HÆ\u0003J\t\u0010`\u001a\u00020\u0005HÆ\u0003J\t\u0010a\u001a\u00020\u0005HÆ\u0003J\t\u0010b\u001a\u00020\nHÆ\u0003J\t\u0010c\u001a\u00020\u0011HÆ\u0003J\t\u0010d\u001a\u00020\u0011HÆ\u0003J\t\u0010e\u001a\u00020\u0003HÆ\u0003J\u0097\u0002\u0010f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00112\b\b\u0002\u0010\u0015\u001a\u00020\u00112\b\b\u0002\u0010\u0016\u001a\u00020\u00052\b\b\u0002\u0010\u0017\u001a\u00020\u00052\b\b\u0002\u0010\u0018\u001a\u00020\u00112\b\b\u0002\u0010\u0019\u001a\u00020\u00112\b\b\u0002\u0010\u001a\u001a\u00020\u00112\b\b\u0002\u0010\u001b\u001a\u00020\n2\b\b\u0002\u0010\u001c\u001a\u00020\u00052\b\b\u0002\u0010\u001d\u001a\u00020\u00112\b\b\u0002\u0010\u001e\u001a\u00020\u00052\b\b\u0002\u0010\u001f\u001a\u00020\u00052\b\b\u0002\u0010 \u001a\u00020\n2\b\b\u0002\u0010!\u001a\u00020\u00112\b\b\u0002\u0010\"\u001a\u00020\u00112\b\b\u0002\u0010#\u001a\u00020\u0003HÆ\u0001J\u0014\u0010g\u001a\u00020\u00032\b\u0010h\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010i\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010j\u001a\u00020\nHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b,\u0010)R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b/\u0010.R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0011\u0010\u0012\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b6\u00105R\u0011\u0010\u0013\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b7\u00105R\u0011\u0010\u0014\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b8\u00105R\u0011\u0010\u0015\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b9\u00105R\u0011\u0010\u0016\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b:\u0010)R\u0011\u0010\u0017\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b;\u0010)R\u0011\u0010\u0018\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b<\u00105R\u0011\u0010\u0019\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b=\u00105R\u0011\u0010\u001a\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b>\u00105R\u0011\u0010\u001b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b?\u0010.R\u0011\u0010\u001c\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b@\u0010)R\u0011\u0010\u001d\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\bA\u00105R\u0011\u0010\u001e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bB\u0010)R\u0011\u0010\u001f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bC\u0010)R\u0011\u0010 \u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\bD\u0010.R\u0011\u0010!\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\bE\u00105R\u0011\u0010\"\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\bF\u00105R\u0011\u0010#\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010'R\u0011\u0010G\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\bH\u0010'R\u0011\u0010I\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\bJ\u0010.¨\u0006k"}, d2 = {"Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionState;", "", "available", "", TtmlNode.ATTR_ID, "", "image", "Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionImage;", "count", "name", "", "tag", FirebaseAnalytics.Param.CURRENCY, "Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionCurrency;", "lotState", "Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionLotState;", "startPrice", "", FirebaseAnalytics.Param.PRICE, "betStep", "minimumBet", "maxBet", "currentLot", "totalLots", "startUnix", "endUnix", "finishedUnix", "leaderName", "leaderId", "leaderMoney", "betsCount", "nextId", "nextName", "nextStartUnix", "balance", "isLeader", "<init>", "(ZILru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionImage;ILjava/lang/String;Ljava/lang/String;Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionCurrency;Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionLotState;JJJJJIIJJJLjava/lang/String;IJIILjava/lang/String;JJZ)V", "getAvailable", "()Z", "getId", "()I", "getImage", "()Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionImage;", "getCount", "getName", "()Ljava/lang/String;", "getTag", "getCurrency", "()Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionCurrency;", "getLotState", "()Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionLotState;", "getStartPrice", "()J", "getPrice", "getBetStep", "getMinimumBet", "getMaxBet", "getCurrentLot", "getTotalLots", "getStartUnix", "getEndUnix", "getFinishedUnix", "getLeaderName", "getLeaderId", "getLeaderMoney", "getBetsCount", "getNextId", "getNextName", "getNextStartUnix", "getBalance", "hasLeader", "getHasLeader", "displayName", "getDisplayName", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "copy", "equals", "other", "hashCode", "toString", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class DonateAuctionState {
    private final boolean available;
    private final long balance;
    private final long betStep;
    private final int betsCount;
    private final int count;
    private final DonateAuctionCurrency currency;
    private final int currentLot;
    private final long endUnix;
    private final long finishedUnix;
    private final int id;
    private final DonateAuctionImage image;
    private final boolean isLeader;
    private final int leaderId;
    private final long leaderMoney;
    private final String leaderName;
    private final DonateAuctionLotState lotState;
    private final long maxBet;
    private final long minimumBet;
    private final String name;
    private final int nextId;
    private final String nextName;
    private final long nextStartUnix;
    private final long price;
    private final long startPrice;
    private final long startUnix;
    private final String tag;
    private final int totalLots;

    public static DonateAuctionState copy$default(DonateAuctionState donateAuctionState, boolean z, int i, DonateAuctionImage donateAuctionImage, int i2, String str, String str2, DonateAuctionCurrency donateAuctionCurrency, DonateAuctionLotState donateAuctionLotState, long j, long j2, long j3, long j4, long j5, int i3, int i4, long j6, long j7, long j8, String str3, int i5, long j9, int i6, int i7, String str4, long j10, long j11, boolean z2, int i8, Object obj) {
        boolean z3;
        long j12;
        long j13;
        long j14;
        String str5;
        int i9;
        long j15;
        int i10;
        int i11;
        String str6;
        long j16;
        int i12;
        long j17;
        long j18;
        long j19;
        long j20;
        long j21;
        int i13;
        long j22;
        DonateAuctionImage donateAuctionImage2;
        int i14;
        String str7;
        String str8;
        DonateAuctionCurrency donateAuctionCurrency2;
        DonateAuctionLotState donateAuctionLotState2;
        boolean z4 = (i8 & 1) != 0 ? donateAuctionState.available : z;
        int i15 = (i8 & 2) != 0 ? donateAuctionState.id : i;
        DonateAuctionImage donateAuctionImage3 = (i8 & 4) != 0 ? donateAuctionState.image : donateAuctionImage;
        int i16 = (i8 & 8) != 0 ? donateAuctionState.count : i2;
        String str9 = (i8 & 16) != 0 ? donateAuctionState.name : str;
        String str10 = (i8 & 32) != 0 ? donateAuctionState.tag : str2;
        DonateAuctionCurrency donateAuctionCurrency3 = (i8 & 64) != 0 ? donateAuctionState.currency : donateAuctionCurrency;
        DonateAuctionLotState donateAuctionLotState3 = (i8 & 128) != 0 ? donateAuctionState.lotState : donateAuctionLotState;
        long j23 = (i8 & 256) != 0 ? donateAuctionState.startPrice : j;
        long j24 = (i8 & 512) != 0 ? donateAuctionState.price : j2;
        long j25 = (i8 & 1024) != 0 ? donateAuctionState.betStep : j3;
        boolean z5 = z4;
        int i17 = i15;
        long j26 = (i8 & 2048) != 0 ? donateAuctionState.minimumBet : j4;
        long j27 = (i8 & 4096) != 0 ? donateAuctionState.maxBet : j5;
        int i18 = (i8 & 8192) != 0 ? donateAuctionState.currentLot : i3;
        int i19 = (i8 & 16384) != 0 ? donateAuctionState.totalLots : i4;
        int i20 = i18;
        long j28 = (i8 & 32768) != 0 ? donateAuctionState.startUnix : j6;
        long j29 = (i8 & 65536) != 0 ? donateAuctionState.endUnix : j7;
        long j30 = (i8 & 131072) != 0 ? donateAuctionState.finishedUnix : j8;
        String str11 = (i8 & 262144) != 0 ? donateAuctionState.leaderName : str3;
        int i21 = (i8 & 524288) != 0 ? donateAuctionState.leaderId : i5;
        long j31 = (i8 & 1048576) != 0 ? donateAuctionState.leaderMoney : j9;
        int i22 = (i8 & 2097152) != 0 ? donateAuctionState.betsCount : i6;
        int i23 = (i8 & 4194304) != 0 ? donateAuctionState.nextId : i7;
        int i24 = i22;
        String str12 = (i8 & 8388608) != 0 ? donateAuctionState.nextName : str4;
        int i25 = i23;
        long j32 = (i8 & 16777216) != 0 ? donateAuctionState.nextStartUnix : j10;
        long j33 = (i8 & GroupFlagsKt.HasAuxSlotFlag) != 0 ? donateAuctionState.balance : j11;
        if ((i8 & 67108864) != 0) {
            j12 = j33;
            z3 = donateAuctionState.isLeader;
            j14 = j30;
            str5 = str11;
            i9 = i21;
            j15 = j31;
            i10 = i24;
            i11 = i25;
            str6 = str12;
            j16 = j32;
            i12 = i19;
            j18 = j24;
            j19 = j25;
            j20 = j26;
            j21 = j27;
            i13 = i20;
            j22 = j28;
            j13 = j29;
            donateAuctionImage2 = donateAuctionImage3;
            i14 = i16;
            str7 = str9;
            str8 = str10;
            donateAuctionCurrency2 = donateAuctionCurrency3;
            donateAuctionLotState2 = donateAuctionLotState3;
            j17 = j23;
        } else {
            z3 = z2;
            j12 = j33;
            j13 = j29;
            j14 = j30;
            str5 = str11;
            i9 = i21;
            j15 = j31;
            i10 = i24;
            i11 = i25;
            str6 = str12;
            j16 = j32;
            i12 = i19;
            j17 = j23;
            j18 = j24;
            j19 = j25;
            j20 = j26;
            j21 = j27;
            i13 = i20;
            j22 = j28;
            donateAuctionImage2 = donateAuctionImage3;
            i14 = i16;
            str7 = str9;
            str8 = str10;
            donateAuctionCurrency2 = donateAuctionCurrency3;
            donateAuctionLotState2 = donateAuctionLotState3;
        }
        return donateAuctionState.copy(z5, i17, donateAuctionImage2, i14, str7, str8, donateAuctionCurrency2, donateAuctionLotState2, j17, j18, j19, j20, j21, i13, i12, j22, j13, j14, str5, i9, j15, i10, i11, str6, j16, j12, z3);
    }

    public final boolean component1() {
        return this.available;
    }

    public final long component10() {
        return this.price;
    }

    public final long component11() {
        return this.betStep;
    }

    public final long component12() {
        return this.minimumBet;
    }

    public final long component13() {
        return this.maxBet;
    }

    public final int component14() {
        return this.currentLot;
    }

    public final int component15() {
        return this.totalLots;
    }

    public final long component16() {
        return this.startUnix;
    }

    public final long component17() {
        return this.endUnix;
    }

    public final long component18() {
        return this.finishedUnix;
    }

    public final String component19() {
        return this.leaderName;
    }

    public final int component2() {
        return this.id;
    }

    public final int component20() {
        return this.leaderId;
    }

    public final long component21() {
        return this.leaderMoney;
    }

    public final int component22() {
        return this.betsCount;
    }

    public final int component23() {
        return this.nextId;
    }

    public final String component24() {
        return this.nextName;
    }

    public final long component25() {
        return this.nextStartUnix;
    }

    public final long component26() {
        return this.balance;
    }

    public final boolean component27() {
        return this.isLeader;
    }

    public final DonateAuctionImage component3() {
        return this.image;
    }

    public final int component4() {
        return this.count;
    }

    public final String component5() {
        return this.name;
    }

    public final String component6() {
        return this.tag;
    }

    public final DonateAuctionCurrency component7() {
        return this.currency;
    }

    public final DonateAuctionLotState component8() {
        return this.lotState;
    }

    public final long component9() {
        return this.startPrice;
    }

    public final DonateAuctionState copy(boolean z, int i, DonateAuctionImage image, int i2, String name, String tag, DonateAuctionCurrency currency, DonateAuctionLotState lotState, long j, long j2, long j3, long j4, long j5, int i3, int i4, long j6, long j7, long j8, String leaderName, int i5, long j9, int i6, int i7, String nextName, long j10, long j11, boolean z2) {
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(lotState, "lotState");
        Intrinsics.checkNotNullParameter(leaderName, "leaderName");
        Intrinsics.checkNotNullParameter(nextName, "nextName");
        return new DonateAuctionState(z, i, image, i2, name, tag, currency, lotState, j, j2, j3, j4, j5, i3, i4, j6, j7, j8, leaderName, i5, j9, i6, i7, nextName, j10, j11, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DonateAuctionState) {
            DonateAuctionState donateAuctionState = (DonateAuctionState) obj;
            return this.available == donateAuctionState.available && this.id == donateAuctionState.id && Intrinsics.areEqual(this.image, donateAuctionState.image) && this.count == donateAuctionState.count && Intrinsics.areEqual(this.name, donateAuctionState.name) && Intrinsics.areEqual(this.tag, donateAuctionState.tag) && this.currency == donateAuctionState.currency && this.lotState == donateAuctionState.lotState && this.startPrice == donateAuctionState.startPrice && this.price == donateAuctionState.price && this.betStep == donateAuctionState.betStep && this.minimumBet == donateAuctionState.minimumBet && this.maxBet == donateAuctionState.maxBet && this.currentLot == donateAuctionState.currentLot && this.totalLots == donateAuctionState.totalLots && this.startUnix == donateAuctionState.startUnix && this.endUnix == donateAuctionState.endUnix && this.finishedUnix == donateAuctionState.finishedUnix && Intrinsics.areEqual(this.leaderName, donateAuctionState.leaderName) && this.leaderId == donateAuctionState.leaderId && this.leaderMoney == donateAuctionState.leaderMoney && this.betsCount == donateAuctionState.betsCount && this.nextId == donateAuctionState.nextId && Intrinsics.areEqual(this.nextName, donateAuctionState.nextName) && this.nextStartUnix == donateAuctionState.nextStartUnix && this.balance == donateAuctionState.balance && this.isLeader == donateAuctionState.isLeader;
        }
        return false;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((((((((((((Boolean.hashCode(this.available) * 31) + Integer.hashCode(this.id)) * 31) + this.image.hashCode()) * 31) + Integer.hashCode(this.count)) * 31) + this.name.hashCode()) * 31) + this.tag.hashCode()) * 31) + this.currency.hashCode()) * 31) + this.lotState.hashCode()) * 31) + Long.hashCode(this.startPrice)) * 31) + Long.hashCode(this.price)) * 31) + Long.hashCode(this.betStep)) * 31) + Long.hashCode(this.minimumBet)) * 31) + Long.hashCode(this.maxBet)) * 31) + Integer.hashCode(this.currentLot)) * 31) + Integer.hashCode(this.totalLots)) * 31) + Long.hashCode(this.startUnix)) * 31) + Long.hashCode(this.endUnix)) * 31) + Long.hashCode(this.finishedUnix)) * 31) + this.leaderName.hashCode()) * 31) + Integer.hashCode(this.leaderId)) * 31) + Long.hashCode(this.leaderMoney)) * 31) + Integer.hashCode(this.betsCount)) * 31) + Integer.hashCode(this.nextId)) * 31) + this.nextName.hashCode()) * 31) + Long.hashCode(this.nextStartUnix)) * 31) + Long.hashCode(this.balance)) * 31) + Boolean.hashCode(this.isLeader);
    }

    public String toString() {
        boolean z = this.available;
        int i = this.id;
        DonateAuctionImage donateAuctionImage = this.image;
        int i2 = this.count;
        String str = this.name;
        String str2 = this.tag;
        DonateAuctionCurrency donateAuctionCurrency = this.currency;
        DonateAuctionLotState donateAuctionLotState = this.lotState;
        long j = this.startPrice;
        long j2 = this.price;
        long j3 = this.betStep;
        long j4 = this.minimumBet;
        long j5 = this.maxBet;
        int i3 = this.currentLot;
        int i4 = this.totalLots;
        long j6 = this.startUnix;
        long j7 = this.endUnix;
        long j8 = this.finishedUnix;
        String str3 = this.leaderName;
        int i5 = this.leaderId;
        long j9 = this.leaderMoney;
        int i6 = this.betsCount;
        int i7 = this.nextId;
        String str4 = this.nextName;
        long j10 = this.nextStartUnix;
        long j11 = this.balance;
        return "DonateAuctionState(available=" + z + ", id=" + i + ", image=" + donateAuctionImage + ", count=" + i2 + ", name=" + str + ", tag=" + str2 + ", currency=" + donateAuctionCurrency + ", lotState=" + donateAuctionLotState + ", startPrice=" + j + ", price=" + j2 + ", betStep=" + j3 + ", minimumBet=" + j4 + ", maxBet=" + j5 + ", currentLot=" + i3 + ", totalLots=" + i4 + ", startUnix=" + j6 + ", endUnix=" + j7 + ", finishedUnix=" + j8 + ", leaderName=" + str3 + ", leaderId=" + i5 + ", leaderMoney=" + j9 + ", betsCount=" + i6 + ", nextId=" + i7 + ", nextName=" + str4 + ", nextStartUnix=" + j10 + ", balance=" + j11 + ", isLeader=" + this.isLeader + ")";
    }

    public DonateAuctionState(boolean z, int i, DonateAuctionImage image, int i2, String name, String tag, DonateAuctionCurrency currency, DonateAuctionLotState lotState, long j, long j2, long j3, long j4, long j5, int i3, int i4, long j6, long j7, long j8, String leaderName, int i5, long j9, int i6, int i7, String nextName, long j10, long j11, boolean z2) {
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(lotState, "lotState");
        Intrinsics.checkNotNullParameter(leaderName, "leaderName");
        Intrinsics.checkNotNullParameter(nextName, "nextName");
        this.available = z;
        this.id = i;
        this.image = image;
        this.count = i2;
        this.name = name;
        this.tag = tag;
        this.currency = currency;
        this.lotState = lotState;
        this.startPrice = j;
        this.price = j2;
        this.betStep = j3;
        this.minimumBet = j4;
        this.maxBet = j5;
        this.currentLot = i3;
        this.totalLots = i4;
        this.startUnix = j6;
        this.endUnix = j7;
        this.finishedUnix = j8;
        this.leaderName = leaderName;
        this.leaderId = i5;
        this.leaderMoney = j9;
        this.betsCount = i6;
        this.nextId = i7;
        this.nextName = nextName;
        this.nextStartUnix = j10;
        this.balance = j11;
        this.isLeader = z2;
    }

    public final boolean getAvailable() {
        return this.available;
    }

    public final int getId() {
        return this.id;
    }

    public final DonateAuctionImage getImage() {
        return this.image;
    }

    public final int getCount() {
        return this.count;
    }

    public final String getName() {
        return this.name;
    }

    public final String getTag() {
        return this.tag;
    }

    public final DonateAuctionCurrency getCurrency() {
        return this.currency;
    }

    public final DonateAuctionLotState getLotState() {
        return this.lotState;
    }

    public final long getStartPrice() {
        return this.startPrice;
    }

    public final long getPrice() {
        return this.price;
    }

    public final long getBetStep() {
        return this.betStep;
    }

    public final long getMinimumBet() {
        return this.minimumBet;
    }

    public final long getMaxBet() {
        return this.maxBet;
    }

    public final int getCurrentLot() {
        return this.currentLot;
    }

    public final int getTotalLots() {
        return this.totalLots;
    }

    public final long getStartUnix() {
        return this.startUnix;
    }

    public final long getEndUnix() {
        return this.endUnix;
    }

    public final long getFinishedUnix() {
        return this.finishedUnix;
    }

    public final String getLeaderName() {
        return this.leaderName;
    }

    public final int getLeaderId() {
        return this.leaderId;
    }

    public final long getLeaderMoney() {
        return this.leaderMoney;
    }

    public final int getBetsCount() {
        return this.betsCount;
    }

    public final int getNextId() {
        return this.nextId;
    }

    public final String getNextName() {
        return this.nextName;
    }

    public final long getNextStartUnix() {
        return this.nextStartUnix;
    }

    public final long getBalance() {
        return this.balance;
    }

    public final boolean isLeader() {
        return this.isLeader;
    }

    public final boolean getHasLeader() {
        return (this.betsCount <= 0 || StringsKt.isBlank(this.leaderName) || this.lotState == DonateAuctionLotState.CANCELED) ? false : true;
    }

    public final String getDisplayName() {
        int i = this.count;
        String str = this.name;
        return i > 1 ? str + " x" + i : str;
    }
}

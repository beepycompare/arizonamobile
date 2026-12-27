package ru.mrlargha.commonui.elements.donate.presentation.models;

import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b/\b\u0086\b\u0018\u00002\u00020\u0001Bw\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\r\u0012\u0006\u0010\u0013\u001a\u00020\u0007\u0012\u0006\u0010\u0014\u001a\u00020\r\u0012\u0006\u0010\u0015\u001a\u00020\u0003\u0012\u0006\u0010\u0016\u001a\u00020\u0011¢\u0006\u0004\b\u0017\u0010\u0018J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0005HÆ\u0003J\t\u0010/\u001a\u00020\u0007HÆ\u0003J\t\u00100\u001a\u00020\tHÆ\u0003J\t\u00101\u001a\u00020\u000bHÆ\u0003J\t\u00102\u001a\u00020\rHÆ\u0003J\t\u00103\u001a\u00020\rHÆ\u0003J\t\u00104\u001a\u00020\rHÆ\u0003J\t\u00105\u001a\u00020\u0011HÆ\u0003J\t\u00106\u001a\u00020\rHÆ\u0003J\t\u00107\u001a\u00020\u0007HÆ\u0003J\t\u00108\u001a\u00020\rHÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0011HÆ\u0003J\u0095\u0001\u0010;\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\r2\b\b\u0002\u0010\u0013\u001a\u00020\u00072\b\b\u0002\u0010\u0014\u001a\u00020\r2\b\b\u0002\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u0011HÆ\u0001J\u0014\u0010<\u001a\u00020\u00112\b\u0010=\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010>\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010?\u001a\u00020\u0007HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u000e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b%\u0010$R\u0011\u0010\u000f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b&\u0010$R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010'R\u0011\u0010\u0012\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b(\u0010$R\u0011\u0010\u0013\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001eR\u0011\u0010\u0014\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b*\u0010$R\u0011\u0010\u0015\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001aR\u0011\u0010\u0016\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b,\u0010'¨\u0006@"}, d2 = {"Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionLotCard;", "", TtmlNode.ATTR_ID, "", "image", "Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionImage;", "name", "", FirebaseAnalytics.Param.CURRENCY, "Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionCurrency;", RemoteConfigConstants.ResponseFieldKey.STATE, "Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionLotState;", "startPrice", "", "betStep", "startUnix", "isNext", "", "finishedUnix", "winner", "bet", "betsCount", "youWinner", "<init>", "(ILru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionImage;Ljava/lang/String;Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionCurrency;Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionLotState;JJJZJLjava/lang/String;JIZ)V", "getId", "()I", "getImage", "()Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionImage;", "getName", "()Ljava/lang/String;", "getCurrency", "()Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionCurrency;", "getState", "()Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionLotState;", "getStartPrice", "()J", "getBetStep", "getStartUnix", "()Z", "getFinishedUnix", "getWinner", "getBet", "getBetsCount", "getYouWinner", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", "other", "hashCode", "toString", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class DonateAuctionLotCard {
    private final long bet;
    private final long betStep;
    private final int betsCount;
    private final DonateAuctionCurrency currency;
    private final long finishedUnix;
    private final int id;
    private final DonateAuctionImage image;
    private final boolean isNext;
    private final String name;
    private final long startPrice;
    private final long startUnix;
    private final DonateAuctionLotState state;
    private final String winner;
    private final boolean youWinner;

    public final int component1() {
        return this.id;
    }

    public final long component10() {
        return this.finishedUnix;
    }

    public final String component11() {
        return this.winner;
    }

    public final long component12() {
        return this.bet;
    }

    public final int component13() {
        return this.betsCount;
    }

    public final boolean component14() {
        return this.youWinner;
    }

    public final DonateAuctionImage component2() {
        return this.image;
    }

    public final String component3() {
        return this.name;
    }

    public final DonateAuctionCurrency component4() {
        return this.currency;
    }

    public final DonateAuctionLotState component5() {
        return this.state;
    }

    public final long component6() {
        return this.startPrice;
    }

    public final long component7() {
        return this.betStep;
    }

    public final long component8() {
        return this.startUnix;
    }

    public final boolean component9() {
        return this.isNext;
    }

    public final DonateAuctionLotCard copy(int i, DonateAuctionImage image, String name, DonateAuctionCurrency currency, DonateAuctionLotState state, long j, long j2, long j3, boolean z, long j4, String winner, long j5, int i2, boolean z2) {
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(winner, "winner");
        return new DonateAuctionLotCard(i, image, name, currency, state, j, j2, j3, z, j4, winner, j5, i2, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DonateAuctionLotCard) {
            DonateAuctionLotCard donateAuctionLotCard = (DonateAuctionLotCard) obj;
            return this.id == donateAuctionLotCard.id && Intrinsics.areEqual(this.image, donateAuctionLotCard.image) && Intrinsics.areEqual(this.name, donateAuctionLotCard.name) && this.currency == donateAuctionLotCard.currency && this.state == donateAuctionLotCard.state && this.startPrice == donateAuctionLotCard.startPrice && this.betStep == donateAuctionLotCard.betStep && this.startUnix == donateAuctionLotCard.startUnix && this.isNext == donateAuctionLotCard.isNext && this.finishedUnix == donateAuctionLotCard.finishedUnix && Intrinsics.areEqual(this.winner, donateAuctionLotCard.winner) && this.bet == donateAuctionLotCard.bet && this.betsCount == donateAuctionLotCard.betsCount && this.youWinner == donateAuctionLotCard.youWinner;
        }
        return false;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((Integer.hashCode(this.id) * 31) + this.image.hashCode()) * 31) + this.name.hashCode()) * 31) + this.currency.hashCode()) * 31) + this.state.hashCode()) * 31) + Long.hashCode(this.startPrice)) * 31) + Long.hashCode(this.betStep)) * 31) + Long.hashCode(this.startUnix)) * 31) + Boolean.hashCode(this.isNext)) * 31) + Long.hashCode(this.finishedUnix)) * 31) + this.winner.hashCode()) * 31) + Long.hashCode(this.bet)) * 31) + Integer.hashCode(this.betsCount)) * 31) + Boolean.hashCode(this.youWinner);
    }

    public String toString() {
        int i = this.id;
        DonateAuctionImage donateAuctionImage = this.image;
        String str = this.name;
        DonateAuctionCurrency donateAuctionCurrency = this.currency;
        DonateAuctionLotState donateAuctionLotState = this.state;
        long j = this.startPrice;
        long j2 = this.betStep;
        long j3 = this.startUnix;
        boolean z = this.isNext;
        long j4 = this.finishedUnix;
        String str2 = this.winner;
        long j5 = this.bet;
        int i2 = this.betsCount;
        return "DonateAuctionLotCard(id=" + i + ", image=" + donateAuctionImage + ", name=" + str + ", currency=" + donateAuctionCurrency + ", state=" + donateAuctionLotState + ", startPrice=" + j + ", betStep=" + j2 + ", startUnix=" + j3 + ", isNext=" + z + ", finishedUnix=" + j4 + ", winner=" + str2 + ", bet=" + j5 + ", betsCount=" + i2 + ", youWinner=" + this.youWinner + ")";
    }

    public DonateAuctionLotCard(int i, DonateAuctionImage image, String name, DonateAuctionCurrency currency, DonateAuctionLotState state, long j, long j2, long j3, boolean z, long j4, String winner, long j5, int i2, boolean z2) {
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(winner, "winner");
        this.id = i;
        this.image = image;
        this.name = name;
        this.currency = currency;
        this.state = state;
        this.startPrice = j;
        this.betStep = j2;
        this.startUnix = j3;
        this.isNext = z;
        this.finishedUnix = j4;
        this.winner = winner;
        this.bet = j5;
        this.betsCount = i2;
        this.youWinner = z2;
    }

    public final int getId() {
        return this.id;
    }

    public final DonateAuctionImage getImage() {
        return this.image;
    }

    public final String getName() {
        return this.name;
    }

    public final DonateAuctionCurrency getCurrency() {
        return this.currency;
    }

    public final DonateAuctionLotState getState() {
        return this.state;
    }

    public final long getStartPrice() {
        return this.startPrice;
    }

    public final long getBetStep() {
        return this.betStep;
    }

    public final long getStartUnix() {
        return this.startUnix;
    }

    public final boolean isNext() {
        return this.isNext;
    }

    public final long getFinishedUnix() {
        return this.finishedUnix;
    }

    public final String getWinner() {
        return this.winner;
    }

    public final long getBet() {
        return this.bet;
    }

    public final int getBetsCount() {
        return this.betsCount;
    }

    public final boolean getYouWinner() {
        return this.youWinner;
    }
}

package ru.mrlargha.commonui.elements.donate.presentation.models;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u001a\n\u0010\u0000\u001a\u00020\u0005*\u00020\u0006\u001a\n\u0010\u0000\u001a\u00020\u0007*\u00020\b\u001a\n\u0010\u0000\u001a\u00020\t*\u00020\n\"\u000e\u0010\u000b\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"toUi", "Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionCategory;", "Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionCategoryModel;", "nowMs", "", "Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionState;", "Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionStateModel;", "Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionBid;", "Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionBidModel;", "Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionInfo;", "Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionInfoModel;", "DONATE_AUCTION_CATEGORY_KEY", "", "DEFAULT_MAX_BET", "CommonUI"}, k = 2, mv = {2, 4, 0}, xi = 48)
public final class DonateAuctionStateKt {
    private static final long DEFAULT_MAX_BET = 999999999;
    public static final int DONATE_AUCTION_CATEGORY_KEY = 12;

    public static DonateAuctionCategory toUi$default(DonateAuctionCategoryModel donateAuctionCategoryModel, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = System.currentTimeMillis();
        }
        return toUi(donateAuctionCategoryModel, j);
    }

    public static final DonateAuctionCategory toUi(DonateAuctionCategoryModel donateAuctionCategoryModel, long j) {
        Intrinsics.checkNotNullParameter(donateAuctionCategoryModel, "<this>");
        Integer visible = donateAuctionCategoryModel.getVisible();
        boolean z = visible != null && visible.intValue() == 1;
        Integer live = donateAuctionCategoryModel.getLive();
        boolean z2 = live != null && live.intValue() == 1;
        Long unix = donateAuctionCategoryModel.getUnix();
        long j2 = 0;
        long coerceAtLeast = RangesKt.coerceAtLeast(unix != null ? unix.longValue() : -1L, 0L);
        Long serverUnix = donateAuctionCategoryModel.getServerUnix();
        if (serverUnix != null) {
            if (serverUnix.longValue() <= 0) {
                serverUnix = null;
            }
            if (serverUnix != null) {
                j2 = (serverUnix.longValue() * 1000) - j;
            }
        }
        return new DonateAuctionCategory(z, z2, coerceAtLeast, j2);
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final ru.mrlargha.commonui.elements.donate.presentation.models.DonateAuctionState toUi(ru.mrlargha.commonui.elements.donate.presentation.models.DonateAuctionStateModel r46) {
        /*
            Method dump skipped, instructions count: 459
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.commonui.elements.donate.presentation.models.DonateAuctionStateKt.toUi(ru.mrlargha.commonui.elements.donate.presentation.models.DonateAuctionStateModel):ru.mrlargha.commonui.elements.donate.presentation.models.DonateAuctionState");
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final ru.mrlargha.commonui.elements.donate.presentation.models.DonateAuctionBid toUi(ru.mrlargha.commonui.elements.donate.presentation.models.DonateAuctionBidModel r13) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            ru.mrlargha.commonui.elements.donate.presentation.models.DonateAuctionBid r1 = new ru.mrlargha.commonui.elements.donate.presentation.models.DonateAuctionBid
            java.lang.String r0 = r13.getName()
            if (r0 != 0) goto Lf
            java.lang.String r0 = ""
        Lf:
            r2 = r0
            java.lang.Long r0 = r13.getBet()
            r3 = 0
            if (r0 == 0) goto L1d
            long r5 = r0.longValue()
            goto L1e
        L1d:
            r5 = r3
        L1e:
            java.lang.Long r0 = r13.getTime()
            if (r0 == 0) goto L28
            long r3 = r0.longValue()
        L28:
            java.lang.Integer r13 = r13.getSelf()
            if (r13 != 0) goto L2f
            goto L37
        L2f:
            int r13 = r13.intValue()
            r0 = 1
            if (r13 != r0) goto L37
            goto L38
        L37:
            r0 = 0
        L38:
            r7 = r0
            r9 = 16
            r10 = 0
            r8 = 0
            r11 = r5
            r5 = r3
            r3 = r11
            r1.<init>(r2, r3, r5, r7, r8, r9, r10)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.commonui.elements.donate.presentation.models.DonateAuctionStateKt.toUi(ru.mrlargha.commonui.elements.donate.presentation.models.DonateAuctionBidModel):ru.mrlargha.commonui.elements.donate.presentation.models.DonateAuctionBid");
    }

    public static final DonateAuctionInfo toUi(DonateAuctionInfoModel donateAuctionInfoModel) {
        Intrinsics.checkNotNullParameter(donateAuctionInfoModel, "<this>");
        Integer id = donateAuctionInfoModel.getId();
        int intValue = id != null ? id.intValue() : 0;
        Integer imageId = donateAuctionInfoModel.getImageId();
        int intValue2 = imageId != null ? imageId.intValue() : 0;
        Integer model = donateAuctionInfoModel.getModel();
        int intValue3 = model != null ? model.intValue() : 0;
        Integer itemId = donateAuctionInfoModel.getItemId();
        DonateAuctionImage donateAuctionImage = new DonateAuctionImage(intValue2, intValue3, itemId != null ? itemId.intValue() : 0);
        String name = donateAuctionInfoModel.getName();
        if (name == null) {
            name = "";
        }
        Integer currentLot = donateAuctionInfoModel.getCurrentLot();
        int intValue4 = currentLot != null ? currentLot.intValue() : 0;
        Integer totalLots = donateAuctionInfoModel.getTotalLots();
        int intValue5 = totalLots != null ? totalLots.intValue() : 0;
        String body = donateAuctionInfoModel.getBody();
        return new DonateAuctionInfo(intValue, donateAuctionImage, name, intValue4, intValue5, body == null ? "" : body);
    }
}

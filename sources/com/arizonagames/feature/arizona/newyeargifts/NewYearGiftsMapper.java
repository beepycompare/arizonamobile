package com.arizonagames.feature.arizona.newyeargifts;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.metadata.internal.metadata.jvm.deserialization.JvmProtoBufUtil;
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsMapper;", "", "dictionary", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsDictionary;", "<init>", "(Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsDictionary;)V", JvmProtoBufUtil.DEFAULT_MODULE_NAME, "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsMainState;", "dto", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsMainDto;", "busy", "", "opening", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsOpenState;", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsOpeningDto;", "statistics", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsStatsSummary;", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsStatisticsDto;", "details", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsStatsDetails;", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsDetailsDto;", "Companion", "new-year-gifts"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class NewYearGiftsMapper {
    private static final Companion Companion = new Companion(null);
    @Deprecated
    public static final String ZERO = "0";
    private final NewYearGiftsDictionary dictionary;

    public NewYearGiftsMapper(NewYearGiftsDictionary dictionary) {
        Intrinsics.checkNotNullParameter(dictionary, "dictionary");
        this.dictionary = dictionary;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.arizonagames.feature.arizona.newyeargifts.NewYearGiftsMainState main(com.arizonagames.feature.arizona.newyeargifts.NewYearGiftsMainDto r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizonagames.feature.arizona.newyeargifts.NewYearGiftsMapper.main(com.arizonagames.feature.arizona.newyeargifts.NewYearGiftsMainDto, boolean):com.arizonagames.feature.arizona.newyeargifts.NewYearGiftsMainState");
    }

    public final NewYearGiftsOpenState opening(NewYearGiftsOpeningDto dto, boolean z) {
        Intrinsics.checkNotNullParameter(dto, "dto");
        List<NewYearGiftsSlotDto> slots = dto.getSlots();
        if (slots == null) {
            slots = CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (NewYearGiftsSlotDto newYearGiftsSlotDto : slots) {
            Integer slot = newYearGiftsSlotDto.getSlot();
            if (slot != null) {
                int intValue = slot.intValue();
                NewYearGiftsRarity rarity = this.dictionary.rarity(newYearGiftsSlotDto.getRarity());
                NewYearGiftsRewardDto newYearGiftsRewardDto = (newYearGiftsSlotDto.getReward() == null || !Intrinsics.areEqual((Object) newYearGiftsSlotDto.getClaimed(), (Object) true)) ? null : null;
                r5 = new NewYearGiftsSlot(intValue, rarity, newYearGiftsRewardDto != null ? new NewYearGiftPrize(newYearGiftsRewardDto.getItem(), rarity, newYearGiftsRewardDto.getAmount()) : null);
            }
            if (r5 != null) {
                arrayList.add(r5);
            }
        }
        List sortedWith = CollectionsKt.sortedWith(arrayList, new Comparator() {
            @Override
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((NewYearGiftsSlot) t).getSlot()), Integer.valueOf(((NewYearGiftsSlot) t2).getSlot()));
            }
        });
        Integer totalSlots = dto.getTotalSlots();
        int intValue2 = totalSlots != null ? totalSlots.intValue() : sortedWith.size();
        Long openingID = dto.getOpeningID();
        long longValue = openingID != null ? openingID.longValue() : 0L;
        Integer giftItem = this.dictionary.giftItem(dto.getGiftKind());
        Integer nextSlot = dto.getNextSlot();
        return new NewYearGiftsOpenState(longValue, giftItem, intValue2, nextSlot != null ? nextSlot.intValue() : intValue2, Intrinsics.areEqual((Object) dto.getCompleted(), (Object) true), sortedWith, z);
    }

    public final NewYearGiftsStatsSummary statistics(NewYearGiftsStatisticsDto dto, boolean z) {
        NewYearGift newYearGift;
        Intrinsics.checkNotNullParameter(dto, "dto");
        Companion companion = Companion;
        String orZero = companion.orZero(dto.getTotalOpened());
        String orZero2 = companion.orZero(dto.getTotalPrizes());
        NewYearGiftsMoney newYearGiftsMoney = new NewYearGiftsMoney(companion.orZero(dto.getMoney()), companion.orZero(dto.getAzCoins()), companion.orZero(dto.getNgCoins()));
        NewYearGiftsBestPrizeDto bestPrize = dto.getBestPrize();
        NewYearGiftPrize newYearGiftPrize = bestPrize != null ? new NewYearGiftPrize(bestPrize.getItem(), this.dictionary.rarity(bestPrize.getRarity()), bestPrize.getAmount()) : null;
        List<NewYearGiftsOpenedDto> gifts = dto.getGifts();
        if (gifts == null) {
            gifts = CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (NewYearGiftsOpenedDto newYearGiftsOpenedDto : gifts) {
            Integer giftKind = newYearGiftsOpenedDto.getGiftKind();
            if (giftKind != null) {
                int intValue = giftKind.intValue();
                newYearGift = new NewYearGift(intValue, this.dictionary.giftItem(Integer.valueOf(intValue)), Companion.orZero(newYearGiftsOpenedDto.getOpened()));
            } else {
                newYearGift = null;
            }
            if (newYearGift != null) {
                arrayList.add(newYearGift);
            }
        }
        return new NewYearGiftsStatsSummary(orZero, orZero2, newYearGiftsMoney, newYearGiftPrize, arrayList, Intrinsics.areEqual((Object) dto.getCanReset(), (Object) true), z);
    }

    public final NewYearGiftsStatsDetails details(NewYearGiftsDetailsDto dto) {
        Intrinsics.checkNotNullParameter(dto, "dto");
        Integer giftKind = dto.getGiftKind();
        int intValue = giftKind != null ? giftKind.intValue() : 0;
        Companion companion = Companion;
        String orZero = companion.orZero(dto.getOpened());
        String orZero2 = companion.orZero(dto.getTotalPrizes());
        NewYearGiftsMoney newYearGiftsMoney = new NewYearGiftsMoney(companion.orZero(dto.getMoney()), companion.orZero(dto.getAzCoins()), companion.orZero(dto.getNgCoins()));
        Integer page = dto.getPage();
        int intValue2 = page != null ? page.intValue() : 0;
        boolean areEqual = Intrinsics.areEqual((Object) dto.getHasNext(), (Object) true);
        List<NewYearGiftsDetailsPrizeDto> prizes = dto.getPrizes();
        if (prizes == null) {
            prizes = CollectionsKt.emptyList();
        }
        List<NewYearGiftsDetailsPrizeDto> list = prizes;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (NewYearGiftsDetailsPrizeDto newYearGiftsDetailsPrizeDto : list) {
            arrayList.add(new NewYearGiftPrize(newYearGiftsDetailsPrizeDto.getItem(), this.dictionary.rarity(newYearGiftsDetailsPrizeDto.getRarity()), newYearGiftsDetailsPrizeDto.getQuantity()));
        }
        return new NewYearGiftsStatsDetails(intValue, orZero, orZero2, newYearGiftsMoney, intValue2, areEqual, arrayList);
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0006\u001a\u00020\u0005*\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsMapper$Companion;", "", "<init>", "()V", "ZERO", "", "orZero", "new-year-gifts"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String orZero(String str) {
            if (str != null) {
                if (StringsKt.isBlank(str)) {
                    str = null;
                }
                return str == null ? "0" : str;
            }
            return "0";
        }
    }
}

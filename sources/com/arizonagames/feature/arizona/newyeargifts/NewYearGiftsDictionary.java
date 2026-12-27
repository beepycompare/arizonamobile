package com.arizonagames.feature.arizona.newyeargifts;

import android.graphics.Color;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0080\b\u0018\u0000 ,2\u00020\u0001:\u0001,BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\b\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b0\b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019J\u0015\u0010\u001a\u001a\u00020\u000b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u001cJ\u0017\u0010\u001d\u001a\u0004\u0018\u00010\u00032\b\u0010\u001e\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u001fJ\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\u0015\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\u0015\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b0\bHÆ\u0003J]\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\b2\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b0\bHÆ\u0001J\u0014\u0010'\u001a\u00020\u00172\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010)\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010*\u001a\u00020+HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001d\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014¨\u0006-"}, d2 = {"Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsDictionary;", "", "serverId", "", "version", "revision", "eventID", "gifts", "", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsKindInfo;", "rarities", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsRarity;", "<init>", "(IIIILjava/util/Map;Ljava/util/Map;)V", "getServerId", "()I", "getVersion", "getRevision", "getEventID", "getGifts", "()Ljava/util/Map;", "getRarities", "matches", "", "ref", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsDictionaryRefDto;", "rarity", FirebaseAnalytics.Param.INDEX, "(Ljava/lang/Integer;)Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsRarity;", "giftItem", "giftKind", "(Ljava/lang/Integer;)Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "", "Companion", "new-year-gifts"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class NewYearGiftsDictionary {
    public static final Companion Companion = new Companion(null);
    private static final int FALLBACK_RARITY_COLOR = Color.parseColor("#AAAAAA");
    private final int eventID;
    private final Map<Integer, NewYearGiftsKindInfo> gifts;
    private final Map<Integer, NewYearGiftsRarity> rarities;
    private final int revision;
    private final int serverId;
    private final int version;

    public static NewYearGiftsDictionary copy$default(NewYearGiftsDictionary newYearGiftsDictionary, int i, int i2, int i3, int i4, Map map, Map map2, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = newYearGiftsDictionary.serverId;
        }
        if ((i5 & 2) != 0) {
            i2 = newYearGiftsDictionary.version;
        }
        if ((i5 & 4) != 0) {
            i3 = newYearGiftsDictionary.revision;
        }
        if ((i5 & 8) != 0) {
            i4 = newYearGiftsDictionary.eventID;
        }
        Map<Integer, NewYearGiftsKindInfo> map3 = map;
        if ((i5 & 16) != 0) {
            map3 = newYearGiftsDictionary.gifts;
        }
        Map<Integer, NewYearGiftsRarity> map4 = map2;
        if ((i5 & 32) != 0) {
            map4 = newYearGiftsDictionary.rarities;
        }
        Map map5 = map3;
        Map map6 = map4;
        return newYearGiftsDictionary.copy(i, i2, i3, i4, map5, map6);
    }

    public final int component1() {
        return this.serverId;
    }

    public final int component2() {
        return this.version;
    }

    public final int component3() {
        return this.revision;
    }

    public final int component4() {
        return this.eventID;
    }

    public final Map<Integer, NewYearGiftsKindInfo> component5() {
        return this.gifts;
    }

    public final Map<Integer, NewYearGiftsRarity> component6() {
        return this.rarities;
    }

    public final NewYearGiftsDictionary copy(int i, int i2, int i3, int i4, Map<Integer, NewYearGiftsKindInfo> gifts, Map<Integer, NewYearGiftsRarity> rarities) {
        Intrinsics.checkNotNullParameter(gifts, "gifts");
        Intrinsics.checkNotNullParameter(rarities, "rarities");
        return new NewYearGiftsDictionary(i, i2, i3, i4, gifts, rarities);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NewYearGiftsDictionary) {
            NewYearGiftsDictionary newYearGiftsDictionary = (NewYearGiftsDictionary) obj;
            return this.serverId == newYearGiftsDictionary.serverId && this.version == newYearGiftsDictionary.version && this.revision == newYearGiftsDictionary.revision && this.eventID == newYearGiftsDictionary.eventID && Intrinsics.areEqual(this.gifts, newYearGiftsDictionary.gifts) && Intrinsics.areEqual(this.rarities, newYearGiftsDictionary.rarities);
        }
        return false;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.serverId) * 31) + Integer.hashCode(this.version)) * 31) + Integer.hashCode(this.revision)) * 31) + Integer.hashCode(this.eventID)) * 31) + this.gifts.hashCode()) * 31) + this.rarities.hashCode();
    }

    public String toString() {
        int i = this.serverId;
        int i2 = this.version;
        int i3 = this.revision;
        int i4 = this.eventID;
        Map<Integer, NewYearGiftsKindInfo> map = this.gifts;
        return "NewYearGiftsDictionary(serverId=" + i + ", version=" + i2 + ", revision=" + i3 + ", eventID=" + i4 + ", gifts=" + map + ", rarities=" + this.rarities + ")";
    }

    public NewYearGiftsDictionary(int i, int i2, int i3, int i4, Map<Integer, NewYearGiftsKindInfo> gifts, Map<Integer, NewYearGiftsRarity> rarities) {
        Intrinsics.checkNotNullParameter(gifts, "gifts");
        Intrinsics.checkNotNullParameter(rarities, "rarities");
        this.serverId = i;
        this.version = i2;
        this.revision = i3;
        this.eventID = i4;
        this.gifts = gifts;
        this.rarities = rarities;
    }

    public final int getServerId() {
        return this.serverId;
    }

    public final int getVersion() {
        return this.version;
    }

    public final int getRevision() {
        return this.revision;
    }

    public final int getEventID() {
        return this.eventID;
    }

    public final Map<Integer, NewYearGiftsKindInfo> getGifts() {
        return this.gifts;
    }

    public final Map<Integer, NewYearGiftsRarity> getRarities() {
        return this.rarities;
    }

    public final boolean matches(NewYearGiftsDictionaryRefDto newYearGiftsDictionaryRefDto) {
        if (newYearGiftsDictionaryRefDto != null) {
            Integer version = newYearGiftsDictionaryRefDto.getVersion();
            int i = this.version;
            if (version != null && version.intValue() == i) {
                Integer revision = newYearGiftsDictionaryRefDto.getRevision();
                int i2 = this.revision;
                if (revision != null && revision.intValue() == i2) {
                    Integer eventID = newYearGiftsDictionaryRefDto.getEventID();
                    return eventID != null && eventID.intValue() == this.eventID;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final NewYearGiftsRarity rarity(Integer num) {
        NewYearGiftsRarity newYearGiftsRarity = this.rarities.get(num);
        if (newYearGiftsRarity == null) {
            newYearGiftsRarity = new NewYearGiftsRarity(num != null ? num.intValue() : -1, "", FALLBACK_RARITY_COLOR);
        }
        return newYearGiftsRarity;
    }

    public final Integer giftItem(Integer num) {
        NewYearGiftsKindInfo newYearGiftsKindInfo = this.gifts.get(num);
        if (newYearGiftsKindInfo != null) {
            return newYearGiftsKindInfo.getItem();
        }
        return null;
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsDictionary$Companion;", "", "<init>", "()V", "FALLBACK_RARITY_COLOR", "", "from", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsDictionary;", "dto", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsDictionaryDto;", "serverId", "new-year-gifts"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final NewYearGiftsDictionary from(NewYearGiftsDictionaryDto dto, int i) {
            Pair pair;
            Object m9987constructorimpl;
            Pair pair2;
            Intrinsics.checkNotNullParameter(dto, "dto");
            Integer version = dto.getVersion();
            if (version != null && version.intValue() == 1) {
                int intValue = dto.getVersion().intValue();
                Integer revision = dto.getRevision();
                int intValue2 = revision != null ? revision.intValue() : 0;
                Integer eventID = dto.getEventID();
                int intValue3 = eventID != null ? eventID.intValue() : 0;
                List<NewYearGiftsDictionaryGiftDto> gifts = dto.getGifts();
                if (gifts == null) {
                    gifts = CollectionsKt.emptyList();
                }
                ArrayList arrayList = new ArrayList();
                for (NewYearGiftsDictionaryGiftDto newYearGiftsDictionaryGiftDto : gifts) {
                    Integer giftKind = newYearGiftsDictionaryGiftDto.getGiftKind();
                    if (giftKind != null) {
                        int intValue4 = giftKind.intValue();
                        Integer valueOf = Integer.valueOf(intValue4);
                        Integer item = newYearGiftsDictionaryGiftDto.getItem();
                        Integer totalSlots = newYearGiftsDictionaryGiftDto.getTotalSlots();
                        pair2 = TuplesKt.to(valueOf, new NewYearGiftsKindInfo(intValue4, item, totalSlots != null ? totalSlots.intValue() : 0));
                    } else {
                        pair2 = null;
                    }
                    if (pair2 != null) {
                        arrayList.add(pair2);
                    }
                }
                Map map = MapsKt.toMap(arrayList);
                List<NewYearGiftsDictionaryRarityDto> rarities = dto.getRarities();
                if (rarities == null) {
                    rarities = CollectionsKt.emptyList();
                }
                ArrayList arrayList2 = new ArrayList();
                for (NewYearGiftsDictionaryRarityDto newYearGiftsDictionaryRarityDto : rarities) {
                    Integer rarity = newYearGiftsDictionaryRarityDto.getRarity();
                    if (rarity != null) {
                        int intValue5 = rarity.intValue();
                        Companion companion = NewYearGiftsDictionary.Companion;
                        try {
                            Result.Companion companion2 = Result.Companion;
                            m9987constructorimpl = Result.m9987constructorimpl(Integer.valueOf(Color.parseColor(newYearGiftsDictionaryRarityDto.getColor())));
                        } catch (Throwable th) {
                            Result.Companion companion3 = Result.Companion;
                            m9987constructorimpl = Result.m9987constructorimpl(ResultKt.createFailure(th));
                        }
                        Integer valueOf2 = Integer.valueOf(NewYearGiftsDictionary.FALLBACK_RARITY_COLOR);
                        boolean m9993isFailureimpl = Result.m9993isFailureimpl(m9987constructorimpl);
                        Integer num = m9987constructorimpl;
                        if (m9993isFailureimpl) {
                            num = valueOf2;
                        }
                        int intValue6 = ((Number) num).intValue();
                        Integer valueOf3 = Integer.valueOf(intValue5);
                        String label = newYearGiftsDictionaryRarityDto.getLabel();
                        if (label == null) {
                            label = "";
                        }
                        pair = TuplesKt.to(valueOf3, new NewYearGiftsRarity(intValue5, label, intValue6));
                    } else {
                        pair = null;
                    }
                    if (pair != null) {
                        arrayList2.add(pair);
                    }
                }
                return new NewYearGiftsDictionary(i, intValue, intValue2, intValue3, map, MapsKt.toMap(arrayList2));
            }
            return null;
        }
    }
}

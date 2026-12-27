package com.arizonagames.feature.arizona.moonbonuses;

import com.arizonagames.feature.arizona.moonbonuses.MoonBonusState;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nJ\"\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u0007\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0016\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\nJ\u0010\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0016\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\nJ\u0016\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\nJ\u000e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\nR\u000e\u0010\u001e\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/arizonagames/feature/arizona/moonbonuses/MoonBonusesMapper;", "", "<init>", "()V", "map", "", "Lcom/arizonagames/feature/arizona/moonbonuses/MoonBonusCard;", "dto", "Lcom/arizonagames/feature/arizona/moonbonuses/MoonBonusesStateDto;", "receivedAtMs", "", "stateOf", "Lcom/arizonagames/feature/arizona/moonbonuses/MoonBonusState;", "type", "Lcom/arizonagames/feature/arizona/moonbonuses/MoonBonusType;", "Lcom/arizonagames/feature/arizona/moonbonuses/MoonBonusDto;", "expire", "card", "nowMs", "idle", "count", "", "secondsLeft", RemoteConfigConstants.ResponseFieldKey.STATE, "Lcom/arizonagames/feature/arizona/moonbonuses/MoonBonusState$Active;", "progress", "", "formatTimer", "", "seconds", "MILLIS", "moon-bonuses"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class MoonBonusesMapper {
    public static final MoonBonusesMapper INSTANCE = new MoonBonusesMapper();
    private static final long MILLIS = 1000;

    private MoonBonusesMapper() {
    }

    public final List<MoonBonusCard> map(MoonBonusesStateDto moonBonusesStateDto, long j) {
        List<MoonBonusDto> bonuses = moonBonusesStateDto != null ? moonBonusesStateDto.getBonuses() : null;
        if (bonuses == null) {
            bonuses = CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (MoonBonusDto moonBonusDto : bonuses) {
            MoonBonusType byId = MoonBonusType.Companion.byId(moonBonusDto.getType());
            Pair pair = byId != null ? TuplesKt.to(byId, moonBonusDto) : null;
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        Map map = MapsKt.toMap(arrayList);
        EnumEntries<MoonBonusType> entries = MoonBonusType.getEntries();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries, 10));
        for (MoonBonusType moonBonusType : entries) {
            arrayList2.add(new MoonBonusCard(moonBonusType, INSTANCE.stateOf(moonBonusType, (MoonBonusDto) map.get(moonBonusType), j)));
        }
        return arrayList2;
    }

    private final MoonBonusState stateOf(MoonBonusType moonBonusType, MoonBonusDto moonBonusDto, long j) {
        Integer count;
        int coerceAtLeast = RangesKt.coerceAtLeast((moonBonusDto == null || (count = moonBonusDto.getCount()) == null) ? 0 : count.intValue(), 0);
        Integer state = moonBonusDto != null ? moonBonusDto.getState() : null;
        if (state == null || state.intValue() != 2) {
            return (state != null && state.intValue() == 1) ? new MoonBonusState.Ready(RangesKt.coerceAtLeast(coerceAtLeast, 1)) : MoonBonusState.Locked.INSTANCE;
        }
        Long left = moonBonusDto.getLeft();
        long coerceAtLeast2 = RangesKt.coerceAtLeast(left != null ? left.longValue() : 0L, 0L);
        if (coerceAtLeast2 == 0) {
            return idle(coerceAtLeast);
        }
        Long total = moonBonusDto.getTotal();
        return new MoonBonusState.Active((coerceAtLeast2 * 1000) + j, RangesKt.coerceAtLeast(total != null ? total.longValue() : moonBonusType.getDefaultDurationSec(), coerceAtLeast2), coerceAtLeast);
    }

    public final MoonBonusCard expire(MoonBonusCard card, long j) {
        Intrinsics.checkNotNullParameter(card, "card");
        MoonBonusState state = card.getState();
        if (state instanceof MoonBonusState.Active) {
            MoonBonusState.Active active = (MoonBonusState.Active) state;
            if (active.getEndsAtMs() <= j) {
                return MoonBonusCard.copy$default(card, null, idle(active.getQueued()), 1, null);
            }
        }
        return card;
    }

    private final MoonBonusState idle(int i) {
        return i > 0 ? new MoonBonusState.Ready(i) : MoonBonusState.Locked.INSTANCE;
    }

    public final long secondsLeft(MoonBonusState.Active state, long j) {
        Intrinsics.checkNotNullParameter(state, "state");
        return RangesKt.coerceAtLeast(((state.getEndsAtMs() - j) + 999) / 1000, 0L);
    }

    public final float progress(MoonBonusState.Active state, long j) {
        Intrinsics.checkNotNullParameter(state, "state");
        long totalSec = state.getTotalSec() * 1000;
        if (totalSec <= 0) {
            return 0.0f;
        }
        return RangesKt.coerceIn(((float) (state.getEndsAtMs() - j)) / ((float) totalSec), 0.0f, 1.0f);
    }

    public final String formatTimer(long j) {
        long coerceAtLeast = RangesKt.coerceAtLeast(j, 0L);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format(Locale.US, "%d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(coerceAtLeast / 60), Long.valueOf(coerceAtLeast % 60)}, 2));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }
}

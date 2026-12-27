package ru.mrlargha.event.data;

import com.arizonagames.feature.minigames.fishinggame.FishingGameProtocol;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\b\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001a\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¨\u0006\u0005"}, d2 = {"putQuest", "", "", "Lru/mrlargha/event/data/QuestData;", FishingGameProtocol.CATCH_TYPE_ITEM, "event"}, k = 2, mv = {2, 4, 0}, xi = 48)
public final class QuestDataKt {
    public static final int putQuest(List<QuestData> list, QuestData item) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(item, "item");
        Iterator<QuestData> it = list.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (it.next().getId() == item.getId()) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            list.set(i, item);
            return i;
        }
        list.add(item);
        return CollectionsKt.getLastIndex(list);
    }
}

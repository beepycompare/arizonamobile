package ru.mrlargha.commonui.elements.quest;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lru/mrlargha/commonui/elements/quest/QuestState;", "", "stateId", "", "<init>", "(Ljava/lang/String;II)V", "getStateId", "()I", "STORY_LINE", "QUEST_LINE", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class QuestState {
    private static final EnumEntries $ENTRIES;
    private static final QuestState[] $VALUES;
    private final int stateId;
    public static final QuestState STORY_LINE = new QuestState("STORY_LINE", 0, 1);
    public static final QuestState QUEST_LINE = new QuestState("QUEST_LINE", 1, 2);

    private static final QuestState[] $values() {
        return new QuestState[]{STORY_LINE, QUEST_LINE};
    }

    public static EnumEntries<QuestState> getEntries() {
        return $ENTRIES;
    }

    public static QuestState valueOf(String str) {
        return (QuestState) Enum.valueOf(QuestState.class, str);
    }

    public static QuestState[] values() {
        return (QuestState[]) $VALUES.clone();
    }

    private QuestState(String str, int i, int i2) {
        this.stateId = i2;
    }

    public final int getStateId() {
        return this.stateId;
    }

    static {
        QuestState[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}

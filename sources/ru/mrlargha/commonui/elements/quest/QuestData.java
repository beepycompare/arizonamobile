package ru.mrlargha.commonui.elements.quest;

import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J[\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0083\u0004J\n\u0010#\u001a\u00020$HÖ\u0081\u0004J\n\u0010%\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000f¨\u0006&"}, d2 = {"Lru/mrlargha/commonui/elements/quest/QuestData;", "Lru/mrlargha/commonui/elements/quest/RodinaSerializableData;", "questName", "", "npcName", "npcText", "answers", "", "Lru/mrlargha/commonui/elements/quest/QuestAnswer;", "image", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "titleColor", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getQuestName", "()Ljava/lang/String;", "getNpcName", "getNpcText", "getAnswers", "()Ljava/util/List;", "getImage", "getBackgroundColor", "getTitleColor", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "", "toString", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class QuestData implements RodinaSerializableData {
    private final List<QuestAnswer> answers;
    private final String backgroundColor;
    private final String image;
    private final String npcName;
    private final String npcText;
    private final String questName;
    private final String titleColor;

    public static QuestData copy$default(QuestData questData, String str, String str2, String str3, List list, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = questData.questName;
        }
        if ((i & 2) != 0) {
            str2 = questData.npcName;
        }
        if ((i & 4) != 0) {
            str3 = questData.npcText;
        }
        List<QuestAnswer> list2 = list;
        if ((i & 8) != 0) {
            list2 = questData.answers;
        }
        if ((i & 16) != 0) {
            str4 = questData.image;
        }
        if ((i & 32) != 0) {
            str5 = questData.backgroundColor;
        }
        if ((i & 64) != 0) {
            str6 = questData.titleColor;
        }
        String str7 = str5;
        String str8 = str6;
        String str9 = str4;
        String str10 = str3;
        return questData.copy(str, str2, str10, list2, str9, str7, str8);
    }

    public final String component1() {
        return this.questName;
    }

    public final String component2() {
        return this.npcName;
    }

    public final String component3() {
        return this.npcText;
    }

    public final List<QuestAnswer> component4() {
        return this.answers;
    }

    public final String component5() {
        return this.image;
    }

    public final String component6() {
        return this.backgroundColor;
    }

    public final String component7() {
        return this.titleColor;
    }

    public final QuestData copy(String questName, String npcName, String npcText, List<QuestAnswer> answers, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(questName, "questName");
        Intrinsics.checkNotNullParameter(npcName, "npcName");
        Intrinsics.checkNotNullParameter(npcText, "npcText");
        Intrinsics.checkNotNullParameter(answers, "answers");
        return new QuestData(questName, npcName, npcText, answers, str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof QuestData) {
            QuestData questData = (QuestData) obj;
            return Intrinsics.areEqual(this.questName, questData.questName) && Intrinsics.areEqual(this.npcName, questData.npcName) && Intrinsics.areEqual(this.npcText, questData.npcText) && Intrinsics.areEqual(this.answers, questData.answers) && Intrinsics.areEqual(this.image, questData.image) && Intrinsics.areEqual(this.backgroundColor, questData.backgroundColor) && Intrinsics.areEqual(this.titleColor, questData.titleColor);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((((((this.questName.hashCode() * 31) + this.npcName.hashCode()) * 31) + this.npcText.hashCode()) * 31) + this.answers.hashCode()) * 31;
        String str = this.image;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.backgroundColor;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.titleColor;
        return hashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        String str = this.questName;
        String str2 = this.npcName;
        String str3 = this.npcText;
        List<QuestAnswer> list = this.answers;
        String str4 = this.image;
        String str5 = this.backgroundColor;
        return "QuestData(questName=" + str + ", npcName=" + str2 + ", npcText=" + str3 + ", answers=" + list + ", image=" + str4 + ", backgroundColor=" + str5 + ", titleColor=" + this.titleColor + ")";
    }

    public QuestData(String questName, String npcName, String npcText, List<QuestAnswer> answers, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(questName, "questName");
        Intrinsics.checkNotNullParameter(npcName, "npcName");
        Intrinsics.checkNotNullParameter(npcText, "npcText");
        Intrinsics.checkNotNullParameter(answers, "answers");
        this.questName = questName;
        this.npcName = npcName;
        this.npcText = npcText;
        this.answers = answers;
        this.image = str;
        this.backgroundColor = str2;
        this.titleColor = str3;
    }

    public QuestData(String str, String str2, String str3, List list, String str4, String str5, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, list, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : str6);
    }

    public final String getQuestName() {
        return this.questName;
    }

    public final String getNpcName() {
        return this.npcName;
    }

    public final String getNpcText() {
        return this.npcText;
    }

    public final List<QuestAnswer> getAnswers() {
        return this.answers;
    }

    public final String getImage() {
        return this.image;
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final String getTitleColor() {
        return this.titleColor;
    }
}

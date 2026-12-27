package ru.mrlargha.commonui.utils;

import androidx.core.app.FrameMetricsAggregator;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0097\u0001\u0012\u000e\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003:\u0002\b\u0004\u0012\u000e\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003:\u0002\b\u0004\u0012\u000e\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003:\u0002\b\u0004\u0012\u000e\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0003:\u0002\b\u0004\u0012\u000e\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0003:\u0002\b\u0004\u0012\u000e\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0003:\u0002\b\u0004\u0012\u000e\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0003:\u0002\b\u0004\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00030\fH\u0000¢\u0006\u0002\b\u001dJ\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00030\fHÆ\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00030\fHÆ\u0003J\u009e\u0001\u0010'\u001a\u00020\u00002\u000e\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003:\u0002\b\u00042\u000e\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003:\u0002\b\u00042\u000e\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003:\u0002\b\u00042\u000e\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0003:\u0002\b\u00042\u000e\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0003:\u0002\b\u00042\u000e\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0003:\u0002\b\u00042\u000e\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0003:\u0002\b\u00042\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\fHÆ\u0001¢\u0006\u0002\u0010(J\u0014\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010,\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010-\u001a\u00020.HÖ\u0081\u0004R\u001f\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u001f\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0013\u0010\u0011R\u001f\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0014\u0010\u0011R\u001f\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0015\u0010\u0011R\u001f\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0016\u0010\u0011R\u001f\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0017\u0010\u0011R\u001f\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0018\u0010\u0011R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001a¨\u0006/"}, d2 = {"Lru/mrlargha/commonui/utils/MinigameSoundSet;", "", "music", "", "Landroidx/annotation/RawRes;", "click", "correct", "error", "stageComplete", "gameComplete", "gameFailed", "signals", "", "preload", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;)V", "getMusic", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getClick", "getCorrect", "getError", "getStageComplete", "getGameComplete", "getGameFailed", "getSignals", "()Ljava/util/List;", "getPreload", "effects", "effects$CommonUI", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;)Lru/mrlargha/commonui/utils/MinigameSoundSet;", "equals", "", "other", "hashCode", "toString", "", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class MinigameSoundSet {
    private final Integer click;
    private final Integer correct;
    private final Integer error;
    private final Integer gameComplete;
    private final Integer gameFailed;
    private final Integer music;
    private final List<Integer> preload;
    private final List<Integer> signals;
    private final Integer stageComplete;

    public MinigameSoundSet() {
        this(null, null, null, null, null, null, null, null, null, FrameMetricsAggregator.EVERY_DURATION, null);
    }

    public static MinigameSoundSet copy$default(MinigameSoundSet minigameSoundSet, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            num = minigameSoundSet.music;
        }
        if ((i & 2) != 0) {
            num2 = minigameSoundSet.click;
        }
        if ((i & 4) != 0) {
            num3 = minigameSoundSet.correct;
        }
        if ((i & 8) != 0) {
            num4 = minigameSoundSet.error;
        }
        if ((i & 16) != 0) {
            num5 = minigameSoundSet.stageComplete;
        }
        if ((i & 32) != 0) {
            num6 = minigameSoundSet.gameComplete;
        }
        if ((i & 64) != 0) {
            num7 = minigameSoundSet.gameFailed;
        }
        List<Integer> list3 = list;
        if ((i & 128) != 0) {
            list3 = minigameSoundSet.signals;
        }
        List<Integer> list4 = list2;
        if ((i & 256) != 0) {
            list4 = minigameSoundSet.preload;
        }
        List list5 = list3;
        List list6 = list4;
        Integer num8 = num6;
        Integer num9 = num7;
        Integer num10 = num5;
        Integer num11 = num3;
        return minigameSoundSet.copy(num, num2, num11, num4, num10, num8, num9, list5, list6);
    }

    public final Integer component1() {
        return this.music;
    }

    public final Integer component2() {
        return this.click;
    }

    public final Integer component3() {
        return this.correct;
    }

    public final Integer component4() {
        return this.error;
    }

    public final Integer component5() {
        return this.stageComplete;
    }

    public final Integer component6() {
        return this.gameComplete;
    }

    public final Integer component7() {
        return this.gameFailed;
    }

    public final List<Integer> component8() {
        return this.signals;
    }

    public final List<Integer> component9() {
        return this.preload;
    }

    public final MinigameSoundSet copy(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, List<Integer> signals, List<Integer> preload) {
        Intrinsics.checkNotNullParameter(signals, "signals");
        Intrinsics.checkNotNullParameter(preload, "preload");
        return new MinigameSoundSet(num, num2, num3, num4, num5, num6, num7, signals, preload);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MinigameSoundSet) {
            MinigameSoundSet minigameSoundSet = (MinigameSoundSet) obj;
            return Intrinsics.areEqual(this.music, minigameSoundSet.music) && Intrinsics.areEqual(this.click, minigameSoundSet.click) && Intrinsics.areEqual(this.correct, minigameSoundSet.correct) && Intrinsics.areEqual(this.error, minigameSoundSet.error) && Intrinsics.areEqual(this.stageComplete, minigameSoundSet.stageComplete) && Intrinsics.areEqual(this.gameComplete, minigameSoundSet.gameComplete) && Intrinsics.areEqual(this.gameFailed, minigameSoundSet.gameFailed) && Intrinsics.areEqual(this.signals, minigameSoundSet.signals) && Intrinsics.areEqual(this.preload, minigameSoundSet.preload);
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.music;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.click;
        int hashCode2 = (hashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.correct;
        int hashCode3 = (hashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.error;
        int hashCode4 = (hashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.stageComplete;
        int hashCode5 = (hashCode4 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.gameComplete;
        int hashCode6 = (hashCode5 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Integer num7 = this.gameFailed;
        return ((((hashCode6 + (num7 != null ? num7.hashCode() : 0)) * 31) + this.signals.hashCode()) * 31) + this.preload.hashCode();
    }

    public String toString() {
        Integer num = this.music;
        Integer num2 = this.click;
        Integer num3 = this.correct;
        Integer num4 = this.error;
        Integer num5 = this.stageComplete;
        Integer num6 = this.gameComplete;
        Integer num7 = this.gameFailed;
        List<Integer> list = this.signals;
        return "MinigameSoundSet(music=" + num + ", click=" + num2 + ", correct=" + num3 + ", error=" + num4 + ", stageComplete=" + num5 + ", gameComplete=" + num6 + ", gameFailed=" + num7 + ", signals=" + list + ", preload=" + this.preload + ")";
    }

    public MinigameSoundSet(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, List<Integer> signals, List<Integer> preload) {
        Intrinsics.checkNotNullParameter(signals, "signals");
        Intrinsics.checkNotNullParameter(preload, "preload");
        this.music = num;
        this.click = num2;
        this.correct = num3;
        this.error = num4;
        this.stageComplete = num5;
        this.gameComplete = num6;
        this.gameFailed = num7;
        this.signals = signals;
        this.preload = preload;
    }

    public final Integer getMusic() {
        return this.music;
    }

    public final Integer getClick() {
        return this.click;
    }

    public final Integer getCorrect() {
        return this.correct;
    }

    public final Integer getError() {
        return this.error;
    }

    public final Integer getStageComplete() {
        return this.stageComplete;
    }

    public final Integer getGameComplete() {
        return this.gameComplete;
    }

    public final Integer getGameFailed() {
        return this.gameFailed;
    }

    public MinigameSoundSet(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2, (i & 4) != 0 ? null : num3, (i & 8) != 0 ? null : num4, (i & 16) != 0 ? null : num5, (i & 32) != 0 ? null : num6, (i & 64) != 0 ? null : num7, (i & 128) != 0 ? CollectionsKt.emptyList() : list, (i & 256) != 0 ? CollectionsKt.emptyList() : list2);
    }

    public final List<Integer> getSignals() {
        return this.signals;
    }

    public final List<Integer> getPreload() {
        return this.preload;
    }

    public final List<Integer> effects$CommonUI() {
        return CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.listOfNotNull((Object[]) new Integer[]{this.click, this.correct, this.error, this.stageComplete, this.gameComplete, this.gameFailed}), (Iterable) this.signals), (Iterable) this.preload);
    }
}

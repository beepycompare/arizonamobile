package com.arizonagames.feature.minigames.media.protocol;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001BU\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0006¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006HÆ\u0003J\u0011\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0006HÆ\u0003J\\\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00062\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0014\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010 \u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010!\u001a\u00020\"HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0011\u0010\u000fR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013¨\u0006#"}, d2 = {"Lcom/arizonagames/feature/minigames/media/protocol/UpdateEvent;", "", "progress", "", TypedValues.AttributesType.S_TARGET, "factions", "", "Lcom/arizonagames/feature/minigames/media/protocol/FactionDto;", "members", "Lcom/arizonagames/feature/minigames/media/protocol/MemberDto;", "rivals", "Lcom/arizonagames/feature/minigames/media/protocol/RivalDto;", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getProgress", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTarget", "getFactions", "()Ljava/util/List;", "getMembers", "getRivals", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Lcom/arizonagames/feature/minigames/media/protocol/UpdateEvent;", "equals", "", "other", "hashCode", "toString", "", "media"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class UpdateEvent {
    private final List<FactionDto> factions;
    private final List<MemberDto> members;
    private final Integer progress;
    private final List<RivalDto> rivals;
    private final Integer target;

    public UpdateEvent() {
        this(null, null, null, null, null, 31, null);
    }

    public static UpdateEvent copy$default(UpdateEvent updateEvent, Integer num, Integer num2, List list, List list2, List list3, int i, Object obj) {
        if ((i & 1) != 0) {
            num = updateEvent.progress;
        }
        if ((i & 2) != 0) {
            num2 = updateEvent.target;
        }
        List<FactionDto> list4 = list;
        if ((i & 4) != 0) {
            list4 = updateEvent.factions;
        }
        List<MemberDto> list5 = list2;
        if ((i & 8) != 0) {
            list5 = updateEvent.members;
        }
        List<RivalDto> list6 = list3;
        if ((i & 16) != 0) {
            list6 = updateEvent.rivals;
        }
        List list7 = list6;
        List list8 = list4;
        return updateEvent.copy(num, num2, list8, list5, list7);
    }

    public final Integer component1() {
        return this.progress;
    }

    public final Integer component2() {
        return this.target;
    }

    public final List<FactionDto> component3() {
        return this.factions;
    }

    public final List<MemberDto> component4() {
        return this.members;
    }

    public final List<RivalDto> component5() {
        return this.rivals;
    }

    public final UpdateEvent copy(Integer num, Integer num2, List<FactionDto> list, List<MemberDto> list2, List<RivalDto> list3) {
        return new UpdateEvent(num, num2, list, list2, list3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof UpdateEvent) {
            UpdateEvent updateEvent = (UpdateEvent) obj;
            return Intrinsics.areEqual(this.progress, updateEvent.progress) && Intrinsics.areEqual(this.target, updateEvent.target) && Intrinsics.areEqual(this.factions, updateEvent.factions) && Intrinsics.areEqual(this.members, updateEvent.members) && Intrinsics.areEqual(this.rivals, updateEvent.rivals);
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.progress;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.target;
        int hashCode2 = (hashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        List<FactionDto> list = this.factions;
        int hashCode3 = (hashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<MemberDto> list2 = this.members;
        int hashCode4 = (hashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<RivalDto> list3 = this.rivals;
        return hashCode4 + (list3 != null ? list3.hashCode() : 0);
    }

    public String toString() {
        Integer num = this.progress;
        Integer num2 = this.target;
        List<FactionDto> list = this.factions;
        List<MemberDto> list2 = this.members;
        return "UpdateEvent(progress=" + num + ", target=" + num2 + ", factions=" + list + ", members=" + list2 + ", rivals=" + this.rivals + ")";
    }

    public UpdateEvent(Integer num, Integer num2, List<FactionDto> list, List<MemberDto> list2, List<RivalDto> list3) {
        this.progress = num;
        this.target = num2;
        this.factions = list;
        this.members = list2;
        this.rivals = list3;
    }

    public UpdateEvent(Integer num, Integer num2, List list, List list2, List list3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2, (i & 4) != 0 ? null : list, (i & 8) != 0 ? null : list2, (i & 16) != 0 ? null : list3);
    }

    public final Integer getProgress() {
        return this.progress;
    }

    public final Integer getTarget() {
        return this.target;
    }

    public final List<FactionDto> getFactions() {
        return this.factions;
    }

    public final List<MemberDto> getMembers() {
        return this.members;
    }

    public final List<RivalDto> getRivals() {
        return this.rivals;
    }
}

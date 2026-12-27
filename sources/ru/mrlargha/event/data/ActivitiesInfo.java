package ru.mrlargha.event.data;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J/\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lru/mrlargha/event/data/ActivitiesInfo;", "", "currentBoxes", "", "maxBoxes", "activities", "", "Lru/mrlargha/event/data/ActivityData;", "<init>", "(IILjava/util/List;)V", "getCurrentBoxes", "()I", "getMaxBoxes", "getActivities", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "event"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ActivitiesInfo {
    private final List<ActivityData> activities;
    private final int currentBoxes;
    private final int maxBoxes;

    public static ActivitiesInfo copy$default(ActivitiesInfo activitiesInfo, int i, int i2, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = activitiesInfo.currentBoxes;
        }
        if ((i3 & 2) != 0) {
            i2 = activitiesInfo.maxBoxes;
        }
        if ((i3 & 4) != 0) {
            list = activitiesInfo.activities;
        }
        return activitiesInfo.copy(i, i2, list);
    }

    public final int component1() {
        return this.currentBoxes;
    }

    public final int component2() {
        return this.maxBoxes;
    }

    public final List<ActivityData> component3() {
        return this.activities;
    }

    public final ActivitiesInfo copy(int i, int i2, List<ActivityData> list) {
        return new ActivitiesInfo(i, i2, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ActivitiesInfo) {
            ActivitiesInfo activitiesInfo = (ActivitiesInfo) obj;
            return this.currentBoxes == activitiesInfo.currentBoxes && this.maxBoxes == activitiesInfo.maxBoxes && Intrinsics.areEqual(this.activities, activitiesInfo.activities);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((Integer.hashCode(this.currentBoxes) * 31) + Integer.hashCode(this.maxBoxes)) * 31;
        List<ActivityData> list = this.activities;
        return hashCode + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        int i = this.currentBoxes;
        int i2 = this.maxBoxes;
        return "ActivitiesInfo(currentBoxes=" + i + ", maxBoxes=" + i2 + ", activities=" + this.activities + ")";
    }

    public ActivitiesInfo(int i, int i2, List<ActivityData> list) {
        this.currentBoxes = i;
        this.maxBoxes = i2;
        this.activities = list;
    }

    public final int getCurrentBoxes() {
        return this.currentBoxes;
    }

    public final int getMaxBoxes() {
        return this.maxBoxes;
    }

    public final List<ActivityData> getActivities() {
        return this.activities;
    }
}

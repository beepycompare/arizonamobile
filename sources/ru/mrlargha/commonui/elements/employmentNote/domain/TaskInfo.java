package ru.mrlargha.commonui.elements.employmentNote.domain;

import androidx.media3.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\tHÆ\u0003JN\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0014\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010!\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\"\u001a\u00020#HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006$"}, d2 = {"Lru/mrlargha/commonui/elements/employmentNote/domain/TaskInfo;", "", TtmlNode.ATTR_ID, "", "progress", "max", "completed", "info", "indicator", "Lru/mrlargha/commonui/elements/employmentNote/domain/TaskIndicator;", "<init>", "(IIIILjava/lang/Integer;Lru/mrlargha/commonui/elements/employmentNote/domain/TaskIndicator;)V", "getId", "()I", "getProgress", "getMax", "getCompleted", "getInfo", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getIndicator", "()Lru/mrlargha/commonui/elements/employmentNote/domain/TaskIndicator;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(IIIILjava/lang/Integer;Lru/mrlargha/commonui/elements/employmentNote/domain/TaskIndicator;)Lru/mrlargha/commonui/elements/employmentNote/domain/TaskInfo;", "equals", "", "other", "hashCode", "toString", "", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class TaskInfo {
    private final int completed;
    private final int id;
    private final TaskIndicator indicator;
    private final Integer info;
    private final int max;
    private final int progress;

    public static TaskInfo copy$default(TaskInfo taskInfo, int i, int i2, int i3, int i4, Integer num, TaskIndicator taskIndicator, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = taskInfo.id;
        }
        if ((i5 & 2) != 0) {
            i2 = taskInfo.progress;
        }
        if ((i5 & 4) != 0) {
            i3 = taskInfo.max;
        }
        if ((i5 & 8) != 0) {
            i4 = taskInfo.completed;
        }
        if ((i5 & 16) != 0) {
            num = taskInfo.info;
        }
        if ((i5 & 32) != 0) {
            taskIndicator = taskInfo.indicator;
        }
        Integer num2 = num;
        TaskIndicator taskIndicator2 = taskIndicator;
        return taskInfo.copy(i, i2, i3, i4, num2, taskIndicator2);
    }

    public final int component1() {
        return this.id;
    }

    public final int component2() {
        return this.progress;
    }

    public final int component3() {
        return this.max;
    }

    public final int component4() {
        return this.completed;
    }

    public final Integer component5() {
        return this.info;
    }

    public final TaskIndicator component6() {
        return this.indicator;
    }

    public final TaskInfo copy(int i, int i2, int i3, int i4, Integer num, TaskIndicator taskIndicator) {
        return new TaskInfo(i, i2, i3, i4, num, taskIndicator);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TaskInfo) {
            TaskInfo taskInfo = (TaskInfo) obj;
            return this.id == taskInfo.id && this.progress == taskInfo.progress && this.max == taskInfo.max && this.completed == taskInfo.completed && Intrinsics.areEqual(this.info, taskInfo.info) && Intrinsics.areEqual(this.indicator, taskInfo.indicator);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((((((Integer.hashCode(this.id) * 31) + Integer.hashCode(this.progress)) * 31) + Integer.hashCode(this.max)) * 31) + Integer.hashCode(this.completed)) * 31;
        Integer num = this.info;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        TaskIndicator taskIndicator = this.indicator;
        return hashCode2 + (taskIndicator != null ? taskIndicator.hashCode() : 0);
    }

    public String toString() {
        int i = this.id;
        int i2 = this.progress;
        int i3 = this.max;
        int i4 = this.completed;
        Integer num = this.info;
        return "TaskInfo(id=" + i + ", progress=" + i2 + ", max=" + i3 + ", completed=" + i4 + ", info=" + num + ", indicator=" + this.indicator + ")";
    }

    public TaskInfo(int i, int i2, int i3, int i4, Integer num, TaskIndicator taskIndicator) {
        this.id = i;
        this.progress = i2;
        this.max = i3;
        this.completed = i4;
        this.info = num;
        this.indicator = taskIndicator;
    }

    public TaskInfo(int i, int i2, int i3, int i4, Integer num, TaskIndicator taskIndicator, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, i3, i4, (i5 & 16) != 0 ? null : num, (i5 & 32) != 0 ? null : taskIndicator);
    }

    public final int getId() {
        return this.id;
    }

    public final int getProgress() {
        return this.progress;
    }

    public final int getMax() {
        return this.max;
    }

    public final int getCompleted() {
        return this.completed;
    }

    public final Integer getInfo() {
        return this.info;
    }

    public final TaskIndicator getIndicator() {
        return this.indicator;
    }
}

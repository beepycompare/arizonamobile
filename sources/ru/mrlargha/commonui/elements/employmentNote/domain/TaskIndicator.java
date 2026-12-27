package ru.mrlargha.commonui.elements.employmentNote.domain;

import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u0000 /2\u00020\u0001:\u0001/Bo\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010%\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0010\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0016Jx\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010)J\u0014\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010-\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010.\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0018\u0010\u0016R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0019\u0010\u0016R\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR\u0015\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u001d\u0010\u0016R\u0015\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u001e\u0010\u0016¨\u00060"}, d2 = {"Lru/mrlargha/commonui/elements/employmentNote/domain/TaskIndicator;", "", "type", "", Constants.ScionAnalytics.PARAM_LABEL, "", "text", "color", "step", "steps", "seconds", "", "place", "points", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getType", "()I", "getLabel", "()Ljava/lang/String;", "getText", "getColor", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getStep", "getSteps", "getSeconds", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getPlace", "getPoints", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;)Lru/mrlargha/commonui/elements/employmentNote/domain/TaskIndicator;", "equals", "", "other", "hashCode", "toString", "Companion", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class TaskIndicator {
    public static final int COLOR_GRAY = 2;
    public static final int COLOR_GREEN = 0;
    public static final int COLOR_YELLOW = 1;
    public static final Companion Companion = new Companion(null);
    public static final int TYPE_PLACE = 4;
    public static final int TYPE_STATUS = 1;
    public static final int TYPE_STEPS = 2;
    public static final int TYPE_TIMER = 3;
    private final Integer color;
    private final String label;
    private final Integer place;
    private final Integer points;
    private final Long seconds;
    private final Integer step;
    private final Integer steps;
    private final String text;
    private final int type;

    public static TaskIndicator copy$default(TaskIndicator taskIndicator, int i, String str, String str2, Integer num, Integer num2, Integer num3, Long l, Integer num4, Integer num5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = taskIndicator.type;
        }
        if ((i2 & 2) != 0) {
            str = taskIndicator.label;
        }
        if ((i2 & 4) != 0) {
            str2 = taskIndicator.text;
        }
        if ((i2 & 8) != 0) {
            num = taskIndicator.color;
        }
        if ((i2 & 16) != 0) {
            num2 = taskIndicator.step;
        }
        if ((i2 & 32) != 0) {
            num3 = taskIndicator.steps;
        }
        if ((i2 & 64) != 0) {
            l = taskIndicator.seconds;
        }
        if ((i2 & 128) != 0) {
            num4 = taskIndicator.place;
        }
        if ((i2 & 256) != 0) {
            num5 = taskIndicator.points;
        }
        Integer num6 = num4;
        Integer num7 = num5;
        Integer num8 = num3;
        Long l2 = l;
        Integer num9 = num2;
        String str3 = str2;
        return taskIndicator.copy(i, str, str3, num, num9, num8, l2, num6, num7);
    }

    public final int component1() {
        return this.type;
    }

    public final String component2() {
        return this.label;
    }

    public final String component3() {
        return this.text;
    }

    public final Integer component4() {
        return this.color;
    }

    public final Integer component5() {
        return this.step;
    }

    public final Integer component6() {
        return this.steps;
    }

    public final Long component7() {
        return this.seconds;
    }

    public final Integer component8() {
        return this.place;
    }

    public final Integer component9() {
        return this.points;
    }

    public final TaskIndicator copy(int i, String str, String str2, Integer num, Integer num2, Integer num3, Long l, Integer num4, Integer num5) {
        return new TaskIndicator(i, str, str2, num, num2, num3, l, num4, num5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TaskIndicator) {
            TaskIndicator taskIndicator = (TaskIndicator) obj;
            return this.type == taskIndicator.type && Intrinsics.areEqual(this.label, taskIndicator.label) && Intrinsics.areEqual(this.text, taskIndicator.text) && Intrinsics.areEqual(this.color, taskIndicator.color) && Intrinsics.areEqual(this.step, taskIndicator.step) && Intrinsics.areEqual(this.steps, taskIndicator.steps) && Intrinsics.areEqual(this.seconds, taskIndicator.seconds) && Intrinsics.areEqual(this.place, taskIndicator.place) && Intrinsics.areEqual(this.points, taskIndicator.points);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.type) * 31;
        String str = this.label;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.text;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.color;
        int hashCode4 = (hashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.step;
        int hashCode5 = (hashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.steps;
        int hashCode6 = (hashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Long l = this.seconds;
        int hashCode7 = (hashCode6 + (l == null ? 0 : l.hashCode())) * 31;
        Integer num4 = this.place;
        int hashCode8 = (hashCode7 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.points;
        return hashCode8 + (num5 != null ? num5.hashCode() : 0);
    }

    public String toString() {
        int i = this.type;
        String str = this.label;
        String str2 = this.text;
        Integer num = this.color;
        Integer num2 = this.step;
        Integer num3 = this.steps;
        Long l = this.seconds;
        Integer num4 = this.place;
        return "TaskIndicator(type=" + i + ", label=" + str + ", text=" + str2 + ", color=" + num + ", step=" + num2 + ", steps=" + num3 + ", seconds=" + l + ", place=" + num4 + ", points=" + this.points + ")";
    }

    public TaskIndicator(int i, String str, String str2, Integer num, Integer num2, Integer num3, Long l, Integer num4, Integer num5) {
        this.type = i;
        this.label = str;
        this.text = str2;
        this.color = num;
        this.step = num2;
        this.steps = num3;
        this.seconds = l;
        this.place = num4;
        this.points = num5;
    }

    public TaskIndicator(int i, String str, String str2, Integer num, Integer num2, Integer num3, Long l, Integer num4, Integer num5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? null : num, (i2 & 16) != 0 ? null : num2, (i2 & 32) != 0 ? null : num3, (i2 & 64) != 0 ? null : l, (i2 & 128) != 0 ? null : num4, (i2 & 256) != 0 ? null : num5);
    }

    public final int getType() {
        return this.type;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getText() {
        return this.text;
    }

    public final Integer getColor() {
        return this.color;
    }

    public final Integer getStep() {
        return this.step;
    }

    public final Integer getSteps() {
        return this.steps;
    }

    public final Long getSeconds() {
        return this.seconds;
    }

    public final Integer getPlace() {
        return this.place;
    }

    public final Integer getPoints() {
        return this.points;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lru/mrlargha/commonui/elements/employmentNote/domain/TaskIndicator$Companion;", "", "<init>", "()V", "TYPE_STATUS", "", "TYPE_STEPS", "TYPE_TIMER", "TYPE_PLACE", "COLOR_GREEN", "COLOR_YELLOW", "COLOR_GRAY", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

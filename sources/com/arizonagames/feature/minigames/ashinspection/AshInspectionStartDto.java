package com.arizonagames.feature.minigames.ashinspection;

import androidx.core.app.FrameMetricsAggregator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001B\u007f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0011\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tHÆ\u0003J\u0011\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tHÆ\u0003J\u0010\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0086\u0001\u0010&\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010'J\u0014\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010+\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010,\u001a\u00020\u0005HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0016\u0010\u0011R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u001a\u0010\u0011R\u0015\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u001b\u0010\u0011R\u0015\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u001c\u0010\u0011¨\u0006-"}, d2 = {"Lcom/arizonagames/feature/minigames/ashinspection/AshInspectionStartDto;", "", "request", "", "inspector", "", "date", "scene", "findings", "", "positions", AshInspectionProtocol.REASON_TIME, "penalty", AshInspectionProtocol.REASON_ERRORS, "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getRequest", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getInspector", "()Ljava/lang/String;", "getDate", "getScene", "getFindings", "()Ljava/util/List;", "getPositions", "getTime", "getPenalty", "getErrors", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/arizonagames/feature/minigames/ashinspection/AshInspectionStartDto;", "equals", "", "other", "hashCode", "toString", "ash-inspection"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class AshInspectionStartDto {
    private final String date;
    private final Integer errors;
    private final List<Integer> findings;
    private final String inspector;
    private final Integer penalty;
    private final List<Integer> positions;
    private final Integer request;
    private final Integer scene;
    private final Integer time;

    public AshInspectionStartDto() {
        this(null, null, null, null, null, null, null, null, null, FrameMetricsAggregator.EVERY_DURATION, null);
    }

    public static AshInspectionStartDto copy$default(AshInspectionStartDto ashInspectionStartDto, Integer num, String str, String str2, Integer num2, List list, List list2, Integer num3, Integer num4, Integer num5, int i, Object obj) {
        if ((i & 1) != 0) {
            num = ashInspectionStartDto.request;
        }
        if ((i & 2) != 0) {
            str = ashInspectionStartDto.inspector;
        }
        if ((i & 4) != 0) {
            str2 = ashInspectionStartDto.date;
        }
        if ((i & 8) != 0) {
            num2 = ashInspectionStartDto.scene;
        }
        List<Integer> list3 = list;
        if ((i & 16) != 0) {
            list3 = ashInspectionStartDto.findings;
        }
        List<Integer> list4 = list2;
        if ((i & 32) != 0) {
            list4 = ashInspectionStartDto.positions;
        }
        if ((i & 64) != 0) {
            num3 = ashInspectionStartDto.time;
        }
        if ((i & 128) != 0) {
            num4 = ashInspectionStartDto.penalty;
        }
        if ((i & 256) != 0) {
            num5 = ashInspectionStartDto.errors;
        }
        Integer num6 = num4;
        Integer num7 = num5;
        List list5 = list4;
        Integer num8 = num3;
        List list6 = list3;
        String str3 = str2;
        return ashInspectionStartDto.copy(num, str, str3, num2, list6, list5, num8, num6, num7);
    }

    public final Integer component1() {
        return this.request;
    }

    public final String component2() {
        return this.inspector;
    }

    public final String component3() {
        return this.date;
    }

    public final Integer component4() {
        return this.scene;
    }

    public final List<Integer> component5() {
        return this.findings;
    }

    public final List<Integer> component6() {
        return this.positions;
    }

    public final Integer component7() {
        return this.time;
    }

    public final Integer component8() {
        return this.penalty;
    }

    public final Integer component9() {
        return this.errors;
    }

    public final AshInspectionStartDto copy(Integer num, String str, String str2, Integer num2, List<Integer> list, List<Integer> list2, Integer num3, Integer num4, Integer num5) {
        return new AshInspectionStartDto(num, str, str2, num2, list, list2, num3, num4, num5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AshInspectionStartDto) {
            AshInspectionStartDto ashInspectionStartDto = (AshInspectionStartDto) obj;
            return Intrinsics.areEqual(this.request, ashInspectionStartDto.request) && Intrinsics.areEqual(this.inspector, ashInspectionStartDto.inspector) && Intrinsics.areEqual(this.date, ashInspectionStartDto.date) && Intrinsics.areEqual(this.scene, ashInspectionStartDto.scene) && Intrinsics.areEqual(this.findings, ashInspectionStartDto.findings) && Intrinsics.areEqual(this.positions, ashInspectionStartDto.positions) && Intrinsics.areEqual(this.time, ashInspectionStartDto.time) && Intrinsics.areEqual(this.penalty, ashInspectionStartDto.penalty) && Intrinsics.areEqual(this.errors, ashInspectionStartDto.errors);
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.request;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.inspector;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.date;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.scene;
        int hashCode4 = (hashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        List<Integer> list = this.findings;
        int hashCode5 = (hashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        List<Integer> list2 = this.positions;
        int hashCode6 = (hashCode5 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Integer num3 = this.time;
        int hashCode7 = (hashCode6 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.penalty;
        int hashCode8 = (hashCode7 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.errors;
        return hashCode8 + (num5 != null ? num5.hashCode() : 0);
    }

    public String toString() {
        Integer num = this.request;
        String str = this.inspector;
        String str2 = this.date;
        Integer num2 = this.scene;
        List<Integer> list = this.findings;
        List<Integer> list2 = this.positions;
        Integer num3 = this.time;
        Integer num4 = this.penalty;
        return "AshInspectionStartDto(request=" + num + ", inspector=" + str + ", date=" + str2 + ", scene=" + num2 + ", findings=" + list + ", positions=" + list2 + ", time=" + num3 + ", penalty=" + num4 + ", errors=" + this.errors + ")";
    }

    public AshInspectionStartDto(Integer num, String str, String str2, Integer num2, List<Integer> list, List<Integer> list2, Integer num3, Integer num4, Integer num5) {
        this.request = num;
        this.inspector = str;
        this.date = str2;
        this.scene = num2;
        this.findings = list;
        this.positions = list2;
        this.time = num3;
        this.penalty = num4;
        this.errors = num5;
    }

    public AshInspectionStartDto(Integer num, String str, String str2, Integer num2, List list, List list2, Integer num3, Integer num4, Integer num5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : num2, (i & 16) != 0 ? null : list, (i & 32) != 0 ? null : list2, (i & 64) != 0 ? null : num3, (i & 128) != 0 ? null : num4, (i & 256) != 0 ? null : num5);
    }

    public final Integer getRequest() {
        return this.request;
    }

    public final String getInspector() {
        return this.inspector;
    }

    public final String getDate() {
        return this.date;
    }

    public final Integer getScene() {
        return this.scene;
    }

    public final List<Integer> getFindings() {
        return this.findings;
    }

    public final List<Integer> getPositions() {
        return this.positions;
    }

    public final Integer getTime() {
        return this.time;
    }

    public final Integer getPenalty() {
        return this.penalty;
    }

    public final Integer getErrors() {
        return this.errors;
    }
}

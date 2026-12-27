package ru.mrlargha.feature.battlepassWinter2025.data;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.app.FrameMetricsAggregator;
import com.arizona.launcher.UpdateServiceContract;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\b\u0081\b\u0018\u00002\u00020\u0001Bm\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0011\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010&\u001a\u00020\u0007HÆ\u0003J\t\u0010'\u001a\u00020\u0007HÆ\u0003J\t\u0010(\u001a\u00020\u0007HÆ\u0003J\t\u0010)\u001a\u00020\u000bHÆ\u0003J\t\u0010*\u001a\u00020\u000bHÆ\u0003J\t\u0010+\u001a\u00020\u000eHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0010HÆ\u0003Jo\u0010-\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÆ\u0001J\u0014\u0010.\u001a\u00020\u000e2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00100\u001a\u00020\u0007HÖ\u0081\u0004J\n\u00101\u001a\u00020\u0010HÖ\u0081\u0004R-\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0002¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R'\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004\u0092\u0002\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R%\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004\u0092\u0002\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR%\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004\u0092\u0002\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR%\u0010\t\u001a\u00020\u00078\u0006X\u0087\u0004\u0092\u0002\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR%\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004\u0092\u0002\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\n¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR%\u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004\u0092\u0002\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR%\u0010\r\u001a\u00020\u000e8\u0006X\u0087\u0004\u0092\u0002\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\r¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R'\u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004\u0092\u0002\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u000f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#Ê\u0001\u0002\b3¨\u00062"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/data/ArizonaLeaderboardResponse;", "", "rows", "", "Lru/mrlargha/feature/battlepassWinter2025/data/ArizonaLeaderboardRow;", "viewer", UpdateServiceContract.BundleKey.TOTAL, "", TypedValues.CycleType.S_WAVE_OFFSET, "limit", "updatedAt", "", "endSeason", "frozen", "", "serverName", "", "<init>", "(Ljava/util/List;Lru/mrlargha/feature/battlepassWinter2025/data/ArizonaLeaderboardRow;IIIJJZLjava/lang/String;)V", "getRows", "()Ljava/util/List;", "Lcom/google/gson/annotations/SerializedName;", "value", "getViewer", "()Lru/mrlargha/feature/battlepassWinter2025/data/ArizonaLeaderboardRow;", "getTotal", "()I", "getOffset", "getLimit", "getUpdatedAt", "()J", "getEndSeason", "getFrozen", "()Z", "getServerName", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "battle-pass", "Landroidx/annotation/Keep;"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ArizonaLeaderboardResponse {
    @SerializedName("endSeason")
    private final long endSeason;
    @SerializedName("frozen")
    private final boolean frozen;
    @SerializedName("limit")
    private final int limit;
    @SerializedName(TypedValues.CycleType.S_WAVE_OFFSET)
    private final int offset;
    @SerializedName("rows")
    private final List<ArizonaLeaderboardRow> rows;
    @SerializedName("serverName")
    private final String serverName;
    @SerializedName(UpdateServiceContract.BundleKey.TOTAL)
    private final int total;
    @SerializedName("updatedAt")
    private final long updatedAt;
    @SerializedName("viewer")
    private final ArizonaLeaderboardRow viewer;

    public ArizonaLeaderboardResponse() {
        this(null, null, 0, 0, 0, 0L, 0L, false, null, FrameMetricsAggregator.EVERY_DURATION, null);
    }

    public static ArizonaLeaderboardResponse copy$default(ArizonaLeaderboardResponse arizonaLeaderboardResponse, List list, ArizonaLeaderboardRow arizonaLeaderboardRow, int i, int i2, int i3, long j, long j2, boolean z, String str, int i4, Object obj) {
        List<ArizonaLeaderboardRow> list2 = list;
        if ((i4 & 1) != 0) {
            list2 = arizonaLeaderboardResponse.rows;
        }
        if ((i4 & 2) != 0) {
            arizonaLeaderboardRow = arizonaLeaderboardResponse.viewer;
        }
        if ((i4 & 4) != 0) {
            i = arizonaLeaderboardResponse.total;
        }
        if ((i4 & 8) != 0) {
            i2 = arizonaLeaderboardResponse.offset;
        }
        if ((i4 & 16) != 0) {
            i3 = arizonaLeaderboardResponse.limit;
        }
        if ((i4 & 32) != 0) {
            j = arizonaLeaderboardResponse.updatedAt;
        }
        if ((i4 & 64) != 0) {
            j2 = arizonaLeaderboardResponse.endSeason;
        }
        if ((i4 & 128) != 0) {
            z = arizonaLeaderboardResponse.frozen;
        }
        if ((i4 & 256) != 0) {
            str = arizonaLeaderboardResponse.serverName;
        }
        long j3 = j2;
        long j4 = j;
        int i5 = i2;
        int i6 = i3;
        int i7 = i;
        return arizonaLeaderboardResponse.copy(list2, arizonaLeaderboardRow, i7, i5, i6, j4, j3, z, str);
    }

    public final List<ArizonaLeaderboardRow> component1() {
        return this.rows;
    }

    public final ArizonaLeaderboardRow component2() {
        return this.viewer;
    }

    public final int component3() {
        return this.total;
    }

    public final int component4() {
        return this.offset;
    }

    public final int component5() {
        return this.limit;
    }

    public final long component6() {
        return this.updatedAt;
    }

    public final long component7() {
        return this.endSeason;
    }

    public final boolean component8() {
        return this.frozen;
    }

    public final String component9() {
        return this.serverName;
    }

    public final ArizonaLeaderboardResponse copy(List<ArizonaLeaderboardRow> list, ArizonaLeaderboardRow arizonaLeaderboardRow, int i, int i2, int i3, long j, long j2, boolean z, String str) {
        return new ArizonaLeaderboardResponse(list, arizonaLeaderboardRow, i, i2, i3, j, j2, z, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ArizonaLeaderboardResponse) {
            ArizonaLeaderboardResponse arizonaLeaderboardResponse = (ArizonaLeaderboardResponse) obj;
            return Intrinsics.areEqual(this.rows, arizonaLeaderboardResponse.rows) && Intrinsics.areEqual(this.viewer, arizonaLeaderboardResponse.viewer) && this.total == arizonaLeaderboardResponse.total && this.offset == arizonaLeaderboardResponse.offset && this.limit == arizonaLeaderboardResponse.limit && this.updatedAt == arizonaLeaderboardResponse.updatedAt && this.endSeason == arizonaLeaderboardResponse.endSeason && this.frozen == arizonaLeaderboardResponse.frozen && Intrinsics.areEqual(this.serverName, arizonaLeaderboardResponse.serverName);
        }
        return false;
    }

    public int hashCode() {
        List<ArizonaLeaderboardRow> list = this.rows;
        int hashCode = (list == null ? 0 : list.hashCode()) * 31;
        ArizonaLeaderboardRow arizonaLeaderboardRow = this.viewer;
        int hashCode2 = (((((((((((((hashCode + (arizonaLeaderboardRow == null ? 0 : arizonaLeaderboardRow.hashCode())) * 31) + Integer.hashCode(this.total)) * 31) + Integer.hashCode(this.offset)) * 31) + Integer.hashCode(this.limit)) * 31) + Long.hashCode(this.updatedAt)) * 31) + Long.hashCode(this.endSeason)) * 31) + Boolean.hashCode(this.frozen)) * 31;
        String str = this.serverName;
        return hashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        List<ArizonaLeaderboardRow> list = this.rows;
        ArizonaLeaderboardRow arizonaLeaderboardRow = this.viewer;
        int i = this.total;
        int i2 = this.offset;
        int i3 = this.limit;
        long j = this.updatedAt;
        long j2 = this.endSeason;
        boolean z = this.frozen;
        return "ArizonaLeaderboardResponse(rows=" + list + ", viewer=" + arizonaLeaderboardRow + ", total=" + i + ", offset=" + i2 + ", limit=" + i3 + ", updatedAt=" + j + ", endSeason=" + j2 + ", frozen=" + z + ", serverName=" + this.serverName + ")";
    }

    public ArizonaLeaderboardResponse(List<ArizonaLeaderboardRow> list, ArizonaLeaderboardRow arizonaLeaderboardRow, int i, int i2, int i3, long j, long j2, boolean z, String str) {
        this.rows = list;
        this.viewer = arizonaLeaderboardRow;
        this.total = i;
        this.offset = i2;
        this.limit = i3;
        this.updatedAt = j;
        this.endSeason = j2;
        this.frozen = z;
        this.serverName = str;
    }

    public ArizonaLeaderboardResponse(List list, ArizonaLeaderboardRow arizonaLeaderboardRow, int i, int i2, int i3, long j, long j2, boolean z, String str, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? null : list, (i4 & 2) != 0 ? null : arizonaLeaderboardRow, (i4 & 4) != 0 ? 0 : i, (i4 & 8) != 0 ? 0 : i2, (i4 & 16) != 0 ? 20 : i3, (i4 & 32) != 0 ? 0L : j, (i4 & 64) == 0 ? j2 : 0L, (i4 & 128) == 0 ? z : false, (i4 & 256) != 0 ? null : str);
    }

    public final List<ArizonaLeaderboardRow> getRows() {
        return this.rows;
    }

    public final ArizonaLeaderboardRow getViewer() {
        return this.viewer;
    }

    public final int getTotal() {
        return this.total;
    }

    public final int getOffset() {
        return this.offset;
    }

    public final int getLimit() {
        return this.limit;
    }

    public final long getUpdatedAt() {
        return this.updatedAt;
    }

    public final long getEndSeason() {
        return this.endSeason;
    }

    public final boolean getFrozen() {
        return this.frozen;
    }

    public final String getServerName() {
        return this.serverName;
    }
}

package ru.mrlargha.feature.battlepassWinter2025.data;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0003HÖ\u0081\u0004R'\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0002¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007Ê\u0001\u0002\b\u0013¨\u0006\u0012"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/data/ArizonaLeaderboardErrorBody;", "", "code", "", "<init>", "(Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "Lcom/google/gson/annotations/SerializedName;", "value", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "battle-pass", "Landroidx/annotation/Keep;"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ArizonaLeaderboardErrorBody {
    @SerializedName("code")
    private final String code;

    public ArizonaLeaderboardErrorBody() {
        this(null, 1, null);
    }

    public static ArizonaLeaderboardErrorBody copy$default(ArizonaLeaderboardErrorBody arizonaLeaderboardErrorBody, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = arizonaLeaderboardErrorBody.code;
        }
        return arizonaLeaderboardErrorBody.copy(str);
    }

    public final String component1() {
        return this.code;
    }

    public final ArizonaLeaderboardErrorBody copy(String str) {
        return new ArizonaLeaderboardErrorBody(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ArizonaLeaderboardErrorBody) && Intrinsics.areEqual(this.code, ((ArizonaLeaderboardErrorBody) obj).code);
    }

    public int hashCode() {
        String str = this.code;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return "ArizonaLeaderboardErrorBody(code=" + this.code + ")";
    }

    public ArizonaLeaderboardErrorBody(String str) {
        this.code = str;
    }

    public ArizonaLeaderboardErrorBody(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str);
    }

    public final String getCode() {
        return this.code;
    }
}

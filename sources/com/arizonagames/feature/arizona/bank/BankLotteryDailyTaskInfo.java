package com.arizonagames.feature.arizona.bank;

import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.gson.annotations.JsonAdapter;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J;\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0014\u0010\u001d\u001a\u00020\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010 \u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR%\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004\u0092\u0002\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\t0\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006!"}, d2 = {"Lcom/arizonagames/feature/arizona/bank/BankLotteryDailyTaskInfo;", "", TtmlNode.ATTR_ID, "", "title", "", "progress", "goal", "completed", "", "<init>", "(ILjava/lang/String;IIZ)V", "getId", "()I", "getTitle", "()Ljava/lang/String;", "getProgress", "getGoal", "getCompleted", "()Z", "Lcom/google/gson/annotations/JsonAdapter;", "value", "Lcom/arizonagames/feature/arizona/bank/BankBooleanJsonAdapter;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "bank"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class BankLotteryDailyTaskInfo {
    @JsonAdapter(BankBooleanJsonAdapter.class)
    private final boolean completed;
    private final int goal;
    private final int id;
    private final int progress;
    private final String title;

    public BankLotteryDailyTaskInfo() {
        this(0, null, 0, 0, false, 31, null);
    }

    public static BankLotteryDailyTaskInfo copy$default(BankLotteryDailyTaskInfo bankLotteryDailyTaskInfo, int i, String str, int i2, int i3, boolean z, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = bankLotteryDailyTaskInfo.id;
        }
        if ((i4 & 2) != 0) {
            str = bankLotteryDailyTaskInfo.title;
        }
        if ((i4 & 4) != 0) {
            i2 = bankLotteryDailyTaskInfo.progress;
        }
        if ((i4 & 8) != 0) {
            i3 = bankLotteryDailyTaskInfo.goal;
        }
        if ((i4 & 16) != 0) {
            z = bankLotteryDailyTaskInfo.completed;
        }
        boolean z2 = z;
        int i5 = i2;
        return bankLotteryDailyTaskInfo.copy(i, str, i5, i3, z2);
    }

    public final int component1() {
        return this.id;
    }

    public final String component2() {
        return this.title;
    }

    public final int component3() {
        return this.progress;
    }

    public final int component4() {
        return this.goal;
    }

    public final boolean component5() {
        return this.completed;
    }

    public final BankLotteryDailyTaskInfo copy(int i, String title, int i2, int i3, boolean z) {
        Intrinsics.checkNotNullParameter(title, "title");
        return new BankLotteryDailyTaskInfo(i, title, i2, i3, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BankLotteryDailyTaskInfo) {
            BankLotteryDailyTaskInfo bankLotteryDailyTaskInfo = (BankLotteryDailyTaskInfo) obj;
            return this.id == bankLotteryDailyTaskInfo.id && Intrinsics.areEqual(this.title, bankLotteryDailyTaskInfo.title) && this.progress == bankLotteryDailyTaskInfo.progress && this.goal == bankLotteryDailyTaskInfo.goal && this.completed == bankLotteryDailyTaskInfo.completed;
        }
        return false;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.id) * 31) + this.title.hashCode()) * 31) + Integer.hashCode(this.progress)) * 31) + Integer.hashCode(this.goal)) * 31) + Boolean.hashCode(this.completed);
    }

    public String toString() {
        int i = this.id;
        String str = this.title;
        int i2 = this.progress;
        int i3 = this.goal;
        return "BankLotteryDailyTaskInfo(id=" + i + ", title=" + str + ", progress=" + i2 + ", goal=" + i3 + ", completed=" + this.completed + ")";
    }

    public BankLotteryDailyTaskInfo(int i, String title, int i2, int i3, boolean z) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.id = i;
        this.title = title;
        this.progress = i2;
        this.goal = i3;
        this.completed = z;
    }

    public final int getId() {
        return this.id;
    }

    public BankLotteryDailyTaskInfo(int i, String str, int i2, int i3, boolean z, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0 : i, (i4 & 2) != 0 ? "" : str, (i4 & 4) != 0 ? 0 : i2, (i4 & 8) != 0 ? 0 : i3, (i4 & 16) != 0 ? false : z);
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getProgress() {
        return this.progress;
    }

    public final int getGoal() {
        return this.goal;
    }

    public final boolean getCompleted() {
        return this.completed;
    }
}

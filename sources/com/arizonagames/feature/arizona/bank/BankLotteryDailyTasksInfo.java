package com.arizonagames.feature.arizona.bank;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/arizonagames/feature/arizona/bank/BankLotteryDailyTasksInfo;", "", "ticketsToday", "", "ticketsMax", "tasks", "", "Lcom/arizonagames/feature/arizona/bank/BankLotteryDailyTaskInfo;", "<init>", "(IILjava/util/List;)V", "getTicketsToday", "()I", "getTicketsMax", "getTasks", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "bank"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class BankLotteryDailyTasksInfo {
    private final List<BankLotteryDailyTaskInfo> tasks;
    private final int ticketsMax;
    private final int ticketsToday;

    public BankLotteryDailyTasksInfo() {
        this(0, 0, null, 7, null);
    }

    public static BankLotteryDailyTasksInfo copy$default(BankLotteryDailyTasksInfo bankLotteryDailyTasksInfo, int i, int i2, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = bankLotteryDailyTasksInfo.ticketsToday;
        }
        if ((i3 & 2) != 0) {
            i2 = bankLotteryDailyTasksInfo.ticketsMax;
        }
        if ((i3 & 4) != 0) {
            list = bankLotteryDailyTasksInfo.tasks;
        }
        return bankLotteryDailyTasksInfo.copy(i, i2, list);
    }

    public final int component1() {
        return this.ticketsToday;
    }

    public final int component2() {
        return this.ticketsMax;
    }

    public final List<BankLotteryDailyTaskInfo> component3() {
        return this.tasks;
    }

    public final BankLotteryDailyTasksInfo copy(int i, int i2, List<BankLotteryDailyTaskInfo> tasks) {
        Intrinsics.checkNotNullParameter(tasks, "tasks");
        return new BankLotteryDailyTasksInfo(i, i2, tasks);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BankLotteryDailyTasksInfo) {
            BankLotteryDailyTasksInfo bankLotteryDailyTasksInfo = (BankLotteryDailyTasksInfo) obj;
            return this.ticketsToday == bankLotteryDailyTasksInfo.ticketsToday && this.ticketsMax == bankLotteryDailyTasksInfo.ticketsMax && Intrinsics.areEqual(this.tasks, bankLotteryDailyTasksInfo.tasks);
        }
        return false;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.ticketsToday) * 31) + Integer.hashCode(this.ticketsMax)) * 31) + this.tasks.hashCode();
    }

    public String toString() {
        int i = this.ticketsToday;
        int i2 = this.ticketsMax;
        return "BankLotteryDailyTasksInfo(ticketsToday=" + i + ", ticketsMax=" + i2 + ", tasks=" + this.tasks + ")";
    }

    public BankLotteryDailyTasksInfo(int i, int i2, List<BankLotteryDailyTaskInfo> tasks) {
        Intrinsics.checkNotNullParameter(tasks, "tasks");
        this.ticketsToday = i;
        this.ticketsMax = i2;
        this.tasks = tasks;
    }

    public final int getTicketsToday() {
        return this.ticketsToday;
    }

    public final int getTicketsMax() {
        return this.ticketsMax;
    }

    public BankLotteryDailyTasksInfo(int i, int i2, List list, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) != 0 ? CollectionsKt.emptyList() : list);
    }

    public final List<BankLotteryDailyTaskInfo> getTasks() {
        return this.tasks;
    }
}

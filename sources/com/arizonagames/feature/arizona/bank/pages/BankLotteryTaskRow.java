package com.arizonagames.feature.arizona.bank.pages;

import com.arizonagames.feature.arizona.bank.BankLotteryDailyTaskInfo;
import com.arizonagames.feature.arizona.bank.BankLotteryTaskInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\br\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/arizonagames/feature/arizona/bank/pages/BankLotteryTaskRow;", "", "Regular", "DailyHeader", "Daily", "Lcom/arizonagames/feature/arizona/bank/pages/BankLotteryTaskRow$Daily;", "Lcom/arizonagames/feature/arizona/bank/pages/BankLotteryTaskRow$DailyHeader;", "Lcom/arizonagames/feature/arizona/bank/pages/BankLotteryTaskRow$Regular;", "bank"}, k = 1, mv = {2, 4, 0}, xi = 48)
interface BankLotteryTaskRow {

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/arizonagames/feature/arizona/bank/pages/BankLotteryTaskRow$Regular;", "Lcom/arizonagames/feature/arizona/bank/pages/BankLotteryTaskRow;", "task", "Lcom/arizonagames/feature/arizona/bank/BankLotteryTaskInfo;", "<init>", "(Lcom/arizonagames/feature/arizona/bank/BankLotteryTaskInfo;)V", "getTask", "()Lcom/arizonagames/feature/arizona/bank/BankLotteryTaskInfo;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "bank"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Regular implements BankLotteryTaskRow {
        private final BankLotteryTaskInfo task;

        public static Regular copy$default(Regular regular, BankLotteryTaskInfo bankLotteryTaskInfo, int i, Object obj) {
            if ((i & 1) != 0) {
                bankLotteryTaskInfo = regular.task;
            }
            return regular.copy(bankLotteryTaskInfo);
        }

        public final BankLotteryTaskInfo component1() {
            return this.task;
        }

        public final Regular copy(BankLotteryTaskInfo task) {
            Intrinsics.checkNotNullParameter(task, "task");
            return new Regular(task);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Regular) && Intrinsics.areEqual(this.task, ((Regular) obj).task);
        }

        public int hashCode() {
            return this.task.hashCode();
        }

        public String toString() {
            return "Regular(task=" + this.task + ")";
        }

        public Regular(BankLotteryTaskInfo task) {
            Intrinsics.checkNotNullParameter(task, "task");
            this.task = task;
        }

        public final BankLotteryTaskInfo getTask() {
            return this.task;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/arizonagames/feature/arizona/bank/pages/BankLotteryTaskRow$DailyHeader;", "Lcom/arizonagames/feature/arizona/bank/pages/BankLotteryTaskRow;", "ticketsToday", "", "ticketsMax", "<init>", "(II)V", "getTicketsToday", "()I", "getTicketsMax", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "bank"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class DailyHeader implements BankLotteryTaskRow {
        private final int ticketsMax;
        private final int ticketsToday;

        public static DailyHeader copy$default(DailyHeader dailyHeader, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = dailyHeader.ticketsToday;
            }
            if ((i3 & 2) != 0) {
                i2 = dailyHeader.ticketsMax;
            }
            return dailyHeader.copy(i, i2);
        }

        public final int component1() {
            return this.ticketsToday;
        }

        public final int component2() {
            return this.ticketsMax;
        }

        public final DailyHeader copy(int i, int i2) {
            return new DailyHeader(i, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof DailyHeader) {
                DailyHeader dailyHeader = (DailyHeader) obj;
                return this.ticketsToday == dailyHeader.ticketsToday && this.ticketsMax == dailyHeader.ticketsMax;
            }
            return false;
        }

        public int hashCode() {
            return (Integer.hashCode(this.ticketsToday) * 31) + Integer.hashCode(this.ticketsMax);
        }

        public String toString() {
            int i = this.ticketsToday;
            return "DailyHeader(ticketsToday=" + i + ", ticketsMax=" + this.ticketsMax + ")";
        }

        public DailyHeader(int i, int i2) {
            this.ticketsToday = i;
            this.ticketsMax = i2;
        }

        public final int getTicketsMax() {
            return this.ticketsMax;
        }

        public final int getTicketsToday() {
            return this.ticketsToday;
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/arizonagames/feature/arizona/bank/pages/BankLotteryTaskRow$Daily;", "Lcom/arizonagames/feature/arizona/bank/pages/BankLotteryTaskRow;", "task", "Lcom/arizonagames/feature/arizona/bank/BankLotteryDailyTaskInfo;", "<init>", "(Lcom/arizonagames/feature/arizona/bank/BankLotteryDailyTaskInfo;)V", "getTask", "()Lcom/arizonagames/feature/arizona/bank/BankLotteryDailyTaskInfo;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "bank"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Daily implements BankLotteryTaskRow {
        private final BankLotteryDailyTaskInfo task;

        public static Daily copy$default(Daily daily, BankLotteryDailyTaskInfo bankLotteryDailyTaskInfo, int i, Object obj) {
            if ((i & 1) != 0) {
                bankLotteryDailyTaskInfo = daily.task;
            }
            return daily.copy(bankLotteryDailyTaskInfo);
        }

        public final BankLotteryDailyTaskInfo component1() {
            return this.task;
        }

        public final Daily copy(BankLotteryDailyTaskInfo task) {
            Intrinsics.checkNotNullParameter(task, "task");
            return new Daily(task);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Daily) && Intrinsics.areEqual(this.task, ((Daily) obj).task);
        }

        public int hashCode() {
            return this.task.hashCode();
        }

        public String toString() {
            return "Daily(task=" + this.task + ")";
        }

        public Daily(BankLotteryDailyTaskInfo task) {
            Intrinsics.checkNotNullParameter(task, "task");
            this.task = task;
        }

        public final BankLotteryDailyTaskInfo getTask() {
            return this.task;
        }
    }
}

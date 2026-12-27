package com.arizonagames.feature.arizona.newyearmail;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001B5\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003J\t\u0010\u001b\u001a\u00020\u000bHÆ\u0003JA\u0010\u001c\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0014\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010 \u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010!\u001a\u00020\u000bHÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\""}, d2 = {"Lcom/arizonagames/feature/arizona/newyearmail/MailState;", "", "letters", "", "Lcom/arizonagames/feature/arizona/newyearmail/MailLetter;", "storageCount", "", "storageMax", "delivery", "Lcom/arizonagames/feature/arizona/newyearmail/MailDelivery;", "deadline", "", "<init>", "(Ljava/util/List;IILcom/arizonagames/feature/arizona/newyearmail/MailDelivery;Ljava/lang/String;)V", "getLetters", "()Ljava/util/List;", "getStorageCount", "()I", "getStorageMax", "getDelivery", "()Lcom/arizonagames/feature/arizona/newyearmail/MailDelivery;", "getDeadline", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "new-year-mail"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class MailState {
    private final String deadline;
    private final MailDelivery delivery;
    private final List<MailLetter> letters;
    private final int storageCount;
    private final int storageMax;

    public static MailState copy$default(MailState mailState, List list, int i, int i2, MailDelivery mailDelivery, String str, int i3, Object obj) {
        List<MailLetter> list2 = list;
        if ((i3 & 1) != 0) {
            list2 = mailState.letters;
        }
        if ((i3 & 2) != 0) {
            i = mailState.storageCount;
        }
        if ((i3 & 4) != 0) {
            i2 = mailState.storageMax;
        }
        if ((i3 & 8) != 0) {
            mailDelivery = mailState.delivery;
        }
        if ((i3 & 16) != 0) {
            str = mailState.deadline;
        }
        String str2 = str;
        int i4 = i2;
        return mailState.copy(list2, i, i4, mailDelivery, str2);
    }

    public final List<MailLetter> component1() {
        return this.letters;
    }

    public final int component2() {
        return this.storageCount;
    }

    public final int component3() {
        return this.storageMax;
    }

    public final MailDelivery component4() {
        return this.delivery;
    }

    public final String component5() {
        return this.deadline;
    }

    public final MailState copy(List<MailLetter> letters, int i, int i2, MailDelivery delivery, String deadline) {
        Intrinsics.checkNotNullParameter(letters, "letters");
        Intrinsics.checkNotNullParameter(delivery, "delivery");
        Intrinsics.checkNotNullParameter(deadline, "deadline");
        return new MailState(letters, i, i2, delivery, deadline);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MailState) {
            MailState mailState = (MailState) obj;
            return Intrinsics.areEqual(this.letters, mailState.letters) && this.storageCount == mailState.storageCount && this.storageMax == mailState.storageMax && Intrinsics.areEqual(this.delivery, mailState.delivery) && Intrinsics.areEqual(this.deadline, mailState.deadline);
        }
        return false;
    }

    public int hashCode() {
        return (((((((this.letters.hashCode() * 31) + Integer.hashCode(this.storageCount)) * 31) + Integer.hashCode(this.storageMax)) * 31) + this.delivery.hashCode()) * 31) + this.deadline.hashCode();
    }

    public String toString() {
        List<MailLetter> list = this.letters;
        int i = this.storageCount;
        int i2 = this.storageMax;
        MailDelivery mailDelivery = this.delivery;
        return "MailState(letters=" + list + ", storageCount=" + i + ", storageMax=" + i2 + ", delivery=" + mailDelivery + ", deadline=" + this.deadline + ")";
    }

    public MailState(List<MailLetter> letters, int i, int i2, MailDelivery delivery, String deadline) {
        Intrinsics.checkNotNullParameter(letters, "letters");
        Intrinsics.checkNotNullParameter(delivery, "delivery");
        Intrinsics.checkNotNullParameter(deadline, "deadline");
        this.letters = letters;
        this.storageCount = i;
        this.storageMax = i2;
        this.delivery = delivery;
        this.deadline = deadline;
    }

    public final List<MailLetter> getLetters() {
        return this.letters;
    }

    public final int getStorageCount() {
        return this.storageCount;
    }

    public final int getStorageMax() {
        return this.storageMax;
    }

    public final MailDelivery getDelivery() {
        return this.delivery;
    }

    public final String getDeadline() {
        return this.deadline;
    }
}

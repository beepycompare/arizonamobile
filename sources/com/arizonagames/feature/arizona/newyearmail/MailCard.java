package com.arizonagames.feature.arizona.newyearmail;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0080\b\u0018\u0000 32\u00020\u0001:\u00013B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010)\u001a\u00020#2\u0006\u0010*\u001a\u00020\u001fJ\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0005HÆ\u0003J\u000f\u0010-\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J-\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0014\u0010/\u001a\u00020#2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00101\u001a\u00020\u0005HÖ\u0081\u0004J\n\u00102\u001a\u00020\u0012HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u000eR\u0011\u0010\u0017\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001a\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0014R\u0011\u0010\u001c\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0014R\u0011\u0010\u001e\u001a\u00020\u001f8F¢\u0006\u0006\u001a\u0004\b \u0010!R\u0011\u0010\"\u001a\u00020#8F¢\u0006\u0006\u001a\u0004\b\"\u0010$R\u0017\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00078F¢\u0006\u0006\u001a\u0004\b&\u0010\u0010R\u0017\u0010'\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00078F¢\u0006\u0006\u001a\u0004\b(\u0010\u0010¨\u00064"}, d2 = {"Lcom/arizonagames/feature/arizona/newyearmail/MailCard;", "", "kind", "Lcom/arizonagames/feature/arizona/newyearmail/MailKind;", "senderId", "", "letters", "", "Lcom/arizonagames/feature/arizona/newyearmail/MailLetter;", "<init>", "(Lcom/arizonagames/feature/arizona/newyearmail/MailKind;ILjava/util/List;)V", "getKind", "()Lcom/arizonagames/feature/arizona/newyearmail/MailKind;", "getSenderId", "()I", "getLetters", "()Ljava/util/List;", "key", "", "getKey", "()Ljava/lang/String;", "count", "getCount", "oldest", "getOldest", "()Lcom/arizonagames/feature/arizona/newyearmail/MailLetter;", "sender", "getSender", "role", "getRole", "expiresAtMs", "", "getExpiresAtMs", "()J", "isNew", "", "()Z", "ids", "getIds", "newIds", "getNewIds", "isUrgent", "nowMs", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "Companion", "new-year-mail"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class MailCard {
    public static final Companion Companion = new Companion(null);
    private final String key;
    private final MailKind kind;
    private final List<MailLetter> letters;
    private final int senderId;

    public static MailCard copy$default(MailCard mailCard, MailKind mailKind, int i, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            mailKind = mailCard.kind;
        }
        if ((i2 & 2) != 0) {
            i = mailCard.senderId;
        }
        if ((i2 & 4) != 0) {
            list = mailCard.letters;
        }
        return mailCard.copy(mailKind, i, list);
    }

    public final MailKind component1() {
        return this.kind;
    }

    public final int component2() {
        return this.senderId;
    }

    public final List<MailLetter> component3() {
        return this.letters;
    }

    public final MailCard copy(MailKind kind, int i, List<MailLetter> letters) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(letters, "letters");
        return new MailCard(kind, i, letters);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MailCard) {
            MailCard mailCard = (MailCard) obj;
            return this.kind == mailCard.kind && this.senderId == mailCard.senderId && Intrinsics.areEqual(this.letters, mailCard.letters);
        }
        return false;
    }

    public int hashCode() {
        return (((this.kind.hashCode() * 31) + Integer.hashCode(this.senderId)) * 31) + this.letters.hashCode();
    }

    public String toString() {
        MailKind mailKind = this.kind;
        int i = this.senderId;
        return "MailCard(kind=" + mailKind + ", senderId=" + i + ", letters=" + this.letters + ")";
    }

    public MailCard(MailKind kind, int i, List<MailLetter> letters) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(letters, "letters");
        this.kind = kind;
        this.senderId = i;
        this.letters = letters;
        this.key = Companion.keyOf(kind, i);
    }

    public final MailKind getKind() {
        return this.kind;
    }

    public final int getSenderId() {
        return this.senderId;
    }

    public final List<MailLetter> getLetters() {
        return this.letters;
    }

    public final String getKey() {
        return this.key;
    }

    public final int getCount() {
        return this.letters.size();
    }

    public final MailLetter getOldest() {
        return (MailLetter) CollectionsKt.first((List<? extends Object>) this.letters);
    }

    public final String getSender() {
        return getOldest().getSender();
    }

    public final String getRole() {
        return getOldest().getRole();
    }

    public final long getExpiresAtMs() {
        return getOldest().getExpiresAtMs();
    }

    public final boolean isNew() {
        List<MailLetter> list = this.letters;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (MailLetter mailLetter : list) {
            if (mailLetter.isNew()) {
                return true;
            }
        }
        return false;
    }

    public final List<Long> getIds() {
        List<MailLetter> list = this.letters;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (MailLetter mailLetter : list) {
            arrayList.add(Long.valueOf(mailLetter.getId()));
        }
        return arrayList;
    }

    public final List<Long> getNewIds() {
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.letters) {
            if (((MailLetter) obj).isNew()) {
                arrayList.add(obj);
            }
        }
        ArrayList<MailLetter> arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        for (MailLetter mailLetter : arrayList2) {
            arrayList3.add(Long.valueOf(mailLetter.getId()));
        }
        return arrayList3;
    }

    public final boolean isUrgent(long j) {
        return getExpiresAtMs() - j < NewYearMailProtocol.URGENT_MS;
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/arizonagames/feature/arizona/newyearmail/MailCard$Companion;", "", "<init>", "()V", "keyOf", "", "kind", "Lcom/arizonagames/feature/arizona/newyearmail/MailKind;", "senderId", "", "new-year-mail"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String keyOf(MailKind kind, int i) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            return kind.name() + StringUtils.PROCESS_POSTFIX_DELIMITER + i;
        }
    }
}

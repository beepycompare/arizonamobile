package com.arizonagames.feature.arizona.newyearmail;

import androidx.media3.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0080\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J\t\u0010 \u001a\u00020\tHÆ\u0003J\t\u0010!\u001a\u00020\tHÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\tHÆ\u0003J\t\u0010$\u001a\u00020\u000eHÆ\u0003JY\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0014\u0010&\u001a\u00020\u000e2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010(\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010)\u001a\u00020\tHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u001c¨\u0006*"}, d2 = {"Lcom/arizonagames/feature/arizona/newyearmail/MailLetter;", "", TtmlNode.ATTR_ID, "", "kind", "Lcom/arizonagames/feature/arizona/newyearmail/MailKind;", "senderId", "", "sender", "", "role", "expiresAtMs", "text", "isNew", "", "<init>", "(JLcom/arizonagames/feature/arizona/newyearmail/MailKind;ILjava/lang/String;Ljava/lang/String;JLjava/lang/String;Z)V", "getId", "()J", "getKind", "()Lcom/arizonagames/feature/arizona/newyearmail/MailKind;", "getSenderId", "()I", "getSender", "()Ljava/lang/String;", "getRole", "getExpiresAtMs", "getText", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "new-year-mail"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class MailLetter {
    private final long expiresAtMs;
    private final long id;
    private final boolean isNew;
    private final MailKind kind;
    private final String role;
    private final String sender;
    private final int senderId;
    private final String text;

    public static MailLetter copy$default(MailLetter mailLetter, long j, MailKind mailKind, int i, String str, String str2, long j2, String str3, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j = mailLetter.id;
        }
        long j3 = j;
        if ((i2 & 2) != 0) {
            mailKind = mailLetter.kind;
        }
        MailKind mailKind2 = mailKind;
        if ((i2 & 4) != 0) {
            i = mailLetter.senderId;
        }
        return mailLetter.copy(j3, mailKind2, i, (i2 & 8) != 0 ? mailLetter.sender : str, (i2 & 16) != 0 ? mailLetter.role : str2, (i2 & 32) != 0 ? mailLetter.expiresAtMs : j2, (i2 & 64) != 0 ? mailLetter.text : str3, (i2 & 128) != 0 ? mailLetter.isNew : z);
    }

    public final long component1() {
        return this.id;
    }

    public final MailKind component2() {
        return this.kind;
    }

    public final int component3() {
        return this.senderId;
    }

    public final String component4() {
        return this.sender;
    }

    public final String component5() {
        return this.role;
    }

    public final long component6() {
        return this.expiresAtMs;
    }

    public final String component7() {
        return this.text;
    }

    public final boolean component8() {
        return this.isNew;
    }

    public final MailLetter copy(long j, MailKind kind, int i, String sender, String role, long j2, String text, boolean z) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(sender, "sender");
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(text, "text");
        return new MailLetter(j, kind, i, sender, role, j2, text, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MailLetter) {
            MailLetter mailLetter = (MailLetter) obj;
            return this.id == mailLetter.id && this.kind == mailLetter.kind && this.senderId == mailLetter.senderId && Intrinsics.areEqual(this.sender, mailLetter.sender) && Intrinsics.areEqual(this.role, mailLetter.role) && this.expiresAtMs == mailLetter.expiresAtMs && Intrinsics.areEqual(this.text, mailLetter.text) && this.isNew == mailLetter.isNew;
        }
        return false;
    }

    public int hashCode() {
        return (((((((((((((Long.hashCode(this.id) * 31) + this.kind.hashCode()) * 31) + Integer.hashCode(this.senderId)) * 31) + this.sender.hashCode()) * 31) + this.role.hashCode()) * 31) + Long.hashCode(this.expiresAtMs)) * 31) + this.text.hashCode()) * 31) + Boolean.hashCode(this.isNew);
    }

    public String toString() {
        long j = this.id;
        MailKind mailKind = this.kind;
        int i = this.senderId;
        String str = this.sender;
        String str2 = this.role;
        long j2 = this.expiresAtMs;
        String str3 = this.text;
        return "MailLetter(id=" + j + ", kind=" + mailKind + ", senderId=" + i + ", sender=" + str + ", role=" + str2 + ", expiresAtMs=" + j2 + ", text=" + str3 + ", isNew=" + this.isNew + ")";
    }

    public MailLetter(long j, MailKind kind, int i, String sender, String role, long j2, String text, boolean z) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(sender, "sender");
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(text, "text");
        this.id = j;
        this.kind = kind;
        this.senderId = i;
        this.sender = sender;
        this.role = role;
        this.expiresAtMs = j2;
        this.text = text;
        this.isNew = z;
    }

    public final long getId() {
        return this.id;
    }

    public final MailKind getKind() {
        return this.kind;
    }

    public final int getSenderId() {
        return this.senderId;
    }

    public final String getSender() {
        return this.sender;
    }

    public final String getRole() {
        return this.role;
    }

    public final long getExpiresAtMs() {
        return this.expiresAtMs;
    }

    public final String getText() {
        return this.text;
    }

    public final boolean isNew() {
        return this.isNew;
    }
}

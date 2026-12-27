package com.arizonagames.feature.arizona.newyearmail;

import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001BG\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u000eJ\u001d\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u0012J'\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u0015R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/arizonagames/feature/arizona/newyearmail/MailLetterBook;", "", "nicks", "", "", "roles", "texts", "midnightTexts", "midnightRole", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "nick", "senderId", "", "(Ljava/lang/Integer;)Ljava/lang/String;", "role", "kind", "Lcom/arizonagames/feature/arizona/newyearmail/MailKind;", "(Lcom/arizonagames/feature/arizona/newyearmail/MailKind;Ljava/lang/Integer;)Ljava/lang/String;", "text", "textId", "(Lcom/arizonagames/feature/arizona/newyearmail/MailKind;Ljava/lang/Integer;Ljava/lang/Integer;)Ljava/lang/String;", "new-year-mail"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class MailLetterBook {
    private final String midnightRole;
    private final List<String> midnightTexts;
    private final List<String> nicks;
    private final List<String> roles;
    private final List<String> texts;

    @Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
    public static final class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MailKind.values().length];
            try {
                iArr[MailKind.MIDNIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MailKind.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public MailLetterBook(List<String> nicks, List<String> roles, List<String> texts, List<String> midnightTexts, String midnightRole) {
        Intrinsics.checkNotNullParameter(nicks, "nicks");
        Intrinsics.checkNotNullParameter(roles, "roles");
        Intrinsics.checkNotNullParameter(texts, "texts");
        Intrinsics.checkNotNullParameter(midnightTexts, "midnightTexts");
        Intrinsics.checkNotNullParameter(midnightRole, "midnightRole");
        this.nicks = nicks;
        this.roles = roles;
        this.texts = texts;
        this.midnightTexts = midnightTexts;
        this.midnightRole = midnightRole;
    }

    public final String nick(Integer num) {
        String str = num != null ? (String) CollectionsKt.getOrNull(this.nicks, num.intValue()) : null;
        return str == null ? "" : str;
    }

    public final String role(MailKind kind, Integer num) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        if (kind == MailKind.MIDNIGHT) {
            return this.midnightRole;
        }
        String str = num != null ? (String) CollectionsKt.getOrNull(this.roles, num.intValue()) : null;
        return str == null ? "" : str;
    }

    public final String text(MailKind kind, Integer num, Integer num2) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        int i = WhenMappings.$EnumSwitchMapping$0[kind.ordinal()];
        String str = null;
        if (i != 1) {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            if (num != null) {
                str = (String) CollectionsKt.getOrNull(this.texts, num.intValue());
            }
        } else if (num2 != null) {
            str = (String) CollectionsKt.getOrNull(this.midnightTexts, num2.intValue());
        }
        return str == null ? "" : str;
    }
}

package com.arizonagames.feature.arizona.newyearmail;

import com.arizonagames.feature.arizona.giftnote.GiftNoteProtocol;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0006\f\r\u000e\u000f\u0010\u0011B\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0003J\u0012\u0010\b\u001a\u00020\t*\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0001\u0006\u0012\u0013\u0014\u0015\u0016\u0017¨\u0006\u0018"}, d2 = {"Lcom/arizonagames/feature/arizona/newyearmail/NewYearMailAction;", "", "name", "", "<init>", "(Ljava/lang/String;)V", "toJson", "uiSession", "toJsonArray", "Lcom/google/gson/JsonArray;", "", "", "Close", "Info", "Take", "TakeAll", "Remind", "Seen", "Lcom/arizonagames/feature/arizona/newyearmail/NewYearMailAction$Close;", "Lcom/arizonagames/feature/arizona/newyearmail/NewYearMailAction$Info;", "Lcom/arizonagames/feature/arizona/newyearmail/NewYearMailAction$Remind;", "Lcom/arizonagames/feature/arizona/newyearmail/NewYearMailAction$Seen;", "Lcom/arizonagames/feature/arizona/newyearmail/NewYearMailAction$Take;", "Lcom/arizonagames/feature/arizona/newyearmail/NewYearMailAction$TakeAll;", "new-year-mail"}, k = 1, mv = {2, 4, 0}, xi = 48)
public abstract class NewYearMailAction {
    private final String name;

    public NewYearMailAction(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/arizonagames/feature/arizona/newyearmail/NewYearMailAction$Close;", "Lcom/arizonagames/feature/arizona/newyearmail/NewYearMailAction;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "new-year-mail"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Close extends NewYearMailAction {
        public static final Close INSTANCE = new Close();

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Close) {
                Close close = (Close) obj;
                return true;
            }
            return false;
        }

        public int hashCode() {
            return -1765848364;
        }

        public String toString() {
            return "Close";
        }

        private Close() {
            super(GiftNoteProtocol.ACTION_CLOSE, null);
        }
    }

    private NewYearMailAction(String str) {
        this.name = str;
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/arizonagames/feature/arizona/newyearmail/NewYearMailAction$Info;", "Lcom/arizonagames/feature/arizona/newyearmail/NewYearMailAction;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "new-year-mail"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Info extends NewYearMailAction {
        public static final Info INSTANCE = new Info();

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Info) {
                Info info = (Info) obj;
                return true;
            }
            return false;
        }

        public int hashCode() {
            return -1442255790;
        }

        public String toString() {
            return "Info";
        }

        private Info() {
            super("info", null);
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/arizonagames/feature/arizona/newyearmail/NewYearMailAction$Take;", "Lcom/arizonagames/feature/arizona/newyearmail/NewYearMailAction;", "letterIds", "", "", "<init>", "(Ljava/util/List;)V", "getLetterIds", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "new-year-mail"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Take extends NewYearMailAction {
        private final List<Long> letterIds;

        public static Take copy$default(Take take, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = take.letterIds;
            }
            return take.copy(list);
        }

        public final List<Long> component1() {
            return this.letterIds;
        }

        public final Take copy(List<Long> letterIds) {
            Intrinsics.checkNotNullParameter(letterIds, "letterIds");
            return new Take(letterIds);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Take) && Intrinsics.areEqual(this.letterIds, ((Take) obj).letterIds);
        }

        public int hashCode() {
            return this.letterIds.hashCode();
        }

        public String toString() {
            return "Take(letterIds=" + this.letterIds + ")";
        }

        public Take(List<Long> letterIds) {
            super("take", null);
            Intrinsics.checkNotNullParameter(letterIds, "letterIds");
            this.letterIds = letterIds;
        }

        public final List<Long> getLetterIds() {
            return this.letterIds;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/arizonagames/feature/arizona/newyearmail/NewYearMailAction$TakeAll;", "Lcom/arizonagames/feature/arizona/newyearmail/NewYearMailAction;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "new-year-mail"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class TakeAll extends NewYearMailAction {
        public static final TakeAll INSTANCE = new TakeAll();

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof TakeAll) {
                TakeAll takeAll = (TakeAll) obj;
                return true;
            }
            return false;
        }

        public int hashCode() {
            return 1415401846;
        }

        public String toString() {
            return "TakeAll";
        }

        private TakeAll() {
            super("takeAll", null);
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/arizonagames/feature/arizona/newyearmail/NewYearMailAction$Remind;", "Lcom/arizonagames/feature/arizona/newyearmail/NewYearMailAction;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "new-year-mail"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Remind extends NewYearMailAction {
        public static final Remind INSTANCE = new Remind();

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Remind) {
                Remind remind = (Remind) obj;
                return true;
            }
            return false;
        }

        public int hashCode() {
            return 1516179369;
        }

        public String toString() {
            return "Remind";
        }

        private Remind() {
            super("remind", null);
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/arizonagames/feature/arizona/newyearmail/NewYearMailAction$Seen;", "Lcom/arizonagames/feature/arizona/newyearmail/NewYearMailAction;", "letterIds", "", "", "<init>", "(Ljava/util/List;)V", "getLetterIds", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "new-year-mail"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Seen extends NewYearMailAction {
        private final List<Long> letterIds;

        public static Seen copy$default(Seen seen, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = seen.letterIds;
            }
            return seen.copy(list);
        }

        public final List<Long> component1() {
            return this.letterIds;
        }

        public final Seen copy(List<Long> letterIds) {
            Intrinsics.checkNotNullParameter(letterIds, "letterIds");
            return new Seen(letterIds);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Seen) && Intrinsics.areEqual(this.letterIds, ((Seen) obj).letterIds);
        }

        public int hashCode() {
            return this.letterIds.hashCode();
        }

        public String toString() {
            return "Seen(letterIds=" + this.letterIds + ")";
        }

        public Seen(List<Long> letterIds) {
            super("seen", null);
            Intrinsics.checkNotNullParameter(letterIds, "letterIds");
            this.letterIds = letterIds;
        }

        public final List<Long> getLetterIds() {
            return this.letterIds;
        }
    }

    public final String toJson(String uiSession) {
        Intrinsics.checkNotNullParameter(uiSession, "uiSession");
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("version", (Number) 1);
        jsonObject.addProperty("uiSession", uiSession);
        jsonObject.addProperty("action", this.name);
        if (this instanceof Take) {
            jsonObject.add("letterIds", toJsonArray(((Take) this).getLetterIds()));
        } else if (this instanceof Seen) {
            jsonObject.add("letterIds", toJsonArray(((Seen) this).getLetterIds()));
        } else if (!Intrinsics.areEqual(this, Close.INSTANCE) && !Intrinsics.areEqual(this, Info.INSTANCE) && !Intrinsics.areEqual(this, TakeAll.INSTANCE) && !Intrinsics.areEqual(this, Remind.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
        }
        String jsonObject2 = jsonObject.toString();
        Intrinsics.checkNotNullExpressionValue(jsonObject2, "toString(...)");
        return jsonObject2;
    }

    private final JsonArray toJsonArray(List<Long> list) {
        JsonArray jsonArray = new JsonArray();
        for (Number number : list) {
            jsonArray.add(number);
        }
        return jsonArray;
    }
}

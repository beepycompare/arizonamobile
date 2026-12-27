package androidx.compose.ui.text.input;

import com.arizona.launcher.MessagingService;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087@\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u0003HÖ\u0081\u0004R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0088\u0001\u0002\u0092\u0001\u00020\u0003¨\u0006\u000f"}, d2 = {"Landroidx/compose/ui/text/input/ImeAction;", "", "value", "", "constructor-impl", "(I)I", "toString", "", "toString-impl", "(I)Ljava/lang/String;", "equals", "", "other", "hashCode", "Companion", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
public final class ImeAction {
    private final int value;
    public static final Companion Companion = new Companion(null);
    private static final int Unspecified = m7774constructorimpl(-1);
    private static final int Default = m7774constructorimpl(1);
    private static final int None = m7774constructorimpl(0);
    private static final int Go = m7774constructorimpl(2);
    private static final int Search = m7774constructorimpl(3);
    private static final int Send = m7774constructorimpl(4);
    private static final int Previous = m7774constructorimpl(5);
    private static final int Next = m7774constructorimpl(6);
    private static final int Done = m7774constructorimpl(7);

    public static final ImeAction m7773boximpl(int i) {
        return new ImeAction(i);
    }

    private static int m7774constructorimpl(int i) {
        return i;
    }

    public static boolean m7775equalsimpl(int i, Object obj) {
        return (obj instanceof ImeAction) && i == ((ImeAction) obj).m7779unboximpl();
    }

    public static final boolean m7776equalsimpl0(int i, int i2) {
        return i == i2;
    }

    public static int m7777hashCodeimpl(int i) {
        return Integer.hashCode(i);
    }

    public boolean equals(Object obj) {
        return m7775equalsimpl(this.value, obj);
    }

    public int hashCode() {
        return m7777hashCodeimpl(this.value);
    }

    public final int m7779unboximpl() {
        return this.value;
    }

    private ImeAction(int i) {
        this.value = i;
    }

    public String toString() {
        return m7778toStringimpl(this.value);
    }

    public static String m7778toStringimpl(int i) {
        return m7776equalsimpl0(i, Unspecified) ? "Unspecified" : m7776equalsimpl0(i, None) ? "None" : m7776equalsimpl0(i, Default) ? MessagingService.CHANNEL_ID : m7776equalsimpl0(i, Go) ? "Go" : m7776equalsimpl0(i, Search) ? "Search" : m7776equalsimpl0(i, Send) ? "Send" : m7776equalsimpl0(i, Previous) ? "Previous" : m7776equalsimpl0(i, Next) ? "Next" : m7776equalsimpl0(i, Done) ? "Done" : "Invalid";
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001d\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001e\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010\t\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\bR\u001e\u0010\n\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010\t\u0012\u0004\b\u000b\u0010\u0003\u001a\u0004\b\f\u0010\bR\u001e\u0010\r\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010\t\u0012\u0004\b\u000e\u0010\u0003\u001a\u0004\b\u000f\u0010\bR\u001e\u0010\u0010\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010\t\u0012\u0004\b\u0011\u0010\u0003\u001a\u0004\b\u0012\u0010\bR\u001e\u0010\u0013\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010\t\u0012\u0004\b\u0014\u0010\u0003\u001a\u0004\b\u0015\u0010\bR\u001e\u0010\u0016\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010\t\u0012\u0004\b\u0017\u0010\u0003\u001a\u0004\b\u0018\u0010\bR\u001e\u0010\u0019\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010\t\u0012\u0004\b\u001a\u0010\u0003\u001a\u0004\b\u001b\u0010\bR\u001e\u0010\u001c\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010\t\u0012\u0004\b\u001d\u0010\u0003\u001a\u0004\b\u001e\u0010\bR\u001e\u0010\u001f\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010\t\u0012\u0004\b \u0010\u0003\u001a\u0004\b!\u0010\b¨\u0006\""}, d2 = {"Landroidx/compose/ui/text/input/ImeAction$Companion;", "", "<init>", "()V", "Unspecified", "Landroidx/compose/ui/text/input/ImeAction;", "getUnspecified-eUduSuo$annotations", "getUnspecified-eUduSuo", "()I", "I", MessagingService.CHANNEL_ID, "getDefault-eUduSuo$annotations", "getDefault-eUduSuo", "None", "getNone-eUduSuo$annotations", "getNone-eUduSuo", "Go", "getGo-eUduSuo$annotations", "getGo-eUduSuo", "Search", "getSearch-eUduSuo$annotations", "getSearch-eUduSuo", "Send", "getSend-eUduSuo$annotations", "getSend-eUduSuo", "Previous", "getPrevious-eUduSuo$annotations", "getPrevious-eUduSuo", "Next", "getNext-eUduSuo$annotations", "getNext-eUduSuo", "Done", "getDone-eUduSuo$annotations", "getDone-eUduSuo", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static void m7780getDefaulteUduSuo$annotations() {
        }

        public static void m7781getDoneeUduSuo$annotations() {
        }

        public static void m7782getGoeUduSuo$annotations() {
        }

        public static void m7783getNexteUduSuo$annotations() {
        }

        public static void m7784getNoneeUduSuo$annotations() {
        }

        public static void m7785getPreviouseUduSuo$annotations() {
        }

        public static void m7786getSearcheUduSuo$annotations() {
        }

        public static void m7787getSendeUduSuo$annotations() {
        }

        public static void m7788getUnspecifiedeUduSuo$annotations() {
        }

        private Companion() {
        }

        public final int m7797getUnspecifiedeUduSuo() {
            return ImeAction.Unspecified;
        }

        public final int m7789getDefaulteUduSuo() {
            return ImeAction.Default;
        }

        public final int m7793getNoneeUduSuo() {
            return ImeAction.None;
        }

        public final int m7791getGoeUduSuo() {
            return ImeAction.Go;
        }

        public final int m7795getSearcheUduSuo() {
            return ImeAction.Search;
        }

        public final int m7796getSendeUduSuo() {
            return ImeAction.Send;
        }

        public final int m7794getPreviouseUduSuo() {
            return ImeAction.Previous;
        }

        public final int m7792getNexteUduSuo() {
            return ImeAction.Next;
        }

        public final int m7790getDoneeUduSuo() {
            return ImeAction.Done;
        }
    }
}

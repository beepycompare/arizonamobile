package kotlin;

import androidx.media3.extractor.text.ttml.TtmlNode;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.UIntRange;
import kotlin.ranges.URangesKt;
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\n\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\b\u0087@\u0018\u0000 |2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001|B\u0019\bA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0002\b\u0006\u001a\u0002\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0000H\u0097\u008a\u0004b\u0002\b\u000fb\u0002\b\u0006¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0010H\u0087\u008a\u0004b\u0002\b\u000fb\u0002\b\u0006¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0013H\u0087\u008a\u0004b\u0002\b\u000fb\u0002\b\u0006¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0016H\u0087\u008a\u0004b\u0002\b\u000fb\u0002\b\u0006¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u0019\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u0000H\u0087\u008a\u0004b\u0002\b\u000fb\u0002\b\u0006¢\u0006\u0004\b\u001a\u0010\u000eJ!\u0010\u0019\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u0010H\u0087\u008a\u0004b\u0002\b\u000fb\u0002\b\u0006¢\u0006\u0004\b\u001b\u0010\u0012J!\u0010\u0019\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u0013H\u0087\u008a\u0004b\u0002\b\u000fb\u0002\b\u0006¢\u0006\u0004\b\u001c\u0010\u0015J!\u0010\u0019\u001a\u00020\u00162\u0006\u0010\f\u001a\u00020\u0016H\u0087\u008a\u0004b\u0002\b\u000fb\u0002\b\u0006¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010\u001f\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u0000H\u0087\u008a\u0004b\u0002\b\u000fb\u0002\b\u0006¢\u0006\u0004\b \u0010\u000eJ!\u0010\u001f\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u0010H\u0087\u008a\u0004b\u0002\b\u000fb\u0002\b\u0006¢\u0006\u0004\b!\u0010\u0012J!\u0010\u001f\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u0013H\u0087\u008a\u0004b\u0002\b\u000fb\u0002\b\u0006¢\u0006\u0004\b\"\u0010\u0015J!\u0010\u001f\u001a\u00020\u00162\u0006\u0010\f\u001a\u00020\u0016H\u0087\u008a\u0004b\u0002\b\u000fb\u0002\b\u0006¢\u0006\u0004\b#\u0010\u001eJ!\u0010$\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u0000H\u0087\u008a\u0004b\u0002\b\u000fb\u0002\b\u0006¢\u0006\u0004\b%\u0010\u000eJ!\u0010$\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u0010H\u0087\u008a\u0004b\u0002\b\u000fb\u0002\b\u0006¢\u0006\u0004\b&\u0010\u0012J!\u0010$\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u0013H\u0087\u008a\u0004b\u0002\b\u000fb\u0002\b\u0006¢\u0006\u0004\b'\u0010\u0015J!\u0010$\u001a\u00020\u00162\u0006\u0010\f\u001a\u00020\u0016H\u0087\u008a\u0004b\u0002\b\u000fb\u0002\b\u0006¢\u0006\u0004\b(\u0010\u001eJ!\u0010)\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u0000H\u0087\u008a\u0004b\u0002\b\u000fb\u0002\b\u0006¢\u0006\u0004\b*\u0010\u000eJ!\u0010)\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u0010H\u0087\u008a\u0004b\u0002\b\u000fb\u0002\b\u0006¢\u0006\u0004\b+\u0010\u0012J!\u0010)\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u0013H\u0087\u008a\u0004b\u0002\b\u000fb\u0002\b\u0006¢\u0006\u0004\b,\u0010\u0015J!\u0010)\u001a\u00020\u00162\u0006\u0010\f\u001a\u00020\u0016H\u0087\u008a\u0004b\u0002\b\u000fb\u0002\b\u0006¢\u0006\u0004\b-\u0010\u001eJ!\u0010.\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u0000H\u0087\u008a\u0004b\u0002\b\u000fb\u0002\b\u0006¢\u0006\u0004\b/\u0010\u000eJ!\u0010.\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u0010H\u0087\u008a\u0004b\u0002\b\u000fb\u0002\b\u0006¢\u0006\u0004\b0\u0010\u0012J!\u0010.\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u0013H\u0087\u008a\u0004b\u0002\b\u000fb\u0002\b\u0006¢\u0006\u0004\b1\u0010\u0015J!\u0010.\u001a\u00020\u00162\u0006\u0010\f\u001a\u00020\u0016H\u0087\u008a\u0004b\u0002\b\u000fb\u0002\b\u0006¢\u0006\u0004\b2\u0010\u001eJ!\u00103\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u0000H\u0087\u0088\u0004b\u0002\b\u000fb\u0002\b\u0006¢\u0006\u0004\b4\u0010\u000eJ!\u00103\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u0010H\u0087\u0088\u0004b\u0002\b\u000fb\u0002\b\u0006¢\u0006\u0004\b5\u0010\u0012J!\u00103\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u0013H\u0087\u0088\u0004b\u0002\b\u000fb\u0002\b\u0006¢\u0006\u0004\b6\u0010\u0015J!\u00103\u001a\u00020\u00162\u0006\u0010\f\u001a\u00020\u0016H\u0087\u0088\u0004b\u0002\b\u000fb\u0002\b\u0006¢\u0006\u0004\b7\u0010\u001eJ!\u00108\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u0000H\u0087\u0088\u0004b\u0002\b\u000fb\u0002\b\u0006¢\u0006\u0004\b9\u0010:J!\u00108\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u0010H\u0087\u0088\u0004b\u0002\b\u000fb\u0002\b\u0006¢\u0006\u0004\b;\u0010<J!\u00108\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u0013H\u0087\u0088\u0004b\u0002\b\u000fb\u0002\b\u0006¢\u0006\u0004\b=\u0010\u0015J!\u00108\u001a\u00020\u00162\u0006\u0010\f\u001a\u00020\u0016H\u0087\u0088\u0004b\u0002\b\u000fb\u0002\b\u0006¢\u0006\u0004\b>\u0010\u001eJ\u0015\u0010?\u001a\u00020\u0000H\u0087\u008a\u0004b\u0002\b\u000f¢\u0006\u0004\b@\u0010\u0005J\u0015\u0010A\u001a\u00020\u0000H\u0087\u008a\u0004b\u0002\b\u000f¢\u0006\u0004\bB\u0010\u0005J\u001d\u0010C\u001a\u00020D2\u0006\u0010\f\u001a\u00020\u0000H\u0087\u008a\u0004b\u0002\b\u000f¢\u0006\u0004\bE\u0010FJ=\u0010G\u001a\u00020D2\u0006\u0010\f\u001a\u00020\u0000H\u0087\u008a\u0004b\f\bI\u0012\b\bJ\u0012\u0004\b\b(Kb\u0010\bL\u0012\f\bM\u0012\b\b\fJ\u0004\b\t0Nb\u0002\b\u000f¢\u0006\u0004\bH\u0010FJ!\u0010O\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u0000H\u0087\u008c\u0004b\u0002\b\u000fb\u0002\b\u0006¢\u0006\u0004\bP\u0010:J!\u0010Q\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u0000H\u0087\u008c\u0004b\u0002\b\u000fb\u0002\b\u0006¢\u0006\u0004\bR\u0010:J!\u0010S\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u0000H\u0087\u008c\u0004b\u0002\b\u000fb\u0002\b\u0006¢\u0006\u0004\bT\u0010:J\u0019\u0010U\u001a\u00020\u0000H\u0087\u0088\u0004b\u0002\b\u000fb\u0002\b\u0006¢\u0006\u0004\bV\u0010\u0005J\u0019\u0010W\u001a\u00020\u0003H\u0087\u0088\u0004b\u0002\b\u000fb\u0002\b\u0006¢\u0006\u0004\bX\u0010\u0005J\u0019\u0010Y\u001a\u00020ZH\u0087\u0088\u0004b\u0002\b\u000fb\u0002\b\u0006¢\u0006\u0004\b[\u0010\\J\u0019\u0010]\u001a\u00020\u000bH\u0087\u0088\u0004b\u0002\b\u000fb\u0002\b\u0006¢\u0006\u0004\b^\u0010_J\u0019\u0010`\u001a\u00020aH\u0087\u0088\u0004b\u0002\b\u000fb\u0002\b\u0006¢\u0006\u0004\bb\u0010cJ\u0019\u0010d\u001a\u00020\u0000H\u0087\u0088\u0004b\u0002\b\u000fb\u0002\b\u0006¢\u0006\u0004\be\u0010\u0005J\u0019\u0010f\u001a\u00020\u0010H\u0087\u0088\u0004b\u0002\b\u000fb\u0002\b\u0006¢\u0006\u0004\bg\u0010\\J\u0019\u0010h\u001a\u00020\u0013H\u0087\u0088\u0004b\u0002\b\u000fb\u0002\b\u0006¢\u0006\u0004\bi\u0010_J\u0019\u0010j\u001a\u00020\u0016H\u0087\u0088\u0004b\u0002\b\u000fb\u0002\b\u0006¢\u0006\u0004\bk\u0010cJ\u0019\u0010l\u001a\u00020mH\u0087\u0088\u0004b\u0002\b\u000fb\u0002\b\u0006¢\u0006\u0004\bn\u0010oJ\u0019\u0010p\u001a\u00020qH\u0087\u0088\u0004b\u0002\b\u000fb\u0002\b\u0006¢\u0006\u0004\br\u0010sJ\u0015\u0010t\u001a\u00020uH\u0097\u0080\u0004b\u0002\b\u0006¢\u0006\u0004\bv\u0010wJ\u0014\u0010x\u001a\u00020y2\b\u0010\f\u001a\u0004\u0018\u00010zHÖ\u0083\u0004J\n\u0010{\u001a\u00020\u000bHÖ\u0081\u0004R\u001b\u0010\u0002\u001a\u00020\u00038\u0000X\u0081\u0084\br\u0002\b\u0007¢\u0006\b\n\u0000\u0012\u0004\b\b\u0010\t\u0088\u0001\u0002\u0092\u0001\u00020\u0003Ê\u0001\f\bI\u0012\b\bJ\u0012\u0004\b\b(~Ê\u0001\u0002\b\u007f¨\u0006}"}, d2 = {"Lkotlin/UByte;", "", "data", "", "constructor-impl", "(B)B", "Lkotlin/internal/IntrinsicConstEvaluation;", "Lkotlin/PublishedApi;", "getData$annotations", "()V", "compareTo", "", "other", "compareTo-7apg3OU", "(BB)I", "Lkotlin/internal/InlineOnly;", "Lkotlin/UShort;", "compareTo-xj2QHRw", "(BS)I", "Lkotlin/UInt;", "compareTo-WZ4Q5Ns", "(BI)I", "Lkotlin/ULong;", "compareTo-VKZWuLQ", "(BJ)I", "plus", "plus-7apg3OU", "plus-xj2QHRw", "plus-WZ4Q5Ns", "plus-VKZWuLQ", "(BJ)J", "minus", "minus-7apg3OU", "minus-xj2QHRw", "minus-WZ4Q5Ns", "minus-VKZWuLQ", "times", "times-7apg3OU", "times-xj2QHRw", "times-WZ4Q5Ns", "times-VKZWuLQ", TtmlNode.TAG_DIV, "div-7apg3OU", "div-xj2QHRw", "div-WZ4Q5Ns", "div-VKZWuLQ", "rem", "rem-7apg3OU", "rem-xj2QHRw", "rem-WZ4Q5Ns", "rem-VKZWuLQ", "floorDiv", "floorDiv-7apg3OU", "floorDiv-xj2QHRw", "floorDiv-WZ4Q5Ns", "floorDiv-VKZWuLQ", "mod", "mod-7apg3OU", "(BB)B", "mod-xj2QHRw", "(BS)S", "mod-WZ4Q5Ns", "mod-VKZWuLQ", "inc", "inc-w2LRezQ", "dec", "dec-w2LRezQ", "rangeTo", "Lkotlin/ranges/UIntRange;", "rangeTo-7apg3OU", "(BB)Lkotlin/ranges/UIntRange;", "rangeUntil", "rangeUntil-7apg3OU", "Lkotlin/SinceKotlin;", "version", "1.9", "Lkotlin/WasExperimental;", "markerClass", "Lkotlin/ExperimentalStdlibApi;", "and", "and-7apg3OU", "or", "or-7apg3OU", "xor", "xor-7apg3OU", "inv", "inv-w2LRezQ", "toByte", "toByte-impl", "toShort", "", "toShort-impl", "(B)S", "toInt", "toInt-impl", "(B)I", "toLong", "", "toLong-impl", "(B)J", "toUByte", "toUByte-w2LRezQ", "toUShort", "toUShort-Mh2AYeg", "toUInt", "toUInt-pVg5ArA", "toULong", "toULong-s-VKNKU", "toFloat", "", "toFloat-impl", "(B)F", "toDouble", "", "toDouble-impl", "(B)D", "toString", "", "toString-impl", "(B)Ljava/lang/String;", "equals", "", "", "hashCode", "Companion", "kotlin-stdlib", "1.5", "Lkotlin/jvm/JvmInline;"}, k = 1, mv = {2, 4, 0}, xi = 48)
@JvmInline
public final class UByte implements Comparable<UByte> {
    public static final Companion Companion = new Companion(null);
    public static final byte MAX_VALUE = -1;
    public static final byte MIN_VALUE = 0;
    public static final int SIZE_BITS = 8;
    public static final int SIZE_BYTES = 1;
    private final byte data;

    public static final UByte m9987boximpl(byte b) {
        return new UByte(b);
    }

    public static byte m9993constructorimpl(byte b) {
        return b;
    }

    public static boolean m9999equalsimpl(byte b, Object obj) {
        return (obj instanceof UByte) && b == ((UByte) obj).m10043unboximpl();
    }

    public static final boolean m10000equalsimpl0(byte b, byte b2) {
        return b == b2;
    }

    public static void getData$annotations() {
    }

    public static int m10005hashCodeimpl(byte b) {
        return Byte.hashCode(b);
    }

    private static final byte m10031toByteimpl(byte b) {
        return b;
    }

    private static final int m10034toIntimpl(byte b) {
        return b & 255;
    }

    private static final long m10035toLongimpl(byte b) {
        return b & 255;
    }

    private static final short m10036toShortimpl(byte b) {
        return (short) (b & 255);
    }

    private static final byte m10038toUBytew2LRezQ(byte b) {
        return b;
    }

    public boolean equals(Object obj) {
        return m9999equalsimpl(this.data, obj);
    }

    public int hashCode() {
        return m10005hashCodeimpl(this.data);
    }

    public final byte m10043unboximpl() {
        return this.data;
    }

    @Override
    public int compareTo(UByte uByte) {
        return Intrinsics.compare(m10043unboximpl() & 255, uByte.m10043unboximpl() & 255);
    }

    private UByte(byte b) {
        this.data = b;
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\bB¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005X\u0086Ô\b¢\u0006\u0004\n\u0002\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0005X\u0086Ô\b¢\u0006\u0004\n\u0002\u0010\u0006R\u000f\u0010\b\u001a\u00020\tX\u0086Ô\b¢\u0006\u0002\n\u0000R\u000f\u0010\n\u001a\u00020\tX\u0086Ô\b¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lkotlin/UByte$Companion;", "", "<init>", "()V", "MIN_VALUE", "Lkotlin/UByte;", "B", "MAX_VALUE", "SIZE_BYTES", "", "SIZE_BITS", "kotlin-stdlib"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    private int m9988compareTo7apg3OU(byte b) {
        return Intrinsics.compare(m10043unboximpl() & 255, b & 255);
    }

    private static int m9989compareTo7apg3OU(byte b, byte b2) {
        return Intrinsics.compare(b & 255, b2 & 255);
    }

    private static final int m9992compareToxj2QHRw(byte b, short s) {
        return Intrinsics.compare(b & 255, s & UShort.MAX_VALUE);
    }

    private static final int m9991compareToWZ4Q5Ns(byte b, int i) {
        int compare;
        compare = Integer.compare(UInt.m10076constructorimpl(b & 255) ^ Integer.MIN_VALUE, i ^ Integer.MIN_VALUE);
        return compare;
    }

    private static final int m9990compareToVKZWuLQ(byte b, long j) {
        int compare;
        compare = Long.compare(ULong.m10155constructorimpl(b & 255) ^ Long.MIN_VALUE, j ^ Long.MIN_VALUE);
        return compare;
    }

    private static final int m10017plus7apg3OU(byte b, byte b2) {
        return UInt.m10076constructorimpl(UInt.m10076constructorimpl(b & 255) + UInt.m10076constructorimpl(b2 & 255));
    }

    private static final int m10020plusxj2QHRw(byte b, short s) {
        return UInt.m10076constructorimpl(UInt.m10076constructorimpl(b & 255) + UInt.m10076constructorimpl(s & UShort.MAX_VALUE));
    }

    private static final int m10019plusWZ4Q5Ns(byte b, int i) {
        return UInt.m10076constructorimpl(UInt.m10076constructorimpl(b & 255) + i);
    }

    private static final long m10018plusVKZWuLQ(byte b, long j) {
        return ULong.m10155constructorimpl(ULong.m10155constructorimpl(b & 255) + j);
    }

    private static final int m10008minus7apg3OU(byte b, byte b2) {
        return UInt.m10076constructorimpl(UInt.m10076constructorimpl(b & 255) - UInt.m10076constructorimpl(b2 & 255));
    }

    private static final int m10011minusxj2QHRw(byte b, short s) {
        return UInt.m10076constructorimpl(UInt.m10076constructorimpl(b & 255) - UInt.m10076constructorimpl(s & UShort.MAX_VALUE));
    }

    private static final int m10010minusWZ4Q5Ns(byte b, int i) {
        return UInt.m10076constructorimpl(UInt.m10076constructorimpl(b & 255) - i);
    }

    private static final long m10009minusVKZWuLQ(byte b, long j) {
        return ULong.m10155constructorimpl(ULong.m10155constructorimpl(b & 255) - j);
    }

    private static final int m10027times7apg3OU(byte b, byte b2) {
        return UInt.m10076constructorimpl(UInt.m10076constructorimpl(b & 255) * UInt.m10076constructorimpl(b2 & 255));
    }

    private static final int m10030timesxj2QHRw(byte b, short s) {
        return UInt.m10076constructorimpl(UInt.m10076constructorimpl(b & 255) * UInt.m10076constructorimpl(s & UShort.MAX_VALUE));
    }

    private static final int m10029timesWZ4Q5Ns(byte b, int i) {
        return UInt.m10076constructorimpl(UInt.m10076constructorimpl(b & 255) * i);
    }

    private static final long m10028timesVKZWuLQ(byte b, long j) {
        return ULong.m10155constructorimpl(ULong.m10155constructorimpl(b & 255) * j);
    }

    private static final int m9995div7apg3OU(byte b, byte b2) {
        return UByte$$ExternalSyntheticBackportN.m(UInt.m10076constructorimpl(b & 255), UInt.m10076constructorimpl(b2 & 255));
    }

    private static final int m9998divxj2QHRw(byte b, short s) {
        return UByte$$ExternalSyntheticBackportN.m(UInt.m10076constructorimpl(b & 255), UInt.m10076constructorimpl(s & UShort.MAX_VALUE));
    }

    private static final int m9997divWZ4Q5Ns(byte b, int i) {
        return UByte$$ExternalSyntheticBackportN.m(UInt.m10076constructorimpl(b & 255), i);
    }

    private static final long m9996divVKZWuLQ(byte b, long j) {
        return UByte$$ExternalSyntheticBackportN.mNm(ULong.m10155constructorimpl(b & 255), j);
    }

    private static final int m10023rem7apg3OU(byte b, byte b2) {
        return UByte$$ExternalSyntheticBackportN.m$1(UInt.m10076constructorimpl(b & 255), UInt.m10076constructorimpl(b2 & 255));
    }

    private static final int m10026remxj2QHRw(byte b, short s) {
        return UByte$$ExternalSyntheticBackportN.m$1(UInt.m10076constructorimpl(b & 255), UInt.m10076constructorimpl(s & UShort.MAX_VALUE));
    }

    private static final int m10025remWZ4Q5Ns(byte b, int i) {
        return UByte$$ExternalSyntheticBackportN.m$1(UInt.m10076constructorimpl(b & 255), i);
    }

    private static final long m10024remVKZWuLQ(byte b, long j) {
        return UByte$$ExternalSyntheticBackportN.m$1(ULong.m10155constructorimpl(b & 255), j);
    }

    private static final int m10001floorDiv7apg3OU(byte b, byte b2) {
        return UByte$$ExternalSyntheticBackportN.m(UInt.m10076constructorimpl(b & 255), UInt.m10076constructorimpl(b2 & 255));
    }

    private static final int m10004floorDivxj2QHRw(byte b, short s) {
        return UByte$$ExternalSyntheticBackportN.m(UInt.m10076constructorimpl(b & 255), UInt.m10076constructorimpl(s & UShort.MAX_VALUE));
    }

    private static final int m10003floorDivWZ4Q5Ns(byte b, int i) {
        return UByte$$ExternalSyntheticBackportN.m(UInt.m10076constructorimpl(b & 255), i);
    }

    private static final long m10002floorDivVKZWuLQ(byte b, long j) {
        return UByte$$ExternalSyntheticBackportN.mNm(ULong.m10155constructorimpl(b & 255), j);
    }

    private static final byte m10012mod7apg3OU(byte b, byte b2) {
        return m9993constructorimpl((byte) UByte$$ExternalSyntheticBackportN.m$1(UInt.m10076constructorimpl(b & 255), UInt.m10076constructorimpl(b2 & 255)));
    }

    private static final short m10015modxj2QHRw(byte b, short s) {
        return UShort.m10262constructorimpl((short) UByte$$ExternalSyntheticBackportN.m$1(UInt.m10076constructorimpl(b & 255), UInt.m10076constructorimpl(s & UShort.MAX_VALUE)));
    }

    private static final int m10014modWZ4Q5Ns(byte b, int i) {
        return UByte$$ExternalSyntheticBackportN.m$1(UInt.m10076constructorimpl(b & 255), i);
    }

    private static final long m10013modVKZWuLQ(byte b, long j) {
        return UByte$$ExternalSyntheticBackportN.m$1(ULong.m10155constructorimpl(b & 255), j);
    }

    private static final byte m10006incw2LRezQ(byte b) {
        return m9993constructorimpl((byte) (b + 1));
    }

    private static final byte m9994decw2LRezQ(byte b) {
        return m9993constructorimpl((byte) (b - 1));
    }

    private static final UIntRange m10021rangeTo7apg3OU(byte b, byte b2) {
        return new UIntRange(UInt.m10076constructorimpl(b & 255), UInt.m10076constructorimpl(b2 & 255), null);
    }

    private static final UIntRange m10022rangeUntil7apg3OU(byte b, byte b2) {
        return URangesKt.m11284untilJ1ME1BU(UInt.m10076constructorimpl(b & 255), UInt.m10076constructorimpl(b2 & 255));
    }

    private static final byte m9986and7apg3OU(byte b, byte b2) {
        return m9993constructorimpl((byte) (b & b2));
    }

    private static final byte m10016or7apg3OU(byte b, byte b2) {
        return m9993constructorimpl((byte) (b | b2));
    }

    private static final byte m10042xor7apg3OU(byte b, byte b2) {
        return m9993constructorimpl((byte) (b ^ b2));
    }

    private static final byte m10007invw2LRezQ(byte b) {
        return m9993constructorimpl((byte) (~b));
    }

    private static final short m10041toUShortMh2AYeg(byte b) {
        return UShort.m10262constructorimpl((short) (b & 255));
    }

    private static final int m10039toUIntpVg5ArA(byte b) {
        return UInt.m10076constructorimpl(b & 255);
    }

    private static final long m10040toULongsVKNKU(byte b) {
        return ULong.m10155constructorimpl(b & 255);
    }

    private static final float m10033toFloatimpl(byte b) {
        return (float) UnsignedKt.uintToDouble(b & 255);
    }

    private static final double m10032toDoubleimpl(byte b) {
        return UnsignedKt.uintToDouble(b & 255);
    }

    public static String m10037toStringimpl(byte b) {
        return String.valueOf(b & 255);
    }

    public String toString() {
        return m10037toStringimpl(this.data);
    }
}

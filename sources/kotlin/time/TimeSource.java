package kotlin.time;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.ComparableTimeMark;
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\bg\u0018\u0000 \u00062\u00020\u0001:\u0003\u0004\u0005\u0006J\n\u0010\u0002\u001a\u00020\u0003H¦\u0080\u0004Ê\u0001\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\nÊ\u0001\u0010\b\u000b\u0012\f\b\f\u0012\b\b\fJ\u0004\b\t0\r¨\u0006\u0007"}, d2 = {"Lkotlin/time/TimeSource;", "", "markNow", "Lkotlin/time/TimeMark;", "WithComparableMarks", "Monotonic", "Companion", "kotlin-stdlib", "Lkotlin/SinceKotlin;", "version", "1.9", "Lkotlin/WasExperimental;", "markerClass", "Lkotlin/time/ExperimentalTime;"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface TimeSource {
    public static final Companion Companion = Companion.$$INSTANCE;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\bg\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u00020\u0003H¦\u0080\u0004Ê\u0001\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007Ê\u0001\u0010\b\b\u0012\f\b\t\u0012\b\b\fJ\u0004\b\t0\n¨\u0006\u0004"}, d2 = {"Lkotlin/time/TimeSource$WithComparableMarks;", "Lkotlin/time/TimeSource;", "markNow", "Lkotlin/time/ComparableTimeMark;", "kotlin-stdlib", "Lkotlin/SinceKotlin;", "version", "1.9", "Lkotlin/WasExperimental;", "markerClass", "Lkotlin/time/ExperimentalTime;"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public interface WithComparableMarks extends TimeSource {
        @Override
        ComparableTimeMark markNow();
    }

    TimeMark markNow();

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\nB\t\bB¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0004\u001a\u00020\u0005H\u0096\u0080\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\n\u0010\b\u001a\u00020\tH\u0096\u0080\u0004¨\u0006\u000b"}, d2 = {"Lkotlin/time/TimeSource$Monotonic;", "Lkotlin/time/TimeSource$WithComparableMarks;", "<init>", "()V", "markNow", "Lkotlin/time/TimeSource$Monotonic$ValueTimeMark;", "markNow-z9LOYto", "()J", "toString", "", "ValueTimeMark", "kotlin-stdlib"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Monotonic implements WithComparableMarks {
        public static final Monotonic INSTANCE = new Monotonic();

        private Monotonic() {
        }

        @Override
        public ComparableTimeMark markNow() {
            return ValueTimeMark.m11470boximpl(m11469markNowz9LOYto());
        }

        @Override
        public TimeMark markNow() {
            return ValueTimeMark.m11470boximpl(m11469markNowz9LOYto());
        }

        public long m11469markNowz9LOYto() {
            return MonotonicTimeSource.INSTANCE.m11464markNowz9LOYto();
        }

        public String toString() {
            return MonotonicTimeSource.INSTANCE.toString();
        }

        @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b\u0087@\u0018\u00002\u00020\u0001B\u0015\b@\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\b\u001a\u00020\tH\u0096\u0080\u0004¢\u0006\u0004\b\n\u0010\u0006J\u0019\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\tH\u0096\u0082\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u000f\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\tH\u0096\u0082\u0004¢\u0006\u0004\b\u0010\u0010\u000eJ\u0011\u0010\u0011\u001a\u00020\u0012H\u0096\u0080\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u0011\u0010\u0015\u001a\u00020\u0012H\u0096\u0080\u0004¢\u0006\u0004\b\u0016\u0010\u0014J\u0019\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0001H\u0096\u0082\u0004¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0000H\u0086\u0082\u0004¢\u0006\u0004\b\u001a\u0010\u000eJ\u0019\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u0000H\u0086\u0082\u0004¢\u0006\u0004\b\u001d\u0010\u001eJ\u0014\u0010\u001f\u001a\u00020\u00122\b\u0010\u0017\u001a\u0004\u0018\u00010 HÖ\u0083\u0004J\n\u0010!\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\"\u001a\u00020#HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004X\u0080\u0084\b¢\u0006\u0004\n\u0002\u0010\u0007\u0088\u0001\u0002\u0092\u0001\u00060\u0003j\u0002`\u0004Ê\u0001\f\b%\u0012\b\b&\u0012\u0004\b\b('Ê\u0001\u0010\b(\u0012\f\b)\u0012\b\b\fJ\u0004\b\t0*Ê\u0001\u0002\b+¨\u0006$"}, d2 = {"Lkotlin/time/TimeSource$Monotonic$ValueTimeMark;", "Lkotlin/time/ComparableTimeMark;", "reading", "", "Lkotlin/time/ValueTimeMarkReading;", "constructor-impl", "(J)J", "J", "elapsedNow", "Lkotlin/time/Duration;", "elapsedNow-UwyO8pc", "plus", TypedValues.TransitionType.S_DURATION, "plus-LRDsOJo", "(JJ)J", "minus", "minus-LRDsOJo", "hasPassedNow", "", "hasPassedNow-impl", "(J)Z", "hasNotPassedNow", "hasNotPassedNow-impl", "other", "minus-UwyO8pc", "(JLkotlin/time/ComparableTimeMark;)J", "minus-6eNON_k", "compareTo", "", "compareTo-6eNON_k", "(JJ)I", "equals", "", "hashCode", "toString", "", "kotlin-stdlib", "Lkotlin/SinceKotlin;", "version", "1.9", "Lkotlin/WasExperimental;", "markerClass", "Lkotlin/time/ExperimentalTime;", "Lkotlin/jvm/JvmInline;"}, k = 1, mv = {2, 4, 0}, xi = 48)
        @JvmInline
        public static final class ValueTimeMark implements ComparableTimeMark {
            private final long reading;

            public static final ValueTimeMark m11470boximpl(long j) {
                return new ValueTimeMark(j);
            }

            public static long m11473constructorimpl(long j) {
                return j;
            }

            public static boolean m11475equalsimpl(long j, Object obj) {
                return (obj instanceof ValueTimeMark) && j == ((ValueTimeMark) obj).m11487unboximpl();
            }

            public static final boolean m11476equalsimpl0(long j, long j2) {
                return j == j2;
            }

            public static int m11479hashCodeimpl(long j) {
                return Long.hashCode(j);
            }

            public static String m11484toStringimpl(long j) {
                return "ValueTimeMark(reading=" + j + ')';
            }

            @Override
            public boolean equals(Object obj) {
                return m11475equalsimpl(this.reading, obj);
            }

            @Override
            public int hashCode() {
                return m11479hashCodeimpl(this.reading);
            }

            public String toString() {
                return m11484toStringimpl(this.reading);
            }

            public final long m11487unboximpl() {
                return this.reading;
            }

            public static int m11472compareToimpl(long j, ComparableTimeMark other) {
                Intrinsics.checkNotNullParameter(other, "other");
                return m11470boximpl(j).compareTo(other);
            }

            @Override
            public int compareTo(ComparableTimeMark comparableTimeMark) {
                return ComparableTimeMark.DefaultImpls.compareTo(this, comparableTimeMark);
            }

            @Override
            public ComparableTimeMark mo11341minusLRDsOJo(long j) {
                return m11470boximpl(m11485minusLRDsOJo(j));
            }

            @Override
            public TimeMark mo11341minusLRDsOJo(long j) {
                return m11470boximpl(m11485minusLRDsOJo(j));
            }

            @Override
            public ComparableTimeMark mo11343plusLRDsOJo(long j) {
                return m11470boximpl(m11486plusLRDsOJo(j));
            }

            @Override
            public TimeMark mo11343plusLRDsOJo(long j) {
                return m11470boximpl(m11486plusLRDsOJo(j));
            }

            private ValueTimeMark(long j) {
                this.reading = j;
            }

            public static long m11474elapsedNowUwyO8pc(long j) {
                return MonotonicTimeSource.INSTANCE.m11463elapsedFrom6eNON_k(j);
            }

            @Override
            public long mo11340elapsedNowUwyO8pc() {
                return m11474elapsedNowUwyO8pc(this.reading);
            }

            public static long m11483plusLRDsOJo(long j, long j2) {
                return MonotonicTimeSource.INSTANCE.m11461adjustReading6QKq23U(j, j2);
            }

            public long m11486plusLRDsOJo(long j) {
                return m11483plusLRDsOJo(this.reading, j);
            }

            public static long m11481minusLRDsOJo(long j, long j2) {
                return MonotonicTimeSource.INSTANCE.m11461adjustReading6QKq23U(j, Duration.m11396unaryMinusUwyO8pc(j2));
            }

            public long m11485minusLRDsOJo(long j) {
                return m11481minusLRDsOJo(this.reading, j);
            }

            public static boolean m11478hasPassedNowimpl(long j) {
                return !Duration.m11378isNegativeimpl(m11474elapsedNowUwyO8pc(j));
            }

            @Override
            public boolean hasPassedNow() {
                return m11478hasPassedNowimpl(this.reading);
            }

            public static boolean m11477hasNotPassedNowimpl(long j) {
                return Duration.m11378isNegativeimpl(m11474elapsedNowUwyO8pc(j));
            }

            @Override
            public boolean hasNotPassedNow() {
                return m11477hasNotPassedNowimpl(this.reading);
            }

            @Override
            public long mo11342minusUwyO8pc(ComparableTimeMark other) {
                Intrinsics.checkNotNullParameter(other, "other");
                return m11482minusUwyO8pc(this.reading, other);
            }

            public static long m11482minusUwyO8pc(long j, ComparableTimeMark other) {
                Intrinsics.checkNotNullParameter(other, "other");
                if (!(other instanceof ValueTimeMark)) {
                    throw new IllegalArgumentException("Subtracting or comparing time marks from different time sources is not possible: " + ((Object) m11484toStringimpl(j)) + " and " + other);
                }
                return m11480minus6eNON_k(j, ((ValueTimeMark) other).m11487unboximpl());
            }

            public static final long m11480minus6eNON_k(long j, long j2) {
                return MonotonicTimeSource.INSTANCE.m11462differenceBetweenfRLX17w(j, j2);
            }

            public static final int m11471compareTo6eNON_k(long j, long j2) {
                return Duration.m11351compareToLRDsOJo(m11480minus6eNON_k(j, j2), Duration.Companion.m11447getZEROUwyO8pc());
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\bB¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lkotlin/time/TimeSource$Companion;", "", "<init>", "()V", "kotlin-stdlib"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        static final Companion $$INSTANCE = new Companion();

        private Companion() {
        }
    }
}

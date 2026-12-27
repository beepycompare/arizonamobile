package kotlinx.datetime;

import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.Collection;
import java.util.Iterator;
import java.util.function.Predicate;
import kotlin.Metadata;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.ranges.LongProgression;
import kotlinx.datetime.DateTimeUnit;
import kotlinx.datetime.internal.MathKt;
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010(\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0016\u0018\u0000 %2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001%B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006B!\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0005\u0010\u000bJ\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u0014H\u0096\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\u0016\u0010\u001d\u001a\u00020\u00162\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0016J\u0011\u0010\u001f\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u0002H\u0096\u0002J\u0013\u0010!\u001a\u00020\u00162\b\u0010\"\u001a\u0004\u0018\u00010#H\u0096\u0002J\b\u0010$\u001a\u00020\u001aH\u0016R\u0014\u0010\u0003\u001a\u00020\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u0002¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u0002¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0019\u001a\u00020\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006&"}, d2 = {"Lkotlinx/datetime/YearMonthProgression;", "", "Lkotlinx/datetime/YearMonth;", "longProgression", "Lkotlin/ranges/LongProgression;", "<init>", "(Lkotlin/ranges/LongProgression;)V", TtmlNode.START, "endInclusive", "step", "", "(Lkotlinx/datetime/YearMonth;Lkotlinx/datetime/YearMonth;J)V", "getLongProgression$kotlinx_datetime", "()Lkotlin/ranges/LongProgression;", "first", "getFirst", "()Lkotlinx/datetime/YearMonth;", "last", "getLast", "iterator", "", "isEmpty", "", "toString", "", "size", "", "getSize", "()I", "containsAll", "elements", "contains", "value", "equals", "other", "", "hashCode", "Companion", "kotlinx-datetime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class YearMonthProgression implements Collection<YearMonth>, KMappedMarker {
    public static final Companion Companion = new Companion(null);
    private final YearMonth first;
    private final YearMonth last;
    private final LongProgression longProgression;

    @Override
    public boolean add(YearMonth yearMonth) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public boolean add2(YearMonth yearMonth) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public boolean addAll(Collection<? extends YearMonth> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public boolean removeAll(Collection<?> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public boolean removeIf(Predicate<? super YearMonth> predicate) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public boolean retainAll(Collection<?> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public Object[] toArray() {
        return CollectionToArray.toArray(this);
    }

    @Override
    public <T> T[] toArray(T[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        return (T[]) CollectionToArray.toArray(this, array);
    }

    @Override
    public final boolean contains(Object obj) {
        if (obj instanceof YearMonth) {
            return contains((YearMonth) obj);
        }
        return false;
    }

    @Override
    public final int size() {
        return getSize();
    }

    public YearMonthProgression(LongProgression longProgression) {
        Intrinsics.checkNotNullParameter(longProgression, "longProgression");
        this.longProgression = longProgression;
        this.first = YearMonthKt.fromProlepticMonth(YearMonth.Companion, longProgression.getFirst());
        this.last = YearMonthKt.fromProlepticMonth(YearMonth.Companion, longProgression.getLast());
    }

    public final LongProgression getLongProgression$kotlinx_datetime() {
        return this.longProgression;
    }

    public YearMonthProgression(YearMonth start, YearMonth endInclusive, long j) {
        this(LongProgression.Companion.fromClosedRange(YearMonthKt.getProlepticMonth(start), YearMonthKt.getProlepticMonth(endInclusive), j));
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(endInclusive, "endInclusive");
    }

    public final YearMonth getFirst() {
        return this.first;
    }

    public final YearMonth getLast() {
        return this.last;
    }

    @Override
    public Iterator<YearMonth> iterator() {
        return new YearMonthProgressionIterator(this.longProgression.iterator());
    }

    @Override
    public boolean isEmpty() {
        return this.longProgression.isEmpty();
    }

    public String toString() {
        int i = (this.longProgression.getStep() > 0L ? 1 : (this.longProgression.getStep() == 0L ? 0 : -1));
        YearMonth yearMonth = this.first;
        return i > 0 ? yearMonth + ".." + this.last + " step " + this.longProgression.getStep() + 'M' : yearMonth + " downTo " + this.last + " step " + this.longProgression.getStep() + 'M';
    }

    public int getSize() {
        return MathKt.getSizeUnsafe(this.longProgression);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean containsAll(java.util.Collection<?> r4) {
        /*
            r3 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            r0 = r4
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            r1 = 1
            if (r0 == 0) goto L12
            return r1
        L12:
            java.util.Iterator r4 = r4.iterator()
        L16:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L2d
            java.lang.Object r0 = r4.next()
            boolean r2 = r0 instanceof kotlinx.datetime.YearMonth
            if (r2 == 0) goto L2b
            boolean r0 = r3.contains(r0)
            if (r0 == 0) goto L2b
            goto L16
        L2b:
            r3 = 0
            return r3
        L2d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.datetime.YearMonthProgression.containsAll(java.util.Collection):boolean");
    }

    public boolean contains(YearMonth value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return MathKt.containsUnsafe(this.longProgression, YearMonthKt.getProlepticMonth(value));
    }

    @Override
    public boolean equals(Object obj) {
        return (obj instanceof YearMonthProgression) && Intrinsics.areEqual(this.longProgression, ((YearMonthProgression) obj).longProgression);
    }

    @Override
    public int hashCode() {
        return this.longProgression.hashCode();
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0000¢\u0006\u0002\b\r¨\u0006\u000e"}, d2 = {"Lkotlinx/datetime/YearMonthProgression$Companion;", "", "<init>", "()V", "fromClosedRange", "Lkotlinx/datetime/YearMonthProgression;", "rangeStart", "Lkotlinx/datetime/YearMonth;", "rangeEnd", "stepValue", "", "stepUnit", "Lkotlinx/datetime/DateTimeUnit$MonthBased;", "fromClosedRange$kotlinx_datetime", "kotlinx-datetime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final YearMonthProgression fromClosedRange$kotlinx_datetime(YearMonth rangeStart, YearMonth rangeEnd, long j, DateTimeUnit.MonthBased stepUnit) {
            Intrinsics.checkNotNullParameter(rangeStart, "rangeStart");
            Intrinsics.checkNotNullParameter(rangeEnd, "rangeEnd");
            Intrinsics.checkNotNullParameter(stepUnit, "stepUnit");
            return new YearMonthProgression(rangeStart, rangeEnd, MathKt.safeMultiplyOrClamp(j, stepUnit.getMonths()));
        }
    }
}

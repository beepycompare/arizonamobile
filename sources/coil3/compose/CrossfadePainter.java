package coil3.compose;

import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.ui.geometry.InlineClassHelperKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.ScaleFactorKt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.RangesKt;
import kotlin.time.Duration;
import kotlin.time.TimeMark;
import kotlin.time.TimeSource;
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\f\u00100\u001a\u000201*\u000202H\u0014J\u0010\u00103\u001a\u00020\u000b2\u0006\u00104\u001a\u00020(H\u0014J\u0012\u00105\u001a\u00020\u000b2\b\u0010)\u001a\u0004\u0018\u00010*H\u0014J#\u00106\u001a\u00020.2\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b7\u00108J\u001e\u00109\u001a\u000201*\u0002022\b\u0010:\u001a\u0004\u0018\u00010\u00012\u0006\u00104\u001a\u00020(H\u0002J\u001f\u0010;\u001a\u00020.2\u0006\u0010<\u001a\u00020.2\u0006\u0010=\u001a\u00020.H\u0002¢\u0006\u0004\b>\u0010?R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0006\u001a\u00020\u0007¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R+\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001c8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010)\u001a\u0004\u0018\u00010*X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\u0010+\u001a\u0004\u0018\u00010\u0001@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u0010R\u0016\u0010-\u001a\u00020.X\u0096\u0004¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b/\u0010\u0014¨\u0006@"}, d2 = {"Lcoil3/compose/CrossfadePainter;", "Landroidx/compose/ui/graphics/painter/Painter;", TtmlNode.START, TtmlNode.END, "contentScale", "Landroidx/compose/ui/layout/ContentScale;", TypedValues.TransitionType.S_DURATION, "Lkotlin/time/Duration;", "timeSource", "Lkotlin/time/TimeSource;", "fadeStart", "", "preferExactIntrinsicSize", "<init>", "(Landroidx/compose/ui/graphics/painter/Painter;Landroidx/compose/ui/graphics/painter/Painter;Landroidx/compose/ui/layout/ContentScale;JLkotlin/time/TimeSource;ZZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getEnd", "()Landroidx/compose/ui/graphics/painter/Painter;", "getContentScale", "()Landroidx/compose/ui/layout/ContentScale;", "getDuration-UwyO8pc", "()J", "J", "getTimeSource", "()Lkotlin/time/TimeSource;", "getFadeStart", "()Z", "getPreferExactIntrinsicSize", "<set-?>", "", "invalidateTick", "getInvalidateTick", "()I", "setInvalidateTick", "(I)V", "invalidateTick$delegate", "Landroidx/compose/runtime/MutableIntState;", "startTime", "Lkotlin/time/TimeMark;", "isDone", "maxAlpha", "", "colorFilter", "Landroidx/compose/ui/graphics/ColorFilter;", "value", "getStart", "intrinsicSize", "Landroidx/compose/ui/geometry/Size;", "getIntrinsicSize-NH-jbRc", "onDraw", "", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "applyAlpha", "alpha", "applyColorFilter", "computeIntrinsicSize", "computeIntrinsicSize-xjbvk4A", "(Landroidx/compose/ui/graphics/painter/Painter;Landroidx/compose/ui/graphics/painter/Painter;)J", "drawPainter", "painter", "computeDrawSize", "srcSize", "dstSize", "computeDrawSize-x8L_9b0", "(JJ)J", "coil-compose-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CrossfadePainter extends Painter {
    public static final int $stable = 0;
    private ColorFilter colorFilter;
    private final ContentScale contentScale;
    private final long duration;
    private final Painter end;
    private final boolean fadeStart;
    private final long intrinsicSize;
    private final MutableIntState invalidateTick$delegate;
    private boolean isDone;
    private float maxAlpha;
    private final boolean preferExactIntrinsicSize;
    private Painter start;
    private TimeMark startTime;
    private final TimeSource timeSource;

    public CrossfadePainter(Painter painter, Painter painter2, ContentScale contentScale, long j, TimeSource timeSource, boolean z, boolean z2, DefaultConstructorMarker defaultConstructorMarker) {
        this(painter, painter2, contentScale, j, timeSource, z, z2);
    }

    public final Painter getEnd() {
        return this.end;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public CrossfadePainter(androidx.compose.ui.graphics.painter.Painter r11, androidx.compose.ui.graphics.painter.Painter r12, androidx.compose.ui.layout.ContentScale r13, long r14, kotlin.time.TimeSource r16, boolean r17, boolean r18, int r19, kotlin.jvm.internal.DefaultConstructorMarker r20) {
        /*
            r10 = this;
            r0 = r19 & 4
            if (r0 == 0) goto La
            androidx.compose.ui.layout.ContentScale$Companion r13 = androidx.compose.ui.layout.ContentScale.Companion
            androidx.compose.ui.layout.ContentScale r13 = r13.getFit()
        La:
            r3 = r13
            r13 = r19 & 8
            if (r13 == 0) goto L1b
            kotlin.time.Duration$Companion r13 = kotlin.time.Duration.Companion
            r13 = 200(0xc8, float:2.8E-43)
            kotlin.time.DurationUnit r0 = kotlin.time.DurationUnit.MILLISECONDS
            long r0 = kotlin.time.DurationKt.toDuration(r13, r0)
            r4 = r0
            goto L1c
        L1b:
            r4 = r14
        L1c:
            r13 = r19 & 16
            if (r13 == 0) goto L26
            kotlin.time.TimeSource$Monotonic r13 = kotlin.time.TimeSource.Monotonic.INSTANCE
            kotlin.time.TimeSource r13 = (kotlin.time.TimeSource) r13
            r6 = r13
            goto L28
        L26:
            r6 = r16
        L28:
            r13 = r19 & 32
            if (r13 == 0) goto L2f
            r13 = 1
            r7 = r13
            goto L31
        L2f:
            r7 = r17
        L31:
            r13 = r19 & 64
            if (r13 == 0) goto L38
            r13 = 0
            r8 = r13
            goto L3a
        L38:
            r8 = r18
        L3a:
            r9 = 0
            r0 = r10
            r1 = r11
            r2 = r12
            r0.<init>(r1, r2, r3, r4, r6, r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: coil3.compose.CrossfadePainter.<init>(androidx.compose.ui.graphics.painter.Painter, androidx.compose.ui.graphics.painter.Painter, androidx.compose.ui.layout.ContentScale, long, kotlin.time.TimeSource, boolean, boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    public final ContentScale getContentScale() {
        return this.contentScale;
    }

    public final long m9216getDurationUwyO8pc() {
        return this.duration;
    }

    public final TimeSource getTimeSource() {
        return this.timeSource;
    }

    public final boolean getFadeStart() {
        return this.fadeStart;
    }

    public final boolean getPreferExactIntrinsicSize() {
        return this.preferExactIntrinsicSize;
    }

    private CrossfadePainter(Painter painter, Painter painter2, ContentScale contentScale, long j, TimeSource timeSource, boolean z, boolean z2) {
        this.end = painter2;
        this.contentScale = contentScale;
        this.duration = j;
        this.timeSource = timeSource;
        this.fadeStart = z;
        this.preferExactIntrinsicSize = z2;
        this.invalidateTick$delegate = SnapshotIntStateKt.mutableIntStateOf(0);
        this.maxAlpha = 1.0f;
        this.start = painter;
        this.intrinsicSize = m9215computeIntrinsicSizexjbvk4A(painter, painter2);
    }

    private final int getInvalidateTick() {
        return this.invalidateTick$delegate.getIntValue();
    }

    private final void setInvalidateTick(int i) {
        this.invalidateTick$delegate.setIntValue(i);
    }

    public final Painter getStart() {
        return this.start;
    }

    @Override
    public long mo6042getIntrinsicSizeNHjbRc() {
        return this.intrinsicSize;
    }

    @Override
    protected void onDraw(DrawScope drawScope) {
        if (this.isDone) {
            drawPainter(drawScope, this.end, this.maxAlpha);
            return;
        }
        TimeMark timeMark = this.startTime;
        if (timeMark == null) {
            timeMark = this.timeSource.markNow();
            this.startTime = timeMark;
        }
        float m11363getInWholeMillisecondsimpl = ((float) Duration.m11363getInWholeMillisecondsimpl(timeMark.mo11340elapsedNowUwyO8pc())) / ((float) Duration.m11363getInWholeMillisecondsimpl(this.duration));
        float coerceIn = RangesKt.coerceIn(m11363getInWholeMillisecondsimpl, 0.0f, 1.0f);
        float f = this.maxAlpha;
        float f2 = coerceIn * f;
        if (this.fadeStart) {
            f -= f2;
        }
        this.isDone = m11363getInWholeMillisecondsimpl >= 1.0f;
        drawPainter(drawScope, this.start, f);
        drawPainter(drawScope, this.end, f2);
        if (this.isDone) {
            this.start = null;
        } else {
            setInvalidateTick(getInvalidateTick() + 1);
        }
    }

    @Override
    protected boolean applyAlpha(float f) {
        this.maxAlpha = f;
        return true;
    }

    @Override
    protected boolean applyColorFilter(ColorFilter colorFilter) {
        this.colorFilter = colorFilter;
        return true;
    }

    private final long m9215computeIntrinsicSizexjbvk4A(Painter painter, Painter painter2) {
        long mo6042getIntrinsicSizeNHjbRc = painter != null ? painter.mo6042getIntrinsicSizeNHjbRc() : Size.Companion.m5181getZeroNHjbRc();
        long mo6042getIntrinsicSizeNHjbRc2 = painter2 != null ? painter2.mo6042getIntrinsicSizeNHjbRc() : Size.Companion.m5181getZeroNHjbRc();
        boolean z = mo6042getIntrinsicSizeNHjbRc != InlineClassHelperKt.UnspecifiedPackedFloats;
        boolean z2 = mo6042getIntrinsicSizeNHjbRc2 != InlineClassHelperKt.UnspecifiedPackedFloats;
        if (z && z2) {
            return Size.m5163constructorimpl((Float.floatToRawIntBits(Math.max(Float.intBitsToFloat((int) (mo6042getIntrinsicSizeNHjbRc & 4294967295L)), Float.intBitsToFloat((int) (mo6042getIntrinsicSizeNHjbRc2 & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(Math.max(Float.intBitsToFloat((int) (mo6042getIntrinsicSizeNHjbRc >> 32)), Float.intBitsToFloat((int) (mo6042getIntrinsicSizeNHjbRc2 >> 32)))) << 32));
        }
        if (this.preferExactIntrinsicSize) {
            if (z) {
                return mo6042getIntrinsicSizeNHjbRc;
            }
            if (z2) {
                return mo6042getIntrinsicSizeNHjbRc2;
            }
        }
        return Size.Companion.m5180getUnspecifiedNHjbRc();
    }

    private final void drawPainter(DrawScope drawScope, Painter painter, float f) {
        if (painter == null || f <= 0.0f) {
            return;
        }
        long mo5922getSizeNHjbRc = drawScope.mo5922getSizeNHjbRc();
        long m9214computeDrawSizex8L_9b0 = m9214computeDrawSizex8L_9b0(painter.mo6042getIntrinsicSizeNHjbRc(), mo5922getSizeNHjbRc);
        if (mo5922getSizeNHjbRc == InlineClassHelperKt.UnspecifiedPackedFloats || Size.m5174isEmptyimpl(mo5922getSizeNHjbRc)) {
            painter.m6048drawx_KDEd0(drawScope, m9214computeDrawSizex8L_9b0, f, this.colorFilter);
            return;
        }
        float intBitsToFloat = (Float.intBitsToFloat((int) (mo5922getSizeNHjbRc >> 32)) - Float.intBitsToFloat((int) (m9214computeDrawSizex8L_9b0 >> 32))) / 2.0f;
        float intBitsToFloat2 = (Float.intBitsToFloat((int) (mo5922getSizeNHjbRc & 4294967295L)) - Float.intBitsToFloat((int) (m9214computeDrawSizex8L_9b0 & 4294967295L))) / 2.0f;
        drawScope.getDrawContext().getTransform().inset(intBitsToFloat, intBitsToFloat2, intBitsToFloat, intBitsToFloat2);
        try {
            painter.m6048drawx_KDEd0(drawScope, m9214computeDrawSizex8L_9b0, f, this.colorFilter);
        } finally {
            float f2 = -intBitsToFloat;
            float f3 = -intBitsToFloat2;
            drawScope.getDrawContext().getTransform().inset(f2, f3, f2, f3);
        }
    }

    private final long m9214computeDrawSizex8L_9b0(long j, long j2) {
        return (j == InlineClassHelperKt.UnspecifiedPackedFloats || Size.m5174isEmptyimpl(j) || j2 == InlineClassHelperKt.UnspecifiedPackedFloats || Size.m5174isEmptyimpl(j2)) ? j2 : ScaleFactorKt.m6949timesUQTWf7w(j, this.contentScale.mo6811computeScaleFactorH7hwNQA(j, j2));
    }
}

package androidx.compose.ui.unit;

import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import kotlin.Metadata;
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bg\u0018\u00002\u00020\u0001J\u0013\u0010\b\u001a\u00020\u0003*\u00020\tH\u0017¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\f\u001a\u00020\r*\u00020\tH\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\b\u001a\u00020\u0003*\u00020\u0010H\u0017¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\f\u001a\u00020\r*\u00020\u0010H\u0017¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\t*\u00020\rH\u0017¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u0010*\u00020\rH\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010\u0015\u001a\u00020\t*\u00020\u0003H\u0017¢\u0006\u0004\b\u0016\u0010\u000bJ\u0013\u0010\u0018\u001a\u00020\u0010*\u00020\u0003H\u0017¢\u0006\u0004\b\u0019\u0010\u001bJ\f\u0010\u001c\u001a\u00020\u001d*\u00020\u001eH\u0017J\u0013\u0010\u001f\u001a\u00020 *\u00020!H\u0017¢\u0006\u0004\b\"\u0010#J\u0013\u0010$\u001a\u00020!*\u00020 H\u0017¢\u0006\u0004\b%\u0010#R\u001a\u0010\u0002\u001a\u00020\u00038&X§\u0004¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006&À\u0006\u0003"}, d2 = {"Landroidx/compose/ui/unit/Density;", "Landroidx/compose/ui/unit/FontScaling;", "density", "", "getDensity$annotations", "()V", "getDensity", "()F", "toPx", "Landroidx/compose/ui/unit/Dp;", "toPx-0680j_4", "(F)F", "roundToPx", "", "roundToPx-0680j_4", "(F)I", "Landroidx/compose/ui/unit/TextUnit;", "toPx--R2X_6o", "(J)F", "roundToPx--R2X_6o", "(J)I", "toDp", "toDp-u2uoSUM", "(I)F", "toSp", "toSp-kPz2Gy4", "(I)J", "(F)J", "toRect", "Landroidx/compose/ui/geometry/Rect;", "Landroidx/compose/ui/unit/DpRect;", "toSize", "Landroidx/compose/ui/geometry/Size;", "Landroidx/compose/ui/unit/DpSize;", "toSize-XkaWNTQ", "(J)J", "toDpSize", "toDpSize-k-rfVVM", "ui-unit"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface Density extends FontScaling {
    float getDensity();

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static void getDensity$annotations() {
        }

        @Deprecated
        public static float m8148toDpGaN1DYA(Density density, long j) {
            return Density.super.mo429toDpGaN1DYA(j);
        }

        @Deprecated
        public static long m8155toSp0xMU5do(Density density, float f) {
            return Density.super.mo436toSp0xMU5do(f);
        }

        @Deprecated
        public static float m8153toPx0680j_4(Density density, float f) {
            return Density.super.mo434toPx0680j_4(f);
        }

        @Deprecated
        public static int m8147roundToPx0680j_4(Density density, float f) {
            return Density.super.mo428roundToPx0680j_4(f);
        }

        @Deprecated
        public static float m8152toPxR2X_6o(Density density, long j) {
            return Density.super.mo433toPxR2X_6o(j);
        }

        @Deprecated
        public static int m8146roundToPxR2X_6o(Density density, long j) {
            return Density.super.mo427roundToPxR2X_6o(j);
        }

        @Deprecated
        public static float m8150toDpu2uoSUM(Density density, int i) {
            return Density.super.mo431toDpu2uoSUM(i);
        }

        @Deprecated
        public static long m8157toSpkPz2Gy4(Density density, int i) {
            return Density.super.mo438toSpkPz2Gy4(i);
        }

        @Deprecated
        public static float m8149toDpu2uoSUM(Density density, float f) {
            return Density.super.mo430toDpu2uoSUM(f);
        }

        @Deprecated
        public static long m8156toSpkPz2Gy4(Density density, float f) {
            return Density.super.mo437toSpkPz2Gy4(f);
        }

        @Deprecated
        public static Rect toRect(Density density, DpRect dpRect) {
            return Density.super.toRect(dpRect);
        }

        @Deprecated
        public static long m8154toSizeXkaWNTQ(Density density, long j) {
            return Density.super.mo435toSizeXkaWNTQ(j);
        }

        @Deprecated
        public static long m8151toDpSizekrfVVM(Density density, long j) {
            return Density.super.mo432toDpSizekrfVVM(j);
        }
    }

    default float mo434toPx0680j_4(float f) {
        return f * getDensity();
    }

    default int mo428roundToPx0680j_4(float f) {
        float mo434toPx0680j_4 = mo434toPx0680j_4(f);
        if (Float.isInfinite(mo434toPx0680j_4)) {
            return Integer.MAX_VALUE;
        }
        return Math.round(mo434toPx0680j_4);
    }

    default float mo433toPxR2X_6o(long j) {
        if (!TextUnitType.m8382equalsimpl0(TextUnit.m8353getTypeUIouoOA(j), TextUnitType.Companion.m8387getSpUIouoOA())) {
            InlineClassHelperKt.throwIllegalStateException("Only Sp can convert to Px");
        }
        return mo434toPx0680j_4(mo429toDpGaN1DYA(j));
    }

    default int mo427roundToPxR2X_6o(long j) {
        return Math.round(mo433toPxR2X_6o(j));
    }

    default float mo431toDpu2uoSUM(int i) {
        return Dp.m8160constructorimpl(i / getDensity());
    }

    default long mo438toSpkPz2Gy4(int i) {
        return mo436toSp0xMU5do(mo431toDpu2uoSUM(i));
    }

    default float mo430toDpu2uoSUM(float f) {
        return Dp.m8160constructorimpl(f / getDensity());
    }

    default long mo437toSpkPz2Gy4(float f) {
        return mo436toSp0xMU5do(mo430toDpu2uoSUM(f));
    }

    default Rect toRect(DpRect dpRect) {
        return new Rect(mo434toPx0680j_4(dpRect.m8243getLeftD9Ej5fM()), mo434toPx0680j_4(dpRect.m8245getTopD9Ej5fM()), mo434toPx0680j_4(dpRect.m8244getRightD9Ej5fM()), mo434toPx0680j_4(dpRect.m8242getBottomD9Ej5fM()));
    }

    default long mo435toSizeXkaWNTQ(long j) {
        if (j != androidx.compose.ui.geometry.InlineClassHelperKt.UnspecifiedPackedFloats) {
            return Size.m5163constructorimpl((Float.floatToRawIntBits(mo434toPx0680j_4(DpSize.m8258getWidthD9Ej5fM(j))) << 32) | (Float.floatToRawIntBits(mo434toPx0680j_4(DpSize.m8256getHeightD9Ej5fM(j))) & 4294967295L));
        }
        return Size.Companion.m5180getUnspecifiedNHjbRc();
    }

    default long mo432toDpSizekrfVVM(long j) {
        if (j != androidx.compose.ui.geometry.InlineClassHelperKt.UnspecifiedPackedFloats) {
            return DpKt.m8182DpSizeYgX7TsA(mo430toDpu2uoSUM(Float.intBitsToFloat((int) (j >> 32))), mo430toDpu2uoSUM(Float.intBitsToFloat((int) (j & 4294967295L))));
        }
        return DpSize.Companion.m8267getUnspecifiedMYxV2XQ();
    }
}

package androidx.compose.ui.graphics;

import androidx.compose.ui.graphics.colorspace.ColorModel;
import androidx.compose.ui.graphics.colorspace.ColorSpace;
import androidx.compose.ui.graphics.colorspace.ColorSpaces;
import androidx.compose.ui.graphics.colorspace.DoubleFunction;
import androidx.compose.ui.graphics.colorspace.Rgb;
import androidx.compose.ui.util.MathHelpersKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import io.appmetrica.analytics.impl.M2;
import kotlin.Metadata;
import kotlin.ULong;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import ru.mrlargha.feature.arizona.cases.pages.adapters.CasesSameCasesAdapter;
@Metadata(d1 = {"\u0000F\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0010\u0014\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a9\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\rH\u0007¢\u0006\u0002\u0010\u000e\u001a9\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\rH\u0001¢\u0006\u0002\u0010\u000e\u001a\u0017\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0010\u001a\u00020\u0011H\u0007¢\u0006\u0002\u0010\u0012\u001a\u0015\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0013H\u0007¢\u0006\u0002\u0010\u0014\u001a5\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u00112\b\b\u0001\u0010\t\u001a\u00020\u00112\b\b\u0001\u0010\n\u001a\u00020\u00112\b\b\u0003\u0010\u000b\u001a\u00020\u0011H\u0007¢\u0006\u0002\u0010\u0015\u001a)\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00062\b\b\u0001\u0010\u0019\u001a\u00020\bH\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001b\u0010\u001c\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001a1\u0010 \u001a\u00020\b2\u0006\u0010!\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\b2\u0006\u0010#\u001a\u00020\b2\u0006\u0010$\u001a\u00020\b2\u0006\u0010%\u001a\u00020\bH\u0082\b\u001a\u0013\u0010&\u001a\u00020'*\u00020\u0006H\u0003¢\u0006\u0004\b(\u0010)\u001a\u0013\u0010*\u001a\u00020\b*\u00020\u0006H\u0007¢\u0006\u0004\b+\u0010,\u001a\u0013\u0010-\u001a\u00020\u0011*\u00020\u0006H\u0007¢\u0006\u0004\b.\u0010/\u001a\"\u00109\u001a\u00020\u0006*\u00020\u00062\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00060;H\u0086\b¢\u0006\u0004\b<\u0010=\"\u0018\u0010\u0000\u001a\u00020\u00018\u0000X\u0081T¢\u0006\n\n\u0002\u0010\u0004\u0012\u0004\b\u0002\u0010\u0003\"\u001f\u00100\u001a\u000201*\u00020\u00068Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u001f\u00106\u001a\u000201*\u00020\u00068Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b7\u00103\u001a\u0004\b8\u00105¨\u0006>"}, d2 = {"UnspecifiedColor", "Lkotlin/ULong;", "getUnspecifiedColor$annotations", "()V", "J", "Color", "Landroidx/compose/ui/graphics/Color;", CasesSameCasesAdapter.NEW, "", CasesSameCasesAdapter.TOP, "blue", "alpha", "colorSpace", "Landroidx/compose/ui/graphics/colorspace/ColorSpace;", "(FFFFLandroidx/compose/ui/graphics/colorspace/ColorSpace;)J", "UncheckedColor", "color", "", "(I)J", "", "(J)J", "(IIII)J", "lerp", TtmlNode.START, "stop", "fraction", "lerp-jxsXWHM", "(JJF)J", "compositeOver", M2.g, "compositeOver--OWjLjI", "(JJ)J", "compositeComponent", "fgC", "bgC", "fgA", "bgA", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "getComponents", "", "getComponents-8_81llA", "(J)[F", "luminance", "luminance-8_81llA", "(J)F", "toArgb", "toArgb-8_81llA", "(J)I", "isSpecified", "", "isSpecified-8_81llA$annotations", "(J)V", "isSpecified-8_81llA", "(J)Z", "isUnspecified", "isUnspecified-8_81llA$annotations", "isUnspecified-8_81llA", "takeOrElse", "block", "Lkotlin/Function0;", "takeOrElse-DxMtmZc", "(JLkotlin/jvm/functions/Function0;)J", "ui-graphics"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ColorKt {
    public static final long UnspecifiedColor = 16;

    private static final float compositeComponent(float f, float f2, float f3, float f4, float f5) {
        if (f5 == 0.0f) {
            return 0.0f;
        }
        return ((f * f3) + ((f2 * f4) * (1.0f - f3))) / f5;
    }

    public static void getUnspecifiedColor$annotations() {
    }

    public static final boolean m5395isSpecified8_81llA(long j) {
        return j != 16;
    }

    public static void m5396isSpecified8_81llA$annotations(long j) {
    }

    public static final boolean m5397isUnspecified8_81llA(long j) {
        return j == 16;
    }

    public static void m5398isUnspecified8_81llA$annotations(long j) {
    }

    public static long Color$default(float f, float f2, float f3, float f4, ColorSpace colorSpace, int i, Object obj) {
        if ((i & 8) != 0) {
            f4 = 1.0f;
        }
        if ((i & 16) != 0) {
            colorSpace = ColorSpaces.INSTANCE.getSrgb();
        }
        return Color(f, f2, f3, f4, colorSpace);
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final long Color(float r20, float r21, float r22, float r23, androidx.compose.ui.graphics.colorspace.ColorSpace r24) {
        /*
            Method dump skipped, instructions count: 503
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.graphics.ColorKt.Color(float, float, float, float, androidx.compose.ui.graphics.colorspace.ColorSpace):long");
    }

    public static long UncheckedColor$default(float f, float f2, float f3, float f4, ColorSpace colorSpace, int i, Object obj) {
        if ((i & 8) != 0) {
            f4 = 1.0f;
        }
        if ((i & 16) != 0) {
            colorSpace = ColorSpaces.INSTANCE.getSrgb();
        }
        return UncheckedColor(f, f2, f3, f4, colorSpace);
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final long UncheckedColor(float r17, float r18, float r19, float r20, androidx.compose.ui.graphics.colorspace.ColorSpace r21) {
        /*
            Method dump skipped, instructions count: 350
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.graphics.ColorKt.UncheckedColor(float, float, float, float, androidx.compose.ui.graphics.colorspace.ColorSpace):long");
    }

    public static final long Color(int i) {
        return Color.m5344constructorimpl(ULong.m10167constructorimpl(ULong.m10167constructorimpl(i) << 32));
    }

    public static final long Color(long j) {
        return Color.m5344constructorimpl(ULong.m10167constructorimpl(j << 32));
    }

    public static long Color$default(int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 8) != 0) {
            i4 = 255;
        }
        return Color(i, i2, i3, i4);
    }

    public static final long Color(int i, int i2, int i3, int i4) {
        return Color(((i & 255) << 16) | ((i4 & 255) << 24) | ((i2 & 255) << 8) | (i3 & 255));
    }

    public static final long m5399lerpjxsXWHM(long j, long j2, float f) {
        ColorSpace oklab = ColorSpaces.INSTANCE.getOklab();
        long m5345convertvNxB06k = Color.m5345convertvNxB06k(j, oklab);
        long m5345convertvNxB06k2 = Color.m5345convertvNxB06k(j2, oklab);
        float m5350getAlphaimpl = Color.m5350getAlphaimpl(m5345convertvNxB06k);
        float m5354getRedimpl = Color.m5354getRedimpl(m5345convertvNxB06k);
        float m5353getGreenimpl = Color.m5353getGreenimpl(m5345convertvNxB06k);
        float m5351getBlueimpl = Color.m5351getBlueimpl(m5345convertvNxB06k);
        float m5350getAlphaimpl2 = Color.m5350getAlphaimpl(m5345convertvNxB06k2);
        float m5354getRedimpl2 = Color.m5354getRedimpl(m5345convertvNxB06k2);
        float m5353getGreenimpl2 = Color.m5353getGreenimpl(m5345convertvNxB06k2);
        float m5351getBlueimpl2 = Color.m5351getBlueimpl(m5345convertvNxB06k2);
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (f > 1.0f) {
            f = 1.0f;
        }
        return Color.m5345convertvNxB06k(UncheckedColor(MathHelpersKt.lerp(m5354getRedimpl, m5354getRedimpl2, f), MathHelpersKt.lerp(m5353getGreenimpl, m5353getGreenimpl2, f), MathHelpersKt.lerp(m5351getBlueimpl, m5351getBlueimpl2, f), MathHelpersKt.lerp(m5350getAlphaimpl, m5350getAlphaimpl2, f), oklab), Color.m5352getColorSpaceimpl(j2));
    }

    public static final long m5393compositeOverOWjLjI(long j, long j2) {
        long m5345convertvNxB06k = Color.m5345convertvNxB06k(j, Color.m5352getColorSpaceimpl(j2));
        float m5350getAlphaimpl = Color.m5350getAlphaimpl(j2);
        float m5350getAlphaimpl2 = Color.m5350getAlphaimpl(m5345convertvNxB06k);
        float f = 1.0f - m5350getAlphaimpl2;
        float f2 = (m5350getAlphaimpl * f) + m5350getAlphaimpl2;
        int i = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
        return UncheckedColor(i == 0 ? 0.0f : ((Color.m5354getRedimpl(m5345convertvNxB06k) * m5350getAlphaimpl2) + ((Color.m5354getRedimpl(j2) * m5350getAlphaimpl) * f)) / f2, i == 0 ? 0.0f : ((Color.m5353getGreenimpl(m5345convertvNxB06k) * m5350getAlphaimpl2) + ((Color.m5353getGreenimpl(j2) * m5350getAlphaimpl) * f)) / f2, i != 0 ? ((Color.m5351getBlueimpl(m5345convertvNxB06k) * m5350getAlphaimpl2) + ((Color.m5351getBlueimpl(j2) * m5350getAlphaimpl) * f)) / f2 : 0.0f, f2, Color.m5352getColorSpaceimpl(j2));
    }

    private static final float[] m5394getComponents8_81llA(long j) {
        return new float[]{Color.m5354getRedimpl(j), Color.m5353getGreenimpl(j), Color.m5351getBlueimpl(j), Color.m5350getAlphaimpl(j)};
    }

    public static final float m5400luminance8_81llA(long j) {
        ColorSpace m5352getColorSpaceimpl = Color.m5352getColorSpaceimpl(j);
        if (!ColorModel.m5778equalsimpl0(m5352getColorSpaceimpl.m5787getModelxdoWZVw(), ColorModel.Companion.m5785getRgbxdoWZVw())) {
            InlineClassHelperKt.throwIllegalArgumentException("The specified color must be encoded in an RGB color space. The supplied color space is " + ((Object) ColorModel.m5781toStringimpl(m5352getColorSpaceimpl.m5787getModelxdoWZVw())));
        }
        Intrinsics.checkNotNull(m5352getColorSpaceimpl, "null cannot be cast to non-null type androidx.compose.ui.graphics.colorspace.Rgb");
        DoubleFunction eotfFunc$ui_graphics = ((Rgb) m5352getColorSpaceimpl).getEotfFunc$ui_graphics();
        float invoke = (float) ((eotfFunc$ui_graphics.invoke(Color.m5354getRedimpl(j)) * 0.2126d) + (eotfFunc$ui_graphics.invoke(Color.m5353getGreenimpl(j)) * 0.7152d) + (eotfFunc$ui_graphics.invoke(Color.m5351getBlueimpl(j)) * 0.0722d));
        if (invoke < 0.0f) {
            invoke = 0.0f;
        }
        if (invoke > 1.0f) {
            return 1.0f;
        }
        return invoke;
    }

    public static final int m5402toArgb8_81llA(long j) {
        return (int) ULong.m10167constructorimpl(Color.m5345convertvNxB06k(j, ColorSpaces.INSTANCE.getSrgb()) >>> 32);
    }

    public static final long m5401takeOrElseDxMtmZc(long j, Function0<Color> function0) {
        return j != 16 ? j : function0.invoke().m5358unboximpl();
    }
}

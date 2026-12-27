package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.foundation.text.input.TextFieldBuffer;
import androidx.compose.foundation.text.input.TextFieldBufferKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.adjust.sdk.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.RangesKt;
@Metadata(d1 = {"\u0000H\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u001a\u001c\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0000\u001a\u001c\u0010\u0007\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0000\u001a8\u0010\n\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u001a\b\u0002\u0010\u000b\u001a\u0014\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\u000e0\rj\u0002`\u000f\u0018\u00010\fH\u0000\u001a\u001c\u0010\u0010\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0006H\u0000\u001a\u001c\u0010\u0013\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0006H\u0000\u001a\f\u0010\u0014\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\u001c\u0010\u0015\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0000\u001a\u0018\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019H\u0002\u001a$\u0010\u001b\u001a\u00020\u0001*\u00020\u001c2\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u001dH\u0001\u001a\u001c\u0010\u001e\u001a\u00020\u0001*\u00020\u001c2\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0001¨\u0006\u001f"}, d2 = {"commitText", "", "Landroidx/compose/foundation/text/input/internal/ImeEditCommandScope;", "text", "", "newCursorPosition", "", "setComposingRegion", TtmlNode.START, TtmlNode.END, "setComposingText", "annotations", "", "Landroidx/compose/ui/text/AnnotatedString$Range;", "Landroidx/compose/ui/text/AnnotatedString$Annotation;", "Landroidx/compose/foundation/text/input/PlacedAnnotation;", "deleteSurroundingText", "lengthBeforeCursor", "lengthAfterCursor", "deleteSurroundingTextInCodePoints", "finishComposingText", "setSelection", "isSurrogatePair", "", Constants.HIGH, "", Constants.LOW, "imeReplace", "Landroidx/compose/foundation/text/input/TextFieldBuffer;", "", "imeDelete", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ImeEditCommand_androidKt {
    public static final void commitText(ImeEditCommandScope imeEditCommandScope, final String str, final int i) {
        imeEditCommandScope.edit(new Function1() {
            @Override
            public final Object invoke(Object obj) {
                return ImeEditCommand_androidKt.commitText$lambda$0(str, i, (TextFieldBuffer) obj);
            }
        });
    }

    static final Unit commitText$lambda$0(String str, int i, TextFieldBuffer textFieldBuffer) {
        TextRange m1714getCompositionMzsxiRA$foundation = textFieldBuffer.m1714getCompositionMzsxiRA$foundation();
        if (m1714getCompositionMzsxiRA$foundation != null) {
            imeReplace(textFieldBuffer, TextRange.m7608getStartimpl(m1714getCompositionMzsxiRA$foundation.m7612unboximpl()), TextRange.m7603getEndimpl(m1714getCompositionMzsxiRA$foundation.m7612unboximpl()), str);
        } else {
            imeReplace(textFieldBuffer, TextRange.m7606getMinimpl(textFieldBuffer.m1716getSelectiond9O1mEE()), TextRange.m7605getMaximpl(textFieldBuffer.m1716getSelectiond9O1mEE()), str);
        }
        int m7606getMinimpl = TextRange.m7606getMinimpl(textFieldBuffer.m1716getSelectiond9O1mEE());
        textFieldBuffer.m1718setSelection5zctL8(TextRangeKt.TextRange(RangesKt.coerceIn(i > 0 ? (m7606getMinimpl + i) - 1 : (m7606getMinimpl + i) - str.length(), 0, textFieldBuffer.getLength())));
        return Unit.INSTANCE;
    }

    public static final void setComposingRegion(final ImeEditCommandScope imeEditCommandScope, final int i, final int i2) {
        imeEditCommandScope.edit(new Function1() {
            @Override
            public final Object invoke(Object obj) {
                return ImeEditCommand_androidKt.setComposingRegion$lambda$0(i, i2, imeEditCommandScope, (TextFieldBuffer) obj);
            }
        });
    }

    static final Unit setComposingRegion$lambda$0(int i, int i2, ImeEditCommandScope imeEditCommandScope, TextFieldBuffer textFieldBuffer) {
        if (textFieldBuffer.hasComposition$foundation()) {
            textFieldBuffer.commitComposition$foundation();
        }
        if (i < 0) {
            i = 0;
        }
        if (i2 < 0) {
            i2 = 0;
        }
        long mo1751mapFromTransformedGEjPoXI = imeEditCommandScope.mo1751mapFromTransformedGEjPoXI(TextRangeKt.TextRange(i, i2));
        int coerceIn = RangesKt.coerceIn(TextRange.m7606getMinimpl(mo1751mapFromTransformedGEjPoXI), 0, textFieldBuffer.getLength());
        int coerceIn2 = RangesKt.coerceIn(TextRange.m7605getMaximpl(mo1751mapFromTransformedGEjPoXI), 0, textFieldBuffer.getLength());
        if (coerceIn != coerceIn2) {
            if (coerceIn < coerceIn2) {
                TextFieldBuffer.setComposition$foundation$default(textFieldBuffer, coerceIn, coerceIn2, null, 4, null);
            } else {
                TextFieldBuffer.setComposition$foundation$default(textFieldBuffer, coerceIn2, coerceIn, null, 4, null);
            }
        }
        return Unit.INSTANCE;
    }

    public static void setComposingText$default(ImeEditCommandScope imeEditCommandScope, String str, int i, List list, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            list = null;
        }
        setComposingText(imeEditCommandScope, str, i, list);
    }

    public static final void setComposingText(ImeEditCommandScope imeEditCommandScope, final String str, final int i, final List<AnnotatedString.Range<AnnotatedString.Annotation>> list) {
        imeEditCommandScope.edit(new Function1() {
            @Override
            public final Object invoke(Object obj) {
                return ImeEditCommand_androidKt.setComposingText$lambda$0(str, list, i, (TextFieldBuffer) obj);
            }
        });
    }

    static final Unit setComposingText$lambda$0(String str, List list, int i, TextFieldBuffer textFieldBuffer) {
        TextRange m1714getCompositionMzsxiRA$foundation = textFieldBuffer.m1714getCompositionMzsxiRA$foundation();
        if (m1714getCompositionMzsxiRA$foundation != null) {
            String str2 = str;
            imeReplace(textFieldBuffer, TextRange.m7608getStartimpl(m1714getCompositionMzsxiRA$foundation.m7612unboximpl()), TextRange.m7603getEndimpl(m1714getCompositionMzsxiRA$foundation.m7612unboximpl()), str2);
            if (str2.length() > 0) {
                textFieldBuffer.setComposition$foundation(TextRange.m7608getStartimpl(m1714getCompositionMzsxiRA$foundation.m7612unboximpl()), TextRange.m7608getStartimpl(m1714getCompositionMzsxiRA$foundation.m7612unboximpl()) + str.length(), list);
            }
        } else {
            int m7606getMinimpl = TextRange.m7606getMinimpl(textFieldBuffer.m1716getSelectiond9O1mEE());
            String str3 = str;
            imeReplace(textFieldBuffer, m7606getMinimpl, TextRange.m7605getMaximpl(textFieldBuffer.m1716getSelectiond9O1mEE()), str3);
            if (str3.length() > 0) {
                textFieldBuffer.setComposition$foundation(m7606getMinimpl, str.length() + m7606getMinimpl, list);
            }
        }
        int m7606getMinimpl2 = TextRange.m7606getMinimpl(textFieldBuffer.m1716getSelectiond9O1mEE());
        textFieldBuffer.m1718setSelection5zctL8(TextRangeKt.TextRange(RangesKt.coerceIn(i > 0 ? (m7606getMinimpl2 + i) - 1 : (m7606getMinimpl2 + i) - str.length(), 0, textFieldBuffer.getLength())));
        return Unit.INSTANCE;
    }

    public static final void deleteSurroundingText(final ImeEditCommandScope imeEditCommandScope, final int i, final int i2) {
        imeEditCommandScope.edit(new Function1() {
            @Override
            public final Object invoke(Object obj) {
                return ImeEditCommand_androidKt.deleteSurroundingText$lambda$0(i, i2, imeEditCommandScope, (TextFieldBuffer) obj);
            }
        });
    }

    static final Unit deleteSurroundingText$lambda$0(int i, int i2, ImeEditCommandScope imeEditCommandScope, TextFieldBuffer textFieldBuffer) {
        if (!(i >= 0 && i2 >= 0)) {
            InlineClassHelperKt.throwIllegalArgumentException("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i + " and " + i2 + " respectively.");
        }
        long mo1752mapToTransformedGEjPoXI = imeEditCommandScope.mo1752mapToTransformedGEjPoXI(textFieldBuffer.m1716getSelectiond9O1mEE());
        int m7605getMaximpl = TextRange.m7605getMaximpl(mo1752mapToTransformedGEjPoXI);
        int i3 = m7605getMaximpl + i2;
        if (((i2 ^ i3) & (m7605getMaximpl ^ i3)) < 0) {
            i3 = imeEditCommandScope.getTransformedLength();
        }
        long mo1751mapFromTransformedGEjPoXI = imeEditCommandScope.mo1751mapFromTransformedGEjPoXI(TextRangeKt.TextRange(TextRange.m7605getMaximpl(mo1752mapToTransformedGEjPoXI), Math.min(i3, imeEditCommandScope.getTransformedLength())));
        imeDelete(textFieldBuffer, TextRange.m7606getMinimpl(mo1751mapFromTransformedGEjPoXI), TextRange.m7605getMaximpl(mo1751mapFromTransformedGEjPoXI));
        int m7606getMinimpl = TextRange.m7606getMinimpl(mo1752mapToTransformedGEjPoXI);
        int i4 = m7606getMinimpl - i;
        if (((i ^ m7606getMinimpl) & (m7606getMinimpl ^ i4)) < 0) {
            i4 = 0;
        }
        long mo1751mapFromTransformedGEjPoXI2 = imeEditCommandScope.mo1751mapFromTransformedGEjPoXI(TextRangeKt.TextRange(Math.max(0, i4), TextRange.m7606getMinimpl(mo1752mapToTransformedGEjPoXI)));
        imeDelete(textFieldBuffer, TextRange.m7606getMinimpl(mo1751mapFromTransformedGEjPoXI2), TextRange.m7605getMaximpl(mo1751mapFromTransformedGEjPoXI2));
        return Unit.INSTANCE;
    }

    public static final void deleteSurroundingTextInCodePoints(ImeEditCommandScope imeEditCommandScope, final int i, final int i2) {
        imeEditCommandScope.edit(new Function1() {
            @Override
            public final Object invoke(Object obj) {
                return ImeEditCommand_androidKt.deleteSurroundingTextInCodePoints$lambda$0(i, i2, (TextFieldBuffer) obj);
            }
        });
    }

    static final Unit deleteSurroundingTextInCodePoints$lambda$0(int i, int i2, TextFieldBuffer textFieldBuffer) {
        int i3 = 0;
        if (!(i >= 0 && i2 >= 0)) {
            InlineClassHelperKt.throwIllegalArgumentException("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i + " and " + i2 + " respectively.");
        }
        int i4 = 0;
        int i5 = 0;
        while (true) {
            if (i4 < i) {
                int i6 = i5 + 1;
                if (TextRange.m7606getMinimpl(textFieldBuffer.m1716getSelectiond9O1mEE()) > i6) {
                    i5 = isSurrogatePair(textFieldBuffer.asCharSequence().charAt((TextRange.m7606getMinimpl(textFieldBuffer.m1716getSelectiond9O1mEE()) - i6) - 1), textFieldBuffer.asCharSequence().charAt(TextRange.m7606getMinimpl(textFieldBuffer.m1716getSelectiond9O1mEE()) - i6)) ? i5 + 2 : i6;
                    i4++;
                } else {
                    i5 = TextRange.m7606getMinimpl(textFieldBuffer.m1716getSelectiond9O1mEE());
                    break;
                }
            } else {
                break;
            }
        }
        int i7 = 0;
        while (true) {
            if (i3 >= i2) {
                break;
            }
            int i8 = i7 + 1;
            if (TextRange.m7605getMaximpl(textFieldBuffer.m1716getSelectiond9O1mEE()) + i8 < textFieldBuffer.getLength()) {
                i7 = isSurrogatePair(textFieldBuffer.asCharSequence().charAt((TextRange.m7605getMaximpl(textFieldBuffer.m1716getSelectiond9O1mEE()) + i8) - 1), textFieldBuffer.asCharSequence().charAt(TextRange.m7605getMaximpl(textFieldBuffer.m1716getSelectiond9O1mEE()) + i8)) ? i7 + 2 : i8;
                i3++;
            } else {
                i7 = textFieldBuffer.getLength() - TextRange.m7605getMaximpl(textFieldBuffer.m1716getSelectiond9O1mEE());
                break;
            }
        }
        imeDelete(textFieldBuffer, TextRange.m7605getMaximpl(textFieldBuffer.m1716getSelectiond9O1mEE()), TextRange.m7605getMaximpl(textFieldBuffer.m1716getSelectiond9O1mEE()) + i7);
        imeDelete(textFieldBuffer, TextRange.m7606getMinimpl(textFieldBuffer.m1716getSelectiond9O1mEE()) - i5, TextRange.m7606getMinimpl(textFieldBuffer.m1716getSelectiond9O1mEE()));
        return Unit.INSTANCE;
    }

    public static final void finishComposingText(ImeEditCommandScope imeEditCommandScope) {
        imeEditCommandScope.edit(new Function1() {
            @Override
            public final Object invoke(Object obj) {
                return ImeEditCommand_androidKt.finishComposingText$lambda$0((TextFieldBuffer) obj);
            }
        });
    }

    static final Unit finishComposingText$lambda$0(TextFieldBuffer textFieldBuffer) {
        textFieldBuffer.commitComposition$foundation();
        return Unit.INSTANCE;
    }

    public static final void setSelection(final ImeEditCommandScope imeEditCommandScope, final int i, final int i2) {
        imeEditCommandScope.edit(new Function1() {
            @Override
            public final Object invoke(Object obj) {
                return ImeEditCommand_androidKt.setSelection$lambda$0(ImeEditCommandScope.this, i, i2, (TextFieldBuffer) obj);
            }
        });
    }

    static final Unit setSelection$lambda$0(ImeEditCommandScope imeEditCommandScope, int i, int i2, TextFieldBuffer textFieldBuffer) {
        long mo1752mapToTransformedGEjPoXI = imeEditCommandScope.mo1752mapToTransformedGEjPoXI(TextRangeKt.TextRange(0, textFieldBuffer.getLength()));
        int m7606getMinimpl = TextRange.m7606getMinimpl(mo1752mapToTransformedGEjPoXI);
        int m7605getMaximpl = TextRange.m7605getMaximpl(mo1752mapToTransformedGEjPoXI);
        if (i < m7606getMinimpl) {
            i = m7606getMinimpl;
        }
        if (i <= m7605getMaximpl) {
            m7605getMaximpl = i;
        }
        int m7606getMinimpl2 = TextRange.m7606getMinimpl(mo1752mapToTransformedGEjPoXI);
        int m7605getMaximpl2 = TextRange.m7605getMaximpl(mo1752mapToTransformedGEjPoXI);
        if (i2 < m7606getMinimpl2) {
            i2 = m7606getMinimpl2;
        }
        if (i2 <= m7605getMaximpl2) {
            m7605getMaximpl2 = i2;
        }
        textFieldBuffer.m1718setSelection5zctL8(imeEditCommandScope.mo1751mapFromTransformedGEjPoXI(TextRangeKt.TextRange(m7605getMaximpl, m7605getMaximpl2)));
        return Unit.INSTANCE;
    }

    private static final boolean isSurrogatePair(char c, char c2) {
        return Character.isHighSurrogate(c) && Character.isLowSurrogate(c2);
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void imeReplace(androidx.compose.foundation.text.input.TextFieldBuffer r6, int r7, int r8, java.lang.CharSequence r9) {
        /*
            int r0 = java.lang.Math.min(r7, r8)
            int r7 = java.lang.Math.max(r7, r8)
            r8 = 0
            r1 = r0
        La:
            if (r1 >= r7) goto L25
            int r2 = r9.length()
            if (r8 >= r2) goto L25
            char r2 = r9.charAt(r8)
            java.lang.CharSequence r3 = r6.asCharSequence()
            char r3 = r3.charAt(r1)
            if (r2 != r3) goto L25
            int r8 = r8 + 1
            int r1 = r1 + 1
            goto La
        L25:
            int r2 = r9.length()
        L29:
            if (r7 <= r1) goto L44
            if (r2 <= r8) goto L44
            int r3 = r2 + (-1)
            char r3 = r9.charAt(r3)
            java.lang.CharSequence r4 = r6.asCharSequence()
            int r5 = r7 + (-1)
            char r4 = r4.charAt(r5)
            if (r3 != r4) goto L44
            int r2 = r2 + (-1)
            int r7 = r7 + (-1)
            goto L29
        L44:
            if (r1 != r7) goto L50
            if (r8 == r2) goto L49
            goto L50
        L49:
            r6.commitComposition$foundation()
            r6.clearHighlight$foundation()
            goto L57
        L50:
            java.lang.CharSequence r8 = r9.subSequence(r8, r2)
            r6.replace(r1, r7, r8)
        L57:
            int r7 = r9.length()
            int r0 = r0 + r7
            long r7 = androidx.compose.ui.text.TextRangeKt.TextRange(r0)
            r6.m1718setSelection5zctL8(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.input.internal.ImeEditCommand_androidKt.imeReplace(androidx.compose.foundation.text.input.TextFieldBuffer, int, int, java.lang.CharSequence):void");
    }

    public static final void imeDelete(TextFieldBuffer textFieldBuffer, int i, int i2) {
        TextRange m1714getCompositionMzsxiRA$foundation = textFieldBuffer.m1714getCompositionMzsxiRA$foundation();
        int min = Math.min(i, i2);
        int max = Math.max(i, i2);
        TextFieldBufferKt.delete(textFieldBuffer, min, max);
        if (m1714getCompositionMzsxiRA$foundation != null) {
            m1714getCompositionMzsxiRA$foundation.m7612unboximpl();
            long m1722adjustTextRangevJH6DeI = TextFieldBufferKt.m1722adjustTextRangevJH6DeI(m1714getCompositionMzsxiRA$foundation.m7612unboximpl(), min, max, 0);
            if (TextRange.m7602getCollapsedimpl(m1722adjustTextRangevJH6DeI)) {
                textFieldBuffer.commitComposition$foundation();
            } else {
                TextFieldBuffer.setComposition$foundation$default(textFieldBuffer, TextRange.m7606getMinimpl(m1722adjustTextRangevJH6DeI), TextRange.m7605getMaximpl(m1722adjustTextRangevJH6DeI), null, 4, null);
            }
        }
    }
}

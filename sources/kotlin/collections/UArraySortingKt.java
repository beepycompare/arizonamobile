package kotlin.collections;

import androidx.media3.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.UByteArray;
import kotlin.UShort;
import kotlin.UShortArray;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\u001a-\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0083\u0080\u0004b\u0002\b\b¢\u0006\u0004\b\u0006\u0010\u0007\u001a-\u0010\t\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0083\u0080\u0004b\u0002\b\b¢\u0006\u0004\b\u000b\u0010\f\u001a-\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0083\u0080\u0004b\u0002\b\b¢\u0006\u0004\b\u000e\u0010\u000f\u001a-\u0010\t\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0083\u0080\u0004b\u0002\b\b¢\u0006\u0004\b\u0010\u0010\u0011\u001a-\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00122\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0083\u0080\u0004b\u0002\b\b¢\u0006\u0004\b\u0013\u0010\u0014\u001a-\u0010\t\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\u00122\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0083\u0080\u0004b\u0002\b\b¢\u0006\u0004\b\u0015\u0010\u0016\u001a-\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00172\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0083\u0080\u0004b\u0002\b\b¢\u0006\u0004\b\u0018\u0010\u0019\u001a-\u0010\t\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\u00172\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0083\u0080\u0004b\u0002\b\b¢\u0006\u0004\b\u001a\u0010\u001b\u001a-\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u001e\u001a\u00020\u0001H\u0081\u0080\u0004b\u0002\b\b¢\u0006\u0004\b\u001f\u0010\f\u001a-\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u001e\u001a\u00020\u0001H\u0081\u0080\u0004b\u0002\b\b¢\u0006\u0004\b \u0010\u0011\u001a-\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u001e\u001a\u00020\u0001H\u0081\u0080\u0004b\u0002\b\b¢\u0006\u0004\b!\u0010\u0016\u001a-\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u001e\u001a\u00020\u0001H\u0081\u0080\u0004b\u0002\b\b¢\u0006\u0004\b\"\u0010\u001b¨\u0006#"}, d2 = {"partition", "", "array", "Lkotlin/UByteArray;", TtmlNode.LEFT, TtmlNode.RIGHT, "partition-4UcCI2c", "([BII)I", "Lkotlin/ExperimentalUnsignedTypes;", "quickSort", "", "quickSort-4UcCI2c", "([BII)V", "Lkotlin/UShortArray;", "partition-Aa5vz7o", "([SII)I", "quickSort-Aa5vz7o", "([SII)V", "Lkotlin/UIntArray;", "partition-oBK06Vg", "([III)I", "quickSort-oBK06Vg", "([III)V", "Lkotlin/ULongArray;", "partition--nroSd4", "([JII)I", "quickSort--nroSd4", "([JII)V", "sortArray", "fromIndex", "toIndex", "sortArray-4UcCI2c", "sortArray-Aa5vz7o", "sortArray-oBK06Vg", "sortArray--nroSd4", "kotlin-stdlib"}, k = 2, mv = {2, 4, 0}, xi = 48)
public final class UArraySortingKt {
    private static final int m10452partition4UcCI2c(byte[] bArr, int i, int i2) {
        int i3;
        byte m10069getw2LRezQ = UByteArray.m10069getw2LRezQ(bArr, (i + i2) / 2);
        while (i <= i2) {
            while (true) {
                i3 = m10069getw2LRezQ & 255;
                if (Intrinsics.compare(UByteArray.m10069getw2LRezQ(bArr, i) & 255, i3) >= 0) {
                    break;
                }
                i++;
            }
            while (Intrinsics.compare(UByteArray.m10069getw2LRezQ(bArr, i2) & 255, i3) > 0) {
                i2--;
            }
            if (i <= i2) {
                byte m10069getw2LRezQ2 = UByteArray.m10069getw2LRezQ(bArr, i);
                UByteArray.m10074setVurrAj0(bArr, i, UByteArray.m10069getw2LRezQ(bArr, i2));
                UByteArray.m10074setVurrAj0(bArr, i2, m10069getw2LRezQ2);
                i++;
                i2--;
            }
        }
        return i;
    }

    private static final void m10456quickSort4UcCI2c(byte[] bArr, int i, int i2) {
        int m10452partition4UcCI2c = m10452partition4UcCI2c(bArr, i, i2);
        int i3 = m10452partition4UcCI2c - 1;
        if (i < i3) {
            m10456quickSort4UcCI2c(bArr, i, i3);
        }
        if (m10452partition4UcCI2c < i2) {
            m10456quickSort4UcCI2c(bArr, m10452partition4UcCI2c, i2);
        }
    }

    private static final int m10453partitionAa5vz7o(short[] sArr, int i, int i2) {
        int i3;
        short m10332getMh2AYeg = UShortArray.m10332getMh2AYeg(sArr, (i + i2) / 2);
        while (i <= i2) {
            while (true) {
                int m10332getMh2AYeg2 = UShortArray.m10332getMh2AYeg(sArr, i) & UShort.MAX_VALUE;
                i3 = m10332getMh2AYeg & UShort.MAX_VALUE;
                if (Intrinsics.compare(m10332getMh2AYeg2, i3) >= 0) {
                    break;
                }
                i++;
            }
            while (Intrinsics.compare(UShortArray.m10332getMh2AYeg(sArr, i2) & UShort.MAX_VALUE, i3) > 0) {
                i2--;
            }
            if (i <= i2) {
                short m10332getMh2AYeg3 = UShortArray.m10332getMh2AYeg(sArr, i);
                UShortArray.m10337set01HTLdE(sArr, i, UShortArray.m10332getMh2AYeg(sArr, i2));
                UShortArray.m10337set01HTLdE(sArr, i2, m10332getMh2AYeg3);
                i++;
                i2--;
            }
        }
        return i;
    }

    private static final void m10457quickSortAa5vz7o(short[] sArr, int i, int i2) {
        int m10453partitionAa5vz7o = m10453partitionAa5vz7o(sArr, i, i2);
        int i3 = m10453partitionAa5vz7o - 1;
        if (i < i3) {
            m10457quickSortAa5vz7o(sArr, i, i3);
        }
        if (m10453partitionAa5vz7o < i2) {
            m10457quickSortAa5vz7o(sArr, m10453partitionAa5vz7o, i2);
        }
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final int m10454partitionoBK06Vg(int[] r3, int r4, int r5) {
        /*
            int r0 = r4 + r5
            int r0 = r0 / 2
            int r0 = kotlin.UIntArray.m10148getpVg5ArA(r3, r0)
        L8:
            if (r4 > r5) goto L39
        La:
            int r1 = kotlin.UIntArray.m10148getpVg5ArA(r3, r4)
            int r1 = kotlin.UByte$$ExternalSyntheticBackportN.m$2(r1, r0)
            if (r1 >= 0) goto L17
            int r4 = r4 + 1
            goto La
        L17:
            int r1 = kotlin.UIntArray.m10148getpVg5ArA(r3, r5)
            int r1 = kotlin.UByte$$ExternalSyntheticBackportN.m$2(r1, r0)
            if (r1 <= 0) goto L24
            int r5 = r5 + (-1)
            goto L17
        L24:
            if (r4 > r5) goto L8
            int r1 = kotlin.UIntArray.m10148getpVg5ArA(r3, r4)
            int r2 = kotlin.UIntArray.m10148getpVg5ArA(r3, r5)
            kotlin.UIntArray.m10153setVXSXFK8(r3, r4, r2)
            kotlin.UIntArray.m10153setVXSXFK8(r3, r5, r1)
            int r4 = r4 + 1
            int r5 = r5 + (-1)
            goto L8
        L39:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.UArraySortingKt.m10454partitionoBK06Vg(int[], int, int):int");
    }

    private static final void m10458quickSortoBK06Vg(int[] iArr, int i, int i2) {
        int m10454partitionoBK06Vg = m10454partitionoBK06Vg(iArr, i, i2);
        int i3 = m10454partitionoBK06Vg - 1;
        if (i < i3) {
            m10458quickSortoBK06Vg(iArr, i, i3);
        }
        if (m10454partitionoBK06Vg < i2) {
            m10458quickSortoBK06Vg(iArr, m10454partitionoBK06Vg, i2);
        }
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final int m10451partitionnroSd4(long[] r6, int r7, int r8) {
        /*
            int r0 = r7 + r8
            int r0 = r0 / 2
            long r0 = kotlin.ULongArray.m10227getsVKNKU(r6, r0)
        L8:
            if (r7 > r8) goto L39
        La:
            long r2 = kotlin.ULongArray.m10227getsVKNKU(r6, r7)
            int r2 = kotlin.UByte$$ExternalSyntheticBackportN.m(r2, r0)
            if (r2 >= 0) goto L17
            int r7 = r7 + 1
            goto La
        L17:
            long r2 = kotlin.ULongArray.m10227getsVKNKU(r6, r8)
            int r2 = kotlin.UByte$$ExternalSyntheticBackportN.m(r2, r0)
            if (r2 <= 0) goto L24
            int r8 = r8 + (-1)
            goto L17
        L24:
            if (r7 > r8) goto L8
            long r2 = kotlin.ULongArray.m10227getsVKNKU(r6, r7)
            long r4 = kotlin.ULongArray.m10227getsVKNKU(r6, r8)
            kotlin.ULongArray.m10232setk8EXiF4(r6, r7, r4)
            kotlin.ULongArray.m10232setk8EXiF4(r6, r8, r2)
            int r7 = r7 + 1
            int r8 = r8 + (-1)
            goto L8
        L39:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.UArraySortingKt.m10451partitionnroSd4(long[], int, int):int");
    }

    private static final void m10455quickSortnroSd4(long[] jArr, int i, int i2) {
        int m10451partitionnroSd4 = m10451partitionnroSd4(jArr, i, i2);
        int i3 = m10451partitionnroSd4 - 1;
        if (i < i3) {
            m10455quickSortnroSd4(jArr, i, i3);
        }
        if (m10451partitionnroSd4 < i2) {
            m10455quickSortnroSd4(jArr, m10451partitionnroSd4, i2);
        }
    }

    public static final void m10460sortArray4UcCI2c(byte[] array, int i, int i2) {
        Intrinsics.checkNotNullParameter(array, "array");
        m10456quickSort4UcCI2c(array, i, i2 - 1);
    }

    public static final void m10461sortArrayAa5vz7o(short[] array, int i, int i2) {
        Intrinsics.checkNotNullParameter(array, "array");
        m10457quickSortAa5vz7o(array, i, i2 - 1);
    }

    public static final void m10462sortArrayoBK06Vg(int[] array, int i, int i2) {
        Intrinsics.checkNotNullParameter(array, "array");
        m10458quickSortoBK06Vg(array, i, i2 - 1);
    }

    public static final void m10459sortArraynroSd4(long[] array, int i, int i2) {
        Intrinsics.checkNotNullParameter(array, "array");
        m10455quickSortnroSd4(array, i, i2 - 1);
    }
}

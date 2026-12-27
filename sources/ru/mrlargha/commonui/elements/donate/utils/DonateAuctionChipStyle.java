package ru.mrlargha.commonui.elements.donate.utils;

import io.appmetrica.analytics.impl.M2;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B5\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001c¨\u0006\u001d"}, d2 = {"Lru/mrlargha/commonui/elements/donate/utils/DonateAuctionChipStyle;", "", M2.g, "", "border", "", "textColor", "showDot", "", "showClock", "<init>", "(Ljava/lang/String;I[IIIZZ)V", "getBackground", "()[I", "getBorder", "()I", "getTextColor", "getShowDot", "()Z", "getShowClock", "LIVE", "SOON", "TIMER_RED", "TIMER_BLUE", "GOLD", "GREEN", "RED", "GRAY", "EXTEND", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class DonateAuctionChipStyle {
    private static final EnumEntries $ENTRIES;
    private static final DonateAuctionChipStyle[] $VALUES;
    public static final DonateAuctionChipStyle EXTEND;
    public static final DonateAuctionChipStyle GOLD;
    public static final DonateAuctionChipStyle GRAY;
    public static final DonateAuctionChipStyle GREEN;
    public static final DonateAuctionChipStyle LIVE;
    public static final DonateAuctionChipStyle RED;
    public static final DonateAuctionChipStyle SOON;
    public static final DonateAuctionChipStyle TIMER_BLUE;
    public static final DonateAuctionChipStyle TIMER_RED;
    private final int[] background;
    private final int border;
    private final boolean showClock;
    private final boolean showDot;
    private final int textColor;

    private static final DonateAuctionChipStyle[] $values() {
        return new DonateAuctionChipStyle[]{LIVE, SOON, TIMER_RED, TIMER_BLUE, GOLD, GREEN, RED, GRAY, EXTEND};
    }

    public static EnumEntries<DonateAuctionChipStyle> getEntries() {
        return $ENTRIES;
    }

    public static DonateAuctionChipStyle valueOf(String str) {
        return (DonateAuctionChipStyle) Enum.valueOf(DonateAuctionChipStyle.class, str);
    }

    public static DonateAuctionChipStyle[] values() {
        return (DonateAuctionChipStyle[]) $VALUES.clone();
    }

    private DonateAuctionChipStyle(String str, int i, int[] iArr, int i2, int i3, boolean z, boolean z2) {
        this.background = iArr;
        this.border = i2;
        this.textColor = i3;
        this.showDot = z;
        this.showClock = z2;
    }

    DonateAuctionChipStyle(String str, int i, int[] iArr, int i2, int i3, boolean z, boolean z2, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, iArr, i2, i3, (i4 & 8) != 0 ? false : z, (i4 & 16) != 0 ? false : z2);
    }

    public final int[] getBackground() {
        return this.background;
    }

    public final int getBorder() {
        return this.border;
    }

    public final int getTextColor() {
        return this.textColor;
    }

    public final boolean getShowDot() {
        return this.showDot;
    }

    public final boolean getShowClock() {
        return this.showClock;
    }

    static {
        int[] colors;
        int color;
        int[] colors2;
        int color2;
        int[] colors3;
        int color3;
        int[] colors4;
        int color4;
        int[] colors5;
        int color5;
        int color6;
        int[] colors6;
        int color7;
        int color8;
        int[] colors7;
        int color9;
        int[] colors8;
        int color10;
        int color11;
        int[] colors9;
        int color12;
        int color13;
        colors = DonateAuctionUtilsKt.colors("#E3262F");
        color = DonateAuctionUtilsKt.color("#66FF8A8F");
        LIVE = new DonateAuctionChipStyle("LIVE", 0, colors, color, -1, true, false, 16, null);
        colors2 = DonateAuctionUtilsKt.colors("#2F7BFF");
        color2 = DonateAuctionUtilsKt.color("#668FB6FF");
        SOON = new DonateAuctionChipStyle("SOON", 1, colors2, color2, -1, false, true, 8, null);
        colors3 = DonateAuctionUtilsKt.colors("#E3262F");
        color3 = DonateAuctionUtilsKt.color("#66FF8A8F");
        TIMER_RED = new DonateAuctionChipStyle("TIMER_RED", 2, colors3, color3, -1, false, true, 8, null);
        colors4 = DonateAuctionUtilsKt.colors("#2F7BFF");
        color4 = DonateAuctionUtilsKt.color("#668FB6FF");
        TIMER_BLUE = new DonateAuctionChipStyle("TIMER_BLUE", 3, colors4, color4, -1, false, true, 8, null);
        colors5 = DonateAuctionUtilsKt.colors("#FFC81F", "#E58A00");
        color5 = DonateAuctionUtilsKt.color("#33FFFFFF");
        color6 = DonateAuctionUtilsKt.color("#2B1A00");
        GOLD = new DonateAuctionChipStyle("GOLD", 4, colors5, color5, color6, false, false, 24, null);
        colors6 = DonateAuctionUtilsKt.colors("#7BE33A");
        color7 = DonateAuctionUtilsKt.color("#33FFFFFF");
        color8 = DonateAuctionUtilsKt.color("#102A00");
        GREEN = new DonateAuctionChipStyle("GREEN", 5, colors6, color7, color8, false, false, 24, null);
        colors7 = DonateAuctionUtilsKt.colors("#8E1B20");
        color9 = DonateAuctionUtilsKt.color("#66FF4A4F");
        RED = new DonateAuctionChipStyle("RED", 6, colors7, color9, -1, false, false, 24, null);
        colors8 = DonateAuctionUtilsKt.colors("#3A3D42");
        color10 = DonateAuctionUtilsKt.color("#26FFFFFF");
        color11 = DonateAuctionUtilsKt.color("#CCFFFFFF");
        GRAY = new DonateAuctionChipStyle("GRAY", 7, colors8, color10, color11, false, false, 24, null);
        colors9 = DonateAuctionUtilsKt.colors("#4A1013");
        color12 = DonateAuctionUtilsKt.color("#E3262F");
        color13 = DonateAuctionUtilsKt.color("#FFC21A");
        EXTEND = new DonateAuctionChipStyle("EXTEND", 8, colors9, color12, color13, false, false, 24, null);
        DonateAuctionChipStyle[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}

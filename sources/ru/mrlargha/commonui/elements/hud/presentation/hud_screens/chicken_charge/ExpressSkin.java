package ru.mrlargha.commonui.elements.hud.presentation.hud_screens.chicken_charge;

import android.content.Context;
import android.graphics.Color;
import kotlin.Metadata;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import ru.mrlargha.commonui.R;
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b0\b\u0080\b\u0018\u0000 I2\u00020\u0001:\u0001IB\u0087\u0002\u0012\f\b\u0001\u0010\u0002\u001a\u00020\u0003:\u0002\b\u0004\u0012\f\b\u0001\u0010\u0005\u001a\u00020\u0003:\u0002\b\u0004\u0012\f\b\u0001\u0010\u0006\u001a\u00020\u0003:\u0002\b\u0004\u0012\f\b\u0001\u0010\u0007\u001a\u00020\u0003:\u0002\b\u0004\u0012\f\b\u0001\u0010\b\u001a\u00020\u0003:\u0002\b\u0004\u0012\f\b\u0001\u0010\t\u001a\u00020\u0003:\u0002\b\u0004\u0012\f\b\u0001\u0010\n\u001a\u00020\u0003:\u0002\b\u0004\u0012\f\b\u0001\u0010\u000b\u001a\u00020\u0003:\u0002\b\u0004\u0012*\u0010\f\u001a&\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00100\r\u0012\u0006\u0010\u0011\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\f\b\u0001\u0010\u0014\u001a\u00020\u0003:\u0002\b\u0015\u0012\f\b\u0001\u0010\u0016\u001a\u00020\u0003:\u0002\b\u0015\u0012\f\b\u0001\u0010\u0017\u001a\u00020\u0003:\u0002\b\u0015\u0012\f\b\u0001\u0010\u0018\u001a\u00020\u0003:\u0002\b\u0015\u0012\f\b\u0003\u0010\u0019\u001a\u00020\u0003:\u0002\b\u001a\u0012\f\b\u0003\u0010\u001b\u001a\u00020\u0003:\u0002\b\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J-\u0010;\u001a&\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00100\rHÆ\u0003J\t\u0010<\u001a\u00020\u000fHÆ\u0003J\t\u0010=\u001a\u00020\u0013HÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\t\u0010A\u001a\u00020\u0003HÆ\u0003J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\t\u0010C\u001a\u00020\u0003HÆ\u0003J\u008f\u0002\u0010D\u001a\u00020\u00002\f\b\u0003\u0010\u0002\u001a\u00020\u0003:\u0002\b\u00042\f\b\u0003\u0010\u0005\u001a\u00020\u0003:\u0002\b\u00042\f\b\u0003\u0010\u0006\u001a\u00020\u0003:\u0002\b\u00042\f\b\u0003\u0010\u0007\u001a\u00020\u0003:\u0002\b\u00042\f\b\u0003\u0010\b\u001a\u00020\u0003:\u0002\b\u00042\f\b\u0003\u0010\t\u001a\u00020\u0003:\u0002\b\u00042\f\b\u0003\u0010\n\u001a\u00020\u0003:\u0002\b\u00042\f\b\u0003\u0010\u000b\u001a\u00020\u0003:\u0002\b\u00042,\b\u0002\u0010\f\u001a&\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00100\r2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00132\f\b\u0003\u0010\u0014\u001a\u00020\u0003:\u0002\b\u00152\f\b\u0003\u0010\u0016\u001a\u00020\u0003:\u0002\b\u00152\f\b\u0003\u0010\u0017\u001a\u00020\u0003:\u0002\b\u00152\f\b\u0003\u0010\u0018\u001a\u00020\u0003:\u0002\b\u00152\f\b\u0003\u0010\u0019\u001a\u00020\u0003:\u0002\b\u001a2\f\b\u0003\u0010\u001b\u001a\u00020\u0003:\u0002\b\u001aHÆ\u0001J\u0014\u0010E\u001a\u00020\u000f2\b\u0010F\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010G\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010H\u001a\u00020\u0010HÖ\u0081\u0004R\u001b\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u001b\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001fR\u001b\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001fR\u001b\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001fR\u001b\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001fR\u001b\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001fR\u001b\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001fR5\u0010\f\u001a&\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00100\r¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u0011\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u001b\u0010\u0014\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0015¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001fR\u001b\u0010\u0016\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0015¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001fR\u001b\u0010\u0017\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0015¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001fR\u001b\u0010\u0018\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0015¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u001fR\u001b\u0010\u0019\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u001a¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u001fR\u001b\u0010\u001b\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u001a¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\u001f¨\u0006J"}, d2 = {"Lru/mrlargha/commonui/elements/hud/presentation/hud_screens/chicken_charge/ExpressSkin;", "", "roundFormatRes", "", "Landroidx/annotation/StringRes;", "roundInitialRes", "instructionIdleRes", "instructionMovingRes", "successTitleRes", "failTitleRes", "startDescriptionRes", "stopDescriptionRes", "summary", "Lkotlin/Function5;", "Landroid/content/Context;", "", "", "showMarkers", "resultContentAlpha", "", "resultSuccessColor", "Landroidx/annotation/ColorInt;", "resultFailColor", "actionStopBackgroundSecond", "actionStopBorder", "pointerIdleRes", "Landroidx/annotation/DrawableRes;", "pointerMovingRes", "<init>", "(IIIIIIIILkotlin/jvm/functions/Function5;ZFIIIIII)V", "getRoundFormatRes", "()I", "getRoundInitialRes", "getInstructionIdleRes", "getInstructionMovingRes", "getSuccessTitleRes", "getFailTitleRes", "getStartDescriptionRes", "getStopDescriptionRes", "getSummary", "()Lkotlin/jvm/functions/Function5;", "getShowMarkers", "()Z", "getResultContentAlpha", "()F", "getResultSuccessColor", "getResultFailColor", "getActionStopBackgroundSecond", "getActionStopBorder", "getPointerIdleRes", "getPointerMovingRes", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "equals", "other", "hashCode", "toString", "Companion", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ExpressSkin {
    public static final Companion Companion = new Companion(null);
    private static final ExpressSkin EXPRESS = new ExpressSkin(R.string.chicken_charge_express_round_format, R.string.chicken_charge_express_round_initial, R.string.chicken_charge_express_instruction, R.string.chicken_charge_express_instruction, R.string.chicken_charge_express_success, R.string.chicken_charge_express_fail, R.string.chicken_charge_express_start, R.string.chicken_charge_express_stop, new Function5() {
        @Override
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
            return ExpressSkin.EXPRESS$lambda$0((Context) obj, ((Boolean) obj2).booleanValue(), ((Integer) obj3).intValue(), ((Integer) obj4).intValue(), ((Integer) obj5).intValue());
        }
    }, true, 0.12f, Color.parseColor("#A5F3B2"), Color.parseColor("#F28489"), Color.parseColor("#D81C45"), Color.parseColor("#E2254E"), 0, 0, 98304, null);
    private static final ExpressSkin SOLDERING = new ExpressSkin(R.string.chicken_charge_solder_round_format, R.string.chicken_charge_solder_round_initial, R.string.chicken_charge_solder_instruction_idle, R.string.chicken_charge_solder_instruction_moving, R.string.chicken_charge_solder_success, R.string.chicken_charge_solder_fail, R.string.chicken_charge_solder_start, R.string.chicken_charge_solder_stop, new Function5() {
        @Override
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
            return ExpressSkin.SOLDERING$lambda$0((Context) obj, ((Boolean) obj2).booleanValue(), ((Integer) obj3).intValue(), ((Integer) obj4).intValue(), ((Integer) obj5).intValue());
        }
    }, false, 0.0f, Color.parseColor("#BFFF64"), Color.parseColor("#E83C3C"), Color.parseColor("#8D1A33"), Color.parseColor("#E2254E"), R.drawable.hud_chicken_charge_solder_pointer, R.drawable.hud_chicken_charge_solder_pointer_moving);
    private final int actionStopBackgroundSecond;
    private final int actionStopBorder;
    private final int failTitleRes;
    private final int instructionIdleRes;
    private final int instructionMovingRes;
    private final int pointerIdleRes;
    private final int pointerMovingRes;
    private final float resultContentAlpha;
    private final int resultFailColor;
    private final int resultSuccessColor;
    private final int roundFormatRes;
    private final int roundInitialRes;
    private final boolean showMarkers;
    private final int startDescriptionRes;
    private final int stopDescriptionRes;
    private final int successTitleRes;
    private final Function5<Context, Boolean, Integer, Integer, Integer, String> summary;

    public static ExpressSkin copy$default(ExpressSkin expressSkin, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, Function5 function5, boolean z, float f, int i9, int i10, int i11, int i12, int i13, int i14, int i15, Object obj) {
        int i16;
        int i17;
        int i18;
        ExpressSkin expressSkin2;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        Function5 function52;
        boolean z2;
        float f2;
        int i27;
        int i28;
        int i29;
        int i30 = (i15 & 1) != 0 ? expressSkin.roundFormatRes : i;
        int i31 = (i15 & 2) != 0 ? expressSkin.roundInitialRes : i2;
        int i32 = (i15 & 4) != 0 ? expressSkin.instructionIdleRes : i3;
        int i33 = (i15 & 8) != 0 ? expressSkin.instructionMovingRes : i4;
        int i34 = (i15 & 16) != 0 ? expressSkin.successTitleRes : i5;
        int i35 = (i15 & 32) != 0 ? expressSkin.failTitleRes : i6;
        int i36 = (i15 & 64) != 0 ? expressSkin.startDescriptionRes : i7;
        int i37 = (i15 & 128) != 0 ? expressSkin.stopDescriptionRes : i8;
        Function5 function53 = (i15 & 256) != 0 ? expressSkin.summary : function5;
        boolean z3 = (i15 & 512) != 0 ? expressSkin.showMarkers : z;
        float f3 = (i15 & 1024) != 0 ? expressSkin.resultContentAlpha : f;
        int i38 = (i15 & 2048) != 0 ? expressSkin.resultSuccessColor : i9;
        int i39 = (i15 & 4096) != 0 ? expressSkin.resultFailColor : i10;
        int i40 = (i15 & 8192) != 0 ? expressSkin.actionStopBackgroundSecond : i11;
        int i41 = i30;
        int i42 = (i15 & 16384) != 0 ? expressSkin.actionStopBorder : i12;
        int i43 = (i15 & 32768) != 0 ? expressSkin.pointerIdleRes : i13;
        if ((i15 & 65536) != 0) {
            i17 = i43;
            i16 = expressSkin.pointerMovingRes;
            i19 = i42;
            i20 = i31;
            i21 = i32;
            i22 = i33;
            i23 = i34;
            i24 = i35;
            i25 = i36;
            i26 = i37;
            function52 = function53;
            z2 = z3;
            f2 = f3;
            i27 = i38;
            i28 = i39;
            i29 = i40;
            i18 = i41;
            expressSkin2 = expressSkin;
        } else {
            i16 = i14;
            i17 = i43;
            i18 = i41;
            expressSkin2 = expressSkin;
            i19 = i42;
            i20 = i31;
            i21 = i32;
            i22 = i33;
            i23 = i34;
            i24 = i35;
            i25 = i36;
            i26 = i37;
            function52 = function53;
            z2 = z3;
            f2 = f3;
            i27 = i38;
            i28 = i39;
            i29 = i40;
        }
        return expressSkin2.copy(i18, i20, i21, i22, i23, i24, i25, i26, function52, z2, f2, i27, i28, i29, i19, i17, i16);
    }

    public final int component1() {
        return this.roundFormatRes;
    }

    public final boolean component10() {
        return this.showMarkers;
    }

    public final float component11() {
        return this.resultContentAlpha;
    }

    public final int component12() {
        return this.resultSuccessColor;
    }

    public final int component13() {
        return this.resultFailColor;
    }

    public final int component14() {
        return this.actionStopBackgroundSecond;
    }

    public final int component15() {
        return this.actionStopBorder;
    }

    public final int component16() {
        return this.pointerIdleRes;
    }

    public final int component17() {
        return this.pointerMovingRes;
    }

    public final int component2() {
        return this.roundInitialRes;
    }

    public final int component3() {
        return this.instructionIdleRes;
    }

    public final int component4() {
        return this.instructionMovingRes;
    }

    public final int component5() {
        return this.successTitleRes;
    }

    public final int component6() {
        return this.failTitleRes;
    }

    public final int component7() {
        return this.startDescriptionRes;
    }

    public final int component8() {
        return this.stopDescriptionRes;
    }

    public final Function5<Context, Boolean, Integer, Integer, Integer, String> component9() {
        return this.summary;
    }

    public final ExpressSkin copy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, Function5<? super Context, ? super Boolean, ? super Integer, ? super Integer, ? super Integer, String> summary, boolean z, float f, int i9, int i10, int i11, int i12, int i13, int i14) {
        Intrinsics.checkNotNullParameter(summary, "summary");
        return new ExpressSkin(i, i2, i3, i4, i5, i6, i7, i8, summary, z, f, i9, i10, i11, i12, i13, i14);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ExpressSkin) {
            ExpressSkin expressSkin = (ExpressSkin) obj;
            return this.roundFormatRes == expressSkin.roundFormatRes && this.roundInitialRes == expressSkin.roundInitialRes && this.instructionIdleRes == expressSkin.instructionIdleRes && this.instructionMovingRes == expressSkin.instructionMovingRes && this.successTitleRes == expressSkin.successTitleRes && this.failTitleRes == expressSkin.failTitleRes && this.startDescriptionRes == expressSkin.startDescriptionRes && this.stopDescriptionRes == expressSkin.stopDescriptionRes && Intrinsics.areEqual(this.summary, expressSkin.summary) && this.showMarkers == expressSkin.showMarkers && Float.compare(this.resultContentAlpha, expressSkin.resultContentAlpha) == 0 && this.resultSuccessColor == expressSkin.resultSuccessColor && this.resultFailColor == expressSkin.resultFailColor && this.actionStopBackgroundSecond == expressSkin.actionStopBackgroundSecond && this.actionStopBorder == expressSkin.actionStopBorder && this.pointerIdleRes == expressSkin.pointerIdleRes && this.pointerMovingRes == expressSkin.pointerMovingRes;
        }
        return false;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((Integer.hashCode(this.roundFormatRes) * 31) + Integer.hashCode(this.roundInitialRes)) * 31) + Integer.hashCode(this.instructionIdleRes)) * 31) + Integer.hashCode(this.instructionMovingRes)) * 31) + Integer.hashCode(this.successTitleRes)) * 31) + Integer.hashCode(this.failTitleRes)) * 31) + Integer.hashCode(this.startDescriptionRes)) * 31) + Integer.hashCode(this.stopDescriptionRes)) * 31) + this.summary.hashCode()) * 31) + Boolean.hashCode(this.showMarkers)) * 31) + Float.hashCode(this.resultContentAlpha)) * 31) + Integer.hashCode(this.resultSuccessColor)) * 31) + Integer.hashCode(this.resultFailColor)) * 31) + Integer.hashCode(this.actionStopBackgroundSecond)) * 31) + Integer.hashCode(this.actionStopBorder)) * 31) + Integer.hashCode(this.pointerIdleRes)) * 31) + Integer.hashCode(this.pointerMovingRes);
    }

    public String toString() {
        int i = this.roundFormatRes;
        int i2 = this.roundInitialRes;
        int i3 = this.instructionIdleRes;
        int i4 = this.instructionMovingRes;
        int i5 = this.successTitleRes;
        int i6 = this.failTitleRes;
        int i7 = this.startDescriptionRes;
        int i8 = this.stopDescriptionRes;
        Function5<Context, Boolean, Integer, Integer, Integer, String> function5 = this.summary;
        boolean z = this.showMarkers;
        float f = this.resultContentAlpha;
        int i9 = this.resultSuccessColor;
        int i10 = this.resultFailColor;
        int i11 = this.actionStopBackgroundSecond;
        int i12 = this.actionStopBorder;
        int i13 = this.pointerIdleRes;
        return "ExpressSkin(roundFormatRes=" + i + ", roundInitialRes=" + i2 + ", instructionIdleRes=" + i3 + ", instructionMovingRes=" + i4 + ", successTitleRes=" + i5 + ", failTitleRes=" + i6 + ", startDescriptionRes=" + i7 + ", stopDescriptionRes=" + i8 + ", summary=" + function5 + ", showMarkers=" + z + ", resultContentAlpha=" + f + ", resultSuccessColor=" + i9 + ", resultFailColor=" + i10 + ", actionStopBackgroundSecond=" + i11 + ", actionStopBorder=" + i12 + ", pointerIdleRes=" + i13 + ", pointerMovingRes=" + this.pointerMovingRes + ")";
    }

    public ExpressSkin(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, Function5<? super Context, ? super Boolean, ? super Integer, ? super Integer, ? super Integer, String> summary, boolean z, float f, int i9, int i10, int i11, int i12, int i13, int i14) {
        Intrinsics.checkNotNullParameter(summary, "summary");
        this.roundFormatRes = i;
        this.roundInitialRes = i2;
        this.instructionIdleRes = i3;
        this.instructionMovingRes = i4;
        this.successTitleRes = i5;
        this.failTitleRes = i6;
        this.startDescriptionRes = i7;
        this.stopDescriptionRes = i8;
        this.summary = summary;
        this.showMarkers = z;
        this.resultContentAlpha = f;
        this.resultSuccessColor = i9;
        this.resultFailColor = i10;
        this.actionStopBackgroundSecond = i11;
        this.actionStopBorder = i12;
        this.pointerIdleRes = i13;
        this.pointerMovingRes = i14;
    }

    public ExpressSkin(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, Function5 function5, boolean z, float f, int i9, int i10, int i11, int i12, int i13, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, i3, i4, i5, i6, i7, i8, function5, z, f, i9, i10, i11, i12, (i15 & 32768) != 0 ? 0 : i13, (i15 & 65536) != 0 ? 0 : i14);
    }

    public final int getRoundFormatRes() {
        return this.roundFormatRes;
    }

    public final int getRoundInitialRes() {
        return this.roundInitialRes;
    }

    public final int getInstructionIdleRes() {
        return this.instructionIdleRes;
    }

    public final int getInstructionMovingRes() {
        return this.instructionMovingRes;
    }

    public final int getSuccessTitleRes() {
        return this.successTitleRes;
    }

    public final int getFailTitleRes() {
        return this.failTitleRes;
    }

    public final int getStartDescriptionRes() {
        return this.startDescriptionRes;
    }

    public final int getStopDescriptionRes() {
        return this.stopDescriptionRes;
    }

    public final Function5<Context, Boolean, Integer, Integer, Integer, String> getSummary() {
        return this.summary;
    }

    public final boolean getShowMarkers() {
        return this.showMarkers;
    }

    public final float getResultContentAlpha() {
        return this.resultContentAlpha;
    }

    public final int getResultSuccessColor() {
        return this.resultSuccessColor;
    }

    public final int getResultFailColor() {
        return this.resultFailColor;
    }

    public final int getActionStopBackgroundSecond() {
        return this.actionStopBackgroundSecond;
    }

    public final int getActionStopBorder() {
        return this.actionStopBorder;
    }

    public final int getPointerIdleRes() {
        return this.pointerIdleRes;
    }

    public final int getPointerMovingRes() {
        return this.pointerMovingRes;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lru/mrlargha/commonui/elements/hud/presentation/hud_screens/chicken_charge/ExpressSkin$Companion;", "", "<init>", "()V", "EXPRESS", "Lru/mrlargha/commonui/elements/hud/presentation/hud_screens/chicken_charge/ExpressSkin;", "getEXPRESS", "()Lru/mrlargha/commonui/elements/hud/presentation/hud_screens/chicken_charge/ExpressSkin;", "SOLDERING", "getSOLDERING", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ExpressSkin getEXPRESS() {
            return ExpressSkin.EXPRESS;
        }

        public final ExpressSkin getSOLDERING() {
            return ExpressSkin.SOLDERING;
        }
    }

    static final String EXPRESS$lambda$0(Context context, boolean z, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (z && i2 > 0) {
            String string = context.getString(R.string.chicken_charge_express_success_summary, Integer.valueOf(i2), Integer.valueOf(i3));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        } else if (!z && i > 0 && i2 > 0) {
            String string2 = context.getString(R.string.chicken_charge_express_failure_summary, Integer.valueOf(i), Integer.valueOf(i2));
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        } else {
            String string3 = context.getString(R.string.chicken_charge_express_unknown_summary, Integer.valueOf(i3));
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            return string3;
        }
    }

    static final String SOLDERING$lambda$0(Context context, boolean z, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (i2 > 0) {
            String string = context.getString(R.string.chicken_charge_solder_summary, Integer.valueOf(z ? i2 : RangesKt.coerceIn(i, 0, i2)), Integer.valueOf(i2), Integer.valueOf(i3));
            Intrinsics.checkNotNull(string);
            return string;
        }
        String string2 = context.getString(R.string.chicken_charge_solder_unknown_summary, Integer.valueOf(i3));
        Intrinsics.checkNotNull(string2);
        return string2;
    }
}

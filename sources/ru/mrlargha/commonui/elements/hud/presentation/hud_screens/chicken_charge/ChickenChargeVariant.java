package ru.mrlargha.commonui.elements.hud.presentation.hud_screens.chicken_charge;

import android.graphics.Color;
import androidx.profileinstaller.ProfileVerifier;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ru.mrlargha.commonui.R;
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b0\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0082\b\u0018\u0000 I2\u00020\u0001:\u0001IBÿ\u0001\u0012\f\b\u0001\u0010\u0002\u001a\u00020\u0003:\u0002\b\u0004\u0012\f\b\u0001\u0010\u0005\u001a\u00020\u0003:\u0002\b\u0004\u0012\f\b\u0001\u0010\u0006\u001a\u00020\u0003:\u0002\b\u0004\u0012\f\b\u0001\u0010\u0007\u001a\u00020\u0003:\u0002\b\u0004\u0012\f\b\u0001\u0010\b\u001a\u00020\u0003:\u0002\b\u0004\u0012\f\b\u0001\u0010\t\u001a\u00020\u0003:\u0002\b\u0004\u0012\f\b\u0001\u0010\n\u001a\u00020\u0003:\u0002\b\u000b\u0012\f\b\u0001\u0010\f\u001a\u00020\u0003:\u0002\b\u000b\u0012\f\b\u0001\u0010\r\u001a\u00020\u0003:\u0002\b\u000b\u0012\f\b\u0001\u0010\u000e\u001a\u00020\u0003:\u0002\b\u000b\u0012\f\b\u0001\u0010\u000f\u001a\u00020\u0003:\u0002\b\u000b\u0012\f\b\u0001\u0010\u0010\u001a\u00020\u0003:\u0002\b\u0011\u0012\f\b\u0001\u0010\u0012\u001a\u00020\u0003:\u0002\b\u0011\u0012\f\b\u0001\u0010\u0013\u001a\u00020\u0003:\u0002\b\u0011\u0012\f\b\u0001\u0010\u0014\u001a\u00020\u0003:\u0002\b\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0017\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0017\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0017HÆ\u0003J\t\u0010@\u001a\u00020\u0017HÆ\u0003J\t\u0010A\u001a\u00020\u0017HÆ\u0003J\t\u0010B\u001a\u00020\u0017HÆ\u0003J\u0083\u0002\u0010C\u001a\u00020\u00002\f\b\u0003\u0010\u0002\u001a\u00020\u0003:\u0002\b\u00042\f\b\u0003\u0010\u0005\u001a\u00020\u0003:\u0002\b\u00042\f\b\u0003\u0010\u0006\u001a\u00020\u0003:\u0002\b\u00042\f\b\u0003\u0010\u0007\u001a\u00020\u0003:\u0002\b\u00042\f\b\u0003\u0010\b\u001a\u00020\u0003:\u0002\b\u00042\f\b\u0003\u0010\t\u001a\u00020\u0003:\u0002\b\u00042\f\b\u0003\u0010\n\u001a\u00020\u0003:\u0002\b\u000b2\f\b\u0003\u0010\f\u001a\u00020\u0003:\u0002\b\u000b2\f\b\u0003\u0010\r\u001a\u00020\u0003:\u0002\b\u000b2\f\b\u0003\u0010\u000e\u001a\u00020\u0003:\u0002\b\u000b2\f\b\u0003\u0010\u000f\u001a\u00020\u0003:\u0002\b\u000b2\f\b\u0003\u0010\u0010\u001a\u00020\u0003:\u0002\b\u00112\f\b\u0003\u0010\u0012\u001a\u00020\u0003:\u0002\b\u00112\f\b\u0003\u0010\u0013\u001a\u00020\u0003:\u0002\b\u00112\f\b\u0003\u0010\u0014\u001a\u00020\u0003:\u0002\b\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u0017HÆ\u0001J\u0014\u0010D\u001a\u00020\u00172\b\u0010E\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010F\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010G\u001a\u00020HHÖ\u0081\u0004R\u001b\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u001b\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u001b\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001eR\u001b\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001eR\u001b\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001eR\u001b\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001eR\u001b\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u000b¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001eR\u001b\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u000b¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001eR\u001b\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u000b¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001eR\u001b\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u000b¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001eR\u001b\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u000b¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001eR\u001b\u0010\u0010\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0011¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001eR\u001b\u0010\u0012\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0011¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001eR\u001b\u0010\u0013\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0011¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001eR\u001b\u0010\u0014\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0015¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001eR\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0011\u0010\u0018\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b/\u0010.R\u0011\u0010\u0019\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010.R\u0011\u0010\u001a\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010.¨\u0006J"}, d2 = {"Lru/mrlargha/commonui/elements/hud/presentation/hud_screens/chicken_charge/ChickenChargeVariant;", "", "titleRes", "", "Landroidx/annotation/DrawableRes;", "mainBgRes", "finalBgRes", "playerGifRes", "opponentGifRes", "sideImageRes", "mainBgHeightRes", "Landroidx/annotation/DimenRes;", "finalBgHeightRes", "sideWidthRes", "sideHeightRes", "sideMarginRes", "waitingYourTurnTextRes", "Landroidx/annotation/StringRes;", "successTextRes", "failTextRes", "progressColor", "Landroidx/annotation/ColorInt;", "showSecondPlayer", "", "playerIconAboveArrow", "isExpressTest", "isSoldering", "<init>", "(IIIIIIIIIIIIIIIZZZZ)V", "getTitleRes", "()I", "getMainBgRes", "getFinalBgRes", "getPlayerGifRes", "getOpponentGifRes", "getSideImageRes", "getMainBgHeightRes", "getFinalBgHeightRes", "getSideWidthRes", "getSideHeightRes", "getSideMarginRes", "getWaitingYourTurnTextRes", "getSuccessTextRes", "getFailTextRes", "getProgressColor", "getShowSecondPlayer", "()Z", "getPlayerIconAboveArrow", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "copy", "equals", "other", "hashCode", "toString", "", "Companion", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
final class ChickenChargeVariant {
    public static final Companion Companion = new Companion(null);
    private final int failTextRes;
    private final int finalBgHeightRes;
    private final int finalBgRes;
    private final boolean isExpressTest;
    private final boolean isSoldering;
    private final int mainBgHeightRes;
    private final int mainBgRes;
    private final int opponentGifRes;
    private final int playerGifRes;
    private final boolean playerIconAboveArrow;
    private final int progressColor;
    private final boolean showSecondPlayer;
    private final int sideHeightRes;
    private final int sideImageRes;
    private final int sideMarginRes;
    private final int sideWidthRes;
    private final int successTextRes;
    private final int titleRes;
    private final int waitingYourTurnTextRes;

    public static ChickenChargeVariant copy$default(ChickenChargeVariant chickenChargeVariant, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, boolean z, boolean z2, boolean z3, boolean z4, int i16, Object obj) {
        boolean z5;
        boolean z6;
        int i17 = (i16 & 1) != 0 ? chickenChargeVariant.titleRes : i;
        int i18 = (i16 & 2) != 0 ? chickenChargeVariant.mainBgRes : i2;
        int i19 = (i16 & 4) != 0 ? chickenChargeVariant.finalBgRes : i3;
        int i20 = (i16 & 8) != 0 ? chickenChargeVariant.playerGifRes : i4;
        int i21 = (i16 & 16) != 0 ? chickenChargeVariant.opponentGifRes : i5;
        int i22 = (i16 & 32) != 0 ? chickenChargeVariant.sideImageRes : i6;
        int i23 = (i16 & 64) != 0 ? chickenChargeVariant.mainBgHeightRes : i7;
        int i24 = (i16 & 128) != 0 ? chickenChargeVariant.finalBgHeightRes : i8;
        int i25 = (i16 & 256) != 0 ? chickenChargeVariant.sideWidthRes : i9;
        int i26 = (i16 & 512) != 0 ? chickenChargeVariant.sideHeightRes : i10;
        int i27 = (i16 & 1024) != 0 ? chickenChargeVariant.sideMarginRes : i11;
        int i28 = (i16 & 2048) != 0 ? chickenChargeVariant.waitingYourTurnTextRes : i12;
        int i29 = (i16 & 4096) != 0 ? chickenChargeVariant.successTextRes : i13;
        int i30 = (i16 & 8192) != 0 ? chickenChargeVariant.failTextRes : i14;
        int i31 = i17;
        int i32 = (i16 & 16384) != 0 ? chickenChargeVariant.progressColor : i15;
        boolean z7 = (i16 & 32768) != 0 ? chickenChargeVariant.showSecondPlayer : z;
        boolean z8 = (i16 & 65536) != 0 ? chickenChargeVariant.playerIconAboveArrow : z2;
        boolean z9 = (i16 & 131072) != 0 ? chickenChargeVariant.isExpressTest : z3;
        if ((i16 & 262144) != 0) {
            z6 = z9;
            z5 = chickenChargeVariant.isSoldering;
        } else {
            z5 = z4;
            z6 = z9;
        }
        return chickenChargeVariant.copy(i31, i18, i19, i20, i21, i22, i23, i24, i25, i26, i27, i28, i29, i30, i32, z7, z8, z6, z5);
    }

    public final int component1() {
        return this.titleRes;
    }

    public final int component10() {
        return this.sideHeightRes;
    }

    public final int component11() {
        return this.sideMarginRes;
    }

    public final int component12() {
        return this.waitingYourTurnTextRes;
    }

    public final int component13() {
        return this.successTextRes;
    }

    public final int component14() {
        return this.failTextRes;
    }

    public final int component15() {
        return this.progressColor;
    }

    public final boolean component16() {
        return this.showSecondPlayer;
    }

    public final boolean component17() {
        return this.playerIconAboveArrow;
    }

    public final boolean component18() {
        return this.isExpressTest;
    }

    public final boolean component19() {
        return this.isSoldering;
    }

    public final int component2() {
        return this.mainBgRes;
    }

    public final int component3() {
        return this.finalBgRes;
    }

    public final int component4() {
        return this.playerGifRes;
    }

    public final int component5() {
        return this.opponentGifRes;
    }

    public final int component6() {
        return this.sideImageRes;
    }

    public final int component7() {
        return this.mainBgHeightRes;
    }

    public final int component8() {
        return this.finalBgHeightRes;
    }

    public final int component9() {
        return this.sideWidthRes;
    }

    public final ChickenChargeVariant copy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, boolean z, boolean z2, boolean z3, boolean z4) {
        return new ChickenChargeVariant(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, z, z2, z3, z4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ChickenChargeVariant) {
            ChickenChargeVariant chickenChargeVariant = (ChickenChargeVariant) obj;
            return this.titleRes == chickenChargeVariant.titleRes && this.mainBgRes == chickenChargeVariant.mainBgRes && this.finalBgRes == chickenChargeVariant.finalBgRes && this.playerGifRes == chickenChargeVariant.playerGifRes && this.opponentGifRes == chickenChargeVariant.opponentGifRes && this.sideImageRes == chickenChargeVariant.sideImageRes && this.mainBgHeightRes == chickenChargeVariant.mainBgHeightRes && this.finalBgHeightRes == chickenChargeVariant.finalBgHeightRes && this.sideWidthRes == chickenChargeVariant.sideWidthRes && this.sideHeightRes == chickenChargeVariant.sideHeightRes && this.sideMarginRes == chickenChargeVariant.sideMarginRes && this.waitingYourTurnTextRes == chickenChargeVariant.waitingYourTurnTextRes && this.successTextRes == chickenChargeVariant.successTextRes && this.failTextRes == chickenChargeVariant.failTextRes && this.progressColor == chickenChargeVariant.progressColor && this.showSecondPlayer == chickenChargeVariant.showSecondPlayer && this.playerIconAboveArrow == chickenChargeVariant.playerIconAboveArrow && this.isExpressTest == chickenChargeVariant.isExpressTest && this.isSoldering == chickenChargeVariant.isSoldering;
        }
        return false;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((Integer.hashCode(this.titleRes) * 31) + Integer.hashCode(this.mainBgRes)) * 31) + Integer.hashCode(this.finalBgRes)) * 31) + Integer.hashCode(this.playerGifRes)) * 31) + Integer.hashCode(this.opponentGifRes)) * 31) + Integer.hashCode(this.sideImageRes)) * 31) + Integer.hashCode(this.mainBgHeightRes)) * 31) + Integer.hashCode(this.finalBgHeightRes)) * 31) + Integer.hashCode(this.sideWidthRes)) * 31) + Integer.hashCode(this.sideHeightRes)) * 31) + Integer.hashCode(this.sideMarginRes)) * 31) + Integer.hashCode(this.waitingYourTurnTextRes)) * 31) + Integer.hashCode(this.successTextRes)) * 31) + Integer.hashCode(this.failTextRes)) * 31) + Integer.hashCode(this.progressColor)) * 31) + Boolean.hashCode(this.showSecondPlayer)) * 31) + Boolean.hashCode(this.playerIconAboveArrow)) * 31) + Boolean.hashCode(this.isExpressTest)) * 31) + Boolean.hashCode(this.isSoldering);
    }

    public String toString() {
        int i = this.titleRes;
        int i2 = this.mainBgRes;
        int i3 = this.finalBgRes;
        int i4 = this.playerGifRes;
        int i5 = this.opponentGifRes;
        int i6 = this.sideImageRes;
        int i7 = this.mainBgHeightRes;
        int i8 = this.finalBgHeightRes;
        int i9 = this.sideWidthRes;
        int i10 = this.sideHeightRes;
        int i11 = this.sideMarginRes;
        int i12 = this.waitingYourTurnTextRes;
        int i13 = this.successTextRes;
        int i14 = this.failTextRes;
        int i15 = this.progressColor;
        boolean z = this.showSecondPlayer;
        boolean z2 = this.playerIconAboveArrow;
        boolean z3 = this.isExpressTest;
        return "ChickenChargeVariant(titleRes=" + i + ", mainBgRes=" + i2 + ", finalBgRes=" + i3 + ", playerGifRes=" + i4 + ", opponentGifRes=" + i5 + ", sideImageRes=" + i6 + ", mainBgHeightRes=" + i7 + ", finalBgHeightRes=" + i8 + ", sideWidthRes=" + i9 + ", sideHeightRes=" + i10 + ", sideMarginRes=" + i11 + ", waitingYourTurnTextRes=" + i12 + ", successTextRes=" + i13 + ", failTextRes=" + i14 + ", progressColor=" + i15 + ", showSecondPlayer=" + z + ", playerIconAboveArrow=" + z2 + ", isExpressTest=" + z3 + ", isSoldering=" + this.isSoldering + ")";
    }

    public ChickenChargeVariant(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, boolean z, boolean z2, boolean z3, boolean z4) {
        this.titleRes = i;
        this.mainBgRes = i2;
        this.finalBgRes = i3;
        this.playerGifRes = i4;
        this.opponentGifRes = i5;
        this.sideImageRes = i6;
        this.mainBgHeightRes = i7;
        this.finalBgHeightRes = i8;
        this.sideWidthRes = i9;
        this.sideHeightRes = i10;
        this.sideMarginRes = i11;
        this.waitingYourTurnTextRes = i12;
        this.successTextRes = i13;
        this.failTextRes = i14;
        this.progressColor = i15;
        this.showSecondPlayer = z;
        this.playerIconAboveArrow = z2;
        this.isExpressTest = z3;
        this.isSoldering = z4;
    }

    public ChickenChargeVariant(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, boolean z, boolean z2, boolean z3, boolean z4, int i16, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, z, (i16 & 65536) != 0 ? false : z2, (i16 & 131072) != 0 ? false : z3, (i16 & 262144) != 0 ? false : z4);
    }

    public final int getTitleRes() {
        return this.titleRes;
    }

    public final int getMainBgRes() {
        return this.mainBgRes;
    }

    public final int getFinalBgRes() {
        return this.finalBgRes;
    }

    public final int getPlayerGifRes() {
        return this.playerGifRes;
    }

    public final int getOpponentGifRes() {
        return this.opponentGifRes;
    }

    public final int getSideImageRes() {
        return this.sideImageRes;
    }

    public final int getMainBgHeightRes() {
        return this.mainBgHeightRes;
    }

    public final int getFinalBgHeightRes() {
        return this.finalBgHeightRes;
    }

    public final int getSideWidthRes() {
        return this.sideWidthRes;
    }

    public final int getSideHeightRes() {
        return this.sideHeightRes;
    }

    public final int getSideMarginRes() {
        return this.sideMarginRes;
    }

    public final int getWaitingYourTurnTextRes() {
        return this.waitingYourTurnTextRes;
    }

    public final int getSuccessTextRes() {
        return this.successTextRes;
    }

    public final int getFailTextRes() {
        return this.failTextRes;
    }

    public final int getProgressColor() {
        return this.progressColor;
    }

    public final boolean getShowSecondPlayer() {
        return this.showSecondPlayer;
    }

    public final boolean getPlayerIconAboveArrow() {
        return this.playerIconAboveArrow;
    }

    public final boolean isExpressTest() {
        return this.isExpressTest;
    }

    public final boolean isSoldering() {
        return this.isSoldering;
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\b\u0010\b\u001a\u00020\u0005H\u0002J\b\u0010\t\u001a\u00020\u0005H\u0002J\b\u0010\n\u001a\u00020\u0005H\u0002J\b\u0010\u000b\u001a\u00020\u0005H\u0002J\b\u0010\f\u001a\u00020\u0005H\u0002J\b\u0010\r\u001a\u00020\u0005H\u0002¨\u0006\u000e"}, d2 = {"Lru/mrlargha/commonui/elements/hud/presentation/hud_screens/chicken_charge/ChickenChargeVariant$Companion;", "", "<init>", "()V", "fromType", "Lru/mrlargha/commonui/elements/hud/presentation/hud_screens/chicken_charge/ChickenChargeVariant;", "type", "", "chicken", "sawmill", "hay", "safe", "extinguisher", "expressTest", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ChickenChargeVariant fromType(int i) {
            switch (i) {
                case 1:
                    return sawmill();
                case 2:
                    return hay();
                case 3:
                    return safe();
                case 4:
                    return extinguisher();
                case 5:
                    return expressTest();
                case 6:
                    return ChickenChargeVariant.copy$default(expressTest(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, false, false, false, true, 262143, null);
                default:
                    return chicken();
            }
        }

        private final ChickenChargeVariant chicken() {
            return new ChickenChargeVariant(R.drawable.hud_element_chicken_charging_bg_text, R.drawable.hud_element_chicken_charging_bg_main, R.drawable.hud_element_chicken_charge_final_bg, R.drawable.hud_chicken_charge, R.drawable.hud_chicken_charge_game_target2_ic, R.drawable.hud_element_chicken_charging_bg_left, R.dimen._118sdp, R.dimen._118sdp, R.dimen._140sdp, R.dimen._140sdp, R.dimen._130sdp, R.string.chicken_charge_waiting_your_turn, R.string.chicken_charge_success, R.string.chicken_charge_fail, Color.parseColor("#AA5A34B1"), true, false, false, false, 458752, null);
        }

        private final ChickenChargeVariant sawmill() {
            return new ChickenChargeVariant(R.drawable.hud_element_chicken_charging_bg_text_sawmill, R.drawable.hud_element_chicken_charging_bg_main_sawmill, R.drawable.hud_element_chicken_charge_final_bg_sawmill, R.drawable.hud_chicken_charge_saw, R.drawable.hud_chicken_charge_saw, R.drawable.hud_element_chicken_charging_bg_left_sawmill, R.dimen._118sdp, R.dimen._118sdp, R.dimen._140sdp, R.dimen._140sdp, R.dimen._170sdp, R.string.chicken_charge_sawmill_waiting_your_turn, R.string.chicken_charge_sawmill_success, R.string.chicken_charge_sawmill_fail, Color.parseColor("#AAA97950"), true, false, false, false, 458752, null);
        }

        private final ChickenChargeVariant hay() {
            return new ChickenChargeVariant(R.drawable.hud_element_chicken_charging_bg_text_hay, R.drawable.hud_element_chicken_charging_bg_main_hay, R.drawable.hud_element_chicken_charging_bg_main_hay, R.drawable.hud_chicken_charge_hay, R.drawable.hud_chicken_charge_hay, R.drawable.hud_element_chicken_charging_bg_left_hay, R.dimen._86sdp, R.dimen._86sdp, R.dimen._100sdp, R.dimen._100sdp, R.dimen._150sdp, 0, R.string.chicken_charge_hay_success, R.string.chicken_charge_hay_fail, Color.parseColor("#B17634"), false, false, false, false, 458752, null);
        }

        private final ChickenChargeVariant safe() {
            return new ChickenChargeVariant(R.drawable.hud_element_chicken_charging_bg_text_safe, R.drawable.hud_element_chicken_charging_bg_main_safe, R.drawable.hud_element_chicken_charging_bg_main_safe, R.drawable.hud_chicken_charge_safe, R.drawable.hud_chicken_charge_safe, R.drawable.hud_element_chicken_charging_bg_left_safe, R.dimen._86sdp, R.dimen._86sdp, R.dimen._105sdp, R.dimen._122sdp, R.dimen._150sdp, 0, R.string.chicken_charge_safe_success, R.string.chicken_charge_safe_fail, Color.parseColor("#AA168FA0"), false, false, false, false, 458752, null);
        }

        private final ChickenChargeVariant extinguisher() {
            return new ChickenChargeVariant(R.drawable.hud_element_chicken_charging_bg_text_extinguisher, R.drawable.hud_element_chicken_charging_bg_main_extinguisher, R.drawable.hud_element_chicken_charging_bg_main_extinguisher, R.drawable.hud_chicken_charge_extinguisher, R.drawable.hud_chicken_charge_extinguisher, R.drawable.hud_element_chicken_charging_bg_left_extinguisher, R.dimen._86sdp, R.dimen._86sdp, R.dimen._140sdp, R.dimen._120sdp, R.dimen._150sdp, 0, R.string.chicken_charge_extinguisher_success, R.string.chicken_charge_extinguisher_fail, Color.parseColor("#AA7C1B2E"), false, true, false, false, 393216, null);
        }

        private final ChickenChargeVariant expressTest() {
            return new ChickenChargeVariant(0, 0, 0, 0, 0, 0, R.dimen._98sdp, R.dimen._98sdp, R.dimen._142sdp, R.dimen._106sdp, R.dimen._160sdp, 0, R.string.chicken_charge_express_success, R.string.chicken_charge_express_fail, 0, false, false, true, false, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_NO_PROFILE_EMBEDDED, null);
        }
    }
}

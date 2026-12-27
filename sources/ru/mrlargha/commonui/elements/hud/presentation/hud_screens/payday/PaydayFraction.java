package ru.mrlargha.commonui.elements.hud.presentation.hud_screens.payday;

import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0006HÆ\u0003J\t\u0010$\u001a\u00020\bHÆ\u0003J\u0010\u0010%\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0019J\t\u0010&\u001a\u00020\bHÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003JV\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010)J\u0014\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010-\u001a\u00020\bHÖ\u0081\u0004J\n\u0010.\u001a\u00020\u0003HÖ\u0081\u0004R%\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0002¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R%\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R%\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004\u0092\u0002\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R%\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004\u0092\u0002\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R)\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004\u0092\u0002\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\t¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R%\u0010\u000b\u001a\u00020\b8\u0006X\u0087\u0004\u0092\u0002\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R%\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001d¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0010R\u0011\u0010\u001e\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006/"}, d2 = {"Lru/mrlargha/commonui/elements/hud/presentation/hud_screens/payday/PaydayFraction;", "", RemoteConfigConstants.ResponseFieldKey.STATE, "", "name", "income", "", "percent", "", "percentFloat", "", "multiplier", "debuffType", "<init>", "(Ljava/lang/String;Ljava/lang/String;JILjava/lang/Float;ILjava/lang/String;)V", "getState", "()Ljava/lang/String;", "Lcom/google/gson/annotations/SerializedName;", "value", "getName", "getIncome", "()J", "getPercent", "()I", "getPercentFloat", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getMultiplier", "getDebuffType", "g_debuff_strType", "actualPercent", "getActualPercent", "()F", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;JILjava/lang/Float;ILjava/lang/String;)Lru/mrlargha/commonui/elements/hud/presentation/hud_screens/payday/PaydayFraction;", "equals", "", "other", "hashCode", "toString", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class PaydayFraction {
    @SerializedName("g_debuff_strType")
    private final String debuffType;
    @SerializedName("income")
    private final long income;
    @SerializedName("multiplier")
    private final int multiplier;
    @SerializedName("name")
    private final String name;
    @SerializedName("percent")
    private final int percent;
    @SerializedName("percentFloat")
    private final Float percentFloat;
    @SerializedName(RemoteConfigConstants.ResponseFieldKey.STATE)
    private final String state;

    public PaydayFraction() {
        this(null, null, 0L, 0, null, 0, null, 127, null);
    }

    public static PaydayFraction copy$default(PaydayFraction paydayFraction, String str, String str2, long j, int i, Float f, int i2, String str3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = paydayFraction.state;
        }
        if ((i3 & 2) != 0) {
            str2 = paydayFraction.name;
        }
        if ((i3 & 4) != 0) {
            j = paydayFraction.income;
        }
        if ((i3 & 8) != 0) {
            i = paydayFraction.percent;
        }
        if ((i3 & 16) != 0) {
            f = paydayFraction.percentFloat;
        }
        if ((i3 & 32) != 0) {
            i2 = paydayFraction.multiplier;
        }
        if ((i3 & 64) != 0) {
            str3 = paydayFraction.debuffType;
        }
        long j2 = j;
        return paydayFraction.copy(str, str2, j2, i, f, i2, str3);
    }

    public final String component1() {
        return this.state;
    }

    public final String component2() {
        return this.name;
    }

    public final long component3() {
        return this.income;
    }

    public final int component4() {
        return this.percent;
    }

    public final Float component5() {
        return this.percentFloat;
    }

    public final int component6() {
        return this.multiplier;
    }

    public final String component7() {
        return this.debuffType;
    }

    public final PaydayFraction copy(String state, String name, long j, int i, Float f, int i2, String debuffType) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(debuffType, "debuffType");
        return new PaydayFraction(state, name, j, i, f, i2, debuffType);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PaydayFraction) {
            PaydayFraction paydayFraction = (PaydayFraction) obj;
            return Intrinsics.areEqual(this.state, paydayFraction.state) && Intrinsics.areEqual(this.name, paydayFraction.name) && this.income == paydayFraction.income && this.percent == paydayFraction.percent && Intrinsics.areEqual((Object) this.percentFloat, (Object) paydayFraction.percentFloat) && this.multiplier == paydayFraction.multiplier && Intrinsics.areEqual(this.debuffType, paydayFraction.debuffType);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((((((this.state.hashCode() * 31) + this.name.hashCode()) * 31) + Long.hashCode(this.income)) * 31) + Integer.hashCode(this.percent)) * 31;
        Float f = this.percentFloat;
        return ((((hashCode + (f == null ? 0 : f.hashCode())) * 31) + Integer.hashCode(this.multiplier)) * 31) + this.debuffType.hashCode();
    }

    public String toString() {
        String str = this.state;
        String str2 = this.name;
        long j = this.income;
        int i = this.percent;
        Float f = this.percentFloat;
        int i2 = this.multiplier;
        return "PaydayFraction(state=" + str + ", name=" + str2 + ", income=" + j + ", percent=" + i + ", percentFloat=" + f + ", multiplier=" + i2 + ", debuffType=" + this.debuffType + ")";
    }

    public PaydayFraction(String state, String name, long j, int i, Float f, int i2, String debuffType) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(debuffType, "debuffType");
        this.state = state;
        this.name = name;
        this.income = j;
        this.percent = i;
        this.percentFloat = f;
        this.multiplier = i2;
        this.debuffType = debuffType;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PaydayFraction(java.lang.String r3, java.lang.String r4, long r5, int r7, java.lang.Float r8, int r9, java.lang.String r10, int r11, kotlin.jvm.internal.DefaultConstructorMarker r12) {
        /*
            r2 = this;
            r12 = r11 & 1
            if (r12 == 0) goto L6
            java.lang.String r3 = "noFraction"
        L6:
            r12 = r11 & 2
            java.lang.String r0 = ""
            if (r12 == 0) goto Ld
            r4 = r0
        Ld:
            r12 = r11 & 4
            if (r12 == 0) goto L13
            r5 = 0
        L13:
            r12 = r11 & 8
            r1 = 0
            if (r12 == 0) goto L19
            r7 = r1
        L19:
            r12 = r11 & 16
            if (r12 == 0) goto L1e
            r8 = 0
        L1e:
            r12 = r11 & 32
            if (r12 == 0) goto L23
            r9 = r1
        L23:
            r11 = r11 & 64
            if (r11 == 0) goto L2c
            r12 = r0
            r10 = r8
            r11 = r9
            r9 = r7
            goto L30
        L2c:
            r12 = r10
            r11 = r9
            r9 = r7
            r10 = r8
        L30:
            r7 = r5
            r5 = r3
            r6 = r4
            r4 = r2
            r4.<init>(r5, r6, r7, r9, r10, r11, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.commonui.elements.hud.presentation.hud_screens.payday.PaydayFraction.<init>(java.lang.String, java.lang.String, long, int, java.lang.Float, int, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    public final String getState() {
        return this.state;
    }

    public final String getName() {
        return this.name;
    }

    public final long getIncome() {
        return this.income;
    }

    public final int getPercent() {
        return this.percent;
    }

    public final Float getPercentFloat() {
        return this.percentFloat;
    }

    public final int getMultiplier() {
        return this.multiplier;
    }

    public final String getDebuffType() {
        return this.debuffType;
    }

    public final float getActualPercent() {
        Float f = this.percentFloat;
        return f != null ? f.floatValue() : this.percent;
    }
}

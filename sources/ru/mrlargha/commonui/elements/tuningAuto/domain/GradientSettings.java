package ru.mrlargha.commonui.elements.tuningAuto.domain;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J2\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0005HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u0019"}, d2 = {"Lru/mrlargha/commonui/elements/tuningAuto/domain/GradientSettings;", "", "component", "", "color1", "", "color2", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "getComponent", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getColor1", "()Ljava/lang/String;", "getColor2", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lru/mrlargha/commonui/elements/tuningAuto/domain/GradientSettings;", "equals", "", "other", "hashCode", "toString", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class GradientSettings {
    private final String color1;
    private final String color2;
    private final Integer component;

    public static GradientSettings copy$default(GradientSettings gradientSettings, Integer num, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            num = gradientSettings.component;
        }
        if ((i & 2) != 0) {
            str = gradientSettings.color1;
        }
        if ((i & 4) != 0) {
            str2 = gradientSettings.color2;
        }
        return gradientSettings.copy(num, str, str2);
    }

    public final Integer component1() {
        return this.component;
    }

    public final String component2() {
        return this.color1;
    }

    public final String component3() {
        return this.color2;
    }

    public final GradientSettings copy(Integer num, String str, String str2) {
        return new GradientSettings(num, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GradientSettings) {
            GradientSettings gradientSettings = (GradientSettings) obj;
            return Intrinsics.areEqual(this.component, gradientSettings.component) && Intrinsics.areEqual(this.color1, gradientSettings.color1) && Intrinsics.areEqual(this.color2, gradientSettings.color2);
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.component;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.color1;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.color2;
        return hashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        Integer num = this.component;
        String str = this.color1;
        return "GradientSettings(component=" + num + ", color1=" + str + ", color2=" + this.color2 + ")";
    }

    public GradientSettings(Integer num, String str, String str2) {
        this.component = num;
        this.color1 = str;
        this.color2 = str2;
    }

    public final Integer getComponent() {
        return this.component;
    }

    public final String getColor1() {
        return this.color1;
    }

    public final String getColor2() {
        return this.color2;
    }
}

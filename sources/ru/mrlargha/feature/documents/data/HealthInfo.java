package ru.mrlargha.feature.documents.data;

import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0006HÆ\u0003J\t\u0010#\u001a\u00020\u0006HÆ\u0003J\t\u0010$\u001a\u00020\u0006HÆ\u0003J\t\u0010%\u001a\u00020\u0006HÆ\u0003J\t\u0010&\u001a\u00020\u0006HÆ\u0003J\t\u0010'\u001a\u00020\u0006HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u000fHÆ\u0003Jy\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÆ\u0001J\u0014\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010/\u001a\u00020\u0003HÖ\u0081\u0004J\n\u00100\u001a\u00020\u0006HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0011\u0010\n\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0013R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u00061"}, d2 = {"Lru/mrlargha/feature/documents/data/HealthInfo;", "", ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "", "not", "name", "", "skin_image_url", RemoteConfigConstants.ResponseFieldKey.STATE, "med_card_time", "zavisimost", "health_insurance", "flu_vaccine_seconds", "med_osmotr_progress", "demorgan", "Lru/mrlargha/feature/documents/data/Demorgan;", "<init>", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILru/mrlargha/feature/documents/data/Demorgan;)V", "getType", "()I", "getNot", "getName", "()Ljava/lang/String;", "getSkin_image_url", "getState", "getMed_card_time", "getZavisimost", "getHealth_insurance", "getFlu_vaccine_seconds", "getMed_osmotr_progress", "getDemorgan", "()Lru/mrlargha/feature/documents/data/Demorgan;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "", "other", "hashCode", "toString", "documents"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class HealthInfo {
    private final Demorgan demorgan;
    private final int flu_vaccine_seconds;
    private final String health_insurance;
    private final String med_card_time;
    private final int med_osmotr_progress;
    private final String name;
    private final int not;
    private final String skin_image_url;
    private final String state;
    private final int type;
    private final String zavisimost;

    public static HealthInfo copy$default(HealthInfo healthInfo, int i, int i2, String str, String str2, String str3, String str4, String str5, String str6, int i3, int i4, Demorgan demorgan, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = healthInfo.type;
        }
        if ((i5 & 2) != 0) {
            i2 = healthInfo.not;
        }
        if ((i5 & 4) != 0) {
            str = healthInfo.name;
        }
        if ((i5 & 8) != 0) {
            str2 = healthInfo.skin_image_url;
        }
        if ((i5 & 16) != 0) {
            str3 = healthInfo.state;
        }
        if ((i5 & 32) != 0) {
            str4 = healthInfo.med_card_time;
        }
        if ((i5 & 64) != 0) {
            str5 = healthInfo.zavisimost;
        }
        if ((i5 & 128) != 0) {
            str6 = healthInfo.health_insurance;
        }
        if ((i5 & 256) != 0) {
            i3 = healthInfo.flu_vaccine_seconds;
        }
        if ((i5 & 512) != 0) {
            i4 = healthInfo.med_osmotr_progress;
        }
        if ((i5 & 1024) != 0) {
            demorgan = healthInfo.demorgan;
        }
        int i6 = i4;
        Demorgan demorgan2 = demorgan;
        String str7 = str6;
        int i7 = i3;
        String str8 = str4;
        String str9 = str5;
        String str10 = str3;
        String str11 = str;
        return healthInfo.copy(i, i2, str11, str2, str10, str8, str9, str7, i7, i6, demorgan2);
    }

    public final int component1() {
        return this.type;
    }

    public final int component10() {
        return this.med_osmotr_progress;
    }

    public final Demorgan component11() {
        return this.demorgan;
    }

    public final int component2() {
        return this.not;
    }

    public final String component3() {
        return this.name;
    }

    public final String component4() {
        return this.skin_image_url;
    }

    public final String component5() {
        return this.state;
    }

    public final String component6() {
        return this.med_card_time;
    }

    public final String component7() {
        return this.zavisimost;
    }

    public final String component8() {
        return this.health_insurance;
    }

    public final int component9() {
        return this.flu_vaccine_seconds;
    }

    public final HealthInfo copy(int i, int i2, String name, String skin_image_url, String state, String med_card_time, String zavisimost, String health_insurance, int i3, int i4, Demorgan demorgan) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(skin_image_url, "skin_image_url");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(med_card_time, "med_card_time");
        Intrinsics.checkNotNullParameter(zavisimost, "zavisimost");
        Intrinsics.checkNotNullParameter(health_insurance, "health_insurance");
        return new HealthInfo(i, i2, name, skin_image_url, state, med_card_time, zavisimost, health_insurance, i3, i4, demorgan);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof HealthInfo) {
            HealthInfo healthInfo = (HealthInfo) obj;
            return this.type == healthInfo.type && this.not == healthInfo.not && Intrinsics.areEqual(this.name, healthInfo.name) && Intrinsics.areEqual(this.skin_image_url, healthInfo.skin_image_url) && Intrinsics.areEqual(this.state, healthInfo.state) && Intrinsics.areEqual(this.med_card_time, healthInfo.med_card_time) && Intrinsics.areEqual(this.zavisimost, healthInfo.zavisimost) && Intrinsics.areEqual(this.health_insurance, healthInfo.health_insurance) && this.flu_vaccine_seconds == healthInfo.flu_vaccine_seconds && this.med_osmotr_progress == healthInfo.med_osmotr_progress && Intrinsics.areEqual(this.demorgan, healthInfo.demorgan);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((((((((((((((((((Integer.hashCode(this.type) * 31) + Integer.hashCode(this.not)) * 31) + this.name.hashCode()) * 31) + this.skin_image_url.hashCode()) * 31) + this.state.hashCode()) * 31) + this.med_card_time.hashCode()) * 31) + this.zavisimost.hashCode()) * 31) + this.health_insurance.hashCode()) * 31) + Integer.hashCode(this.flu_vaccine_seconds)) * 31) + Integer.hashCode(this.med_osmotr_progress)) * 31;
        Demorgan demorgan = this.demorgan;
        return hashCode + (demorgan == null ? 0 : demorgan.hashCode());
    }

    public String toString() {
        int i = this.type;
        int i2 = this.not;
        String str = this.name;
        String str2 = this.skin_image_url;
        String str3 = this.state;
        String str4 = this.med_card_time;
        String str5 = this.zavisimost;
        String str6 = this.health_insurance;
        int i3 = this.flu_vaccine_seconds;
        int i4 = this.med_osmotr_progress;
        return "HealthInfo(type=" + i + ", not=" + i2 + ", name=" + str + ", skin_image_url=" + str2 + ", state=" + str3 + ", med_card_time=" + str4 + ", zavisimost=" + str5 + ", health_insurance=" + str6 + ", flu_vaccine_seconds=" + i3 + ", med_osmotr_progress=" + i4 + ", demorgan=" + this.demorgan + ")";
    }

    public HealthInfo(int i, int i2, String name, String skin_image_url, String state, String med_card_time, String zavisimost, String health_insurance, int i3, int i4, Demorgan demorgan) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(skin_image_url, "skin_image_url");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(med_card_time, "med_card_time");
        Intrinsics.checkNotNullParameter(zavisimost, "zavisimost");
        Intrinsics.checkNotNullParameter(health_insurance, "health_insurance");
        this.type = i;
        this.not = i2;
        this.name = name;
        this.skin_image_url = skin_image_url;
        this.state = state;
        this.med_card_time = med_card_time;
        this.zavisimost = zavisimost;
        this.health_insurance = health_insurance;
        this.flu_vaccine_seconds = i3;
        this.med_osmotr_progress = i4;
        this.demorgan = demorgan;
    }

    public HealthInfo(int i, int i2, String str, String str2, String str3, String str4, String str5, String str6, int i3, int i4, Demorgan demorgan, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, str, str2, str3, str4, str5, str6, (i5 & 256) != 0 ? 0 : i3, i4, demorgan);
    }

    public final int getType() {
        return this.type;
    }

    public final int getNot() {
        return this.not;
    }

    public final String getName() {
        return this.name;
    }

    public final String getSkin_image_url() {
        return this.skin_image_url;
    }

    public final String getState() {
        return this.state;
    }

    public final String getMed_card_time() {
        return this.med_card_time;
    }

    public final String getZavisimost() {
        return this.zavisimost;
    }

    public final String getHealth_insurance() {
        return this.health_insurance;
    }

    public final int getFlu_vaccine_seconds() {
        return this.flu_vaccine_seconds;
    }

    public final int getMed_osmotr_progress() {
        return this.med_osmotr_progress;
    }

    public final Demorgan getDemorgan() {
        return this.demorgan;
    }
}

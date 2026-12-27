package com.arizonagames.feature.arizona.newyeargifts;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\b\u0001\u0010\u0006\u001a\u00020\u0003:\u0002\b\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J+\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\f\b\u0003\u0010\u0006\u001a\u00020\u0003:\u0002\b\u0007HÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00102\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u000f\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0011¨\u0006\u001b"}, d2 = {"Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsRarity;", "", FirebaseAnalytics.Param.INDEX, "", Constants.ScionAnalytics.PARAM_LABEL, "", "color", "Landroidx/annotation/ColorInt;", "<init>", "(ILjava/lang/String;I)V", "getIndex", "()I", "getLabel", "()Ljava/lang/String;", "getColor", "isExclusive", "", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "Companion", "new-year-gifts"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class NewYearGiftsRarity {
    public static final Companion Companion = new Companion(null);
    public static final int EXCLUSIVE_INDEX = 4;
    private final int color;
    private final int index;
    private final String label;

    public static NewYearGiftsRarity copy$default(NewYearGiftsRarity newYearGiftsRarity, int i, String str, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = newYearGiftsRarity.index;
        }
        if ((i3 & 2) != 0) {
            str = newYearGiftsRarity.label;
        }
        if ((i3 & 4) != 0) {
            i2 = newYearGiftsRarity.color;
        }
        return newYearGiftsRarity.copy(i, str, i2);
    }

    public final int component1() {
        return this.index;
    }

    public final String component2() {
        return this.label;
    }

    public final int component3() {
        return this.color;
    }

    public final NewYearGiftsRarity copy(int i, String label, int i2) {
        Intrinsics.checkNotNullParameter(label, "label");
        return new NewYearGiftsRarity(i, label, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NewYearGiftsRarity) {
            NewYearGiftsRarity newYearGiftsRarity = (NewYearGiftsRarity) obj;
            return this.index == newYearGiftsRarity.index && Intrinsics.areEqual(this.label, newYearGiftsRarity.label) && this.color == newYearGiftsRarity.color;
        }
        return false;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.index) * 31) + this.label.hashCode()) * 31) + Integer.hashCode(this.color);
    }

    public String toString() {
        int i = this.index;
        String str = this.label;
        return "NewYearGiftsRarity(index=" + i + ", label=" + str + ", color=" + this.color + ")";
    }

    public NewYearGiftsRarity(int i, String label, int i2) {
        Intrinsics.checkNotNullParameter(label, "label");
        this.index = i;
        this.label = label;
        this.color = i2;
    }

    public final int getIndex() {
        return this.index;
    }

    public final String getLabel() {
        return this.label;
    }

    public final int getColor() {
        return this.color;
    }

    public final boolean isExclusive() {
        return this.index == 4;
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsRarity$Companion;", "", "<init>", "()V", "EXCLUSIVE_INDEX", "", "new-year-gifts"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

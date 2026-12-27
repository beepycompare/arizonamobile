package ru.mrlargha.feature.battlepassWinter2025.data;

import com.arizonagames.feature.arizona.santachase.SantaChaseIntroScreen;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bÊ\u0001\u0002\b\u0014¨\u0006\u0013"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/data/ArizonaPremiumFeature;", "", "text", "", SantaChaseIntroScreen.ANNOTATION_ACCENT, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "getAccent", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "battle-pass", "Landroidx/annotation/Keep;"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ArizonaPremiumFeature {
    private final String accent;
    private final String text;

    public static ArizonaPremiumFeature copy$default(ArizonaPremiumFeature arizonaPremiumFeature, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = arizonaPremiumFeature.text;
        }
        if ((i & 2) != 0) {
            str2 = arizonaPremiumFeature.accent;
        }
        return arizonaPremiumFeature.copy(str, str2);
    }

    public final String component1() {
        return this.text;
    }

    public final String component2() {
        return this.accent;
    }

    public final ArizonaPremiumFeature copy(String str, String str2) {
        return new ArizonaPremiumFeature(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ArizonaPremiumFeature) {
            ArizonaPremiumFeature arizonaPremiumFeature = (ArizonaPremiumFeature) obj;
            return Intrinsics.areEqual(this.text, arizonaPremiumFeature.text) && Intrinsics.areEqual(this.accent, arizonaPremiumFeature.accent);
        }
        return false;
    }

    public int hashCode() {
        String str = this.text;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.accent;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        String str = this.text;
        return "ArizonaPremiumFeature(text=" + str + ", accent=" + this.accent + ")";
    }

    public ArizonaPremiumFeature(String str, String str2) {
        this.text = str;
        this.accent = str2;
    }

    public final String getText() {
        return this.text;
    }

    public final String getAccent() {
        return this.accent;
    }
}

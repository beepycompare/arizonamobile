package com.arizonagames.feature.arizona.moonbonuses;

import com.google.firebase.remoteconfig.RemoteConfigConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/arizonagames/feature/arizona/moonbonuses/MoonBonusCard;", "", "type", "Lcom/arizonagames/feature/arizona/moonbonuses/MoonBonusType;", RemoteConfigConstants.ResponseFieldKey.STATE, "Lcom/arizonagames/feature/arizona/moonbonuses/MoonBonusState;", "<init>", "(Lcom/arizonagames/feature/arizona/moonbonuses/MoonBonusType;Lcom/arizonagames/feature/arizona/moonbonuses/MoonBonusState;)V", "getType", "()Lcom/arizonagames/feature/arizona/moonbonuses/MoonBonusType;", "getState", "()Lcom/arizonagames/feature/arizona/moonbonuses/MoonBonusState;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "moon-bonuses"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class MoonBonusCard {
    private final MoonBonusState state;
    private final MoonBonusType type;

    public static MoonBonusCard copy$default(MoonBonusCard moonBonusCard, MoonBonusType moonBonusType, MoonBonusState moonBonusState, int i, Object obj) {
        if ((i & 1) != 0) {
            moonBonusType = moonBonusCard.type;
        }
        if ((i & 2) != 0) {
            moonBonusState = moonBonusCard.state;
        }
        return moonBonusCard.copy(moonBonusType, moonBonusState);
    }

    public final MoonBonusType component1() {
        return this.type;
    }

    public final MoonBonusState component2() {
        return this.state;
    }

    public final MoonBonusCard copy(MoonBonusType type, MoonBonusState state) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(state, "state");
        return new MoonBonusCard(type, state);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MoonBonusCard) {
            MoonBonusCard moonBonusCard = (MoonBonusCard) obj;
            return this.type == moonBonusCard.type && Intrinsics.areEqual(this.state, moonBonusCard.state);
        }
        return false;
    }

    public int hashCode() {
        return (this.type.hashCode() * 31) + this.state.hashCode();
    }

    public String toString() {
        MoonBonusType moonBonusType = this.type;
        return "MoonBonusCard(type=" + moonBonusType + ", state=" + this.state + ")";
    }

    public MoonBonusCard(MoonBonusType type, MoonBonusState state) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(state, "state");
        this.type = type;
        this.state = state;
    }

    public final MoonBonusType getType() {
        return this.type;
    }

    public final MoonBonusState getState() {
        return this.state;
    }
}

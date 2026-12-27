package com.arizonagames.feature.minigames.ashinspection;

import com.arizonagames.feature.minigames.ashinspection.model.AshFinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/arizonagames/feature/minigames/ashinspection/AshPlacedFinding;", "", "finding", "Lcom/arizonagames/feature/minigames/ashinspection/model/AshFinding;", "spot", "", "<init>", "(Lcom/arizonagames/feature/minigames/ashinspection/model/AshFinding;I)V", "getFinding", "()Lcom/arizonagames/feature/minigames/ashinspection/model/AshFinding;", "getSpot", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "ash-inspection"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class AshPlacedFinding {
    private final AshFinding finding;
    private final int spot;

    public static AshPlacedFinding copy$default(AshPlacedFinding ashPlacedFinding, AshFinding ashFinding, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            ashFinding = ashPlacedFinding.finding;
        }
        if ((i2 & 2) != 0) {
            i = ashPlacedFinding.spot;
        }
        return ashPlacedFinding.copy(ashFinding, i);
    }

    public final AshFinding component1() {
        return this.finding;
    }

    public final int component2() {
        return this.spot;
    }

    public final AshPlacedFinding copy(AshFinding finding, int i) {
        Intrinsics.checkNotNullParameter(finding, "finding");
        return new AshPlacedFinding(finding, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AshPlacedFinding) {
            AshPlacedFinding ashPlacedFinding = (AshPlacedFinding) obj;
            return this.finding == ashPlacedFinding.finding && this.spot == ashPlacedFinding.spot;
        }
        return false;
    }

    public int hashCode() {
        return (this.finding.hashCode() * 31) + Integer.hashCode(this.spot);
    }

    public String toString() {
        AshFinding ashFinding = this.finding;
        return "AshPlacedFinding(finding=" + ashFinding + ", spot=" + this.spot + ")";
    }

    public AshPlacedFinding(AshFinding finding, int i) {
        Intrinsics.checkNotNullParameter(finding, "finding");
        this.finding = finding;
        this.spot = i;
    }

    public final AshFinding getFinding() {
        return this.finding;
    }

    public final int getSpot() {
        return this.spot;
    }
}

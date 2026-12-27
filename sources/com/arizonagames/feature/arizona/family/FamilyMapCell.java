package com.arizonagames.feature.arizona.family;

import androidx.media3.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/arizonagames/feature/arizona/family/FamilyMapCell;", "", TtmlNode.ATTR_ID, "", "row", "column", "<init>", "(III)V", "getId", "()I", "getRow", "getColumn", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "family"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class FamilyMapCell {
    private final int column;
    private final int id;
    private final int row;

    public static FamilyMapCell copy$default(FamilyMapCell familyMapCell, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = familyMapCell.id;
        }
        if ((i4 & 2) != 0) {
            i2 = familyMapCell.row;
        }
        if ((i4 & 4) != 0) {
            i3 = familyMapCell.column;
        }
        return familyMapCell.copy(i, i2, i3);
    }

    public final int component1() {
        return this.id;
    }

    public final int component2() {
        return this.row;
    }

    public final int component3() {
        return this.column;
    }

    public final FamilyMapCell copy(int i, int i2, int i3) {
        return new FamilyMapCell(i, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FamilyMapCell) {
            FamilyMapCell familyMapCell = (FamilyMapCell) obj;
            return this.id == familyMapCell.id && this.row == familyMapCell.row && this.column == familyMapCell.column;
        }
        return false;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.id) * 31) + Integer.hashCode(this.row)) * 31) + Integer.hashCode(this.column);
    }

    public String toString() {
        int i = this.id;
        int i2 = this.row;
        return "FamilyMapCell(id=" + i + ", row=" + i2 + ", column=" + this.column + ")";
    }

    public FamilyMapCell(int i, int i2, int i3) {
        this.id = i;
        this.row = i2;
        this.column = i3;
    }

    public final int getId() {
        return this.id;
    }

    public final int getRow() {
        return this.row;
    }

    public final int getColumn() {
        return this.column;
    }
}

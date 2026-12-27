package com.arizonagames.feature.arizona.family;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.arizonagames.feature.arizona.family.data.ColorsKt;
import com.arizonagames.feature.arizona.family.data.GangZoneItem;
import com.arizonagames.feature.arizona.family.data.UniqCellItem;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002DEB!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u001a\u0002\b\b¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\nJ\u0006\u0010%\u001a\u00020#J*\u0010&\u001a\u00020#2\u0010\b\u0002\u0010'\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00112\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0011J\b\u0010(\u001a\u00020#H\u0002J\u0012\u0010)\u001a\u0004\u0018\u00010\u001f2\u0006\u0010*\u001a\u00020\u001eH\u0002J\u0016\u0010+\u001a\u00020#2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\r0\u0011H\u0002J\u0016\u0010-\u001a\u00020#2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011H\u0002J\b\u0010.\u001a\u00020\u001aH\u0014J\b\u0010/\u001a\u00020\u001aH\u0014J\b\u00100\u001a\u00020\u001aH\u0014J\u0010\u00101\u001a\u00020#2\u0006\u00102\u001a\u000203H\u0014J`\u00104\u001a\u00020#2\u0006\u00102\u001a\u0002032\u0006\u00105\u001a\u00020\r2\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u0002072\u0006\u0010:\u001a\u0002072\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020\n2\u0006\u0010>\u001a\u0002072\u0006\u0010?\u001a\u0002072\u0006\u0010@\u001a\u00020AH\u0002J\u0010\u0010B\u001a\u00020\u001f2\u0006\u0010C\u001a\u00020\u001aH\u0002R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\fX\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R*\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00112\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00160\u0011@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006F"}, d2 = {"Lcom/arizonagames/feature/arizona/family/GridOverlayView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lkotlin/jvm/JvmOverloads;", "imageView", "Lcom/davemorrissey/labs/subscaleview/SubsamplingScaleImageView;", "cellData", "", "Lcom/arizonagames/feature/arizona/family/GridOverlayView$Cell;", "uniqueData", "Lcom/arizonagames/feature/arizona/family/GridOverlayView$UniqueCell;", "value", "", "Lcom/arizonagames/feature/arizona/family/data/GangZoneItem;", "_mapData", "get_mapData", "()Ljava/util/List;", "Lcom/arizonagames/feature/arizona/family/data/UniqCellItem;", "_uniqueData", "get_uniqueData", "uniqColor", "", "strokeColor", "bitmapCache", "", "Lcom/arizonagames/feature/arizona/family/FamilyMapIcon;", "Landroid/graphics/Bitmap;", "paint", "Landroid/graphics/Paint;", "setLinkedImageView", "", "view", "clearData", "setDataAndTryToDraw", "mapData", "calculateCells", "getBitmap", "icon", "setCellData", "data", "setUniqueData", "computeVerticalScrollRange", "computeVerticalScrollExtent", "computeVerticalScrollOffset", "onDraw", "canvas", "Landroid/graphics/Canvas;", "drawCell", "cell", TtmlNode.LEFT, "", "top", TtmlNode.RIGHT, "bottom", "visibleRegion", "Landroid/graphics/RectF;", "iv", "halfStroke", "strokeWidth", "isUnique", "", "drawableToBitmap", "drawableId", "Cell", "UniqueCell", "family"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class GridOverlayView extends View {
    private List<GangZoneItem> _mapData;
    private List<UniqCellItem> _uniqueData;
    private final Map<FamilyMapIcon, Bitmap> bitmapCache;
    private final List<Cell> cellData;
    private SubsamplingScaleImageView imageView;
    private final Paint paint;
    private final int strokeColor;
    private final int uniqColor;
    private final List<UniqueCell> uniqueData;

    public GridOverlayView(Context context) {
        this(context, null, 2, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public GridOverlayView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.cellData = new ArrayList();
        this.uniqueData = new ArrayList();
        this._mapData = CollectionsKt.emptyList();
        this._uniqueData = CollectionsKt.emptyList();
        this.uniqColor = Color.parseColor("#FFC500");
        this.strokeColor = Color.parseColor("#303030");
        this.bitmapCache = new LinkedHashMap();
        this.paint = new Paint(1);
    }

    public GridOverlayView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010\u001d\u001a\u00020\u000bHÆ\u0003J\t\u0010\u001e\u001a\u00020\u000bHÆ\u0003JQ\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000bHÆ\u0001J\u0014\u0010 \u001a\u00020\u000b2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\"\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010#\u001a\u00020$HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0017R\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0017¨\u0006%"}, d2 = {"Lcom/arizonagames/feature/arizona/family/GridOverlayView$Cell;", "", "city", "Lcom/arizonagames/feature/arizona/family/FamilyMapCity;", "row", "", "col", "color", "bitmap", "Landroid/graphics/Bitmap;", "isNotEmpty", "", "isUnique", "<init>", "(Lcom/arizonagames/feature/arizona/family/FamilyMapCity;IIILandroid/graphics/Bitmap;ZZ)V", "getCity", "()Lcom/arizonagames/feature/arizona/family/FamilyMapCity;", "getRow", "()I", "getCol", "getColor", "getBitmap", "()Landroid/graphics/Bitmap;", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "", "family"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Cell {
        private final Bitmap bitmap;
        private final FamilyMapCity city;
        private final int col;
        private final int color;
        private final boolean isNotEmpty;
        private final boolean isUnique;
        private final int row;

        public static Cell copy$default(Cell cell, FamilyMapCity familyMapCity, int i, int i2, int i3, Bitmap bitmap, boolean z, boolean z2, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                familyMapCity = cell.city;
            }
            if ((i4 & 2) != 0) {
                i = cell.row;
            }
            if ((i4 & 4) != 0) {
                i2 = cell.col;
            }
            if ((i4 & 8) != 0) {
                i3 = cell.color;
            }
            if ((i4 & 16) != 0) {
                bitmap = cell.bitmap;
            }
            if ((i4 & 32) != 0) {
                z = cell.isNotEmpty;
            }
            if ((i4 & 64) != 0) {
                z2 = cell.isUnique;
            }
            boolean z3 = z;
            boolean z4 = z2;
            Bitmap bitmap2 = bitmap;
            int i5 = i2;
            return cell.copy(familyMapCity, i, i5, i3, bitmap2, z3, z4);
        }

        public final FamilyMapCity component1() {
            return this.city;
        }

        public final int component2() {
            return this.row;
        }

        public final int component3() {
            return this.col;
        }

        public final int component4() {
            return this.color;
        }

        public final Bitmap component5() {
            return this.bitmap;
        }

        public final boolean component6() {
            return this.isNotEmpty;
        }

        public final boolean component7() {
            return this.isUnique;
        }

        public final Cell copy(FamilyMapCity city, int i, int i2, int i3, Bitmap bitmap, boolean z, boolean z2) {
            Intrinsics.checkNotNullParameter(city, "city");
            return new Cell(city, i, i2, i3, bitmap, z, z2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Cell) {
                Cell cell = (Cell) obj;
                return this.city == cell.city && this.row == cell.row && this.col == cell.col && this.color == cell.color && Intrinsics.areEqual(this.bitmap, cell.bitmap) && this.isNotEmpty == cell.isNotEmpty && this.isUnique == cell.isUnique;
            }
            return false;
        }

        public int hashCode() {
            int hashCode = ((((((this.city.hashCode() * 31) + Integer.hashCode(this.row)) * 31) + Integer.hashCode(this.col)) * 31) + Integer.hashCode(this.color)) * 31;
            Bitmap bitmap = this.bitmap;
            return ((((hashCode + (bitmap == null ? 0 : bitmap.hashCode())) * 31) + Boolean.hashCode(this.isNotEmpty)) * 31) + Boolean.hashCode(this.isUnique);
        }

        public String toString() {
            FamilyMapCity familyMapCity = this.city;
            int i = this.row;
            int i2 = this.col;
            int i3 = this.color;
            Bitmap bitmap = this.bitmap;
            boolean z = this.isNotEmpty;
            return "Cell(city=" + familyMapCity + ", row=" + i + ", col=" + i2 + ", color=" + i3 + ", bitmap=" + bitmap + ", isNotEmpty=" + z + ", isUnique=" + this.isUnique + ")";
        }

        public Cell(FamilyMapCity city, int i, int i2, int i3, Bitmap bitmap, boolean z, boolean z2) {
            Intrinsics.checkNotNullParameter(city, "city");
            this.city = city;
            this.row = i;
            this.col = i2;
            this.color = i3;
            this.bitmap = bitmap;
            this.isNotEmpty = z;
            this.isUnique = z2;
        }

        public final FamilyMapCity getCity() {
            return this.city;
        }

        public final int getRow() {
            return this.row;
        }

        public final int getCol() {
            return this.col;
        }

        public final int getColor() {
            return this.color;
        }

        public final Bitmap getBitmap() {
            return this.bitmap;
        }

        public final boolean isNotEmpty() {
            return this.isNotEmpty;
        }

        public final boolean isUnique() {
            return this.isUnique;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/arizonagames/feature/arizona/family/GridOverlayView$UniqueCell;", "", "cell", "Lcom/arizonagames/feature/arizona/family/GridOverlayView$Cell;", "height", "", "width", "<init>", "(Lcom/arizonagames/feature/arizona/family/GridOverlayView$Cell;II)V", "getCell", "()Lcom/arizonagames/feature/arizona/family/GridOverlayView$Cell;", "getHeight", "()I", "getWidth", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "family"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class UniqueCell {
        private final Cell cell;
        private final int height;
        private final int width;

        public static UniqueCell copy$default(UniqueCell uniqueCell, Cell cell, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                cell = uniqueCell.cell;
            }
            if ((i3 & 2) != 0) {
                i = uniqueCell.height;
            }
            if ((i3 & 4) != 0) {
                i2 = uniqueCell.width;
            }
            return uniqueCell.copy(cell, i, i2);
        }

        public final Cell component1() {
            return this.cell;
        }

        public final int component2() {
            return this.height;
        }

        public final int component3() {
            return this.width;
        }

        public final UniqueCell copy(Cell cell, int i, int i2) {
            Intrinsics.checkNotNullParameter(cell, "cell");
            return new UniqueCell(cell, i, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof UniqueCell) {
                UniqueCell uniqueCell = (UniqueCell) obj;
                return Intrinsics.areEqual(this.cell, uniqueCell.cell) && this.height == uniqueCell.height && this.width == uniqueCell.width;
            }
            return false;
        }

        public int hashCode() {
            return (((this.cell.hashCode() * 31) + Integer.hashCode(this.height)) * 31) + Integer.hashCode(this.width);
        }

        public String toString() {
            Cell cell = this.cell;
            int i = this.height;
            return "UniqueCell(cell=" + cell + ", height=" + i + ", width=" + this.width + ")";
        }

        public UniqueCell(Cell cell, int i, int i2) {
            Intrinsics.checkNotNullParameter(cell, "cell");
            this.cell = cell;
            this.height = i;
            this.width = i2;
        }

        public final Cell getCell() {
            return this.cell;
        }

        public final int getHeight() {
            return this.height;
        }

        public final int getWidth() {
            return this.width;
        }
    }

    public final List<GangZoneItem> get_mapData() {
        return this._mapData;
    }

    public final List<UniqCellItem> get_uniqueData() {
        return this._uniqueData;
    }

    public final void setLinkedImageView(SubsamplingScaleImageView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.imageView = view;
        calculateCells();
    }

    public final void clearData() {
        this._mapData = CollectionsKt.emptyList();
        this._uniqueData = CollectionsKt.emptyList();
        calculateCells();
    }

    public static void setDataAndTryToDraw$default(GridOverlayView gridOverlayView, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = null;
        }
        if ((i & 2) != 0) {
            list2 = null;
        }
        gridOverlayView.setDataAndTryToDraw(list, list2);
    }

    public final void setDataAndTryToDraw(List<GangZoneItem> list, List<UniqCellItem> list2) {
        if (list != null) {
            this._mapData = list;
        }
        if (list2 != null) {
            this._uniqueData = list2;
        }
        calculateCells();
    }

    private final void calculateCells() {
        int parseColor;
        FamilyMapIcon familyMapIcon;
        List<GangZoneItem> list = this._mapData;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
        for (Object obj : list) {
            linkedHashMap.put(Integer.valueOf(((GangZoneItem) obj).getId()), obj);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        List<UniqCellItem> list2 = this._uniqueData;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (UniqCellItem uniqCellItem : list2) {
            arrayList.add(Integer.valueOf(uniqCellItem.getId()));
        }
        linkedHashSet.addAll(arrayList);
        FamilyMapCity[] values = FamilyMapCity.values();
        ArrayList arrayList2 = new ArrayList();
        for (FamilyMapCity familyMapCity : values) {
            ArrayList arrayList3 = new ArrayList();
            for (FamilyMapCell familyMapCell : familyMapCity.getCells()) {
                FamilyMapIcon iconForId = familyMapCity.iconForId(familyMapCell.getId());
                if (iconForId == FamilyMapIcon.NONE) {
                    iconForId = null;
                }
                Integer valueOf = iconForId != null ? Integer.valueOf(familyMapCell.getId()) : null;
                if (valueOf != null) {
                    arrayList3.add(valueOf);
                }
            }
            CollectionsKt.addAll(arrayList2, arrayList3);
        }
        linkedHashSet.addAll(arrayList2);
        List<UniqCellItem> list3 = this._uniqueData;
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
        for (UniqCellItem uniqCellItem2 : list3) {
            arrayList4.add(Integer.valueOf(uniqCellItem2.getId()));
        }
        Set set = CollectionsKt.toSet(arrayList4);
        FamilyMapCity[] values2 = FamilyMapCity.values();
        ArrayList arrayList5 = new ArrayList();
        for (FamilyMapCity familyMapCity2 : values2) {
            List<FamilyMapCell> cells = familyMapCity2.getCells();
            ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(cells, 10));
            for (FamilyMapCell familyMapCell2 : cells) {
                GangZoneItem gangZoneItem = (GangZoneItem) linkedHashMap.get(Integer.valueOf(familyMapCell2.getId()));
                boolean z = gangZoneItem == null || gangZoneItem.getFamily_id() == -1;
                boolean contains = linkedHashSet.contains(Integer.valueOf(familyMapCell2.getId()));
                if (contains && z) {
                    parseColor = this.uniqColor;
                } else {
                    parseColor = Color.parseColor(ColorsKt.familyColors(z ? -1 : gangZoneItem.getFamily_color()));
                }
                int i = parseColor;
                if (familyMapCity2.iconForId(familyMapCell2.getId()) != FamilyMapIcon.NONE) {
                    familyMapIcon = familyMapCity2.iconForId(familyMapCell2.getId());
                } else if (set.contains(Integer.valueOf(familyMapCell2.getId()))) {
                    familyMapIcon = familyMapCity2.iconForUniqueId(familyMapCell2.getId());
                } else {
                    familyMapIcon = FamilyMapIcon.NONE;
                }
                ArrayList arrayList7 = arrayList6;
                arrayList7.add(new Cell(familyMapCity2, familyMapCell2.getRow(), familyMapCell2.getColumn(), i, contains ? getBitmap(familyMapIcon) : null, true, contains));
                arrayList6 = arrayList7;
            }
            CollectionsKt.addAll(arrayList5, arrayList6);
        }
        ArrayList arrayList8 = arrayList5;
        setCellData(arrayList8);
        ArrayList arrayList9 = new ArrayList();
        for (Object obj2 : arrayList8) {
            if (((Cell) obj2).isUnique()) {
                arrayList9.add(obj2);
            }
        }
        ArrayList<Cell> arrayList10 = arrayList9;
        ArrayList arrayList11 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList10, 10));
        for (Cell cell : arrayList10) {
            arrayList11.add(new UniqueCell(cell, 1, 1));
        }
        setUniqueData(arrayList11);
    }

    private final Bitmap getBitmap(FamilyMapIcon familyMapIcon) {
        if (!this.bitmapCache.containsKey(familyMapIcon)) {
            Map<FamilyMapIcon, Bitmap> map = this.bitmapCache;
            Integer drawableRes = familyMapIcon.getDrawableRes();
            map.put(familyMapIcon, drawableRes != null ? drawableToBitmap(drawableRes.intValue()) : null);
        }
        return this.bitmapCache.get(familyMapIcon);
    }

    private final void setCellData(List<Cell> list) {
        this.cellData.clear();
        this.cellData.addAll(list);
        invalidate();
    }

    private final void setUniqueData(List<UniqueCell> list) {
        this.uniqueData.clear();
        this.uniqueData.addAll(list);
        invalidate();
    }

    @Override
    protected int computeVerticalScrollRange() {
        SubsamplingScaleImageView subsamplingScaleImageView = this.imageView;
        return subsamplingScaleImageView == null ? getHeight() : Math.max(getHeight(), (int) (subsamplingScaleImageView.getScale() * 4096.0f));
    }

    @Override
    protected int computeVerticalScrollExtent() {
        return getHeight();
    }

    @Override
    protected int computeVerticalScrollOffset() {
        PointF sourceToViewCoord;
        SubsamplingScaleImageView subsamplingScaleImageView = this.imageView;
        if (subsamplingScaleImageView == null || (sourceToViewCoord = subsamplingScaleImageView.sourceToViewCoord(0.0f, 0.0f)) == null) {
            return 0;
        }
        return RangesKt.coerceIn((int) (-sourceToViewCoord.y), 0, computeVerticalScrollRange() - getHeight());
    }

    @Override
    protected void onDraw(Canvas canvas) {
        GridOverlayView gridOverlayView = this;
        Canvas canvas2 = canvas;
        Intrinsics.checkNotNullParameter(canvas2, "canvas");
        super.onDraw(canvas);
        SubsamplingScaleImageView subsamplingScaleImageView = gridOverlayView.imageView;
        if (subsamplingScaleImageView != null && subsamplingScaleImageView.isReady()) {
            float scale = subsamplingScaleImageView.getScale();
            float width = gridOverlayView.getWidth();
            float height = gridOverlayView.getHeight();
            PointF center = subsamplingScaleImageView.getCenter();
            if (center == null) {
                return;
            }
            float f = scale * 2.0f;
            float f2 = width / f;
            float f3 = height / f;
            RectF rectF = new RectF(center.x - f2, center.y - f3, center.x + f2, center.y + f3);
            for (UniqueCell uniqueCell : gridOverlayView.uniqueData) {
                FamilyMapCity city = uniqueCell.getCell().getCity();
                float col = (uniqueCell.getCell().getCol() * city.getCellWidth()) + city.getMarginX();
                float row = (uniqueCell.getCell().getRow() * city.getCellHeight()) + city.getMarginY();
                float gridStrokeWidth = city.getGridStrokeWidth() * scale;
                gridOverlayView.drawCell(canvas2, uniqueCell.getCell(), col, row, (city.getCellWidth() * uniqueCell.getWidth()) + col, (city.getCellHeight() * uniqueCell.getHeight()) + row, rectF, subsamplingScaleImageView, gridStrokeWidth / 2.0f, gridStrokeWidth, true);
                canvas2 = canvas;
            }
            for (Cell cell : gridOverlayView.cellData) {
                if (cell.isNotEmpty() && !cell.isUnique()) {
                    FamilyMapCity city2 = cell.getCity();
                    float col2 = (cell.getCol() * city2.getCellWidth()) + city2.getMarginX();
                    float row2 = (cell.getRow() * city2.getCellHeight()) + city2.getMarginY();
                    float gridStrokeWidth2 = city2.getGridStrokeWidth() * scale;
                    gridOverlayView.drawCell(canvas, cell, col2, row2, city2.getCellWidth() + col2, city2.getCellHeight() + row2, rectF, subsamplingScaleImageView, gridStrokeWidth2 / 2.0f, gridStrokeWidth2, false);
                }
                gridOverlayView = this;
            }
        }
    }

    private final void drawCell(Canvas canvas, Cell cell, float f, float f2, float f3, float f4, RectF rectF, SubsamplingScaleImageView subsamplingScaleImageView, float f5, float f6, boolean z) {
        PointF sourceToViewCoord;
        PointF sourceToViewCoord2;
        if (!RectF.intersects(rectF, new RectF(f, f2, f3, f4)) || (sourceToViewCoord = subsamplingScaleImageView.sourceToViewCoord(new PointF(f, f2))) == null || (sourceToViewCoord2 = subsamplingScaleImageView.sourceToViewCoord(new PointF(f3, f4))) == null) {
            return;
        }
        RectF rectF2 = new RectF(sourceToViewCoord.x, sourceToViewCoord.y, sourceToViewCoord2.x, sourceToViewCoord2.y);
        RectF rectF3 = new RectF(rectF2.left + f5, rectF2.top + f5, rectF2.right - f5, rectF2.bottom - f5);
        this.paint.setColor(cell.getColor());
        this.paint.setAlpha(128);
        this.paint.setStyle(Paint.Style.FILL);
        canvas.drawRect(rectF2, this.paint);
        this.paint.setStyle(Paint.Style.STROKE);
        this.paint.setStrokeWidth(f6);
        this.paint.setColor(z ? this.uniqColor : this.strokeColor);
        this.paint.setAlpha(255);
        canvas.drawRect(rectF3, this.paint);
        Bitmap bitmap = cell.getBitmap();
        if (bitmap != null) {
            float width = rectF2.width() * (cell.getCity() == FamilyMapCity.SAN_FIERRO ? 0.38471085f : 0.65f);
            float height = cell.getCity() == FamilyMapCity.SAN_FIERRO ? width : rectF2.height() * 0.65f;
            float f7 = width / 2.0f;
            float f8 = height / 2.0f;
            canvas.drawBitmap(bitmap, (Rect) null, new RectF(rectF2.centerX() - f7, rectF2.centerY() - f8, rectF2.centerX() + f7, rectF2.centerY() + f8), (Paint) null);
        }
    }

    private final Bitmap drawableToBitmap(int i) {
        Drawable drawable = ContextCompat.getDrawable(getContext(), i);
        Intrinsics.checkNotNull(drawable);
        Bitmap createBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return createBitmap;
    }
}

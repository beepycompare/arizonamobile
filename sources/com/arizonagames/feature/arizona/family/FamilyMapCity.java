package com.arizonagames.feature.arizona.family;

import androidx.media3.extractor.text.ttml.TtmlNode;
import com.arizonagames.feature.arizona.family.FamilyMapCity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0086\u0081\u0002\u0018\u0000 92\b\u0012\u0004\u0012\u00020\u00000\u0001:\u00019B{\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010)\u001a\u0004\u0018\u00010$2\u0006\u0010*\u001a\u00020\u0003J\u001d\u00103\u001a\u0004\u0018\u00010\u00032\u0006\u00104\u001a\u00020\u00052\u0006\u00105\u001a\u00020\u0005¢\u0006\u0002\u00106J\u000e\u00107\u001a\u00020\u00122\u0006\u0010*\u001a\u00020\u0003J\u000e\u00108\u001a\u00020\u00122\u0006\u0010*\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0016R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0018R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010\"\u001a\b\u0012\u0004\u0012\u00020$0#8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b%\u0010&R\u0011\u0010+\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b,\u0010\u0018R\u0011\u0010-\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b.\u0010\u0018R\u0011\u0010/\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b0\u0010\u0018R\u0011\u00101\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b2\u0010\u0018j\u0002\b j\u0002\b!¨\u0006:"}, d2 = {"Lcom/arizonagames/feature/arizona/family/FamilyMapCity;", "", "cityId", "", "marginX", "", "marginY", "cellWidth", "cellHeight", "columns", "rows", "idOffset", "gridStrokeWidth", "excludedCells", "", "Lcom/arizonagames/feature/arizona/family/FamilyMapCellPosition;", "fixedIcons", "", "Lcom/arizonagames/feature/arizona/family/FamilyMapIcon;", "<init>", "(Ljava/lang/String;IIFFFFIIIFLjava/util/Set;Ljava/util/Map;)V", "getCityId", "()I", "getMarginX", "()F", "getMarginY", "getCellWidth", "getCellHeight", "getColumns", "getRows", "getIdOffset", "getGridStrokeWidth", "LAS_VENTURAS", "SAN_FIERRO", "cells", "", "Lcom/arizonagames/feature/arizona/family/FamilyMapCell;", "getCells", "()Ljava/util/List;", "cells$delegate", "Lkotlin/Lazy;", "cellForId", TtmlNode.ATTR_ID, "gridWidth", "getGridWidth", "gridHeight", "getGridHeight", "centerX", "getCenterX", "centerY", "getCenterY", "idForPoint", "x", "y", "(FF)Ljava/lang/Integer;", "iconForId", "iconForUniqueId", "Companion", "family"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class FamilyMapCity {
    private static final EnumEntries $ENTRIES;
    private static final FamilyMapCity[] $VALUES;
    public static final Companion Companion;
    public static final FamilyMapCity LAS_VENTURAS = new FamilyMapCity("LAS_VENTURAS", 0, 0, 2873.4753f, 249.83333f, 84.94333f, 84.94333f, 12, 13, 0, 2.7981334f, null, null, 1664, null);
    public static final FamilyMapCity SAN_FIERRO = new FamilyMapCity("SAN_FIERRO", 1, 1, 43.14612f, 1098.6415f, 93.41506f, 89.328575f, 10, 13, 156, 2.3200002f, SetsKt.setOf((Object[]) new FamilyMapCellPosition[]{new FamilyMapCellPosition(0, 0), new FamilyMapCellPosition(8, 9), new FamilyMapCellPosition(9, 9), new FamilyMapCellPosition(10, 9), new FamilyMapCellPosition(11, 9), new FamilyMapCellPosition(12, 9)}), MapsKt.mapOf(TuplesKt.to(6, FamilyMapIcon.OIL), TuplesKt.to(84, FamilyMapIcon.TRUCK), TuplesKt.to(106, FamilyMapIcon.FACTORY)));
    public static final float WORLD_SIZE = 4096.0f;
    private final float cellHeight;
    private final float cellWidth;
    private final Lazy cells$delegate;
    private final int cityId;
    private final int columns;
    private final Set<FamilyMapCellPosition> excludedCells;
    private final Map<Integer, FamilyMapIcon> fixedIcons;
    private final float gridStrokeWidth;
    private final int idOffset;
    private final float marginX;
    private final float marginY;
    private final int rows;

    private static final FamilyMapCity[] $values() {
        return new FamilyMapCity[]{LAS_VENTURAS, SAN_FIERRO};
    }

    public static EnumEntries<FamilyMapCity> getEntries() {
        return $ENTRIES;
    }

    public static FamilyMapCity valueOf(String str) {
        return (FamilyMapCity) Enum.valueOf(FamilyMapCity.class, str);
    }

    public static FamilyMapCity[] values() {
        return (FamilyMapCity[]) $VALUES.clone();
    }

    private FamilyMapCity(String str, int i, int i2, float f, float f2, float f3, float f4, int i3, int i4, int i5, float f5, Set set, Map map) {
        this.cityId = i2;
        this.marginX = f;
        this.marginY = f2;
        this.cellWidth = f3;
        this.cellHeight = f4;
        this.columns = i3;
        this.rows = i4;
        this.idOffset = i5;
        this.gridStrokeWidth = f5;
        this.excludedCells = set;
        this.fixedIcons = map;
        this.cells$delegate = LazyKt.lazy(new Function0() {
            @Override
            public final Object invoke() {
                return FamilyMapCity.cells_delegate$lambda$0(FamilyMapCity.this);
            }
        });
    }

    public final int getCityId() {
        return this.cityId;
    }

    public final float getMarginX() {
        return this.marginX;
    }

    public final float getMarginY() {
        return this.marginY;
    }

    public final float getCellWidth() {
        return this.cellWidth;
    }

    public final float getCellHeight() {
        return this.cellHeight;
    }

    public final int getColumns() {
        return this.columns;
    }

    public final int getRows() {
        return this.rows;
    }

    public final int getIdOffset() {
        return this.idOffset;
    }

    public final float getGridStrokeWidth() {
        return this.gridStrokeWidth;
    }

    FamilyMapCity(String str, int i, int i2, float f, float f2, float f3, float f4, int i3, int i4, int i5, float f5, Set set, Map map, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, i2, f, f2, f3, f4, i3, i4, (i6 & 128) != 0 ? 0 : i5, (i6 & 256) != 0 ? 2.8f : f5, (i6 & 512) != 0 ? SetsKt.emptySet() : set, (i6 & 1024) != 0 ? MapsKt.emptyMap() : map);
    }

    static {
        FamilyMapCity[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        Companion = new Companion(null);
    }

    public final List<FamilyMapCell> getCells() {
        return (List) this.cells$delegate.getValue();
    }

    static final List cells_delegate$lambda$0(FamilyMapCity familyMapCity) {
        ArrayList arrayList = new ArrayList();
        int i = familyMapCity.idOffset + 1;
        int i2 = familyMapCity.rows;
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = familyMapCity.columns;
            for (int i5 = 0; i5 < i4; i5++) {
                if (!familyMapCity.excludedCells.contains(new FamilyMapCellPosition(i3, i5))) {
                    arrayList.add(new FamilyMapCell(i, i3, i5));
                    i++;
                }
            }
        }
        return arrayList;
    }

    public final FamilyMapCell cellForId(int i) {
        Object obj;
        Iterator<T> it = getCells().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((FamilyMapCell) obj).getId() == i) {
                break;
            }
        }
        return (FamilyMapCell) obj;
    }

    public final float getGridWidth() {
        return this.cellWidth * this.columns;
    }

    public final float getGridHeight() {
        return this.cellHeight * this.rows;
    }

    public final float getCenterX() {
        return this.marginX + (getGridWidth() / 2.0f);
    }

    public final float getCenterY() {
        return this.marginY + (getGridHeight() / 2.0f);
    }

    public final Integer idForPoint(float f, float f2) {
        Object obj;
        int floor = (int) Math.floor((f - this.marginX) / this.cellWidth);
        int floor2 = (int) Math.floor((f2 - this.marginY) / this.cellHeight);
        if (floor2 >= 0 && floor2 < this.rows && floor >= 0 && floor < this.columns) {
            Iterator<T> it = getCells().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                FamilyMapCell familyMapCell = (FamilyMapCell) obj;
                if (familyMapCell.getRow() == floor2 && familyMapCell.getColumn() == floor) {
                    break;
                }
            }
            FamilyMapCell familyMapCell2 = (FamilyMapCell) obj;
            if (familyMapCell2 != null) {
                return Integer.valueOf(familyMapCell2.getId());
            }
        }
        return null;
    }

    public final FamilyMapIcon iconForId(int i) {
        FamilyMapIcon familyMapIcon = this.fixedIcons.get(Integer.valueOf(i - this.idOffset));
        return familyMapIcon == null ? FamilyMapIcon.NONE : familyMapIcon;
    }

    public final FamilyMapIcon iconForUniqueId(int i) {
        FamilyMapIcon familyMapIcon = this.fixedIcons.get(Integer.valueOf(i - this.idOffset));
        return familyMapIcon == null ? FamilyMapIcon.BUSINESS : familyMapIcon;
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/arizonagames/feature/arizona/family/FamilyMapCity$Companion;", "", "<init>", "()V", "WORLD_SIZE", "", "cellAt", "Lkotlin/Pair;", "Lcom/arizonagames/feature/arizona/family/FamilyMapCity;", "Lcom/arizonagames/feature/arizona/family/FamilyMapCell;", "x", "y", "family"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Pair<FamilyMapCity, FamilyMapCell> cellAt(final float f, final float f2) {
            return (Pair) SequencesKt.firstOrNull(SequencesKt.mapNotNull(ArraysKt.asSequence(FamilyMapCity.values()), new Function1() {
                @Override
                public final Object invoke(Object obj) {
                    return FamilyMapCity.Companion.cellAt$lambda$0(f, f2, (FamilyMapCity) obj);
                }
            }));
        }

        static final Pair cellAt$lambda$0(float f, float f2, FamilyMapCity city) {
            Intrinsics.checkNotNullParameter(city, "city");
            Integer idForPoint = city.idForPoint(f, f2);
            if (idForPoint != null) {
                FamilyMapCell cellForId = city.cellForId(idForPoint.intValue());
                Intrinsics.checkNotNull(cellForId);
                return TuplesKt.to(city, cellForId);
            }
            return null;
        }
    }
}

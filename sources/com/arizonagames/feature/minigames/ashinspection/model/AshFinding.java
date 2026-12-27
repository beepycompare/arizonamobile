package com.arizonagames.feature.minigames.ashinspection.model;

import androidx.media3.extractor.text.ttml.TtmlNode;
import com.arizonagames.feature.minigames.ashinspection.R;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\b\u0080\u0081\u0002\u0018\u0000 $2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001$BC\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\b\u0001\u0010\u0006\u001a\u00020\u0003:\u0002\b\u0007\u0012\f\b\u0001\u0010\b\u001a\u00020\u0003:\u0002\b\t\u0012\f\b\u0001\u0010\n\u001a\u00020\u0003:\u0002\b\t¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u001b\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u001b\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000ej\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#¨\u0006%"}, d2 = {"Lcom/arizonagames/feature/minigames/ashinspection/model/AshFinding;", "", TtmlNode.ATTR_ID, "", "column", "Lcom/arizonagames/feature/minigames/ashinspection/model/AshColumn;", "title", "Landroidx/annotation/StringRes;", "sceneIcon", "Landroidx/annotation/DrawableRes;", "cardIcon", "<init>", "(Ljava/lang/String;IILcom/arizonagames/feature/minigames/ashinspection/model/AshColumn;III)V", "getId", "()I", "getColumn", "()Lcom/arizonagames/feature/minigames/ashinspection/model/AshColumn;", "getTitle", "getSceneIcon", "getCardIcon", "MELTED_WIRING", "FUEL_CAN", "HOMEMADE_HEATER", "CIGARETTE", "GAS_CYLINDER", "SHORTED_SOCKET", "CANDLE", "GENERATOR", "FURNITURE", "APPLIANCE", "DOCUMENTS", "WINDOW", "CEILING", "GOODS", "VEHICLE", "WALL_WIRING", "Companion", "ash-inspection"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class AshFinding {
    private static final EnumEntries $ENTRIES;
    private static final AshFinding[] $VALUES;
    public static final Companion Companion;
    private final int cardIcon;
    private final AshColumn column;
    private final int id;
    private final int sceneIcon;
    private final int title;
    public static final AshFinding MELTED_WIRING = new AshFinding("MELTED_WIRING", 0, 0, AshColumn.CAUSE, R.string.ash_inspection_finding_wiring, R.drawable.ash_inspection_trace_wiring, R.drawable.ash_inspection_card_wiring);
    public static final AshFinding FUEL_CAN = new AshFinding("FUEL_CAN", 1, 1, AshColumn.CAUSE, R.string.ash_inspection_finding_fuel_can, R.drawable.ash_inspection_trace_fuel_can, R.drawable.ash_inspection_card_fuel_can);
    public static final AshFinding HOMEMADE_HEATER = new AshFinding("HOMEMADE_HEATER", 2, 2, AshColumn.CAUSE, R.string.ash_inspection_finding_heater, R.drawable.ash_inspection_trace_heater, R.drawable.ash_inspection_card_heater);
    public static final AshFinding CIGARETTE = new AshFinding("CIGARETTE", 3, 3, AshColumn.CAUSE, R.string.ash_inspection_finding_cigarette, R.drawable.ash_inspection_trace_cigarette, R.drawable.ash_inspection_card_cigarette);
    public static final AshFinding GAS_CYLINDER = new AshFinding("GAS_CYLINDER", 4, 4, AshColumn.CAUSE, R.string.ash_inspection_finding_gas_cylinder, R.drawable.ash_inspection_trace_gas_cylinder, R.drawable.ash_inspection_card_gas_cylinder);
    public static final AshFinding SHORTED_SOCKET = new AshFinding("SHORTED_SOCKET", 5, 5, AshColumn.CAUSE, R.string.ash_inspection_finding_socket, R.drawable.ash_inspection_trace_socket, R.drawable.ash_inspection_card_socket);
    public static final AshFinding CANDLE = new AshFinding("CANDLE", 6, 6, AshColumn.CAUSE, R.string.ash_inspection_finding_candle, R.drawable.ash_inspection_trace_candle, R.drawable.ash_inspection_card_candle);
    public static final AshFinding GENERATOR = new AshFinding("GENERATOR", 7, 7, AshColumn.CAUSE, R.string.ash_inspection_finding_generator, R.drawable.ash_inspection_trace_generator, R.drawable.ash_inspection_card_generator);
    public static final AshFinding FURNITURE = new AshFinding("FURNITURE", 8, 8, AshColumn.DAMAGE, R.string.ash_inspection_finding_furniture, R.drawable.ash_inspection_trace_furniture, R.drawable.ash_inspection_card_furniture);
    public static final AshFinding APPLIANCE = new AshFinding("APPLIANCE", 9, 9, AshColumn.DAMAGE, R.string.ash_inspection_finding_appliance, R.drawable.ash_inspection_trace_appliance, R.drawable.ash_inspection_card_appliance);
    public static final AshFinding DOCUMENTS = new AshFinding("DOCUMENTS", 10, 10, AshColumn.DAMAGE, R.string.ash_inspection_finding_documents, R.drawable.ash_inspection_trace_documents, R.drawable.ash_inspection_card_documents);
    public static final AshFinding WINDOW = new AshFinding("WINDOW", 11, 11, AshColumn.DAMAGE, R.string.ash_inspection_finding_window, R.drawable.ash_inspection_trace_window, R.drawable.ash_inspection_card_window);
    public static final AshFinding CEILING = new AshFinding("CEILING", 12, 12, AshColumn.DAMAGE, R.string.ash_inspection_finding_ceiling, R.drawable.ash_inspection_trace_ceiling, R.drawable.ash_inspection_card_ceiling);
    public static final AshFinding GOODS = new AshFinding("GOODS", 13, 13, AshColumn.DAMAGE, R.string.ash_inspection_finding_goods, R.drawable.ash_inspection_trace_goods, R.drawable.ash_inspection_card_goods);
    public static final AshFinding VEHICLE = new AshFinding("VEHICLE", 14, 14, AshColumn.DAMAGE, R.string.ash_inspection_finding_vehicle, R.drawable.ash_inspection_trace_vehicle, R.drawable.ash_inspection_card_vehicle);
    public static final AshFinding WALL_WIRING = new AshFinding("WALL_WIRING", 15, 15, AshColumn.DAMAGE, R.string.ash_inspection_finding_wall_wiring, R.drawable.ash_inspection_trace_wall_wiring, R.drawable.ash_inspection_card_wall_wiring);

    private static final AshFinding[] $values() {
        return new AshFinding[]{MELTED_WIRING, FUEL_CAN, HOMEMADE_HEATER, CIGARETTE, GAS_CYLINDER, SHORTED_SOCKET, CANDLE, GENERATOR, FURNITURE, APPLIANCE, DOCUMENTS, WINDOW, CEILING, GOODS, VEHICLE, WALL_WIRING};
    }

    public static EnumEntries<AshFinding> getEntries() {
        return $ENTRIES;
    }

    public static AshFinding valueOf(String str) {
        return (AshFinding) Enum.valueOf(AshFinding.class, str);
    }

    public static AshFinding[] values() {
        return (AshFinding[]) $VALUES.clone();
    }

    private AshFinding(String str, int i, int i2, AshColumn ashColumn, int i3, int i4, int i5) {
        this.id = i2;
        this.column = ashColumn;
        this.title = i3;
        this.sceneIcon = i4;
        this.cardIcon = i5;
    }

    public final int getId() {
        return this.id;
    }

    public final AshColumn getColumn() {
        return this.column;
    }

    public final int getTitle() {
        return this.title;
    }

    public final int getSceneIcon() {
        return this.sceneIcon;
    }

    public final int getCardIcon() {
        return this.cardIcon;
    }

    static {
        AshFinding[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        Companion = new Companion(null);
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/arizonagames/feature/minigames/ashinspection/model/AshFinding$Companion;", "", "<init>", "()V", "byId", "Lcom/arizonagames/feature/minigames/ashinspection/model/AshFinding;", TtmlNode.ATTR_ID, "", "ash-inspection"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final AshFinding byId(int i) {
            Object obj;
            Iterator<E> it = AshFinding.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (((AshFinding) obj).getId() == i) {
                    break;
                }
            }
            return (AshFinding) obj;
        }
    }
}

package ru.mrlargha.commonui.elements.hud.presentation.hud_screens.capt;

import com.arizonagames.feature.minigames.ashinspection.AshInspectionProtocol;
import com.google.gson.annotations.SerializedName;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0006\u0010 \u001a\u00020!J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\u0010\u0010$\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0017J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\t\u0010&\u001a\u00020\fHÆ\u0003J\t\u0010'\u001a\u00020\fHÆ\u0003JR\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\fHÆ\u0001¢\u0006\u0002\u0010)J\u0014\u0010*\u001a\u00020\u00072\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010,\u001a\u00020\fHÖ\u0081\u0004J\n\u0010-\u001a\u00020\u0003HÖ\u0081\u0004R%\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0002¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R%\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004\u0092\u0002\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R)\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004\u0092\u0002\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0006¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R+\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006X\u0087\u0004\u0092\u0002\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR%\u0010\u000b\u001a\u00020\f8\u0006X\u0087\u0004\u0092\u0002\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR%\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004\u0092\u0002\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u001f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001d¨\u0006."}, d2 = {"Lru/mrlargha/commonui/elements/hud/presentation/hud_screens/capt/HudCaptModel;", "", "name", "", AshInspectionProtocol.REASON_TIME, "", "ordinalNumbers", "", "itemList", "", "Lru/mrlargha/commonui/elements/hud/presentation/hud_screens/capt/HudCaptItemModel;", "scoreIcon", "", "territoryId", "<init>", "(Ljava/lang/String;JLjava/lang/Boolean;Ljava/util/List;II)V", "getName", "()Ljava/lang/String;", "Lcom/google/gson/annotations/SerializedName;", "value", "getTime", "()J", "getOrdinalNumbers", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getItemList", "()Ljava/util/List;", "groups", "getScoreIcon", "()I", "getTerritoryId", "territory_id", "getScoreIconType", "Lru/mrlargha/commonui/elements/hud/presentation/hud_screens/capt/HudCaptScoreIconType;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;JLjava/lang/Boolean;Ljava/util/List;II)Lru/mrlargha/commonui/elements/hud/presentation/hud_screens/capt/HudCaptModel;", "equals", "other", "hashCode", "toString", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class HudCaptModel {
    @SerializedName("groups")
    private final List<HudCaptItemModel> itemList;
    @SerializedName("name")
    private final String name;
    @SerializedName("ordinalNumbers")
    private final Boolean ordinalNumbers;
    @SerializedName("scoreIcon")
    private final int scoreIcon;
    @SerializedName("territory_id")
    private final int territoryId;
    @SerializedName(AshInspectionProtocol.REASON_TIME)
    private final long time;

    public HudCaptModel() {
        this(null, 0L, null, null, 0, 0, 63, null);
    }

    public static HudCaptModel copy$default(HudCaptModel hudCaptModel, String str, long j, Boolean bool, List list, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = hudCaptModel.name;
        }
        if ((i3 & 2) != 0) {
            j = hudCaptModel.time;
        }
        if ((i3 & 4) != 0) {
            bool = hudCaptModel.ordinalNumbers;
        }
        List<HudCaptItemModel> list2 = list;
        if ((i3 & 8) != 0) {
            list2 = hudCaptModel.itemList;
        }
        if ((i3 & 16) != 0) {
            i = hudCaptModel.scoreIcon;
        }
        if ((i3 & 32) != 0) {
            i2 = hudCaptModel.territoryId;
        }
        return hudCaptModel.copy(str, j, bool, list2, i, i2);
    }

    public final String component1() {
        return this.name;
    }

    public final long component2() {
        return this.time;
    }

    public final Boolean component3() {
        return this.ordinalNumbers;
    }

    public final List<HudCaptItemModel> component4() {
        return this.itemList;
    }

    public final int component5() {
        return this.scoreIcon;
    }

    public final int component6() {
        return this.territoryId;
    }

    public final HudCaptModel copy(String name, long j, Boolean bool, List<HudCaptItemModel> itemList, int i, int i2) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(itemList, "itemList");
        return new HudCaptModel(name, j, bool, itemList, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof HudCaptModel) {
            HudCaptModel hudCaptModel = (HudCaptModel) obj;
            return Intrinsics.areEqual(this.name, hudCaptModel.name) && this.time == hudCaptModel.time && Intrinsics.areEqual(this.ordinalNumbers, hudCaptModel.ordinalNumbers) && Intrinsics.areEqual(this.itemList, hudCaptModel.itemList) && this.scoreIcon == hudCaptModel.scoreIcon && this.territoryId == hudCaptModel.territoryId;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((this.name.hashCode() * 31) + Long.hashCode(this.time)) * 31;
        Boolean bool = this.ordinalNumbers;
        return ((((((hashCode + (bool == null ? 0 : bool.hashCode())) * 31) + this.itemList.hashCode()) * 31) + Integer.hashCode(this.scoreIcon)) * 31) + Integer.hashCode(this.territoryId);
    }

    public String toString() {
        String str = this.name;
        long j = this.time;
        Boolean bool = this.ordinalNumbers;
        List<HudCaptItemModel> list = this.itemList;
        int i = this.scoreIcon;
        return "HudCaptModel(name=" + str + ", time=" + j + ", ordinalNumbers=" + bool + ", itemList=" + list + ", scoreIcon=" + i + ", territoryId=" + this.territoryId + ")";
    }

    public HudCaptModel(String name, long j, Boolean bool, List<HudCaptItemModel> itemList, int i, int i2) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(itemList, "itemList");
        this.name = name;
        this.time = j;
        this.ordinalNumbers = bool;
        this.itemList = itemList;
        this.scoreIcon = i;
        this.territoryId = i2;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public HudCaptModel(java.lang.String r2, long r3, java.lang.Boolean r5, java.util.List r6, int r7, int r8, int r9, kotlin.jvm.internal.DefaultConstructorMarker r10) {
        /*
            r1 = this;
            r10 = r9 & 1
            if (r10 == 0) goto L6
            java.lang.String r2 = ""
        L6:
            r10 = r9 & 2
            if (r10 == 0) goto Lc
            r3 = 0
        Lc:
            r10 = r9 & 4
            if (r10 == 0) goto L11
            r5 = 0
        L11:
            r10 = r9 & 8
            if (r10 == 0) goto L19
            java.util.List r6 = kotlin.collections.CollectionsKt.emptyList()
        L19:
            r10 = r9 & 16
            r0 = -1
            if (r10 == 0) goto L1f
            r7 = r0
        L1f:
            r9 = r9 & 32
            if (r9 == 0) goto L28
            r10 = r0
            r8 = r6
            r9 = r7
            r7 = r5
            goto L2c
        L28:
            r10 = r8
            r9 = r7
            r7 = r5
            r8 = r6
        L2c:
            r5 = r3
            r3 = r1
            r4 = r2
            r3.<init>(r4, r5, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.commonui.elements.hud.presentation.hud_screens.capt.HudCaptModel.<init>(java.lang.String, long, java.lang.Boolean, java.util.List, int, int, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    public final String getName() {
        return this.name;
    }

    public final long getTime() {
        return this.time;
    }

    public final Boolean getOrdinalNumbers() {
        return this.ordinalNumbers;
    }

    public final List<HudCaptItemModel> getItemList() {
        return this.itemList;
    }

    public final int getScoreIcon() {
        return this.scoreIcon;
    }

    public final int getTerritoryId() {
        return this.territoryId;
    }

    public final HudCaptScoreIconType getScoreIconType() {
        Object obj;
        Iterator<E> it = HudCaptScoreIconType.getEntries().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((HudCaptScoreIconType) obj).getType() == this.scoreIcon) {
                break;
            }
        }
        HudCaptScoreIconType hudCaptScoreIconType = (HudCaptScoreIconType) obj;
        return hudCaptScoreIconType == null ? HudCaptScoreIconType.SKULL : hudCaptScoreIconType;
    }
}

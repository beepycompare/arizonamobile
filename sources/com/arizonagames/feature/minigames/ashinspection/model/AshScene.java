package com.arizonagames.feature.minigames.ashinspection.model;

import androidx.media3.extractor.text.ttml.TtmlNode;
import com.arizonagames.feature.minigames.ashinspection.R;
import io.appmetrica.analytics.impl.M2;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0080\u0081\u0002\u0018\u0000 \u00162\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0016B-\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\b\u0001\u0010\u0004\u001a\u00020\u0003:\u0002\b\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0017"}, d2 = {"Lcom/arizonagames/feature/minigames/ashinspection/model/AshScene;", "", TtmlNode.ATTR_ID, "", M2.g, "Landroidx/annotation/DrawableRes;", "spots", "", "Lcom/arizonagames/feature/minigames/ashinspection/model/AshSpot;", "<init>", "(Ljava/lang/String;IIILjava/util/List;)V", "getId", "()I", "getBackground", "getSpots", "()Ljava/util/List;", "EMBANKMENT", "SHORE_BUILDING", "PLANE_WRECK", "ROADSIDE_HOUSE", "CITY_RUINS", "GAS_STATION", "Companion", "ash-inspection"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class AshScene {
    private static final EnumEntries $ENTRIES;
    private static final AshScene[] $VALUES;
    public static final AshScene CITY_RUINS;
    public static final Companion Companion;
    public static final AshScene EMBANKMENT;
    public static final AshScene GAS_STATION;
    public static final AshScene PLANE_WRECK;
    public static final AshScene ROADSIDE_HOUSE;
    public static final AshScene SHORE_BUILDING;
    public static final int SPOT_COUNT = 10;
    private final int background;
    private final int id;
    private final List<AshSpot> spots;

    private static final AshScene[] $values() {
        return new AshScene[]{EMBANKMENT, SHORE_BUILDING, PLANE_WRECK, ROADSIDE_HOUSE, CITY_RUINS, GAS_STATION};
    }

    public static EnumEntries<AshScene> getEntries() {
        return $ENTRIES;
    }

    public static AshScene valueOf(String str) {
        return (AshScene) Enum.valueOf(AshScene.class, str);
    }

    public static AshScene[] values() {
        return (AshScene[]) $VALUES.clone();
    }

    private AshScene(String str, int i, int i2, int i3, List list) {
        this.id = i2;
        this.background = i3;
        this.spots = list;
    }

    public final int getBackground() {
        return this.background;
    }

    public final int getId() {
        return this.id;
    }

    public final List<AshSpot> getSpots() {
        return this.spots;
    }

    static {
        AshSpot p;
        AshSpot p2;
        AshSpot p3;
        AshSpot p4;
        AshSpot p5;
        AshSpot p6;
        AshSpot p7;
        AshSpot p8;
        AshSpot p9;
        AshSpot p10;
        AshSpot p11;
        AshSpot p12;
        AshSpot p13;
        AshSpot p14;
        AshSpot p15;
        AshSpot p16;
        AshSpot p17;
        AshSpot p18;
        AshSpot p19;
        AshSpot p20;
        AshSpot p21;
        AshSpot p22;
        AshSpot p23;
        AshSpot p24;
        AshSpot p25;
        AshSpot p26;
        AshSpot p27;
        AshSpot p28;
        AshSpot p29;
        AshSpot p30;
        AshSpot p31;
        AshSpot p32;
        AshSpot p33;
        AshSpot p34;
        AshSpot p35;
        AshSpot p36;
        AshSpot p37;
        AshSpot p38;
        AshSpot p39;
        AshSpot p40;
        AshSpot p41;
        AshSpot p42;
        AshSpot p43;
        AshSpot p44;
        AshSpot p45;
        AshSpot p46;
        AshSpot p47;
        AshSpot p48;
        AshSpot p49;
        AshSpot p50;
        AshSpot p51;
        AshSpot p52;
        AshSpot p53;
        AshSpot p54;
        AshSpot p55;
        AshSpot p56;
        AshSpot p57;
        AshSpot p58;
        AshSpot p59;
        AshSpot p60;
        int i = R.drawable.ash_inspection_scene_embankment;
        p = AshSceneKt.p(0.1406f, 0.4741f, 0.1481f);
        p2 = AshSceneKt.p(0.6078f, 0.7102f, 0.1481f);
        p3 = AshSceneKt.p(0.4167f, 0.8167f, 0.1481f);
        p4 = AshSceneKt.p(0.2115f, 0.6981f, 0.1481f);
        p5 = AshSceneKt.p(0.0896f, 0.8657f, 0.1481f);
        p6 = AshSceneKt.p(0.7339f, 0.4194f, 0.1481f);
        p7 = AshSceneKt.p(0.8406f, 0.5833f, 0.1481f);
        p8 = AshSceneKt.p(0.4583f, 0.5185f, 0.1481f);
        p9 = AshSceneKt.p(0.3599f, 0.3861f, 0.1481f);
        p10 = AshSceneKt.p(0.799f, 0.8463f, 0.1481f);
        EMBANKMENT = new AshScene("EMBANKMENT", 0, 0, i, CollectionsKt.listOf((Object[]) new AshSpot[]{p, p2, p3, p4, p5, p6, p7, p8, p9, p10}));
        int i2 = R.drawable.ash_inspection_scene_shore_building;
        p11 = AshSceneKt.p(0.1151f, 0.5676f, 0.1074f);
        p12 = AshSceneKt.p(0.1281f, 0.7528f, 0.1259f);
        p13 = AshSceneKt.p(0.2151f, 0.8574f, 0.1407f);
        p14 = AshSceneKt.p(0.3521f, 0.6898f, 0.1259f);
        p15 = AshSceneKt.p(0.4479f, 0.6972f, 0.1259f);
        p16 = AshSceneKt.p(0.4651f, 0.8602f, 0.1407f);
        p17 = AshSceneKt.p(0.5672f, 0.7556f, 0.1259f);
        p18 = AshSceneKt.p(0.6932f, 0.675f, 0.1259f);
        p19 = AshSceneKt.p(0.775f, 0.5704f, 0.1074f);
        p20 = AshSceneKt.p(0.8448f, 0.6787f, 0.1259f);
        SHORE_BUILDING = new AshScene("SHORE_BUILDING", 1, 1, i2, CollectionsKt.listOf((Object[]) new AshSpot[]{p11, p12, p13, p14, p15, p16, p17, p18, p19, p20}));
        int i3 = R.drawable.ash_inspection_scene_plane_wreck;
        p21 = AshSceneKt.p(0.074f, 0.6241f, 0.1259f);
        p22 = AshSceneKt.p(0.113f, 0.725f, 0.1259f);
        p23 = AshSceneKt.p(0.1781f, 0.8574f, 0.1407f);
        p24 = AshSceneKt.p(0.3318f, 0.5361f, 0.1074f);
        p25 = AshSceneKt.p(0.4172f, 0.6519f, 0.1259f);
        p26 = AshSceneKt.p(0.4938f, 0.7759f, 0.1407f);
        p27 = AshSceneKt.p(0.5958f, 0.65f, 0.1259f);
        p28 = AshSceneKt.p(0.6979f, 0.7741f, 0.1407f);
        p29 = AshSceneKt.p(0.801f, 0.6898f, 0.1259f);
        p30 = AshSceneKt.p(0.8479f, 0.8556f, 0.1407f);
        PLANE_WRECK = new AshScene("PLANE_WRECK", 2, 2, i3, CollectionsKt.listOf((Object[]) new AshSpot[]{p21, p22, p23, p24, p25, p26, p27, p28, p29, p30}));
        int i4 = R.drawable.ash_inspection_scene_roadside_house;
        p31 = AshSceneKt.p(0.1302f, 0.7389f, 0.1259f);
        p32 = AshSceneKt.p(0.225f, 0.8426f, 0.1407f);
        p33 = AshSceneKt.p(0.324f, 0.7361f, 0.1259f);
        p34 = AshSceneKt.p(0.3901f, 0.8148f, 0.1407f);
        p35 = AshSceneKt.p(0.612f, 0.5102f, 0.1074f);
        p36 = AshSceneKt.p(0.7552f, 0.5324f, 0.1074f);
        p37 = AshSceneKt.p(0.7208f, 0.337f, 0.1074f);
        p38 = AshSceneKt.p(0.8672f, 0.8009f, 0.1407f);
        p39 = AshSceneKt.p(0.6542f, 0.8176f, 0.1407f);
        p40 = AshSceneKt.p(0.5542f, 0.7213f, 0.1259f);
        ROADSIDE_HOUSE = new AshScene("ROADSIDE_HOUSE", 3, 3, i4, CollectionsKt.listOf((Object[]) new AshSpot[]{p31, p32, p33, p34, p35, p36, p37, p38, p39, p40}));
        int i5 = R.drawable.ash_inspection_scene_city_ruins;
        p41 = AshSceneKt.p(0.1339f, 0.7704f, 0.1259f);
        p42 = AshSceneKt.p(0.225f, 0.8722f, 0.1407f);
        p43 = AshSceneKt.p(0.3161f, 0.7694f, 0.1259f);
        p44 = AshSceneKt.p(0.4313f, 0.85f, 0.1407f);
        p45 = AshSceneKt.p(0.5589f, 0.7491f, 0.1259f);
        p46 = AshSceneKt.p(0.3729f, 0.55f, 0.1074f);
        p47 = AshSceneKt.p(0.476f, 0.5704f, 0.1074f);
        p48 = AshSceneKt.p(0.5349f, 0.5398f, 0.1074f);
        p49 = AshSceneKt.p(0.7151f, 0.7454f, 0.1259f);
        p50 = AshSceneKt.p(0.8948f, 0.7852f, 0.1407f);
        CITY_RUINS = new AshScene("CITY_RUINS", 4, 4, i5, CollectionsKt.listOf((Object[]) new AshSpot[]{p41, p42, p43, p44, p45, p46, p47, p48, p49, p50}));
        int i6 = R.drawable.ash_inspection_scene_gas_station;
        p51 = AshSceneKt.p(0.1151f, 0.6139f, 0.1259f);
        p52 = AshSceneKt.p(0.175f, 0.7028f, 0.1259f);
        p53 = AshSceneKt.p(0.1292f, 0.85f, 0.1407f);
        p54 = AshSceneKt.p(0.3031f, 0.8213f, 0.1407f);
        p55 = AshSceneKt.p(0.3771f, 0.6546f, 0.1259f);
        p56 = AshSceneKt.p(0.549f, 0.6213f, 0.1259f);
        p57 = AshSceneKt.p(0.5302f, 0.7694f, 0.1259f);
        p58 = AshSceneKt.p(0.6922f, 0.6796f, 0.1259f);
        p59 = AshSceneKt.p(0.7651f, 0.8037f, 0.1407f);
        p60 = AshSceneKt.p(0.8802f, 0.8204f, 0.1407f);
        GAS_STATION = new AshScene("GAS_STATION", 5, 5, i6, CollectionsKt.listOf((Object[]) new AshSpot[]{p51, p52, p53, p54, p55, p56, p57, p58, p59, p60}));
        AshScene[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        Companion = new Companion(null);
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/arizonagames/feature/minigames/ashinspection/model/AshScene$Companion;", "", "<init>", "()V", "SPOT_COUNT", "", "byId", "Lcom/arizonagames/feature/minigames/ashinspection/model/AshScene;", TtmlNode.ATTR_ID, "ash-inspection"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final AshScene byId(int i) {
            Object obj;
            Iterator<E> it = AshScene.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (((AshScene) obj).getId() == i) {
                    break;
                }
            }
            return (AshScene) obj;
        }
    }
}

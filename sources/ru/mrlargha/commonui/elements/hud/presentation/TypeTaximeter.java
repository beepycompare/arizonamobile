package ru.mrlargha.commonui.elements.hud.presentation;

import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\bF\b\u0086\u0081\u0002\u0018\u0000 H2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001HB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>j\u0002\b?j\u0002\b@j\u0002\bAj\u0002\bBj\u0002\bCj\u0002\bDj\u0002\bEj\u0002\bFj\u0002\bG¨\u0006I"}, d2 = {"Lru/mrlargha/commonui/elements/hud/presentation/TypeTaximeter;", "", TtmlNode.ATTR_ID, "", "<init>", "(Ljava/lang/String;II)V", "getId", "()I", "TAXI", "BUS", "TRUCK", "DELIVERY", "DRIFT_POINT", "HALLOWEEN", "DEMORGAN", "ARMY_SECOND", "EASTER_RELAY", "FARMER_HEALTH", "SOCCER_GOALS", "EASTER_CHICKEN", "AIRPLANE", "RECORDING", "INTERCEPTION_DATA", "KILLING_ALIENS", "SPACE_RACE_1", "SPACE_RACE_2", "HEIGHT", "NOISE_LEVEL", "ACCUMULATED_ENERGY", "DISTANCE_TO_HOME", "BUS_CONDITION", "KILLED_ZOMBIES", "ZOMBIE_MODE", "HALLOWEENS_COINS", "LORD_RINGS", "GHOSTS", "FRANCLIN_STEIN", "CONDITION_SLED", "BROKING_ICE", "DELIVERY_GIFTS", "NEW_YEAR_TAXI", "SEARCH_CRYSTALS", "ROLLING_SNOWBALL", "CONDITION_PACKAGE", "BASE_JUMPING", "SUPPLY", "SHOOTING_GALLERY", "COMBINE_CONDITION", "ESCAPE", "TOFU_COOLING", "RACE_POSITION", "DRIFT", "FIRE_FIGHTER_GATHERING", "FIRE_FIGHTER_CHECK", "FIRE_FIGHTER_CHECKING", "WEREWOLF_HUMAN", "WEREWOLF", "PLAGUE_ZONE", "PLAGUE_SHIP", "GHOST_RIFT", "EPIDEMIC_ZONE", "TEAM_SCORE", "DAMAGE_ASSESSMENT", "BIMO_DEFENSE", "LUMINA_ESCORT", "VICTOR_CHASE", "DOOR_HACK", "SHIELD_SUBSTATIONS", "BOSS_KRAMP", "BOSS_VICTOR", "CHARITY_COVERAGE", "SANTA_CAR", "Companion", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class TypeTaximeter {
    private static final EnumEntries $ENTRIES;
    private static final TypeTaximeter[] $VALUES;
    public static final Companion Companion;
    private final int id;
    public static final TypeTaximeter TAXI = new TypeTaximeter("TAXI", 0, 0);
    public static final TypeTaximeter BUS = new TypeTaximeter("BUS", 1, 1);
    public static final TypeTaximeter TRUCK = new TypeTaximeter("TRUCK", 2, 2);
    public static final TypeTaximeter DELIVERY = new TypeTaximeter("DELIVERY", 3, 3);
    public static final TypeTaximeter DRIFT_POINT = new TypeTaximeter("DRIFT_POINT", 4, 4);
    public static final TypeTaximeter HALLOWEEN = new TypeTaximeter("HALLOWEEN", 5, 5);
    public static final TypeTaximeter DEMORGAN = new TypeTaximeter("DEMORGAN", 6, 6);
    public static final TypeTaximeter ARMY_SECOND = new TypeTaximeter("ARMY_SECOND", 7, 7);
    public static final TypeTaximeter EASTER_RELAY = new TypeTaximeter("EASTER_RELAY", 8, 8);
    public static final TypeTaximeter FARMER_HEALTH = new TypeTaximeter("FARMER_HEALTH", 9, 9);
    public static final TypeTaximeter SOCCER_GOALS = new TypeTaximeter("SOCCER_GOALS", 10, 10);
    public static final TypeTaximeter EASTER_CHICKEN = new TypeTaximeter("EASTER_CHICKEN", 11, 11);
    public static final TypeTaximeter AIRPLANE = new TypeTaximeter("AIRPLANE", 12, 12);
    public static final TypeTaximeter RECORDING = new TypeTaximeter("RECORDING", 13, 13);
    public static final TypeTaximeter INTERCEPTION_DATA = new TypeTaximeter("INTERCEPTION_DATA", 14, 14);
    public static final TypeTaximeter KILLING_ALIENS = new TypeTaximeter("KILLING_ALIENS", 15, 15);
    public static final TypeTaximeter SPACE_RACE_1 = new TypeTaximeter("SPACE_RACE_1", 16, 16);
    public static final TypeTaximeter SPACE_RACE_2 = new TypeTaximeter("SPACE_RACE_2", 17, 17);
    public static final TypeTaximeter HEIGHT = new TypeTaximeter("HEIGHT", 18, 18);
    public static final TypeTaximeter NOISE_LEVEL = new TypeTaximeter("NOISE_LEVEL", 19, 19);
    public static final TypeTaximeter ACCUMULATED_ENERGY = new TypeTaximeter("ACCUMULATED_ENERGY", 20, 20);
    public static final TypeTaximeter DISTANCE_TO_HOME = new TypeTaximeter("DISTANCE_TO_HOME", 21, 21);
    public static final TypeTaximeter BUS_CONDITION = new TypeTaximeter("BUS_CONDITION", 22, 22);
    public static final TypeTaximeter KILLED_ZOMBIES = new TypeTaximeter("KILLED_ZOMBIES", 23, 23);
    public static final TypeTaximeter ZOMBIE_MODE = new TypeTaximeter("ZOMBIE_MODE", 24, 24);
    public static final TypeTaximeter HALLOWEENS_COINS = new TypeTaximeter("HALLOWEENS_COINS", 25, 25);
    public static final TypeTaximeter LORD_RINGS = new TypeTaximeter("LORD_RINGS", 26, 26);
    public static final TypeTaximeter GHOSTS = new TypeTaximeter("GHOSTS", 27, 27);
    public static final TypeTaximeter FRANCLIN_STEIN = new TypeTaximeter("FRANCLIN_STEIN", 28, 28);
    public static final TypeTaximeter CONDITION_SLED = new TypeTaximeter("CONDITION_SLED", 29, 30);
    public static final TypeTaximeter BROKING_ICE = new TypeTaximeter("BROKING_ICE", 30, 31);
    public static final TypeTaximeter DELIVERY_GIFTS = new TypeTaximeter("DELIVERY_GIFTS", 31, 32);
    public static final TypeTaximeter NEW_YEAR_TAXI = new TypeTaximeter("NEW_YEAR_TAXI", 32, 33);
    public static final TypeTaximeter SEARCH_CRYSTALS = new TypeTaximeter("SEARCH_CRYSTALS", 33, 34);
    public static final TypeTaximeter ROLLING_SNOWBALL = new TypeTaximeter("ROLLING_SNOWBALL", 34, 35);
    public static final TypeTaximeter CONDITION_PACKAGE = new TypeTaximeter("CONDITION_PACKAGE", 35, 36);
    public static final TypeTaximeter BASE_JUMPING = new TypeTaximeter("BASE_JUMPING", 36, 37);
    public static final TypeTaximeter SUPPLY = new TypeTaximeter("SUPPLY", 37, 38);
    public static final TypeTaximeter SHOOTING_GALLERY = new TypeTaximeter("SHOOTING_GALLERY", 38, 39);
    public static final TypeTaximeter COMBINE_CONDITION = new TypeTaximeter("COMBINE_CONDITION", 39, 40);
    public static final TypeTaximeter ESCAPE = new TypeTaximeter("ESCAPE", 40, 41);
    public static final TypeTaximeter TOFU_COOLING = new TypeTaximeter("TOFU_COOLING", 41, 42);
    public static final TypeTaximeter RACE_POSITION = new TypeTaximeter("RACE_POSITION", 42, 43);
    public static final TypeTaximeter DRIFT = new TypeTaximeter("DRIFT", 43, 44);
    public static final TypeTaximeter FIRE_FIGHTER_GATHERING = new TypeTaximeter("FIRE_FIGHTER_GATHERING", 44, 45);
    public static final TypeTaximeter FIRE_FIGHTER_CHECK = new TypeTaximeter("FIRE_FIGHTER_CHECK", 45, 46);
    public static final TypeTaximeter FIRE_FIGHTER_CHECKING = new TypeTaximeter("FIRE_FIGHTER_CHECKING", 46, 47);
    public static final TypeTaximeter WEREWOLF_HUMAN = new TypeTaximeter("WEREWOLF_HUMAN", 47, 48);
    public static final TypeTaximeter WEREWOLF = new TypeTaximeter("WEREWOLF", 48, 49);
    public static final TypeTaximeter PLAGUE_ZONE = new TypeTaximeter("PLAGUE_ZONE", 49, 50);
    public static final TypeTaximeter PLAGUE_SHIP = new TypeTaximeter("PLAGUE_SHIP", 50, 51);
    public static final TypeTaximeter GHOST_RIFT = new TypeTaximeter("GHOST_RIFT", 51, 52);
    public static final TypeTaximeter EPIDEMIC_ZONE = new TypeTaximeter("EPIDEMIC_ZONE", 52, 53);
    public static final TypeTaximeter TEAM_SCORE = new TypeTaximeter("TEAM_SCORE", 53, 54);
    public static final TypeTaximeter DAMAGE_ASSESSMENT = new TypeTaximeter("DAMAGE_ASSESSMENT", 54, 55);
    public static final TypeTaximeter BIMO_DEFENSE = new TypeTaximeter("BIMO_DEFENSE", 55, 56);
    public static final TypeTaximeter LUMINA_ESCORT = new TypeTaximeter("LUMINA_ESCORT", 56, 57);
    public static final TypeTaximeter VICTOR_CHASE = new TypeTaximeter("VICTOR_CHASE", 57, 58);
    public static final TypeTaximeter DOOR_HACK = new TypeTaximeter("DOOR_HACK", 58, 59);
    public static final TypeTaximeter SHIELD_SUBSTATIONS = new TypeTaximeter("SHIELD_SUBSTATIONS", 59, 60);
    public static final TypeTaximeter BOSS_KRAMP = new TypeTaximeter("BOSS_KRAMP", 60, 61);
    public static final TypeTaximeter BOSS_VICTOR = new TypeTaximeter("BOSS_VICTOR", 61, 62);
    public static final TypeTaximeter CHARITY_COVERAGE = new TypeTaximeter("CHARITY_COVERAGE", 62, 63);
    public static final TypeTaximeter SANTA_CAR = new TypeTaximeter("SANTA_CAR", 63, 64);

    private static final TypeTaximeter[] $values() {
        return new TypeTaximeter[]{TAXI, BUS, TRUCK, DELIVERY, DRIFT_POINT, HALLOWEEN, DEMORGAN, ARMY_SECOND, EASTER_RELAY, FARMER_HEALTH, SOCCER_GOALS, EASTER_CHICKEN, AIRPLANE, RECORDING, INTERCEPTION_DATA, KILLING_ALIENS, SPACE_RACE_1, SPACE_RACE_2, HEIGHT, NOISE_LEVEL, ACCUMULATED_ENERGY, DISTANCE_TO_HOME, BUS_CONDITION, KILLED_ZOMBIES, ZOMBIE_MODE, HALLOWEENS_COINS, LORD_RINGS, GHOSTS, FRANCLIN_STEIN, CONDITION_SLED, BROKING_ICE, DELIVERY_GIFTS, NEW_YEAR_TAXI, SEARCH_CRYSTALS, ROLLING_SNOWBALL, CONDITION_PACKAGE, BASE_JUMPING, SUPPLY, SHOOTING_GALLERY, COMBINE_CONDITION, ESCAPE, TOFU_COOLING, RACE_POSITION, DRIFT, FIRE_FIGHTER_GATHERING, FIRE_FIGHTER_CHECK, FIRE_FIGHTER_CHECKING, WEREWOLF_HUMAN, WEREWOLF, PLAGUE_ZONE, PLAGUE_SHIP, GHOST_RIFT, EPIDEMIC_ZONE, TEAM_SCORE, DAMAGE_ASSESSMENT, BIMO_DEFENSE, LUMINA_ESCORT, VICTOR_CHASE, DOOR_HACK, SHIELD_SUBSTATIONS, BOSS_KRAMP, BOSS_VICTOR, CHARITY_COVERAGE, SANTA_CAR};
    }

    public static EnumEntries<TypeTaximeter> getEntries() {
        return $ENTRIES;
    }

    public static TypeTaximeter valueOf(String str) {
        return (TypeTaximeter) Enum.valueOf(TypeTaximeter.class, str);
    }

    public static TypeTaximeter[] values() {
        return (TypeTaximeter[]) $VALUES.clone();
    }

    private TypeTaximeter(String str, int i, int i2) {
        this.id = i2;
    }

    public final int getId() {
        return this.id;
    }

    static {
        TypeTaximeter[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        Companion = new Companion(null);
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lru/mrlargha/commonui/elements/hud/presentation/TypeTaximeter$Companion;", "", "<init>", "()V", "valueOf", "Lru/mrlargha/commonui/elements/hud/presentation/TypeTaximeter;", "value", "", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final TypeTaximeter valueOf(int i) {
            Object obj;
            Iterator<E> it = TypeTaximeter.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (((TypeTaximeter) obj).getId() == i) {
                    break;
                }
            }
            TypeTaximeter typeTaximeter = (TypeTaximeter) obj;
            return typeTaximeter == null ? TypeTaximeter.TAXI : typeTaximeter;
        }
    }
}

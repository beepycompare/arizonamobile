package ru.mrlargha.commonui.core;

import androidx.appcompat.app.AppCompatDelegate;
import androidx.compose.runtime.GapComposerKt;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.media3.extractor.ts.TsExtractor;
import com.miami.game.core.settings.SettingsInteractor;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.metadata.internal.metadata.builtins.BuiltInsProtoBuf;
import okhttp3.internal.ws.WebSocketProtocol;
import ru.mrlargha.commonui.elements.hud.presentation.view.RodinaTrainSpeedGaugeView;
@Metadata(d1 = {"\u0000\u0019\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0003\b¤\u0001\b\u0086\u0081\u0002\u0018\u0000 ¨\u00012\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002¨\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>j\u0002\b?j\u0002\b@j\u0002\bAj\u0002\bBj\u0002\bCj\u0002\bDj\u0002\bEj\u0002\bFj\u0002\bGj\u0002\bHj\u0002\bIj\u0002\bJj\u0002\bKj\u0002\bLj\u0002\bMj\u0002\bNj\u0002\bOj\u0002\bPj\u0002\bQj\u0002\bRj\u0002\bSj\u0002\bTj\u0002\bUj\u0002\bVj\u0002\bWj\u0002\bXj\u0002\bYj\u0002\bZj\u0002\b[j\u0002\b\\j\u0002\b]j\u0002\b^j\u0002\b_j\u0002\b`j\u0002\baj\u0002\bbj\u0002\bcj\u0002\bdj\u0002\bej\u0002\bfj\u0002\bgj\u0002\bhj\u0002\bij\u0002\bjj\u0002\bkj\u0002\blj\u0002\bmj\u0002\bnj\u0002\boj\u0002\bpj\u0002\bqj\u0002\brj\u0002\bsj\u0002\btj\u0002\buj\u0002\bvj\u0002\bwj\u0002\bxj\u0002\byj\u0002\bzj\u0002\b{j\u0002\b|j\u0002\b}j\u0002\b~j\u0002\b\u007fj\u0003\b\u0080\u0001j\u0003\b\u0081\u0001j\u0003\b\u0082\u0001j\u0003\b\u0083\u0001j\u0003\b\u0084\u0001j\u0003\b\u0085\u0001j\u0003\b\u0086\u0001j\u0003\b\u0087\u0001j\u0003\b\u0088\u0001j\u0003\b\u0089\u0001j\u0003\b\u008a\u0001j\u0003\b\u008b\u0001j\u0003\b\u008c\u0001j\u0003\b\u008d\u0001j\u0003\b\u008e\u0001j\u0003\b\u008f\u0001j\u0003\b\u0090\u0001j\u0003\b\u0091\u0001j\u0003\b\u0092\u0001j\u0003\b\u0093\u0001j\u0003\b\u0094\u0001j\u0003\b\u0095\u0001j\u0003\b\u0096\u0001j\u0003\b\u0097\u0001j\u0003\b\u0098\u0001j\u0003\b\u0099\u0001j\u0003\b\u009a\u0001j\u0003\b\u009b\u0001j\u0003\b\u009c\u0001j\u0003\b\u009d\u0001j\u0003\b\u009e\u0001j\u0003\b\u009f\u0001j\u0003\b \u0001j\u0003\b¡\u0001j\u0003\b¢\u0001j\u0003\b£\u0001j\u0003\b¤\u0001j\u0003\b¥\u0001j\u0003\b¦\u0001j\u0003\b§\u0001¨\u0006©\u0001"}, d2 = {"Lru/mrlargha/commonui/core/UIElementID;", "", TtmlNode.ATTR_ID, "", "projectType", "Lru/mrlargha/commonui/core/ProjectType;", "<init>", "(Ljava/lang/String;IILru/mrlargha/commonui/core/ProjectType;)V", "getId", "()I", "getProjectType", "()Lru/mrlargha/commonui/core/ProjectType;", "COMMAND_BINDER", "VOICE_SETTINGS", "VOICE_PLAYERS_SETTINGS", "DIALOG", "RADIAL_MENU", "SNACKBAR", "ANIMATION_MENU", "HUD", "AUTHORIZATION", "RODINA_SELECT_CHARACTER", "RODINA_PARK_MENU", "RODINA_VEHICLE_DOCUMENT", "RODINA_REGISTRATION_REFERRAL", "RODINA_REFERRAL", "QUEST_DIALOG", "RODINA_CAPTURE", "PERSONAL_PROPERTY", "RODINA_EMPLOYMENT_CENTER", "RODINA_SHOP_SCREEN", "RODINA_VEHICLE_LIST", "RODINA_METAL_DETECTOR", "RODINA_JOB_MAIN_SCREEN", "RODINA_JOB_RATING_SCREEN", "RODINA_JOB_CONTRACTS_SCREEN", "UNIVERSAL_ACTION", "RODINA_CONTAINER_SCREEN", "RODINA_LATCHKEY_SCREEN", "RODINA_EXCAVATION_SCREEN", "QUESTS_SCREEN", "RODINA_LICENSE_PLATES_SCREEN", "RODINA_SERVICE_STATION", "RODINA_MOBILE_PHONE", "DICE_SCREEN", "RODINA_UNIVERSAL_MENU", "RODINA_DRIFT_SCORE_SCREEN", "RODINA_CAPTCHA_SCREEN", "ARIZONA_PASS_PROMO", "USER_BATTLE_PASS", "MAIN_BATTLE_PASS", "NEWBIE_BATTLE_PASS", "ARIZONA_DONATE_SHOP", "ARIZONA_CONTAINER", "ARIZONA_CURRENT_CONTAINER", "ARIZONA_CONTAINER_REWARDS", "ARIZONA_ACTION", "ARIZONA_MOBILE_PHONE", "ARIZONA_GAS_STATION", "CINEMA_EFFECT", "RODINA_NEW_QUEST", "ARIZONA_VEHICLE_PLATE", "INVENTORY", "INTERACTION_BUTTON", "MAIN_MENU", "ARIZONA_STREET_FOOD", "PLAYER_LIST", "TRADE", "CRAFT", "WORKSHOP", "ARIZONA_GLOVO", "ARIZONA_LAVKA", "INPUT_LAYOUT", "STREAM_VIDEO", "INVENTORY_SECURITY_SCREEN", "INVENTORY_WAREHOUSE", "INVENTORY_VEHICLE_SCREEN", "INVENTORY_WALLET_SCREEN", "PRODUCTS_SCREEN", "RODINA_CHOOSE_INTERIOR", "RODINA_UPGRADE_HOME", "UNKNOWN", "PREVIEW_USER_INVENTORY", "VIDEO_ADVICE", "TUNING_SCREEN", "EMPLOYMENT_TASK", "CASE_ROULETTE", "FLASH_GRENADE", "SHOOTING_GALLERY", "FRACTION_STAT", "ARIZONA_SITUATION", "ARIZONA_FISHING", "ARIZONA_NEW_CONTAINER", "ARIZONA_BANNERS", "ARIZONA_BUSINESS", "TRAIN_JOB", "COLLECTOR_JOB", "HINTS", "DAILY_REWARD", "LINKING", "SKILLS", "CARS", "HOUSES", "POTIONS", "CASINO", "REWARDS_SCREEN", "BLUEPRINT", "BATTLE_PASS", SettingsInteractor.SettingsKey, "CATALOG", "NEIGHBOR_GAME_TASK", "NEIGHBOR_GAME", "ARIZONA_DOCUMENTS", "IN_GAME_KEYBOARD", "GROOMING", "AGREEMENT_SCREEN", "FAMILY_RODINA", "RODINA_EVENT", "BP_EVENT_CHOICE", "CONVEYOR_GAME", "IMPROVEMENT_PREMIUM_VIP", "CASES", "FAMILY_ARIZONA", "STARTER_PACK_RODINA", "TEST", "ARIZONA_GHETTO", "KILLER", "RODINA_PROMO", "RODINA_QUESTS", "ARIZONA_EVENT", "SPAWN_SELECTION", "TRANSPORT_SHOP", "RATING", "CERTIFICATE", "AZ_ROULETTE", "SELECTOR", "EMPLOYMENT_CENTER", "ARIZONA_RATING", "RODINA_ACCS_CERTIFICATE", "ARIZONA_PROMO", "FISHING_BACKEND", "PHONE_NUMBER", "ATM_MINIGAME", "MAIL", "CRAFT_FRANKENSTEIN", "ARIZONA_BANK", "PLAYER_VIEW", "EXCHANGE_GIFTS", "RODINA_MISSION_INFO", "ARIZONA_IMAGE_VIEWER", "ORGANIZATION", "RODINA_TOFU_DELIVERY", "RODINA_INFLUENCE_ZONES", "GARAGE", "RODINA_DONATION_PIGGY_BANK", "MINIGAMES_COORDINATOR", "RODINA_SEARCH_FOR_CLUE", "MEDIA_MINIGAME", "ARIZONA_NEW_YEAR_GIFTS", "ARIZONA_ASH_INSPECTION", "GLIMMER_SCANNER_MINIGAME", "ARIZONA_NEW_YEAR_MAIL", "ARIZONA_FISHING_GAME", "ARIZONA_FISH_CUTTING", "ARIZONA_CUP_GAME", "ARIZONA_GIFT_NOTE", "ARIZONA_SANTA_CHASE_INTRO", "ARIZONA_MOON_BONUSES", "Companion", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class UIElementID {
    private static final EnumEntries $ENTRIES;
    private static final UIElementID[] $VALUES;
    public static final Companion Companion;
    private final int id;
    private final ProjectType projectType;
    public static final UIElementID COMMAND_BINDER = new UIElementID("COMMAND_BINDER", 0, 1, ProjectType.COMMON);
    public static final UIElementID VOICE_SETTINGS = new UIElementID("VOICE_SETTINGS", 1, 2, ProjectType.COMMON);
    public static final UIElementID VOICE_PLAYERS_SETTINGS = new UIElementID("VOICE_PLAYERS_SETTINGS", 2, 3, ProjectType.COMMON);
    public static final UIElementID DIALOG = new UIElementID("DIALOG", 3, 4, ProjectType.COMMON);
    public static final UIElementID RADIAL_MENU = new UIElementID("RADIAL_MENU", 4, 5, ProjectType.COMMON);
    public static final UIElementID SNACKBAR = new UIElementID("SNACKBAR", 5, 6, ProjectType.COMMON);
    public static final UIElementID ANIMATION_MENU = new UIElementID("ANIMATION_MENU", 6, 7, ProjectType.COMMON);
    public static final UIElementID HUD = new UIElementID("HUD", 7, 8, ProjectType.COMMON);
    public static final UIElementID AUTHORIZATION = new UIElementID("AUTHORIZATION", 8, 9, ProjectType.COMMON);
    public static final UIElementID RODINA_SELECT_CHARACTER = new UIElementID("RODINA_SELECT_CHARACTER", 9, 10, ProjectType.RODINA);
    public static final UIElementID RODINA_PARK_MENU = new UIElementID("RODINA_PARK_MENU", 10, 11, ProjectType.RODINA);
    public static final UIElementID RODINA_VEHICLE_DOCUMENT = new UIElementID("RODINA_VEHICLE_DOCUMENT", 11, 12, ProjectType.RODINA);
    public static final UIElementID RODINA_REGISTRATION_REFERRAL = new UIElementID("RODINA_REGISTRATION_REFERRAL", 12, 13, ProjectType.RODINA);
    public static final UIElementID RODINA_REFERRAL = new UIElementID("RODINA_REFERRAL", 13, 14, ProjectType.RODINA);
    public static final UIElementID QUEST_DIALOG = new UIElementID("QUEST_DIALOG", 14, 15, ProjectType.COMMON);
    public static final UIElementID RODINA_CAPTURE = new UIElementID("RODINA_CAPTURE", 15, 16, ProjectType.RODINA);
    public static final UIElementID PERSONAL_PROPERTY = new UIElementID("PERSONAL_PROPERTY", 16, 17, ProjectType.COMMON);
    public static final UIElementID RODINA_EMPLOYMENT_CENTER = new UIElementID("RODINA_EMPLOYMENT_CENTER", 17, 18, ProjectType.RODINA);
    public static final UIElementID RODINA_SHOP_SCREEN = new UIElementID("RODINA_SHOP_SCREEN", 18, 19, ProjectType.RODINA);
    public static final UIElementID RODINA_VEHICLE_LIST = new UIElementID("RODINA_VEHICLE_LIST", 19, 20, ProjectType.RODINA);
    public static final UIElementID RODINA_METAL_DETECTOR = new UIElementID("RODINA_METAL_DETECTOR", 20, 21, ProjectType.COMMON);
    public static final UIElementID RODINA_JOB_MAIN_SCREEN = new UIElementID("RODINA_JOB_MAIN_SCREEN", 21, 22, ProjectType.RODINA);
    public static final UIElementID RODINA_JOB_RATING_SCREEN = new UIElementID("RODINA_JOB_RATING_SCREEN", 22, 23, ProjectType.RODINA);
    public static final UIElementID RODINA_JOB_CONTRACTS_SCREEN = new UIElementID("RODINA_JOB_CONTRACTS_SCREEN", 23, 24, ProjectType.RODINA);
    public static final UIElementID UNIVERSAL_ACTION = new UIElementID("UNIVERSAL_ACTION", 24, 25, ProjectType.COMMON);
    public static final UIElementID RODINA_CONTAINER_SCREEN = new UIElementID("RODINA_CONTAINER_SCREEN", 25, 26, ProjectType.RODINA);
    public static final UIElementID RODINA_LATCHKEY_SCREEN = new UIElementID("RODINA_LATCHKEY_SCREEN", 26, 27, ProjectType.RODINA);
    public static final UIElementID RODINA_EXCAVATION_SCREEN = new UIElementID("RODINA_EXCAVATION_SCREEN", 27, 28, ProjectType.COMMON);
    public static final UIElementID QUESTS_SCREEN = new UIElementID("QUESTS_SCREEN", 28, 29, ProjectType.COMMON);
    public static final UIElementID RODINA_LICENSE_PLATES_SCREEN = new UIElementID("RODINA_LICENSE_PLATES_SCREEN", 29, 30, ProjectType.RODINA);
    public static final UIElementID RODINA_SERVICE_STATION = new UIElementID("RODINA_SERVICE_STATION", 30, 31, ProjectType.RODINA);
    public static final UIElementID RODINA_MOBILE_PHONE = new UIElementID("RODINA_MOBILE_PHONE", 31, 32, ProjectType.RODINA);
    public static final UIElementID DICE_SCREEN = new UIElementID("DICE_SCREEN", 32, 33, ProjectType.COMMON);
    public static final UIElementID RODINA_UNIVERSAL_MENU = new UIElementID("RODINA_UNIVERSAL_MENU", 33, 34, ProjectType.RODINA);
    public static final UIElementID RODINA_DRIFT_SCORE_SCREEN = new UIElementID("RODINA_DRIFT_SCORE_SCREEN", 34, 35, ProjectType.RODINA);
    public static final UIElementID RODINA_CAPTCHA_SCREEN = new UIElementID("RODINA_CAPTCHA_SCREEN", 35, 37, ProjectType.RODINA);
    public static final UIElementID ARIZONA_PASS_PROMO = new UIElementID("ARIZONA_PASS_PROMO", 36, 38, ProjectType.ARIZONA);
    public static final UIElementID USER_BATTLE_PASS = new UIElementID("USER_BATTLE_PASS", 37, 39, ProjectType.COMMON);
    public static final UIElementID MAIN_BATTLE_PASS = new UIElementID("MAIN_BATTLE_PASS", 38, 40, ProjectType.COMMON);
    public static final UIElementID NEWBIE_BATTLE_PASS = new UIElementID("NEWBIE_BATTLE_PASS", 39, 41, ProjectType.COMMON);
    public static final UIElementID ARIZONA_DONATE_SHOP = new UIElementID("ARIZONA_DONATE_SHOP", 40, 42, ProjectType.COMMON);
    public static final UIElementID ARIZONA_CONTAINER = new UIElementID("ARIZONA_CONTAINER", 41, 43, ProjectType.ARIZONA);
    public static final UIElementID ARIZONA_CURRENT_CONTAINER = new UIElementID("ARIZONA_CURRENT_CONTAINER", 42, 44, ProjectType.COMMON);
    public static final UIElementID ARIZONA_CONTAINER_REWARDS = new UIElementID("ARIZONA_CONTAINER_REWARDS", 43, 45, ProjectType.COMMON);
    public static final UIElementID ARIZONA_ACTION = new UIElementID("ARIZONA_ACTION", 44, 46, ProjectType.ARIZONA);
    public static final UIElementID ARIZONA_MOBILE_PHONE = new UIElementID("ARIZONA_MOBILE_PHONE", 45, 47, ProjectType.ARIZONA);
    public static final UIElementID ARIZONA_GAS_STATION = new UIElementID("ARIZONA_GAS_STATION", 46, 48, ProjectType.COMMON);
    public static final UIElementID CINEMA_EFFECT = new UIElementID("CINEMA_EFFECT", 47, 49, ProjectType.COMMON);
    public static final UIElementID RODINA_NEW_QUEST = new UIElementID("RODINA_NEW_QUEST", 48, 50, ProjectType.COMMON);
    public static final UIElementID ARIZONA_VEHICLE_PLATE = new UIElementID("ARIZONA_VEHICLE_PLATE", 49, 51, ProjectType.ARIZONA);
    public static final UIElementID INVENTORY = new UIElementID("INVENTORY", 50, 52, ProjectType.COMMON);
    public static final UIElementID INTERACTION_BUTTON = new UIElementID("INTERACTION_BUTTON", 51, 53, ProjectType.COMMON);
    public static final UIElementID MAIN_MENU = new UIElementID("MAIN_MENU", 52, 54, ProjectType.COMMON);
    public static final UIElementID ARIZONA_STREET_FOOD = new UIElementID("ARIZONA_STREET_FOOD", 53, 55, ProjectType.COMMON);
    public static final UIElementID PLAYER_LIST = new UIElementID("PLAYER_LIST", 54, 56, ProjectType.COMMON);
    public static final UIElementID TRADE = new UIElementID("TRADE", 55, 57, ProjectType.COMMON);
    public static final UIElementID CRAFT = new UIElementID("CRAFT", 56, 58, ProjectType.COMMON);
    public static final UIElementID WORKSHOP = new UIElementID("WORKSHOP", 57, 59, ProjectType.COMMON);
    public static final UIElementID ARIZONA_GLOVO = new UIElementID("ARIZONA_GLOVO", 58, 60, ProjectType.COMMON);
    public static final UIElementID ARIZONA_LAVKA = new UIElementID("ARIZONA_LAVKA", 59, 61, ProjectType.COMMON);
    public static final UIElementID INPUT_LAYOUT = new UIElementID("INPUT_LAYOUT", 60, 62, ProjectType.COMMON);
    public static final UIElementID STREAM_VIDEO = new UIElementID("STREAM_VIDEO", 61, 63, ProjectType.COMMON);
    public static final UIElementID INVENTORY_SECURITY_SCREEN = new UIElementID("INVENTORY_SECURITY_SCREEN", 62, 64, ProjectType.COMMON);
    public static final UIElementID INVENTORY_WAREHOUSE = new UIElementID("INVENTORY_WAREHOUSE", 63, 65, ProjectType.COMMON);
    public static final UIElementID INVENTORY_VEHICLE_SCREEN = new UIElementID("INVENTORY_VEHICLE_SCREEN", 64, 66, ProjectType.COMMON);
    public static final UIElementID INVENTORY_WALLET_SCREEN = new UIElementID("INVENTORY_WALLET_SCREEN", 65, 67, ProjectType.COMMON);
    public static final UIElementID PRODUCTS_SCREEN = new UIElementID("PRODUCTS_SCREEN", 66, 68, ProjectType.COMMON);
    public static final UIElementID RODINA_CHOOSE_INTERIOR = new UIElementID("RODINA_CHOOSE_INTERIOR", 67, 69, ProjectType.RODINA);
    public static final UIElementID RODINA_UPGRADE_HOME = new UIElementID("RODINA_UPGRADE_HOME", 68, 70, ProjectType.RODINA);
    public static final UIElementID UNKNOWN = new UIElementID("UNKNOWN", 69, 71, ProjectType.COMMON);
    public static final UIElementID PREVIEW_USER_INVENTORY = new UIElementID("PREVIEW_USER_INVENTORY", 70, 72, ProjectType.COMMON);
    public static final UIElementID VIDEO_ADVICE = new UIElementID("VIDEO_ADVICE", 71, 73, ProjectType.COMMON);
    public static final UIElementID TUNING_SCREEN = new UIElementID("TUNING_SCREEN", 72, 74, ProjectType.COMMON);
    public static final UIElementID EMPLOYMENT_TASK = new UIElementID("EMPLOYMENT_TASK", 73, 75, ProjectType.COMMON);
    public static final UIElementID CASE_ROULETTE = new UIElementID("CASE_ROULETTE", 74, 76, ProjectType.COMMON);
    public static final UIElementID FLASH_GRENADE = new UIElementID("FLASH_GRENADE", 75, 77, ProjectType.COMMON);
    public static final UIElementID SHOOTING_GALLERY = new UIElementID("SHOOTING_GALLERY", 76, 78, ProjectType.RODINA);
    public static final UIElementID FRACTION_STAT = new UIElementID("FRACTION_STAT", 77, 79, ProjectType.RODINA);
    public static final UIElementID ARIZONA_SITUATION = new UIElementID("ARIZONA_SITUATION", 78, 80, ProjectType.ARIZONA);
    public static final UIElementID ARIZONA_FISHING = new UIElementID("ARIZONA_FISHING", 79, 81, ProjectType.ARIZONA);
    public static final UIElementID ARIZONA_NEW_CONTAINER = new UIElementID("ARIZONA_NEW_CONTAINER", 80, 82, ProjectType.COMMON);
    public static final UIElementID ARIZONA_BANNERS = new UIElementID("ARIZONA_BANNERS", 81, 83, ProjectType.COMMON);
    public static final UIElementID ARIZONA_BUSINESS = new UIElementID("ARIZONA_BUSINESS", 82, 84, ProjectType.COMMON);
    public static final UIElementID TRAIN_JOB = new UIElementID("TRAIN_JOB", 83, 85, ProjectType.RODINA);
    public static final UIElementID COLLECTOR_JOB = new UIElementID("COLLECTOR_JOB", 84, 86, ProjectType.RODINA);
    public static final UIElementID HINTS = new UIElementID("HINTS", 85, 87, ProjectType.COMMON);
    public static final UIElementID DAILY_REWARD = new UIElementID("DAILY_REWARD", 86, 88, ProjectType.COMMON);
    public static final UIElementID LINKING = new UIElementID("LINKING", 87, 89, ProjectType.COMMON);
    public static final UIElementID SKILLS = new UIElementID("SKILLS", 88, 90, ProjectType.RODINA);
    public static final UIElementID CARS = new UIElementID("CARS", 89, 91, ProjectType.COMMON);
    public static final UIElementID HOUSES = new UIElementID("HOUSES", 90, 94, ProjectType.ARIZONA);
    public static final UIElementID POTIONS = new UIElementID("POTIONS", 91, 95, ProjectType.COMMON);
    public static final UIElementID CASINO = new UIElementID("CASINO", 92, 96, ProjectType.COMMON);
    public static final UIElementID REWARDS_SCREEN = new UIElementID("REWARDS_SCREEN", 93, 97, ProjectType.COMMON);
    public static final UIElementID BLUEPRINT = new UIElementID("BLUEPRINT", 94, 98, ProjectType.COMMON);
    public static final UIElementID BATTLE_PASS = new UIElementID("BATTLE_PASS", 95, 99, ProjectType.COMMON);
    public static final UIElementID SETTINGS = new UIElementID(SettingsInteractor.SettingsKey, 96, 100, ProjectType.COMMON);
    public static final UIElementID CATALOG = new UIElementID("CATALOG", 97, 101, ProjectType.COMMON);
    public static final UIElementID NEIGHBOR_GAME_TASK = new UIElementID("NEIGHBOR_GAME_TASK", 98, 102, ProjectType.RODINA);
    public static final UIElementID NEIGHBOR_GAME = new UIElementID("NEIGHBOR_GAME", 99, 103, ProjectType.RODINA);
    public static final UIElementID ARIZONA_DOCUMENTS = new UIElementID("ARIZONA_DOCUMENTS", 100, 104, ProjectType.COMMON);
    public static final UIElementID IN_GAME_KEYBOARD = new UIElementID("IN_GAME_KEYBOARD", 101, 106, ProjectType.COMMON);
    public static final UIElementID GROOMING = new UIElementID("GROOMING", 102, 107, ProjectType.RODINA);
    public static final UIElementID AGREEMENT_SCREEN = new UIElementID("AGREEMENT_SCREEN", 103, AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, ProjectType.RODINA);
    public static final UIElementID FAMILY_RODINA = new UIElementID("FAMILY_RODINA", 104, AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY, ProjectType.RODINA);
    public static final UIElementID RODINA_EVENT = new UIElementID("RODINA_EVENT", 105, 110, ProjectType.COMMON);
    public static final UIElementID BP_EVENT_CHOICE = new UIElementID("BP_EVENT_CHOICE", 106, 111, ProjectType.COMMON);
    public static final UIElementID CONVEYOR_GAME = new UIElementID("CONVEYOR_GAME", 107, 112, ProjectType.COMMON);
    public static final UIElementID IMPROVEMENT_PREMIUM_VIP = new UIElementID("IMPROVEMENT_PREMIUM_VIP", AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, 113, ProjectType.RODINA);
    public static final UIElementID CASES = new UIElementID("CASES", AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY, 114, ProjectType.COMMON);
    public static final UIElementID FAMILY_ARIZONA = new UIElementID("FAMILY_ARIZONA", 110, 115, ProjectType.ARIZONA);
    public static final UIElementID STARTER_PACK_RODINA = new UIElementID("STARTER_PACK_RODINA", 111, 116, ProjectType.COMMON);
    public static final UIElementID TEST = new UIElementID("TEST", 112, 117, ProjectType.COMMON);
    public static final UIElementID ARIZONA_GHETTO = new UIElementID("ARIZONA_GHETTO", 113, 118, ProjectType.ARIZONA);
    public static final UIElementID KILLER = new UIElementID("KILLER", 114, 119, ProjectType.RODINA);
    public static final UIElementID RODINA_PROMO = new UIElementID("RODINA_PROMO", 115, 120, ProjectType.COMMON);
    public static final UIElementID RODINA_QUESTS = new UIElementID("RODINA_QUESTS", 116, 121, ProjectType.RODINA);
    public static final UIElementID ARIZONA_EVENT = new UIElementID("ARIZONA_EVENT", 117, 122, ProjectType.COMMON);
    public static final UIElementID SPAWN_SELECTION = new UIElementID("SPAWN_SELECTION", 118, 123, ProjectType.RODINA);
    public static final UIElementID TRANSPORT_SHOP = new UIElementID("TRANSPORT_SHOP", 119, 124, ProjectType.RODINA);
    public static final UIElementID RATING = new UIElementID("RATING", 120, GapComposerKt.nodeKey, ProjectType.RODINA);
    public static final UIElementID CERTIFICATE = new UIElementID("CERTIFICATE", 121, WebSocketProtocol.PAYLOAD_SHORT, ProjectType.COMMON);
    public static final UIElementID AZ_ROULETTE = new UIElementID("AZ_ROULETTE", 122, TsExtractor.TS_STREAM_TYPE_AC3, ProjectType.RODINA);
    public static final UIElementID SELECTOR = new UIElementID("SELECTOR", 123, 127, ProjectType.ARIZONA);
    public static final UIElementID EMPLOYMENT_CENTER = new UIElementID("EMPLOYMENT_CENTER", 124, 131, ProjectType.ARIZONA);
    public static final UIElementID ARIZONA_RATING = new UIElementID("ARIZONA_RATING", GapComposerKt.nodeKey, 132, ProjectType.COMMON);
    public static final UIElementID RODINA_ACCS_CERTIFICATE = new UIElementID("RODINA_ACCS_CERTIFICATE", WebSocketProtocol.PAYLOAD_SHORT, 133, ProjectType.RODINA);
    public static final UIElementID ARIZONA_PROMO = new UIElementID("ARIZONA_PROMO", 127, TsExtractor.TS_STREAM_TYPE_SPLICE_INFO, ProjectType.COMMON);
    public static final UIElementID FISHING_BACKEND = new UIElementID("FISHING_BACKEND", 128, TsExtractor.TS_STREAM_TYPE_E_AC3, ProjectType.COMMON);
    public static final UIElementID PHONE_NUMBER = new UIElementID("PHONE_NUMBER", TsExtractor.TS_STREAM_TYPE_AC3, TsExtractor.TS_STREAM_TYPE_DTS_HD, ProjectType.RODINA);
    public static final UIElementID ATM_MINIGAME = new UIElementID("ATM_MINIGAME", TsExtractor.TS_STREAM_TYPE_HDMV_DTS, 137, ProjectType.COMMON);
    public static final UIElementID MAIL = new UIElementID("MAIL", 131, TsExtractor.TS_STREAM_TYPE_DTS, ProjectType.RODINA);
    public static final UIElementID CRAFT_FRANKENSTEIN = new UIElementID("CRAFT_FRANKENSTEIN", 132, TsExtractor.TS_STREAM_TYPE_DTS_UHD, ProjectType.RODINA);
    public static final UIElementID ARIZONA_BANK = new UIElementID("ARIZONA_BANK", 133, 140, ProjectType.ARIZONA);
    public static final UIElementID PLAYER_VIEW = new UIElementID("PLAYER_VIEW", TsExtractor.TS_STREAM_TYPE_SPLICE_INFO, 141, ProjectType.RODINA);
    public static final UIElementID EXCHANGE_GIFTS = new UIElementID("EXCHANGE_GIFTS", TsExtractor.TS_STREAM_TYPE_E_AC3, 142, ProjectType.RODINA);
    public static final UIElementID RODINA_MISSION_INFO = new UIElementID("RODINA_MISSION_INFO", TsExtractor.TS_STREAM_TYPE_DTS_HD, 143, ProjectType.RODINA);
    public static final UIElementID ARIZONA_IMAGE_VIEWER = new UIElementID("ARIZONA_IMAGE_VIEWER", 137, 144, ProjectType.ARIZONA);
    public static final UIElementID ORGANIZATION = new UIElementID("ORGANIZATION", TsExtractor.TS_STREAM_TYPE_DTS, 146, ProjectType.RODINA);
    public static final UIElementID RODINA_TOFU_DELIVERY = new UIElementID("RODINA_TOFU_DELIVERY", TsExtractor.TS_STREAM_TYPE_DTS_UHD, 145, ProjectType.RODINA);
    public static final UIElementID RODINA_INFLUENCE_ZONES = new UIElementID("RODINA_INFLUENCE_ZONES", 140, 147, ProjectType.RODINA);
    public static final UIElementID GARAGE = new UIElementID("GARAGE", 141, 149, ProjectType.RODINA);
    public static final UIElementID RODINA_DONATION_PIGGY_BANK = new UIElementID("RODINA_DONATION_PIGGY_BANK", 142, 150, ProjectType.RODINA);
    public static final UIElementID MINIGAMES_COORDINATOR = new UIElementID("MINIGAMES_COORDINATOR", 143, 151, ProjectType.COMMON);
    public static final UIElementID RODINA_SEARCH_FOR_CLUE = new UIElementID("RODINA_SEARCH_FOR_CLUE", 144, BuiltInsProtoBuf.PROPERTY_GETTER_ANNOTATION_FIELD_NUMBER, ProjectType.RODINA);
    public static final UIElementID MEDIA_MINIGAME = new UIElementID("MEDIA_MINIGAME", 145, 153, ProjectType.COMMON);
    public static final UIElementID ARIZONA_NEW_YEAR_GIFTS = new UIElementID("ARIZONA_NEW_YEAR_GIFTS", 146, 154, ProjectType.ARIZONA);
    public static final UIElementID ARIZONA_ASH_INSPECTION = new UIElementID("ARIZONA_ASH_INSPECTION", 147, 155, ProjectType.ARIZONA);
    public static final UIElementID GLIMMER_SCANNER_MINIGAME = new UIElementID("GLIMMER_SCANNER_MINIGAME", 148, 156, ProjectType.COMMON);
    public static final UIElementID ARIZONA_NEW_YEAR_MAIL = new UIElementID("ARIZONA_NEW_YEAR_MAIL", 149, 157, ProjectType.ARIZONA);
    public static final UIElementID ARIZONA_FISHING_GAME = new UIElementID("ARIZONA_FISHING_GAME", 150, 158, ProjectType.ARIZONA);
    public static final UIElementID ARIZONA_FISH_CUTTING = new UIElementID("ARIZONA_FISH_CUTTING", 151, 159, ProjectType.ARIZONA);
    public static final UIElementID ARIZONA_CUP_GAME = new UIElementID("ARIZONA_CUP_GAME", BuiltInsProtoBuf.PROPERTY_GETTER_ANNOTATION_FIELD_NUMBER, RodinaTrainSpeedGaugeView.MAX_SPEED_KMH, ProjectType.ARIZONA);
    public static final UIElementID ARIZONA_GIFT_NOTE = new UIElementID("ARIZONA_GIFT_NOTE", 153, 161, ProjectType.ARIZONA);
    public static final UIElementID ARIZONA_SANTA_CHASE_INTRO = new UIElementID("ARIZONA_SANTA_CHASE_INTRO", 154, 162, ProjectType.ARIZONA);
    public static final UIElementID ARIZONA_MOON_BONUSES = new UIElementID("ARIZONA_MOON_BONUSES", 155, 163, ProjectType.ARIZONA);

    private static final UIElementID[] $values() {
        return new UIElementID[]{COMMAND_BINDER, VOICE_SETTINGS, VOICE_PLAYERS_SETTINGS, DIALOG, RADIAL_MENU, SNACKBAR, ANIMATION_MENU, HUD, AUTHORIZATION, RODINA_SELECT_CHARACTER, RODINA_PARK_MENU, RODINA_VEHICLE_DOCUMENT, RODINA_REGISTRATION_REFERRAL, RODINA_REFERRAL, QUEST_DIALOG, RODINA_CAPTURE, PERSONAL_PROPERTY, RODINA_EMPLOYMENT_CENTER, RODINA_SHOP_SCREEN, RODINA_VEHICLE_LIST, RODINA_METAL_DETECTOR, RODINA_JOB_MAIN_SCREEN, RODINA_JOB_RATING_SCREEN, RODINA_JOB_CONTRACTS_SCREEN, UNIVERSAL_ACTION, RODINA_CONTAINER_SCREEN, RODINA_LATCHKEY_SCREEN, RODINA_EXCAVATION_SCREEN, QUESTS_SCREEN, RODINA_LICENSE_PLATES_SCREEN, RODINA_SERVICE_STATION, RODINA_MOBILE_PHONE, DICE_SCREEN, RODINA_UNIVERSAL_MENU, RODINA_DRIFT_SCORE_SCREEN, RODINA_CAPTCHA_SCREEN, ARIZONA_PASS_PROMO, USER_BATTLE_PASS, MAIN_BATTLE_PASS, NEWBIE_BATTLE_PASS, ARIZONA_DONATE_SHOP, ARIZONA_CONTAINER, ARIZONA_CURRENT_CONTAINER, ARIZONA_CONTAINER_REWARDS, ARIZONA_ACTION, ARIZONA_MOBILE_PHONE, ARIZONA_GAS_STATION, CINEMA_EFFECT, RODINA_NEW_QUEST, ARIZONA_VEHICLE_PLATE, INVENTORY, INTERACTION_BUTTON, MAIN_MENU, ARIZONA_STREET_FOOD, PLAYER_LIST, TRADE, CRAFT, WORKSHOP, ARIZONA_GLOVO, ARIZONA_LAVKA, INPUT_LAYOUT, STREAM_VIDEO, INVENTORY_SECURITY_SCREEN, INVENTORY_WAREHOUSE, INVENTORY_VEHICLE_SCREEN, INVENTORY_WALLET_SCREEN, PRODUCTS_SCREEN, RODINA_CHOOSE_INTERIOR, RODINA_UPGRADE_HOME, UNKNOWN, PREVIEW_USER_INVENTORY, VIDEO_ADVICE, TUNING_SCREEN, EMPLOYMENT_TASK, CASE_ROULETTE, FLASH_GRENADE, SHOOTING_GALLERY, FRACTION_STAT, ARIZONA_SITUATION, ARIZONA_FISHING, ARIZONA_NEW_CONTAINER, ARIZONA_BANNERS, ARIZONA_BUSINESS, TRAIN_JOB, COLLECTOR_JOB, HINTS, DAILY_REWARD, LINKING, SKILLS, CARS, HOUSES, POTIONS, CASINO, REWARDS_SCREEN, BLUEPRINT, BATTLE_PASS, SETTINGS, CATALOG, NEIGHBOR_GAME_TASK, NEIGHBOR_GAME, ARIZONA_DOCUMENTS, IN_GAME_KEYBOARD, GROOMING, AGREEMENT_SCREEN, FAMILY_RODINA, RODINA_EVENT, BP_EVENT_CHOICE, CONVEYOR_GAME, IMPROVEMENT_PREMIUM_VIP, CASES, FAMILY_ARIZONA, STARTER_PACK_RODINA, TEST, ARIZONA_GHETTO, KILLER, RODINA_PROMO, RODINA_QUESTS, ARIZONA_EVENT, SPAWN_SELECTION, TRANSPORT_SHOP, RATING, CERTIFICATE, AZ_ROULETTE, SELECTOR, EMPLOYMENT_CENTER, ARIZONA_RATING, RODINA_ACCS_CERTIFICATE, ARIZONA_PROMO, FISHING_BACKEND, PHONE_NUMBER, ATM_MINIGAME, MAIL, CRAFT_FRANKENSTEIN, ARIZONA_BANK, PLAYER_VIEW, EXCHANGE_GIFTS, RODINA_MISSION_INFO, ARIZONA_IMAGE_VIEWER, ORGANIZATION, RODINA_TOFU_DELIVERY, RODINA_INFLUENCE_ZONES, GARAGE, RODINA_DONATION_PIGGY_BANK, MINIGAMES_COORDINATOR, RODINA_SEARCH_FOR_CLUE, MEDIA_MINIGAME, ARIZONA_NEW_YEAR_GIFTS, ARIZONA_ASH_INSPECTION, GLIMMER_SCANNER_MINIGAME, ARIZONA_NEW_YEAR_MAIL, ARIZONA_FISHING_GAME, ARIZONA_FISH_CUTTING, ARIZONA_CUP_GAME, ARIZONA_GIFT_NOTE, ARIZONA_SANTA_CHASE_INTRO, ARIZONA_MOON_BONUSES};
    }

    public static EnumEntries<UIElementID> getEntries() {
        return $ENTRIES;
    }

    @JvmStatic
    public static final int getLastUIElementID() {
        return Companion.getLastUIElementID();
    }

    @JvmStatic
    public static final UIElementID getUIElementID(int i, ProjectType projectType) {
        return Companion.getUIElementID(i, projectType);
    }

    public static UIElementID valueOf(String str) {
        return (UIElementID) Enum.valueOf(UIElementID.class, str);
    }

    public static UIElementID[] values() {
        return (UIElementID[]) $VALUES.clone();
    }

    private UIElementID(String str, int i, int i2, ProjectType projectType) {
        this.id = i2;
        this.projectType = projectType;
    }

    public final int getId() {
        return this.id;
    }

    public final ProjectType getProjectType() {
        return this.projectType;
    }

    static {
        UIElementID[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        Companion = new Companion(null);
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007b\u0002\b\nJ\f\u0010\u000b\u001a\u00020\u0007H\u0007b\u0002\b\n¨\u0006\f"}, d2 = {"Lru/mrlargha/commonui/core/UIElementID$Companion;", "", "<init>", "()V", "getUIElementID", "Lru/mrlargha/commonui/core/UIElementID;", TtmlNode.ATTR_ID, "", "projectType", "Lru/mrlargha/commonui/core/ProjectType;", "Lkotlin/jvm/JvmStatic;", "getLastUIElementID", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final UIElementID getUIElementID(int i, ProjectType projectType) {
            Intrinsics.checkNotNullParameter(projectType, "projectType");
            for (UIElementID uIElementID : UIElementID.getEntries()) {
                if (uIElementID.getId() == i) {
                    return uIElementID;
                }
            }
            return UIElementID.UNKNOWN;
        }

        @JvmStatic
        public final int getLastUIElementID() {
            return ((UIElementID) UIElementID.getEntries().get(UIElementID.getEntries().size() - 1)).getId() + 1;
        }
    }
}

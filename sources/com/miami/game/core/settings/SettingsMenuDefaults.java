package com.miami.game.core.settings;

import android.content.Context;
import android.content.SharedPreferences;
import com.arizona.launcher.UpdateActivity;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedRange;
import kotlin.ranges.RangesKt;
import org.json.JSONObject;
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010$\n\u0002\b!\n\u0002\u0010 \n\u0002\b)\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\bH\u0007b\u0002\b!J\u000e\u0010&\u001a\u00020\b2\u0006\u0010 \u001a\u00020\bJ\u000e\u00104\u001a\u00020\b2\u0006\u0010 \u001a\u00020\bJ\u000e\u00105\u001a\u00020\b2\u0006\u00106\u001a\u000207J\u0018\u0010M\u001a\u00020\b2\u0010\u0010N\u001a\f\u0012\u0004\u0012\u00020\u0005\u0012\u0002\b\u00030OJ\u000e\u0010P\u001a\u00020\b2\u0006\u00106\u001a\u000207J\u0018\u0010T\u001a\u00020\b2\u0010\u0010N\u001a\f\u0012\u0004\u0012\u00020\u0005\u0012\u0002\b\u00030OJ\u000e\u0010U\u001a\u00020\b2\u0006\u00106\u001a\u000207J\u0016\u0010b\u001a\u00020\b2\u0006\u0010c\u001a\u00020\u00112\u0006\u0010d\u001a\u00020\bJ\u000e\u0010e\u001a\u00020\b2\u0006\u0010f\u001a\u00020\bJ\u000e\u0010k\u001a\u00020\b2\u0006\u0010 \u001a\u00020\bJ\u000e\u0010l\u001a\u00020\b2\u0006\u0010 \u001a\u00020\bJ\u000e\u0010m\u001a\u00020\b2\u0006\u0010f\u001a\u00020\bJ\u000e\u0010t\u001a\u00020\b2\u0006\u0010 \u001a\u00020\bJ\u0014\u0010u\u001a\b\u0012\u0004\u0012\u00020\b0q2\u0006\u0010v\u001a\u00020\bJ\u0016\u0010w\u001a\u00020\b2\u0006\u0010 \u001a\u00020\b2\u0006\u0010v\u001a\u00020\bJ,\u0010x\u001a\u00020\b2\u0006\u0010y\u001a\u00020\b2\f\u0010z\u001a\b\u0012\u0004\u0012\u00020\b0q2\u0006\u0010{\u001a\u00020\b2\u0006\u0010|\u001a\u00020\u0011J\u0015\u0010\u008b\u0001\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001fH\u0007b\u0002\b!J\u0015\u0010\u008c\u0001\u001a\u0002072\u0006\u0010\u001e\u001a\u00020\u001fH\u0007b\u0002\b!J\u001a\u0010\u008d\u0001\u001a\u000b \u008e\u0001*\u0004\u0018\u000107072\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0017\u0010\u0091\u0001\u001a\u00020\u001d2\u0006\u00106\u001a\u000207H\u0000¢\u0006\u0003\b\u0092\u0001J\u0011\u0010\u0093\u0001\u001a\u00020\b2\u0006\u00106\u001a\u000207H\u0002J\u0015\u0010\u0094\u0001\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001fH\u0007b\u0002\b!J\u0015\u0010\u0095\u0001\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001fH\u0007b\u0002\b!J\u000f\u0010\u0096\u0001\u001a\u00020\b2\u0006\u00106\u001a\u000207J\u001a\u0010\u0097\u0001\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001f2\u0007\u0010\u0098\u0001\u001a\u00020\u0011H\u0002J\u0015\u0010\u0099\u0001\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0007b\u0002\b!J\r\u0010\u009a\u0001\u001a\u00020\b*\u00020\u0011H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0011X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0011X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0011X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0011X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0011X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\u0011X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\u0011X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010X\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010[\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u00020\u0011X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010_\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010`\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010a\u001a\u00020\u0011X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010g\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010h\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010i\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010j\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010o\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010p\u001a\b\u0012\u0004\u0012\u00020\b0q¢\u0006\b\n\u0000\u001a\u0004\br\u0010sR\u000e\u0010}\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010~\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u007f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0080\u0001\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0081\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0082\u0001\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0083\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0084\u0001\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0085\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0086\u0001\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0087\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0088\u0001\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0089\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008a\u0001\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008f\u0001\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000f\u0010\u0090\u0001\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u00066"}, d2 = {"Lcom/miami/game/core/settings/SettingsMenuDefaults;", "", "<init>", "()V", "PREFS_NAME", "", "KEY_CHAT_FONT_SIZE", "DEFAULT_CHAT_FONT_SIZE", "", "KEY_CHAT_COUNTS", "DEFAULT_CHAT_COUNTS", "KEY_GAME_MODE", "DEFAULT_GAME_MODE", "KEY_KEYBOARD_TYPE", "DEFAULT_KEYBOARD_TYPE", "KEY_FULL_SCREEN", "DEFAULT_FULL_SCREEN", "", "KEY_SHOW_FPS", "DEFAULT_SHOW_FPS", "KEY_VICE_CITY_ENABLED", "DEFAULT_VICE_CITY_ENABLED", "KEY_TIME_IN_CHAT", "DEFAULT_TIME_IN_CHAT", "KEY_SHOW_BINDS_ON_SCREEN", "DEFAULT_SHOW_BINDS_ON_SCREEN", "KEY_CAMERA_VIEW", "DEFAULT_CAMERA_VIEW", "saveCameraView", "", "context", "Landroid/content/Context;", "value", "Lkotlin/jvm/JvmStatic;", "KEY_STEERING", "DEFAULT_STEERING", "KEY_GYRO_AIM_MODE", "DEFAULT_GYRO_AIM_MODE", "normalizeGyroAimMode", "KEY_BACK_VIEW", "DEFAULT_BACK_VIEW", "KEY_CAMERA_SENSITIVITY", "DEFAULT_CAMERA_SENSITIVITY", "KEY_AIM_SENSITIVITY", "DEFAULT_AIM_SENSITIVITY", "KEY_TOUCH_CAMERA_SMOOTHING", "TOUCH_CAMERA_SMOOTHING_NEVER", "TOUCH_CAMERA_SMOOTHING_ALWAYS", "TOUCH_CAMERA_SMOOTHING_OUTSIDE_AIM", "DEFAULT_TOUCH_CAMERA_SMOOTHING", "MIN_CAMERA_SENSITIVITY", "MAX_CAMERA_SENSITIVITY", "normalizeCameraSensitivity", SettingsMenuDefaults.KEY_TOUCH_CAMERA_SMOOTHING, "settings", "Landroid/content/SharedPreferences;", "KEY_VOLUME_SURROUNDING", "DEFAULT_VOLUME_SURROUNDING", "KEY_VOICE_CHAT_VOLUME", "DEFAULT_VOICE_CHAT_VOLUME", "KEY_MIC_VOLUME", "DEFAULT_MIC_VOLUME", "KEY_VEHICLE_MUSIC_VOLUME", "DEFAULT_VEHICLE_MUSIC_VOLUME", "KEY_BOOM_BOX_MUSIC_SOUND", "DEFAULT_BOOM_BOX_MUSIC_SOUND", "KEY_MIC_ENABLED", "DEFAULT_MIC_ENABLED", "KEY_AMBIENT_SOUNDS", "DEFAULT_AMBIENT_SOUNDS", "KEY_VIDEO_EFFECTS", "DEFAULT_VIDEO_EFFECTS", "KEY_AMBIENT_OCCLUSION", "KEY_AMBIENT_OCCLUSION_QUALITY", "KEY_AMBIENT_OCCLUSION_VERSION", "AMBIENT_OCCLUSION_VERSION", "DEFAULT_AMBIENT_OCCLUSION_QUALITY", "ambientOcclusionQualityFromStoredValues", "values", "", SettingsMenuDefaults.KEY_AMBIENT_OCCLUSION_QUALITY, "KEY_SURFACE_DETAIL", "KEY_SURFACE_DETAIL_QUALITY", "DEFAULT_SURFACE_DETAIL_QUALITY", "surfaceDetailQualityFromStoredValues", SettingsMenuDefaults.KEY_SURFACE_DETAIL_QUALITY, "KEY_VIDEO_SHADOWS", "DEFAULT_VIDEO_SHADOWS", "KEY_SHADOW_QUALITY_VERSION", "SHADOW_QUALITY_VERSION", "KEY_VIDEO_VEHICLES", "DEFAULT_VIDEO_VEHICLES", "KEY_VIDEO_VSYNC", "DEFAULT_VIDEO_VSYNC", "KEY_VIDEO_MSAA", "DEFAULT_VIDEO_MSAA", "KEY_VIDEO_FXAA", "DEFAULT_VIDEO_FXAA", "antiAliasingMode", "fxaa", "samples", "antiAliasingSamples", UpdateActivity.UPDATE_MODE, "KEY_VIDEO_FSR1", "DEFAULT_VIDEO_FSR1", "KEY_VIDEO_FSR1_SHARPNESS", "DEFAULT_VIDEO_FSR1_SHARPNESS", "normalizeVideoFsr1Sharpness", "normalizeVideoFsr1", "fsr1RenderScalePercent", "KEY_VIDEO_ANISOTROPY", "DEFAULT_VIDEO_ANISOTROPY", "VIDEO_ANISOTROPY_LEVELS", "", "getVIDEO_ANISOTROPY_LEVELS", "()Ljava/util/List;", "normalizeVideoAnisotropy", "supportedVideoAnisotropyLevels", "maxSupported", "effectiveVideoAnisotropy", "videoAnisotropyToSave", "savedValue", "levels", "selectedIndex", "changed", "KEY_VIDEO_WATER_QUALITY", "DEFAULT_VIDEO_WATER_QUALITY", "KEY_VIDEO_GRASS_DISTANCE", "DEFAULT_VIDEO_GRASS_DISTANCE", "KEY_VIDEO_FAR_CLIP", "DEFAULT_VIDEO_FAR_CLIP", "KEY_VIDEO_BRIGHTNESS", "DEFAULT_VIDEO_BRIGHTNESS", "KEY_VIDEO_MAX_FPS", "DEFAULT_VIDEO_MAX_FPS", "KEY_VIDEO_RENDER_SCALE", "DEFAULT_VIDEO_RENDER_SCALE", "KEY_CPU_MODE", "DEFAULT_CPU_MODE", "maxVideoFps", "prefs", "rawPrefs", "kotlin.jvm.PlatformType", "KEY_SETTINGS_AGE", "CURRENT_SETTINGS_AGE", "migrateGraphicsAge", "migrateGraphicsAge$settings", "storedAge", "toJson", "toJsonReadOnly", "shadowQuality", "serialize", "migrateLegacyPreferences", "reset", "toInt"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class SettingsMenuDefaults {
    public static final int AMBIENT_OCCLUSION_VERSION = 2;
    private static final int CURRENT_SETTINGS_AGE = 1;
    public static final int DEFAULT_AIM_SENSITIVITY = 100;
    public static final int DEFAULT_AMBIENT_OCCLUSION_QUALITY = 0;
    public static final boolean DEFAULT_AMBIENT_SOUNDS = true;
    public static final boolean DEFAULT_BACK_VIEW = true;
    public static final int DEFAULT_BOOM_BOX_MUSIC_SOUND = 100;
    public static final int DEFAULT_CAMERA_SENSITIVITY = 100;
    public static final int DEFAULT_CAMERA_VIEW = 2;
    public static final int DEFAULT_CHAT_COUNTS = 2;
    public static final int DEFAULT_CHAT_FONT_SIZE = 1;
    public static final int DEFAULT_CPU_MODE = 0;
    public static final boolean DEFAULT_FULL_SCREEN = true;
    public static final int DEFAULT_GAME_MODE = 0;
    public static final int DEFAULT_GYRO_AIM_MODE = 0;
    public static final int DEFAULT_KEYBOARD_TYPE = 0;
    public static final boolean DEFAULT_MIC_ENABLED = true;
    public static final int DEFAULT_MIC_VOLUME = 100;
    public static final boolean DEFAULT_SHOW_BINDS_ON_SCREEN = false;
    public static final boolean DEFAULT_SHOW_FPS = false;
    public static final int DEFAULT_STEERING = 0;
    public static final int DEFAULT_SURFACE_DETAIL_QUALITY = 0;
    public static final boolean DEFAULT_TIME_IN_CHAT = false;
    public static final int DEFAULT_TOUCH_CAMERA_SMOOTHING = 1;
    public static final int DEFAULT_VEHICLE_MUSIC_VOLUME = 100;
    public static final boolean DEFAULT_VICE_CITY_ENABLED = false;
    public static final int DEFAULT_VIDEO_ANISOTROPY = 2;
    public static final int DEFAULT_VIDEO_BRIGHTNESS = 60;
    public static final int DEFAULT_VIDEO_EFFECTS = 1;
    public static final int DEFAULT_VIDEO_FAR_CLIP = 40;
    public static final int DEFAULT_VIDEO_FSR1 = 0;
    public static final int DEFAULT_VIDEO_FSR1_SHARPNESS = 50;
    public static final boolean DEFAULT_VIDEO_FXAA = false;
    public static final int DEFAULT_VIDEO_GRASS_DISTANCE = 0;
    public static final int DEFAULT_VIDEO_MAX_FPS = 60;
    public static final int DEFAULT_VIDEO_MSAA = 1;
    public static final int DEFAULT_VIDEO_RENDER_SCALE = 85;
    public static final int DEFAULT_VIDEO_SHADOWS = 0;
    public static final int DEFAULT_VIDEO_VEHICLES = 2;
    public static final boolean DEFAULT_VIDEO_VSYNC = false;
    public static final int DEFAULT_VIDEO_WATER_QUALITY = 0;
    public static final int DEFAULT_VOICE_CHAT_VOLUME = 100;
    public static final int DEFAULT_VOLUME_SURROUNDING = 100;
    public static final String KEY_AIM_SENSITIVITY = "aimSensitivity";
    public static final String KEY_AMBIENT_OCCLUSION = "ambientOcclusion";
    public static final String KEY_AMBIENT_OCCLUSION_QUALITY = "ambientOcclusionQuality";
    public static final String KEY_AMBIENT_OCCLUSION_VERSION = "ambientOcclusionVersion";
    public static final String KEY_AMBIENT_SOUNDS = "ambientSounds";
    public static final String KEY_BACK_VIEW = "backView";
    public static final String KEY_BOOM_BOX_MUSIC_SOUND = "boomBoxMusicSound";
    public static final String KEY_CAMERA_SENSITIVITY = "cameraSensitivity";
    public static final String KEY_CAMERA_VIEW = "cameraView";
    public static final String KEY_CHAT_COUNTS = "chatCounts";
    public static final String KEY_CHAT_FONT_SIZE = "chatFontSize";
    public static final String KEY_CPU_MODE = "cpuMode";
    public static final String KEY_FULL_SCREEN = "fullScreen";
    public static final String KEY_GAME_MODE = "gameMode";
    public static final String KEY_GYRO_AIM_MODE = "gyroAimMode";
    public static final String KEY_KEYBOARD_TYPE = "keyboardType";
    public static final String KEY_MIC_ENABLED = "micEnabled";
    public static final String KEY_MIC_VOLUME = "micVolume";
    private static final String KEY_SETTINGS_AGE = "settingsAge";
    public static final String KEY_SHADOW_QUALITY_VERSION = "shadowQualityVersion";
    public static final String KEY_SHOW_BINDS_ON_SCREEN = "showBindsOnScreen";
    public static final String KEY_SHOW_FPS = "showFps";
    public static final String KEY_STEERING = "steering";
    public static final String KEY_SURFACE_DETAIL = "surfaceDetail";
    public static final String KEY_SURFACE_DETAIL_QUALITY = "surfaceDetailQuality";
    public static final String KEY_TIME_IN_CHAT = "timeInChat";
    public static final String KEY_TOUCH_CAMERA_SMOOTHING = "touchCameraSmoothing";
    public static final String KEY_VEHICLE_MUSIC_VOLUME = "vehicleMusicVolume";
    public static final String KEY_VICE_CITY_ENABLED = "viceCityEnabled";
    public static final String KEY_VIDEO_ANISOTROPY = "videoAnisotropy";
    public static final String KEY_VIDEO_BRIGHTNESS = "videoBrightness";
    public static final String KEY_VIDEO_EFFECTS = "videoEffects";
    public static final String KEY_VIDEO_FAR_CLIP = "videoFarClip";
    public static final String KEY_VIDEO_FSR1 = "videoFsr1";
    public static final String KEY_VIDEO_FSR1_SHARPNESS = "videoFsr1Sharpness";
    public static final String KEY_VIDEO_FXAA = "videoFxaa";
    public static final String KEY_VIDEO_GRASS_DISTANCE = "videoGrassDistance";
    public static final String KEY_VIDEO_MAX_FPS = "videoMaxFps";
    public static final String KEY_VIDEO_MSAA = "videoMsaa";
    public static final String KEY_VIDEO_RENDER_SCALE = "videoRenderScale";
    public static final String KEY_VIDEO_SHADOWS = "videoShadows";
    public static final String KEY_VIDEO_VEHICLES = "videoVehicles";
    public static final String KEY_VIDEO_VSYNC = "videoVSync";
    public static final String KEY_VIDEO_WATER_QUALITY = "videoWaterQuality";
    public static final String KEY_VOICE_CHAT_VOLUME = "voiceChatVolume";
    public static final String KEY_VOLUME_SURROUNDING = "volumeSurrounding";
    public static final int MAX_CAMERA_SENSITIVITY = 200;
    public static final int MIN_CAMERA_SENSITIVITY = 25;
    public static final String PREFS_NAME = "settingsMenu";
    public static final int SHADOW_QUALITY_VERSION = 3;
    public static final int TOUCH_CAMERA_SMOOTHING_ALWAYS = 1;
    public static final int TOUCH_CAMERA_SMOOTHING_NEVER = 0;
    public static final int TOUCH_CAMERA_SMOOTHING_OUTSIDE_AIM = 2;
    public static final SettingsMenuDefaults INSTANCE = new SettingsMenuDefaults();
    private static final List<Integer> VIDEO_ANISOTROPY_LEVELS = CollectionsKt.listOf((Object[]) new Integer[]{1, 2, 4, 8, 16});

    private final int toInt(boolean z) {
        return z ? 1 : 0;
    }

    public final int antiAliasingMode(boolean z, int i) {
        if (z) {
            return 1;
        }
        if (i == 2) {
            return 2;
        }
        if (i == 4) {
            return 3;
        }
        return i == 8 ? 4 : 0;
    }

    public final int antiAliasingSamples(int i) {
        if (i != 2) {
            if (i != 3) {
                return i != 4 ? 0 : 8;
            }
            return 4;
        }
        return 2;
    }

    public final int normalizeGyroAimMode(int i) {
        if (i < 0 || i >= 3) {
            return 0;
        }
        return i;
    }

    private SettingsMenuDefaults() {
    }

    @JvmStatic
    public static final void saveCameraView(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        prefs(context).edit().putInt(KEY_CAMERA_VIEW, i).apply();
    }

    public final int normalizeCameraSensitivity(int i) {
        return RangesKt.coerceIn(i, 25, 200);
    }

    public final int touchCameraSmoothing(SharedPreferences settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        Object obj = settings.getAll().get(KEY_TOUCH_CAMERA_SMOOTHING);
        if (Intrinsics.areEqual(obj, (Object) false) || Intrinsics.areEqual(obj, (Object) 0)) {
            return 0;
        }
        return Intrinsics.areEqual(obj, (Object) 2) ? 2 : 1;
    }

    public final int ambientOcclusionQualityFromStoredValues(Map<String, ?> values) {
        int i;
        Intrinsics.checkNotNullParameter(values, "values");
        if (values.containsKey(KEY_AMBIENT_OCCLUSION_QUALITY)) {
            Integer num = null;
            if (values.containsKey(KEY_AMBIENT_OCCLUSION_VERSION)) {
                Object obj = values.get(KEY_AMBIENT_OCCLUSION_VERSION);
                Integer num2 = obj instanceof Integer ? (Integer) obj : null;
                if (num2 == null) {
                    return 0;
                }
                i = num2.intValue();
            } else {
                i = 1;
            }
            if (1 <= i) {
                if (i < 3) {
                    int i2 = i == 2 ? 4 : 3;
                    Object obj2 = values.get(KEY_AMBIENT_OCCLUSION_QUALITY);
                    Integer num3 = obj2 instanceof Integer ? (Integer) obj2 : null;
                    if (num3 != null) {
                        int intValue = num3.intValue();
                        if (intValue >= 0 && intValue <= i2) {
                            num = num3;
                        }
                        if (num != null) {
                            return RangesKt.coerceAtMost(num.intValue(), 2);
                        }
                    }
                }
            }
            return 0;
        }
        Object obj3 = values.get(KEY_AMBIENT_OCCLUSION);
        return (Intrinsics.areEqual(obj3, (Object) true) || ((obj3 instanceof Number) && ((Number) obj3).intValue() != 0)) ? 2 : 0;
    }

    public final int ambientOcclusionQuality(SharedPreferences settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        Map<String, ?> all = settings.getAll();
        Intrinsics.checkNotNullExpressionValue(all, "getAll(...)");
        return ambientOcclusionQualityFromStoredValues(all);
    }

    public final int surfaceDetailQualityFromStoredValues(Map<String, ?> values) {
        Intrinsics.checkNotNullParameter(values, "values");
        if (values.containsKey(KEY_SURFACE_DETAIL_QUALITY)) {
            Object obj = values.get(KEY_SURFACE_DETAIL_QUALITY);
            Integer num = null;
            Integer num2 = obj instanceof Integer ? (Integer) obj : null;
            if (num2 != null) {
                int intValue = num2.intValue();
                if (intValue >= 0 && intValue < 5) {
                    num = num2;
                }
                if (num != null) {
                    return num.intValue();
                }
            }
            return 0;
        }
        Object obj2 = values.get(KEY_SURFACE_DETAIL);
        return (Intrinsics.areEqual(obj2, (Object) true) || Intrinsics.areEqual(obj2, (Object) 1)) ? 3 : 0;
    }

    public final int surfaceDetailQuality(SharedPreferences settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        Map<String, ?> all = settings.getAll();
        Intrinsics.checkNotNullExpressionValue(all, "getAll(...)");
        return surfaceDetailQualityFromStoredValues(all);
    }

    public final int normalizeVideoFsr1Sharpness(int i) {
        if (i < 0) {
            return 50;
        }
        return RangesKt.coerceAtMost(i, 100);
    }

    public final int normalizeVideoFsr1(int i) {
        int intValue = Integer.valueOf(i).intValue();
        Integer num = (intValue < 0 || intValue >= 6) ? null : null;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public final int fsr1RenderScalePercent(int i) {
        int normalizeVideoFsr1 = normalizeVideoFsr1(i);
        if (normalizeVideoFsr1 != 1) {
            if (normalizeVideoFsr1 != 2) {
                if (normalizeVideoFsr1 != 3) {
                    if (normalizeVideoFsr1 != 4) {
                        return normalizeVideoFsr1 != 5 ? 100 : 25;
                    }
                    return 50;
                }
                return 59;
            }
            return 67;
        }
        return 77;
    }

    public final List<Integer> getVIDEO_ANISOTROPY_LEVELS() {
        return VIDEO_ANISOTROPY_LEVELS;
    }

    public final int normalizeVideoAnisotropy(int i) {
        Integer valueOf = Integer.valueOf(i);
        if (!VIDEO_ANISOTROPY_LEVELS.contains(Integer.valueOf(valueOf.intValue()))) {
            valueOf = null;
        }
        if (valueOf != null) {
            return valueOf.intValue();
        }
        return 2;
    }

    public final List<Integer> supportedVideoAnisotropyLevels(int i) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : VIDEO_ANISOTROPY_LEVELS) {
            if (((Number) obj).intValue() <= RangesKt.coerceAtLeast(i, 1)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final int effectiveVideoAnisotropy(int i, int i2) {
        List<Integer> supportedVideoAnisotropyLevels = supportedVideoAnisotropyLevels(i2);
        ListIterator<Integer> listIterator = supportedVideoAnisotropyLevels.listIterator(supportedVideoAnisotropyLevels.size());
        while (listIterator.hasPrevious()) {
            Integer previous = listIterator.previous();
            if (previous.intValue() <= INSTANCE.normalizeVideoAnisotropy(i)) {
                return previous.intValue();
            }
        }
        throw new NoSuchElementException("List contains no element matching the predicate.");
    }

    public final int videoAnisotropyToSave(int i, List<Integer> levels, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(levels, "levels");
        return z ? levels.get(RangesKt.coerceIn(i2, (ClosedRange<Integer>) CollectionsKt.getIndices(levels))).intValue() : normalizeVideoAnisotropy(i);
    }

    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int maxVideoFps(android.content.Context r6) {
        /*
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 30
            r2 = 0
            if (r0 < r1) goto L11
            android.view.Display r6 = r6.getDisplay()
            goto L27
        L11:
            java.lang.String r0 = "window"
            java.lang.Object r6 = r6.getSystemService(r0)
            boolean r0 = r6 instanceof android.view.WindowManager
            if (r0 == 0) goto L1e
            android.view.WindowManager r6 = (android.view.WindowManager) r6
            goto L1f
        L1e:
            r6 = r2
        L1f:
            if (r6 == 0) goto L26
            android.view.Display r6 = r6.getDefaultDisplay()
            goto L27
        L26:
            r6 = r2
        L27:
            if (r6 == 0) goto L59
            android.view.Display$Mode[] r0 = r6.getSupportedModes()
            if (r0 == 0) goto L59
            int r1 = r0.length
            if (r1 != 0) goto L34
            r0 = r2
            goto L55
        L34:
            r1 = 0
            r1 = r0[r1]
            float r1 = r1.getRefreshRate()
            int r3 = kotlin.collections.ArraysKt.getLastIndex(r0)
            r4 = 1
            if (r4 > r3) goto L51
        L42:
            r5 = r0[r4]
            float r5 = r5.getRefreshRate()
            float r1 = java.lang.Math.max(r1, r5)
            if (r4 == r3) goto L51
            int r4 = r4 + 1
            goto L42
        L51:
            java.lang.Float r0 = java.lang.Float.valueOf(r1)
        L55:
            if (r0 == 0) goto L59
            r2 = r0
            goto L63
        L59:
            if (r6 == 0) goto L63
            float r6 = r6.getRefreshRate()
            java.lang.Float r2 = java.lang.Float.valueOf(r6)
        L63:
            r6 = 60
            if (r2 == 0) goto L73
            float r0 = r2.floatValue()
            int r0 = kotlin.math.MathKt.roundToInt(r0)
            int r6 = kotlin.ranges.RangesKt.coerceAtLeast(r0, r6)
        L73:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.settings.SettingsMenuDefaults.maxVideoFps(android.content.Context):int");
    }

    @JvmStatic
    public static final SharedPreferences prefs(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SettingsMenuDefaults settingsMenuDefaults = INSTANCE;
        SharedPreferences rawPrefs = settingsMenuDefaults.rawPrefs(context);
        settingsMenuDefaults.migrateGraphicsAge$settings(rawPrefs);
        Intrinsics.checkNotNullExpressionValue(rawPrefs, "also(...)");
        return rawPrefs;
    }

    private final SharedPreferences rawPrefs(Context context) {
        return context.getSharedPreferences(PREFS_NAME, 0);
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void migrateGraphicsAge$settings(android.content.SharedPreferences r6) {
        /*
            r5 = this;
            monitor-enter(r5)
            java.lang.String r0 = "settings"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)     // Catch: java.lang.Throwable -> L65
            int r0 = r5.storedAge(r6)     // Catch: java.lang.Throwable -> L65
            r1 = 1
            if (r0 < r1) goto Lf
            monitor-exit(r5)
            return
        Lf:
            android.content.SharedPreferences$Editor r0 = r6.edit()     // Catch: java.lang.Throwable -> L65
            java.util.Map r6 = r6.getAll()     // Catch: java.lang.Throwable -> L65
            java.lang.String r2 = "videoEffects"
            java.lang.Object r2 = r6.get(r2)     // Catch: java.lang.Throwable -> L65
            boolean r3 = r2 instanceof java.lang.Integer     // Catch: java.lang.Throwable -> L65
            r4 = 0
            if (r3 == 0) goto L25
            java.lang.Integer r2 = (java.lang.Integer) r2     // Catch: java.lang.Throwable -> L65
            goto L26
        L25:
            r2 = r4
        L26:
            java.lang.String r3 = "videoWaterQuality"
            java.lang.Object r6 = r6.get(r3)     // Catch: java.lang.Throwable -> L65
            boolean r3 = r6 instanceof java.lang.Integer     // Catch: java.lang.Throwable -> L65
            if (r3 == 0) goto L33
            r4 = r6
            java.lang.Integer r4 = (java.lang.Integer) r4     // Catch: java.lang.Throwable -> L65
        L33:
            r6 = 2
            r3 = 3
            if (r2 != 0) goto L38
            goto L43
        L38:
            int r2 = r2.intValue()     // Catch: java.lang.Throwable -> L65
            if (r2 != r3) goto L43
            java.lang.String r2 = "videoEffects"
            r0.putInt(r2, r6)     // Catch: java.lang.Throwable -> L65
        L43:
            if (r4 != 0) goto L46
            goto L4c
        L46:
            int r2 = r4.intValue()     // Catch: java.lang.Throwable -> L65
            if (r2 == r6) goto L55
        L4c:
            if (r4 != 0) goto L4f
            goto L5a
        L4f:
            int r6 = r4.intValue()     // Catch: java.lang.Throwable -> L65
            if (r6 != r3) goto L5a
        L55:
            java.lang.String r6 = "videoWaterQuality"
            r0.putInt(r6, r1)     // Catch: java.lang.Throwable -> L65
        L5a:
            java.lang.String r6 = "settingsAge"
            android.content.SharedPreferences$Editor r6 = r0.putInt(r6, r1)     // Catch: java.lang.Throwable -> L65
            r6.apply()     // Catch: java.lang.Throwable -> L65
            monitor-exit(r5)
            return
        L65:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L65
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.settings.SettingsMenuDefaults.migrateGraphicsAge$settings(android.content.SharedPreferences):void");
    }

    private final int storedAge(SharedPreferences sharedPreferences) {
        try {
            return RangesKt.coerceAtLeast(sharedPreferences.getInt(KEY_SETTINGS_AGE, 0), 0);
        } catch (ClassCastException unused) {
            return 0;
        }
    }

    @JvmStatic
    public static final String toJson(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return INSTANCE.serialize(context, true);
    }

    @JvmStatic
    public static final String toJsonReadOnly(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return INSTANCE.serialize(context, false);
    }

    public final int shadowQuality(SharedPreferences settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        int i = settings.getInt(KEY_VIDEO_SHADOWS, 0);
        if (settings.getInt(KEY_SHADOW_QUALITY_VERSION, 0) == 2 && i == 4) {
            return 3;
        }
        return RangesKt.coerceIn(i, 0, 4);
    }

    private final String serialize(Context context, boolean z) {
        SharedPreferences prefs = z ? prefs(context) : rawPrefs(context);
        JSONObject jSONObject = new JSONObject();
        SettingsMenuDefaults settingsMenuDefaults = INSTANCE;
        Intrinsics.checkNotNull(prefs);
        jSONObject.put(KEY_SETTINGS_AGE, settingsMenuDefaults.storedAge(prefs));
        jSONObject.put(KEY_CHAT_FONT_SIZE, ChatFontSizePreferencesKt.getChatFontSizeIndex(prefs, KEY_CHAT_FONT_SIZE, 1, z));
        jSONObject.put(KEY_CHAT_COUNTS, prefs.getInt(KEY_CHAT_COUNTS, 2));
        jSONObject.put(KEY_GAME_MODE, prefs.getInt(KEY_GAME_MODE, 0));
        jSONObject.put(KEY_KEYBOARD_TYPE, prefs.getInt(KEY_KEYBOARD_TYPE, 0));
        jSONObject.put(KEY_FULL_SCREEN, settingsMenuDefaults.toInt(prefs.getBoolean(KEY_FULL_SCREEN, true)));
        jSONObject.put(KEY_SHOW_FPS, settingsMenuDefaults.toInt(prefs.getBoolean(KEY_SHOW_FPS, false)));
        jSONObject.put(KEY_TIME_IN_CHAT, settingsMenuDefaults.toInt(prefs.getBoolean(KEY_TIME_IN_CHAT, false)));
        jSONObject.put(KEY_SHOW_BINDS_ON_SCREEN, settingsMenuDefaults.toInt(prefs.getBoolean(KEY_SHOW_BINDS_ON_SCREEN, false)));
        jSONObject.put(KEY_CAMERA_VIEW, prefs.getInt(KEY_CAMERA_VIEW, 2));
        jSONObject.put(KEY_STEERING, prefs.getInt(KEY_STEERING, 0));
        jSONObject.put(KEY_GYRO_AIM_MODE, settingsMenuDefaults.normalizeGyroAimMode(prefs.getInt(KEY_GYRO_AIM_MODE, 0)));
        jSONObject.put(KEY_BACK_VIEW, settingsMenuDefaults.toInt(prefs.getBoolean(KEY_BACK_VIEW, true)));
        jSONObject.put(KEY_CAMERA_SENSITIVITY, settingsMenuDefaults.normalizeCameraSensitivity(prefs.getInt(KEY_CAMERA_SENSITIVITY, 100)));
        jSONObject.put(KEY_AIM_SENSITIVITY, settingsMenuDefaults.normalizeCameraSensitivity(prefs.getInt(KEY_AIM_SENSITIVITY, 100)));
        jSONObject.put(KEY_TOUCH_CAMERA_SMOOTHING, settingsMenuDefaults.touchCameraSmoothing(prefs));
        jSONObject.put(KEY_VOLUME_SURROUNDING, prefs.getInt(KEY_VOLUME_SURROUNDING, 100));
        jSONObject.put(KEY_VOICE_CHAT_VOLUME, prefs.getInt(KEY_VOICE_CHAT_VOLUME, 100));
        jSONObject.put(KEY_MIC_VOLUME, prefs.getInt(KEY_MIC_VOLUME, 100));
        jSONObject.put(KEY_VEHICLE_MUSIC_VOLUME, prefs.getInt(KEY_VEHICLE_MUSIC_VOLUME, 100));
        jSONObject.put(KEY_BOOM_BOX_MUSIC_SOUND, prefs.getInt(KEY_BOOM_BOX_MUSIC_SOUND, 100));
        jSONObject.put(KEY_MIC_ENABLED, settingsMenuDefaults.toInt(prefs.getBoolean(KEY_MIC_ENABLED, true)));
        jSONObject.put(KEY_AMBIENT_SOUNDS, settingsMenuDefaults.toInt(prefs.getBoolean(KEY_AMBIENT_SOUNDS, true)));
        jSONObject.put(KEY_VIDEO_EFFECTS, prefs.getInt(KEY_VIDEO_EFFECTS, 1));
        jSONObject.put(KEY_AMBIENT_OCCLUSION_QUALITY, settingsMenuDefaults.ambientOcclusionQuality(prefs));
        jSONObject.put(KEY_AMBIENT_OCCLUSION_VERSION, 2);
        jSONObject.put(KEY_SURFACE_DETAIL_QUALITY, settingsMenuDefaults.surfaceDetailQuality(prefs));
        jSONObject.put(KEY_VIDEO_SHADOWS, settingsMenuDefaults.shadowQuality(prefs));
        jSONObject.put(KEY_SHADOW_QUALITY_VERSION, 3);
        jSONObject.put(KEY_VIDEO_VEHICLES, prefs.getInt(KEY_VIDEO_VEHICLES, 2));
        jSONObject.put(KEY_VIDEO_VSYNC, settingsMenuDefaults.toInt(prefs.getBoolean(KEY_VIDEO_VSYNC, false)));
        jSONObject.put(KEY_VIDEO_MSAA, prefs.getInt(KEY_VIDEO_MSAA, 1));
        jSONObject.put(KEY_VIDEO_FXAA, settingsMenuDefaults.toInt(prefs.getBoolean(KEY_VIDEO_FXAA, false)));
        jSONObject.put(KEY_VIDEO_FSR1, settingsMenuDefaults.normalizeVideoFsr1(prefs.getInt(KEY_VIDEO_FSR1, 0)));
        jSONObject.put(KEY_VIDEO_FSR1_SHARPNESS, settingsMenuDefaults.normalizeVideoFsr1Sharpness(prefs.getInt(KEY_VIDEO_FSR1_SHARPNESS, 50)));
        jSONObject.put(KEY_VIDEO_ANISOTROPY, settingsMenuDefaults.normalizeVideoAnisotropy(prefs.getInt(KEY_VIDEO_ANISOTROPY, 2)));
        jSONObject.put(KEY_VIDEO_WATER_QUALITY, prefs.getInt(KEY_VIDEO_WATER_QUALITY, 0));
        jSONObject.put(KEY_VIDEO_GRASS_DISTANCE, RangesKt.coerceIn(prefs.getInt(KEY_VIDEO_GRASS_DISTANCE, 0), 0, 100));
        jSONObject.put(KEY_VIDEO_FAR_CLIP, prefs.getInt(KEY_VIDEO_FAR_CLIP, 40));
        jSONObject.put(KEY_VIDEO_BRIGHTNESS, RangesKt.coerceIn(prefs.getInt(KEY_VIDEO_BRIGHTNESS, 60), 25, 100));
        jSONObject.put(KEY_VIDEO_MAX_FPS, prefs.getInt(KEY_VIDEO_MAX_FPS, 60));
        jSONObject.put(KEY_VIDEO_RENDER_SCALE, prefs.getInt(KEY_VIDEO_RENDER_SCALE, 85));
        jSONObject.put(KEY_CPU_MODE, prefs.getInt(KEY_CPU_MODE, 0));
        String jSONObject2 = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
        return jSONObject2;
    }

    @JvmStatic
    public static final void reset(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        prefs(context).edit().putInt(KEY_CHAT_FONT_SIZE, 1).putInt(KEY_CHAT_COUNTS, 2).putInt(KEY_GAME_MODE, 0).putInt(KEY_KEYBOARD_TYPE, 0).putBoolean(KEY_FULL_SCREEN, true).putBoolean(KEY_SHOW_FPS, false).putBoolean(KEY_TIME_IN_CHAT, false).putBoolean(KEY_SHOW_BINDS_ON_SCREEN, false).putInt(KEY_CAMERA_VIEW, 2).putInt(KEY_STEERING, 0).putInt(KEY_GYRO_AIM_MODE, 0).putBoolean(KEY_BACK_VIEW, true).putInt(KEY_CAMERA_SENSITIVITY, 100).putInt(KEY_AIM_SENSITIVITY, 100).putInt(KEY_TOUCH_CAMERA_SMOOTHING, 1).putInt(KEY_VOLUME_SURROUNDING, 100).putInt(KEY_VOICE_CHAT_VOLUME, 100).putInt(KEY_MIC_VOLUME, 100).putInt(KEY_VEHICLE_MUSIC_VOLUME, 100).putInt(KEY_BOOM_BOX_MUSIC_SOUND, 100).putBoolean(KEY_MIC_ENABLED, true).putBoolean(KEY_AMBIENT_SOUNDS, true).putInt(KEY_VIDEO_EFFECTS, 1).putInt(KEY_AMBIENT_OCCLUSION_QUALITY, 0).putInt(KEY_AMBIENT_OCCLUSION_VERSION, 2).putInt(KEY_SURFACE_DETAIL_QUALITY, 0).remove(KEY_SURFACE_DETAIL).remove(KEY_AMBIENT_OCCLUSION).putInt(KEY_VIDEO_SHADOWS, 0).putInt(KEY_SHADOW_QUALITY_VERSION, 3).putInt(KEY_VIDEO_VEHICLES, 2).putBoolean(KEY_VIDEO_VSYNC, false).putInt(KEY_VIDEO_MSAA, 1).putBoolean(KEY_VIDEO_FXAA, false).putInt(KEY_VIDEO_FSR1, 0).putInt(KEY_VIDEO_FSR1_SHARPNESS, 50).putInt(KEY_VIDEO_ANISOTROPY, 2).putInt(KEY_VIDEO_WATER_QUALITY, 0).putInt(KEY_VIDEO_GRASS_DISTANCE, 0).putInt(KEY_VIDEO_FAR_CLIP, 40).putInt(KEY_VIDEO_BRIGHTNESS, 60).putInt(KEY_VIDEO_MAX_FPS, 60).putInt(KEY_VIDEO_RENDER_SCALE, 85).putInt(KEY_CPU_MODE, 0).apply();
    }
}

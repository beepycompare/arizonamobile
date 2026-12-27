package com.miami.game.core.settings;

import android.content.SharedPreferences;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0012J\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00162\u0006\u0010\u0011\u001a\u00020\u0012J\u0016\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0005J\u001e\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/miami/game/core/settings/GameSeasonSettings;", "", "<init>", "()V", "DEFAULT_SEASON", "Lcom/miami/game/core/settings/GameSeason;", "getDEFAULT_SEASON", "()Lcom/miami/game/core/settings/GameSeason;", "DEFAULT_SWITCH_VISIBLE", "", "REMOTE_CONFIG_DEFAULT", "", "REMOTE_CONFIG_SWITCH_VISIBLE", "KEY_SEASON", "KEY_REMOTE_DEFAULT", "KEY_REMOTE_SWITCH_VISIBLE", "isSwitchVisible", "prefs", "Landroid/content/SharedPreferences;", "defaultSeason", "activeSeason", "activeVariantTags", "", "select", "season", "applyRemoteConfig", "switchVisible", "settings"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class GameSeasonSettings {
    public static final boolean DEFAULT_SWITCH_VISIBLE = true;
    private static final String KEY_REMOTE_DEFAULT = "seasonRemoteDefault";
    private static final String KEY_REMOTE_SWITCH_VISIBLE = "seasonRemoteSwitchVisible";
    public static final String KEY_SEASON = "season";
    public static final String REMOTE_CONFIG_DEFAULT = "launcher_season_default";
    public static final String REMOTE_CONFIG_SWITCH_VISIBLE = "launcher_season_switch_visible";
    public static final GameSeasonSettings INSTANCE = new GameSeasonSettings();
    private static final GameSeason DEFAULT_SEASON = GameSeason.WINTER;

    private GameSeasonSettings() {
    }

    public final GameSeason getDEFAULT_SEASON() {
        return DEFAULT_SEASON;
    }

    public final boolean isSwitchVisible(SharedPreferences prefs) {
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        if (prefs.contains(KEY_REMOTE_SWITCH_VISIBLE)) {
            return prefs.getBoolean(KEY_REMOTE_SWITCH_VISIBLE, true);
        }
        return true;
    }

    public final GameSeason defaultSeason(SharedPreferences prefs) {
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        GameSeason fromTag = GameSeason.Companion.fromTag(prefs.getString(KEY_REMOTE_DEFAULT, null));
        return fromTag == null ? DEFAULT_SEASON : fromTag;
    }

    public final GameSeason activeSeason(SharedPreferences prefs) {
        GameSeason fromTag;
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        return (isSwitchVisible(prefs) && (fromTag = GameSeason.Companion.fromTag(prefs.getString("season", null))) != null) ? fromTag : defaultSeason(prefs);
    }

    public final Set<String> activeVariantTags(SharedPreferences prefs) {
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        return SetsKt.setOf(activeSeason(prefs).getTag());
    }

    public final boolean select(SharedPreferences prefs, GameSeason season) {
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        Intrinsics.checkNotNullParameter(season, "season");
        return prefs.edit().putString("season", season.getTag()).commit();
    }

    public final boolean applyRemoteConfig(SharedPreferences prefs, String defaultSeason, String switchVisible) {
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        Intrinsics.checkNotNullParameter(defaultSeason, "defaultSeason");
        Intrinsics.checkNotNullParameter(switchVisible, "switchVisible");
        GameSeason activeSeason = activeSeason(prefs);
        SharedPreferences.Editor edit = prefs.edit();
        GameSeason fromTag = GameSeason.Companion.fromTag(defaultSeason);
        if (fromTag != null) {
            edit.putString(KEY_REMOTE_DEFAULT, fromTag.getTag());
        } else {
            edit.remove(KEY_REMOTE_DEFAULT);
        }
        String obj = StringsKt.trim((CharSequence) switchVisible).toString();
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = obj.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (Intrinsics.areEqual(lowerCase, "true")) {
            edit.putBoolean(KEY_REMOTE_SWITCH_VISIBLE, true);
        } else if (Intrinsics.areEqual(lowerCase, "false")) {
            edit.putBoolean(KEY_REMOTE_SWITCH_VISIBLE, false);
        } else {
            edit.remove(KEY_REMOTE_SWITCH_VISIBLE);
        }
        edit.apply();
        return activeSeason(prefs) != activeSeason;
    }
}

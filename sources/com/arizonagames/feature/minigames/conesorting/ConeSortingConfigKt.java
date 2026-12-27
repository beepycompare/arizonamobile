package com.arizonagames.feature.minigames.conesorting;

import kotlin.Metadata;
import ru.mrlargha.commonui.minigames.MinigameAppearance;
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"defaultConeSortingAppearance", "Lru/mrlargha/commonui/minigames/MinigameAppearance;", "defaultConeSortingAssets", "Lcom/arizonagames/feature/minigames/conesorting/ConeSortingAssets;", "defaultConeSortingTexts", "Lcom/arizonagames/feature/minigames/conesorting/ConeSortingTexts;", "gearsConfig", "Lcom/arizonagames/feature/minigames/conesorting/ConeSortingConfig;", "fusesConfig", "cone-sorting"}, k = 2, mv = {2, 4, 0}, xi = 48)
public final class ConeSortingConfigKt {
    private static final MinigameAppearance defaultConeSortingAppearance;
    private static final ConeSortingAssets defaultConeSortingAssets;
    private static final ConeSortingTexts defaultConeSortingTexts;
    private static final ConeSortingConfig fusesConfig;
    private static final ConeSortingConfig gearsConfig;

    static {
        MinigameAppearance minigameAppearance = new MinigameAppearance(R.string.cone_sorting_title, R.string.cone_sorting_instruction, R.drawable.cone_sorting_background, -5046432);
        defaultConeSortingAppearance = minigameAppearance;
        ConeSortingAssets coneSortingAssets = new ConeSortingAssets(R.drawable.cone_sorting_rod, R.drawable.cone_sorting_red, R.drawable.cone_sorting_blue, R.drawable.cone_sorting_green, R.drawable.cone_sorting_orange, R.drawable.cone_sorting_red, R.drawable.cone_sorting_info, R.drawable.cone_sorting_mouse, 0.0f, 0.0f, 0.0f, 0.0f, 3840, null);
        defaultConeSortingAssets = coneSortingAssets;
        defaultConeSortingTexts = new ConeSortingTexts(R.string.cone_sorting_progress_label, R.string.cone_sorting_control_hint, R.string.cone_sorting_no_moves, R.string.cone_sorting_pole_description, R.string.cone_sorting_selected, null, 32, null);
        gearsConfig = new ConeSortingConfig(MinigameAppearance.copy$default(minigameAppearance, R.string.cone_sorting_gears_title, R.string.cone_sorting_gears_instruction, R.drawable.cone_sorting_gears_background, 0, 8, null), ConeSortingAssets.copy$default(coneSortingAssets, R.drawable.cone_sorting_axis, R.drawable.cone_sorting_gear_red, R.drawable.cone_sorting_gear_blue, R.drawable.cone_sorting_gear_green, R.drawable.cone_sorting_gear_yellow, R.drawable.cone_sorting_gear_icon, 0, 0, 0.693f, 0.03f, 0.02f, 0.988f, 192, null), new ConeSortingTexts(R.string.cone_sorting_gears_progress_label, R.string.cone_sorting_gears_control_hint, R.string.cone_sorting_gears_no_moves, R.string.cone_sorting_gears_pole_description, R.string.cone_sorting_gears_selected, Integer.valueOf(R.string.cone_sorting_gears_completed_title)));
        fusesConfig = new ConeSortingConfig(MinigameAppearance.copy$default(minigameAppearance, R.string.cone_sorting_fuses_title, R.string.cone_sorting_fuses_instruction, R.drawable.cone_sorting_fuses_background, 0, 8, null), ConeSortingAssets.copy$default(coneSortingAssets, R.drawable.cone_sorting_axis, R.drawable.cone_sorting_fuse_red, R.drawable.cone_sorting_fuse_blue, R.drawable.cone_sorting_fuse_green, R.drawable.cone_sorting_fuse_yellow, R.drawable.cone_sorting_fuse_icon, 0, 0, 0.729f, 0.012f, 0.05f, 0.925f, 192, null), new ConeSortingTexts(R.string.cone_sorting_progress_label, R.string.cone_sorting_fuses_control_hint, R.string.cone_sorting_fuses_no_moves, R.string.cone_sorting_fuses_pole_description, R.string.cone_sorting_selected, Integer.valueOf(R.string.cone_sorting_fuses_completed_title)));
    }
}

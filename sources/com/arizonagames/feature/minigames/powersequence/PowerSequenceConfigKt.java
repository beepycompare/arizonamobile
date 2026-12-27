package com.arizonagames.feature.minigames.powersequence;

import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import ru.mrlargha.commonui.minigames.MinigameAppearance;
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"defaultPowerSequenceAppearance", "Lru/mrlargha/commonui/minigames/MinigameAppearance;", "defaultPowerSequenceAssets", "Lcom/arizonagames/feature/minigames/powersequence/PowerSequenceAssets;", "crystals", "Lcom/arizonagames/feature/minigames/powersequence/PowerSequenceCrystals;", "crystalStageStyle", "Lcom/arizonagames/feature/minigames/powersequence/PowerSequenceStageStyle;", "crystalAppearance", "crystalAssets", "power-sequence"}, k = 2, mv = {2, 4, 0}, xi = 48)
public final class PowerSequenceConfigKt {
    private static final MinigameAppearance crystalAppearance;
    private static final PowerSequenceAssets crystalAssets;
    private static final PowerSequenceStageStyle crystalStageStyle;
    private static final PowerSequenceCrystals crystals;
    private static final MinigameAppearance defaultPowerSequenceAppearance;
    private static final PowerSequenceAssets defaultPowerSequenceAssets;

    static {
        MinigameAppearance minigameAppearance = new MinigameAppearance(R.string.power_sequence_title, R.string.power_sequence_instruction, R.drawable.power_sequence_background, -5046432);
        defaultPowerSequenceAppearance = minigameAppearance;
        PowerSequenceAssets powerSequenceAssets = new PowerSequenceAssets(R.drawable.power_sequence_info, R.drawable.power_sequence_mouse, R.drawable.power_sequence_stage_icon, R.drawable.power_sequence_button_red, R.drawable.power_sequence_button_blue, R.drawable.power_sequence_button_green, R.drawable.power_sequence_button_yellow, R.drawable.power_sequence_shape_triangle, R.drawable.power_sequence_shape_square, R.drawable.power_sequence_shape_circle, R.drawable.power_sequence_shape_diamond);
        defaultPowerSequenceAssets = powerSequenceAssets;
        crystals = new PowerSequenceCrystals(R.drawable.power_sequence_crystal_triangle, R.drawable.power_sequence_crystal_square, R.drawable.power_sequence_crystal_circle, R.drawable.power_sequence_crystal_diamond, CollectionsKt.listOf((Object[]) new Integer[]{-20931, -11096577, -12613889, -6811}), R.string.power_sequence_crystal_triangle, R.string.power_sequence_crystal_square, R.string.power_sequence_crystal_circle, R.string.power_sequence_crystal_diamond);
        crystalStageStyle = new PowerSequenceStageStyle(53.0f, 20.0f, 25.6f, 5.0f, -13468, -4602933);
        crystalAppearance = MinigameAppearance.copy$default(minigameAppearance, 0, R.string.power_sequence_crystals_instruction, R.drawable.power_sequence_grid_background, 0, 9, null);
        crystalAssets = PowerSequenceAssets.copy$default(powerSequenceAssets, 0, 0, R.drawable.power_sequence_crystal_diamond, 0, 0, 0, 0, 0, 0, 0, 0, 2043, null);
    }
}

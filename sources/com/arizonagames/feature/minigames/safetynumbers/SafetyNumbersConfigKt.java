package com.arizonagames.feature.minigames.safetynumbers;

import kotlin.Metadata;
import ru.mrlargha.commonui.minigames.MinigameAppearance;
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"defaultSafetyNumbersAppearance", "Lru/mrlargha/commonui/minigames/MinigameAppearance;", "defaultSafetyNumbersAssets", "Lcom/arizonagames/feature/minigames/safetynumbers/SafetyNumbersAssets;", "workshopSafetyNumbersAppearance", "safety-numbers"}, k = 2, mv = {2, 4, 0}, xi = 48)
public final class SafetyNumbersConfigKt {
    private static final MinigameAppearance defaultSafetyNumbersAppearance;
    private static final SafetyNumbersAssets defaultSafetyNumbersAssets;
    private static final MinigameAppearance workshopSafetyNumbersAppearance;

    static {
        MinigameAppearance minigameAppearance = new MinigameAppearance(R.string.safety_numbers_title, R.string.safety_numbers_instruction, R.drawable.safety_numbers_background, -5046432);
        defaultSafetyNumbersAppearance = minigameAppearance;
        defaultSafetyNumbersAssets = new SafetyNumbersAssets(R.drawable.safety_numbers_button_left, R.drawable.safety_numbers_button, R.drawable.safety_numbers_button_right, R.drawable.safety_numbers_correct, R.drawable.safety_numbers_info, R.drawable.safety_numbers_mouse, false, null, 192, null);
        workshopSafetyNumbersAppearance = MinigameAppearance.copy$default(minigameAppearance, 0, 0, R.drawable.safety_numbers_v1_background, 0, 11, null);
    }
}

package com.arizonagames.feature.minigames.wireconnection;

import kotlin.Metadata;
import ru.mrlargha.commonui.minigames.MinigameAppearance;
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"defaultWireConnectionAppearance", "Lru/mrlargha/commonui/minigames/MinigameAppearance;", "defaultWireConnectionAssets", "Lcom/arizonagames/feature/minigames/wireconnection/WireConnectionAssets;", "workshopWireConnectionAppearance", "workshopWireConnectionAssets", "wire-connection"}, k = 2, mv = {2, 4, 0}, xi = 48)
public final class WireConnectionConfigKt {
    private static final MinigameAppearance defaultWireConnectionAppearance;
    private static final WireConnectionAssets defaultWireConnectionAssets;
    private static final MinigameAppearance workshopWireConnectionAppearance;
    private static final WireConnectionAssets workshopWireConnectionAssets;

    static {
        MinigameAppearance minigameAppearance = new MinigameAppearance(R.string.wire_connection_title, R.string.wire_connection_instruction, R.drawable.wire_connection_background, -5046432);
        defaultWireConnectionAppearance = minigameAppearance;
        WireConnectionAssets wireConnectionAssets = new WireConnectionAssets(R.drawable.wire_connection_info, R.drawable.wire_connection_stage_icon, R.drawable.wire_connection_mouse, R.drawable.wire_connection_terminal_plus, R.drawable.wire_connection_terminal_minus, false, 32, null);
        defaultWireConnectionAssets = wireConnectionAssets;
        workshopWireConnectionAppearance = MinigameAppearance.copy$default(minigameAppearance, 0, 0, R.drawable.wire_connection_v1_background, 0, 11, null);
        workshopWireConnectionAssets = WireConnectionAssets.copy$default(wireConnectionAssets, 0, R.drawable.wire_connection_v1_terminal_plus, 0, R.drawable.wire_connection_v1_terminal_plus, R.drawable.wire_connection_v1_terminal_minus, false, 5, null);
    }
}

package com.arizonagames.feature.minigames.fishinggame;

import kotlin.Metadata;
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/arizonagames/feature/minigames/fishinggame/FishingGameProtocol;", "", "<init>", "()V", "SUB_INITIALIZE", "", "SUB_RESULT", "SUB_START", "SUB_FINISH", "SUB_CLOSE", "SUB_SOUND", "INDEX_KEY", "RESULT_WIN", "", "RESULT_LINE", "RESULT_ESCAPE", "RESULT_BITE", "CLOSE_CONTINUE", "CLOSE_CANCELLED", "CATCH_TYPE_ITEM", "REJECT_INVENTORY", "fishing-game"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class FishingGameProtocol {
    public static final String CATCH_TYPE_ITEM = "item";
    public static final String CLOSE_CANCELLED = "cancelled";
    public static final String CLOSE_CONTINUE = "continue";
    public static final int INDEX_KEY = 0;
    public static final FishingGameProtocol INSTANCE = new FishingGameProtocol();
    public static final String REJECT_INVENTORY = "inventory";
    public static final String RESULT_BITE = "bite";
    public static final String RESULT_ESCAPE = "escape";
    public static final String RESULT_LINE = "line";
    public static final String RESULT_WIN = "win";
    public static final int SUB_CLOSE = 3;
    public static final int SUB_FINISH = 2;
    public static final int SUB_INITIALIZE = 0;
    public static final int SUB_RESULT = 1;
    public static final int SUB_SOUND = 4;
    public static final int SUB_START = 1;

    private FishingGameProtocol() {
    }
}

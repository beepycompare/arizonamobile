package com.arizonagames.feature.minigames.fishcutting;

import kotlin.Metadata;
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/arizonagames/feature/minigames/fishcutting/FishCuttingProtocol;", "", "<init>", "()V", "SUB_INITIALIZE", "", "SUB_RESULT", "SUB_FINISH", "SUB_CLOSE", "SUB_SOUND", "INDEX_KEY", "RESULT_SUCCESS", "", "RESULT_FAILURE", "CLOSE_CONTINUE", "CLOSE_CANCELLED", "MAX_SOUNDS_PER_SECOND", "fish-cutting"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class FishCuttingProtocol {
    public static final String CLOSE_CANCELLED = "cancelled";
    public static final String CLOSE_CONTINUE = "continue";
    public static final int INDEX_KEY = 0;
    public static final FishCuttingProtocol INSTANCE = new FishCuttingProtocol();
    public static final int MAX_SOUNDS_PER_SECOND = 15;
    public static final String RESULT_FAILURE = "failure";
    public static final String RESULT_SUCCESS = "success";
    public static final int SUB_CLOSE = 2;
    public static final int SUB_FINISH = 1;
    public static final int SUB_INITIALIZE = 0;
    public static final int SUB_RESULT = 1;
    public static final int SUB_SOUND = 3;

    private FishCuttingProtocol() {
    }
}

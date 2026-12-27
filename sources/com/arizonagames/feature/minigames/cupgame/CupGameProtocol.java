package com.arizonagames.feature.minigames.cupgame;

import kotlin.Metadata;
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/arizonagames/feature/minigames/cupgame/CupGameProtocol;", "", "<init>", "()V", "SUB_ROUND", "", "SUB_RESULT", "SUB_CLOSE", "SUB_PICK", "SUB_TIMEOUT", "INDEX_KEY", "FINAL_WIN", "", "FINAL_LOSE", "REASON_TIMEOUT", "CLOSE_CANCELLED", "CLOSE_FINISHED", "cup-game"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class CupGameProtocol {
    public static final String CLOSE_CANCELLED = "cancelled";
    public static final String CLOSE_FINISHED = "finished";
    public static final String FINAL_LOSE = "lose";
    public static final String FINAL_WIN = "win";
    public static final int INDEX_KEY = 0;
    public static final CupGameProtocol INSTANCE = new CupGameProtocol();
    public static final String REASON_TIMEOUT = "timeout";
    public static final int SUB_CLOSE = 0;
    public static final int SUB_PICK = 1;
    public static final int SUB_RESULT = 1;
    public static final int SUB_ROUND = 0;
    public static final int SUB_TIMEOUT = 2;

    private CupGameProtocol() {
    }
}

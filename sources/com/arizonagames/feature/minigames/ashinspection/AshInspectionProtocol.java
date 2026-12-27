package com.arizonagames.feature.minigames.ashinspection;

import kotlin.Metadata;
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/arizonagames/feature/minigames/ashinspection/AshInspectionProtocol;", "", "<init>", "()V", "SUB_START", "", "SUB_CLOSE", "SUB_RESULT", "INDEX_KEY", "RESULT_SUCCESS", "", "RESULT_FAIL", "REASON_TIME", "REASON_ERRORS", "FINDINGS_PER_ATTEMPT", "DEFAULT_TIME_SEC", "DEFAULT_PENALTY_SEC", "DEFAULT_MAX_ERRORS", "ash-inspection"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class AshInspectionProtocol {
    public static final int DEFAULT_MAX_ERRORS = 3;
    public static final int DEFAULT_PENALTY_SEC = 3;
    public static final int DEFAULT_TIME_SEC = 45;
    public static final int FINDINGS_PER_ATTEMPT = 4;
    public static final int INDEX_KEY = 0;
    public static final AshInspectionProtocol INSTANCE = new AshInspectionProtocol();
    public static final String REASON_ERRORS = "errors";
    public static final String REASON_TIME = "time";
    public static final String RESULT_FAIL = "fail";
    public static final String RESULT_SUCCESS = "success";
    public static final int SUB_CLOSE = 0;
    public static final int SUB_RESULT = 1;
    public static final int SUB_START = 0;

    private AshInspectionProtocol() {
    }
}

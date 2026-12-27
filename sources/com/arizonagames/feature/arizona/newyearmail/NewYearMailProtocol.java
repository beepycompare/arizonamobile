package com.arizonagames.feature.arizona.newyearmail;

import kotlin.Metadata;
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/arizonagames/feature/arizona/newyearmail/NewYearMailProtocol;", "", "<init>", "()V", "VERSION", "", "SUB_STATE", "SUB_ACTION", "ACTION_INDEX_KEY", "KIND_NORMAL", "KIND_MIDNIGHT", "DEFAULT_CAPACITY", "URGENT_MS", "", "DELIVERY_ACTIVE", "", "DELIVERY_MIDNIGHT", "DELIVERY_RESTING", "DELIVERY_FINISHED", "DELIVERY_LOCKED", "MIDNIGHT_AT", "new-year-mail"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class NewYearMailProtocol {
    public static final int ACTION_INDEX_KEY = 0;
    public static final int DEFAULT_CAPACITY = 40;
    public static final String DELIVERY_ACTIVE = "active";
    public static final String DELIVERY_FINISHED = "finished";
    public static final String DELIVERY_LOCKED = "locked";
    public static final String DELIVERY_MIDNIGHT = "midnight";
    public static final String DELIVERY_RESTING = "resting";
    public static final NewYearMailProtocol INSTANCE = new NewYearMailProtocol();
    public static final int KIND_MIDNIGHT = 1;
    public static final int KIND_NORMAL = 0;
    public static final String MIDNIGHT_AT = "00:00";
    public static final int SUB_ACTION = 0;
    public static final int SUB_STATE = 0;
    public static final long URGENT_MS = 10800000;
    public static final int VERSION = 1;

    private NewYearMailProtocol() {
    }
}

package com.arizonagames.feature.arizona.moonbonuses;

import kotlin.Metadata;
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/arizonagames/feature/arizona/moonbonuses/MoonBonusesProtocol;", "", "<init>", "()V", "VERSION", "", "SUB_STATE", "SUB_ACTION", "INDEX_KEY", "ACTION_ACTIVATE", "", "STATE_LOCKED", "STATE_READY", "STATE_ACTIVE", "moon-bonuses"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class MoonBonusesProtocol {
    public static final String ACTION_ACTIVATE = "activate";
    public static final int INDEX_KEY = 0;
    public static final MoonBonusesProtocol INSTANCE = new MoonBonusesProtocol();
    public static final int STATE_ACTIVE = 2;
    public static final int STATE_LOCKED = 0;
    public static final int STATE_READY = 1;
    public static final int SUB_ACTION = 0;
    public static final int SUB_STATE = 0;
    public static final int VERSION = 1;

    private MoonBonusesProtocol() {
    }
}

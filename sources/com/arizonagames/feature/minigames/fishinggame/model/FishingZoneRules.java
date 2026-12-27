package com.arizonagames.feature.minigames.fishinggame.model;

import kotlin.Metadata;
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/arizonagames/feature/minigames/fishinggame/model/FishingZoneRules;", "", "<init>", "()V", "EDGE_MARGIN", "", "CLEARANCE", "TARGET_GAP", "FALLBACK_GAP", "RED_GAP", "RED_MIN_OFFSET", "RED_CLEARANCE", "RED_WIDTH", "RED_TENSION", "RED_LIFETIME", "BLUE_ATTEMPTS", "", "BLUE_WIDTH", "BLUE_LIFETIME", "BLUE_TENSION_RELIEF", "BLUE_EXTRA_TIME", "fishing-game"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class FishingZoneRules {
    public static final int BLUE_ATTEMPTS = 8;
    public static final double BLUE_EXTRA_TIME = 1.5d;
    public static final double BLUE_LIFETIME = 5.0d;
    public static final double BLUE_TENSION_RELIEF = 25.0d;
    public static final double BLUE_WIDTH = 14.0d;
    public static final double CLEARANCE = 1.0d;
    public static final double EDGE_MARGIN = 4.0d;
    public static final double FALLBACK_GAP = 3.0d;
    public static final FishingZoneRules INSTANCE = new FishingZoneRules();
    public static final double RED_CLEARANCE = 9.0d;
    public static final double RED_GAP = 50.0d;
    public static final double RED_LIFETIME = 6.0d;
    public static final double RED_MIN_OFFSET = 22.0d;
    public static final double RED_TENSION = 30.0d;
    public static final double RED_WIDTH = 16.0d;
    public static final double TARGET_GAP = 35.0d;

    private FishingZoneRules() {
    }
}

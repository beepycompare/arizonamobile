package com.arizonagames.feature.minigames.fishcutting.model;

import kotlin.Metadata;
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\t\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/arizonagames/feature/minigames/fishcutting/model/FishCuttingRules;", "", "<init>", "()V", "OVERTIME_QUALITY_PER_SECOND", "", "BELLY_CROOKED", "", "BELLY_HINT_SECONDS", "QUALITY_GOLD", "QUALITY_GREEN", "QUALITY_WARNING", "QUALITY_DANGER", "STEP_SECONDS", "STAGE_BANNER", "STAGE_TRANSITION", "POURING", "EMPTY_BELLY", "FAILURE_GUARD_MS", "", "SUCCESS_GUARD_MS", "BOARD_WIDTH", "BOARD_HEIGHT", "FISH_CLIP_WIDTH", "SLASH_SPEED", "HIT_PADDING", "jarCount", "quality", "fish-cutting"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class FishCuttingRules {
    public static final double BELLY_CROOKED = 0.8d;
    public static final double BELLY_HINT_SECONDS = 1.0d;
    public static final double BOARD_HEIGHT = 560.0d;
    public static final double BOARD_WIDTH = 1159.0d;
    public static final double EMPTY_BELLY = 1.6d;
    public static final long FAILURE_GUARD_MS = 600;
    public static final double FISH_CLIP_WIDTH = 600.0d;
    public static final double HIT_PADDING = 26.0d;
    public static final FishCuttingRules INSTANCE = new FishCuttingRules();
    public static final int OVERTIME_QUALITY_PER_SECOND = 6;
    public static final double POURING = 1.6d;
    public static final double QUALITY_DANGER = 45.0d;
    public static final double QUALITY_GOLD = 90.0d;
    public static final double QUALITY_GREEN = 60.0d;
    public static final double QUALITY_WARNING = 70.0d;
    public static final double SLASH_SPEED = 300.0d;
    public static final double STAGE_BANNER = 1.0d;
    public static final double STAGE_TRANSITION = 0.9d;
    public static final double STEP_SECONDS = 0.05d;
    public static final long SUCCESS_GUARD_MS = 400;

    public final int jarCount(double d) {
        if (d >= 90.0d) {
            return 3;
        }
        return d >= 60.0d ? 2 : 1;
    }

    private FishCuttingRules() {
    }
}

package com.arizonagames.feature.minigames.fishcutting;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\n\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/arizonagames/feature/minigames/fishcutting/FishCuttingSound;", "", "<init>", "()V", "CLICK", "", "TOSS", "SLASH", "CUT", "PERFECT", "HOOK", "ICE", "DROP", "MISS", "BELLY_CUTS", "", "getBELLY_CUTS", "()Ljava/util/List;", "SLIP", "BILE", "FILM", "TEAR", "SPILL", "STAGE", "LID", "fish-cutting"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class FishCuttingSound {
    public static final String BILE = "bile_hit";
    public static final String CLICK = "ui_click";
    public static final String CUT = "chop_line";
    public static final String DROP = "drop_fish";
    public static final String FILM = "snip_film";
    public static final String HOOK = "hook_hit";
    public static final String ICE = "ice_hit";
    public static final String LID = "lid_jar";
    public static final String MISS = "squish_miss_or_grab";
    public static final String PERFECT = "perfect_chop";
    public static final String SLASH = "slash_knife";
    public static final String SLIP = "slip_knife";
    public static final String SPILL = "spill_roe";
    public static final String STAGE = "stage_done";
    public static final String TEAR = "tear_sac";
    public static final String TOSS = "toss_fish_up";
    public static final FishCuttingSound INSTANCE = new FishCuttingSound();
    private static final List<String> BELLY_CUTS = CollectionsKt.listOf((Object[]) new String[]{"cut_belly_1", "cut_belly_2", "cut_belly_3", "cut_belly_4", "cut_belly_5", "cut_belly_6"});

    private FishCuttingSound() {
    }

    public final List<String> getBELLY_CUTS() {
        return BELLY_CUTS;
    }
}

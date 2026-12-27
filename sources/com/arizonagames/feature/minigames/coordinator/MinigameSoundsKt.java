package com.arizonagames.feature.minigames.coordinator;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import ru.mrlargha.commonui.utils.MinigameSoundSet;
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u001a\u001a\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0000¨\u0006\u0006"}, d2 = {"minigameSoundSet", "Lru/mrlargha/commonui/utils/MinigameSoundSet;", "type", "Lcom/arizonagames/feature/minigames/coordinator/MinigameType;", "visualType", "", "coordinator"}, k = 2, mv = {2, 4, 0}, xi = 48)
public final class MinigameSoundsKt {

    @Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
    public static final class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MinigameType.values().length];
            try {
                iArr[MinigameType.sequenceMemoryGame.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MinigameType.itemsSortGame.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MinigameType.wireConnectionGame.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[MinigameType.shulteGame.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[MinigameType.matchThreeGame.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final MinigameSoundSet minigameSoundSet(MinigameType type, int i) {
        Intrinsics.checkNotNullParameter(type, "type");
        int i2 = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
        if (i2 == 1) {
            if (i == 1 || i == 2) {
                return new MinigameSoundSet(Integer.valueOf(com.arizonagames.feature.minigames.powersequence.R.raw.power_sequence_music), null, null, null, Integer.valueOf(com.arizonagames.feature.minigames.powersequence.R.raw.power_sequence_new_stage), null, null, CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(com.arizonagames.feature.minigames.powersequence.R.raw.power_sequence_signal_1), Integer.valueOf(com.arizonagames.feature.minigames.powersequence.R.raw.power_sequence_signal_2), Integer.valueOf(com.arizonagames.feature.minigames.powersequence.R.raw.power_sequence_signal_3), Integer.valueOf(com.arizonagames.feature.minigames.powersequence.R.raw.power_sequence_signal_4)}), null, 366, null);
            }
            return null;
        } else if (i2 == 2) {
            if (i == 1 || i == 2) {
                return new MinigameSoundSet(Integer.valueOf(com.arizonagames.feature.minigames.conesorting.R.raw.cone_sorting_gears_music), Integer.valueOf(com.arizonagames.feature.minigames.conesorting.R.raw.cone_sorting_gear_select), Integer.valueOf(com.arizonagames.feature.minigames.conesorting.R.raw.cone_sorting_gear_move), null, Integer.valueOf(ru.mrlargha.commonui.R.raw.minigame_ny_next_stage), null, null, null, null, 488, null);
            }
            return null;
        } else if (i2 == 3) {
            if (i == 1) {
                return new MinigameSoundSet(Integer.valueOf(com.arizonagames.feature.minigames.wireconnection.R.raw.wire_connection_music), null, Integer.valueOf(com.arizonagames.feature.minigames.wireconnection.R.raw.wire_connection_correct), Integer.valueOf(com.arizonagames.feature.minigames.wireconnection.R.raw.wire_connection_error), Integer.valueOf(ru.mrlargha.commonui.R.raw.minigame_ny_next_stage), null, null, null, null, 482, null);
            }
            return null;
        } else if (i2 == 4) {
            if (i == 1) {
                return new MinigameSoundSet(Integer.valueOf(com.arizonagames.feature.minigames.safetynumbers.R.raw.safety_numbers_music), null, Integer.valueOf(com.arizonagames.feature.minigames.safetynumbers.R.raw.safety_numbers_correct), Integer.valueOf(com.arizonagames.feature.minigames.safetynumbers.R.raw.safety_numbers_error), null, null, null, null, null, 498, null);
            }
            return null;
        } else if (i2 == 5) {
            if (i == 1) {
                return new MinigameSoundSet(Integer.valueOf(com.arizonagames.feature.minigames.firematch.R.raw.fire_match_documents_music), null, Integer.valueOf(com.arizonagames.feature.minigames.firematch.R.raw.fire_match_document_found), null, null, null, null, null, null, TypedValues.PositionType.TYPE_PERCENT_X, null);
            }
            return null;
        } else {
            throw new NoWhenBranchMatchedException();
        }
    }
}

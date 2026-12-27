package com.arizonagames.feature.minigames.media.model;

import com.arizonagames.feature.minigames.media.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007b\u0002\b\n¢\u0006\u0002\u0010\tJ\u0014\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\rH\u0007b\u0002\b\nJ\u0014\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H\u0007b\u0002\b\u0010R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/arizonagames/feature/minigames/media/model/MediaAssets;", "", "<init>", "()V", "emblems", "", "", "emblem", "factionId", "(I)Ljava/lang/Integer;", "Landroidx/annotation/DrawableRes;", "edition", "editionId", "Lcom/arizonagames/feature/minigames/media/model/MediaEditionId;", "placeColor", "place", "Landroidx/annotation/ColorRes;", "media"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class MediaAssets {
    public static final MediaAssets INSTANCE = new MediaAssets();
    private static final List<Integer> emblems = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.drawable.media_faction_0), Integer.valueOf(R.drawable.media_faction_1), Integer.valueOf(R.drawable.media_faction_2), Integer.valueOf(R.drawable.media_faction_3), Integer.valueOf(R.drawable.media_faction_4), Integer.valueOf(R.drawable.media_faction_5), Integer.valueOf(R.drawable.media_faction_6), Integer.valueOf(R.drawable.media_faction_7), Integer.valueOf(R.drawable.media_faction_8), Integer.valueOf(R.drawable.media_faction_9), Integer.valueOf(R.drawable.media_faction_10), Integer.valueOf(R.drawable.media_faction_11), Integer.valueOf(R.drawable.media_faction_12), Integer.valueOf(R.drawable.media_faction_13), Integer.valueOf(R.drawable.media_faction_14), Integer.valueOf(R.drawable.media_faction_15)});

    @Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
    public static final class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MediaEditionId.values().length];
            try {
                iArr[MediaEditionId.LOS_SANTOS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MediaEditionId.LAS_VENTURAS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MediaEditionId.SAN_FIERRO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private MediaAssets() {
    }

    public final Integer emblem(int i) {
        return (Integer) CollectionsKt.getOrNull(emblems, i);
    }

    public final int edition(MediaEditionId editionId) {
        Intrinsics.checkNotNullParameter(editionId, "editionId");
        int i = WhenMappings.$EnumSwitchMapping$0[editionId.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                return R.drawable.media_edition_sf;
            }
            return R.drawable.media_edition_lv;
        }
        return R.drawable.media_edition_ls;
    }

    public final int placeColor(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return R.color.media_place_3;
                }
                return R.color.media_accent;
            }
            return R.color.media_place_2;
        }
        return R.color.media_accent;
    }
}

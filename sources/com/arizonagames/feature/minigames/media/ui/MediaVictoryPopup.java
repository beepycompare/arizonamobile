package com.arizonagames.feature.minigames.media.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import com.arizonagames.feature.minigames.media.R;
import com.arizonagames.feature.minigames.media.databinding.ItemMediaPlaceBinding;
import com.arizonagames.feature.minigames.media.databinding.MediaVictoryPopupBinding;
import com.arizonagames.feature.minigames.media.model.MediaAssets;
import com.arizonagames.feature.minigames.media.model.MediaPodiumPlace;
import com.arizonagames.feature.minigames.media.model.MediaResult;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\f\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u000eJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/arizonagames/feature/minigames/media/ui/MediaVictoryPopup;", "", "binding", "Lcom/arizonagames/feature/minigames/media/databinding/MediaVictoryPopupBinding;", "onClose", "Lkotlin/Function0;", "", "<init>", "(Lcom/arizonagames/feature/minigames/media/databinding/MediaVictoryPopupBinding;Lkotlin/jvm/functions/Function0;)V", "inflater", "Landroid/view/LayoutInflater;", "kotlin.jvm.PlatformType", "render", "result", "Lcom/arizonagames/feature/minigames/media/model/MediaResult$Victory;", "formatMoney", "", "value", "", "media"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class MediaVictoryPopup {
    private final MediaVictoryPopupBinding binding;
    private final LayoutInflater inflater;

    public MediaVictoryPopup(MediaVictoryPopupBinding binding, final Function0<Unit> onClose) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        this.binding = binding;
        this.inflater = LayoutInflater.from(binding.getRoot().getContext());
        binding.victoryClose.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                Function0.this.invoke();
            }
        });
    }

    public MediaVictoryPopup(MediaVictoryPopupBinding mediaVictoryPopupBinding, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(mediaVictoryPopupBinding, (i & 2) != 0 ? new Function0() {
            @Override
            public final Object invoke() {
                Unit unit;
                unit = Unit.INSTANCE;
                return unit;
            }
        } : function0);
    }

    public final void render(MediaResult.Victory victory) {
        this.binding.getRoot().setVisibility(victory != null ? 0 : 8);
        if (victory == null) {
            return;
        }
        Context context = this.binding.getRoot().getContext();
        this.binding.victoryPlaces.removeAllViews();
        int i = 0;
        for (Object obj : victory.getPodium()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            MediaPodiumPlace mediaPodiumPlace = (MediaPodiumPlace) obj;
            ItemMediaPlaceBinding inflate = ItemMediaPlaceBinding.inflate(this.inflater, this.binding.victoryPlaces, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            Integer emblem = MediaAssets.INSTANCE.emblem(mediaPodiumPlace.getFactionId());
            if (emblem != null) {
                ImageView placeEmblem = inflate.placeEmblem;
                Intrinsics.checkNotNullExpressionValue(placeEmblem, "placeEmblem");
                placeEmblem.setImageResource(emblem.intValue());
            }
            inflate.placeTitle.setText(context.getString(R.string.media_place, Integer.valueOf(i2)));
            inflate.placeTitle.setTextColor(context.getColor(MediaAssets.INSTANCE.placeColor(i2)));
            inflate.placeName.setText(mediaPodiumPlace.getFactionName());
            this.binding.victoryPlaces.addView(inflate.getRoot());
            i = i2;
        }
        this.binding.victoryFoundPairsCount.setText(String.valueOf(victory.getFoundPairs()));
        this.binding.victoryRewardYou.setText(formatMoney(victory.getReward()));
        this.binding.victoryRewardEdition.setText(formatMoney(victory.getFactionReward()));
        this.binding.victoryRewardRating.setText(context.getString(R.string.media_rating_reward, Integer.valueOf(victory.getRatingReward())));
    }

    private final String formatMoney(long j) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format(Locale.US, "%,d", Arrays.copyOf(new Object[]{Long.valueOf(j)}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return StringsKt.replace$default(format, (char) AbstractJsonLexerKt.COMMA, ' ', false, 4, (Object) null);
    }
}

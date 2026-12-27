package com.arizonagames.feature.minigames.media.ui;

import android.view.View;
import com.arizonagames.feature.minigames.media.R;
import com.arizonagames.feature.minigames.media.databinding.MediaDefeatPopupBinding;
import com.arizonagames.feature.minigames.media.model.MediaAssets;
import com.arizonagames.feature.minigames.media.model.MediaEditionId;
import com.arizonagames.feature.minigames.media.model.MediaResult;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/arizonagames/feature/minigames/media/ui/MediaDefeatPopup;", "", "binding", "Lcom/arizonagames/feature/minigames/media/databinding/MediaDefeatPopupBinding;", "onClose", "Lkotlin/Function0;", "", "<init>", "(Lcom/arizonagames/feature/minigames/media/databinding/MediaDefeatPopupBinding;Lkotlin/jvm/functions/Function0;)V", "render", "result", "Lcom/arizonagames/feature/minigames/media/model/MediaResult$Defeat;", "media"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class MediaDefeatPopup {
    private final MediaDefeatPopupBinding binding;

    public MediaDefeatPopup(MediaDefeatPopupBinding binding, final Function0<Unit> onClose) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        this.binding = binding;
        binding.defeatClose.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                Function0.this.invoke();
            }
        });
    }

    public MediaDefeatPopup(MediaDefeatPopupBinding mediaDefeatPopupBinding, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(mediaDefeatPopupBinding, (i & 2) != 0 ? new Function0() {
            @Override
            public final Object invoke() {
                Unit unit;
                unit = Unit.INSTANCE;
                return unit;
            }
        } : function0);
    }

    public final void render(MediaResult.Defeat defeat) {
        this.binding.getRoot().setVisibility(defeat != null ? 0 : 8);
        if (defeat == null) {
            return;
        }
        MediaEditionId winnerEditionId = defeat.getWinnerEditionId();
        this.binding.defeatEditionIcon.setVisibility(winnerEditionId == null ? 8 : 0);
        if (winnerEditionId != null) {
            this.binding.defeatEditionIcon.setImageResource(MediaAssets.INSTANCE.edition(winnerEditionId));
        }
        this.binding.defeatText.setText(this.binding.getRoot().getContext().getString(R.string.media_defeat_text, defeat.getWinnerName()));
    }
}

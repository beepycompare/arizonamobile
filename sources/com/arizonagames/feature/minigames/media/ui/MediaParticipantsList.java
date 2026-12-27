package com.arizonagames.feature.minigames.media.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.arizonagames.feature.minigames.media.R;
import com.arizonagames.feature.minigames.media.databinding.ItemMediaParticipantBinding;
import com.arizonagames.feature.minigames.media.model.MediaParticipant;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\rH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/arizonagames/feature/minigames/media/ui/MediaParticipantsList;", "", TtmlNode.RUBY_CONTAINER, "Landroid/widget/LinearLayout;", "<init>", "(Landroid/widget/LinearLayout;)V", "inflater", "Landroid/view/LayoutInflater;", "kotlin.jvm.PlatformType", "render", "", "participants", "", "Lcom/arizonagames/feature/minigames/media/model/MediaParticipant;", "createRow", "Landroid/view/View;", "participant", "Companion", "media"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class MediaParticipantsList {
    private static final Companion Companion = new Companion(null);
    @Deprecated
    public static final int MAX_ROWS = 8;
    private final LinearLayout container;
    private final LayoutInflater inflater;

    public MediaParticipantsList(LinearLayout container) {
        Intrinsics.checkNotNullParameter(container, "container");
        this.container = container;
        this.inflater = LayoutInflater.from(container.getContext());
    }

    public final void render(List<MediaParticipant> participants) {
        Intrinsics.checkNotNullParameter(participants, "participants");
        this.container.removeAllViews();
        for (MediaParticipant mediaParticipant : CollectionsKt.take(participants, 8)) {
            this.container.addView(createRow(mediaParticipant));
        }
    }

    private final View createRow(MediaParticipant mediaParticipant) {
        String name;
        ItemMediaParticipantBinding inflate = ItemMediaParticipantBinding.inflate(this.inflater, this.container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        Context context = inflate.getRoot().getContext();
        TextView textView = inflate.participantName;
        if (mediaParticipant.isMe()) {
            name = context.getString(R.string.media_you_suffix, mediaParticipant.getName());
        } else {
            name = mediaParticipant.getName();
        }
        textView.setText(name);
        inflate.participantId.setText(context.getString(R.string.media_player_id, Integer.valueOf(mediaParticipant.getPlayerId())));
        inflate.participantScore.setText(String.valueOf(mediaParticipant.getPairs()));
        inflate.participantScore.setTextColor(context.getColor(mediaParticipant.isLeader() ? R.color.media_accent : 17170443));
        int i = mediaParticipant.isMe() ? 0 : 8;
        inflate.participantMarker.setVisibility(i);
        inflate.participantHighlight.setVisibility(i);
        inflate.participantCrown.setVisibility(mediaParticipant.isLeader() ? 0 : 8);
        FrameLayout root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/arizonagames/feature/minigames/media/ui/MediaParticipantsList$Companion;", "", "<init>", "()V", "MAX_ROWS", "", "media"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

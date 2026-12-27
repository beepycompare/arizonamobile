package com.arizonagames.feature.minigames.media.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.arizonagames.feature.minigames.media.R;
import com.arizonagames.feature.minigames.media.databinding.ItemMediaEditionBinding;
import com.arizonagames.feature.minigames.media.databinding.MediaProgressBarBinding;
import com.arizonagames.feature.minigames.media.model.MediaAssets;
import com.arizonagames.feature.minigames.media.model.MediaEdition;
import com.arizonagames.feature.minigames.media.model.MediaEditionStage;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\rH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/arizonagames/feature/minigames/media/ui/MediaEditionsList;", "", TtmlNode.RUBY_CONTAINER, "Landroid/widget/LinearLayout;", "<init>", "(Landroid/widget/LinearLayout;)V", "inflater", "Landroid/view/LayoutInflater;", "kotlin.jvm.PlatformType", "render", "", "editions", "", "Lcom/arizonagames/feature/minigames/media/model/MediaEdition;", "createRow", "Landroid/view/View;", "edition", "media"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class MediaEditionsList {
    private final LinearLayout container;
    private final LayoutInflater inflater;

    public MediaEditionsList(LinearLayout container) {
        Intrinsics.checkNotNullParameter(container, "container");
        this.container = container;
        this.inflater = LayoutInflater.from(container.getContext());
    }

    public final void render(List<MediaEdition> editions) {
        Intrinsics.checkNotNullParameter(editions, "editions");
        this.container.removeAllViews();
        for (MediaEdition mediaEdition : editions) {
            this.container.addView(createRow(mediaEdition));
        }
    }

    private final View createRow(MediaEdition mediaEdition) {
        String string;
        int i;
        ItemMediaEditionBinding inflate = ItemMediaEditionBinding.inflate(this.inflater, this.container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        Context context = inflate.getRoot().getContext();
        MediaEditionStage stage = mediaEdition.getStage();
        boolean z = stage instanceof MediaEditionStage.Layout;
        boolean z2 = z && ((MediaEditionStage.Layout) stage).isDanger();
        inflate.editionIcon.setImageResource(MediaAssets.INSTANCE.edition(mediaEdition.getEditionId()));
        inflate.editionName.setText(mediaEdition.getName());
        TextView textView = inflate.editionStatus;
        if (stage instanceof MediaEditionStage.Reports) {
            MediaEditionStage.Reports reports = (MediaEditionStage.Reports) stage;
            string = context.getString(R.string.media_status_reports, Integer.valueOf(reports.getCollected()), Integer.valueOf(reports.getTotal()));
        } else if (!z) {
            throw new NoWhenBranchMatchedException();
        } else {
            string = context.getString(R.string.media_status_layout, Integer.valueOf(((MediaEditionStage.Layout) stage).getPercent()));
        }
        textView.setText(string);
        inflate.editionDanger.setVisibility(z2 ? 0 : 8);
        MediaProgressBarBinding editionProgress = inflate.editionProgress;
        Intrinsics.checkNotNullExpressionValue(editionProgress, "editionProgress");
        int percent = stage.getPercent();
        if (z2) {
            i = R.color.media_red;
        } else if (z) {
            i = R.color.media_accent;
        } else {
            i = R.color.media_fill_gray;
        }
        MediaProgressBarKt.setProgress(editionProgress, percent, i);
        FrameLayout root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }
}

package ru.mrlargha.commonui.elements.tuningAuto.presentation.gradient;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import ru.mrlargha.commonui.R;
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lru/mrlargha/commonui/elements/tuningAuto/presentation/gradient/TuningGradientScrollbarDecoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "barWidth", "", "minThumbHeight", "trackPaint", "Landroid/graphics/Paint;", "thumbPaint", "onDrawOver", "", "canvas", "Landroid/graphics/Canvas;", "parent", "Landroidx/recyclerview/widget/RecyclerView;", RemoteConfigConstants.ResponseFieldKey.STATE, "Landroidx/recyclerview/widget/RecyclerView$State;", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class TuningGradientScrollbarDecoration extends RecyclerView.ItemDecoration {
    private final float barWidth;
    private final float minThumbHeight;
    private final Paint thumbPaint;
    private final Paint trackPaint;

    public TuningGradientScrollbarDecoration(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.barWidth = (context.getResources().getDimension(R.dimen._10sdp) * 5.0f) / 36.0f;
        this.minThumbHeight = context.getResources().getDimension(R.dimen._6sdp);
        Paint paint = new Paint();
        paint.setColor(context.getColor(R.color.tuning_gradient_white_25));
        this.trackPaint = paint;
        Paint paint2 = new Paint();
        paint2.setColor(-1);
        this.thumbPaint = paint2;
    }

    @Override
    public void onDrawOver(Canvas canvas, RecyclerView parent, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        int computeVerticalScrollRange = parent.computeVerticalScrollRange();
        int computeVerticalScrollExtent = parent.computeVerticalScrollExtent();
        if (computeVerticalScrollExtent <= 0 || computeVerticalScrollRange <= computeVerticalScrollExtent) {
            return;
        }
        float width = parent.getWidth();
        float f = width - this.barWidth;
        float paddingTop = parent.getPaddingTop();
        float height = (parent.getHeight() - parent.getPaddingTop()) - parent.getPaddingBottom();
        canvas.drawRect(f, paddingTop, width, paddingTop + height, this.trackPaint);
        float coerceIn = RangesKt.coerceIn((computeVerticalScrollExtent * height) / computeVerticalScrollRange, this.minThumbHeight, height);
        float coerceIn2 = paddingTop + ((height - coerceIn) * RangesKt.coerceIn(parent.computeVerticalScrollOffset() / (computeVerticalScrollRange - computeVerticalScrollExtent), 0.0f, 1.0f));
        canvas.drawRect(f, coerceIn2, width, coerceIn2 + coerceIn, this.thumbPaint);
    }
}

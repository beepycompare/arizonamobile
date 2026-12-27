package com.arizonagames.feature.arizona.bank.ui;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/arizonagames/feature/arizona/bank/ui/BankEdgeFadeDecoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "fadeLength", "", "<init>", "(F)V", "paint", "Landroid/graphics/Paint;", "onDrawOver", "", "canvas", "Landroid/graphics/Canvas;", "parent", "Landroidx/recyclerview/widget/RecyclerView;", RemoteConfigConstants.ResponseFieldKey.STATE, "Landroidx/recyclerview/widget/RecyclerView$State;", "bank"}, k = 1, mv = {2, 4, 0}, xi = 48)
final class BankEdgeFadeDecoration extends RecyclerView.ItemDecoration {
    private final float fadeLength;
    private final Paint paint;

    public BankEdgeFadeDecoration(float f) {
        this.fadeLength = f;
        Paint paint = new Paint();
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.paint = paint;
    }

    @Override
    public void onDrawOver(Canvas canvas, RecyclerView parent, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        float width = parent.getWidth();
        float height = parent.getHeight();
        if (height <= this.fadeLength * 2.0f) {
            return;
        }
        if (parent.canScrollVertically(-1)) {
            this.paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, this.fadeLength, -16777216, 0, Shader.TileMode.CLAMP));
            canvas.drawRect(0.0f, 0.0f, width, this.fadeLength, this.paint);
        }
        if (parent.canScrollVertically(1)) {
            this.paint.setShader(new LinearGradient(0.0f, height - this.fadeLength, 0.0f, height, 0, -16777216, Shader.TileMode.CLAMP));
            canvas.drawRect(0.0f, height - this.fadeLength, width, height, this.paint);
        }
    }
}

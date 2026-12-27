package androidx.compose.ui.graphics.drawscope;

import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.InlineClassHelperKt;
import androidx.compose.ui.graphics.Path;
import kotlin.Metadata;
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0002¨\u0006\u0003"}, d2 = {"asDrawTransform", "Landroidx/compose/ui/graphics/drawscope/DrawTransform;", "Landroidx/compose/ui/graphics/drawscope/DrawContext;", "ui-graphics"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CanvasDrawScopeKt {
    public static final DrawTransform asDrawTransform(final DrawContext drawContext) {
        return new DrawTransform() {
            @Override
            public long mo5848getSizeNHjbRc() {
                return DrawContext.this.mo5843getSizeNHjbRc();
            }

            @Override
            public long mo5847getCenterF1C5BW0() {
                return SizeKt.m5182getCenteruvyYCjk(mo5848getSizeNHjbRc());
            }

            @Override
            public void inset(float f, float f2, float f3, float f4) {
                Canvas canvas = DrawContext.this.getCanvas();
                DrawContext drawContext2 = DrawContext.this;
                long m5163constructorimpl = Size.m5163constructorimpl((Float.floatToRawIntBits(Float.intBitsToFloat((int) (mo5848getSizeNHjbRc() >> 32)) - (f3 + f)) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (mo5848getSizeNHjbRc() & 4294967295L)) - (f4 + f2)) & 4294967295L));
                if (!(Float.intBitsToFloat((int) (m5163constructorimpl >> 32)) >= 0.0f && Float.intBitsToFloat((int) (m5163constructorimpl & 4294967295L)) >= 0.0f)) {
                    InlineClassHelperKt.throwIllegalArgumentException("Width and height must be greater than or equal to zero");
                }
                drawContext2.mo5844setSizeuvyYCjk(m5163constructorimpl);
                canvas.translate(f, f2);
            }

            @Override
            public void mo5846clipRectN_I0leg(float f, float f2, float f3, float f4, int i) {
                DrawContext.this.getCanvas().mo5198clipRectN_I0leg(f, f2, f3, f4, i);
            }

            @Override
            public void mo5845clipPathmtrdDE(Path path, int i) {
                DrawContext.this.getCanvas().mo5197clipPathmtrdDE(path, i);
            }

            @Override
            public void translate(float f, float f2) {
                DrawContext.this.getCanvas().translate(f, f2);
            }

            @Override
            public void mo5849rotateUv8p0NA(float f, long j) {
                Canvas canvas = DrawContext.this.getCanvas();
                int i = (int) (j >> 32);
                int i2 = (int) (j & 4294967295L);
                canvas.translate(Float.intBitsToFloat(i), Float.intBitsToFloat(i2));
                canvas.rotate(f);
                canvas.translate(-Float.intBitsToFloat(i), -Float.intBitsToFloat(i2));
            }

            @Override
            public void mo5850scale0AR0LA0(float f, float f2, long j) {
                Canvas canvas = DrawContext.this.getCanvas();
                int i = (int) (j >> 32);
                int i2 = (int) (j & 4294967295L);
                canvas.translate(Float.intBitsToFloat(i), Float.intBitsToFloat(i2));
                canvas.scale(f, f2);
                canvas.translate(-Float.intBitsToFloat(i), -Float.intBitsToFloat(i2));
            }

            @Override
            public void mo5851transform58bKbWc(float[] fArr) {
                DrawContext.this.getCanvas().mo5199concat58bKbWc(fArr);
            }
        };
    }
}

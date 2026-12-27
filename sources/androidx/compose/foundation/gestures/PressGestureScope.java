package androidx.compose.foundation.gestures;

import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DpRect;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/PressGestureScope;", "Landroidx/compose/ui/unit/Density;", "awaitRelease", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tryAwaitRelease", "", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface PressGestureScope extends Density {
    Object awaitRelease(Continuation<? super Unit> continuation);

    Object tryAwaitRelease(Continuation<? super Boolean> continuation);

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static int m576roundToPxR2X_6o(PressGestureScope pressGestureScope, long j) {
            return PressGestureScope.super.mo427roundToPxR2X_6o(j);
        }

        @Deprecated
        public static int m577roundToPx0680j_4(PressGestureScope pressGestureScope, float f) {
            return PressGestureScope.super.mo428roundToPx0680j_4(f);
        }

        @Deprecated
        public static float m578toDpGaN1DYA(PressGestureScope pressGestureScope, long j) {
            return PressGestureScope.super.mo429toDpGaN1DYA(j);
        }

        @Deprecated
        public static float m579toDpu2uoSUM(PressGestureScope pressGestureScope, float f) {
            return PressGestureScope.super.mo430toDpu2uoSUM(f);
        }

        @Deprecated
        public static float m580toDpu2uoSUM(PressGestureScope pressGestureScope, int i) {
            return PressGestureScope.super.mo431toDpu2uoSUM(i);
        }

        @Deprecated
        public static long m581toDpSizekrfVVM(PressGestureScope pressGestureScope, long j) {
            return PressGestureScope.super.mo432toDpSizekrfVVM(j);
        }

        @Deprecated
        public static float m582toPxR2X_6o(PressGestureScope pressGestureScope, long j) {
            return PressGestureScope.super.mo433toPxR2X_6o(j);
        }

        @Deprecated
        public static float m583toPx0680j_4(PressGestureScope pressGestureScope, float f) {
            return PressGestureScope.super.mo434toPx0680j_4(f);
        }

        @Deprecated
        public static Rect toRect(PressGestureScope pressGestureScope, DpRect dpRect) {
            return PressGestureScope.super.toRect(dpRect);
        }

        @Deprecated
        public static long m584toSizeXkaWNTQ(PressGestureScope pressGestureScope, long j) {
            return PressGestureScope.super.mo435toSizeXkaWNTQ(j);
        }

        @Deprecated
        public static long m585toSp0xMU5do(PressGestureScope pressGestureScope, float f) {
            return PressGestureScope.super.mo436toSp0xMU5do(f);
        }

        @Deprecated
        public static long m586toSpkPz2Gy4(PressGestureScope pressGestureScope, float f) {
            return PressGestureScope.super.mo437toSpkPz2Gy4(f);
        }

        @Deprecated
        public static long m587toSpkPz2Gy4(PressGestureScope pressGestureScope, int i) {
            return PressGestureScope.super.mo438toSpkPz2Gy4(i);
        }
    }
}

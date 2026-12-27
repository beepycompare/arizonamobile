package com.arizonagames.feature.minigames.firematch;

import kotlin.Metadata;
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005J\u001e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005J&\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/arizonagames/feature/minigames/firematch/FireMatchSwipe;", "", "<init>", "()V", "CELL_FRACTION", "", "cellAt", "", "boardX", "boardY", "step", "isTap", "", "dx", "dy", "threshold", "neighbor", "cell", "fire-match"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class FireMatchSwipe {
    public static final float CELL_FRACTION = 0.3f;
    public static final FireMatchSwipe INSTANCE = new FireMatchSwipe();

    public final int cellAt(float f, float f2, float f3) {
        if (f3 > 0.0f && f >= 0.0f && f2 >= 0.0f) {
            int i = (int) (f / f3);
            int i2 = (int) (f2 / f3);
            if (i2 >= 0 && i2 < 8 && i >= 0 && i < 8) {
                return (i2 * 8) + i;
            }
        }
        return -1;
    }

    private FireMatchSwipe() {
    }

    public final boolean isTap(float f, float f2, float f3) {
        return Math.max(Math.abs(f), Math.abs(f2)) < f3;
    }

    public final int neighbor(int i, float f, float f2, float f3) {
        if (i >= 0 && i < 64 && !isTap(f, f2, f3)) {
            int i2 = i / 8;
            int i3 = i % 8;
            boolean z = Math.abs(f) >= Math.abs(f2);
            if (!z) {
                i2 += f2 > 0.0f ? 1 : -1;
            }
            if (z) {
                i3 += f <= 0.0f ? -1 : 1;
            }
            if (i2 >= 0 && i2 < 8 && i3 >= 0 && i3 < 8) {
                return (i2 * 8) + i3;
            }
        }
        return -1;
    }
}

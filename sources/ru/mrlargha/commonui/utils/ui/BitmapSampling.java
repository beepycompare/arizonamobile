package ru.mrlargha.commonui.utils.ui;

import kotlin.Metadata;
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\t\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005J\u001e\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lru/mrlargha/commonui/utils/ui/BitmapSampling;", "", "<init>", "()V", "ALLOWED_UPSCALE", "", "sampleSize", "", "sourceWidth", "sourceHeight", "shownWidth", "shownHeight", "intrinsicSize", "sourceSize", "sourceDensity", "targetDensity", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class BitmapSampling {
    private static final float ALLOWED_UPSCALE = 1.1f;
    public static final BitmapSampling INSTANCE = new BitmapSampling();

    public final int intrinsicSize(int i, int i2, int i3) {
        return (i <= 0 || i2 <= 0 || i3 <= 0) ? i : (int) ((i * (i3 / i2)) + 0.5f);
    }

    private BitmapSampling() {
    }

    public final int sampleSize(int i, int i2, float f, float f2) {
        int i3 = 1;
        if (i > 0 && i2 > 0 && f > 0.0f && f2 > 0.0f) {
            while (true) {
                int i4 = i3 * 2;
                if ((i / i4) * ALLOWED_UPSCALE < f || (i2 / i4) * ALLOWED_UPSCALE < f2) {
                    break;
                }
                i3 = i4;
            }
        }
        return i3;
    }
}

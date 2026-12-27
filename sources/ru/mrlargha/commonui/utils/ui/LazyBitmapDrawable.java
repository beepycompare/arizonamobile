package ru.mrlargha.commonui.utils.ui;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewParent;
import android.widget.ImageView;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.xmlpull.v1.XmlPullParser;
import ru.mrlargha.commonui.elements.hud.presentation.view.RodinaTrainSpeedGaugeView;
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 =2\u00020\u0001:\u0001=B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u001f\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\b\u0001\u0010\u0006\u001a\u00020\u0007:\u0002\b\b¢\u0006\u0004\b\u0002\u0010\tJ.\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\f\u0010#\u001a\b\u0018\u00010$R\u00020\u0005H\u0016J\u001e\u0010%\u001a\u00020\u001d2\u0006\u0010\u0004\u001a\u00020\u00052\f\b\u0001\u0010\u0006\u001a\u00020\u0007:\u0002\b\bH\u0002J\b\u0010&\u001a\u00020\u0007H\u0016J\b\u0010'\u001a\u00020\u0007H\u0016J\u0010\u0010(\u001a\u00020\u001d2\u0006\u0010)\u001a\u00020*H\u0016J\n\u0010+\u001a\u0004\u0018\u00010\u0012H\u0002J\b\u0010,\u001a\u00020\u0007H\u0002J\u0018\u0010-\u001a\u00020\u00152\u0006\u0010.\u001a\u00020\u00152\u0006\u0010/\u001a\u00020\u0015H\u0016J\b\u00100\u001a\u00020\u001dH\u0002J\b\u00101\u001a\u00020\u001dH\u0002J\u0010\u00102\u001a\u00020\u001d2\u0006\u00103\u001a\u00020\u0007H\u0016J\b\u00104\u001a\u00020\u0007H\u0016J\u0012\u00105\u001a\u00020\u001d2\b\u00106\u001a\u0004\u0018\u000107H\u0016J\n\u00108\u001a\u0004\u0018\u000107H\u0016J\u0016\u00109\u001a\u00020\u0007H\u0017b\f\b:\u0012\b\b;\u0012\u0004\b\b(<R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R%\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00078\u0000@BX\u0081\u000e\u0092\u0002\u0002\b\b¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\u00020\u00078@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\fR\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006>"}, d2 = {"Lru/mrlargha/commonui/utils/ui/LazyBitmapDrawable;", "Landroid/graphics/drawable/Drawable;", "<init>", "()V", "resources", "Landroid/content/res/Resources;", "resId", "", "Landroidx/annotation/DrawableRes;", "(Landroid/content/res/Resources;I)V", "value", "getResId$CommonUI", "()I", "sourceWidth", "sourceHeight", "intrinsicW", "intrinsicH", "bitmap", "Landroid/graphics/Bitmap;", "bitmapSample", "isBroken", "", "loadedBytes", "getLoadedBytes$CommonUI", "paint", "Landroid/graphics/Paint;", "releaseTask", "Ljava/lang/Runnable;", "inflate", "", "r", "parser", "Lorg/xmlpull/v1/XmlPullParser;", "attrs", "Landroid/util/AttributeSet;", "theme", "Landroid/content/res/Resources$Theme;", "setSource", "getIntrinsicWidth", "getIntrinsicHeight", "draw", "canvas", "Landroid/graphics/Canvas;", "obtainBitmap", "requiredSample", "setVisible", "visible", "restart", "scheduleRelease", "releaseIfHidden", "setAlpha", "alpha", "getAlpha", "setColorFilter", "colorFilter", "Landroid/graphics/ColorFilter;", "getColorFilter", "getOpacity", "Lkotlin/Deprecated;", "message", "Deprecated in Java", "Companion", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class LazyBitmapDrawable extends Drawable {
    private static final long RELEASE_DELAY_MS = 5000;
    private static final String TAG = "LazyBitmapDrawable";
    private static final Set<LazyBitmapDrawable> hiddenDrawables;
    private Bitmap bitmap;
    private int bitmapSample;
    private int intrinsicH;
    private int intrinsicW;
    private boolean isBroken;
    private final Paint paint;
    private final Runnable releaseTask;
    private int resId;
    private Resources resources;
    private int sourceHeight;
    private int sourceWidth;
    public static final Companion Companion = new Companion(null);
    private static final int[] SOURCE_ATTRS = {16843033};
    private static final Handler mainHandler = new Handler(Looper.getMainLooper());

    @Override
    @Deprecated(message = "Deprecated in Java")
    public int getOpacity() {
        return -3;
    }

    public LazyBitmapDrawable() {
        this.intrinsicW = -1;
        this.intrinsicH = -1;
        this.bitmapSample = 1;
        this.paint = new Paint(6);
        this.releaseTask = new Runnable() {
            @Override
            public final void run() {
                LazyBitmapDrawable.this.releaseIfHidden();
            }
        };
    }

    public final int getResId$CommonUI() {
        return this.resId;
    }

    public final int getLoadedBytes$CommonUI() {
        Bitmap bitmap = this.bitmap;
        if (bitmap != null) {
            return bitmap.getAllocationByteCount();
        }
        return 0;
    }

    public LazyBitmapDrawable(Resources resources, int i) {
        this();
        Intrinsics.checkNotNullParameter(resources, "resources");
        setSource(resources, i);
    }

    @Override
    public void inflate(Resources r, XmlPullParser parser, AttributeSet attrs, Resources.Theme theme) {
        TypedArray obtainAttributes;
        Intrinsics.checkNotNullParameter(r, "r");
        Intrinsics.checkNotNullParameter(parser, "parser");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        super.inflate(r, parser, attrs, theme);
        if (theme == null || (obtainAttributes = theme.obtainStyledAttributes(attrs, SOURCE_ATTRS, 0, 0)) == null) {
            obtainAttributes = r.obtainAttributes(attrs, SOURCE_ATTRS);
            Intrinsics.checkNotNullExpressionValue(obtainAttributes, "obtainAttributes(...)");
        }
        try {
            int resourceId = obtainAttributes.getResourceId(0, 0);
            if (resourceId == 0) {
                throw new IllegalArgumentException((parser.getPositionDescription() + ": android:src is required").toString());
            }
            setSource(r, resourceId);
        } finally {
            obtainAttributes.recycle();
        }
    }

    private final void setSource(Resources resources, int i) {
        this.resources = resources;
        this.resId = i;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        int i2 = 0;
        options.inScaled = false;
        BitmapFactory.decodeResource(resources, i, options);
        this.sourceWidth = options.outWidth;
        this.sourceHeight = options.outHeight;
        TypedValue typedValue = new TypedValue();
        resources.getValue(i, typedValue, true);
        int i3 = typedValue.density;
        if (i3 == 0) {
            i2 = RodinaTrainSpeedGaugeView.MAX_SPEED_KMH;
        } else if (i3 != 65535) {
            i2 = typedValue.density;
        }
        int i4 = resources.getDisplayMetrics().densityDpi;
        this.intrinsicW = BitmapSampling.INSTANCE.intrinsicSize(this.sourceWidth, i2, i4);
        this.intrinsicH = BitmapSampling.INSTANCE.intrinsicSize(this.sourceHeight, i2, i4);
    }

    @Override
    public int getIntrinsicWidth() {
        return this.intrinsicW;
    }

    @Override
    public int getIntrinsicHeight() {
        return this.intrinsicH;
    }

    @Override
    public void draw(Canvas canvas) {
        Bitmap obtainBitmap;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (getBounds().isEmpty() || (obtainBitmap = obtainBitmap()) == null) {
            return;
        }
        canvas.drawBitmap(obtainBitmap, (Rect) null, getBounds(), this.paint);
        if (isVisible()) {
            return;
        }
        scheduleRelease();
    }

    private final Bitmap obtainBitmap() {
        int requiredSample = requiredSample();
        Bitmap bitmap = this.bitmap;
        if ((bitmap == null || requiredSample < this.bitmapSample) && !this.isBroken) {
            Resources resources = this.resources;
            if (resources == null) {
                return null;
            }
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inSampleSize = requiredSample;
            options.inScaled = false;
            try {
                Bitmap decodeResource = BitmapFactory.decodeResource(resources, this.resId, options);
                if (decodeResource == null) {
                    this.isBroken = true;
                    Log.w(TAG, "Unable to decode resource 0x" + Integer.toHexString(this.resId));
                    return null;
                }
                this.bitmap = decodeResource;
                this.bitmapSample = requiredSample;
                return decodeResource;
            } catch (OutOfMemoryError e) {
                Log.w(TAG, "Not enough memory for resource 0x" + Integer.toHexString(this.resId), e);
                return this.bitmap;
            }
        }
        return bitmap;
    }

    private final int requiredSample() {
        float width = getBounds().width();
        float height = getBounds().height();
        Drawable.Callback callback = getCallback();
        View view = callback instanceof View ? (View) callback : null;
        if (view instanceof ImageView) {
            ImageView imageView = (ImageView) view;
            if (imageView.getDrawable() == this) {
                float[] fArr = new float[9];
                imageView.getImageMatrix().getValues(fArr);
                width *= Math.abs(fArr[0]);
                height *= Math.abs(fArr[4]);
            }
        }
        float f = 1.0f;
        float f2 = 1.0f;
        while (view != null) {
            f *= Math.abs(view.getScaleX());
            f2 *= Math.abs(view.getScaleY());
            ViewParent parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        return BitmapSampling.INSTANCE.sampleSize(this.sourceWidth, this.sourceHeight, width * Math.max(1.0f, f), height * Math.max(1.0f, f2));
    }

    @Override
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        if (z) {
            mainHandler.removeCallbacks(this.releaseTask);
            hiddenDrawables.remove(this);
            return visible;
        }
        scheduleRelease();
        return visible;
    }

    private final void scheduleRelease() {
        if (this.bitmap == null) {
            return;
        }
        hiddenDrawables.add(this);
        Handler handler = mainHandler;
        handler.removeCallbacks(this.releaseTask);
        handler.postDelayed(this.releaseTask, 5000L);
    }

    public final void releaseIfHidden() {
        mainHandler.removeCallbacks(this.releaseTask);
        hiddenDrawables.remove(this);
        if (isVisible()) {
            return;
        }
        this.bitmap = null;
    }

    @Override
    public void setAlpha(int i) {
        if (this.paint.getAlpha() == i) {
            return;
        }
        this.paint.setAlpha(i);
        invalidateSelf();
    }

    @Override
    public int getAlpha() {
        return this.paint.getAlpha();
    }

    @Override
    public void setColorFilter(ColorFilter colorFilter) {
        this.paint.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override
    public ColorFilter getColorFilter() {
        return this.paint.getColorFilter();
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u000f\u001a\u00020\u0010H\u0007b\u0002\b\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lru/mrlargha/commonui/utils/ui/LazyBitmapDrawable$Companion;", "", "<init>", "()V", "TAG", "", "RELEASE_DELAY_MS", "", "SOURCE_ATTRS", "", "mainHandler", "Landroid/os/Handler;", "hiddenDrawables", "", "Lru/mrlargha/commonui/utils/ui/LazyBitmapDrawable;", "releaseHidden", "", "Landroidx/annotation/MainThread;", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void releaseHidden() {
            for (LazyBitmapDrawable lazyBitmapDrawable : CollectionsKt.toList(LazyBitmapDrawable.hiddenDrawables)) {
                lazyBitmapDrawable.releaseIfHidden();
            }
        }
    }

    static {
        Set<LazyBitmapDrawable> newSetFromMap = Collections.newSetFromMap(new WeakHashMap());
        Intrinsics.checkNotNullExpressionValue(newSetFromMap, "newSetFromMap(...)");
        hiddenDrawables = newSetFromMap;
    }
}

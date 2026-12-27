package com.arizonagames.feature.minigames.ashinspection.ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.view.animation.DecelerateInterpolator;
import androidx.compose.runtime.ComposerKt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.content.res.ResourcesCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.arizona.launcher.UpdateActivity;
import com.arizonagames.feature.minigames.ashinspection.AshPlacedFinding;
import com.arizonagames.feature.minigames.ashinspection.model.AshFinding;
import com.arizonagames.feature.minigames.ashinspection.model.AshScene;
import com.arizonagames.feature.minigames.ashinspection.model.AshSpot;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.random.RandomKt;
import kotlin.ranges.RangesKt;
import ru.mrlargha.commonui.R;
@Metadata(d1 = {"\u0000Î\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0000\u0018\u0000 \u008c\u00012\u00020\u0001:\f\u0087\u0001\u0088\u0001\u0089\u0001\u008a\u0001\u008b\u0001\u008c\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u001a\u0002\b\b¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010O\u001a\u00020P2\u0006\u0010Q\u001a\u00020R2\f\u0010S\u001a\b\u0012\u0004\u0012\u00020T0\u001bJ\u000e\u0010U\u001a\u00020P2\u0006\u0010V\u001a\u00020BJ\u000e\u0010W\u001a\u00020\u00102\u0006\u0010X\u001a\u00020JJ\u000e\u0010Y\u001a\u00020P2\u0006\u0010X\u001a\u00020JJ\u0016\u0010Z\u001a\u00020P2\u0006\u0010[\u001a\u00020+2\u0006\u0010\\\u001a\u00020+J\u0010\u0010]\u001a\u0004\u0018\u00010-2\u0006\u0010X\u001a\u00020JJ\u000e\u0010^\u001a\u00020+2\u0006\u0010X\u001a\u00020JJ\u0006\u0010E\u001a\u00020PJ\u0018\u0010_\u001a\u00020P2\u0006\u0010`\u001a\u00020\u00162\b\b\u0002\u0010a\u001a\u00020\u0010J\u0006\u0010b\u001a\u00020PJ(\u0010c\u001a\u00020P2\u0006\u0010d\u001a\u00020J2\u0006\u0010e\u001a\u00020J2\u0006\u0010f\u001a\u00020J2\u0006\u0010g\u001a\u00020JH\u0014J\b\u0010h\u001a\u00020PH\u0014J\b\u0010i\u001a\u00020PH\u0002J\u0010\u0010j\u001a\u00020P2\u0006\u0010k\u001a\u00020lH\u0014J \u0010m\u001a\u00020P2\u0006\u0010k\u001a\u00020l2\u0006\u0010n\u001a\u00020\u001c2\u0006\u0010o\u001a\u00020JH\u0002J \u0010p\u001a\u00020P2\u0006\u0010k\u001a\u00020l2\u0006\u0010q\u001a\u00020+2\u0006\u0010o\u001a\u00020JH\u0002J0\u0010r\u001a\u00020P2\u0006\u0010k\u001a\u00020l2\u0006\u0010s\u001a\u00020<2\u0006\u0010q\u001a\u00020+2\u0006\u0010t\u001a\u00020+2\u0006\u0010u\u001a\u00020+H\u0002J \u0010v\u001a\u00020P2\u0006\u0010k\u001a\u00020l2\u0006\u0010w\u001a\u00020<2\u0006\u0010x\u001a\u00020+H\u0002J\u0018\u0010y\u001a\u00020P2\u0006\u0010k\u001a\u00020l2\u0006\u0010w\u001a\u00020<H\u0002J\u0010\u0010z\u001a\u00020\u00102\u0006\u0010w\u001a\u00020<H\u0002J\b\u0010{\u001a\u00020PH\u0002J\u0010\u0010|\u001a\u00020\u00102\u0006\u0010}\u001a\u00020~H\u0016J\u0018\u0010\u007f\u001a\u00020P2\u0006\u0010[\u001a\u00020+2\u0006\u0010\\\u001a\u00020+H\u0002J\u0019\u0010\u0080\u0001\u001a\u00020P2\u0006\u0010[\u001a\u00020+2\u0006\u0010\\\u001a\u00020+H\u0002J\u0014\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u00182\u0007\u0010\u0082\u0001\u001a\u00020JH\u0002J\u0012\u0010\u0083\u0001\u001a\u00020\u00182\u0007\u0010\u0084\u0001\u001a\u00020\u0018H\u0002J\t\u0010\u0085\u0001\u001a\u00020PH\u0002R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020+X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020+X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00100\u001a\u0004\u0018\u000101X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00102\u001a\u0004\u0018\u000101X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00103\u001a\u0004\u0018\u000101X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u000206X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00107\u001a\b\u0012\u0004\u0012\u0002080\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020:X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020<X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010=\u001a\u0012\u0012\u0004\u0012\u00020?0>j\b\u0012\u0004\u0012\u00020?`@X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020BX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020+X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020+X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020+X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010F\u001a\u0004\u0018\u00010GX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010H\u001a\u0004\u0018\u00010GX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020JX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020+X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020+X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020+X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0086\u0001\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u008d\u0001"}, d2 = {"Lcom/arizonagames/feature/minigames/ashinspection/ui/AshSceneView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lkotlin/jvm/JvmOverloads;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/arizonagames/feature/minigames/ashinspection/ui/AshSceneView$Listener;", "getListener", "()Lcom/arizonagames/feature/minigames/ashinspection/ui/AshSceneView$Listener;", "setListener", "(Lcom/arizonagames/feature/minigames/ashinspection/ui/AshSceneView$Listener;)V", "inputEnabled", "", "getInputEnabled", "()Z", "setInputEnabled", "(Z)V", UpdateActivity.UPDATE_MODE, "Lcom/arizonagames/feature/minigames/ashinspection/ui/AshSceneView$Mode;", "sceneBitmap", "Landroid/graphics/Bitmap;", "blurBitmap", "traces", "", "Lcom/arizonagames/feature/minigames/ashinspection/ui/AshSceneView$TraceSprite;", "bitmapPaint", "Landroid/graphics/Paint;", "blurPaint", "overlayPaint", "warmPaint", "solidPaint", "particlePaint", "ringPaint", "labelPaint", "missTextPaint", "imageRect", "Landroid/graphics/RectF;", "fillRect", "designScale", "", "light", "Landroid/graphics/PointF;", "lightPlaced", "lightRadius", "overlayShader", "Landroid/graphics/RadialGradient;", "warmShader", "traceMaskShader", "traceMaskPaint", "shaderMatrix", "Landroid/graphics/Matrix;", "particles", "Lcom/arizonagames/feature/minigames/ashinspection/ui/AshSceneView$Particle;", "random", "Lkotlin/random/Random;", "lastFrameMs", "", "misses", "Ljava/util/ArrayList;", "Lcom/arizonagames/feature/minigames/ashinspection/ui/AshSceneView$MissEffect;", "Lkotlin/collections/ArrayList;", "missPenaltyText", "", "blurProgress", "blackout", "flash", "modeAnimator", "Landroid/animation/ValueAnimator;", "flashAnimator", "touchSlop", "", "minHitRadius", "downX", "downY", "dragged", "setScene", "", "scene", "Lcom/arizonagames/feature/minigames/ashinspection/model/AshScene;", "placed", "Lcom/arizonagames/feature/minigames/ashinspection/AshPlacedFinding;", "setMissPenaltyText", "text", "isFound", FirebaseAnalytics.Param.INDEX, "markFound", "showMiss", "x", "y", "traceCenter", "traceSize", "setMode", TypedValues.AttributesType.S_TARGET, "animate", "release", "onSizeChanged", "w", CmcdData.STREAMING_FORMAT_HLS, "oldw", "oldh", "onAttachedToWindow", "layoutScene", "onDraw", "canvas", "Landroid/graphics/Canvas;", "drawTrace", "trace", "alpha", "drawHiddenTraces", "flicker", "drawFlashlight", "dt", "overlayStrength", "lightStrength", "drawFoundMarkers", "now", "strength", "drawMisses", "needsFrames", "invalidateLoop", "onTouchEvent", "event", "Landroid/view/MotionEvent;", "moveLight", "handleTap", "decode", "res", "makeBlur", "src", "recycleBitmaps", "tmpRect", "Listener", "Mode", "TraceSprite", "MissEffect", "Particle", "Companion", "ash-inspection"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class AshSceneView extends View {
    @Deprecated
    public static final int BLUR_H = 36;
    @Deprecated
    public static final int BLUR_W = 64;
    @Deprecated
    public static final float DESIGN_H = 1080.0f;
    @Deprecated
    public static final float DESIGN_W = 1920.0f;
    @Deprecated
    public static final int FLASH_MAX_ALPHA = 150;
    @Deprecated
    public static final long FLASH_MS = 280;
    @Deprecated
    public static final float FOUND_APPEAR_MS = 300.0f;
    @Deprecated
    public static final float FOUND_TRACE_ALPHA = 0.85f;
    @Deprecated
    public static final float LABEL_TEXT = 30.0f;
    @Deprecated
    public static final float LIGHT_RADIUS = 150.0f;
    @Deprecated
    public static final float LIGHT_SOFT_START = 0.74f;
    @Deprecated
    public static final float MISS_RIPPLE_MS = 350.0f;
    @Deprecated
    public static final float MISS_TEXT = 56.0f;
    @Deprecated
    public static final float MISS_TEXT_MS = 600.0f;
    @Deprecated
    public static final long MODE_MS = 450;
    @Deprecated
    public static final int PARTICLE_COUNT = 24;
    @Deprecated
    public static final float PULSE_PERIOD_MS = 1200.0f;
    private final Paint bitmapPaint;
    private float blackout;
    private Bitmap blurBitmap;
    private final Paint blurPaint;
    private float blurProgress;
    private float designScale;
    private float downX;
    private float downY;
    private boolean dragged;
    private final RectF fillRect;
    private float flash;
    private ValueAnimator flashAnimator;
    private final RectF imageRect;
    private boolean inputEnabled;
    private final Paint labelPaint;
    private long lastFrameMs;
    private final PointF light;
    private boolean lightPlaced;
    private float lightRadius;
    private Listener listener;
    private final float minHitRadius;
    private String missPenaltyText;
    private final Paint missTextPaint;
    private final ArrayList<MissEffect> misses;
    private Mode mode;
    private ValueAnimator modeAnimator;
    private final Paint overlayPaint;
    private RadialGradient overlayShader;
    private final Paint particlePaint;
    private final List<Particle> particles;
    private final Random random;
    private final Paint ringPaint;
    private Bitmap sceneBitmap;
    private final Matrix shaderMatrix;
    private final Paint solidPaint;
    private final RectF tmpRect;
    private final int touchSlop;
    private final Paint traceMaskPaint;
    private RadialGradient traceMaskShader;
    private List<TraceSprite> traces;
    private final Paint warmPaint;
    private RadialGradient warmShader;
    private static final Companion Companion = new Companion(null);
    private static final int OVERLAY_DARK = Color.argb(227, 7, 8, 9);
    private static final int OVERLAY_CLEAR = Color.argb(0, 7, 8, 9);
    private static final int WARM_CENTER = Color.argb(46, 255, 214, 140);
    private static final int WARM_MID = Color.argb(26, 255, 200, 120);
    private static final int PARTICLE_COLOR = Color.rgb(222, 214, 200);
    private static final int STAGE2_SHADE = Color.argb((int) ComposerKt.providerMapsKey, 8, 10, 12);
    private static final int FLASH_COLOR = Color.rgb(255, 236, 200);
    private static final int COLOR_ORANGE = Color.rgb(255, 162, 44);
    private static final int COLOR_ERROR = Color.rgb(255, 99, 82);
    private static final DecelerateInterpolator DECEL = new DecelerateInterpolator();

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/arizonagames/feature/minigames/ashinspection/ui/AshSceneView$Listener;", "", "onTouchStart", "", "onTraceTap", FirebaseAnalytics.Param.INDEX, "", "onMissTap", "x", "", "y", "ash-inspection"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public interface Listener {
        void onMissTap(float f, float f2);

        void onTouchStart();

        void onTraceTap(int i);
    }

    public AshSceneView(Context context) {
        this(context, null, 2, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public AshSceneView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mode = Mode.SEARCH;
        this.traces = CollectionsKt.emptyList();
        this.bitmapPaint = new Paint(3);
        this.blurPaint = new Paint(2);
        this.overlayPaint = new Paint();
        this.warmPaint = new Paint();
        this.solidPaint = new Paint();
        this.particlePaint = new Paint(1);
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        this.ringPaint = paint;
        Paint paint2 = new Paint(1);
        paint2.setColor(-1);
        paint2.setTextAlign(Paint.Align.CENTER);
        paint2.setTypeface(ResourcesCompat.getFont(context, R.font.heading_now_65_medium));
        paint2.setShadowLayer(6.0f, 0.0f, 2.0f, -872415232);
        this.labelPaint = paint2;
        Paint paint3 = new Paint(1);
        paint3.setColor(COLOR_ERROR);
        paint3.setTextAlign(Paint.Align.CENTER);
        paint3.setTypeface(ResourcesCompat.getFont(context, R.font.heading_now_66_bold));
        paint3.setShadowLayer(4.0f, 0.0f, 2.0f, -1442840576);
        this.missTextPaint = paint3;
        this.imageRect = new RectF();
        this.fillRect = new RectF();
        this.designScale = 1.0f;
        this.light = new PointF();
        Paint paint4 = new Paint();
        paint4.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        this.traceMaskPaint = paint4;
        this.shaderMatrix = new Matrix();
        ArrayList arrayList = new ArrayList(24);
        for (int i = 0; i < 24; i++) {
            arrayList.add(new Particle());
        }
        this.particles = arrayList;
        this.random = RandomKt.Random(SystemClock.uptimeMillis());
        this.misses = new ArrayList<>();
        this.missPenaltyText = "";
        this.touchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        this.minHitRadius = getResources().getDisplayMetrics().density * 26.0f;
        this.tmpRect = new RectF();
    }

    public AshSceneView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/arizonagames/feature/minigames/ashinspection/ui/AshSceneView$Mode;", "", "<init>", "(Ljava/lang/String;I)V", "SEARCH", "BLURRED", "BLACKOUT", "ash-inspection"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Mode {
        private static final EnumEntries $ENTRIES;
        private static final Mode[] $VALUES;
        public static final Mode SEARCH = new Mode("SEARCH", 0);
        public static final Mode BLURRED = new Mode("BLURRED", 1);
        public static final Mode BLACKOUT = new Mode("BLACKOUT", 2);

        private static final Mode[] $values() {
            return new Mode[]{SEARCH, BLURRED, BLACKOUT};
        }

        public static EnumEntries<Mode> getEntries() {
            return $ENTRIES;
        }

        public static Mode valueOf(String str) {
            return (Mode) Enum.valueOf(Mode.class, str);
        }

        public static Mode[] values() {
            return (Mode[]) $VALUES.clone();
        }

        static {
            Mode[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private Mode(String str, int i) {
        }
    }

    public final Listener getListener() {
        return this.listener;
    }

    public final void setListener(Listener listener) {
        this.listener = listener;
    }

    public final boolean getInputEnabled() {
        return this.inputEnabled;
    }

    public final void setInputEnabled(boolean z) {
        this.inputEnabled = z;
    }

    public final void setScene(AshScene scene, List<AshPlacedFinding> placed) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(placed, "placed");
        recycleBitmaps();
        Bitmap decode = decode(scene.getBackground());
        this.sceneBitmap = decode;
        this.blurBitmap = decode != null ? makeBlur(decode) : null;
        List<AshPlacedFinding> list = placed;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (AshPlacedFinding ashPlacedFinding : list) {
            arrayList.add(new TraceSprite(ashPlacedFinding.getFinding(), scene.getSpots().get(ashPlacedFinding.getSpot()), decode(ashPlacedFinding.getFinding().getSceneIcon())));
        }
        this.traces = arrayList;
        this.misses.clear();
        this.mode = Mode.SEARCH;
        this.blurProgress = 0.0f;
        this.blackout = 0.0f;
        this.flash = 0.0f;
        this.lightPlaced = false;
        ValueAnimator valueAnimator = this.modeAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.flashAnimator;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        layoutScene();
        invalidateLoop();
    }

    public final void setMissPenaltyText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.missPenaltyText = text;
    }

    public final boolean isFound(int i) {
        TraceSprite traceSprite = (TraceSprite) CollectionsKt.getOrNull(this.traces, i);
        return traceSprite != null && traceSprite.getFoundAtMs() > 0;
    }

    public final void markFound(int i) {
        TraceSprite traceSprite = (TraceSprite) CollectionsKt.getOrNull(this.traces, i);
        if (traceSprite != null && traceSprite.getFoundAtMs() <= 0) {
            traceSprite.setFoundAtMs(SystemClock.uptimeMillis());
            invalidateLoop();
        }
    }

    public final void showMiss(float f, float f2) {
        this.misses.add(new MissEffect(f, f2, SystemClock.uptimeMillis()));
        invalidateLoop();
    }

    public final PointF traceCenter(int i) {
        TraceSprite traceSprite = (TraceSprite) CollectionsKt.getOrNull(this.traces, i);
        if (traceSprite != null) {
            return new PointF(traceSprite.getCx(), traceSprite.getCy());
        }
        return null;
    }

    public final float traceSize(int i) {
        TraceSprite traceSprite = (TraceSprite) CollectionsKt.getOrNull(this.traces, i);
        if (traceSprite != null) {
            return traceSprite.getSize();
        }
        return 0.0f;
    }

    public final void flash() {
        ValueAnimator valueAnimator = this.flashAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(280L);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                AshSceneView.flash$lambda$0$0(AshSceneView.this, valueAnimator2);
            }
        });
        ofFloat.start();
        this.flashAnimator = ofFloat;
    }

    public static final void flash$lambda$0$0(AshSceneView ashSceneView, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float floatValue = ((Float) animatedValue).floatValue();
        ashSceneView.flash = floatValue < 0.3f ? floatValue / 0.3f : 1.0f - ((floatValue - 0.3f) / 0.7f);
        ashSceneView.invalidate();
    }

    public static void setMode$default(AshSceneView ashSceneView, Mode mode, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        ashSceneView.setMode(mode, z);
    }

    public final void setMode(Mode target, boolean z) {
        Intrinsics.checkNotNullParameter(target, "target");
        if (this.mode == target) {
            return;
        }
        this.mode = target;
        ValueAnimator valueAnimator = this.modeAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        final float f = this.blurProgress;
        final float f2 = this.blackout;
        final float f3 = target == Mode.BLURRED ? 1.0f : 0.0f;
        final float f4 = target == Mode.BLACKOUT ? 1.0f : 0.0f;
        if (!z) {
            this.blurProgress = f3;
            this.blackout = f4;
            invalidateLoop();
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(450L);
        ofFloat.setInterpolator(new DecelerateInterpolator());
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                AshSceneView.setMode$lambda$0$0(AshSceneView.this, f, f3, f2, f4, valueAnimator2);
            }
        });
        ofFloat.start();
        this.modeAnimator = ofFloat;
        invalidateLoop();
    }

    public static final void setMode$lambda$0$0(AshSceneView ashSceneView, float f, float f2, float f3, float f4, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float floatValue = ((Float) animatedValue).floatValue();
        ashSceneView.blurProgress = f + ((f2 - f) * floatValue);
        ashSceneView.blackout = f3 + ((f4 - f3) * floatValue);
        ashSceneView.invalidate();
    }

    public final void release() {
        ValueAnimator valueAnimator = this.modeAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.flashAnimator;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        this.traces = CollectionsKt.emptyList();
        this.misses.clear();
        recycleBitmaps();
    }

    @Override
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        layoutScene();
    }

    @Override
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.lastFrameMs = 0L;
        invalidateLoop();
    }

    private final void layoutScene() {
        float width = getWidth();
        float height = getHeight();
        if (width <= 0.0f || height <= 0.0f) {
            return;
        }
        float f = width / 1920.0f;
        float f2 = height / 1080.0f;
        float min = Math.min(f, f2);
        this.designScale = min;
        float f3 = min * 1920.0f;
        float f4 = min * 1080.0f;
        this.imageRect.set((width - f3) / 2.0f, (height - f4) / 2.0f, (width + f3) / 2.0f, (height + f4) / 2.0f);
        float max = Math.max(f, f2);
        float f5 = 1920.0f * max;
        float f6 = max * 1080.0f;
        this.fillRect.set((width - f5) / 2.0f, (height - f6) / 2.0f, (width + f5) / 2.0f, (height + f6) / 2.0f);
        for (TraceSprite traceSprite : this.traces) {
            traceSprite.setCx(this.imageRect.left + (traceSprite.getSpot().getX() * f3));
            traceSprite.setCy(this.imageRect.top + (traceSprite.getSpot().getY() * f4));
            traceSprite.setSize(traceSprite.getSpot().getSize() * f4);
        }
        this.lightRadius = this.designScale * 150.0f;
        float f7 = this.lightRadius;
        int i = OVERLAY_CLEAR;
        this.overlayShader = new RadialGradient(0.0f, 0.0f, f7, new int[]{i, i, OVERLAY_DARK}, new float[]{0.0f, 0.74f, 1.0f}, Shader.TileMode.CLAMP);
        this.warmShader = new RadialGradient(0.0f, 0.0f, this.lightRadius, new int[]{WARM_CENTER, WARM_MID, 0}, new float[]{0.0f, 0.6f, 1.0f}, Shader.TileMode.CLAMP);
        this.traceMaskShader = new RadialGradient(0.0f, 0.0f, this.lightRadius, new int[]{-1, -1, 0}, new float[]{0.0f, 0.74f, 1.0f}, Shader.TileMode.CLAMP);
        this.labelPaint.setTextSize(this.designScale * 30.0f);
        this.missTextPaint.setTextSize(this.designScale * 56.0f);
        if (!this.lightPlaced) {
            this.light.set(this.imageRect.left + (this.imageRect.width() * 0.5f), this.imageRect.top + (this.imageRect.height() * 0.62f));
        }
        for (Particle particle : this.particles) {
            particle.respawn(this.random, true);
        }
    }

    @Override
    protected void onDraw(Canvas canvas) {
        Canvas canvas2;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Bitmap bitmap = this.sceneBitmap;
        if (bitmap == null) {
            canvas.drawColor(-16777216);
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        long j = this.lastFrameMs;
        long coerceIn = j == 0 ? 16L : RangesKt.coerceIn(uptimeMillis - j, 0L, 64L);
        this.lastFrameMs = uptimeMillis;
        float f = ((float) uptimeMillis) / 1000.0f;
        float sin = (((float) Math.sin(13.0f * f)) * 0.012f) + 1.0f + (((float) Math.sin((f * 29.0f) + 1.3f)) * 0.008f);
        this.shaderMatrix.setScale(sin, sin);
        this.shaderMatrix.postTranslate(this.light.x, this.light.y);
        Bitmap bitmap2 = this.blurBitmap;
        if (bitmap2 != null) {
            canvas.drawBitmap(bitmap2, (Rect) null, this.fillRect, this.blurPaint);
        }
        float f2 = this.blurProgress;
        if (f2 < 1.0f) {
            int i = (int) ((1.0f - f2) * 255.0f);
            this.bitmapPaint.setAlpha(i);
            canvas.drawBitmap(bitmap, (Rect) null, this.imageRect, this.bitmapPaint);
            drawHiddenTraces(canvas, sin, i);
            this.bitmapPaint.setAlpha(255);
            float f3 = this.blurProgress;
            drawFlashlight(canvas, coerceIn, sin, 1.0f - f3, (1.0f - f3) * (1.0f - this.blackout));
        }
        if (this.blurProgress > 0.0f) {
            Paint paint = this.solidPaint;
            int i2 = STAGE2_SHADE;
            paint.setColor(i2);
            this.solidPaint.setAlpha((int) (Color.alpha(i2) * this.blurProgress));
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.solidPaint);
        } else {
            canvas2 = canvas;
        }
        float f4 = this.blurProgress;
        if (f4 < 1.0f) {
            drawFoundMarkers(canvas2, uptimeMillis, 1.0f - Math.max(f4, this.blackout));
        }
        drawMisses(canvas2, uptimeMillis);
        if (this.blackout > 0.0f) {
            this.solidPaint.setColor(-16777216);
            this.solidPaint.setAlpha((int) (255.0f * this.blackout));
            canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.solidPaint);
        }
        if (this.flash > 0.0f) {
            this.solidPaint.setColor(FLASH_COLOR);
            this.solidPaint.setAlpha((int) (150.0f * this.flash));
            canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.solidPaint);
        }
        if (needsFrames(uptimeMillis)) {
            postInvalidateOnAnimation();
        }
    }

    private final void drawTrace(Canvas canvas, TraceSprite traceSprite, int i) {
        Bitmap bitmap = traceSprite.getBitmap();
        if (bitmap == null) {
            return;
        }
        float size = traceSprite.getSize() / 2.0f;
        this.tmpRect.set(traceSprite.getCx() - size, traceSprite.getCy() - size, traceSprite.getCx() + size, traceSprite.getCy() + size);
        this.bitmapPaint.setAlpha(i);
        canvas.drawBitmap(bitmap, (Rect) null, this.tmpRect, this.bitmapPaint);
    }

    private final void drawHiddenTraces(Canvas canvas, float f, int i) {
        List<TraceSprite> list = this.traces;
        if ((list instanceof Collection) && list.isEmpty()) {
            return;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((TraceSprite) it.next()).getFoundAtMs() == 0) {
                RadialGradient radialGradient = this.traceMaskShader;
                if (radialGradient == null) {
                    return;
                }
                float f2 = this.lightRadius * f;
                float f3 = this.light.x - f2;
                float f4 = this.light.y - f2;
                float f5 = this.light.x + f2;
                float f6 = this.light.y + f2;
                int saveLayer = canvas.saveLayer(f3, f4, f5, f6, null);
                for (TraceSprite traceSprite : this.traces) {
                    if (traceSprite.getFoundAtMs() == 0) {
                        drawTrace(canvas, traceSprite, i);
                    }
                }
                radialGradient.setLocalMatrix(this.shaderMatrix);
                this.traceMaskPaint.setShader(radialGradient);
                canvas.drawRect(f3, f4, f5, f6, this.traceMaskPaint);
                canvas.restoreToCount(saveLayer);
                return;
            }
        }
    }

    private final void drawFlashlight(Canvas canvas, long j, float f, float f2, float f3) {
        RadialGradient radialGradient = this.overlayShader;
        if (radialGradient == null) {
            return;
        }
        radialGradient.setLocalMatrix(this.shaderMatrix);
        this.overlayPaint.setShader(radialGradient);
        this.overlayPaint.setAlpha((int) (f2 * 255.0f));
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.overlayPaint);
        RadialGradient radialGradient2 = this.warmShader;
        if (radialGradient2 == null) {
            return;
        }
        radialGradient2.setLocalMatrix(this.shaderMatrix);
        this.warmPaint.setShader(radialGradient2);
        this.warmPaint.setAlpha((int) (255.0f * f3));
        float f4 = this.lightRadius * f;
        canvas.drawCircle(this.light.x, this.light.y, f4, this.warmPaint);
        if (this.mode != Mode.SEARCH) {
            f3 = 0.0f;
        }
        if (f3 <= 0.0f) {
            return;
        }
        float f5 = getResources().getDisplayMetrics().density;
        for (Particle particle : this.particles) {
            particle.step(j, this.random);
            float dx = this.light.x + (particle.getDx() * f4);
            float dy = this.light.y + (particle.getDy() * f4);
            float coerceIn = 1.0f - RangesKt.coerceIn((float) Math.hypot(particle.getDx(), particle.getDy()), 0.0f, 1.0f);
            this.particlePaint.setColor(PARTICLE_COLOR);
            this.particlePaint.setAlpha((int) (particle.getAlpha() * coerceIn * f3));
            canvas.drawCircle(dx, dy, particle.getSize() * f5, this.particlePaint);
        }
    }

    private final void drawFoundMarkers(Canvas canvas, long j, float f) {
        if (f <= 0.0f) {
            return;
        }
        for (TraceSprite traceSprite : this.traces) {
            if (traceSprite.getFoundAtMs() != 0) {
                float foundAtMs = (float) (j - traceSprite.getFoundAtMs());
                float coerceIn = RangesKt.coerceIn(foundAtMs / 300.0f, 0.0f, 1.0f);
                float interpolation = (DECEL.getInterpolation(coerceIn) * 0.4f) + 0.6f;
                float f2 = coerceIn * f;
                drawTrace(canvas, traceSprite, (int) (216.75f * f2));
                float size = traceSprite.getSize() * 0.47f * interpolation;
                float sin = (float) ((Math.sin(((foundAtMs / 1200.0f) * 2.0f) * 3.141592653589793d) + 1.0d) / 2.0d);
                float size2 = traceSprite.getSize() * ((0.06f * sin) + 0.64f) * interpolation;
                float max = Math.max(2.0f, this.designScale * 4.2f);
                this.ringPaint.setColor(COLOR_ORANGE);
                this.ringPaint.setStrokeWidth(4.0f * max);
                this.ringPaint.setAlpha((int) (60.0f * f2));
                canvas.drawCircle(traceSprite.getCx(), traceSprite.getCy(), size, this.ringPaint);
                this.ringPaint.setStrokeWidth(max);
                int i = (int) (255.0f * f2);
                this.ringPaint.setAlpha(i);
                canvas.drawCircle(traceSprite.getCx(), traceSprite.getCy(), size, this.ringPaint);
                this.ringPaint.setStrokeWidth(max * 0.5f);
                this.ringPaint.setAlpha((int) (128.0f * f2 * (1.0f - (sin * 0.5f))));
                canvas.drawCircle(traceSprite.getCx(), traceSprite.getCy(), size2, this.ringPaint);
                String string = getContext().getString(traceSprite.getFinding().getTitle());
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                this.labelPaint.setAlpha(i);
                canvas.drawText(string, traceSprite.getCx(), RangesKt.coerceAtMost(traceSprite.getCy() + (traceSprite.getSize() * 0.72f) + (this.labelPaint.getTextSize() * 0.9f), getHeight() - (this.labelPaint.getTextSize() * 0.4f)), this.labelPaint);
            }
        }
    }

    private final void drawMisses(Canvas canvas, long j) {
        if (this.misses.isEmpty()) {
            return;
        }
        Iterator<MissEffect> it = this.misses.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            MissEffect next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            MissEffect missEffect = next;
            float startMs = (float) (j - missEffect.getStartMs());
            if (startMs > 600.0f) {
                it.remove();
            } else {
                float coerceIn = RangesKt.coerceIn(startMs / 350.0f, 0.0f, 1.0f);
                if (coerceIn < 1.0f) {
                    this.ringPaint.setColor(COLOR_ERROR);
                    this.ringPaint.setStrokeWidth(Math.max(3.0f, this.designScale * 6.0f) * (1.0f - (0.6f * coerceIn)));
                    this.ringPaint.setAlpha((int) ((1.0f - coerceIn) * 255.0f));
                    canvas.drawCircle(missEffect.getX(), missEffect.getY(), ((DECEL.getInterpolation(coerceIn) * 90.0f) + 20.0f) * this.designScale, this.ringPaint);
                }
                float f = startMs / 600.0f;
                this.missTextPaint.setAlpha((int) (255.0f * (1.0f - RangesKt.coerceIn((f - 0.55f) / 0.45f, 0.0f, 1.0f))));
                float y = missEffect.getY();
                float f2 = this.designScale;
                canvas.drawText(this.missPenaltyText, missEffect.getX() + (this.designScale * 70.0f), (y - (20.0f * f2)) - ((f2 * 50.0f) * f), this.missTextPaint);
            }
        }
    }

    private final boolean needsFrames(long j) {
        if (isAttachedToWindow() && getVisibility() == 0) {
            if ((this.mode == Mode.SEARCH && this.blurProgress < 1.0f) || !this.misses.isEmpty()) {
                return true;
            }
            List<TraceSprite> list = this.traces;
            if ((list instanceof Collection) && list.isEmpty()) {
                return false;
            }
            for (TraceSprite traceSprite : list) {
                if (traceSprite.getFoundAtMs() > 0 && ((float) (j - traceSprite.getFoundAtMs())) < 300.0f) {
                    return true;
                }
            }
        }
        return false;
    }

    private final void invalidateLoop() {
        this.lastFrameMs = 0L;
        postInvalidateOnAnimation();
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.inputEnabled && this.mode == Mode.SEARCH) {
            int actionMasked = event.getActionMasked();
            if (actionMasked == 0) {
                this.downX = event.getX();
                this.downY = event.getY();
                this.dragged = false;
                moveLight(event.getX(), event.getY());
                Listener listener = this.listener;
                if (listener != null) {
                    listener.onTouchStart();
                }
                ViewParent parent = getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
            } else if (actionMasked == 1) {
                moveLight(event.getX(), event.getY());
                if (!this.dragged) {
                    handleTap(event.getX(), event.getY());
                }
            } else if (actionMasked == 2) {
                if (!this.dragged && ((float) Math.hypot(event.getX() - this.downX, event.getY() - this.downY)) > this.touchSlop) {
                    this.dragged = true;
                }
                moveLight(event.getX(), event.getY());
            } else if (actionMasked == 3) {
                this.dragged = true;
            }
            return true;
        }
        return false;
    }

    private final void moveLight(float f, float f2) {
        this.light.set(f, f2);
        this.lightPlaced = true;
        invalidate();
    }

    private final void handleTap(float f, float f2) {
        Listener listener;
        int i = -1;
        float f3 = Float.MAX_VALUE;
        int i2 = 0;
        for (Object obj : this.traces) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            TraceSprite traceSprite = (TraceSprite) obj;
            float hypot = (float) Math.hypot(f - traceSprite.getCx(), f2 - traceSprite.getCy());
            if (hypot <= Math.max(traceSprite.getSize() * 0.5f, this.minHitRadius) && hypot < f3) {
                i = i2;
                f3 = hypot;
            }
            i2 = i3;
        }
        if (i < 0) {
            Listener listener2 = this.listener;
            if (listener2 != null) {
                listener2.onMissTap(f, f2);
            }
        } else if (this.traces.get(i).getFoundAtMs() <= 0 && (listener = this.listener) != null) {
            listener.onTraceTap(i);
        }
    }

    private final Bitmap decode(int i) {
        Object m9987constructorimpl;
        try {
            Result.Companion companion = Result.Companion;
            AshSceneView ashSceneView = this;
            Resources resources = getResources();
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inScaled = false;
            Unit unit = Unit.INSTANCE;
            m9987constructorimpl = Result.m9987constructorimpl(BitmapFactory.decodeResource(resources, i, options));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            m9987constructorimpl = Result.m9987constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9993isFailureimpl(m9987constructorimpl)) {
            m9987constructorimpl = null;
        }
        return (Bitmap) m9987constructorimpl;
    }

    private final Bitmap makeBlur(Bitmap bitmap) {
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, bitmap.getWidth() / 8, bitmap.getHeight() / 8, true);
        Intrinsics.checkNotNullExpressionValue(createScaledBitmap, "createScaledBitmap(...)");
        Bitmap createScaledBitmap2 = Bitmap.createScaledBitmap(createScaledBitmap, 64, 36, true);
        Intrinsics.checkNotNullExpressionValue(createScaledBitmap2, "createScaledBitmap(...)");
        if (createScaledBitmap != bitmap && createScaledBitmap != createScaledBitmap2) {
            createScaledBitmap.recycle();
        }
        return createScaledBitmap2;
    }

    private final void recycleBitmaps() {
        this.sceneBitmap = null;
        this.blurBitmap = null;
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R\u001a\u0010\u0019\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u0015R\u001a\u0010\u001c\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/arizonagames/feature/minigames/ashinspection/ui/AshSceneView$TraceSprite;", "", "finding", "Lcom/arizonagames/feature/minigames/ashinspection/model/AshFinding;", "spot", "Lcom/arizonagames/feature/minigames/ashinspection/model/AshSpot;", "bitmap", "Landroid/graphics/Bitmap;", "<init>", "(Lcom/arizonagames/feature/minigames/ashinspection/model/AshFinding;Lcom/arizonagames/feature/minigames/ashinspection/model/AshSpot;Landroid/graphics/Bitmap;)V", "getFinding", "()Lcom/arizonagames/feature/minigames/ashinspection/model/AshFinding;", "getSpot", "()Lcom/arizonagames/feature/minigames/ashinspection/model/AshSpot;", "getBitmap", "()Landroid/graphics/Bitmap;", "cx", "", "getCx", "()F", "setCx", "(F)V", "cy", "getCy", "setCy", "size", "getSize", "setSize", "foundAtMs", "", "getFoundAtMs", "()J", "setFoundAtMs", "(J)V", "ash-inspection"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class TraceSprite {
        private final Bitmap bitmap;
        private float cx;
        private float cy;
        private final AshFinding finding;
        private long foundAtMs;
        private float size;
        private final AshSpot spot;

        public TraceSprite(AshFinding finding, AshSpot spot, Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(finding, "finding");
            Intrinsics.checkNotNullParameter(spot, "spot");
            this.finding = finding;
            this.spot = spot;
            this.bitmap = bitmap;
        }

        public final Bitmap getBitmap() {
            return this.bitmap;
        }

        public final AshFinding getFinding() {
            return this.finding;
        }

        public final AshSpot getSpot() {
            return this.spot;
        }

        public final float getCx() {
            return this.cx;
        }

        public final void setCx(float f) {
            this.cx = f;
        }

        public final float getCy() {
            return this.cy;
        }

        public final void setCy(float f) {
            this.cy = f;
        }

        public final float getSize() {
            return this.size;
        }

        public final void setSize(float f) {
            this.size = f;
        }

        public final long getFoundAtMs() {
            return this.foundAtMs;
        }

        public final void setFoundAtMs(long j) {
            this.foundAtMs = j;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/arizonagames/feature/minigames/ashinspection/ui/AshSceneView$MissEffect;", "", "x", "", "y", "startMs", "", "<init>", "(FFJ)V", "getX", "()F", "getY", "getStartMs", "()J", "ash-inspection"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class MissEffect {
        private final long startMs;
        private final float x;
        private final float y;

        public MissEffect(float f, float f2, long j) {
            this.x = f;
            this.y = f2;
            this.startMs = j;
        }

        public final long getStartMs() {
            return this.startMs;
        }

        public final float getX() {
            return this.x;
        }

        public final float getY() {
            return this.y;
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0014\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eJ\u0016\u0010\u001f\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020!2\u0006\u0010\u001b\u001a\u00020\u001cR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001a\u0010\u0010\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001a\u0010\u0013\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001a\u0010\u0016\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\t¨\u0006\""}, d2 = {"Lcom/arizonagames/feature/minigames/ashinspection/ui/AshSceneView$Particle;", "", "<init>", "()V", "dx", "", "getDx", "()F", "setDx", "(F)V", "dy", "getDy", "setDy", "vx", "getVx", "setVx", "vy", "getVy", "setVy", "size", "getSize", "setSize", "alpha", "getAlpha", "setAlpha", "respawn", "", "random", "Lkotlin/random/Random;", "anywhere", "", "step", "dtMs", "", "ash-inspection"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Particle {
        private float dx;
        private float dy;
        private float vx;
        private float vy;
        private float size = 1.0f;
        private float alpha = 120.0f;

        public final float getDx() {
            return this.dx;
        }

        public final void setDx(float f) {
            this.dx = f;
        }

        public final float getDy() {
            return this.dy;
        }

        public final void setDy(float f) {
            this.dy = f;
        }

        public final float getVx() {
            return this.vx;
        }

        public final void setVx(float f) {
            this.vx = f;
        }

        public final float getVy() {
            return this.vy;
        }

        public final void setVy(float f) {
            this.vy = f;
        }

        public final float getSize() {
            return this.size;
        }

        public final void setSize(float f) {
            this.size = f;
        }

        public final float getAlpha() {
            return this.alpha;
        }

        public final void setAlpha(float f) {
            this.alpha = f;
        }

        public final void respawn(Random random, boolean z) {
            Intrinsics.checkNotNullParameter(random, "random");
            float nextFloat = random.nextFloat() * 2.0f * 3.1415927f;
            float nextFloat2 = z ? random.nextFloat() : (random.nextFloat() * 0.1f) + 0.85f;
            double d = nextFloat;
            this.dx = ((float) Math.cos(d)) * nextFloat2;
            this.dy = ((float) Math.sin(d)) * nextFloat2;
            this.vx = (random.nextFloat() - 0.5f) * 0.1f;
            this.vy = (-0.04f) - (random.nextFloat() * 0.1f);
            this.size = (random.nextFloat() * 1.6f) + 0.8f;
            this.alpha = (random.nextFloat() * 120.0f) + 70.0f;
        }

        public final void step(long j, Random random) {
            Intrinsics.checkNotNullParameter(random, "random");
            float f = ((float) j) / 1000.0f;
            float f2 = this.dx + (this.vx * f);
            this.dx = f2;
            float f3 = this.dy + (this.vy * f);
            this.dy = f3;
            if ((f2 * f2) + (f3 * f3) > 1.0f) {
                respawn(random, false);
            }
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u001a\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\r\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0012\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\u0014\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\u0016\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000fR\u0011\u0010\u0018\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u000fR\u0011\u0010\u001a\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u000fR\u000e\u0010\u001c\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u001d\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u000fR\u0011\u0010\u001f\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u000fR\u000e\u0010!\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020'X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010+\u001a\u00020,¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.¨\u0006/"}, d2 = {"Lcom/arizonagames/feature/minigames/ashinspection/ui/AshSceneView$Companion;", "", "<init>", "()V", "DESIGN_W", "", "DESIGN_H", "LIGHT_RADIUS", "LIGHT_SOFT_START", "LABEL_TEXT", "MISS_TEXT", "PARTICLE_COUNT", "", "OVERLAY_DARK", "getOVERLAY_DARK", "()I", "OVERLAY_CLEAR", "getOVERLAY_CLEAR", "WARM_CENTER", "getWARM_CENTER", "WARM_MID", "getWARM_MID", "PARTICLE_COLOR", "getPARTICLE_COLOR", "STAGE2_SHADE", "getSTAGE2_SHADE", "FLASH_COLOR", "getFLASH_COLOR", "FLASH_MAX_ALPHA", "COLOR_ORANGE", "getCOLOR_ORANGE", "COLOR_ERROR", "getCOLOR_ERROR", "FOUND_APPEAR_MS", "FOUND_TRACE_ALPHA", "PULSE_PERIOD_MS", "MISS_RIPPLE_MS", "MISS_TEXT_MS", "MODE_MS", "", "FLASH_MS", "BLUR_W", "BLUR_H", "DECEL", "Landroid/view/animation/DecelerateInterpolator;", "getDECEL", "()Landroid/view/animation/DecelerateInterpolator;", "ash-inspection"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int getOVERLAY_DARK() {
            return AshSceneView.OVERLAY_DARK;
        }

        public final int getOVERLAY_CLEAR() {
            return AshSceneView.OVERLAY_CLEAR;
        }

        public final int getWARM_CENTER() {
            return AshSceneView.WARM_CENTER;
        }

        public final int getWARM_MID() {
            return AshSceneView.WARM_MID;
        }

        public final int getPARTICLE_COLOR() {
            return AshSceneView.PARTICLE_COLOR;
        }

        public final int getSTAGE2_SHADE() {
            return AshSceneView.STAGE2_SHADE;
        }

        public final int getFLASH_COLOR() {
            return AshSceneView.FLASH_COLOR;
        }

        public final int getCOLOR_ORANGE() {
            return AshSceneView.COLOR_ORANGE;
        }

        public final int getCOLOR_ERROR() {
            return AshSceneView.COLOR_ERROR;
        }

        public final DecelerateInterpolator getDECEL() {
            return AshSceneView.DECEL;
        }
    }
}

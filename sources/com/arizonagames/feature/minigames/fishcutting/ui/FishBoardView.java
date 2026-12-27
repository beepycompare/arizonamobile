package com.arizonagames.feature.minigames.fishcutting.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import androidx.compose.runtime.ComposerKt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.motion.widget.Key;
import androidx.core.content.res.ResourcesCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.ts.TsExtractor;
import com.arizonagames.feature.minigames.ashinspection.AshInspectionProtocol;
import com.arizonagames.feature.minigames.fishcutting.R;
import com.arizonagames.feature.minigames.fishcutting.model.BellyCutPoint;
import com.arizonagames.feature.minigames.fishcutting.model.BellyStage;
import com.arizonagames.feature.minigames.fishcutting.model.BileSpot;
import com.arizonagames.feature.minigames.fishcutting.model.BoardPoint;
import com.arizonagames.feature.minigames.fishcutting.model.CutGeometry;
import com.arizonagames.feature.minigames.fishcutting.model.CutLine;
import com.arizonagames.feature.minigames.fishcutting.model.CuttingEffect;
import com.arizonagames.feature.minigames.fishcutting.model.CuttingFeedback;
import com.arizonagames.feature.minigames.fishcutting.model.FeedbackType;
import com.arizonagames.feature.minigames.fishcutting.model.FishCuttingSession;
import com.arizonagames.feature.minigames.fishcutting.model.FishMeta;
import com.arizonagames.feature.minigames.fishcutting.model.FishPiece;
import com.arizonagames.feature.minigames.fishcutting.model.FishProfile;
import com.arizonagames.feature.minigames.fishcutting.model.FishRoe;
import com.arizonagames.feature.minigames.fishcutting.model.FishScene;
import com.arizonagames.feature.minigames.fishcutting.model.FishStage;
import com.arizonagames.feature.minigames.fishcutting.model.GamePhase;
import com.arizonagames.feature.minigames.fishcutting.model.HeadStage;
import com.arizonagames.feature.minigames.fishcutting.model.Obstacle;
import com.arizonagames.feature.minigames.fishcutting.model.ObstacleType;
import com.arizonagames.feature.minigames.fishcutting.model.PenaltyType;
import com.arizonagames.feature.minigames.fishcutting.model.RoeEgg;
import com.arizonagames.feature.minigames.fishcutting.model.RoeFilm;
import com.arizonagames.feature.minigames.fishcutting.model.RoeJar;
import com.arizonagames.feature.minigames.fishcutting.model.RoeSac;
import com.arizonagames.feature.minigames.fishcutting.model.RoeStage;
import com.arizonagames.feature.minigames.fishcutting.model.TossedFish;
import com.arizonagames.feature.minigames.fishcutting.model.TrailPoint;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.random.Random;
import kotlin.random.RandomKt;
import kotlin.ranges.RangesKt;
@Metadata(d1 = {"\u0000ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u009a\u00012\u00020\u0001:\u0004\u0099\u0001\u009a\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u001a\u0002\b\b¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010T\u001a\u00020U2\u0006\u0010\u0016\u001a\u00020\u0017J\u0006\u0010V\u001a\u00020UJ\u001a\u0010W\u001a\u0004\u0018\u00010\u00192\u0006\u0010X\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J(\u0010Y\u001a\u00020U2\u0006\u0010Z\u001a\u00020$2\u0006\u0010[\u001a\u00020$2\u0006\u0010\\\u001a\u00020$2\u0006\u0010]\u001a\u00020$H\u0014J\u0010\u0010^\u001a\u00020\u00102\u0006\u0010_\u001a\u00020`H\u0016J\u0018\u0010a\u001a\u00020U2\u0006\u0010b\u001a\u00020&2\u0006\u0010c\u001a\u00020(H\u0002J\b\u0010d\u001a\u00020UH\u0002J\u0018\u0010e\u001a\u00020&2\u0006\u0010f\u001a\u00020*2\u0006\u0010g\u001a\u00020*H\u0002J\u0010\u0010h\u001a\u00020U2\u0006\u0010i\u001a\u00020jH\u0014J\u0018\u0010k\u001a\u00020U2\u0006\u0010i\u001a\u00020j2\u0006\u0010l\u001a\u00020\u0017H\u0002J0\u0010m\u001a\u00020U2\u0006\u0010i\u001a\u00020j2\u0006\u0010n\u001a\u00020I2\u0006\u0010f\u001a\u00020o2\u0006\u0010g\u001a\u00020o2\u0006\u0010p\u001a\u00020$H\u0002J_\u0010q\u001a\u00020U2\u0006\u0010i\u001a\u00020j2\u0006\u0010l\u001a\u00020\u00172\u0006\u0010f\u001a\u00020o2\u0006\u0010g\u001a\u00020o2\u0006\u0010r\u001a\u00020o2\u0006\u0010s\u001a\u00020o2\n\b\u0002\u0010t\u001a\u0004\u0018\u00010o2\n\b\u0002\u0010u\u001a\u0004\u0018\u00010o2\b\b\u0002\u0010v\u001a\u00020oH\u0002¢\u0006\u0002\u0010wJ \u0010x\u001a\u00020U2\u0006\u0010i\u001a\u00020j2\u0006\u0010l\u001a\u00020\u00172\u0006\u0010y\u001a\u00020zH\u0002J \u0010{\u001a\u00020U2\u0006\u0010i\u001a\u00020j2\u0006\u0010l\u001a\u00020\u00172\u0006\u0010y\u001a\u00020|H\u0002J \u0010}\u001a\u00020U2\u0006\u0010i\u001a\u00020j2\u0006\u0010f\u001a\u00020*2\u0006\u0010g\u001a\u00020*H\u0002J \u0010~\u001a\u00020U2\u0006\u0010i\u001a\u00020j2\u0006\u0010l\u001a\u00020\u00172\u0006\u0010y\u001a\u00020\u007fH\u0002J\u0019\u0010\u0080\u0001\u001a\u00020U2\u0006\u0010i\u001a\u00020j2\u0006\u0010l\u001a\u00020\u0017H\u0002J%\u0010\u0081\u0001\u001a\u00020U2\u0006\u0010i\u001a\u00020j2\u0007\u0010\u0082\u0001\u001a\u00020I2\t\u0010\u0083\u0001\u001a\u0004\u0018\u00010IH\u0002J#\u0010\u0084\u0001\u001a\u00020U2\u0007\u0010\u0085\u0001\u001a\u0002042\u0006\u0010n\u001a\u00020I2\u0007\u0010\u0086\u0001\u001a\u00020*H\u0002JQ\u0010\u0087\u0001\u001a\u00020U2\u0006\u0010i\u001a\u00020j2\u0007\u0010\u0088\u0001\u001a\u00020o2\u0007\u0010\u0089\u0001\u001a\u00020o2\u0007\u0010\u008a\u0001\u001a\u00020o2\u0007\u0010\u008b\u0001\u001a\u00020o2\u0006\u0010p\u001a\u00020$2\u0007\u0010\u008c\u0001\u001a\u00020*2\t\b\u0002\u0010\u008d\u0001\u001a\u00020\u0010H\u0002J\u001a\u0010\u008e\u0001\u001a\u00020$2\u0006\u0010p\u001a\u00020$2\u0007\u0010\u008f\u0001\u001a\u00020*H\u0002J\u0014\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u00192\u0007\u0010\u0091\u0001\u001a\u00020$H\u0002J\u0012\u0010\u0092\u0001\u001a\u00020$2\u0007\u0010\u0093\u0001\u001a\u00020IH\u0002J\u001b\u0010\u0094\u0001\u001a\u0004\u0018\u00010$2\b\u0010\u0095\u0001\u001a\u00030\u0096\u0001H\u0002¢\u0006\u0003\u0010\u0097\u0001J\u001b\u0010\u0098\u0001\u001a\u0004\u0018\u00010$2\b\u0010\u0095\u0001\u001a\u00030\u0096\u0001H\u0002¢\u0006\u0003\u0010\u0097\u0001R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0010@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020*X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020*X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010/\u001a\u0002008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b1\u00102R\u000e\u00103\u001a\u000204X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u000204X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u000204X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u000204X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u000204X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u000204X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020;X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020=X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020?X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020?X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020?X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020?X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020DX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020DX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010F\u001a\u000e\u0012\u0004\u0012\u00020H\u0012\u0004\u0012\u00020I0GX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020IX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020IX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020IX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020IX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020IX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020IX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010P\u001a\r\u0012\t\u0012\u00070I¢\u0006\u0002\bR0QX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010S\u001a\b\u0012\u0004\u0012\u00020I0QX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u009b\u0001"}, d2 = {"Lcom/arizonagames/feature/minigames/fishcutting/ui/FishBoardView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lkotlin/jvm/JvmOverloads;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/arizonagames/feature/minigames/fishcutting/ui/FishBoardView$Listener;", "getListener", "()Lcom/arizonagames/feature/minigames/fishcutting/ui/FishBoardView$Listener;", "setListener", "(Lcom/arizonagames/feature/minigames/fishcutting/ui/FishBoardView$Listener;)V", "value", "", "inputEnabled", "getInputEnabled", "()Z", "setInputEnabled", "(Z)V", "session", "Lcom/arizonagames/feature/minigames/fishcutting/model/FishCuttingSession;", "boardBitmap", "Landroid/graphics/Bitmap;", "jarBitmap", "hookBitmap", "iceBitmap", "fishBitmap", "fishShadow", "shadowOffset", "", "sacBitmap", "eggBitmap", "pointerId", "", "lastPoint", "Lcom/arizonagames/feature/minigames/fishcutting/model/BoardPoint;", "lastTime", "", "boardScale", "", "boardLeft", "boardTop", "shake", "Lkotlin/random/Random;", "locale", "Ljava/util/Locale;", "getLocale", "()Ljava/util/Locale;", "bitmapPaint", "Landroid/graphics/Paint;", "shadowPaint", "fill", "stroke", "labelPaint", "headingPaint", "path", "Landroid/graphics/Path;", "rect", "Landroid/graphics/RectF;", "lineDash", "Landroid/graphics/DashPathEffect;", "pathDash", "obstacleDash", "jarDash", "dangerGlow", "Landroid/graphics/RadialGradient;", "pointGlow", "penaltyLabels", "", "Lcom/arizonagames/feature/minigames/fishcutting/model/PenaltyType;", "", "startHere", "continueHere", "perfectText", "crookedText", "dragToJar", "noRoe", "stageNames", "", "Lkotlin/jvm/internal/EnhancedNullability;", "stageHints", "bind", "", "clear", "createShadow", "bitmap", "onSizeChanged", "w", CmcdData.STREAMING_FORMAT_HLS, "oldw", "oldh", "onTouchEvent", "event", "Landroid/view/MotionEvent;", "move", "point", AshInspectionProtocol.REASON_TIME, "up", "toBoard", "x", "y", "onDraw", "canvas", "Landroid/graphics/Canvas;", "drawBoard", RemoteConfigConstants.ResponseFieldKey.STATE, "drawLabel", "text", "", "color", "drawFish", Key.ROTATION, "length", "clipLeft", "clipRight", "scaleY", "(Landroid/graphics/Canvas;Lcom/arizonagames/feature/minigames/fishcutting/model/FishCuttingSession;DDDDLjava/lang/Double;Ljava/lang/Double;D)V", "drawHead", "scene", "Lcom/arizonagames/feature/minigames/fishcutting/model/HeadStage;", "drawBelly", "Lcom/arizonagames/feature/minigames/fishcutting/model/BellyStage;", "drawDangerIcon", "drawRoe", "Lcom/arizonagames/feature/minigames/fishcutting/model/RoeStage;", "drawOverlays", "drawBanner", "title", "description", "fitText", "paint", "maxWidth", "glowLine", "x1", "y1", "x2", "y2", "width", "dashed", "withAlpha", "alpha", "decode", "resId", "fishDrawable", "key", "sacDrawable", "roe", "Lcom/arizonagames/feature/minigames/fishcutting/model/FishRoe;", "(Lcom/arizonagames/feature/minigames/fishcutting/model/FishRoe;)Ljava/lang/Integer;", "eggDrawable", "Listener", "Companion", "fish-cutting"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class FishBoardView extends View {
    @Deprecated
    public static final float BOARD_CORNER = 10.0f;
    @Deprecated
    public static final float GLOW_ALPHA = 0.35f;
    @Deprecated
    public static final float GLOW_WIDTH = 10.0f;
    @Deprecated
    public static final int NO_POINTER = -1;
    @Deprecated
    public static final double SHADOW_OFFSET = 10.0d;
    @Deprecated
    public static final float SHADOW_SIGMA = 11.0f;
    private final Paint bitmapPaint;
    private final Bitmap boardBitmap;
    private float boardLeft;
    private float boardScale;
    private float boardTop;
    private final String continueHere;
    private final String crookedText;
    private final RadialGradient dangerGlow;
    private final String dragToJar;
    private Bitmap eggBitmap;
    private final Paint fill;
    private Bitmap fishBitmap;
    private Bitmap fishShadow;
    private final Paint headingPaint;
    private final Bitmap hookBitmap;
    private final Bitmap iceBitmap;
    private boolean inputEnabled;
    private final Bitmap jarBitmap;
    private final DashPathEffect jarDash;
    private final Paint labelPaint;
    private BoardPoint lastPoint;
    private long lastTime;
    private final DashPathEffect lineDash;
    private Listener listener;
    private final String noRoe;
    private final DashPathEffect obstacleDash;
    private final Path path;
    private final DashPathEffect pathDash;
    private final Map<PenaltyType, String> penaltyLabels;
    private final String perfectText;
    private final RadialGradient pointGlow;
    private int pointerId;
    private final RectF rect;
    private Bitmap sacBitmap;
    private FishCuttingSession session;
    private final int[] shadowOffset;
    private final Paint shadowPaint;
    private final Random shake;
    private final List<String> stageHints;
    private final List<String> stageNames;
    private final String startHere;
    private final Paint stroke;
    private static final Companion Companion = new Companion(null);
    private static final float BOARD_W = 1159.0f;
    private static final float BOARD_H = 560.0f;
    private static final int GREEN = Color.rgb(119, 255, 48);
    private static final int YELLOW = Color.rgb(255, 208, 47);
    private static final int LABEL_RED = Color.rgb(255, 64, 87);
    private static final int DANGER = Color.rgb(229, 23, 63);
    private static final int GOLD = Color.rgb(255, 180, 18);
    private static final int FLESH = Color.rgb(255, (int) TsExtractor.TS_STREAM_TYPE_DTS, 101);
    private static final int OPENING = Color.rgb(42, 20, 20);
    private static final int PATH_DASH = Color.argb((int) ComposerKt.providerMapsKey, 255, 255, 255);
    private static final int TENSION_TRACK = Color.argb(51, 255, 255, 255);
    private static final int BANNER = Color.argb(179, 0, 0, 0);
    private static final int BORDER = Color.argb(51, 255, 255, 255);
    private static final int FISH_SHADOW = Color.argb(128, 0, 0, 0);
    private static final int BILE = Color.rgb(253, 14, 66);
    private static final int BILE_CROSS = Color.rgb(123, 9, 36);
    private static final int DANGER_GLOW = Color.argb(102, 253, 14, 66);
    private static final int HALO = Color.argb(115, 255, 217, 0);
    private static final int HALO_RIM = Color.argb(57, 255, 217, 0);
    private static final int POINT = Color.rgb(255, 217, 0);
    private static final int POINT_RIM = Color.argb(128, 255, 217, 0);
    private static final int POINT_GLOW = Color.argb(128, 255, 208, 47);

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J \u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH&J\b\u0010\u000b\u001a\u00020\u0003H&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/arizonagames/feature/minigames/fishcutting/ui/FishBoardView$Listener;", "", "onPointerDown", "", "point", "Lcom/arizonagames/feature/minigames/fishcutting/model/BoardPoint;", "onPointerMove", "from", TypedValues.TransitionType.S_TO, "seconds", "", "onPointerUp", "fish-cutting"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public interface Listener {
        void onPointerDown(BoardPoint boardPoint);

        void onPointerMove(BoardPoint boardPoint, BoardPoint boardPoint2, double d);

        void onPointerUp();
    }

    @Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
    public static final class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;
        public static final int[] $EnumSwitchMapping$1;
        public static final int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[FeedbackType.values().length];
            try {
                iArr[FeedbackType.PERFECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FeedbackType.CROOKED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FeedbackType.ACCURACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[GamePhase.values().length];
            try {
                iArr2[GamePhase.POURING.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[GamePhase.SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[GamePhase.BANNER.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[GamePhase.EMPTY.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[FishRoe.values().length];
            try {
                iArr3[FishRoe.RED.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[FishRoe.BLACK.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[FishRoe.GOLD.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[FishRoe.NONE.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    public FishBoardView(Context context) {
        this(context, null, 2, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public FishBoardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Object m9987constructorimpl;
        Intrinsics.checkNotNullParameter(context, "context");
        this.boardBitmap = decode(R.drawable.fish_cutting_board);
        this.jarBitmap = decode(R.drawable.fish_cutting_jar_empty);
        this.hookBitmap = decode(R.drawable.fish_cutting_hook);
        this.iceBitmap = decode(R.drawable.fish_cutting_ice);
        this.shadowOffset = new int[2];
        this.pointerId = -1;
        this.lastPoint = new BoardPoint(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        this.boardScale = 1.0f;
        this.shake = RandomKt.Random(System.nanoTime());
        this.bitmapPaint = new Paint(3);
        Paint paint = new Paint(3);
        paint.setColor(FISH_SHADOW);
        this.shadowPaint = paint;
        this.fill = new Paint(1);
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.STROKE);
        this.stroke = paint2;
        Paint paint3 = new Paint(1);
        paint3.setTextAlign(Paint.Align.CENTER);
        paint3.setTypeface(Typeface.DEFAULT_BOLD);
        this.labelPaint = paint3;
        Paint paint4 = new Paint(1);
        paint4.setTextAlign(Paint.Align.CENTER);
        paint4.setColor(-1);
        try {
            Result.Companion companion = Result.Companion;
            m9987constructorimpl = Result.m9987constructorimpl(ResourcesCompat.getFont(context, ru.mrlargha.commonui.R.font.heading_now_66_bold));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            m9987constructorimpl = Result.m9987constructorimpl(ResultKt.createFailure(th));
        }
        Typeface typeface = (Typeface) (Result.m9993isFailureimpl(m9987constructorimpl) ? null : m9987constructorimpl);
        paint4.setTypeface(typeface == null ? Typeface.DEFAULT_BOLD : typeface);
        this.headingPaint = paint4;
        this.path = new Path();
        this.rect = new RectF();
        this.lineDash = new DashPathEffect(new float[]{14.0f, 9.0f}, 0.0f);
        this.pathDash = new DashPathEffect(new float[]{10.0f, 9.0f}, 0.0f);
        this.obstacleDash = new DashPathEffect(new float[]{6.0f, 6.0f}, 0.0f);
        this.jarDash = new DashPathEffect(new float[]{10.0f, 8.0f}, 0.0f);
        int i = DANGER_GLOW;
        this.dangerGlow = new RadialGradient(0.0f, 0.0f, 34.0f, new int[]{i, i, 0}, new float[]{0.0f, 0.47058824f, 1.0f}, Shader.TileMode.CLAMP);
        int i2 = POINT_GLOW;
        this.pointGlow = new RadialGradient(0.0f, 0.0f, 32.0f, new int[]{i2, i2, 0}, new float[]{0.0f, 0.375f, 1.0f}, Shader.TileMode.CLAMP);
        Map mapOf = MapsKt.mapOf(TuplesKt.to(PenaltyType.OBSTACLE, Integer.valueOf(R.string.fish_cutting_penalty_obstacle)), TuplesKt.to(PenaltyType.DROPPED_FISH, Integer.valueOf(R.string.fish_cutting_penalty_dropped)), TuplesKt.to(PenaltyType.MISSED_SLASH, Integer.valueOf(R.string.fish_cutting_penalty_missed)), TuplesKt.to(PenaltyType.CROOKED_CUT, Integer.valueOf(R.string.fish_cutting_penalty_crooked_cut)), TuplesKt.to(PenaltyType.CROOKED_BELLY, Integer.valueOf(R.string.fish_cutting_penalty_crooked_belly)), TuplesKt.to(PenaltyType.BILE, Integer.valueOf(R.string.fish_cutting_penalty_bile)), TuplesKt.to(PenaltyType.SLIPPED_KNIFE, Integer.valueOf(R.string.fish_cutting_penalty_slipped)), TuplesKt.to(PenaltyType.CUT_SAC, Integer.valueOf(R.string.fish_cutting_penalty_cut_sac)), TuplesKt.to(PenaltyType.TORN_SAC, Integer.valueOf(R.string.fish_cutting_penalty_torn_sac)));
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(mapOf.size()));
        for (Map.Entry entry : mapOf.entrySet()) {
            Object key = entry.getKey();
            String string = context.getString(((Number) entry.getValue()).intValue());
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String upperCase = string.toUpperCase(getLocale());
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            linkedHashMap.put(key, upperCase);
        }
        this.penaltyLabels = linkedHashMap;
        String string2 = context.getString(R.string.fish_cutting_start_here);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String upperCase2 = string2.toUpperCase(getLocale());
        Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
        this.startHere = upperCase2;
        String string3 = context.getString(R.string.fish_cutting_continue_here);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String upperCase3 = string3.toUpperCase(getLocale());
        Intrinsics.checkNotNullExpressionValue(upperCase3, "toUpperCase(...)");
        this.continueHere = upperCase3;
        String string4 = context.getString(R.string.fish_cutting_perfect);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        String upperCase4 = string4.toUpperCase(getLocale());
        Intrinsics.checkNotNullExpressionValue(upperCase4, "toUpperCase(...)");
        this.perfectText = upperCase4;
        String string5 = context.getString(R.string.fish_cutting_crooked);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        String upperCase5 = string5.toUpperCase(getLocale());
        Intrinsics.checkNotNullExpressionValue(upperCase5, "toUpperCase(...)");
        this.crookedText = upperCase5;
        String string6 = context.getString(R.string.fish_cutting_drag_to_jar);
        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
        String upperCase6 = string6.toUpperCase(getLocale());
        Intrinsics.checkNotNullExpressionValue(upperCase6, "toUpperCase(...)");
        this.dragToJar = upperCase6;
        String string7 = context.getString(R.string.fish_cutting_no_roe);
        Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
        String upperCase7 = string7.toUpperCase(getLocale());
        Intrinsics.checkNotNullExpressionValue(upperCase7, "toUpperCase(...)");
        this.noRoe = upperCase7;
        List<Number> listOf = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.string.fish_cutting_banner_head), Integer.valueOf(R.string.fish_cutting_stage_belly), Integer.valueOf(R.string.fish_cutting_stage_roe)});
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listOf, 10));
        for (Number number : listOf) {
            arrayList.add(context.getString(number.intValue()));
        }
        this.stageNames = arrayList;
        List<Number> listOf2 = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.string.fish_cutting_hint_head), Integer.valueOf(R.string.fish_cutting_hint_belly), Integer.valueOf(R.string.fish_cutting_hint_roe)});
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listOf2, 10));
        for (Number number2 : listOf2) {
            String string8 = context.getString(number2.intValue());
            Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
            String upperCase8 = string8.toUpperCase(getLocale());
            Intrinsics.checkNotNullExpressionValue(upperCase8, "toUpperCase(...)");
            arrayList2.add(upperCase8);
        }
        this.stageHints = arrayList2;
        setOutlineProvider(new ViewOutlineProvider() {
            @Override
            public void getOutline(View view, Outline outline) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(outline, "outline");
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), FishBoardView.this.boardScale * 10.0f);
            }
        });
        setClipToOutline(true);
    }

    public FishBoardView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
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
        if (z) {
            return;
        }
        this.pointerId = -1;
    }

    private final Locale getLocale() {
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        return locale;
    }

    public final void bind(FishCuttingSession session) {
        Intrinsics.checkNotNullParameter(session, "session");
        this.session = session;
        Bitmap decode = decode(fishDrawable(session.getFishKey()));
        if (decode == null) {
            decode = decode(R.drawable.fish_cutting_fish_golavl);
        }
        this.fishBitmap = decode;
        this.fishShadow = decode != null ? createShadow(decode, session) : null;
        Integer sacDrawable = sacDrawable(session.getRoe());
        this.sacBitmap = sacDrawable != null ? decode(sacDrawable.intValue()) : null;
        Integer eggDrawable = eggDrawable(session.getRoe());
        this.eggBitmap = eggDrawable != null ? decode(eggDrawable.intValue()) : null;
        this.pointerId = -1;
        setInputEnabled(true);
        invalidate();
    }

    public final void clear() {
        this.session = null;
        setInputEnabled(false);
        invalidate();
    }

    private final Bitmap createShadow(Bitmap bitmap, FishCuttingSession fishCuttingSession) {
        Object m9987constructorimpl;
        float coerceIn = RangesKt.coerceIn((bitmap.getWidth() / ((float) CutGeometry.fishLayout$default(CutGeometry.INSTANCE, fishCuttingSession.getMeta(), FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 2, null).getLength())) * 19.052567f, 1.0f, 64.0f);
        Paint paint = new Paint();
        paint.setMaskFilter(new BlurMaskFilter(coerceIn, BlurMaskFilter.Blur.NORMAL));
        try {
            Result.Companion companion = Result.Companion;
            FishBoardView fishBoardView = this;
            m9987constructorimpl = Result.m9987constructorimpl(bitmap.extractAlpha(paint, this.shadowOffset));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            m9987constructorimpl = Result.m9987constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9993isFailureimpl(m9987constructorimpl)) {
            m9987constructorimpl = null;
        }
        return (Bitmap) m9987constructorimpl;
    }

    @Override
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float f = i;
        float f2 = BOARD_W;
        float f3 = i2;
        float f4 = BOARD_H;
        float min = Math.min(f / f2, f3 / f4);
        this.boardScale = min;
        this.boardLeft = (f - (f2 * min)) / 2.0f;
        this.boardTop = (f3 - (f4 * min)) / 2.0f;
        invalidateOutline();
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.inputEnabled && this.boardScale > 0.0f) {
            int actionMasked = event.getActionMasked();
            if (actionMasked == 0) {
                ViewParent parent = getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                this.pointerId = event.getPointerId(0);
                this.lastPoint = toBoard(event.getX(0), event.getY(0));
                this.lastTime = event.getEventTime();
                Listener listener = this.listener;
                if (listener != null) {
                    listener.onPointerDown(this.lastPoint);
                }
            } else {
                if (actionMasked != 1) {
                    if (actionMasked == 2) {
                        int findPointerIndex = event.findPointerIndex(this.pointerId);
                        if (findPointerIndex < 0) {
                            return true;
                        }
                        int historySize = event.getHistorySize();
                        for (int i = 0; i < historySize; i++) {
                            move(toBoard(event.getHistoricalX(findPointerIndex, i), event.getHistoricalY(findPointerIndex, i)), event.getHistoricalEventTime(i));
                        }
                        move(toBoard(event.getX(findPointerIndex), event.getY(findPointerIndex)), event.getEventTime());
                    } else if (actionMasked != 3) {
                        if (actionMasked == 6 && event.getPointerId(event.getActionIndex()) == this.pointerId) {
                            up();
                        }
                    }
                }
                up();
            }
        }
        return true;
    }

    private final void move(BoardPoint boardPoint, long j) {
        if (this.pointerId == -1) {
            return;
        }
        double max = Math.max(0.001d, (j - this.lastTime) / 1000.0d);
        Listener listener = this.listener;
        if (listener != null) {
            listener.onPointerMove(this.lastPoint, boardPoint, max);
        }
        this.lastPoint = boardPoint;
        this.lastTime = j;
    }

    private final void up() {
        if (this.pointerId == -1) {
            return;
        }
        this.pointerId = -1;
        Listener listener = this.listener;
        if (listener != null) {
            listener.onPointerUp();
        }
    }

    private final BoardPoint toBoard(float f, float f2) {
        float f3 = f - this.boardLeft;
        float f4 = this.boardScale;
        return new BoardPoint(f3 / f4, (f2 - this.boardTop) / f4);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Bitmap bitmap = this.boardBitmap;
        if (bitmap != null) {
            this.rect.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas.drawBitmap(bitmap, (Rect) null, this.rect, this.bitmapPaint);
        }
        this.stroke.setPathEffect(null);
        this.stroke.setColor(BORDER);
        this.stroke.setStrokeWidth(this.boardScale * 1.5f);
        float width = getWidth() - 1.0f;
        float height = getHeight() - 1.0f;
        float f = this.boardScale;
        canvas.drawRoundRect(1.0f, 1.0f, width, height, f * 10.0f, f * 10.0f, this.stroke);
        FishCuttingSession fishCuttingSession = this.session;
        if (fishCuttingSession == null) {
            return;
        }
        canvas.save();
        canvas.translate(this.boardLeft, this.boardTop);
        float f2 = this.boardScale;
        canvas.scale(f2, f2);
        drawBoard(canvas, fishCuttingSession);
        drawOverlays(canvas, fishCuttingSession);
        canvas.restore();
    }

    private final void drawBoard(Canvas canvas, FishCuttingSession fishCuttingSession) {
        FishCuttingSession fishCuttingSession2;
        String str;
        canvas.save();
        CuttingEffect effect = fishCuttingSession.getEffect();
        double boardTime = effect != null ? fishCuttingSession.getBoardTime() - effect.getTime() : Double.POSITIVE_INFINITY;
        if (boardTime < 0.25d) {
            float f = (float) ((0.25d - boardTime) * 16.0d);
            canvas.translate((this.shake.nextFloat() - 0.5f) * f, (this.shake.nextFloat() - 0.5f) * f);
        }
        FishScene scene = fishCuttingSession.getScene();
        if (fishCuttingSession.getPhase() == GamePhase.START) {
            drawFish$default(this, canvas, fishCuttingSession, BOARD_W / 2.0d, BOARD_H * 0.46d, -0.04d, CutGeometry.INSTANCE.fishLayout(fishCuttingSession.getMeta(), 0.8d).getLength(), null, null, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 448, null);
            fishCuttingSession2 = fishCuttingSession;
            scene = scene;
        } else {
            fishCuttingSession2 = fishCuttingSession;
            if (scene instanceof HeadStage) {
                drawHead(canvas, fishCuttingSession2, (HeadStage) scene);
            } else if (scene instanceof BellyStage) {
                drawBelly(canvas, fishCuttingSession2, (BellyStage) scene);
            } else if (scene instanceof RoeStage) {
                drawRoe(canvas, fishCuttingSession2, (RoeStage) scene);
            }
        }
        if (!(scene instanceof RoeStage) || !((RoeStage) scene).getSac().getGrabbed()) {
            List<TrailPoint> trail = fishCuttingSession2.getTrail();
            int i = 1;
            for (int size = trail.size(); i < size; size = size) {
                TrailPoint trailPoint = trail.get(i - 1);
                TrailPoint trailPoint2 = trail.get(i);
                float max = (float) Math.max((double) FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 1.0d - ((fishCuttingSession2.getBoardTime() - trailPoint2.getTime()) / 0.14d));
                glowLine$default(this, canvas, trailPoint.getX(), trailPoint.getY(), trailPoint2.getX(), trailPoint2.getY(), withAlpha(-1, max * 0.85f), (max * 7.0f) + 2.0f, false, 128, null);
                i++;
                fishCuttingSession2 = fishCuttingSession;
                trail = trail;
            }
        }
        BoardPoint position = effect != null ? effect.getPosition() : null;
        if (effect != null && position != null && boardTime < 1.1d) {
            Context context = getContext();
            int i2 = R.string.fish_cutting_penalty_value;
            String str2 = this.penaltyLabels.get(effect.getType());
            if (str2 == null) {
                str2 = "";
            }
            String string = context.getString(i2, str2, Integer.valueOf(effect.getAmount()));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            drawLabel(canvas, string, position.getX(), (position.getY() - 40.0d) - (boardTime * 40.0d), LABEL_RED);
        }
        CuttingFeedback feedback = fishCuttingSession.getFeedback();
        double boardTime2 = feedback != null ? fishCuttingSession.getBoardTime() - feedback.getTime() : Double.POSITIVE_INFINITY;
        if (feedback != null && boardTime2 < 1.1d) {
            int i3 = WhenMappings.$EnumSwitchMapping$0[feedback.getType().ordinal()];
            if (i3 == 1) {
                str = this.perfectText;
            } else if (i3 == 2) {
                str = this.crookedText;
            } else if (i3 != 3) {
                throw new NoWhenBranchMatchedException();
            } else {
                String string2 = getContext().getString(R.string.fish_cutting_accuracy, Integer.valueOf(feedback.getValue()));
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                str = string2.toUpperCase(getLocale());
                Intrinsics.checkNotNullExpressionValue(str, "toUpperCase(...)");
            }
            drawLabel(canvas, str, feedback.getPosition().getX(), (feedback.getPosition().getY() - 40.0d) - (boardTime2 * 40.0d), YELLOW);
        }
        canvas.restore();
    }

    private final void drawLabel(Canvas canvas, String str, double d, double d2, int i) {
        this.labelPaint.setTextSize(22.0f);
        this.labelPaint.setColor(i);
        canvas.drawText(str, (float) d, (float) d2, this.labelPaint);
    }

    static void drawFish$default(FishBoardView fishBoardView, Canvas canvas, FishCuttingSession fishCuttingSession, double d, double d2, double d3, double d4, Double d5, Double d6, double d7, int i, Object obj) {
        fishBoardView.drawFish(canvas, fishCuttingSession, d, d2, d3, d4, (i & 64) != 0 ? null : d5, (i & 128) != 0 ? null : d6, (i & 256) != 0 ? 1.0d : d7);
    }

    private final void drawFish(Canvas canvas, FishCuttingSession fishCuttingSession, double d, double d2, double d3, double d4, Double d5, Double d6, double d7) {
        float f;
        int[] iArr;
        int i;
        Bitmap bitmap = this.fishBitmap;
        if (bitmap == null) {
            return;
        }
        FishMeta meta = fishCuttingSession.getMeta();
        float f2 = (float) d4;
        float f3 = (float) ((-meta.getAxis()) * d4);
        float ar = ((float) (meta.getAr() * d4)) + f3;
        canvas.save();
        canvas.translate((float) d, (float) d2);
        canvas.rotate((float) Math.toDegrees(d3));
        if (d5 != null && d6 != null) {
            canvas.clipRect((float) d5.doubleValue(), -f2, (float) d6.doubleValue(), f2);
        }
        Bitmap bitmap2 = this.fishShadow;
        if (bitmap2 != null) {
            canvas.save();
            canvas.translate((float) (Math.sin(d3) * 10.0d), (float) (Math.cos(d3) * 10.0d));
            canvas.scale(-1.0f, (float) d7);
            float width = f2 / bitmap.getWidth();
            float height = (ar - f3) / bitmap.getHeight();
            float f4 = (-f2) / 2.0f;
            f = 2.0f;
            this.rect.set((this.shadowOffset[0] * width) + f4, (iArr[1] * height) + f3, f4 + ((i + bitmap2.getWidth()) * width), ((this.shadowOffset[1] + bitmap2.getHeight()) * height) + f3);
            canvas.drawBitmap(bitmap2, (Rect) null, this.rect, this.shadowPaint);
            canvas.restore();
        } else {
            f = 2.0f;
        }
        canvas.scale(-1.0f, (float) d7);
        this.rect.set((-f2) / f, f3, f2 / f, ar);
        canvas.drawBitmap(bitmap, (Rect) null, this.rect, this.bitmapPaint);
        canvas.restore();
    }

    private final void drawHead(Canvas canvas, FishCuttingSession fishCuttingSession, HeadStage headStage) {
        FishProfile fishProfile;
        for (FishPiece fishPiece : headStage.getPieces()) {
            drawFish$default(this, canvas, fishCuttingSession, fishPiece.getX(), fishPiece.getY(), fishPiece.getRotation(), fishPiece.getLength(), Double.valueOf(fishPiece.getX0()), Double.valueOf(fishPiece.getX1()), FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 256, null);
        }
        TossedFish fish = headStage.getFish();
        if (fish != null) {
            double d = (-fish.getLength()) / 2.0d;
            double length = fish.getLength() / 2.0d;
            for (CutLine cutLine : fish.getLines()) {
                if (cutLine.getCut() && cutLine.getX() < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    d = cutLine.getX();
                }
                if (cutLine.getCut() && cutLine.getX() > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    length = cutLine.getX();
                }
            }
            drawFish$default(this, canvas, fishCuttingSession, fish.getX(), fish.getY(), fish.getRotation(), fish.getLength(), Double.valueOf(d), Double.valueOf(length), FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 256, null);
            ArrayList<CutLine> arrayList = new ArrayList();
            for (Object obj : fish.getLines()) {
                if (!((CutLine) obj).getCut()) {
                    arrayList.add(obj);
                }
            }
            for (CutLine cutLine2 : arrayList) {
                fishProfile = CutGeometry.INSTANCE.fishProfile(fishCuttingSession.getMeta(), fish.getLength(), cutLine2.getX(), (r18 & 8) != 0 ? 1.0d : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
                double halfHeight = (fishProfile.getHalfHeight() * 1.9d) + 24.0d;
                TossedFish tossedFish = fish;
                BoardPoint worldPoint = CutGeometry.INSTANCE.toWorldPoint(tossedFish, cutLine2.getX(), fishProfile.getMiddle() - halfHeight);
                BoardPoint worldPoint2 = CutGeometry.INSTANCE.toWorldPoint(tossedFish, cutLine2.getX(), fishProfile.getMiddle() + halfHeight);
                glowLine(canvas, worldPoint.getX(), worldPoint.getY(), worldPoint2.getX(), worldPoint2.getY(), GOLD, 6.0f, true);
            }
        }
        for (Obstacle obstacle : headStage.getObstacles()) {
            Bitmap bitmap = obstacle.getType() == ObstacleType.HOOK ? this.hookBitmap : this.iceBitmap;
            float radius = (float) obstacle.getRadius();
            if (bitmap != null) {
                canvas.save();
                canvas.translate((float) obstacle.getX(), (float) obstacle.getY());
                canvas.rotate((float) Math.toDegrees(obstacle.getRotation()));
                this.bitmapPaint.setAlpha(obstacle.getHit() ? 102 : 255);
                float f = (-radius) * 1.25f;
                float f2 = 1.25f * radius;
                this.rect.set(f, f, f2, f2);
                canvas.drawBitmap(bitmap, (Rect) null, this.rect, this.bitmapPaint);
                this.bitmapPaint.setAlpha(255);
                canvas.restore();
            }
            if (!obstacle.getHit()) {
                this.stroke.setColor(DANGER);
                this.stroke.setStrokeWidth(3.0f);
                this.stroke.setStrokeCap(Paint.Cap.BUTT);
                this.stroke.setPathEffect(this.obstacleDash);
                canvas.drawCircle((float) obstacle.getX(), (float) obstacle.getY(), radius + 6.0f, this.stroke);
                this.stroke.setPathEffect(null);
            }
        }
    }

    private final void drawBelly(Canvas canvas, FishCuttingSession fishCuttingSession, BellyStage bellyStage) {
        BellyCutPoint bellyCutPoint;
        int i;
        int i2;
        int i3;
        List<BellyCutPoint> list;
        double boardTime = fishCuttingSession.getBoardTime();
        double sway = bellyStage.sway(boardTime);
        canvas.save();
        canvas.clipRect((float) bellyStage.getClipLeft(), 0.0f, (float) (bellyStage.getClipLeft() + bellyStage.getClipWidth()), BOARD_H);
        drawFish$default(this, canvas, fishCuttingSession, bellyStage.getOrigin().getX(), bellyStage.getOrigin().getY() + sway, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, bellyStage.getLength(), null, null, bellyStage.getScaleY(), 192, null);
        canvas.restore();
        this.path.reset();
        int i4 = 0;
        for (Object obj : bellyStage.getPath()) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            BoardPoint boardPoint = (BoardPoint) obj;
            float x = (float) boardPoint.getX();
            float y = (float) (boardPoint.getY() + sway);
            Path path = this.path;
            if (i4 == 0) {
                path.moveTo(x, y);
            } else {
                path.lineTo(x, y);
            }
            i4 = i5;
        }
        this.stroke.setColor(PATH_DASH);
        this.stroke.setStrokeWidth(2.5f);
        this.stroke.setStrokeCap(Paint.Cap.BUTT);
        this.stroke.setPathEffect(this.pathDash);
        canvas.drawPath(this.path, this.stroke);
        this.stroke.setPathEffect(null);
        List<BellyCutPoint> cutLines = bellyStage.getCutLines();
        int size = cutLines.size();
        int i6 = 1;
        while (i6 < size) {
            BellyCutPoint bellyCutPoint2 = cutLines.get(i6 - 1);
            if (bellyCutPoint2 == null || (bellyCutPoint = cutLines.get(i6)) == null) {
                list = cutLines;
                i2 = size;
                i3 = i6;
            } else {
                if (bellyCutPoint.getAccuracy() > 0.8d) {
                    i = GREEN;
                } else {
                    i = bellyCutPoint.getAccuracy() > 0.45d ? YELLOW : LABEL_RED;
                }
                i2 = size;
                i3 = i6;
                list = cutLines;
                glowLine$default(this, canvas, bellyCutPoint2.getX(), bellyCutPoint2.getY(), bellyCutPoint.getX(), bellyCutPoint.getY(), i, 5.0f, false, 128, null);
            }
            i6 = i3 + 1;
            size = i2;
            cutLines = list;
        }
        ArrayList<BileSpot> arrayList = new ArrayList();
        for (Object obj2 : bellyStage.getSpots()) {
            if (!((BileSpot) obj2).getHit()) {
                arrayList.add(obj2);
            }
        }
        for (BileSpot bileSpot : arrayList) {
            drawDangerIcon(canvas, (float) bileSpot.getX(), (float) (bileSpot.getY() + sway));
        }
        BoardPoint pointAt = bellyStage.pointAt(bellyStage.getPath().size() - 1, boardTime);
        this.stroke.setColor(GREEN);
        this.stroke.setStrokeWidth(3.0f);
        canvas.drawCircle((float) pointAt.getX(), (float) pointAt.getY(), 12.5f, this.stroke);
        BoardPoint pointAt2 = bellyStage.pointAt(bellyStage.getCutIndex(), boardTime);
        float x2 = (float) pointAt2.getX();
        float y2 = (float) pointAt2.getY();
        this.fill.setColor(HALO);
        canvas.drawCircle(x2, y2, 22.0f, this.fill);
        this.stroke.setColor(HALO_RIM);
        this.stroke.setStrokeWidth(2.0f);
        canvas.drawCircle(x2, y2, 21.0f, this.stroke);
        canvas.save();
        canvas.translate(x2, y2);
        this.fill.setShader(this.pointGlow);
        canvas.drawCircle(0.0f, 0.0f, 32.0f, this.fill);
        this.fill.setShader(null);
        this.fill.setColor(POINT);
        canvas.drawCircle(0.0f, 0.0f, 12.0f, this.fill);
        this.stroke.setColor(POINT_RIM);
        this.stroke.setStrokeWidth(1.0f);
        canvas.drawCircle(0.0f, 0.0f, 11.5f, this.stroke);
        canvas.restore();
        this.labelPaint.setTextSize(14.0f);
        this.labelPaint.setColor(-1);
        canvas.drawText(bellyStage.getCutIndex() > 0 ? this.continueHere : this.startHere, x2, y2 - 26.0f, this.labelPaint);
    }

    private final void drawDangerIcon(Canvas canvas, float f, float f2) {
        canvas.save();
        canvas.translate(f, f2);
        this.fill.setShader(this.dangerGlow);
        canvas.drawCircle(0.0f, 0.0f, 34.0f, this.fill);
        this.fill.setShader(null);
        this.fill.setColor(BILE);
        canvas.drawCircle(0.0f, 0.0f, 16.0f, this.fill);
        this.stroke.setColor(BILE_CROSS);
        this.stroke.setStrokeWidth(3.0f);
        this.stroke.setStrokeCap(Paint.Cap.ROUND);
        canvas.drawLine(-7.0f, -7.0f, 7.0f, 7.0f, this.stroke);
        canvas.drawLine(-7.0f, 7.0f, 7.0f, -7.0f, this.stroke);
        this.stroke.setStrokeCap(Paint.Cap.BUTT);
        canvas.restore();
    }

    private final void drawRoe(Canvas canvas, FishCuttingSession fishCuttingSession, RoeStage roeStage) {
        double phaseTime;
        Bitmap bitmap;
        int i;
        Canvas canvas2 = canvas;
        RoeSac sac = roeStage.getSac();
        RoeJar jar = roeStage.getJar();
        List<RoeFilm> films = roeStage.getFilms();
        canvas2.save();
        canvas2.clipRect((float) roeStage.getClipLeft(), 0.0f, (float) (roeStage.getClipLeft() + roeStage.getClipWidth()), BOARD_H);
        drawFish$default(this, canvas2, fishCuttingSession, roeStage.getOrigin().getX(), roeStage.getOrigin().getY(), FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, roeStage.getLength(), null, null, roeStage.getScaleY(), 192, null);
        FishBoardView fishBoardView = this;
        canvas2.restore();
        float length = (float) (roeStage.getLength() * 0.185d);
        float radiusY = (float) (sac.getRadiusY() * 1.3d);
        fishBoardView.rect.set(((float) sac.getHomeX()) - length, ((float) sac.getHomeY()) - radiusY, ((float) sac.getHomeX()) + length, ((float) sac.getHomeY()) + radiusY);
        fishBoardView.fill.setColor(OPENING);
        canvas2.drawOval(fishBoardView.rect, fishBoardView.fill);
        fishBoardView.stroke.setColor(FLESH);
        fishBoardView.stroke.setStrokeWidth(8.0f);
        canvas2.drawOval(fishBoardView.rect, fishBoardView.stroke);
        float x = (float) jar.getX();
        float y = (float) jar.getY();
        float radius = (float) jar.getRadius();
        Bitmap bitmap2 = fishBoardView.jarBitmap;
        if (bitmap2 != null) {
            float f = 0.75f * radius;
            fishBoardView.rect.set(x - f, y - f, x + f, f + y);
            canvas2.drawBitmap(bitmap2, (Rect) null, fishBoardView.rect, fishBoardView.bitmapPaint);
        }
        int i2 = WhenMappings.$EnumSwitchMapping$1[fishCuttingSession.getPhase().ordinal()];
        if (i2 != 1) {
            phaseTime = i2 != 2 ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : 1.0d;
        } else {
            phaseTime = 1.0d - (fishCuttingSession.getPhaseTime() / 1.6d);
        }
        if ((fishCuttingSession.getPhase() == GamePhase.POURING || fishCuttingSession.getPhase() == GamePhase.SUCCESS) && (bitmap = fishBoardView.eggBitmap) != null) {
            int floor = (int) Math.floor(Math.min(1.0d, 1.4d * phaseTime) * (3.0d + (fishCuttingSession.getQuality() / 25.0d)));
            float f2 = 0.17f * radius;
            for (int i3 = 0; i3 < floor; i3++) {
                int i4 = 0;
                while (i4 < 8) {
                    float f3 = (x - (0.55f * radius)) + (i4 * radius * 0.14f);
                    float f4 = ((0.48f * radius) + y) - ((i3 * radius) * 0.13f);
                    fishBoardView.rect.set(f3, f4, f3 + f2, f4 + f2);
                    canvas2.drawBitmap(bitmap, (Rect) null, fishBoardView.rect, fishBoardView.bitmapPaint);
                    i4++;
                    radius = radius;
                }
            }
        }
        float f5 = radius;
        List<RoeFilm> list = films;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (RoeFilm roeFilm : list) {
                if (!roeFilm.getCut()) {
                    break;
                }
            }
        }
        if (fishCuttingSession.getPhase() == GamePhase.PLAYING) {
            fishBoardView.stroke.setColor(GREEN);
            fishBoardView.stroke.setStrokeWidth(4.0f);
            fishBoardView.stroke.setPathEffect(fishBoardView.jarDash);
            canvas2.drawCircle(x, y, f5 + 18.0f, fishBoardView.stroke);
            fishBoardView.stroke.setPathEffect(null);
        }
        Bitmap bitmap3 = fishBoardView.sacBitmap;
        if (bitmap3 != null) {
            double min = 1.0d - Math.min(1.0d, phaseTime * 2.0d);
            double d = 1.0d - min;
            double x2 = sac.getX() + ((jar.getX() - sac.getX()) * d);
            double y2 = sac.getY() + (((jar.getY() - (jar.getRadius() * 0.7d)) - sac.getY()) * d);
            float radiusX = (float) (sac.getRadiusX() * 2.3d * min);
            if (radiusX > 0.0f) {
                float height = (bitmap3.getHeight() * radiusX) / bitmap3.getWidth();
                float squish = (float) (sac.getSquish() + (sac.getWobble() * 0.5d));
                float degrees = (float) Math.toDegrees(sac.getAngle());
                canvas2.save();
                canvas2.translate((float) x2, (float) y2);
                canvas2.rotate(degrees);
                canvas2.scale(1.0f + squish, 1.0f - (squish * 0.6f));
                canvas2.rotate(-degrees);
                fishBoardView.rect.set((-radiusX) / 2.0f, (-height) / 2.0f, radiusX / 2.0f, height / 2.0f);
                canvas2.drawBitmap(bitmap3, (Rect) null, fishBoardView.rect, fishBoardView.bitmapPaint);
                canvas2.restore();
            }
        }
        if (sac.getGrabbed() || sac.getTension() > 1.0d) {
            float radiusX2 = (float) (sac.getRadiusX() + 24.0d);
            float x3 = (float) sac.getX();
            float y3 = (float) sac.getY();
            fishBoardView.stroke.setStrokeWidth(7.0f);
            fishBoardView.stroke.setColor(TENSION_TRACK);
            canvas2.drawCircle(x3, y3, radiusX2, fishBoardView.stroke);
            if (sac.getTension() >= 75.0d) {
                i = LABEL_RED;
            } else {
                i = sac.getTension() >= 45.0d ? YELLOW : GREEN;
            }
            int i5 = i;
            fishBoardView.stroke.setColor(i5);
            float f6 = y3 - radiusX2;
            fishBoardView.rect.set(x3 - radiusX2, f6, x3 + radiusX2, y3 + radiusX2);
            canvas.drawArc(fishBoardView.rect, -90.0f, (float) ((360.0d * sac.getTension()) / 100.0d), false, fishBoardView.stroke);
            canvas2 = canvas;
            fishBoardView.labelPaint.setTextSize(13.0f);
            fishBoardView.labelPaint.setColor(i5);
            String string = fishBoardView.getContext().getString(R.string.fish_cutting_tension, Integer.valueOf(MathKt.roundToInt(sac.getTension())));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String upperCase = string.toUpperCase(fishBoardView.getLocale());
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            canvas2.drawText(upperCase, x3, f6 - 14.0f, fishBoardView.labelPaint);
        }
        ArrayList<RoeFilm> arrayList = new ArrayList();
        for (Object obj : list) {
            if (!((RoeFilm) obj).getCut()) {
                arrayList.add(obj);
            }
        }
        for (RoeFilm roeFilm2 : arrayList) {
            glowLine$default(this, canvas2, roeFilm2.getStart().getX(), roeFilm2.getStart().getY(), roeFilm2.getEnd().getX(), roeFilm2.getEnd().getY(), -1, 3.0f, false, 128, null);
            this.fill.setColor(GOLD);
            canvas2.drawCircle((float) ((roeFilm2.getStart().getX() + roeFilm2.getEnd().getX()) / 2.0d), (float) ((roeFilm2.getStart().getY() + roeFilm2.getEnd().getY()) / 2.0d), 6.0f, this.fill);
            fishBoardView = this;
        }
        FishBoardView fishBoardView2 = fishBoardView;
        Bitmap bitmap4 = fishBoardView2.eggBitmap;
        if (bitmap4 != null) {
            for (RoeEgg roeEgg : roeStage.getEggs()) {
                fishBoardView2.rect.set(((float) roeEgg.getX()) - 5.0f, ((float) roeEgg.getY()) - 5.0f, ((float) roeEgg.getX()) + 5.0f, ((float) roeEgg.getY()) + 5.0f);
                canvas2.drawBitmap(bitmap4, (Rect) null, fishBoardView2.rect, fishBoardView2.bitmapPaint);
            }
        }
    }

    private final void drawOverlays(Canvas canvas, FishCuttingSession fishCuttingSession) {
        String str;
        int i = WhenMappings.$EnumSwitchMapping$1[fishCuttingSession.getPhase().ordinal()];
        if (i == 3) {
            int number = fishCuttingSession.getStage().getNumber() - 1;
            String string = getContext().getString(R.string.fish_cutting_banner_title, Integer.valueOf(fishCuttingSession.getStage().getNumber()), this.stageNames.get(number));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String upperCase = string.toUpperCase(getLocale());
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            drawBanner(canvas, upperCase, this.stageHints.get(number));
        } else if (i == 4) {
            drawBanner(canvas, this.noRoe, null);
        }
        RoeStage roeStage = fishCuttingSession.getRoeStage();
        if (fishCuttingSession.getStage() != FishStage.ROE || roeStage == null || fishCuttingSession.getPhase() == GamePhase.START || fishCuttingSession.getPhase() == GamePhase.SUCCESS) {
            return;
        }
        List<RoeFilm> films = roeStage.getFilms();
        int i2 = 0;
        if (!(films instanceof Collection) || !films.isEmpty()) {
            for (RoeFilm roeFilm : films) {
                if (!roeFilm.getCut() && (i2 = i2 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        if (i2 > 0) {
            String string2 = getContext().getString(R.string.fish_cutting_membranes_left, Integer.valueOf(i2));
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            str = string2.toUpperCase(getLocale());
            Intrinsics.checkNotNullExpressionValue(str, "toUpperCase(...)");
        } else {
            str = this.dragToJar;
        }
        this.headingPaint.setTextSize(15.0f);
        Paint paint = this.headingPaint;
        float f = BOARD_W;
        fitText(paint, str, f - 40.0f);
        canvas.drawText(str, f / 2.0f, (BOARD_H - 28.0f) - this.headingPaint.descent(), this.headingPaint);
    }

    private final void drawBanner(Canvas canvas, String str, String str2) {
        float f = BOARD_H * 0.4f;
        this.fill.setColor(BANNER);
        float f2 = BOARD_W;
        canvas.drawRect(0.0f, f - 52.0f, f2, f + 52.0f, this.fill);
        this.headingPaint.setTextSize(46.0f);
        fitText(this.headingPaint, str, f2 - 40.0f);
        float descent = this.headingPaint.descent() - this.headingPaint.ascent();
        Paint paint = this.headingPaint;
        if (str2 == null) {
            canvas.drawText(str, f2 / 2.0f, f - ((paint.descent() + this.headingPaint.ascent()) / 2.0f), this.headingPaint);
            return;
        }
        float ascent = paint.ascent();
        float textSize = this.headingPaint.getTextSize();
        this.headingPaint.setTextSize(18.0f);
        fitText(this.headingPaint, str2, f2 - 40.0f);
        float descent2 = f - (((descent + 4.0f) + (this.headingPaint.descent() - this.headingPaint.ascent())) / 2.0f);
        canvas.drawText(str2, f2 / 2.0f, ((descent + descent2) + 4.0f) - this.headingPaint.ascent(), this.headingPaint);
        this.headingPaint.setTextSize(textSize);
        canvas.drawText(str, f2 / 2.0f, descent2 - ascent, this.headingPaint);
    }

    private final void fitText(Paint paint, String str, float f) {
        float measureText = paint.measureText(str);
        if (measureText > f) {
            paint.setTextSize((paint.getTextSize() * f) / measureText);
        }
    }

    static void glowLine$default(FishBoardView fishBoardView, Canvas canvas, double d, double d2, double d3, double d4, int i, float f, boolean z, int i2, Object obj) {
        fishBoardView.glowLine(canvas, d, d2, d3, d4, i, f, (i2 & 128) != 0 ? false : z);
    }

    private final void glowLine(Canvas canvas, double d, double d2, double d3, double d4, int i, float f, boolean z) {
        this.stroke.setStrokeCap(Paint.Cap.ROUND);
        this.stroke.setPathEffect(z ? this.lineDash : null);
        this.stroke.setColor(withAlpha(i, (Color.alpha(i) / 255.0f) * 0.35f));
        this.stroke.setStrokeWidth(10.0f + f);
        float f2 = (float) d;
        float f3 = (float) d2;
        float f4 = (float) d3;
        float f5 = (float) d4;
        canvas.drawLine(f2, f3, f4, f5, this.stroke);
        this.stroke.setColor(i);
        this.stroke.setStrokeWidth(f);
        canvas.drawLine(f2, f3, f4, f5, this.stroke);
        this.stroke.setPathEffect(null);
        this.stroke.setStrokeCap(Paint.Cap.BUTT);
    }

    private final int withAlpha(int i, float f) {
        return Color.argb(MathKt.roundToInt(RangesKt.coerceIn(f, 0.0f, 1.0f) * 255.0f), Color.red(i), Color.green(i), Color.blue(i));
    }

    private final Bitmap decode(int i) {
        Object m9987constructorimpl;
        try {
            Result.Companion companion = Result.Companion;
            FishBoardView fishBoardView = this;
            m9987constructorimpl = Result.m9987constructorimpl(BitmapFactory.decodeResource(getResources(), i));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            m9987constructorimpl = Result.m9987constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9993isFailureimpl(m9987constructorimpl)) {
            m9987constructorimpl = null;
        }
        return (Bitmap) m9987constructorimpl;
    }

    private final int fishDrawable(String str) {
        switch (str.hashCode()) {
            case -1333455127:
                if (str.equals("otboynik")) {
                    return R.drawable.fish_cutting_fish_otboynik;
                }
                break;
            case -1138733447:
                if (str.equals("kaluga")) {
                    return R.drawable.fish_cutting_fish_kaluga;
                }
                break;
            case -1120228400:
                if (str.equals("kumzha")) {
                    return R.drawable.fish_cutting_fish_kumzha;
                }
                break;
            case -1106214285:
                if (str.equals("leshch")) {
                    return R.drawable.fish_cutting_fish_leshch;
                }
                break;
            case -1078244440:
                if (str.equals("farmila")) {
                    return R.drawable.fish_cutting_fish_farmila;
                }
                break;
            case -1077395439:
                if (str.equals("meyson")) {
                    return R.drawable.fish_cutting_fish_meyson;
                }
                break;
            case -1063035991:
                if (str.equals("muksun")) {
                    return R.drawable.fish_cutting_fish_muksun;
                }
                break;
            case -995598666:
                if (str.equals("paliya")) {
                    return R.drawable.fish_cutting_fish_paliya;
                }
                break;
            case -991889947:
                if (str.equals("pelyad")) {
                    return R.drawable.fish_cutting_fish_pelyad;
                }
                break;
            case -253135510:
                if (str.equals("ryapushka")) {
                    return R.drawable.fish_cutting_fish_ryapushka;
                }
                break;
            case 3122114:
                if (str.equals("ersh")) {
                    return R.drawable.fish_cutting_fish_ersh;
                }
                break;
            case 3415285:
                if (str.equals("omul")) {
                    return R.drawable.fish_cutting_fish_omul;
                }
                break;
            case 79271206:
                if (str.equals("sakhalinskiy_taymen")) {
                    return R.drawable.fish_cutting_fish_sakhalinskiy_taymen;
                }
                break;
            case 102232813:
                if (str.equals("konor")) {
                    return R.drawable.fish_cutting_fish_konor;
                }
                break;
            case 102858417:
                if (str.equals("lenok")) {
                    return R.drawable.fish_cutting_fish_lenok;
                }
                break;
            case 103660780:
                if (str.equals("malma")) {
                    return R.drawable.fish_cutting_fish_malma;
                }
                break;
            case 104703465:
                if (str.equals("nelma")) {
                    return R.drawable.fish_cutting_fish_nelma;
                }
                break;
            case 110716703:
                if (str.equals("tugun")) {
                    return R.drawable.fish_cutting_fish_tugun;
                }
                break;
            case 382970661:
                if (str.equals("gustera")) {
                    return R.drawable.fish_cutting_fish_gustera;
                }
                break;
            case 742262976:
                if (str.equals("cheater")) {
                    return R.drawable.fish_cutting_fish_cheater;
                }
                break;
            case 742549660:
                if (str.equals("chekhon")) {
                    return R.drawable.fish_cutting_fish_chekhon;
                }
                break;
            case 1520343662:
                if (str.equals("belorybitsa")) {
                    return R.drawable.fish_cutting_fish_belorybitsa;
                }
                break;
            case 1527880729:
                if (str.equals("krasnoperka")) {
                    return R.drawable.fish_cutting_fish_krasnoperka;
                }
                break;
            case 1726232725:
                if (str.equals("koryushka")) {
                    return R.drawable.fish_cutting_fish_koryushka;
                }
                break;
        }
        return R.drawable.fish_cutting_fish_golavl;
    }

    private final Integer sacDrawable(FishRoe fishRoe) {
        int i = WhenMappings.$EnumSwitchMapping$2[fishRoe.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return null;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                return Integer.valueOf(R.drawable.fish_cutting_sac_gold);
            }
            return Integer.valueOf(R.drawable.fish_cutting_sac_black);
        }
        return Integer.valueOf(R.drawable.fish_cutting_sac_red);
    }

    private final Integer eggDrawable(FishRoe fishRoe) {
        int i = WhenMappings.$EnumSwitchMapping$2[fishRoe.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return null;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                return Integer.valueOf(R.drawable.fish_cutting_egg_gold);
            }
            return Integer.valueOf(R.drawable.fish_cutting_egg_black);
        }
        return Integer.valueOf(R.drawable.fish_cutting_egg_red);
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b-\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u0007X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u0007X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u000e\u0010\f\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0012\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0017\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0011\u0010\u0019\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0011\u0010\u001b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0011\u0010\u001d\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0011\u0010\u001f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0014R\u0011\u0010!\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0014R\u0011\u0010#\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0014R\u0011\u0010%\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0014R\u0011\u0010'\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0014R\u0011\u0010)\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0014R\u0011\u0010+\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u0014R\u0011\u0010-\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u0014R\u0011\u0010/\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u0014R\u0011\u00101\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\u0014R\u0011\u00103\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\u0014R\u0011\u00105\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b6\u0010\u0014R\u0011\u00107\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b8\u0010\u0014R\u0011\u00109\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b:\u0010\u0014¨\u0006;"}, d2 = {"Lcom/arizonagames/feature/minigames/fishcutting/ui/FishBoardView$Companion;", "", "<init>", "()V", "NO_POINTER", "", "BOARD_W", "", "getBOARD_W", "()F", "BOARD_H", "getBOARD_H", "BOARD_CORNER", "SHADOW_OFFSET", "", "SHADOW_SIGMA", "GLOW_WIDTH", "GLOW_ALPHA", "GREEN", "getGREEN", "()I", "YELLOW", "getYELLOW", "LABEL_RED", "getLABEL_RED", "DANGER", "getDANGER", "GOLD", "getGOLD", "FLESH", "getFLESH", "OPENING", "getOPENING", "PATH_DASH", "getPATH_DASH", "TENSION_TRACK", "getTENSION_TRACK", "BANNER", "getBANNER", "BORDER", "getBORDER", "FISH_SHADOW", "getFISH_SHADOW", "BILE", "getBILE", "BILE_CROSS", "getBILE_CROSS", "DANGER_GLOW", "getDANGER_GLOW", "HALO", "getHALO", "HALO_RIM", "getHALO_RIM", "POINT", "getPOINT", "POINT_RIM", "getPOINT_RIM", "POINT_GLOW", "getPOINT_GLOW", "fish-cutting"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final float getBOARD_W() {
            return FishBoardView.BOARD_W;
        }

        public final float getBOARD_H() {
            return FishBoardView.BOARD_H;
        }

        public final int getGREEN() {
            return FishBoardView.GREEN;
        }

        public final int getYELLOW() {
            return FishBoardView.YELLOW;
        }

        public final int getLABEL_RED() {
            return FishBoardView.LABEL_RED;
        }

        public final int getDANGER() {
            return FishBoardView.DANGER;
        }

        public final int getGOLD() {
            return FishBoardView.GOLD;
        }

        public final int getFLESH() {
            return FishBoardView.FLESH;
        }

        public final int getOPENING() {
            return FishBoardView.OPENING;
        }

        public final int getPATH_DASH() {
            return FishBoardView.PATH_DASH;
        }

        public final int getTENSION_TRACK() {
            return FishBoardView.TENSION_TRACK;
        }

        public final int getBANNER() {
            return FishBoardView.BANNER;
        }

        public final int getBORDER() {
            return FishBoardView.BORDER;
        }

        public final int getFISH_SHADOW() {
            return FishBoardView.FISH_SHADOW;
        }

        public final int getBILE() {
            return FishBoardView.BILE;
        }

        public final int getBILE_CROSS() {
            return FishBoardView.BILE_CROSS;
        }

        public final int getDANGER_GLOW() {
            return FishBoardView.DANGER_GLOW;
        }

        public final int getHALO() {
            return FishBoardView.HALO;
        }

        public final int getHALO_RIM() {
            return FishBoardView.HALO_RIM;
        }

        public final int getPOINT() {
            return FishBoardView.POINT;
        }

        public final int getPOINT_RIM() {
            return FishBoardView.POINT_RIM;
        }

        public final int getPOINT_GLOW() {
            return FishBoardView.POINT_GLOW;
        }
    }
}

package com.arizonagames.feature.minigames.fishinggame.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.content.res.ResourcesCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.arizona.launcher.UpdateServiceContract;
import com.arizonagames.feature.arizona.newyearmail.NewYearMailProtocol;
import com.arizonagames.feature.minigames.fishinggame.model.FishingColor;
import com.arizonagames.feature.minigames.fishinggame.model.FishingFeedback;
import com.arizonagames.feature.minigames.fishinggame.model.FishingFlash;
import com.arizonagames.feature.minigames.fishinggame.model.FishingGame;
import com.arizonagames.feature.minigames.fishinggame.model.FishingZone;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.random.Random;
import kotlin.ranges.RangesKt;
import ru.mrlargha.commonui.R;
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0000\u0018\u0000 W2\u00020\u0001:\u0001WB!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u001a\u0002\b\b¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-H\u0014J2\u0010.\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010/\u001a\u00020)2\u0006\u00100\u001a\u00020)2\u0006\u00101\u001a\u00020)2\b\u00102\u001a\u0004\u0018\u00010\nH\u0002J0\u00103\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010/\u001a\u00020)2\u0006\u00100\u001a\u00020)2\u0006\u00101\u001a\u00020)2\u0006\u00104\u001a\u00020)H\u0002J(\u00105\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010/\u001a\u00020)2\u0006\u00100\u001a\u00020)2\u0006\u00101\u001a\u00020)H\u0002J$\u00106\u001a\u00020+*\u00020-2\u0006\u00100\u001a\u00020)2\u0006\u00101\u001a\u00020)2\u0006\u00107\u001a\u00020)H\u0002J:\u00108\u001a\u00020#2\u0006\u0010/\u001a\u00020)2\u0006\u00100\u001a\u00020)2\u0006\u00101\u001a\u00020)2\u0006\u00109\u001a\u00020)2\u0006\u0010:\u001a\u00020)2\b\b\u0002\u0010;\u001a\u00020)H\u0002J\u0018\u0010<\u001a\u00020)2\u0006\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020@H\u0002JH\u0010A\u001a\u00020#2\u0006\u0010,\u001a\u00020-2\u0006\u0010/\u001a\u00020)2\u0006\u00100\u001a\u00020)2\u0006\u00101\u001a\u00020)2\u0006\u0010=\u001a\u00020>2\u0006\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020)2\u0006\u0010?\u001a\u00020@H\u0002J@\u0010E\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010/\u001a\u00020)2\u0006\u00100\u001a\u00020)2\u0006\u00101\u001a\u00020)2\u0006\u0010=\u001a\u00020>2\u0006\u0010D\u001a\u00020)2\u0006\u0010?\u001a\u00020@H\u0002J0\u0010F\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010/\u001a\u00020)2\u0006\u00100\u001a\u00020)2\u0006\u00101\u001a\u00020)2\u0006\u00102\u001a\u00020\nH\u0002J(\u0010G\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010/\u001a\u00020)2\u0006\u00100\u001a\u00020)2\u0006\u00102\u001a\u00020\nH\u0002J@\u0010H\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010I\u001a\u00020\u00162\u0006\u0010J\u001a\u00020)2\u0006\u0010K\u001a\u00020)2\u0006\u0010L\u001a\u00020)2\u0006\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020)H\u0002J\u0010\u0010M\u001a\u00020\u00162\u0006\u0010N\u001a\u00020OH\u0002J\u0010\u0010P\u001a\u00020\u00162\u0006\u0010Q\u001a\u00020@H\u0002J \u0010&\u001a\u00020R2\u0006\u0010/\u001a\u00020)2\u0006\u00100\u001a\u00020)2\u0006\u00101\u001a\u00020)H\u0002J:\u0010S\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010/\u001a\u00020)2\u0006\u00100\u001a\u00020)2\u0006\u00101\u001a\u00020)2\b\u00102\u001a\u0004\u0018\u00010\n2\u0006\u0010T\u001a\u00020UH\u0002J(\u0010V\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010/\u001a\u00020)2\u0006\u00100\u001a\u00020)2\u0006\u00101\u001a\u00020)H\u0002R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006X"}, d2 = {"Lcom/arizonagames/feature/minigames/fishinggame/ui/FishingGaugeView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lkotlin/jvm/JvmOverloads;", "game", "Lcom/arizonagames/feature/minigames/fishinggame/model/FishingGame;", "getGame", "()Lcom/arizonagames/feature/minigames/fishinggame/model/FishingGame;", "setGame", "(Lcom/arizonagames/feature/minigames/fishinggame/model/FishingGame;)V", "lineTarget", "Landroid/graphics/PointF;", "getLineTarget", "()Landroid/graphics/PointF;", "setLineTarget", "(Landroid/graphics/PointF;)V", "title", "", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "fill", "Landroid/graphics/Paint;", "stroke", "headingFont", "Landroid/graphics/Typeface;", "textPaint", "shadowPaint", "path", "Landroid/graphics/Path;", "rect", "Landroid/graphics/RectF;", "zoneShade", "Landroid/graphics/RadialGradient;", "shadeScale", "", "onDraw", "", "canvas", "Landroid/graphics/Canvas;", "drawPanel", CmcdData.STREAMING_FORMAT_SS, "cx", "cy", UpdateServiceContract.BundleKey.CURRENT, "drawTension", "tension", "drawTicks", "drawArcFill", "r", "sectorPath", TtmlNode.CENTER, "halfWidth", "grow", "halfWidthOf", "zone", "Lcom/arizonagames/feature/minigames/fishinggame/model/FishingZone;", "elapsed", "", "drawZone", "color", "", "alpha", "drawRed", "drawFlashes", "drawFeedback", "drawShadowedText", "text", "x", "baseline", "size", "feedbackText", "feedback", "Lcom/arizonagames/feature/minigames/fishinggame/model/FishingFeedback;", "meters", "value", "Landroid/graphics/Shader;", "drawLineAndRod", NewYearMailProtocol.DELIVERY_LOCKED, "", "drawReel", "Companion", "fishing-game"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class FishingGaugeView extends View {
    private static final float BEND_BASE = 0.026f;
    private static final float BEND_TENSION = 0.09f;
    private static final float BORDER_R = 517.0f;
    private static final float CENTER_X = 526.0f;
    private static final float CENTER_Y = 513.0f;
    private static final float COMBO_BASELINE = 345.0f;
    private static final float COMBO_SIZE = 29.20909f;
    private static final float FEEDBACK_BASELINE = 302.0f;
    private static final double FEEDBACK_FADE_SECONDS = 0.12d;
    private static final float FEEDBACK_SIZE = 48.109093f;
    private static final float FRAME_H = 567.0f;
    private static final double IDLE_AMPLITUDE = 76.0d;
    private static final float LOCKED_ALPHA = 0.35f;
    private static final float PANEL_R = 518.4f;
    private static final float PANEL_TAIL = 33.0f;
    private static final float PC_SCALE = 1.4727273f;
    private static final float ROD_R = 483.3f;
    private static final double SHAKE_STRENGTH = 18.0d;
    private static final float TENSION_R = 500.85f;
    private static final float TENSION_W = 9.45f;
    private static final float TITLE_BASELINE = 187.0f;
    private static final float TITLE_SIZE = 18.9f;
    private static final float TRACK_R = 477.9f;
    private static final float WARNING_BORDER_W = 5.890909f;
    private static final float ZONE_INNER = 386.6f;
    private static final float ZONE_OUTER = 473.0f;
    private final Paint fill;
    private FishingGame game;
    private final Typeface headingFont;
    private PointF lineTarget;
    private final Path path;
    private final RectF rect;
    private float shadeScale;
    private final Paint shadowPaint;
    private final Paint stroke;
    private final Paint textPaint;
    private String title;
    private RadialGradient zoneShade;
    public static final Companion Companion = new Companion(null);
    private static final int PANEL = Color.argb(235, 15, 15, 17);
    private static final int PANEL_SOLID = Color.rgb(15, 15, 17);
    private static final int BORDER = Color.argb(20, 255, 255, 255);
    private static final int TITLE = Color.argb(89, 255, 255, 255);
    private static final int TENSION_TRACK = Color.argb(15, 255, 255, 255);
    private static final int TRACK = Color.rgb(7, 7, 8);
    private static final int GREEN = Color.rgb((int) AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, 191, 44);
    private static final int CORE = Color.rgb(255, 180, 18);
    private static final int BLUE = Color.rgb(31, 77, 255);
    private static final int RED = Color.rgb(229, 23, 63);
    private static final int RED_STRIPE = Color.argb(90, 0, 0, 0);
    private static final int LINE = Color.argb(77, 255, 255, 255);
    private static final int LINE_DANGER = Color.rgb(229, 23, 63);
    private static final int ROD_OUTLINE = Color.rgb(11, 11, 13);
    private static final int ROD_GLOW = Color.argb(70, 255, 255, 255);
    private static final int ROD_LOCKED = Color.rgb(85, 85, 91);
    private static final int REEL_BODY = Color.rgb(28, 28, 32);
    private static final int REEL_BORDER = Color.argb(38, 255, 255, 255);
    private static final int REEL_HUB = Color.rgb(17, 17, 19);
    private static final int FEEDBACK_GREEN = Color.rgb(119, 255, 48);
    private static final int FEEDBACK_YELLOW = Color.rgb(255, 208, 47);
    private static final int FEEDBACK_BLUE = Color.rgb(56, 191, 255);
    private static final int FEEDBACK_RED = Color.rgb(255, 64, 87);
    private static final int FEEDBACK_MUTED = Color.rgb(198, 209, 196);
    private static final int COMBO = Color.rgb(90, 217, 122);

    public FishingGaugeView(Context context) {
        this(context, null, 2, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public FishingGaugeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Object m9987constructorimpl;
        Intrinsics.checkNotNullParameter(context, "context");
        this.title = "";
        this.fill = new Paint(1);
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.BUTT);
        this.stroke = paint;
        try {
            Result.Companion companion = Result.Companion;
            FishingGaugeView fishingGaugeView = this;
            m9987constructorimpl = Result.m9987constructorimpl(ResourcesCompat.getFont(context, R.font.heading_now_66_bold));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            m9987constructorimpl = Result.m9987constructorimpl(ResultKt.createFailure(th));
        }
        Typeface DEFAULT_BOLD = (Typeface) (Result.m9993isFailureimpl(m9987constructorimpl) ? null : m9987constructorimpl);
        if (DEFAULT_BOLD == null) {
            DEFAULT_BOLD = Typeface.DEFAULT_BOLD;
            Intrinsics.checkNotNullExpressionValue(DEFAULT_BOLD, "DEFAULT_BOLD");
        }
        this.headingFont = DEFAULT_BOLD;
        Paint paint2 = new Paint(1);
        paint2.setTextAlign(Paint.Align.CENTER);
        paint2.setTypeface(DEFAULT_BOLD);
        this.textPaint = paint2;
        Paint paint3 = new Paint(1);
        paint3.setTextAlign(Paint.Align.CENTER);
        paint3.setTypeface(DEFAULT_BOLD);
        this.shadowPaint = paint3;
        this.path = new Path();
        this.rect = new RectF();
    }

    public FishingGaugeView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    public final FishingGame getGame() {
        return this.game;
    }

    public final void setGame(FishingGame fishingGame) {
        this.game = fishingGame;
    }

    public final PointF getLineTarget() {
        return this.lineTarget;
    }

    public final void setLineTarget(PointF pointF) {
        this.lineTarget = pointF;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }

    @Override
    protected void onDraw(Canvas canvas) {
        FishingGame fishingGame;
        double d;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float height = getHeight() / FRAME_H;
        if (height <= 0.0f) {
            return;
        }
        float f = CENTER_X * height;
        float f2 = CENTER_Y * height;
        FishingGame fishingGame2 = this.game;
        double elapsed = fishingGame2 != null ? fishingGame2.getElapsed() : 0.0d;
        double coerceAtLeast = (fishingGame2 != null ? RangesKt.coerceAtLeast(fishingGame2.getShakeUntil() - fishingGame2.getElapsed(), (double) FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) : 0.0d) * SHAKE_STRENGTH * 1.4727272987365723d * height;
        canvas.save();
        if (coerceAtLeast > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            canvas.translate((float) (((Random.Default.nextDouble() * 2.0d) - 1.0d) * coerceAtLeast), (float) (coerceAtLeast * ((Random.Default.nextDouble() * 2.0d) - 1.0d)));
        }
        drawPanel(canvas, height, f, f2, fishingGame2);
        FishingGaugeView fishingGaugeView = this;
        Canvas canvas2 = canvas;
        fishingGaugeView.drawTension(canvas2, height, f, f2, fishingGame2 != null ? (float) fishingGame2.getTension() : 0.0f);
        fishingGaugeView.drawTicks(canvas2, height, f, f2);
        fishingGaugeView.fill.setShader(null);
        fishingGaugeView.fill.setColor(TRACK);
        fishingGaugeView.drawArcFill(canvas2, f, f2, TRACK_R * height);
        boolean z = fishingGame2 != null && fishingGame2.isLocked();
        if (fishingGame2 != null) {
            float f3 = z ? 0.35f : 1.0f;
            FishingZone blue = fishingGame2.getBlue();
            if (blue != null) {
                d = elapsed;
                fishingGaugeView.drawZone(canvas2, height, f, f2, blue, BLUE, f3 * ((float) RangesKt.coerceIn((blue.getExpires() - elapsed) / 0.5d, (double) FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 1.0d)), d);
            } else {
                d = elapsed;
            }
            fishingGaugeView = this;
            canvas2 = canvas;
            fishingGaugeView.drawZone(canvas2, height, f, f2, fishingGame2.getGreen(), GREEN, f3, d);
            fishingGaugeView.drawZone(canvas2, height, f, f2, fishingGame2.getYellow(), CORE, f3, d);
            FishingZone red = fishingGame2.getRed();
            if (red != null) {
                fishingGaugeView.drawRed(canvas2, height, f, f2, red, f3, d);
            }
            fishingGame = fishingGame2;
            fishingGaugeView.drawFlashes(canvas2, height, f, f2, fishingGame);
        } else {
            fishingGame = fishingGame2;
        }
        if (fishingGaugeView.title.length() > 0) {
            fishingGaugeView.textPaint.setTextSize(TITLE_SIZE * height);
            fishingGaugeView.textPaint.setColor(TITLE);
            canvas2.drawText(fishingGaugeView.title, f, TITLE_BASELINE * height, fishingGaugeView.textPaint);
        }
        if (fishingGame != null) {
            fishingGaugeView.drawFeedback(canvas2, height, f, fishingGame);
        }
        fishingGaugeView.drawLineAndRod(canvas2, height, f, f2, fishingGame, z);
        fishingGaugeView.drawReel(canvas2, height, f, f2);
        canvas2.restore();
    }

    private final void drawPanel(Canvas canvas, float f, float f2, float f3, FishingGame fishingGame) {
        float f4 = PANEL_R * f;
        this.path.reset();
        float f5 = f2 - f4;
        float f6 = f2 + f4;
        this.rect.set(f5, f3 - f4, f6, f4 + f3);
        Path path = this.path;
        float f7 = (PANEL_TAIL * f) + f3;
        path.moveTo(f5, f7);
        this.path.lineTo(f5, f3);
        this.path.arcTo(this.rect, 180.0f, 180.0f);
        this.path.lineTo(f6, f7);
        this.path.close();
        this.fill.setShader(null);
        this.fill.setColor(PANEL);
        canvas.drawPath(this.path, this.fill);
        boolean z = false;
        if (fishingGame != null && fishingGame.getWarning()) {
            z = true;
        }
        this.stroke.setShader(null);
        if (z) {
            Intrinsics.checkNotNull(fishingGame);
            this.stroke.setColor(Companion.withAlpha(RED, (int) (255.0f * ((((float) Math.abs(Math.sin(fishingGame.getElapsed() * 20.0d))) * 0.5f) + 0.5f))));
            this.stroke.setStrokeWidth(WARNING_BORDER_W * f);
        } else {
            this.stroke.setColor(BORDER);
            this.stroke.setStrokeWidth(2.7f * f);
        }
        RectF rectF = this.rect;
        float f8 = f * BORDER_R;
        rectF.set(f2 - f8, f3 - f8, f2 + f8, f3 + f8);
        canvas.drawArc(this.rect, 180.0f, 180.0f, false, this.stroke);
    }

    private final void drawTension(Canvas canvas, float f, float f2, float f3, float f4) {
        float f5 = TENSION_R * f;
        this.rect.set(f2 - f5, f3 - f5, f2 + f5, f3 + f5);
        this.stroke.setStrokeWidth(f * TENSION_W);
        this.stroke.setColor(TENSION_TRACK);
        canvas.drawArc(this.rect, 180.0f, 180.0f, false, this.stroke);
        float coerceIn = RangesKt.coerceIn(f4 / 100.0f, 0.0f, 1.0f) * 180.0f;
        if (coerceIn > 0.0f) {
            this.stroke.setColor(Companion.tensionColor(f4));
            canvas.drawArc(this.rect, 180.0f, coerceIn, false, this.stroke);
        }
    }

    private final void drawTicks(Canvas canvas, float f, float f2, float f3) {
        this.stroke.setColor(PANEL_SOLID);
        this.stroke.setStrokeWidth(5.0f * f);
        float f4 = -72.0f;
        while (f4 <= 72.0f) {
            double radians = Math.toRadians(f4);
            float sin = (float) Math.sin(radians);
            float f5 = -((float) Math.cos(radians));
            Canvas canvas2 = canvas;
            canvas2.drawLine(f2 + (sin * 491.85f * f), f3 + (491.85f * f5 * f), f2 + (sin * 509.85f * f), f3 + (f5 * 509.85f * f), this.stroke);
            f4 += 18.0f;
            canvas = canvas2;
        }
    }

    private final void drawArcFill(Canvas canvas, float f, float f2, float f3) {
        this.rect.set(f - f3, f2 - f3, f + f3, f2 + f3);
        canvas.drawArc(this.rect, 180.0f, 180.0f, true, this.fill);
    }

    static Path sectorPath$default(FishingGaugeView fishingGaugeView, float f, float f2, float f3, float f4, float f5, float f6, int i, Object obj) {
        if ((i & 32) != 0) {
            f6 = 0.0f;
        }
        return fishingGaugeView.sectorPath(f, f2, f3, f4, f5, f6);
    }

    private final Path sectorPath(float f, float f2, float f3, float f4, float f5, float f6) {
        float f7 = (ZONE_OUTER + f6) * f;
        float f8 = (ZONE_INNER - f6) * f;
        float f9 = ((f4 - f5) - 90.0f) - (0.12f * f6);
        float f10 = (f5 * 2.0f) + (f6 * 0.24f);
        this.path.reset();
        this.rect.set(f2 - f7, f3 - f7, f2 + f7, f7 + f3);
        this.path.arcTo(this.rect, f9, f10, true);
        this.rect.set(f2 - f8, f3 - f8, f2 + f8, f3 + f8);
        this.path.arcTo(this.rect, f9 + f10, -f10);
        this.path.close();
        return this.path;
    }

    private final float halfWidthOf(FishingZone fishingZone, double d) {
        return (float) ((fishingZone.getWidth() * ((RangesKt.coerceIn((d - fishingZone.getBorn()) / 0.15d, (double) FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 1.0d) * 0.5d) + 0.5d)) / 2.0d);
    }

    private final Path drawZone(Canvas canvas, float f, float f2, float f3, FishingZone fishingZone, int i, float f4, double d) {
        float center = (float) fishingZone.getCenter();
        float halfWidthOf = halfWidthOf(fishingZone, d);
        this.fill.setShader(null);
        Paint paint = this.fill;
        Companion companion = Companion;
        paint.setColor(companion.withAlpha(i, (int) (70.0f * f4)));
        canvas.drawPath(sectorPath(f, f2, f3, center, halfWidthOf, 10.0f), this.fill);
        int i2 = (int) (255.0f * f4);
        this.fill.setColor(companion.withAlpha(i, i2));
        Path sectorPath$default = sectorPath$default(this, f, f2, f3, center, halfWidthOf, 0.0f, 32, null);
        canvas.drawPath(sectorPath$default, this.fill);
        this.fill.setShader(zoneShade(f, f2, f3));
        this.fill.setColor(companion.withAlpha(-16777216, i2));
        canvas.drawPath(sectorPath$default, this.fill);
        this.fill.setShader(null);
        return sectorPath$default;
    }

    private final void drawRed(Canvas canvas, float f, float f2, float f3, FishingZone fishingZone, float f4, double d) {
        Path path = new Path(drawZone(canvas, f, f2, f3, fishingZone, RED, f4, d));
        canvas.save();
        Canvas canvas2 = canvas;
        canvas2.clipPath(path);
        Paint paint = this.stroke;
        Companion companion = Companion;
        int i = RED_STRIPE;
        paint.setColor(companion.withAlpha(i, (int) (Color.alpha(i) * f4)));
        this.stroke.setStrokeWidth(5.0f * f);
        float f5 = ZONE_OUTER * f;
        float f6 = (f2 - f5) - f5;
        while (f6 < f2 + f5) {
            canvas2.drawLine(f6, f3, f6 + f5, f3 - f5, this.stroke);
            f6 += 14.0f * f;
            canvas2 = canvas;
        }
        canvas.restore();
    }

    private final void drawFlashes(Canvas canvas, float f, float f2, float f3, FishingGame fishingGame) {
        for (FishingFlash fishingFlash : fishingGame.getFlashes()) {
            float coerceIn = RangesKt.coerceIn((float) ((fishingGame.getElapsed() - fishingFlash.getStarted()) / 0.4d), 0.0f, 1.0f);
            float f4 = ((((20.0f * coerceIn) + 6.0f) * PC_SCALE) + ZONE_OUTER) * f;
            this.rect.set(f2 - f4, f3 - f4, f2 + f4, f4 + f3);
            Paint paint = this.stroke;
            Companion companion = Companion;
            float f5 = 1.0f - coerceIn;
            paint.setColor(companion.withAlpha(companion.zoneColor(fishingFlash.getColor()), (int) (255.0f * f5)));
            this.stroke.setStrokeWidth(((f5 * 6.0f) + 1.0f) * PC_SCALE * f);
            canvas.drawArc(this.rect, (((float) fishingFlash.getCenter()) - 14.0f) - 90.0f, 28.0f, false, this.stroke);
        }
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void drawFeedback(android.graphics.Canvas r12, float r13, float r14, com.arizonagames.feature.minigames.fishinggame.model.FishingGame r15) {
        /*
            r11 = this;
            com.arizonagames.feature.minigames.fishinggame.model.FishingFeedback r0 = r15.getFeedback()
            boolean r1 = r15.getWarning()
            r2 = 1065353216(0x3f800000, float:1.0)
            if (r1 == 0) goto L1c
            android.content.Context r0 = r11.getContext()
            int r1 = com.arizonagames.feature.minigames.fishinggame.R.string.fishing_game_feedback_warning
            java.lang.String r0 = r0.getString(r1)
            int r1 = com.arizonagames.feature.minigames.fishinggame.ui.FishingGaugeView.FEEDBACK_RED
        L18:
            r5 = r0
            r9 = r1
        L1a:
            r10 = r2
            goto L47
        L1c:
            if (r0 == 0) goto L44
            java.lang.String r1 = r11.feedbackText(r0)
            com.arizonagames.feature.minigames.fishinggame.ui.FishingGaugeView$Companion r4 = com.arizonagames.feature.minigames.fishinggame.ui.FishingGaugeView.Companion
            com.arizonagames.feature.minigames.fishinggame.model.FishingColor r0 = r0.getColor()
            int r0 = com.arizonagames.feature.minigames.fishinggame.ui.FishingGaugeView.Companion.access$feedbackColor(r4, r0)
            double r4 = r15.getElapsed()
            double r6 = r15.getFeedbackAt()
            double r4 = r4 - r6
            r6 = 4593311331947716280(0x3fbeb851eb851eb8, double:0.12)
            double r4 = r4 / r6
            float r4 = (float) r4
            r5 = 0
            float r2 = kotlin.ranges.RangesKt.coerceIn(r4, r5, r2)
            r9 = r0
            r5 = r1
            goto L1a
        L44:
            r0 = 0
            r1 = 0
            goto L18
        L47:
            if (r5 == 0) goto L58
            r0 = 1133969408(0x43970000, float:302.0)
            float r7 = r13 * r0
            r0 = 1111519158(0x42406fb6, float:48.109093)
            float r8 = r13 * r0
            r3 = r11
            r4 = r12
            r6 = r14
            r3.drawShadowedText(r4, r5, r6, r7, r8, r9, r10)
        L58:
            int r0 = r15.getCombo()
            r1 = 3
            if (r0 < r1) goto L8e
            android.content.Context r0 = r11.getContext()
            int r1 = com.arizonagames.feature.minigames.fishinggame.R.string.fishing_game_combo
            int r2 = r15.getCombo()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.String r5 = r0.getString(r1, r2)
            java.lang.String r0 = "getString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)
            r0 = 1135378432(0x43ac8000, float:345.0)
            float r7 = r13 * r0
            r0 = 1105833015(0x41e9ac37, float:29.20909)
            float r8 = r13 * r0
            int r9 = com.arizonagames.feature.minigames.fishinggame.ui.FishingGaugeView.COMBO
            r10 = 1065353216(0x3f800000, float:1.0)
            r3 = r11
            r4 = r12
            r6 = r14
            r3.drawShadowedText(r4, r5, r6, r7, r8, r9, r10)
        L8e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizonagames.feature.minigames.fishinggame.ui.FishingGaugeView.drawFeedback(android.graphics.Canvas, float, float, com.arizonagames.feature.minigames.fishinggame.model.FishingGame):void");
    }

    private final void drawShadowedText(Canvas canvas, String str, float f, float f2, float f3, int i, float f4) {
        this.shadowPaint.setTextSize(f3);
        Paint paint = this.shadowPaint;
        Companion companion = Companion;
        paint.setColor(companion.withAlpha(-16777216, (int) (160.0f * f4)));
        canvas.drawText(str, f, (0.08f * f3) + f2, this.shadowPaint);
        this.textPaint.setTextSize(f3);
        this.textPaint.setColor(companion.withAlpha(i, (int) (255.0f * f4)));
        canvas.drawText(str, f, f2, this.textPaint);
    }

    private final String feedbackText(FishingFeedback fishingFeedback) {
        if (Intrinsics.areEqual(fishingFeedback, FishingFeedback.Miss.INSTANCE)) {
            String string = getContext().getString(com.arizonagames.feature.minigames.fishinggame.R.string.fishing_game_feedback_miss);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        } else if (fishingFeedback instanceof FishingFeedback.Reel) {
            FishingFeedback.Reel reel = (FishingFeedback.Reel) fishingFeedback;
            String string2 = getContext().getString(reel.getPerfect() ? com.arizonagames.feature.minigames.fishinggame.R.string.fishing_game_feedback_perfect : com.arizonagames.feature.minigames.fishinggame.R.string.fishing_game_feedback_reel, meters(reel.getMeters()));
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        } else if (fishingFeedback instanceof FishingFeedback.RedHit) {
            String string3 = getContext().getString(com.arizonagames.feature.minigames.fishinggame.R.string.fishing_game_feedback_red, Integer.valueOf(((FishingFeedback.RedHit) fishingFeedback).getPercent()));
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            return string3;
        } else if (fishingFeedback instanceof FishingFeedback.Friction) {
            String string4 = getContext().getString(com.arizonagames.feature.minigames.fishinggame.R.string.fishing_game_feedback_friction, Integer.valueOf(((FishingFeedback.Friction) fishingFeedback).getPercent()));
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            return string4;
        } else if (fishingFeedback instanceof FishingFeedback.Jerk) {
            String string5 = getContext().getString(com.arizonagames.feature.minigames.fishinggame.R.string.fishing_game_feedback_jerk, meters(((FishingFeedback.Jerk) fishingFeedback).getMeters()));
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            return string5;
        } else if (Intrinsics.areEqual(fishingFeedback, FishingFeedback.Skipped.INSTANCE)) {
            String string6 = getContext().getString(com.arizonagames.feature.minigames.fishinggame.R.string.fishing_game_feedback_skipped);
            Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
            return string6;
        } else {
            throw new NoWhenBranchMatchedException();
        }
    }

    private final String meters(double d) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format(Locale.getDefault(), "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    private final Shader zoneShade(float f, float f2, float f3) {
        RadialGradient radialGradient = this.zoneShade;
        if (radialGradient == null || this.shadeScale != f) {
            RadialGradient radialGradient2 = new RadialGradient(f2, f3, f * ZONE_OUTER, new int[]{Color.argb(72, 0, 0, 0), Color.argb(72, 0, 0, 0), Color.argb(36, 255, 255, 255)}, new float[]{0.0f, 0.88f, 1.0f}, Shader.TileMode.CLAMP);
            this.zoneShade = radialGradient2;
            this.shadeScale = f;
            return radialGradient2;
        }
        return radialGradient;
    }

    private final void drawLineAndRod(Canvas canvas, float f, float f2, float f3, FishingGame fishingGame, boolean z) {
        double angle = fishingGame != null ? fishingGame.getAngle() : -76.0d;
        float tension = fishingGame != null ? (float) fishingGame.getTension() : 0.0f;
        double radians = Math.toRadians(angle);
        float sin = (float) Math.sin(radians);
        float f4 = -((float) Math.cos(radians));
        float f5 = f * ROD_R;
        float f6 = sin * f5;
        float f7 = f2 + f6;
        float f8 = f4 * f5;
        float f9 = f3 + f8;
        PointF pointF = this.lineTarget;
        if (pointF != null) {
            this.stroke.setColor(((double) tension) >= 75.0d ? LINE_DANGER : LINE);
            this.stroke.setStrokeWidth(2.0f * f);
            canvas.drawLine(f7, f9, pointF.x, pointF.y, this.stroke);
        }
        float coerceIn = f5 * ((RangesKt.coerceIn(tension / 100.0f, 0.0f, 1.0f) * BEND_TENSION) + BEND_BASE);
        float f10 = -f4;
        if (sin > 0.0f) {
            f10 = -f10;
            sin = -sin;
        }
        this.path.reset();
        this.path.moveTo(f2, f3);
        float f11 = f10 * coerceIn;
        float f12 = sin * coerceIn;
        this.path.cubicTo((f6 * 0.36f) + f2 + f11, (0.36f * f8) + f3 + f12, f11 + f2 + (f6 * 0.69f), f3 + (f8 * 0.69f) + f12, f7, f9);
        int i = z ? ROD_LOCKED : -1;
        this.stroke.setStrokeCap(Paint.Cap.ROUND);
        this.stroke.setColor(ROD_OUTLINE);
        this.stroke.setStrokeWidth(16.2f * f);
        canvas.drawPath(this.path, this.stroke);
        if (!z) {
            this.stroke.setColor(ROD_GLOW);
            this.stroke.setStrokeWidth(18.0f * f);
            canvas.drawPath(this.path, this.stroke);
        }
        this.stroke.setColor(i);
        this.stroke.setStrokeWidth(8.1f * f);
        canvas.drawPath(this.path, this.stroke);
        this.stroke.setStrokeCap(Paint.Cap.BUTT);
        this.fill.setShader(null);
        if (!z) {
            this.fill.setColor(ROD_GLOW);
            canvas.drawCircle(f7, f9, 17.0f * f, this.fill);
        }
        this.fill.setColor(i);
        canvas.drawCircle(f7, f9, 9.5f * f, this.fill);
    }

    private final void drawReel(Canvas canvas, float f, float f2, float f3) {
        this.fill.setShader(null);
        this.fill.setColor(REEL_BODY);
        float f4 = 40.5f * f;
        canvas.drawCircle(f2, f3, f4, this.fill);
        this.stroke.setColor(REEL_BORDER);
        this.stroke.setStrokeWidth(2.7f * f);
        canvas.drawCircle(f2, f3, f4, this.stroke);
        this.fill.setColor(REEL_HUB);
        canvas.drawCircle(f2, f3, f * 21.5f, this.fill);
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0010\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010:\u001a\u00020!2\u0006\u0010;\u001a\u00020!2\u0006\u0010<\u001a\u00020!H\u0002J\u0010\u0010=\u001a\u00020!2\u0006\u0010;\u001a\u00020>H\u0002J\u0010\u0010?\u001a\u00020!2\u0006\u0010;\u001a\u00020>H\u0002J\u000e\u0010@\u001a\u00020!2\u0006\u0010A\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0016X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0016X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006B"}, d2 = {"Lcom/arizonagames/feature/minigames/fishinggame/ui/FishingGaugeView$Companion;", "", "<init>", "()V", "FRAME_H", "", "CENTER_X", "CENTER_Y", "PANEL_R", "PANEL_TAIL", "BORDER_R", "TENSION_R", "TENSION_W", "TRACK_R", "ZONE_INNER", "ZONE_OUTER", "ROD_R", "TITLE_SIZE", "TITLE_BASELINE", "BEND_BASE", "BEND_TENSION", "IDLE_AMPLITUDE", "", "PC_SCALE", "SHAKE_STRENGTH", "LOCKED_ALPHA", "WARNING_BORDER_W", "FEEDBACK_SIZE", "COMBO_SIZE", "FEEDBACK_BASELINE", "COMBO_BASELINE", "FEEDBACK_FADE_SECONDS", "PANEL", "", "PANEL_SOLID", "BORDER", "TITLE", "TENSION_TRACK", "TRACK", "GREEN", "CORE", "BLUE", "RED", "RED_STRIPE", "LINE", "LINE_DANGER", "ROD_OUTLINE", "ROD_GLOW", "ROD_LOCKED", "REEL_BODY", "REEL_BORDER", "REEL_HUB", "FEEDBACK_GREEN", "FEEDBACK_YELLOW", "FEEDBACK_BLUE", "FEEDBACK_RED", "FEEDBACK_MUTED", "COMBO", "withAlpha", "color", "alpha", "zoneColor", "Lcom/arizonagames/feature/minigames/fishinggame/model/FishingColor;", "feedbackColor", "tensionColor", "tension", "fishing-game"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {

        @Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
        public static final class WhenMappings {
            public static final int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[FishingColor.values().length];
                try {
                    iArr[FishingColor.GREEN.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[FishingColor.YELLOW.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[FishingColor.BLUE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[FishingColor.RED.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[FishingColor.MUTED.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int withAlpha(int i, int i2) {
            return Color.argb(RangesKt.coerceIn(i2, 0, 255), Color.red(i), Color.green(i), Color.blue(i));
        }

        public final int zoneColor(FishingColor fishingColor) {
            int i = WhenMappings.$EnumSwitchMapping$0[fishingColor.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                return FishingGaugeView.FEEDBACK_MUTED;
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                        return FishingGaugeView.RED;
                    }
                    return FishingGaugeView.BLUE;
                }
                return FishingGaugeView.CORE;
            }
            return FishingGaugeView.GREEN;
        }

        public final int feedbackColor(FishingColor fishingColor) {
            int i = WhenMappings.$EnumSwitchMapping$0[fishingColor.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                return FishingGaugeView.FEEDBACK_MUTED;
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                        return FishingGaugeView.FEEDBACK_RED;
                    }
                    return FishingGaugeView.FEEDBACK_BLUE;
                }
                return FishingGaugeView.FEEDBACK_YELLOW;
            }
            return FishingGaugeView.FEEDBACK_GREEN;
        }

        public final int tensionColor(float f) {
            double d = f;
            if (d >= 75.0d) {
                return FishingGaugeView.FEEDBACK_RED;
            }
            return d >= 45.0d ? FishingGaugeView.FEEDBACK_YELLOW : FishingGaugeView.FEEDBACK_GREEN;
        }
    }
}

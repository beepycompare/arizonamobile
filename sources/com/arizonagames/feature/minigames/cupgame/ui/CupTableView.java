package com.arizonagames.feature.minigames.cupgame.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.arizonagames.feature.minigames.cupgame.R;
import com.arizonagames.feature.minigames.cupgame.model.CupSwap;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u001e\b\u0000\u0018\u0000 d2\u00020\u0001:\u0003bcdB!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u001a\u0002\b\b¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010-\u001a\u00020(2\u0006\u0010.\u001a\u00020\u001eJ\u000e\u0010/\u001a\u00020(2\u0006\u00100\u001a\u00020\u001eJ\u000e\u00101\u001a\u00020(2\u0006\u00102\u001a\u00020\u0010J \u00103\u001a\u00020(2\u0006\u00100\u001a\u00020\u001e2\u0006\u00104\u001a\u00020\u00102\b\b\u0002\u00105\u001a\u00020$J\u0010\u00106\u001a\u00020(2\b\b\u0002\u00105\u001a\u00020$J\u001d\u00107\u001a\u00020(2\u0006\u00100\u001a\u00020\u001e2\b\u00108\u001a\u0004\u0018\u00010\u001e¢\u0006\u0002\u00109J\u0006\u0010:\u001a\u00020(J*\u0010;\u001a\u00020(2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u00192\u0006\u0010#\u001a\u00020$2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020(0'J\u0006\u0010=\u001a\u00020(J\b\u0010>\u001a\u00020(H\u0002J\u0010\u0010?\u001a\u00020\u00102\u0006\u0010@\u001a\u00020AH\u0016J\u0010\u0010B\u001a\u00020(2\u0006\u0010C\u001a\u00020DH\u0014J0\u0010E\u001a\u00020(2\u0006\u0010C\u001a\u00020D2\u0006\u0010F\u001a\u00020G2\u0006\u0010H\u001a\u00020G2\u0006\u0010I\u001a\u00020\u001a2\u0006\u00103\u001a\u00020GH\u0002JX\u0010J\u001a\u00020(2\u0006\u0010C\u001a\u00020D2\u0006\u0010K\u001a\u00020\u00162\u0006\u0010F\u001a\u00020G2\u0006\u0010H\u001a\u00020G2\u0006\u0010L\u001a\u00020G2\u0006\u0010M\u001a\u00020G2\u0006\u0010N\u001a\u00020G2\u0006\u0010O\u001a\u00020G2\u0006\u00108\u001a\u00020\u001e2\u0006\u0010P\u001a\u00020\u001eH\u0002J\u0010\u0010Q\u001a\u00020\u00102\u0006\u0010R\u001a\u00020$H\u0002J8\u0010S\u001a\u00020(2\u0006\u0010I\u001a\u00020\u001a2\u0006\u0010T\u001a\u00020G2\u0006\u0010U\u001a\u00020G2\u0006\u0010V\u001a\u00020G2\u0006\u0010W\u001a\u00020G2\u0006\u0010X\u001a\u00020\u0010H\u0002J\u0010\u0010Y\u001a\u00020(2\u0006\u0010Z\u001a\u00020!H\u0002J\u0018\u0010[\u001a\u00020G2\u0006\u0010I\u001a\u00020\u001a2\u0006\u0010R\u001a\u00020$H\u0002J\u0010\u0010\\\u001a\u00020G2\u0006\u0010]\u001a\u00020GH\u0002J\b\u0010^\u001a\u00020GH\u0002J\u0010\u0010_\u001a\u00020G2\u0006\u0010F\u001a\u00020GH\u0002J\u0012\u0010`\u001a\u0004\u0018\u00010\u00162\u0006\u0010a\u001a\u00020\u001eH\u0002R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010&\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006e"}, d2 = {"Lcom/arizonagames/feature/minigames/cupgame/ui/CupTableView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lkotlin/jvm/JvmOverloads;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/arizonagames/feature/minigames/cupgame/ui/CupTableView$Listener;", "getListener", "()Lcom/arizonagames/feature/minigames/cupgame/ui/CupTableView$Listener;", "setListener", "(Lcom/arizonagames/feature/minigames/cupgame/ui/CupTableView$Listener;)V", "choosingEnabled", "", "getChoosingEnabled", "()Z", "setChoosingEnabled", "(Z)V", "cupBitmap", "Landroid/graphics/Bitmap;", "shardBitmap", "cups", "", "Lcom/arizonagames/feature/minigames/cupgame/ui/CupTableView$Cup;", "cupAt", "", "shardCup", "", "shardVisible", "swaps", "Lcom/arizonagames/feature/minigames/cupgame/model/CupSwap;", "swapIndex", "swapMs", "", "swapStart", "onShuffleDone", "Lkotlin/Function0;", "", "paint", "Landroid/graphics/Paint;", "dst", "Landroid/graphics/RectF;", "resetCups", "shardPosition", "setShardPosition", "position", "setShardVisible", "visible", "lift", "up", "durationMs", "lowerAll", "setOutline", "color", "(ILjava/lang/Integer;)V", "clearOutlines", "shuffle", "onDone", "stop", "finishShuffle", "onTouchEvent", "event", "Landroid/view/MotionEvent;", "onDraw", "canvas", "Landroid/graphics/Canvas;", "drawCup", CmcdData.STREAMING_FORMAT_SS, "", "ox", "cup", "drawTinted", "bitmap", "cx", "cy", "w", CmcdData.STREAMING_FORMAT_HLS, "alpha", "advanceShuffle", "now", "moveCup", "fromX", "toX", "e", "arc", "front", "completeSwap", "swap", "currentLift", "ease", "t", "scale", "offsetX", "decode", "resId", "Listener", "Cup", "Companion", "cup-game"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class CupTableView extends View {
    private static final float BACK_RISE = 62.0f;
    private static final float BACK_SHRINK = 0.1f;
    private static final float CUP_H = 356.0f;
    private static final float CUP_W = 291.0f;
    private static final float FRAME_H = 1080.0f;
    private static final float FRAME_W = 1920.0f;
    private static final float FRONT_DIP = 55.0f;
    private static final float FRONT_GROW = 0.07f;
    private static final int GLOW_ALPHA = 110;
    private static final float GLOW_SCALE = 1.1f;
    private static final float HIT_SLOP = 40.0f;
    private static final float HIT_SLOP_TOP = 220.0f;
    private static final float LIFT_H = 177.0f;
    public static final long LIFT_MS = 320;
    public static final long MIN_SWAP_MS = 120;
    private static final float OUTLINE_W = 7.0f;
    public static final int POSITIONS = 3;
    private static final float REST_Y = 463.0f;
    private static final float SHARD_DX = 106.0f;
    private static final float SHARD_H = 134.0f;
    private static final float SHARD_W = 82.0f;
    private static final float SHARD_Y = 696.0f;
    private boolean choosingEnabled;
    private final int[] cupAt;
    private final Bitmap cupBitmap;
    private final List<Cup> cups;
    private final RectF dst;
    private Listener listener;
    private Function0<Unit> onShuffleDone;
    private final Paint paint;
    private final Bitmap shardBitmap;
    private int shardCup;
    private boolean shardVisible;
    private int swapIndex;
    private long swapMs;
    private long swapStart;
    private List<CupSwap> swaps;
    public static final Companion Companion = new Companion(null);
    private static final float[] POSITION_X = {355.0f, 816.0f, 1276.0f};

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/arizonagames/feature/minigames/cupgame/ui/CupTableView$Listener;", "", "onCupTapped", "", "position", "", "cup-game"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public interface Listener {
        void onCupTapped(int i);
    }

    public CupTableView(Context context) {
        this(context, null, 2, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final float ease(float f) {
        return f * f * (3.0f - (f * 2.0f));
    }

    public CupTableView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.cupBitmap = decode(R.drawable.cup_game_cup);
        this.shardBitmap = decode(R.drawable.cup_game_shard);
        ArrayList arrayList = new ArrayList(3);
        for (int i = 0; i < 3; i++) {
            arrayList.add(new Cup());
        }
        this.cups = arrayList;
        int[] iArr = new int[3];
        for (int i2 = 0; i2 < 3; i2++) {
            iArr[i2] = i2;
        }
        this.cupAt = iArr;
        this.swaps = CollectionsKt.emptyList();
        this.paint = new Paint(3);
        this.dst = new RectF();
        resetCups(0);
    }

    public CupTableView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    public final Listener getListener() {
        return this.listener;
    }

    public final void setListener(Listener listener) {
        this.listener = listener;
    }

    public final boolean getChoosingEnabled() {
        return this.choosingEnabled;
    }

    public final void setChoosingEnabled(boolean z) {
        this.choosingEnabled = z;
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\t\n\u0002\b\u000e\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001a\u0010\u0019\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR\u001a\u0010\u001c\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\tR\u001a\u0010\u001f\u001a\u00020 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001a\u0010%\u001a\u00020 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\"\"\u0004\b'\u0010$R\u001e\u0010(\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u0010\n\u0002\u0010-\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006."}, d2 = {"Lcom/arizonagames/feature/minigames/cupgame/ui/CupTableView$Cup;", "", "<init>", "()V", "x", "", "getX", "()F", "setX", "(F)V", "y", "getY", "setY", "scale", "getScale", "setScale", "depth", "", "getDepth", "()I", "setDepth", "(I)V", "lift", "getLift", "setLift", "liftFrom", "getLiftFrom", "setLiftFrom", "liftTo", "getLiftTo", "setLiftTo", "liftStart", "", "getLiftStart", "()J", "setLiftStart", "(J)V", "liftMs", "getLiftMs", "setLiftMs", "outline", "getOutline", "()Ljava/lang/Integer;", "setOutline", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "cup-game"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Cup {
        private int depth;
        private float lift;
        private float liftFrom;
        private long liftMs;
        private long liftStart;
        private float liftTo;
        private Integer outline;
        private float scale = 1.0f;
        private float x;
        private float y;

        public final float getX() {
            return this.x;
        }

        public final void setX(float f) {
            this.x = f;
        }

        public final float getY() {
            return this.y;
        }

        public final void setY(float f) {
            this.y = f;
        }

        public final float getScale() {
            return this.scale;
        }

        public final void setScale(float f) {
            this.scale = f;
        }

        public final int getDepth() {
            return this.depth;
        }

        public final void setDepth(int i) {
            this.depth = i;
        }

        public final float getLift() {
            return this.lift;
        }

        public final void setLift(float f) {
            this.lift = f;
        }

        public final float getLiftFrom() {
            return this.liftFrom;
        }

        public final void setLiftFrom(float f) {
            this.liftFrom = f;
        }

        public final float getLiftTo() {
            return this.liftTo;
        }

        public final void setLiftTo(float f) {
            this.liftTo = f;
        }

        public final long getLiftStart() {
            return this.liftStart;
        }

        public final void setLiftStart(long j) {
            this.liftStart = j;
        }

        public final long getLiftMs() {
            return this.liftMs;
        }

        public final void setLiftMs(long j) {
            this.liftMs = j;
        }

        public final Integer getOutline() {
            return this.outline;
        }

        public final void setOutline(Integer num) {
            this.outline = num;
        }
    }

    public final void resetCups(int i) {
        this.swaps = CollectionsKt.emptyList();
        this.onShuffleDone = null;
        this.choosingEnabled = false;
        int i2 = 0;
        while (true) {
            int[] iArr = this.cupAt;
            if (i2 < 3) {
                iArr[i2] = i2;
                Cup cup = this.cups.get(i2);
                cup.setX(POSITION_X[i2]);
                cup.setY(REST_Y);
                cup.setScale(1.0f);
                cup.setDepth(0);
                cup.setLift(0.0f);
                cup.setLiftFrom(0.0f);
                cup.setLiftTo(0.0f);
                cup.setLiftMs(0L);
                cup.setOutline(null);
                i2++;
            } else {
                this.shardCup = iArr[RangesKt.coerceIn(i, 0, 2)];
                this.shardVisible = true;
                postInvalidateOnAnimation();
                return;
            }
        }
    }

    public final void setShardPosition(int i) {
        this.shardCup = this.cupAt[RangesKt.coerceIn(i, 0, 2)];
        postInvalidateOnAnimation();
    }

    public final void setShardVisible(boolean z) {
        this.shardVisible = z;
        postInvalidateOnAnimation();
    }

    public static void lift$default(CupTableView cupTableView, int i, boolean z, long j, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            j = 320;
        }
        cupTableView.lift(i, z, j);
    }

    public final void lift(int i, boolean z, long j) {
        Cup cup = this.cups.get(this.cupAt[i]);
        long uptimeMillis = SystemClock.uptimeMillis();
        cup.setLiftFrom(currentLift(cup, uptimeMillis));
        cup.setLiftTo(z ? 1.0f : 0.0f);
        cup.setLiftStart(uptimeMillis);
        cup.setLiftMs(RangesKt.coerceAtLeast(j, 1L));
        postInvalidateOnAnimation();
    }

    public static void lowerAll$default(CupTableView cupTableView, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 320;
        }
        cupTableView.lowerAll(j);
    }

    public final void lowerAll(long j) {
        for (int i = 0; i < 3; i++) {
            lift(i, false, j);
        }
    }

    public final void setOutline(int i, Integer num) {
        this.cups.get(this.cupAt[i]).setOutline(num);
        postInvalidateOnAnimation();
    }

    public final void clearOutlines() {
        for (Cup cup : this.cups) {
            cup.setOutline(null);
        }
        postInvalidateOnAnimation();
    }

    public final void shuffle(List<CupSwap> swaps, long j, Function0<Unit> onDone) {
        Intrinsics.checkNotNullParameter(swaps, "swaps");
        Intrinsics.checkNotNullParameter(onDone, "onDone");
        this.swaps = swaps;
        this.swapMs = RangesKt.coerceAtLeast(j, 120L);
        this.swapIndex = 0;
        this.swapStart = SystemClock.uptimeMillis();
        this.onShuffleDone = onDone;
        if (swaps.isEmpty()) {
            finishShuffle();
        } else {
            postInvalidateOnAnimation();
        }
    }

    public final void stop() {
        this.swaps = CollectionsKt.emptyList();
        this.onShuffleDone = null;
        this.choosingEnabled = false;
    }

    private final void finishShuffle() {
        Function0<Unit> function0 = this.onShuffleDone;
        this.swaps = CollectionsKt.emptyList();
        this.onShuffleDone = null;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.choosingEnabled) {
            if (event.getActionMasked() != 0) {
                return true;
            }
            float scale = scale();
            if (scale <= 0.0f) {
                return false;
            }
            float x = (event.getX() - offsetX(scale)) / scale;
            float y = event.getY() / scale;
            for (int i = 0; i < 3; i++) {
                float f = POSITION_X[i];
                float f2 = f - 40.0f;
                float f3 = f + CUP_W + 40.0f;
                if (f2 <= x && x <= f3 && 243.0f <= y && y <= 859.0f) {
                    Listener listener = this.listener;
                    if (listener != null) {
                        listener.onCupTapped(i);
                    }
                    return true;
                }
            }
            return true;
        }
        return false;
    }

    @Override
    protected void onDraw(Canvas canvas) {
        CupTableView cupTableView;
        Canvas canvas2;
        Cup cup;
        boolean z;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float scale = scale();
        if (scale <= 0.0f) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        boolean advanceShuffle = advanceShuffle(uptimeMillis);
        float offsetX = offsetX(scale);
        if (this.shardVisible) {
            Cup cup2 = this.cups.get(this.shardCup);
            Bitmap bitmap = this.shardBitmap;
            if (bitmap != null) {
                float x = cup2.getX() + SHARD_DX;
                this.dst.set((x * scale) + offsetX, SHARD_Y * scale, ((x + SHARD_W) * scale) + offsetX, 830.0f * scale);
                this.paint.setColorFilter(null);
                this.paint.setAlpha(255);
                canvas.drawBitmap(bitmap, (Rect) null, this.dst, this.paint);
            }
        }
        boolean z2 = false;
        for (Number number : CollectionsKt.listOf((Object[]) new Integer[]{-1, 0, 1})) {
            int intValue = number.intValue();
            for (Cup cup3 : this.cups) {
                if (cup3.getDepth() == intValue) {
                    float currentLift = this.currentLift(cup3, uptimeMillis);
                    if (currentLift == cup3.getLiftTo()) {
                        cupTableView = this;
                        z = z2;
                        cup = cup3;
                    } else {
                        cup = cup3;
                        cupTableView = this;
                        z = true;
                    }
                    canvas2 = canvas;
                    cupTableView.drawCup(canvas2, scale, offsetX, cup, currentLift);
                    z2 = z;
                } else {
                    cupTableView = this;
                    canvas2 = canvas;
                }
                this = cupTableView;
                canvas = canvas2;
            }
        }
        CupTableView cupTableView2 = this;
        if (advanceShuffle || z2) {
            cupTableView2.postInvalidateOnAnimation();
        }
    }

    private final void drawCup(Canvas canvas, float f, float f2, Cup cup, float f3) {
        Bitmap bitmap = this.cupBitmap;
        if (bitmap == null) {
            return;
        }
        float y = cup.getY() - (LIFT_H * f3);
        float x = cup.getX() + 145.5f;
        float f4 = y + 178.0f;
        float scale = cup.getScale() * CUP_W;
        float scale2 = cup.getScale() * CUP_H;
        Integer outline = cup.getOutline();
        if (outline != null) {
            int intValue = outline.intValue();
            drawTinted(canvas, bitmap, f, f2, x, f4, scale * GLOW_SCALE, scale2 * GLOW_SCALE, intValue, GLOW_ALPHA);
            drawTinted(canvas, bitmap, f, f2, x, f4, scale + 14.0f, scale2 + 14.0f, intValue, 255);
        }
        this.paint.setColorFilter(null);
        this.paint.setAlpha(255);
        float f5 = scale / 2.0f;
        float f6 = scale2 / 2.0f;
        this.dst.set(f2 + ((x - f5) * f), (f4 - f6) * f, f2 + ((x + f5) * f), (f4 + f6) * f);
        canvas.drawBitmap(bitmap, (Rect) null, this.dst, this.paint);
    }

    private final void drawTinted(Canvas canvas, Bitmap bitmap, float f, float f2, float f3, float f4, float f5, float f6, int i, int i2) {
        this.paint.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        this.paint.setAlpha(i2);
        float f7 = f5 / 2.0f;
        float f8 = f6 / 2.0f;
        this.dst.set(((f3 - f7) * f) + f2, (f4 - f8) * f, f2 + ((f3 + f7) * f), (f4 + f8) * f);
        canvas.drawBitmap(bitmap, (Rect) null, this.dst, this.paint);
        this.paint.setColorFilter(null);
        this.paint.setAlpha(255);
    }

    private final boolean advanceShuffle(long j) {
        if (this.swaps.isEmpty()) {
            return false;
        }
        while (this.swapIndex < this.swaps.size() && j - this.swapStart >= this.swapMs) {
            completeSwap(this.swaps.get(this.swapIndex));
            this.swapIndex++;
            this.swapStart += this.swapMs;
        }
        if (this.swapIndex >= this.swaps.size()) {
            finishShuffle();
            return false;
        }
        CupSwap cupSwap = this.swaps.get(this.swapIndex);
        float ease = ease(RangesKt.coerceIn(((float) (j - this.swapStart)) / ((float) this.swapMs), 0.0f, 1.0f));
        float sin = (float) Math.sin(ease * 3.141592653589793d);
        boolean z = this.swapIndex % 2 == 0;
        Cup cup = this.cups.get(this.cupAt[cupSwap.getA()]);
        float[] fArr = POSITION_X;
        moveCup(cup, fArr[cupSwap.getA()], fArr[cupSwap.getB()], ease, sin, z);
        moveCup(this.cups.get(this.cupAt[cupSwap.getB()]), fArr[cupSwap.getB()], fArr[cupSwap.getA()], ease, sin, !z);
        return true;
    }

    private final void moveCup(Cup cup, float f, float f2, float f3, float f4, boolean z) {
        cup.setX(f + ((f2 - f) * f3));
        if (z) {
            cup.setY((FRONT_DIP * f4) + REST_Y);
            cup.setScale((f4 * FRONT_GROW) + 1.0f);
            cup.setDepth(1);
            return;
        }
        cup.setY(REST_Y - (62.0f * f4));
        cup.setScale(1.0f - (f4 * 0.1f));
        cup.setDepth(-1);
    }

    private final void completeSwap(CupSwap cupSwap) {
        int i = this.cupAt[cupSwap.getA()];
        int i2 = this.cupAt[cupSwap.getB()];
        this.cupAt[cupSwap.getA()] = i2;
        this.cupAt[cupSwap.getB()] = i;
        for (Pair pair : CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(Integer.valueOf(i), Integer.valueOf(cupSwap.getB())), TuplesKt.to(Integer.valueOf(i2), Integer.valueOf(cupSwap.getA()))})) {
            int intValue = ((Number) pair.component1()).intValue();
            int intValue2 = ((Number) pair.component2()).intValue();
            Cup cup = this.cups.get(intValue);
            cup.setX(POSITION_X[intValue2]);
            cup.setY(REST_Y);
            cup.setScale(1.0f);
            cup.setDepth(0);
        }
    }

    private final float currentLift(Cup cup, long j) {
        if (cup.getLiftMs() <= 0) {
            return cup.getLiftTo();
        }
        return cup.getLiftFrom() + ((cup.getLiftTo() - cup.getLiftFrom()) * ease(RangesKt.coerceIn(((float) (j - cup.getLiftStart())) / ((float) cup.getLiftMs()), 0.0f, 1.0f)));
    }

    private final float scale() {
        return getHeight() / 1080.0f;
    }

    private final float offsetX(float f) {
        return (getWidth() - (f * 1920.0f)) / 2.0f;
    }

    private final Bitmap decode(int i) {
        Object m9987constructorimpl;
        try {
            Result.Companion companion = Result.Companion;
            CupTableView cupTableView = this;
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

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0012\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/arizonagames/feature/minigames/cupgame/ui/CupTableView$Companion;", "", "<init>", "()V", "POSITIONS", "", "LIFT_MS", "", "MIN_SWAP_MS", "FRAME_W", "", "FRAME_H", "POSITION_X", "", "REST_Y", "CUP_W", "CUP_H", "LIFT_H", "SHARD_DX", "SHARD_Y", "SHARD_W", "SHARD_H", "OUTLINE_W", "GLOW_SCALE", "GLOW_ALPHA", "HIT_SLOP", "HIT_SLOP_TOP", "FRONT_DIP", "FRONT_GROW", "BACK_RISE", "BACK_SHRINK", "cup-game"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

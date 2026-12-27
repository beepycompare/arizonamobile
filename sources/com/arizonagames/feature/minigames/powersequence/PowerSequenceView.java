package com.arizonagames.feature.minigames.powersequence;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.arizonagames.feature.arizona.santachase.SantaChaseIntroScreen;
import com.arizonagames.feature.minigames.powersequence.PowerSequenceView;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import ru.mrlargha.commonui.minigames.Minigame;
import ru.mrlargha.commonui.utils.MinigameSoundPlayer;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
import ru.mrlargha.feature.arizona.cases.pages.adapters.CasesSameCasesAdapter;
@Metadata(d1 = {"\u0000Î\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\bM\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 Ò\u00012\u00020\u00012\u00020\u0002:\bÐ\u0001Ñ\u0001Ò\u0001Ó\u0001B7\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u001a\u0002\b\r¢\u0006\u0004\b\u000b\u0010\fJ*\u0010u\u001a\u00020C2\u0006\u0010v\u001a\u00020C2\u0006\u0010w\u001a\u00020C2\u0006\u0010x\u001a\u00020C2\b\b\u0002\u0010y\u001a\u00020CH\u0002J\u0010\u0010z\u001a\u00020C2\u0006\u0010{\u001a\u00020CH\u0002J\b\u0010|\u001a\u00020\u0015H\u0014J\b\u0010}\u001a\u00020\u0015H\u0014J\u0011\u0010~\u001a\u00020\u00142\u0007\u0010\u007f\u001a\u00030\u0080\u0001H\u0016J\u0012\u0010\u0081\u0001\u001a\u00020\u00152\u0007\u0010\u0082\u0001\u001a\u00020\u0014H\u0016J\u0012\u0010\u0083\u0001\u001a\u00020\u00152\u0007\u0010\u0084\u0001\u001a\u00020CH\u0014J\u0012\u0010\u0085\u0001\u001a\u00020\u00152\u0007\u0010\u0084\u0001\u001a\u00020CH\u0016J\t\u0010\u0086\u0001\u001a\u00020\u0014H\u0002J\t\u0010\u0087\u0001\u001a\u00020\u0015H\u0016J\t\u0010\u0088\u0001\u001a\u00020\u0015H\u0016J\t\u0010\u0089\u0001\u001a\u00020\u0015H\u0016J\t\u0010\u008a\u0001\u001a\u00020\u0015H\u0002J\u001a\u0010\u008b\u0001\u001a\u00020\u00152\u0006\u0010{\u001a\u00020C2\u0007\u0010\u008c\u0001\u001a\u00020CH\u0002J\u0012\u0010\u008d\u0001\u001a\u00020\u00152\u0007\u0010\u008e\u0001\u001a\u00020CH\u0002J\t\u0010\u008f\u0001\u001a\u00020\u0015H\u0002J\t\u0010\u0090\u0001\u001a\u00020\u0015H\u0002J*\u0010\u0091\u0001\u001a\u00020\u00152\u0007\u0010\u0092\u0001\u001a\u00020U2\u0007\u0010\u008c\u0001\u001a\u00020C2\r\u0010\u0093\u0001\u001a\b\u0012\u0004\u0012\u00020\u00150\u001bH\u0002J\t\u0010\u0094\u0001\u001a\u00020\u0015H\u0002J\u0012\u0010\u0095\u0001\u001a\u00020\u00152\u0007\u0010\u008e\u0001\u001a\u00020CH\u0002J\t\u0010\u0096\u0001\u001a\u00020\nH\u0002J\t\u0010\u0097\u0001\u001a\u00020\u0015H\u0002J\t\u0010\u0098\u0001\u001a\u00020\u0015H\u0002J\t\u0010\u0099\u0001\u001a\u00020UH\u0002J\t\u0010\u009a\u0001\u001a\u00020UH\u0002J\t\u0010\u009b\u0001\u001a\u00020\u0015H\u0002J\t\u0010\u009c\u0001\u001a\u00020\u0015H\u0002J&\u0010\u009d\u0001\u001a\u00020'2\u0007\u0010\u009e\u0001\u001a\u00020C2\u0007\u0010\u009f\u0001\u001a\u00020e2\t\b\u0002\u0010 \u0001\u001a\u00020\u0014H\u0002J#\u0010¡\u0001\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020'2\u0007\u0010¢\u0001\u001a\u00020e2\u0007\u0010£\u0001\u001a\u00020eH\u0002J\u0012\u0010¤\u0001\u001a\u00020e2\u0007\u0010¥\u0001\u001a\u00020CH\u0002J\t\u0010¦\u0001\u001a\u00020eH\u0002J\u0012\u0010§\u0001\u001a\u00020e2\u0007\u0010¢\u0001\u001a\u00020eH\u0002J\t\u0010¨\u0001\u001a\u00020eH\u0002J\u001b\u0010©\u0001\u001a\u00020C2\u0007\u0010ª\u0001\u001a\u00020C2\u0007\u0010£\u0001\u001a\u00020eH\u0002J\u001a\u0010«\u0001\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020'2\u0007\u0010¬\u0001\u001a\u00020eH\u0002J\u001b\u0010\u00ad\u0001\u001a\u00020\u00152\u0007\u0010®\u0001\u001a\u00020C2\u0007\u0010¯\u0001\u001a\u00020CH\u0002J\u0012\u0010°\u0001\u001a\u00020C2\u0007\u0010±\u0001\u001a\u00020eH\u0002J\u0012\u0010²\u0001\u001a\u00020C2\u0007\u0010±\u0001\u001a\u00020eH\u0002J\u0012\u0010\u009f\u0001\u001a\u00020C2\u0007\u0010±\u0001\u001a\u00020eH\u0002J\u0012\u0010³\u0001\u001a\u00020C2\u0007\u0010±\u0001\u001a\u00020eH\u0002J\u0012\u0010´\u0001\u001a\u00020C2\u0007\u0010±\u0001\u001a\u00020eH\u0002J\u0012\u0010µ\u0001\u001a\u00020C2\u0007\u0010±\u0001\u001a\u00020eH\u0002J#\u0010¶\u0001\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u000f2\u0007\u0010·\u0001\u001a\u00020e2\u0007\u0010¸\u0001\u001a\u00020eH\u0002J#\u0010¹\u0001\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u000f2\u0007\u0010·\u0001\u001a\u00020e2\u0007\u0010¸\u0001\u001a\u00020eH\u0002J\u0012\u0010º\u0001\u001a\u00020e2\u0007\u0010±\u0001\u001a\u00020eH\u0002J\u0012\u0010»\u0001\u001a\u00020e2\u0007\u0010±\u0001\u001a\u00020eH\u0002J#\u0010¼\u0001\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u000f2\u0007\u0010®\u0001\u001a\u00020e2\u0007\u0010¯\u0001\u001a\u00020eH\u0002J#\u0010½\u0001\u001a\u00020e2\u0006\u0010\u000e\u001a\u00020'2\u0007\u0010¾\u0001\u001a\u00020e2\u0007\u0010¿\u0001\u001a\u00020CH\u0002J\u001a\u0010À\u0001\u001a\u00020e2\u0006\u0010\u000e\u001a\u00020'2\u0007\u0010®\u0001\u001a\u00020eH\u0002J#\u0010Á\u0001\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u000f2\u0007\u0010®\u0001\u001a\u00020e2\u0007\u0010¯\u0001\u001a\u00020eH\u0002J\u001b\u0010Â\u0001\u001a\u00020\u00152\u0007\u0010Ã\u0001\u001a\u00020C2\u0007\u0010Ä\u0001\u001a\u00020CH\u0014J6\u0010Å\u0001\u001a\u00020\u00152\u0007\u0010Æ\u0001\u001a\u00020\u00142\u0007\u0010·\u0001\u001a\u00020C2\u0007\u0010¸\u0001\u001a\u00020C2\u0007\u0010Ç\u0001\u001a\u00020C2\u0007\u0010È\u0001\u001a\u00020CH\u0014J#\u0010É\u0001\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u000f2\u0007\u0010®\u0001\u001a\u00020C2\u0007\u0010¯\u0001\u001a\u00020CH\u0002J#\u0010Ê\u0001\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u000f2\u0007\u0010®\u0001\u001a\u00020e2\u0007\u0010¯\u0001\u001a\u00020eH\u0002J#\u0010Ë\u0001\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u000f2\u0007\u0010·\u0001\u001a\u00020e2\u0007\u0010¸\u0001\u001a\u00020eH\u0002J\t\u0010Ì\u0001\u001a\u00020eH\u0002J\u0015\u0010Í\u0001\u001a\u0005\u0018\u00010Î\u00012\u0007\u0010Ï\u0001\u001a\u00020CH\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R(\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0013X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u001bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010$\u001a\u00060%R\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020*X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020*X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u00105\u001a\u0012\u0012\u0004\u0012\u00020706j\b\u0012\u0004\u0012\u000207`8X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020:X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020:X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010<\u001a\b\u0012\u0004\u0012\u00020>0=X\u0082\u0004¢\u0006\u0004\n\u0002\u0010?R\u000e\u0010@\u001a\u00020:X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020:X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020CX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010D\u001a\u0004\u0018\u00010EX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020GX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010H\u001a\u0004\u0018\u00010:X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010I\u001a\u0004\u0018\u00010:X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010J\u001a\u0012\u0012\u0004\u0012\u00020C06j\b\u0012\u0004\u0012\u00020C`8X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020CX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020CX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020CX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020CX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020CX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020UX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010X\u001a\u00020CX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020ZX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010[\u001a\u00020CX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u00020CX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010_\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010`\u001a\u00020CX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010a\u001a\u00020CX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010b\u001a\u00020CX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010c\u001a\u00020CX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010d\u001a\u00020eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010f\u001a\u00020eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010g\u001a\u00020eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010h\u001a\u00020eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010i\u001a\u00020eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010j\u001a\u00020eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010k\u001a\u00020CX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010l\u001a\u00020CX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010m\u001a\u00020eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010n\u001a\u00020eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010o\u001a\u00020eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010p\u001a\u00020eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010q\u001a\u00020eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010r\u001a\u00020C8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bs\u0010t¨\u0006Ô\u0001"}, d2 = {"Lcom/arizonagames/feature/minigames/powersequence/PowerSequenceView;", "Landroid/widget/FrameLayout;", "Lru/mrlargha/commonui/minigames/Minigame;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "config", "Lcom/arizonagames/feature/minigames/powersequence/PowerSequenceConfig;", "sharedSoundPlayer", "Lru/mrlargha/commonui/utils/MinigameSoundPlayer;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;Lcom/arizonagames/feature/minigames/powersequence/PowerSequenceConfig;Lru/mrlargha/commonui/utils/MinigameSoundPlayer;)V", "Lkotlin/jvm/JvmOverloads;", "view", "Landroid/view/View;", "getView", "()Landroid/view/View;", "onFinished", "Lkotlin/Function1;", "", "", "getOnFinished", "()Lkotlin/jvm/functions/Function1;", "setOnFinished", "(Lkotlin/jvm/functions/Function1;)V", "onCloseRequested", "Lkotlin/Function0;", "getOnCloseRequested", "()Lkotlin/jvm/functions/Function0;", "setOnCloseRequested", "(Lkotlin/jvm/functions/Function0;)V", "handler", "Landroid/os/Handler;", "backgroundView", "Landroid/widget/ImageView;", "boardView", "Lcom/arizonagames/feature/minigames/powersequence/PowerSequenceView$PowerBoardView;", "titleView", "Landroid/widget/TextView;", "instructionView", "instructionCard", "Lru/mrlargha/commonui/utils/ui/CustomCardView;", "instructionInfo", "controlHintCard", "controlHintIcon", "controlHintView", "stageIconView", "stageLabelView", "stageValueView", "phaseView", "signalView", "closeControl", "colorButtons", "Ljava/util/ArrayList;", "Landroid/widget/ImageButton;", "Lkotlin/collections/ArrayList;", "buttonDrawables", "", "shapeDrawables", "shapeLogicalSizes", "", "Landroid/graphics/PointF;", "[Landroid/graphics/PointF;", "glowColors", "colorNames", "maxRound", "", "crystals", "Lcom/arizonagames/feature/minigames/powersequence/PowerSequenceCrystals;", "stageStyle", "Lcom/arizonagames/feature/minigames/powersequence/PowerSequenceStageStyle;", "crystalDrawables", "crystalNames", "sequence", "round", "inputIndex", "signalProgressIndex", "activeColor", "isPlayback", "finished", "callbackSent", "gamePaused", "workGeneration", "errorUntil", "", "errorFlashActive", "allButtonsError", "totalErrors", TypedValues.CycleType.S_WAVE_PHASE, "Lcom/arizonagames/feature/minigames/powersequence/PowerSequenceView$Phase;", "feedbackMessageRes", "pendingErrorReplay", "userGlowToken", "lifecycleReady", "soundPlayer", "insetLeft", "insetTop", "insetRight", "insetBottom", "designScale", "", "designOffsetX", "designOffsetY", "chromeLeftOriginX", "chromeRightOriginX", "chromeTopOriginY", "titleSlotWidthPx", "titleSlotHeightPx", "instructionTextHeightDesign", "instructionCardHeightDesign", "phaseSlotHeightDesign", "stageValueSlotHeight", "stageValueSlotWidth", "accentColor", "getAccentColor", "()I", "accentVariant", CasesSameCasesAdapter.NEW, CasesSameCasesAdapter.TOP, "blue", "alpha", "selectionGlowColor", FirebaseAnalytics.Param.INDEX, "onAttachedToWindow", "onDetachedFromWindow", "dispatchKeyEvent", "event", "Landroid/view/KeyEvent;", "onVisibilityAggregated", "isVisible", "onWindowVisibilityChanged", "visibility", "setVisibility", "isActuallyVisible", "restart", "pauseGame", "resumeGame", "beginRoundPlayback", "playSignal", "generation", "handleInput", "color", "handleWrongInput", "showFinished", "postGuarded", "delayMillis", "action", "invalidateWork", "showUserInputGlow", "sound", "requestClose", "appendNextSignal", "flashDurationForRound", "gapDurationForRound", "updateChrome", "updateButtonVisuals", "textView", "stringRes", "size", TtmlNode.BOLD, "configureTextMetrics", "textSizePx", "lineHeightPx", "resourceTextSizePx", "dimenRes", "titleTextSizePx", "configureTitleMetrics", "naturalTitleWidthPx", "naturalTitleHeightPx", "widthPx", "fitTextWidth", "maxWidthPx", "updateTransform", "width", "height", "x", "value", "y", "chromeLeftX", "chromeRightX", "chromeTopY", "layoutChromeLeft", TtmlNode.LEFT, "top", "layoutChromeRight", "rightChromeDesignX", "topChromeDesignY", "measureFixedDesign", "actualTextSlotHeight", "lineHeight", "lineCount", "naturalTextSlotHeight", "setExactChildLayoutParams", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "onLayout", "changed", TtmlNode.RIGHT, "bottom", "measureExact", "measureDesign", "layoutDesign", "instructionCardTopDesign", "buildCrystalOutline", "Lcom/arizonagames/feature/minigames/powersequence/PowerSequenceView$CrystalOutline;", "drawableRes", "PowerBoardView", "CrystalOutline", "Companion", "Phase", "power-sequence"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class PowerSequenceView extends FrameLayout implements Minigame {
    @Deprecated
    public static final float BUTTON_SIZE = 280.0f;
    @Deprecated
    public static final int COLOR_COUNT = 4;
    @Deprecated
    public static final long CORRECT_HOLD_MS = 800;
    @Deprecated
    public static final float CRYSTAL_ART_SIZE = 224.0f;
    @Deprecated
    public static final float CRYSTAL_GLOW_RADIUS = 13.0f;
    @Deprecated
    public static final int CRYSTAL_OUTLINE_STEPS = 16;
    @Deprecated
    public static final float CRYSTAL_OUTLINE_WIDTH = 5.0f;
    private static final Companion Companion = new Companion(null);
    @Deprecated
    public static final int DEFAULT_ACCENT_BLUE = 96;
    @Deprecated
    public static final int DEFAULT_ACCENT_COLOR = -5046432;
    @Deprecated
    public static final int DEFAULT_ACCENT_GREEN = 255;
    @Deprecated
    public static final int DEFAULT_ACCENT_RED = 178;
    @Deprecated
    public static final float DEFAULT_INSTRUCTION_TOP = 196.0f;
    @Deprecated
    public static final float DESIGN_HEIGHT = 1080.0f;
    @Deprecated
    public static final float DESIGN_WIDTH = 1920.0f;
    @Deprecated
    public static final long EARLY_FLASH_DURATION_MS = 600;
    @Deprecated
    public static final long EARLY_GAP_DURATION_MS = 300;
    @Deprecated
    public static final long ERROR_FLASH_MS = 500;
    @Deprecated
    public static final long ERROR_MESSAGE_HOLD_MS = 500;
    @Deprecated
    public static final float INSTRUCTION_CARD_BOTTOM_PADDING = 19.0f;
    @Deprecated
    public static final float INSTRUCTION_CARD_MIN_HEIGHT = 142.0f;
    @Deprecated
    public static final float INSTRUCTION_CARD_WIDTH = 387.0f;
    @Deprecated
    public static final float INSTRUCTION_INFO_LEFT = 21.0f;
    @Deprecated
    public static final float INSTRUCTION_INFO_SIZE = 25.0f;
    @Deprecated
    public static final float INSTRUCTION_TEXT_LEFT = 62.0f;
    @Deprecated
    public static final float INSTRUCTION_TEXT_MIN_HEIGHT = 104.0f;
    @Deprecated
    public static final float INSTRUCTION_TEXT_TOP = 19.0f;
    @Deprecated
    public static final float INSTRUCTION_TEXT_WIDTH = 304.0f;
    @Deprecated
    public static final float INSTRUCTION_TITLE_GAP = 16.0f;
    @Deprecated
    public static final long LATE_FLASH_DURATION_MS = 450;
    @Deprecated
    public static final long LATE_GAP_DURATION_MS = 200;
    @Deprecated
    public static final long LEAD_DELAY_MS = 500;
    @Deprecated
    public static final int MAX_ERRORS = 5;
    @Deprecated
    public static final int MAX_IDENTICAL_SIGNALS = 3;
    @Deprecated
    public static final int MAX_ROUND = 8;
    @Deprecated
    public static final float PHASE_BLOCK_CENTER_X = 960.0f;
    @Deprecated
    public static final float PHASE_BLOCK_CENTER_Y = 208.0f;
    @Deprecated
    public static final float PHASE_BLOCK_HEIGHT = 40.0f;
    @Deprecated
    public static final float PHASE_LINE_HEIGHT = 34.0f;
    @Deprecated
    public static final float PHASE_TEXT_WIDTH = 223.0f;
    @Deprecated
    public static final long STAGE_CUE_DELAY_MS = 200;
    @Deprecated
    public static final long USER_GLOW_MS = 320;
    private int activeColor;
    private boolean allButtonsError;
    private final ImageView backgroundView;
    private final PowerBoardView boardView;
    private final int[] buttonDrawables;
    private boolean callbackSent;
    private float chromeLeftOriginX;
    private float chromeRightOriginX;
    private float chromeTopOriginY;
    private final CustomCardView closeControl;
    private final ArrayList<ImageButton> colorButtons;
    private final int[] colorNames;
    private final PowerSequenceConfig config;
    private final CustomCardView controlHintCard;
    private final ImageView controlHintIcon;
    private final TextView controlHintView;
    private final int[] crystalDrawables;
    private final int[] crystalNames;
    private final PowerSequenceCrystals crystals;
    private float designOffsetX;
    private float designOffsetY;
    private float designScale;
    private boolean errorFlashActive;
    private long errorUntil;
    private int feedbackMessageRes;
    private boolean finished;
    private boolean gamePaused;
    private final int[] glowColors;
    private final Handler handler;
    private int inputIndex;
    private int insetBottom;
    private int insetLeft;
    private int insetRight;
    private int insetTop;
    private final CustomCardView instructionCard;
    private float instructionCardHeightDesign;
    private final ImageView instructionInfo;
    private float instructionTextHeightDesign;
    private final TextView instructionView;
    private boolean isPlayback;
    private boolean lifecycleReady;
    private final int maxRound;
    private Function0<Unit> onCloseRequested;
    private Function1<? super Boolean, Unit> onFinished;
    private boolean pendingErrorReplay;
    private Phase phase;
    private float phaseSlotHeightDesign;
    private final TextView phaseView;
    private int round;
    private final ArrayList<Integer> sequence;
    private final int[] shapeDrawables;
    private final PointF[] shapeLogicalSizes;
    private final MinigameSoundPlayer sharedSoundPlayer;
    private int signalProgressIndex;
    private final TextView signalView;
    private MinigameSoundPlayer soundPlayer;
    private final ImageView stageIconView;
    private final TextView stageLabelView;
    private final PowerSequenceStageStyle stageStyle;
    private float stageValueSlotHeight;
    private float stageValueSlotWidth;
    private final TextView stageValueView;
    private int titleSlotHeightPx;
    private int titleSlotWidthPx;
    private final TextView titleView;
    private int totalErrors;
    private int userGlowToken;
    private int workGeneration;

    @Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
    public static final class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Phase.values().length];
            try {
                iArr[Phase.MEMORY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Phase.REPEAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Phase.CORRECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Phase.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public PowerSequenceView(Context context) {
        this(context, null, null, null, 14, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public PowerSequenceView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, null, null, 12, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public PowerSequenceView(Context context, AttributeSet attributeSet, PowerSequenceConfig config) {
        this(context, attributeSet, config, null, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
    }

    public PowerSequenceView(Context context, AttributeSet attributeSet, PowerSequenceConfig config, MinigameSoundPlayer minigameSoundPlayer) {
        super(context, attributeSet);
        ?? r14;
        int[] iArr;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        this.config = config;
        this.sharedSoundPlayer = minigameSoundPlayer;
        this.handler = new Handler(Looper.getMainLooper());
        ImageView imageView = new ImageView(context);
        this.backgroundView = imageView;
        PowerBoardView powerBoardView = new PowerBoardView(this, context);
        this.boardView = powerBoardView;
        TextView textView = textView(config.getAppearance().getTitleRes(), titleTextSizePx(), true);
        this.titleView = textView;
        TextView textView$default = textView$default(this, config.getAppearance().getInstructionRes(), 20.0f, false, 4, null);
        this.instructionView = textView$default;
        CustomCardView customCardView = new CustomCardView(context, null);
        customCardView.setCorners(8.0f);
        customCardView.setBackground(Color.argb(166, 0, 0, 0));
        customCardView.setImportantForAccessibility(1);
        customCardView.setContentDescription(context.getString(config.getAppearance().getInstructionRes()));
        this.instructionCard = customCardView;
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(config.getAssets().getInfoRes());
        imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView2.setImportantForAccessibility(2);
        imageView2.setContentDescription(null);
        this.instructionInfo = imageView2;
        CustomCardView customCardView2 = new CustomCardView(context, null);
        customCardView2.setCorners(6.0f);
        customCardView2.setBackground(Color.argb(190, 0, 0, 0));
        customCardView2.setImportantForAccessibility(1);
        customCardView2.setContentDescription(context.getString(R.string.power_sequence_control_hint));
        this.controlHintCard = customCardView2;
        ImageView imageView3 = new ImageView(context);
        imageView3.setImageResource(config.getAssets().getMouseRes());
        imageView3.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView3.setImportantForAccessibility(2);
        imageView3.setContentDescription(null);
        this.controlHintIcon = imageView3;
        TextView textView$default2 = textView$default(this, R.string.power_sequence_control_hint, 16.0f, false, 4, null);
        this.controlHintView = textView$default2;
        ImageView imageView4 = new ImageView(context);
        imageView4.setImageResource(config.getAssets().getStageIconRes());
        imageView4.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView4.setImportantForAccessibility(2);
        imageView4.setContentDescription(null);
        this.stageIconView = imageView4;
        TextView textView2 = textView(R.string.power_sequence_stage_label, 20.0f, true);
        this.stageLabelView = textView2;
        TextView textView3 = textView(0, 60.0f, true);
        this.stageValueView = textView3;
        TextView textView4 = textView(0, 30.0f, true);
        this.phaseView = textView4;
        TextView textView$default3 = textView$default(this, 0, 20.0f, false, 4, null);
        this.signalView = textView$default3;
        CustomCardView customCardView3 = new CustomCardView(context, null);
        this.closeControl = customCardView3;
        this.colorButtons = new ArrayList<>(4);
        this.buttonDrawables = new int[]{config.getAssets().getRedButtonRes(), config.getAssets().getBlueButtonRes(), config.getAssets().getGreenButtonRes(), config.getAssets().getYellowButtonRes()};
        this.shapeDrawables = new int[]{config.getAssets().getTriangleShapeRes(), config.getAssets().getSquareShapeRes(), config.getAssets().getCircleShapeRes(), config.getAssets().getDiamondShapeRes()};
        this.shapeLogicalSizes = new PointF[]{new PointF(50.5f, 39.0f), new PointF(48.0f, 48.0f), new PointF(50.0f, 50.0f), new PointF(58.0f, 58.0f)};
        this.glowColors = new int[]{Color.rgb(255, 71, 61), Color.rgb(68, 146, 255), Color.rgb(70, 224, 140), Color.rgb(255, 184, 48)};
        this.colorNames = new int[]{R.string.power_sequence_color_red, R.string.power_sequence_color_blue, R.string.power_sequence_color_green, R.string.power_sequence_color_yellow};
        this.maxRound = RangesKt.coerceIn(config.getRounds(), 1, 8);
        PowerSequenceCrystals crystals = config.getCrystals();
        this.crystals = crystals;
        PowerSequenceStageStyle stageStyle = config.getStageStyle();
        this.stageStyle = stageStyle;
        this.crystalDrawables = crystals != null ? new int[]{crystals.getTriangleRes(), crystals.getSquareRes(), crystals.getCircleRes(), crystals.getDiamondRes()} : null;
        if (crystals != null) {
            r14 = 1;
            iArr = new int[]{crystals.getTriangleNameRes(), crystals.getSquareNameRes(), crystals.getCircleNameRes(), crystals.getDiamondNameRes()};
        } else {
            r14 = 1;
            iArr = null;
        }
        this.crystalNames = iArr;
        this.sequence = new ArrayList<>(8);
        this.round = r14;
        this.activeColor = -1;
        this.phase = Phase.MEMORY;
        this.soundPlayer = minigameSoundPlayer;
        this.designScale = 1.0f;
        this.titleSlotWidthPx = r14;
        this.titleSlotHeightPx = r14;
        this.instructionTextHeightDesign = 104.0f;
        this.instructionCardHeightDesign = 142.0f;
        this.phaseSlotHeightDesign = 40.0f;
        this.stageValueSlotHeight = 60.0f;
        this.stageValueSlotWidth = 132.0f;
        setWillNotDraw(false);
        setImportantForAccessibility(r14);
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        imageView.setImageResource(config.getAppearance().getBackgroundRes());
        imageView.setContentDescription(null);
        customCardView3.setImportantForAccessibility(r14);
        customCardView3.setClickable(r14);
        customCardView3.setFocusable((boolean) r14);
        customCardView3.setContentDescription(context.getString(R.string.power_sequence_close_content_description));
        customCardView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                PowerSequenceView.this.requestClose();
            }
        });
        customCardView3.setBackgroundResource(R.drawable.power_sequence_close);
        textView.setTextColor(-1);
        textView.setGravity(8388659);
        textView.setMaxLines(2);
        textView$default.setTextColor(-1);
        textView$default.setGravity(8388659);
        textView$default.setMaxLines(Integer.MAX_VALUE);
        textView$default2.setTextColor(-1);
        textView$default2.setGravity(17);
        textView$default2.setMaxLines(2);
        customCardView2.setVisibility(8);
        textView2.setTextColor(-1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        textView3.setTextColor(getAccentColor());
        textView3.setMaxLines(1);
        textView3.setSingleLine(true);
        textView3.setHorizontallyScrolling(true);
        textView4.setTextColor(-1);
        textView4.setGravity(17);
        textView4.setMaxLines(1);
        textView4.setSingleLine(true);
        textView$default3.setTextColor(stageStyle.getSignalColor());
        textView$default3.setGravity(17);
        textView$default3.setMaxLines(2);
        powerBoardView.setContentDescription(context.getString(config.getAppearance().getInstructionRes()));
        addView(imageView);
        addView(powerBoardView);
        addView(textView);
        addView(customCardView);
        customCardView.addView(imageView2);
        customCardView.addView(textView$default);
        customCardView2.addView(imageView3);
        customCardView2.addView(textView$default2);
        addView(customCardView2);
        addView(imageView4);
        addView(textView2);
        addView(textView3);
        addView(textView4);
        addView(textView$default3);
        addView(customCardView3);
        ViewCompat.setOnApplyWindowInsetsListener(this, new OnApplyWindowInsetsListener() {
            @Override
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return PowerSequenceView._init_$lambda$1(PowerSequenceView.this, view, windowInsetsCompat);
            }
        });
        for (final int i = 0; i < 4; i++) {
            ImageButton imageButton = new ImageButton(context);
            if (this.crystalDrawables != null && this.crystalNames != null) {
                imageButton.setBackground(null);
                imageButton.setImageResource(this.crystalDrawables[i]);
                imageButton.setContentDescription(context.getString(R.string.power_sequence_crystal_description, context.getString(this.crystalNames[i])));
            } else {
                imageButton.setBackgroundResource(this.buttonDrawables[i]);
                imageButton.setImageResource(this.shapeDrawables[i]);
                imageButton.setContentDescription(context.getString(R.string.power_sequence_button_description, context.getString(this.colorNames[i])));
            }
            imageButton.setScaleType(ImageView.ScaleType.FIT_CENTER);
            imageButton.setPadding(0, 0, 0, 0);
            imageButton.setStateListAnimator(null);
            imageButton.setFocusable(true);
            imageButton.setImportantForAccessibility(1);
            imageButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    PowerSequenceView.this.handleInput(i);
                }
            });
            this.colorButtons.add(imageButton);
            addView(imageButton);
        }
        this.boardView.prepareCrystalOutlines();
        restart();
        setFocusableInTouchMode(true);
        this.lifecycleReady = true;
    }

    public PowerSequenceView(Context context, AttributeSet attributeSet, PowerSequenceConfig powerSequenceConfig, MinigameSoundPlayer minigameSoundPlayer, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet, (i & 4) != 0 ? new PowerSequenceConfig(null, null, 0, null, null, 31, null) : powerSequenceConfig, (i & 8) != 0 ? null : minigameSoundPlayer);
    }

    @Override
    public View getView() {
        return this;
    }

    @Override
    public Function1<Boolean, Unit> getOnFinished() {
        return this.onFinished;
    }

    @Override
    public void setOnFinished(Function1<? super Boolean, Unit> function1) {
        this.onFinished = function1;
    }

    @Override
    public Function0<Unit> getOnCloseRequested() {
        return this.onCloseRequested;
    }

    @Override
    public void setOnCloseRequested(Function0<Unit> function0) {
        this.onCloseRequested = function0;
    }

    public final int getAccentColor() {
        return this.config.getAppearance().getAccentColor();
    }

    static int accentVariant$default(PowerSequenceView powerSequenceView, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 8) != 0) {
            i4 = 255;
        }
        return powerSequenceView.accentVariant(i, i2, i3, i4);
    }

    private final int accentVariant(int i, int i2, int i3, int i4) {
        return Color.argb(i4, RangesKt.coerceIn((Color.red(getAccentColor()) * i) / 178, 0, 255), RangesKt.coerceIn((Color.green(getAccentColor()) * i2) / 255, 0, 255), RangesKt.coerceIn((Color.blue(getAccentColor()) * i3) / 96, 0, 255));
    }

    public final int selectionGlowColor(int i) {
        return getAccentColor() == -5046432 ? this.glowColors[i] : getAccentColor();
    }

    static final WindowInsetsCompat _init_$lambda$1(PowerSequenceView powerSequenceView, View view, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        Intrinsics.checkNotNullParameter(insets, "insets");
        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        powerSequenceView.insetLeft = insets2.left;
        powerSequenceView.insetTop = insets2.top;
        powerSequenceView.insetRight = insets2.right;
        powerSequenceView.insetBottom = insets2.bottom;
        powerSequenceView.requestLayout();
        return insets;
    }

    @Override
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.soundPlayer == null) {
            this.soundPlayer = this.sharedSoundPlayer;
        }
        if (this.lifecycleReady && this.gamePaused) {
            resumeGame();
        }
    }

    @Override
    protected void onDetachedFromWindow() {
        MinigameSoundPlayer minigameSoundPlayer;
        if (this.lifecycleReady) {
            pauseGame();
        }
        MinigameSoundPlayer minigameSoundPlayer2 = this.soundPlayer;
        if (minigameSoundPlayer2 != null) {
            minigameSoundPlayer2.stop();
        }
        if (this.sharedSoundPlayer == null && (minigameSoundPlayer = this.soundPlayer) != null) {
            minigameSoundPlayer.release();
        }
        this.soundPlayer = null;
        super.onDetachedFromWindow();
    }

    @Override
    public boolean dispatchKeyEvent(KeyEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getKeyCode() == 111 && event.getAction() == 1) {
            requestClose();
            return true;
        }
        return super.dispatchKeyEvent(event);
    }

    @Override
    public void onVisibilityAggregated(boolean z) {
        super.onVisibilityAggregated(z);
        if (this.lifecycleReady) {
            if (z && isActuallyVisible()) {
                resumeGame();
            } else {
                pauseGame();
            }
        }
    }

    @Override
    protected void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (this.lifecycleReady) {
            if (i == 0 && isActuallyVisible()) {
                resumeGame();
            } else {
                pauseGame();
            }
        }
    }

    @Override
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (this.lifecycleReady) {
            if (i == 0 && isActuallyVisible()) {
                resumeGame();
            } else {
                pauseGame();
            }
        }
    }

    private final boolean isActuallyVisible() {
        return this.lifecycleReady && isShown() && getWindowVisibility() == 0 && getVisibility() == 0;
    }

    @Override
    public void restart() {
        invalidateWork();
        this.round = 1;
        this.inputIndex = 0;
        this.signalProgressIndex = 0;
        this.activeColor = -1;
        this.isPlayback = false;
        this.finished = false;
        this.callbackSent = false;
        this.errorUntil = 0L;
        this.errorFlashActive = false;
        this.allButtonsError = false;
        this.totalErrors = 0;
        this.phase = Phase.MEMORY;
        this.feedbackMessageRes = 0;
        this.pendingErrorReplay = false;
        this.sequence.clear();
        appendNextSignal();
        this.gamePaused = true ^ isActuallyVisible();
        updateChrome();
        updateButtonVisuals();
        if (this.gamePaused) {
            return;
        }
        beginRoundPlayback();
    }

    @Override
    public void pauseGame() {
        if (this.gamePaused) {
            return;
        }
        this.gamePaused = true;
        invalidateWork();
        this.activeColor = -1;
        this.isPlayback = false;
        this.signalProgressIndex = 0;
        this.errorFlashActive = false;
        this.errorUntil = 0L;
        this.allButtonsError = false;
        MinigameSoundPlayer minigameSoundPlayer = this.soundPlayer;
        if (minigameSoundPlayer != null) {
            minigameSoundPlayer.stop();
        }
        updateButtonVisuals();
        this.boardView.invalidate();
    }

    @Override
    public void resumeGame() {
        if (this.gamePaused && !this.finished && isActuallyVisible()) {
            this.gamePaused = false;
            if (this.pendingErrorReplay) {
                this.phase = Phase.ERROR;
                updateChrome();
                updateButtonVisuals();
                postGuarded(500L, this.workGeneration, new Function0() {
                    @Override
                    public final Object invoke() {
                        return PowerSequenceView.resumeGame$lambda$0(PowerSequenceView.this);
                    }
                });
                return;
            }
            beginRoundPlayback();
        }
    }

    static final Unit resumeGame$lambda$0(PowerSequenceView powerSequenceView) {
        if (powerSequenceView.pendingErrorReplay) {
            powerSequenceView.pendingErrorReplay = false;
            powerSequenceView.feedbackMessageRes = 0;
            powerSequenceView.beginRoundPlayback();
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    private final void beginRoundPlayback() {
        if (this.gamePaused || this.finished || !isActuallyVisible()) {
            return;
        }
        invalidateWork();
        this.isPlayback = true;
        this.phase = Phase.MEMORY;
        this.feedbackMessageRes = 0;
        this.pendingErrorReplay = false;
        this.inputIndex = 0;
        this.signalProgressIndex = 0;
        this.activeColor = -1;
        updateChrome();
        updateButtonVisuals();
        final int i = this.workGeneration;
        postGuarded(500L, i, new Function0() {
            @Override
            public final Object invoke() {
                return PowerSequenceView.beginRoundPlayback$lambda$0(PowerSequenceView.this, i);
            }
        });
    }

    static final Unit beginRoundPlayback$lambda$0(PowerSequenceView powerSequenceView, int i) {
        powerSequenceView.playSignal(0, i);
        return Unit.INSTANCE;
    }

    private final void playSignal(final int i, final int i2) {
        if (i2 != this.workGeneration || this.gamePaused || this.finished || i >= this.sequence.size()) {
            return;
        }
        this.phase = Phase.MEMORY;
        Integer num = this.sequence.get(i);
        Intrinsics.checkNotNullExpressionValue(num, "get(...)");
        this.activeColor = num.intValue();
        this.signalProgressIndex = i;
        sound().playSignal(this.activeColor);
        updateChrome();
        updateButtonVisuals();
        postGuarded(flashDurationForRound(), i2, new Function0() {
            @Override
            public final Object invoke() {
                return PowerSequenceView.playSignal$lambda$0(PowerSequenceView.this, i, i2);
            }
        });
    }

    static final Unit playSignal$lambda$0(final PowerSequenceView powerSequenceView, final int i, final int i2) {
        powerSequenceView.activeColor = -1;
        powerSequenceView.updateButtonVisuals();
        if (i + 1 < powerSequenceView.sequence.size()) {
            powerSequenceView.postGuarded(powerSequenceView.gapDurationForRound(), i2, new Function0() {
                @Override
                public final Object invoke() {
                    Unit playSignal$lambda$0$0;
                    playSignal$lambda$0$0 = PowerSequenceView.playSignal$lambda$0$0(PowerSequenceView.this, i, i2);
                    return playSignal$lambda$0$0;
                }
            });
        } else {
            powerSequenceView.isPlayback = false;
            powerSequenceView.phase = Phase.REPEAT;
            powerSequenceView.inputIndex = 0;
            powerSequenceView.signalProgressIndex = 0;
            powerSequenceView.updateChrome();
            powerSequenceView.updateButtonVisuals();
        }
        return Unit.INSTANCE;
    }

    public static final Unit playSignal$lambda$0$0(PowerSequenceView powerSequenceView, int i, int i2) {
        powerSequenceView.playSignal(i + 1, i2);
        return Unit.INSTANCE;
    }

    public final void handleInput(int i) {
        if (!isActuallyVisible() || this.gamePaused || this.finished || this.isPlayback || this.phase != Phase.REPEAT || this.errorFlashActive || this.inputIndex >= this.sequence.size()) {
            return;
        }
        Integer num = this.sequence.get(this.inputIndex);
        if (num == null || num.intValue() != i) {
            handleWrongInput();
            return;
        }
        sound().playSignal(i);
        showUserInputGlow(i);
        int i2 = this.inputIndex + 1;
        this.inputIndex = i2;
        this.signalProgressIndex = i2;
        this.phase = Phase.REPEAT;
        updateChrome();
        this.boardView.invalidate();
        if (this.inputIndex < this.sequence.size()) {
            return;
        }
        this.phase = Phase.CORRECT;
        updateChrome();
        updateButtonVisuals();
        int i3 = this.workGeneration;
        postGuarded(200L, i3, new Function0() {
            @Override
            public final Object invoke() {
                return PowerSequenceView.handleInput$lambda$0(PowerSequenceView.this);
            }
        });
        postGuarded(800L, i3, new Function0() {
            @Override
            public final Object invoke() {
                return PowerSequenceView.handleInput$lambda$1(PowerSequenceView.this);
            }
        });
    }

    static final Unit handleInput$lambda$0(PowerSequenceView powerSequenceView) {
        powerSequenceView.sound().playStageComplete();
        return Unit.INSTANCE;
    }

    static final Unit handleInput$lambda$1(PowerSequenceView powerSequenceView) {
        int i = powerSequenceView.round;
        if (i >= powerSequenceView.maxRound) {
            powerSequenceView.showFinished();
        } else {
            powerSequenceView.round = i + 1;
            powerSequenceView.appendNextSignal();
            powerSequenceView.beginRoundPlayback();
        }
        return Unit.INSTANCE;
    }

    private final void handleWrongInput() {
        if (this.finished) {
            return;
        }
        int i = this.totalErrors + 1;
        this.totalErrors = i;
        boolean z = i >= 5;
        if (z) {
            this.totalErrors = 0;
            this.round = 1;
            this.sequence.clear();
            appendNextSignal();
            this.pendingErrorReplay = true;
        }
        invalidateWork();
        this.isPlayback = false;
        this.phase = Phase.ERROR;
        this.activeColor = -1;
        this.inputIndex = 0;
        this.signalProgressIndex = 0;
        this.feedbackMessageRes = z ? R.string.power_sequence_too_many_errors : 0;
        this.errorUntil = SystemClock.uptimeMillis() + 500;
        this.errorFlashActive = true;
        this.allButtonsError = true;
        sound().playError();
        updateChrome();
        updateButtonVisuals();
        this.boardView.invalidate();
        final int i2 = this.workGeneration;
        postGuarded(500L, i2, new Function0() {
            @Override
            public final Object invoke() {
                return PowerSequenceView.handleWrongInput$lambda$0(PowerSequenceView.this, i2);
            }
        });
    }

    static final Unit handleWrongInput$lambda$0(final PowerSequenceView powerSequenceView, int i) {
        powerSequenceView.errorUntil = 0L;
        powerSequenceView.errorFlashActive = false;
        powerSequenceView.allButtonsError = false;
        if (powerSequenceView.pendingErrorReplay) {
            powerSequenceView.postGuarded(500L, i, new Function0() {
                @Override
                public final Object invoke() {
                    Unit handleWrongInput$lambda$0$0;
                    handleWrongInput$lambda$0$0 = PowerSequenceView.handleWrongInput$lambda$0$0(PowerSequenceView.this);
                    return handleWrongInput$lambda$0$0;
                }
            });
        } else {
            powerSequenceView.feedbackMessageRes = 0;
            powerSequenceView.beginRoundPlayback();
        }
        powerSequenceView.updateChrome();
        powerSequenceView.updateButtonVisuals();
        powerSequenceView.boardView.invalidate();
        return Unit.INSTANCE;
    }

    public static final Unit handleWrongInput$lambda$0$0(PowerSequenceView powerSequenceView) {
        if (powerSequenceView.pendingErrorReplay) {
            powerSequenceView.pendingErrorReplay = false;
            powerSequenceView.feedbackMessageRes = 0;
            powerSequenceView.beginRoundPlayback();
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    private final void showFinished() {
        if (this.finished || !isActuallyVisible()) {
            return;
        }
        this.finished = true;
        invalidateWork();
        this.activeColor = -1;
        this.pendingErrorReplay = false;
        this.isPlayback = false;
        this.phase = Phase.CORRECT;
        this.errorFlashActive = false;
        this.allButtonsError = false;
        sound().playGameComplete();
        updateButtonVisuals();
        if (this.callbackSent) {
            return;
        }
        this.callbackSent = true;
        Function1<Boolean, Unit> onFinished = getOnFinished();
        if (onFinished != null) {
            onFinished.invoke(true);
        }
    }

    private final void postGuarded(long j, final int i, final Function0<Unit> function0) {
        this.handler.postDelayed(new Runnable() {
            @Override
            public final void run() {
                PowerSequenceView.postGuarded$lambda$0(i, this, function0);
            }
        }, j);
    }

    static final void postGuarded$lambda$0(int i, PowerSequenceView powerSequenceView, Function0 function0) {
        if (i != powerSequenceView.workGeneration || powerSequenceView.gamePaused || powerSequenceView.finished) {
            return;
        }
        if (!powerSequenceView.isActuallyVisible()) {
            powerSequenceView.pauseGame();
        } else {
            function0.invoke();
        }
    }

    private final void invalidateWork() {
        this.workGeneration++;
        this.userGlowToken++;
        this.handler.removeCallbacksAndMessages(null);
    }

    private final void showUserInputGlow(int i) {
        if (i < 0 || i >= 4) {
            return;
        }
        this.activeColor = i;
        final int i2 = this.userGlowToken + 1;
        this.userGlowToken = i2;
        final int i3 = this.workGeneration;
        updateButtonVisuals();
        this.handler.postDelayed(new Runnable() {
            @Override
            public final void run() {
                PowerSequenceView.showUserInputGlow$lambda$0(i2, this, i3);
            }
        }, 320L);
    }

    static final void showUserInputGlow$lambda$0(int i, PowerSequenceView powerSequenceView, int i2) {
        if (i == powerSequenceView.userGlowToken && i2 == powerSequenceView.workGeneration && !powerSequenceView.gamePaused && !powerSequenceView.finished && powerSequenceView.isActuallyVisible()) {
            powerSequenceView.activeColor = -1;
            powerSequenceView.updateButtonVisuals();
        }
    }

    private final MinigameSoundPlayer sound() {
        MinigameSoundPlayer minigameSoundPlayer = this.soundPlayer;
        if (minigameSoundPlayer == null) {
            MinigameSoundPlayer minigameSoundPlayer2 = this.sharedSoundPlayer;
            if (minigameSoundPlayer2 == null) {
                MinigameSoundPlayer minigameSoundPlayer3 = new MinigameSoundPlayer();
                this.soundPlayer = minigameSoundPlayer3;
                return minigameSoundPlayer3;
            }
            return minigameSoundPlayer2;
        }
        return minigameSoundPlayer;
    }

    public final void requestClose() {
        pauseGame();
        Function0<Unit> onCloseRequested = getOnCloseRequested();
        if (onCloseRequested != null) {
            onCloseRequested.invoke();
        }
    }

    private final void appendNextSignal() {
        int size;
        Integer num = (Integer) CollectionsKt.lastOrNull((List<? extends Object>) this.sequence);
        if (num == null) {
            size = 0;
        } else {
            ArrayList arrayList = new ArrayList();
            for (Object obj : CollectionsKt.asReversedMutable(this.sequence)) {
                int intValue = ((Number) obj).intValue();
                if (num == null || intValue != num.intValue()) {
                    break;
                }
                arrayList.add(obj);
            }
            size = arrayList.size();
        }
        int nextInt = Random.Default.nextInt(4);
        while (size >= 3 && num != null && nextInt == num.intValue()) {
            nextInt = Random.Default.nextInt(4);
        }
        this.sequence.add(Integer.valueOf(nextInt));
    }

    private final long flashDurationForRound() {
        return this.round <= 4 ? 600L : 450L;
    }

    private final long gapDurationForRound() {
        return this.round <= 4 ? 300L : 200L;
    }

    private final void updateChrome() {
        int i;
        this.stageValueView.setText(getContext().getString(R.string.power_sequence_stage_value, Integer.valueOf(this.round), Integer.valueOf(this.maxRound)));
        TextView textView = this.phaseView;
        Context context = getContext();
        int i2 = WhenMappings.$EnumSwitchMapping$0[this.phase.ordinal()];
        if (i2 == 1) {
            i = R.string.power_sequence_phase_memory;
        } else if (i2 == 2) {
            i = R.string.power_sequence_phase_repeat;
        } else if (i2 == 3) {
            i = R.string.power_sequence_phase_correct;
        } else if (i2 != 4) {
            throw new NoWhenBranchMatchedException();
        } else {
            i = R.string.power_sequence_phase_error;
        }
        textView.setText(context.getString(i));
        if (this.feedbackMessageRes != 0) {
            this.signalView.setText(getContext().getString(this.feedbackMessageRes));
            return;
        }
        Phase phase = this.phase;
        Phase phase2 = Phase.MEMORY;
        TextView textView2 = this.signalView;
        if (phase == phase2) {
            textView2.setText(getContext().getString(R.string.power_sequence_signal_memory, Integer.valueOf(RangesKt.coerceAtMost(this.signalProgressIndex + 1, this.round)), Integer.valueOf(this.round)));
        } else {
            textView2.setText(getContext().getString(R.string.power_sequence_signal_input, Integer.valueOf(RangesKt.coerceAtMost(this.inputIndex, this.round)), Integer.valueOf(this.round)));
        }
    }

    private final void updateButtonVisuals() {
        Iterator<T> it = this.colorButtons.iterator();
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = true;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ImageButton imageButton = (ImageButton) next;
            z2 = (this.activeColor == i && this.crystals == null) ? false : false;
            float f = 1.0f;
            imageButton.setAlpha((this.gamePaused || this.finished) ? 0.62f : 1.0f);
            imageButton.setScaleX(z2 ? 1.08f : 1.0f);
            if (z2) {
                f = 1.08f;
            }
            imageButton.setScaleY(f);
            i = i2;
        }
        if (!this.gamePaused && !this.finished && this.phase == Phase.REPEAT && !this.isPlayback && !this.errorFlashActive) {
            z = true;
        }
        for (ImageButton imageButton2 : this.colorButtons) {
            imageButton2.setEnabled(z);
        }
        this.boardView.setActiveColor(this.activeColor);
        this.boardView.setAllButtonsError(this.allButtonsError);
        this.boardView.invalidate();
    }

    static TextView textView$default(PowerSequenceView powerSequenceView, int i, float f, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        return powerSequenceView.textView(i, f, z);
    }

    private final TextView textView(int i, float f, boolean z) {
        int i2;
        TextView textView = new TextView(getContext());
        if (i != 0) {
            textView.setText(i);
        }
        textView.setIncludeFontPadding(false);
        textView.setTextSize(0, f);
        Context context = textView.getContext();
        if (z) {
            i2 = ru.mrlargha.commonui.R.font.heading_now_66_bold;
        } else {
            i2 = ru.mrlargha.commonui.R.font.heading_now_64_regular;
        }
        textView.setTypeface(ResourcesCompat.getFont(context, i2));
        return textView;
    }

    private final void configureTextMetrics(TextView textView, float f, float f2) {
        textView.setTextSize(0, f);
        Paint.FontMetrics fontMetrics = textView.getPaint().getFontMetrics();
        textView.setLineSpacing(f2 - (fontMetrics.descent - fontMetrics.ascent), 1.0f);
    }

    private final float resourceTextSizePx(int i) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        return getResources().getDimension(i) * (displayMetrics.scaledDensity / RangesKt.coerceAtLeast(displayMetrics.density, 0.1f));
    }

    private final float titleTextSizePx() {
        return resourceTextSizePx(ru.mrlargha.commonui.R.dimen._12sdp);
    }

    private final float configureTitleMetrics(float f) {
        this.titleView.setTextSize(0, f);
        Paint.FontMetrics fontMetrics = this.titleView.getPaint().getFontMetrics();
        float f2 = fontMetrics.descent - fontMetrics.ascent;
        float max = Math.max(f2, f);
        this.titleView.setLineSpacing(max - f2, 1.0f);
        return max;
    }

    private final float naturalTitleWidthPx() {
        Float valueOf;
        Iterator it = StringsKt.split$default((CharSequence) this.titleView.getText().toString(), new char[]{'\n'}, false, 0, 6, (Object) null).iterator();
        if (it.hasNext()) {
            float measureText = this.titleView.getPaint().measureText((String) it.next());
            while (it.hasNext()) {
                measureText = Math.max(measureText, this.titleView.getPaint().measureText((String) it.next()));
            }
            valueOf = Float.valueOf(measureText);
        } else {
            valueOf = null;
        }
        if (valueOf != null) {
            return valueOf.floatValue();
        }
        return 0.0f;
    }

    private final int naturalTitleHeightPx(int i, float f) {
        String obj = this.titleView.getText().toString();
        int i2 = 0;
        for (int i3 = 0; i3 < obj.length(); i3++) {
            if (obj.charAt(i3) == '\n') {
                i2++;
            }
        }
        int coerceAtMost = RangesKt.coerceAtMost(i2 + 1, 2);
        Paint.FontMetrics fontMetrics = this.titleView.getPaint().getFontMetrics();
        float max = ((coerceAtMost - 1) * f) + Math.max(f, fontMetrics.descent - fontMetrics.ascent);
        this.titleView.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(1, (int) Math.rint(f + max)), Integer.MIN_VALUE));
        return MathKt.roundToInt(Math.max(max, this.titleView.getMeasuredHeight()));
    }

    private final void fitTextWidth(TextView textView, float f) {
        Float valueOf;
        textView.setTextScaleX(1.0f);
        Iterator it = StringsKt.split$default((CharSequence) textView.getText().toString(), new char[]{'\n'}, false, 0, 6, (Object) null).iterator();
        if (it.hasNext()) {
            float measureText = textView.getPaint().measureText((String) it.next());
            while (it.hasNext()) {
                measureText = Math.max(measureText, textView.getPaint().measureText((String) it.next()));
            }
            valueOf = Float.valueOf(measureText);
        } else {
            valueOf = null;
        }
        float floatValue = valueOf != null ? valueOf.floatValue() : 0.0f;
        if (floatValue <= f || floatValue <= 0.0f) {
            return;
        }
        textView.setTextScaleX(f / floatValue);
    }

    private final void updateTransform(int i, int i2) {
        float max = Math.max(1, (i - this.insetLeft) - this.insetRight);
        float max2 = Math.max(1, (i2 - this.insetTop) - this.insetBottom);
        float min = Math.min(max / 1920.0f, max2 / 1080.0f);
        this.designScale = min;
        int i3 = this.insetLeft;
        this.designOffsetX = i3 + ((max - (min * 1920.0f)) / 2.0f);
        int i4 = this.insetTop;
        this.designOffsetY = i4 + ((max2 - (1080.0f * min)) / 2.0f);
        this.chromeLeftOriginX = i3;
        this.chromeRightOriginX = (i - this.insetRight) - (min * 1920.0f);
        this.chromeTopOriginY = i4;
    }

    private final int x(float f) {
        return (int) Math.rint(this.designOffsetX + (f * this.designScale));
    }

    private final int y(float f) {
        return (int) Math.rint(this.designOffsetY + (f * this.designScale));
    }

    private final int size(float f) {
        return Math.max(1, (int) Math.rint(f * this.designScale));
    }

    private final int chromeLeftX(float f) {
        return (int) Math.rint(this.chromeLeftOriginX + (f * this.designScale));
    }

    private final int chromeRightX(float f) {
        return (int) Math.rint(this.chromeRightOriginX + (f * this.designScale));
    }

    private final int chromeTopY(float f) {
        return (int) Math.rint(this.chromeTopOriginY + (f * this.designScale));
    }

    private final void layoutChromeLeft(View view, float f, float f2) {
        view.layout(chromeLeftX(f), chromeTopY(f2), chromeLeftX(f) + view.getMeasuredWidth(), chromeTopY(f2) + view.getMeasuredHeight());
    }

    private final void layoutChromeRight(View view, float f, float f2) {
        view.layout(chromeRightX(f), chromeTopY(f2), chromeRightX(f) + view.getMeasuredWidth(), chromeTopY(f2) + view.getMeasuredHeight());
    }

    public final float rightChromeDesignX(float f) {
        return f + ((this.chromeRightOriginX - this.designOffsetX) / this.designScale);
    }

    public final float topChromeDesignY(float f) {
        return f + ((this.chromeTopOriginY - this.designOffsetY) / this.designScale);
    }

    private final void measureFixedDesign(View view, float f, float f2) {
        view.measure(View.MeasureSpec.makeMeasureSpec(size(f), 1073741824), View.MeasureSpec.makeMeasureSpec(size(f2), 1073741824));
    }

    private final float actualTextSlotHeight(TextView textView, float f, int i) {
        float size = size(f);
        Paint.FontMetrics fontMetrics = textView.getPaint().getFontMetrics();
        return (((i - 1) * size) + Math.max(size, fontMetrics.descent - fontMetrics.ascent)) / this.designScale;
    }

    private final float naturalTextSlotHeight(TextView textView, float f) {
        textView.measure(View.MeasureSpec.makeMeasureSpec(size(f), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        Paint.FontMetrics fontMetrics = textView.getPaint().getFontMetrics();
        return Math.max(textView.getMeasuredHeight(), fontMetrics.descent - fontMetrics.ascent) / this.designScale;
    }

    private final void setExactChildLayoutParams(View view, float f, float f2) {
        int size = size(f);
        int size2 = size(f2);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            layoutParams2 = new FrameLayout.LayoutParams(size, size2);
        }
        if (layoutParams2.width == size && layoutParams2.height == size2) {
            return;
        }
        layoutParams2.width = size;
        layoutParams2.height = size2;
        view.setLayoutParams(layoutParams2);
    }

    @Override
    protected void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        updateTransform(size, size2);
        int max = Math.max(1, (chromeRightX(1403.0f) - chromeLeftX(48.0f)) - size(24.0f));
        float configureTitleMetrics = configureTitleMetrics(titleTextSizePx());
        int min = Math.min(max, Math.max(size(387.0f), (int) Math.rint(naturalTitleWidthPx())));
        this.titleSlotWidthPx = min;
        this.titleSlotHeightPx = naturalTitleHeightPx(min, configureTitleMetrics);
        configureTextMetrics(this.instructionView, size(20.0f), size(26.0f));
        float max2 = Math.max(104.0f, naturalTextSlotHeight(this.instructionView, 304.0f));
        this.instructionTextHeightDesign = max2;
        this.instructionCardHeightDesign = Math.max(142.0f, max2 + 19.0f + 19.0f);
        configureTextMetrics(this.controlHintView, size(16.0f), size(20.0f));
        configureTextMetrics(this.stageLabelView, size(20.0f), size(24.0f));
        fitTextWidth(this.stageLabelView, size(152.0f));
        configureTextMetrics(this.stageValueView, size(60.0f), size(60.0f));
        Iterator<Integer> it = new IntRange(1, this.maxRound).iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        IntIterator intIterator = (IntIterator) it;
        float measureText = this.stageValueView.getPaint().measureText(getContext().getResources().getString(R.string.power_sequence_stage_value, Integer.valueOf(intIterator.nextInt()), Integer.valueOf(this.maxRound)));
        while (it.hasNext()) {
            measureText = Math.max(measureText, this.stageValueView.getPaint().measureText(getContext().getResources().getString(R.string.power_sequence_stage_value, Integer.valueOf(intIterator.nextInt()), Integer.valueOf(this.maxRound))));
        }
        this.stageValueSlotWidth = Math.max(132.0f, (measureText / this.designScale) + 8.0f);
        this.stageValueSlotHeight = actualTextSlotHeight(this.stageValueView, 60.0f, 1);
        configureTextMetrics(this.phaseView, size(30.0f), size(34.0f));
        this.phaseSlotHeightDesign = Math.max(actualTextSlotHeight(this.phaseView, 34.0f, 1), naturalTextSlotHeight(this.phaseView, 223.0f));
        configureTextMetrics(this.signalView, size(20.0f), size(26.0f));
        measureExact(this.backgroundView, size, size2);
        measureExact(this.boardView, size, size2);
        setExactChildLayoutParams(this.instructionInfo, 25.0f, 25.0f);
        setExactChildLayoutParams(this.instructionView, 304.0f, this.instructionTextHeightDesign);
        measureExact(this.titleView, this.titleSlotWidthPx, this.titleSlotHeightPx);
        measureFixedDesign(this.instructionCard, 387.0f, this.instructionCardHeightDesign);
        measureDesign(this.instructionInfo, 25.0f, 25.0f);
        measureFixedDesign(this.instructionView, 304.0f, this.instructionTextHeightDesign);
        measureFixedDesign(this.controlHintCard, 332.0f, 60.0f);
        measureDesign(this.controlHintIcon, 32.0f, 32.0f);
        measureFixedDesign(this.controlHintView, 270.0f, 44.0f);
        measureDesign(this.stageIconView, 96.0f, 96.0f);
        measureFixedDesign(this.stageLabelView, 152.0f, 24.0f);
        measureFixedDesign(this.stageValueView, this.stageValueSlotWidth, this.stageValueSlotHeight);
        measureFixedDesign(this.phaseView, 223.0f, this.phaseSlotHeightDesign);
        measureFixedDesign(this.signalView, 360.0f, 52.0f);
        measureFixedDesign(this.closeControl, 120.0f, 120.0f);
        int i3 = 0;
        for (Object obj : this.colorButtons) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ImageButton imageButton = (ImageButton) obj;
            PointF pointF = this.crystals != null ? new PointF(224.0f, 224.0f) : this.shapeLogicalSizes[i3];
            int roundToInt = MathKt.roundToInt(((280.0f - pointF.x) * this.designScale) / 2.0f);
            int roundToInt2 = MathKt.roundToInt(((280.0f - pointF.y) * this.designScale) / 2.0f);
            if (imageButton.getPaddingLeft() != roundToInt || imageButton.getPaddingTop() != roundToInt2 || imageButton.getPaddingRight() != roundToInt || imageButton.getPaddingBottom() != roundToInt2) {
                imageButton.setPadding(roundToInt, roundToInt2, roundToInt, roundToInt2);
            }
            measureDesign(imageButton, 280.0f, 280.0f);
            i3 = i4;
        }
    }

    @Override
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = 0;
        this.backgroundView.layout(0, 0, getWidth(), getHeight());
        this.boardView.layout(0, 0, getWidth(), getHeight());
        layoutChromeLeft(this.titleView, 48.0f, 48.0f);
        layoutChromeLeft(this.instructionCard, 48.0f, instructionCardTopDesign());
        float f = ((this.instructionTextHeightDesign - 25.0f) / 2.0f) + 19.0f;
        this.instructionInfo.layout(size(21.0f), size(f), size(21.0f) + this.instructionInfo.getMeasuredWidth(), size(f) + this.instructionInfo.getMeasuredHeight());
        this.instructionView.layout(size(62.0f), size(19.0f), size(62.0f) + this.instructionView.getMeasuredWidth(), size(19.0f) + this.instructionView.getMeasuredHeight());
        layoutDesign(this.controlHintCard, 1540.0f, 956.0f);
        this.controlHintIcon.layout(size(9.0f), size(14.0f), size(9.0f) + this.controlHintIcon.getMeasuredWidth(), size(14.0f) + this.controlHintIcon.getMeasuredHeight());
        this.controlHintView.layout(size(50.0f), size(8.0f), size(50.0f) + this.controlHintView.getMeasuredWidth(), size(8.0f) + this.controlHintView.getMeasuredHeight());
        float shiftX = this.stageStyle.getShiftX();
        layoutChromeRight(this.stageIconView, 1403.0f + shiftX, 54.0f);
        float f2 = shiftX + 1519.0f;
        layoutChromeRight(this.stageLabelView, f2, 54.0f);
        layoutChromeRight(this.stageValueView, f2, 82.0f - ((this.stageValueSlotHeight - 60.0f) / 2.0f));
        layoutDesign(this.phaseView, 848.5f, 208.0f - (this.phaseSlotHeightDesign / 2.0f));
        layoutDesign(this.signalView, 780.0f, 234.0f);
        layoutChromeRight(this.closeControl, 1759.0f, 36.0f);
        PointF[] pointFArr = {new PointF(670.0f, 282.0f), new PointF(970.0f, 282.0f), new PointF(670.0f, 570.0f), new PointF(970.0f, 570.0f)};
        for (Object obj : this.colorButtons) {
            int i6 = i5 + 1;
            if (i5 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            layoutDesign((ImageButton) obj, pointFArr[i5].x, pointFArr[i5].y);
            i5 = i6;
        }
    }

    private final void measureExact(View view, int i, int i2) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(i2, 1073741824));
    }

    private final void measureDesign(View view, float f, float f2) {
        view.measure(View.MeasureSpec.makeMeasureSpec(size(f), 1073741824), View.MeasureSpec.makeMeasureSpec(size(f2), Integer.MIN_VALUE));
    }

    private final void layoutDesign(View view, float f, float f2) {
        view.layout(x(f), y(f2), x(f) + view.getMeasuredWidth(), y(f2) + view.getMeasuredHeight());
    }

    private final float instructionCardTopDesign() {
        return (Math.max(chromeTopY(196.0f), (chromeTopY(48.0f) + this.titleView.getMeasuredHeight()) + size(16.0f)) - this.chromeTopOriginY) / this.designScale;
    }

    @Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u001e\u001a\u00020\u001fJ\u0010\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\"H\u0014J#\u0010#\u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\"2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020&0%H\u0002¢\u0006\u0002\u0010'J\u0010\u0010(\u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\"H\u0002J\u0010\u0010)\u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\"H\u0002R$\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR$\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\r@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/arizonagames/feature/minigames/powersequence/PowerSequenceView$PowerBoardView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "<init>", "(Lcom/arizonagames/feature/minigames/powersequence/PowerSequenceView;Landroid/content/Context;)V", "value", "", "activeColor", "getActiveColor", "()I", "setActiveColor", "(I)V", "", "allButtonsError", "getAllButtonsError", "()Z", "setAllButtonsError", "(Z)V", "glowPaint", "Landroid/graphics/Paint;", "errorPaint", "stageProgressPaint", "outlinePaint", "outlineRect", "Landroid/graphics/RectF;", "crystalOutlines", "", "Lcom/arizonagames/feature/minigames/powersequence/PowerSequenceView$CrystalOutline;", "outlinesRequested", "prepareCrystalOutlines", "", "onDraw", "canvas", "Landroid/graphics/Canvas;", "drawCrystalOutlines", "centers", "", "Landroid/graphics/PointF;", "(Landroid/graphics/Canvas;[Landroid/graphics/PointF;)V", "drawStageProgress", "drawSignalProgress", "power-sequence"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private final class PowerBoardView extends View {
        private int activeColor;
        private boolean allButtonsError;
        private volatile List<CrystalOutline> crystalOutlines;
        private final Paint errorPaint;
        private final Paint glowPaint;
        private final Paint outlinePaint;
        private final RectF outlineRect;
        private boolean outlinesRequested;
        private final Paint stageProgressPaint;
        final PowerSequenceView this$0;

        @Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
        public static final class WhenMappings {
            public static final int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[Phase.values().length];
                try {
                    iArr[Phase.MEMORY.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Phase.REPEAT.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Phase.CORRECT.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[Phase.ERROR.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public PowerBoardView(PowerSequenceView powerSequenceView, Context context) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            this.this$0 = powerSequenceView;
            this.activeColor = -1;
            this.glowPaint = new Paint(1);
            Paint paint = new Paint(1);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(18.0f);
            paint.setColor(Color.argb(230, 255, 61, 83));
            this.errorPaint = paint;
            Paint paint2 = new Paint(1);
            paint2.setStyle(Paint.Style.FILL);
            this.stageProgressPaint = paint2;
            this.outlinePaint = new Paint(3);
            this.outlineRect = new RectF();
            this.crystalOutlines = CollectionsKt.emptyList();
        }

        public final int getActiveColor() {
            return this.activeColor;
        }

        public final void setActiveColor(int i) {
            this.activeColor = i;
            invalidate();
        }

        public final boolean getAllButtonsError() {
            return this.allButtonsError;
        }

        public final void setAllButtonsError(boolean z) {
            this.allButtonsError = z;
            invalidate();
        }

        public final void prepareCrystalOutlines() {
            final int[] iArr = this.this$0.crystalDrawables;
            if (iArr == null || this.outlinesRequested) {
                return;
            }
            this.outlinesRequested = true;
            final PowerSequenceView powerSequenceView = this.this$0;
            new Thread(new Runnable() {
                @Override
                public final void run() {
                    PowerSequenceView.PowerBoardView.prepareCrystalOutlines$lambda$0(iArr, this, powerSequenceView);
                }
            }, "PowerSequenceOutlines").start();
        }

        public static final void prepareCrystalOutlines$lambda$0$1(PowerBoardView powerBoardView, List list) {
            powerBoardView.crystalOutlines = list;
            powerBoardView.invalidate();
        }

        @Override
        protected void onDraw(Canvas canvas) {
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            super.onDraw(canvas);
            canvas.save();
            canvas.translate(this.this$0.designOffsetX, this.this$0.designOffsetY);
            canvas.scale(this.this$0.designScale, this.this$0.designScale);
            drawStageProgress(canvas);
            drawSignalProgress(canvas);
            PointF[] pointFArr = {new PointF(810.0f, 422.0f), new PointF(1110.0f, 422.0f), new PointF(810.0f, 710.0f), new PointF(1110.0f, 710.0f)};
            if (this.this$0.crystals != null) {
                drawCrystalOutlines(canvas, pointFArr);
            } else {
                int i = this.activeColor;
                if (i >= 0 && i < 4) {
                    PointF pointF = pointFArr[i];
                    this.glowPaint.setColor(this.this$0.selectionGlowColor(i));
                    this.glowPaint.setAlpha(82);
                    canvas.drawCircle(pointF.x, pointF.y, 162.0f, this.glowPaint);
                    this.glowPaint.setAlpha(44);
                    canvas.drawCircle(pointF.x, pointF.y, 182.0f, this.glowPaint);
                }
            }
            if (this.allButtonsError && this.this$0.crystals == null) {
                for (int i2 = 0; i2 < 4; i2++) {
                    PointF pointF2 = pointFArr[i2];
                    this.glowPaint.setColor(Color.rgb(255, 61, 83));
                    this.glowPaint.setAlpha(110);
                    canvas.drawCircle(pointF2.x, pointF2.y, 164.0f, this.glowPaint);
                    this.glowPaint.setAlpha(64);
                    canvas.drawCircle(pointF2.x, pointF2.y, 184.0f, this.glowPaint);
                }
            }
            if (this.this$0.errorUntil > SystemClock.uptimeMillis()) {
                canvas.drawRoundRect(new RectF(620.0f, 240.0f, 1300.0f, 930.0f), 34.0f, 34.0f, this.errorPaint);
                postInvalidateOnAnimation();
            }
            canvas.restore();
        }

        private final void drawCrystalOutlines(Canvas canvas, PointF[] pointFArr) {
            int accentColor;
            List<Integer> outlineColors;
            Integer num;
            PowerSequenceView powerSequenceView = this.this$0;
            int i = 0;
            for (Object obj : this.crystalOutlines) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                CrystalOutline crystalOutline = (CrystalOutline) obj;
                if (crystalOutline != null) {
                    if (this.allButtonsError) {
                        accentColor = Color.rgb(255, 61, 83);
                    } else if (i == this.activeColor) {
                        PowerSequenceCrystals powerSequenceCrystals = powerSequenceView.crystals;
                        accentColor = (powerSequenceCrystals == null || (outlineColors = powerSequenceCrystals.getOutlineColors()) == null || (num = (Integer) CollectionsKt.getOrNull(outlineColors, i)) == null) ? powerSequenceView.getAccentColor() : num.intValue();
                    }
                    PointF pointF = pointFArr[i];
                    this.outlineRect.set(pointF.x - (crystalOutline.getRing().getWidth() / 2.0f), pointF.y - (crystalOutline.getRing().getHeight() / 2.0f), pointF.x + (crystalOutline.getRing().getWidth() / 2.0f), pointF.y + (crystalOutline.getRing().getHeight() / 2.0f));
                    this.outlinePaint.setColor(accentColor);
                    this.outlinePaint.setAlpha(SantaChaseIntroScreen.SHADE_BOTTOM_ALPHA);
                    canvas.drawBitmap(crystalOutline.getGlow(), (Rect) null, this.outlineRect, this.outlinePaint);
                    this.outlinePaint.setAlpha(255);
                    canvas.drawBitmap(crystalOutline.getRing(), (Rect) null, this.outlineRect, this.outlinePaint);
                }
                i = i2;
            }
        }

        private final void drawStageProgress(Canvas canvas) {
            int accentColor;
            PowerSequenceStageStyle powerSequenceStageStyle = this.this$0.stageStyle;
            int i = this.this$0.maxRound;
            PowerSequenceView powerSequenceView = this.this$0;
            for (int i2 = 0; i2 < i; i2++) {
                Paint paint = this.stageProgressPaint;
                if (powerSequenceStageStyle.getSegmentColor() != null && i2 < powerSequenceView.round) {
                    accentColor = powerSequenceStageStyle.getSegmentColor().intValue();
                } else if (powerSequenceStageStyle.getSegmentColor() != null) {
                    accentColor = Color.argb(89, 255, 255, 255);
                } else if (i2 < powerSequenceView.round - 1 || (powerSequenceView.phase == Phase.CORRECT && i2 == powerSequenceView.round - 1)) {
                    accentColor = powerSequenceView.getAccentColor();
                } else {
                    accentColor = Color.argb(66, 255, 255, 255);
                }
                paint.setColor(accentColor);
                float rightChromeDesignX = powerSequenceView.rightChromeDesignX(powerSequenceStageStyle.getShiftX() + 1519.0f) + (i2 * powerSequenceStageStyle.getSegmentStep());
                float f = powerSequenceView.topChromeDesignY(146.0f);
                canvas.drawRect(rightChromeDesignX, f, rightChromeDesignX + powerSequenceStageStyle.getSegmentWidth(), f + powerSequenceStageStyle.getSegmentHeight(), this.stageProgressPaint);
            }
        }

        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private final void drawSignalProgress(android.graphics.Canvas r15) {
            /*
                r14 = this;
                com.arizonagames.feature.minigames.powersequence.PowerSequenceView r0 = r14.this$0
                int r0 = com.arizonagames.feature.minigames.powersequence.PowerSequenceView.access$getRound$p(r0)
                com.arizonagames.feature.minigames.powersequence.PowerSequenceView r1 = r14.this$0
                int r1 = com.arizonagames.feature.minigames.powersequence.PowerSequenceView.access$getMaxRound$p(r1)
                r2 = 1
                int r0 = kotlin.ranges.RangesKt.coerceIn(r0, r2, r1)
                float r1 = (float) r0
                r3 = 1108344832(0x42100000, float:36.0)
                float r1 = r1 * r3
                int r4 = r0 + (-1)
                float r4 = (float) r4
                r5 = 1090519040(0x41000000, float:8.0)
                float r4 = r4 * r5
                float r1 = r1 + r4
                r4 = 1073741824(0x40000000, float:2.0)
                float r1 = r1 / r4
                r4 = 1148190720(0x44700000, float:960.0)
                float r4 = r4 - r1
                com.arizonagames.feature.minigames.powersequence.PowerSequenceView r1 = r14.this$0
                r5 = 0
                r6 = r5
            L26:
                if (r6 >= r0) goto L87
                com.arizonagames.feature.minigames.powersequence.PowerSequenceView$Phase r7 = com.arizonagames.feature.minigames.powersequence.PowerSequenceView.access$getPhase$p(r1)
                int[] r8 = com.arizonagames.feature.minigames.powersequence.PowerSequenceView.PowerBoardView.WhenMappings.$EnumSwitchMapping$0
                int r7 = r7.ordinal()
                r7 = r8[r7]
                if (r7 == r2) goto L51
                r8 = 2
                if (r7 == r8) goto L4a
                r8 = 3
                if (r7 == r8) goto L47
                r8 = 4
                if (r7 != r8) goto L41
            L3f:
                r7 = r5
                goto L58
            L41:
                kotlin.NoWhenBranchMatchedException r14 = new kotlin.NoWhenBranchMatchedException
                r14.<init>()
                throw r14
            L47:
                if (r6 >= r0) goto L3f
                goto L57
            L4a:
                int r7 = com.arizonagames.feature.minigames.powersequence.PowerSequenceView.access$getInputIndex$p(r1)
                if (r6 >= r7) goto L3f
                goto L57
            L51:
                int r7 = com.arizonagames.feature.minigames.powersequence.PowerSequenceView.access$getSignalProgressIndex$p(r1)
                if (r6 != r7) goto L3f
            L57:
                r7 = r2
            L58:
                android.graphics.Paint r8 = r14.stageProgressPaint
                r9 = 255(0xff, float:3.57E-43)
                if (r7 == 0) goto L67
                r7 = 221(0xdd, float:3.1E-43)
                r10 = 96
                int r7 = android.graphics.Color.rgb(r9, r7, r10)
                goto L6d
            L67:
                r7 = 66
                int r7 = android.graphics.Color.argb(r7, r9, r9, r9)
            L6d:
                r8.setColor(r7)
                float r7 = (float) r6
                r8 = 1110441984(0x42300000, float:44.0)
                float r7 = r7 * r8
                float r9 = r4 + r7
                float r11 = r9 + r3
                r12 = 1146650624(0x44588000, float:866.0)
                android.graphics.Paint r13 = r14.stageProgressPaint
                r10 = 1146585088(0x44578000, float:862.0)
                r8 = r15
                r8.drawRect(r9, r10, r11, r12, r13)
                int r6 = r6 + 1
                goto L26
            L87:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.arizonagames.feature.minigames.powersequence.PowerSequenceView.PowerBoardView.drawSignalProgress(android.graphics.Canvas):void");
        }

        static final void prepareCrystalOutlines$lambda$0(int[] iArr, final PowerBoardView powerBoardView, PowerSequenceView powerSequenceView) {
            ArrayList arrayList = new ArrayList(iArr.length);
            for (int i : iArr) {
                arrayList.add(powerSequenceView.buildCrystalOutline(i));
            }
            final ArrayList arrayList2 = arrayList;
            powerBoardView.post(new Runnable() {
                @Override
                public final void run() {
                    PowerSequenceView.PowerBoardView.prepareCrystalOutlines$lambda$0$1(PowerSequenceView.PowerBoardView.this, arrayList2);
                }
            });
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/arizonagames/feature/minigames/powersequence/PowerSequenceView$CrystalOutline;", "", "ring", "Landroid/graphics/Bitmap;", "glow", "<init>", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)V", "getRing", "()Landroid/graphics/Bitmap;", "getGlow", "power-sequence"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class CrystalOutline {
        private final Bitmap glow;
        private final Bitmap ring;

        public CrystalOutline(Bitmap ring, Bitmap glow) {
            Intrinsics.checkNotNullParameter(ring, "ring");
            Intrinsics.checkNotNullParameter(glow, "glow");
            this.ring = ring;
            this.glow = glow;
        }

        public final Bitmap getGlow() {
            return this.glow;
        }

        public final Bitmap getRing() {
            return this.ring;
        }
    }

    public final CrystalOutline buildCrystalOutline(int i) {
        Object m9987constructorimpl;
        CrystalOutline crystalOutline;
        try {
            Result.Companion companion = Result.Companion;
            PowerSequenceView powerSequenceView = this;
            Bitmap decodeResource = BitmapFactory.decodeResource(getResources(), i);
            if (decodeResource == null) {
                crystalOutline = null;
            } else {
                float max = 224.0f / Math.max(decodeResource.getWidth(), decodeResource.getHeight());
                int max2 = Math.max(1, MathKt.roundToInt(decodeResource.getWidth() * max));
                int max3 = Math.max(1, MathKt.roundToInt(decodeResource.getHeight() * max));
                Bitmap createScaledBitmap = Bitmap.createScaledBitmap(decodeResource, max2, max3, true);
                Intrinsics.checkNotNullExpressionValue(createScaledBitmap, "createScaledBitmap(...)");
                Bitmap extractAlpha = createScaledBitmap.extractAlpha();
                Intrinsics.checkNotNullExpressionValue(extractAlpha, "extractAlpha(...)");
                int roundToInt = MathKt.roundToInt(31.0f);
                int i2 = roundToInt * 2;
                Bitmap createBitmap = Bitmap.createBitmap(max2 + i2, max3 + i2, Bitmap.Config.ALPHA_8);
                Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)");
                Canvas canvas = new Canvas(createBitmap);
                Paint paint = new Paint(1);
                int i3 = 0;
                while (i3 < 16) {
                    double d = (i3 * 6.283185307179586d) / 16.0d;
                    float f = roundToInt;
                    canvas.drawBitmap(extractAlpha, (((float) Math.cos(d)) * 5.0f) + f, f + (((float) Math.sin(d)) * 5.0f), paint);
                    i3++;
                    decodeResource = decodeResource;
                }
                Bitmap bitmap = decodeResource;
                Bitmap createBitmap2 = Bitmap.createBitmap(createBitmap.getWidth(), createBitmap.getHeight(), Bitmap.Config.ALPHA_8);
                Intrinsics.checkNotNullExpressionValue(createBitmap2, "createBitmap(...)");
                Canvas canvas2 = new Canvas(createBitmap2);
                Paint paint2 = new Paint(1);
                paint2.setMaskFilter(new BlurMaskFilter(13.0f, BlurMaskFilter.Blur.NORMAL));
                Unit unit = Unit.INSTANCE;
                canvas2.drawBitmap(createBitmap, 0.0f, 0.0f, paint2);
                if (createScaledBitmap != bitmap) {
                    createScaledBitmap.recycle();
                }
                bitmap.recycle();
                extractAlpha.recycle();
                crystalOutline = new CrystalOutline(createBitmap, createBitmap2);
            }
            m9987constructorimpl = Result.m9987constructorimpl(crystalOutline);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            m9987constructorimpl = Result.m9987constructorimpl(ResultKt.createFailure(th));
        }
        return (CrystalOutline) (Result.m9993isFailureimpl(m9987constructorimpl) ? null : m9987constructorimpl);
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u001c\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0014X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0014X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0014X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0014X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0014X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0014X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0014X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0014X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/arizonagames/feature/minigames/powersequence/PowerSequenceView$Companion;", "", "<init>", "()V", "CRYSTAL_ART_SIZE", "", "CRYSTAL_OUTLINE_WIDTH", "CRYSTAL_GLOW_RADIUS", "CRYSTAL_OUTLINE_STEPS", "", "DESIGN_WIDTH", "DESIGN_HEIGHT", "BUTTON_SIZE", "DEFAULT_ACCENT_COLOR", "DEFAULT_ACCENT_RED", "DEFAULT_ACCENT_GREEN", "DEFAULT_ACCENT_BLUE", "COLOR_COUNT", "MAX_ROUND", "LEAD_DELAY_MS", "", "EARLY_FLASH_DURATION_MS", "EARLY_GAP_DURATION_MS", "LATE_FLASH_DURATION_MS", "LATE_GAP_DURATION_MS", "ERROR_FLASH_MS", "USER_GLOW_MS", "STAGE_CUE_DELAY_MS", "CORRECT_HOLD_MS", "ERROR_MESSAGE_HOLD_MS", "MAX_ERRORS", "MAX_IDENTICAL_SIGNALS", "DEFAULT_INSTRUCTION_TOP", "INSTRUCTION_TITLE_GAP", "INSTRUCTION_CARD_WIDTH", "INSTRUCTION_CARD_MIN_HEIGHT", "INSTRUCTION_TEXT_WIDTH", "INSTRUCTION_TEXT_MIN_HEIGHT", "INSTRUCTION_TEXT_LEFT", "INSTRUCTION_TEXT_TOP", "INSTRUCTION_INFO_LEFT", "INSTRUCTION_INFO_SIZE", "INSTRUCTION_CARD_BOTTOM_PADDING", "PHASE_TEXT_WIDTH", "PHASE_LINE_HEIGHT", "PHASE_BLOCK_HEIGHT", "PHASE_BLOCK_CENTER_X", "PHASE_BLOCK_CENTER_Y", "power-sequence"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/arizonagames/feature/minigames/powersequence/PowerSequenceView$Phase;", "", "<init>", "(Ljava/lang/String;I)V", "MEMORY", "REPEAT", "CORRECT", "ERROR", "power-sequence"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Phase {
        private static final EnumEntries $ENTRIES;
        private static final Phase[] $VALUES;
        public static final Phase MEMORY = new Phase("MEMORY", 0);
        public static final Phase REPEAT = new Phase("REPEAT", 1);
        public static final Phase CORRECT = new Phase("CORRECT", 2);
        public static final Phase ERROR = new Phase("ERROR", 3);

        private static final Phase[] $values() {
            return new Phase[]{MEMORY, REPEAT, CORRECT, ERROR};
        }

        public static EnumEntries<Phase> getEntries() {
            return $ENTRIES;
        }

        public static Phase valueOf(String str) {
            return (Phase) Enum.valueOf(Phase.class, str);
        }

        public static Phase[] values() {
            return (Phase[]) $VALUES.clone();
        }

        private Phase(String str, int i) {
        }

        static {
            Phase[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }
}

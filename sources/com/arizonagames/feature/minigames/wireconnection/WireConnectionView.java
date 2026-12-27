package com.arizonagames.feature.minigames.wireconnection;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import ru.mrlargha.commonui.minigames.Minigame;
import ru.mrlargha.commonui.utils.MinigameSoundPlayer;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
import ru.mrlargha.feature.arizona.cases.pages.adapters.CasesSameCasesAdapter;
@Metadata(d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u0007\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\bh\u0018\u0000 Þ\u00012\u00020\u00012\u00020\u0002:\bÛ\u0001Ü\u0001Ý\u0001Þ\u0001B7\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u001a\u0002\b\r¢\u0006\u0004\b\u000b\u0010\fJ*\u0010l\u001a\u00020G2\u0006\u0010m\u001a\u00020G2\u0006\u0010n\u001a\u00020G2\u0006\u0010o\u001a\u00020G2\b\b\u0002\u0010p\u001a\u00020GH\u0002J\b\u0010q\u001a\u00020\u0015H\u0014J\b\u0010r\u001a\u00020\u0015H\u0014J\u0010\u0010s\u001a\u00020\u00142\u0006\u0010t\u001a\u00020uH\u0016J\u0010\u0010v\u001a\u00020\u00142\u0006\u0010t\u001a\u00020wH\u0016J\u0010\u0010x\u001a\u00020\u00142\u0006\u0010t\u001a\u00020wH\u0016J\u0010\u0010y\u001a\u00020\u00142\u0006\u0010t\u001a\u00020wH\u0002J\u0010\u0010z\u001a\u00020\u00142\u0006\u0010t\u001a\u00020wH\u0014J\u0010\u0010{\u001a\u00020\u00152\u0006\u0010|\u001a\u00020\u0014H\u0016J\u0010\u0010}\u001a\u00020\u00152\u0006\u0010~\u001a\u00020GH\u0014J\u0010\u0010\u007f\u001a\u00020\u00152\u0006\u0010~\u001a\u00020GH\u0016J\t\u0010\u0080\u0001\u001a\u00020\u0014H\u0002J\t\u0010\u0081\u0001\u001a\u00020\u0015H\u0016J\t\u0010\u0082\u0001\u001a\u00020\u0015H\u0016J\t\u0010\u0083\u0001\u001a\u00020\u0015H\u0016J\t\u0010\u0084\u0001\u001a\u00020\u0015H\u0002J\u0012\u0010\u0085\u0001\u001a\u00020\u00152\u0007\u0010\u0086\u0001\u001a\u00020GH\u0002J\t\u0010\u0087\u0001\u001a\u00020\u0015H\u0002J\t\u0010\u0088\u0001\u001a\u00020\u0015H\u0002J\t\u0010\u0089\u0001\u001a\u00020\u0015H\u0002J\t\u0010\u008a\u0001\u001a\u00020\u0015H\u0002J\u0014\u0010\u008b\u0001\u001a\u00020\u00152\t\b\u0002\u0010\u008c\u0001\u001a\u00020GH\u0002J\t\u0010\u008d\u0001\u001a\u00020\u0015H\u0002J\t\u0010\u008e\u0001\u001a\u00020\u0015H\u0002J\t\u0010\u008f\u0001\u001a\u00020\u0015H\u0002J\t\u0010\u0090\u0001\u001a\u00020\nH\u0002J\t\u0010\u0091\u0001\u001a\u00020\u0015H\u0002J\u001b\u0010\u0092\u0001\u001a\u00020?2\u0007\u0010\u0093\u0001\u001a\u00020^2\u0007\u0010\u0094\u0001\u001a\u00020^H\u0002J$\u0010\u0095\u0001\u001a\u00020\u00142\u0007\u0010\u0096\u0001\u001a\u00020G2\u0007\u0010\u0097\u0001\u001a\u00020G2\u0007\u0010\u0098\u0001\u001a\u00020\u0014H\u0002J-\u0010\u0099\u0001\u001a\u00020\u00142\u0007\u0010\u009a\u0001\u001a\u00020?2\u0007\u0010\u009b\u0001\u001a\u00020?2\u0007\u0010\u009c\u0001\u001a\u00020?2\u0007\u0010\u009d\u0001\u001a\u00020?H\u0002J$\u0010\u009e\u0001\u001a\u00020^2\u0007\u0010\u009a\u0001\u001a\u00020?2\u0007\u0010\u009b\u0001\u001a\u00020?2\u0007\u0010\u009c\u0001\u001a\u00020?H\u0002J$\u0010\u009f\u0001\u001a\u00020\u00142\u0007\u0010\u009a\u0001\u001a\u00020?2\u0007\u0010\u009b\u0001\u001a\u00020?2\u0007\u0010 \u0001\u001a\u00020?H\u0002J\u0018\u0010¡\u0001\u001a\b\u0012\u0004\u0012\u00020E0D2\u0007\u0010¢\u0001\u001a\u00020GH\u0002J!\u0010£\u0001\u001a\u00020\u00142\r\u0010¤\u0001\u001a\b\u0012\u0004\u0012\u00020?0D2\u0007\u0010¥\u0001\u001a\u00020^H\u0002J\u0012\u0010¦\u0001\u001a\u00020\u00142\u0007\u0010§\u0001\u001a\u00020?H\u0002J\u0012\u0010¨\u0001\u001a\u00020?2\u0007\u0010©\u0001\u001a\u00020<H\u0002J&\u0010ª\u0001\u001a\u00020'2\u0007\u0010«\u0001\u001a\u00020G2\u0007\u0010¬\u0001\u001a\u00020^2\t\b\u0002\u0010\u00ad\u0001\u001a\u00020\u0014H\u0002J#\u0010®\u0001\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020'2\u0007\u0010¯\u0001\u001a\u00020^2\u0007\u0010°\u0001\u001a\u00020^H\u0002J\u0012\u0010±\u0001\u001a\u00020^2\u0007\u0010²\u0001\u001a\u00020GH\u0002J\t\u0010³\u0001\u001a\u00020^H\u0002J\u0012\u0010´\u0001\u001a\u00020^2\u0007\u0010¯\u0001\u001a\u00020^H\u0002J\t\u0010µ\u0001\u001a\u00020^H\u0002J\u001b\u0010¶\u0001\u001a\u00020G2\u0007\u0010·\u0001\u001a\u00020G2\u0007\u0010°\u0001\u001a\u00020^H\u0002J\u001a\u0010¸\u0001\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020'2\u0007\u0010¹\u0001\u001a\u00020^H\u0002J\u001b\u0010º\u0001\u001a\u00020\u00152\u0007\u0010»\u0001\u001a\u00020G2\u0007\u0010¼\u0001\u001a\u00020GH\u0002J\u0012\u0010½\u0001\u001a\u00020G2\u0007\u0010¾\u0001\u001a\u00020^H\u0002J\u0012\u0010¿\u0001\u001a\u00020G2\u0007\u0010¾\u0001\u001a\u00020^H\u0002J\u0012\u0010¬\u0001\u001a\u00020G2\u0007\u0010¾\u0001\u001a\u00020^H\u0002J\u0012\u0010À\u0001\u001a\u00020G2\u0007\u0010¾\u0001\u001a\u00020^H\u0002J\u0012\u0010Á\u0001\u001a\u00020G2\u0007\u0010¾\u0001\u001a\u00020^H\u0002J\u0012\u0010Â\u0001\u001a\u00020G2\u0007\u0010¾\u0001\u001a\u00020^H\u0002J#\u0010Ã\u0001\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u000f2\u0007\u0010Ä\u0001\u001a\u00020^2\u0007\u0010Å\u0001\u001a\u00020^H\u0002J#\u0010Æ\u0001\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u000f2\u0007\u0010Ä\u0001\u001a\u00020^2\u0007\u0010Å\u0001\u001a\u00020^H\u0002J\u0012\u0010Ç\u0001\u001a\u00020^2\u0007\u0010¾\u0001\u001a\u00020^H\u0002J\u0012\u0010È\u0001\u001a\u00020^2\u0007\u0010¾\u0001\u001a\u00020^H\u0002J#\u0010É\u0001\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u000f2\u0007\u0010»\u0001\u001a\u00020^2\u0007\u0010¼\u0001\u001a\u00020^H\u0002J#\u0010Ê\u0001\u001a\u00020^2\u0006\u0010\u000e\u001a\u00020'2\u0007\u0010Ë\u0001\u001a\u00020^2\u0007\u0010Ì\u0001\u001a\u00020GH\u0002J#\u0010Í\u0001\u001a\u00020^2\u0006\u0010\u000e\u001a\u00020'2\u0007\u0010»\u0001\u001a\u00020^2\u0007\u0010Î\u0001\u001a\u00020^H\u0002J#\u0010Ï\u0001\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u000f2\u0007\u0010»\u0001\u001a\u00020^2\u0007\u0010¼\u0001\u001a\u00020^H\u0002J\u001b\u0010Ð\u0001\u001a\u00020\u00152\u0007\u0010Ñ\u0001\u001a\u00020G2\u0007\u0010Ò\u0001\u001a\u00020GH\u0014J6\u0010Ó\u0001\u001a\u00020\u00152\u0007\u0010Ô\u0001\u001a\u00020\u00142\u0007\u0010Ä\u0001\u001a\u00020G2\u0007\u0010Å\u0001\u001a\u00020G2\u0007\u0010Õ\u0001\u001a\u00020G2\u0007\u0010Ö\u0001\u001a\u00020GH\u0014J#\u0010×\u0001\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u000f2\u0007\u0010»\u0001\u001a\u00020G2\u0007\u0010¼\u0001\u001a\u00020GH\u0002J#\u0010Ø\u0001\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u000f2\u0007\u0010»\u0001\u001a\u00020^2\u0007\u0010¼\u0001\u001a\u00020^H\u0002J#\u0010Ù\u0001\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u000f2\u0007\u0010Ä\u0001\u001a\u00020^2\u0007\u0010Å\u0001\u001a\u00020^H\u0002J\t\u0010Ú\u0001\u001a\u00020^H\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R(\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0013X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u001bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010$\u001a\u00060%R\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u000201X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020*X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020*X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020*X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u00108\u001a\u0012\u0012\u0004\u0012\u00020\u000f09j\b\u0012\u0004\u0012\u00020\u000f`:X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020<X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020<X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020?X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020?X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020BX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010C\u001a\b\u0012\u0004\u0012\u00020E0DX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010F\u001a\u0012\u0012\u0004\u0012\u00020G09j\b\u0012\u0004\u0012\u00020G`:X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020GX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020GX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020PX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020GX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010S\u001a\u0004\u0018\u00010?X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010T\u001a\u0004\u0018\u00010?X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010U\u001a\u0004\u0018\u00010?X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010X\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020GX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u00020GX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010[\u001a\u00020GX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u00020GX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u00020^X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010_\u001a\u00020^X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010`\u001a\u00020^X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010a\u001a\u00020^X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010b\u001a\u00020^X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010c\u001a\u00020^X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010d\u001a\u00020GX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010e\u001a\u00020GX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010f\u001a\u00020^X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010g\u001a\u00020^X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010h\u001a\u00020^X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010i\u001a\u00020G8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bj\u0010k¨\u0006ß\u0001"}, d2 = {"Lcom/arizonagames/feature/minigames/wireconnection/WireConnectionView;", "Landroid/widget/FrameLayout;", "Lru/mrlargha/commonui/minigames/Minigame;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "config", "Lcom/arizonagames/feature/minigames/wireconnection/WireConnectionConfig;", "sharedSoundPlayer", "Lru/mrlargha/commonui/utils/MinigameSoundPlayer;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;Lcom/arizonagames/feature/minigames/wireconnection/WireConnectionConfig;Lru/mrlargha/commonui/utils/MinigameSoundPlayer;)V", "Lkotlin/jvm/JvmOverloads;", "view", "Landroid/view/View;", "getView", "()Landroid/view/View;", "onFinished", "Lkotlin/Function1;", "", "", "getOnFinished", "()Lkotlin/jvm/functions/Function1;", "setOnFinished", "(Lkotlin/jvm/functions/Function1;)V", "onCloseRequested", "Lkotlin/Function0;", "getOnCloseRequested", "()Lkotlin/jvm/functions/Function0;", "setOnCloseRequested", "(Lkotlin/jvm/functions/Function0;)V", "handler", "Landroid/os/Handler;", "backgroundView", "Landroid/widget/ImageView;", "boardView", "Lcom/arizonagames/feature/minigames/wireconnection/WireConnectionView$WireBoardView;", "titleView", "Landroid/widget/TextView;", "instructionView", "instructionCard", "Lru/mrlargha/commonui/utils/ui/CustomCardView;", "instructionInfo", "stageIconView", "stageGlyphView", "stageLabelView", "stageValueView", "undoButton", "Landroid/widget/Button;", "controlHintCard", "controlHintIcon", "controlHintView", "selectedLabelCard", "selectedLabelView", "closeControl", "contactViews", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "plusBitmap", "Landroid/graphics/Bitmap;", "minusBitmap", "plusVisibleCenter", "Landroid/graphics/PointF;", "minusVisibleCenter", "stageContactCounts", "", "contacts", "", "Lcom/arizonagames/feature/minigames/wireconnection/WireConnectionView$WireContact;", "path", "", "stageIndex", "stageCompleted", "pendingStageAdvance", "finished", "callbackSent", "gamePaused", "workGeneration", "errorUntil", "", "errorFlashActive", "errorContactIndex", "errorPreviewStart", "errorPreviewTarget", "pointerDesignPoint", "secondaryUndoPressed", "lifecycleReady", "soundPlayer", "insetLeft", "insetTop", "insetRight", "insetBottom", "designScale", "", "designOffsetX", "designOffsetY", "chromeLeftOriginX", "chromeRightOriginX", "chromeTopOriginY", "titleSlotWidthPx", "titleSlotHeightPx", "stageValueSlotHeight", "stageValueSlotWidth", "contactDrawSize", "accentColor", "getAccentColor", "()I", "accentVariant", CasesSameCasesAdapter.NEW, CasesSameCasesAdapter.TOP, "blue", "alpha", "onAttachedToWindow", "onDetachedFromWindow", "dispatchKeyEvent", "event", "Landroid/view/KeyEvent;", "dispatchGenericMotionEvent", "Landroid/view/MotionEvent;", "dispatchTouchEvent", "consumeSecondaryInput", "dispatchHoverEvent", "onVisibilityAggregated", "isVisible", "onWindowVisibilityChanged", "visibility", "setVisibility", "isActuallyVisible", "restart", "pauseGame", "resumeGame", "prepareStage", "handleContactTap", FirebaseAnalytics.Param.INDEX, "undoLastWire", "completeStage", "scheduleStageAdvance", "showFinished", "flashError", "contactIndex", "updateChrome", "layoutSelectedLabel", "invalidateWork", "sound", "requestClose", "toDesignPoint", "viewX", "viewY", "wouldIntersectExisting", "from", TypedValues.TransitionType.S_TO, "closing", "segmentsIntersect", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "c", "d", "orientation", "onSegment", TtmlNode.TAG_P, "createContacts", "count", "hasRequiredSpacing", "points", "minimumDistance", "isInsideField", "point", "visibleBitmapCenterFraction", "bitmap", "textView", "stringRes", "size", TtmlNode.BOLD, "configureTextMetrics", "textSizePx", "lineHeightPx", "resourceTextSizePx", "dimenRes", "titleTextSizePx", "configureTitleMetrics", "naturalTitleWidthPx", "naturalTitleHeightPx", "widthPx", "fitTextWidth", "maxWidthPx", "updateTransform", "width", "height", "x", "value", "y", "chromeLeftX", "chromeRightX", "chromeTopY", "layoutChromeLeft", TtmlNode.LEFT, "top", "layoutChromeRight", "rightChromeDesignX", "topChromeDesignY", "measureFixedDesign", "actualTextSlotHeight", "lineHeight", "lineCount", "naturalTextSlotHeight", "maxHeight", "setExactChildLayoutParams", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "onLayout", "changed", TtmlNode.RIGHT, "bottom", "measureExact", "measureDesign", "layoutDesign", "instructionCardTopDesign", "WireBoardView", "WireContact", "Polarity", "Companion", "wire-connection"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class WireConnectionView extends FrameLayout implements Minigame {
    @Deprecated
    public static final float ANGULAR_JITTER_RATIO = 0.4f;
    @Deprecated
    public static final float CONTACT_DRAW_SIZE = 180.0f;
    @Deprecated
    public static final float CONTACT_DRAW_SIZE_STAGE_THREE = 152.0f;
    @Deprecated
    public static final float CONTACT_DRAW_SIZE_STAGE_TWO = 168.0f;
    @Deprecated
    public static final float CONTACT_GLYPH_SIZE = 72.0f;
    @Deprecated
    public static final float CONTACT_HIT_SIZE = 200.0f;
    @Deprecated
    public static final float CONTACT_VISIBLE_ASSET_RATIO = 0.9f;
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
    public static final float EPSILON = 0.001f;
    @Deprecated
    public static final long ERROR_FLASH_MS = 500;
    @Deprecated
    public static final float FIELD_BOTTOM = 944.0f;
    @Deprecated
    public static final float FIELD_LEFT = 300.0f;
    @Deprecated
    public static final float FIELD_RIGHT = 1540.0f;
    @Deprecated
    public static final float FIELD_TOP = 128.0f;
    @Deprecated
    public static final float INSTRUCTION_TITLE_GAP = 16.0f;
    @Deprecated
    public static final float INSTRUCTION_TO_UNDO_OFFSET = 192.0f;
    @Deprecated
    public static final int MAX_CONTACTS = 12;
    @Deprecated
    public static final int MAX_CONTACT_GENERATION_ATTEMPTS = 12000;
    @Deprecated
    public static final float MIN_CONTACT_DISTANCE_FACTOR = 1.5f;
    @Deprecated
    public static final float RADIAL_JITTER_RATIO = 0.25f;
    @Deprecated
    public static final float SELECTED_LABEL_CENTER_OFFSET = 16.0f;
    @Deprecated
    public static final float SELECTED_LABEL_GAP = 10.0f;
    @Deprecated
    public static final float SELECTED_LABEL_HEIGHT = 32.0f;
    @Deprecated
    public static final float SELECTED_LABEL_SAFE_MARGIN = 24.0f;
    @Deprecated
    public static final float SELECTED_LABEL_WIDTH = 102.0f;
    @Deprecated
    public static final long STAGE_ADVANCE_DELAY_MS = 1000;
    @Deprecated
    public static final int VISIBLE_ALPHA_THRESHOLD = 192;
    private final ImageView backgroundView;
    private final WireBoardView boardView;
    private boolean callbackSent;
    private float chromeLeftOriginX;
    private float chromeRightOriginX;
    private float chromeTopOriginY;
    private final CustomCardView closeControl;
    private final WireConnectionConfig config;
    private float contactDrawSize;
    private final ArrayList<View> contactViews;
    private List<WireContact> contacts;
    private final CustomCardView controlHintCard;
    private final ImageView controlHintIcon;
    private final TextView controlHintView;
    private float designOffsetX;
    private float designOffsetY;
    private float designScale;
    private int errorContactIndex;
    private boolean errorFlashActive;
    private PointF errorPreviewStart;
    private PointF errorPreviewTarget;
    private long errorUntil;
    private boolean finished;
    private boolean gamePaused;
    private final Handler handler;
    private int insetBottom;
    private int insetLeft;
    private int insetRight;
    private int insetTop;
    private final CustomCardView instructionCard;
    private final ImageView instructionInfo;
    private final TextView instructionView;
    private boolean lifecycleReady;
    private final Bitmap minusBitmap;
    private final PointF minusVisibleCenter;
    private Function0<Unit> onCloseRequested;
    private Function1<? super Boolean, Unit> onFinished;
    private final ArrayList<Integer> path;
    private boolean pendingStageAdvance;
    private final Bitmap plusBitmap;
    private final PointF plusVisibleCenter;
    private PointF pointerDesignPoint;
    private boolean secondaryUndoPressed;
    private final CustomCardView selectedLabelCard;
    private final TextView selectedLabelView;
    private final MinigameSoundPlayer sharedSoundPlayer;
    private MinigameSoundPlayer soundPlayer;
    private boolean stageCompleted;
    private final int[] stageContactCounts;
    private final TextView stageGlyphView;
    private final ImageView stageIconView;
    private int stageIndex;
    private final TextView stageLabelView;
    private float stageValueSlotHeight;
    private float stageValueSlotWidth;
    private final TextView stageValueView;
    private int titleSlotHeightPx;
    private int titleSlotWidthPx;
    private final TextView titleView;
    private final Button undoButton;
    private int workGeneration;

    public WireConnectionView(Context context) {
        this(context, null, null, null, 14, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public WireConnectionView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, null, null, 12, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public WireConnectionView(Context context, AttributeSet attributeSet, WireConnectionConfig config) {
        this(context, attributeSet, config, null, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
    }

    public WireConnectionView(Context context, AttributeSet attributeSet, WireConnectionConfig config, MinigameSoundPlayer minigameSoundPlayer) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        this.config = config;
        this.sharedSoundPlayer = minigameSoundPlayer;
        this.handler = new Handler(Looper.getMainLooper());
        ImageView imageView = new ImageView(context);
        this.backgroundView = imageView;
        WireBoardView wireBoardView = new WireBoardView(this, context);
        this.boardView = wireBoardView;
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
        ImageView imageView3 = new ImageView(context);
        imageView3.setImageResource(config.getAssets().getStageIconRes());
        imageView3.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView3.setImportantForAccessibility(2);
        imageView3.setContentDescription(null);
        this.stageIconView = imageView3;
        TextView textView2 = textView(R.string.wire_connection_positive_symbol, 34.0f, true);
        this.stageGlyphView = textView2;
        TextView textView3 = textView(R.string.wire_connection_stage_label, 20.0f, true);
        this.stageLabelView = textView3;
        TextView textView4 = textView(0, 60.0f, true);
        this.stageValueView = textView4;
        Button button = new Button(context);
        this.undoButton = button;
        CustomCardView customCardView2 = new CustomCardView(context, null);
        customCardView2.setCorners(6.0f);
        customCardView2.setBackground(Color.argb(190, 0, 0, 0));
        customCardView2.setImportantForAccessibility(1);
        this.controlHintCard = customCardView2;
        ImageView imageView4 = new ImageView(context);
        imageView4.setImageResource(config.getAssets().getMouseRes());
        imageView4.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView4.setImportantForAccessibility(2);
        imageView4.setContentDescription(null);
        this.controlHintIcon = imageView4;
        TextView textView$default2 = textView$default(this, R.string.wire_connection_control_hint, 16.0f, false, 4, null);
        this.controlHintView = textView$default2;
        CustomCardView customCardView3 = new CustomCardView(context, null);
        customCardView3.setCorners(5.0f);
        customCardView3.setBackground(Color.argb(217, 16, 21, 10));
        customCardView3.setImportantForAccessibility(1);
        customCardView3.setContentDescription(context.getString(R.string.wire_connection_selected_label));
        customCardView3.setVisibility(4);
        this.selectedLabelCard = customCardView3;
        TextView textView5 = textView(R.string.wire_connection_selected_label, 16.0f, true);
        this.selectedLabelView = textView5;
        CustomCardView customCardView4 = new CustomCardView(context, null);
        this.closeControl = customCardView4;
        this.contactViews = new ArrayList<>(12);
        Bitmap decodeResource = BitmapFactory.decodeResource(getResources(), config.getAssets().getPositiveTerminalRes());
        Intrinsics.checkNotNullExpressionValue(decodeResource, "decodeResource(...)");
        this.plusBitmap = decodeResource;
        Bitmap decodeResource2 = BitmapFactory.decodeResource(getResources(), config.getAssets().getNegativeTerminalRes());
        Intrinsics.checkNotNullExpressionValue(decodeResource2, "decodeResource(...)");
        this.minusBitmap = decodeResource2;
        this.plusVisibleCenter = visibleBitmapCenterFraction(decodeResource);
        this.minusVisibleCenter = visibleBitmapCenterFraction(decodeResource2);
        this.stageContactCounts = new int[]{8, 10, 12};
        this.contacts = CollectionsKt.emptyList();
        this.path = new ArrayList<>(12);
        this.errorContactIndex = -1;
        this.soundPlayer = minigameSoundPlayer;
        this.designScale = 1.0f;
        this.titleSlotWidthPx = 1;
        this.titleSlotHeightPx = 1;
        this.stageValueSlotHeight = 60.0f;
        this.stageValueSlotWidth = 132.0f;
        this.contactDrawSize = 180.0f;
        setWillNotDraw(false);
        setImportantForAccessibility(1);
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        imageView.setImageResource(config.getAppearance().getBackgroundRes());
        imageView.setContentDescription(null);
        customCardView4.setImportantForAccessibility(1);
        customCardView4.setClickable(true);
        customCardView4.setFocusable(true);
        customCardView4.setContentDescription(context.getString(R.string.wire_connection_close_content_description));
        customCardView4.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                WireConnectionView.this.requestClose();
            }
        });
        customCardView4.setBackgroundResource(R.drawable.wire_connection_close);
        textView.setTextColor(-1);
        textView.setGravity(8388659);
        textView.setMaxLines(2);
        textView$default.setTextColor(-1);
        textView$default.setGravity(8388659);
        textView$default.setMaxLines(4);
        textView2.setTextColor(-1);
        textView2.setGravity(8388659);
        textView2.setImportantForAccessibility(2);
        textView2.setVisibility(config.getAssets().getDrawPolarityGlyphs() ? 0 : 8);
        textView3.setTextColor(-1);
        textView3.setMaxLines(1);
        textView3.setSingleLine(true);
        textView4.setMaxLines(1);
        textView4.setSingleLine(true);
        textView4.setHorizontallyScrolling(true);
        textView4.setTextColor(getAccentColor());
        textView5.setTextColor(getAccentColor());
        textView5.setGravity(17);
        textView5.setImportantForAccessibility(2);
        button.setText(context.getString(R.string.wire_connection_undo));
        button.setAllCaps(false);
        button.setGravity(17);
        button.setIncludeFontPadding(false);
        button.setMinimumHeight(0);
        button.setMinHeight(0);
        button.setPadding(0, 0, 0, 0);
        button.setTextColor(-1);
        button.setBackgroundColor(Color.argb(190, 0, 0, 0));
        button.setContentDescription(context.getString(R.string.wire_connection_undo_content_description));
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                WireConnectionView.this.undoLastWire();
            }
        });
        button.setVisibility(4);
        customCardView2.setContentDescription(context.getString(R.string.wire_connection_control_hint));
        customCardView2.setVisibility(8);
        textView$default2.setTextColor(-1);
        textView$default2.setGravity(17);
        textView$default2.setMaxLines(2);
        addView(imageView);
        addView(wireBoardView);
        addView(textView);
        addView(customCardView);
        customCardView.addView(imageView2);
        customCardView.addView(textView$default);
        addView(imageView3);
        addView(textView2);
        addView(textView3);
        addView(textView4);
        addView(button);
        customCardView2.addView(imageView4);
        customCardView2.addView(textView$default2);
        addView(customCardView2);
        customCardView3.addView(textView5);
        addView(customCardView4);
        for (final int i = 0; i < 12; i++) {
            View view = new View(context);
            view.setClickable(true);
            view.setImportantForAccessibility(1);
            view.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view2) {
                    WireConnectionView.this.handleContactTap(i);
                }
            });
            this.contactViews.add(view);
            addView(view);
        }
        addView(this.selectedLabelCard);
        ViewCompat.setOnApplyWindowInsetsListener(this, new OnApplyWindowInsetsListener() {
            @Override
            public final WindowInsetsCompat onApplyWindowInsets(View view2, WindowInsetsCompat windowInsetsCompat) {
                return WireConnectionView._init_$lambda$3(WireConnectionView.this, view2, windowInsetsCompat);
            }
        });
        restart();
        setFocusableInTouchMode(true);
        this.lifecycleReady = true;
    }

    public WireConnectionView(Context context, AttributeSet attributeSet, WireConnectionConfig wireConnectionConfig, MinigameSoundPlayer minigameSoundPlayer, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet, (i & 4) != 0 ? new WireConnectionConfig(null, null, 3, null) : wireConnectionConfig, (i & 8) != 0 ? null : minigameSoundPlayer);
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

    static int accentVariant$default(WireConnectionView wireConnectionView, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 8) != 0) {
            i4 = 255;
        }
        return wireConnectionView.accentVariant(i, i2, i3, i4);
    }

    public final int accentVariant(int i, int i2, int i3, int i4) {
        return Color.argb(i4, RangesKt.coerceIn((Color.red(getAccentColor()) * i) / 178, 0, 255), RangesKt.coerceIn((Color.green(getAccentColor()) * i2) / 255, 0, 255), RangesKt.coerceIn((Color.blue(getAccentColor()) * i3) / 96, 0, 255));
    }

    static final WindowInsetsCompat _init_$lambda$3(WireConnectionView wireConnectionView, View view, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        Intrinsics.checkNotNullParameter(insets, "insets");
        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        wireConnectionView.insetLeft = insets2.left;
        wireConnectionView.insetTop = insets2.top;
        wireConnectionView.insetRight = insets2.right;
        wireConnectionView.insetBottom = insets2.bottom;
        wireConnectionView.requestLayout();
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
    public boolean dispatchGenericMotionEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (consumeSecondaryInput(event)) {
            return true;
        }
        return super.dispatchGenericMotionEvent(event);
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (consumeSecondaryInput(event)) {
            this.pointerDesignPoint = null;
            this.boardView.invalidate();
            return true;
        }
        this.pointerDesignPoint = toDesignPoint(event.getX(), event.getY());
        boolean dispatchTouchEvent = super.dispatchTouchEvent(event);
        if (event.getActionMasked() == 1 || event.getActionMasked() == 3) {
            this.pointerDesignPoint = null;
            this.boardView.invalidate();
            return dispatchTouchEvent;
        }
        return dispatchTouchEvent;
    }

    private final boolean consumeSecondaryInput(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        boolean z = true;
        boolean z2 = (motionEvent.getButtonState() & 2) != 0;
        boolean z3 = motionEvent.getActionButton() == 2;
        if (actionMasked == 0) {
            if (z2 && motionEvent.getActionButton() != 1) {
                if (!this.secondaryUndoPressed) {
                    this.secondaryUndoPressed = true;
                    undoLastWire();
                }
                return true;
            }
            return this.secondaryUndoPressed;
        } else if (actionMasked == 1) {
            boolean z4 = this.secondaryUndoPressed;
            if (!z2) {
                this.secondaryUndoPressed = false;
            }
            return z4;
        } else if (actionMasked == 3) {
            if (!this.secondaryUndoPressed && !z2) {
                z = false;
            }
            this.secondaryUndoPressed = false;
            return z;
        } else if (actionMasked != 11) {
            if (actionMasked != 12) {
                return this.secondaryUndoPressed && z2;
            } else if (z3) {
                this.secondaryUndoPressed = false;
                return true;
            } else {
                return this.secondaryUndoPressed;
            }
        } else {
            boolean z5 = this.secondaryUndoPressed;
            if (!z3) {
                return z5 || z2;
            }
            if (!z5) {
                this.secondaryUndoPressed = true;
                undoLastWire();
            }
            return true;
        }
    }

    @Override
    protected boolean dispatchHoverEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int actionMasked = event.getActionMasked();
        if (actionMasked == 7 || actionMasked == 9) {
            this.pointerDesignPoint = toDesignPoint(event.getX(), event.getY());
            this.boardView.invalidate();
        } else if (actionMasked == 10) {
            this.pointerDesignPoint = null;
            this.boardView.invalidate();
        }
        return super.dispatchHoverEvent(event);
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
        this.secondaryUndoPressed = false;
        this.stageIndex = 0;
        this.stageCompleted = false;
        this.pendingStageAdvance = false;
        this.finished = false;
        this.callbackSent = false;
        this.errorUntil = 0L;
        this.errorFlashActive = false;
        this.errorContactIndex = -1;
        this.errorPreviewStart = null;
        this.errorPreviewTarget = null;
        this.pointerDesignPoint = null;
        this.gamePaused = !isActuallyVisible();
        prepareStage();
        updateChrome();
        this.boardView.invalidate();
    }

    @Override
    public void pauseGame() {
        this.secondaryUndoPressed = false;
        if (this.gamePaused) {
            return;
        }
        this.gamePaused = true;
        invalidateWork();
        this.errorFlashActive = false;
        this.errorUntil = 0L;
        this.errorContactIndex = -1;
        this.errorPreviewStart = null;
        this.errorPreviewTarget = null;
        MinigameSoundPlayer minigameSoundPlayer = this.soundPlayer;
        if (minigameSoundPlayer != null) {
            minigameSoundPlayer.stop();
        }
        this.boardView.invalidate();
    }

    @Override
    public void resumeGame() {
        if (this.gamePaused && !this.finished && isActuallyVisible()) {
            this.gamePaused = false;
            if (this.pendingStageAdvance) {
                scheduleStageAdvance();
            } else {
                this.boardView.invalidate();
            }
        }
    }

    private final void prepareStage() {
        String string;
        this.path.clear();
        this.stageCompleted = false;
        this.errorContactIndex = -1;
        this.errorPreviewStart = null;
        this.errorPreviewTarget = null;
        this.pointerDesignPoint = null;
        int i = this.stageIndex;
        this.contactDrawSize = i != 0 ? i != 1 ? 152.0f : 168.0f : 180.0f;
        this.contacts = createContacts(this.stageContactCounts[i]);
        int i2 = 0;
        for (Object obj : this.contactViews) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            View view = (View) obj;
            view.setVisibility(i2 < this.contacts.size() ? 0 : 8);
            if (i2 % 2 == 0) {
                string = getContext().getString(R.string.wire_connection_contact_positive);
            } else {
                string = getContext().getString(R.string.wire_connection_contact_negative);
            }
            view.setContentDescription(string);
            i2 = i3;
        }
        requestLayout();
    }

    public final void handleContactTap(int i) {
        if (!isActuallyVisible() || this.gamePaused || this.finished || this.stageCompleted || this.errorFlashActive || i >= this.contacts.size()) {
            return;
        }
        if (this.path.isEmpty()) {
            if (this.contacts.get(i).getPolarity() != Polarity.POSITIVE) {
                flashError(i);
                return;
            }
            this.path.add(Integer.valueOf(i));
            sound().playCorrect();
            updateChrome();
            this.boardView.invalidate();
            return;
        }
        int intValue = ((Number) CollectionsKt.first((List<? extends Object>) this.path)).intValue();
        ArrayList<Integer> arrayList = this.path;
        if (i == intValue) {
            if (arrayList.size() == this.contacts.size()) {
                if (wouldIntersectExisting(((Number) CollectionsKt.last((List<? extends Object>) this.path)).intValue(), ((Number) CollectionsKt.first((List<? extends Object>) this.path)).intValue(), true)) {
                    flashError(i);
                    return;
                } else {
                    completeStage();
                    return;
                }
            }
            flashError(i);
            return;
        }
        int intValue2 = ((Number) CollectionsKt.last((List<? extends Object>) arrayList)).intValue();
        if (i == intValue2) {
            flashError(i);
        } else if (this.path.contains(Integer.valueOf(i)) || this.contacts.get(i).getPolarity() == this.contacts.get(intValue2).getPolarity()) {
            flashError(i);
        } else if (wouldIntersectExisting(intValue2, i, false)) {
            flashError(i);
        } else {
            this.path.add(Integer.valueOf(i));
            sound().playCorrect();
            updateChrome();
            this.boardView.invalidate();
        }
    }

    public final void undoLastWire() {
        this.pointerDesignPoint = null;
        this.boardView.invalidate();
        if (!isActuallyVisible() || this.gamePaused || this.finished || this.stageCompleted || this.errorFlashActive || this.path.size() < 2) {
            return;
        }
        ArrayList<Integer> arrayList = this.path;
        arrayList.remove(CollectionsKt.getLastIndex(arrayList));
        this.errorContactIndex = -1;
        sound().playClick();
        updateChrome();
        this.boardView.invalidate();
    }

    private final void completeStage() {
        this.stageCompleted = true;
        this.pendingStageAdvance = true;
        this.undoButton.setVisibility(4);
        sound().playStageComplete();
        this.boardView.invalidate();
        scheduleStageAdvance();
    }

    private final void scheduleStageAdvance() {
        if (!this.pendingStageAdvance || this.gamePaused || this.finished || !isActuallyVisible()) {
            return;
        }
        final int i = this.workGeneration;
        this.handler.postDelayed(new Runnable() {
            @Override
            public final void run() {
                WireConnectionView.scheduleStageAdvance$lambda$0(i, this);
            }
        }, 1000L);
    }

    static final void scheduleStageAdvance$lambda$0(int i, WireConnectionView wireConnectionView) {
        if (i != wireConnectionView.workGeneration || wireConnectionView.gamePaused || wireConnectionView.finished || !wireConnectionView.pendingStageAdvance) {
            return;
        }
        if (!wireConnectionView.isActuallyVisible()) {
            wireConnectionView.pauseGame();
            return;
        }
        wireConnectionView.pendingStageAdvance = false;
        if (wireConnectionView.stageIndex == ArraysKt.getLastIndex(wireConnectionView.stageContactCounts)) {
            wireConnectionView.showFinished();
            return;
        }
        wireConnectionView.stageIndex++;
        wireConnectionView.prepareStage();
        wireConnectionView.updateChrome();
        wireConnectionView.boardView.invalidate();
    }

    private final void showFinished() {
        if (this.finished || !isActuallyVisible()) {
            return;
        }
        this.finished = true;
        this.pendingStageAdvance = false;
        invalidateWork();
        this.errorFlashActive = false;
        this.errorUntil = 0L;
        this.errorContactIndex = -1;
        this.errorPreviewStart = null;
        this.errorPreviewTarget = null;
        sound().playGameComplete();
        updateChrome();
        if (this.callbackSent) {
            return;
        }
        this.callbackSent = true;
        Function1<Boolean, Unit> onFinished = getOnFinished();
        if (onFinished != null) {
            onFinished.invoke(true);
        }
    }

    static void flashError$default(WireConnectionView wireConnectionView, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = -1;
        }
        wireConnectionView.flashError(i);
    }

    private final void flashError(int i) {
        PointF pointF;
        PointF point;
        if (this.finished) {
            return;
        }
        PointF pointF2 = null;
        this.pointerDesignPoint = null;
        Integer num = (Integer) CollectionsKt.lastOrNull((List<? extends Object>) this.path);
        if (num != null) {
            PointF point2 = this.contacts.get(num.intValue()).getPoint();
            pointF = new PointF(point2.x, point2.y);
        } else {
            pointF = null;
        }
        this.errorPreviewStart = pointF;
        WireContact wireContact = (WireContact) CollectionsKt.getOrNull(this.contacts, i);
        if (wireContact != null && (point = wireContact.getPoint()) != null) {
            pointF2 = new PointF(point.x, point.y);
        }
        this.errorPreviewTarget = pointF2;
        this.errorUntil = SystemClock.uptimeMillis() + 500;
        this.errorFlashActive = true;
        this.errorContactIndex = i;
        sound().playError();
        this.boardView.invalidate();
        final int i2 = this.workGeneration;
        this.handler.postDelayed(new Runnable() {
            @Override
            public final void run() {
                WireConnectionView.flashError$lambda$2(i2, this);
            }
        }, 500L);
    }

    static final void flashError$lambda$2(int i, WireConnectionView wireConnectionView) {
        if (i == wireConnectionView.workGeneration && !wireConnectionView.gamePaused && wireConnectionView.isActuallyVisible()) {
            wireConnectionView.errorUntil = 0L;
            wireConnectionView.errorFlashActive = false;
            wireConnectionView.errorContactIndex = -1;
            wireConnectionView.errorPreviewStart = null;
            wireConnectionView.errorPreviewTarget = null;
            wireConnectionView.boardView.invalidate();
        } else if (i != wireConnectionView.workGeneration || wireConnectionView.isActuallyVisible()) {
        } else {
            wireConnectionView.errorUntil = 0L;
            wireConnectionView.errorFlashActive = false;
            wireConnectionView.errorContactIndex = -1;
            wireConnectionView.errorPreviewStart = null;
            wireConnectionView.errorPreviewTarget = null;
            wireConnectionView.pauseGame();
        }
    }

    private final void updateChrome() {
        this.stageValueView.setText(getContext().getString(R.string.wire_connection_stage_value, Integer.valueOf(this.stageIndex + 1)));
        boolean isEmpty = this.path.isEmpty();
        CustomCardView customCardView = this.selectedLabelCard;
        if (isEmpty) {
            customCardView.setVisibility(4);
            this.undoButton.setVisibility(4);
            return;
        }
        customCardView.setVisibility(0);
        layoutSelectedLabel();
        this.undoButton.setVisibility(this.path.size() > 1 ? 0 : 4);
    }

    private final void layoutSelectedLabel() {
        Integer num = (Integer) CollectionsKt.lastOrNull((List<? extends Object>) this.path);
        if (num != null) {
            WireContact wireContact = (WireContact) CollectionsKt.getOrNull(this.contacts, num.intValue());
            if (wireContact == null || this.selectedLabelCard.getMeasuredWidth() == 0 || this.selectedLabelView.getMeasuredWidth() == 0) {
                return;
            }
            float coerceIn = RangesKt.coerceIn((wireContact.getPoint().x - 51.0f) + 16.0f, 24.0f, 1794.0f);
            float f = wireContact.getPoint().y + (this.contactDrawSize / 2.0f) + 10.0f;
            float f2 = ((wireContact.getPoint().y - (this.contactDrawSize / 2.0f)) - 10.0f) - 32.0f;
            if (32.0f + f > 1056.0f) {
                f = f2;
            }
            layoutDesign(this.selectedLabelCard, coerceIn, RangesKt.coerceIn(f, 24.0f, 1024.0f));
            this.selectedLabelView.layout(size(12.0f), size(6.0f), size(12.0f) + this.selectedLabelView.getMeasuredWidth(), size(6.0f) + this.selectedLabelView.getMeasuredHeight());
        }
    }

    private final void invalidateWork() {
        this.workGeneration++;
        this.secondaryUndoPressed = false;
        this.handler.removeCallbacksAndMessages(null);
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

    public final PointF toDesignPoint(float f, float f2) {
        return new PointF(RangesKt.coerceIn((f - this.designOffsetX) / this.designScale, 0.0f, 1920.0f), RangesKt.coerceIn((f2 - this.designOffsetY) / this.designScale, 0.0f, 1080.0f));
    }

    private final boolean wouldIntersectExisting(int i, int i2, boolean z) {
        if (this.path.size() < 2) {
            return false;
        }
        PointF point = this.contacts.get(i).getPoint();
        PointF point2 = this.contacts.get(i2).getPoint();
        List zipWithNext = CollectionsKt.zipWithNext(this.path);
        int i3 = 0;
        for (Object obj : zipWithNext) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Pair pair = (Pair) obj;
            if (i3 != CollectionsKt.getLastIndex(zipWithNext) && ((!z || i3 != 0) && segmentsIntersect(point, point2, this.contacts.get(((Number) pair.getFirst()).intValue()).getPoint(), this.contacts.get(((Number) pair.getSecond()).intValue()).getPoint()))) {
                return true;
            }
            i3 = i4;
        }
        return false;
    }

    private final boolean segmentsIntersect(PointF pointF, PointF pointF2, PointF pointF3, PointF pointF4) {
        float orientation = orientation(pointF, pointF2, pointF3);
        float orientation2 = orientation(pointF, pointF2, pointF4);
        float orientation3 = orientation(pointF3, pointF4, pointF);
        float orientation4 = orientation(pointF3, pointF4, pointF2);
        if (orientation == 0.0f && onSegment(pointF, pointF2, pointF3)) {
            return true;
        }
        if (orientation2 == 0.0f && onSegment(pointF, pointF2, pointF4)) {
            return true;
        }
        if (orientation3 == 0.0f && onSegment(pointF3, pointF4, pointF)) {
            return true;
        }
        if (orientation4 == 0.0f && onSegment(pointF3, pointF4, pointF2)) {
            return true;
        }
        if ((orientation > 0.0f) != (orientation2 > 0.0f)) {
            if ((orientation3 > 0.0f) != (orientation4 > 0.0f)) {
                return true;
            }
        }
        return false;
    }

    private final float orientation(PointF pointF, PointF pointF2, PointF pointF3) {
        return ((pointF2.x - pointF.x) * (pointF3.y - pointF.y)) - ((pointF2.y - pointF.y) * (pointF3.x - pointF.x));
    }

    private final boolean onSegment(PointF pointF, PointF pointF2, PointF pointF3) {
        return pointF3.x >= Math.min(pointF.x, pointF2.x) - 0.001f && pointF3.x <= Math.max(pointF.x, pointF2.x) + 0.001f && pointF3.y >= Math.min(pointF.y, pointF2.y) - 0.001f && pointF3.y <= Math.max(pointF.y, pointF2.y) + 0.001f;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.util.List<com.arizonagames.feature.minigames.wireconnection.WireConnectionView.WireContact> createContacts(int r25) {
        /*
            Method dump skipped, instructions count: 465
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizonagames.feature.minigames.wireconnection.WireConnectionView.createContacts(int):java.util.List");
    }

    private final boolean hasRequiredSpacing(List<? extends PointF> list, float f) {
        int size = list.size();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            int size2 = list.size();
            for (int i3 = i2; i3 < size2; i3++) {
                if (((float) Math.hypot(list.get(i).x - list.get(i3).x, list.get(i).y - list.get(i3).y)) < f) {
                    return false;
                }
            }
            i = i2;
        }
        return true;
    }

    private final boolean isInsideField(PointF pointF) {
        return pointF.x >= 300.0f && pointF.x <= 1540.0f && pointF.y >= 128.0f && pointF.y <= 944.0f;
    }

    private final PointF visibleBitmapCenterFraction(Bitmap bitmap) {
        int[] iArr = new int[bitmap.getWidth() * bitmap.getHeight()];
        bitmap.getPixels(iArr, 0, bitmap.getWidth(), 0, 0, bitmap.getWidth(), bitmap.getHeight());
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int height2 = bitmap.getHeight();
        int i = -1;
        int i2 = -1;
        for (int i3 = 0; i3 < height2; i3++) {
            int width2 = bitmap.getWidth() * i3;
            int width3 = bitmap.getWidth();
            for (int i4 = 0; i4 < width3; i4++) {
                if (Color.alpha(iArr[width2 + i4]) > 192) {
                    width = Math.min(width, i4);
                    height = Math.min(height, i3);
                    i = Math.max(i, i4);
                    i2 = Math.max(i2, i3);
                }
            }
        }
        if (i < width || i2 < height) {
            return new PointF();
        }
        return new PointF(((((width + i) + 1) * 0.5f) - (bitmap.getWidth() * 0.5f)) / bitmap.getWidth(), ((((height + i2) + 1) * 0.5f) - (bitmap.getHeight() * 0.5f)) / bitmap.getHeight());
    }

    static TextView textView$default(WireConnectionView wireConnectionView, int i, float f, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        return wireConnectionView.textView(i, f, z);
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

    private final float naturalTextSlotHeight(TextView textView, float f, float f2) {
        textView.measure(View.MeasureSpec.makeMeasureSpec(size(f), 1073741824), View.MeasureSpec.makeMeasureSpec(size(f2), Integer.MIN_VALUE));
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
        int max = Math.max(1, (chromeRightX(1457.0f) - chromeLeftX(48.0f)) - size(24.0f));
        float configureTitleMetrics = configureTitleMetrics(titleTextSizePx());
        int min = Math.min(max, Math.max(size(367.0f), (int) Math.rint(naturalTitleWidthPx())));
        this.titleSlotWidthPx = min;
        this.titleSlotHeightPx = naturalTitleHeightPx(min, configureTitleMetrics);
        configureTextMetrics(this.instructionView, size(20.0f), size(26.0f));
        configureTextMetrics(this.stageGlyphView, size(34.0f), size(40.0f));
        fitTextWidth(this.stageGlyphView, size(17.0f));
        configureTextMetrics(this.stageLabelView, size(20.0f), size(24.0f));
        fitTextWidth(this.stageLabelView, size(152.0f));
        configureTextMetrics(this.stageValueView, size(60.0f), size(60.0f));
        Iterator<Integer> it = new IntRange(1, this.stageContactCounts.length).iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        IntIterator intIterator = (IntIterator) it;
        float measureText = this.stageValueView.getPaint().measureText(getContext().getResources().getString(R.string.wire_connection_stage_value, Integer.valueOf(intIterator.nextInt())));
        while (it.hasNext()) {
            measureText = Math.max(measureText, this.stageValueView.getPaint().measureText(getContext().getResources().getString(R.string.wire_connection_stage_value, Integer.valueOf(intIterator.nextInt()))));
        }
        this.stageValueSlotWidth = Math.max(132.0f, (measureText / this.designScale) + 8.0f);
        this.stageValueSlotHeight = Math.max(actualTextSlotHeight(this.stageValueView, 60.0f, 1), naturalTextSlotHeight(this.stageValueView, this.stageValueSlotWidth, 84.0f));
        this.selectedLabelCard.setCorners(size(5.0f));
        configureTextMetrics(this.selectedLabelView, size(16.0f), size(20.0f));
        this.undoButton.setTextSize(0, size(16.0f));
        this.undoButton.setGravity(17);
        this.undoButton.setIncludeFontPadding(false);
        this.undoButton.setPadding(size(12.0f), 0, size(12.0f), 0);
        configureTextMetrics(this.controlHintView, size(16.0f), size(20.0f));
        measureExact(this.backgroundView, size, size2);
        measureExact(this.boardView, size, size2);
        setExactChildLayoutParams(this.instructionInfo, 25.0f, 25.0f);
        setExactChildLayoutParams(this.instructionView, 304.0f, 130.0f);
        measureExact(this.titleView, this.titleSlotWidthPx, this.titleSlotHeightPx);
        measureDesign(this.instructionInfo, 25.0f, 25.0f);
        measureFixedDesign(this.instructionView, 304.0f, 130.0f);
        measureFixedDesign(this.instructionCard, 385.0f, 174.0f);
        measureDesign(this.stageIconView, 96.0f, 96.0f);
        measureDesign(this.stageGlyphView, 17.0f, 40.0f);
        measureFixedDesign(this.stageLabelView, 152.0f, 24.0f);
        measureFixedDesign(this.stageValueView, this.stageValueSlotWidth, this.stageValueSlotHeight);
        measureFixedDesign(this.undoButton, 240.0f, 54.0f);
        measureFixedDesign(this.controlHintCard, 332.0f, 60.0f);
        measureDesign(this.controlHintIcon, 32.0f, 32.0f);
        measureFixedDesign(this.controlHintView, 270.0f, 44.0f);
        setExactChildLayoutParams(this.selectedLabelView, 78.0f, 20.0f);
        measureFixedDesign(this.selectedLabelView, 78.0f, 20.0f);
        measureFixedDesign(this.selectedLabelCard, 102.0f, 32.0f);
        measureFixedDesign(this.closeControl, 120.0f, 120.0f);
        for (View view : this.contactViews) {
            if (view.getVisibility() != 8) {
                measureFixedDesign(view, 200.0f, 200.0f);
            }
        }
    }

    @Override
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = 0;
        this.backgroundView.layout(0, 0, getWidth(), getHeight());
        this.boardView.layout(0, 0, getWidth(), getHeight());
        layoutChromeLeft(this.titleView, 48.0f, 48.0f);
        float instructionCardTopDesign = instructionCardTopDesign();
        layoutChromeLeft(this.instructionCard, 48.0f, instructionCardTopDesign);
        this.instructionInfo.layout(size(20.0f), size(56.0f), size(20.0f) + this.instructionInfo.getMeasuredWidth(), size(56.0f) + this.instructionInfo.getMeasuredHeight());
        this.instructionView.layout(size(61.0f), size(22.0f), size(61.0f) + this.instructionView.getMeasuredWidth(), size(22.0f) + this.instructionView.getMeasuredHeight());
        layoutChromeRight(this.stageIconView, 1457.0f, 61.0f);
        layoutChromeRight(this.stageGlyphView, 1496.5f, 89.0f);
        layoutChromeRight(this.stageLabelView, 1573.0f, 61.0f);
        layoutChromeRight(this.stageValueView, 1573.0f, 89.0f - ((this.stageValueSlotHeight - 60.0f) / 2.0f));
        layoutChromeLeft(this.undoButton, 48.0f, instructionCardTopDesign + 192.0f);
        layoutDesign(this.controlHintCard, 1540.0f, 956.0f);
        this.controlHintIcon.layout(size(9.0f), size(14.0f), size(9.0f) + this.controlHintIcon.getMeasuredWidth(), size(14.0f) + this.controlHintIcon.getMeasuredHeight());
        this.controlHintView.layout(size(50.0f), size(8.0f), size(50.0f) + this.controlHintView.getMeasuredWidth(), size(8.0f) + this.controlHintView.getMeasuredHeight());
        layoutSelectedLabel();
        layoutChromeRight(this.closeControl, 1752.0f, 48.0f);
        for (Object obj : this.contactViews) {
            int i6 = i5 + 1;
            if (i5 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            View view = (View) obj;
            if (i5 < this.contacts.size() && view.getVisibility() != 8) {
                PointF point = this.contacts.get(i5).getPoint();
                layoutDesign(view, point.x - 100.0f, point.y - 100.0f);
            }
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

    @Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0014J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J(\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\"H\u0002J\u0010\u0010#\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0018\u0010$\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010%\u001a\u00020&H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/arizonagames/feature/minigames/wireconnection/WireConnectionView$WireBoardView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "<init>", "(Lcom/arizonagames/feature/minigames/wireconnection/WireConnectionView;Landroid/content/Context;)V", "wireOuterPaint", "Landroid/graphics/Paint;", "wirePaint", "wireCorePaint", "previewPaint", "ringPaint", "errorGlowPaint", "bitmapPaint", "glyphPaint", "glyphBounds", "Landroid/graphics/Rect;", "positiveGlyph", "", "negativeGlyph", "stageProgressPaint", "onDraw", "", "canvas", "Landroid/graphics/Canvas;", "onTouchEvent", "", "event", "Landroid/view/MotionEvent;", "drawSmoothWire", TtmlNode.START, "Landroid/graphics/PointF;", TtmlNode.END, "segment", "", "drawStageProgress", "drawContactGlyph", "contact", "Lcom/arizonagames/feature/minigames/wireconnection/WireConnectionView$WireContact;", "wire-connection"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private final class WireBoardView extends View {
        private final Paint bitmapPaint;
        private final Paint errorGlowPaint;
        private final Rect glyphBounds;
        private final Paint glyphPaint;
        private final String negativeGlyph;
        private final String positiveGlyph;
        private final Paint previewPaint;
        private final Paint ringPaint;
        private final Paint stageProgressPaint;
        final WireConnectionView this$0;
        private final Paint wireCorePaint;
        private final Paint wireOuterPaint;
        private final Paint wirePaint;

        public WireBoardView(WireConnectionView wireConnectionView, Context context) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            this.this$0 = wireConnectionView;
            Paint paint = new Paint(1);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
            paint.setStrokeWidth(18.0f);
            this.wireOuterPaint = paint;
            Paint paint2 = new Paint(1);
            paint2.setStyle(Paint.Style.STROKE);
            paint2.setStrokeCap(Paint.Cap.ROUND);
            paint2.setStrokeJoin(Paint.Join.ROUND);
            paint2.setStrokeWidth(12.0f);
            this.wirePaint = paint2;
            Paint paint3 = new Paint(1);
            paint3.setStyle(Paint.Style.STROKE);
            paint3.setStrokeCap(Paint.Cap.ROUND);
            paint3.setStrokeJoin(Paint.Join.ROUND);
            paint3.setStrokeWidth(4.0f);
            this.wireCorePaint = paint3;
            Paint paint4 = new Paint(1);
            paint4.setStyle(Paint.Style.STROKE);
            paint4.setStrokeCap(Paint.Cap.ROUND);
            paint4.setStrokeWidth(10.0f);
            paint4.setPathEffect(new DashPathEffect(new float[]{18.0f, 14.0f}, 0.0f));
            this.previewPaint = paint4;
            Paint paint5 = new Paint(1);
            paint5.setStyle(Paint.Style.STROKE);
            paint5.setStrokeWidth(2.0f);
            this.ringPaint = paint5;
            Paint paint6 = new Paint(1);
            paint6.setStyle(Paint.Style.STROKE);
            paint6.setStrokeWidth(8.0f);
            paint6.setColor(Color.argb(120, 255, 61, 83));
            this.errorGlowPaint = paint6;
            this.bitmapPaint = new Paint(3);
            Paint paint7 = new Paint(1);
            paint7.setColor(-1);
            paint7.setTextSize(72.0f);
            paint7.setTextAlign(Paint.Align.LEFT);
            paint7.setTypeface(ResourcesCompat.getFont(context, ru.mrlargha.commonui.R.font.heading_now_66_bold));
            this.glyphPaint = paint7;
            this.glyphBounds = new Rect();
            String string = context.getString(R.string.wire_connection_positive_symbol);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.positiveGlyph = string;
            String string2 = context.getString(R.string.wire_connection_negative_symbol);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            this.negativeGlyph = string2;
            Paint paint8 = new Paint(1);
            paint8.setStyle(Paint.Style.FILL);
            this.stageProgressPaint = paint8;
        }

        @Override
        protected void onDraw(Canvas canvas) {
            int accentVariant$default;
            Canvas canvas2 = canvas;
            Intrinsics.checkNotNullParameter(canvas2, "canvas");
            super.onDraw(canvas);
            canvas2.save();
            canvas2.translate(this.this$0.designOffsetX, this.this$0.designOffsetY);
            canvas2.scale(this.this$0.designScale, this.this$0.designScale);
            drawStageProgress(canvas);
            this.wireOuterPaint.setColor(Color.argb(235, 16, 24, 14));
            this.wirePaint.setColor(WireConnectionView.accentVariant$default(this.this$0, 116, 255, 150, 0, 8, null));
            this.wireCorePaint.setColor(this.this$0.accentVariant(220, 255, 190, 225));
            int i = 0;
            boolean z = this.this$0.errorUntil > SystemClock.uptimeMillis();
            WireConnectionView wireConnectionView = this.this$0;
            int i2 = 0;
            for (Object obj : CollectionsKt.zipWithNext(this.this$0.path)) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Pair pair = (Pair) obj;
                drawSmoothWire(canvas2, ((WireContact) wireConnectionView.contacts.get(((Number) pair.component1()).intValue())).getPoint(), ((WireContact) wireConnectionView.contacts.get(((Number) pair.component2()).intValue())).getPoint(), i2);
                i2 = i3;
            }
            if (!this.this$0.stageCompleted || this.this$0.path.size() != this.this$0.contacts.size()) {
                if (!this.this$0.path.isEmpty()) {
                    WireConnectionView wireConnectionView2 = this.this$0;
                    if (z) {
                        PointF pointF = wireConnectionView2.errorPreviewStart;
                        PointF pointF2 = this.this$0.errorPreviewTarget;
                        if (pointF != null && pointF2 != null && ((float) Math.hypot(pointF2.x - pointF.x, pointF2.y - pointF.y)) > 1.0f) {
                            this.previewPaint.setColor(Color.rgb(255, 61, 83));
                            canvas2.drawLine(pointF.x, pointF.y, pointF2.x, pointF2.y, this.previewPaint);
                        }
                    } else {
                        PointF point = ((WireContact) wireConnectionView2.contacts.get(((Number) CollectionsKt.last((List<? extends Object>) this.this$0.path)).intValue())).getPoint();
                        PointF pointF3 = this.this$0.pointerDesignPoint;
                        if (pointF3 != null && ((float) Math.hypot(pointF3.x - point.x, pointF3.y - point.y)) > 1.0f) {
                            this.previewPaint.setColor(this.this$0.accentVariant(210, 255, 154, 220));
                            canvas2 = canvas;
                            canvas2.drawLine(point.x, point.y, pointF3.x, pointF3.y, this.previewPaint);
                        }
                    }
                    canvas2 = canvas;
                }
            } else {
                drawSmoothWire(canvas2, ((WireContact) this.this$0.contacts.get(((Number) CollectionsKt.last((List<? extends Object>) this.this$0.path)).intValue())).getPoint(), ((WireContact) this.this$0.contacts.get(((Number) CollectionsKt.first((List<? extends Object>) this.this$0.path)).intValue())).getPoint(), this.this$0.path.size());
            }
            WireConnectionView wireConnectionView3 = this.this$0;
            for (Object obj2 : this.this$0.contacts) {
                int i4 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                WireContact wireContact = (WireContact) obj2;
                Bitmap bitmap = wireContact.getPolarity() == Polarity.POSITIVE ? wireConnectionView3.plusBitmap : wireConnectionView3.minusBitmap;
                PointF pointF4 = wireContact.getPolarity() == Polarity.POSITIVE ? wireConnectionView3.plusVisibleCenter : wireConnectionView3.minusVisibleCenter;
                float f = wireConnectionView3.contactDrawSize / 2.0f;
                canvas2.drawBitmap(bitmap, (Rect) null, new RectF((wireContact.getPoint().x - f) - (pointF4.x * wireConnectionView3.contactDrawSize), (wireContact.getPoint().y - f) - (pointF4.y * wireConnectionView3.contactDrawSize), (wireContact.getPoint().x + f) - (pointF4.x * wireConnectionView3.contactDrawSize), (wireContact.getPoint().y + f) - (pointF4.y * wireConnectionView3.contactDrawSize)), this.bitmapPaint);
                drawContactGlyph(canvas2, wireContact);
                i = i4;
            }
            if (!this.this$0.path.isEmpty()) {
                PointF point2 = ((WireContact) this.this$0.contacts.get(((Number) CollectionsKt.last((List<? extends Object>) this.this$0.path)).intValue())).getPoint();
                Paint paint = this.ringPaint;
                if (z && this.this$0.errorContactIndex == ((Number) CollectionsKt.last((List<? extends Object>) this.this$0.path)).intValue()) {
                    accentVariant$default = Color.rgb(255, 61, 83);
                } else {
                    accentVariant$default = WireConnectionView.accentVariant$default(this.this$0, 164, 255, 103, 0, 8, null);
                }
                paint.setColor(accentVariant$default);
                canvas2.drawCircle(point2.x, point2.y, ((this.this$0.contactDrawSize * 0.9f) / 2.0f) + 2.0f, this.ringPaint);
            }
            int size = this.this$0.contacts.size();
            int i5 = this.this$0.errorContactIndex;
            if (i5 >= 0 && i5 < size && this.this$0.errorUntil > SystemClock.uptimeMillis()) {
                PointF point3 = ((WireContact) this.this$0.contacts.get(this.this$0.errorContactIndex)).getPoint();
                canvas2.drawCircle(point3.x, point3.y, ((this.this$0.contactDrawSize * 0.9f) / 2.0f) + 7.0f, this.errorGlowPaint);
                this.ringPaint.setColor(Color.rgb(255, 61, 83));
                canvas2.drawCircle(point3.x, point3.y, (this.this$0.contactDrawSize / 2.0f) + 13.0f, this.ringPaint);
            }
            canvas2.restore();
        }

        @Override
        public boolean onTouchEvent(MotionEvent event) {
            Intrinsics.checkNotNullParameter(event, "event");
            WireConnectionView wireConnectionView = this.this$0;
            wireConnectionView.pointerDesignPoint = wireConnectionView.toDesignPoint(event.getX(), event.getY());
            invalidate();
            return true;
        }

        private final void drawSmoothWire(Canvas canvas, PointF pointF, PointF pointF2, int i) {
            float f = pointF2.x - pointF.x;
            float f2 = pointF2.y - pointF.y;
            float hypot = (float) Math.hypot(f, f2);
            if (hypot <= 1.0f) {
                return;
            }
            float f3 = (-f2) / hypot;
            float f4 = f / hypot;
            float min = Math.min(48.0f, hypot * 0.12f) * ((i & 1) != 0 ? -1.0f : 1.0f);
            Path path = new Path();
            path.moveTo(pointF.x, pointF.y);
            float f5 = f3 * min;
            float f6 = f4 * min;
            path.cubicTo(pointF.x + (f * 0.34f) + f5, pointF.y + (0.34f * f2) + f6, pointF.x + (f * 0.66f) + f5, pointF.y + (f2 * 0.66f) + f6, pointF2.x, pointF2.y);
            canvas.drawPath(path, this.wireOuterPaint);
            canvas.drawPath(path, this.wirePaint);
            canvas.drawPath(path, this.wireCorePaint);
        }

        private final void drawStageProgress(Canvas canvas) {
            int accentColor;
            int length = this.this$0.stageContactCounts.length;
            WireConnectionView wireConnectionView = this.this$0;
            for (int i = 0; i < length; i++) {
                Paint paint = this.stageProgressPaint;
                if (i < wireConnectionView.stageIndex || (wireConnectionView.stageCompleted && i == wireConnectionView.stageIndex)) {
                    accentColor = wireConnectionView.getAccentColor();
                } else {
                    accentColor = Color.argb(66, 255, 255, 255);
                }
                paint.setColor(accentColor);
                float rightChromeDesignX = wireConnectionView.rightChromeDesignX(1573.0f) + (i * 36.0f);
                float f = wireConnectionView.topChromeDesignY(153.0f);
                canvas.drawRect(rightChromeDesignX, f, rightChromeDesignX + 30.0f, f + 6.0f, this.stageProgressPaint);
            }
        }

        private final void drawContactGlyph(Canvas canvas, WireContact wireContact) {
            if (this.this$0.config.getAssets().getDrawPolarityGlyphs()) {
                String str = wireContact.getPolarity() == Polarity.POSITIVE ? this.positiveGlyph : this.negativeGlyph;
                this.glyphPaint.getTextBounds(str, 0, str.length(), this.glyphBounds);
                canvas.drawText(str, wireContact.getPoint().x - ((this.glyphBounds.left + this.glyphBounds.right) / 2.0f), wireContact.getPoint().y - ((this.glyphBounds.top + this.glyphBounds.bottom) / 2.0f), this.glyphPaint);
            }
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/arizonagames/feature/minigames/wireconnection/WireConnectionView$WireContact;", "", "point", "Landroid/graphics/PointF;", "polarity", "Lcom/arizonagames/feature/minigames/wireconnection/WireConnectionView$Polarity;", "<init>", "(Landroid/graphics/PointF;Lcom/arizonagames/feature/minigames/wireconnection/WireConnectionView$Polarity;)V", "getPoint", "()Landroid/graphics/PointF;", "getPolarity", "()Lcom/arizonagames/feature/minigames/wireconnection/WireConnectionView$Polarity;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "wire-connection"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class WireContact {
        private final PointF point;
        private final Polarity polarity;

        public static WireContact copy$default(WireContact wireContact, PointF pointF, Polarity polarity, int i, Object obj) {
            if ((i & 1) != 0) {
                pointF = wireContact.point;
            }
            if ((i & 2) != 0) {
                polarity = wireContact.polarity;
            }
            return wireContact.copy(pointF, polarity);
        }

        public final PointF component1() {
            return this.point;
        }

        public final Polarity component2() {
            return this.polarity;
        }

        public final WireContact copy(PointF point, Polarity polarity) {
            Intrinsics.checkNotNullParameter(point, "point");
            Intrinsics.checkNotNullParameter(polarity, "polarity");
            return new WireContact(point, polarity);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof WireContact) {
                WireContact wireContact = (WireContact) obj;
                return Intrinsics.areEqual(this.point, wireContact.point) && this.polarity == wireContact.polarity;
            }
            return false;
        }

        public int hashCode() {
            return (this.point.hashCode() * 31) + this.polarity.hashCode();
        }

        public String toString() {
            PointF pointF = this.point;
            return "WireContact(point=" + pointF + ", polarity=" + this.polarity + ")";
        }

        public WireContact(PointF point, Polarity polarity) {
            Intrinsics.checkNotNullParameter(point, "point");
            Intrinsics.checkNotNullParameter(polarity, "polarity");
            this.point = point;
            this.polarity = polarity;
        }

        public final PointF getPoint() {
            return this.point;
        }

        public final Polarity getPolarity() {
            return this.polarity;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/arizonagames/feature/minigames/wireconnection/WireConnectionView$Polarity;", "", "<init>", "(Ljava/lang/String;I)V", "POSITIVE", "NEGATIVE", "wire-connection"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Polarity {
        private static final EnumEntries $ENTRIES;
        private static final Polarity[] $VALUES;
        public static final Polarity POSITIVE = new Polarity("POSITIVE", 0);
        public static final Polarity NEGATIVE = new Polarity("NEGATIVE", 1);

        private static final Polarity[] $values() {
            return new Polarity[]{POSITIVE, NEGATIVE};
        }

        public static EnumEntries<Polarity> getEntries() {
            return $ENTRIES;
        }

        public static Polarity valueOf(String str) {
            return (Polarity) Enum.valueOf(Polarity.class, str);
        }

        public static Polarity[] values() {
            return (Polarity[]) $VALUES.clone();
        }

        static {
            Polarity[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private Polarity(String str, int i) {
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0010\t\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020%X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/arizonagames/feature/minigames/wireconnection/WireConnectionView$Companion;", "", "<init>", "()V", "DESIGN_WIDTH", "", "DESIGN_HEIGHT", "CONTACT_DRAW_SIZE", "CONTACT_DRAW_SIZE_STAGE_TWO", "CONTACT_DRAW_SIZE_STAGE_THREE", "CONTACT_HIT_SIZE", "CONTACT_GLYPH_SIZE", "CONTACT_VISIBLE_ASSET_RATIO", "VISIBLE_ALPHA_THRESHOLD", "", "MIN_CONTACT_DISTANCE_FACTOR", "ANGULAR_JITTER_RATIO", "RADIAL_JITTER_RATIO", "MAX_CONTACT_GENERATION_ATTEMPTS", "FIELD_LEFT", "FIELD_TOP", "FIELD_RIGHT", "FIELD_BOTTOM", "DEFAULT_ACCENT_COLOR", "DEFAULT_ACCENT_RED", "DEFAULT_ACCENT_GREEN", "DEFAULT_ACCENT_BLUE", "SELECTED_LABEL_WIDTH", "SELECTED_LABEL_HEIGHT", "SELECTED_LABEL_CENTER_OFFSET", "SELECTED_LABEL_GAP", "SELECTED_LABEL_SAFE_MARGIN", "DEFAULT_INSTRUCTION_TOP", "INSTRUCTION_TITLE_GAP", "INSTRUCTION_TO_UNDO_OFFSET", "MAX_CONTACTS", "STAGE_ADVANCE_DELAY_MS", "", "ERROR_FLASH_MS", "EPSILON", "wire-connection"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

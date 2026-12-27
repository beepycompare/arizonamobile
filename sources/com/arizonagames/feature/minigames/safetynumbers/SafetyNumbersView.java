package com.arizonagames.feature.minigames.safetynumbers;

import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Insets;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.Layout;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.DisplayCutout;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.media3.extractor.ts.TsExtractor;
import com.arizonagames.feature.minigames.safetynumbers.SafetyNumbersView;
import com.google.android.material.navigation.NavigationBarView;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import okhttp3.internal.ws.WebSocketProtocol;
import ru.mrlargha.commonui.minigames.Minigame;
import ru.mrlargha.commonui.utils.MinigameSoundPlayer;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
@Metadata(d1 = {"\u0000â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b/\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 Ù\u00012\u00020\u00012\u00020\u0002:\u0006×\u0001Ø\u0001Ù\u0001B7\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u001a\u0002\b\r¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010l\u001a\u00020\u0015H\u0014J\b\u0010m\u001a\u00020\u0015H\u0014J\u0018\u0010n\u001a\u00020\u00152\u0006\u0010o\u001a\u00020\u000f2\u0006\u0010p\u001a\u00020HH\u0014J\u0010\u0010q\u001a\u00020\u00152\u0006\u0010p\u001a\u00020HH\u0014J\u0010\u0010r\u001a\u00020\u00142\u0006\u0010s\u001a\u00020tH\u0016J\u0010\u0010u\u001a\u00020\u00152\u0006\u0010v\u001a\u00020\u0014H\u0016J(\u0010w\u001a\u00020\u00152\u0006\u0010x\u001a\u00020H2\u0006\u0010y\u001a\u00020H2\u0006\u0010z\u001a\u00020H2\u0006\u0010{\u001a\u00020HH\u0014J\u0018\u0010|\u001a\u00020\u00152\u0006\u0010}\u001a\u00020H2\u0006\u0010~\u001a\u00020HH\u0014J5\u0010\u007f\u001a\u00020\u00152\u0007\u0010\u0080\u0001\u001a\u00020\u00142\u0007\u0010\u0081\u0001\u001a\u00020H2\u0007\u0010\u0082\u0001\u001a\u00020H2\u0007\u0010\u0083\u0001\u001a\u00020H2\u0007\u0010\u0084\u0001\u001a\u00020HH\u0014J\t\u0010\u0085\u0001\u001a\u00020\u0015H\u0016J\t\u0010\u0086\u0001\u001a\u00020\u0015H\u0016J\t\u0010\u0087\u0001\u001a\u00020\u0015H\u0016J\u0014\u0010\u0088\u0001\u001a\u00020\u00152\t\b\u0002\u0010\u0089\u0001\u001a\u00020\u0014H\u0002J\t\u0010\u008a\u0001\u001a\u00020\u0014H\u0002J\t\u0010\u008b\u0001\u001a\u00020\u0015H\u0002J\t\u0010\u008c\u0001\u001a\u00020\u0015H\u0002J\u0012\u0010\u008d\u0001\u001a\u00020\u00152\u0007\u0010\u008e\u0001\u001a\u00020HH\u0002J\t\u0010\u008f\u0001\u001a\u00020\u0015H\u0002J\u0012\u0010\u0090\u0001\u001a\u00020\u00152\u0007\u0010\u0091\u0001\u001a\u00020HH\u0002J\u001b\u0010\u0092\u0001\u001a\u00020\u00152\u0007\u0010\u0093\u0001\u001a\u00020H2\u0007\u0010\u008e\u0001\u001a\u00020HH\u0002J\u0012\u0010\u0094\u0001\u001a\u00020\u00152\u0007\u0010\u0091\u0001\u001a\u00020HH\u0002J\t\u0010\u0095\u0001\u001a\u00020\u0015H\u0002J\t\u0010\u0096\u0001\u001a\u00020\u0015H\u0002J\t\u0010\u0097\u0001\u001a\u00020\u0015H\u0002J\u0012\u0010\u0098\u0001\u001a\u00020\u00152\u0007\u0010\u0099\u0001\u001a\u00020\u0014H\u0002J\t\u0010\u009a\u0001\u001a\u00020\u0015H\u0002J\t\u0010\u009b\u0001\u001a\u00020\u0015H\u0002J\t\u0010\u009c\u0001\u001a\u00020\u0015H\u0002J+\u0010\u009d\u0001\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020.2\u0007\u0010\u009e\u0001\u001a\u00020H2\u0006\u0010\u0012\u001a\u00020H2\u0007\u0010\u009f\u0001\u001a\u00020\u0014H\u0002J\t\u0010 \u0001\u001a\u00020\u0015H\u0002J\u0012\u0010¡\u0001\u001a\u00020\u00152\u0007\u0010¢\u0001\u001a\u00020KH\u0002J\n\u0010£\u0001\u001a\u00030¤\u0001H\u0002J\t\u0010¥\u0001\u001a\u00020\u0015H\u0002J\t\u0010¦\u0001\u001a\u00020\u0015H\u0002J\u0012\u0010§\u0001\u001a\u00020D2\u0007\u0010\u0091\u0001\u001a\u00020HH\u0002J\u0012\u0010¨\u0001\u001a\u00020\u00152\u0007\u0010©\u0001\u001a\u00020.H\u0002J\u0012\u0010ª\u0001\u001a\u00020\u00152\u0007\u0010©\u0001\u001a\u00020.H\u0002J\n\u0010«\u0001\u001a\u00030¬\u0001H\u0002J\u0019\u0010\u00ad\u0001\u001a\u00020\u00152\u0006\u0010x\u001a\u00020H2\u0006\u0010y\u001a\u00020HH\u0002J\u0019\u0010®\u0001\u001a\u00020\u00152\u0006\u0010x\u001a\u00020H2\u0006\u0010y\u001a\u00020HH\u0002J-\u0010¯\u0001\u001a\u00020\u00152\u0007\u0010°\u0001\u001a\u00020F2\u0007\u0010±\u0001\u001a\u00020F2\u0007\u0010²\u0001\u001a\u00020F2\u0007\u0010³\u0001\u001a\u00020FH\u0002J\t\u0010´\u0001\u001a\u00020\u0015H\u0002JA\u0010µ\u0001\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u000f2\u0007\u0010¶\u0001\u001a\u00020F2\u0007\u0010·\u0001\u001a\u00020F2\u0006\u0010x\u001a\u00020F2\u0006\u0010y\u001a\u00020F2\f\b\u0002\u0010¸\u0001\u001a\u0005\u0018\u00010¹\u0001H\u0002J3\u0010º\u0001\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u000f2\u0007\u0010¶\u0001\u001a\u00020F2\u0007\u0010·\u0001\u001a\u00020F2\u0006\u0010x\u001a\u00020F2\u0006\u0010y\u001a\u00020FH\u0002J5\u0010»\u0001\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u000f2\u0007\u0010\u0081\u0001\u001a\u00020H2\u0007\u0010\u0082\u0001\u001a\u00020H2\u0007\u0010¼\u0001\u001a\u00020H2\u0007\u0010½\u0001\u001a\u00020HH\u0002J\u001a\u0010¾\u0001\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020.2\u0007\u0010¿\u0001\u001a\u00020FH\u0002J#\u0010À\u0001\u001a\u00020F2\u0006\u0010\u000e\u001a\u00020.2\u0007\u0010¿\u0001\u001a\u00020F2\u0007\u0010Á\u0001\u001a\u00020HH\u0002J\t\u0010Â\u0001\u001a\u00020FH\u0002J?\u0010Ã\u0001\u001a\u00020F2\u0006\u0010\u000e\u001a\u00020.2\b\u0010Ä\u0001\u001a\u00030¤\u00012\u0007\u0010Å\u0001\u001a\u00020F2\u0007\u0010Æ\u0001\u001a\u00020F2\u0007\u0010Ç\u0001\u001a\u00020F2\u0007\u0010È\u0001\u001a\u00020FH\u0002JO\u0010É\u0001\u001a\u00020F2\u0006\u0010\u000e\u001a\u00020.2\u0007\u0010Å\u0001\u001a\u00020F2\u0007\u0010Æ\u0001\u001a\u00020F2\u0007\u0010Ç\u0001\u001a\u00020F2\u0007\u0010È\u0001\u001a\u00020F2\u0007\u0010¿\u0001\u001a\u00020F2\t\u0010Ê\u0001\u001a\u0004\u0018\u00010HH\u0002¢\u0006\u0003\u0010Ë\u0001J#\u0010Ì\u0001\u001a\u00020F2\u0006\u0010\u000e\u001a\u00020.2\u0007\u0010\u009e\u0001\u001a\u00020H2\u0007\u0010Í\u0001\u001a\u00020FH\u0002J$\u0010Î\u0001\u001a\u00020.2\u0007\u0010Ï\u0001\u001a\u00020F2\u0007\u0010Ð\u0001\u001a\u00020H2\u0007\u0010Ñ\u0001\u001a\u00020HH\u0002J\t\u0010²\u0001\u001a\u00020FH\u0002J\t\u0010Ò\u0001\u001a\u00020\nH\u0002J\u001c\u0010Ó\u0001\u001a\u00030¬\u00012\u0007\u0010Ð\u0001\u001a\u00020H2\u0007\u0010Ô\u0001\u001a\u00020FH\u0002J\n\u0010Õ\u0001\u001a\u00030Ö\u0001H\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R@\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00132\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0013@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u001cX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u0015\u0010)\u001a\t\u0018\u00010*¢\u0006\u0002\b+X\u0082\u0004¢\u0006\u0002\n\u0000R\u0015\u0010,\u001a\t\u0018\u00010*¢\u0006\u0002\b+X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u000206X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u00109\u001a\u00060:R\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010;\u001a\b\u0012\u0004\u0012\u00020.0<X\u0082\u0004¢\u0006\u0004\n\u0002\u0010=R\u0016\u0010>\u001a\n @*\u0004\u0018\u00010?0?X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010A\u001a\n @*\u0004\u0018\u00010?0?X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010B\u001a\n @*\u0004\u0018\u00010?0?X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020DX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020FX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020HX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020HX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020KX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010T\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0004\n\u0002\u0010UR\u000e\u0010V\u001a\u00020HX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010W\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010X\u001a\u00020HX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020HX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010Z\u001a\u0004\u0018\u00010[X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u00020HX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010]\u001a\u0004\u0018\u00010DX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010_\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010`\u001a\u00020HX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010a\u001a\u00020FX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010b\u001a\u00020FX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010c\u001a\u00020FX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010d\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010e\u001a\u00020HX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010f\u001a\u00020HX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010g\u001a\u00020FX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010h\u001a\u00020HX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010i\u001a\u00020HX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010j\u001a\u00020HX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010k\u001a\u00020HX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006Ú\u0001"}, d2 = {"Lcom/arizonagames/feature/minigames/safetynumbers/SafetyNumbersView;", "Landroid/widget/FrameLayout;", "Lru/mrlargha/commonui/minigames/Minigame;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "config", "Lcom/arizonagames/feature/minigames/safetynumbers/SafetyNumbersConfig;", "sharedSoundPlayer", "Lru/mrlargha/commonui/utils/MinigameSoundPlayer;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;Lcom/arizonagames/feature/minigames/safetynumbers/SafetyNumbersConfig;Lru/mrlargha/commonui/utils/MinigameSoundPlayer;)V", "Lkotlin/jvm/JvmOverloads;", "view", "Landroid/view/View;", "getView", "()Landroid/view/View;", "value", "Lkotlin/Function1;", "", "", "onFinished", "getOnFinished", "()Lkotlin/jvm/functions/Function1;", "setOnFinished", "(Lkotlin/jvm/functions/Function1;)V", "onCloseRequested", "Lkotlin/Function0;", "getOnCloseRequested", "()Lkotlin/jvm/functions/Function0;", "setOnCloseRequested", "(Lkotlin/jvm/functions/Function0;)V", "handler", "Landroid/os/Handler;", "soundPlayer", "visibilityRefresh", "Ljava/lang/Runnable;", "backgroundView", "Landroid/widget/ImageView;", "boardView", "headingTypeface", "Landroid/graphics/Typeface;", "Lorg/jspecify/annotations/Nullable;", "regularTypeface", "titleView", "Landroid/widget/TextView;", "infoView", "instructionView", "timerLabelView", "timerView", "expectedView", "progressView", "controlHintCard", "Lru/mrlargha/commonui/utils/ui/CustomCardView;", "controlHintIcon", "controlHintView", "closeView", "Lcom/arizonagames/feature/minigames/safetynumbers/SafetyNumbersView$CloseControl;", "numberButtons", "", "[Landroid/widget/TextView;", "buttonLeftBitmap", "Landroid/graphics/Bitmap;", "kotlin.jvm.PlatformType", "buttonCenterBitmap", "buttonRightBitmap", "values", "", "numberTextSizePx", "", "expected", "", "found", "deadlineElapsed", "", "attemptStarted", "paused", "resumeRequested", "hidden", "visibilityAggregated", "finished", "finishPublished", "resultDelivered", "pendingResult", "Ljava/lang/Boolean;", "timerToken", "timerRunnable", "feedbackToken", "flashToken", "shuffleAnimator", "Landroid/animation/ValueAnimator;", "pendingShuffleIndex", "pendingShuffleValues", "feedbackInProgress", "successPending", "wrongFlashIndex", "originX", "originY", "designScale", "geometryDirty", "geometryWidth", "geometryHeight", "geometryFontScale", "insetLeft", "insetTop", "insetRight", "insetBottom", "onAttachedToWindow", "onDetachedFromWindow", "onVisibilityChanged", "changedView", "visibility", "onWindowVisibilityChanged", "dispatchKeyEvent", "event", "Landroid/view/KeyEvent;", "onVisibilityAggregated", "isVisible", "onSizeChanged", "width", "height", "oldWidth", "oldHeight", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "onLayout", "changed", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "restart", "pauseGame", "resumeGame", "refreshVisibilityState", "deferIfNotShown", "isActuallyVisible", "startAttempt", "scheduleTimerOrFinish", "timerTick", "token", "stopTimer", "onNumberClicked", FirebaseAnalytics.Param.INDEX, "startShuffleAnimation", "clickedIndex", "flashWrong", "clearWrongFlash", "finishFeedbackImmediately", "cancelShuffleAnimation", "finish", "success", "deliverPendingResultIfVisible", "updateUi", "updateProgress", "setCounterText", "stringId", "highlightValue", "updateButtons", "updateTimer", "remainingMillis", "timerText", "", "clearButtonBackgrounds", "shuffleValues", "shuffledValuesKeeping", "setNormalBackground", "button", "setCorrectBackground", "wrongBackground", "Landroid/graphics/drawable/GradientDrawable;", "ensureGeometry", "updateGeometry", "layoutBoardVariant", "viewWidth", "viewHeight", "titleTextSizePx", "typographyScale", "layoutControlHint", "place", "x", "y", "parentOrigin", "Landroid/view/ViewGroup;", "placeChromeRight", "placeAt", "scaledWidth", "scaledHeight", "configureTextMetrics", "lineHeight", "actualTextSlotHeight", "lineCount", "instructionSlotHeight", "fitSingleLineTextSize", "sample", "maxSizePx", "minSizePx", "maxWidthPx", "maxHeightPx", "fitWrappedTextSize", "maxLines", "(Landroid/widget/TextView;FFFFFLjava/lang/Integer;)F", "counterSlotWidth", "minimumWidth", "styledText", "size", "color", "style", "sound", "roundedBackground", "radius", "matchParentParams", "Landroid/widget/FrameLayout$LayoutParams;", "CloseControl", "SafetyNumbersButtonDrawable", "Companion", "safety-numbers"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class SafetyNumbersView extends FrameLayout implements Minigame {
    private static final float BOARD_ASPECT = 1.1064676f;
    private static final float BOARD_GRID_MARGIN = 24.0f;
    private static final float BOARD_TILE_GAP = 14.0f;
    private static final float BOARD_VERTICAL_MARGIN = 40.0f;
    private static final long CORRECT_FLASH_MS = 300;
    public static final Companion Companion = new Companion(null);
    private static final float DESIGN_HEIGHT = 1080.0f;
    private static final float DESIGN_WIDTH = 1920.0f;
    private static final long GAME_DURATION_MS = 180000;
    private static final int GRID_COLUMNS = 6;
    private static final int NUMBER_COUNT = 30;
    private static final long SHUFFLE_DURATION_MS = 200;
    private static final long TIMER_INTERVAL_MS = 250;
    private static final long TIMER_WARNING_MS = 30000;
    private static final long WRONG_FLASH_MS = 400;
    private static final long WRONG_TIME_PENALTY_MS = 3000;
    private boolean attemptStarted;
    private final ImageView backgroundView;
    private final ImageView boardView;
    private final Bitmap buttonCenterBitmap;
    private final Bitmap buttonLeftBitmap;
    private final Bitmap buttonRightBitmap;
    private final CloseControl closeView;
    private final SafetyNumbersConfig config;
    private final CustomCardView controlHintCard;
    private final ImageView controlHintIcon;
    private final TextView controlHintView;
    private long deadlineElapsed;
    private float designScale;
    private int expected;
    private final TextView expectedView;
    private boolean feedbackInProgress;
    private int feedbackToken;
    private boolean finishPublished;
    private boolean finished;
    private int flashToken;
    private int found;
    private boolean geometryDirty;
    private float geometryFontScale;
    private int geometryHeight;
    private int geometryWidth;
    private final Handler handler;
    private final Typeface headingTypeface;
    private boolean hidden;
    private final ImageView infoView;
    private int insetBottom;
    private int insetLeft;
    private int insetRight;
    private int insetTop;
    private final TextView instructionView;
    private final TextView[] numberButtons;
    private float numberTextSizePx;
    private Function0<Unit> onCloseRequested;
    private Function1<? super Boolean, Unit> onFinished;
    private float originX;
    private float originY;
    private boolean paused;
    private Boolean pendingResult;
    private int pendingShuffleIndex;
    private int[] pendingShuffleValues;
    private final TextView progressView;
    private final Typeface regularTypeface;
    private boolean resultDelivered;
    private boolean resumeRequested;
    private final MinigameSoundPlayer sharedSoundPlayer;
    private ValueAnimator shuffleAnimator;
    private MinigameSoundPlayer soundPlayer;
    private boolean successPending;
    private final TextView timerLabelView;
    private Runnable timerRunnable;
    private int timerToken;
    private final TextView timerView;
    private final TextView titleView;
    private final int[] values;
    private boolean visibilityAggregated;
    private final Runnable visibilityRefresh;
    private int wrongFlashIndex;

    public SafetyNumbersView(Context context) {
        this(context, null, null, null, 14, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public SafetyNumbersView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, null, null, 12, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public SafetyNumbersView(Context context, AttributeSet attributeSet, SafetyNumbersConfig config) {
        this(context, attributeSet, config, null, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
    }

    public SafetyNumbersView(Context context, AttributeSet attributeSet, SafetyNumbersConfig config, MinigameSoundPlayer minigameSoundPlayer) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        this.config = config;
        this.sharedSoundPlayer = minigameSoundPlayer;
        this.handler = new Handler(Looper.getMainLooper());
        this.soundPlayer = minigameSoundPlayer == null ? new MinigameSoundPlayer() : minigameSoundPlayer;
        this.visibilityRefresh = new Runnable() {
            @Override
            public final void run() {
                SafetyNumbersView.refreshVisibilityState$default(SafetyNumbersView.this, false, 1, null);
            }
        };
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        imageView.setImageResource(config.getAppearance().getBackgroundRes());
        imageView.setImportantForAccessibility(2);
        this.backgroundView = imageView;
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(ImageView.ScaleType.FIT_XY);
        Integer boardRes = config.getAssets().getBoardRes();
        if (boardRes != null) {
            imageView2.setImageResource(boardRes.intValue());
        }
        imageView2.setVisibility(config.getAssets().getBoardRes() != null ? 0 : 8);
        imageView2.setImportantForAccessibility(2);
        this.boardView = imageView2;
        this.headingTypeface = ResourcesCompat.getFont(context, ru.mrlargha.commonui.R.font.heading_now_66_bold);
        this.regularTypeface = ResourcesCompat.getFont(context, ru.mrlargha.commonui.R.font.heading_now_64_regular);
        TextView styledText = styledText(52.0f, -1, 1);
        styledText.setText(context.getString(config.getAppearance().getTitleRes()));
        styledText.setGravity(48);
        boolean z = config.getAssets().getBoardRes() != null;
        styledText.setSingleLine(!z);
        styledText.setMaxLines(z ? 2 : 1);
        this.titleView = styledText;
        ImageView imageView3 = new ImageView(context);
        imageView3.setImageResource(config.getAssets().getInfoRes());
        imageView3.setImportantForAccessibility(2);
        imageView3.setContentDescription(null);
        this.infoView = imageView3;
        TextView styledText2 = styledText(26.0f, -1, 0);
        styledText2.setText(context.getString(config.getAppearance().getInstructionRes()));
        styledText2.setGravity(8388659);
        styledText2.setPadding(0, 0, 0, 0);
        styledText2.setBackground(null);
        this.instructionView = styledText2;
        TextView styledText3 = styledText(20.0f, -1, 1);
        styledText3.setText(context.getString(R.string.safety_numbers_timer_label));
        styledText3.setGravity(NavigationBarView.ITEM_GRAVITY_START_CENTER);
        this.timerLabelView = styledText3;
        TextView styledText4 = styledText(68.0f, config.getAppearance().getAccentColor(), 1);
        styledText4.setGravity(NavigationBarView.ITEM_GRAVITY_START_CENTER);
        this.timerView = styledText4;
        TextView styledText5 = styledText(30.0f, -1, 1);
        styledText5.setGravity(17);
        styledText5.setSingleLine(true);
        this.expectedView = styledText5;
        TextView styledText6 = styledText(30.0f, -1, 1);
        styledText6.setGravity(17);
        styledText6.setSingleLine(true);
        this.progressView = styledText6;
        CustomCardView customCardView = new CustomCardView(context, null);
        customCardView.setCorners(6.0f);
        customCardView.setBackground(Color.argb(190, 0, 0, 0));
        customCardView.setImportantForAccessibility(1);
        customCardView.setContentDescription(context.getString(R.string.safety_numbers_control_hint));
        this.controlHintCard = customCardView;
        ImageView imageView4 = new ImageView(context);
        imageView4.setImageResource(config.getAssets().getMouseRes());
        imageView4.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView4.setImportantForAccessibility(2);
        imageView4.setContentDescription(null);
        this.controlHintIcon = imageView4;
        TextView styledText7 = styledText(16.0f, -1, 0);
        styledText7.setText(context.getString(R.string.safety_numbers_control_hint));
        styledText7.setGravity(16);
        styledText7.setMaxLines(2);
        this.controlHintView = styledText7;
        this.closeView = new CloseControl(R.string.safety_numbers_close_description);
        TextView[] textViewArr = new TextView[30];
        for (final int i = 0; i < 30; i++) {
            TextView textView = new TextView(context);
            textView.setGravity(17);
            textView.setIncludeFontPadding(false);
            textView.setTypeface(this.headingTypeface);
            textView.setTextColor(-1);
            textView.setClickable(true);
            textView.setFocusable(true);
            textView.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    SafetyNumbersView.this.onNumberClicked(i);
                }
            });
            textView.setOnKeyListener(new View.OnKeyListener() {
                @Override
                public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
                    boolean numberButtons$lambda$0$1;
                    numberButtons$lambda$0$1 = SafetyNumbersView.numberButtons$lambda$0$1(view, i2, keyEvent);
                    return numberButtons$lambda$0$1;
                }
            });
            Unit unit = Unit.INSTANCE;
            textViewArr[i] = textView;
        }
        this.numberButtons = textViewArr;
        this.buttonLeftBitmap = BitmapFactory.decodeResource(getResources(), this.config.getAssets().getButtonLeftRes());
        this.buttonCenterBitmap = BitmapFactory.decodeResource(getResources(), this.config.getAssets().getButtonCenterRes());
        this.buttonRightBitmap = BitmapFactory.decodeResource(getResources(), this.config.getAssets().getButtonRightRes());
        int[] iArr = new int[30];
        int i2 = 0;
        while (i2 < 30) {
            int i3 = i2 + 1;
            iArr[i2] = i3;
            i2 = i3;
        }
        this.values = iArr;
        this.numberTextSizePx = 64.0f;
        this.expected = 1;
        this.pendingShuffleIndex = -1;
        this.wrongFlashIndex = -1;
        this.designScale = 1.0f;
        this.geometryDirty = true;
        this.geometryWidth = -1;
        this.geometryHeight = -1;
        this.geometryFontScale = Float.NaN;
        setWillNotDraw(false);
        addView(this.backgroundView, matchParentParams());
        addView(this.boardView);
        addView(this.titleView);
        addView(this.instructionView);
        addView(this.infoView);
        addView(this.timerLabelView);
        addView(this.timerView);
        addView(this.expectedView);
        addView(this.progressView);
        addView(this.closeView);
        for (TextView textView2 : this.numberButtons) {
            addView(textView2);
        }
        setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() {
            @Override
            public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                return SafetyNumbersView._init_$lambda$0(SafetyNumbersView.this, view, windowInsets);
            }
        });
        restart();
    }

    public SafetyNumbersView(Context context, AttributeSet attributeSet, SafetyNumbersConfig safetyNumbersConfig, MinigameSoundPlayer minigameSoundPlayer, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet, (i & 4) != 0 ? new SafetyNumbersConfig(null, null, 3, null) : safetyNumbersConfig, (i & 8) != 0 ? null : minigameSoundPlayer);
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
        if (function1 != null) {
            deliverPendingResultIfVisible();
        }
    }

    @Override
    public Function0<Unit> getOnCloseRequested() {
        return this.onCloseRequested;
    }

    @Override
    public void setOnCloseRequested(Function0<Unit> function0) {
        this.onCloseRequested = function0;
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/arizonagames/feature/minigames/safetynumbers/SafetyNumbersView$CloseControl;", "Landroid/widget/FrameLayout;", "descriptionRes", "", "<init>", "(Lcom/arizonagames/feature/minigames/safetynumbers/SafetyNumbersView;I)V", "closeImage", "Landroid/widget/ImageView;", "updateGeometry", "", "scale", "", "safety-numbers"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private final class CloseControl extends FrameLayout {
        private final ImageView closeImage;
        private final int descriptionRes;

        public CloseControl(int i) {
            super(SafetyNumbersView.this.getContext());
            this.descriptionRes = i;
            ImageView imageView = new ImageView(SafetyNumbersView.this.getContext());
            imageView.setImageResource(R.drawable.safety_numbers_close);
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            imageView.setImportantForAccessibility(2);
            this.closeImage = imageView;
            setClickable(true);
            setFocusable(true);
            setImportantForAccessibility(1);
            setContentDescription(SafetyNumbersView.this.getContext().getString(i));
            addView(imageView);
            setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    SafetyNumbersView.CloseControl._init_$lambda$0(SafetyNumbersView.this, view);
                }
            });
        }

        static final void _init_$lambda$0(SafetyNumbersView safetyNumbersView, View view) {
            Function0<Unit> onCloseRequested = safetyNumbersView.getOnCloseRequested();
            if (onCloseRequested != null) {
                onCloseRequested.invoke();
            }
        }

        public final void updateGeometry(float f) {
            ViewGroup.LayoutParams layoutParams = this.closeImage.getLayoutParams();
            FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (layoutParams2 == null) {
                layoutParams2 = new FrameLayout.LayoutParams(1, 1);
            }
            int i = (int) (f * 120.0f);
            layoutParams2.width = Math.max(1, i);
            layoutParams2.height = Math.max(1, i);
            layoutParams2.leftMargin = 0;
            layoutParams2.topMargin = 0;
            layoutParams2.rightMargin = 0;
            layoutParams2.bottomMargin = 0;
            this.closeImage.setLayoutParams(layoutParams2);
        }
    }

    public static final boolean numberButtons$lambda$0$1(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            if (i == 66 || i == 23) {
                view.performClick();
                return true;
            }
            return false;
        }
        return false;
    }

    static final WindowInsets _init_$lambda$0(SafetyNumbersView safetyNumbersView, View view, WindowInsets windowInsets) {
        DisplayCutout displayCutout;
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        Intrinsics.checkNotNullParameter(windowInsets, "windowInsets");
        if (Build.VERSION.SDK_INT >= 30) {
            Insets insets = windowInsets.getInsets(WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout());
            Intrinsics.checkNotNullExpressionValue(insets, "getInsets(...)");
            safetyNumbersView.insetLeft = insets.left;
            safetyNumbersView.insetTop = insets.top;
            safetyNumbersView.insetRight = insets.right;
            safetyNumbersView.insetBottom = insets.bottom;
        } else {
            safetyNumbersView.insetLeft = windowInsets.getSystemWindowInsetLeft();
            safetyNumbersView.insetTop = windowInsets.getSystemWindowInsetTop();
            safetyNumbersView.insetRight = windowInsets.getSystemWindowInsetRight();
            safetyNumbersView.insetBottom = windowInsets.getSystemWindowInsetBottom();
            if (Build.VERSION.SDK_INT >= 28 && (displayCutout = windowInsets.getDisplayCutout()) != null) {
                safetyNumbersView.insetLeft = Math.max(safetyNumbersView.insetLeft, displayCutout.getSafeInsetLeft());
                safetyNumbersView.insetTop = Math.max(safetyNumbersView.insetTop, displayCutout.getSafeInsetTop());
                safetyNumbersView.insetRight = Math.max(safetyNumbersView.insetRight, displayCutout.getSafeInsetRight());
                safetyNumbersView.insetBottom = Math.max(safetyNumbersView.insetBottom, displayCutout.getSafeInsetBottom());
            }
        }
        safetyNumbersView.geometryDirty = true;
        safetyNumbersView.requestLayout();
        return windowInsets;
    }

    @Override
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.soundPlayer == null) {
            MinigameSoundPlayer minigameSoundPlayer = this.sharedSoundPlayer;
            if (minigameSoundPlayer == null) {
                minigameSoundPlayer = new MinigameSoundPlayer();
            }
            this.soundPlayer = minigameSoundPlayer;
        }
        this.visibilityAggregated = false;
        requestApplyInsets();
        refreshVisibilityState(true);
        deliverPendingResultIfVisible();
    }

    @Override
    protected void onDetachedFromWindow() {
        MinigameSoundPlayer minigameSoundPlayer;
        this.handler.removeCallbacks(this.visibilityRefresh);
        this.visibilityAggregated = false;
        this.hidden = true;
        MinigameSoundPlayer minigameSoundPlayer2 = this.soundPlayer;
        if (minigameSoundPlayer2 != null) {
            minigameSoundPlayer2.stop();
        }
        if (this.sharedSoundPlayer == null && (minigameSoundPlayer = this.soundPlayer) != null) {
            minigameSoundPlayer.release();
        }
        this.soundPlayer = null;
        stopTimer();
        finishFeedbackImmediately();
        super.onDetachedFromWindow();
    }

    @Override
    protected void onVisibilityChanged(View changedView, int i) {
        Intrinsics.checkNotNullParameter(changedView, "changedView");
        super.onVisibilityChanged(changedView, i);
        if (i != 0 || getWindowVisibility() != 0) {
            this.visibilityAggregated = false;
            this.hidden = true;
            MinigameSoundPlayer minigameSoundPlayer = this.soundPlayer;
            if (minigameSoundPlayer != null) {
                minigameSoundPlayer.stop();
            }
            stopTimer();
            finishFeedbackImmediately();
            return;
        }
        refreshVisibilityState(true);
    }

    @Override
    protected void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (i != 0) {
            this.visibilityAggregated = false;
            this.hidden = true;
            MinigameSoundPlayer minigameSoundPlayer = this.soundPlayer;
            if (minigameSoundPlayer != null) {
                minigameSoundPlayer.stop();
            }
            stopTimer();
            finishFeedbackImmediately();
            return;
        }
        refreshVisibilityState(true);
    }

    @Override
    public boolean dispatchKeyEvent(KeyEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getAction() == 1 && event.getKeyCode() == 111) {
            Function0<Unit> onCloseRequested = getOnCloseRequested();
            if (onCloseRequested != null) {
                onCloseRequested.invoke();
            }
            return true;
        }
        return super.dispatchKeyEvent(event);
    }

    @Override
    public void onVisibilityAggregated(boolean z) {
        super.onVisibilityAggregated(z);
        this.visibilityAggregated = z;
        if (z) {
            refreshVisibilityState$default(this, false, 1, null);
            return;
        }
        this.hidden = true;
        MinigameSoundPlayer minigameSoundPlayer = this.soundPlayer;
        if (minigameSoundPlayer != null) {
            minigameSoundPlayer.stop();
        }
        stopTimer();
        finishFeedbackImmediately();
    }

    @Override
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        ensureGeometry(i, i2);
    }

    @Override
    protected void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        ensureGeometry(size, size2);
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt == this.backgroundView) {
                ((ImageView) childAt).measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            } else {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                if (marginLayoutParams == null) {
                    marginLayoutParams = new ViewGroup.MarginLayoutParams(0, 0);
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(marginLayoutParams.width >= 0 ? marginLayoutParams.width : Math.max(0, (size - marginLayoutParams.leftMargin) - marginLayoutParams.rightMargin), 1073741824), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.height >= 0 ? marginLayoutParams.height : Math.max(0, (size2 - marginLayoutParams.topMargin) - marginLayoutParams.bottomMargin), 1073741824));
            }
        }
    }

    @Override
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ensureGeometry(i3 - i, i4 - i2);
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                childAt.layout(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.leftMargin + childAt.getMeasuredWidth(), marginLayoutParams.topMargin + childAt.getMeasuredHeight());
            }
        }
    }

    @Override
    public void restart() {
        stopTimer();
        cancelShuffleAnimation();
        this.timerToken++;
        this.feedbackToken++;
        this.flashToken++;
        this.expected = 1;
        this.found = 0;
        this.deadlineElapsed = 0L;
        this.attemptStarted = false;
        this.finished = false;
        this.finishPublished = false;
        this.resultDelivered = false;
        this.pendingResult = null;
        this.feedbackInProgress = false;
        this.successPending = false;
        this.wrongFlashIndex = -1;
        this.pendingShuffleIndex = -1;
        this.pendingShuffleValues = null;
        this.paused = false;
        this.resumeRequested = false;
        Iterator<Integer> it = ArraysKt.getIndices(this.values).iterator();
        while (it.hasNext()) {
            int nextInt = ((IntIterator) it).nextInt();
            this.values[nextInt] = nextInt + 1;
        }
        shuffleValues();
        updateUi();
        requestLayout();
        if (!this.paused && isAttachedToWindow() && getVisibility() == 0 && isShown()) {
            startAttempt();
        }
    }

    @Override
    public void pauseGame() {
        if (this.finished) {
            return;
        }
        this.paused = true;
        this.resumeRequested = false;
        MinigameSoundPlayer minigameSoundPlayer = this.soundPlayer;
        if (minigameSoundPlayer != null) {
            minigameSoundPlayer.stop();
        }
        stopTimer();
        finishFeedbackImmediately();
    }

    @Override
    public void resumeGame() {
        if (this.finished) {
            deliverPendingResultIfVisible();
            return;
        }
        this.paused = false;
        this.resumeRequested = true;
        if (this.hidden || !isActuallyVisible()) {
            return;
        }
        this.resumeRequested = false;
        if (this.attemptStarted) {
            scheduleTimerOrFinish();
        } else {
            startAttempt();
        }
    }

    public static void refreshVisibilityState$default(SafetyNumbersView safetyNumbersView, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        safetyNumbersView.refreshVisibilityState(z);
    }

    private final void refreshVisibilityState(boolean z) {
        if (!isAttachedToWindow() || getVisibility() != 0 || getWindowVisibility() != 0) {
            this.hidden = true;
        } else if (!isActuallyVisible()) {
            this.hidden = true;
            if (z) {
                this.handler.removeCallbacks(this.visibilityRefresh);
                this.handler.post(this.visibilityRefresh);
            }
        } else {
            this.hidden = false;
            if (this.finished) {
                deliverPendingResultIfVisible();
            } else if (this.paused && !this.resumeRequested) {
                deliverPendingResultIfVisible();
            } else {
                resumeGame();
            }
        }
    }

    private final boolean isActuallyVisible() {
        return this.visibilityAggregated || isShown();
    }

    private final void startAttempt() {
        if (this.attemptStarted || this.finished || this.paused || this.hidden || !isAttachedToWindow() || getVisibility() != 0 || getWindowVisibility() != 0 || !isActuallyVisible()) {
            return;
        }
        this.attemptStarted = true;
        this.deadlineElapsed = SystemClock.elapsedRealtime() + 180000;
        scheduleTimerOrFinish();
    }

    private final void scheduleTimerOrFinish() {
        stopTimer();
        if (!this.finished && !this.paused && !this.hidden && isAttachedToWindow() && getVisibility() == 0 && getWindowVisibility() == 0 && isActuallyVisible()) {
            long elapsedRealtime = this.deadlineElapsed - SystemClock.elapsedRealtime();
            if (elapsedRealtime <= 0) {
                updateTimer(0L);
                if (this.successPending) {
                    return;
                }
                finish(false);
                return;
            }
            updateTimer(elapsedRealtime);
            final int i = this.timerToken + 1;
            this.timerToken = i;
            Runnable runnable = new Runnable() {
                @Override
                public final void run() {
                    SafetyNumbersView.this.timerTick(i);
                }
            };
            this.timerRunnable = runnable;
            this.handler.postDelayed(runnable, 250L);
        }
    }

    public final void timerTick(final int i) {
        if (i == this.timerToken && !this.finished && !this.paused && !this.hidden && isAttachedToWindow() && getVisibility() == 0 && getWindowVisibility() == 0 && isActuallyVisible()) {
            long elapsedRealtime = this.deadlineElapsed - SystemClock.elapsedRealtime();
            if (elapsedRealtime <= 0) {
                updateTimer(0L);
                if (this.successPending) {
                    return;
                }
                finish(false);
                return;
            }
            updateTimer(elapsedRealtime);
            Runnable runnable = new Runnable() {
                @Override
                public final void run() {
                    SafetyNumbersView.this.timerTick(i);
                }
            };
            this.timerRunnable = runnable;
            this.handler.postDelayed(runnable, 250L);
        }
    }

    private final void stopTimer() {
        this.timerToken++;
        Runnable runnable = this.timerRunnable;
        if (runnable != null) {
            this.handler.removeCallbacks(runnable);
        }
        this.timerRunnable = null;
    }

    public final void onNumberClicked(final int i) {
        if (this.paused || this.hidden || this.finished || this.feedbackInProgress || getVisibility() != 0 || getWindowVisibility() != 0 || !isActuallyVisible()) {
            return;
        }
        sound().playClick();
        long elapsedRealtime = this.deadlineElapsed - SystemClock.elapsedRealtime();
        if (!this.attemptStarted || elapsedRealtime <= 0) {
            updateTimer(0L);
            finish(false);
        } else if (this.values[i] != this.expected) {
            sound().playError();
            flashWrong(i);
            long j = this.deadlineElapsed - 3000;
            this.deadlineElapsed = j;
            long elapsedRealtime2 = j - SystemClock.elapsedRealtime();
            if (elapsedRealtime2 <= 0) {
                updateTimer(0L);
                finish(false);
                return;
            }
            updateTimer(elapsedRealtime2);
            scheduleTimerOrFinish();
        } else {
            clearWrongFlash();
            sound().playCorrect();
            this.feedbackInProgress = true;
            final int i2 = this.feedbackToken + 1;
            this.feedbackToken = i2;
            this.pendingShuffleIndex = i;
            this.pendingShuffleValues = null;
            int i3 = this.found + 1;
            this.found = i3;
            this.expected++;
            if (i3 >= 30) {
                this.successPending = true;
            }
            setCorrectBackground(this.numberButtons[i]);
            updateProgress();
            this.handler.postDelayed(new Runnable() {
                @Override
                public final void run() {
                    SafetyNumbersView.onNumberClicked$lambda$0(SafetyNumbersView.this, i2, i);
                }
            }, 300L);
        }
    }

    static final void onNumberClicked$lambda$0(SafetyNumbersView safetyNumbersView, int i, int i2) {
        if (safetyNumbersView.feedbackToken != i || safetyNumbersView.finished) {
            return;
        }
        safetyNumbersView.clearButtonBackgrounds();
        if (safetyNumbersView.successPending) {
            safetyNumbersView.finish(true);
        } else {
            safetyNumbersView.startShuffleAnimation(i2, i);
        }
    }

    private final void startShuffleAnimation(final int i, final int i2) {
        if (i2 != this.feedbackToken || this.finished) {
            return;
        }
        int[] shuffledValuesKeeping = shuffledValuesKeeping(i);
        this.pendingShuffleValues = shuffledValuesKeeping;
        ArraysKt.copyInto$default(shuffledValuesKeeping, this.values, 0, 0, 0, 14, (Object) null);
        TextView[] textViewArr = this.numberButtons;
        int length = textViewArr.length;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i4 < length) {
            TextView textView = textViewArr[i4];
            textView.setText(String.valueOf(this.values[i5]));
            textView.setContentDescription(getContext().getString(R.string.safety_numbers_number_description, Integer.valueOf(this.values[i5])));
            i4++;
            i5++;
        }
        clearButtonBackgrounds();
        TextView[] textViewArr2 = this.numberButtons;
        int length2 = textViewArr2.length;
        int i6 = 0;
        while (i3 < length2) {
            TextView textView2 = textViewArr2[i3];
            int i7 = i6 + 1;
            if (i6 != i) {
                textView2.setAlpha(0.35f);
            }
            i3++;
            i6 = i7;
        }
        ValueAnimator valueAnimator = this.shuffleAnimator;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
        }
        ValueAnimator valueAnimator2 = this.shuffleAnimator;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(200L);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                SafetyNumbersView.startShuffleAnimation$lambda$2$0(i2, this, i, valueAnimator3);
            }
        });
        ofFloat.addListener(new AnimatorListenerAdapter() {
            @Override
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onAnimationEnd(android.animation.Animator r8) {
                /*
                    r7 = this;
                    java.lang.String r0 = "animation"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                    int r8 = r1
                    com.arizonagames.feature.minigames.safetynumbers.SafetyNumbersView r0 = r2
                    int r0 = com.arizonagames.feature.minigames.safetynumbers.SafetyNumbersView.access$getFeedbackToken$p(r0)
                    if (r8 != r0) goto L4c
                    com.arizonagames.feature.minigames.safetynumbers.SafetyNumbersView r8 = r2
                    boolean r8 = com.arizonagames.feature.minigames.safetynumbers.SafetyNumbersView.access$getFinished$p(r8)
                    if (r8 == 0) goto L18
                    goto L4c
                L18:
                    com.arizonagames.feature.minigames.safetynumbers.SafetyNumbersView r8 = r2
                    int[] r0 = com.arizonagames.feature.minigames.safetynumbers.SafetyNumbersView.access$getPendingShuffleValues$p(r8)
                    if (r0 != 0) goto L21
                    goto L4c
                L21:
                    com.arizonagames.feature.minigames.safetynumbers.SafetyNumbersView r8 = r2
                    int[] r1 = com.arizonagames.feature.minigames.safetynumbers.SafetyNumbersView.access$getValues$p(r8)
                    r5 = 14
                    r6 = 0
                    r2 = 0
                    r3 = 0
                    r4 = 0
                    kotlin.collections.ArraysKt.copyInto$default(r0, r1, r2, r3, r4, r5, r6)
                    com.arizonagames.feature.minigames.safetynumbers.SafetyNumbersView r8 = r2
                    r0 = 0
                    com.arizonagames.feature.minigames.safetynumbers.SafetyNumbersView.access$setPendingShuffleValues$p(r8, r0)
                    com.arizonagames.feature.minigames.safetynumbers.SafetyNumbersView r8 = r2
                    r1 = -1
                    com.arizonagames.feature.minigames.safetynumbers.SafetyNumbersView.access$setPendingShuffleIndex$p(r8, r1)
                    com.arizonagames.feature.minigames.safetynumbers.SafetyNumbersView r8 = r2
                    com.arizonagames.feature.minigames.safetynumbers.SafetyNumbersView.access$setShuffleAnimator$p(r8, r0)
                    com.arizonagames.feature.minigames.safetynumbers.SafetyNumbersView r8 = r2
                    r0 = 0
                    com.arizonagames.feature.minigames.safetynumbers.SafetyNumbersView.access$setFeedbackInProgress$p(r8, r0)
                    com.arizonagames.feature.minigames.safetynumbers.SafetyNumbersView r7 = r2
                    com.arizonagames.feature.minigames.safetynumbers.SafetyNumbersView.access$updateButtons(r7)
                L4c:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.arizonagames.feature.minigames.safetynumbers.SafetyNumbersView$startShuffleAnimation$3$2.onAnimationEnd(android.animation.Animator):void");
            }
        });
        ofFloat.start();
        this.shuffleAnimator = ofFloat;
    }

    public static final void startShuffleAnimation$lambda$2$0(int i, SafetyNumbersView safetyNumbersView, int i2, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        if (i != safetyNumbersView.feedbackToken || safetyNumbersView.finished) {
            return;
        }
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float floatValue = ((Float) animatedValue).floatValue();
        TextView[] textViewArr = safetyNumbersView.numberButtons;
        int length = textViewArr.length;
        int i3 = 0;
        int i4 = 0;
        while (i3 < length) {
            TextView textView = textViewArr[i3];
            int i5 = i4 + 1;
            if (i4 != i2) {
                textView.setAlpha((0.65f * floatValue) + 0.35f);
            }
            i3++;
            i4 = i5;
        }
    }

    private final void flashWrong(final int i) {
        int i2 = this.wrongFlashIndex;
        if (i2 >= 0) {
            TextView[] textViewArr = this.numberButtons;
            if (i2 < textViewArr.length && i2 != i) {
                setNormalBackground(textViewArr[i2]);
                this.numberButtons[i2].setTextColor(-1);
            }
        }
        final int i3 = this.flashToken + 1;
        this.flashToken = i3;
        this.wrongFlashIndex = i;
        final TextView textView = this.numberButtons[i];
        Bitmap buttonLeftBitmap = this.buttonLeftBitmap;
        Intrinsics.checkNotNullExpressionValue(buttonLeftBitmap, "buttonLeftBitmap");
        Bitmap buttonCenterBitmap = this.buttonCenterBitmap;
        Intrinsics.checkNotNullExpressionValue(buttonCenterBitmap, "buttonCenterBitmap");
        Bitmap buttonRightBitmap = this.buttonRightBitmap;
        Intrinsics.checkNotNullExpressionValue(buttonRightBitmap, "buttonRightBitmap");
        textView.setBackground(new LayerDrawable(new Drawable[]{new SafetyNumbersButtonDrawable(buttonLeftBitmap, buttonCenterBitmap, buttonRightBitmap), wrongBackground()}));
        textView.setTextColor(Color.rgb(255, (int) WebSocketProtocol.PAYLOAD_SHORT, (int) TsExtractor.TS_STREAM_TYPE_DTS));
        this.handler.postDelayed(new Runnable() {
            @Override
            public final void run() {
                SafetyNumbersView.flashWrong$lambda$0(SafetyNumbersView.this, i3, textView, i);
            }
        }, 400L);
    }

    static final void flashWrong$lambda$0(SafetyNumbersView safetyNumbersView, int i, TextView textView, int i2) {
        if (safetyNumbersView.flashToken != i || safetyNumbersView.finished) {
            return;
        }
        safetyNumbersView.setNormalBackground(textView);
        textView.setTextColor(-1);
        if (safetyNumbersView.wrongFlashIndex == i2) {
            safetyNumbersView.wrongFlashIndex = -1;
        }
    }

    private final void clearWrongFlash() {
        this.flashToken++;
        int i = this.wrongFlashIndex;
        if (i >= 0) {
            TextView[] textViewArr = this.numberButtons;
            if (i < textViewArr.length) {
                setNormalBackground(textViewArr[i]);
                this.numberButtons[i].setTextColor(-1);
            }
        }
        this.wrongFlashIndex = -1;
    }

    private final void finishFeedbackImmediately() {
        this.flashToken++;
        this.wrongFlashIndex = -1;
        if (!this.feedbackInProgress) {
            cancelShuffleAnimation();
            clearButtonBackgrounds();
            return;
        }
        this.feedbackToken++;
        cancelShuffleAnimation();
        this.feedbackInProgress = false;
        clearButtonBackgrounds();
        if (this.successPending) {
            finish(true);
            return;
        }
        int[] iArr = this.pendingShuffleValues;
        if (iArr == null) {
            iArr = shuffledValuesKeeping(this.pendingShuffleIndex);
        }
        ArraysKt.copyInto$default(iArr, this.values, 0, 0, 0, 14, (Object) null);
        this.pendingShuffleValues = null;
        this.pendingShuffleIndex = -1;
        updateButtons();
    }

    private final void cancelShuffleAnimation() {
        ValueAnimator valueAnimator = this.shuffleAnimator;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
        }
        ValueAnimator valueAnimator2 = this.shuffleAnimator;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        this.shuffleAnimator = null;
        for (TextView textView : this.numberButtons) {
            textView.setAlpha(1.0f);
        }
    }

    private final void finish(boolean z) {
        if (this.finishPublished) {
            return;
        }
        boolean z2 = z && !this.paused && isAttachedToWindow() && !this.hidden && getVisibility() == 0 && getWindowVisibility() == 0 && isActuallyVisible();
        this.finishPublished = true;
        this.finished = true;
        this.paused = true;
        stopTimer();
        this.feedbackToken++;
        this.flashToken++;
        cancelShuffleAnimation();
        this.wrongFlashIndex = -1;
        this.feedbackInProgress = false;
        this.successPending = false;
        this.pendingShuffleIndex = -1;
        this.pendingShuffleValues = null;
        clearButtonBackgrounds();
        if (z2) {
            sound().playGameComplete();
        }
        requestLayout();
        this.pendingResult = Boolean.valueOf(z);
        deliverPendingResultIfVisible();
    }

    private final void deliverPendingResultIfVisible() {
        Function1<Boolean, Unit> onFinished;
        Boolean bool = this.pendingResult;
        if (bool != null) {
            boolean booleanValue = bool.booleanValue();
            if (!this.resultDelivered && isAttachedToWindow() && !this.hidden && getVisibility() == 0 && getWindowVisibility() == 0 && isActuallyVisible() && (onFinished = getOnFinished()) != null) {
                this.resultDelivered = true;
                this.pendingResult = null;
                onFinished.invoke(Boolean.valueOf(booleanValue));
            }
        }
    }

    private final void updateUi() {
        updateProgress();
        updateButtons();
    }

    private final void updateProgress() {
        this.expectedView.setVisibility(this.found >= 30 ? 4 : 0);
        if (this.found < 30) {
            setCounterText(this.expectedView, R.string.safety_numbers_expected, this.expected, true);
        }
        setCounterText(this.progressView, R.string.safety_numbers_found, this.found, true);
        if (this.attemptStarted) {
            this.timerView.setContentDescription(getContext().getString(R.string.safety_numbers_timer, timerText()));
        } else {
            updateTimer(180000L);
        }
    }

    private final void setCounterText(TextView textView, int i, int i2, boolean z) {
        int i3;
        int length;
        String string = getContext().getString(i, Integer.valueOf(i2));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (!z) {
            textView.setText(string);
            return;
        }
        String str = string;
        int length2 = str.length();
        int i4 = 0;
        int i5 = 0;
        while (true) {
            i3 = -1;
            if (i5 >= length2) {
                i5 = -1;
                break;
            } else if (Character.isDigit(str.charAt(i5))) {
                break;
            } else {
                i5++;
            }
        }
        if (i5 < 0) {
            textView.setText(str);
            return;
        }
        String substring = string.substring(i5);
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        String str2 = substring;
        int length3 = str2.length();
        while (true) {
            if (i4 >= length3) {
                break;
            } else if (!Character.isDigit(str2.charAt(i4))) {
                i3 = i4;
                break;
            } else {
                i4++;
            }
        }
        if (i == R.string.safety_numbers_found) {
            length = string.length();
        } else {
            length = i3 < 0 ? string.length() : i5 + i3;
        }
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new ForegroundColorSpan(this.config.getAppearance().getAccentColor()), i5, length, 33);
        textView.setText(spannableString);
    }

    public final void updateButtons() {
        TextView[] textViewArr = this.numberButtons;
        int length = textViewArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            TextView textView = textViewArr[i];
            textView.setAlpha(1.0f);
            textView.setText(String.valueOf(this.values[i2]));
            textView.setTextSize(0, this.numberTextSizePx);
            textView.setContentDescription(getContext().getString(R.string.safety_numbers_number_description, Integer.valueOf(this.values[i2])));
            setNormalBackground(textView);
            textView.setTextColor(-1);
            i++;
            i2++;
        }
    }

    private final void updateTimer(long j) {
        int accentColor;
        int i = j <= 0 ? 0 : (int) ((999 + j) / 1000);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format(Locale.getDefault(), "%d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i / 60), Integer.valueOf(i % 60)}, 2));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        this.timerView.setText(format);
        TextView textView = this.timerView;
        if (j < 30000) {
            accentColor = Color.rgb(255, 92, 105);
        } else {
            accentColor = this.config.getAppearance().getAccentColor();
        }
        textView.setTextColor(accentColor);
        this.timerView.setContentDescription(getContext().getString(R.string.safety_numbers_timer, format));
    }

    private final String timerText() {
        long j = this.deadlineElapsed;
        long elapsedRealtime = j == 0 ? 180000L : j - SystemClock.elapsedRealtime();
        int i = elapsedRealtime <= 0 ? 0 : (int) ((elapsedRealtime + 999) / 1000);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format(Locale.getDefault(), "%d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i / 60), Integer.valueOf(i % 60)}, 2));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    private final void clearButtonBackgrounds() {
        TextView[] textViewArr;
        for (TextView textView : this.numberButtons) {
            setNormalBackground(textView);
            textView.setTextColor(-1);
        }
    }

    private final void shuffleValues() {
        int i = 0;
        for (Object obj : CollectionsKt.shuffled(new IntRange(1, 30))) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            this.values[i] = ((Number) obj).intValue();
            i = i2;
        }
    }

    private final int[] shuffledValuesKeeping(int i) {
        if (i >= 0) {
            int[] iArr = this.values;
            if (i < iArr.length) {
                int[] copyOf = Arrays.copyOf(iArr, iArr.length);
                Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(...)");
                ArrayList arrayList = new ArrayList();
                for (Integer num : ArraysKt.getIndices(this.values)) {
                    if (num.intValue() != i) {
                        arrayList.add(num);
                    }
                }
                ArrayList<Number> arrayList2 = arrayList;
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
                for (Number number : arrayList2) {
                    arrayList3.add(Integer.valueOf(this.values[number.intValue()]));
                }
                List shuffled = CollectionsKt.shuffled(arrayList3);
                int i2 = 0;
                for (Object obj : arrayList2) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    copyOf[((Number) obj).intValue()] = ((Number) shuffled.get(i2)).intValue();
                    i2 = i3;
                }
                return copyOf;
            }
        }
        int[] iArr2 = this.values;
        int[] copyOf2 = Arrays.copyOf(iArr2, iArr2.length);
        Intrinsics.checkNotNullExpressionValue(copyOf2, "copyOf(...)");
        return copyOf2;
    }

    private final void setNormalBackground(TextView textView) {
        Bitmap buttonLeftBitmap = this.buttonLeftBitmap;
        Intrinsics.checkNotNullExpressionValue(buttonLeftBitmap, "buttonLeftBitmap");
        Bitmap buttonCenterBitmap = this.buttonCenterBitmap;
        Intrinsics.checkNotNullExpressionValue(buttonCenterBitmap, "buttonCenterBitmap");
        Bitmap buttonRightBitmap = this.buttonRightBitmap;
        Intrinsics.checkNotNullExpressionValue(buttonRightBitmap, "buttonRightBitmap");
        textView.setBackground(new SafetyNumbersButtonDrawable(buttonLeftBitmap, buttonCenterBitmap, buttonRightBitmap));
    }

    private final void setCorrectBackground(TextView textView) {
        Bitmap buttonLeftBitmap = this.buttonLeftBitmap;
        Intrinsics.checkNotNullExpressionValue(buttonLeftBitmap, "buttonLeftBitmap");
        Bitmap buttonCenterBitmap = this.buttonCenterBitmap;
        Intrinsics.checkNotNullExpressionValue(buttonCenterBitmap, "buttonCenterBitmap");
        Bitmap buttonRightBitmap = this.buttonRightBitmap;
        Intrinsics.checkNotNullExpressionValue(buttonRightBitmap, "buttonRightBitmap");
        SafetyNumbersButtonDrawable safetyNumbersButtonDrawable = new SafetyNumbersButtonDrawable(buttonLeftBitmap, buttonCenterBitmap, buttonRightBitmap);
        Drawable mutate = DrawableCompat.wrap(getResources().getDrawable(this.config.getAssets().getCorrectStateRes(), getContext().getTheme()).mutate()).mutate();
        DrawableCompat.setTint(mutate, this.config.getAppearance().getAccentColor());
        Intrinsics.checkNotNullExpressionValue(mutate, "also(...)");
        textView.setBackground(new LayerDrawable(new Drawable[]{safetyNumbersButtonDrawable, mutate}));
        textView.setTextColor(this.config.getAppearance().getAccentColor());
    }

    private final GradientDrawable wrongBackground() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.argb(92, 255, 40, 64));
        gradientDrawable.setStroke(Math.max(4, (int) (this.designScale * 8.0f)), Color.rgb(255, 68, 86));
        gradientDrawable.setCornerRadius(this.designScale * 12.0f);
        return gradientDrawable;
    }

    private final void ensureGeometry(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            return;
        }
        float f = getResources().getConfiguration().fontScale;
        if (!this.geometryDirty && this.geometryWidth == i && this.geometryHeight == i2 && this.geometryFontScale == f) {
            return;
        }
        this.geometryWidth = i;
        this.geometryHeight = i2;
        this.geometryFontScale = f;
        this.geometryDirty = false;
        updateGeometry(i, i2);
    }

    private final void updateGeometry(int i, int i2) {
        TextView[] textViewArr;
        if (i <= 0 || i2 <= 0) {
            return;
        }
        float max = Math.max(1, (i - this.insetLeft) - this.insetRight);
        float max2 = Math.max(1, (i2 - this.insetTop) - this.insetBottom);
        float min = Math.min(max / 1920.0f, max2 / 1080.0f);
        this.designScale = min;
        this.originX = this.insetLeft;
        this.originY = this.insetTop;
        float f = min * getResources().getConfiguration().fontScale;
        float titleTextSizePx = titleTextSizePx();
        this.titleView.setTextSize(0, titleTextSizePx);
        this.titleView.setLineSpacing(0.0f, 1.0f);
        CharSequence text = this.titleView.getText();
        String obj = text != null ? text.toString() : null;
        if (obj == null) {
            obj = "";
        }
        float f2 = max / this.designScale;
        float measureText = (this.titleView.getPaint().measureText(obj) / this.designScale) + 16.0f;
        float f3 = measureText + 100.0f + 40.0f;
        float f4 = f3 + 44.0f;
        float max3 = Math.max(1.0f, Math.min(700.0f, ((f2 - 397.0f) - f4) - 20.0f));
        this.titleView.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, (int) (this.designScale * measureText)), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        float f5 = f * 20.0f;
        this.instructionView.setTextSize(0, Math.max(15.0f, f5));
        this.instructionView.setPadding(0, 0, 0, 0);
        TextView textView = this.instructionView;
        float max4 = Math.max(15.0f, 26.0f * f);
        float max5 = Math.max(12.0f, this.designScale * 13.0f);
        float f6 = this.designScale;
        fitWrappedTextSize(textView, max4, max5, max3 * f6, f6 * 126.0f, 32.0f, 3);
        TextView textView2 = this.timerLabelView;
        String string = getContext().getString(R.string.safety_numbers_timer_label);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        float max6 = Math.max(13.0f, f5);
        float max7 = Math.max(10.0f, this.designScale * 12.0f);
        float f7 = this.designScale;
        fitSingleLineTextSize(textView2, string, max6, max7, f7 * 202.0f, f7 * 24.0f);
        fitSingleLineTextSize(this.timerView, "3:00", Math.max(34.0f, f * 68.0f), Math.max(18.0f, this.designScale * 20.0f), this.designScale * 202.0f, Float.MAX_VALUE);
        TextView textView3 = this.expectedView;
        String string2 = getContext().getString(R.string.safety_numbers_expected, 30);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        float f8 = f * 30.0f;
        fitSingleLineTextSize(textView3, string2, Math.max(18.0f, f8), Math.max(12.0f, this.designScale * 14.0f), this.designScale * 430.0f, Float.MAX_VALUE);
        TextView textView4 = this.progressView;
        String string3 = getContext().getString(R.string.safety_numbers_found, 30);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        fitSingleLineTextSize(textView4, string3, Math.max(18.0f, f8), Math.max(12.0f, this.designScale * 14.0f), 380.0f * this.designScale, Float.MAX_VALUE);
        TextView textView5 = this.controlHintView;
        float max8 = Math.max(12.0f, f * 16.0f);
        float max9 = Math.max(10.0f, this.designScale * 12.0f);
        float f9 = this.designScale;
        fitWrappedTextSize(textView5, max8, max9, 276.0f * f9, f9 * 42.0f, 20.0f, 2);
        this.closeView.updateGeometry(this.designScale);
        for (TextView textView6 : this.numberButtons) {
            float f10 = this.designScale;
            textView6.setPadding((int) (f10 * 12.0f), (int) (f10 * 10.0f), (int) (f10 * 12.0f), (int) (f10 * 10.0f));
        }
        float max10 = Math.max(1.0f, max - (this.designScale * 120.0f));
        float max11 = Math.max(1.0f, max2 - (this.designScale * 278.0f));
        float max12 = Math.max(1.0f, (max10 / 6.0f) - (this.designScale * 20.0f));
        float max13 = Math.max(1.0f, (max11 / 5.0f) - (this.designScale * 16.0f));
        if (this.config.getAssets().getSquareButtons()) {
            max12 = Math.min(max12, max13);
        }
        float f11 = max12;
        this.numberTextSizePx = fitSingleLineTextSize((TextView) ArraysKt.first(this.numberButtons), "88", Math.max(24.0f, f * 64.0f), Math.max(14.0f, this.designScale * 18.0f), Math.max(1.0f, f11 - (this.designScale * 24.0f)), Math.max(1.0f, max13 - (this.designScale * 20.0f)));
        for (TextView textView7 : this.numberButtons) {
            textView7.setTextSize(0, this.numberTextSizePx);
        }
        float actualTextSlotHeight = actualTextSlotHeight(this.titleView, titleTextSizePx / this.designScale, 1);
        place$default(this, this.titleView, 100.0f, ((62.0f - actualTextSlotHeight) / 2.0f) + 66.0f, measureText, actualTextSlotHeight, null, 32, null);
        place$default(this, this.infoView, f3, 82.0f, 28.0f, 28.0f, null, 32, null);
        place$default(this, this.instructionView, f4, 64.0f, max3, Math.max(64.0f, Math.min(126.0f, (this.instructionView.getMeasuredHeight() / this.designScale) + 2.0f)), null, 32, null);
        placeChromeRight(this.timerLabelView, 1523.0f, 59.0f, 202.0f, 24.0f);
        float actualTextSlotHeight2 = actualTextSlotHeight(this.timerView, 68.0f, 1);
        placeChromeRight(this.timerView, 1523.0f, ((68.0f - actualTextSlotHeight2) / 2.0f) + 87.0f, 202.0f, actualTextSlotHeight2);
        placeChromeRight(this.closeView, 1759.0f, 36.0f, 120.0f, 120.0f);
        float counterSlotWidth = counterSlotWidth(this.expectedView, R.string.safety_numbers_expected, 278.0f);
        float counterSlotWidth2 = counterSlotWidth(this.progressView, R.string.safety_numbers_found, 249.0f);
        float f12 = this.designScale;
        float f13 = (max2 / f12) - 66.0f;
        float actualTextSlotHeight3 = actualTextSlotHeight(this.expectedView, 30.0f, 1);
        float actualTextSlotHeight4 = actualTextSlotHeight(this.progressView, 30.0f, 1);
        float f14 = ((max / f12) / 2.0f) - (((counterSlotWidth + 60.0f) + counterSlotWidth2) / 2.0f);
        place$default(this, this.expectedView, f14, f13 + ((38.0f - actualTextSlotHeight3) / 2.0f), counterSlotWidth, actualTextSlotHeight3, null, 32, null);
        place$default(this, this.progressView, f14 + counterSlotWidth + 60.0f, f13 + ((38.0f - actualTextSlotHeight4) / 2.0f), counterSlotWidth2, actualTextSlotHeight4, null, 32, null);
        float f15 = this.designScale;
        float f16 = (max10 / f15) / 6.0f;
        float f17 = (max11 / f15) / 5.0f;
        float max14 = Math.max(1.0f, f17 - 16.0f);
        float f18 = f11 / this.designScale;
        if (this.config.getAssets().getSquareButtons()) {
            f16 = f18 + 20.0f;
        }
        float f19 = this.config.getAssets().getSquareButtons() ? (f2 - ((6.0f * f16) - 20.0f)) / 2.0f : 70.0f;
        TextView[] textViewArr2 = this.numberButtons;
        int i3 = 0;
        int i4 = 0;
        for (int length = textViewArr2.length; i3 < length; length = length) {
            place$default(this, textViewArr2[i3], ((i4 % 6) * f16) + f19, ((i4 / 6) * f17) + 198.0f, f18, max14, null, 32, null);
            i3++;
            i4++;
        }
        if (this.config.getAssets().getBoardRes() != null) {
            layoutBoardVariant(f2, max2 / this.designScale, titleTextSizePx, f);
        }
    }

    private final void layoutBoardVariant(float f, float f2, float f3, float f4) {
        TextView textView;
        float f5 = f2 - 80.0f;
        float f6 = f5 * BOARD_ASPECT;
        float f7 = (f - f6) / 2.0f;
        place$default(this, this.boardView, f7, 40.0f, f6, f5, null, 32, null);
        float f8 = f7 + (0.076f * f6);
        float f9 = f7 + (f6 * 0.926f);
        float f10 = (f8 + f9) / 2.0f;
        float counterSlotWidth = counterSlotWidth(this.expectedView, R.string.safety_numbers_expected, 278.0f);
        float counterSlotWidth2 = counterSlotWidth(this.progressView, R.string.safety_numbers_found, 249.0f);
        float actualTextSlotHeight = actualTextSlotHeight(this.expectedView, 30.0f, 1);
        float actualTextSlotHeight2 = actualTextSlotHeight(this.progressView, 30.0f, 1);
        float f11 = (0.065f * f5) + 40.0f + 18.0f;
        float f12 = f11 + actualTextSlotHeight + 6.0f;
        place$default(this, this.expectedView, f10 - (counterSlotWidth / 2.0f), f11, counterSlotWidth, actualTextSlotHeight, null, 32, null);
        place$default(this, this.progressView, f10 - (counterSlotWidth2 / 2.0f), f12, counterSlotWidth2, actualTextSlotHeight2, null, 32, null);
        float f13 = f12 + actualTextSlotHeight2 + 20.0f;
        float f14 = (((f5 * 0.90999997f) + 40.0f) - 24.0f) - f13;
        float max = Math.max(1.0f, Math.min((f14 - 56.0f) / 5.0f, (((f9 - f8) - 48.0f) - 70.0f) / 6.0f));
        float f15 = f10 - (((6.0f * max) + 70.0f) / 2.0f);
        float f16 = f13 + ((f14 - ((5.0f * max) + 56.0f)) / 2.0f);
        float f17 = 14.0f;
        this.numberTextSizePx = fitSingleLineTextSize((TextView) ArraysKt.first(this.numberButtons), "88", Math.max(24.0f, f4 * 64.0f), Math.max(14.0f, this.designScale * 18.0f), Math.max(1.0f, (max - 24.0f) * this.designScale), Math.max(1.0f, (max - 20.0f) * this.designScale));
        TextView[] textViewArr = this.numberButtons;
        int length = textViewArr.length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            TextView textView2 = textViewArr[i2];
            textView2.setTextSize(i, this.numberTextSizePx);
            float f18 = max + f17;
            int i4 = i2;
            float f19 = max;
            place$default(this, textView2, ((i3 % 6) * f18) + f15, f16 + ((i3 / 6) * f18), f19, f19, null, 32, null);
            max = f19;
            i = i;
            i3++;
            length = length;
            f17 = 14.0f;
            i2 = i4 + 1;
            textViewArr = textViewArr;
        }
        int i5 = i;
        float max2 = Math.max(1.0f, (f7 - 60.0f) - 30.0f);
        this.titleView.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, (int) (this.designScale * max2)), 1073741824), View.MeasureSpec.makeMeasureSpec(i5, i5));
        float max3 = Math.max(actualTextSlotHeight(this.titleView, f3 / this.designScale, 1), this.titleView.getMeasuredHeight() / this.designScale);
        place$default(this, this.titleView, 60.0f, 60.0f, max2, max3, null, 32, null);
        float f20 = max3 + 60.0f + 30.0f;
        float max4 = Math.max(1.0f, max2 - 44.0f);
        TextView textView3 = this.instructionView;
        float max5 = Math.max(15.0f, f4 * 24.0f);
        float max6 = Math.max(12.0f, this.designScale * 13.0f);
        float f21 = this.designScale;
        fitWrappedTextSize(textView3, max5, max6, max4 * f21, f21 * 220.0f, 30.0f, 6);
        place$default(this, this.infoView, 60.0f, f20 + 4.0f, 28.0f, 28.0f, null, 32, null);
        place$default(this, this.instructionView, 104.0f, f20, max4, Math.max(64.0f, Math.min(220.0f, (textView.getMeasuredHeight() / this.designScale) + 2.0f)), null, 32, null);
        float actualTextSlotHeight3 = actualTextSlotHeight(this.timerView, 68.0f, 1);
        float f22 = (f2 - 60.0f) - actualTextSlotHeight3;
        place$default(this, this.timerLabelView, 60.0f, f22 - 28.0f, 202.0f, 24.0f, null, 32, null);
        place$default(this, this.timerView, 60.0f, f22, 202.0f, actualTextSlotHeight3, null, 32, null);
    }

    private final void layoutControlHint() {
        ViewGroup.LayoutParams layoutParams = this.controlHintIcon.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams == null) {
            marginLayoutParams = new ViewGroup.MarginLayoutParams(1, 1);
        }
        marginLayoutParams.width = Math.max(1, (int) (this.designScale * 40.0f));
        marginLayoutParams.height = Math.max(1, (int) (this.designScale * 40.0f));
        marginLayoutParams.leftMargin = (int) (this.designScale * 8.0f);
        marginLayoutParams.topMargin = (int) (this.designScale * 10.0f);
        marginLayoutParams.rightMargin = 0;
        marginLayoutParams.bottomMargin = 0;
        this.controlHintIcon.setLayoutParams(marginLayoutParams);
        ViewGroup.LayoutParams layoutParams2 = this.controlHintView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
        if (marginLayoutParams2 == null) {
            marginLayoutParams2 = new ViewGroup.MarginLayoutParams(1, 1);
        }
        marginLayoutParams2.width = Math.max(1, (int) (this.designScale * 276.0f));
        marginLayoutParams2.height = Math.max(1, (int) (this.designScale * 44.0f));
        marginLayoutParams2.leftMargin = (int) (this.designScale * 48.0f);
        marginLayoutParams2.topMargin = (int) (this.designScale * 8.0f);
        marginLayoutParams2.rightMargin = (int) (this.designScale * 8.0f);
        marginLayoutParams2.bottomMargin = 0;
        this.controlHintView.setLayoutParams(marginLayoutParams2);
    }

    static void place$default(SafetyNumbersView safetyNumbersView, View view, float f, float f2, float f3, float f4, ViewGroup viewGroup, int i, Object obj) {
        if ((i & 32) != 0) {
            viewGroup = null;
        }
        safetyNumbersView.place(view, f, f2, f3, f4, viewGroup);
    }

    private final void place(View view, float f, float f2, float f3, float f4, ViewGroup viewGroup) {
        placeAt(view, viewGroup == null ? (int) (this.originX + (f * this.designScale)) : (int) (f * this.designScale), viewGroup == null ? (int) (this.originY + (f2 * this.designScale)) : (int) (f2 * this.designScale), Math.max(1, (int) (f3 * this.designScale)), Math.max(1, (int) (f4 * this.designScale)));
    }

    private final void placeChromeRight(View view, float f, float f2, float f3, float f4) {
        float max = this.insetLeft + Math.max(1.0f, (this.geometryWidth - this.insetLeft) - this.insetRight);
        float f5 = 1920.0f - f;
        float f6 = this.designScale;
        placeAt(view, (int) (max - (f5 * f6)), (int) (this.insetTop + (f2 * f6)), Math.max(1, (int) (f3 * f6)), Math.max(1, (int) (f4 * this.designScale)));
    }

    private final void placeAt(View view, int i, int i2, int i3, int i4) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (layoutParams2 != null && layoutParams2.width == i3 && layoutParams2.height == i4 && layoutParams2.leftMargin == i && layoutParams2.topMargin == i2) {
            return;
        }
        if (layoutParams2 == null) {
            layoutParams2 = new FrameLayout.LayoutParams(i3, i4);
        }
        layoutParams2.width = i3;
        layoutParams2.height = i4;
        layoutParams2.leftMargin = i;
        layoutParams2.topMargin = i2;
        layoutParams2.rightMargin = 0;
        layoutParams2.bottomMargin = 0;
        view.setLayoutParams(layoutParams2);
    }

    private final void configureTextMetrics(TextView textView, float f) {
        float f2 = f * this.designScale;
        Paint.FontMetrics fontMetrics = textView.getPaint().getFontMetrics();
        textView.setLineSpacing(Math.max(0.0f, f2 - (fontMetrics.descent - fontMetrics.ascent)), 1.0f);
    }

    private final float actualTextSlotHeight(TextView textView, float f, int i) {
        Layout layout;
        float f2 = f * this.designScale;
        Paint.FontMetrics fontMetrics = textView.getPaint().getFontMetrics();
        float f3 = fontMetrics.descent - fontMetrics.ascent;
        float f4 = 0.0f;
        int i2 = i - 1;
        float max = (f3 * i) + (Math.max(0.0f, f2 - f3) * Math.max(0, i2));
        if (i > 1 && (layout = textView.getLayout()) != null) {
            if (layout.getLineCount() < i) {
                layout = null;
            }
            if (layout != null) {
                f4 = layout.getLineBottom(i2);
            }
        }
        return Math.max(max, f4) / this.designScale;
    }

    private final float instructionSlotHeight() {
        this.instructionView.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, (int) (this.designScale * 390.0f)), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        return Math.max(126.0f, (this.instructionView.getMeasuredHeight() / this.designScale) + 2.0f);
    }

    private final float fitSingleLineTextSize(TextView textView, String str, float f, float f2, float f3, float f4) {
        float max = Math.max(1.0f, f2);
        float max2 = Math.max(max, f);
        for (int i = 0; i < 14; i++) {
            float f5 = (max + max2) / 2.0f;
            textView.setTextSize(0, f5);
            Paint.FontMetrics fontMetrics = textView.getPaint().getFontMetrics();
            if (textView.getPaint().measureText(str) > f3 || fontMetrics.descent - fontMetrics.ascent > f4) {
                max2 = f5;
            } else {
                max = f5;
            }
        }
        textView.setTextSize(0, max);
        return max;
    }

    private final float fitWrappedTextSize(TextView textView, float f, float f2, float f3, float f4, float f5, Integer num) {
        float max = Math.max(1.0f, f2);
        float max2 = Math.max(max, f);
        float f6 = max;
        for (int i = 0; i < 14; i++) {
            float f7 = (f6 + max2) / 2.0f;
            if (fitWrappedTextSize$fits(textView, f5, this, f3, f4, num, f7)) {
                f6 = f7;
            } else {
                max2 = f7;
            }
        }
        fitWrappedTextSize$fits(textView, f5, this, f3, f4, num, f6);
        return f6;
    }

    private static final boolean fitWrappedTextSize$fits(TextView textView, float f, SafetyNumbersView safetyNumbersView, float f2, float f3, Integer num, float f4) {
        textView.setTextSize(0, f4);
        Paint.FontMetrics fontMetrics = textView.getPaint().getFontMetrics();
        textView.setLineSpacing(Math.max(0.0f, (f * safetyNumbersView.designScale) - (fontMetrics.descent - fontMetrics.ascent)), 1.0f);
        textView.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, (int) f2), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        Layout layout = textView.getLayout();
        return ((float) textView.getMeasuredHeight()) <= f3 && (num == null || (layout != null ? layout.getLineCount() : textView.getLineCount()) <= num.intValue());
    }

    private final float counterSlotWidth(TextView textView, int i, float f) {
        Iterator<Integer> it = new IntRange(1, 30).iterator();
        if (it.hasNext()) {
            IntIterator intIterator = (IntIterator) it;
            float measureText = textView.getPaint().measureText(getContext().getString(i, Integer.valueOf(intIterator.nextInt())));
            while (it.hasNext()) {
                measureText = Math.max(measureText, textView.getPaint().measureText(getContext().getString(i, Integer.valueOf(intIterator.nextInt()))));
            }
            return Math.max(f, (measureText / this.designScale) + 16.0f);
        }
        throw new NoSuchElementException();
    }

    private final TextView styledText(float f, int i, int i2) {
        TextView textView = new TextView(getContext());
        textView.setTextColor(i);
        textView.setIncludeFontPadding(false);
        textView.setTypeface(i2 == 1 ? this.headingTypeface : this.regularTypeface);
        textView.setTextSize(0, f);
        textView.setShadowLayer(3.0f, 0.0f, 2.0f, Color.argb(150, 0, 0, 0));
        return textView;
    }

    private final float titleTextSizePx() {
        return RangesKt.coerceAtLeast(getResources().getDimension(ru.mrlargha.commonui.R.dimen._12sdp) * getResources().getConfiguration().fontScale, 1.0f);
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

    private final GradientDrawable roundedBackground(int i, float f) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(f);
        return gradientDrawable;
    }

    private final FrameLayout.LayoutParams matchParentParams() {
        return new FrameLayout.LayoutParams(-1, -1);
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0012\u0010\u0011\u001a\u00020\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0010H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/arizonagames/feature/minigames/safetynumbers/SafetyNumbersView$SafetyNumbersButtonDrawable;", "Landroid/graphics/drawable/Drawable;", "leftBitmap", "Landroid/graphics/Bitmap;", "centerBitmap", "rightBitmap", "<init>", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)V", "paint", "Landroid/graphics/Paint;", "draw", "", "canvas", "Landroid/graphics/Canvas;", "setAlpha", "alpha", "", "setColorFilter", "colorFilter", "Landroid/graphics/ColorFilter;", "getOpacity", "safety-numbers"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class SafetyNumbersButtonDrawable extends Drawable {
        private final Bitmap centerBitmap;
        private final Bitmap leftBitmap;
        private final Paint paint;
        private final Bitmap rightBitmap;

        @Override
        public int getOpacity() {
            return -3;
        }

        public SafetyNumbersButtonDrawable(Bitmap leftBitmap, Bitmap centerBitmap, Bitmap rightBitmap) {
            Intrinsics.checkNotNullParameter(leftBitmap, "leftBitmap");
            Intrinsics.checkNotNullParameter(centerBitmap, "centerBitmap");
            Intrinsics.checkNotNullParameter(rightBitmap, "rightBitmap");
            this.leftBitmap = leftBitmap;
            this.centerBitmap = centerBitmap;
            this.rightBitmap = rightBitmap;
            Paint paint = new Paint(3);
            paint.setDither(true);
            this.paint = paint;
        }

        @Override
        public void draw(Canvas canvas) {
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            Rect bounds = getBounds();
            Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
            if (bounds.isEmpty()) {
                return;
            }
            float height = (bounds.height() * 40.0f) / 146.0f;
            float f = bounds.left + height;
            float f2 = bounds.right - height;
            float f3 = bounds.top;
            float f4 = bounds.bottom;
            canvas.drawBitmap(this.leftBitmap, (Rect) null, new RectF(bounds.left, f3, f, f4), this.paint);
            canvas.drawBitmap(this.centerBitmap, (Rect) null, new RectF(f, f3, f2, f4), this.paint);
            canvas.drawBitmap(this.rightBitmap, (Rect) null, new RectF(f2, f3, bounds.right, f4), this.paint);
        }

        @Override
        public void setAlpha(int i) {
            this.paint.setAlpha(i);
            invalidateSelf();
        }

        @Override
        public void setColorFilter(ColorFilter colorFilter) {
            this.paint.setColorFilter(colorFilter);
            invalidateSelf();
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/arizonagames/feature/minigames/safetynumbers/SafetyNumbersView$Companion;", "", "<init>", "()V", "DESIGN_WIDTH", "", "DESIGN_HEIGHT", "NUMBER_COUNT", "", "GRID_COLUMNS", "BOARD_GRID_MARGIN", "BOARD_VERTICAL_MARGIN", "BOARD_TILE_GAP", "BOARD_ASPECT", "GAME_DURATION_MS", "", "TIMER_INTERVAL_MS", "CORRECT_FLASH_MS", "SHUFFLE_DURATION_MS", "WRONG_FLASH_MS", "WRONG_TIME_PENALTY_MS", "TIMER_WARNING_MS", "safety-numbers"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

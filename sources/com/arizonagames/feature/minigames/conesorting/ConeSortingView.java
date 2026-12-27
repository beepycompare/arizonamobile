package com.arizonagames.feature.minigames.conesorting;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.Insets;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.DisplayCutout;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.runtime.ComposerKt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.content.res.ResourcesCompat;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.arizonagames.feature.minigames.conesorting.ConeSortingView;
import com.google.android.material.navigation.NavigationBarView;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import ru.mrlargha.commonui.minigames.Minigame;
import ru.mrlargha.commonui.utils.MinigameSoundPlayer;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
@Metadata(d1 = {"\u0000é\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0007\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u000b*\u0001:\u0018\u0000 Å\u00012\u00020\u00012\u00020\u0002:\nÁ\u0001Â\u0001Ã\u0001Ä\u0001Å\u0001B7\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u001a\u0002\b\r¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010e\u001a\u00020\u0015H\u0014J\b\u0010f\u001a\u00020\u0015H\u0014J\u0018\u0010g\u001a\u00020\u00152\u0006\u0010h\u001a\u00020\u000f2\u0006\u0010i\u001a\u00020IH\u0014J\u0010\u0010j\u001a\u00020\u00152\u0006\u0010i\u001a\u00020IH\u0014J\u0010\u0010k\u001a\u00020\u00142\u0006\u0010l\u001a\u00020mH\u0016J(\u0010n\u001a\u00020\u00152\u0006\u0010o\u001a\u00020I2\u0006\u0010p\u001a\u00020I2\u0006\u0010q\u001a\u00020I2\u0006\u0010r\u001a\u00020IH\u0014J\u0018\u0010s\u001a\u00020\u00152\u0006\u0010t\u001a\u00020I2\u0006\u0010u\u001a\u00020IH\u0014J0\u0010v\u001a\u00020\u00152\u0006\u0010w\u001a\u00020\u00142\u0006\u0010x\u001a\u00020I2\u0006\u0010y\u001a\u00020I2\u0006\u0010z\u001a\u00020I2\u0006\u0010{\u001a\u00020IH\u0014J\b\u0010|\u001a\u00020\u0015H\u0016J\b\u0010}\u001a\u00020\u0015H\u0016J\b\u0010~\u001a\u00020\u0015H\u0002J\b\u0010\u007f\u001a\u00020\u0015H\u0016J\u0012\u0010\u0080\u0001\u001a\u00020\u00152\u0007\u0010\u0081\u0001\u001a\u00020IH\u0002J#\u0010\u0082\u0001\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u000f2\u0007\u0010\u0083\u0001\u001a\u00020Z2\u0007\u0010\u0084\u0001\u001a\u00020ZH\u0002J\u001b\u0010\u0085\u0001\u001a\u00020\u00152\u0007\u0010\u0086\u0001\u001a\u00020I2\u0007\u0010\u0087\u0001\u001a\u00020IH\u0002J\u0012\u0010\u0088\u0001\u001a\u00020\u00152\u0007\u0010\u0089\u0001\u001a\u00020\u0014H\u0002J\u0012\u0010\u008a\u0001\u001a\u00020\u00152\u0007\u0010\u0081\u0001\u001a\u00020IH\u0002J\t\u0010\u008b\u0001\u001a\u00020\u0015H\u0002J\u0012\u0010\u008c\u0001\u001a\u00020\u00152\u0007\u0010\u008d\u0001\u001a\u00020\u0014H\u0002J\t\u0010\u008e\u0001\u001a\u00020\u0015H\u0002J\t\u0010\u008f\u0001\u001a\u00020\u0015H\u0002J\t\u0010\u0090\u0001\u001a\u00020\u0015H\u0002J\u0019\u0010\u0091\u0001\u001a\u00020\u00152\u0006\u0010o\u001a\u00020I2\u0006\u0010p\u001a\u00020IH\u0002J\u0019\u0010\u0092\u0001\u001a\u00020\u00152\u0006\u0010o\u001a\u00020I2\u0006\u0010p\u001a\u00020IH\u0002J\t\u0010\u0093\u0001\u001a\u00020\u0015H\u0002JA\u0010\u0094\u0001\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u000f2\u0007\u0010\u0095\u0001\u001a\u00020Z2\u0007\u0010\u0096\u0001\u001a\u00020Z2\u0006\u0010o\u001a\u00020Z2\u0006\u0010p\u001a\u00020Z2\f\b\u0002\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0098\u0001H\u0002J3\u0010\u0099\u0001\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u000f2\u0007\u0010\u0095\u0001\u001a\u00020Z2\u0007\u0010\u0096\u0001\u001a\u00020Z2\u0006\u0010o\u001a\u00020Z2\u0006\u0010p\u001a\u00020ZH\u0002J3\u0010\u009a\u0001\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u000f2\u0007\u0010\u0095\u0001\u001a\u00020Z2\u0007\u0010\u0096\u0001\u001a\u00020Z2\u0006\u0010o\u001a\u00020Z2\u0006\u0010p\u001a\u00020ZH\u0002J3\u0010\u009b\u0001\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u000f2\u0007\u0010\u0095\u0001\u001a\u00020Z2\u0007\u0010\u0096\u0001\u001a\u00020Z2\u0006\u0010o\u001a\u00020Z2\u0006\u0010p\u001a\u00020ZH\u0002J1\u0010\u009c\u0001\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010x\u001a\u00020Z2\u0006\u0010y\u001a\u00020Z2\u0006\u0010o\u001a\u00020Z2\u0006\u0010p\u001a\u00020ZH\u0002J\t\u0010\u009d\u0001\u001a\u00020ZH\u0002J\u001a\u0010\u009e\u0001\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u0002002\u0007\u0010\u009f\u0001\u001a\u00020ZH\u0002J#\u0010 \u0001\u001a\u00020Z2\u0006\u0010\u000e\u001a\u0002002\u0007\u0010\u009f\u0001\u001a\u00020Z2\u0007\u0010¡\u0001\u001a\u00020IH\u0002J?\u0010¢\u0001\u001a\u00020Z2\u0006\u0010\u000e\u001a\u0002002\b\u0010£\u0001\u001a\u00030¤\u00012\u0007\u0010¥\u0001\u001a\u00020Z2\u0007\u0010¦\u0001\u001a\u00020Z2\u0007\u0010§\u0001\u001a\u00020Z2\u0007\u0010¨\u0001\u001a\u00020ZH\u0002JO\u0010©\u0001\u001a\u00020Z2\u0006\u0010\u000e\u001a\u0002002\u0007\u0010¥\u0001\u001a\u00020Z2\u0007\u0010¦\u0001\u001a\u00020Z2\u0007\u0010§\u0001\u001a\u00020Z2\u0007\u0010¨\u0001\u001a\u00020Z2\u0007\u0010\u009f\u0001\u001a\u00020Z2\t\u0010ª\u0001\u001a\u0004\u0018\u00010IH\u0002¢\u0006\u0003\u0010«\u0001J$\u0010¬\u0001\u001a\u0002002\u0007\u0010\u00ad\u0001\u001a\u00020Z2\u0007\u0010®\u0001\u001a\u00020I2\u0007\u0010¯\u0001\u001a\u00020IH\u0002J\t\u0010°\u0001\u001a\u00020ZH\u0002J\t\u0010±\u0001\u001a\u00020\nH\u0002J\u001c\u0010²\u0001\u001a\u00030³\u00012\u0007\u0010®\u0001\u001a\u00020I2\u0007\u0010´\u0001\u001a\u00020ZH\u0002J\n\u0010µ\u0001\u001a\u00030¶\u0001H\u0002J\u0015\u0010·\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020G0F0FH\u0002J\u0015\u0010¸\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020G0F0FH\u0002J \u0010¹\u0001\u001a\u00020\u00142\u0015\u0010º\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020G0»\u00010»\u0001H\u0002J \u0010¼\u0001\u001a\u00020I2\u0015\u0010º\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020G0»\u00010»\u0001H\u0002J2\u0010½\u0001\u001a\u00020\u00142\u0007\u0010\u0086\u0001\u001a\u00020I2\u0007\u0010\u0087\u0001\u001a\u00020I2\u0015\u0010º\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020G0»\u00010»\u0001H\u0002J \u0010¾\u0001\u001a\u00020\u00142\u0015\u0010º\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020G0»\u00010»\u0001H\u0002J\t\u0010¾\u0001\u001a\u00020\u0014H\u0002J \u0010¿\u0001\u001a\u00020\u00142\u0015\u0010º\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020G0»\u00010»\u0001H\u0002J\u0012\u0010À\u0001\u001a\u00020I2\u0007\u0010®\u0001\u001a\u00020GH\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R@\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00132\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0013@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u001cX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010&\u001a\u00060'R\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R\u0015\u0010(\u001a\t\u0018\u00010)¢\u0006\u0002\b*X\u0082\u0004¢\u0006\u0002\n\u0000R\u0015\u0010+\u001a\t\u0018\u00010)¢\u0006\u0002\b*X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010,\u001a\b\u0012\u0004\u0012\u00020\u000f0-X\u0082\u0004¢\u0006\u0004\n\u0002\u0010.R\u0016\u0010/\u001a\b\u0012\u0004\u0012\u0002000-X\u0082\u0004¢\u0006\u0004\n\u0002\u00101R\u0016\u00102\u001a\b\u0012\u0004\u0012\u0002000-X\u0082\u0004¢\u0006\u0004\n\u0002\u00101R\u000e\u00103\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020%X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020%X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u00109\u001a\u00020:X\u0082\u0004¢\u0006\u0004\n\u0002\u0010;R\u000e\u0010<\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020@X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020%X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010C\u001a\u00060DR\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010E\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020G0F0FX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020IX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010J\u001a\u0004\u0018\u00010KX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010L\u001a\u0004\u0018\u00010MX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020IX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020IX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020IX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010T\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0004\n\u0002\u0010UR\u000e\u0010V\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010X\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020ZX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010[\u001a\u00020ZX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u00020ZX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u00020IX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010_\u001a\u00020IX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010`\u001a\u00020ZX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010a\u001a\u00020IX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010b\u001a\u00020IX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010c\u001a\u00020IX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010d\u001a\u00020IX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006Æ\u0001"}, d2 = {"Lcom/arizonagames/feature/minigames/conesorting/ConeSortingView;", "Landroid/widget/FrameLayout;", "Lru/mrlargha/commonui/minigames/Minigame;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "config", "Lcom/arizonagames/feature/minigames/conesorting/ConeSortingConfig;", "sharedSoundPlayer", "Lru/mrlargha/commonui/utils/MinigameSoundPlayer;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;Lcom/arizonagames/feature/minigames/conesorting/ConeSortingConfig;Lru/mrlargha/commonui/utils/MinigameSoundPlayer;)V", "Lkotlin/jvm/JvmOverloads;", "view", "Landroid/view/View;", "getView", "()Landroid/view/View;", "value", "Lkotlin/Function1;", "", "", "onFinished", "getOnFinished", "()Lkotlin/jvm/functions/Function1;", "setOnFinished", "(Lkotlin/jvm/functions/Function1;)V", "onCloseRequested", "Lkotlin/Function0;", "getOnCloseRequested", "()Lkotlin/jvm/functions/Function0;", "setOnCloseRequested", "(Lkotlin/jvm/functions/Function0;)V", "mainHandler", "Landroid/os/Handler;", "soundPlayer", "backgroundView", "Landroid/widget/ImageView;", "boardView", "Lcom/arizonagames/feature/minigames/conesorting/ConeSortingView$ConeBoardCanvas;", "headingTypeface", "Landroid/graphics/Typeface;", "Lorg/jspecify/annotations/Nullable;", "regularTypeface", "poleButtons", "", "[Landroid/view/View;", "poleStatusViews", "Landroid/widget/TextView;", "[Landroid/widget/TextView;", "poleCountViews", "titleView", "infoView", "instructionView", "progressIconView", "progressLabelView", "progressView", "progressSegmentsView", "com/arizonagames/feature/minigames/conesorting/ConeSortingView$progressSegmentsView$1", "Lcom/arizonagames/feature/minigames/conesorting/ConeSortingView$progressSegmentsView$1;", "selectedLabelView", "noMovesNoticeView", "completedTitleView", "controlHintCard", "Lru/mrlargha/commonui/utils/ui/CustomCardView;", "controlHintIcon", "controlHintView", "closeView", "Lcom/arizonagames/feature/minigames/conesorting/ConeSortingView$CloseControl;", "boardState", "", "Lcom/arizonagames/feature/minigames/conesorting/ConeSortingView$ConeColor;", "selectedPole", "", "moveAnimator", "Landroid/animation/ValueAnimator;", "pendingMove", "Lcom/arizonagames/feature/minigames/conesorting/ConeSortingView$PendingMove;", "inputBlocked", "animationToken", "flashToken", "noMovesNoticeToken", "finishPublished", "resultDelivered", "pendingResult", "Ljava/lang/Boolean;", "finished", "paused", "hidden", "originX", "", "originY", "designScale", "geometryDirty", "geometryWidth", "geometryHeight", "geometryFontScale", "insetLeft", "insetTop", "insetRight", "insetBottom", "onAttachedToWindow", "onDetachedFromWindow", "onVisibilityChanged", "changedView", "visibility", "onWindowVisibilityChanged", "dispatchKeyEvent", "event", "Landroid/view/KeyEvent;", "onSizeChanged", "width", "height", "oldWidth", "oldHeight", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "onLayout", "changed", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "restart", "pauseGame", "pauseForVisibility", "resumeGame", "onPoleClicked", FirebaseAnalytics.Param.INDEX, "updateGuideCursor", "localX", "localY", "startMove", "source", TypedValues.AttributesType.S_TARGET, "cancelMove", "commit", "flashPole", "regenerateIfStuck", "finish", "success", "deliverPendingResultIfVisible", "updateUi", "layoutSelectedLabel", "ensureGeometry", "updateGeometry", "layoutControlHint", "place", "x", "y", "parentOrigin", "Landroid/view/ViewGroup;", "placeChromeLeft", "placeChromeRight", "placeProgressChrome", "placeAt", "widthOfViewport", "configureTextMetrics", "lineHeight", "actualTextSlotHeight", "lineCount", "fitSingleLineTextSize", "sample", "", "maxSizePx", "minSizePx", "maxWidthPx", "maxHeightPx", "fitWrappedTextSize", "maxLines", "(Landroid/widget/TextView;FFFFFLjava/lang/Integer;)F", "styledText", "size", "color", "style", "titleTextSizePx", "sound", "roundedBackground", "Landroid/graphics/drawable/GradientDrawable;", "radius", "matchParentParams", "Landroid/widget/FrameLayout$LayoutParams;", "newSolvedBoard", "generateBoard", "isInitialShape", "board", "", "completedStackCount", "canMove", "isCompleted", "hasLegalMove", "coneDrawableRes", "ConeColor", "PendingMove", "CloseControl", "ConeBoardCanvas", "Companion", "cone-sorting"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ConeSortingView extends FrameLayout implements Minigame {
    private static final int CAPACITY = 4;
    private static final int COLOR_COUNT = 4;
    public static final Companion Companion = new Companion(null);
    private static final float DESIGN_HEIGHT = 1080.0f;
    private static final float DESIGN_WIDTH = 1920.0f;
    private static final long INVALID_MOVE_FLASH_MS = 400;
    private static final float LIFT_PHASE_END = 0.26f;
    private static final float LOWER_PHASE_START = 0.72f;
    private static final int MAX_GENERATION_ATTEMPTS = 240;
    private static final long MOVE_DURATION_MS = 500;
    private static final long NO_MOVES_NOTICE_MS = 1500;
    private static final int POLE_COUNT = 5;
    private static final float ROD_VISIBLE_TOP_FRACTION = 0.052173913f;
    private int animationToken;
    private final ImageView backgroundView;
    private List<List<ConeColor>> boardState;
    private final ConeBoardCanvas boardView;
    private final CloseControl closeView;
    private final TextView completedTitleView;
    private final ConeSortingConfig config;
    private final CustomCardView controlHintCard;
    private final ImageView controlHintIcon;
    private final TextView controlHintView;
    private float designScale;
    private boolean finishPublished;
    private boolean finished;
    private int flashToken;
    private boolean geometryDirty;
    private float geometryFontScale;
    private int geometryHeight;
    private int geometryWidth;
    private final Typeface headingTypeface;
    private boolean hidden;
    private final ImageView infoView;
    private boolean inputBlocked;
    private int insetBottom;
    private int insetLeft;
    private int insetRight;
    private int insetTop;
    private final TextView instructionView;
    private final Handler mainHandler;
    private ValueAnimator moveAnimator;
    private int noMovesNoticeToken;
    private final TextView noMovesNoticeView;
    private Function0<Unit> onCloseRequested;
    private Function1<? super Boolean, Unit> onFinished;
    private float originX;
    private float originY;
    private boolean paused;
    private PendingMove pendingMove;
    private Boolean pendingResult;
    private final View[] poleButtons;
    private final TextView[] poleCountViews;
    private final TextView[] poleStatusViews;
    private final ImageView progressIconView;
    private final TextView progressLabelView;
    private final ConeSortingView$progressSegmentsView$1 progressSegmentsView;
    private final TextView progressView;
    private final Typeface regularTypeface;
    private boolean resultDelivered;
    private final TextView selectedLabelView;
    private int selectedPole;
    private final MinigameSoundPlayer sharedSoundPlayer;
    private MinigameSoundPlayer soundPlayer;
    private final TextView titleView;

    @Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
    public static final class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ConeColor.values().length];
            try {
                iArr[ConeColor.RED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ConeColor.BLUE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ConeColor.GREEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ConeColor.ORANGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public ConeSortingView(Context context) {
        this(context, null, null, null, 14, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public ConeSortingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, null, null, 12, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public ConeSortingView(Context context, AttributeSet attributeSet, ConeSortingConfig config) {
        this(context, attributeSet, config, null, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
    }

    public ConeSortingView(Context context, AttributeSet attributeSet, ConeSortingConfig config, MinigameSoundPlayer minigameSoundPlayer) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        this.config = config;
        this.sharedSoundPlayer = minigameSoundPlayer;
        this.mainHandler = new Handler(Looper.getMainLooper());
        this.soundPlayer = minigameSoundPlayer == null ? new MinigameSoundPlayer() : minigameSoundPlayer;
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        imageView.setImageResource(config.getAppearance().getBackgroundRes());
        imageView.setImportantForAccessibility(2);
        this.backgroundView = imageView;
        this.boardView = new ConeBoardCanvas(this, context);
        this.headingTypeface = ResourcesCompat.getFont(context, ru.mrlargha.commonui.R.font.heading_now_66_bold);
        this.regularTypeface = ResourcesCompat.getFont(context, ru.mrlargha.commonui.R.font.heading_now_64_regular);
        View[] viewArr = new View[5];
        for (final int i = 0; i < 5; i++) {
            View view = new View(context);
            view.setClickable(true);
            view.setFocusable(true);
            view.setBackgroundColor(0);
            view.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view2) {
                    ConeSortingView.this.onPoleClicked(i);
                }
            });
            view.setOnHoverListener(new View.OnHoverListener() {
                @Override
                public final boolean onHover(View view2, MotionEvent motionEvent) {
                    boolean poleButtons$lambda$0$1;
                    poleButtons$lambda$0$1 = ConeSortingView.poleButtons$lambda$0$1(ConeSortingView.this, view2, motionEvent);
                    return poleButtons$lambda$0$1;
                }
            });
            view.setOnTouchListener(new View.OnTouchListener() {
                @Override
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    boolean poleButtons$lambda$0$2;
                    poleButtons$lambda$0$2 = ConeSortingView.poleButtons$lambda$0$2(ConeSortingView.this, view2, motionEvent);
                    return poleButtons$lambda$0$2;
                }
            });
            Unit unit = Unit.INSTANCE;
            viewArr[i] = view;
        }
        this.poleButtons = viewArr;
        TextView[] textViewArr = new TextView[5];
        for (int i2 = 0; i2 < 5; i2++) {
            TextView styledText = styledText(20.0f, -1, 1);
            styledText.setGravity(17);
            styledText.setVisibility(8);
            styledText.setImportantForAccessibility(2);
            Unit unit2 = Unit.INSTANCE;
            textViewArr[i2] = styledText;
        }
        this.poleStatusViews = textViewArr;
        TextView[] textViewArr2 = new TextView[5];
        for (int i3 = 0; i3 < 5; i3++) {
            TextView styledText2 = styledText(28.0f, -1, 1);
            styledText2.setGravity(17);
            styledText2.setBackground(roundedBackground(Color.argb(220, 0, 0, 0), 12.0f));
            styledText2.setVisibility(8);
            styledText2.setImportantForAccessibility(2);
            Unit unit3 = Unit.INSTANCE;
            textViewArr2[i3] = styledText2;
        }
        this.poleCountViews = textViewArr2;
        TextView styledText3 = styledText(56.0f, -1, 1);
        styledText3.setText(context.getString(this.config.getAppearance().getTitleRes()));
        styledText3.setGravity(48);
        styledText3.setMaxLines(2);
        this.titleView = styledText3;
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(this.config.getAssets().getInfoRes());
        imageView2.setImportantForAccessibility(2);
        imageView2.setContentDescription(null);
        this.infoView = imageView2;
        TextView styledText4 = styledText(20.0f, -1, 0);
        styledText4.setText(context.getString(this.config.getAppearance().getInstructionRes()));
        styledText4.setGravity(48);
        styledText4.setPadding(0, 0, 0, 0);
        styledText4.setBackground(roundedBackground(Color.argb(166, 0, 0, 0), 8.0f));
        this.instructionView = styledText4;
        ImageView imageView3 = new ImageView(context);
        imageView3.setImageResource(this.config.getAssets().getProgressConeRes());
        imageView3.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView3.setImportantForAccessibility(2);
        this.progressIconView = imageView3;
        TextView styledText5 = styledText(20.0f, -1, 1);
        styledText5.setText(context.getString(this.config.getTexts().getProgressLabelRes()));
        styledText5.setGravity(NavigationBarView.ITEM_GRAVITY_START_CENTER);
        styledText5.setImportantForAccessibility(2);
        this.progressLabelView = styledText5;
        TextView styledText6 = styledText(60.0f, this.config.getAppearance().getAccentColor(), 1);
        styledText6.setGravity(NavigationBarView.ITEM_GRAVITY_START_CENTER);
        styledText6.setImportantForAccessibility(2);
        this.progressView = styledText6;
        this.progressSegmentsView = new ConeSortingView$progressSegmentsView$1(context, this);
        TextView styledText7 = styledText(20.0f, this.config.getAppearance().getAccentColor(), 1);
        styledText7.setGravity(17);
        styledText7.setText(context.getString(R.string.cone_sorting_selected_label));
        styledText7.setVisibility(8);
        styledText7.setImportantForAccessibility(2);
        this.selectedLabelView = styledText7;
        TextView styledText8 = styledText(34.0f, -1, 1);
        styledText8.setGravity(17);
        styledText8.setIncludeFontPadding(false);
        styledText8.setBackground(roundedBackground(Color.argb(220, 20, 24, 32), 18.0f));
        styledText8.setVisibility(8);
        styledText8.setImportantForAccessibility(1);
        this.noMovesNoticeView = styledText8;
        TextView styledText9 = styledText(40.0f, this.config.getAppearance().getAccentColor(), 1);
        styledText9.setGravity(17);
        styledText9.setMaxLines(1);
        Integer completedTitleRes = this.config.getTexts().getCompletedTitleRes();
        String string = completedTitleRes != null ? context.getString(completedTitleRes.intValue()) : null;
        styledText9.setText(string == null ? "" : string);
        styledText9.setVisibility(8);
        styledText9.setImportantForAccessibility(1);
        this.completedTitleView = styledText9;
        CustomCardView customCardView = new CustomCardView(context, null);
        customCardView.setCorners(6.0f);
        customCardView.setBackground(Color.argb(190, 0, 0, 0));
        customCardView.setImportantForAccessibility(1);
        customCardView.setContentDescription(context.getString(this.config.getTexts().getControlHintRes()));
        this.controlHintCard = customCardView;
        ImageView imageView4 = new ImageView(context);
        imageView4.setImageResource(this.config.getAssets().getMouseRes());
        imageView4.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView4.setImportantForAccessibility(2);
        imageView4.setContentDescription(null);
        this.controlHintIcon = imageView4;
        TextView styledText10 = styledText(16.0f, -1, 0);
        styledText10.setText(context.getString(this.config.getTexts().getControlHintRes()));
        styledText10.setGravity(16);
        styledText10.setMaxLines(2);
        this.controlHintView = styledText10;
        this.closeView = new CloseControl(R.string.cone_sorting_close_description);
        this.boardState = newSolvedBoard();
        this.selectedPole = -1;
        this.designScale = 1.0f;
        this.geometryDirty = true;
        this.geometryWidth = -1;
        this.geometryHeight = -1;
        this.geometryFontScale = Float.NaN;
        setWillNotDraw(false);
        addView(this.backgroundView, matchParentParams());
        addView(this.boardView, matchParentParams());
        for (View view2 : this.poleButtons) {
            addView(view2);
        }
        for (TextView textView : this.poleStatusViews) {
            addView(textView);
        }
        for (TextView textView2 : this.poleCountViews) {
            addView(textView2);
        }
        addView(this.titleView);
        addView(this.instructionView);
        addView(this.infoView);
        addView(this.progressIconView);
        addView(this.progressLabelView);
        addView(this.progressView);
        addView(this.progressSegmentsView, matchParentParams());
        addView(this.selectedLabelView);
        addView(this.noMovesNoticeView);
        addView(this.completedTitleView);
        addView(this.closeView);
        setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() {
            @Override
            public final WindowInsets onApplyWindowInsets(View view3, WindowInsets windowInsets) {
                return ConeSortingView._init_$lambda$2(ConeSortingView.this, view3, windowInsets);
            }
        });
        restart();
    }

    public ConeSortingView(Context context, AttributeSet attributeSet, ConeSortingConfig coneSortingConfig, MinigameSoundPlayer minigameSoundPlayer, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet, (i & 4) != 0 ? new ConeSortingConfig(null, null, null, 7, null) : coneSortingConfig, (i & 8) != 0 ? null : minigameSoundPlayer);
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

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/arizonagames/feature/minigames/conesorting/ConeSortingView$ConeColor;", "", "<init>", "(Ljava/lang/String;I)V", "RED", "BLUE", "GREEN", "ORANGE", "cone-sorting"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class ConeColor {
        private static final EnumEntries $ENTRIES;
        private static final ConeColor[] $VALUES;
        public static final ConeColor RED = new ConeColor("RED", 0);
        public static final ConeColor BLUE = new ConeColor("BLUE", 1);
        public static final ConeColor GREEN = new ConeColor("GREEN", 2);
        public static final ConeColor ORANGE = new ConeColor("ORANGE", 3);

        private static final ConeColor[] $values() {
            return new ConeColor[]{RED, BLUE, GREEN, ORANGE};
        }

        public static EnumEntries<ConeColor> getEntries() {
            return $ENTRIES;
        }

        public static ConeColor valueOf(String str) {
            return (ConeColor) Enum.valueOf(ConeColor.class, str);
        }

        public static ConeColor[] values() {
            return (ConeColor[]) $VALUES.clone();
        }

        private ConeColor(String str, int i) {
        }

        static {
            ConeColor[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/arizonagames/feature/minigames/conesorting/ConeSortingView$PendingMove;", "", "source", "", TypedValues.AttributesType.S_TARGET, "color", "Lcom/arizonagames/feature/minigames/conesorting/ConeSortingView$ConeColor;", "token", "<init>", "(IILcom/arizonagames/feature/minigames/conesorting/ConeSortingView$ConeColor;I)V", "getSource", "()I", "getTarget", "getColor", "()Lcom/arizonagames/feature/minigames/conesorting/ConeSortingView$ConeColor;", "getToken", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "cone-sorting"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class PendingMove {
        private final ConeColor color;
        private final int source;
        private final int target;
        private final int token;

        public static PendingMove copy$default(PendingMove pendingMove, int i, int i2, ConeColor coneColor, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i = pendingMove.source;
            }
            if ((i4 & 2) != 0) {
                i2 = pendingMove.target;
            }
            if ((i4 & 4) != 0) {
                coneColor = pendingMove.color;
            }
            if ((i4 & 8) != 0) {
                i3 = pendingMove.token;
            }
            return pendingMove.copy(i, i2, coneColor, i3);
        }

        public final int component1() {
            return this.source;
        }

        public final int component2() {
            return this.target;
        }

        public final ConeColor component3() {
            return this.color;
        }

        public final int component4() {
            return this.token;
        }

        public final PendingMove copy(int i, int i2, ConeColor color, int i3) {
            Intrinsics.checkNotNullParameter(color, "color");
            return new PendingMove(i, i2, color, i3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof PendingMove) {
                PendingMove pendingMove = (PendingMove) obj;
                return this.source == pendingMove.source && this.target == pendingMove.target && this.color == pendingMove.color && this.token == pendingMove.token;
            }
            return false;
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.source) * 31) + Integer.hashCode(this.target)) * 31) + this.color.hashCode()) * 31) + Integer.hashCode(this.token);
        }

        public String toString() {
            int i = this.source;
            int i2 = this.target;
            ConeColor coneColor = this.color;
            return "PendingMove(source=" + i + ", target=" + i2 + ", color=" + coneColor + ", token=" + this.token + ")";
        }

        public PendingMove(int i, int i2, ConeColor color, int i3) {
            Intrinsics.checkNotNullParameter(color, "color");
            this.source = i;
            this.target = i2;
            this.color = color;
            this.token = i3;
        }

        public final int getSource() {
            return this.source;
        }

        public final int getTarget() {
            return this.target;
        }

        public final ConeColor getColor() {
            return this.color;
        }

        public final int getToken() {
            return this.token;
        }
    }

    public static final boolean poleButtons$lambda$0$1(ConeSortingView coneSortingView, View view, MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 7 || actionMasked == 9) {
            Intrinsics.checkNotNull(view);
            coneSortingView.updateGuideCursor(view, motionEvent.getX(), motionEvent.getY());
            return false;
        } else if (actionMasked != 10) {
            return false;
        } else {
            coneSortingView.boardView.clearGuideCursor();
            return false;
        }
    }

    public static final boolean poleButtons$lambda$0$2(ConeSortingView coneSortingView, View view, MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0 || actionMasked == 1 || actionMasked == 2) {
            Intrinsics.checkNotNull(view);
            coneSortingView.updateGuideCursor(view, motionEvent.getX(), motionEvent.getY());
            return false;
        } else if (actionMasked != 3) {
            return false;
        } else {
            coneSortingView.boardView.clearGuideCursor();
            return false;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/arizonagames/feature/minigames/conesorting/ConeSortingView$CloseControl;", "Landroid/widget/FrameLayout;", "descriptionRes", "", "<init>", "(Lcom/arizonagames/feature/minigames/conesorting/ConeSortingView;I)V", "closeImage", "Landroid/widget/ImageView;", "updateGeometry", "", "scale", "", "cone-sorting"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private final class CloseControl extends FrameLayout {
        private final ImageView closeImage;
        private final int descriptionRes;

        public CloseControl(int i) {
            super(ConeSortingView.this.getContext());
            this.descriptionRes = i;
            ImageView imageView = new ImageView(ConeSortingView.this.getContext());
            imageView.setImageResource(R.drawable.cone_sorting_close);
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            imageView.setImportantForAccessibility(2);
            this.closeImage = imageView;
            setClickable(true);
            setFocusable(true);
            setImportantForAccessibility(1);
            setContentDescription(ConeSortingView.this.getContext().getString(i));
            addView(imageView);
            setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    ConeSortingView.CloseControl._init_$lambda$0(ConeSortingView.this, view);
                }
            });
        }

        static final void _init_$lambda$0(ConeSortingView coneSortingView, View view) {
            Function0<Unit> onCloseRequested = coneSortingView.getOnCloseRequested();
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

    static final WindowInsets _init_$lambda$2(ConeSortingView coneSortingView, View view, WindowInsets windowInsets) {
        DisplayCutout displayCutout;
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        Intrinsics.checkNotNullParameter(windowInsets, "windowInsets");
        if (Build.VERSION.SDK_INT >= 30) {
            Insets insets = windowInsets.getInsets(WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout());
            Intrinsics.checkNotNullExpressionValue(insets, "getInsets(...)");
            coneSortingView.insetLeft = insets.left;
            coneSortingView.insetTop = insets.top;
            coneSortingView.insetRight = insets.right;
            coneSortingView.insetBottom = insets.bottom;
        } else {
            coneSortingView.insetLeft = windowInsets.getSystemWindowInsetLeft();
            coneSortingView.insetTop = windowInsets.getSystemWindowInsetTop();
            coneSortingView.insetRight = windowInsets.getSystemWindowInsetRight();
            coneSortingView.insetBottom = windowInsets.getSystemWindowInsetBottom();
            if (Build.VERSION.SDK_INT >= 28 && (displayCutout = windowInsets.getDisplayCutout()) != null) {
                coneSortingView.insetLeft = Math.max(coneSortingView.insetLeft, displayCutout.getSafeInsetLeft());
                coneSortingView.insetTop = Math.max(coneSortingView.insetTop, displayCutout.getSafeInsetTop());
                coneSortingView.insetRight = Math.max(coneSortingView.insetRight, displayCutout.getSafeInsetRight());
                coneSortingView.insetBottom = Math.max(coneSortingView.insetBottom, displayCutout.getSafeInsetBottom());
            }
        }
        coneSortingView.geometryDirty = true;
        coneSortingView.requestLayout();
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
        this.hidden = false;
        requestApplyInsets();
        if (!this.finished && !this.paused && getWindowVisibility() == 0 && getVisibility() == 0) {
            resumeGame();
        }
        deliverPendingResultIfVisible();
    }

    @Override
    protected void onDetachedFromWindow() {
        MinigameSoundPlayer minigameSoundPlayer;
        pauseForVisibility();
        if (this.sharedSoundPlayer == null && (minigameSoundPlayer = this.soundPlayer) != null) {
            minigameSoundPlayer.release();
        }
        this.soundPlayer = null;
        super.onDetachedFromWindow();
    }

    @Override
    protected void onVisibilityChanged(View changedView, int i) {
        Intrinsics.checkNotNullParameter(changedView, "changedView");
        super.onVisibilityChanged(changedView, i);
        if (i != 0 || !isShown() || getWindowVisibility() != 0) {
            pauseForVisibility();
            return;
        }
        this.hidden = false;
        if (this.finished) {
            deliverPendingResultIfVisible();
        } else if (this.paused) {
            deliverPendingResultIfVisible();
        } else {
            resumeGame();
        }
    }

    @Override
    protected void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (i != 0) {
            pauseForVisibility();
        } else if (isShown()) {
            this.hidden = false;
            if (this.finished) {
                deliverPendingResultIfVisible();
            } else if (this.paused) {
                deliverPendingResultIfVisible();
            } else {
                resumeGame();
            }
        }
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
            if (childAt == this.backgroundView || childAt == this.boardView) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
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
        cancelMove(false);
        this.animationToken++;
        this.flashToken++;
        this.noMovesNoticeToken++;
        this.selectedPole = -1;
        this.paused = false;
        this.finished = false;
        this.finishPublished = false;
        this.resultDelivered = false;
        this.pendingResult = null;
        this.noMovesNoticeView.setVisibility(8);
        this.completedTitleView.setVisibility(8);
        this.boardState = generateBoard();
        this.boardView.clearTransientState();
        updateUi();
        requestLayout();
    }

    @Override
    public void pauseGame() {
        if (this.finished) {
            return;
        }
        this.paused = true;
        MinigameSoundPlayer minigameSoundPlayer = this.soundPlayer;
        if (minigameSoundPlayer != null) {
            minigameSoundPlayer.stop();
        }
        this.flashToken++;
        cancelMove(true);
        if (isCompleted()) {
            finish(true);
            return;
        }
        regenerateIfStuck();
        this.selectedPole = -1;
        this.boardView.clearTransientState();
        updateUi();
    }

    private final void pauseForVisibility() {
        MinigameSoundPlayer minigameSoundPlayer = this.soundPlayer;
        if (minigameSoundPlayer != null) {
            minigameSoundPlayer.stop();
        }
        if (this.finished) {
            this.hidden = true;
            return;
        }
        this.hidden = true;
        this.flashToken++;
        cancelMove(true);
        if (isCompleted()) {
            finish(true);
            return;
        }
        regenerateIfStuck();
        this.selectedPole = -1;
        this.boardView.clearTransientState();
        updateUi();
    }

    @Override
    public void resumeGame() {
        if (this.finished) {
            deliverPendingResultIfVisible();
            return;
        }
        this.paused = false;
        if (!this.hidden && isAttachedToWindow() && getVisibility() == 0 && getWindowVisibility() == 0 && isShown()) {
            if (isCompleted()) {
                finish(true);
                return;
            }
            regenerateIfStuck();
            updateUi();
        }
    }

    public final void onPoleClicked(int i) {
        if (!this.paused && !this.finished && this.moveAnimator == null && !this.hidden && getVisibility() == 0 && getWindowVisibility() == 0 && isShown()) {
            if (!this.boardState.get(i).isEmpty() || this.selectedPole >= 0) {
                int i2 = this.selectedPole;
                if (i2 < 0) {
                    if (this.boardState.get(i).isEmpty()) {
                        return;
                    }
                    this.selectedPole = i;
                    sound().playClick();
                    updateUi();
                } else if (i2 == i) {
                    this.selectedPole = -1;
                    updateUi();
                } else if (!canMove(i2, i, this.boardState)) {
                    this.selectedPole = -1;
                    sound().playError();
                    flashPole(i);
                    updateUi();
                } else {
                    startMove(i2, i);
                }
            }
        }
    }

    private final void updateGuideCursor(View view, float f, float f2) {
        if (this.designScale <= 0.0f) {
            return;
        }
        this.boardView.setGuideCursor(RangesKt.coerceIn(((view.getLeft() + f) - this.originX) / this.designScale, 0.0f, 1920.0f), RangesKt.coerceIn(((view.getTop() + f2) - this.originY) / this.designScale, 0.0f, 1080.0f));
    }

    private final void startMove(final int i, final int i2) {
        final ConeColor coneColor = (ConeColor) CollectionsKt.lastOrNull((List<? extends Object>) this.boardState.get(i));
        if (coneColor == null) {
            return;
        }
        this.selectedPole = -1;
        sound().playCorrect();
        this.inputBlocked = true;
        final int i3 = this.animationToken + 1;
        this.animationToken = i3;
        final PendingMove pendingMove = new PendingMove(i, i2, coneColor, i3);
        this.pendingMove = pendingMove;
        this.boardView.setMoveAnimation(pendingMove, 0.0f);
        final ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(500L);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ConeSortingView.startMove$lambda$0$0(ConeSortingView.this, i3, pendingMove, ofFloat, valueAnimator);
            }
        });
        ofFloat.addListener(new AnimatorListenerAdapter() {
            @Override
            public void onAnimationEnd(Animator animation) {
                ConeSortingView.PendingMove pendingMove2;
                int completedStackCount;
                ConeSortingView.ConeBoardCanvas coneBoardCanvas;
                int completedStackCount2;
                boolean isCompleted;
                boolean hasLegalMove;
                MinigameSoundPlayer sound;
                Intrinsics.checkNotNullParameter(animation, "animation");
                pendingMove2 = ConeSortingView.this.pendingMove;
                if (pendingMove2 == null || pendingMove2.getToken() != i3) {
                    return;
                }
                ConeSortingView.this.moveAnimator = null;
                ConeSortingView.this.pendingMove = null;
                ConeSortingView.this.inputBlocked = false;
                ConeSortingView coneSortingView = ConeSortingView.this;
                completedStackCount = coneSortingView.completedStackCount(coneSortingView.boardState);
                ((List) ConeSortingView.this.boardState.get(i)).remove(CollectionsKt.getLastIndex((List) ConeSortingView.this.boardState.get(i)));
                ((List) ConeSortingView.this.boardState.get(i2)).add(coneColor);
                coneBoardCanvas = ConeSortingView.this.boardView;
                coneBoardCanvas.clearTransientState();
                ConeSortingView.this.updateUi();
                ConeSortingView coneSortingView2 = ConeSortingView.this;
                completedStackCount2 = coneSortingView2.completedStackCount(coneSortingView2.boardState);
                if (completedStackCount2 > completedStackCount) {
                    sound = ConeSortingView.this.sound();
                    sound.playStageComplete();
                }
                isCompleted = ConeSortingView.this.isCompleted();
                ConeSortingView coneSortingView3 = ConeSortingView.this;
                if (isCompleted) {
                    coneSortingView3.finish(true);
                    return;
                }
                hasLegalMove = coneSortingView3.hasLegalMove(coneSortingView3.boardState);
                if (hasLegalMove) {
                    return;
                }
                ConeSortingView.this.regenerateIfStuck();
            }
        });
        ofFloat.start();
        this.moveAnimator = ofFloat;
    }

    public static final void startMove$lambda$0$0(ConeSortingView coneSortingView, int i, PendingMove pendingMove, ValueAnimator valueAnimator, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        PendingMove pendingMove2 = coneSortingView.pendingMove;
        if (pendingMove2 == null || pendingMove2.getToken() != i) {
            return;
        }
        ConeBoardCanvas coneBoardCanvas = coneSortingView.boardView;
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        coneBoardCanvas.setMoveAnimation(pendingMove, ((Float) animatedValue).floatValue());
    }

    private final void cancelMove(boolean z) {
        PendingMove pendingMove = this.pendingMove;
        this.animationToken++;
        if (pendingMove != null && z) {
            int size = this.boardState.size();
            int source = pendingMove.getSource();
            if (source >= 0 && source < size) {
                int size2 = this.boardState.size();
                int target = pendingMove.getTarget();
                if (target >= 0 && target < size2) {
                    List<ConeColor> list = this.boardState.get(pendingMove.getSource());
                    List<ConeColor> list2 = this.boardState.get(pendingMove.getTarget());
                    if (CollectionsKt.lastOrNull((List<? extends Object>) list) == pendingMove.getColor() && list2.size() < 4) {
                        list.remove(CollectionsKt.getLastIndex(list));
                        list2.add(pendingMove.getColor());
                    }
                }
            }
        }
        this.pendingMove = null;
        this.inputBlocked = false;
        ValueAnimator valueAnimator = this.moveAnimator;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
        }
        ValueAnimator valueAnimator2 = this.moveAnimator;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        this.moveAnimator = null;
        this.boardView.clearTransientState();
    }

    private final void flashPole(int i) {
        final int i2 = this.flashToken + 1;
        this.flashToken = i2;
        this.boardView.setFlash(i);
        this.mainHandler.postDelayed(new Runnable() {
            @Override
            public final void run() {
                ConeSortingView.flashPole$lambda$0(ConeSortingView.this, i2);
            }
        }, 400L);
    }

    static final void flashPole$lambda$0(ConeSortingView coneSortingView, int i) {
        if (coneSortingView.flashToken == i) {
            coneSortingView.boardView.clearFlash();
        }
    }

    public final void regenerateIfStuck() {
        if (hasLegalMove(this.boardState)) {
            return;
        }
        this.boardState = generateBoard();
        this.selectedPole = -1;
        this.boardView.clearTransientState();
        updateUi();
        final int i = this.noMovesNoticeToken + 1;
        this.noMovesNoticeToken = i;
        this.noMovesNoticeView.setText(getContext().getString(this.config.getTexts().getNoMovesRes()));
        this.noMovesNoticeView.setVisibility(0);
        requestLayout();
        this.mainHandler.postDelayed(new Runnable() {
            @Override
            public final void run() {
                ConeSortingView.regenerateIfStuck$lambda$0(ConeSortingView.this, i);
            }
        }, 1500L);
    }

    static final void regenerateIfStuck$lambda$0(ConeSortingView coneSortingView, int i) {
        if (coneSortingView.noMovesNoticeToken != i || coneSortingView.finished) {
            return;
        }
        coneSortingView.noMovesNoticeView.setVisibility(8);
    }

    public final void finish(boolean z) {
        if (this.finishPublished) {
            return;
        }
        boolean z2 = z && !this.paused && !this.hidden && isAttachedToWindow() && getVisibility() == 0 && getWindowVisibility() == 0 && isShown();
        this.finishPublished = true;
        this.finished = true;
        this.paused = true;
        cancelMove(false);
        if (z && this.config.getTexts().getCompletedTitleRes() != null) {
            this.completedTitleView.setVisibility(0);
        }
        this.flashToken++;
        this.noMovesNoticeView.setVisibility(8);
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
            if (!this.resultDelivered && isAttachedToWindow() && !this.hidden && getVisibility() == 0 && getWindowVisibility() == 0 && isShown() && (onFinished = getOnFinished()) != null) {
                this.resultDelivered = true;
                this.pendingResult = null;
                onFinished.invoke(Boolean.valueOf(booleanValue));
            }
        }
    }

    public final void updateUi() {
        int i;
        String str;
        List<List<ConeColor>> list = this.boardState;
        int i2 = 0;
        if ((list instanceof Collection) && list.isEmpty()) {
            i = 0;
        } else {
            Iterator<T> it = list.iterator();
            i = 0;
            while (it.hasNext()) {
                List list2 = (List) it.next();
                if (list2.size() == 4 && CollectionsKt.distinct(list2).size() == 1 && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        this.progressView.setText(getContext().getString(R.string.cone_sorting_progress_value, Integer.valueOf(RangesKt.coerceAtMost(i, 4))));
        this.progressSegmentsView.setCompleted(RangesKt.coerceAtMost(i, 4));
        this.progressSegmentsView.invalidate();
        int i3 = 0;
        for (Object obj : this.boardState) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            List list3 = (List) obj;
            boolean z = list3.size() == 4 && CollectionsKt.distinct(list3).size() == 1;
            boolean isEmpty = list3.isEmpty();
            TextView textView = this.poleStatusViews[i3];
            TextView textView2 = this.poleCountViews[i3];
            if (z || isEmpty) {
                textView.setVisibility(0);
                textView.setText(getContext().getString(z ? R.string.cone_sorting_completed : R.string.cone_sorting_free));
                textView.setTextColor(z ? this.config.getAppearance().getAccentColor() : Color.rgb(197, (int) ComposerKt.providerValuesKey, (int) ComposerKt.reuseKey));
                textView2.setVisibility(8);
            } else {
                textView.setVisibility(8);
                textView2.setVisibility(0);
                textView2.setText(String.valueOf(list3.size()));
            }
            i3 = i4;
        }
        View[] viewArr = this.poleButtons;
        int length = viewArr.length;
        int i5 = 0;
        while (i2 < length) {
            View view = viewArr[i2];
            int i6 = i5 + 1;
            String string = getContext().getString(this.config.getTexts().getPoleDescriptionRes(), Integer.valueOf(i6), Integer.valueOf(this.boardState.get(i5).size()));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            if (this.selectedPole == i5) {
                str = getContext().getString(R.string.cone_sorting_selected_description, getContext().getString(this.config.getTexts().getSelectedRes(), Integer.valueOf(i6)), string);
            } else {
                str = string;
            }
            view.setContentDescription(str);
            view.setAlpha(this.selectedPole == i5 ? 0.82f : 1.0f);
            i2++;
            i5 = i6;
        }
        layoutSelectedLabel();
        this.boardView.invalidate();
    }

    private final void layoutSelectedLabel() {
        int size = this.boardState.size();
        int i = this.selectedPole;
        if (i >= 0 && i < size && !this.boardState.get(i).isEmpty()) {
            float max = Math.max(300.0f, ((760.0f - ((this.boardState.get(this.selectedPole).size() - 1) * 64.0f)) - 130.0f) - 42.0f);
            this.selectedLabelView.setVisibility(0);
            place$default(this, this.selectedLabelView, new float[]{420.0f, 690.0f, 960.0f, 1230.0f, 1500.0f}[this.selectedPole] - 80.0f, max, 160.0f, 34.0f, null, 32, null);
            return;
        }
        this.selectedLabelView.setVisibility(8);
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
        ConeSortingView coneSortingView = this;
        if (i <= 0 || i2 <= 0) {
            return;
        }
        float max = Math.max(1, (i - coneSortingView.insetLeft) - coneSortingView.insetRight);
        float max2 = Math.max(1, (i2 - coneSortingView.insetTop) - coneSortingView.insetBottom);
        float min = Math.min(max / 1920.0f, max2 / 1080.0f);
        coneSortingView.designScale = min;
        float f = coneSortingView.insetLeft + ((max - (1920.0f * min)) / 2.0f);
        coneSortingView.originX = f;
        float f2 = coneSortingView.insetTop + ((max2 - (1080.0f * min)) / 2.0f);
        coneSortingView.originY = f2;
        coneSortingView.boardView.setGeometry(f, f2, min);
        float f3 = coneSortingView.designScale * coneSortingView.getResources().getConfiguration().fontScale;
        float titleTextSizePx = coneSortingView.titleTextSizePx();
        coneSortingView.titleView.setTextSize(0, titleTextSizePx);
        coneSortingView.titleView.setLineSpacing(0.0f, 1.0f);
        CharSequence text = coneSortingView.titleView.getText();
        Float f4 = null;
        String obj = text != null ? text.toString() : null;
        if (obj == null) {
            obj = "";
        }
        List<String> split$default = StringsKt.split$default((CharSequence) obj, new char[]{'\n'}, false, 0, 6, (Object) null);
        if (split$default.size() <= 1) {
            List arrayList = new ArrayList();
            for (String str : split$default) {
                Regex regex = new Regex("\\s+");
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : regex.split(StringsKt.trim((CharSequence) str).toString(), 0)) {
                    if (((String) obj2).length() > 0) {
                        arrayList2.add(obj2);
                    }
                }
                CollectionsKt.addAll(arrayList, arrayList2);
            }
            List list = arrayList;
            if (list.isEmpty()) {
                list = CollectionsKt.listOf(obj);
            }
            split$default = list;
        }
        Iterator it = split$default.iterator();
        if (it.hasNext()) {
            float measureText = coneSortingView.titleView.getPaint().measureText((String) it.next());
            while (it.hasNext()) {
                measureText = Math.max(measureText, coneSortingView.titleView.getPaint().measureText((String) it.next()));
            }
            f4 = Float.valueOf(measureText);
        }
        float min2 = Math.min(Math.max(1.0f, (((max / coneSortingView.designScale) - 472.0f) - 48.0f) - 32.0f), f4 != null ? (f4.floatValue() / coneSortingView.designScale) + 16.0f : 16.0f);
        coneSortingView.titleView.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, (int) (coneSortingView.designScale * min2)), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        float f5 = f3 * 20.0f;
        coneSortingView.instructionView.setTextSize(0, Math.max(13.0f, f5));
        TextView textView = coneSortingView.instructionView;
        float f6 = coneSortingView.designScale;
        textView.setPadding((int) (61.0f * f6), (int) (f6 * 19.0f), (int) (f6 * 20.0f), (int) (f6 * 18.0f));
        coneSortingView.progressIconView.setAlpha(1.0f);
        TextView textView2 = coneSortingView.instructionView;
        float max3 = Math.max(13.0f, f5);
        float max4 = Math.max(12.0f, coneSortingView.designScale * 13.0f);
        float f7 = coneSortingView.designScale;
        float f8 = 13.0f;
        coneSortingView.fitWrappedTextSize(textView2, max3, max4, 386.0f * f7, f7 * 142.0f, 24.0f, null);
        TextView textView3 = coneSortingView.progressLabelView;
        String string = coneSortingView.getContext().getString(coneSortingView.config.getTexts().getProgressLabelRes());
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        float f9 = 16.0f;
        coneSortingView.fitSingleLineTextSize(textView3, string, Math.max(13.0f, f5), Math.max(10.0f, coneSortingView.designScale * 12.0f), coneSortingView.designScale * 160.0f, Float.MAX_VALUE);
        TextView textView4 = coneSortingView.progressView;
        String string2 = coneSortingView.getContext().getString(R.string.cone_sorting_progress_value, 4);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        coneSortingView.fitSingleLineTextSize(textView4, string2, Math.max(32.0f, f3 * 60.0f), Math.max(18.0f, coneSortingView.designScale * 20.0f), coneSortingView.designScale * 160.0f, Float.MAX_VALUE);
        TextView textView5 = coneSortingView.selectedLabelView;
        String string3 = coneSortingView.getContext().getString(R.string.cone_sorting_selected_label);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        float max5 = Math.max(13.0f, f5);
        float max6 = Math.max(10.0f, coneSortingView.designScale * 12.0f);
        float f10 = coneSortingView.designScale;
        coneSortingView.fitSingleLineTextSize(textView5, string3, max5, max6, f10 * 150.0f, f10 * 30.0f);
        TextView textView6 = coneSortingView.controlHintView;
        float max7 = Math.max(12.0f, f3 * 16.0f);
        float max8 = Math.max(10.0f, coneSortingView.designScale * 12.0f);
        float f11 = coneSortingView.designScale;
        coneSortingView.fitWrappedTextSize(textView6, max7, max8, 276.0f * f11, f11 * 42.0f, 20.0f, 2);
        coneSortingView.controlHintCard.setCorners(coneSortingView.designScale * 6.0f);
        TextView[] textViewArr = coneSortingView.poleStatusViews;
        int length = textViewArr.length;
        int i3 = 0;
        while (i3 < length) {
            int i4 = length;
            TextView textView7 = textViewArr[i3];
            String string4 = coneSortingView.getContext().getString(R.string.cone_sorting_completed);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            float max9 = Math.max(f8, f5);
            float max10 = Math.max(10.0f, coneSortingView.designScale * 12.0f);
            float f12 = coneSortingView.designScale;
            coneSortingView.fitSingleLineTextSize(textView7, string4, max9, max10, f12 * 150.0f, f12 * 26.0f);
            i3++;
            length = i4;
            f8 = 13.0f;
        }
        TextView[] textViewArr2 = coneSortingView.poleCountViews;
        int length2 = textViewArr2.length;
        int i5 = 0;
        while (i5 < length2) {
            TextView textView8 = textViewArr2[i5];
            float max11 = Math.max(f9, 28.0f * f3);
            float max12 = Math.max(12.0f, coneSortingView.designScale * 14.0f);
            float f13 = coneSortingView.designScale;
            coneSortingView.fitSingleLineTextSize(textView8, "4", max11, max12, f13 * 48.0f, 46.0f * f13);
            i5++;
            f9 = 16.0f;
        }
        coneSortingView.closeView.updateGeometry(coneSortingView.designScale);
        float actualTextSlotHeight = coneSortingView.actualTextSlotHeight(coneSortingView.titleView, titleTextSizePx / coneSortingView.designScale, 2);
        float max13 = Math.max(196.0f, actualTextSlotHeight + 48.0f + 16.0f);
        coneSortingView.placeChromeLeft(coneSortingView.titleView, 48.0f, 48.0f, min2, actualTextSlotHeight);
        coneSortingView.placeChromeLeft(coneSortingView.infoView, 69.0f, max13 + 59.0f, 28.0f, 28.0f);
        coneSortingView.placeChromeLeft(coneSortingView.instructionView, 48.0f, max13, 386.0f, 142.0f);
        coneSortingView.placeProgressChrome(coneSortingView.progressIconView, 1448.0f, 47.0f, 96.0f, 96.0f);
        float actualTextSlotHeight2 = coneSortingView.actualTextSlotHeight(coneSortingView.progressLabelView, 20.0f, 1);
        coneSortingView.placeProgressChrome(coneSortingView.progressLabelView, 1564.0f, 47.0f + ((24.0f - actualTextSlotHeight2) / 2.0f), 160.0f, actualTextSlotHeight2);
        float actualTextSlotHeight3 = coneSortingView.actualTextSlotHeight(coneSortingView.progressView, 60.0f, 1);
        coneSortingView.placeProgressChrome(coneSortingView.progressView, 1564.0f, 75.0f - ((actualTextSlotHeight3 - 60.0f) / 2.0f), 160.0f, actualTextSlotHeight3);
        place$default(coneSortingView, coneSortingView.noMovesNoticeView, 610.0f, 450.0f, 700.0f, 120.0f, null, 32, null);
        TextView textView9 = coneSortingView.completedTitleView;
        coneSortingView.fitSingleLineTextSize(textView9, textView9.getText().toString(), Math.max(20.0f, f3 * 40.0f), Math.max(14.0f, coneSortingView.designScale * 20.0f), 900.0f * coneSortingView.designScale, Float.MAX_VALUE);
        place$default(coneSortingView, coneSortingView.completedTitleView, 510.0f, 252.0f, 900.0f, 66.0f, null, 32, null);
        coneSortingView.layoutSelectedLabel();
        coneSortingView.placeChromeRight(coneSortingView.closeView, 1759.0f, 36.0f, 120.0f, 120.0f);
        float[] fArr = {420.0f, 690.0f, 960.0f, 1230.0f, 1500.0f};
        View[] viewArr = coneSortingView.poleButtons;
        int length3 = viewArr.length;
        int i6 = 0;
        int i7 = 0;
        while (i7 < length3) {
            int i8 = i6;
            place$default(coneSortingView, viewArr[i7], fArr[i8] - 135.0f, 430.0f, 270.0f, 460.0f, null, 32, null);
            i7++;
            i6 = i8 + 1;
        }
        TextView[] textViewArr3 = coneSortingView.poleStatusViews;
        int length4 = textViewArr3.length;
        int i9 = 0;
        int i10 = 0;
        while (i10 < length4) {
            place$default(coneSortingView, textViewArr3[i10], fArr[i9] - 80.0f, 896.0f, 160.0f, 30.0f, null, 32, null);
            i10++;
            i9++;
        }
        TextView[] textViewArr4 = coneSortingView.poleCountViews;
        int length5 = textViewArr4.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length5) {
            place$default(coneSortingView, textViewArr4[i11], fArr[i12] - 28.0f, 883.0f, 56.0f, 50.0f, null, 32, null);
            i11++;
            coneSortingView = this;
            i12++;
        }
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

    static void place$default(ConeSortingView coneSortingView, View view, float f, float f2, float f3, float f4, ViewGroup viewGroup, int i, Object obj) {
        if ((i & 32) != 0) {
            viewGroup = null;
        }
        coneSortingView.place(view, f, f2, f3, f4, viewGroup);
    }

    private final void place(View view, float f, float f2, float f3, float f4, ViewGroup viewGroup) {
        float f5 = this.originX;
        float f6 = this.designScale;
        int i = (int) (f5 + (f * f6));
        int i2 = (int) (this.originY + (f2 * f6));
        int max = Math.max(1, (int) (f3 * f6));
        int max2 = Math.max(1, (int) (f4 * this.designScale));
        if (viewGroup != null) {
            i = (int) (f * this.designScale);
        }
        if (viewGroup != null) {
            i2 = (int) (f2 * this.designScale);
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (layoutParams2 != null && layoutParams2.width == max && layoutParams2.height == max2 && layoutParams2.leftMargin == i && layoutParams2.topMargin == i2) {
            return;
        }
        if (layoutParams2 == null) {
            layoutParams2 = new FrameLayout.LayoutParams(max, max2);
        }
        layoutParams2.width = max;
        layoutParams2.height = max2;
        layoutParams2.leftMargin = i;
        layoutParams2.topMargin = i2;
        layoutParams2.rightMargin = 0;
        layoutParams2.bottomMargin = 0;
        view.setLayoutParams(layoutParams2);
    }

    private final void placeChromeLeft(View view, float f, float f2, float f3, float f4) {
        float f5 = this.designScale;
        placeAt(view, this.insetLeft + (f * f5), this.insetTop + (f2 * f5), f3 * f5, f4 * f5);
    }

    private final void placeChromeRight(View view, float f, float f2, float f3, float f4) {
        float max = this.insetLeft + Math.max(1.0f, (widthOfViewport() - this.insetLeft) - this.insetRight);
        float f5 = 1920.0f - f;
        float f6 = this.designScale;
        placeAt(view, max - (f5 * f6), this.insetTop + (f2 * f6), f3 * f6, f4 * f6);
    }

    private final void placeProgressChrome(View view, float f, float f2, float f3, float f4) {
        float max = this.insetLeft + Math.max(1.0f, (widthOfViewport() - this.insetLeft) - this.insetRight);
        float f5 = this.designScale;
        placeAt(view, ((max - (196.0f * f5)) - (276.0f * f5)) + ((f - 1448.0f) * f5), this.insetTop + (f2 * f5), f3 * f5, f4 * f5);
    }

    private final void placeAt(View view, float f, float f2, float f3, float f4) {
        int max = Math.max(1, (int) f3);
        int max2 = Math.max(1, (int) f4);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        int i = (int) f;
        int i2 = (int) f2;
        if (layoutParams2 != null && layoutParams2.width == max && layoutParams2.height == max2 && layoutParams2.leftMargin == i && layoutParams2.topMargin == i2) {
            return;
        }
        if (layoutParams2 == null) {
            layoutParams2 = new FrameLayout.LayoutParams(max, max2);
        }
        layoutParams2.width = max;
        layoutParams2.height = max2;
        layoutParams2.leftMargin = i;
        layoutParams2.topMargin = i2;
        layoutParams2.rightMargin = 0;
        layoutParams2.bottomMargin = 0;
        view.setLayoutParams(layoutParams2);
    }

    private final float widthOfViewport() {
        int i = this.geometryWidth;
        return i > 0 ? i : getWidth();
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

    private static final boolean fitWrappedTextSize$fits(TextView textView, float f, ConeSortingView coneSortingView, float f2, float f3, Integer num, float f4) {
        textView.setTextSize(0, f4);
        Paint.FontMetrics fontMetrics = textView.getPaint().getFontMetrics();
        textView.setLineSpacing(Math.max(0.0f, (f * coneSortingView.designScale) - (fontMetrics.descent - fontMetrics.ascent)), 1.0f);
        textView.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, (int) f2), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        Layout layout = textView.getLayout();
        return ((float) textView.getMeasuredHeight()) <= f3 && (num == null || (layout != null ? layout.getLineCount() : textView.getLineCount()) <= num.intValue());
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

    public final MinigameSoundPlayer sound() {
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

    private final List<List<ConeColor>> newSolvedBoard() {
        List[] listArr = new List[5];
        ArrayList arrayList = new ArrayList(4);
        for (int i = 0; i < 4; i++) {
            arrayList.add(ConeColor.RED);
        }
        listArr[0] = arrayList;
        ArrayList arrayList2 = new ArrayList(4);
        for (int i2 = 0; i2 < 4; i2++) {
            arrayList2.add(ConeColor.BLUE);
        }
        listArr[1] = arrayList2;
        ArrayList arrayList3 = new ArrayList(4);
        for (int i3 = 0; i3 < 4; i3++) {
            arrayList3.add(ConeColor.GREEN);
        }
        listArr[2] = arrayList3;
        ArrayList arrayList4 = new ArrayList(4);
        for (int i4 = 0; i4 < 4; i4++) {
            arrayList4.add(ConeColor.ORANGE);
        }
        listArr[3] = arrayList4;
        listArr[4] = new ArrayList();
        return CollectionsKt.mutableListOf(listArr);
    }

    private final List<List<ConeColor>> generateBoard() {
        Random.Default r0 = Random.Default;
        for (int i = 0; i < 240; i++) {
            ConeColor[] values = ConeColor.values();
            ArrayList arrayList = new ArrayList();
            for (ConeColor coneColor : values) {
                ArrayList arrayList2 = new ArrayList(4);
                for (int i2 = 0; i2 < 4; i2++) {
                    arrayList2.add(coneColor);
                }
                CollectionsKt.addAll(arrayList, arrayList2);
            }
            List mutableList = CollectionsKt.toMutableList((Collection) arrayList);
            CollectionsKt.shuffle(mutableList, r0);
            List<List> chunked = CollectionsKt.chunked(mutableList, 4);
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(chunked, 10));
            for (List list : chunked) {
                arrayList3.add(CollectionsKt.toMutableList((Collection) list));
            }
            List<List<ConeColor>> mutableList2 = CollectionsKt.toMutableList((Collection) arrayList3);
            mutableList2.add(new ArrayList());
            if (isInitialShape(mutableList2) && completedStackCount(mutableList2) <= 1) {
                return mutableList2;
            }
        }
        List<List<ConeColor>> mutableListOf = CollectionsKt.mutableListOf(CollectionsKt.mutableListOf(ConeColor.RED, ConeColor.BLUE, ConeColor.GREEN, ConeColor.ORANGE), CollectionsKt.mutableListOf(ConeColor.BLUE, ConeColor.GREEN, ConeColor.ORANGE, ConeColor.RED), CollectionsKt.mutableListOf(ConeColor.GREEN, ConeColor.ORANGE, ConeColor.RED, ConeColor.BLUE), CollectionsKt.mutableListOf(ConeColor.ORANGE, ConeColor.RED, ConeColor.BLUE, ConeColor.GREEN), new ArrayList());
        if (!isInitialShape(mutableListOf)) {
            throw new IllegalStateException("Check failed.");
        }
        if (completedStackCount(mutableListOf) <= 1) {
            return mutableListOf;
        }
        throw new IllegalStateException("Check failed.");
    }

    private final boolean isInitialShape(List<? extends List<? extends ConeColor>> list) {
        if (list.size() == 5) {
            List<List> take = CollectionsKt.take(list, 4);
            if (!(take instanceof Collection) || !take.isEmpty()) {
                for (List list2 : take) {
                    if (list2.size() != 4) {
                        return false;
                    }
                }
            }
            return list.get(4).isEmpty();
        }
        return false;
    }

    public final int completedStackCount(List<? extends List<? extends ConeColor>> list) {
        List<? extends List<? extends ConeColor>> list2 = list;
        int i = 0;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return 0;
        }
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            List list3 = (List) it.next();
            if (list3.size() == 4 && CollectionsKt.distinct(list3).size() == 1 && (i = i + 1) < 0) {
                CollectionsKt.throwCountOverflow();
            }
        }
        return i;
    }

    private final boolean canMove(int i, int i2, List<? extends List<? extends ConeColor>> list) {
        if (i < 0 || i >= list.size() || i2 < 0 || i2 >= list.size() || i == i2) {
            return false;
        }
        return !list.get(i).isEmpty() && list.get(i2).size() < 4;
    }

    private final boolean isCompleted(List<? extends List<? extends ConeColor>> list) {
        int i;
        int i2;
        List<? extends List<? extends ConeColor>> list2 = list;
        boolean z = list2 instanceof Collection;
        if (z && list2.isEmpty()) {
            i = 0;
        } else {
            Iterator<T> it = list2.iterator();
            i = 0;
            while (it.hasNext()) {
                List list3 = (List) it.next();
                if (list3.size() == 4 && CollectionsKt.distinct(list3).size() == 1 && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        if (i == 4) {
            if (z && list2.isEmpty()) {
                i2 = 0;
            } else {
                Iterator<T> it2 = list2.iterator();
                i2 = 0;
                while (it2.hasNext()) {
                    if (((List) it2.next()).isEmpty() && (i2 = i2 + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            if (i2 == 1) {
                return true;
            }
        }
        return false;
    }

    public final boolean isCompleted() {
        return isCompleted(this.boardState);
    }

    public final boolean hasLegalMove(List<? extends List<? extends ConeColor>> list) {
        List<? extends List<? extends ConeColor>> list2 = list;
        int size = list2.size();
        for (int i = 0; i < size; i++) {
            int size2 = list2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                if (canMove(i, i2, list)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int coneDrawableRes(ConeColor coneColor) {
        int i = WhenMappings.$EnumSwitchMapping$0[coneColor.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    return this.config.getAssets().getOrangeConeRes();
                }
                return this.config.getAssets().getGreenConeRes();
            }
            return this.config.getAssets().getBlueConeRes();
        }
        return this.config.getAssets().getRedConeRes();
    }

    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u0012J\u0016\u0010!\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\u0012J\u0006\u0010$\u001a\u00020\u001dJ\u0016\u0010%\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u0012J\u0006\u0010&\u001a\u00020\u001dJ\u000e\u0010'\u001a\u00020\u001d2\u0006\u0010(\u001a\u00020\u0019J\u0006\u0010)\u001a\u00020\u001dJ\u0010\u0010*\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020,H\u0014J0\u0010-\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020,2\u0006\u0010.\u001a\u00020\u000b2\u0006\u0010/\u001a\u00020\u00122\u0006\u00100\u001a\u00020\u00122\u0006\u00101\u001a\u00020\u0012H\u0002J@\u00102\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020,2\u0006\u0010/\u001a\u00020\u00122\u0006\u00103\u001a\u00020\u00122\u0006\u00104\u001a\u00020\u00122\u0006\u00105\u001a\u00020\u00122\u0006\u00106\u001a\u00020\u00122\u0006\u00107\u001a\u00020\u0012H\u0002J \u00108\u001a\u00020\u00122\u0006\u00109\u001a\u00020\u00122\u0006\u0010:\u001a\u00020\u00122\u0006\u0010#\u001a\u00020\u0012H\u0002J\u0010\u0010;\u001a\u00020\u00122\u0006\u0010<\u001a\u00020\u0012H\u0002R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00070\u00070\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006="}, d2 = {"Lcom/arizonagames/feature/minigames/conesorting/ConeSortingView$ConeBoardCanvas;", "Landroid/view/View;", "context", "Landroid/content/Context;", "<init>", "(Lcom/arizonagames/feature/minigames/conesorting/ConeSortingView;Landroid/content/Context;)V", "rodBitmap", "Landroid/graphics/Bitmap;", "kotlin.jvm.PlatformType", "coneBitmaps", "", "Lcom/arizonagames/feature/minigames/conesorting/ConeSortingView$ConeColor;", "bitmapPaint", "Landroid/graphics/Paint;", "outlinePaint", "flashPaint", "guidePaint", "geometryX", "", "geometryY", "geometryScale", "animationMove", "Lcom/arizonagames/feature/minigames/conesorting/ConeSortingView$PendingMove;", "animationFraction", "flashPole", "", "guideCursorX", "guideCursorY", "setGeometry", "", "x", "y", "scale", "setMoveAnimation", "move", "fraction", "clearTransientState", "setGuideCursor", "clearGuideCursor", "setFlash", FirebaseAnalytics.Param.INDEX, "clearFlash", "onDraw", "canvas", "Landroid/graphics/Canvas;", "drawCone", "color", "centerX", "centerY", "size", "drawRodThroughConeHole", "coneTop", "coneSize", "rodTop", "rodWidth", "poleBottom", "lerp", TtmlNode.START, TtmlNode.END, "smoothStep", "value", "cone-sorting"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private final class ConeBoardCanvas extends View {
        private float animationFraction;
        private PendingMove animationMove;
        private final Paint bitmapPaint;
        private final Map<ConeColor, Bitmap> coneBitmaps;
        private final Paint flashPaint;
        private int flashPole;
        private float geometryScale;
        private float geometryX;
        private float geometryY;
        private float guideCursorX;
        private float guideCursorY;
        private final Paint guidePaint;
        private final Paint outlinePaint;
        private final Bitmap rodBitmap;
        final ConeSortingView this$0;

        private final float lerp(float f, float f2, float f3) {
            return f + ((f2 - f) * f3);
        }

        public ConeBoardCanvas(ConeSortingView coneSortingView, Context context) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            this.this$0 = coneSortingView;
            this.rodBitmap = BitmapFactory.decodeResource(getResources(), coneSortingView.config.getAssets().getRodRes());
            ConeColor[] values = ConeColor.values();
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(values.length), 16));
            for (ConeColor coneColor : values) {
                linkedHashMap.put(coneColor, BitmapFactory.decodeResource(getResources(), coneSortingView.coneDrawableRes(coneColor)));
            }
            this.coneBitmaps = linkedHashMap;
            this.bitmapPaint = new Paint(3);
            Paint paint = new Paint(1);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(8.0f);
            this.outlinePaint = paint;
            Paint paint2 = new Paint(1);
            paint2.setStyle(Paint.Style.FILL);
            paint2.setColor(Color.argb(60, 255, 60, 70));
            this.flashPaint = paint2;
            Paint paint3 = new Paint(1);
            ConeSortingView coneSortingView2 = this.this$0;
            paint3.setStyle(Paint.Style.STROKE);
            paint3.setColor(coneSortingView2.config.getAppearance().getAccentColor());
            paint3.setStrokeWidth(3.0f);
            paint3.setPathEffect(new DashPathEffect(new float[]{12.0f, 10.0f}, 0.0f));
            this.guidePaint = paint3;
            this.geometryScale = 1.0f;
            this.flashPole = -1;
            this.guideCursorX = Float.NaN;
            this.guideCursorY = Float.NaN;
        }

        public final void setGeometry(float f, float f2, float f3) {
            this.geometryX = f;
            this.geometryY = f2;
            this.geometryScale = f3;
            invalidate();
        }

        public final void setMoveAnimation(PendingMove move, float f) {
            Intrinsics.checkNotNullParameter(move, "move");
            this.animationMove = move;
            this.animationFraction = f;
            invalidate();
        }

        public final void clearTransientState() {
            this.animationMove = null;
            this.animationFraction = 0.0f;
            this.flashPole = -1;
            clearGuideCursor();
            invalidate();
        }

        public final void setGuideCursor(float f, float f2) {
            this.guideCursorX = f;
            this.guideCursorY = f2;
            invalidate();
        }

        public final void clearGuideCursor() {
            this.guideCursorX = Float.NaN;
            this.guideCursorY = Float.NaN;
            invalidate();
        }

        public final void setFlash(int i) {
            this.flashPole = i;
            invalidate();
        }

        public final void clearFlash() {
            this.flashPole = -1;
            invalidate();
        }

        @Override
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        protected void onDraw(android.graphics.Canvas r27) {
            /*
                Method dump skipped, instructions count: 980
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.arizonagames.feature.minigames.conesorting.ConeSortingView.ConeBoardCanvas.onDraw(android.graphics.Canvas):void");
        }

        private final void drawCone(Canvas canvas, ConeColor coneColor, float f, float f2, float f3) {
            Bitmap bitmap = this.coneBitmaps.get(coneColor);
            if (bitmap == null) {
                return;
            }
            float f4 = f3 / 2.0f;
            canvas.drawBitmap(bitmap, (Rect) null, new RectF(f - f4, f2 - f4, f + f4, f2 + f4), this.bitmapPaint);
        }

        private final void drawRodThroughConeHole(Canvas canvas, float f, float f2, float f3, float f4, float f5, float f6) {
            float holeCenterFraction = f2 + (this.this$0.config.getAssets().getHoleCenterFraction() * f3);
            float holeRadiusXFraction = this.this$0.config.getAssets().getHoleRadiusXFraction() * f3;
            float holeRadiusYFraction = f3 * this.this$0.config.getAssets().getHoleRadiusYFraction();
            RectF rectF = new RectF(f - holeRadiusXFraction, holeCenterFraction - holeRadiusYFraction, holeRadiusXFraction + f, holeCenterFraction + holeRadiusYFraction);
            Path path = new Path();
            path.addOval(rectF, Path.Direction.CW);
            float f7 = f5 / 2.0f;
            RectF rectF2 = new RectF(f - f7, f4, f + f7, f6);
            int save = canvas.save();
            canvas.clipPath(path);
            canvas.drawBitmap(this.rodBitmap, (Rect) null, rectF2, this.bitmapPaint);
            canvas.restoreToCount(save);
        }

        private final float smoothStep(float f) {
            float coerceIn = RangesKt.coerceIn(f, 0.0f, 1.0f);
            return coerceIn * coerceIn * (3.0f - (coerceIn * 2.0f));
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/arizonagames/feature/minigames/conesorting/ConeSortingView$Companion;", "", "<init>", "()V", "DESIGN_WIDTH", "", "DESIGN_HEIGHT", "POLE_COUNT", "", "COLOR_COUNT", "CAPACITY", "MAX_GENERATION_ATTEMPTS", "MOVE_DURATION_MS", "", "ROD_VISIBLE_TOP_FRACTION", "LIFT_PHASE_END", "LOWER_PHASE_START", "INVALID_MOVE_FLASH_MS", "NO_MOVES_NOTICE_MS", "cone-sorting"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

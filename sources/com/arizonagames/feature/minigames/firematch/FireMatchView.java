package com.arizonagames.feature.minigames.firematch;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.runtime.ComposerKt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.GravityCompat;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.arizona.launcher.updater.archive.download.ArchiveResumableHttpEngine;
import com.arizonagames.feature.minigames.firematch.FireMatchBoardLogic;
import com.arizonagames.feature.minigames.firematch.FireMatchView;
import com.google.android.material.navigation.NavigationBarView;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import ru.mrlargha.commonui.minigames.Minigame;
import ru.mrlargha.commonui.utils.MinigameSoundPlayer;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
@Metadata(d1 = {"\u0000Ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0007\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\t\n\u0002\b\u000b\u0018\u0000 Ä\u00012\u00020\u00012\u00020\u0002:\f¿\u0001À\u0001Á\u0001Â\u0001Ã\u0001Ä\u0001BC\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u001a\u0002\b\u000f¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010h\u001a\u00020\u0017H\u0016J\b\u0010i\u001a\u00020\u0017H\u0016J\b\u0010j\u001a\u00020\u0017H\u0016J\b\u0010k\u001a\u00020\u0017H\u0014J\b\u0010l\u001a\u00020\u0017H\u0014J\u0010\u0010m\u001a\u00020\u00172\u0006\u0010n\u001a\u00020\fH\u0014J\u0018\u0010o\u001a\u00020\u00172\u0006\u0010p\u001a\u00020\u00112\u0006\u0010n\u001a\u00020\fH\u0014J\u0010\u0010q\u001a\u00020\u00162\u0006\u0010r\u001a\u00020sH\u0016J\u0018\u0010t\u001a\u00020\u00172\u0006\u0010u\u001a\u00020\f2\u0006\u0010v\u001a\u00020\fH\u0014J \u0010w\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010x\u001a\u00020\f2\u0006\u0010y\u001a\u00020\fH\u0002J(\u0010z\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010{\u001a\u00020N2\u0006\u0010x\u001a\u00020N2\u0006\u0010y\u001a\u00020NH\u0002J\u0010\u0010|\u001a\u00020\u00172\u0006\u0010{\u001a\u00020NH\u0002J\u0018\u0010}\u001a\u00020\u00172\u0006\u0010{\u001a\u00020N2\u0006\u0010~\u001a\u00020NH\u0002J=\u0010\u007f\u001a\u00020N2\u0006\u0010\u0010\u001a\u0002052\u0006\u0010{\u001a\u00020N2\u0007\u0010\u0080\u0001\u001a\u00020N2\u0007\u0010\u0081\u0001\u001a\u00020N2\u000b\b\u0002\u0010\u0082\u0001\u001a\u0004\u0018\u00010NH\u0002¢\u0006\u0003\u0010\u0083\u0001J\u0019\u0010\u0084\u0001\u001a\u00020\u00172\u0006\u0010x\u001a\u00020\f2\u0006\u0010{\u001a\u00020NH\u0002J6\u0010\u0085\u0001\u001a\u00020\u00172\u0007\u0010\u0086\u0001\u001a\u00020\u00162\u0007\u0010\u0087\u0001\u001a\u00020\f2\u0007\u0010\u0088\u0001\u001a\u00020\f2\u0007\u0010\u0089\u0001\u001a\u00020\f2\u0007\u0010\u008a\u0001\u001a\u00020\fH\u0014J\u0011\u0010\u008b\u0001\u001a\u00020\u00172\u0006\u0010{\u001a\u00020NH\u0002J\u0012\u0010\u008c\u0001\u001a\u0002052\u0007\u0010\u008d\u0001\u001a\u00020\u0016H\u0002J\u0016\u0010\u008e\u0001\u001a\u00020\u0017*\u0002052\u0007\u0010\u008f\u0001\u001a\u00020NH\u0002J\t\u0010\u0090\u0001\u001a\u00020NH\u0002J\u001a\u0010\u0091\u0001\u001a\u00030\u0092\u00012\u0006\u0010x\u001a\u00020\f2\u0006\u0010y\u001a\u00020\fH\u0002J\u0012\u0010\u0093\u0001\u001a\u00020\f2\u0007\u0010\u0094\u0001\u001a\u00020\fH\u0002JY\u0010\u0095\u0001\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\u00112\u0007\u0010\u0096\u0001\u001a\u00020N2\u0007\u0010\u0097\u0001\u001a\u00020N2\u0006\u0010{\u001a\u00020N2\u0007\u0010\u0098\u0001\u001a\u00020N2\u0007\u0010\u0099\u0001\u001a\u00020N2\u0006\u0010x\u001a\u00020N2\u0006\u0010y\u001a\u00020N2\n\b\u0002\u0010\u009a\u0001\u001a\u00030\u009b\u0001H\u0002JM\u0010\u009c\u0001\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\u00112\u0007\u0010\u009d\u0001\u001a\u00020\f2\u0007\u0010\u009e\u0001\u001a\u00020\f2\u0006\u0010{\u001a\u00020N2\u0007\u0010\u009f\u0001\u001a\u00020N2\u0007\u0010\u0099\u0001\u001a\u00020N2\u0006\u0010x\u001a\u00020N2\u0006\u0010y\u001a\u00020NH\u0002J5\u0010 \u0001\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010¡\u0001\u001a\u00030\u0092\u00012\u0006\u0010{\u001a\u00020N2\u0007\u0010\u0080\u0001\u001a\u00020N2\u0007\u0010¢\u0001\u001a\u00020NH\u0002J\u001a\u0010£\u0001\u001a\u00020\f2\u0007\u0010¤\u0001\u001a\u00020N2\u0006\u0010{\u001a\u00020NH\u0002J\t\u0010¥\u0001\u001a\u00020\u0017H\u0002J\u001b\u0010¦\u0001\u001a\u00020\u00172\u0007\u0010§\u0001\u001a\u00020\f2\u0007\u0010¨\u0001\u001a\u00020\fH\u0002J\u001b\u0010©\u0001\u001a\u00020\u00172\u0007\u0010§\u0001\u001a\u00020\f2\u0007\u0010¨\u0001\u001a\u00020\fH\u0002J\u0013\u0010ª\u0001\u001a\u00020\u00172\b\u0010«\u0001\u001a\u00030¬\u0001H\u0002J\t\u0010\u00ad\u0001\u001a\u00020\u0017H\u0002J\t\u0010®\u0001\u001a\u00020\u0017H\u0002J\t\u0010¯\u0001\u001a\u00020\u0017H\u0002J\t\u0010°\u0001\u001a\u00020\u0017H\u0002J\t\u0010±\u0001\u001a\u00020\u0017H\u0002J\t\u0010²\u0001\u001a\u00020\u0017H\u0002J\t\u0010³\u0001\u001a\u00020\u0017H\u0002J\t\u0010´\u0001\u001a\u00020\u0016H\u0002J\t\u0010µ\u0001\u001a\u00020\u0017H\u0002JI\u0010¶\u0001\u001a\u00020\u00172\u0007\u0010·\u0001\u001a\u00020N2\u0007\u0010¸\u0001\u001a\u00020N2\b\u0010¹\u0001\u001a\u00030º\u00012\u0013\u0010»\u0001\u001a\u000e\u0012\u0004\u0012\u00020N\u0012\u0004\u0012\u00020\u00170\u00152\r\u0010¼\u0001\u001a\b\u0012\u0004\u0012\u00020\u00170\u001dH\u0002J\t\u0010½\u0001\u001a\u00020\u0017H\u0002J\u001b\u0010¾\u0001\u001a\u00020\u00162\u0007\u0010§\u0001\u001a\u00020\f2\u0007\u0010¨\u0001\u001a\u00020\fH\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R(\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0015X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u001dX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u000e\u0010\"\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010$\u001a\u00060%j\u0002`&X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010'\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010)\u001a\u00020*8F¢\u0006\u0006\u001a\u0004\b+\u0010,R\u000e\u0010-\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010/\u001a\u0004\u0018\u000100X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u00101\u001a\u0004\u0018\u000100X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u00102\u001a\u000603R\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u000205X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u000207X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u000205X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u000205X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u000205X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u000205X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020?X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u000207X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u000205X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020NX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020NX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020NX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020NX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020NX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020NX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020NX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010U\u001a\u00020NX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u00020NX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u00020NX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010X\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010[\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010^\u001a\u0004\u0018\u00010_X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010`\u001a\u0004\u0018\u00010aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010c\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010d\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010e\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010f\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010g\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006Å\u0001"}, d2 = {"Lcom/arizonagames/feature/minigames/firematch/FireMatchView;", "Landroid/widget/FrameLayout;", "Lru/mrlargha/commonui/minigames/Minigame;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "config", "Lcom/arizonagames/feature/minigames/firematch/FireMatchConfig;", "sharedSoundPlayer", "Lru/mrlargha/commonui/utils/MinigameSoundPlayer;", "seed", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;Lcom/arizonagames/feature/minigames/firematch/FireMatchConfig;Lru/mrlargha/commonui/utils/MinigameSoundPlayer;Ljava/lang/Integer;)V", "Lkotlin/jvm/JvmOverloads;", "view", "Landroid/view/View;", "getView", "()Landroid/view/View;", "onFinished", "Lkotlin/Function1;", "", "", "getOnFinished", "()Lkotlin/jvm/functions/Function1;", "setOnFinished", "(Lkotlin/jvm/functions/Function1;)V", "onCloseRequested", "Lkotlin/Function0;", "getOnCloseRequested", "()Lkotlin/jvm/functions/Function0;", "setOnCloseRequested", "(Lkotlin/jvm/functions/Function0;)V", "boardLogic", "Lcom/arizonagames/feature/minigames/firematch/FireMatchBoardLogic;", "moveLog", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "isSeeded", "()Z", "moves", "", "getMoves", "()Ljava/lang/String;", "backgroundImage", "Landroid/widget/ImageView;", "headingTypeface", "Landroid/graphics/Typeface;", "regularTypeface", "boardView", "Lcom/arizonagames/feature/minigames/firematch/FireMatchView$FireMatchBoardView;", "titleView", "Landroid/widget/TextView;", "instructionCard", "Lru/mrlargha/commonui/utils/ui/CustomCardView;", "instructionText", "instructionIcon", "noticeView", "scoreLabel", "scoreView", "scoreIcon", "scoreProgress", "Lcom/arizonagames/feature/minigames/firematch/FireMatchView$ScoreProgressView;", "controlHintCard", "controlHintIcon", "controlHintView", "closeGroup", "closeButton", "safeInsetLeft", "safeInsetTop", "safeInsetRight", "safeInsetBottom", "boardLeftPx", "boardTopPx", "boardWidthPx", "boardHeightPx", "titleWidthDesign", "", "titleHeightDesign", "instructionTopDesign", "instructionTextHeightDesign", "instructionCardHeightDesign", "scoreLabelHeightDesign", "scoreHeightDesign", "scoreTextWidthDesign", "controlHintTextHeightDesign", "controlHintCardHeightDesign", FirebaseAnalytics.Param.SCORE, "paused", "finished", "completionPending", "callbackSent", "generation", "activeAnimator", "Landroid/animation/ValueAnimator;", "noticeRunnable", "Ljava/lang/Runnable;", "cascadeSteps", "lifecycleReady", "attachedToWindow", "windowVisible", "manuallyPaused", "soundPlayer", "restart", "pauseGame", "resumeGame", "onAttachedToWindow", "onDetachedFromWindow", "onWindowVisibilityChanged", "visibility", "onVisibilityChanged", "changedView", "dispatchKeyEvent", "event", "Landroid/view/KeyEvent;", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "measureExact", "width", "height", "measureDesign", "scale", "measureInstruction", "measureChromeTypography", "availableChromeWidthDesign", "measureNaturalHeight", "widthDesign", "minHeightDesign", "maxHeightDesign", "(Landroid/widget/TextView;FFFLjava/lang/Float;)F", "updateScoreMetrics", "onLayout", "changed", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "configureTypography", "styledText", "heading", "setTextSizePx", "size", "titleTextSizePx", "calculateBoardRect", "Lcom/arizonagames/feature/minigames/firematch/FireMatchView$BoardRect;", "accentWithAlpha", "alpha", "layoutDesign", "originX", "originY", "x", "y", "parent", "Landroid/view/ViewGroup;", "layoutViewportRight", "viewportWidth", "safeRight", "rightMarginDesign", "layoutCenteredOnBoard", "boardRect", "heightDesign", "scaled", "value", "updateScore", "beginSwap", "first", "second", "logMove", "beginMatch", "matches", "Lcom/arizonagames/feature/minigames/firematch/FireMatchBoardLogic$MatchResult;", "continueCascade", "endCascadeAfterBound", "finishAttempt", "settleWithoutAnimation", "showNoMovesNotice", "cancelNotice", "refreshLifecycleState", "canDeliverCompletion", "pauseForLifecycle", "animate", "from", TypedValues.TransitionType.S_TO, TypedValues.TransitionType.S_DURATION, "", "onUpdate", "onEnd", "cancelAnimator", "areAdjacent", "BoardRect", "Phase", "ScorePopup", "FireMatchBoardView", "ScoreProgressView", "Companion", "fire-match"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class FireMatchView extends FrameLayout implements Minigame {
    private static final float BOARD_LAYOUT_SIZE = 1024.0f;
    private static final float BOARD_LAYOUT_X = 448.0f;
    private static final float BOARD_LAYOUT_Y = 28.0f;
    private static final float CELL_INSET = 4.0f;
    private static final float CELL_SIZE = 120.0f;
    private static final float CELL_STEP = 128.0f;
    private static final float CLOSE_RIGHT_MARGIN = 41.0f;
    public static final Companion Companion = new Companion(null);
    private static final float DESIGN_BOARD_SIZE = 1024.0f;
    private static final float DESIGN_HEIGHT = 1080.0f;
    private static final float DESIGN_WIDTH = 1920.0f;
    private static final long FALL_DURATION = 180;
    private static final long HIGHLIGHT_DURATION = 180;
    private static final float INSTRUCTION_DEFAULT_TOP = 184.0f;
    private static final float INSTRUCTION_TEXT_WIDTH_DESIGN = 268.0f;
    private static final long NOTICE_DURATION = 1500;
    private static final float SCORE_ICON_SIZE = 72.0f;
    private static final float SCORE_MIN_TEXT_WIDTH = 239.0f;
    private static final long SCORE_POPUP_DURATION = 800;
    private static final long SCORE_POPUP_FRAME_DELAY = 16;
    private static final float SCORE_POPUP_RISE = 56.0f;
    private static final float SCORE_POPUP_TEXT_SIZE = 64.0f;
    private static final float SCORE_RIGHT_MARGIN = 37.0f;
    private static final float SCORE_TEXT_OFFSET_X = 88.0f;
    private static final float SCORE_TEXT_PADDING = 16.0f;
    private static final long SWAP_DURATION = 200;
    private static final float TITLE_DEFAULT_WIDTH = 320.0f;
    private static final float TITLE_LEFT_DESIGN = 48.0f;
    private static final float TITLE_SCORE_GAP = 32.0f;
    private static final float TITLE_TEXT_EDGE_PADDING = 16.0f;
    private static final float TITLE_TOP_DESIGN = 48.0f;
    private static final float TITLE_TO_INSTRUCTION_GAP = 16.0f;
    private ValueAnimator activeAnimator;
    private boolean attachedToWindow;
    private final ImageView backgroundImage;
    private int boardHeightPx;
    private int boardLeftPx;
    private final FireMatchBoardLogic boardLogic;
    private int boardTopPx;
    private final FireMatchBoardView boardView;
    private int boardWidthPx;
    private boolean callbackSent;
    private int cascadeSteps;
    private final ImageView closeButton;
    private final FrameLayout closeGroup;
    private boolean completionPending;
    private final FireMatchConfig config;
    private final CustomCardView controlHintCard;
    private float controlHintCardHeightDesign;
    private final ImageView controlHintIcon;
    private float controlHintTextHeightDesign;
    private final TextView controlHintView;
    private boolean finished;
    private int generation;
    private final Typeface headingTypeface;
    private final CustomCardView instructionCard;
    private float instructionCardHeightDesign;
    private final ImageView instructionIcon;
    private final TextView instructionText;
    private float instructionTextHeightDesign;
    private float instructionTopDesign;
    private final boolean isSeeded;
    private boolean lifecycleReady;
    private boolean manuallyPaused;
    private final StringBuilder moveLog;
    private Runnable noticeRunnable;
    private final TextView noticeView;
    private Function0<Unit> onCloseRequested;
    private Function1<? super Boolean, Unit> onFinished;
    private boolean paused;
    private final Typeface regularTypeface;
    private int safeInsetBottom;
    private int safeInsetLeft;
    private int safeInsetRight;
    private int safeInsetTop;
    private int score;
    private float scoreHeightDesign;
    private final ImageView scoreIcon;
    private final TextView scoreLabel;
    private float scoreLabelHeightDesign;
    private final ScoreProgressView scoreProgress;
    private float scoreTextWidthDesign;
    private final TextView scoreView;
    private final MinigameSoundPlayer sharedSoundPlayer;
    private MinigameSoundPlayer soundPlayer;
    private float titleHeightDesign;
    private final TextView titleView;
    private float titleWidthDesign;
    private boolean windowVisible;

    @Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
    public static final class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Phase.values().length];
            try {
                iArr[Phase.SWAP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Phase.HIGHLIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Phase.FALL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Phase.IDLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Phase.FINISHED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public FireMatchView(Context context) {
        this(context, null, null, null, null, 30, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public FireMatchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, null, null, null, 28, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public FireMatchView(Context context, AttributeSet attributeSet, FireMatchConfig config) {
        this(context, attributeSet, config, null, null, 24, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
    }

    public FireMatchView(Context context, AttributeSet attributeSet, FireMatchConfig config, MinigameSoundPlayer minigameSoundPlayer) {
        this(context, attributeSet, config, minigameSoundPlayer, null, 16, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
    }

    private final int scaled(float f, float f2) {
        return (int) (f * f2);
    }

    public FireMatchView(Context context, AttributeSet attributeSet, FireMatchConfig config, MinigameSoundPlayer minigameSoundPlayer, Integer num) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        this.config = config;
        this.sharedSoundPlayer = minigameSoundPlayer;
        this.boardLogic = new FireMatchBoardLogic(null, config.getBaseLineScore(), config.getExtraItemScore(), config.getAssets().getTileRes().size(), num, 1, null);
        this.moveLog = new StringBuilder();
        this.isSeeded = num != null;
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        imageView.setImageResource(config.getAppearance().getBackgroundRes());
        imageView.setImportantForAccessibility(2);
        this.backgroundImage = imageView;
        this.headingTypeface = ResourcesCompat.getFont(context, ru.mrlargha.commonui.R.font.heading_now_66_bold);
        this.regularTypeface = ResourcesCompat.getFont(context, ru.mrlargha.commonui.R.font.heading_now_64_regular);
        FireMatchBoardView fireMatchBoardView = new FireMatchBoardView(this, context);
        this.boardView = fireMatchBoardView;
        TextView styledText = styledText(true);
        styledText.setText(context.getString(config.getAppearance().getTitleRes()));
        styledText.setGravity(GravityCompat.START);
        this.titleView = styledText;
        CustomCardView customCardView = new CustomCardView(context, null);
        customCardView.setCorners(10.0f);
        customCardView.setBackground(Color.argb(166, 0, 0, 0));
        customCardView.setImportantForAccessibility(1);
        customCardView.setContentDescription(context.getString(R.string.fire_match_info));
        this.instructionCard = customCardView;
        TextView styledText2 = styledText(false);
        styledText2.setText(context.getString(config.getAppearance().getInstructionRes(), 3, Integer.valueOf(config.getBaseLineScore()), Integer.valueOf(config.getExtraItemScore())));
        styledText2.setGravity(NavigationBarView.ITEM_GRAVITY_START_CENTER);
        this.instructionText = styledText2;
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(R.drawable.fire_match_info);
        imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView2.setImportantForAccessibility(2);
        this.instructionIcon = imageView2;
        TextView styledText3 = styledText(false);
        styledText3.setText(context.getString(R.string.fire_match_no_moves));
        styledText3.setGravity(17);
        styledText3.setTextColor(Color.rgb(197, 200, (int) ComposerKt.providerMapsKey));
        styledText3.setVisibility(4);
        this.noticeView = styledText3;
        TextView styledText4 = styledText(true);
        styledText4.setText(context.getString(R.string.fire_match_score_label));
        styledText4.setGravity(GravityCompat.START);
        styledText4.setMaxLines(1);
        this.scoreLabel = styledText4;
        TextView styledText5 = styledText(true);
        styledText5.setGravity(GravityCompat.START);
        styledText5.setTextColor(config.getAppearance().getAccentColor());
        styledText5.setMaxLines(1);
        this.scoreView = styledText5;
        ImageView imageView3 = new ImageView(context);
        imageView3.setImageResource(config.getAssets().getScoreIconRes());
        imageView3.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView3.setImportantForAccessibility(2);
        this.scoreIcon = imageView3;
        ScoreProgressView scoreProgressView = new ScoreProgressView(context, config.getAppearance().getAccentColor());
        this.scoreProgress = scoreProgressView;
        CustomCardView customCardView2 = new CustomCardView(context, null);
        customCardView2.setCorners(6.0f);
        customCardView2.setBackground(Color.argb(190, 0, 0, 0));
        customCardView2.setImportantForAccessibility(1);
        customCardView2.setContentDescription(context.getString(R.string.fire_match_control_hint));
        customCardView2.setVisibility(8);
        this.controlHintCard = customCardView2;
        ImageView imageView4 = new ImageView(context);
        imageView4.setImageResource(R.drawable.fire_match_mouse);
        imageView4.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView4.setImportantForAccessibility(2);
        imageView4.setContentDescription(null);
        this.controlHintIcon = imageView4;
        TextView styledText6 = styledText(false);
        styledText6.setText(context.getString(R.string.fire_match_control_hint));
        styledText6.setGravity(16);
        styledText6.setMaxLines(2);
        styledText6.setImportantForAccessibility(2);
        this.controlHintView = styledText6;
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setContentDescription(context.getString(R.string.fire_match_close));
        frameLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                FireMatchView.closeGroup$lambda$0$0(FireMatchView.this, view);
            }
        });
        frameLayout.setClickable(true);
        frameLayout.setFocusable(true);
        this.closeGroup = frameLayout;
        ImageView imageView5 = new ImageView(context);
        imageView5.setImageResource(R.drawable.fire_match_close);
        imageView5.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView5.setContentDescription(context.getString(R.string.fire_match_close));
        imageView5.setImportantForAccessibility(2);
        this.closeButton = imageView5;
        this.titleWidthDesign = TITLE_DEFAULT_WIDTH;
        this.titleHeightDesign = 96.0f;
        this.instructionTopDesign = INSTRUCTION_DEFAULT_TOP;
        this.instructionTextHeightDesign = 144.0f;
        this.instructionCardHeightDesign = 178.0f;
        this.scoreLabelHeightDesign = 32.0f;
        this.scoreHeightDesign = SCORE_POPUP_TEXT_SIZE;
        this.scoreTextWidthDesign = SCORE_MIN_TEXT_WIDTH;
        this.controlHintTextHeightDesign = 44.0f;
        this.controlHintCardHeightDesign = 60.0f;
        this.soundPlayer = minigameSoundPlayer == null ? new MinigameSoundPlayer() : minigameSoundPlayer;
        setWillNotDraw(false);
        setClipChildren(false);
        addView(imageView);
        addView(fireMatchBoardView);
        addView(styledText);
        addView(customCardView);
        customCardView.addView(imageView2);
        customCardView.addView(styledText2);
        addView(styledText3);
        addView(imageView3);
        addView(styledText4);
        addView(styledText5);
        addView(scoreProgressView);
        addView(customCardView2);
        customCardView2.addView(imageView4);
        customCardView2.addView(styledText6);
        frameLayout.addView(imageView5);
        addView(frameLayout);
        updateScore();
        FireMatchView fireMatchView = this;
        ViewCompat.setOnApplyWindowInsetsListener(fireMatchView, new OnApplyWindowInsetsListener() {
            @Override
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return FireMatchView._init_$lambda$0(FireMatchView.this, view, windowInsetsCompat);
            }
        });
        ViewCompat.requestApplyInsets(fireMatchView);
        this.lifecycleReady = true;
    }

    public FireMatchView(Context context, AttributeSet attributeSet, FireMatchConfig fireMatchConfig, MinigameSoundPlayer minigameSoundPlayer, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Integer num2;
        MinigameSoundPlayer minigameSoundPlayer2;
        AttributeSet attributeSet2;
        FireMatchConfig fireMatchConfig2;
        FireMatchView fireMatchView;
        Context context2;
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        fireMatchConfig = (i & 4) != 0 ? new FireMatchConfig(null, null, 0, 0, 0, 31, null) : fireMatchConfig;
        minigameSoundPlayer = (i & 8) != 0 ? null : minigameSoundPlayer;
        if ((i & 16) != 0) {
            num2 = null;
            fireMatchConfig2 = fireMatchConfig;
            minigameSoundPlayer2 = minigameSoundPlayer;
            context2 = context;
            attributeSet2 = attributeSet;
            fireMatchView = this;
        } else {
            num2 = num;
            minigameSoundPlayer2 = minigameSoundPlayer;
            attributeSet2 = attributeSet;
            fireMatchConfig2 = fireMatchConfig;
            fireMatchView = this;
            context2 = context;
        }
        new FireMatchView(context2, attributeSet2, fireMatchConfig2, minigameSoundPlayer2, num2);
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

    public final boolean isSeeded() {
        return this.isSeeded;
    }

    public final String getMoves() {
        String sb = this.moveLog.toString();
        Intrinsics.checkNotNullExpressionValue(sb, "toString(...)");
        return sb;
    }

    public static final void closeGroup$lambda$0$0(FireMatchView fireMatchView, View view) {
        Function0<Unit> onCloseRequested = fireMatchView.getOnCloseRequested();
        if (onCloseRequested != null) {
            onCloseRequested.invoke();
        }
    }

    static final WindowInsetsCompat _init_$lambda$0(FireMatchView fireMatchView, View view, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        Intrinsics.checkNotNullParameter(insets, "insets");
        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        fireMatchView.safeInsetLeft = insets2.left;
        fireMatchView.safeInsetTop = insets2.top;
        fireMatchView.safeInsetRight = insets2.right;
        fireMatchView.safeInsetBottom = insets2.bottom;
        fireMatchView.requestLayout();
        return insets;
    }

    @Override
    public void restart() {
        this.generation++;
        cancelAnimator();
        cancelNotice();
        this.manuallyPaused = false;
        this.finished = false;
        this.completionPending = false;
        this.callbackSent = false;
        this.score = 0;
        this.cascadeSteps = 0;
        this.moveLog.setLength(0);
        this.boardLogic.resetSeed();
        this.boardView.restart();
        this.noticeView.setVisibility(4);
        updateScore();
        refreshLifecycleState();
    }

    @Override
    public void pauseGame() {
        this.manuallyPaused = true;
        refreshLifecycleState();
    }

    @Override
    public void resumeGame() {
        this.manuallyPaused = false;
        refreshLifecycleState();
    }

    @Override
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.attachedToWindow = true;
        if (this.soundPlayer == null) {
            MinigameSoundPlayer minigameSoundPlayer = this.sharedSoundPlayer;
            if (minigameSoundPlayer == null) {
                minigameSoundPlayer = new MinigameSoundPlayer();
            }
            this.soundPlayer = minigameSoundPlayer;
        }
        this.windowVisible = getWindowVisibility() == 0;
        refreshLifecycleState();
    }

    @Override
    protected void onDetachedFromWindow() {
        MinigameSoundPlayer minigameSoundPlayer;
        this.attachedToWindow = false;
        MinigameSoundPlayer minigameSoundPlayer2 = this.soundPlayer;
        if (minigameSoundPlayer2 != null) {
            minigameSoundPlayer2.stop();
        }
        if (this.sharedSoundPlayer == null && (minigameSoundPlayer = this.soundPlayer) != null) {
            minigameSoundPlayer.release();
        }
        this.soundPlayer = null;
        pauseForLifecycle();
        super.onDetachedFromWindow();
    }

    @Override
    protected void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        this.windowVisible = i == 0;
        refreshLifecycleState();
    }

    @Override
    protected void onVisibilityChanged(View changedView, int i) {
        Intrinsics.checkNotNullParameter(changedView, "changedView");
        super.onVisibilityChanged(changedView, i);
        refreshLifecycleState();
    }

    @Override
    public boolean dispatchKeyEvent(KeyEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getKeyCode() == 111 && event.getAction() == 1) {
            Function0<Unit> onCloseRequested = getOnCloseRequested();
            if (onCloseRequested != null) {
                onCloseRequested.invoke();
            }
            return true;
        }
        return super.dispatchKeyEvent(event);
    }

    @Override
    protected void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        float coerceAtLeast = RangesKt.coerceAtLeast((size - this.safeInsetLeft) - this.safeInsetRight, 1);
        float min = Math.min(coerceAtLeast / 1920.0f, RangesKt.coerceAtLeast((size2 - this.safeInsetTop) - this.safeInsetBottom, 1) / 1080.0f);
        configureTypography(min);
        updateScoreMetrics(size, min);
        measureChromeTypography(min, coerceAtLeast / min);
        BoardRect calculateBoardRect = calculateBoardRect(size, size2);
        this.boardLeftPx = calculateBoardRect.getLeft();
        this.boardTopPx = calculateBoardRect.getTop();
        this.boardWidthPx = calculateBoardRect.getWidth();
        this.boardHeightPx = calculateBoardRect.getHeight();
        measureExact(this.backgroundImage, size, size2);
        measureExact(this.boardView, this.boardWidthPx, this.boardHeightPx);
        measureDesign(this.titleView, min, this.titleWidthDesign, this.titleHeightDesign);
        measureInstruction(min);
        measureDesign(this.instructionIcon, min, 25.0f, 25.0f);
        measureDesign(this.noticeView, min, 600.0f, SCORE_POPUP_TEXT_SIZE);
        measureDesign(this.scoreIcon, min, 72.0f, 72.0f);
        measureDesign(this.scoreLabel, min, this.scoreTextWidthDesign, this.scoreLabelHeightDesign);
        measureDesign(this.scoreView, min, this.scoreTextWidthDesign, this.scoreHeightDesign);
        measureDesign(this.scoreProgress, min, this.scoreTextWidthDesign, 6.0f);
        measureDesign(this.controlHintCard, min, 332.0f, this.controlHintCardHeightDesign);
        measureDesign(this.controlHintIcon, min, 32.0f, 32.0f);
        measureDesign(this.controlHintView, min, 270.0f, this.controlHintTextHeightDesign);
        measureDesign(this.closeGroup, min, CELL_SIZE, CELL_SIZE);
        measureDesign(this.closeButton, min, CELL_SIZE, CELL_SIZE);
    }

    private final void measureExact(View view, int i, int i2) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(i2, 1073741824));
    }

    private final void measureDesign(View view, float f, float f2, float f3) {
        measureExact(view, scaled(f2, f), scaled(f3, f));
    }

    private final void measureInstruction(float f) {
        int scaled = scaled(INSTRUCTION_TEXT_WIDTH_DESIGN, f);
        this.instructionText.measure(View.MeasureSpec.makeMeasureSpec(scaled, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        int coerceAtLeast = RangesKt.coerceAtLeast(this.instructionText.getMeasuredHeight(), scaled(144.0f, f));
        float f2 = coerceAtLeast / f;
        this.instructionTextHeightDesign = f2;
        this.instructionCardHeightDesign = Math.max(178.0f, f2 + 34.0f);
        this.instructionText.setLayoutParams(new FrameLayout.LayoutParams(scaled, coerceAtLeast));
        this.instructionCard.setLayoutParams(new FrameLayout.LayoutParams(scaled(352.0f, f), scaled(this.instructionCardHeightDesign, f)));
        measureDesign(this.instructionCard, f, 352.0f, this.instructionCardHeightDesign);
        measureExact(this.instructionText, scaled, coerceAtLeast);
    }

    private final void measureChromeTypography(float f, float f2) {
        CharSequence text = this.titleView.getText();
        Float f3 = null;
        String obj = text != null ? text.toString() : null;
        if (obj == null) {
            obj = "";
        }
        Iterator it = StringsKt.split$default((CharSequence) obj, new char[]{'\n'}, false, 0, 6, (Object) null).iterator();
        if (it.hasNext()) {
            float measureText = this.titleView.getPaint().measureText((String) it.next()) / f;
            while (it.hasNext()) {
                measureText = Math.max(measureText, this.titleView.getPaint().measureText((String) it.next()) / f);
            }
            f3 = Float.valueOf(measureText);
        }
        float coerceAtLeast = RangesKt.coerceAtLeast(RangesKt.coerceAtMost((f3 != null ? f3.floatValue() : 0.0f) + 16.0f, RangesKt.coerceAtLeast(Math.min((f2 - 48.0f) - 16.0f, (((f2 - SCORE_RIGHT_MARGIN) - (this.scoreTextWidthDesign + SCORE_TEXT_OFFSET_X)) - 48.0f) - 32.0f), 1.0f)), 1.0f);
        this.titleWidthDesign = coerceAtLeast;
        float measureNaturalHeight$default = measureNaturalHeight$default(this, this.titleView, f, coerceAtLeast, 96.0f, null, 16, null);
        this.titleHeightDesign = measureNaturalHeight$default;
        this.instructionTopDesign = Math.max((float) INSTRUCTION_DEFAULT_TOP, measureNaturalHeight$default + 48.0f + 16.0f);
        this.scoreLabelHeightDesign = measureNaturalHeight$default(this, this.scoreLabel, f, this.scoreTextWidthDesign, 24.0f, null, 16, null);
        this.scoreHeightDesign = measureNaturalHeight$default(this, this.scoreView, f, this.scoreTextWidthDesign, 60.0f, null, 16, null);
        float measureNaturalHeight$default2 = measureNaturalHeight$default(this, this.controlHintView, f, 270.0f, 44.0f, null, 16, null);
        this.controlHintTextHeightDesign = measureNaturalHeight$default2;
        this.controlHintCardHeightDesign = Math.max(60.0f, measureNaturalHeight$default2 + 16.0f);
    }

    static float measureNaturalHeight$default(FireMatchView fireMatchView, TextView textView, float f, float f2, float f3, Float f4, int i, Object obj) {
        if ((i & 16) != 0) {
            f4 = null;
        }
        return fireMatchView.measureNaturalHeight(textView, f, f2, f3, f4);
    }

    private final float measureNaturalHeight(TextView textView, float f, float f2, float f3, Float f4) {
        int scaled = scaled(f2, f);
        textView.measure(View.MeasureSpec.makeMeasureSpec(scaled, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        Integer valueOf = f4 != null ? Integer.valueOf(scaled(f4.floatValue(), f)) : null;
        if (valueOf != null && textView.getMeasuredHeight() > valueOf.intValue()) {
            setTextSizePx(textView, textView.getTextSize() * (valueOf.intValue() / textView.getMeasuredHeight()) * 0.98f);
            textView.measure(View.MeasureSpec.makeMeasureSpec(scaled, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        }
        return Math.max(textView.getMeasuredHeight(), scaled(f3, f)) / f;
    }

    private final void updateScoreMetrics(int i, float f) {
        int scaled = scaled(16.0f, f);
        TextPaint paint = this.scoreLabel.getPaint();
        CharSequence text = this.scoreLabel.getText();
        String obj = text != null ? text.toString() : null;
        if (obj == null) {
            obj = "";
        }
        float measureText = paint.measureText(obj);
        TextPaint paint2 = this.scoreView.getPaint();
        CharSequence text2 = this.scoreView.getText();
        String obj2 = text2 != null ? text2.toString() : null;
        if (obj2 == null) {
            obj2 = "";
        }
        float f2 = scaled;
        float max = Math.max(measureText, paint2.measureText(obj2)) + f2;
        float coerceAtLeast = RangesKt.coerceAtLeast(((i - this.safeInsetLeft) - this.safeInsetRight) - scaled(125.0f, f), 1);
        if (max > coerceAtLeast) {
            float f3 = coerceAtLeast / max;
            TextView textView = this.scoreLabel;
            setTextSizePx(textView, textView.getTextSize() * f3);
            TextView textView2 = this.scoreView;
            setTextSizePx(textView2, textView2.getTextSize() * f3);
        }
        TextPaint paint3 = this.scoreLabel.getPaint();
        CharSequence text3 = this.scoreLabel.getText();
        String obj3 = text3 != null ? text3.toString() : null;
        if (obj3 == null) {
            obj3 = "";
        }
        float measureText2 = paint3.measureText(obj3);
        TextPaint paint4 = this.scoreView.getPaint();
        CharSequence text4 = this.scoreView.getText();
        String obj4 = text4 != null ? text4.toString() : null;
        float max2 = Math.max(measureText2, paint4.measureText(obj4 != null ? obj4 : "")) + f2;
        float f4 = coerceAtLeast / f;
        if (f4 >= SCORE_MIN_TEXT_WIDTH) {
            f4 = RangesKt.coerceAtMost(Math.max((float) SCORE_MIN_TEXT_WIDTH, max2 / f), f4);
        }
        this.scoreTextWidthDesign = f4;
    }

    @Override
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        int i6 = i4 - i2;
        this.backgroundImage.layout(0, 0, i5, i6);
        float min = Math.min(RangesKt.coerceAtLeast((i5 - this.safeInsetLeft) - this.safeInsetRight, 1) / 1920.0f, RangesKt.coerceAtLeast((i6 - this.safeInsetTop) - this.safeInsetBottom, 1) / 1080.0f);
        BoardRect calculateBoardRect = calculateBoardRect(i5, i6);
        this.boardLeftPx = calculateBoardRect.getLeft();
        this.boardTopPx = calculateBoardRect.getTop();
        this.boardWidthPx = calculateBoardRect.getWidth();
        this.boardHeightPx = calculateBoardRect.getHeight();
        float left = calculateBoardRect.getLeft();
        float top = calculateBoardRect.getTop();
        float f = this.safeInsetLeft;
        float f2 = this.safeInsetTop;
        layoutDesign$default(this, this.boardView, left, top, 1.0f, 0.0f, 0.0f, calculateBoardRect.getWidth(), calculateBoardRect.getHeight(), null, 256, null);
        layoutDesign$default(this, this.titleView, f, f2, min, 48.0f, 48.0f, this.titleWidthDesign, this.titleHeightDesign, null, 256, null);
        layoutDesign$default(this, this.instructionCard, f, f2, min, 48.0f, this.instructionTopDesign, 352.0f, this.instructionCardHeightDesign, null, 256, null);
        layoutCenteredOnBoard(this.noticeView, calculateBoardRect, min, 600.0f, SCORE_POPUP_TEXT_SIZE);
        int scaled = (i5 - this.safeInsetRight) - scaled((this.scoreTextWidthDesign + SCORE_TEXT_OFFSET_X) + SCORE_RIGHT_MARGIN, min);
        this.scoreIcon.layout(scaled, this.safeInsetTop + scaled(209.0f, min), scaled(72.0f, min) + scaled, this.safeInsetTop + scaled(281.0f, min));
        int scaled2 = scaled + scaled(SCORE_TEXT_OFFSET_X, min);
        int i7 = this.safeInsetTop;
        float f3 = this.scoreLabelHeightDesign;
        this.scoreLabel.layout(scaled2, this.safeInsetTop + scaled(195.0f - ((this.scoreLabelHeightDesign - 32.0f) / 2.0f), min), scaled(this.scoreTextWidthDesign, min) + scaled2, i7 + scaled((195.0f - ((f3 - 32.0f) / 2.0f)) + f3, min));
        int i8 = this.safeInsetTop;
        float f4 = this.scoreHeightDesign;
        this.scoreView.layout(scaled2, this.safeInsetTop + scaled(231.0f - ((this.scoreHeightDesign - 60.0f) / 2.0f), min), scaled(this.scoreTextWidthDesign, min) + scaled2, i8 + scaled((231.0f - ((f4 - 60.0f) / 2.0f)) + f4, min));
        this.scoreProgress.layout(scaled2, this.safeInsetTop + scaled(299.0f, min), scaled(this.scoreTextWidthDesign, min) + scaled2, this.safeInsetTop + scaled(305.0f, min));
        layoutViewportRight(this.closeGroup, i5, this.safeInsetRight, min, CLOSE_RIGHT_MARGIN, 36.0f, CELL_SIZE, CELL_SIZE);
        this.closeButton.layout(0, 0, this.closeGroup.getWidth(), this.closeGroup.getHeight());
        this.instructionIcon.layout(scaled(17.0f, min), scaled((this.instructionCardHeightDesign - 25.0f) / 2.0f, min), scaled(42.0f, min), scaled((this.instructionCardHeightDesign - 25.0f) / 2.0f, min) + this.instructionIcon.getMeasuredHeight());
        this.instructionText.layout(scaled(54.0f, min), scaled(17.0f, min), scaled(54.0f, min) + this.instructionText.getMeasuredWidth(), scaled(17.0f, min) + this.instructionText.getMeasuredHeight());
    }

    private final void configureTypography(float f) {
        float f2 = getResources().getConfiguration().fontScale;
        setTextSizePx(this.titleView, titleTextSizePx());
        this.titleView.setLineSpacing(0.0f, 1.0f);
        setTextSizePx(this.instructionText, 24.0f * f * f2);
        this.instructionText.setLineSpacing(2.0f * f, 1.04f);
        float f3 = 16.0f * f * f2;
        setTextSizePx(this.noticeView, f3);
        setTextSizePx(this.scoreLabel, 20.0f * f * f2);
        setTextSizePx(this.scoreView, f * 54.0f * f2);
        setTextSizePx(this.controlHintView, f3);
    }

    private final TextView styledText(boolean z) {
        TextView textView = new TextView(getContext());
        textView.setIncludeFontPadding(false);
        textView.setTypeface(z ? this.headingTypeface : this.regularTypeface);
        textView.setTextColor(-1);
        textView.setPadding(0, 0, 0, 0);
        return textView;
    }

    private final void setTextSizePx(TextView textView, float f) {
        textView.setTextSize(0, f);
    }

    private final float titleTextSizePx() {
        return RangesKt.coerceAtLeast(getResources().getDimension(ru.mrlargha.commonui.R.dimen._12sdp) * getResources().getConfiguration().fontScale, 1.0f);
    }

    private final BoardRect calculateBoardRect(int i, int i2) {
        float f = i;
        float f2 = i2;
        float max = Math.max(f / 1920.0f, f2 / 1080.0f);
        float f3 = (f - (max * 1920.0f)) / 2.0f;
        float f4 = (f2 - (max * 1080.0f)) / 2.0f;
        float f5 = (BOARD_LAYOUT_X * max) + f3;
        float f6 = (max * BOARD_LAYOUT_Y) + f4;
        float f7 = f3 + (1472.0f * max);
        float f8 = f4 + (max * 1052.0f);
        float f9 = this.safeInsetLeft;
        float f10 = i - this.safeInsetRight;
        float f11 = this.safeInsetTop;
        float f12 = i2 - this.safeInsetBottom;
        float min = Math.min(RangesKt.coerceAtLeast(f10 - f9, 1.0f) / 1920.0f, RangesKt.coerceAtLeast(f12 - f11, 1.0f) / 1080.0f) * BOARD_LAYOUT_Y;
        float coerceAtMost = RangesKt.coerceAtMost(f11 + min, f12);
        float coerceAtLeast = RangesKt.coerceAtLeast(f12 - min, coerceAtMost);
        float coerceIn = RangesKt.coerceIn(f5, f9, f10);
        float coerceIn2 = RangesKt.coerceIn(f7, f9, f10);
        float coerceIn3 = RangesKt.coerceIn(f6, coerceAtMost, coerceAtLeast);
        float coerceIn4 = RangesKt.coerceIn(f8, coerceAtMost, coerceAtLeast);
        float min2 = Math.min(coerceIn, coerceIn2);
        float coerceAtLeast2 = RangesKt.coerceAtLeast(Math.max(coerceIn, coerceIn2), min2 + 1.0f);
        float min3 = Math.min(coerceIn3, coerceIn4);
        return new BoardRect((int) min2, (int) min3, RangesKt.coerceAtLeast((int) (coerceAtLeast2 - min2), 1), RangesKt.coerceAtLeast((int) (RangesKt.coerceAtLeast(Math.max(coerceIn3, coerceIn4), 1.0f + min3) - min3), 1));
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/arizonagames/feature/minigames/firematch/FireMatchView$BoardRect;", "", TtmlNode.LEFT, "", "top", "width", "height", "<init>", "(IIII)V", "getLeft", "()I", "getTop", "getWidth", "getHeight", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "fire-match"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class BoardRect {
        private final int height;
        private final int left;
        private final int top;
        private final int width;

        public static BoardRect copy$default(BoardRect boardRect, int i, int i2, int i3, int i4, int i5, Object obj) {
            if ((i5 & 1) != 0) {
                i = boardRect.left;
            }
            if ((i5 & 2) != 0) {
                i2 = boardRect.top;
            }
            if ((i5 & 4) != 0) {
                i3 = boardRect.width;
            }
            if ((i5 & 8) != 0) {
                i4 = boardRect.height;
            }
            return boardRect.copy(i, i2, i3, i4);
        }

        public final int component1() {
            return this.left;
        }

        public final int component2() {
            return this.top;
        }

        public final int component3() {
            return this.width;
        }

        public final int component4() {
            return this.height;
        }

        public final BoardRect copy(int i, int i2, int i3, int i4) {
            return new BoardRect(i, i2, i3, i4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof BoardRect) {
                BoardRect boardRect = (BoardRect) obj;
                return this.left == boardRect.left && this.top == boardRect.top && this.width == boardRect.width && this.height == boardRect.height;
            }
            return false;
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.left) * 31) + Integer.hashCode(this.top)) * 31) + Integer.hashCode(this.width)) * 31) + Integer.hashCode(this.height);
        }

        public String toString() {
            int i = this.left;
            int i2 = this.top;
            int i3 = this.width;
            return "BoardRect(left=" + i + ", top=" + i2 + ", width=" + i3 + ", height=" + this.height + ")";
        }

        public BoardRect(int i, int i2, int i3, int i4) {
            this.left = i;
            this.top = i2;
            this.width = i3;
            this.height = i4;
        }

        public final int getLeft() {
            return this.left;
        }

        public final int getTop() {
            return this.top;
        }

        public final int getWidth() {
            return this.width;
        }

        public final int getHeight() {
            return this.height;
        }
    }

    public final int accentWithAlpha(int i) {
        return Color.argb(i, Color.red(this.config.getAppearance().getAccentColor()), Color.green(this.config.getAppearance().getAccentColor()), Color.blue(this.config.getAppearance().getAccentColor()));
    }

    static void layoutDesign$default(FireMatchView fireMatchView, View view, float f, float f2, float f3, float f4, float f5, float f6, float f7, ViewGroup viewGroup, int i, Object obj) {
        fireMatchView.layoutDesign(view, f, f2, f3, f4, f5, f6, f7, (i & 256) != 0 ? fireMatchView : viewGroup);
    }

    private final void layoutDesign(View view, float f, float f2, float f3, float f4, float f5, float f6, float f7, ViewGroup viewGroup) {
        float f8 = f4 * f3;
        int i = (int) (f + f8);
        float f9 = f5 * f3;
        int i2 = (int) (f2 + f9);
        float f10 = (f4 + f6) * f3;
        int i3 = (int) (f + f10);
        float f11 = (f5 + f7) * f3;
        int i4 = (int) (f2 + f11);
        if (viewGroup == this) {
            view.layout(i, i2, i3, i4);
        } else {
            view.layout((int) f8, (int) f9, (int) f10, (int) f11);
        }
    }

    private final void layoutViewportRight(View view, int i, int i2, float f, float f2, float f3, float f4, float f5) {
        int scaled = (i - i2) - scaled(f2 + f4, f);
        int scaled2 = this.safeInsetTop + scaled(f3, f);
        view.layout(scaled, scaled2, scaled(f4, f) + scaled, scaled(f5, f) + scaled2);
    }

    private final void layoutCenteredOnBoard(View view, BoardRect boardRect, float f, float f2, float f3) {
        int scaled = scaled(f2, f);
        int scaled2 = scaled(f3, f);
        float left = boardRect.getLeft() + (boardRect.getWidth() / 2.0f);
        float top = boardRect.getTop() + (boardRect.getHeight() / 2.0f);
        float f4 = scaled / 2.0f;
        float f5 = scaled2 / 2.0f;
        view.layout((int) (left - f4), (int) (top - f5), (int) (left + f4), (int) (top + f5));
    }

    private final void updateScore() {
        int coerceAtMost = RangesKt.coerceAtMost(this.score, this.config.getTargetScore());
        this.scoreView.setText(getContext().getString(R.string.fire_match_score_progress, Integer.valueOf(coerceAtMost), Integer.valueOf(this.config.getTargetScore())));
        this.scoreProgress.setProgress(coerceAtMost / this.config.getTargetScore());
        requestLayout();
    }

    public final void beginSwap(final int i, final int i2) {
        if (this.paused || this.finished || this.activeAnimator != null || !areAdjacent(i, i2)) {
            return;
        }
        this.cascadeSteps = 0;
        this.boardView.beginSwap(i, i2);
        animate(0.0f, 1.0f, 200L, new Function1() {
            @Override
            public final Object invoke(Object obj) {
                return FireMatchView.beginSwap$lambda$0(FireMatchView.this, ((Float) obj).floatValue());
            }
        }, new Function0() {
            @Override
            public final Object invoke() {
                return FireMatchView.beginSwap$lambda$1(FireMatchView.this, i, i2);
            }
        });
    }

    static final Unit beginSwap$lambda$0(FireMatchView fireMatchView, float f) {
        fireMatchView.boardView.setSwapProgress(f);
        fireMatchView.boardView.invalidate();
        return Unit.INSTANCE;
    }

    static final Unit beginSwap$lambda$1(final FireMatchView fireMatchView, int i, int i2) {
        if (fireMatchView.generation != fireMatchView.boardView.getAnimationGeneration()) {
            return Unit.INSTANCE;
        }
        int[] board = fireMatchView.boardView.getBoard();
        int[] copyOf = Arrays.copyOf(board, board.length);
        Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(...)");
        int i3 = copyOf[i2];
        copyOf[i2] = copyOf[i];
        Unit unit = Unit.INSTANCE;
        copyOf[i] = i3;
        FireMatchBoardLogic.MatchResult findMatches = fireMatchView.boardLogic.findMatches(copyOf);
        if (findMatches.isEmpty()) {
            MinigameSoundPlayer minigameSoundPlayer = fireMatchView.soundPlayer;
            if (minigameSoundPlayer != null) {
                minigameSoundPlayer.playError();
            }
            fireMatchView.animate(1.0f, 0.0f, 200L, new Function1() {
                @Override
                public final Object invoke(Object obj) {
                    Unit beginSwap$lambda$1$1;
                    beginSwap$lambda$1$1 = FireMatchView.beginSwap$lambda$1$1(FireMatchView.this, ((Float) obj).floatValue());
                    return beginSwap$lambda$1$1;
                }
            }, new Function0() {
                @Override
                public final Object invoke() {
                    Unit beginSwap$lambda$1$2;
                    beginSwap$lambda$1$2 = FireMatchView.beginSwap$lambda$1$2(FireMatchView.this);
                    return beginSwap$lambda$1$2;
                }
            });
        } else {
            fireMatchView.logMove(i, i2);
            fireMatchView.boardView.finishSwap(true);
            fireMatchView.beginMatch(findMatches);
        }
        return Unit.INSTANCE;
    }

    public static final Unit beginSwap$lambda$1$1(FireMatchView fireMatchView, float f) {
        fireMatchView.boardView.setSwapProgress(f);
        fireMatchView.boardView.invalidate();
        return Unit.INSTANCE;
    }

    public static final Unit beginSwap$lambda$1$2(FireMatchView fireMatchView) {
        if (fireMatchView.generation != fireMatchView.boardView.getAnimationGeneration()) {
            return Unit.INSTANCE;
        }
        fireMatchView.boardView.finishSwap(false);
        return Unit.INSTANCE;
    }

    private final void logMove(int i, int i2) {
        int[] iArr = {i, i2};
        for (int i3 = 0; i3 < 2; i3++) {
            int i4 = iArr[i3];
            this.moveLog.append(i4 / 8).append(i4 % 8);
        }
    }

    private final void beginMatch(FireMatchBoardLogic.MatchResult matchResult) {
        MinigameSoundPlayer minigameSoundPlayer;
        if (matchResult.isEmpty() || this.finished) {
            return;
        }
        this.cascadeSteps++;
        this.boardView.setMatchedCells(matchResult.getCells());
        this.boardView.showScorePopups(matchResult.getRuns());
        this.score += matchResult.getScore();
        updateScore();
        MinigameSoundPlayer minigameSoundPlayer2 = this.soundPlayer;
        if (minigameSoundPlayer2 != null) {
            minigameSoundPlayer2.playCorrect();
        }
        if (this.cascadeSteps > 1 && (minigameSoundPlayer = this.soundPlayer) != null) {
            minigameSoundPlayer.playStageComplete();
        }
        this.boardView.setHighlightProgress(0.0f);
        this.boardView.setPhase(Phase.HIGHLIGHT);
        animate(0.0f, 1.0f, 180L, new Function1() {
            @Override
            public final Object invoke(Object obj) {
                return FireMatchView.beginMatch$lambda$0(FireMatchView.this, ((Float) obj).floatValue());
            }
        }, new Function0() {
            @Override
            public final Object invoke() {
                return FireMatchView.beginMatch$lambda$1(FireMatchView.this);
            }
        });
    }

    static final Unit beginMatch$lambda$0(FireMatchView fireMatchView, float f) {
        fireMatchView.boardView.setHighlightProgress(f);
        fireMatchView.boardView.invalidate();
        return Unit.INSTANCE;
    }

    static final Unit beginMatch$lambda$1(final FireMatchView fireMatchView) {
        if (fireMatchView.generation != fireMatchView.boardView.getAnimationGeneration()) {
            return Unit.INSTANCE;
        }
        if (fireMatchView.score >= fireMatchView.config.getTargetScore()) {
            fireMatchView.finishAttempt();
        } else {
            fireMatchView.boardView.startFall(fireMatchView.boardLogic.collapseAndRefill(fireMatchView.boardView.getBoard(), fireMatchView.boardView.getMatchedCells()));
            fireMatchView.animate(0.0f, 1.0f, 180L, new Function1() {
                @Override
                public final Object invoke(Object obj) {
                    Unit beginMatch$lambda$1$0;
                    beginMatch$lambda$1$0 = FireMatchView.beginMatch$lambda$1$0(FireMatchView.this, ((Float) obj).floatValue());
                    return beginMatch$lambda$1$0;
                }
            }, new Function0() {
                @Override
                public final Object invoke() {
                    Unit beginMatch$lambda$1$1;
                    beginMatch$lambda$1$1 = FireMatchView.beginMatch$lambda$1$1(FireMatchView.this);
                    return beginMatch$lambda$1$1;
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static final Unit beginMatch$lambda$1$0(FireMatchView fireMatchView, float f) {
        fireMatchView.boardView.setFallProgress(f);
        fireMatchView.boardView.invalidate();
        return Unit.INSTANCE;
    }

    public static final Unit beginMatch$lambda$1$1(FireMatchView fireMatchView) {
        if (fireMatchView.generation != fireMatchView.boardView.getAnimationGeneration()) {
            return Unit.INSTANCE;
        }
        fireMatchView.boardView.finishFall();
        if (fireMatchView.cascadeSteps >= fireMatchView.boardLogic.getMaxCascadeSteps()) {
            fireMatchView.endCascadeAfterBound();
        } else {
            fireMatchView.continueCascade();
        }
        return Unit.INSTANCE;
    }

    private final void continueCascade() {
        if (this.finished || this.paused) {
            return;
        }
        FireMatchBoardLogic.MatchResult findMatches = this.boardLogic.findMatches(this.boardView.getBoard());
        if (!findMatches.isEmpty()) {
            beginMatch(findMatches);
            return;
        }
        this.boardView.setPhase(Phase.IDLE);
        if (!this.boardLogic.hasLegalMove(this.boardView.getBoard())) {
            this.boardView.setBoard(this.boardLogic.createPlayableBoard());
            showNoMovesNotice();
        }
        this.boardView.invalidate();
    }

    private final void endCascadeAfterBound() {
        this.boardView.setBoard(this.boardLogic.createPlayableBoard());
        this.boardView.setMatchedCells(SetsKt.emptySet());
        this.boardView.setPhase(Phase.IDLE);
        this.boardView.invalidate();
    }

    private final void finishAttempt() {
        if (this.finished) {
            return;
        }
        this.finished = true;
        this.completionPending = false;
        this.boardView.setPhase(Phase.FINISHED);
        this.boardView.setMatchedCells(SetsKt.emptySet());
        this.boardView.clearScorePopups();
        this.boardView.invalidate();
        if (this.callbackSent) {
            return;
        }
        this.callbackSent = true;
        MinigameSoundPlayer minigameSoundPlayer = this.soundPlayer;
        if (minigameSoundPlayer != null) {
            minigameSoundPlayer.playGameComplete();
        }
        Function1<Boolean, Unit> onFinished = getOnFinished();
        if (onFinished != null) {
            onFinished.invoke(true);
        }
    }

    private final void settleWithoutAnimation() {
        if (this.finished) {
            return;
        }
        if (this.score >= this.config.getTargetScore()) {
            if (canDeliverCompletion()) {
                finishAttempt();
                return;
            } else {
                this.completionPending = true;
                return;
            }
        }
        int i = WhenMappings.$EnumSwitchMapping$0[this.boardView.getPhase().ordinal()];
        int i2 = 0;
        if (i == 1) {
            this.boardView.finishSwap(false);
            this.boardView.setPhase(Phase.IDLE);
            return;
        }
        if (i == 2) {
            this.boardView.startFall(this.boardLogic.collapseAndRefill(this.boardView.getBoard(), this.boardView.getMatchedCells()));
            this.boardView.finishFall();
        } else if (i == 3) {
            this.boardView.finishFall();
        } else if (i != 4 && i != 5) {
            throw new NoWhenBranchMatchedException();
        }
        while (true) {
            int i3 = i2 + 1;
            if (i2 < this.boardLogic.getMaxCascadeSteps()) {
                FireMatchBoardLogic.MatchResult findMatches = this.boardLogic.findMatches(this.boardView.getBoard());
                if (findMatches.isEmpty()) {
                    break;
                }
                this.score += findMatches.getScore();
                updateScore();
                if (this.score >= this.config.getTargetScore()) {
                    if (canDeliverCompletion()) {
                        finishAttempt();
                        return;
                    } else {
                        this.completionPending = true;
                        return;
                    }
                }
                this.boardView.startFall(this.boardLogic.collapseAndRefill(this.boardView.getBoard(), findMatches.getCells()));
                this.boardView.finishFall();
                i2 = i3;
            } else {
                this.boardView.setBoard(this.boardLogic.createPlayableBoard());
                break;
            }
        }
        this.boardView.setMatchedCells(SetsKt.emptySet());
        this.boardView.setPhase(Phase.IDLE);
        if (!this.boardLogic.hasLegalMove(this.boardView.getBoard())) {
            this.boardView.setBoard(this.boardLogic.createPlayableBoard());
            showNoMovesNotice();
        }
        this.boardView.invalidate();
    }

    private final void showNoMovesNotice() {
        cancelNotice();
        if (this.paused || !this.attachedToWindow || !this.windowVisible || !isShown()) {
            this.noticeView.setVisibility(4);
            return;
        }
        this.noticeView.setVisibility(0);
        final int i = this.generation;
        Runnable runnable = new Runnable() {
            @Override
            public final void run() {
                FireMatchView.showNoMovesNotice$lambda$0(FireMatchView.this, i);
            }
        };
        postDelayed(runnable, 1500L);
        this.noticeRunnable = runnable;
    }

    static final void showNoMovesNotice$lambda$0(FireMatchView fireMatchView, int i) {
        if (fireMatchView.generation == i) {
            fireMatchView.noticeView.setVisibility(4);
        }
    }

    private final void cancelNotice() {
        Runnable runnable = this.noticeRunnable;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        this.noticeRunnable = null;
    }

    private final void refreshLifecycleState() {
        if (this.lifecycleReady) {
            if (this.manuallyPaused || !this.attachedToWindow || !this.windowVisible || !isShown()) {
                pauseForLifecycle();
            } else if (this.paused) {
                this.paused = false;
                this.boardView.invalidate();
                if (this.completionPending) {
                    finishAttempt();
                }
            }
        }
    }

    private final boolean canDeliverCompletion() {
        return this.attachedToWindow && this.windowVisible && isShown() && getVisibility() == 0;
    }

    private final void pauseForLifecycle() {
        if (this.paused) {
            cancelAnimator();
            cancelNotice();
            this.boardView.clearScorePopups();
            MinigameSoundPlayer minigameSoundPlayer = this.soundPlayer;
            if (minigameSoundPlayer != null) {
                minigameSoundPlayer.stop();
                return;
            }
            return;
        }
        this.paused = true;
        this.generation++;
        cancelAnimator();
        cancelNotice();
        this.boardView.clearScorePopups();
        MinigameSoundPlayer minigameSoundPlayer2 = this.soundPlayer;
        if (minigameSoundPlayer2 != null) {
            minigameSoundPlayer2.stop();
        }
        settleWithoutAnimation();
        MinigameSoundPlayer minigameSoundPlayer3 = this.soundPlayer;
        if (minigameSoundPlayer3 != null) {
            minigameSoundPlayer3.stop();
        }
    }

    private final void animate(float f, float f2, long j, final Function1<? super Float, Unit> function1, final Function0<Unit> function0) {
        cancelAnimator();
        final int i = this.generation;
        final ValueAnimator ofFloat = ValueAnimator.ofFloat(f, f2);
        ofFloat.setDuration(j);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                FireMatchView.animate$lambda$0(FireMatchView.this, i, function1, valueAnimator);
            }
        });
        ofFloat.addListener(new AnimatorListenerAdapter() {
            @Override
            public void onAnimationEnd(Animator animation) {
                int i2;
                ValueAnimator valueAnimator;
                Intrinsics.checkNotNullParameter(animation, "animation");
                i2 = FireMatchView.this.generation;
                if (i2 == i) {
                    valueAnimator = FireMatchView.this.activeAnimator;
                    if (valueAnimator == ofFloat) {
                        FireMatchView.this.activeAnimator = null;
                        function0.invoke();
                    }
                }
            }
        });
        this.activeAnimator = ofFloat;
        this.boardView.setAnimationGeneration(i);
        ofFloat.start();
    }

    static final void animate$lambda$0(FireMatchView fireMatchView, int i, Function1 function1, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
        if (fireMatchView.generation == i) {
            Object animatedValue = valueAnimator.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            function1.invoke((Float) animatedValue);
        }
    }

    private final void cancelAnimator() {
        ValueAnimator valueAnimator = this.activeAnimator;
        if (valueAnimator != null) {
            this.activeAnimator = null;
            valueAnimator.removeAllListeners();
            valueAnimator.cancel();
        }
    }

    public final boolean areAdjacent(int i, int i2) {
        return Math.abs((i / 8) - (i2 / 8)) + Math.abs((i % 8) - (i2 % 8)) == 1;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/arizonagames/feature/minigames/firematch/FireMatchView$Phase;", "", "<init>", "(Ljava/lang/String;I)V", "IDLE", "SWAP", "HIGHLIGHT", "FALL", "FINISHED", "fire-match"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Phase {
        private static final EnumEntries $ENTRIES;
        private static final Phase[] $VALUES;
        public static final Phase IDLE = new Phase("IDLE", 0);
        public static final Phase SWAP = new Phase("SWAP", 1);
        public static final Phase HIGHLIGHT = new Phase("HIGHLIGHT", 2);
        public static final Phase FALL = new Phase("FALL", 3);
        public static final Phase FINISHED = new Phase("FINISHED", 4);

        private static final Phase[] $values() {
            return new Phase[]{IDLE, SWAP, HIGHLIGHT, FALL, FINISHED};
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

        static {
            Phase[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private Phase(String str, int i) {
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/arizonagames/feature/minigames/firematch/FireMatchView$ScorePopup;", "", "cells", "", FirebaseAnalytics.Param.SCORE, "", "startedAt", "", "<init>", "([IIJ)V", "getCells", "()[I", "getScore", "()I", "getStartedAt", "()J", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "fire-match"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class ScorePopup {
        private final int[] cells;
        private final int score;
        private final long startedAt;

        public static ScorePopup copy$default(ScorePopup scorePopup, int[] iArr, int i, long j, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                iArr = scorePopup.cells;
            }
            if ((i2 & 2) != 0) {
                i = scorePopup.score;
            }
            if ((i2 & 4) != 0) {
                j = scorePopup.startedAt;
            }
            return scorePopup.copy(iArr, i, j);
        }

        public final int[] component1() {
            return this.cells;
        }

        public final int component2() {
            return this.score;
        }

        public final long component3() {
            return this.startedAt;
        }

        public final ScorePopup copy(int[] cells, int i, long j) {
            Intrinsics.checkNotNullParameter(cells, "cells");
            return new ScorePopup(cells, i, j);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof ScorePopup) {
                ScorePopup scorePopup = (ScorePopup) obj;
                return Intrinsics.areEqual(this.cells, scorePopup.cells) && this.score == scorePopup.score && this.startedAt == scorePopup.startedAt;
            }
            return false;
        }

        public int hashCode() {
            return (((Arrays.hashCode(this.cells) * 31) + Integer.hashCode(this.score)) * 31) + Long.hashCode(this.startedAt);
        }

        public String toString() {
            String arrays = Arrays.toString(this.cells);
            int i = this.score;
            return "ScorePopup(cells=" + arrays + ", score=" + i + ", startedAt=" + this.startedAt + ")";
        }

        public ScorePopup(int[] cells, int i, long j) {
            Intrinsics.checkNotNullParameter(cells, "cells");
            this.cells = cells;
            this.score = i;
            this.startedAt = j;
        }

        public final int[] getCells() {
            return this.cells;
        }

        public final int getScore() {
            return this.score;
        }

        public final long getStartedAt() {
            return this.startedAt;
        }
    }

    @Metadata(d1 = {"\u0000\u009b\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n*\u00018\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010C\u001a\u00020DJ\u0014\u0010E\u001a\u00020D2\f\u0010F\u001a\b\u0012\u0004\u0012\u00020H0GJ\u0006\u0010I\u001a\u00020DJ\u0016\u0010J\u001a\u00020D2\u0006\u0010K\u001a\u00020\u00172\u0006\u0010L\u001a\u00020\u0017J\u000e\u0010M\u001a\u00020D2\u0006\u0010N\u001a\u00020AJ\u000e\u0010O\u001a\u00020D2\u0006\u0010P\u001a\u00020QJ\u0006\u0010R\u001a\u00020DJ\u0010\u0010T\u001a\u00020D2\u0006\u0010U\u001a\u00020VH\u0014J\u0010\u0010W\u001a\u00020A2\u0006\u0010X\u001a\u00020YH\u0016J\b\u0010Z\u001a\u00020AH\u0002J\b\u0010[\u001a\u00020#H\u0002J\u0018\u0010\\\u001a\u00020\u00172\u0006\u0010]\u001a\u00020#2\u0006\u0010^\u001a\u00020#H\u0002J,\u0010_\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020#0`2\u0006\u0010a\u001a\u00020\u00172\u0006\u0010b\u001a\u00020\u00172\u0006\u0010c\u001a\u00020\u0017H\u0002J \u0010d\u001a\u00020#2\u0006\u0010e\u001a\u00020#2\u0006\u0010f\u001a\u00020#2\u0006\u0010g\u001a\u00020#H\u0002J\u0010\u0010h\u001a\u00020\u00172\u0006\u0010i\u001a\u00020\u0017H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R \u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\"\u001a\u00020#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001a\u0010(\u001a\u00020#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010%\"\u0004\b*\u0010'R\u001a\u0010+\u001a\u00020#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010%\"\u0004\b-\u0010'R\u001a\u0010.\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001e\u00103\u001a\u0012\u0012\u0004\u0012\u00020504j\b\u0012\u0004\u0012\u000205`6X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u00107\u001a\u000208X\u0082\u0004¢\u0006\u0004\n\u0002\u00109R\u000e\u0010:\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020#X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020#X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020AX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006j"}, d2 = {"Lcom/arizonagames/feature/minigames/firematch/FireMatchView$FireMatchBoardView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "<init>", "(Lcom/arizonagames/feature/minigames/firematch/FireMatchView;Landroid/content/Context;)V", "imagePaint", "Landroid/graphics/Paint;", "tilePaint", "borderPaint", "scorePaint", "bitmaps", "", "Landroid/graphics/Bitmap;", "[Landroid/graphics/Bitmap;", "board", "", "getBoard", "()[I", "setBoard", "([I)V", "matchedCells", "", "", "getMatchedCells", "()Ljava/util/Set;", "setMatchedCells", "(Ljava/util/Set;)V", TypedValues.CycleType.S_WAVE_PHASE, "Lcom/arizonagames/feature/minigames/firematch/FireMatchView$Phase;", "getPhase", "()Lcom/arizonagames/feature/minigames/firematch/FireMatchView$Phase;", "setPhase", "(Lcom/arizonagames/feature/minigames/firematch/FireMatchView$Phase;)V", "swapProgress", "", "getSwapProgress", "()F", "setSwapProgress", "(F)V", "highlightProgress", "getHighlightProgress", "setHighlightProgress", "fallProgress", "getFallProgress", "setFallProgress", "animationGeneration", "getAnimationGeneration", "()I", "setAnimationGeneration", "(I)V", "scorePopups", "Ljava/util/ArrayList;", "Lcom/arizonagames/feature/minigames/firematch/FireMatchView$ScorePopup;", "Lkotlin/collections/ArrayList;", "scorePopupRunnable", "com/arizonagames/feature/minigames/firematch/FireMatchView$FireMatchBoardView$scorePopupRunnable$1", "Lcom/arizonagames/feature/minigames/firematch/FireMatchView$FireMatchBoardView$scorePopupRunnable$1;", "swapFirst", "swapSecond", "selectedIndex", "downX", "downY", "downCell", "swipeDone", "", "touchSlop", "restart", "", "showScorePopups", "runs", "", "Lcom/arizonagames/feature/minigames/firematch/FireMatchBoardLogic$MatchRun;", "clearScorePopups", "beginSwap", "first", "second", "finishSwap", "keepSwap", "startFall", "fallResult", "Lcom/arizonagames/feature/minigames/firematch/FireMatchBoardLogic$FallResult;", "finishFall", "fallStarts", "onDraw", "canvas", "Landroid/graphics/Canvas;", "onTouchEvent", "event", "Landroid/view/MotionEvent;", "acceptsInput", "swipeThreshold", "pointToCell", "x", "y", "drawPosition", "Lkotlin/Pair;", "row", "column", "cell", "lerp", "from", TypedValues.TransitionType.S_TO, "amount", "scoreForRun", "length", "fire-match"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private final class FireMatchBoardView extends View {
        private int animationGeneration;
        private final Bitmap[] bitmaps;
        private int[] board;
        private final Paint borderPaint;
        private int downCell;
        private float downX;
        private float downY;
        private float fallProgress;
        private int[] fallStarts;
        private float highlightProgress;
        private final Paint imagePaint;
        private Set<Integer> matchedCells;
        private Phase phase;
        private final Paint scorePaint;
        private final FireMatchView$FireMatchBoardView$scorePopupRunnable$1 scorePopupRunnable;
        private final ArrayList<ScorePopup> scorePopups;
        private int selectedIndex;
        private int swapFirst;
        private float swapProgress;
        private int swapSecond;
        private boolean swipeDone;
        final FireMatchView this$0;
        private final Paint tilePaint;
        private final float touchSlop;

        private final float lerp(float f, float f2, float f3) {
            return f + ((f2 - f) * f3);
        }

        public FireMatchBoardView(FireMatchView fireMatchView, Context context) {
            super(context);
            int i;
            Intrinsics.checkNotNullParameter(context, "context");
            this.this$0 = fireMatchView;
            this.imagePaint = new Paint(3);
            this.tilePaint = new Paint(1);
            Paint paint = new Paint(1);
            paint.setStyle(Paint.Style.STROKE);
            this.borderPaint = paint;
            Paint paint2 = new Paint(1);
            paint2.setColor(fireMatchView.config.getAppearance().getAccentColor());
            paint2.setTypeface(fireMatchView.headingTypeface);
            paint2.setTextAlign(Paint.Align.CENTER);
            this.scorePaint = paint2;
            List<Integer> tileRes = fireMatchView.config.getAssets().getTileRes();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(tileRes, 10));
            Iterator<T> it = tileRes.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                int intValue = ((Number) it.next()).intValue();
                Resources resources = getResources();
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inScaled = false;
                Unit unit = Unit.INSTANCE;
                arrayList.add(BitmapFactory.decodeResource(resources, intValue, options));
            }
            this.bitmaps = (Bitmap[]) arrayList.toArray(new Bitmap[0]);
            this.board = this.this$0.boardLogic.createPlayableBoard();
            this.matchedCells = SetsKt.emptySet();
            this.phase = Phase.IDLE;
            this.fallProgress = 1.0f;
            this.scorePopups = new ArrayList<>();
            this.scorePopupRunnable = new FireMatchView$FireMatchBoardView$scorePopupRunnable$1(this);
            this.swapFirst = -1;
            this.swapSecond = -1;
            this.selectedIndex = -1;
            this.downCell = -1;
            this.touchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
            setClickable(true);
            setImportantForAccessibility(1);
            setContentDescription(context.getString(this.this$0.config.getAppearance().getInstructionRes(), 3, Integer.valueOf(this.this$0.config.getBaseLineScore()), Integer.valueOf(this.this$0.config.getExtraItemScore())));
            int[] iArr = new int[64];
            for (i = 0; i < 64; i++) {
                iArr[i] = i / 8;
            }
            this.fallStarts = iArr;
        }

        public final int[] getBoard() {
            return this.board;
        }

        public final void setBoard(int[] iArr) {
            Intrinsics.checkNotNullParameter(iArr, "<set-?>");
            this.board = iArr;
        }

        public final Set<Integer> getMatchedCells() {
            return this.matchedCells;
        }

        public final void setMatchedCells(Set<Integer> set) {
            Intrinsics.checkNotNullParameter(set, "<set-?>");
            this.matchedCells = set;
        }

        public final Phase getPhase() {
            return this.phase;
        }

        public final void setPhase(Phase phase) {
            Intrinsics.checkNotNullParameter(phase, "<set-?>");
            this.phase = phase;
        }

        public final float getSwapProgress() {
            return this.swapProgress;
        }

        public final void setSwapProgress(float f) {
            this.swapProgress = f;
        }

        public final float getHighlightProgress() {
            return this.highlightProgress;
        }

        public final void setHighlightProgress(float f) {
            this.highlightProgress = f;
        }

        public final float getFallProgress() {
            return this.fallProgress;
        }

        public final void setFallProgress(float f) {
            this.fallProgress = f;
        }

        public final int getAnimationGeneration() {
            return this.animationGeneration;
        }

        public final void setAnimationGeneration(int i) {
            this.animationGeneration = i;
        }

        public final void restart() {
            clearScorePopups();
            this.board = this.this$0.boardLogic.createPlayableBoard();
            this.matchedCells = SetsKt.emptySet();
            this.phase = Phase.IDLE;
            this.swapProgress = 0.0f;
            this.highlightProgress = 0.0f;
            this.fallProgress = 1.0f;
            this.selectedIndex = -1;
            this.swapFirst = -1;
            this.swapSecond = -1;
            invalidate();
        }

        public final void showScorePopups(List<FireMatchBoardLogic.MatchRun> runs) {
            Intrinsics.checkNotNullParameter(runs, "runs");
            final long uptimeMillis = SystemClock.uptimeMillis();
            CollectionsKt.removeAll((List) this.scorePopups, new Function1() {
                @Override
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(FireMatchView.FireMatchBoardView.showScorePopups$lambda$0(uptimeMillis, (FireMatchView.ScorePopup) obj));
                }
            });
            ArrayList<ScorePopup> arrayList = this.scorePopups;
            List<FireMatchBoardLogic.MatchRun> list = runs;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (FireMatchBoardLogic.MatchRun matchRun : list) {
                arrayList2.add(new ScorePopup(matchRun.getCells(), scoreForRun(matchRun.getCells().length), uptimeMillis));
            }
            CollectionsKt.addAll(arrayList, arrayList2);
            if (!this.scorePopups.isEmpty()) {
                removeCallbacks(this.scorePopupRunnable);
                post(this.scorePopupRunnable);
            }
            invalidate();
        }

        static final boolean showScorePopups$lambda$0(long j, ScorePopup it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return j - it.getStartedAt() >= 800;
        }

        public final void clearScorePopups() {
            removeCallbacks(this.scorePopupRunnable);
            this.scorePopups.clear();
            invalidate();
        }

        public final void beginSwap(int i, int i2) {
            this.swapFirst = i;
            this.swapSecond = i2;
            this.swapProgress = 0.0f;
            this.phase = Phase.SWAP;
            this.selectedIndex = -1;
            invalidate();
        }

        public final void finishSwap(boolean z) {
            int i;
            int i2;
            if (z && (i = this.swapFirst) >= 0 && (i2 = this.swapSecond) >= 0) {
                int[] iArr = this.board;
                int i3 = iArr[i2];
                iArr[i2] = iArr[i];
                Unit unit = Unit.INSTANCE;
                iArr[i] = i3;
            }
            this.swapProgress = 0.0f;
            this.swapFirst = -1;
            this.swapSecond = -1;
            if (!z) {
                this.phase = Phase.IDLE;
            }
            invalidate();
        }

        public final void startFall(FireMatchBoardLogic.FallResult fallResult) {
            Intrinsics.checkNotNullParameter(fallResult, "fallResult");
            this.board = fallResult.getBoard();
            this.fallStarts = fallResult.getStartRows();
            this.matchedCells = SetsKt.emptySet();
            this.fallProgress = 0.0f;
            this.phase = Phase.FALL;
            invalidate();
        }

        public final void finishFall() {
            int[] iArr = new int[64];
            for (int i = 0; i < 64; i++) {
                iArr[i] = i / 8;
            }
            this.fallStarts = iArr;
            this.fallProgress = 1.0f;
            this.matchedCells = SetsKt.emptySet();
            if (this.phase == Phase.FALL) {
                this.phase = Phase.IDLE;
            }
            invalidate();
        }

        @Override
        protected void onDraw(Canvas canvas) {
            int argb;
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            super.onDraw(canvas);
            if (getWidth() == 0 || getHeight() == 0) {
                return;
            }
            float width = getWidth() / 1024.0f;
            float height = getHeight() / 1024.0f;
            canvas.save();
            canvas.clipRect(0.0f, 0.0f, getWidth(), getHeight());
            canvas.scale(width, height);
            int i = 0;
            while (true) {
                float f = 4.0f;
                if (i >= 8) {
                    break;
                }
                int i2 = 0;
                for (int i3 = 8; i2 < i3; i3 = 8) {
                    int i4 = (i * 8) + i2;
                    Pair<Float, Float> drawPosition = drawPosition(i, i2, i4);
                    float floatValue = drawPosition.getFirst().floatValue() + f;
                    float f2 = f;
                    float floatValue2 = drawPosition.getSecond().floatValue() + f2;
                    RectF rectF = new RectF(floatValue, floatValue2, floatValue + FireMatchView.CELL_SIZE, floatValue2 + FireMatchView.CELL_SIZE);
                    boolean contains = this.matchedCells.contains(Integer.valueOf(i4));
                    Paint paint = this.tilePaint;
                    if (contains) {
                        argb = Color.argb((int) ArchiveResumableHttpEngine.HTTP_RESET_CONTENT, 96, 143, 57);
                    } else {
                        argb = Color.argb(77, i3, 11, 14);
                    }
                    paint.setColor(argb);
                    this.tilePaint.setStyle(Paint.Style.FILL);
                    canvas.drawRoundRect(rectF, 12.0f, 12.0f, this.tilePaint);
                    if (!contains && i4 != this.selectedIndex) {
                        this.borderPaint.setColor(Color.argb(23, 255, 255, 255));
                        this.borderPaint.setStrokeWidth(1.0f);
                        canvas.drawRoundRect(rectF, 12.0f, 12.0f, this.borderPaint);
                    }
                    Bitmap bitmap = this.bitmaps[this.board[i4]];
                    float min = Math.min((width * 128.0f) / RangesKt.coerceAtLeast(bitmap.getWidth(), 1), (128.0f * height) / RangesKt.coerceAtLeast(bitmap.getHeight(), 1));
                    float floatValue3 = drawPosition.getFirst().floatValue() + FireMatchView.SCORE_POPUP_TEXT_SIZE;
                    float floatValue4 = drawPosition.getSecond().floatValue() + FireMatchView.SCORE_POPUP_TEXT_SIZE;
                    float width2 = ((bitmap.getWidth() * min) / width) / 2.0f;
                    float height2 = ((bitmap.getHeight() * min) / height) / 2.0f;
                    float f3 = width;
                    canvas.drawBitmap(bitmap, (Rect) null, new RectF(floatValue3 - width2, floatValue4 - height2, floatValue3 + width2, floatValue4 + height2), this.imagePaint);
                    if (contains || i4 == this.selectedIndex) {
                        Paint paint2 = this.borderPaint;
                        FireMatchView fireMatchView = this.this$0;
                        paint2.setColor(contains ? fireMatchView.accentWithAlpha(RangesKt.coerceIn((int) (this.highlightProgress * 255.0f), 0, 255)) : fireMatchView.config.getAppearance().getAccentColor());
                        this.borderPaint.setStrokeWidth(contains ? 2.5f : 3.0f);
                        canvas.drawRoundRect(rectF, 12.0f, 12.0f, this.borderPaint);
                    }
                    i2++;
                    f = f2;
                    width = f3;
                }
                i++;
            }
            if (!this.scorePopups.isEmpty()) {
                long uptimeMillis = SystemClock.uptimeMillis();
                this.scorePaint.setTextSize(FireMatchView.SCORE_POPUP_TEXT_SIZE);
                for (ScorePopup scorePopup : this.scorePopups) {
                    float coerceIn = RangesKt.coerceIn(((float) (uptimeMillis - scorePopup.getStartedAt())) / 800.0f, 0.0f, 1.0f);
                    int[] cells = scorePopup.getCells();
                    ArrayList arrayList = new ArrayList(cells.length);
                    for (int i5 : cells) {
                        arrayList.add(drawPosition(i5 / 8, i5 % 8, i5));
                    }
                    ArrayList arrayList2 = arrayList;
                    if (!arrayList2.isEmpty()) {
                        ArrayList<Pair> arrayList3 = arrayList2;
                        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
                        for (Pair pair : arrayList3) {
                            arrayList4.add(Float.valueOf(((Number) pair.getFirst()).floatValue()));
                        }
                        float averageOfFloat = ((float) CollectionsKt.averageOfFloat(arrayList4)) + 60.0f + 4.0f;
                        ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
                        for (Pair pair2 : arrayList3) {
                            arrayList5.add(Float.valueOf(((Number) pair2.getSecond()).floatValue()));
                        }
                        this.scorePaint.setAlpha(RangesKt.coerceIn((int) ((1.0f - coerceIn) * 255.0f), 0, 255));
                        canvas.drawText("+" + scorePopup.getScore(), averageOfFloat, ((((float) CollectionsKt.averageOfFloat(arrayList5)) + 60.0f) + 4.0f) - (coerceIn * 56.0f), this.scorePaint);
                    }
                }
                this.scorePaint.setAlpha(255);
            }
            canvas.restore();
        }

        @Override
        public boolean onTouchEvent(MotionEvent event) {
            int neighbor;
            Intrinsics.checkNotNullParameter(event, "event");
            int actionMasked = event.getActionMasked();
            if (actionMasked == 0) {
                this.downX = event.getX();
                this.downY = event.getY();
                this.swipeDone = false;
                this.downCell = acceptsInput() ? pointToCell(event.getX(), event.getY()) : -1;
            } else if (actionMasked == 1) {
                int i = this.downCell;
                this.downCell = -1;
                if (i < 0 || this.swipeDone || !acceptsInput() || !FireMatchSwipe.INSTANCE.isTap(event.getX() - this.downX, event.getY() - this.downY, swipeThreshold())) {
                    return true;
                }
                MinigameSoundPlayer minigameSoundPlayer = this.this$0.soundPlayer;
                if (minigameSoundPlayer != null) {
                    minigameSoundPlayer.playClick();
                }
                int i2 = this.selectedIndex;
                if (i2 >= 0 && this.this$0.areAdjacent(i2, i)) {
                    this.this$0.beginSwap(this.selectedIndex, i);
                } else {
                    this.selectedIndex = this.selectedIndex != i ? i : -1;
                    invalidate();
                }
            } else if (actionMasked != 2) {
                if (actionMasked == 3) {
                    this.downCell = -1;
                    this.selectedIndex = -1;
                    invalidate();
                }
            } else if (this.downCell >= 0 && !this.swipeDone && acceptsInput() && (neighbor = FireMatchSwipe.INSTANCE.neighbor(this.downCell, event.getX() - this.downX, event.getY() - this.downY, swipeThreshold())) >= 0) {
                this.swipeDone = true;
                MinigameSoundPlayer minigameSoundPlayer2 = this.this$0.soundPlayer;
                if (minigameSoundPlayer2 != null) {
                    minigameSoundPlayer2.playClick();
                }
                this.this$0.beginSwap(this.downCell, neighbor);
            }
            return true;
        }

        private final boolean acceptsInput() {
            return !this.this$0.paused && !this.this$0.finished && this.phase == Phase.IDLE && this.scorePopups.isEmpty();
        }

        private final float swipeThreshold() {
            return Math.max(this.touchSlop, (getWidth() * 38.4f) / 1024.0f);
        }

        private final int pointToCell(float f, float f2) {
            float width = getWidth() / 1024.0f;
            float height = getHeight() / 1024.0f;
            if (width <= 0.0f || height <= 0.0f) {
                return -1;
            }
            return FireMatchSwipe.INSTANCE.cellAt(((f / width) - 4.0f) + 4.0f, ((f2 / height) - 4.0f) + 4.0f, 128.0f);
        }

        private final Pair<Float, Float> drawPosition(int i, int i2, int i3) {
            int i4;
            float f = i2 * 128.0f;
            float f2 = i * 128.0f;
            if (this.phase == Phase.SWAP) {
                int i5 = this.swapFirst;
                if (i3 == i5 && (i4 = this.swapSecond) >= 0) {
                    f = lerp(f, (i4 % 8) * 128.0f, this.swapProgress);
                    f2 = lerp(f2, (i4 / 8) * 128.0f, this.swapProgress);
                } else if (i3 == this.swapSecond && i5 >= 0) {
                    f = lerp(f, (i5 % 8) * 128.0f, this.swapProgress);
                    f2 = lerp(f2, (i5 / 8) * 128.0f, this.swapProgress);
                }
            } else if (this.phase == Phase.FALL) {
                f2 = lerp(this.fallStarts[i3] * 128.0f, f2, this.fallProgress);
            }
            return TuplesKt.to(Float.valueOf(f), Float.valueOf(f2));
        }

        private final int scoreForRun(int i) {
            return this.this$0.boardLogic.scoreForRun(i);
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/arizonagames/feature/minigames/firematch/FireMatchView$ScoreProgressView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "accentColor", "", "<init>", "(Landroid/content/Context;I)V", "value", "", "progress", "getProgress", "()F", "setProgress", "(F)V", "paint", "Landroid/graphics/Paint;", "onDraw", "", "canvas", "Landroid/graphics/Canvas;", "fire-match"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class ScoreProgressView extends View {
        private final int accentColor;
        private final Paint paint;
        private float progress;

        public ScoreProgressView(Context context, int i) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            this.accentColor = i;
            this.paint = new Paint(1);
        }

        public final float getProgress() {
            return this.progress;
        }

        public final void setProgress(float f) {
            this.progress = RangesKt.coerceIn(f, 0.0f, 1.0f);
            invalidate();
        }

        @Override
        protected void onDraw(Canvas canvas) {
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            super.onDraw(canvas);
            float height = getHeight() / 2.0f;
            this.paint.setColor(Color.argb(105, 255, 255, 255));
            this.paint.setStyle(Paint.Style.FILL);
            canvas.drawRoundRect(0.0f, 0.0f, getWidth(), getHeight(), height, height, this.paint);
            this.paint.setColor(this.accentColor);
            canvas.drawRoundRect(0.0f, 0.0f, getWidth() * this.progress, getHeight(), height, height, this.paint);
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0017\n\u0002\u0010\t\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001dX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u001dX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u001dX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u001dX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u001dX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/arizonagames/feature/minigames/firematch/FireMatchView$Companion;", "", "<init>", "()V", "DESIGN_WIDTH", "", "DESIGN_HEIGHT", "DESIGN_BOARD_SIZE", "BOARD_LAYOUT_X", "BOARD_LAYOUT_Y", "BOARD_LAYOUT_SIZE", "TITLE_DEFAULT_WIDTH", "TITLE_LEFT_DESIGN", "TITLE_TOP_DESIGN", "TITLE_TEXT_EDGE_PADDING", "TITLE_SCORE_GAP", "TITLE_TO_INSTRUCTION_GAP", "INSTRUCTION_DEFAULT_TOP", "SCORE_ICON_SIZE", "SCORE_TEXT_OFFSET_X", "SCORE_MIN_TEXT_WIDTH", "SCORE_TEXT_PADDING", "SCORE_RIGHT_MARGIN", "CLOSE_RIGHT_MARGIN", "INSTRUCTION_TEXT_WIDTH_DESIGN", "CELL_SIZE", "CELL_INSET", "CELL_STEP", "SWAP_DURATION", "", "HIGHLIGHT_DURATION", "FALL_DURATION", "NOTICE_DURATION", "SCORE_POPUP_DURATION", "SCORE_POPUP_FRAME_DELAY", "SCORE_POPUP_TEXT_SIZE", "SCORE_POPUP_RISE", "fire-match"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

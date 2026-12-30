package ru.mrlargha.commonui.utils;

import android.app.Activity;
import android.content.ClipData;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.provider.Settings;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import android.util.LruCache;
import android.view.DragEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.arizonagames.feature.minigames.ashinspection.AshInspectionProtocol;
import com.arizonagames.feature.minigames.fishinggame.FishingGameProtocol;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.NonCancellable;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.coroutines.sync.Semaphore;
import kotlinx.coroutines.sync.SemaphoreKt;
import ru.mrlargha.commonui.R;
import ru.mrlargha.commonui.core.IBackendNotifier;
import ru.mrlargha.commonui.elements.hud.presentation.models.ServerInfoItem;
import ru.mrlargha.commonui.elements.inventory.domain.ChangeFromSlot;
import ru.mrlargha.commonui.elements.inventory.domain.ChangeToSlot;
import ru.mrlargha.commonui.elements.inventory.domain.InventoryApi;
import ru.mrlargha.commonui.elements.inventory.domain.InventoryCatalogKt;
import ru.mrlargha.commonui.elements.inventory.domain.InventorySendRequest;
import ru.mrlargha.commonui.elements.inventory.domain.models.InventoryItem;
import ru.mrlargha.commonui.utils.ui.ArizonaRetrofit;
@Metadata(d1 = {"\u0000\u009d\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b*\u0003EHM\u001a\u0012\u0010+\u001a\u00020\u001b*\u00020,2\u0006\u0010-\u001a\u00020\u0002\u001a\n\u0010.\u001a\u00020/*\u000200\u001a\n\u00101\u001a\u00020\u0002*\u000200\u001a\"\u00102\u001a\u0004\u0018\u0001032\u0006\u00104\u001a\u00020\u00152\u0006\u00105\u001a\u00020\u00022\b\b\u0002\u00106\u001a\u00020\u0015\u001a\"\u00102\u001a\u0004\u0018\u0001032\u0006\u00104\u001a\u00020\u00152\u0006\u00105\u001a\u00020\u00152\b\b\u0002\u00106\u001a\u00020\u0015\u001a\b\u0010P\u001a\u00020\u001bH\u0000\u001a\u0019\u0010Q\u001a\u0004\u0018\u00010\u00032\b\u0010R\u001a\u0004\u0018\u00010\u0002H\u0000¢\u0006\u0002\u0010S\u001a\u0016\u0010T\u001a\u0004\u0018\u00010U*\u00020V2\u0006\u0010W\u001a\u00020\u001aH\u0000\u001a$\u0010X\u001a\b\u0012\u0004\u0012\u00020U0Y2\f\u0010Z\u001a\b\u0012\u0004\u0012\u00020V0\u00052\u0006\u0010W\u001a\u00020\u001aH\u0000\u001a\u0012\u0010[\u001a\u0004\u0018\u0001032\u0006\u0010\\\u001a\u00020UH\u0000\u001a\u0018\u0010]\u001a\u0004\u0018\u0001032\u0006\u0010\\\u001a\u00020UH\u0080@¢\u0006\u0002\u0010^\u001a\u001c\u0010_\u001a\u00020\u001b2\f\u0010`\u001a\b\u0012\u0004\u0012\u00020U0YH\u0080@¢\u0006\u0002\u0010a\u001a\u0018\u00102\u001a\u0004\u0018\u0001032\u0006\u00104\u001a\u00020\u00152\u0006\u00105\u001a\u00020\u0015\u001a\u0018\u0010b\u001a\u0004\u0018\u0001032\u0006\u00104\u001a\u00020\u00152\u0006\u00105\u001a\u00020\u0015\u001a\u001e\u0010c\u001a\u00020d2\u0006\u00104\u001a\u00020\u00152\u0006\u00105\u001a\u00020\u0015H\u0086@¢\u0006\u0002\u0010e\u001a\u0012\u0010f\u001a\u0004\u0018\u0001032\u0006\u0010g\u001a\u00020hH\u0002\u001a\u0018\u0010i\u001a\u0004\u0018\u0001032\u0006\u0010j\u001a\u00020\u0015H\u0082@¢\u0006\u0002\u0010k\u001a\u0012\u0010l\u001a\u0004\u0018\u0001032\u0006\u0010m\u001a\u00020\u0015H\u0002\u001a&\u0010n\u001a\u0004\u0018\u0001032\u0012\u0010o\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u0002030p2\u0006\u0010m\u001a\u00020\u0015H\u0002\u001a\u001c\u0010q\u001a\u0004\u0018\u0001032\u0006\u0010g\u001a\u00020h2\b\b\u0002\u0010r\u001a\u00020\u0002H\u0002\u001a \u0010s\u001a\u00020\u00022\u0006\u0010t\u001a\u00020\u00022\u0006\u0010u\u001a\u00020\u00022\u0006\u0010r\u001a\u00020\u0002H\u0002\u001aM\u0010v\u001a\u0002Hw\"\u0004\b\u0000\u0010w*\u0002Hw2\u0017\u0010x\u001a\u0013\u0012\u0004\u0012\u0002Hw\u0012\u0004\u0012\u00020\u001a0\u0019¢\u0006\u0002\by2\u0017\u0010z\u001a\u0013\u0012\u0004\u0012\u0002Hw\u0012\u0004\u0012\u00020\u001b0\u0019¢\u0006\u0002\byH\u0086\bø\u0001\u0000¢\u0006\u0002\u0010{\u001a'\u0010|\u001a\u00020\u001a2\u0006\u0010}\u001a\u00020V2\u0006\u0010~\u001a\u00020\u007fH\u0007b\r\b\u0080\u0001\u0012\b\b\u0004\u0012\u0004\b\u0003\u00100\u001a\u000f\u0010\u0081\u0001\u001a\u0005\u0018\u00010\u0082\u0001*\u00030\u0083\u0001\u001a\u0010\u0010\u0084\u0001\u001a\u00020\u00152\u0007\u0010\u0085\u0001\u001a\u00020\u0015\u001a\u0010\u0010\u0086\u0001\u001a\u00020\u00022\u0007\u0010\u0087\u0001\u001a\u00020\u0002\u001a\u001c\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u00152\b\u0010\u0089\u0001\u001a\u00030\u008a\u00012\u0007\u0010\u008b\u0001\u001a\u00020\u0015\u001a\u0010\u0010\u008c\u0001\u001a\u00020\u00022\u0007\u0010\u008d\u0001\u001a\u00020\u0002\u001a\u0016\u0010\u008e\u0001\u001a\b\u0012\u0004\u0012\u00020\u00150\u00052\u0007\u0010\u008f\u0001\u001a\u000200\u001a!\u0010\u0090\u0001\u001a\u00020\u001b2\u0006\u0010~\u001a\u00020,2\u0007\u0010\u0091\u0001\u001a\u00020\u00022\u0007\u0010\u008f\u0001\u001a\u000200\u001a\"\u0010\u0090\u0001\u001a\u00020\u001b2\u0007\u0010~\u001a\u00030\u0092\u00012\u0007\u0010\u0091\u0001\u001a\u00020\u00022\u0007\u0010\u008f\u0001\u001a\u000200\u001a\u0010\u0010\u0093\u0001\u001a\u00020\u00152\u0007\u0010\u0094\u0001\u001a\u00020\u0015\u001a\u001a\u0010\u0095\u0001\u001a\u00020\u001b2\b\u0010\u0096\u0001\u001a\u00030\u0097\u00012\u0007\u0010\u0098\u0001\u001a\u000203\u001a\u001b\u0010\u0099\u0001\u001a\u00020\u001b2\b\u0010\u0096\u0001\u001a\u00030\u0097\u00012\b\u0010\u0089\u0001\u001a\u00030\u008a\u0001\u001a3\u0010\u009a\u0001\u001a\u00020\u001b2\b\u0010\u0089\u0001\u001a\u00030\u008a\u00012\u0007\u0010\u009b\u0001\u001a\u00020\u001a2\u0017\b\u0002\u0010\u009c\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u0019\u001a'\u0010\u009d\u0001\u001a\u00020\u001b2\u0013\u0010\u009e\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00192\u0007\u0010\u009f\u0001\u001a\u00020\u001aH\u0002\u001a3\u0010 \u0001\u001a\u00020\u001b2\u0007\u0010¡\u0001\u001a\u00020\u00152\u000f\u0010¢\u0001\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\u0007\u0010\u009f\u0001\u001a\u00020\u001aH\u0082@¢\u0006\u0003\u0010£\u0001\u001a(\u0010¤\u0001\u001a\u00020\u001b2\b\u0010\u0089\u0001\u001a\u00030\u008a\u00012\u0007\u0010¥\u0001\u001a\u00020\u00022\f\b\u0002\u0010¦\u0001\u001a\u0005\u0018\u00010§\u0001\u001a,\u0010¨\u0001\u001a\u00020\u001b2\b\u0010©\u0001\u001a\u00030ª\u00012\u0007\u0010«\u0001\u001a\u00020\u00022\u0007\u0010¬\u0001\u001a\u00020V2\u0007\u0010\u00ad\u0001\u001a\u00020V\u001a\u001d\u0010®\u0001\u001a\u0004\u0018\u00010V2\t\u0010¯\u0001\u001a\u0004\u0018\u00010V2\u0007\u0010°\u0001\u001a\u00020V\u001a\u0010\u0010±\u0001\u001a\u00020\u00152\u0007\u0010²\u0001\u001a\u00020\u0015\u001a\u0019\u0010³\u0001\u001a\u00020\u00152\b\u0010\u0089\u0001\u001a\u00030\u008a\u00012\u0006\u00105\u001a\u00020\u0002\u001a\u0019\u0010´\u0001\u001a\u00020\u00152\b\u0010\u0089\u0001\u001a\u00030\u008a\u00012\u0006\u00105\u001a\u00020\u0002\u001a\u0007\u0010µ\u0001\u001a\u00020\u0015\u001a\u0014\u0010¶\u0001\u001a\u00020\u00152\t\u0010·\u0001\u001a\u0004\u0018\u00010\u0015H\u0002\u001a\u0011\u0010¸\u0001\u001a\u00020\u001a2\b\u0010\u0089\u0001\u001a\u00030\u008a\u0001\u001a\u0012\u0010¹\u0001\u001a\u00030º\u00012\b\u0010\u0089\u0001\u001a\u00030\u008a\u0001\u001a\"\u0010»\u0001\u001a\u00020\u001b2\b\u0010\u0089\u0001\u001a\u00030\u008a\u00012\t\u0010¼\u0001\u001a\u0004\u0018\u00010\u0002¢\u0006\u0003\u0010½\u0001\u001a\u0019\u0010¾\u0001\u001a\u0004\u0018\u00010\u00022\b\u0010\u0089\u0001\u001a\u00030\u008a\u0001¢\u0006\u0003\u0010¿\u0001\u001a\u0010\u0010À\u0001\u001a\u00020\u00152\u0007\u0010Á\u0001\u001a\u00020\u0002\u001a\u0011\u0010Â\u0001\u001a\u00020\u00152\b\u0010Ã\u0001\u001a\u00030Ä\u0001\u001a'\u0010Å\u0001\u001a\u00020\u001b*\u00020,2\u0007\u0010Æ\u0001\u001a\u00020\u00152\b\u0010Ç\u0001\u001a\u00030È\u00012\u0007\u0010\u0087\u0001\u001a\u00020\u0002\u001a\u001d\u0010É\u0001\u001a\u00020\u001b*\u00020,2\u0007\u0010Æ\u0001\u001a\u00020\u00152\u0007\u0010\u0087\u0001\u001a\u00020\u0002\u001a\r\u0010Ê\u0001\u001a\u00030Ë\u0001*\u00030\u008a\u0001\u001a*\u0010Ì\u0001\u001a\u00020\u001b2\b\u0010\u0096\u0001\u001a\u00030\u0097\u00012\u0006\u00104\u001a\u00020\u00152\u0006\u00105\u001a\u00020\u0015H\u0086@¢\u0006\u0003\u0010Í\u0001\u001a \u0010Î\u0001\u001a\u00020\u001b*\u00030\u0097\u00012\u0007\u0010Ï\u0001\u001a\u00020\u00152\t\b\u0002\u0010Ð\u0001\u001a\u00020\u0015\u001a%\u0010Ñ\u0001\u001a\u00020\u001b*\u00030\u0097\u00012\u0006\u00104\u001a\u00020\u00152\u0006\u00105\u001a\u00020\u0015H\u0086@¢\u0006\u0003\u0010Í\u0001\u001a%\u0010Ò\u0001\u001a\u00020\u001b*\u00030\u0097\u00012\u0006\u00104\u001a\u00020\u00152\u0006\u00105\u001a\u00020\u0015H\u0086@¢\u0006\u0003\u0010Í\u0001\u001a%\u0010Ó\u0001\u001a\u00020\u001b*\u00030\u0097\u00012\u0006\u00104\u001a\u00020\u00152\u0006\u00105\u001a\u00020\u0015H\u0086@¢\u0006\u0003\u0010Í\u0001\u001a'\u0010Ô\u0001\u001a\u00020\u001b*\u00030\u0097\u00012\b\b\u0002\u00104\u001a\u00020\u00152\u0006\u00105\u001a\u00020\u0002H\u0086@¢\u0006\u0003\u0010Õ\u0001\"\u001a\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"0\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n\"\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010\"\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0082\u0004¢\u0006\u0002\n\u0000\",\u0010\u0016\u001a \u0012\u0004\u0012\u00020\u0015\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00190\u00180\u0017X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000\"\u001a\u0010\u001d\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!\"\u0011\u0010\"\u001a\u00020\u001a8F¢\u0006\u0006\u001a\u0004\b\"\u0010\u001f\"\u001a\u0010#\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u001f\"\u0004\b%\u0010!\"\u0011\u0010&\u001a\u00020\u001a8F¢\u0006\u0006\u001a\u0004\b&\u0010\u001f\"\u001a\u0010'\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u001f\"\u0004\b)\u0010!\"\u0011\u0010*\u001a\u00020\u001a8F¢\u0006\u0006\u001a\u0004\b*\u0010\u001f\"\u000e\u00107\u001a\u00020\u0002X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u00108\u001a\u00020\u0002X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u00109\u001a\u00020\u0002X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010:\u001a\u00020\u0002X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010;\u001a\u00020\u0002X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010<\u001a\u00020\u0002X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010=\u001a\u00020\u0002X\u0082T¢\u0006\u0002\n\u0000\"\u0016\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00120?X\u0082\u0004¢\u0006\u0004\n\u0002\u0010@\"\u0016\u0010A\u001a\b\u0012\u0004\u0012\u00020B0?X\u0082\u0004¢\u0006\u0004\n\u0002\u0010C\"\u0010\u0010D\u001a\u00020EX\u0082\u0004¢\u0006\u0004\n\u0002\u0010F\"\u0010\u0010G\u001a\u00020HX\u0082\u0004¢\u0006\u0004\n\u0002\u0010I\"\u000e\u0010J\u001a\u00020KX\u0082\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010L\u001a\u00020MX\u0082\u0004¢\u0006\u0004\n\u0002\u0010N\"\u000e\u0010O\u001a\u00020BX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006Ö\u0001"}, d2 = {"itemsNameById", "", "", "Lru/mrlargha/commonui/utils/ItemsInfo;", "value", "", "itemsName", "getItemsName", "()Ljava/util/List;", "setItemsName", "(Ljava/util/List;)V", "zipFileIcons", "Ljava/util/zip/ZipFile;", "getZipFileIcons", "()Ljava/util/zip/ZipFile;", "setZipFileIcons", "(Ljava/util/zip/ZipFile;)V", "inventoryCatalogLoadLock", "", "inventoryCatalogLoadingKeys", "", "", "inventoryCatalogCallbacks", "", "", "Lkotlin/Function1;", "", "", "inventoryCatalogSourceKey", "_isArizonaType", "get_isArizonaType", "()Z", "set_isArizonaType", "(Z)V", "isArizonaType", "_isBrazilType", "get_isBrazilType", "set_isBrazilType", "isBrazilType", "_isDebug", "get_isDebug", "set_isDebug", "isDebug", "setTextTimeFormat", "Landroid/widget/TextView;", AshInspectionProtocol.REASON_TIME, "getAnimationScale", "", "Landroid/app/Activity;", "getKeyboardHeightOrNull", "getIconFromArchive", "Landroid/graphics/Bitmap;", "folderName", FishingGameProtocol.CATCH_TYPE_ITEM, "gearsIconName", "MAX_DIM", "INVENTORY_ICON_MAX_DIM", "ICON_BITMAP_CACHE_BYTES", "INVENTORY_ICON_BITMAP_CACHE_BYTES", "ICON_DECODE_STRIPE_COUNT", "INVENTORY_ICON_PRELOAD_CONCURRENCY", "EFFECT_BYTE_CACHE_BYTES", "iconDecodeLocks", "", "[Ljava/lang/Object;", "inventoryIconDecodeMutexes", "Lkotlinx/coroutines/sync/Mutex;", "[Lkotlinx/coroutines/sync/Mutex;", "iconBitmapCache", "ru/mrlargha/commonui/utils/UtilsKt$iconBitmapCache$1", "Lru/mrlargha/commonui/utils/UtilsKt$iconBitmapCache$1;", "inventoryIconBitmapCache", "ru/mrlargha/commonui/utils/UtilsKt$inventoryIconBitmapCache$1", "Lru/mrlargha/commonui/utils/UtilsKt$inventoryIconBitmapCache$1;", "inventoryIconPreloadSemaphore", "Lkotlinx/coroutines/sync/Semaphore;", "effectByteCache", "ru/mrlargha/commonui/utils/UtilsKt$effectByteCache$1", "Lru/mrlargha/commonui/utils/UtilsKt$effectByteCache$1;", "effectByteReadMutex", "clearIconBitmapCaches", "getItemInfo", "itemId", "(Ljava/lang/Integer;)Lru/mrlargha/commonui/utils/ItemsInfo;", "toInventoryIconRequest", "Lru/mrlargha/commonui/utils/InventoryIconRequest;", "Lru/mrlargha/commonui/elements/inventory/domain/models/InventoryItem;", "preferCustomIcon", "inventoryIconRequests", "", "items", "getCachedInventoryIcon", "request", "loadInventoryIcon", "(Lru/mrlargha/commonui/utils/InventoryIconRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "preloadInventoryIcons", "requests", "(Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getIconFromArchiveWithFormat", "getArchiveEntryBytesWithFormat", "Lru/mrlargha/commonui/utils/ArchiveEntryBytes;", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getBitmapFromEntry", "entry", "Ljava/util/zip/ZipEntry;", "loadInventoryIconFromArchiveEntry", "entryName", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCachedIconBitmap", "cacheKey", "getCachedBitmap", "cache", "Landroid/util/LruCache;", "decodeBitmapFromEntry", "maxDim", "calculateInSampleSizeToMax", "srcW", "srcH", "applyIf", ExifInterface.GPS_DIRECTION_TRUE, "predicate", "Lkotlin/ExtensionFunctionType;", "block", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "setDragClick", "itemVal", "view", "Landroid/view/View;", "Landroidx/annotation/RequiresApi;", "getInventoryDragState", "Lru/mrlargha/commonui/utils/InventoryDragState;", "Landroid/view/DragEvent;", "updateJsonString", "jsonString", "getColorTint", "color", "getJsonFromAssets", "context", "Landroid/content/Context;", "fileName", "nextMultipleOfFive", "x", "getItemsDescription", "targetActivity", "setDrawableEnd", "viewInt", "Landroid/widget/EditText;", "deleteSvgWord", "svg", "setImage", "imageView", "Landroid/widget/ImageView;", "bitmap", "setNotLoadedImage", "checkItemsName", "isArizona", "onComplete", "dispatchInventoryCatalogCallback", "callback", "success", "completeInventoryCatalogLoad", "key", "catalog", "(Ljava/lang/String;Ljava/util/List;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getItemsJson", "type", "dir", "Ljava/io/File;", "sendData", "frontendNotifier", "Lru/mrlargha/commonui/core/IBackendNotifier;", "backendID", "fromItem", "toItem", "updateInventoryItem", "originalItem", "newItem", "convertPngToWebp", "png", "defineArzMenuText", "defineRodMenuText", "getDeviceName", "capitalize", CmcdData.STREAMING_FORMAT_SS, "getArizonaType", "getServerId", "Lru/mrlargha/commonui/elements/hud/presentation/models/ServerInfoItem;", "saveGameServerPort", "port", "(Landroid/content/Context;Ljava/lang/Integer;)V", "getGameServerPort", "(Landroid/content/Context;)Ljava/lang/Integer;", "formatNumberWithSpaces", "number", "formatTime", "millisUntilFinished", "", "setTextColoredFromSeparator", "fullText", "separator", "", "setColoredTextBeforeDot", "getBaseShredPref", "Landroid/content/SharedPreferences;", "loadGifFromZipAsync", "(Landroid/widget/ImageView;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "gifLoadFromCdn", ImagesContract.URL, "fallbackImage", "gifGetFromZipAcyncGif", "gifGetFromZipAcync", "setImageFromZipAcync", "setImageFromArchive", "(Landroid/widget/ImageView;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "CommonUI"}, k = 2, mv = {2, 4, 0}, xi = 48)
public final class UtilsKt {
    private static final int EFFECT_BYTE_CACHE_BYTES = 4194304;
    private static final int ICON_BITMAP_CACHE_BYTES = 8388608;
    private static final int ICON_DECODE_STRIPE_COUNT = 4;
    private static final int INVENTORY_ICON_BITMAP_CACHE_BYTES = 25165824;
    private static final int INVENTORY_ICON_MAX_DIM = 256;
    private static final int INVENTORY_ICON_PRELOAD_CONCURRENCY = 4;
    private static final int MAX_DIM = 1024;
    private static boolean _isBrazilType;
    private static final UtilsKt$effectByteCache$1 effectByteCache;
    private static final Mutex effectByteReadMutex;
    private static final UtilsKt$iconBitmapCache$1 iconBitmapCache;
    private static final Object[] iconDecodeLocks;
    private static volatile String inventoryCatalogSourceKey;
    private static final UtilsKt$inventoryIconBitmapCache$1 inventoryIconBitmapCache;
    private static final Mutex[] inventoryIconDecodeMutexes;
    private static final Semaphore inventoryIconPreloadSemaphore;
    private static ZipFile zipFileIcons;
    private static volatile Map<Integer, ItemsInfo> itemsNameById = MapsKt.emptyMap();
    private static volatile List<ItemsInfo> itemsName = CollectionsKt.emptyList();
    private static final Object inventoryCatalogLoadLock = new Object();
    private static final Set<String> inventoryCatalogLoadingKeys = new LinkedHashSet();
    private static final Map<String, List<Function1<Boolean, Unit>>> inventoryCatalogCallbacks = new LinkedHashMap();
    private static boolean _isArizonaType = true;
    private static boolean _isDebug = true;

    static {
        Object[] objArr = new Object[4];
        for (int i = 0; i < 4; i++) {
            objArr[i] = new Object();
        }
        iconDecodeLocks = objArr;
        Mutex[] mutexArr = new Mutex[4];
        for (int i2 = 0; i2 < 4; i2++) {
            mutexArr[i2] = MutexKt.Mutex$default(false, 1, null);
        }
        inventoryIconDecodeMutexes = mutexArr;
        iconBitmapCache = new LruCache<String, Bitmap>() {
            @Override
            public int sizeOf(String key, Bitmap value) {
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(value, "value");
                return value.getAllocationByteCount();
            }
        };
        inventoryIconBitmapCache = new LruCache<String, Bitmap>() {
            @Override
            public int sizeOf(String key, Bitmap value) {
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(value, "value");
                return value.getAllocationByteCount();
            }
        };
        inventoryIconPreloadSemaphore = SemaphoreKt.Semaphore$default(4, 0, 2, null);
        effectByteCache = new LruCache<String, byte[]>() {
            @Override
            public int sizeOf(String key, byte[] value) {
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(value, "value");
                return value.length;
            }
        };
        effectByteReadMutex = MutexKt.Mutex$default(false, 1, null);
    }

    public static final List<ItemsInfo> getItemsName() {
        return itemsName;
    }

    public static final void setItemsName(List<ItemsInfo> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        List<ItemsInfo> list = value;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
        for (Object obj : list) {
            linkedHashMap.put(Integer.valueOf(((ItemsInfo) obj).getId()), obj);
        }
        itemsNameById = linkedHashMap;
        itemsName = value;
    }

    public static final ZipFile getZipFileIcons() {
        return zipFileIcons;
    }

    public static final void setZipFileIcons(ZipFile zipFile) {
        zipFileIcons = zipFile;
    }

    public static final boolean get_isArizonaType() {
        return _isArizonaType;
    }

    public static final void set_isArizonaType(boolean z) {
        _isArizonaType = z;
    }

    public static final boolean isArizonaType() {
        return _isArizonaType;
    }

    public static final boolean get_isBrazilType() {
        return _isBrazilType;
    }

    public static final void set_isBrazilType(boolean z) {
        _isBrazilType = z;
    }

    public static final boolean isBrazilType() {
        return _isBrazilType;
    }

    public static final boolean get_isDebug() {
        return _isDebug;
    }

    public static final void set_isDebug(boolean z) {
        _isDebug = z;
    }

    public static final boolean isDebug() {
        return _isDebug;
    }

    public static final void setTextTimeFormat(TextView textView, int i) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i / 60), Integer.valueOf(i % 60)}, 2));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        textView.setText(format);
    }

    public static final float getAnimationScale(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        try {
            return Settings.Global.getFloat(activity.getContentResolver(), "animator_duration_scale", 1.0f);
        } catch (Exception unused) {
            return 1.0f;
        }
    }

    public static final int getKeyboardHeightOrNull(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        View findViewById = activity.findViewById(16908290);
        Rect rect = new Rect();
        findViewById.getWindowVisibleDisplayFrame(rect);
        int height = findViewById.getRootView().getHeight();
        int height2 = height - rect.height();
        if (height2 > height * 0.15d) {
            return height2;
        }
        return 0;
    }

    public static Bitmap getIconFromArchive$default(String str, int i, String str2, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            str2 = "";
        }
        return getIconFromArchive(str, i, str2);
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final android.graphics.Bitmap getIconFromArchive(java.lang.String r3, int r4, java.lang.String r5) {
        /*
            java.lang.String r0 = "folderName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "gearsIconName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r0 = 0
            java.lang.String r1 = "gears"
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r1)     // Catch: java.lang.Exception -> L60
            java.lang.String r2 = "/"
            if (r1 == 0) goto L33
            java.util.zip.ZipFile r4 = ru.mrlargha.commonui.utils.UtilsKt.zipFileIcons     // Catch: java.lang.Exception -> L60
            if (r4 == 0) goto L57
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L60
            r1.<init>()     // Catch: java.lang.Exception -> L60
            java.lang.StringBuilder r3 = r1.append(r3)     // Catch: java.lang.Exception -> L60
            java.lang.StringBuilder r3 = r3.append(r2)     // Catch: java.lang.Exception -> L60
            java.lang.StringBuilder r3 = r3.append(r5)     // Catch: java.lang.Exception -> L60
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Exception -> L60
            java.util.zip.ZipEntry r3 = r4.getEntry(r3)     // Catch: java.lang.Exception -> L60
            goto L58
        L33:
            java.util.zip.ZipFile r5 = ru.mrlargha.commonui.utils.UtilsKt.zipFileIcons     // Catch: java.lang.Exception -> L60
            if (r5 == 0) goto L57
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L60
            r1.<init>()     // Catch: java.lang.Exception -> L60
            java.lang.StringBuilder r3 = r1.append(r3)     // Catch: java.lang.Exception -> L60
            java.lang.StringBuilder r3 = r3.append(r2)     // Catch: java.lang.Exception -> L60
            java.lang.StringBuilder r3 = r3.append(r4)     // Catch: java.lang.Exception -> L60
            java.lang.String r4 = ".webp"
            java.lang.StringBuilder r3 = r3.append(r4)     // Catch: java.lang.Exception -> L60
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Exception -> L60
            java.util.zip.ZipEntry r3 = r5.getEntry(r3)     // Catch: java.lang.Exception -> L60
            goto L58
        L57:
            r3 = r0
        L58:
            if (r3 == 0) goto L5f
            android.graphics.Bitmap r3 = getBitmapFromEntry(r3)     // Catch: java.lang.Exception -> L60
            return r3
        L5f:
            return r0
        L60:
            r3 = move-exception
            r3.printStackTrace()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.commonui.utils.UtilsKt.getIconFromArchive(java.lang.String, int, java.lang.String):android.graphics.Bitmap");
    }

    public static Bitmap getIconFromArchive$default(String str, String str2, String str3, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = "";
        }
        return getIconFromArchive(str, str2, str3);
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final android.graphics.Bitmap getIconFromArchive(java.lang.String r3, java.lang.String r4, java.lang.String r5) {
        /*
            java.lang.String r0 = "folderName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "item"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "gearsIconName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r0 = 0
            java.lang.String r1 = "gears"
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r1)     // Catch: java.lang.Exception -> L5f
            java.lang.String r2 = "/"
            if (r1 == 0) goto L38
            java.util.zip.ZipFile r4 = ru.mrlargha.commonui.utils.UtilsKt.zipFileIcons     // Catch: java.lang.Exception -> L5f
            if (r4 == 0) goto L56
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L5f
            r1.<init>()     // Catch: java.lang.Exception -> L5f
            java.lang.StringBuilder r3 = r1.append(r3)     // Catch: java.lang.Exception -> L5f
            java.lang.StringBuilder r3 = r3.append(r2)     // Catch: java.lang.Exception -> L5f
            java.lang.StringBuilder r3 = r3.append(r5)     // Catch: java.lang.Exception -> L5f
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Exception -> L5f
            java.util.zip.ZipEntry r3 = r4.getEntry(r3)     // Catch: java.lang.Exception -> L5f
            goto L57
        L38:
            java.util.zip.ZipFile r5 = ru.mrlargha.commonui.utils.UtilsKt.zipFileIcons     // Catch: java.lang.Exception -> L5f
            if (r5 == 0) goto L56
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L5f
            r1.<init>()     // Catch: java.lang.Exception -> L5f
            java.lang.StringBuilder r3 = r1.append(r3)     // Catch: java.lang.Exception -> L5f
            java.lang.StringBuilder r3 = r3.append(r2)     // Catch: java.lang.Exception -> L5f
            java.lang.StringBuilder r3 = r3.append(r4)     // Catch: java.lang.Exception -> L5f
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Exception -> L5f
            java.util.zip.ZipEntry r3 = r5.getEntry(r3)     // Catch: java.lang.Exception -> L5f
            goto L57
        L56:
            r3 = r0
        L57:
            if (r3 == 0) goto L5e
            android.graphics.Bitmap r3 = getBitmapFromEntry(r3)     // Catch: java.lang.Exception -> L5f
            return r3
        L5e:
            return r0
        L5f:
            r3 = move-exception
            r3.printStackTrace()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.commonui.utils.UtilsKt.getIconFromArchive(java.lang.String, java.lang.String, java.lang.String):android.graphics.Bitmap");
    }

    public static final void clearIconBitmapCaches() {
        iconBitmapCache.evictAll();
        inventoryIconBitmapCache.evictAll();
    }

    public static final ItemsInfo getItemInfo(Integer num) {
        if (num != null) {
            return itemsNameById.get(Integer.valueOf(num.intValue()));
        }
        return null;
    }

    public static final InventoryIconRequest toInventoryIconRequest(InventoryItem inventoryItem, boolean z) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(inventoryItem, "<this>");
        Integer item = inventoryItem.getItem();
        String str3 = null;
        if (item != null) {
            int intValue = item.intValue();
            if (inventoryItem.isLocked()) {
                return null;
            }
            String customIcon = inventoryItem.getCustomIcon();
            if (customIcon == null || (str = StringsKt.trim((CharSequence) customIcon).toString()) == null || str.length() <= 0 || StringsKt.equals(str, "false", true) || Intrinsics.areEqual(str, "0")) {
                str = null;
            }
            if (str != null) {
                if (!StringsKt.contains$default((CharSequence) StringsKt.substringAfterLast$default(str, '/', (String) null, 2, (Object) null), '.', false, 2, (Object) null)) {
                    str = str + ".webp";
                }
                str3 = str;
            }
            if (!z || str3 == null) {
                str2 = "items/" + intValue + ".webp";
            } else {
                str2 = "custom_icon/" + str3;
            }
            return new InventoryIconRequest(str2);
        }
        return null;
    }

    public static final Set<InventoryIconRequest> inventoryIconRequests(List<InventoryItem> items, final boolean z) {
        Intrinsics.checkNotNullParameter(items, "items");
        return (Set) SequencesKt.toCollection(SequencesKt.mapNotNull(CollectionsKt.asSequence(items), new Function1() {
            @Override
            public final Object invoke(Object obj) {
                return UtilsKt.inventoryIconRequests$lambda$0(z, (InventoryItem) obj);
            }
        }), new LinkedHashSet());
    }

    static final InventoryIconRequest inventoryIconRequests$lambda$0(boolean z, InventoryItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return toInventoryIconRequest(it, z);
    }

    public static final Bitmap getCachedInventoryIcon(InventoryIconRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return getCachedBitmap(inventoryIconBitmapCache, request.getEntryName());
    }

    public static final Object loadInventoryIcon(InventoryIconRequest inventoryIconRequest, Continuation<? super Bitmap> continuation) {
        return loadInventoryIconFromArchiveEntry(inventoryIconRequest.getEntryName(), continuation);
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object preloadInventoryIcons(java.util.Set<ru.mrlargha.commonui.utils.InventoryIconRequest> r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            boolean r0 = r7 instanceof ru.mrlargha.commonui.utils.UtilsKt$preloadInventoryIcons$1
            if (r0 == 0) goto L14
            r0 = r7
            ru.mrlargha.commonui.utils.UtilsKt$preloadInventoryIcons$1 r0 = (ru.mrlargha.commonui.utils.UtilsKt$preloadInventoryIcons$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            ru.mrlargha.commonui.utils.UtilsKt$preloadInventoryIcons$1 r0 = new ru.mrlargha.commonui.utils.UtilsKt$preloadInventoryIcons$1
            r0.<init>(r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r6 = r0.L$1
            java.util.List r6 = (java.util.List) r6
            java.lang.Object r6 = r0.L$0
            java.util.Set r6 = (java.util.Set) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L81
        L32:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3a:
            kotlin.ResultKt.throwOnFailure(r7)
            r7 = r6
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Collection r2 = (java.util.Collection) r2
            java.util.Iterator r7 = r7.iterator()
        L4b:
            boolean r4 = r7.hasNext()
            if (r4 == 0) goto L62
            java.lang.Object r4 = r7.next()
            r5 = r4
            ru.mrlargha.commonui.utils.InventoryIconRequest r5 = (ru.mrlargha.commonui.utils.InventoryIconRequest) r5
            android.graphics.Bitmap r5 = getCachedInventoryIcon(r5)
            if (r5 != 0) goto L4b
            r2.add(r4)
            goto L4b
        L62:
            java.util.List r2 = (java.util.List) r2
            ru.mrlargha.commonui.utils.UtilsKt$preloadInventoryIcons$2 r7 = new ru.mrlargha.commonui.utils.UtilsKt$preloadInventoryIcons$2
            r4 = 0
            r7.<init>(r2, r4)
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$0 = r6
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r0.L$1 = r6
            r0.label = r3
            java.lang.Object r6 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r7, r0)
            if (r6 != r1) goto L81
            return r1
        L81:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.commonui.utils.UtilsKt.preloadInventoryIcons(java.util.Set, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final Bitmap getIconFromArchive(String folderName, String item) {
        ZipEntry entry;
        Intrinsics.checkNotNullParameter(folderName, "folderName");
        Intrinsics.checkNotNullParameter(item, "item");
        ZipFile zipFile = zipFileIcons;
        if (zipFile == null || (entry = zipFile.getEntry(folderName + "/" + item + ".webp")) == null) {
            return null;
        }
        return getBitmapFromEntry(entry);
    }

    public static final Bitmap getIconFromArchiveWithFormat(String folderName, String item) {
        ZipEntry entry;
        Intrinsics.checkNotNullParameter(folderName, "folderName");
        Intrinsics.checkNotNullParameter(item, "item");
        ZipFile zipFile = zipFileIcons;
        if (zipFile == null || (entry = zipFile.getEntry(folderName + "/" + item)) == null) {
            return null;
        }
        return getBitmapFromEntry(entry);
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object getArchiveEntryBytesWithFormat(java.lang.String r6, java.lang.String r7, kotlin.coroutines.Continuation<? super ru.mrlargha.commonui.utils.ArchiveEntryBytes> r8) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.commonui.utils.UtilsKt.getArchiveEntryBytesWithFormat(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final Bitmap getBitmapFromEntry(ZipEntry zipEntry) {
        Bitmap cachedIconBitmap;
        String name = zipEntry.getName();
        Intrinsics.checkNotNull(name);
        Bitmap cachedIconBitmap2 = getCachedIconBitmap(name);
        if (cachedIconBitmap2 != null) {
            return cachedIconBitmap2;
        }
        synchronized (iconDecodeLocks[(name.hashCode() & Integer.MAX_VALUE) % 4]) {
            cachedIconBitmap = getCachedIconBitmap(name);
            if (cachedIconBitmap == null) {
                cachedIconBitmap = decodeBitmapFromEntry$default(zipEntry, 0, 2, null);
                if (cachedIconBitmap != null) {
                    iconBitmapCache.put(name, cachedIconBitmap);
                } else {
                    cachedIconBitmap = null;
                }
            }
        }
        return cachedIconBitmap;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object loadInventoryIconFromArchiveEntry(java.lang.String r8, kotlin.coroutines.Continuation<? super android.graphics.Bitmap> r9) {
        /*
            boolean r0 = r9 instanceof ru.mrlargha.commonui.utils.UtilsKt$loadInventoryIconFromArchiveEntry$1
            if (r0 == 0) goto L14
            r0 = r9
            ru.mrlargha.commonui.utils.UtilsKt$loadInventoryIconFromArchiveEntry$1 r0 = (ru.mrlargha.commonui.utils.UtilsKt$loadInventoryIconFromArchiveEntry$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r9 = r0.label
            int r9 = r9 - r2
            r0.label = r9
            goto L19
        L14:
            ru.mrlargha.commonui.utils.UtilsKt$loadInventoryIconFromArchiveEntry$1 r0 = new ru.mrlargha.commonui.utils.UtilsKt$loadInventoryIconFromArchiveEntry$1
            r0.<init>(r9)
        L19:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L49
            if (r2 != r3) goto L41
            java.lang.Object r8 = r0.L$4
            kotlinx.coroutines.sync.Mutex r8 = (kotlinx.coroutines.sync.Mutex) r8
            java.lang.Object r1 = r0.L$3
            kotlinx.coroutines.sync.Mutex r1 = (kotlinx.coroutines.sync.Mutex) r1
            java.lang.Object r1 = r0.L$2
            java.util.zip.ZipEntry r1 = (java.util.zip.ZipEntry) r1
            java.lang.Object r2 = r0.L$1
            kotlin.coroutines.CoroutineContext r2 = (kotlin.coroutines.CoroutineContext) r2
            java.lang.Object r0 = r0.L$0
            java.lang.String r0 = (java.lang.String) r0
            kotlin.ResultKt.throwOnFailure(r9)
            r5 = r8
            r8 = r0
            goto L8f
        L41:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L49:
            kotlin.ResultKt.throwOnFailure(r9)
            ru.mrlargha.commonui.utils.UtilsKt$inventoryIconBitmapCache$1 r9 = ru.mrlargha.commonui.utils.UtilsKt.inventoryIconBitmapCache
            android.util.LruCache r9 = (android.util.LruCache) r9
            android.graphics.Bitmap r9 = getCachedBitmap(r9, r8)
            if (r9 == 0) goto L57
            return r9
        L57:
            kotlin.coroutines.CoroutineContext r2 = r0.getContext()
            kotlinx.coroutines.JobKt.ensureActive(r2)
            java.util.zip.ZipFile r9 = ru.mrlargha.commonui.utils.UtilsKt.zipFileIcons
            if (r9 == 0) goto Lb3
            java.util.zip.ZipEntry r9 = r9.getEntry(r8)
            if (r9 != 0) goto L69
            goto Lb3
        L69:
            kotlinx.coroutines.sync.Mutex[] r5 = ru.mrlargha.commonui.utils.UtilsKt.inventoryIconDecodeMutexes
            int r6 = r8.hashCode()
            r7 = 2147483647(0x7fffffff, float:NaN)
            r6 = r6 & r7
            int r6 = r6 % 4
            r5 = r5[r6]
            r0.L$0 = r8
            r0.L$1 = r2
            r0.L$2 = r9
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r0.L$3 = r6
            r0.L$4 = r5
            r0.label = r3
            java.lang.Object r0 = r5.lock(r4, r0)
            if (r0 != r1) goto L8e
            return r1
        L8e:
            r1 = r9
        L8f:
            kotlinx.coroutines.JobKt.ensureActive(r2)     // Catch: java.lang.Throwable -> Lae
            ru.mrlargha.commonui.utils.UtilsKt$inventoryIconBitmapCache$1 r9 = ru.mrlargha.commonui.utils.UtilsKt.inventoryIconBitmapCache     // Catch: java.lang.Throwable -> Lae
            r0 = r9
            android.util.LruCache r0 = (android.util.LruCache) r0     // Catch: java.lang.Throwable -> Lae
            android.graphics.Bitmap r0 = getCachedBitmap(r0, r8)     // Catch: java.lang.Throwable -> Lae
            if (r0 != 0) goto Laa
            r0 = 256(0x100, float:3.59E-43)
            android.graphics.Bitmap r0 = decodeBitmapFromEntry(r1, r0)     // Catch: java.lang.Throwable -> Lae
            if (r0 == 0) goto La9
            r9.put(r8, r0)     // Catch: java.lang.Throwable -> Lae
            goto Laa
        La9:
            r0 = r4
        Laa:
            r5.unlock(r4)
            return r0
        Lae:
            r8 = move-exception
            r5.unlock(r4)
            throw r8
        Lb3:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.commonui.utils.UtilsKt.loadInventoryIconFromArchiveEntry(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private static final Bitmap getCachedIconBitmap(String str) {
        return getCachedBitmap(iconBitmapCache, str);
    }

    private static final Bitmap getCachedBitmap(LruCache<String, Bitmap> lruCache, String str) {
        Bitmap bitmap = lruCache.get(str);
        if (bitmap == null) {
            return null;
        }
        if (bitmap.isRecycled()) {
            lruCache.remove(str);
            return null;
        }
        return bitmap;
    }

    static Bitmap decodeBitmapFromEntry$default(ZipEntry zipEntry, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 1024;
        }
        return decodeBitmapFromEntry(zipEntry, i);
    }

    private static final Bitmap decodeBitmapFromEntry(ZipEntry zipEntry, int i) {
        ZipFile zipFile = zipFileIcons;
        if (zipFile == null) {
            return null;
        }
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            options.inScaled = false;
            InputStream inputStream = zipFile.getInputStream(zipEntry);
            try {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 32768);
                BitmapFactory.decodeStream(bufferedInputStream, null, options);
                CloseableKt.closeFinally(bufferedInputStream, null);
                CloseableKt.closeFinally(inputStream, null);
                int i2 = options.outWidth;
                int i3 = options.outHeight;
                if (i2 <= 0 || i3 <= 0) {
                    return null;
                }
                int calculateInSampleSizeToMax = calculateInSampleSizeToMax(i2, i3, i);
                BitmapFactory.Options options2 = new BitmapFactory.Options();
                options2.inSampleSize = calculateInSampleSizeToMax;
                options2.inDither = true;
                options2.inScaled = false;
                options2.inPreferredConfig = Bitmap.Config.RGB_565;
                inputStream = zipFile.getInputStream(zipEntry);
                try {
                    BufferedInputStream bufferedInputStream2 = new BufferedInputStream(inputStream, 32768);
                    Bitmap decodeStream = BitmapFactory.decodeStream(bufferedInputStream2, null, options2);
                    CloseableKt.closeFinally(bufferedInputStream2, null);
                    CloseableKt.closeFinally(inputStream, null);
                    if (decodeStream == null) {
                        return null;
                    }
                    if (decodeStream.getWidth() > i || decodeStream.getHeight() > i) {
                        float f = i;
                        float min = Math.min(f / decodeStream.getWidth(), f / decodeStream.getHeight());
                        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(decodeStream, RangesKt.coerceAtLeast((int) (decodeStream.getWidth() * min), 1), RangesKt.coerceAtLeast((int) (decodeStream.getHeight() * min), 1), true);
                        Intrinsics.checkNotNullExpressionValue(createScaledBitmap, "createScaledBitmap(...)");
                        if (createScaledBitmap != decodeStream) {
                            decodeStream.recycle();
                        }
                        return createScaledBitmap;
                    }
                    return decodeStream;
                } finally {
                }
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        } catch (Throwable unused) {
            return null;
        }
    }

    private static final int calculateInSampleSizeToMax(int i, int i2, int i3) {
        int i4 = 1;
        int i5 = i;
        int i6 = i2;
        while (true) {
            if (i5 <= i3 && i6 <= i3) {
                return i4;
            }
            i4 <<= 1;
            i5 = i / i4;
            i6 = i2 / i4;
        }
    }

    public static final <T> T applyIf(T t, Function1<? super T, Boolean> predicate, Function1<? super T, Unit> block) {
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        Intrinsics.checkNotNullParameter(block, "block");
        if (predicate.invoke(t).booleanValue()) {
            block.invoke(t);
        }
        return t;
    }

    public static final boolean setDragClick(InventoryItem itemVal, View view) {
        Intrinsics.checkNotNullParameter(itemVal, "itemVal");
        Intrinsics.checkNotNullParameter(view, "view");
        view.startDragAndDrop(ClipData.newPlainText("", ""), new View.DragShadowBuilder(view), new InventoryDragState(InventoryItem.copy$default(itemVal, 0, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, false, false, null, null, null, null, null, null, null, 268173311, null), view), 0);
        return true;
    }

    public static final InventoryDragState getInventoryDragState(DragEvent dragEvent) {
        Intrinsics.checkNotNullParameter(dragEvent, "<this>");
        Object localState = dragEvent.getLocalState();
        if (localState instanceof InventoryDragState) {
            return (InventoryDragState) localState;
        }
        return null;
    }

    public static final String updateJsonString(String jsonString) {
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        JsonObject jsonObject = (JsonObject) new Gson().fromJson(jsonString, (Class<Object>) JsonObject.class);
        jsonObject.remove("photoBitmap");
        String json = new Gson().toJson((JsonElement) jsonObject);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public static final int getColorTint(int i) {
        return Color.argb(i & 255, (i >> 24) & 255, (i >> 16) & 255, (i >> 8) & 255);
    }

    public static final String getJsonFromAssets(Context context, String fileName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        try {
            InputStream open = context.getAssets().open(fileName);
            Intrinsics.checkNotNullExpressionValue(open, "open(...)");
            byte[] bArr = new byte[open.available()];
            open.read(bArr);
            open.close();
            return new String(bArr, Charsets.UTF_8);
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static final int nextMultipleOfFive(int i) {
        return ((i + 4) / 5) * 5;
    }

    public static final List<String> getItemsDescription(Activity targetActivity) {
        Intrinsics.checkNotNullParameter(targetActivity, "targetActivity");
        if (isArizonaType()) {
            List<String> mutableList = CollectionsKt.toMutableList((Collection) ConstantsKt.getItemsDescription());
            int id = ItemTypes.ITEM_TYPE_GUN_SKIN.getId();
            String string = targetActivity.getString(R.string.inventory_gun_skin_description);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            mutableList.set(id, string);
            int id2 = ItemTypes.ITEM_TYPE_STRIPE_WEAPON.getId();
            String string2 = targetActivity.getString(R.string.inventory_stripe_weapon_description);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            mutableList.set(id2, string2);
            int id3 = ItemTypes.ITEM_TYPE_GRAPHIC_PRESET.getId();
            String string3 = targetActivity.getString(R.string.inventory_graphic_preset_description);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            mutableList.set(id3, string3);
            int id4 = ItemTypes.ITEM_TYPE_VEH_NUMBER_FRAME.getId();
            String string4 = targetActivity.getString(R.string.inventory_veh_number_frame_description);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            mutableList.set(id4, string4);
            return mutableList;
        }
        return ConstantsKt.getRodinaItemsDescription();
    }

    public static final void setDrawableEnd(TextView view, int i, Activity targetActivity) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(targetActivity, "targetActivity");
        view.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, ContextCompat.getDrawable(targetActivity, i), (Drawable) null);
    }

    public static final void setDrawableEnd(EditText view, int i, Activity targetActivity) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(targetActivity, "targetActivity");
        view.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, ContextCompat.getDrawable(targetActivity, i), (Drawable) null);
    }

    public static final String deleteSvgWord(String svg) {
        Intrinsics.checkNotNullParameter(svg, "svg");
        return StringsKt.replace$default(svg, ".svg", "", false, 4, (Object) null);
    }

    public static final void setImage(ImageView imageView, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        imageView.setImageBitmap(bitmap);
    }

    public static final void setNotLoadedImage(ImageView imageView, Context context) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Intrinsics.checkNotNullParameter(context, "context");
        imageView.setImageResource(R.drawable.baseline_warning_24);
    }

    public static void checkItemsName$default(Context context, boolean z, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = null;
        }
        checkItemsName(context, z, function1);
    }

    public static final void checkItemsName(Context context, boolean z, Function1<? super Boolean, Unit> function1) {
        boolean z2;
        boolean z3;
        Object mNconstructorimpl;
        Intrinsics.checkNotNullParameter(context, "context");
        String inventoryCatalogKey = InventoryCatalogKt.inventoryCatalogKey(z);
        synchronized (inventoryCatalogLoadLock) {
            z2 = !itemsName.isEmpty() && Intrinsics.areEqual(inventoryCatalogSourceKey, inventoryCatalogKey);
            if (z2) {
                z3 = false;
            } else {
                if (function1 != null) {
                    Map<String, List<Function1<Boolean, Unit>>> map = inventoryCatalogCallbacks;
                    ArrayList arrayList = map.get(inventoryCatalogKey);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        map.put(inventoryCatalogKey, arrayList);
                    }
                    arrayList.add(function1);
                }
                z3 = inventoryCatalogLoadingKeys.add(inventoryCatalogKey);
            }
            Unit unit = Unit.INSTANCE;
        }
        if (z2) {
            if (function1 != null) {
                dispatchInventoryCatalogCallback(function1, true);
            }
        } else if (z3) {
            try {
                Result.Companion companion = Result.Companion;
                Context applicationContext = context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                ArizonaRetrofit arizonaRetrofit = new ArizonaRetrofit(applicationContext, 0);
                mNconstructorimpl = Result.mNconstructorimpl(TuplesKt.to(arizonaRetrofit, ArizonaRetrofit.create$default(arizonaRetrofit, InventoryApi.class, false, null, null, 14, null)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                mNconstructorimpl = Result.mNconstructorimpl(ResultKt.createFailure(th));
            }
            Throwable mNexceptionOrNullimpl = Result.mNexceptionOrNullimpl(mNconstructorimpl);
            if (mNexceptionOrNullimpl != null) {
                Log.e("InventoryCatalog", "Unable to create catalog '" + inventoryCatalogKey + "' request", mNexceptionOrNullimpl);
                BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().getImmediate()), null, null, new UtilsKt$checkItemsName$clientAndApi$2$1(inventoryCatalogKey, null), 3, null);
                return;
            }
            Pair pair = (Pair) mNconstructorimpl;
            BuildersKt.launch$default(((ArizonaRetrofit) pair.component1()).getScope(), Dispatchers.getIO(), null, new UtilsKt$checkItemsName$3((InventoryApi) pair.component2(), inventoryCatalogKey, null), 2, null);
        }
    }

    private static final void dispatchInventoryCatalogCallback(Function1<? super Boolean, Unit> function1, boolean z) {
        BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().getImmediate()), null, null, new UtilsKt$dispatchInventoryCatalogCallback$1(function1, z, null), 3, null);
    }

    public static final Object completeInventoryCatalogLoad(String str, List<ItemsInfo> list, boolean z, Continuation<? super Unit> continuation) {
        List<Function1<Boolean, Unit>> remove;
        synchronized (inventoryCatalogLoadLock) {
            if (list != null) {
                setItemsName(list);
                inventoryCatalogSourceKey = str;
            }
            inventoryCatalogLoadingKeys.remove(str);
            remove = inventoryCatalogCallbacks.remove(str);
            if (remove == null) {
                remove = CollectionsKt.emptyList();
            }
        }
        Object withContext = BuildersKt.withContext(NonCancellable.INSTANCE.plus(Dispatchers.getMain()), new UtilsKt$completeInventoryCatalogLoad$2(remove, z, null), continuation);
        return withContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? withContext : Unit.INSTANCE;
    }

    public static void getItemsJson$default(Context context, int i, File file, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            file = context.getExternalFilesDir(null);
        }
        getItemsJson(context, i, file);
    }

    public static final void getItemsJson(Context context, int i, File file) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (file == null) {
            Log.w("getItemsJson", "External files dir is null");
        } else {
            BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new UtilsKt$getItemsJson$1(i, file, context, null), 3, null);
        }
    }

    public static final void sendData(IBackendNotifier frontendNotifier, int i, InventoryItem fromItem, InventoryItem toItem) {
        long j;
        Intrinsics.checkNotNullParameter(frontendNotifier, "frontendNotifier");
        Intrinsics.checkNotNullParameter(fromItem, "fromItem");
        Intrinsics.checkNotNullParameter(toItem, "toItem");
        if (fromItem.getAmount() != null) {
            Long amount = fromItem.getAmount();
            j = amount != null ? amount.longValue() : 0L;
        } else {
            j = 1;
        }
        long j2 = j;
        if (fromItem.getSlot() == toItem.getSlot() && fromItem.getInventoryType() == toItem.getInventoryType()) {
            Log.d("TAG_SEND", "EQUAL ITEMS");
            return;
        }
        Log.d("TAG_SEND", "backendID: " + i + " ====== from : " + fromItem + " ===== toItem : " + toItem);
        byte[] bytes = StringKt.toStringJson(new InventorySendRequest(new ChangeFromSlot(fromItem.getSlot(), fromItem.getInventoryType(), j2, fromItem.getId()), new ChangeToSlot(toItem.getSlot(), toItem.getInventoryType()))).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        frontendNotifier.clickedWrapper(i, -1, 1, bytes);
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final ru.mrlargha.commonui.elements.inventory.domain.models.InventoryItem updateInventoryItem(ru.mrlargha.commonui.elements.inventory.domain.models.InventoryItem r34, ru.mrlargha.commonui.elements.inventory.domain.models.InventoryItem r35) {
        /*
            Method dump skipped, instructions count: 409
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.commonui.utils.UtilsKt.updateInventoryItem(ru.mrlargha.commonui.elements.inventory.domain.models.InventoryItem, ru.mrlargha.commonui.elements.inventory.domain.models.InventoryItem):ru.mrlargha.commonui.elements.inventory.domain.models.InventoryItem");
    }

    public static final String convertPngToWebp(String png) {
        Intrinsics.checkNotNullParameter(png, "png");
        return StringsKt.replace$default(png, "png", "webp", false, 4, (Object) null);
    }

    public static final String defineArzMenuText(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (i == ArzInventoryButtonTypes.BUTTON_INVENTORY.ordinal()) {
            String string = context.getString(R.string.inventory);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        } else if (i == ArzInventoryButtonTypes.BUTTON_CAR_INVENTORY.ordinal()) {
            String string2 = context.getString(R.string.my_transport);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        } else if (i == ArzInventoryButtonTypes.BUTTON_CHEST.ordinal()) {
            String string3 = context.getString(R.string.warehouse_chest);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            return string3;
        } else if (i == ArzInventoryButtonTypes.BUTTON_HOTEL_ROOM.ordinal()) {
            String string4 = context.getString(R.string.warehouse_house);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            return string4;
        } else if (i == ArzInventoryButtonTypes.BUTTON_TRUNK.ordinal()) {
            String string5 = context.getString(R.string.warehouse_trunk);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            return string5;
        } else if (i == ArzInventoryButtonTypes.BUTTON_FAM_FLAT.ordinal()) {
            String string6 = context.getString(R.string.warehouse_family);
            Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
            return string6;
        } else if (i == ArzInventoryButtonTypes.BUTTON_HOUSE.ordinal()) {
            String string7 = context.getString(R.string.warehouse_house);
            Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
            return string7;
        } else if (i == ArzInventoryButtonTypes.BUTTON_TRAILER.ordinal()) {
            String string8 = context.getString(R.string.warehouse_house);
            Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
            return string8;
        } else if (i == ArzInventoryButtonTypes.BUTTON_STOREHOUSE.ordinal()) {
            String string9 = context.getString(R.string.warehouse_storehouse);
            Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
            return string9;
        } else if (i == ArzInventoryButtonTypes.BUTTON_PAWNSHOP.ordinal()) {
            String string10 = context.getString(R.string.warehouse_lombard_menu);
            Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
            return string10;
        } else if (i == ArzInventoryButtonTypes.BUTTON_TRASH.ordinal()) {
            String string11 = context.getString(R.string.warehouse_trash);
            Intrinsics.checkNotNullExpressionValue(string11, "getString(...)");
            return string11;
        } else if (i == ArzInventoryButtonTypes.BUTTON_SECURITY.ordinal()) {
            String string12 = context.getString(R.string.security_guards);
            Intrinsics.checkNotNullExpressionValue(string12, "getString(...)");
            return string12;
        } else if (i == ArzInventoryButtonTypes.BUTTON_CARS.ordinal()) {
            String string13 = context.getString(R.string.my_transport);
            Intrinsics.checkNotNullExpressionValue(string13, "getString(...)");
            return string13;
        } else if (i == ArzInventoryButtonTypes.BUTTON_BIZ.ordinal()) {
            String string14 = context.getString(R.string.my_businesses);
            Intrinsics.checkNotNullExpressionValue(string14, "getString(...)");
            return string14;
        } else if (i == ArzInventoryButtonTypes.BUTTON_HOUSES.ordinal()) {
            String string15 = context.getString(R.string.my_houses);
            Intrinsics.checkNotNullExpressionValue(string15, "getString(...)");
            return string15;
        } else {
            return "";
        }
    }

    public static final String defineRodMenuText(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (i == RodInventoryButtonTypes.BUTTON_INVENTORY.ordinal()) {
            String string = context.getString(R.string.inventory);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        } else if (i == RodInventoryButtonTypes.BUTTON_CAR_INVENTORY.ordinal()) {
            String string2 = context.getString(R.string.my_transport);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        } else if (i == RodInventoryButtonTypes.BUTTON_TRASH.ordinal()) {
            String string3 = context.getString(R.string.warehouse_trash);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            return string3;
        } else if (i == RodInventoryButtonTypes.BUTTON_TRUNK.ordinal()) {
            String string4 = context.getString(R.string.warehouse_trunk);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            return string4;
        } else if (i == RodInventoryButtonTypes.BUTTON_HOUSE.ordinal()) {
            String string5 = context.getString(R.string.warehouse_home_wardrobe);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            return string5;
        } else if (i == RodInventoryButtonTypes.BUTTON_DRAWER.ordinal()) {
            String string6 = context.getString(R.string.warehouse_nightstand);
            Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
            return string6;
        } else if (i == RodInventoryButtonTypes.BUTTON_SHIP.ordinal()) {
            String string7 = context.getString(R.string.warehouse_ship);
            Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
            return string7;
        } else if (i == RodInventoryButtonTypes.BUTTON_CAMPER.ordinal()) {
            String string8 = context.getString(R.string.warehouse_motorhome);
            Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
            return string8;
        } else if (i == RodInventoryButtonTypes.BUTTON_BANK_VAULT.ordinal()) {
            String string9 = context.getString(R.string.warehouse_bank_vault);
            Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
            return string9;
        } else if (i == RodInventoryButtonTypes.BUTTON_FRACTION_WAREHOUSE.ordinal()) {
            String string10 = context.getString(R.string.warehouse_fraction);
            Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
            return string10;
        } else if (i == RodInventoryButtonTypes.BUTTON_FAMILY_WAREHOUSE.ordinal()) {
            String string11 = context.getString(R.string.warehouse_family);
            Intrinsics.checkNotNullExpressionValue(string11, "getString(...)");
            return string11;
        } else if (i == RodInventoryButtonTypes.BUTTON_GARDENING_BARN.ordinal()) {
            String string12 = context.getString(R.string.warehouse_barn);
            Intrinsics.checkNotNullExpressionValue(string12, "getString(...)");
            return string12;
        } else if (i == RodInventoryButtonTypes.BUTTON_GARAGE.ordinal()) {
            String string13 = context.getString(R.string.garage);
            Intrinsics.checkNotNullExpressionValue(string13, "getString(...)");
            return string13;
        } else if (i == RodInventoryButtonTypes.BUTTON_SECURITY.ordinal()) {
            String string14 = context.getString(R.string.security_guards);
            Intrinsics.checkNotNullExpressionValue(string14, "getString(...)");
            return string14;
        } else if (i == RodInventoryButtonTypes.BUTTON_CARS.ordinal()) {
            String string15 = context.getString(R.string.my_transport);
            Intrinsics.checkNotNullExpressionValue(string15, "getString(...)");
            return string15;
        } else if (i == RodInventoryButtonTypes.BUTTON_BIZ.ordinal()) {
            String string16 = context.getString(R.string.my_businesses);
            Intrinsics.checkNotNullExpressionValue(string16, "getString(...)");
            return string16;
        } else if (i == RodInventoryButtonTypes.BUTTON_HOUSES.ordinal()) {
            String string17 = context.getString(R.string.my_houses);
            Intrinsics.checkNotNullExpressionValue(string17, "getString(...)");
            return string17;
        } else if (i == RodInventoryButtonTypes.BUTTON_TRAILER.ordinal()) {
            String string18 = context.getString(R.string.trailer);
            Intrinsics.checkNotNullExpressionValue(string18, "getString(...)");
            return string18;
        } else if (i == RodInventoryButtonTypes.BUTTON_LABORATORY.ordinal()) {
            String string19 = context.getString(R.string.warehouse_laboratory);
            Intrinsics.checkNotNullExpressionValue(string19, "getString(...)");
            return string19;
        } else if (i == RodInventoryButtonTypes.BUTTON_WAREHOUSE_GARAGE.ordinal()) {
            String string20 = context.getString(R.string.garage);
            Intrinsics.checkNotNullExpressionValue(string20, "getString(...)");
            return string20;
        } else if (i == RodInventoryButtonTypes.BUTTON_LABORATORY_LOOT.ordinal()) {
            String string21 = context.getString(R.string.warehouse_laboratory_loot);
            Intrinsics.checkNotNullExpressionValue(string21, "getString(...)");
            return string21;
        } else {
            return "";
        }
    }

    public static final String getDeviceName() {
        String str = Build.MANUFACTURER;
        if (str == null) {
            str = "";
        }
        String str2 = Build.MODEL;
        String str3 = str2 != null ? str2 : "";
        if (StringsKt.startsWith$default(str3, str, false, 2, (Object) null)) {
            return capitalize(str3);
        }
        return capitalize(str) + " " + str3;
    }

    private static final String capitalize(String str) {
        String str2 = str;
        if (str2 == null || str2.length() == 0) {
            return "";
        }
        char charAt = str.charAt(0);
        if (Character.isUpperCase(charAt)) {
            return str;
        }
        char upperCase = Character.toUpperCase(charAt);
        String substring = str.substring(1);
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        return upperCase + substring;
    }

    public static final boolean getArizonaType(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return isArizonaType();
    }

    public static final ServerInfoItem getServerId(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences baseShredPref = getBaseShredPref(context);
        int i = baseShredPref.getInt(ru.mrlargha.commonui.elements.hud.presentation.models.SharedPreferenceKeys.SERVER_ID.getKeyName(), 0);
        String string = baseShredPref.getString(ru.mrlargha.commonui.elements.hud.presentation.models.SharedPreferenceKeys.API_TOKEN.getKeyName(), "");
        return new ServerInfoItem(string != null ? string : "", i, baseShredPref.getInt(ru.mrlargha.commonui.elements.hud.presentation.models.SharedPreferenceKeys.ACCOUNT_ID.getKeyName(), 0));
    }

    public static final void saveGameServerPort(Context context, Integer num) {
        Intrinsics.checkNotNullParameter(context, "context");
        getBaseShredPref(context).edit().putInt(ru.mrlargha.commonui.elements.hud.presentation.models.SharedPreferenceKeys.SERVER_PORT.getKeyName(), num != null ? num.intValue() : 0).apply();
    }

    public static final Integer getGameServerPort(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Integer valueOf = Integer.valueOf(getBaseShredPref(context).getInt(ru.mrlargha.commonui.elements.hud.presentation.models.SharedPreferenceKeys.SERVER_PORT.getKeyName(), 0));
        if (valueOf.intValue() > 0) {
            return valueOf;
        }
        return null;
    }

    public static final String formatNumberWithSpaces(int i) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format("%,d", Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return StringsKt.replace$default(format, StringUtils.COMMA, " ", false, 4, (Object) null);
    }

    public static final String formatTime(long j) {
        long j2 = j / 1000;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j2 / 60), Long.valueOf(j2 % 60)}, 2));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    public static final void setTextColoredFromSeparator(TextView textView, String fullText, char c, int i) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(fullText, "fullText");
        String str = fullText;
        int indexOf$default = StringsKt.indexOf$default((CharSequence) str, c, 0, false, 6, (Object) null);
        if (indexOf$default == -1) {
            textView.setText(str);
            return;
        }
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new ForegroundColorSpan(i), indexOf$default, fullText.length(), 33);
        textView.setText(spannableString);
    }

    public static final void setColoredTextBeforeDot(TextView textView, String fullText, int i) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(fullText, "fullText");
        String str = fullText;
        int indexOf$default = StringsKt.indexOf$default((CharSequence) str, '.', 0, false, 6, (Object) null);
        if (indexOf$default == -1) {
            textView.setText(str);
            return;
        }
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new ForegroundColorSpan(i), 0, indexOf$default, 33);
        textView.setText(spannableString);
    }

    public static final SharedPreferences getBaseShredPref(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        SharedPreferences sharedPreferences = context.getSharedPreferences("flavorType", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object loadGifFromZipAsync(android.widget.ImageView r5, java.lang.String r6, java.lang.String r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            boolean r0 = r8 instanceof ru.mrlargha.commonui.utils.UtilsKt$loadGifFromZipAsync$1
            if (r0 == 0) goto L14
            r0 = r8
            ru.mrlargha.commonui.utils.UtilsKt$loadGifFromZipAsync$1 r0 = (ru.mrlargha.commonui.utils.UtilsKt$loadGifFromZipAsync$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r8 = r0.label
            int r8 = r8 - r2
            r0.label = r8
            goto L19
        L14:
            ru.mrlargha.commonui.utils.UtilsKt$loadGifFromZipAsync$1 r0 = new ru.mrlargha.commonui.utils.UtilsKt$loadGifFromZipAsync$1
            r0.<init>(r8)
        L19:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3e
            if (r2 != r3) goto L36
            java.lang.Object r5 = r0.L$2
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r5 = r0.L$1
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r5 = r0.L$0
            android.widget.ImageView r5 = (android.widget.ImageView) r5
            kotlin.ResultKt.throwOnFailure(r8)
            goto L66
        L36:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3e:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.CoroutineDispatcher r8 = kotlinx.coroutines.Dispatchers.getIO()
            kotlin.coroutines.CoroutineContext r8 = (kotlin.coroutines.CoroutineContext) r8
            ru.mrlargha.commonui.utils.UtilsKt$loadGifFromZipAsync$bytes$1 r2 = new ru.mrlargha.commonui.utils.UtilsKt$loadGifFromZipAsync$bytes$1
            r4 = 0
            r2.<init>(r6, r7, r4)
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            r0.L$0 = r5
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$1 = r6
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$2 = r6
            r0.label = r3
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r8, r2, r0)
            if (r8 != r1) goto L66
            return r1
        L66:
            byte[] r8 = (byte[]) r8
            if (r8 != 0) goto L6d
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L6d:
            r6 = r5
            android.view.View r6 = (android.view.View) r6
            com.bumptech.glide.RequestManager r6 = com.bumptech.glide.Glide.with(r6)
            com.bumptech.glide.RequestBuilder r6 = r6.asGif()
            com.bumptech.glide.RequestBuilder r6 = r6.load(r8)
            com.bumptech.glide.load.engine.DiskCacheStrategy r7 = com.bumptech.glide.load.engine.DiskCacheStrategy.DATA
            com.bumptech.glide.request.BaseRequestOptions r6 = r6.diskCacheStrategy(r7)
            com.bumptech.glide.RequestBuilder r6 = (com.bumptech.glide.RequestBuilder) r6
            r6.into(r5)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.commonui.utils.UtilsKt.loadGifFromZipAsync(android.widget.ImageView, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static void gifLoadFromCdn$default(ImageView imageView, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "";
        }
        gifLoadFromCdn(imageView, str, str2);
    }

    public static final void gifLoadFromCdn(ImageView imageView, String url, String fallbackImage) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(fallbackImage, "fallbackImage");
        ImageView imageView2 = imageView;
        RequestBuilder<Drawable> load = Glide.with(imageView2).load(fallbackImage);
        Intrinsics.checkNotNullExpressionValue(load, "load(...)");
        Glide.with(imageView2).asGif().load(url).placeholder(R.drawable.loading_gif).error((Object) load).into(imageView);
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object gifGetFromZipAcyncGif(android.widget.ImageView r5, java.lang.String r6, java.lang.String r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            boolean r0 = r8 instanceof ru.mrlargha.commonui.utils.UtilsKt$gifGetFromZipAcyncGif$1
            if (r0 == 0) goto L14
            r0 = r8
            ru.mrlargha.commonui.utils.UtilsKt$gifGetFromZipAcyncGif$1 r0 = (ru.mrlargha.commonui.utils.UtilsKt$gifGetFromZipAcyncGif$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r8 = r0.label
            int r8 = r8 - r2
            r0.label = r8
            goto L19
        L14:
            ru.mrlargha.commonui.utils.UtilsKt$gifGetFromZipAcyncGif$1 r0 = new ru.mrlargha.commonui.utils.UtilsKt$gifGetFromZipAcyncGif$1
            r0.<init>(r8)
        L19:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3e
            if (r2 != r3) goto L36
            java.lang.Object r5 = r0.L$2
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r5 = r0.L$1
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r5 = r0.L$0
            android.widget.ImageView r5 = (android.widget.ImageView) r5
            kotlin.ResultKt.throwOnFailure(r8)
            goto L66
        L36:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3e:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.CoroutineDispatcher r8 = kotlinx.coroutines.Dispatchers.getIO()
            kotlin.coroutines.CoroutineContext r8 = (kotlin.coroutines.CoroutineContext) r8
            ru.mrlargha.commonui.utils.UtilsKt$gifGetFromZipAcyncGif$bytes$1 r2 = new ru.mrlargha.commonui.utils.UtilsKt$gifGetFromZipAcyncGif$bytes$1
            r4 = 0
            r2.<init>(r6, r7, r4)
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            r0.L$0 = r5
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$1 = r6
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$2 = r6
            r0.label = r3
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r8, r2, r0)
            if (r8 != r1) goto L66
            return r1
        L66:
            byte[] r8 = (byte[]) r8
            if (r8 != 0) goto L6d
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L6d:
            r6 = r5
            android.view.View r6 = (android.view.View) r6
            com.bumptech.glide.RequestManager r6 = com.bumptech.glide.Glide.with(r6)
            com.bumptech.glide.RequestBuilder r6 = r6.asGif()
            com.bumptech.glide.RequestBuilder r6 = r6.load(r8)
            com.bumptech.glide.load.engine.DiskCacheStrategy r7 = com.bumptech.glide.load.engine.DiskCacheStrategy.DATA
            com.bumptech.glide.request.BaseRequestOptions r6 = r6.diskCacheStrategy(r7)
            com.bumptech.glide.RequestBuilder r6 = (com.bumptech.glide.RequestBuilder) r6
            r6.into(r5)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.commonui.utils.UtilsKt.gifGetFromZipAcyncGif(android.widget.ImageView, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object gifGetFromZipAcync(android.widget.ImageView r5, java.lang.String r6, java.lang.String r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            boolean r0 = r8 instanceof ru.mrlargha.commonui.utils.UtilsKt$gifGetFromZipAcync$1
            if (r0 == 0) goto L14
            r0 = r8
            ru.mrlargha.commonui.utils.UtilsKt$gifGetFromZipAcync$1 r0 = (ru.mrlargha.commonui.utils.UtilsKt$gifGetFromZipAcync$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r8 = r0.label
            int r8 = r8 - r2
            r0.label = r8
            goto L19
        L14:
            ru.mrlargha.commonui.utils.UtilsKt$gifGetFromZipAcync$1 r0 = new ru.mrlargha.commonui.utils.UtilsKt$gifGetFromZipAcync$1
            r0.<init>(r8)
        L19:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3e
            if (r2 != r3) goto L36
            java.lang.Object r5 = r0.L$2
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r5 = r0.L$1
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r5 = r0.L$0
            android.widget.ImageView r5 = (android.widget.ImageView) r5
            kotlin.ResultKt.throwOnFailure(r8)
            goto L66
        L36:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3e:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.CoroutineDispatcher r8 = kotlinx.coroutines.Dispatchers.getIO()
            kotlin.coroutines.CoroutineContext r8 = (kotlin.coroutines.CoroutineContext) r8
            ru.mrlargha.commonui.utils.UtilsKt$gifGetFromZipAcync$bytes$1 r2 = new ru.mrlargha.commonui.utils.UtilsKt$gifGetFromZipAcync$bytes$1
            r4 = 0
            r2.<init>(r6, r7, r4)
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            r0.L$0 = r5
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$1 = r6
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$2 = r6
            r0.label = r3
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r8, r2, r0)
            if (r8 != r1) goto L66
            return r1
        L66:
            byte[] r8 = (byte[]) r8
            if (r8 != 0) goto L6d
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L6d:
            r6 = r5
            android.view.View r6 = (android.view.View) r6
            com.bumptech.glide.RequestManager r6 = com.bumptech.glide.Glide.with(r6)
            com.bumptech.glide.RequestBuilder r6 = r6.load(r8)
            com.bumptech.glide.request.BaseRequestOptions r6 = r6.dontAnimate()
            com.bumptech.glide.RequestBuilder r6 = (com.bumptech.glide.RequestBuilder) r6
            r6.into(r5)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.commonui.utils.UtilsKt.gifGetFromZipAcync(android.widget.ImageView, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object setImageFromZipAcync(android.widget.ImageView r5, java.lang.String r6, java.lang.String r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            boolean r0 = r8 instanceof ru.mrlargha.commonui.utils.UtilsKt$setImageFromZipAcync$1
            if (r0 == 0) goto L14
            r0 = r8
            ru.mrlargha.commonui.utils.UtilsKt$setImageFromZipAcync$1 r0 = (ru.mrlargha.commonui.utils.UtilsKt$setImageFromZipAcync$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r8 = r0.label
            int r8 = r8 - r2
            r0.label = r8
            goto L19
        L14:
            ru.mrlargha.commonui.utils.UtilsKt$setImageFromZipAcync$1 r0 = new ru.mrlargha.commonui.utils.UtilsKt$setImageFromZipAcync$1
            r0.<init>(r8)
        L19:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3e
            if (r2 != r3) goto L36
            java.lang.Object r5 = r0.L$2
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r5 = r0.L$1
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r5 = r0.L$0
            android.widget.ImageView r5 = (android.widget.ImageView) r5
            kotlin.ResultKt.throwOnFailure(r8)
            goto L66
        L36:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3e:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.CoroutineDispatcher r8 = kotlinx.coroutines.Dispatchers.getIO()
            kotlin.coroutines.CoroutineContext r8 = (kotlin.coroutines.CoroutineContext) r8
            ru.mrlargha.commonui.utils.UtilsKt$setImageFromZipAcync$bytes$1 r2 = new ru.mrlargha.commonui.utils.UtilsKt$setImageFromZipAcync$bytes$1
            r4 = 0
            r2.<init>(r6, r7, r4)
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            r0.L$0 = r5
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$1 = r6
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$2 = r6
            r0.label = r3
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r8, r2, r0)
            if (r8 != r1) goto L66
            return r1
        L66:
            android.graphics.Bitmap r8 = (android.graphics.Bitmap) r8
            if (r8 != 0) goto L6d
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L6d:
            r5.setImageBitmap(r8)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.commonui.utils.UtilsKt.setImageFromZipAcync(android.widget.ImageView, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object setImageFromArchive(android.widget.ImageView r5, java.lang.String r6, int r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            boolean r0 = r8 instanceof ru.mrlargha.commonui.utils.UtilsKt$setImageFromArchive$1
            if (r0 == 0) goto L14
            r0 = r8
            ru.mrlargha.commonui.utils.UtilsKt$setImageFromArchive$1 r0 = (ru.mrlargha.commonui.utils.UtilsKt$setImageFromArchive$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r8 = r0.label
            int r8 = r8 - r2
            r0.label = r8
            goto L19
        L14:
            ru.mrlargha.commonui.utils.UtilsKt$setImageFromArchive$1 r0 = new ru.mrlargha.commonui.utils.UtilsKt$setImageFromArchive$1
            r0.<init>(r8)
        L19:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            int r5 = r0.I$0
            java.lang.Object r5 = r0.L$1
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r5 = r0.L$0
            android.widget.ImageView r5 = (android.widget.ImageView) r5
            kotlin.ResultKt.throwOnFailure(r8)
            goto L60
        L34:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3c:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.CoroutineDispatcher r8 = kotlinx.coroutines.Dispatchers.getIO()
            kotlin.coroutines.CoroutineContext r8 = (kotlin.coroutines.CoroutineContext) r8
            ru.mrlargha.commonui.utils.UtilsKt$setImageFromArchive$bitmap$1 r2 = new ru.mrlargha.commonui.utils.UtilsKt$setImageFromArchive$bitmap$1
            r4 = 0
            r2.<init>(r6, r7, r4)
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            r0.L$0 = r5
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$1 = r6
            r0.I$0 = r7
            r0.label = r3
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r8, r2, r0)
            if (r8 != r1) goto L60
            return r1
        L60:
            android.graphics.Bitmap r8 = (android.graphics.Bitmap) r8
            if (r8 == 0) goto L68
            setImage(r5, r8)
            goto L74
        L68:
            android.content.Context r6 = r5.getContext()
            java.lang.String r7 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r7)
            setNotLoadedImage(r5, r6)
        L74:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.commonui.utils.UtilsKt.setImageFromArchive(android.widget.ImageView, java.lang.String, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static Object setImageFromArchive$default(ImageView imageView, String str, int i, Continuation continuation, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = "items";
        }
        return setImageFromArchive(imageView, str, i, continuation);
    }
}

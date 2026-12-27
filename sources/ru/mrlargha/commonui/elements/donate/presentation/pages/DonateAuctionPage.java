package ru.mrlargha.commonui.elements.donate.presentation.pages;

import android.app.Activity;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.arizona.launcher.UpdateServiceContract;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.google.gson.Gson;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import ru.mrlargha.commonui.R;
import ru.mrlargha.commonui.core.IBackendNotifier;
import ru.mrlargha.commonui.databinding.DonateAuctionAmountRowBinding;
import ru.mrlargha.commonui.databinding.DonateAuctionBidBlockBinding;
import ru.mrlargha.commonui.databinding.DonateAuctionChipBinding;
import ru.mrlargha.commonui.databinding.DonateAuctionConfirmDialogBinding;
import ru.mrlargha.commonui.databinding.DonateAuctionEmptyStateBinding;
import ru.mrlargha.commonui.databinding.DonateAuctionInfoDialogBinding;
import ru.mrlargha.commonui.databinding.DonateAuctionLeaderCardBinding;
import ru.mrlargha.commonui.databinding.DonateAuctionLotsButtonBinding;
import ru.mrlargha.commonui.databinding.DonateAuctionLotsDialogBinding;
import ru.mrlargha.commonui.databinding.DonateAuctionLotsTabBinding;
import ru.mrlargha.commonui.databinding.DonateAuctionOverlayBinding;
import ru.mrlargha.commonui.databinding.DonateAuctionPageBinding;
import ru.mrlargha.commonui.databinding.DonateAuctionResultBlockBinding;
import ru.mrlargha.commonui.databinding.DonateAuctionStepChipBinding;
import ru.mrlargha.commonui.elements.donate.data.remote.apiservices.DonateApiService;
import ru.mrlargha.commonui.elements.donate.presentation.DonateOnItemCompleteListeners;
import ru.mrlargha.commonui.elements.donate.presentation.DonateSubIds;
import ru.mrlargha.commonui.elements.donate.presentation.adapters.DonateAuctionBidsAdapter;
import ru.mrlargha.commonui.elements.donate.presentation.adapters.DonateAuctionLotsAdapter;
import ru.mrlargha.commonui.elements.donate.presentation.models.DonateAuctionBid;
import ru.mrlargha.commonui.elements.donate.presentation.models.DonateAuctionBidAddedModel;
import ru.mrlargha.commonui.elements.donate.presentation.models.DonateAuctionBidModel;
import ru.mrlargha.commonui.elements.donate.presentation.models.DonateAuctionBidResultModel;
import ru.mrlargha.commonui.elements.donate.presentation.models.DonateAuctionBidsModel;
import ru.mrlargha.commonui.elements.donate.presentation.models.DonateAuctionCatalogModel;
import ru.mrlargha.commonui.elements.donate.presentation.models.DonateAuctionCurrency;
import ru.mrlargha.commonui.elements.donate.presentation.models.DonateAuctionExtendedModel;
import ru.mrlargha.commonui.elements.donate.presentation.models.DonateAuctionImage;
import ru.mrlargha.commonui.elements.donate.presentation.models.DonateAuctionInfo;
import ru.mrlargha.commonui.elements.donate.presentation.models.DonateAuctionInfoModel;
import ru.mrlargha.commonui.elements.donate.presentation.models.DonateAuctionLotCard;
import ru.mrlargha.commonui.elements.donate.presentation.models.DonateAuctionLotState;
import ru.mrlargha.commonui.elements.donate.presentation.models.DonateAuctionNotice;
import ru.mrlargha.commonui.elements.donate.presentation.models.DonateAuctionNoticeType;
import ru.mrlargha.commonui.elements.donate.presentation.models.DonateAuctionQueueModel;
import ru.mrlargha.commonui.elements.donate.presentation.models.DonateAuctionState;
import ru.mrlargha.commonui.elements.donate.presentation.models.DonateAuctionStateKt;
import ru.mrlargha.commonui.elements.donate.presentation.models.DonateAuctionStateModel;
import ru.mrlargha.commonui.elements.donate.presentation.models.DonateAuctionToastModel;
import ru.mrlargha.commonui.elements.donate.utils.DonateAuctionAnimationsKt;
import ru.mrlargha.commonui.elements.donate.utils.DonateAuctionChipStyle;
import ru.mrlargha.commonui.elements.donate.utils.DonateAuctionCounter;
import ru.mrlargha.commonui.elements.donate.utils.DonateAuctionPulse;
import ru.mrlargha.commonui.elements.donate.utils.DonateAuctionSlideInAnimator;
import ru.mrlargha.commonui.elements.donate.utils.DonateAuctionUtilsKt;
import ru.mrlargha.commonui.elements.donate.utils.DonateUtilsKt;
import ru.mrlargha.commonui.elements.keyboard.customKeyboard.KeyboardEditText;
import ru.mrlargha.commonui.utils.MapperKt;
import ru.mrlargha.commonui.utils.emoji.ChatEmoji;
import ru.mrlargha.commonui.utils.ui.ArizonaRetrofit;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
@Metadata(d1 = {"\u0000¶\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0002MP\u0018\u0000 ·\u00012\u00020\u0001:\u0004¶\u0001·\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0006\u0010R\u001a\u00020SJ\u0006\u0010T\u001a\u00020SJ\u0006\u0010U\u001a\u00020SJ\b\u0010V\u001a\u00020SH\u0016J\u0018\u0010W\u001a\u00020S2\u0006\u0010X\u001a\u00020\u00032\u0006\u0010Y\u001a\u00020GH\u0016J \u0010Z\u001a\u0004\u0018\u0001H[\"\u0006\b\u0000\u0010[\u0018\u00012\u0006\u0010Y\u001a\u00020GH\u0082\b¢\u0006\u0002\u0010\\J\u0010\u0010]\u001a\u00020S2\u0006\u0010^\u001a\u00020_H\u0002J\u0010\u0010`\u001a\u00020S2\u0006\u0010^\u001a\u00020aH\u0002J\u0010\u0010b\u001a\u00020S2\u0006\u0010^\u001a\u00020cH\u0002J\b\u0010d\u001a\u00020SH\u0002J\u0010\u0010e\u001a\u00020S2\u0006\u0010^\u001a\u00020fH\u0002J&\u0010g\u001a\u00020S2\u0006\u0010X\u001a\u00020\u00032\b\b\u0002\u0010h\u001a\u00020\u00032\n\b\u0002\u0010i\u001a\u0004\u0018\u00010GH\u0002J\b\u0010j\u001a\u00020SH\u0002J\b\u0010k\u001a\u00020SH\u0002J\u0012\u0010l\u001a\u00020S2\b\u0010^\u001a\u0004\u0018\u00010\u001fH\u0002J\b\u0010m\u001a\u00020SH\u0002J\b\u0010n\u001a\u00020SH\u0002J\u0010\u0010o\u001a\u00020S2\u0006\u0010^\u001a\u00020\u001fH\u0002J\u0018\u0010p\u001a\u00020S2\u0006\u0010^\u001a\u00020\u001f2\u0006\u0010q\u001a\u00020#H\u0002J\u0010\u0010r\u001a\u00020S2\u0006\u0010^\u001a\u00020\u001fH\u0002J\u0010\u0010s\u001a\u00020#2\u0006\u0010^\u001a\u00020\u001fH\u0002J\u0010\u0010t\u001a\u00020S2\u0006\u0010^\u001a\u00020\u001fH\u0002J(\u0010u\u001a\u00020S2\u0006\u0010v\u001a\u00020w2\u0006\u0010x\u001a\u00020\u00032\u0006\u0010y\u001a\u00020!2\u0006\u0010z\u001a\u00020GH\u0002J\u0010\u0010{\u001a\u00020S2\u0006\u0010^\u001a\u00020\u001fH\u0002J\u0010\u0010|\u001a\u00020S2\u0006\u0010^\u001a\u00020\u001fH\u0002J\u0010\u0010}\u001a\u00020S2\u0006\u0010^\u001a\u00020\u001fH\u0002J\u001d\u0010~\u001a\u00020S*\u00020\u007f2\u0006\u0010z\u001a\u00020\u00032\u0007\u0010\u0080\u0001\u001a\u00020\u0003H\u0002J\t\u0010\u0081\u0001\u001a\u00020SH\u0002J\t\u0010\u0082\u0001\u001a\u00020SH\u0002J\t\u0010\u0083\u0001\u001a\u00020SH\u0002J\u0012\u0010\u0084\u0001\u001a\u00020S2\u0007\u0010\u0085\u0001\u001a\u00020\u0003H\u0002J\t\u0010\u0086\u0001\u001a\u00020SH\u0002J\t\u0010\u0087\u0001\u001a\u00020SH\u0002J\t\u0010\u0088\u0001\u001a\u00020!H\u0002J\u0011\u0010\u0089\u0001\u001a\u00020S2\u0006\u0010x\u001a\u00020\u0003H\u0002J\t\u0010\u008a\u0001\u001a\u00020SH\u0002J\t\u0010\u008b\u0001\u001a\u00020SH\u0002J\t\u0010\u008c\u0001\u001a\u00020SH\u0002J\u0012\u0010\u008d\u0001\u001a\u00020S2\u0007\u0010\u008e\u0001\u001a\u00020\u0003H\u0002J\u0013\u0010\u008f\u0001\u001a\u00020G2\b\u0010\u0090\u0001\u001a\u00030\u0091\u0001H\u0002J\u0013\u0010\u0092\u0001\u001a\u00020S2\b\u0010\u0093\u0001\u001a\u00030\u0094\u0001H\u0002J\t\u0010\u0095\u0001\u001a\u00020SH\u0002J\t\u0010\u0096\u0001\u001a\u00020SH\u0002J\u001a\u0010\u0097\u0001\u001a\u00020S2\u0006\u0010^\u001a\u00020\u001f2\u0007\u0010\u0098\u0001\u001a\u00020!H\u0002J3\u0010~\u001a\u00020S*\u00030\u0099\u00012\u0007\u0010\u009a\u0001\u001a\u00020\u00032\u0007\u0010\u0098\u0001\u001a\u00020!2\u0007\u0010\u009b\u0001\u001a\u00020\u00032\t\b\u0002\u0010\u009c\u0001\u001a\u00020#H\u0002J\u0012\u0010\u009d\u0001\u001a\u00020S2\u0007\u0010\u009e\u0001\u001a\u00020\u0003H\u0002J\u0013\u0010\u009f\u0001\u001a\u00020S2\b\u0010 \u0001\u001a\u00030¡\u0001H\u0002J\u0013\u0010¢\u0001\u001a\u00020S2\b\u0010 \u0001\u001a\u00030¡\u0001H\u0002J\t\u0010£\u0001\u001a\u00020SH\u0002J\u0011\u0010¤\u0001\u001a\u00020S2\u0006\u0010;\u001a\u00020#H\u0002J\u0012\u0010¥\u0001\u001a\u00020S2\u0007\u0010¦\u0001\u001a\u00020#H\u0002J\t\u0010§\u0001\u001a\u00020SH\u0002J-\u0010¨\u0001\u001a\u00020:2\u0007\u0010©\u0001\u001a\u0002012\u0007\u0010ª\u0001\u001a\u0002042\u0007\u0010«\u0001\u001a\u00020!2\u0007\u0010¬\u0001\u001a\u00020#H\u0002J\t\u0010\u00ad\u0001\u001a\u00020SH\u0002J(\u0010®\u0001\u001a\u00020S*\u00030¯\u00012\u0006\u0010z\u001a\u00020\u00032\u0007\u0010°\u0001\u001a\u00020\u00032\u0007\u0010±\u0001\u001a\u00020#H\u0002J\u0013\u0010²\u0001\u001a\u00020S2\b\u0010³\u0001\u001a\u00030´\u0001H\u0002J\t\u0010µ\u0001\u001a\u00020\u001dH\u0002R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010$\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0004\n\u0002\u0010%R\u000e\u0010&\u001a\u00020#X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010'\u001a\b\u0012\u0004\u0012\u00020)0(X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010-\u001a\u0004\u0018\u00010.X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010/\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u000201\u0018\u000100X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u00102\u001a\n\u0012\u0004\u0012\u000204\u0018\u000103X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020#X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00106\u001a\u0004\u0018\u000107X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020#X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u00109\u001a\b\u0012\u0004\u0012\u00020:03X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010;\u001a\b\u0012\u0004\u0012\u00020:03X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020>X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020@X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020@X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020CX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010D\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0004\n\u0002\u0010ER\u0010\u0010F\u001a\u0004\u0018\u00010GX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010H\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0004\n\u0002\u0010ER\u000e\u0010I\u001a\u00020JX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020JX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010L\u001a\u00020MX\u0082\u0004¢\u0006\u0004\n\u0002\u0010NR\u0010\u0010O\u001a\u00020PX\u0082\u0004¢\u0006\u0004\n\u0002\u0010Q¨\u0006¸\u0001"}, d2 = {"Lru/mrlargha/commonui/elements/donate/presentation/pages/DonateAuctionPage;", "Lru/mrlargha/commonui/elements/donate/presentation/pages/DonatePage;", "backendId", "", "targetActivity", "Landroid/app/Activity;", "onItemCompleteListeners", "Lru/mrlargha/commonui/elements/donate/presentation/DonateOnItemCompleteListeners;", "binding", "Lru/mrlargha/commonui/databinding/DonateAuctionPageBinding;", "overlay", "Lru/mrlargha/commonui/databinding/DonateAuctionOverlayBinding;", "<init>", "(ILandroid/app/Activity;Lru/mrlargha/commonui/elements/donate/presentation/DonateOnItemCompleteListeners;Lru/mrlargha/commonui/databinding/DonateAuctionPageBinding;Lru/mrlargha/commonui/databinding/DonateAuctionOverlayBinding;)V", "getBinding", "()Lru/mrlargha/commonui/databinding/DonateAuctionPageBinding;", "mainHandler", "Landroid/os/Handler;", "bidsAdapter", "Lru/mrlargha/commonui/elements/donate/presentation/adapters/DonateAuctionBidsAdapter;", "lotsAdapter", "Lru/mrlargha/commonui/elements/donate/presentation/adapters/DonateAuctionLotsAdapter;", "retrofit", "Lru/mrlargha/commonui/utils/ui/ArizonaRetrofit;", "api", "Lru/mrlargha/commonui/elements/donate/data/remote/apiservices/DonateApiService;", "gson", "Lcom/google/gson/Gson;", "scope", "Lkotlinx/coroutines/CoroutineScope;", RemoteConfigConstants.ResponseFieldKey.STATE, "Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionState;", "serverOffsetMs", "", "pageSelected", "", "lastMinutesBound", "Ljava/lang/Boolean;", "scrollBidsToTop", "board", "", "Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionBid;", "boardLotId", UpdateServiceContract.BundleKey.REQUEST_ID, "pendingRequestId", "confirmSnapshot", "Lru/mrlargha/commonui/elements/donate/presentation/pages/DonateAuctionPage$ConfirmSnapshot;", "catalog", "", "Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionCatalogModel;", "queue", "", "Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionQueueModel;", "lotsError", "lotsJob", "Lkotlinx/coroutines/Job;", "lotsTabFinished", "upcoming", "Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionLotCard;", "finished", "infoLotId", "bidsAnimator", "Lru/mrlargha/commonui/elements/donate/utils/DonateAuctionSlideInAnimator;", "livePulse", "Lru/mrlargha/commonui/elements/donate/utils/DonateAuctionPulse;", "timerPulse", "priceCounter", "Lru/mrlargha/commonui/elements/donate/utils/DonateAuctionCounter;", "boundLotId", "Ljava/lang/Integer;", "boundLeaderKey", "", "celebratedLotId", "bidTimeoutRunnable", "Ljava/lang/Runnable;", "hideToastRunnable", "lotsRefreshRunnable", "ru/mrlargha/commonui/elements/donate/presentation/pages/DonateAuctionPage$lotsRefreshRunnable$1", "Lru/mrlargha/commonui/elements/donate/presentation/pages/DonateAuctionPage$lotsRefreshRunnable$1;", "tickRunnable", "ru/mrlargha/commonui/elements/donate/presentation/pages/DonateAuctionPage$tickRunnable$1", "Lru/mrlargha/commonui/elements/donate/presentation/pages/DonateAuctionPage$tickRunnable$1;", "onPageSelected", "", "onPageLeft", "onHidden", "stopPendingWork", "onBackendMessage", "subId", "data", "parse", ExifInterface.GPS_DIRECTION_TRUE, "(Ljava/lang/String;)Ljava/lang/Object;", "applyState", CommonUrlParts.MODEL, "Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionStateModel;", "applyBids", "Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionBidsModel;", "applyBidAdded", "Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionBidAddedModel;", "trimBoard", "applyBidResult", "Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionBidResultModel;", "click", "indexKey", "json", "bindState", "bindLoading", "bindAllFinished", "enlargeAllFinishedState", "bindLotsButton", "bindLotCard", "bindPrice", "sameLot", "bindBidBlock", "canBid", "bindBidButtonText", "bindStep", "chip", "Lru/mrlargha/commonui/databinding/DonateAuctionStepChipBinding;", "multiplier", "step", "title", "bindResultBlock", "bindNextLotTimer", "bindBidsPanel", "bind", "Lru/mrlargha/commonui/databinding/DonateAuctionEmptyStateBinding;", "subtitle", "updateTicking", "onTick", "bindTimers", "playExtendPop", "seconds", "stopAnimations", "setupListeners", "inputAmount", "applyStep", "updateInputBorder", "onMakeBidClick", "onConfirmBid", "setPendingRequest", TtmlNode.ATTR_ID, "currencyName", FirebaseAnalytics.Param.CURRENCY, "Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionCurrency;", "showModal", TypedValues.AttributesType.S_TARGET, "Landroid/view/View;", "hideModals", "closeConfirm", "openConfirmDialog", "amount", "Lru/mrlargha/commonui/databinding/DonateAuctionAmountRowBinding;", Constants.ScionAnalytics.PARAM_LABEL, "currencyIcon", "highlight", "requestInfo", "lotId", "applyInfo", "info", "Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionInfo;", "bindInfoDialog", "openLotsDialog", "selectLotsTab", "loadLots", "reloadCatalog", "rebuildLots", "card", "catalogLot", "lot", TtmlNode.START, "isNext", "bindLotsDialog", "bindTab", "Lru/mrlargha/commonui/databinding/DonateAuctionLotsTabBinding;", "count", "selected", "showToast", "notice", "Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionNotice;", "newScope", "ConfirmSnapshot", "Companion", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class DonateAuctionPage extends DonatePage {
    @Deprecated
    public static final long BID_RESPONSE_TIMEOUT_MS = 10000;
    @Deprecated
    public static final long BREAK_SECONDS = 43200;
    @Deprecated
    public static final long DAY_MS = 86400000;
    @Deprecated
    public static final float DISABLED_ALPHA = 0.45f;
    @Deprecated
    public static final float FINISHED_IMAGE_ALPHA = 0.55f;
    @Deprecated
    public static final long LAST_MINUTES_MS = 180000;
    @Deprecated
    public static final float LEADER_CARD_FLASH_SCALE = 1.03f;
    @Deprecated
    public static final float LIVE_PULSE_ALPHA = 0.55f;
    @Deprecated
    public static final long LIVE_PULSE_HALF_PERIOD_MS = 900;
    @Deprecated
    public static final float LIVE_PULSE_SCALE = 1.0f;
    @Deprecated
    public static final int LOTS_COLUMNS = 4;
    @Deprecated
    public static final long LOTS_REFRESH_MS = 65000;
    @Deprecated
    public static final int MAX_BET_DIGITS = 9;
    @Deprecated
    public static final int MAX_BOARD_BIDS = 100;
    @Deprecated
    public static final float NOT_SOLD_IMAGE_ALPHA = 0.35f;
    @Deprecated
    public static final String NO_LEADER_KEY = "-";
    @Deprecated
    public static final String TAG = "DonateAuction";
    @Deprecated
    public static final long TICK_INTERVAL_MS = 1000;
    @Deprecated
    public static final float TIMER_PULSE_ALPHA = 0.7f;
    @Deprecated
    public static final long TIMER_PULSE_HALF_PERIOD_MS = 650;
    @Deprecated
    public static final float TIMER_PULSE_SCALE = 1.06f;
    @Deprecated
    public static final long TOAST_DURATION_MS = 4000;
    private final DonateApiService api;
    private final Runnable bidTimeoutRunnable;
    private final DonateAuctionBidsAdapter bidsAdapter;
    private final DonateAuctionSlideInAnimator bidsAnimator;
    private final DonateAuctionPageBinding binding;
    private final List<DonateAuctionBid> board;
    private int boardLotId;
    private String boundLeaderKey;
    private Integer boundLotId;
    private Map<Integer, DonateAuctionCatalogModel> catalog;
    private Integer celebratedLotId;
    private ConfirmSnapshot confirmSnapshot;
    private List<DonateAuctionLotCard> finished;
    private final Gson gson;
    private final Runnable hideToastRunnable;
    private int infoLotId;
    private Boolean lastMinutesBound;
    private final DonateAuctionPulse livePulse;
    private final DonateAuctionLotsAdapter lotsAdapter;
    private boolean lotsError;
    private Job lotsJob;
    private final DonateAuctionPage$lotsRefreshRunnable$1 lotsRefreshRunnable;
    private boolean lotsTabFinished;
    private final Handler mainHandler;
    private final DonateAuctionOverlayBinding overlay;
    private boolean pageSelected;
    private int pendingRequestId;
    private final DonateAuctionCounter priceCounter;
    private List<DonateAuctionQueueModel> queue;
    private int requestId;
    private final ArizonaRetrofit retrofit;
    private CoroutineScope scope;
    private boolean scrollBidsToTop;
    private long serverOffsetMs;
    private DonateAuctionState state;
    private final DonateAuctionPage$tickRunnable$1 tickRunnable;
    private final DonateAuctionPulse timerPulse;
    private List<DonateAuctionLotCard> upcoming;
    private static final Companion Companion = new Companion(null);
    private static final int GOLD = Color.parseColor("#FFC21A");
    private static final int GREEN = Color.parseColor("#7BE33A");
    private static final int RED = Color.parseColor("#E3262F");
    private static final int MUTED_TEXT = Color.parseColor("#80FFFFFF");
    private static final int DARK_TEXT = Color.parseColor("#2B1A00");
    private static final int CARD_BORDER = Color.parseColor("#1FFFFFFF");
    private static final int WINNER_BORDER = Color.parseColor("#FFB800");
    private static final int WINNER_BORDER_SOFT = Color.parseColor("#80FFB800");
    private static final int BLOCK_BORDER = Color.parseColor("#14FFFFFF");
    private static final int BLOCK_BACKGROUND = Color.parseColor("#B30A0B0D");
    private static final int INPUT_BORDER = Color.parseColor("#33FFFFFF");
    private static final int BUTTON_DISABLED = Color.parseColor("#2A2D31");
    private static final int TAB_COUNT = Color.parseColor("#33FFFFFF");
    private static final int TAB_COUNT_SELECTED = Color.parseColor("#66FFFFFF");
    private static final int TOAST_GOLD = Color.parseColor("#FFB800");
    private static final int TOAST_GOLD_BG = Color.parseColor("#F02A1F06");
    private static final int TOAST_GREEN_BG = Color.parseColor("#F0142A0A");
    private static final int TOAST_RED_BG = Color.parseColor("#F03A0E10");
    private static final int[] BUTTON_GOLD = {Color.parseColor("#E58A00"), Color.parseColor("#FFC81F")};
    private static final int[] LAST_MINUTES_BACKGROUND = {Color.parseColor("#4A1013"), Color.parseColor("#1A0A0B")};

    @Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
    public static final class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DonateAuctionNoticeType.values().length];
            try {
                iArr[DonateAuctionNoticeType.INFO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DonateAuctionNoticeType.SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DonateAuctionNoticeType.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public DonateAuctionPage(int i, Activity targetActivity, DonateOnItemCompleteListeners onItemCompleteListeners, DonateAuctionPageBinding binding, DonateAuctionOverlayBinding overlay) {
        super(i, targetActivity, onItemCompleteListeners);
        Intrinsics.checkNotNullParameter(targetActivity, "targetActivity");
        Intrinsics.checkNotNullParameter(onItemCompleteListeners, "onItemCompleteListeners");
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(overlay, "overlay");
        this.binding = binding;
        this.overlay = overlay;
        this.mainHandler = new Handler(Looper.getMainLooper());
        DonateAuctionBidsAdapter donateAuctionBidsAdapter = new DonateAuctionBidsAdapter();
        this.bidsAdapter = donateAuctionBidsAdapter;
        DonateAuctionLotsAdapter donateAuctionLotsAdapter = new DonateAuctionLotsAdapter(new DonateAuctionPage$lotsAdapter$1(this));
        this.lotsAdapter = donateAuctionLotsAdapter;
        ArizonaRetrofit arizonaRetrofit = new ArizonaRetrofit(targetActivity, i);
        this.retrofit = arizonaRetrofit;
        this.api = (DonateApiService) ArizonaRetrofit.create$default(arizonaRetrofit, DonateApiService.class, false, null, null, 14, null);
        this.gson = new Gson();
        this.scope = newScope();
        this.scrollBidsToTop = true;
        this.board = new ArrayList();
        this.upcoming = CollectionsKt.emptyList();
        this.finished = CollectionsKt.emptyList();
        DonateAuctionSlideInAnimator donateAuctionSlideInAnimator = new DonateAuctionSlideInAnimator();
        this.bidsAnimator = donateAuctionSlideInAnimator;
        CustomCardView root = binding.lotStatusChip.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        this.livePulse = new DonateAuctionPulse(root, 0.55f, 1.0f, 900L);
        TextView timerValue = binding.bidBlock.timerValue;
        Intrinsics.checkNotNullExpressionValue(timerValue, "timerValue");
        this.timerPulse = new DonateAuctionPulse(timerValue, 0.7f, 1.06f, 650L);
        TextView lotPrice = binding.lotPrice;
        Intrinsics.checkNotNullExpressionValue(lotPrice, "lotPrice");
        this.priceCounter = new DonateAuctionCounter(lotPrice, 0L, 2, null);
        this.bidTimeoutRunnable = new Runnable() {
            @Override
            public final void run() {
                DonateAuctionPage.this.setPendingRequest(0);
            }
        };
        this.hideToastRunnable = new Runnable() {
            @Override
            public final void run() {
                DonateAuctionPage.hideToastRunnable$lambda$0(DonateAuctionPage.this);
            }
        };
        this.lotsRefreshRunnable = new Runnable() {
            @Override
            public void run() {
                Handler handler;
                DonateAuctionPage.this.loadLots(false);
                handler = DonateAuctionPage.this.mainHandler;
                handler.postDelayed(this, DonateAuctionPage.LOTS_REFRESH_MS);
            }
        };
        this.tickRunnable = new Runnable() {
            @Override
            public void run() {
                Handler handler;
                DonateAuctionPage.this.onTick();
                handler = DonateAuctionPage.this.mainHandler;
                handler.postDelayed(this, 1000L);
            }
        };
        enlargeAllFinishedState();
        RecyclerView recyclerView = binding.rvBids;
        Activity activity = targetActivity;
        recyclerView.setLayoutManager(new LinearLayoutManager(activity));
        recyclerView.setAdapter(donateAuctionBidsAdapter);
        recyclerView.setItemAnimator(donateAuctionSlideInAnimator);
        RecyclerView recyclerView2 = overlay.auctionLotsDialog.rvLots;
        recyclerView2.setLayoutManager(new GridLayoutManager(activity, 4));
        recyclerView2.setAdapter(donateAuctionLotsAdapter);
        recyclerView2.setItemAnimator(null);
        TextView textView = binding.bidBlock.btnMakeBidText;
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        setupListeners();
    }

    public final DonateAuctionPageBinding getBinding() {
        return this.binding;
    }

    static final void hideToastRunnable$lambda$0(DonateAuctionPage donateAuctionPage) {
        CustomCardView auctionToast = donateAuctionPage.overlay.auctionToast;
        Intrinsics.checkNotNullExpressionValue(auctionToast, "auctionToast");
        auctionToast.setVisibility(8);
    }

    public final void onPageSelected() {
        this.pageSelected = true;
        this.requestId = 0;
        setPendingRequest(0);
        click$default(this, 20, 0, null, 6, null);
        getOnItemCompleteListeners().itemReadyToShow();
        loadLots(true);
        bindState();
        updateTicking();
    }

    public final void onPageLeft() {
        DonateAuctionPage donateAuctionPage;
        if (this.pageSelected) {
            donateAuctionPage = this;
            click$default(donateAuctionPage, 21, 0, null, 6, null);
        } else {
            donateAuctionPage = this;
        }
        donateAuctionPage.onHidden();
    }

    public final void onHidden() {
        this.pageSelected = false;
        hideModals();
        CustomCardView auctionToast = this.overlay.auctionToast;
        Intrinsics.checkNotNullExpressionValue(auctionToast, "auctionToast");
        auctionToast.setVisibility(8);
        this.mainHandler.removeCallbacks(this.hideToastRunnable);
        this.mainHandler.removeCallbacks(this.lotsRefreshRunnable);
        stopAnimations();
        this.lastMinutesBound = null;
        updateTicking();
    }

    @Override
    public void stopPendingWork() {
        onHidden();
        CoroutineScopeKt.cancel$default(this.scope, null, 1, null);
        this.scope = newScope();
        this.lotsJob = null;
        this.state = null;
        this.board.clear();
        this.boardLotId = 0;
        this.catalog = null;
        this.queue = null;
        this.lotsError = false;
        this.upcoming = CollectionsKt.emptyList();
        this.finished = CollectionsKt.emptyList();
        this.scrollBidsToTop = true;
        this.priceCounter.reset();
        this.boundLotId = null;
        this.boundLeaderKey = null;
        this.celebratedLotId = null;
        setPendingRequest(0);
        this.mainHandler.removeCallbacks(this.tickRunnable);
        this.bidsAdapter.submitList(CollectionsKt.emptyList());
        this.lotsAdapter.submitList(CollectionsKt.emptyList());
        this.binding.bidBlock.bidInput.setText("");
    }

    @Override
    public void onBackendMessage(int i, String data) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        String text;
        Object obj6;
        Object obj7;
        Intrinsics.checkNotNullParameter(data, "data");
        if (i != DonateSubIds.AUCTION_STATE.getSubIds()) {
            if (i != DonateSubIds.AUCTION_BIDS.getSubIds()) {
                if (i != DonateSubIds.AUCTION_BID_ADDED.getSubIds()) {
                    if (i != DonateSubIds.AUCTION_BID_RESULT.getSubIds()) {
                        if (i != DonateSubIds.AUCTION_TOAST.getSubIds()) {
                            if (i != DonateSubIds.AUCTION_EXTENDED.getSubIds()) {
                                if (i == DonateSubIds.AUCTION_LOTS_CHANGED.getSubIds()) {
                                    CustomCardView root = this.overlay.auctionLotsDialog.getRoot();
                                    Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
                                    if (root.getVisibility() == 0) {
                                        loadLots(false);
                                        return;
                                    }
                                    return;
                                } else if (i == DonateSubIds.AUCTION_INFO.getSubIds()) {
                                    try {
                                        Result.Companion companion = Result.Companion;
                                        DonateAuctionPage donateAuctionPage = this;
                                        obj7 = Result.m9987constructorimpl(MapperKt.toModel(data, DonateAuctionInfoModel.class));
                                    } catch (Throwable th) {
                                        Result.Companion companion2 = Result.Companion;
                                        obj7 = Result.m9987constructorimpl(ResultKt.createFailure(th));
                                    }
                                    Throwable m9990exceptionOrNullimpl = Result.m9990exceptionOrNullimpl(obj7);
                                    if (m9990exceptionOrNullimpl != null) {
                                        Log.w(TAG, "auction: bad payload DonateAuctionInfoModel: " + data, m9990exceptionOrNullimpl);
                                    }
                                    DonateAuctionInfoModel donateAuctionInfoModel = (DonateAuctionInfoModel) (Result.m9993isFailureimpl(obj7) ? null : obj7);
                                    if (donateAuctionInfoModel != null) {
                                        applyInfo(DonateAuctionStateKt.toUi(donateAuctionInfoModel));
                                        return;
                                    }
                                    return;
                                } else {
                                    return;
                                }
                            }
                            try {
                                Result.Companion companion3 = Result.Companion;
                                DonateAuctionPage donateAuctionPage2 = this;
                                obj6 = Result.m9987constructorimpl(MapperKt.toModel(data, DonateAuctionExtendedModel.class));
                            } catch (Throwable th2) {
                                Result.Companion companion4 = Result.Companion;
                                obj6 = Result.m9987constructorimpl(ResultKt.createFailure(th2));
                            }
                            Throwable m9990exceptionOrNullimpl2 = Result.m9990exceptionOrNullimpl(obj6);
                            if (m9990exceptionOrNullimpl2 != null) {
                                Log.w(TAG, "auction: bad payload DonateAuctionExtendedModel: " + data, m9990exceptionOrNullimpl2);
                            }
                            DonateAuctionExtendedModel donateAuctionExtendedModel = (DonateAuctionExtendedModel) (Result.m9993isFailureimpl(obj6) ? null : obj6);
                            if (donateAuctionExtendedModel != null) {
                                Integer seconds = donateAuctionExtendedModel.getSeconds();
                                playExtendPop(seconds != null ? seconds.intValue() : 0);
                                return;
                            }
                            return;
                        }
                        try {
                            Result.Companion companion5 = Result.Companion;
                            DonateAuctionPage donateAuctionPage3 = this;
                            obj5 = Result.m9987constructorimpl(MapperKt.toModel(data, DonateAuctionToastModel.class));
                        } catch (Throwable th3) {
                            Result.Companion companion6 = Result.Companion;
                            obj5 = Result.m9987constructorimpl(ResultKt.createFailure(th3));
                        }
                        Throwable m9990exceptionOrNullimpl3 = Result.m9990exceptionOrNullimpl(obj5);
                        if (m9990exceptionOrNullimpl3 != null) {
                            Log.w(TAG, "auction: bad payload DonateAuctionToastModel: " + data, m9990exceptionOrNullimpl3);
                        }
                        DonateAuctionToastModel donateAuctionToastModel = (DonateAuctionToastModel) (Result.m9993isFailureimpl(obj5) ? null : obj5);
                        if (donateAuctionToastModel == null || (text = donateAuctionToastModel.getText()) == null || StringsKt.isBlank(text)) {
                            return;
                        }
                        showToast(new DonateAuctionNotice(DonateAuctionNoticeType.Companion.fromServer(donateAuctionToastModel.getType()), donateAuctionToastModel.getText()));
                        return;
                    }
                    try {
                        Result.Companion companion7 = Result.Companion;
                        DonateAuctionPage donateAuctionPage4 = this;
                        obj4 = Result.m9987constructorimpl(MapperKt.toModel(data, DonateAuctionBidResultModel.class));
                    } catch (Throwable th4) {
                        Result.Companion companion8 = Result.Companion;
                        obj4 = Result.m9987constructorimpl(ResultKt.createFailure(th4));
                    }
                    Throwable m9990exceptionOrNullimpl4 = Result.m9990exceptionOrNullimpl(obj4);
                    if (m9990exceptionOrNullimpl4 != null) {
                        Log.w(TAG, "auction: bad payload DonateAuctionBidResultModel: " + data, m9990exceptionOrNullimpl4);
                    }
                    DonateAuctionBidResultModel donateAuctionBidResultModel = (DonateAuctionBidResultModel) (Result.m9993isFailureimpl(obj4) ? null : obj4);
                    if (donateAuctionBidResultModel != null) {
                        applyBidResult(donateAuctionBidResultModel);
                        return;
                    }
                    return;
                }
                try {
                    Result.Companion companion9 = Result.Companion;
                    DonateAuctionPage donateAuctionPage5 = this;
                    obj3 = Result.m9987constructorimpl(MapperKt.toModel(data, DonateAuctionBidAddedModel.class));
                } catch (Throwable th5) {
                    Result.Companion companion10 = Result.Companion;
                    obj3 = Result.m9987constructorimpl(ResultKt.createFailure(th5));
                }
                Throwable m9990exceptionOrNullimpl5 = Result.m9990exceptionOrNullimpl(obj3);
                if (m9990exceptionOrNullimpl5 != null) {
                    Log.w(TAG, "auction: bad payload DonateAuctionBidAddedModel: " + data, m9990exceptionOrNullimpl5);
                }
                DonateAuctionBidAddedModel donateAuctionBidAddedModel = (DonateAuctionBidAddedModel) (Result.m9993isFailureimpl(obj3) ? null : obj3);
                if (donateAuctionBidAddedModel != null) {
                    applyBidAdded(donateAuctionBidAddedModel);
                    return;
                }
                return;
            }
            try {
                Result.Companion companion11 = Result.Companion;
                DonateAuctionPage donateAuctionPage6 = this;
                obj2 = Result.m9987constructorimpl(MapperKt.toModel(data, DonateAuctionBidsModel.class));
            } catch (Throwable th6) {
                Result.Companion companion12 = Result.Companion;
                obj2 = Result.m9987constructorimpl(ResultKt.createFailure(th6));
            }
            Throwable m9990exceptionOrNullimpl6 = Result.m9990exceptionOrNullimpl(obj2);
            if (m9990exceptionOrNullimpl6 != null) {
                Log.w(TAG, "auction: bad payload DonateAuctionBidsModel: " + data, m9990exceptionOrNullimpl6);
            }
            DonateAuctionBidsModel donateAuctionBidsModel = (DonateAuctionBidsModel) (Result.m9993isFailureimpl(obj2) ? null : obj2);
            if (donateAuctionBidsModel != null) {
                applyBids(donateAuctionBidsModel);
                return;
            }
            return;
        }
        try {
            Result.Companion companion13 = Result.Companion;
            DonateAuctionPage donateAuctionPage7 = this;
            obj = Result.m9987constructorimpl(MapperKt.toModel(data, DonateAuctionStateModel.class));
        } catch (Throwable th7) {
            Result.Companion companion14 = Result.Companion;
            obj = Result.m9987constructorimpl(ResultKt.createFailure(th7));
        }
        Throwable m9990exceptionOrNullimpl7 = Result.m9990exceptionOrNullimpl(obj);
        if (m9990exceptionOrNullimpl7 != null) {
            Log.w(TAG, "auction: bad payload DonateAuctionStateModel: " + data, m9990exceptionOrNullimpl7);
        }
        DonateAuctionStateModel donateAuctionStateModel = (DonateAuctionStateModel) (Result.m9993isFailureimpl(obj) ? null : obj);
        if (donateAuctionStateModel != null) {
            applyState(donateAuctionStateModel);
        }
    }

    private final <T> T parse(String str) {
        T t;
        try {
            Result.Companion companion = Result.Companion;
            DonateAuctionPage donateAuctionPage = this;
            Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
            t = (T) Result.m9987constructorimpl(MapperKt.toModel(str, Object.class));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            t = (T) Result.m9987constructorimpl(ResultKt.createFailure(th));
        }
        Throwable m9990exceptionOrNullimpl = Result.m9990exceptionOrNullimpl(t);
        if (m9990exceptionOrNullimpl != null) {
            Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
            Log.w(TAG, "auction: bad payload " + Object.class.getSimpleName() + ": " + str, m9990exceptionOrNullimpl);
        }
        if (Result.m9993isFailureimpl(t)) {
            return null;
        }
        return t;
    }

    private final void applyState(DonateAuctionStateModel donateAuctionStateModel) {
        Long serverUnix = donateAuctionStateModel.getServerUnix();
        if (serverUnix != null) {
            if (serverUnix.longValue() <= 0) {
                serverUnix = null;
            }
            if (serverUnix != null) {
                this.serverOffsetMs = (serverUnix.longValue() * 1000) - System.currentTimeMillis();
            }
        }
        DonateAuctionState ui = DonateAuctionStateKt.toUi(donateAuctionStateModel);
        DonateAuctionState donateAuctionState = this.state;
        this.state = ui;
        this.lastMinutesBound = null;
        if (donateAuctionState == null || donateAuctionState.getId() != ui.getId()) {
            this.binding.bidBlock.bidInput.setText("");
            this.scrollBidsToTop = true;
            if (this.boardLotId != ui.getId()) {
                this.board.clear();
                this.boardLotId = ui.getId();
            }
            closeConfirm();
        }
        if (ui.getLotState() != DonateAuctionLotState.LIVE) {
            closeConfirm();
        }
        rebuildLots();
        if (this.pageSelected) {
            bindState();
            CustomCardView root = this.overlay.auctionLotsDialog.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            if (root.getVisibility() == 0) {
                bindLotsDialog();
            }
        }
        updateTicking();
    }

    private final void applyBids(DonateAuctionBidsModel donateAuctionBidsModel) {
        DonateAuctionState donateAuctionState;
        Integer lotId = donateAuctionBidsModel.getLotId();
        if (lotId != null) {
            int intValue = lotId.intValue();
            DonateAuctionState donateAuctionState2 = this.state;
            if (donateAuctionState2 == null || donateAuctionState2.getId() != intValue) {
                return;
            }
            Integer reset = donateAuctionBidsModel.getReset();
            if ((reset != null && reset.intValue() == 1) || this.boardLotId != intValue) {
                this.board.clear();
                this.boardLotId = intValue;
                this.scrollBidsToTop = true;
            }
            List<DonateAuctionBid> list = this.board;
            List<DonateAuctionBidModel> bids = donateAuctionBidsModel.getBids();
            if (bids == null) {
                bids = CollectionsKt.emptyList();
            }
            List<DonateAuctionBidModel> list2 = bids;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            for (DonateAuctionBidModel donateAuctionBidModel : list2) {
                arrayList.add(DonateAuctionStateKt.toUi(donateAuctionBidModel));
            }
            list.addAll(arrayList);
            trimBoard();
            if (!this.pageSelected || (donateAuctionState = this.state) == null) {
                return;
            }
            bindBidsPanel(donateAuctionState);
        }
    }

    private final void applyBidAdded(DonateAuctionBidAddedModel donateAuctionBidAddedModel) {
        DonateAuctionState donateAuctionState;
        DonateAuctionState donateAuctionState2;
        Integer lotId = donateAuctionBidAddedModel.getLotId();
        if (lotId != null) {
            int intValue = lotId.intValue();
            DonateAuctionBidModel bid = donateAuctionBidAddedModel.getBid();
            if (bid == null || (donateAuctionState = this.state) == null || donateAuctionState.getId() != intValue) {
                return;
            }
            this.boardLotId = intValue;
            this.board.add(0, DonateAuctionStateKt.toUi(bid));
            trimBoard();
            if (!this.pageSelected || (donateAuctionState2 = this.state) == null) {
                return;
            }
            bindBidsPanel(donateAuctionState2);
        }
    }

    private final void trimBoard() {
        while (this.board.size() > 100) {
            List<DonateAuctionBid> list = this.board;
            list.remove(CollectionsKt.getLastIndex(list));
        }
    }

    private final void applyBidResult(DonateAuctionBidResultModel donateAuctionBidResultModel) {
        if (this.pendingRequestId != 0) {
            Integer requestId = donateAuctionBidResultModel.getRequestId();
            int i = this.pendingRequestId;
            if (requestId != null && requestId.intValue() == i) {
                boolean z = false;
                setPendingRequest(0);
                Integer ok = donateAuctionBidResultModel.getOk();
                if (ok != null && ok.intValue() == 1) {
                    z = true;
                }
                if (z) {
                    this.binding.bidBlock.bidInput.setText("");
                }
                String text = donateAuctionBidResultModel.getText();
                if (text != null) {
                    if (StringsKt.isBlank(text)) {
                        text = null;
                    }
                    if (text != null) {
                        showToast(new DonateAuctionNotice(z ? DonateAuctionNoticeType.SUCCESS : DonateAuctionNoticeType.ERROR, text));
                    }
                }
            }
        }
    }

    static void click$default(DonateAuctionPage donateAuctionPage, int i, int i2, String str, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        if ((i3 & 4) != 0) {
            str = null;
        }
        donateAuctionPage.click(i, i2, str);
    }

    private final void click(int i, int i2, String str) {
        if (str == null) {
            getNotifier().clickedWrapper(getBackendId(), i2, i);
            return;
        }
        IBackendNotifier notifier = getNotifier();
        int backendId = getBackendId();
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        notifier.clickedWrapper(backendId, i2, i, bytes);
    }

    private final void bindState() {
        DonateAuctionState donateAuctionState = this.state;
        if (donateAuctionState == null) {
            bindLoading();
        } else if (!donateAuctionState.getAvailable()) {
            bindAllFinished(donateAuctionState);
        } else {
            DonateAuctionPageBinding donateAuctionPageBinding = this.binding;
            LinearLayout lotContent = donateAuctionPageBinding.lotContent;
            Intrinsics.checkNotNullExpressionValue(lotContent, "lotContent");
            lotContent.setVisibility(0);
            LinearLayout root = donateAuctionPageBinding.lotAllFinished.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            root.setVisibility(8);
            LinearLayout lotBadges = donateAuctionPageBinding.lotBadges;
            Intrinsics.checkNotNullExpressionValue(lotBadges, "lotBadges");
            lotBadges.setVisibility(0);
            bindLotsButton();
            bindLotCard(donateAuctionState);
            bindBidsPanel(donateAuctionState);
            bindTimers();
        }
    }

    private final void bindLoading() {
        DonateAuctionPageBinding donateAuctionPageBinding = this.binding;
        bindAllFinished(null);
        TextView emptyTitle = donateAuctionPageBinding.lotAllFinished.emptyTitle;
        Intrinsics.checkNotNullExpressionValue(emptyTitle, "emptyTitle");
        emptyTitle.setVisibility(4);
        TextView emptySubtitle = donateAuctionPageBinding.lotAllFinished.emptySubtitle;
        Intrinsics.checkNotNullExpressionValue(emptySubtitle, "emptySubtitle");
        emptySubtitle.setVisibility(4);
        LinearLayout root = donateAuctionPageBinding.bidsEmpty.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        root.setVisibility(4);
    }

    private final void bindAllFinished(DonateAuctionState donateAuctionState) {
        DonateAuctionPageBinding donateAuctionPageBinding = this.binding;
        stopAnimations();
        this.priceCounter.reset();
        this.boundLotId = null;
        this.boundLeaderKey = null;
        LinearLayout lotContent = donateAuctionPageBinding.lotContent;
        Intrinsics.checkNotNullExpressionValue(lotContent, "lotContent");
        lotContent.setVisibility(0);
        LinearLayout lotBadges = donateAuctionPageBinding.lotBadges;
        Intrinsics.checkNotNullExpressionValue(lotBadges, "lotBadges");
        lotBadges.setVisibility(4);
        FrameLayout lotBody = donateAuctionPageBinding.lotBody;
        Intrinsics.checkNotNullExpressionValue(lotBody, "lotBody");
        lotBody.setVisibility(4);
        CustomCardView root = donateAuctionPageBinding.bidBlock.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        root.setVisibility(8);
        CustomCardView root2 = donateAuctionPageBinding.resultBlock.getRoot();
        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
        root2.setVisibility(8);
        LinearLayout root3 = donateAuctionPageBinding.lotAllFinished.getRoot();
        Intrinsics.checkNotNullExpressionValue(root3, "getRoot(...)");
        root3.setVisibility(0);
        TextView emptyTitle = donateAuctionPageBinding.lotAllFinished.emptyTitle;
        Intrinsics.checkNotNullExpressionValue(emptyTitle, "emptyTitle");
        emptyTitle.setVisibility(0);
        TextView emptySubtitle = donateAuctionPageBinding.lotAllFinished.emptySubtitle;
        Intrinsics.checkNotNullExpressionValue(emptySubtitle, "emptySubtitle");
        emptySubtitle.setVisibility(0);
        DonateAuctionEmptyStateBinding lotAllFinished = donateAuctionPageBinding.lotAllFinished;
        Intrinsics.checkNotNullExpressionValue(lotAllFinished, "lotAllFinished");
        bind(lotAllFinished, R.string.donate_auction_all_finished_title, R.string.donate_auction_all_finished_subtitle);
        donateAuctionPageBinding.lotCard.setBorder(CARD_BORDER);
        bindLotsButton();
        CustomCardView root4 = donateAuctionPageBinding.bidsLeader.getRoot();
        Intrinsics.checkNotNullExpressionValue(root4, "getRoot(...)");
        root4.setVisibility(8);
        LinearLayout bidsHeader = donateAuctionPageBinding.bidsHeader;
        Intrinsics.checkNotNullExpressionValue(bidsHeader, "bidsHeader");
        bidsHeader.setVisibility(4);
        RecyclerView rvBids = donateAuctionPageBinding.rvBids;
        Intrinsics.checkNotNullExpressionValue(rvBids, "rvBids");
        rvBids.setVisibility(8);
        donateAuctionPageBinding.bidsCount.setText(getTargetActivity().getResources().getQuantityString(R.plurals.donate_auction_bids_count, 0, 0));
        LinearLayout root5 = donateAuctionPageBinding.bidsEmpty.getRoot();
        Intrinsics.checkNotNullExpressionValue(root5, "getRoot(...)");
        root5.setVisibility(0);
        DonateAuctionEmptyStateBinding bidsEmpty = donateAuctionPageBinding.bidsEmpty;
        Intrinsics.checkNotNullExpressionValue(bidsEmpty, "bidsEmpty");
        bind(bidsEmpty, R.string.donate_auction_empty_not_started_title, R.string.donate_auction_empty_not_started_subtitle);
        this.bidsAdapter.submitList(CollectionsKt.emptyList());
    }

    private final void enlargeAllFinishedState() {
        DonateAuctionEmptyStateBinding donateAuctionEmptyStateBinding = this.binding.lotAllFinished;
        Resources resources = getTargetActivity().getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen._80sdp);
        ImageView imageView = donateAuctionEmptyStateBinding.emptyImage;
        ViewGroup.LayoutParams layoutParams = donateAuctionEmptyStateBinding.emptyImage.getLayoutParams();
        layoutParams.width = dimensionPixelSize;
        layoutParams.height = dimensionPixelSize;
        imageView.setLayoutParams(layoutParams);
        donateAuctionEmptyStateBinding.emptyTitle.setTextSize(0, resources.getDimension(R.dimen._16sdp));
        donateAuctionEmptyStateBinding.emptySubtitle.setTextSize(0, resources.getDimension(R.dimen._7sdp));
    }

    public final void bindLotsButton() {
        DonateAuctionLotsButtonBinding donateAuctionLotsButtonBinding = this.binding.btnLots;
        int size = this.upcoming.size();
        donateAuctionLotsButtonBinding.lotsCount.setText(String.valueOf(size));
        CustomCardView lotsAlert = donateAuctionLotsButtonBinding.lotsAlert;
        Intrinsics.checkNotNullExpressionValue(lotsAlert, "lotsAlert");
        lotsAlert.setVisibility(size > 0 ? 0 : 8);
        donateAuctionLotsButtonBinding.getRoot().setAlpha(1.0f);
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void bindLotCard(ru.mrlargha.commonui.elements.donate.presentation.models.DonateAuctionState r15) {
        /*
            Method dump skipped, instructions count: 526
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.commonui.elements.donate.presentation.pages.DonateAuctionPage.bindLotCard(ru.mrlargha.commonui.elements.donate.presentation.models.DonateAuctionState):void");
    }

    private final void bindPrice(DonateAuctionState donateAuctionState, boolean z) {
        int i;
        DonateAuctionPageBinding donateAuctionPageBinding = this.binding;
        DonateAuctionLotState lotState = donateAuctionState.getLotState();
        boolean z2 = lotState == DonateAuctionLotState.UNSOLD || lotState == DonateAuctionLotState.CANCELED;
        TextView textView = donateAuctionPageBinding.lotPriceLabel;
        if (lotState == DonateAuctionLotState.SOLD) {
            i = R.string.donate_auction_final_bid;
        } else if (lotState == DonateAuctionLotState.CANCELED && donateAuctionState.getBetsCount() > 0) {
            i = R.string.donate_auction_last_bid;
        } else if (lotState == DonateAuctionLotState.CANCELED || lotState == DonateAuctionLotState.UNSOLD) {
            i = R.string.donate_auction_start_price;
        } else {
            i = donateAuctionState.getHasLeader() ? R.string.donate_auction_current_bid : R.string.donate_auction_start_price;
        }
        textView.setText(i);
        boolean z3 = lotState == DonateAuctionLotState.LIVE;
        this.priceCounter.set(donateAuctionState.getPrice(), z && z3);
        donateAuctionPageBinding.lotPrice.setTextColor(z2 ? MUTED_TEXT : GOLD);
        String str = donateAuctionState.getHasLeader() ? donateAuctionState.getLeaderName() + StringUtils.PROCESS_POSTFIX_DELIMITER + donateAuctionState.getLeaderMoney() : "-";
        String str2 = this.boundLeaderKey;
        this.boundLeaderKey = str;
        Integer num = null;
        if (z && z3 && donateAuctionState.getHasLeader() && str2 != null && !Intrinsics.areEqual(str2, str)) {
            LinearLayout lotLeaderRow = donateAuctionPageBinding.lotLeaderRow;
            Intrinsics.checkNotNullExpressionValue(lotLeaderRow, "lotLeaderRow");
            DonateAuctionAnimationsKt.playAuctionFlash$default(lotLeaderRow, 0.0f, 1, null);
            CustomCardView root = donateAuctionPageBinding.bidsLeader.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            DonateAuctionAnimationsKt.playAuctionFlash(root, 1.03f);
        }
        if (lotState == DonateAuctionLotState.CANCELED) {
            num = Integer.valueOf(R.string.donate_auction_bids_refunded);
        } else if (lotState == DonateAuctionLotState.UNSOLD) {
            num = Integer.valueOf(R.string.donate_auction_no_bids_were);
        } else if (!donateAuctionState.getHasLeader()) {
            num = Integer.valueOf(R.string.donate_auction_no_bids_yet);
        }
        TextView lotPriceNote = donateAuctionPageBinding.lotPriceNote;
        Intrinsics.checkNotNullExpressionValue(lotPriceNote, "lotPriceNote");
        lotPriceNote.setVisibility(num != null ? 0 : 8);
        if (num != null) {
            TextView lotPriceNote2 = donateAuctionPageBinding.lotPriceNote;
            Intrinsics.checkNotNullExpressionValue(lotPriceNote2, "lotPriceNote");
            lotPriceNote2.setText(num.intValue());
        }
        LinearLayout lotLeaderRow2 = donateAuctionPageBinding.lotLeaderRow;
        Intrinsics.checkNotNullExpressionValue(lotLeaderRow2, "lotLeaderRow");
        lotLeaderRow2.setVisibility(donateAuctionState.getHasLeader() ? 0 : 8);
        if (donateAuctionState.getHasLeader()) {
            donateAuctionPageBinding.lotLeaderLabel.setText(lotState == DonateAuctionLotState.SOLD ? R.string.donate_auction_winner_label : R.string.donate_auction_leader);
            donateAuctionPageBinding.lotLeaderName.setText(donateAuctionState.getLeaderName());
            donateAuctionPageBinding.lotLeaderName.setTextColor(donateAuctionState.isLeader() ? GREEN : GOLD);
            TextView lotLeaderId = donateAuctionPageBinding.lotLeaderId;
            Intrinsics.checkNotNullExpressionValue(lotLeaderId, "lotLeaderId");
            lotLeaderId.setVisibility(donateAuctionState.getLeaderId() >= 0 ? 0 : 8);
            donateAuctionPageBinding.lotLeaderId.setText(getTargetActivity().getString(R.string.donate_auction_player_id, new Object[]{Integer.valueOf(donateAuctionState.getLeaderId())}));
            CustomCardView root2 = donateAuctionPageBinding.lotLeaderMeChip.getRoot();
            Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
            root2.setVisibility(donateAuctionState.isLeader() ? 0 : 8);
            DonateAuctionChipBinding lotLeaderMeChip = donateAuctionPageBinding.lotLeaderMeChip;
            Intrinsics.checkNotNullExpressionValue(lotLeaderMeChip, "lotLeaderMeChip");
            DonateAuctionChipStyle donateAuctionChipStyle = DonateAuctionChipStyle.GREEN;
            String string = getTargetActivity().getString(R.string.donate_auction_me);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            DonateAuctionUtilsKt.applyStyle(lotLeaderMeChip, donateAuctionChipStyle, string);
        }
    }

    private final void bindBidBlock(DonateAuctionState donateAuctionState) {
        DonateAuctionBidBlockBinding donateAuctionBidBlockBinding = this.binding.bidBlock;
        int auctionCurrencyIcon = DonateAuctionUtilsKt.auctionCurrencyIcon(donateAuctionState.getCurrency());
        donateAuctionBidBlockBinding.bidInputCurrency.setImageResource(auctionCurrencyIcon);
        donateAuctionBidBlockBinding.minBidCurrency.setImageResource(auctionCurrencyIcon);
        donateAuctionBidBlockBinding.balanceCurrency.setImageResource(auctionCurrencyIcon);
        donateAuctionBidBlockBinding.minBidValue.setText(DonateUtilsKt.formatWithSpaces(donateAuctionState.getMinimumBet()));
        donateAuctionBidBlockBinding.balanceValue.setText(DonateUtilsKt.formatWithSpaces(donateAuctionState.getBalance()));
        donateAuctionBidBlockBinding.bidInput.setHint(DonateUtilsKt.formatWithSpaces(donateAuctionState.getMinimumBet()));
        DonateAuctionStepChipBinding stepOne = donateAuctionBidBlockBinding.stepOne;
        Intrinsics.checkNotNullExpressionValue(stepOne, "stepOne");
        long betStep = donateAuctionState.getBetStep();
        String string = getTargetActivity().getString(R.string.donate_auction_step_one);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        bindStep(stepOne, 1, betStep, string);
        DonateAuctionStepChipBinding stepFive = donateAuctionBidBlockBinding.stepFive;
        Intrinsics.checkNotNullExpressionValue(stepFive, "stepFive");
        long betStep2 = donateAuctionState.getBetStep();
        String string2 = getTargetActivity().getString(R.string.donate_auction_step_multiplier, new Object[]{5});
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        bindStep(stepFive, 5, betStep2, string2);
        DonateAuctionStepChipBinding stepTen = donateAuctionBidBlockBinding.stepTen;
        Intrinsics.checkNotNullExpressionValue(stepTen, "stepTen");
        long betStep3 = donateAuctionState.getBetStep();
        String string3 = getTargetActivity().getString(R.string.donate_auction_step_multiplier, new Object[]{10});
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        bindStep(stepTen, 10, betStep3, string3);
        boolean canBid = canBid(donateAuctionState);
        donateAuctionBidBlockBinding.bidInput.setEnabled(canBid);
        donateAuctionBidBlockBinding.bidInputCard.setAlpha(canBid ? 1.0f : 0.45f);
        for (CustomCardView customCardView : CollectionsKt.listOf((Object[]) new CustomCardView[]{donateAuctionBidBlockBinding.stepOne.getRoot(), donateAuctionBidBlockBinding.stepFive.getRoot(), donateAuctionBidBlockBinding.stepTen.getRoot()})) {
            customCardView.setEnabled(canBid);
            customCardView.setAlpha(canBid ? 1.0f : 0.45f);
        }
        if (donateAuctionState.getLotState() != DonateAuctionLotState.LIVE) {
            donateAuctionBidBlockBinding.bidInput.setText("");
            CustomCardView root = donateAuctionBidBlockBinding.timerExtendChip.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            DonateAuctionAnimationsKt.resetAuctionPop(root);
        }
        donateAuctionBidBlockBinding.btnMakeBid.setEnabled(canBid);
        boolean z = this.pendingRequestId != 0;
        ProgressBar btnMakeBidProgress = donateAuctionBidBlockBinding.btnMakeBidProgress;
        Intrinsics.checkNotNullExpressionValue(btnMakeBidProgress, "btnMakeBidProgress");
        btnMakeBidProgress.setVisibility(z ? 0 : 8);
        ImageView btnMakeBidIcon = donateAuctionBidBlockBinding.btnMakeBidIcon;
        Intrinsics.checkNotNullExpressionValue(btnMakeBidIcon, "btnMakeBidIcon");
        btnMakeBidIcon.setVisibility(canBid ? 0 : 8);
        if (canBid) {
            CustomCardView btnMakeBid = donateAuctionBidBlockBinding.btnMakeBid;
            Intrinsics.checkNotNullExpressionValue(btnMakeBid, "btnMakeBid");
            CustomCardView.setBackground$default(btnMakeBid, BUTTON_GOLD, 0, null, 4, null);
            donateAuctionBidBlockBinding.btnMakeBidText.setTextColor(-1);
        } else {
            donateAuctionBidBlockBinding.btnMakeBid.setBackground(BUTTON_DISABLED);
            donateAuctionBidBlockBinding.btnMakeBidText.setTextColor(MUTED_TEXT);
        }
        bindBidButtonText(donateAuctionState);
        donateAuctionBidBlockBinding.timerLabel.setText(donateAuctionState.getLotState() == DonateAuctionLotState.FUTURE ? R.string.donate_auction_until_start : R.string.donate_auction_until_end);
        updateInputBorder();
    }

    private final boolean canBid(DonateAuctionState donateAuctionState) {
        return donateAuctionState.getLotState() == DonateAuctionLotState.LIVE && DonateAuctionUtilsKt.auctionRemainingMs(donateAuctionState.getEndUnix(), this.serverOffsetMs) > 0 && !donateAuctionState.isLeader() && this.pendingRequestId == 0;
    }

    private final void bindBidButtonText(DonateAuctionState donateAuctionState) {
        String string;
        String string2;
        TextView textView = this.binding.bidBlock.btnMakeBidText;
        if (donateAuctionState.getLotState() == DonateAuctionLotState.FUTURE) {
            long auctionRemainingMs = DonateAuctionUtilsKt.auctionRemainingMs(donateAuctionState.getStartUnix(), this.serverOffsetMs);
            if (donateAuctionState.getStartUnix() <= 0 || auctionRemainingMs <= 0) {
                string2 = getTargetActivity().getString(R.string.donate_auction_button_starting);
            } else if (auctionRemainingMs >= 86400000) {
                string2 = getTargetActivity().getString(R.string.donate_auction_button_start_in_days, new Object[]{DonateAuctionUtilsKt.formatAuctionStartCountdown(getTargetActivity(), auctionRemainingMs)});
            } else {
                string2 = getTargetActivity().getString(R.string.donate_auction_button_starts_in, new Object[]{DonateAuctionUtilsKt.formatAuctionCountdown(auctionRemainingMs)});
            }
            string = string2;
        } else if (donateAuctionState.getLotState() == DonateAuctionLotState.FINISHING) {
            string = getTargetActivity().getString(R.string.donate_auction_button_finishing);
        } else if (donateAuctionState.isLeader()) {
            string = getTargetActivity().getString(R.string.donate_auction_you_are_leader);
        } else {
            string = this.pendingRequestId != 0 ? getTargetActivity().getString(R.string.donate_auction_button_sent) : getTargetActivity().getString(R.string.donate_auction_make_bid);
        }
        textView.setText(string);
    }

    private final void bindStep(DonateAuctionStepChipBinding donateAuctionStepChipBinding, int i, long j, String str) {
        donateAuctionStepChipBinding.stepTitle.setText(str);
        donateAuctionStepChipBinding.stepValue.setText(getTargetActivity().getString(R.string.donate_auction_step_value, new Object[]{DonateUtilsKt.formatWithSpaces(j * i)}));
    }

    private final void bindResultBlock(DonateAuctionState donateAuctionState) {
        DonateAuctionResultBlockBinding donateAuctionResultBlockBinding = this.binding.resultBlock;
        boolean z = true;
        boolean z2 = donateAuctionState.getLotState() == DonateAuctionLotState.SOLD && !StringsKt.isBlank(donateAuctionState.getLeaderName());
        donateAuctionResultBlockBinding.resultPrimaryLabel.setText(donateAuctionState.getLotState() == DonateAuctionLotState.CANCELED ? R.string.donate_auction_result_canceled : R.string.donate_auction_result_finished);
        ImageView resultPrimaryIcon = donateAuctionResultBlockBinding.resultPrimaryIcon;
        Intrinsics.checkNotNullExpressionValue(resultPrimaryIcon, "resultPrimaryIcon");
        resultPrimaryIcon.setVisibility(z2 ? 0 : 8);
        if (z2) {
            donateAuctionResultBlockBinding.resultPrimaryValue.setText(donateAuctionState.getLeaderName());
            donateAuctionResultBlockBinding.resultPrimaryValue.setTextColor(donateAuctionState.isLeader() ? GREEN : GOLD);
        } else {
            donateAuctionResultBlockBinding.resultPrimaryValue.setText(donateAuctionState.getLotState() == DonateAuctionLotState.CANCELED ? R.string.donate_auction_bids_refunded : R.string.donate_auction_result_unsold_note);
            donateAuctionResultBlockBinding.resultPrimaryValue.setTextColor(-1);
        }
        TextView resultPrimaryNote = donateAuctionResultBlockBinding.resultPrimaryNote;
        Intrinsics.checkNotNullExpressionValue(resultPrimaryNote, "resultPrimaryNote");
        TextView textView = resultPrimaryNote;
        if (!z2 || !donateAuctionState.isLeader()) {
            z = false;
        }
        textView.setVisibility(z ? 0 : 8);
        donateAuctionResultBlockBinding.resultPrimaryNote.setText(R.string.donate_auction_won_note);
        LinearLayout resultSecondary = donateAuctionResultBlockBinding.resultSecondary;
        Intrinsics.checkNotNullExpressionValue(resultSecondary, "resultSecondary");
        resultSecondary.setVisibility(0);
        donateAuctionResultBlockBinding.resultSecondaryValue.setText(String.valueOf(donateAuctionState.getBetsCount()));
        donateAuctionResultBlockBinding.resultBlockCard.setBorder((z2 && donateAuctionState.isLeader()) ? WINNER_BORDER_SOFT : BLOCK_BORDER);
        bindNextLotTimer(donateAuctionState);
    }

    private final void bindNextLotTimer(DonateAuctionState donateAuctionState) {
        String string;
        TextView textView = this.binding.resultBlock.resultNextTimer;
        if (donateAuctionState.getNextId() <= 0) {
            string = getTargetActivity().getString(R.string.donate_auction_all_lots_done);
        } else {
            string = donateAuctionState.getNextStartUnix() <= 0 ? getTargetActivity().getString(R.string.donate_auction_lot_not_set) : DonateAuctionUtilsKt.formatAuctionStartCountdown(getTargetActivity(), DonateAuctionUtilsKt.auctionRemainingMs(donateAuctionState.getNextStartUnix(), this.serverOffsetMs));
        }
        textView.setText(string);
    }

    private final void bindBidsPanel(DonateAuctionState donateAuctionState) {
        final DonateAuctionPageBinding donateAuctionPageBinding = this.binding;
        donateAuctionPageBinding.bidsCount.setText(getTargetActivity().getResources().getQuantityString(R.plurals.donate_auction_bids_count, donateAuctionState.getBetsCount(), Integer.valueOf(donateAuctionState.getBetsCount())));
        boolean isEmpty = this.board.isEmpty();
        CustomCardView root = donateAuctionPageBinding.bidsLeader.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        boolean z = true;
        root.setVisibility(!isEmpty && donateAuctionState.getHasLeader() ? 0 : 8);
        LinearLayout bidsHeader = donateAuctionPageBinding.bidsHeader;
        Intrinsics.checkNotNullExpressionValue(bidsHeader, "bidsHeader");
        bidsHeader.setVisibility(!isEmpty ? 0 : 8);
        RecyclerView rvBids = donateAuctionPageBinding.rvBids;
        Intrinsics.checkNotNullExpressionValue(rvBids, "rvBids");
        rvBids.setVisibility(!isEmpty ? 0 : 8);
        LinearLayout root2 = donateAuctionPageBinding.bidsEmpty.getRoot();
        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
        root2.setVisibility(!isEmpty ? 8 : 0);
        if (isEmpty) {
            this.bidsAdapter.submitList(CollectionsKt.emptyList());
            if (donateAuctionState.getLotState().isFinished()) {
                DonateAuctionEmptyStateBinding bidsEmpty = donateAuctionPageBinding.bidsEmpty;
                Intrinsics.checkNotNullExpressionValue(bidsEmpty, "bidsEmpty");
                bind(bidsEmpty, R.string.donate_auction_empty_not_sold_title, R.string.donate_auction_empty_not_sold_subtitle);
                return;
            } else if (donateAuctionState.getLotState() == DonateAuctionLotState.FUTURE) {
                DonateAuctionEmptyStateBinding bidsEmpty2 = donateAuctionPageBinding.bidsEmpty;
                Intrinsics.checkNotNullExpressionValue(bidsEmpty2, "bidsEmpty");
                bind(bidsEmpty2, R.string.donate_auction_empty_not_started_title, R.string.donate_auction_empty_not_started_subtitle);
                return;
            } else {
                DonateAuctionEmptyStateBinding bidsEmpty3 = donateAuctionPageBinding.bidsEmpty;
                Intrinsics.checkNotNullExpressionValue(bidsEmpty3, "bidsEmpty");
                bind(bidsEmpty3, R.string.donate_auction_no_bids_yet, R.string.donate_auction_empty_live_subtitle);
                return;
            }
        }
        Object first = CollectionsKt.first((List<? extends Object>) this.board);
        DonateAuctionBid donateAuctionBid = (DonateAuctionBid) first;
        if (!donateAuctionState.getHasLeader()) {
            first = null;
        }
        DonateAuctionBid donateAuctionBid2 = (DonateAuctionBid) first;
        if (donateAuctionBid2 != null) {
            DonateAuctionLeaderCardBinding donateAuctionLeaderCardBinding = donateAuctionPageBinding.bidsLeader;
            DonateAuctionChipBinding leaderChip = donateAuctionLeaderCardBinding.leaderChip;
            Intrinsics.checkNotNullExpressionValue(leaderChip, "leaderChip");
            DonateAuctionChipStyle donateAuctionChipStyle = DonateAuctionChipStyle.GOLD;
            String string = getTargetActivity().getString(donateAuctionState.getLotState() == DonateAuctionLotState.SOLD ? R.string.donate_auction_status_winner : R.string.donate_auction_status_leader);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            DonateAuctionUtilsKt.applyStyle(leaderChip, donateAuctionChipStyle, string);
            CustomCardView root3 = donateAuctionLeaderCardBinding.leaderMeChip.getRoot();
            Intrinsics.checkNotNullExpressionValue(root3, "getRoot(...)");
            root3.setVisibility(donateAuctionBid2.isMe() ? 0 : 8);
            DonateAuctionChipBinding leaderMeChip = donateAuctionLeaderCardBinding.leaderMeChip;
            Intrinsics.checkNotNullExpressionValue(leaderMeChip, "leaderMeChip");
            DonateAuctionChipStyle donateAuctionChipStyle2 = DonateAuctionChipStyle.GREEN;
            String string2 = getTargetActivity().getString(R.string.donate_auction_me);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            DonateAuctionUtilsKt.applyStyle(leaderMeChip, donateAuctionChipStyle2, string2);
            donateAuctionLeaderCardBinding.leaderName.setText(donateAuctionBid2.getName());
            donateAuctionLeaderCardBinding.leaderAmount.setText(DonateUtilsKt.formatWithSpaces(donateAuctionBid2.getAmount()));
            donateAuctionLeaderCardBinding.leaderCurrency.setImageResource(DonateAuctionUtilsKt.auctionCurrencyIcon(donateAuctionState.getCurrency()));
            donateAuctionLeaderCardBinding.leaderTime.setText(DonateAuctionUtilsKt.formatAuctionClock(donateAuctionBid2.getTimeUnix()));
        }
        int i = donateAuctionBid2 != null ? 2 : 1;
        List<DonateAuctionBid> list = this.board;
        if (donateAuctionBid2 != null) {
            list = CollectionsKt.drop(list, 1);
        }
        List<DonateAuctionBid> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        int i2 = 0;
        for (Object obj : list2) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList.add(DonateAuctionBid.copy$default((DonateAuctionBid) obj, null, 0L, 0L, false, i + i2, 15, null));
            i2 = i3;
        }
        ArrayList arrayList2 = arrayList;
        this.bidsAdapter.setCurrency(donateAuctionState.getCurrency());
        RecyclerView.LayoutManager layoutManager = donateAuctionPageBinding.rvBids.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        final boolean z2 = linearLayoutManager == null || linearLayoutManager.findFirstVisibleItemPosition() <= 0;
        this.bidsAnimator.setAnimateAdds((this.scrollBidsToTop || this.bidsAdapter.getItemCount() <= 0 || donateAuctionState.getLotState() != DonateAuctionLotState.LIVE) ? false : false);
        this.bidsAdapter.submitList(arrayList2, new Runnable() {
            @Override
            public final void run() {
                DonateAuctionPage.bindBidsPanel$lambda$0$4(DonateAuctionPage.this, z2, donateAuctionPageBinding);
            }
        });
    }

    public static final void bindBidsPanel$lambda$0$4(DonateAuctionPage donateAuctionPage, boolean z, DonateAuctionPageBinding donateAuctionPageBinding) {
        if (donateAuctionPage.scrollBidsToTop || z) {
            donateAuctionPage.scrollBidsToTop = false;
            donateAuctionPageBinding.rvBids.scrollToPosition(0);
        }
    }

    private final void bind(DonateAuctionEmptyStateBinding donateAuctionEmptyStateBinding, int i, int i2) {
        donateAuctionEmptyStateBinding.emptyTitle.setText(i);
        donateAuctionEmptyStateBinding.emptySubtitle.setText(i2);
    }

    private final void updateTicking() {
        this.mainHandler.removeCallbacks(this.tickRunnable);
        if (!this.pageSelected || this.state == null) {
            return;
        }
        this.mainHandler.postDelayed(this.tickRunnable, 1000L);
    }

    public final void onTick() {
        DonateAuctionState donateAuctionState;
        if (this.pageSelected && (donateAuctionState = this.state) != null) {
            if (donateAuctionState.getAvailable() && donateAuctionState.getLotState() == DonateAuctionLotState.LIVE && DonateAuctionUtilsKt.auctionRemainingMs(donateAuctionState.getEndUnix(), this.serverOffsetMs) <= 0 && this.binding.bidBlock.btnMakeBid.isEnabled()) {
                bindBidBlock(donateAuctionState);
            }
            bindTimers();
            CustomCardView root = this.overlay.auctionLotsDialog.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            if (root.getVisibility() == 0) {
                this.lotsAdapter.tick();
            }
        }
    }

    private final void bindTimers() {
        String formatAuctionCountdown;
        DonateAuctionState donateAuctionState = this.state;
        if (donateAuctionState != null && donateAuctionState.getAvailable()) {
            if (donateAuctionState.getLotState().isFinished()) {
                bindNextLotTimer(donateAuctionState);
                return;
            }
            DonateAuctionBidBlockBinding donateAuctionBidBlockBinding = this.binding.bidBlock;
            TextView textView = donateAuctionBidBlockBinding.timerValue;
            if (donateAuctionState.getLotState() == DonateAuctionLotState.FUTURE) {
                formatAuctionCountdown = DonateAuctionUtilsKt.formatAuctionStartCountdown(getTargetActivity(), DonateAuctionUtilsKt.auctionRemainingMs(donateAuctionState.getStartUnix(), this.serverOffsetMs));
            } else {
                formatAuctionCountdown = DonateAuctionUtilsKt.formatAuctionCountdown(DonateAuctionUtilsKt.auctionRemainingMs(donateAuctionState.getEndUnix(), this.serverOffsetMs));
            }
            textView.setText(formatAuctionCountdown);
            if (donateAuctionState.getLotState() == DonateAuctionLotState.FUTURE) {
                bindBidButtonText(donateAuctionState);
            }
            long auctionRemainingMs = DonateAuctionUtilsKt.auctionRemainingMs(donateAuctionState.getEndUnix(), this.serverOffsetMs);
            boolean z = donateAuctionState.getLotState() == DonateAuctionLotState.LIVE && 1 <= auctionRemainingMs && auctionRemainingMs < 180001;
            if (Intrinsics.areEqual(this.lastMinutesBound, Boolean.valueOf(z))) {
                return;
            }
            this.lastMinutesBound = Boolean.valueOf(z);
            this.timerPulse.setRunning(z);
            int i = z ? RED : -1;
            donateAuctionBidBlockBinding.timerValue.setTextColor(i);
            donateAuctionBidBlockBinding.timerIcon.setColorFilter(i);
            if (z) {
                donateAuctionBidBlockBinding.timerLabel.setText(R.string.donate_auction_last_minutes);
                TextView textView2 = donateAuctionBidBlockBinding.timerLabel;
                int i2 = RED;
                textView2.setTextColor(i2);
                CustomCardView bidBlockCard = donateAuctionBidBlockBinding.bidBlockCard;
                Intrinsics.checkNotNullExpressionValue(bidBlockCard, "bidBlockCard");
                CustomCardView.setBackground$default(bidBlockCard, LAST_MINUTES_BACKGROUND, 90, null, 4, null);
                donateAuctionBidBlockBinding.bidBlockCard.setBorder(i2);
                return;
            }
            donateAuctionBidBlockBinding.timerLabel.setText(donateAuctionState.getLotState() == DonateAuctionLotState.FUTURE ? R.string.donate_auction_until_start : R.string.donate_auction_until_end);
            donateAuctionBidBlockBinding.timerLabel.setTextColor(MUTED_TEXT);
            donateAuctionBidBlockBinding.bidBlockCard.setBackground(BLOCK_BACKGROUND);
            donateAuctionBidBlockBinding.bidBlockCard.setBorder(BLOCK_BORDER);
        }
    }

    private final void playExtendPop(int i) {
        DonateAuctionChipBinding donateAuctionChipBinding = this.binding.bidBlock.timerExtendChip;
        if (i <= 0 || !this.pageSelected) {
            return;
        }
        Intrinsics.checkNotNull(donateAuctionChipBinding);
        DonateAuctionChipStyle donateAuctionChipStyle = DonateAuctionChipStyle.EXTEND;
        String string = getTargetActivity().getString(R.string.donate_auction_extend_seconds, new Object[]{Integer.valueOf(i)});
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        DonateAuctionUtilsKt.applyStyle(donateAuctionChipBinding, donateAuctionChipStyle, string);
        CustomCardView root = donateAuctionChipBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        DonateAuctionAnimationsKt.playAuctionPop$default(root, 0L, 1, null);
    }

    private final void stopAnimations() {
        this.livePulse.stop();
        this.timerPulse.stop();
        CustomCardView root = this.binding.bidBlock.timerExtendChip.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        DonateAuctionAnimationsKt.resetAuctionPop(root);
        this.binding.lotConfetti.stop();
    }

    private final void setupListeners() {
        DonateAuctionPageBinding donateAuctionPageBinding = this.binding;
        donateAuctionPageBinding.btnLots.getRoot().setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                DonateAuctionPage.this.openLotsDialog();
            }
        });
        donateAuctionPageBinding.btnLotInfo.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                DonateAuctionPage.setupListeners$lambda$0$1(DonateAuctionPage.this, view);
            }
        });
        donateAuctionPageBinding.bidBlock.stepOne.getRoot().setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                DonateAuctionPage.this.applyStep(1);
            }
        });
        donateAuctionPageBinding.bidBlock.stepFive.getRoot().setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                DonateAuctionPage.this.applyStep(5);
            }
        });
        donateAuctionPageBinding.bidBlock.stepTen.getRoot().setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                DonateAuctionPage.this.applyStep(10);
            }
        });
        KeyboardEditText bidInput = donateAuctionPageBinding.bidBlock.bidInput;
        Intrinsics.checkNotNullExpressionValue(bidInput, "bidInput");
        bidInput.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override
            public void afterTextChanged(Editable editable) {
                DonateAuctionPage.this.updateInputBorder();
            }
        });
        donateAuctionPageBinding.bidBlock.btnMakeBid.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                DonateAuctionPage.this.onMakeBidClick();
            }
        });
        DonateAuctionOverlayBinding donateAuctionOverlayBinding = this.overlay;
        donateAuctionOverlayBinding.auctionModalRoot.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                DonateAuctionPage.this.hideModals();
            }
        });
        donateAuctionOverlayBinding.auctionConfirmDialog.confirmClose.getRoot().setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                DonateAuctionPage.this.hideModals();
            }
        });
        donateAuctionOverlayBinding.auctionConfirmDialog.confirmCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                DonateAuctionPage.this.hideModals();
            }
        });
        donateAuctionOverlayBinding.auctionConfirmDialog.confirmAccept.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                DonateAuctionPage.this.onConfirmBid();
            }
        });
        donateAuctionOverlayBinding.auctionInfoDialog.infoClose.getRoot().setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                DonateAuctionPage.this.hideModals();
            }
        });
        donateAuctionOverlayBinding.auctionLotsDialog.lotsClose.getRoot().setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                DonateAuctionPage.this.hideModals();
            }
        });
        donateAuctionOverlayBinding.auctionLotsDialog.tabUpcoming.getRoot().setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                DonateAuctionPage.this.selectLotsTab(false);
            }
        });
        donateAuctionOverlayBinding.auctionLotsDialog.tabFinished.getRoot().setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                DonateAuctionPage.this.selectLotsTab(true);
            }
        });
        for (FrameLayout frameLayout : CollectionsKt.listOf((Object[]) new FrameLayout[]{donateAuctionPageBinding.btnLots.getRoot(), donateAuctionPageBinding.btnLotInfo, donateAuctionPageBinding.bidBlock.stepOne.getRoot(), donateAuctionPageBinding.bidBlock.stepFive.getRoot(), donateAuctionPageBinding.bidBlock.stepTen.getRoot(), donateAuctionPageBinding.bidBlock.btnMakeBid, this.overlay.auctionConfirmDialog.confirmCancel, this.overlay.auctionConfirmDialog.confirmAccept, this.overlay.auctionConfirmDialog.confirmClose.getRoot(), this.overlay.auctionInfoDialog.infoClose.getRoot(), this.overlay.auctionLotsDialog.lotsClose.getRoot(), this.overlay.auctionLotsDialog.tabUpcoming.getRoot(), this.overlay.auctionLotsDialog.tabFinished.getRoot()})) {
            Intrinsics.checkNotNull(frameLayout);
            DonateAuctionAnimationsKt.setAuctionPressFeedback(frameLayout);
        }
    }

    public static final void setupListeners$lambda$0$1(DonateAuctionPage donateAuctionPage, View view) {
        DonateAuctionState donateAuctionState = donateAuctionPage.state;
        if (donateAuctionState != null) {
            if (!donateAuctionState.getAvailable()) {
                donateAuctionState = null;
            }
            if (donateAuctionState != null) {
                donateAuctionPage.requestInfo(donateAuctionState.getId());
            }
        }
    }

    private final long inputAmount() {
        String obj;
        Long longOrNull;
        Editable text = this.binding.bidBlock.bidInput.getText();
        if (text != null) {
            Editable editable = text;
            StringBuilder sb = new StringBuilder();
            int length = editable.length();
            for (int i = 0; i < length; i++) {
                char charAt = editable.charAt(i);
                if (Character.isDigit(charAt)) {
                    sb.append(charAt);
                }
            }
            CharSequence take = StringsKt.take(sb, 9);
            if (take == null || (obj = take.toString()) == null || (longOrNull = StringsKt.toLongOrNull(obj)) == null) {
                return 0L;
            }
            return longOrNull.longValue();
        }
        return 0L;
    }

    public final void applyStep(int i) {
        DonateAuctionState donateAuctionState = this.state;
        if (donateAuctionState != null && donateAuctionState.getBetStep() > 0 && canBid(donateAuctionState)) {
            long coerceAtMost = RangesKt.coerceAtMost(donateAuctionState.getPrice() + (donateAuctionState.getBetStep() * i), donateAuctionState.getMaxBet());
            KeyboardEditText keyboardEditText = this.binding.bidBlock.bidInput;
            keyboardEditText.setText(DonateUtilsKt.formatWithSpaces(coerceAtMost));
            Editable text = keyboardEditText.getText();
            keyboardEditText.setSelection(text != null ? text.length() : 0);
        }
    }

    public final void updateInputBorder() {
        int i;
        DonateAuctionState donateAuctionState = this.state;
        if (donateAuctionState == null) {
            return;
        }
        long inputAmount = inputAmount();
        if (inputAmount <= 0) {
            i = INPUT_BORDER;
        } else if (inputAmount < donateAuctionState.getMinimumBet() || inputAmount > donateAuctionState.getBalance() || inputAmount > donateAuctionState.getMaxBet()) {
            i = RED;
        } else {
            i = GOLD;
        }
        this.binding.bidBlock.bidInputCard.setBorder(i);
    }

    public final void onMakeBidClick() {
        String str;
        DonateAuctionState donateAuctionState = this.state;
        if (donateAuctionState != null && canBid(donateAuctionState)) {
            long inputAmount = inputAmount();
            String currencyName = currencyName(donateAuctionState.getCurrency());
            if (inputAmount <= 0) {
                str = getTargetActivity().getString(R.string.donate_auction_error_invalid);
            } else if (inputAmount > donateAuctionState.getMaxBet()) {
                str = getTargetActivity().getString(R.string.donate_auction_error_max, new Object[]{DonateUtilsKt.formatWithSpaces(donateAuctionState.getMaxBet()), currencyName});
            } else if (inputAmount < donateAuctionState.getMinimumBet()) {
                str = getTargetActivity().getString(R.string.donate_auction_error_min_bid, new Object[]{DonateUtilsKt.formatWithSpaces(donateAuctionState.getMinimumBet()), currencyName});
            } else if (inputAmount > donateAuctionState.getBalance()) {
                str = getTargetActivity().getString(donateAuctionState.getCurrency() == DonateAuctionCurrency.RUB ? R.string.donate_auction_error_balance_rub : R.string.donate_auction_error_balance_az);
            } else {
                str = null;
            }
            if (str != null) {
                showToast(new DonateAuctionNotice(DonateAuctionNoticeType.ERROR, str));
            } else {
                openConfirmDialog(donateAuctionState, inputAmount);
            }
        }
    }

    public final void onConfirmBid() {
        ConfirmSnapshot confirmSnapshot = this.confirmSnapshot;
        if (confirmSnapshot == null) {
            return;
        }
        hideModals();
        DonateAuctionState donateAuctionState = this.state;
        if (donateAuctionState != null && donateAuctionState.getId() == confirmSnapshot.getLotId() && canBid(donateAuctionState)) {
            int i = this.requestId + 1;
            this.requestId = i;
            click$default(this, 22, 0, this.gson.toJson(MapsKt.linkedMapOf(TuplesKt.to(UpdateServiceContract.BundleKey.REQUEST_ID, Integer.valueOf(i)), TuplesKt.to("lotId", Integer.valueOf(confirmSnapshot.getLotId())), TuplesKt.to("seenBet", Long.valueOf(confirmSnapshot.getSeenBet())), TuplesKt.to("amount", String.valueOf(confirmSnapshot.getAmount())))), 2, null);
            setPendingRequest(this.requestId);
        }
    }

    public final void setPendingRequest(int i) {
        this.mainHandler.removeCallbacks(this.bidTimeoutRunnable);
        this.pendingRequestId = i;
        if (i != 0) {
            this.mainHandler.postDelayed(this.bidTimeoutRunnable, 10000L);
        }
        DonateAuctionState donateAuctionState = this.state;
        if (donateAuctionState != null && this.pageSelected && donateAuctionState.getAvailable()) {
            CustomCardView root = this.binding.bidBlock.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            if (root.getVisibility() == 0) {
                bindBidBlock(donateAuctionState);
            }
        }
    }

    private final String currencyName(DonateAuctionCurrency donateAuctionCurrency) {
        String string = getTargetActivity().getString(donateAuctionCurrency == DonateAuctionCurrency.RUB ? R.string.donate_auction_currency_rub : R.string.donate_auction_currency_az);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    private final void showModal(View view) {
        DonateAuctionOverlayBinding donateAuctionOverlayBinding = this.overlay;
        CustomCardView root = donateAuctionOverlayBinding.auctionConfirmDialog.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        root.setVisibility(view == donateAuctionOverlayBinding.auctionConfirmDialog.getRoot() ? 0 : 8);
        CustomCardView root2 = donateAuctionOverlayBinding.auctionInfoDialog.getRoot();
        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
        root2.setVisibility(view == donateAuctionOverlayBinding.auctionInfoDialog.getRoot() ? 0 : 8);
        CustomCardView root3 = donateAuctionOverlayBinding.auctionLotsDialog.getRoot();
        Intrinsics.checkNotNullExpressionValue(root3, "getRoot(...)");
        root3.setVisibility(view == donateAuctionOverlayBinding.auctionLotsDialog.getRoot() ? 0 : 8);
        FrameLayout auctionModalRoot = donateAuctionOverlayBinding.auctionModalRoot;
        Intrinsics.checkNotNullExpressionValue(auctionModalRoot, "auctionModalRoot");
        auctionModalRoot.setVisibility(0);
    }

    public final void hideModals() {
        DonateAuctionPage donateAuctionPage;
        DonateAuctionOverlayBinding donateAuctionOverlayBinding = this.overlay;
        CustomCardView root = donateAuctionOverlayBinding.auctionLotsDialog.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        if (root.getVisibility() == 0) {
            this.mainHandler.removeCallbacks(this.lotsRefreshRunnable);
            donateAuctionPage = this;
            click$default(donateAuctionPage, 24, 0, null, 6, null);
        } else {
            donateAuctionPage = this;
        }
        FrameLayout auctionModalRoot = donateAuctionOverlayBinding.auctionModalRoot;
        Intrinsics.checkNotNullExpressionValue(auctionModalRoot, "auctionModalRoot");
        auctionModalRoot.setVisibility(8);
        CustomCardView root2 = donateAuctionOverlayBinding.auctionConfirmDialog.getRoot();
        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
        root2.setVisibility(8);
        CustomCardView root3 = donateAuctionOverlayBinding.auctionInfoDialog.getRoot();
        Intrinsics.checkNotNullExpressionValue(root3, "getRoot(...)");
        root3.setVisibility(8);
        CustomCardView root4 = donateAuctionOverlayBinding.auctionLotsDialog.getRoot();
        Intrinsics.checkNotNullExpressionValue(root4, "getRoot(...)");
        root4.setVisibility(8);
        donateAuctionPage.confirmSnapshot = null;
        donateAuctionPage.infoLotId = 0;
    }

    private final void closeConfirm() {
        CustomCardView root = this.overlay.auctionConfirmDialog.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        if (root.getVisibility() == 0) {
            hideModals();
        }
    }

    private final void openConfirmDialog(DonateAuctionState donateAuctionState, long j) {
        String string;
        this.confirmSnapshot = new ConfirmSnapshot(donateAuctionState.getId(), donateAuctionState.getHasLeader() ? donateAuctionState.getLeaderMoney() : 0L, j);
        int auctionCurrencyIcon = DonateAuctionUtilsKt.auctionCurrencyIcon(donateAuctionState.getCurrency());
        DonateAuctionConfirmDialogBinding donateAuctionConfirmDialogBinding = this.overlay.auctionConfirmDialog;
        ImageView confirmLotImage = donateAuctionConfirmDialogBinding.confirmLotImage;
        Intrinsics.checkNotNullExpressionValue(confirmLotImage, "confirmLotImage");
        DonateAuctionUtilsKt.setAuctionLotImage(confirmLotImage, donateAuctionState.getImage());
        donateAuctionConfirmDialogBinding.confirmLotName.setText(donateAuctionState.getDisplayName());
        TextView textView = donateAuctionConfirmDialogBinding.confirmLotMeta;
        if (StringsKt.isBlank(donateAuctionState.getTag())) {
            string = getTargetActivity().getString(R.string.donate_auction_lot_counter, new Object[]{Integer.valueOf(donateAuctionState.getCurrentLot()), Integer.valueOf(donateAuctionState.getTotalLots())});
        } else {
            string = getTargetActivity().getString(R.string.donate_auction_lot_meta, new Object[]{Integer.valueOf(donateAuctionState.getCurrentLot()), Integer.valueOf(donateAuctionState.getTotalLots()), donateAuctionState.getTag()});
        }
        textView.setText(string);
        DonateAuctionAmountRowBinding confirmRowAvailable = donateAuctionConfirmDialogBinding.confirmRowAvailable;
        Intrinsics.checkNotNullExpressionValue(confirmRowAvailable, "confirmRowAvailable");
        bind$default(this, confirmRowAvailable, R.string.donate_auction_confirm_available, donateAuctionState.getBalance(), auctionCurrencyIcon, false, 8, null);
        if (donateAuctionState.getHasLeader()) {
            DonateAuctionAmountRowBinding confirmRowCurrent = donateAuctionConfirmDialogBinding.confirmRowCurrent;
            Intrinsics.checkNotNullExpressionValue(confirmRowCurrent, "confirmRowCurrent");
            bind$default(this, confirmRowCurrent, R.string.donate_auction_confirm_current, donateAuctionState.getPrice(), auctionCurrencyIcon, false, 8, null);
        } else {
            DonateAuctionAmountRowBinding confirmRowCurrent2 = donateAuctionConfirmDialogBinding.confirmRowCurrent;
            Intrinsics.checkNotNullExpressionValue(confirmRowCurrent2, "confirmRowCurrent");
            bind$default(this, confirmRowCurrent2, R.string.donate_auction_start_price, donateAuctionState.getStartPrice(), auctionCurrencyIcon, false, 8, null);
        }
        DonateAuctionAmountRowBinding confirmRowBid = donateAuctionConfirmDialogBinding.confirmRowBid;
        Intrinsics.checkNotNullExpressionValue(confirmRowBid, "confirmRowBid");
        bind(confirmRowBid, R.string.donate_auction_confirm_bid, j, auctionCurrencyIcon, true);
        DonateAuctionAmountRowBinding confirmRowAfter = donateAuctionConfirmDialogBinding.confirmRowAfter;
        Intrinsics.checkNotNullExpressionValue(confirmRowAfter, "confirmRowAfter");
        bind$default(this, confirmRowAfter, R.string.donate_auction_confirm_after, donateAuctionState.getBalance() - j, auctionCurrencyIcon, false, 8, null);
        donateAuctionConfirmDialogBinding.confirmWarning.setText(getTargetActivity().getString(R.string.donate_auction_confirm_question, new Object[]{DonateUtilsKt.formatWithSpaces(j), currencyName(donateAuctionState.getCurrency()), donateAuctionState.getDisplayName()}));
        CustomCardView root = donateAuctionConfirmDialogBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        showModal(root);
    }

    static void bind$default(DonateAuctionPage donateAuctionPage, DonateAuctionAmountRowBinding donateAuctionAmountRowBinding, int i, long j, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            z = false;
        }
        donateAuctionPage.bind(donateAuctionAmountRowBinding, i, j, i2, z);
    }

    private final void bind(DonateAuctionAmountRowBinding donateAuctionAmountRowBinding, int i, long j, int i2, boolean z) {
        int i3 = z ? R.dimen._11sdp : R.dimen._6sdp;
        int dimensionPixelSize = getTargetActivity().getResources().getDimensionPixelSize(z ? R.dimen._10sdp : R.dimen._6sdp);
        donateAuctionAmountRowBinding.amountRowLabel.setText(i);
        donateAuctionAmountRowBinding.amountRowValue.setText(DonateUtilsKt.formatWithSpaces(j));
        donateAuctionAmountRowBinding.amountRowValue.setTextSize(0, getTargetActivity().getResources().getDimension(i3));
        donateAuctionAmountRowBinding.amountRowValue.setTextColor(z ? GOLD : -1);
        donateAuctionAmountRowBinding.amountRowCurrency.setImageResource(i2);
        ImageView imageView = donateAuctionAmountRowBinding.amountRowCurrency;
        ViewGroup.LayoutParams layoutParams = donateAuctionAmountRowBinding.amountRowCurrency.getLayoutParams();
        layoutParams.width = dimensionPixelSize;
        layoutParams.height = dimensionPixelSize;
        imageView.setLayoutParams(layoutParams);
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void requestInfo(int r12) {
        /*
            Method dump skipped, instructions count: 234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.commonui.elements.donate.presentation.pages.DonateAuctionPage.requestInfo(int):void");
    }

    private final void applyInfo(DonateAuctionInfo donateAuctionInfo) {
        if (donateAuctionInfo.getId() == this.infoLotId) {
            CustomCardView root = this.overlay.auctionInfoDialog.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            if (root.getVisibility() == 0) {
                bindInfoDialog(donateAuctionInfo);
            }
        }
    }

    private final void bindInfoDialog(DonateAuctionInfo donateAuctionInfo) {
        DonateAuctionInfoDialogBinding donateAuctionInfoDialogBinding = this.overlay.auctionInfoDialog;
        CustomCardView root = donateAuctionInfoDialogBinding.infoCounterChip.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        root.setVisibility(donateAuctionInfo.getTotalLots() > 0 ? 0 : 8);
        DonateAuctionChipBinding infoCounterChip = donateAuctionInfoDialogBinding.infoCounterChip;
        Intrinsics.checkNotNullExpressionValue(infoCounterChip, "infoCounterChip");
        DonateAuctionChipStyle donateAuctionChipStyle = DonateAuctionChipStyle.GOLD;
        String string = getTargetActivity().getString(R.string.donate_auction_lot_counter, new Object[]{Integer.valueOf(donateAuctionInfo.getCurrentLot()), Integer.valueOf(donateAuctionInfo.getTotalLots())});
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        DonateAuctionUtilsKt.applyStyle(infoCounterChip, donateAuctionChipStyle, string);
        donateAuctionInfoDialogBinding.infoTitle.setText(donateAuctionInfo.getName());
        ImageView infoImage = donateAuctionInfoDialogBinding.infoImage;
        Intrinsics.checkNotNullExpressionValue(infoImage, "infoImage");
        DonateAuctionUtilsKt.setAuctionLotImage(infoImage, donateAuctionInfo.getImage());
        TextView infoAboutTitle = donateAuctionInfoDialogBinding.infoAboutTitle;
        Intrinsics.checkNotNullExpressionValue(infoAboutTitle, "infoAboutTitle");
        infoAboutTitle.setVisibility(!StringsKt.isBlank(donateAuctionInfo.getBody()) ? 0 : 8);
        TextView infoAbout = donateAuctionInfoDialogBinding.infoAbout;
        Intrinsics.checkNotNullExpressionValue(infoAbout, "infoAbout");
        infoAbout.setVisibility(StringsKt.isBlank(donateAuctionInfo.getBody()) ? 8 : 0);
        donateAuctionInfoDialogBinding.infoAbout.setText(ChatEmoji.toSpannable$default(ChatEmoji.INSTANCE, donateAuctionInfo.getBody(), 0.0f, null, 3, null));
        TextView infoSpecsTitle = donateAuctionInfoDialogBinding.infoSpecsTitle;
        Intrinsics.checkNotNullExpressionValue(infoSpecsTitle, "infoSpecsTitle");
        infoSpecsTitle.setVisibility(8);
        LinearLayout infoSpecs = donateAuctionInfoDialogBinding.infoSpecs;
        Intrinsics.checkNotNullExpressionValue(infoSpecs, "infoSpecs");
        infoSpecs.setVisibility(8);
        TextView infoBonusesTitle = donateAuctionInfoDialogBinding.infoBonusesTitle;
        Intrinsics.checkNotNullExpressionValue(infoBonusesTitle, "infoBonusesTitle");
        infoBonusesTitle.setVisibility(8);
        LinearLayout infoBonuses = donateAuctionInfoDialogBinding.infoBonuses;
        Intrinsics.checkNotNullExpressionValue(infoBonuses, "infoBonuses");
        infoBonuses.setVisibility(8);
        TextView infoWarningTitle = donateAuctionInfoDialogBinding.infoWarningTitle;
        Intrinsics.checkNotNullExpressionValue(infoWarningTitle, "infoWarningTitle");
        infoWarningTitle.setVisibility(8);
        TextView infoWarning = donateAuctionInfoDialogBinding.infoWarning;
        Intrinsics.checkNotNullExpressionValue(infoWarning, "infoWarning");
        infoWarning.setVisibility(8);
    }

    public final void openLotsDialog() {
        this.lotsTabFinished = false;
        bindLotsDialog();
        CustomCardView root = this.overlay.auctionLotsDialog.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        showModal(root);
        click$default(this, 23, 0, null, 6, null);
        loadLots(this.catalog == null);
        this.mainHandler.removeCallbacks(this.lotsRefreshRunnable);
        this.mainHandler.postDelayed(this.lotsRefreshRunnable, LOTS_REFRESH_MS);
    }

    public final void selectLotsTab(boolean z) {
        if (this.lotsTabFinished == z) {
            return;
        }
        this.lotsTabFinished = z;
        bindLotsDialog();
        this.overlay.auctionLotsDialog.rvLots.scrollToPosition(0);
    }

    public final void loadLots(boolean z) {
        Job launch$default;
        Job job = this.lotsJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        launch$default = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new DonateAuctionPage$loadLots$1(z, this, null), 3, null);
        this.lotsJob = launch$default;
    }

    public final void rebuildLots() {
        List<DonateAuctionQueueModel> list;
        long j;
        long j2;
        Long duration;
        Map<Integer, DonateAuctionCatalogModel> map = this.catalog;
        if (map == null || (list = this.queue) == null) {
            return;
        }
        DonateAuctionState donateAuctionState = this.state;
        DonateAuctionState donateAuctionState2 = (donateAuctionState == null || !donateAuctionState.getAvailable()) ? null : donateAuctionState;
        DonateAuctionState donateAuctionState3 = (donateAuctionState2 == null || !(donateAuctionState2.getLotState() == DonateAuctionLotState.LIVE || donateAuctionState2.getLotState() == DonateAuctionLotState.FINISHING)) ? null : donateAuctionState2;
        DonateAuctionState donateAuctionState4 = (donateAuctionState2 == null || donateAuctionState2.getLotState() != DonateAuctionLotState.FUTURE) ? null : donateAuctionState2;
        List<DonateAuctionQueueModel> list2 = list;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            if (DonateAuctionLotState.Companion.from(((DonateAuctionQueueModel) obj).getState()) == DonateAuctionLotState.FUTURE) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            DonateAuctionQueueModel donateAuctionQueueModel = (DonateAuctionQueueModel) next;
            Integer id = donateAuctionQueueModel.getId();
            if (map.containsKey(Integer.valueOf(id != null ? id.intValue() : 0))) {
                if (!Intrinsics.areEqual(donateAuctionQueueModel.getId(), donateAuctionState3 != null ? Integer.valueOf(donateAuctionState3.getId()) : null)) {
                    arrayList2.add(next);
                }
            }
        }
        List sortedWith = CollectionsKt.sortedWith(arrayList2, ComparisonsKt.compareBy(new Function1() {
            @Override
            public final Object invoke(Object obj2) {
                return DonateAuctionPage.rebuildLots$lambda$5((DonateAuctionQueueModel) obj2);
            }
        }, new Function1() {
            @Override
            public final Object invoke(Object obj2) {
                return DonateAuctionPage.rebuildLots$lambda$6((DonateAuctionQueueModel) obj2);
            }
        }));
        ArrayList arrayList3 = new ArrayList();
        int i = 0;
        long j3 = 0;
        long j4 = 0;
        for (Object obj2 : sortedWith) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            DonateAuctionQueueModel donateAuctionQueueModel2 = (DonateAuctionQueueModel) obj2;
            Integer id2 = donateAuctionQueueModel2.getId();
            if (id2 != null) {
                int intValue = id2.intValue();
                if (i == 0) {
                    if (donateAuctionState3 != null) {
                        j = donateAuctionState3.getEndUnix() + BREAK_SECONDS;
                    } else if (donateAuctionState4 != null && donateAuctionState4.getId() == intValue) {
                        j = donateAuctionState4.getStartUnix();
                    } else if (donateAuctionState2 == null || donateAuctionState2.getNextId() != intValue || donateAuctionState2.getNextStartUnix() <= 0) {
                        Long startUnix = donateAuctionQueueModel2.getStartUnix();
                        if (startUnix != null) {
                            j = startUnix.longValue();
                        }
                        j2 = 0;
                    } else {
                        j = donateAuctionState2.getNextStartUnix();
                    }
                    j2 = j;
                } else {
                    if (j3 > 0) {
                        j = j3 + j4 + BREAK_SECONDS;
                        j2 = j;
                    }
                    j2 = 0;
                }
                DonateAuctionCatalogModel donateAuctionCatalogModel = map.get(Integer.valueOf(intValue));
                long longValue = (donateAuctionCatalogModel == null || (duration = donateAuctionCatalogModel.getDuration()) == null) ? 0L : duration.longValue();
                if (donateAuctionState4 == null || donateAuctionState4.getId() != intValue) {
                    arrayList3.add(card((DonateAuctionCatalogModel) MapsKt.getValue(map, Integer.valueOf(intValue)), donateAuctionQueueModel2, j2, arrayList3.isEmpty()));
                }
                j3 = j2;
                j4 = longValue;
            }
            i = i2;
        }
        this.upcoming = arrayList3;
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : list2) {
            DonateAuctionQueueModel donateAuctionQueueModel3 = (DonateAuctionQueueModel) obj3;
            if (DonateAuctionLotState.Companion.from(donateAuctionQueueModel3.getState()).isFinished()) {
                Integer id3 = donateAuctionQueueModel3.getId();
                if (map.containsKey(Integer.valueOf(id3 != null ? id3.intValue() : 0))) {
                    arrayList4.add(obj3);
                }
            }
        }
        final Comparator comparator = new Comparator() {
            @Override
            public final int compare(T t, T t2) {
                Long finishedUnix = ((DonateAuctionQueueModel) t2).getFinishedUnix();
                Long l = finishedUnix != null ? finishedUnix : (Comparable) 0L;
                Long finishedUnix2 = ((DonateAuctionQueueModel) t).getFinishedUnix();
                return ComparisonsKt.compareValues(l, finishedUnix2 != null ? finishedUnix2 : (Comparable) 0L);
            }
        };
        List<DonateAuctionQueueModel> sortedWith2 = CollectionsKt.sortedWith(arrayList4, new Comparator() {
            @Override
            public final int compare(T t, T t2) {
                int compare = comparator.compare(t, t2);
                if (compare != 0) {
                    return compare;
                }
                int id4 = ((DonateAuctionQueueModel) t2).getId();
                if (id4 == null) {
                    id4 = 0;
                }
                Integer num = id4;
                int id5 = ((DonateAuctionQueueModel) t).getId();
                if (id5 == null) {
                    id5 = 0;
                }
                return ComparisonsKt.compareValues(num, id5);
            }
        });
        ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(sortedWith2, 10));
        for (DonateAuctionQueueModel donateAuctionQueueModel4 : sortedWith2) {
            Integer id4 = donateAuctionQueueModel4.getId();
            DonateAuctionCatalogModel donateAuctionCatalogModel2 = (DonateAuctionCatalogModel) MapsKt.getValue(map, Integer.valueOf(id4 != null ? id4.intValue() : 0));
            Long startUnix2 = donateAuctionQueueModel4.getStartUnix();
            arrayList5.add(card(donateAuctionCatalogModel2, donateAuctionQueueModel4, startUnix2 != null ? startUnix2.longValue() : 0L, false));
        }
        this.finished = arrayList5;
        if (this.pageSelected) {
            bindLotsButton();
        }
    }

    static final Comparable rebuildLots$lambda$5(DonateAuctionQueueModel it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Integer queuePos = it.getQueuePos();
        return queuePos != null ? queuePos : (Comparable) Integer.MAX_VALUE;
    }

    static final Comparable rebuildLots$lambda$6(DonateAuctionQueueModel it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Integer id = it.getId();
        return id != null ? id : (Comparable) 0;
    }

    private final DonateAuctionLotCard card(DonateAuctionCatalogModel donateAuctionCatalogModel, DonateAuctionQueueModel donateAuctionQueueModel, long j, boolean z) {
        Integer id = donateAuctionQueueModel.getId();
        int intValue = id != null ? id.intValue() : 0;
        Integer imageId = donateAuctionCatalogModel.getImageId();
        int intValue2 = imageId != null ? imageId.intValue() : 0;
        Integer model = donateAuctionCatalogModel.getModel();
        int intValue3 = model != null ? model.intValue() : 0;
        Integer itemId = donateAuctionCatalogModel.getItemId();
        DonateAuctionImage donateAuctionImage = new DonateAuctionImage(intValue2, intValue3, itemId != null ? itemId.intValue() : 0);
        String name = donateAuctionCatalogModel.getName();
        if (name == null) {
            name = "";
        }
        Integer count = donateAuctionCatalogModel.getCount();
        int intValue4 = count != null ? count.intValue() : 1;
        if (intValue4 > 1) {
            name = name + " x" + intValue4;
        }
        String str = name;
        DonateAuctionCurrency from = DonateAuctionCurrency.Companion.from(donateAuctionCatalogModel.getCurrency());
        DonateAuctionLotState from2 = DonateAuctionLotState.Companion.from(donateAuctionQueueModel.getState());
        Long startPrice = donateAuctionCatalogModel.getStartPrice();
        long longValue = startPrice != null ? startPrice.longValue() : 0L;
        Long betStep = donateAuctionCatalogModel.getBetStep();
        long longValue2 = betStep != null ? betStep.longValue() : 0L;
        Long finishedUnix = donateAuctionQueueModel.getFinishedUnix();
        long longValue3 = finishedUnix != null ? finishedUnix.longValue() : 0L;
        String winner = donateAuctionQueueModel.getWinner();
        String str2 = winner == null ? "" : winner;
        Long bet = donateAuctionQueueModel.getBet();
        long longValue4 = bet != null ? bet.longValue() : 0L;
        Integer betsCount = donateAuctionQueueModel.getBetsCount();
        return new DonateAuctionLotCard(intValue, donateAuctionImage, str, from, from2, longValue, longValue2, j, z, longValue3, str2, longValue4, betsCount != null ? betsCount.intValue() : 0, Intrinsics.areEqual((Object) donateAuctionQueueModel.getYouWinner(), (Object) true));
    }

    public final void bindLotsDialog() {
        int i;
        DonateAuctionLotsDialogBinding donateAuctionLotsDialogBinding = this.overlay.auctionLotsDialog;
        DonateAuctionLotsTabBinding tabUpcoming = donateAuctionLotsDialogBinding.tabUpcoming;
        Intrinsics.checkNotNullExpressionValue(tabUpcoming, "tabUpcoming");
        boolean z = true;
        bindTab(tabUpcoming, R.string.donate_auction_tab_upcoming, this.upcoming.size(), !this.lotsTabFinished);
        DonateAuctionLotsTabBinding tabFinished = donateAuctionLotsDialogBinding.tabFinished;
        Intrinsics.checkNotNullExpressionValue(tabFinished, "tabFinished");
        bindTab(tabFinished, R.string.donate_auction_tab_finished, this.finished.size(), this.lotsTabFinished);
        this.lotsAdapter.setServerOffsetMs(this.serverOffsetMs);
        List<DonateAuctionLotCard> list = this.lotsTabFinished ? this.finished : this.upcoming;
        boolean z2 = (this.catalog == null || this.queue == null) ? false : true;
        this.lotsAdapter.submitList(list);
        TextView lotsEmpty = donateAuctionLotsDialogBinding.lotsEmpty;
        Intrinsics.checkNotNullExpressionValue(lotsEmpty, "lotsEmpty");
        TextView textView = lotsEmpty;
        if (!list.isEmpty() || (!z2 && !this.lotsError)) {
            z = false;
        }
        textView.setVisibility(z ? 0 : 8);
        TextView textView2 = donateAuctionLotsDialogBinding.lotsEmpty;
        if (!this.lotsError || z2) {
            i = this.lotsTabFinished ? R.string.donate_auction_lots_empty_finished : R.string.donate_auction_lots_empty_upcoming;
        } else {
            i = R.string.donate_auction_lots_error;
        }
        textView2.setText(i);
        RecyclerView rvLots = donateAuctionLotsDialogBinding.rvLots;
        Intrinsics.checkNotNullExpressionValue(rvLots, "rvLots");
        rvLots.setVisibility(list.isEmpty() ? 4 : 0);
    }

    private final void bindTab(DonateAuctionLotsTabBinding donateAuctionLotsTabBinding, int i, int i2, boolean z) {
        donateAuctionLotsTabBinding.tabTitle.setText(i);
        donateAuctionLotsTabBinding.tabCount.setText(String.valueOf(i2));
        if (z) {
            CustomCardView root = donateAuctionLotsTabBinding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            CustomCardView.setBackground$default(root, BUTTON_GOLD, 0, null, 4, null);
            donateAuctionLotsTabBinding.tabCountBg.setBackground(TAB_COUNT_SELECTED);
            donateAuctionLotsTabBinding.tabCount.setTextColor(DARK_TEXT);
            return;
        }
        donateAuctionLotsTabBinding.getRoot().setBackground(0);
        donateAuctionLotsTabBinding.tabCountBg.setBackground(TAB_COUNT);
        donateAuctionLotsTabBinding.tabCount.setTextColor(-1);
    }

    private final void showToast(DonateAuctionNotice donateAuctionNotice) {
        Triple triple;
        DonateAuctionOverlayBinding donateAuctionOverlayBinding = this.overlay;
        if (this.pageSelected) {
            int i = WhenMappings.$EnumSwitchMapping$0[donateAuctionNotice.getType().ordinal()];
            if (i == 1) {
                triple = new Triple(Integer.valueOf(TOAST_GOLD), Integer.valueOf(TOAST_GOLD_BG), Integer.valueOf(R.drawable.donate_auction_ic_gavel));
            } else if (i == 2) {
                triple = new Triple(Integer.valueOf(GREEN), Integer.valueOf(TOAST_GREEN_BG), Integer.valueOf(R.drawable.donate_paypass_ic_check));
            } else if (i != 3) {
                throw new NoWhenBranchMatchedException();
            } else {
                triple = new Triple(Integer.valueOf(RED), Integer.valueOf(TOAST_RED_BG), Integer.valueOf(R.drawable.donate_dialog_close_ic));
            }
            int intValue = ((Number) triple.component1()).intValue();
            int intValue2 = ((Number) triple.component2()).intValue();
            int intValue3 = ((Number) triple.component3()).intValue();
            donateAuctionOverlayBinding.auctionToast.setBackground(intValue2);
            donateAuctionOverlayBinding.auctionToast.setBorder(intValue);
            donateAuctionOverlayBinding.auctionToastIconBg.setBackground(intValue);
            donateAuctionOverlayBinding.auctionToastIcon.setImageResource(intValue3);
            donateAuctionOverlayBinding.auctionToastIcon.setColorFilter(-1);
            donateAuctionOverlayBinding.auctionToastText.setText(donateAuctionNotice.getText());
            CustomCardView auctionToast = donateAuctionOverlayBinding.auctionToast;
            Intrinsics.checkNotNullExpressionValue(auctionToast, "auctionToast");
            auctionToast.setVisibility(0);
            this.mainHandler.removeCallbacks(this.hideToastRunnable);
            this.mainHandler.postDelayed(this.hideToastRunnable, TOAST_DURATION_MS);
        }
    }

    private final CoroutineScope newScope() {
        return CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lru/mrlargha/commonui/elements/donate/presentation/pages/DonateAuctionPage$ConfirmSnapshot;", "", "lotId", "", "seenBet", "", "amount", "<init>", "(IJJ)V", "getLotId", "()I", "getSeenBet", "()J", "getAmount", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class ConfirmSnapshot {
        private final long amount;
        private final int lotId;
        private final long seenBet;

        public static ConfirmSnapshot copy$default(ConfirmSnapshot confirmSnapshot, int i, long j, long j2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = confirmSnapshot.lotId;
            }
            if ((i2 & 2) != 0) {
                j = confirmSnapshot.seenBet;
            }
            if ((i2 & 4) != 0) {
                j2 = confirmSnapshot.amount;
            }
            return confirmSnapshot.copy(i, j, j2);
        }

        public final int component1() {
            return this.lotId;
        }

        public final long component2() {
            return this.seenBet;
        }

        public final long component3() {
            return this.amount;
        }

        public final ConfirmSnapshot copy(int i, long j, long j2) {
            return new ConfirmSnapshot(i, j, j2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof ConfirmSnapshot) {
                ConfirmSnapshot confirmSnapshot = (ConfirmSnapshot) obj;
                return this.lotId == confirmSnapshot.lotId && this.seenBet == confirmSnapshot.seenBet && this.amount == confirmSnapshot.amount;
            }
            return false;
        }

        public int hashCode() {
            return (((Integer.hashCode(this.lotId) * 31) + Long.hashCode(this.seenBet)) * 31) + Long.hashCode(this.amount);
        }

        public String toString() {
            int i = this.lotId;
            long j = this.seenBet;
            return "ConfirmSnapshot(lotId=" + i + ", seenBet=" + j + ", amount=" + this.amount + ")";
        }

        public ConfirmSnapshot(int i, long j, long j2) {
            this.lotId = i;
            this.seenBet = j;
            this.amount = j2;
        }

        public final long getAmount() {
            return this.amount;
        }

        public final int getLotId() {
            return this.lotId;
        }

        public final long getSeenBet() {
            return this.seenBet;
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b1\n\u0002\u0010\u0015\n\u0002\b\u0005\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0012X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0012X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0012X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0012X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0012X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0012X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u001e\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010!\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010 R\u0011\u0010#\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b$\u0010 R\u0011\u0010%\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b&\u0010 R\u0011\u0010'\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b(\u0010 R\u0011\u0010)\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b*\u0010 R\u0011\u0010+\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b,\u0010 R\u0011\u0010-\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b.\u0010 R\u0011\u0010/\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b0\u0010 R\u0011\u00101\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b2\u0010 R\u0011\u00103\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b4\u0010 R\u0011\u00105\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b6\u0010 R\u0011\u00107\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b8\u0010 R\u0011\u00109\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b:\u0010 R\u0011\u0010;\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b<\u0010 R\u0011\u0010=\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b>\u0010 R\u0011\u0010?\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b@\u0010 R\u0011\u0010A\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\bB\u0010 R\u0011\u0010C\u001a\u00020D¢\u0006\b\n\u0000\u001a\u0004\bE\u0010FR\u0011\u0010G\u001a\u00020D¢\u0006\b\n\u0000\u001a\u0004\bH\u0010F¨\u0006I"}, d2 = {"Lru/mrlargha/commonui/elements/donate/presentation/pages/DonateAuctionPage$Companion;", "", "<init>", "()V", "TAG", "", "TICK_INTERVAL_MS", "", "TOAST_DURATION_MS", "LOTS_COLUMNS", "", "LOTS_REFRESH_MS", "BREAK_SECONDS", "DAY_MS", "LAST_MINUTES_MS", "MAX_BOARD_BIDS", "MAX_BET_DIGITS", "DISABLED_ALPHA", "", "FINISHED_IMAGE_ALPHA", "NOT_SOLD_IMAGE_ALPHA", "BID_RESPONSE_TIMEOUT_MS", "LIVE_PULSE_ALPHA", "LIVE_PULSE_SCALE", "LIVE_PULSE_HALF_PERIOD_MS", "TIMER_PULSE_ALPHA", "TIMER_PULSE_SCALE", "TIMER_PULSE_HALF_PERIOD_MS", "LEADER_CARD_FLASH_SCALE", "NO_LEADER_KEY", "GOLD", "getGOLD", "()I", "GREEN", "getGREEN", "RED", "getRED", "MUTED_TEXT", "getMUTED_TEXT", "DARK_TEXT", "getDARK_TEXT", "CARD_BORDER", "getCARD_BORDER", "WINNER_BORDER", "getWINNER_BORDER", "WINNER_BORDER_SOFT", "getWINNER_BORDER_SOFT", "BLOCK_BORDER", "getBLOCK_BORDER", "BLOCK_BACKGROUND", "getBLOCK_BACKGROUND", "INPUT_BORDER", "getINPUT_BORDER", "BUTTON_DISABLED", "getBUTTON_DISABLED", "TAB_COUNT", "getTAB_COUNT", "TAB_COUNT_SELECTED", "getTAB_COUNT_SELECTED", "TOAST_GOLD", "getTOAST_GOLD", "TOAST_GOLD_BG", "getTOAST_GOLD_BG", "TOAST_GREEN_BG", "getTOAST_GREEN_BG", "TOAST_RED_BG", "getTOAST_RED_BG", "BUTTON_GOLD", "", "getBUTTON_GOLD", "()[I", "LAST_MINUTES_BACKGROUND", "getLAST_MINUTES_BACKGROUND", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int getGOLD() {
            return DonateAuctionPage.GOLD;
        }

        public final int getGREEN() {
            return DonateAuctionPage.GREEN;
        }

        public final int getRED() {
            return DonateAuctionPage.RED;
        }

        public final int getMUTED_TEXT() {
            return DonateAuctionPage.MUTED_TEXT;
        }

        public final int getDARK_TEXT() {
            return DonateAuctionPage.DARK_TEXT;
        }

        public final int getCARD_BORDER() {
            return DonateAuctionPage.CARD_BORDER;
        }

        public final int getWINNER_BORDER() {
            return DonateAuctionPage.WINNER_BORDER;
        }

        public final int getWINNER_BORDER_SOFT() {
            return DonateAuctionPage.WINNER_BORDER_SOFT;
        }

        public final int getBLOCK_BORDER() {
            return DonateAuctionPage.BLOCK_BORDER;
        }

        public final int getBLOCK_BACKGROUND() {
            return DonateAuctionPage.BLOCK_BACKGROUND;
        }

        public final int getINPUT_BORDER() {
            return DonateAuctionPage.INPUT_BORDER;
        }

        public final int getBUTTON_DISABLED() {
            return DonateAuctionPage.BUTTON_DISABLED;
        }

        public final int getTAB_COUNT() {
            return DonateAuctionPage.TAB_COUNT;
        }

        public final int getTAB_COUNT_SELECTED() {
            return DonateAuctionPage.TAB_COUNT_SELECTED;
        }

        public final int getTOAST_GOLD() {
            return DonateAuctionPage.TOAST_GOLD;
        }

        public final int getTOAST_GOLD_BG() {
            return DonateAuctionPage.TOAST_GOLD_BG;
        }

        public final int getTOAST_GREEN_BG() {
            return DonateAuctionPage.TOAST_GREEN_BG;
        }

        public final int getTOAST_RED_BG() {
            return DonateAuctionPage.TOAST_RED_BG;
        }

        public final int[] getBUTTON_GOLD() {
            return DonateAuctionPage.BUTTON_GOLD;
        }

        public final int[] getLAST_MINUTES_BACKGROUND() {
            return DonateAuctionPage.LAST_MINUTES_BACKGROUND;
        }
    }
}

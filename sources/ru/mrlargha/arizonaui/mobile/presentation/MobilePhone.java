package ru.mrlargha.arizonaui.mobile.presentation;

import android.app.Activity;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.os.CountDownTimer;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.content.ContextCompat;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.adjust.sdk.Constants;
import com.arizonagames.feature.arizona.newyearmail.ui.MailCardAdapter;
import com.google.firebase.messaging.Constants;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.json.JSONArray;
import org.json.JSONObject;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import ru.mrlargha.commonui.core.IBackendNotifier;
import ru.mrlargha.commonui.core.SAMPUIElement;
import ru.mrlargha.commonui.core.UIElementAbstractSpawner;
import ru.mrlargha.commonui.core.UIElementID;
import ru.mrlargha.commonui.utils.ConverterKt;
import ru.mrlargha.commonui.utils.MapperKt;
import ru.mrlargha.commonui.utils.ui.ArizonaRetrofit;
import ru.mrlargha.feature.mobile.R;
import ru.mrlargha.feature.mobile.databinding.MobilePhoneBinding;
import ru.mrlargha.feature.mobile.domain.enums.MobilePhonePage;
import ru.mrlargha.feature.mobile.domain.enums.MobilePhoneScreenIds;
import ru.mrlargha.feature.mobile.domain.enums.UberPriority;
import ru.mrlargha.feature.mobile.domain.obj.CallStatus;
import ru.mrlargha.feature.mobile.domain.obj.CatchAppInfo;
import ru.mrlargha.feature.mobile.domain.obj.DriverInfo;
import ru.mrlargha.feature.mobile.domain.obj.MobilePhoneAvailableCar;
import ru.mrlargha.feature.mobile.domain.obj.MobilePhoneDriverOrder;
import ru.mrlargha.feature.mobile.domain.obj.MobilePhoneDriverWorkInfo;
import ru.mrlargha.feature.mobile.domain.obj.MobilePhoneRentInfo;
import ru.mrlargha.feature.mobile.domain.obj.UserNumber;
import ru.mrlargha.feature.mobile.presentation.HistoryManager;
import ru.mrlargha.feature.mobile.presentation.MobileController;
import ru.mrlargha.feature.mobile.presentation.MobilePage;
import ru.mrlargha.feature.mobile.presentation.MobilePhoneGetSubIds;
import ru.mrlargha.feature.mobile.presentation.page.call.CallReceive;
import ru.mrlargha.feature.mobile.presentation.page.call.CallTalk;
import ru.mrlargha.feature.mobile.presentation.page.carsharing.CarSharingCars;
import ru.mrlargha.feature.mobile.presentation.page.carsharing.CarSharingMain;
import ru.mrlargha.feature.mobile.presentation.page.carsharing.CarSharingRented;
import ru.mrlargha.feature.mobile.presentation.page.catch_app.CatchApp;
import ru.mrlargha.feature.mobile.presentation.page.driver.DriverOrder;
import ru.mrlargha.feature.mobile.presentation.page.driver.DriverOrders;
import ru.mrlargha.feature.mobile.presentation.page.messenger.Messenger;
import ru.mrlargha.feature.mobile.presentation.page.messenger.MessengerChat;
import ru.mrlargha.feature.mobile.presentation.page.messenger.api.MessengerRetrofitClient;
import ru.mrlargha.feature.mobile.presentation.page.messenger.api.obj.ContactApiResponse;
import ru.mrlargha.feature.mobile.presentation.page.messenger.api.obj.ContactModel;
import ru.mrlargha.feature.mobile.presentation.page.rent.ArizonaRentAddPage;
import ru.mrlargha.feature.mobile.presentation.page.rent.ArizonaRentPage;
import ru.mrlargha.feature.mobile.presentation.page.rent_accessory.RentAccessoryPage;
import ru.mrlargha.feature.mobile.presentation.page.spotify.SpotifyPage;
import ru.mrlargha.feature.mobile.presentation.page.spotify.SpotifyPlaybackSnapshot;
import ru.mrlargha.feature.mobile.presentation.page.spotify.SpotifyRadioStation;
import ru.mrlargha.feature.mobile.presentation.page.spotify.api.SpotifyApi;
import ru.mrlargha.feature.mobile.presentation.page.spotify.api.obj.SpotifyCatalog;
import ru.mrlargha.feature.mobile.presentation.page.spotify.api.obj.SpotifyCategory;
import ru.mrlargha.feature.mobile.presentation.page.uber.UberOrder;
@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b)\u0018\u0000 ¤\u00012\u00020\u00012\u00020\u0002:\u0004£\u0001¤\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0016J\b\u0010:\u001a\u00020&H\u0002J\b\u0010;\u001a\u00020&H\u0002J\b\u0010<\u001a\u00020&H\u0002J\u0010\u0010=\u001a\u00020&2\u0006\u0010>\u001a\u00020\u001eH\u0002J\u0010\u0010?\u001a\u00020&2\u0006\u0010@\u001a\u00020\u001eH\u0002J\u0010\u0010A\u001a\u00020&2\u0006\u0010B\u001a\u00020\u001eH\u0002J\u0006\u0010C\u001a\u00020\u001eJ\u0006\u0010D\u001a\u00020\u001eJ\u0010\u0010E\u001a\u00020&2\u0006\u0010F\u001a\u00020\u001eH\u0002J\u0010\u0010G\u001a\u00020&2\u0006\u0010H\u001a\u00020\u001eH\u0002J\u0010\u0010I\u001a\u00020&2\u0006\u0010J\u001a\u00020\u001eH\u0002J\u0010\u0010K\u001a\u00020&2\u0006\u0010L\u001a\u00020\u001eH\u0002J\u0010\u0010M\u001a\u00020&2\u0006\u0010N\u001a\u00020\u001eH\u0002J\b\u0010O\u001a\u00020&H\u0002J\u0010\u0010P\u001a\u00020&2\u0006\u0010L\u001a\u00020\u001eH\u0002J\u0010\u0010Q\u001a\u00020&2\u0006\u0010R\u001a\u00020\u001eH\u0002J\b\u0010S\u001a\u00020&H\u0002J\b\u0010T\u001a\u00020&H\u0002J\u0006\u0010V\u001a\u00020WJ\u0006\u0010X\u001a\u00020\u0004J\u0006\u0010Y\u001a\u000202J\u0006\u0010Z\u001a\u000204J\u000e\u0010a\u001a\u00020&2\u0006\u0010b\u001a\u00020^J\u0016\u0010c\u001a\u0012\u0012\u0004\u0012\u00020^0]j\b\u0012\u0004\u0012\u00020^`_J\u000e\u0010g\u001a\u00020&2\u0006\u0010h\u001a\u00020\u001eJ\u000e\u0010i\u001a\u00020&2\u0006\u0010U\u001a\u00020\u0006J\u000e\u0010j\u001a\u00020&2\u0006\u0010k\u001a\u00020\u0006J\u000e\u0010l\u001a\u00020&2\u0006\u0010m\u001a\u00020\u0006J\u0006\u0010n\u001a\u00020\u0006J\u000e\u0010o\u001a\u00020&2\u0006\u0010p\u001a\u00020\u001eJ\u0010\u0010q\u001a\u00020&2\u0006\u0010r\u001a\u00020\u001eH\u0002J\u0010\u0010s\u001a\u00020&2\u0006\u00106\u001a\u00020\u001eH\u0002J\u0010\u0010t\u001a\u00020&2\u0006\u0010u\u001a\u00020\u001eH\u0002J\u0010\u0010v\u001a\u00020&2\u0006\u0010u\u001a\u00020\u001eH\u0002J\b\u0010w\u001a\u00020&H\u0002J\u0010\u0010x\u001a\u00020&2\u0006\u0010u\u001a\u00020\u001eH\u0002J\b\u0010y\u001a\u00020&H\u0002J\u000e\u0010z\u001a\u00020&2\u0006\u0010{\u001a\u00020|J\b\u0010}\u001a\u00020&H\u0002J\u0006\u0010~\u001a\u00020&J\u0006\u0010\u007f\u001a\u00020(J\u0011\u0010\u0080\u0001\u001a\u00020&2\u0006\u0010u\u001a\u00020\u001eH\u0002J\u0011\u0010\u0081\u0001\u001a\u00020\u001e2\u0006\u0010k\u001a\u00020\u0006H\u0002J\u0007\u0010\u0082\u0001\u001a\u00020&J\u001a\u0010\u0083\u0001\u001a\u00020&2\u0006\u0010u\u001a\u00020\u001e2\u0007\u0010\u0084\u0001\u001a\u00020\u0006H\u0016J\u0011\u0010\u0085\u0001\u001a\u00020&2\u0006\u0010u\u001a\u00020\u001eH\u0002J\u0011\u0010\u0086\u0001\u001a\u00020&2\u0006\u0010u\u001a\u00020\u001eH\u0002J\u0011\u0010\u0087\u0001\u001a\u00020&2\u0006\u0010u\u001a\u00020\u001eH\u0002J\u0011\u0010\u0088\u0001\u001a\u00020&2\u0006\u0010u\u001a\u00020\u001eH\u0002J\u0011\u0010\u0089\u0001\u001a\u00020&2\u0006\u0010u\u001a\u00020\u001eH\u0002J\u0011\u0010\u008a\u0001\u001a\u00020&2\u0006\u0010u\u001a\u00020\u001eH\u0002J\u0011\u0010\u008b\u0001\u001a\u00020&2\u0006\u0010u\u001a\u00020\u001eH\u0002J\u0011\u0010\u008c\u0001\u001a\u00020&2\u0006\u0010u\u001a\u00020\u001eH\u0002J\u001a\u0010\u008d\u0001\u001a\u00020&2\u0007\u0010\u0084\u0001\u001a\u00020\u00062\u0006\u0010u\u001a\u00020\u001eH\u0002J\u0011\u0010\u008e\u0001\u001a\u00020&2\u0006\u0010u\u001a\u00020\u001eH\u0002J\u0011\u0010\u008f\u0001\u001a\u00020&2\u0006\u0010u\u001a\u00020\u001eH\u0002J\u0011\u0010\u0090\u0001\u001a\u00020&2\u0006\u0010u\u001a\u00020\u001eH\u0002J\u0011\u0010\u0091\u0001\u001a\u00020&2\u0006\u0010u\u001a\u00020\u001eH\u0002J\u0011\u0010\u0092\u0001\u001a\u00020&2\u0006\u0010u\u001a\u00020\u001eH\u0002J\u0011\u0010\u0093\u0001\u001a\u00020&2\u0006\u0010u\u001a\u00020\u001eH\u0002J\u0011\u0010\u0094\u0001\u001a\u00020&2\u0006\u0010u\u001a\u00020\u001eH\u0002J\u0011\u0010\u0095\u0001\u001a\u00020&2\u0006\u0010u\u001a\u00020\u001eH\u0002J\u0011\u0010\u0096\u0001\u001a\u00020&2\u0006\u0010u\u001a\u00020\u001eH\u0002J\u0011\u0010\u0097\u0001\u001a\u00020&2\u0006\u0010u\u001a\u00020\u001eH\u0002J\u0011\u0010\u0098\u0001\u001a\u00020&2\u0006\u0010u\u001a\u00020\u001eH\u0002J\u0011\u0010\u0099\u0001\u001a\u00020&2\u0006\u0010u\u001a\u00020\u001eH\u0002J\u0011\u0010\u009a\u0001\u001a\u00020&2\u0006\u0010u\u001a\u00020\u001eH\u0002J\u0011\u0010\u009b\u0001\u001a\u00020&2\u0006\u0010u\u001a\u00020\u001eH\u0002J\u0011\u0010\u009c\u0001\u001a\u00020&2\u0006\u0010u\u001a\u00020\u001eH\u0002J\u0012\u0010\u009d\u0001\u001a\u00020&2\u0007\u0010\u009e\u0001\u001a\u00020\u0006H\u0002J\u0012\u0010\u009f\u0001\u001a\u00020&2\u0007\u0010 \u0001\u001a\u00020\u0006H\u0002J\t\u0010¡\u0001\u001a\u00020&H\u0016J\t\u0010¢\u0001\u001a\u00020&H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\u001c\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001e0\u001d0\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u001f\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b!\u0010\"R\u000e\u0010)\u001a\u00020(X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020+X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020-X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u000202X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u00103\u001a\n \u000b*\u0004\u0018\u00010404X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00105\u001a\b\u0012\u0004\u0012\u00020\u00060\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u00106\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0004\n\u0002\u00107R\u000e\u00108\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010U\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0004\n\u0002\u00107R\u000e\u0010[\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\\\u001a\u0012\u0012\u0004\u0012\u00020^0]j\b\u0012\u0004\u0012\u00020^`_X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010`\u001a\u0004\u0018\u00010^X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010d\u001a\b\u0012\u0004\u0012\u00020\u00060\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010e\u001a\u001a\u0012\u0004\u0012\u00020\u001e\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u001d0fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006¥\u0001"}, d2 = {"Lru/mrlargha/arizonaui/mobile/presentation/MobilePhone;", "Lru/mrlargha/feature/mobile/presentation/MobileController;", "Lru/mrlargha/commonui/core/SAMPUIElement;", "activity", "Landroid/app/Activity;", "backendId", "", "<init>", "(Landroid/app/Activity;I)V", "animationOpen", "Landroid/view/animation/Animation;", "kotlin.jvm.PlatformType", "animationClose", "scope", "Lkotlinx/coroutines/CoroutineScope;", "job", "Lkotlinx/coroutines/Job;", "openReadyApp", "Lru/mrlargha/feature/mobile/domain/enums/MobilePhonePage;", "spotifyPlaybackSnapshot", "Lru/mrlargha/feature/mobile/presentation/page/spotify/SpotifyPlaybackSnapshot;", "spotifySnapshotReceivedAt", "", "spotifyInitJob", "spotifyFavorites", "", "spotifyRadioStations", "Lru/mrlargha/feature/mobile/presentation/page/spotify/SpotifyRadioStation;", "spotifyCategories", "Lkotlin/Pair;", "", "spotifyApi", "Lru/mrlargha/feature/mobile/presentation/page/spotify/api/SpotifyApi;", "getSpotifyApi", "()Lru/mrlargha/feature/mobile/presentation/page/spotify/api/SpotifyApi;", "spotifyApi$delegate", "Lkotlin/Lazy;", "setVisibility", "", "visible", "", "phoneIsOpen", "sendFrontedMessage", "Lru/mrlargha/commonui/core/IBackendNotifier;", MailCardAdapter.PAYLOAD_TIMER, "Landroid/os/CountDownTimer;", "phoneModel", "mobilePhone", "Landroidx/constraintlayout/widget/ConstraintLayout;", "mobilePhoneBinding", "Lru/mrlargha/feature/mobile/databinding/MobilePhoneBinding;", "sharedPreferencesMessengerToken", "Landroid/content/SharedPreferences;", "pageBg", "callStatus", "Ljava/lang/Integer;", "callCompanionName", "callCompanionNumber", "renderTaxiSearch", "closeOrder", "sendOrderStatus", "sendPriority", "priority", "sendDriverInfo", "driverInfo", "sendTaxiStatus", "status", "getCompanionName", "getCompanionNumber", "setCompanionName", "name", "setCompanionNumber", "number", "setWorkingButton", "workingButton", "setWorkingInfo", "workInfo", "addWorkingList", "workList", "clearTaxiOrders", "renderDriverOrder", "setGreenButtonText", "text", "clearDriverOrders", "closeDriverMenu", "backgroundId", "getBackground", "Landroid/graphics/drawable/Drawable;", "getContext", "getBinding", "getSharedPreferencesFun", "arizonaMobilBalance", "availableCars", "Ljava/util/ArrayList;", "Lru/mrlargha/feature/mobile/domain/obj/MobilePhoneAvailableCar;", "Lkotlin/collections/ArrayList;", "currentCar", "setAvailableCar", "car", "getAvailableCars", "cases", "phoneCaseSize", "", "setServerName", "serverName", "setScreenBackgroundId", "setCaseId", "caseId", "setArizonaMobilBalance", "balance", "getArizonaMobilBalance", "setRentedInfo", "rentInfo", "addAvailableCars", "cars", "setCallStatus", "setSpotifyPlaybackState", "data", "initFavorite", "openSpotify", "setSpotifyRadioStations", "loadSpotifyCategories", "initSpotifyPage", "page", "Lru/mrlargha/feature/mobile/presentation/page/spotify/SpotifyPage;", "requestSpotifySnapshot", "cancelSpotifySnapshotRequest", "isIphoneCase", "setCatchAppInfo", "phoneCaseIdentifier", "closePhone", "onBackendMessageHandled", "subId", "rentAccessoryUpdate", "rentAccessorySetPage", "rentAccessorySetFilter", "rentAccessorySetWarehouseCount", "rentAccessorySetLimits", "rentAccessoryGetUserPosition", "rentAccessoryGetSelectItem", "rentSetLimits", "initArizonaRentRealEstate", "rentUpdate", "openMessengerChat", "updateDialog", "newMessage", "callContactStatus", "removeMessageStatus", "notifyContactStatus", "clearMessagesStatus", "pinContactStatus", "blockContactStatus", "addContactStatus", "removeContactStatus", "sendMessageSuccess", "setMessengerToken", "contactSettingsUpdate", "showScreenByID", TtmlNode.ATTR_ID, "sendRequest", "position", "renderPage", "removePage", "Spawner", "Companion", "mobile"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class MobilePhone extends SAMPUIElement implements MobileController {
    public static final Companion Companion = new Companion(null);
    private static final int SPOTIFY_INIT_MAX_ATTEMPTS = 3;
    private static final long SPOTIFY_INIT_RETRY_MS = 1500;
    private static final String SPOTIFY_TAG = "AZPotify";
    private final Activity activity;
    private final Animation animationClose;
    private final Animation animationOpen;
    private int arizonaMobilBalance;
    private final ArrayList<MobilePhoneAvailableCar> availableCars;
    private Integer backgroundId;
    private String callCompanionName;
    private String callCompanionNumber;
    private Integer callStatus;
    private final List<Integer> cases;
    private MobilePhoneAvailableCar currentCar;
    private Job job;
    private final ConstraintLayout mobilePhone;
    private final MobilePhoneBinding mobilePhoneBinding;
    private MobilePhonePage openReadyApp;
    private final List<Integer> pageBg;
    private final Map<String, Pair<Integer, Integer>> phoneCaseSize;
    private boolean phoneIsOpen;
    private String phoneModel;
    private final CoroutineScope scope;
    private final IBackendNotifier sendFrontedMessage;
    private final SharedPreferences sharedPreferencesMessengerToken;
    private final Lazy spotifyApi$delegate;
    private List<Pair<String, String>> spotifyCategories;
    private List<Integer> spotifyFavorites;
    private Job spotifyInitJob;
    private SpotifyPlaybackSnapshot spotifyPlaybackSnapshot;
    private List<SpotifyRadioStation> spotifyRadioStations;
    private long spotifySnapshotReceivedAt;
    private CountDownTimer timer;

    static final void _init_$lambda$2(View view) {
    }

    static final void _init_$lambda$3(View view) {
    }

    @Override
    public void renderPage() {
    }

    public MobilePhone(Activity activity, int i) {
        super(activity, i);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
        this.animationOpen = AnimationUtils.loadAnimation(activity, R.anim.slide_up_vertical_main);
        this.animationClose = AnimationUtils.loadAnimation(activity, R.anim.slide_down_vertical_main);
        this.scope = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain());
        this.spotifyFavorites = CollectionsKt.emptyList();
        this.spotifyRadioStations = CollectionsKt.emptyList();
        this.spotifyCategories = CollectionsKt.emptyList();
        this.spotifyApi$delegate = LazyKt.lazy(new Function0() {
            @Override
            public final Object invoke() {
                return MobilePhone.spotifyApi_delegate$lambda$0(MobilePhone.this);
            }
        });
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type ru.mrlargha.commonui.core.IBackendNotifier");
        this.sendFrontedMessage = (IBackendNotifier) activity;
        this.phoneModel = "";
        View inflate = activity.getLayoutInflater().inflate(R.layout.mobile_phone, (ViewGroup) null);
        Intrinsics.checkNotNull(inflate, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        ConstraintLayout constraintLayout = (ConstraintLayout) inflate;
        this.mobilePhone = constraintLayout;
        MobilePhoneBinding bind = MobilePhoneBinding.bind(constraintLayout);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.mobilePhoneBinding = bind;
        this.sharedPreferencesMessengerToken = activity.getSharedPreferences(Messenger.MESSENGER_PREFS, 0);
        this.pageBg = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.drawable.phone_bg_1), Integer.valueOf(R.drawable.phone_bg_2), Integer.valueOf(R.drawable.phone_bg_3), Integer.valueOf(R.drawable.phone_bg_4), Integer.valueOf(R.drawable.phone_bg_5), Integer.valueOf(R.drawable.phone_bg_6), Integer.valueOf(R.drawable.phone_bg_7), Integer.valueOf(R.drawable.phone_bg_8), Integer.valueOf(R.drawable.phone_bg_9), Integer.valueOf(R.drawable.phone_bg_11), Integer.valueOf(R.drawable.phone_bg_11), Integer.valueOf(R.drawable.phone_bg_12), Integer.valueOf(R.drawable.phone_bg_13), Integer.valueOf(R.drawable.phone_bg_14), Integer.valueOf(R.drawable.phone_bg_15), Integer.valueOf(R.drawable.phone_bg_16), Integer.valueOf(R.drawable.phone_bg_17), Integer.valueOf(R.drawable.phone_bg_18), Integer.valueOf(R.drawable.phone_bg_19), Integer.valueOf(R.drawable.phone_bg_20), Integer.valueOf(R.drawable.phone_bg_21), Integer.valueOf(R.drawable.phone_bg_22), Integer.valueOf(R.drawable.phone_bg_23), Integer.valueOf(R.drawable.phone_bg_24), Integer.valueOf(R.drawable.phone_bg_25), Integer.valueOf(R.drawable.phone_bg_26), Integer.valueOf(R.drawable.phone_bg_27), Integer.valueOf(R.drawable.phone_bg_28), Integer.valueOf(R.drawable.phone_bg_29), Integer.valueOf(R.drawable.phone_bg_30), Integer.valueOf(R.drawable.phone_bg_31), Integer.valueOf(R.drawable.phone_bg_32), Integer.valueOf(R.drawable.phone_bg_33), Integer.valueOf(R.drawable.phone_bg_34), Integer.valueOf(R.drawable.phone_bg_35), Integer.valueOf(R.drawable.phone_bg_36), Integer.valueOf(R.drawable.phone_bg_37), Integer.valueOf(R.drawable.phone_bg_38), Integer.valueOf(R.drawable.phone_bg_39), Integer.valueOf(R.drawable.phone_bg_40)});
        this.callCompanionName = "";
        this.callCompanionNumber = "";
        this.availableCars = new ArrayList<>();
        this.cases = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.drawable.border_a_2), Integer.valueOf(R.drawable.border_a_1), Integer.valueOf(R.drawable.border_a_7), Integer.valueOf(R.drawable.border_a_3), Integer.valueOf(R.drawable.border_a_9), Integer.valueOf(R.drawable.border_a_4), Integer.valueOf(R.drawable.border_a_5), Integer.valueOf(R.drawable.border_a_6), Integer.valueOf(R.drawable.border_a_7), Integer.valueOf(R.drawable.border_a_8), Integer.valueOf(R.drawable.border_a_9), Integer.valueOf(R.drawable.border_b_1), Integer.valueOf(R.drawable.border_b_2), Integer.valueOf(R.drawable.border_b_3), Integer.valueOf(R.drawable.border_b_4), Integer.valueOf(R.drawable.border_b_5), Integer.valueOf(R.drawable.border_b_6), Integer.valueOf(R.drawable.border_b_7), Integer.valueOf(R.drawable.border_b_8), Integer.valueOf(R.drawable.border_b_9), Integer.valueOf(R.drawable.border_b_10), Integer.valueOf(R.drawable.border_b_5), Integer.valueOf(R.drawable.border_c_1), Integer.valueOf(R.drawable.border_c_2), Integer.valueOf(R.drawable.border_c_3), Integer.valueOf(R.drawable.border_c_4), Integer.valueOf(R.drawable.border_c_5), Integer.valueOf(R.drawable.border_c_6), Integer.valueOf(R.drawable.border_c_7), Integer.valueOf(R.drawable.border_c_8), Integer.valueOf(R.drawable.border_c_9), Integer.valueOf(R.drawable.border_c_9), Integer.valueOf(R.drawable.border_c_5), Integer.valueOf(R.drawable.border_d_1), Integer.valueOf(R.drawable.border_d_2), Integer.valueOf(R.drawable.border_d_3), Integer.valueOf(R.drawable.border_d_4), Integer.valueOf(R.drawable.border_d_5), Integer.valueOf(R.drawable.border_d_6), Integer.valueOf(R.drawable.border_d_7), Integer.valueOf(R.drawable.border_d_8), Integer.valueOf(R.drawable.border_d_9), Integer.valueOf(R.drawable.border_d_9), Integer.valueOf(R.drawable.border_d_5), Integer.valueOf(R.drawable.border_e_1), Integer.valueOf(R.drawable.border_e_2), Integer.valueOf(R.drawable.border_e_3), Integer.valueOf(R.drawable.border_e_4), Integer.valueOf(R.drawable.border_e_5), Integer.valueOf(R.drawable.border_e_6), Integer.valueOf(R.drawable.border_e_7), Integer.valueOf(R.drawable.border_e_8), Integer.valueOf(R.drawable.border_e_9), Integer.valueOf(R.drawable.border_e_9), Integer.valueOf(R.drawable.border_e_5)});
        this.phoneCaseSize = MapsKt.mapOf(TuplesKt.to(Constants.REFERRER_API_XIAOMI, new Pair(174, 300)), TuplesKt.to("huawei", new Pair(174, 300)), TuplesKt.to(Constants.REFERRER_API_GOOGLE, new Pair(174, 300)), TuplesKt.to(Constants.REFERRER_API_SAMSUNG, new Pair(174, 300)), TuplesKt.to("iphone", new Pair(174, 300)));
        SAMPUIElement.addViewToConstraintLayout$default(this, constraintLayout, -1, -1, false, 8, null);
        setVisibility(false);
        HistoryManager.Companion.putPage(MobilePhonePage.MOBILE_PHONE_PAGE.getId(), this);
        HistoryManager.Companion.getOrCreatePage(MobilePhonePage.MAIN_PAGE.getId());
        bind.phoneTopBarTime.setText(new SimpleDateFormat("HH:mm", Locale.getDefault()).format(new Date()));
        CountDownTimer start = new CountDownTimer(86400000L, 60000L) {
            @Override
            public void onTick(long j) {
                this.mobilePhoneBinding.phoneTopBarTime.setText(new SimpleDateFormat("HH:mm", Locale.getDefault()).format(new Date()));
            }

            @Override
            public void onFinish() {
                cancel();
            }
        }.start();
        Intrinsics.checkNotNullExpressionValue(start, "start(...)");
        this.timer = start;
        bind.mpActionBackButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                MobilePhone._init_$lambda$0(view);
            }
        });
        bind.mpActionCloseButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                MobilePhone._init_$lambda$1(MobilePhone.this, view);
            }
        });
        bind.phoneCaseContainer.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                MobilePhone._init_$lambda$2(view);
            }
        });
        bind.phoneBackground.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                MobilePhone._init_$lambda$3(view);
            }
        });
    }

    private final SpotifyApi getSpotifyApi() {
        return (SpotifyApi) this.spotifyApi$delegate.getValue();
    }

    static final SpotifyApi spotifyApi_delegate$lambda$0(MobilePhone mobilePhone) {
        return (SpotifyApi) ArizonaRetrofit.create$default(new ArizonaRetrofit(mobilePhone.activity, UIElementID.ARIZONA_MOBILE_PHONE.getId()), SpotifyApi.class, false, null, null, 14, null);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized void setVisibility(boolean r11) {
        /*
            r10 = this;
            monitor-enter(r10)
            r0 = 1
            if (r11 == 0) goto Ld
            boolean r1 = r10.phoneIsOpen     // Catch: java.lang.Throwable -> La
            if (r1 != 0) goto Ld
            r1 = r0
            goto Le
        La:
            r0 = move-exception
            r11 = r0
            goto L44
        Ld:
            r1 = 0
        Le:
            r10.phoneIsOpen = r11     // Catch: java.lang.Throwable -> La
            kotlinx.coroutines.Job r2 = r10.job     // Catch: java.lang.Throwable -> La
            r3 = 0
            if (r2 == 0) goto L18
            kotlinx.coroutines.Job.DefaultImpls.cancel$default(r2, r3, r0, r3)     // Catch: java.lang.Throwable -> La
        L18:
            r10.job = r3     // Catch: java.lang.Throwable -> La
            boolean r0 = r10.phoneIsOpen     // Catch: java.lang.Throwable -> La
            if (r0 != 0) goto L33
            kotlinx.coroutines.CoroutineScope r4 = r10.scope     // Catch: java.lang.Throwable -> La
            ru.mrlargha.arizonaui.mobile.presentation.MobilePhone$setVisibility$1 r0 = new ru.mrlargha.arizonaui.mobile.presentation.MobilePhone$setVisibility$1     // Catch: java.lang.Throwable -> La
            r0.<init>(r10, r11, r3)     // Catch: java.lang.Throwable -> La
            r7 = r0
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7     // Catch: java.lang.Throwable -> La
            r8 = 3
            r9 = 0
            r5 = 0
            r6 = 0
            kotlinx.coroutines.Job r11 = kotlinx.coroutines.BuildersKt.launch$default(r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> La
            r10.job = r11     // Catch: java.lang.Throwable -> La
            goto L42
        L33:
            super.setVisibility(r11)     // Catch: java.lang.Throwable -> La
            androidx.constraintlayout.widget.ConstraintLayout r11 = r10.mobilePhone     // Catch: java.lang.Throwable -> La
            android.view.animation.Animation r0 = r10.animationOpen     // Catch: java.lang.Throwable -> La
            r11.startAnimation(r0)     // Catch: java.lang.Throwable -> La
            if (r1 == 0) goto L42
            r10.loadSpotifyCategories()     // Catch: java.lang.Throwable -> La
        L42:
            monitor-exit(r10)
            return
        L44:
            monitor-exit(r10)     // Catch: java.lang.Throwable -> La
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.arizonaui.mobile.presentation.MobilePhone.setVisibility(boolean):void");
    }

    private final void renderTaxiSearch() {
        MobileController pageIfExist = HistoryManager.Companion.getPageIfExist(MobilePhonePage.UBER_CHOSE_TAXI.getId());
        if (pageIfExist != null) {
            pageIfExist.removePage();
        }
        HistoryManager.Companion.getOrCreatePage(MobilePhonePage.UBER_ORDER.getId());
    }

    private final void closeOrder() {
        if (this.phoneIsOpen) {
            MobileController pageIfExist = HistoryManager.Companion.getPageIfExist(MobilePhonePage.UBER_PREVIEW.getId());
            if (pageIfExist != null) {
                pageIfExist.removePage();
            }
            MobileController pageIfExist2 = HistoryManager.Companion.getPageIfExist(MobilePhonePage.UBER_ORDER.getId());
            if (pageIfExist2 != null) {
                pageIfExist2.removePage();
            }
            MobileController pageIfExist3 = HistoryManager.Companion.getPageIfExist(MobilePhonePage.UBER_CHOSE_TAXI.getId());
            if (pageIfExist3 != null) {
                pageIfExist3.removePage();
            }
            HistoryManager.Companion.getOrCreatePage(MobilePhonePage.MAIN_PAGE.getId());
        }
    }

    private final void sendOrderStatus() {
        if (this.phoneIsOpen) {
            Integer history = HistoryManager.Companion.getHistory();
            if (history != null) {
                MobileController pageIfExist = HistoryManager.Companion.getPageIfExist(history.intValue());
                if (pageIfExist != null) {
                    pageIfExist.removePage();
                }
            }
            Integer history2 = HistoryManager.Companion.getHistory();
            if (history2 != null) {
                HistoryManager.Companion.clearHistoryByKey(history2.intValue());
            }
            MobileController pageIfExist2 = HistoryManager.Companion.getPageIfExist(MobilePhonePage.UBER_PREVIEW.getId());
            if (pageIfExist2 != null) {
                pageIfExist2.removePage();
            }
            MobileController pageIfExist3 = HistoryManager.Companion.getPageIfExist(MobilePhonePage.UBER_CHOSE_TAXI.getId());
            if (pageIfExist3 != null) {
                pageIfExist3.removePage();
            }
            MobileController pageIfExist4 = HistoryManager.Companion.getPageIfExist(MobilePhonePage.UBER_ORDER.getId());
            if (pageIfExist4 != null) {
                pageIfExist4.removePage();
            }
            HistoryManager.Companion.getOrCreatePage(MobilePhonePage.UBER_ORDER.getId());
        }
    }

    private final void sendPriority(String str) {
        if (this.phoneIsOpen) {
            MobileController orCreatePage = HistoryManager.Companion.getOrCreatePage(MobilePhonePage.UBER_ORDER.getId());
            Intrinsics.checkNotNull(orCreatePage, "null cannot be cast to non-null type ru.mrlargha.feature.mobile.presentation.page.uber.UberOrder");
            ((UberOrder) orCreatePage).sendPriority(UberPriority.Companion.fromInt(Integer.parseInt(str)));
        }
    }

    private final void sendDriverInfo(String str) {
        if (this.phoneIsOpen) {
            try {
                MobileController orCreatePage = HistoryManager.Companion.getOrCreatePage(MobilePhonePage.UBER_ORDER.getId());
                Intrinsics.checkNotNull(orCreatePage, "null cannot be cast to non-null type ru.mrlargha.feature.mobile.presentation.page.uber.UberOrder");
                ((UberOrder) orCreatePage).sendDriverInfo((DriverInfo) MapperKt.toModel(str, DriverInfo.class));
            } catch (Exception unused) {
                System.out.println((Object) "Не удалось распарсить информацию о водителе");
            }
        }
    }

    private final void sendTaxiStatus(String str) {
        if (this.phoneIsOpen) {
            Log.d("uber", "openUberOrder");
            MobileController orCreatePage = HistoryManager.Companion.getOrCreatePage(MobilePhonePage.UBER_ORDER.getId());
            Intrinsics.checkNotNull(orCreatePage, "null cannot be cast to non-null type ru.mrlargha.feature.mobile.presentation.page.uber.UberOrder");
            ((UberOrder) orCreatePage).updateStatus(str);
        }
    }

    public final String getCompanionName() {
        return this.callCompanionName;
    }

    public final String getCompanionNumber() {
        return this.callCompanionNumber;
    }

    private final void setCompanionName(String str) {
        this.callCompanionName = str;
        Integer num = this.callStatus;
        if (num != null && num.intValue() == 0) {
            MobileController orCreatePage = HistoryManager.Companion.getOrCreatePage(MobilePhonePage.CALL_TALK_PAGE.getId());
            Intrinsics.checkNotNull(orCreatePage, "null cannot be cast to non-null type ru.mrlargha.feature.mobile.presentation.page.call.CallTalk");
            ((CallTalk) orCreatePage).setCompanionName(str);
        } else if (num != null && num.intValue() == 1) {
            MobileController orCreatePage2 = HistoryManager.Companion.getOrCreatePage(MobilePhonePage.CALL_RECEIVE_PAGE.getId());
            Intrinsics.checkNotNull(orCreatePage2, "null cannot be cast to non-null type ru.mrlargha.feature.mobile.presentation.page.call.CallReceive");
            ((CallReceive) orCreatePage2).setCompanionName(str);
        }
    }

    private final void setCompanionNumber(String str) {
        this.callCompanionNumber = str;
        Integer num = this.callStatus;
        if (num != null && num.intValue() == 0) {
            MobileController orCreatePage = HistoryManager.Companion.getOrCreatePage(MobilePhonePage.CALL_TALK_PAGE.getId());
            Intrinsics.checkNotNull(orCreatePage, "null cannot be cast to non-null type ru.mrlargha.feature.mobile.presentation.page.call.CallTalk");
            ((CallTalk) orCreatePage).setCompanionNumber(str);
        } else if (num != null && num.intValue() == 1) {
            MobileController orCreatePage2 = HistoryManager.Companion.getOrCreatePage(MobilePhonePage.CALL_RECEIVE_PAGE.getId());
            Intrinsics.checkNotNull(orCreatePage2, "null cannot be cast to non-null type ru.mrlargha.feature.mobile.presentation.page.call.CallReceive");
            ((CallReceive) orCreatePage2).setCompanionNumber(str);
        }
    }

    private final void setWorkingButton(String str) {
        MobileController orCreatePage = HistoryManager.Companion.getOrCreatePage(MobilePhonePage.DRIVER_ORDERS.getId());
        Intrinsics.checkNotNull(orCreatePage, "null cannot be cast to non-null type ru.mrlargha.feature.mobile.presentation.page.driver.DriverOrders");
        ((DriverOrders) orCreatePage).setWorkingButton(str);
    }

    private final void setWorkingInfo(String str) {
        try {
            MobilePhoneDriverWorkInfo mobilePhoneDriverWorkInfo = (MobilePhoneDriverWorkInfo) MapperKt.toModel(str, MobilePhoneDriverWorkInfo.class);
            MobileController pageIfExist = HistoryManager.Companion.getPageIfExist(MobilePhonePage.MAIN_PAGE.getId());
            if (pageIfExist != null) {
                pageIfExist.removePage();
            }
            MobileController pageIfExist2 = HistoryManager.Companion.getPageIfExist(MobilePhonePage.DRIVER_ORDERS.getId());
            if (pageIfExist2 != null) {
                pageIfExist2.removePage();
            }
            MobileController orCreatePage = HistoryManager.Companion.getOrCreatePage(MobilePhonePage.DRIVER_ORDERS.getId());
            Intrinsics.checkNotNull(orCreatePage, "null cannot be cast to non-null type ru.mrlargha.feature.mobile.presentation.page.driver.DriverOrders");
            ((DriverOrders) orCreatePage).setWorkingInfo(mobilePhoneDriverWorkInfo);
        } catch (Exception unused) {
            System.out.println((Object) "Ошибка при парсинге информации о заказе");
        }
    }

    private final void addWorkingList(String str) {
        try {
            List<MobilePhoneDriverOrder> listModel = MapperKt.toListModel(str, MobilePhoneDriverOrder.class);
            MobileController pageIfExist = HistoryManager.Companion.getPageIfExist(MobilePhonePage.MAIN_PAGE.getId());
            if (pageIfExist != null) {
                pageIfExist.removePage();
            }
            MobileController orCreatePage = HistoryManager.Companion.getOrCreatePage(MobilePhonePage.DRIVER_ORDERS.getId());
            Intrinsics.checkNotNull(orCreatePage, "null cannot be cast to non-null type ru.mrlargha.feature.mobile.presentation.page.driver.DriverOrders");
            ((DriverOrders) orCreatePage).addOrders(listModel);
        } catch (Exception unused) {
            System.out.println((Object) "Ошибка при парсинге информации о заказе");
        }
    }

    private final void clearTaxiOrders() {
        try {
            MobileController pageIfExist = HistoryManager.Companion.getPageIfExist(MobilePhonePage.MAIN_PAGE.getId());
            if (pageIfExist != null) {
                pageIfExist.removePage();
            }
            MobileController orCreatePage = HistoryManager.Companion.getOrCreatePage(MobilePhonePage.DRIVER_ORDERS.getId());
            Intrinsics.checkNotNull(orCreatePage, "null cannot be cast to non-null type ru.mrlargha.feature.mobile.presentation.page.driver.DriverOrders");
            ((DriverOrders) orCreatePage).clearOrders();
        } catch (Exception unused) {
            System.out.println((Object) "Ошибка при удалении заказов");
        }
    }

    private final void renderDriverOrder(String str) {
        try {
            MobilePhoneDriverOrder mobilePhoneDriverOrder = (MobilePhoneDriverOrder) MapperKt.toModel(str, MobilePhoneDriverOrder.class);
            MobileController pageIfExist = HistoryManager.Companion.getPageIfExist(MobilePhonePage.MAIN_PAGE.getId());
            if (pageIfExist != null) {
                pageIfExist.removePage();
            }
            MobileController pageIfExist2 = HistoryManager.Companion.getPageIfExist(MobilePhonePage.DRIVER_ORDERS.getId());
            if (pageIfExist2 != null) {
                pageIfExist2.removePage();
            }
            MobileController pageIfExist3 = HistoryManager.Companion.getPageIfExist(MobilePhonePage.DRIVER_ORDER.getId());
            if (pageIfExist3 != null) {
                pageIfExist3.removePage();
            }
            MobileController orCreatePage = HistoryManager.Companion.getOrCreatePage(MobilePhonePage.DRIVER_ORDER.getId());
            Intrinsics.checkNotNull(orCreatePage, "null cannot be cast to non-null type ru.mrlargha.feature.mobile.presentation.page.driver.DriverOrder");
            ((DriverOrder) orCreatePage).updateOrderInfo(mobilePhoneDriverOrder);
        } catch (Exception unused) {
            System.out.println((Object) "Ошибка при парсинге информации о заказе");
        }
    }

    private final void setGreenButtonText(String str) {
        MobileController orCreatePage = HistoryManager.Companion.getOrCreatePage(MobilePhonePage.DRIVER_ORDER.getId());
        Intrinsics.checkNotNull(orCreatePage, "null cannot be cast to non-null type ru.mrlargha.feature.mobile.presentation.page.driver.DriverOrder");
        ((DriverOrder) orCreatePage).setGreenButtonText(str);
    }

    private final void clearDriverOrders() {
        MobileController pageIfExist = HistoryManager.Companion.getPageIfExist(MobilePhonePage.DRIVER_ORDER.getId());
        if (pageIfExist != null) {
            pageIfExist.removePage();
        }
        MobileController pageIfExist2 = HistoryManager.Companion.getPageIfExist(MobilePhonePage.DRIVER_ORDERS.getId());
        if (pageIfExist2 != null) {
            pageIfExist2.removePage();
        }
        MobileController orCreatePage = HistoryManager.Companion.getOrCreatePage(MobilePhonePage.DRIVER_ORDERS.getId());
        Intrinsics.checkNotNull(orCreatePage, "null cannot be cast to non-null type ru.mrlargha.feature.mobile.presentation.page.driver.DriverOrders");
        DriverOrders driverOrders = (DriverOrders) orCreatePage;
    }

    private final void closeDriverMenu() {
        HistoryManager.Companion.clearAllHistory();
        MobileController pageIfExist = HistoryManager.Companion.getPageIfExist(MobilePhonePage.UBER_PREVIEW.getId());
        if (pageIfExist != null) {
            pageIfExist.removePage();
        }
        MobileController pageIfExist2 = HistoryManager.Companion.getPageIfExist(MobilePhonePage.UBER_COMPLETE.getId());
        if (pageIfExist2 != null) {
            pageIfExist2.removePage();
        }
        MobileController pageIfExist3 = HistoryManager.Companion.getPageIfExist(MobilePhonePage.UBER_ORDER.getId());
        if (pageIfExist3 != null) {
            pageIfExist3.removePage();
        }
        MobileController pageIfExist4 = HistoryManager.Companion.getPageIfExist(MobilePhonePage.UBER_CHOSE_TAXI.getId());
        if (pageIfExist4 != null) {
            pageIfExist4.removePage();
        }
        MobileController pageIfExist5 = HistoryManager.Companion.getPageIfExist(MobilePhonePage.DRIVER_ORDER.getId());
        if (pageIfExist5 != null) {
            pageIfExist5.removePage();
        }
        MobileController pageIfExist6 = HistoryManager.Companion.getPageIfExist(MobilePhonePage.MAIN_PAGE.getId());
        if (pageIfExist6 != null) {
            pageIfExist6.removePage();
        }
        MobileController pageIfExist7 = HistoryManager.Companion.getPageIfExist(HistoryManager.Companion.getThisPageId());
        if (pageIfExist7 != null) {
            pageIfExist7.removePage();
        }
        HistoryManager.Companion.getOrCreatePage(MobilePhonePage.MAIN_PAGE.getId());
    }

    public final Drawable getBackground() {
        Integer num = this.backgroundId;
        if (num != null) {
            Drawable drawable = ContextCompat.getDrawable(this.activity, this.pageBg.get(num.intValue()).intValue());
            if (drawable != null) {
                return drawable;
            }
        }
        Drawable drawable2 = ContextCompat.getDrawable(this.activity, R.drawable.phone_bg_1);
        Intrinsics.checkNotNull(drawable2);
        return drawable2;
    }

    public final Activity getContext() {
        return this.activity;
    }

    public final MobilePhoneBinding getBinding() {
        return this.mobilePhoneBinding;
    }

    public final SharedPreferences getSharedPreferencesFun() {
        return getSharedPreferences();
    }

    public final void setAvailableCar(MobilePhoneAvailableCar car) {
        Intrinsics.checkNotNullParameter(car, "car");
        this.currentCar = car;
    }

    public final ArrayList<MobilePhoneAvailableCar> getAvailableCars() {
        return this.availableCars;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static final void _init_$lambda$0(android.view.View r3) {
        /*
            ru.mrlargha.feature.mobile.presentation.HistoryManager$Companion r3 = ru.mrlargha.feature.mobile.presentation.HistoryManager.Companion
            java.lang.Integer r3 = r3.getHistory()
            java.lang.String r0 = "phone"
            java.lang.String r1 = java.lang.String.valueOf(r3)
            android.util.Log.e(r0, r1)
            if (r3 == 0) goto L108
            ru.mrlargha.feature.mobile.domain.enums.MobilePhonePage r0 = ru.mrlargha.feature.mobile.domain.enums.MobilePhonePage.CALL_TALK_PAGE
            int r0 = r0.getId()
            int r1 = r3.intValue()
            if (r1 == r0) goto L108
            ru.mrlargha.feature.mobile.domain.enums.MobilePhonePage r0 = ru.mrlargha.feature.mobile.domain.enums.MobilePhonePage.CALL_RECEIVE_PAGE
            int r0 = r0.getId()
            int r1 = r3.intValue()
            if (r1 == r0) goto L108
            ru.mrlargha.feature.mobile.domain.enums.MobilePhonePage r0 = ru.mrlargha.feature.mobile.domain.enums.MobilePhonePage.MAIN_PAGE
            int r0 = r0.getId()
            int r1 = r3.intValue()
            if (r1 != r0) goto L37
            goto L108
        L37:
            ru.mrlargha.feature.mobile.domain.enums.MobilePhonePage r0 = ru.mrlargha.feature.mobile.domain.enums.MobilePhonePage.CALL_TYPE_PAGE
            int r0 = r0.getId()
            int r1 = r3.intValue()
            r2 = 0
            if (r1 != r0) goto L59
            ru.mrlargha.feature.mobile.presentation.HistoryManager$Companion r0 = ru.mrlargha.feature.mobile.presentation.HistoryManager.Companion
            r0.clearAllHistory()
            ru.mrlargha.feature.mobile.presentation.HistoryManager$Companion r0 = ru.mrlargha.feature.mobile.presentation.HistoryManager.Companion
            ru.mrlargha.feature.mobile.domain.enums.MobilePhonePage r1 = ru.mrlargha.feature.mobile.domain.enums.MobilePhonePage.CALL_TYPE_PAGE
            int r1 = r1.getId()
            r0.removeViewsPage(r1)
            ru.mrlargha.feature.mobile.presentation.HistoryManager$Companion r0 = ru.mrlargha.feature.mobile.presentation.HistoryManager.Companion
            r0.getOrCreatePage(r2)
        L59:
            ru.mrlargha.feature.mobile.domain.enums.MobilePhonePage r0 = ru.mrlargha.feature.mobile.domain.enums.MobilePhonePage.MESSENGER_APP
            int r0 = r0.getId()
            int r1 = r3.intValue()
            if (r1 == r0) goto L71
            ru.mrlargha.feature.mobile.domain.enums.MobilePhonePage r0 = ru.mrlargha.feature.mobile.domain.enums.MobilePhonePage.MESSENGER_CHAT
            int r0 = r0.getId()
            int r1 = r3.intValue()
            if (r1 != r0) goto L91
        L71:
            ru.mrlargha.feature.mobile.presentation.HistoryManager$Companion r0 = ru.mrlargha.feature.mobile.presentation.HistoryManager.Companion
            r0.clearAllHistory()
            ru.mrlargha.feature.mobile.presentation.HistoryManager$Companion r0 = ru.mrlargha.feature.mobile.presentation.HistoryManager.Companion
            ru.mrlargha.feature.mobile.domain.enums.MobilePhonePage r1 = ru.mrlargha.feature.mobile.domain.enums.MobilePhonePage.MESSENGER_APP
            int r1 = r1.getId()
            r0.removeViewsPage(r1)
            ru.mrlargha.feature.mobile.presentation.HistoryManager$Companion r0 = ru.mrlargha.feature.mobile.presentation.HistoryManager.Companion
            ru.mrlargha.feature.mobile.domain.enums.MobilePhonePage r1 = ru.mrlargha.feature.mobile.domain.enums.MobilePhonePage.MESSENGER_CHAT
            int r1 = r1.getId()
            r0.removeViewsPage(r1)
            ru.mrlargha.feature.mobile.presentation.HistoryManager$Companion r0 = ru.mrlargha.feature.mobile.presentation.HistoryManager.Companion
            r0.getOrCreatePage(r2)
        L91:
            ru.mrlargha.feature.mobile.domain.enums.MobilePhonePage r0 = ru.mrlargha.feature.mobile.domain.enums.MobilePhonePage.DRIVER_ORDER
            int r0 = r0.getId()
            int r1 = r3.intValue()
            if (r1 == r0) goto La9
            ru.mrlargha.feature.mobile.domain.enums.MobilePhonePage r0 = ru.mrlargha.feature.mobile.domain.enums.MobilePhonePage.DRIVER_ORDERS
            int r0 = r0.getId()
            int r1 = r3.intValue()
            if (r1 != r0) goto Lc9
        La9:
            ru.mrlargha.feature.mobile.presentation.HistoryManager$Companion r0 = ru.mrlargha.feature.mobile.presentation.HistoryManager.Companion
            r0.clearAllHistory()
            ru.mrlargha.feature.mobile.presentation.HistoryManager$Companion r0 = ru.mrlargha.feature.mobile.presentation.HistoryManager.Companion
            ru.mrlargha.feature.mobile.domain.enums.MobilePhonePage r1 = ru.mrlargha.feature.mobile.domain.enums.MobilePhonePage.DRIVER_ORDER
            int r1 = r1.getId()
            r0.removeViewsPage(r1)
            ru.mrlargha.feature.mobile.presentation.HistoryManager$Companion r0 = ru.mrlargha.feature.mobile.presentation.HistoryManager.Companion
            ru.mrlargha.feature.mobile.domain.enums.MobilePhonePage r1 = ru.mrlargha.feature.mobile.domain.enums.MobilePhonePage.DRIVER_ORDERS
            int r1 = r1.getId()
            r0.removeViewsPage(r1)
            ru.mrlargha.feature.mobile.presentation.HistoryManager$Companion r0 = ru.mrlargha.feature.mobile.presentation.HistoryManager.Companion
            r0.getOrCreatePage(r2)
        Lc9:
            ru.mrlargha.feature.mobile.domain.enums.MobilePhonePage r0 = ru.mrlargha.feature.mobile.domain.enums.MobilePhonePage.ARIZONA_RENT_ADD
            int r0 = r0.getId()
            int r1 = r3.intValue()
            if (r1 == r0) goto Le8
            ru.mrlargha.feature.mobile.domain.enums.MobilePhonePage r0 = ru.mrlargha.feature.mobile.domain.enums.MobilePhonePage.ARIZONA_RENT
            int r0 = r0.getId()
            int r3 = r3.intValue()
            if (r3 != r0) goto Le2
            goto Le8
        Le2:
            ru.mrlargha.feature.mobile.presentation.HistoryManager$Companion r3 = ru.mrlargha.feature.mobile.presentation.HistoryManager.Companion
            r3.previousPage()
            return
        Le8:
            ru.mrlargha.feature.mobile.presentation.HistoryManager$Companion r3 = ru.mrlargha.feature.mobile.presentation.HistoryManager.Companion
            r3.clearAllHistory()
            ru.mrlargha.feature.mobile.presentation.HistoryManager$Companion r3 = ru.mrlargha.feature.mobile.presentation.HistoryManager.Companion
            ru.mrlargha.feature.mobile.domain.enums.MobilePhonePage r0 = ru.mrlargha.feature.mobile.domain.enums.MobilePhonePage.ARIZONA_RENT_ADD
            int r0 = r0.getId()
            r3.removeViewsPage(r0)
            ru.mrlargha.feature.mobile.presentation.HistoryManager$Companion r3 = ru.mrlargha.feature.mobile.presentation.HistoryManager.Companion
            ru.mrlargha.feature.mobile.domain.enums.MobilePhonePage r0 = ru.mrlargha.feature.mobile.domain.enums.MobilePhonePage.ARIZONA_RENT
            int r0 = r0.getId()
            r3.removeViewsPage(r0)
            ru.mrlargha.feature.mobile.presentation.HistoryManager$Companion r3 = ru.mrlargha.feature.mobile.presentation.HistoryManager.Companion
            r3.getOrCreatePage(r2)
        L108:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.arizonaui.mobile.presentation.MobilePhone._init_$lambda$0(android.view.View):void");
    }

    static final void _init_$lambda$1(MobilePhone mobilePhone, View view) {
        HistoryManager.Companion.clearAllHistory();
        HistoryManager.Companion.removeViewsPage(MobilePhonePage.MESSENGER_APP.getId());
        HistoryManager.Companion.removeViewsPage(MobilePhonePage.MESSENGER_CHAT.getId());
        mobilePhone.closePhone();
    }

    public final void setServerName(String serverName) {
        Intrinsics.checkNotNullParameter(serverName, "serverName");
        this.mobilePhoneBinding.phoneNetworkName.setText(serverName);
    }

    public final void setScreenBackgroundId(int i) {
        this.backgroundId = Integer.valueOf(i);
        this.mobilePhoneBinding.phoneBackground.setBackground(ContextCompat.getDrawable(this.activity, this.pageBg.get(i).intValue()));
    }

    public final void setCaseId(int i) {
        String phoneCaseIdentifier = phoneCaseIdentifier(i);
        this.phoneModel = phoneCaseIdentifier;
        Pair<Integer, Integer> pair = this.phoneCaseSize.get(phoneCaseIdentifier);
        Intrinsics.checkNotNull(pair);
        Pair<Integer, Integer> pair2 = pair;
        int intValue = pair2.component1().intValue();
        int intValue2 = pair2.component2().intValue();
        boolean areEqual = Intrinsics.areEqual(this.phoneModel, Constants.REFERRER_API_XIAOMI);
        MobilePhoneBinding mobilePhoneBinding = this.mobilePhoneBinding;
        if (areEqual) {
            mobilePhoneBinding.phoneBackground.setLayoutParams(new ConstraintLayout.LayoutParams(ConverterKt.dpToPx(intValue, getTargetActivity()), ConverterKt.dpToPx(intValue2, getTargetActivity())));
            this.mobilePhoneBinding.phoneCaseContainer.setLayoutParams(new ConstraintLayout.LayoutParams(ConverterKt.dpToPx(intValue, getTargetActivity()), ConverterKt.dpToPx(intValue2 - 5, getTargetActivity())));
            ConstraintSet constraintSet = new ConstraintSet();
            constraintSet.clone(this.mobilePhoneBinding.phoneContainer);
            constraintSet.connect(this.mobilePhoneBinding.phoneBackground.getId(), 1, this.mobilePhoneBinding.phoneContainer.getId(), 1);
            constraintSet.setMargin(this.mobilePhoneBinding.phoneBackground.getId(), 1, ConverterKt.dpToPx(13, this.activity));
            constraintSet.connect(this.mobilePhoneBinding.phoneBackground.getId(), 3, this.mobilePhoneBinding.phoneContainer.getId(), 3);
            constraintSet.connect(this.mobilePhoneBinding.phoneBackground.getId(), 4, this.mobilePhoneBinding.phoneContainer.getId(), 4);
            this.mobilePhoneBinding.phoneContainer.setConstraintSet(constraintSet);
            ConstraintSet constraintSet2 = new ConstraintSet();
            constraintSet2.clone(this.mobilePhoneBinding.phoneCase);
            constraintSet2.connect(this.mobilePhoneBinding.phoneCaseContainer.getId(), 1, this.mobilePhoneBinding.phoneCase.getId(), 1);
            constraintSet2.connect(this.mobilePhoneBinding.phoneCaseContainer.getId(), 3, this.mobilePhoneBinding.phoneCase.getId(), 3);
            constraintSet2.setMargin(this.mobilePhoneBinding.phoneCaseContainer.getId(), 1, ConverterKt.dpToPx(13, this.activity));
            constraintSet2.setMargin(this.mobilePhoneBinding.phoneCaseContainer.getId(), 3, ConverterKt.dpToPx(12, this.activity));
            this.mobilePhoneBinding.phoneCase.setConstraintSet(constraintSet2);
        } else {
            mobilePhoneBinding.phoneBackground.setLayoutParams(new ConstraintLayout.LayoutParams(ConverterKt.dpToPx(intValue, getTargetActivity()), ConverterKt.dpToPx(intValue2, getTargetActivity())));
            this.mobilePhoneBinding.phoneCaseContainer.setLayoutParams(new ConstraintLayout.LayoutParams(ConverterKt.dpToPx(intValue, getTargetActivity()), ConverterKt.dpToPx(intValue2 - 5, getTargetActivity())));
            ConstraintSet constraintSet3 = new ConstraintSet();
            constraintSet3.clone(this.mobilePhoneBinding.phoneContainer);
            constraintSet3.connect(this.mobilePhoneBinding.phoneBackground.getId(), 1, this.mobilePhoneBinding.phoneContainer.getId(), 1);
            constraintSet3.setMargin(this.mobilePhoneBinding.phoneBackground.getId(), 1, ConverterKt.dpToPx(9, this.activity));
            constraintSet3.connect(this.mobilePhoneBinding.phoneBackground.getId(), 3, this.mobilePhoneBinding.phoneContainer.getId(), 3);
            constraintSet3.connect(this.mobilePhoneBinding.phoneBackground.getId(), 4, this.mobilePhoneBinding.phoneContainer.getId(), 4);
            this.mobilePhoneBinding.phoneContainer.setConstraintSet(constraintSet3);
            ConstraintSet constraintSet4 = new ConstraintSet();
            constraintSet4.clone(this.mobilePhoneBinding.phoneCase);
            constraintSet4.connect(this.mobilePhoneBinding.phoneCaseContainer.getId(), 1, this.mobilePhoneBinding.phoneCase.getId(), 1);
            constraintSet4.connect(this.mobilePhoneBinding.phoneCaseContainer.getId(), 3, this.mobilePhoneBinding.phoneCase.getId(), 3);
            constraintSet4.setMargin(this.mobilePhoneBinding.phoneCaseContainer.getId(), 1, ConverterKt.dpToPx(9, this.activity));
            constraintSet4.setMargin(this.mobilePhoneBinding.phoneCaseContainer.getId(), 3, ConverterKt.dpToPx(14, this.activity));
            this.mobilePhoneBinding.phoneCase.setConstraintSet(constraintSet4);
        }
        ConstraintLayout constraintLayout = this.mobilePhoneBinding.phoneCase;
        Activity activity = this.activity;
        List<Integer> list = this.cases;
        constraintLayout.setForeground(ContextCompat.getDrawable(activity, ((i < 0 || i >= list.size()) ? Integer.valueOf(this.cases.get(0).intValue()) : list.get(i)).intValue()));
    }

    public final void setArizonaMobilBalance(int i) {
        this.arizonaMobilBalance = i;
        MobileController orCreatePage = HistoryManager.Companion.getOrCreatePage(MobilePhonePage.ARIZONAMOBIL_MAIN.getId());
        Intrinsics.checkNotNull(orCreatePage, "null cannot be cast to non-null type ru.mrlargha.feature.mobile.presentation.page.carsharing.CarSharingMain");
        ((CarSharingMain) orCreatePage).addBalance(i);
    }

    public final int getArizonaMobilBalance() {
        return this.arizonaMobilBalance;
    }

    public final void setRentedInfo(String rentInfo) {
        Intrinsics.checkNotNullParameter(rentInfo, "rentInfo");
        try {
            MobilePhoneRentInfo mobilePhoneRentInfo = (MobilePhoneRentInfo) MapperKt.toModel(rentInfo, MobilePhoneRentInfo.class);
            if (mobilePhoneRentInfo.getUnix() != -1) {
                MobileController pageIfExist = HistoryManager.Companion.getPageIfExist(MobilePhonePage.ARIZONAMOBIL_CAR_INFO.getId());
                if (pageIfExist != null) {
                    pageIfExist.removePage();
                }
                HistoryManager.Companion.clearHistoryByKey(MobilePhonePage.ARIZONAMOBIL_CAR_INFO.getId());
                MobileController pageIfExist2 = HistoryManager.Companion.getPageIfExist(MobilePhonePage.ARIZONAMOBIL_CARS.getId());
                if (pageIfExist2 != null) {
                    pageIfExist2.removePage();
                }
                HistoryManager.Companion.clearHistoryByKey(MobilePhonePage.ARIZONAMOBIL_CARS.getId());
                MobileController pageIfExist3 = HistoryManager.Companion.getPageIfExist(MobilePhonePage.ARIZONAMOBIL_MAIN.getId());
                if (pageIfExist3 != null) {
                    pageIfExist3.removePage();
                }
                HistoryManager.Companion.clearHistoryByKey(MobilePhonePage.ARIZONAMOBIL_MAIN.getId());
                MobileController orCreatePage = HistoryManager.Companion.getOrCreatePage(MobilePhonePage.ARIZONAMOBIL_RENTED.getId());
                Intrinsics.checkNotNull(orCreatePage, "null cannot be cast to non-null type ru.mrlargha.feature.mobile.presentation.page.carsharing.CarSharingRented");
                ((CarSharingRented) orCreatePage).setRentInfo(mobilePhoneRentInfo);
            }
        } catch (Exception unused) {
            System.out.println((Object) "Ошибка при парсинге информации об аренде");
        }
    }

    private final void addAvailableCars(String str) {
        try {
            List listModel = MapperKt.toListModel(str, MobilePhoneAvailableCar.class);
            MobileController orCreatePage = HistoryManager.Companion.getOrCreatePage(MobilePhonePage.ARIZONAMOBIL_CARS.getId());
            Intrinsics.checkNotNull(orCreatePage, "null cannot be cast to non-null type ru.mrlargha.feature.mobile.presentation.page.carsharing.CarSharingCars");
            this.availableCars.addAll(listModel);
            ((CarSharingCars) orCreatePage).addCars(this.availableCars);
        } catch (Exception unused) {
            System.out.println((Object) "Ошибка при парсинге доступных машин");
        }
    }

    private final void setCallStatus(String str) {
        try {
            CallStatus callStatus = (CallStatus) MapperKt.toModel(str, CallStatus.class);
            HistoryManager.Companion.clearAllHistory();
            HistoryManager.Companion.removeViewsPage(MobilePhonePage.MESSENGER_APP.getId());
            HistoryManager.Companion.removeViewsPage(MobilePhonePage.MESSENGER_CHAT.getId());
            int type = callStatus.getType();
            if (type != 0) {
                if (type != 1) {
                    return;
                }
                if (callStatus.getStatus() == 1) {
                    this.callStatus = Integer.valueOf(callStatus.getType());
                    MobileController pageIfExist = HistoryManager.Companion.getPageIfExist(MobilePhonePage.MAIN_PAGE.getId());
                    if (pageIfExist != null) {
                        pageIfExist.removePage();
                    }
                    MobileController pageIfExist2 = HistoryManager.Companion.getPageIfExist(MobilePhonePage.CALL_RECEIVE_PAGE.getId());
                    if (pageIfExist2 != null) {
                        pageIfExist2.removePage();
                    }
                    HistoryManager.Companion.getOrCreatePage(MobilePhonePage.CALL_RECEIVE_PAGE.getId());
                } else if (callStatus.getStatus() == 0) {
                    this.callStatus = null;
                    MobileController pageIfExist3 = HistoryManager.Companion.getPageIfExist(MobilePhonePage.CALL_TALK_PAGE.getId());
                    if (pageIfExist3 != null) {
                        pageIfExist3.removePage();
                    }
                    MobileController pageIfExist4 = HistoryManager.Companion.getPageIfExist(MobilePhonePage.CALL_RECEIVE_PAGE.getId());
                    if (pageIfExist4 != null) {
                        pageIfExist4.removePage();
                    }
                    HistoryManager.Companion.getOrCreatePage(MobilePhonePage.MAIN_PAGE.getId());
                }
            } else if (callStatus.getStatus() == 1) {
                this.callStatus = 0;
                MobileController pageIfExist5 = HistoryManager.Companion.getPageIfExist(MobilePhonePage.MAIN_PAGE.getId());
                if (pageIfExist5 != null) {
                    pageIfExist5.removePage();
                }
                MobileController pageIfExist6 = HistoryManager.Companion.getPageIfExist(MobilePhonePage.CALL_TYPE_PAGE.getId());
                if (pageIfExist6 != null) {
                    pageIfExist6.removePage();
                }
                MobileController orCreatePage = HistoryManager.Companion.getOrCreatePage(MobilePhonePage.CALL_TALK_PAGE.getId());
                Intrinsics.checkNotNull(orCreatePage, "null cannot be cast to non-null type ru.mrlargha.feature.mobile.presentation.page.call.CallTalk");
                CallTalk callTalk = (CallTalk) orCreatePage;
            } else if (callStatus.getStatus() == 0) {
                this.callStatus = null;
                MobileController pageIfExist7 = HistoryManager.Companion.getPageIfExist(MobilePhonePage.CALL_TYPE_PAGE.getId());
                if (pageIfExist7 != null) {
                    pageIfExist7.removePage();
                }
                MobileController pageIfExist8 = HistoryManager.Companion.getPageIfExist(MobilePhonePage.CALL_TALK_PAGE.getId());
                if (pageIfExist8 != null) {
                    pageIfExist8.removePage();
                }
                MobileController pageIfExist9 = HistoryManager.Companion.getPageIfExist(MobilePhonePage.CALL_RECEIVE_PAGE.getId());
                if (pageIfExist9 != null) {
                    pageIfExist9.removePage();
                }
                MobileController pageIfExist10 = HistoryManager.Companion.getPageIfExist(MobilePhonePage.CALL_TYPE_PAGE.getId());
                if (pageIfExist10 != null) {
                    pageIfExist10.removePage();
                }
                HistoryManager.Companion.getOrCreatePage(0);
            }
        } catch (Exception unused) {
            System.out.println((Object) "Ошибка при парсинге статуса вызова");
        }
    }

    private final void setSpotifyPlaybackState(String str) {
        String str2;
        try {
            SpotifyPlaybackSnapshot fromJson = SpotifyPlaybackSnapshot.Companion.fromJson(new JSONObject(str));
            SpotifyPlaybackSnapshot spotifyPlaybackSnapshot = this.spotifyPlaybackSnapshot;
            if (spotifyPlaybackSnapshot == null) {
                str2 = "first snapshot";
            } else if (fromJson.getSession() != spotifyPlaybackSnapshot.getSession()) {
                str2 = "new session (was " + spotifyPlaybackSnapshot.getSession() + ")";
            } else {
                str2 = fromJson.getSeq() < spotifyPlaybackSnapshot.getSeq() ? null : "newer seq";
            }
            if (str2 == null) {
                Log.d(SPOTIFY_TAG, "snapshot " + fromJson + " -> rejected: stale seq " + fromJson.getSeq() + " < " + (spotifyPlaybackSnapshot != null ? Integer.valueOf(spotifyPlaybackSnapshot.getSeq()) : null));
                return;
            }
            Log.d(SPOTIFY_TAG, "snapshot " + fromJson + " -> accepted: " + str2);
            this.spotifyPlaybackSnapshot = fromJson;
            this.spotifySnapshotReceivedAt = SystemClock.elapsedRealtime();
            MobileController pageIfExist = HistoryManager.Companion.getPageIfExist(MobilePhonePage.SPOTIFY_PAGE.getId());
            SpotifyPage spotifyPage = pageIfExist instanceof SpotifyPage ? (SpotifyPage) pageIfExist : null;
            if (spotifyPage != null) {
                spotifyPage.applyPlaybackState(fromJson);
            }
        } catch (Exception e) {
            Log.w(SPOTIFY_TAG, "Invalid AZpotify snapshot: " + str, e);
        }
    }

    private final void initFavorite(String str) {
        ArrayList emptyList;
        List split$default;
        cancelSpotifySnapshotRequest();
        try {
            String removeSurrounding = StringsKt.removeSurrounding(str, (CharSequence) "[", (CharSequence) "]");
            if (removeSurrounding.length() <= 0) {
                removeSurrounding = null;
            }
            if (removeSurrounding == null || (split$default = StringsKt.split$default((CharSequence) removeSurrounding, new String[]{StringUtils.COMMA}, false, 0, 6, (Object) null)) == null) {
                emptyList = CollectionsKt.emptyList();
            } else {
                List<String> list = split$default;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                for (String str2 : list) {
                    arrayList.add(Integer.valueOf(Integer.parseInt(StringsKt.trim((CharSequence) str2).toString())));
                }
                emptyList = arrayList;
            }
            this.spotifyFavorites = emptyList;
            MobileController pageIfExist = HistoryManager.Companion.getPageIfExist(MobilePhonePage.SPOTIFY_PAGE.getId());
            SpotifyPage spotifyPage = pageIfExist instanceof SpotifyPage ? (SpotifyPage) pageIfExist : null;
            if (spotifyPage != null) {
                spotifyPage.initFavorite(this.spotifyFavorites);
            }
        } catch (RuntimeException unused) {
            Log.d("MobilePhone", "error from server, init favorite (not int array)");
        }
    }

    private final void openSpotify() {
        MobileController pageIfExist = HistoryManager.Companion.getPageIfExist(MobilePhonePage.MAIN_PAGE.getId());
        if (pageIfExist != null) {
            pageIfExist.removePage();
        }
        HistoryManager.Companion.getOrCreatePage(MobilePhonePage.SPOTIFY_PAGE.getId()).renderPage();
    }

    private final void setSpotifyRadioStations(String str) {
        try {
            JSONArray jSONArray = new JSONArray(str);
            IntRange until = RangesKt.until(0, jSONArray.length());
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(until, 10));
            Iterator<Integer> it = until.iterator();
            while (it.hasNext()) {
                JSONObject jSONObject = jSONArray.getJSONObject(((IntIterator) it).nextInt());
                int optInt = jSONObject.optInt(TtmlNode.ATTR_ID);
                String optString = jSONObject.optString("title");
                Intrinsics.checkNotNullExpressionValue(optString, "optString(...)");
                arrayList.add(new SpotifyRadioStation(optInt, optString, jSONObject.optBoolean("online")));
            }
            this.spotifyRadioStations = arrayList;
            MobileController pageIfExist = HistoryManager.Companion.getPageIfExist(MobilePhonePage.SPOTIFY_PAGE.getId());
            SpotifyPage spotifyPage = pageIfExist instanceof SpotifyPage ? (SpotifyPage) pageIfExist : null;
            if (spotifyPage != null) {
                spotifyPage.setRadioStations(this.spotifyRadioStations);
            }
        } catch (Exception e) {
            Log.w(SPOTIFY_TAG, "Invalid AZpotify radio stations: " + str, e);
        }
    }

    private final void loadSpotifyCategories() {
        SpotifyApi spotifyApi = getSpotifyApi();
        SpotifyPlaybackSnapshot spotifyPlaybackSnapshot = this.spotifyPlaybackSnapshot;
        spotifyApi.getCatalog(spotifyPlaybackSnapshot != null ? spotifyPlaybackSnapshot.getCatalog() : 0L).enqueue(new Callback<SpotifyCatalog>() {
            @Override
            public void onResponse(Call<SpotifyCatalog> call, Response<SpotifyCatalog> response) {
                List<SpotifyCategory> categories;
                List<Pair<String, String>> list;
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(response, "response");
                SpotifyCatalog body = response.body();
                if (body == null || (categories = body.getCategories()) == null) {
                    return;
                }
                MobilePhone mobilePhone = MobilePhone.this;
                List<SpotifyCategory> list2 = categories;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                for (SpotifyCategory spotifyCategory : list2) {
                    arrayList.add(new Pair(spotifyCategory.getKey(), spotifyCategory.getTitle()));
                }
                mobilePhone.spotifyCategories = arrayList;
                MobileController pageIfExist = HistoryManager.Companion.getPageIfExist(MobilePhonePage.SPOTIFY_PAGE.getId());
                SpotifyPage spotifyPage = pageIfExist instanceof SpotifyPage ? (SpotifyPage) pageIfExist : null;
                if (spotifyPage != null) {
                    list = MobilePhone.this.spotifyCategories;
                    spotifyPage.setGenres(list);
                }
            }

            @Override
            public void onFailure(Call<SpotifyCatalog> call, Throwable t) {
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(t, "t");
                Log.w("AZPotify", "Failed to load AZPotify categories", t);
            }
        });
    }

    public final void initSpotifyPage(SpotifyPage page) {
        Intrinsics.checkNotNullParameter(page, "page");
        page.setGenres(this.spotifyCategories);
        page.initFavorite(this.spotifyFavorites);
        page.setRadioStations(this.spotifyRadioStations);
        SpotifyPlaybackSnapshot spotifyPlaybackSnapshot = this.spotifyPlaybackSnapshot;
        if (spotifyPlaybackSnapshot != null) {
            page.applyPlaybackState(spotifyPlaybackSnapshot.advancedBy(SystemClock.elapsedRealtime() - this.spotifySnapshotReceivedAt));
        }
        requestSpotifySnapshot();
    }

    private final void requestSpotifySnapshot() {
        Job launch$default;
        Job job = this.spotifyInitJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        launch$default = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new MobilePhone$requestSpotifySnapshot$1(this, null), 3, null);
        this.spotifyInitJob = launch$default;
    }

    public final void cancelSpotifySnapshotRequest() {
        Job job = this.spotifyInitJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.spotifyInitJob = null;
    }

    public final boolean isIphoneCase() {
        return Intrinsics.areEqual(this.phoneModel, "iphone");
    }

    private final void setCatchAppInfo(String str) {
        try {
            CatchAppInfo catchAppInfo = (CatchAppInfo) MapperKt.toModel(str, CatchAppInfo.class);
            MobileController pageIfExist = HistoryManager.Companion.getPageIfExist(MobilePhonePage.MAIN_PAGE.getId());
            if (pageIfExist != null) {
                pageIfExist.removePage();
            }
            HistoryManager.Companion.getOrCreatePage(MobilePhonePage.CATCH_APP.getId()).renderPage();
            MobileController orCreatePage = HistoryManager.Companion.getOrCreatePage(MobilePhonePage.CATCH_APP.getId());
            Intrinsics.checkNotNull(orCreatePage, "null cannot be cast to non-null type ru.mrlargha.feature.mobile.presentation.page.catch_app.CatchApp");
            ((CatchApp) orCreatePage).setCatchAppInfo(catchAppInfo);
        } catch (Exception unused) {
            System.out.println((Object) "Не удалось распарсить информацию о CatchAppInfo");
        }
    }

    private final String phoneCaseIdentifier(int i) {
        if (i < 0 || i >= 11) {
            if (11 > i || i >= 22) {
                if (22 > i || i >= 32) {
                    if (32 > i || i >= 42) {
                        if (42 > i || i >= 52) {
                            return Constants.REFERRER_API_XIAOMI;
                        }
                        return "iphone";
                    }
                    return Constants.REFERRER_API_SAMSUNG;
                }
                return Constants.REFERRER_API_GOOGLE;
            }
            return "huawei";
        }
        return Constants.REFERRER_API_XIAOMI;
    }

    public final synchronized void closePhone() {
        if (this.phoneIsOpen) {
            this.phoneIsOpen = false;
            this.sendFrontedMessage.clickedWrapper(UIElementID.ARIZONA_MOBILE_PHONE.getId(), -1, 12);
        }
        this.timer.cancel();
    }

    @Override
    public void onBackendMessageHandled(String data, int i) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (i == 0) {
            setServerName(data);
        } else if (i == 1) {
            setScreenBackgroundId(Integer.parseInt(data));
        } else if (i == 2) {
            setCaseId(Integer.parseInt(data) - 1);
        } else if (i == 3) {
            addAvailableCars(data);
        } else if (i == 4) {
            setRentedInfo(data);
        } else if (i == 8) {
            setArizonaMobilBalance(Integer.parseInt(data));
        } else if (i == 9) {
            setCallStatus(data);
        } else if (i == 10) {
            setCompanionName(data);
        } else if (i == 11) {
            setCompanionNumber(data);
        } else if (i == 12) {
            renderTaxiSearch();
        } else if (i == 13) {
            sendTaxiStatus(data);
        } else if (i == 14) {
            sendDriverInfo(data);
        } else if (i == 15) {
            closeOrder();
        } else if (i == 16) {
            sendOrderStatus();
        } else if (i == 17) {
            sendPriority(data);
        } else if (i == 18) {
            setWorkingButton(data);
        } else if (i == 19) {
            setWorkingInfo(data);
        } else if (i == 20) {
            addWorkingList(data);
        } else if (i == 21) {
            renderDriverOrder(data);
        } else if (i == 22) {
            setGreenButtonText(data);
        } else if (i == 23) {
            clearDriverOrders();
        } else if (i == 24) {
            closeDriverMenu();
        } else if (i == 25) {
            initFavorite(data);
        } else if (i == 30) {
            openSpotify();
        } else if (i == 32) {
            setCatchAppInfo(data);
        } else if (i == 33) {
            showScreenByID(Integer.parseInt(data));
        } else if (i == 34) {
            clearTaxiOrders();
        } else if (i == 35) {
            setMessengerToken(data);
        } else if (i == 36) {
            sendMessageSuccess(data);
        } else if (i == 37) {
            removeContactStatus(data);
        } else if (i == 38) {
            addContactStatus(data);
        } else if (i == 39) {
            blockContactStatus(data);
        } else if (i == 40) {
            pinContactStatus(data);
        } else if (i == 41) {
            clearMessagesStatus(data);
        } else if (i == 42) {
            notifyContactStatus(data);
        } else if (i == 43) {
            removeMessageStatus(data);
        } else if (i == 44) {
            contactSettingsUpdate(data);
        } else if (i == 45) {
            callContactStatus(data);
        } else if (i == 46) {
            newMessage(data);
        } else if (i == 47) {
            updateDialog(data);
        } else if (i == 48) {
            openMessengerChat(data);
        } else if (i == MobilePhoneGetSubIds.RENT_REAL_ESTATE_LIST.getSubId()) {
            initArizonaRentRealEstate(i, data);
        } else if (i == MobilePhoneGetSubIds.RENT_UPDATE.getSubId()) {
            rentUpdate(data);
        } else if (i == MobilePhoneGetSubIds.RENT_LIMIT.getSubId()) {
            rentSetLimits(data);
        } else if (i == MobilePhoneGetSubIds.RENT_ACCESSORY_GET_USER_POSITION.getSubId()) {
            rentAccessoryGetUserPosition(data);
        } else if (i == MobilePhoneGetSubIds.RENT_ACCESSORY_GET_SELECTED_ACCESSORY.getSubId()) {
            rentAccessoryGetSelectItem(data);
        } else if (i == MobilePhoneGetSubIds.RENT_ACCESSORY_GET_LIMIT.getSubId()) {
            rentAccessorySetLimits(data);
        } else if (i == MobilePhoneGetSubIds.RENT_ACCESSORY_WAREHOUSE_COUNT.getSubId()) {
            rentAccessorySetWarehouseCount(data);
        } else if (i == MobilePhoneGetSubIds.RENT_ACCESSORY_GET_FILTER.getSubId()) {
            rentAccessorySetFilter(data);
        } else if (i == MobilePhoneGetSubIds.RENT_ACCESSORY_CHANGE_FOCUS.getSubId()) {
            rentAccessorySetPage(data);
        } else if (i == MobilePhoneGetSubIds.RENT_ACCESSORY_UPDATE_API.getSubId()) {
            rentAccessoryUpdate(data);
        } else if (i == 61) {
            setSpotifyPlaybackState(data);
        } else if (i == 62) {
            setSpotifyRadioStations(data);
        }
    }

    private final void rentAccessoryUpdate(String str) {
        MobileController orCreatePage = HistoryManager.Companion.getOrCreatePage(MobilePhonePage.RENT_ACCESSORY.getId());
        Intrinsics.checkNotNull(orCreatePage, "null cannot be cast to non-null type ru.mrlargha.feature.mobile.presentation.page.rent_accessory.RentAccessoryPage");
        ((RentAccessoryPage) orCreatePage).sendEvent(MobilePhoneGetSubIds.RENT_ACCESSORY_UPDATE_API, str);
    }

    private final void rentAccessorySetPage(String str) {
        MobileController orCreatePage = HistoryManager.Companion.getOrCreatePage(MobilePhonePage.RENT_ACCESSORY.getId());
        Intrinsics.checkNotNull(orCreatePage, "null cannot be cast to non-null type ru.mrlargha.feature.mobile.presentation.page.rent_accessory.RentAccessoryPage");
        ((RentAccessoryPage) orCreatePage).sendEvent(MobilePhoneGetSubIds.RENT_ACCESSORY_CHANGE_FOCUS, str);
    }

    private final void rentAccessorySetFilter(String str) {
        MobileController orCreatePage = HistoryManager.Companion.getOrCreatePage(MobilePhonePage.RENT_ACCESSORY.getId());
        Intrinsics.checkNotNull(orCreatePage, "null cannot be cast to non-null type ru.mrlargha.feature.mobile.presentation.page.rent_accessory.RentAccessoryPage");
        ((RentAccessoryPage) orCreatePage).sendEvent(MobilePhoneGetSubIds.RENT_ACCESSORY_GET_FILTER, str);
    }

    private final void rentAccessorySetWarehouseCount(String str) {
        Integer intOrNull = StringsKt.toIntOrNull(str);
        if (intOrNull != null) {
            getSharedPreferences().edit().putInt("WAREHOUSE_COUNT", intOrNull.intValue()).apply();
            MobileController orCreatePage = HistoryManager.Companion.getOrCreatePage(MobilePhonePage.RENT_ACCESSORY.getId());
            Intrinsics.checkNotNull(orCreatePage, "null cannot be cast to non-null type ru.mrlargha.feature.mobile.presentation.page.rent_accessory.RentAccessoryPage");
            ((RentAccessoryPage) orCreatePage).sendEvent(MobilePhoneGetSubIds.RENT_ACCESSORY_WAREHOUSE_COUNT, str);
        }
    }

    private final void rentAccessorySetLimits(String str) {
        MobileController orCreatePage = HistoryManager.Companion.getOrCreatePage(MobilePhonePage.RENT_ACCESSORY.getId());
        Intrinsics.checkNotNull(orCreatePage, "null cannot be cast to non-null type ru.mrlargha.feature.mobile.presentation.page.rent_accessory.RentAccessoryPage");
        ((RentAccessoryPage) orCreatePage).sendEvent(MobilePhoneGetSubIds.RENT_ACCESSORY_GET_LIMIT, str);
    }

    private final void rentAccessoryGetUserPosition(String str) {
        MobileController orCreatePage = HistoryManager.Companion.getOrCreatePage(MobilePhonePage.RENT_ACCESSORY.getId());
        Intrinsics.checkNotNull(orCreatePage, "null cannot be cast to non-null type ru.mrlargha.feature.mobile.presentation.page.rent_accessory.RentAccessoryPage");
        ((RentAccessoryPage) orCreatePage).sendEvent(MobilePhoneGetSubIds.RENT_ACCESSORY_GET_USER_POSITION, str);
    }

    private final void rentAccessoryGetSelectItem(String str) {
        MobileController orCreatePage = HistoryManager.Companion.getOrCreatePage(MobilePhonePage.RENT_ACCESSORY.getId());
        Intrinsics.checkNotNull(orCreatePage, "null cannot be cast to non-null type ru.mrlargha.feature.mobile.presentation.page.rent_accessory.RentAccessoryPage");
        ((RentAccessoryPage) orCreatePage).sendEvent(MobilePhoneGetSubIds.RENT_ACCESSORY_GET_SELECTED_ACCESSORY, str);
    }

    private final void rentSetLimits(String str) {
        MobileController orCreatePage = HistoryManager.Companion.getOrCreatePage(MobilePhonePage.ARIZONA_RENT_ADD.getId());
        Intrinsics.checkNotNull(orCreatePage, "null cannot be cast to non-null type ru.mrlargha.feature.mobile.presentation.page.rent.ArizonaRentAddPage");
        ((ArizonaRentAddPage) orCreatePage).sendEvent(MobilePhoneGetSubIds.RENT_LIMIT, str);
    }

    private final void initArizonaRentRealEstate(int i, String str) {
        MobileController orCreatePage = HistoryManager.Companion.getOrCreatePage(MobilePhonePage.ARIZONA_RENT_ADD.getId());
        Intrinsics.checkNotNull(orCreatePage, "null cannot be cast to non-null type ru.mrlargha.feature.mobile.presentation.page.rent.ArizonaRentAddPage");
        ((ArizonaRentAddPage) orCreatePage).sendEvent(MobilePhoneGetSubIds.RENT_REAL_ESTATE_LIST, str);
        MobileController orCreatePage2 = HistoryManager.Companion.getOrCreatePage(MobilePhonePage.ARIZONA_RENT.getId());
        Intrinsics.checkNotNull(orCreatePage2, "null cannot be cast to non-null type ru.mrlargha.feature.mobile.presentation.page.rent.ArizonaRentPage");
        ((ArizonaRentPage) orCreatePage2).sendEvent(MobilePhoneGetSubIds.RENT_REAL_ESTATE_LIST, str);
    }

    private final void rentUpdate(String str) {
        MobileController orCreatePage = HistoryManager.Companion.getOrCreatePage(MobilePhonePage.ARIZONA_RENT.getId());
        Intrinsics.checkNotNull(orCreatePage, "null cannot be cast to non-null type ru.mrlargha.feature.mobile.presentation.page.rent.ArizonaRentPage");
        ((ArizonaRentPage) orCreatePage).sendEvent(MobilePhoneGetSubIds.RENT_UPDATE, str);
    }

    private final void openMessengerChat(String str) {
        if (!this.phoneIsOpen) {
            setVisibility(true);
        }
        UserNumber userNumber = (UserNumber) MapperKt.toModel(str, UserNumber.class);
        String string = this.sharedPreferencesMessengerToken.getString("token", "");
        MessengerRetrofitClient.INSTANCE.getApi().getContactInfo(string != null ? string : "", userNumber.getId(), userNumber.getTel()).enqueue(new Callback<ContactApiResponse>() {
            @Override
            public void onResponse(Call<ContactApiResponse> call, Response<ContactApiResponse> response) {
                ContactApiResponse body;
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(response, "response");
                if (!response.isSuccessful() || (body = response.body()) == null) {
                    return;
                }
                HistoryManager.Companion.putParams(body.toModel());
                if (HistoryManager.Companion.getThisPageId() != MobilePhonePage.MESSENGER_CHAT.getId()) {
                    MobileController pageIfExist = HistoryManager.Companion.getPageIfExist(HistoryManager.Companion.getThisPageId());
                    if (pageIfExist != null) {
                        pageIfExist.removePage();
                    }
                    HistoryManager.Companion.getOrCreatePage(MobilePhonePage.MESSENGER_CHAT.getId());
                }
            }

            @Override
            public void onFailure(Call<ContactApiResponse> p0, Throwable p1) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                Intrinsics.checkNotNullParameter(p1, "p1");
                Log.e(Messenger.MESSENGER_PREFS, "onFailure: " + p1);
            }
        });
    }

    private final void updateDialog(String str) {
        MobileController pageIfExist = HistoryManager.Companion.getPageIfExist(MobilePhonePage.MESSENGER_CHAT.getId());
        MessengerChat messengerChat = pageIfExist instanceof MessengerChat ? (MessengerChat) pageIfExist : null;
        MobileController pageIfExist2 = HistoryManager.Companion.getPageIfExist(MobilePhonePage.MESSENGER_APP.getId());
        Messenger messenger = pageIfExist2 instanceof Messenger ? (Messenger) pageIfExist2 : null;
        JSONObject jSONObject = new JSONObject(str);
        if (jSONObject.has(TtmlNode.ATTR_ID)) {
            int i = jSONObject.getInt(TtmlNode.ATTR_ID);
            if (messenger != null) {
                messenger.updateDialog(i);
            }
            if (messengerChat != null) {
                messengerChat.updateDialog(i);
            }
        }
    }

    private final void newMessage(String str) {
        MobileController pageIfExist = HistoryManager.Companion.getPageIfExist(MobilePhonePage.MESSENGER_CHAT.getId());
        MessengerChat messengerChat = pageIfExist instanceof MessengerChat ? (MessengerChat) pageIfExist : null;
        MobileController pageIfExist2 = HistoryManager.Companion.getPageIfExist(MobilePhonePage.MESSENGER_APP.getId());
        Messenger messenger = pageIfExist2 instanceof Messenger ? (Messenger) pageIfExist2 : null;
        JSONObject jSONObject = new JSONObject(str);
        if (jSONObject.has("title")) {
            String string = jSONObject.getString("title");
            int i = jSONObject.getInt(Constants.MessagePayloadKeys.MSGID_SERVER);
            int i2 = jSONObject.getInt("user_id");
            Intrinsics.checkNotNull(string);
            if (string.length() > 0) {
                if (messenger != null) {
                    messenger.onNewMessage(i2, string);
                }
                if (messengerChat != null) {
                    messengerChat.onNewMessage(i2, i, string);
                }
            }
        }
    }

    private final void callContactStatus(String str) {
        MobileController orCreatePage = HistoryManager.Companion.getOrCreatePage(MobilePhonePage.MESSENGER_CHAT.getId());
        Intrinsics.checkNotNull(orCreatePage, "null cannot be cast to non-null type ru.mrlargha.feature.mobile.presentation.page.messenger.MessengerChat");
        MessengerChat messengerChat = (MessengerChat) orCreatePage;
        JSONObject jSONObject = new JSONObject(str);
        if (jSONObject.has("status")) {
            if (jSONObject.getBoolean("status")) {
                messengerChat.callContactStatus();
            } else {
                Toast.makeText(this.activity, "Произошла ошибка", 0).show();
            }
        }
    }

    private final void removeMessageStatus(String str) {
        MobileController orCreatePage = HistoryManager.Companion.getOrCreatePage(MobilePhonePage.MESSENGER_CHAT.getId());
        Intrinsics.checkNotNull(orCreatePage, "null cannot be cast to non-null type ru.mrlargha.feature.mobile.presentation.page.messenger.MessengerChat");
        MessengerChat messengerChat = (MessengerChat) orCreatePage;
        JSONObject jSONObject = new JSONObject(str);
        if (jSONObject.has("status")) {
            if (jSONObject.getBoolean("status")) {
                messengerChat.removeMessageStatus();
            } else {
                Toast.makeText(this.activity, "Произошла ошибка", 0).show();
            }
        }
    }

    private final void notifyContactStatus(String str) {
        MobileController orCreatePage = HistoryManager.Companion.getOrCreatePage(MobilePhonePage.MESSENGER_CHAT.getId());
        Intrinsics.checkNotNull(orCreatePage, "null cannot be cast to non-null type ru.mrlargha.feature.mobile.presentation.page.messenger.MessengerChat");
        MessengerChat messengerChat = (MessengerChat) orCreatePage;
        JSONObject jSONObject = new JSONObject(str);
        if (jSONObject.has("status")) {
            if (jSONObject.getBoolean("status")) {
                messengerChat.notifyContactStatus();
            } else {
                Toast.makeText(this.activity, "Произошла ошибка", 0).show();
            }
        }
    }

    private final void clearMessagesStatus(String str) {
        MobileController orCreatePage = HistoryManager.Companion.getOrCreatePage(MobilePhonePage.MESSENGER_CHAT.getId());
        Intrinsics.checkNotNull(orCreatePage, "null cannot be cast to non-null type ru.mrlargha.feature.mobile.presentation.page.messenger.MessengerChat");
        MessengerChat messengerChat = (MessengerChat) orCreatePage;
        JSONObject jSONObject = new JSONObject(str);
        if (jSONObject.has("status")) {
            if (jSONObject.getBoolean("status")) {
                messengerChat.clearMessagesStatus();
            } else {
                Toast.makeText(this.activity, "Произошла ошибка", 0).show();
            }
        }
    }

    private final void pinContactStatus(String str) {
        MobileController orCreatePage = HistoryManager.Companion.getOrCreatePage(MobilePhonePage.MESSENGER_CHAT.getId());
        Intrinsics.checkNotNull(orCreatePage, "null cannot be cast to non-null type ru.mrlargha.feature.mobile.presentation.page.messenger.MessengerChat");
        MessengerChat messengerChat = (MessengerChat) orCreatePage;
        JSONObject jSONObject = new JSONObject(str);
        if (jSONObject.has("status")) {
            if (jSONObject.getBoolean("status")) {
                messengerChat.pinContactStatus();
            } else {
                Toast.makeText(this.activity, "Произошла ошибка", 0).show();
            }
        }
    }

    private final void blockContactStatus(String str) {
        MobileController orCreatePage = HistoryManager.Companion.getOrCreatePage(MobilePhonePage.MESSENGER_CHAT.getId());
        Intrinsics.checkNotNull(orCreatePage, "null cannot be cast to non-null type ru.mrlargha.feature.mobile.presentation.page.messenger.MessengerChat");
        MessengerChat messengerChat = (MessengerChat) orCreatePage;
        JSONObject jSONObject = new JSONObject(str);
        if (jSONObject.has("status") && jSONObject.getBoolean("status")) {
            messengerChat.blockContact();
        }
    }

    private final void addContactStatus(String str) {
        MobileController pageIfExist = HistoryManager.Companion.getPageIfExist(MobilePhonePage.MESSENGER_APP.getId());
        MessengerChat messengerChat = null;
        Messenger messenger = pageIfExist instanceof Messenger ? (Messenger) pageIfExist : null;
        if (messenger == null) {
            MobileController orCreatePage = HistoryManager.Companion.getOrCreatePage(MobilePhonePage.MESSENGER_CHAT.getId());
            Intrinsics.checkNotNull(orCreatePage, "null cannot be cast to non-null type ru.mrlargha.feature.mobile.presentation.page.messenger.MessengerChat");
            messengerChat = (MessengerChat) orCreatePage;
        }
        JSONObject jSONObject = new JSONObject(str);
        if (jSONObject.has("status") && jSONObject.getBoolean("status")) {
            if (messenger != null) {
                messenger.addContactAction();
            }
            if (messengerChat != null) {
                messengerChat.addContactAction();
            }
        }
    }

    private final void removeContactStatus(String str) {
        MobileController pageIfExist = HistoryManager.Companion.getPageIfExist(MobilePhonePage.MESSENGER_APP.getId());
        MessengerChat messengerChat = null;
        Messenger messenger = pageIfExist instanceof Messenger ? (Messenger) pageIfExist : null;
        if (messenger == null) {
            MobileController orCreatePage = HistoryManager.Companion.getOrCreatePage(MobilePhonePage.MESSENGER_CHAT.getId());
            Intrinsics.checkNotNull(orCreatePage, "null cannot be cast to non-null type ru.mrlargha.feature.mobile.presentation.page.messenger.MessengerChat");
            messengerChat = (MessengerChat) orCreatePage;
        }
        JSONObject jSONObject = new JSONObject(str);
        if (jSONObject.has("status")) {
            if (!jSONObject.getBoolean("status")) {
                Toast.makeText(this.activity, "Произошла ошибка", 0).show();
                return;
            }
            if (messenger != null) {
                messenger.removeContactAction();
            }
            if (messengerChat != null) {
                messengerChat.removeContactAction();
            }
        }
    }

    private final void sendMessageSuccess(String str) {
        JSONObject jSONObject = new JSONObject(str);
        if (jSONObject.has("status")) {
            if (jSONObject.getBoolean("status")) {
                MobileController orCreatePage = HistoryManager.Companion.getOrCreatePage(MobilePhonePage.MESSENGER_CHAT.getId());
                MessengerChat messengerChat = orCreatePage instanceof MessengerChat ? (MessengerChat) orCreatePage : null;
                if (messengerChat != null) {
                    messengerChat.sendMessageSuccess();
                    return;
                }
                return;
            }
            Toast.makeText(this.activity, "Произошла ошибка", 0).show();
        }
    }

    private final void setMessengerToken(String str) {
        Integer history = HistoryManager.Companion.getHistory();
        int id = MobilePhonePage.MESSENGER_APP.getId();
        if (history == null || history.intValue() != id) {
            Integer history2 = HistoryManager.Companion.getHistory();
            int id2 = MobilePhonePage.MESSENGER_CHAT.getId();
            if (history2 == null || history2.intValue() != id2) {
                return;
            }
        }
        MobileController orCreatePage = HistoryManager.Companion.getOrCreatePage(MobilePhonePage.MESSENGER_APP.getId());
        Intrinsics.checkNotNull(orCreatePage, "null cannot be cast to non-null type ru.mrlargha.feature.mobile.presentation.page.messenger.Messenger");
        Messenger messenger = (Messenger) orCreatePage;
        MobileController pageIfExist = HistoryManager.Companion.getPageIfExist(MobilePhonePage.MESSENGER_CHAT.getId());
        MessengerChat messengerChat = pageIfExist instanceof MessengerChat ? (MessengerChat) pageIfExist : null;
        JSONObject jSONObject = new JSONObject(str);
        if (jSONObject.has("token")) {
            String string = jSONObject.getString("token");
            Intrinsics.checkNotNull(string);
            messenger.addToken(string);
            if (messengerChat != null) {
                messengerChat.updateToken(string);
                return;
            }
            return;
        }
        Toast.makeText(this.activity, "Ошибка авторизации, попробуйте позже", 0).show();
        HistoryManager.Companion.previousPage();
    }

    private final void contactSettingsUpdate(String str) {
        MapperKt.toModel(str, ContactModel.class);
        MobileController orCreatePage = HistoryManager.Companion.getOrCreatePage(MobilePhonePage.MESSENGER_APP.getId());
        Intrinsics.checkNotNull(orCreatePage, "null cannot be cast to non-null type ru.mrlargha.feature.mobile.presentation.page.messenger.Messenger");
        ((Messenger) orCreatePage).contactSettingsUpdate();
    }

    private final void showScreenByID(int i) {
        if (!this.phoneIsOpen) {
            this.sendFrontedMessage.clickedWrapper(8, 1, -1);
        } else if (i == MobilePhoneScreenIds.MENU_ID_MENU.getId()) {
            HistoryManager.Companion.getOrCreatePage(MobilePhonePage.MAIN_PAGE.getId());
        } else if (i == MobilePhoneScreenIds.MENU_ID_HELP.getId()) {
            sendRequest(1);
        } else if (i == MobilePhoneScreenIds.MENU_ID_QUEST.getId()) {
            sendRequest(2);
        } else if (i == MobilePhoneScreenIds.MENU_ID_REPORT.getId()) {
            sendRequest(3);
        } else if (i == MobilePhoneScreenIds.MENU_ID_AZPOTIFY.getId()) {
            sendRequest(4);
            MobileController pageIfExist = HistoryManager.Companion.getPageIfExist(MobilePhonePage.MAIN_PAGE.getId());
            if (pageIfExist != null) {
                pageIfExist.removePage();
            }
            HistoryManager.Companion.getOrCreatePage(MobilePhonePage.SPOTIFY_PAGE.getId()).renderPage();
        } else if (i == MobilePhoneScreenIds.MENU_ID_DRIVER.getId()) {
            sendRequest(5);
            MobileController pageIfExist2 = HistoryManager.Companion.getPageIfExist(MobilePhonePage.MAIN_PAGE.getId());
            if (pageIfExist2 != null) {
                pageIfExist2.removePage();
            }
        } else if (i == MobilePhoneScreenIds.MENU_ID_UBER.getId()) {
            sendRequest(6);
        } else if (i == MobilePhoneScreenIds.MENU_ID_GPS.getId()) {
            sendRequest(7);
        } else if (i == MobilePhoneScreenIds.MENU_ID_SETTING.getId()) {
            sendRequest(8);
        } else if (i == MobilePhoneScreenIds.MENU_ID_CALL.getId()) {
            sendRequest(9);
            MobileController pageIfExist3 = HistoryManager.Companion.getPageIfExist(MobilePhonePage.MAIN_PAGE.getId());
            if (pageIfExist3 != null) {
                pageIfExist3.removePage();
            }
            HistoryManager.Companion.getOrCreatePage(MobilePhonePage.CALL_TYPE_PAGE.getId());
        } else if (i == MobilePhoneScreenIds.MENU_ID_SMS.getId()) {
            sendRequest(10);
            if (HistoryManager.Companion.getThisPageId() != MobilePhonePage.MESSENGER_APP.getId()) {
                MobileController pageIfExist4 = HistoryManager.Companion.getPageIfExist(HistoryManager.Companion.getThisPageId());
                if (pageIfExist4 != null) {
                    pageIfExist4.removePage();
                }
                HistoryManager.Companion.getOrCreatePage(MobilePhonePage.MESSENGER_APP.getId());
            }
        } else if (i == MobilePhoneScreenIds.MENU_ID_CONTACT.getId()) {
            sendRequest(11);
        } else if (i == MobilePhoneScreenIds.MENU_ID_REWARD.getId()) {
            sendRequest(12);
        } else if (i == MobilePhoneScreenIds.MENU_ID_SHOP.getId()) {
            sendRequest(13);
        } else if (i == MobilePhoneScreenIds.MENU_ID_BLOCKCHAIN.getId()) {
            sendRequest(14);
        } else if (i == MobilePhoneScreenIds.MENU_ID_MED.getId()) {
            sendRequest(15);
        } else if (i == MobilePhoneScreenIds.MENU_ID_PASS.getId()) {
            sendRequest(16);
        } else if (i == MobilePhoneScreenIds.MENU_ID_ANIM.getId()) {
            sendRequest(17);
        } else if (i == MobilePhoneScreenIds.MENU_ID_MYFAMILY.getId()) {
            sendRequest(18);
        } else if (i == MobilePhoneScreenIds.MENU_ID_YOUTUBE.getId()) {
            sendRequest(19);
        } else if (i == MobilePhoneScreenIds.MENU_ID_BIZ.getId()) {
            sendRequest(20);
        } else if (i == MobilePhoneScreenIds.MENU_ID_CARS.getId()) {
            sendRequest(21);
        } else if (i == MobilePhoneScreenIds.MENU_ID_HOUSE.getId()) {
            sendRequest(22);
        } else if (i == MobilePhoneScreenIds.MENU_ID_BANKING.getId()) {
            sendRequest(23);
        } else if (i == MobilePhoneScreenIds.MENU_ID_BILBOARD.getId()) {
            sendRequest(24);
        } else if (i == MobilePhoneScreenIds.MENU_ID_GALERY.getId()) {
            sendRequest(25);
        } else if (i == MobilePhoneScreenIds.MENU_ID_MUSIC.getId()) {
            sendRequest(26);
        } else if (i == MobilePhoneScreenIds.MENU_ID_COP_CHASE.getId()) {
            sendRequest(27);
        } else if (i == MobilePhoneScreenIds.MENU_ID_SOBES_DRIVER.getId()) {
            sendRequest(28);
        } else if (i == MobilePhoneScreenIds.MENU_ID_PROPERTY_WAR.getId()) {
            sendRequest(29);
        } else if (i == MobilePhoneScreenIds.MENU_ID_SELFIE_CAMERA.getId()) {
            sendRequest(30);
        } else if (i == MobilePhoneScreenIds.MENU_ID_PHONE_NUMBER_LIST.getId()) {
            sendRequest(31);
        } else if (i == MobilePhoneScreenIds.MENU_ID_PHONE_NICKNAME.getId()) {
            sendRequest(32);
        } else if (i == MobilePhoneScreenIds.MENU_ID_PHONE_CALENDAR.getId()) {
            sendRequest(33);
        } else if (i == MobilePhoneScreenIds.MENU_ID_PHONE_MARKETPLACE.getId()) {
            sendRequest(34);
        } else if (i == MobilePhoneScreenIds.MENU_ID_PHONE_STORAGE.getId()) {
            sendRequest(35);
        } else if (i == MobilePhoneScreenIds.MENU_ID_ARIZONA_RENT.getId()) {
            MobileController pageIfExist5 = HistoryManager.Companion.getPageIfExist(MobilePhonePage.MAIN_PAGE.getId());
            if (pageIfExist5 != null) {
                pageIfExist5.removePage();
            }
            MobileController orCreatePage = HistoryManager.Companion.getOrCreatePage(MobilePhonePage.ARIZONA_RENT_ADD.getId());
            Intrinsics.checkNotNull(orCreatePage, "null cannot be cast to non-null type ru.mrlargha.feature.mobile.presentation.MobilePage");
            ((MobilePage) orCreatePage).hidePage();
            HistoryManager.Companion.getOrCreatePage(MobilePhonePage.ARIZONA_RENT.getId()).renderPage();
        } else if (i == MobilePhoneScreenIds.MENU_ID_ARIZONA_RENT_ADD.getId()) {
            MobileController pageIfExist6 = HistoryManager.Companion.getPageIfExist(MobilePhonePage.MAIN_PAGE.getId());
            if (pageIfExist6 != null) {
                pageIfExist6.removePage();
            }
            MobileController orCreatePage2 = HistoryManager.Companion.getOrCreatePage(MobilePhonePage.ARIZONA_RENT.getId());
            Intrinsics.checkNotNull(orCreatePage2, "null cannot be cast to non-null type ru.mrlargha.feature.mobile.presentation.MobilePage");
            ((MobilePage) orCreatePage2).hidePage();
            HistoryManager.Companion.getOrCreatePage(MobilePhonePage.ARIZONA_RENT_ADD.getId()).renderPage();
        } else if (i == MobilePhoneScreenIds.RENT_ACCESSORY.getId()) {
            MobileController pageIfExist7 = HistoryManager.Companion.getPageIfExist(MobilePhonePage.MAIN_PAGE.getId());
            if (pageIfExist7 != null) {
                pageIfExist7.removePage();
            }
            HistoryManager.Companion.getOrCreatePage(MobilePhonePage.RENT_ACCESSORY.getId()).renderPage();
            this.openReadyApp = MobilePhonePage.RENT_ACCESSORY;
        }
    }

    private final void sendRequest(int i) {
        this.sendFrontedMessage.clickedWrapper(UIElementID.ARIZONA_MOBILE_PHONE.getId(), i, 0);
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lru/mrlargha/arizonaui/mobile/presentation/MobilePhone$Spawner;", "Lru/mrlargha/commonui/core/UIElementAbstractSpawner;", "<init>", "()V", "create", "Lru/mrlargha/commonui/core/SAMPUIElement;", "targetActivity", "Landroid/app/Activity;", "backendID", "", "correctIds", "", "Lru/mrlargha/commonui/core/UIElementID;", "getCorrectIds", "()Ljava/util/Set;", "mobile"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Spawner extends UIElementAbstractSpawner {
        private final Set<UIElementID> correctIds = SetsKt.setOf(UIElementID.ARIZONA_MOBILE_PHONE);

        @Override
        public SAMPUIElement create(Activity targetActivity, int i) {
            Intrinsics.checkNotNullParameter(targetActivity, "targetActivity");
            return new MobilePhone(targetActivity, i);
        }

        @Override
        public Set<UIElementID> getCorrectIds() {
            return this.correctIds;
        }
    }

    @Override
    public void removePage() {
        this.mobilePhone.removeAllViews();
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lru/mrlargha/arizonaui/mobile/presentation/MobilePhone$Companion;", "", "<init>", "()V", "SPOTIFY_TAG", "", "SPOTIFY_INIT_RETRY_MS", "", "SPOTIFY_INIT_MAX_ATTEMPTS", "", "mobile"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

package ru.mrlargha.feature.mobile.presentation.page.spotify;

import android.app.Activity;
import android.content.Context;
import android.os.CountDownTimer;
import android.os.SystemClock;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.arizonagames.feature.arizona.newyearmail.ui.MailCardAdapter;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import ru.mrlargha.arizonaui.mobile.presentation.MobilePhone;
import ru.mrlargha.commonui.core.IBackendNotifier;
import ru.mrlargha.commonui.core.UIElementID;
import ru.mrlargha.commonui.elements.keyboard.customKeyboard.KeyboardEditText;
import ru.mrlargha.commonui.utils.ConverterKt;
import ru.mrlargha.commonui.utils.ui.ArizonaRetrofit;
import ru.mrlargha.feature.mobile.R;
import ru.mrlargha.feature.mobile.databinding.MobilePhoneBinding;
import ru.mrlargha.feature.mobile.databinding.MobilePhoneSpotifyPageBinding;
import ru.mrlargha.feature.mobile.domain.enums.MobilePhonePage;
import ru.mrlargha.feature.mobile.presentation.HistoryManager;
import ru.mrlargha.feature.mobile.presentation.MobileController;
import ru.mrlargha.feature.mobile.presentation.page.spotify.SpotifyGenreAdapter;
import ru.mrlargha.feature.mobile.presentation.page.spotify.SpotifyTrackListAdapter;
import ru.mrlargha.feature.mobile.presentation.page.spotify.api.SpotifyApi;
import ru.mrlargha.feature.mobile.presentation.page.spotify.api.obj.ArizonaSpotifyTrackResponse;
import ru.mrlargha.feature.mobile.presentation.page.spotify.api.obj.SpotifyTrackPage;
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 f2\u00020\u0001:\u0002efB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020\u0012H\u0002J\b\u0010?\u001a\u00020=H\u0002J\u0014\u0010@\u001a\u00020=2\f\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00120*J\u0014\u0010B\u001a\u00020=2\f\u0010C\u001a\b\u0012\u0004\u0012\u00020+0*J\b\u0010D\u001a\u00020\"H\u0002J \u0010E\u001a\u00020=2\u0018\u0010F\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0G0*J\u000e\u0010H\u001a\b\u0012\u0004\u0012\u00020I0*H\u0002J\u0010\u0010J\u001a\u00020=2\u0006\u0010K\u001a\u00020\u001aH\u0002J\b\u0010L\u001a\u00020=H\u0002J*\u0010M\u001a\u00020=2\u0006\u0010K\u001a\u00020\u001a2\u0018\u0010N\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d0\u001cH\u0002J\b\u0010O\u001a\u00020=H\u0002J\b\u0010P\u001a\u00020=H\u0002J\b\u0010Q\u001a\u00020=H\u0002J\b\u0010R\u001a\u00020=H\u0002J\u000e\u0010S\u001a\u00020=2\u0006\u0010T\u001a\u00020\u0018J\b\u0010U\u001a\u00020=H\u0002J \u0010V\u001a\u00020=2\u0006\u0010W\u001a\u00020X2\u0006\u0010Y\u001a\u00020\u00182\u0006\u0010Z\u001a\u00020\u0012H\u0002J\u0010\u0010[\u001a\u00020\u001a2\u0006\u0010\\\u001a\u00020\u0012H\u0002J\u0018\u0010]\u001a\u00020=2\u0006\u0010^\u001a\u00020\u00122\u0006\u0010_\u001a\u00020\u0012H\u0002J\u0006\u0010`\u001a\u00020=J\u000e\u0010a\u001a\u00020=2\u0006\u0010b\u001a\u00020$J\b\u0010c\u001a\u00020=H\u0016J\b\u0010d\u001a\u00020=H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u001b\u001a\u0016\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010)\u001a\b\u0012\u0004\u0012\u00020+0*X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020-X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u00100\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0004\n\u0002\u00101R\u000e\u00102\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u000205X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u00106\u001a\u000207¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u000e\u0010:\u001a\u00020;X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006g"}, d2 = {"Lru/mrlargha/feature/mobile/presentation/page/spotify/SpotifyPage;", "Lru/mrlargha/feature/mobile/presentation/MobileController;", "<init>", "()V", "mobilePhone", "Lru/mrlargha/arizonaui/mobile/presentation/MobilePhone;", "mobileContext", "Landroid/app/Activity;", "phoneBinding", "Lru/mrlargha/feature/mobile/databinding/MobilePhoneBinding;", "sendFrontedMessage", "Lru/mrlargha/commonui/core/IBackendNotifier;", "spotifyPage", "Landroidx/constraintlayout/widget/ConstraintLayout;", "spotifyPageBinding", "Lru/mrlargha/feature/mobile/databinding/MobilePhoneSpotifyPageBinding;", "stateMachine", "", "", "spotifyGenreAdapter", "Lru/mrlargha/feature/mobile/presentation/page/spotify/SpotifyGenreAdapter;", "spotifyTrackListAdapter", "Lru/mrlargha/feature/mobile/presentation/page/spotify/SpotifyTrackListAdapter;", "snapshot", "Lru/mrlargha/feature/mobile/presentation/page/spotify/SpotifyPlaybackSnapshot;", "listGenre", "", "listLoader", "Lkotlin/Function1;", "Lretrofit2/Call;", "Lru/mrlargha/feature/mobile/presentation/page/spotify/api/obj/SpotifyTrackPage;", "listPage", "listLastPage", "listVersion", "", "listLoading", "", "listToken", "listReloadedFor", "snapshotAppliedAt", "isShown", "radioStations", "", "Lru/mrlargha/feature/mobile/presentation/page/spotify/SpotifyRadioStation;", MailCardAdapter.PAYLOAD_TIMER, "Landroid/os/CountDownTimer;", "playbackGeneration", "isSeeking", "seekTrackId", "Ljava/lang/Integer;", "isAppInitSent", "searchQuery", "searchRunnable", "Ljava/lang/Runnable;", "client", "Lru/mrlargha/commonui/utils/ui/ArizonaRetrofit;", "getClient", "()Lru/mrlargha/commonui/utils/ui/ArizonaRetrofit;", "api", "Lru/mrlargha/feature/mobile/presentation/page/spotify/api/SpotifyApi;", "spotifyState", "", "stateId", "hideAllDynamicView", "initFavorite", "favoriteList", "setRadioStations", "stations", "catalogVersion", "setGenres", "genres", "Lkotlin/Pair;", "radioRows", "Lru/mrlargha/feature/mobile/presentation/page/spotify/api/obj/ArizonaSpotifyTrackResponse;", "openGenre", "genre", "reopenList", "openList", "loader", "runSearch", "closeList", "loadNextPage", "updateCarPlayIcon", "applyPlaybackState", "next", "showLive", "renderTrack", SpotifyTrackInfo.KIND_TRACK, "Lru/mrlargha/feature/mobile/presentation/page/spotify/SpotifyTrackInfo;", RemoteConfigConstants.ResponseFieldKey.STATE, "generation", "formatTime", "seconds", "showProgress", "position", TypedValues.TransitionType.S_DURATION, "onCovered", "playerInfoVisible", "isPlayerInfoVisible", "renderPage", "removePage", "SpotifyState", "Companion", "mobile"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class SpotifyPage implements MobileController {
    private static final String CATEGORY_SEARCH = "search";
    private static final String CATEGORY_SEARCH_LIST = "";
    private static final int MAX_SEARCH_LENGTH = 64;
    private static final int MIN_SEARCH_LENGTH = 3;
    private static final int PAGE_SIZE = 20;
    private static final String RADIO_ARTIST = "Радио";
    private static final long SEARCH_DELAY_MS = 300;
    private static final long SEEK_CONFIRM_MS = 1000;
    private final SpotifyApi api;
    private final ArizonaRetrofit client;
    private boolean isAppInitSent;
    private boolean isSeeking;
    private boolean isShown;
    private String listGenre;
    private int listLastPage;
    private Function1<? super Integer, ? extends Call<SpotifyTrackPage>> listLoader;
    private boolean listLoading;
    private int listPage;
    private long listReloadedFor;
    private int listToken;
    private long listVersion;
    private final Activity mobileContext;
    private final MobilePhone mobilePhone;
    private final MobilePhoneBinding phoneBinding;
    private int playbackGeneration;
    private List<SpotifyRadioStation> radioStations;
    private String searchQuery;
    private final Runnable searchRunnable;
    private Integer seekTrackId;
    private final IBackendNotifier sendFrontedMessage;
    private SpotifyPlaybackSnapshot snapshot;
    private long snapshotAppliedAt;
    private final SpotifyGenreAdapter spotifyGenreAdapter;
    private final ConstraintLayout spotifyPage;
    private final MobilePhoneSpotifyPageBinding spotifyPageBinding;
    private final SpotifyTrackListAdapter spotifyTrackListAdapter;
    private final List<Integer> stateMachine;
    private CountDownTimer timer;
    public static final Companion Companion = new Companion(null);
    private static final String GENRE_TOP = "top";
    private static final String GENRE_RADIO = "radio";
    private static final String GENRE_FAVORITES = "favorites";
    private static final Map<String, Integer> mapImage = MapsKt.mapOf(TuplesKt.to(GENRE_TOP, Integer.valueOf(R.drawable.horizontal_refresh)), TuplesKt.to("pop", Integer.valueOf(R.drawable.spotify_pop_ic)), TuplesKt.to("rock", Integer.valueOf(R.drawable.spotify_rock_icon)), TuplesKt.to("indie", Integer.valueOf(R.drawable.spotify_indi_icon)), TuplesKt.to("jazz", Integer.valueOf(R.drawable.spotify_jazz_icon)), TuplesKt.to("rnb", Integer.valueOf(R.drawable.spotify_rnb_icon)), TuplesKt.to("chanson", Integer.valueOf(R.drawable.spotify_chanson_icon)), TuplesKt.to("rap", Integer.valueOf(R.drawable.spotify_rap_icon)), TuplesKt.to("electronic", Integer.valueOf(R.drawable.spotify_electronic_icon)), TuplesKt.to("classic", Integer.valueOf(R.drawable.spotify_classic_icon)), TuplesKt.to("delorenzy", Integer.valueOf(R.drawable.spotify_delorenzy_icon)), TuplesKt.to("phonk", Integer.valueOf(R.drawable.spotify_phonk_icon)), TuplesKt.to("nfs", Integer.valueOf(R.drawable.spotify_nfs_icon)), TuplesKt.to(GENRE_RADIO, Integer.valueOf(R.drawable.spotify_radio_icon)), TuplesKt.to(GENRE_FAVORITES, Integer.valueOf(R.drawable.spotify_favorites_icon)));

    public SpotifyPage() {
        MobileController orCreatePage = HistoryManager.Companion.getOrCreatePage(MobilePhonePage.MOBILE_PHONE_PAGE.getId());
        Intrinsics.checkNotNull(orCreatePage, "null cannot be cast to non-null type ru.mrlargha.arizonaui.mobile.presentation.MobilePhone");
        MobilePhone mobilePhone = (MobilePhone) orCreatePage;
        this.mobilePhone = mobilePhone;
        Activity context = mobilePhone.getContext();
        this.mobileContext = context;
        MobilePhoneBinding binding = mobilePhone.getBinding();
        this.phoneBinding = binding;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type ru.mrlargha.commonui.core.IBackendNotifier");
        this.sendFrontedMessage = (IBackendNotifier) context;
        View inflate = context.getLayoutInflater().inflate(R.layout.mobile_phone_spotify_page, (ViewGroup) null);
        Intrinsics.checkNotNull(inflate, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        ConstraintLayout constraintLayout = (ConstraintLayout) inflate;
        this.spotifyPage = constraintLayout;
        final MobilePhoneSpotifyPageBinding bind = MobilePhoneSpotifyPageBinding.bind(constraintLayout);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.spotifyPageBinding = bind;
        List<Integer> mutableListOf = CollectionsKt.mutableListOf(Integer.valueOf(SpotifyState.INIT.getStateId()));
        this.stateMachine = mutableListOf;
        SpotifyGenreAdapter spotifyGenreAdapter = new SpotifyGenreAdapter();
        this.spotifyGenreAdapter = spotifyGenreAdapter;
        SpotifyTrackListAdapter spotifyTrackListAdapter = new SpotifyTrackListAdapter();
        this.spotifyTrackListAdapter = spotifyTrackListAdapter;
        this.listGenre = "";
        this.listLastPage = 1;
        this.radioStations = CollectionsKt.emptyList();
        this.searchQuery = "";
        this.searchRunnable = new Runnable() {
            @Override
            public final void run() {
                SpotifyPage.this.runSearch();
            }
        };
        Context context2 = binding.phoneCaseContainer.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        ArizonaRetrofit arizonaRetrofit = new ArizonaRetrofit(context2, UIElementID.ARIZONA_MOBILE_PHONE.getId());
        this.client = arizonaRetrofit;
        this.api = (SpotifyApi) ArizonaRetrofit.create$default(arizonaRetrofit, SpotifyApi.class, false, null, null, 14, null);
        HistoryManager.Companion.push(MobilePhonePage.SPOTIFY_PAGE.getId());
        constraintLayout.setVisibility(8);
        binding.phoneBackground.setBackground(ContextCompat.getDrawable(context, R.drawable.spotify_bg));
        bind.mpSpotifyPage.setLayoutParams(new ConstraintLayout.LayoutParams(-1, -1));
        binding.phoneCaseContainer.addView(bind.mpSpotifyPage);
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.clone(binding.phoneCaseContainer);
        constraintSet.connect(bind.mpSpotifyPage.getId(), 1, binding.phoneCaseContainer.getId(), 1);
        constraintSet.connect(bind.mpSpotifyPage.getId(), 2, binding.phoneCaseContainer.getId(), 2);
        constraintSet.connect(bind.mpSpotifyPage.getId(), 3, binding.phoneTopBarContainer.getId(), 4);
        constraintSet.applyTo(binding.phoneCaseContainer);
        playerInfoVisible(false);
        bind.mpSpotifySeekBar.setVisibility(8);
        bind.mpSpotifyPlay.setVisibility(8);
        bind.mpSpotifyPrev.setVisibility(8);
        bind.mpSpotifyNext.setVisibility(8);
        bind.mpSpotifyTracklist.setLayoutManager(new GridLayoutManager((Context) context, 3, 1, false));
        bind.mpSpotifyTracklist.setAdapter(spotifyGenreAdapter);
        bind.spotifyTrackList.setAdapter(spotifyTrackListAdapter);
        bind.spotifyTrackList.setLayoutManager(new LinearLayoutManager(context, 1, false));
        bind.mpSpotifyBackArrow.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                SpotifyPage.lambda$0$0(SpotifyPage.this, view);
            }
        });
        bind.mpSpotifyLogoBackArrow.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                SpotifyPage.lambda$0$1(SpotifyPage.this, view);
            }
        });
        bind.mpSpotifySearchInput.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override
            public void afterTextChanged(Editable editable) {
                Runnable runnable;
                Runnable runnable2;
                KeyboardEditText keyboardEditText = MobilePhoneSpotifyPageBinding.this.mpSpotifySearchInput;
                runnable = this.searchRunnable;
                keyboardEditText.removeCallbacks(runnable);
                KeyboardEditText keyboardEditText2 = MobilePhoneSpotifyPageBinding.this.mpSpotifySearchInput;
                runnable2 = this.searchRunnable;
                keyboardEditText2.postDelayed(runnable2, 300L);
            }
        });
        bind.mpSpotifySearchInput.setOnEditorActionListener(new TextView.OnEditorActionListener() {
            @Override
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return SpotifyPage.lambda$0$2(SpotifyPage.this, textView, i, keyEvent);
            }
        });
        bind.mpSpotifySearchClose.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                SpotifyPage.lambda$0$3(MobilePhoneSpotifyPageBinding.this, view);
            }
        });
        bind.mpSpotifyPlay.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                SpotifyPage.lambda$0$4(SpotifyPage.this, view);
            }
        });
        bind.mpSpotifyNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                SpotifyPage.this.sendFrontedMessage.clickedWrapper(UIElementID.ARIZONA_MOBILE_PHONE.getId(), 0, 57);
            }
        });
        bind.mpSpotifyPrev.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                SpotifyPage.this.sendFrontedMessage.clickedWrapper(UIElementID.ARIZONA_MOBILE_PHONE.getId(), 0, 58);
            }
        });
        spotifyTrackListAdapter.setOnFavoriteClickListener(new SpotifyTrackListAdapter.OnFavoriteClickListener() {
            @Override
            public void callback(int i, boolean z) {
                SpotifyPage spotifyPage = SpotifyPage.this;
                if (z) {
                    spotifyPage.sendFrontedMessage.clickedWrapper(UIElementID.ARIZONA_MOBILE_PHONE.getId(), i, 20);
                } else {
                    spotifyPage.sendFrontedMessage.clickedWrapper(UIElementID.ARIZONA_MOBILE_PHONE.getId(), i, 19);
                }
            }
        });
        bind.mpSpotifySeekBar.setOnSeekBarChangeListener(new SpotifyPage$1$10(this));
        spotifyGenreAdapter.setOnGenreClickListener(new SpotifyGenreAdapter.OnGenreClickListener() {
            @Override
            public void callback(String genre) {
                Intrinsics.checkNotNullParameter(genre, "genre");
                SpotifyPage.this.openGenre(genre);
                SpotifyPage.this.stateMachine.set(0, Integer.valueOf(SpotifyState.CATEGORY_TRACK_LIST.getStateId()));
                SpotifyPage spotifyPage = SpotifyPage.this;
                spotifyPage.spotifyState(((Number) spotifyPage.stateMachine.get(0)).intValue());
                MobilePhoneSpotifyPageBinding mobilePhoneSpotifyPageBinding = SpotifyPage.this.spotifyPageBinding;
                SpotifyPage spotifyPage2 = SpotifyPage.this;
                TextView textView = mobilePhoneSpotifyPageBinding.mpSpotifyLogoTitle;
                String title = spotifyPage2.spotifyGenreAdapter.getTitle(genre);
                textView.setText(title != null ? title : genre);
                AppCompatImageView appCompatImageView = mobilePhoneSpotifyPageBinding.mpSpotifyLogoImg;
                Activity activity = spotifyPage2.mobileContext;
                Integer num = SpotifyPage.Companion.getMapImage().get(genre);
                appCompatImageView.setImageDrawable(ContextCompat.getDrawable(activity, num != null ? num.intValue() : R.drawable.spotify_logo));
            }
        });
        spotifyTrackListAdapter.setOnPlayTrackClickListener(new SpotifyTrackListAdapter.OnPlayTrackClickListener() {
            @Override
            public void callback(int i, boolean z) {
                SpotifyPlaybackSnapshot spotifyPlaybackSnapshot = SpotifyPage.this.snapshot;
                if (spotifyPlaybackSnapshot != null && spotifyPlaybackSnapshot.isVenue()) {
                    IBackendNotifier iBackendNotifier = SpotifyPage.this.sendFrontedMessage;
                    int id = UIElementID.ARIZONA_MOBILE_PHONE.getId();
                    byte[] bytes = String.valueOf(i).getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    iBackendNotifier.clickedWrapper(id, i, 59, bytes);
                    return;
                }
                if (!z) {
                    if ((spotifyPlaybackSnapshot != null ? spotifyPlaybackSnapshot.getTrack() : null) != null) {
                        if (spotifyPlaybackSnapshot.getCanPause()) {
                            SpotifyPage.this.sendFrontedMessage.clickedWrapper(UIElementID.ARIZONA_MOBILE_PHONE.getId(), 0, spotifyPlaybackSnapshot.isPlaying() ? 18 : 56);
                            return;
                        }
                        return;
                    }
                }
                if (spotifyPlaybackSnapshot == null || spotifyPlaybackSnapshot.getCanPlay()) {
                    String str = SpotifyPage.this.listGenre;
                    if (str.length() == 0) {
                        str = "search";
                    }
                    IBackendNotifier iBackendNotifier2 = SpotifyPage.this.sendFrontedMessage;
                    int id2 = UIElementID.ARIZONA_MOBILE_PHONE.getId();
                    byte[] bytes2 = (i + StringUtils.COMMA + str).getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                    iBackendNotifier2.clickedWrapper(id2, 0, 17, bytes2);
                }
            }
        });
        bind.spotifyTrackList.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                if (i2 <= 0 || recyclerView.canScrollVertically(1)) {
                    return;
                }
                SpotifyPage.this.loadNextPage();
            }
        });
        spotifyState(mutableListOf.get(0).intValue());
    }

    public final ArizonaRetrofit getClient() {
        return this.client;
    }

    static final void lambda$0$0(SpotifyPage spotifyPage, View view) {
        if (spotifyPage.stateMachine.get(0).intValue() != SpotifyState.INIT.getStateId()) {
            spotifyPage.stateMachine.set(0, Integer.valueOf(SpotifyState.INIT.getStateId()));
            spotifyPage.spotifyState(spotifyPage.stateMachine.get(0).intValue());
        }
    }

    static final void lambda$0$1(SpotifyPage spotifyPage, View view) {
        if (spotifyPage.stateMachine.get(0).intValue() != SpotifyState.INIT.getStateId()) {
            spotifyPage.stateMachine.set(0, Integer.valueOf(SpotifyState.INIT.getStateId()));
            spotifyPage.spotifyState(spotifyPage.stateMachine.get(0).intValue());
        }
    }

    static final boolean lambda$0$2(SpotifyPage spotifyPage, TextView textView, int i, KeyEvent keyEvent) {
        spotifyPage.runSearch();
        return false;
    }

    static final void lambda$0$3(MobilePhoneSpotifyPageBinding mobilePhoneSpotifyPageBinding, View view) {
        Editable text = mobilePhoneSpotifyPageBinding.mpSpotifySearchInput.getText();
        if (text != null) {
            text.clear();
        }
    }

    static final void lambda$0$4(SpotifyPage spotifyPage, View view) {
        SpotifyPlaybackSnapshot spotifyPlaybackSnapshot = spotifyPage.snapshot;
        if (spotifyPlaybackSnapshot == null || spotifyPlaybackSnapshot.getTrack() == null || !spotifyPlaybackSnapshot.getCanPause()) {
            return;
        }
        spotifyPage.sendFrontedMessage.clickedWrapper(UIElementID.ARIZONA_MOBILE_PHONE.getId(), 0, spotifyPlaybackSnapshot.isPlaying() ? 18 : 56);
    }

    public final void spotifyState(int i) {
        hideAllDynamicView();
        if (i == SpotifyState.INIT.getStateId()) {
            closeList();
            MobilePhoneSpotifyPageBinding mobilePhoneSpotifyPageBinding = this.spotifyPageBinding;
            TextView textView = mobilePhoneSpotifyPageBinding.mpSpotifyLogoTitle;
            SpotifyPlaybackSnapshot spotifyPlaybackSnapshot = this.snapshot;
            textView.setText((spotifyPlaybackSnapshot == null || (r4 = spotifyPlaybackSnapshot.getLabel()) == null) ? "azpotify" : "azpotify");
            mobilePhoneSpotifyPageBinding.mpSpotifyLogoContainer.setVisibility(0);
            mobilePhoneSpotifyPageBinding.mpSpotifyZoom.setVisibility(0);
            mobilePhoneSpotifyPageBinding.mpSpotifyTitle.setVisibility(0);
            mobilePhoneSpotifyPageBinding.mpSpotifyTracklist.setVisibility(0);
            ViewGroup.LayoutParams layoutParams = mobilePhoneSpotifyPageBinding.mpSpotifyHeader.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = ConverterKt.dpToPx(16, this.mobileContext);
            mobilePhoneSpotifyPageBinding.mpSpotifyTracklist.setVisibility(0);
            if (mobilePhoneSpotifyPageBinding.mpSpotifyTracklist.getLayoutManager() == null) {
                mobilePhoneSpotifyPageBinding.mpSpotifyTracklist.setLayoutManager(new GridLayoutManager((Context) this.mobileContext, 3, 1, false));
                mobilePhoneSpotifyPageBinding.mpSpotifyTracklist.setAdapter(this.spotifyGenreAdapter);
            }
            mobilePhoneSpotifyPageBinding.mpSpotifyZoom.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    SpotifyPage.spotifyState$lambda$0$0(SpotifyPage.this, view);
                }
            });
        } else if (i == SpotifyState.SEARCH.getStateId()) {
            MobilePhoneSpotifyPageBinding mobilePhoneSpotifyPageBinding2 = this.spotifyPageBinding;
            mobilePhoneSpotifyPageBinding2.mpSpotifyBack.setVisibility(0);
            mobilePhoneSpotifyPageBinding2.mpSpotifySearchInputContainer.setVisibility(0);
            mobilePhoneSpotifyPageBinding2.mpSpotifyTracklist.setVisibility(0);
            mobilePhoneSpotifyPageBinding2.mpSpotifyBack.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    SpotifyPage.spotifyState$lambda$1$0(SpotifyPage.this, view);
                }
            });
            this.searchQuery = "";
            runSearch();
        } else if (i == SpotifyState.CATEGORY_TRACK_LIST.getStateId()) {
            MobilePhoneSpotifyPageBinding mobilePhoneSpotifyPageBinding3 = this.spotifyPageBinding;
            mobilePhoneSpotifyPageBinding3.mpSpotifyLogoContainer.setVisibility(0);
            mobilePhoneSpotifyPageBinding3.mpSpotifyLogoBackArrow.setVisibility(0);
            mobilePhoneSpotifyPageBinding3.mpSpotifyFoundTrackListTitle.setVisibility(8);
            mobilePhoneSpotifyPageBinding3.spotifyTrackList.setVisibility(0);
            ViewGroup.LayoutParams layoutParams2 = mobilePhoneSpotifyPageBinding3.mpSpotifyLogoBackArrow.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = ConverterKt.dpToPx(4, this.mobileContext);
            ViewGroup.LayoutParams layoutParams3 = mobilePhoneSpotifyPageBinding3.mpSpotifyLogoContainer.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin = ConverterKt.dpToPx(4, this.mobileContext);
            ViewGroup.LayoutParams layoutParams4 = mobilePhoneSpotifyPageBinding3.mpSpotifyZoom.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams4, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin = ConverterKt.dpToPx(4, this.mobileContext);
        }
        this.stateMachine.set(0, Integer.valueOf(i));
    }

    public static final void spotifyState$lambda$0$0(SpotifyPage spotifyPage, View view) {
        spotifyPage.stateMachine.set(0, Integer.valueOf(SpotifyState.SEARCH.getStateId()));
        spotifyPage.spotifyState(spotifyPage.stateMachine.get(0).intValue());
    }

    public static final void spotifyState$lambda$1$0(SpotifyPage spotifyPage, View view) {
        spotifyPage.spotifyState(SpotifyState.INIT.getStateId());
        spotifyPage.stateMachine.set(0, Integer.valueOf(SpotifyState.INIT.getStateId()));
    }

    private final void hideAllDynamicView() {
        MobilePhoneSpotifyPageBinding mobilePhoneSpotifyPageBinding = this.spotifyPageBinding;
        mobilePhoneSpotifyPageBinding.mpSpotifyLogoContainer.setVisibility(8);
        mobilePhoneSpotifyPageBinding.mpSpotifyLogoBackArrow.setVisibility(8);
        mobilePhoneSpotifyPageBinding.mpSpotifyZoom.setVisibility(8);
        mobilePhoneSpotifyPageBinding.mpSpotifyTitle.setVisibility(8);
        mobilePhoneSpotifyPageBinding.mpSpotifyTracklist.setVisibility(8);
        ViewGroup.LayoutParams layoutParams = mobilePhoneSpotifyPageBinding.mpSpotifyHeader.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = 0;
        mobilePhoneSpotifyPageBinding.mpSpotifyBack.setVisibility(8);
        mobilePhoneSpotifyPageBinding.mpSpotifySearchInputContainer.setVisibility(8);
        mobilePhoneSpotifyPageBinding.spotifyTrackList.setVisibility(8);
        mobilePhoneSpotifyPageBinding.mpSpotifyLogoTitle.setText("azpotify");
        mobilePhoneSpotifyPageBinding.mpSpotifyLogoImg.setImageDrawable(ContextCompat.getDrawable(this.mobileContext, R.drawable.spotify_logo));
        ViewGroup.LayoutParams layoutParams2 = mobilePhoneSpotifyPageBinding.mpSpotifyLogoBackArrow.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = ConverterKt.dpToPx(0, this.mobileContext);
        ViewGroup.LayoutParams layoutParams3 = mobilePhoneSpotifyPageBinding.mpSpotifyLogoContainer.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin = ConverterKt.dpToPx(0, this.mobileContext);
        ViewGroup.LayoutParams layoutParams4 = mobilePhoneSpotifyPageBinding.mpSpotifyZoom.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams4, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin = ConverterKt.dpToPx(0, this.mobileContext);
    }

    public final void initFavorite(List<Integer> favoriteList) {
        Intrinsics.checkNotNullParameter(favoriteList, "favoriteList");
        List list = CollectionsKt.toList(this.spotifyTrackListAdapter.getFavorites());
        List<Integer> distinct = CollectionsKt.distinct(favoriteList);
        if (Intrinsics.areEqual(distinct, list)) {
            return;
        }
        this.spotifyTrackListAdapter.setFavorites(distinct);
        if (!Intrinsics.areEqual(this.listGenre, GENRE_FAVORITES) || this.listLoader == null) {
            return;
        }
        if (list.containsAll(distinct)) {
            this.spotifyTrackListAdapter.retainTracks(CollectionsKt.toSet(distinct));
        } else {
            openGenre(GENRE_FAVORITES);
        }
    }

    public final void setRadioStations(List<SpotifyRadioStation> stations) {
        Intrinsics.checkNotNullParameter(stations, "stations");
        this.radioStations = stations;
        if (Intrinsics.areEqual(this.listGenre, GENRE_RADIO)) {
            this.spotifyTrackListAdapter.replaceRadioRows(radioRows());
        }
    }

    private final long catalogVersion() {
        SpotifyPlaybackSnapshot spotifyPlaybackSnapshot = this.snapshot;
        if (spotifyPlaybackSnapshot != null) {
            return spotifyPlaybackSnapshot.getCatalog();
        }
        return 0L;
    }

    public final void setGenres(List<Pair<String, String>> genres) {
        Intrinsics.checkNotNullParameter(genres, "genres");
        if (genres.isEmpty()) {
            return;
        }
        this.spotifyGenreAdapter.setGenres(genres);
    }

    private final List<ArizonaSpotifyTrackResponse> radioRows() {
        List<SpotifyRadioStation> list = this.radioStations;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (SpotifyRadioStation spotifyRadioStation : list) {
            arrayList.add(new ArizonaSpotifyTrackResponse(spotifyRadioStation.getId(), spotifyRadioStation.getTitle(), spotifyRadioStation.getOnline() ? "В эфире" : "Оффлайн", 0, GENRE_RADIO));
        }
        return arrayList;
    }

    public final void openGenre(final String str) {
        if (Intrinsics.areEqual(str, GENRE_TOP)) {
            openList(str, new Function1() {
                @Override
                public final Object invoke(Object obj) {
                    Call top;
                    SpotifyPage spotifyPage = SpotifyPage.this;
                    ((Integer) obj).intValue();
                    top = spotifyPage.api.getTop(spotifyPage.catalogVersion());
                    return top;
                }
            });
        } else if (Intrinsics.areEqual(str, GENRE_FAVORITES)) {
            final String joinToString$default = CollectionsKt.joinToString$default(this.spotifyTrackListAdapter.getFavorites(), StringUtils.COMMA, null, null, 0, null, null, 62, null);
            openList(str, new Function1() {
                @Override
                public final Object invoke(Object obj) {
                    Call byIds;
                    SpotifyPage spotifyPage = SpotifyPage.this;
                    String str2 = joinToString$default;
                    ((Integer) obj).intValue();
                    byIds = spotifyPage.api.getByIds(str2, spotifyPage.catalogVersion());
                    return byIds;
                }
            });
        } else {
            openList(str, new Function1() {
                @Override
                public final Object invoke(Object obj) {
                    Call tracks;
                    tracks = r0.api.getTracks(str, ((Integer) obj).intValue(), 20, SpotifyPage.this.catalogVersion());
                    return tracks;
                }
            });
        }
    }

    private final void reopenList() {
        if (Intrinsics.areEqual(this.listGenre, "")) {
            Function1<? super Integer, ? extends Call<SpotifyTrackPage>> function1 = this.listLoader;
            if (function1 != null) {
                openList(this.listGenre, function1);
                return;
            }
            return;
        }
        openGenre(this.listGenre);
    }

    private final void openList(String str, Function1<? super Integer, ? extends Call<SpotifyTrackPage>> function1) {
        closeList();
        this.listGenre = str;
        this.listLoader = function1;
        if (Intrinsics.areEqual(str, GENRE_RADIO)) {
            this.spotifyTrackListAdapter.addTrackList(radioRows());
        }
        loadNextPage();
    }

    public final void runSearch() {
        MobilePhoneSpotifyPageBinding mobilePhoneSpotifyPageBinding = this.spotifyPageBinding;
        mobilePhoneSpotifyPageBinding.mpSpotifySearchInput.removeCallbacks(this.searchRunnable);
        if (this.stateMachine.get(0).intValue() != SpotifyState.SEARCH.getStateId()) {
            return;
        }
        final String take = StringsKt.take(StringsKt.trim((CharSequence) String.valueOf(mobilePhoneSpotifyPageBinding.mpSpotifySearchInput.getText())).toString(), 64);
        if (Intrinsics.areEqual(take, this.searchQuery)) {
            return;
        }
        this.searchQuery = take;
        if (take.length() < 3) {
            closeList();
            mobilePhoneSpotifyPageBinding.mpSpotifyTracklist.setVisibility(0);
            mobilePhoneSpotifyPageBinding.spotifyTrackList.setVisibility(8);
            return;
        }
        openList("", new Function1() {
            @Override
            public final Object invoke(Object obj) {
                Call runSearch$lambda$0$0;
                runSearch$lambda$0$0 = SpotifyPage.runSearch$lambda$0$0(SpotifyPage.this, take, ((Integer) obj).intValue());
                return runSearch$lambda$0$0;
            }
        });
        mobilePhoneSpotifyPageBinding.mpSpotifyTracklist.setVisibility(8);
        mobilePhoneSpotifyPageBinding.spotifyTrackList.setVisibility(0);
    }

    public static final Call runSearch$lambda$0$0(SpotifyPage spotifyPage, String str, int i) {
        return spotifyPage.api.search(str, i, 20, spotifyPage.catalogVersion());
    }

    private final void closeList() {
        this.listToken++;
        this.listGenre = "";
        this.listLoader = null;
        this.listPage = 0;
        this.listLastPage = 1;
        this.listVersion = 0L;
        this.listLoading = false;
        this.spotifyTrackListAdapter.clearTrackList();
    }

    public final void loadNextPage() {
        int i;
        Function1<? super Integer, ? extends Call<SpotifyTrackPage>> function1 = this.listLoader;
        if (function1 == null || this.listLoading || (i = this.listPage) >= this.listLastPage) {
            return;
        }
        final int i2 = this.listToken;
        final int i3 = i + 1;
        this.listLoading = true;
        function1.invoke(Integer.valueOf(i3)).enqueue(new Callback<SpotifyTrackPage>() {
            @Override
            public void onResponse(Call<SpotifyTrackPage> call, Response<SpotifyTrackPage> response) {
                int i4;
                long j;
                long version;
                SpotifyTrackListAdapter spotifyTrackListAdapter;
                SpotifyTrackListAdapter spotifyTrackListAdapter2;
                long j2;
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(response, "response");
                int i5 = i2;
                i4 = this.listToken;
                if (i5 != i4) {
                    return;
                }
                this.listLoading = false;
                SpotifyTrackPage body = response.body();
                if (body == null) {
                    return;
                }
                this.listPage = i3;
                this.listLastPage = RangesKt.coerceAtLeast(body.getLastPage(), i3);
                SpotifyPage spotifyPage = this;
                j = spotifyPage.listVersion;
                if (j > 0) {
                    j2 = this.listVersion;
                    version = Math.min(j2, body.getVersion());
                } else {
                    version = body.getVersion();
                }
                spotifyPage.listVersion = version;
                spotifyTrackListAdapter = this.spotifyTrackListAdapter;
                List<ArizonaSpotifyTrackResponse> currentTrackList = spotifyTrackListAdapter.getCurrentTrackList();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(currentTrackList, 10));
                for (ArizonaSpotifyTrackResponse arizonaSpotifyTrackResponse : currentTrackList) {
                    arrayList.add(Integer.valueOf(arizonaSpotifyTrackResponse.getId()));
                }
                Set set = CollectionsKt.toSet(arrayList);
                spotifyTrackListAdapter2 = this.spotifyTrackListAdapter;
                List<ArizonaSpotifyTrackResponse> items = body.getItems();
                if (items == null) {
                    items = CollectionsKt.emptyList();
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : items) {
                    if (!set.contains(Integer.valueOf(((ArizonaSpotifyTrackResponse) obj).getId()))) {
                        arrayList2.add(obj);
                    }
                }
                spotifyTrackListAdapter2.addTrackList(arrayList2);
            }

            @Override
            public void onFailure(Call<SpotifyTrackPage> call, Throwable t) {
                int i4;
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(t, "t");
                int i5 = i2;
                i4 = this.listToken;
                if (i5 == i4) {
                    this.listLoading = false;
                }
                Log.w("SpotifyPage", "Failed to load AZPotify tracks", t);
            }
        });
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void updateCarPlayIcon() {
        /*
            r4 = this;
            boolean r0 = r4.isShown
            r1 = 0
            if (r0 == 0) goto L11
            ru.mrlargha.feature.mobile.presentation.page.spotify.SpotifyPlaybackSnapshot r0 = r4.snapshot
            if (r0 == 0) goto L11
            boolean r0 = r0.isCarPlay()
            r2 = 1
            if (r0 != r2) goto L11
            goto L12
        L11:
            r2 = r1
        L12:
            ru.mrlargha.feature.mobile.databinding.MobilePhoneBinding r0 = r4.phoneBinding
            android.widget.TextView r0 = r0.phoneCarplayType
            ru.mrlargha.arizonaui.mobile.presentation.MobilePhone r3 = r4.mobilePhone
            boolean r3 = r3.isIphoneCase()
            if (r3 == 0) goto L21
            java.lang.String r3 = "CarPlay"
            goto L23
        L21:
            java.lang.String r3 = "Android Auto"
        L23:
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            r0.setText(r3)
            ru.mrlargha.feature.mobile.databinding.MobilePhoneBinding r4 = r4.phoneBinding
            androidx.constraintlayout.widget.ConstraintLayout r4 = r4.phoneCarplayContainer
            if (r2 == 0) goto L2f
            goto L31
        L2f:
            r1 = 8
        L31:
            r4.setVisibility(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.feature.mobile.presentation.page.spotify.SpotifyPage.updateCarPlayIcon():void");
    }

    public final void applyPlaybackState(SpotifyPlaybackSnapshot next) {
        Intrinsics.checkNotNullParameter(next, "next");
        int i = this.playbackGeneration + 1;
        this.playbackGeneration = i;
        CountDownTimer countDownTimer = this.timer;
        if (countDownTimer != null) {
            if (countDownTimer == null) {
                Intrinsics.throwUninitializedPropertyAccessException(MailCardAdapter.PAYLOAD_TIMER);
                countDownTimer = null;
            }
            countDownTimer.cancel();
        }
        this.snapshot = next;
        this.snapshotAppliedAt = SystemClock.elapsedRealtime();
        SpotifyTrackListAdapter spotifyTrackListAdapter = this.spotifyTrackListAdapter;
        SpotifyTrackInfo track = next.getTrack();
        spotifyTrackListAdapter.setPlaybackTrack(track != null ? Integer.valueOf(track.getId()) : null, next.isPlaying(), next.isVenue());
        updateCarPlayIcon();
        if (this.stateMachine.get(0).intValue() == SpotifyState.INIT.getStateId()) {
            this.spotifyPageBinding.mpSpotifyLogoTitle.setText(next.getLabel());
        }
        MobilePhoneSpotifyPageBinding mobilePhoneSpotifyPageBinding = this.spotifyPageBinding;
        mobilePhoneSpotifyPageBinding.mpSpotifyPlay.setImageResource(next.isPlaying() ? R.drawable.spotify_play_off : R.drawable.spotify_play_on);
        mobilePhoneSpotifyPageBinding.mpSpotifyPlay.setVisibility((next.getTrack() == null || !next.getCanPause()) ? 8 : 0);
        int i2 = next.getCanSkip() ? 0 : 8;
        mobilePhoneSpotifyPageBinding.mpSpotifyPrev.setVisibility(i2);
        mobilePhoneSpotifyPageBinding.mpSpotifyNext.setVisibility(i2);
        if (this.listVersion > 0 && next.getCatalog() > this.listVersion && next.getCatalog() != this.listReloadedFor) {
            this.listReloadedFor = next.getCatalog();
            reopenList();
        }
        SpotifyTrackInfo track2 = next.getTrack();
        if (track2 == null) {
            playerInfoVisible(false);
            this.spotifyPageBinding.mpSpotifySongLive.setVisibility(8);
            this.spotifyPageBinding.mpSpotifySeekBar.setVisibility(8);
            this.spotifyPageBinding.mpSpotifySeekBar.setProgress(0);
            return;
        }
        renderTrack(track2, next, i);
    }

    private final void showLive() {
        MobilePhoneSpotifyPageBinding mobilePhoneSpotifyPageBinding = this.spotifyPageBinding;
        mobilePhoneSpotifyPageBinding.mpSpotifySongTime.setText("live");
        mobilePhoneSpotifyPageBinding.mpSpotifySeekBar.setVisibility(8);
        mobilePhoneSpotifyPageBinding.mpSpotifySongLive.setVisibility(0);
    }

    private final void renderTrack(SpotifyTrackInfo spotifyTrackInfo, SpotifyPlaybackSnapshot spotifyPlaybackSnapshot, final int i) {
        if (i != this.playbackGeneration) {
            return;
        }
        MobilePhoneSpotifyPageBinding mobilePhoneSpotifyPageBinding = this.spotifyPageBinding;
        mobilePhoneSpotifyPageBinding.mpSpotifySingerName.setText((spotifyTrackInfo.getArtist().length() != 0 || Intrinsics.areEqual(spotifyTrackInfo.getKind(), SpotifyTrackInfo.KIND_TRACK)) ? spotifyTrackInfo.getArtist() : RADIO_ARTIST);
        mobilePhoneSpotifyPageBinding.mpSpotifySongName.setText(spotifyTrackInfo.getTitle());
        mobilePhoneSpotifyPageBinding.mpSpotifySongName.setSelected(true);
        playerInfoVisible(true);
        if (!spotifyTrackInfo.isTimed()) {
            showLive();
            return;
        }
        final int duration = spotifyTrackInfo.getDuration();
        int coerceIn = RangesKt.coerceIn(spotifyPlaybackSnapshot.getPosition(), 0, duration);
        boolean isPlaying = spotifyPlaybackSnapshot.isPlaying();
        MobilePhoneSpotifyPageBinding mobilePhoneSpotifyPageBinding2 = this.spotifyPageBinding;
        mobilePhoneSpotifyPageBinding2.mpSpotifySongLive.setVisibility(8);
        mobilePhoneSpotifyPageBinding2.mpSpotifySeekBar.setVisibility(spotifyPlaybackSnapshot.getCanSeek() ? 0 : 8);
        showProgress(coerceIn, duration);
        if (!isPlaying || duration <= coerceIn) {
            return;
        }
        final long j = (duration - coerceIn) * 1000;
        CountDownTimer start = new CountDownTimer(j) {
            @Override
            public void onTick(long j2) {
                int i2;
                int i3 = i;
                i2 = this.playbackGeneration;
                if (i3 != i2) {
                    return;
                }
                SpotifyPage spotifyPage = this;
                int i4 = duration;
                spotifyPage.showProgress(i4 - ((int) ((j2 + 999) / 1000)), i4);
            }

            @Override
            public void onFinish() {
                int i2;
                int i3 = i;
                i2 = this.playbackGeneration;
                if (i3 != i2) {
                    return;
                }
                SpotifyPage spotifyPage = this;
                int i4 = duration;
                spotifyPage.showProgress(i4, i4);
            }
        }.start();
        Intrinsics.checkNotNullExpressionValue(start, "start(...)");
        this.timer = start;
    }

    private final String formatTime(int i) {
        int i2 = i / 60;
        return i2 + StringUtils.PROCESS_POSTFIX_DELIMITER + StringsKt.padStart(String.valueOf(i % 60), 2, '0');
    }

    public final void showProgress(int i, int i2) {
        MobilePhoneSpotifyPageBinding mobilePhoneSpotifyPageBinding = this.spotifyPageBinding;
        if (!this.isSeeking) {
            mobilePhoneSpotifyPageBinding.mpSpotifySeekBar.setProgress((i * 100) / i2);
        }
        TextView textView = mobilePhoneSpotifyPageBinding.mpSpotifySongTime;
        String formatTime = formatTime(i);
        textView.setText(formatTime + " / " + formatTime(i2));
    }

    public final void onCovered() {
        this.isShown = false;
        this.isAppInitSent = false;
        this.mobilePhone.cancelSpotifySnapshotRequest();
        this.phoneBinding.phoneCarplayContainer.setVisibility(8);
    }

    public final void playerInfoVisible(boolean z) {
        MobilePhoneSpotifyPageBinding mobilePhoneSpotifyPageBinding = this.spotifyPageBinding;
        if (z) {
            mobilePhoneSpotifyPageBinding.mpSpotifySingerName.setVisibility(0);
            mobilePhoneSpotifyPageBinding.mpSpotifySongName.setVisibility(0);
            mobilePhoneSpotifyPageBinding.mpSpotifySongTime.setVisibility(0);
            return;
        }
        mobilePhoneSpotifyPageBinding.mpSpotifySingerName.setVisibility(8);
        mobilePhoneSpotifyPageBinding.mpSpotifySongName.setVisibility(8);
        mobilePhoneSpotifyPageBinding.mpSpotifySongTime.setVisibility(8);
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lru/mrlargha/feature/mobile/presentation/page/spotify/SpotifyPage$SpotifyState;", "", "stateId", "", "<init>", "(Ljava/lang/String;II)V", "getStateId", "()I", "INIT", "SEARCH", "CATEGORY_TRACK_LIST", "mobile"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class SpotifyState {
        private static final EnumEntries $ENTRIES;
        private static final SpotifyState[] $VALUES;
        private final int stateId;
        public static final SpotifyState INIT = new SpotifyState("INIT", 0, 0);
        public static final SpotifyState SEARCH = new SpotifyState("SEARCH", 1, 1);
        public static final SpotifyState CATEGORY_TRACK_LIST = new SpotifyState("CATEGORY_TRACK_LIST", 2, 3);

        private static final SpotifyState[] $values() {
            return new SpotifyState[]{INIT, SEARCH, CATEGORY_TRACK_LIST};
        }

        public static EnumEntries<SpotifyState> getEntries() {
            return $ENTRIES;
        }

        public static SpotifyState valueOf(String str) {
            return (SpotifyState) Enum.valueOf(SpotifyState.class, str);
        }

        public static SpotifyState[] values() {
            return (SpotifyState[]) $VALUES.clone();
        }

        private SpotifyState(String str, int i, int i2) {
            this.stateId = i2;
        }

        public final int getStateId() {
            return this.stateId;
        }

        static {
            SpotifyState[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    @Override
    public void renderPage() {
        this.spotifyPage.setVisibility(0);
        this.isShown = true;
        updateCarPlayIcon();
        this.phoneBinding.phoneBackground.setBackground(ContextCompat.getDrawable(this.mobileContext, R.drawable.spotify_bg));
        if (this.isAppInitSent) {
            return;
        }
        this.isAppInitSent = true;
        this.mobilePhone.initSpotifyPage(this);
    }

    @Override
    public void removePage() {
        this.isShown = false;
        CountDownTimer countDownTimer = this.timer;
        if (countDownTimer != null) {
            if (countDownTimer == null) {
                Intrinsics.throwUninitializedPropertyAccessException(MailCardAdapter.PAYLOAD_TIMER);
                countDownTimer = null;
            }
            countDownTimer.cancel();
        }
        this.playbackGeneration++;
        this.mobilePhone.cancelSpotifySnapshotRequest();
        this.phoneBinding.phoneCarplayContainer.setVisibility(8);
        HistoryManager.Companion.clearThisPage(MobilePhonePage.SPOTIFY_PAGE.getId());
        this.spotifyPage.removeAllViews();
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001d\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b0\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lru/mrlargha/feature/mobile/presentation/page/spotify/SpotifyPage$Companion;", "", "<init>", "()V", "CATEGORY_SEARCH", "", "CATEGORY_SEARCH_LIST", "GENRE_TOP", "GENRE_FAVORITES", "GENRE_RADIO", "PAGE_SIZE", "", "MIN_SEARCH_LENGTH", "MAX_SEARCH_LENGTH", "SEEK_CONFIRM_MS", "", "SEARCH_DELAY_MS", "RADIO_ARTIST", "mapImage", "", "getMapImage", "()Ljava/util/Map;", "mobile"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Map<String, Integer> getMapImage() {
            return SpotifyPage.mapImage;
        }
    }
}

package com.arizonagames.feature.arizona.moonbonuses;

import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.widget.ImageViewCompat;
import com.arizonagames.feature.arizona.moonbonuses.MoonBonusCardBackground;
import com.arizonagames.feature.arizona.moonbonuses.MoonBonusState;
import com.arizonagames.feature.arizona.moonbonuses.MoonBonusesScreen;
import com.arizonagames.feature.arizona.moonbonuses.databinding.MoonBonusCardBinding;
import com.arizonagames.feature.arizona.moonbonuses.databinding.MoonBonusesScreenBinding;
import com.google.gson.JsonParseException;
import io.appmetrica.analytics.impl.M2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import ru.mrlargha.commonui.core.SAMPUIElement;
import ru.mrlargha.commonui.core.UIElementAbstractSpawner;
import ru.mrlargha.commonui.core.UIElementID;
import ru.mrlargha.commonui.core.cache.UIElementEvictionReason;
import ru.mrlargha.commonui.elements.donate.presentation.adapters.DonateAuctionLotsAdapter;
import ru.mrlargha.commonui.utils.MapperKt;
@Metadata(d1 = {"\u0000\u0095\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\"\u0018\u0000 =2\u00020\u0001:\u0003;<=B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u0005H\u0016J\u0010\u0010+\u001a\u00020'2\u0006\u0010,\u001a\u00020-H\u0016J\u0010\u0010.\u001a\u00020'2\u0006\u0010/\u001a\u000200H\u0016J\b\u00101\u001a\u00020'H\u0002J\u0010\u00102\u001a\u00020'2\u0006\u00103\u001a\u00020 H\u0002J\u0010\u00104\u001a\u00020-2\u0006\u00105\u001a\u00020\u0019H\u0002J\b\u00106\u001a\u00020'H\u0002J\b\u00107\u001a\u00020'H\u0002J\u0010\u00108\u001a\u00020\u00052\u0006\u00109\u001a\u00020:H\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n \f*\u0004\u0018\u00010\u000e0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u0019\u0012\b\u0012\u00060\u001aR\u00020\u00000\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0004\n\u0002\u0010#R\u000e\u0010$\u001a\u00020%X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006>"}, d2 = {"Lcom/arizonagames/feature/arizona/moonbonuses/MoonBonusesScreen;", "Lru/mrlargha/commonui/core/SAMPUIElement;", "targetActivity", "Landroid/app/Activity;", "backendID", "", "<init>", "(Landroid/app/Activity;I)V", "binding", "Lcom/arizonagames/feature/arizona/moonbonuses/databinding/MoonBonusesScreenBinding;", "context", "Landroid/content/Context;", "kotlin.jvm.PlatformType", "resources", "Landroid/content/res/Resources;", "handler", "Landroid/os/Handler;", "unit", "", "gap", "boldFont", "Landroid/graphics/Typeface;", "mediumFont", "views", "", "Lcom/arizonagames/feature/arizona/moonbonuses/MoonBonusType;", "Lcom/arizonagames/feature/arizona/moonbonuses/MoonBonusesScreen$CardViews;", "cards", "", "Lcom/arizonagames/feature/arizona/moonbonuses/MoonBonusCard;", "pendingActivation", "pendingUntilMs", "", DonateAuctionLotsAdapter.PAYLOAD_TICK, "com/arizonagames/feature/arizona/moonbonuses/MoonBonusesScreen$tick$1", "Lcom/arizonagames/feature/arizona/moonbonuses/MoonBonusesScreen$tick$1;", "hudLayoutListener", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "onBackendMessageHandled", "", "data", "", "subId", "setVisibility", "visible", "", "onRemovedFromStore", "reason", "Lru/mrlargha/commonui/core/cache/UIElementEvictionReason;", "scheduleTick", "render", "nowMs", "activate", "type", "setPanelImage", "followHud", "bottomInWindow", "view", "Landroid/view/View;", "CardViews", "Spawner", "Companion", "moon-bonuses"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class MoonBonusesScreen extends SAMPUIElement {
    @Deprecated
    public static final float LOCKED_ICON_ALPHA = 0.3f;
    @Deprecated
    public static final long PENDING_MS = 1500;
    @Deprecated
    public static final long PRESS_MS = 160;
    @Deprecated
    public static final float PRESS_SCALE = 0.94f;
    @Deprecated
    public static final float ROW_GAP_PX = 6.6f;
    @Deprecated
    public static final float STATE_ICON_PX = 12.0f;
    @Deprecated
    public static final float STATE_PX = 13.0f;
    @Deprecated
    public static final long TICK_MS = 1000;
    @Deprecated
    public static final float TITLE_MIN_PX = 10.0f;
    @Deprecated
    public static final float TITLE_PX = 15.0f;
    private final MoonBonusesScreenBinding binding;
    private final Typeface boldFont;
    private List<MoonBonusCard> cards;
    private final Context context;
    private final int gap;
    private final Handler handler;
    private final ViewTreeObserver.OnGlobalLayoutListener hudLayoutListener;
    private final Typeface mediumFont;
    private MoonBonusType pendingActivation;
    private long pendingUntilMs;
    private final Resources resources;
    private final MoonBonusesScreen$tick$1 tick;
    private final float unit;
    private final Map<MoonBonusType, CardViews> views;
    private static final Companion Companion = new Companion(null);
    private static final int TIMER_COLOR = Color.rgb(208, 245, 255);
    private static final int READY_COLOR = Color.rgb(255, 199, 0);
    private static final int LOCKED_TITLE_COLOR = Color.argb(102, 255, 255, 255);
    private static final int LOCKED_STATE_COLOR = Color.argb(115, 255, 255, 255);
    private static final int[] HUD_RIGHT_WIDGETS = {ru.mrlargha.commonui.R.id.hud_taximeter_layout, ru.mrlargha.commonui.R.id.hud_countdown, ru.mrlargha.commonui.R.id.capt, ru.mrlargha.commonui.R.id.cases_timer, ru.mrlargha.commonui.R.id.roulette_container};

    public MoonBonusesScreen(Activity targetActivity, int i) {
        super(targetActivity, i);
        Intrinsics.checkNotNullParameter(targetActivity, "targetActivity");
        MoonBonusesScreenBinding inflate = MoonBonusesScreenBinding.inflate(targetActivity.getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        Context context = inflate.getRoot().getContext();
        this.context = context;
        Resources resources = context.getResources();
        this.resources = resources;
        this.handler = new Handler(Looper.getMainLooper());
        this.unit = resources.getDimension(ru.mrlargha.commonui.R.dimen._1sdp) * 0.4166667f;
        this.gap = resources.getDimensionPixelSize(ru.mrlargha.commonui.R.dimen._2sdp);
        this.boldFont = ResourcesCompat.getFont(context, ru.mrlargha.commonui.R.font.heading_now_66_bold);
        this.mediumFont = ResourcesCompat.getFont(context, ru.mrlargha.commonui.R.font.heading_now_65_medium);
        MoonBonusType moonBonusType = MoonBonusType.DOUBLE_VEIN;
        MoonBonusCardBinding moonBonusCardDouble = inflate.moonBonusCardDouble;
        Intrinsics.checkNotNullExpressionValue(moonBonusCardDouble, "moonBonusCardDouble");
        MoonBonusType moonBonusType2 = MoonBonusType.FAST_PICKAXE;
        MoonBonusCardBinding moonBonusCardFast = inflate.moonBonusCardFast;
        Intrinsics.checkNotNullExpressionValue(moonBonusCardFast, "moonBonusCardFast");
        MoonBonusType moonBonusType3 = MoonBonusType.LUNAR_MAGNET;
        MoonBonusCardBinding moonBonusCardMagnet = inflate.moonBonusCardMagnet;
        Intrinsics.checkNotNullExpressionValue(moonBonusCardMagnet, "moonBonusCardMagnet");
        MoonBonusType moonBonusType4 = MoonBonusType.LUNAR_BARRIER;
        MoonBonusCardBinding moonBonusCardBarrier = inflate.moonBonusCardBarrier;
        Intrinsics.checkNotNullExpressionValue(moonBonusCardBarrier, "moonBonusCardBarrier");
        Map<MoonBonusType, CardViews> mapOf = MapsKt.mapOf(TuplesKt.to(moonBonusType, new CardViews(this, moonBonusCardDouble)), TuplesKt.to(moonBonusType2, new CardViews(this, moonBonusCardFast)), TuplesKt.to(moonBonusType3, new CardViews(this, moonBonusCardMagnet)), TuplesKt.to(moonBonusType4, new CardViews(this, moonBonusCardBarrier)));
        this.views = mapOf;
        this.cards = MoonBonusesMapper.INSTANCE.map(null, Companion.now());
        this.tick = new Runnable() {
            @Override
            public void run() {
                List list;
                long j;
                long now = MoonBonusesScreen.Companion.now();
                MoonBonusesScreen moonBonusesScreen = MoonBonusesScreen.this;
                list = moonBonusesScreen.cards;
                List<MoonBonusCard> list2 = list;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                for (MoonBonusCard moonBonusCard : list2) {
                    arrayList.add(MoonBonusesMapper.INSTANCE.expire(moonBonusCard, now));
                }
                moonBonusesScreen.cards = arrayList;
                if (MoonBonusesScreen.this.pendingActivation != null) {
                    j = MoonBonusesScreen.this.pendingUntilMs;
                    if (now >= j) {
                        MoonBonusesScreen.this.pendingActivation = null;
                    }
                }
                MoonBonusesScreen.this.render(now);
                MoonBonusesScreen.this.scheduleTick();
            }
        };
        this.hudLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() {
            @Override
            public final void onGlobalLayout() {
                MoonBonusesScreen.this.followHud();
            }
        };
        FrameLayout root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        SAMPUIElement.addViewToConstraintLayout$default(this, root, -1, -1, false, 8, null);
        for (Map.Entry<MoonBonusType, CardViews> entry : mapOf.entrySet()) {
            entry.getValue().bindStatic(entry.getKey());
        }
        setPanelImage();
        this.binding.getRoot().getViewTreeObserver().addOnGlobalLayoutListener(this.hudLayoutListener);
        render(Companion.now());
    }

    @Override
    public void onBackendMessageHandled(String data, int i) {
        Object obj;
        Intrinsics.checkNotNullParameter(data, "data");
        if (i == 0) {
            long now = Companion.now();
            MoonBonusesMapper moonBonusesMapper = MoonBonusesMapper.INSTANCE;
            if (MapperKt.isJsonValid(data) && !Intrinsics.areEqual(data, AbstractJsonLexerKt.NULL) && !Intrinsics.areEqual(data, "{}") && data.length() != 0) {
                try {
                    obj = MapperKt.getGson().fromJson(data, (Class<Object>) MoonBonusesStateDto.class);
                } catch (JsonParseException unused) {
                }
                this.cards = moonBonusesMapper.map((MoonBonusesStateDto) obj, now);
                this.pendingActivation = null;
                render(now);
                scheduleTick();
            }
            obj = null;
            this.cards = moonBonusesMapper.map((MoonBonusesStateDto) obj, now);
            this.pendingActivation = null;
            render(now);
            scheduleTick();
        }
    }

    @Override
    public void setVisibility(boolean z) {
        super.setVisibility(z);
        if (z) {
            render(Companion.now());
            scheduleTick();
            return;
        }
        this.handler.removeCallbacks(this.tick);
    }

    @Override
    public void onRemovedFromStore(UIElementEvictionReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.handler.removeCallbacksAndMessages(null);
        ViewTreeObserver viewTreeObserver = this.binding.getRoot().getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnGlobalLayoutListener(this.hudLayoutListener);
        }
        super.onRemovedFromStore(reason);
    }

    public final void scheduleTick() {
        this.handler.removeCallbacks(this.tick);
        List<MoonBonusCard> list = this.cards;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (MoonBonusCard moonBonusCard : list) {
                if (moonBonusCard.getState() instanceof MoonBonusState.Active) {
                    break;
                }
            }
        }
        if (this.pendingActivation != null) {
            this.handler.postDelayed(this.tick, 1000L);
        }
    }

    public final void render(long j) {
        for (MoonBonusCard moonBonusCard : this.cards) {
            CardViews cardViews = this.views.get(moonBonusCard.getType());
            if (cardViews != null) {
                cardViews.bind(moonBonusCard, j);
            }
        }
    }

    public final boolean activate(MoonBonusType moonBonusType) {
        long now = Companion.now();
        if (this.pendingActivation == null || now >= this.pendingUntilMs) {
            this.pendingActivation = moonBonusType;
            this.pendingUntilMs = 1500 + now;
            String json = MapperKt.getGson().toJson(new MoonBonusActionDto(0, "activate", moonBonusType.getId(), 1, null));
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            notifyClick(0, 0, json);
            render(now);
            scheduleTick();
            return true;
        }
        return false;
    }

    private final void setPanelImage() {
        FrameLayout frameLayout = this.binding.moonBonusesPanel;
        Resources resources = frameLayout.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        frameLayout.setBackground(new BitmapDrawable(frameLayout.getResources(), MoonBonusImagesKt.decodeSharp(resources, R.drawable.moon_bonuses_panel, frameLayout.getLayoutParams().width, frameLayout.getLayoutParams().height)));
    }

    public final void followHud() {
        FrameLayout moonBonusesPanel = this.binding.moonBonusesPanel;
        Intrinsics.checkNotNullExpressionValue(moonBonusesPanel, "moonBonusesPanel");
        ViewGroup.LayoutParams layoutParams = moonBonusesPanel.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            return;
        }
        View findViewById = getTargetActivity().findViewById(ru.mrlargha.commonui.R.id.hud_container);
        boolean z = (findViewById == null || findViewById.isShown()) ? false : true;
        if ((moonBonusesPanel.getVisibility() == 0) == z) {
            moonBonusesPanel.setVisibility(z ? 4 : 0);
        }
        if (findViewById == null || z) {
            return;
        }
        int[] iArr = new int[2];
        this.binding.getRoot().getLocationInWindow(iArr);
        int i = iArr[1];
        int bottomInWindow = bottomInWindow(findViewById);
        for (int i2 : HUD_RIGHT_WIDGETS) {
            View findViewById2 = getTargetActivity().findViewById(i2);
            if (findViewById2 != null) {
                findViewById2 = (!findViewById2.isShown() || findViewById2.getHeight() <= 0) ? null : null;
                if (findViewById2 != null) {
                    bottomInWindow = Math.max(bottomInWindow, bottomInWindow(findViewById2));
                }
            }
        }
        int coerceAtLeast = RangesKt.coerceAtLeast((bottomInWindow - i) + this.gap, 0);
        if (Math.abs(layoutParams2.topMargin - coerceAtLeast) > 1) {
            layoutParams2.topMargin = coerceAtLeast;
            moonBonusesPanel.setLayoutParams(layoutParams2);
        }
    }

    private final int bottomInWindow(View view) {
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        return iArr[1] + view.getHeight();
    }

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\b\u0010\u0011\u001a\u00020\tH\u0002J\u0018\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/arizonagames/feature/arizona/moonbonuses/MoonBonusesScreen$CardViews;", "", "binding", "Lcom/arizonagames/feature/arizona/moonbonuses/databinding/MoonBonusCardBinding;", "<init>", "(Lcom/arizonagames/feature/arizona/moonbonuses/MoonBonusesScreen;Lcom/arizonagames/feature/arizona/moonbonuses/databinding/MoonBonusCardBinding;)V", M2.g, "Lcom/arizonagames/feature/arizona/moonbonuses/MoonBonusCardBackground;", "bindStatic", "", "type", "Lcom/arizonagames/feature/arizona/moonbonuses/MoonBonusType;", "bind", "card", "Lcom/arizonagames/feature/arizona/moonbonuses/MoonBonusCard;", "nowMs", "", "playPress", "showStateIcon", "iconRes", "", "color", "moon-bonuses"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private final class CardViews {
        private final MoonBonusCardBackground background;
        private final MoonBonusCardBinding binding;
        final MoonBonusesScreen this$0;

        public CardViews(MoonBonusesScreen moonBonusesScreen, MoonBonusCardBinding binding) {
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = moonBonusesScreen;
            this.binding = binding;
            MoonBonusCardBackground moonBonusCardBackground = new MoonBonusCardBackground(moonBonusesScreen.unit);
            this.background = moonBonusCardBackground;
            binding.getRoot().setBackground(moonBonusCardBackground);
            binding.moonBonusTitle.setTypeface(moonBonusesScreen.boldFont);
            binding.moonBonusTitle.setTextSize(moonBonusesScreen.unit * 15.0f, moonBonusesScreen.unit * 10.0f);
            MoonBonusTextView moonBonusStateText = binding.moonBonusStateText;
            Intrinsics.checkNotNullExpressionValue(moonBonusStateText, "moonBonusStateText");
            MoonBonusTextView.setTextSize$default(moonBonusStateText, moonBonusesScreen.unit * 13.0f, 0.0f, 2, null);
            ImageView moonBonusStateIcon = binding.moonBonusStateIcon;
            Intrinsics.checkNotNullExpressionValue(moonBonusStateIcon, "moonBonusStateIcon");
            ImageView imageView = moonBonusStateIcon;
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = MathKt.roundToInt(moonBonusesScreen.unit * 12.0f);
                layoutParams.height = MathKt.roundToInt(moonBonusesScreen.unit * 12.0f);
                imageView.setLayoutParams(layoutParams);
                LinearLayout moonBonusState = binding.moonBonusState;
                Intrinsics.checkNotNullExpressionValue(moonBonusState, "moonBonusState");
                LinearLayout linearLayout = moonBonusState;
                ViewGroup.LayoutParams layoutParams2 = linearLayout.getLayoutParams();
                if (layoutParams2 != null) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
                    marginLayoutParams.topMargin = MathKt.roundToInt(moonBonusesScreen.unit * 6.6f);
                    linearLayout.setLayoutParams(marginLayoutParams);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }

        public final void bindStatic(final MoonBonusType type) {
            Intrinsics.checkNotNullParameter(type, "type");
            ViewGroup.LayoutParams layoutParams = this.binding.moonBonusIcon.getLayoutParams();
            ImageView imageView = this.binding.moonBonusIcon;
            Resources resources = this.this$0.resources;
            Intrinsics.checkNotNullExpressionValue(resources, "access$getResources$p(...)");
            imageView.setImageBitmap(MoonBonusImagesKt.decodeSharp(resources, type.getIconRes(), layoutParams.width, layoutParams.height));
            MoonBonusTextView moonBonusTextView = this.binding.moonBonusTitle;
            String string = this.this$0.context.getString(type.getTitleRes());
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            moonBonusTextView.setText(string);
            LinearLayout root = this.binding.getRoot();
            final MoonBonusesScreen moonBonusesScreen = this.this$0;
            root.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    MoonBonusesScreen.CardViews.bindStatic$lambda$0(MoonBonusesScreen.this, type, this, view);
                }
            });
        }

        static final void bindStatic$lambda$0(MoonBonusesScreen moonBonusesScreen, MoonBonusType moonBonusType, CardViews cardViews, View view) {
            if (moonBonusesScreen.activate(moonBonusType)) {
                cardViews.playPress();
            }
        }

        public final void bind(MoonBonusCard card, long j) {
            Intrinsics.checkNotNullParameter(card, "card");
            MoonBonusCardBinding moonBonusCardBinding = this.binding;
            MoonBonusesScreen moonBonusesScreen = this.this$0;
            MoonBonusState state = card.getState();
            boolean z = state instanceof MoonBonusState.Ready;
            moonBonusCardBinding.getRoot().setClickable(z && moonBonusesScreen.pendingActivation != card.getType());
            if (state instanceof MoonBonusState.Active) {
                this.background.setStyle(MoonBonusCardBackground.Style.ACTIVE);
                MoonBonusState.Active active = (MoonBonusState.Active) state;
                this.background.setProgress(MoonBonusesMapper.INSTANCE.progress(active, j));
                moonBonusCardBinding.moonBonusIcon.setAlpha(1.0f);
                moonBonusCardBinding.moonBonusTitle.setTextColor(-1);
                MoonBonusBadgeView moonBonusBadge = moonBonusCardBinding.moonBonusBadge;
                Intrinsics.checkNotNullExpressionValue(moonBonusBadge, "moonBonusBadge");
                moonBonusBadge.setVisibility(8);
                showStateIcon(R.drawable.moon_bonus_ic_clock, MoonBonusesScreen.Companion.getTIMER_COLOR());
                moonBonusCardBinding.moonBonusStateText.setTypeface(moonBonusesScreen.boldFont);
                moonBonusCardBinding.moonBonusStateText.setTextColor(MoonBonusesScreen.Companion.getTIMER_COLOR());
                moonBonusCardBinding.moonBonusStateText.setText(MoonBonusesMapper.INSTANCE.formatTimer(MoonBonusesMapper.INSTANCE.secondsLeft(active, j)));
            } else if (z) {
                this.background.setStyle(MoonBonusCardBackground.Style.READY);
                this.background.setProgress(0.0f);
                moonBonusCardBinding.moonBonusIcon.setAlpha(1.0f);
                moonBonusCardBinding.moonBonusTitle.setTextColor(-1);
                ImageView moonBonusStateIcon = moonBonusCardBinding.moonBonusStateIcon;
                Intrinsics.checkNotNullExpressionValue(moonBonusStateIcon, "moonBonusStateIcon");
                moonBonusStateIcon.setVisibility(8);
                MoonBonusBadgeView moonBonusBadge2 = moonBonusCardBinding.moonBonusBadge;
                Intrinsics.checkNotNullExpressionValue(moonBonusBadge2, "moonBonusBadge");
                moonBonusBadge2.setVisibility(0);
                moonBonusCardBinding.moonBonusBadge.setCount(((MoonBonusState.Ready) state).getCount());
                moonBonusCardBinding.moonBonusStateText.setTypeface(moonBonusesScreen.boldFont);
                moonBonusCardBinding.moonBonusStateText.setTextColor(MoonBonusesScreen.Companion.getREADY_COLOR());
                MoonBonusTextView moonBonusTextView = moonBonusCardBinding.moonBonusStateText;
                String string = moonBonusesScreen.context.getString(R.string.moon_bonus_ready);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                moonBonusTextView.setText(string);
            } else if (!Intrinsics.areEqual(state, MoonBonusState.Locked.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            } else {
                this.background.setStyle(MoonBonusCardBackground.Style.LOCKED);
                this.background.setProgress(0.0f);
                moonBonusCardBinding.moonBonusIcon.setAlpha(0.3f);
                moonBonusCardBinding.moonBonusTitle.setTextColor(MoonBonusesScreen.Companion.getLOCKED_TITLE_COLOR());
                MoonBonusBadgeView moonBonusBadge3 = moonBonusCardBinding.moonBonusBadge;
                Intrinsics.checkNotNullExpressionValue(moonBonusBadge3, "moonBonusBadge");
                moonBonusBadge3.setVisibility(8);
                showStateIcon(R.drawable.moon_bonus_ic_lock, MoonBonusesScreen.Companion.getLOCKED_STATE_COLOR());
                moonBonusCardBinding.moonBonusStateText.setTypeface(moonBonusesScreen.mediumFont);
                moonBonusCardBinding.moonBonusStateText.setTextColor(MoonBonusesScreen.Companion.getLOCKED_STATE_COLOR());
                MoonBonusTextView moonBonusTextView2 = moonBonusCardBinding.moonBonusStateText;
                String string2 = moonBonusesScreen.context.getString(R.string.moon_bonus_locked);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                moonBonusTextView2.setText(string2);
            }
        }

        private final void playPress() {
            LinearLayout root = this.binding.getRoot();
            root.animate().cancel();
            root.setScaleX(0.94f);
            root.setScaleY(0.94f);
            root.animate().scaleX(1.0f).scaleY(1.0f).setDuration(160L).start();
        }

        private final void showStateIcon(int i, int i2) {
            ImageView imageView = this.binding.moonBonusStateIcon;
            Intrinsics.checkNotNull(imageView);
            imageView.setVisibility(0);
            imageView.setImageDrawable(ContextCompat.getDrawable(imageView.getContext(), i));
            ImageViewCompat.setImageTintList(imageView, ColorStateList.valueOf(i2));
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/arizonagames/feature/arizona/moonbonuses/MoonBonusesScreen$Spawner;", "Lru/mrlargha/commonui/core/UIElementAbstractSpawner;", "<init>", "()V", "create", "Lru/mrlargha/commonui/core/SAMPUIElement;", "targetActivity", "Landroid/app/Activity;", "backendID", "", "correctIds", "", "Lru/mrlargha/commonui/core/UIElementID;", "getCorrectIds", "()Ljava/util/Set;", "moon-bonuses"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Spawner extends UIElementAbstractSpawner {
        private final Set<UIElementID> correctIds = SetsKt.setOf(UIElementID.ARIZONA_MOON_BONUSES);

        @Override
        public SAMPUIElement create(Activity targetActivity, int i) {
            Intrinsics.checkNotNullParameter(targetActivity, "targetActivity");
            return new MoonBonusesScreen(targetActivity, i);
        }

        @Override
        public Set<UIElementID> getCorrectIds() {
            return this.correctIds;
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0015\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u001e\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0016\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\u0018\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0011\u0010\u001a\u001a\u00020\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/arizonagames/feature/arizona/moonbonuses/MoonBonusesScreen$Companion;", "", "<init>", "()V", "TITLE_PX", "", "TITLE_MIN_PX", "STATE_PX", "STATE_ICON_PX", "ROW_GAP_PX", "TICK_MS", "", "PENDING_MS", "PRESS_SCALE", "PRESS_MS", "LOCKED_ICON_ALPHA", "TIMER_COLOR", "", "getTIMER_COLOR", "()I", "READY_COLOR", "getREADY_COLOR", "LOCKED_TITLE_COLOR", "getLOCKED_TITLE_COLOR", "LOCKED_STATE_COLOR", "getLOCKED_STATE_COLOR", "HUD_RIGHT_WIDGETS", "", "getHUD_RIGHT_WIDGETS", "()[I", "now", "moon-bonuses"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int getTIMER_COLOR() {
            return MoonBonusesScreen.TIMER_COLOR;
        }

        public final int getREADY_COLOR() {
            return MoonBonusesScreen.READY_COLOR;
        }

        public final int getLOCKED_TITLE_COLOR() {
            return MoonBonusesScreen.LOCKED_TITLE_COLOR;
        }

        public final int getLOCKED_STATE_COLOR() {
            return MoonBonusesScreen.LOCKED_STATE_COLOR;
        }

        public final int[] getHUD_RIGHT_WIDGETS() {
            return MoonBonusesScreen.HUD_RIGHT_WIDGETS;
        }

        public final long now() {
            return SystemClock.elapsedRealtime();
        }
    }
}

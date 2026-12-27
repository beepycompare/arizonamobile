package ru.mrlargha.commonui.elements.hud.presentation.hud_screens.counter;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.BitmapShader;
import android.graphics.Color;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.CountDownTimer;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.TextWatcher;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.ui.spatial.RectListKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ru.mrlargha.commonui.R;
import ru.mrlargha.commonui.core.IBackendNotifier;
import ru.mrlargha.commonui.databinding.HudCounterBinding;
import ru.mrlargha.commonui.databinding.HudCounterDamageAssessmentBinding;
import ru.mrlargha.commonui.databinding.HudCounterEpidemicZoneBinding;
import ru.mrlargha.commonui.databinding.HudCounterEpidemicZoneTaskBinding;
import ru.mrlargha.commonui.databinding.HudCounterItemBinding;
import ru.mrlargha.commonui.databinding.HudCounterPlagueShipBinding;
import ru.mrlargha.commonui.databinding.HudCounterPlagueShipCrewItemBinding;
import ru.mrlargha.commonui.databinding.HudCounterPlagueZoneBinding;
import ru.mrlargha.commonui.databinding.HudCounterSantaCarBinding;
import ru.mrlargha.commonui.databinding.HudCounterTeamScoreBinding;
import ru.mrlargha.commonui.databinding.HudCounterTofuCoolingBinding;
import ru.mrlargha.commonui.databinding.HudCounterWerewolfRoleBinding;
import ru.mrlargha.commonui.databinding.HudTaximeterBinding;
import ru.mrlargha.commonui.databinding.HudTaximeterContainerBinding;
import ru.mrlargha.commonui.databinding.HudTaximeterStopwatchBinding;
import ru.mrlargha.commonui.elements.hud.presentation.TypeTaximeter;
import ru.mrlargha.commonui.elements.hud.presentation.TypeTaximeterValue;
import ru.mrlargha.commonui.elements.hud.presentation.models.TaximeterModel;
import ru.mrlargha.commonui.elements.hud.presentation.view.RodinaTrainSpeedGaugeView;
import ru.mrlargha.commonui.utils.MapperKt;
import ru.mrlargha.commonui.utils.UtilsKt;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
import ru.mrlargha.feature.arizona.cases.pages.adapters.CasesSameCasesAdapter;
@Metadata(d1 = {"\u0000Î\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u0000 \u0094\u00012\u00020\u0001:\u0002\u0094\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)J\u0018\u0010*\u001a\u0004\u0018\u00010\u00012\u0006\u0010(\u001a\u00020)2\u0006\u0010+\u001a\u00020\rJ\u0018\u0010,\u001a\n \u0012*\u0004\u0018\u00010\u000b0\u000b2\u0006\u0010-\u001a\u00020\u0003H\u0002J\u0018\u0010.\u001a\n \u0012*\u0004\u0018\u00010\u000b0\u000b2\u0006\u0010/\u001a\u00020\u0003H\u0002J\u000e\u00100\u001a\u00020'2\u0006\u0010-\u001a\u00020\u0003J\u0010\u00101\u001a\u00020'2\u0006\u00102\u001a\u00020)H\u0002J\u000e\u00103\u001a\u00020\u00012\u0006\u00102\u001a\u00020)J\u000e\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\u0003J\b\u00107\u001a\u00020'H\u0002J[\u00108\u001a\u00020'2\u0006\u00109\u001a\u00020\u00032\u0006\u0010:\u001a\u00020\u00032\n\b\u0002\u0010;\u001a\u0004\u0018\u00010\u00032\u0006\u0010<\u001a\u00020)2\n\b\u0002\u0010=\u001a\u0004\u0018\u00010)2\b\b\u0002\u0010>\u001a\u00020)2\b\b\u0002\u0010?\u001a\u00020\r2\b\b\u0002\u0010@\u001a\u00020\u0003H\u0002¢\u0006\u0002\u0010AJ<\u0010B\u001a\u00020'2\u0006\u0010C\u001a\u00020\u00032\u0006\u0010D\u001a\u00020\u00032\u0006\u0010E\u001a\u00020\u00032\u0006\u0010F\u001a\u00020)2\b\b\u0002\u0010@\u001a\u00020\u00032\b\b\u0002\u0010G\u001a\u00020\rH\u0002JÇ\u0001\u0010H\u001a\u00020'2\u0006\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020J2\f\b\u0001\u0010;\u001a\u00020\u0003:\u0002\bL2\u000e\b\u0003\u0010M\u001a\u0004\u0018\u00010\u0003:\u0002\bL2\u000e\b\u0003\u0010N\u001a\u0004\u0018\u00010\u0003:\u0002\bL2\f\b\u0001\u0010O\u001a\u00020\u0003:\u0002\bP2\f\b\u0003\u0010Q\u001a\u00020\u0003:\u0002\bP2\f\b\u0001\u0010@\u001a\u00020\u0003:\u0002\bR2\f\b\u0003\u0010S\u001a\u00020\u0003:\u0002\bR2\n\b\u0002\u0010T\u001a\u0004\u0018\u00010)2\n\b\u0002\u0010U\u001a\u0004\u0018\u00010)2\n\b\u0002\u0010V\u001a\u0004\u0018\u00010)2\u000e\b\u0003\u0010W\u001a\u0004\u0018\u00010\u0003:\u0002\bL2\u000e\b\u0003\u0010X\u001a\u0004\u0018\u00010\u0003:\u0002\bLH\u0002¢\u0006\u0002\u0010YJq\u0010Z\u001a\u00020'2\u0006\u0010[\u001a\u00020\\2\u0006\u0010]\u001a\u00020J2\u000e\b\u0001\u0010^\u001a\u0004\u0018\u00010\u0003:\u0002\bL2\f\b\u0001\u0010F\u001a\u00020\u0003:\u0002\bP2\f\b\u0001\u0010@\u001a\u00020\u0003:\u0002\bR2\n\b\u0002\u0010T\u001a\u0004\u0018\u00010)2\n\b\u0002\u0010V\u001a\u0004\u0018\u00010)2\u000e\b\u0003\u0010W\u001a\u0004\u0018\u00010\u0003:\u0002\bLH\u0002¢\u0006\u0002\u0010_J\b\u0010`\u001a\u00020'H\u0002J\u0016\u0010a\u001a\b\u0012\u0004\u0012\u00020\u00140b2\u0006\u0010[\u001a\u00020\\H\u0002J\n\u0010c\u001a\u00020\u0003*\u00020\u0003J/\u0010d\u001a\u00020'*\u00020e2\u000e\b\u0003\u0010f\u001a\u0004\u0018\u00010\u0003:\u0002\bg2\u000e\b\u0003\u0010h\u001a\u0004\u0018\u00010\u0003:\u0002\bg¢\u0006\u0002\u0010iJ\u000e\u0010j\u001a\u00020'2\u0006\u0010k\u001a\u00020)J\u000e\u0010l\u001a\u00020'2\u0006\u0010(\u001a\u00020)J\b\u0010m\u001a\u00020'H\u0002J,\u0010n\u001a\u00020'2\u0006\u0010o\u001a\u00020p2\f\b\u0001\u0010W\u001a\u00020\u0003:\u0002\bL2\f\b\u0001\u0010q\u001a\u00020\u0003:\u0002\brH\u0002J\u0010\u0010s\u001a\u00020'2\u0006\u0010t\u001a\u00020uH\u0002J\u0018\u0010v\u001a\u00020'2\u0006\u0010o\u001a\u00020p2\u0006\u0010w\u001a\u00020\u0003H\u0002J\u0010\u0010x\u001a\u00020'2\u0006\u0010y\u001a\u00020\rH\u0002J \u0010z\u001a\u00020'2\u0006\u0010o\u001a\u00020p2\u0006\u0010{\u001a\u00020\u00032\u0006\u0010|\u001a\u00020\rH\u0002J\u0017\u0010}\u001a\u0004\u0018\u00010'2\u0006\u0010t\u001a\u00020uH\u0002¢\u0006\u0002\u0010~J\u0011\u0010\u007f\u001a\u00020'2\u0007\u0010\u0080\u0001\u001a\u00020\u0003H\u0002J\u0016\u0010\u0081\u0001\u001a\u000f\u0012\u000b\u0012\t0\u0082\u0001¢\u0006\u0003\b\u0083\u00010bH\u0002J\t\u0010\u0084\u0001\u001a\u00020'H\u0002J\u0012\u0010\u0085\u0001\u001a\u00020'2\u0007\u0010\u0080\u0001\u001a\u00020\u0003H\u0002J\t\u0010\u0086\u0001\u001a\u00020'H\u0002J\u0011\u0010\u0087\u0001\u001a\u00020'2\u0006\u0010t\u001a\u00020uH\u0002J\u0011\u0010\u0088\u0001\u001a\u00020\r2\u0006\u0010t\u001a\u00020uH\u0002J\u0012\u0010\u0089\u0001\u001a\u00020'2\u0007\u0010\u008a\u0001\u001a\u00020 H\u0002J\t\u0010\u008b\u0001\u001a\u00020'H\u0002J\u0011\u0010\u008c\u0001\u001a\u00020'2\u0006\u0010t\u001a\u00020uH\u0002J\u001a\u0010\u008d\u0001\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010b2\u0007\u0010\u008e\u0001\u001a\u00020)H\u0002J\u0018\u0010\u008f\u0001\u001a\u00020'2\r\u0010\u0090\u0001\u001a\b\u0012\u0004\u0012\u00020\r0bH\u0002J\u0011\u0010\u0091\u0001\u001a\u00020'2\u0006\u00106\u001a\u00020 H\u0002J\u0012\u0010\u0092\u0001\u001a\u00020'2\u0007\u0010\u0093\u0001\u001a\u00020\u0003H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\n \u0012*\u0004\u0018\u00010\u00110\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010!\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0012\u0010#\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0004\n\u0002\u0010$R\u0012\u0010%\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0004\n\u0002\u0010$¨\u0006\u0095\u0001"}, d2 = {"Lru/mrlargha/commonui/elements/hud/presentation/hud_screens/counter/HudCounter;", "", "backendID", "", "binding", "Lru/mrlargha/commonui/databinding/HudTaximeterBinding;", "backendNotifier", "Lru/mrlargha/commonui/core/IBackendNotifier;", "<init>", "(ILru/mrlargha/commonui/databinding/HudTaximeterBinding;Lru/mrlargha/commonui/core/IBackendNotifier;)V", "taximeterTimer", "Landroid/os/CountDownTimer;", "isRunningTaxiTimer", "", "typeTaximeterValue", "Lru/mrlargha/commonui/elements/hud/presentation/TypeTaximeterValue;", "context", "Landroid/content/Context;", "kotlin.jvm.PlatformType", "firstTextView", "Landroid/widget/TextView;", "secondTextView", "titleTextView", "isTimer", "damageAssessmentBinder", "Lru/mrlargha/commonui/elements/hud/presentation/hud_screens/counter/HudDamageAssessmentBinder;", "santaCarBinder", "Lru/mrlargha/commonui/elements/hud/presentation/hud_screens/counter/HudSantaCarBinder;", "eventCountersBinder", "Lru/mrlargha/commonui/elements/hud/presentation/hud_screens/counter/HudEventCountersBinder;", "isPlagueShipCleanup", "currentType", "Lru/mrlargha/commonui/elements/hud/presentation/TypeTaximeter;", "isDriftCounter", "()Z", "werewolfPoints", "Ljava/lang/Integer;", "werewolfMaxPoints", "setTaximeterVisibility", "", "data", "", "setTaximeterCounterType", "isCountDown", "startTaxiTimerCountdown", "seconds", "startTaxiTimerCountUp", "initialElapsedSeconds", "stopTaxiTimer", "setTimerText", "text", "setTaxiPrice", "setTaximeterType", "Lru/mrlargha/commonui/databinding/HudTaximeterContainerBinding;", "type", "setupTofuCoolingProgressBar", "setTaximeterLayoutType", "sumBg", "timerBg", "bg", "timeTextColor", "sumTitleText", "sumTextColor", "isBigTextSize", TtmlNode.ATTR_TTS_FONT_FAMILY, "(IILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V", "setDemorganType", "titleImage", "containerImage", "containerBg", "textColor", "isScaleBg", "setCounterType", "firstItemType", "Lru/mrlargha/commonui/elements/hud/presentation/hud_screens/counter/HudCounterItemType;", "secondItemType", "Landroidx/annotation/DrawableRes;", "mainItemBg", "secondItemBg", "mainTextColor", "Landroidx/annotation/ColorInt;", "secondTextColor", "Landroidx/annotation/FontRes;", "secondFontFamily", "titleText", "secondTitleText", "iconText", "icon", "secondIcon", "(Lru/mrlargha/commonui/elements/hud/presentation/hud_screens/counter/HudCounterItemType;Lru/mrlargha/commonui/elements/hud/presentation/hud_screens/counter/HudCounterItemType;ILjava/lang/Integer;Ljava/lang/Integer;IIIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "setCounterItemType", "itemBinding", "Lru/mrlargha/commonui/databinding/HudCounterItemBinding;", "itemType", "itemBg", "(Lru/mrlargha/commonui/databinding/HudCounterItemBinding;Lru/mrlargha/commonui/elements/hud/presentation/hud_screens/counter/HudCounterItemType;Ljava/lang/Integer;IILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "setDefaultCounterType", "getCounterTextList", "", "dpToPx", "updateViewSize", "Landroid/view/View;", "widthRes", "Landroidx/annotation/DimenRes;", "heightRes", "(Landroid/view/View;Ljava/lang/Integer;Ljava/lang/Integer;)V", "setTitle", "title", "setAdditionalInfo", "setupEpidemicZone", "bindEpidemicTask", "task", "Lru/mrlargha/commonui/databinding/HudCounterEpidemicZoneTaskBinding;", Constants.ScionAnalytics.PARAM_LABEL, "Landroidx/annotation/StringRes;", "bindEpidemicZoneInfo", "json", "Lorg/json/JSONObject;", "setEpidemicPercent", "value", "setEpidemicPatientZero", "isFound", "setEpidemicTaskState", "percent", "isDone", "bindPlagueShipInfo", "(Lorg/json/JSONObject;)Lkotlin/Unit;", "setPlagueShipStage", "stage", "plagueShipCrew", "Lru/mrlargha/commonui/databinding/HudCounterPlagueShipCrewItemBinding;", "Lkotlin/jvm/internal/EnhancedNullability;", "setupPlagueShip", "setPlagueStage", "setupTeamScore", "bindTeamScoreInfo", "bindWerewolfInfo", "applyWerewolfRole", "role", "bindWerewolfScore", "bindGhostRiftInfo", "parseBooleanArrayPayload", "payload", "bindTofuAdditionalIndicators", "flags", "setVisible", "placeFirefighterTimer", FirebaseAnalytics.Param.INDEX, "Companion", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class HudCounter {
    @Deprecated
    public static final int EPIDEMIC_DONE_COLOR = -7544678;
    @Deprecated
    public static final int EPIDEMIC_ICON_COLOR = -2565419;
    @Deprecated
    public static final String GHOST_RIFT_TOTAL_COLOR = "#8C929C";
    @Deprecated
    public static final float PLAGUE_SHIP_DEAD_ALPHA = 0.45f;
    @Deprecated
    public static final int PLAGUE_STAGE_CLEANUP = 2;
    @Deprecated
    public static final int PLAGUE_STAGE_OUTBREAK = 1;
    @Deprecated
    public static final String TAG = "HudCounter";
    @Deprecated
    public static final String TOFU_INDICATOR_FALSE_COLOR = "#FF5A6A";
    @Deprecated
    public static final String TOFU_INDICATOR_TRUE_COLOR = "#7CFF4A";
    @Deprecated
    public static final String WEREWOLF_ROLE_HUMAN = "human";
    @Deprecated
    public static final String WEREWOLF_ROLE_WEREWOLF = "werewolf";
    private final int backendID;
    private final IBackendNotifier backendNotifier;
    private final HudTaximeterBinding binding;
    private final Context context;
    private TypeTaximeter currentType;
    private final HudDamageAssessmentBinder damageAssessmentBinder;
    private final HudEventCountersBinder eventCountersBinder;
    private TextView firstTextView;
    private boolean isPlagueShipCleanup;
    private boolean isRunningTaxiTimer;
    private boolean isTimer;
    private final HudSantaCarBinder santaCarBinder;
    private TextView secondTextView;
    private CountDownTimer taximeterTimer;
    private TextView titleTextView;
    private TypeTaximeterValue typeTaximeterValue;
    private Integer werewolfMaxPoints;
    private Integer werewolfPoints;
    private static final Companion Companion = new Companion(null);
    private static final List<String> TEAM_SCORE_BLUE_COLORS = CollectionsKt.listOf((Object[]) new String[]{"#4193F1", "#2A7CDA"});

    @Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
    public static final class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;
        public static final int[] $EnumSwitchMapping$1;
        public static final int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[TypeTaximeterValue.values().length];
            try {
                iArr[TypeTaximeterValue.PRISE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TypeTaximeterValue.PERCENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[TypeTaximeter.values().length];
            try {
                iArr2[TypeTaximeter.TAXI.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[TypeTaximeter.BUS.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[TypeTaximeter.TRUCK.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[TypeTaximeter.DELIVERY.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[TypeTaximeter.DRIFT_POINT.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[TypeTaximeter.HALLOWEEN.ordinal()] = 6;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[TypeTaximeter.DEMORGAN.ordinal()] = 7;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[TypeTaximeter.ARMY_SECOND.ordinal()] = 8;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[TypeTaximeter.EASTER_RELAY.ordinal()] = 9;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[TypeTaximeter.FARMER_HEALTH.ordinal()] = 10;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[TypeTaximeter.SOCCER_GOALS.ordinal()] = 11;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[TypeTaximeter.EASTER_CHICKEN.ordinal()] = 12;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[TypeTaximeter.AIRPLANE.ordinal()] = 13;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[TypeTaximeter.RECORDING.ordinal()] = 14;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr2[TypeTaximeter.INTERCEPTION_DATA.ordinal()] = 15;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr2[TypeTaximeter.KILLING_ALIENS.ordinal()] = 16;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr2[TypeTaximeter.SPACE_RACE_1.ordinal()] = 17;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr2[TypeTaximeter.SPACE_RACE_2.ordinal()] = 18;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr2[TypeTaximeter.HEIGHT.ordinal()] = 19;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr2[TypeTaximeter.NOISE_LEVEL.ordinal()] = 20;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr2[TypeTaximeter.ACCUMULATED_ENERGY.ordinal()] = 21;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr2[TypeTaximeter.DISTANCE_TO_HOME.ordinal()] = 22;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr2[TypeTaximeter.BUS_CONDITION.ordinal()] = 23;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr2[TypeTaximeter.KILLED_ZOMBIES.ordinal()] = 24;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr2[TypeTaximeter.ZOMBIE_MODE.ordinal()] = 25;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr2[TypeTaximeter.HALLOWEENS_COINS.ordinal()] = 26;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr2[TypeTaximeter.LORD_RINGS.ordinal()] = 27;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr2[TypeTaximeter.GHOSTS.ordinal()] = 28;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr2[TypeTaximeter.FRANCLIN_STEIN.ordinal()] = 29;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr2[TypeTaximeter.CONDITION_SLED.ordinal()] = 30;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr2[TypeTaximeter.CONDITION_PACKAGE.ordinal()] = 31;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr2[TypeTaximeter.ROLLING_SNOWBALL.ordinal()] = 32;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr2[TypeTaximeter.DELIVERY_GIFTS.ordinal()] = 33;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr2[TypeTaximeter.BROKING_ICE.ordinal()] = 34;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr2[TypeTaximeter.NEW_YEAR_TAXI.ordinal()] = 35;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                iArr2[TypeTaximeter.SEARCH_CRYSTALS.ordinal()] = 36;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                iArr2[TypeTaximeter.BASE_JUMPING.ordinal()] = 37;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                iArr2[TypeTaximeter.SUPPLY.ordinal()] = 38;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                iArr2[TypeTaximeter.SHOOTING_GALLERY.ordinal()] = 39;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                iArr2[TypeTaximeter.COMBINE_CONDITION.ordinal()] = 40;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                iArr2[TypeTaximeter.ESCAPE.ordinal()] = 41;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                iArr2[TypeTaximeter.TOFU_COOLING.ordinal()] = 42;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                iArr2[TypeTaximeter.RACE_POSITION.ordinal()] = 43;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                iArr2[TypeTaximeter.SANTA_CAR.ordinal()] = 44;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                iArr2[TypeTaximeter.DAMAGE_ASSESSMENT.ordinal()] = 45;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                iArr2[TypeTaximeter.BIMO_DEFENSE.ordinal()] = 46;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                iArr2[TypeTaximeter.LUMINA_ESCORT.ordinal()] = 47;
            } catch (NoSuchFieldError unused49) {
            }
            try {
                iArr2[TypeTaximeter.VICTOR_CHASE.ordinal()] = 48;
            } catch (NoSuchFieldError unused50) {
            }
            try {
                iArr2[TypeTaximeter.DOOR_HACK.ordinal()] = 49;
            } catch (NoSuchFieldError unused51) {
            }
            try {
                iArr2[TypeTaximeter.SHIELD_SUBSTATIONS.ordinal()] = 50;
            } catch (NoSuchFieldError unused52) {
            }
            try {
                iArr2[TypeTaximeter.BOSS_KRAMP.ordinal()] = 51;
            } catch (NoSuchFieldError unused53) {
            }
            try {
                iArr2[TypeTaximeter.BOSS_VICTOR.ordinal()] = 52;
            } catch (NoSuchFieldError unused54) {
            }
            try {
                iArr2[TypeTaximeter.CHARITY_COVERAGE.ordinal()] = 53;
            } catch (NoSuchFieldError unused55) {
            }
            try {
                iArr2[TypeTaximeter.DRIFT.ordinal()] = 54;
            } catch (NoSuchFieldError unused56) {
            }
            try {
                iArr2[TypeTaximeter.FIRE_FIGHTER_GATHERING.ordinal()] = 55;
            } catch (NoSuchFieldError unused57) {
            }
            try {
                iArr2[TypeTaximeter.FIRE_FIGHTER_CHECK.ordinal()] = 56;
            } catch (NoSuchFieldError unused58) {
            }
            try {
                iArr2[TypeTaximeter.FIRE_FIGHTER_CHECKING.ordinal()] = 57;
            } catch (NoSuchFieldError unused59) {
            }
            try {
                iArr2[TypeTaximeter.WEREWOLF_HUMAN.ordinal()] = 58;
            } catch (NoSuchFieldError unused60) {
            }
            try {
                iArr2[TypeTaximeter.WEREWOLF.ordinal()] = 59;
            } catch (NoSuchFieldError unused61) {
            }
            try {
                iArr2[TypeTaximeter.PLAGUE_ZONE.ordinal()] = 60;
            } catch (NoSuchFieldError unused62) {
            }
            try {
                iArr2[TypeTaximeter.PLAGUE_SHIP.ordinal()] = 61;
            } catch (NoSuchFieldError unused63) {
            }
            try {
                iArr2[TypeTaximeter.EPIDEMIC_ZONE.ordinal()] = 62;
            } catch (NoSuchFieldError unused64) {
            }
            try {
                iArr2[TypeTaximeter.GHOST_RIFT.ordinal()] = 63;
            } catch (NoSuchFieldError unused65) {
            }
            try {
                iArr2[TypeTaximeter.TEAM_SCORE.ordinal()] = 64;
            } catch (NoSuchFieldError unused66) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[HudCounterItemType.values().length];
            try {
                iArr3[HudCounterItemType.SIMPLE_TEXT.ordinal()] = 1;
            } catch (NoSuchFieldError unused67) {
            }
            try {
                iArr3[HudCounterItemType.ICON_WITH_TEXT.ordinal()] = 2;
            } catch (NoSuchFieldError unused68) {
            }
            try {
                iArr3[HudCounterItemType.TITLE_WITH_TEXT.ordinal()] = 3;
            } catch (NoSuchFieldError unused69) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    public HudCounter(int i, HudTaximeterBinding binding, IBackendNotifier backendNotifier) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(backendNotifier, "backendNotifier");
        this.backendID = i;
        this.binding = binding;
        this.backendNotifier = backendNotifier;
        this.typeTaximeterValue = TypeTaximeterValue.PRISE;
        this.context = binding.getRoot().getContext();
        this.isTimer = true;
        HudCounterDamageAssessmentBinding damageAssessment = binding.damageAssessment;
        Intrinsics.checkNotNullExpressionValue(damageAssessment, "damageAssessment");
        this.damageAssessmentBinder = new HudDamageAssessmentBinder(damageAssessment);
        HudCounterSantaCarBinding santaCar = binding.santaCar;
        Intrinsics.checkNotNullExpressionValue(santaCar, "santaCar");
        this.santaCarBinder = new HudSantaCarBinder(santaCar);
        this.eventCountersBinder = new HudEventCountersBinder(binding);
        this.currentType = TypeTaximeter.TAXI;
    }

    private final boolean isDriftCounter() {
        return this.currentType == TypeTaximeter.DRIFT_POINT || this.currentType == TypeTaximeter.DRIFT;
    }

    public final void setTaximeterVisibility(String data) {
        int i;
        Intrinsics.checkNotNullParameter(data, "data");
        HudTaximeterBinding hudTaximeterBinding = this.binding;
        LinearLayout btnNext = hudTaximeterBinding.hudTaximeterLayoutContainer.btnNext;
        Intrinsics.checkNotNullExpressionValue(btnNext, "btnNext");
        btnNext.setVisibility(8);
        if (UtilsKt.isArizonaType()) {
            i = Integer.parseInt(data);
        } else {
            TaximeterModel taximeterModel = (TaximeterModel) MapperKt.toModel(data, TaximeterModel.class);
            int show = taximeterModel.getShow();
            if (!isDriftCounter() && taximeterModel.getButtonText().length() > 0) {
                LinearLayout btnNext2 = hudTaximeterBinding.hudTaximeterLayoutContainer.btnNext;
                Intrinsics.checkNotNullExpressionValue(btnNext2, "btnNext");
                btnNext2.setVisibility(0);
                hudTaximeterBinding.hudTaximeterLayoutContainer.tvType.setText(taximeterModel.getButtonText());
            }
            i = show;
        }
        if (i == 0) {
            hudTaximeterBinding.getRoot().setVisibility(8);
            CountDownTimer countDownTimer = this.taximeterTimer;
            if (countDownTimer != null) {
                if (countDownTimer == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("taximeterTimer");
                    countDownTimer = null;
                }
                countDownTimer.cancel();
            }
            this.eventCountersBinder.clear();
            return;
        }
        hudTaximeterBinding.getRoot().setVisibility(0);
    }

    public final Object setTaximeterCounterType(String data, boolean z) {
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(data, "data");
        HudTaximeterBinding hudTaximeterBinding = this.binding;
        if ((!z || !this.eventCountersBinder.bindCountdown(this.currentType, data)) && (intOrNull = StringsKt.toIntOrNull(data)) != null) {
            int intValue = intOrNull.intValue();
            if (UtilsKt.isArizonaType()) {
                if (!this.isTimer) {
                    TextView textView = this.firstTextView;
                    if (textView != null) {
                        textView.setText(String.valueOf(intValue));
                        Unit unit = Unit.INSTANCE;
                    } else {
                        hudTaximeterBinding.hudTaximeterLayoutContainer.tvTaximeterTime.setText(String.valueOf(intValue));
                        hudTaximeterBinding.hudTaximeterArmySecond.tvArmySecondTimer.setText(String.valueOf(intValue));
                        HudCounterItemBinding firstItem = this.binding.counter.firstItem;
                        Intrinsics.checkNotNullExpressionValue(firstItem, "firstItem");
                        List<TextView> counterTextList = getCounterTextList(firstItem);
                        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(counterTextList, 10));
                        for (TextView textView2 : counterTextList) {
                            textView2.setText(String.valueOf(intValue));
                            arrayList.add(Unit.INSTANCE);
                        }
                    }
                } else if (z) {
                    startTaxiTimerCountdown(intValue);
                } else {
                    startTaxiTimerCountUp(intValue);
                }
            } else {
                TextView textView3 = this.firstTextView;
                if (textView3 != null) {
                    textView3.setText(UtilsKt.formatTime(intValue * 1000));
                    Unit unit2 = Unit.INSTANCE;
                } else {
                    long j = intValue * 1000;
                    hudTaximeterBinding.hudTaximeterLayoutContainer.tvTaximeterTime.setText(UtilsKt.formatTime(j));
                    hudTaximeterBinding.hudTaximeterArmySecond.tvArmySecondTimer.setText(UtilsKt.formatTime(j));
                    HudCounterItemBinding firstItem2 = this.binding.counter.firstItem;
                    Intrinsics.checkNotNullExpressionValue(firstItem2, "firstItem");
                    List<TextView> counterTextList2 = getCounterTextList(firstItem2);
                    ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(counterTextList2, 10));
                    for (TextView textView4 : counterTextList2) {
                        textView4.setText(UtilsKt.formatTime(j));
                        arrayList2.add(Unit.INSTANCE);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    private final CountDownTimer startTaxiTimerCountdown(int i) {
        final HudTaximeterBinding hudTaximeterBinding = this.binding;
        CountDownTimer countDownTimer = null;
        if (this.isRunningTaxiTimer) {
            this.isRunningTaxiTimer = false;
            CountDownTimer countDownTimer2 = this.taximeterTimer;
            if (countDownTimer2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("taximeterTimer");
                countDownTimer2 = null;
            }
            countDownTimer2.cancel();
        }
        final long j = i * 1000;
        this.taximeterTimer = new CountDownTimer(j) {
            @Override
            public void onTick(long j2) {
                TextView textView;
                Log.d("taximeter", "onTickDownTick: " + UtilsKt.formatTime(j2));
                textView = HudCounter.this.firstTextView;
                if (textView != null) {
                    textView.setText(UtilsKt.formatTime(j2));
                    return;
                }
                HudTaximeterBinding hudTaximeterBinding2 = hudTaximeterBinding;
                hudTaximeterBinding2.hudTaximeterLayoutContainer.tvTaximeterTime.setText(UtilsKt.formatTime(j2));
                hudTaximeterBinding2.hudTaximeterArmySecond.tvArmySecondTimer.setText(UtilsKt.formatTime(j2));
                hudTaximeterBinding2.counter.firstItem.tvSimpleTime.setText(UtilsKt.formatTime(j2));
            }

            @Override
            public void onFinish() {
                HudCounter.this.isRunningTaxiTimer = false;
                HudCounter.this.setTimerText(UtilsKt.formatTime(0L));
            }
        };
        TextView textView = this.firstTextView;
        if (textView != null) {
            textView.setText(UtilsKt.formatTime(j));
        } else {
            hudTaximeterBinding.hudTaximeterLayoutContainer.tvTaximeterTime.setText(UtilsKt.formatTime(j));
            hudTaximeterBinding.hudTaximeterArmySecond.tvArmySecondTimer.setText(UtilsKt.formatTime(j));
            hudTaximeterBinding.counter.firstItem.tvSimpleTime.setText(UtilsKt.formatTime(j));
        }
        this.isRunningTaxiTimer = true;
        CountDownTimer countDownTimer3 = this.taximeterTimer;
        if (countDownTimer3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("taximeterTimer");
        } else {
            countDownTimer = countDownTimer3;
        }
        return countDownTimer.start();
    }

    private final CountDownTimer startTaxiTimerCountUp(int i) {
        final HudTaximeterBinding hudTaximeterBinding = this.binding;
        CountDownTimer countDownTimer = null;
        if (this.isRunningTaxiTimer) {
            this.isRunningTaxiTimer = false;
            CountDownTimer countDownTimer2 = this.taximeterTimer;
            if (countDownTimer2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("taximeterTimer");
                countDownTimer2 = null;
            }
            countDownTimer2.cancel();
        }
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = RangesKt.coerceAtMost(i, 3599);
        final long j = (3600 - intRef.element) * 1000;
        this.taximeterTimer = new CountDownTimer(j) {
            @Override
            public void onTick(long j2) {
                TextView textView;
                if (Ref.IntRef.this.element >= r2) {
                    onFinish();
                    return;
                }
                String formatTime = UtilsKt.formatTime(Ref.IntRef.this.element * 1000);
                textView = this.firstTextView;
                if (textView != null) {
                    textView.setText(formatTime);
                } else {
                    HudTaximeterBinding hudTaximeterBinding2 = hudTaximeterBinding;
                    String str = formatTime;
                    hudTaximeterBinding2.hudTaximeterLayoutContainer.tvTaximeterTime.setText(str);
                    hudTaximeterBinding2.hudTaximeterArmySecond.tvArmySecondTimer.setText(str);
                    hudTaximeterBinding2.counter.firstItem.tvSimpleTime.setText(str);
                }
                Ref.IntRef.this.element++;
            }

            @Override
            public void onFinish() {
                TextView textView;
                this.isRunningTaxiTimer = false;
                String formatTime = UtilsKt.formatTime(Ref.IntRef.this.element * 1000);
                textView = this.firstTextView;
                if (textView != null) {
                    textView.setText(formatTime);
                    return;
                }
                HudTaximeterBinding hudTaximeterBinding2 = hudTaximeterBinding;
                String str = formatTime;
                hudTaximeterBinding2.hudTaximeterLayoutContainer.tvTaximeterTime.setText(str);
                hudTaximeterBinding2.hudTaximeterArmySecond.tvArmySecondTimer.setText(str);
                hudTaximeterBinding2.counter.firstItem.tvSimpleTime.setText(str);
            }
        };
        setTimerText(UtilsKt.formatTime(intRef.element * 1000));
        this.isRunningTaxiTimer = true;
        CountDownTimer countDownTimer3 = this.taximeterTimer;
        if (countDownTimer3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("taximeterTimer");
        } else {
            countDownTimer = countDownTimer3;
        }
        return countDownTimer.start();
    }

    public final void stopTaxiTimer(int i) {
        this.isRunningTaxiTimer = false;
        CountDownTimer countDownTimer = this.taximeterTimer;
        if (countDownTimer != null) {
            if (countDownTimer == null) {
                Intrinsics.throwUninitializedPropertyAccessException("taximeterTimer");
                countDownTimer = null;
            }
            countDownTimer.cancel();
        }
        setTimerText(UtilsKt.formatTime(i * 1000));
    }

    public final void setTimerText(String str) {
        HudTaximeterBinding hudTaximeterBinding = this.binding;
        TextView textView = this.firstTextView;
        if (textView != null) {
            textView.setText(str);
            return;
        }
        String str2 = str;
        hudTaximeterBinding.hudTaximeterLayoutContainer.tvTaximeterTime.setText(str2);
        hudTaximeterBinding.hudTaximeterArmySecond.tvArmySecondTimer.setText(str2);
        hudTaximeterBinding.counter.firstItem.tvSimpleTime.setText(str2);
    }

    public final Object setTaxiPrice(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        HudTaximeterContainerBinding hudTaximeterContainerBinding = this.binding.hudTaximeterLayoutContainer;
        HudCounterItemBinding secondItem = this.binding.counter.secondItem;
        Intrinsics.checkNotNullExpressionValue(secondItem, "secondItem");
        if (WhenMappings.$EnumSwitchMapping$0[this.typeTaximeterValue.ordinal()] == 2) {
            text = text + "%";
        }
        if (this.currentType == TypeTaximeter.SANTA_CAR) {
            this.santaCarBinder.bindPercent(text);
        } else if (this.currentType == TypeTaximeter.DAMAGE_ASSESSMENT) {
            this.damageAssessmentBinder.bindValue(text);
        } else if (!this.eventCountersBinder.bindValue(this.currentType, text)) {
            TextView textView = this.secondTextView;
            if (textView != null) {
                textView.setText(text);
            } else {
                String str = text;
                hudTaximeterContainerBinding.tvTaximeterSum.setText(str);
                List<TextView> counterTextList = getCounterTextList(secondItem);
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(counterTextList, 10));
                for (TextView textView2 : counterTextList) {
                    textView2.setText(str);
                    arrayList.add(Unit.INSTANCE);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public final HudTaximeterContainerBinding setTaximeterType(int i) {
        HudTaximeterContainerBinding hudTaximeterContainerBinding;
        HudTaximeterContainerBinding hudTaximeterContainerBinding2;
        HudTaximeterBinding hudTaximeterBinding = this.binding;
        setDefaultCounterType();
        ImageView ivGoalsIcon = hudTaximeterBinding.hudTaximeterArmySecond.ivGoalsIcon;
        Intrinsics.checkNotNullExpressionValue(ivGoalsIcon, "ivGoalsIcon");
        ivGoalsIcon.setVisibility(8);
        this.typeTaximeterValue = TypeTaximeterValue.PRISE;
        HudTaximeterContainerBinding hudTaximeterContainerBinding3 = hudTaximeterBinding.hudTaximeterLayoutContainer;
        ImageView ivDopIcon = hudTaximeterContainerBinding3.ivDopIcon;
        Intrinsics.checkNotNullExpressionValue(ivDopIcon, "ivDopIcon");
        ivDopIcon.setVisibility(8);
        TypeTaximeter valueOf = TypeTaximeter.Companion.valueOf(i);
        this.currentType = valueOf;
        this.eventCountersBinder.clear();
        if (isDriftCounter()) {
            LinearLayout btnNext = hudTaximeterContainerBinding3.btnNext;
            Intrinsics.checkNotNullExpressionValue(btnNext, "btnNext");
            btnNext.setVisibility(8);
        }
        this.werewolfPoints = null;
        this.werewolfMaxPoints = null;
        hudTaximeterContainerBinding3.btnNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                HudCounter.setTaximeterType$lambda$0$0$0(HudCounter.this, view);
            }
        });
        LinearLayout root = hudTaximeterContainerBinding3.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        root.setVisibility(0);
        FrameLayout root2 = hudTaximeterBinding.hudTaximeterArmySecond.getRoot();
        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
        root2.setVisibility(8);
        LinearLayout root3 = hudTaximeterBinding.hudTaximeterLayoutContainer.getRoot();
        Intrinsics.checkNotNullExpressionValue(root3, "getRoot(...)");
        root3.setVisibility(8);
        FrameLayout root4 = hudTaximeterBinding.counter.getRoot();
        Intrinsics.checkNotNullExpressionValue(root4, "getRoot(...)");
        root4.setVisibility(8);
        this.isTimer = true;
        this.firstTextView = null;
        this.secondTextView = null;
        switch (WhenMappings.$EnumSwitchMapping$1[valueOf.ordinal()]) {
            case 1:
                hudTaximeterContainerBinding = hudTaximeterContainerBinding3;
                this.isTimer = true;
                setTaximeterLayoutType$default(this, R.drawable.bg_taximeter_sum, R.drawable.bg_taximeter_time, null, "#FFDD28", null, "#000000", false, R.font.ds_digital, 84, null);
                Unit unit = Unit.INSTANCE;
                break;
            case 2:
                hudTaximeterContainerBinding = hudTaximeterContainerBinding3;
                this.isTimer = true;
                setTaximeterLayoutType$default(this, R.drawable.bg_taximeter_bus_sum, R.drawable.bg_taximeter_bus_time, null, "#28D8FF", null, "#000000", false, R.font.ds_digital, 84, null);
                Unit unit2 = Unit.INSTANCE;
                break;
            case 3:
                hudTaximeterContainerBinding = hudTaximeterContainerBinding3;
                this.isTimer = true;
                setTaximeterLayoutType$default(this, R.drawable.bg_taximeter_truck_sum, R.drawable.bg_taximeter_truck_time, null, "#ADFF2F", null, "#000000", false, R.font.ds_digital, 84, null);
                Unit unit3 = Unit.INSTANCE;
                break;
            case 4:
                hudTaximeterContainerBinding = hudTaximeterContainerBinding3;
                this.isTimer = true;
                setTaximeterLayoutType$default(this, R.drawable.bg_taximeter_delivery_summ, R.drawable.bg_taximeter_delivery_time, null, "#FF2372", null, "#000000", false, R.font.ds_digital, 84, null);
                Unit unit4 = Unit.INSTANCE;
                break;
            case 5:
                hudTaximeterContainerBinding = hudTaximeterContainerBinding3;
                this.isTimer = true;
                setTaximeterLayoutType$default(this, R.drawable.bg_taximeter_drift_summ, R.drawable.bg_taximeter_drift_time, null, "#FF5900", null, "#000000", false, R.font.ds_digital, 84, null);
                Unit unit5 = Unit.INSTANCE;
                break;
            case 6:
                hudTaximeterContainerBinding = hudTaximeterContainerBinding3;
                this.isTimer = true;
                setTaximeterLayoutType$default(this, R.drawable.bg_taximeter_halloween_summ, R.drawable.bg_taximeter_halloween_time, null, "#FF0000", null, "#000000", false, R.font.ds_digital, 84, null);
                Unit unit6 = Unit.INSTANCE;
                break;
            case 7:
                hudTaximeterContainerBinding = hudTaximeterContainerBinding3;
                this.isTimer = true;
                LinearLayout root5 = hudTaximeterContainerBinding.getRoot();
                Intrinsics.checkNotNullExpressionValue(root5, "getRoot(...)");
                root5.setVisibility(8);
                setDemorganType$default(this, R.drawable.hud_taximeter_stopwatch_demorgan_logo, R.drawable.hud_taximeter_stopwatch_demorgan_second_bg, R.drawable.hud_taximeter_stopwatch_demorgan_bg, "#FF4343", 0, false, 48, null);
                Unit unit7 = Unit.INSTANCE;
                break;
            case 8:
                hudTaximeterContainerBinding = hudTaximeterContainerBinding3;
                this.isTimer = true;
                LinearLayout root6 = hudTaximeterContainerBinding.getRoot();
                Intrinsics.checkNotNullExpressionValue(root6, "getRoot(...)");
                root6.setVisibility(8);
                setDemorganType$default(this, R.drawable.hud_taximeter_stopwatch_army_logo, R.drawable.hud_taximeter_stopwatch_army_second_bg, R.drawable.hud_taximeter_stopwatch_army_bg, "#75D100", 0, false, 48, null);
                Unit unit8 = Unit.INSTANCE;
                break;
            case 9:
                hudTaximeterContainerBinding = hudTaximeterContainerBinding3;
                this.isTimer = true;
                LinearLayout root7 = hudTaximeterContainerBinding.getRoot();
                Intrinsics.checkNotNullExpressionValue(root7, "getRoot(...)");
                root7.setVisibility(8);
                setDemorganType(R.drawable.hud_taximeter_stopwatch_easter_relay_logo, R.drawable.hud_taximeter_stopwatch_easter_relay_second_bg, R.drawable.hud_taximeter_stopwatch_easter_relay_bg, "#FFFFFF", R.font.harreegh_popped_cyrillic, true);
                Unit unit9 = Unit.INSTANCE;
                break;
            case 10:
                hudTaximeterContainerBinding = hudTaximeterContainerBinding3;
                this.isTimer = true;
                this.typeTaximeterValue = TypeTaximeterValue.PERCENT;
                ImageView imageView = hudTaximeterContainerBinding.ivDopIcon;
                imageView.setImageResource(R.drawable.hud_taximeter_farmer_health_heart_icon);
                Intrinsics.checkNotNull(imageView);
                imageView.setVisibility(0);
                setTaximeterLayoutType$default(this, R.drawable.hud_taximeter_farmer_health_sum, R.drawable.hud_taximeter_farmer_health_time, Integer.valueOf(R.drawable.hud_taximeter_farmer_health_bg), "#FFFFFF", this.context.getString(R.string.hud_health), null, false, 0, RodinaTrainSpeedGaugeView.MAX_SPEED_KMH, null);
                Unit unit10 = Unit.INSTANCE;
                break;
            case 11:
                this.isTimer = true;
                this.typeTaximeterValue = TypeTaximeterValue.TEXT;
                hudTaximeterContainerBinding = hudTaximeterContainerBinding3;
                ImageView imageView2 = hudTaximeterContainerBinding.ivDopIcon;
                imageView2.setImageResource(R.drawable.hud_taximeter_stopwatch_soccer_goals_icon);
                Intrinsics.checkNotNull(imageView2);
                imageView2.setVisibility(0);
                setTaximeterLayoutType$default(this, R.drawable.hud_taximeter_soccer_goals_sum, R.drawable.hud_taximeter_soccer_goals_time, Integer.valueOf(R.drawable.hud_taximeter_soccer_goals_bg), "#FFFFFF", this.context.getString(R.string.hud_goals), null, false, 0, RodinaTrainSpeedGaugeView.MAX_SPEED_KMH, null);
                Unit unit11 = Unit.INSTANCE;
                break;
            case 12:
                hudTaximeterContainerBinding2 = hudTaximeterContainerBinding3;
                this.isTimer = true;
                this.typeTaximeterValue = TypeTaximeterValue.PERCENT;
                setTaximeterLayoutType$default(this, R.drawable.hud_taximeter_easter_chicken_summ, R.drawable.hud_taximeter_easter_chicken_time, Integer.valueOf(R.drawable.hud_taximeter_easter_chicken_bg), "#D0FFFA", this.context.getString(R.string.hud_vehicle_condition), null, false, 0, RodinaTrainSpeedGaugeView.MAX_SPEED_KMH, null);
                Unit unit12 = Unit.INSTANCE;
                hudTaximeterContainerBinding = hudTaximeterContainerBinding2;
                break;
            case 13:
                hudTaximeterContainerBinding2 = hudTaximeterContainerBinding3;
                this.isTimer = true;
                this.typeTaximeterValue = TypeTaximeterValue.TEXT;
                setTaximeterLayoutType$default(this, R.drawable.bg_taximeter_bus_sum, R.drawable.bg_taximeter_bus_time, null, "#28D8FF", null, "#000000", false, R.font.ds_digital, 84, null);
                Unit unit13 = Unit.INSTANCE;
                hudTaximeterContainerBinding = hudTaximeterContainerBinding2;
                break;
            case 14:
                hudTaximeterContainerBinding2 = hudTaximeterContainerBinding3;
                this.isTimer = true;
                this.typeTaximeterValue = TypeTaximeterValue.PERCENT;
                setCounterType$default(this, HudCounterItemType.ICON_WITH_TEXT, HudCounterItemType.TITLE_WITH_TEXT, R.drawable.hud_counter_recording_bg, Integer.valueOf(R.drawable.hud_counter_recording_item_bg), null, Color.parseColor("#072100"), 0, R.font.moscow_2024, 0, this.context.getString(R.string.progress), null, this.context.getString(R.string.recording), Integer.valueOf(R.drawable.hud_counter_sound_ic), null, 9552, null);
                Unit unit14 = Unit.INSTANCE;
                hudTaximeterContainerBinding = hudTaximeterContainerBinding2;
                break;
            case 15:
                hudTaximeterContainerBinding2 = hudTaximeterContainerBinding3;
                this.isTimer = true;
                this.typeTaximeterValue = TypeTaximeterValue.PERCENT;
                hudTaximeterBinding.counter.firstItem.tvSimpleTime.setTextSize(0, this.context.getResources().getDimension(R.dimen._11sdp));
                hudTaximeterBinding.counter.secondItem.tvProgress.setTextSize(0, this.context.getResources().getDimension(R.dimen._11sdp));
                HudCounterItemType hudCounterItemType = HudCounterItemType.SIMPLE_TEXT;
                HudCounterItemType hudCounterItemType2 = HudCounterItemType.TITLE_WITH_TEXT;
                int i2 = R.drawable.hud_counter_interception_data_bg;
                int i3 = R.font.moscow_2024;
                int i4 = R.drawable.hud_counter_interception_data_item_bg;
                setCounterType$default(this, hudCounterItemType, hudCounterItemType2, i2, Integer.valueOf(i4), null, Color.parseColor("#000321"), 0, i3, 0, this.context.getString(R.string.progress), null, null, null, null, 15696, null);
                Unit unit15 = Unit.INSTANCE;
                hudTaximeterContainerBinding = hudTaximeterContainerBinding2;
                break;
            case 16:
                hudTaximeterContainerBinding2 = hudTaximeterContainerBinding3;
                this.isTimer = true;
                this.typeTaximeterValue = TypeTaximeterValue.PERCENT;
                hudTaximeterBinding.counter.secondItem.tvProgress.setPadding(0, dpToPx(2), 0, 0);
                setCounterType$default(this, HudCounterItemType.SIMPLE_TEXT, HudCounterItemType.TITLE_WITH_TEXT, R.drawable.hud_counter_killing_alients_bg, Integer.valueOf(R.drawable.hud_counter_killing_alients_item_bg), null, Color.parseColor("#3CFF00"), 0, R.font.mk_90, 0, this.context.getString(R.string.progress), null, null, null, null, 15696, null);
                Unit unit16 = Unit.INSTANCE;
                hudTaximeterContainerBinding = hudTaximeterContainerBinding2;
                break;
            case 17:
                hudTaximeterContainerBinding2 = hudTaximeterContainerBinding3;
                this.isTimer = false;
                hudTaximeterBinding.counter.secondItem.tvProgress.setTextSize(0, this.context.getResources().getDimension(R.dimen._11sdp));
                hudTaximeterBinding.counter.firstItem.tvProgress.setTextSize(0, this.context.getResources().getDimension(R.dimen._11sdp));
                hudTaximeterBinding.counter.secondItem.tvProgress.setPadding(0, dpToPx(-2), 0, 0);
                hudTaximeterBinding.counter.firstItem.tvProgress.setPadding(0, dpToPx(-2), 0, 0);
                setCounterType$default(this, HudCounterItemType.TITLE_WITH_TEXT, HudCounterItemType.TITLE_WITH_TEXT, R.drawable.hud_counter_space_race_1_bg, Integer.valueOf(R.drawable.hud_counter_space_race_1_item_bg), Integer.valueOf(R.drawable.hud_counter_space_race_1_second_item_bg), -1, 0, R.font.race_line, 0, this.context.getString(R.string.hud_position), this.context.getString(R.string.hud_laps), null, null, null, 14656, null);
                Typeface font = ResourcesCompat.getFont(this.context, R.font.heading_now_66_bold);
                this.binding.counter.firstItem.tvTitleProgress.setTypeface(font);
                this.binding.counter.secondItem.tvTitleProgress.setTypeface(font);
                Unit unit17 = Unit.INSTANCE;
                hudTaximeterContainerBinding = hudTaximeterContainerBinding2;
                break;
            case 18:
                hudTaximeterContainerBinding2 = hudTaximeterContainerBinding3;
                this.isTimer = true;
                ImageView ivIc = hudTaximeterBinding.counter.secondItem.ivIc;
                Intrinsics.checkNotNullExpressionValue(ivIc, "ivIc");
                updateViewSize$default(this, ivIc, null, Integer.valueOf(R.dimen._7sdp), 1, null);
                hudTaximeterBinding.counter.secondItem.tvTitleWithIc.setTextSize(10.0f);
                HudCounterItemType hudCounterItemType3 = HudCounterItemType.ICON_WITH_TEXT;
                HudCounterItemType hudCounterItemType4 = HudCounterItemType.ICON_WITH_TEXT;
                int i5 = R.drawable.hud_counter_space_race_2_bg;
                int i6 = R.drawable.hud_counter_space_race_second_item_bg;
                setCounterType$default(this, hudCounterItemType3, hudCounterItemType4, i5, null, Integer.valueOf(i6), -1, 0, R.font.race_line, 0, null, null, "5/8", Integer.valueOf(R.drawable.hud_counter_space_race_logo), Integer.valueOf(R.drawable.hud_counter_man_ic), 1864, null);
                hudTaximeterBinding.counter.firstItem.tvTitleWithIc.setText("");
                Unit unit18 = Unit.INSTANCE;
                hudTaximeterContainerBinding = hudTaximeterContainerBinding2;
                break;
            case 19:
                this.isTimer = true;
                ViewGroup.LayoutParams layoutParams = this.binding.counter.secondItem.getRoot().getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                layoutParams2.height = (int) this.context.getResources().getDimension(R.dimen._14sdp);
                layoutParams2.width = (int) this.context.getResources().getDimension(R.dimen._60sdp);
                layoutParams2.gravity = 17;
                this.binding.counter.secondItem.getRoot().setLayoutParams(layoutParams2);
                ImageView ivIc2 = hudTaximeterBinding.counter.firstItem.ivIc;
                Intrinsics.checkNotNullExpressionValue(ivIc2, "ivIc");
                updateViewSize$default(this, ivIc2, null, Integer.valueOf(R.dimen._12sdp), 1, null);
                hudTaximeterBinding.counter.firstItem.tvTitleWithIc.setTextSize(0, this.context.getResources().getDimension(R.dimen._7sdp));
                hudTaximeterBinding.counter.secondItem.tvSimpleTime.setTextSize(0, this.context.getResources().getDimension(R.dimen._6sdp));
                HudCounterItemType hudCounterItemType5 = HudCounterItemType.ICON_WITH_TEXT;
                HudCounterItemType hudCounterItemType6 = HudCounterItemType.SIMPLE_TEXT;
                int i7 = R.drawable.hud_counter_height_bg;
                int i8 = R.drawable.hud_counter_height_second_item_bg;
                int parseColor = Color.parseColor("#2EEF3B");
                int i9 = R.font.spi_key_bit;
                int i10 = R.font.heading_now_64_regular;
                int i11 = R.drawable.hud_counter_arrows_ic;
                hudTaximeterContainerBinding2 = hudTaximeterContainerBinding3;
                setCounterType$default(this, hudCounterItemType5, hudCounterItemType6, i7, null, Integer.valueOf(i8), parseColor, -1, i9, i10, null, null, this.context.getString(R.string.hud_flight_altitude), Integer.valueOf(i11), null, 9736, null);
                Unit unit19 = Unit.INSTANCE;
                hudTaximeterContainerBinding = hudTaximeterContainerBinding2;
                break;
            case 20:
                setVisible(valueOf);
                this.secondTextView = hudTaximeterBinding.noiseLevel.tvSecond;
                Unit unit20 = Unit.INSTANCE;
                hudTaximeterContainerBinding = hudTaximeterContainerBinding3;
                break;
            case 21:
                setVisible(valueOf);
                this.secondTextView = hudTaximeterBinding.accumulatedEnergy.tvSecond;
                Unit unit21 = Unit.INSTANCE;
                hudTaximeterContainerBinding = hudTaximeterContainerBinding3;
                break;
            case 22:
                setVisible(valueOf);
                this.firstTextView = hudTaximeterBinding.distanceToHome.tvFirst;
                this.secondTextView = hudTaximeterBinding.distanceToHome.tvSecond;
                Unit unit22 = Unit.INSTANCE;
                hudTaximeterContainerBinding = hudTaximeterContainerBinding3;
                break;
            case 23:
                setVisible(valueOf);
                this.secondTextView = hudTaximeterBinding.busCondition.tvSecond;
                Unit unit23 = Unit.INSTANCE;
                hudTaximeterContainerBinding = hudTaximeterContainerBinding3;
                break;
            case 24:
                setVisible(valueOf);
                this.firstTextView = hudTaximeterBinding.killedZombies.tvFirst;
                this.secondTextView = hudTaximeterBinding.killedZombies.tvSecond;
                Unit unit24 = Unit.INSTANCE;
                hudTaximeterContainerBinding = hudTaximeterContainerBinding3;
                break;
            case 25:
                setVisible(valueOf);
                this.firstTextView = hudTaximeterBinding.zombieMode.tvFirst;
                Unit unit25 = Unit.INSTANCE;
                hudTaximeterContainerBinding = hudTaximeterContainerBinding3;
                break;
            case 26:
                setVisible(valueOf);
                this.firstTextView = hudTaximeterBinding.halloweenCoins.tvFirst;
                this.secondTextView = hudTaximeterBinding.halloweenCoins.tvSecond;
                Unit unit26 = Unit.INSTANCE;
                hudTaximeterContainerBinding = hudTaximeterContainerBinding3;
                break;
            case 27:
                setVisible(valueOf);
                this.firstTextView = hudTaximeterBinding.lordRigns.tvFirst;
                this.secondTextView = hudTaximeterBinding.lordRigns.tvSecond;
                Unit unit27 = Unit.INSTANCE;
                hudTaximeterContainerBinding = hudTaximeterContainerBinding3;
                break;
            case 28:
                setVisible(valueOf);
                this.firstTextView = hudTaximeterBinding.ghosts.tvFirst;
                Unit unit28 = Unit.INSTANCE;
                hudTaximeterContainerBinding = hudTaximeterContainerBinding3;
                break;
            case 29:
                setVisible(valueOf);
                this.secondTextView = hudTaximeterBinding.franclinStein.tvSecond;
                Unit unit29 = Unit.INSTANCE;
                hudTaximeterContainerBinding = hudTaximeterContainerBinding3;
                break;
            case 30:
                setVisible(valueOf);
                this.secondTextView = hudTaximeterBinding.conditionSled.tvSecond;
                Unit unit30 = Unit.INSTANCE;
                hudTaximeterContainerBinding = hudTaximeterContainerBinding3;
                break;
            case 31:
                setVisible(valueOf);
                this.secondTextView = hudTaximeterBinding.conditionPackage.tvSecond;
                Unit unit31 = Unit.INSTANCE;
                hudTaximeterContainerBinding = hudTaximeterContainerBinding3;
                break;
            case 32:
                setVisible(valueOf);
                this.isTimer = false;
                this.firstTextView = hudTaximeterBinding.rollingSnowball.tvFirst;
                this.secondTextView = hudTaximeterBinding.rollingSnowball.tvSecond;
                Unit unit32 = Unit.INSTANCE;
                hudTaximeterContainerBinding = hudTaximeterContainerBinding3;
                break;
            case 33:
                setVisible(valueOf);
                this.firstTextView = hudTaximeterBinding.deliveryGifts.tvFirst;
                this.secondTextView = hudTaximeterBinding.deliveryGifts.tvSecond;
                Unit unit33 = Unit.INSTANCE;
                hudTaximeterContainerBinding = hudTaximeterContainerBinding3;
                break;
            case 34:
                setVisible(valueOf);
                this.secondTextView = hudTaximeterBinding.brokingIce.tvSecond;
                Unit unit34 = Unit.INSTANCE;
                hudTaximeterContainerBinding = hudTaximeterContainerBinding3;
                break;
            case 35:
                setVisible(valueOf);
                this.firstTextView = hudTaximeterBinding.newYearTaxi.tvFirst;
                this.secondTextView = hudTaximeterBinding.newYearTaxi.tvSecond;
                Unit unit35 = Unit.INSTANCE;
                hudTaximeterContainerBinding = hudTaximeterContainerBinding3;
                break;
            case 36:
                setVisible(valueOf);
                this.secondTextView = hudTaximeterBinding.searchCrystal.tvSecond;
                Unit unit36 = Unit.INSTANCE;
                hudTaximeterContainerBinding = hudTaximeterContainerBinding3;
                break;
            case 37:
                setVisible(valueOf);
                this.firstTextView = hudTaximeterBinding.baseJumping.tvFirst;
                this.secondTextView = hudTaximeterBinding.baseJumping.tvSecond;
                Unit unit37 = Unit.INSTANCE;
                hudTaximeterContainerBinding = hudTaximeterContainerBinding3;
                break;
            case 38:
                setVisible(valueOf);
                this.titleTextView = hudTaximeterBinding.supply.tvTitle;
                this.secondTextView = hudTaximeterBinding.supply.tvOutOf;
                Unit unit38 = Unit.INSTANCE;
                hudTaximeterContainerBinding = hudTaximeterContainerBinding3;
                break;
            case 39:
                setVisible(valueOf);
                this.firstTextView = hudTaximeterBinding.shootingGallery.tvFirst;
                this.secondTextView = hudTaximeterBinding.shootingGallery.tvSecond;
                Drawable drawable = ContextCompat.getDrawable(this.context, R.drawable.hud_counter_shooting_gallery_texture);
                Intrinsics.checkNotNull(drawable, "null cannot be cast to non-null type android.graphics.drawable.BitmapDrawable");
                hudTaximeterBinding.shootingGallery.tvLogo.getPaint().setShader(new BitmapShader(((BitmapDrawable) drawable).getBitmap(), Shader.TileMode.REPEAT, Shader.TileMode.REPEAT));
                hudTaximeterBinding.shootingGallery.tvLogo.invalidate();
                Unit unit39 = Unit.INSTANCE;
                hudTaximeterContainerBinding = hudTaximeterContainerBinding3;
                break;
            case 40:
                setVisible(valueOf);
                this.secondTextView = hudTaximeterBinding.combineCondition.tvSecond;
                Unit unit40 = Unit.INSTANCE;
                hudTaximeterContainerBinding = hudTaximeterContainerBinding3;
                break;
            case 41:
                setVisible(valueOf);
                this.firstTextView = hudTaximeterBinding.escape.tvFirst;
                Unit unit41 = Unit.INSTANCE;
                hudTaximeterContainerBinding = hudTaximeterContainerBinding3;
                break;
            case 42:
                setVisible(valueOf);
                this.firstTextView = hudTaximeterBinding.tofuCooling.tvFirst;
                setupTofuCoolingProgressBar();
                Unit unit42 = Unit.INSTANCE;
                hudTaximeterContainerBinding = hudTaximeterContainerBinding3;
                break;
            case 43:
                setVisible(valueOf);
                this.firstTextView = hudTaximeterBinding.racePosition.tvFirst;
                this.secondTextView = hudTaximeterBinding.racePosition.tvSecond;
                Unit unit43 = Unit.INSTANCE;
                hudTaximeterContainerBinding = hudTaximeterContainerBinding3;
                break;
            case 44:
                setVisible(valueOf);
                this.isTimer = true;
                this.firstTextView = hudTaximeterBinding.santaCar.tvTimer;
                this.secondTextView = hudTaximeterBinding.santaCar.tvPercent;
                this.santaCarBinder.bindPercent("100");
                Unit unit44 = Unit.INSTANCE;
                hudTaximeterContainerBinding = hudTaximeterContainerBinding3;
                break;
            case 45:
                setVisible(valueOf);
                this.isTimer = true;
                this.firstTextView = hudTaximeterBinding.damageAssessment.tvTimeLeft;
                this.secondTextView = hudTaximeterBinding.damageAssessment.tvValue;
                Unit unit45 = Unit.INSTANCE;
                hudTaximeterContainerBinding = hudTaximeterContainerBinding3;
                break;
            case 46:
                setVisible(valueOf);
                this.isTimer = true;
                this.firstTextView = hudTaximeterBinding.bimoCounter.tvTimer;
                this.secondTextView = hudTaximeterBinding.bimoCounter.tvValue;
                Unit unit46 = Unit.INSTANCE;
                hudTaximeterContainerBinding = hudTaximeterContainerBinding3;
                break;
            case 47:
                setVisible(valueOf);
                this.isTimer = true;
                this.firstTextView = hudTaximeterBinding.luminaCounter.tvTimer;
                Unit unit47 = Unit.INSTANCE;
                hudTaximeterContainerBinding = hudTaximeterContainerBinding3;
                break;
            case 48:
                setVisible(valueOf);
                this.isTimer = true;
                this.firstTextView = hudTaximeterBinding.chaseCounter.tvTimer;
                Unit unit48 = Unit.INSTANCE;
                hudTaximeterContainerBinding = hudTaximeterContainerBinding3;
                break;
            case 49:
                setVisible(valueOf);
                this.secondTextView = hudTaximeterBinding.doorCounter.tvProgress;
                Unit unit49 = Unit.INSTANCE;
                hudTaximeterContainerBinding = hudTaximeterContainerBinding3;
                break;
            case 50:
                setVisible(valueOf);
                this.secondTextView = hudTaximeterBinding.stationsCounter.tvCount;
                Unit unit50 = Unit.INSTANCE;
                hudTaximeterContainerBinding = hudTaximeterContainerBinding3;
                break;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG:
                setVisible(valueOf);
                this.secondTextView = hudTaximeterBinding.krampCounter.tvHealth;
                this.titleTextView = hudTaximeterBinding.krampCounter.tvPhase;
                Unit unit51 = Unit.INSTANCE;
                hudTaximeterContainerBinding = hudTaximeterContainerBinding3;
                break;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF:
                setVisible(valueOf);
                this.secondTextView = hudTaximeterBinding.victorCounter.tvHealth;
                this.titleTextView = hudTaximeterBinding.victorCounter.tvPhase;
                Unit unit52 = Unit.INSTANCE;
                hudTaximeterContainerBinding = hudTaximeterContainerBinding3;
                break;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_BOTTOM_OF:
                setVisible(valueOf);
                this.isTimer = true;
                hudTaximeterBinding.charityCoverage.tvLabel.setText(R.string.hud_charity_coverage_stages);
                this.firstTextView = hudTaximeterBinding.charityCoverage.tvTimer;
                this.secondTextView = hudTaximeterBinding.charityCoverage.tvValue;
                this.titleTextView = hudTaximeterBinding.charityCoverage.tvLabel;
                Unit unit53 = Unit.INSTANCE;
                hudTaximeterContainerBinding = hudTaximeterContainerBinding3;
                break;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE:
                this.isTimer = true;
                setTaximeterLayoutType$default(this, R.drawable.bg_taximeter_drift_summ, R.drawable.bg_taximeter_drift_time, null, "#FF5900", "Противник", "#000000", false, R.font.ds_digital, 68, null);
                Unit unit54 = Unit.INSTANCE;
                hudTaximeterContainerBinding = hudTaximeterContainerBinding3;
                break;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_GONE_MARGIN_BASELINE:
                setVisible(valueOf);
                this.isTimer = true;
                this.firstTextView = hudTaximeterBinding.firefighter.tvFirst;
                this.secondTextView = hudTaximeterBinding.firefighter.tvSecond;
                hudTaximeterBinding.firefighter.tvTitle.setText(R.string.hud_firefighter_participants_title);
                hudTaximeterBinding.firefighter.tvLabel.setText(R.string.hud_firefighter_participants_label);
                placeFirefighterTimer(1);
                Unit unit55 = Unit.INSTANCE;
                hudTaximeterContainerBinding = hudTaximeterContainerBinding3;
                break;
            case 56:
                setVisible(valueOf);
                this.isTimer = true;
                this.firstTextView = hudTaximeterBinding.firefighter.tvFirst;
                this.secondTextView = hudTaximeterBinding.firefighter.tvSecond;
                hudTaximeterBinding.firefighter.tvTitle.setText(R.string.hud_firefighter_check_title);
                hudTaximeterBinding.firefighter.tvLabel.setText(R.string.hud_firefighter_check_label);
                placeFirefighterTimer(1);
                Unit unit56 = Unit.INSTANCE;
                hudTaximeterContainerBinding = hudTaximeterContainerBinding3;
                break;
            case 57:
                setVisible(valueOf);
                this.isTimer = true;
                this.firstTextView = hudTaximeterBinding.firefighter.tvFirst;
                this.secondTextView = hudTaximeterBinding.firefighter.tvSecond;
                hudTaximeterBinding.firefighter.tvTitle.setText(R.string.hud_firefighter_checking_title);
                hudTaximeterBinding.firefighter.tvLabel.setText(R.string.hud_firefighter_checking_label);
                placeFirefighterTimer(0);
                Unit unit57 = Unit.INSTANCE;
                hudTaximeterContainerBinding = hudTaximeterContainerBinding3;
                break;
            case 58:
            case 59:
                setVisible(valueOf);
                this.isTimer = true;
                this.firstTextView = hudTaximeterBinding.werewolfRole.tvTime;
                this.secondTextView = hudTaximeterBinding.werewolfRole.tvScore;
                applyWerewolfRole(valueOf);
                Unit unit58 = Unit.INSTANCE;
                hudTaximeterContainerBinding = hudTaximeterContainerBinding3;
                break;
            case 60:
                setVisible(valueOf);
                this.isTimer = true;
                this.firstTextView = hudTaximeterBinding.plagueZone.tvTime;
                setPlagueStage(1);
                Unit unit59 = Unit.INSTANCE;
                hudTaximeterContainerBinding = hudTaximeterContainerBinding3;
                break;
            case 61:
                setVisible(valueOf);
                this.isTimer = true;
                setupPlagueShip();
                Unit unit60 = Unit.INSTANCE;
                hudTaximeterContainerBinding = hudTaximeterContainerBinding3;
                break;
            case RectListKt.BitOffsetForGesturable:
                setVisible(valueOf);
                this.isTimer = true;
                this.firstTextView = hudTaximeterBinding.epidemicZone.tvTime;
                setupEpidemicZone();
                Unit unit61 = Unit.INSTANCE;
                hudTaximeterContainerBinding = hudTaximeterContainerBinding3;
                break;
            case 63:
                setVisible(valueOf);
                this.isTimer = true;
                this.firstTextView = hudTaximeterBinding.ghostRift.tvTime;
                this.secondTextView = hudTaximeterBinding.ghostRift.tvGhosts;
                Unit unit62 = Unit.INSTANCE;
                hudTaximeterContainerBinding = hudTaximeterContainerBinding3;
                break;
            case 64:
                setVisible(valueOf);
                this.isTimer = true;
                this.firstTextView = hudTaximeterBinding.teamScore.tvTime;
                setupTeamScore();
                Unit unit63 = Unit.INSTANCE;
                hudTaximeterContainerBinding = hudTaximeterContainerBinding3;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        Intrinsics.checkNotNullExpressionValue(hudTaximeterContainerBinding, "with(...)");
        return hudTaximeterContainerBinding;
    }

    public static final void setTaximeterType$lambda$0$0$0(HudCounter hudCounter, View view) {
        hudCounter.backendNotifier.clickedWrapper(hudCounter.backendID, 10, 8);
    }

    private final void setupTofuCoolingProgressBar() {
        final HudCounterTofuCoolingBinding hudCounterTofuCoolingBinding = this.binding.tofuCooling;
        Object tag = hudCounterTofuCoolingBinding.tvFirst.getTag(R.id.progress_fill);
        TextWatcher textWatcher = tag instanceof TextWatcher ? (TextWatcher) tag : null;
        if (textWatcher != null) {
            hudCounterTofuCoolingBinding.tvFirst.removeTextChangedListener(textWatcher);
        }
        ViewGroup.LayoutParams layoutParams = hudCounterTofuCoolingBinding.progressFill.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        layoutParams.width = RangesKt.coerceAtLeast(hudCounterTofuCoolingBinding.progressTrack.getLayoutParams().width - ((marginLayoutParams != null ? marginLayoutParams.leftMargin : 0) * 2), 0);
        hudCounterTofuCoolingBinding.progressFill.setLayoutParams(layoutParams);
        final Ref.LongRef longRef = new Ref.LongRef();
        TextView tvFirst = hudCounterTofuCoolingBinding.tvFirst;
        Intrinsics.checkNotNullExpressionValue(tvFirst, "tvFirst");
        TextWatcher textWatcher2 = new TextWatcher() {
            @Override
            public void afterTextChanged(Editable editable) {
            }

            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                HudCounter.setupTofuCoolingProgressBar$lambda$0$updateProgress(Ref.LongRef.this, hudCounterTofuCoolingBinding, charSequence);
            }
        };
        tvFirst.addTextChangedListener(textWatcher2);
        hudCounterTofuCoolingBinding.tvFirst.setTag(R.id.progress_fill, textWatcher2);
        setupTofuCoolingProgressBar$lambda$0$updateProgress(longRef, hudCounterTofuCoolingBinding, hudCounterTofuCoolingBinding.tvFirst.getText());
    }

    public static final void setupTofuCoolingProgressBar$lambda$0$updateProgress(Ref.LongRef longRef, HudCounterTofuCoolingBinding hudCounterTofuCoolingBinding, CharSequence charSequence) {
        Long longOrNull;
        List split$default = StringsKt.split$default((CharSequence) String.valueOf(charSequence), new char[]{AbstractJsonLexerKt.COLON}, false, 0, 6, (Object) null);
        if (split$default.size() == 2 && (longOrNull = StringsKt.toLongOrNull((String) split$default.get(0))) != null) {
            long longValue = longOrNull.longValue();
            Long longOrNull2 = StringsKt.toLongOrNull((String) split$default.get(1));
            if (longOrNull2 != null) {
                long longValue2 = longOrNull2.longValue();
                if (longValue < 0 || 0 > longValue2 || longValue2 >= 60) {
                    return;
                }
                long j = (longValue * 60) + longValue2;
                longRef.element = Math.max(longRef.element, j);
                hudCounterTofuCoolingBinding.progressFill.setPercentWidth(RangesKt.coerceIn(longRef.element > 0 ? ((float) j) / ((float) longRef.element) : 0.0f, 0.0f, 1.0f));
            }
        }
    }

    static void setTaximeterLayoutType$default(HudCounter hudCounter, int i, int i2, Integer num, String str, String str2, String str3, boolean z, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            num = null;
        }
        if ((i4 & 16) != 0) {
            str2 = null;
        }
        if ((i4 & 32) != 0) {
            str3 = "#FFFFFF";
        }
        if ((i4 & 64) != 0) {
            z = true;
        }
        if ((i4 & 128) != 0) {
            i3 = R.font.harreegh_popped_cyrillic;
        }
        hudCounter.setTaximeterLayoutType(i, i2, num, str, str2, str3, z, i3);
    }

    private final void setTaximeterLayoutType(int i, int i2, Integer num, String str, String str2, String str3, boolean z, int i3) {
        HudTaximeterContainerBinding hudTaximeterContainerBinding = this.binding.hudTaximeterLayoutContainer;
        LinearLayout root = hudTaximeterContainerBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        root.setVisibility(0);
        Context context = hudTaximeterContainerBinding.getRoot().getContext();
        if (str2 == null) {
            str2 = context.getString(R.string.sum);
            Intrinsics.checkNotNullExpressionValue(str2, "getString(...)");
        }
        hudTaximeterContainerBinding.priseTimeContainer.setImageResource(num != null ? num.intValue() : R.drawable.bg_taximeter);
        hudTaximeterContainerBinding.tvTaximeterSumTitle.setTextSize(0, context.getResources().getDimension(z ? R.dimen._6sdp : R.dimen._5sdp));
        Typeface font = ResourcesCompat.getFont(context, i3);
        hudTaximeterContainerBinding.tvTaximeterTime.setTypeface(font);
        hudTaximeterContainerBinding.tvTaximeterSum.setTypeface(font);
        hudTaximeterContainerBinding.tvTaximeterSumTitle.setTypeface(font);
        hudTaximeterContainerBinding.linearSum.setBackgroundResource(i);
        hudTaximeterContainerBinding.linearTime.setBackgroundResource(i2);
        hudTaximeterContainerBinding.btnNext.setBackgroundResource(i);
        hudTaximeterContainerBinding.tvTaximeterTime.setTextColor(Color.parseColor(str));
        hudTaximeterContainerBinding.tvTaximeterSum.setTextColor(Color.parseColor(str3));
        hudTaximeterContainerBinding.tvTaximeterSumTitle.setTextColor(Color.parseColor(str3));
        hudTaximeterContainerBinding.tvTaximeterSumTitle.setText(str2);
    }

    static void setDemorganType$default(HudCounter hudCounter, int i, int i2, int i3, String str, int i4, boolean z, int i5, Object obj) {
        if ((i5 & 16) != 0) {
            i4 = R.font.ds_digital;
        }
        int i6 = i4;
        if ((i5 & 32) != 0) {
            z = false;
        }
        hudCounter.setDemorganType(i, i2, i3, str, i6, z);
    }

    private final void setDemorganType(int i, int i2, int i3, String str, int i4, boolean z) {
        HudTaximeterStopwatchBinding hudTaximeterStopwatchBinding = this.binding.hudTaximeterArmySecond;
        FrameLayout root = hudTaximeterStopwatchBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        root.setVisibility(0);
        if (z) {
            ImageView ivBgSmaller = hudTaximeterStopwatchBinding.ivBgSmaller;
            Intrinsics.checkNotNullExpressionValue(ivBgSmaller, "ivBgSmaller");
            ivBgSmaller.setVisibility(8);
            ImageView ivBgBigger = hudTaximeterStopwatchBinding.ivBgBigger;
            Intrinsics.checkNotNullExpressionValue(ivBgBigger, "ivBgBigger");
            ivBgBigger.setVisibility(0);
            hudTaximeterStopwatchBinding.ivBgBigger.setImageResource(i3);
        } else {
            ImageView ivBgBigger2 = hudTaximeterStopwatchBinding.ivBgBigger;
            Intrinsics.checkNotNullExpressionValue(ivBgBigger2, "ivBgBigger");
            ivBgBigger2.setVisibility(8);
            ImageView ivBgSmaller2 = hudTaximeterStopwatchBinding.ivBgSmaller;
            Intrinsics.checkNotNullExpressionValue(ivBgSmaller2, "ivBgSmaller");
            ivBgSmaller2.setVisibility(0);
            hudTaximeterStopwatchBinding.ivBgSmaller.setImageResource(i3);
        }
        Typeface font = ResourcesCompat.getFont(hudTaximeterStopwatchBinding.getRoot().getContext(), i4);
        hudTaximeterStopwatchBinding.armySecondTitle.setImageResource(i);
        hudTaximeterStopwatchBinding.secondContainer.setBackgroundResource(i2);
        hudTaximeterStopwatchBinding.tvArmySecondTimer.setTextColor(Color.parseColor(str));
        hudTaximeterStopwatchBinding.tvArmySecondTimer.setTypeface(font);
        FrameLayout root2 = hudTaximeterStopwatchBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
        root2.setVisibility(0);
    }

    static void setCounterType$default(HudCounter hudCounter, HudCounterItemType hudCounterItemType, HudCounterItemType hudCounterItemType2, int i, Integer num, Integer num2, int i2, int i3, int i4, int i5, String str, String str2, String str3, Integer num3, Integer num4, int i6, Object obj) {
        Integer num5 = (i6 & 8) != 0 ? null : num;
        Integer num6 = (i6 & 16) != 0 ? num5 : num2;
        int i7 = (i6 & 64) != 0 ? i2 : i3;
        int i8 = (i6 & 256) != 0 ? i4 : i5;
        String str4 = (i6 & 512) != 0 ? null : str;
        String str5 = (i6 & 1024) != 0 ? str4 : str2;
        String str6 = (i6 & 2048) != 0 ? null : str3;
        Integer num7 = (i6 & 4096) != 0 ? null : num3;
        hudCounter.setCounterType(hudCounterItemType, hudCounterItemType2, i, num5, num6, i2, i7, i4, i8, str4, str5, str6, num7, (i6 & 8192) != 0 ? num7 : num4);
    }

    private final void setCounterType(HudCounterItemType hudCounterItemType, HudCounterItemType hudCounterItemType2, int i, Integer num, Integer num2, int i2, int i3, int i4, int i5, String str, String str2, String str3, Integer num3, Integer num4) {
        HudCounterBinding hudCounterBinding = this.binding.counter;
        FrameLayout root = hudCounterBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        root.setVisibility(0);
        hudCounterBinding.ivBg.setImageResource(i);
        HudCounterItemBinding firstItem = hudCounterBinding.firstItem;
        Intrinsics.checkNotNullExpressionValue(firstItem, "firstItem");
        setCounterItemType(firstItem, hudCounterItemType, num, i2, i4, str, str3, num3);
        HudCounterItemBinding secondItem = hudCounterBinding.secondItem;
        Intrinsics.checkNotNullExpressionValue(secondItem, "secondItem");
        setCounterItemType(secondItem, hudCounterItemType2, num2, i3, i5, str2, str3, num4);
    }

    static void setCounterItemType$default(HudCounter hudCounter, HudCounterItemBinding hudCounterItemBinding, HudCounterItemType hudCounterItemType, Integer num, int i, int i2, String str, String str2, Integer num2, int i3, Object obj) {
        if ((i3 & 32) != 0) {
            str = null;
        }
        if ((i3 & 64) != 0) {
            str2 = null;
        }
        if ((i3 & 128) != 0) {
            num2 = null;
        }
        hudCounter.setCounterItemType(hudCounterItemBinding, hudCounterItemType, num, i, i2, str, str2, num2);
    }

    private final void setCounterItemType(HudCounterItemBinding hudCounterItemBinding, HudCounterItemType hudCounterItemType, Integer num, int i, int i2, String str, String str2, Integer num2) {
        TextView tvSimpleTime = hudCounterItemBinding.tvSimpleTime;
        Intrinsics.checkNotNullExpressionValue(tvSimpleTime, "tvSimpleTime");
        LinearLayout textWithIcon = hudCounterItemBinding.textWithIcon;
        Intrinsics.checkNotNullExpressionValue(textWithIcon, "textWithIcon");
        LinearLayout textWithTitle = hudCounterItemBinding.textWithTitle;
        Intrinsics.checkNotNullExpressionValue(textWithTitle, "textWithTitle");
        for (View view : CollectionsKt.listOf((Object[]) new View[]{tvSimpleTime, textWithIcon, textWithTitle})) {
            view.setVisibility(8);
        }
        int i3 = WhenMappings.$EnumSwitchMapping$2[hudCounterItemType.ordinal()];
        if (i3 == 1) {
            TextView tvSimpleTime2 = hudCounterItemBinding.tvSimpleTime;
            Intrinsics.checkNotNullExpressionValue(tvSimpleTime2, "tvSimpleTime");
            tvSimpleTime2.setVisibility(0);
        } else if (i3 == 2) {
            LinearLayout textWithIcon2 = hudCounterItemBinding.textWithIcon;
            Intrinsics.checkNotNullExpressionValue(textWithIcon2, "textWithIcon");
            textWithIcon2.setVisibility(0);
        } else if (i3 != 3) {
            throw new NoWhenBranchMatchedException();
        } else {
            LinearLayout textWithTitle2 = hudCounterItemBinding.textWithTitle;
            Intrinsics.checkNotNullExpressionValue(textWithTitle2, "textWithTitle");
            textWithTitle2.setVisibility(0);
        }
        List listOf = CollectionsKt.listOf((Object[]) new TextView[]{hudCounterItemBinding.tvProgress, hudCounterItemBinding.tvSimpleTime, hudCounterItemBinding.tvTitleProgress, hudCounterItemBinding.tvProgress, hudCounterItemBinding.tvTitleWithIc});
        Typeface font = ResourcesCompat.getFont(this.context, i2);
        List<TextView> list = listOf;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (TextView textView : list) {
            textView.setTextColor(i);
            textView.setTypeface(font);
            arrayList.add(Unit.INSTANCE);
        }
        if (num != null) {
            hudCounterItemBinding.ivItemBg.setImageResource(num.intValue());
        } else {
            hudCounterItemBinding.ivItemBg.setImageDrawable(null);
        }
        if (num2 != null) {
            hudCounterItemBinding.ivIc.setImageResource(num2.intValue());
        } else {
            hudCounterItemBinding.ivIc.setImageDrawable(null);
        }
        if (str2 != null) {
            hudCounterItemBinding.tvTitleWithIc.setText(str2);
        }
        hudCounterItemBinding.tvTitleProgress.setText(str != null ? str : "");
    }

    private final void setDefaultCounterType() {
        HudTaximeterBinding hudTaximeterBinding = this.binding;
        this.firstTextView = null;
        this.secondTextView = null;
        setVisible(TypeTaximeter.TAXI);
        ImageView ivIc = hudTaximeterBinding.counter.secondItem.ivIc;
        Intrinsics.checkNotNullExpressionValue(ivIc, "ivIc");
        updateViewSize$default(this, ivIc, null, Integer.valueOf(R.dimen._10sdp), 1, null);
        hudTaximeterBinding.counter.secondItem.tvTitleWithIc.setTextSize(0, this.context.getResources().getDimension(R.dimen._5sdp));
        hudTaximeterBinding.counter.firstItem.tvSimpleTime.setTextSize(0, this.context.getResources().getDimension(R.dimen._9sdp));
        hudTaximeterBinding.counter.secondItem.tvProgress.setTextSize(0, this.context.getResources().getDimension(R.dimen._9sdp));
        hudTaximeterBinding.counter.firstItem.tvProgress.setTextSize(0, this.context.getResources().getDimension(R.dimen._9sdp));
        hudTaximeterBinding.counter.firstItem.tvTitleWithIc.setTextSize(0, this.context.getResources().getDimension(R.dimen._5sdp));
        ImageView ivIc2 = hudTaximeterBinding.counter.firstItem.ivIc;
        Intrinsics.checkNotNullExpressionValue(ivIc2, "ivIc");
        updateViewSize$default(this, ivIc2, null, Integer.valueOf(R.dimen._10sdp), 1, null);
        hudTaximeterBinding.counter.secondItem.tvProgress.setPadding(0, 0, 0, 0);
        hudTaximeterBinding.counter.firstItem.tvProgress.setPadding(0, 0, 0, 0);
        ViewGroup.LayoutParams layoutParams = this.binding.counter.secondItem.getRoot().getLayoutParams();
        layoutParams.width = -1;
        layoutParams.height = (int) this.context.getResources().getDimension(R.dimen._20sdp);
        this.binding.counter.secondItem.getRoot().setLayoutParams(layoutParams);
        this.binding.counter.secondItem.tvSimpleTime.setTextSize(0, dpToPx(10));
    }

    private final List<TextView> getCounterTextList(HudCounterItemBinding hudCounterItemBinding) {
        return CollectionsKt.listOf((Object[]) new TextView[]{hudCounterItemBinding.tvSimpleTime, hudCounterItemBinding.tvTitleWithIc, hudCounterItemBinding.tvProgress});
    }

    public final int dpToPx(int i) {
        return (int) (i * this.context.getResources().getDisplayMetrics().density);
    }

    public static void updateViewSize$default(HudCounter hudCounter, View view, Integer num, Integer num2, int i, Object obj) {
        if ((i & 1) != 0) {
            num = null;
        }
        if ((i & 2) != 0) {
            num2 = null;
        }
        hudCounter.updateViewSize(view, num, num2);
    }

    public final void updateViewSize(View view, Integer num, Integer num2) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (num != null) {
            layoutParams.width = view.getContext().getResources().getDimensionPixelSize(num.intValue());
        }
        if (num2 != null) {
            layoutParams.height = view.getContext().getResources().getDimensionPixelSize(num2.intValue());
        }
        view.setLayoutParams(layoutParams);
    }

    public final void setTitle(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        TextView textView = this.titleTextView;
        if (textView != null) {
            textView.setText(title);
        }
    }

    public final void setAdditionalInfo(String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (this.currentType == TypeTaximeter.DAMAGE_ASSESSMENT) {
            this.damageAssessmentBinder.bindInfo(data);
        } else if (this.eventCountersBinder.bindAdditionalInfo(this.currentType, data)) {
        } else {
            List<Boolean> parseBooleanArrayPayload = parseBooleanArrayPayload(data);
            if (parseBooleanArrayPayload != null) {
                bindTofuAdditionalIndicators(parseBooleanArrayPayload);
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(data);
                if (bindWerewolfInfo(jSONObject)) {
                    return;
                }
                FrameLayout root = this.binding.ghostRift.getRoot();
                Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
                boolean z = root.getVisibility() == 0;
                FrameLayout root2 = this.binding.plagueShip.getRoot();
                Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
                boolean z2 = root2.getVisibility() == 0;
                FrameLayout root3 = this.binding.epidemicZone.getRoot();
                Intrinsics.checkNotNullExpressionValue(root3, "getRoot(...)");
                boolean z3 = root3.getVisibility() == 0;
                FrameLayout root4 = this.binding.teamScore.getRoot();
                Intrinsics.checkNotNullExpressionValue(root4, "getRoot(...)");
                boolean z4 = root4.getVisibility() == 0;
                FrameLayout root5 = this.binding.plagueZone.getRoot();
                Intrinsics.checkNotNullExpressionValue(root5, "getRoot(...)");
                if (root5.getVisibility() == 0 || z || z2 || z3 || z4) {
                    if (z4) {
                        bindTeamScoreInfo(jSONObject);
                    } else if (z3) {
                        bindEpidemicZoneInfo(jSONObject);
                    } else if (z) {
                        bindGhostRiftInfo(jSONObject);
                    } else if (z2) {
                        bindPlagueShipInfo(jSONObject);
                    } else {
                        if (jSONObject.has("stage") && !jSONObject.isNull("stage")) {
                            setPlagueStage(jSONObject.optInt("stage", 1));
                        }
                        HudCounterPlagueZoneBinding hudCounterPlagueZoneBinding = this.binding.plagueZone;
                        if (jSONObject.has("npc") && !jSONObject.isNull("npc")) {
                            hudCounterPlagueZoneBinding.tvNpc.setText(jSONObject.optString("npc"));
                        }
                        if (jSONObject.has("players") && !jSONObject.isNull("players")) {
                            hudCounterPlagueZoneBinding.tvPlayers.setText(jSONObject.optString("players"));
                        }
                        if (jSONObject.has("graves") && !jSONObject.isNull("graves")) {
                            hudCounterPlagueZoneBinding.tvGraves.setText(jSONObject.optString("graves"));
                        }
                        if (!jSONObject.has("zoneSize") || jSONObject.isNull("zoneSize")) {
                            return;
                        }
                        hudCounterPlagueZoneBinding.tvZoneValue.setText(this.context.getString(R.string.hud_plague_zone_percent, Integer.valueOf(jSONObject.optInt("zoneSize"))));
                    }
                }
            } catch (JSONException unused) {
            }
        }
    }

    private final void setupEpidemicZone() {
        HudCounterEpidemicZoneBinding hudCounterEpidemicZoneBinding = this.binding.epidemicZone;
        HudCounterEpidemicZoneTaskBinding taskDisinfection = hudCounterEpidemicZoneBinding.taskDisinfection;
        Intrinsics.checkNotNullExpressionValue(taskDisinfection, "taskDisinfection");
        bindEpidemicTask(taskDisinfection, R.drawable.hud_counter_epidemic_zone_spray_ic, R.string.hud_epidemic_zone_disinfection);
        HudCounterEpidemicZoneTaskBinding taskExpressTests = hudCounterEpidemicZoneBinding.taskExpressTests;
        Intrinsics.checkNotNullExpressionValue(taskExpressTests, "taskExpressTests");
        bindEpidemicTask(taskExpressTests, R.drawable.hud_counter_epidemic_zone_tube_ic, R.string.hud_epidemic_zone_express_tests);
        HudCounterEpidemicZoneTaskBinding taskPatientZero = hudCounterEpidemicZoneBinding.taskPatientZero;
        Intrinsics.checkNotNullExpressionValue(taskPatientZero, "taskPatientZero");
        bindEpidemicTask(taskPatientZero, R.drawable.hud_counter_epidemic_zone_patient_ic, R.string.hud_epidemic_zone_patient_zero);
        HudCounterEpidemicZoneTaskBinding taskDisposal = hudCounterEpidemicZoneBinding.taskDisposal;
        Intrinsics.checkNotNullExpressionValue(taskDisposal, "taskDisposal");
        bindEpidemicTask(taskDisposal, R.drawable.hud_counter_epidemic_zone_trash_ic, R.string.hud_epidemic_zone_disposal);
        HudCounterEpidemicZoneTaskBinding taskDisinfection2 = hudCounterEpidemicZoneBinding.taskDisinfection;
        Intrinsics.checkNotNullExpressionValue(taskDisinfection2, "taskDisinfection");
        setEpidemicPercent(taskDisinfection2, 0);
        HudCounterEpidemicZoneTaskBinding taskExpressTests2 = hudCounterEpidemicZoneBinding.taskExpressTests;
        Intrinsics.checkNotNullExpressionValue(taskExpressTests2, "taskExpressTests");
        setEpidemicPercent(taskExpressTests2, 0);
        HudCounterEpidemicZoneTaskBinding taskDisposal2 = hudCounterEpidemicZoneBinding.taskDisposal;
        Intrinsics.checkNotNullExpressionValue(taskDisposal2, "taskDisposal");
        setEpidemicPercent(taskDisposal2, 0);
        setEpidemicPatientZero(false);
    }

    private final void bindEpidemicTask(HudCounterEpidemicZoneTaskBinding hudCounterEpidemicZoneTaskBinding, int i, int i2) {
        hudCounterEpidemicZoneTaskBinding.ivIcon.setImageResource(i);
        hudCounterEpidemicZoneTaskBinding.tvLabel.setText(i2);
        hudCounterEpidemicZoneTaskBinding.progress.setIndicatorInset(0);
    }

    private final void bindEpidemicZoneInfo(JSONObject jSONObject) {
        HudCounterEpidemicZoneBinding hudCounterEpidemicZoneBinding = this.binding.epidemicZone;
        if (jSONObject.has("disinfection") && !jSONObject.isNull("disinfection")) {
            HudCounterEpidemicZoneTaskBinding taskDisinfection = hudCounterEpidemicZoneBinding.taskDisinfection;
            Intrinsics.checkNotNullExpressionValue(taskDisinfection, "taskDisinfection");
            setEpidemicPercent(taskDisinfection, jSONObject.optInt("disinfection"));
        }
        if (jSONObject.has("expressTests") && !jSONObject.isNull("expressTests")) {
            HudCounterEpidemicZoneTaskBinding taskExpressTests = hudCounterEpidemicZoneBinding.taskExpressTests;
            Intrinsics.checkNotNullExpressionValue(taskExpressTests, "taskExpressTests");
            setEpidemicPercent(taskExpressTests, jSONObject.optInt("expressTests"));
        }
        if (jSONObject.has("disposal") && !jSONObject.isNull("disposal")) {
            HudCounterEpidemicZoneTaskBinding taskDisposal = hudCounterEpidemicZoneBinding.taskDisposal;
            Intrinsics.checkNotNullExpressionValue(taskDisposal, "taskDisposal");
            setEpidemicPercent(taskDisposal, jSONObject.optInt("disposal"));
        }
        if (!jSONObject.has("patientZero") || jSONObject.isNull("patientZero")) {
            return;
        }
        setEpidemicPatientZero(jSONObject.optBoolean("patientZero"));
    }

    private final void setEpidemicPercent(HudCounterEpidemicZoneTaskBinding hudCounterEpidemicZoneTaskBinding, int i) {
        String string;
        int coerceIn = RangesKt.coerceIn(i, 0, 100);
        boolean z = coerceIn >= 100;
        TextView textView = hudCounterEpidemicZoneTaskBinding.tvValue;
        Context context = this.context;
        if (z) {
            string = context.getString(R.string.hud_epidemic_zone_done);
        } else {
            string = context.getString(R.string.hud_plague_zone_percent, Integer.valueOf(coerceIn));
        }
        textView.setText(string);
        setEpidemicTaskState(hudCounterEpidemicZoneTaskBinding, coerceIn, z);
    }

    private final void setEpidemicPatientZero(boolean z) {
        HudCounterEpidemicZoneTaskBinding hudCounterEpidemicZoneTaskBinding = this.binding.epidemicZone.taskPatientZero;
        hudCounterEpidemicZoneTaskBinding.tvValue.setText(z ? R.string.hud_epidemic_zone_done : R.string.hud_epidemic_zone_not_found);
        Intrinsics.checkNotNull(hudCounterEpidemicZoneTaskBinding);
        setEpidemicTaskState(hudCounterEpidemicZoneTaskBinding, z ? 100 : 0, z);
    }

    private final void setEpidemicTaskState(HudCounterEpidemicZoneTaskBinding hudCounterEpidemicZoneTaskBinding, int i, boolean z) {
        hudCounterEpidemicZoneTaskBinding.progress.setProgressCompat(i, false);
        TextView textView = hudCounterEpidemicZoneTaskBinding.tvValue;
        int i2 = EPIDEMIC_DONE_COLOR;
        textView.setTextColor(z ? -7544678 : -1);
        ImageView imageView = hudCounterEpidemicZoneTaskBinding.ivIcon;
        if (!z) {
            i2 = EPIDEMIC_ICON_COLOR;
        }
        imageView.setImageTintList(ColorStateList.valueOf(i2));
    }

    private final Unit bindPlagueShipInfo(JSONObject jSONObject) {
        HudCounterPlagueShipBinding hudCounterPlagueShipBinding = this.binding.plagueShip;
        if (jSONObject.has("stage") && !jSONObject.isNull("stage")) {
            setPlagueShipStage(jSONObject.optInt("stage", 1));
        }
        if (jSONObject.has("npc") && !jSONObject.isNull("npc")) {
            hudCounterPlagueShipBinding.tvNpc.setText(jSONObject.optString("npc"));
        }
        if (jSONObject.has("players") && !jSONObject.isNull("players")) {
            hudCounterPlagueShipBinding.tvPlayers.setText(jSONObject.optString("players"));
        }
        if (jSONObject.has("containers") && !jSONObject.isNull("containers")) {
            hudCounterPlagueShipBinding.tvContainers.setText(jSONObject.optString("containers"));
        }
        if (jSONObject.has("infection") && !jSONObject.isNull("infection")) {
            int coerceIn = RangesKt.coerceIn(jSONObject.optInt("infection"), 0, 100);
            hudCounterPlagueShipBinding.tvInfection.setText(this.context.getString(R.string.hud_plague_zone_percent, Integer.valueOf(coerceIn)));
            hudCounterPlagueShipBinding.infectionFill.setPercentWidth(coerceIn / 100.0f);
        }
        JSONArray optJSONArray = jSONObject.optJSONArray("crew");
        if (optJSONArray != null) {
            int i = 0;
            for (Object obj : plagueShipCrew()) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                HudCounterPlagueShipCrewItemBinding hudCounterPlagueShipCrewItemBinding = (HudCounterPlagueShipCrewItemBinding) obj;
                if (i < optJSONArray.length()) {
                    int coerceIn2 = RangesKt.coerceIn(optJSONArray.optInt(i), 0, 100);
                    hudCounterPlagueShipCrewItemBinding.tvHp.setText(coerceIn2 > 0 ? this.context.getString(R.string.hud_plague_zone_percent, Integer.valueOf(coerceIn2)) : "");
                    TextView tvHp = hudCounterPlagueShipCrewItemBinding.tvHp;
                    Intrinsics.checkNotNullExpressionValue(tvHp, "tvHp");
                    tvHp.setVisibility(coerceIn2 > 0 && !this.isPlagueShipCleanup ? 0 : 8);
                    hudCounterPlagueShipCrewItemBinding.ivPortrait.setAlpha(coerceIn2 == 0 ? 0.45f : 1.0f);
                }
                i = i2;
            }
            return Unit.INSTANCE;
        }
        return null;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void setPlagueShipStage(int r14) {
        /*
            r13 = this;
            ru.mrlargha.commonui.databinding.HudTaximeterBinding r0 = r13.binding
            ru.mrlargha.commonui.databinding.HudCounterPlagueShipBinding r0 = r0.plagueShip
            r1 = 1
            r2 = 0
            r3 = 2
            if (r14 != r3) goto Lb
            r14 = r1
            goto Lc
        Lb:
            r14 = r2
        Lc:
            r13.isPlagueShipCleanup = r14
            ru.mrlargha.commonui.utils.ui.GradientText.ArizonaGradientTextView r4 = r0.tvTitle
            if (r14 == 0) goto L15
            int r5 = ru.mrlargha.commonui.R.string.hud_plague_phase_cleanup
            goto L17
        L15:
            int r5 = ru.mrlargha.commonui.R.string.hud_plague_phase_outbreak
        L17:
            r4.setText(r5)
            android.widget.LinearLayout r4 = r0.containersGroup
            java.lang.String r5 = "containersGroup"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r5)
            android.view.View r4 = (android.view.View) r4
            r5 = 8
            if (r14 != 0) goto L29
            r6 = r2
            goto L2a
        L29:
            r6 = r5
        L2a:
            r4.setVisibility(r6)
            ru.mrlargha.commonui.utils.ui.GradientText.ArizonaGradientTextView r0 = r0.tvInfection
            java.lang.String[] r3 = new java.lang.String[r3]
            if (r14 == 0) goto L40
            java.lang.String r4 = "#D9F59A"
            r3[r2] = r4
            java.lang.String r4 = "#8CC63F"
            r3[r1] = r4
            java.util.List r3 = kotlin.collections.CollectionsKt.listOf(r3)
            goto L4c
        L40:
            java.lang.String r4 = "#F5E4A0"
            r3[r2] = r4
            java.lang.String r4 = "#D1A94C"
            r3[r1] = r4
            java.util.List r3 = kotlin.collections.CollectionsKt.listOf(r3)
        L4c:
            r0.setColorList(r3)
            java.util.List r13 = r13.plagueShipCrew()
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            java.util.Iterator r13 = r13.iterator()
        L59:
            boolean r0 = r13.hasNext()
            if (r0 == 0) goto Ld7
            java.lang.Object r0 = r13.next()
            ru.mrlargha.commonui.databinding.HudCounterPlagueShipCrewItemBinding r0 = (ru.mrlargha.commonui.databinding.HudCounterPlagueShipCrewItemBinding) r0
            android.widget.TextView r3 = r0.tvHp
            java.lang.String r4 = "tvHp"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r4)
            android.view.View r3 = (android.view.View) r3
            if (r14 != 0) goto L83
            android.widget.TextView r4 = r0.tvHp
            java.lang.CharSequence r4 = r4.getText()
            java.lang.String r6 = "getText(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r6)
            int r4 = r4.length()
            if (r4 <= 0) goto L83
            r4 = r1
            goto L84
        L83:
            r4 = r2
        L84:
            if (r4 == 0) goto L88
            r4 = r2
            goto L89
        L88:
            r4 = r5
        L89:
            r3.setVisibility(r4)
            r3 = 90
            java.lang.String r4 = "crewCard"
            if (r14 == 0) goto Lb8
            ru.mrlargha.commonui.utils.ui.CustomCardView r6 = r0.crewCard
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r4)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r3)
            r11 = 8
            r12 = 0
            r7 = -7726566(0xffffffffff8a1a1a, float:NaN)
            r8 = -14022134(0xffffffffff2a0a0a, float:-2.2602089E38)
            r10 = 0
            ru.mrlargha.commonui.utils.ui.CustomCardView.setBackground$default(r6, r7, r8, r9, r10, r11, r12)
            ru.mrlargha.commonui.utils.ui.CustomCardView r3 = r0.crewCard
            r4 = -2999750(0xffffffffffd23a3a, float:NaN)
            r3.setBorder(r4)
            android.widget.ImageView r0 = r0.ivPortrait
            r3 = 1065353216(0x3f800000, float:1.0)
            r0.setAlpha(r3)
            goto L59
        Lb8:
            ru.mrlargha.commonui.utils.ui.CustomCardView r6 = r0.crewCard
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r4)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r3)
            r11 = 8
            r12 = 0
            r7 = -13749973(0xffffffffff2e312b, float:-2.3154097E38)
            r8 = -15460845(0xffffffffff141613, float:-1.9684036E38)
            r10 = 0
            ru.mrlargha.commonui.utils.ui.CustomCardView.setBackground$default(r6, r7, r8, r9, r10, r11, r12)
            ru.mrlargha.commonui.utils.ui.CustomCardView r0 = r0.crewCard
            r3 = -7432592(0xffffffffff8e9670, float:NaN)
            r0.setBorder(r3)
            goto L59
        Ld7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.commonui.elements.hud.presentation.hud_screens.counter.HudCounter.setPlagueShipStage(int):void");
    }

    private final List<HudCounterPlagueShipCrewItemBinding> plagueShipCrew() {
        HudCounterPlagueShipBinding hudCounterPlagueShipBinding = this.binding.plagueShip;
        return CollectionsKt.listOf((Object[]) new HudCounterPlagueShipCrewItemBinding[]{hudCounterPlagueShipBinding.crewFisherman, hudCounterPlagueShipBinding.crewCook, hudCounterPlagueShipBinding.crewSailor, hudCounterPlagueShipBinding.crewCaptain});
    }

    private final void setupPlagueShip() {
        HudCounterPlagueShipBinding hudCounterPlagueShipBinding = this.binding.plagueShip;
        int i = 0;
        List listOf = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.drawable.hud_counter_plague_ship_fisherman), Integer.valueOf(R.drawable.hud_counter_plague_ship_cook), Integer.valueOf(R.drawable.hud_counter_plague_ship_sailor), Integer.valueOf(R.drawable.hud_counter_plague_ship_captain)});
        for (Object obj : plagueShipCrew()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            HudCounterPlagueShipCrewItemBinding hudCounterPlagueShipCrewItemBinding = (HudCounterPlagueShipCrewItemBinding) obj;
            hudCounterPlagueShipCrewItemBinding.ivPortrait.setImageResource(((Number) listOf.get(i)).intValue());
            hudCounterPlagueShipCrewItemBinding.ivPortrait.setAlpha(1.0f);
            hudCounterPlagueShipCrewItemBinding.tvHp.setText(this.context.getString(R.string.hud_plague_zone_percent, 100));
            i = i2;
        }
        hudCounterPlagueShipBinding.infectionFill.setPercentWidth(0.0f);
        setPlagueShipStage(1);
    }

    private final void setPlagueStage(int i) {
        HudCounterPlagueZoneBinding hudCounterPlagueZoneBinding = this.binding.plagueZone;
        boolean z = i == 2;
        hudCounterPlagueZoneBinding.tvTitle.setText(z ? R.string.hud_plague_phase_cleanup : R.string.hud_plague_phase_outbreak);
        LinearLayout gravesRow = hudCounterPlagueZoneBinding.gravesRow;
        Intrinsics.checkNotNullExpressionValue(gravesRow, "gravesRow");
        gravesRow.setVisibility(!z ? 0 : 8);
        hudCounterPlagueZoneBinding.tvZoneValue.setTextColor(z ? -45737 : -8585398);
        LinearLayout contentColumn = hudCounterPlagueZoneBinding.contentColumn;
        Intrinsics.checkNotNullExpressionValue(contentColumn, "contentColumn");
        LinearLayout linearLayout = contentColumn;
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        if (layoutParams != null) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.topMargin = this.context.getResources().getDimensionPixelSize(z ? R.dimen._23sdp : R.dimen._20sdp);
            linearLayout.setLayoutParams(layoutParams2);
            LinearLayout statsRow = hudCounterPlagueZoneBinding.statsRow;
            Intrinsics.checkNotNullExpressionValue(statsRow, "statsRow");
            LinearLayout linearLayout2 = statsRow;
            ViewGroup.LayoutParams layoutParams3 = linearLayout2.getLayoutParams();
            if (layoutParams3 != null) {
                LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams3;
                layoutParams4.topMargin = z ? 0 : this.context.getResources().getDimensionPixelSize(R.dimen._2sdp);
                linearLayout2.setLayoutParams(layoutParams4);
                CustomCardView infoPill = hudCounterPlagueZoneBinding.infoPill;
                Intrinsics.checkNotNullExpressionValue(infoPill, "infoPill");
                CustomCardView customCardView = infoPill;
                ViewGroup.LayoutParams layoutParams5 = customCardView.getLayoutParams();
                if (layoutParams5 != null) {
                    LinearLayout.LayoutParams layoutParams6 = (LinearLayout.LayoutParams) layoutParams5;
                    layoutParams6.topMargin = this.context.getResources().getDimensionPixelSize(z ? R.dimen._4sdp : R.dimen._2sdp);
                    customCardView.setLayoutParams(layoutParams6);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            }
            throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
    }

    private final void setupTeamScore() {
        HudCounterTeamScoreBinding hudCounterTeamScoreBinding = this.binding.teamScore;
        hudCounterTeamScoreBinding.redTeam.tvTeam.setText(R.string.hud_team_score_red);
        hudCounterTeamScoreBinding.blueTeam.tvTeam.setText(R.string.hud_team_score_blue);
        hudCounterTeamScoreBinding.blueTeam.tvScore.setColorList(TEAM_SCORE_BLUE_COLORS);
    }

    private final void bindTeamScoreInfo(JSONObject jSONObject) {
        HudCounterTeamScoreBinding hudCounterTeamScoreBinding = this.binding.teamScore;
        if (jSONObject.has(CasesSameCasesAdapter.NEW) && !jSONObject.isNull(CasesSameCasesAdapter.NEW)) {
            hudCounterTeamScoreBinding.redTeam.tvScore.setText(jSONObject.optString(CasesSameCasesAdapter.NEW));
        }
        if (jSONObject.has("blue") && !jSONObject.isNull("blue")) {
            hudCounterTeamScoreBinding.blueTeam.tvScore.setText(jSONObject.optString("blue"));
        }
        if (!jSONObject.has("round") || jSONObject.isNull("round")) {
            return;
        }
        hudCounterTeamScoreBinding.tvRound.setText(this.context.getString(R.string.hud_team_score_round, Integer.valueOf(jSONObject.optInt("round"))));
    }

    private final boolean bindWerewolfInfo(JSONObject jSONObject) {
        boolean z = this.currentType == TypeTaximeter.WEREWOLF_HUMAN || this.currentType == TypeTaximeter.WEREWOLF;
        TypeTaximeter typeTaximeter = null;
        if (jSONObject.has("type") && !jSONObject.isNull("type")) {
            String optString = jSONObject.optString("type");
            if (Intrinsics.areEqual(optString, WEREWOLF_ROLE_HUMAN)) {
                typeTaximeter = TypeTaximeter.WEREWOLF_HUMAN;
            } else if (Intrinsics.areEqual(optString, WEREWOLF_ROLE_WEREWOLF)) {
                typeTaximeter = TypeTaximeter.WEREWOLF;
            } else if (z) {
                Log.w(TAG, "Unknown werewolf role type: " + optString);
            }
        }
        boolean z2 = jSONObject.has("points") || jSONObject.has("maxPoints");
        if (typeTaximeter != null || (z && z2)) {
            if (typeTaximeter != null && typeTaximeter != this.currentType) {
                if (z) {
                    applyWerewolfRole(typeTaximeter);
                } else {
                    setTaximeterType(typeTaximeter.getId());
                }
            }
            if (jSONObject.has("points") && !jSONObject.isNull("points")) {
                this.werewolfPoints = Integer.valueOf(jSONObject.optInt("points"));
            }
            if (jSONObject.has("maxPoints") && !jSONObject.isNull("maxPoints")) {
                this.werewolfMaxPoints = Integer.valueOf(jSONObject.optInt("maxPoints"));
            }
            bindWerewolfScore();
            return true;
        }
        return false;
    }

    private final void applyWerewolfRole(TypeTaximeter typeTaximeter) {
        HudCounterWerewolfRoleBinding hudCounterWerewolfRoleBinding = this.binding.werewolfRole;
        this.currentType = typeTaximeter;
        if (typeTaximeter == TypeTaximeter.WEREWOLF) {
            hudCounterWerewolfRoleBinding.tvTitle.setText(R.string.hud_werewolf_role_werewolf);
            hudCounterWerewolfRoleBinding.ivBackground.setImageResource(R.drawable.hud_counter_werewolf_role_werewolf_bg);
            hudCounterWerewolfRoleBinding.timerCard.setBackground(-6776680);
        } else {
            hudCounterWerewolfRoleBinding.tvTitle.setText(R.string.hud_werewolf_role_human);
            hudCounterWerewolfRoleBinding.ivBackground.setImageResource(R.drawable.hud_counter_werewolf_role_human_bg);
            hudCounterWerewolfRoleBinding.timerCard.setBackground(-14645074);
        }
        hudCounterWerewolfRoleBinding.timerCard.setBackgroundAlpha(30);
    }

    private final void bindWerewolfScore() {
        HudCounterWerewolfRoleBinding hudCounterWerewolfRoleBinding = this.binding.werewolfRole;
        Integer num = this.werewolfPoints;
        if (num != null) {
            int intValue = num.intValue();
            Integer num2 = this.werewolfMaxPoints;
            if (num2 == null) {
                hudCounterWerewolfRoleBinding.tvScore.setText(String.valueOf(intValue));
                hudCounterWerewolfRoleBinding.tvScore.setContentDescription(null);
                return;
            }
            hudCounterWerewolfRoleBinding.tvScore.setText(intValue + "/" + num2);
            hudCounterWerewolfRoleBinding.tvScore.setContentDescription(this.context.getString(R.string.hud_werewolf_role_score_description, Integer.valueOf(intValue), num2));
        }
    }

    private final void bindGhostRiftInfo(JSONObject jSONObject) {
        SpannedString spannedString;
        if (!jSONObject.has("rifts") || jSONObject.isNull("rifts")) {
            return;
        }
        String optString = jSONObject.optString("rifts");
        String optString2 = jSONObject.optString("riftsTotal");
        if (jSONObject.isNull("riftsTotal")) {
            optString2 = null;
        }
        if (optString2 == null) {
            optString2 = "";
        }
        TextView textView = this.binding.ghostRift.tvRifts;
        if (optString2.length() == 0) {
            spannedString = optString;
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) optString);
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(Color.parseColor(GHOST_RIFT_TOTAL_COLOR));
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) ("/" + optString2));
            spannableStringBuilder.setSpan(foregroundColorSpan, length, spannableStringBuilder.length(), 17);
            spannedString = new SpannedString(spannableStringBuilder);
        }
        textView.setText(spannedString);
    }

    private final List<Boolean> parseBooleanArrayPayload(String str) {
        String obj = StringsKt.trim((CharSequence) str).toString();
        if (obj.length() == 0) {
            return null;
        }
        try {
            JSONArray jSONArray = new JSONArray(obj);
            int length = jSONArray.length();
            ArrayList arrayList = new ArrayList(length);
            for (int i = 0; i < length; i++) {
                Object opt = jSONArray.opt(i);
                if (!(opt instanceof Boolean)) {
                    return null;
                }
                arrayList.add(Boolean.valueOf(((Boolean) opt).booleanValue()));
            }
            return arrayList;
        } catch (JSONException unused) {
            return null;
        }
    }

    private final void bindTofuAdditionalIndicators(List<Boolean> list) {
        HudCounterTofuCoolingBinding hudCounterTofuCoolingBinding = this.binding.tofuCooling;
        hudCounterTofuCoolingBinding.additionalIndicators.removeAllViews();
        if (list.isEmpty()) {
            LinearLayout additionalIndicators = hudCounterTofuCoolingBinding.additionalIndicators;
            Intrinsics.checkNotNullExpressionValue(additionalIndicators, "additionalIndicators");
            additionalIndicators.setVisibility(8);
            return;
        }
        LinearLayout additionalIndicators2 = hudCounterTofuCoolingBinding.additionalIndicators;
        Intrinsics.checkNotNullExpressionValue(additionalIndicators2, "additionalIndicators");
        additionalIndicators2.setVisibility(0);
        LayoutInflater from = LayoutInflater.from(this.context);
        int dimensionPixelSize = this.context.getResources().getDimensionPixelSize(R.dimen._4sdp);
        int parseColor = Color.parseColor(TOFU_INDICATOR_TRUE_COLOR);
        int parseColor2 = Color.parseColor(TOFU_INDICATOR_FALSE_COLOR);
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            boolean booleanValue = ((Boolean) obj).booleanValue();
            View inflate = from.inflate(R.layout.hud_counter_tofu_cooling_indicator, (ViewGroup) hudCounterTofuCoolingBinding.additionalIndicators, false);
            Intrinsics.checkNotNull(inflate, "null cannot be cast to non-null type ru.mrlargha.commonui.utils.ui.CustomCardView");
            CustomCardView customCardView = (CustomCardView) inflate;
            customCardView.setBackground(booleanValue ? parseColor : parseColor2);
            ViewGroup.LayoutParams layoutParams = customCardView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            if (i > 0) {
                layoutParams2.topMargin = dimensionPixelSize;
            }
            hudCounterTofuCoolingBinding.additionalIndicators.addView(customCardView, layoutParams2);
            i = i2;
        }
    }

    private final void setVisible(TypeTaximeter typeTaximeter) {
        HudTaximeterBinding hudTaximeterBinding = this.binding;
        LinearLayout root = hudTaximeterBinding.hudTaximeterLayoutContainer.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        root.setVisibility(8);
        FrameLayout root2 = hudTaximeterBinding.hudTaximeterArmySecond.getRoot();
        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
        root2.setVisibility(8);
        FrameLayout root3 = hudTaximeterBinding.counter.getRoot();
        Intrinsics.checkNotNullExpressionValue(root3, "getRoot(...)");
        root3.setVisibility(8);
        LinearLayout root4 = hudTaximeterBinding.noiseLevel.getRoot();
        Intrinsics.checkNotNullExpressionValue(root4, "getRoot(...)");
        root4.setVisibility(typeTaximeter == TypeTaximeter.NOISE_LEVEL ? 0 : 8);
        LinearLayout root5 = hudTaximeterBinding.accumulatedEnergy.getRoot();
        Intrinsics.checkNotNullExpressionValue(root5, "getRoot(...)");
        root5.setVisibility(typeTaximeter == TypeTaximeter.ACCUMULATED_ENERGY ? 0 : 8);
        LinearLayout root6 = hudTaximeterBinding.distanceToHome.getRoot();
        Intrinsics.checkNotNullExpressionValue(root6, "getRoot(...)");
        root6.setVisibility(typeTaximeter == TypeTaximeter.DISTANCE_TO_HOME ? 0 : 8);
        FrameLayout root7 = hudTaximeterBinding.busCondition.getRoot();
        Intrinsics.checkNotNullExpressionValue(root7, "getRoot(...)");
        root7.setVisibility(typeTaximeter == TypeTaximeter.BUS_CONDITION ? 0 : 8);
        LinearLayout root8 = hudTaximeterBinding.killedZombies.getRoot();
        Intrinsics.checkNotNullExpressionValue(root8, "getRoot(...)");
        root8.setVisibility(typeTaximeter == TypeTaximeter.KILLED_ZOMBIES ? 0 : 8);
        LinearLayout root9 = hudTaximeterBinding.zombieMode.getRoot();
        Intrinsics.checkNotNullExpressionValue(root9, "getRoot(...)");
        root9.setVisibility(typeTaximeter == TypeTaximeter.ZOMBIE_MODE ? 0 : 8);
        LinearLayout root10 = hudTaximeterBinding.halloweenCoins.getRoot();
        Intrinsics.checkNotNullExpressionValue(root10, "getRoot(...)");
        root10.setVisibility(typeTaximeter == TypeTaximeter.HALLOWEENS_COINS ? 0 : 8);
        FrameLayout root11 = hudTaximeterBinding.lordRigns.getRoot();
        Intrinsics.checkNotNullExpressionValue(root11, "getRoot(...)");
        root11.setVisibility(typeTaximeter == TypeTaximeter.LORD_RINGS ? 0 : 8);
        FrameLayout root12 = hudTaximeterBinding.ghosts.getRoot();
        Intrinsics.checkNotNullExpressionValue(root12, "getRoot(...)");
        root12.setVisibility(typeTaximeter == TypeTaximeter.GHOSTS ? 0 : 8);
        LinearLayout root13 = hudTaximeterBinding.franclinStein.getRoot();
        Intrinsics.checkNotNullExpressionValue(root13, "getRoot(...)");
        root13.setVisibility(typeTaximeter == TypeTaximeter.FRANCLIN_STEIN ? 0 : 8);
        FrameLayout root14 = hudTaximeterBinding.conditionSled.getRoot();
        Intrinsics.checkNotNullExpressionValue(root14, "getRoot(...)");
        root14.setVisibility(typeTaximeter == TypeTaximeter.CONDITION_SLED ? 0 : 8);
        FrameLayout root15 = hudTaximeterBinding.conditionPackage.getRoot();
        Intrinsics.checkNotNullExpressionValue(root15, "getRoot(...)");
        root15.setVisibility(typeTaximeter == TypeTaximeter.CONDITION_PACKAGE ? 0 : 8);
        FrameLayout root16 = hudTaximeterBinding.rollingSnowball.getRoot();
        Intrinsics.checkNotNullExpressionValue(root16, "getRoot(...)");
        root16.setVisibility(typeTaximeter == TypeTaximeter.ROLLING_SNOWBALL ? 0 : 8);
        FrameLayout root17 = hudTaximeterBinding.deliveryGifts.getRoot();
        Intrinsics.checkNotNullExpressionValue(root17, "getRoot(...)");
        root17.setVisibility(typeTaximeter == TypeTaximeter.DELIVERY_GIFTS ? 0 : 8);
        FrameLayout root18 = hudTaximeterBinding.brokingIce.getRoot();
        Intrinsics.checkNotNullExpressionValue(root18, "getRoot(...)");
        root18.setVisibility(typeTaximeter == TypeTaximeter.BROKING_ICE ? 0 : 8);
        FrameLayout root19 = hudTaximeterBinding.newYearTaxi.getRoot();
        Intrinsics.checkNotNullExpressionValue(root19, "getRoot(...)");
        root19.setVisibility(typeTaximeter == TypeTaximeter.NEW_YEAR_TAXI ? 0 : 8);
        FrameLayout root20 = hudTaximeterBinding.searchCrystal.getRoot();
        Intrinsics.checkNotNullExpressionValue(root20, "getRoot(...)");
        root20.setVisibility(typeTaximeter == TypeTaximeter.SEARCH_CRYSTALS ? 0 : 8);
        FrameLayout root21 = hudTaximeterBinding.baseJumping.getRoot();
        Intrinsics.checkNotNullExpressionValue(root21, "getRoot(...)");
        root21.setVisibility(typeTaximeter == TypeTaximeter.BASE_JUMPING ? 0 : 8);
        FrameLayout root22 = hudTaximeterBinding.supply.getRoot();
        Intrinsics.checkNotNullExpressionValue(root22, "getRoot(...)");
        root22.setVisibility(typeTaximeter == TypeTaximeter.SUPPLY ? 0 : 8);
        FrameLayout root23 = hudTaximeterBinding.shootingGallery.getRoot();
        Intrinsics.checkNotNullExpressionValue(root23, "getRoot(...)");
        root23.setVisibility(typeTaximeter == TypeTaximeter.SHOOTING_GALLERY ? 0 : 8);
        FrameLayout root24 = hudTaximeterBinding.combineCondition.getRoot();
        Intrinsics.checkNotNullExpressionValue(root24, "getRoot(...)");
        root24.setVisibility(typeTaximeter == TypeTaximeter.COMBINE_CONDITION ? 0 : 8);
        FrameLayout root25 = hudTaximeterBinding.escape.getRoot();
        Intrinsics.checkNotNullExpressionValue(root25, "getRoot(...)");
        root25.setVisibility(typeTaximeter == TypeTaximeter.ESCAPE ? 0 : 8);
        LinearLayout root26 = hudTaximeterBinding.tofuCooling.getRoot();
        Intrinsics.checkNotNullExpressionValue(root26, "getRoot(...)");
        root26.setVisibility(typeTaximeter == TypeTaximeter.TOFU_COOLING ? 0 : 8);
        CustomCardView root27 = hudTaximeterBinding.racePosition.getRoot();
        Intrinsics.checkNotNullExpressionValue(root27, "getRoot(...)");
        root27.setVisibility(typeTaximeter == TypeTaximeter.RACE_POSITION ? 0 : 8);
        FrameLayout root28 = hudTaximeterBinding.damageAssessment.getRoot();
        Intrinsics.checkNotNullExpressionValue(root28, "getRoot(...)");
        root28.setVisibility(typeTaximeter == TypeTaximeter.DAMAGE_ASSESSMENT ? 0 : 8);
        FrameLayout root29 = hudTaximeterBinding.santaCar.getRoot();
        Intrinsics.checkNotNullExpressionValue(root29, "getRoot(...)");
        root29.setVisibility(typeTaximeter == TypeTaximeter.SANTA_CAR ? 0 : 8);
        FrameLayout root30 = hudTaximeterBinding.bimoCounter.getRoot();
        Intrinsics.checkNotNullExpressionValue(root30, "getRoot(...)");
        root30.setVisibility(typeTaximeter == TypeTaximeter.BIMO_DEFENSE ? 0 : 8);
        FrameLayout root31 = hudTaximeterBinding.luminaCounter.getRoot();
        Intrinsics.checkNotNullExpressionValue(root31, "getRoot(...)");
        root31.setVisibility(typeTaximeter == TypeTaximeter.LUMINA_ESCORT ? 0 : 8);
        FrameLayout root32 = hudTaximeterBinding.chaseCounter.getRoot();
        Intrinsics.checkNotNullExpressionValue(root32, "getRoot(...)");
        root32.setVisibility(typeTaximeter == TypeTaximeter.VICTOR_CHASE ? 0 : 8);
        FrameLayout root33 = hudTaximeterBinding.doorCounter.getRoot();
        Intrinsics.checkNotNullExpressionValue(root33, "getRoot(...)");
        root33.setVisibility(typeTaximeter == TypeTaximeter.DOOR_HACK ? 0 : 8);
        FrameLayout root34 = hudTaximeterBinding.stationsCounter.getRoot();
        Intrinsics.checkNotNullExpressionValue(root34, "getRoot(...)");
        root34.setVisibility(typeTaximeter == TypeTaximeter.SHIELD_SUBSTATIONS ? 0 : 8);
        FrameLayout root35 = hudTaximeterBinding.krampCounter.getRoot();
        Intrinsics.checkNotNullExpressionValue(root35, "getRoot(...)");
        root35.setVisibility(typeTaximeter == TypeTaximeter.BOSS_KRAMP ? 0 : 8);
        FrameLayout root36 = hudTaximeterBinding.victorCounter.getRoot();
        Intrinsics.checkNotNullExpressionValue(root36, "getRoot(...)");
        root36.setVisibility(typeTaximeter == TypeTaximeter.BOSS_VICTOR ? 0 : 8);
        FrameLayout root37 = hudTaximeterBinding.charityCoverage.getRoot();
        Intrinsics.checkNotNullExpressionValue(root37, "getRoot(...)");
        root37.setVisibility(typeTaximeter == TypeTaximeter.CHARITY_COVERAGE ? 0 : 8);
        FrameLayout root38 = hudTaximeterBinding.firefighter.getRoot();
        Intrinsics.checkNotNullExpressionValue(root38, "getRoot(...)");
        root38.setVisibility(typeTaximeter == TypeTaximeter.FIRE_FIGHTER_GATHERING || typeTaximeter == TypeTaximeter.FIRE_FIGHTER_CHECK || typeTaximeter == TypeTaximeter.FIRE_FIGHTER_CHECKING ? 0 : 8);
        FrameLayout root39 = hudTaximeterBinding.werewolfRole.getRoot();
        Intrinsics.checkNotNullExpressionValue(root39, "getRoot(...)");
        root39.setVisibility(typeTaximeter == TypeTaximeter.WEREWOLF_HUMAN || typeTaximeter == TypeTaximeter.WEREWOLF ? 0 : 8);
        FrameLayout root40 = hudTaximeterBinding.plagueZone.getRoot();
        Intrinsics.checkNotNullExpressionValue(root40, "getRoot(...)");
        root40.setVisibility(typeTaximeter == TypeTaximeter.PLAGUE_ZONE ? 0 : 8);
        FrameLayout root41 = hudTaximeterBinding.ghostRift.getRoot();
        Intrinsics.checkNotNullExpressionValue(root41, "getRoot(...)");
        root41.setVisibility(typeTaximeter == TypeTaximeter.GHOST_RIFT ? 0 : 8);
        FrameLayout root42 = hudTaximeterBinding.plagueShip.getRoot();
        Intrinsics.checkNotNullExpressionValue(root42, "getRoot(...)");
        root42.setVisibility(typeTaximeter == TypeTaximeter.PLAGUE_SHIP ? 0 : 8);
        FrameLayout root43 = hudTaximeterBinding.epidemicZone.getRoot();
        Intrinsics.checkNotNullExpressionValue(root43, "getRoot(...)");
        root43.setVisibility(typeTaximeter == TypeTaximeter.EPIDEMIC_ZONE ? 0 : 8);
        FrameLayout root44 = hudTaximeterBinding.teamScore.getRoot();
        Intrinsics.checkNotNullExpressionValue(root44, "getRoot(...)");
        root44.setVisibility(typeTaximeter == TypeTaximeter.TEAM_SCORE ? 0 : 8);
        FrameLayout root45 = hudTaximeterBinding.charityCoverage.getRoot();
        Intrinsics.checkNotNullExpressionValue(root45, "getRoot(...)");
        root45.setVisibility(typeTaximeter == TypeTaximeter.CHARITY_COVERAGE ? 0 : 8);
    }

    private final void placeFirefighterTimer(int i) {
        LinearLayout firefighterColumn = this.binding.firefighter.firefighterColumn;
        Intrinsics.checkNotNullExpressionValue(firefighterColumn, "firefighterColumn");
        CustomCardView firefighterTimerPlate = this.binding.firefighter.firefighterTimerPlate;
        Intrinsics.checkNotNullExpressionValue(firefighterTimerPlate, "firefighterTimerPlate");
        CustomCardView customCardView = firefighterTimerPlate;
        if (firefighterColumn.indexOfChild(customCardView) == i) {
            return;
        }
        firefighterColumn.removeView(customCardView);
        firefighterColumn.addView(customCardView, i);
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0006\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lru/mrlargha/commonui/elements/hud/presentation/hud_screens/counter/HudCounter$Companion;", "", "<init>", "()V", "TOFU_INDICATOR_TRUE_COLOR", "", "TOFU_INDICATOR_FALSE_COLOR", "GHOST_RIFT_TOTAL_COLOR", "PLAGUE_STAGE_OUTBREAK", "", "PLAGUE_STAGE_CLEANUP", "PLAGUE_SHIP_DEAD_ALPHA", "", "EPIDEMIC_DONE_COLOR", "EPIDEMIC_ICON_COLOR", "TEAM_SCORE_BLUE_COLORS", "", "getTEAM_SCORE_BLUE_COLORS", "()Ljava/util/List;", "WEREWOLF_ROLE_HUMAN", "WEREWOLF_ROLE_WEREWOLF", "TAG", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<String> getTEAM_SCORE_BLUE_COLORS() {
            return HudCounter.TEAM_SCORE_BLUE_COLORS;
        }
    }
}

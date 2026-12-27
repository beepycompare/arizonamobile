package ru.mrlargha.commonui.elements.hud.presentation.hud_screens.counter;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.arizonagames.feature.arizona.newyearmail.ui.MailCardAdapter;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONObject;
import ru.mrlargha.commonui.R;
import ru.mrlargha.commonui.databinding.HudCounterBossBarBinding;
import ru.mrlargha.commonui.databinding.HudCounterDoorBinding;
import ru.mrlargha.commonui.databinding.HudCounterStationsBinding;
import ru.mrlargha.commonui.databinding.HudCounterVictorBinding;
import ru.mrlargha.commonui.databinding.HudTaximeterBinding;
import ru.mrlargha.commonui.elements.hud.presentation.TypeTaximeter;
import ru.mrlargha.commonui.utils.UtilsKt;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
import ru.mrlargha.commonui.utils.ui.VerticalGradientTextView;
@Metadata(d1 = {"\u0000q\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u000e\u0018\u0000 42\u00020\u0001:\u00014B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\u0018\u0010\u0016\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0017\u001a\u00020\u0015J\u0018\u0010\u0018\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0017\u001a\u00020\u0015J\u0017\u0010\u0019\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0017\u001a\u00020\u0015H\u0002¢\u0006\u0002\u0010\u001aJ\u0006\u0010\u001b\u001a\u00020\u001cJ\u0010\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0010\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0010\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J \u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u001a\u0010&\u001a\u00020\u001c2\u0006\u0010'\u001a\u00020(2\b\u0010\u0014\u001a\u0004\u0018\u00010)H\u0002J\u0010\u0010*\u001a\u00020\u001c2\u0006\u0010+\u001a\u00020\fH\u0002J\b\u0010,\u001a\u00020\u001cH\u0002J\u001e\u0010-\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0018\u00010.2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0019\u0010/\u001a\u0004\u0018\u00010\f2\b\u0010\u0014\u001a\u0004\u0018\u00010)H\u0002¢\u0006\u0002\u00100J\u0010\u00101\u001a\u00020\f2\u0006\u00102\u001a\u00020\fH\u0002J\u0010\u00103\u001a\u00020!2\u0006\u00102\u001a\u00020\fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000f¨\u00065"}, d2 = {"Lru/mrlargha/commonui/elements/hud/presentation/hud_screens/counter/HudEventCountersBinder;", "", "binding", "Lru/mrlargha/commonui/databinding/HudTaximeterBinding;", "<init>", "(Lru/mrlargha/commonui/databinding/HudTaximeterBinding;)V", "context", "Landroid/content/Context;", "kotlin.jvm.PlatformType", "handler", "Landroid/os/Handler;", "reportSecondsLeft", "", "reportTick", "ru/mrlargha/commonui/elements/hud/presentation/hud_screens/counter/HudEventCountersBinder$reportTick$1", "Lru/mrlargha/commonui/elements/hud/presentation/hud_screens/counter/HudEventCountersBinder$reportTick$1;", "bindValue", "", "type", "Lru/mrlargha/commonui/elements/hud/presentation/TypeTaximeter;", "text", "", "bindCountdown", "data", "bindAdditionalInfo", "parseReportSeconds", "(Ljava/lang/String;)Ljava/lang/Integer;", "clear", "", "bindDoor", "bindStations", "bindVictor", "bindBossHealth", "", "healthView", "Landroid/widget/TextView;", "bar", "Lru/mrlargha/commonui/databinding/HudCounterBossBarBinding;", "applyTimerColors", MailCardAdapter.PAYLOAD_TIMER, "Lru/mrlargha/commonui/utils/ui/VerticalGradientTextView;", "", "startReportTimer", "seconds", "renderReportTimer", "parseFraction", "Lkotlin/Pair;", "parseSeconds", "(Ljava/lang/CharSequence;)Ljava/lang/Integer;", "color", "res", "dimen", "Companion", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class HudEventCountersBinder {
    @Deprecated
    public static final int CRITICAL_SECONDS = 10;
    private static final Companion Companion = new Companion(null);
    private static final Regex FRACTION_REGEX = new Regex("(\\d+)\\s*/\\s*(\\d+)");
    @Deprecated
    public static final long MILLIS_PER_SECOND = 1000;
    @Deprecated
    public static final float VICTOR_LAST_THRESHOLD = 0.3f;
    @Deprecated
    public static final float VICTOR_SHIELD_THRESHOLD = 0.6f;
    private final HudTaximeterBinding binding;
    private final Context context;
    private final Handler handler;
    private int reportSecondsLeft;
    private final HudEventCountersBinder$reportTick$1 reportTick;

    @Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
    public static final class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TypeTaximeter.values().length];
            try {
                iArr[TypeTaximeter.BIMO_DEFENSE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TypeTaximeter.DOOR_HACK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TypeTaximeter.SHIELD_SUBSTATIONS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TypeTaximeter.BOSS_KRAMP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TypeTaximeter.BOSS_VICTOR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public HudEventCountersBinder(HudTaximeterBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.binding = binding;
        this.context = binding.getRoot().getContext();
        this.handler = new Handler(Looper.getMainLooper());
        this.reportTick = new Runnable() {
            @Override
            public void run() {
                int i;
                int i2;
                Handler handler;
                HudEventCountersBinder hudEventCountersBinder = HudEventCountersBinder.this;
                i = hudEventCountersBinder.reportSecondsLeft;
                hudEventCountersBinder.reportSecondsLeft = i - 1;
                HudEventCountersBinder.this.renderReportTimer();
                i2 = HudEventCountersBinder.this.reportSecondsLeft;
                if (i2 > 0) {
                    handler = HudEventCountersBinder.this.handler;
                    handler.postDelayed(this, 1000L);
                }
            }
        };
        for (final VerticalGradientTextView verticalGradientTextView : CollectionsKt.listOf((Object[]) new VerticalGradientTextView[]{binding.bimoCounter.tvTimer, binding.luminaCounter.tvTimer, binding.chaseCounter.tvTimer})) {
            verticalGradientTextView.setOnTextUpdated(new Function1() {
                @Override
                public final Object invoke(Object obj) {
                    return HudEventCountersBinder.lambda$0$0(HudEventCountersBinder.this, verticalGradientTextView, (CharSequence) obj);
                }
            });
        }
        View threshold2 = this.binding.krampCounter.bar.threshold2;
        Intrinsics.checkNotNullExpressionValue(threshold2, "threshold2");
        threshold2.setVisibility(8);
    }

    static final Unit lambda$0$0(HudEventCountersBinder hudEventCountersBinder, VerticalGradientTextView verticalGradientTextView, CharSequence charSequence) {
        Intrinsics.checkNotNull(verticalGradientTextView);
        hudEventCountersBinder.applyTimerColors(verticalGradientTextView, charSequence);
        return Unit.INSTANCE;
    }

    public final boolean bindValue(TypeTaximeter typeTaximeter, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        int i = typeTaximeter == null ? -1 : WhenMappings.$EnumSwitchMapping$0[typeTaximeter.ordinal()];
        if (i == 1) {
            this.binding.bimoCounter.tvValue.setText(text);
        } else if (i == 2) {
            bindDoor(text);
        } else if (i == 3) {
            bindStations(text);
        } else if (i == 4) {
            TextView tvHealth = this.binding.krampCounter.tvHealth;
            Intrinsics.checkNotNullExpressionValue(tvHealth, "tvHealth");
            HudCounterBossBarBinding bar = this.binding.krampCounter.bar;
            Intrinsics.checkNotNullExpressionValue(bar, "bar");
            bindBossHealth(tvHealth, bar, text);
        } else if (i != 5) {
            return false;
        } else {
            bindVictor(text);
        }
        return true;
    }

    public final boolean bindCountdown(TypeTaximeter typeTaximeter, String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (typeTaximeter != TypeTaximeter.BOSS_KRAMP) {
            return false;
        }
        Integer parseReportSeconds = parseReportSeconds(data);
        if (parseReportSeconds != null) {
            startReportTimer(parseReportSeconds.intValue());
            return true;
        }
        return true;
    }

    public final boolean bindAdditionalInfo(TypeTaximeter typeTaximeter, String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return bindCountdown(typeTaximeter, data);
    }

    private final Integer parseReportSeconds(String str) {
        Object m9987constructorimpl;
        String obj = StringsKt.trim((CharSequence) str).toString();
        Integer intOrNull = StringsKt.toIntOrNull(obj);
        if (intOrNull == null) {
            try {
                Result.Companion companion = Result.Companion;
                HudEventCountersBinder hudEventCountersBinder = this;
                m9987constructorimpl = Result.m9987constructorimpl(Integer.valueOf(new JSONObject(obj).getInt(MailCardAdapter.PAYLOAD_TIMER)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                m9987constructorimpl = Result.m9987constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9993isFailureimpl(m9987constructorimpl)) {
                m9987constructorimpl = null;
            }
            return (Integer) m9987constructorimpl;
        }
        return intOrNull;
    }

    public final void clear() {
        this.handler.removeCallbacks(this.reportTick);
        this.reportSecondsLeft = 0;
        renderReportTimer();
    }

    private final void bindDoor(String str) {
        HudCounterDoorBinding hudCounterDoorBinding = this.binding.doorCounter;
        Pair<Integer, Integer> parseFraction = parseFraction(str);
        if (parseFraction == null) {
            parseFraction = TuplesKt.to(null, null);
        }
        Integer component1 = parseFraction.component1();
        Integer component2 = parseFraction.component2();
        boolean z = true;
        boolean z2 = component1 != null && component1.intValue() == 0;
        hudCounterDoorBinding.tvProgress.setTextColor(color(z2 ? R.color.hud_event_counter_alert : R.color.white));
        TextView tvProgress = hudCounterDoorBinding.tvProgress;
        Intrinsics.checkNotNullExpressionValue(tvProgress, "tvProgress");
        UtilsKt.setTextColoredFromSeparator(tvProgress, str, '/', color(R.color.hud_event_counter_value_secondary));
        hudCounterDoorBinding.track.setBackground(color(z2 ? R.color.hud_event_counter_door_track_alert : R.color.hud_event_counter_door_track));
        float intValue = (component1 == null || component2 == null || component2.intValue() <= 0) ? 0.0f : component1.intValue() / component2.intValue();
        CustomCardView fill = hudCounterDoorBinding.fill;
        Intrinsics.checkNotNullExpressionValue(fill, "fill");
        CustomCardView customCardView = fill;
        if (z2 || intValue <= 0.0f) {
            z = false;
        }
        customCardView.setVisibility(z ? 0 : 8);
        CustomCardView customCardView2 = hudCounterDoorBinding.fill;
        ViewGroup.LayoutParams layoutParams = hudCounterDoorBinding.fill.getLayoutParams();
        layoutParams.width = MathKt.roundToInt(dimen(R.dimen._62sdp) * RangesKt.coerceIn(intValue, 0.0f, 1.0f));
        customCardView2.setLayoutParams(layoutParams);
    }

    private final void bindStations(String str) {
        HudCounterStationsBinding hudCounterStationsBinding = this.binding.stationsCounter;
        TextView tvCount = hudCounterStationsBinding.tvCount;
        Intrinsics.checkNotNullExpressionValue(tvCount, "tvCount");
        UtilsKt.setTextColoredFromSeparator(tvCount, str, '/', color(R.color.hud_event_counter_stations_secondary));
        Pair<Integer, Integer> parseFraction = parseFraction(str);
        if (parseFraction == null) {
            return;
        }
        int intValue = parseFraction.component1().intValue();
        int intValue2 = parseFraction.component2().intValue();
        int i = 0;
        for (Object obj : CollectionsKt.listOf((Object[]) new ImageView[]{hudCounterStationsBinding.ivStation1, hudCounterStationsBinding.ivStation2, hudCounterStationsBinding.ivStation3})) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ImageView imageView = (ImageView) obj;
            Intrinsics.checkNotNull(imageView);
            imageView.setVisibility(i < intValue2 ? 0 : 8);
            imageView.setImageResource(i < intValue ? R.drawable.hud_counter_stations_off : R.drawable.hud_counter_stations_on);
            i = i2;
        }
    }

    private final void bindVictor(String str) {
        int i;
        HudCounterVictorBinding hudCounterVictorBinding = this.binding.victorCounter;
        TextView tvHealth = hudCounterVictorBinding.tvHealth;
        Intrinsics.checkNotNullExpressionValue(tvHealth, "tvHealth");
        HudCounterBossBarBinding bar = hudCounterVictorBinding.bar;
        Intrinsics.checkNotNullExpressionValue(bar, "bar");
        float bindBossHealth = bindBossHealth(tvHealth, bar, str);
        if (bindBossHealth > 0.6f) {
            i = R.drawable.hud_counter_boss_fill_red;
        } else if (bindBossHealth > 0.3f) {
            i = R.drawable.hud_counter_boss_fill_blue;
        } else {
            i = R.drawable.hud_counter_boss_fill_yellow;
        }
        hudCounterVictorBinding.bar.ivFill.setImageResource(i);
        ImageView ivShield = hudCounterVictorBinding.ivShield;
        Intrinsics.checkNotNullExpressionValue(ivShield, "ivShield");
        ivShield.setVisibility(i == R.drawable.hud_counter_boss_fill_blue ? 0 : 8);
    }

    private final float bindBossHealth(TextView textView, HudCounterBossBarBinding hudCounterBossBarBinding, String str) {
        SpannableString spannableString = str;
        int indexOf$default = StringsKt.indexOf$default((CharSequence) spannableString, '/', 0, false, 6, (Object) null);
        if (indexOf$default != -1) {
            SpannableString spannableString2 = new SpannableString(spannableString);
            spannableString2.setSpan(new ForegroundColorSpan(color(R.color.hud_event_counter_boss_secondary)), indexOf$default, str.length(), 33);
            spannableString2.setSpan(new AbsoluteSizeSpan(MathKt.roundToInt(dimen(R.dimen._6sdp))), indexOf$default, str.length(), 33);
            spannableString = spannableString2;
        }
        textView.setText(spannableString);
        Pair<Integer, Integer> parseFraction = parseFraction(str);
        if (parseFraction == null) {
            return 0.0f;
        }
        int intValue = parseFraction.component1().intValue();
        int intValue2 = parseFraction.component2().intValue();
        float coerceIn = intValue2 > 0 ? RangesKt.coerceIn(intValue / intValue2, 0.0f, 1.0f) : 0.0f;
        FrameLayout frameLayout = hudCounterBossBarBinding.fillClip;
        ViewGroup.LayoutParams layoutParams = hudCounterBossBarBinding.fillClip.getLayoutParams();
        layoutParams.width = MathKt.roundToInt(dimen(R.dimen._63sdp) * coerceIn);
        frameLayout.setLayoutParams(layoutParams);
        return coerceIn;
    }

    private final void applyTimerColors(VerticalGradientTextView verticalGradientTextView, CharSequence charSequence) {
        Integer parseSeconds = parseSeconds(charSequence);
        boolean z = false;
        if (parseSeconds != null && parseSeconds.intValue() <= 10) {
            z = true;
        }
        if (Intrinsics.areEqual(verticalGradientTextView.getTag(), Boolean.valueOf(z))) {
            return;
        }
        verticalGradientTextView.setTag(Boolean.valueOf(z));
        if (z) {
            verticalGradientTextView.setGradientColors(color(R.color.hud_event_counter_timer_critical_top), color(R.color.hud_event_counter_timer_critical_bottom));
        } else {
            verticalGradientTextView.setGradientColors(color(R.color.hud_event_counter_timer_top), color(R.color.hud_event_counter_timer_bottom));
        }
        if (verticalGradientTextView != this.binding.luminaCounter.tvTimer) {
            verticalGradientTextView.setShadowLayer(verticalGradientTextView.getShadowRadius(), verticalGradientTextView.getShadowDx(), verticalGradientTextView.getShadowDy(), color(z ? R.color.hud_event_counter_timer_critical_glow : R.color.hud_event_counter_timer_glow));
        }
    }

    private final void startReportTimer(int i) {
        this.handler.removeCallbacks(this.reportTick);
        this.reportSecondsLeft = RangesKt.coerceAtLeast(i, 0);
        renderReportTimer();
        if (this.reportSecondsLeft > 0) {
            this.handler.postDelayed(this.reportTick, 1000L);
        }
    }

    public final void renderReportTimer() {
        TextView textView = this.binding.krampCounter.tvReportTimer;
        Intrinsics.checkNotNull(textView);
        textView.setVisibility(this.reportSecondsLeft > 0 ? 0 : 8);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format(Locale.ROOT, "%d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(this.reportSecondsLeft / 60), Integer.valueOf(this.reportSecondsLeft % 60)}, 2));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        textView.setText(format);
    }

    private final Pair<Integer, Integer> parseFraction(String str) {
        Integer intOrNull;
        MatchResult find$default = Regex.find$default(FRACTION_REGEX, str, 0, 2, null);
        if (find$default != null && (intOrNull = StringsKt.toIntOrNull(find$default.getGroupValues().get(1))) != null) {
            int intValue = intOrNull.intValue();
            Integer intOrNull2 = StringsKt.toIntOrNull(find$default.getGroupValues().get(2));
            if (intOrNull2 != null) {
                return TuplesKt.to(Integer.valueOf(intValue), Integer.valueOf(intOrNull2.intValue()));
            }
        }
        return null;
    }

    private final Integer parseSeconds(CharSequence charSequence) {
        String obj;
        String obj2;
        List split$default;
        Integer intOrNull;
        if (charSequence == null || (obj = charSequence.toString()) == null || (obj2 = StringsKt.trim((CharSequence) obj).toString()) == null || (split$default = StringsKt.split$default((CharSequence) obj2, new char[]{AbstractJsonLexerKt.COLON}, false, 0, 6, (Object) null)) == null || split$default.size() != 2 || (intOrNull = StringsKt.toIntOrNull((String) split$default.get(0))) == null) {
            return null;
        }
        int intValue = intOrNull.intValue();
        Integer intOrNull2 = StringsKt.toIntOrNull((String) split$default.get(1));
        if (intOrNull2 != null) {
            return Integer.valueOf((intValue * 60) + intOrNull2.intValue());
        }
        return null;
    }

    private final int color(int i) {
        return ContextCompat.getColor(this.context, i);
    }

    private final float dimen(int i) {
        return this.context.getResources().getDimension(i);
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lru/mrlargha/commonui/elements/hud/presentation/hud_screens/counter/HudEventCountersBinder$Companion;", "", "<init>", "()V", "CRITICAL_SECONDS", "", "MILLIS_PER_SECOND", "", "VICTOR_SHIELD_THRESHOLD", "", "VICTOR_LAST_THRESHOLD", "FRACTION_REGEX", "Lkotlin/text/Regex;", "getFRACTION_REGEX", "()Lkotlin/text/Regex;", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Regex getFRACTION_REGEX() {
            return HudEventCountersBinder.FRACTION_REGEX;
        }
    }
}

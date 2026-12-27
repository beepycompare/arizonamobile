package ru.mrlargha.commonui.elements.settingsMenu;

import android.app.Activity;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.davemorrissey.labs.subscaleview.BuildConfig;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.miami.game.core.settings.ChatFontSizePreferencesKt;
import com.miami.game.core.settings.NativeGraphicsCapabilities;
import com.miami.game.core.settings.SettingsMenuDefaults;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.json.JSONArray;
import org.json.JSONObject;
import ru.mrlargha.commonui.R;
import ru.mrlargha.commonui.core.SAMPUIElement;
import ru.mrlargha.commonui.core.UIElementAbstractSpawner;
import ru.mrlargha.commonui.core.UIElementID;
import ru.mrlargha.commonui.databinding.SettingsLayoutBinding;
import ru.mrlargha.commonui.databinding.SettingsPerformanceWarningBinding;
import ru.mrlargha.commonui.elements.keyboard.inGameKeyboard.KeyboardKeeper;
import ru.mrlargha.commonui.elements.settingsMenu.model.SettingItemModel;
import ru.mrlargha.commonui.elements.settingsMenu.model.SettingType;
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 A2\u00020\u0001:\u0002ABB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0015H\u0016J \u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0018\u0010!\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020 H\u0002J\b\u0010\"\u001a\u00020\u001aH\u0002J\b\u0010#\u001a\u00020\u001aH\u0002J&\u0010$\u001a\u00020\u001a2\b\b\u0002\u0010%\u001a\u00020&2\b\b\u0002\u0010'\u001a\u00020\u00052\b\b\u0002\u0010(\u001a\u00020\u0015H\u0002J\b\u0010)\u001a\u00020\u001aH\u0002J\b\u0010*\u001a\u00020&H\u0002J\b\u0010+\u001a\u00020\u001aH\u0002J\b\u0010,\u001a\u00020\u001aH\u0002J\u0016\u0010-\u001a\u00020\u001a2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020 0\u0013H\u0002J\u0016\u0010/\u001a\u00020\u001a2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020 0\u0013H\u0002J\u0016\u00100\u001a\u00020\u001a2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020 0\u0013H\u0002J\u0016\u00101\u001a\u00020\u001a2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020 0\u0013H\u0002J(\u00102\u001a\u00020\u001a2\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u0002082\u0006\u0010\u001d\u001a\u00020\u0005H\u0002J\b\u00109\u001a\u00020\u001aH\u0002J\b\u0010:\u001a\u00020\u001aH\u0002J\u0016\u0010;\u001a\b\u0012\u0004\u0012\u00020 0\u00132\u0006\u0010\u001d\u001a\u00020\u0005H\u0002J\u0010\u0010<\u001a\u00020\u001a2\u0006\u0010=\u001a\u00020\u0005H\u0002J\u0018\u0010>\u001a\u00020\u001a2\u0006\u0010?\u001a\u00020&2\u0006\u0010@\u001a\u00020\u0005H\u0016R\u0016\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006C"}, d2 = {"Lru/mrlargha/commonui/elements/settingsMenu/SettingsMenuScreen;", "Lru/mrlargha/commonui/core/SAMPUIElement;", "targetActivity", "Landroid/app/Activity;", "backendID", "", "<init>", "(Landroid/app/Activity;I)V", "settingsLayout", "Landroid/view/View;", "kotlin.jvm.PlatformType", "settingsBinding", "Lru/mrlargha/commonui/databinding/SettingsLayoutBinding;", "settingsAdapter", "Lru/mrlargha/commonui/elements/settingsMenu/SettingsAdapter;", "performanceWarningPosition", "sharedPref", "Landroid/content/SharedPreferences;", "anisotropyLevels", "", "anisotropyChanged", "", "currPage", "isMenuMap", "isShowControllerSetting", "setVisibility", "", "visible", "onSettingUpdated", "page", "position", CommonUrlParts.MODEL, "Lru/mrlargha/commonui/elements/settingsMenu/model/SettingItemModel;", "confirmIfHeavy", "restoreSettings", "showSettings", "showMap", "title", "", "icon", "controller_show", "resetSettings", "settingsJson", "initNavigationMenu", "saveSettings", "saveMainPageInfo", "value", "saveControlPageInfo", "saveSoundPageInfo", "saveGraphicsPageInfo", "setupNavigationLogic", "rootNavItem", "Landroidx/constraintlayout/widget/ConstraintLayout;", "rootNavText", "Landroid/widget/TextView;", "rootNavIcon", "Landroid/widget/ImageView;", "setupThemeForNavigationMenu", "initSettingMenu", "displayedSettings", "onClickLink", TtmlNode.ATTR_ID, "onBackendMessageHandled", "data", "subId", "Companion", "Spawner", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class SettingsMenuScreen extends SAMPUIElement {
    public static final int GRAPHICS_AA = 12;
    public static final int GRAPHICS_AMBIENT_OCCLUSION = 14;
    public static final int GRAPHICS_ANISOTROPY = 4;
    public static final int GRAPHICS_EFFECTS = 0;
    public static final int GRAPHICS_FAR_CLIP = 6;
    public static final int GRAPHICS_FSR1 = 9;
    private static final int GRAPHICS_GRASS_DISTANCE = 16;
    private static final int GRAPHICS_SCALE = 11;
    public static final int GRAPHICS_SHADOWS = 1;
    private static final int GRAPHICS_SHARPNESS = 10;
    public static final int GRAPHICS_SURFACE_DETAIL = 15;
    public static final int GRAPHICS_VEHICLES = 2;
    public static final int GRAPHICS_WATER = 5;
    private static final int SOUND_VOICE_CHANNELS = 7;
    private boolean anisotropyChanged;
    private List<Integer> anisotropyLevels;
    private int currPage;
    private boolean isMenuMap;
    private boolean isShowControllerSetting;
    private int performanceWarningPosition;
    private SettingsAdapter settingsAdapter;
    private final SettingsLayoutBinding settingsBinding;
    private final View settingsLayout;
    private final SharedPreferences sharedPref;
    public static final Companion Companion = new Companion(null);
    private static final Map<Integer, List<SettingItemModel>> pagesSettingsMap = new LinkedHashMap();
    private static volatile List<Pair<String, Integer>> voiceChannels = CollectionsKt.emptyList();
    private static final int[] touchCameraSmoothingModes = {1, 2, 0};

    @JvmStatic
    public static final void setVoiceChannels(String str) {
        Companion.setVoiceChannels(str);
    }

    public SettingsMenuScreen(Activity targetActivity, int i) {
        super(targetActivity, i);
        Intrinsics.checkNotNullParameter(targetActivity, "targetActivity");
        View settingsLayout = targetActivity.getLayoutInflater().inflate(R.layout.settings_layout, (ViewGroup) null);
        this.settingsLayout = settingsLayout;
        SettingsLayoutBinding bind = SettingsLayoutBinding.bind(settingsLayout);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.settingsBinding = bind;
        this.settingsAdapter = new SettingsAdapter(new SettingsMenuScreen$settingsAdapter$1(this), new Function3() {
            @Override
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return SettingsMenuScreen.settingsAdapter$lambda$0(SettingsMenuScreen.this, ((Integer) obj).intValue(), ((Integer) obj2).intValue(), (SettingItemModel) obj3);
            }
        }, new SettingsMenuScreen$settingsAdapter$3(this));
        Activity activity = targetActivity;
        this.sharedPref = SettingsMenuDefaults.prefs(activity);
        this.anisotropyLevels = CollectionsKt.listOf(1);
        this.currPage = R.id.main_page_button;
        this.isMenuMap = true;
        Intrinsics.checkNotNullExpressionValue(settingsLayout, "settingsLayout");
        SAMPUIElement.addViewToConstraintLayout$default(this, settingsLayout, -1, -1, false, 8, null);
        bind.backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                SettingsMenuScreen.lambda$0$0(SettingsMenuScreen.this, view);
            }
        });
        bind.resetSettingsButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                SettingsMenuScreen.this.resetSettings();
            }
        });
        bind.shareLogsButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                SettingsMenuScreen.this.getNotifier().shareRecentLogs();
            }
        });
        TextView textView = bind.performanceMarkLegend;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(ContextCompat.getColor(activity, R.color.red));
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) "*");
        spannableStringBuilder.setSpan(foregroundColorSpan, length, spannableStringBuilder.length(), 17);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) targetActivity.getString(R.string.settings_performance_mark_legend));
        textView.setText(new SpannedString(spannableStringBuilder));
        final SettingsPerformanceWarningBinding settingsPerformanceWarningBinding = bind.performanceWarning;
        settingsPerformanceWarningBinding.performanceWarningApplyButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                SettingsMenuScreen.lambda$2$0(SettingsPerformanceWarningBinding.this, view);
            }
        });
        settingsPerformanceWarningBinding.performanceWarningResetButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                SettingsMenuScreen.lambda$2$1(SettingsPerformanceWarningBinding.this, this, view);
            }
        });
        restoreSettings();
        initNavigationMenu();
        initSettingMenu();
        showMap$default(this, null, 0, false, 7, null);
    }

    static final Unit settingsAdapter$lambda$0(SettingsMenuScreen settingsMenuScreen, int i, int i2, SettingItemModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (i == R.id.graphic_page_button) {
            settingsMenuScreen.confirmIfHeavy(i2, model);
        }
        return Unit.INSTANCE;
    }

    @Override
    public void setVisibility(boolean z) {
        SettingsMenuScreen settingsMenuScreen;
        if (z) {
            settingsMenuScreen = this;
            showMap$default(settingsMenuScreen, null, 0, false, 7, null);
        } else {
            settingsMenuScreen = this;
            settingsMenuScreen.settingsAdapter.clear();
        }
        super.setVisibility(z);
    }

    public final void onSettingUpdated(int i, int i2, SettingItemModel settingItemModel) {
        List<SettingItemModel> list = pagesSettingsMap.get(Integer.valueOf(i));
        if (list == null) {
            return;
        }
        list.get(i2).setType(settingItemModel.getType());
        if (i != R.id.graphic_page_button) {
            return;
        }
        if (i2 == 4) {
            this.anisotropyChanged = true;
        }
        if (i2 == 9) {
            this.settingsBinding.settingsRc.post(new Runnable() {
                @Override
                public final void run() {
                    SettingsMenuScreen.onSettingUpdated$lambda$0(SettingsMenuScreen.this);
                }
            });
        }
        if (settingItemModel.getType() instanceof SettingType.SettingSlider) {
            return;
        }
        confirmIfHeavy(i2, settingItemModel);
    }

    static final void onSettingUpdated$lambda$0(SettingsMenuScreen settingsMenuScreen) {
        if (settingsMenuScreen.currPage == R.id.graphic_page_button) {
            SettingsAdapter settingsAdapter = settingsMenuScreen.settingsAdapter;
            int i = settingsMenuScreen.currPage;
            settingsAdapter.setSettings(i, settingsMenuScreen.displayedSettings(i));
        }
    }

    private final void confirmIfHeavy(int i, SettingItemModel settingItemModel) {
        if (GraphicsPerformanceWarning.INSTANCE.isHeavy(i, settingItemModel.getType(), this.anisotropyLevels)) {
            this.performanceWarningPosition = i;
            SettingsPerformanceWarningBinding settingsPerformanceWarningBinding = this.settingsBinding.performanceWarning;
            settingsPerformanceWarningBinding.performanceWarningMessage.setText(getTargetActivity().getString(R.string.settings_performance_warning_message, new Object[]{settingItemModel.getName(), GraphicsPerformanceWarning.INSTANCE.valueLabel(settingItemModel.getType())}));
            FrameLayout root = settingsPerformanceWarningBinding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            root.setVisibility(0);
        }
    }

    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010%\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001eJ\u0014\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0019H\u0007b\u0002\b\"J#\u0010#\u001a\u00020\u00052\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00152\u0006\u0010%\u001a\u00020\u0005H\u0000¢\u0006\u0002\b&J\u001e\u0010'\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\u001e2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u0015H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R \u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0017\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00050\u00180\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lru/mrlargha/commonui/elements/settingsMenu/SettingsMenuScreen$Companion;", "", "<init>", "()V", "GRAPHICS_EFFECTS", "", "GRAPHICS_SHADOWS", "GRAPHICS_VEHICLES", "GRAPHICS_ANISOTROPY", "GRAPHICS_WATER", "GRAPHICS_FAR_CLIP", "GRAPHICS_FSR1", "GRAPHICS_SHARPNESS", "GRAPHICS_SCALE", "GRAPHICS_AA", "GRAPHICS_AMBIENT_OCCLUSION", "GRAPHICS_SURFACE_DETAIL", "GRAPHICS_GRASS_DISTANCE", "SOUND_VOICE_CHANNELS", "pagesSettingsMap", "", "", "Lru/mrlargha/commonui/elements/settingsMenu/model/SettingItemModel;", "voiceChannels", "Lkotlin/Pair;", "", "touchCameraSmoothingModes", "", "getSettingsJson", "targetActivity", "Landroid/app/Activity;", "setVoiceChannels", "", "json", "Lkotlin/jvm/JvmStatic;", "anisotropyIndex", "levels", FirebaseAnalytics.Param.LEVEL, "anisotropyIndex$CommonUI", "restoreSavedSettings", "anisotropyLevels", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String getSettingsJson(Activity targetActivity) {
            Intrinsics.checkNotNullParameter(targetActivity, "targetActivity");
            return SettingsMenuDefaults.toJson(targetActivity);
        }

        @JvmStatic
        public final void setVoiceChannels(String json) {
            Intrinsics.checkNotNullParameter(json, "json");
            JSONArray jSONArray = new JSONArray(json);
            int length = jSONArray.length();
            ArrayList arrayList = new ArrayList(length);
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                arrayList.add(TuplesKt.to(jSONObject.getString("name"), Integer.valueOf(jSONObject.getInt("volume"))));
            }
            SettingsMenuScreen.voiceChannels = arrayList;
        }

        public final int anisotropyIndex$CommonUI(List<Integer> levels, int i) {
            Intrinsics.checkNotNullParameter(levels, "levels");
            return levels.indexOf(Integer.valueOf(SettingsMenuDefaults.INSTANCE.effectiveVideoAnisotropy(i, ((Number) CollectionsKt.last((List<? extends Object>) levels)).intValue())));
        }

        public final void restoreSavedSettings(Activity activity, List<Integer> list) {
            String str;
            Activity activity2 = activity;
            SharedPreferences prefs = SettingsMenuDefaults.prefs(activity2);
            float maxVideoFps = SettingsMenuDefaults.maxVideoFps(activity2);
            SettingsMenuScreen.pagesSettingsMap.clear();
            Map map = SettingsMenuScreen.pagesSettingsMap;
            Pair[] pairArr = new Pair[4];
            Integer valueOf = Integer.valueOf(R.id.main_page_button);
            String string = activity.getString(R.string.settings_camera);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String[] strArr = {activity.getString(R.string.settings_camera_far), activity.getString(R.string.settings_camera_medium), activity.getString(R.string.settings_camera_close), activity.getString(R.string.settings_camera_first_person)};
            String string2 = activity.getString(R.string.settings_show_binds_on_screen);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            pairArr[0] = TuplesKt.to(valueOf, CollectionsKt.listOf((Object[]) new SettingItemModel[]{new SettingItemModel("Размер шрифта в чате", new SettingType.SettingSelector(CollectionsKt.listOf((Object[]) new String[]{"0.5", BuildConfig.VERSION_NAME, "1.5", "2.0"}), ChatFontSizePreferencesKt.getChatFontSizeIndex$default(prefs, SettingsMenuDefaults.KEY_CHAT_FONT_SIZE, 1, false, 4, null)), false, false, false, 28, null), new SettingItemModel("Строк чата", new SettingType.SettingSelector(CollectionsKt.listOf((Object[]) new String[]{"5", "8", "10", "12"}), prefs.getInt(SettingsMenuDefaults.KEY_CHAT_COUNTS, 2)), false, false, false, 28, null), new SettingItemModel("Режим", new SettingType.SettingTextSwitcher(CollectionsKt.listOf((Object[]) new String[]{"Обычный", "Стример"}), prefs.getInt(SettingsMenuDefaults.KEY_GAME_MODE, 0)), false, false, false, 28, null), new SettingItemModel("Клавиатура", new SettingType.SettingTextSwitcher(CollectionsKt.listOf((Object[]) new String[]{"Системная", "Игровая"}), prefs.getInt(SettingsMenuDefaults.KEY_KEYBOARD_TYPE, 0)), false, false, false, 28, null), new SettingItemModel(string, new SettingType.SettingTextSwitcher(CollectionsKt.listOf((Object[]) strArr), prefs.getInt(SettingsMenuDefaults.KEY_CAMERA_VIEW, 2)), false, false, false, 28, null), new SettingItemModel("Полный экран", new SettingType.SettingSwitcher(prefs.getBoolean(SettingsMenuDefaults.KEY_FULL_SCREEN, true)), false, false, false, 28, null), new SettingItemModel("Отображать FPS", new SettingType.SettingSwitcher(prefs.getBoolean(SettingsMenuDefaults.KEY_SHOW_FPS, false)), false, false, false, 28, null), new SettingItemModel("Время в чате", new SettingType.SettingSwitcher(prefs.getBoolean(SettingsMenuDefaults.KEY_TIME_IN_CHAT, false)), false, false, false, 28, null), new SettingItemModel(string2, new SettingType.SettingSwitcher(prefs.getBoolean(SettingsMenuDefaults.KEY_SHOW_BINDS_ON_SCREEN, false)), false, false, false, 28, null)}));
            Integer valueOf2 = Integer.valueOf(R.id.control_page_button);
            String string3 = activity.getString(R.string.settings_camera_sensitivity);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            String string4 = activity.getString(R.string.settings_aim_sensitivity);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            String string5 = activity.getString(R.string.settings_touch_camera_smoothing);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            String[] strArr2 = {activity.getString(R.string.settings_touch_camera_smoothing_always), activity.getString(R.string.settings_touch_camera_smoothing_outside_aim), activity.getString(R.string.settings_touch_camera_smoothing_never)};
            String string6 = activity.getString(R.string.settings_gyro_aim);
            Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
            pairArr[1] = TuplesKt.to(valueOf2, CollectionsKt.listOf((Object[]) new SettingItemModel[]{new SettingItemModel("Способ управления авто ", new SettingType.SettingTextSwitcher(CollectionsKt.listOf((Object[]) new String[]{"Джойстик", "Кнопки"}), prefs.getInt(SettingsMenuDefaults.KEY_STEERING, 0)), false, false, false, 28, null), new SettingItemModel("Вид назад", new SettingType.SettingSwitcher(prefs.getBoolean(SettingsMenuDefaults.KEY_BACK_VIEW, true)), false, false, false, 28, null), new SettingItemModel(string3, new SettingType.SettingSlider(SettingsMenuDefaults.INSTANCE.normalizeCameraSensitivity(prefs.getInt(SettingsMenuDefaults.KEY_CAMERA_SENSITIVITY, 100)), 25.0f, 200.0f, 0, 8, null), false, false, false, 28, null), new SettingItemModel(string4, new SettingType.SettingSlider(SettingsMenuDefaults.INSTANCE.normalizeCameraSensitivity(prefs.getInt(SettingsMenuDefaults.KEY_AIM_SENSITIVITY, 100)), 25.0f, 200.0f, 0, 8, null), false, false, false, 28, null), new SettingItemModel(string5, new SettingType.SettingTextSwitcher(CollectionsKt.listOf((Object[]) strArr2), ArraysKt.indexOf(SettingsMenuScreen.touchCameraSmoothingModes, SettingsMenuDefaults.INSTANCE.touchCameraSmoothing(prefs))), false, false, false, 28, null), new SettingItemModel(string6, new SettingType.SettingTextSwitcher(CollectionsKt.listOf((Object[]) new String[]{activity.getString(R.string.settings_gyro_aim_hold), activity.getString(R.string.settings_gyro_aim_always), activity.getString(R.string.settings_gyro_aim_off)}), SettingsMenuDefaults.INSTANCE.normalizeGyroAimMode(prefs.getInt(SettingsMenuDefaults.KEY_GYRO_AIM_MODE, 0))), false, false, false, 28, null), new SettingItemModel("Редактировать управление \"Пешком\"", new SettingType.SettingLink(4), false, false, false, 28, null), new SettingItemModel("Редактировать управление \"В машине\"", new SettingType.SettingLink(5), false, false, false, 28, null)}));
            Integer valueOf3 = Integer.valueOf(R.id.sound_page_button);
            List listOf = CollectionsKt.listOf((Object[]) new SettingItemModel[]{new SettingItemModel("Громкость окружающей среды", new SettingType.SettingSlider(prefs.getInt(SettingsMenuDefaults.KEY_VOLUME_SURROUNDING, 100), 0.0f, 0.0f, 0, 14, null), false, false, false, 28, null), new SettingItemModel("Громкость голосового чата", new SettingType.SettingSlider(prefs.getInt(SettingsMenuDefaults.KEY_VOICE_CHAT_VOLUME, 100), 0.0f, 0.0f, 0, 14, null), false, false, false, 28, null), new SettingItemModel("Громкость микрофона", new SettingType.SettingSlider(prefs.getInt(SettingsMenuDefaults.KEY_MIC_VOLUME, 100), 0.0f, 0.0f, 0, 14, null), false, false, false, 28, null), new SettingItemModel("Громкость музыки транспорта", new SettingType.SettingSlider(prefs.getInt(SettingsMenuDefaults.KEY_VEHICLE_MUSIC_VOLUME, 100), 0.0f, 0.0f, 0, 14, null), false, false, false, 28, null), new SettingItemModel("Громкость бумбоксов", new SettingType.SettingSlider(prefs.getInt(SettingsMenuDefaults.KEY_BOOM_BOX_MUSIC_SOUND, 100), 0.0f, 0.0f, 0, 14, null), false, false, false, 28, null), new SettingItemModel("Микрофон", new SettingType.SettingSwitcher(prefs.getBoolean(SettingsMenuDefaults.KEY_MIC_ENABLED, true)), false, false, false, 28, null), new SettingItemModel("Звуки окружения", new SettingType.SettingSwitcher(prefs.getBoolean(SettingsMenuDefaults.KEY_AMBIENT_SOUNDS, true)), false, false, false, 28, null)});
            List<Pair> list2 = SettingsMenuScreen.voiceChannels;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            for (Pair pair : list2) {
                arrayList.add(new SettingItemModel((String) pair.component1(), new SettingType.SettingSlider(((Number) pair.component2()).intValue(), 0.0f, 0.0f, 0, 14, null), false, false, false, 28, null));
            }
            pairArr[2] = TuplesKt.to(valueOf3, CollectionsKt.plus((Collection) listOf, (Iterable) arrayList));
            Integer valueOf4 = Integer.valueOf(R.id.graphic_page_button);
            SettingItemModel[] settingItemModelArr = new SettingItemModel[17];
            settingItemModelArr[0] = new SettingItemModel("Качество эффектов", new SettingType.SettingTextSwitcher(CollectionsKt.listOf((Object[]) new String[]{"Низкое", "Среднее", "Высокое", "Ультра"}), prefs.getInt(SettingsMenuDefaults.KEY_VIDEO_EFFECTS, 1)), false, false, false, 28, null);
            settingItemModelArr[1] = new SettingItemModel("Качество теней", new SettingType.SettingTextSwitcher(CollectionsKt.listOf((Object[]) new String[]{"Отключено", "Низкое", "Среднее", "Высокое", "Ультра"}), SettingsMenuDefaults.INSTANCE.shadowQuality(prefs)), false, false, false, 28, null);
            settingItemModelArr[2] = new SettingItemModel("Качество транспорта", new SettingType.SettingTextSwitcher(CollectionsKt.listOf((Object[]) new String[]{"Очень низкое", "Низкое", "Среднее", "Высокое"}), prefs.getInt(SettingsMenuDefaults.KEY_VIDEO_VEHICLES, 2)), false, false, false, 28, null);
            settingItemModelArr[3] = new SettingItemModel("VSync", new SettingType.SettingSwitcher(prefs.getBoolean(SettingsMenuDefaults.KEY_VIDEO_VSYNC, false)), false, false, false, 28, null);
            String string7 = activity.getString(R.string.settings_anisotropy);
            Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
            List<Integer> list3 = list;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            for (Number number : list3) {
                int intValue = number.intValue();
                if (intValue == 1) {
                    str = activity.getString(R.string.settings_anisotropy_disabled);
                } else {
                    str = intValue + "x";
                }
                arrayList2.add(str);
            }
            settingItemModelArr[4] = new SettingItemModel(string7, new SettingType.SettingTextSwitcher(arrayList2, anisotropyIndex$CommonUI(list, prefs.getInt(SettingsMenuDefaults.KEY_VIDEO_ANISOTROPY, 2))), false, false, false, 28, null);
            String string8 = activity.getString(R.string.settings_water_quality);
            Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
            settingItemModelArr[5] = new SettingItemModel(string8, new SettingType.SettingTextSwitcher(CollectionsKt.listOf((Object[]) new String[]{activity.getString(R.string.settings_water_quality_low), activity.getString(R.string.settings_water_quality_medium), activity.getString(R.string.settings_water_quality_high), activity.getString(R.string.settings_water_quality_ultra)}), RangesKt.coerceIn(prefs.getInt(SettingsMenuDefaults.KEY_VIDEO_WATER_QUALITY, 0), 0, 3)), false, false, false, 28, null);
            settingItemModelArr[6] = new SettingItemModel("Дальность прорисовки", new SettingType.SettingSlider(prefs.getInt(SettingsMenuDefaults.KEY_VIDEO_FAR_CLIP, 40), 25.0f, 0.0f, 0, 12, null), false, false, false, 28, null);
            settingItemModelArr[7] = new SettingItemModel("Яркость", new SettingType.SettingSlider(RangesKt.coerceIn(prefs.getInt(SettingsMenuDefaults.KEY_VIDEO_BRIGHTNESS, 60), 25, 100), 25.0f, 0.0f, 0, 12, null), false, false, false, 28, null);
            settingItemModelArr[8] = new SettingItemModel("Максимальный ФПС", new SettingType.SettingSlider(prefs.getInt(SettingsMenuDefaults.KEY_VIDEO_MAX_FPS, 60), 20.0f, maxVideoFps, 0, 8, null), false, false, false, 28, null);
            String string9 = activity.getString(R.string.settings_fsr1);
            Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
            settingItemModelArr[9] = new SettingItemModel(string9, new SettingType.SettingTextSwitcher(CollectionsKt.listOf((Object[]) new String[]{activity.getString(R.string.settings_fsr1_disabled), activity.getString(R.string.settings_fsr1_ultra_quality), activity.getString(R.string.settings_fsr1_quality), activity.getString(R.string.settings_fsr1_balanced), activity.getString(R.string.settings_fsr1_performance), activity.getString(R.string.settings_fsr1_ultra_performance)}), SettingsMenuDefaults.INSTANCE.normalizeVideoFsr1(prefs.getInt(SettingsMenuDefaults.KEY_VIDEO_FSR1, 0))), false, false, true, 12, null);
            String string10 = activity.getString(R.string.settings_fsr1_sharpness);
            Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
            settingItemModelArr[10] = new SettingItemModel(string10, new SettingType.SettingSlider(SettingsMenuDefaults.INSTANCE.normalizeVideoFsr1Sharpness(prefs.getInt(SettingsMenuDefaults.KEY_VIDEO_FSR1_SHARPNESS, 50)), 0.0f, 0.0f, 0, 14, null), false, false, false, 28, null);
            String string11 = activity.getString(R.string.settings_scene_scale);
            Intrinsics.checkNotNullExpressionValue(string11, "getString(...)");
            settingItemModelArr[11] = new SettingItemModel(string11, new SettingType.SettingSlider(prefs.getInt(SettingsMenuDefaults.KEY_VIDEO_RENDER_SCALE, 85), 25.0f, 100.0f, 0, 8, null), false, false, false, 28, null);
            String string12 = activity.getString(R.string.settings_msaa);
            Intrinsics.checkNotNullExpressionValue(string12, "getString(...)");
            settingItemModelArr[12] = new SettingItemModel(string12, new SettingType.SettingTextSwitcher(CollectionsKt.listOf((Object[]) new String[]{activity.getString(R.string.settings_msaa_disabled), activity.getString(R.string.settings_fxaa), activity.getString(R.string.settings_msaa_2x), activity.getString(R.string.settings_msaa_4x), activity.getString(R.string.settings_msaa_8x)}), SettingsMenuDefaults.INSTANCE.antiAliasingMode(prefs.getBoolean(SettingsMenuDefaults.KEY_VIDEO_FXAA, false), prefs.getInt(SettingsMenuDefaults.KEY_VIDEO_MSAA, 1))), false, false, true, 12, null);
            settingItemModelArr[13] = new SettingItemModel("Режим производительности", new SettingType.SettingTextSwitcher(CollectionsKt.listOf((Object[]) new String[]{"Auto", "Perf", "Pinned"}), prefs.getInt(SettingsMenuDefaults.KEY_CPU_MODE, 0)), false, false, false, 28, null);
            String string13 = activity.getString(R.string.settings_ambient_occlusion);
            Intrinsics.checkNotNullExpressionValue(string13, "getString(...)");
            settingItemModelArr[14] = new SettingItemModel(string13, new SettingType.SettingTextSwitcher(CollectionsKt.listOf((Object[]) new String[]{activity.getString(R.string.settings_ambient_occlusion_disabled), activity.getString(R.string.settings_ambient_occlusion_low), activity.getString(R.string.settings_ambient_occlusion_medium)}), SettingsMenuDefaults.INSTANCE.ambientOcclusionQuality(prefs)), false, false, true, 12, null);
            String string14 = activity.getString(R.string.settings_surface_detail);
            Intrinsics.checkNotNullExpressionValue(string14, "getString(...)");
            settingItemModelArr[15] = new SettingItemModel(string14, new SettingType.SettingTextSwitcher(CollectionsKt.listOf((Object[]) new String[]{activity.getString(R.string.settings_surface_detail_disabled), activity.getString(R.string.settings_surface_detail_low), activity.getString(R.string.settings_surface_detail_medium), activity.getString(R.string.settings_surface_detail_high), activity.getString(R.string.settings_surface_detail_ultra)}), SettingsMenuDefaults.INSTANCE.surfaceDetailQuality(prefs)), false, false, false, 28, null);
            String string15 = activity.getString(R.string.settings_grass_distance);
            Intrinsics.checkNotNullExpressionValue(string15, "getString(...)");
            settingItemModelArr[16] = new SettingItemModel(string15, new SettingType.SettingSlider(RangesKt.coerceIn(prefs.getInt(SettingsMenuDefaults.KEY_VIDEO_GRASS_DISTANCE, 0), 0, 100), 0.0f, 0.0f, 0, 14, null), false, false, false, 28, null);
            pairArr[3] = TuplesKt.to(valueOf4, CollectionsKt.listOf((Object[]) settingItemModelArr));
            map.putAll(MapsKt.mutableMapOf(pairArr));
        }
    }

    private final void restoreSettings() {
        this.anisotropyLevels = SettingsMenuDefaults.INSTANCE.supportedVideoAnisotropyLevels(NativeGraphicsCapabilities.INSTANCE.maxTextureAnisotropy());
        this.anisotropyChanged = false;
        Companion.restoreSavedSettings(getTargetActivity(), this.anisotropyLevels);
    }

    static final void lambda$0$0(SettingsMenuScreen settingsMenuScreen, View view) {
        if (settingsMenuScreen.isMenuMap) {
            if (settingsMenuScreen.isShowControllerSetting) {
                settingsMenuScreen.showSettings();
                SAMPUIElement.notifyClick$default(settingsMenuScreen, 0, 6, null, 4, null);
                return;
            }
            settingsMenuScreen.setVisibility(false);
            SAMPUIElement.notifyClick$default(settingsMenuScreen, 0, 2, null, 4, null);
            return;
        }
        showMap$default(settingsMenuScreen, null, 0, false, 7, null);
    }

    static final void lambda$2$0(SettingsPerformanceWarningBinding settingsPerformanceWarningBinding, View view) {
        FrameLayout root = settingsPerformanceWarningBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        root.setVisibility(8);
    }

    static final void lambda$2$1(SettingsPerformanceWarningBinding settingsPerformanceWarningBinding, SettingsMenuScreen settingsMenuScreen, View view) {
        FrameLayout root = settingsPerformanceWarningBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        root.setVisibility(8);
        int i = settingsMenuScreen.performanceWarningPosition;
        SettingItemModel settingItemModel = (SettingItemModel) ((List) MapsKt.getValue(pagesSettingsMap, Integer.valueOf(R.id.graphic_page_button))).get(i);
        settingItemModel.setType(GraphicsPerformanceWarning.INSTANCE.defaultValue(i, settingItemModel.getType(), settingsMenuScreen.anisotropyLevels));
        SettingsAdapter settingsAdapter = settingsMenuScreen.settingsAdapter;
        int i2 = settingsMenuScreen.currPage;
        settingsAdapter.setSettings(i2, settingsMenuScreen.displayedSettings(i2));
    }

    private final void showSettings() {
        SettingsLayoutBinding settingsLayoutBinding = this.settingsBinding;
        settingsLayoutBinding.saveButton.setImageDrawable(ContextCompat.getDrawable(getTargetActivity(), R.drawable.setting_ic_done));
        settingsLayoutBinding.mainSettingsPage.setVisibility(0);
        LinearLayout shareLogsButton = settingsLayoutBinding.shareLogsButton;
        Intrinsics.checkNotNullExpressionValue(shareLogsButton, "shareLogsButton");
        shareLogsButton.setVisibility(0);
        settingsLayoutBinding.pageName.setText("Настройки игры");
        settingsLayoutBinding.settingsLayout.setBackgroundResource(R.drawable.bg_settings_main_page);
        this.isMenuMap = false;
        restoreSettings();
        setupThemeForNavigationMenu();
        if (this.isShowControllerSetting) {
            Toast.makeText(getTargetActivity(), "Виджеты управления обновлены!", 0).show();
            ConstraintLayout controlPageButton = settingsLayoutBinding.controlPageButton;
            Intrinsics.checkNotNullExpressionValue(controlPageButton, "controlPageButton");
            TextView controlPageButtonTxt = settingsLayoutBinding.controlPageButtonTxt;
            Intrinsics.checkNotNullExpressionValue(controlPageButtonTxt, "controlPageButtonTxt");
            ImageView controlPageButtonIc = settingsLayoutBinding.controlPageButtonIc;
            Intrinsics.checkNotNullExpressionValue(controlPageButtonIc, "controlPageButtonIc");
            setupNavigationLogic(controlPageButton, controlPageButtonTxt, controlPageButtonIc, R.id.control_page_button);
            this.isShowControllerSetting = false;
            return;
        }
        ConstraintLayout mainPageButton = settingsLayoutBinding.mainPageButton;
        Intrinsics.checkNotNullExpressionValue(mainPageButton, "mainPageButton");
        TextView mainPageButtonTxt = settingsLayoutBinding.mainPageButtonTxt;
        Intrinsics.checkNotNullExpressionValue(mainPageButtonTxt, "mainPageButtonTxt");
        ImageView mainPageButtonIc = settingsLayoutBinding.mainPageButtonIc;
        Intrinsics.checkNotNullExpressionValue(mainPageButtonIc, "mainPageButtonIc");
        setupNavigationLogic(mainPageButton, mainPageButtonTxt, mainPageButtonIc, R.id.main_page_button);
    }

    static void showMap$default(SettingsMenuScreen settingsMenuScreen, String str, int i, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = "Карта";
        }
        if ((i2 & 2) != 0) {
            i = R.drawable.settings_map_button;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        settingsMenuScreen.showMap(str, i, z);
    }

    private final void showMap(String str, int i, boolean z) {
        SettingsLayoutBinding settingsLayoutBinding = this.settingsBinding;
        settingsLayoutBinding.saveButton.setImageDrawable(ContextCompat.getDrawable(getTargetActivity(), i));
        settingsLayoutBinding.mainSettingsPage.setVisibility(8);
        LinearLayout shareLogsButton = settingsLayoutBinding.shareLogsButton;
        Intrinsics.checkNotNullExpressionValue(shareLogsButton, "shareLogsButton");
        shareLogsButton.setVisibility(8);
        TextView performanceMarkLegend = settingsLayoutBinding.performanceMarkLegend;
        Intrinsics.checkNotNullExpressionValue(performanceMarkLegend, "performanceMarkLegend");
        performanceMarkLegend.setVisibility(8);
        FrameLayout root = settingsLayoutBinding.performanceWarning.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        root.setVisibility(8);
        settingsLayoutBinding.pageName.setText(str);
        settingsLayoutBinding.settingsLayout.setBackgroundColor(0);
        this.isMenuMap = true;
        this.isShowControllerSetting = z;
    }

    public final void resetSettings() {
        SettingsMenuDefaults.reset(getTargetActivity());
        List<Pair<String, Integer>> list = voiceChannels;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(TuplesKt.to((String) ((Pair) it.next()).component1(), 100));
        }
        voiceChannels = arrayList;
        KeyboardKeeper.INSTANCE.syncFromSettings(getTargetActivity());
        restoreSettings();
        SettingsAdapter settingsAdapter = this.settingsAdapter;
        int i = this.currPage;
        settingsAdapter.setSettings(i, displayedSettings(i));
        Toast.makeText(getTargetActivity(), "Настройки сброшены!", 0).show();
        notifyClick(0, 8, settingsJson());
    }

    private final String settingsJson() {
        String settingsJson = Companion.getSettingsJson(getTargetActivity());
        List<SettingItemModel> list = pagesSettingsMap.get(Integer.valueOf(R.id.sound_page_button));
        if (list == null) {
            list = CollectionsKt.emptyList();
        }
        List drop = CollectionsKt.drop(list, 7);
        if (drop.isEmpty()) {
            return settingsJson;
        }
        List<SettingItemModel> list2 = drop;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list2, 10)), 16));
        for (SettingItemModel settingItemModel : list2) {
            String name = settingItemModel.getName();
            SettingType type = settingItemModel.getType();
            Intrinsics.checkNotNull(type, "null cannot be cast to non-null type ru.mrlargha.commonui.elements.settingsMenu.model.SettingType.SettingSlider");
            Pair pair = TuplesKt.to(name, Integer.valueOf(((SettingType.SettingSlider) type).getValue()));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        String jSONObject = new JSONObject(settingsJson).put("voiceChannels", new JSONObject(linkedHashMap)).toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject, "toString(...)");
        return jSONObject;
    }

    private final void initNavigationMenu() {
        final SettingsLayoutBinding settingsLayoutBinding = this.settingsBinding;
        settingsLayoutBinding.mainPageButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                SettingsMenuScreen.initNavigationMenu$lambda$0$0(SettingsMenuScreen.this, settingsLayoutBinding, view);
            }
        });
        settingsLayoutBinding.controlPageButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                SettingsMenuScreen.initNavigationMenu$lambda$0$1(SettingsMenuScreen.this, settingsLayoutBinding, view);
            }
        });
        settingsLayoutBinding.soundPageButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                SettingsMenuScreen.initNavigationMenu$lambda$0$2(SettingsMenuScreen.this, settingsLayoutBinding, view);
            }
        });
        settingsLayoutBinding.graphicPageButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                SettingsMenuScreen.initNavigationMenu$lambda$0$3(SettingsMenuScreen.this, settingsLayoutBinding, view);
            }
        });
        settingsLayoutBinding.exitPageButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                SettingsMenuScreen.initNavigationMenu$lambda$0$4(SettingsMenuScreen.this, view);
            }
        });
        settingsLayoutBinding.saveButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                SettingsMenuScreen.initNavigationMenu$lambda$0$5(SettingsMenuScreen.this, view);
            }
        });
    }

    public static final void initNavigationMenu$lambda$0$0(SettingsMenuScreen settingsMenuScreen, SettingsLayoutBinding settingsLayoutBinding, View view) {
        settingsMenuScreen.setupThemeForNavigationMenu();
        ConstraintLayout mainPageButton = settingsLayoutBinding.mainPageButton;
        Intrinsics.checkNotNullExpressionValue(mainPageButton, "mainPageButton");
        TextView mainPageButtonTxt = settingsLayoutBinding.mainPageButtonTxt;
        Intrinsics.checkNotNullExpressionValue(mainPageButtonTxt, "mainPageButtonTxt");
        ImageView mainPageButtonIc = settingsLayoutBinding.mainPageButtonIc;
        Intrinsics.checkNotNullExpressionValue(mainPageButtonIc, "mainPageButtonIc");
        settingsMenuScreen.setupNavigationLogic(mainPageButton, mainPageButtonTxt, mainPageButtonIc, R.id.main_page_button);
    }

    public static final void initNavigationMenu$lambda$0$1(SettingsMenuScreen settingsMenuScreen, SettingsLayoutBinding settingsLayoutBinding, View view) {
        settingsMenuScreen.setupThemeForNavigationMenu();
        ConstraintLayout controlPageButton = settingsLayoutBinding.controlPageButton;
        Intrinsics.checkNotNullExpressionValue(controlPageButton, "controlPageButton");
        TextView controlPageButtonTxt = settingsLayoutBinding.controlPageButtonTxt;
        Intrinsics.checkNotNullExpressionValue(controlPageButtonTxt, "controlPageButtonTxt");
        ImageView controlPageButtonIc = settingsLayoutBinding.controlPageButtonIc;
        Intrinsics.checkNotNullExpressionValue(controlPageButtonIc, "controlPageButtonIc");
        settingsMenuScreen.setupNavigationLogic(controlPageButton, controlPageButtonTxt, controlPageButtonIc, R.id.control_page_button);
    }

    public static final void initNavigationMenu$lambda$0$2(SettingsMenuScreen settingsMenuScreen, SettingsLayoutBinding settingsLayoutBinding, View view) {
        settingsMenuScreen.setupThemeForNavigationMenu();
        ConstraintLayout soundPageButton = settingsLayoutBinding.soundPageButton;
        Intrinsics.checkNotNullExpressionValue(soundPageButton, "soundPageButton");
        TextView soundPageButtonTxt = settingsLayoutBinding.soundPageButtonTxt;
        Intrinsics.checkNotNullExpressionValue(soundPageButtonTxt, "soundPageButtonTxt");
        ImageView soundPageButtonIc = settingsLayoutBinding.soundPageButtonIc;
        Intrinsics.checkNotNullExpressionValue(soundPageButtonIc, "soundPageButtonIc");
        settingsMenuScreen.setupNavigationLogic(soundPageButton, soundPageButtonTxt, soundPageButtonIc, R.id.sound_page_button);
    }

    public static final void initNavigationMenu$lambda$0$3(SettingsMenuScreen settingsMenuScreen, SettingsLayoutBinding settingsLayoutBinding, View view) {
        settingsMenuScreen.setupThemeForNavigationMenu();
        ConstraintLayout graphicPageButton = settingsLayoutBinding.graphicPageButton;
        Intrinsics.checkNotNullExpressionValue(graphicPageButton, "graphicPageButton");
        TextView graphicPageButtonTxt = settingsLayoutBinding.graphicPageButtonTxt;
        Intrinsics.checkNotNullExpressionValue(graphicPageButtonTxt, "graphicPageButtonTxt");
        ImageView graphicPageButtonIc = settingsLayoutBinding.graphicPageButtonIc;
        Intrinsics.checkNotNullExpressionValue(graphicPageButtonIc, "graphicPageButtonIc");
        settingsMenuScreen.setupNavigationLogic(graphicPageButton, graphicPageButtonTxt, graphicPageButtonIc, R.id.graphic_page_button);
    }

    public static final void initNavigationMenu$lambda$0$4(SettingsMenuScreen settingsMenuScreen, View view) {
        SAMPUIElement.notifyClick$default(settingsMenuScreen, 0, 3, null, 4, null);
    }

    public static final void initNavigationMenu$lambda$0$5(SettingsMenuScreen settingsMenuScreen, View view) {
        if (settingsMenuScreen.isMenuMap) {
            SAMPUIElement.notifyClick$default(settingsMenuScreen, 0, 7, null, 4, null);
            settingsMenuScreen.showSettings();
            return;
        }
        settingsMenuScreen.saveSettings();
    }

    private final void saveSettings() {
        for (Map.Entry<Integer, List<SettingItemModel>> entry : pagesSettingsMap.entrySet()) {
            int intValue = entry.getKey().intValue();
            List<SettingItemModel> value = entry.getValue();
            if (intValue == R.id.main_page_button) {
                saveMainPageInfo(value);
            } else if (intValue == R.id.control_page_button) {
                saveControlPageInfo(value);
            } else if (intValue == R.id.sound_page_button) {
                saveSoundPageInfo(value);
            } else if (intValue == R.id.graphic_page_button) {
                saveGraphicsPageInfo(value);
            }
        }
        notifyClick(0, 2, settingsJson());
        Toast.makeText(getTargetActivity(), "Настройки сохранены!", 0).show();
        setVisibility(false);
    }

    private final void saveMainPageInfo(List<SettingItemModel> list) {
        SettingType type = list.get(0).getType();
        Intrinsics.checkNotNull(type, "null cannot be cast to non-null type ru.mrlargha.commonui.elements.settingsMenu.model.SettingType.SettingSelector");
        int indexSelect = ((SettingType.SettingSelector) type).getIndexSelect();
        SettingType type2 = list.get(1).getType();
        Intrinsics.checkNotNull(type2, "null cannot be cast to non-null type ru.mrlargha.commonui.elements.settingsMenu.model.SettingType.SettingSelector");
        int indexSelect2 = ((SettingType.SettingSelector) type2).getIndexSelect();
        SettingType type3 = list.get(2).getType();
        Intrinsics.checkNotNull(type3, "null cannot be cast to non-null type ru.mrlargha.commonui.elements.settingsMenu.model.SettingType.SettingTextSwitcher");
        int indexSelect3 = ((SettingType.SettingTextSwitcher) type3).getIndexSelect();
        SettingType type4 = list.get(3).getType();
        Intrinsics.checkNotNull(type4, "null cannot be cast to non-null type ru.mrlargha.commonui.elements.settingsMenu.model.SettingType.SettingTextSwitcher");
        int indexSelect4 = ((SettingType.SettingTextSwitcher) type4).getIndexSelect();
        SettingType type5 = list.get(4).getType();
        Intrinsics.checkNotNull(type5, "null cannot be cast to non-null type ru.mrlargha.commonui.elements.settingsMenu.model.SettingType.SettingTextSwitcher");
        int indexSelect5 = ((SettingType.SettingTextSwitcher) type5).getIndexSelect();
        SettingType type6 = list.get(5).getType();
        Intrinsics.checkNotNull(type6, "null cannot be cast to non-null type ru.mrlargha.commonui.elements.settingsMenu.model.SettingType.SettingSwitcher");
        boolean isSwitched = ((SettingType.SettingSwitcher) type6).isSwitched();
        SettingType type7 = list.get(6).getType();
        Intrinsics.checkNotNull(type7, "null cannot be cast to non-null type ru.mrlargha.commonui.elements.settingsMenu.model.SettingType.SettingSwitcher");
        boolean isSwitched2 = ((SettingType.SettingSwitcher) type7).isSwitched();
        SettingType type8 = list.get(7).getType();
        Intrinsics.checkNotNull(type8, "null cannot be cast to non-null type ru.mrlargha.commonui.elements.settingsMenu.model.SettingType.SettingSwitcher");
        boolean isSwitched3 = ((SettingType.SettingSwitcher) type8).isSwitched();
        SettingType type9 = list.get(8).getType();
        Intrinsics.checkNotNull(type9, "null cannot be cast to non-null type ru.mrlargha.commonui.elements.settingsMenu.model.SettingType.SettingSwitcher");
        boolean isSwitched4 = ((SettingType.SettingSwitcher) type9).isSwitched();
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putInt(SettingsMenuDefaults.KEY_CHAT_FONT_SIZE, indexSelect);
        edit.putInt(SettingsMenuDefaults.KEY_CHAT_COUNTS, indexSelect2);
        edit.putInt(SettingsMenuDefaults.KEY_GAME_MODE, indexSelect3);
        edit.putInt(SettingsMenuDefaults.KEY_KEYBOARD_TYPE, indexSelect4);
        edit.putInt(SettingsMenuDefaults.KEY_CAMERA_VIEW, indexSelect5);
        edit.putBoolean(SettingsMenuDefaults.KEY_FULL_SCREEN, isSwitched);
        edit.putBoolean(SettingsMenuDefaults.KEY_SHOW_FPS, isSwitched2);
        edit.putBoolean(SettingsMenuDefaults.KEY_TIME_IN_CHAT, isSwitched3);
        edit.putBoolean(SettingsMenuDefaults.KEY_SHOW_BINDS_ON_SCREEN, isSwitched4);
        edit.commit();
        KeyboardKeeper.INSTANCE.syncFromSettings(getTargetActivity());
    }

    private final void saveControlPageInfo(List<SettingItemModel> list) {
        SettingType type = list.get(0).getType();
        Intrinsics.checkNotNull(type, "null cannot be cast to non-null type ru.mrlargha.commonui.elements.settingsMenu.model.SettingType.SettingTextSwitcher");
        int indexSelect = ((SettingType.SettingTextSwitcher) type).getIndexSelect();
        SettingType type2 = list.get(1).getType();
        Intrinsics.checkNotNull(type2, "null cannot be cast to non-null type ru.mrlargha.commonui.elements.settingsMenu.model.SettingType.SettingSwitcher");
        boolean isSwitched = ((SettingType.SettingSwitcher) type2).isSwitched();
        SettingsMenuDefaults settingsMenuDefaults = SettingsMenuDefaults.INSTANCE;
        SettingType type3 = list.get(2).getType();
        Intrinsics.checkNotNull(type3, "null cannot be cast to non-null type ru.mrlargha.commonui.elements.settingsMenu.model.SettingType.SettingSlider");
        int normalizeCameraSensitivity = settingsMenuDefaults.normalizeCameraSensitivity(((SettingType.SettingSlider) type3).getValue());
        SettingsMenuDefaults settingsMenuDefaults2 = SettingsMenuDefaults.INSTANCE;
        SettingType type4 = list.get(3).getType();
        Intrinsics.checkNotNull(type4, "null cannot be cast to non-null type ru.mrlargha.commonui.elements.settingsMenu.model.SettingType.SettingSlider");
        int normalizeCameraSensitivity2 = settingsMenuDefaults2.normalizeCameraSensitivity(((SettingType.SettingSlider) type4).getValue());
        SettingType type5 = list.get(4).getType();
        Intrinsics.checkNotNull(type5, "null cannot be cast to non-null type ru.mrlargha.commonui.elements.settingsMenu.model.SettingType.SettingTextSwitcher");
        int i = touchCameraSmoothingModes[((SettingType.SettingTextSwitcher) type5).getIndexSelect()];
        SettingsMenuDefaults settingsMenuDefaults3 = SettingsMenuDefaults.INSTANCE;
        SettingType type6 = list.get(5).getType();
        Intrinsics.checkNotNull(type6, "null cannot be cast to non-null type ru.mrlargha.commonui.elements.settingsMenu.model.SettingType.SettingTextSwitcher");
        int normalizeGyroAimMode = settingsMenuDefaults3.normalizeGyroAimMode(((SettingType.SettingTextSwitcher) type6).getIndexSelect());
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putInt(SettingsMenuDefaults.KEY_STEERING, indexSelect);
        edit.putBoolean(SettingsMenuDefaults.KEY_BACK_VIEW, isSwitched);
        edit.putInt(SettingsMenuDefaults.KEY_CAMERA_SENSITIVITY, normalizeCameraSensitivity);
        edit.putInt(SettingsMenuDefaults.KEY_AIM_SENSITIVITY, normalizeCameraSensitivity2);
        edit.putInt(SettingsMenuDefaults.KEY_TOUCH_CAMERA_SMOOTHING, i);
        edit.putInt(SettingsMenuDefaults.KEY_GYRO_AIM_MODE, normalizeGyroAimMode);
        edit.commit();
    }

    private final void saveSoundPageInfo(List<SettingItemModel> list) {
        SettingType type = list.get(0).getType();
        Intrinsics.checkNotNull(type, "null cannot be cast to non-null type ru.mrlargha.commonui.elements.settingsMenu.model.SettingType.SettingSlider");
        int value = ((SettingType.SettingSlider) type).getValue();
        SettingType type2 = list.get(1).getType();
        Intrinsics.checkNotNull(type2, "null cannot be cast to non-null type ru.mrlargha.commonui.elements.settingsMenu.model.SettingType.SettingSlider");
        int value2 = ((SettingType.SettingSlider) type2).getValue();
        SettingType type3 = list.get(2).getType();
        Intrinsics.checkNotNull(type3, "null cannot be cast to non-null type ru.mrlargha.commonui.elements.settingsMenu.model.SettingType.SettingSlider");
        int value3 = ((SettingType.SettingSlider) type3).getValue();
        SettingType type4 = list.get(3).getType();
        Intrinsics.checkNotNull(type4, "null cannot be cast to non-null type ru.mrlargha.commonui.elements.settingsMenu.model.SettingType.SettingSlider");
        int value4 = ((SettingType.SettingSlider) type4).getValue();
        SettingType type5 = list.get(4).getType();
        Intrinsics.checkNotNull(type5, "null cannot be cast to non-null type ru.mrlargha.commonui.elements.settingsMenu.model.SettingType.SettingSlider");
        int value5 = ((SettingType.SettingSlider) type5).getValue();
        SettingType type6 = list.get(5).getType();
        Intrinsics.checkNotNull(type6, "null cannot be cast to non-null type ru.mrlargha.commonui.elements.settingsMenu.model.SettingType.SettingSwitcher");
        boolean isSwitched = ((SettingType.SettingSwitcher) type6).isSwitched();
        SettingType type7 = list.get(6).getType();
        Intrinsics.checkNotNull(type7, "null cannot be cast to non-null type ru.mrlargha.commonui.elements.settingsMenu.model.SettingType.SettingSwitcher");
        boolean isSwitched2 = ((SettingType.SettingSwitcher) type7).isSwitched();
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putInt(SettingsMenuDefaults.KEY_VOLUME_SURROUNDING, value);
        edit.putInt(SettingsMenuDefaults.KEY_VOICE_CHAT_VOLUME, value2);
        edit.putInt(SettingsMenuDefaults.KEY_MIC_VOLUME, value3);
        edit.putInt(SettingsMenuDefaults.KEY_VEHICLE_MUSIC_VOLUME, value4);
        edit.putInt(SettingsMenuDefaults.KEY_BOOM_BOX_MUSIC_SOUND, value5);
        edit.putBoolean(SettingsMenuDefaults.KEY_MIC_ENABLED, isSwitched);
        edit.putBoolean(SettingsMenuDefaults.KEY_AMBIENT_SOUNDS, isSwitched2);
        edit.commit();
    }

    private final void saveGraphicsPageInfo(List<SettingItemModel> list) {
        SettingType type = list.get(0).getType();
        Intrinsics.checkNotNull(type, "null cannot be cast to non-null type ru.mrlargha.commonui.elements.settingsMenu.model.SettingType.SettingTextSwitcher");
        int indexSelect = ((SettingType.SettingTextSwitcher) type).getIndexSelect();
        SettingType type2 = list.get(1).getType();
        Intrinsics.checkNotNull(type2, "null cannot be cast to non-null type ru.mrlargha.commonui.elements.settingsMenu.model.SettingType.SettingTextSwitcher");
        int indexSelect2 = ((SettingType.SettingTextSwitcher) type2).getIndexSelect();
        SettingType type3 = list.get(2).getType();
        Intrinsics.checkNotNull(type3, "null cannot be cast to non-null type ru.mrlargha.commonui.elements.settingsMenu.model.SettingType.SettingTextSwitcher");
        int indexSelect3 = ((SettingType.SettingTextSwitcher) type3).getIndexSelect();
        SettingType type4 = list.get(3).getType();
        Intrinsics.checkNotNull(type4, "null cannot be cast to non-null type ru.mrlargha.commonui.elements.settingsMenu.model.SettingType.SettingSwitcher");
        boolean isSwitched = ((SettingType.SettingSwitcher) type4).isSwitched();
        SettingType type5 = list.get(12).getType();
        Intrinsics.checkNotNull(type5, "null cannot be cast to non-null type ru.mrlargha.commonui.elements.settingsMenu.model.SettingType.SettingTextSwitcher");
        int coerceIn = RangesKt.coerceIn(((SettingType.SettingTextSwitcher) type5).getIndexSelect(), 0, 4);
        int antiAliasingSamples = SettingsMenuDefaults.INSTANCE.antiAliasingSamples(coerceIn);
        SettingType type6 = list.get(4).getType();
        Intrinsics.checkNotNull(type6, "null cannot be cast to non-null type ru.mrlargha.commonui.elements.settingsMenu.model.SettingType.SettingTextSwitcher");
        int videoAnisotropyToSave = SettingsMenuDefaults.INSTANCE.videoAnisotropyToSave(this.sharedPref.getInt(SettingsMenuDefaults.KEY_VIDEO_ANISOTROPY, 2), this.anisotropyLevels, ((SettingType.SettingTextSwitcher) type6).getIndexSelect(), this.anisotropyChanged);
        SettingType type7 = list.get(5).getType();
        Intrinsics.checkNotNull(type7, "null cannot be cast to non-null type ru.mrlargha.commonui.elements.settingsMenu.model.SettingType.SettingTextSwitcher");
        int indexSelect4 = ((SettingType.SettingTextSwitcher) type7).getIndexSelect();
        SettingType type8 = list.get(6).getType();
        Intrinsics.checkNotNull(type8, "null cannot be cast to non-null type ru.mrlargha.commonui.elements.settingsMenu.model.SettingType.SettingSlider");
        int value = ((SettingType.SettingSlider) type8).getValue();
        SettingType type9 = list.get(7).getType();
        Intrinsics.checkNotNull(type9, "null cannot be cast to non-null type ru.mrlargha.commonui.elements.settingsMenu.model.SettingType.SettingSlider");
        int coerceIn2 = RangesKt.coerceIn(((SettingType.SettingSlider) type9).getValue(), 25, 100);
        SettingType type10 = list.get(8).getType();
        Intrinsics.checkNotNull(type10, "null cannot be cast to non-null type ru.mrlargha.commonui.elements.settingsMenu.model.SettingType.SettingSlider");
        int value2 = ((SettingType.SettingSlider) type10).getValue();
        SettingsMenuDefaults settingsMenuDefaults = SettingsMenuDefaults.INSTANCE;
        SettingType type11 = list.get(9).getType();
        Intrinsics.checkNotNull(type11, "null cannot be cast to non-null type ru.mrlargha.commonui.elements.settingsMenu.model.SettingType.SettingTextSwitcher");
        int normalizeVideoFsr1 = settingsMenuDefaults.normalizeVideoFsr1(((SettingType.SettingTextSwitcher) type11).getIndexSelect());
        SettingType type12 = list.get(11).getType();
        Intrinsics.checkNotNull(type12, "null cannot be cast to non-null type ru.mrlargha.commonui.elements.settingsMenu.model.SettingType.SettingSlider");
        int value3 = ((SettingType.SettingSlider) type12).getValue();
        SettingType type13 = list.get(10).getType();
        Intrinsics.checkNotNull(type13, "null cannot be cast to non-null type ru.mrlargha.commonui.elements.settingsMenu.model.SettingType.SettingSlider");
        int value4 = ((SettingType.SettingSlider) type13).getValue();
        SettingType type14 = list.get(13).getType();
        Intrinsics.checkNotNull(type14, "null cannot be cast to non-null type ru.mrlargha.commonui.elements.settingsMenu.model.SettingType.SettingTextSwitcher");
        int indexSelect5 = ((SettingType.SettingTextSwitcher) type14).getIndexSelect();
        SettingType type15 = list.get(14).getType();
        Intrinsics.checkNotNull(type15, "null cannot be cast to non-null type ru.mrlargha.commonui.elements.settingsMenu.model.SettingType.SettingTextSwitcher");
        int indexSelect6 = ((SettingType.SettingTextSwitcher) type15).getIndexSelect();
        SettingType type16 = list.get(15).getType();
        Intrinsics.checkNotNull(type16, "null cannot be cast to non-null type ru.mrlargha.commonui.elements.settingsMenu.model.SettingType.SettingTextSwitcher");
        int indexSelect7 = ((SettingType.SettingTextSwitcher) type16).getIndexSelect();
        SettingType type17 = list.get(16).getType();
        Intrinsics.checkNotNull(type17, "null cannot be cast to non-null type ru.mrlargha.commonui.elements.settingsMenu.model.SettingType.SettingSlider");
        int coerceIn3 = RangesKt.coerceIn(((SettingType.SettingSlider) type17).getValue(), 0, 100);
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putInt(SettingsMenuDefaults.KEY_VIDEO_EFFECTS, indexSelect);
        edit.putInt(SettingsMenuDefaults.KEY_AMBIENT_OCCLUSION_QUALITY, indexSelect6);
        edit.putInt(SettingsMenuDefaults.KEY_AMBIENT_OCCLUSION_VERSION, 2);
        edit.putInt(SettingsMenuDefaults.KEY_SURFACE_DETAIL_QUALITY, indexSelect7);
        edit.remove(SettingsMenuDefaults.KEY_SURFACE_DETAIL);
        edit.remove(SettingsMenuDefaults.KEY_AMBIENT_OCCLUSION);
        edit.putInt(SettingsMenuDefaults.KEY_VIDEO_SHADOWS, indexSelect2);
        edit.putInt(SettingsMenuDefaults.KEY_SHADOW_QUALITY_VERSION, 3);
        edit.putInt(SettingsMenuDefaults.KEY_VIDEO_VEHICLES, indexSelect3);
        edit.putBoolean(SettingsMenuDefaults.KEY_VIDEO_VSYNC, isSwitched);
        if (normalizeVideoFsr1 == 0) {
            edit.putInt(SettingsMenuDefaults.KEY_VIDEO_RENDER_SCALE, value3);
        }
        edit.putInt(SettingsMenuDefaults.KEY_VIDEO_MSAA, antiAliasingSamples);
        edit.putBoolean(SettingsMenuDefaults.KEY_VIDEO_FXAA, coerceIn == 1);
        edit.putInt(SettingsMenuDefaults.KEY_VIDEO_FSR1, normalizeVideoFsr1);
        edit.putInt(SettingsMenuDefaults.KEY_VIDEO_FSR1_SHARPNESS, value4);
        edit.putInt(SettingsMenuDefaults.KEY_VIDEO_ANISOTROPY, videoAnisotropyToSave);
        edit.putInt(SettingsMenuDefaults.KEY_VIDEO_WATER_QUALITY, indexSelect4);
        edit.putInt(SettingsMenuDefaults.KEY_VIDEO_GRASS_DISTANCE, coerceIn3);
        edit.putInt(SettingsMenuDefaults.KEY_VIDEO_FAR_CLIP, value);
        edit.putInt(SettingsMenuDefaults.KEY_VIDEO_BRIGHTNESS, coerceIn2);
        edit.putInt(SettingsMenuDefaults.KEY_VIDEO_MAX_FPS, value2);
        edit.putInt(SettingsMenuDefaults.KEY_CPU_MODE, indexSelect5);
        edit.commit();
    }

    private final void setupNavigationLogic(ConstraintLayout constraintLayout, TextView textView, ImageView imageView, int i) {
        int color = getTargetActivity().getResources().getColor(R.color.black, getTargetActivity().getTheme());
        int parseColor = Color.parseColor("#000000");
        setupThemeForNavigationMenu();
        constraintLayout.setBackgroundResource(R.drawable.settings_menu_active_button_bg);
        textView.setTextColor(color);
        imageView.setColorFilter(parseColor);
        this.currPage = i;
        this.settingsAdapter.setSettings(i, displayedSettings(i));
        TextView performanceMarkLegend = this.settingsBinding.performanceMarkLegend;
        Intrinsics.checkNotNullExpressionValue(performanceMarkLegend, "performanceMarkLegend");
        performanceMarkLegend.setVisibility(i == R.id.graphic_page_button ? 0 : 8);
    }

    private final void setupThemeForNavigationMenu() {
        SettingsLayoutBinding settingsLayoutBinding = this.settingsBinding;
        int color = getTargetActivity().getResources().getColor(R.color.white, getTargetActivity().getTheme());
        int parseColor = Color.parseColor("#3E8BFF");
        settingsLayoutBinding.mainPageButton.setBackgroundResource(R.drawable.settings_menu_inactive_button_bg);
        settingsLayoutBinding.controlPageButton.setBackgroundResource(R.drawable.settings_menu_inactive_button_bg);
        settingsLayoutBinding.soundPageButton.setBackgroundResource(R.drawable.settings_menu_inactive_button_bg);
        settingsLayoutBinding.graphicPageButton.setBackgroundResource(R.drawable.settings_menu_inactive_button_bg);
        settingsLayoutBinding.exitPageButton.setBackgroundResource(R.drawable.settings_menu_inactive_button_bg);
        settingsLayoutBinding.mainPageButtonIc.setColorFilter(parseColor);
        settingsLayoutBinding.controlPageButtonIc.setColorFilter(parseColor);
        settingsLayoutBinding.soundPageButtonIc.setColorFilter(parseColor);
        settingsLayoutBinding.graphicPageButtonIc.setColorFilter(parseColor);
        settingsLayoutBinding.mainPageButtonTxt.setTextColor(color);
        settingsLayoutBinding.controlPageButtonTxt.setTextColor(color);
        settingsLayoutBinding.soundPageButtonTxt.setTextColor(color);
        settingsLayoutBinding.graphicPageButtonTxt.setTextColor(color);
    }

    private final void initSettingMenu() {
        this.settingsBinding.settingsRc.setAdapter(this.settingsAdapter);
        this.settingsAdapter.setSettings(R.id.main_page_button, (List) MapsKt.getValue(pagesSettingsMap, Integer.valueOf(R.id.main_page_button)));
    }

    private final List<SettingItemModel> displayedSettings(int i) {
        List<SettingItemModel> list = (List) MapsKt.getValue(pagesSettingsMap, Integer.valueOf(i));
        if (i != R.id.graphic_page_button) {
            return list;
        }
        SettingType type = list.get(9).getType();
        Intrinsics.checkNotNull(type, "null cannot be cast to non-null type ru.mrlargha.commonui.elements.settingsMenu.model.SettingType.SettingTextSwitcher");
        return Fsr1MenuStateKt.fsr1DisplaySettings(list, ((SettingType.SettingTextSwitcher) type).getIndexSelect(), 11, 10);
    }

    public final void onClickLink(int i) {
        SAMPUIElement.notifyClick$default(this, 0, i, null, 4, null);
        if (i == 4) {
            showMap("Пешком", R.drawable.setting_ic_done, true);
        } else if (i != 5) {
        } else {
            showMap("В машине", R.drawable.setting_ic_done, true);
        }
    }

    @Override
    public void onBackendMessageHandled(String data, int i) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (i == 1) {
            showMap$default(this, null, 0, false, 7, null);
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lru/mrlargha/commonui/elements/settingsMenu/SettingsMenuScreen$Spawner;", "Lru/mrlargha/commonui/core/UIElementAbstractSpawner;", "<init>", "()V", "create", "Lru/mrlargha/commonui/core/SAMPUIElement;", "targetActivity", "Landroid/app/Activity;", "backendID", "", "correctIds", "", "Lru/mrlargha/commonui/core/UIElementID;", "getCorrectIds", "()Ljava/util/Set;", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Spawner extends UIElementAbstractSpawner {
        private final Set<UIElementID> correctIds = SetsKt.setOf(UIElementID.SETTINGS);

        @Override
        public SAMPUIElement create(Activity targetActivity, int i) {
            Intrinsics.checkNotNullParameter(targetActivity, "targetActivity");
            return new SettingsMenuScreen(targetActivity, i);
        }

        @Override
        public Set<UIElementID> getCorrectIds() {
            return this.correctIds;
        }
    }
}

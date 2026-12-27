package ru.mrlargha.feature.battlepassWinter2025;

import android.content.Context;
import android.text.Editable;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
import ru.mrlargha.feature.battlepassWinter2025.data.RodinaGiftCheckResult;
import ru.mrlargha.feature.battlepassWinter2025.data.RodinaPremiumOffer;
import ru.mrlargha.feature.battlepassWinter2025.data.RodinaPremiumPlusOffer;
import ru.mrlargha.feature.battlepassWinter2025.data.RodinaPremiumScreenData;
import ru.mrlargha.feature.battlepassWinter2025.data.RodinaPremiumTariff;
import ru.mrlargha.feature.battlepassWinter2025.databinding.WinterBattlepassPinkGiftDialogBinding;
import ru.mrlargha.feature.battlepassWinter2025.databinding.WinterBattlepassPinkTariffChipBinding;
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 42\u00020\u0001:\u00014B\\\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012K\u0010\u0004\u001aG\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\u0006\u0010\u001e\u001a\u00020\u001dJ\u0016\u0010\u001f\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010 \u001a\u00020!J\u0006\u0010\"\u001a\u00020\rJ\u000e\u0010#\u001a\u00020\r2\u0006\u0010$\u001a\u00020\u0019J\b\u0010%\u001a\u00020\rH\u0002J\b\u0010&\u001a\u00020\rH\u0002J\b\u0010'\u001a\u00020\rH\u0002J\b\u0010(\u001a\u00020\rH\u0002J\b\u0010)\u001a\u00020\rH\u0002J\u0010\u0010*\u001a\u00020\r2\u0006\u0010+\u001a\u00020\u0006H\u0002J\u0010\u0010,\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020.H\u0002J\u0010\u0010/\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020.H\u0002J\b\u00100\u001a\u00020\u000bH\u0002J\u0012\u00101\u001a\u00020\r2\b\u00102\u001a\u0004\u0018\u00010\u000bH\u0002J\b\u00103\u001a\u00020\rH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000RS\u0010\u0004\u001aG\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\n \u0012*\u0004\u0018\u00010\u00110\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0013\u001a\r\u0012\t\u0012\u00070\u0015¢\u0006\u0002\b\u00160\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001bR\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/RodinaGiftDialog;", "", "binding", "Lru/mrlargha/feature/battlepassWinter2025/databinding/WinterBattlepassPinkGiftDialogBinding;", "notifyClick", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", TtmlNode.ATTR_ID, "subId", "", "message", "", "<init>", "(Lru/mrlargha/feature/battlepassWinter2025/databinding/WinterBattlepassPinkGiftDialogBinding;Lkotlin/jvm/functions/Function3;)V", "context", "Landroid/content/Context;", "kotlin.jvm.PlatformType", "tariffChips", "", "Lru/mrlargha/feature/battlepassWinter2025/databinding/WinterBattlepassPinkTariffChipBinding;", "Lkotlin/jvm/internal/EnhancedNullability;", "pass", "check", "Lru/mrlargha/feature/battlepassWinter2025/data/RodinaGiftCheckResult;", "selectedTariffId", "Ljava/lang/Integer;", "awaitingCheck", "", "isVisible", "show", "screen", "Lru/mrlargha/feature/battlepassWinter2025/data/RodinaPremiumScreenData;", "hide", "onCheckResult", "result", "requestCheck", "pay", "showInput", "showConfirmation", "renderConfirmation", "onTariffClick", FirebaseAnalytics.Param.INDEX, "tariffLabel", "tariff", "Lru/mrlargha/feature/battlepassWinter2025/data/RodinaPremiumTariff;", "tariffConfirmationLabel", "passName", "showError", "error", "hideKeyboard", "Companion", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class RodinaGiftDialog {
    private static final Companion Companion = new Companion(null);
    @Deprecated
    public static final float DISABLED_ALPHA = 0.5f;
    private boolean awaitingCheck;
    private final WinterBattlepassPinkGiftDialogBinding binding;
    private RodinaGiftCheckResult check;
    private final Context context;
    private final Function3<Integer, Integer, String, Unit> notifyClick;
    private int pass;
    private Integer selectedTariffId;
    private final List<WinterBattlepassPinkTariffChipBinding> tariffChips;

    public RodinaGiftDialog(WinterBattlepassPinkGiftDialogBinding binding, Function3<? super Integer, ? super Integer, ? super String, Unit> notifyClick) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(notifyClick, "notifyClick");
        this.binding = binding;
        this.notifyClick = notifyClick;
        this.context = binding.getRoot().getContext();
        final int i = 0;
        List<WinterBattlepassPinkTariffChipBinding> listOf = CollectionsKt.listOf((Object[]) new WinterBattlepassPinkTariffChipBinding[]{binding.rodinaGiftTariff0, binding.rodinaGiftTariff1, binding.rodinaGiftTariff2, binding.rodinaGiftTariff3});
        this.tariffChips = listOf;
        this.pass = 1;
        binding.rodinaGiftBackButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                RodinaGiftDialog._init_$lambda$0(RodinaGiftDialog.this, view);
            }
        });
        binding.rodinaGiftNextButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                RodinaGiftDialog._init_$lambda$1(RodinaGiftDialog.this, view);
            }
        });
        for (Object obj : listOf) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ((WinterBattlepassPinkTariffChipBinding) obj).getRoot().setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    RodinaGiftDialog.this.onTariffClick(i);
                }
            });
            i = i2;
        }
    }

    static final void _init_$lambda$0(RodinaGiftDialog rodinaGiftDialog, View view) {
        if (rodinaGiftDialog.check != null) {
            rodinaGiftDialog.showInput();
        } else {
            rodinaGiftDialog.hide();
        }
    }

    static final void _init_$lambda$1(RodinaGiftDialog rodinaGiftDialog, View view) {
        if (rodinaGiftDialog.check == null) {
            rodinaGiftDialog.requestCheck();
        } else {
            rodinaGiftDialog.pay();
        }
    }

    public final boolean isVisible() {
        FrameLayout root = this.binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root.getVisibility() == 0;
    }

    public final void show(int i, RodinaPremiumScreenData screen) {
        List<RodinaPremiumTariff> tariffs;
        RodinaPremiumTariff rodinaPremiumTariff;
        Intrinsics.checkNotNullParameter(screen, "screen");
        this.pass = i;
        this.binding.rodinaGiftNickname.setText("");
        Integer num = null;
        if (i == 1) {
            RodinaPremiumOffer premium = screen.getPremium();
            if (premium != null) {
                num = premium.getPrice();
            }
        } else {
            RodinaPremiumPlusOffer plus = screen.getPlus();
            if (plus != null && (tariffs = plus.getTariffs()) != null && (rodinaPremiumTariff = (RodinaPremiumTariff) CollectionsKt.firstOrNull((List<? extends Object>) tariffs)) != null) {
                num = rodinaPremiumTariff.getPrice();
            }
        }
        this.binding.rodinaGiftText.setText(this.context.getString(R.string.battlepass_gift_input_text, passName(), Integer.valueOf(num != null ? num.intValue() : 0)));
        showInput();
        FrameLayout root = this.binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        root.setVisibility(0);
    }

    public final void hide() {
        hideKeyboard();
        this.awaitingCheck = false;
        this.check = null;
        FrameLayout root = this.binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        root.setVisibility(8);
    }

    public final void onCheckResult(RodinaGiftCheckResult result) {
        Object obj;
        Object obj2;
        Integer id;
        Intrinsics.checkNotNullParameter(result, "result");
        FrameLayout root = this.binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        if (root.getVisibility() == 0) {
            this.awaitingCheck = false;
            Integer ok = result.getOk();
            Integer num = null;
            if (ok == null || ok.intValue() != 1) {
                this.check = null;
                showError(result.getError());
                return;
            }
            this.check = result;
            List<RodinaPremiumTariff> tariffs = result.getTariffs();
            if (tariffs == null) {
                tariffs = CollectionsKt.emptyList();
            }
            List<RodinaPremiumTariff> list = tariffs;
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                RodinaPremiumTariff rodinaPremiumTariff = (RodinaPremiumTariff) obj;
                if (Intrinsics.areEqual(rodinaPremiumTariff.getId(), result.getTariff()) && rodinaPremiumTariff.isAvailable()) {
                    break;
                }
            }
            RodinaPremiumTariff rodinaPremiumTariff2 = (RodinaPremiumTariff) obj;
            if (rodinaPremiumTariff2 == null || (id = rodinaPremiumTariff2.getId()) == null) {
                Iterator<T> it2 = list.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        obj2 = null;
                        break;
                    }
                    obj2 = it2.next();
                    if (((RodinaPremiumTariff) obj2).isAvailable()) {
                        break;
                    }
                }
                RodinaPremiumTariff rodinaPremiumTariff3 = (RodinaPremiumTariff) obj2;
                if (rodinaPremiumTariff3 != null) {
                    num = rodinaPremiumTariff3.getId();
                }
            } else {
                num = id;
            }
            this.selectedTariffId = num;
            showConfirmation();
        }
    }

    private final void requestCheck() {
        String obj;
        Editable text = this.binding.rodinaGiftNickname.getText();
        String obj2 = (text == null || (obj = text.toString()) == null) ? null : StringsKt.trim((CharSequence) obj).toString();
        if (obj2 == null) {
            obj2 = "";
        }
        if (obj2.length() == 0 || this.awaitingCheck) {
            return;
        }
        hideKeyboard();
        this.awaitingCheck = true;
        showError(null);
        this.notifyClick.invoke(Integer.valueOf(this.pass), 24, obj2);
    }

    private final void pay() {
        String nickname;
        int intValue;
        RodinaGiftCheckResult rodinaGiftCheckResult = this.check;
        if (rodinaGiftCheckResult == null || (nickname = rodinaGiftCheckResult.getNickname()) == null) {
            return;
        }
        if (this.pass == 1) {
            intValue = -1;
        } else {
            Integer num = this.selectedTariffId;
            if (num == null) {
                return;
            }
            intValue = num.intValue();
        }
        this.notifyClick.invoke(Integer.valueOf(intValue), 25, nickname);
        hide();
    }

    private final void showInput() {
        WinterBattlepassPinkGiftDialogBinding winterBattlepassPinkGiftDialogBinding = this.binding;
        this.check = null;
        TextView rodinaGiftText = winterBattlepassPinkGiftDialogBinding.rodinaGiftText;
        Intrinsics.checkNotNullExpressionValue(rodinaGiftText, "rodinaGiftText");
        rodinaGiftText.setVisibility(0);
        EditText rodinaGiftNickname = winterBattlepassPinkGiftDialogBinding.rodinaGiftNickname;
        Intrinsics.checkNotNullExpressionValue(rodinaGiftNickname, "rodinaGiftNickname");
        rodinaGiftNickname.setVisibility(0);
        LinearLayout rodinaGiftTariffs = winterBattlepassPinkGiftDialogBinding.rodinaGiftTariffs;
        Intrinsics.checkNotNullExpressionValue(rodinaGiftTariffs, "rodinaGiftTariffs");
        rodinaGiftTariffs.setVisibility(8);
        winterBattlepassPinkGiftDialogBinding.rodinaGiftNextText.setText(R.string.battlepass_gift_next);
        showError(null);
    }

    private final void showConfirmation() {
        WinterBattlepassPinkGiftDialogBinding winterBattlepassPinkGiftDialogBinding = this.binding;
        EditText rodinaGiftNickname = winterBattlepassPinkGiftDialogBinding.rodinaGiftNickname;
        Intrinsics.checkNotNullExpressionValue(rodinaGiftNickname, "rodinaGiftNickname");
        rodinaGiftNickname.setVisibility(8);
        LinearLayout rodinaGiftTariffs = winterBattlepassPinkGiftDialogBinding.rodinaGiftTariffs;
        Intrinsics.checkNotNullExpressionValue(rodinaGiftTariffs, "rodinaGiftTariffs");
        rodinaGiftTariffs.setVisibility(this.pass == 2 ? 0 : 8);
        winterBattlepassPinkGiftDialogBinding.rodinaGiftNextText.setText(R.string.battlepass_gift_pay);
        showError(null);
        renderConfirmation();
    }

    private final void renderConfirmation() {
        Object obj;
        Pair pair;
        Integer finalPrice;
        int i;
        int i2;
        RodinaGiftCheckResult rodinaGiftCheckResult = this.check;
        if (rodinaGiftCheckResult == null) {
            return;
        }
        List<RodinaPremiumTariff> tariffs = rodinaGiftCheckResult.getTariffs();
        if (tariffs == null) {
            tariffs = CollectionsKt.emptyList();
        }
        Iterator<T> it = this.tariffChips.iterator();
        boolean z = false;
        int i3 = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            WinterBattlepassPinkTariffChipBinding winterBattlepassPinkTariffChipBinding = (WinterBattlepassPinkTariffChipBinding) next;
            RodinaPremiumTariff rodinaPremiumTariff = (RodinaPremiumTariff) CollectionsKt.getOrNull(tariffs, i3);
            CustomCardView root = winterBattlepassPinkTariffChipBinding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            root.setVisibility(rodinaPremiumTariff != null ? 0 : 8);
            if (rodinaPremiumTariff != null) {
                winterBattlepassPinkTariffChipBinding.tariffText.setText(tariffLabel(rodinaPremiumTariff));
                boolean areEqual = Intrinsics.areEqual(rodinaPremiumTariff.getId(), this.selectedTariffId);
                CustomCardView root2 = winterBattlepassPinkTariffChipBinding.getRoot();
                Context context = this.context;
                if (areEqual) {
                    i = R.color.winter_bp_pink_action;
                } else {
                    i = rodinaPremiumTariff.isAvailable() ? R.color.winter_bp_pink_tariff : R.color.winter_bp_pink_tariff_disabled;
                }
                root2.setBackground(ContextCompat.getColor(context, i));
                TextView textView = winterBattlepassPinkTariffChipBinding.tariffText;
                Context context2 = this.context;
                if (areEqual) {
                    i2 = R.color.winter_bp_pink_text_dark;
                } else {
                    i2 = rodinaPremiumTariff.isAvailable() ? R.color.winter_bp_pink_text_light : R.color.winter_bp_pink_text_disabled;
                }
                textView.setTextColor(ContextCompat.getColor(context2, i2));
            }
            i3 = i4;
        }
        Iterator<T> it2 = tariffs.iterator();
        while (true) {
            if (!it2.hasNext()) {
                obj = null;
                break;
            }
            obj = it2.next();
            if (Intrinsics.areEqual(((RodinaPremiumTariff) obj).getId(), this.selectedTariffId)) {
                break;
            }
        }
        RodinaPremiumTariff rodinaPremiumTariff2 = (RodinaPremiumTariff) obj;
        if (this.pass == 1) {
            String string = this.context.getString(R.string.battlepass_gift_pass_premium);
            Integer finalPrice2 = rodinaGiftCheckResult.getFinalPrice();
            pair = TuplesKt.to(string, Integer.valueOf(finalPrice2 != null ? finalPrice2.intValue() : 0));
        } else {
            String tariffConfirmationLabel = rodinaPremiumTariff2 != null ? tariffConfirmationLabel(rodinaPremiumTariff2) : null;
            if (tariffConfirmationLabel == null) {
                tariffConfirmationLabel = "";
            }
            pair = TuplesKt.to(this.context.getString(R.string.battlepass_gift_pass_premium_plus_tariff, tariffConfirmationLabel), Integer.valueOf((rodinaPremiumTariff2 == null || (finalPrice = rodinaPremiumTariff2.getFinalPrice()) == null) ? 0 : finalPrice.intValue()));
        }
        Object component1 = pair.component1();
        Intrinsics.checkNotNullExpressionValue(component1, "component1(...)");
        String str = (String) component1;
        int intValue = ((Number) pair.component2()).intValue();
        TextView textView2 = this.binding.rodinaGiftText;
        Context context3 = this.context;
        int i5 = R.string.battlepass_gift_confirm;
        String nickname = rodinaGiftCheckResult.getNickname();
        textView2.setText(context3.getString(i5, str, nickname != null ? nickname : "", Integer.valueOf(intValue)));
        if (this.pass == 1 || rodinaPremiumTariff2 != null) {
            z = true;
        }
        this.binding.rodinaGiftNextButton.setEnabled(z);
        this.binding.rodinaGiftNextButton.setAlpha(z ? 1.0f : 0.5f);
    }

    public final void onTariffClick(int i) {
        List<RodinaPremiumTariff> tariffs;
        RodinaPremiumTariff rodinaPremiumTariff;
        RodinaGiftCheckResult rodinaGiftCheckResult = this.check;
        if (rodinaGiftCheckResult == null || (tariffs = rodinaGiftCheckResult.getTariffs()) == null || (rodinaPremiumTariff = (RodinaPremiumTariff) CollectionsKt.getOrNull(tariffs, i)) == null) {
            return;
        }
        if (!rodinaPremiumTariff.isAvailable()) {
            Context context = this.context;
            int i2 = R.string.battlepass_premium_plus_tariff_unavailable;
            Integer remaining = rodinaGiftCheckResult.getRemaining();
            showError(context.getString(i2, Integer.valueOf(remaining != null ? remaining.intValue() : 0)));
            return;
        }
        showError(null);
        this.selectedTariffId = rodinaPremiumTariff.getId();
        renderConfirmation();
    }

    private final String tariffLabel(RodinaPremiumTariff rodinaPremiumTariff) {
        Integer id = rodinaPremiumTariff.getId();
        if (id != null && id.intValue() == 3) {
            String string = this.context.getString(R.string.battlepass_premium_plus_tariff_all);
            Intrinsics.checkNotNull(string);
            return string;
        }
        Context context = this.context;
        int i = R.string.battlepass_premium_plus_tariff_levels;
        Integer levels = rodinaPremiumTariff.getLevels();
        String string2 = context.getString(i, Integer.valueOf(levels != null ? levels.intValue() : 0));
        Intrinsics.checkNotNull(string2);
        return string2;
    }

    private final String tariffConfirmationLabel(RodinaPremiumTariff rodinaPremiumTariff) {
        Context context = this.context;
        int i = R.string.battlepass_gift_tariff_levels;
        Integer levels = rodinaPremiumTariff.getLevels();
        String string = context.getString(i, Integer.valueOf(levels != null ? levels.intValue() : 0));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Integer id = rodinaPremiumTariff.getId();
        if (id != null && id.intValue() == 3) {
            return this.context.getString(R.string.battlepass_premium_plus_tariff_all) + " (" + string + ")";
        }
        return string;
    }

    private final String passName() {
        int i;
        Context context = this.context;
        if (this.pass == 1) {
            i = R.string.battlepass_gift_pass_premium;
        } else {
            i = R.string.battlepass_gift_pass_premium_plus;
        }
        String string = context.getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    private final void showError(String str) {
        TextView rodinaGiftError = this.binding.rodinaGiftError;
        Intrinsics.checkNotNullExpressionValue(rodinaGiftError, "rodinaGiftError");
        String str2 = str;
        rodinaGiftError.setVisibility(str2 == null || StringsKt.isBlank(str2) ? 8 : 0);
        TextView textView = this.binding.rodinaGiftError;
        if (str == null) {
            str = "";
        }
        textView.setText(str);
    }

    private final void hideKeyboard() {
        Object systemService = this.context.getSystemService("input_method");
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(this.binding.rodinaGiftNickname.getWindowToken(), 0);
        }
        this.binding.rodinaGiftNickname.clearFocus();
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/RodinaGiftDialog$Companion;", "", "<init>", "()V", "DISABLED_ALPHA", "", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

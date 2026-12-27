package com.arizonagames.feature.arizona.bank.pages;

import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.net.Uri;
import android.widget.TextView;
import com.arizonagames.feature.arizona.bank.R;
import com.google.android.gms.common.internal.ImagesContract;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\f\u0010\b\u001a\u00020\t*\u00020\nH\u0002\u001a\u0014\u0010\u000b\u001a\u00020\t*\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002\u001a\u0014\u0010\u000f\u001a\u00020\t*\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002\u001a\u0010\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u0001H\u0002\u001a\u0010\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u0011H\u0002\u001a\u0017\u0010\u0016\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0017\u001a\u00020\u0011H\u0002¢\u0006\u0002\u0010\u0018\u001a\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001f\u001a\u00020\u0011H\u0002\u001a\u0014\u0010 \u001a\u00020\u000e*\u00020\u00112\u0006\u0010!\u001a\u00020\u0011H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0019\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u001a\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"MINE_GRADIENT_START", "", "MINE_GRADIENT_END", "MINE_BADGE_TEXT_COLOR", "MINE_TEXT_GRADIENT_START", "MINE_ROW_BG_START", "MINE_ROW_BG_END", "MINE_ROW_BORDER", "applyMineRowStyle", "", "Lru/mrlargha/commonui/utils/ui/CustomCardView;", "applyMineTextGradient", "Landroid/widget/TextView;", "enabled", "", "bindBankLotteryRewardGlow", "colorValue", "", "bankLotteryPlaceBadgeColor", "position", "fallbackRewardIcon", "title", "parseColorOrNull", "value", "(Ljava/lang/String;)Ljava/lang/Integer;", "DEFAULT_REWARD_GLOW_COLOR", "REWARD_GLOW_ALPHA", "LOTTERY_TASK_PLATFORM_TOKEN_REGEX", "Lkotlin/text/Regex;", "resolveStreamPlatform", "Lcom/arizonagames/feature/arizona/bank/pages/BankLotteryStreamPlatform;", ImagesContract.URL, "matchesDomain", "domain", "bank"}, k = 2, mv = {2, 4, 0}, xi = 48)
public final class BankLotteryPageControllerKt {
    private static final int REWARD_GLOW_ALPHA = 160;
    private static final int MINE_GRADIENT_START = Color.parseColor("#FFE29A");
    private static final int MINE_GRADIENT_END = Color.parseColor("#FFB300");
    private static final int MINE_BADGE_TEXT_COLOR = Color.parseColor("#3A2200");
    private static final int MINE_TEXT_GRADIENT_START = Color.parseColor("#FFF6D6");
    private static final int MINE_ROW_BG_START = Color.argb(97, 255, 190, 40);
    private static final int MINE_ROW_BG_END = Color.argb(31, 255, 170, 0);
    private static final int MINE_ROW_BORDER = Color.rgb(255, 210, 110);
    private static final int DEFAULT_REWARD_GLOW_COLOR = Color.parseColor("#7C6AFF");
    private static final Regex LOTTERY_TASK_PLATFORM_TOKEN_REGEX = new Regex(":(?:telegram|tg|vk):", RegexOption.IGNORE_CASE);

    public static final void applyMineRowStyle(CustomCardView customCardView) {
        CustomCardView.setBackground$default(customCardView, MINE_ROW_BG_START, MINE_ROW_BG_END, 0, null, 8, null);
        customCardView.setBorder(MINE_ROW_BORDER);
        customCardView.setBorderAlpha(90);
    }

    public static final void applyMineTextGradient(TextView textView, boolean z) {
        if (z) {
            textView.getPaint().setShader(new LinearGradient(0.0f, 0.0f, RangesKt.coerceAtLeast(textView.getPaint().measureText(textView.getText().toString()), 1.0f), 0.0f, MINE_TEXT_GRADIENT_START, MINE_GRADIENT_END, Shader.TileMode.CLAMP));
        } else {
            textView.getPaint().setShader(null);
        }
        textView.invalidate();
    }

    public static final void bindBankLotteryRewardGlow(CustomCardView customCardView, String str) {
        Integer parseColorOrNull = parseColorOrNull(str);
        int intValue = parseColorOrNull != null ? parseColorOrNull.intValue() : DEFAULT_REWARD_GLOW_COLOR;
        CustomCardView.setBackground$default(customCardView, Color.argb(160, Color.red(intValue), Color.green(intValue), Color.blue(intValue)), Color.argb(0, Color.red(intValue), Color.green(intValue), Color.blue(intValue)), null, CustomCardView.GradientType.RADIAL, 4, null);
    }

    public static final int bankLotteryPlaceBadgeColor(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    return Color.parseColor("#30C9FF");
                }
                return Color.parseColor("#50587B");
            }
            return Color.parseColor("#C93EFF");
        }
        return Color.parseColor("#FFB300");
    }

    public static final int fallbackRewardIcon(String str) {
        String str2 = str;
        if (StringsKt.contains((CharSequence) str2, (CharSequence) "phone", true) || StringsKt.contains((CharSequence) str2, (CharSequence) "телефон", true)) {
            return R.drawable.bank_other_phone_asset;
        }
        return R.drawable.bank_list_placeholder_icon;
    }

    public static final Integer parseColorOrNull(String str) {
        Object m9975constructorimpl;
        try {
            Result.Companion companion = Result.Companion;
            m9975constructorimpl = Result.m9975constructorimpl(Integer.valueOf(Color.parseColor(str)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            m9975constructorimpl = Result.m9975constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9981isFailureimpl(m9975constructorimpl)) {
            m9975constructorimpl = null;
        }
        return (Integer) m9975constructorimpl;
    }

    public static final BankLotteryStreamPlatform resolveStreamPlatform(String str) {
        String str2;
        String obj = StringsKt.trim((CharSequence) str).toString();
        if (StringsKt.isBlank(obj)) {
            return null;
        }
        String host = Uri.parse(obj).getHost();
        if (host == null) {
            host = Uri.parse("https://" + obj).getHost();
        }
        if (host != null) {
            Locale US = Locale.US;
            Intrinsics.checkNotNullExpressionValue(US, "US");
            str2 = host.toLowerCase(US);
            Intrinsics.checkNotNullExpressionValue(str2, "toLowerCase(...)");
        } else {
            str2 = null;
        }
        if (str2 == null) {
            str2 = "";
        }
        if (matchesDomain(str2, "youtube.com") || matchesDomain(str2, "youtu.be")) {
            return BankLotteryStreamPlatform.YOUTUBE;
        }
        if (matchesDomain(str2, "vk.com") || matchesDomain(str2, "vkvideo.ru")) {
            return BankLotteryStreamPlatform.VK;
        }
        if (matchesDomain(str2, "twitch.tv")) {
            return BankLotteryStreamPlatform.TWITCH;
        }
        return null;
    }

    private static final boolean matchesDomain(String str, String str2) {
        return Intrinsics.areEqual(str, str2) || StringsKt.endsWith$default(str, new StringBuilder(".").append(str2).toString(), false, 2, (Object) null);
    }
}

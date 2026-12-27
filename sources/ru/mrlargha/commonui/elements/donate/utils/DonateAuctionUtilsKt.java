package ru.mrlargha.commonui.elements.donate.utils;

import android.content.Context;
import android.graphics.Color;
import android.widget.ImageView;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.miami.game.core.connection.resolver.FirebaseConfigHelper;
import com.squareup.picasso.Callback;
import com.squareup.picasso.Picasso;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import ru.mrlargha.commonui.R;
import ru.mrlargha.commonui.databinding.DonateAuctionChipBinding;
import ru.mrlargha.commonui.elements.donate.presentation.models.DonateAuctionCurrency;
import ru.mrlargha.commonui.elements.donate.presentation.models.DonateAuctionImage;
import ru.mrlargha.commonui.utils.PicassoLoadSafeKt;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
@Metadata(d1 = {"\u0000z\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0014\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007b\u0002\b\u0004\u001a\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b\u001a\u0016\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\b\u001a\u000e\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b\u001a\u0016\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b\u001a\u000e\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\b\u001a\u0012\u0010\u0012\u001a\u00020\u0013*\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016\u001a\u0014\u0010\u0017\u001a\u00020\u0018*\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0016H\u0002\u001a8\u0010\u001a\u001a\u00020\u0013*\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u00162\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00060\u001c2\u0006\u0010\u001d\u001a\u00020\u00012\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00130\u001fH\u0002\u001a*\u0010 \u001a\u00020\u0013*\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u00162\u0006\u0010!\u001a\u00020\u00012\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00130\u001fH\u0002\u001a\u000e\u0010#\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\b\u001a\u000e\u0010$\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\b\u001a\u001a\u0010&\u001a\u00020\u0013*\u00020'2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+\u001a\u0010\u0010-\u001a\u00020\u00012\u0006\u0010.\u001a\u00020\u0006H\u0002\u001a!\u0010/\u001a\u0002002\u0012\u00101\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000602\"\u00020\u0006H\u0002¢\u0006\u0002\u00103\u001a\u0010\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\u0006H\u0002\"\u000e\u0010,\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"auctionCurrencyIcon", "", FirebaseAnalytics.Param.CURRENCY, "Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionCurrency;", "Landroidx/annotation/DrawableRes;", "formatAuctionCountdown", "", "remainingMs", "", "formatAuctionStartCountdown", "context", "Landroid/content/Context;", "auctionServerNowMs", "serverOffsetMs", "auctionRemainingMs", "unix", "formatAuctionDate", "unixSeconds", "setAuctionLotImage", "", "Landroid/widget/ImageView;", "image", "Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionImage;", "isAuctionImageCurrent", "", "key", "loadAuctionChain", "urls", "", FirebaseAnalytics.Param.INDEX, "onExhausted", "Lkotlin/Function0;", "loadAuctionItemIcon", "itemId", "onMissing", "formatAuctionClock", "formatAuctionHourMinute", "timeMs", "applyStyle", "Lru/mrlargha/commonui/databinding/DonateAuctionChipBinding;", "style", "Lru/mrlargha/commonui/elements/donate/utils/DonateAuctionChipStyle;", "text", "", "SECONDS_PER_DAY", "color", "value", "colors", "", "values", "", "([Ljava/lang/String;)[I", "auctionMoscowFormat", "Ljava/text/SimpleDateFormat;", "pattern", "CommonUI"}, k = 2, mv = {2, 4, 0}, xi = 48)
public final class DonateAuctionUtilsKt {
    private static final long SECONDS_PER_DAY = 86400;

    @Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
    public static final class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DonateAuctionCurrency.values().length];
            try {
                iArr[DonateAuctionCurrency.AZ_COINS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DonateAuctionCurrency.RUB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final int auctionCurrencyIcon(DonateAuctionCurrency currency) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        int i = WhenMappings.$EnumSwitchMapping$0[currency.ordinal()];
        if (i != 1) {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            return R.drawable.donate_auction_ic_rub;
        }
        return R.drawable.ic_az_coins;
    }

    public static final String formatAuctionCountdown(long j) {
        long seconds = TimeUnit.MILLISECONDS.toSeconds(RangesKt.coerceAtLeast(j, 0L) + 999);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format(Locale.US, "%02d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(seconds / 3600), Long.valueOf((seconds % 3600) / 60), Long.valueOf(seconds % 60)}, 3));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    public static final String formatAuctionStartCountdown(Context context, long j) {
        Intrinsics.checkNotNullParameter(context, "context");
        long seconds = TimeUnit.MILLISECONDS.toSeconds(RangesKt.coerceAtLeast(j, 0L) + 999);
        long j2 = seconds / 86400;
        String formatAuctionCountdown = formatAuctionCountdown((seconds % 86400) * 1000);
        if (j2 > 0) {
            String string = context.getString(R.string.donate_auction_days_clock, Long.valueOf(j2), formatAuctionCountdown);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        return formatAuctionCountdown;
    }

    public static final long auctionServerNowMs(long j) {
        return System.currentTimeMillis() + j;
    }

    public static final long auctionRemainingMs(long j, long j2) {
        if (j <= 0) {
            return 0L;
        }
        return RangesKt.coerceAtLeast((j * 1000) - auctionServerNowMs(j2), 0L);
    }

    public static final String formatAuctionDate(long j) {
        if (j <= 0) {
            return "";
        }
        String format = auctionMoscowFormat("dd.MM HH:mm").format(new Date(j * 1000));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    public static final void setAuctionLotImage(final ImageView imageView, final DonateAuctionImage image) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        Intrinsics.checkNotNullParameter(image, "image");
        imageView.setTag(R.id.donate_auction_image_key, image);
        final String str = FirebaseConfigHelper.getProjectResourceUrl$default(FirebaseConfigHelper.INSTANCE, false, 1, null) + "assets/images/";
        List createListBuilder = CollectionsKt.createListBuilder();
        if (image.getImageId() > 0) {
            createListBuilder.add(str + "donate_auctions/" + image.getImageId() + ".webp");
        }
        if (image.getModel() > 0) {
            createListBuilder.add(str + "inventory/vehicles/512/" + image.getModel() + ".webp");
        }
        loadAuctionChain(imageView, image, CollectionsKt.build(createListBuilder), 0, new Function0() {
            @Override
            public final Object invoke() {
                return DonateAuctionUtilsKt.setAuctionLotImage$lambda$1(imageView, image, image, str);
            }
        });
    }

    static final Unit setAuctionLotImage$lambda$1(final ImageView imageView, final DonateAuctionImage donateAuctionImage, final DonateAuctionImage donateAuctionImage2, final String str) {
        loadAuctionItemIcon(imageView, donateAuctionImage, donateAuctionImage2.getItemId(), new Function0() {
            @Override
            public final Object invoke() {
                Unit auctionLotImage$lambda$1$0;
                auctionLotImage$lambda$1$0 = DonateAuctionUtilsKt.setAuctionLotImage$lambda$1$0(DonateAuctionImage.this, str, imageView, donateAuctionImage);
                return auctionLotImage$lambda$1$0;
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit setAuctionLotImage$lambda$1$0(DonateAuctionImage donateAuctionImage, String str, final ImageView imageView, DonateAuctionImage donateAuctionImage2) {
        List emptyList;
        if (donateAuctionImage.getItemId() > 0) {
            emptyList = CollectionsKt.listOf(str + "donate/128/" + donateAuctionImage.getItemId() + ".webp");
        } else {
            emptyList = CollectionsKt.emptyList();
        }
        loadAuctionChain(imageView, donateAuctionImage2, emptyList, 0, new Function0() {
            @Override
            public final Object invoke() {
                Unit auctionLotImage$lambda$1$0$0;
                auctionLotImage$lambda$1$0$0 = DonateAuctionUtilsKt.setAuctionLotImage$lambda$1$0$0(imageView);
                return auctionLotImage$lambda$1$0$0;
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit setAuctionLotImage$lambda$1$0$0(ImageView imageView) {
        imageView.setImageResource(R.drawable.donate_auction_gavel);
        return Unit.INSTANCE;
    }

    public static final boolean isAuctionImageCurrent(ImageView imageView, DonateAuctionImage donateAuctionImage) {
        return Intrinsics.areEqual(imageView.getTag(R.id.donate_auction_image_key), donateAuctionImage);
    }

    public static final void loadAuctionChain(final ImageView imageView, final DonateAuctionImage donateAuctionImage, final List<String> list, final int i, final Function0<Unit> function0) {
        if (isAuctionImageCurrent(imageView, donateAuctionImage)) {
            String str = (String) CollectionsKt.getOrNull(list, i);
            if (str == null) {
                function0.invoke();
                return;
            }
            Picasso picasso = Picasso.get();
            Intrinsics.checkNotNullExpressionValue(picasso, "get(...)");
            PicassoLoadSafeKt.loadSafe(picasso, str).noPlaceholder().into(imageView, new Callback() {
                @Override
                public void onSuccess() {
                }

                @Override
                public void onError(Exception exc) {
                    DonateAuctionUtilsKt.loadAuctionChain(imageView, donateAuctionImage, list, i + 1, function0);
                }
            });
        }
    }

    private static final void loadAuctionItemIcon(ImageView imageView, DonateAuctionImage donateAuctionImage, int i, Function0<Unit> function0) {
        if (i > 0) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new DonateAuctionUtilsKt$loadAuctionItemIcon$1(imageView, donateAuctionImage, function0, i, null), 3, null);
        } else {
            function0.invoke();
        }
    }

    public static final String formatAuctionClock(long j) {
        if (j <= 0) {
            return "";
        }
        String format = auctionMoscowFormat("HH:mm:ss").format(new Date(j * 1000));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    public static final String formatAuctionHourMinute(long j) {
        String format = auctionMoscowFormat("HH:mm").format(new Date(j));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    public static final void applyStyle(DonateAuctionChipBinding donateAuctionChipBinding, DonateAuctionChipStyle style, CharSequence text) {
        Intrinsics.checkNotNullParameter(donateAuctionChipBinding, "<this>");
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(text, "text");
        if (style.getBackground().length > 1) {
            CustomCardView root = donateAuctionChipBinding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            CustomCardView.setBackground$default(root, style.getBackground(), 90, null, 4, null);
        } else {
            donateAuctionChipBinding.getRoot().setBackground(ArraysKt.first(style.getBackground()));
        }
        donateAuctionChipBinding.getRoot().setBorder(style.getBorder());
        donateAuctionChipBinding.chipText.setTextColor(style.getTextColor());
        donateAuctionChipBinding.chipText.setText(text);
        CustomCardView chipDot = donateAuctionChipBinding.chipDot;
        Intrinsics.checkNotNullExpressionValue(chipDot, "chipDot");
        chipDot.setVisibility(style.getShowDot() ? 0 : 8);
        ImageView chipIcon = donateAuctionChipBinding.chipIcon;
        Intrinsics.checkNotNullExpressionValue(chipIcon, "chipIcon");
        chipIcon.setVisibility(style.getShowClock() ? 0 : 8);
        donateAuctionChipBinding.chipIcon.setColorFilter(style.getTextColor());
    }

    public static final int color(String str) {
        return Color.parseColor(str);
    }

    private static final SimpleDateFormat auctionMoscowFormat(String str) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, Locale.ROOT);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Europe/Moscow"));
        return simpleDateFormat;
    }

    public static final int[] colors(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(Integer.valueOf(Color.parseColor(str)));
        }
        return CollectionsKt.toIntArray(arrayList);
    }
}

package ru.mrlargha.feature.battlepassWinter2025;

import android.app.Activity;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.ConcatAdapter;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.arizonagames.feature.minigames.fishinggame.FishingGameProtocol;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.miami.game.core.connection.resolver.FirebaseConfigHelper;
import com.squareup.picasso.Picasso;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.metadata.internal.metadata.jvm.deserialization.JvmProtoBufUtil;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import ru.mrlargha.commonui.core.SAMPUIElement;
import ru.mrlargha.commonui.core.UIElementAbstractSpawner;
import ru.mrlargha.commonui.core.UIElementID;
import ru.mrlargha.commonui.core.cache.UIElementEvictionReason;
import ru.mrlargha.commonui.utils.CustomTextView;
import ru.mrlargha.commonui.utils.MapperKt;
import ru.mrlargha.commonui.utils.PicassoLoadSafeKt;
import ru.mrlargha.commonui.utils.StringKt;
import ru.mrlargha.commonui.utils.UtilsKt;
import ru.mrlargha.commonui.utils.ui.ArizonaRetrofit;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
import ru.mrlargha.feature.battlepassWinter2025.Winter2025BattlePassScreen;
import ru.mrlargha.feature.battlepassWinter2025.data.ActualTask;
import ru.mrlargha.feature.battlepassWinter2025.data.ArizonaBattlePassContract;
import ru.mrlargha.feature.battlepassWinter2025.data.ArizonaLeaderboardState;
import ru.mrlargha.feature.battlepassWinter2025.data.ArizonaSuperReward;
import ru.mrlargha.feature.battlepassWinter2025.data.AwardItemData;
import ru.mrlargha.feature.battlepassWinter2025.data.BattleCoinsMultiplier;
import ru.mrlargha.feature.battlepassWinter2025.data.BattlePassLevelSetData;
import ru.mrlargha.feature.battlepassWinter2025.data.BattlePassModelType;
import ru.mrlargha.feature.battlepassWinter2025.data.BattlePassOpenPage;
import ru.mrlargha.feature.battlepassWinter2025.data.BattlePassPremiumData;
import ru.mrlargha.feature.battlepassWinter2025.data.BattlePassRatingScope;
import ru.mrlargha.feature.battlepassWinter2025.data.BattlePassUpdateCoinsData;
import ru.mrlargha.feature.battlepassWinter2025.data.BpModalWindowModel;
import ru.mrlargha.feature.battlepassWinter2025.data.CategoryType;
import ru.mrlargha.feature.battlepassWinter2025.data.CommonTaskInfo;
import ru.mrlargha.feature.battlepassWinter2025.data.EventPreviewData;
import ru.mrlargha.feature.battlepassWinter2025.data.EventPreviewRewardData;
import ru.mrlargha.feature.battlepassWinter2025.data.MainBattlePassInfo;
import ru.mrlargha.feature.battlepassWinter2025.data.RewardGetRequest;
import ru.mrlargha.feature.battlepassWinter2025.data.RodinaGiftCheckResult;
import ru.mrlargha.feature.battlepassWinter2025.data.RodinaOpenPageData;
import ru.mrlargha.feature.battlepassWinter2025.data.RodinaPremiumScreenData;
import ru.mrlargha.feature.battlepassWinter2025.data.RodinaRatingHeader;
import ru.mrlargha.feature.battlepassWinter2025.data.RodinaRatingRows;
import ru.mrlargha.feature.battlepassWinter2025.data.RodinaSuperPrizeData;
import ru.mrlargha.feature.battlepassWinter2025.data.RouletteData;
import ru.mrlargha.feature.battlepassWinter2025.databinding.BpSeasonEndedBinding;
import ru.mrlargha.feature.battlepassWinter2025.databinding.WinterBattlepassConvertBattlecoinsLayoutBinding;
import ru.mrlargha.feature.battlepassWinter2025.databinding.WinterBattlepassLayoutBinding;
import ru.mrlargha.feature.battlepassWinter2025.databinding.WinterBattlepassLevelSetsLayoutBinding;
import ru.mrlargha.feature.battlepassWinter2025.databinding.WinterBattlepassLevelSetsLayoutMaximumBinding;
import ru.mrlargha.feature.battlepassWinter2025.databinding.WinterBattlepassPinkGiftDialogBinding;
import ru.mrlargha.feature.battlepassWinter2025.databinding.WinterBattlepassPinkPremiumLayoutBinding;
import ru.mrlargha.feature.battlepassWinter2025.databinding.WinterBattlepassRouletteLayoutBinding;
import ru.mrlargha.feature.battlepassWinter2025.databinding.WinterBattlepassRouletteOldPriseItemWelcomeBinding;
import ru.mrlargha.feature.battlepassWinter2025.databinding.WinterBattlepassWelcomeLayoutBinding;
import ru.mrlargha.feature.battlepassWinter2025.roulette.data.OldPrise;
import ru.mrlargha.feature.battlepassWinter2025.roulette.data.PossiblePrise;
import ru.mrlargha.feature.battlepassWinter2025.utils.ArizonaMissionEpochTracker;
import ru.mrlargha.feature.battlepassWinter2025.utils.ArizonaMissionTableKeys;
import ru.mrlargha.feature.battlepassWinter2025.utils.ArizonaMissionsState;
import ru.mrlargha.ui.kit.ParseColoredTextKt;
@Metadata(d1 = {"\u0000ê\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 ø\u00012\u00020\u0001:\u0006ø\u0001ù\u0001ú\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010)\u001a\u00020\t2\u0006\u0010*\u001a\u00020\u0005H\u0002J\u0010\u0010r\u001a\u00020s2\u0006\u0010t\u001a\u00020\u000bH\u0016J\b\u0010u\u001a\u00020sH\u0016J\b\u0010v\u001a\u00020sH\u0016J\u0010\u0010w\u001a\u00020s2\u0006\u0010x\u001a\u00020yH\u0016J\b\u0010z\u001a\u00020sH\u0002J\b\u0010{\u001a\u00020sH\u0002J\u0018\u0010|\u001a\u00020s2\u0006\u0010}\u001a\u00020\t2\u0006\u0010~\u001a\u00020\u0005H\u0016J\u001d\u0010\u007f\u001a\u00020s2\u0013\u0010\u0080\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050A0AH\u0002J\u001e\u0010\u0081\u0001\u001a\u00020s2\u0013\u0010\u0082\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050A0AH\u0002J\t\u0010\u0083\u0001\u001a\u00020sH\u0002J\t\u0010\u0084\u0001\u001a\u00020sH\u0002J\t\u0010\u0085\u0001\u001a\u00020sH\u0002J\t\u0010\u0086\u0001\u001a\u00020\u0005H\u0002J\t\u0010\u0087\u0001\u001a\u00020sH\u0002J\t\u0010\u0088\u0001\u001a\u00020sH\u0002J\t\u0010\u0089\u0001\u001a\u00020sH\u0002J\t\u0010\u008a\u0001\u001a\u00020sH\u0002J\u0012\u0010\u008b\u0001\u001a\u00020s2\u0007\u0010\u008c\u0001\u001a\u00020_H\u0002J\u0012\u0010\u008d\u0001\u001a\u00020s2\u0007\u0010\u008c\u0001\u001a\u00020_H\u0002J\t\u0010\u008e\u0001\u001a\u00020sH\u0002J\t\u0010\u008f\u0001\u001a\u00020sH\u0002J\u001c\u0010\u0090\u0001\u001a\u00020s2\b\u0010\u0091\u0001\u001a\u00030\u0092\u00012\u0007\u0010\u0093\u0001\u001a\u00020\u000bH\u0002J\t\u0010\u0094\u0001\u001a\u00020sH\u0002J\t\u0010\u0095\u0001\u001a\u00020sH\u0002J\t\u0010\u0096\u0001\u001a\u00020sH\u0002J\t\u0010\u0097\u0001\u001a\u00020sH\u0002J\t\u0010\u0098\u0001\u001a\u00020sH\u0002J\u0017\u0010\u0099\u0001\u001a\u00020s2\f\b\u0002\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u009b\u0001H\u0002J\t\u0010\u009c\u0001\u001a\u00020sH\u0002J\t\u0010\u009d\u0001\u001a\u00020sH\u0002J\t\u0010\u009e\u0001\u001a\u00020sH\u0002J\t\u0010\u009f\u0001\u001a\u00020sH\u0002J\t\u0010 \u0001\u001a\u00020sH\u0002J&\u0010¡\u0001\u001a\u00020s2\b\u0010¢\u0001\u001a\u00030£\u00012\u000b\b\u0002\u0010¤\u0001\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0003\u0010¥\u0001J\u0012\u0010¦\u0001\u001a\u00020s2\u0007\u0010§\u0001\u001a\u00020\tH\u0002J&\u0010¨\u0001\u001a\u00020s2\b\u0010©\u0001\u001a\u00030£\u00012\u000b\b\u0002\u0010¤\u0001\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0003\u0010¥\u0001J\u001d\u0010ª\u0001\u001a\u00020s2\u0007\u0010«\u0001\u001a\u00020\u000b2\t\b\u0002\u0010¬\u0001\u001a\u00020\u000bH\u0002J\t\u0010\u00ad\u0001\u001a\u00020sH\u0002J\t\u0010®\u0001\u001a\u00020sH\u0002J\u0013\u0010¯\u0001\u001a\u00020s2\b\u0010©\u0001\u001a\u00030£\u0001H\u0002J\u0017\u0010°\u0001\u001a\u00020s2\u0007\u0010±\u0001\u001a\u000209H\u0003b\u0003\b²\u0001J\t\u0010³\u0001\u001a\u00020sH\u0002J\u0012\u0010´\u0001\u001a\u00020s2\u0007\u0010µ\u0001\u001a\u00020\u000bH\u0002J\t\u0010¶\u0001\u001a\u00020sH\u0002J\u0013\u0010·\u0001\u001a\u00020\u000b2\b\u0010¢\u0001\u001a\u00030£\u0001H\u0002J\u001c\u0010¸\u0001\u001a\u00020s2\u0007\u0010©\u0001\u001a\u00020U2\b\u0010¢\u0001\u001a\u00030£\u0001H\u0002J\u001b\u0010¹\u0001\u001a\u00020s2\u0007\u0010©\u0001\u001a\u00020U2\u0007\u0010º\u0001\u001a\u00020\u0005H\u0002J\u0018\u0010»\u0001\u001a\u00020s2\b\u0010¼\u0001\u001a\u00030½\u0001H\u0003b\u0003\b²\u0001J\u0018\u0010¾\u0001\u001a\u00020s2\r\u0010¿\u0001\u001a\b\u0012\u0004\u0012\u00020U0AH\u0002J\u0017\u0010À\u0001\u001a\u00020s2\f\u0010}\u001a\b\u0012\u0004\u0012\u00020k0AH\u0002J\u0017\u0010Á\u0001\u001a\u00020s2\f\u0010}\u001a\b\u0012\u0004\u0012\u00020k0AH\u0002J\u0017\u0010Â\u0001\u001a\u00020s2\u0007\u0010Ã\u0001\u001a\u00020\u0005H\u0003b\u0003\b²\u0001J\u0012\u0010Ä\u0001\u001a\u00020s2\u0007\u0010Å\u0001\u001a\u00020\u0005H\u0002J\u0019\u0010Æ\u0001\u001a\u00020s2\t\b\u0002\u0010Ç\u0001\u001a\u00020\u000bH\u0003b\u0003\b²\u0001J$\u0010È\u0001\u001a\u00020s2\u0019\u0010É\u0001\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020C0B0AH\u0002J\t\u0010Ê\u0001\u001a\u00020sH\u0002J\t\u0010Ë\u0001\u001a\u00020sH\u0002J\u001b\u0010Ì\u0001\u001a\u00020s2\u0007\u0010Í\u0001\u001a\u00020\u000b2\u0007\u0010º\u0001\u001a\u00020\u0005H\u0002J$\u0010Î\u0001\u001a\u00020s2\u0007\u0010Ï\u0001\u001a\u00020\u00152\u0007\u0010º\u0001\u001a\u00020\u00052\u0007\u0010Í\u0001\u001a\u00020\u000bH\u0002J\u0012\u0010Ð\u0001\u001a\u00020s2\u0007\u0010Ñ\u0001\u001a\u00020\tH\u0002J\u0019\u0010Ò\u0001\u001a\u00020s2\u000e\u0010Ó\u0001\u001a\t\u0012\u0005\u0012\u00030Ô\u00010AH\u0002J\u0019\u0010Õ\u0001\u001a\u00020\u000b2\u0006\u0010}\u001a\u00020\t2\u0006\u0010~\u001a\u00020\u0005H\u0002J\u0019\u0010Ö\u0001\u001a\u00020\u000b2\u0006\u0010}\u001a\u00020\t2\u0006\u0010~\u001a\u00020\u0005H\u0002J\u0013\u0010×\u0001\u001a\u00020s2\b\u0010Ø\u0001\u001a\u00030Ù\u0001H\u0002J\u001c\u0010Ú\u0001\u001a\u00020s2\u0007\u0010Ï\u0001\u001a\u00020\u00152\b\u0010Û\u0001\u001a\u00030Ü\u0001H\u0002J\t\u0010Ý\u0001\u001a\u00020sH\u0002J\t\u0010Þ\u0001\u001a\u00020sH\u0002J\t\u0010ß\u0001\u001a\u00020sH\u0002J#\u0010à\u0001\u001a\u00020s2\b\u0010á\u0001\u001a\u00030â\u00012\u0007\u0010ã\u0001\u001a\u00020\tH\u0082@¢\u0006\u0003\u0010ä\u0001J\u0013\u0010å\u0001\u001a\u00020s2\b\u0010æ\u0001\u001a\u00030ç\u0001H\u0002J\t\u0010è\u0001\u001a\u00020\tH\u0002J\u001f\u0010é\u0001\u001a\u00020s2\b\u0010ê\u0001\u001a\u00030ë\u00012\n\u0010ì\u0001\u001a\u0005\u0018\u00010í\u0001H\u0002J;\u0010î\u0001\u001a\u00020s2\b\u0010á\u0001\u001a\u00030â\u00012\u0007\u0010ï\u0001\u001a\u00020\t2\t\u0010ð\u0001\u001a\u0004\u0018\u00010\t2\u0007\u0010ñ\u0001\u001a\u00020\u00052\t\b\u0002\u0010ò\u0001\u001a\u00020\u000bH\u0002J\u0017\u0010ó\u0001\u001a\u0004\u0018\u00010\u0005*\u0004\u0018\u00010\tH\u0002¢\u0006\u0003\u0010ô\u0001J\u0012\u0010õ\u0001\u001a\u00020s2\u0007\u0010æ\u0001\u001a\u000204H\u0002J\t\u0010ö\u0001\u001a\u00020sH\u0002J\t\u0010÷\u0001\u001a\u00020sH\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u001c\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001d\u0010\u001eR\u000e\u0010!\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u00101\u001a\u0004\u0018\u000102X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00103\u001a\u0004\u0018\u000104X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u000207X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u00108\u001a\u0004\u0018\u000109X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020;X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010<\u001a\u0004\u0018\u00010=X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020?X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010@\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020C0B0AX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010D\u001a\b\u0012\u0004\u0012\u00020E0AX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010H\u001a\u0004\u0018\u00010I8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bL\u0010 \u001a\u0004\bJ\u0010KR\u001c\u0010M\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0005\u0018\u00010BX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010N\u001a\u0004\u0018\u000102X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020QX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010R\u001a\b\u0012\u0004\u0012\u00020C0AX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010S\u001a\b\u0012\u0004\u0012\u00020C0AX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010T\u001a\b\u0012\u0004\u0012\u00020U0AX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010V\u001a\b\u0012\u0004\u0012\u00020U0AX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010W\u001a\u00020X¢\u0006\b\n\u0000\u001a\u0004\bY\u0010ZR\u000e\u0010[\u001a\u00020\\X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u00020_X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010`\u001a\u00020aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010b\u001a\u00020cX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010d\u001a\u0004\u0018\u00010eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010f\u001a\u0004\u0018\u00010gX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010h\u001a\u0004\u0018\u00010iX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010j\u001a\b\u0012\u0004\u0012\u00020k0AX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010l\u001a\b\u0012\u0004\u0012\u00020k0AX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010m\u001a\u00020nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010o\u001a\u00020pX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010q\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006û\u0001"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/Winter2025BattlePassScreen;", "Lru/mrlargha/commonui/core/SAMPUIElement;", "targetActivity", "Landroid/app/Activity;", "backendID", "", "<init>", "(Landroid/app/Activity;I)V", "azCoinsLink", "", "supportsBattlePassCurrency", "", "visualSkin", "Lru/mrlargha/feature/battlepassWinter2025/BattlePassVisualSkin;", "isWildNight", "wildNightCoins", "visualContext", "Landroid/view/ContextThemeWrapper;", "battlePassUi", "Lru/mrlargha/feature/battlepassWinter2025/BattlePassUi;", "layout", "Landroid/view/View;", "battlePassBinding", "Lru/mrlargha/feature/battlepassWinter2025/databinding/WinterBattlepassLayoutBinding;", "colorMaxProgress", "colorText", "whiteColor", "taskProgressColor", "taskProgressTextColor", "getTaskProgressTextColor", "()I", "taskProgressTextColor$delegate", "Lkotlin/Lazy;", "navigationActiveTextColor", "navigationInactiveTextColor", "navigationSelectedBackgroundColor", "premiumTaskLockBgStartColor", "premiumTaskLockBgEndColor", "premiumTaskLockGradientAngle", "levelSetBuyText", "levelSetUnavailableText", "colorHex", "colorRes", "commonTasksAdapter", "Lru/mrlargha/feature/battlepassWinter2025/CommonTasksAdapter;", "rewardsTasksAdapter", "Lru/mrlargha/feature/battlepassWinter2025/RewardsTasksAdapter;", "levelItemsAdapter", "Lru/mrlargha/feature/battlepassWinter2025/LevelItemsAdapter;", "hintPopup", "Landroid/widget/PopupWindow;", "currentModal", "Lru/mrlargha/feature/battlepassWinter2025/data/BpModalWindowModel;", "pendingLevelListScroll", "superPrizeAdapter", "Lru/mrlargha/feature/battlepassWinter2025/BattlePassSuperPrizeAdapter;", "battlePassInfo", "Lru/mrlargha/feature/battlepassWinter2025/data/MainBattlePassInfo;", "wildNightScope", "Lkotlinx/coroutines/CoroutineScope;", "wildNightAwardsJob", "Lkotlinx/coroutines/Job;", "wildNightAwardsGeneration", "", "wildNightAwards", "", "Lkotlin/Pair;", "Lru/mrlargha/feature/battlepassWinter2025/data/AwardItemData;", "wildNightSuperRewards", "Lru/mrlargha/feature/battlepassWinter2025/data/ArizonaSuperReward;", "wildNightScrollPending", "wildNightVisible", "wildNightLeaderboard", "Lru/mrlargha/feature/battlepassWinter2025/ArizonaBattlePassLeaderboardController;", "getWildNightLeaderboard", "()Lru/mrlargha/feature/battlepassWinter2025/ArizonaBattlePassLeaderboardController;", "wildNightLeaderboard$delegate", "pendingPremiumRewardDescription", "premiumRewardDescriptionPopup", "startBattleCoinNumbCurse", "selectedBattleCoinMultiplier", "Lru/mrlargha/feature/battlepassWinter2025/data/BattleCoinsMultiplier;", "_bpUsualData", "_bpPremData", "_taskUsualData", "Lru/mrlargha/feature/battlepassWinter2025/data/CommonTaskInfo;", "_taskPremData", "client", "Lru/mrlargha/commonui/utils/ui/ArizonaRetrofit;", "getClient", "()Lru/mrlargha/commonui/utils/ui/ArizonaRetrofit;", "api", "Lru/mrlargha/feature/battlepassWinter2025/WinterBattlePassApi;", "isRouletteOpen", "currentNavItem", "Lru/mrlargha/feature/battlepassWinter2025/Winter2025BattlePassScreen$NavItems;", "rouletteController", "Lru/mrlargha/feature/battlepassWinter2025/BattlePassRouletteController;", "purchaseController", "Lru/mrlargha/feature/battlepassWinter2025/BattlePassPurchaseController;", "rodinaGiftDialog", "Lru/mrlargha/feature/battlepassWinter2025/RodinaGiftDialog;", "rodinaPremiumPage", "Lru/mrlargha/feature/battlepassWinter2025/RodinaPremiumPage;", "wildNightPurchase", "Lru/mrlargha/feature/battlepassWinter2025/ArizonaBattlePassPurchaseController;", "_usualTasks", "Lru/mrlargha/feature/battlepassWinter2025/data/ActualTask;", "_premTasks", "arizonaMissionsState", "Lru/mrlargha/feature/battlepassWinter2025/utils/ArizonaMissionsState;", "arizonaMissionEpochTracker", "Lru/mrlargha/feature/battlepassWinter2025/utils/ArizonaMissionEpochTracker;", "project", "setVisibility", "", "visible", "onEnterHiddenCache", "onLeaveHiddenCache", "onRemovedFromStore", "reason", "Lru/mrlargha/commonui/core/cache/UIElementEvictionReason;", "stopWildNightWork", "resumeWildNightWork", "onBackendMessageHandled", "data", "subId", "updateBpAwards", "awardsStatusList", "updateWildNightAwards", "statuses", "setupWildNight", "renderWildNightLevels", "setupConvertBattleCoinsPage", "getChosenMultiplier", "updateUiBySelectedMultiplier", "setupMainPageInfo", "setupNavigation", "openAzCoinsPurchase", "openPageFromUser", "navItem", "clickButtonMenuNavigation", "hideAllPages", "resetNavigationAlpha", "applyNavigationState", FishingGameProtocol.CATCH_TYPE_ITEM, "Lru/mrlargha/feature/battlepassWinter2025/BattlePassNavigationItemViews;", "selected", "refreshChromeVisibility", "showMainPage", "showTasksPage", "showRatingPage", "openWildNightSecretRewards", "openRatingPage", "scope", "Lru/mrlargha/feature/battlepassWinter2025/data/BattlePassRatingScope;", "showRoulettePage", "showLevelSetsPage", "showBuyPremiumPage", "showConvertBattleCoinsPage", "setupCommonTasksInfo", "selectTaskCategory", "categoryType", "Lru/mrlargha/feature/battlepassWinter2025/data/CategoryType;", "preferredTaskId", "(Lru/mrlargha/feature/battlepassWinter2025/data/CategoryType;Ljava/lang/Integer;)V", "openBackendRequestedPage", "payload", "filterListForSelectedTask", "task", "applyTasksListVisibility", "isEmpty", "isLoading", "showTasksEmptySafeState", "showTasksLoadingState", "updateTaskCategoryTheme", "updateMainPageInfo", "info", "Landroidx/annotation/MainThread;", "updateLevelInfoOnPages", "setPremiumTaskLockVisible", "isVisible", "showPremiumTaskLockFallback", "updatePremiumTaskLock", "showSelectedTask", "showTaskInfo", "position", "updateCoins", "coinsData", "Lru/mrlargha/feature/battlepassWinter2025/data/BattlePassUpdateCoinsData;", "updateCommonTaskItems", "commonTasks", "updateTasks", "updateArizonaTasksProgress", "ensureArizonaMissionsForPremium", ArizonaBattlePassContract.PAGE_PREMIUM, "loadArizonaMissionTable", "tier", "publishArizonaMissionsToUi", "preserveSelection", "updateLevelItems", "pairList", "scrollLevelListToCurrentLevel", "updateLogo", "onClaimItem", "isPremium", "requestRewardDescription", "anchor", "showPremiumRewardDescription", "description", "updateBattlePassPremium", "premiumList", "Lru/mrlargha/feature/battlepassWinter2025/data/BattlePassPremiumData;", "handleWildNightMessage", "handleRodinaContractMessage", "openRodinaPage", "request", "Lru/mrlargha/feature/battlepassWinter2025/data/RodinaOpenPageData;", "showHint", "text", "", "dismissPremiumRewardDescription", "onQuality", "setWelcomeScreen", "loadWelcomePrize", "view", "Landroid/widget/ImageView;", "name", "(Landroid/widget/ImageView;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "showEventPreview", CommonUrlParts.MODEL, "Lru/mrlargha/feature/battlepassWinter2025/data/EventPreviewData;", "seasonDaysText", "bindEventPreviewReward", "binding", "Lru/mrlargha/feature/battlepassWinter2025/databinding/WinterBattlepassRouletteOldPriseItemWelcomeBinding;", "reward", "Lru/mrlargha/feature/battlepassWinter2025/data/EventPreviewRewardData;", "loadEventPreviewImage", "folder", "resource", "fallback", "centerCrop", "toColorOrNull", "(Ljava/lang/String;)Ljava/lang/Integer;", "openModalWindow", "closeModalWindow", "setupListeners", "Companion", "Spawner", "NavItems", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class Winter2025BattlePassScreen extends SAMPUIElement {
    @Deprecated
    public static final int ARIZONA_MISSION_LOAD_ATTEMPTS = 3;
    @Deprecated
    public static final long ARIZONA_MISSION_RETRY_DELAY_MS = 1000;
    @Deprecated
    public static final int ARIZONA_REFRESH_TASKS_SUB_ID = 25;
    @Deprecated
    public static final int ARIZONA_WELCOME_CTA_SUB_ID = 24;
    @Deprecated
    public static final float CLAIM_BUTTON_DISABLED_ALPHA = 0.5f;
    private static final Companion Companion = new Companion(null);
    @Deprecated
    public static final String EVENT_PREVIEW_BACKGROUND_PATH = "systems/event_preview/background";
    @Deprecated
    public static final String EVENT_PREVIEW_LOGO_PATH = "systems/event_preview/logo";
    @Deprecated
    public static final String EVENT_PREVIEW_PRIZE_PATH = "systems/event_preview/prize";
    @Deprecated
    public static final int EVENT_PREVIEW_RARITY_ALPHA = 128;
    @Deprecated
    public static final int MODAL_ACTION_OPEN_PREMIUM = 1;
    @Deprecated
    public static final long SECONDS_IN_DAY = 86400;
    @Deprecated
    public static final long SNOW_FRONTIER_END_SECONDS = 1803848400;
    private List<AwardItemData> _bpPremData;
    private List<AwardItemData> _bpUsualData;
    private List<ActualTask> _premTasks;
    private List<CommonTaskInfo> _taskPremData;
    private List<CommonTaskInfo> _taskUsualData;
    private List<ActualTask> _usualTasks;
    private final WinterBattlePassApi api;
    private final ArizonaMissionEpochTracker arizonaMissionEpochTracker;
    private final ArizonaMissionsState arizonaMissionsState;
    private final String azCoinsLink;
    private final WinterBattlepassLayoutBinding battlePassBinding;
    private MainBattlePassInfo battlePassInfo;
    private final BattlePassUi battlePassUi;
    private final ArizonaRetrofit client;
    private final int colorMaxProgress;
    private final int colorText;
    private final CommonTasksAdapter commonTasksAdapter;
    private BpModalWindowModel currentModal;
    private NavItems currentNavItem;
    private PopupWindow hintPopup;
    private boolean isRouletteOpen;
    private final boolean isWildNight;
    private final View layout;
    private final LevelItemsAdapter levelItemsAdapter;
    private final String levelSetBuyText;
    private final String levelSetUnavailableText;
    private final int navigationActiveTextColor;
    private final int navigationInactiveTextColor;
    private final int navigationSelectedBackgroundColor;
    private boolean pendingLevelListScroll;
    private Pair<? extends View, Integer> pendingPremiumRewardDescription;
    private PopupWindow premiumRewardDescriptionPopup;
    private final int premiumTaskLockBgEndColor;
    private final int premiumTaskLockBgStartColor;
    private final int premiumTaskLockGradientAngle;
    private final String project;
    private final BattlePassPurchaseController purchaseController;
    private final RewardsTasksAdapter rewardsTasksAdapter;
    private final RodinaGiftDialog rodinaGiftDialog;
    private final RodinaPremiumPage rodinaPremiumPage;
    private final BattlePassRouletteController rouletteController;
    private BattleCoinsMultiplier selectedBattleCoinMultiplier;
    private final int startBattleCoinNumbCurse;
    private final BattlePassSuperPrizeAdapter superPrizeAdapter;
    private final boolean supportsBattlePassCurrency;
    private final int taskProgressColor;
    private final Lazy taskProgressTextColor$delegate;
    private final ContextThemeWrapper visualContext;
    private final BattlePassVisualSkin visualSkin;
    private final int whiteColor;
    private List<Pair<AwardItemData, AwardItemData>> wildNightAwards;
    private long wildNightAwardsGeneration;
    private Job wildNightAwardsJob;
    private final boolean wildNightCoins;
    private final Lazy wildNightLeaderboard$delegate;
    private final ArizonaBattlePassPurchaseController wildNightPurchase;
    private final CoroutineScope wildNightScope;
    private boolean wildNightScrollPending;
    private List<ArizonaSuperReward> wildNightSuperRewards;
    private boolean wildNightVisible;

    @Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
    public static final class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;
        public static final int[] $EnumSwitchMapping$1;
        public static final int[] $EnumSwitchMapping$2;
        public static final int[] $EnumSwitchMapping$3;

        static {
            int[] iArr = new int[BattlePassModelType.values().length];
            try {
                iArr[BattlePassModelType.MainBattlePass.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BattlePassModelType.LevelItems.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BattlePassModelType.CommonTasks.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[BattlePassModelType.BattlePassLevelSets.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[BattlePassModelType.BuyPremiumTypes.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[BattlePassModelType.UpdateCoins.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[BattlePassModelType.InitRoulette.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[BattlePassModelType.RoulettePossiblePrises.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[BattlePassModelType.RoulettePrises.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[BattlePassModelType.OldPrises.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[BattlePassModelType.Welcome.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[BattlePassModelType.ArizonaWelcome.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[BattlePassModelType.PremiumRewardDescription.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[BattlePassModelType.EventPreview.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[BattlePassModelType.OpenPage.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[BattlePassModelType.ModalWindow.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[BattlePassModelType.BlockTimer.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[BattleCoinsMultiplier.values().length];
            try {
                iArr2[BattleCoinsMultiplier.X10.ordinal()] = 1;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr2[BattleCoinsMultiplier.X100.ordinal()] = 2;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr2[BattleCoinsMultiplier.X1000.ordinal()] = 3;
            } catch (NoSuchFieldError unused20) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[NavItems.values().length];
            try {
                iArr3[NavItems.BUY_PREMIUM.ordinal()] = 1;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr3[NavItems.TASKS_PAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr3[NavItems.LEVEL_SETS.ordinal()] = 3;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr3[NavItems.MAIN_PAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr3[NavItems.RATING_PAGE.ordinal()] = 5;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr3[NavItems.ROULETTE_PAGE.ordinal()] = 6;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr3[NavItems.DONATE_PAGE.ordinal()] = 7;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr3[NavItems.CONVERT_BATTLE_COINS.ordinal()] = 8;
            } catch (NoSuchFieldError unused28) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[BattlePassOpenPage.values().length];
            try {
                iArr4[BattlePassOpenPage.Levels.ordinal()] = 1;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr4[BattlePassOpenPage.Tasks.ordinal()] = 2;
            } catch (NoSuchFieldError unused30) {
            }
            $EnumSwitchMapping$3 = iArr4;
        }
    }

    static final void _init_$lambda$0(View view) {
    }

    public static final void setWelcomeScreen$lambda$0$0(View view) {
    }

    public static final void setupListeners$lambda$0$2(View view) {
    }

    public static final void showEventPreview$lambda$0$0(View view) {
    }

    public Winter2025BattlePassScreen(final Activity targetActivity, final int i) {
        super(targetActivity, i);
        String str;
        Integer valueOf;
        Intrinsics.checkNotNullParameter(targetActivity, "targetActivity");
        if (UtilsKt.isArizonaType()) {
            str = "https://arizona-rp.com/shop";
        } else {
            str = "https://rodina-rp.com/shop";
        }
        this.azCoinsLink = str;
        BattlePassVisualSkin resolve$default = BattlePassVisualSkinResolver.resolve$default(BattlePassVisualSkinResolver.INSTANCE, UtilsKt.isArizonaType(), UtilsKt.isBrazilType(), false, 4, null);
        this.visualSkin = resolve$default;
        boolean z = resolve$default == BattlePassVisualSkin.WILD_NIGHT;
        this.isWildNight = z;
        this.wildNightCoins = z;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(targetActivity, resolve$default.getThemeOverlay());
        this.visualContext = contextThemeWrapper;
        BattlePassUiFactory battlePassUiFactory = BattlePassUiFactory.INSTANCE;
        LayoutInflater cloneInContext = targetActivity.getLayoutInflater().cloneInContext(contextThemeWrapper);
        Intrinsics.checkNotNullExpressionValue(cloneInContext, "cloneInContext(...)");
        BattlePassUi create = battlePassUiFactory.create(cloneInContext, contextThemeWrapper, resolve$default);
        this.battlePassUi = create;
        View host = create.getHost();
        this.layout = host;
        WinterBattlepassLayoutBinding binding = create.getBinding();
        this.battlePassBinding = binding;
        int resolveBattlePassColor = BattlePassVisualSkinKt.resolveBattlePassColor(contextThemeWrapper, R.attr.winterBpTaskProgressDone, R.color.winter_bp_task_progress_done);
        this.colorMaxProgress = resolveBattlePassColor;
        int resolveBattlePassColor2 = BattlePassVisualSkinKt.resolveBattlePassColor(contextThemeWrapper, R.attr.winterBpSelectedText, R.color.winter_bp_selected_text);
        this.colorText = resolveBattlePassColor2;
        int color = ContextCompat.getColor(contextThemeWrapper, R.color.winter_bp_white);
        this.whiteColor = color;
        this.taskProgressColor = BattlePassVisualSkinKt.resolveBattlePassColor(contextThemeWrapper, R.attr.winterBpTaskSurfaceTrack, R.color.winter_bp_white);
        this.taskProgressTextColor$delegate = LazyKt.lazy(new Function0() {
            @Override
            public final Object invoke() {
                int currentTextColor;
                currentTextColor = Winter2025BattlePassScreen.this.battlePassUi.getTasksPage().getProgressCountText().getCurrentTextColor();
                return Integer.valueOf(currentTextColor);
            }
        });
        this.navigationActiveTextColor = BattlePassVisualSkinKt.resolveBattlePassColor(contextThemeWrapper, R.attr.winterBpNavActiveText, R.color.winter_bp_white);
        this.navigationInactiveTextColor = BattlePassVisualSkinKt.resolveBattlePassColor(contextThemeWrapper, R.attr.winterBpNavInactiveText, R.color.winter_bp_white);
        this.navigationSelectedBackgroundColor = BattlePassVisualSkinKt.resolveBattlePassColor(contextThemeWrapper, R.attr.winterBpNavSelectedBg, 17170445);
        this.premiumTaskLockBgStartColor = BattlePassVisualSkinKt.resolveBattlePassColor(contextThemeWrapper, R.attr.winterBpTaskLockStart, R.color.winter_bp_task_lock_gradient_start);
        this.premiumTaskLockBgEndColor = BattlePassVisualSkinKt.resolveBattlePassColor(contextThemeWrapper, R.attr.winterBpTaskLockEnd, R.color.winter_bp_task_lock_gradient_end);
        this.premiumTaskLockGradientAngle = 90;
        String string = targetActivity.getString(R.string.battlepass_buy);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.levelSetBuyText = string;
        String string2 = targetActivity.getString(R.string.battlepass_unavailable);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this.levelSetUnavailableText = string2;
        this.commonTasksAdapter = new CommonTasksAdapter(UtilsKt.isArizonaType(), resolveBattlePassColor, create.getItemLayouts().getCommonTaskItem(), new Function2() {
            @Override
            public final Object invoke(Object obj, Object obj2) {
                return Winter2025BattlePassScreen.commonTasksAdapter$lambda$0(Winter2025BattlePassScreen.this, (CommonTaskInfo) obj, ((Integer) obj2).intValue());
            }
        });
        this.rewardsTasksAdapter = new RewardsTasksAdapter(create.getItemLayouts().getTaskRewardItem(), UtilsKt.isArizonaType(), new Function0() {
            @Override
            public final Object invoke() {
                String trimEnd;
                trimEnd = StringsKt.trimEnd(FirebaseConfigHelper.getProjectResourceUrl$default(FirebaseConfigHelper.INSTANCE, false, 1, null), '/');
                return trimEnd;
            }
        });
        int levelItem = create.getItemLayouts().getLevelItem();
        Function0 function0 = new Function0() {
            @Override
            public final Object invoke() {
                return Winter2025BattlePassScreen.levelItemsAdapter$lambda$0(Winter2025BattlePassScreen.this);
            }
        };
        Function0 function02 = new Function0() {
            @Override
            public final Object invoke() {
                return Winter2025BattlePassScreen.levelItemsAdapter$lambda$1(Winter2025BattlePassScreen.this);
            }
        };
        Function2 function2 = new Function2() {
            @Override
            public final Object invoke(Object obj, Object obj2) {
                return Winter2025BattlePassScreen.levelItemsAdapter$lambda$2(Winter2025BattlePassScreen.this, ((Boolean) obj).booleanValue(), ((Integer) obj2).intValue());
            }
        };
        Winter2025BattlePassScreen$levelItemsAdapter$4 winter2025BattlePassScreen$levelItemsAdapter$4 = new Winter2025BattlePassScreen$levelItemsAdapter$4(this);
        Function0 function03 = new Function0() {
            @Override
            public final Object invoke() {
                return Winter2025BattlePassScreen.levelItemsAdapter$lambda$3(Winter2025BattlePassScreen.this);
            }
        };
        boolean z2 = !UtilsKt.isArizonaType() || z;
        if (z) {
            valueOf = Integer.valueOf(R.drawable.wild_night_card_premium);
        } else {
            valueOf = !UtilsKt.isArizonaType() ? Integer.valueOf(R.drawable.bp_rodina_premium_texture) : null;
        }
        Integer valueOf2 = Integer.valueOf(R.drawable.wild_night_card_regular);
        valueOf2.intValue();
        valueOf2 = z ? valueOf2 : null;
        boolean isArizonaType = UtilsKt.isArizonaType();
        Function1 function1 = new Function1() {
            @Override
            public final Object invoke(Object obj) {
                return Winter2025BattlePassScreen.levelItemsAdapter$lambda$5(Winter2025BattlePassScreen.this, targetActivity, (View) obj);
            }
        };
        ((Number) 90).intValue();
        boolean z3 = z;
        this.levelItemsAdapter = new LevelItemsAdapter(levelItem, function0, function02, function2, winter2025BattlePassScreen$levelItemsAdapter$4, function03, z2, valueOf, valueOf2, isArizonaType, function1, z3, z ? 90 : null);
        this.pendingLevelListScroll = true;
        this.superPrizeAdapter = new BattlePassSuperPrizeAdapter(new Function1() {
            @Override
            public final Object invoke(Object obj) {
                return Winter2025BattlePassScreen.superPrizeAdapter$lambda$0(Winter2025BattlePassScreen.this, ((Integer) obj).intValue());
            }
        }, new Function0() {
            @Override
            public final Object invoke() {
                return Winter2025BattlePassScreen.superPrizeAdapter$lambda$1(Winter2025BattlePassScreen.this);
            }
        }, new Winter2025BattlePassScreen$superPrizeAdapter$3(this));
        this.wildNightScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain().getImmediate()));
        this.wildNightAwards = CollectionsKt.emptyList();
        this.wildNightSuperRewards = CollectionsKt.emptyList();
        this.wildNightScrollPending = true;
        this.wildNightLeaderboard$delegate = LazyKt.lazy(new Function0() {
            @Override
            public final Object invoke() {
                return Winter2025BattlePassScreen.wildNightLeaderboard_delegate$lambda$0(Winter2025BattlePassScreen.this, targetActivity, i);
            }
        });
        this.startBattleCoinNumbCurse = 250;
        this.selectedBattleCoinMultiplier = BattleCoinsMultiplier.X1000;
        this._bpUsualData = CollectionsKt.emptyList();
        this._bpPremData = CollectionsKt.emptyList();
        this._taskUsualData = CollectionsKt.emptyList();
        this._taskPremData = CollectionsKt.emptyList();
        ArizonaRetrofit arizonaRetrofit = new ArizonaRetrofit(targetActivity, i);
        this.client = arizonaRetrofit;
        this.api = (WinterBattlePassApi) ArizonaRetrofit.create$default(arizonaRetrofit, WinterBattlePassApi.class, false, null, null, 14, null);
        this.currentNavItem = NavItems.MAIN_PAGE;
        this.rouletteController = new BattlePassRouletteController(binding, UtilsKt.isArizonaType(), resolveBattlePassColor2, color, new Function2() {
            @Override
            public final Object invoke(Object obj, Object obj2) {
                return Winter2025BattlePassScreen.rouletteController$lambda$0(Winter2025BattlePassScreen.this, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
            }
        }, new Function1() {
            @Override
            public final Object invoke(Object obj) {
                return Winter2025BattlePassScreen.rouletteController$lambda$1(Winter2025BattlePassScreen.this, ((Boolean) obj).booleanValue());
            }
        });
        BattlePassPurchaseController battlePassPurchaseController = new BattlePassPurchaseController(targetActivity, binding, create.getMainPage().getPremiumAction(), arizonaRetrofit.getScope(), UtilsKt.isArizonaType(), string, string2, new Function2() {
            @Override
            public final Object invoke(Object obj, Object obj2) {
                return Winter2025BattlePassScreen.purchaseController$lambda$0(Winter2025BattlePassScreen.this, (ImageView) obj, (String) obj2);
            }
        }, new Function2() {
            @Override
            public final Object invoke(Object obj, Object obj2) {
                return Winter2025BattlePassScreen.purchaseController$lambda$1(Winter2025BattlePassScreen.this, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
            }
        });
        this.purchaseController = battlePassPurchaseController;
        WinterBattlepassPinkGiftDialogBinding moNgetGiftDialogBinding = create.moNgetGiftDialogBinding();
        this.rodinaGiftDialog = moNgetGiftDialogBinding != null ? new RodinaGiftDialog(moNgetGiftDialogBinding, new Function3() {
            @Override
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit rodinaGiftDialog$lambda$0$0;
                rodinaGiftDialog$lambda$0$0 = Winter2025BattlePassScreen.rodinaGiftDialog$lambda$0$0(Winter2025BattlePassScreen.this, ((Integer) obj).intValue(), ((Integer) obj2).intValue(), (String) obj3);
                return rodinaGiftDialog$lambda$0$0;
            }
        }) : null;
        WinterBattlepassPinkPremiumLayoutBinding moNgetPremiumPageBinding = create.moNgetPremiumPageBinding();
        this.rodinaPremiumPage = moNgetPremiumPageBinding != null ? new RodinaPremiumPage(moNgetPremiumPageBinding, new Function2() {
            @Override
            public final Object invoke(Object obj, Object obj2) {
                Unit rodinaPremiumPage$lambda$0$0;
                rodinaPremiumPage$lambda$0$0 = Winter2025BattlePassScreen.rodinaPremiumPage$lambda$0$0(Winter2025BattlePassScreen.this, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
                return rodinaPremiumPage$lambda$0$0;
            }
        }, new Winter2025BattlePassScreen$rodinaPremiumPage$1$2(this), new Function2() {
            @Override
            public final Object invoke(Object obj, Object obj2) {
                Unit rodinaPremiumPage$lambda$0$1;
                rodinaPremiumPage$lambda$0$1 = Winter2025BattlePassScreen.rodinaPremiumPage$lambda$0$1(Winter2025BattlePassScreen.this, ((Integer) obj).intValue(), (RodinaPremiumScreenData) obj2);
                return rodinaPremiumPage$lambda$0$1;
            }
        }) : null;
        WildNightBattlePassViews wildNight = create.getWildNight();
        this.wildNightPurchase = wildNight != null ? new ArizonaBattlePassPurchaseController(wildNight, new Function3() {
            @Override
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit wildNightPurchase$lambda$0$0;
                wildNightPurchase$lambda$0$0 = Winter2025BattlePassScreen.wildNightPurchase$lambda$0$0(Winter2025BattlePassScreen.this, ((Integer) obj).intValue(), ((Integer) obj2).intValue(), (String) obj3);
                return wildNightPurchase$lambda$0$0;
            }
        }, new Function0() {
            @Override
            public final Object invoke() {
                Unit wildNightPurchase$lambda$0$1;
                wildNightPurchase$lambda$0$1 = Winter2025BattlePassScreen.wildNightPurchase$lambda$0$1(Winter2025BattlePassScreen.this);
                return wildNightPurchase$lambda$0$1;
            }
        }, new Winter2025BattlePassScreen$wildNightPurchase$1$3(this)) : null;
        this._usualTasks = CollectionsKt.emptyList();
        this._premTasks = CollectionsKt.emptyList();
        this.arizonaMissionsState = new ArizonaMissionsState();
        this.arizonaMissionEpochTracker = new ArizonaMissionEpochTracker();
        this.project = UtilsKt.isArizonaType() ? "arizona" : "rodina";
        SAMPUIElement.addViewToConstraintLayout$default(this, host, -1, -1, false, 8, null);
        create.prepare();
        binding.battlepass2023Container.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                Winter2025BattlePassScreen._init_$lambda$0(view);
            }
        });
        LinearLayout buttonBuyBattlePoints = binding.buttonBuyBattlePoints;
        Intrinsics.checkNotNullExpressionValue(buttonBuyBattlePoints, "buttonBuyBattlePoints");
        buttonBuyBattlePoints.setVisibility(this.supportsBattlePassCurrency ? 0 : 8);
        if (UtilsKt.isArizonaType()) {
            ConstraintLayout root = binding.winterBattlepassWelcome.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            root.setVisibility(8);
        } else {
            setWelcomeScreen();
        }
        setupNavigation();
        setupMainPageInfo();
        setupCommonTasksInfo();
        if (!z3) {
            battlePassPurchaseController.setupLevelBuyPage();
        }
        if (this.supportsBattlePassCurrency) {
            setupConvertBattleCoinsPage();
        }
        clickButtonMenuNavigation(NavItems.MAIN_PAGE);
        setupListeners();
        setupWildNight();
        BattlePassRatingPage ratingPage = create.getRatingPage();
        if (ratingPage != null) {
            ratingPage.setOnRequest(new Function1() {
                @Override
                public final Object invoke(Object obj) {
                    return Winter2025BattlePassScreen._init_$lambda$1(Winter2025BattlePassScreen.this, (BattlePassRatingScope) obj);
                }
            });
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0011X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/Winter2025BattlePassScreen$Companion;", "", "<init>", "()V", "ARIZONA_WELCOME_CTA_SUB_ID", "", "CLAIM_BUTTON_DISABLED_ALPHA", "", "ARIZONA_REFRESH_TASKS_SUB_ID", "MODAL_ACTION_OPEN_PREMIUM", "EVENT_PREVIEW_BACKGROUND_PATH", "", "EVENT_PREVIEW_LOGO_PATH", "EVENT_PREVIEW_PRIZE_PATH", "EVENT_PREVIEW_RARITY_ALPHA", "ARIZONA_MISSION_LOAD_ATTEMPTS", "ARIZONA_MISSION_RETRY_DELAY_MS", "", "SNOW_FRONTIER_END_SECONDS", "SECONDS_IN_DAY", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    private final int getTaskProgressTextColor() {
        return ((Number) this.taskProgressTextColor$delegate.getValue()).intValue();
    }

    private final String colorHex(int i) {
        String num = Integer.toString(ContextCompat.getColor(getTargetActivity(), i) & 16777215, CharsKt.checkRadix(16));
        Intrinsics.checkNotNullExpressionValue(num, "toString(...)");
        String upperCase = num.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return "#" + StringsKt.padStart(upperCase, 6, '0');
    }

    static final Unit commonTasksAdapter$lambda$0(Winter2025BattlePassScreen winter2025BattlePassScreen, CommonTaskInfo task, int i) {
        Intrinsics.checkNotNullParameter(task, "task");
        winter2025BattlePassScreen.showTaskInfo(task, i);
        return Unit.INSTANCE;
    }

    static final Unit levelItemsAdapter$lambda$0(Winter2025BattlePassScreen winter2025BattlePassScreen) {
        winter2025BattlePassScreen.openPageFromUser(NavItems.LEVEL_SETS);
        return Unit.INSTANCE;
    }

    static final Unit levelItemsAdapter$lambda$1(Winter2025BattlePassScreen winter2025BattlePassScreen) {
        winter2025BattlePassScreen.onQuality();
        return Unit.INSTANCE;
    }

    static final Unit levelItemsAdapter$lambda$2(Winter2025BattlePassScreen winter2025BattlePassScreen, boolean z, int i) {
        winter2025BattlePassScreen.onClaimItem(z, i);
        return Unit.INSTANCE;
    }

    static final Unit levelItemsAdapter$lambda$3(Winter2025BattlePassScreen winter2025BattlePassScreen) {
        SAMPUIElement.notifyClick$default(winter2025BattlePassScreen, 0, 21, null, 4, null);
        return Unit.INSTANCE;
    }

    static final Unit levelItemsAdapter$lambda$5(Winter2025BattlePassScreen winter2025BattlePassScreen, Activity activity, View anchor) {
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        String string = activity.getString(R.string.battlepass_repeat_hint);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        winter2025BattlePassScreen.showHint(anchor, string);
        return Unit.INSTANCE;
    }

    static final Unit superPrizeAdapter$lambda$0(Winter2025BattlePassScreen winter2025BattlePassScreen, int i) {
        SAMPUIElement.notifyClick$default(winter2025BattlePassScreen, i, 26, null, 4, null);
        return Unit.INSTANCE;
    }

    static final Unit superPrizeAdapter$lambda$1(Winter2025BattlePassScreen winter2025BattlePassScreen) {
        winter2025BattlePassScreen.openRatingPage(BattlePassRatingScope.GLOBAL);
        return Unit.INSTANCE;
    }

    private final ArizonaBattlePassLeaderboardController getWildNightLeaderboard() {
        return (ArizonaBattlePassLeaderboardController) this.wildNightLeaderboard$delegate.getValue();
    }

    static final ArizonaBattlePassLeaderboardController wildNightLeaderboard_delegate$lambda$0(final Winter2025BattlePassScreen winter2025BattlePassScreen, Activity activity, int i) {
        if (winter2025BattlePassScreen.isWildNight) {
            return new ArizonaBattlePassLeaderboardController(activity, i, new Function1() {
                @Override
                public final Object invoke(Object obj) {
                    Unit wildNightLeaderboard_delegate$lambda$0$0;
                    wildNightLeaderboard_delegate$lambda$0$0 = Winter2025BattlePassScreen.wildNightLeaderboard_delegate$lambda$0$0(Winter2025BattlePassScreen.this, (ArizonaLeaderboardState) obj);
                    return wildNightLeaderboard_delegate$lambda$0$0;
                }
            });
        }
        return null;
    }

    public static final Unit wildNightLeaderboard_delegate$lambda$0$0(Winter2025BattlePassScreen winter2025BattlePassScreen, ArizonaLeaderboardState state) {
        WildNightRatingPage rating;
        Intrinsics.checkNotNullParameter(state, "state");
        WildNightBattlePassViews wildNight = winter2025BattlePassScreen.battlePassUi.getWildNight();
        if (wildNight != null && (rating = wildNight.getRating()) != null) {
            rating.render(state);
        }
        return Unit.INSTANCE;
    }

    public final ArizonaRetrofit getClient() {
        return this.client;
    }

    static final Unit rouletteController$lambda$0(Winter2025BattlePassScreen winter2025BattlePassScreen, int i, int i2) {
        SAMPUIElement.notifyClick$default(winter2025BattlePassScreen, i, i2, null, 4, null);
        return Unit.INSTANCE;
    }

    static final Unit rouletteController$lambda$1(Winter2025BattlePassScreen winter2025BattlePassScreen, boolean z) {
        winter2025BattlePassScreen.isRouletteOpen = z;
        return Unit.INSTANCE;
    }

    static final Unit purchaseController$lambda$0(Winter2025BattlePassScreen winter2025BattlePassScreen, ImageView image, String id) {
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(id, "id");
        loadEventPreviewImage$default(winter2025BattlePassScreen, image, EVENT_PREVIEW_PRIZE_PATH, id, ru.mrlargha.commonui.R.drawable.image_placeholder, false, 16, null);
        return Unit.INSTANCE;
    }

    static final Unit purchaseController$lambda$1(Winter2025BattlePassScreen winter2025BattlePassScreen, int i, int i2) {
        SAMPUIElement.notifyClick$default(winter2025BattlePassScreen, i, i2, null, 4, null);
        return Unit.INSTANCE;
    }

    public static final Unit rodinaGiftDialog$lambda$0$0(Winter2025BattlePassScreen winter2025BattlePassScreen, int i, int i2, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        winter2025BattlePassScreen.notifyClick(i, i2, message);
        return Unit.INSTANCE;
    }

    public static final Unit rodinaPremiumPage$lambda$0$0(Winter2025BattlePassScreen winter2025BattlePassScreen, int i, int i2) {
        SAMPUIElement.notifyClick$default(winter2025BattlePassScreen, i, i2, null, 4, null);
        return Unit.INSTANCE;
    }

    public static final Unit rodinaPremiumPage$lambda$0$1(Winter2025BattlePassScreen winter2025BattlePassScreen, int i, RodinaPremiumScreenData screen) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        RodinaGiftDialog rodinaGiftDialog = winter2025BattlePassScreen.rodinaGiftDialog;
        if (rodinaGiftDialog != null) {
            rodinaGiftDialog.show(i, screen);
        }
        return Unit.INSTANCE;
    }

    public static final Unit wildNightPurchase$lambda$0$0(Winter2025BattlePassScreen winter2025BattlePassScreen, int i, int i2, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        winter2025BattlePassScreen.notifyClick(i, i2, message);
        return Unit.INSTANCE;
    }

    public static final Unit wildNightPurchase$lambda$0$1(Winter2025BattlePassScreen winter2025BattlePassScreen) {
        winter2025BattlePassScreen.notifyClick(0, 33, ArizonaBattlePassContract.PAGE_PREMIUM);
        return Unit.INSTANCE;
    }

    @Override
    public void setVisibility(boolean z) {
        if (this.isWildNight && !z) {
            stopWildNightWork();
        }
        if (!z) {
            dismissPremiumRewardDescription();
            this.commonTasksAdapter.clearAllTasksList();
            this.levelItemsAdapter.clearItems();
            this.pendingLevelListScroll = true;
            this.rouletteController.clear();
            if (!UtilsKt.isArizonaType()) {
                clickButtonMenuNavigation(NavItems.MAIN_PAGE);
            }
            if (UtilsKt.isArizonaType()) {
                this.arizonaMissionsState.beginProgressSnapshot();
                this.arizonaMissionEpochTracker.prepareForNextMain();
                this._usualTasks = CollectionsKt.emptyList();
                this._premTasks = CollectionsKt.emptyList();
            }
        }
        super.setVisibility(z);
        if (this.isWildNight && z) {
            resumeWildNightWork();
        }
    }

    @Override
    public void onEnterHiddenCache() {
        if (this.isWildNight) {
            stopWildNightWork();
        }
        super.onEnterHiddenCache();
    }

    @Override
    public void onLeaveHiddenCache() {
        super.onLeaveHiddenCache();
        if (this.isWildNight) {
            resumeWildNightWork();
        }
    }

    @Override
    public void onRemovedFromStore(UIElementEvictionReason reason) {
        WildNightRatingPage rating;
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (this.isWildNight) {
            stopWildNightWork();
            ArizonaBattlePassLeaderboardController wildNightLeaderboard = getWildNightLeaderboard();
            if (wildNightLeaderboard != null) {
                wildNightLeaderboard.dispose();
            }
            ArizonaBattlePassPurchaseController arizonaBattlePassPurchaseController = this.wildNightPurchase;
            if (arizonaBattlePassPurchaseController != null) {
                arizonaBattlePassPurchaseController.dispose();
            }
            WildNightBattlePassViews wildNight = this.battlePassUi.getWildNight();
            if (wildNight != null && (rating = wildNight.getRating()) != null) {
                rating.dispose();
            }
        }
        CoroutineScopeKt.cancel$default(this.wildNightScope, null, 1, null);
        super.onRemovedFromStore(reason);
    }

    private final void stopWildNightWork() {
        WildNightRatingPage rating;
        this.wildNightVisible = false;
        this.wildNightScrollPending = true;
        dismissPremiumRewardDescription();
        PopupWindow popupWindow = this.hintPopup;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
        this.hintPopup = null;
        this.wildNightAwardsGeneration++;
        Job job = this.wildNightAwardsJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.wildNightAwardsJob = null;
        ArizonaBattlePassLeaderboardController wildNightLeaderboard = getWildNightLeaderboard();
        if (wildNightLeaderboard != null) {
            wildNightLeaderboard.close();
        }
        ArizonaBattlePassPurchaseController arizonaBattlePassPurchaseController = this.wildNightPurchase;
        if (arizonaBattlePassPurchaseController != null) {
            arizonaBattlePassPurchaseController.setVisible(false);
        }
        WildNightBattlePassViews wildNight = this.battlePassUi.getWildNight();
        if (wildNight == null || (rating = wildNight.getRating()) == null) {
            return;
        }
        rating.setVisible(false);
    }

    private final void resumeWildNightWork() {
        MainBattlePassInfo mainBattlePassInfo;
        WildNightRatingPage rating;
        this.wildNightVisible = true;
        refreshChromeVisibility();
        ArizonaBattlePassPurchaseController arizonaBattlePassPurchaseController = this.wildNightPurchase;
        if (arizonaBattlePassPurchaseController != null) {
            arizonaBattlePassPurchaseController.setVisible(true);
        }
        renderWildNightLevels();
        if (this.currentNavItem == NavItems.RATING_PAGE) {
            WildNightBattlePassViews wildNight = this.battlePassUi.getWildNight();
            if (wildNight != null && (rating = wildNight.getRating()) != null) {
                rating.setVisible(true);
            }
            ArizonaBattlePassLeaderboardController wildNightLeaderboard = getWildNightLeaderboard();
            if (wildNightLeaderboard != null) {
                wildNightLeaderboard.open();
            }
        }
        if (!this.wildNightAwards.isEmpty() || (mainBattlePassInfo = this.battlePassInfo) == null) {
            return;
        }
        updateWildNightAwards(mainBattlePassInfo.getAvailableToReceive());
    }

    static final Unit _init_$lambda$1(Winter2025BattlePassScreen winter2025BattlePassScreen, BattlePassRatingScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        SAMPUIElement.notifyClick$default(winter2025BattlePassScreen, scope.getFilter(), 27, null, 4, null);
        return Unit.INSTANCE;
    }

    @Override
    public void onBackendMessageHandled(String data, int i) {
        BattlePassModelType fromType;
        Intrinsics.checkNotNullParameter(data, "data");
        if (this.isWildNight && handleWildNightMessage(data, i)) {
            return;
        }
        if ((UtilsKt.isArizonaType() || !handleRodinaContractMessage(data, i)) && (fromType = BattlePassModelType.Companion.fromType(i)) != null) {
            switch (WhenMappings.$EnumSwitchMapping$0[fromType.ordinal()]) {
                case 1:
                    updateMainPageInfo((MainBattlePassInfo) MapperKt.toModel(data, MainBattlePassInfo.class));
                    return;
                case 2:
                    return;
                case 3:
                    updateTasks(MapperKt.toListModel(data, ActualTask.class));
                    return;
                case 4:
                    this.purchaseController.updateLevelSetsInfo(MapperKt.toListModel(data, BattlePassLevelSetData.class));
                    return;
                case 5:
                    updateBattlePassPremium(MapperKt.toListModel(data, BattlePassPremiumData.class));
                    return;
                case 6:
                    updateCoins((BattlePassUpdateCoinsData) MapperKt.toModel(data, BattlePassUpdateCoinsData.class));
                    return;
                case 7:
                    this.rouletteController.setup(MapperKt.toListModel(data, RouletteData.class));
                    return;
                case 8:
                    this.rouletteController.addPossiblePrise((PossiblePrise) CollectionsKt.first((List<? extends Object>) MapperKt.toListModel(data, PossiblePrise.class)));
                    return;
                case 9:
                    this.rouletteController.spinPrises(MapperKt.toListModel(data, Integer.TYPE));
                    return;
                case 10:
                    this.rouletteController.updateOldPrises(MapperKt.toListModel(data, OldPrise.class));
                    return;
                case 11:
                    if (UtilsKt.isArizonaType()) {
                        return;
                    }
                    setWelcomeScreen();
                    return;
                case 12:
                    if (UtilsKt.isArizonaType()) {
                        setWelcomeScreen();
                        return;
                    }
                    return;
                case 13:
                    showPremiumRewardDescription(data);
                    return;
                case 14:
                    if (UtilsKt.isArizonaType()) {
                        showEventPreview((EventPreviewData) MapperKt.toModel(data, EventPreviewData.class));
                        return;
                    }
                    return;
                case 15:
                    openBackendRequestedPage(data);
                    return;
                case 16:
                    if (data.length() == 0) {
                        FrameLayout root = this.battlePassBinding.seasonEnded.getRoot();
                        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
                        root.setVisibility(8);
                        refreshChromeVisibility();
                        return;
                    } else if (MapperKt.isJsonValid(data)) {
                        openModalWindow((BpModalWindowModel) MapperKt.getGson().fromJson(data, (Class<Object>) BpModalWindowModel.class));
                        return;
                    } else {
                        throw new JsonParseException("Json is not valid");
                    }
                case 17:
                    this.purchaseController.checkAvailableBp(Long.parseLong(data));
                    return;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
    }

    private final void updateBpAwards(List<? extends List<Integer>> list) {
        if (!this.isWildNight) {
            BuildersKt__Builders_commonKt.launch$default(this.client.getScope(), Dispatchers.getIO(), null, new Winter2025BattlePassScreen$updateBpAwards$1(this, list, null), 2, null);
        } else {
            updateWildNightAwards(list);
        }
    }

    private final void updateWildNightAwards(List<? extends List<Integer>> list) {
        Job launch$default;
        Job job = this.wildNightAwardsJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        long j = this.wildNightAwardsGeneration + 1;
        this.wildNightAwardsGeneration = j;
        launch$default = BuildersKt__Builders_commonKt.launch$default(this.wildNightScope, null, null, new Winter2025BattlePassScreen$updateWildNightAwards$1(j, this, list, null), 3, null);
        this.wildNightAwardsJob = launch$default;
    }

    private final void setupWildNight() {
        WildNightBattlePassViews wildNight = this.battlePassUi.getWildNight();
        if (wildNight == null) {
            return;
        }
        this.battlePassBinding.battlepassContainerBg.setImageResource(this.visualSkin.getMainBackground());
        RecyclerView levelItems = wildNight.getMain().getLevelItems();
        levelItems.setLayoutManager(new LinearLayoutManager(levelItems.getContext(), 0, false));
        levelItems.setAdapter(new ConcatAdapter(this.levelItemsAdapter, wildNight.getSuperRewardsAdapter()));
        wildNight.getTasks().getCoordinator().getCommonTaskList().setLayoutManager(new LinearLayoutManager(this.visualContext));
        wildNight.getTasks().getCoordinator().getRewardsList().setLayoutManager(new LinearLayoutManager(this.visualContext, 0, false));
        wildNight.getLevels().getPremiumAction().setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                Winter2025BattlePassScreen.this.openPageFromUser(Winter2025BattlePassScreen.NavItems.BUY_PREMIUM);
            }
        });
        if (this.wildNightCoins) {
            wildNight.getPassCoinsContainer().setVisibility(0);
            wildNight.getPassCoinsContainer().setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    SAMPUIElement.notifyClick$default(Winter2025BattlePassScreen.this, 0, 44, null, 4, null);
                }
            });
        }
        wildNight.getRating().setOnRequest(new Function1() {
            @Override
            public final Object invoke(Object obj) {
                return Winter2025BattlePassScreen.setupWildNight$lambda$3(Winter2025BattlePassScreen.this, ((Boolean) obj).booleanValue());
            }
        });
        wildNight.getRating().setOnPrevious(new Function0() {
            @Override
            public final Object invoke() {
                return Winter2025BattlePassScreen.setupWildNight$lambda$4(Winter2025BattlePassScreen.this);
            }
        });
        wildNight.getRating().setOnNext(new Function0() {
            @Override
            public final Object invoke() {
                return Winter2025BattlePassScreen.setupWildNight$lambda$5(Winter2025BattlePassScreen.this);
            }
        });
        wildNight.getRating().setOnRetry(new Function0() {
            @Override
            public final Object invoke() {
                return Winter2025BattlePassScreen.setupWildNight$lambda$6(Winter2025BattlePassScreen.this);
            }
        });
        renderWildNightLevels();
    }

    static final Unit setupWildNight$lambda$3(Winter2025BattlePassScreen winter2025BattlePassScreen, boolean z) {
        ArizonaBattlePassLeaderboardController wildNightLeaderboard = winter2025BattlePassScreen.getWildNightLeaderboard();
        if (wildNightLeaderboard != null) {
            wildNightLeaderboard.selectScope(z);
        }
        return Unit.INSTANCE;
    }

    static final Unit setupWildNight$lambda$4(Winter2025BattlePassScreen winter2025BattlePassScreen) {
        ArizonaBattlePassLeaderboardController wildNightLeaderboard = winter2025BattlePassScreen.getWildNightLeaderboard();
        if (wildNightLeaderboard != null) {
            wildNightLeaderboard.previousPage();
        }
        return Unit.INSTANCE;
    }

    static final Unit setupWildNight$lambda$5(Winter2025BattlePassScreen winter2025BattlePassScreen) {
        ArizonaBattlePassLeaderboardController wildNightLeaderboard = winter2025BattlePassScreen.getWildNightLeaderboard();
        if (wildNightLeaderboard != null) {
            wildNightLeaderboard.nextPage();
        }
        return Unit.INSTANCE;
    }

    static final Unit setupWildNight$lambda$6(Winter2025BattlePassScreen winter2025BattlePassScreen) {
        ArizonaBattlePassLeaderboardController wildNightLeaderboard = winter2025BattlePassScreen.getWildNightLeaderboard();
        if (wildNightLeaderboard != null) {
            wildNightLeaderboard.retry();
        }
        return Unit.INSTANCE;
    }

    public final void renderWildNightLevels() {
        Object obj;
        WildNightBattlePassViews wildNight = this.battlePassUi.getWildNight();
        if (wildNight == null) {
            return;
        }
        MainBattlePassInfo mainBattlePassInfo = this.battlePassInfo;
        boolean z = false;
        int level = mainBattlePassInfo != null ? mainBattlePassInfo.getLevel() : 0;
        int completed = ((mainBattlePassInfo != null ? mainBattlePassInfo.getCompleted() : 0) * 90) + level;
        this.levelItemsAdapter.setData(this.wildNightAwards, level, (mainBattlePassInfo == null || mainBattlePassInfo.getMaxExp() <= 0) ? 0 : RangesKt.coerceIn((int) ((mainBattlePassInfo.getExp() * 20) / mainBattlePassInfo.getMaxExp()), 0, 20), true, mainBattlePassInfo != null && mainBattlePassInfo.isPremium());
        List<ArizonaSuperReward> list = this.wildNightSuperRewards;
        if (this.wildNightAwards.isEmpty()) {
            list = null;
        }
        if (list == null) {
            list = CollectionsKt.emptyList();
        }
        wildNight.bindSuperRewards(list, mainBattlePassInfo != null && mainBattlePassInfo.isPremium(), completed, new Function2() {
            @Override
            public final Object invoke(Object obj2, Object obj3) {
                return Winter2025BattlePassScreen.renderWildNightLevels$lambda$1(Winter2025BattlePassScreen.this, ((Integer) obj2).intValue(), ((Boolean) obj3).booleanValue());
            }
        }, new Function2() {
            @Override
            public final Object invoke(Object obj2, Object obj3) {
                return Winter2025BattlePassScreen.renderWildNightLevels$lambda$2(Winter2025BattlePassScreen.this, (View) obj2, (String) obj3);
            }
        });
        wildNight.bindPassStatus(mainBattlePassInfo != null ? mainBattlePassInfo.getPremium() : 0);
        wildNight.bindTotalLevel(mainBattlePassInfo != null ? mainBattlePassInfo.getCompleted() : 0, completed);
        if (this.wildNightScrollPending && mainBattlePassInfo != null && !this.wildNightAwards.isEmpty()) {
            this.wildNightScrollPending = false;
            int coerceIn = RangesKt.coerceIn(level - 2, 0, CollectionsKt.getLastIndex(this.wildNightAwards));
            RecyclerView.LayoutManager layoutManager = wildNight.getMain().getLevelItems().getLayoutManager();
            LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
            if (linearLayoutManager != null) {
                linearLayoutManager.scrollToPositionWithOffset(coerceIn, 0);
            }
        }
        WildNightSecretRewardsPage secretRewards = wildNight.getSecretRewards();
        List<ArizonaSuperReward> list2 = this.wildNightSuperRewards;
        if (mainBattlePassInfo != null && mainBattlePassInfo.isPremium()) {
            z = true;
        }
        secretRewards.bind(list2, z);
        Iterator<T> it = this.wildNightSuperRewards.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            Integer level2 = ((ArizonaSuperReward) obj).getLevel();
            if (level2 != null && level2.intValue() == 0) {
                break;
            }
        }
        ArizonaSuperReward arizonaSuperReward = (ArizonaSuperReward) obj;
        wildNight.getRating().bindPrize(arizonaSuperReward != null ? arizonaSuperReward.getTitle() : null, arizonaSuperReward != null ? arizonaSuperReward.getImage() : null, arizonaSuperReward != null ? arizonaSuperReward.getItemID() : null, arizonaSuperReward != null ? arizonaSuperReward.getDescription() : null);
    }

    static final Unit renderWildNightLevels$lambda$1(Winter2025BattlePassScreen winter2025BattlePassScreen, int i, boolean z) {
        SAMPUIElement.notifyClick$default(winter2025BattlePassScreen, i, z ? 42 : 40, null, 4, null);
        return Unit.INSTANCE;
    }

    static final Unit renderWildNightLevels$lambda$2(Winter2025BattlePassScreen winter2025BattlePassScreen, View anchor, String description) {
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        Intrinsics.checkNotNullParameter(description, "description");
        winter2025BattlePassScreen.showHint(anchor, description);
        return Unit.INSTANCE;
    }

    private final void setupConvertBattleCoinsPage() {
        final WinterBattlepassConvertBattlecoinsLayoutBinding winterBattlepassConvertBattlecoinsLayoutBinding = this.battlePassBinding.battlepassConvertBattlecoinsPage;
        winterBattlepassConvertBattlecoinsLayoutBinding.buttonBattleCoinsConvert.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                Winter2025BattlePassScreen.setupConvertBattleCoinsPage$lambda$0$0(Winter2025BattlePassScreen.this, winterBattlepassConvertBattlecoinsLayoutBinding, view);
            }
        });
        winterBattlepassConvertBattlecoinsLayoutBinding.plusBattlepointsButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                Winter2025BattlePassScreen.setupConvertBattleCoinsPage$lambda$0$1(WinterBattlepassConvertBattlecoinsLayoutBinding.this, this, view);
            }
        });
        winterBattlepassConvertBattlecoinsLayoutBinding.minusBattlepointsButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                Winter2025BattlePassScreen.setupConvertBattleCoinsPage$lambda$0$2(WinterBattlepassConvertBattlecoinsLayoutBinding.this, this, view);
            }
        });
        winterBattlepassConvertBattlecoinsLayoutBinding.multiplierBattlepoints10Text.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                Winter2025BattlePassScreen.setupConvertBattleCoinsPage$lambda$0$3(Winter2025BattlePassScreen.this, view);
            }
        });
        winterBattlepassConvertBattlecoinsLayoutBinding.multiplierBattlepoints100Text.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                Winter2025BattlePassScreen.setupConvertBattleCoinsPage$lambda$0$4(Winter2025BattlePassScreen.this, view);
            }
        });
        winterBattlepassConvertBattlecoinsLayoutBinding.multiplierBattlepoints1000Text.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                Winter2025BattlePassScreen.setupConvertBattleCoinsPage$lambda$0$5(Winter2025BattlePassScreen.this, view);
            }
        });
    }

    public static final void setupConvertBattleCoinsPage$lambda$0$0(Winter2025BattlePassScreen winter2025BattlePassScreen, WinterBattlepassConvertBattlecoinsLayoutBinding winterBattlepassConvertBattlecoinsLayoutBinding, View view) {
        SAMPUIElement.notifyClick$default(winter2025BattlePassScreen, Integer.parseInt(winterBattlepassConvertBattlecoinsLayoutBinding.coinsConvertNumbText.getText().toString()), 8, null, 4, null);
    }

    public static final void setupConvertBattleCoinsPage$lambda$0$1(WinterBattlepassConvertBattlecoinsLayoutBinding winterBattlepassConvertBattlecoinsLayoutBinding, Winter2025BattlePassScreen winter2025BattlePassScreen, View view) {
        int parseInt = Integer.parseInt(winterBattlepassConvertBattlecoinsLayoutBinding.coinsConvertNumbText.getText().toString()) + winter2025BattlePassScreen.getChosenMultiplier();
        winterBattlepassConvertBattlecoinsLayoutBinding.coinsConvertNumbText.setText(String.valueOf(parseInt));
        MainBattlePassInfo mainBattlePassInfo = winter2025BattlePassScreen.battlePassInfo;
        if (mainBattlePassInfo != null) {
            winterBattlepassConvertBattlecoinsLayoutBinding.battlepointsAmountText.setText(String.valueOf(parseInt / mainBattlePassInfo.getPassCoinCurseAzCoins()));
        }
    }

    public static final void setupConvertBattleCoinsPage$lambda$0$2(WinterBattlepassConvertBattlecoinsLayoutBinding winterBattlepassConvertBattlecoinsLayoutBinding, Winter2025BattlePassScreen winter2025BattlePassScreen, View view) {
        int parseInt = Integer.parseInt(winterBattlepassConvertBattlecoinsLayoutBinding.coinsConvertNumbText.getText().toString()) - winter2025BattlePassScreen.getChosenMultiplier();
        if (parseInt <= 0) {
            parseInt = 0;
        }
        winterBattlepassConvertBattlecoinsLayoutBinding.coinsConvertNumbText.setText(String.valueOf(parseInt));
        MainBattlePassInfo mainBattlePassInfo = winter2025BattlePassScreen.battlePassInfo;
        if (mainBattlePassInfo != null) {
            winterBattlepassConvertBattlecoinsLayoutBinding.battlepointsAmountText.setText(String.valueOf(parseInt / mainBattlePassInfo.getPassCoinCurseAzCoins()));
        }
    }

    public static final void setupConvertBattleCoinsPage$lambda$0$3(Winter2025BattlePassScreen winter2025BattlePassScreen, View view) {
        winter2025BattlePassScreen.selectedBattleCoinMultiplier = BattleCoinsMultiplier.X10;
        winter2025BattlePassScreen.updateUiBySelectedMultiplier();
    }

    public static final void setupConvertBattleCoinsPage$lambda$0$4(Winter2025BattlePassScreen winter2025BattlePassScreen, View view) {
        winter2025BattlePassScreen.selectedBattleCoinMultiplier = BattleCoinsMultiplier.X100;
        winter2025BattlePassScreen.updateUiBySelectedMultiplier();
    }

    public static final void setupConvertBattleCoinsPage$lambda$0$5(Winter2025BattlePassScreen winter2025BattlePassScreen, View view) {
        winter2025BattlePassScreen.selectedBattleCoinMultiplier = BattleCoinsMultiplier.X1000;
        winter2025BattlePassScreen.updateUiBySelectedMultiplier();
    }

    private final int getChosenMultiplier() {
        int i = WhenMappings.$EnumSwitchMapping$1[this.selectedBattleCoinMultiplier.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return 1000;
                }
                throw new NoWhenBranchMatchedException();
            }
            return 100;
        }
        return 10;
    }

    private final void updateUiBySelectedMultiplier() {
        WinterBattlepassConvertBattlecoinsLayoutBinding winterBattlepassConvertBattlecoinsLayoutBinding = this.battlePassBinding.battlepassConvertBattlecoinsPage;
        winterBattlepassConvertBattlecoinsLayoutBinding.multiplierBattlepoints10Text.setBackgroundResource(R.drawable.border_rodina_battlepass_battlepoints);
        winterBattlepassConvertBattlecoinsLayoutBinding.multiplierBattlepoints100Text.setBackgroundResource(R.drawable.border_rodina_battlepass_battlepoints);
        winterBattlepassConvertBattlecoinsLayoutBinding.multiplierBattlepoints1000Text.setBackgroundResource(R.drawable.border_rodina_battlepass_battlepoints);
        int i = WhenMappings.$EnumSwitchMapping$1[this.selectedBattleCoinMultiplier.ordinal()];
        if (i == 1) {
            winterBattlepassConvertBattlecoinsLayoutBinding.multiplierBattlepoints10Text.setBackgroundResource(R.drawable.border_rodina_battlepass_battlepoints_gold);
        } else if (i == 2) {
            winterBattlepassConvertBattlecoinsLayoutBinding.multiplierBattlepoints100Text.setBackgroundResource(R.drawable.border_rodina_battlepass_battlepoints_gold);
        } else if (i != 3) {
            throw new NoWhenBranchMatchedException();
        } else {
            winterBattlepassConvertBattlecoinsLayoutBinding.multiplierBattlepoints1000Text.setBackgroundResource(R.drawable.border_rodina_battlepass_battlepoints_gold);
        }
    }

    private final void setupMainPageInfo() {
        LevelItemsAdapter levelItemsAdapter;
        if (!this.isWildNight) {
            RecyclerView recyclerView = this.battlePassBinding.levelItemsRc;
            if (this.battlePassUi.getSuperPrizesEnabled()) {
                levelItemsAdapter = new ConcatAdapter(this.levelItemsAdapter, this.superPrizeAdapter);
            } else {
                levelItemsAdapter = this.levelItemsAdapter;
            }
            recyclerView.setAdapter(levelItemsAdapter);
        }
        this.battlePassUi.getTasksPage().getRewardsList().setAdapter(this.rewardsTasksAdapter);
    }

    private final void setupNavigation() {
        View container;
        BattlePassNavigationViews navigation = this.battlePassUi.getNavigation();
        navigation.getBackButton().setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                Winter2025BattlePassScreen.setupNavigation$lambda$0$0(Winter2025BattlePassScreen.this, view);
            }
        });
        navigation.getMain().getContainer().setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                Winter2025BattlePassScreen.setupNavigation$lambda$0$1(Winter2025BattlePassScreen.this, view);
            }
        });
        navigation.getTasks().getContainer().setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                Winter2025BattlePassScreen.setupNavigation$lambda$0$2(Winter2025BattlePassScreen.this, view);
            }
        });
        navigation.getCases().getContainer().setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                Winter2025BattlePassScreen.setupNavigation$lambda$0$3(Winter2025BattlePassScreen.this, view);
            }
        });
        BattlePassNavigationItemViews rating = navigation.getRating();
        if (rating != null && (container = rating.getContainer()) != null) {
            container.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    Winter2025BattlePassScreen.setupNavigation$lambda$0$4(Winter2025BattlePassScreen.this, view);
                }
            });
        }
        navigation.getCurrencyContainer().setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                Winter2025BattlePassScreen.this.openAzCoinsPurchase();
            }
        });
        View currencyAddButton = navigation.getCurrencyAddButton();
        if (currencyAddButton != null) {
            currencyAddButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    Winter2025BattlePassScreen.this.openAzCoinsPurchase();
                }
            });
        }
        BattlePassMainPageViews mainPage = this.battlePassUi.getMainPage();
        mainPage.getBuyLevelsButton().setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                Winter2025BattlePassScreen.setupNavigation$lambda$1$0(Winter2025BattlePassScreen.this, view);
            }
        });
        mainPage.getPremiumAction().getContainer().setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                Winter2025BattlePassScreen.setupNavigation$lambda$1$1(Winter2025BattlePassScreen.this, view);
            }
        });
        final WildNightBattlePassViews wildNight = this.battlePassUi.getWildNight();
        if (wildNight != null) {
            wildNight.getMain().getSecretRewardsButton().setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    Winter2025BattlePassScreen.this.openWildNightSecretRewards();
                }
            });
            wildNight.getSecretRewards().getBackButton().setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    Winter2025BattlePassScreen.setupNavigation$lambda$2$1(WildNightBattlePassViews.this, view);
                }
            });
            wildNight.getSecretRewards().setOnClaim(new Function1() {
                @Override
                public final Object invoke(Object obj) {
                    Unit unit;
                    unit = Winter2025BattlePassScreen.setupNavigation$lambda$2$2(Winter2025BattlePassScreen.this, ((Integer) obj).intValue());
                    return unit;
                }
            });
            wildNight.getSecretRewards().setOnInfo(new Function1() {
                @Override
                public final Object invoke(Object obj) {
                    Unit unit;
                    unit = Winter2025BattlePassScreen.setupNavigation$lambda$2$3(Winter2025BattlePassScreen.this, ((Integer) obj).intValue());
                    return unit;
                }
            });
        }
        WinterBattlepassLayoutBinding winterBattlepassLayoutBinding = this.battlePassBinding;
        winterBattlepassLayoutBinding.rouletteNavMenuButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                Winter2025BattlePassScreen.setupNavigation$lambda$3$0(Winter2025BattlePassScreen.this, view);
            }
        });
        winterBattlepassLayoutBinding.donateNavMenuButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                Winter2025BattlePassScreen.setupNavigation$lambda$3$1(Winter2025BattlePassScreen.this, view);
            }
        });
        if (this.supportsBattlePassCurrency) {
            winterBattlepassLayoutBinding.buttonBuyBattlePoints.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    Winter2025BattlePassScreen.setupNavigation$lambda$3$2(Winter2025BattlePassScreen.this, view);
                }
            });
        } else {
            winterBattlepassLayoutBinding.buttonBuyBattlePoints.setOnClickListener(null);
        }
        WinterBattlepassRouletteLayoutBinding winterBattlepassRouletteLayoutBinding = this.battlePassBinding.battlepassRoulettePage;
        winterBattlepassRouletteLayoutBinding.premText.setColorList(CollectionsKt.listOf((Object[]) new String[]{colorHex(R.color.winter_bp_roulette_premium_text_start), colorHex(R.color.winter_bp_roulette_premium_text_end)}));
        if (UtilsKt.isArizonaType()) {
            winterBattlepassRouletteLayoutBinding.usualTitle1.setVisibility(0);
            winterBattlepassRouletteLayoutBinding.usualTitle.setText("Гетто");
            winterBattlepassRouletteLayoutBinding.usualTitle2.setVisibility(8);
        } else {
            winterBattlepassRouletteLayoutBinding.usualTitle1.setVisibility(8);
            winterBattlepassRouletteLayoutBinding.usualTitle.setText("Уличная");
            winterBattlepassRouletteLayoutBinding.usualTitle2.setVisibility(0);
        }
        this.battlePassBinding.overlay.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                Winter2025BattlePassScreen.setupNavigation$lambda$5(Winter2025BattlePassScreen.this, view);
            }
        });
    }

    public static final void setupNavigation$lambda$0$0(Winter2025BattlePassScreen winter2025BattlePassScreen, View view) {
        winter2025BattlePassScreen.isRouletteOpen = false;
        winter2025BattlePassScreen.setVisibility(false);
        SAMPUIElement.notifyClick$default(winter2025BattlePassScreen, 0, 10, null, 4, null);
    }

    public static final void setupNavigation$lambda$0$1(Winter2025BattlePassScreen winter2025BattlePassScreen, View view) {
        winter2025BattlePassScreen.clickButtonMenuNavigation(NavItems.MAIN_PAGE);
    }

    public static final void setupNavigation$lambda$0$2(Winter2025BattlePassScreen winter2025BattlePassScreen, View view) {
        winter2025BattlePassScreen.openPageFromUser(NavItems.TASKS_PAGE);
    }

    public static final void setupNavigation$lambda$0$3(Winter2025BattlePassScreen winter2025BattlePassScreen, View view) {
        SAMPUIElement.notifyClick$default(winter2025BattlePassScreen, 2, 11, null, 4, null);
    }

    public static final void setupNavigation$lambda$0$4(Winter2025BattlePassScreen winter2025BattlePassScreen, View view) {
        openRatingPage$default(winter2025BattlePassScreen, null, 1, null);
        if (winter2025BattlePassScreen.isWildNight) {
            winter2025BattlePassScreen.notifyClick(0, 33, ArizonaBattlePassContract.PAGE_RATING);
        }
    }

    public static final void setupNavigation$lambda$1$0(Winter2025BattlePassScreen winter2025BattlePassScreen, View view) {
        winter2025BattlePassScreen.openPageFromUser(NavItems.LEVEL_SETS);
    }

    public static final void setupNavigation$lambda$1$1(Winter2025BattlePassScreen winter2025BattlePassScreen, View view) {
        winter2025BattlePassScreen.openPageFromUser(NavItems.BUY_PREMIUM);
    }

    public static final void setupNavigation$lambda$2$1(WildNightBattlePassViews wildNightBattlePassViews, View view) {
        wildNightBattlePassViews.getSecretRewards().setVisible(false);
    }

    public static final Unit setupNavigation$lambda$2$2(Winter2025BattlePassScreen winter2025BattlePassScreen, int i) {
        SAMPUIElement.notifyClick$default(winter2025BattlePassScreen, i, 40, null, 4, null);
        return Unit.INSTANCE;
    }

    public static final Unit setupNavigation$lambda$2$3(Winter2025BattlePassScreen winter2025BattlePassScreen, int i) {
        SAMPUIElement.notifyClick$default(winter2025BattlePassScreen, i, 42, null, 4, null);
        return Unit.INSTANCE;
    }

    public static final void setupNavigation$lambda$3$0(Winter2025BattlePassScreen winter2025BattlePassScreen, View view) {
        winter2025BattlePassScreen.clickButtonMenuNavigation(NavItems.ROULETTE_PAGE);
    }

    public static final void setupNavigation$lambda$3$1(Winter2025BattlePassScreen winter2025BattlePassScreen, View view) {
        winter2025BattlePassScreen.clickButtonMenuNavigation(NavItems.DONATE_PAGE);
    }

    public static final void setupNavigation$lambda$3$2(Winter2025BattlePassScreen winter2025BattlePassScreen, View view) {
        winter2025BattlePassScreen.clickButtonMenuNavigation(NavItems.CONVERT_BATTLE_COINS);
    }

    static final void setupNavigation$lambda$5(Winter2025BattlePassScreen winter2025BattlePassScreen, View view) {
        winter2025BattlePassScreen.battlePassBinding.overlay.setVisibility(8);
        winter2025BattlePassScreen.battlePassBinding.cardInfo.setVisibility(8);
    }

    public final void openAzCoinsPurchase() {
        if (UtilsKt.isArizonaType()) {
            SAMPUIElement.notifyClick$default(this, 0, 30, null, 4, null);
        } else {
            StringKt.openLink(this.azCoinsLink, getTargetActivity());
        }
    }

    public final void openPageFromUser(NavItems navItems) {
        BattlePassOpenPage battlePassOpenPage;
        clickButtonMenuNavigation(navItems);
        if (UtilsKt.isArizonaType()) {
            int i = WhenMappings.$EnumSwitchMapping$2[navItems.ordinal()];
            if (i == 1) {
                if (this.isWildNight) {
                    notifyClick(0, 33, ArizonaBattlePassContract.PAGE_PREMIUM);
                    return;
                }
                return;
            }
            if (i == 2) {
                battlePassOpenPage = BattlePassOpenPage.Tasks;
            } else if (i != 3) {
                return;
            } else {
                battlePassOpenPage = BattlePassOpenPage.Levels;
            }
            notifyClick(0, 33, battlePassOpenPage.getPayload());
        }
    }

    private final void clickButtonMenuNavigation(NavItems navItems) {
        if (navItems != NavItems.CONVERT_BATTLE_COINS || this.supportsBattlePassCurrency) {
            this.currentNavItem = navItems;
            hideAllPages();
            resetNavigationAlpha();
            switch (WhenMappings.$EnumSwitchMapping$2[navItems.ordinal()]) {
                case 1:
                    showBuyPremiumPage();
                    break;
                case 2:
                    showTasksPage();
                    break;
                case 3:
                    showLevelSetsPage();
                    break;
                case 4:
                    showMainPage();
                    break;
                case 5:
                    showRatingPage();
                    break;
                case 6:
                    SAMPUIElement.notifyClick$default(this, 2, 11, null, 4, null);
                    showRoulettePage();
                    break;
                case 7:
                    SAMPUIElement.notifyClick$default(this, 0, 9, null, 4, null);
                    break;
                case 8:
                    showConvertBattleCoinsPage();
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            if (this.battlePassUi.getKeepMainNavigationSelectedOnSecondaryPages() && CollectionsKt.listOf((Object[]) new NavItems[]{NavItems.LEVEL_SETS, NavItems.BUY_PREMIUM, NavItems.CONVERT_BATTLE_COINS}).contains(navItems)) {
                applyNavigationState(this.battlePassUi.getNavigation().getMain(), true);
            }
            refreshChromeVisibility();
        }
    }

    private final void hideAllPages() {
        WildNightSecretRewardsPage secretRewards;
        WildNightRatingPage rating;
        if (this.isWildNight) {
            ArizonaBattlePassLeaderboardController wildNightLeaderboard = getWildNightLeaderboard();
            if (wildNightLeaderboard != null) {
                wildNightLeaderboard.close();
            }
            ArizonaBattlePassPurchaseController arizonaBattlePassPurchaseController = this.wildNightPurchase;
            if (arizonaBattlePassPurchaseController != null) {
                arizonaBattlePassPurchaseController.hidePages();
            }
            WildNightBattlePassViews wildNight = this.battlePassUi.getWildNight();
            if (wildNight != null && (rating = wildNight.getRating()) != null) {
                rating.setVisible(false);
            }
            WildNightBattlePassViews wildNight2 = this.battlePassUi.getWildNight();
            if (wildNight2 != null && (secretRewards = wildNight2.getSecretRewards()) != null) {
                secretRewards.setVisible(false);
            }
        }
        this.battlePassUi.setMainPageControlsVisible(false);
        this.battlePassUi.setTasksPageVisible(false);
        BattlePassRatingPage ratingPage = this.battlePassUi.getRatingPage();
        if (ratingPage != null) {
            ratingPage.setVisible(false);
        }
        RodinaPremiumPage rodinaPremiumPage = this.rodinaPremiumPage;
        if (rodinaPremiumPage != null) {
            rodinaPremiumPage.setVisible(false);
        }
        WinterBattlepassLayoutBinding winterBattlepassLayoutBinding = this.battlePassBinding;
        this.isRouletteOpen = false;
        winterBattlepassLayoutBinding.battlePassMainPageContainer.setVisibility(8);
        winterBattlepassLayoutBinding.battlepassRoulettePage.getRoot().setVisibility(8);
        winterBattlepassLayoutBinding.battlepassConvertBattlecoinsPage.getRoot().setVisibility(8);
        winterBattlepassLayoutBinding.battlepassLevelSetsPage.getRoot().setVisibility(8);
        winterBattlepassLayoutBinding.battlepassLevelSetsPageMaximum.getRoot().setVisibility(8);
        winterBattlepassLayoutBinding.battlepassLevelPremiumPage.getRoot().setVisibility(8);
        winterBattlepassLayoutBinding.battlepassRouletteView.getRoot().setVisibility(8);
        winterBattlepassLayoutBinding.logo.setVisibility(8);
    }

    private final void resetNavigationAlpha() {
        BattlePassNavigationViews navigation = this.battlePassUi.getNavigation();
        applyNavigationState(navigation.getMain(), false);
        applyNavigationState(navigation.getTasks(), false);
        applyNavigationState(navigation.getCases(), false);
        BattlePassNavigationItemViews rating = navigation.getRating();
        if (rating != null) {
            applyNavigationState(rating, false);
        }
        WinterBattlepassLayoutBinding winterBattlepassLayoutBinding = this.battlePassBinding;
        winterBattlepassLayoutBinding.rouletteNavMenuButton.setAlpha(0.5f);
        winterBattlepassLayoutBinding.shopNavMenuButton.setAlpha(0.5f);
        winterBattlepassLayoutBinding.donateNavMenuButton.setAlpha(0.5f);
        winterBattlepassLayoutBinding.infoNavMenuButton.setAlpha(0.5f);
    }

    private final void applyNavigationState(BattlePassNavigationItemViews battlePassNavigationItemViews, boolean z) {
        this.battlePassUi.applyNavigationState(battlePassNavigationItemViews.getContainer(), battlePassNavigationItemViews.getText(), battlePassNavigationItemViews.getIcon(), z, this.navigationActiveTextColor, this.navigationInactiveTextColor, this.navigationSelectedBackgroundColor);
    }

    public final void refreshChromeVisibility() {
        boolean z;
        ArizonaBattlePassPurchaseController arizonaBattlePassPurchaseController;
        ConstraintLayout root = this.battlePassBinding.winterBattlepassWelcome.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        boolean z2 = false;
        if (root.getVisibility() != 0) {
            FrameLayout root2 = this.battlePassBinding.seasonEnded.getRoot();
            Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
            if (root2.getVisibility() != 0 && ((arizonaBattlePassPurchaseController = this.wildNightPurchase) == null || !arizonaBattlePassPurchaseController.isModalVisible())) {
                z = false;
                this.battlePassUi.setChromeVisible(!z);
                BattlePassUi battlePassUi = this.battlePassUi;
                if (!z && this.currentNavItem == NavItems.MAIN_PAGE) {
                    z2 = true;
                }
                battlePassUi.setMainPageControlsVisible(z2);
            }
        }
        z = true;
        this.battlePassUi.setChromeVisible(!z);
        BattlePassUi battlePassUi2 = this.battlePassUi;
        if (!z) {
            z2 = true;
        }
        battlePassUi2.setMainPageControlsVisible(z2);
    }

    private final void showMainPage() {
        applyNavigationState(this.battlePassUi.getNavigation().getMain(), true);
        if (this.isWildNight) {
            renderWildNightLevels();
            return;
        }
        WinterBattlepassLayoutBinding winterBattlepassLayoutBinding = this.battlePassBinding;
        winterBattlepassLayoutBinding.battlePassMainPageContainer.setVisibility(0);
        winterBattlepassLayoutBinding.battlepassContainerBg.setImageResource(this.visualSkin.getMainBackground());
        updateLogo();
        winterBattlepassLayoutBinding.logo.setVisibility(0);
    }

    private final void showTasksPage() {
        applyNavigationState(this.battlePassUi.getNavigation().getTasks(), true);
        this.battlePassUi.setTasksPageVisible(true);
        WinterBattlepassLayoutBinding winterBattlepassLayoutBinding = this.battlePassBinding;
        selectTaskCategory$default(this, CategoryType.DAILY, null, 2, null);
        winterBattlepassLayoutBinding.battlepassContainerBg.setImageResource(this.visualSkin.getTasksBackground());
        winterBattlepassLayoutBinding.logo.setVisibility(8);
        this.isRouletteOpen = true;
    }

    private final void showRatingPage() {
        ArizonaBattlePassLeaderboardController wildNightLeaderboard;
        WildNightRatingPage rating;
        boolean z = this.isWildNight;
        BattlePassUi battlePassUi = this.battlePassUi;
        if (z) {
            BattlePassNavigationItemViews rating2 = battlePassUi.getNavigation().getRating();
            if (rating2 != null) {
                applyNavigationState(rating2, true);
            }
            WildNightBattlePassViews wildNight = this.battlePassUi.getWildNight();
            if (wildNight != null && (rating = wildNight.getRating()) != null) {
                rating.setVisible(true);
            }
            if (!isOnScreen() || (wildNightLeaderboard = getWildNightLeaderboard()) == null) {
                return;
            }
            wildNightLeaderboard.open();
            return;
        }
        BattlePassRatingPage ratingPage = battlePassUi.getRatingPage();
        if (ratingPage == null) {
            return;
        }
        BattlePassNavigationItemViews rating3 = this.battlePassUi.getNavigation().getRating();
        if (rating3 != null) {
            applyNavigationState(rating3, true);
        }
        ratingPage.setVisible(true);
        WinterBattlepassLayoutBinding winterBattlepassLayoutBinding = this.battlePassBinding;
        winterBattlepassLayoutBinding.battlepassContainerBg.setImageResource(this.visualSkin.getTasksBackground());
        winterBattlepassLayoutBinding.logo.setVisibility(8);
    }

    public final void openWildNightSecretRewards() {
        WildNightBattlePassViews wildNight = this.battlePassUi.getWildNight();
        if (wildNight == null) {
            return;
        }
        WildNightSecretRewardsPage secretRewards = wildNight.getSecretRewards();
        List<ArizonaSuperReward> list = this.wildNightSuperRewards;
        MainBattlePassInfo mainBattlePassInfo = this.battlePassInfo;
        secretRewards.bind(list, mainBattlePassInfo != null && mainBattlePassInfo.isPremium());
        wildNight.getSecretRewards().setVisible(true);
        notifyClick(0, 33, ArizonaBattlePassContract.PAGE_SECRET_REWARDS);
    }

    static void openRatingPage$default(Winter2025BattlePassScreen winter2025BattlePassScreen, BattlePassRatingScope battlePassRatingScope, int i, Object obj) {
        if ((i & 1) != 0) {
            battlePassRatingScope = null;
        }
        winter2025BattlePassScreen.openRatingPage(battlePassRatingScope);
    }

    private final void openRatingPage(BattlePassRatingScope battlePassRatingScope) {
        if (this.isWildNight) {
            clickButtonMenuNavigation(NavItems.RATING_PAGE);
            return;
        }
        BattlePassRatingPage ratingPage = this.battlePassUi.getRatingPage();
        if (ratingPage == null) {
            return;
        }
        clickButtonMenuNavigation(NavItems.RATING_PAGE);
        if (battlePassRatingScope != null) {
            ratingPage.open(battlePassRatingScope);
        } else {
            BattlePassRatingPage.open$default(ratingPage, null, 1, null);
        }
    }

    private final void showRoulettePage() {
        WinterBattlepassLayoutBinding winterBattlepassLayoutBinding = this.battlePassBinding;
        winterBattlepassLayoutBinding.rouletteNavMenuButton.setAlpha(1.0f);
        winterBattlepassLayoutBinding.battlepassRoulettePage.getRoot().setVisibility(0);
        winterBattlepassLayoutBinding.battlepassContainerBg.setImageResource(R.drawable.battlepass_2025_winter_bg_glass);
        this.isRouletteOpen = true;
    }

    private final void showLevelSetsPage() {
        if (this.isWildNight) {
            MainBattlePassInfo mainBattlePassInfo = this.battlePassInfo;
            boolean z = (mainBattlePassInfo != null ? mainBattlePassInfo.getLevel() : 0) >= 90;
            WinterBattlepassLevelSetsLayoutMaximumBinding winterBattlepassLevelSetsLayoutMaximumBinding = this.battlePassBinding.battlepassLevelSetsPageMaximum;
            FrameLayout root = winterBattlepassLevelSetsLayoutMaximumBinding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            root.setVisibility(z ? 0 : 8);
            winterBattlepassLevelSetsLayoutMaximumBinding.buttonReturn.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    Winter2025BattlePassScreen.showLevelSetsPage$lambda$0$0(Winter2025BattlePassScreen.this, view);
                }
            });
            ArizonaBattlePassPurchaseController arizonaBattlePassPurchaseController = this.wildNightPurchase;
            if (z) {
                if (arizonaBattlePassPurchaseController != null) {
                    arizonaBattlePassPurchaseController.hidePages();
                }
                this.battlePassBinding.battlepassContainerBg.setImageResource(this.visualSkin.getMainBackground());
                return;
            } else if (arizonaBattlePassPurchaseController != null) {
                arizonaBattlePassPurchaseController.showLevels();
                return;
            } else {
                return;
            }
        }
        WinterBattlepassLayoutBinding winterBattlepassLayoutBinding = this.battlePassBinding;
        MainBattlePassInfo mainBattlePassInfo2 = this.battlePassInfo;
        if ((mainBattlePassInfo2 != null ? mainBattlePassInfo2.getLevel() : 0) >= 100) {
            winterBattlepassLayoutBinding.battlepassLevelSetsPageMaximum.getRoot().setVisibility(0);
            winterBattlepassLayoutBinding.battlepassLevelSetsPageMaximum.buttonReturn.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    Winter2025BattlePassScreen.showLevelSetsPage$lambda$1$0(Winter2025BattlePassScreen.this, view);
                }
            });
            winterBattlepassLayoutBinding.battlepassContainerBg.setImageResource(this.visualSkin.getTasksBackground());
            return;
        }
        if (!this.purchaseController.isLevelPageLocked()) {
            winterBattlepassLayoutBinding.battlepassLevelSetsPage.getRoot().setVisibility(0);
        }
        winterBattlepassLayoutBinding.battlepassContainerBg.setImageResource(this.visualSkin.getMainBackground());
    }

    public static final void showLevelSetsPage$lambda$0$0(Winter2025BattlePassScreen winter2025BattlePassScreen, View view) {
        winter2025BattlePassScreen.clickButtonMenuNavigation(NavItems.MAIN_PAGE);
    }

    public static final void showLevelSetsPage$lambda$1$0(Winter2025BattlePassScreen winter2025BattlePassScreen, View view) {
        winter2025BattlePassScreen.clickButtonMenuNavigation(NavItems.MAIN_PAGE);
    }

    private final void showBuyPremiumPage() {
        if (this.isWildNight) {
            ArizonaBattlePassPurchaseController arizonaBattlePassPurchaseController = this.wildNightPurchase;
            if (arizonaBattlePassPurchaseController != null) {
                arizonaBattlePassPurchaseController.showPremium();
                return;
            }
            return;
        }
        WinterBattlepassLayoutBinding winterBattlepassLayoutBinding = this.battlePassBinding;
        RodinaPremiumPage rodinaPremiumPage = this.rodinaPremiumPage;
        if (rodinaPremiumPage != null) {
            rodinaPremiumPage.setVisible(true);
            SAMPUIElement.notifyClick$default(this, 0, 28, null, 4, null);
        } else if (!this.purchaseController.isPremiumPageLocked()) {
            winterBattlepassLayoutBinding.battlepassLevelPremiumPage.getRoot().setVisibility(0);
        }
        winterBattlepassLayoutBinding.battlepassContainerBg.setImageResource(this.visualSkin.getMainBackground());
    }

    private final void showConvertBattleCoinsPage() {
        if (this.supportsBattlePassCurrency) {
            WinterBattlepassLayoutBinding winterBattlepassLayoutBinding = this.battlePassBinding;
            winterBattlepassLayoutBinding.battlepassConvertBattlecoinsPage.getRoot().setVisibility(0);
            winterBattlepassLayoutBinding.battlepassContainerBg.setImageResource(this.visualSkin.getMainBackground());
        }
    }

    private final void setupCommonTasksInfo() {
        View container;
        View container2;
        View container3;
        BattlePassTasksPageViews tasksPage = this.battlePassUi.getTasksPage();
        tasksPage.getCommonTaskList().setAdapter(this.commonTasksAdapter);
        BattlePassTaskCategoryViews battlePassTaskCategoryViews = tasksPage.getCategories().get(CategoryType.DAILY);
        if (battlePassTaskCategoryViews != null && (container3 = battlePassTaskCategoryViews.getContainer()) != null) {
            container3.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    Winter2025BattlePassScreen.setupCommonTasksInfo$lambda$0$0(Winter2025BattlePassScreen.this, view);
                }
            });
        }
        if (!UtilsKt.isArizonaType()) {
            BattlePassTaskCategoryViews battlePassTaskCategoryViews2 = tasksPage.getCategories().get(CategoryType.PREMIUM);
            if (battlePassTaskCategoryViews2 != null && (container2 = battlePassTaskCategoryViews2.getContainer()) != null) {
                container2.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        Winter2025BattlePassScreen.setupCommonTasksInfo$lambda$0$1(Winter2025BattlePassScreen.this, view);
                    }
                });
            }
        } else {
            BattlePassTaskCategoryViews battlePassTaskCategoryViews3 = tasksPage.getCategories().get(CategoryType.PREMIUM);
            if (battlePassTaskCategoryViews3 != null && (container = battlePassTaskCategoryViews3.getContainer()) != null) {
                container.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        Winter2025BattlePassScreen.setupCommonTasksInfo$lambda$0$2(Winter2025BattlePassScreen.this, view);
                    }
                });
            }
        }
        tasksPage.getBuyLevelsButton().setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                Winter2025BattlePassScreen.setupCommonTasksInfo$lambda$0$3(Winter2025BattlePassScreen.this, view);
            }
        });
        tasksPage.getBuyPremiumButton().setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                Winter2025BattlePassScreen.setupCommonTasksInfo$lambda$0$4(Winter2025BattlePassScreen.this, view);
            }
        });
    }

    public static final void setupCommonTasksInfo$lambda$0$0(Winter2025BattlePassScreen winter2025BattlePassScreen, View view) {
        selectTaskCategory$default(winter2025BattlePassScreen, CategoryType.DAILY, null, 2, null);
    }

    public static final void setupCommonTasksInfo$lambda$0$1(Winter2025BattlePassScreen winter2025BattlePassScreen, View view) {
        selectTaskCategory$default(winter2025BattlePassScreen, CategoryType.PREMIUM, null, 2, null);
    }

    public static final void setupCommonTasksInfo$lambda$0$2(Winter2025BattlePassScreen winter2025BattlePassScreen, View view) {
        SAMPUIElement.notifyClick$default(winter2025BattlePassScreen, 0, 25, null, 4, null);
    }

    public static final void setupCommonTasksInfo$lambda$0$3(Winter2025BattlePassScreen winter2025BattlePassScreen, View view) {
        winter2025BattlePassScreen.openPageFromUser(NavItems.LEVEL_SETS);
    }

    public static final void setupCommonTasksInfo$lambda$0$4(Winter2025BattlePassScreen winter2025BattlePassScreen, View view) {
        winter2025BattlePassScreen.openPageFromUser(NavItems.BUY_PREMIUM);
    }

    static void selectTaskCategory$default(Winter2025BattlePassScreen winter2025BattlePassScreen, CategoryType categoryType, Integer num, int i, Object obj) {
        if ((i & 2) != 0) {
            num = null;
        }
        winter2025BattlePassScreen.selectTaskCategory(categoryType, num);
    }

    private final void selectTaskCategory(CategoryType categoryType, Integer num) {
        if (UtilsKt.isArizonaType()) {
            categoryType = CategoryType.DAILY;
        }
        updateTaskCategoryTheme(categoryType);
        filterListForSelectedTask(categoryType, num);
        CommonTaskInfo selectedTask = this.commonTasksAdapter.selectedTask();
        if (selectedTask == null) {
            selectedTask = (CommonTaskInfo) CollectionsKt.firstOrNull((List<? extends Object>) this.commonTasksAdapter.getCurrentTasksList());
        }
        if (selectedTask != null) {
            showSelectedTask(selectedTask, categoryType);
            return;
        }
        this.battlePassUi.getTasksPage().getCurrentTaskContainer().setVisibility(8);
        this.rewardsTasksAdapter.setRewards(CollectionsKt.emptyList());
    }

    private final void openBackendRequestedPage(String str) {
        NavItems navItems;
        BattlePassOpenPage fromPayload = BattlePassOpenPage.Companion.fromPayload(str);
        int i = fromPayload == null ? -1 : WhenMappings.$EnumSwitchMapping$3[fromPayload.ordinal()];
        if (i != -1) {
            if (i == 1) {
                navItems = NavItems.LEVEL_SETS;
            } else if (i != 2) {
                throw new NoWhenBranchMatchedException();
            } else {
                navItems = NavItems.TASKS_PAGE;
            }
            if (!isOnScreen()) {
                setVisibility(true);
                bringToFront();
            }
            clickButtonMenuNavigation(navItems);
        }
    }

    static void filterListForSelectedTask$default(Winter2025BattlePassScreen winter2025BattlePassScreen, CategoryType categoryType, Integer num, int i, Object obj) {
        if ((i & 2) != 0) {
            num = null;
        }
        winter2025BattlePassScreen.filterListForSelectedTask(categoryType, num);
    }

    private final void filterListForSelectedTask(CategoryType categoryType, Integer num) {
        Object obj;
        if (UtilsKt.isArizonaType()) {
            if (this.arizonaMissionsState.isLoading() || this.arizonaMissionsState.isAwaitingProgressSnapshot()) {
                applyTasksListVisibility(false, true);
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : this.commonTasksAdapter.getAllTasksList()) {
                if (((CommonTaskInfo) obj2).isVisible()) {
                    arrayList.add(obj2);
                }
            }
            applyTasksListVisibility$default(this, arrayList.isEmpty(), false, 2, null);
            this.commonTasksAdapter.filterList(CategoryType.DAILY, true, num);
            return;
        }
        for (CommonTaskInfo commonTaskInfo : this.commonTasksAdapter.getAllTasksList()) {
            Iterator<T> it = (categoryType == CategoryType.DAILY ? this._usualTasks : this._premTasks).iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                ActualTask actualTask = (ActualTask) obj;
                if (actualTask.getId() == commonTaskInfo.getId() && Intrinsics.areEqual(actualTask.getCategoryId(), commonTaskInfo.getCategoryId())) {
                    break;
                }
            }
            ActualTask actualTask2 = (ActualTask) obj;
            if (actualTask2 != null) {
                commonTaskInfo.setVisible(actualTask2.getVisible() == 1);
                commonTaskInfo.setCurrentProgress(actualTask2.getProgress());
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : this.commonTasksAdapter.getAllTasksList()) {
            CommonTaskInfo commonTaskInfo2 = (CommonTaskInfo) obj3;
            if (commonTaskInfo2.getCategoryType() == categoryType.getValue() && commonTaskInfo2.isVisible()) {
                arrayList2.add(obj3);
            }
        }
        applyTasksListVisibility$default(this, arrayList2.isEmpty(), false, 2, null);
        CommonTasksAdapter.filterList$default(this.commonTasksAdapter, categoryType, false, null, 6, null);
    }

    static void applyTasksListVisibility$default(Winter2025BattlePassScreen winter2025BattlePassScreen, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z2 = false;
        }
        winter2025BattlePassScreen.applyTasksListVisibility(z, z2);
    }

    private final void applyTasksListVisibility(boolean z, boolean z2) {
        BattlePassTasksPageViews tasksPage = this.battlePassUi.getTasksPage();
        tasksPage.getLoadingState().setVisibility(z2 ? 0 : 8);
        if (z2) {
            tasksPage.getEmptyState().setVisibility(8);
            tasksPage.getCurrentTaskContainer().setVisibility(8);
            tasksPage.getCommonTaskList().setVisibility(8);
        } else if (z) {
            tasksPage.getEmptyState().setVisibility(0);
            tasksPage.getCurrentTaskContainer().setVisibility(8);
            tasksPage.getCommonTaskList().setVisibility(8);
        } else {
            tasksPage.getEmptyState().setVisibility(8);
            tasksPage.getCommonTaskList().setVisibility(0);
        }
    }

    public final void showTasksEmptySafeState() {
        this.commonTasksAdapter.clearAllTasksList();
        this.rewardsTasksAdapter.setRewards(CollectionsKt.emptyList());
        applyTasksListVisibility$default(this, true, false, 2, null);
    }

    private final void showTasksLoadingState() {
        this.commonTasksAdapter.clearAllTasksList();
        this.rewardsTasksAdapter.setRewards(CollectionsKt.emptyList());
        applyTasksListVisibility(false, true);
    }

    private final void updateTaskCategoryTheme(CategoryType categoryType) {
        this.battlePassUi.applyTaskCategoryState(categoryType, this.colorText, this.navigationInactiveTextColor);
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void updateMainPageInfo(ru.mrlargha.feature.battlepassWinter2025.data.MainBattlePassInfo r12) {
        /*
            Method dump skipped, instructions count: 523
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.feature.battlepassWinter2025.Winter2025BattlePassScreen.updateMainPageInfo(ru.mrlargha.feature.battlepassWinter2025.data.MainBattlePassInfo):void");
    }

    private final void updateLevelInfoOnPages() {
        MainBattlePassInfo mainBattlePassInfo = this.battlePassInfo;
        if (mainBattlePassInfo == null) {
            return;
        }
        BattlePassMainPageViews mainPage = this.battlePassUi.getMainPage();
        mainPage.getLevelText().setText(String.valueOf(mainBattlePassInfo.getLevel()));
        mainPage.getExperienceText().setText(this.battlePassUi.formatExperience(mainBattlePassInfo.getExp(), mainBattlePassInfo.getMaxExp()));
        mainPage.getExperienceProgress().setMax(20);
        mainPage.getExperienceProgress().setProgress((mainBattlePassInfo.getExp() - mainBattlePassInfo.getMaxExp()) + 20);
        if (this.isWildNight) {
            mainPage.getExperienceProgress().setMax(RangesKt.coerceAtLeast(mainBattlePassInfo.getMaxExp(), 1));
            mainPage.getExperienceProgress().setProgress(RangesKt.coerceAtLeast(mainBattlePassInfo.getExp(), 0));
        }
        BattlePassTasksPageViews tasksPage = this.battlePassUi.getTasksPage();
        tasksPage.getLevelText().setText(String.valueOf(mainBattlePassInfo.getLevel()));
        tasksPage.getExperienceText().setText(this.battlePassUi.formatExperience(mainBattlePassInfo.getExp(), mainBattlePassInfo.getMaxExp()));
        tasksPage.getExperienceProgress().setMax(mainBattlePassInfo.getMaxExp());
        tasksPage.getExperienceProgress().setProgress(mainBattlePassInfo.getExp());
        WinterBattlepassLevelSetsLayoutBinding winterBattlepassLevelSetsLayoutBinding = this.battlePassBinding.battlepassLevelSetsPage;
    }

    private final void setPremiumTaskLockVisible(boolean z) {
        this.battlePassUi.getTasksPage().getPremiumLockContainer().setVisibility(z ? 0 : 8);
        if (z) {
            showPremiumTaskLockFallback();
        }
    }

    private final void showPremiumTaskLockFallback() {
        BattlePassTasksPageViews tasksPage = this.battlePassUi.getTasksPage();
        CustomCardView.setBackground$default(tasksPage.getPremiumLockContainer(), this.premiumTaskLockBgStartColor, this.premiumTaskLockBgEndColor, Integer.valueOf(this.premiumTaskLockGradientAngle), null, 8, null);
        tasksPage.getPremiumLockContainer().setBackgroundAlpha(100);
    }

    private final boolean updatePremiumTaskLock(CategoryType categoryType) {
        MainBattlePassInfo mainBattlePassInfo;
        boolean z = (categoryType != CategoryType.PREMIUM || (mainBattlePassInfo = this.battlePassInfo) == null || mainBattlePassInfo.isPremium()) ? false : true;
        setPremiumTaskLockVisible(z);
        return z;
    }

    private final void showSelectedTask(final CommonTaskInfo commonTaskInfo, final CategoryType categoryType) {
        BattlePassTasksPageViews tasksPage = this.battlePassUi.getTasksPage();
        tasksPage.getTitleText().setText(commonTaskInfo.getTitle());
        tasksPage.getDescriptionText().setText(commonTaskInfo.getHint());
        tasksPage.getProgressCountText().setText(commonTaskInfo.validCurrentProgress() + "/" + commonTaskInfo.getTotalProgress());
        tasksPage.getProgressPercentText().setText((commonTaskInfo.getTotalProgress() > 0 ? (int) ((commonTaskInfo.validCurrentProgress() / commonTaskInfo.getTotalProgress()) * 100.0f) : 0) + "%");
        if (commonTaskInfo.validCurrentProgress() == commonTaskInfo.getTotalProgress()) {
            tasksPage.getProgressDoneContainer().setVisibility(0);
            tasksPage.getProgressPercentText().setVisibility(8);
        } else {
            tasksPage.getProgressDoneContainer().setVisibility(8);
            tasksPage.getProgressPercentText().setVisibility(0);
        }
        tasksPage.getProgressBar().setMax(commonTaskInfo.getTotalProgress());
        tasksPage.getProgressBar().setProgress(commonTaskInfo.getCurrentProgress());
        this.rewardsTasksAdapter.setRewards(commonTaskInfo.getRewards());
        if (commonTaskInfo.getCurrentProgress() == commonTaskInfo.getTotalProgress()) {
            tasksPage.getProgressBar().setProgressTintList(ColorStateList.valueOf(this.colorMaxProgress));
            tasksPage.getProgressCountText().setTextColor(this.colorMaxProgress);
        } else {
            tasksPage.getProgressBar().setProgressTintList(ColorStateList.valueOf(this.taskProgressColor));
            tasksPage.getProgressCountText().setTextColor(getTaskProgressTextColor());
        }
        if (UtilsKt.isArizonaType()) {
            String buttonNameInfo = commonTaskInfo.getButtonNameInfo();
            String obj = buttonNameInfo != null ? StringsKt.trim((CharSequence) buttonNameInfo).toString() : null;
            if (obj == null) {
                obj = "";
            }
            String str = obj;
            tasksPage.getClaimButton().setVisibility(str.length() > 0 ? 0 : 8);
            tasksPage.getClaimButtonText().setText(str);
            tasksPage.getClaimButton().setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    Winter2025BattlePassScreen.showSelectedTask$lambda$0$0(Winter2025BattlePassScreen.this, commonTaskInfo, view);
                }
            });
        } else {
            if (commonTaskInfo.getTotalProgress() <= 0 || commonTaskInfo.getCurrentProgress() < commonTaskInfo.getTotalProgress()) {
                r3 = false;
            }
            tasksPage.getClaimButton().setVisibility(0);
            tasksPage.getClaimButton().setAlpha(r3 ? 1.0f : 0.5f);
            tasksPage.getClaimButton().setEnabled(r3);
            tasksPage.getClaimButton().setOnClickListener(r3 ? new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    Winter2025BattlePassScreen.showSelectedTask$lambda$0$1(Winter2025BattlePassScreen.this, categoryType, commonTaskInfo, view);
                }
            } : null);
            tasksPage.getClaimButton().setClickable(r3);
        }
        if (updatePremiumTaskLock(categoryType)) {
            tasksPage.getClaimButton().setOnClickListener(null);
        }
        tasksPage.getCurrentTaskContainer().setVisibility(0);
    }

    public static final void showSelectedTask$lambda$0$0(Winter2025BattlePassScreen winter2025BattlePassScreen, CommonTaskInfo commonTaskInfo, View view) {
        SAMPUIElement.notifyClick$default(winter2025BattlePassScreen, commonTaskInfo.getId(), 31, null, 4, null);
    }

    public static final void showSelectedTask$lambda$0$1(Winter2025BattlePassScreen winter2025BattlePassScreen, CategoryType categoryType, CommonTaskInfo commonTaskInfo, View view) {
        winter2025BattlePassScreen.notifyClick(1, -1, StringKt.toStringJson(new RewardGetRequest(categoryType.getValue(), commonTaskInfo.getId())));
    }

    private final void showTaskInfo(CommonTaskInfo commonTaskInfo, int i) {
        CategoryType fromCategoryId;
        if (UtilsKt.isArizonaType()) {
            fromCategoryId = CategoryType.DAILY;
        } else {
            fromCategoryId = CategoryType.Companion.fromCategoryId(commonTaskInfo.getCategoryType());
        }
        this.commonTasksAdapter.selectTask(i);
        showSelectedTask(commonTaskInfo, fromCategoryId);
    }

    private final void updateCoins(BattlePassUpdateCoinsData battlePassUpdateCoinsData) {
        TextView passCoinsText;
        if (this.supportsBattlePassCurrency) {
            this.battlePassBinding.textBuyBattlePoints.setText(String.valueOf(battlePassUpdateCoinsData.getPassCoins()));
            MainBattlePassInfo mainBattlePassInfo = this.battlePassInfo;
            if (mainBattlePassInfo != null) {
                mainBattlePassInfo.setPassCoins(battlePassUpdateCoinsData.getPassCoins());
            }
        }
        this.battlePassUi.getNavigation().getCurrencyText().setText(this.battlePassUi.formatAzCoins(battlePassUpdateCoinsData.getAzCoins()));
        MainBattlePassInfo mainBattlePassInfo2 = this.battlePassInfo;
        if (mainBattlePassInfo2 != null) {
            mainBattlePassInfo2.setAzCoins(battlePassUpdateCoinsData.getAzCoins());
        }
        if (this.wildNightCoins) {
            MainBattlePassInfo mainBattlePassInfo3 = this.battlePassInfo;
            if (mainBattlePassInfo3 != null) {
                mainBattlePassInfo3.setPassCoins(battlePassUpdateCoinsData.getPassCoins());
            }
            WildNightBattlePassViews wildNight = this.battlePassUi.getWildNight();
            if (wildNight == null || (passCoinsText = wildNight.getPassCoinsText()) == null) {
                return;
            }
            passCoinsText.setText(this.battlePassUi.formatAzCoins(battlePassUpdateCoinsData.getPassCoins()));
        }
    }

    public final void updateCommonTaskItems(List<CommonTaskInfo> list) {
        this.commonTasksAdapter.addAllTasks(list);
    }

    private final void updateTasks(List<ActualTask> list) {
        if (UtilsKt.isArizonaType()) {
            updateArizonaTasksProgress(list);
            return;
        }
        ActualTask actualTask = (ActualTask) CollectionsKt.firstOrNull((List<? extends Object>) list);
        if (Intrinsics.areEqual(actualTask != null ? actualTask.getCategoryId() : null, "daily")) {
            this._usualTasks = list;
        }
        ActualTask actualTask2 = (ActualTask) CollectionsKt.firstOrNull((List<? extends Object>) list);
        if (Intrinsics.areEqual(actualTask2 != null ? actualTask2.getCategoryId() : null, ArizonaBattlePassContract.PAGE_PREMIUM)) {
            this._premTasks = list;
        }
        BuildersKt__Builders_commonKt.launch$default(this.client.getScope(), Dispatchers.getIO(), null, new Winter2025BattlePassScreen$updateTasks$1(this, null), 2, null);
    }

    private final void updateArizonaTasksProgress(List<ActualTask> list) {
        this.arizonaMissionsState.replaceProgress(list);
        this._usualTasks = this.arizonaMissionsState.getProgress();
        this._premTasks = CollectionsKt.emptyList();
        MainBattlePassInfo mainBattlePassInfo = this.battlePassInfo;
        Integer valueOf = mainBattlePassInfo != null ? Integer.valueOf(mainBattlePassInfo.getPremium()) : null;
        if (valueOf != null) {
            ensureArizonaMissionsForPremium(valueOf.intValue());
        }
        if (this.arizonaMissionsState.getHasTable()) {
            publishArizonaMissionsToUi(true);
        }
    }

    private final void ensureArizonaMissionsForPremium(int i) {
        int clampPremiumTier = ArizonaMissionTableKeys.INSTANCE.clampPremiumTier(i);
        boolean needsLoad = this.arizonaMissionsState.needsLoad(clampPremiumTier);
        ArizonaMissionsState arizonaMissionsState = this.arizonaMissionsState;
        if (!needsLoad) {
            if (arizonaMissionsState.getHasTable() && this.commonTasksAdapter.getAllTasksList().isEmpty()) {
                publishArizonaMissionsToUi$default(this, false, 1, null);
                return;
            }
            return;
        }
        if (arizonaMissionsState.shouldClearVisibleForTier(clampPremiumTier)) {
            this._taskUsualData = CollectionsKt.emptyList();
            this._taskPremData = CollectionsKt.emptyList();
        }
        showTasksLoadingState();
        loadArizonaMissionTable(clampPremiumTier);
    }

    private final void loadArizonaMissionTable(int i) {
        BuildersKt__Builders_commonKt.launch$default(this.client.getScope(), Dispatchers.getIO(), null, new Winter2025BattlePassScreen$loadArizonaMissionTable$1(this, this.arizonaMissionsState.beginTierLoad(i), ArizonaMissionTableKeys.INSTANCE.tableKeyForPremium(i), null), 2, null);
    }

    static void publishArizonaMissionsToUi$default(Winter2025BattlePassScreen winter2025BattlePassScreen, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        winter2025BattlePassScreen.publishArizonaMissionsToUi(z);
    }

    public final void publishArizonaMissionsToUi(boolean z) {
        if (this.arizonaMissionsState.isAwaitingProgressSnapshot()) {
            showTasksLoadingState();
            return;
        }
        Integer selectedTaskId = this.commonTasksAdapter.selectedTaskId();
        if (!z) {
            selectedTaskId = null;
        }
        List<CommonTaskInfo> applyProgressToMissions = this.arizonaMissionsState.applyProgressToMissions();
        if (applyProgressToMissions.isEmpty()) {
            showTasksEmptySafeState();
            return;
        }
        updateCommonTaskItems(applyProgressToMissions);
        if (this.currentNavItem == NavItems.TASKS_PAGE) {
            selectTaskCategory(CategoryType.DAILY, selectedTaskId);
        }
    }

    public final void updateLevelItems(List<Pair<AwardItemData, AwardItemData>> list) {
        List<Pair<AwardItemData, AwardItemData>> list2;
        boolean z;
        MainBattlePassInfo mainBattlePassInfo = this.battlePassInfo;
        int exp = mainBattlePassInfo != null ? (mainBattlePassInfo.getExp() - mainBattlePassInfo.getMaxExp()) + 20 : 0;
        LevelItemsAdapter levelItemsAdapter = this.levelItemsAdapter;
        int level = mainBattlePassInfo != null ? mainBattlePassInfo.getLevel() : 0;
        boolean isArizonaType = UtilsKt.isArizonaType();
        if (mainBattlePassInfo == null || !mainBattlePassInfo.isPremium()) {
            list2 = list;
            z = false;
        } else {
            list2 = list;
            z = true;
        }
        levelItemsAdapter.setData(list2, level, exp, isArizonaType, z);
        scrollLevelListToCurrentLevel();
    }

    private final void scrollLevelListToCurrentLevel() {
        MainBattlePassInfo mainBattlePassInfo;
        if (this.pendingLevelListScroll && this.battlePassUi.getSuperPrizesEnabled() && (mainBattlePassInfo = this.battlePassInfo) != null) {
            int level = mainBattlePassInfo.getLevel();
            int itemCount = this.levelItemsAdapter.getItemCount();
            if (itemCount == 0) {
                return;
            }
            this.pendingLevelListScroll = false;
            RecyclerView.LayoutManager layoutManager = this.battlePassBinding.levelItemsRc.getLayoutManager();
            LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
            if (linearLayoutManager == null) {
                return;
            }
            linearLayoutManager.scrollToPositionWithOffset(RangesKt.coerceIn(level - 1, 0, itemCount - 1), 0);
        }
    }

    private final void updateLogo() {
        int logo;
        MainBattlePassInfo mainBattlePassInfo = this.battlePassInfo;
        int premium = mainBattlePassInfo != null ? mainBattlePassInfo.getPremium() : -1;
        if (premium == 0) {
            logo = this.visualSkin.getLogo();
        } else if (premium == 1) {
            logo = this.visualSkin.getPremiumLogo();
        } else {
            BattlePassVisualSkin battlePassVisualSkin = this.visualSkin;
            if (premium == 2) {
                logo = battlePassVisualSkin.getPremiumPlusLogo();
            } else {
                logo = battlePassVisualSkin.getLogo();
            }
        }
        this.battlePassBinding.logo.setImageResource(logo);
        this.battlePassBinding.battlepassLevelSetsPageMaximum.logo.setImageResource(logo);
    }

    private final void onClaimItem(boolean z, int i) {
        notifyClick(0, 3, i + ", " + (z ? 1 : 0));
    }

    public final void requestRewardDescription(View view, int i, boolean z) {
        MainBattlePassInfo mainBattlePassInfo;
        int i2 = 1;
        if (this.isWildNight && z && ((mainBattlePassInfo = this.battlePassInfo) == null || !mainBattlePassInfo.isPremium())) {
            onClaimItem(true, i);
            return;
        }
        PopupWindow popupWindow = this.premiumRewardDescriptionPopup;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
        this.premiumRewardDescriptionPopup = null;
        this.pendingPremiumRewardDescription = TuplesKt.to(view, Integer.valueOf(i));
        notifyClick((UtilsKt.isArizonaType() && z) ? 0 : 0, 26, String.valueOf(i));
    }

    private final void showPremiumRewardDescription(String str) {
        Pair<? extends View, Integer> pair = this.pendingPremiumRewardDescription;
        if (pair == null) {
            return;
        }
        View component1 = pair.component1();
        int intValue = pair.component2().intValue();
        this.pendingPremiumRewardDescription = null;
        String str2 = str;
        if (!StringsKt.isBlank(str2) && component1.isAttachedToWindow() && Intrinsics.areEqual(component1.getTag(), Integer.valueOf(intValue))) {
            final PopupWindow showBattlePassHint = BattlePassHintPopupKt.showBattlePassHint(this.visualContext, component1, str2);
            showBattlePassHint.setOnDismissListener(new PopupWindow.OnDismissListener() {
                @Override
                public final void onDismiss() {
                    Winter2025BattlePassScreen.showPremiumRewardDescription$lambda$0(Winter2025BattlePassScreen.this, showBattlePassHint);
                }
            });
            this.premiumRewardDescriptionPopup = showBattlePassHint;
        }
    }

    static final void showPremiumRewardDescription$lambda$0(Winter2025BattlePassScreen winter2025BattlePassScreen, PopupWindow popupWindow) {
        if (winter2025BattlePassScreen.premiumRewardDescriptionPopup == popupWindow) {
            winter2025BattlePassScreen.premiumRewardDescriptionPopup = null;
        }
    }

    private final void updateBattlePassPremium(List<BattlePassPremiumData> list) {
        this.purchaseController.updateBattlePassPremium(list);
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean handleWildNightMessage(java.lang.String r5, int r6) {
        /*
            Method dump skipped, instructions count: 527
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.feature.battlepassWinter2025.Winter2025BattlePassScreen.handleWildNightMessage(java.lang.String, int):boolean");
    }

    private final boolean handleRodinaContractMessage(String str, int i) {
        RodinaPremiumPage rodinaPremiumPage;
        ArrayList arrayList;
        BattlePassRatingPage ratingPage;
        BattlePassRatingPage ratingPage2;
        RodinaGiftDialog rodinaGiftDialog;
        Object obj = null;
        switch (i) {
            case 23:
                if (MapperKt.isJsonValid(str) && !Intrinsics.areEqual(str, AbstractJsonLexerKt.NULL) && !Intrinsics.areEqual(str, "{}") && str.length() != 0) {
                    try {
                        obj = MapperKt.getGson().fromJson(str, (Class<Object>) RodinaPremiumScreenData.class);
                    } catch (JsonParseException unused) {
                    }
                }
                RodinaPremiumScreenData rodinaPremiumScreenData = (RodinaPremiumScreenData) obj;
                if (rodinaPremiumScreenData == null || (rodinaPremiumPage = this.rodinaPremiumPage) == null) {
                    return true;
                }
                rodinaPremiumPage.bind(rodinaPremiumScreenData);
                return true;
            case 24:
                BattlePassSuperPrizeAdapter battlePassSuperPrizeAdapter = this.superPrizeAdapter;
                if (MapperKt.isJsonValid(str)) {
                    JsonArray asJsonArray = ((JsonElement) MapperKt.getGson().fromJson(str, (Class<Object>) JsonElement.class)).getAsJsonArray();
                    Intrinsics.checkNotNull(asJsonArray);
                    JsonArray<JsonElement> jsonArray = asJsonArray;
                    ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(jsonArray, 10));
                    for (JsonElement jsonElement : jsonArray) {
                        arrayList2.add(MapperKt.getGson().fromJson(jsonElement, (Class<Object>) RodinaSuperPrizeData.class));
                    }
                    arrayList = arrayList2;
                } else {
                    arrayList = CollectionsKt.emptyList();
                }
                battlePassSuperPrizeAdapter.setData(arrayList);
                return true;
            case 25:
                if (MapperKt.isJsonValid(str) && !Intrinsics.areEqual(str, AbstractJsonLexerKt.NULL) && !Intrinsics.areEqual(str, "{}") && str.length() != 0) {
                    try {
                        obj = MapperKt.getGson().fromJson(str, (Class<Object>) RodinaRatingHeader.class);
                    } catch (JsonParseException unused2) {
                    }
                }
                RodinaRatingHeader rodinaRatingHeader = (RodinaRatingHeader) obj;
                if (rodinaRatingHeader == null || (ratingPage = this.battlePassUi.getRatingPage()) == null) {
                    return true;
                }
                ratingPage.onHeader(rodinaRatingHeader);
                return true;
            case 26:
                if (MapperKt.isJsonValid(str) && !Intrinsics.areEqual(str, AbstractJsonLexerKt.NULL) && !Intrinsics.areEqual(str, "{}") && str.length() != 0) {
                    try {
                        obj = MapperKt.getGson().fromJson(str, (Class<Object>) RodinaRatingRows.class);
                    } catch (JsonParseException unused3) {
                    }
                }
                RodinaRatingRows rodinaRatingRows = (RodinaRatingRows) obj;
                if (rodinaRatingRows == null || (ratingPage2 = this.battlePassUi.getRatingPage()) == null) {
                    return true;
                }
                ratingPage2.onRows(rodinaRatingRows);
                return true;
            case 27:
                if (MapperKt.isJsonValid(str) && !Intrinsics.areEqual(str, AbstractJsonLexerKt.NULL) && !Intrinsics.areEqual(str, "{}") && str.length() != 0) {
                    try {
                        obj = MapperKt.getGson().fromJson(str, (Class<Object>) RodinaGiftCheckResult.class);
                    } catch (JsonParseException unused4) {
                    }
                }
                RodinaGiftCheckResult rodinaGiftCheckResult = (RodinaGiftCheckResult) obj;
                if (rodinaGiftCheckResult == null || (rodinaGiftDialog = this.rodinaGiftDialog) == null) {
                    return true;
                }
                rodinaGiftDialog.onCheckResult(rodinaGiftCheckResult);
                return true;
            case 28:
                if (MapperKt.isJsonValid(str) && !Intrinsics.areEqual(str, AbstractJsonLexerKt.NULL) && !Intrinsics.areEqual(str, "{}") && str.length() != 0) {
                    try {
                        obj = MapperKt.getGson().fromJson(str, (Class<Object>) RodinaOpenPageData.class);
                    } catch (JsonParseException unused5) {
                    }
                }
                RodinaOpenPageData rodinaOpenPageData = (RodinaOpenPageData) obj;
                if (rodinaOpenPageData != null) {
                    openRodinaPage(rodinaOpenPageData);
                    return true;
                }
                return true;
            default:
                return false;
        }
    }

    private final void openRodinaPage(RodinaOpenPageData rodinaOpenPageData) {
        if (!isOnScreen()) {
            setVisibility(true);
            bringToFront();
        }
        String page = rodinaOpenPageData.getPage();
        if (page != null) {
            int hashCode = page.hashCode();
            if (hashCode == -938102371) {
                if (page.equals(ArizonaBattlePassContract.PAGE_RATING)) {
                    openRatingPage(BattlePassRatingScope.Companion.fromFilter(rodinaOpenPageData.getFilter()));
                }
            } else if (hashCode == -318452137) {
                if (page.equals(ArizonaBattlePassContract.PAGE_PREMIUM)) {
                    clickButtonMenuNavigation(NavItems.BUY_PREMIUM);
                }
            } else if (hashCode == 3343801 && page.equals(JvmProtoBufUtil.DEFAULT_MODULE_NAME)) {
                clickButtonMenuNavigation(NavItems.MAIN_PAGE);
            }
        }
    }

    public final void showHint(View view, CharSequence charSequence) {
        PopupWindow popupWindow = this.hintPopup;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
        this.hintPopup = BattlePassHintPopupKt.showBattlePassHint(this.visualContext, view, charSequence);
    }

    private final void dismissPremiumRewardDescription() {
        this.pendingPremiumRewardDescription = null;
        PopupWindow popupWindow = this.premiumRewardDescriptionPopup;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
        this.premiumRewardDescriptionPopup = null;
    }

    private final void onQuality() {
        this.battlePassBinding.textBonus.setText("Качество будет определено при открытии сертификата.\nВы можете получить:\n- Хлам\n- Обычное\n- Идеальное");
        this.battlePassBinding.overlay.setVisibility(0);
        this.battlePassBinding.cardInfo.setVisibility(0);
    }

    private final void setWelcomeScreen() {
        final WinterBattlepassWelcomeLayoutBinding winterBattlepassWelcomeLayoutBinding = this.battlePassBinding.winterBattlepassWelcome;
        winterBattlepassWelcomeLayoutBinding.battlepassWelcomeContainerBg.setImageResource(this.visualSkin.getWelcomeBackground());
        winterBattlepassWelcomeLayoutBinding.logoWelcome.setImageResource(this.visualSkin.getWelcomeLogo());
        winterBattlepassWelcomeLayoutBinding.getRoot().setVisibility(0);
        refreshChromeVisibility();
        winterBattlepassWelcomeLayoutBinding.getRoot().setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                Winter2025BattlePassScreen.setWelcomeScreen$lambda$0$0(view);
            }
        });
        winterBattlepassWelcomeLayoutBinding.backWelcomeButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                Winter2025BattlePassScreen.setWelcomeScreen$lambda$0$1(WinterBattlepassWelcomeLayoutBinding.this, this, view);
            }
        });
        winterBattlepassWelcomeLayoutBinding.btnGetInfoWinterWelcome.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                Winter2025BattlePassScreen.setWelcomeScreen$lambda$0$2(Winter2025BattlePassScreen.this, winterBattlepassWelcomeLayoutBinding, view);
            }
        });
        winterBattlepassWelcomeLayoutBinding.welcomePrice1.timerContainer.setVisibility(8);
        winterBattlepassWelcomeLayoutBinding.welcomePrice2.timerContainer.setVisibility(8);
        winterBattlepassWelcomeLayoutBinding.welcomePrice3.timerContainer.setVisibility(8);
        BattlePassWelcomeRewards welcomeRewards = this.visualSkin.getWelcomeRewards();
        winterBattlepassWelcomeLayoutBinding.welcomePrice1.oldPriseTitle.setText(welcomeRewards.getFirst());
        winterBattlepassWelcomeLayoutBinding.welcomePrice2.oldPriseTitle.setText(welcomeRewards.getSecond());
        winterBattlepassWelcomeLayoutBinding.welcomePrice3.oldPriseTitle.setText(welcomeRewards.getThird());
        winterBattlepassWelcomeLayoutBinding.welcomePrice1.rarity.setBackgroundColor(ContextCompat.getColor(getTargetActivity(), R.color.winter_bp_rarity_pink));
        winterBattlepassWelcomeLayoutBinding.welcomePrice3.rarity.setBackgroundColor(ContextCompat.getColor(getTargetActivity(), R.color.winter_bp_rarity_gold));
        winterBattlepassWelcomeLayoutBinding.welcomePrice2.rarity.setBackgroundColor(ContextCompat.getColor(getTargetActivity(), R.color.winter_bp_rarity_red));
        winterBattlepassWelcomeLayoutBinding.welcomePrice1.bg.setBackgroundResource(ru.mrlargha.commonui.R.drawable.rarity_red);
        winterBattlepassWelcomeLayoutBinding.welcomePrice2.bg.setBackgroundResource(ru.mrlargha.commonui.R.drawable.rarity_gold);
        winterBattlepassWelcomeLayoutBinding.welcomePrice3.bg.setBackgroundResource(ru.mrlargha.commonui.R.drawable.rarity_pink);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new Winter2025BattlePassScreen$setWelcomeScreen$1$4(this, winterBattlepassWelcomeLayoutBinding, null), 3, null);
    }

    public static final void setWelcomeScreen$lambda$0$1(WinterBattlepassWelcomeLayoutBinding winterBattlepassWelcomeLayoutBinding, Winter2025BattlePassScreen winter2025BattlePassScreen, View view) {
        winterBattlepassWelcomeLayoutBinding.getRoot().setVisibility(8);
        winter2025BattlePassScreen.refreshChromeVisibility();
        winter2025BattlePassScreen.setVisibility(false);
        SAMPUIElement.notifyClick$default(winter2025BattlePassScreen, 0, 10, null, 4, null);
    }

    public static final void setWelcomeScreen$lambda$0$2(Winter2025BattlePassScreen winter2025BattlePassScreen, WinterBattlepassWelcomeLayoutBinding winterBattlepassWelcomeLayoutBinding, View view) {
        if (UtilsKt.isArizonaType()) {
            SAMPUIElement.notifyClick$default(winter2025BattlePassScreen, 0, 24, null, 4, null);
            return;
        }
        winterBattlepassWelcomeLayoutBinding.getRoot().setVisibility(8);
        winter2025BattlePassScreen.refreshChromeVisibility();
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object loadWelcomePrize(android.widget.ImageView r6, java.lang.String r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof ru.mrlargha.feature.battlepassWinter2025.Winter2025BattlePassScreen$loadWelcomePrize$1
            if (r0 == 0) goto L14
            r0 = r8
            ru.mrlargha.feature.battlepassWinter2025.Winter2025BattlePassScreen$loadWelcomePrize$1 r0 = (ru.mrlargha.feature.battlepassWinter2025.Winter2025BattlePassScreen$loadWelcomePrize$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.label
            int r5 = r5 - r2
            r0.label = r5
            goto L19
        L14:
            ru.mrlargha.feature.battlepassWinter2025.Winter2025BattlePassScreen$loadWelcomePrize$1 r0 = new ru.mrlargha.feature.battlepassWinter2025.Winter2025BattlePassScreen$loadWelcomePrize$1
            r0.<init>(r5, r8)
        L19:
            java.lang.Object r5 = r0.result
            java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r0.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L4a
            if (r1 == r3) goto L3d
            if (r1 != r2) goto L35
            java.lang.Object r6 = r0.L$1
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r6 = r0.L$0
            android.widget.ImageView r6 = (android.widget.ImageView) r6
            kotlin.ResultKt.throwOnFailure(r5)
            return r5
        L35:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3d:
            java.lang.Object r6 = r0.L$1
            r7 = r6
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r6 = r0.L$0
            android.widget.ImageView r6 = (android.widget.ImageView) r6
            kotlin.ResultKt.throwOnFailure(r5)
            goto L6e
        L4a:
            kotlin.ResultKt.throwOnFailure(r5)
            boolean r5 = ru.mrlargha.commonui.utils.UtilsKt.isArizonaType()
            if (r5 != 0) goto L83
            kotlinx.coroutines.CoroutineDispatcher r5 = kotlinx.coroutines.Dispatchers.getIO()
            kotlin.coroutines.CoroutineContext r5 = (kotlin.coroutines.CoroutineContext) r5
            ru.mrlargha.feature.battlepassWinter2025.Winter2025BattlePassScreen$loadWelcomePrize$webp$1 r1 = new ru.mrlargha.feature.battlepassWinter2025.Winter2025BattlePassScreen$loadWelcomePrize$webp$1
            r4 = 0
            r1.<init>(r7, r4)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r0.L$0 = r6
            r0.L$1 = r7
            r0.label = r3
            java.lang.Object r5 = kotlinx.coroutines.BuildersKt.withContext(r5, r1, r0)
            if (r5 != r8) goto L6e
            goto Lac
        L6e:
            byte[] r5 = (byte[]) r5
            if (r5 == 0) goto L83
            r7 = r6
            android.view.View r7 = (android.view.View) r7
            com.bumptech.glide.RequestManager r7 = com.bumptech.glide.Glide.with(r7)
            com.bumptech.glide.RequestBuilder r5 = r7.load(r5)
            r5.into(r6)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L83:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.StringBuilder r5 = r5.append(r7)
            java.lang.String r1 = ".gif"
            java.lang.StringBuilder r5 = r5.append(r1)
            java.lang.String r5 = r5.toString()
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$0 = r1
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$1 = r7
            r0.label = r2
            java.lang.String r7 = "battlepass"
            java.lang.Object r5 = ru.mrlargha.commonui.utils.UtilsKt.loadGifFromZipAsync(r6, r7, r5, r0)
            if (r5 != r8) goto Lad
        Lac:
            return r8
        Lad:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.feature.battlepassWinter2025.Winter2025BattlePassScreen.loadWelcomePrize(android.widget.ImageView, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void showEventPreview(EventPreviewData eventPreviewData) {
        int color;
        String string;
        String obj;
        final WinterBattlepassWelcomeLayoutBinding winterBattlepassWelcomeLayoutBinding = this.battlePassBinding.winterBattlepassWelcome;
        winterBattlepassWelcomeLayoutBinding.getRoot().setVisibility(0);
        refreshChromeVisibility();
        winterBattlepassWelcomeLayoutBinding.getRoot().setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                Winter2025BattlePassScreen.showEventPreview$lambda$0$0(view);
            }
        });
        winterBattlepassWelcomeLayoutBinding.backWelcomeButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                Winter2025BattlePassScreen.showEventPreview$lambda$0$1(WinterBattlepassWelcomeLayoutBinding.this, this, view);
            }
        });
        winterBattlepassWelcomeLayoutBinding.btnGetInfoWinterWelcome.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                Winter2025BattlePassScreen.showEventPreview$lambda$0$2(Winter2025BattlePassScreen.this, view);
            }
        });
        Integer colorOrNull = toColorOrNull(eventPreviewData.getMainColor());
        if (colorOrNull != null) {
            color = colorOrNull.intValue();
        } else {
            color = ContextCompat.getColor(getTargetActivity(), this.isWildNight ? R.color.wild_night_accent : R.color.winter_bp_action_yellow);
        }
        winterBattlepassWelcomeLayoutBinding.welcomeTitle.setTextColorList(this.whiteColor, color);
        CustomTextView customTextView = winterBattlepassWelcomeLayoutBinding.welcomeTitle;
        if (this.isWildNight) {
            string = getTargetActivity().getString(R.string.wild_night_event_preview_description, new Object[]{seasonDaysText()});
        } else {
            string = getTargetActivity().getString(R.string.battlepass_event_preview_description_arizona);
        }
        Intrinsics.checkNotNull(string);
        customTextView.setFormattedText(string);
        winterBattlepassWelcomeLayoutBinding.welcomePremiumDescription.setTextColorList(this.whiteColor, color);
        CustomTextView customTextView2 = winterBattlepassWelcomeLayoutBinding.welcomePremiumDescription;
        String string2 = getTargetActivity().getString(this.isWildNight ? R.string.wild_night_event_preview_rewards_caption : R.string.battlepass_event_preview_rewards_caption_arizona);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        customTextView2.setFormattedText(string2);
        String buttonText = eventPreviewData.getButtonText();
        if (buttonText != null && (obj = StringsKt.trim((CharSequence) buttonText).toString()) != null) {
            if (obj.length() <= 0) {
                obj = null;
            }
            if (obj != null) {
                winterBattlepassWelcomeLayoutBinding.btnGetInfoWinterWelcome.setText(obj);
            }
        }
        Integer colorOrNull2 = toColorOrNull(eventPreviewData.getButtonColor());
        if (colorOrNull2 != null) {
            winterBattlepassWelcomeLayoutBinding.btnGetInfoWinterWelcome.setBackgroundTintList(ColorStateList.valueOf(colorOrNull2.intValue()));
        } else if (this.isWildNight) {
            winterBattlepassWelcomeLayoutBinding.btnGetInfoWinterWelcome.setBackgroundTintList(ColorStateList.valueOf(ContextCompat.getColor(getTargetActivity(), R.color.wild_night_action)));
            winterBattlepassWelcomeLayoutBinding.btnGetInfoWinterWelcome.setTextColor(ContextCompat.getColor(getTargetActivity(), R.color.wild_night_on_action));
        }
        ImageView battlepassWelcomeContainerBg = winterBattlepassWelcomeLayoutBinding.battlepassWelcomeContainerBg;
        Intrinsics.checkNotNullExpressionValue(battlepassWelcomeContainerBg, "battlepassWelcomeContainerBg");
        loadEventPreviewImage(battlepassWelcomeContainerBg, EVENT_PREVIEW_BACKGROUND_PATH, eventPreviewData.getBgImg(), this.visualSkin.getWelcomeBackground(), true);
        ImageView logoWelcome = winterBattlepassWelcomeLayoutBinding.logoWelcome;
        Intrinsics.checkNotNullExpressionValue(logoWelcome, "logoWelcome");
        loadEventPreviewImage$default(this, logoWelcome, EVENT_PREVIEW_LOGO_PATH, eventPreviewData.getLogo(), this.visualSkin.getWelcomeLogo(), false, 16, null);
        List<EventPreviewRewardData> rewards = eventPreviewData.getRewards();
        if (rewards == null) {
            rewards = CollectionsKt.emptyList();
        }
        WinterBattlepassRouletteOldPriseItemWelcomeBinding welcomePrice1 = winterBattlepassWelcomeLayoutBinding.welcomePrice1;
        Intrinsics.checkNotNullExpressionValue(welcomePrice1, "welcomePrice1");
        bindEventPreviewReward(welcomePrice1, (EventPreviewRewardData) CollectionsKt.getOrNull(rewards, 0));
        WinterBattlepassRouletteOldPriseItemWelcomeBinding welcomePrice2 = winterBattlepassWelcomeLayoutBinding.welcomePrice2;
        Intrinsics.checkNotNullExpressionValue(welcomePrice2, "welcomePrice2");
        bindEventPreviewReward(welcomePrice2, (EventPreviewRewardData) CollectionsKt.getOrNull(rewards, 1));
        WinterBattlepassRouletteOldPriseItemWelcomeBinding welcomePrice3 = winterBattlepassWelcomeLayoutBinding.welcomePrice3;
        Intrinsics.checkNotNullExpressionValue(welcomePrice3, "welcomePrice3");
        bindEventPreviewReward(welcomePrice3, (EventPreviewRewardData) CollectionsKt.getOrNull(rewards, 2));
    }

    public static final void showEventPreview$lambda$0$1(WinterBattlepassWelcomeLayoutBinding winterBattlepassWelcomeLayoutBinding, Winter2025BattlePassScreen winter2025BattlePassScreen, View view) {
        winterBattlepassWelcomeLayoutBinding.getRoot().setVisibility(8);
        winter2025BattlePassScreen.refreshChromeVisibility();
        winter2025BattlePassScreen.setVisibility(false);
        SAMPUIElement.notifyClick$default(winter2025BattlePassScreen, 0, 10, null, 4, null);
    }

    public static final void showEventPreview$lambda$0$2(Winter2025BattlePassScreen winter2025BattlePassScreen, View view) {
        SAMPUIElement.notifyClick$default(winter2025BattlePassScreen, 0, 24, null, 4, null);
    }

    private final String seasonDaysText() {
        long j;
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        MainBattlePassInfo mainBattlePassInfo = this.battlePassInfo;
        if (mainBattlePassInfo != null) {
            Long valueOf = Long.valueOf(mainBattlePassInfo.getTimestampTaskTime());
            if (valueOf.longValue() <= currentTimeMillis) {
                valueOf = null;
            }
            if (valueOf != null) {
                j = valueOf.longValue();
                int coerceAtLeast = (int) RangesKt.coerceAtLeast(((j - currentTimeMillis) + 86399) / SECONDS_IN_DAY, 1L);
                String quantityString = getTargetActivity().getResources().getQuantityString(R.plurals.wild_night_days, coerceAtLeast, Integer.valueOf(coerceAtLeast));
                Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
                return quantityString;
            }
        }
        j = SNOW_FRONTIER_END_SECONDS;
        int coerceAtLeast2 = (int) RangesKt.coerceAtLeast(((j - currentTimeMillis) + 86399) / SECONDS_IN_DAY, 1L);
        String quantityString2 = getTargetActivity().getResources().getQuantityString(R.plurals.wild_night_days, coerceAtLeast2, Integer.valueOf(coerceAtLeast2));
        Intrinsics.checkNotNullExpressionValue(quantityString2, "getQuantityString(...)");
        return quantityString2;
    }

    private final void bindEventPreviewReward(WinterBattlepassRouletteOldPriseItemWelcomeBinding winterBattlepassRouletteOldPriseItemWelcomeBinding, final EventPreviewRewardData eventPreviewRewardData) {
        LinearLayout root = winterBattlepassRouletteOldPriseItemWelcomeBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        root.setVisibility(eventPreviewRewardData != null ? 0 : 8);
        if (eventPreviewRewardData != null) {
            FrameLayout timerContainer = winterBattlepassRouletteOldPriseItemWelcomeBinding.timerContainer;
            Intrinsics.checkNotNullExpressionValue(timerContainer, "timerContainer");
            timerContainer.setVisibility(8);
            TextView textView = winterBattlepassRouletteOldPriseItemWelcomeBinding.oldPriseTitle;
            String title = eventPreviewRewardData.getTitle();
            if (title == null) {
                title = "";
            }
            textView.setText(title);
            Integer colorOrNull = toColorOrNull(eventPreviewRewardData.getRarity());
            if (colorOrNull != null) {
                int intValue = colorOrNull.intValue();
                winterBattlepassRouletteOldPriseItemWelcomeBinding.rarity.setBackgroundColor(intValue);
                FrameLayout frameLayout = winterBattlepassRouletteOldPriseItemWelcomeBinding.bg;
                GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, Color.argb(128, Color.red(intValue), Color.green(intValue), Color.blue(intValue))});
                gradientDrawable.setCornerRadius(getTargetActivity().getResources().getDimension(ru.mrlargha.commonui.R.dimen._8sdp));
                frameLayout.setBackground(gradientDrawable);
            } else {
                winterBattlepassRouletteOldPriseItemWelcomeBinding.bg.setBackgroundResource(R.drawable.winter_battlepass_roulette_bg_transparent_white);
            }
            winterBattlepassRouletteOldPriseItemWelcomeBinding.getRoot().setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    Winter2025BattlePassScreen.bindEventPreviewReward$lambda$0$1(EventPreviewRewardData.this, this, view);
                }
            });
            winterBattlepassRouletteOldPriseItemWelcomeBinding.getRoot().setClickable(eventPreviewRewardData.getId() != null);
            ImageView imagePrise = winterBattlepassRouletteOldPriseItemWelcomeBinding.imagePrise;
            Intrinsics.checkNotNullExpressionValue(imagePrise, "imagePrise");
            loadEventPreviewImage$default(this, imagePrise, EVENT_PREVIEW_PRIZE_PATH, eventPreviewRewardData.getImg(), ru.mrlargha.commonui.R.drawable.image_placeholder, false, 16, null);
        }
    }

    public static final void bindEventPreviewReward$lambda$0$1(EventPreviewRewardData eventPreviewRewardData, Winter2025BattlePassScreen winter2025BattlePassScreen, View view) {
        Integer id = eventPreviewRewardData.getId();
        if (id != null) {
            SAMPUIElement.notifyClick$default(winter2025BattlePassScreen, id.intValue(), 29, null, 4, null);
        }
    }

    static void loadEventPreviewImage$default(Winter2025BattlePassScreen winter2025BattlePassScreen, ImageView imageView, String str, String str2, int i, boolean z, int i2, Object obj) {
        if ((i2 & 16) != 0) {
            z = false;
        }
        winter2025BattlePassScreen.loadEventPreviewImage(imageView, str, str2, i, z);
    }

    private final void loadEventPreviewImage(ImageView imageView, String str, String str2, int i, boolean z) {
        String str3;
        if (str2 == null || (str3 = StringsKt.trim((CharSequence) str2).toString()) == null || str3.length() <= 0) {
            str3 = null;
        }
        if (str3 == null) {
            imageView.setImageResource(i);
            return;
        }
        if (!StringsKt.contains$default((CharSequence) StringsKt.substringAfterLast$default(str3, '/', (String) null, 2, (Object) null), '.', false, 2, (Object) null)) {
            str3 = str3 + ".webp";
        }
        RequestBuilder error = Glide.with(imageView).load(StringsKt.trimEnd(FirebaseConfigHelper.getProjectResourceUrl$default(FirebaseConfigHelper.INSTANCE, false, 1, null), '/') + "/" + str + "/" + str3).placeholder(i).error(i);
        Intrinsics.checkNotNullExpressionValue(error, "error(...)");
        RequestBuilder requestBuilder = error;
        RequestBuilder centerCrop = z ? requestBuilder.centerCrop() : requestBuilder.fitCenter();
        requestBuilder.into(imageView);
    }

    private final Integer toColorOrNull(String str) {
        Object mNconstructorimpl;
        try {
            Result.Companion companion = Result.Companion;
            mNconstructorimpl = Result.mNconstructorimpl(Integer.valueOf(Color.parseColor(str != null ? StringsKt.trim((CharSequence) str).toString() : null)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            mNconstructorimpl = Result.mNconstructorimpl(ResultKt.createFailure(th));
        }
        return Result.mNisFailureimpl(mNconstructorimpl) ? null : mNconstructorimpl;
    }

    private final void openModalWindow(BpModalWindowModel bpModalWindowModel) {
        BpSeasonEndedBinding bpSeasonEndedBinding = this.battlePassBinding.seasonEnded;
        this.currentModal = bpModalWindowModel;
        FrameLayout root = bpSeasonEndedBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        root.setVisibility(0);
        refreshChromeVisibility();
        bpSeasonEndedBinding.ivPoster.setImageResource(this.visualSkin.getSeasonEndedPoster());
        bpSeasonEndedBinding.tvTitle.setText(bpModalWindowModel.getTitle());
        bpSeasonEndedBinding.tvDesc.setText(ParseColoredTextKt.toStyledColoredText(bpModalWindowModel.getInfo(), this.whiteColor));
        bpSeasonEndedBinding.tvAccept.setText(bpModalWindowModel.getButtonAcceptText());
        bpSeasonEndedBinding.tvClose.setText(bpModalWindowModel.getButtonCloseText());
        CustomCardView btnAccept = bpSeasonEndedBinding.btnAccept;
        Intrinsics.checkNotNullExpressionValue(btnAccept, "btnAccept");
        btnAccept.setVisibility(bpModalWindowModel.getButtonAcceptText().length() > 0 ? 0 : 8);
        CustomCardView btnClose = bpSeasonEndedBinding.btnClose;
        Intrinsics.checkNotNullExpressionValue(btnClose, "btnClose");
        btnClose.setVisibility(bpModalWindowModel.getButtonCloseText().length() > 0 ? 0 : 8);
        if (StringsKt.isBlank(bpModalWindowModel.getImage())) {
            return;
        }
        Picasso picasso = Picasso.get();
        Intrinsics.checkNotNullExpressionValue(picasso, "get(...)");
        PicassoLoadSafeKt.loadSafe(picasso, FirebaseConfigHelper.getProjectResourceUrl$default(FirebaseConfigHelper.INSTANCE, false, 1, null) + "systems/battlepass/image_modal/" + bpModalWindowModel.getImage() + ".webp").placeholder(this.visualSkin.getSeasonEndedPoster()).error(this.visualSkin.getSeasonEndedPoster()).into(bpSeasonEndedBinding.ivPoster);
    }

    private final void closeModalWindow() {
        this.currentModal = null;
        FrameLayout root = this.battlePassBinding.seasonEnded.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        root.setVisibility(8);
        refreshChromeVisibility();
    }

    private final void setupListeners() {
        WinterBattlepassLayoutBinding winterBattlepassLayoutBinding = this.battlePassBinding;
        winterBattlepassLayoutBinding.seasonEnded.btnAccept.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                Winter2025BattlePassScreen.setupListeners$lambda$0$0(Winter2025BattlePassScreen.this, view);
            }
        });
        winterBattlepassLayoutBinding.seasonEnded.btnClose.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                Winter2025BattlePassScreen.setupListeners$lambda$0$1(Winter2025BattlePassScreen.this, view);
            }
        });
        winterBattlepassLayoutBinding.seasonEnded.getRoot().setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                Winter2025BattlePassScreen.setupListeners$lambda$0$2(view);
            }
        });
    }

    public static final void setupListeners$lambda$0$0(Winter2025BattlePassScreen winter2025BattlePassScreen, View view) {
        Integer acceptAction;
        BpModalWindowModel bpModalWindowModel = winter2025BattlePassScreen.currentModal;
        Integer id = bpModalWindowModel != null ? bpModalWindowModel.getId() : null;
        if (UtilsKt.isArizonaType() || id == null) {
            SAMPUIElement.notifyClick$default(winter2025BattlePassScreen, -1, 19, null, 4, null);
            return;
        }
        BpModalWindowModel bpModalWindowModel2 = winter2025BattlePassScreen.currentModal;
        boolean z = false;
        if (bpModalWindowModel2 != null && (acceptAction = bpModalWindowModel2.getAcceptAction()) != null && acceptAction.intValue() == 1) {
            z = true;
        }
        winter2025BattlePassScreen.closeModalWindow();
        SAMPUIElement.notifyClick$default(winter2025BattlePassScreen, id.intValue(), 19, null, 4, null);
        if (z) {
            winter2025BattlePassScreen.clickButtonMenuNavigation(NavItems.BUY_PREMIUM);
        }
    }

    public static final void setupListeners$lambda$0$1(Winter2025BattlePassScreen winter2025BattlePassScreen, View view) {
        BpModalWindowModel bpModalWindowModel = winter2025BattlePassScreen.currentModal;
        Integer id = bpModalWindowModel != null ? bpModalWindowModel.getId() : null;
        if (UtilsKt.isArizonaType() || id == null) {
            SAMPUIElement.notifyClick$default(winter2025BattlePassScreen, -1, 20, null, 4, null);
            return;
        }
        winter2025BattlePassScreen.closeModalWindow();
        SAMPUIElement.notifyClick$default(winter2025BattlePassScreen, id.intValue(), 20, null, 4, null);
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/Winter2025BattlePassScreen$Spawner;", "Lru/mrlargha/commonui/core/UIElementAbstractSpawner;", "<init>", "()V", "create", "Lru/mrlargha/commonui/core/SAMPUIElement;", "targetActivity", "Landroid/app/Activity;", "backendID", "", "correctIds", "", "Lru/mrlargha/commonui/core/UIElementID;", "getCorrectIds", "()Ljava/util/Set;", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Spawner extends UIElementAbstractSpawner {
        private final Set<UIElementID> correctIds = SetsKt.setOf((Object[]) new UIElementID[]{UIElementID.MAIN_BATTLE_PASS, UIElementID.BATTLE_PASS});

        @Override
        public SAMPUIElement create(Activity targetActivity, int i) {
            Intrinsics.checkNotNullParameter(targetActivity, "targetActivity");
            return new Winter2025BattlePassScreen(targetActivity, i);
        }

        @Override
        public Set<UIElementID> getCorrectIds() {
            return this.correctIds;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/Winter2025BattlePassScreen$NavItems;", "", "<init>", "(Ljava/lang/String;I)V", "MAIN_PAGE", "TASKS_PAGE", "RATING_PAGE", "ROULETTE_PAGE", "DONATE_PAGE", "LEVEL_SETS", "BUY_PREMIUM", "CONVERT_BATTLE_COINS", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class NavItems {
        private static final EnumEntries $ENTRIES;
        private static final NavItems[] $VALUES;
        public static final NavItems MAIN_PAGE = new NavItems("MAIN_PAGE", 0);
        public static final NavItems TASKS_PAGE = new NavItems("TASKS_PAGE", 1);
        public static final NavItems RATING_PAGE = new NavItems("RATING_PAGE", 2);
        public static final NavItems ROULETTE_PAGE = new NavItems("ROULETTE_PAGE", 3);
        public static final NavItems DONATE_PAGE = new NavItems("DONATE_PAGE", 4);
        public static final NavItems LEVEL_SETS = new NavItems("LEVEL_SETS", 5);
        public static final NavItems BUY_PREMIUM = new NavItems("BUY_PREMIUM", 6);
        public static final NavItems CONVERT_BATTLE_COINS = new NavItems("CONVERT_BATTLE_COINS", 7);

        private static final NavItems[] $values() {
            return new NavItems[]{MAIN_PAGE, TASKS_PAGE, RATING_PAGE, ROULETTE_PAGE, DONATE_PAGE, LEVEL_SETS, BUY_PREMIUM, CONVERT_BATTLE_COINS};
        }

        public static EnumEntries<NavItems> getEntries() {
            return $ENTRIES;
        }

        public static NavItems valueOf(String str) {
            return (NavItems) Enum.valueOf(NavItems.class, str);
        }

        public static NavItems[] values() {
            return (NavItems[]) $VALUES.clone();
        }

        private NavItems(String str, int i) {
        }

        static {
            NavItems[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }
}

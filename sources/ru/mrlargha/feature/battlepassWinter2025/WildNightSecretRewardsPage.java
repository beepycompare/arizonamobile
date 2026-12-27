package ru.mrlargha.feature.battlepassWinter2025;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
import ru.mrlargha.commonui.utils.ui.GradientText.ArizonaGradientTextView;
import ru.mrlargha.feature.battlepassWinter2025.WildNightSecretRewardsPage;
import ru.mrlargha.feature.battlepassWinter2025.data.ArizonaSuperReward;
import ru.mrlargha.feature.battlepassWinter2025.roulette.RouletteView;
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 ,2\u00020\u0001:\u0003*+,B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010!\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020\u001fJ\u001c\u0010#\u001a\u00020\u00162\f\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\f2\u0006\u0010&\u001a\u00020\u001fJ\u0018\u0010'\u001a\u00020\u00162\u0006\u0010(\u001a\u00020\u000f2\u0006\u0010)\u001a\u00020\u000fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R5\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u00160\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR5\u0010\u001b\u001a\u001d\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u00160\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0018\"\u0004\b\u001d\u0010\u001aR\u0011\u0010\u001e\u001a\u00020\u001f8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010 ¨\u0006-"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/WildNightSecretRewardsPage;", "", "root", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "canvas", "Landroid/widget/FrameLayout;", "backButton", "getBackButton", "()Landroid/view/View;", "slots", "", "Lru/mrlargha/feature/battlepassWinter2025/WildNightSecretRewardsPage$Slot;", "layoutWidth", "", "layoutHeight", "onClaim", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", FirebaseAnalytics.Param.LEVEL, "", "getOnClaim", "()Lkotlin/jvm/functions/Function1;", "setOnClaim", "(Lkotlin/jvm/functions/Function1;)V", "onInfo", "getOnInfo", "setOnInfo", "isVisible", "", "()Z", "setVisible", "visible", "bind", "rewards", "Lru/mrlargha/feature/battlepassWinter2025/data/ArizonaSuperReward;", "hasPremium", "layoutCanvas", "width", "height", "SlotSpec", "Slot", "Companion", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class WildNightSecretRewardsPage {
    @Deprecated
    public static final float BG_HEIGHT = 941.0f;
    @Deprecated
    public static final float BG_WIDTH = 1672.0f;
    @Deprecated
    public static final float BOX_CORNER = 12.0f;
    @Deprecated
    public static final float BOX_HEIGHT = 131.0f;
    @Deprecated
    public static final float BOX_PADDING = 10.0f;
    @Deprecated
    public static final float BOX_TEXT = 18.0f;
    @Deprecated
    public static final float BOX_WIDTH = 219.0f;
    @Deprecated
    public static final float BUTTON_CORNER = 8.0f;
    @Deprecated
    public static final float BUTTON_HEIGHT = 50.0f;
    @Deprecated
    public static final float BUTTON_TEXT = 18.0f;
    @Deprecated
    public static final float BUTTON_WIDTH = 146.0f;
    @Deprecated
    public static final float GLOW_PADDING = 500.0f;
    @Deprecated
    public static final float STATE_TOP = 683.0f;
    @Deprecated
    public static final String STATUS_AVAILABLE = "available";
    @Deprecated
    public static final String STATUS_CLAIMED = "claimed";
    private final View backButton;
    private final FrameLayout canvas;
    private int layoutHeight;
    private int layoutWidth;
    private Function1<? super Integer, Unit> onClaim;
    private Function1<? super Integer, Unit> onInfo;
    private final View root;
    private final List<Slot> slots;
    private static final Companion Companion = new Companion(null);
    private static final SlotSpec SILVER = new SlotSpec(180, R.string.wild_night_secret_silver, CollectionsKt.listOf((Object[]) new String[]{"#FFFFFF", "#AEB9C4"}), R.drawable.wild_night_secret_chest_silver, R.drawable.wild_night_secret_chest_silver_glow, 672.0f, 552.0f, 355.0f, 365.0f, 276.0f, 612.0f, 58.0f);
    private static final SlotSpec LEGEND = new SlotSpec(0, R.string.wild_night_secret_legend, CollectionsKt.listOf((Object[]) new String[]{"#7FF2C8", "#F2EEFF"}), R.drawable.wild_night_secret_chest_legend, R.drawable.wild_night_secret_chest_legend_glow, 874.0f, 734.0f, 859.0f, 240.0f, 364.0f, 583.0f, 90.0f);
    private static final SlotSpec GOLD = new SlotSpec(RouletteView.PREMIUM_ROULETTE_WIDTH, R.string.wild_night_secret_gold, CollectionsKt.listOf((Object[]) new String[]{"#FFE680", "#E9A53B"}), R.drawable.wild_night_secret_chest_gold, R.drawable.wild_night_secret_chest_gold_glow, 694.0f, 584.0f, 1339.0f, 361.0f, 290.0f, 616.0f, 54.0f);

    public WildNightSecretRewardsPage(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        this.root = root;
        View findViewById = root.findViewById(R.id.wild_night_secret_canvas);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        this.canvas = (FrameLayout) findViewById;
        View findViewById2 = root.findViewById(R.id.wild_night_secret_back);
        Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
        this.backButton = findViewById2;
        View findViewById3 = root.findViewById(R.id.wild_night_secret_silver);
        Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
        View findViewById4 = root.findViewById(R.id.wild_night_secret_legend);
        Intrinsics.checkNotNullExpressionValue(findViewById4, "findViewById(...)");
        View findViewById5 = root.findViewById(R.id.wild_night_secret_gold);
        Intrinsics.checkNotNullExpressionValue(findViewById5, "findViewById(...)");
        List<Slot> listOf = CollectionsKt.listOf((Object[]) new Slot[]{new Slot(findViewById3, SILVER), new Slot(findViewById4, LEGEND), new Slot(findViewById5, GOLD)});
        this.slots = listOf;
        this.onClaim = new Function1() {
            @Override
            public final Object invoke(Object obj) {
                Unit unit;
                ((Integer) obj).intValue();
                unit = Unit.INSTANCE;
                return unit;
            }
        };
        this.onInfo = new Function1() {
            @Override
            public final Object invoke(Object obj) {
                Unit unit;
                ((Integer) obj).intValue();
                unit = Unit.INSTANCE;
                return unit;
            }
        };
        root.addOnLayoutChangeListener(new View.OnLayoutChangeListener() {
            @Override
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                WildNightSecretRewardsPage._init_$lambda$0(WildNightSecretRewardsPage.this, view, i, i2, i3, i4, i5, i6, i7, i8);
            }
        });
        for (final Slot slot : listOf) {
            slot.getChest().setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    WildNightSecretRewardsPage.this.onInfo.invoke(Integer.valueOf(slot.getSpec().getLevel()));
                }
            });
            slot.getAction().setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    WildNightSecretRewardsPage.lambda$1$1(WildNightSecretRewardsPage.Slot.this, this, view);
                }
            });
        }
    }

    public final View getBackButton() {
        return this.backButton;
    }

    public final Function1<Integer, Unit> getOnClaim() {
        return this.onClaim;
    }

    public final void setOnClaim(Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.onClaim = function1;
    }

    public final Function1<Integer, Unit> getOnInfo() {
        return this.onInfo;
    }

    public final void setOnInfo(Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.onInfo = function1;
    }

    static final void _init_$lambda$0(final WildNightSecretRewardsPage wildNightSecretRewardsPage, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        final int i9 = i3 - i;
        final int i10 = i4 - i2;
        if (i9 == wildNightSecretRewardsPage.layoutWidth && i10 == wildNightSecretRewardsPage.layoutHeight) {
            return;
        }
        wildNightSecretRewardsPage.layoutWidth = i9;
        wildNightSecretRewardsPage.layoutHeight = i10;
        wildNightSecretRewardsPage.root.post(new Runnable() {
            @Override
            public final void run() {
                WildNightSecretRewardsPage.this.layoutCanvas(i9, i10);
            }
        });
    }

    static final void lambda$1$1(Slot slot, WildNightSecretRewardsPage wildNightSecretRewardsPage, View view) {
        if (slot.getClaimable()) {
            wildNightSecretRewardsPage.onClaim.invoke(Integer.valueOf(slot.getSpec().getLevel()));
        }
    }

    public final boolean isVisible() {
        return this.root.getVisibility() == 0;
    }

    public final void setVisible(boolean z) {
        this.root.setVisibility(z ? 0 : 8);
    }

    public final void bind(List<ArizonaSuperReward> rewards, boolean z) {
        Object obj;
        Intrinsics.checkNotNullParameter(rewards, "rewards");
        for (Slot slot : this.slots) {
            Iterator<T> it = rewards.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                Integer level = ((ArizonaSuperReward) obj).getLevel();
                if ((level != null ? level.intValue() : -1) == slot.getSpec().getLevel()) {
                    break;
                }
            }
            slot.bind((ArizonaSuperReward) obj, z);
        }
    }

    public final void layoutCanvas(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            return;
        }
        float max = Math.max(i / 1672.0f, i2 / 941.0f);
        FrameLayout frameLayout = this.canvas;
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.width = MathKt.roundToInt(1672.0f * max);
        layoutParams2.height = MathKt.roundToInt(941.0f * max);
        layoutParams2.gravity = 17;
        frameLayout.setLayoutParams(layoutParams2);
        for (Slot slot : this.slots) {
            slot.place(max);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0018\b\u0002\u0018\u00002\u00020\u0001Bm\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000b\u0012\u0006\u0010\u0010\u001a\u00020\u000b\u0012\u0006\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0011\u0010\r\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001cR\u0011\u0010\u000e\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001cR\u0011\u0010\u000f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001cR\u0011\u0010\u0010\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001cR\u0011\u0010\u0011\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001c¨\u0006#"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/WildNightSecretRewardsPage$SlotSpec;", "", FirebaseAnalytics.Param.LEVEL, "", "nameRes", "nameColors", "", "", "chestRes", "glowRes", "sourceWidth", "", "sourceHeight", "centerX", "chestTop", "chestWidth", "nameTop", "nameSize", "<init>", "(IILjava/util/List;IIFFFFFFF)V", "getLevel", "()I", "getNameRes", "getNameColors", "()Ljava/util/List;", "getChestRes", "getGlowRes", "getSourceWidth", "()F", "getSourceHeight", "getCenterX", "getChestTop", "getChestWidth", "getNameTop", "getNameSize", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class SlotSpec {
        private final float centerX;
        private final int chestRes;
        private final float chestTop;
        private final float chestWidth;
        private final int glowRes;
        private final int level;
        private final List<String> nameColors;
        private final int nameRes;
        private final float nameSize;
        private final float nameTop;
        private final float sourceHeight;
        private final float sourceWidth;

        public SlotSpec(int i, int i2, List<String> nameColors, int i3, int i4, float f, float f2, float f3, float f4, float f5, float f6, float f7) {
            Intrinsics.checkNotNullParameter(nameColors, "nameColors");
            this.level = i;
            this.nameRes = i2;
            this.nameColors = nameColors;
            this.chestRes = i3;
            this.glowRes = i4;
            this.sourceWidth = f;
            this.sourceHeight = f2;
            this.centerX = f3;
            this.chestTop = f4;
            this.chestWidth = f5;
            this.nameTop = f6;
            this.nameSize = f7;
        }

        public final int getLevel() {
            return this.level;
        }

        public final int getNameRes() {
            return this.nameRes;
        }

        public final List<String> getNameColors() {
            return this.nameColors;
        }

        public final int getChestRes() {
            return this.chestRes;
        }

        public final int getGlowRes() {
            return this.glowRes;
        }

        public final float getSourceWidth() {
            return this.sourceWidth;
        }

        public final float getSourceHeight() {
            return this.sourceHeight;
        }

        public final float getCenterX() {
            return this.centerX;
        }

        public final float getChestTop() {
            return this.chestTop;
        }

        public final float getChestWidth() {
            return this.chestWidth;
        }

        public final float getNameTop() {
            return this.nameTop;
        }

        public final float getNameSize() {
            return this.nameSize;
        }
    }

    @Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#2\u0006\u0010$\u001a\u00020\u0019J\u000e\u0010%\u001a\u00020!2\u0006\u0010\u001a\u001a\u00020\u001bJ(\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020\u001b2\u0006\u0010,\u001a\u00020\u001bH\u0002R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u0019@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u0006-"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/WildNightSecretRewardsPage$Slot;", "", "view", "Landroid/view/View;", "spec", "Lru/mrlargha/feature/battlepassWinter2025/WildNightSecretRewardsPage$SlotSpec;", "<init>", "(Landroid/view/View;Lru/mrlargha/feature/battlepassWinter2025/WildNightSecretRewardsPage$SlotSpec;)V", "getSpec", "()Lru/mrlargha/feature/battlepassWinter2025/WildNightSecretRewardsPage$SlotSpec;", "chest", "Landroid/widget/ImageView;", "getChest", "()Landroid/widget/ImageView;", "name", "Lru/mrlargha/commonui/utils/ui/GradientText/ArizonaGradientTextView;", "action", "Lru/mrlargha/commonui/utils/ui/CustomCardView;", "getAction", "()Lru/mrlargha/commonui/utils/ui/CustomCardView;", "actionText", "Landroid/widget/TextView;", "info", "infoText", "glow", "", "scale", "", "value", "claimable", "getClaimable", "()Z", "bind", "", "reward", "Lru/mrlargha/feature/battlepassWinter2025/data/ArizonaSuperReward;", "hasPremium", "place", "anchored", "Landroid/widget/FrameLayout$LayoutParams;", "width", "", "height", TtmlNode.LEFT, "top", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Slot {
        private final CustomCardView action;
        private final TextView actionText;
        private final ImageView chest;
        private boolean claimable;
        private boolean glow;
        private final CustomCardView info;
        private final TextView infoText;
        private final ArizonaGradientTextView name;
        private float scale;
        private final SlotSpec spec;

        public Slot(View view, SlotSpec spec) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(spec, "spec");
            this.spec = spec;
            View findViewById = view.findViewById(R.id.wild_night_secret_chest);
            Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
            this.chest = (ImageView) findViewById;
            View findViewById2 = view.findViewById(R.id.wild_night_secret_name);
            Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
            ArizonaGradientTextView arizonaGradientTextView = (ArizonaGradientTextView) findViewById2;
            this.name = arizonaGradientTextView;
            View findViewById3 = view.findViewById(R.id.wild_night_secret_action);
            Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
            this.action = (CustomCardView) findViewById3;
            View findViewById4 = view.findViewById(R.id.wild_night_secret_action_text);
            Intrinsics.checkNotNullExpressionValue(findViewById4, "findViewById(...)");
            this.actionText = (TextView) findViewById4;
            View findViewById5 = view.findViewById(R.id.wild_night_secret_info);
            Intrinsics.checkNotNullExpressionValue(findViewById5, "findViewById(...)");
            this.info = (CustomCardView) findViewById5;
            View findViewById6 = view.findViewById(R.id.wild_night_secret_info_text);
            Intrinsics.checkNotNullExpressionValue(findViewById6, "findViewById(...)");
            this.infoText = (TextView) findViewById6;
            arizonaGradientTextView.setText(spec.getNameRes());
            arizonaGradientTextView.setColorList(spec.getNameColors());
            arizonaGradientTextView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() {
                @Override
                public final void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    view2.setTranslationX((-view2.getWidth()) / 2.0f);
                }
            });
        }

        public final SlotSpec getSpec() {
            return this.spec;
        }

        public final ImageView getChest() {
            return this.chest;
        }

        public final CustomCardView getAction() {
            return this.action;
        }

        public final boolean getClaimable() {
            return this.claimable;
        }

        public final void bind(ArizonaSuperReward arizonaSuperReward, boolean z) {
            String string;
            Context context = this.chest.getContext();
            String status = arizonaSuperReward != null ? arizonaSuperReward.getStatus() : null;
            if (status == null) {
                status = "";
            }
            String obj = StringsKt.trim((CharSequence) status).toString();
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String lowerCase = obj.toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            boolean areEqual = Intrinsics.areEqual(lowerCase, "claimed");
            boolean z2 = Intrinsics.areEqual(lowerCase, "available") && this.spec.getLevel() != 0;
            this.claimable = z2;
            boolean z3 = areEqual || z2;
            this.glow = z3;
            ImageView imageView = this.chest;
            SlotSpec slotSpec = this.spec;
            imageView.setImageResource(z3 ? slotSpec.getGlowRes() : slotSpec.getChestRes());
            this.action.setVisibility(areEqual || z2 ? 0 : 8);
            this.info.setVisibility(this.action.getVisibility() == 0 ? 8 : 0);
            if (areEqual) {
                this.actionText.setText(R.string.wild_night_received);
                this.action.setBackground(ContextCompat.getColor(context, R.color.wild_night_secret_received));
            } else if (z2) {
                this.actionText.setText(z ? R.string.wild_night_claim : R.string.wild_night_buy_premium);
                this.action.setBackground(ContextCompat.getColor(context, R.color.wild_night_action));
            }
            if (this.spec.getLevel() > 0) {
                string = context.getString(R.string.wild_night_secret_level, Integer.valueOf(this.spec.getLevel()));
            } else {
                string = context.getString(R.string.wild_night_secret_top);
            }
            Intrinsics.checkNotNull(string);
            TextView textView = this.infoText;
            if (!z) {
                string = string + context.getString(R.string.wild_night_secret_premium_suffix);
            }
            textView.setText(string);
            float f = this.scale;
            if (f > 0.0f) {
                place(f);
            }
        }

        public final void place(float f) {
            this.scale = f;
            float chestWidth = this.spec.getChestWidth() * f;
            float sourceHeight = (this.spec.getSourceHeight() * chestWidth) / this.spec.getSourceWidth();
            if (this.glow) {
                chestWidth = (chestWidth * (this.spec.getSourceWidth() + 1000.0f)) / this.spec.getSourceWidth();
            }
            float sourceHeight2 = this.glow ? ((this.spec.getSourceHeight() + 1000.0f) * sourceHeight) / this.spec.getSourceHeight() : sourceHeight;
            float centerX = this.spec.getCenterX() * f;
            this.chest.setLayoutParams(anchored(MathKt.roundToInt(chestWidth), MathKt.roundToInt(sourceHeight2), centerX - (chestWidth / 2.0f), ((this.spec.getChestTop() * f) + (sourceHeight / 2.0f)) - (sourceHeight2 / 2.0f)));
            this.name.setTextSize(0, this.spec.getNameSize() * f);
            this.name.setLayoutParams(anchored(-2, -2, centerX, this.spec.getNameTop() * f));
            this.action.setCorners(8.0f * f);
            float f2 = 18.0f * f;
            this.actionText.setTextSize(0, f2);
            float f3 = 146.0f * f;
            float f4 = 683.0f * f;
            this.action.setLayoutParams(anchored(MathKt.roundToInt(f3), MathKt.roundToInt(50.0f * f), centerX - (f3 / 2.0f), f4));
            this.info.setCorners(12.0f * f);
            this.infoText.setTextSize(0, f2);
            int roundToInt = MathKt.roundToInt(10.0f * f);
            this.infoText.setPadding(roundToInt, roundToInt, roundToInt, roundToInt);
            float f5 = 219.0f * f;
            this.info.setLayoutParams(anchored(MathKt.roundToInt(f5), MathKt.roundToInt(f * 131.0f), centerX - (f5 / 2.0f), f4));
        }

        private final FrameLayout.LayoutParams anchored(int i, int i2, float f, float f2) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, i2);
            layoutParams.gravity = 8388659;
            layoutParams.leftMargin = MathKt.roundToInt(f);
            layoutParams.topMargin = MathKt.roundToInt(f2);
            return layoutParams;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0019\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0011\u0010\u001b\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018¨\u0006\u001d"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/WildNightSecretRewardsPage$Companion;", "", "<init>", "()V", "BG_WIDTH", "", "BG_HEIGHT", "GLOW_PADDING", "STATUS_CLAIMED", "", "STATUS_AVAILABLE", "STATE_TOP", "BOX_WIDTH", "BOX_HEIGHT", "BOX_CORNER", "BOX_PADDING", "BOX_TEXT", "BUTTON_WIDTH", "BUTTON_HEIGHT", "BUTTON_CORNER", "BUTTON_TEXT", "SILVER", "Lru/mrlargha/feature/battlepassWinter2025/WildNightSecretRewardsPage$SlotSpec;", "getSILVER", "()Lru/mrlargha/feature/battlepassWinter2025/WildNightSecretRewardsPage$SlotSpec;", "LEGEND", "getLEGEND", "GOLD", "getGOLD", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final SlotSpec getSILVER() {
            return WildNightSecretRewardsPage.SILVER;
        }

        public final SlotSpec getLEGEND() {
            return WildNightSecretRewardsPage.LEGEND;
        }

        public final SlotSpec getGOLD() {
            return WildNightSecretRewardsPage.GOLD;
        }
    }
}

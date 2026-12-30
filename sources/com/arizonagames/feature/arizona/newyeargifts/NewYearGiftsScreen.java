package com.arizonagames.feature.arizona.newyeargifts;

import android.app.Activity;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.arizonagames.feature.arizona.newyeargifts.NewYearGiftsAction;
import com.arizonagames.feature.arizona.newyeargifts.databinding.NewYearGiftsMainPageBinding;
import com.arizonagames.feature.arizona.newyeargifts.databinding.NewYearGiftsOpenPageBinding;
import com.arizonagames.feature.arizona.newyeargifts.databinding.NewYearGiftsScreenBinding;
import com.arizonagames.feature.arizona.newyeargifts.databinding.NewYearGiftsStatsDialogBinding;
import com.arizonagames.feature.arizona.newyeargifts.pages.NewYearGiftsMainPage;
import com.arizonagames.feature.arizona.newyeargifts.pages.NewYearGiftsOpenPage;
import com.arizonagames.feature.arizona.newyeargifts.pages.NewYearGiftsStatsDialog;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.metadata.internal.metadata.jvm.deserialization.JvmProtoBufUtil;
import ru.mrlargha.commonui.core.SAMPUIElement;
import ru.mrlargha.commonui.core.UIElementAbstractSpawner;
import ru.mrlargha.commonui.core.UIElementID;
import ru.mrlargha.commonui.utils.UtilsKt;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 R2\u00020\u0001:\u0002QRB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u0012H\u0016J\u0018\u0010&\u001a\u00020$2\u0006\u0010'\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\u0005H\u0016J\u0010\u0010)\u001a\u00020$2\u0006\u0010'\u001a\u00020\u000eH\u0002J\b\u0010*\u001a\u00020$H\u0002J \u0010+\u001a\u00020$2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u00122\u0006\u0010/\u001a\u00020\u0012H\u0002J \u00100\u001a\u00020$2\u0006\u00101\u001a\u0002022\u0006\u0010.\u001a\u00020\u00122\u0006\u0010/\u001a\u00020\u0012H\u0002J\u0018\u00103\u001a\u00020$2\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\u0005H\u0002J\b\u00107\u001a\u00020$H\u0002J\u0018\u00108\u001a\u00020$2\u0006\u00109\u001a\u00020\u00122\u0006\u0010/\u001a\u00020\u0012H\u0002J\u0010\u0010:\u001a\u00020$2\u0006\u0010;\u001a\u00020\u0005H\u0002J\u0010\u0010<\u001a\u00020$2\u0006\u0010=\u001a\u00020\u0005H\u0002J\b\u0010>\u001a\u00020$H\u0002J\u0010\u0010?\u001a\u00020$2\u0006\u00101\u001a\u000202H\u0002J\b\u0010@\u001a\u00020$H\u0002J\u0010\u0010A\u001a\u00020$2\u0006\u0010;\u001a\u00020\u0005H\u0002J\b\u0010B\u001a\u00020$H\u0002J\u0010\u0010C\u001a\u00020$2\u0006\u0010D\u001a\u00020EH\u0002J\u0010\u0010F\u001a\u00020$2\u0006\u0010G\u001a\u00020HH\u0002J\u0014\u0010I\u001a\u0004\u0018\u00010J2\b\u0010K\u001a\u0004\u0018\u00010\u0016H\u0002J\b\u0010L\u001a\u00020$H\u0002J\b\u0010M\u001a\u00020$H\u0002J\b\u0010N\u001a\u00020$H\u0002J\b\u0010O\u001a\u00020$H\u0002J\b\u0010P\u001a\u00020$H\u0002R\u0016\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006S"}, d2 = {"Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsScreen;", "Lru/mrlargha/commonui/core/SAMPUIElement;", "targetActivity", "Landroid/app/Activity;", "backendID", "", "<init>", "(Landroid/app/Activity;I)V", "screen", "Landroid/view/View;", "kotlin.jvm.PlatformType", "binding", "Lcom/arizonagames/feature/arizona/newyeargifts/databinding/NewYearGiftsScreenBinding;", "uiSession", "", "revision", "closedSession", "isCloseRequested", "", RemoteConfigConstants.ResponseFieldKey.STATE, "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsStateDto;", "reloadedDictionaryRef", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsDictionaryRefDto;", "isDictionaryFailed", "openRequestCounter", "isClaimPending", "isOpenAllActive", "isStatsOpen", "isDetailsPending", "mainPage", "Lcom/arizonagames/feature/arizona/newyeargifts/pages/NewYearGiftsMainPage;", "openPage", "Lcom/arizonagames/feature/arizona/newyeargifts/pages/NewYearGiftsOpenPage;", "statsDialog", "Lcom/arizonagames/feature/arizona/newyeargifts/pages/NewYearGiftsStatsDialog;", "setVisibility", "", "visible", "onBackendMessageHandled", "data", "subId", "onState", "render", "showMain", JvmProtoBufUtil.DEFAULT_MODULE_NAME, "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsMainState;", "canOpenStatistics", "busy", "showOpening", "opening", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsOpenState;", "showStats", "summary", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsStatsSummary;", "serverSelectedKind", "hideStats", "setStatisticsButton", "available", "openGift", "giftKind", "claim", "slot", "startOpenAll", "continueOpenAll", "stopOpenAll", "requestDetails", "closeScreen", "requestPrizeDescription", "prize", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftPrize;", "send", "action", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsAction;", "resolveDictionary", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsDictionary;", "ref", "loadDictionary", "showLoading", "refreshItems", "pauseOnHide", "clearOnClose", "Spawner", "Companion", "new-year-gifts"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class NewYearGiftsScreen extends SAMPUIElement {
    private static final Companion Companion = new Companion(null);
    @Deprecated
    public static final String TAG = "NewYearGifts";
    private final NewYearGiftsScreenBinding binding;
    private String closedSession;
    private boolean isClaimPending;
    private boolean isCloseRequested;
    private boolean isDetailsPending;
    private boolean isDictionaryFailed;
    private boolean isOpenAllActive;
    private boolean isStatsOpen;
    private final NewYearGiftsMainPage mainPage;
    private final NewYearGiftsOpenPage openPage;
    private int openRequestCounter;
    private NewYearGiftsDictionaryRefDto reloadedDictionaryRef;
    private int revision;
    private final View screen;
    private NewYearGiftsStateDto state;
    private final NewYearGiftsStatsDialog statsDialog;
    private String uiSession;

    @Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
    public static final class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[NewYearGiftsPage.values().length];
            try {
                iArr[NewYearGiftsPage.MAIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NewYearGiftsPage.OPENING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[NewYearGiftsPage.STATISTICS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[NewYearGiftsPage.STATISTICS_DETAILS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public NewYearGiftsScreen(Activity targetActivity, int i) {
        super(targetActivity, i);
        Intrinsics.checkNotNullParameter(targetActivity, "targetActivity");
        View screen = targetActivity.getLayoutInflater().inflate(R.layout.new_year_gifts_screen, (ViewGroup) null);
        this.screen = screen;
        final NewYearGiftsScreenBinding bind = NewYearGiftsScreenBinding.bind(screen);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.binding = bind;
        this.revision = -1;
        NewYearGiftsMainPageBinding mainPage = bind.mainPage;
        Intrinsics.checkNotNullExpressionValue(mainPage, "mainPage");
        this.mainPage = new NewYearGiftsMainPage(mainPage, new NewYearGiftsScreen$mainPage$1(this), new Function1() {
            @Override
            public final Object invoke(Object obj) {
                return NewYearGiftsScreen.mainPage$lambda$0(NewYearGiftsScreen.this, (NewYearGift) obj);
            }
        }, new NewYearGiftsScreen$mainPage$3(this));
        NewYearGiftsOpenPageBinding openPage = bind.openPage;
        Intrinsics.checkNotNullExpressionValue(openPage, "openPage");
        this.openPage = new NewYearGiftsOpenPage(openPage, new NewYearGiftsScreen$openPage$1(this), new NewYearGiftsScreen$openPage$2(this), new Function0() {
            @Override
            public final Object invoke() {
                return NewYearGiftsScreen.openPage$lambda$0(NewYearGiftsScreen.this);
            }
        }, new NewYearGiftsScreen$openPage$4(this));
        NewYearGiftsStatsDialogBinding statsDialog = bind.statsDialog;
        Intrinsics.checkNotNullExpressionValue(statsDialog, "statsDialog");
        this.statsDialog = new NewYearGiftsStatsDialog(statsDialog, new Function0() {
            @Override
            public final Object invoke() {
                return NewYearGiftsScreen.statsDialog$lambda$0(NewYearGiftsScreen.this);
            }
        }, new Function0() {
            @Override
            public final Object invoke() {
                return NewYearGiftsScreen.statsDialog$lambda$1(NewYearGiftsScreen.this);
            }
        }, new NewYearGiftsScreen$statsDialog$3(this), new Function2() {
            @Override
            public final Object invoke(Object obj, Object obj2) {
                return NewYearGiftsScreen.statsDialog$lambda$2(NewYearGiftsScreen.this, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
            }
        });
        Intrinsics.checkNotNullExpressionValue(screen, "screen");
        SAMPUIElement.addViewToConstraintLayout$default(this, screen, -1, -1, false, 8, null);
        bind.header.btnClose.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                NewYearGiftsScreen.this.closeScreen();
            }
        });
        bind.header.btnStatistics.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                NewYearGiftsScreen.this.send(NewYearGiftsAction.Statistics.INSTANCE);
            }
        });
        bind.btnRetry.tvText.setText(R.string.new_year_gifts_retry);
        bind.btnRetry.getRoot().setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                NewYearGiftsScreen.this.loadDictionary();
            }
        });
        bind.resetConfirm.btnConfirm.tvText.setText(R.string.new_year_gifts_reset);
        bind.resetConfirm.btnConfirm.getRoot().setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                NewYearGiftsScreen.lambda$0$3(NewYearGiftsScreenBinding.this, this, view);
            }
        });
        bind.resetConfirm.btnCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                NewYearGiftsScreen.lambda$0$4(NewYearGiftsScreenBinding.this, view);
            }
        });
        bind.resetConfirm.overlay.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                NewYearGiftsScreen.lambda$0$5(NewYearGiftsScreenBinding.this, view);
            }
        });
        UtilsKt.checkItemsName(targetActivity, UtilsKt.isArizonaType(), new Function1() {
            @Override
            public final Object invoke(Object obj) {
                return NewYearGiftsScreen._init_$lambda$1(NewYearGiftsScreen.this, ((Boolean) obj).booleanValue());
            }
        });
    }

    static final Unit mainPage$lambda$0(NewYearGiftsScreen newYearGiftsScreen, NewYearGift gift) {
        Intrinsics.checkNotNullParameter(gift, "gift");
        newYearGiftsScreen.send(new NewYearGiftsAction.SelectGift(gift.getGiftKind()));
        return Unit.INSTANCE;
    }

    static final Unit openPage$lambda$0(NewYearGiftsScreen newYearGiftsScreen) {
        newYearGiftsScreen.send(NewYearGiftsAction.Back.INSTANCE);
        return Unit.INSTANCE;
    }

    static final Unit statsDialog$lambda$0(NewYearGiftsScreen newYearGiftsScreen) {
        newYearGiftsScreen.send(NewYearGiftsAction.Back.INSTANCE);
        return Unit.INSTANCE;
    }

    static final Unit statsDialog$lambda$1(NewYearGiftsScreen newYearGiftsScreen) {
        FrameLayout root = newYearGiftsScreen.binding.resetConfirm.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        root.setVisibility(0);
        return Unit.INSTANCE;
    }

    static final Unit statsDialog$lambda$2(NewYearGiftsScreen newYearGiftsScreen, int i, int i2) {
        newYearGiftsScreen.send(new NewYearGiftsAction.StatisticsDetails(i, i2));
        return Unit.INSTANCE;
    }

    static final void lambda$0$3(NewYearGiftsScreenBinding newYearGiftsScreenBinding, NewYearGiftsScreen newYearGiftsScreen, View view) {
        FrameLayout root = newYearGiftsScreenBinding.resetConfirm.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        root.setVisibility(8);
        newYearGiftsScreen.send(NewYearGiftsAction.ResetStatistics.INSTANCE);
    }

    static final void lambda$0$4(NewYearGiftsScreenBinding newYearGiftsScreenBinding, View view) {
        FrameLayout root = newYearGiftsScreenBinding.resetConfirm.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        root.setVisibility(8);
    }

    static final void lambda$0$5(NewYearGiftsScreenBinding newYearGiftsScreenBinding, View view) {
        FrameLayout root = newYearGiftsScreenBinding.resetConfirm.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        root.setVisibility(8);
    }

    static final Unit _init_$lambda$1(NewYearGiftsScreen newYearGiftsScreen, boolean z) {
        if (z) {
            newYearGiftsScreen.refreshItems();
        }
        return Unit.INSTANCE;
    }

    @Override
    public void setVisibility(boolean z) {
        super.setVisibility(z);
        if (z) {
            return;
        }
        if (this.isCloseRequested) {
            clearOnClose();
        } else {
            pauseOnHide();
        }
    }

    @Override
    public void onBackendMessageHandled(String data, int i) {
        Intrinsics.checkNotNullParameter(data, "data");
        super.onBackendMessageHandled(data, i);
        if (i == 0) {
            onState(data);
        } else if (i != 7) {
        } else {
            setVisibility(Intrinsics.areEqual(StringsKt.trim((CharSequence) data).toString(), "1"));
        }
    }

    private final void render() {
        NewYearGiftsDictionary resolveDictionary;
        NewYearGiftsStateDto newYearGiftsStateDto = this.state;
        if (newYearGiftsStateDto == null || (resolveDictionary = resolveDictionary(newYearGiftsStateDto.getDictionary())) == null) {
            return;
        }
        LinearLayout loadingOverlay = this.binding.loadingOverlay;
        Intrinsics.checkNotNullExpressionValue(loadingOverlay, "loadingOverlay");
        loadingOverlay.setVisibility(8);
        NewYearGiftsMapper newYearGiftsMapper = new NewYearGiftsMapper(resolveDictionary);
        boolean areEqual = Intrinsics.areEqual((Object) newYearGiftsStateDto.getBusy(), (Object) true);
        NewYearGiftsPage of = NewYearGiftsPage.Companion.of(newYearGiftsStateDto.getPage());
        int i = of == null ? -1 : WhenMappings.$EnumSwitchMapping$0[of.ordinal()];
        if (i == -1) {
            Log.w(TAG, "Unknown page=" + newYearGiftsStateDto.getPage());
        } else if (i == 1) {
            hideStats();
            NewYearGiftsMainDto main = newYearGiftsStateDto.getMain();
            if (main != null) {
                showMain(newYearGiftsMapper.main(main, areEqual), Intrinsics.areEqual((Object) main.getCanOpenStatistics(), (Object) true), areEqual);
            }
        } else if (i == 2) {
            hideStats();
            NewYearGiftsOpeningDto opening = newYearGiftsStateDto.getOpening();
            if (opening != null) {
                showOpening(newYearGiftsMapper.opening(opening, areEqual), Intrinsics.areEqual((Object) opening.getCanOpenStatistics(), (Object) true), areEqual);
            }
        } else {
            if (i != 3) {
                if (i != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                NewYearGiftsMainDto main2 = newYearGiftsStateDto.getMain();
                if (main2 != null) {
                    showMain(newYearGiftsMapper.main(main2, areEqual), Intrinsics.areEqual((Object) main2.getCanOpenStatistics(), (Object) true), areEqual);
                }
                NewYearGiftsStatisticsDto statistics = newYearGiftsStateDto.getStatistics();
                if (statistics != null) {
                    NewYearGiftsStatsSummary statistics2 = newYearGiftsMapper.statistics(statistics, areEqual);
                    Integer selectedKind = statistics.getSelectedKind();
                    showStats(statistics2, selectedKind != null ? selectedKind.intValue() : 0);
                }
                NewYearGiftsDetailsDto details = newYearGiftsStateDto.getDetails();
                if (details != null) {
                    this.statsDialog.renderDetails(newYearGiftsMapper.details(details));
                    this.statsDialog.checkNextPage();
                    return;
                }
                return;
            }
            NewYearGiftsMainDto main3 = newYearGiftsStateDto.getMain();
            if (main3 != null) {
                showMain(newYearGiftsMapper.main(main3, areEqual), Intrinsics.areEqual((Object) main3.getCanOpenStatistics(), (Object) true), areEqual);
            }
            NewYearGiftsStatisticsDto statistics3 = newYearGiftsStateDto.getStatistics();
            if (statistics3 == null) {
                return;
            }
            NewYearGiftsStatsSummary statistics4 = newYearGiftsMapper.statistics(statistics3, areEqual);
            Integer selectedKind2 = statistics3.getSelectedKind();
            showStats(statistics4, selectedKind2 != null ? selectedKind2.intValue() : 0);
            if (areEqual || this.isDetailsPending || newYearGiftsStateDto.getError() != null) {
                return;
            }
            NewYearGiftsStatsDialog newYearGiftsStatsDialog = this.statsDialog;
            Integer selectedKind3 = statistics3.getSelectedKind();
            requestDetails(newYearGiftsStatsDialog.selectedKindOr(selectedKind3 != null ? selectedKind3.intValue() : 0));
        }
    }

    private final void showMain(NewYearGiftsMainState newYearGiftsMainState, boolean z, boolean z2) {
        FrameLayout root = this.binding.mainPage.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        root.setVisibility(0);
        LinearLayout root2 = this.binding.openPage.getRoot();
        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
        root2.setVisibility(8);
        this.openPage.reset();
        View backgroundDim = this.binding.backgroundDim;
        Intrinsics.checkNotNullExpressionValue(backgroundDim, "backgroundDim");
        backgroundDim.setVisibility(8);
        this.binding.ivBackground.setImageResource(R.drawable.new_year_gifts_background);
        setStatisticsButton(z, z2);
        this.mainPage.render(newYearGiftsMainState);
    }

    private final void showOpening(NewYearGiftsOpenState newYearGiftsOpenState, boolean z, boolean z2) {
        FrameLayout root = this.binding.mainPage.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        root.setVisibility(8);
        this.mainPage.collapseCanWin();
        LinearLayout root2 = this.binding.openPage.getRoot();
        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
        boolean z3 = false;
        root2.setVisibility(0);
        View backgroundDim = this.binding.backgroundDim;
        Intrinsics.checkNotNullExpressionValue(backgroundDim, "backgroundDim");
        backgroundDim.setVisibility(0);
        this.binding.ivBackground.setImageResource(R.drawable.new_year_gifts_background_2);
        setStatisticsButton(z && newYearGiftsOpenState.getCompleted(), z2);
        if (newYearGiftsOpenState.getCompleted()) {
            stopOpenAll();
        } else if (!z2) {
            continueOpenAll(newYearGiftsOpenState);
        }
        NewYearGiftsOpenPage newYearGiftsOpenPage = this.openPage;
        if (this.isClaimPending || this.isOpenAllActive) {
            z3 = true;
        }
        newYearGiftsOpenPage.setClaimLocked(z3);
        this.openPage.render(newYearGiftsOpenState);
    }

    private final void showStats(NewYearGiftsStatsSummary newYearGiftsStatsSummary, int i) {
        this.isStatsOpen = true;
        this.statsDialog.setShown(true);
        this.statsDialog.renderSummary(newYearGiftsStatsSummary, i);
    }

    private final void hideStats() {
        this.isDetailsPending = false;
        if (this.isStatsOpen) {
            this.statsDialog.reset();
        }
        this.isStatsOpen = false;
        this.statsDialog.setShown(false);
        FrameLayout root = this.binding.resetConfirm.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        root.setVisibility(8);
    }

    private final void setStatisticsButton(boolean z, boolean z2) {
        CustomCardView btnStatistics = this.binding.header.btnStatistics;
        Intrinsics.checkNotNullExpressionValue(btnStatistics, "btnStatistics");
        btnStatistics.setVisibility(z ? 0 : 8);
        CustomCardView btnStatistics2 = this.binding.header.btnStatistics;
        Intrinsics.checkNotNullExpressionValue(btnStatistics2, "btnStatistics");
        NewYearGiftsUiKt.setActionEnabled(btnStatistics2, !z2);
    }

    public final void openGift(int i) {
        this.mainPage.lockOpenButton();
        this.openRequestCounter++;
        send(new NewYearGiftsAction.OpenGift(i, "open-" + this.openRequestCounter));
    }

    public final void claim(int i) {
        NewYearGiftsOpeningDto opening;
        Long openingID;
        NewYearGiftsStateDto newYearGiftsStateDto = this.state;
        if (newYearGiftsStateDto == null || (opening = newYearGiftsStateDto.getOpening()) == null || (openingID = opening.getOpeningID()) == null) {
            return;
        }
        long longValue = openingID.longValue();
        this.isClaimPending = true;
        this.openPage.setClaimLocked(true);
        send(new NewYearGiftsAction.Claim(longValue, i));
    }

    public final void startOpenAll() {
        NewYearGiftsOpeningDto opening;
        NewYearGiftsStateDto newYearGiftsStateDto = this.state;
        if (newYearGiftsStateDto == null || (opening = newYearGiftsStateDto.getOpening()) == null || Intrinsics.areEqual((Object) opening.getCompleted(), (Object) true)) {
            return;
        }
        this.isOpenAllActive = true;
        Integer nextSlot = opening.getNextSlot();
        if (nextSlot != null) {
            claim(nextSlot.intValue());
        }
    }

    private final void continueOpenAll(NewYearGiftsOpenState newYearGiftsOpenState) {
        if (!this.isOpenAllActive || this.isClaimPending) {
            return;
        }
        if (newYearGiftsOpenState.getNextSlot() >= newYearGiftsOpenState.getTotalSlots()) {
            stopOpenAll();
        } else {
            claim(newYearGiftsOpenState.getNextSlot());
        }
    }

    private final void stopOpenAll() {
        this.isOpenAllActive = false;
    }

    public final void requestDetails(int i) {
        this.isDetailsPending = true;
        this.statsDialog.showDetailsLoading(i);
        send(new NewYearGiftsAction.StatisticsDetails(i, 0));
    }

    public final void closeScreen() {
        stopOpenAll();
        send(NewYearGiftsAction.Close.INSTANCE);
    }

    public final void requestPrizeDescription(NewYearGiftPrize newYearGiftPrize) {
        Integer itemId = newYearGiftPrize.getItemId();
        if (itemId != null) {
            int intValue = itemId.intValue();
            if (this.uiSession == null) {
                return;
            }
            notifyClick(0, 1, NewYearGiftsProtocol.INSTANCE.itemDescriptionJson(intValue));
        }
    }

    public final void send(NewYearGiftsAction newYearGiftsAction) {
        String str = this.uiSession;
        if (str == null) {
            return;
        }
        this.isCloseRequested = newYearGiftsAction instanceof NewYearGiftsAction.Close;
        notifyClick(0, 0, newYearGiftsAction.toJson(str));
    }

    private final NewYearGiftsDictionary resolveDictionary(NewYearGiftsDictionaryRefDto newYearGiftsDictionaryRefDto) {
        NewYearGiftsDictionary current = NewYearGiftsDictionaryRepository.INSTANCE.current(newYearGiftsDictionaryRefDto);
        if (current != null) {
            return current;
        }
        NewYearGiftsDictionary currentServerCache = NewYearGiftsDictionaryRepository.INSTANCE.currentServerCache();
        if (currentServerCache == null || !Intrinsics.areEqual(this.reloadedDictionaryRef, newYearGiftsDictionaryRefDto)) {
            this.reloadedDictionaryRef = newYearGiftsDictionaryRefDto;
            loadDictionary();
            return null;
        }
        return currentServerCache;
    }

    public final void loadDictionary() {
        this.isDictionaryFailed = false;
        showLoading();
        NewYearGiftsDictionaryRepository.INSTANCE.load(getTargetActivity(), getBackendID(), new Function1() {
            @Override
            public final Object invoke(Object obj) {
                return NewYearGiftsScreen.loadDictionary$lambda$0(NewYearGiftsScreen.this, (NewYearGiftsDictionary) obj);
            }
        });
    }

    static final Unit loadDictionary$lambda$0(NewYearGiftsScreen newYearGiftsScreen, NewYearGiftsDictionary newYearGiftsDictionary) {
        newYearGiftsScreen.isDictionaryFailed = newYearGiftsDictionary == null;
        if (newYearGiftsDictionary == null) {
            newYearGiftsScreen.showLoading();
        } else {
            newYearGiftsScreen.render();
        }
        return Unit.INSTANCE;
    }

    private final void showLoading() {
        NewYearGiftsScreenBinding newYearGiftsScreenBinding = this.binding;
        LinearLayout loadingOverlay = newYearGiftsScreenBinding.loadingOverlay;
        Intrinsics.checkNotNullExpressionValue(loadingOverlay, "loadingOverlay");
        loadingOverlay.setVisibility(0);
        FrameLayout root = newYearGiftsScreenBinding.mainPage.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        root.setVisibility(8);
        LinearLayout root2 = newYearGiftsScreenBinding.openPage.getRoot();
        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
        root2.setVisibility(8);
        CustomCardView btnStatistics = newYearGiftsScreenBinding.header.btnStatistics;
        Intrinsics.checkNotNullExpressionValue(btnStatistics, "btnStatistics");
        btnStatistics.setVisibility(8);
        this.statsDialog.setShown(false);
        newYearGiftsScreenBinding.tvLoading.setText(this.isDictionaryFailed ? R.string.new_year_gifts_loading_error : R.string.new_year_gifts_loading);
        NewYearGiftsCandyButton root3 = newYearGiftsScreenBinding.btnRetry.getRoot();
        Intrinsics.checkNotNullExpressionValue(root3, "getRoot(...)");
        root3.setVisibility(this.isDictionaryFailed ? 0 : 8);
    }

    private final void refreshItems() {
        this.mainPage.refreshItems();
        this.openPage.refreshItems();
        this.statsDialog.refreshItems();
    }

    private final void pauseOnHide() {
        this.isClaimPending = false;
        stopOpenAll();
    }

    private final void clearOnClose() {
        this.isCloseRequested = false;
        this.closedSession = this.uiSession;
        this.uiSession = null;
        this.revision = -1;
        this.state = null;
        this.isClaimPending = false;
        stopOpenAll();
        hideStats();
        this.openPage.reset();
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsScreen$Spawner;", "Lru/mrlargha/commonui/core/UIElementAbstractSpawner;", "<init>", "()V", "create", "Lru/mrlargha/commonui/core/SAMPUIElement;", "targetActivity", "Landroid/app/Activity;", "backendID", "", "correctIds", "", "Lru/mrlargha/commonui/core/UIElementID;", "getCorrectIds", "()Ljava/util/Set;", "new-year-gifts"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Spawner extends UIElementAbstractSpawner {
        private final Set<UIElementID> correctIds = SetsKt.setOf(UIElementID.ARIZONA_NEW_YEAR_GIFTS);

        @Override
        public SAMPUIElement create(Activity targetActivity, int i) {
            Intrinsics.checkNotNullParameter(targetActivity, "targetActivity");
            return new NewYearGiftsScreen(targetActivity, i);
        }

        @Override
        public Set<UIElementID> getCorrectIds() {
            return this.correctIds;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsScreen$Companion;", "", "<init>", "()V", "TAG", "", "new-year-gifts"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void onState(java.lang.String r6) {
        /*
            r5 = this;
            boolean r0 = ru.mrlargha.commonui.utils.MapperKt.isJsonValid(r6)
            r1 = 0
            if (r0 == 0) goto L2c
            java.lang.String r0 = "null"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 != 0) goto L2c
            java.lang.String r0 = "{}"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 != 0) goto L2c
            r0 = r6
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            if (r0 != 0) goto L21
            goto L2c
        L21:
            com.google.gson.Gson r0 = ru.mrlargha.commonui.utils.MapperKt.getGson()     // Catch: com.google.gson.JsonParseException -> L2c
            java.lang.Class<com.arizonagames.feature.arizona.newyeargifts.NewYearGiftsStateDto> r2 = com.arizonagames.feature.arizona.newyeargifts.NewYearGiftsStateDto.class
            java.lang.Object r6 = r0.fromJson(r6, r2)     // Catch: com.google.gson.JsonParseException -> L2c
            goto L2d
        L2c:
            r6 = r1
        L2d:
            com.arizonagames.feature.arizona.newyeargifts.NewYearGiftsStateDto r6 = (com.arizonagames.feature.arizona.newyeargifts.NewYearGiftsStateDto) r6
            if (r6 != 0) goto L32
            goto L97
        L32:
            java.lang.Integer r0 = r6.getVersion()
            if (r0 != 0) goto L39
            goto L40
        L39:
            int r0 = r0.intValue()
            r2 = 1
            if (r0 == r2) goto L59
        L40:
            java.lang.Integer r5 = r6.getVersion()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r0 = "Unsupported state version="
            r6.<init>(r0)
            java.lang.StringBuilder r5 = r6.append(r5)
            java.lang.String r5 = r5.toString()
            java.lang.String r6 = "NewYearGifts"
            android.util.Log.w(r6, r5)
            return
        L59:
            java.lang.String r0 = r6.getUiSession()
            if (r0 != 0) goto L60
            goto L97
        L60:
            java.lang.String r3 = r5.closedSession
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r3 == 0) goto L69
            goto L97
        L69:
            java.lang.String r3 = r5.uiSession
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            r4 = 0
            if (r3 != 0) goto L87
            r5.uiSession = r0
            r0 = -1
            r5.revision = r0
            r5.isCloseRequested = r4
            r5.isClaimPending = r4
            r5.stopOpenAll()
            r5.isStatsOpen = r4
            r5.isDetailsPending = r4
            com.arizonagames.feature.arizona.newyeargifts.pages.NewYearGiftsStatsDialog r0 = r5.statsDialog
            r0.reset()
        L87:
            java.lang.Integer r0 = r6.getRevision()
            if (r0 == 0) goto L92
            int r0 = r0.intValue()
            goto L93
        L92:
            r0 = r4
        L93:
            int r3 = r5.revision
            if (r0 > r3) goto L98
        L97:
            return
        L98:
            r5.revision = r0
            r5.state = r6
            r5.isClaimPending = r4
            com.arizonagames.feature.arizona.newyeargifts.NewYearGiftsErrorDto r0 = r6.getError()
            if (r0 != 0) goto Lb2
            com.arizonagames.feature.arizona.newyeargifts.NewYearGiftsPage$Companion r0 = com.arizonagames.feature.arizona.newyeargifts.NewYearGiftsPage.Companion
            java.lang.String r3 = r6.getPage()
            com.arizonagames.feature.arizona.newyeargifts.NewYearGiftsPage r0 = r0.of(r3)
            com.arizonagames.feature.arizona.newyeargifts.NewYearGiftsPage r3 = com.arizonagames.feature.arizona.newyeargifts.NewYearGiftsPage.STATISTICS_DETAILS
            if (r0 != r3) goto Lb4
        Lb2:
            r5.isDetailsPending = r4
        Lb4:
            com.arizonagames.feature.arizona.newyeargifts.NewYearGiftsErrorDto r6 = r6.getError()
            if (r6 == 0) goto Lde
            java.lang.String r6 = r6.getMessage()
            if (r6 == 0) goto Lde
            r0 = r6
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            boolean r0 = kotlin.text.StringsKt.isBlank(r0)
            if (r0 != 0) goto Lca
            r1 = r6
        Lca:
            if (r1 == 0) goto Lde
            r5.stopOpenAll()
            android.app.Activity r6 = r5.getTargetActivity()
            android.content.Context r6 = (android.content.Context) r6
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            android.widget.Toast r6 = android.widget.Toast.makeText(r6, r1, r2)
            r6.show()
        Lde:
            r5.render()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizonagames.feature.arizona.newyeargifts.NewYearGiftsScreen.onState(java.lang.String):void");
    }
}

package ru.mrlargha.arizonaui.situation;

import android.app.Activity;
import android.content.res.ColorStateList;
import android.text.SpannableString;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.arizona.common.utils.EasyAnimation;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.mrlargha.arizonaui.R;
import ru.mrlargha.arizonaui.databinding.SituationScreenBinding;
import ru.mrlargha.arizonaui.situation.RolesAdapter;
import ru.mrlargha.commonui.core.SAMPUIElement;
import ru.mrlargha.commonui.core.UIElementAbstractSpawner;
import ru.mrlargha.commonui.core.UIElementID;
import ru.mrlargha.commonui.utils.MapperKt;
import ru.mrlargha.commonui.utils.UtilsKt;
import ru.mrlargha.commonui.utils.emoji.ChatEmoji;
import ru.mrlargha.commonui.utils.ui.money.MoneyElementKt;
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 02\u00020\u0001:\u000201B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0016\u0010\u001f\u001a\u00020\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020!0 H\u0002J\u0010\u0010\"\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020#H\u0002J\u0010\u0010$\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020%H\u0002J\u0010\u0010&\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020%H\u0002J\u0010\u0010'\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020%H\u0002J\u0010\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u0005H\u0002J\u0014\u0010+\u001a\u00020\u001c*\u00020,2\u0006\u0010-\u001a\u00020\u0005H\u0002J\u0018\u0010.\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020)2\u0006\u0010/\u001a\u00020\u0005H\u0016R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0016\u001a\n \u0018*\u0004\u0018\u00010\u00170\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lru/mrlargha/arizonaui/situation/SituationScreen;", "Lru/mrlargha/commonui/core/SAMPUIElement;", "targetActivity", "Landroid/app/Activity;", "backendID", "", "<init>", "(Landroid/app/Activity;I)V", "situationScreen", "Landroidx/constraintlayout/widget/ConstraintLayout;", "isMoreInfoOpened", "", "isEpidemicZoneFinalPage", "binding", "Lru/mrlargha/arizonaui/databinding/SituationScreenBinding;", "rolesAdapter", "Lru/mrlargha/arizonaui/situation/RolesAdapter;", "awardsAdapter", "Lru/mrlargha/arizonaui/situation/AwardsAdapter;", "statsAdapter", "Lru/mrlargha/arizonaui/situation/StatsAdapter;", "bonusPartPaintFlags", "bonusPartTextColors", "Landroid/content/res/ColorStateList;", "kotlin.jvm.PlatformType", "awardsListTopMargin", "bonusContainerTopMargin", "setAlertInfo", "", "data", "Lru/mrlargha/arizonaui/situation/SituationScreen$Companion$AlertInfo;", "setRolesInfo", "", "Lru/mrlargha/arizonaui/situation/SituationScreen$Companion$RoleInfo;", "setChosenRoleInfo", "Lru/mrlargha/arizonaui/situation/SituationScreen$Companion$ChosenRoleInfo;", "setFinalPageInfo", "Lru/mrlargha/arizonaui/situation/SituationScreen$Companion$FinalPageInfo;", "setSituationFinalPage", "setEpidemicZoneFinalPage", "getPromoHoursText", "", "hours", "setTopMargin", "Landroid/view/View;", "margin", "onBackendMessageHandled", "subId", "Companion", "Spawner", "ArizonaUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class SituationScreen extends SAMPUIElement {
    public static final Companion Companion = new Companion(null);
    private static final String EPIDEMIC_ZONE_EVENT_KIND = "epidemicZone";
    private final AwardsAdapter awardsAdapter;
    private final int awardsListTopMargin;
    private final SituationScreenBinding binding;
    private final int bonusContainerTopMargin;
    private final int bonusPartPaintFlags;
    private final ColorStateList bonusPartTextColors;
    private boolean isEpidemicZoneFinalPage;
    private boolean isMoreInfoOpened;
    private final RolesAdapter rolesAdapter;
    private final ConstraintLayout situationScreen;
    private final StatsAdapter statsAdapter;

    public static final void setAlertInfo$lambda$0$2(View view) {
    }

    public SituationScreen(Activity targetActivity, int i) {
        super(targetActivity, i);
        Intrinsics.checkNotNullParameter(targetActivity, "targetActivity");
        View inflate = targetActivity.getLayoutInflater().inflate(R.layout.situation_screen, (ViewGroup) null);
        Intrinsics.checkNotNull(inflate, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        ConstraintLayout constraintLayout = (ConstraintLayout) inflate;
        this.situationScreen = constraintLayout;
        final SituationScreenBinding bind = SituationScreenBinding.bind(constraintLayout);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.binding = bind;
        RolesAdapter rolesAdapter = new RolesAdapter();
        this.rolesAdapter = rolesAdapter;
        this.awardsAdapter = new AwardsAdapter();
        StatsAdapter statsAdapter = new StatsAdapter();
        this.statsAdapter = statsAdapter;
        this.bonusPartPaintFlags = bind.bonusPart.getPaintFlags();
        this.bonusPartTextColors = bind.bonusPart.getTextColors();
        RecyclerView listAwardsPremium = bind.listAwardsPremium;
        Intrinsics.checkNotNullExpressionValue(listAwardsPremium, "listAwardsPremium");
        ViewGroup.LayoutParams layoutParams = listAwardsPremium.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        this.awardsListTopMargin = marginLayoutParams != null ? marginLayoutParams.topMargin : 0;
        ConstraintLayout bonusContainer = bind.bonusContainer;
        Intrinsics.checkNotNullExpressionValue(bonusContainer, "bonusContainer");
        ViewGroup.LayoutParams layoutParams2 = bonusContainer.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
        this.bonusContainerTopMargin = marginLayoutParams2 != null ? marginLayoutParams2.topMargin : 0;
        constraintLayout.setClickable(true);
        SAMPUIElement.addViewToConstraintLayout$default(this, constraintLayout, -1, -1, false, 8, null);
        bind.situationRc.setAdapter(rolesAdapter);
        bind.statsRc.setAdapter(statsAdapter);
        rolesAdapter.setOnRoleClickListener(new RolesAdapter.OnRoleClickListener() {
            @Override
            public void callback(int i2) {
                SituationScreen.this.notifyClick(0, 2, String.valueOf(i2));
            }
        });
        EasyAnimation easyAnimation = EasyAnimation.INSTANCE;
        ImageView chooseRolePageBackButton = bind.chooseRolePageBackButton;
        Intrinsics.checkNotNullExpressionValue(chooseRolePageBackButton, "chooseRolePageBackButton");
        EasyAnimation.animateClick$default(easyAnimation, chooseRolePageBackButton, 0L, null, new Function0() {
            @Override
            public final Object invoke() {
                return SituationScreen.lambda$0$0(SituationScreenBinding.this);
            }
        }, 3, null);
        EasyAnimation easyAnimation2 = EasyAnimation.INSTANCE;
        ImageView chooseRolePageExitButton = bind.chooseRolePageExitButton;
        Intrinsics.checkNotNullExpressionValue(chooseRolePageExitButton, "chooseRolePageExitButton");
        EasyAnimation.animateClick$default(easyAnimation2, chooseRolePageExitButton, 0L, null, new Function0() {
            @Override
            public final Object invoke() {
                return SituationScreen.lambda$0$1(SituationScreen.this);
            }
        }, 3, null);
        EasyAnimation easyAnimation3 = EasyAnimation.INSTANCE;
        ImageView successRolePageExitButton = bind.successRolePageExitButton;
        Intrinsics.checkNotNullExpressionValue(successRolePageExitButton, "successRolePageExitButton");
        EasyAnimation.animateClick$default(easyAnimation3, successRolePageExitButton, 0L, null, new Function0() {
            @Override
            public final Object invoke() {
                return SituationScreen.lambda$0$2(SituationScreen.this);
            }
        }, 3, null);
        EasyAnimation easyAnimation4 = EasyAnimation.INSTANCE;
        ImageView lastPageExitButton = bind.lastPageExitButton;
        Intrinsics.checkNotNullExpressionValue(lastPageExitButton, "lastPageExitButton");
        EasyAnimation.animateClick$default(easyAnimation4, lastPageExitButton, 0L, null, new Function0() {
            @Override
            public final Object invoke() {
                return SituationScreen.lambda$0$3(SituationScreen.this);
            }
        }, 3, null);
        EasyAnimation easyAnimation5 = EasyAnimation.INSTANCE;
        ConstraintLayout moreInfoButton = bind.moreInfoButton;
        Intrinsics.checkNotNullExpressionValue(moreInfoButton, "moreInfoButton");
        EasyAnimation.animateClick$default(easyAnimation5, moreInfoButton, 0L, null, new Function0() {
            @Override
            public final Object invoke() {
                return SituationScreen.lambda$0$4(SituationScreen.this, bind);
            }
        }, 3, null);
    }

    static final Unit lambda$0$0(SituationScreenBinding situationScreenBinding) {
        situationScreenBinding.lastPage.setVisibility(8);
        situationScreenBinding.chooseRolePage.setVisibility(8);
        situationScreenBinding.successRolePage.setVisibility(8);
        situationScreenBinding.alertPage.setVisibility(0);
        return Unit.INSTANCE;
    }

    static final Unit lambda$0$1(SituationScreen situationScreen) {
        SAMPUIElement.notifyClick$default(situationScreen, 0, 0, null, 4, null);
        return Unit.INSTANCE;
    }

    static final Unit lambda$0$2(SituationScreen situationScreen) {
        SAMPUIElement.notifyClick$default(situationScreen, 0, 0, null, 4, null);
        return Unit.INSTANCE;
    }

    static final Unit lambda$0$3(SituationScreen situationScreen) {
        SAMPUIElement.notifyClick$default(situationScreen, 0, 0, null, 4, null);
        return Unit.INSTANCE;
    }

    static final Unit lambda$0$4(SituationScreen situationScreen, SituationScreenBinding situationScreenBinding) {
        if (situationScreen.isEpidemicZoneFinalPage) {
            SAMPUIElement.notifyClick$default(situationScreen, 0, 0, null, 4, null);
            return Unit.INSTANCE;
        }
        boolean z = situationScreen.isMoreInfoOpened;
        situationScreen.isMoreInfoOpened = !z;
        if (!z) {
            situationScreenBinding.moreInfoButtonIc.setRotation(180.0f);
            situationScreenBinding.statContainer.setVisibility(0);
        } else {
            situationScreenBinding.moreInfoButtonIc.setRotation(0.0f);
            situationScreenBinding.statContainer.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    private final void setAlertInfo(Companion.AlertInfo alertInfo) {
        SpannableString moneyFormattedSpannable$default;
        SituationScreenBinding situationScreenBinding = this.binding;
        situationScreenBinding.lastPage.setVisibility(8);
        situationScreenBinding.chooseRolePage.setVisibility(8);
        situationScreenBinding.successRolePage.setVisibility(8);
        situationScreenBinding.alertPage.setVisibility(0);
        situationScreenBinding.mainPageTitle.setText(alertInfo.getTitle());
        situationScreenBinding.mainPageDescription.setText(ChatEmoji.toSpannable$default(ChatEmoji.INSTANCE, alertInfo.getDescription(), 0.0f, null, 3, null));
        TextView textView = situationScreenBinding.actionButtonMoney;
        if (Intrinsics.areEqual(alertInfo.getEventKind(), EPIDEMIC_ZONE_EVENT_KIND)) {
            moneyFormattedSpannable$default = MoneyElementKt.toMoneyFormattedSpannable$default(alertInfo.getJoinReward(), false, null, null, null, 15, null);
        } else {
            moneyFormattedSpannable$default = MoneyElementKt.toMoneyFormattedSpannable$default(alertInfo.getJoinReward(), false, "+", null, null, 13, null);
        }
        textView.setText(moneyFormattedSpannable$default);
        ImageView dollarIc = situationScreenBinding.dollarIc;
        Intrinsics.checkNotNullExpressionValue(dollarIc, "dollarIc");
        dollarIc.setVisibility(UtilsKt.isArizonaType() ? 8 : 0);
        EasyAnimation easyAnimation = EasyAnimation.INSTANCE;
        ConstraintLayout mainPageCloseButton = situationScreenBinding.mainPageCloseButton;
        Intrinsics.checkNotNullExpressionValue(mainPageCloseButton, "mainPageCloseButton");
        EasyAnimation.animateClick$default(easyAnimation, mainPageCloseButton, 0L, null, new Function0() {
            @Override
            public final Object invoke() {
                Unit alertInfo$lambda$0$0;
                alertInfo$lambda$0$0 = SituationScreen.setAlertInfo$lambda$0$0(SituationScreen.this);
                return alertInfo$lambda$0$0;
            }
        }, 3, null);
        if (alertInfo.getJoinable()) {
            situationScreenBinding.mainPageActionButton.setBackgroundResource(R.drawable.situation_main_page_action_button_bg);
            EasyAnimation easyAnimation2 = EasyAnimation.INSTANCE;
            ConstraintLayout mainPageActionButton = situationScreenBinding.mainPageActionButton;
            Intrinsics.checkNotNullExpressionValue(mainPageActionButton, "mainPageActionButton");
            EasyAnimation.animateClick$default(easyAnimation2, mainPageActionButton, 0L, null, new Function0() {
                @Override
                public final Object invoke() {
                    Unit alertInfo$lambda$0$1;
                    alertInfo$lambda$0$1 = SituationScreen.setAlertInfo$lambda$0$1(SituationScreen.this);
                    return alertInfo$lambda$0$1;
                }
            }, 3, null);
            return;
        }
        situationScreenBinding.mainPageActionButton.setBackgroundResource(R.drawable.situation_main_page_close_button_bg);
        situationScreenBinding.mainPageActionButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                SituationScreen.setAlertInfo$lambda$0$2(view);
            }
        });
    }

    public static final Unit setAlertInfo$lambda$0$0(SituationScreen situationScreen) {
        SAMPUIElement.notifyClick$default(situationScreen, 0, 0, null, 4, null);
        return Unit.INSTANCE;
    }

    public static final Unit setAlertInfo$lambda$0$1(SituationScreen situationScreen) {
        SAMPUIElement.notifyClick$default(situationScreen, 0, 1, null, 4, null);
        return Unit.INSTANCE;
    }

    private final void setRolesInfo(List<Companion.RoleInfo> list) {
        SituationScreenBinding situationScreenBinding = this.binding;
        situationScreenBinding.lastPage.setVisibility(8);
        situationScreenBinding.successRolePage.setVisibility(8);
        situationScreenBinding.alertPage.setVisibility(8);
        situationScreenBinding.chooseRolePage.setVisibility(0);
        this.rolesAdapter.addRoles(list);
    }

    private final void setChosenRoleInfo(Companion.ChosenRoleInfo chosenRoleInfo) {
        SituationScreenBinding situationScreenBinding = this.binding;
        situationScreenBinding.lastPage.setVisibility(8);
        situationScreenBinding.alertPage.setVisibility(8);
        situationScreenBinding.chooseRolePage.setVisibility(8);
        situationScreenBinding.successRolePage.setVisibility(0);
        situationScreenBinding.successRolePageRole.setText(chosenRoleInfo.getSubTitle());
        situationScreenBinding.successRolePageDescription.setText(ChatEmoji.toSpannable$default(ChatEmoji.INSTANCE, chosenRoleInfo.getDescription(), 0.0f, null, 3, null));
    }

    private final void setFinalPageInfo(Companion.FinalPageInfo finalPageInfo) {
        boolean areEqual = Intrinsics.areEqual(finalPageInfo.getEventKind(), EPIDEMIC_ZONE_EVENT_KIND);
        this.isEpidemicZoneFinalPage = areEqual;
        SituationScreenBinding situationScreenBinding = this.binding;
        situationScreenBinding.alertPage.setVisibility(8);
        situationScreenBinding.chooseRolePage.setVisibility(8);
        situationScreenBinding.successRolePage.setVisibility(8);
        situationScreenBinding.lastPage.setVisibility(0);
        this.isMoreInfoOpened = false;
        situationScreenBinding.moreInfoButtonIc.setRotation(0.0f);
        if (areEqual) {
            setEpidemicZoneFinalPage(finalPageInfo);
        } else {
            setSituationFinalPage(finalPageInfo);
        }
        this.awardsAdapter.addWinnerInfo(finalPageInfo.getWinners());
        this.statsAdapter.addStatInfo(finalPageInfo.getStats());
    }

    private final void setSituationFinalPage(Companion.FinalPageInfo finalPageInfo) {
        SituationScreenBinding situationScreenBinding = this.binding;
        situationScreenBinding.lastPageTitle.setText(R.string.situation_event_finished);
        situationScreenBinding.lastPageSuccessIc.setVisibility(0);
        situationScreenBinding.listAwardsPremium.setAdapter(null);
        situationScreenBinding.listAwardsPremium.setVisibility(0);
        RecyclerView listAwardsPremium = situationScreenBinding.listAwardsPremium;
        Intrinsics.checkNotNullExpressionValue(listAwardsPremium, "listAwardsPremium");
        setTopMargin(listAwardsPremium, this.awardsListTopMargin);
        situationScreenBinding.bonusContainer.setVisibility(0);
        ConstraintLayout bonusContainer = situationScreenBinding.bonusContainer;
        Intrinsics.checkNotNullExpressionValue(bonusContainer, "bonusContainer");
        setTopMargin(bonusContainer, this.bonusContainerTopMargin);
        situationScreenBinding.bonusPart.setPaintFlags(8);
        situationScreenBinding.bonusPart.setTextColor(this.bonusPartTextColors);
        situationScreenBinding.bonusPart.setText(getTargetActivity().getString(R.string.situation_promo_bonus, new Object[]{Integer.valueOf(finalPageInfo.getPromoPayDayValue())}));
        situationScreenBinding.secondPart.setText(" " + getTargetActivity().getString(R.string.situation_promo_suffix, new Object[]{getPromoHoursText(finalPageInfo.getPromoPayDayHours())}));
        situationScreenBinding.statContainer.setVisibility(8);
        situationScreenBinding.moreInfoButtonText.setText(R.string.situation_expand_stats);
        situationScreenBinding.moreInfoButtonIc.setVisibility(0);
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void setEpidemicZoneFinalPage(ru.mrlargha.arizonaui.situation.SituationScreen.Companion.FinalPageInfo r8) {
        /*
            Method dump skipped, instructions count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.arizonaui.situation.SituationScreen.setEpidemicZoneFinalPage(ru.mrlargha.arizonaui.situation.SituationScreen$Companion$FinalPageInfo):void");
    }

    private final String getPromoHoursText(int i) {
        String quantityString = getTargetActivity().getResources().getQuantityString(R.plurals.situation_promo_hours, i, Integer.valueOf(i));
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        return quantityString;
    }

    @Override
    public void onBackendMessageHandled(String data, int i) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (i == 0) {
            setAlertInfo((Companion.AlertInfo) MapperKt.toModel(data, Companion.AlertInfo.class));
        } else if (i == 1) {
            setRolesInfo(MapperKt.toListModel(data, Companion.RoleInfo.class));
        } else if (i == 2) {
            setChosenRoleInfo((Companion.ChosenRoleInfo) MapperKt.toModel(data, Companion.ChosenRoleInfo.class));
        } else if (i != 3) {
        } else {
            setFinalPageInfo((Companion.FinalPageInfo) MapperKt.toModel(data, Companion.FinalPageInfo.class));
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0006\u0006\u0007\b\t\n\u000bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lru/mrlargha/arizonaui/situation/SituationScreen$Companion;", "", "<init>", "()V", "EPIDEMIC_ZONE_EVENT_KIND", "", "FinalPageInfo", "WinnerInfo", "StatInfo", "AlertInfo", "RoleInfo", "ChosenRoleInfo", "ArizonaUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\bHÆ\u0003J\t\u0010\u001f\u001a\u00020\bHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u0010\u0010\"\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u001aJf\u0010#\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010$J\u0014\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010(\u001a\u00020\bHÖ\u0081\u0004J\n\u0010)\u001a\u00020\u000bHÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0015\u0010\r\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001a¨\u0006*"}, d2 = {"Lru/mrlargha/arizonaui/situation/SituationScreen$Companion$FinalPageInfo;", "", "winners", "", "Lru/mrlargha/arizonaui/situation/SituationScreen$Companion$WinnerInfo;", "stats", "Lru/mrlargha/arizonaui/situation/SituationScreen$Companion$StatInfo;", "promoPayDayValue", "", "promoPayDayHours", "eventKind", "", "title", FirebaseAnalytics.Param.SUCCESS, "<init>", "(Ljava/util/List;Ljava/util/List;IILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getWinners", "()Ljava/util/List;", "getStats", "getPromoPayDayValue", "()I", "getPromoPayDayHours", "getEventKind", "()Ljava/lang/String;", "getTitle", "getSuccess", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/util/List;Ljava/util/List;IILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lru/mrlargha/arizonaui/situation/SituationScreen$Companion$FinalPageInfo;", "equals", "", "other", "hashCode", "toString", "ArizonaUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final class FinalPageInfo {
            private final String eventKind;
            private final int promoPayDayHours;
            private final int promoPayDayValue;
            private final List<StatInfo> stats;
            private final Integer success;
            private final String title;
            private final List<WinnerInfo> winners;

            public static FinalPageInfo copy$default(FinalPageInfo finalPageInfo, List list, List list2, int i, int i2, String str, String str2, Integer num, int i3, Object obj) {
                List<WinnerInfo> list3 = list;
                if ((i3 & 1) != 0) {
                    list3 = finalPageInfo.winners;
                }
                List<StatInfo> list4 = list2;
                if ((i3 & 2) != 0) {
                    list4 = finalPageInfo.stats;
                }
                if ((i3 & 4) != 0) {
                    i = finalPageInfo.promoPayDayValue;
                }
                if ((i3 & 8) != 0) {
                    i2 = finalPageInfo.promoPayDayHours;
                }
                if ((i3 & 16) != 0) {
                    str = finalPageInfo.eventKind;
                }
                if ((i3 & 32) != 0) {
                    str2 = finalPageInfo.title;
                }
                if ((i3 & 64) != 0) {
                    num = finalPageInfo.success;
                }
                String str3 = str2;
                Integer num2 = num;
                String str4 = str;
                int i4 = i;
                return finalPageInfo.copy(list3, list4, i4, i2, str4, str3, num2);
            }

            public final List<WinnerInfo> component1() {
                return this.winners;
            }

            public final List<StatInfo> component2() {
                return this.stats;
            }

            public final int component3() {
                return this.promoPayDayValue;
            }

            public final int component4() {
                return this.promoPayDayHours;
            }

            public final String component5() {
                return this.eventKind;
            }

            public final String component6() {
                return this.title;
            }

            public final Integer component7() {
                return this.success;
            }

            public final FinalPageInfo copy(List<WinnerInfo> winners, List<StatInfo> stats, int i, int i2, String str, String str2, Integer num) {
                Intrinsics.checkNotNullParameter(winners, "winners");
                Intrinsics.checkNotNullParameter(stats, "stats");
                return new FinalPageInfo(winners, stats, i, i2, str, str2, num);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof FinalPageInfo) {
                    FinalPageInfo finalPageInfo = (FinalPageInfo) obj;
                    return Intrinsics.areEqual(this.winners, finalPageInfo.winners) && Intrinsics.areEqual(this.stats, finalPageInfo.stats) && this.promoPayDayValue == finalPageInfo.promoPayDayValue && this.promoPayDayHours == finalPageInfo.promoPayDayHours && Intrinsics.areEqual(this.eventKind, finalPageInfo.eventKind) && Intrinsics.areEqual(this.title, finalPageInfo.title) && Intrinsics.areEqual(this.success, finalPageInfo.success);
                }
                return false;
            }

            public int hashCode() {
                int hashCode = ((((((this.winners.hashCode() * 31) + this.stats.hashCode()) * 31) + Integer.hashCode(this.promoPayDayValue)) * 31) + Integer.hashCode(this.promoPayDayHours)) * 31;
                String str = this.eventKind;
                int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
                String str2 = this.title;
                int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
                Integer num = this.success;
                return hashCode3 + (num != null ? num.hashCode() : 0);
            }

            public String toString() {
                List<WinnerInfo> list = this.winners;
                List<StatInfo> list2 = this.stats;
                int i = this.promoPayDayValue;
                int i2 = this.promoPayDayHours;
                String str = this.eventKind;
                String str2 = this.title;
                return "FinalPageInfo(winners=" + list + ", stats=" + list2 + ", promoPayDayValue=" + i + ", promoPayDayHours=" + i2 + ", eventKind=" + str + ", title=" + str2 + ", success=" + this.success + ")";
            }

            public FinalPageInfo(List<WinnerInfo> winners, List<StatInfo> stats, int i, int i2, String str, String str2, Integer num) {
                Intrinsics.checkNotNullParameter(winners, "winners");
                Intrinsics.checkNotNullParameter(stats, "stats");
                this.winners = winners;
                this.stats = stats;
                this.promoPayDayValue = i;
                this.promoPayDayHours = i2;
                this.eventKind = str;
                this.title = str2;
                this.success = num;
            }

            public final List<WinnerInfo> getWinners() {
                return this.winners;
            }

            public final List<StatInfo> getStats() {
                return this.stats;
            }

            public final int getPromoPayDayValue() {
                return this.promoPayDayValue;
            }

            public final int getPromoPayDayHours() {
                return this.promoPayDayHours;
            }

            public final String getEventKind() {
                return this.eventKind;
            }

            public final String getTitle() {
                return this.title;
            }

            public final Integer getSuccess() {
                return this.success;
            }
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u001c"}, d2 = {"Lru/mrlargha/arizonaui/situation/SituationScreen$Companion$WinnerInfo;", "", "position", "", "title", "", "money", "", "points", "<init>", "(ILjava/lang/String;JLjava/lang/String;)V", "getPosition", "()I", "getTitle", "()Ljava/lang/String;", "getMoney", "()J", "getPoints", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "ArizonaUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final class WinnerInfo {
            private final long money;
            private final String points;
            private final int position;
            private final String title;

            public static WinnerInfo copy$default(WinnerInfo winnerInfo, int i, String str, long j, String str2, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = winnerInfo.position;
                }
                if ((i2 & 2) != 0) {
                    str = winnerInfo.title;
                }
                if ((i2 & 4) != 0) {
                    j = winnerInfo.money;
                }
                if ((i2 & 8) != 0) {
                    str2 = winnerInfo.points;
                }
                String str3 = str2;
                return winnerInfo.copy(i, str, j, str3);
            }

            public final int component1() {
                return this.position;
            }

            public final String component2() {
                return this.title;
            }

            public final long component3() {
                return this.money;
            }

            public final String component4() {
                return this.points;
            }

            public final WinnerInfo copy(int i, String title, long j, String points) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(points, "points");
                return new WinnerInfo(i, title, j, points);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof WinnerInfo) {
                    WinnerInfo winnerInfo = (WinnerInfo) obj;
                    return this.position == winnerInfo.position && Intrinsics.areEqual(this.title, winnerInfo.title) && this.money == winnerInfo.money && Intrinsics.areEqual(this.points, winnerInfo.points);
                }
                return false;
            }

            public int hashCode() {
                return (((((Integer.hashCode(this.position) * 31) + this.title.hashCode()) * 31) + Long.hashCode(this.money)) * 31) + this.points.hashCode();
            }

            public String toString() {
                int i = this.position;
                String str = this.title;
                long j = this.money;
                return "WinnerInfo(position=" + i + ", title=" + str + ", money=" + j + ", points=" + this.points + ")";
            }

            public WinnerInfo(int i, String title, long j, String points) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(points, "points");
                this.position = i;
                this.title = title;
                this.money = j;
                this.points = points;
            }

            public final int getPosition() {
                return this.position;
            }

            public final String getTitle() {
                return this.title;
            }

            public final long getMoney() {
                return this.money;
            }

            public final String getPoints() {
                return this.points;
            }
        }

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lru/mrlargha/arizonaui/situation/SituationScreen$Companion$StatInfo;", "", "icon", "", "title", "value", "subValue", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getIcon", "()Ljava/lang/String;", "getTitle", "getValue", "getSubValue", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "ArizonaUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final class StatInfo {
            private final String icon;
            private final String subValue;
            private final String title;
            private final String value;

            public static StatInfo copy$default(StatInfo statInfo, String str, String str2, String str3, String str4, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = statInfo.icon;
                }
                if ((i & 2) != 0) {
                    str2 = statInfo.title;
                }
                if ((i & 4) != 0) {
                    str3 = statInfo.value;
                }
                if ((i & 8) != 0) {
                    str4 = statInfo.subValue;
                }
                return statInfo.copy(str, str2, str3, str4);
            }

            public final String component1() {
                return this.icon;
            }

            public final String component2() {
                return this.title;
            }

            public final String component3() {
                return this.value;
            }

            public final String component4() {
                return this.subValue;
            }

            public final StatInfo copy(String icon, String title, String value, String subValue) {
                Intrinsics.checkNotNullParameter(icon, "icon");
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(value, "value");
                Intrinsics.checkNotNullParameter(subValue, "subValue");
                return new StatInfo(icon, title, value, subValue);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof StatInfo) {
                    StatInfo statInfo = (StatInfo) obj;
                    return Intrinsics.areEqual(this.icon, statInfo.icon) && Intrinsics.areEqual(this.title, statInfo.title) && Intrinsics.areEqual(this.value, statInfo.value) && Intrinsics.areEqual(this.subValue, statInfo.subValue);
                }
                return false;
            }

            public int hashCode() {
                return (((((this.icon.hashCode() * 31) + this.title.hashCode()) * 31) + this.value.hashCode()) * 31) + this.subValue.hashCode();
            }

            public String toString() {
                String str = this.icon;
                String str2 = this.title;
                String str3 = this.value;
                return "StatInfo(icon=" + str + ", title=" + str2 + ", value=" + str3 + ", subValue=" + this.subValue + ")";
            }

            public StatInfo(String icon, String title, String value, String subValue) {
                Intrinsics.checkNotNullParameter(icon, "icon");
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(value, "value");
                Intrinsics.checkNotNullParameter(subValue, "subValue");
                this.icon = icon;
                this.title = title;
                this.value = value;
                this.subValue = subValue;
            }

            public final String getIcon() {
                return this.icon;
            }

            public final String getTitle() {
                return this.title;
            }

            public final String getValue() {
                return this.value;
            }

            public final String getSubValue() {
                return this.subValue;
            }
        }

        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J=\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u001a\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006\u001f"}, d2 = {"Lru/mrlargha/arizonaui/situation/SituationScreen$Companion$AlertInfo;", "", "title", "", "description", "joinReward", "", "joinable", "", "eventKind", "<init>", "(Ljava/lang/String;Ljava/lang/String;JZLjava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getDescription", "getJoinReward", "()J", "getJoinable", "()Z", "getEventKind", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "ArizonaUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final class AlertInfo {
            private final String description;
            private final String eventKind;
            private final long joinReward;
            private final boolean joinable;
            private final String title;

            public static AlertInfo copy$default(AlertInfo alertInfo, String str, String str2, long j, boolean z, String str3, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = alertInfo.title;
                }
                if ((i & 2) != 0) {
                    str2 = alertInfo.description;
                }
                if ((i & 4) != 0) {
                    j = alertInfo.joinReward;
                }
                if ((i & 8) != 0) {
                    z = alertInfo.joinable;
                }
                if ((i & 16) != 0) {
                    str3 = alertInfo.eventKind;
                }
                long j2 = j;
                return alertInfo.copy(str, str2, j2, z, str3);
            }

            public final String component1() {
                return this.title;
            }

            public final String component2() {
                return this.description;
            }

            public final long component3() {
                return this.joinReward;
            }

            public final boolean component4() {
                return this.joinable;
            }

            public final String component5() {
                return this.eventKind;
            }

            public final AlertInfo copy(String title, String description, long j, boolean z, String str) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(description, "description");
                return new AlertInfo(title, description, j, z, str);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof AlertInfo) {
                    AlertInfo alertInfo = (AlertInfo) obj;
                    return Intrinsics.areEqual(this.title, alertInfo.title) && Intrinsics.areEqual(this.description, alertInfo.description) && this.joinReward == alertInfo.joinReward && this.joinable == alertInfo.joinable && Intrinsics.areEqual(this.eventKind, alertInfo.eventKind);
                }
                return false;
            }

            public int hashCode() {
                int hashCode = ((((((this.title.hashCode() * 31) + this.description.hashCode()) * 31) + Long.hashCode(this.joinReward)) * 31) + Boolean.hashCode(this.joinable)) * 31;
                String str = this.eventKind;
                return hashCode + (str == null ? 0 : str.hashCode());
            }

            public String toString() {
                String str = this.title;
                String str2 = this.description;
                long j = this.joinReward;
                boolean z = this.joinable;
                return "AlertInfo(title=" + str + ", description=" + str2 + ", joinReward=" + j + ", joinable=" + z + ", eventKind=" + this.eventKind + ")";
            }

            public AlertInfo(String title, String description, long j, boolean z, String str) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(description, "description");
                this.title = title;
                this.description = description;
                this.joinReward = j;
                this.joinable = z;
                this.eventKind = str;
            }

            public final String getTitle() {
                return this.title;
            }

            public final String getDescription() {
                return this.description;
            }

            public final long getJoinReward() {
                return this.joinReward;
            }

            public final boolean getJoinable() {
                return this.joinable;
            }

            public final String getEventKind() {
                return this.eventKind;
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001d\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\bHÆ\u0003J\t\u0010\u001d\u001a\u00020\bHÆ\u0003J\t\u0010\u001e\u001a\u00020\bHÆ\u0003J\t\u0010\u001f\u001a\u00020\bHÆ\u0003JO\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\bHÆ\u0001J\u0014\u0010!\u001a\u00020\u00032\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010#\u001a\u00020\bHÖ\u0081\u0004J\n\u0010$\u001a\u00020\u0005HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015¨\u0006%"}, d2 = {"Lru/mrlargha/arizonaui/situation/SituationScreen$Companion$RoleInfo;", "", "isPressed", "", "title", "", "description", "minRank", "", "slots", "maxSlots", "imageId", "<init>", "(ZLjava/lang/String;Ljava/lang/String;IIII)V", "()Z", "setPressed", "(Z)V", "getTitle", "()Ljava/lang/String;", "getDescription", "getMinRank", "()I", "getSlots", "getMaxSlots", "getImageId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "ArizonaUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final class RoleInfo {
            private final String description;
            private final int imageId;
            private boolean isPressed;
            private final int maxSlots;
            private final int minRank;
            private final int slots;
            private final String title;

            public static RoleInfo copy$default(RoleInfo roleInfo, boolean z, String str, String str2, int i, int i2, int i3, int i4, int i5, Object obj) {
                if ((i5 & 1) != 0) {
                    z = roleInfo.isPressed;
                }
                if ((i5 & 2) != 0) {
                    str = roleInfo.title;
                }
                if ((i5 & 4) != 0) {
                    str2 = roleInfo.description;
                }
                if ((i5 & 8) != 0) {
                    i = roleInfo.minRank;
                }
                if ((i5 & 16) != 0) {
                    i2 = roleInfo.slots;
                }
                if ((i5 & 32) != 0) {
                    i3 = roleInfo.maxSlots;
                }
                if ((i5 & 64) != 0) {
                    i4 = roleInfo.imageId;
                }
                int i6 = i3;
                int i7 = i4;
                int i8 = i2;
                String str3 = str2;
                return roleInfo.copy(z, str, str3, i, i8, i6, i7);
            }

            public final boolean component1() {
                return this.isPressed;
            }

            public final String component2() {
                return this.title;
            }

            public final String component3() {
                return this.description;
            }

            public final int component4() {
                return this.minRank;
            }

            public final int component5() {
                return this.slots;
            }

            public final int component6() {
                return this.maxSlots;
            }

            public final int component7() {
                return this.imageId;
            }

            public final RoleInfo copy(boolean z, String title, String description, int i, int i2, int i3, int i4) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(description, "description");
                return new RoleInfo(z, title, description, i, i2, i3, i4);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof RoleInfo) {
                    RoleInfo roleInfo = (RoleInfo) obj;
                    return this.isPressed == roleInfo.isPressed && Intrinsics.areEqual(this.title, roleInfo.title) && Intrinsics.areEqual(this.description, roleInfo.description) && this.minRank == roleInfo.minRank && this.slots == roleInfo.slots && this.maxSlots == roleInfo.maxSlots && this.imageId == roleInfo.imageId;
                }
                return false;
            }

            public int hashCode() {
                return (((((((((((Boolean.hashCode(this.isPressed) * 31) + this.title.hashCode()) * 31) + this.description.hashCode()) * 31) + Integer.hashCode(this.minRank)) * 31) + Integer.hashCode(this.slots)) * 31) + Integer.hashCode(this.maxSlots)) * 31) + Integer.hashCode(this.imageId);
            }

            public String toString() {
                boolean z = this.isPressed;
                String str = this.title;
                String str2 = this.description;
                int i = this.minRank;
                int i2 = this.slots;
                int i3 = this.maxSlots;
                return "RoleInfo(isPressed=" + z + ", title=" + str + ", description=" + str2 + ", minRank=" + i + ", slots=" + i2 + ", maxSlots=" + i3 + ", imageId=" + this.imageId + ")";
            }

            public RoleInfo(boolean z, String title, String description, int i, int i2, int i3, int i4) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(description, "description");
                this.isPressed = z;
                this.title = title;
                this.description = description;
                this.minRank = i;
                this.slots = i2;
                this.maxSlots = i3;
                this.imageId = i4;
            }

            public RoleInfo(boolean z, String str, String str2, int i, int i2, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
                this((i5 & 1) != 0 ? false : z, str, str2, i, i2, i3, i4);
            }

            public final boolean isPressed() {
                return this.isPressed;
            }

            public final void setPressed(boolean z) {
                this.isPressed = z;
            }

            public final String getTitle() {
                return this.title;
            }

            public final String getDescription() {
                return this.description;
            }

            public final int getMinRank() {
                return this.minRank;
            }

            public final int getSlots() {
                return this.slots;
            }

            public final int getMaxSlots() {
                return this.maxSlots;
            }

            public final int getImageId() {
                return this.imageId;
            }
        }

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lru/mrlargha/arizonaui/situation/SituationScreen$Companion$ChosenRoleInfo;", "", "subTitle", "", "description", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getSubTitle", "()Ljava/lang/String;", "getDescription", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ArizonaUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final class ChosenRoleInfo {
            private final String description;
            private final String subTitle;

            public static ChosenRoleInfo copy$default(ChosenRoleInfo chosenRoleInfo, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = chosenRoleInfo.subTitle;
                }
                if ((i & 2) != 0) {
                    str2 = chosenRoleInfo.description;
                }
                return chosenRoleInfo.copy(str, str2);
            }

            public final String component1() {
                return this.subTitle;
            }

            public final String component2() {
                return this.description;
            }

            public final ChosenRoleInfo copy(String subTitle, String description) {
                Intrinsics.checkNotNullParameter(subTitle, "subTitle");
                Intrinsics.checkNotNullParameter(description, "description");
                return new ChosenRoleInfo(subTitle, description);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof ChosenRoleInfo) {
                    ChosenRoleInfo chosenRoleInfo = (ChosenRoleInfo) obj;
                    return Intrinsics.areEqual(this.subTitle, chosenRoleInfo.subTitle) && Intrinsics.areEqual(this.description, chosenRoleInfo.description);
                }
                return false;
            }

            public int hashCode() {
                return (this.subTitle.hashCode() * 31) + this.description.hashCode();
            }

            public String toString() {
                String str = this.subTitle;
                return "ChosenRoleInfo(subTitle=" + str + ", description=" + this.description + ")";
            }

            public ChosenRoleInfo(String subTitle, String description) {
                Intrinsics.checkNotNullParameter(subTitle, "subTitle");
                Intrinsics.checkNotNullParameter(description, "description");
                this.subTitle = subTitle;
                this.description = description;
            }

            public final String getDescription() {
                return this.description;
            }

            public final String getSubTitle() {
                return this.subTitle;
            }
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lru/mrlargha/arizonaui/situation/SituationScreen$Spawner;", "Lru/mrlargha/commonui/core/UIElementAbstractSpawner;", "<init>", "()V", "create", "Lru/mrlargha/commonui/core/SAMPUIElement;", "targetActivity", "Landroid/app/Activity;", "backendID", "", "correctIds", "", "Lru/mrlargha/commonui/core/UIElementID;", "getCorrectIds", "()Ljava/util/Set;", "ArizonaUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Spawner extends UIElementAbstractSpawner {
        private final Set<UIElementID> correctIds = SetsKt.setOf(UIElementID.ARIZONA_SITUATION);

        @Override
        public SAMPUIElement create(Activity targetActivity, int i) {
            Intrinsics.checkNotNullParameter(targetActivity, "targetActivity");
            return new SituationScreen(targetActivity, i);
        }

        @Override
        public Set<UIElementID> getCorrectIds() {
            return this.correctIds;
        }
    }

    private final void setTopMargin(View view, int i) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            layoutParams2.topMargin = i;
            view.setLayoutParams(layoutParams2);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    }
}

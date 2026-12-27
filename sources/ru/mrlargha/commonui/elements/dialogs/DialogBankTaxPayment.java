package ru.mrlargha.commonui.elements.dialogs;

import android.app.Activity;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.squareup.picasso.Picasso;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import ru.mrlargha.commonui.R;
import ru.mrlargha.commonui.core.SAMPUIElement;
import ru.mrlargha.commonui.databinding.DialogBankTaxPaymentBinding;
import ru.mrlargha.commonui.utils.PicassoLoadSafeKt;
import ru.mrlargha.commonui.utils.emoji.ChatEmoji;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\t\u0018\u0000 92\u00020\u0001:\u00019B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u001c\u001a\u00020\u001dH\u0002J\b\u0010\u001e\u001a\u00020\u001dH\u0002J\b\u0010\u001f\u001a\u00020\u001dH\u0002J\b\u0010 \u001a\u00020\u001dH\u0002J\b\u0010!\u001a\u00020\u001dH\u0002J\b\u0010\"\u001a\u00020\u001dH\u0002J\b\u0010#\u001a\u00020\u001dH\u0002J\b\u0010$\u001a\u00020\u001dH\u0002J \u0010%\u001a\u00020\u001d2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+H\u0002J\u0010\u0010,\u001a\u00020\u001d2\u0006\u0010-\u001a\u00020\u0005H\u0002J\u0010\u0010.\u001a\u00020\u001d2\u0006\u0010/\u001a\u00020\u0005H\u0002J\b\u00100\u001a\u000201H\u0002J\b\u00102\u001a\u00020\u0007H\u0002J\u0010\u00103\u001a\u00020\u001d2\u0006\u00104\u001a\u00020\u0005H\u0002J\u000e\u00105\u001a\b\u0012\u0004\u0012\u00020\u00070\u0015H\u0002J\u0018\u00106\u001a\u0002012\u0006\u00107\u001a\u0002012\u0006\u00108\u001a\u000201H\u0002R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0019j\b\u0012\u0004\u0012\u00020\u0005`\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lru/mrlargha/commonui/elements/dialogs/DialogBankTaxPayment;", "Lru/mrlargha/commonui/elements/dialogs/AbstractDialog;", "targetActivity", "Landroid/app/Activity;", "backendID", "", "caption", "", "infoData", "leftButtonText", "hintInput", "sampDialogId", "<init>", "(Landroid/app/Activity;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "dialogLayout", "Landroid/view/View;", "binding", "Lru/mrlargha/commonui/databinding/DialogBankTaxPaymentBinding;", "payload", "Lru/mrlargha/commonui/elements/dialogs/DialogBankTaxPaymentModel;", "methodTabs", "", "adapter", "Lru/mrlargha/commonui/elements/dialogs/DialogBankTaxPaymentAdapter;", "selectedTaxIds", "Ljava/util/LinkedHashSet;", "Lkotlin/collections/LinkedHashSet;", "selectedMethodIndex", "setupUi", "", "setupPreview", "setupList", "setupMethodTabs", "setupButtons", "setupAdditionalInfo", "render", "renderMethodTabs", "updateMethodTab", "card", "Lru/mrlargha/commonui/utils/ui/CustomCardView;", "text", "Landroid/widget/TextView;", "isSelected", "", "selectMethodTab", FirebaseAnalytics.Param.INDEX, "toggleTax", TtmlNode.ATTR_ID, "selectedTotal", "", "selectedIdsPayload", "dismiss", "responseButtonId", "defaultMethodTabs", "safeSum", TtmlNode.LEFT, TtmlNode.RIGHT, "Companion", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class DialogBankTaxPayment extends AbstractDialog {
    private static final Companion Companion = new Companion(null);
    private static final int MAX_METHOD_TABS = 2;
    private static final String SELECTED_TAB_BG = "#FFFFFF";
    private static final String SELECTED_TAB_TEXT = "#2E3646";
    private static final String UNSELECTED_TAB_BG = "#00FFFFFF";
    private static final String UNSELECTED_TAB_TEXT = "#FFFFFF";
    private final DialogBankTaxPaymentAdapter adapter;
    private final DialogBankTaxPaymentBinding binding;
    private final View dialogLayout;
    private final List<String> methodTabs;
    private final DialogBankTaxPaymentModel payload;
    private int selectedMethodIndex;
    private final LinkedHashSet<Integer> selectedTaxIds;

    static final void _init_$lambda$0(View view) {
    }

    private final long safeSum(long j, long j2) {
        if (Long.MAX_VALUE - j < j2) {
            return Long.MAX_VALUE;
        }
        return j + j2;
    }

    public DialogBankTaxPayment(Activity targetActivity, int i, String caption, String infoData, String leftButtonText, String hintInput, int i2) {
        super(targetActivity, i, i2);
        Intrinsics.checkNotNullParameter(targetActivity, "targetActivity");
        Intrinsics.checkNotNullParameter(caption, "caption");
        Intrinsics.checkNotNullParameter(infoData, "infoData");
        Intrinsics.checkNotNullParameter(leftButtonText, "leftButtonText");
        Intrinsics.checkNotNullParameter(hintInput, "hintInput");
        View inflate = LayoutInflater.from(targetActivity).inflate(R.layout.dialog_bank_tax_payment, (ViewGroup) null, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.dialogLayout = inflate;
        DialogBankTaxPaymentBinding bind = DialogBankTaxPaymentBinding.bind(inflate);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.binding = bind;
        DialogBankTaxPaymentModel parseDialogBankTaxPaymentModel = DialogBankTaxPaymentKt.parseDialogBankTaxPaymentModel(caption, infoData, leftButtonText, hintInput);
        this.payload = parseDialogBankTaxPaymentModel;
        List<String> titles = DialogListItemTabsKt.parseDialogListItemTabs(parseDialogBankTaxPaymentModel.getBody(), 2).getTitles();
        this.methodTabs = CollectionsKt.take(titles.isEmpty() ? defaultMethodTabs() : titles, 2);
        this.adapter = new DialogBankTaxPaymentAdapter(new DialogBankTaxPayment$adapter$1(this));
        this.selectedTaxIds = new LinkedHashSet<>();
        SAMPUIElement.addViewToConstraintLayout$default(this, inflate, -1, -1, false, 8, null);
        setPosition(SAMPUIElement.PositionType.CENTER, 0, 0);
        setupUi();
        setVisibility(true);
        bind.getRoot().setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                DialogBankTaxPayment._init_$lambda$0(view);
            }
        });
    }

    private final void setupUi() {
        DialogBankTaxPaymentBinding dialogBankTaxPaymentBinding = this.binding;
        TextView textView = dialogBankTaxPaymentBinding.bankBusinessPaymentModalTitle;
        ChatEmoji chatEmoji = ChatEmoji.INSTANCE;
        String header = this.payload.getHeader();
        if (StringsKt.isBlank(header)) {
            header = getTargetActivity().getString(R.string.dialog_bank_tax_payment_title);
            Intrinsics.checkNotNullExpressionValue(header, "getString(...)");
        }
        textView.setText(ChatEmoji.toSpannable$default(chatEmoji, header, 0.0f, null, 3, null));
        dialogBankTaxPaymentBinding.bankBusinessPaymentClose.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                DialogBankTaxPayment.this.dismiss(0);
            }
        });
        setupPreview();
        setupList();
        setupMethodTabs();
        setupButtons();
        setupAdditionalInfo();
        render();
    }

    private final void setupPreview() {
        DialogBankTaxPaymentBinding dialogBankTaxPaymentBinding = this.binding;
        dialogBankTaxPaymentBinding.bankBusinessPaymentPreviewTitle.setText(getTargetActivity().getString(DialogBankTaxPaymentKt.resolveDialogBankTaxPaymentTitleRes(this.payload.getAddType())));
        Picasso picasso = Picasso.get();
        Intrinsics.checkNotNullExpressionValue(picasso, "get(...)");
        PicassoLoadSafeKt.loadSafe(picasso, DialogBankTaxPaymentKt.resolveTaxPaymentImageUrl(this.payload.getAddType())).into(dialogBankTaxPaymentBinding.bankBusinessPaymentPreviewImage);
    }

    private final void setupList() {
        DialogBankTaxPaymentBinding dialogBankTaxPaymentBinding = this.binding;
        dialogBankTaxPaymentBinding.bankBusinessPaymentList.setLayoutManager(new LinearLayoutManager(getTargetActivity()));
        dialogBankTaxPaymentBinding.bankBusinessPaymentList.setAdapter(this.adapter);
        dialogBankTaxPaymentBinding.bankBusinessPaymentList.setItemAnimator(null);
        dialogBankTaxPaymentBinding.bankBusinessPaymentList.setNestedScrollingEnabled(true);
        dialogBankTaxPaymentBinding.bankBusinessPaymentList.setScrollbarFadingEnabled(false);
    }

    private final void setupMethodTabs() {
        DialogBankTaxPaymentBinding dialogBankTaxPaymentBinding = this.binding;
        dialogBankTaxPaymentBinding.bankBusinessPaymentCash.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                DialogBankTaxPayment.this.selectMethodTab(0);
            }
        });
        dialogBankTaxPaymentBinding.bankBusinessPaymentBankAccount.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                DialogBankTaxPayment.this.selectMethodTab(1);
            }
        });
    }

    private final void setupButtons() {
        DialogBankTaxPaymentBinding dialogBankTaxPaymentBinding = this.binding;
        TextView textView = dialogBankTaxPaymentBinding.bankBusinessPaymentPayText;
        ChatEmoji chatEmoji = ChatEmoji.INSTANCE;
        String primaryButton = this.payload.getPrimaryButton();
        if (StringsKt.isBlank(primaryButton)) {
            primaryButton = getTargetActivity().getString(R.string.dialog_bank_tax_payment_pay);
            Intrinsics.checkNotNullExpressionValue(primaryButton, "getString(...)");
        }
        textView.setText(ChatEmoji.toSpannable$default(chatEmoji, primaryButton, 0.0f, null, 3, null));
        dialogBankTaxPaymentBinding.bankBusinessPaymentPay.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                DialogBankTaxPayment.setupButtons$lambda$0$1(DialogBankTaxPayment.this, view);
            }
        });
    }

    public static final void setupButtons$lambda$0$1(DialogBankTaxPayment dialogBankTaxPayment, View view) {
        if (dialogBankTaxPayment.selectedTaxIds.isEmpty()) {
            return;
        }
        dialogBankTaxPayment.dismiss(1);
    }

    private final void setupAdditionalInfo() {
        String normalizeTaxPaymentMoneyTokens;
        DialogBankTaxPaymentBinding dialogBankTaxPaymentBinding = this.binding;
        LinearLayout bankBusinessPaymentInfoContainer = dialogBankTaxPaymentBinding.bankBusinessPaymentInfoContainer;
        Intrinsics.checkNotNullExpressionValue(bankBusinessPaymentInfoContainer, "bankBusinessPaymentInfoContainer");
        bankBusinessPaymentInfoContainer.setVisibility(!StringsKt.isBlank(this.payload.getAdditionalInfo()) ? 0 : 8);
        TextView textView = dialogBankTaxPaymentBinding.bankBusinessPaymentInfo;
        ChatEmoji chatEmoji = ChatEmoji.INSTANCE;
        normalizeTaxPaymentMoneyTokens = DialogBankTaxPaymentKt.normalizeTaxPaymentMoneyTokens(this.payload.getAdditionalInfo());
        textView.setText(ChatEmoji.toSpannable$default(chatEmoji, normalizeTaxPaymentMoneyTokens, 0.8f, null, 2, null));
    }

    private final void render() {
        CharSequence dialogBankTaxPaymentMoneyText;
        DialogBankTaxPaymentBinding dialogBankTaxPaymentBinding = this.binding;
        this.adapter.submitList(this.payload.getTaxList(), this.selectedTaxIds);
        TextView bankBusinessPaymentEmpty = dialogBankTaxPaymentBinding.bankBusinessPaymentEmpty;
        Intrinsics.checkNotNullExpressionValue(bankBusinessPaymentEmpty, "bankBusinessPaymentEmpty");
        bankBusinessPaymentEmpty.setVisibility(this.payload.getTaxList().isEmpty() ? 0 : 8);
        RecyclerView bankBusinessPaymentList = dialogBankTaxPaymentBinding.bankBusinessPaymentList;
        Intrinsics.checkNotNullExpressionValue(bankBusinessPaymentList, "bankBusinessPaymentList");
        bankBusinessPaymentList.setVisibility(this.payload.getTaxList().isEmpty() ? 8 : 0);
        CustomCardView bankBusinessPaymentPay = dialogBankTaxPaymentBinding.bankBusinessPaymentPay;
        Intrinsics.checkNotNullExpressionValue(bankBusinessPaymentPay, "bankBusinessPaymentPay");
        CustomCardView.changeValidate$default(bankBusinessPaymentPay, !this.selectedTaxIds.isEmpty(), 0.0f, 2, null);
        dialogBankTaxPaymentMoneyText = DialogBankTaxPaymentKt.toDialogBankTaxPaymentMoneyText(selectedTotal());
        dialogBankTaxPaymentBinding.bankBusinessPaymentPreviewAmount.setText(dialogBankTaxPaymentMoneyText);
        dialogBankTaxPaymentBinding.bankBusinessPaymentTotalAmount.setText(dialogBankTaxPaymentMoneyText);
        renderMethodTabs();
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void renderMethodTabs() {
        /*
            r14 = this;
            ru.mrlargha.commonui.databinding.DialogBankTaxPaymentBinding r0 = r14.binding
            android.widget.TextView r1 = r0.bankBusinessPaymentCashText
            java.util.List<java.lang.String> r2 = r14.methodTabs
            r3 = 0
            java.lang.Object r2 = kotlin.collections.CollectionsKt.getOrNull(r2, r3)
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r4 = "getString(...)"
            r5 = 0
            if (r2 == 0) goto L39
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            boolean r6 = kotlin.text.StringsKt.isBlank(r2)
            if (r6 == 0) goto L27
            android.app.Activity r2 = r14.getTargetActivity()
            int r6 = ru.mrlargha.commonui.R.string.dialog_bank_tax_payment_tab_cash
            java.lang.String r2 = r2.getString(r6)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r4)
        L27:
            java.lang.String r2 = (java.lang.String) r2
            if (r2 == 0) goto L39
            ru.mrlargha.commonui.utils.emoji.ChatEmoji r6 = ru.mrlargha.commonui.utils.emoji.ChatEmoji.INSTANCE
            r7 = r2
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7
            r10 = 3
            r11 = 0
            r8 = 0
            r9 = 0
            android.text.SpannableString r2 = ru.mrlargha.commonui.utils.emoji.ChatEmoji.toSpannable$default(r6, r7, r8, r9, r10, r11)
            goto L3a
        L39:
            r2 = r5
        L3a:
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            r1.setText(r2)
            ru.mrlargha.commonui.utils.ui.CustomCardView r1 = r0.bankBusinessPaymentBankAccount
            java.lang.String r2 = "bankBusinessPaymentBankAccount"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            android.view.View r1 = (android.view.View) r1
            java.util.List<java.lang.String> r6 = r14.methodTabs
            int r6 = r6.size()
            r7 = 1
            if (r6 <= r7) goto L53
            r6 = r7
            goto L54
        L53:
            r6 = r3
        L54:
            if (r6 == 0) goto L58
            r6 = r3
            goto L5a
        L58:
            r6 = 8
        L5a:
            r1.setVisibility(r6)
            android.widget.TextView r1 = r0.bankBusinessPaymentBankAccountText
            java.util.List<java.lang.String> r6 = r14.methodTabs
            java.lang.Object r6 = kotlin.collections.CollectionsKt.getOrNull(r6, r7)
            java.lang.String r6 = (java.lang.String) r6
            if (r6 == 0) goto L8f
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6
            boolean r8 = kotlin.text.StringsKt.isBlank(r6)
            if (r8 == 0) goto L7e
            android.app.Activity r6 = r14.getTargetActivity()
            int r8 = ru.mrlargha.commonui.R.string.dialog_bank_tax_payment_tab_bank_account
            java.lang.String r6 = r6.getString(r8)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r4)
        L7e:
            java.lang.String r6 = (java.lang.String) r6
            if (r6 == 0) goto L8f
            ru.mrlargha.commonui.utils.emoji.ChatEmoji r8 = ru.mrlargha.commonui.utils.emoji.ChatEmoji.INSTANCE
            r9 = r6
            java.lang.CharSequence r9 = (java.lang.CharSequence) r9
            r12 = 3
            r13 = 0
            r10 = 0
            r11 = 0
            android.text.SpannableString r5 = ru.mrlargha.commonui.utils.emoji.ChatEmoji.toSpannable$default(r8, r9, r10, r11, r12, r13)
        L8f:
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            r1.setText(r5)
            ru.mrlargha.commonui.utils.ui.CustomCardView r1 = r0.bankBusinessPaymentCash
            java.lang.String r4 = "bankBusinessPaymentCash"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r4)
            android.widget.TextView r4 = r0.bankBusinessPaymentCashText
            java.lang.String r5 = "bankBusinessPaymentCashText"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r5)
            int r5 = r14.selectedMethodIndex
            if (r5 != 0) goto La8
            r5 = r7
            goto La9
        La8:
            r5 = r3
        La9:
            r14.updateMethodTab(r1, r4, r5)
            ru.mrlargha.commonui.utils.ui.CustomCardView r1 = r0.bankBusinessPaymentBankAccount
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            android.widget.TextView r0 = r0.bankBusinessPaymentBankAccountText
            java.lang.String r2 = "bankBusinessPaymentBankAccountText"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            int r2 = r14.selectedMethodIndex
            if (r2 != r7) goto Lbd
            r3 = r7
        Lbd:
            r14.updateMethodTab(r1, r0, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.commonui.elements.dialogs.DialogBankTaxPayment.renderMethodTabs():void");
    }

    private final void updateMethodTab(CustomCardView customCardView, TextView textView, boolean z) {
        String str = "#FFFFFF";
        customCardView.setBackground(Color.parseColor(z ? "#FFFFFF" : UNSELECTED_TAB_BG));
        if (z) {
            str = SELECTED_TAB_TEXT;
        }
        textView.setTextColor(Color.parseColor(str));
    }

    public final void selectMethodTab(int i) {
        if (i < 0 || i >= this.methodTabs.size()) {
            return;
        }
        this.selectedMethodIndex = i;
        renderMethodTabs();
    }

    public final void toggleTax(int i) {
        if (!this.selectedTaxIds.add(Integer.valueOf(i))) {
            this.selectedTaxIds.remove(Integer.valueOf(i));
        }
        render();
    }

    private final long selectedTotal() {
        ArrayList<DialogBankTaxPaymentInfo> arrayList = new ArrayList();
        for (Object obj : this.payload.getTaxList()) {
            if (this.selectedTaxIds.contains(Integer.valueOf(((DialogBankTaxPaymentInfo) obj).getId()))) {
                arrayList.add(obj);
            }
        }
        long j = 0;
        for (DialogBankTaxPaymentInfo dialogBankTaxPaymentInfo : arrayList) {
            j = safeSum(j, RangesKt.coerceAtLeast(dialogBankTaxPaymentInfo.getTax(), 0L));
        }
        return j;
    }

    private final String selectedIdsPayload() {
        return DialogBankTaxPaymentKt.buildDialogBankTaxPaymentSelectedIdsPayload(this.payload.getTaxList(), this.selectedTaxIds);
    }

    public final void dismiss(int i) {
        getNotifier().onDialogResponseWrapper(getSampDialogId(), i, i == 1 ? this.selectedMethodIndex : -1, i == 1 ? StringsKt.encodeToByteArray(selectedIdsPayload()) : new byte[0]);
        getNotifier().destroyDialog();
    }

    private final List<String> defaultMethodTabs() {
        return CollectionsKt.listOf((Object[]) new String[]{getTargetActivity().getString(R.string.dialog_bank_tax_payment_tab_cash), getTargetActivity().getString(R.string.dialog_bank_tax_payment_tab_bank_account)});
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lru/mrlargha/commonui/elements/dialogs/DialogBankTaxPayment$Companion;", "", "<init>", "()V", "MAX_METHOD_TABS", "", "SELECTED_TAB_BG", "", "UNSELECTED_TAB_BG", "SELECTED_TAB_TEXT", "UNSELECTED_TAB_TEXT", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

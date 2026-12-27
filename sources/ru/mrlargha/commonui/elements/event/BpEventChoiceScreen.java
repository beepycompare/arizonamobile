package ru.mrlargha.commonui.elements.event;

import android.app.Activity;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.gson.JsonParseException;
import com.miami.game.core.connection.resolver.FirebaseConfigHelper;
import com.squareup.picasso.Picasso;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import ru.mrlargha.commonui.R;
import ru.mrlargha.commonui.core.SAMPUIElement;
import ru.mrlargha.commonui.core.UIElementAbstractSpawner;
import ru.mrlargha.commonui.core.UIElementID;
import ru.mrlargha.commonui.databinding.BpEasterChoiceBinding;
import ru.mrlargha.commonui.elements.authorization.presentation.InterfaceController;
import ru.mrlargha.commonui.utils.MapperKt;
import ru.mrlargha.commonui.utils.PicassoLoadSafeKt;
import ru.mrlargha.commonui.utils.UtilsKt;
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 .2\u00020\u00012\u00020\u0002:\u0002./B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u000fH\u0016J\u0018\u0010\u001f\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0006H\u0016J\u000e\u0010#\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020!J\b\u0010$\u001a\u00020\u001dH\u0002J\b\u0010%\u001a\u00020\u001dH\u0002J\u0010\u0010&\u001a\u00020\u001d2\u0006\u0010'\u001a\u00020\u000fH\u0002J\u0010\u0010(\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020)H\u0002J\u0018\u0010*\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020!2\u0006\u0010,\u001a\u00020!H\u0002J\b\u0010-\u001a\u00020\u001dH\u0002R\u0016\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0019¨\u00060"}, d2 = {"Lru/mrlargha/commonui/elements/event/BpEventChoiceScreen;", "Lru/mrlargha/commonui/core/SAMPUIElement;", "Lru/mrlargha/commonui/elements/authorization/presentation/InterfaceController;", "targetActivity", "Landroid/app/Activity;", "backendID", "", "<init>", "(Landroid/app/Activity;I)V", "screen", "Landroid/view/View;", "kotlin.jvm.PlatformType", "binding", "Lru/mrlargha/commonui/databinding/BpEasterChoiceBinding;", "mainOnLeft", "", "eventCard", "Landroid/widget/ImageView;", "getEventCard", "()Landroid/widget/ImageView;", "mainCard", "getMainCard", "eventCaption", "Landroid/widget/TextView;", "getEventCaption", "()Landroid/widget/TextView;", "mainCaption", "getMainCaption", "setVisible", "", "visible", "onBackendMessageHandled", "data", "", "subId", "isBpAvailable", "setDefaultImages", "setupCaptions", "setMainAvailable", "available", "setImages", "Lru/mrlargha/commonui/elements/event/ChoiceData;", "loadRemoteImages", "eventImage", "mainImage", "setupNavigation", "Companion", "Spawner", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class BpEventChoiceScreen extends SAMPUIElement implements InterfaceController {
    private static final Companion Companion = new Companion(null);
    @Deprecated
    public static final float DISABLED_ALPHA = 0.5f;
    @Deprecated
    public static final String MAIN_DISABLED_IMAGE = "main_disabled.webp";
    private final BpEasterChoiceBinding binding;
    private final boolean mainOnLeft;
    private final View screen;

    public BpEventChoiceScreen(Activity targetActivity, int i) {
        super(targetActivity, i);
        Intrinsics.checkNotNullParameter(targetActivity, "targetActivity");
        View screen = targetActivity.getLayoutInflater().inflate(R.layout.bp_easter_choice, (ViewGroup) null);
        this.screen = screen;
        BpEasterChoiceBinding bind = BpEasterChoiceBinding.bind(screen);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.binding = bind;
        this.mainOnLeft = UtilsKt.isArizonaType() && !UtilsKt.isBrazilType();
        Intrinsics.checkNotNullExpressionValue(screen, "screen");
        SAMPUIElement.addViewToConstraintLayout$default(this, screen, -1, -1, false, 8, null);
        setupNavigation();
        setDefaultImages();
        setupCaptions();
    }

    @Override
    public void onRemovedFromAuthorizationFlow() {
        super.onRemovedFromAuthorizationFlow();
    }

    private final ImageView getEventCard() {
        boolean z = this.mainOnLeft;
        BpEasterChoiceBinding bpEasterChoiceBinding = this.binding;
        ImageView imageView = z ? bpEasterChoiceBinding.item2 : bpEasterChoiceBinding.item1;
        Intrinsics.checkNotNull(imageView);
        return imageView;
    }

    private final ImageView getMainCard() {
        boolean z = this.mainOnLeft;
        BpEasterChoiceBinding bpEasterChoiceBinding = this.binding;
        ImageView imageView = z ? bpEasterChoiceBinding.item1 : bpEasterChoiceBinding.item2;
        Intrinsics.checkNotNull(imageView);
        return imageView;
    }

    private final TextView getEventCaption() {
        boolean z = this.mainOnLeft;
        BpEasterChoiceBinding bpEasterChoiceBinding = this.binding;
        TextView textView = z ? bpEasterChoiceBinding.bpChoiceCaption2 : bpEasterChoiceBinding.bpChoiceCaption1;
        Intrinsics.checkNotNull(textView);
        return textView;
    }

    private final TextView getMainCaption() {
        boolean z = this.mainOnLeft;
        BpEasterChoiceBinding bpEasterChoiceBinding = this.binding;
        TextView textView = z ? bpEasterChoiceBinding.bpChoiceCaption1 : bpEasterChoiceBinding.bpChoiceCaption2;
        Intrinsics.checkNotNull(textView);
        return textView;
    }

    @Override
    public void setVisible(boolean z) {
        this.binding.getRoot().setVisibility(z ? 0 : 8);
        this.binding.getRoot().setVisibility(z ? 0 : 8);
    }

    @Override
    public void onBackendMessageHandled(String data, int i) {
        Object m9975constructorimpl;
        Intrinsics.checkNotNullParameter(data, "data");
        if (i != 0) {
            if (i != 1) {
                return;
            }
            isBpAvailable(data);
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
            BpEventChoiceScreen bpEventChoiceScreen = this;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            m9975constructorimpl = Result.m9975constructorimpl(ResultKt.createFailure(th));
        }
        if (MapperKt.isJsonValid(data)) {
            m9975constructorimpl = Result.m9975constructorimpl((ChoiceData) MapperKt.getGson().fromJson(data, (Class<Object>) ChoiceData.class));
            if (Result.m9981isFailureimpl(m9975constructorimpl)) {
                m9975constructorimpl = null;
            }
            ChoiceData choiceData = (ChoiceData) m9975constructorimpl;
            if (!UtilsKt.isArizonaType() || !UtilsKt.isBrazilType()) {
                setDefaultImages();
            } else if (choiceData != null) {
                setImages(choiceData);
            }
            setMainAvailable(!Intrinsics.areEqual(choiceData != null ? choiceData.getMain() : null, MAIN_DISABLED_IMAGE));
            return;
        }
        throw new JsonParseException("Json is not valid");
    }

    public final void isBpAvailable(String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        StringsKt.contains$default((CharSequence) data, (CharSequence) "1", false, 2, (Object) null);
    }

    private final void setDefaultImages() {
        if (UtilsKt.isArizonaType() && !UtilsKt.isBrazilType()) {
            getEventCard().setImageResource(R.drawable.bp_event_choice_arizona_event);
            getMainCard().setImageResource(R.drawable.bp_event_choice_arizona_main);
        } else if (UtilsKt.isArizonaType()) {
            loadRemoteImages("event.webp", "main.webp");
        } else {
            this.binding.item1.setImageResource(R.drawable.bp_event_choice_item1);
            this.binding.item2.setImageResource(R.drawable.bp_event_choice_item2);
        }
    }

    private final void setupCaptions() {
        LinearLayout bpChoiceCaptions = this.binding.bpChoiceCaptions;
        Intrinsics.checkNotNullExpressionValue(bpChoiceCaptions, "bpChoiceCaptions");
        bpChoiceCaptions.setVisibility(UtilsKt.isArizonaType() && !UtilsKt.isBrazilType() ? 0 : 8);
        getEventCaption().setText(R.string.bp_event_choice_event_caption);
        getMainCaption().setText(R.string.bp_event_choice_main_caption);
    }

    private final void setMainAvailable(boolean z) {
        ColorMatrixColorFilter colorMatrixColorFilter;
        getMainCard().setAlpha(z ? 1.0f : 0.5f);
        getMainCaption().setAlpha(getMainCard().getAlpha());
        ImageView mainCard = getMainCard();
        if (z) {
            colorMatrixColorFilter = null;
        } else {
            ColorMatrix colorMatrix = new ColorMatrix();
            colorMatrix.setSaturation(0.0f);
            colorMatrixColorFilter = new ColorMatrixColorFilter(colorMatrix);
        }
        mainCard.setColorFilter(colorMatrixColorFilter);
        getMainCard().setEnabled(z);
    }

    private final void setImages(ChoiceData choiceData) {
        loadRemoteImages(choiceData.getEvent(), choiceData.getMain());
    }

    private final void loadRemoteImages(String str, String str2) {
        String str3 = FirebaseConfigHelper.getProjectResourceUrl$default(FirebaseConfigHelper.INSTANCE, false, 1, null) + "systems/battlepass/selector/";
        Picasso picasso = Picasso.get();
        Intrinsics.checkNotNullExpressionValue(picasso, "get(...)");
        PicassoLoadSafeKt.loadSafe(picasso, str3 + str).into(getEventCard());
        Picasso picasso2 = Picasso.get();
        Intrinsics.checkNotNullExpressionValue(picasso2, "get(...)");
        PicassoLoadSafeKt.loadSafe(picasso2, str3 + str2).into(getMainCard());
    }

    private final void setupNavigation() {
        this.binding.backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                BpEventChoiceScreen.setupNavigation$lambda$0$0(BpEventChoiceScreen.this, view);
            }
        });
        getEventCard().setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                BpEventChoiceScreen.setupNavigation$lambda$0$1(BpEventChoiceScreen.this, view);
            }
        });
        getMainCard().setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                BpEventChoiceScreen.setupNavigation$lambda$0$2(BpEventChoiceScreen.this, view);
            }
        });
    }

    public static final void setupNavigation$lambda$0$0(BpEventChoiceScreen bpEventChoiceScreen, View view) {
        SAMPUIElement.notifyClick$default(bpEventChoiceScreen, 0, 0, null, 4, null);
    }

    public static final void setupNavigation$lambda$0$1(BpEventChoiceScreen bpEventChoiceScreen, View view) {
        SAMPUIElement.notifyClick$default(bpEventChoiceScreen, 0, 1, null, 4, null);
    }

    public static final void setupNavigation$lambda$0$2(BpEventChoiceScreen bpEventChoiceScreen, View view) {
        SAMPUIElement.notifyClick$default(bpEventChoiceScreen, 1, 1, null, 4, null);
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lru/mrlargha/commonui/elements/event/BpEventChoiceScreen$Companion;", "", "<init>", "()V", "MAIN_DISABLED_IMAGE", "", "DISABLED_ALPHA", "", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lru/mrlargha/commonui/elements/event/BpEventChoiceScreen$Spawner;", "Lru/mrlargha/commonui/core/UIElementAbstractSpawner;", "<init>", "()V", "create", "Lru/mrlargha/commonui/core/SAMPUIElement;", "targetActivity", "Landroid/app/Activity;", "backendID", "", "correctIds", "", "Lru/mrlargha/commonui/core/UIElementID;", "getCorrectIds", "()Ljava/util/Set;", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Spawner extends UIElementAbstractSpawner {
        private final Set<UIElementID> correctIds = SetsKt.setOf(UIElementID.BP_EVENT_CHOICE);

        @Override
        public SAMPUIElement create(Activity targetActivity, int i) {
            Intrinsics.checkNotNullParameter(targetActivity, "targetActivity");
            return new BpEventChoiceScreen(targetActivity, i);
        }

        @Override
        public Set<UIElementID> getCorrectIds() {
            return this.correctIds;
        }
    }
}

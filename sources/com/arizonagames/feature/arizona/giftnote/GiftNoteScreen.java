package com.arizonagames.feature.arizona.giftnote;

import android.app.Activity;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.widget.TextViewCompat;
import com.arizonagames.feature.arizona.giftnote.GiftNoteContent;
import com.arizonagames.feature.arizona.giftnote.databinding.GiftNoteScreenBinding;
import com.google.gson.JsonParseException;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import ru.mrlargha.commonui.core.SAMPUIElement;
import ru.mrlargha.commonui.core.UIElementAbstractSpawner;
import ru.mrlargha.commonui.core.UIElementID;
import ru.mrlargha.commonui.core.cache.UIElementEvictionReason;
import ru.mrlargha.commonui.utils.MapperKt;
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 -2\u00020\u0001:\u0002,-B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0011H\u0016J\u0010\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u0018\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0005H\u0016J\u0012\u0010!\u001a\u00020\u00182\b\u0010\"\u001a\u0004\u0018\u00010#H\u0002J\b\u0010$\u001a\u00020\u0018H\u0002J9\u0010%\u001a\u00020\u00182*\u0010&\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00050(0'\"\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00050(H\u0002¢\u0006\u0002\u0010)J\b\u0010*\u001a\u00020\u0018H\u0002J\b\u0010+\u001a\u00020\u0018H\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\u0012\u001a\u001e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013j\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0015`\u0016X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/arizonagames/feature/arizona/giftnote/GiftNoteScreen;", "Lru/mrlargha/commonui/core/SAMPUIElement;", "targetActivity", "Landroid/app/Activity;", "backendID", "", "<init>", "(Landroid/app/Activity;I)V", "binding", "Lcom/arizonagames/feature/arizona/giftnote/databinding/GiftNoteScreenBinding;", "context", "Landroid/content/Context;", "kotlin.jvm.PlatformType", "handler", "Landroid/os/Handler;", "fontsLeft", "textShown", "", "lateFonts", "Ljava/util/HashMap;", "Landroid/widget/TextView;", "Landroid/graphics/Typeface;", "Lkotlin/collections/HashMap;", "setVisibility", "", "visible", "onRemovedFromStore", "reason", "Lru/mrlargha/commonui/core/cache/UIElementEvictionReason;", "onBackendMessageHandled", "data", "", "subId", "show", "dto", "Lcom/arizonagames/feature/arizona/giftnote/GiftNoteDto;", "sendClose", "loadHandwriting", "fonts", "", "Lkotlin/Pair;", "([Lkotlin/Pair;)V", "onFontReady", "showText", "Spawner", "Companion", "gift-note"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class GiftNoteScreen extends SAMPUIElement {
    private static final Companion Companion = new Companion(null);
    @Deprecated
    public static final long FONT_TIMEOUT_MS = 700;
    @Deprecated
    public static final long TEXT_FADE_MS = 120;
    private final GiftNoteScreenBinding binding;
    private final Context context;
    private int fontsLeft;
    private final Handler handler;
    private final HashMap<TextView, Typeface> lateFonts;
    private boolean textShown;

    public GiftNoteScreen(Activity targetActivity, int i) {
        super(targetActivity, i);
        Intrinsics.checkNotNullParameter(targetActivity, "targetActivity");
        GiftNoteScreenBinding inflate = GiftNoteScreenBinding.inflate(targetActivity.getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        Context context = inflate.getRoot().getContext();
        this.context = context;
        this.handler = new Handler(Looper.getMainLooper());
        this.lateFonts = new HashMap<>();
        FrameLayout root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        SAMPUIElement.addViewToConstraintLayout$default(this, root, -1, -1, false, 8, null);
        inflate.giftNoteClose.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                GiftNoteScreen.this.sendClose();
            }
        });
        TextViewCompat.setAutoSizeTextTypeUniformWithConfiguration(inflate.giftNoteText, context.getResources().getDimensionPixelSize(ru.mrlargha.commonui.R.dimen._6sdp), context.getResources().getDimensionPixelSize(ru.mrlargha.commonui.R.dimen._12sdp), 1, 0);
        loadHandwriting(TuplesKt.to(inflate.giftNoteText, Integer.valueOf(R.font.gift_note_letter)), TuplesKt.to(inflate.giftNoteSignature, Integer.valueOf(R.font.gift_note_signature)));
        show((GiftNoteDto) null);
    }

    @Override
    public void setVisibility(boolean z) {
        if (z) {
            for (Map.Entry<TextView, Typeface> entry : this.lateFonts.entrySet()) {
                entry.getKey().setTypeface(entry.getValue());
            }
            this.lateFonts.clear();
        }
        super.setVisibility(z);
    }

    @Override
    public void onRemovedFromStore(UIElementEvictionReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.handler.removeCallbacksAndMessages(null);
        super.onRemovedFromStore(reason);
    }

    private final void show(GiftNoteDto giftNoteDto) {
        GiftNoteContent.Companion companion = GiftNoteContent.Companion;
        String string = this.context.getString(R.string.gift_note_text);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = this.context.getString(R.string.gift_note_signature);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        GiftNoteContent resolve = companion.resolve(giftNoteDto, string, string2);
        this.binding.giftNoteText.setText(resolve.getText());
        TextView textView = this.binding.giftNoteSignature;
        String signature = resolve.getSignature();
        if (signature == null) {
            signature = "";
        }
        textView.setText(signature);
        TextView giftNoteSignature = this.binding.giftNoteSignature;
        Intrinsics.checkNotNullExpressionValue(giftNoteSignature, "giftNoteSignature");
        giftNoteSignature.setVisibility(resolve.getSignature() != null ? 0 : 8);
    }

    public final void sendClose() {
        String json = MapperKt.getGson().toJson(new GiftNoteCloseDto(null, 1, null));
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        notifyClick(0, 0, json);
    }

    private final void loadHandwriting(Pair<? extends TextView, Integer>... pairArr) {
        Object mNconstructorimpl;
        this.binding.giftNoteContent.setAlpha(0.0f);
        this.fontsLeft = pairArr.length;
        this.handler.postDelayed(new Runnable() {
            @Override
            public final void run() {
                GiftNoteScreen.loadHandwriting$showText(GiftNoteScreen.this);
            }
        }, 700L);
        for (Pair<? extends TextView, Integer> pair : pairArr) {
            final TextView component1 = pair.component1();
            int intValue = pair.component2().intValue();
            component1.setTypeface(Typeface.create(Typeface.SERIF, 2));
            try {
                Result.Companion companion = Result.Companion;
                GiftNoteScreen giftNoteScreen = this;
                ResourcesCompat.getFont(this.context, intValue, new ResourcesCompat.FontCallback() {
                    @Override
                    public void onFontRetrieved(Typeface typeface) {
                        boolean z;
                        HashMap hashMap;
                        Intrinsics.checkNotNullParameter(typeface, "typeface");
                        z = GiftNoteScreen.this.textShown;
                        if (z) {
                            hashMap = GiftNoteScreen.this.lateFonts;
                            hashMap.put(component1, typeface);
                        } else {
                            component1.setTypeface(typeface);
                        }
                        GiftNoteScreen.this.onFontReady();
                    }

                    @Override
                    public void onFontRetrievalFailed(int i) {
                        GiftNoteScreen.this.onFontReady();
                    }
                }, this.handler);
                mNconstructorimpl = Result.mNconstructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                mNconstructorimpl = Result.mNconstructorimpl(ResultKt.createFailure(th));
            }
            if (Result.mNexceptionOrNullimpl(mNconstructorimpl) != null) {
                onFontReady();
            }
        }
    }

    public static final void loadHandwriting$showText(GiftNoteScreen giftNoteScreen) {
        Intrinsics.checkNotNullParameter(giftNoteScreen, "<this>");
        giftNoteScreen.showText();
    }

    public final void onFontReady() {
        int i = this.fontsLeft - 1;
        this.fontsLeft = i;
        if (i <= 0) {
            showText();
        }
    }

    private final void showText() {
        if (this.textShown) {
            return;
        }
        this.textShown = true;
        this.binding.giftNoteContent.animate().alpha(1.0f).setDuration(120L).start();
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/arizonagames/feature/arizona/giftnote/GiftNoteScreen$Spawner;", "Lru/mrlargha/commonui/core/UIElementAbstractSpawner;", "<init>", "()V", "create", "Lru/mrlargha/commonui/core/SAMPUIElement;", "targetActivity", "Landroid/app/Activity;", "backendID", "", "correctIds", "", "Lru/mrlargha/commonui/core/UIElementID;", "getCorrectIds", "()Ljava/util/Set;", "gift-note"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Spawner extends UIElementAbstractSpawner {
        private final Set<UIElementID> correctIds = SetsKt.setOf(UIElementID.ARIZONA_GIFT_NOTE);

        @Override
        public SAMPUIElement create(Activity targetActivity, int i) {
            Intrinsics.checkNotNullParameter(targetActivity, "targetActivity");
            return new GiftNoteScreen(targetActivity, i);
        }

        @Override
        public Set<UIElementID> getCorrectIds() {
            return this.correctIds;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/arizonagames/feature/arizona/giftnote/GiftNoteScreen$Companion;", "", "<init>", "()V", "FONT_TIMEOUT_MS", "", "TEXT_FADE_MS", "gift-note"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Override
    public void onBackendMessageHandled(String data, int i) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (i == 0) {
            Object obj = null;
            if (MapperKt.isJsonValid(data) && !Intrinsics.areEqual(data, AbstractJsonLexerKt.NULL) && !Intrinsics.areEqual(data, "{}") && data.length() != 0) {
                try {
                    obj = MapperKt.getGson().fromJson(data, (Class<Object>) GiftNoteDto.class);
                } catch (JsonParseException unused) {
                }
            }
            show((GiftNoteDto) obj);
        }
    }
}

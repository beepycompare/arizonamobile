package ru.mrlargha.commonui.elements.hud.presentation;

import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.actions.SearchIntents;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.RequestCreator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import ru.mrlargha.commonui.databinding.HudPageBinding;
import ru.mrlargha.commonui.elements.hud.presentation.api.obj.Query;
import ru.mrlargha.commonui.utils.PicassoLoadSafeKt;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "ru.mrlargha.commonui.elements.hud.presentation.Hud$installHud$2", f = "Hud.kt", i = {4, 4}, l = {651, 652, 653, 654, 662}, m = "invokeSuspend", n = {"resp", SearchIntents.EXTRA_QUERY}, nl = {652, 653, 654, 655, 674}, s = {"L$0", "L$1"}, v = 2)
final class Hud$installHud$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final int $serverId;
    final int $serverType;
    final String $sessionName;
    Object L$0;
    Object L$1;
    int label;
    final Hud this$0;

    Hud$installHud$2(int i, Hud hud, int i2, String str, Continuation<? super Hud$installHud$2> continuation) {
        super(2, continuation);
        this.$serverType = i;
        this.this$0 = hud;
        this.$serverId = i2;
        this.$sessionName = str;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new Hud$installHud$2(this.$serverType, this.this$0, this.$serverId, this.$sessionName, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((Hud$installHud$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.commonui.elements.hud.presentation.Hud$installHud$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
    @DebugMetadata(c = "ru.mrlargha.commonui.elements.hud.presentation.Hud$installHud$2$1", f = "Hud.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final Query $query;
        final String $sessionName;
        int label;
        final Hud this$0;

        AnonymousClass1(Query query, String str, Hud hud, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$query = query;
            this.$sessionName = str;
            this.this$0 = hud;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$query, this.$sessionName, this.this$0, continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            String name;
            HudPageBinding hudPageBinding;
            HudPageBinding hudPageBinding2;
            HudPageBinding hudPageBinding3;
            HudPageBinding hudPageBinding4;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String icon = this.$query.getIcon();
            if (icon != null) {
                if (StringsKt.isBlank(icon)) {
                    icon = null;
                }
                if (icon != null) {
                    Hud hud = this.this$0;
                    hudPageBinding3 = hud.binding;
                    AppCompatImageView hudServerShieldLogo = hudPageBinding3.hudServerShieldLogo;
                    Intrinsics.checkNotNullExpressionValue(hudServerShieldLogo, "hudServerShieldLogo");
                    hudServerShieldLogo.setVisibility(0);
                    Picasso picasso = Picasso.get();
                    Intrinsics.checkNotNullExpressionValue(picasso, "get(...)");
                    RequestCreator loadSafe = PicassoLoadSafeKt.loadSafe(picasso, icon);
                    hudPageBinding4 = hud.binding;
                    loadSafe.into(hudPageBinding4.hudServerShieldLogo);
                }
            }
            if (this.$sessionName.length() == 0 && (name = this.$query.getName()) != null) {
                String str = StringsKt.isBlank(name) ? null : name;
                if (str != null) {
                    Hud hud2 = this.this$0;
                    hudPageBinding = hud2.binding;
                    TextView textView = hudPageBinding.hudServerShieldName;
                    if (ru.mrlargha.commonui.utils.UtilsKt.isArizonaType()) {
                        str = str.toUpperCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(str, "toUpperCase(...)");
                    }
                    textView.setText(str);
                    hudPageBinding2 = hud2.binding;
                    ConstraintLayout hudServerInfoContainer = hudPageBinding2.hudServerInfoContainer;
                    Intrinsics.checkNotNullExpressionValue(hudServerInfoContainer, "hudServerInfoContainer");
                    hudServerInfoContainer.setVisibility(0);
                }
            }
            return Unit.INSTANCE;
        }
    }
}

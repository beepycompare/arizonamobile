package com.arizonagames.feature.minigames.glimmerscanner;

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.arizonagames.feature.minigames.glimmerscanner.databinding.GlimmerScannerScreenBinding;
import com.arizonagames.feature.minigames.glimmerscanner.model.GlimmerScannerMessage;
import com.arizonagames.feature.minigames.glimmerscanner.model.GlimmerScannerMode;
import com.arizonagames.feature.minigames.glimmerscanner.model.GlimmerScannerUiState;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.util.Arrays;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import ru.mrlargha.commonui.core.SAMPUIElement;
import ru.mrlargha.commonui.core.UIElementAbstractSpawner;
import ru.mrlargha.commonui.core.UIElementID;
import ru.mrlargha.commonui.utils.MapperKt;
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0012B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0005H\u0016J\u0010\u0010\u0011\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000bH\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/arizonagames/feature/minigames/glimmerscanner/GlimmerScannerScreen;", "Lru/mrlargha/commonui/core/SAMPUIElement;", "targetActivity", "Landroid/app/Activity;", "backendID", "", "<init>", "(Landroid/app/Activity;I)V", "binding", "Lcom/arizonagames/feature/minigames/glimmerscanner/databinding/GlimmerScannerScreenBinding;", RemoteConfigConstants.ResponseFieldKey.STATE, "Lcom/arizonagames/feature/minigames/glimmerscanner/model/GlimmerScannerUiState;", "onBackendMessageHandled", "", "data", "", "subId", "render", "Spawner", "glimmer-scanner"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class GlimmerScannerScreen extends SAMPUIElement {
    private final GlimmerScannerScreenBinding binding;
    private GlimmerScannerUiState state;

    @Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
    public static final class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[GlimmerScannerMode.values().length];
            try {
                iArr[GlimmerScannerMode.SEARCH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GlimmerScannerMode.FOUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[GlimmerScannerMode.RECORD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[GlimmerScannerMode.PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public GlimmerScannerScreen(Activity targetActivity, int i) {
        super(targetActivity, i);
        Intrinsics.checkNotNullParameter(targetActivity, "targetActivity");
        GlimmerScannerScreenBinding inflate = GlimmerScannerScreenBinding.inflate(targetActivity.getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        this.state = new GlimmerScannerUiState(null, 0, 0, 0L, 15, null);
        FrameLayout root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        SAMPUIElement.addViewToConstraintLayout$default(this, root, -1, -1, false, 8, null);
        render(this.state);
    }

    @Override
    public void onBackendMessageHandled(String data, int i) {
        Intrinsics.checkNotNullParameter(data, "data");
        GlimmerScannerMessage glimmerScannerMessage = (GlimmerScannerMessage) MapperKt.toModel(data, GlimmerScannerMessage.class);
        if (glimmerScannerMessage == null) {
            return;
        }
        GlimmerScannerUiState merge = this.state.merge(glimmerScannerMessage);
        this.state = merge;
        render(merge);
    }

    private final void render(GlimmerScannerUiState glimmerScannerUiState) {
        Pair pair;
        String str;
        int i;
        Context context = this.binding.getRoot().getContext();
        int i2 = WhenMappings.$EnumSwitchMapping$0[glimmerScannerUiState.getMode().ordinal()];
        if (i2 == 1) {
            pair = TuplesKt.to(Integer.valueOf(R.string.glimmer_scanner_title_search), Integer.valueOf(R.string.glimmer_scanner_hint_search));
        } else if (i2 == 2) {
            pair = TuplesKt.to(Integer.valueOf(R.string.glimmer_scanner_title_found), Integer.valueOf(R.string.glimmer_scanner_hint_found));
        } else if (i2 == 3) {
            pair = TuplesKt.to(Integer.valueOf(R.string.glimmer_scanner_title_record), Integer.valueOf(R.string.glimmer_scanner_hint_record));
        } else if (i2 != 4) {
            throw new NoWhenBranchMatchedException();
        } else {
            pair = TuplesKt.to(Integer.valueOf(R.string.glimmer_scanner_title_pause), Integer.valueOf(R.string.glimmer_scanner_hint_pause));
        }
        int intValue = ((Number) pair.component1()).intValue();
        int intValue2 = ((Number) pair.component2()).intValue();
        this.binding.scannerTitle.setText(intValue);
        this.binding.scannerHint.setText(intValue2);
        this.binding.scannerIndicator.render(glimmerScannerUiState.getMode(), glimmerScannerUiState.getPulseMs());
        boolean z = glimmerScannerUiState.getMode() == GlimmerScannerMode.SEARCH || glimmerScannerUiState.getMode() == GlimmerScannerMode.FOUND;
        TextView textView = this.binding.scannerValue;
        if (z) {
            str = context.getString(R.string.glimmer_scanner_distance, Integer.valueOf(glimmerScannerUiState.getDistance()));
        } else {
            int coerceAtLeast = RangesKt.coerceAtLeast(glimmerScannerUiState.getTimeSeconds(), 0);
            String format = String.format("%d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(coerceAtLeast / 60), Integer.valueOf(coerceAtLeast % 60)}, 2));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            str = format;
        }
        textView.setText(str);
        int i3 = WhenMappings.$EnumSwitchMapping$0[glimmerScannerUiState.getMode().ordinal()];
        if (i3 == 1) {
            i = R.color.glimmer_scanner_teal;
        } else if (i3 == 2) {
            i = R.color.glimmer_scanner_yellow;
        } else {
            i = R.color.glimmer_scanner_white;
        }
        this.binding.scannerValue.setTextColor(ContextCompat.getColor(context, i));
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/arizonagames/feature/minigames/glimmerscanner/GlimmerScannerScreen$Spawner;", "Lru/mrlargha/commonui/core/UIElementAbstractSpawner;", "<init>", "()V", "create", "Lru/mrlargha/commonui/core/SAMPUIElement;", "targetActivity", "Landroid/app/Activity;", "backendID", "", "correctIds", "", "Lru/mrlargha/commonui/core/UIElementID;", "getCorrectIds", "()Ljava/util/Set;", "glimmer-scanner"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Spawner extends UIElementAbstractSpawner {
        private final Set<UIElementID> correctIds = SetsKt.setOf(UIElementID.GLIMMER_SCANNER_MINIGAME);

        @Override
        public SAMPUIElement create(Activity targetActivity, int i) {
            Intrinsics.checkNotNullParameter(targetActivity, "targetActivity");
            return new GlimmerScannerScreen(targetActivity, i);
        }

        @Override
        public Set<UIElementID> getCorrectIds() {
            return this.correctIds;
        }
    }
}

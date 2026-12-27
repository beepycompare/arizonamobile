package ru.mrlargha.commonui.elements.hud.presentation.hud_screens.counter;

import android.content.Context;
import androidx.core.content.ContextCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.metadata.internal.metadata.jvm.deserialization.JvmProtoBufUtil;
import ru.mrlargha.commonui.R;
import ru.mrlargha.commonui.databinding.HudCounterSantaCarBinding;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00122\u00020\u0001:\u0002\u0011\u0012B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u0016\u0010\r\u001a\u00020\u000e2\f\b\u0001\u0010\u000f\u001a\u00020\u000e:\u0002\b\u0010H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lru/mrlargha/commonui/elements/hud/presentation/hud_screens/counter/HudSantaCarBinder;", "", "binding", "Lru/mrlargha/commonui/databinding/HudCounterSantaCarBinding;", "<init>", "(Lru/mrlargha/commonui/databinding/HudCounterSantaCarBinding;)V", "context", "Landroid/content/Context;", "kotlin.jvm.PlatformType", "bindPercent", "", "text", "", "color", "", "res", "Landroidx/annotation/ColorRes;", "Level", "Companion", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class HudSantaCarBinder {
    private static final Companion Companion = new Companion(null);
    @Deprecated
    public static final float HIGH_THRESHOLD = 60.0f;
    @Deprecated
    public static final int HORIZONTAL = 0;
    @Deprecated
    public static final float LOW_THRESHOLD = 30.0f;
    private final HudCounterSantaCarBinding binding;
    private final Context context;

    public HudSantaCarBinder(HudCounterSantaCarBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.binding = binding;
        this.context = binding.getRoot().getContext();
    }

    public final void bindPercent(String text) {
        Level level;
        Intrinsics.checkNotNullParameter(text, "text");
        Float floatOrNull = StringsKt.toFloatOrNull(StringsKt.trim((CharSequence) StringsKt.removeSuffix(StringsKt.trim((CharSequence) text).toString(), (CharSequence) "%")).toString());
        if (floatOrNull != null) {
            float coerceIn = RangesKt.coerceIn(floatOrNull.floatValue(), 0.0f, 100.0f);
            if (coerceIn > 60.0f) {
                level = new Level(R.color.hud_santa_car_high, R.color.hud_santa_car_high_light);
            } else if (coerceIn >= 30.0f) {
                level = new Level(R.color.hud_santa_car_mid, R.color.hud_santa_car_mid_light);
            } else {
                level = new Level(R.color.hud_santa_car_low, R.color.hud_santa_car_low_light);
            }
            int color = color(level.getMain());
            this.binding.tvPercent.setText(this.context.getString(R.string.hud_santa_car_percent, Integer.valueOf((int) coerceIn)));
            this.binding.tvPercent.setTextColor(color);
            CustomCardView barFill = this.binding.barFill;
            Intrinsics.checkNotNullExpressionValue(barFill, "barFill");
            CustomCardView.setBackground$default(barFill, new int[]{color(level.getLight()), color}, 0, null, 4, null);
            this.binding.barFill.setPercentWidth(coerceIn / 100.0f);
        }
    }

    private final int color(int i) {
        return ContextCompat.getColor(this.context, i);
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B#\u0012\f\b\u0001\u0010\u0002\u001a\u00020\u0003:\u0002\b\u0004\u0012\f\b\u0001\u0010\u0005\u001a\u00020\u0003:\u0002\b\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J%\u0010\r\u001a\u00020\u00002\f\b\u0003\u0010\u0002\u001a\u00020\u0003:\u0002\b\u00042\f\b\u0003\u0010\u0005\u001a\u00020\u0003:\u0002\b\u0004HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u001b\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001b\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0014"}, d2 = {"Lru/mrlargha/commonui/elements/hud/presentation/hud_screens/counter/HudSantaCarBinder$Level;", "", JvmProtoBufUtil.DEFAULT_MODULE_NAME, "", "Landroidx/annotation/ColorRes;", "light", "<init>", "(II)V", "getMain", "()I", "getLight", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Level {
        private final int light;
        private final int main;

        public static Level copy$default(Level level, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = level.main;
            }
            if ((i3 & 2) != 0) {
                i2 = level.light;
            }
            return level.copy(i, i2);
        }

        public final int component1() {
            return this.main;
        }

        public final int component2() {
            return this.light;
        }

        public final Level copy(int i, int i2) {
            return new Level(i, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Level) {
                Level level = (Level) obj;
                return this.main == level.main && this.light == level.light;
            }
            return false;
        }

        public int hashCode() {
            return (Integer.hashCode(this.main) * 31) + Integer.hashCode(this.light);
        }

        public String toString() {
            int i = this.main;
            return "Level(main=" + i + ", light=" + this.light + ")";
        }

        public Level(int i, int i2) {
            this.main = i;
            this.light = i2;
        }

        public final int getLight() {
            return this.light;
        }

        public final int getMain() {
            return this.main;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lru/mrlargha/commonui/elements/hud/presentation/hud_screens/counter/HudSantaCarBinder$Companion;", "", "<init>", "()V", "HIGH_THRESHOLD", "", "LOW_THRESHOLD", "HORIZONTAL", "", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

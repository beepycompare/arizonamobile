package ru.mrlargha.commonui.elements.hud.presentation.hud_screens.counter;

import android.content.Context;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONObject;
import ru.mrlargha.commonui.R;
import ru.mrlargha.commonui.databinding.HudCounterDamageAssessmentBinding;
import ru.mrlargha.commonui.utils.UtilsKt;
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lru/mrlargha/commonui/elements/hud/presentation/hud_screens/counter/HudDamageAssessmentBinder;", "", "binding", "Lru/mrlargha/commonui/databinding/HudCounterDamageAssessmentBinding;", "<init>", "(Lru/mrlargha/commonui/databinding/HudCounterDamageAssessmentBinding;)V", "context", "Landroid/content/Context;", "kotlin.jvm.PlatformType", "bindValue", "", "text", "", "bindInfo", "data", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class HudDamageAssessmentBinder {
    private final HudCounterDamageAssessmentBinding binding;
    private final Context context;

    public HudDamageAssessmentBinder(HudCounterDamageAssessmentBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.binding = binding;
        this.context = binding.getRoot().getContext();
    }

    public final void bindValue(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        TextView textView = this.binding.tvValue;
        String str = text;
        if (StringsKt.contains$default((CharSequence) str, (char) AbstractJsonLexerKt.COLON, false, 2, (Object) null)) {
            textView.setTextColor(ContextCompat.getColor(textView.getContext(), R.color.hud_damage_assessment_alert));
            textView.setText(str);
            return;
        }
        textView.setTextColor(ContextCompat.getColor(textView.getContext(), R.color.hud_damage_assessment_accent));
        Intrinsics.checkNotNull(textView);
        UtilsKt.setTextColoredFromSeparator(textView, text, '/', ContextCompat.getColor(textView.getContext(), R.color.hud_damage_assessment_secondary));
    }

    public final void bindInfo(String data) {
        Object m9987constructorimpl;
        Intrinsics.checkNotNullParameter(data, "data");
        HudCounterDamageAssessmentBinding hudCounterDamageAssessmentBinding = this.binding;
        try {
            Result.Companion companion = Result.Companion;
            m9987constructorimpl = Result.m9987constructorimpl(new JSONObject(StringsKt.trim((CharSequence) data).toString()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            m9987constructorimpl = Result.m9987constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9993isFailureimpl(m9987constructorimpl)) {
            m9987constructorimpl = null;
        }
        JSONObject jSONObject = (JSONObject) m9987constructorimpl;
        if (jSONObject == null) {
            return;
        }
        int optInt = jSONObject.optInt("number", 0);
        TextView tvNumber = hudCounterDamageAssessmentBinding.tvNumber;
        Intrinsics.checkNotNullExpressionValue(tvNumber, "tvNumber");
        tvNumber.setVisibility(optInt > 0 ? 0 : 8);
        hudCounterDamageAssessmentBinding.tvNumber.setText(this.context.getString(R.string.hud_damage_assessment_number, Integer.valueOf(optInt)));
        hudCounterDamageAssessmentBinding.tvLabel.setText(jSONObject.optString(Constants.ScionAnalytics.PARAM_LABEL));
    }
}

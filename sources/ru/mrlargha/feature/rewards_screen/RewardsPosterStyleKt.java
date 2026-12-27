package ru.mrlargha.feature.rewards_screen;

import android.text.SpannableStringBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000¨\u0006\u0004"}, d2 = {"withParagraphSpacing", "", "spacing", "", "rewards-screen"}, k = 2, mv = {2, 4, 0}, xi = 48)
public final class RewardsPosterStyleKt {
    public static final CharSequence withParagraphSpacing(CharSequence charSequence, int i) {
        SpannableStringBuilder spannableStringBuilder;
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        if (i <= 0 || StringsKt.indexOf$default(charSequence, '\n', 0, false, 6, (Object) null) < 0) {
            return charSequence;
        }
        SpannableStringBuilder spannableStringBuilder2 = charSequence instanceof SpannableStringBuilder ? (SpannableStringBuilder) charSequence : null;
        if (spannableStringBuilder2 == null) {
            spannableStringBuilder2 = new SpannableStringBuilder(charSequence);
        }
        int i2 = 0;
        while (true) {
            int i3 = i2;
            spannableStringBuilder = spannableStringBuilder2;
            int indexOf$default = StringsKt.indexOf$default((CharSequence) spannableStringBuilder, '\n', i3, false, 4, (Object) null);
            if (indexOf$default < 0 || indexOf$default == spannableStringBuilder2.length() - 1) {
                break;
            }
            i2 = indexOf$default + 1;
            spannableStringBuilder2.setSpan(new ParagraphSpacingSpan(i), i3, i2, 51);
        }
        return spannableStringBuilder;
    }
}

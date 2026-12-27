package ru.mrlargha.commonui.utils.emoji;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.ReplacementSpan;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.arizonagames.feature.arizona.newyearmail.ui.MailCardAdapter;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0005J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u0005J4\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016JR\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010!\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\u0011H\u0002J\u0018\u0010#\u001a\u00020\u001d2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010$\u001a\u00020\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lru/mrlargha/commonui/utils/emoji/RichTextTimerSpan;", "Landroid/text/style/ReplacementSpan;", MailCardAdapter.PAYLOAD_TIMER, "Lru/mrlargha/commonui/utils/emoji/RichTextTimer;", "startedAt", "", "<init>", "(Lru/mrlargha/commonui/utils/emoji/RichTextTimer;J)V", "workPaint", "Landroid/text/TextPaint;", "stateAt", "Lru/mrlargha/commonui/utils/emoji/RichTextTimerState;", "now", "layoutKey", "", "getSize", "paint", "Landroid/graphics/Paint;", "text", "", TtmlNode.START, TtmlNode.END, "fm", "Landroid/graphics/Paint$FontMetricsInt;", "draw", "", "canvas", "Landroid/graphics/Canvas;", "x", "", "top", "y", "bottom", "preparePaint", "source", "measure", RemoteConfigConstants.ResponseFieldKey.STATE, "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class RichTextTimerSpan extends ReplacementSpan {
    private final long startedAt;
    private final RichTextTimer timer;
    private final TextPaint workPaint;

    public RichTextTimerSpan(RichTextTimer timer, long j) {
        Intrinsics.checkNotNullParameter(timer, "timer");
        this.timer = timer;
        this.startedAt = j;
        this.workPaint = new TextPaint();
    }

    public final RichTextTimerState stateAt(long j) {
        return RichTextTimerSpanKt.stateAt(this.timer, j - this.startedAt);
    }

    public final int layoutKey(long j) {
        RichTextTimerState stateAt = stateAt(j);
        if (stateAt.getShowsEndText()) {
            return -1;
        }
        return stateAt.getText().length();
    }

    @Override
    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Intrinsics.checkNotNullParameter(paint, "paint");
        if (fontMetricsInt != null) {
            paint.getFontMetricsInt(fontMetricsInt);
        }
        return (int) Math.ceil(measure(preparePaint(paint), stateAt(RichTextTimerClock.INSTANCE.now())));
    }

    @Override
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        Integer foregroundColorAt;
        int intValue;
        float digitCellWidth;
        boolean isAsciiDigit;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(paint, "paint");
        RichTextTimerState stateAt = stateAt(RichTextTimerClock.INSTANCE.now());
        TextPaint preparePaint = preparePaint(paint);
        if (stateAt.isDone()) {
            intValue = -48317;
        } else {
            foregroundColorAt = RichTextTimerSpanKt.foregroundColorAt(charSequence, i, i2);
            intValue = foregroundColorAt != null ? foregroundColorAt.intValue() : paint.getColor();
        }
        preparePaint.setColor(intValue);
        float f2 = i4;
        if (stateAt.getShowsEndText()) {
            canvas.drawText(stateAt.getText(), f, f2, preparePaint);
            return;
        }
        float f3 = f;
        TextPaint textPaint = preparePaint;
        digitCellWidth = RichTextTimerSpanKt.digitCellWidth(textPaint);
        String text = stateAt.getText();
        int i6 = 0;
        for (int i7 = 0; i7 < text.length(); i7++) {
            char charAt = text.charAt(i7);
            int i8 = i6 + 1;
            float measureText = preparePaint.measureText(stateAt.getText(), i6, i8);
            isAsciiDigit = RichTextTimerSpanKt.isAsciiDigit(charAt);
            if (isAsciiDigit) {
                canvas.drawText(stateAt.getText(), i6, i8, ((digitCellWidth - measureText) / 2.0f) + f3, f2, (Paint) textPaint);
                i6 = i8;
                f3 += digitCellWidth;
            } else {
                int i9 = i6;
                i6 = i8;
                canvas.drawText(stateAt.getText(), i9, i6, f3, f2, (Paint) textPaint);
                f3 += measureText;
            }
        }
    }

    private final TextPaint preparePaint(Paint paint) {
        this.workPaint.set(paint);
        Typeface typeface = TimerTypeface.INSTANCE.get();
        if (typeface != null) {
            this.workPaint.setTypeface(typeface);
        }
        return this.workPaint;
    }

    private final float measure(Paint paint, RichTextTimerState richTextTimerState) {
        float digitCellWidth;
        boolean isAsciiDigit;
        if (richTextTimerState.getShowsEndText()) {
            return paint.measureText(richTextTimerState.getText());
        }
        digitCellWidth = RichTextTimerSpanKt.digitCellWidth(paint);
        String text = richTextTimerState.getText();
        int i = 0;
        float f = 0.0f;
        int i2 = 0;
        while (i < text.length()) {
            int i3 = i2 + 1;
            isAsciiDigit = RichTextTimerSpanKt.isAsciiDigit(text.charAt(i));
            f += isAsciiDigit ? digitCellWidth : paint.measureText(richTextTimerState.getText(), i2, i3);
            i++;
            i2 = i3;
        }
        return f;
    }
}

package ru.mrlargha.commonui.elements.dialogs;

import android.text.Spannable;
import android.text.Spanned;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import ru.mrlargha.commonui.elements.dialogs.DialogTimerTicker;
import ru.mrlargha.commonui.utils.emoji.RichTextTimerClock;
import ru.mrlargha.commonui.utils.emoji.RichTextTimerSpan;
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 !2\u00020\u00012\u00020\u0002:\u0002 !B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0004H\u0016J\u0010\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0004H\u0016J\b\u0010\u0013\u001a\u00020\u000fH\u0002J\b\u0010\u0014\u001a\u00020\u000fH\u0002J\u0018\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0018\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J+\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u001b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0002¢\u0006\u0002\u0010\u001fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lru/mrlargha/commonui/elements/dialogs/DialogTimerTicker;", "Ljava/lang/Runnable;", "Landroid/view/View$OnAttachStateChangeListener;", "root", "Landroid/view/View;", "session", "Lru/mrlargha/commonui/utils/emoji/RichTextTimerClock$Session;", "<init>", "(Landroid/view/View;Lru/mrlargha/commonui/utils/emoji/RichTextTimerClock$Session;)V", "layoutKeys", "Ljava/util/WeakHashMap;", "Landroid/widget/TextView;", "", "Lru/mrlargha/commonui/elements/dialogs/DialogTimerTicker$TimerLayoutKey;", "run", "", "onViewAttachedToWindow", "view", "onViewDetachedFromWindow", TtmlNode.START, "schedule", "refresh", "now", "", "refreshText", "relayout", "text", "Landroid/text/Spanned;", "spans", "", "Lru/mrlargha/commonui/utils/emoji/RichTextTimerSpan;", "(Landroid/widget/TextView;Landroid/text/Spanned;[Lru/mrlargha/commonui/utils/emoji/RichTextTimerSpan;)V", "TimerLayoutKey", "Companion", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class DialogTimerTicker implements Runnable, View.OnAttachStateChangeListener {
    public static final Companion Companion = new Companion(null);
    private static final long SECOND_MS = 1000;
    private static final long TICK_SLACK_MS = 20;
    private final WeakHashMap<TextView, List<TimerLayoutKey>> layoutKeys;
    private final View root;
    private final RichTextTimerClock.Session session;

    public DialogTimerTicker(View view, RichTextTimerClock.Session session, DefaultConstructorMarker defaultConstructorMarker) {
        this(view, session);
    }

    private DialogTimerTicker(View view, RichTextTimerClock.Session session) {
        this.root = view;
        this.session = session;
        this.layoutKeys = new WeakHashMap<>();
    }

    @Override
    public void run() {
        if (this.root.isAttachedToWindow()) {
            if (this.root.isShown()) {
                refresh(this.root, RichTextTimerClock.INSTANCE.now());
            }
            schedule();
        }
    }

    @Override
    public void onViewAttachedToWindow(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (this.session.getHasTimers()) {
            schedule();
        }
    }

    @Override
    public void onViewDetachedFromWindow(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.root.removeCallbacks(this);
        RichTextTimerClock.INSTANCE.endSession(this.session);
    }

    public final void start() {
        if (this.root.isAttachedToWindow()) {
            schedule();
        }
    }

    private final void schedule() {
        long coerceAtLeast = RangesKt.coerceAtLeast(RichTextTimerClock.INSTANCE.now() - this.session.getStartedAt(), 0L);
        DialogTimerTicker dialogTimerTicker = this;
        this.root.removeCallbacks(dialogTimerTicker);
        this.root.postDelayed(dialogTimerTicker, 1020 - (coerceAtLeast % 1000));
    }

    private final void refresh(View view, long j) {
        if (view.getVisibility() != 0) {
            return;
        }
        if (view instanceof TextView) {
            refreshText((TextView) view, j);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
                refresh(childAt, j);
            }
        }
    }

    private final void refreshText(TextView textView, long j) {
        CharSequence text = textView.getText();
        Spanned spanned = text instanceof Spanned ? (Spanned) text : null;
        if (spanned == null) {
            return;
        }
        RichTextTimerSpan[] richTextTimerSpanArr = (RichTextTimerSpan[]) spanned.getSpans(0, spanned.length(), RichTextTimerSpan.class);
        Intrinsics.checkNotNull(richTextTimerSpanArr);
        if (richTextTimerSpanArr.length == 0) {
            this.layoutKeys.remove(textView);
            return;
        }
        ArrayList arrayList = new ArrayList(richTextTimerSpanArr.length);
        for (RichTextTimerSpan richTextTimerSpan : richTextTimerSpanArr) {
            Intrinsics.checkNotNull(richTextTimerSpan);
            arrayList.add(new TimerLayoutKey(richTextTimerSpan, richTextTimerSpan.layoutKey(j)));
        }
        ArrayList arrayList2 = arrayList;
        if (Intrinsics.areEqual(this.layoutKeys.put(textView, arrayList2), arrayList2)) {
            textView.invalidate();
        } else {
            relayout(textView, spanned, richTextTimerSpanArr);
        }
    }

    private final void relayout(TextView textView, Spanned spanned, RichTextTimerSpan[] richTextTimerSpanArr) {
        if (spanned instanceof Spannable) {
            for (RichTextTimerSpan richTextTimerSpan : richTextTimerSpanArr) {
                ((Spannable) spanned).setSpan(richTextTimerSpan, spanned.getSpanStart(richTextTimerSpan), spanned.getSpanEnd(richTextTimerSpan), spanned.getSpanFlags(richTextTimerSpan));
            }
        } else {
            textView.setText(spanned);
        }
        textView.requestLayout();
        textView.invalidate();
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lru/mrlargha/commonui/elements/dialogs/DialogTimerTicker$TimerLayoutKey;", "", TtmlNode.TAG_SPAN, "Lru/mrlargha/commonui/utils/emoji/RichTextTimerSpan;", "layoutKey", "", "<init>", "(Lru/mrlargha/commonui/utils/emoji/RichTextTimerSpan;I)V", "getSpan", "()Lru/mrlargha/commonui/utils/emoji/RichTextTimerSpan;", "getLayoutKey", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class TimerLayoutKey {
        private final int layoutKey;
        private final RichTextTimerSpan span;

        public static TimerLayoutKey copy$default(TimerLayoutKey timerLayoutKey, RichTextTimerSpan richTextTimerSpan, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                richTextTimerSpan = timerLayoutKey.span;
            }
            if ((i2 & 2) != 0) {
                i = timerLayoutKey.layoutKey;
            }
            return timerLayoutKey.copy(richTextTimerSpan, i);
        }

        public final RichTextTimerSpan component1() {
            return this.span;
        }

        public final int component2() {
            return this.layoutKey;
        }

        public final TimerLayoutKey copy(RichTextTimerSpan span, int i) {
            Intrinsics.checkNotNullParameter(span, "span");
            return new TimerLayoutKey(span, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof TimerLayoutKey) {
                TimerLayoutKey timerLayoutKey = (TimerLayoutKey) obj;
                return Intrinsics.areEqual(this.span, timerLayoutKey.span) && this.layoutKey == timerLayoutKey.layoutKey;
            }
            return false;
        }

        public int hashCode() {
            return (this.span.hashCode() * 31) + Integer.hashCode(this.layoutKey);
        }

        public String toString() {
            RichTextTimerSpan richTextTimerSpan = this.span;
            return "TimerLayoutKey(span=" + richTextTimerSpan + ", layoutKey=" + this.layoutKey + ")";
        }

        public TimerLayoutKey(RichTextTimerSpan span, int i) {
            Intrinsics.checkNotNullParameter(span, "span");
            this.span = span;
            this.layoutKey = i;
        }

        public final RichTextTimerSpan getSpan() {
            return this.span;
        }

        public final int getLayoutKey() {
            return this.layoutKey;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lru/mrlargha/commonui/elements/dialogs/DialogTimerTicker$Companion;", "", "<init>", "()V", "SECOND_MS", "", "TICK_SLACK_MS", "attach", "", "root", "Landroid/view/View;", "session", "Lru/mrlargha/commonui/utils/emoji/RichTextTimerClock$Session;", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void attach(final View view, RichTextTimerClock.Session session) {
            Intrinsics.checkNotNullParameter(session, "session");
            if (view == null) {
                RichTextTimerClock.INSTANCE.endSession(session);
                return;
            }
            final DialogTimerTicker dialogTimerTicker = new DialogTimerTicker(view, session, null);
            view.addOnAttachStateChangeListener(dialogTimerTicker);
            session.setOnFirstTimer$CommonUI(new Function0() {
                @Override
                public final Object invoke() {
                    return DialogTimerTicker.Companion.attach$lambda$0(view, dialogTimerTicker);
                }
            });
            if (session.getHasTimers()) {
                dialogTimerTicker.start();
            }
        }

        static final Unit attach$lambda$0(View view, final DialogTimerTicker dialogTimerTicker) {
            view.post(new Runnable() {
                @Override
                public final void run() {
                    DialogTimerTicker.Companion.attach$lambda$0$start(DialogTimerTicker.this);
                }
            });
            return Unit.INSTANCE;
        }

        public static final void attach$lambda$0$start(DialogTimerTicker dialogTimerTicker) {
            Intrinsics.checkNotNullParameter(dialogTimerTicker, "<this>");
            dialogTimerTicker.start();
        }
    }
}

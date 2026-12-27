package androidx.compose.ui.focus;

import androidx.compose.ui.geometry.Rect;
import androidx.media3.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u000bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u001a\u0010\u0013\u001a\u00020\u000bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR\u001a\u0010\u0016\u001a\u00020\u000bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u0018\u0010\u000fR\u001a\u0010\u0019\u001a\u00020\u000bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\r\"\u0004\b\u001b\u0010\u000fR\u001a\u0010\u001c\u001a\u00020\u000bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\r\"\u0004\b\u001e\u0010\u000fR\u001a\u0010\u001f\u001a\u00020\u000bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\r\"\u0004\b!\u0010\u000fR\u001a\u0010\"\u001a\u00020\u000bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\r\"\u0004\b$\u0010\u000fR+\u0010%\u001a\u0013\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020(0&¢\u0006\u0002\b)X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R+\u0010.\u001a\u0013\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020(0&¢\u0006\u0002\b)X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010+\"\u0004\b0\u0010-R\u001a\u00101\u001a\u000202X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106¨\u00067"}, d2 = {"Landroidx/compose/ui/focus/FocusPropertiesImpl;", "Landroidx/compose/ui/focus/FocusProperties;", "<init>", "()V", "canFocus", "", "getCanFocus", "()Z", "setCanFocus", "(Z)V", "next", "Landroidx/compose/ui/focus/FocusRequester;", "getNext", "()Landroidx/compose/ui/focus/FocusRequester;", "setNext", "(Landroidx/compose/ui/focus/FocusRequester;)V", "previous", "getPrevious", "setPrevious", "up", "getUp", "setUp", "down", "getDown", "setDown", TtmlNode.LEFT, "getLeft", "setLeft", TtmlNode.RIGHT, "getRight", "setRight", TtmlNode.START, "getStart", "setStart", TtmlNode.END, "getEnd", "setEnd", "onEnter", "Lkotlin/Function1;", "Landroidx/compose/ui/focus/FocusEnterExitScope;", "", "Lkotlin/ExtensionFunctionType;", "getOnEnter", "()Lkotlin/jvm/functions/Function1;", "setOnEnter", "(Lkotlin/jvm/functions/Function1;)V", "onExit", "getOnExit", "setOnExit", "focusRect", "Landroidx/compose/ui/geometry/Rect;", "getFocusRect", "()Landroidx/compose/ui/geometry/Rect;", "setFocusRect", "(Landroidx/compose/ui/geometry/Rect;)V", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FocusPropertiesImpl implements FocusProperties {
    public static final int $stable = 8;
    private boolean canFocus = true;
    private FocusRequester next = FocusRequester.Companion.getDefault();
    private FocusRequester previous = FocusRequester.Companion.getDefault();
    private FocusRequester up = FocusRequester.Companion.getDefault();
    private FocusRequester down = FocusRequester.Companion.getDefault();
    private FocusRequester left = FocusRequester.Companion.getDefault();
    private FocusRequester right = FocusRequester.Companion.getDefault();
    private FocusRequester start = FocusRequester.Companion.getDefault();
    private FocusRequester end = FocusRequester.Companion.getDefault();
    private Function1<? super FocusEnterExitScope, Unit> onEnter = new Function1<FocusEnterExitScope, Unit>() {
        public final void invoke2(FocusEnterExitScope focusEnterExitScope) {
        }

        @Override
        public Unit invoke(FocusEnterExitScope focusEnterExitScope) {
            invoke2(focusEnterExitScope);
            return Unit.INSTANCE;
        }
    };
    private Function1<? super FocusEnterExitScope, Unit> onExit = new Function1<FocusEnterExitScope, Unit>() {
        public final void invoke2(FocusEnterExitScope focusEnterExitScope) {
        }

        @Override
        public Unit invoke(FocusEnterExitScope focusEnterExitScope) {
            invoke2(focusEnterExitScope);
            return Unit.INSTANCE;
        }
    };
    private Rect focusRect = FocusProperties.Companion.getUnsetFocusRect();

    @Override
    public boolean getCanFocus() {
        return this.canFocus;
    }

    @Override
    public void setCanFocus(boolean z) {
        this.canFocus = z;
    }

    @Override
    public FocusRequester getNext() {
        return this.next;
    }

    @Override
    public void setNext(FocusRequester focusRequester) {
        this.next = focusRequester;
    }

    @Override
    public FocusRequester getPrevious() {
        return this.previous;
    }

    @Override
    public void setPrevious(FocusRequester focusRequester) {
        this.previous = focusRequester;
    }

    @Override
    public FocusRequester getUp() {
        return this.up;
    }

    @Override
    public void setUp(FocusRequester focusRequester) {
        this.up = focusRequester;
    }

    @Override
    public FocusRequester getDown() {
        return this.down;
    }

    @Override
    public void setDown(FocusRequester focusRequester) {
        this.down = focusRequester;
    }

    @Override
    public FocusRequester getLeft() {
        return this.left;
    }

    @Override
    public void setLeft(FocusRequester focusRequester) {
        this.left = focusRequester;
    }

    @Override
    public FocusRequester getRight() {
        return this.right;
    }

    @Override
    public void setRight(FocusRequester focusRequester) {
        this.right = focusRequester;
    }

    @Override
    public FocusRequester getStart() {
        return this.start;
    }

    @Override
    public void setStart(FocusRequester focusRequester) {
        this.start = focusRequester;
    }

    @Override
    public FocusRequester getEnd() {
        return this.end;
    }

    @Override
    public void setEnd(FocusRequester focusRequester) {
        this.end = focusRequester;
    }

    @Override
    public Function1<FocusEnterExitScope, Unit> getOnEnter() {
        return this.onEnter;
    }

    @Override
    public void setOnEnter(Function1<? super FocusEnterExitScope, Unit> function1) {
        this.onEnter = function1;
    }

    @Override
    public Function1<FocusEnterExitScope, Unit> getOnExit() {
        return this.onExit;
    }

    @Override
    public void setOnExit(Function1<? super FocusEnterExitScope, Unit> function1) {
        this.onExit = function1;
    }

    @Override
    public Rect getFocusRect() {
        return this.focusRect;
    }

    @Override
    public void setFocusRect(Rect rect) {
        this.focusRect = rect;
    }
}

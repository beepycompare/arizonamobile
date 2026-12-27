package androidx.navigationevent;

import androidx.navigationevent.NavigationEventTransitionState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010!\u001a\u00020\"J\u001b\u0010#\u001a\u00020\"2\f\u0010$\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0011H\u0000¢\u0006\u0002\b%J$\u0010&\u001a\u00020\"2\u0006\u0010'\u001a\u00020(2\n\u0010$\u001a\u0006\u0012\u0002\b\u00030\u00112\b\b\u0002\u0010)\u001a\u00020\u0015J\u0012\u0010*\u001a\u00020\"2\n\u0010$\u001a\u0006\u0012\u0002\b\u00030\u0011J\u001e\u0010+\u001a\u00020\"2\u0006\u0010'\u001a\u00020(2\u0006\u0010,\u001a\u00020\u00182\u0006\u0010)\u001a\u00020\u0015J\u000e\u0010-\u001a\u00020\"2\u0006\u0010,\u001a\u00020\u0018J\"\u0010.\u001a\u00020\"2\u0006\u0010,\u001a\u00020\u00182\u0006\u0010/\u001a\u00020\u00152\n\b\u0002\u00100\u001a\u0004\u0018\u000101J\u001e\u00102\u001a\u00020\"2\u0006\u0010,\u001a\u00020\u00182\u0006\u0010/\u001a\u00020\u00152\u0006\u00100\u001a\u000201J \u00103\u001a\u00020\"2\u0006\u0010,\u001a\u00020\u00182\u0006\u0010/\u001a\u00020\u00152\b\u00104\u001a\u0004\u0018\u000105J\u0016\u00106\u001a\u00020\"2\u0006\u0010,\u001a\u00020\u00182\u0006\u0010/\u001a\u00020\u0015J\u0018\u00107\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00112\b\b\u0002\u0010/\u001a\u00020\u0015H\u0002J'\u00108\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00112\u0016\u00109\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0011\u0012\u0004\u0012\u00020\u001e0:H\u0082\bJ\u000e\u0010;\u001a\b\u0012\u0004\u0012\u00020=0<H\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\nR\u0018\u0010\u000f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0012\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\b\n\u0000\u0012\u0004\b\u0016\u0010\u0003R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00180\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006>"}, d2 = {"Landroidx/navigationevent/NavigationEventProcessor;", "", "<init>", "()V", "_transitionState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Landroidx/navigationevent/NavigationEventTransitionState;", "transitionState", "Lkotlinx/coroutines/flow/StateFlow;", "getTransitionState", "()Lkotlinx/coroutines/flow/StateFlow;", "_history", "Landroidx/navigationevent/NavigationEventHistory;", "history", "getHistory", "overlayHandlers", "Lkotlin/collections/ArrayDeque;", "Landroidx/navigationevent/NavigationEventHandler;", "defaultHandlers", "inProgressHandler", "inProgressDirection", "", "getInProgressDirection$annotations", "inProgressInput", "Landroidx/navigationevent/NavigationEventInput;", "unspecifiedInputs", "", "defaultInputs", "overlayInputs", "hasEnabledDefaultHandlers", "", "hasEnabledOverlayHandlers", "hasEnabledAnyHandlers", "refreshEnabledHandlers", "", "updateEnabledHandlerInfo", "handler", "updateEnabledHandlerInfo$navigationevent", "addHandler", "dispatcher", "Landroidx/navigationevent/NavigationEventDispatcher;", "priority", "removeHandler", "addInput", "input", "removeInput", "dispatchOnStarted", "direction", "event", "Landroidx/navigationevent/NavigationEvent;", "dispatchOnProgressed", "dispatchOnCompleted", "onBackCompletedFallback", "Landroidx/navigationevent/OnBackCompletedFallback;", "dispatchOnCancelled", "resolveEnabledHandler", "findHandler", "predicate", "Lkotlin/Function1;", "resolveCombinedBackInfo", "", "Landroidx/navigationevent/NavigationEventInfo;", "navigationevent"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NavigationEventProcessor {
    private final MutableStateFlow<NavigationEventHistory> _history;
    private final MutableStateFlow<NavigationEventTransitionState> _transitionState;
    private final ArrayDeque<NavigationEventHandler<?>> defaultHandlers;
    private final Set<NavigationEventInput> defaultInputs;
    private boolean hasEnabledAnyHandlers;
    private boolean hasEnabledDefaultHandlers;
    private boolean hasEnabledOverlayHandlers;
    private final StateFlow<NavigationEventHistory> history;
    private int inProgressDirection;
    private NavigationEventHandler<?> inProgressHandler;
    private NavigationEventInput inProgressInput;
    private final ArrayDeque<NavigationEventHandler<?>> overlayHandlers;
    private final Set<NavigationEventInput> overlayInputs;
    private final StateFlow<NavigationEventTransitionState> transitionState;
    private final Set<NavigationEventInput> unspecifiedInputs;

    private static void getInProgressDirection$annotations() {
    }

    public NavigationEventProcessor() {
        MutableStateFlow<NavigationEventTransitionState> MutableStateFlow = StateFlowKt.MutableStateFlow(NavigationEventTransitionState.Idle.INSTANCE);
        this._transitionState = MutableStateFlow;
        this.transitionState = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow<NavigationEventHistory> MutableStateFlow2 = StateFlowKt.MutableStateFlow(new NavigationEventHistory());
        this._history = MutableStateFlow2;
        this.history = FlowKt.asStateFlow(MutableStateFlow2);
        this.overlayHandlers = new ArrayDeque<>();
        this.defaultHandlers = new ArrayDeque<>();
        this.unspecifiedInputs = new LinkedHashSet();
        this.defaultInputs = new LinkedHashSet();
        this.overlayInputs = new LinkedHashSet();
    }

    public final StateFlow<NavigationEventTransitionState> getTransitionState() {
        return this.transitionState;
    }

    public final StateFlow<NavigationEventHistory> getHistory() {
        return this.history;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void refreshEnabledHandlers() {
        /*
            r9 = this;
            kotlin.collections.ArrayDeque<androidx.navigationevent.NavigationEventHandler<?>> r0 = r9.overlayHandlers
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            boolean r1 = r0 instanceof java.util.Collection
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L15
            r1 = r0
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L15
        L13:
            r0 = r3
            goto L32
        L15:
            java.util.Iterator r0 = r0.iterator()
        L19:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L13
            java.lang.Object r1 = r0.next()
            androidx.navigationevent.NavigationEventHandler r1 = (androidx.navigationevent.NavigationEventHandler) r1
            boolean r4 = r1.isBackEnabled()
            if (r4 != 0) goto L31
            boolean r1 = r1.isForwardEnabled()
            if (r1 == 0) goto L19
        L31:
            r0 = r2
        L32:
            kotlin.collections.ArrayDeque<androidx.navigationevent.NavigationEventHandler<?>> r1 = r9.defaultHandlers
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            boolean r4 = r1 instanceof java.util.Collection
            if (r4 == 0) goto L45
            r4 = r1
            java.util.Collection r4 = (java.util.Collection) r4
            boolean r4 = r4.isEmpty()
            if (r4 == 0) goto L45
        L43:
            r1 = r3
            goto L62
        L45:
            java.util.Iterator r1 = r1.iterator()
        L49:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L43
            java.lang.Object r4 = r1.next()
            androidx.navigationevent.NavigationEventHandler r4 = (androidx.navigationevent.NavigationEventHandler) r4
            boolean r5 = r4.isBackEnabled()
            if (r5 != 0) goto L61
            boolean r4 = r4.isForwardEnabled()
            if (r4 == 0) goto L49
        L61:
            r1 = r2
        L62:
            if (r0 != 0) goto L69
            if (r1 == 0) goto L67
            goto L69
        L67:
            r4 = r3
            goto L6a
        L69:
            r4 = r2
        L6a:
            boolean r5 = r9.hasEnabledOverlayHandlers
            if (r5 == r0) goto L70
            r5 = r2
            goto L71
        L70:
            r5 = r3
        L71:
            boolean r6 = r9.hasEnabledDefaultHandlers
            if (r6 == r1) goto L77
            r6 = r2
            goto L78
        L77:
            r6 = r3
        L78:
            boolean r7 = r9.hasEnabledAnyHandlers
            if (r7 == r4) goto L7e
            r7 = r2
            goto L7f
        L7e:
            r7 = r3
        L7f:
            if (r5 == 0) goto L97
            java.util.Set<androidx.navigationevent.NavigationEventInput> r5 = r9.overlayInputs
            java.util.Iterator r5 = r5.iterator()
        L87:
            boolean r8 = r5.hasNext()
            if (r8 == 0) goto L97
            java.lang.Object r8 = r5.next()
            androidx.navigationevent.NavigationEventInput r8 = (androidx.navigationevent.NavigationEventInput) r8
            r8.doOnHasEnabledHandlersChanged$navigationevent(r0)
            goto L87
        L97:
            if (r6 == 0) goto Laf
            java.util.Set<androidx.navigationevent.NavigationEventInput> r5 = r9.defaultInputs
            java.util.Iterator r5 = r5.iterator()
        L9f:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto Laf
            java.lang.Object r6 = r5.next()
            androidx.navigationevent.NavigationEventInput r6 = (androidx.navigationevent.NavigationEventInput) r6
            r6.doOnHasEnabledHandlersChanged$navigationevent(r1)
            goto L9f
        Laf:
            if (r7 == 0) goto Lc7
            java.util.Set<androidx.navigationevent.NavigationEventInput> r5 = r9.unspecifiedInputs
            java.util.Iterator r5 = r5.iterator()
        Lb7:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto Lc7
            java.lang.Object r6 = r5.next()
            androidx.navigationevent.NavigationEventInput r6 = (androidx.navigationevent.NavigationEventInput) r6
            r6.doOnHasEnabledHandlersChanged$navigationevent(r4)
            goto Lb7
        Lc7:
            r9.hasEnabledOverlayHandlers = r0
            r9.hasEnabledDefaultHandlers = r1
            r9.hasEnabledAnyHandlers = r4
            androidx.navigationevent.NavigationEventHandler<?> r0 = r9.inProgressHandler
            if (r0 != 0) goto Ld6
            r0 = 0
            androidx.navigationevent.NavigationEventHandler r0 = resolveEnabledHandler$default(r9, r3, r2, r0)
        Ld6:
            r9.updateEnabledHandlerInfo$navigationevent(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.navigationevent.NavigationEventProcessor.refreshEnabledHandlers():void");
    }

    public final void updateEnabledHandlerInfo$navigationevent(NavigationEventHandler<?> navigationEventHandler) {
        NavigationEventHistory navigationEventHistory;
        NavigationEventHandler<?> navigationEventHandler2 = this.inProgressHandler;
        if (navigationEventHandler2 == null) {
            navigationEventHandler2 = resolveEnabledHandler$default(this, 0, 1, null);
        }
        if (Intrinsics.areEqual(navigationEventHandler2, navigationEventHandler)) {
            if (navigationEventHandler2 == null) {
                navigationEventHistory = new NavigationEventHistory();
            } else {
                navigationEventHistory = new NavigationEventHistory(navigationEventHandler2.getCurrentInfo(), resolveCombinedBackInfo(), navigationEventHandler2.getForwardInfo());
            }
            if (Intrinsics.areEqual(this._history.getValue(), navigationEventHistory)) {
                return;
            }
            this._history.setValue(navigationEventHistory);
            for (NavigationEventInput navigationEventInput : this.overlayInputs) {
                navigationEventInput.doOnHistoryChanged$navigationevent(navigationEventHistory);
            }
            for (NavigationEventInput navigationEventInput2 : this.defaultInputs) {
                navigationEventInput2.doOnHistoryChanged$navigationevent(navigationEventHistory);
            }
            for (NavigationEventInput navigationEventInput3 : this.unspecifiedInputs) {
                navigationEventInput3.doOnHistoryChanged$navigationevent(navigationEventHistory);
            }
        }
    }

    public static void addHandler$default(NavigationEventProcessor navigationEventProcessor, NavigationEventDispatcher navigationEventDispatcher, NavigationEventHandler navigationEventHandler, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 1;
        }
        navigationEventProcessor.addHandler(navigationEventDispatcher, navigationEventHandler, i);
    }

    public final void addHandler(NavigationEventDispatcher dispatcher, NavigationEventHandler<?> handler, int i) {
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(handler, "handler");
        if (handler.getDispatcher$navigationevent() != null) {
            throw new IllegalArgumentException(("Handler '" + handler + "' is already registered with a dispatcher").toString());
        }
        if (i == 0) {
            this.overlayHandlers.addFirst(handler);
        } else if (i == 1) {
            this.defaultHandlers.addFirst(handler);
        } else {
            throw new IllegalArgumentException("Unsupported priority value: " + i);
        }
        handler.setDispatcher$navigationevent(dispatcher);
        refreshEnabledHandlers();
    }

    public final void removeHandler(NavigationEventHandler<?> handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        if (Intrinsics.areEqual(handler, this.inProgressHandler)) {
            int i = this.inProgressDirection;
            if (i == -1) {
                handler.doOnBackCancelled$navigationevent();
            } else if (i == 1) {
                handler.doOnForwardCancelled$navigationevent();
            }
            this.inProgressHandler = null;
            this.inProgressDirection = 0;
            this.inProgressInput = null;
        }
        this.overlayHandlers.remove(handler);
        this.defaultHandlers.remove(handler);
        handler.setDispatcher$navigationevent(null);
        refreshEnabledHandlers();
    }

    public final void addInput(NavigationEventDispatcher dispatcher, NavigationEventInput input, int i) {
        Set<NavigationEventInput> set;
        boolean z;
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(input, "input");
        if (input.getDispatcher$navigationevent() != null) {
            throw new IllegalArgumentException(("Input '" + input + "' is already added to dispatcher " + input.getDispatcher$navigationevent() + '.').toString());
        }
        if (i == 0) {
            set = this.overlayInputs;
        } else if (i == 1) {
            set = this.defaultInputs;
        } else {
            set = this.unspecifiedInputs;
        }
        set.add(input);
        input.setDispatcher$navigationevent(dispatcher);
        input.doOnAdded$navigationevent(dispatcher);
        input.doOnHistoryChanged$navigationevent(this.history.getValue());
        if (i == 0) {
            z = this.hasEnabledOverlayHandlers;
        } else if (i == 1) {
            z = this.hasEnabledDefaultHandlers;
        } else {
            z = this.hasEnabledAnyHandlers;
        }
        input.doOnHasEnabledHandlersChanged$navigationevent(z);
    }

    public final void removeInput(NavigationEventInput input) {
        Intrinsics.checkNotNullParameter(input, "input");
        this.overlayInputs.remove(input);
        this.defaultInputs.remove(input);
        this.unspecifiedInputs.remove(input);
        input.setDispatcher$navigationevent(null);
        input.doOnRemoved$navigationevent();
    }

    public static void dispatchOnStarted$default(NavigationEventProcessor navigationEventProcessor, NavigationEventInput navigationEventInput, int i, NavigationEvent navigationEvent, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            navigationEvent = null;
        }
        navigationEventProcessor.dispatchOnStarted(navigationEventInput, i, navigationEvent);
    }

    public final void dispatchOnStarted(NavigationEventInput input, int i, NavigationEvent navigationEvent) {
        Intrinsics.checkNotNullParameter(input, "input");
        if (this.inProgressDirection != 0) {
            return;
        }
        NavigationEventHandler<?> resolveEnabledHandler = resolveEnabledHandler(i);
        this.inProgressHandler = resolveEnabledHandler;
        this.inProgressDirection = i;
        this.inProgressInput = input;
        if (navigationEvent != null) {
            if (i != -1) {
                if (i == 1 && resolveEnabledHandler != null) {
                    resolveEnabledHandler.doOnForwardStarted$navigationevent(navigationEvent);
                }
            } else if (resolveEnabledHandler != null) {
                resolveEnabledHandler.doOnBackStarted$navigationevent(navigationEvent);
            }
            this._transitionState.setValue(new NavigationEventTransitionState.InProgress(navigationEvent, i));
        }
    }

    public final void dispatchOnProgressed(NavigationEventInput input, int i, NavigationEvent event) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(input, this.inProgressInput) && i == this.inProgressDirection) {
            NavigationEventHandler<?> navigationEventHandler = this.inProgressHandler;
            if (navigationEventHandler == null) {
                navigationEventHandler = resolveEnabledHandler(i);
            }
            if (i != -1) {
                if (i == 1 && navigationEventHandler != null) {
                    navigationEventHandler.doOnForwardProgressed$navigationevent(event);
                }
            } else if (navigationEventHandler != null) {
                navigationEventHandler.doOnBackProgressed$navigationevent(event);
            }
            this._transitionState.setValue(new NavigationEventTransitionState.InProgress(event, i));
        }
    }

    public final void dispatchOnCompleted(NavigationEventInput input, int i, OnBackCompletedFallback onBackCompletedFallback) {
        Intrinsics.checkNotNullParameter(input, "input");
        if (Intrinsics.areEqual(input, this.inProgressInput) && i == this.inProgressDirection) {
            NavigationEventHandler<?> navigationEventHandler = this.inProgressHandler;
            if (navigationEventHandler == null) {
                navigationEventHandler = resolveEnabledHandler(i);
            }
            this.inProgressHandler = null;
            this.inProgressDirection = 0;
            this.inProgressInput = null;
            if (i != -1) {
                if (i == 1 && navigationEventHandler != null) {
                    navigationEventHandler.doOnForwardCompleted$navigationevent();
                }
            } else if (navigationEventHandler != null) {
                navigationEventHandler.doOnBackCompleted$navigationevent();
            } else if (onBackCompletedFallback != null) {
                onBackCompletedFallback.onBackCompletedFallback();
            }
            this._transitionState.setValue(NavigationEventTransitionState.Idle.INSTANCE);
        }
    }

    public final void dispatchOnCancelled(NavigationEventInput input, int i) {
        Intrinsics.checkNotNullParameter(input, "input");
        if (Intrinsics.areEqual(input, this.inProgressInput) && i == this.inProgressDirection) {
            NavigationEventHandler<?> navigationEventHandler = this.inProgressHandler;
            if (navigationEventHandler == null) {
                navigationEventHandler = resolveEnabledHandler(i);
            }
            this.inProgressHandler = null;
            this.inProgressDirection = 0;
            this.inProgressInput = null;
            if (i != -1) {
                if (i == 1 && navigationEventHandler != null) {
                    navigationEventHandler.doOnForwardCancelled$navigationevent();
                }
            } else if (navigationEventHandler != null) {
                navigationEventHandler.doOnBackCancelled$navigationevent();
            }
            this._transitionState.setValue(NavigationEventTransitionState.Idle.INSTANCE);
        }
    }

    static NavigationEventHandler resolveEnabledHandler$default(NavigationEventProcessor navigationEventProcessor, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        return navigationEventProcessor.resolveEnabledHandler(i);
    }

    private final NavigationEventHandler<?> findHandler(Function1<? super NavigationEventHandler<?>, Boolean> function1) {
        NavigationEventHandler<?> navigationEventHandler;
        NavigationEventHandler<?> navigationEventHandler2;
        Iterator<NavigationEventHandler<?>> it = this.overlayHandlers.iterator();
        while (true) {
            navigationEventHandler = null;
            if (!it.hasNext()) {
                navigationEventHandler2 = null;
                break;
            }
            navigationEventHandler2 = it.next();
            if (function1.invoke(navigationEventHandler2).booleanValue()) {
                break;
            }
        }
        NavigationEventHandler<?> navigationEventHandler3 = navigationEventHandler2;
        if (navigationEventHandler3 == null) {
            Iterator<NavigationEventHandler<?>> it2 = this.defaultHandlers.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                NavigationEventHandler<?> next = it2.next();
                if (function1.invoke(next).booleanValue()) {
                    navigationEventHandler = next;
                    break;
                }
            }
            return navigationEventHandler;
        }
        return navigationEventHandler3;
    }

    private final List<NavigationEventInfo> resolveCombinedBackInfo() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.overlayHandlers.iterator();
        while (it.hasNext()) {
            NavigationEventHandler navigationEventHandler = (NavigationEventHandler) it.next();
            if (navigationEventHandler.isBackEnabled() && !navigationEventHandler.getBackInfo().isEmpty()) {
                arrayList.addAll(navigationEventHandler.getBackInfo());
            }
        }
        Iterator it2 = this.defaultHandlers.iterator();
        while (it2.hasNext()) {
            NavigationEventHandler navigationEventHandler2 = (NavigationEventHandler) it2.next();
            if (navigationEventHandler2.isBackEnabled() && !navigationEventHandler2.getBackInfo().isEmpty()) {
                arrayList.addAll(navigationEventHandler2.getBackInfo());
            }
        }
        return arrayList;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final androidx.navigationevent.NavigationEventHandler<?> resolveEnabledHandler(int r5) {
        /*
            Method dump skipped, instructions count: 247
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.navigationevent.NavigationEventProcessor.resolveEnabledHandler(int):androidx.navigationevent.NavigationEventHandler");
    }
}

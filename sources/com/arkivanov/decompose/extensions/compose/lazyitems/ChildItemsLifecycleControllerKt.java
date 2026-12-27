package com.arkivanov.decompose.extensions.compose.lazyitems;

import androidx.compose.foundation.lazy.LazyListItemInfo;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.grid.LazyGridItemInfo;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.media3.exoplayer.RendererCapabilities;
import com.arkivanov.decompose.extensions.compose.SubscribeAsStateKt;
import com.arkivanov.decompose.router.items.ChildItems;
import com.arkivanov.decompose.router.items.Items;
import com.arkivanov.decompose.router.items.LazyChildItems;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u001aY\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\u0010\u0010\u0004\u001a\f\u0012\u0004\u0012\u0002H\u0002\u0012\u0002\b\u00030\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\nH\u0007¢\u0006\u0002\u0010\r\u001aY\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\u0010\u0010\u0004\u001a\f\u0012\u0004\u0012\u0002H\u0002\u0012\u0002\b\u00030\u00052\u0006\u0010\u000e\u001a\u00020\u000f2\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\nH\u0007¢\u0006\u0002\u0010\u0010\u001a]\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\u0010\u0010\u0004\u001a\f\u0012\u0004\u0012\u0002H\u0002\u0012\u0002\b\u00030\u00052\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\nH\u0003¢\u0006\u0002\u0010\u0013¨\u0006\u0014²\u0006\n\u0010\u0011\u001a\u00020\nX\u008a\u0084\u0002²\u0006\n\u0010\u0012\u001a\u00020\nX\u008a\u0084\u0002²\u0006\n\u0010\u0011\u001a\u00020\nX\u008a\u0084\u0002²\u0006\n\u0010\u0012\u001a\u00020\nX\u008a\u0084\u0002²\u0006 \u0010\u0015\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00030\u0016\"\b\b\u0000\u0010\u0002*\u00020\u0003X\u008a\u0084\u0002²\u0006\u0016\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\tX\u008a\u0084\u0002"}, d2 = {"ChildItemsLifecycleController", "", "C", "", "items", "Lcom/arkivanov/decompose/router/items/LazyChildItems;", "lazyListState", "Landroidx/compose/foundation/lazy/LazyListState;", "itemIndexConverter", "Lkotlin/Function1;", "", "forwardPreloadCount", "backwardPreloadCount", "(Lcom/arkivanov/decompose/router/items/LazyChildItems;Landroidx/compose/foundation/lazy/LazyListState;Lkotlin/jvm/functions/Function1;IILandroidx/compose/runtime/Composer;II)V", "lazyGridState", "Landroidx/compose/foundation/lazy/grid/LazyGridState;", "(Lcom/arkivanov/decompose/router/items/LazyChildItems;Landroidx/compose/foundation/lazy/grid/LazyGridState;Lkotlin/jvm/functions/Function1;IILandroidx/compose/runtime/Composer;II)V", "firstIndex", "lastIndex", "(Lcom/arkivanov/decompose/router/items/LazyChildItems;IILkotlin/jvm/functions/Function1;IILandroidx/compose/runtime/Composer;I)V", "extensions-compose_release", "childItems", "Lcom/arkivanov/decompose/router/items/ChildItems;", "itemIndexConverterRef"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ChildItemsLifecycleControllerKt {
    static final Unit ChildItemsLifecycleController$lambda$13(LazyChildItems lazyChildItems, LazyGridState lazyGridState, Function1 function1, int i, int i2, int i3, int i4, Composer composer, int i5) {
        ChildItemsLifecycleController(lazyChildItems, lazyGridState, function1, i, i2, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
        return Unit.INSTANCE;
    }

    static final Unit ChildItemsLifecycleController$lambda$21(LazyChildItems lazyChildItems, int i, int i2, Function1 function1, int i3, int i4, int i5, Composer composer, int i6) {
        ChildItemsLifecycleController(lazyChildItems, i, i2, function1, i3, i4, composer, RecomposeScopeImplKt.updateChangedFlags(i5 | 1));
        return Unit.INSTANCE;
    }

    static final Unit ChildItemsLifecycleController$lambda$6(LazyChildItems lazyChildItems, LazyListState lazyListState, Function1 function1, int i, int i2, int i3, int i4, Composer composer, int i5) {
        ChildItemsLifecycleController(lazyChildItems, lazyListState, function1, i, i2, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
        return Unit.INSTANCE;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <C> void ChildItemsLifecycleController(final com.arkivanov.decompose.router.items.LazyChildItems<C, ?> r13, final androidx.compose.foundation.lazy.LazyListState r14, final kotlin.jvm.functions.Function1<? super java.lang.Integer, java.lang.Integer> r15, int r16, int r17, androidx.compose.runtime.Composer r18, final int r19, final int r20) {
        /*
            Method dump skipped, instructions count: 341
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arkivanov.decompose.extensions.compose.lazyitems.ChildItemsLifecycleControllerKt.ChildItemsLifecycleController(com.arkivanov.decompose.router.items.LazyChildItems, androidx.compose.foundation.lazy.LazyListState, kotlin.jvm.functions.Function1, int, int, androidx.compose.runtime.Composer, int, int):void");
    }

    static final int ChildItemsLifecycleController$lambda$1$lambda$0(LazyListState lazyListState) {
        LazyListItemInfo lazyListItemInfo = (LazyListItemInfo) CollectionsKt.firstOrNull((List<? extends Object>) lazyListState.getLayoutInfo().getVisibleItemsInfo());
        if (lazyListItemInfo != null) {
            return lazyListItemInfo.getIndex();
        }
        return -1;
    }

    static final int ChildItemsLifecycleController$lambda$4$lambda$3(LazyListState lazyListState) {
        LazyListItemInfo lazyListItemInfo = (LazyListItemInfo) CollectionsKt.lastOrNull((List<? extends Object>) lazyListState.getLayoutInfo().getVisibleItemsInfo());
        if (lazyListItemInfo != null) {
            return lazyListItemInfo.getIndex();
        }
        return -1;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <C> void ChildItemsLifecycleController(final com.arkivanov.decompose.router.items.LazyChildItems<C, ?> r13, final androidx.compose.foundation.lazy.grid.LazyGridState r14, final kotlin.jvm.functions.Function1<? super java.lang.Integer, java.lang.Integer> r15, int r16, int r17, androidx.compose.runtime.Composer r18, final int r19, final int r20) {
        /*
            Method dump skipped, instructions count: 341
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arkivanov.decompose.extensions.compose.lazyitems.ChildItemsLifecycleControllerKt.ChildItemsLifecycleController(com.arkivanov.decompose.router.items.LazyChildItems, androidx.compose.foundation.lazy.grid.LazyGridState, kotlin.jvm.functions.Function1, int, int, androidx.compose.runtime.Composer, int, int):void");
    }

    static final int ChildItemsLifecycleController$lambda$8$lambda$7(LazyGridState lazyGridState) {
        LazyGridItemInfo lazyGridItemInfo = (LazyGridItemInfo) CollectionsKt.firstOrNull((List<? extends Object>) lazyGridState.getLayoutInfo().getVisibleItemsInfo());
        if (lazyGridItemInfo != null) {
            return lazyGridItemInfo.getIndex();
        }
        return -1;
    }

    static final int ChildItemsLifecycleController$lambda$11$lambda$10(LazyGridState lazyGridState) {
        LazyGridItemInfo lazyGridItemInfo = (LazyGridItemInfo) CollectionsKt.lastOrNull((List<? extends Object>) lazyGridState.getLayoutInfo().getVisibleItemsInfo());
        if (lazyGridItemInfo != null) {
            return lazyGridItemInfo.getIndex();
        }
        return -1;
    }

    private static final <C> void ChildItemsLifecycleController(final LazyChildItems<C, ?> lazyChildItems, final int i, final int i2, final Function1<? super Integer, Integer> function1, final int i3, final int i4, Composer composer, final int i5) {
        int i6;
        int i7;
        Object[] objArr;
        Composer startRestartGroup = composer.startRestartGroup(1866700498);
        if ((i5 & 6) == 0) {
            i6 = (startRestartGroup.changedInstance(lazyChildItems) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= startRestartGroup.changed(i) ? 32 : 16;
        }
        if ((i5 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i6 |= startRestartGroup.changed(i2) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i6 |= startRestartGroup.changedInstance(function1) ? 2048 : 1024;
        }
        if ((i5 & 24576) == 0) {
            i6 |= startRestartGroup.changed(i3) ? 16384 : 8192;
        }
        if ((196608 & i5) == 0) {
            i6 |= startRestartGroup.changed(i4) ? 131072 : 65536;
        }
        if ((74899 & i6) != 74898 || !startRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1866700498, i6, -1, "com.arkivanov.decompose.extensions.compose.lazyitems.ChildItemsLifecycleController (ChildItemsLifecycleController.kt:117)");
            }
            final List<C> items = ChildItemsLifecycleController$lambda$14(SubscribeAsStateKt.subscribeAsState(lazyChildItems, null, startRestartGroup, i6 & 14, 1)).getItems();
            final State rememberUpdatedState = SnapshotStateKt.rememberUpdatedState(function1, startRestartGroup, (i6 >> 9) & 14);
            int i8 = i6;
            Object[] objArr2 = {lazyChildItems, items, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)};
            startRestartGroup.startReplaceGroup(-1523929812);
            boolean changedInstance = startRestartGroup.changedInstance(lazyChildItems) | ((57344 & i8) == 16384) | ((458752 & i8) == 131072) | ((i8 & 112) == 32) | ((i8 & 896) == 256) | startRestartGroup.changedInstance(items) | startRestartGroup.changed(rememberUpdatedState);
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue == Composer.Companion.getEmpty()) {
                i7 = 0;
                objArr = objArr2;
                Function1 function12 = new Function1() {
                    @Override
                    public final Object invoke(Object obj) {
                        return ChildItemsLifecycleControllerKt.ChildItemsLifecycleController$lambda$20$lambda$19(LazyChildItems.this, i3, i4, i, i2, items, rememberUpdatedState, (DisposableEffectScope) obj);
                    }
                };
                startRestartGroup.updateRememberedValue(function12);
                rememberedValue = function12;
            } else {
                objArr = objArr2;
                i7 = 0;
            }
            startRestartGroup.endReplaceGroup();
            EffectsKt.DisposableEffect(objArr, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) rememberedValue, startRestartGroup, i7);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() {
                @Override
                public final Object invoke(Object obj, Object obj2) {
                    return ChildItemsLifecycleControllerKt.ChildItemsLifecycleController$lambda$21(LazyChildItems.this, i, i2, function1, i3, i4, i5, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final DisposableEffectResult ChildItemsLifecycleController$lambda$20$lambda$19(LazyChildItems lazyChildItems, final int i, final int i2, final int i3, final int i4, final List list, final State state, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        lazyChildItems.navigate(new Function1<Items<C>, Items<C>>() {
            @Override
            public Object invoke(Object obj) {
                return invoke((Items) ((Items) obj));
            }

            public final Items<C> invoke(Items<C> it) {
                int coerceAtLeast;
                int coerceAtLeast2;
                Function1 ChildItemsLifecycleController$lambda$15;
                Intrinsics.checkNotNullParameter(it, "it");
                it.getActiveItems();
                Map createMapBuilder = MapsKt.createMapBuilder();
                int i5 = i;
                if (i5 >= 0 && i2 >= 0 && (coerceAtLeast = i5 - RangesKt.coerceAtLeast(i3, 0)) <= (coerceAtLeast2 = i2 + RangesKt.coerceAtLeast(i4, 0))) {
                    while (true) {
                        List list2 = list;
                        ChildItemsLifecycleController$lambda$15 = ChildItemsLifecycleControllerKt.ChildItemsLifecycleController$lambda$15(state);
                        Object orNull = CollectionsKt.getOrNull(list2, ((Number) ChildItemsLifecycleController$lambda$15.invoke(Integer.valueOf(coerceAtLeast))).intValue());
                        if (orNull != null) {
                            createMapBuilder.put(orNull, (i > coerceAtLeast || coerceAtLeast > i2) ? Items.ActiveLifecycleState.CREATED : Items.ActiveLifecycleState.RESUMED);
                        }
                        if (coerceAtLeast == coerceAtLeast2) {
                            break;
                        }
                        coerceAtLeast++;
                    }
                }
                return Items.copy$default(it, null, MapsKt.build(createMapBuilder), 1, null);
            }
        }, new Function2<Items<C>, Items<C>, Unit>() {
            public final void invoke(Items<C> newItems, Items<C> oldItems) {
                Intrinsics.checkNotNullParameter(newItems, "newItems");
                Intrinsics.checkNotNullParameter(oldItems, "oldItems");
            }

            @Override
            public Unit invoke(Object obj, Object obj2) {
                invoke((Items) ((Items) obj), (Items) ((Items) obj2));
                return Unit.INSTANCE;
            }
        });
        return new DisposableEffectResult() {
            @Override
            public void dispose() {
            }
        };
    }

    private static final int ChildItemsLifecycleController$lambda$2(State<Integer> state) {
        return state.getValue().intValue();
    }

    private static final int ChildItemsLifecycleController$lambda$5(State<Integer> state) {
        return state.getValue().intValue();
    }

    private static final int ChildItemsLifecycleController$lambda$9(State<Integer> state) {
        return state.getValue().intValue();
    }

    private static final int ChildItemsLifecycleController$lambda$12(State<Integer> state) {
        return state.getValue().intValue();
    }

    private static final <C> ChildItems<C, Object> ChildItemsLifecycleController$lambda$14(State<? extends ChildItems<C, ? extends Object>> state) {
        return state.getValue();
    }

    public static final Function1<Integer, Integer> ChildItemsLifecycleController$lambda$15(State<? extends Function1<? super Integer, Integer>> state) {
        return (Function1) state.getValue();
    }
}

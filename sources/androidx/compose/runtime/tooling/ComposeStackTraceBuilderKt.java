package androidx.compose.runtime.tooling;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionContext;
import androidx.compose.runtime.GapComposer;
import androidx.compose.runtime.RememberObserver;
import androidx.compose.runtime.RememberObserverHolder;
import androidx.compose.runtime.composer.gapbuffer.GapAnchor;
import androidx.compose.runtime.composer.gapbuffer.SlotReader;
import androidx.compose.runtime.composer.gapbuffer.SlotTable;
import androidx.compose.runtime.composer.gapbuffer.SlotWriter;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000L\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a9\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0000¢\u0006\u0002\u0010\t\u001a\u0012\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\nH\u0000\u001a$\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0000\u001a3\u0010\f\u001a\u0004\u0018\u00010\r*\u00020\u000e2#\u0010\u000f\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0005¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00140\u0010H\u0000\u001a\u001b\u0010\u0015\u001a\u0004\u0018\u00010\u0007*\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0017H\u0000¢\u0006\u0002\u0010\u0018¨\u0006\u0019"}, d2 = {"buildTrace", "", "Landroidx/compose/runtime/tooling/ComposeStackTraceFrame;", "Landroidx/compose/runtime/composer/gapbuffer/SlotWriter;", "child", "", "group", "", "parent", "(Landroidx/compose/runtime/composer/gapbuffer/SlotWriter;Ljava/lang/Object;ILjava/lang/Integer;)Ljava/util/List;", "Landroidx/compose/runtime/composer/gapbuffer/SlotReader;", "traceForGroup", "findLocation", "Landroidx/compose/runtime/tooling/ObjectLocation;", "Landroidx/compose/runtime/composer/gapbuffer/SlotTable;", "filter", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "value", "", "findSubcompositionContextGroup", "context", "Landroidx/compose/runtime/CompositionContext;", "(Landroidx/compose/runtime/composer/gapbuffer/SlotTable;Landroidx/compose/runtime/CompositionContext;)Ljava/lang/Integer;", "runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ComposeStackTraceBuilderKt {
    public static List buildTrace$default(SlotWriter slotWriter, Object obj, int i, Integer num, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            obj = null;
        }
        if ((i2 & 2) != 0) {
            i = slotWriter.getCurrentGroup();
        }
        if ((i2 & 4) != 0) {
            num = null;
        }
        return buildTrace(slotWriter, obj, i, num);
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.List<androidx.compose.runtime.tooling.ComposeStackTraceFrame> buildTrace(androidx.compose.runtime.composer.gapbuffer.SlotWriter r5, java.lang.Object r6, int r7, java.lang.Integer r8) {
        /*
            boolean r0 = r5.getClosed()
            if (r0 != 0) goto L7e
            int r0 = r5.getSize$runtime()
            if (r0 == 0) goto L7e
            androidx.compose.runtime.tooling.WriterTraceBuilder r0 = new androidx.compose.runtime.tooling.WriterTraceBuilder
            r0.<init>(r5)
            if (r8 == 0) goto L18
            int r8 = r8.intValue()
            goto L27
        L18:
            int r8 = r5.getParent()
            if (r8 >= 0) goto L23
            int r8 = r5.parent(r7)
            goto L27
        L23:
            int r8 = r5.getParent()
        L27:
            if (r6 != 0) goto L31
            int r6 = r5.groupSlotIndex(r7)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
        L31:
            boolean r1 = r5.isValid(r7)
            if (r1 == 0) goto L3c
            int r1 = r5.groupKey(r7)
            goto L49
        L3c:
            if (r8 < 0) goto L43
            int r7 = r5.parent(r8)
            goto L44
        L43:
            r7 = r8
        L44:
            int r1 = r5.groupKey(r8)
            goto L73
        L49:
            if (r7 < 0) goto L79
            boolean r2 = r5.hasObjectKey(r7)
            if (r2 == 0) goto L56
            java.lang.Object r2 = r5.groupObjectKey(r7)
            goto L5c
        L56:
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
        L5c:
            androidx.compose.runtime.composer.gapbuffer.GapGroupSourceInformation r3 = r5.sourceInformationOf$runtime(r7)
            androidx.compose.runtime.composer.GroupSourceInformation r3 = (androidx.compose.runtime.composer.GroupSourceInformation) r3
            r0.processEdge(r1, r2, r3, r6)
            androidx.compose.runtime.composer.gapbuffer.GapAnchor r6 = r5.anchor(r7)
            if (r8 < 0) goto L77
            int r7 = r5.parent(r8)
            int r1 = r5.groupKey(r8)
        L73:
            r4 = r8
            r8 = r7
            r7 = r4
            goto L49
        L77:
            r7 = r8
            goto L49
        L79:
            java.util.List r5 = r0.trace()
            return r5
        L7e:
            java.util.List r5 = kotlin.collections.CollectionsKt.emptyList()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.tooling.ComposeStackTraceBuilderKt.buildTrace(androidx.compose.runtime.composer.gapbuffer.SlotWriter, java.lang.Object, int, java.lang.Integer):java.util.List");
    }

    public static final List<ComposeStackTraceFrame> buildTrace(SlotReader slotReader) {
        Object empty;
        if (!slotReader.getClosed() && slotReader.getSize() != 0) {
            ReaderTraceBuilder readerTraceBuilder = new ReaderTraceBuilder(slotReader);
            int parent = slotReader.getParent();
            Object valueOf = Integer.valueOf(slotReader.getSlot());
            while (parent >= 0) {
                if (slotReader.hasObjectKey(parent)) {
                    empty = slotReader.groupObjectKey(parent);
                } else {
                    empty = Composer.Companion.getEmpty();
                }
                readerTraceBuilder.processEdge(slotReader.groupKey(parent), empty, slotReader.getTable$runtime().sourceInformationOf(parent), valueOf);
                valueOf = slotReader.anchor(parent);
                parent = slotReader.parent(parent);
            }
            return readerTraceBuilder.trace();
        }
        return CollectionsKt.emptyList();
    }

    public static final List<ComposeStackTraceFrame> traceForGroup(SlotReader slotReader, int i, Object obj) {
        Object empty;
        ReaderTraceBuilder readerTraceBuilder = new ReaderTraceBuilder(slotReader);
        int parent = slotReader.parent(i);
        GapAnchor anchor = slotReader.anchor(i);
        while (i >= 0) {
            if (slotReader.hasObjectKey(i)) {
                empty = slotReader.groupObjectKey(i);
            } else {
                empty = Composer.Companion.getEmpty();
            }
            readerTraceBuilder.processEdge(slotReader.groupKey(i), empty, slotReader.getTable$runtime().sourceInformationOf(i), obj);
            if (parent >= 0) {
                GapAnchor gapAnchor = anchor;
                anchor = slotReader.anchor(parent);
                i = parent;
                parent = slotReader.parent(parent);
                obj = gapAnchor;
            } else {
                i = parent;
                obj = anchor;
            }
        }
        return readerTraceBuilder.trace();
    }

    private static final Integer findSubcompositionContextGroup$lambda$0$scanGroup(SlotReader slotReader, CompositionContext compositionContext, int i, int i2) {
        Integer findSubcompositionContextGroup$lambda$0$scanGroup;
        while (true) {
            if (i >= i2) {
                return null;
            }
            int groupSize = slotReader.groupSize(i) + i;
            if (slotReader.hasMark(i) && slotReader.groupKey(i) == 206 && Intrinsics.areEqual(slotReader.groupObjectKey(i), ComposerKt.getReference())) {
                Object groupGet = slotReader.groupGet(i, 0);
                RememberObserverHolder rememberObserverHolder = groupGet instanceof RememberObserverHolder ? (RememberObserverHolder) groupGet : null;
                RememberObserver wrapped = rememberObserverHolder != null ? rememberObserverHolder.getWrapped() : null;
                GapComposer.CompositionContextHolder compositionContextHolder = wrapped instanceof GapComposer.CompositionContextHolder ? wrapped : null;
                if (compositionContextHolder != null && Intrinsics.areEqual(compositionContextHolder.getRef(), compositionContext)) {
                    return Integer.valueOf(i);
                }
            }
            if (slotReader.containsMark(i) && (findSubcompositionContextGroup$lambda$0$scanGroup = findSubcompositionContextGroup$lambda$0$scanGroup(slotReader, compositionContext, i + 1, groupSize)) != null) {
                return Integer.valueOf(findSubcompositionContextGroup$lambda$0$scanGroup.intValue());
            }
            i = groupSize;
        }
    }

    public static final ObjectLocation findLocation(SlotTable slotTable, Function1<Object, Boolean> function1) {
        SlotReader openReader = slotTable.openReader();
        for (int i = 0; i < slotTable.getGroupsSize(); i++) {
            try {
                if (openReader.isNode(i) && function1.invoke(openReader.node(i)).booleanValue()) {
                    return new ObjectLocation(i, null);
                }
                int slotSize = openReader.slotSize(i);
                for (int i2 = 0; i2 < slotSize; i2++) {
                    if (function1.invoke(openReader.groupGet(i, i2)).booleanValue()) {
                        return new ObjectLocation(i, Integer.valueOf(i2));
                    }
                }
            } finally {
                openReader.close();
            }
        }
        Unit unit = Unit.INSTANCE;
        return null;
    }

    public static final Integer findSubcompositionContextGroup(SlotTable slotTable, CompositionContext compositionContext) {
        SlotReader openReader = slotTable.openReader();
        try {
            return findSubcompositionContextGroup$lambda$0$scanGroup(openReader, compositionContext, 0, openReader.getSize());
        } finally {
            openReader.close();
        }
    }
}

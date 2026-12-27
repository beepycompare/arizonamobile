package androidx.navigation.compose;

import androidx.activity.BackEventCompat;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.navigation.NavBackStackEntry;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0010\u0010\u0002\u001a\f\u0012\b\u0012\u00060\u0004j\u0002`\u00050\u0003H\n"}, d2 = {"<anonymous>", "", "backEvent", "Lkotlinx/coroutines/flow/Flow;", "Landroidx/activity/BackEventCompat;", "Landroidx/navigation/compose/internal/BackEventCompat;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "androidx.navigation.compose.NavHostKt$NavHost$25$1", f = "NavHost.kt", i = {1}, l = {524, 534}, m = "invokeSuspend", n = {"currentBackStackEntry"}, s = {"L$0"})
final class NavHostKt$NavHost$25$1 extends SuspendLambda implements Function2<Flow<? extends BackEventCompat>, Continuation<? super Unit>, Object> {
    final ComposeNavigator $composeNavigator;
    final State<List<NavBackStackEntry>> $currentBackStack$delegate;
    final MutableState<Boolean> $inPredictiveBack$delegate;
    final MutableFloatState $progress$delegate;
    Object L$0;
    int label;

    NavHostKt$NavHost$25$1(ComposeNavigator composeNavigator, State<? extends List<NavBackStackEntry>> state, MutableFloatState mutableFloatState, MutableState<Boolean> mutableState, Continuation<? super NavHostKt$NavHost$25$1> continuation) {
        super(2, continuation);
        this.$composeNavigator = composeNavigator;
        this.$currentBackStack$delegate = state;
        this.$progress$delegate = mutableFloatState;
        this.$inPredictiveBack$delegate = mutableState;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        NavHostKt$NavHost$25$1 navHostKt$NavHost$25$1 = new NavHostKt$NavHost$25$1(this.$composeNavigator, this.$currentBackStack$delegate, this.$progress$delegate, this.$inPredictiveBack$delegate, continuation);
        navHostKt$NavHost$25$1.L$0 = obj;
        return navHostKt$NavHost$25$1;
    }

    @Override
    public Object invoke(Flow<? extends BackEventCompat> flow, Continuation<? super Unit> continuation) {
        return invoke2((Flow<BackEventCompat>) flow, continuation);
    }

    public final Object invoke2(Flow<BackEventCompat> flow, Continuation<? super Unit> continuation) {
        return ((NavHostKt$NavHost$25$1) create(flow, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 1
            r3 = 0
            r4 = 2
            if (r1 == 0) goto L27
            if (r1 == r2) goto L23
            if (r1 != r4) goto L1b
            java.lang.Object r0 = r7.L$0
            androidx.navigation.NavBackStackEntry r0 = (androidx.navigation.NavBackStackEntry) r0
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L18
            goto L9a
        L18:
            r8 = move-exception
            goto La7
        L1b:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L23:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L4a
        L27:
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.Object r8 = r7.L$0
            kotlinx.coroutines.flow.Flow r8 = (kotlinx.coroutines.flow.Flow) r8
            androidx.compose.runtime.State<java.util.List<androidx.navigation.NavBackStackEntry>> r1 = r7.$currentBackStack$delegate
            java.util.List r1 = androidx.navigation.compose.NavHostKt.access$NavHost$lambda$38(r1)
            int r1 = r1.size()
            if (r1 >= r4) goto L4d
            androidx.navigation.compose.NavHostKt$NavHost$25$1$1<T> r1 = new kotlinx.coroutines.flow.FlowCollector() {
                static {
                    /*
                        androidx.navigation.compose.NavHostKt$NavHost$25$1$1 r0 = new androidx.navigation.compose.NavHostKt$NavHost$25$1$1
                        r0.<init>()

                        // error: 0x0005: SPUT  (r0 I:androidx.navigation.compose.NavHostKt$NavHost$25$1$1<T>) androidx.navigation.compose.NavHostKt$NavHost$25$1.1.INSTANCE androidx.navigation.compose.NavHostKt$NavHost$25$1$1
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.compose.NavHostKt$NavHost$25$1.AnonymousClass1.<clinit>():void");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.compose.NavHostKt$NavHost$25$1.AnonymousClass1.<init>():void");
                }

                public final java.lang.Object emit(androidx.activity.BackEventCompat r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    /*
                        r0 = this;
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.compose.NavHostKt$NavHost$25$1.AnonymousClass1.emit(androidx.activity.BackEventCompat, kotlin.coroutines.Continuation):java.lang.Object");
                }

                @Override
                public java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                    /*
                        r0 = this;
                        androidx.activity.BackEventCompat r1 = (androidx.activity.BackEventCompat) r1
                        java.lang.Object r0 = r0.emit(r1, r2)
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.compose.NavHostKt$NavHost$25$1.AnonymousClass1.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }
            kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
            r3 = r7
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            r7.label = r2
            java.lang.Object r7 = r8.collect(r1, r3)
            if (r7 != r0) goto L4a
            goto L98
        L4a:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L4d:
            androidx.compose.runtime.MutableFloatState r1 = r7.$progress$delegate
            r2 = 0
            androidx.navigation.compose.NavHostKt.access$NavHost$lambda$41(r1, r2)
            androidx.compose.runtime.State<java.util.List<androidx.navigation.NavBackStackEntry>> r1 = r7.$currentBackStack$delegate
            java.util.List r1 = androidx.navigation.compose.NavHostKt.access$NavHost$lambda$38(r1)
            java.lang.Object r1 = kotlin.collections.CollectionsKt.last(r1)
            androidx.navigation.NavBackStackEntry r1 = (androidx.navigation.NavBackStackEntry) r1
            androidx.navigation.compose.ComposeNavigator r2 = r7.$composeNavigator
            r2.prepareForTransition(r1)
            androidx.compose.runtime.State<java.util.List<androidx.navigation.NavBackStackEntry>> r2 = r7.$currentBackStack$delegate
            java.util.List r2 = androidx.navigation.compose.NavHostKt.access$NavHost$lambda$38(r2)
            androidx.compose.runtime.State<java.util.List<androidx.navigation.NavBackStackEntry>> r5 = r7.$currentBackStack$delegate
            java.util.List r5 = androidx.navigation.compose.NavHostKt.access$NavHost$lambda$38(r5)
            int r5 = r5.size()
            int r5 = r5 - r4
            java.lang.Object r2 = r2.get(r5)
            androidx.navigation.NavBackStackEntry r2 = (androidx.navigation.NavBackStackEntry) r2
            androidx.navigation.compose.ComposeNavigator r5 = r7.$composeNavigator
            r5.prepareForTransition(r2)
            androidx.navigation.compose.NavHostKt$NavHost$25$1$2 r2 = new androidx.navigation.compose.NavHostKt$NavHost$25$1$2     // Catch: java.lang.Throwable -> L18
            androidx.compose.runtime.MutableState<java.lang.Boolean> r5 = r7.$inPredictiveBack$delegate     // Catch: java.lang.Throwable -> L18
            androidx.compose.runtime.MutableFloatState r6 = r7.$progress$delegate     // Catch: java.lang.Throwable -> L18
            r2.<init>()     // Catch: java.lang.Throwable -> L18
            kotlinx.coroutines.flow.FlowCollector r2 = (kotlinx.coroutines.flow.FlowCollector) r2     // Catch: java.lang.Throwable -> L18
            r5 = r7
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5     // Catch: java.lang.Throwable -> L18
            r7.L$0 = r1     // Catch: java.lang.Throwable -> L18
            r7.label = r4     // Catch: java.lang.Throwable -> L18
            java.lang.Object r8 = r8.collect(r2, r5)     // Catch: java.lang.Throwable -> L18
            if (r8 != r0) goto L99
        L98:
            return r0
        L99:
            r0 = r1
        L9a:
            androidx.navigation.compose.ComposeNavigator r8 = r7.$composeNavigator     // Catch: java.lang.Throwable -> L18
            r8.popBackStack(r0, r3)     // Catch: java.lang.Throwable -> L18
            androidx.compose.runtime.MutableState<java.lang.Boolean> r7 = r7.$inPredictiveBack$delegate
            androidx.navigation.compose.NavHostKt.access$NavHost$lambda$44(r7, r3)
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        La7:
            androidx.compose.runtime.MutableState<java.lang.Boolean> r7 = r7.$inPredictiveBack$delegate
            androidx.navigation.compose.NavHostKt.access$NavHost$lambda$44(r7, r3)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.compose.NavHostKt$NavHost$25$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

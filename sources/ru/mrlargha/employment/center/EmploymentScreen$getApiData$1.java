package ru.mrlargha.employment.center;

import androidx.appcompat.app.AppCompatDelegate;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "ru.mrlargha.employment.center.EmploymentScreen$getApiData$1", f = "EmploymentScreen.kt", i = {1, 1}, l = {106, AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY}, m = "invokeSuspend", n = {"data", "list1"}, nl = {107, 113}, s = {"L$0", "L$1"}, v = 2)
final class EmploymentScreen$getApiData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    int label;
    final EmploymentScreen this$0;

    EmploymentScreen$getApiData$1(EmploymentScreen employmentScreen, Continuation<? super EmploymentScreen$getApiData$1> continuation) {
        super(2, continuation);
        this.this$0 = employmentScreen;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EmploymentScreen$getApiData$1(this.this$0, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((EmploymentScreen$getApiData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L27
            if (r1 == r3) goto L23
            if (r1 != r2) goto L1b
            java.lang.Object r0 = r7.L$1
            java.util.List r0 = (java.util.List) r0
            java.lang.Object r7 = r7.L$0
            java.util.List r7 = (java.util.List) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L92
        L1b:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L23:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L3c
        L27:
            kotlin.ResultKt.throwOnFailure(r8)
            ru.mrlargha.employment.center.EmploymentScreen r8 = r7.this$0
            ru.mrlargha.employment.center.EmploymentApi r8 = ru.mrlargha.employment.center.EmploymentScreen.access$getApi$p(r8)
            r1 = r7
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r7.label = r3
            java.lang.Object r8 = r8.getAll(r1)
            if (r8 != r0) goto L3c
            goto L91
        L3c:
            java.util.List r8 = (java.util.List) r8
            ru.mrlargha.employment.center.EmploymentScreen r1 = r7.this$0
            ru.mrlargha.employment.center.EmploymentScreen.access$setApiData$p(r1, r8)
            r1 = r8
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Collection r3 = (java.util.Collection) r3
            java.util.Iterator r1 = r1.iterator()
        L51:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L68
            java.lang.Object r4 = r1.next()
            r5 = r4
            ru.mrlargha.employment.center.Job r5 = (ru.mrlargha.employment.center.Job) r5
            int r5 = r5.getType()
            if (r5 != 0) goto L51
            r3.add(r4)
            goto L51
        L68:
            java.util.List r3 = (java.util.List) r3
            kotlinx.coroutines.MainCoroutineDispatcher r1 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r1 = (kotlin.coroutines.CoroutineContext) r1
            ru.mrlargha.employment.center.EmploymentScreen$getApiData$1$1 r4 = new ru.mrlargha.employment.center.EmploymentScreen$getApiData$1$1
            ru.mrlargha.employment.center.EmploymentScreen r5 = r7.this$0
            r6 = 0
            r4.<init>(r5, r3, r6)
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r5 = r7
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r7.L$0 = r8
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r3)
            r7.L$1 = r8
            r7.label = r2
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r1, r4, r5)
            if (r7 != r0) goto L92
        L91:
            return r0
        L92:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.employment.center.EmploymentScreen$getApiData$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
    @DebugMetadata(c = "ru.mrlargha.employment.center.EmploymentScreen$getApiData$1$1", f = "EmploymentScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final List<Job> $list1;
        int label;
        final EmploymentScreen this$0;

        AnonymousClass1(EmploymentScreen employmentScreen, List<Job> list, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = employmentScreen;
            this.$list1 = list;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$list1, continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            JobsAdapter jobsAdapter;
            JobsAdapter jobsAdapter2;
            JobsAdapter jobsAdapter3;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                jobsAdapter = this.this$0.jobsAdapter;
                jobsAdapter.addAllItems(this.$list1);
                jobsAdapter2 = this.this$0.jobsAdapter;
                jobsAdapter3 = this.this$0.jobsAdapter;
                jobsAdapter2.select(jobsAdapter3.getSelected(), new Function1() {
                    @Override
                    public final Object invoke(Object obj2) {
                        Unit unit;
                        ((Integer) obj2).intValue();
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                });
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}

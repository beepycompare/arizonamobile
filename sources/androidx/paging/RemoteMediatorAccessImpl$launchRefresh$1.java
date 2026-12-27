package androidx.paging;

import androidx.paging.AccessorState;
import androidx.paging.LoadState;
import androidx.paging.RemoteMediator;
import androidx.paging.RemoteMediatorAccessImpl$launchRefresh$1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "androidx.paging.RemoteMediatorAccessImpl$launchRefresh$1", f = "RemoteMediatorAccessor.kt", i = {0}, l = {288}, m = "invokeSuspend", n = {"launchAppendPrepend"}, s = {"L$0"}, v = 1)
final class RemoteMediatorAccessImpl$launchRefresh$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final RemoteMediatorAccessImpl<Key, Value> this$0;

    RemoteMediatorAccessImpl$launchRefresh$1(RemoteMediatorAccessImpl<Key, Value> remoteMediatorAccessImpl, Continuation<? super RemoteMediatorAccessImpl$launchRefresh$1> continuation) {
        super(2, continuation);
        this.this$0 = remoteMediatorAccessImpl;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RemoteMediatorAccessImpl$launchRefresh$1(this.this$0, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RemoteMediatorAccessImpl$launchRefresh$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        SingleRunner singleRunner;
        Ref.BooleanRef booleanRef;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
            singleRunner = ((RemoteMediatorAccessImpl) this.this$0).isolationRunner;
            this.L$0 = booleanRef2;
            this.label = 1;
            if (singleRunner.runInIsolation(2, new AnonymousClass1(this.this$0, booleanRef2, null), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            booleanRef = booleanRef2;
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            booleanRef = (Ref.BooleanRef) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        if (booleanRef.element) {
            this.this$0.launchBoundary();
        }
        return Unit.INSTANCE;
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.paging.RemoteMediatorAccessImpl$launchRefresh$1$1", f = "RemoteMediatorAccessor.kt", i = {}, l = {291}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final Ref.BooleanRef $launchAppendPrepend;
        Object L$0;
        Object L$1;
        int label;
        final RemoteMediatorAccessImpl<Key, Value> this$0;

        AnonymousClass1(RemoteMediatorAccessImpl<Key, Value> remoteMediatorAccessImpl, Ref.BooleanRef booleanRef, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.this$0 = remoteMediatorAccessImpl;
            this.$launchAppendPrepend = booleanRef;
        }

        @Override
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$launchAppendPrepend, continuation);
        }

        @Override
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            AccessorStateHolder accessorStateHolder;
            RemoteMediator remoteMediator;
            RemoteMediatorAccessImpl remoteMediatorAccessImpl;
            Ref.BooleanRef booleanRef;
            AccessorStateHolder accessorStateHolder2;
            boolean booleanValue;
            AccessorStateHolder accessorStateHolder3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                accessorStateHolder = ((RemoteMediatorAccessImpl) this.this$0).accessorState;
                PagingState pagingState = (PagingState) accessorStateHolder.use(new Function1() {
                    @Override
                    public final Object invoke(Object obj2) {
                        PagingState pendingRefresh;
                        pendingRefresh = ((AccessorState) obj2).getPendingRefresh();
                        return pendingRefresh;
                    }
                });
                if (pagingState != null) {
                    RemoteMediatorAccessImpl remoteMediatorAccessImpl2 = this.this$0;
                    Ref.BooleanRef booleanRef2 = this.$launchAppendPrepend;
                    remoteMediator = remoteMediatorAccessImpl2.remoteMediator;
                    LoadType loadType = LoadType.REFRESH;
                    this.L$0 = remoteMediatorAccessImpl2;
                    this.L$1 = booleanRef2;
                    this.label = 1;
                    obj = remoteMediator.load(loadType, pagingState, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    remoteMediatorAccessImpl = remoteMediatorAccessImpl2;
                    booleanRef = booleanRef2;
                }
                return Unit.INSTANCE;
            } else if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            } else {
                booleanRef = (Ref.BooleanRef) this.L$1;
                remoteMediatorAccessImpl = (RemoteMediatorAccessImpl) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            final RemoteMediator.MediatorResult mediatorResult = (RemoteMediator.MediatorResult) obj;
            if (mediatorResult instanceof RemoteMediator.MediatorResult.Success) {
                accessorStateHolder3 = remoteMediatorAccessImpl.accessorState;
                booleanValue = ((Boolean) accessorStateHolder3.use(new Function1() {
                    @Override
                    public final Object invoke(Object obj2) {
                        boolean invokeSuspend$lambda$1$0;
                        invokeSuspend$lambda$1$0 = RemoteMediatorAccessImpl$launchRefresh$1.AnonymousClass1.invokeSuspend$lambda$1$0(RemoteMediator.MediatorResult.this, (AccessorState) obj2);
                        return Boolean.valueOf(invokeSuspend$lambda$1$0);
                    }
                })).booleanValue();
            } else if (mediatorResult instanceof RemoteMediator.MediatorResult.Error) {
                accessorStateHolder2 = remoteMediatorAccessImpl.accessorState;
                booleanValue = ((Boolean) accessorStateHolder2.use(new Function1() {
                    @Override
                    public final Object invoke(Object obj2) {
                        boolean invokeSuspend$lambda$1$1;
                        invokeSuspend$lambda$1$1 = RemoteMediatorAccessImpl$launchRefresh$1.AnonymousClass1.invokeSuspend$lambda$1$1(RemoteMediator.MediatorResult.this, (AccessorState) obj2);
                        return Boolean.valueOf(invokeSuspend$lambda$1$1);
                    }
                })).booleanValue();
            } else {
                throw new NoWhenBranchMatchedException();
            }
            booleanRef.element = booleanValue;
            return Unit.INSTANCE;
        }

        public static final boolean invokeSuspend$lambda$1$0(RemoteMediator.MediatorResult mediatorResult, AccessorState accessorState) {
            accessorState.clearPendingRequest(LoadType.REFRESH);
            if (((RemoteMediator.MediatorResult.Success) mediatorResult).endOfPaginationReached()) {
                accessorState.setBlockState(LoadType.REFRESH, AccessorState.BlockState.COMPLETED);
                accessorState.setBlockState(LoadType.PREPEND, AccessorState.BlockState.COMPLETED);
                accessorState.setBlockState(LoadType.APPEND, AccessorState.BlockState.COMPLETED);
                accessorState.clearPendingRequests();
            } else {
                accessorState.setBlockState(LoadType.PREPEND, AccessorState.BlockState.UNBLOCKED);
                accessorState.setBlockState(LoadType.APPEND, AccessorState.BlockState.UNBLOCKED);
            }
            accessorState.setError(LoadType.PREPEND, null);
            accessorState.setError(LoadType.APPEND, null);
            return accessorState.getPendingBoundary() != null;
        }

        public static final boolean invokeSuspend$lambda$1$1(RemoteMediator.MediatorResult mediatorResult, AccessorState accessorState) {
            accessorState.clearPendingRequest(LoadType.REFRESH);
            accessorState.setError(LoadType.REFRESH, new LoadState.Error(((RemoteMediator.MediatorResult.Error) mediatorResult).getThrowable()));
            return accessorState.getPendingBoundary() != null;
        }
    }
}

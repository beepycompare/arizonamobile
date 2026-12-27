package com.google.common.cache;

import com.google.common.base.Preconditions;
import java.util.concurrent.Executor;
@ElementTypesAreNonnullByDefault
public final class RemovalListeners {
    private RemovalListeners() {
    }

    public static <K, V> RemovalListener<K, V> asynchronous(final RemovalListener<K, V> listener, final Executor executor) {
        Preconditions.checkNotNull(listener);
        Preconditions.checkNotNull(executor);
        return new RemovalListener() {
            @Override
            public final void onRemoval(RemovalNotification removalNotification) {
                executor.execute(new Runnable() {
                    @Override
                    public final void run() {
                        RemovalListener.this.onRemoval(removalNotification);
                    }
                });
            }
        };
    }
}

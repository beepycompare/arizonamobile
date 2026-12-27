package com.miami.game.core.api.network;

import androidx.media3.container.MdtaMetadataEntry;
import com.google.android.gms.common.internal.ImagesContract;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import ru.mrlargha.commonui.elements.donate.presentation.views.DonateAuctionConfettiView;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.miami.game.core.api.network.NetworkDataSourceImpl", f = "NetworkDataSourceImpl.kt", i = {1, 1, 2, 2, 2}, l = {68, 73, MdtaMetadataEntry.TYPE_INDICATOR_UNSIGNED_INT64}, m = "getServersMobile", n = {ImagesContract.URL, "channel", ImagesContract.URL, "e", "channel"}, nl = {DonateAuctionConfettiView.PARTICLE_COUNT, 74, 72}, s = {"L$0", "I$0", "L$0", "L$1", "I$0"}, v = 2)
final class NetworkDataSourceImpl$getServersMobile$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    Object result;
    final NetworkDataSourceImpl this$0;

    NetworkDataSourceImpl$getServersMobile$1(NetworkDataSourceImpl networkDataSourceImpl, Continuation<? super NetworkDataSourceImpl$getServersMobile$1> continuation) {
        super(continuation);
        this.this$0 = networkDataSourceImpl;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getServersMobile(this);
    }
}

package com.arizonagames.feature.arizona.newyeargifts;

import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.http.GET;
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H§@b\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b¢\u0006\u0002\u0010\u0005¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsDictionaryApi;", "", "get", "", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsDictionaryDto;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lretrofit2/http/GET;", "value", "client/newyear-tree/get", "new-year-gifts"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface NewYearGiftsDictionaryApi {
    @GET("client/newyear-tree/get")
    Object get(Continuation<? super List<NewYearGiftsDictionaryDto>> continuation);
}

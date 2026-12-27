package com.airbnb.lottie.network;

import coil3.network.internal.UtilsKt;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
public class DefaultLottieNetworkFetcher implements LottieNetworkFetcher {
    @Override
    public LottieFetchResult fetchSync(String str) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setRequestMethod(UtilsKt.HTTP_METHOD_GET);
        httpURLConnection.connect();
        return new DefaultLottieFetchResult(httpURLConnection);
    }
}

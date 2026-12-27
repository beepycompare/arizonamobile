package io.appmetrica.analytics;
public interface DeferredDeeplinkListener {

    public enum Error {
        NOT_A_FIRST_LAUNCH("Deferred deeplink can be requested during first launch only."),
        PARSE_ERROR("Google Play referrer did not contain deferred deeplink."),
        NO_REFERRER("No referrer was found"),
        UNKNOWN("Unknown error");

        private final String f218a;

        Error(String str) {
            this.f218a = str;
        }

        public String getDescription() {
            return this.f218a;
        }
    }

    void onDeeplinkLoaded(String str);

    void onError(Error error, String str);
}

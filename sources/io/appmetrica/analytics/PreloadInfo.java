package io.appmetrica.analytics;

import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import java.util.HashMap;
import java.util.Map;
public class PreloadInfo {
    private final String f221a;
    private final Map b;

    public static class Builder {
        private final String f222a;
        private final HashMap b;

        Builder(String str, int i) {
            this(str);
        }

        public PreloadInfo build() {
            return new PreloadInfo(this, 0);
        }

        public Builder setAdditionalParams(String str, String str2) {
            if (str != null && str2 != null) {
                this.b.put(str, str2);
            }
            return this;
        }

        private Builder(String str) {
            this.f222a = str;
            this.b = new HashMap();
        }
    }

    PreloadInfo(Builder builder, int i) {
        this(builder);
    }

    public static Builder newBuilder(String str) {
        return new Builder(str, 0);
    }

    public Map<String, String> getAdditionalParams() {
        return this.b;
    }

    public String getTrackingId() {
        return this.f221a;
    }

    private PreloadInfo(Builder builder) {
        this.f221a = builder.f222a;
        this.b = CollectionUtils.unmodifiableMapCopy(builder.b);
    }
}

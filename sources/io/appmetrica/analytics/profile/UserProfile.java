package io.appmetrica.analytics.profile;

import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.impl.Ho;
import java.util.LinkedList;
import java.util.List;
public class UserProfile {
    private final List f1423a;

    public static class Builder {
        private final LinkedList f1424a;

        Builder(int i) {
            this();
        }

        public Builder apply(UserProfileUpdate<? extends Ho> userProfileUpdate) {
            this.f1424a.add(userProfileUpdate);
            return this;
        }

        public UserProfile build() {
            return new UserProfile(this.f1424a, 0);
        }

        private Builder() {
            this.f1424a = new LinkedList();
        }
    }

    UserProfile(LinkedList linkedList, int i) {
        this(linkedList);
    }

    public static Builder newBuilder() {
        return new Builder(0);
    }

    public List<UserProfileUpdate<? extends Ho>> getUserProfileUpdates() {
        return this.f1423a;
    }

    private UserProfile(LinkedList linkedList) {
        this.f1423a = CollectionUtils.unmodifiableListCopy(linkedList);
    }
}

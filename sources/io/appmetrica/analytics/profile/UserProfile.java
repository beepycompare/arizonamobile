package io.appmetrica.analytics.profile;

import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.impl.Ho;
import java.util.LinkedList;
import java.util.List;
public class UserProfile {
    private final List f1426a;

    public static class Builder {
        private final LinkedList f1427a;

        Builder(int i) {
            this();
        }

        public Builder apply(UserProfileUpdate<? extends Ho> userProfileUpdate) {
            this.f1427a.add(userProfileUpdate);
            return this;
        }

        public UserProfile build() {
            return new UserProfile(this.f1427a, 0);
        }

        private Builder() {
            this.f1427a = new LinkedList();
        }
    }

    UserProfile(LinkedList linkedList, int i) {
        this(linkedList);
    }

    public static Builder newBuilder() {
        return new Builder(0);
    }

    public List<UserProfileUpdate<? extends Ho>> getUserProfileUpdates() {
        return this.f1426a;
    }

    private UserProfile(LinkedList linkedList) {
        this.f1426a = CollectionUtils.unmodifiableListCopy(linkedList);
    }
}

package com.arizonagames.feature.arizona.newyearmail;

import com.google.firebase.remoteconfig.RemoteConfigConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0080\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\n"}, d2 = {"Lcom/arizonagames/feature/arizona/newyearmail/DeliveryState;", "", "<init>", "(Ljava/lang/String;I)V", "ACTIVE", "MIDNIGHT", "RESTING", "FINISHED", "LOCKED", "Companion", "new-year-mail"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class DeliveryState {
    private static final EnumEntries $ENTRIES;
    private static final DeliveryState[] $VALUES;
    public static final Companion Companion;
    public static final DeliveryState ACTIVE = new DeliveryState("ACTIVE", 0);
    public static final DeliveryState MIDNIGHT = new DeliveryState("MIDNIGHT", 1);
    public static final DeliveryState RESTING = new DeliveryState("RESTING", 2);
    public static final DeliveryState FINISHED = new DeliveryState("FINISHED", 3);
    public static final DeliveryState LOCKED = new DeliveryState("LOCKED", 4);

    private static final DeliveryState[] $values() {
        return new DeliveryState[]{ACTIVE, MIDNIGHT, RESTING, FINISHED, LOCKED};
    }

    public static EnumEntries<DeliveryState> getEntries() {
        return $ENTRIES;
    }

    public static DeliveryState valueOf(String str) {
        return (DeliveryState) Enum.valueOf(DeliveryState.class, str);
    }

    public static DeliveryState[] values() {
        return (DeliveryState[]) $VALUES.clone();
    }

    private DeliveryState(String str, int i) {
    }

    static {
        DeliveryState[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        Companion = new Companion(null);
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/arizonagames/feature/arizona/newyearmail/DeliveryState$Companion;", "", "<init>", "()V", "of", "Lcom/arizonagames/feature/arizona/newyearmail/DeliveryState;", RemoteConfigConstants.ResponseFieldKey.STATE, "", "new-year-mail"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final DeliveryState of(String str) {
            if (str != null) {
                switch (str.hashCode()) {
                    case -1640863024:
                        if (str.equals(NewYearMailProtocol.DELIVERY_MIDNIGHT)) {
                            return DeliveryState.MIDNIGHT;
                        }
                        break;
                    case -1097452790:
                        if (str.equals(NewYearMailProtocol.DELIVERY_LOCKED)) {
                            return DeliveryState.LOCKED;
                        }
                        break;
                    case -673660814:
                        if (str.equals("finished")) {
                            return DeliveryState.FINISHED;
                        }
                        break;
                    case 1097513870:
                        if (str.equals(NewYearMailProtocol.DELIVERY_RESTING)) {
                            return DeliveryState.RESTING;
                        }
                        break;
                }
            }
            return DeliveryState.ACTIVE;
        }
    }
}

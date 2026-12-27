package com.arizonagames.feature.arizona.newyearmail;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\u0006\u0010\t\u001a\u00020\nJ:\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u000b\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\n2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\u000fJ$\u0010\u0010\u001a\u00020\u00112\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u000b\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\nJ(\u0010\u0012\u001a\u0004\u0018\u00010\u00062\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u0011R\u001e\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0017j\b\u0012\u0004\u0012\u00020\b`\u0018X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/arizonagames/feature/arizona/newyearmail/MailCards;", "", "<init>", "()V", "build", "", "Lcom/arizonagames/feature/arizona/newyearmail/MailCard;", "letters", "Lcom/arizonagames/feature/arizona/newyearmail/MailLetter;", "nowMs", "", "filter", "cards", "Lcom/arizonagames/feature/arizona/newyearmail/MailFilter;", "keepInNew", "", "count", "", "pickSelection", "previousKey", "", "previousIndex", "LETTER_ORDER", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "new-year-mail"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class MailCards {
    public static final MailCards INSTANCE = new MailCards();
    private static final Comparator<MailLetter> LETTER_ORDER;

    @Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
    public static final class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MailFilter.values().length];
            try {
                iArr[MailFilter.ALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MailFilter.NEW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MailFilter.SOON.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private MailCards() {
    }

    public final List<MailCard> build(List<MailLetter> letters, final long j) {
        Intrinsics.checkNotNullParameter(letters, "letters");
        Sequence filter = SequencesKt.filter(CollectionsKt.asSequence(letters), new Function1() {
            @Override
            public final Object invoke(Object obj) {
                return Boolean.valueOf(MailCards.build$lambda$0(j, (MailLetter) obj));
            }
        });
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : filter) {
            MailLetter mailLetter = (MailLetter) obj;
            Pair pair = TuplesKt.to(mailLetter.getKind(), Integer.valueOf(mailLetter.getSenderId()));
            Object obj2 = linkedHashMap.get(pair);
            if (obj2 == null) {
                obj2 = (List) new ArrayList();
                linkedHashMap.put(pair, obj2);
            }
            ((List) obj2).add(obj);
        }
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Pair pair2 = (Pair) entry.getKey();
            arrayList.add(new MailCard((MailKind) pair2.getFirst(), ((Number) pair2.getSecond()).intValue(), CollectionsKt.sortedWith((List) entry.getValue(), LETTER_ORDER)));
        }
        final Comparator comparator = new Comparator() {
            @Override
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((MailCard) t).getKind() == MailKind.MIDNIGHT ? (Comparable) 0 : (Comparable) 1, ((MailCard) t2).getKind() == MailKind.MIDNIGHT ? (Comparable) 0 : (Comparable) 1);
            }
        };
        final Comparator comparator2 = new Comparator() {
            @Override
            public final int compare(T t, T t2) {
                int compare = comparator.compare(t, t2);
                return compare != 0 ? compare : ComparisonsKt.compareValues(Long.valueOf(((MailCard) t).getExpiresAtMs()), Long.valueOf(((MailCard) t2).getExpiresAtMs()));
            }
        };
        return CollectionsKt.sortedWith(arrayList, new Comparator() {
            @Override
            public final int compare(T t, T t2) {
                int compare = comparator2.compare(t, t2);
                return compare != 0 ? compare : ComparisonsKt.compareValues(Integer.valueOf(((MailCard) t).getSenderId()), Integer.valueOf(((MailCard) t2).getSenderId()));
            }
        });
    }

    static final boolean build$lambda$0(long j, MailLetter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getExpiresAtMs() > j;
    }

    public static List filter$default(MailCards mailCards, List list, MailFilter mailFilter, long j, Set set, int i, Object obj) {
        Set set2 = set;
        if ((i & 8) != 0) {
            set2 = SetsKt.emptySet();
        }
        return mailCards.filter(list, mailFilter, j, set2);
    }

    public final List<MailCard> filter(List<MailCard> cards, MailFilter filter, long j, Set<Long> keepInNew) {
        Intrinsics.checkNotNullParameter(cards, "cards");
        Intrinsics.checkNotNullParameter(filter, "filter");
        Intrinsics.checkNotNullParameter(keepInNew, "keepInNew");
        int i = WhenMappings.$EnumSwitchMapping$0[filter.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : cards) {
                    if (((MailCard) obj).isUrgent(j)) {
                        arrayList.add(obj);
                    }
                }
                return arrayList;
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : cards) {
                MailCard mailCard = (MailCard) obj2;
                if (!mailCard.isNew()) {
                    List<MailLetter> letters = mailCard.getLetters();
                    if (!(letters instanceof Collection) || !letters.isEmpty()) {
                        for (MailLetter mailLetter : letters) {
                            if (keepInNew.contains(Long.valueOf(mailLetter.getId()))) {
                            }
                        }
                    }
                }
                arrayList2.add(obj2);
            }
            return arrayList2;
        }
        return cards;
    }

    public final int count(List<MailCard> cards, MailFilter filter, long j) {
        int i;
        Intrinsics.checkNotNullParameter(cards, "cards");
        Intrinsics.checkNotNullParameter(filter, "filter");
        int i2 = WhenMappings.$EnumSwitchMapping$0[filter.ordinal()];
        int i3 = 0;
        if (i2 == 1) {
            for (MailCard mailCard : cards) {
                i3 += mailCard.getCount();
            }
            return i3;
        } else if (i2 == 2) {
            int i4 = 0;
            for (MailCard mailCard2 : cards) {
                List<MailLetter> letters = mailCard2.getLetters();
                if ((letters instanceof Collection) && letters.isEmpty()) {
                    i = 0;
                } else {
                    i = 0;
                    for (MailLetter mailLetter : letters) {
                        if (mailLetter.isNew() && (i = i + 1) < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                }
                i4 += i;
            }
            return i4;
        } else {
            if (i2 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            ArrayList<MailCard> arrayList = new ArrayList();
            for (Object obj : cards) {
                if (((MailCard) obj).isUrgent(j)) {
                    arrayList.add(obj);
                }
            }
            for (MailCard mailCard3 : arrayList) {
                i3 += mailCard3.getCount();
            }
            return i3;
        }
    }

    public final MailCard pickSelection(List<MailCard> cards, String str, int i) {
        Intrinsics.checkNotNullParameter(cards, "cards");
        Object obj = null;
        if (cards.isEmpty()) {
            return null;
        }
        if (str != null) {
            Iterator<T> it = cards.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((MailCard) next).getKey(), str)) {
                    obj = next;
                    break;
                }
            }
            MailCard mailCard = (MailCard) obj;
            if (mailCard != null) {
                return mailCard;
            }
        }
        return cards.get(RangesKt.coerceIn(i, 0, CollectionsKt.getLastIndex(cards)));
    }

    static {
        final Comparator comparator = new Comparator() {
            @Override
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Long.valueOf(((MailLetter) t).getExpiresAtMs()), Long.valueOf(((MailLetter) t2).getExpiresAtMs()));
            }
        };
        LETTER_ORDER = new Comparator() {
            @Override
            public final int compare(T t, T t2) {
                int compare = comparator.compare(t, t2);
                return compare != 0 ? compare : ComparisonsKt.compareValues(Long.valueOf(((MailLetter) t).getId()), Long.valueOf(((MailLetter) t2).getId()));
            }
        };
    }
}

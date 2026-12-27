package com.arizonagames.feature.minigames.media.protocol;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.arizonagames.feature.minigames.media.model.MediaCard;
import com.arizonagames.feature.minigames.media.model.MediaCardFace;
import com.arizonagames.feature.minigames.media.model.MediaCardState;
import com.arizonagames.feature.minigames.media.model.MediaEdition;
import com.arizonagames.feature.minigames.media.model.MediaEditionId;
import com.arizonagames.feature.minigames.media.model.MediaEditionStage;
import com.arizonagames.feature.minigames.media.model.MediaMyEdition;
import com.arizonagames.feature.minigames.media.model.MediaNotice;
import com.arizonagames.feature.minigames.media.model.MediaParticipant;
import com.arizonagames.feature.minigames.media.model.MediaPodiumPlace;
import com.arizonagames.feature.minigames.media.model.MediaProgress;
import com.arizonagames.feature.minigames.media.model.MediaResult;
import com.arizonagames.feature.minigames.media.model.MediaUiState;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 G2\u00020\u0001:\u0001GB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.J\u000e\u0010/\u001a\u00020,2\u0006\u0010-\u001a\u000200J\u0018\u00101\u001a\u0004\u0018\u00010\u001a2\u0006\u00102\u001a\u00020\u00052\u0006\u00103\u001a\u00020\u001dJ\u0016\u00104\u001a\u00020)2\u0006\u00102\u001a\u00020\u00052\u0006\u00103\u001a\u00020\u001dJ\u0016\u00105\u001a\u00020)2\u0006\u0010-\u001a\u0002062\u0006\u00103\u001a\u00020\u001dJ\u0006\u00107\u001a\u00020,J\u000e\u00108\u001a\u00020,2\u0006\u0010-\u001a\u000209J\u000e\u0010:\u001a\u00020,2\u0006\u0010-\u001a\u00020;J\u0006\u0010<\u001a\u00020,J\u000e\u0010=\u001a\u00020>2\u0006\u00103\u001a\u00020\u001dJ\b\u0010?\u001a\u00020,H\u0002J\u000e\u0010@\u001a\b\u0012\u0004\u0012\u00020A0\u000fH\u0002J\u0012\u0010B\u001a\u0004\u0018\u00010C2\u0006\u0010D\u001a\u00020\u0014H\u0002J\u000e\u0010E\u001a\b\u0012\u0004\u0012\u00020F0\u000fH\u0002R\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0006R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010%\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0011\u0010(\u001a\u00020)8F¢\u0006\u0006\u001a\u0004\b(\u0010*¨\u0006H"}, d2 = {"Lcom/arizonagames/feature/minigames/media/protocol/MediaGameState;", "", "<init>", "()V", "boardId", "", "Ljava/lang/Integer;", TypedValues.CycleType.S_WAVE_PERIOD, "", "newsroomName", "newsroomId", "Lcom/arizonagames/feature/minigames/media/model/MediaEditionId;", "progress", TypedValues.AttributesType.S_TARGET, "factions", "", "Lcom/arizonagames/feature/minigames/media/protocol/FactionDto;", "members", "Lcom/arizonagames/feature/minigames/media/protocol/MemberDto;", "rivals", "Lcom/arizonagames/feature/minigames/media/protocol/RivalDto;", "slots", "", "Lcom/arizonagames/feature/minigames/media/model/MediaCard;", "nextRequestId", "pending", "Lcom/arizonagames/feature/minigames/media/protocol/OpenCardRequest;", "firstIndex", "nextOpenAt", "", "mismatchUntil", "mismatchIndices", "matchedOnBoard", "notice", "Lcom/arizonagames/feature/minigames/media/model/MediaNotice;", "result", "Lcom/arizonagames/feature/minigames/media/model/MediaResult;", "currentBoardId", "getCurrentBoardId", "()Ljava/lang/Integer;", "isInitialized", "", "()Z", "onInitialize", "", "event", "Lcom/arizonagames/feature/minigames/media/protocol/InitializeEvent;", "onUpdate", "Lcom/arizonagames/feature/minigames/media/protocol/UpdateEvent;", "openCard", FirebaseAnalytics.Param.INDEX, "nowMs", "canQueueOpen", "onCardOpened", "Lcom/arizonagames/feature/minigames/media/protocol/CardOpenedEvent;", "hideMismatch", "onBoard", "Lcom/arizonagames/feature/minigames/media/protocol/BoardEvent;", "onFinish", "Lcom/arizonagames/feature/minigames/media/protocol/FinishEvent;", "onInterrupt", "toUiState", "Lcom/arizonagames/feature/minigames/media/model/MediaUiState;", "resetBoard", "participants", "Lcom/arizonagames/feature/minigames/media/model/MediaParticipant;", "toEdition", "Lcom/arizonagames/feature/minigames/media/model/MediaEdition;", "rival", "podium", "Lcom/arizonagames/feature/minigames/media/model/MediaPodiumPlace;", "Companion", "media"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class MediaGameState {
    public static final int CARD_COUNT = 16;
    public static final long COLLECT_ANIMATION_MS = 1000;
    public static final Companion Companion = new Companion(null);
    public static final long INTERRUPT_CLOSE_MS = 3000;
    public static final long MISMATCH_VISIBLE_MS = 1000;
    public static final long OPEN_INTERVAL_MS = 350;
    public static final int PAIRS_ON_BOARD = 8;
    private static final int PODIUM_SIZE = 3;
    private static final String STATUS_LAYOUT = "layout";
    private Integer boardId;
    private Integer firstIndex;
    private int matchedOnBoard;
    private List<Integer> mismatchIndices;
    private long mismatchUntil;
    private long nextOpenAt;
    private int nextRequestId;
    private MediaNotice notice;
    private OpenCardRequest pending;
    private int progress;
    private MediaResult result;
    private final List<MediaCard> slots;
    private int target;
    private String period = "";
    private String newsroomName = "";
    private MediaEditionId newsroomId = MediaEditionId.LOS_SANTOS;
    private List<FactionDto> factions = CollectionsKt.emptyList();
    private List<MemberDto> members = CollectionsKt.emptyList();
    private List<RivalDto> rivals = CollectionsKt.emptyList();

    public MediaGameState() {
        ArrayList arrayList = new ArrayList(16);
        for (int i = 0; i < 16; i++) {
            arrayList.add(new MediaCard(MediaCardState.HIDDEN, null, 2, null));
        }
        this.slots = arrayList;
        this.nextRequestId = 1;
        this.mismatchIndices = CollectionsKt.emptyList();
    }

    public final Integer getCurrentBoardId() {
        return this.boardId;
    }

    public final boolean isInitialized() {
        return this.boardId != null;
    }

    public final void onInitialize(InitializeEvent event) {
        String name;
        Intrinsics.checkNotNullParameter(event, "event");
        this.boardId = event.getBoardId();
        String period = event.getPeriod();
        if (period != null) {
            this.period = period;
        }
        NewsroomDto newsroom = event.getNewsroom();
        if (newsroom != null && (name = newsroom.getName()) != null) {
            this.newsroomName = name;
        }
        MediaEditionId.Companion companion = MediaEditionId.Companion;
        NewsroomDto newsroom2 = event.getNewsroom();
        MediaEditionId fromCode = companion.fromCode(newsroom2 != null ? newsroom2.getEmblem() : null);
        if (fromCode != null) {
            this.newsroomId = fromCode;
        }
        Integer progress = event.getProgress();
        if (progress != null) {
            this.progress = progress.intValue();
        }
        Integer target = event.getTarget();
        if (target != null) {
            this.target = target.intValue();
        }
        this.factions = CollectionsKt.emptyList();
        this.members = CollectionsKt.emptyList();
        this.rivals = CollectionsKt.emptyList();
        this.notice = null;
        this.result = null;
        resetBoard();
    }

    public final void onUpdate(UpdateEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Integer progress = event.getProgress();
        if (progress != null) {
            this.progress = progress.intValue();
        }
        Integer target = event.getTarget();
        if (target != null) {
            this.target = target.intValue();
        }
        List<FactionDto> factions = event.getFactions();
        if (factions != null) {
            this.factions = factions;
        }
        List<MemberDto> members = event.getMembers();
        if (members != null) {
            this.members = members;
        }
        List<RivalDto> rivals = event.getRivals();
        if (rivals != null) {
            this.rivals = rivals;
        }
    }

    public final OpenCardRequest openCard(int i, long j) {
        Integer num = this.boardId;
        if (num != null) {
            int intValue = num.intValue();
            if (this.result == null && this.pending == null && j >= this.mismatchUntil && j >= this.nextOpenAt) {
                MediaCard mediaCard = (MediaCard) CollectionsKt.getOrNull(this.slots, i);
                if ((mediaCard != null ? mediaCard.getState() : null) != MediaCardState.HIDDEN) {
                    return null;
                }
                int i2 = this.nextRequestId;
                this.nextRequestId = i2 + 1;
                OpenCardRequest openCardRequest = new OpenCardRequest(intValue, i, i2);
                this.pending = openCardRequest;
                return openCardRequest;
            }
        }
        return null;
    }

    public final boolean canQueueOpen(int i, long j) {
        if (this.boardId == null || this.result != null || j < this.mismatchUntil) {
            return false;
        }
        if (this.pending != null || j < this.nextOpenAt) {
            MediaCard mediaCard = (MediaCard) CollectionsKt.getOrNull(this.slots, i);
            return (mediaCard != null ? mediaCard.getState() : null) == MediaCardState.HIDDEN;
        }
        return false;
    }

    public final boolean onCardOpened(CardOpenedEvent event, long j) {
        Intrinsics.checkNotNullParameter(event, "event");
        OpenCardRequest openCardRequest = this.pending;
        if (openCardRequest == null) {
            return false;
        }
        Integer requestId = event.getRequestId();
        int requestId2 = openCardRequest.getRequestId();
        if (requestId != null && requestId.intValue() == requestId2) {
            this.pending = null;
            if (Intrinsics.areEqual(event.getBoardId(), this.boardId)) {
                CardDto card = event.getCard();
                if (Intrinsics.areEqual((Object) event.getAccepted(), (Object) true) && card != null) {
                    IntRange until = RangesKt.until(0, 16);
                    Integer factionId = card.getFactionId();
                    if (factionId != null && until.contains(factionId.intValue())) {
                        Integer rank = card.getRank();
                        if ((rank != null ? rank.intValue() : 0) >= 1 && card != null) {
                            this.nextOpenAt = 350 + j;
                            int cardId = openCardRequest.getCardId();
                            Integer factionId2 = card.getFactionId();
                            if (factionId2 != null) {
                                int intValue = factionId2.intValue();
                                Boolean matched = event.getMatched();
                                if (matched == null) {
                                    List<MediaCard> list = this.slots;
                                    MediaCardState mediaCardState = MediaCardState.OPENED;
                                    Integer rank2 = card.getRank();
                                    list.set(cardId, new MediaCard(mediaCardState, new MediaCardFace(intValue, rank2 != null ? rank2.intValue() : 0)));
                                    this.firstIndex = Integer.valueOf(cardId);
                                } else if (Intrinsics.areEqual((Object) matched, (Object) true)) {
                                    List<MediaCard> list2 = this.slots;
                                    MediaCardState mediaCardState2 = MediaCardState.MATCHED;
                                    Integer rank3 = card.getRank();
                                    list2.set(cardId, new MediaCard(mediaCardState2, new MediaCardFace(intValue, rank3 != null ? rank3.intValue() : 0)));
                                    Integer num = this.firstIndex;
                                    if (num != null) {
                                        int intValue2 = num.intValue();
                                        List<MediaCard> list3 = this.slots;
                                        list3.set(intValue2, MediaCard.copy$default(list3.get(intValue2), MediaCardState.MATCHED, null, 2, null));
                                    }
                                    this.firstIndex = null;
                                    int i = this.matchedOnBoard + 1;
                                    this.matchedOnBoard = i;
                                    if (i == 8) {
                                        this.notice = new MediaNotice.FieldCollected(8);
                                        return true;
                                    }
                                } else if (!Intrinsics.areEqual((Object) matched, (Object) false)) {
                                    throw new NoWhenBranchMatchedException();
                                } else {
                                    List<MediaCard> list4 = this.slots;
                                    MediaCardState mediaCardState3 = MediaCardState.ERROR;
                                    Integer rank4 = card.getRank();
                                    list4.set(cardId, new MediaCard(mediaCardState3, new MediaCardFace(intValue, rank4 != null ? rank4.intValue() : 0)));
                                    Integer num2 = this.firstIndex;
                                    this.mismatchIndices = CollectionsKt.listOfNotNull((Object[]) new Integer[]{num2, Integer.valueOf(cardId)});
                                    if (num2 != null) {
                                        int intValue3 = num2.intValue();
                                        List<MediaCard> list5 = this.slots;
                                        list5.set(intValue3, MediaCard.copy$default(list5.get(intValue3), MediaCardState.ERROR, null, 2, null));
                                    }
                                    this.firstIndex = null;
                                    this.mismatchUntil = j + 1000;
                                }
                                return false;
                            }
                        }
                    }
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void hideMismatch() {
        for (Number number : this.mismatchIndices) {
            this.slots.set(number.intValue(), new MediaCard(MediaCardState.HIDDEN, null, 2, null));
        }
        this.mismatchIndices = CollectionsKt.emptyList();
    }

    public final void onBoard(BoardEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!Intrinsics.areEqual(event.getPreviousBoardId(), this.boardId) || event.getBoardId() == null) {
            return;
        }
        this.boardId = event.getBoardId();
        if (this.notice instanceof MediaNotice.FieldCollected) {
            this.notice = null;
        }
        resetBoard();
    }

    public final void onFinish(FinishEvent event) {
        Object obj;
        MediaResult.Defeat defeat;
        Intrinsics.checkNotNullParameter(event, "event");
        this.pending = null;
        if (Intrinsics.areEqual((Object) event.getWon(), (Object) true)) {
            List<MediaPodiumPlace> podium = podium();
            Integer playerPairs = event.getPlayerPairs();
            int intValue = playerPairs != null ? playerPairs.intValue() : 0;
            Long reward = event.getReward();
            long longValue = reward != null ? reward.longValue() : 0L;
            Long factionReward = event.getFactionReward();
            long longValue2 = factionReward != null ? factionReward.longValue() : 0L;
            Integer ratingReward = event.getRatingReward();
            defeat = new MediaResult.Victory(podium, intValue, longValue, longValue2, ratingReward != null ? ratingReward.intValue() : 0);
        } else {
            String winner = event.getWinner();
            if (winner == null) {
                winner = "";
            }
            MediaEditionId.Companion companion = MediaEditionId.Companion;
            Iterator<T> it = this.rivals.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (Intrinsics.areEqual(((RivalDto) obj).getName(), winner)) {
                    break;
                }
            }
            RivalDto rivalDto = (RivalDto) obj;
            defeat = new MediaResult.Defeat(winner, companion.fromCode(rivalDto != null ? rivalDto.getEmblem() : null));
        }
        this.result = defeat;
    }

    public final void onInterrupt() {
        this.pending = null;
        this.notice = MediaNotice.Away.INSTANCE;
    }

    public final MediaUiState toUiState(long j) {
        String str = this.period;
        MediaProgress mediaProgress = new MediaProgress(this.progress, this.target);
        MediaMyEdition mediaMyEdition = new MediaMyEdition(this.newsroomName, this.newsroomId);
        List<MediaParticipant> participants = participants();
        ArrayList arrayList = new ArrayList();
        for (RivalDto rivalDto : this.rivals) {
            MediaEdition edition = toEdition(rivalDto);
            if (edition != null) {
                arrayList.add(edition);
            }
        }
        return new MediaUiState(str, mediaProgress, mediaMyEdition, participants, arrayList, CollectionsKt.toList(this.slots), 0, j < this.mismatchUntil, this.notice, this.result, 64, null);
    }

    private final void resetBoard() {
        Iterator<Integer> it = CollectionsKt.getIndices(this.slots).iterator();
        while (it.hasNext()) {
            this.slots.set(((IntIterator) it).nextInt(), new MediaCard(MediaCardState.HIDDEN, null, 2, null));
        }
        this.pending = null;
        this.firstIndex = null;
        this.mismatchUntil = 0L;
        this.mismatchIndices = CollectionsKt.emptyList();
        this.matchedOnBoard = 0;
    }

    private final List<MediaParticipant> participants() {
        List sortedWith = CollectionsKt.sortedWith(this.members, new Comparator() {
            @Override
            public final int compare(T t, T t2) {
                Integer pairs = ((MemberDto) t2).getPairs();
                Integer valueOf = Integer.valueOf(pairs != null ? pairs.intValue() : 0);
                Integer pairs2 = ((MemberDto) t).getPairs();
                return ComparisonsKt.compareValues(valueOf, Integer.valueOf(pairs2 != null ? pairs2.intValue() : 0));
            }
        });
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(sortedWith, 10));
        int i = 0;
        for (Object obj : sortedWith) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            MemberDto memberDto = (MemberDto) obj;
            String name = memberDto.getName();
            if (name == null) {
                name = "";
            }
            Integer id = memberDto.getId();
            int intValue = id != null ? id.intValue() : 0;
            Integer pairs = memberDto.getPairs();
            arrayList.add(new MediaParticipant(name, intValue, pairs != null ? pairs.intValue() : 0, Intrinsics.areEqual((Object) memberDto.getSelf(), (Object) true), i == 0));
            i = i2;
        }
        return arrayList;
    }

    private final MediaEdition toEdition(RivalDto rivalDto) {
        MediaEditionStage.Reports reports;
        MediaEditionId fromCode = MediaEditionId.Companion.fromCode(rivalDto.getEmblem());
        if (fromCode == null) {
            return null;
        }
        Integer progress = rivalDto.getProgress();
        int intValue = progress != null ? progress.intValue() : 0;
        Integer total = rivalDto.getTotal();
        int intValue2 = total != null ? total.intValue() : 0;
        if (Intrinsics.areEqual(rivalDto.getStatus(), "layout")) {
            reports = new MediaEditionStage.Layout(intValue2 > 0 ? (intValue * 100) / intValue2 : 0);
        } else {
            reports = new MediaEditionStage.Reports(intValue, intValue2);
        }
        String name = rivalDto.getName();
        if (name == null) {
            name = "";
        }
        return new MediaEdition(fromCode, name, reports);
    }

    private final List<MediaPodiumPlace> podium() {
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.factions) {
            FactionDto factionDto = (FactionDto) obj;
            if (factionDto.getId() != null && factionDto.getRank() != null) {
                arrayList.add(obj);
            }
        }
        List<FactionDto> take = CollectionsKt.take(CollectionsKt.sortedWith(arrayList, new Comparator() {
            @Override
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((FactionDto) t).getRank(), ((FactionDto) t2).getRank());
            }
        }), 3);
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(take, 10));
        for (FactionDto factionDto2 : take) {
            Integer id = factionDto2.getId();
            int intValue = id != null ? id.intValue() : 0;
            String name = factionDto2.getName();
            if (name == null) {
                name = "";
            }
            arrayList2.add(new MediaPodiumPlace(intValue, name));
        }
        return arrayList2;
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/arizonagames/feature/minigames/media/protocol/MediaGameState$Companion;", "", "<init>", "()V", "CARD_COUNT", "", "PAIRS_ON_BOARD", "OPEN_INTERVAL_MS", "", "MISMATCH_VISIBLE_MS", "COLLECT_ANIMATION_MS", "INTERRUPT_CLOSE_MS", "PODIUM_SIZE", "STATUS_LAYOUT", "", "media"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

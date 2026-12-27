package com.arizonagames.feature.minigames.media;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.arizonagames.feature.minigames.media.databinding.MediaDefeatPopupBinding;
import com.arizonagames.feature.minigames.media.databinding.MediaProgressBarBinding;
import com.arizonagames.feature.minigames.media.databinding.MediaScreenBinding;
import com.arizonagames.feature.minigames.media.databinding.MediaVictoryPopupBinding;
import com.arizonagames.feature.minigames.media.model.MediaAssets;
import com.arizonagames.feature.minigames.media.model.MediaNotice;
import com.arizonagames.feature.minigames.media.model.MediaResult;
import com.arizonagames.feature.minigames.media.model.MediaUiState;
import com.arizonagames.feature.minigames.media.protocol.BoardEvent;
import com.arizonagames.feature.minigames.media.protocol.CardOpenedEvent;
import com.arizonagames.feature.minigames.media.protocol.FinishEvent;
import com.arizonagames.feature.minigames.media.protocol.InitializeEvent;
import com.arizonagames.feature.minigames.media.protocol.MediaGameState;
import com.arizonagames.feature.minigames.media.protocol.OpenCardRequest;
import com.arizonagames.feature.minigames.media.protocol.RequestBoardRequest;
import com.arizonagames.feature.minigames.media.protocol.UpdateEvent;
import com.arizonagames.feature.minigames.media.ui.BottomCropImageKt;
import com.arizonagames.feature.minigames.media.ui.MediaBoard;
import com.arizonagames.feature.minigames.media.ui.MediaDefeatPopup;
import com.arizonagames.feature.minigames.media.ui.MediaEditionsList;
import com.arizonagames.feature.minigames.media.ui.MediaParticipantsList;
import com.arizonagames.feature.minigames.media.ui.MediaProgressBarKt;
import com.arizonagames.feature.minigames.media.ui.MediaVictoryPopup;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.google.gson.JsonParseException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import ru.mrlargha.commonui.core.SAMPUIElement;
import ru.mrlargha.commonui.core.UIElementAbstractSpawner;
import ru.mrlargha.commonui.core.UIElementID;
import ru.mrlargha.commonui.utils.MapperKt;
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u00010B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0005H\u0016J\u0018\u0010\"\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0002J\u0010\u0010'\u001a\u00020\u001e2\u0006\u0010(\u001a\u00020\u0005H\u0002J\b\u0010)\u001a\u00020\u001eH\u0002J\b\u0010*\u001a\u00020\u001eH\u0002J\b\u0010+\u001a\u00020\u001eH\u0002J\b\u0010,\u001a\u00020\u001eH\u0002J\u0010\u0010-\u001a\u00020\u001e2\u0006\u0010.\u001a\u00020/H\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001aR\u000e\u0010\u001b\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/arizonagames/feature/minigames/media/MediaScreen;", "Lru/mrlargha/commonui/core/SAMPUIElement;", "targetActivity", "Landroid/app/Activity;", "backendID", "", "<init>", "(Landroid/app/Activity;I)V", "binding", "Lcom/arizonagames/feature/minigames/media/databinding/MediaScreenBinding;", "game", "Lcom/arizonagames/feature/minigames/media/protocol/MediaGameState;", "board", "Lcom/arizonagames/feature/minigames/media/ui/MediaBoard;", "participants", "Lcom/arizonagames/feature/minigames/media/ui/MediaParticipantsList;", "editions", "Lcom/arizonagames/feature/minigames/media/ui/MediaEditionsList;", "victoryPopup", "Lcom/arizonagames/feature/minigames/media/ui/MediaVictoryPopup;", "defeatPopup", "Lcom/arizonagames/feature/minigames/media/ui/MediaDefeatPopup;", "hideMismatch", "Ljava/lang/Runnable;", "unlockBoard", "queuedCard", "Ljava/lang/Integer;", "closeAfterInterrupt", "requestBoard", "onBackendMessageHandled", "", "data", "", "subId", "onCardOpened", "event", "Lcom/arizonagames/feature/minigames/media/protocol/CardOpenedEvent;", "now", "", "onCardClick", FirebaseAnalytics.Param.INDEX, "openQueuedCard", "sendClose", "cancelTimers", "refresh", "render", RemoteConfigConstants.ResponseFieldKey.STATE, "Lcom/arizonagames/feature/minigames/media/model/MediaUiState;", "Spawner", "media"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class MediaScreen extends SAMPUIElement {
    private final MediaScreenBinding binding;
    private final MediaBoard board;
    private final Runnable closeAfterInterrupt;
    private final MediaDefeatPopup defeatPopup;
    private final MediaEditionsList editions;
    private final MediaGameState game;
    private final Runnable hideMismatch;
    private final MediaParticipantsList participants;
    private Integer queuedCard;
    private Runnable requestBoard;
    private final Runnable unlockBoard;
    private final MediaVictoryPopup victoryPopup;

    public MediaScreen(Activity targetActivity, int i) {
        super(targetActivity, i);
        Intrinsics.checkNotNullParameter(targetActivity, "targetActivity");
        MediaScreenBinding inflate = MediaScreenBinding.inflate(targetActivity.getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        this.game = new MediaGameState();
        LinearLayout cardsGrid = inflate.cardsGrid;
        Intrinsics.checkNotNullExpressionValue(cardsGrid, "cardsGrid");
        this.board = new MediaBoard(cardsGrid, new MediaScreen$board$1(this));
        LinearLayout participantsContainer = inflate.participantsContainer;
        Intrinsics.checkNotNullExpressionValue(participantsContainer, "participantsContainer");
        this.participants = new MediaParticipantsList(participantsContainer);
        LinearLayout editionsContainer = inflate.editionsContainer;
        Intrinsics.checkNotNullExpressionValue(editionsContainer, "editionsContainer");
        this.editions = new MediaEditionsList(editionsContainer);
        MediaVictoryPopupBinding victoryPopup = inflate.victoryPopup;
        Intrinsics.checkNotNullExpressionValue(victoryPopup, "victoryPopup");
        this.victoryPopup = new MediaVictoryPopup(victoryPopup, new MediaScreen$victoryPopup$1(this));
        MediaDefeatPopupBinding defeatPopup = inflate.defeatPopup;
        Intrinsics.checkNotNullExpressionValue(defeatPopup, "defeatPopup");
        this.defeatPopup = new MediaDefeatPopup(defeatPopup, new MediaScreen$defeatPopup$1(this));
        this.hideMismatch = new Runnable() {
            @Override
            public final void run() {
                MediaScreen.hideMismatch$lambda$0(MediaScreen.this);
            }
        };
        this.unlockBoard = new Runnable() {
            @Override
            public final void run() {
                MediaScreen.unlockBoard$lambda$0(MediaScreen.this);
            }
        };
        this.closeAfterInterrupt = new Runnable() {
            @Override
            public final void run() {
                MediaScreen.this.sendClose();
            }
        };
        FrameLayout root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        SAMPUIElement.addViewToConstraintLayout$default(this, root, -1, -1, false, 8, null);
        ImageView mediaBackground = inflate.mediaBackground;
        Intrinsics.checkNotNullExpressionValue(mediaBackground, "mediaBackground");
        BottomCropImageKt.cropToBottom(mediaBackground);
        inflate.closeButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                MediaScreen.this.sendClose();
            }
        });
        refresh();
    }

    static final void hideMismatch$lambda$0(MediaScreen mediaScreen) {
        mediaScreen.game.hideMismatch();
        mediaScreen.refresh();
    }

    static final void unlockBoard$lambda$0(MediaScreen mediaScreen) {
        mediaScreen.refresh();
        mediaScreen.openQueuedCard();
    }

    @Override
    public void onBackendMessageHandled(String data, int i) {
        Intrinsics.checkNotNullParameter(data, "data");
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (i == 0) {
            cancelTimers();
            MediaGameState mediaGameState = this.game;
            if (MapperKt.isJsonValid(data)) {
                mediaGameState.onInitialize((InitializeEvent) MapperKt.getGson().fromJson(data, (Class<Object>) InitializeEvent.class));
                this.binding.getRoot().postDelayed(this.unlockBoard, 350L);
            } else {
                throw new JsonParseException("Json is not valid");
            }
        } else if (i == 1) {
            MediaGameState mediaGameState2 = this.game;
            if (MapperKt.isJsonValid(data)) {
                mediaGameState2.onUpdate((UpdateEvent) MapperKt.getGson().fromJson(data, (Class<Object>) UpdateEvent.class));
            } else {
                throw new JsonParseException("Json is not valid");
            }
        } else if (i != 2) {
            if (i == 3) {
                MediaGameState mediaGameState3 = this.game;
                if (MapperKt.isJsonValid(data)) {
                    mediaGameState3.onBoard((BoardEvent) MapperKt.getGson().fromJson(data, (Class<Object>) BoardEvent.class));
                } else {
                    throw new JsonParseException("Json is not valid");
                }
            } else if (i == 4) {
                cancelTimers();
                MediaGameState mediaGameState4 = this.game;
                if (MapperKt.isJsonValid(data)) {
                    mediaGameState4.onFinish((FinishEvent) MapperKt.getGson().fromJson(data, (Class<Object>) FinishEvent.class));
                } else {
                    throw new JsonParseException("Json is not valid");
                }
            } else if (i != 5) {
                return;
            } else {
                cancelTimers();
                this.game.onInterrupt();
                this.binding.getRoot().postDelayed(this.closeAfterInterrupt, 3000L);
            }
        } else if (MapperKt.isJsonValid(data)) {
            onCardOpened((CardOpenedEvent) MapperKt.getGson().fromJson(data, (Class<Object>) CardOpenedEvent.class), elapsedRealtime);
        } else {
            throw new JsonParseException("Json is not valid");
        }
        refresh();
    }

    private final void onCardOpened(CardOpenedEvent cardOpenedEvent, long j) {
        if (this.game.onCardOpened(cardOpenedEvent, j)) {
            this.queuedCard = null;
            Integer currentBoardId = this.game.getCurrentBoardId();
            if (currentBoardId != null) {
                final int intValue = currentBoardId.intValue();
                Runnable runnable = new Runnable() {
                    @Override
                    public final void run() {
                        MediaScreen.onCardOpened$lambda$0(MediaScreen.this, intValue);
                    }
                };
                this.binding.getRoot().postDelayed(runnable, 1000L);
                this.requestBoard = runnable;
            }
        } else if (Intrinsics.areEqual((Object) cardOpenedEvent.getMatched(), (Object) false)) {
            this.queuedCard = null;
            this.binding.getRoot().removeCallbacks(this.hideMismatch);
            this.binding.getRoot().postDelayed(this.hideMismatch, 1000L);
        } else {
            boolean areEqual = Intrinsics.areEqual((Object) cardOpenedEvent.getAccepted(), (Object) true);
            MediaScreenBinding mediaScreenBinding = this.binding;
            if (areEqual) {
                mediaScreenBinding.getRoot().removeCallbacks(this.unlockBoard);
                this.binding.getRoot().postDelayed(this.unlockBoard, 350L);
                return;
            }
            mediaScreenBinding.getRoot().post(this.unlockBoard);
        }
    }

    static final void onCardOpened$lambda$0(MediaScreen mediaScreen, int i) {
        String json = MapperKt.getGson().toJson(new RequestBoardRequest(i));
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        mediaScreen.notifyClick(0, 2, json);
    }

    public final void onCardClick(int i) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        OpenCardRequest openCard = this.game.openCard(i, elapsedRealtime);
        if (openCard == null) {
            if (this.game.canQueueOpen(i, elapsedRealtime)) {
                this.queuedCard = Integer.valueOf(i);
                return;
            }
            return;
        }
        this.queuedCard = null;
        String json = MapperKt.getGson().toJson(openCard);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        notifyClick(0, 1, json);
        refresh();
    }

    private final void openQueuedCard() {
        Integer num = this.queuedCard;
        if (num != null) {
            int intValue = num.intValue();
            this.queuedCard = null;
            onCardClick(intValue);
        }
    }

    public final void sendClose() {
        cancelTimers();
        notifyClick(0, 3, "{}");
    }

    private final void cancelTimers() {
        this.queuedCard = null;
        this.binding.getRoot().removeCallbacks(this.hideMismatch);
        this.binding.getRoot().removeCallbacks(this.unlockBoard);
        this.binding.getRoot().removeCallbacks(this.closeAfterInterrupt);
        Runnable runnable = this.requestBoard;
        if (runnable != null) {
            FrameLayout root = this.binding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            root.removeCallbacks(runnable);
        }
        this.requestBoard = null;
    }

    private final void refresh() {
        render(this.game.toUiState(SystemClock.elapsedRealtime()));
    }

    private final void render(MediaUiState mediaUiState) {
        Context context = this.binding.getRoot().getContext();
        this.binding.mediaSubtitle.setText(context.getString(R.string.media_subtitle, mediaUiState.getPeriod()));
        this.binding.progressPairs.setText(context.getString(R.string.media_progress_pairs, Integer.valueOf(mediaUiState.getProgress().getFoundPairs()), Integer.valueOf(mediaUiState.getProgress().getTotalPairs())));
        this.binding.progressPercent.setText(context.getString(R.string.media_progress_percent, Integer.valueOf(mediaUiState.getProgress().getPercent())));
        MediaProgressBarBinding progressBar = this.binding.progressBar;
        Intrinsics.checkNotNullExpressionValue(progressBar, "progressBar");
        MediaProgressBarKt.setProgress$default(progressBar, mediaUiState.getProgress().getPercent(), 0, 2, null);
        this.binding.editionIcon.setImageResource(MediaAssets.INSTANCE.edition(mediaUiState.getMyEdition().getEditionId()));
        this.binding.editionName.setText(mediaUiState.getMyEdition().getName());
        this.binding.participantsTotal.setText(context.getString(R.string.media_participants_total, Integer.valueOf(mediaUiState.getParticipants().size())));
        this.participants.render(mediaUiState.getParticipants());
        this.editions.render(mediaUiState.getOtherEditions());
        this.board.render(mediaUiState.getCards(), mediaUiState.getBoardColumns(), mediaUiState.isBoardLocked());
        MediaNotice notice = mediaUiState.getNotice();
        boolean z = notice instanceof MediaNotice.FieldCollected;
        this.binding.addPairsButton.setVisibility(z ? 0 : 8);
        if (z) {
            this.binding.addPairsText.setText(context.getString(R.string.media_field_collected, Integer.valueOf(((MediaNotice.FieldCollected) notice).getPairs())));
        }
        this.binding.awayNotice.setVisibility(notice instanceof MediaNotice.Away ? 0 : 8);
        MediaVictoryPopup mediaVictoryPopup = this.victoryPopup;
        MediaResult result = mediaUiState.getResult();
        mediaVictoryPopup.render(result instanceof MediaResult.Victory ? (MediaResult.Victory) result : null);
        MediaDefeatPopup mediaDefeatPopup = this.defeatPopup;
        MediaResult result2 = mediaUiState.getResult();
        mediaDefeatPopup.render(result2 instanceof MediaResult.Defeat ? (MediaResult.Defeat) result2 : null);
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/arizonagames/feature/minigames/media/MediaScreen$Spawner;", "Lru/mrlargha/commonui/core/UIElementAbstractSpawner;", "<init>", "()V", "create", "Lru/mrlargha/commonui/core/SAMPUIElement;", "targetActivity", "Landroid/app/Activity;", "backendID", "", "correctIds", "", "Lru/mrlargha/commonui/core/UIElementID;", "getCorrectIds", "()Ljava/util/Set;", "media"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Spawner extends UIElementAbstractSpawner {
        private final Set<UIElementID> correctIds = SetsKt.setOf(UIElementID.MEDIA_MINIGAME);

        @Override
        public SAMPUIElement create(Activity targetActivity, int i) {
            Intrinsics.checkNotNullParameter(targetActivity, "targetActivity");
            return new MediaScreen(targetActivity, i);
        }

        @Override
        public Set<UIElementID> getCorrectIds() {
            return this.correctIds;
        }
    }
}

package ru.mrlargha.feature.battlepassWinter2025;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\f\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B3\b\u0002\u0012\f\b\u0001\u0010\u0002\u001a\u00020\u0003:\u0002\b\u0004\u0012\f\b\u0001\u0010\u0005\u001a\u00020\u0003:\u0002\b\u0004\u0012\f\b\u0001\u0010\u0006\u001a\u00020\u0003:\u0002\b\u0004¢\u0006\u0004\b\u0007\u0010\bR\u001b\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001b\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u001b\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/BattlePassWelcomeRewards;", "", "first", "", "Landroidx/annotation/StringRes;", "second", "third", "<init>", "(Ljava/lang/String;IIII)V", "getFirst", "()I", "getSecond", "getThird", "ARIZONA", "RODINA", "RODINA_NIGHTMARES", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class BattlePassWelcomeRewards {
    private static final EnumEntries $ENTRIES;
    private static final BattlePassWelcomeRewards[] $VALUES;
    public static final BattlePassWelcomeRewards ARIZONA = new BattlePassWelcomeRewards("ARIZONA", 0, R.string.battlepass_welcome_reward_arizona_1, R.string.battlepass_welcome_reward_arizona_2, R.string.battlepass_welcome_reward_arizona_3);
    public static final BattlePassWelcomeRewards RODINA = new BattlePassWelcomeRewards("RODINA", 1, R.string.battlepass_welcome_reward_rodina_1, R.string.battlepass_welcome_reward_rodina_2, R.string.battlepass_welcome_reward_rodina_3);
    public static final BattlePassWelcomeRewards RODINA_NIGHTMARES = new BattlePassWelcomeRewards("RODINA_NIGHTMARES", 2, R.string.battlepass_welcome_reward_rodina_nightmares_1, R.string.battlepass_welcome_reward_rodina_nightmares_2, R.string.battlepass_welcome_reward_rodina_nightmares_3);
    private final int first;
    private final int second;
    private final int third;

    private static final BattlePassWelcomeRewards[] $values() {
        return new BattlePassWelcomeRewards[]{ARIZONA, RODINA, RODINA_NIGHTMARES};
    }

    public static EnumEntries<BattlePassWelcomeRewards> getEntries() {
        return $ENTRIES;
    }

    public static BattlePassWelcomeRewards valueOf(String str) {
        return (BattlePassWelcomeRewards) Enum.valueOf(BattlePassWelcomeRewards.class, str);
    }

    public static BattlePassWelcomeRewards[] values() {
        return (BattlePassWelcomeRewards[]) $VALUES.clone();
    }

    private BattlePassWelcomeRewards(String str, int i, int i2, int i3, int i4) {
        this.first = i2;
        this.second = i3;
        this.third = i4;
    }

    public final int getFirst() {
        return this.first;
    }

    public final int getSecond() {
        return this.second;
    }

    public final int getThird() {
        return this.third;
    }

    static {
        BattlePassWelcomeRewards[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}

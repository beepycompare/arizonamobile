package com.miami.game.core.settings.game_test;

import androidx.autofill.HintConstants;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.miami.game.core.settings.game_test.GameTestStep;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007b\u0002\b\bJ\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\rH\u0002J\u0018\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0018\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0018\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0018\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0018\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0018\u0010\u001f\u001a\u00020 2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0018\u0010!\u001a\u00020\"2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0018\u0010#\u001a\u00020$2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u001e\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010'\u001a\u00020\u0007H\u0002J$\u0010(\u001a\u00020&*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010'\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\u0007H\u0002J\u0018\u0010*\u001a\u00020+2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0018\u0010,\u001a\u00020-2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\f\u0010.\u001a\u00020\u0007*\u00020\u0007H\u0002J\f\u0010/\u001a\u000200*\u00020\u0007H\u0002J$\u00101\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u000702*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u001c\u00103\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u000702*\u00020\u0010H\u0002J\u001c\u00104\u001a\u000205*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010'\u001a\u00020\u0007H\u0002J\u0014\u00106\u001a\u00020\u0007*\u00020\u00102\u0006\u00107\u001a\u00020\u0007H\u0002J\u0014\u00108\u001a\u000209*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u001c\u0010:\u001a\u00020\u0007*\u00020\u00102\u0006\u00107\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u001c\u0010;\u001a\u00020\u0012*\u00020\u00102\u0006\u00107\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u001c\u0010<\u001a\u00020\u0012*\u00020\u00102\u0006\u00107\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u001c\u0010=\u001a\u00020>*\u00020\u00102\u0006\u00107\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u001c\u0010?\u001a\u00020@*\u00020\u00102\u0006\u00107\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J$\u0010A\u001a\u00020>*\u00020\u00102\u0006\u00107\u001a\u00020\u00072\u0006\u0010B\u001a\u00020>2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J$\u0010C\u001a\u00020>*\u00020\u00102\u0006\u00107\u001a\u00020\u00072\u0006\u0010B\u001a\u00020>2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J$\u0010D\u001a\u00020\u0012*\u00020\u00102\u0006\u00107\u001a\u00020\u00072\u0006\u0010B\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J%\u0010E\u001a\u0004\u0018\u00010>*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010B\u001a\u00020>H\u0002¢\u0006\u0002\u0010F¨\u0006G"}, d2 = {"Lcom/miami/game/core/settings/game_test/GameTestScriptParser;", "", "<init>", "()V", "parse", "Lcom/miami/game/core/settings/game_test/GameTestScript;", "rawScript", "", "Lkotlin/jvm/JvmStatic;", "parseSteps", "", "Lcom/miami/game/core/settings/game_test/GameTestStep;", "array", "Lorg/json/JSONArray;", "parseStep", "stepObject", "Lorg/json/JSONObject;", FirebaseAnalytics.Param.INDEX, "", "parseNotifyClick", "Lcom/miami/game/core/settings/game_test/GameTestStep$NotifyClick;", "parseShowUi", "Lcom/miami/game/core/settings/game_test/GameTestStep$ShowUi;", "parseHideUi", "Lcom/miami/game/core/settings/game_test/GameTestStep$HideUi;", "parseBackendMessage", "Lcom/miami/game/core/settings/game_test/GameTestStep$BackendMessage;", "parseWaitBackendMessage", "Lcom/miami/game/core/settings/game_test/GameTestStep$WaitBackendMessage;", "parseWaitVisibility", "Lcom/miami/game/core/settings/game_test/GameTestStep$WaitVisibility;", "parseAuthorize", "Lcom/miami/game/core/settings/game_test/GameTestStep$Authorize;", "parseLoginAndSpawn", "Lcom/miami/game/core/settings/game_test/GameTestStep$LoginAndSpawn;", "parseAddBackendMessageListener", "Lcom/miami/game/core/settings/game_test/GameTestStep$AddBackendMessageListener;", "parseBackendMessageListeners", "Lcom/miami/game/core/settings/game_test/GameTestBackendMessageListener;", "owner", "parseBackendMessageListener", "defaultName", "parseReplayBackendFixture", "Lcom/miami/game/core/settings/game_test/GameTestStep$ReplayBackendFixture;", "parseStartBackendValidation", "Lcom/miami/game/core/settings/game_test/GameTestStep$StartBackendValidation;", "normalizeAction", "toStartTrigger", "Lcom/miami/game/core/settings/game_test/GameTestStartTrigger;", "parseBackendReference", "Lkotlin/Pair;", "parseOptionalBackendReference", "parseBackendMessageMatcher", "Lcom/miami/game/core/settings/game_test/BackendMessageMatcher;", "extractRawMessage", "key", "optReplayTarget", "Lcom/miami/game/core/settings/game_test/BackendReplayTarget;", "requireString", "requireInt", "requirePositiveInt", "requireNonNegativeLong", "", "requirePercent", "", "optNonNegativeLong", "defaultValue", "optPositiveLong", "optNonNegativeInt", "optTimeoutMs", "(Lorg/json/JSONObject;IJ)Ljava/lang/Long;", "settings"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class GameTestScriptParser {
    public static final GameTestScriptParser INSTANCE = new GameTestScriptParser();

    private GameTestScriptParser() {
    }

    @JvmStatic
    public static final GameTestScript parse(String rawScript) {
        List<GameTestBackendMessageListener> emptyList;
        Intrinsics.checkNotNullParameter(rawScript, "rawScript");
        JSONObject jSONObject = new JSONObject(rawScript);
        JSONArray optJSONArray = jSONObject.optJSONArray("steps");
        if (optJSONArray == null) {
            throw new IllegalArgumentException("Test script must contain a 'steps' array");
        }
        String optString = jSONObject.optString("name");
        if (StringsKt.isBlank(optString)) {
            optString = "game_test_script";
        }
        String str = optString;
        GameTestScriptParser gameTestScriptParser = INSTANCE;
        String optString2 = jSONObject.optString("startTrigger");
        if (StringsKt.isBlank(optString2)) {
            optString2 = "on_login";
        }
        Intrinsics.checkNotNullExpressionValue(optString2, "ifBlank(...)");
        GameTestStartTrigger startTrigger = gameTestScriptParser.toStartTrigger(optString2);
        JSONArray optJSONArray2 = jSONObject.optJSONArray("listeners");
        if (optJSONArray2 == null || (emptyList = gameTestScriptParser.parseBackendMessageListeners(optJSONArray2, "Top-level listeners")) == null) {
            emptyList = CollectionsKt.emptyList();
        }
        List<GameTestStep> parseSteps = gameTestScriptParser.parseSteps(optJSONArray);
        if (parseSteps.isEmpty()) {
            throw new IllegalArgumentException("Test script must contain at least one step");
        }
        Intrinsics.checkNotNull(str);
        return new GameTestScript(str, startTrigger, emptyList, parseSteps);
    }

    private final List<GameTestStep> parseSteps(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
            arrayList.add(parseStep(jSONObject, i));
        }
        return arrayList;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.miami.game.core.settings.game_test.GameTestStep parseStep(org.json.JSONObject r16, int r17) {
        /*
            Method dump skipped, instructions count: 1316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.settings.game_test.GameTestScriptParser.parseStep(org.json.JSONObject, int):com.miami.game.core.settings.game_test.GameTestStep");
    }

    private final GameTestStep.NotifyClick parseNotifyClick(JSONObject jSONObject, int i) {
        Pair<Integer, String> parseBackendReference = parseBackendReference(jSONObject, i);
        Integer component1 = parseBackendReference.component1();
        String component2 = parseBackendReference.component2();
        if (component1 == null && component2 == null) {
            throw new IllegalArgumentException("Click step #" + (i + 1) + " must contain 'backendId' or 'backendName'");
        }
        int requireInt = requireInt(jSONObject, TtmlNode.ATTR_ID, i);
        int optInt = jSONObject.optInt("subId", -1);
        String optString = jSONObject.optString("message");
        Intrinsics.checkNotNullExpressionValue(optString, "optString(...)");
        return new GameTestStep.NotifyClick(component1, component2, requireInt, optInt, optString);
    }

    private final GameTestStep.ShowUi parseShowUi(JSONObject jSONObject, int i) {
        Pair<Integer, String> parseBackendReference = parseBackendReference(jSONObject, i);
        Integer component1 = parseBackendReference.component1();
        String component2 = parseBackendReference.component2();
        if (component1 == null && component2 == null) {
            throw new IllegalArgumentException("Show UI step #" + (i + 1) + " must contain 'backendId' or 'backendName'");
        }
        return new GameTestStep.ShowUi(component1, component2, jSONObject.optBoolean("exclusive", false));
    }

    private final GameTestStep.HideUi parseHideUi(JSONObject jSONObject, int i) {
        Pair<Integer, String> parseBackendReference = parseBackendReference(jSONObject, i);
        Integer component1 = parseBackendReference.component1();
        String component2 = parseBackendReference.component2();
        if (component1 == null && component2 == null) {
            throw new IllegalArgumentException("Hide UI step #" + (i + 1) + " must contain 'backendId' or 'backendName'");
        }
        return new GameTestStep.HideUi(component1, component2);
    }

    private final GameTestStep.BackendMessage parseBackendMessage(JSONObject jSONObject, int i) {
        Pair<Integer, String> parseBackendReference = parseBackendReference(jSONObject, i);
        Integer component1 = parseBackendReference.component1();
        String component2 = parseBackendReference.component2();
        if (component1 == null && component2 == null) {
            throw new IllegalArgumentException("Backend message step #" + (i + 1) + " must contain 'backendId' or 'backendName'");
        }
        int requireInt = requireInt(jSONObject, "subId", i);
        String extractRawMessage = extractRawMessage(jSONObject, "message");
        BackendReplayTarget optReplayTarget = optReplayTarget(jSONObject, i);
        String optString = jSONObject.optString("provider");
        if (StringsKt.isBlank(optString)) {
            optString = null;
        }
        return new GameTestStep.BackendMessage(component1, component2, requireInt, extractRawMessage, optReplayTarget, optString);
    }

    private final GameTestStep.WaitBackendMessage parseWaitBackendMessage(JSONObject jSONObject, int i) {
        return new GameTestStep.WaitBackendMessage(parseBackendMessageMatcher(jSONObject, i, "Wait backend message step"), optTimeoutMs$default(this, jSONObject, i, 0L, 2, null), jSONObject.optBoolean("includePast", true), jSONObject.optBoolean("failOnTimeout", true));
    }

    private final GameTestStep.WaitVisibility parseWaitVisibility(JSONObject jSONObject, int i) {
        Pair<Integer, String> parseBackendReference = parseBackendReference(jSONObject, i);
        Integer component1 = parseBackendReference.component1();
        String component2 = parseBackendReference.component2();
        if (!jSONObject.has("visible")) {
            throw new IllegalArgumentException("Wait visibility step #" + (i + 1) + " must contain 'visible'");
        }
        return new GameTestStep.WaitVisibility(component1, component2, jSONObject.getBoolean("visible"), optTimeoutMs$default(this, jSONObject, i, 0L, 2, null), jSONObject.optBoolean("includePast", true), jSONObject.optBoolean("failOnTimeout", true));
    }

    private final GameTestStep.Authorize parseAuthorize(JSONObject jSONObject, int i) {
        Pair<Integer, String> parseOptionalBackendReference = parseOptionalBackendReference(jSONObject);
        Integer component1 = parseOptionalBackendReference.component1();
        String component2 = parseOptionalBackendReference.component2();
        if (component2 == null) {
            component2 = "AUTHORIZATION";
        }
        String optString = jSONObject.optString(HintConstants.AUTOFILL_HINT_USERNAME);
        if (StringsKt.isBlank(optString)) {
            optString = null;
        }
        String str = optString;
        String optString2 = jSONObject.optString(HintConstants.AUTOFILL_HINT_PASSWORD);
        return new GameTestStep.Authorize(component1, component2, str, StringsKt.isBlank(optString2) ? null : optString2);
    }

    private final GameTestStep.LoginAndSpawn parseLoginAndSpawn(JSONObject jSONObject, int i) {
        Pair<Integer, String> parseOptionalBackendReference = parseOptionalBackendReference(jSONObject);
        Integer component1 = parseOptionalBackendReference.component1();
        String component2 = parseOptionalBackendReference.component2();
        if (component2 == null) {
            component2 = "AUTHORIZATION";
        }
        String str = component2;
        String optString = jSONObject.optString(HintConstants.AUTOFILL_HINT_USERNAME);
        if (StringsKt.isBlank(optString)) {
            optString = null;
        }
        String str2 = optString;
        String optString2 = jSONObject.optString(HintConstants.AUTOFILL_HINT_PASSWORD);
        return new GameTestStep.LoginAndSpawn(component1, str, str2, StringsKt.isBlank(optString2) ? null : optString2, optNonNegativeInt(jSONObject, "spawnIndex", 0, i), optTimeoutMs(jSONObject, i, GameTestScriptModelKt.DEFAULT_LOGIN_AND_SPAWN_TIMEOUT_MS), jSONObject.optBoolean("waitClosed", true));
    }

    private final GameTestStep.AddBackendMessageListener parseAddBackendMessageListener(JSONObject jSONObject, int i) {
        return new GameTestStep.AddBackendMessageListener(parseBackendMessageListener(jSONObject, i, "Backend listener step", "listener_step_" + (i + 1)));
    }

    private final List<GameTestBackendMessageListener> parseBackendMessageListeners(JSONArray jSONArray, String str) {
        List createListBuilder = CollectionsKt.createListBuilder();
        int length = jSONArray.length();
        int i = 0;
        while (i < length) {
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            GameTestScriptParser gameTestScriptParser = INSTANCE;
            Intrinsics.checkNotNull(jSONObject);
            int i2 = i + 1;
            createListBuilder.add(gameTestScriptParser.parseBackendMessageListener(jSONObject, i, str, "listener_" + i2));
            i = i2;
        }
        return CollectionsKt.build(createListBuilder);
    }

    private final GameTestBackendMessageListener parseBackendMessageListener(JSONObject jSONObject, int i, String str, String str2) {
        JSONArray optJSONArray = jSONObject.optJSONArray("steps");
        if (optJSONArray == null) {
            throw new IllegalArgumentException(str + " #" + (i + 1) + " must contain a 'steps' array");
        }
        List<GameTestStep> parseSteps = parseSteps(optJSONArray);
        if (parseSteps.isEmpty()) {
            throw new IllegalArgumentException(str + " #" + (i + 1) + " must contain at least one nested step");
        }
        String optString = jSONObject.optString("name");
        if (!StringsKt.isBlank(optString)) {
            str2 = optString;
        }
        Intrinsics.checkNotNullExpressionValue(str2, "ifBlank(...)");
        return new GameTestBackendMessageListener(str2, parseBackendMessageMatcher(jSONObject, i, str), jSONObject.optBoolean("once", false), parseSteps);
    }

    private final GameTestStep.ReplayBackendFixture parseReplayBackendFixture(JSONObject jSONObject, int i) {
        String optString = jSONObject.optString("fixture");
        if (StringsKt.isBlank(optString)) {
            optString = jSONObject.optString("path");
        }
        String str = optString;
        if (StringsKt.isBlank(str)) {
            throw new IllegalArgumentException("Replay backend fixture step #" + (i + 1) + " must contain 'fixture' or 'path'");
        }
        String str2 = str;
        Intrinsics.checkNotNull(str2);
        BackendReplayTarget optReplayTarget = optReplayTarget(jSONObject, i);
        String optString2 = jSONObject.optString("provider");
        if (StringsKt.isBlank(optString2)) {
            optString2 = null;
        }
        return new GameTestStep.ReplayBackendFixture(str2, optReplayTarget, optString2);
    }

    private final GameTestStep.StartBackendValidation parseStartBackendValidation(JSONObject jSONObject, int i) {
        Pair<Integer, String> parseBackendReference;
        String optString;
        String optString2;
        if (jSONObject.has("backendId") || (((optString = jSONObject.optString("backendName")) != null && !StringsKt.isBlank(optString)) || ((optString2 = jSONObject.optString("backend")) != null && !StringsKt.isBlank(optString2)))) {
            parseBackendReference = parseBackendReference(jSONObject, i);
        } else {
            parseBackendReference = TuplesKt.to(null, null);
        }
        Integer component1 = parseBackendReference.component1();
        String component2 = parseBackendReference.component2();
        String optString3 = jSONObject.optString("validationName");
        if (StringsKt.isBlank(optString3)) {
            String optString4 = jSONObject.optString("sessionName");
            if (StringsKt.isBlank(optString4)) {
                optString4 = null;
            }
            optString3 = optString4;
        }
        String str = optString3;
        String optString5 = jSONObject.optString("provider");
        return new GameTestStep.StartBackendValidation(str, StringsKt.isBlank(optString5) ? null : optString5, component1, component2);
    }

    private final String normalizeAction(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return StringsKt.replace$default(StringsKt.replace$default(lowerCase, "-", "_", false, 4, (Object) null), " ", "_", false, 4, (Object) null);
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.miami.game.core.settings.game_test.GameTestStartTrigger toStartTrigger(java.lang.String r3) {
        /*
            r2 = this;
            java.lang.String r2 = r2.normalizeAction(r3)
            int r0 = r2.hashCode()
            switch(r0) {
                case -1081415738: goto L3d;
                case 868581750: goto L32;
                case 969034518: goto L29;
                case 1124382641: goto L20;
                case 1298681382: goto L17;
                case 1842494729: goto Lc;
                default: goto Lb;
            }
        Lb:
            goto L48
        Lc:
            java.lang.String r0 = "on_login"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L48
            com.miami.game.core.settings.game_test.GameTestStartTrigger r2 = com.miami.game.core.settings.game_test.GameTestStartTrigger.ON_LOGIN
            return r2
        L17:
            java.lang.String r0 = "on_manual"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L48
            goto L45
        L20:
            java.lang.String r0 = "immediate"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L48
            goto L3a
        L29:
            java.lang.String r0 = "game_ready"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L48
            goto L3a
        L32:
            java.lang.String r0 = "on_game_ready"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L48
        L3a:
            com.miami.game.core.settings.game_test.GameTestStartTrigger r2 = com.miami.game.core.settings.game_test.GameTestStartTrigger.ON_GAME_READY
            return r2
        L3d:
            java.lang.String r0 = "manual"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L48
        L45:
            com.miami.game.core.settings.game_test.GameTestStartTrigger r2 = com.miami.game.core.settings.game_test.GameTestStartTrigger.MANUAL
            return r2
        L48:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Unsupported startTrigger '"
            r0.<init>(r1)
            java.lang.StringBuilder r3 = r0.append(r3)
            java.lang.String r0 = "'"
            java.lang.StringBuilder r3 = r3.append(r0)
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.settings.game_test.GameTestScriptParser.toStartTrigger(java.lang.String):com.miami.game.core.settings.game_test.GameTestStartTrigger");
    }

    private final Pair<Integer, String> parseBackendReference(JSONObject jSONObject, int i) {
        Integer valueOf = jSONObject.has("backendId") ? Integer.valueOf(jSONObject.getInt("backendId")) : null;
        String optString = jSONObject.optString("backendName");
        if (StringsKt.isBlank(optString)) {
            String optString2 = jSONObject.optString("backend");
            optString = StringsKt.isBlank(optString2) ? null : optString2;
        }
        String str = optString;
        if (valueOf == null && str == null) {
            throw new IllegalArgumentException("Step #" + (i + 1) + " must contain 'backendId' or 'backendName'");
        }
        return TuplesKt.to(valueOf, str);
    }

    private final Pair<Integer, String> parseOptionalBackendReference(JSONObject jSONObject) {
        Integer valueOf = jSONObject.has("backendId") ? Integer.valueOf(jSONObject.getInt("backendId")) : null;
        String optString = jSONObject.optString("backendName");
        if (StringsKt.isBlank(optString)) {
            String optString2 = jSONObject.optString("backend");
            optString = StringsKt.isBlank(optString2) ? null : optString2;
        }
        return TuplesKt.to(valueOf, optString);
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.miami.game.core.settings.game_test.BackendMessageMatcher parseBackendMessageMatcher(org.json.JSONObject r13, int r14, java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 394
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.settings.game_test.GameTestScriptParser.parseBackendMessageMatcher(org.json.JSONObject, int, java.lang.String):com.miami.game.core.settings.game_test.BackendMessageMatcher");
    }

    private final String extractRawMessage(JSONObject jSONObject, String str) {
        if (!jSONObject.has(str)) {
            return "";
        }
        Object obj = jSONObject.get(str);
        return obj instanceof String ? (String) obj : obj.toString();
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.miami.game.core.settings.game_test.BackendReplayTarget optReplayTarget(org.json.JSONObject r3, int r4) {
        /*
            r2 = this;
            java.lang.String r0 = "target"
            java.lang.String r3 = r3.optString(r0)
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            boolean r0 = kotlin.text.StringsKt.isBlank(r3)
            if (r0 == 0) goto L10
            java.lang.String r3 = "UI"
        L10:
            java.lang.String r3 = (java.lang.String) r3
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            java.lang.String r2 = r2.normalizeAction(r3)
            int r0 = r2.hashCode()
            switch(r0) {
                case -1421272810: goto L49;
                case -1109783726: goto L40;
                case 3732: goto L35;
                case 107332: goto L2c;
                case 3029889: goto L21;
                default: goto L20;
            }
        L20:
            goto L54
        L21:
            java.lang.String r0 = "both"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L54
            com.miami.game.core.settings.game_test.BackendReplayTarget r2 = com.miami.game.core.settings.game_test.BackendReplayTarget.BOTH
            return r2
        L2c:
            java.lang.String r0 = "log"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L54
            goto L51
        L35:
            java.lang.String r0 = "ui"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L54
            com.miami.game.core.settings.game_test.BackendReplayTarget r2 = com.miami.game.core.settings.game_test.BackendReplayTarget.UI
            return r2
        L40:
            java.lang.String r0 = "validator"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L54
            goto L51
        L49:
            java.lang.String r0 = "validate"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L54
        L51:
            com.miami.game.core.settings.game_test.BackendReplayTarget r2 = com.miami.game.core.settings.game_test.BackendReplayTarget.VALIDATOR
            return r2
        L54:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            int r4 = r4 + 1
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Step #"
            r0.<init>(r1)
            java.lang.StringBuilder r4 = r0.append(r4)
            java.lang.String r0 = " contains unsupported target '"
            java.lang.StringBuilder r4 = r4.append(r0)
            java.lang.StringBuilder r3 = r4.append(r3)
            java.lang.String r4 = "'"
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.settings.game_test.GameTestScriptParser.optReplayTarget(org.json.JSONObject, int):com.miami.game.core.settings.game_test.BackendReplayTarget");
    }

    private final String requireString(JSONObject jSONObject, String str, int i) {
        String optString = jSONObject.optString(str);
        if (StringsKt.isBlank(optString)) {
            throw new IllegalArgumentException("Step #" + (i + 1) + " must contain a non-empty '" + str + "'");
        }
        Intrinsics.checkNotNullExpressionValue(optString, "ifBlank(...)");
        return optString;
    }

    private final int requireInt(JSONObject jSONObject, String str, int i) {
        if (!jSONObject.has(str)) {
            throw new IllegalArgumentException("Step #" + (i + 1) + " must contain '" + str + "'");
        }
        return jSONObject.getInt(str);
    }

    private final int requirePositiveInt(JSONObject jSONObject, String str, int i) {
        int requireInt = requireInt(jSONObject, str, i);
        if (requireInt > 0) {
            return requireInt;
        }
        throw new IllegalArgumentException("Step #" + (i + 1) + " must contain a positive '" + str + "'");
    }

    private final long requireNonNegativeLong(JSONObject jSONObject, String str, int i) {
        if (!jSONObject.has(str)) {
            throw new IllegalArgumentException("Step #" + (i + 1) + " must contain '" + str + "'");
        }
        long j = jSONObject.getLong(str);
        if (j >= 0) {
            return j;
        }
        throw new IllegalArgumentException("Step #" + (i + 1) + " must contain a non-negative '" + str + "'");
    }

    private final double requirePercent(JSONObject jSONObject, String str, int i) {
        if (!jSONObject.has(str)) {
            throw new IllegalArgumentException("Step #" + (i + 1) + " must contain '" + str + "'");
        }
        double d = jSONObject.getDouble(str);
        if (d < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || d > 100.0d) {
            throw new IllegalArgumentException("Step #" + (i + 1) + " must contain '" + str + "' in range 0..100");
        }
        return d;
    }

    private final long optNonNegativeLong(JSONObject jSONObject, String str, long j, int i) {
        if (jSONObject.has(str)) {
            long j2 = jSONObject.getLong(str);
            if (j2 >= 0) {
                return j2;
            }
            throw new IllegalArgumentException("Step #" + (i + 1) + " must contain a non-negative '" + str + "'");
        }
        return j;
    }

    private final long optPositiveLong(JSONObject jSONObject, String str, long j, int i) {
        if (jSONObject.has(str)) {
            long j2 = jSONObject.getLong(str);
            if (j2 > 0) {
                return j2;
            }
            throw new IllegalArgumentException("Step #" + (i + 1) + " must contain a positive '" + str + "'");
        }
        return j;
    }

    private final int optNonNegativeInt(JSONObject jSONObject, String str, int i, int i2) {
        if (jSONObject.has(str)) {
            int i3 = jSONObject.getInt(str);
            if (i3 >= 0) {
                return i3;
            }
            throw new IllegalArgumentException("Step #" + (i2 + 1) + " must contain a non-negative '" + str + "'");
        }
        return i;
    }

    static Long optTimeoutMs$default(GameTestScriptParser gameTestScriptParser, JSONObject jSONObject, int i, long j, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            j = 10000;
        }
        return gameTestScriptParser.optTimeoutMs(jSONObject, i, j);
    }

    private final Long optTimeoutMs(JSONObject jSONObject, int i, long j) {
        if (!jSONObject.has("timeoutMs")) {
            return Long.valueOf(j);
        }
        long j2 = jSONObject.getLong("timeoutMs");
        if (j2 < 0) {
            throw new IllegalArgumentException("Step #" + (i + 1) + " must contain a non-negative 'timeoutMs'");
        }
        Long valueOf = Long.valueOf(j2);
        if (valueOf.longValue() > 0) {
            return valueOf;
        }
        return null;
    }
}

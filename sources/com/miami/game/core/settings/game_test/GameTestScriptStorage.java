package com.miami.game.core.settings.game_test;

import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.net.Uri;
import android.util.Log;
import androidx.preference.PreferenceManager;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007b\u0002\b\bJ\u0016\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0006\u001a\u00020\u0007H\u0007b\u0002\b\bJ\u001c\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000eH\u0007b\u0002\b\bJ\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u00102\u0006\u0010\u0006\u001a\u00020\u0007H\u0007b\u0002\b\bJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J&\u0010\u0012\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002J\"\u0010\u0016\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0014H\u0002J\u001a\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0014H\u0002J\u001a\u0010\u001b\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0018\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u0014H\u0002J\u0010\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0014H\u0002R\u000e\u0010\u001f\u001a\u00020\u0014X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082T¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/miami/game/core/settings/game_test/GameTestScriptStorage;", "", "<init>", "()V", "shouldAutoRun", "", "context", "Landroid/content/Context;", "Lkotlin/jvm/JvmStatic;", "loadActiveScript", "Lcom/miami/game/core/settings/game_test/LoadedGameTestScript;", "importScript", "Lcom/miami/game/core/settings/game_test/GameTestSavedScript;", "uri", "Landroid/net/Uri;", "listImportedScripts", "", "readBundledScript", "readImportedScript", "activeImportedScriptFileName", "", "importedScriptName", "readImportedScriptFile", "fileName", "displayName", "resolveImportedScriptFile", "Ljava/io/File;", "queryDisplayName", "createUniqueImportedScriptFile", "destinationDir", "sanitizeImportedScriptFileName", "TAG", "MAX_IMPORTED_SCRIPT_FILE_NAME_LENGTH", "", "settings"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class GameTestScriptStorage {
    public static final GameTestScriptStorage INSTANCE = new GameTestScriptStorage();
    private static final int MAX_IMPORTED_SCRIPT_FILE_NAME_LENGTH = 96;
    private static final String TAG = "GameTestScriptStorage";

    private GameTestScriptStorage() {
    }

    @JvmStatic
    public static final boolean shouldAutoRun(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return PreferenceManager.getDefaultSharedPreferences(context).getBoolean(GameTestScriptPreferences.AUTO_RUN_KEY, false);
    }

    @JvmStatic
    public static final LoadedGameTestScript loadActiveScript(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        boolean z = defaultSharedPreferences.getBoolean(GameTestScriptPreferences.USE_IMPORTED_KEY, false);
        String string = defaultSharedPreferences.getString(GameTestScriptPreferences.IMPORTED_SCRIPT_NAME_KEY, null);
        String string2 = defaultSharedPreferences.getString(GameTestScriptPreferences.ACTIVE_IMPORTED_SCRIPT_FILE_KEY, null);
        if (z) {
            LoadedGameTestScript readImportedScript = INSTANCE.readImportedScript(context, string2, string);
            if (readImportedScript != null) {
                return readImportedScript;
            }
            Log.w(TAG, "Imported test script is selected but missing, falling back to bundled asset");
        }
        return INSTANCE.readBundledScript(context);
    }

    @JvmStatic
    public static final GameTestSavedScript importScript(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        InputStream openInputStream = context.getContentResolver().openInputStream(uri);
        if (openInputStream != null) {
            Charset UTF_8 = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
            InputStreamReader inputStreamReader = new InputStreamReader(openInputStream, UTF_8);
            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
            try {
                String readText = TextStreamsKt.readText(bufferedReader);
                CloseableKt.closeFinally(bufferedReader, null);
                if (readText != null) {
                    GameTestScript parse = GameTestScriptParser.parse(readText);
                    File file = new File(context.getFilesDir(), GameTestScriptPreferences.IMPORTED_SCRIPTS_DIR);
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    GameTestScriptStorage gameTestScriptStorage = INSTANCE;
                    String queryDisplayName = gameTestScriptStorage.queryDisplayName(context, uri);
                    if (queryDisplayName == null) {
                        String lastPathSegment = uri.getLastPathSegment();
                        String substringAfterLast$default = lastPathSegment != null ? StringsKt.substringAfterLast$default(lastPathSegment, '/', (String) null, 2, (Object) null) : null;
                        queryDisplayName = substringAfterLast$default == null ? parse.getName() + ".json" : substringAfterLast$default;
                    }
                    File createUniqueImportedScriptFile = gameTestScriptStorage.createUniqueImportedScriptFile(file, queryDisplayName);
                    Charset UTF_82 = StandardCharsets.UTF_8;
                    Intrinsics.checkNotNullExpressionValue(UTF_82, "UTF_8");
                    FilesKt.writeText(createUniqueImportedScriptFile, readText, UTF_82);
                    createUniqueImportedScriptFile.setLastModified(System.currentTimeMillis());
                    String name = createUniqueImportedScriptFile.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    String name2 = createUniqueImportedScriptFile.getName();
                    Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                    return new GameTestSavedScript(name, name2, createUniqueImportedScriptFile.lastModified());
                }
            } finally {
            }
        }
        throw new IllegalArgumentException("Unable to read selected test script");
    }

    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.List<com.miami.game.core.settings.game_test.GameTestSavedScript> listImportedScripts(android.content.Context r10) {
        /*
            Method dump skipped, instructions count: 390
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.settings.game_test.GameTestScriptStorage.listImportedScripts(android.content.Context):java.util.List");
    }

    public static final boolean listImportedScripts$lambda$1$0(File file) {
        if (file.isFile()) {
            Intrinsics.checkNotNull(file);
            return StringsKt.equals(FilesKt.getExtension(file), "json", true);
        }
        return false;
    }

    private final LoadedGameTestScript readBundledScript(Context context) {
        Object m9987constructorimpl;
        try {
            Result.Companion companion = Result.Companion;
            GameTestScriptStorage gameTestScriptStorage = this;
            InputStream open = context.getAssets().open(GameTestScriptPreferences.BUNDLED_SCRIPT_ASSET_PATH);
            Intrinsics.checkNotNullExpressionValue(open, "open(...)");
            Charset UTF_8 = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
            InputStreamReader inputStreamReader = new InputStreamReader(open, UTF_8);
            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
            String readText = TextStreamsKt.readText(bufferedReader);
            CloseableKt.closeFinally(bufferedReader, null);
            m9987constructorimpl = Result.m9987constructorimpl(new LoadedGameTestScript(GameTestScriptPreferences.BUNDLED_SCRIPT_FILE_NAME, "bundled", GameTestScriptParser.parse(readText)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            m9987constructorimpl = Result.m9987constructorimpl(ResultKt.createFailure(th));
        }
        Throwable m9990exceptionOrNullimpl = Result.m9990exceptionOrNullimpl(m9987constructorimpl);
        if (m9990exceptionOrNullimpl != null) {
            Log.w(TAG, "Unable to load bundled test script", m9990exceptionOrNullimpl);
        }
        return Result.m9993isFailureimpl(m9987constructorimpl) ? null : m9987constructorimpl;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.miami.game.core.settings.game_test.LoadedGameTestScript readImportedScript(android.content.Context r3, java.lang.String r4, java.lang.String r5) {
        /*
            r2 = this;
            r2 = 0
            if (r4 == 0) goto L27
            r0 = r4
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            boolean r0 = kotlin.text.StringsKt.isBlank(r0)
            if (r0 != 0) goto Ld
            goto Le
        Ld:
            r4 = r2
        Le:
            if (r4 == 0) goto L27
            com.miami.game.core.settings.game_test.GameTestScriptStorage r0 = com.miami.game.core.settings.game_test.GameTestScriptStorage.INSTANCE
            if (r5 == 0) goto L21
            r1 = r5
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            boolean r1 = kotlin.text.StringsKt.isBlank(r1)
            if (r1 != 0) goto L1e
            goto L1f
        L1e:
            r5 = r2
        L1f:
            if (r5 != 0) goto L22
        L21:
            r5 = r4
        L22:
            com.miami.game.core.settings.game_test.LoadedGameTestScript r4 = r0.readImportedScriptFile(r3, r4, r5)
            goto L28
        L27:
            r4 = r2
        L28:
            if (r4 == 0) goto L2b
            return r4
        L2b:
            java.util.List r4 = listImportedScripts(r3)
            java.lang.Object r4 = kotlin.collections.CollectionsKt.firstOrNull(r4)
            com.miami.game.core.settings.game_test.GameTestSavedScript r4 = (com.miami.game.core.settings.game_test.GameTestSavedScript) r4
            if (r4 == 0) goto L45
            com.miami.game.core.settings.game_test.GameTestScriptStorage r2 = com.miami.game.core.settings.game_test.GameTestScriptStorage.INSTANCE
            java.lang.String r5 = r4.getFileName()
            java.lang.String r4 = r4.getDisplayName()
            com.miami.game.core.settings.game_test.LoadedGameTestScript r2 = r2.readImportedScriptFile(r3, r5, r4)
        L45:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.settings.game_test.GameTestScriptStorage.readImportedScript(android.content.Context, java.lang.String, java.lang.String):com.miami.game.core.settings.game_test.LoadedGameTestScript");
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.miami.game.core.settings.game_test.LoadedGameTestScript readImportedScriptFile(android.content.Context r3, java.lang.String r4, java.lang.String r5) {
        /*
            r2 = this;
            r0 = 0
            kotlin.Result$Companion r1 = kotlin.Result.Companion     // Catch: java.lang.Throwable -> L30
            r1 = r2
            com.miami.game.core.settings.game_test.GameTestScriptStorage r1 = (com.miami.game.core.settings.game_test.GameTestScriptStorage) r1     // Catch: java.lang.Throwable -> L30
            java.io.File r2 = r2.resolveImportedScriptFile(r3, r4)     // Catch: java.lang.Throwable -> L30
            if (r2 != 0) goto Le
        Lc:
            r3 = r0
            goto L2b
        Le:
            boolean r3 = r2.exists()     // Catch: java.lang.Throwable -> L30
            if (r3 != 0) goto L15
            goto Lc
        L15:
            java.nio.charset.Charset r3 = java.nio.charset.StandardCharsets.UTF_8     // Catch: java.lang.Throwable -> L30
            java.lang.String r1 = "UTF_8"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r1)     // Catch: java.lang.Throwable -> L30
            java.lang.String r2 = kotlin.io.FilesKt.readText(r2, r3)     // Catch: java.lang.Throwable -> L30
            com.miami.game.core.settings.game_test.GameTestScript r2 = com.miami.game.core.settings.game_test.GameTestScriptParser.parse(r2)     // Catch: java.lang.Throwable -> L30
            com.miami.game.core.settings.game_test.LoadedGameTestScript r3 = new com.miami.game.core.settings.game_test.LoadedGameTestScript     // Catch: java.lang.Throwable -> L30
            java.lang.String r1 = "imported"
            r3.<init>(r5, r1, r2)     // Catch: java.lang.Throwable -> L30
        L2b:
            java.lang.Object r2 = kotlin.Result.m9987constructorimpl(r3)     // Catch: java.lang.Throwable -> L30
            goto L3b
        L30:
            r2 = move-exception
            kotlin.Result$Companion r3 = kotlin.Result.Companion
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r2)
            java.lang.Object r2 = kotlin.Result.m9987constructorimpl(r2)
        L3b:
            java.lang.Throwable r3 = kotlin.Result.m9990exceptionOrNullimpl(r2)
            if (r3 == 0) goto L5b
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r1 = "Unable to load imported test script '"
            r5.<init>(r1)
            java.lang.StringBuilder r4 = r5.append(r4)
            java.lang.String r5 = "'"
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.String r4 = r4.toString()
            java.lang.String r5 = "GameTestScriptStorage"
            android.util.Log.w(r5, r4, r3)
        L5b:
            boolean r3 = kotlin.Result.m9993isFailureimpl(r2)
            if (r3 == 0) goto L62
            goto L63
        L62:
            r0 = r2
        L63:
            com.miami.game.core.settings.game_test.LoadedGameTestScript r0 = (com.miami.game.core.settings.game_test.LoadedGameTestScript) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.settings.game_test.GameTestScriptStorage.readImportedScriptFile(android.content.Context, java.lang.String, java.lang.String):com.miami.game.core.settings.game_test.LoadedGameTestScript");
    }

    private final File resolveImportedScriptFile(Context context, String str) {
        String obj = StringsKt.trim((CharSequence) str).toString();
        String str2 = obj;
        if (str2.length() == 0 || StringsKt.contains$default((CharSequence) str2, '/', false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str2, (char) AbstractJsonLexerKt.STRING_ESC, false, 2, (Object) null)) {
            return null;
        }
        if (Intrinsics.areEqual(obj, GameTestScriptPreferences.IMPORTED_SCRIPT_FILE_NAME)) {
            return new File(new File(context.getFilesDir(), GameTestScriptPreferences.IMPORTED_SCRIPT_DIR), GameTestScriptPreferences.IMPORTED_SCRIPT_FILE_NAME);
        }
        return new File(new File(context.getFilesDir(), GameTestScriptPreferences.IMPORTED_SCRIPTS_DIR), obj);
    }

    private final String queryDisplayName(Context context, Uri uri) {
        int columnIndex;
        String string;
        Cursor query = context.getContentResolver().query(uri, new String[]{"_display_name"}, null, null, null);
        if (query == null) {
            return null;
        }
        Cursor cursor = query;
        try {
            Cursor cursor2 = cursor;
            if (cursor2.moveToFirst() && (columnIndex = cursor2.getColumnIndex("_display_name")) != -1) {
                string = cursor2.getString(columnIndex);
                CloseableKt.closeFinally(cursor, null);
                return string;
            }
            string = null;
            CloseableKt.closeFinally(cursor, null);
            return string;
        } finally {
        }
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.io.File createUniqueImportedScriptFile(java.io.File r7, java.lang.String r8) {
        /*
            r6 = this;
            java.lang.String r6 = r6.sanitizeImportedScriptFileName(r8)
            java.lang.String r8 = "imported_game_test_script.json"
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r8)
            if (r8 == 0) goto L1b
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r0 = "saved_"
            r8.<init>(r0)
            java.lang.StringBuilder r6 = r8.append(r6)
            java.lang.String r6 = r6.toString()
        L1b:
            r0 = r6
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r4 = 6
            r5 = 0
            r1 = 46
            r2 = 0
            r3 = 0
            int r8 = kotlin.text.StringsKt.lastIndexOf$default(r0, r1, r2, r3, r4, r5)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            r0 = r8
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r0 <= 0) goto L36
            goto L37
        L36:
            r8 = 0
        L37:
            java.lang.String r0 = "substring(...)"
            if (r8 == 0) goto L4c
            r1 = r8
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r2 = 0
            java.lang.String r1 = r6.substring(r2, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            if (r1 != 0) goto L4d
        L4c:
            r1 = r6
        L4d:
            if (r8 == 0) goto L5e
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            java.lang.String r8 = r6.substring(r8)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r0)
            if (r8 != 0) goto L60
        L5e:
            java.lang.String r8 = ".json"
        L60:
            java.io.File r0 = new java.io.File
            r0.<init>(r7, r6)
            r6 = 2
        L66:
            boolean r2 = r0.exists()
            if (r2 == 0) goto L8f
            java.io.File r0 = new java.io.File
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.StringBuilder r2 = r2.append(r1)
            java.lang.String r3 = "_"
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r2 = r2.append(r6)
            java.lang.StringBuilder r2 = r2.append(r8)
            java.lang.String r2 = r2.toString()
            r0.<init>(r7, r2)
            int r6 = r6 + 1
            goto L66
        L8f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.settings.game_test.GameTestScriptStorage.createUniqueImportedScriptFile(java.io.File, java.lang.String):java.io.File");
    }

    private final String sanitizeImportedScriptFileName(String str) {
        String substringAfterLast$default = StringsKt.substringAfterLast$default(StringsKt.substringAfterLast$default(StringsKt.trim((CharSequence) str).toString(), '/', (String) null, 2, (Object) null), (char) AbstractJsonLexerKt.STRING_ESC, (String) null, 2, (Object) null);
        if (StringsKt.isBlank(substringAfterLast$default)) {
            substringAfterLast$default = "game_test_script.json";
        }
        String str2 = substringAfterLast$default;
        ArrayList arrayList = new ArrayList(str2.length());
        for (int i = 0; i < str2.length(); i++) {
            char charAt = str2.charAt(i);
            if (!Character.isLetterOrDigit(charAt) && charAt != '.' && charAt != '_' && charAt != '-' && charAt != ' ') {
                charAt = '_';
            }
            arrayList.add(Character.valueOf(charAt));
        }
        String trim = StringsKt.trim(new Regex("\\s+").replace(CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, null, 62, null), "_"), '_', '.');
        if (StringsKt.isBlank(trim)) {
            trim = "game_test_script";
        }
        String str3 = trim;
        if (!StringsKt.endsWith(str3, ".json", true)) {
            str3 = str3 + ".json";
        }
        if (str3.length() <= 96) {
            return str3;
        }
        return StringsKt.take(str3, 91) + ".json";
    }
}

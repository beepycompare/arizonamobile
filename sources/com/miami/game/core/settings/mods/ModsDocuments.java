package com.miami.game.core.settings.mods;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.provider.DocumentsContract;
import androidx.media3.extractor.text.ttml.TtmlNode;
import coil3.network.internal.UtilsKt;
import com.arizonagames.feature.minigames.fishinggame.FishingGameProtocol;
import java.io.BufferedWriter;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u001eB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u000f\u001a\n \n*\u0004\u0018\u00010\u00050\u00052\u0006\u0010\u0010\u001a\u00020\u000eH\u0002J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000eJ$\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0016\b\u0002\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0018J$\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0016\b\u0002\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0018J\u0010\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u001dH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\r\u001a\n \n*\u0004\u0018\u00010\u000e0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/miami/game/core/settings/mods/ModsDocuments;", "", "context", "Landroid/content/Context;", "tree", "Landroid/net/Uri;", "<init>", "(Landroid/content/Context;Landroid/net/Uri;)V", "resolver", "Landroid/content/ContentResolver;", "kotlin.jvm.PlatformType", "getResolver", "()Landroid/content/ContentResolver;", "rootId", "", "uri", TtmlNode.ATTR_ID, "appendErrorLog", "", "message", FishingGameProtocol.REJECT_INVENTORY, "", "Lcom/miami/game/core/settings/mods/ModsDocuments$Entry;", "progress", "Lkotlin/Function1;", "", "createStarterIfEmpty", "requireComplete", "cursor", "Landroid/database/Cursor;", "Entry", "settings"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ModsDocuments {
    private final Context context;
    private final String rootId;
    private final Uri tree;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001c\u001a\u00020\bHÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0016JN\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010 J\u0014\u0010!\u001a\u00020\b2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010#\u001a\u00020$HÖ\u0081\u0004J\n\u0010%\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0018\u0010\u0016¨\u0006&"}, d2 = {"Lcom/miami/game/core/settings/mods/ModsDocuments$Entry;", "", "path", "", TtmlNode.ATTR_ID, "uri", "Landroid/net/Uri;", "directory", "", "size", "", "modified", "<init>", "(Ljava/lang/String;Ljava/lang/String;Landroid/net/Uri;ZLjava/lang/Long;Ljava/lang/Long;)V", "getPath", "()Ljava/lang/String;", "getId", "getUri", "()Landroid/net/Uri;", "getDirectory", "()Z", "getSize", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getModified", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Landroid/net/Uri;ZLjava/lang/Long;Ljava/lang/Long;)Lcom/miami/game/core/settings/mods/ModsDocuments$Entry;", "equals", "other", "hashCode", "", "toString", "settings"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Entry {
        private final boolean directory;
        private final String id;
        private final Long modified;
        private final String path;
        private final Long size;
        private final Uri uri;

        public static Entry copy$default(Entry entry, String str, String str2, Uri uri, boolean z, Long l, Long l2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = entry.path;
            }
            if ((i & 2) != 0) {
                str2 = entry.id;
            }
            if ((i & 4) != 0) {
                uri = entry.uri;
            }
            if ((i & 8) != 0) {
                z = entry.directory;
            }
            if ((i & 16) != 0) {
                l = entry.size;
            }
            if ((i & 32) != 0) {
                l2 = entry.modified;
            }
            Long l3 = l;
            Long l4 = l2;
            return entry.copy(str, str2, uri, z, l3, l4);
        }

        public final String component1() {
            return this.path;
        }

        public final String component2() {
            return this.id;
        }

        public final Uri component3() {
            return this.uri;
        }

        public final boolean component4() {
            return this.directory;
        }

        public final Long component5() {
            return this.size;
        }

        public final Long component6() {
            return this.modified;
        }

        public final Entry copy(String path, String id, Uri uri, boolean z, Long l, Long l2) {
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(uri, "uri");
            return new Entry(path, id, uri, z, l, l2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Entry) {
                Entry entry = (Entry) obj;
                return Intrinsics.areEqual(this.path, entry.path) && Intrinsics.areEqual(this.id, entry.id) && Intrinsics.areEqual(this.uri, entry.uri) && this.directory == entry.directory && Intrinsics.areEqual(this.size, entry.size) && Intrinsics.areEqual(this.modified, entry.modified);
            }
            return false;
        }

        public int hashCode() {
            int hashCode = ((((((this.path.hashCode() * 31) + this.id.hashCode()) * 31) + this.uri.hashCode()) * 31) + Boolean.hashCode(this.directory)) * 31;
            Long l = this.size;
            int hashCode2 = (hashCode + (l == null ? 0 : l.hashCode())) * 31;
            Long l2 = this.modified;
            return hashCode2 + (l2 != null ? l2.hashCode() : 0);
        }

        public String toString() {
            String str = this.path;
            String str2 = this.id;
            Uri uri = this.uri;
            boolean z = this.directory;
            Long l = this.size;
            return "Entry(path=" + str + ", id=" + str2 + ", uri=" + uri + ", directory=" + z + ", size=" + l + ", modified=" + this.modified + ")";
        }

        public Entry(String path, String id, Uri uri, boolean z, Long l, Long l2) {
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(uri, "uri");
            this.path = path;
            this.id = id;
            this.uri = uri;
            this.directory = z;
            this.size = l;
            this.modified = l2;
        }

        public final boolean getDirectory() {
            return this.directory;
        }

        public final String getId() {
            return this.id;
        }

        public final String getPath() {
            return this.path;
        }

        public final Uri getUri() {
            return this.uri;
        }

        public final Long getModified() {
            return this.modified;
        }

        public final Long getSize() {
            return this.size;
        }
    }

    public ModsDocuments(Context context, Uri tree) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tree, "tree");
        this.context = context;
        this.tree = tree;
        this.rootId = DocumentsContract.getTreeDocumentId(tree);
    }

    private final ContentResolver getResolver() {
        return this.context.getContentResolver();
    }

    private final Uri uri(String str) {
        return DocumentsContract.buildDocumentUriUsingTree(this.tree, str);
    }

    public final void appendErrorLog(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        BufferedWriter query = getResolver().query(DocumentsContract.buildChildDocumentsUriUsingTree(this.tree, this.rootId), new String[]{"document_id", "_display_name", "mime_type"}, null, null, null);
        try {
            Cursor cursor = query;
            if (cursor == null) {
                throw new IllegalStateException("Cannot list mods log directory".toString());
            }
            requireComplete(cursor);
            Uri uri = null;
            while (cursor.moveToNext()) {
                if (StringsKt.equals(cursor.getString(1), "mod_errors.log", true)) {
                    if (uri != null) {
                        throw new IllegalStateException("Ambiguous mods error log filename".toString());
                    }
                    if (Intrinsics.areEqual(cursor.getString(2), "vnd.android.document/directory")) {
                        throw new IllegalStateException("Mods log is a directory".toString());
                    }
                    String string = cursor.getString(0);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    uri = uri(string);
                }
            }
            requireComplete(cursor);
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(query, null);
            if (uri == null) {
                ContentResolver resolver = getResolver();
                String rootId = this.rootId;
                Intrinsics.checkNotNullExpressionValue(rootId, "rootId");
                uri = DocumentsContract.createDocument(resolver, uri(rootId), UtilsKt.MIME_TYPE_TEXT_PLAIN, "mod_errors.log");
                if (uri == null) {
                    throw new IllegalStateException("Cannot create mods error log".toString());
                }
            }
            OutputStream openOutputStream = getResolver().openOutputStream(uri, "wa");
            if (openOutputStream == null) {
                throw new IllegalStateException("Cannot append mods error log".toString());
            }
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(openOutputStream, Charsets.UTF_8);
            query = outputStreamWriter instanceof BufferedWriter ? (BufferedWriter) outputStreamWriter : new BufferedWriter(outputStreamWriter, 8192);
            try {
                query.append((CharSequence) message).append('\n');
                CloseableKt.closeFinally(query, null);
            } finally {
            }
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    public static List inventory$default(ModsDocuments modsDocuments, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            function1 = null;
        }
        return modsDocuments.inventory(function1);
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.miami.game.core.settings.mods.ModsDocuments.Entry> inventory(kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r27) {
        /*
            Method dump skipped, instructions count: 472
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.settings.mods.ModsDocuments.inventory(kotlin.jvm.functions.Function1):java.util.List");
    }

    public static List createStarterIfEmpty$default(ModsDocuments modsDocuments, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            function1 = null;
        }
        return modsDocuments.createStarterIfEmpty(function1);
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.miami.game.core.settings.mods.ModsDocuments.Entry> createStarterIfEmpty(kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r10) {
        /*
            r9 = this;
            java.util.List r10 = r9.inventory(r10)
            r0 = r10
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            boolean r1 = r0 instanceof java.util.Collection
            if (r1 == 0) goto L15
            r1 = r0
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L15
            goto L3c
        L15:
            java.util.Iterator r1 = r0.iterator()
        L19:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L3c
            java.lang.Object r2 = r1.next()
            com.miami.game.core.settings.mods.ModsDocuments$Entry r2 = (com.miami.game.core.settings.mods.ModsDocuments.Entry) r2
            boolean r3 = r2.getDirectory()
            if (r3 == 0) goto L3b
            com.miami.game.core.settings.mods.ModsPolicy r3 = com.miami.game.core.settings.mods.ModsPolicy.INSTANCE
            java.util.List r3 = r3.getStarterDirectories()
            java.lang.String r2 = r2.getPath()
            boolean r2 = r3.contains(r2)
            if (r2 != 0) goto L19
        L3b:
            return r10
        L3c:
            r10 = 1
            kotlin.Pair[] r10 = new kotlin.Pair[r10]
            java.lang.String r1 = r9.rootId
            java.lang.String r2 = "rootId"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            android.net.Uri r1 = r9.uri(r1)
            java.lang.String r2 = ""
            kotlin.Pair r1 = kotlin.TuplesKt.to(r2, r1)
            r3 = 0
            r10[r3] = r1
            java.util.HashMap r10 = kotlin.collections.MapsKt.hashMapOf(r10)
            java.util.Iterator r0 = r0.iterator()
        L5b:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L76
            java.lang.Object r1 = r0.next()
            com.miami.game.core.settings.mods.ModsDocuments$Entry r1 = (com.miami.game.core.settings.mods.ModsDocuments.Entry) r1
            r3 = r10
            java.util.Map r3 = (java.util.Map) r3
            java.lang.String r4 = r1.getPath()
            android.net.Uri r1 = r1.getUri()
            r3.put(r4, r1)
            goto L5b
        L76:
            com.miami.game.core.settings.mods.ModsPolicy r0 = com.miami.game.core.settings.mods.ModsPolicy.INSTANCE
            java.util.List r0 = r0.getStarterDirectories()
            java.util.Iterator r0 = r0.iterator()
        L80:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto Lc3
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            r3 = r10
            java.util.Map r3 = (java.util.Map) r3
            boolean r4 = r3.containsKey(r1)
            if (r4 != 0) goto L80
            r4 = 47
            java.lang.String r5 = kotlin.text.StringsKt.substringBeforeLast(r1, r4, r2)
            java.lang.Object r5 = kotlin.collections.MapsKt.getValue(r3, r5)
            android.net.Uri r5 = (android.net.Uri) r5
            android.content.ContentResolver r6 = r9.getResolver()
            r7 = 2
            r8 = 0
            java.lang.String r4 = kotlin.text.StringsKt.substringAfterLast$default(r1, r4, r8, r7, r8)
            java.lang.String r7 = "vnd.android.document/directory"
            android.net.Uri r4 = android.provider.DocumentsContract.createDocument(r6, r5, r7, r4)
            if (r4 == 0) goto Lb7
            r3.put(r1, r4)
            goto L80
        Lb7:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "Cannot create mod directory"
            java.lang.String r10 = r10.toString()
            r9.<init>(r10)
            throw r9
        Lc3:
            java.util.List r9 = kotlin.collections.CollectionsKt.emptyList()
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.settings.mods.ModsDocuments.createStarterIfEmpty(kotlin.jvm.functions.Function1):java.util.List");
    }

    private final void requireComplete(Cursor cursor) {
        Bundle extras = cursor.getExtras();
        if (extras.getBoolean("loading", false)) {
            throw new IllegalStateException("Mod directory is still loading".toString());
        }
        if (extras.getString("error") != null) {
            throw new IllegalStateException("Cannot list mod directory: provider error".toString());
        }
    }
}

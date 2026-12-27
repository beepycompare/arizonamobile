package com.arizona.launcher.updater.archive.model;

import androidx.media3.extractor.text.ttml.TtmlNode;
import com.arizona.launcher.updater.archive.commit.ArchivePackageCommitter;
import com.arizona.launcher.updater.archive.manifest.OriginalTzArchiveManifestParser;
import com.google.firebase.messaging.Constants;
import java.net.URI;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0010J\u000e\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0007J\u0016\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0010J\u000e\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0007J\u000e\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u0010J\u000e\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0010J\u000e\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u0010J\u0018\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0010H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b!\u0012\b\b\"\u0012\u0004\b\u0003\u0010\u0002¨\u0006 "}, d2 = {"Lcom/arizona/launcher/updater/archive/model/ArchiveModelRules;", "", "<init>", "()V", "CURRENT_SCHEMA_VERSION", "", "MAX_ARCHIVE_SIZE_EXCLUSIVE", "", "MAX_UNSIGNED_CRC32", "packageIdRegex", "Lkotlin/text/Regex;", "encodedUnsafePathToken", "SHA256_HEX", "requirePackageId", "", TtmlNode.ATTR_ID, "", "requireManifestVersion", "version", "requireArchiveSize", "size", "requireNonNegativeSize", Constants.ScionAnalytics.PARAM_LABEL, "requireUnsignedCrc32", "crc32", "requireSha256Hex", "value", "requirePackageUrl", "entryTarget", "entryPath", "requireSafeSegments", "path", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ArchiveModelRules {
    public static final int $stable = 0;
    public static final int CURRENT_SCHEMA_VERSION = 2;
    public static final long MAX_ARCHIVE_SIZE_EXCLUSIVE = 500000000;
    public static final long MAX_UNSIGNED_CRC32 = 4294967295L;
    public static final ArchiveModelRules INSTANCE = new ArchiveModelRules();
    private static final Regex packageIdRegex = new Regex("[A-Za-z0-9][A-Za-z0-9._-]{0,95}");
    private static final Regex encodedUnsafePathToken = new Regex("%(?:2e|2f|5c)", RegexOption.IGNORE_CASE);
    private static final Regex SHA256_HEX = new Regex("[0-9a-fA-F]{64}");

    private ArchiveModelRules() {
    }

    public final void requirePackageId(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        Regex regex = packageIdRegex;
        if (regex.matches(id)) {
            return;
        }
        throw new IllegalArgumentException(("package id must match " + regex.getPattern()).toString());
    }

    public final void requireManifestVersion(String version) {
        Intrinsics.checkNotNullParameter(version, "version");
        String str = version;
        if (StringsKt.isBlank(str) || !Intrinsics.areEqual(version, StringsKt.trim((CharSequence) str).toString()) || version.length() > 128) {
            throw new IllegalArgumentException("manifestVersion must be a non-blank trimmed string up to 128 characters".toString());
        }
        for (int i = 0; i < str.length(); i++) {
            if (Character.isISOControl(str.charAt(i))) {
                throw new IllegalArgumentException("manifestVersion must not contain control characters".toString());
            }
        }
    }

    public final void requireArchiveSize(long j) {
        if (j <= 0) {
            throw new IllegalArgumentException("archive size must be positive".toString());
        }
        if (j >= MAX_ARCHIVE_SIZE_EXCLUSIVE) {
            throw new IllegalArgumentException("archive size must be less than 500000000 bytes".toString());
        }
    }

    public final void requireNonNegativeSize(long j, String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        if (j < 0) {
            throw new IllegalArgumentException((label + " must be nonnegative").toString());
        }
    }

    public final void requireUnsignedCrc32(long j) {
        if (0 > j || j >= 4294967296L) {
            throw new IllegalArgumentException("CRC32 must be an unsigned 32-bit value".toString());
        }
    }

    public final String requireSha256Hex(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        String str = value;
        if (str.length() <= 0 || !Intrinsics.areEqual(value, StringsKt.trim((CharSequence) str).toString())) {
            throw new IllegalArgumentException("centralDirectorySha256 must be a non-blank trimmed hexadecimal SHA-256".toString());
        }
        if (!SHA256_HEX.matches(str)) {
            throw new IllegalArgumentException("centralDirectorySha256 must be a 64-character hexadecimal SHA-256".toString());
        }
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = value.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    public final void requirePackageUrl(String value) {
        Object m9975constructorimpl;
        String host;
        Intrinsics.checkNotNullParameter(value, "value");
        String str = value;
        if (StringsKt.isBlank(str) || !Intrinsics.areEqual(value, StringsKt.trim((CharSequence) str).toString())) {
            throw new IllegalArgumentException("package URL must be non-blank and trimmed".toString());
        }
        int i = 0;
        while (true) {
            if (i < str.length()) {
                if (Character.isISOControl(str.charAt(i))) {
                    break;
                }
                i++;
            } else if (!StringsKt.contains$default((CharSequence) str, (char) AbstractJsonLexerKt.STRING_ESC, false, 2, (Object) null)) {
                try {
                    Result.Companion companion = Result.Companion;
                    ArchiveModelRules archiveModelRules = this;
                    m9975constructorimpl = Result.m9975constructorimpl(new URI(value));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    m9975constructorimpl = Result.m9975constructorimpl(ResultKt.createFailure(th));
                }
                Throwable m9978exceptionOrNullimpl = Result.m9978exceptionOrNullimpl(m9975constructorimpl);
                if (m9978exceptionOrNullimpl != null) {
                    throw new IllegalArgumentException("package URL is malformed", m9978exceptionOrNullimpl);
                }
                URI uri = (URI) m9975constructorimpl;
                if (uri.getFragment() != null) {
                    throw new IllegalArgumentException("package URL must not contain a fragment".toString());
                }
                if (uri.isAbsolute()) {
                    if (!StringsKt.equals(uri.getScheme(), com.adjust.sdk.Constants.SCHEME, true) || (host = uri.getHost()) == null || StringsKt.isBlank(host)) {
                        throw new IllegalArgumentException("absolute package URL must use HTTPS and include a host".toString());
                    }
                    if (uri.getUserInfo() != null) {
                        throw new IllegalArgumentException("package URL must not contain user info".toString());
                    }
                } else if (StringsKt.startsWith$default(value, "//", false, 2, (Object) null)) {
                    throw new IllegalArgumentException("relative package URL must not be a network-path reference".toString());
                }
                String rawPath = uri.getRawPath();
                if (rawPath == null) {
                    rawPath = "";
                }
                String path = uri.getPath();
                String str2 = path != null ? path : "";
                String str3 = rawPath;
                if (StringsKt.isBlank(str3) || encodedUnsafePathToken.containsMatchIn(str3)) {
                    throw new IllegalArgumentException("package URL path contains an encoded traversal or separator".toString());
                }
                requireSafeSegments(str2, "package URL");
                String lowerCase = str2.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (!StringsKt.endsWith$default(lowerCase, OriginalTzArchiveManifestParser.ZIP_SUFFIX, false, 2, (Object) null)) {
                    throw new IllegalArgumentException("archive package URL path must end with .zip".toString());
                }
                return;
            }
        }
        throw new IllegalArgumentException("package URL contains an unsafe character".toString());
    }

    public final String entryTarget(String entryPath) {
        Intrinsics.checkNotNullParameter(entryPath, "entryPath");
        String str = entryPath;
        if (StringsKt.isBlank(str) || !Intrinsics.areEqual(entryPath, StringsKt.trim((CharSequence) str).toString())) {
            throw new IllegalArgumentException("entry path must be non-blank and trimmed".toString());
        }
        int i = 0;
        while (true) {
            if (i < str.length()) {
                if (Character.isISOControl(str.charAt(i))) {
                    break;
                }
                i++;
            } else if (!StringsKt.contains$default((CharSequence) str, (char) AbstractJsonLexerKt.STRING_ESC, false, 2, (Object) null)) {
                if (StringsKt.startsWith$default((CharSequence) str, '/', false, 2, (Object) null)) {
                    throw new IllegalArgumentException("entry path must be relative".toString());
                }
                requireSafeSegments(entryPath, "entry path");
                List split$default = StringsKt.split$default((CharSequence) str, new char[]{'/'}, false, 0, 6, (Object) null);
                if (!Intrinsics.areEqual(CollectionsKt.firstOrNull((List<? extends Object>) split$default), OriginalTzArchiveManifestParser.FILES_ROOT) || split$default.size() <= 1) {
                    throw new IllegalArgumentException("entry path must start with files/ and name a target".toString());
                }
                List drop = CollectionsKt.drop(split$default, 1);
                if (StringsKt.equals((String) CollectionsKt.first((List<? extends Object>) drop), ArchivePackageCommitter.DEFAULT_WORK_DIRECTORY, true)) {
                    throw new IllegalArgumentException("entry path targets a reserved updater root".toString());
                }
                return CollectionsKt.joinToString$default(drop, "/", null, null, 0, null, null, 62, null);
            }
        }
        throw new IllegalArgumentException("entry path contains an unsafe character".toString());
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void requireSafeSegments(java.lang.String r7, java.lang.String r8) {
        /*
            r6 = this;
            r0 = r7
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r6 = 1
            char[] r1 = new char[r6]
            r7 = 0
            r2 = 47
            r1[r7] = r2
            r4 = 6
            r5 = 0
            r2 = 0
            r3 = 0
            java.util.List r0 = kotlin.text.StringsKt.split$default(r0, r1, r2, r3, r4, r5)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            boolean r1 = r0 instanceof java.util.Collection
            if (r1 == 0) goto L23
            r1 = r0
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L23
            goto L61
        L23:
            java.util.Iterator r1 = r0.iterator()
        L27:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L61
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r3 = "."
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r3 != 0) goto L44
            java.lang.String r3 = ".."
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r2 != 0) goto L44
            goto L27
        L44:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.StringBuilder r6 = r6.append(r8)
            java.lang.String r7 = " must not contain dot segments"
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.String r6 = r6.toString()
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r6 = r6.toString()
            r7.<init>(r6)
            throw r7
        L61:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r0 = r0.iterator()
        L6a:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L8b
            java.lang.Object r2 = r0.next()
            if (r7 == 0) goto L7a
            r1.add(r2)
            goto L6a
        L7a:
            r3 = r2
            java.lang.String r3 = (java.lang.String) r3
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            int r3 = r3.length()
            if (r3 != 0) goto L86
            goto L6a
        L86:
            r1.add(r2)
            r7 = r6
            goto L6a
        L8b:
            java.util.List r1 = (java.util.List) r1
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            boolean r6 = r1 instanceof java.util.Collection
            if (r6 == 0) goto L9d
            r6 = r1
            java.util.Collection r6 = (java.util.Collection) r6
            boolean r6 = r6.isEmpty()
            if (r6 == 0) goto L9d
            return
        L9d:
            java.util.Iterator r6 = r1.iterator()
        La1:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto Ld3
            java.lang.Object r7 = r6.next()
            java.lang.String r7 = (java.lang.String) r7
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7
            int r7 = r7.length()
            if (r7 == 0) goto Lb6
            goto La1
        Lb6:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.StringBuilder r6 = r6.append(r8)
            java.lang.String r7 = " must not contain empty path segments"
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.String r6 = r6.toString()
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r6 = r6.toString()
            r7.<init>(r6)
            throw r7
        Ld3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizona.launcher.updater.archive.model.ArchiveModelRules.requireSafeSegments(java.lang.String, java.lang.String):void");
    }
}

package androidx.media3.extractor.text.subrip;

import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import androidx.media3.common.C;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.text.CuesWithTiming;
import androidx.media3.extractor.text.SubtitleParser;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.time.DurationKt;
public final class SubripParser implements SubtitleParser {
    private static final String ALIGN_BOTTOM_LEFT = "{\\an1}";
    private static final String ALIGN_BOTTOM_MID = "{\\an2}";
    private static final String ALIGN_BOTTOM_RIGHT = "{\\an3}";
    private static final String ALIGN_MID_LEFT = "{\\an4}";
    private static final String ALIGN_MID_MID = "{\\an5}";
    private static final String ALIGN_MID_RIGHT = "{\\an6}";
    private static final String ALIGN_TOP_LEFT = "{\\an7}";
    private static final String ALIGN_TOP_MID = "{\\an8}";
    private static final String ALIGN_TOP_RIGHT = "{\\an9}";
    public static final int CUE_REPLACEMENT_BEHAVIOR = 1;
    private static final float END_FRACTION = 0.92f;
    private static final float MID_FRACTION = 0.5f;
    private static final float START_FRACTION = 0.08f;
    private static final String SUBRIP_ALIGNMENT_TAG = "\\{\\\\an[1-9]\\}";
    private static final String SUBRIP_TIMECODE = "(?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d{3}))?";
    private static final String TAG = "SubripParser";
    private static final Pattern SUBRIP_TIMING_LINE = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d{3}))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d{3}))?)\\s*");
    private static final Pattern SUBRIP_TAG_PATTERN = Pattern.compile("\\{\\\\.*?\\}");
    private final StringBuilder textBuilder = new StringBuilder();
    private final ArrayList<String> tags = new ArrayList<>();
    private final ParsableByteArray parsableByteArray = new ParsableByteArray();

    @Override
    public int getCueReplacementBehavior() {
        return 1;
    }

    @Override
    public void parse(byte[] bArr, int i, int i2, SubtitleParser.OutputOptions outputOptions, Consumer<CuesWithTiming> consumer) {
        long j;
        String readLine;
        StringBuilder sb;
        String str;
        this.parsableByteArray.reset(bArr, i + i2);
        this.parsableByteArray.setPosition(i);
        Charset detectUtfCharset = detectUtfCharset(this.parsableByteArray);
        long j2 = outputOptions.startTimeUs;
        long j3 = C.TIME_UNSET;
        ArrayList<CuesWithTiming> arrayList = (j2 == C.TIME_UNSET || !outputOptions.outputAllCues) ? null : new ArrayList();
        while (true) {
            String readLine2 = this.parsableByteArray.readLine(detectUtfCharset);
            if (readLine2 == null) {
                break;
            } else if (!readLine2.isEmpty()) {
                try {
                    Integer.parseInt(readLine2);
                    readLine = this.parsableByteArray.readLine(detectUtfCharset);
                } catch (NumberFormatException unused) {
                    j = j3;
                    Log.w(TAG, "Skipping invalid index: " + readLine2);
                }
                if (readLine == null) {
                    Log.w(TAG, "Unexpected end");
                    break;
                }
                Matcher matcher = SUBRIP_TIMING_LINE.matcher(readLine);
                if (!matcher.matches()) {
                    j = j3;
                    Log.w(TAG, "Skipping invalid timing: " + readLine);
                } else {
                    long parseTimecode = parseTimecode(matcher, 1);
                    long parseTimecode2 = parseTimecode(matcher, 6);
                    int i3 = 0;
                    this.textBuilder.setLength(0);
                    this.tags.clear();
                    String readLine3 = this.parsableByteArray.readLine(detectUtfCharset);
                    while (true) {
                        boolean isEmpty = TextUtils.isEmpty(readLine3);
                        sb = this.textBuilder;
                        if (isEmpty) {
                            break;
                        }
                        if (sb.length() > 0) {
                            this.textBuilder.append("<br>");
                        }
                        this.textBuilder.append(processLine(readLine3, this.tags));
                        readLine3 = this.parsableByteArray.readLine(detectUtfCharset);
                    }
                    Spanned fromHtml = Html.fromHtml(sb.toString());
                    while (true) {
                        if (i3 >= this.tags.size()) {
                            str = null;
                            break;
                        }
                        str = this.tags.get(i3);
                        if (str.matches(SUBRIP_ALIGNMENT_TAG)) {
                            break;
                        }
                        i3++;
                    }
                    j = j3;
                    if (outputOptions.startTimeUs == j || parseTimecode2 >= outputOptions.startTimeUs) {
                        consumer.accept(new CuesWithTiming(ImmutableList.of(buildCue(fromHtml, str)), parseTimecode, parseTimecode2 - parseTimecode));
                    } else if (arrayList != null) {
                        arrayList.add(new CuesWithTiming(ImmutableList.of(buildCue(fromHtml, str)), parseTimecode, parseTimecode2 - parseTimecode));
                    }
                }
                j3 = j;
            }
        }
        if (arrayList != null) {
            for (CuesWithTiming cuesWithTiming : arrayList) {
                consumer.accept(cuesWithTiming);
            }
        }
    }

    private Charset detectUtfCharset(ParsableByteArray parsableByteArray) {
        Charset readUtfCharsetFromBom = parsableByteArray.readUtfCharsetFromBom();
        return readUtfCharsetFromBom != null ? readUtfCharsetFromBom : StandardCharsets.UTF_8;
    }

    private String processLine(String str, ArrayList<String> arrayList) {
        String trim = str.trim();
        StringBuilder sb = new StringBuilder(trim);
        Matcher matcher = SUBRIP_TAG_PATTERN.matcher(trim);
        int i = 0;
        while (matcher.find()) {
            String group = matcher.group();
            arrayList.add(group);
            int start = matcher.start() - i;
            int length = group.length();
            sb.replace(start, start + length, "");
            i += length;
        }
        return sb.toString();
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private androidx.media3.common.text.Cue buildCue(android.text.Spanned r13, java.lang.String r14) {
        /*
            r12 = this;
            androidx.media3.common.text.Cue$Builder r12 = new androidx.media3.common.text.Cue$Builder
            r12.<init>()
            androidx.media3.common.text.Cue$Builder r12 = r12.setText(r13)
            if (r14 != 0) goto L10
            androidx.media3.common.text.Cue r12 = r12.build()
            return r12
        L10:
            int r13 = r14.hashCode()
            r0 = 1
            r1 = 2
            java.lang.String r2 = "{\\an9}"
            java.lang.String r3 = "{\\an8}"
            java.lang.String r4 = "{\\an7}"
            java.lang.String r5 = "{\\an6}"
            java.lang.String r6 = "{\\an5}"
            java.lang.String r7 = "{\\an4}"
            java.lang.String r8 = "{\\an3}"
            java.lang.String r9 = "{\\an2}"
            java.lang.String r10 = "{\\an1}"
            r11 = 0
            switch(r13) {
                case -685620710: goto L6b;
                case -685620679: goto L66;
                case -685620648: goto L5c;
                case -685620617: goto L55;
                case -685620586: goto L50;
                case -685620555: goto L49;
                case -685620524: goto L42;
                case -685620493: goto L3d;
                case -685620462: goto L36;
                default: goto L35;
            }
        L35:
            goto L75
        L36:
            boolean r13 = r14.equals(r2)
            if (r13 == 0) goto L75
            goto L62
        L3d:
            boolean r13 = r14.equals(r3)
            goto L75
        L42:
            boolean r13 = r14.equals(r4)
            if (r13 == 0) goto L75
            goto L71
        L49:
            boolean r13 = r14.equals(r5)
            if (r13 == 0) goto L75
            goto L62
        L50:
            boolean r13 = r14.equals(r6)
            goto L75
        L55:
            boolean r13 = r14.equals(r7)
            if (r13 == 0) goto L75
            goto L71
        L5c:
            boolean r13 = r14.equals(r8)
            if (r13 == 0) goto L75
        L62:
            r12.setPositionAnchor(r1)
            goto L78
        L66:
            boolean r13 = r14.equals(r9)
            goto L75
        L6b:
            boolean r13 = r14.equals(r10)
            if (r13 == 0) goto L75
        L71:
            r12.setPositionAnchor(r11)
            goto L78
        L75:
            r12.setPositionAnchor(r0)
        L78:
            int r13 = r14.hashCode()
            switch(r13) {
                case -685620710: goto Lb5;
                case -685620679: goto Lae;
                case -685620648: goto La7;
                case -685620617: goto La2;
                case -685620586: goto L9d;
                case -685620555: goto L98;
                case -685620524: goto L8e;
                case -685620493: goto L87;
                case -685620462: goto L80;
                default: goto L7f;
            }
        L7f:
            goto Lbf
        L80:
            boolean r13 = r14.equals(r2)
            if (r13 == 0) goto Lbf
            goto L94
        L87:
            boolean r13 = r14.equals(r3)
            if (r13 == 0) goto Lbf
            goto L94
        L8e:
            boolean r13 = r14.equals(r4)
            if (r13 == 0) goto Lbf
        L94:
            r12.setLineAnchor(r11)
            goto Lc2
        L98:
            boolean r13 = r14.equals(r5)
            goto Lbf
        L9d:
            boolean r13 = r14.equals(r6)
            goto Lbf
        La2:
            boolean r13 = r14.equals(r7)
            goto Lbf
        La7:
            boolean r13 = r14.equals(r8)
            if (r13 == 0) goto Lbf
            goto Lbb
        Lae:
            boolean r13 = r14.equals(r9)
            if (r13 == 0) goto Lbf
            goto Lbb
        Lb5:
            boolean r13 = r14.equals(r10)
            if (r13 == 0) goto Lbf
        Lbb:
            r12.setLineAnchor(r1)
            goto Lc2
        Lbf:
            r12.setLineAnchor(r0)
        Lc2:
            int r13 = r12.getPositionAnchor()
            float r13 = getFractionalPositionForAnchorType(r13)
            androidx.media3.common.text.Cue$Builder r13 = r12.setPosition(r13)
            int r12 = r12.getLineAnchor()
            float r12 = getFractionalPositionForAnchorType(r12)
            androidx.media3.common.text.Cue$Builder r12 = r13.setLine(r12, r11)
            androidx.media3.common.text.Cue r12 = r12.build()
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.text.subrip.SubripParser.buildCue(android.text.Spanned, java.lang.String):androidx.media3.common.text.Cue");
    }

    private static long parseTimecode(Matcher matcher, int i) {
        String group = matcher.group(i + 1);
        long parseLong = (group != null ? Long.parseLong(group) * DurationKt.MILLIS_IN_HOUR : 0L) + (Long.parseLong((String) Preconditions.checkNotNull(matcher.group(i + 2))) * 60000) + (Long.parseLong((String) Preconditions.checkNotNull(matcher.group(i + 3))) * 1000);
        String group2 = matcher.group(i + 4);
        if (group2 != null) {
            parseLong += Long.parseLong(group2);
        }
        return parseLong * 1000;
    }

    public static float getFractionalPositionForAnchorType(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    return END_FRACTION;
                }
                throw new IllegalArgumentException();
            }
            return 0.5f;
        }
        return 0.08f;
    }
}

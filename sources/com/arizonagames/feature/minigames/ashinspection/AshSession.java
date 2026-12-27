package com.arizonagames.feature.minigames.ashinspection;

import com.arizonagames.feature.minigames.ashinspection.model.AshColumn;
import com.arizonagames.feature.minigames.ashinspection.model.AshFinding;
import com.arizonagames.feature.minigames.ashinspection.model.AshScene;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0080\b\u0018\u0000 02\u00020\u0001:\u00010BQ\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0013J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\bHÆ\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J\t\u0010&\u001a\u00020\rHÆ\u0003J\t\u0010'\u001a\u00020\rHÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003Jh\u0010)\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010*J\u0014\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010.\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010/\u001a\u00020\u0005HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 ¨\u00061"}, d2 = {"Lcom/arizonagames/feature/minigames/ashinspection/AshSession;", "", "request", "", "inspector", "", "date", "scene", "Lcom/arizonagames/feature/minigames/ashinspection/model/AshScene;", "findings", "", "Lcom/arizonagames/feature/minigames/ashinspection/AshPlacedFinding;", "timeMs", "", "penaltyMs", "maxErrors", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lcom/arizonagames/feature/minigames/ashinspection/model/AshScene;Ljava/util/List;JJI)V", "getRequest", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getInspector", "()Ljava/lang/String;", "getDate", "getScene", "()Lcom/arizonagames/feature/minigames/ashinspection/model/AshScene;", "getFindings", "()Ljava/util/List;", "getTimeMs", "()J", "getPenaltyMs", "getMaxErrors", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lcom/arizonagames/feature/minigames/ashinspection/model/AshScene;Ljava/util/List;JJI)Lcom/arizonagames/feature/minigames/ashinspection/AshSession;", "equals", "", "other", "hashCode", "toString", "Companion", "ash-inspection"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class AshSession {
    public static final Companion Companion = new Companion(null);
    private final String date;
    private final List<AshPlacedFinding> findings;
    private final String inspector;
    private final int maxErrors;
    private final long penaltyMs;
    private final Integer request;
    private final AshScene scene;
    private final long timeMs;

    public static AshSession copy$default(AshSession ashSession, Integer num, String str, String str2, AshScene ashScene, List list, long j, long j2, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            num = ashSession.request;
        }
        if ((i2 & 2) != 0) {
            str = ashSession.inspector;
        }
        if ((i2 & 4) != 0) {
            str2 = ashSession.date;
        }
        if ((i2 & 8) != 0) {
            ashScene = ashSession.scene;
        }
        List<AshPlacedFinding> list2 = list;
        if ((i2 & 16) != 0) {
            list2 = ashSession.findings;
        }
        if ((i2 & 32) != 0) {
            j = ashSession.timeMs;
        }
        if ((i2 & 64) != 0) {
            j2 = ashSession.penaltyMs;
        }
        if ((i2 & 128) != 0) {
            i = ashSession.maxErrors;
        }
        int i3 = i;
        long j3 = j2;
        long j4 = j;
        List list3 = list2;
        String str3 = str2;
        return ashSession.copy(num, str, str3, ashScene, list3, j4, j3, i3);
    }

    public final Integer component1() {
        return this.request;
    }

    public final String component2() {
        return this.inspector;
    }

    public final String component3() {
        return this.date;
    }

    public final AshScene component4() {
        return this.scene;
    }

    public final List<AshPlacedFinding> component5() {
        return this.findings;
    }

    public final long component6() {
        return this.timeMs;
    }

    public final long component7() {
        return this.penaltyMs;
    }

    public final int component8() {
        return this.maxErrors;
    }

    public final AshSession copy(Integer num, String str, String date, AshScene scene, List<AshPlacedFinding> findings, long j, long j2, int i) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(findings, "findings");
        return new AshSession(num, str, date, scene, findings, j, j2, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AshSession) {
            AshSession ashSession = (AshSession) obj;
            return Intrinsics.areEqual(this.request, ashSession.request) && Intrinsics.areEqual(this.inspector, ashSession.inspector) && Intrinsics.areEqual(this.date, ashSession.date) && this.scene == ashSession.scene && Intrinsics.areEqual(this.findings, ashSession.findings) && this.timeMs == ashSession.timeMs && this.penaltyMs == ashSession.penaltyMs && this.maxErrors == ashSession.maxErrors;
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.request;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.inspector;
        return ((((((((((((hashCode + (str != null ? str.hashCode() : 0)) * 31) + this.date.hashCode()) * 31) + this.scene.hashCode()) * 31) + this.findings.hashCode()) * 31) + Long.hashCode(this.timeMs)) * 31) + Long.hashCode(this.penaltyMs)) * 31) + Integer.hashCode(this.maxErrors);
    }

    public String toString() {
        Integer num = this.request;
        String str = this.inspector;
        String str2 = this.date;
        AshScene ashScene = this.scene;
        List<AshPlacedFinding> list = this.findings;
        long j = this.timeMs;
        long j2 = this.penaltyMs;
        return "AshSession(request=" + num + ", inspector=" + str + ", date=" + str2 + ", scene=" + ashScene + ", findings=" + list + ", timeMs=" + j + ", penaltyMs=" + j2 + ", maxErrors=" + this.maxErrors + ")";
    }

    public AshSession(Integer num, String str, String date, AshScene scene, List<AshPlacedFinding> findings, long j, long j2, int i) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(findings, "findings");
        this.request = num;
        this.inspector = str;
        this.date = date;
        this.scene = scene;
        this.findings = findings;
        this.timeMs = j;
        this.penaltyMs = j2;
        this.maxErrors = i;
    }

    public final Integer getRequest() {
        return this.request;
    }

    public final String getInspector() {
        return this.inspector;
    }

    public final String getDate() {
        return this.date;
    }

    public final AshScene getScene() {
        return this.scene;
    }

    public final List<AshPlacedFinding> getFindings() {
        return this.findings;
    }

    public final long getTimeMs() {
        return this.timeMs;
    }

    public final long getPenaltyMs() {
        return this.penaltyMs;
    }

    public final int getMaxErrors() {
        return this.maxErrors;
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\tJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\b\u001a\u00020\tH\u0002¨\u0006\r"}, d2 = {"Lcom/arizonagames/feature/minigames/ashinspection/AshSession$Companion;", "", "<init>", "()V", "from", "Lcom/arizonagames/feature/minigames/ashinspection/AshSession;", "dto", "Lcom/arizonagames/feature/minigames/ashinspection/AshInspectionStartDto;", "random", "Lkotlin/random/Random;", "randomFindings", "", "Lcom/arizonagames/feature/minigames/ashinspection/model/AshFinding;", "ash-inspection"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static AshSession from$default(Companion companion, AshInspectionStartDto ashInspectionStartDto, Random random, int i, Object obj) {
            if ((i & 2) != 0) {
                random = Random.Default;
            }
            return companion.from(ashInspectionStartDto, random);
        }

        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final com.arizonagames.feature.minigames.ashinspection.AshSession from(com.arizonagames.feature.minigames.ashinspection.AshInspectionStartDto r14, kotlin.random.Random r15) {
            /*
                Method dump skipped, instructions count: 463
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.arizonagames.feature.minigames.ashinspection.AshSession.Companion.from(com.arizonagames.feature.minigames.ashinspection.AshInspectionStartDto, kotlin.random.Random):com.arizonagames.feature.minigames.ashinspection.AshSession");
        }

        private final List<AshFinding> randomFindings(Random random) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : AshFinding.getEntries()) {
                if (((AshFinding) obj).getColumn() == AshColumn.CAUSE) {
                    arrayList.add(obj);
                }
            }
            List shuffled = CollectionsKt.shuffled(arrayList, random);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : AshFinding.getEntries()) {
                if (((AshFinding) obj2).getColumn() == AshColumn.DAMAGE) {
                    arrayList2.add(obj2);
                }
            }
            List shuffled2 = CollectionsKt.shuffled(arrayList2, random);
            int nextInt = random.nextInt(1, 4);
            return CollectionsKt.shuffled(CollectionsKt.plus((Collection) CollectionsKt.take(shuffled, nextInt), (Iterable) CollectionsKt.take(shuffled2, 4 - nextInt)), random);
        }
    }
}

package com.arizonagames.feature.minigames.fishcutting.model;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u0006\u0010\b\u001a\u00020\u0006J&\u0010\t\u001a\u0004\u0018\u00010\u00072\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006¨\u0006\r"}, d2 = {"Lcom/arizonagames/feature/minigames/fishcutting/model/FishMetaCatalog;", "", "<init>", "()V", "parse", "", "", "Lcom/arizonagames/feature/minigames/fishcutting/model/FishMeta;", "json", "resolve", "catalog", "key", "Dto", "fish-cutting"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class FishMetaCatalog {
    public static final FishMetaCatalog INSTANCE = new FishMetaCatalog();

    private FishMetaCatalog() {
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001BU\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u000f\u0010\rR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/arizonagames/feature/minigames/fishcutting/model/FishMetaCatalog$Dto;", "", "ar", "", "axis", "mid", "", "half", "crop", "", "<init>", "(Ljava/lang/Double;Ljava/lang/Double;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getAr", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getAxis", "getMid", "()Ljava/util/List;", "getHalf", "getCrop", "fish-cutting"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Dto {
        private final Double ar;
        private final Double axis;
        private final List<Integer> crop;
        private final List<Double> half;
        private final List<Double> mid;

        public Dto() {
            this(null, null, null, null, null, 31, null);
        }

        public Dto(Double d, Double d2, List<Double> list, List<Double> list2, List<Integer> list3) {
            this.ar = d;
            this.axis = d2;
            this.mid = list;
            this.half = list2;
            this.crop = list3;
        }

        public Dto(Double d, Double d2, List list, List list2, List list3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : d, (i & 2) != 0 ? null : d2, (i & 4) != 0 ? null : list, (i & 8) != 0 ? null : list2, (i & 16) != 0 ? null : list3);
        }

        public final Double getAr() {
            return this.ar;
        }

        public final Double getAxis() {
            return this.axis;
        }

        public final List<Double> getMid() {
            return this.mid;
        }

        public final List<Double> getHalf() {
            return this.half;
        }

        public final List<Integer> getCrop() {
            return this.crop;
        }
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, com.arizonagames.feature.minigames.fishcutting.model.FishMeta> parse(java.lang.String r13) {
        /*
            r12 = this;
            java.lang.String r0 = "json"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            com.arizonagames.feature.minigames.fishcutting.model.FishMetaCatalog$parse$type$1 r0 = new com.arizonagames.feature.minigames.fishcutting.model.FishMetaCatalog$parse$type$1
            r0.<init>()
            java.lang.reflect.Type r0 = r0.getType()
            kotlin.Result$Companion r1 = kotlin.Result.Companion     // Catch: java.lang.Throwable -> L22
            com.arizonagames.feature.minigames.fishcutting.model.FishMetaCatalog r12 = (com.arizonagames.feature.minigames.fishcutting.model.FishMetaCatalog) r12     // Catch: java.lang.Throwable -> L22
            com.google.gson.Gson r12 = new com.google.gson.Gson     // Catch: java.lang.Throwable -> L22
            r12.<init>()     // Catch: java.lang.Throwable -> L22
            java.lang.Object r12 = r12.fromJson(r13, r0)     // Catch: java.lang.Throwable -> L22
            java.util.Map r12 = (java.util.Map) r12     // Catch: java.lang.Throwable -> L22
            java.lang.Object r12 = kotlin.Result.m9987constructorimpl(r12)     // Catch: java.lang.Throwable -> L22
            goto L2e
        L22:
            r0 = move-exception
            r12 = r0
            kotlin.Result$Companion r13 = kotlin.Result.Companion
            java.lang.Object r12 = kotlin.ResultKt.createFailure(r12)
            java.lang.Object r12 = kotlin.Result.m9987constructorimpl(r12)
        L2e:
            boolean r13 = kotlin.Result.m9993isFailureimpl(r12)
            r0 = 0
            if (r13 == 0) goto L36
            r12 = r0
        L36:
            java.util.Map r12 = (java.util.Map) r12
            if (r12 != 0) goto L3e
            java.util.Map r12 = kotlin.collections.MapsKt.emptyMap()
        L3e:
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            java.util.Collection r13 = (java.util.Collection) r13
            java.util.Set r12 = r12.entrySet()
            java.util.Iterator r12 = r12.iterator()
        L4d:
            boolean r1 = r12.hasNext()
            if (r1 == 0) goto Lda
            java.lang.Object r1 = r12.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r1 = r1.getValue()
            com.arizonagames.feature.minigames.fishcutting.model.FishMetaCatalog$Dto r1 = (com.arizonagames.feature.minigames.fishcutting.model.FishMetaCatalog.Dto) r1
            java.lang.Double r3 = r1.getAr()
            if (r3 == 0) goto Ld2
            double r5 = r3.doubleValue()
            java.util.List r3 = r1.getMid()
            if (r3 != 0) goto L76
            goto Ld2
        L76:
            java.util.List r4 = r1.getHalf()
            if (r4 != 0) goto L7d
            goto Ld2
        L7d:
            r7 = 0
            int r7 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r7 <= 0) goto Ld2
            int r7 = r3.size()
            r8 = 2
            if (r7 < r8) goto Ld2
            int r7 = r4.size()
            if (r7 >= r8) goto L91
            goto Ld2
        L91:
            java.lang.Double r7 = r1.getAxis()
            if (r7 == 0) goto L9c
            double r7 = r7.doubleValue()
            goto La0
        L9c:
            r7 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r7 = r5 / r7
        La0:
            java.util.Collection r3 = (java.util.Collection) r3
            double[] r9 = kotlin.collections.CollectionsKt.toDoubleArray(r3)
            java.util.Collection r4 = (java.util.Collection) r4
            double[] r10 = kotlin.collections.CollectionsKt.toDoubleArray(r4)
            java.util.List r1 = r1.getCrop()
            r3 = 4
            if (r1 == 0) goto Lc5
            int r4 = r1.size()
            if (r4 != r3) goto Lba
            goto Lbb
        Lba:
            r1 = r0
        Lbb:
            if (r1 == 0) goto Lc5
            java.util.Collection r1 = (java.util.Collection) r1
            int[] r1 = kotlin.collections.CollectionsKt.toIntArray(r1)
            if (r1 != 0) goto Lc7
        Lc5:
            int[] r1 = new int[r3]
        Lc7:
            r11 = r1
            com.arizonagames.feature.minigames.fishcutting.model.FishMeta r4 = new com.arizonagames.feature.minigames.fishcutting.model.FishMeta
            r4.<init>(r5, r7, r9, r10, r11)
            kotlin.Pair r1 = kotlin.TuplesKt.to(r2, r4)
            goto Ld3
        Ld2:
            r1 = r0
        Ld3:
            if (r1 == 0) goto L4d
            r13.add(r1)
            goto L4d
        Lda:
            java.util.List r13 = (java.util.List) r13
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            java.util.Map r12 = kotlin.collections.MapsKt.toMap(r13)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizonagames.feature.minigames.fishcutting.model.FishMetaCatalog.parse(java.lang.String):java.util.Map");
    }

    public final FishMeta resolve(Map<String, FishMeta> catalog, String str) {
        FishMeta fishMeta;
        Intrinsics.checkNotNullParameter(catalog, "catalog");
        return (str == null || (fishMeta = catalog.get(str)) == null) ? catalog.get(FishKeys.FALLBACK) : fishMeta;
    }
}

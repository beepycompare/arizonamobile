package com.arizona.launcher.updater.archive.orchestrator;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
final class ArchiveCrossLaneUpdateCheck$prepare$2 extends FunctionReferenceImpl implements Function0<Long> {
    public static final ArchiveCrossLaneUpdateCheck$prepare$2 INSTANCE = new ArchiveCrossLaneUpdateCheck$prepare$2();

    ArchiveCrossLaneUpdateCheck$prepare$2() {
        super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
    }

    @Override
    public final Long invoke() {
        return Long.valueOf(System.currentTimeMillis());
    }
}

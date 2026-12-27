package com.arizonagames.feature.minigames.media.protocol;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/arizonagames/feature/minigames/media/protocol/NewsroomDto;", "", "name", "", "emblem", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getEmblem", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "media"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class NewsroomDto {
    private final String emblem;
    private final String name;

    public NewsroomDto() {
        this(null, null, 3, null);
    }

    public static NewsroomDto copy$default(NewsroomDto newsroomDto, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = newsroomDto.name;
        }
        if ((i & 2) != 0) {
            str2 = newsroomDto.emblem;
        }
        return newsroomDto.copy(str, str2);
    }

    public final String component1() {
        return this.name;
    }

    public final String component2() {
        return this.emblem;
    }

    public final NewsroomDto copy(String str, String str2) {
        return new NewsroomDto(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NewsroomDto) {
            NewsroomDto newsroomDto = (NewsroomDto) obj;
            return Intrinsics.areEqual(this.name, newsroomDto.name) && Intrinsics.areEqual(this.emblem, newsroomDto.emblem);
        }
        return false;
    }

    public int hashCode() {
        String str = this.name;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.emblem;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        String str = this.name;
        return "NewsroomDto(name=" + str + ", emblem=" + this.emblem + ")";
    }

    public NewsroomDto(String str, String str2) {
        this.name = str;
        this.emblem = str2;
    }

    public NewsroomDto(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
    }

    public final String getName() {
        return this.name;
    }

    public final String getEmblem() {
        return this.emblem;
    }
}

package com.arizonagames.feature.arizona.newyearmail;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001Ba\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010!\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0011\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003Jh\u0010%\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010&J\u0014\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010*\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010+\u001a\u00020\u0005HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0016\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015¨\u0006,"}, d2 = {"Lcom/arizonagames/feature/arizona/newyearmail/NewYearMailStateDto;", "", "version", "", "uiSession", "", "revision", "storage", "Lcom/arizonagames/feature/arizona/newyearmail/NewYearMailStorageDto;", "letters", "", "Lcom/arizonagames/feature/arizona/newyearmail/NewYearMailLetterDto;", "delivery", "Lcom/arizonagames/feature/arizona/newyearmail/NewYearMailDeliveryDto;", "deadline", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Lcom/arizonagames/feature/arizona/newyearmail/NewYearMailStorageDto;Ljava/util/List;Lcom/arizonagames/feature/arizona/newyearmail/NewYearMailDeliveryDto;Ljava/lang/String;)V", "getVersion", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getUiSession", "()Ljava/lang/String;", "getRevision", "getStorage", "()Lcom/arizonagames/feature/arizona/newyearmail/NewYearMailStorageDto;", "getLetters", "()Ljava/util/List;", "getDelivery", "()Lcom/arizonagames/feature/arizona/newyearmail/NewYearMailDeliveryDto;", "getDeadline", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Lcom/arizonagames/feature/arizona/newyearmail/NewYearMailStorageDto;Ljava/util/List;Lcom/arizonagames/feature/arizona/newyearmail/NewYearMailDeliveryDto;Ljava/lang/String;)Lcom/arizonagames/feature/arizona/newyearmail/NewYearMailStateDto;", "equals", "", "other", "hashCode", "toString", "new-year-mail"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class NewYearMailStateDto {
    private final String deadline;
    private final NewYearMailDeliveryDto delivery;
    private final List<NewYearMailLetterDto> letters;
    private final Integer revision;
    private final NewYearMailStorageDto storage;
    private final String uiSession;
    private final Integer version;

    public NewYearMailStateDto() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public static NewYearMailStateDto copy$default(NewYearMailStateDto newYearMailStateDto, Integer num, String str, Integer num2, NewYearMailStorageDto newYearMailStorageDto, List list, NewYearMailDeliveryDto newYearMailDeliveryDto, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            num = newYearMailStateDto.version;
        }
        if ((i & 2) != 0) {
            str = newYearMailStateDto.uiSession;
        }
        if ((i & 4) != 0) {
            num2 = newYearMailStateDto.revision;
        }
        if ((i & 8) != 0) {
            newYearMailStorageDto = newYearMailStateDto.storage;
        }
        List<NewYearMailLetterDto> list2 = list;
        if ((i & 16) != 0) {
            list2 = newYearMailStateDto.letters;
        }
        if ((i & 32) != 0) {
            newYearMailDeliveryDto = newYearMailStateDto.delivery;
        }
        if ((i & 64) != 0) {
            str2 = newYearMailStateDto.deadline;
        }
        NewYearMailDeliveryDto newYearMailDeliveryDto2 = newYearMailDeliveryDto;
        String str3 = str2;
        List list3 = list2;
        Integer num3 = num2;
        return newYearMailStateDto.copy(num, str, num3, newYearMailStorageDto, list3, newYearMailDeliveryDto2, str3);
    }

    public final Integer component1() {
        return this.version;
    }

    public final String component2() {
        return this.uiSession;
    }

    public final Integer component3() {
        return this.revision;
    }

    public final NewYearMailStorageDto component4() {
        return this.storage;
    }

    public final List<NewYearMailLetterDto> component5() {
        return this.letters;
    }

    public final NewYearMailDeliveryDto component6() {
        return this.delivery;
    }

    public final String component7() {
        return this.deadline;
    }

    public final NewYearMailStateDto copy(Integer num, String str, Integer num2, NewYearMailStorageDto newYearMailStorageDto, List<NewYearMailLetterDto> list, NewYearMailDeliveryDto newYearMailDeliveryDto, String str2) {
        return new NewYearMailStateDto(num, str, num2, newYearMailStorageDto, list, newYearMailDeliveryDto, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NewYearMailStateDto) {
            NewYearMailStateDto newYearMailStateDto = (NewYearMailStateDto) obj;
            return Intrinsics.areEqual(this.version, newYearMailStateDto.version) && Intrinsics.areEqual(this.uiSession, newYearMailStateDto.uiSession) && Intrinsics.areEqual(this.revision, newYearMailStateDto.revision) && Intrinsics.areEqual(this.storage, newYearMailStateDto.storage) && Intrinsics.areEqual(this.letters, newYearMailStateDto.letters) && Intrinsics.areEqual(this.delivery, newYearMailStateDto.delivery) && Intrinsics.areEqual(this.deadline, newYearMailStateDto.deadline);
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.version;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.uiSession;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.revision;
        int hashCode3 = (hashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        NewYearMailStorageDto newYearMailStorageDto = this.storage;
        int hashCode4 = (hashCode3 + (newYearMailStorageDto == null ? 0 : newYearMailStorageDto.hashCode())) * 31;
        List<NewYearMailLetterDto> list = this.letters;
        int hashCode5 = (hashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        NewYearMailDeliveryDto newYearMailDeliveryDto = this.delivery;
        int hashCode6 = (hashCode5 + (newYearMailDeliveryDto == null ? 0 : newYearMailDeliveryDto.hashCode())) * 31;
        String str2 = this.deadline;
        return hashCode6 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        Integer num = this.version;
        String str = this.uiSession;
        Integer num2 = this.revision;
        NewYearMailStorageDto newYearMailStorageDto = this.storage;
        List<NewYearMailLetterDto> list = this.letters;
        NewYearMailDeliveryDto newYearMailDeliveryDto = this.delivery;
        return "NewYearMailStateDto(version=" + num + ", uiSession=" + str + ", revision=" + num2 + ", storage=" + newYearMailStorageDto + ", letters=" + list + ", delivery=" + newYearMailDeliveryDto + ", deadline=" + this.deadline + ")";
    }

    public NewYearMailStateDto(Integer num, String str, Integer num2, NewYearMailStorageDto newYearMailStorageDto, List<NewYearMailLetterDto> list, NewYearMailDeliveryDto newYearMailDeliveryDto, String str2) {
        this.version = num;
        this.uiSession = str;
        this.revision = num2;
        this.storage = newYearMailStorageDto;
        this.letters = list;
        this.delivery = newYearMailDeliveryDto;
        this.deadline = str2;
    }

    public NewYearMailStateDto(Integer num, String str, Integer num2, NewYearMailStorageDto newYearMailStorageDto, List list, NewYearMailDeliveryDto newYearMailDeliveryDto, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : num2, (i & 8) != 0 ? null : newYearMailStorageDto, (i & 16) != 0 ? null : list, (i & 32) != 0 ? null : newYearMailDeliveryDto, (i & 64) != 0 ? null : str2);
    }

    public final Integer getVersion() {
        return this.version;
    }

    public final String getUiSession() {
        return this.uiSession;
    }

    public final Integer getRevision() {
        return this.revision;
    }

    public final NewYearMailStorageDto getStorage() {
        return this.storage;
    }

    public final List<NewYearMailLetterDto> getLetters() {
        return this.letters;
    }

    public final NewYearMailDeliveryDto getDelivery() {
        return this.delivery;
    }

    public final String getDeadline() {
        return this.deadline;
    }
}

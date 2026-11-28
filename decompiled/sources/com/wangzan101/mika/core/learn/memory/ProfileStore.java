package com.wangzan101.mika.core.learn.memory;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.CharUtils;

/* JADX INFO: compiled from: ProfileStore.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\bJ\u0016\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\bJ\u000e\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\bJ \u0010\u0017\u001a\u0004\u0018\u00010\u000f2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0014\u001a\u00020\bH\u0002J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0012\u001a\u00020\bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/wangzan101/mika/core/learn/memory/ProfileStore;", "", "backend", "Lcom/wangzan101/mika/core/learn/memory/ProfileBackend;", "clock", "Lkotlin/Function0;", "", "ids", "", "capacity", "", "<init>", "(Lcom/wangzan101/mika/core/learn/memory/ProfileBackend;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;I)V", "snapshot", "", "Lcom/wangzan101/mika/core/learn/memory/ProfileEntry;", "add", "Lcom/wangzan101/mika/core/learn/memory/ProfileChange;", "text", "replace", "segment", "replacement", "delete", "unique", "active", "valid", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ProfileStore {
    private final ProfileBackend backend;
    private final int capacity;
    private final Function0<Long> clock;
    private final Function0<String> ids;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.wangzan101.mika.core.learn.memory.ProfileStore$1, reason: invalid class name */
    /* JADX INFO: compiled from: ProfileStore.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    public ProfileStore(ProfileBackend backend, Function0<Long> clock, Function0<String> ids, int i) {
        Intrinsics.checkNotNullParameter(backend, "backend");
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(ids, "ids");
        this.backend = backend;
        this.clock = clock;
        this.ids = ids;
        this.capacity = i;
    }

    public /* synthetic */ ProfileStore(ProfileBackend profileBackend, AnonymousClass1 anonymousClass1, Function0 function0, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(profileBackend, (i2 & 2) != 0 ? AnonymousClass1.INSTANCE : anonymousClass1, function0, (i2 & 8) != 0 ? 20 : i);
    }

    public final synchronized List<ProfileEntry> snapshot() {
        ArrayList arrayList;
        List<ProfileEntry> list = this.backend.read();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (((ProfileEntry) obj).getStatus() == ProfileStatus.active) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = arrayList2;
        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            arrayList.add(ProfileEntry.copy$default((ProfileEntry) it.next(), null, null, 0L, null, null, 31, null));
        }
        return arrayList;
    }

    public final synchronized ProfileChange add(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        List<ProfileEntry> list = this.backend.read();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((ProfileEntry) obj).getStatus() == ProfileStatus.active) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        String string = StringsKt.trim((CharSequence) text).toString();
        if (!valid(string)) {
            return new ProfileChange.Rejected("invalid_sentence", arrayList2);
        }
        ArrayList arrayList3 = arrayList2;
        if (!(arrayList3 instanceof Collection) || !arrayList3.isEmpty()) {
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((ProfileEntry) it.next()).getText(), string)) {
                    return new ProfileChange.Rejected("duplicate", arrayList2);
                }
            }
        }
        if (arrayList2.size() >= this.capacity) {
            return new ProfileChange.Rejected("profile_full", arrayList2);
        }
        ProfileEntry profileEntry = new ProfileEntry(this.ids.invoke(), string, this.clock.invoke().longValue(), ProfileStatus.active, (Long) null, 16, (DefaultConstructorMarker) null);
        this.backend.write(CollectionsKt.plus((Collection<? extends ProfileEntry>) list, profileEntry));
        return new ProfileChange.Applied(profileEntry);
    }

    public final synchronized ProfileChange replace(String segment, String replacement) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        Intrinsics.checkNotNullParameter(replacement, "replacement");
        List<ProfileEntry> list = this.backend.read();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((ProfileEntry) obj).getStatus() == ProfileStatus.active) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ProfileEntry profileEntryUnique = unique(arrayList2, segment);
        if (profileEntryUnique == null) {
            return new ProfileChange.Rejected("match_not_unique", arrayList2);
        }
        String string = StringsKt.trim((CharSequence) replacement).toString();
        String strReplace$default = StringsKt.replace$default(profileEntryUnique.getText(), segment, string, false, 4, (Object) null);
        if (valid(strReplace$default) && string.length() != 0) {
            ProfileEntry profileEntry = new ProfileEntry(this.ids.invoke(), strReplace$default, this.clock.invoke().longValue(), ProfileStatus.active, (Long) null, 16, (DefaultConstructorMarker) null);
            ProfileBackend profileBackend = this.backend;
            List<ProfileEntry> list2 = list;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            for (ProfileEntry profileEntryCopy$default : list2) {
                if (Intrinsics.areEqual(profileEntryCopy$default.getId(), profileEntryUnique.getId())) {
                    profileEntryCopy$default = ProfileEntry.copy$default(profileEntryCopy$default, null, null, 0L, ProfileStatus.superseded, Long.valueOf(profileEntry.getAtMs()), 7, null);
                }
                arrayList3.add(profileEntryCopy$default);
            }
            profileBackend.write(CollectionsKt.plus((Collection<? extends ProfileEntry>) arrayList3, profileEntry));
            return new ProfileChange.Applied(profileEntry);
        }
        return new ProfileChange.Rejected("invalid_sentence", arrayList2);
    }

    public final synchronized ProfileChange delete(String segment) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        List<ProfileEntry> list = this.backend.read();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((ProfileEntry) obj).getStatus() == ProfileStatus.active) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ProfileEntry profileEntryUnique = unique(arrayList2, segment);
        if (profileEntryUnique == null) {
            return new ProfileChange.Rejected("match_not_unique", arrayList2);
        }
        ProfileBackend profileBackend = this.backend;
        List<ProfileEntry> list2 = list;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (ProfileEntry profileEntryCopy$default : list2) {
            if (Intrinsics.areEqual(profileEntryCopy$default.getId(), profileEntryUnique.getId())) {
                profileEntryCopy$default = ProfileEntry.copy$default(profileEntryCopy$default, null, null, 0L, ProfileStatus.superseded, this.clock.invoke(), 7, null);
            }
            arrayList3.add(profileEntryCopy$default);
        }
        profileBackend.write(arrayList3);
        return new ProfileChange.Applied(null);
    }

    private final ProfileEntry unique(List<ProfileEntry> active, String segment) {
        int i;
        String str = !StringsKt.isBlank(segment) ? segment : null;
        if (str == null) {
            return null;
        }
        Iterator<T> it = active.iterator();
        Object obj = null;
        boolean z = false;
        while (true) {
            if (!it.hasNext()) {
                if (!z) {
                    break;
                }
                break;
            }
            Object next = it.next();
            if (StringsKt.contains$default((CharSequence) ((ProfileEntry) next).getText(), (CharSequence) str, false, 2, (Object) null)) {
                if (!z) {
                    obj = next;
                    z = true;
                }
            }
            obj = null;
            break;
        }
        ProfileEntry profileEntry = (ProfileEntry) obj;
        if (profileEntry == null) {
            return null;
        }
        List listWindowed$default = StringsKt.windowed$default(profileEntry.getText(), segment.length(), 0, false, 6, null);
        if ((listWindowed$default instanceof Collection) && listWindowed$default.isEmpty()) {
            i = 0;
        } else {
            Iterator it2 = listWindowed$default.iterator();
            i = 0;
            while (it2.hasNext()) {
                if (Intrinsics.areEqual((String) it2.next(), segment) && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        if (i == 1) {
            return profileEntry;
        }
        return null;
    }

    private final boolean valid(String text) {
        String str = text;
        if (StringsKt.isBlank(str) || text.length() > 160 || StringsKt.contains$default((CharSequence) str, '\n', false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str, CharUtils.CR, false, 2, (Object) null) || SensitiveFilter.INSTANCE.hit(text) != null) {
            return false;
        }
        int i = 0;
        for (int i2 = 0; i2 < str.length(); i2++) {
            if (StringsKt.contains$default((CharSequence) "。！？.!?", str.charAt(i2), false, 2, (Object) null)) {
                i++;
            }
        }
        return i <= 1;
    }
}

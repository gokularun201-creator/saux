package com.wangzan101.mika.chat.ui;

import com.wangzan101.mika.R;
import com.wangzan101.mika.core.agent.AttachmentLines;
import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.ui.viewer.ViewerKind;
import com.wangzan101.mika.ui.viewer.ViewerKinds;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: AttachmentMessage.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002\u000e\u000fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0005J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0007¨\u0006\u0010"}, d2 = {"Lcom/wangzan101/mika/chat/ui/AttachmentMessage;", "", "<init>", "()V", "parse", "Lcom/wangzan101/mika/chat/ui/AttachmentMessage$Parsed;", "text", "", "plain", "label", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "isPhoto", "", "name", "Item", "Parsed", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AttachmentMessage {
    public static final int $stable = 0;
    public static final AttachmentMessage INSTANCE = new AttachmentMessage();

    private AttachmentMessage() {
    }

    /* JADX INFO: compiled from: AttachmentMessage.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\n\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\bR\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/chat/ui/AttachmentMessage$Item;", "", "path", "", "size", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getPath", "()Ljava/lang/String;", "getSize", "name", "getName", "photo", "", "getPhoto", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Item {
        public static final int $stable = 0;
        private final String path;
        private final String size;

        public static /* synthetic */ Item copy$default(Item item, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = item.path;
            }
            if ((i & 2) != 0) {
                str2 = item.size;
            }
            return item.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPath() {
            return this.path;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getSize() {
            return this.size;
        }

        public final Item copy(String path, String size) {
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(size, "size");
            return new Item(path, size);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Item)) {
                return false;
            }
            Item item = (Item) other;
            return Intrinsics.areEqual(this.path, item.path) && Intrinsics.areEqual(this.size, item.size);
        }

        public int hashCode() {
            return (this.path.hashCode() * 31) + this.size.hashCode();
        }

        public String toString() {
            return "Item(path=" + this.path + ", size=" + this.size + ")";
        }

        public Item(String path, String size) {
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(size, "size");
            this.path = path;
            this.size = size;
        }

        public final String getPath() {
            return this.path;
        }

        public final String getSize() {
            return this.size;
        }

        public final String getName() {
            return StringsKt.substringAfterLast$default(this.path, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null);
        }

        public final boolean getPhoto() {
            return AttachmentMessage.INSTANCE.isPhoto(getName());
        }
    }

    /* JADX INFO: compiled from: AttachmentMessage.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0007HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001c"}, d2 = {"Lcom/wangzan101/mika/chat/ui/AttachmentMessage$Parsed;", "", "photos", "", "Lcom/wangzan101/mika/chat/ui/AttachmentMessage$Item;", "files", "words", "", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "getPhotos", "()Ljava/util/List;", "getFiles", "getWords", "()Ljava/lang/String;", "hasAttachments", "", "getHasAttachments", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Parsed {
        public static final int $stable = 8;
        private final List<Item> files;
        private final List<Item> photos;
        private final String words;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Parsed copy$default(Parsed parsed, List list, List list2, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                list = parsed.photos;
            }
            if ((i & 2) != 0) {
                list2 = parsed.files;
            }
            if ((i & 4) != 0) {
                str = parsed.words;
            }
            return parsed.copy(list, list2, str);
        }

        public final List<Item> component1() {
            return this.photos;
        }

        public final List<Item> component2() {
            return this.files;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getWords() {
            return this.words;
        }

        public final Parsed copy(List<Item> photos, List<Item> files, String words) {
            Intrinsics.checkNotNullParameter(photos, "photos");
            Intrinsics.checkNotNullParameter(files, "files");
            Intrinsics.checkNotNullParameter(words, "words");
            return new Parsed(photos, files, words);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Parsed)) {
                return false;
            }
            Parsed parsed = (Parsed) other;
            return Intrinsics.areEqual(this.photos, parsed.photos) && Intrinsics.areEqual(this.files, parsed.files) && Intrinsics.areEqual(this.words, parsed.words);
        }

        public int hashCode() {
            return (((this.photos.hashCode() * 31) + this.files.hashCode()) * 31) + this.words.hashCode();
        }

        public String toString() {
            return "Parsed(photos=" + this.photos + ", files=" + this.files + ", words=" + this.words + ")";
        }

        public Parsed(List<Item> photos, List<Item> files, String words) {
            Intrinsics.checkNotNullParameter(photos, "photos");
            Intrinsics.checkNotNullParameter(files, "files");
            Intrinsics.checkNotNullParameter(words, "words");
            this.photos = photos;
            this.files = files;
            this.words = words;
        }

        public final List<Item> getFiles() {
            return this.files;
        }

        public final List<Item> getPhotos() {
            return this.photos;
        }

        public final String getWords() {
            return this.words;
        }

        public final boolean getHasAttachments() {
            return (this.photos.isEmpty() && this.files.isEmpty()) ? false : true;
        }
    }

    public final Parsed parse(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        AttachmentLines.Parsed parsed = AttachmentLines.INSTANCE.parse(text);
        List<Pair<String, String>> files = parsed.getFiles();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(files, 10));
        Iterator<T> it = files.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            arrayList.add(new Item((String) pair.component1(), (String) pair.component2()));
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : arrayList2) {
            if (((Item) obj).getPhoto()) {
                arrayList3.add(obj);
            }
        }
        ArrayList arrayList4 = arrayList3;
        ArrayList arrayList5 = new ArrayList();
        for (Object obj2 : arrayList2) {
            if (!((Item) obj2).getPhoto()) {
                arrayList5.add(obj2);
            }
        }
        return new Parsed(arrayList4, arrayList5, parsed.getWords());
    }

    public final String plain(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        Parsed parsed = parse(text);
        if (!parsed.getHasAttachments()) {
            return text;
        }
        String words = parsed.getWords();
        if (words.length() == 0) {
            words = INSTANCE.label(parsed);
        }
        return words;
    }

    public final String label(Parsed p) {
        Intrinsics.checkNotNullParameter(p, "p");
        if (!p.getPhotos().isEmpty() && !p.getFiles().isEmpty()) {
            return UiTextKt.tr(R.string.attach_photos_and_files, new Object[0]);
        }
        if (p.getPhotos().size() == 1) {
            return UiTextKt.tr(R.string.attach_photo, new Object[0]);
        }
        if (!p.getPhotos().isEmpty()) {
            return UiTextKt.trPlural(R.plurals.attach_n_photos, p.getPhotos().size(), new Object[0]);
        }
        if (p.getFiles().size() == 1) {
            return p.getFiles().get(0).getName();
        }
        return !p.getFiles().isEmpty() ? UiTextKt.tr(R.string.attach_file_and_more, p.getFiles().get(0).getName(), Integer.valueOf(p.getFiles().size())) : "";
    }

    public final boolean isPhoto(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return ViewerKinds.INSTANCE.of(null, name) == ViewerKind.Image;
    }
}

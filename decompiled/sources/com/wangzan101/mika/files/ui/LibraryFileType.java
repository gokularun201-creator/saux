package com.wangzan101.mika.files.ui;

import com.wangzan101.mika.R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: LibraryFileType.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0080\u0081\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u000e"}, d2 = {"Lcom/wangzan101/mika/files/ui/LibraryFileType;", "", "label", "", "<init>", "(Ljava/lang/String;II)V", "getLabel", "()I", "Image", "Pdf", "Audio", "Video", "Other", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum LibraryFileType {
    Image(R.string.file_library_type_image),
    Pdf(R.string.file_library_type_pdf),
    Audio(R.string.file_library_type_audio),
    Video(R.string.file_library_type_video),
    Other(R.string.file_library_type_other);

    private final int label;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static EnumEntries<LibraryFileType> getEntries() {
        return $ENTRIES;
    }

    LibraryFileType(int i) {
        this.label = i;
    }

    public final int getLabel() {
        return this.label;
    }

    /* JADX INFO: compiled from: LibraryFileType.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/files/ui/LibraryFileType$Companion;", "", "<init>", "()V", "of", "Lcom/wangzan101/mika/files/ui/LibraryFileType;", "name", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code restructure failed: missing block: B:101:0x0169, code lost:
        
            if (r7.equals("ico") == false) goto L133;
         */
        /* JADX WARN: Code restructure failed: missing block: B:104:0x0172, code lost:
        
            if (r7.equals("gif") == false) goto L133;
         */
        /* JADX WARN: Code restructure failed: missing block: B:107:0x017b, code lost:
        
            if (r7.equals("flv") == false) goto L133;
         */
        /* JADX WARN: Code restructure failed: missing block: B:10:0x0039, code lost:
        
            if (r7.equals("webp") == false) goto L133;
         */
        /* JADX WARN: Code restructure failed: missing block: B:110:0x0184, code lost:
        
            if (r7.equals("bmp") == false) goto L133;
         */
        /* JADX WARN: Code restructure failed: missing block: B:114:0x0190, code lost:
        
            if (r7.equals("avi") == false) goto L133;
         */
        /* JADX WARN: Code restructure failed: missing block: B:117:0x0199, code lost:
        
            if (r7.equals("amr") == false) goto L133;
         */
        /* JADX WARN: Code restructure failed: missing block: B:120:0x01a2, code lost:
        
            if (r7.equals("aif") == false) goto L133;
         */
        /* JADX WARN: Code restructure failed: missing block: B:123:0x01ab, code lost:
        
            if (r7.equals("aac") == false) goto L133;
         */
        /* JADX WARN: Code restructure failed: missing block: B:127:0x01b7, code lost:
        
            if (r7.equals("3gp") == false) goto L133;
         */
        /* JADX WARN: Code restructure failed: missing block: B:130:0x01c0, code lost:
        
            if (r7.equals("3g2") == false) goto L133;
         */
        /* JADX WARN: Code restructure failed: missing block: B:136:?, code lost:
        
            return com.wangzan101.mika.files.ui.LibraryFileType.Image;
         */
        /* JADX WARN: Code restructure failed: missing block: B:137:?, code lost:
        
            return com.wangzan101.mika.files.ui.LibraryFileType.Audio;
         */
        /* JADX WARN: Code restructure failed: missing block: B:138:?, code lost:
        
            return com.wangzan101.mika.files.ui.LibraryFileType.Video;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0043, code lost:
        
            if (r7.equals("webm") == false) goto L133;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x004d, code lost:
        
            if (r7.equals("tiff") == false) goto L133;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0057, code lost:
        
            if (r7.equals("opus") == false) goto L133;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0061, code lost:
        
            if (r7.equals("mpeg") == false) goto L133;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x006b, code lost:
        
            if (r7.equals("jpeg") == false) goto L133;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x0075, code lost:
        
            if (r7.equals("heif") == false) goto L133;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x007f, code lost:
        
            if (r7.equals("heic") == false) goto L133;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x0089, code lost:
        
            if (r7.equals("flac") == false) goto L133;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x0093, code lost:
        
            if (r7.equals("avif") == false) goto L133;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x009d, code lost:
        
            if (r7.equals("aiff") == false) goto L133;
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x00a7, code lost:
        
            if (r7.equals("wmv") == false) goto L133;
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x00b1, code lost:
        
            if (r7.equals("wma") == false) goto L133;
         */
        /* JADX WARN: Code restructure failed: missing block: B:49:0x00bb, code lost:
        
            if (r7.equals("wav") == false) goto L133;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x00c5, code lost:
        
            if (r7.equals("tif") == false) goto L133;
         */
        /* JADX WARN: Code restructure failed: missing block: B:55:0x00cf, code lost:
        
            if (r7.equals("svg") == false) goto L133;
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x00d9, code lost:
        
            if (r7.equals("png") == false) goto L133;
         */
        /* JADX WARN: Code restructure failed: missing block: B:65:0x00f1, code lost:
        
            if (r7.equals("ogv") == false) goto L133;
         */
        /* JADX WARN: Code restructure failed: missing block: B:68:0x00fb, code lost:
        
            if (r7.equals("ogg") == false) goto L133;
         */
        /* JADX WARN: Code restructure failed: missing block: B:71:0x0105, code lost:
        
            if (r7.equals("oga") == false) goto L133;
         */
        /* JADX WARN: Code restructure failed: missing block: B:74:0x010f, code lost:
        
            if (r7.equals("mpg") == false) goto L133;
         */
        /* JADX WARN: Code restructure failed: missing block: B:77:0x0119, code lost:
        
            if (r7.equals("mov") == false) goto L133;
         */
        /* JADX WARN: Code restructure failed: missing block: B:80:0x0123, code lost:
        
            if (r7.equals("mp4") == false) goto L133;
         */
        /* JADX WARN: Code restructure failed: missing block: B:83:0x012d, code lost:
        
            if (r7.equals("mp3") == false) goto L133;
         */
        /* JADX WARN: Code restructure failed: missing block: B:86:0x0137, code lost:
        
            if (r7.equals("mkv") == false) goto L133;
         */
        /* JADX WARN: Code restructure failed: missing block: B:89:0x0141, code lost:
        
            if (r7.equals("mka") == false) goto L133;
         */
        /* JADX WARN: Code restructure failed: missing block: B:92:0x014b, code lost:
        
            if (r7.equals("m4v") == false) goto L133;
         */
        /* JADX WARN: Code restructure failed: missing block: B:95:0x0155, code lost:
        
            if (r7.equals("m4a") == false) goto L133;
         */
        /* JADX WARN: Code restructure failed: missing block: B:98:0x015f, code lost:
        
            if (r7.equals("jpg") == false) goto L133;
         */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final com.wangzan101.mika.files.ui.LibraryFileType of(java.lang.String r8) {
            /*
                Method dump skipped, instruction units count: 620
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.files.ui.LibraryFileType.Companion.of(java.lang.String):com.wangzan101.mika.files.ui.LibraryFileType");
        }
    }
}

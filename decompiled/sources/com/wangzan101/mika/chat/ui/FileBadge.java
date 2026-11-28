package com.wangzan101.mika.chat.ui;

import com.wangzan101.mika.R;
import com.wangzan101.mika.i18n.UiTextKt;
import java.io.IOException;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AttachmentMessage.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\nB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u0005J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¨\u0006\u000b"}, d2 = {"Lcom/wangzan101/mika/chat/ui/FileBadge;", "", "<init>", "()V", "text", "", "name", "kind", "Lcom/wangzan101/mika/chat/ui/FileBadge$Kind;", "ext", "Kind", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FileBadge {
    public static final int $stable = 0;
    public static final FileBadge INSTANCE = new FileBadge();

    /* JADX INFO: compiled from: AttachmentMessage.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/chat/ui/FileBadge$Kind;", "", "<init>", "(Ljava/lang/String;I)V", "Pdf", "Sheet", "Doc", "Slides", "Archive", "Other", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Kind {
        Pdf,
        Sheet,
        Doc,
        Slides,
        Archive,
        Other;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Kind> getEntries() {
            return $ENTRIES;
        }
    }

    private FileBadge() {
    }

    public final String text(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        String upperCase = ext(name).toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        String strTake = StringsKt.take(upperCase, 4);
        if (strTake.length() == 0) {
            strTake = UiTextKt.tr(R.string.attach_files, new Object[0]);
        }
        return strTake;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002c, code lost:
    
        if (r1.equals("pptx") == false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0036, code lost:
    
        if (r1.equals("docx") == false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0040, code lost:
    
        if (r1.equals(org.apache.commons.compress.archivers.ArchiveStreamFactory.ZIP) == false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004a, code lost:
    
        if (r1.equals("xls") == false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0054, code lost:
    
        if (r1.equals("txt") == false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005e, code lost:
    
        if (r1.equals("tsv") == false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0068, code lost:
    
        if (r1.equals("tgz") == false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0072, code lost:
    
        if (r1.equals(org.apache.commons.compress.archivers.ArchiveStreamFactory.TAR) == false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x007c, code lost:
    
        if (r1.equals("rtf") == false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0086, code lost:
    
        if (r1.equals("rar") == false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0090, code lost:
    
        if (r1.equals("ppt") == false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00a8, code lost:
    
        if (r1.equals("odt") == false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00b2, code lost:
    
        if (r1.equals("ods") == false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00bb, code lost:
    
        if (r1.equals("odp") == false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00c4, code lost:
    
        if (r1.equals("key") == false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00d0, code lost:
    
        if (r1.equals("doc") == false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00d9, code lost:
    
        if (r1.equals("csv") == false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00e2, code lost:
    
        if (r1.equals("md") == false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0018, code lost:
    
        if (r1.equals("pages") == false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00ee, code lost:
    
        if (r1.equals(org.apache.commons.compress.compressors.CompressorStreamFactory.GZIP) == false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00f7, code lost:
    
        if (r1.equals(org.apache.commons.compress.archivers.ArchiveStreamFactory.SEVEN_Z) == false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0103, code lost:
    
        if (r1.equals("numbers") == false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:?, code lost:
    
        return com.wangzan101.mika.chat.ui.FileBadge.Kind.Slides;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:?, code lost:
    
        return com.wangzan101.mika.chat.ui.FileBadge.Kind.Doc;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:?, code lost:
    
        return com.wangzan101.mika.chat.ui.FileBadge.Kind.Archive;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:?, code lost:
    
        return com.wangzan101.mika.chat.ui.FileBadge.Kind.Sheet;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0022, code lost:
    
        if (r1.equals("xlsx") == false) goto L82;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.wangzan101.mika.chat.ui.FileBadge.Kind kind(java.lang.String r2) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 366
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.chat.ui.FileBadge.kind(java.lang.String):com.wangzan101.mika.chat.ui.FileBadge$Kind");
    }

    private final String ext(String name) throws IOException {
        String lowerCase = StringsKt.substringAfterLast(name, '.', "").toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String str = lowerCase;
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (Character.isLetterOrDigit(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }
}

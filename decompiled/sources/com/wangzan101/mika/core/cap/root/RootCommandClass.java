package com.wangzan101.mika.core.cap.root;

import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.mcp.ui.McpCategory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.CharsKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.apache.commons.compress.archivers.ArchiveStreamFactory;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: RootCommandClass.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001%B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005J\u0016\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u0014H\u0002J\u0016\u0010\u001e\u001a\u00020\u00122\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0014H\u0002J\u0016\u0010 \u001a\u00020\u00122\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0014H\u0002J\u0010\u0010!\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\u0005H\u0002J\u001e\u0010$\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0014\u0018\u00010\u00142\u0006\u0010\b\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00050\u0014X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/wangzan101/mika/core/cap/root/RootCommandClass;", "", "<init>", "()V", "SYSTEM_COMMAND_PATH", "", "classify", "Lcom/wangzan101/mika/core/cap/root/RootCommandClass$Kind;", "command", "READERS", "", "DUMPSYS_WRITES", "PM_READ", "PRAGMA_READ", "SQLITE_DOT_READ", "SQLITE_FLAGS", "SQLITE_OPTS_WITH_VALUE", "readOnly", "", "words", "", "ASSIGNMENT", "Lkotlin/text/Regex;", "LOCALE_ASSIGNMENTS", "FIND_WRITES", "LOGCAT_READ_FLAGS", "LOGCAT_READ_LONG_VALUES", "LOGCAT_READ_VALUES", "LOGCAT_FILTER", "DMESG_WRITES", "logcatReadOnly", "args", "sqliteReadOnly", "sqlReadOnly", "s", "WRITE_SQL", "split", "Kind", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RootCommandClass {
    private static final Set<String> DMESG_WRITES;
    private static final Regex LOGCAT_FILTER;
    private static final Set<String> LOGCAT_READ_LONG_VALUES;
    private static final Set<String> LOGCAT_READ_VALUES;
    public static final String SYSTEM_COMMAND_PATH = "/system/bin";
    private static final List<String> WRITE_SQL;
    public static final RootCommandClass INSTANCE = new RootCommandClass();
    private static final Set<String> READERS = SetsKt.setOf((Object[]) new String[]{"ls", "cat", "head", "tail", "wc", "stat", "du", "df", "grep", "egrep", "fgrep", "id", "whoami", "uname", "getprop", "ps", "pwd", "echo", "printf", "file", "md5sum", "sha1sum", "sha256sum", "sha512sum", "readlink", "realpath", "basename", "dirname", "test", "[", "true", "false", "which", "uptime", "free", "cut", "tr", "strings", "od", "hexdump", "cmp", "diff", "base64", "getenforce", "lsof", "netstat", "nproc", "printenv", "cd", "sleep", "lsattr", "nl", "column", McpCategory.COMM, "expr", "seq", "rev", "fold", "tac"});
    private static final Set<String> DUMPSYS_WRITES = SetsKt.setOf((Object[]) new String[]{"set", "reset", "unplug", "force-idle", "unforce", "enable", "disable", "step", "whitelist", "tempwhitelist", "put", "delete", "clear"});
    private static final Set<String> PM_READ = SetsKt.setOf((Object[]) new String[]{"list", "path", ArchiveStreamFactory.DUMP, "resolve-activity", "query-activities", "query-services", "query-receivers", "get-install-location", "get-max-users", "get-max-running-users", "has-feature", "get-app-links", "get-privapp-permissions"});
    private static final Set<String> PRAGMA_READ = SetsKt.setOf((Object[]) new String[]{"table_info", "table_xinfo", "table_list", "index_list", "index_info", "index_xinfo", "foreign_key_list", "database_list", "user_version", "schema_version", "application_id", "page_count", "page_size", "integrity_check", "quick_check", "compile_options", "encoding", "journal_mode", "function_list", "collation_list", "freelist_count"});
    private static final Set<String> SQLITE_DOT_READ = SetsKt.setOf((Object[]) new String[]{".tables", ".schema", ".indexes", ".indices", ".headers", ".mode", ".dump", ".databases", ".fullschema", ".show", ".width", ".nullvalue", ".separator"});
    private static final Set<String> SQLITE_FLAGS = SetsKt.setOf((Object[]) new String[]{"-header", "-noheader", "-csv", "-json", "-line", "-list", "-column", "-html", "-box", "-table", "-markdown", "-readonly", "-batch", "-bail", "-echo", "-quote", "-tabs", "-ascii"});
    private static final Set<String> SQLITE_OPTS_WITH_VALUE = SetsKt.setOf((Object[]) new String[]{"-separator", "-newline", "-nullvalue"});
    private static final Regex ASSIGNMENT = new Regex("[A-Za-z_][A-Za-z0-9_]*=.*");
    private static final Set<String> LOCALE_ASSIGNMENTS = SetsKt.setOf((Object[]) new String[]{"LANG", "LC_ALL"});
    private static final Set<String> FIND_WRITES = SetsKt.setOf((Object[]) new String[]{"-delete", "-exec", "-execdir", "-ok", "-okdir", "-fprint", "-fprint0", "-fprintf", "-fls"});
    private static final Set<String> LOGCAT_READ_FLAGS = SetsKt.setOf((Object[]) new String[]{"-d", "-D", "-h", "-L", "-g", "-S", "-p", "-s", "-B", "--help", "--last", "--statistics"});

    /* JADX INFO: compiled from: RootCommandClass.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/core/cap/root/RootCommandClass$Kind;", "", "<init>", "(Ljava/lang/String;I)V", "ReadOnly", "Changes", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Kind {
        ReadOnly,
        Changes;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Kind> getEntries() {
            return $ENTRIES;
        }
    }

    private RootCommandClass() {
    }

    public final Kind classify(String command) {
        Intrinsics.checkNotNullParameter(command, "command");
        List<List<String>> listSplit = split(command);
        if (listSplit != null && !listSplit.isEmpty()) {
            List<List<String>> list = listSplit;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (!readOnly((List) it.next())) {
                        return Kind.Changes;
                    }
                }
            }
            return Kind.ReadOnly;
        }
        return Kind.Changes;
    }

    static {
        Set<String> of = SetsKt.setOf((Object[]) new String[]{"--buffer", "--format", "--max-count", "--pid", "--regex", "--tail", "--uid"});
        LOGCAT_READ_LONG_VALUES = of;
        LOGCAT_READ_VALUES = SetsKt.plus((Set) of, (Iterable) SetsKt.setOf((Object[]) new String[]{"-b", "-e", "-m", "-t", "-T", "-v"}));
        LOGCAT_FILTER = new Regex("[A-Za-z0-9_.][A-Za-z0-9_.:-]*");
        DMESG_WRITES = SetsKt.setOf((Object[]) new String[]{"-c", "-C", "-n", "--clear", "--console-level", "--read-clear"});
        WRITE_SQL = CollectionsKt.listOf((Object[]) new String[]{"insert", "update", "delete", "replace", "drop", "create", "alter", HelperHandoff.METHOD_ATTACH, "detach", "vacuum", "reindex", "load_extension", "writefile", "edit"});
    }

    /* JADX WARN: Code duplicated, block: B:176:0x02dc  */
    private final boolean readOnly(List<String> words) {
        boolean z;
        boolean z2;
        int i;
        List<String> list = words;
        Regex regex = ASSIGNMENT;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!regex.matches((CharSequence) obj)) {
                break;
            }
            arrayList.add(obj);
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = arrayList2;
        if (!(arrayList3 instanceof Collection) || !arrayList3.isEmpty()) {
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                if (!LOCALE_ASSIGNMENTS.contains(StringsKt.substringBefore$default((String) it.next(), '=', (String) null, 2, (Object) null))) {
                    return false;
                }
            }
        }
        List listDrop = CollectionsKt.drop(list, arrayList2.size());
        if (listDrop.isEmpty()) {
            return true;
        }
        String str = (String) listDrop.get(0);
        List<String> listDrop2 = CollectionsKt.drop(listDrop, 1);
        if (StringsKt.contains$default((CharSequence) str, '$', false, 2, (Object) null)) {
            return false;
        }
        String strRemovePrefix = StringsKt.removePrefix(str, (CharSequence) "/system/bin/");
        if (StringsKt.contains$default((CharSequence) strRemovePrefix, IOUtils.DIR_SEPARATOR_UNIX, false, 2, (Object) null)) {
            return false;
        }
        if ((Intrinsics.areEqual(strRemovePrefix, "toybox") || Intrinsics.areEqual(strRemovePrefix, "busybox")) && !listDrop2.isEmpty()) {
            strRemovePrefix = listDrop2.get(0);
            listDrop2 = CollectionsKt.drop(listDrop2, 1);
        }
        if (!READERS.contains(strRemovePrefix)) {
            if (Intrinsics.areEqual(strRemovePrefix, "dumpsys")) {
                List<String> list2 = listDrop2;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator<T> it2 = list2.iterator();
                    while (it2.hasNext()) {
                        if (DUMPSYS_WRITES.contains((String) it2.next())) {
                            return false;
                        }
                    }
                }
            } else if (Intrinsics.areEqual(strRemovePrefix, "date")) {
                List<String> list3 = listDrop2;
                if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                    for (String str2 : list3) {
                        if (StringsKt.startsWith$default(str2, "-s", false, 2, (Object) null) || StringsKt.startsWith$default(str2, "--set", false, 2, (Object) null)) {
                            return false;
                        }
                    }
                }
            } else if (Intrinsics.areEqual(strRemovePrefix, "sort")) {
                List<String> list4 = listDrop2;
                if (!(list4 instanceof Collection) || !list4.isEmpty()) {
                    for (String str3 : list4) {
                        if ((StringsKt.startsWith$default(str3, "-", false, 2, (Object) null) && !StringsKt.startsWith$default(str3, "--", false, 2, (Object) null) && StringsKt.contains$default((CharSequence) str3, 'o', false, 2, (Object) null)) || StringsKt.startsWith$default(str3, "--output", false, 2, (Object) null)) {
                            return false;
                        }
                    }
                }
            } else if (Intrinsics.areEqual(strRemovePrefix, "uniq")) {
                List<String> list5 = listDrop2;
                if ((list5 instanceof Collection) && list5.isEmpty()) {
                    i = 0;
                } else {
                    Iterator<T> it3 = list5.iterator();
                    i = 0;
                    while (it3.hasNext()) {
                        if (!StringsKt.startsWith$default((String) it3.next(), "-", false, 2, (Object) null) && (i = i + 1) < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                }
                if (i > 1) {
                    return false;
                }
            } else if (Intrinsics.areEqual(strRemovePrefix, "find")) {
                List<String> list6 = listDrop2;
                if (!(list6 instanceof Collection) || !list6.isEmpty()) {
                    Iterator<T> it4 = list6.iterator();
                    while (it4.hasNext()) {
                        if (FIND_WRITES.contains((String) it4.next())) {
                            return false;
                        }
                    }
                }
            } else {
                if (Intrinsics.areEqual(strRemovePrefix, "logcat")) {
                    return logcatReadOnly(listDrop2);
                }
                if (!Intrinsics.areEqual(strRemovePrefix, "dmesg")) {
                    if (!Intrinsics.areEqual(strRemovePrefix, "mount") && !Intrinsics.areEqual(strRemovePrefix, "env")) {
                        if (Intrinsics.areEqual(strRemovePrefix, "pm")) {
                            return CollectionsKt.contains(PM_READ, CollectionsKt.firstOrNull((List) listDrop2));
                        }
                        if (!Intrinsics.areEqual(strRemovePrefix, "cmd")) {
                            if (!Intrinsics.areEqual(strRemovePrefix, "settings")) {
                                if (Intrinsics.areEqual(strRemovePrefix, "sqlite3")) {
                                    return sqliteReadOnly(listDrop2);
                                }
                                return false;
                            }
                            ArrayList arrayList4 = new ArrayList();
                            boolean z3 = false;
                            for (Object obj2 : listDrop2) {
                                if (z3) {
                                    arrayList4.add(obj2);
                                } else {
                                    String str4 = (String) obj2;
                                    if (StringsKt.startsWith$default(str4, "--", false, 2, (Object) null)) {
                                        z = true;
                                    } else {
                                        String str5 = str4;
                                        int i2 = 0;
                                        while (true) {
                                            if (i2 >= str5.length()) {
                                                z2 = true;
                                                break;
                                            }
                                            if (!Character.isDigit(str5.charAt(i2))) {
                                                z2 = false;
                                                break;
                                            }
                                            i2++;
                                        }
                                        if (z2) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                    }
                                    if (!z) {
                                        arrayList4.add(obj2);
                                        z3 = true;
                                    }
                                }
                            }
                            String str6 = (String) CollectionsKt.firstOrNull((List) arrayList4);
                            if (!Intrinsics.areEqual(str6, "get") && !Intrinsics.areEqual(str6, "list")) {
                                return false;
                            }
                        } else if (!Intrinsics.areEqual(CollectionsKt.firstOrNull((List) listDrop2), MainScreenWatch.KEY_PACKAGE) || !CollectionsKt.contains(PM_READ, CollectionsKt.getOrNull(listDrop2, 1))) {
                            return false;
                        }
                    }
                    return listDrop2.isEmpty();
                }
                List<String> list7 = listDrop2;
                if (!(list7 instanceof Collection) || !list7.isEmpty()) {
                    Iterator<T> it5 = list7.iterator();
                    while (it5.hasNext()) {
                        if (DMESG_WRITES.contains((String) it5.next())) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    private final boolean logcatReadOnly(List<String> args) {
        int i = 0;
        while (i < args.size()) {
            int i2 = i + 1;
            String str = args.get(i);
            if (Intrinsics.areEqual(str, "--")) {
                return true;
            }
            if (!LOGCAT_READ_FLAGS.contains(str)) {
                String str2 = str;
                if (!LOGCAT_FILTER.matches(str2)) {
                    if (LOGCAT_READ_VALUES.contains(str)) {
                        i += 2;
                        String str3 = (String) CollectionsKt.getOrNull(args, i2);
                        if (str3 == null) {
                            return false;
                        }
                        String str4 = str3;
                        if (str4.length() != 0) {
                            for (int i3 = 0; i3 < str4.length(); i3++) {
                                if (!StringsKt.contains$default((CharSequence) "*?[{", str4.charAt(i3), false, 2, (Object) null)) {
                                }
                            }
                        }
                        return false;
                    }
                    if (!StringsKt.contains$default((CharSequence) str2, '=', false, 2, (Object) null) || !LOGCAT_READ_LONG_VALUES.contains(StringsKt.substringBefore$default(str, '=', (String) null, 2, (Object) null))) {
                        return false;
                    }
                    String strSubstringAfter$default = StringsKt.substringAfter$default(str, '=', (String) null, 2, (Object) null);
                    for (int i4 = 0; i4 < strSubstringAfter$default.length(); i4++) {
                        if (StringsKt.contains$default((CharSequence) "*?[{", strSubstringAfter$default.charAt(i4), false, 2, (Object) null)) {
                            return false;
                        }
                    }
                }
            }
            i = i2;
        }
        return true;
    }

    private final boolean sqliteReadOnly(List<String> args) {
        ArrayList arrayList = new ArrayList();
        String str = null;
        int i = 0;
        while (i < args.size()) {
            String str2 = args.get(i);
            if (str != null || !SQLITE_FLAGS.contains(str2)) {
                if (str == null && SQLITE_OPTS_WITH_VALUE.contains(str2)) {
                    i++;
                } else if (str == null && Intrinsics.areEqual(str2, "-cmd")) {
                    ArrayList arrayList2 = arrayList;
                    i++;
                    String str3 = (String) CollectionsKt.getOrNull(args, i);
                    if (str3 == null) {
                        return false;
                    }
                    arrayList2.add(str3);
                } else {
                    if (str == null && StringsKt.startsWith$default(str2, "-", false, 2, (Object) null)) {
                        return false;
                    }
                    if (str == null) {
                        str = str2;
                    } else {
                        arrayList.add(str2);
                    }
                }
            }
            i++;
        }
        if (str == null || arrayList.isEmpty()) {
            return false;
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            CollectionsKt.addAll(arrayList3, StringsKt.split$default((CharSequence) it.next(), new char[]{';'}, false, 0, 6, (Object) null));
        }
        ArrayList arrayList4 = arrayList3;
        ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList4, 10));
        Iterator it2 = arrayList4.iterator();
        while (it2.hasNext()) {
            arrayList5.add(StringsKt.trim((CharSequence) it2.next()).toString());
        }
        ArrayList arrayList6 = new ArrayList();
        for (Object obj : arrayList5) {
            if (((String) obj).length() > 0) {
                arrayList6.add(obj);
            }
        }
        ArrayList arrayList7 = arrayList6;
        if (arrayList7.isEmpty()) {
            return false;
        }
        ArrayList arrayList8 = arrayList7;
        if (!(arrayList8 instanceof Collection) || !arrayList8.isEmpty()) {
            Iterator it3 = arrayList8.iterator();
            while (it3.hasNext()) {
                if (!sqlReadOnly((String) it3.next())) {
                    return false;
                }
            }
        }
        return true;
    }

    private final boolean sqlReadOnly(String s) {
        String lowerCase = s.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (StringsKt.startsWith$default(lowerCase, ".", false, 2, (Object) null)) {
            return SQLITE_DOT_READ.contains(CollectionsKt.first((List) new Regex("\\s+").split(lowerCase, 0)));
        }
        String str = lowerCase;
        String str2 = (String) CollectionsKt.first((List) new Regex("[\\s(]+").split(str, 0));
        int iHashCode = str2.hashCode();
        if (iHashCode != -1309162249) {
            if (iHashCode != -980228804) {
                if (iHashCode != -906021636 || !str2.equals("select")) {
                    return false;
                }
            } else if (!str2.equals("pragma") || StringsKt.contains$default((CharSequence) str, '=', false, 2, (Object) null) || !PRAGMA_READ.contains(StringsKt.substringAfter$default(StringsKt.trim((CharSequence) StringsKt.substringBefore$default(StringsKt.trim((CharSequence) StringsKt.removePrefix(lowerCase, (CharSequence) "pragma")).toString(), '(', (String) null, 2, (Object) null)).toString(), '.', (String) null, 2, (Object) null))) {
                return false;
            }
            return true;
        }
        if (!str2.equals("explain")) {
            return false;
        }
        List<String> list = WRITE_SQL;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (new Regex("\\b" + ((String) it.next()) + "\\b").containsMatchIn(str)) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [T, java.util.List] */
    private final List<List<String>> split(String command) {
        int i;
        boolean z;
        boolean z2;
        Character orNull;
        int i2;
        boolean z3;
        String str = command;
        ArrayList arrayList = new ArrayList();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new ArrayList();
        StringBuilder sb = new StringBuilder();
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        int length = 0;
        boolean z4 = false;
        boolean z5 = false;
        while (length < command.length()) {
            char cCharAt = str.charAt(length);
            String str2 = str;
            int i3 = length + 1;
            Character orNull2 = StringsKt.getOrNull(str2, i3);
            if (z4) {
                if (cCharAt == '\'') {
                    i = 1;
                    z4 = false;
                } else {
                    sb.append(cCharAt);
                    z = z5;
                    i = 1;
                    z5 = z;
                }
                length += i;
            } else {
                if (cCharAt == '\\' && orNull2 != null) {
                    sb.append(orNull2.charValue());
                    booleanRef.element = true;
                    length = i3;
                    i = 1;
                } else {
                    if (cCharAt == '`' || cCharAt == '$') {
                        return null;
                    }
                    if (z5) {
                        if (cCharAt == '\"') {
                            i = 1;
                            z5 = false;
                        } else {
                            sb.append(cCharAt);
                            z = z5;
                            i = 1;
                            z5 = z;
                        }
                    } else if (cCharAt == '\'') {
                        booleanRef.element = true;
                        i = 1;
                        z4 = true;
                    } else if (cCharAt == '\"') {
                        booleanRef.element = true;
                        i = 1;
                        z5 = true;
                    } else {
                        if (cCharAt == '>' || (cCharAt == '&' && orNull2 != null && orNull2.charValue() == '>')) {
                            z2 = z5;
                            if (!booleanRef.element) {
                                split$endWord(booleanRef, objectRef, sb);
                                break;
                            }
                            StringBuilder sb2 = sb;
                            int i4 = 0;
                            while (true) {
                                if (i4 >= sb2.length()) {
                                    StringsKt.clear(sb);
                                    booleanRef.element = false;
                                    break;
                                }
                                if (!Character.isDigit(sb2.charAt(i4))) {
                                    split$endWord(booleanRef, objectRef, sb);
                                    break;
                                }
                                i4++;
                            }
                            int i5 = length + (cCharAt == '&' ? 2 : 1);
                            Character orNull3 = StringsKt.getOrNull(str2, i5);
                            if ((orNull3 != null && orNull3.charValue() == '>') || ((orNull = StringsKt.getOrNull(str2, i5)) != null && orNull.charValue() == '|')) {
                                i5++;
                            }
                            Character orNull4 = StringsKt.getOrNull(str2, i5);
                            if (orNull4 != null && orNull4.charValue() == '&') {
                                int i6 = i5 + 1;
                                String strDrop = StringsKt.drop(str, i6);
                                int length2 = strDrop.length();
                                for (int i7 = 0; i7 < length2; i7++) {
                                    char cCharAt2 = strDrop.charAt(i7);
                                    if (!Character.isDigit(cCharAt2) && cCharAt2 != '-') {
                                        strDrop = strDrop.substring(0, i7);
                                        Intrinsics.checkNotNullExpressionValue(strDrop, "substring(...)");
                                        break;
                                    }
                                }
                                if (strDrop.length() == 0) {
                                    return null;
                                }
                                length = i6 + strDrop.length();
                            } else {
                                while (true) {
                                    Character orNull5 = StringsKt.getOrNull(str2, i5);
                                    if (orNull5 == null || !CharsKt.isWhitespace(orNull5.charValue())) {
                                        break;
                                    }
                                    i5++;
                                }
                                String strDrop2 = StringsKt.drop(str, i5);
                                int length3 = strDrop2.length();
                                for (int i8 = 0; i8 < length3; i8++) {
                                    char cCharAt3 = strDrop2.charAt(i8);
                                    if (CharsKt.isWhitespace(cCharAt3)) {
                                        i2 = 0;
                                    } else {
                                        i2 = 0;
                                        if (!StringsKt.contains$default((CharSequence) ";&|()<>", cCharAt3, false, 2, (Object) null)) {
                                        }
                                    }
                                    strDrop2 = strDrop2.substring(i2, i8);
                                    Intrinsics.checkNotNullExpressionValue(strDrop2, "substring(...)");
                                    break;
                                }
                                if (!Intrinsics.areEqual(strDrop2, "/dev/null")) {
                                    return null;
                                }
                                length = i5 + strDrop2.length();
                                str = command;
                            }
                        } else if (cCharAt == '<') {
                            if (!booleanRef.element) {
                                split$endWord(booleanRef, objectRef, sb);
                                break;
                            }
                            StringBuilder sb3 = sb;
                            int i9 = 0;
                            while (true) {
                                if (i9 >= sb3.length()) {
                                    StringsKt.clear(sb);
                                    booleanRef.element = false;
                                    break;
                                }
                                if (!Character.isDigit(sb3.charAt(i9))) {
                                    split$endWord(booleanRef, objectRef, sb);
                                    break;
                                }
                                i9++;
                            }
                            if (orNull2 != null && orNull2.charValue() == '<') {
                                return null;
                            }
                            if (orNull2 != null && orNull2.charValue() == '>') {
                                return null;
                            }
                            if (orNull2 != null && orNull2.charValue() == '(') {
                                return null;
                            }
                            int i10 = i3;
                            while (true) {
                                Character orNull6 = StringsKt.getOrNull(str2, i10);
                                if (orNull6 == null || !CharsKt.isWhitespace(orNull6.charValue())) {
                                    break;
                                }
                                i10++;
                            }
                            String strDrop3 = StringsKt.drop(str, i10);
                            int length4 = strDrop3.length();
                            int i11 = 0;
                            while (true) {
                                if (i11 >= length4) {
                                    z2 = z5;
                                    z3 = false;
                                    break;
                                }
                                char cCharAt4 = strDrop3.charAt(i11);
                                if (CharsKt.isWhitespace(cCharAt4)) {
                                    z2 = z5;
                                    z3 = false;
                                } else {
                                    z2 = z5;
                                    int i12 = length4;
                                    z3 = false;
                                    if (!StringsKt.contains$default((CharSequence) ";&|()<>", cCharAt4, false, 2, (Object) null)) {
                                        i11++;
                                        length4 = i12;
                                        z5 = z2;
                                    }
                                }
                                strDrop3 = strDrop3.substring(z3 ? 1 : 0, i11);
                                Intrinsics.checkNotNullExpressionValue(strDrop3, "substring(...)");
                                break;
                            }
                            String str3 = strDrop3;
                            if (str3.length() == 0 || StringsKt.contains$default((CharSequence) str3, '$', z3, 2, (Object) null)) {
                                return null;
                            }
                            length = i10 + strDrop3.length();
                        } else {
                            z = z5;
                            if (StringsKt.contains$default((CharSequence) ";&|\n()", cCharAt, false, 2, (Object) null)) {
                                split$endCommand(objectRef, arrayList, booleanRef, sb);
                            } else {
                                if (CharsKt.isWhitespace(cCharAt)) {
                                    split$endWord(booleanRef, objectRef, sb);
                                } else {
                                    sb.append(cCharAt);
                                    i = 1;
                                    booleanRef.element = true;
                                }
                                z5 = z;
                            }
                            i = 1;
                            z5 = z;
                        }
                        z5 = z2;
                    }
                }
                length += i;
            }
        }
        boolean z6 = z5;
        if (z4 || z6) {
            return null;
        }
        split$endCommand(objectRef, arrayList, booleanRef, sb);
        ArrayList<List> arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        for (List list : arrayList2) {
            ArrayList arrayList4 = new ArrayList();
            for (Object obj : list) {
                String str4 = (String) obj;
                if (!Intrinsics.areEqual(str4, "{") && !Intrinsics.areEqual(str4, "}")) {
                    arrayList4.add(obj);
                }
            }
            arrayList3.add(arrayList4);
        }
        ArrayList arrayList5 = new ArrayList();
        for (Object obj2 : arrayList3) {
            if (!((List) obj2).isEmpty()) {
                arrayList5.add(obj2);
            }
        }
        return arrayList5;
    }

    private static final void split$endWord(Ref.BooleanRef booleanRef, Ref.ObjectRef<List<String>> objectRef, StringBuilder sb) {
        if (booleanRef.element) {
            objectRef.element.add(sb.toString());
        }
        StringsKt.clear(sb);
        booleanRef.element = false;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [T, java.util.List] */
    private static final void split$endCommand(Ref.ObjectRef<List<String>> objectRef, List<List<String>> list, Ref.BooleanRef booleanRef, StringBuilder sb) {
        split$endWord(booleanRef, objectRef, sb);
        if (!objectRef.element.isEmpty()) {
            list.add(objectRef.element);
        }
        objectRef.element = new ArrayList();
    }
}

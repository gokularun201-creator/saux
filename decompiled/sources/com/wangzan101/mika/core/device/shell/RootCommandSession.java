package com.wangzan101.mika.core.device.shell;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: RootCommandSession.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\f0\f2\u0012\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\f0\fH\u0000¢\u0006\u0002\b\u000eJ\u0016\u0010\u000f\u001a\u00020\u00052\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/core/device/shell/RootCommandSession;", "", "<init>", "()V", "SYSTEM_SHELL", "", "androidScript", "getAndroidScript", "()Ljava/lang/String;", "script", "shell", "setsid", "", "kill", "script$core", "available", "command", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RootCommandSession {
    public static final RootCommandSession INSTANCE;
    private static final String SYSTEM_SHELL = "/system/bin/sh";
    private static final String androidScript;

    private RootCommandSession() {
    }

    public final String getAndroidScript() {
        return androidScript;
    }

    static {
        RootCommandSession rootCommandSession = new RootCommandSession();
        INSTANCE = rootCommandSession;
        androidScript = rootCommandSession.script$core(SYSTEM_SHELL, CollectionsKt.listOf((Object[]) new List[]{CollectionsKt.listOf("/system/bin/setsid"), CollectionsKt.listOf((Object[]) new String[]{"/system/bin/toybox", "setsid"})}), CollectionsKt.listOf((Object[]) new List[]{CollectionsKt.listOf("/system/bin/kill"), CollectionsKt.listOf("kill"), CollectionsKt.listOf((Object[]) new String[]{"/system/bin/toybox", "kill"})}));
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0050  */
    /* JADX WARN: Code duplicated, block: B:21:0x005a  */
    /* JADX WARN: Code duplicated, block: B:29:0x0095  */
    /* JADX WARN: Code duplicated, block: B:31:0x009d  */
    /* JADX WARN: Code duplicated, block: B:35:0x00be  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:42:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:45:0x0108  */
    /* JADX WARN: Code duplicated, block: B:47:0x0110  */
    /* JADX WARN: Code duplicated, block: B:50:0x012f  */
    /* JADX WARN: Code duplicated, block: B:51:0x0131  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e4 A[EDGE_INSN: B:56:0x00e4->B:37:0x00e4 BREAK  A[LOOP:0: B:27:0x0085->B:36:0x00bf], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x00bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0069 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:? A[LOOP:2: B:19:0x0054->B:64:?, LOOP_END, SYNTHETIC] */
    public final String script$core(String shell, List<? extends List<String>> setsid, List<? extends List<String>> kill) {
        List<? extends List<String>> list;
        Iterator<T> it;
        StringBuilder sb;
        Iterator<T> it2;
        int i;
        int i2;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(shell, "shell");
        Intrinsics.checkNotNullParameter(setsid, "setsid");
        Intrinsics.checkNotNullParameter(kill, "kill");
        List<? extends List<String>> list2 = setsid;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            list = kill;
            if (list instanceof Collection) {
                it = list.iterator();
                while (it.hasNext()) {
                    if (!((List) it.next()).isEmpty()) {
                    }
                }
            } else {
                it = list.iterator();
                while (it.hasNext()) {
                    if (!((List) it.next()).isEmpty()) {
                    }
                }
            }
            sb = new StringBuilder("mika_supervise='set +m\ngroup=$$\nexec 3<&0\n\"$3\" -c \"$1\" </dev/null 3<&- &\nchild=$!\n(\n    IFS= read -r stop <&3\n    $2 -s KILL -- \"-$group\" 2>/dev/null\n) &\nwatcher=$!\nexec 3<&-\nwait \"$child\"\nstatus=$?\n$2 -s KILL -- \"$watcher\" 2>/dev/null\nwait \"$watcher\" 2>/dev/null\nexit \"$status\"'; mika_kill=; ");
            it2 = kill.iterator();
            i = 0;
            i2 = 0;
            while (true) {
                str = "if ";
                if (it2.hasNext()) {
                    break;
                    break;
                }
                Object next = it2.next();
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                List<String> list3 = (List) next;
                String strJoinToString$default = CollectionsKt.joinToString$default(list3, StringUtils.SPACE, null, null, 0, null, null, 62, null);
                if (i2 == 0) {
                    str = "elif ";
                }
                sb.append(str).append(INSTANCE.available(list3)).append(" && ").append(strJoinToString$default).append(" -s 0 -- \"$$\" >/dev/null 2>&1; then mika_kill=\"").append(strJoinToString$default).append("\"; ");
                i2 = i3;
            }
            if (!kill.isEmpty()) {
                sb.append("fi; ");
            }
            if (!setsid.isEmpty()) {
                sb.append("if [ -n \"$mika_kill\" ]; then ");
                for (Object obj : list2) {
                    int i4 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    List<String> list4 = (List) obj;
                    String strJoinToString$default2 = CollectionsKt.joinToString$default(list4, StringUtils.SPACE, null, null, 0, null, null, 62, null);
                    if (i == 0) {
                        str2 = "if ";
                    } else {
                        str2 = "elif ";
                    }
                    sb.append(str2).append(INSTANCE.available(list4)).append(" && ").append(strJoinToString$default2).append(" -w \"").append(shell).append("\" -c 'exit 0' </dev/null >/dev/null 2>&1; then exec ").append(strJoinToString$default2).append(" -w \"").append(shell).append("\" -c \"$mika_supervise\" mika-root \"$c\" \"$mika_kill\" \"").append(shell).append("\"; ");
                    i = i4;
                }
                sb.append("fi; fi; ");
            }
            sb.append("exec \"").append(shell).append("\" -c \"$c\" </dev/null");
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        Iterator<T> it3 = list2.iterator();
        while (it3.hasNext()) {
            if (!((List) it3.next()).isEmpty()) {
            }
        }
        list = kill;
        if ((list instanceof Collection) || !list.isEmpty()) {
            it = list.iterator();
            while (it.hasNext()) {
                if (!((List) it.next()).isEmpty()) {
                }
            }
        }
        sb = new StringBuilder("mika_supervise='set +m\ngroup=$$\nexec 3<&0\n\"$3\" -c \"$1\" </dev/null 3<&- &\nchild=$!\n(\n    IFS= read -r stop <&3\n    $2 -s KILL -- \"-$group\" 2>/dev/null\n) &\nwatcher=$!\nexec 3<&-\nwait \"$child\"\nstatus=$?\n$2 -s KILL -- \"$watcher\" 2>/dev/null\nwait \"$watcher\" 2>/dev/null\nexit \"$status\"'; mika_kill=; ");
        it2 = kill.iterator();
        i = 0;
        i2 = 0;
        while (true) {
            str = "if ";
            if (it2.hasNext()) {
                break;
            }
            Object next2 = it2.next();
            int i5 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            List<String> list5 = (List) next2;
            String strJoinToString$default3 = CollectionsKt.joinToString$default(list5, StringUtils.SPACE, null, null, 0, null, null, 62, null);
            if (i2 == 0) {
                str = "elif ";
            }
            sb.append(str).append(INSTANCE.available(list5)).append(" && ").append(strJoinToString$default3).append(" -s 0 -- \"$$\" >/dev/null 2>&1; then mika_kill=\"").append(strJoinToString$default3).append("\"; ");
            i2 = i5;
        }
        if (!kill.isEmpty()) {
            sb.append("fi; ");
        }
        if (!setsid.isEmpty()) {
            sb.append("if [ -n \"$mika_kill\" ]; then ");
            while (r1.hasNext()) {
                int i6 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                List<String> list6 = (List) obj;
                String strJoinToString$default4 = CollectionsKt.joinToString$default(list6, StringUtils.SPACE, null, null, 0, null, null, 62, null);
                if (i == 0) {
                    str2 = "if ";
                } else {
                    str2 = "elif ";
                }
                sb.append(str2).append(INSTANCE.available(list6)).append(" && ").append(strJoinToString$default4).append(" -w \"").append(shell).append("\" -c 'exit 0' </dev/null >/dev/null 2>&1; then exec ").append(strJoinToString$default4).append(" -w \"").append(shell).append("\" -c \"$mika_supervise\" mika-root \"$c\" \"$mika_kill\" \"").append(shell).append("\"; ");
                i = i6;
            }
            sb.append("fi; fi; ");
        }
        sb.append("exec \"").append(shell).append("\" -c \"$c\" </dev/null");
        String string2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return string2;
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    private final String available(List<String> command) {
        if (StringsKt.startsWith$default((CharSequence) command.get(0), IOUtils.DIR_SEPARATOR_UNIX, false, 2, (Object) null)) {
            return "[ -x " + ((Object) command.get(0)) + " ]";
        }
        return "command -v " + ((Object) command.get(0)) + " >/dev/null 2>&1";
    }
}

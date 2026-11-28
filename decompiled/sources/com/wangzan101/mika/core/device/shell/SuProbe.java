package com.wangzan101.mika.core.device.shell;

import com.wangzan101.mika.core.cap.root.RootCommandClass;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.task.TaskService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: RootAccess.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\t\u001a\u0004\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r0\fJ\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u0006¢\u0006\u0002\u0010\u0013J\u001e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0011J\u001c\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0006J\u001c\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0006R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/wangzan101/mika/core/device/shell/SuProbe;", "", "<init>", "()V", "DIRS", "", "", "getDIRS", "()Ljava/util/List;", "find", "path", "exists", "Lkotlin/Function1;", "", "UID", "Lkotlin/text/Regex;", HelperHandoff.KEY_UID, "", "output", "(Ljava/lang/String;)Ljava/lang/Integer;", TaskService.EXTRA_ANSWER, "Lcom/wangzan101/mika/core/device/shell/SuAnswer;", "timedOut", "expectUid", "rootArgs", "su", "command", "shellArgs", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SuProbe {
    public static final SuProbe INSTANCE = new SuProbe();
    private static final List<String> DIRS = CollectionsKt.listOf((Object[]) new String[]{RootCommandClass.SYSTEM_COMMAND_PATH, "/system/xbin", "/sbin", "/su/bin", "/system/sbin", "/vendor/bin", "/odm/bin", "/debug_ramdisk"});
    private static final Regex UID = new Regex("uid=(\\d+)");

    private SuProbe() {
    }

    public final List<String> getDIRS() {
        return DIRS;
    }

    public final String find(String path, Function1<? super String, Boolean> exists) {
        Object obj;
        Intrinsics.checkNotNullParameter(exists, "exists");
        if (path == null) {
            path = "";
        }
        List listSplit$default = StringsKt.split$default((CharSequence) path, new char[]{AbstractJsonLexerKt.COLON}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt.trimEnd(StringsKt.trim((CharSequence) it.next()).toString(), IOUtils.DIR_SEPARATOR_UNIX));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (true) {
            obj = null;
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            if (StringsKt.startsWith$default((String) next, "/", false, 2, (Object) null)) {
                arrayList2.add(next);
            }
        }
        List listDistinct = CollectionsKt.distinct(CollectionsKt.plus((Collection) arrayList2, (Iterable) DIRS));
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listDistinct, 10));
        Iterator it3 = listDistinct.iterator();
        while (it3.hasNext()) {
            arrayList3.add(((String) it3.next()) + "/su");
        }
        for (Object obj2 : arrayList3) {
            if (exists.invoke(obj2).booleanValue()) {
                obj = obj2;
                break;
            }
        }
        return (String) obj;
    }

    public final Integer uid(String output) {
        Object next;
        List<String> groupValues;
        String str;
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(output, "output");
        String str2 = output;
        MatchResult matchResultFind$default = Regex.find$default(UID, str2, 0, 2, null);
        if (matchResultFind$default != null && (groupValues = matchResultFind$default.getGroupValues()) != null && (str = groupValues.get(1)) != null && (intOrNull = StringsKt.toIntOrNull(str)) != null) {
            return intOrNull;
        }
        Iterator it = SequencesKt.map(StringsKt.lineSequence(str2), new Function1() { // from class: com.wangzan101.mika.core.device.shell.SuProbe$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SuProbe.uid$lambda$3((String) obj);
            }
        }).iterator();
        loop0: while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            String str3 = (String) next;
            if (str3.length() > 0) {
                int i = 0;
                while (true) {
                    if (i >= str3.length()) {
                        break loop0;
                    }
                    if (!Character.isDigit(str3.charAt(i))) {
                        break;
                    }
                    i++;
                }
            }
        }
        String str4 = (String) next;
        if (str4 != null) {
            return StringsKt.toIntOrNull(str4);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String uid$lambda$3(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt.trim((CharSequence) it).toString();
    }

    public final SuAnswer answer(String output, boolean timedOut, int expectUid) {
        Intrinsics.checkNotNullParameter(output, "output");
        Integer numUid = uid(output);
        if (numUid != null && numUid.intValue() == expectUid) {
            return SuAnswer.Granted;
        }
        if (numUid != null) {
            return SuAnswer.WrongUid;
        }
        if (timedOut) {
            return SuAnswer.NoAnswer;
        }
        return SuAnswer.Denied;
    }

    public final List<String> rootArgs(String su, String command) {
        Intrinsics.checkNotNullParameter(su, "su");
        Intrinsics.checkNotNullParameter(command, "command");
        return CollectionsKt.listOf((Object[]) new String[]{su, "-c", command});
    }

    public final List<String> shellArgs(String su, String command) {
        Intrinsics.checkNotNullParameter(su, "su");
        Intrinsics.checkNotNullParameter(command, "command");
        return CollectionsKt.listOf((Object[]) new String[]{su, "2000", "-c", command});
    }
}

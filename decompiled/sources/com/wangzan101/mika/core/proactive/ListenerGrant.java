package com.wangzan101.mika.core.proactive;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: ListenerGrant.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000bJ\u000e\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000bJ\u0018\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000fH\u0002Jd\u0010\u0014\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u000b2\"\u0010\u0016\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00172\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001a2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001a2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001aH\u0086@¢\u0006\u0002\u0010\u001eJ\u000e\u0010\u001f\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/wangzan101/mika/core/proactive/ListenerGrant;", "", "<init>", "()V", "EXEC_TIMEOUT_MS", "", "WAIT_MS", "POLL_MS", "OUTPUT_LOG_LIMIT", "", "command", "", "packageName", "className", "validPackage", "", "s", "validClass", "valid", "allowDollar", "run", "Lcom/wangzan101/mika/core/proactive/GrantResult;", "exec", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "authorized", "Lkotlin/Function0;", "ensureEnabled", "", "onGranted", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "shorten", "output", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ListenerGrant {
    public static final long EXEC_TIMEOUT_MS = 10000;
    public static final ListenerGrant INSTANCE = new ListenerGrant();
    public static final int OUTPUT_LOG_LIMIT = 120;
    public static final long POLL_MS = 200;
    public static final long WAIT_MS = 2000;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.proactive.ListenerGrant$run$1, reason: invalid class name */
    /* JADX INFO: compiled from: ListenerGrant.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.proactive.ListenerGrant", f = "ListenerGrant.kt", i = {0, 0, 1, 1, 1, 1}, l = {71, 86}, m = "run", n = {"authorized", "onGranted", "authorized", "onGranted", "output", "waited"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "J$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ListenerGrant.this.run(null, null, null, null, null, this);
        }
    }

    private ListenerGrant() {
    }

    public final String command(String packageName, String className) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(className, "className");
        if (!validPackage(packageName)) {
            throw new IllegalArgumentException("bad package name".toString());
        }
        if (!validClass(className)) {
            throw new IllegalArgumentException("bad class name".toString());
        }
        return "cmd notification allow_listener '" + packageName + "/" + className + "'";
    }

    public final boolean validPackage(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return valid(s, false);
    }

    public final boolean validClass(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return valid(s, true);
    }

    private final boolean valid(String s, boolean allowDollar) {
        String str = s;
        if (str.length() == 0 || s.length() > 255 || StringsKt.first(str) == '.' || StringsKt.last(str) == '.') {
            return false;
        }
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (('a' > cCharAt || cCharAt >= '{') && (('A' > cCharAt || cCharAt >= '[') && !(('0' <= cCharAt && cCharAt < ':') || cCharAt == '_' || cCharAt == '.' || (allowDollar && cCharAt == '$')))) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00b5 -> B:40:0x00b8). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object run(java.lang.String r9, kotlin.jvm.functions.Function2<? super java.lang.String, ? super kotlin.coroutines.Continuation<? super java.lang.String>, ? extends java.lang.Object> r10, kotlin.jvm.functions.Function0<java.lang.Boolean> r11, kotlin.jvm.functions.Function0<kotlin.Unit> r12, kotlin.jvm.functions.Function0<kotlin.Unit> r13, kotlin.coroutines.Continuation<? super com.wangzan101.mika.core.proactive.GrantResult> r14) {
        /*
            Method dump skipped, instruction units count: 209
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.proactive.ListenerGrant.run(java.lang.String, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final String shorten(String output) {
        Intrinsics.checkNotNullParameter(output, "output");
        String strReplace = new Regex("\\s+").replace(StringsKt.trim((CharSequence) output).toString(), StringUtils.SPACE);
        if (strReplace.length() <= 120) {
            return strReplace;
        }
        return StringsKt.take(strReplace, 120) + "…";
    }
}

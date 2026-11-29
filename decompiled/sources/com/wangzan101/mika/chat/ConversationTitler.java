package com.wangzan101.mika.chat;

import androidx.core.view.MotionEventCompat;
import com.wangzan101.mika.core.model.ChatModel;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.CharsKt;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ConversationTitler.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\f\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J:\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u0011H\u0086@¢\u0006\u0002\u0010\u0014J0\u0010\u0015\u001a\u0004\u0018\u00010\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0016\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u0017J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001f\u001a\u00020\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/wangzan101/mika/chat/ConversationTitler;", "", "<init>", "()V", "TIMEOUT_MS", "", "MAX_TITLE", "", "MAX_INPUT", "ensure", "", "store", "Lcom/wangzan101/mika/chat/ConversationStore;", "id", "", "first", "models", "Lkotlin/Function0;", "", "Lcom/wangzan101/mika/core/model/ChatModel;", "(Lcom/wangzan101/mika/chat/ConversationStore;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generate", "timeoutMs", "(Ljava/util/List;Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "TAG", "Lkotlin/text/Regex;", "WRAP", "", "", "TAIL", "clean", "raw", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ConversationTitler {
    private static final int MAX_INPUT = 400;
    private static final int MAX_TITLE = 50;
    public static final long TIMEOUT_MS = 8000;
    public static final ConversationTitler INSTANCE = new ConversationTitler();
    private static final Regex TAG = new Regex("</?\\s*message\\s*>", RegexOption.IGNORE_CASE);
    private static final Set<Character> WRAP = StringsKt.toSet("\"'“”‘’「」『』《》`*#");
    private static final Set<Character> TAIL = StringsKt.toSet("。.!！?？,，;；:：、 ");
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ConversationTitler$ensure$1, reason: invalid class name */
    /* JADX INFO: compiled from: ConversationTitler.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ConversationTitler", f = "ConversationTitler.kt", i = {0, 0}, l = {29}, m = "ensure", n = {"store", "id"}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ConversationTitler.this.ensure(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ConversationTitler$generate$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ConversationTitler.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ConversationTitler", f = "ConversationTitler.kt", i = {0, 0}, l = {MotionEventCompat.AXIS_GENERIC_12}, m = "generate", n = {"messages", "timeoutMs"}, s = {"L$0", "J$0"})
    static final class C11841 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C11841(Continuation<? super C11841> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ConversationTitler.this.generate(null, null, 0L, this);
        }
    }

    private ConversationTitler() {
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object ensure(ConversationStore conversationStore, String str, String str2, Function0<? extends List<? extends ChatModel>> function0, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object objGenerate$default = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass2.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objGenerate$default);
            if (conversationStore.title(str) != null || !conversationStore.turns(str).isEmpty()) {
                return Unit.INSTANCE;
            }
            List<? extends ChatModel> listInvoke = function0.invoke();
            anonymousClass2.L$0 = conversationStore;
            anonymousClass2.L$1 = str;
            anonymousClass2.label = 1;
            objGenerate$default = generate$default(this, listInvoke, str2, 0L, anonymousClass2, 4, null);
            if (objGenerate$default == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) anonymousClass2.L$1;
            conversationStore = (ConversationStore) anonymousClass2.L$0;
            ResultKt.throwOnFailure(objGenerate$default);
        }
        String str3 = (String) objGenerate$default;
        if (str3 == null) {
            return Unit.INSTANCE;
        }
        conversationStore.setTitle(str, str3);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Object generate$default(ConversationTitler conversationTitler, List list, String str, long j, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            j = 8000;
        }
        return conversationTitler.generate(list, str, j, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:36:0x00f1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:37:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:44:0x0104 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x0105  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00f2 -> B:38:0x00f7). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object generate(java.util.List<? extends com.wangzan101.mika.core.model.ChatModel> r16, java.lang.String r17, long r18, kotlin.coroutines.Continuation<? super java.lang.String> r20) {
        /*
            Method dump skipped, instruction units count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.chat.ConversationTitler.generate(java.util.List, java.lang.String, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String clean$lambda$1(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt.trim((CharSequence) it).toString();
    }

    public final String clean(String raw) {
        Object next;
        String strSubSequence;
        Intrinsics.checkNotNullParameter(raw, "raw");
        Iterator it = SequencesKt.map(StringsKt.lineSequence(raw), new Function1() { // from class: com.wangzan101.mika.chat.ConversationTitler$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConversationTitler.clean$lambda$1((String) obj);
            }
        }).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((String) next).length() <= 0);
        String str = (String) next;
        if (str == null) {
            return null;
        }
        String strReplace = new Regex("^(标题|title)\\s*[:：]\\s*", RegexOption.IGNORE_CASE).replace(str, "");
        int length = strReplace.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            char cCharAt = strReplace.charAt(!z ? i : length);
            boolean z2 = WRAP.contains(Character.valueOf(cCharAt)) || CharsKt.isWhitespace(cCharAt);
            if (z) {
                if (!z2) {
                    break;
                }
                length--;
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        String string = strReplace.subSequence(i, length + 1).toString();
        int length2 = string.length() - 1;
        if (length2 < 0) {
            break;
        }
        while (true) {
            int i2 = length2 - 1;
            if (!TAIL.contains(Character.valueOf(string.charAt(length2)))) {
                strSubSequence = string.subSequence(0, length2 + 1);
                break;
            }
            if (i2 < 0) {
                break;
            }
            length2 = i2;
        }
        String string2 = strSubSequence.toString();
        int length3 = string2.length() - 1;
        int i3 = 0;
        boolean z3 = false;
        while (i3 <= length3) {
            char cCharAt2 = string2.charAt(!z3 ? i3 : length3);
            boolean z4 = WRAP.contains(Character.valueOf(cCharAt2)) || CharsKt.isWhitespace(cCharAt2);
            if (z3) {
                if (!z4) {
                    break;
                }
                length3--;
            } else if (z4) {
                i3++;
            } else {
                z3 = true;
            }
        }
        String strTake = StringsKt.take(string2.subSequence(i3, length3 + 1).toString(), 50);
        if (StringsKt.isBlank(strTake)) {
            return null;
        }
        return strTake;
    }
}

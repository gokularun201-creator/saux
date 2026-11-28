package com.wangzan101.mika.chat;

import androidx.core.view.MotionEventCompat;
import com.wangzan101.mika.capsule.CapsuleController;
import com.wangzan101.mika.plugin.PluginErrors;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: ProjectDeleter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B¤\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007\u0012!\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\u000b\u0012'\u0010\u0010\u001a#\u0012\u0013\u0012\u00110\t¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u000b\u00121\u0010\u0011\u001a-\b\u0001\u0012\u0013\u0012\u00110\t¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0018\u0012\u0014\b\u0002\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000f0\u000b\u0012N\b\u0002\u0010\u001a\u001aH\b\u0001\u0012\u0013\u0012\u00110\t¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0013\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\t0\b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u000e\u0010!\u001a\u00020\"2\u0006\u0010\u0013\u001a\u00020\tJ\u0016\u0010#\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010$J\u0014\u0010%\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0013\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R)\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R/\u0010\u0010\u001a#\u0012\u0013\u0012\u00110\t¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R;\u0010\u0011\u001a-\b\u0001\u0012\u0013\u0012\u00110\t¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0012X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001fR\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000RV\u0010\u001a\u001aH\b\u0001\u0012\u0013\u0012\u00110\t¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0013\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\t0\b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010 ¨\u0006&"}, d2 = {"Lcom/wangzan101/mika/chat/ProjectDeleter;", "", "projects", "Lcom/wangzan101/mika/chat/ProjectStore;", "conversations", "Lcom/wangzan101/mika/chat/ConversationStore;", "active", "Lkotlinx/coroutines/flow/StateFlow;", "", "", "cancelTasks", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", TerminalActivity.EXTRA_CONVERSATION, "", "schedulesOf", "deleteProjectWorkspace", "Lkotlin/Function2;", "projectId", "Lkotlin/coroutines/Continuation;", "stopWaitMs", "", PluginErrors.IO, "Lkotlin/coroutines/CoroutineContext;", "forgetRemoteTasks", "onDeleted", "Lkotlin/Function3;", "conversationIds", "<init>", "(Lcom/wangzan101/mika/chat/ProjectStore;Lcom/wangzan101/mika/chat/ConversationStore;Lkotlinx/coroutines/flow/StateFlow;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;JLkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;)V", "Lkotlin/jvm/functions/Function2;", "Lkotlin/jvm/functions/Function3;", "impact", "Lcom/wangzan101/mika/chat/ProjectDeleteImpact;", "delete", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "memberConversationIds", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ProjectDeleter {
    public static final int $stable = 8;
    private final StateFlow<List<String>> active;
    private final Function1<String, Unit> cancelTasks;
    private final ConversationStore conversations;
    private final Function2<String, Continuation<? super Unit>, Object> deleteProjectWorkspace;
    private final Function1<String, Unit> forgetRemoteTasks;
    private final CoroutineContext io;
    private final Function3<String, List<String>, Continuation<? super Unit>, Object> onDeleted;
    private final ProjectStore projects;
    private final Function1<String, List<String>> schedulesOf;
    private final long stopWaitMs;

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ProjectDeleter$delete$1, reason: invalid class name */
    /* JADX INFO: compiled from: ProjectDeleter.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ProjectDeleter", f = "ProjectDeleter.kt", i = {0, 1, 1, 2, 3, 3}, l = {39, 44, MotionEventCompat.AXIS_GENERIC_15, CapsuleController.PILL_DP, 57}, m = "delete", n = {"projectId", "projectId", "memberIds", "projectId", "projectId", "deletedIds"}, s = {"L$0", "L$0", "L$1", "L$0", "L$0", "L$1"})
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
            return ProjectDeleter.this.delete(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ProjectDeleter(ProjectStore projects, ConversationStore conversations, StateFlow<? extends List<String>> active, Function1<? super String, Unit> cancelTasks, Function1<? super String, ? extends List<String>> schedulesOf, Function2<? super String, ? super Continuation<? super Unit>, ? extends Object> deleteProjectWorkspace, long j, CoroutineContext io2, Function1<? super String, Unit> forgetRemoteTasks, Function3<? super String, ? super List<String>, ? super Continuation<? super Unit>, ? extends Object> onDeleted) {
        Intrinsics.checkNotNullParameter(projects, "projects");
        Intrinsics.checkNotNullParameter(conversations, "conversations");
        Intrinsics.checkNotNullParameter(active, "active");
        Intrinsics.checkNotNullParameter(cancelTasks, "cancelTasks");
        Intrinsics.checkNotNullParameter(schedulesOf, "schedulesOf");
        Intrinsics.checkNotNullParameter(deleteProjectWorkspace, "deleteProjectWorkspace");
        Intrinsics.checkNotNullParameter(io2, "io");
        Intrinsics.checkNotNullParameter(forgetRemoteTasks, "forgetRemoteTasks");
        Intrinsics.checkNotNullParameter(onDeleted, "onDeleted");
        this.projects = projects;
        this.conversations = conversations;
        this.active = active;
        this.cancelTasks = cancelTasks;
        this.schedulesOf = schedulesOf;
        this.deleteProjectWorkspace = deleteProjectWorkspace;
        this.stopWaitMs = j;
        this.io = io2;
        this.forgetRemoteTasks = forgetRemoteTasks;
        this.onDeleted = onDeleted;
    }

    public /* synthetic */ ProjectDeleter(ProjectStore projectStore, ConversationStore conversationStore, StateFlow stateFlow, Function1 function1, Function1 function2, Function2 function3, long j, CoroutineContext coroutineContext, Function1 function4, Function3 function5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(projectStore, conversationStore, stateFlow, function1, function2, function3, (i & 64) != 0 ? 15000L : j, (i & 128) != 0 ? Dispatchers.getIO() : coroutineContext, (i & 256) != 0 ? new Function1() { // from class: com.wangzan101.mika.chat.ProjectDeleter$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProjectDeleter._init_$lambda$0((String) obj);
            }
        } : function4, (i & 512) != 0 ? new AnonymousClass2(null) : function5);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ProjectDeleter$2, reason: invalid class name */
    /* JADX INFO: compiled from: ProjectDeleter.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010 \u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00030\u0004H\n"}, d2 = {"<anonymous>", "", "<unused var>", "", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ProjectDeleter$2", f = "ProjectDeleter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function3<String, List<? extends String>, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(String str, List<? extends String> list, Continuation<? super Unit> continuation) {
            return invoke2(str, (List<String>) list, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(String str, List<String> list, Continuation<? super Unit> continuation) {
            return new AnonymousClass2(continuation).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final ProjectDeleteImpact impact(String projectId) {
        int i;
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(projectId, "projectId");
        List<String> listMemberConversationIds = memberConversationIds(projectId);
        List<String> list = listMemberConversationIds;
        Set set = CollectionsKt.toSet(list);
        List<String> value = this.active.getValue();
        if ((value instanceof Collection) && value.isEmpty()) {
            i = 0;
        } else {
            Iterator<T> it = value.iterator();
            i = 0;
            while (it.hasNext()) {
                if (set.contains((String) it.next()) && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        int iIntValue = 0;
        for (String str : list) {
            try {
                Result.Companion companion = Result.INSTANCE;
                ProjectDeleter projectDeleter = this;
                objM9749constructorimpl = Result.m9749constructorimpl(Integer.valueOf(this.schedulesOf.invoke(str).size()));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = 0;
            }
            iIntValue += ((Number) objM9749constructorimpl).intValue();
        }
        return new ProjectDeleteImpact(listMemberConversationIds.size(), i, iIntValue);
    }

    /* JADX WARN: Code duplicated, block: B:52:0x010c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:56:0x011e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:59:0x012d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v20 */
    /* JADX WARN: Type inference failed for: r13v21 */
    /* JADX WARN: Type inference failed for: r13v22 */
    /* JADX WARN: Type inference failed for: r13v23 */
    /* JADX WARN: Type inference failed for: r13v24 */
    /* JADX WARN: Type inference failed for: r13v25 */
    /* JADX WARN: Type inference failed for: r13v26 */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v5, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final Object delete(String str, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        Function3 function3;
        ?? r13;
        List list;
        ?? r2;
        List list2;
        ?? r14;
        ?? r15;
        Object objInvoke;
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
        Object objWithContext = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r3 = anonymousClass1.label;
        try {
            try {
                if (r3 == 0) {
                    ResultKt.throwOnFailure(objWithContext);
                    CoroutineContext coroutineContext = this.io;
                    ProjectDeleter$delete$memberIds$1 projectDeleter$delete$memberIds$1 = new ProjectDeleter$delete$memberIds$1(this, str, null);
                    anonymousClass1.L$0 = str;
                    anonymousClass1.label = 1;
                    objWithContext = BuildersKt.withContext(coroutineContext, projectDeleter$delete$memberIds$1, anonymousClass1);
                    r13 = str;
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (r3 == 1) {
                        String str2 = (String) anonymousClass1.L$0;
                        ResultKt.throwOnFailure(objWithContext);
                        r13 = str2;
                    } else if (r3 == 2) {
                        list2 = (List) anonymousClass1.L$1;
                        String str3 = (String) anonymousClass1.L$0;
                        ResultKt.throwOnFailure(objWithContext);
                        r2 = str3;
                        list = list2;
                        r14 = r2;
                        CoroutineContext coroutineContext2 = this.io;
                        ProjectDeleter$delete$deletedIds$1 projectDeleter$delete$deletedIds$1 = new ProjectDeleter$delete$deletedIds$1(list, this, r14, null);
                        anonymousClass1.L$0 = r14;
                        anonymousClass1.L$1 = null;
                        anonymousClass1.label = 3;
                        objWithContext = BuildersKt.withContext(coroutineContext2, projectDeleter$delete$deletedIds$1, anonymousClass1);
                        r15 = r14;
                        if (objWithContext == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        ?? r4 = r15;
                        List list3 = (List) objWithContext;
                        Function2 function2 = this.deleteProjectWorkspace;
                        anonymousClass1.L$0 = r4;
                        anonymousClass1.L$1 = list3;
                        anonymousClass1.label = 4;
                        objInvoke = function2.invoke(r4, anonymousClass1);
                        r3 = r4;
                        str = list3;
                        if (objInvoke == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        function3 = this.onDeleted;
                        anonymousClass1.L$0 = null;
                        anonymousClass1.L$1 = null;
                        anonymousClass1.label = 5;
                        if (function3.invoke(r3, str, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else if (r3 == 3) {
                        String str4 = (String) anonymousClass1.L$0;
                        ResultKt.throwOnFailure(objWithContext);
                        r15 = str4;
                        ?? r5 = r15;
                        List list4 = (List) objWithContext;
                        Function2 function4 = this.deleteProjectWorkspace;
                        anonymousClass1.L$0 = r5;
                        anonymousClass1.L$1 = list4;
                        anonymousClass1.label = 4;
                        objInvoke = function4.invoke(r5, anonymousClass1);
                        r3 = r5;
                        str = list4;
                        if (objInvoke == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        function3 = this.onDeleted;
                        anonymousClass1.L$0 = null;
                        anonymousClass1.L$1 = null;
                        anonymousClass1.label = 5;
                        if (function3.invoke(r3, str, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else if (r3 == 4) {
                        List list5 = (List) anonymousClass1.L$1;
                        String str5 = (String) anonymousClass1.L$0;
                        ResultKt.throwOnFailure(objWithContext);
                        r3 = str5;
                        str = list5;
                        function3 = this.onDeleted;
                        anonymousClass1.L$0 = null;
                        anonymousClass1.L$1 = null;
                        anonymousClass1.label = 5;
                        if (function3.invoke(r3, str, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (r3 != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(objWithContext);
                    }
                    return Unit.INSTANCE;
                }
                list = (List) objWithContext;
                Set set = CollectionsKt.toSet(list);
                List<String> value = this.active.getValue();
                ArrayList arrayList = new ArrayList();
                for (Object obj : value) {
                    if (set.contains((String) obj)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = arrayList;
                r14 = r13;
                if (!arrayList2.isEmpty()) {
                    Function1 function1 = this.cancelTasks;
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        function1.invoke(it.next());
                    }
                    long j = this.stopWaitMs;
                    C11852 c11852 = new C11852(set, null);
                    anonymousClass1.L$0 = r13;
                    anonymousClass1.L$1 = list;
                    anonymousClass1.label = 2;
                    if (TimeoutKt.withTimeoutOrNull(j, c11852, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    r2 = r13;
                    list2 = list;
                    list = list2;
                    r14 = r2;
                }
                CoroutineContext coroutineContext3 = this.io;
                ProjectDeleter$delete$deletedIds$1 projectDeleter$delete$deletedIds$2 = new ProjectDeleter$delete$deletedIds$1(list, this, r14, null);
                anonymousClass1.L$0 = r14;
                anonymousClass1.L$1 = null;
                anonymousClass1.label = 3;
                objWithContext = BuildersKt.withContext(coroutineContext3, projectDeleter$delete$deletedIds$2, anonymousClass1);
                r15 = r14;
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                ?? r6 = r15;
                List list6 = (List) objWithContext;
                Function2 function5 = this.deleteProjectWorkspace;
                anonymousClass1.L$0 = r6;
                anonymousClass1.L$1 = list6;
                anonymousClass1.label = 4;
                objInvoke = function5.invoke(r6, anonymousClass1);
                r3 = r6;
                str = list6;
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } catch (CancellationException e) {
                throw e;
            } catch (Exception unused) {
            }
            function3 = this.onDeleted;
            anonymousClass1.L$0 = null;
            anonymousClass1.L$1 = null;
            anonymousClass1.label = 5;
            if (function3.invoke(r3, str, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception unused2) {
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ProjectDeleter$delete$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProjectDeleter.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ProjectDeleter$delete$2", f = "ProjectDeleter.kt", i = {}, l = {44}, m = "invokeSuspend", n = {}, s = {})
    static final class C11852 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends String>>, Object> {
        final /* synthetic */ Set<String> $memberSet;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11852(Set<String> set, Continuation<? super C11852> continuation) {
            super(2, continuation);
            this.$memberSet = set;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProjectDeleter.this.new C11852(this.$memberSet, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends String>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<String>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<String>> continuation) {
            return ((C11852) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.chat.ProjectDeleter$delete$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: ProjectDeleter.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "current", "", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.chat.ProjectDeleter$delete$2$1", f = "ProjectDeleter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<List<? extends String>, Continuation<? super Boolean>, Object> {
            final /* synthetic */ Set<String> $memberSet;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(Set<String> set, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$memberSet = set;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$memberSet, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(List<? extends String> list, Continuation<? super Boolean> continuation) {
                return invoke2((List<String>) list, continuation);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(List<String> list, Continuation<? super Boolean> continuation) {
                return ((AnonymousClass1) create(list, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                List list = (List) this.L$0;
                Set<String> set = this.$memberSet;
                boolean z = true;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (set.contains((String) it.next())) {
                            z = false;
                            break;
                        }
                    }
                }
                return Boxing.boxBoolean(z);
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = FlowKt.first(ProjectDeleter.this.active, new AnonymousClass1(this.$memberSet, null), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }
    }

    public final List<String> memberConversationIds(String projectId) {
        Intrinsics.checkNotNullParameter(projectId, "projectId");
        List<ConversationSummary> list = this.conversations.list(true);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (Intrinsics.areEqual(((ConversationSummary) obj).getProjectId(), projectId)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((ConversationSummary) it.next()).getId());
        }
        ArrayList arrayList4 = arrayList3;
        List<String> value = this.active.getValue();
        ArrayList arrayList5 = new ArrayList();
        for (Object obj2 : value) {
            if (Intrinsics.areEqual(this.conversations.projectId((String) obj2), projectId)) {
                arrayList5.add(obj2);
            }
        }
        return CollectionsKt.distinct(CollectionsKt.plus((Collection) arrayList4, (Iterable) arrayList5));
    }
}

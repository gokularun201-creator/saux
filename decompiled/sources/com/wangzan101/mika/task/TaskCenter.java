package com.wangzan101.mika.task;

import com.wangzan101.mika.core.run.ChannelPeer;
import com.wangzan101.mika.core.run.MemoryRunStore;
import com.wangzan101.mika.core.run.RunId;
import com.wangzan101.mika.core.run.RunPhase;
import com.wangzan101.mika.core.run.RunStore;
import com.wangzan101.mika.core.run.StoredRun;
import com.wangzan101.mika.core.screen.uistate.AppWait;
import com.wangzan101.mika.takeover.TakeoverQueue;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TaskRegistry.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0002B¿\u0001\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007\u00126\u0010\u0012\u001a2\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00028\u00000\u0013¢\u0006\u0004\b\u0018\u0010\u0019JJ\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00000,2\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\b2\b\b\u0002\u0010-\u001a\u00020.2\n\b\u0002\u0010/\u001a\u0004\u0018\u0001002\n\b\u0002\u00101\u001a\u0004\u0018\u00010\b2\n\b\u0002\u00102\u001a\u0004\u0018\u000103J\f\u00104\u001a\b\u0012\u0004\u0012\u00028\u000005J\f\u0010 \u001a\b\u0012\u0004\u0012\u00028\u000005J\f\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u000005J\u0013\u00106\u001a\u00020.2\u0006\u00107\u001a\u00028\u0000¢\u0006\u0002\u00108J\u0015\u00109\u001a\u0004\u0018\u00018\u00002\u0006\u0010:\u001a\u00020\b¢\u0006\u0002\u0010;J\u0015\u0010<\u001a\u0004\u0018\u00018\u00002\u0006\u0010=\u001a\u00020\b¢\u0006\u0002\u0010;J$\u0010>\u001a\u00020.2\u0006\u0010?\u001a\u00020\b2\u0006\u0010@\u001a\u00020\b2\f\u0010A\u001a\b\u0012\u0004\u0012\u00020.0\u0004J$\u0010B\u001a\u00020.2\u0006\u0010?\u001a\u00020\b2\u0006\u0010@\u001a\u00020\b2\f\u0010A\u001a\b\u0012\u0004\u0012\u00020.0\u0004JD\u0010C\u001a\u00020D2\u0006\u0010?\u001a\u00020\b2\u0006\u0010@\u001a\u00020\b2\u0006\u0010E\u001a\u00020F2\u001c\u0010G\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020.0H\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0007H\u0086@¢\u0006\u0002\u0010IJ\u0013\u0010J\u001a\u00020.2\u0006\u00107\u001a\u00028\u0000¢\u0006\u0002\u00108J\u0019\u0010K\u001a\b\u0012\u0004\u0012\u00028\u0000052\u0006\u00107\u001a\u00028\u0000¢\u0006\u0002\u0010LJ\u0013\u0010M\u001a\u00020N2\u0006\u00107\u001a\u00028\u0000¢\u0006\u0002\u0010OJ\u001b\u0010P\u001a\u00020N2\u0006\u00107\u001a\u00028\u00002\u0006\u0010Q\u001a\u00020\b¢\u0006\u0002\u0010RJ5\u0010S\u001a\u00020N2\u0006\u00107\u001a\u00028\u00002\b\u0010T\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010U\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010V\u001a\u0004\u0018\u00010.¢\u0006\u0002\u0010WJ\u0013\u0010X\u001a\u00020N2\u0006\u00107\u001a\u00028\u0000¢\u0006\u0002\u0010OJ(\u0010Y\u001a\u00020.2\u0006\u0010Z\u001a\u00020\b2\u0006\u0010[\u001a\u00020\b2\u0006\u0010:\u001a\u00020\b2\b\b\u0002\u0010\\\u001a\u00020]J\u000e\u0010^\u001a\u00020.2\u0006\u0010_\u001a\u000203J\u0018\u0010`\u001a\b\u0012\u0004\u0012\u000203052\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\bJ\u000e\u0010a\u001a\u00020.2\u0006\u0010:\u001a\u00020\bJ\u000e\u0010b\u001a\u00020N2\u0006\u0010\u0016\u001a\u00020\bJ\u000e\u0010c\u001a\u00020.2\u0006\u0010\u0016\u001a\u00020\bR\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R>\u0010\u0012\u001a2\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00028\u00000\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000!X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000!X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010#\u001a\u00020$8F¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0011\u0010'\u001a\u00020(8F¢\u0006\u0006\u001a\u0004\b)\u0010*¨\u0006d"}, d2 = {"Lcom/wangzan101/mika/task/TaskCenter;", "R", "", "limit", "Lkotlin/Function0;", "Lcom/wangzan101/mika/task/ParallelLimit;", "conversationOf", "Lkotlin/Function1;", "", "keyOf", "store", "Lcom/wangzan101/mika/core/run/RunStore;", "resources", "Lcom/wangzan101/mika/task/ResourceScheduler;", "followUps", "Lcom/wangzan101/mika/task/FollowUpQueue;", "workspaceOf", "resolveWorkspace", "create", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", TerminalActivity.EXTRA_CONVERSATION, TaskService.EXTRA_GOAL, "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lcom/wangzan101/mika/core/run/RunStore;Lcom/wangzan101/mika/task/ResourceScheduler;Lcom/wangzan101/mika/task/FollowUpQueue;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "getStore", "()Lcom/wangzan101/mika/core/run/RunStore;", "getResources", "()Lcom/wangzan101/mika/task/ResourceScheduler;", "getFollowUps", "()Lcom/wangzan101/mika/task/FollowUpQueue;", "running", "", "queued", "clipLock", "Ljava/util/concurrent/locks/ReentrantLock;", "getClipLock", "()Ljava/util/concurrent/locks/ReentrantLock;", "takeoverQueue", "Lcom/wangzan101/mika/takeover/TakeoverQueue;", "getTakeoverQueue", "()Lcom/wangzan101/mika/takeover/TakeoverQueue;", "tryStart", "Lcom/wangzan101/mika/task/StartResult;", "queueInConversation", "", "channelPeer", "Lcom/wangzan101/mika/core/run/ChannelPeer;", "channelMessageId", "followUp", "Lcom/wangzan101/mika/task/QueuedFollowUp;", "runs", "", "isQueued", "run", "(Ljava/lang/Object;)Z", "byConversation", "id", "(Ljava/lang/String;)Ljava/lang/Object;", "byKey", "key", "reserve", "pkg", "owner", "stillUsed", "appFree", "awaitApp", "Lcom/wangzan101/mika/core/screen/uistate/AppWait;", "timeoutMs", "", "free", "Lkotlin/coroutines/Continuation;", "(Ljava/lang/String;Ljava/lang/String;JLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancelIfQueued", "onEnded", "(Ljava/lang/Object;)Ljava/util/List;", "markRunning", "", "(Ljava/lang/Object;)V", "markRecord", "recordId", "(Ljava/lang/Object;Ljava/lang/String;)V", "markResult", TaskService.KEY_REPLY, "deliveryId", "successful", "(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "markDelivered", "deferOrStart", "threadId", "text", TaskService.EXTRA_SOURCE, "Lcom/wangzan101/mika/task/QueuedSource;", "persistFollowUp", "item", "takeReady", "cancelFollowUp", "dropFollowUps", "hasFollowUps", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TaskCenter<R> {
    public static final int $stable = 8;
    private final Function1<R, String> conversationOf;
    private final Function2<String, String, R> create;
    private final FollowUpQueue followUps;
    private final Function1<R, String> keyOf;
    private final Function0<ParallelLimit> limit;
    private final List<R> queued;
    private final Function1<String, String> resolveWorkspace;
    private final ResourceScheduler resources;
    private final List<R> running;
    private final RunStore store;
    private final Function1<R, String> workspaceOf;

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _init_$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean cancelIfQueued$lambda$14(Object obj, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it == obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onEnded$lambda$15(Object obj, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it == obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onEnded$lambda$16(Object obj, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it == obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TaskCenter(Function0<ParallelLimit> limit, Function1<? super R, String> conversationOf, Function1<? super R, String> keyOf, RunStore store, ResourceScheduler resources, FollowUpQueue followUps, Function1<? super R, String> workspaceOf, Function1<? super String, String> resolveWorkspace, Function2<? super String, ? super String, ? extends R> create) {
        Intrinsics.checkNotNullParameter(limit, "limit");
        Intrinsics.checkNotNullParameter(conversationOf, "conversationOf");
        Intrinsics.checkNotNullParameter(keyOf, "keyOf");
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(resources, "resources");
        Intrinsics.checkNotNullParameter(followUps, "followUps");
        Intrinsics.checkNotNullParameter(workspaceOf, "workspaceOf");
        Intrinsics.checkNotNullParameter(resolveWorkspace, "resolveWorkspace");
        Intrinsics.checkNotNullParameter(create, "create");
        this.limit = limit;
        this.conversationOf = conversationOf;
        this.keyOf = keyOf;
        this.store = store;
        this.resources = resources;
        this.followUps = followUps;
        this.workspaceOf = workspaceOf;
        this.resolveWorkspace = resolveWorkspace;
        this.create = create;
        this.running = new ArrayList();
        this.queued = new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ TaskCenter(Function0 function0, Function1 function1, Function1 function2, RunStore runStore, ResourceScheduler resourceScheduler, FollowUpQueue followUpQueue, Function1 function3, Function1 function4, Function2 function5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        FollowUpQueue followUpQueue2;
        RunStore memoryRunStore = (i & 8) != 0 ? new MemoryRunStore() : runStore;
        ResourceScheduler resourceScheduler2 = (i & 16) != 0 ? new ResourceScheduler(null, null, null, 7, null) : resourceScheduler;
        if ((i & 32) != 0) {
            followUpQueue2 = new FollowUpQueue(null, 1, 0 == true ? 1 : 0);
        } else {
            followUpQueue2 = followUpQueue;
        }
        this(function0, function1, function2, memoryRunStore, resourceScheduler2, followUpQueue2, (i & 64) != 0 ? function1 : function3, (i & 128) != 0 ? new Function1() { // from class: com.wangzan101.mika.task.TaskCenter$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TaskCenter._init_$lambda$0((String) obj);
            }
        } : function4, function5);
    }

    public final RunStore getStore() {
        return this.store;
    }

    public final ResourceScheduler getResources() {
        return this.resources;
    }

    public final FollowUpQueue getFollowUps() {
        return this.followUps;
    }

    public final ReentrantLock getClipLock() {
        return this.resources.getClipboard();
    }

    public final TakeoverQueue getTakeoverQueue() {
        return this.resources.getTakeoverQueue();
    }

    public static /* synthetic */ StartResult tryStart$default(TaskCenter taskCenter, String str, String str2, boolean z, ChannelPeer channelPeer, String str3, QueuedFollowUp queuedFollowUp, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return taskCenter.tryStart(str, str2, z, (i & 8) != 0 ? null : channelPeer, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : queuedFollowUp);
    }

    public final synchronized StartResult<R> tryStart(String conversationId, String goal, boolean queueInConversation, ChannelPeer channelPeer, String channelMessageId, QueuedFollowUp followUp) {
        boolean z;
        StartResult.Queued queued;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(goal, "goal");
        if (channelMessageId != null) {
            List<StoredRun> listAll = this.store.all();
            if (!(listAll instanceof Collection) || !listAll.isEmpty()) {
                for (StoredRun storedRun : listAll) {
                    if (Intrinsics.areEqual(storedRun.getChannelMessageId(), channelMessageId) && Intrinsics.areEqual(storedRun.getChannelPeer(), channelPeer)) {
                        return StartResult.DuplicateChannelMessage.INSTANCE;
                    }
                }
            }
        }
        if (followUp != null) {
            List<StoredRun> listAll2 = this.store.all();
            if (!(listAll2 instanceof Collection) || !listAll2.isEmpty()) {
                Iterator<T> it = listAll2.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(((StoredRun) it.next()).getFollowUpId(), followUp.getId())) {
                        this.followUps.remove(followUp.getId());
                        return StartResult.DuplicateFollowUp.INSTANCE;
                    }
                }
            }
        }
        String strInvoke = this.resolveWorkspace.invoke(conversationId);
        boolean z2 = byConversation(conversationId) != null;
        if (z2 && !queueInConversation) {
            if (followUp != null) {
                this.followUps.add(followUp);
            }
            return StartResult.AlreadyRunningInConversation.INSTANCE;
        }
        List<R> listRuns = runs();
        if (!(listRuns instanceof Collection) || !listRuns.isEmpty()) {
            Iterator<T> it2 = listRuns.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z = false;
                    break;
                }
                if (Intrinsics.areEqual(this.workspaceOf.invoke((R) it2.next()), strInvoke)) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        R rInvoke = this.create.invoke(conversationId, goal);
        StoredRun storedRun2 = new StoredRun(RunId.m7854constructorimpl(this.keyOf.invoke(rInvoke)), conversationId, goal, RunPhase.Preparing.INSTANCE, null, null, false, null, null, channelPeer, channelMessageId, null, followUp != null ? followUp.getId() : null, null, 10736, null);
        if (!z2 && !z && this.running.size() < this.limit.invoke().getMax()) {
            this.store.save(storedRun2);
            this.running.add(rInvoke);
            queued = new StartResult.Started(rInvoke);
        } else {
            this.store.save(storedRun2.m7868copyulYrBcw((14207 & 1) != 0 ? storedRun2.id : null, (14207 & 2) != 0 ? storedRun2.threadId : null, (14207 & 4) != 0 ? storedRun2.goal : null, (14207 & 8) != 0 ? storedRun2.phase : RunPhase.Queued.INSTANCE, (14207 & 16) != 0 ? storedRun2.reply : null, (14207 & 32) != 0 ? storedRun2.deliveryId : null, (14207 & 64) != 0 ? storedRun2.roundInProgress : false, (14207 & 128) != 0 ? storedRun2.triggerWindowKey : null, (14207 & 256) != 0 ? storedRun2.runSucceeded : null, (14207 & 512) != 0 ? storedRun2.channelPeer : null, (14207 & 1024) != 0 ? storedRun2.channelMessageId : null, (14207 & 2048) != 0 ? storedRun2.userText : null, (14207 & 4096) != 0 ? storedRun2.followUpId : null, (14207 & 8192) != 0 ? storedRun2.recordId : null));
            this.queued.add(rInvoke);
            queued = new StartResult.Queued(rInvoke, this.queued.size());
        }
        return queued;
    }

    public final synchronized List<R> runs() {
        return CollectionsKt.plus((Collection) this.running, (Iterable) this.queued);
    }

    public final synchronized List<R> running() {
        return CollectionsKt.toList(this.running);
    }

    public final synchronized List<R> queued() {
        return CollectionsKt.toList(this.queued);
    }

    public final synchronized boolean isQueued(R run) {
        boolean z;
        Intrinsics.checkNotNullParameter(run, "run");
        List<R> list = this.queued;
        z = false;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (it.next() == run) {
                    z = true;
                    break;
                }
            }
        }
        return z;
    }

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
    public final synchronized R byConversation(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        for (R r : runs()) {
            if (Intrinsics.areEqual(this.conversationOf.invoke(r), id)) {
            }
        }
        r = null;
        return r;
    }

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
    public final synchronized R byKey(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        for (R r : runs()) {
            if (Intrinsics.areEqual(this.keyOf.invoke(r), key)) {
            }
        }
        r = null;
        return r;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean reserve$lambda$8(TaskCenter taskCenter, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return taskCenter.byKey(it) != null;
    }

    public final synchronized boolean reserve(String pkg, String owner, Function0<Boolean> stillUsed) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(stillUsed, "stillUsed");
        return this.resources.reserveApp(pkg, owner, new Function1() { // from class: com.wangzan101.mika.task.TaskCenter$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(TaskCenter.reserve$lambda$8(this.f$0, (String) obj));
            }
        }, stillUsed);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean appFree$lambda$9(TaskCenter taskCenter, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return taskCenter.byKey(it) != null;
    }

    public final synchronized boolean appFree(String pkg, String owner, Function0<Boolean> stillUsed) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(stillUsed, "stillUsed");
        return this.resources.appFree(pkg, owner, new Function1() { // from class: com.wangzan101.mika.task.TaskCenter$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(TaskCenter.appFree$lambda$9(this.f$0, (String) obj));
            }
        }, stillUsed);
    }

    public final Object awaitApp(String str, String str2, long j, Function1<? super Continuation<? super Boolean>, ? extends Object> function1, Continuation<? super AppWait> continuation) {
        final Set set;
        synchronized (this) {
            List<R> listRuns = runs();
            Function1<R, String> function2 = this.keyOf;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listRuns, 10));
            Iterator<T> it = listRuns.iterator();
            while (it.hasNext()) {
                arrayList.add(function2.invoke((R) it.next()));
            }
            set = CollectionsKt.toSet(arrayList);
        }
        return this.resources.awaitApp(str, str2, j, new Function1() { // from class: com.wangzan101.mika.task.TaskCenter$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(TaskCenter.awaitApp$lambda$11(set, (String) obj));
            }
        }, function1, (32 & 32) != 0 ? 1000L : 0L, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean awaitApp$lambda$11(Set set, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return set.contains(it);
    }

    public final synchronized boolean cancelIfQueued(final R run) {
        String followUpId;
        Intrinsics.checkNotNullParameter(run, "run");
        List<R> list = this.queued;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (it.next() == run) {
                    StoredRun storedRunMo7850getYFe6Kiw = this.store.mo7850getYFe6Kiw(RunId.m7854constructorimpl(this.keyOf.invoke(run)));
                    if (storedRunMo7850getYFe6Kiw != null) {
                        this.store.save(storedRunMo7850getYFe6Kiw.m7868copyulYrBcw((14207 & 1) != 0 ? storedRunMo7850getYFe6Kiw.id : null, (14207 & 2) != 0 ? storedRunMo7850getYFe6Kiw.threadId : null, (14207 & 4) != 0 ? storedRunMo7850getYFe6Kiw.goal : null, (14207 & 8) != 0 ? storedRunMo7850getYFe6Kiw.phase : RunPhase.Ended.INSTANCE, (14207 & 16) != 0 ? storedRunMo7850getYFe6Kiw.reply : null, (14207 & 32) != 0 ? storedRunMo7850getYFe6Kiw.deliveryId : null, (14207 & 64) != 0 ? storedRunMo7850getYFe6Kiw.roundInProgress : false, (14207 & 128) != 0 ? storedRunMo7850getYFe6Kiw.triggerWindowKey : null, (14207 & 256) != 0 ? storedRunMo7850getYFe6Kiw.runSucceeded : null, (14207 & 512) != 0 ? storedRunMo7850getYFe6Kiw.channelPeer : null, (14207 & 1024) != 0 ? storedRunMo7850getYFe6Kiw.channelMessageId : null, (14207 & 2048) != 0 ? storedRunMo7850getYFe6Kiw.userText : null, (14207 & 4096) != 0 ? storedRunMo7850getYFe6Kiw.followUpId : null, (14207 & 8192) != 0 ? storedRunMo7850getYFe6Kiw.recordId : null));
                    }
                    if (storedRunMo7850getYFe6Kiw != null && (followUpId = storedRunMo7850getYFe6Kiw.getFollowUpId()) != null) {
                        this.followUps.remove(followUpId);
                    }
                    return CollectionsKt.removeAll((List) this.queued, new Function1() { // from class: com.wangzan101.mika.task.TaskCenter$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Boolean.valueOf(TaskCenter.cancelIfQueued$lambda$14(run, obj));
                        }
                    });
                }
            }
        }
        return false;
    }

    public final synchronized List<R> onEnded(final R run) {
        Object next;
        Object next2;
        Intrinsics.checkNotNullParameter(run, "run");
        if (CollectionsKt.removeAll((List) this.queued, new Function1() { // from class: com.wangzan101.mika.task.TaskCenter$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(TaskCenter.onEnded$lambda$15(run, obj));
            }
        })) {
            return CollectionsKt.emptyList();
        }
        CollectionsKt.removeAll((List) this.running, new Function1() { // from class: com.wangzan101.mika.task.TaskCenter$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(TaskCenter.onEnded$lambda$16(run, obj));
            }
        });
        this.resources.releaseOwner(this.keyOf.invoke(run));
        ArrayList arrayList = new ArrayList();
        while (!this.queued.isEmpty() && this.running.size() < this.limit.invoke().getMax()) {
            Iterator<R> it = this.queued.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                }
                R next3 = it.next();
                String strInvoke = this.conversationOf.invoke(next3);
                String strInvoke2 = this.workspaceOf.invoke(next3);
                List<R> list = this.running;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator<T> it2 = list.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            Object next4 = it2.next();
                            if (!Intrinsics.areEqual(this.conversationOf.invoke((R) next4), strInvoke) && !Intrinsics.areEqual(this.workspaceOf.invoke((R) next4), strInvoke2)) {
                            }
                        }
                        i++;
                    }
                }
                List<R> list2 = this.queued;
                ArrayList arrayList2 = new ArrayList();
                Iterator<T> it3 = list2.iterator();
                while (it3.hasNext() && (next2 = it3.next()) != next3) {
                    arrayList2.add(next2);
                }
                ArrayList arrayList3 = arrayList2;
                if ((arrayList3 instanceof Collection) && arrayList3.isEmpty()) {
                    break;
                }
                Iterator it4 = arrayList3.iterator();
                do {
                    if (!it4.hasNext()) {
                        break;
                    }
                    next = it4.next();
                    if (Intrinsics.areEqual(this.conversationOf.invoke((R) next), strInvoke)) {
                        break;
                    }
                } while (!Intrinsics.areEqual(this.workspaceOf.invoke((R) next), strInvoke2));
                i++;
            }
            if (i < 0) {
                break;
            }
            R rRemove = this.queued.remove(i);
            this.running.add(rRemove);
            StoredRun storedRunMo7850getYFe6Kiw = this.store.mo7850getYFe6Kiw(RunId.m7854constructorimpl(this.keyOf.invoke(rRemove)));
            if (storedRunMo7850getYFe6Kiw != null) {
                this.store.save(storedRunMo7850getYFe6Kiw.m7868copyulYrBcw((14207 & 1) != 0 ? storedRunMo7850getYFe6Kiw.id : null, (14207 & 2) != 0 ? storedRunMo7850getYFe6Kiw.threadId : null, (14207 & 4) != 0 ? storedRunMo7850getYFe6Kiw.goal : null, (14207 & 8) != 0 ? storedRunMo7850getYFe6Kiw.phase : RunPhase.Preparing.INSTANCE, (14207 & 16) != 0 ? storedRunMo7850getYFe6Kiw.reply : null, (14207 & 32) != 0 ? storedRunMo7850getYFe6Kiw.deliveryId : null, (14207 & 64) != 0 ? storedRunMo7850getYFe6Kiw.roundInProgress : false, (14207 & 128) != 0 ? storedRunMo7850getYFe6Kiw.triggerWindowKey : null, (14207 & 256) != 0 ? storedRunMo7850getYFe6Kiw.runSucceeded : null, (14207 & 512) != 0 ? storedRunMo7850getYFe6Kiw.channelPeer : null, (14207 & 1024) != 0 ? storedRunMo7850getYFe6Kiw.channelMessageId : null, (14207 & 2048) != 0 ? storedRunMo7850getYFe6Kiw.userText : null, (14207 & 4096) != 0 ? storedRunMo7850getYFe6Kiw.followUpId : null, (14207 & 8192) != 0 ? storedRunMo7850getYFe6Kiw.recordId : null));
            }
            arrayList.add(rRemove);
        }
        return arrayList;
    }

    public final synchronized void markRunning(R run) {
        String followUpId;
        Intrinsics.checkNotNullParameter(run, "run");
        StoredRun storedRunMo7850getYFe6Kiw = this.store.mo7850getYFe6Kiw(RunId.m7854constructorimpl(this.keyOf.invoke(run)));
        if (storedRunMo7850getYFe6Kiw != null) {
            this.store.save(storedRunMo7850getYFe6Kiw.m7868copyulYrBcw((14207 & 1) != 0 ? storedRunMo7850getYFe6Kiw.id : null, (14207 & 2) != 0 ? storedRunMo7850getYFe6Kiw.threadId : null, (14207 & 4) != 0 ? storedRunMo7850getYFe6Kiw.goal : null, (14207 & 8) != 0 ? storedRunMo7850getYFe6Kiw.phase : RunPhase.Running.INSTANCE, (14207 & 16) != 0 ? storedRunMo7850getYFe6Kiw.reply : null, (14207 & 32) != 0 ? storedRunMo7850getYFe6Kiw.deliveryId : null, (14207 & 64) != 0 ? storedRunMo7850getYFe6Kiw.roundInProgress : true, (14207 & 128) != 0 ? storedRunMo7850getYFe6Kiw.triggerWindowKey : null, (14207 & 256) != 0 ? storedRunMo7850getYFe6Kiw.runSucceeded : null, (14207 & 512) != 0 ? storedRunMo7850getYFe6Kiw.channelPeer : null, (14207 & 1024) != 0 ? storedRunMo7850getYFe6Kiw.channelMessageId : null, (14207 & 2048) != 0 ? storedRunMo7850getYFe6Kiw.userText : null, (14207 & 4096) != 0 ? storedRunMo7850getYFe6Kiw.followUpId : null, (14207 & 8192) != 0 ? storedRunMo7850getYFe6Kiw.recordId : null));
        }
        if (storedRunMo7850getYFe6Kiw != null && (followUpId = storedRunMo7850getYFe6Kiw.getFollowUpId()) != null) {
            this.followUps.remove(followUpId);
        }
    }

    public final synchronized void markRecord(R run, String recordId) {
        Intrinsics.checkNotNullParameter(run, "run");
        Intrinsics.checkNotNullParameter(recordId, "recordId");
        StoredRun storedRunMo7850getYFe6Kiw = this.store.mo7850getYFe6Kiw(RunId.m7854constructorimpl(this.keyOf.invoke(run)));
        if (storedRunMo7850getYFe6Kiw != null) {
            this.store.save(storedRunMo7850getYFe6Kiw.m7868copyulYrBcw((14207 & 1) != 0 ? storedRunMo7850getYFe6Kiw.id : null, (14207 & 2) != 0 ? storedRunMo7850getYFe6Kiw.threadId : null, (14207 & 4) != 0 ? storedRunMo7850getYFe6Kiw.goal : null, (14207 & 8) != 0 ? storedRunMo7850getYFe6Kiw.phase : null, (14207 & 16) != 0 ? storedRunMo7850getYFe6Kiw.reply : null, (14207 & 32) != 0 ? storedRunMo7850getYFe6Kiw.deliveryId : null, (14207 & 64) != 0 ? storedRunMo7850getYFe6Kiw.roundInProgress : false, (14207 & 128) != 0 ? storedRunMo7850getYFe6Kiw.triggerWindowKey : null, (14207 & 256) != 0 ? storedRunMo7850getYFe6Kiw.runSucceeded : null, (14207 & 512) != 0 ? storedRunMo7850getYFe6Kiw.channelPeer : null, (14207 & 1024) != 0 ? storedRunMo7850getYFe6Kiw.channelMessageId : null, (14207 & 2048) != 0 ? storedRunMo7850getYFe6Kiw.userText : null, (14207 & 4096) != 0 ? storedRunMo7850getYFe6Kiw.followUpId : null, (14207 & 8192) != 0 ? storedRunMo7850getYFe6Kiw.recordId : recordId));
        }
    }

    public static /* synthetic */ void markResult$default(TaskCenter taskCenter, Object obj, String str, String str2, Boolean bool, int i, Object obj2) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            bool = null;
        }
        taskCenter.markResult(obj, str, str2, bool);
    }

    public final synchronized void markResult(R run, String reply, String deliveryId, Boolean successful) {
        Intrinsics.checkNotNullParameter(run, "run");
        StoredRun storedRunMo7850getYFe6Kiw = this.store.mo7850getYFe6Kiw(RunId.m7854constructorimpl(this.keyOf.invoke(run)));
        if (storedRunMo7850getYFe6Kiw != null) {
            this.store.save(storedRunMo7850getYFe6Kiw.m7868copyulYrBcw((14207 & 1) != 0 ? storedRunMo7850getYFe6Kiw.id : null, (14207 & 2) != 0 ? storedRunMo7850getYFe6Kiw.threadId : null, (14207 & 4) != 0 ? storedRunMo7850getYFe6Kiw.goal : null, (14207 & 8) != 0 ? storedRunMo7850getYFe6Kiw.phase : RunPhase.Aftercare.INSTANCE, (14207 & 16) != 0 ? storedRunMo7850getYFe6Kiw.reply : reply, (14207 & 32) != 0 ? storedRunMo7850getYFe6Kiw.deliveryId : deliveryId, (14207 & 64) != 0 ? storedRunMo7850getYFe6Kiw.roundInProgress : false, (14207 & 128) != 0 ? storedRunMo7850getYFe6Kiw.triggerWindowKey : null, (14207 & 256) != 0 ? storedRunMo7850getYFe6Kiw.runSucceeded : successful, (14207 & 512) != 0 ? storedRunMo7850getYFe6Kiw.channelPeer : null, (14207 & 1024) != 0 ? storedRunMo7850getYFe6Kiw.channelMessageId : null, (14207 & 2048) != 0 ? storedRunMo7850getYFe6Kiw.userText : null, (14207 & 4096) != 0 ? storedRunMo7850getYFe6Kiw.followUpId : null, (14207 & 8192) != 0 ? storedRunMo7850getYFe6Kiw.recordId : null));
        }
    }

    public final synchronized void markDelivered(R run) {
        Intrinsics.checkNotNullParameter(run, "run");
        StoredRun storedRunMo7850getYFe6Kiw = this.store.mo7850getYFe6Kiw(RunId.m7854constructorimpl(this.keyOf.invoke(run)));
        if (storedRunMo7850getYFe6Kiw != null) {
            this.store.save(storedRunMo7850getYFe6Kiw.m7868copyulYrBcw((14207 & 1) != 0 ? storedRunMo7850getYFe6Kiw.id : null, (14207 & 2) != 0 ? storedRunMo7850getYFe6Kiw.threadId : null, (14207 & 4) != 0 ? storedRunMo7850getYFe6Kiw.goal : null, (14207 & 8) != 0 ? storedRunMo7850getYFe6Kiw.phase : RunPhase.Ended.INSTANCE, (14207 & 16) != 0 ? storedRunMo7850getYFe6Kiw.reply : null, (14207 & 32) != 0 ? storedRunMo7850getYFe6Kiw.deliveryId : null, (14207 & 64) != 0 ? storedRunMo7850getYFe6Kiw.roundInProgress : false, (14207 & 128) != 0 ? storedRunMo7850getYFe6Kiw.triggerWindowKey : null, (14207 & 256) != 0 ? storedRunMo7850getYFe6Kiw.runSucceeded : null, (14207 & 512) != 0 ? storedRunMo7850getYFe6Kiw.channelPeer : null, (14207 & 1024) != 0 ? storedRunMo7850getYFe6Kiw.channelMessageId : null, (14207 & 2048) != 0 ? storedRunMo7850getYFe6Kiw.userText : null, (14207 & 4096) != 0 ? storedRunMo7850getYFe6Kiw.followUpId : null, (14207 & 8192) != 0 ? storedRunMo7850getYFe6Kiw.recordId : null));
        }
    }

    public static /* synthetic */ boolean deferOrStart$default(TaskCenter taskCenter, String str, String str2, String str3, QueuedSource queuedSource, int i, Object obj) {
        if ((i & 8) != 0) {
            queuedSource = QueuedSource.Fallback;
        }
        return taskCenter.deferOrStart(str, str2, str3, queuedSource);
    }

    public final synchronized boolean deferOrStart(String threadId, String text, String id, QueuedSource source) {
        Intrinsics.checkNotNullParameter(threadId, "threadId");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(source, "source");
        if (byConversation(threadId) == null) {
            return true;
        }
        return !this.followUps.add(new QueuedFollowUp(id, threadId, text, System.currentTimeMillis(), source, false, null, null, null, 480, null));
    }

    public final synchronized boolean persistFollowUp(QueuedFollowUp item) {
        Intrinsics.checkNotNullParameter(item, "item");
        List<StoredRun> listAll = this.store.all();
        boolean z = true;
        if (!(listAll instanceof Collection) || !listAll.isEmpty()) {
            Iterator<T> it = listAll.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((StoredRun) it.next()).getFollowUpId(), item.getId())) {
                    this.followUps.remove(item.getId());
                    return true;
                }
            }
        }
        if (!this.followUps.containsId(item.getId()) && !this.followUps.add(item)) {
            z = false;
        }
        return z;
    }

    public static /* synthetic */ List takeReady$default(TaskCenter taskCenter, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return taskCenter.takeReady(str);
    }

    public final synchronized List<QueuedFollowUp> takeReady(String conversationId) {
        final Set set;
        List<StoredRun> listAll = this.store.all();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listAll.iterator();
        while (it.hasNext()) {
            String followUpId = ((StoredRun) it.next()).getFollowUpId();
            if (followUpId != null) {
                arrayList.add(followUpId);
            }
        }
        set = CollectionsKt.toSet(arrayList);
        FollowUpQueue followUpQueue = this.followUps;
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            followUpQueue.remove((String) it2.next());
        }
        return this.followUps.claimNext(new Function1() { // from class: com.wangzan101.mika.task.TaskCenter$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(TaskCenter.takeReady$lambda$29(this.f$0, (String) obj));
            }
        }, conversationId, new Function1() { // from class: com.wangzan101.mika.task.TaskCenter$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(TaskCenter.takeReady$lambda$30(set, (QueuedFollowUp) obj));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean takeReady$lambda$29(TaskCenter taskCenter, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return taskCenter.byConversation(it) == null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean takeReady$lambda$30(Set set, QueuedFollowUp it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return set.contains(it.getId());
    }

    public final synchronized boolean cancelFollowUp(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return this.followUps.cancel(id) != null;
    }

    public final synchronized void dropFollowUps(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.followUps.dropConversation(conversationId);
    }

    public final synchronized boolean hasFollowUps(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        return this.followUps.contains(conversationId);
    }
}

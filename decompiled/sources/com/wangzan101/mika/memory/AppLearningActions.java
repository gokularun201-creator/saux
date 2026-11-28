package com.wangzan101.mika.memory;

import android.content.Context;
import androidx.exifinterface.media.ExifInterface;
import com.wangzan101.mika.chat.ConversationStore;
import com.wangzan101.mika.chat.ui.LearningActions;
import com.wangzan101.mika.core.agent.Turn;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.learn.memory.MemoryStore;
import com.wangzan101.mika.core.learn.skills.PersonalSkill;
import com.wangzan101.mika.plugin.PluginErrors;
import com.wangzan101.mika.skills.PersonalSkillFiles;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: AppLearningActions.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\"\u0010\u0010\u001a\u0002H\u0011\"\u0004\b\u0000\u0010\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00110\u0013H\u0082@¢\u0006\u0002\u0010\u0014J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0096@¢\u0006\u0002\u0010\u0019J\u0016\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u0018H\u0096@¢\u0006\u0002\u0010\u0019J\u0016\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u0018H\u0096@¢\u0006\u0002\u0010\u0019J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0018H\u0016J\u0016\u0010!\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020\u0018H\u0096@¢\u0006\u0002\u0010\u0019J\u0016\u0010#\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020\u0018H\u0096@¢\u0006\u0002\u0010\u0019J\u0016\u0010$\u001a\u00020\u001f2\u0006\u0010%\u001a\u00020&H\u0096@¢\u0006\u0002\u0010'R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006("}, d2 = {"Lcom/wangzan101/mika/memory/AppLearningActions;", "Lcom/wangzan101/mika/chat/ui/LearningActions;", "context", "Landroid/content/Context;", "memory", "Lcom/wangzan101/mika/memory/MemoryRuntime;", "<init>", "(Landroid/content/Context;Lcom/wangzan101/mika/memory/MemoryRuntime;)V", "store", "Lcom/wangzan101/mika/core/learn/memory/MemoryStore;", "getStore", "()Lcom/wangzan101/mika/core/learn/memory/MemoryStore;", "skills", "Lcom/wangzan101/mika/skills/PersonalSkillFiles;", "getSkills", "()Lcom/wangzan101/mika/skills/PersonalSkillFiles;", PluginErrors.IO, ExifInterface.GPS_DIRECTION_TRUE, "block", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "undo", "", HelperHandoff.KEY_TOKEN, "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "approve", "pendingId", "forget", "memoryId", "viewSkill", "", "draftId", "restoreSkill", "name", "deleteSkill", "save", "notes", "Lcom/wangzan101/mika/memory/RunNotes;", "(Lcom/wangzan101/mika/memory/RunNotes;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppLearningActions implements LearningActions {
    public static final int $stable = 8;
    private final Context context;
    private final MemoryRuntime memory;

    public AppLearningActions(Context context, MemoryRuntime memory) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(memory, "memory");
        this.context = context;
        this.memory = memory;
    }

    private final MemoryStore getStore() {
        return this.memory.store();
    }

    private final PersonalSkillFiles getSkills() {
        return this.memory.skills();
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.wangzan101.mika.memory.AppLearningActions$io$2, reason: invalid class name */
    /* JADX INFO: compiled from: AppLearningActions.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.memory.AppLearningActions$io$2", f = "AppLearningActions.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super T>, Object> {
        final /* synthetic */ Function0<T> $block;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(Function0<? extends T> function0, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$block = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$block, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super T> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return this.$block.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T> Object io(Function0<? extends T> function0, Continuation<? super T> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(function0, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean undo$lambda$0(AppLearningActions appLearningActions, String str) {
        return appLearningActions.getStore().undo(str);
    }

    @Override // com.wangzan101.mika.chat.ui.LearningActions
    public Object undo(final String str, Continuation<? super Boolean> continuation) {
        return io(new Function0() { // from class: com.wangzan101.mika.memory.AppLearningActions$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(AppLearningActions.undo$lambda$0(this.f$0, str));
            }
        }, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean approve$lambda$1(AppLearningActions appLearningActions, String str) {
        return appLearningActions.getStore().approve(str);
    }

    @Override // com.wangzan101.mika.chat.ui.LearningActions
    public Object approve(final String str, Continuation<? super Boolean> continuation) {
        return io(new Function0() { // from class: com.wangzan101.mika.memory.AppLearningActions$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(AppLearningActions.approve$lambda$1(this.f$0, str));
            }
        }, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean forget$lambda$2(AppLearningActions appLearningActions, String str) {
        return Result.m9756isSuccessimpl(appLearningActions.getStore().m7692forgetIoAF18A(str));
    }

    @Override // com.wangzan101.mika.chat.ui.LearningActions
    public Object forget(final String str, Continuation<? super Boolean> continuation) {
        return io(new Function0() { // from class: com.wangzan101.mika.memory.AppLearningActions$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(AppLearningActions.forget$lambda$2(this.f$0, str));
            }
        }, continuation);
    }

    @Override // com.wangzan101.mika.chat.ui.LearningActions
    public void viewSkill(String draftId) {
        Intrinsics.checkNotNullParameter(draftId, "draftId");
        this.memory.requestOpen(new MemoryOpen(draftId));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PersonalSkill restoreSkill$lambda$4(AppLearningActions appLearningActions, String str) {
        return appLearningActions.getSkills().update(str, new Function1() { // from class: com.wangzan101.mika.memory.AppLearningActions$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AppLearningActions.restoreSkill$lambda$4$lambda$3((PersonalSkill) obj);
            }
        });
    }

    @Override // com.wangzan101.mika.chat.ui.LearningActions
    public Object restoreSkill(final String str, Continuation<? super Unit> continuation) {
        Object objIo = io(new Function0() { // from class: com.wangzan101.mika.memory.AppLearningActions$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AppLearningActions.restoreSkill$lambda$4(this.f$0, str);
            }
        }, continuation);
        return objIo == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objIo : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PersonalSkill restoreSkill$lambda$4$lambda$3(PersonalSkill it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.copy((507 & 1) != 0 ? it.name : null, (507 & 2) != 0 ? it.markdown : null, (507 & 4) != 0 ? it.status : it.restoredStatus(), (507 & 8) != 0 ? it.learnedFrom : null, (507 & 16) != 0 ? it.replacesDraftOf : null, (507 & 32) != 0 ? it.createdAt : 0L, (507 & 64) != 0 ? it.outcomes : CollectionsKt.emptyList(), (507 & 128) != 0 ? it.baseHash : null, (507 & 256) != 0 ? it.source : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit deleteSkill$lambda$5(AppLearningActions appLearningActions, String str) {
        appLearningActions.getSkills().remove(str);
        return Unit.INSTANCE;
    }

    @Override // com.wangzan101.mika.chat.ui.LearningActions
    public Object deleteSkill(final String str, Continuation<? super Unit> continuation) {
        Object objIo = io(new Function0() { // from class: com.wangzan101.mika.memory.AppLearningActions$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AppLearningActions.deleteSkill$lambda$5(this.f$0, str);
            }
        }, continuation);
        return objIo == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objIo : Unit.INSTANCE;
    }

    @Override // com.wangzan101.mika.chat.ui.LearningActions
    public Object save(final RunNotes runNotes, Continuation<? super Unit> continuation) {
        this.memory.publish(runNotes);
        Object objIo = io(new Function0() { // from class: com.wangzan101.mika.memory.AppLearningActions$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AppLearningActions.save$lambda$8(this.f$0, runNotes);
            }
        }, continuation);
        return objIo == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objIo : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Result save$lambda$8(AppLearningActions appLearningActions, final RunNotes runNotes) {
        Object objM9749constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            ConversationStore.INSTANCE.shared(appLearningActions.context).updateTurn(runNotes.getConversationId(), runNotes.getRunId(), new Function1() { // from class: com.wangzan101.mika.memory.AppLearningActions$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AppLearningActions.save$lambda$8$lambda$7$lambda$6(runNotes, (Turn) obj);
                }
            });
            objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        return Result.m9748boximpl(objM9749constructorimpl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Turn save$lambda$8$lambda$7$lambda$6(RunNotes runNotes, Turn it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.copy((16777213 & 1) != 0 ? it.userText : null, (16777213 & 2) != 0 ? it.outcome : null, (16777213 & 4) != 0 ? it.status : null, (16777213 & 8) != 0 ? it.note : null, (16777213 & 16) != 0 ? it.runId : null, (16777213 & 32) != 0 ? it.memoryNotes : runNotes.getMemoryNotes(), (16777213 & 64) != 0 ? it.usedMemory : runNotes.getUsedMemory(), (16777213 & 128) != 0 ? it.skillNotes : runNotes.getSkillNotes(), (16777213 & 256) != 0 ? it.unconfirmed : null, (16777213 & 512) != 0 ? it.result : null, (16777213 & 1024) != 0 ? it.steers : null, (16777213 & 2048) != 0 ? it.interruptedReplies : null, (16777213 & 4096) != 0 ? it.finishedReplies : null, (16777213 & 8192) != 0 ? it.groups : null, (16777213 & 16384) != 0 ? it.keptPage : null, (16777213 & 32768) != 0 ? it.keptPageClosed : null, (16777213 & 65536) != 0 ? it.audios : null, (16777213 & 131072) != 0 ? it.photos : null, (16777213 & 262144) != 0 ? it.atMs : null, (16777213 & 524288) != 0 ? it.verified : null, (16777213 & 1048576) != 0 ? it.remoteTaskId : null, (16777213 & 2097152) != 0 ? it.outcomeSystemType : null, (16777213 & 4194304) != 0 ? it.deskTasks : null, (16777213 & 8388608) != 0 ? it.callId : null);
    }
}

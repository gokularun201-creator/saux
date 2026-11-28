package com.wangzan101.mika.memory.ui;

import androidx.compose.runtime.ProduceStateScope;
import com.wangzan101.mika.core.learn.knowledge.GuideCatalog;
import com.wangzan101.mika.core.learn.knowledge.GuideInfo;
import com.wangzan101.mika.core.learn.memory.MemoryStore;
import com.wangzan101.mika.knowledge.AppKnowledgeFiles;
import com.wangzan101.mika.memory.MemoryRuntime;
import com.wangzan101.mika.settings.MemorySettings;
import com.wangzan101.mika.skills.PersonalSkillFiles;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: MemoryScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/runtime/ProduceStateScope;", "Lcom/wangzan101/mika/memory/ui/MemoryViewModel;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.memory.ui.MemoryScreenKt$rememberMemoryViewModel$1$1", f = "MemoryScreen.kt", i = {}, l = {86}, m = "invokeSuspend", n = {}, s = {})
final class MemoryScreenKt$rememberMemoryViewModel$1$1 extends SuspendLambda implements Function2<ProduceStateScope<MemoryViewModel>, Continuation<? super Unit>, Object> {
    final /* synthetic */ MemoryRuntime $runtime;
    final /* synthetic */ CoroutineScope $scope;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MemoryScreenKt$rememberMemoryViewModel$1$1(MemoryRuntime memoryRuntime, CoroutineScope coroutineScope, Continuation<? super MemoryScreenKt$rememberMemoryViewModel$1$1> continuation) {
        super(2, continuation);
        this.$runtime = memoryRuntime;
        this.$scope = coroutineScope;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MemoryScreenKt$rememberMemoryViewModel$1$1 memoryScreenKt$rememberMemoryViewModel$1$1 = new MemoryScreenKt$rememberMemoryViewModel$1$1(this.$runtime, this.$scope, continuation);
        memoryScreenKt$rememberMemoryViewModel$1$1.L$0 = obj;
        return memoryScreenKt$rememberMemoryViewModel$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProduceStateScope<MemoryViewModel> produceStateScope, Continuation<? super Unit> continuation) {
        return ((MemoryScreenKt$rememberMemoryViewModel$1$1) create(produceStateScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.memory.ui.MemoryScreenKt$rememberMemoryViewModel$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: MemoryScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/memory/ui/MemoryViewModel;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.memory.ui.MemoryScreenKt$rememberMemoryViewModel$1$1$1", f = "MemoryScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super MemoryViewModel>, Object> {
        final /* synthetic */ MemoryRuntime $runtime;
        final /* synthetic */ CoroutineScope $scope;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(MemoryRuntime memoryRuntime, CoroutineScope coroutineScope, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$runtime = memoryRuntime;
            this.$scope = coroutineScope;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$runtime, this.$scope, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super MemoryViewModel> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws IOException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            GuideCatalog guideCatalogLoadBundled$default = GuideCatalog.Companion.loadBundled$default(GuideCatalog.INSTANCE, null, 1, null);
            MemoryStore memoryStoreStore = this.$runtime.store();
            MemorySettings memorySettings = this.$runtime.settings();
            PersonalSkillFiles personalSkillFilesSkills = this.$runtime.skills();
            CoroutineScope coroutineScope = this.$scope;
            StateFlow<String> brokenNotice = this.$runtime.file().getBrokenNotice();
            final MemoryRuntime memoryRuntime = this.$runtime;
            Function0 function0 = new Function0() { // from class: com.wangzan101.mika.memory.ui.MemoryScreenKt$rememberMemoryViewModel$1$1$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MemoryScreenKt$rememberMemoryViewModel$1$1.AnonymousClass1.invokeSuspend$lambda$0(memoryRuntime);
                }
            };
            final MemoryRuntime memoryRuntime2 = this.$runtime;
            Function1 function1 = new Function1() { // from class: com.wangzan101.mika.memory.ui.MemoryScreenKt$rememberMemoryViewModel$1$1$1$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return MemoryScreenKt$rememberMemoryViewModel$1$1.AnonymousClass1.invokeSuspend$lambda$1(memoryRuntime2, (String) obj2);
                }
            };
            Set<String> setRunnableScripts = guideCatalogLoadBundled$default.runnableScripts();
            AppKnowledgeFiles appKnowledgeFilesAppKnowledge = this.$runtime.appKnowledge();
            List<GuideInfo> items = guideCatalogLoadBundled$default.getItems();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
            Iterator<T> it = items.iterator();
            while (it.hasNext()) {
                arrayList.add(((GuideInfo) it.next()).getName());
            }
            return new MemoryViewModel(memoryStoreStore, memorySettings, personalSkillFilesSkills, coroutineScope, brokenNotice, function0, null, function1, null, null, setRunnableScripts, appKnowledgeFilesAppKnowledge, CollectionsKt.toSet(arrayList), null, this.$runtime.taskMemory(), 9024, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(MemoryRuntime memoryRuntime) {
            BuildersKt__Builders_commonKt.launch$default(memoryRuntime.getScope(), Dispatchers.getIO(), null, new MemoryScreenKt$rememberMemoryViewModel$1$1$1$1$1(memoryRuntime, null), 2, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(MemoryRuntime memoryRuntime, String str) {
            BuildersKt__Builders_commonKt.launch$default(memoryRuntime.getScope(), Dispatchers.getIO(), null, new MemoryScreenKt$rememberMemoryViewModel$1$1$1$2$1(memoryRuntime, str, null), 2, null);
            return Unit.INSTANCE;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProduceStateScope produceStateScope;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ProduceStateScope produceStateScope2 = (ProduceStateScope) this.L$0;
            this.L$0 = produceStateScope2;
            this.label = 1;
            Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(this.$runtime, this.$scope, null), this);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objWithContext;
            produceStateScope = produceStateScope2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            produceStateScope = (ProduceStateScope) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        produceStateScope.setValue(obj);
        return Unit.INSTANCE;
    }
}

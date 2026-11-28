package com.wangzan101.mika.ui;

import androidx.compose.runtime.ProduceStateScope;
import com.wangzan101.mika.MikaApp;
import com.wangzan101.mika.core.learn.knowledge.GuideCatalog;
import com.wangzan101.mika.core.learn.knowledge.GuideInfo;
import com.wangzan101.mika.core.learn.memory.MemoryStore;
import com.wangzan101.mika.core.learn.skills.PersonalSkill;
import com.wangzan101.mika.knowledge.AppKnowledgeFiles;
import com.wangzan101.mika.memory.MemoryRuntime;
import com.wangzan101.mika.memory.ui.MemoryViewModel;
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

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/runtime/ProduceStateScope;", "Lcom/wangzan101/mika/memory/ui/MemoryViewModel;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$23$vm$2$1", f = "MainActivity.kt", i = {}, l = {886}, m = "invokeSuspend", n = {}, s = {})
final class MainActivityKt$MikaRoot$12$2$1$page$1$2$23$vm$2$1 extends SuspendLambda implements Function2<ProduceStateScope<MemoryViewModel>, Continuation<? super Unit>, Object> {
    final /* synthetic */ MikaApp $app;
    final /* synthetic */ MemoryRuntime $memoryRuntime;
    final /* synthetic */ CoroutineScope $vmScope;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MainActivityKt$MikaRoot$12$2$1$page$1$2$23$vm$2$1(MemoryRuntime memoryRuntime, CoroutineScope coroutineScope, MikaApp mikaApp, Continuation<? super MainActivityKt$MikaRoot$12$2$1$page$1$2$23$vm$2$1> continuation) {
        super(2, continuation);
        this.$memoryRuntime = memoryRuntime;
        this.$vmScope = coroutineScope;
        this.$app = mikaApp;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MainActivityKt$MikaRoot$12$2$1$page$1$2$23$vm$2$1 mainActivityKt$MikaRoot$12$2$1$page$1$2$23$vm$2$1 = new MainActivityKt$MikaRoot$12$2$1$page$1$2$23$vm$2$1(this.$memoryRuntime, this.$vmScope, this.$app, continuation);
        mainActivityKt$MikaRoot$12$2$1$page$1$2$23$vm$2$1.L$0 = obj;
        return mainActivityKt$MikaRoot$12$2$1$page$1$2$23$vm$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProduceStateScope<MemoryViewModel> produceStateScope, Continuation<? super Unit> continuation) {
        return ((MainActivityKt$MikaRoot$12$2$1$page$1$2$23$vm$2$1) create(produceStateScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$23$vm$2$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/memory/ui/MemoryViewModel;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$23$vm$2$1$1", f = "MainActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super MemoryViewModel>, Object> {
        final /* synthetic */ MikaApp $app;
        final /* synthetic */ MemoryRuntime $memoryRuntime;
        final /* synthetic */ CoroutineScope $vmScope;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(MemoryRuntime memoryRuntime, CoroutineScope coroutineScope, MikaApp mikaApp, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$memoryRuntime = memoryRuntime;
            this.$vmScope = coroutineScope;
            this.$app = mikaApp;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$memoryRuntime, this.$vmScope, this.$app, continuation);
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
            MemoryStore memoryStoreStore = this.$memoryRuntime.store();
            MemorySettings memorySettings = this.$memoryRuntime.settings();
            PersonalSkillFiles personalSkillFilesSkills = this.$memoryRuntime.skills();
            CoroutineScope coroutineScope = this.$vmScope;
            StateFlow<String> brokenNotice = this.$memoryRuntime.file().getBrokenNotice();
            final MemoryRuntime memoryRuntime = this.$memoryRuntime;
            Function0 function0 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$23$vm$2$1$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MainActivityKt$MikaRoot$12$2$1$page$1$2$23$vm$2$1.AnonymousClass1.invokeSuspend$lambda$0(memoryRuntime);
                }
            };
            final MemoryRuntime memoryRuntime2 = this.$memoryRuntime;
            Function1 function1 = new Function1() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$23$vm$2$1$1$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return MainActivityKt$MikaRoot$12$2$1$page$1$2$23$vm$2$1.AnonymousClass1.invokeSuspend$lambda$1(memoryRuntime2, (String) obj2);
                }
            };
            Set<String> setRunnableScripts = guideCatalogLoadBundled$default.runnableScripts();
            AppKnowledgeFiles appKnowledgeFilesAppKnowledge = this.$memoryRuntime.appKnowledge();
            List<GuideInfo> items = guideCatalogLoadBundled$default.getItems();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
            Iterator<T> it = items.iterator();
            while (it.hasNext()) {
                arrayList.add(((GuideInfo) it.next()).getName());
            }
            Set set = CollectionsKt.toSet(arrayList);
            final MikaApp mikaApp = this.$app;
            return new MemoryViewModel(memoryStoreStore, memorySettings, personalSkillFilesSkills, coroutineScope, brokenNotice, function0, null, function1, null, null, setRunnableScripts, appKnowledgeFilesAppKnowledge, set, new Function1() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$23$vm$2$1$1$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return MainActivityKt$MikaRoot$12$2$1$page$1$2$23$vm$2$1.AnonymousClass1.invokeSuspend$lambda$3(mikaApp, (PersonalSkill) obj2);
                }
            }, null, 17216, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(MemoryRuntime memoryRuntime) {
            BuildersKt__Builders_commonKt.launch$default(memoryRuntime.getScope(), Dispatchers.getIO(), null, new MainActivityKt$MikaRoot$12$2$1$page$1$2$23$vm$2$1$1$1$1(memoryRuntime, null), 2, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(MemoryRuntime memoryRuntime, String str) {
            BuildersKt__Builders_commonKt.launch$default(memoryRuntime.getScope(), Dispatchers.getIO(), null, new MainActivityKt$MikaRoot$12$2$1$page$1$2$23$vm$2$1$1$2$1(memoryRuntime, str, null), 2, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$3(MikaApp mikaApp, PersonalSkill personalSkill) {
            mikaApp.getTeach().forget(personalSkill);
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
            Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(this.$memoryRuntime, this.$vmScope, this.$app, null), this);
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

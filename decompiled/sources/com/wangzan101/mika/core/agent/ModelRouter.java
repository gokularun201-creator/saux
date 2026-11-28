package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.core.model.ChatModel;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.UiStates;
import com.wangzan101.mika.core.tool.Verb;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModelRouter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 &2\u00020\u0001:\u0001&B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u001b\u001a\u00020\u001cJ\u0006\u0010\u001d\u001a\u00020\u0011J\u000e\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020 J\u0006\u0010!\u001a\u00020\u001cJ\u000e\u0010\"\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\u0003J\u0010\u0010$\u001a\u0004\u0018\u00010%2\u0006\u0010#\u001a\u00020\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006'"}, d2 = {"Lcom/wangzan101/mika/core/agent/ModelRouter;", "", "main", "Lcom/wangzan101/mika/core/model/ChatModel;", ModelCaller.ROLE_LIGHT, "fallbacks", "", "<init>", "(Lcom/wangzan101/mika/core/model/ChatModel;Lcom/wangzan101/mika/core/model/ChatModel;Ljava/util/List;)V", "mainPool", "Lcom/wangzan101/mika/core/agent/ModelPool;", "lightChain", "lightPools", "lightIndex", "", "forcedMain", UiStates.DISABLED, "", "currentLight", "getCurrentLight", "()Lcom/wangzan101/mika/core/model/ChatModel;", "currentPool", "getCurrentPool", "()Lcom/wangzan101/mika/core/agent/ModelPool;", "active", "getActive", "()Z", "disable", "", "switchToNextLight", "pick", "ctx", "Lcom/wangzan101/mika/core/agent/StepContext;", "noteTrouble", "isLight", "m", "groupOf", "", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ModelRouter {
    public static final int TROUBLE_STEPS = 2;
    private boolean disabled;
    private final List<ChatModel> fallbacks;
    private int forcedMain;
    private final ChatModel light;
    private final List<ChatModel> lightChain;
    private int lightIndex;
    private final List<ModelPool> lightPools;
    private final ChatModel main;
    private final ModelPool mainPool;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Set<Verb> MAIN_ONLY_VERBS = SetsKt.plus(SetsKt.setOf((Object[]) new Verb[]{Verb.EndNotDone, Verb.RequestConfirmation, Verb.HandToUser, Verb.AskUser, Verb.HandleObstacle, Verb.PhoneRun, Verb.Collect, Verb.PhoneFind, Verb.PhoneDialog, Verb.PhoneGesture, Verb.PhoneCommand}), (Iterable) SetsKt.setOf((Object[]) new Verb[]{Verb.RunCommand, Verb.RunBundledScript, Verb.ReadFile, Verb.WriteFile, Verb.SearchFiles, Verb.ShareFile, Verb.ViewImage, Verb.ListFolderFiles}));
    private static final Set<Verb> RECOVERY_VERBS = SetsKt.setOf((Object[]) new Verb[]{Verb.HandToUser, Verb.AskUser, Verb.RequestConfirmation});
    private static final Set<Verb> APP_SWITCH_VERBS = SetsKt.setOf((Object[]) new Verb[]{Verb.LaunchApp, Verb.OpenLink, Verb.ShareText, Verb.ShowAlarms, Verb.AddCalendarEvent, Verb.Navigate, Verb.Tabs});

    /* JADX WARN: Multi-variable type inference failed */
    public ModelRouter(ChatModel main, ChatModel chatModel, List<? extends ChatModel> fallbacks) {
        Intrinsics.checkNotNullParameter(main, "main");
        Intrinsics.checkNotNullParameter(fallbacks, "fallbacks");
        this.main = main;
        this.light = chatModel;
        this.fallbacks = fallbacks;
        this.mainPool = ModelPoolKt.asPool(main);
        List<ChatModel> listPlus = CollectionsKt.plus((Collection) CollectionsKt.listOfNotNull(chatModel), (Iterable) fallbacks);
        this.lightChain = listPlus;
        List<ChatModel> list = listPlus;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(ModelPoolKt.asPool((ChatModel) it.next()));
        }
        this.lightPools = arrayList;
    }

    public /* synthetic */ ModelRouter(ChatModel chatModel, ChatModel chatModel2, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(chatModel, chatModel2, (i & 4) != 0 ? CollectionsKt.emptyList() : list);
    }

    public final ChatModel getCurrentLight() {
        return (ChatModel) CollectionsKt.getOrNull(this.lightChain, this.lightIndex);
    }

    private final ModelPool getCurrentPool() {
        return (ModelPool) CollectionsKt.getOrNull(this.lightPools, this.lightIndex);
    }

    public final boolean getActive() {
        ModelPool currentPool;
        List<PoolMember> members;
        if (!this.disabled && (currentPool = getCurrentPool()) != null && (members = currentPool.getMembers()) != null) {
            List<PoolMember> list = members;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (((PoolMember) it.next()).getModel().getCapabilities().getToolCalls()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void disable() {
        if (switchToNextLight()) {
            return;
        }
        this.disabled = true;
    }

    public final boolean switchToNextLight() {
        if (this.lightIndex + 1 < this.lightChain.size()) {
            this.lightIndex++;
            return true;
        }
        this.disabled = true;
        return false;
    }

    public final ChatModel pick(StepContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (!ctx.getLastOk() || ctx.getLastHadGuard() || Intrinsics.areEqual((Object) ctx.getLastChanged(), (Object) false)) {
            noteTrouble();
        }
        int i = this.forcedMain;
        if (i > 0) {
            this.forcedMain = i - 1;
            return this.main;
        }
        ChatModel currentLight = getCurrentLight();
        if (currentLight != null) {
            if (!getActive()) {
                currentLight = null;
            }
            if (currentLight != null) {
                return (ctx.getStep() <= 1 || ctx.getLastWasRecovery() || !ctx.getSameAppAsLast() || (ctx.getHasImages() && !currentLight.getCapabilities().getVision())) ? this.main : currentLight;
            }
        }
        return this.main;
    }

    public final void noteTrouble() {
        this.forcedMain = 2;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003c  */
    /* JADX WARN: Code duplicated, block: B:21:0x0046  */
    /* JADX WARN: Code duplicated, block: B:27:0x0052 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:? A[LOOP:0: B:19:0x0040->B:28:?, LOOP_END, SYNTHETIC] */
    public final boolean isLight(ChatModel m) {
        List<ModelPool> list;
        Iterator<T> it;
        Intrinsics.checkNotNullParameter(m, "m");
        List<ChatModel> list2 = this.lightChain;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            list = this.lightPools;
            if (list instanceof Collection) {
                it = list.iterator();
                while (it.hasNext()) {
                    if (((ModelPool) it.next()).owns(m)) {
                    }
                }
            } else {
                it = list.iterator();
                while (it.hasNext()) {
                    if (((ModelPool) it.next()).owns(m)) {
                    }
                }
            }
            return false;
        }
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            if (((ChatModel) it2.next()) == m) {
            }
        }
        list = this.lightPools;
        if ((list instanceof Collection) || !list.isEmpty()) {
            it = list.iterator();
            while (it.hasNext()) {
                if (((ModelPool) it.next()).owns(m)) {
                }
            }
        }
        return false;
        return true;
    }

    public final String groupOf(ChatModel m) {
        ModelPool modelPoolAsPool;
        Object next;
        Object next2;
        Intrinsics.checkNotNullParameter(m, "m");
        if (!isLight(m)) {
            modelPoolAsPool = this.mainPool;
            if (modelPoolAsPool != m && !modelPoolAsPool.owns(m)) {
                modelPoolAsPool = null;
            }
        } else {
            Iterator<T> it = this.lightChain.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((ChatModel) next) != m);
            ChatModel chatModel = (ChatModel) next;
            if (chatModel == null || (modelPoolAsPool = ModelPoolKt.asPool(chatModel)) == null) {
                Iterator<T> it2 = this.lightPools.iterator();
                do {
                    if (!it2.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it2.next();
                } while (!((ModelPool) next2).owns(m));
                modelPoolAsPool = (ModelPool) next2;
            }
        }
        if (modelPoolAsPool != null) {
            return modelPoolAsPool.getGroupName();
        }
        return null;
    }

    /* JADX INFO: compiled from: ModelRouter.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/core/agent/ModelRouter$Companion;", "", "<init>", "()V", "TROUBLE_STEPS", "", "MAIN_ONLY_VERBS", "", "Lcom/wangzan101/mika/core/tool/Verb;", "mainOnly", "", "name", "", "verb", "RECOVERY_VERBS", "getRECOVERY_VERBS$core", "()Ljava/util/Set;", "APP_SWITCH_VERBS", "getAPP_SWITCH_VERBS$core", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean mainOnly(String name, Verb verb) {
            Intrinsics.checkNotNullParameter(name, "name");
            return Intrinsics.areEqual(name, BatchRunnerKt.DO_STEPS_TOOL) || CollectionsKt.contains(ModelRouter.MAIN_ONLY_VERBS, verb);
        }

        public final Set<Verb> getRECOVERY_VERBS$core() {
            return ModelRouter.RECOVERY_VERBS;
        }

        public final Set<Verb> getAPP_SWITCH_VERBS$core() {
            return ModelRouter.APP_SWITCH_VERBS;
        }
    }
}

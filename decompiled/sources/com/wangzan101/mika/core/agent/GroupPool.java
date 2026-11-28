package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.model.Capabilities;
import com.wangzan101.mika.core.model.ChatModel;
import com.wangzan101.mika.core.model.GroupStrategy;
import com.wangzan101.mika.core.model.MemberKey;
import com.wangzan101.mika.core.model.Message;
import com.wangzan101.mika.core.model.ModelGroup;
import com.wangzan101.mika.core.model.ModelNeed;
import com.wangzan101.mika.core.model.ModelReply;
import com.wangzan101.mika.core.model.Part;
import com.wangzan101.mika.core.model.PromptCaching;
import com.wangzan101.mika.core.model.StreamingChatModel;
import com.wangzan101.mika.core.model.ToolSpec;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.settings.ProviderStore;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import okhttp3.internal.http.StatusLine;

/* JADX INFO: compiled from: ModelPool.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003Bg\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0014\u0012\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0016\u0010)\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010*\u001a\u00020+H\u0016J\u0016\u0010,\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010*\u001a\u00020+H\u0002J\u0016\u0010-\u001a\u00020\b2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002J\u0016\u0010/\u001a\u00020\b2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002J)\u00100\u001a\u0002012\u0006\u00102\u001a\u00020\b2\b\u00103\u001a\u0004\u0018\u00010\u00172\b\u00104\u001a\u0004\u0018\u000105H\u0016¢\u0006\u0002\u00106J\u0010\u00107\u001a\u0002082\u0006\u00109\u001a\u00020\u0002H\u0016J2\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020\u000e2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020>0\u00072\f\u0010?\u001a\b\u0012\u0004\u0012\u00020@0\u0007H\u0096@¢\u0006\u0002\u0010AJF\u0010B\u001a\u00020;2\u0006\u0010<\u001a\u00020\u000e2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020>0\u00072\f\u0010?\u001a\b\u0012\u0004\u0012\u00020@0\u00072\u0012\u0010C\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u0002010DH\u0096@¢\u0006\u0002\u0010EJH\u0010F\u001a\u00020;2\u0006\u0010<\u001a\u00020\u000e2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020>0\u00072\f\u0010?\u001a\b\u0012\u0004\u0012\u00020@0\u00072\u0014\u0010C\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u000201\u0018\u00010DH\u0082@¢\u0006\u0002\u0010EJ,\u0010G\u001a\u00020+2\u0006\u0010<\u001a\u00020\u000e2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020>0\u00072\f\u0010?\u001a\b\u0012\u0004\u0012\u00020@0\u0007H\u0002J\u0010\u0010H\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020+H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u001eR\u0014\u0010!\u001a\u00020\"X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u001a\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120&X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006I"}, d2 = {"Lcom/wangzan101/mika/core/agent/GroupPool;", "Lcom/wangzan101/mika/core/agent/ModelPool;", "Lcom/wangzan101/mika/core/model/ChatModel;", "Lcom/wangzan101/mika/core/model/StreamingChatModel;", ProviderStore.USE_GROUP, "Lcom/wangzan101/mika/core/model/ModelGroup;", "members", "", "Lcom/wangzan101/mika/core/agent/PoolMember;", "health", "Lcom/wangzan101/mika/core/agent/ModelHealthRegistry;", "stickyTable", "Lcom/wangzan101/mika/core/agent/StickyTable;", "stickyKey", "", "weightedWeights", "", "Lcom/wangzan101/mika/core/model/MemberKey;", "", "random", "Lkotlin/random/Random;", MainScreenWatch.KEY_NOW, "Lkotlin/Function0;", "", "<init>", "(Lcom/wangzan101/mika/core/model/ModelGroup;Ljava/util/List;Lcom/wangzan101/mika/core/agent/ModelHealthRegistry;Lcom/wangzan101/mika/core/agent/StickyTable;Ljava/lang/String;Ljava/util/Map;Lkotlin/random/Random;Lkotlin/jvm/functions/Function0;)V", "getMembers", "()Ljava/util/List;", "groupName", "getGroupName", "()Ljava/lang/String;", "name", "getName", "capabilities", "Lcom/wangzan101/mika/core/model/Capabilities;", "getCapabilities", "()Lcom/wangzan101/mika/core/model/Capabilities;", "orderIndex", "", "lock", "", "ordered", "need", "Lcom/wangzan101/mika/core/model/ModelNeed;", "eligible", "leastLatencyFirst", "pool", "weightedFirst", "noteResult", "", "member", "latencyMs", "error", "", "(Lcom/wangzan101/mika/core/agent/PoolMember;Ljava/lang/Long;Ljava/lang/Throwable;)V", "owns", "", ProviderStore.USE_MODEL, "complete", "Lcom/wangzan101/mika/core/model/ModelReply;", "system", "messages", "Lcom/wangzan101/mika/core/model/Message;", "tools", "Lcom/wangzan101/mika/core/model/ToolSpec;", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "completeStreaming", "onText", "Lkotlin/Function1;", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "attempt", "needOf", "unavailableReason", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GroupPool implements ModelPool, ChatModel, StreamingChatModel {
    private final Capabilities capabilities;
    private final ModelGroup group;
    private final ModelHealthRegistry health;
    private final Object lock;
    private final List<PoolMember> members;
    private final Function0<Long> now;
    private final Map<MemberKey, Integer> orderIndex;
    private final Random random;
    private final String stickyKey;
    private final StickyTable stickyTable;
    private final Map<MemberKey, Integer> weightedWeights;

    /* JADX INFO: compiled from: ModelPool.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[GroupStrategy.values().length];
            try {
                iArr[GroupStrategy.Failover.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GroupStrategy.Weighted.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[GroupStrategy.LeastLatency.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[GroupStrategy.CostFirst.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.agent.GroupPool$attempt$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ModelPool.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.agent.GroupPool", f = "ModelPool.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1}, l = {StatusLine.HTTP_PERM_REDIRECT, 310}, m = "attempt", n = {"system", "tools", "onText", "candidates", "view", "member", "index", "started", "system", "tools", "onText", "candidates", "view", "member", "index", "started"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$6", "I$1", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$6", "I$1", "J$0"})
    static final class C12461 extends ContinuationImpl {
        int I$0;
        int I$1;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        C12461(Continuation<? super C12461> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GroupPool.this.attempt(null, null, null, null, this);
        }
    }

    public GroupPool(ModelGroup group, List<PoolMember> members, ModelHealthRegistry health, StickyTable stickyTable, String str, Map<MemberKey, Integer> weightedWeights, Random random, Function0<Long> now) {
        boolean z;
        Object next;
        Integer numValueOf;
        boolean z2;
        boolean z3;
        ChatModel model;
        Capabilities capabilities;
        PromptCaching promptCaching;
        ChatModel model2;
        Capabilities capabilities2;
        Intrinsics.checkNotNullParameter(group, "group");
        Intrinsics.checkNotNullParameter(members, "members");
        Intrinsics.checkNotNullParameter(health, "health");
        Intrinsics.checkNotNullParameter(stickyTable, "stickyTable");
        Intrinsics.checkNotNullParameter(weightedWeights, "weightedWeights");
        Intrinsics.checkNotNullParameter(random, "random");
        Intrinsics.checkNotNullParameter(now, "now");
        this.group = group;
        this.members = members;
        this.health = health;
        this.stickyTable = stickyTable;
        this.stickyKey = str;
        this.weightedWeights = weightedWeights;
        this.random = random;
        this.now = now;
        if (getMembers().isEmpty()) {
            z = false;
        } else {
            List<PoolMember> members2 = getMembers();
            if (!(members2 instanceof Collection) || !members2.isEmpty()) {
                Iterator<T> it = members2.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (!((PoolMember) it.next()).getModel().getCapabilities().getToolCalls()) {
                            z = false;
                        }
                    }
                }
            }
            z = true;
        }
        Iterator<T> it2 = getMembers().iterator();
        Integer num = null;
        if (it2.hasNext()) {
            next = it2.next();
            if (it2.hasNext()) {
                int priority = ((PoolMember) next).getPriority();
                do {
                    Object next2 = it2.next();
                    int priority2 = ((PoolMember) next2).getPriority();
                    if (priority > priority2) {
                        next = next2;
                        priority = priority2;
                    }
                } while (it2.hasNext());
            }
        } else {
            next = null;
        }
        PoolMember poolMember = (PoolMember) next;
        boolean z4 = (poolMember == null || (model2 = poolMember.getModel()) == null || (capabilities2 = model2.getCapabilities()) == null || !capabilities2.getVision()) ? false : true;
        Iterator<T> it3 = getMembers().iterator();
        if (it3.hasNext()) {
            numValueOf = Integer.valueOf(((PoolMember) it3.next()).getModel().getCapabilities().getContextTokens());
            while (it3.hasNext()) {
                Integer numValueOf2 = Integer.valueOf(((PoolMember) it3.next()).getModel().getCapabilities().getContextTokens());
                if (numValueOf.compareTo(numValueOf2) > 0) {
                    numValueOf = numValueOf2;
                }
            }
        } else {
            numValueOf = null;
        }
        Integer num2 = numValueOf;
        int iIntValue = num2 != null ? num2.intValue() : 0;
        List<PoolMember> members3 = getMembers();
        if (!(members3 instanceof Collection) || !members3.isEmpty()) {
            Iterator<T> it4 = members3.iterator();
            while (true) {
                if (it4.hasNext()) {
                    if (((PoolMember) it4.next()).getModel().getCapabilities().getReasoning()) {
                        z2 = true;
                        break;
                    }
                } else {
                    z2 = false;
                    break;
                }
            }
        } else {
            z2 = false;
            break;
        }
        if (getMembers().isEmpty()) {
            z3 = false;
        } else {
            List<PoolMember> members4 = getMembers();
            if (!(members4 instanceof Collection) || !members4.isEmpty()) {
                Iterator<T> it5 = members4.iterator();
                while (true) {
                    if (it5.hasNext()) {
                        if (!((PoolMember) it5.next()).getModel().getCapabilities().getGroundingVerified()) {
                            z3 = false;
                        }
                    }
                }
            }
            z3 = true;
        }
        PoolMember poolMember2 = (PoolMember) CollectionsKt.firstOrNull((List) getMembers());
        PromptCaching promptCaching2 = (poolMember2 == null || (model = poolMember2.getModel()) == null || (capabilities = model.getCapabilities()) == null || (promptCaching = capabilities.getPromptCaching()) == null) ? PromptCaching.Implicit : promptCaching;
        Iterator<T> it6 = getMembers().iterator();
        if (it6.hasNext()) {
            Integer numValueOf3 = Integer.valueOf(((PoolMember) it6.next()).getModel().getCapabilities().getMaxImages());
            loop0: while (true) {
                num = numValueOf3;
                do {
                    if (!it6.hasNext()) {
                        break loop0;
                    } else {
                        numValueOf3 = Integer.valueOf(((PoolMember) it6.next()).getModel().getCapabilities().getMaxImages());
                    }
                } while (num.compareTo(numValueOf3) >= 0);
            }
        }
        Integer num3 = num;
        this.capabilities = new Capabilities(z, z4, iIntValue, z2, z3, promptCaching2, num3 != null ? num3.intValue() : 0, null, null, 256, null);
        Iterable<IndexedValue> iterableWithIndex = CollectionsKt.withIndex(getMembers());
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(iterableWithIndex, 10)), 16));
        for (IndexedValue indexedValue : iterableWithIndex) {
            Pair pair = TuplesKt.to(((PoolMember) indexedValue.getValue()).getKey(), Integer.valueOf(indexedValue.getIndex()));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        this.orderIndex = linkedHashMap;
        this.lock = new Object();
    }

    @Override // com.wangzan101.mika.core.agent.ModelPool
    public List<PoolMember> getMembers() {
        return this.members;
    }

    public /* synthetic */ GroupPool(ModelGroup modelGroup, List list, ModelHealthRegistry modelHealthRegistry, StickyTable stickyTable, String str, Map map, Random random, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(modelGroup, list, modelHealthRegistry, stickyTable, str, (i & 32) != 0 ? new HashMap() : map, (i & 64) != 0 ? Random.INSTANCE : random, (i & 128) != 0 ? AnonymousClass1.INSTANCE : function0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.wangzan101.mika.core.agent.GroupPool$1, reason: invalid class name */
    /* JADX INFO: compiled from: ModelPool.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    @Override // com.wangzan101.mika.core.agent.ModelPool
    public String getGroupName() {
        String name = this.group.getName();
        if (StringsKt.isBlank(name)) {
            name = this.group.getId();
        }
        return name;
    }

    @Override // com.wangzan101.mika.core.model.ChatModel
    /* JADX INFO: renamed from: getName */
    public String getModel() {
        return getGroupName();
    }

    @Override // com.wangzan101.mika.core.agent.ModelPool, com.wangzan101.mika.core.model.ChatModel
    public Capabilities getCapabilities() {
        return this.capabilities;
    }

    @Override // com.wangzan101.mika.core.agent.ModelPool
    public List<PoolMember> ordered(ModelNeed need) {
        Intrinsics.checkNotNullParameter(need, "need");
        synchronized (this.lock) {
            List<PoolMember> listEligible = eligible(ModelNeed.copy$default(need, false, false, 0, 0, 7, null));
            if (listEligible.isEmpty()) {
                return CollectionsKt.emptyList();
            }
            List<PoolMember> listEligible2 = eligible(need);
            Object objWeightedFirst = null;
            if (this.group.getSticky() && this.stickyKey != null) {
                for (Object obj : listEligible) {
                    if (Intrinsics.areEqual(((PoolMember) obj).getKey(), this.stickyTable.get(this.stickyKey))) {
                        objWeightedFirst = obj;
                        break;
                    }
                }
                objWeightedFirst = (PoolMember) objWeightedFirst;
            }
            if (objWeightedFirst == null && !listEligible2.isEmpty()) {
                listEligible = listEligible2;
            }
            if (objWeightedFirst == null) {
                int i = WhenMappings.$EnumSwitchMapping$0[this.group.getStrategy().ordinal()];
                if (i == 1) {
                    objWeightedFirst = (PoolMember) CollectionsKt.minWithOrThrow(listEligible, ComparisonsKt.compareBy(new Function1() { // from class: com.wangzan101.mika.core.agent.GroupPool$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return GroupPool.ordered$lambda$17$lambda$9((PoolMember) obj2);
                        }
                    }, new Function1() { // from class: com.wangzan101.mika.core.agent.GroupPool$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return GroupPool.ordered$lambda$17$lambda$10(this.f$0, (PoolMember) obj2);
                        }
                    }));
                } else if (i == 2) {
                    objWeightedFirst = weightedFirst(listEligible);
                } else if (i == 3) {
                    objWeightedFirst = leastLatencyFirst(listEligible);
                } else {
                    if (i != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    objWeightedFirst = (PoolMember) CollectionsKt.minWithOrThrow(listEligible, ComparisonsKt.compareBy(new Function1() { // from class: com.wangzan101.mika.core.agent.GroupPool$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return GroupPool.ordered$lambda$17$lambda$11((PoolMember) obj2);
                        }
                    }, new Function1() { // from class: com.wangzan101.mika.core.agent.GroupPool$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return GroupPool.ordered$lambda$17$lambda$12((PoolMember) obj2);
                        }
                    }));
                }
            }
            Iterator<PoolMember> it = listEligible.iterator();
            int i2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i2 = -1;
                    break;
                }
                if (it.next() == objWeightedFirst) {
                    break;
                }
                i2++;
            }
            ArrayList arrayList = new ArrayList();
            int i3 = 0;
            for (Object obj2 : listEligible) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                if (i3 != i2) {
                    arrayList.add(obj2);
                }
                i3 = i4;
            }
            return CollectionsKt.plus((Collection) CollectionsKt.listOf(objWeightedFirst), (Iterable) CollectionsKt.sortedWith(arrayList, ComparisonsKt.compareBy(new Function1() { // from class: com.wangzan101.mika.core.agent.GroupPool$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj3) {
                    return GroupPool.ordered$lambda$17$lambda$15((PoolMember) obj3);
                }
            }, new Function1() { // from class: com.wangzan101.mika.core.agent.GroupPool$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj3) {
                    return GroupPool.ordered$lambda$17$lambda$16(this.f$0, (PoolMember) obj3);
                }
            })));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable ordered$lambda$17$lambda$10(GroupPool groupPool, PoolMember it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Integer num = groupPool.orderIndex.get(it.getKey());
        if (num == null) {
            num = Integer.MAX_VALUE;
        }
        return num;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable ordered$lambda$17$lambda$9(PoolMember it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(it.getPriority());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable ordered$lambda$17$lambda$11(PoolMember it) {
        Intrinsics.checkNotNullParameter(it, "it");
        int costRank = it.getCostRank();
        if (costRank == null) {
            costRank = Integer.MAX_VALUE;
        }
        return costRank;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable ordered$lambda$17$lambda$12(PoolMember it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(it.getPriority());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable ordered$lambda$17$lambda$15(PoolMember it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(it.getPriority());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable ordered$lambda$17$lambda$16(GroupPool groupPool, PoolMember it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Integer num = groupPool.orderIndex.get(it.getKey());
        if (num == null) {
            num = Integer.MAX_VALUE;
        }
        return num;
    }

    private final List<PoolMember> eligible(ModelNeed need) {
        List<PoolMember> members = getMembers();
        ArrayList arrayList = new ArrayList();
        for (Object obj : members) {
            PoolMember poolMember = (PoolMember) obj;
            Capabilities capabilities = poolMember.getModel().getCapabilities();
            if (!need.getToolCalls() || capabilities.getToolCalls()) {
                if (!need.getVision() || capabilities.getVision()) {
                    if (need.getImages() == 0 || need.getImages() <= capabilities.getMaxImages()) {
                        if (need.getEstimatedTokens() == 0 || need.getEstimatedTokens() <= capabilities.getContextTokens()) {
                            if (this.health.available(poolMember.getKey())) {
                                arrayList.add(obj);
                            }
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    private final PoolMember leastLatencyFirst(List<PoolMember> pool) {
        Object obj;
        List<PoolMember> list = pool;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (this.health.snapshot(((PoolMember) obj2).getKey()).getLatencySamples() < 3) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = arrayList;
        if (!arrayList2.isEmpty() && this.random.nextDouble() < 0.1d) {
            return (PoolMember) CollectionsKt.random(arrayList2, this.random);
        }
        Iterator<T> it = list.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                double dScore = this.health.snapshot(((PoolMember) next).getKey()).score();
                do {
                    Object next2 = it.next();
                    double dScore2 = this.health.snapshot(((PoolMember) next2).getKey()).score();
                    if (Double.compare(dScore, dScore2) > 0) {
                        next = next2;
                        dScore = dScore2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        PoolMember poolMember = (PoolMember) obj;
        return poolMember == null ? (PoolMember) CollectionsKt.first((List) pool) : poolMember;
    }

    private final PoolMember weightedFirst(List<PoolMember> pool) {
        PoolMember poolMember;
        synchronized (this.weightedWeights) {
            Iterator<PoolMember> it = pool.iterator();
            poolMember = null;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                PoolMember next = it.next();
                Integer num = this.weightedWeights.get(next.getKey());
                int iIntValue = (num != null ? num.intValue() : 0) + RangesKt.coerceAtLeast(next.getWeight(), 1);
                this.weightedWeights.put(next.getKey(), Integer.valueOf(iIntValue));
                if (poolMember != null) {
                    Integer num2 = this.weightedWeights.get(poolMember.getKey());
                    if (iIntValue > (num2 != null ? num2.intValue() : 0)) {
                    }
                }
                poolMember = next;
            }
            Iterator<T> it2 = pool.iterator();
            int iCoerceAtLeast = 0;
            while (it2.hasNext()) {
                iCoerceAtLeast += RangesKt.coerceAtLeast(((PoolMember) it2.next()).getWeight(), 1);
            }
            if (poolMember == null) {
                poolMember = (PoolMember) CollectionsKt.first((List) pool);
            }
            Map<MemberKey, Integer> map = this.weightedWeights;
            MemberKey key = poolMember.getKey();
            Integer num3 = this.weightedWeights.get(poolMember.getKey());
            map.put(key, Integer.valueOf((num3 != null ? num3.intValue() : 0) - iCoerceAtLeast));
        }
        return poolMember;
    }

    @Override // com.wangzan101.mika.core.agent.ModelPool
    public void noteResult(PoolMember member, Long latencyMs, Throwable error) {
        String str;
        Intrinsics.checkNotNullParameter(member, "member");
        synchronized (this.lock) {
            try {
                if (error == null) {
                    this.health.noteSuccess(member.getKey(), latencyMs != null ? latencyMs.longValue() : 0L);
                    if (this.group.getSticky() && (str = this.stickyKey) != null) {
                        this.stickyTable.put(str, member.getKey());
                    }
                } else {
                    this.health.noteFailure(member.getKey(), error);
                    if (this.group.getSticky() && this.stickyKey != null && FailoverPolicy.INSTANCE.canFailover(error)) {
                        this.stickyTable.remove(this.stickyKey);
                    }
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.wangzan101.mika.core.agent.ModelPool
    public boolean owns(ChatModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        List<PoolMember> members = getMembers();
        if ((members instanceof Collection) && members.isEmpty()) {
            return false;
        }
        Iterator<T> it = members.iterator();
        while (it.hasNext()) {
            if (((PoolMember) it.next()).getModel() == model) {
                return true;
            }
        }
        return false;
    }

    @Override // com.wangzan101.mika.core.model.ChatModel
    public Object complete(String str, List<Message> list, List<ToolSpec> list2, Continuation<? super ModelReply> continuation) {
        return attempt(str, list, list2, null, continuation);
    }

    @Override // com.wangzan101.mika.core.model.StreamingChatModel
    public Object completeStreaming(String str, List<Message> list, List<ToolSpec> list2, Function1<? super String, Unit> function1, Continuation<? super ModelReply> continuation) {
        return attempt(str, list, list2, function1, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(11:19|(3:156|20|21)|142|41|42|154|86|87|158|88|89) */
    /* JADX WARN: Can't wrap try/catch for region: R(14:12|(3:140|13|14)|144|61|(7:136|63|(6:66|148|67|(2:69|162)(1:163)|70|64)|161|71|(1:73)(1:74)|(1:76))(1:83)|128|84|85|154|86|87|158|88|89) */
    /* JADX WARN: Can't wrap try/catch for region: R(15:31|(7:132|33|(5:35|36|152|37|(1:39)(10:40|142|41|42|154|86|87|158|88|89))|112|(1:114)|115|(2:117|164)(1:120))|50|146|51|52|130|53|54|134|55|56|150|57|(1:59)(13:60|144|61|(7:136|63|(6:66|148|67|(2:69|162)(1:163)|70|64)|161|71|(1:73)(1:74)|(1:76))(1:83)|128|84|85|154|86|87|158|88|89)) */
    /* JADX WARN: Can't wrap try/catch for region: R(16:12|140|13|14|144|61|(7:136|63|(6:66|148|67|(2:69|162)(1:163)|70|64)|161|71|(1:73)(1:74)|(1:76))(1:83)|128|84|85|154|86|87|158|88|89) */
    /* JADX WARN: Can't wrap try/catch for region: R(5:35|36|152|37|(1:39)(10:40|142|41|42|154|86|87|158|88|89)) */
    /* JADX WARN: Can't wrap try/catch for region: R(6:66|148|67|(2:69|162)(1:163)|70|64) */
    /* JADX WARN: Can't wrap try/catch for region: R(7:132|33|(5:35|36|152|37|(1:39)(10:40|142|41|42|154|86|87|158|88|89))|112|(1:114)|115|(2:117|164)(1:120)) */
    /* JADX WARN: Can't wrap try/catch for region: R(7:136|63|(6:66|148|67|(2:69|162)(1:163)|70|64)|161|71|(1:73)(1:74)|(1:76)) */
    /* JADX WARN: Code duplicated, block: B:114:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:117:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:120:0x02d8 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:122:0x02da  */
    /* JADX WARN: Code duplicated, block: B:124:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:132:0x0100 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x01cb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:163:0x01f1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:165:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:35:0x0108 A[Catch: CancellationException -> 0x00b7, Exception -> 0x016c, TRY_LEAVE, TryCatch #2 {Exception -> 0x016c, blocks: (B:33:0x0100, B:35:0x0108), top: B:132:0x0100 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0141 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x0142  */
    /* JADX WARN: Code duplicated, block: B:59:0x01b8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:60:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:66:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:69:0x01ee A[Catch: CancellationException -> 0x00b7, Exception -> 0x0228, TryCatch #5 {CancellationException -> 0x00b7, blocks: (B:13:0x0051, B:61:0x01c6, B:63:0x01cb, B:64:0x01dc, B:67:0x01e4, B:69:0x01ee, B:33:0x0100, B:35:0x0108, B:37:0x013b, B:41:0x014e, B:86:0x0248, B:88:0x025d, B:51:0x0191, B:53:0x01a3, B:55:0x01a9, B:57:0x01ad, B:71:0x01f6, B:76:0x0224, B:84:0x023c, B:20:0x009a), top: B:138:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0220  */
    /* JADX WARN: Code duplicated, block: B:74:0x0221  */
    /* JADX WARN: Code duplicated, block: B:76:0x0224 A[Catch: CancellationException -> 0x00b7, Exception -> 0x0228, TRY_LEAVE, TryCatch #5 {CancellationException -> 0x00b7, blocks: (B:13:0x0051, B:61:0x01c6, B:63:0x01cb, B:64:0x01dc, B:67:0x01e4, B:69:0x01ee, B:33:0x0100, B:35:0x0108, B:37:0x013b, B:41:0x014e, B:86:0x0248, B:88:0x025d, B:51:0x0191, B:53:0x01a3, B:55:0x01a9, B:57:0x01ad, B:71:0x01f6, B:76:0x0224, B:84:0x023c, B:20:0x009a), top: B:138:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:83:0x023a  */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x027e, code lost:
    
        r14 = r11;
        r1 = r0;
        r0 = r12;
        r12 = r30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0286, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0287, code lost:
    
        r12 = r30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x028a, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x028b, code lost:
    
        r12 = r30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x028e, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0292, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0293, code lost:
    
        r8 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0297, code lost:
    
        r9 = r32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x029b, code lost:
    
        r13 = r14;
        r14 = r11;
        r1 = r0;
        r0 = r8;
        r8 = r6;
        r6 = r4;
        r4 = r9;
        r9 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x02a3, code lost:
    
        r13 = r14;
        r14 = r11;
        r1 = r0;
        r0 = r8;
        r8 = r6;
        r6 = r4;
        r4 = r9;
        r9 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x02a3, code lost:
    
        r9 = r8;
        r14 = r11;
        r6 = r4;
        r4 = r32;
        r1 = r0;
        r0 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0154, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0155, code lost:
    
        r1 = r0;
        r0 = r12;
        r5 = r15;
        r12 = r30;
        r15 = r13;
        r13 = r14;
        r14 = r11;
        r28 = r7;
        r7 = r2;
        r2 = r8;
        r8 = r6;
        r6 = r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0166, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0167, code lost:
    
        r12 = r30;
        r8 = r6;
        r13 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x016c, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x016d, code lost:
    
        r18 = r5;
        r5 = r12;
        r32 = r14;
        r12 = r30;
        r8 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x017b, code lost:
    
        r9 = r8;
        r14 = r11;
        r6 = r4;
        r4 = r32;
        r1 = r0;
        r0 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0228, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x022a, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x022b, code lost:
    
        r31 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x022d, code lost:
    
        r1 = r0;
        r2 = r7;
        r0 = r12;
        r5 = r15;
        r12 = r30;
        r7 = r31;
        r15 = r13;
        r13 = r14;
        r14 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0261, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0263, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0266, code lost:
    
        r2 = r8;
        r5 = r15;
        r8 = r6;
        r6 = r7;
        r15 = r13;
        r13 = r14;
        r7 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x026f, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0273, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0274, code lost:
    
        r31 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0278, code lost:
    
        r2 = r7;
        r5 = r15;
        r7 = r31;
        r15 = r13;
        r13 = r14;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x0150 -> B:154:0x0248). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x0155 -> B:112:0x02a3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x01b9 -> B:144:0x01c6). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object attempt(java.lang.String r31, java.util.List<com.wangzan101.mika.core.model.Message> r32, java.util.List<com.wangzan101.mika.core.model.ToolSpec> r33, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r34, kotlin.coroutines.Continuation<? super com.wangzan101.mika.core.model.ModelReply> r35) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 762
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.agent.GroupPool.attempt(java.lang.String, java.util.List, java.util.List, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence attempt$lambda$27$lambda$25(Part.Text it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    private final ModelNeed needOf(String system, List<Message> messages, List<ToolSpec> tools) {
        int i;
        Iterator<T> it = messages.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            List<Part> parts = ((Message) it.next()).getParts();
            if ((parts instanceof Collection) && parts.isEmpty()) {
                i = 0;
            } else {
                Iterator<T> it2 = parts.iterator();
                i = 0;
                while (it2.hasNext()) {
                    if ((((Part) it2.next()) instanceof Part.Image) && (i = i + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            i2 += i;
        }
        int iOf = TokenEstimate.INSTANCE.of(system);
        int iOf2 = 0;
        for (ToolSpec toolSpec : tools) {
            iOf2 += TokenEstimate.INSTANCE.of(toolSpec.getName() + toolSpec.getDescription() + toolSpec.getParametersJsonSchema());
        }
        return new ModelNeed(!tools.isEmpty(), i2 > 0, i2, TokenEstimate.INSTANCE.of(messages) + iOf + iOf2);
    }

    private final String unavailableReason(ModelNeed need) {
        if (getMembers().isEmpty()) {
            return "组里没有成员";
        }
        if (need.getToolCalls()) {
            List<PoolMember> members = getMembers();
            if (!(members instanceof Collection) || !members.isEmpty()) {
                Iterator<T> it = members.iterator();
                while (it.hasNext()) {
                    if (((PoolMember) it.next()).getModel().getCapabilities().getToolCalls()) {
                    }
                }
            }
            return "没有支持工具调用的成员";
        }
        if (need.getVision()) {
            List<PoolMember> members2 = getMembers();
            if (!(members2 instanceof Collection) || !members2.isEmpty()) {
                Iterator<T> it2 = members2.iterator();
                while (it2.hasNext()) {
                    if (((PoolMember) it2.next()).getModel().getCapabilities().getVision()) {
                    }
                }
            }
            return "没有能看图的成员";
        }
        List<PoolMember> members3 = getMembers();
        if (!(members3 instanceof Collection) || !members3.isEmpty()) {
            Iterator<T> it3 = members3.iterator();
            while (it3.hasNext()) {
                if (this.health.available(((PoolMember) it3.next()).getKey())) {
                    return "成员上下文窗口不够";
                }
            }
        }
        return "成员都在冷却";
    }
}

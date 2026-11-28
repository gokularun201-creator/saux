package com.wangzan101.mika.task;

import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.location.LocationRequestCompat;
import androidx.exifinterface.media.ExifInterface;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.agent.LearnGate;
import com.wangzan101.mika.core.agent.RunOutcome;
import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.core.general.NoticesReadKt;
import com.wangzan101.mika.core.learn.knowledge.AppKnowledgeDraftStore;
import com.wangzan101.mika.core.learn.knowledge.AppKnowledgeDrafter;
import com.wangzan101.mika.core.learn.knowledge.FrontMatter;
import com.wangzan101.mika.core.learn.knowledge.GuideCatalog;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.learn.memory.Change;
import com.wangzan101.mika.core.learn.memory.MemoryExtractor;
import com.wangzan101.mika.core.learn.memory.MemoryItem;
import com.wangzan101.mika.core.learn.memory.MemorySource;
import com.wangzan101.mika.core.learn.memory.MemoryStore;
import com.wangzan101.mika.core.learn.skills.DraftResult;
import com.wangzan101.mika.core.learn.skills.Eligibility;
import com.wangzan101.mika.core.learn.skills.PersonalSkill;
import com.wangzan101.mika.core.learn.skills.PersonalSkills;
import com.wangzan101.mika.core.learn.skills.SkillDrafter;
import com.wangzan101.mika.core.learn.skills.SkillFollow;
import com.wangzan101.mika.core.learn.skills.SkillNote;
import com.wangzan101.mika.core.learn.skills.SkillOutcomes;
import com.wangzan101.mika.core.learn.skills.SkillResult;
import com.wangzan101.mika.core.learn.skills.SkillStatus;
import com.wangzan101.mika.core.proactive.ObservedContext;
import com.wangzan101.mika.core.run.RunOrigin;
import com.wangzan101.mika.core.run.record.RunEvent;
import com.wangzan101.mika.core.screen.map.ScreenGraph;
import com.wangzan101.mika.core.screen.map.ScreenMapBuilder;
import com.wangzan101.mika.core.screen.map.ScreenMapGrower;
import com.wangzan101.mika.core.screen.map.ScreenMapStore;
import com.wangzan101.mika.core.screen.observation.Place;
import com.wangzan101.mika.core.screen.observation.PlaceKind;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.memory.RunNotes;
import com.wangzan101.mika.settings.MemorySwitches;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: compiled from: RunLearning.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 =2\u00020\u0001:\u0001=B\u0099\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\u001e\b\u0002\u0010\u0013\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0014\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\u0016\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0086@¢\u0006\u0002\u0010$J@\u0010%\u001a\b\u0012\u0004\u0012\u00020'0&2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00100)2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020+0&2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/H\u0082@¢\u0006\u0002\u00100J4\u00101\u001a\u0004\u0018\u00010'2\u0006\u0010\"\u001a\u00020#2\f\u00102\u001a\b\u0012\u0004\u0012\u0002030&2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00100&H\u0082@¢\u0006\u0002\u00104J*\u00105\u001a\b\u0012\u0004\u0012\u00020'0&2\u0006\u0010\"\u001a\u00020#2\f\u00102\u001a\b\u0012\u0004\u0012\u0002030&H\u0082@¢\u0006\u0002\u00106J:\u00107\u001a\u0002H8\"\u0004\b\u0000\u001082\u0006\u00109\u001a\u0002H82\u001c\u0010:\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H80\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0014H\u0082@¢\u0006\u0002\u0010;J$\u0010<\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020#2\f\u00102\u001a\b\u0012\u0004\u0012\u0002030&H\u0082@¢\u0006\u0002\u00106R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u0013\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0014X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001fR\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006>"}, d2 = {"Lcom/wangzan101/mika/task/RunLearning;", "", "switches", "Lcom/wangzan101/mika/settings/MemorySwitches;", "store", "Lcom/wangzan101/mika/core/learn/memory/MemoryStore;", "skills", "Lcom/wangzan101/mika/core/learn/skills/PersonalSkills;", "catalog", "Lcom/wangzan101/mika/core/learn/knowledge/GuideCatalog;", "extractor", "Lcom/wangzan101/mika/core/learn/memory/MemoryExtractor;", "drafter", "Lcom/wangzan101/mika/core/learn/skills/SkillDrafter;", "ids", "Lkotlin/Function0;", "", "autoApprove", "", "yieldToForeground", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "appDrafter", "Lcom/wangzan101/mika/core/learn/knowledge/AppKnowledgeDrafter;", "appDrafts", "Lcom/wangzan101/mika/core/learn/knowledge/AppKnowledgeDraftStore;", "screenMaps", "Lcom/wangzan101/mika/core/screen/map/ScreenMapStore;", "<init>", "(Lcom/wangzan101/mika/settings/MemorySwitches;Lcom/wangzan101/mika/core/learn/memory/MemoryStore;Lcom/wangzan101/mika/core/learn/skills/PersonalSkills;Lcom/wangzan101/mika/core/learn/knowledge/GuideCatalog;Lcom/wangzan101/mika/core/learn/memory/MemoryExtractor;Lcom/wangzan101/mika/core/learn/skills/SkillDrafter;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function1;Lcom/wangzan101/mika/core/learn/knowledge/AppKnowledgeDrafter;Lcom/wangzan101/mika/core/learn/knowledge/AppKnowledgeDraftStore;Lcom/wangzan101/mika/core/screen/map/ScreenMapStore;)V", "Lkotlin/jvm/functions/Function1;", "learn", "Lcom/wangzan101/mika/memory/RunNotes;", "a", "Lcom/wangzan101/mika/task/RunAftermath;", "(Lcom/wangzan101/mika/task/RunAftermath;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recordOutcomes", "", "Lcom/wangzan101/mika/core/learn/skills/SkillNote;", "followed", "", "used", "Lcom/wangzan101/mika/core/run/record/RunEvent$SkillUsed;", "end", "Lcom/wangzan101/mika/core/agent/TaskState;", "outcome", "Lcom/wangzan101/mika/core/agent/RunOutcome;", "(Ljava/util/Set;Ljava/util/List;Lcom/wangzan101/mika/core/agent/TaskState;Lcom/wangzan101/mika/core/agent/RunOutcome;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "draft", "events", "Lcom/wangzan101/mika/core/run/record/RunEvent;", "(Lcom/wangzan101/mika/task/RunAftermath;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "draftApps", "(Lcom/wangzan101/mika/task/RunAftermath;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "guarded", ExifInterface.GPS_DIRECTION_TRUE, "fallback", "block", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "growGraphs", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RunLearning {
    private final AppKnowledgeDrafter appDrafter;
    private final AppKnowledgeDraftStore appDrafts;
    private final boolean autoApprove;
    private final GuideCatalog catalog;
    private final SkillDrafter drafter;
    private final MemoryExtractor extractor;
    private final Function0<String> ids;
    private final ScreenMapStore screenMaps;
    private final PersonalSkills skills;
    private final MemoryStore store;
    private final MemorySwitches switches;
    private final Function1<Continuation<? super Unit>, Object> yieldToForeground;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: RunLearning.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SkillStatus.values().length];
            try {
                iArr[SkillStatus.suspended.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SkillStatus.active.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.RunLearning$draft$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RunLearning.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.RunLearning", f = "RunLearning.kt", i = {1, 1}, l = {171, 178, 180}, m = "draft", n = {"draft", "id"}, s = {"L$0", "L$1"})
    static final class C17071 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C17071(Continuation<? super C17071> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RunLearning.this.draft(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.RunLearning$draftApps$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RunLearning.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.RunLearning", f = "RunLearning.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3}, l = {196, 197, 198, 202}, m = "draftApps", n = {"events", "drafter", "drafts", "knowledge", "run", "destination$iv$iv", KnowledgeIndex.APP, "events", "drafter", "drafts", "knowledge", "run", "destination$iv$iv", KnowledgeIndex.APP, "events", "drafter", "drafts", "knowledge", "run", "destination$iv$iv", KnowledgeIndex.APP, "events", "drafter", "drafts", "knowledge", "run", "destination$iv$iv", KnowledgeIndex.APP, "draft"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "L$8"})
    static final class C17081 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        int label;
        /* synthetic */ Object result;

        C17081(Continuation<? super C17081> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RunLearning.this.draftApps(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.RunLearning$guarded$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RunLearning.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.RunLearning", f = "RunLearning.kt", i = {0}, l = {209}, m = "guarded", n = {"fallback"}, s = {"L$0"})
    static final class C17091<T> extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C17091(Continuation<? super C17091> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RunLearning.this.guarded(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.RunLearning$learn$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RunLearning.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.RunLearning", f = "RunLearning.kt", i = {0, 1, 2, 2, 3, 3, 3, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 7, 7, 7}, l = {102, 103, LocationRequestCompat.QUALITY_LOW_POWER, AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, 112, WebSocketProtocol.PAYLOAD_SHORT, 136, 138}, m = "learn", n = {"a", "a", "a", "events", "a", "events", "followed", "a", "events", "followed", "skillNotes", "trial", "a", "events", "followed", "skillNotes", "changes", "learnable", "a", "events", "skillNotes", "changes", "a", "skillNotes", "changes"}, s = {"L$0", "L$0", "L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2"})
    static final class C17101 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C17101(Continuation<? super C17101> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RunLearning.this.learn(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.RunLearning$recordOutcomes$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RunLearning.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.RunLearning", f = "RunLearning.kt", i = {0, 0, 0, 0}, l = {151}, m = "recordOutcomes", n = {"result", "destination$iv$iv", "name", "uses"}, s = {"L$0", "L$1", "L$3", "L$4"})
    static final class C17121 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C17121(Continuation<? super C17121> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RunLearning.this.recordOutcomes(null, null, null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RunLearning(MemorySwitches switches, MemoryStore memoryStore, PersonalSkills skills, GuideCatalog catalog, MemoryExtractor memoryExtractor, SkillDrafter skillDrafter, Function0<String> ids, boolean z, Function1<? super Continuation<? super Unit>, ? extends Object> yieldToForeground, AppKnowledgeDrafter appKnowledgeDrafter, AppKnowledgeDraftStore appKnowledgeDraftStore, ScreenMapStore screenMapStore) {
        Intrinsics.checkNotNullParameter(switches, "switches");
        Intrinsics.checkNotNullParameter(skills, "skills");
        Intrinsics.checkNotNullParameter(catalog, "catalog");
        Intrinsics.checkNotNullParameter(ids, "ids");
        Intrinsics.checkNotNullParameter(yieldToForeground, "yieldToForeground");
        this.switches = switches;
        this.store = memoryStore;
        this.skills = skills;
        this.catalog = catalog;
        this.extractor = memoryExtractor;
        this.drafter = skillDrafter;
        this.ids = ids;
        this.autoApprove = z;
        this.yieldToForeground = yieldToForeground;
        this.appDrafter = appKnowledgeDrafter;
        this.appDrafts = appKnowledgeDraftStore;
        this.screenMaps = screenMapStore;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.RunLearning$1, reason: invalid class name */
    /* JADX INFO: compiled from: RunLearning.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.RunLearning$1", f = "RunLearning.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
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

    public /* synthetic */ RunLearning(MemorySwitches memorySwitches, MemoryStore memoryStore, PersonalSkills personalSkills, GuideCatalog guideCatalog, MemoryExtractor memoryExtractor, SkillDrafter skillDrafter, Function0 function0, boolean z, Function1 function1, AppKnowledgeDrafter appKnowledgeDrafter, AppKnowledgeDraftStore appKnowledgeDraftStore, ScreenMapStore screenMapStore, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(memorySwitches, memoryStore, personalSkills, guideCatalog, memoryExtractor, skillDrafter, function0, (i & 128) != 0 ? false : z, (i & 256) != 0 ? new AnonymousClass1(null) : function1, (i & 512) != 0 ? null : appKnowledgeDrafter, (i & 1024) != 0 ? null : appKnowledgeDraftStore, (i & 2048) != 0 ? null : screenMapStore);
    }

    /* JADX WARN: Code duplicated, block: B:104:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:106:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:110:0x0307  */
    /* JADX WARN: Code duplicated, block: B:113:0x0311  */
    /* JADX WARN: Code duplicated, block: B:116:0x031b  */
    /* JADX WARN: Code duplicated, block: B:122:0x033f  */
    /* JADX WARN: Code duplicated, block: B:127:0x0353  */
    /* JADX WARN: Code duplicated, block: B:130:0x035d  */
    /* JADX WARN: Code duplicated, block: B:133:0x0367  */
    /* JADX WARN: Code duplicated, block: B:138:0x0380 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:157:0x0410  */
    /* JADX WARN: Code duplicated, block: B:165:0x0442  */
    /* JADX WARN: Code duplicated, block: B:169:0x0453  */
    /* JADX WARN: Code duplicated, block: B:171:0x046d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:172:0x046e  */
    /* JADX WARN: Code duplicated, block: B:174:0x047c  */
    /* JADX WARN: Code duplicated, block: B:177:0x0489  */
    /* JADX WARN: Code duplicated, block: B:181:0x0238 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:? A[LOOP:0: B:65:0x0210->B:183:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:186:0x0286 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:189:0x02fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:191:0x0347 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:193:0x0339 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:195:0x037c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:196:0x0379 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:197:? A[LOOP:4: B:131:0x0361->B:197:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:198:0x032e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:199:0x0379 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:200:? A[LOOP:5: B:114:0x0315->B:200:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:201:0x02d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:202:0x02d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:203:? A[LOOP:6: B:91:0x02a3->B:203:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:205:0x019e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:207:0x0190 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:210:0x01ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:212:0x01b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:216:0x012d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:218:0x011f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x00fe A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x010e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x010f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0125  */
    /* JADX WARN: Code duplicated, block: B:38:0x0162 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x0163  */
    /* JADX WARN: Code duplicated, block: B:42:0x017c  */
    /* JADX WARN: Code duplicated, block: B:45:0x0181  */
    /* JADX WARN: Code duplicated, block: B:49:0x0196  */
    /* JADX WARN: Code duplicated, block: B:55:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:61:0x01e9 A[LOOP:9: B:59:0x01e3->B:61:0x01e9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:64:0x0201  */
    /* JADX WARN: Code duplicated, block: B:67:0x0216  */
    /* JADX WARN: Code duplicated, block: B:71:0x023f  */
    /* JADX WARN: Code duplicated, block: B:74:0x025a  */
    /* JADX WARN: Code duplicated, block: B:77:0x0264  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:81:0x027b  */
    /* JADX WARN: Code duplicated, block: B:83:0x0283  */
    /* JADX WARN: Code duplicated, block: B:87:0x0290  */
    /* JADX WARN: Code duplicated, block: B:90:0x029f  */
    /* JADX WARN: Code duplicated, block: B:93:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:95:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:96:0x02ce  */
    public final Object learn(RunAftermath runAftermath, Continuation<? super RunNotes> continuation) {
        C17101 c17101;
        RunAftermath runAftermath2;
        List<? extends RunEvent> list;
        List<? extends RunEvent> list2;
        RunAftermath runAftermath3;
        ArrayList arrayList;
        Set<String> setFollowed;
        List<? extends RunEvent> list3;
        RunAftermath runAftermath4;
        Set<String> set;
        List mutableList;
        SkillResult skillResultResultOf;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        Iterator it;
        List listDistinct;
        List list4;
        Set<String> set2;
        List<? extends RunEvent> list5;
        RunAftermath runAftermath5;
        RunAftermath runAftermath6;
        List list6;
        Set<String> set3;
        Iterator it2;
        List<? extends RunEvent> list7;
        SkillResult skillResult;
        List<? extends Change> mutableList2;
        int i;
        List<? extends RunEvent> list8;
        ArrayList arrayList5;
        ArrayList arrayList6;
        Iterator it3;
        boolean z;
        boolean z2;
        boolean z3;
        Set of;
        Place place;
        PlaceKind kind;
        ArrayList arrayList7;
        Iterator it4;
        ArrayList arrayList8;
        Iterator it5;
        boolean z4;
        int i2;
        List<? extends Change> list9;
        RunLearning runLearning;
        Object obj;
        RunAftermath runAftermath7;
        List<? extends Change> list10;
        Collection collection;
        List<? extends RunEvent> list11;
        RunAftermath runAftermath8;
        ArrayList arrayList9;
        ArrayList arrayList10;
        Iterator it6;
        Object next;
        RunLearning$learn$2$1 runLearning$learn$2$1;
        List<? extends RunEvent> list12;
        List list13;
        List list14;
        List list15;
        Object objDraftApps;
        RunAftermath runAftermath9;
        Collection collection2;
        SkillNote skillNote;
        String runId;
        if (continuation instanceof C17101) {
            c17101 = (C17101) continuation;
            if ((c17101.label & Integer.MIN_VALUE) != 0) {
                c17101.label -= Integer.MIN_VALUE;
            } else {
                c17101 = new C17101(continuation);
            }
        } else {
            c17101 = new C17101(continuation);
        }
        C17101 c17102 = c17101;
        Object objGuarded = c17102.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c17102.label) {
            case 0:
                ResultKt.throwOnFailure(objGuarded);
                Function1<Continuation<? super Unit>, Object> function1 = this.yieldToForeground;
                runAftermath2 = runAftermath;
                c17102.L$0 = runAftermath2;
                c17102.label = 1;
                if (function1.invoke(c17102) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                List listEmptyList = CollectionsKt.emptyList();
                RunLearning$learn$events$1 runLearning$learn$events$1 = new RunLearning$learn$events$1(runAftermath2, null);
                c17102.L$0 = runAftermath2;
                c17102.label = 2;
                objGuarded = guarded(listEmptyList, runLearning$learn$events$1, c17102);
                if (objGuarded == coroutine_suspended) {
                    return coroutine_suspended;
                }
                list = (List) objGuarded;
                c17102.L$0 = runAftermath2;
                c17102.L$1 = list;
                c17102.label = 3;
                if (growGraphs(runAftermath2, list, c17102) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                list2 = list;
                runAftermath3 = runAftermath2;
                arrayList = new ArrayList();
                for (Object obj2 : list2) {
                    if (obj2 instanceof RunEvent.SkillUsed) {
                        arrayList.add(obj2);
                    }
                }
                ArrayList arrayList11 = arrayList;
                setFollowed = SkillFollow.INSTANCE.followed(list2, arrayList11, runAftermath3.getTools(), new RunLearning$learn$followed$1(this.catalog));
                TaskState end = runAftermath3.getEnd();
                RunOutcome outcome = runAftermath3.getOutcome();
                c17102.L$0 = runAftermath3;
                c17102.L$1 = list2;
                c17102.L$2 = setFollowed;
                c17102.label = 4;
                objGuarded = recordOutcomes(setFollowed, arrayList11, end, outcome, c17102);
                if (objGuarded == coroutine_suspended) {
                    return coroutine_suspended;
                }
                list3 = list2;
                runAftermath4 = runAftermath3;
                set = setFollowed;
                mutableList = CollectionsKt.toMutableList((Collection) objGuarded);
                skillResultResultOf = SkillOutcomes.INSTANCE.resultOf(runAftermath4.getEnd(), runAftermath4.getOutcome());
                if (skillResultResultOf != null || skillResultResultOf == SkillResult.unreviewed) {
                    skillResultResultOf = null;
                }
                arrayList2 = new ArrayList();
                for (Object obj3 : list3) {
                    if (obj3 instanceof RunEvent.State) {
                        arrayList2.add(obj3);
                    }
                }
                arrayList3 = new ArrayList();
                for (Object obj4 : arrayList2) {
                    if (Intrinsics.areEqual(((RunEvent.State) obj4).getName(), "knowledge_trial_used")) {
                        arrayList3.add(obj4);
                    }
                }
                ArrayList arrayList12 = arrayList3;
                arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList12, 10));
                it = arrayList12.iterator();
                while (it.hasNext()) {
                    arrayList4.add(((RunEvent.State) it.next()).getDetail());
                }
                listDistinct = CollectionsKt.distinct(arrayList4);
                if (skillResultResultOf != null) {
                    runAftermath6 = runAftermath4;
                    list6 = mutableList;
                    SkillResult skillResult2 = skillResultResultOf;
                    set3 = set;
                    it2 = listDistinct.iterator();
                    list7 = list3;
                    skillResult = skillResult2;
                    while (it2.hasNext()) {
                        runLearning$learn$2$1 = new RunLearning$learn$2$1(this, (String) it2.next(), skillResult, null);
                        c17102.L$0 = runAftermath6;
                        c17102.L$1 = list7;
                        c17102.L$2 = set3;
                        c17102.L$3 = list6;
                        c17102.L$4 = skillResult;
                        c17102.L$5 = it2;
                        c17102.label = 5;
                        if (guarded(null, runLearning$learn$2$1, c17102) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    set2 = set3;
                    list5 = list7;
                    runAftermath5 = runAftermath6;
                    list4 = list6;
                } else {
                    list4 = mutableList;
                    set2 = set;
                    list5 = list3;
                    runAftermath5 = runAftermath4;
                }
                mutableList2 = CollectionsKt.toMutableList((Collection) runAftermath5.getSaved());
                MemoryStore memoryStore = this.store;
                MemoryExtractor memoryExtractor = this.extractor;
                if (runAftermath5.getOrigin() == RunOrigin.Ui || !(runAftermath5.getEnd() instanceof TaskState.Succeeded)) {
                    i = 0;
                } else {
                    i = 1;
                }
                list8 = list5;
                arrayList5 = new ArrayList();
                for (Object obj5 : list8) {
                    if (obj5 instanceof RunEvent.Observed) {
                        arrayList5.add(obj5);
                    }
                }
                arrayList6 = arrayList5;
                if ((arrayList6 instanceof Collection) || !arrayList6.isEmpty()) {
                    it3 = arrayList6.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            RunEvent.Observed observed = (RunEvent.Observed) it3.next();
                            z2 = false;
                            z = true;
                            of = SetsKt.setOf((Object[]) new PlaceKind[]{PlaceKind.Site, PlaceKind.Page});
                            place = observed.getPlace();
                            if (place != null) {
                                kind = place.getKind();
                            } else {
                                kind = null;
                            }
                            if (CollectionsKt.contains(of, kind)) {
                                z3 = true;
                            }
                        } else {
                            z = true;
                            z2 = false;
                            z3 = false;
                        }
                    }
                } else {
                    z3 = false;
                    z = true;
                    z2 = false;
                }
                arrayList7 = new ArrayList();
                it4 = list8.iterator();
                while (it4.hasNext()) {
                    next = it4.next();
                    Iterator it7 = it4;
                    if (next instanceof RunEvent.Activity) {
                        arrayList7.add(next);
                    }
                    it4 = it7;
                }
                arrayList8 = arrayList7;
                if ((arrayList8 instanceof Collection) || !arrayList8.isEmpty()) {
                    it5 = arrayList8.iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            arrayList9 = new ArrayList();
                            for (Object obj6 : list8) {
                                if (obj6 instanceof RunEvent.State) {
                                    arrayList9.add(obj6);
                                }
                            }
                            arrayList10 = arrayList9;
                            if ((arrayList10 instanceof Collection) || !arrayList10.isEmpty()) {
                                it6 = arrayList10.iterator();
                                while (true) {
                                    if (it6.hasNext()) {
                                        if (Intrinsics.areEqual(((RunEvent.State) it6.next()).getName(), ObservedContext.RUN_STATE)) {
                                        }
                                    }
                                }
                            }
                            z4 = z2;
                        } else if (Intrinsics.areEqual(((RunEvent.Activity) it5.next()).getLabel(), NoticesReadKt.NOTICES_READ)) {
                        }
                        z4 = z;
                    }
                } else {
                    arrayList9 = new ArrayList();
                    while (r0.hasNext()) {
                        if (obj6 instanceof RunEvent.State) {
                            arrayList9.add(obj6);
                        }
                    }
                    arrayList10 = arrayList9;
                    if (arrayList10 instanceof Collection) {
                        it6 = arrayList10.iterator();
                        while (true) {
                            if (it6.hasNext()) {
                                if (Intrinsics.areEqual(((RunEvent.State) it6.next()).getName(), ObservedContext.RUN_STATE)) {
                                    z4 = z;
                                }
                            }
                        }
                    } else {
                        it6 = arrayList10.iterator();
                        while (true) {
                            if (it6.hasNext()) {
                                if (Intrinsics.areEqual(((RunEvent.State) it6.next()).getName(), ObservedContext.RUN_STATE)) {
                                    z4 = z;
                                }
                            }
                        }
                    }
                    z4 = z2;
                }
                if (i != 0 || z3 || z4 || runAftermath5.getNoticeTainted() || runAftermath5.getRunId() == null || memoryStore == null || memoryExtractor == null || !this.switches.getAutoRemember() || runAftermath5.getUtterances().isEmpty()) {
                    i2 = i;
                    list9 = mutableList2;
                    runLearning = this;
                    obj = coroutine_suspended;
                    runAftermath7 = runAftermath5;
                    c17102 = c17102;
                } else {
                    long jLongValue = memoryStore.getClock().invoke().longValue();
                    List<? extends Change> list16 = mutableList2;
                    List listEmptyList2 = CollectionsKt.emptyList();
                    RunAftermath runAftermath10 = runAftermath5;
                    C17113 c17113 = new C17113(memoryExtractor, runAftermath5, memoryStore, jLongValue, null);
                    c17102.L$0 = runAftermath10;
                    c17102.L$1 = list5;
                    c17102.L$2 = set2;
                    c17102.L$3 = list4;
                    c17102.L$4 = mutableList2;
                    c17102.L$5 = list16;
                    i2 = i;
                    c17102.I$0 = i2;
                    c17102.label = 6;
                    runLearning = this;
                    objGuarded = runLearning.guarded(listEmptyList2, c17113, c17102);
                    obj = coroutine_suspended;
                    if (objGuarded == obj) {
                        return obj;
                    }
                    list10 = mutableList2;
                    collection = list16;
                    c17102 = c17102;
                    list11 = list5;
                    runAftermath8 = runAftermath10;
                    CollectionsKt.addAll(collection, (Iterable) objGuarded);
                    list9 = list10;
                    list5 = list11;
                    runAftermath7 = runAftermath8;
                }
                if (i2 == 0 && LearnGate.INSTANCE.done(runAftermath7.getEnd(), runAftermath7.getOutcome())) {
                    List<String> list17 = CollectionsKt.toList(set2);
                    c17102.L$0 = runAftermath7;
                    c17102.L$1 = list5;
                    c17102.L$2 = list4;
                    c17102.L$3 = list9;
                    c17102.L$4 = null;
                    c17102.L$5 = null;
                    c17102.label = 7;
                    objGuarded = runLearning.draft(runAftermath7, list5, list17, c17102);
                    if (objGuarded == obj) {
                        return obj;
                    }
                    list12 = list5;
                    skillNote = (SkillNote) objGuarded;
                    if (skillNote != null) {
                        Boxing.boxBoolean(list4.add(skillNote));
                    }
                    list5 = list12;
                    list13 = list4;
                    if (runAftermath7.getOrigin() == RunOrigin.Ui) {
                        list15 = list13;
                        c17102.L$0 = runAftermath7;
                        c17102.L$1 = list13;
                        c17102.L$2 = list9;
                        c17102.L$3 = list15;
                        c17102.L$4 = null;
                        c17102.L$5 = null;
                        c17102.label = 8;
                        objDraftApps = runLearning.draftApps(runAftermath7, list5, c17102);
                        if (objDraftApps == obj) {
                            return obj;
                        }
                        runAftermath9 = runAftermath7;
                        collection2 = list15;
                        objGuarded = objDraftApps;
                        CollectionsKt.addAll(collection2, (Iterable) objGuarded);
                        list14 = list13;
                        runAftermath7 = runAftermath9;
                    } else {
                        list14 = list13;
                    }
                } else {
                    list13 = list4;
                    if (runAftermath7.getOrigin() == RunOrigin.Ui) {
                        list15 = list13;
                        c17102.L$0 = runAftermath7;
                        c17102.L$1 = list13;
                        c17102.L$2 = list9;
                        c17102.L$3 = list15;
                        c17102.L$4 = null;
                        c17102.L$5 = null;
                        c17102.label = 8;
                        objDraftApps = runLearning.draftApps(runAftermath7, list5, c17102);
                        if (objDraftApps == obj) {
                            return obj;
                        }
                        runAftermath9 = runAftermath7;
                        collection2 = list15;
                        objGuarded = objDraftApps;
                        CollectionsKt.addAll(collection2, (Iterable) objGuarded);
                        list14 = list13;
                        runAftermath7 = runAftermath9;
                    } else {
                        list14 = list13;
                    }
                }
                String conversationId = runAftermath7.getConversationId();
                runId = runAftermath7.getRunId();
                if (runId == null) {
                    runId = "";
                }
                return new RunNotes(conversationId, runId, MemoryExtractor.INSTANCE.notes(list9), runAftermath7.getUsedMemory(), list14);
            case 1:
                runAftermath2 = (RunAftermath) c17102.L$0;
                ResultKt.throwOnFailure(objGuarded);
                List listEmptyList3 = CollectionsKt.emptyList();
                RunLearning$learn$events$1 runLearning$learn$events$2 = new RunLearning$learn$events$1(runAftermath2, null);
                c17102.L$0 = runAftermath2;
                c17102.label = 2;
                objGuarded = guarded(listEmptyList3, runLearning$learn$events$2, c17102);
                if (objGuarded == coroutine_suspended) {
                    return coroutine_suspended;
                }
                list = (List) objGuarded;
                c17102.L$0 = runAftermath2;
                c17102.L$1 = list;
                c17102.label = 3;
                if (growGraphs(runAftermath2, list, c17102) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                list2 = list;
                runAftermath3 = runAftermath2;
                arrayList = new ArrayList();
                while (r0.hasNext()) {
                    if (obj2 instanceof RunEvent.SkillUsed) {
                        arrayList.add(obj2);
                    }
                }
                ArrayList arrayList13 = arrayList;
                setFollowed = SkillFollow.INSTANCE.followed(list2, arrayList13, runAftermath3.getTools(), new RunLearning$learn$followed$1(this.catalog));
                TaskState end2 = runAftermath3.getEnd();
                RunOutcome outcome2 = runAftermath3.getOutcome();
                c17102.L$0 = runAftermath3;
                c17102.L$1 = list2;
                c17102.L$2 = setFollowed;
                c17102.label = 4;
                objGuarded = recordOutcomes(setFollowed, arrayList13, end2, outcome2, c17102);
                if (objGuarded == coroutine_suspended) {
                    return coroutine_suspended;
                }
                list3 = list2;
                runAftermath4 = runAftermath3;
                set = setFollowed;
                mutableList = CollectionsKt.toMutableList((Collection) objGuarded);
                skillResultResultOf = SkillOutcomes.INSTANCE.resultOf(runAftermath4.getEnd(), runAftermath4.getOutcome());
                if (skillResultResultOf != null) {
                    skillResultResultOf = null;
                } else {
                    skillResultResultOf = null;
                }
                arrayList2 = new ArrayList();
                while (r5.hasNext()) {
                    if (obj3 instanceof RunEvent.State) {
                        arrayList2.add(obj3);
                    }
                }
                arrayList3 = new ArrayList();
                while (r12.hasNext()) {
                    if (Intrinsics.areEqual(((RunEvent.State) obj4).getName(), "knowledge_trial_used")) {
                        arrayList3.add(obj4);
                    }
                }
                ArrayList arrayList14 = arrayList3;
                arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList14, 10));
                it = arrayList14.iterator();
                while (it.hasNext()) {
                    arrayList4.add(((RunEvent.State) it.next()).getDetail());
                }
                listDistinct = CollectionsKt.distinct(arrayList4);
                if (skillResultResultOf != null) {
                    runAftermath6 = runAftermath4;
                    list6 = mutableList;
                    SkillResult skillResult3 = skillResultResultOf;
                    set3 = set;
                    it2 = listDistinct.iterator();
                    list7 = list3;
                    skillResult = skillResult3;
                    while (it2.hasNext()) {
                        runLearning$learn$2$1 = new RunLearning$learn$2$1(this, (String) it2.next(), skillResult, null);
                        c17102.L$0 = runAftermath6;
                        c17102.L$1 = list7;
                        c17102.L$2 = set3;
                        c17102.L$3 = list6;
                        c17102.L$4 = skillResult;
                        c17102.L$5 = it2;
                        c17102.label = 5;
                        if (guarded(null, runLearning$learn$2$1, c17102) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    set2 = set3;
                    list5 = list7;
                    runAftermath5 = runAftermath6;
                    list4 = list6;
                } else {
                    list4 = mutableList;
                    set2 = set;
                    list5 = list3;
                    runAftermath5 = runAftermath4;
                }
                mutableList2 = CollectionsKt.toMutableList((Collection) runAftermath5.getSaved());
                MemoryStore memoryStore2 = this.store;
                MemoryExtractor memoryExtractor2 = this.extractor;
                if (runAftermath5.getOrigin() == RunOrigin.Ui) {
                    i = 0;
                } else {
                    i = 0;
                }
                list8 = list5;
                arrayList5 = new ArrayList();
                while (r16.hasNext()) {
                    if (obj5 instanceof RunEvent.Observed) {
                        arrayList5.add(obj5);
                    }
                }
                arrayList6 = arrayList5;
                if (arrayList6 instanceof Collection) {
                    it3 = arrayList6.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            RunEvent.Observed observed2 = (RunEvent.Observed) it3.next();
                            z2 = false;
                            z = true;
                            of = SetsKt.setOf((Object[]) new PlaceKind[]{PlaceKind.Site, PlaceKind.Page});
                            place = observed2.getPlace();
                            if (place != null) {
                                kind = place.getKind();
                            } else {
                                kind = null;
                            }
                            if (CollectionsKt.contains(of, kind)) {
                                z3 = true;
                            }
                        } else {
                            z = true;
                            z2 = false;
                            z3 = false;
                        }
                    }
                } else {
                    it3 = arrayList6.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            RunEvent.Observed observed3 = (RunEvent.Observed) it3.next();
                            z2 = false;
                            z = true;
                            of = SetsKt.setOf((Object[]) new PlaceKind[]{PlaceKind.Site, PlaceKind.Page});
                            place = observed3.getPlace();
                            if (place != null) {
                                kind = place.getKind();
                            } else {
                                kind = null;
                            }
                            if (CollectionsKt.contains(of, kind)) {
                                z3 = true;
                            }
                        } else {
                            z = true;
                            z2 = false;
                            z3 = false;
                        }
                    }
                }
                arrayList7 = new ArrayList();
                it4 = list8.iterator();
                while (it4.hasNext()) {
                    next = it4.next();
                    Iterator it8 = it4;
                    if (next instanceof RunEvent.Activity) {
                        arrayList7.add(next);
                    }
                    it4 = it8;
                }
                arrayList8 = arrayList7;
                if (arrayList8 instanceof Collection) {
                    it5 = arrayList8.iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            arrayList9 = new ArrayList();
                            while (r0.hasNext()) {
                                if (obj6 instanceof RunEvent.State) {
                                    arrayList9.add(obj6);
                                }
                            }
                            arrayList10 = arrayList9;
                            if (arrayList10 instanceof Collection) {
                                it6 = arrayList10.iterator();
                                while (true) {
                                    if (it6.hasNext()) {
                                        if (Intrinsics.areEqual(((RunEvent.State) it6.next()).getName(), ObservedContext.RUN_STATE)) {
                                        }
                                    }
                                }
                            } else {
                                it6 = arrayList10.iterator();
                                while (true) {
                                    if (it6.hasNext()) {
                                        if (Intrinsics.areEqual(((RunEvent.State) it6.next()).getName(), ObservedContext.RUN_STATE)) {
                                        }
                                    }
                                }
                            }
                            z4 = z2;
                            if (i != 0) {
                            }
                            i2 = i;
                            list9 = mutableList2;
                            runLearning = this;
                            obj = coroutine_suspended;
                            runAftermath7 = runAftermath5;
                            c17102 = c17102;
                            if (i2 == 0) {
                                break;
                            }
                            list13 = list4;
                            if (runAftermath7.getOrigin() == RunOrigin.Ui) {
                                list15 = list13;
                                c17102.L$0 = runAftermath7;
                                c17102.L$1 = list13;
                                c17102.L$2 = list9;
                                c17102.L$3 = list15;
                                c17102.L$4 = null;
                                c17102.L$5 = null;
                                c17102.label = 8;
                                objDraftApps = runLearning.draftApps(runAftermath7, list5, c17102);
                                if (objDraftApps == obj) {
                                    return obj;
                                }
                                runAftermath9 = runAftermath7;
                                collection2 = list15;
                                objGuarded = objDraftApps;
                                CollectionsKt.addAll(collection2, (Iterable) objGuarded);
                                list14 = list13;
                                runAftermath7 = runAftermath9;
                            } else {
                                list14 = list13;
                            }
                            String conversationId2 = runAftermath7.getConversationId();
                            runId = runAftermath7.getRunId();
                            if (runId == null) {
                                runId = "";
                            }
                            return new RunNotes(conversationId2, runId, MemoryExtractor.INSTANCE.notes(list9), runAftermath7.getUsedMemory(), list14);
                        }
                        if (Intrinsics.areEqual(((RunEvent.Activity) it5.next()).getLabel(), NoticesReadKt.NOTICES_READ)) {
                        }
                    }
                } else {
                    it5 = arrayList8.iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            arrayList9 = new ArrayList();
                            while (r0.hasNext()) {
                                if (obj6 instanceof RunEvent.State) {
                                    arrayList9.add(obj6);
                                }
                            }
                            arrayList10 = arrayList9;
                            if (arrayList10 instanceof Collection) {
                                it6 = arrayList10.iterator();
                                while (true) {
                                    if (it6.hasNext()) {
                                        if (Intrinsics.areEqual(((RunEvent.State) it6.next()).getName(), ObservedContext.RUN_STATE)) {
                                        }
                                    }
                                }
                            } else {
                                it6 = arrayList10.iterator();
                                while (true) {
                                    if (it6.hasNext()) {
                                        if (Intrinsics.areEqual(((RunEvent.State) it6.next()).getName(), ObservedContext.RUN_STATE)) {
                                        }
                                    }
                                }
                            }
                            z4 = z2;
                            if (i != 0) {
                            }
                            i2 = i;
                            list9 = mutableList2;
                            runLearning = this;
                            obj = coroutine_suspended;
                            runAftermath7 = runAftermath5;
                            c17102 = c17102;
                            if (i2 == 0) {
                                break;
                            }
                            list13 = list4;
                            if (runAftermath7.getOrigin() == RunOrigin.Ui) {
                                list15 = list13;
                                c17102.L$0 = runAftermath7;
                                c17102.L$1 = list13;
                                c17102.L$2 = list9;
                                c17102.L$3 = list15;
                                c17102.L$4 = null;
                                c17102.L$5 = null;
                                c17102.label = 8;
                                objDraftApps = runLearning.draftApps(runAftermath7, list5, c17102);
                                if (objDraftApps == obj) {
                                    return obj;
                                }
                                runAftermath9 = runAftermath7;
                                collection2 = list15;
                                objGuarded = objDraftApps;
                                CollectionsKt.addAll(collection2, (Iterable) objGuarded);
                                list14 = list13;
                                runAftermath7 = runAftermath9;
                            } else {
                                list14 = list13;
                            }
                            String conversationId3 = runAftermath7.getConversationId();
                            runId = runAftermath7.getRunId();
                            if (runId == null) {
                                runId = "";
                            }
                            return new RunNotes(conversationId3, runId, MemoryExtractor.INSTANCE.notes(list9), runAftermath7.getUsedMemory(), list14);
                        }
                        if (Intrinsics.areEqual(((RunEvent.Activity) it5.next()).getLabel(), NoticesReadKt.NOTICES_READ)) {
                        }
                    }
                }
                z4 = z;
                if (i != 0) {
                }
                i2 = i;
                list9 = mutableList2;
                runLearning = this;
                obj = coroutine_suspended;
                runAftermath7 = runAftermath5;
                c17102 = c17102;
                if (i2 == 0) {
                    break;
                }
                list13 = list4;
                if (runAftermath7.getOrigin() == RunOrigin.Ui) {
                    list15 = list13;
                    c17102.L$0 = runAftermath7;
                    c17102.L$1 = list13;
                    c17102.L$2 = list9;
                    c17102.L$3 = list15;
                    c17102.L$4 = null;
                    c17102.L$5 = null;
                    c17102.label = 8;
                    objDraftApps = runLearning.draftApps(runAftermath7, list5, c17102);
                    if (objDraftApps == obj) {
                        return obj;
                    }
                    runAftermath9 = runAftermath7;
                    collection2 = list15;
                    objGuarded = objDraftApps;
                    CollectionsKt.addAll(collection2, (Iterable) objGuarded);
                    list14 = list13;
                    runAftermath7 = runAftermath9;
                } else {
                    list14 = list13;
                }
                String conversationId4 = runAftermath7.getConversationId();
                runId = runAftermath7.getRunId();
                if (runId == null) {
                    runId = "";
                }
                return new RunNotes(conversationId4, runId, MemoryExtractor.INSTANCE.notes(list9), runAftermath7.getUsedMemory(), list14);
            case 2:
                runAftermath2 = (RunAftermath) c17102.L$0;
                ResultKt.throwOnFailure(objGuarded);
                list = (List) objGuarded;
                c17102.L$0 = runAftermath2;
                c17102.L$1 = list;
                c17102.label = 3;
                if (growGraphs(runAftermath2, list, c17102) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                list2 = list;
                runAftermath3 = runAftermath2;
                arrayList = new ArrayList();
                while (r0.hasNext()) {
                    if (obj2 instanceof RunEvent.SkillUsed) {
                        arrayList.add(obj2);
                    }
                }
                ArrayList arrayList15 = arrayList;
                setFollowed = SkillFollow.INSTANCE.followed(list2, arrayList15, runAftermath3.getTools(), new RunLearning$learn$followed$1(this.catalog));
                TaskState end3 = runAftermath3.getEnd();
                RunOutcome outcome3 = runAftermath3.getOutcome();
                c17102.L$0 = runAftermath3;
                c17102.L$1 = list2;
                c17102.L$2 = setFollowed;
                c17102.label = 4;
                objGuarded = recordOutcomes(setFollowed, arrayList15, end3, outcome3, c17102);
                if (objGuarded == coroutine_suspended) {
                    return coroutine_suspended;
                }
                list3 = list2;
                runAftermath4 = runAftermath3;
                set = setFollowed;
                mutableList = CollectionsKt.toMutableList((Collection) objGuarded);
                skillResultResultOf = SkillOutcomes.INSTANCE.resultOf(runAftermath4.getEnd(), runAftermath4.getOutcome());
                if (skillResultResultOf != null) {
                    skillResultResultOf = null;
                } else {
                    skillResultResultOf = null;
                }
                arrayList2 = new ArrayList();
                while (r5.hasNext()) {
                    if (obj3 instanceof RunEvent.State) {
                        arrayList2.add(obj3);
                    }
                }
                arrayList3 = new ArrayList();
                while (r12.hasNext()) {
                    if (Intrinsics.areEqual(((RunEvent.State) obj4).getName(), "knowledge_trial_used")) {
                        arrayList3.add(obj4);
                    }
                }
                ArrayList arrayList16 = arrayList3;
                arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList16, 10));
                it = arrayList16.iterator();
                while (it.hasNext()) {
                    arrayList4.add(((RunEvent.State) it.next()).getDetail());
                }
                listDistinct = CollectionsKt.distinct(arrayList4);
                if (skillResultResultOf != null) {
                    runAftermath6 = runAftermath4;
                    list6 = mutableList;
                    SkillResult skillResult4 = skillResultResultOf;
                    set3 = set;
                    it2 = listDistinct.iterator();
                    list7 = list3;
                    skillResult = skillResult4;
                    while (it2.hasNext()) {
                        runLearning$learn$2$1 = new RunLearning$learn$2$1(this, (String) it2.next(), skillResult, null);
                        c17102.L$0 = runAftermath6;
                        c17102.L$1 = list7;
                        c17102.L$2 = set3;
                        c17102.L$3 = list6;
                        c17102.L$4 = skillResult;
                        c17102.L$5 = it2;
                        c17102.label = 5;
                        if (guarded(null, runLearning$learn$2$1, c17102) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    set2 = set3;
                    list5 = list7;
                    runAftermath5 = runAftermath6;
                    list4 = list6;
                } else {
                    list4 = mutableList;
                    set2 = set;
                    list5 = list3;
                    runAftermath5 = runAftermath4;
                }
                mutableList2 = CollectionsKt.toMutableList((Collection) runAftermath5.getSaved());
                MemoryStore memoryStore3 = this.store;
                MemoryExtractor memoryExtractor3 = this.extractor;
                if (runAftermath5.getOrigin() == RunOrigin.Ui) {
                    i = 0;
                } else {
                    i = 0;
                }
                list8 = list5;
                arrayList5 = new ArrayList();
                while (r16.hasNext()) {
                    if (obj5 instanceof RunEvent.Observed) {
                        arrayList5.add(obj5);
                    }
                }
                arrayList6 = arrayList5;
                if (arrayList6 instanceof Collection) {
                    it3 = arrayList6.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            RunEvent.Observed observed4 = (RunEvent.Observed) it3.next();
                            z2 = false;
                            z = true;
                            of = SetsKt.setOf((Object[]) new PlaceKind[]{PlaceKind.Site, PlaceKind.Page});
                            place = observed4.getPlace();
                            if (place != null) {
                                kind = place.getKind();
                            } else {
                                kind = null;
                            }
                            if (CollectionsKt.contains(of, kind)) {
                                z3 = true;
                            }
                        } else {
                            z = true;
                            z2 = false;
                            z3 = false;
                        }
                    }
                } else {
                    it3 = arrayList6.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            RunEvent.Observed observed5 = (RunEvent.Observed) it3.next();
                            z2 = false;
                            z = true;
                            of = SetsKt.setOf((Object[]) new PlaceKind[]{PlaceKind.Site, PlaceKind.Page});
                            place = observed5.getPlace();
                            if (place != null) {
                                kind = place.getKind();
                            } else {
                                kind = null;
                            }
                            if (CollectionsKt.contains(of, kind)) {
                                z3 = true;
                            }
                        } else {
                            z = true;
                            z2 = false;
                            z3 = false;
                        }
                    }
                }
                arrayList7 = new ArrayList();
                it4 = list8.iterator();
                while (it4.hasNext()) {
                    next = it4.next();
                    Iterator it9 = it4;
                    if (next instanceof RunEvent.Activity) {
                        arrayList7.add(next);
                    }
                    it4 = it9;
                }
                arrayList8 = arrayList7;
                if (arrayList8 instanceof Collection) {
                    it5 = arrayList8.iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            arrayList9 = new ArrayList();
                            while (r0.hasNext()) {
                                if (obj6 instanceof RunEvent.State) {
                                    arrayList9.add(obj6);
                                }
                            }
                            arrayList10 = arrayList9;
                            if (arrayList10 instanceof Collection) {
                                it6 = arrayList10.iterator();
                                while (true) {
                                    if (it6.hasNext()) {
                                        if (Intrinsics.areEqual(((RunEvent.State) it6.next()).getName(), ObservedContext.RUN_STATE)) {
                                        }
                                    }
                                }
                            } else {
                                it6 = arrayList10.iterator();
                                while (true) {
                                    if (it6.hasNext()) {
                                        if (Intrinsics.areEqual(((RunEvent.State) it6.next()).getName(), ObservedContext.RUN_STATE)) {
                                        }
                                    }
                                }
                            }
                            z4 = z2;
                            if (i != 0) {
                            }
                            i2 = i;
                            list9 = mutableList2;
                            runLearning = this;
                            obj = coroutine_suspended;
                            runAftermath7 = runAftermath5;
                            c17102 = c17102;
                            if (i2 == 0) {
                                break;
                            }
                            list13 = list4;
                            if (runAftermath7.getOrigin() == RunOrigin.Ui) {
                                list15 = list13;
                                c17102.L$0 = runAftermath7;
                                c17102.L$1 = list13;
                                c17102.L$2 = list9;
                                c17102.L$3 = list15;
                                c17102.L$4 = null;
                                c17102.L$5 = null;
                                c17102.label = 8;
                                objDraftApps = runLearning.draftApps(runAftermath7, list5, c17102);
                                if (objDraftApps == obj) {
                                    return obj;
                                }
                                runAftermath9 = runAftermath7;
                                collection2 = list15;
                                objGuarded = objDraftApps;
                                CollectionsKt.addAll(collection2, (Iterable) objGuarded);
                                list14 = list13;
                                runAftermath7 = runAftermath9;
                            } else {
                                list14 = list13;
                            }
                            String conversationId5 = runAftermath7.getConversationId();
                            runId = runAftermath7.getRunId();
                            if (runId == null) {
                                runId = "";
                            }
                            return new RunNotes(conversationId5, runId, MemoryExtractor.INSTANCE.notes(list9), runAftermath7.getUsedMemory(), list14);
                        }
                        if (Intrinsics.areEqual(((RunEvent.Activity) it5.next()).getLabel(), NoticesReadKt.NOTICES_READ)) {
                        }
                    }
                } else {
                    it5 = arrayList8.iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            arrayList9 = new ArrayList();
                            while (r0.hasNext()) {
                                if (obj6 instanceof RunEvent.State) {
                                    arrayList9.add(obj6);
                                }
                            }
                            arrayList10 = arrayList9;
                            if (arrayList10 instanceof Collection) {
                                it6 = arrayList10.iterator();
                                while (true) {
                                    if (it6.hasNext()) {
                                        if (Intrinsics.areEqual(((RunEvent.State) it6.next()).getName(), ObservedContext.RUN_STATE)) {
                                        }
                                    }
                                }
                            } else {
                                it6 = arrayList10.iterator();
                                while (true) {
                                    if (it6.hasNext()) {
                                        if (Intrinsics.areEqual(((RunEvent.State) it6.next()).getName(), ObservedContext.RUN_STATE)) {
                                        }
                                    }
                                }
                            }
                            z4 = z2;
                            if (i != 0) {
                            }
                            i2 = i;
                            list9 = mutableList2;
                            runLearning = this;
                            obj = coroutine_suspended;
                            runAftermath7 = runAftermath5;
                            c17102 = c17102;
                            if (i2 == 0) {
                                break;
                            }
                            list13 = list4;
                            if (runAftermath7.getOrigin() == RunOrigin.Ui) {
                                list15 = list13;
                                c17102.L$0 = runAftermath7;
                                c17102.L$1 = list13;
                                c17102.L$2 = list9;
                                c17102.L$3 = list15;
                                c17102.L$4 = null;
                                c17102.L$5 = null;
                                c17102.label = 8;
                                objDraftApps = runLearning.draftApps(runAftermath7, list5, c17102);
                                if (objDraftApps == obj) {
                                    return obj;
                                }
                                runAftermath9 = runAftermath7;
                                collection2 = list15;
                                objGuarded = objDraftApps;
                                CollectionsKt.addAll(collection2, (Iterable) objGuarded);
                                list14 = list13;
                                runAftermath7 = runAftermath9;
                            } else {
                                list14 = list13;
                            }
                            String conversationId6 = runAftermath7.getConversationId();
                            runId = runAftermath7.getRunId();
                            if (runId == null) {
                                runId = "";
                            }
                            return new RunNotes(conversationId6, runId, MemoryExtractor.INSTANCE.notes(list9), runAftermath7.getUsedMemory(), list14);
                        }
                        if (Intrinsics.areEqual(((RunEvent.Activity) it5.next()).getLabel(), NoticesReadKt.NOTICES_READ)) {
                        }
                    }
                }
                z4 = z;
                if (i != 0) {
                }
                i2 = i;
                list9 = mutableList2;
                runLearning = this;
                obj = coroutine_suspended;
                runAftermath7 = runAftermath5;
                c17102 = c17102;
                if (i2 == 0) {
                    break;
                }
                list13 = list4;
                if (runAftermath7.getOrigin() == RunOrigin.Ui) {
                    list15 = list13;
                    c17102.L$0 = runAftermath7;
                    c17102.L$1 = list13;
                    c17102.L$2 = list9;
                    c17102.L$3 = list15;
                    c17102.L$4 = null;
                    c17102.L$5 = null;
                    c17102.label = 8;
                    objDraftApps = runLearning.draftApps(runAftermath7, list5, c17102);
                    if (objDraftApps == obj) {
                        return obj;
                    }
                    runAftermath9 = runAftermath7;
                    collection2 = list15;
                    objGuarded = objDraftApps;
                    CollectionsKt.addAll(collection2, (Iterable) objGuarded);
                    list14 = list13;
                    runAftermath7 = runAftermath9;
                } else {
                    list14 = list13;
                }
                String conversationId7 = runAftermath7.getConversationId();
                runId = runAftermath7.getRunId();
                if (runId == null) {
                    runId = "";
                }
                return new RunNotes(conversationId7, runId, MemoryExtractor.INSTANCE.notes(list9), runAftermath7.getUsedMemory(), list14);
            case 3:
                List<? extends RunEvent> list18 = (List) c17102.L$1;
                RunAftermath runAftermath11 = (RunAftermath) c17102.L$0;
                ResultKt.throwOnFailure(objGuarded);
                list2 = list18;
                runAftermath3 = runAftermath11;
                arrayList = new ArrayList();
                while (r0.hasNext()) {
                    if (obj2 instanceof RunEvent.SkillUsed) {
                        arrayList.add(obj2);
                    }
                }
                ArrayList arrayList17 = arrayList;
                setFollowed = SkillFollow.INSTANCE.followed(list2, arrayList17, runAftermath3.getTools(), new RunLearning$learn$followed$1(this.catalog));
                TaskState end4 = runAftermath3.getEnd();
                RunOutcome outcome4 = runAftermath3.getOutcome();
                c17102.L$0 = runAftermath3;
                c17102.L$1 = list2;
                c17102.L$2 = setFollowed;
                c17102.label = 4;
                objGuarded = recordOutcomes(setFollowed, arrayList17, end4, outcome4, c17102);
                if (objGuarded == coroutine_suspended) {
                    return coroutine_suspended;
                }
                list3 = list2;
                runAftermath4 = runAftermath3;
                set = setFollowed;
                mutableList = CollectionsKt.toMutableList((Collection) objGuarded);
                skillResultResultOf = SkillOutcomes.INSTANCE.resultOf(runAftermath4.getEnd(), runAftermath4.getOutcome());
                if (skillResultResultOf != null) {
                    skillResultResultOf = null;
                } else {
                    skillResultResultOf = null;
                }
                arrayList2 = new ArrayList();
                while (r5.hasNext()) {
                    if (obj3 instanceof RunEvent.State) {
                        arrayList2.add(obj3);
                    }
                }
                arrayList3 = new ArrayList();
                while (r12.hasNext()) {
                    if (Intrinsics.areEqual(((RunEvent.State) obj4).getName(), "knowledge_trial_used")) {
                        arrayList3.add(obj4);
                    }
                }
                ArrayList arrayList18 = arrayList3;
                arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList18, 10));
                it = arrayList18.iterator();
                while (it.hasNext()) {
                    arrayList4.add(((RunEvent.State) it.next()).getDetail());
                }
                listDistinct = CollectionsKt.distinct(arrayList4);
                if (skillResultResultOf != null) {
                    runAftermath6 = runAftermath4;
                    list6 = mutableList;
                    SkillResult skillResult5 = skillResultResultOf;
                    set3 = set;
                    it2 = listDistinct.iterator();
                    list7 = list3;
                    skillResult = skillResult5;
                    while (it2.hasNext()) {
                        runLearning$learn$2$1 = new RunLearning$learn$2$1(this, (String) it2.next(), skillResult, null);
                        c17102.L$0 = runAftermath6;
                        c17102.L$1 = list7;
                        c17102.L$2 = set3;
                        c17102.L$3 = list6;
                        c17102.L$4 = skillResult;
                        c17102.L$5 = it2;
                        c17102.label = 5;
                        if (guarded(null, runLearning$learn$2$1, c17102) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    set2 = set3;
                    list5 = list7;
                    runAftermath5 = runAftermath6;
                    list4 = list6;
                } else {
                    list4 = mutableList;
                    set2 = set;
                    list5 = list3;
                    runAftermath5 = runAftermath4;
                }
                mutableList2 = CollectionsKt.toMutableList((Collection) runAftermath5.getSaved());
                MemoryStore memoryStore4 = this.store;
                MemoryExtractor memoryExtractor4 = this.extractor;
                if (runAftermath5.getOrigin() == RunOrigin.Ui) {
                    i = 0;
                } else {
                    i = 0;
                }
                list8 = list5;
                arrayList5 = new ArrayList();
                while (r16.hasNext()) {
                    if (obj5 instanceof RunEvent.Observed) {
                        arrayList5.add(obj5);
                    }
                }
                arrayList6 = arrayList5;
                if (arrayList6 instanceof Collection) {
                    it3 = arrayList6.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            RunEvent.Observed observed6 = (RunEvent.Observed) it3.next();
                            z2 = false;
                            z = true;
                            of = SetsKt.setOf((Object[]) new PlaceKind[]{PlaceKind.Site, PlaceKind.Page});
                            place = observed6.getPlace();
                            if (place != null) {
                                kind = place.getKind();
                            } else {
                                kind = null;
                            }
                            if (CollectionsKt.contains(of, kind)) {
                                z3 = true;
                            }
                        } else {
                            z = true;
                            z2 = false;
                            z3 = false;
                        }
                    }
                } else {
                    it3 = arrayList6.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            RunEvent.Observed observed7 = (RunEvent.Observed) it3.next();
                            z2 = false;
                            z = true;
                            of = SetsKt.setOf((Object[]) new PlaceKind[]{PlaceKind.Site, PlaceKind.Page});
                            place = observed7.getPlace();
                            if (place != null) {
                                kind = place.getKind();
                            } else {
                                kind = null;
                            }
                            if (CollectionsKt.contains(of, kind)) {
                                z3 = true;
                            }
                        } else {
                            z = true;
                            z2 = false;
                            z3 = false;
                        }
                    }
                }
                arrayList7 = new ArrayList();
                it4 = list8.iterator();
                while (it4.hasNext()) {
                    next = it4.next();
                    Iterator it10 = it4;
                    if (next instanceof RunEvent.Activity) {
                        arrayList7.add(next);
                    }
                    it4 = it10;
                }
                arrayList8 = arrayList7;
                if (arrayList8 instanceof Collection) {
                    it5 = arrayList8.iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            arrayList9 = new ArrayList();
                            while (r0.hasNext()) {
                                if (obj6 instanceof RunEvent.State) {
                                    arrayList9.add(obj6);
                                }
                            }
                            arrayList10 = arrayList9;
                            if (arrayList10 instanceof Collection) {
                                it6 = arrayList10.iterator();
                                while (true) {
                                    if (it6.hasNext()) {
                                        if (Intrinsics.areEqual(((RunEvent.State) it6.next()).getName(), ObservedContext.RUN_STATE)) {
                                        }
                                    }
                                }
                            } else {
                                it6 = arrayList10.iterator();
                                while (true) {
                                    if (it6.hasNext()) {
                                        if (Intrinsics.areEqual(((RunEvent.State) it6.next()).getName(), ObservedContext.RUN_STATE)) {
                                        }
                                    }
                                }
                            }
                            z4 = z2;
                            if (i != 0) {
                            }
                            i2 = i;
                            list9 = mutableList2;
                            runLearning = this;
                            obj = coroutine_suspended;
                            runAftermath7 = runAftermath5;
                            c17102 = c17102;
                            if (i2 == 0) {
                                break;
                            }
                            list13 = list4;
                            if (runAftermath7.getOrigin() == RunOrigin.Ui) {
                                list15 = list13;
                                c17102.L$0 = runAftermath7;
                                c17102.L$1 = list13;
                                c17102.L$2 = list9;
                                c17102.L$3 = list15;
                                c17102.L$4 = null;
                                c17102.L$5 = null;
                                c17102.label = 8;
                                objDraftApps = runLearning.draftApps(runAftermath7, list5, c17102);
                                if (objDraftApps == obj) {
                                    return obj;
                                }
                                runAftermath9 = runAftermath7;
                                collection2 = list15;
                                objGuarded = objDraftApps;
                                CollectionsKt.addAll(collection2, (Iterable) objGuarded);
                                list14 = list13;
                                runAftermath7 = runAftermath9;
                            } else {
                                list14 = list13;
                            }
                            String conversationId8 = runAftermath7.getConversationId();
                            runId = runAftermath7.getRunId();
                            if (runId == null) {
                                runId = "";
                            }
                            return new RunNotes(conversationId8, runId, MemoryExtractor.INSTANCE.notes(list9), runAftermath7.getUsedMemory(), list14);
                        }
                        if (Intrinsics.areEqual(((RunEvent.Activity) it5.next()).getLabel(), NoticesReadKt.NOTICES_READ)) {
                        }
                    }
                } else {
                    it5 = arrayList8.iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            arrayList9 = new ArrayList();
                            while (r0.hasNext()) {
                                if (obj6 instanceof RunEvent.State) {
                                    arrayList9.add(obj6);
                                }
                            }
                            arrayList10 = arrayList9;
                            if (arrayList10 instanceof Collection) {
                                it6 = arrayList10.iterator();
                                while (true) {
                                    if (it6.hasNext()) {
                                        if (Intrinsics.areEqual(((RunEvent.State) it6.next()).getName(), ObservedContext.RUN_STATE)) {
                                        }
                                    }
                                }
                            } else {
                                it6 = arrayList10.iterator();
                                while (true) {
                                    if (it6.hasNext()) {
                                        if (Intrinsics.areEqual(((RunEvent.State) it6.next()).getName(), ObservedContext.RUN_STATE)) {
                                        }
                                    }
                                }
                            }
                            z4 = z2;
                            if (i != 0) {
                            }
                            i2 = i;
                            list9 = mutableList2;
                            runLearning = this;
                            obj = coroutine_suspended;
                            runAftermath7 = runAftermath5;
                            c17102 = c17102;
                            if (i2 == 0) {
                                break;
                            }
                            list13 = list4;
                            if (runAftermath7.getOrigin() == RunOrigin.Ui) {
                                list15 = list13;
                                c17102.L$0 = runAftermath7;
                                c17102.L$1 = list13;
                                c17102.L$2 = list9;
                                c17102.L$3 = list15;
                                c17102.L$4 = null;
                                c17102.L$5 = null;
                                c17102.label = 8;
                                objDraftApps = runLearning.draftApps(runAftermath7, list5, c17102);
                                if (objDraftApps == obj) {
                                    return obj;
                                }
                                runAftermath9 = runAftermath7;
                                collection2 = list15;
                                objGuarded = objDraftApps;
                                CollectionsKt.addAll(collection2, (Iterable) objGuarded);
                                list14 = list13;
                                runAftermath7 = runAftermath9;
                            } else {
                                list14 = list13;
                            }
                            String conversationId9 = runAftermath7.getConversationId();
                            runId = runAftermath7.getRunId();
                            if (runId == null) {
                                runId = "";
                            }
                            return new RunNotes(conversationId9, runId, MemoryExtractor.INSTANCE.notes(list9), runAftermath7.getUsedMemory(), list14);
                        }
                        if (Intrinsics.areEqual(((RunEvent.Activity) it5.next()).getLabel(), NoticesReadKt.NOTICES_READ)) {
                        }
                    }
                }
                z4 = z;
                if (i != 0) {
                }
                i2 = i;
                list9 = mutableList2;
                runLearning = this;
                obj = coroutine_suspended;
                runAftermath7 = runAftermath5;
                c17102 = c17102;
                if (i2 == 0) {
                    break;
                }
                list13 = list4;
                if (runAftermath7.getOrigin() == RunOrigin.Ui) {
                    list15 = list13;
                    c17102.L$0 = runAftermath7;
                    c17102.L$1 = list13;
                    c17102.L$2 = list9;
                    c17102.L$3 = list15;
                    c17102.L$4 = null;
                    c17102.L$5 = null;
                    c17102.label = 8;
                    objDraftApps = runLearning.draftApps(runAftermath7, list5, c17102);
                    if (objDraftApps == obj) {
                        return obj;
                    }
                    runAftermath9 = runAftermath7;
                    collection2 = list15;
                    objGuarded = objDraftApps;
                    CollectionsKt.addAll(collection2, (Iterable) objGuarded);
                    list14 = list13;
                    runAftermath7 = runAftermath9;
                } else {
                    list14 = list13;
                }
                String conversationId10 = runAftermath7.getConversationId();
                runId = runAftermath7.getRunId();
                if (runId == null) {
                    runId = "";
                }
                return new RunNotes(conversationId10, runId, MemoryExtractor.INSTANCE.notes(list9), runAftermath7.getUsedMemory(), list14);
            case 4:
                set = (Set) c17102.L$2;
                list3 = (List) c17102.L$1;
                runAftermath4 = (RunAftermath) c17102.L$0;
                ResultKt.throwOnFailure(objGuarded);
                mutableList = CollectionsKt.toMutableList((Collection) objGuarded);
                skillResultResultOf = SkillOutcomes.INSTANCE.resultOf(runAftermath4.getEnd(), runAftermath4.getOutcome());
                if (skillResultResultOf != null) {
                    skillResultResultOf = null;
                } else {
                    skillResultResultOf = null;
                }
                arrayList2 = new ArrayList();
                while (r5.hasNext()) {
                    if (obj3 instanceof RunEvent.State) {
                        arrayList2.add(obj3);
                    }
                }
                arrayList3 = new ArrayList();
                while (r12.hasNext()) {
                    if (Intrinsics.areEqual(((RunEvent.State) obj4).getName(), "knowledge_trial_used")) {
                        arrayList3.add(obj4);
                    }
                }
                ArrayList arrayList19 = arrayList3;
                arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList19, 10));
                it = arrayList19.iterator();
                while (it.hasNext()) {
                    arrayList4.add(((RunEvent.State) it.next()).getDetail());
                }
                listDistinct = CollectionsKt.distinct(arrayList4);
                if (skillResultResultOf != null) {
                    runAftermath6 = runAftermath4;
                    list6 = mutableList;
                    SkillResult skillResult6 = skillResultResultOf;
                    set3 = set;
                    it2 = listDistinct.iterator();
                    list7 = list3;
                    skillResult = skillResult6;
                    while (it2.hasNext()) {
                        runLearning$learn$2$1 = new RunLearning$learn$2$1(this, (String) it2.next(), skillResult, null);
                        c17102.L$0 = runAftermath6;
                        c17102.L$1 = list7;
                        c17102.L$2 = set3;
                        c17102.L$3 = list6;
                        c17102.L$4 = skillResult;
                        c17102.L$5 = it2;
                        c17102.label = 5;
                        if (guarded(null, runLearning$learn$2$1, c17102) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    set2 = set3;
                    list5 = list7;
                    runAftermath5 = runAftermath6;
                    list4 = list6;
                } else {
                    list4 = mutableList;
                    set2 = set;
                    list5 = list3;
                    runAftermath5 = runAftermath4;
                }
                mutableList2 = CollectionsKt.toMutableList((Collection) runAftermath5.getSaved());
                MemoryStore memoryStore5 = this.store;
                MemoryExtractor memoryExtractor5 = this.extractor;
                if (runAftermath5.getOrigin() == RunOrigin.Ui) {
                    i = 0;
                } else {
                    i = 0;
                }
                list8 = list5;
                arrayList5 = new ArrayList();
                while (r16.hasNext()) {
                    if (obj5 instanceof RunEvent.Observed) {
                        arrayList5.add(obj5);
                    }
                }
                arrayList6 = arrayList5;
                if (arrayList6 instanceof Collection) {
                    it3 = arrayList6.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            RunEvent.Observed observed8 = (RunEvent.Observed) it3.next();
                            z2 = false;
                            z = true;
                            of = SetsKt.setOf((Object[]) new PlaceKind[]{PlaceKind.Site, PlaceKind.Page});
                            place = observed8.getPlace();
                            if (place != null) {
                                kind = place.getKind();
                            } else {
                                kind = null;
                            }
                            if (CollectionsKt.contains(of, kind)) {
                                z3 = true;
                            }
                        } else {
                            z = true;
                            z2 = false;
                            z3 = false;
                        }
                    }
                } else {
                    it3 = arrayList6.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            RunEvent.Observed observed9 = (RunEvent.Observed) it3.next();
                            z2 = false;
                            z = true;
                            of = SetsKt.setOf((Object[]) new PlaceKind[]{PlaceKind.Site, PlaceKind.Page});
                            place = observed9.getPlace();
                            if (place != null) {
                                kind = place.getKind();
                            } else {
                                kind = null;
                            }
                            if (CollectionsKt.contains(of, kind)) {
                                z3 = true;
                            }
                        } else {
                            z = true;
                            z2 = false;
                            z3 = false;
                        }
                    }
                }
                arrayList7 = new ArrayList();
                it4 = list8.iterator();
                while (it4.hasNext()) {
                    next = it4.next();
                    Iterator it11 = it4;
                    if (next instanceof RunEvent.Activity) {
                        arrayList7.add(next);
                    }
                    it4 = it11;
                }
                arrayList8 = arrayList7;
                if (arrayList8 instanceof Collection) {
                    it5 = arrayList8.iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            arrayList9 = new ArrayList();
                            while (r0.hasNext()) {
                                if (obj6 instanceof RunEvent.State) {
                                    arrayList9.add(obj6);
                                }
                            }
                            arrayList10 = arrayList9;
                            if (arrayList10 instanceof Collection) {
                                it6 = arrayList10.iterator();
                                while (true) {
                                    if (it6.hasNext()) {
                                        if (Intrinsics.areEqual(((RunEvent.State) it6.next()).getName(), ObservedContext.RUN_STATE)) {
                                        }
                                    }
                                }
                            } else {
                                it6 = arrayList10.iterator();
                                while (true) {
                                    if (it6.hasNext()) {
                                        if (Intrinsics.areEqual(((RunEvent.State) it6.next()).getName(), ObservedContext.RUN_STATE)) {
                                        }
                                    }
                                }
                            }
                            z4 = z2;
                            if (i != 0) {
                            }
                            i2 = i;
                            list9 = mutableList2;
                            runLearning = this;
                            obj = coroutine_suspended;
                            runAftermath7 = runAftermath5;
                            c17102 = c17102;
                            if (i2 == 0) {
                                break;
                            }
                            list13 = list4;
                            if (runAftermath7.getOrigin() == RunOrigin.Ui) {
                                list15 = list13;
                                c17102.L$0 = runAftermath7;
                                c17102.L$1 = list13;
                                c17102.L$2 = list9;
                                c17102.L$3 = list15;
                                c17102.L$4 = null;
                                c17102.L$5 = null;
                                c17102.label = 8;
                                objDraftApps = runLearning.draftApps(runAftermath7, list5, c17102);
                                if (objDraftApps == obj) {
                                    return obj;
                                }
                                runAftermath9 = runAftermath7;
                                collection2 = list15;
                                objGuarded = objDraftApps;
                                CollectionsKt.addAll(collection2, (Iterable) objGuarded);
                                list14 = list13;
                                runAftermath7 = runAftermath9;
                            } else {
                                list14 = list13;
                            }
                            String conversationId11 = runAftermath7.getConversationId();
                            runId = runAftermath7.getRunId();
                            if (runId == null) {
                                runId = "";
                            }
                            return new RunNotes(conversationId11, runId, MemoryExtractor.INSTANCE.notes(list9), runAftermath7.getUsedMemory(), list14);
                        }
                        if (Intrinsics.areEqual(((RunEvent.Activity) it5.next()).getLabel(), NoticesReadKt.NOTICES_READ)) {
                        }
                    }
                } else {
                    it5 = arrayList8.iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            arrayList9 = new ArrayList();
                            while (r0.hasNext()) {
                                if (obj6 instanceof RunEvent.State) {
                                    arrayList9.add(obj6);
                                }
                            }
                            arrayList10 = arrayList9;
                            if (arrayList10 instanceof Collection) {
                                it6 = arrayList10.iterator();
                                while (true) {
                                    if (it6.hasNext()) {
                                        if (Intrinsics.areEqual(((RunEvent.State) it6.next()).getName(), ObservedContext.RUN_STATE)) {
                                        }
                                    }
                                }
                            } else {
                                it6 = arrayList10.iterator();
                                while (true) {
                                    if (it6.hasNext()) {
                                        if (Intrinsics.areEqual(((RunEvent.State) it6.next()).getName(), ObservedContext.RUN_STATE)) {
                                        }
                                    }
                                }
                            }
                            z4 = z2;
                            if (i != 0) {
                            }
                            i2 = i;
                            list9 = mutableList2;
                            runLearning = this;
                            obj = coroutine_suspended;
                            runAftermath7 = runAftermath5;
                            c17102 = c17102;
                            if (i2 == 0) {
                                break;
                            }
                            list13 = list4;
                            if (runAftermath7.getOrigin() == RunOrigin.Ui) {
                                list15 = list13;
                                c17102.L$0 = runAftermath7;
                                c17102.L$1 = list13;
                                c17102.L$2 = list9;
                                c17102.L$3 = list15;
                                c17102.L$4 = null;
                                c17102.L$5 = null;
                                c17102.label = 8;
                                objDraftApps = runLearning.draftApps(runAftermath7, list5, c17102);
                                if (objDraftApps == obj) {
                                    return obj;
                                }
                                runAftermath9 = runAftermath7;
                                collection2 = list15;
                                objGuarded = objDraftApps;
                                CollectionsKt.addAll(collection2, (Iterable) objGuarded);
                                list14 = list13;
                                runAftermath7 = runAftermath9;
                            } else {
                                list14 = list13;
                            }
                            String conversationId12 = runAftermath7.getConversationId();
                            runId = runAftermath7.getRunId();
                            if (runId == null) {
                                runId = "";
                            }
                            return new RunNotes(conversationId12, runId, MemoryExtractor.INSTANCE.notes(list9), runAftermath7.getUsedMemory(), list14);
                        }
                        if (Intrinsics.areEqual(((RunEvent.Activity) it5.next()).getLabel(), NoticesReadKt.NOTICES_READ)) {
                        }
                    }
                }
                z4 = z;
                if (i != 0) {
                }
                i2 = i;
                list9 = mutableList2;
                runLearning = this;
                obj = coroutine_suspended;
                runAftermath7 = runAftermath5;
                c17102 = c17102;
                if (i2 == 0) {
                    break;
                }
                list13 = list4;
                if (runAftermath7.getOrigin() == RunOrigin.Ui) {
                    list15 = list13;
                    c17102.L$0 = runAftermath7;
                    c17102.L$1 = list13;
                    c17102.L$2 = list9;
                    c17102.L$3 = list15;
                    c17102.L$4 = null;
                    c17102.L$5 = null;
                    c17102.label = 8;
                    objDraftApps = runLearning.draftApps(runAftermath7, list5, c17102);
                    if (objDraftApps == obj) {
                        return obj;
                    }
                    runAftermath9 = runAftermath7;
                    collection2 = list15;
                    objGuarded = objDraftApps;
                    CollectionsKt.addAll(collection2, (Iterable) objGuarded);
                    list14 = list13;
                    runAftermath7 = runAftermath9;
                } else {
                    list14 = list13;
                }
                String conversationId13 = runAftermath7.getConversationId();
                runId = runAftermath7.getRunId();
                if (runId == null) {
                    runId = "";
                }
                return new RunNotes(conversationId13, runId, MemoryExtractor.INSTANCE.notes(list9), runAftermath7.getUsedMemory(), list14);
            case 5:
                it2 = (Iterator) c17102.L$5;
                skillResult = (SkillResult) c17102.L$4;
                list6 = (List) c17102.L$3;
                set3 = (Set) c17102.L$2;
                list7 = (List) c17102.L$1;
                runAftermath6 = (RunAftermath) c17102.L$0;
                ResultKt.throwOnFailure(objGuarded);
                while (it2.hasNext()) {
                    runLearning$learn$2$1 = new RunLearning$learn$2$1(this, (String) it2.next(), skillResult, null);
                    c17102.L$0 = runAftermath6;
                    c17102.L$1 = list7;
                    c17102.L$2 = set3;
                    c17102.L$3 = list6;
                    c17102.L$4 = skillResult;
                    c17102.L$5 = it2;
                    c17102.label = 5;
                    if (guarded(null, runLearning$learn$2$1, c17102) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                set2 = set3;
                list5 = list7;
                runAftermath5 = runAftermath6;
                list4 = list6;
                mutableList2 = CollectionsKt.toMutableList((Collection) runAftermath5.getSaved());
                MemoryStore memoryStore6 = this.store;
                MemoryExtractor memoryExtractor6 = this.extractor;
                if (runAftermath5.getOrigin() == RunOrigin.Ui) {
                    i = 0;
                } else {
                    i = 0;
                }
                list8 = list5;
                arrayList5 = new ArrayList();
                while (r16.hasNext()) {
                    if (obj5 instanceof RunEvent.Observed) {
                        arrayList5.add(obj5);
                    }
                }
                arrayList6 = arrayList5;
                if (arrayList6 instanceof Collection) {
                    it3 = arrayList6.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            RunEvent.Observed observed10 = (RunEvent.Observed) it3.next();
                            z2 = false;
                            z = true;
                            of = SetsKt.setOf((Object[]) new PlaceKind[]{PlaceKind.Site, PlaceKind.Page});
                            place = observed10.getPlace();
                            if (place != null) {
                                kind = place.getKind();
                            } else {
                                kind = null;
                            }
                            if (CollectionsKt.contains(of, kind)) {
                                z3 = true;
                            }
                        } else {
                            z = true;
                            z2 = false;
                            z3 = false;
                        }
                    }
                } else {
                    it3 = arrayList6.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            RunEvent.Observed observed11 = (RunEvent.Observed) it3.next();
                            z2 = false;
                            z = true;
                            of = SetsKt.setOf((Object[]) new PlaceKind[]{PlaceKind.Site, PlaceKind.Page});
                            place = observed11.getPlace();
                            if (place != null) {
                                kind = place.getKind();
                            } else {
                                kind = null;
                            }
                            if (CollectionsKt.contains(of, kind)) {
                                z3 = true;
                            }
                        } else {
                            z = true;
                            z2 = false;
                            z3 = false;
                        }
                    }
                }
                arrayList7 = new ArrayList();
                it4 = list8.iterator();
                while (it4.hasNext()) {
                    next = it4.next();
                    Iterator it12 = it4;
                    if (next instanceof RunEvent.Activity) {
                        arrayList7.add(next);
                    }
                    it4 = it12;
                }
                arrayList8 = arrayList7;
                if (arrayList8 instanceof Collection) {
                    it5 = arrayList8.iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            arrayList9 = new ArrayList();
                            while (r0.hasNext()) {
                                if (obj6 instanceof RunEvent.State) {
                                    arrayList9.add(obj6);
                                }
                            }
                            arrayList10 = arrayList9;
                            if (arrayList10 instanceof Collection) {
                                it6 = arrayList10.iterator();
                                while (true) {
                                    if (it6.hasNext()) {
                                        if (Intrinsics.areEqual(((RunEvent.State) it6.next()).getName(), ObservedContext.RUN_STATE)) {
                                        }
                                    }
                                }
                            } else {
                                it6 = arrayList10.iterator();
                                while (true) {
                                    if (it6.hasNext()) {
                                        if (Intrinsics.areEqual(((RunEvent.State) it6.next()).getName(), ObservedContext.RUN_STATE)) {
                                        }
                                    }
                                }
                            }
                            z4 = z2;
                            if (i != 0) {
                            }
                            i2 = i;
                            list9 = mutableList2;
                            runLearning = this;
                            obj = coroutine_suspended;
                            runAftermath7 = runAftermath5;
                            c17102 = c17102;
                            if (i2 == 0) {
                                break;
                            }
                            list13 = list4;
                            if (runAftermath7.getOrigin() == RunOrigin.Ui) {
                                list15 = list13;
                                c17102.L$0 = runAftermath7;
                                c17102.L$1 = list13;
                                c17102.L$2 = list9;
                                c17102.L$3 = list15;
                                c17102.L$4 = null;
                                c17102.L$5 = null;
                                c17102.label = 8;
                                objDraftApps = runLearning.draftApps(runAftermath7, list5, c17102);
                                if (objDraftApps == obj) {
                                    return obj;
                                }
                                runAftermath9 = runAftermath7;
                                collection2 = list15;
                                objGuarded = objDraftApps;
                                CollectionsKt.addAll(collection2, (Iterable) objGuarded);
                                list14 = list13;
                                runAftermath7 = runAftermath9;
                            } else {
                                list14 = list13;
                            }
                            String conversationId14 = runAftermath7.getConversationId();
                            runId = runAftermath7.getRunId();
                            if (runId == null) {
                                runId = "";
                            }
                            return new RunNotes(conversationId14, runId, MemoryExtractor.INSTANCE.notes(list9), runAftermath7.getUsedMemory(), list14);
                        }
                        if (Intrinsics.areEqual(((RunEvent.Activity) it5.next()).getLabel(), NoticesReadKt.NOTICES_READ)) {
                        }
                    }
                } else {
                    it5 = arrayList8.iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            arrayList9 = new ArrayList();
                            while (r0.hasNext()) {
                                if (obj6 instanceof RunEvent.State) {
                                    arrayList9.add(obj6);
                                }
                            }
                            arrayList10 = arrayList9;
                            if (arrayList10 instanceof Collection) {
                                it6 = arrayList10.iterator();
                                while (true) {
                                    if (it6.hasNext()) {
                                        if (Intrinsics.areEqual(((RunEvent.State) it6.next()).getName(), ObservedContext.RUN_STATE)) {
                                        }
                                    }
                                }
                            } else {
                                it6 = arrayList10.iterator();
                                while (true) {
                                    if (it6.hasNext()) {
                                        if (Intrinsics.areEqual(((RunEvent.State) it6.next()).getName(), ObservedContext.RUN_STATE)) {
                                        }
                                    }
                                }
                            }
                            z4 = z2;
                            if (i != 0) {
                            }
                            i2 = i;
                            list9 = mutableList2;
                            runLearning = this;
                            obj = coroutine_suspended;
                            runAftermath7 = runAftermath5;
                            c17102 = c17102;
                            if (i2 == 0) {
                                break;
                            }
                            list13 = list4;
                            if (runAftermath7.getOrigin() == RunOrigin.Ui) {
                                list15 = list13;
                                c17102.L$0 = runAftermath7;
                                c17102.L$1 = list13;
                                c17102.L$2 = list9;
                                c17102.L$3 = list15;
                                c17102.L$4 = null;
                                c17102.L$5 = null;
                                c17102.label = 8;
                                objDraftApps = runLearning.draftApps(runAftermath7, list5, c17102);
                                if (objDraftApps == obj) {
                                    return obj;
                                }
                                runAftermath9 = runAftermath7;
                                collection2 = list15;
                                objGuarded = objDraftApps;
                                CollectionsKt.addAll(collection2, (Iterable) objGuarded);
                                list14 = list13;
                                runAftermath7 = runAftermath9;
                            } else {
                                list14 = list13;
                            }
                            String conversationId15 = runAftermath7.getConversationId();
                            runId = runAftermath7.getRunId();
                            if (runId == null) {
                                runId = "";
                            }
                            return new RunNotes(conversationId15, runId, MemoryExtractor.INSTANCE.notes(list9), runAftermath7.getUsedMemory(), list14);
                        }
                        if (Intrinsics.areEqual(((RunEvent.Activity) it5.next()).getLabel(), NoticesReadKt.NOTICES_READ)) {
                        }
                    }
                }
                z4 = z;
                if (i != 0) {
                }
                i2 = i;
                list9 = mutableList2;
                runLearning = this;
                obj = coroutine_suspended;
                runAftermath7 = runAftermath5;
                c17102 = c17102;
                if (i2 == 0) {
                    break;
                }
                list13 = list4;
                if (runAftermath7.getOrigin() == RunOrigin.Ui) {
                    list15 = list13;
                    c17102.L$0 = runAftermath7;
                    c17102.L$1 = list13;
                    c17102.L$2 = list9;
                    c17102.L$3 = list15;
                    c17102.L$4 = null;
                    c17102.L$5 = null;
                    c17102.label = 8;
                    objDraftApps = runLearning.draftApps(runAftermath7, list5, c17102);
                    if (objDraftApps == obj) {
                        return obj;
                    }
                    runAftermath9 = runAftermath7;
                    collection2 = list15;
                    objGuarded = objDraftApps;
                    CollectionsKt.addAll(collection2, (Iterable) objGuarded);
                    list14 = list13;
                    runAftermath7 = runAftermath9;
                } else {
                    list14 = list13;
                }
                String conversationId16 = runAftermath7.getConversationId();
                runId = runAftermath7.getRunId();
                if (runId == null) {
                    runId = "";
                }
                return new RunNotes(conversationId16, runId, MemoryExtractor.INSTANCE.notes(list9), runAftermath7.getUsedMemory(), list14);
            case 6:
                int i3 = c17102.I$0;
                collection = (Collection) c17102.L$5;
                List<? extends Change> list19 = (List) c17102.L$4;
                List list20 = (List) c17102.L$3;
                Set<String> set4 = (Set) c17102.L$2;
                list11 = (List) c17102.L$1;
                runAftermath8 = (RunAftermath) c17102.L$0;
                ResultKt.throwOnFailure(objGuarded);
                list4 = list20;
                set2 = set4;
                obj = coroutine_suspended;
                list10 = list19;
                i2 = i3;
                runLearning = this;
                CollectionsKt.addAll(collection, (Iterable) objGuarded);
                list9 = list10;
                list5 = list11;
                runAftermath7 = runAftermath8;
                if (i2 == 0) {
                    break;
                }
                list13 = list4;
                if (runAftermath7.getOrigin() == RunOrigin.Ui) {
                    list15 = list13;
                    c17102.L$0 = runAftermath7;
                    c17102.L$1 = list13;
                    c17102.L$2 = list9;
                    c17102.L$3 = list15;
                    c17102.L$4 = null;
                    c17102.L$5 = null;
                    c17102.label = 8;
                    objDraftApps = runLearning.draftApps(runAftermath7, list5, c17102);
                    if (objDraftApps == obj) {
                        return obj;
                    }
                    runAftermath9 = runAftermath7;
                    collection2 = list15;
                    objGuarded = objDraftApps;
                    CollectionsKt.addAll(collection2, (Iterable) objGuarded);
                    list14 = list13;
                    runAftermath7 = runAftermath9;
                } else {
                    list14 = list13;
                }
                String conversationId17 = runAftermath7.getConversationId();
                runId = runAftermath7.getRunId();
                if (runId == null) {
                    runId = "";
                }
                return new RunNotes(conversationId17, runId, MemoryExtractor.INSTANCE.notes(list9), runAftermath7.getUsedMemory(), list14);
            case 7:
                List<? extends Change> list21 = (List) c17102.L$3;
                List list22 = (List) c17102.L$2;
                list12 = (List) c17102.L$1;
                RunAftermath runAftermath12 = (RunAftermath) c17102.L$0;
                ResultKt.throwOnFailure(objGuarded);
                list4 = list22;
                list9 = list21;
                runLearning = this;
                runAftermath7 = runAftermath12;
                obj = coroutine_suspended;
                skillNote = (SkillNote) objGuarded;
                if (skillNote != null) {
                    Boxing.boxBoolean(list4.add(skillNote));
                }
                list5 = list12;
                list13 = list4;
                if (runAftermath7.getOrigin() == RunOrigin.Ui) {
                    list15 = list13;
                    c17102.L$0 = runAftermath7;
                    c17102.L$1 = list13;
                    c17102.L$2 = list9;
                    c17102.L$3 = list15;
                    c17102.L$4 = null;
                    c17102.L$5 = null;
                    c17102.label = 8;
                    objDraftApps = runLearning.draftApps(runAftermath7, list5, c17102);
                    if (objDraftApps == obj) {
                        return obj;
                    }
                    runAftermath9 = runAftermath7;
                    collection2 = list15;
                    objGuarded = objDraftApps;
                    CollectionsKt.addAll(collection2, (Iterable) objGuarded);
                    list14 = list13;
                    runAftermath7 = runAftermath9;
                } else {
                    list14 = list13;
                }
                String conversationId18 = runAftermath7.getConversationId();
                runId = runAftermath7.getRunId();
                if (runId == null) {
                    runId = "";
                }
                return new RunNotes(conversationId18, runId, MemoryExtractor.INSTANCE.notes(list9), runAftermath7.getUsedMemory(), list14);
            case 8:
                collection2 = (Collection) c17102.L$3;
                list9 = (List) c17102.L$2;
                list13 = (List) c17102.L$1;
                runAftermath9 = (RunAftermath) c17102.L$0;
                ResultKt.throwOnFailure(objGuarded);
                CollectionsKt.addAll(collection2, (Iterable) objGuarded);
                list14 = list13;
                runAftermath7 = runAftermath9;
                String conversationId19 = runAftermath7.getConversationId();
                runId = runAftermath7.getRunId();
                if (runId == null) {
                    runId = "";
                }
                return new RunNotes(conversationId19, runId, MemoryExtractor.INSTANCE.notes(list9), runAftermath7.getUsedMemory(), list14);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.RunLearning$learn$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RunLearning.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "Lcom/wangzan101/mika/core/learn/memory/Change;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.RunLearning$learn$3", f = "RunLearning.kt", i = {}, l = {127, 128}, m = "invokeSuspend", n = {}, s = {})
    static final class C17113 extends SuspendLambda implements Function1<Continuation<? super List<? extends Change>>, Object> {
        final /* synthetic */ RunAftermath $a;
        final /* synthetic */ MemoryExtractor $extractor;
        final /* synthetic */ long $now;
        final /* synthetic */ MemoryStore $store;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17113(MemoryExtractor memoryExtractor, RunAftermath runAftermath, MemoryStore memoryStore, long j, Continuation<? super C17113> continuation) {
            super(1, continuation);
            this.$extractor = memoryExtractor;
            this.$a = runAftermath;
            this.$store = memoryStore;
            this.$now = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return RunLearning.this.new C17113(this.$extractor, this.$a, this.$store, this.$now, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super List<? extends Change>> continuation) {
            return ((C17113) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            }
            ResultKt.throwOnFailure(obj);
            Function1 function1 = RunLearning.this.yieldToForeground;
            this.label = 1;
            if (function1.invoke(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            MemoryExtractor memoryExtractor = this.$extractor;
            List<String> utterances = this.$a.getUtterances();
            List<MemoryItem> listRelated = MemoryExtractor.INSTANCE.related(this.$a.getUtterances(), this.$store.getItems().getValue());
            MemoryStore memoryStore = this.$store;
            final RunAftermath runAftermath = this.$a;
            final long j = this.$now;
            this.label = 2;
            obj = memoryExtractor.extract(utterances, listRelated, memoryStore, new Function1() { // from class: com.wangzan101.mika.task.RunLearning$learn$3$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return RunLearning.C17113.invokeSuspend$lambda$0(runAftermath, j, (String) obj2);
                }
            }, this);
            return obj == coroutine_suspended ? coroutine_suspended : obj;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final MemorySource invokeSuspend$lambda$0(RunAftermath runAftermath, long j, String str) {
            return new MemorySource("user_said", str, runAftermath.getConversationId(), j, runAftermath.getOrigin().name());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:39:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:41:0x0116 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x011d  */
    /* JADX WARN: Code duplicated, block: B:47:0x012b  */
    /* JADX WARN: Code duplicated, block: B:50:0x012f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0155  */
    /* JADX WARN: Code duplicated, block: B:57:0x016a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x0114 -> B:12:0x0042). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object recordOutcomes(java.util.Set<java.lang.String> r23, java.util.List<com.wangzan101.mika.core.run.record.RunEvent.SkillUsed> r24, com.wangzan101.mika.core.agent.TaskState r25, com.wangzan101.mika.core.agent.RunOutcome r26, kotlin.coroutines.Continuation<? super java.util.List<com.wangzan101.mika.core.learn.skills.SkillNote>> r27) {
        /*
            Method dump skipped, instruction units count: 373
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.task.RunLearning.recordOutcomes(java.util.Set, java.util.List, com.wangzan101.mika.core.agent.TaskState, com.wangzan101.mika.core.agent.RunOutcome, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:69:0x012e  */
    /* JADX WARN: Code duplicated, block: B:71:0x0142 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:73:0x0144  */
    /* JADX WARN: Code duplicated, block: B:75:0x0162  */
    /* JADX WARN: Code duplicated, block: B:77:0x0167  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    public final Object draft(RunAftermath runAftermath, List<? extends RunEvent> list, List<String> list2, Continuation<? super SkillNote> continuation) {
        C17071 c17071;
        String runId;
        DraftResult.Draft draft;
        String str;
        String str2;
        String name;
        AnonymousClass4 anonymousClass4;
        if (continuation instanceof C17071) {
            c17071 = (C17071) continuation;
            if ((c17071.label & Integer.MIN_VALUE) != 0) {
                c17071.label -= Integer.MIN_VALUE;
            } else {
                c17071 = new C17071(continuation);
            }
        } else {
            c17071 = new C17071(continuation);
        }
        C17071 c17072 = c17071;
        Object objGuarded = c17072.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c17072.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(objGuarded);
            } else if (i == 2) {
                str = (String) c17072.L$1;
                draft = (DraftResult.Draft) c17072.L$0;
                ResultKt.throwOnFailure(objGuarded);
                str2 = str;
                if (this.autoApprove) {
                    anonymousClass4 = new AnonymousClass4(str2, null);
                    c17072.L$0 = null;
                    c17072.L$1 = null;
                    c17072.label = 3;
                    if (guarded(null, anonymousClass4, c17072) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    Object obj = FrontMatter.INSTANCE.parse(draft.getSkill().getMarkdown()).getFirst().get("description");
                    name = obj instanceof String ? (String) obj : null;
                    if (name == null) {
                        name = draft.getSkill().getName();
                    }
                    return new SkillNote(UiTextKt.tr(R.string.skill_learned, name), str2, null, 4, null);
                }
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objGuarded);
            }
            return null;
        }
        ResultKt.throwOnFailure(objGuarded);
        SkillDrafter skillDrafter = this.drafter;
        if (skillDrafter == null || (runId = runAftermath.getRunId()) == null || !this.switches.getLearnSkills()) {
            return null;
        }
        List<? extends RunEvent> list3 = list;
        if (!(list3 instanceof Collection) || !list3.isEmpty()) {
            for (RunEvent runEvent : list3) {
                if ((runEvent instanceof RunEvent.Replay) && ((RunEvent.Replay) runEvent).getMatched()) {
                    return null;
                }
            }
        }
        Object objFirstOrNull = CollectionsKt.firstOrNull((List<? extends Object>) list2);
        if (SkillOutcomes.INSTANCE.resultOf(runAftermath.getEnd(), runAftermath.getOutcome()) != SkillResult.verified) {
            objFirstOrNull = null;
        }
        String str3 = (String) objFirstOrNull;
        TaskState end = runAftermath.getEnd();
        TaskState.Succeeded succeeded = end instanceof TaskState.Succeeded ? (TaskState.Succeeded) end : null;
        if (Eligibility.INSTANCE.check(list, str3, runAftermath.getTools(), LearnGate.INSTANCE.done(runAftermath.getEnd(), runAftermath.getOutcome())) != null) {
            return null;
        }
        RunLearning$draft$r$1 runLearning$draft$r$1 = new RunLearning$draft$r$1(this, skillDrafter, runId, runAftermath, succeeded, list, null);
        c17072.label = 1;
        objGuarded = guarded(null, runLearning$draft$r$1, c17072);
        if (objGuarded == coroutine_suspended) {
            return coroutine_suspended;
        }
        DraftResult draftResult = (DraftResult) objGuarded;
        draft = draftResult instanceof DraftResult.Draft ? (DraftResult.Draft) draftResult : null;
        if (draft == null) {
            return null;
        }
        String replacesPending = draft.getReplacesPending();
        if (replacesPending == null) {
            replacesPending = this.ids.invoke();
        }
        str = replacesPending;
        Unit unit = Unit.INSTANCE;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3(str, draft, null);
        c17072.L$0 = draft;
        c17072.L$1 = str;
        c17072.label = 2;
        if (guarded(unit, anonymousClass3, c17072) == coroutine_suspended) {
            return coroutine_suspended;
        }
        str2 = str;
        if (this.autoApprove) {
            anonymousClass4 = new AnonymousClass4(str2, null);
            c17072.L$0 = null;
            c17072.L$1 = null;
            c17072.label = 3;
            if (guarded(null, anonymousClass4, c17072) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return null;
        }
        Object obj2 = FrontMatter.INSTANCE.parse(draft.getSkill().getMarkdown()).getFirst().get("description");
        if (obj2 instanceof String) {
        }
        if (name == null) {
            name = draft.getSkill().getName();
        }
        return new SkillNote(UiTextKt.tr(R.string.skill_learned, name), str2, null, 4, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.RunLearning$draft$3, reason: invalid class name */
    /* JADX INFO: compiled from: RunLearning.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.RunLearning$draft$3", f = "RunLearning.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ DraftResult.Draft $draft;
        final /* synthetic */ String $id;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(String str, DraftResult.Draft draft, Continuation<? super AnonymousClass3> continuation) {
            super(1, continuation);
            this.$id = str;
            this.$draft = draft;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return RunLearning.this.new AnonymousClass3(this.$id, this.$draft, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            RunLearning.this.skills.putPending(this.$id, this.$draft.getSkill());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.RunLearning$draft$4, reason: invalid class name */
    /* JADX INFO: compiled from: RunLearning.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/learn/skills/PersonalSkill;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.RunLearning$draft$4", f = "RunLearning.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass4 extends SuspendLambda implements Function1<Continuation<? super PersonalSkill>, Object> {
        final /* synthetic */ String $id;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(String str, Continuation<? super AnonymousClass4> continuation) {
            super(1, continuation);
            this.$id = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return RunLearning.this.new AnonymousClass4(this.$id, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super PersonalSkill> continuation) {
            return ((AnonymousClass4) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return PersonalSkills.DefaultImpls.approve$default(RunLearning.this.skills, this.$id, null, 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:44:0x016b  */
    /* JADX WARN: Code duplicated, block: B:46:0x0196 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:47:0x0197  */
    /* JADX WARN: Code duplicated, block: B:50:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:51:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:53:0x01de A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:56:0x022b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:57:0x022c  */
    /* JADX WARN: Code duplicated, block: B:60:0x0235  */
    /* JADX WARN: Code duplicated, block: B:61:0x0240  */
    /* JADX WARN: Code duplicated, block: B:63:0x0267 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:64:0x0268  */
    /* JADX WARN: Code duplicated, block: B:75:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x01ae -> B:74:0x02a3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x0235 -> B:74:0x02a3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:64:0x0268 -> B:65:0x0271). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object draftApps(com.wangzan101.mika.task.RunAftermath r30, java.util.List<? extends com.wangzan101.mika.core.run.record.RunEvent> r31, kotlin.coroutines.Continuation<? super java.util.List<com.wangzan101.mika.core.learn.skills.SkillNote>> r32) {
        /*
            Method dump skipped, instruction units count: 699
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.task.RunLearning.draftApps(com.wangzan101.mika.task.RunAftermath, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final <T> Object guarded(T t, Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super T> continuation) {
        C17091 c17091;
        if (continuation instanceof C17091) {
            c17091 = (C17091) continuation;
            if ((c17091.label & Integer.MIN_VALUE) != 0) {
                c17091.label -= Integer.MIN_VALUE;
            } else {
                c17091 = new C17091(continuation);
            }
        } else {
            c17091 = new C17091(continuation);
        }
        Object objInvoke = c17091.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c17091.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objInvoke);
                c17091.L$0 = t;
                c17091.label = 1;
                objInvoke = function1.invoke(c17091);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                t = (T) c17091.L$0;
                ResultKt.throwOnFailure(objInvoke);
            }
            return objInvoke;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            return t;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object growGraphs(RunAftermath runAftermath, List<? extends RunEvent> list, Continuation<? super Unit> continuation) {
        Object objGuarded;
        ScreenMapStore screenMapStore = this.screenMaps;
        if (screenMapStore != null && runAftermath.getOrigin() == RunOrigin.Ui) {
            ScreenMapBuilder screenMapBuilder = new ScreenMapBuilder();
            String runId = runAftermath.getRunId();
            if (runId == null) {
                runId = "";
            }
            Map<String, ScreenGraph> mapApply = screenMapBuilder.apply(runId, list);
            return (!mapApply.isEmpty() && (objGuarded = guarded(Unit.INSTANCE, new AnonymousClass2(screenMapStore, mapApply, null), continuation)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objGuarded : Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.RunLearning$growGraphs$2, reason: invalid class name */
    /* JADX INFO: compiled from: RunLearning.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.RunLearning$growGraphs$2", f = "RunLearning.kt", i = {}, l = {223}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ Map<String, ScreenGraph> $fragments;
        final /* synthetic */ ScreenMapStore $store;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(ScreenMapStore screenMapStore, Map<String, ScreenGraph> map, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$store = screenMapStore;
            this.$fragments = map;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass2(this.$store, this.$fragments, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.task.RunLearning$growGraphs$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: RunLearning.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.task.RunLearning$growGraphs$2$1", f = "RunLearning.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Map<String, ScreenGraph> $fragments;
            final /* synthetic */ ScreenMapStore $store;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(ScreenMapStore screenMapStore, Map<String, ScreenGraph> map, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$store = screenMapStore;
                this.$fragments = map;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$store, this.$fragments, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ScreenMapGrower.INSTANCE.grow(this.$store, this.$fragments);
                return Unit.INSTANCE;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(this.$store, this.$fragments, null), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: RunLearning.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JR\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u001c\u0010\b\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\t2\u001c\u0010\f\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\tH\u0086@¢\u0006\u0002\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/wangzan101/mika/task/RunLearning$Companion;", "", "<init>", "()V", "launchAfter", "Lkotlinx/coroutines/Job;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "notify", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "learn", "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        public final Object launchAfter(CoroutineScope coroutineScope, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Function1<? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Job> continuation) {
            RunLearning$Companion$launchAfter$1 runLearning$Companion$launchAfter$1;
            if (continuation instanceof RunLearning$Companion$launchAfter$1) {
                runLearning$Companion$launchAfter$1 = (RunLearning$Companion$launchAfter$1) continuation;
                if ((runLearning$Companion$launchAfter$1.label & Integer.MIN_VALUE) != 0) {
                    runLearning$Companion$launchAfter$1.label -= Integer.MIN_VALUE;
                } else {
                    runLearning$Companion$launchAfter$1 = new RunLearning$Companion$launchAfter$1(this, continuation);
                }
            } else {
                runLearning$Companion$launchAfter$1 = new RunLearning$Companion$launchAfter$1(this, continuation);
            }
            Object obj = runLearning$Companion$launchAfter$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = runLearning$Companion$launchAfter$1.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                runLearning$Companion$launchAfter$1.L$0 = coroutineScope;
                runLearning$Companion$launchAfter$1.L$1 = function2;
                runLearning$Companion$launchAfter$1.label = 1;
                if (function1.invoke(runLearning$Companion$launchAfter$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                function2 = (Function1) runLearning$Companion$launchAfter$1.L$1;
                coroutineScope = (CoroutineScope) runLearning$Companion$launchAfter$1.L$0;
                ResultKt.throwOnFailure(obj);
            }
            return BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new RunLearning$Companion$launchAfter$2(function2, null), 3, null);
        }
    }
}

package com.wangzan101.mika.core.learn.teach;

import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.learn.memory.SensitiveFilter;
import com.wangzan101.mika.core.learn.skills.PersonalSkill;
import com.wangzan101.mika.core.learn.skills.PersonalSkills;
import com.wangzan101.mika.core.learn.skills.SkillDrafter;
import com.wangzan101.mika.core.learn.skills.SkillStatus;
import com.wangzan101.mika.core.model.Author;
import com.wangzan101.mika.core.model.ChatModel;
import com.wangzan101.mika.core.model.Message;
import com.wangzan101.mika.core.model.ModelReply;
import com.wangzan101.mika.core.model.Part;
import com.wangzan101.mika.core.model.Role;
import com.wangzan101.mika.core.model.ToolSpec;
import com.wangzan101.mika.core.prompt.Prompts;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.task.TaskService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: Teach.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001%B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u001e\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0005J\u000e\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u0005Jl\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00052\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u00152\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000f0\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0086@¢\u0006\u0002\u0010\u001cJ(\u0010\u001d\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0082@¢\u0006\u0002\u0010\u001eJ$\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00052\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000f0\u0019H\u0002J \u0010\"\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u0005H\u0002¨\u0006&"}, d2 = {"Lcom/wangzan101/mika/core/learn/teach/TeachDraft;", "", "<init>", "()V", "request", "", "session", "Lcom/wangzan101/mika/core/learn/teach/TeachSession;", "route", "Lcom/wangzan101/mika/core/learn/teach/TeachRoute;", "assemble", "name", "ensureCaveats", "md", "acceptsModel", "", "draft", "Lcom/wangzan101/mika/core/learn/teach/TeachDraft$Result;", ProviderStore.USE_MODEL, "Lcom/wangzan101/mika/core/model/ChatModel;", "toolNames", "", "scriptTool", "runnableScripts", "nameTaken", "Lkotlin/Function1;", "nowMs", "", "(Lcom/wangzan101/mika/core/learn/teach/TeachSession;Lcom/wangzan101/mika/core/learn/teach/TeachRoute;Lcom/wangzan101/mika/core/model/ChatModel;Ljava/util/Set;Ljava/lang/String;Ljava/util/Set;Lkotlin/jvm/functions/Function1;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ask", "(Lcom/wangzan101/mika/core/model/ChatModel;Lcom/wangzan101/mika/core/learn/teach/TeachSession;Lcom/wangzan101/mika/core/learn/teach/TeachRoute;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "freshName", "id", "taken", "insertBefore", "headingPrefix", "line", "Result", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TeachDraft {
    public static final TeachDraft INSTANCE = new TeachDraft();

    /* JADX INFO: renamed from: com.wangzan101.mika.core.learn.teach.TeachDraft$ask$1, reason: invalid class name */
    /* JADX INFO: compiled from: Teach.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.learn.teach.TeachDraft", f = "Teach.kt", i = {}, l = {447}, m = "ask", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TeachDraft.this.ask(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.learn.teach.TeachDraft$draft$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Teach.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.learn.teach.TeachDraft", f = "Teach.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {414}, m = "draft", n = {"session", "route", "toolNames", "scriptTool", "runnableScripts", "nameTaken", "nowMs"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0"})
    static final class C13741 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C13741(Continuation<? super C13741> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TeachDraft.this.draft(null, null, null, null, null, null, null, 0L, this);
        }
    }

    private TeachDraft() {
    }

    /* JADX INFO: compiled from: Teach.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/core/learn/teach/TeachDraft$Result;", "", KnowledgeIndex.SKILL, "Lcom/wangzan101/mika/core/learn/skills/PersonalSkill;", "byModel", "", "<init>", "(Lcom/wangzan101/mika/core/learn/skills/PersonalSkill;Z)V", "getSkill", "()Lcom/wangzan101/mika/core/learn/skills/PersonalSkill;", "getByModel", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Result {
        private final boolean byModel;
        private final PersonalSkill skill;

        public static /* synthetic */ Result copy$default(Result result, PersonalSkill personalSkill, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                personalSkill = result.skill;
            }
            if ((i & 2) != 0) {
                z = result.byModel;
            }
            return result.copy(personalSkill, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PersonalSkill getSkill() {
            return this.skill;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getByModel() {
            return this.byModel;
        }

        public final Result copy(PersonalSkill skill, boolean byModel) {
            Intrinsics.checkNotNullParameter(skill, "skill");
            return new Result(skill, byModel);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Result)) {
                return false;
            }
            Result result = (Result) other;
            return Intrinsics.areEqual(this.skill, result.skill) && this.byModel == result.byModel;
        }

        public int hashCode() {
            return (this.skill.hashCode() * 31) + Boolean.hashCode(this.byModel);
        }

        public String toString() {
            return "Result(skill=" + this.skill + ", byModel=" + this.byModel + ")";
        }

        public Result(PersonalSkill skill, boolean z) {
            Intrinsics.checkNotNullParameter(skill, "skill");
            this.skill = skill;
            this.byModel = z;
        }

        public final boolean getByModel() {
            return this.byModel;
        }

        public final PersonalSkill getSkill() {
            return this.skill;
        }
    }

    public final String request(TeachSession session, TeachRoute route) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(route, "route");
        StringBuilder sb = new StringBuilder();
        sb.append("目标:" + TeachKt.plain(session.getGoal())).append("\n这是同一次人工示范折叠后的路线。回桌面、找图标、打开浏览器这类只因为人在做才有的动作已经省略。\n");
        for (RouteApp routeApp : route.getApps()) {
            sb.append("App: " + routeApp.getLabel() + "(" + routeApp.getPackageName() + ")" + (routeApp.getBrowser() ? "，是这台手机的默认浏览器" : "")).append('\n');
        }
        if (!route.getFolded().isEmpty()) {
            sb.append("已按 Mika 的直达能力省掉:" + CollectionsKt.joinToString$default(route.getFolded(), "；", null, null, 0, null, null, 62, null)).append('\n');
        }
        sb.append("整理规则:\n- 回桌面、找图标、点开 App 只是人在做:Mika 直接打开 App,不要写桌面和图标。\n- 打开浏览器、点地址栏、输入、点搜索:写成「直接打开 <链接>」或「在 <站点> 搜索」;链接和关键词由使用时的请求提供,示范里没有保存。\n- 点输入框、输入、提交:合成一步「输入 <内容> 并提交」。\n- 只写真正决定结果的入口、具体按钮、选项、判据和停手条件;等待、重复滚动、无意义返回不写。\n输入的文字没有保存。不要编造坐标、密码、验证码或支付内容。\n每一步都来自同一次示范。来源只有观察到的、你改成的、你说明的。没有写到的入口不能推断成不存在。\n");
        if (session.getTruncated()) {
            sb.append("步骤较多，只保留了前 " + session.getSteps().size() + " 步。").append('\n');
        }
        int i = 0;
        for (Object obj : route.getSteps()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            sb.append(i2 + ". " + ((RouteStep) obj).getText()).append('\n');
            i = i2;
        }
        List<TeachStep> steps = session.getSteps();
        if ((steps instanceof Collection) && steps.isEmpty()) {
            sb.append("没有需要用户另作说明的步骤。\n");
        } else {
            Iterator<T> it = steps.iterator();
            while (it.hasNext()) {
                if (((TeachStep) it.next()).getNeedsClarification()) {
                }
            }
            sb.append("没有需要用户另作说明的步骤。\n");
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence assemble$lambda$5(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "\"" + it + "\"";
    }

    public final String assemble(TeachSession session, TeachRoute route, String name) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(route, "route");
        Intrinsics.checkNotNullParameter(name, "name");
        List<RouteApp> apps = route.getApps();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(apps, 10));
        Iterator<T> it = apps.iterator();
        while (it.hasNext()) {
            arrayList.add(((RouteApp) it.next()).getPackageName());
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.take(CollectionsKt.distinct(arrayList), 8), ", ", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.learn.teach.TeachDraft$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TeachDraft.assemble$lambda$5((String) obj);
            }
        }, 30, null);
        List<TeachStep> steps = session.getSteps();
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it2 = steps.iterator();
        while (it2.hasNext()) {
            String explanation = ((TeachStep) it2.next()).getExplanation();
            if (explanation != null) {
                arrayList2.add(explanation);
            }
        }
        ArrayList arrayList3 = arrayList2;
        StringBuilder sb = new StringBuilder("## 入口\n");
        sb.append("适用：" + TeachKt.plain(session.getGoal())).append('\n');
        RouteApp routeApp = (RouteApp) CollectionsKt.firstOrNull((List) route.getApps());
        if (routeApp != null) {
            sb.append("Mika 直接打开 " + routeApp.getLabel() + "（" + routeApp.getPackageName() + "）。只把这次真正出现过的界面当前置条件。").append('\n');
        } else {
            sb.append("这次没有留下可用的 App 入口。只把这次真正出现过的界面当前置条件。\n");
        }
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            sb.append("[你说明的] " + ((String) it3.next())).append('\n');
        }
        sb.append("来源只分三种：观察到的、你说明的、以及标明为推测的。这份由本机按示范路线整理，没有另作推测。\n## 步骤\n");
        if (route.getSteps().isEmpty()) {
            sb.append("（没有留下可看的步骤）\n");
        }
        int i = 0;
        for (Object obj : route.getSteps()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            sb.append(i2 + ". " + ((RouteStep) obj).getText()).append('\n');
            i = i2;
        }
        sb.append("这些是入口线索和操作策略，不是坐标宏。\n这次示范没走到的入口，不能据此认为那个入口不存在。\n## 容易出错的地方\n");
        List<TeachStep> steps2 = session.getSteps();
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : steps2) {
            if (((TeachStep) obj2).getInsufficient()) {
                arrayList4.add(obj2);
            }
        }
        ArrayList arrayList5 = arrayList4;
        if (arrayList5.isEmpty()) {
            sb.append("这次留下的步骤都有界面名字或窗口。\n");
        } else {
            sb.append("有 " + arrayList5.size() + " 步信息不足，不能改写成点击某个坐标。").append('\n');
        }
        if (session.getTruncated()) {
            sb.append("后面的操作没有逐条留下。\n");
        }
        sb.append("这次示范没走到的入口，不能据此认为那个入口不存在。\n## 怎样算办成(核实证据)\n");
        TeachStep teachStep = (TeachStep) CollectionsKt.lastOrNull((List) session.getSteps());
        if (teachStep != null) {
            String packageName = teachStep.getPackageName();
            if (packageName == null) {
                packageName = "";
            }
            String window = teachStep.getWindow();
            sb.append("[观察到] 示范结束时停在 " + packageName + StringUtils.SPACE + (window != null ? window : "") + "。").append('\n');
        }
        sb.append("Mika 还没有试跑成功。\n## 什么时候停下交给用户\n当前界面看不出上面写的入口或前置条件时，停止套用这份技能，改用平常的查看和询问。\n涉及付款、发送或下单时停下来交给用户。\n");
        String string = sb.toString();
        StringBuilder sb2 = new StringBuilder("---\n");
        sb2.append("name: " + name).append('\n');
        String goal = session.getGoal();
        if (StringsKt.isBlank(goal)) {
            goal = "示范";
        }
        sb2.append("display: " + TeachKt.yaml(StringsKt.take(goal, 24))).append('\n');
        String goal2 = session.getGoal();
        if (StringsKt.isBlank(goal2)) {
            goal2 = "从一次人工示范记下的入口和做法";
        }
        sb2.append("description: " + TeachKt.yaml(StringsKt.take(goal2, 80))).append('\n');
        sb2.append("apps: [" + strJoinToString$default + "]").append("\naliases: []\nsource: demonstrated\n");
        sb2.append("learned_from: teach:" + session.getId()).append("\n---\n");
        sb2.append(StringsKt.trim((CharSequence) string).toString());
        return ensureCaveats(sb2.toString());
    }

    public final String ensureCaveats(String md) {
        Intrinsics.checkNotNullParameter(md, "md");
        if (!StringsKt.contains$default((CharSequence) md, (CharSequence) TeachSkill.NOT_ABSENT, false, 2, (Object) null)) {
            md = insertBefore(md, "怎样算办成", TeachSkill.NOT_ABSENT);
        }
        if (!StringsKt.contains$default((CharSequence) md, (CharSequence) TeachSkill.NOT_TRIAL_RUN, false, 2, (Object) null)) {
            md = insertBefore(md, "什么时候停下交给用户", TeachSkill.NOT_TRIAL_RUN);
        }
        String str = md;
        if (StringsKt.contains$default((CharSequence) str, (CharSequence) TeachSkill.STOP_IF_UNMATCHED, false, 2, (Object) null)) {
            return md;
        }
        return StringsKt.trimEnd((CharSequence) str).toString() + "\n当前界面看不出上面写的入口或前置条件时，停止套用这份技能，改用平常的查看和询问。";
    }

    public final boolean acceptsModel(String md) {
        Intrinsics.checkNotNullParameter(md, "md");
        String str = md;
        return (!StringsKt.contains$default((CharSequence) str, (CharSequence) "试跑成功", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str, (CharSequence) TeachSkill.NOT_TRIAL_RUN, false, 2, (Object) null)) && SensitiveFilter.INSTANCE.hit(md) == null;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00f6 A[PHI: r5 r6 r7 r10 r11 r12 r13
  0x00f6: PHI (r5v5 com.wangzan101.mika.core.learn.teach.TeachSession) = 
  (r5v3 com.wangzan101.mika.core.learn.teach.TeachSession)
  (r5v7 com.wangzan101.mika.core.learn.teach.TeachSession)
  (r5v7 com.wangzan101.mika.core.learn.teach.TeachSession)
  (r5v7 com.wangzan101.mika.core.learn.teach.TeachSession)
 binds: [B:40:0x00e9, B:33:0x00c3, B:35:0x00d9, B:38:0x00e6] A[DONT_GENERATE, DONT_INLINE]
  0x00f6: PHI (r6v3 java.util.Set<java.lang.String>) = 
  (r6v1 java.util.Set<java.lang.String>)
  (r6v5 java.util.Set<java.lang.String>)
  (r6v5 java.util.Set<java.lang.String>)
  (r6v5 java.util.Set<java.lang.String>)
 binds: [B:40:0x00e9, B:33:0x00c3, B:35:0x00d9, B:38:0x00e6] A[DONT_GENERATE, DONT_INLINE]
  0x00f6: PHI (r7v12 java.util.Set<java.lang.String>) = 
  (r7v6 java.util.Set<java.lang.String>)
  (r7v14 java.util.Set<java.lang.String>)
  (r7v14 java.util.Set<java.lang.String>)
  (r7v14 java.util.Set<java.lang.String>)
 binds: [B:40:0x00e9, B:33:0x00c3, B:35:0x00d9, B:38:0x00e6] A[DONT_GENERATE, DONT_INLINE]
  0x00f6: PHI (r10v3 java.lang.String) = (r10v0 java.lang.String), (r10v5 java.lang.String), (r10v5 java.lang.String), (r10v5 java.lang.String) binds: [B:40:0x00e9, B:33:0x00c3, B:35:0x00d9, B:38:0x00e6] A[DONT_GENERATE, DONT_INLINE]
  0x00f6: PHI (r11v5 com.wangzan101.mika.core.learn.teach.TeachRoute) = 
  (r11v1 com.wangzan101.mika.core.learn.teach.TeachRoute)
  (r11v7 com.wangzan101.mika.core.learn.teach.TeachRoute)
  (r11v7 com.wangzan101.mika.core.learn.teach.TeachRoute)
  (r11v7 com.wangzan101.mika.core.learn.teach.TeachRoute)
 binds: [B:40:0x00e9, B:33:0x00c3, B:35:0x00d9, B:38:0x00e6] A[DONT_GENERATE, DONT_INLINE]
  0x00f6: PHI (r12v3 kotlin.jvm.functions.Function1<? super java.lang.String, java.lang.Boolean>) = 
  (r12v0 kotlin.jvm.functions.Function1<? super java.lang.String, java.lang.Boolean>)
  (r12v5 kotlin.jvm.functions.Function1<? super java.lang.String, java.lang.Boolean>)
  (r12v5 kotlin.jvm.functions.Function1<? super java.lang.String, java.lang.Boolean>)
  (r12v5 kotlin.jvm.functions.Function1<? super java.lang.String, java.lang.Boolean>)
 binds: [B:40:0x00e9, B:33:0x00c3, B:35:0x00d9, B:38:0x00e6] A[DONT_GENERATE, DONT_INLINE]
  0x00f6: PHI (r13v3 long) = (r13v0 long), (r13v6 long), (r13v6 long), (r13v6 long) binds: [B:40:0x00e9, B:33:0x00c3, B:35:0x00d9, B:38:0x00e6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:44:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:45:0x0102  */
    /* JADX WARN: Code duplicated, block: B:50:0x010e  */
    /* JADX WARN: Code duplicated, block: B:53:0x0112  */
    /* JADX WARN: Code duplicated, block: B:56:0x011e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:57:0x011f  */
    /* JADX WARN: Code duplicated, block: B:59:0x015a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:60:0x015b  */
    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    public final Object draft(TeachSession teachSession, TeachRoute teachRoute, ChatModel chatModel, Set<String> set, String str, Set<String> set2, Function1<? super String, Boolean> function1, long j, Continuation<? super Result> continuation) {
        C13741 c13741;
        Set<String> set3;
        String str2;
        Function1<? super String, Boolean> function2;
        long j2;
        TeachSession teachSession2;
        Set<String> set4;
        TeachRoute teachRoute2;
        String strEnsureCaveats;
        long j3;
        String strAssemble;
        boolean z;
        String strFreshName;
        String strWithField;
        if (continuation instanceof C13741) {
            c13741 = (C13741) continuation;
            if ((c13741.label & Integer.MIN_VALUE) != 0) {
                c13741.label -= Integer.MIN_VALUE;
            } else {
                c13741 = new C13741(continuation);
            }
        } else {
            c13741 = new C13741(continuation);
        }
        Object objAsk = c13741.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c13741.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objAsk);
            List<RouteStep> steps = teachRoute.getSteps();
            if (!(steps instanceof Collection) || !steps.isEmpty()) {
                Iterator<T> it = steps.iterator();
                while (it.hasNext()) {
                    if (((RouteStep) it.next()).getKind() != null) {
                        if (!TeachKt.teachGoalAccepted(teachSession.getGoal())) {
                            break;
                        }
                        if (chatModel != null) {
                            TeachDraft teachDraft = INSTANCE;
                            c13741.L$0 = teachSession;
                            c13741.L$1 = teachRoute;
                            set3 = set;
                            c13741.L$2 = set3;
                            str2 = str;
                            c13741.L$3 = str2;
                            c13741.L$4 = set2;
                            function2 = function1;
                            c13741.L$5 = function2;
                            j2 = j;
                            c13741.J$0 = j2;
                            c13741.label = 1;
                            objAsk = teachDraft.ask(chatModel, teachSession, teachRoute, c13741);
                            if (objAsk == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            teachSession2 = teachSession;
                            set4 = set2;
                            teachRoute2 = teachRoute;
                        } else {
                            set3 = set;
                            str2 = str;
                            function2 = function1;
                            j2 = j;
                            teachSession2 = teachSession;
                            set4 = set2;
                            teachRoute2 = teachRoute;
                        }
                        strEnsureCaveats = null;
                        j3 = j2;
                        if (strEnsureCaveats == null) {
                            strAssemble = assemble(teachSession2, teachRoute2, "placeholder");
                        } else {
                            strAssemble = strEnsureCaveats;
                        }
                        z = strEnsureCaveats == null && SkillDrafter.INSTANCE.validate(strAssemble, set3, str2, set4) == null;
                        if (!z) {
                            strAssemble = assemble(teachSession2, teachRoute2, "placeholder");
                        }
                        if (SkillDrafter.INSTANCE.validate(strAssemble, set3, str2, set4) != null) {
                            return null;
                        }
                        strFreshName = freshName(teachSession2.getId(), function2);
                        strWithField = PersonalSkills.INSTANCE.withField(PersonalSkills.INSTANCE.withField(PersonalSkills.INSTANCE.withName(strAssemble, strFreshName), TaskService.EXTRA_SOURCE, TeachSkill.SOURCE), "learned_from", TeachSkill.PREFIX + teachSession2.getId());
                        if (SkillDrafter.INSTANCE.validate(strWithField, set3, str2, set4) != null) {
                            return null;
                        }
                        return new Result(new PersonalSkill(strFreshName, strWithField, SkillStatus.pending, TeachSkill.PREFIX + teachSession2.getId(), null, j3, CollectionsKt.emptyList(), null, TeachSkill.SOURCE, 128, null), z);
                    }
                }
            }
            return null;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        long j4 = c13741.J$0;
        Function1<? super String, Boolean> function3 = (Function1) c13741.L$5;
        set4 = (Set) c13741.L$4;
        String str3 = (String) c13741.L$3;
        Set<String> set5 = (Set) c13741.L$2;
        teachRoute2 = (TeachRoute) c13741.L$1;
        teachSession2 = (TeachSession) c13741.L$0;
        ResultKt.throwOnFailure(objAsk);
        j2 = j4;
        function2 = function3;
        str2 = str3;
        set3 = set5;
        String str4 = (String) objAsk;
        if (str4 != null) {
            String strWithoutField = PersonalSkills.INSTANCE.withoutField(SkillDrafter.INSTANCE.stripFence(str4), "updates");
            TeachDraft teachDraft2 = INSTANCE;
            if (teachDraft2.acceptsModel(strWithoutField)) {
                strEnsureCaveats = teachDraft2.ensureCaveats(strWithoutField);
                if (SkillDrafter.INSTANCE.validate(strEnsureCaveats, set3, str2, set4) != null) {
                    strEnsureCaveats = null;
                }
            } else {
                strEnsureCaveats = null;
            }
        } else {
            strEnsureCaveats = null;
        }
        j3 = j2;
        if (strEnsureCaveats == null) {
            strAssemble = assemble(teachSession2, teachRoute2, "placeholder");
        } else {
            strAssemble = strEnsureCaveats;
        }
        if (strEnsureCaveats == null) {
        }
        if (!z) {
            strAssemble = assemble(teachSession2, teachRoute2, "placeholder");
        }
        if (SkillDrafter.INSTANCE.validate(strAssemble, set3, str2, set4) != null) {
            return null;
        }
        strFreshName = freshName(teachSession2.getId(), function2);
        strWithField = PersonalSkills.INSTANCE.withField(PersonalSkills.INSTANCE.withField(PersonalSkills.INSTANCE.withName(strAssemble, strFreshName), TaskService.EXTRA_SOURCE, TeachSkill.SOURCE), "learned_from", TeachSkill.PREFIX + teachSession2.getId());
        if (SkillDrafter.INSTANCE.validate(strWithField, set3, str2, set4) != null) {
            return null;
        }
        return new Result(new PersonalSkill(strFreshName, strWithField, SkillStatus.pending, TeachSkill.PREFIX + teachSession2.getId(), null, j3, CollectionsKt.emptyList(), null, TeachSkill.SOURCE, 128, null), z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object ask(ChatModel chatModel, TeachSession teachSession, TeachRoute teachRoute, Continuation<? super String> continuation) {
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
        Object objComplete = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objComplete);
                String strRole = Prompts.INSTANCE.role("teach_skill");
                List<Message> listListOf = CollectionsKt.listOf(new Message(Role.User, CollectionsKt.listOf(new Part.Text(request(teachSession, teachRoute))), Author.Mika, false, 8, null));
                List<ToolSpec> listEmptyList = CollectionsKt.emptyList();
                anonymousClass1.label = 1;
                objComplete = chatModel.complete(strRole, listListOf, listEmptyList, anonymousClass1);
                if (objComplete == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objComplete);
            }
            List<Part> parts = ((ModelReply) objComplete).getParts();
            ArrayList arrayList = new ArrayList();
            for (Object obj : parts) {
                if (obj instanceof Part.Text) {
                    arrayList.add(obj);
                }
            }
            String string = StringsKt.trim((CharSequence) CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.learn.teach.TeachDraft$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return TeachDraft.ask$lambda$18((Part.Text) obj2);
                }
            }, 30, null)).toString();
            if (string.length() > 0) {
                return string;
            }
            return null;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence ask$lambda$18(Part.Text it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    private final String freshName(String id, Function1<? super String, Boolean> taken) {
        String str = "demo-" + StringsKt.take(id, 8);
        if (!taken.invoke(str).booleanValue()) {
            return str;
        }
        int i = 2;
        while (taken.invoke(str + "-" + i).booleanValue() && i < 50) {
            i++;
        }
        return str + "-" + i;
    }

    private final String insertBefore(String md, String headingPrefix, String line) {
        List mutableList = CollectionsKt.toMutableList((Collection) StringsKt.split$default((CharSequence) StringsKt.replace$default(md, "\r\n", StringUtils.LF, false, 4, (Object) null), new String[]{StringUtils.LF}, false, 0, 6, (Object) null));
        Iterator it = mutableList.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            String str = (String) it.next();
            if (StringsKt.startsWith$default(StringsKt.trimStart((CharSequence) str).toString(), "## " + headingPrefix, false, 2, (Object) null) || StringsKt.startsWith$default(StringsKt.trimStart((CharSequence) str).toString(), "##" + headingPrefix, false, 2, (Object) null)) {
                break;
            }
            i++;
        }
        if (i < 0) {
            return StringsKt.trimEnd((CharSequence) md).toString() + StringUtils.LF + line;
        }
        mutableList.add(i, line);
        return CollectionsKt.joinToString$default(mutableList, StringUtils.LF, null, null, 0, null, null, 62, null);
    }
}

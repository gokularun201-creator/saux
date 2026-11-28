package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.model.ModelError;
import com.wangzan101.mika.core.safety.guard.GuardVerdict;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.tool.Outcome;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: StopRules.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0018\u0010\n\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\fJ\u0016\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\u0012\u001a\u00020\u000eJ\u0006\u0010\u0013\u001a\u00020\u000eJ\u000e\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\t¨\u0006\u0019"}, d2 = {"Lcom/wangzan101/mika/core/agent/StopRules;", "", "<init>", "()V", "afterAction", "Lcom/wangzan101/mika/core/agent/TaskState;", "outcome", "Lcom/wangzan101/mika/core/tool/Outcome;", "stop", "Lcom/wangzan101/mika/core/safety/guard/GuardVerdict;", "afterFinalTurn", "maxSteps", "", "stepLimit", "Lcom/wangzan101/mika/core/agent/TaskState$Failed;", "closeoutFailed", HelperHandoff.KEY_REASON, "Lcom/wangzan101/mika/core/agent/Closeout;", "noAnswer", "toolCallAsText", "modelFailed", "e", "", "guard", "v", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StopRules {
    public static final StopRules INSTANCE = new StopRules();

    /* JADX INFO: compiled from: StopRules.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Closeout.values().length];
            try {
                iArr[Closeout.StepLimit.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Closeout.Completed.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Closeout.NoNewData.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private StopRules() {
    }

    public final TaskState afterAction(Outcome outcome, GuardVerdict stop) {
        if (outcome instanceof Outcome.Failure) {
            return new TaskState.Failed(((Outcome.Failure) outcome).getMessage(), FailKind.GaveUp, null, 4, null);
        }
        return stop != null ? guard(stop) : null;
    }

    public final TaskState afterFinalTurn(Outcome outcome, int maxSteps) {
        return outcome instanceof Outcome.Failure ? new TaskState.Failed(((Outcome.Failure) outcome).getMessage(), FailKind.GaveUp, null, 4, null) : stepLimit(maxSteps);
    }

    public final TaskState.Failed stepLimit(int maxSteps) {
        return new TaskState.Failed("已达到 " + maxSteps + " 步上限,任务没有完成。", FailKind.StepLimit, null, 4, null);
    }

    public final TaskState.Failed closeoutFailed(Closeout reason, int maxSteps) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        int i = WhenMappings.$EnumSwitchMapping$0[reason.ordinal()];
        if (i == 1) {
            return stepLimit(maxSteps);
        }
        if (i == 2) {
            return new TaskState.Failed("任务进度已经完成,但模型没有给出结果。", FailKind.Model, null, 4, null);
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return new TaskState.Failed("连续 3 次没有读到新数据,任务已停止。", FailKind.Guard, null, 4, null);
    }

    public final TaskState.Failed noAnswer() {
        return new TaskState.Failed("模型停止了操作,没有给出回答。", FailKind.Model, null, 4, null);
    }

    public final TaskState.Failed toolCallAsText() {
        return new TaskState.Failed("模型的工具调用没有被服务端识别,原样作为文字返回了,没能执行。", FailKind.Model, null, 4, null);
    }

    public final TaskState.Failed modelFailed(Throwable e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (!(e instanceof ModelError.TaskBudgetExceeded) && !(e instanceof ModelError.DailyBudgetExceeded) && !(e instanceof ModelError.ProactiveBudgetExceeded)) {
            if (e instanceof ModelError.RateLimited) {
                return new TaskState.Failed(StopRulesKt.userReason((ModelError) e), FailKind.Model, FailureCode.ModelRateLimited);
            }
            if (e instanceof ModelError) {
                return new TaskState.Failed(StopRulesKt.userReason((ModelError) e), FailKind.Model, null, 4, null);
            }
            String message = e.getMessage();
            if (message == null) {
                message = Reflection.getOrCreateKotlinClass(e.getClass()).getSimpleName();
            }
            return new TaskState.Failed("模型调用异常:" + message, FailKind.Model, null, 4, null);
        }
        return new TaskState.Failed(StopRulesKt.userReason((ModelError) e), FailKind.TokenLimit, null, 4, null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:27:0x0069  */
    /*  JADX ERROR: UnsupportedOperationException in pass: SwitchBreakVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1092)
        	at jadx.core.dex.visitors.regions.SwitchBreakVisitor$BaseSwitchRegionVisitor.leaveRegion(SwitchBreakVisitor.java:210)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.SwitchBreakVisitor$IterativeSwitchRegionVisitor.leaveRegion(SwitchBreakVisitor.java:177)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.SwitchBreakVisitor.runSwitchTraverse(SwitchBreakVisitor.java:52)
        	at jadx.core.dex.visitors.regions.SwitchBreakVisitor.visit(SwitchBreakVisitor.java:45)
        */
    public final com.wangzan101.mika.core.agent.TaskState.Failed guard(com.wangzan101.mika.core.safety.guard.GuardVerdict r8) {
        /*
            r7 = this;
            java.lang.String r7 = "v"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r7)
            kotlinx.serialization.json.JsonObject r7 = r8.getEvidence()
            java.lang.String r0 = "treeBlind"
            java.lang.Object r7 = r7.get(r0)
            r0 = 1
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            kotlinx.serialization.json.JsonPrimitive r0 = kotlinx.serialization.json.JsonElementKt.JsonPrimitive(r0)
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r0)
            java.lang.String r0 = r8.getCode()
            int r1 = r0.hashCode()
            switch(r1) {
                case -1344876821: goto L58;
                case -1113672787: goto L4c;
                case 854575374: goto L40;
                case 963417694: goto L34;
                case 1207493916: goto L28;
                default: goto L27;
            }
        L27:
            goto L69
        L28:
            java.lang.String r7 = "sandbox_loop"
            boolean r7 = r0.equals(r7)
            if (r7 != 0) goto L31
            goto L69
        L31:
            java.lang.String r7 = "同一条命令原样重复仍然失败"
            goto L6b
        L34:
            java.lang.String r7 = "too_many_failures"
            boolean r7 = r0.equals(r7)
            if (r7 != 0) goto L3d
            goto L69
        L3d:
            java.lang.String r7 = "操作连续失败"
            goto L6b
        L40:
            java.lang.String r7 = "repeating_action"
            boolean r7 = r0.equals(r7)
            if (r7 != 0) goto L49
            goto L69
        L49:
            java.lang.String r7 = "同一个操作反复执行仍没有效果"
            goto L6b
        L4c:
            java.lang.String r7 = "read_loop"
            boolean r7 = r0.equals(r7)
            if (r7 != 0) goto L55
            goto L69
        L55:
            java.lang.String r7 = "页面没有变化,反复读也读不出要找的内容"
            goto L6b
        L58:
            java.lang.String r1 = "no_progress"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L61
            goto L69
        L61:
            if (r7 == 0) goto L66
            java.lang.String r7 = "读不到这个界面的控件,点击和滑动画面也没有反应,该应用可能不响应 Mika 的自动化操作"
            goto L6b
        L66:
            java.lang.String r7 = "操作多次后画面一直没有变化"
            goto L6b
        L69:
            java.lang.String r7 = "触发了操作保护"
        L6b:
            com.wangzan101.mika.core.agent.TaskState$Failed r6 = new com.wangzan101.mika.core.agent.TaskState$Failed
            java.lang.String r8 = r8.getCode()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "已安全停止("
            r0.<init>(r1)
            java.lang.StringBuilder r8 = r0.append(r8)
            java.lang.String r0 = "):"
            java.lang.StringBuilder r8 = r8.append(r0)
            java.lang.StringBuilder r7 = r8.append(r7)
            java.lang.String r8 = "。"
            java.lang.StringBuilder r7 = r7.append(r8)
            java.lang.String r1 = r7.toString()
            com.wangzan101.mika.core.agent.FailKind r2 = com.wangzan101.mika.core.agent.FailKind.Guard
            r4 = 4
            r5 = 0
            r3 = 0
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.agent.StopRules.guard(com.wangzan101.mika.core.safety.guard.GuardVerdict):com.wangzan101.mika.core.agent.TaskState$Failed");
    }
}

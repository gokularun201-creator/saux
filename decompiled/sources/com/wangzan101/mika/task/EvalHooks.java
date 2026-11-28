package com.wangzan101.mika.task;

import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.core.cap.phone.OperatingPace;
import com.wangzan101.mika.core.safety.gate.ConfirmationRequest;
import com.wangzan101.mika.core.screen.uistate.PageDialog;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: EvalHooks.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u00108\u001a\u000209J\u0017\u0010:\u001a\u0004\u0018\u00010\u00062\u0006\u0010;\u001a\u00020<H\u0000¢\u0006\u0002\b=J\u0019\u0010>\u001a\u0004\u0018\u00010\u001f2\u0006\u0010;\u001a\u00020<H\u0000¢\u0006\u0004\b?\u0010@RV\u0010\u0004\u001a>\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u001b\u0012\u0019\u0012\u0004\u0012\u00020\u0006\u0018\u00010\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR(\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010$\u001a\u00020\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001e\u0010)\u001a\u0004\u0018\u00010\u001fX\u0086\u000e¢\u0006\u0010\n\u0002\u0010.\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001e\u0010/\u001a\u0004\u0018\u00010\u001fX\u0086\u000e¢\u0006\u0010\n\u0002\u0010.\u001a\u0004\b0\u0010+\"\u0004\b1\u0010-R\u001c\u00102\u001a\u0004\u0018\u000103X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107¨\u0006A"}, d2 = {"Lcom/wangzan101/mika/task/EvalHooks;", "", "<init>", "()V", "autoAnswer", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", PageDialog.PROMPT, "", "options", "getAutoAnswer", "()Lkotlin/jvm/functions/Function2;", "setAutoAnswer", "(Lkotlin/jvm/functions/Function2;)V", "onTakeover", "getOnTakeover", "()Ljava/lang/String;", "setOnTakeover", "(Ljava/lang/String;)V", "maxSteps", "", "getMaxSteps", "()Ljava/lang/Integer;", "setMaxSteps", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "autoDecideConfirmation", "Lkotlin/Function1;", "Lcom/wangzan101/mika/core/safety/gate/ConfirmationRequest;", "", "getAutoDecideConfirmation", "()Lkotlin/jvm/functions/Function1;", "setAutoDecideConfirmation", "(Lkotlin/jvm/functions/Function1;)V", "autoApproveSkillDrafts", "getAutoApproveSkillDrafts", "()Z", "setAutoApproveSkillDrafts", "(Z)V", "learnSkills", "getLearnSkills", "()Ljava/lang/Boolean;", "setLearnSkills", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "rememberMemory", "getRememberMemory", "setRememberMemory", "operatingPace", "Lcom/wangzan101/mika/core/cap/phone/OperatingPace;", "getOperatingPace", "()Lcom/wangzan101/mika/core/cap/phone/OperatingPace;", "setOperatingPace", "(Lcom/wangzan101/mika/core/cap/phone/OperatingPace;)V", "reset", "", "answerFor", "state", "Lcom/wangzan101/mika/core/agent/TaskState;", "answerFor$app_release", "decisionFor", "decisionFor$app_release", "(Lcom/wangzan101/mika/core/agent/TaskState;)Ljava/lang/Boolean;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EvalHooks {
    public static final int $stable = 8;
    private volatile Function2<? super String, ? super List<String>, String> autoAnswer;
    private volatile boolean autoApproveSkillDrafts;
    private volatile Function1<? super ConfirmationRequest, Boolean> autoDecideConfirmation;
    private volatile Boolean learnSkills;
    private volatile Integer maxSteps;
    private volatile String onTakeover = "cancel";
    private volatile OperatingPace operatingPace;
    private volatile Boolean rememberMemory;

    public final Function2<String, List<String>, String> getAutoAnswer() {
        return this.autoAnswer;
    }

    public final void setAutoAnswer(Function2<? super String, ? super List<String>, String> function2) {
        this.autoAnswer = function2;
    }

    public final String getOnTakeover() {
        return this.onTakeover;
    }

    public final void setOnTakeover(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.onTakeover = str;
    }

    public final Integer getMaxSteps() {
        return this.maxSteps;
    }

    public final void setMaxSteps(Integer num) {
        this.maxSteps = num;
    }

    public final Function1<ConfirmationRequest, Boolean> getAutoDecideConfirmation() {
        return this.autoDecideConfirmation;
    }

    public final void setAutoDecideConfirmation(Function1<? super ConfirmationRequest, Boolean> function1) {
        this.autoDecideConfirmation = function1;
    }

    public final boolean getAutoApproveSkillDrafts() {
        return this.autoApproveSkillDrafts;
    }

    public final void setAutoApproveSkillDrafts(boolean z) {
        this.autoApproveSkillDrafts = z;
    }

    public final Boolean getLearnSkills() {
        return this.learnSkills;
    }

    public final void setLearnSkills(Boolean bool) {
        this.learnSkills = bool;
    }

    public final Boolean getRememberMemory() {
        return this.rememberMemory;
    }

    public final void setRememberMemory(Boolean bool) {
        this.rememberMemory = bool;
    }

    public final OperatingPace getOperatingPace() {
        return this.operatingPace;
    }

    public final void setOperatingPace(OperatingPace operatingPace) {
        this.operatingPace = operatingPace;
    }

    public final void reset() {
        this.operatingPace = null;
        this.autoApproveSkillDrafts = false;
        this.learnSkills = null;
        this.rememberMemory = null;
        this.autoAnswer = null;
        this.onTakeover = "cancel";
        this.maxSteps = null;
        this.autoDecideConfirmation = null;
    }

    public final String answerFor$app_release(TaskState state) {
        Function2<? super String, ? super List<String>, String> function2;
        String strInvoke;
        String string;
        Intrinsics.checkNotNullParameter(state, "state");
        TaskState.WaitingInput waitingInput = state instanceof TaskState.WaitingInput ? (TaskState.WaitingInput) state : null;
        if (waitingInput == null || (function2 = this.autoAnswer) == null || (strInvoke = function2.invoke(waitingInput.getPrompt(), waitingInput.getOptions())) == null || (string = StringsKt.trim((CharSequence) strInvoke).toString()) == null || string.length() <= 0) {
            return null;
        }
        return string;
    }

    public final Boolean decisionFor$app_release(TaskState state) {
        Function1<? super ConfirmationRequest, Boolean> function1;
        Intrinsics.checkNotNullParameter(state, "state");
        TaskState.WaitingConfirmation waitingConfirmation = state instanceof TaskState.WaitingConfirmation ? (TaskState.WaitingConfirmation) state : null;
        if (waitingConfirmation == null || (function1 = this.autoDecideConfirmation) == null) {
            return null;
        }
        return function1.invoke(waitingConfirmation.getRequest());
    }
}

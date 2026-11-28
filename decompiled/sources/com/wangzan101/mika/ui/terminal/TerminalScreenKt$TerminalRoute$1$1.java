package com.wangzan101.mika.ui.terminal;

import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.MikaApp;
import com.wangzan101.mika.cap.sandbox.WorkspaceKey;
import com.wangzan101.mika.core.workspace.SandboxError;
import com.wangzan101.mika.settings.SkinSpec;
import com.wangzan101.mika.terminal.TerminalHub;
import com.wangzan101.mika.terminal.TerminalSession;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: TerminalScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.ui.terminal.TerminalScreenKt$TerminalRoute$1$1", f = "TerminalScreen.kt", i = {}, l = {81, SkinSpec.DEFAULT_SCRIM}, m = "invokeSuspend", n = {}, s = {})
final class TerminalScreenKt$TerminalRoute$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MikaApp $app;
    final /* synthetic */ String $conversationId;
    final /* synthetic */ MutableState<SandboxError> $error$delegate;
    final /* synthetic */ MutableState<Boolean> $opening$delegate;
    final /* synthetic */ MutableState<TerminalSession> $session$delegate;
    final /* synthetic */ String $title;
    final /* synthetic */ WorkspaceKey $workspaceKey;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TerminalScreenKt$TerminalRoute$1$1(WorkspaceKey workspaceKey, MikaApp mikaApp, String str, String str2, MutableState<TerminalSession> mutableState, MutableState<Boolean> mutableState2, MutableState<SandboxError> mutableState3, Continuation<? super TerminalScreenKt$TerminalRoute$1$1> continuation) {
        super(2, continuation);
        this.$workspaceKey = workspaceKey;
        this.$app = mikaApp;
        this.$title = str;
        this.$conversationId = str2;
        this.$session$delegate = mutableState;
        this.$opening$delegate = mutableState2;
        this.$error$delegate = mutableState3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TerminalScreenKt$TerminalRoute$1$1(this.$workspaceKey, this.$app, this.$title, this.$conversationId, this.$session$delegate, this.$opening$delegate, this.$error$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TerminalScreenKt$TerminalRoute$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableState<TerminalSession> mutableState;
        TerminalSession terminalSession;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (TerminalScreenKt.TerminalRoute$lambda$5(this.$session$delegate) != null) {
                        TerminalScreenKt.TerminalRoute$lambda$9(this.$opening$delegate, false);
                        return Unit.INSTANCE;
                    }
                    TerminalScreenKt.TerminalRoute$lambda$9(this.$opening$delegate, true);
                    this.$error$delegate.setValue(null);
                    MutableState<TerminalSession> mutableState2 = this.$session$delegate;
                    if (this.$workspaceKey != null) {
                        this.L$0 = mutableState2;
                        this.label = 1;
                        Object objOpenWorkspace$default = TerminalHub.openWorkspace$default(this.$app.getTerminals(), this.$workspaceKey, this.$title, 0, 0, this, 12, null);
                        if (objOpenWorkspace$default == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        mutableState = mutableState2;
                        obj = objOpenWorkspace$default;
                        terminalSession = (TerminalSession) obj;
                    } else {
                        TerminalHub terminals = this.$app.getTerminals();
                        String str = this.$conversationId;
                        if (str == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        this.L$0 = mutableState2;
                        this.label = 2;
                        Object objOpen$default = TerminalHub.open$default(terminals, str, this.$title, 0, 0, this, 12, null);
                        if (objOpen$default == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        mutableState = mutableState2;
                        obj = objOpen$default;
                        terminalSession = (TerminalSession) obj;
                    }
                } else if (i == 1) {
                    mutableState = (MutableState) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    terminalSession = (TerminalSession) obj;
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mutableState = (MutableState) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    terminalSession = (TerminalSession) obj;
                }
                mutableState.setValue(terminalSession);
            } catch (SandboxError e) {
                this.$error$delegate.setValue(e);
            } catch (Exception e2) {
                MutableState<SandboxError> mutableState3 = this.$error$delegate;
                String message = e2.getMessage();
                if (message == null) {
                    message = "terminal failed";
                }
                mutableState3.setValue(new SandboxError("terminal_failed", message, true));
            }
            TerminalScreenKt.TerminalRoute$lambda$9(this.$opening$delegate, false);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            TerminalScreenKt.TerminalRoute$lambda$9(this.$opening$delegate, false);
            throw th;
        }
    }
}

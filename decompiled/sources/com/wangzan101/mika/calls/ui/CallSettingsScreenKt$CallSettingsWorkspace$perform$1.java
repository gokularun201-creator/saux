package com.wangzan101.mika.calls.ui;

import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.calls.CallActionResult;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: CallSettingsScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.calls.ui.CallSettingsScreenKt$CallSettingsWorkspace$perform$1", f = "CallSettingsScreen.kt", i = {}, l = {TarConstants.CHKSUM_OFFSET}, m = "invokeSuspend", n = {}, s = {})
final class CallSettingsScreenKt$CallSettingsWorkspace$perform$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<Continuation<? super CallActionResult>, Object> $action;
    final /* synthetic */ MutableState<Boolean> $busy$delegate;
    final /* synthetic */ MutableState<Boolean> $controlBusy$delegate;
    final /* synthetic */ String $failureText;
    final /* synthetic */ MutableState<CallActionResult> $feedback$delegate;
    final /* synthetic */ MutableIntState $lastAction$delegate;
    final /* synthetic */ boolean $priority;
    final /* synthetic */ int $sequence;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    CallSettingsScreenKt$CallSettingsWorkspace$perform$1(Function1<? super Continuation<? super CallActionResult>, ? extends Object> function1, int i, String str, boolean z, MutableIntState mutableIntState, MutableState<CallActionResult> mutableState, MutableState<Boolean> mutableState2, MutableState<Boolean> mutableState3, Continuation<? super CallSettingsScreenKt$CallSettingsWorkspace$perform$1> continuation) {
        super(2, continuation);
        this.$action = function1;
        this.$sequence = i;
        this.$failureText = str;
        this.$priority = z;
        this.$lastAction$delegate = mutableIntState;
        this.$feedback$delegate = mutableState;
        this.$controlBusy$delegate = mutableState2;
        this.$busy$delegate = mutableState3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CallSettingsScreenKt$CallSettingsWorkspace$perform$1(this.$action, this.$sequence, this.$failureText, this.$priority, this.$lastAction$delegate, this.$feedback$delegate, this.$controlBusy$delegate, this.$busy$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CallSettingsScreenKt$CallSettingsWorkspace$perform$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0045  */
    /* JADX WARN: Undo finally extract visitor
    java.lang.NullPointerException: Cannot invoke "Object.hashCode()" because "this.second" is null
    	at jadx.core.utils.Pair.hashCode(Pair.java:35)
    	at java.base/java.util.HashMap.hash(HashMap.java:338)
    	at java.base/java.util.HashMap.getNode(HashMap.java:576)
    	at java.base/java.util.HashMap.containsKey(HashMap.java:602)
    	at jadx.core.dex.visitors.finaly.traverser.state.TraverserGlobalCommonState.hasBlocksBeenCached(TraverserGlobalCommonState.java:35)
    	at jadx.core.dex.visitors.finaly.traverser.handlers.MergePathActivePathTraverserHandler.handle(MergePathActivePathTraverserHandler.java:174)
    	at jadx.core.dex.visitors.finaly.traverser.handlers.AbstractActivePathTraverserHandler.process(AbstractActivePathTraverserHandler.java:19)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.processHandlerImplementations(TraverserController.java:43)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.advance(TraverserController.java:156)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.process(TraverserController.java:79)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.findCommonInsns(MarkFinallyVisitor.java:404)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.extractFinally(MarkFinallyVisitor.java:284)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.processTryBlock(MarkFinallyVisitor.java:202)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.visit(MarkFinallyVisitor.java:135)
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            try {
                try {
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Function1<Continuation<? super CallActionResult>, Object> function1 = this.$action;
                        this.label = 1;
                        obj = function1.invoke(this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    CallActionResult callActionResult = (CallActionResult) obj;
                    if (this.$sequence == CallSettingsScreenKt.CallSettingsWorkspace$lambda$37(this.$lastAction$delegate)) {
                        this.$feedback$delegate.setValue(callActionResult);
                    }
                    if (this.$priority) {
                        CallSettingsScreenKt.CallSettingsWorkspace$lambda$32(this.$controlBusy$delegate, false);
                    } else {
                        CallSettingsScreenKt.CallSettingsWorkspace$lambda$29(this.$busy$delegate, false);
                    }
                } catch (CancellationException e) {
                    throw e;
                }
            } catch (Exception unused) {
                if (this.$sequence == CallSettingsScreenKt.CallSettingsWorkspace$lambda$37(this.$lastAction$delegate)) {
                    this.$feedback$delegate.setValue(new CallActionResult(false, this.$failureText));
                }
                if (!this.$priority) {
                    CallSettingsScreenKt.CallSettingsWorkspace$lambda$29(this.$busy$delegate, false);
                }
            }
            return Unit.INSTANCE;
        } catch (Throwable th) {
            if (this.$priority) {
                CallSettingsScreenKt.CallSettingsWorkspace$lambda$32(this.$controlBusy$delegate, false);
            } else {
                CallSettingsScreenKt.CallSettingsWorkspace$lambda$29(this.$busy$delegate, false);
            }
            throw th;
        }
    }
}

package com.wangzan101.mika.voicecall.ui;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProduceStateScope;
import com.wangzan101.mika.chat.ui.ChatCopy;
import com.wangzan101.mika.voicecall.VoiceCallState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: VoiceCallPage.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/runtime/ProduceStateScope;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$rememberCallClock$clock$2$1", f = "VoiceCallPage.kt", i = {0, 0}, l = {242}, m = "invokeSuspend", n = {"$this$produceState", "startedAt"}, s = {"L$0", "J$0"})
final class VoiceCallPageKt$rememberCallClock$clock$2$1 extends SuspendLambda implements Function2<ProduceStateScope<String>, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<String> $last;
    final /* synthetic */ VoiceCallState $state;
    long J$0;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VoiceCallPageKt$rememberCallClock$clock$2$1(VoiceCallState voiceCallState, MutableState<String> mutableState, Continuation<? super VoiceCallPageKt$rememberCallClock$clock$2$1> continuation) {
        super(2, continuation);
        this.$state = voiceCallState;
        this.$last = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        VoiceCallPageKt$rememberCallClock$clock$2$1 voiceCallPageKt$rememberCallClock$clock$2$1 = new VoiceCallPageKt$rememberCallClock$clock$2$1(this.$state, this.$last, continuation);
        voiceCallPageKt$rememberCallClock$clock$2$1.L$0 = obj;
        return voiceCallPageKt$rememberCallClock$clock$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProduceStateScope<String> produceStateScope, Continuation<? super Unit> continuation) {
        return ((VoiceCallPageKt$rememberCallClock$clock$2$1) create(produceStateScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long startedAt;
        ProduceStateScope produceStateScope;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ProduceStateScope produceStateScope2 = (ProduceStateScope) this.L$0;
            VoiceCallState voiceCallState = this.$state;
            VoiceCallState.Active active = voiceCallState instanceof VoiceCallState.Active ? (VoiceCallState.Active) voiceCallState : null;
            if (active == null) {
                return Unit.INSTANCE;
            }
            startedAt = active.getStartedAt();
            produceStateScope = produceStateScope2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            startedAt = this.J$0;
            produceStateScope = (ProduceStateScope) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        do {
            produceStateScope.setValue(ChatCopy.INSTANCE.clock(System.currentTimeMillis() - startedAt));
            this.$last.setValue(produceStateScope.getValue());
            this.L$0 = produceStateScope;
            this.J$0 = startedAt;
            this.label = 1;
        } while (DelayKt.delay(250L, this) != coroutine_suspended);
        return coroutine_suspended;
    }
}

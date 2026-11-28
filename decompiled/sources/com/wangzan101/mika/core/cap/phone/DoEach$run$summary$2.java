package com.wangzan101.mika.core.cap.phone;

import androidx.appcompat.app.AppCompatDelegate;
import com.wangzan101.mika.core.model.Part;
import com.wangzan101.mika.core.tool.SubActions;
import com.wangzan101.mika.core.tool.ToolContext;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Ref;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: DoEach.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.core.cap.phone.DoEach$run$summary$2", f = "DoEach.kt", i = {}, l = {AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR}, m = "invokeSuspend", n = {}, s = {})
final class DoEach$run$summary$2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ ToolContext $ctx;
    final /* synthetic */ boolean $reveal;
    final /* synthetic */ SubActions $sub;
    final /* synthetic */ Ref.IntRef $subIndex;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DoEach$run$summary$2(boolean z, SubActions subActions, ToolContext toolContext, Ref.IntRef intRef, Continuation<? super DoEach$run$summary$2> continuation) {
        super(1, continuation);
        this.$reveal = z;
        this.$sub = subActions;
        this.$ctx = toolContext;
        this.$subIndex = intRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new DoEach$run$summary$2(this.$reveal, this.$sub, this.$ctx, this.$subIndex, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((DoEach$run$summary$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$reveal) {
                SubActions subActions = this.$sub;
                String callId = this.$ctx.getCallId();
                this.$subIndex.element++;
                String str = callId + "." + this.$subIndex.element + ".phone_scroll";
                JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                JsonElementBuildersKt.put(jsonObjectBuilder, "direction", "down");
                JsonElementBuildersKt.put(jsonObjectBuilder, "amount", Boxing.boxInt(3));
                Unit unit = Unit.INSTANCE;
                this.label = 1;
                if (subActions.run(new Part.ToolCall(str, "phone_scroll", jsonObjectBuilder.build().toString(), (String) null, 8, (DefaultConstructorMarker) null), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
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

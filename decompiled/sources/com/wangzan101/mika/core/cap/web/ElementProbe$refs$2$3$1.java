package com.wangzan101.mika.core.cap.web;

import com.wangzan101.mika.core.cap.web.cdp.CdpSession;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: ElementProbe.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/cap/web/ElementProbe$Ref;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.core.cap.web.ElementProbe$refs$2$3$1", f = "ElementProbe.kt", i = {0}, l = {178}, m = "invokeSuspend", n = {"oid"}, s = {"L$0"})
final class ElementProbe$refs$2$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ElementProbe.Ref>, Object> {
    final /* synthetic */ HashMap<Integer, String> $byIndex;
    final /* synthetic */ int $i;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ElementProbe this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ElementProbe$refs$2$3$1(HashMap<Integer, String> map, int i, ElementProbe elementProbe, Continuation<? super ElementProbe$refs$2$3$1> continuation) {
        super(2, continuation);
        this.$byIndex = map;
        this.$i = i;
        this.this$0 = elementProbe;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ElementProbe$refs$2$3$1 elementProbe$refs$2$3$1 = new ElementProbe$refs$2$3$1(this.$byIndex, this.$i, this.this$0, continuation);
        elementProbe$refs$2$3$1.L$0 = obj;
        return elementProbe$refs$2$3$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ElementProbe.Ref> continuation) {
        return ((ElementProbe$refs$2$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        Object objSend$default;
        Object objM9749constructorimpl;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String str2 = this.$byIndex.get(Boxing.boxInt(this.$i));
            if (str2 == null) {
                return new ElementProbe.Ref(null, null, null);
            }
            ElementProbe elementProbe = this.this$0;
            try {
                Result.Companion companion = Result.INSTANCE;
                CdpSession cdpSession = elementProbe.session;
                JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                JsonElementBuildersKt.put(jsonObjectBuilder, "objectId", str2);
                Unit unit = Unit.INSTANCE;
                JsonObject jsonObjectBuild = jsonObjectBuilder.build();
                long j = elementProbe.callTimeoutMs;
                this.L$0 = str2;
                this.label = 1;
                objSend$default = CdpSession.send$default(cdpSession, "DOM.describeNode", jsonObjectBuild, null, j, this, 4, null);
                if (objSend$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str = str2;
            } catch (Throwable th) {
                th = th;
                str = str2;
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) this.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                objSend$default = obj;
            } catch (Throwable th2) {
                th = th2;
                Result.Companion companion3 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
        }
        Object obj2 = ((JsonObject) objSend$default).get((Object) "node");
        objM9749constructorimpl = Result.m9749constructorimpl(obj2 instanceof JsonObject ? (JsonObject) obj2 : null);
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        JsonObject jsonObject = (JsonObject) objM9749constructorimpl;
        return new ElementProbe.Ref(str, jsonObject != null ? ElementProbe.INSTANCE.m7569int(jsonObject, "backendNodeId") : null, jsonObject != null ? ElementProbe.INSTANCE.str(jsonObject, "frameId") : null);
    }
}

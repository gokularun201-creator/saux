package com.wangzan101.mika.core.cap.phone;

import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.core.agent.EachCursor;
import com.wangzan101.mika.core.model.Part;
import com.wangzan101.mika.core.tool.SubActions;
import com.wangzan101.mika.core.tool.ToolContext;
import com.wangzan101.mika.core.tool.ToolExecution;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: DoEach.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "current", "Lcom/wangzan101/mika/core/agent/EachCursor$Item;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.core.cap.phone.DoEach$run$summary$3", f = "DoEach.kt", i = {}, l = {112}, m = "invokeSuspend", n = {}, s = {})
final class DoEach$run$summary$3 extends SuspendLambda implements Function2<EachCursor.Item, Continuation<? super Boolean>, Object> {
    final /* synthetic */ JsonArray $body;
    final /* synthetic */ ToolContext $ctx;
    final /* synthetic */ Ref.ObjectRef<String> $currentSnapshotId;
    final /* synthetic */ SubActions $sub;
    final /* synthetic */ Ref.IntRef $subIndex;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DoEach$run$summary$3(JsonArray jsonArray, SubActions subActions, ToolContext toolContext, Ref.IntRef intRef, Ref.ObjectRef<String> objectRef, Continuation<? super DoEach$run$summary$3> continuation) {
        super(2, continuation);
        this.$body = jsonArray;
        this.$sub = subActions;
        this.$ctx = toolContext;
        this.$subIndex = intRef;
        this.$currentSnapshotId = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DoEach$run$summary$3 doEach$run$summary$3 = new DoEach$run$summary$3(this.$body, this.$sub, this.$ctx, this.$subIndex, this.$currentSnapshotId, continuation);
        doEach$run$summary$3.L$0 = obj;
        return doEach$run$summary$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(EachCursor.Item item, Continuation<? super Boolean> continuation) {
        return ((DoEach$run$summary$3) create(item, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            EachCursor.Item item = (EachCursor.Item) this.L$0;
            JsonArray jsonArray = this.$body;
            Ref.ObjectRef<String> objectRef = this.$currentSnapshotId;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(jsonArray, 10));
            Iterator<JsonElement> it = jsonArray.iterator();
            while (it.hasNext()) {
                arrayList.add(DoEach.INSTANCE.resolveItem(it.next(), item, objectRef.element));
            }
            JsonArray jsonArray2 = new JsonArray(arrayList);
            SubActions subActions = this.$sub;
            String callId = this.$ctx.getCallId();
            this.$subIndex.element++;
            String str = callId + "." + this.$subIndex.element + ".phone_run";
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            jsonObjectBuilder.put(RootControl.KEY_COMMANDS, jsonArray2);
            Unit unit = Unit.INSTANCE;
            this.label = 1;
            obj = subActions.run(new Part.ToolCall(str, "phone_run", jsonObjectBuilder.build().toString(), (String) null, 8, (DefaultConstructorMarker) null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Boxing.boxBoolean(Intrinsics.areEqual(((ToolExecution) obj).getContent().get((Object) "ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true))));
    }
}

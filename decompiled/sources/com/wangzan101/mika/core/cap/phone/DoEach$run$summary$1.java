package com.wangzan101.mika.core.cap.phone;

import com.wangzan101.mika.core.screen.uistate.AppAccessFallbackKt;
import com.wangzan101.mika.core.screen.uistate.ScreenContextKt;
import com.wangzan101.mika.core.screen.uistate.ScreenSession;
import com.wangzan101.mika.core.screen.uistate.ScreenSnapshot;
import com.wangzan101.mika.core.tool.ToolContext;
import com.wangzan101.mika.task.TaskService;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: DoEach.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/serialization/json/JsonObject;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.core.cap.phone.DoEach$run$summary$1", f = "DoEach.kt", i = {}, l = {TaskService.REQUEST_CLOSE_KEPT}, m = "invokeSuspend", n = {}, s = {})
final class DoEach$run$summary$1 extends SuspendLambda implements Function1<Continuation<? super List<? extends JsonObject>>, Object> {
    final /* synthetic */ ToolContext $ctx;
    final /* synthetic */ Ref.ObjectRef<String> $currentSnapshotId;
    final /* synthetic */ String $resourceId;
    final /* synthetic */ String $role;
    final /* synthetic */ String $text;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DoEach$run$summary$1(Ref.ObjectRef<String> objectRef, String str, String str2, String str3, ToolContext toolContext, Continuation<? super DoEach$run$summary$1> continuation) {
        super(1, continuation);
        this.$currentSnapshotId = objectRef;
        this.$text = str;
        this.$resourceId = str2;
        this.$role = str3;
        this.$ctx = toolContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new DoEach$run$summary$1(this.$currentSnapshotId, this.$text, this.$resourceId, this.$role, this.$ctx, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Continuation<? super List<? extends JsonObject>> continuation) {
        return invoke2((Continuation<? super List<JsonObject>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Continuation<? super List<JsonObject>> continuation) {
        return ((DoEach$run$summary$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        ScreenSnapshot screenSnapshot;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ScreenSession session = ScreenContextKt.getSession(this.$ctx);
                this.label = 1;
                obj = session.snapshot(true, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            screenSnapshot = (ScreenSnapshot) obj;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            AppAccessFallbackKt.rethrowAppAccess(e2);
            screenSnapshot = null;
        }
        this.$currentSnapshotId.element = screenSnapshot != null ? screenSnapshot.getSnapshotId() : 0;
        if (screenSnapshot == null) {
            return CollectionsKt.emptyList();
        }
        Object obj2 = PhoneAutomationEngine.INSTANCE.find(screenSnapshot, new PhoneAutomationEngine.Query(this.$text, this.$resourceId, this.$role), 100).get((Object) "matches");
        Iterable<JsonElement> iterableEmptyList = obj2 instanceof JsonArray ? (JsonArray) obj2 : null;
        if (iterableEmptyList == null) {
            iterableEmptyList = CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (JsonElement jsonElement : iterableEmptyList) {
            JsonObject jsonObject = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
            if (jsonObject != null) {
                arrayList.add(jsonObject);
            }
        }
        return arrayList;
    }
}

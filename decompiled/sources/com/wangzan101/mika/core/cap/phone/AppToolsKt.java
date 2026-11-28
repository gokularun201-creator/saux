package com.wangzan101.mika.core.cap.phone;

import com.wangzan101.mika.cap.web.BlobChunks;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.prompt.Feedback;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.ScreenContextKt;
import com.wangzan101.mika.core.screen.uistate.ScreenSession;
import com.wangzan101.mika.core.screen.uistate.ScreenSnapshot;
import com.wangzan101.mika.core.screen.uistate.UiElement;
import com.wangzan101.mika.core.tool.ToolContext;
import com.wangzan101.mika.core.tool.ToolExecution;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: AppTools.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\u0002\u001a&\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\u0002\u001a\u00020\u0001H\u0082@¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"withHint", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "r", "hint", "", BlobChunks.UNREADABLE, "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "(Lcom/wangzan101/mika/core/tool/ToolContext;Ljava/lang/String;Lcom/wangzan101/mika/core/tool/ToolExecution;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AppToolsKt {

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.phone.AppToolsKt$unreadable$1, reason: invalid class name */
    /* JADX INFO: compiled from: AppTools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.phone.AppToolsKt", f = "AppTools.kt", i = {0, 0}, l = {238}, m = BlobChunks.UNREADABLE, n = {PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "r"}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AppToolsKt.unreadable(null, null, null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ToolExecution withHint(ToolExecution toolExecution, String str) {
        String[] strArr = new String[2];
        Object obj = toolExecution.getContent().get("hint");
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        strArr[0] = jsonPrimitive != null ? jsonPrimitive.getContent() : null;
        strArr[1] = str;
        return new ToolExecution(new JsonObject(MapsKt.plus(toolExecution.getContent(), TuplesKt.to("hint", JsonElementKt.JsonPrimitive(CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr), StringUtils.SPACE, null, null, 0, null, null, 62, null))))), null, toolExecution.getChanged(), null, null, null, null, null, null, null, null, 0L, null, null, 16378, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object unreadable(ToolContext toolContext, String str, ToolExecution toolExecution, Continuation<? super ToolExecution> continuation) throws Exception {
        AnonymousClass1 anonymousClass1;
        String str2;
        ToolExecution toolExecution2;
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
        Object objPeek = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objPeek);
            ScreenSession session = ScreenContextKt.getSession(toolContext);
            anonymousClass1.L$0 = str;
            anonymousClass1.L$1 = toolExecution;
            anonymousClass1.label = 1;
            objPeek = session.peek(anonymousClass1);
            if (objPeek == coroutine_suspended) {
                return coroutine_suspended;
            }
            str2 = str;
            toolExecution2 = toolExecution;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            toolExecution2 = (ToolExecution) anonymousClass1.L$1;
            str2 = (String) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objPeek);
        }
        ScreenSnapshot screenSnapshot = (ScreenSnapshot) objPeek;
        if (Intrinsics.areEqual(screenSnapshot != null ? screenSnapshot.getUnreadableApp() : null, str2)) {
            List<UiElement> elements = screenSnapshot.getElements();
            if (!(elements instanceof Collection) || !elements.isEmpty()) {
                Iterator<T> it = elements.iterator();
                while (it.hasNext()) {
                    if (((UiElement) it.next()).getMeaningful()) {
                    }
                }
            }
            return withHint(new ToolExecution(new JsonObject(MapsKt.plus(toolExecution2.getContent(), TuplesKt.to("readable", JsonElementKt.JsonPrimitive(Boxing.boxBoolean(false))))), null, toolExecution2.getChanged(), null, null, null, null, null, null, null, null, 0L, null, null, 16378, null), Feedback.INSTANCE.format("unreadable_window", TuplesKt.to(KnowledgeIndex.APP, str2)));
        }
        return toolExecution2;
    }
}

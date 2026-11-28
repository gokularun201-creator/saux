package com.wangzan101.mika.core.model.usage;

import com.wangzan101.mika.core.model.ChatModel;
import com.wangzan101.mika.core.model.StreamingChatModel;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.task.TaskService;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MeteredModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001aL\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u001a\b\u0002\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\u000b¨\u0006\f"}, d2 = {"metered", "Lcom/wangzan101/mika/core/model/ChatModel;", TaskService.EXTRA_SOURCE, "Lcom/wangzan101/mika/core/model/usage/UsageSource;", "sink", "Lcom/wangzan101/mika/core/model/usage/UsageSink;", "beforeRetry", "Lkotlin/Function2;", "", "", "beforeCall", "Lkotlin/Function1;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class MeteredModelKt {
    public static /* synthetic */ ChatModel metered$default(ChatModel chatModel, UsageSource usageSource, UsageSink usageSink, Function2 function2, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            function2 = new Function2() { // from class: com.wangzan101.mika.core.model.usage.MeteredModelKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return MeteredModelKt.metered$lambda$0((UsageSource) obj2, ((Integer) obj3).intValue());
                }
            };
        }
        if ((i & 8) != 0) {
            function1 = new Function1() { // from class: com.wangzan101.mika.core.model.usage.MeteredModelKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return MeteredModelKt.metered$lambda$1((UsageSource) obj2);
                }
            };
        }
        return metered(chatModel, usageSource, usageSink, function2, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit metered$lambda$0(UsageSource usageSource, int i) {
        Intrinsics.checkNotNullParameter(usageSource, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit metered$lambda$1(UsageSource it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static final ChatModel metered(ChatModel chatModel, UsageSource source, UsageSink sink, Function2<? super UsageSource, ? super Integer, Unit> beforeRetry, Function1<? super UsageSource, Unit> beforeCall) {
        Intrinsics.checkNotNullParameter(chatModel, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(sink, "sink");
        Intrinsics.checkNotNullParameter(beforeRetry, "beforeRetry");
        Intrinsics.checkNotNullParameter(beforeCall, "beforeCall");
        return chatModel instanceof StreamingChatModel ? new MeteredStreamingModel((StreamingChatModel) chatModel, source, sink, beforeCall, beforeRetry) : new MeteredModel(chatModel, source, sink, beforeCall, beforeRetry);
    }
}

package com.wangzan101.mika.core.model.usage;

import com.wangzan101.mika.core.model.Usage;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConversationUsage.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00102\u00020\u0001:\u0002\u0010\u0011B'\u0012\u001e\u0010\u0002\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\b\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fR&\u0010\u0002\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/core/model/usage/ConversationMeter;", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "update", "Lkotlin/Function1;", "Lcom/wangzan101/mika/core/model/usage/ConversationUsage;", "", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "record", "usage", "Lcom/wangzan101/mika/core/model/Usage;", "attempts", "", "request", "composition", "Lcom/wangzan101/mika/core/model/usage/RequestComposition;", "Key", "MainRequest", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ConversationMeter extends AbstractCoroutineContextElement {

    /* JADX INFO: renamed from: Key, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Function1<Function1<? super ConversationUsage, ConversationUsage>, Unit> update;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.usage.ConversationMeter$Key, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ConversationUsage.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/wangzan101/mika/core/model/usage/ConversationMeter$Key;", "Lkotlin/coroutines/CoroutineContext$Key;", "Lcom/wangzan101/mika/core/model/usage/ConversationMeter;", "<init>", "()V", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion implements CoroutineContext.Key<ConversationMeter> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ConversationMeter(Function1<? super Function1<? super ConversationUsage, ConversationUsage>, Unit> update) {
        super(INSTANCE);
        Intrinsics.checkNotNullParameter(update, "update");
        this.update = update;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConversationUsage record$lambda$0(Usage usage, int i, ConversationUsage it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.add(usage, i);
    }

    public final void record(final Usage usage, final int attempts) {
        this.update.invoke(new Function1() { // from class: com.wangzan101.mika.core.model.usage.ConversationMeter$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConversationMeter.record$lambda$0(usage, attempts, (ConversationUsage) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConversationUsage request$lambda$1(RequestComposition requestComposition, ConversationUsage it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ConversationUsage.copy$default(it, 0L, 0L, 0L, 0L, false, requestComposition, 31, null);
    }

    public final void request(final RequestComposition composition) {
        Intrinsics.checkNotNullParameter(composition, "composition");
        this.update.invoke(new Function1() { // from class: com.wangzan101.mika.core.model.usage.ConversationMeter$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConversationMeter.request$lambda$1(composition, (ConversationUsage) obj);
            }
        });
    }

    /* JADX INFO: compiled from: ConversationUsage.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0000\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/wangzan101/mika/core/model/usage/ConversationMeter$MainRequest;", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "step", "", "<init>", "(I)V", "getStep", "()I", "Key", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class MainRequest extends AbstractCoroutineContextElement {

        /* JADX INFO: renamed from: Key, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final int step;

        /* JADX INFO: renamed from: com.wangzan101.mika.core.model.usage.ConversationMeter$MainRequest$Key, reason: from kotlin metadata */
        /* JADX INFO: compiled from: ConversationUsage.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/wangzan101/mika/core/model/usage/ConversationMeter$MainRequest$Key;", "Lkotlin/coroutines/CoroutineContext$Key;", "Lcom/wangzan101/mika/core/model/usage/ConversationMeter$MainRequest;", "<init>", "()V", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion implements CoroutineContext.Key<MainRequest> {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }
        }

        public MainRequest(int i) {
            super(INSTANCE);
            this.step = i;
        }

        public final int getStep() {
            return this.step;
        }
    }
}

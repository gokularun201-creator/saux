package com.wangzan101.mika;

import com.wangzan101.mika.chat.ConversationStore;
import com.wangzan101.mika.chat.ConversationTitler;
import com.wangzan101.mika.core.model.ChatModel;
import com.wangzan101.mika.core.model.ModelRole;
import com.wangzan101.mika.core.model.ModelSession;
import com.wangzan101.mika.settings.ProviderModelFactoryKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MikaApp.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "id", "", "first"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.MikaApp$chat$2$12", f = "MikaApp.kt", i = {}, l = {626}, m = "invokeSuspend", n = {}, s = {})
final class MikaApp$chat$2$12 extends SuspendLambda implements Function3<String, String, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ MikaApp this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MikaApp$chat$2$12(MikaApp mikaApp, Continuation<? super MikaApp$chat$2$12> continuation) {
        super(3, continuation);
        this.this$0 = mikaApp;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(String str, String str2, Continuation<? super Unit> continuation) {
        MikaApp$chat$2$12 mikaApp$chat$2$12 = new MikaApp$chat$2$12(this.this$0, continuation);
        mikaApp$chat$2$12.L$0 = str;
        mikaApp$chat$2$12.L$1 = str2;
        return mikaApp$chat$2$12.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.MikaApp$chat$2$12$1, reason: invalid class name */
    /* JADX INFO: compiled from: MikaApp.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.MikaApp$chat$2$12$1", f = "MikaApp.kt", i = {}, l = {627}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $first;
        final /* synthetic */ String $id;
        int label;
        final /* synthetic */ MikaApp this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(MikaApp mikaApp, String str, String str2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = mikaApp;
            this.$id = str;
            this.$first = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$id, this.$first, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ConversationTitler conversationTitler = ConversationTitler.INSTANCE;
                ConversationStore conversations = this.this$0.getConversations();
                final String str = this.$id;
                String str2 = this.$first;
                final MikaApp mikaApp = this.this$0;
                this.label = 1;
                if (conversationTitler.ensure(conversations, str, str2, new Function0() { // from class: com.wangzan101.mika.MikaApp$chat$2$12$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MikaApp$chat$2$12.AnonymousClass1.invokeSuspend$lambda$0(str, mikaApp);
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List invokeSuspend$lambda$0(String str, MikaApp mikaApp) {
            String strM7757ofL69QZhE = ModelSession.INSTANCE.m7757ofL69QZhE(str);
            return CollectionsKt.listOfNotNull((Object[]) new ChatModel[]{ProviderModelFactoryKt.m8366modelForp1OjvMs(mikaApp.getProviders(), ModelRole.Light, strM7757ofL69QZhE), ProviderModelFactoryKt.m8366modelForp1OjvMs(mikaApp.getProviders(), ModelRole.Main, strM7757ofL69QZhE)});
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String str = (String) this.L$0;
            String str2 = (String) this.L$1;
            this.L$0 = null;
            this.label = 1;
            if (BuildersKt.withContext(this.this$0.getConversations().meter(str), new AnonymousClass1(this.this$0, str, str2, null), this) == coroutine_suspended) {
                return coroutine_suspended;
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

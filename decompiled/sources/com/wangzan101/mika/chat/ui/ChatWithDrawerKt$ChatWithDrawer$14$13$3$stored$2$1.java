package com.wangzan101.mika.chat.ui;

import androidx.compose.runtime.ProduceStateScope;
import androidx.compose.runtime.State;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: ChatWithDrawer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/runtime/ProduceStateScope;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatWithDrawerKt$ChatWithDrawer$14$13$3$stored$2$1", f = "ChatWithDrawer.kt", i = {}, l = {TarConstants.XSTAR_PREFIX_OFFSET}, m = "invokeSuspend", n = {}, s = {})
final class ChatWithDrawerKt$ChatWithDrawer$14$13$3$stored$2$1 extends SuspendLambda implements Function2<ProduceStateScope<String>, Continuation<? super Unit>, Object> {
    final /* synthetic */ State<Boolean> $open$delegate;
    final /* synthetic */ State<Function1<String, String>> $readTitle$delegate;
    final /* synthetic */ State<ChatUi> $ui$delegate;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ChatWithDrawerKt$ChatWithDrawer$14$13$3$stored$2$1(State<ChatUi> state, State<Boolean> state2, State<? extends Function1<? super String, String>> state3, Continuation<? super ChatWithDrawerKt$ChatWithDrawer$14$13$3$stored$2$1> continuation) {
        super(2, continuation);
        this.$ui$delegate = state;
        this.$open$delegate = state2;
        this.$readTitle$delegate = state3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ChatWithDrawerKt$ChatWithDrawer$14$13$3$stored$2$1 chatWithDrawerKt$ChatWithDrawer$14$13$3$stored$2$1 = new ChatWithDrawerKt$ChatWithDrawer$14$13$3$stored$2$1(this.$ui$delegate, this.$open$delegate, this.$readTitle$delegate, continuation);
        chatWithDrawerKt$ChatWithDrawer$14$13$3$stored$2$1.L$0 = obj;
        return chatWithDrawerKt$ChatWithDrawer$14$13$3$stored$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProduceStateScope<String> produceStateScope, Continuation<? super Unit> continuation) {
        return ((ChatWithDrawerKt$ChatWithDrawer$14$13$3$stored$2$1) create(produceStateScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProduceStateScope produceStateScope;
        String str;
        ProduceStateScope produceStateScope2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            produceStateScope = (ProduceStateScope) this.L$0;
            String conversationId = ChatWithDrawerKt.AnonymousClass14.invoke$lambda$0(this.$ui$delegate).getConversationId();
            str = null;
            if (ChatWithDrawerKt.AnonymousClass14.invoke$lambda$14(this.$open$delegate) && conversationId != null) {
                this.L$0 = produceStateScope;
                this.label = 1;
                Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(conversationId, this.$readTitle$delegate, null), this);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objWithContext;
                produceStateScope2 = produceStateScope;
            }
            produceStateScope.setValue(str);
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        produceStateScope2 = (ProduceStateScope) this.L$0;
        ResultKt.throwOnFailure(obj);
        str = (String) obj;
        produceStateScope = produceStateScope2;
        produceStateScope.setValue(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.ChatWithDrawerKt$ChatWithDrawer$14$13$3$stored$2$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: ChatWithDrawer.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatWithDrawerKt$ChatWithDrawer$14$13$3$stored$2$1$1", f = "ChatWithDrawer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ String $id;
        final /* synthetic */ State<Function1<String, String>> $readTitle$delegate;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(String str, State<? extends Function1<? super String, String>> state, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$id = str;
            this.$readTitle$delegate = state;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$id, this.$readTitle$delegate, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return ChatWithDrawerKt.AnonymousClass14.AnonymousClass13.AnonymousClass3.invoke$lambda$7(this.$readTitle$delegate).invoke(this.$id);
        }
    }
}

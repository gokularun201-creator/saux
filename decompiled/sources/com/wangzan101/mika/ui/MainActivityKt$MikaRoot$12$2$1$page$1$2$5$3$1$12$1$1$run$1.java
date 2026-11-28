package com.wangzan101.mika.ui;

import android.content.Context;
import com.wangzan101.mika.chat.ConversationStore;
import com.wangzan101.mika.core.frontdesk.DeskTaskPhase;
import com.wangzan101.mika.voicecall.VoiceCallTaskLink;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$5$3$1$12$1$1$run$1", f = "MainActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class MainActivityKt$MikaRoot$12$2$1$page$1$2$5$3$1$12$1$1$run$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ String $id;
    final /* synthetic */ String $live;
    final /* synthetic */ DeskTaskPhase $phase;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MainActivityKt$MikaRoot$12$2$1$page$1$2$5$3$1$12$1$1$run$1(DeskTaskPhase deskTaskPhase, String str, Context context, String str2, Continuation<? super MainActivityKt$MikaRoot$12$2$1$page$1$2$5$3$1$12$1$1$run$1> continuation) {
        super(2, continuation);
        this.$phase = deskTaskPhase;
        this.$live = str;
        this.$context = context;
        this.$id = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MainActivityKt$MikaRoot$12$2$1$page$1$2$5$3$1$12$1$1$run$1(this.$phase, this.$live, this.$context, this.$id, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((MainActivityKt$MikaRoot$12$2$1$page$1$2$5$3$1$12$1$1$run$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        VoiceCallTaskLink voiceCallTaskLink = VoiceCallTaskLink.INSTANCE;
        DeskTaskPhase deskTaskPhase = this.$phase;
        String str = this.$live;
        final Context context = this.$context;
        final String str2 = this.$id;
        return voiceCallTaskLink.runFor(deskTaskPhase, str, new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$5$3$1$12$1$1$run$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MainActivityKt$MikaRoot$12$2$1$page$1$2$5$3$1$12$1$1$run$1.invokeSuspend$lambda$0(context, str2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List invokeSuspend$lambda$0(Context context, String str) {
        return ConversationStore.INSTANCE.shared(context).turns(str);
    }
}

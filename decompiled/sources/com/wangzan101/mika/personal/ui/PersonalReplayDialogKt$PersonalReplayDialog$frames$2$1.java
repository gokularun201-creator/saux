package com.wangzan101.mika.personal.ui;

import androidx.compose.runtime.ProduceStateScope;
import androidx.core.view.MotionEventCompat;
import com.wangzan101.mika.personal.PersonalReplayFrame;
import com.wangzan101.mika.personal.PersonalRuntime;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: PersonalReplayDialog.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/runtime/ProduceStateScope;", "", "Lcom/wangzan101/mika/personal/PersonalReplayFrame;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.personal.ui.PersonalReplayDialogKt$PersonalReplayDialog$frames$2$1", f = "PersonalReplayDialog.kt", i = {0, 1}, l = {MotionEventCompat.AXIS_GENERIC_16, 48}, m = "invokeSuspend", n = {"$this$produceState", "$this$produceState"}, s = {"L$0", "L$0"})
final class PersonalReplayDialogKt$PersonalReplayDialog$frames$2$1 extends SuspendLambda implements Function2<ProduceStateScope<List<? extends PersonalReplayFrame>>, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $conversationId;
    final /* synthetic */ boolean $isLive;
    final /* synthetic */ PersonalRuntime $runtime;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PersonalReplayDialogKt$PersonalReplayDialog$frames$2$1(PersonalRuntime personalRuntime, String str, boolean z, Continuation<? super PersonalReplayDialogKt$PersonalReplayDialog$frames$2$1> continuation) {
        super(2, continuation);
        this.$runtime = personalRuntime;
        this.$conversationId = str;
        this.$isLive = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PersonalReplayDialogKt$PersonalReplayDialog$frames$2$1 personalReplayDialogKt$PersonalReplayDialog$frames$2$1 = new PersonalReplayDialogKt$PersonalReplayDialog$frames$2$1(this.$runtime, this.$conversationId, this.$isLive, continuation);
        personalReplayDialogKt$PersonalReplayDialog$frames$2$1.L$0 = obj;
        return personalReplayDialogKt$PersonalReplayDialog$frames$2$1;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(ProduceStateScope<List<PersonalReplayFrame>> produceStateScope, Continuation<? super Unit> continuation) {
        return ((PersonalReplayDialogKt$PersonalReplayDialog$frames$2$1) create(produceStateScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(ProduceStateScope<List<? extends PersonalReplayFrame>> produceStateScope, Continuation<? super Unit> continuation) {
        return invoke2((ProduceStateScope<List<PersonalReplayFrame>>) produceStateScope, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0045 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x0046  */
    /* JADX WARN: Code duplicated, block: B:17:0x004e  */
    /* JADX WARN: Code duplicated, block: B:19:0x0060 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0061  */
    /* JADX WARN: Code duplicated, block: B:23:0x0066  */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:20:0x0061
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L2a
            if (r1 == r3) goto L1e
            if (r1 != r2) goto L16
            java.lang.Object r1 = r7.L$0
            androidx.compose.runtime.ProduceStateScope r1 = (androidx.compose.runtime.ProduceStateScope) r1
            kotlin.ResultKt.throwOnFailure(r8)
            goto L62
        L16:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1e:
            java.lang.Object r1 = r7.L$1
            androidx.compose.runtime.ProduceStateScope r1 = (androidx.compose.runtime.ProduceStateScope) r1
            java.lang.Object r4 = r7.L$0
            androidx.compose.runtime.ProduceStateScope r4 = (androidx.compose.runtime.ProduceStateScope) r4
            kotlin.ResultKt.throwOnFailure(r8)
            goto L47
        L2a:
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.Object r8 = r7.L$0
            androidx.compose.runtime.ProduceStateScope r8 = (androidx.compose.runtime.ProduceStateScope) r8
            r1 = r8
        L32:
            com.wangzan101.mika.personal.PersonalRuntime r8 = r7.$runtime
            java.lang.String r4 = r7.$conversationId
            r5 = r7
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            r7.L$0 = r1
            r7.L$1 = r1
            r7.label = r3
            java.lang.Object r8 = r8.replayFrames$app_release(r4, r5)
            if (r8 != r0) goto L46
            return r0
        L46:
            r4 = r1
        L47:
            r1.setValue(r8)
            boolean r8 = r7.$isLive
            if (r8 == 0) goto L61
            r8 = r7
            kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
            r7.L$0 = r4
            r1 = 0
            r7.L$1 = r1
            r7.label = r2
            r5 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r8 = kotlinx.coroutines.DelayKt.delay(r5, r8)
            if (r8 != r0) goto L61
            return r0
        L61:
            r1 = r4
        L62:
            boolean r8 = r7.$isLive
            if (r8 != 0) goto L32
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.personal.ui.PersonalReplayDialogKt$PersonalReplayDialog$frames$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

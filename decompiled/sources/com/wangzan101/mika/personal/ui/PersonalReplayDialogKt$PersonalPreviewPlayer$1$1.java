package com.wangzan101.mika.personal.ui;

import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: PersonalReplayDialog.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.personal.ui.PersonalReplayDialogKt$PersonalPreviewPlayer$1$1", f = "PersonalReplayDialog.kt", i = {}, l = {71}, m = "invokeSuspend", n = {}, s = {})
final class PersonalReplayDialogKt$PersonalPreviewPlayer$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $duration;
    final /* synthetic */ MutableState<Boolean> $playing$delegate;
    final /* synthetic */ MutableState<Long> $seekPosition$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PersonalReplayDialogKt$PersonalPreviewPlayer$1$1(long j, MutableState<Boolean> mutableState, MutableState<Long> mutableState2, Continuation<? super PersonalReplayDialogKt$PersonalPreviewPlayer$1$1> continuation) {
        super(2, continuation);
        this.$duration = j;
        this.$playing$delegate = mutableState;
        this.$seekPosition$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PersonalReplayDialogKt$PersonalPreviewPlayer$1$1(this.$duration, this.$playing$delegate, this.$seekPosition$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PersonalReplayDialogKt$PersonalPreviewPlayer$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0022  */
    /* JADX WARN: Code duplicated, block: B:13:0x002f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:16:0x0038  */
    /* JADX WARN: Code duplicated, block: B:17:0x003d  */
    /* JADX WARN: Code duplicated, block: B:20:0x0049  */
    /* JADX WARN: Code duplicated, block: B:21:0x0056  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x002d -> B:14:0x0030). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:16:0x0038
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
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            kotlin.ResultKt.throwOnFailure(r8)
            goto L30
        Lf:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L17:
            kotlin.ResultKt.throwOnFailure(r8)
        L1a:
            androidx.compose.runtime.MutableState<java.lang.Boolean> r8 = r7.$playing$delegate
            boolean r8 = com.wangzan101.mika.personal.ui.PersonalReplayDialogKt.access$PersonalPreviewPlayer$lambda$11(r8)
            if (r8 == 0) goto L60
            r8 = r7
            kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
            r7.label = r2
            r3 = 100
            java.lang.Object r8 = kotlinx.coroutines.DelayKt.delay(r3, r8)
            if (r8 != r0) goto L30
            return r0
        L30:
            androidx.compose.runtime.MutableState<java.lang.Long> r8 = r7.$seekPosition$delegate
            java.lang.Long r8 = com.wangzan101.mika.personal.ui.PersonalReplayDialogKt.access$PersonalPreviewPlayer$lambda$8(r8)
            if (r8 == 0) goto L3d
            long r3 = r8.longValue()
            goto L3f
        L3d:
            long r3 = r7.$duration
        L3f:
            r8 = 100
            long r5 = (long) r8
            long r3 = r3 + r5
            long r5 = r7.$duration
            int r8 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r8 < 0) goto L56
            androidx.compose.runtime.MutableState<java.lang.Long> r8 = r7.$seekPosition$delegate
            r1 = 0
            com.wangzan101.mika.personal.ui.PersonalReplayDialogKt.access$PersonalPreviewPlayer$lambda$9(r8, r1)
            androidx.compose.runtime.MutableState<java.lang.Boolean> r8 = r7.$playing$delegate
            r1 = 0
            com.wangzan101.mika.personal.ui.PersonalReplayDialogKt.access$PersonalPreviewPlayer$lambda$12(r8, r1)
            goto L1a
        L56:
            androidx.compose.runtime.MutableState<java.lang.Long> r8 = r7.$seekPosition$delegate
            java.lang.Long r1 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r3)
            com.wangzan101.mika.personal.ui.PersonalReplayDialogKt.access$PersonalPreviewPlayer$lambda$9(r8, r1)
            goto L1a
        L60:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.personal.ui.PersonalReplayDialogKt$PersonalPreviewPlayer$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

package com.wangzan101.mika.settings.ui;

import androidx.compose.runtime.MutableLongState;
import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.core.device.shell.SetupStep;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: PhoneSetupScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.settings.ui.PhoneSetupScreenKt$PhoneSetupScreen$1$1", f = "PhoneSetupScreen.kt", i = {0}, l = {142}, m = "invokeSuspend", n = {RootControl.KEY_START}, s = {"J$0"})
final class PhoneSetupScreenKt$PhoneSetupScreen$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ SetupStep $stallPoint;
    final /* synthetic */ MutableLongState $stalledMs$delegate;
    long J$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PhoneSetupScreenKt$PhoneSetupScreen$1$1(SetupStep setupStep, MutableLongState mutableLongState, Continuation<? super PhoneSetupScreenKt$PhoneSetupScreen$1$1> continuation) {
        super(2, continuation);
        this.$stallPoint = setupStep;
        this.$stalledMs$delegate = mutableLongState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PhoneSetupScreenKt$PhoneSetupScreen$1$1(this.$stallPoint, this.$stalledMs$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PhoneSetupScreenKt$PhoneSetupScreen$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003b  */
    /* JADX WARN: Code duplicated, block: B:17:0x004a A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0048 -> B:18:0x004b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r9.label
            r2 = 1
            if (r1 == 0) goto L19
            if (r1 != r2) goto L11
            long r3 = r9.J$0
            kotlin.ResultKt.throwOnFailure(r10)
            goto L4b
        L11:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L19:
            kotlin.ResultKt.throwOnFailure(r10)
            androidx.compose.runtime.MutableLongState r10 = r9.$stalledMs$delegate
            r3 = 0
            com.wangzan101.mika.settings.ui.PhoneSetupScreenKt.access$PhoneSetupScreen$lambda$39(r10, r3)
            com.wangzan101.mika.core.device.shell.SetupStep r10 = r9.$stallPoint
            if (r10 != 0) goto L2a
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        L2a:
            long r3 = android.os.SystemClock.elapsedRealtime()
        L2e:
            androidx.compose.runtime.MutableLongState r10 = r9.$stalledMs$delegate
            long r5 = com.wangzan101.mika.settings.ui.PhoneSetupScreenKt.access$PhoneSetupScreen$lambda$38(r10)
            r7 = 45000(0xafc8, double:2.2233E-319)
            int r10 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r10 >= 0) goto L56
            r10 = r9
            kotlin.coroutines.Continuation r10 = (kotlin.coroutines.Continuation) r10
            r9.J$0 = r3
            r9.label = r2
            r5 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r10 = kotlinx.coroutines.DelayKt.delay(r5, r10)
            if (r10 != r0) goto L4b
            return r0
        L4b:
            androidx.compose.runtime.MutableLongState r10 = r9.$stalledMs$delegate
            long r5 = android.os.SystemClock.elapsedRealtime()
            long r5 = r5 - r3
            com.wangzan101.mika.settings.ui.PhoneSetupScreenKt.access$PhoneSetupScreen$lambda$39(r10, r5)
            goto L2e
        L56:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.settings.ui.PhoneSetupScreenKt$PhoneSetupScreen$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

package com.wangzan101.mika.calls;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: CallVoiceOps.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.calls.CallVoiceOpsKt$loadVoiceProfiles$migrated$1", f = "CallVoiceOps.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class CallVoiceOpsKt$loadVoiceProfiles$migrated$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final /* synthetic */ CallRuntime $this_loadVoiceProfiles;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CallVoiceOpsKt$loadVoiceProfiles$migrated$1(CallRuntime callRuntime, Continuation<? super CallVoiceOpsKt$loadVoiceProfiles$migrated$1> continuation) {
        super(2, continuation);
        this.$this_loadVoiceProfiles = callRuntime;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CallVoiceOpsKt$loadVoiceProfiles$migrated$1(this.$this_loadVoiceProfiles, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((CallVoiceOpsKt$loadVoiceProfiles$migrated$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean zMigrateLegacy$app_release;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        try {
            zMigrateLegacy$app_release = this.$this_loadVoiceProfiles.getVoiceProfiles().migrateLegacy$app_release(this.$this_loadVoiceProfiles.getSettings().getState().getValue(), new AnonymousClass1(this.$this_loadVoiceProfiles.getSettings()));
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            zMigrateLegacy$app_release = false;
        }
        return Boxing.boxBoolean(zMigrateLegacy$app_release);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallVoiceOpsKt$loadVoiceProfiles$migrated$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: CallVoiceOps.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<VolcRealtimeCredentials> {
        AnonymousClass1(Object obj) {
            super(0, obj, CallSettings.class, "readLegacyCredentials", "readLegacyCredentials$app_release()Lcom/wangzan101/mika/calls/VolcRealtimeCredentials;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final VolcRealtimeCredentials invoke() {
            return ((CallSettings) this.receiver).readLegacyCredentials$app_release();
        }
    }
}

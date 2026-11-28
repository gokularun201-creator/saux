package com.wangzan101.mika.task.ui;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.wangzan101.mika.core.run.trace.TraceArchive;
import com.wangzan101.mika.record.OtlpReceipt;
import com.wangzan101.mika.record.OtlpSender;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: TraceSendRow.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001dR+\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR/\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0004\u001a\u0004\u0018\u00010\r8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010\f\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R+\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0017\u0010\f\u001a\u0004\b\u0015\u0010\b\"\u0004\b\u0016\u0010\n¨\u0006 "}, d2 = {"Lcom/wangzan101/mika/task/ui/TraceSendState;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "<set-?>", "", "busy", "getBusy", "()Z", "setBusy", "(Z)V", "busy$delegate", "Landroidx/compose/runtime/MutableState;", "Lcom/wangzan101/mika/record/OtlpReceipt;", "receipt", "getReceipt", "()Lcom/wangzan101/mika/record/OtlpReceipt;", "setReceipt", "(Lcom/wangzan101/mika/record/OtlpReceipt;)V", "receipt$delegate", "failed", "getFailed", "setFailed", "failed$delegate", "send", "", "archive", "Lcom/wangzan101/mika/core/run/trace/TraceArchive;", "address", "", "name", "value", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TraceSendState extends ViewModel {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: busy$delegate, reason: from kotlin metadata */
    private final MutableState busy = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);

    /* JADX INFO: renamed from: receipt$delegate, reason: from kotlin metadata */
    private final MutableState receipt = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);

    /* JADX INFO: renamed from: failed$delegate, reason: from kotlin metadata */
    private final MutableState failed = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);

    /* JADX INFO: Access modifiers changed from: private */
    public final void setBusy(boolean z) {
        this.busy.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getBusy() {
        return ((Boolean) this.busy.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setReceipt(OtlpReceipt otlpReceipt) {
        this.receipt.setValue(otlpReceipt);
    }

    public final OtlpReceipt getReceipt() {
        return (OtlpReceipt) this.receipt.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setFailed(boolean z) {
        this.failed.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getFailed() {
        return ((Boolean) this.failed.getValue()).booleanValue();
    }

    public final void send(TraceArchive archive, String address, String name, String value) {
        Intrinsics.checkNotNullParameter(archive, "archive");
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        if (getBusy()) {
            return;
        }
        setBusy(true);
        setReceipt(null);
        setFailed(false);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(archive, address, name, value, null), 3, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.ui.TraceSendState$send$1, reason: invalid class name */
    /* JADX INFO: compiled from: TraceSendRow.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.ui.TraceSendState$send$1", f = "TraceSendRow.kt", i = {}, l = {48}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $address;
        final /* synthetic */ TraceArchive $archive;
        final /* synthetic */ String $name;
        final /* synthetic */ String $value;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(TraceArchive traceArchive, String str, String str2, String str3, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$archive = traceArchive;
            this.$address = str;
            this.$name = str2;
            this.$value = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TraceSendState.this.new AnonymousClass1(this.$archive, this.$address, this.$name, this.$value, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            TraceSendState traceSendState;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                try {
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        TraceSendState traceSendState2 = TraceSendState.this;
                        this.L$0 = traceSendState2;
                        this.label = 1;
                        Object objSend = OtlpSender.INSTANCE.send(this.$archive, this.$address, this.$name, this.$value, this);
                        if (objSend == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        traceSendState = traceSendState2;
                        obj = objSend;
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        traceSendState = (TraceSendState) this.L$0;
                        ResultKt.throwOnFailure(obj);
                    }
                    traceSendState.setReceipt((OtlpReceipt) obj);
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception unused) {
                    TraceSendState.this.setFailed(true);
                }
                TraceSendState.this.setBusy(false);
                return Unit.INSTANCE;
            } catch (Throwable th) {
                TraceSendState.this.setBusy(false);
                throw th;
            }
        }
    }
}

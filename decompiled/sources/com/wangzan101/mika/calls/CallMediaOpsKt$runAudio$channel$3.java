package com.wangzan101.mika.calls;

import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.shell.IMikaShell;
import com.wangzan101.mika.task.TaskService;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.NonCancellable;

/* JADX INFO: compiled from: CallMediaOps.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/calls/CallPcmBridge;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.calls.CallMediaOpsKt$runAudio$channel$3", f = "CallMediaOps.kt", i = {}, l = {79}, m = "invokeSuspend", n = {}, s = {})
final class CallMediaOpsKt$runAudio$channel$3 extends SuspendLambda implements Function1<Continuation<? super CallPcmBridge>, Object> {
    final /* synthetic */ IMikaShell $helper;
    final /* synthetic */ CallRealtimeSession $session;
    final /* synthetic */ CallRuntime $this_runAudio;
    final /* synthetic */ CallRuntime.Work $w;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CallMediaOpsKt$runAudio$channel$3(IMikaShell iMikaShell, CallRuntime callRuntime, CallRuntime.Work work, CallRealtimeSession callRealtimeSession, Continuation<? super CallMediaOpsKt$runAudio$channel$3> continuation) {
        super(1, continuation);
        this.$helper = iMikaShell;
        this.$this_runAudio = callRuntime;
        this.$w = work;
        this.$session = callRealtimeSession;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new CallMediaOpsKt$runAudio$channel$3(this.$helper, this.$this_runAudio, this.$w, this.$session, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super CallPcmBridge> continuation) {
        return ((CallMediaOpsKt$runAudio$channel$3) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = BuildersKt.withContext(NonCancellable.INSTANCE.plus(Dispatchers.getIO()), new AnonymousClass1(this.$helper, this.$this_runAudio, this.$w, this.$session, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallMediaOpsKt$runAudio$channel$3$1, reason: invalid class name */
    /* JADX INFO: compiled from: CallMediaOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/calls/CallPcmBridge;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallMediaOpsKt$runAudio$channel$3$1", f = "CallMediaOps.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super CallPcmBridge>, Object> {
        final /* synthetic */ IMikaShell $helper;
        final /* synthetic */ CallRealtimeSession $session;
        final /* synthetic */ CallRuntime $this_runAudio;
        final /* synthetic */ CallRuntime.Work $w;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(IMikaShell iMikaShell, CallRuntime callRuntime, CallRuntime.Work work, CallRealtimeSession callRealtimeSession, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$helper = iMikaShell;
            this.$this_runAudio = callRuntime;
            this.$w = work;
            this.$session = callRealtimeSession;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$helper, this.$this_runAudio, this.$w, this.$session, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super CallPcmBridge> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:50:0x00fb  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws CallRuntime.CallProblem, RemoteException {
            String str;
            String string;
            String strTake;
            Unit unit;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Bundle bundleOpenCallAudio = this.$helper.openCallAudio(this.$this_runAudio.getWire$app_release(this.$w.getConfig().getAudioMode()), this.$w.getAudioOwner());
            Unit unit2 = null;
            if (bundleOpenCallAudio == null || !bundleOpenCallAudio.getBoolean("ready")) {
                if (Intrinsics.areEqual(bundleOpenCallAudio != null ? bundleOpenCallAudio.getString("errorCode") : null, "cellular_audio_not_ready")) {
                    return null;
                }
                if (bundleOpenCallAudio == null || (string = bundleOpenCallAudio.getString(HelperHandoff.KEY_REASON)) == null || (strTake = StringsKt.take(string, 160)) == null) {
                    str = "此设备未建立双向电话音频";
                } else {
                    str = StringsKt.isBlank(strTake) ? null : strTake;
                    if (str == null) {
                        str = "此设备未建立双向电话音频";
                    }
                }
                throw new CallRuntime.CallProblem(str);
            }
            ParcelFileDescriptor parcelFileDescriptorFd$app_release = this.$this_runAudio.fd$app_release(bundleOpenCallAudio, "downlink");
            ParcelFileDescriptor parcelFileDescriptorFd$app_release2 = this.$this_runAudio.fd$app_release(bundleOpenCallAudio, "uplink");
            if (parcelFileDescriptorFd$app_release == null || parcelFileDescriptorFd$app_release2 == null || bundleOpenCallAudio.getInt("captureRate") != this.$session.getInputSampleRate() || bundleOpenCallAudio.getInt("playRate") != this.$session.getOutputSampleRate()) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    if (parcelFileDescriptorFd$app_release != null) {
                        parcelFileDescriptorFd$app_release.close();
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    Result.m9749constructorimpl(unit);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    if (parcelFileDescriptorFd$app_release2 != null) {
                        parcelFileDescriptorFd$app_release2.close();
                        unit2 = Unit.INSTANCE;
                    }
                    Result.m9749constructorimpl(unit2);
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.INSTANCE;
                    Result.m9749constructorimpl(ResultKt.createFailure(th2));
                }
                throw new CallRuntime.CallProblem("内置助手的电话音频格式不兼容");
            }
            ParcelFileDescriptor.AutoCloseInputStream autoCloseInputStream = new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptorFd$app_release);
            ParcelFileDescriptor.AutoCloseOutputStream autoCloseOutputStream = new ParcelFileDescriptor.AutoCloseOutputStream(parcelFileDescriptorFd$app_release2);
            this.$w.setCapture(autoCloseInputStream);
            this.$w.setPlayback(autoCloseOutputStream);
            return new CallPcmBridge(autoCloseInputStream, autoCloseOutputStream, new AnonymousClass4(this.$helper, this.$w, null));
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallMediaOpsKt$runAudio$channel$3$1$4, reason: invalid class name */
        /* JADX INFO: compiled from: CallMediaOps.kt */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.calls.CallMediaOpsKt$runAudio$channel$3$1$4", f = "CallMediaOps.kt", i = {}, l = {TaskService.REQUEST_CLOSE_KEPT}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass4 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
            final /* synthetic */ IMikaShell $helper;
            final /* synthetic */ CallRuntime.Work $w;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass4(IMikaShell iMikaShell, CallRuntime.Work work, Continuation<? super AnonymousClass4> continuation) {
                super(1, continuation);
                this.$helper = iMikaShell;
                this.$w = work;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new AnonymousClass4(this.$helper, this.$w, continuation);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super Boolean> continuation) {
                return ((AnonymousClass4) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallMediaOpsKt$runAudio$channel$3$1$4$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: CallMediaOps.kt */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.wangzan101.mika.calls.CallMediaOpsKt$runAudio$channel$3$1$4$1", f = "CallMediaOps.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class C01381 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
                final /* synthetic */ IMikaShell $helper;
                final /* synthetic */ CallRuntime.Work $w;
                private /* synthetic */ Object L$0;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C01381(IMikaShell iMikaShell, CallRuntime.Work work, Continuation<? super C01381> continuation) {
                    super(2, continuation);
                    this.$helper = iMikaShell;
                    this.$w = work;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C01381 c01381 = new C01381(this.$helper, this.$w, continuation);
                    c01381.L$0 = obj;
                    return c01381;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
                    return ((C01381) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object objM9749constructorimpl;
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    IMikaShell iMikaShell = this.$helper;
                    CallRuntime.Work work = this.$w;
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        objM9749constructorimpl = Result.m9749constructorimpl(Boxing.boxBoolean(iMikaShell.flushCallAudio(work.getAudioOwner())));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                    }
                    return Result.m9755isFailureimpl(objM9749constructorimpl) ? Boxing.boxBoolean(false) : objM9749constructorimpl;
                }
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    obj = BuildersKt.withContext(Dispatchers.getIO(), new C01381(this.$helper, this.$w, null), this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return obj;
            }
        }
    }
}

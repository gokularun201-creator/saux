package com.wangzan101.mika.calls;

import com.wangzan101.mika.R;
import com.wangzan101.mika.cap.phone.shell.ShellService;
import com.wangzan101.mika.capsule.CapsuleController;
import com.wangzan101.mika.core.model.ChatModel;
import com.wangzan101.mika.core.model.ModelRole;
import com.wangzan101.mika.settings.ProviderModelFactoryKt;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CallHistoryOps.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\"\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0086@¢\u0006\u0002\u0010\u0007\u001a\"\u0010\b\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0086@¢\u0006\u0002\u0010\n\u001a\u001a\u0010\u000b\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0086@¢\u0006\u0002\u0010\f\u001a\u0012\u0010\r\u001a\u00020\u0001*\u00020\u0002H\u0086@¢\u0006\u0002\u0010\u000e\u001a\u001c\u0010\u000f\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0004H\u0000\u001a\u001a\u0010\u0013\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0086@¢\u0006\u0002\u0010\f\u001a(\u0010\u0014\u001a\u00020\u0006*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0080@¢\u0006\u0002\u0010\u0018¨\u0006\u0019"}, d2 = {"setHistoryHandled", "Lcom/wangzan101/mika/calls/CallActionResult;", "Lcom/wangzan101/mika/calls/CallRuntime;", "id", "", "handled", "", "(Lcom/wangzan101/mika/calls/CallRuntime;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveFollowUpDraft", "text", "(Lcom/wangzan101/mika/calls/CallRuntime;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteHistory", "(Lcom/wangzan101/mika/calls/CallRuntime;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearHistory", "(Lcom/wangzan101/mika/calls/CallRuntime;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "historyResult", "result", "Lcom/wangzan101/mika/calls/CallHistory$Result;", "message", "retrySummary", "summarizeCall", "transcript", "", "Lcom/wangzan101/mika/calls/CallTranscriptLine;", "(Lcom/wangzan101/mika/calls/CallRuntime;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CallHistoryOpsKt {

    /* JADX INFO: compiled from: CallHistoryOps.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CallHistory.Result.values().length];
            try {
                iArr[CallHistory.Result.SAVED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CallHistory.Result.NOT_FOUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CallHistory.Result.WRITE_FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallHistoryOpsKt$retrySummary$1, reason: invalid class name */
    /* JADX INFO: compiled from: CallHistoryOps.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallHistoryOpsKt", f = "CallHistoryOps.kt", i = {0}, l = {39}, m = "retrySummary", n = {"$this$retrySummary"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CallHistoryOpsKt.retrySummary(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallHistoryOpsKt$summarizeCall$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CallHistoryOps.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallHistoryOpsKt", f = "CallHistoryOps.kt", i = {0, 0, 1, 1, 2, 2, 2}, l = {48, CapsuleController.PILL_DP, 60}, m = "summarizeCall", n = {"$this$summarizeCall", "id", "$this$summarizeCall", "id", "$this$summarizeCall", "id", ShellService.KEY_COPY_SUMMARY}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$2"})
    static final class C08351 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C08351(Continuation<? super C08351> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CallHistoryOpsKt.summarizeCall(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallHistoryOpsKt$setHistoryHandled$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CallHistoryOps.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/calls/CallActionResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallHistoryOpsKt$setHistoryHandled$2", f = "CallHistoryOps.kt", i = {}, l = {10}, m = "invokeSuspend", n = {}, s = {})
    static final class C08342 extends SuspendLambda implements Function1<Continuation<? super CallActionResult>, Object> {
        final /* synthetic */ boolean $handled;
        final /* synthetic */ String $id;
        final /* synthetic */ CallRuntime $this_setHistoryHandled;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08342(CallRuntime callRuntime, String str, boolean z, Continuation<? super C08342> continuation) {
            super(1, continuation);
            this.$this_setHistoryHandled = callRuntime;
            this.$id = str;
            this.$handled = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C08342(this.$this_setHistoryHandled, this.$id, this.$handled, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super CallActionResult> continuation) {
            return ((C08342) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CallRuntime callRuntime;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CallRuntime callRuntime2 = this.$this_setHistoryHandled;
                this.L$0 = callRuntime2;
                this.label = 1;
                Object handled = callRuntime2.getRecords().setHandled(this.$id, this.$handled, this);
                if (handled == coroutine_suspended) {
                    return coroutine_suspended;
                }
                callRuntime = callRuntime2;
                obj = handled;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                callRuntime = (CallRuntime) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            return CallHistoryOpsKt.historyResult(callRuntime, (CallHistory.Result) obj, this.$handled ? "已标为已处理" : "已标为待处理");
        }
    }

    public static final Object setHistoryHandled(CallRuntime callRuntime, String str, boolean z, Continuation<? super CallActionResult> continuation) {
        return callRuntime.onMain$app_release(new C08342(callRuntime, str, z, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallHistoryOpsKt$saveFollowUpDraft$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CallHistoryOps.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/calls/CallActionResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallHistoryOpsKt$saveFollowUpDraft$2", f = "CallHistoryOps.kt", i = {}, l = {15}, m = "invokeSuspend", n = {}, s = {})
    static final class C08332 extends SuspendLambda implements Function1<Continuation<? super CallActionResult>, Object> {
        final /* synthetic */ String $id;
        final /* synthetic */ String $text;
        final /* synthetic */ CallRuntime $this_saveFollowUpDraft;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08332(String str, CallRuntime callRuntime, String str2, Continuation<? super C08332> continuation) {
            super(1, continuation);
            this.$text = str;
            this.$this_saveFollowUpDraft = callRuntime;
            this.$id = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C08332(this.$text, this.$this_saveFollowUpDraft, this.$id, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super CallActionResult> continuation) {
            return ((C08332) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CallRuntime callRuntime;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$text.length() > 600) {
                    CallRuntime callRuntime2 = this.$this_saveFollowUpDraft;
                    String string = callRuntime2.getApp().getString(R.string.calls_draft_save_failed);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    return callRuntime2.fail$app_release(string);
                }
                CallRuntime callRuntime3 = this.$this_saveFollowUpDraft;
                this.L$0 = callRuntime3;
                this.label = 1;
                Object objSaveFollowUpDraft = callRuntime3.getRecords().saveFollowUpDraft(this.$id, this.$text, this);
                if (objSaveFollowUpDraft == coroutine_suspended) {
                    return coroutine_suspended;
                }
                callRuntime = callRuntime3;
                obj = objSaveFollowUpDraft;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                callRuntime = (CallRuntime) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            String string2 = this.$this_saveFollowUpDraft.getApp().getString(R.string.calls_draft_saved);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return CallHistoryOpsKt.historyResult(callRuntime, (CallHistory.Result) obj, string2);
        }
    }

    public static final Object saveFollowUpDraft(CallRuntime callRuntime, String str, String str2, Continuation<? super CallActionResult> continuation) {
        return callRuntime.onMain$app_release(new C08332(str2, callRuntime, str, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallHistoryOpsKt$deleteHistory$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CallHistoryOps.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/calls/CallActionResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallHistoryOpsKt$deleteHistory$2", f = "CallHistoryOps.kt", i = {}, l = {19}, m = "invokeSuspend", n = {}, s = {})
    static final class C08312 extends SuspendLambda implements Function1<Continuation<? super CallActionResult>, Object> {
        final /* synthetic */ String $id;
        final /* synthetic */ CallRuntime $this_deleteHistory;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08312(CallRuntime callRuntime, String str, Continuation<? super C08312> continuation) {
            super(1, continuation);
            this.$this_deleteHistory = callRuntime;
            this.$id = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C08312(this.$this_deleteHistory, this.$id, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super CallActionResult> continuation) {
            return ((C08312) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CallRuntime callRuntime;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CallRuntime callRuntime2 = this.$this_deleteHistory;
                this.L$0 = callRuntime2;
                this.label = 1;
                Object objDelete = callRuntime2.getRecords().delete(this.$id, this);
                if (objDelete == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objDelete;
                callRuntime = callRuntime2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                callRuntime = (CallRuntime) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            return CallHistoryOpsKt.historyResult(callRuntime, (CallHistory.Result) obj, "已删除通话记录");
        }
    }

    public static final Object deleteHistory(CallRuntime callRuntime, String str, Continuation<? super CallActionResult> continuation) {
        return callRuntime.onMain$app_release(new C08312(callRuntime, str, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallHistoryOpsKt$clearHistory$2, reason: invalid class name */
    /* JADX INFO: compiled from: CallHistoryOps.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/calls/CallActionResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallHistoryOpsKt$clearHistory$2", f = "CallHistoryOps.kt", i = {}, l = {23}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super CallActionResult>, Object> {
        final /* synthetic */ CallRuntime $this_clearHistory;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(CallRuntime callRuntime, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$this_clearHistory = callRuntime;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass2(this.$this_clearHistory, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super CallActionResult> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CallRuntime callRuntime;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CallRuntime callRuntime2 = this.$this_clearHistory;
                this.L$0 = callRuntime2;
                this.label = 1;
                Object objClear = callRuntime2.getRecords().clear(this);
                if (objClear == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objClear;
                callRuntime = callRuntime2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                callRuntime = (CallRuntime) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            return CallHistoryOpsKt.historyResult(callRuntime, (CallHistory.Result) obj, "已清空通话记录");
        }
    }

    public static final Object clearHistory(CallRuntime callRuntime, Continuation<? super CallActionResult> continuation) {
        return callRuntime.onMain$app_release(new AnonymousClass2(callRuntime, null), continuation);
    }

    public static final CallActionResult historyResult(CallRuntime callRuntime, CallHistory.Result result, String message) {
        Intrinsics.checkNotNullParameter(callRuntime, "<this>");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(message, "message");
        int i = WhenMappings.$EnumSwitchMapping$0[result.ordinal()];
        if (i == 1) {
            return callRuntime.ok$app_release(message);
        }
        if (i == 2) {
            return callRuntime.fail$app_release("这条通话记录已不存在");
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return callRuntime.fail$app_release("无法保存通话记录变更，请重试");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object retrySummary(CallRuntime callRuntime, String str, Continuation<? super CallActionResult> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        Object next;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objRetryFailedSummary = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objRetryFailedSummary);
            if (!callRuntime.getSettings().getState().getValue().getSummaryEnabled()) {
                String string = callRuntime.getApp().getString(R.string.calls_summary_cloud_consent);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return new CallActionResult(false, string);
            }
            Iterator<T> it = callRuntime.getRecords().getState().getValue().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((CallRecord) next).getId(), str));
            CallRecord callRecord = (CallRecord) next;
            if (callRecord == null) {
                return new CallActionResult(false, "找不到这条通话记录");
            }
            if (callRecord.getTranscript().isEmpty()) {
                return new CallActionResult(false, "没有可用于总结的转写");
            }
            CallHistory records = callRuntime.getRecords();
            C08322 c08322 = new C08322(callRuntime, str, null);
            anonymousClass1.L$0 = callRuntime;
            anonymousClass1.label = 1;
            objRetryFailedSummary = records.retryFailedSummary(str, c08322, anonymousClass1);
            if (objRetryFailedSummary == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            callRuntime = (CallRuntime) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objRetryFailedSummary);
        }
        if (((Boolean) objRetryFailedSummary).booleanValue()) {
            return new CallActionResult(true, "摘要已更新");
        }
        String string2 = callRuntime.getApp().getString(R.string.calls_summary_failed);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return new CallActionResult(false, string2);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallHistoryOpsKt$retrySummary$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CallHistoryOps.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/wangzan101/mika/calls/CallRecord;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallHistoryOpsKt$retrySummary$2", f = "CallHistoryOps.kt", i = {}, l = {39}, m = "invokeSuspend", n = {}, s = {})
    static final class C08322 extends SuspendLambda implements Function2<CallRecord, Continuation<? super Boolean>, Object> {
        final /* synthetic */ String $id;
        final /* synthetic */ CallRuntime $this_retrySummary;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08322(CallRuntime callRuntime, String str, Continuation<? super C08322> continuation) {
            super(2, continuation);
            this.$this_retrySummary = callRuntime;
            this.$id = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C08322 c08322 = new C08322(this.$this_retrySummary, this.$id, continuation);
            c08322.L$0 = obj;
            return c08322;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CallRecord callRecord, Continuation<? super Boolean> continuation) {
            return ((C08322) create(callRecord, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CallRecord callRecord = (CallRecord) this.L$0;
                this.label = 1;
                obj = CallHistoryOpsKt.summarizeCall(this.$this_retrySummary, this.$id, callRecord.getTranscript(), this);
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

    /* JADX WARN: Code duplicated, block: B:48:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:50:0x010f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:51:0x0110  */
    /* JADX WARN: Code duplicated, block: B:55:0x012a  */
    /* JADX WARN: Code duplicated, block: B:60:0x0140  */
    /* JADX WARN: Code duplicated, block: B:61:0x0153  */
    /* JADX WARN: Code duplicated, block: B:63:0x0167 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:64:0x0168  */
    /* JADX WARN: Code duplicated, block: B:67:0x0173  */
    /* JADX WARN: Code duplicated, block: B:68:0x0175  */
    /* JADX WARN: Code duplicated, block: B:70:0x0178  */
    /* JADX WARN: Code duplicated, block: B:73:0x0190  */
    /* JADX WARN: Code duplicated, block: B:78:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code duplicated, block: B:80:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:91:0x01a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:? A[LOOP:0: B:71:0x018a->B:92:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x013b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:? A[LOOP:1: B:53:0x0124->B:95:?, LOOP_END, SYNTHETIC] */
    public static final Object summarizeCall(CallRuntime callRuntime, String str, List<CallTranscriptLine> list, Continuation<? super Boolean> continuation) {
        C08351 c08351;
        Object next;
        CallDirection direction;
        ChatModel chatModelM8367modelForp1OjvMs$default;
        CallSummary callSummary;
        CallRuntime callRuntime2;
        CallSummary callSummary2;
        Object summary;
        CallSummary callSummary3;
        String str2;
        CallRuntime callRuntime3;
        CallHistory records;
        SummaryStatus summaryStatus;
        String str3;
        CallRuntime callRuntime4;
        CallRecord callRecord;
        boolean z;
        CallRecord callRecord2;
        final CallRuntime callRuntime5 = callRuntime;
        String str4 = str;
        if (continuation instanceof C08351) {
            c08351 = (C08351) continuation;
            if ((c08351.label & Integer.MIN_VALUE) != 0) {
                c08351.label -= Integer.MIN_VALUE;
            } else {
                c08351 = new C08351(continuation);
            }
        } else {
            c08351 = new C08351(continuation);
        }
        Object objGenerate = c08351.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c08351.label;
        boolean z2 = false;
        Object obj = null;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objGenerate);
                Iterator<T> it = callRuntime.getRecords().getState().getValue().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.areEqual(((CallRecord) next).getId(), str4));
                CallRecord callRecord3 = (CallRecord) next;
                if (callRecord3 == null || (direction = callRecord3.getDirection()) == null) {
                    direction = CallDirection.INCOMING;
                }
                CallDirection callDirection = direction;
                try {
                    if (callRuntime.getSettings().getState().getValue().getSummaryEnabled() && (chatModelM8367modelForp1OjvMs$default = ProviderModelFactoryKt.m8367modelForp1OjvMs$default(callRuntime.getApp().getProviders(), ModelRole.Main, null, 2, null)) != null) {
                        CallSummaryGenerator callSummaryGenerator = CallSummaryGenerator.INSTANCE;
                        Function0<Boolean> function0 = new Function0() { // from class: com.wangzan101.mika.calls.CallHistoryOpsKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Boolean.valueOf(CallHistoryOpsKt.summarizeCall$lambda$3$lambda$2(callRuntime5));
                            }
                        };
                        c08351.L$0 = callRuntime5;
                        c08351.L$1 = str4;
                        c08351.label = 1;
                        objGenerate = callSummaryGenerator.generate(chatModelM8367modelForp1OjvMs$default, list, callDirection, function0, c08351);
                        if (objGenerate == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        callSummary = null;
                    }
                    CallSummary callSummary4 = callSummary;
                    callRuntime2 = callRuntime5;
                    callSummary2 = callSummary4;
                } catch (Exception unused) {
                    callRuntime2 = callRuntime5;
                    callSummary2 = null;
                }
                if (callSummary2 == null) {
                    records = callRuntime2.getRecords();
                    summaryStatus = SummaryStatus.FAILED;
                    c08351.L$0 = callRuntime2;
                    c08351.L$1 = str4;
                    c08351.label = 2;
                    if (records.setSummary(str4, null, summaryStatus, c08351) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str3 = str4;
                    callRuntime4 = callRuntime2;
                    for (Object obj2 : callRuntime4.getRecords().getState().getValue()) {
                        if (Intrinsics.areEqual(((CallRecord) obj2).getId(), str3)) {
                            obj = obj2;
                            break;
                        }
                    }
                    callRecord = (CallRecord) obj;
                    if (callRecord != null) {
                        callRuntime4.getNotifications().updateCompletedSummary(str3, callRecord.getNumber(), callRecord.getDirection(), null, true);
                    }
                    return Boxing.boxBoolean(z2);
                }
                CallHistory records2 = callRuntime2.getRecords();
                SummaryStatus summaryStatus2 = SummaryStatus.READY;
                c08351.L$0 = callRuntime2;
                c08351.L$1 = str4;
                c08351.L$2 = callSummary2;
                c08351.label = 3;
                summary = records2.setSummary(str4, callSummary2, summaryStatus2, c08351);
                if (summary == coroutine_suspended) {
                    return coroutine_suspended;
                }
                callSummary3 = callSummary2;
                str2 = str4;
                callRuntime3 = callRuntime2;
                objGenerate = summary;
                if (objGenerate == CallHistory.Result.SAVED) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    for (Object obj3 : callRuntime3.getRecords().getState().getValue()) {
                        if (Intrinsics.areEqual(((CallRecord) obj3).getId(), str2)) {
                            obj = obj3;
                            break;
                        }
                    }
                    callRecord2 = (CallRecord) obj;
                    if (callRecord2 != null) {
                        callRuntime3.getNotifications().updateCompletedSummary(str2, callRecord2.getNumber(), callRecord2.getDirection(), callSummary3, false);
                    }
                }
                if (z) {
                    z2 = true;
                }
                return Boxing.boxBoolean(z2);
            }
            if (i != 1) {
                if (i == 2) {
                    String str5 = (String) c08351.L$1;
                    callRuntime4 = (CallRuntime) c08351.L$0;
                    ResultKt.throwOnFailure(objGenerate);
                    str3 = str5;
                    while (r0.hasNext()) {
                        if (Intrinsics.areEqual(((CallRecord) obj2).getId(), str3)) {
                            obj = obj2;
                            break;
                        }
                    }
                    callRecord = (CallRecord) obj;
                    if (callRecord != null) {
                        callRuntime4.getNotifications().updateCompletedSummary(str3, callRecord.getNumber(), callRecord.getDirection(), null, true);
                    }
                    return Boxing.boxBoolean(z2);
                }
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                CallSummary callSummary5 = (CallSummary) c08351.L$2;
                String str6 = (String) c08351.L$1;
                callRuntime3 = (CallRuntime) c08351.L$0;
                ResultKt.throwOnFailure(objGenerate);
                callSummary3 = callSummary5;
                str2 = str6;
                if (objGenerate == CallHistory.Result.SAVED) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    while (r1.hasNext()) {
                        if (Intrinsics.areEqual(((CallRecord) obj3).getId(), str2)) {
                            obj = obj3;
                            break;
                        }
                    }
                    callRecord2 = (CallRecord) obj;
                    if (callRecord2 != null) {
                        callRuntime3.getNotifications().updateCompletedSummary(str2, callRecord2.getNumber(), callRecord2.getDirection(), callSummary3, false);
                    }
                }
                if (z) {
                    z2 = true;
                }
                return Boxing.boxBoolean(z2);
            }
            String str7 = (String) c08351.L$1;
            CallRuntime callRuntime6 = (CallRuntime) c08351.L$0;
            try {
                ResultKt.throwOnFailure(objGenerate);
                str4 = str7;
                callRuntime5 = callRuntime6;
            } catch (Exception unused2) {
                str4 = str7;
                callRuntime5 = callRuntime6;
                callRuntime2 = callRuntime5;
                callSummary2 = null;
            }
            callSummary = (CallSummary) objGenerate;
            CallSummary callSummary6 = callSummary;
            callRuntime2 = callRuntime5;
            callSummary2 = callSummary6;
            if (callSummary2 == null) {
                records = callRuntime2.getRecords();
                summaryStatus = SummaryStatus.FAILED;
                c08351.L$0 = callRuntime2;
                c08351.L$1 = str4;
                c08351.label = 2;
                if (records.setSummary(str4, null, summaryStatus, c08351) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str3 = str4;
                callRuntime4 = callRuntime2;
                while (r0.hasNext()) {
                    if (Intrinsics.areEqual(((CallRecord) obj2).getId(), str3)) {
                        obj = obj2;
                        break;
                    }
                }
                callRecord = (CallRecord) obj;
                if (callRecord != null) {
                    callRuntime4.getNotifications().updateCompletedSummary(str3, callRecord.getNumber(), callRecord.getDirection(), null, true);
                }
                return Boxing.boxBoolean(z2);
            }
            CallHistory records3 = callRuntime2.getRecords();
            SummaryStatus summaryStatus3 = SummaryStatus.READY;
            c08351.L$0 = callRuntime2;
            c08351.L$1 = str4;
            c08351.L$2 = callSummary2;
            c08351.label = 3;
            summary = records3.setSummary(str4, callSummary2, summaryStatus3, c08351);
            if (summary == coroutine_suspended) {
                return coroutine_suspended;
            }
            callSummary3 = callSummary2;
            str2 = str4;
            callRuntime3 = callRuntime2;
            objGenerate = summary;
            if (objGenerate == CallHistory.Result.SAVED) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                while (r1.hasNext()) {
                    if (Intrinsics.areEqual(((CallRecord) obj3).getId(), str2)) {
                        obj = obj3;
                        break;
                    }
                }
                callRecord2 = (CallRecord) obj;
                if (callRecord2 != null) {
                    callRuntime3.getNotifications().updateCompletedSummary(str2, callRecord2.getNumber(), callRecord2.getDirection(), callSummary3, false);
                }
            }
            if (z) {
                z2 = true;
            }
            return Boxing.boxBoolean(z2);
        } catch (CancellationException e) {
            throw e;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean summarizeCall$lambda$3$lambda$2(CallRuntime callRuntime) {
        return callRuntime.getSettings().getState().getValue().getSummaryEnabled();
    }
}

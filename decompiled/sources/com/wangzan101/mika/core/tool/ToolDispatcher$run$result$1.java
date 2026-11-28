package com.wangzan101.mika.core.tool;

import com.wangzan101.mika.core.device.access.AppAccessDenied;
import com.wangzan101.mika.core.prompt.Feedback;
import com.wangzan101.mika.core.run.SteerSignalKt;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: ToolDispatcher.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "reportsEffect", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.core.tool.ToolDispatcher$run$result$1", f = "ToolDispatcher.kt", i = {0, 1}, l = {316, 317}, m = "invokeSuspend", n = {"outerMcpConnector", "outerMcpConnector"}, s = {"L$0", "L$0"})
final class ToolDispatcher$run$result$1 extends SuspendLambda implements Function2<Boolean, Continuation<? super ToolExecution>, Object> {
    final /* synthetic */ Args $args;
    final /* synthetic */ Ref.ObjectRef<String> $mcpConnector;
    final /* synthetic */ AgentTool $tool;
    Object L$0;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ ToolDispatcher this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ToolDispatcher$run$result$1(ToolDispatcher toolDispatcher, AgentTool agentTool, Args args, Ref.ObjectRef<String> objectRef, Continuation<? super ToolDispatcher$run$result$1> continuation) {
        super(2, continuation);
        this.this$0 = toolDispatcher;
        this.$tool = agentTool;
        this.$args = args;
        this.$mcpConnector = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ToolDispatcher$run$result$1 toolDispatcher$run$result$1 = new ToolDispatcher$run$result$1(this.this$0, this.$tool, this.$args, this.$mcpConnector, continuation);
        toolDispatcher$run$result$1.Z$0 = ((Boolean) obj).booleanValue();
        return toolDispatcher$run$result$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super ToolExecution> continuation) {
        return invoke(bool.booleanValue(), continuation);
    }

    public final Object invoke(boolean z, Continuation<? super ToolExecution> continuation) {
        return ((ToolDispatcher$run$result$1) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00a0 A[Catch: all -> 0x002b, Exception -> 0x002e, CancellationException -> 0x0031, ArgError -> 0x0034, AppAccessDenied -> 0x0037, TRY_LEAVE, TryCatch #8 {all -> 0x002b, blocks: (B:7:0x0016, B:37:0x009c, B:39:0x00a0, B:45:0x00ac, B:47:0x00c6, B:48:0x00d2, B:51:0x00e4, B:54:0x00e7, B:59:0x010e, B:12:0x0027, B:31:0x007c), top: B:62:0x000c }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r2v3, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v8, types: [T, java.lang.String] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        ToolExecution toolExecutionFail$default;
        String str;
        String str2;
        String str3;
        String coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    boolean z = this.Z$0;
                    String mcpConnector = this.this$0.getCtx().getMcpConnector();
                    this.this$0.getCtx().setMcpConnector(null);
                    this.this$0.getCtx().setReportsEffect(z);
                    try {
                        if (this.$tool.getYieldsToSteer()) {
                            this.L$0 = mcpConnector;
                            this.label = 2;
                            obj = SteerSignalKt.waitOrSteer(new AnonymousClass1(this.$tool, this.$args, this.this$0, null), this);
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            str2 = mcpConnector;
                            toolExecutionFail$default = (ToolExecution) obj;
                            str = str2;
                            if (toolExecutionFail$default == null) {
                                toolExecutionFail$default = ToolResultsKt.failCode("skipped_for_new_message");
                                str = str2;
                            }
                        } else {
                            this.L$0 = mcpConnector;
                            this.label = 1;
                            obj = this.$tool.execute(this.$args, this.this$0.getCtx(), this);
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            str3 = mcpConnector;
                            toolExecutionFail$default = (ToolExecution) obj;
                            str = str3;
                        }
                    } catch (AppAccessDenied e) {
                        throw e;
                    } catch (ArgError e2) {
                        e = e2;
                        coroutine_suspended = mcpConnector;
                        toolExecutionFail$default = ToolResultsKt.invalid(e);
                        str = coroutine_suspended;
                    } catch (CancellationException e3) {
                        throw e3;
                    } catch (Exception e4) {
                        e = e4;
                        coroutine_suspended = mcpConnector;
                        Feedback feedback = Feedback.INSTANCE;
                        Pair<String, ? extends Object>[] pairArr = new Pair[2];
                        pairArr[0] = TuplesKt.to("tool", this.$tool.getName());
                        String message = e.getMessage();
                        if (message == null) {
                            message = Reflection.getOrCreateKotlinClass(e.getClass()).getSimpleName();
                        }
                        pairArr[1] = TuplesKt.to("error", message);
                        toolExecutionFail$default = ToolResultsKt.fail$default("operation_failed", feedback.format("operation_failed", pairArr), false, 4, null);
                        str = coroutine_suspended;
                    } catch (Throwable th) {
                        th = th;
                        coroutine_suspended = mcpConnector;
                        this.this$0.getCtx().setReportsEffect(false);
                        this.$mcpConnector.element = this.this$0.getCtx().getMcpConnector();
                        this.this$0.getCtx().setMcpConnector(coroutine_suspended);
                        throw th;
                    }
                } else if (i == 1) {
                    String str4 = (String) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    str3 = str4;
                    toolExecutionFail$default = (ToolExecution) obj;
                    str = str3;
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    String str5 = (String) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    str2 = str5;
                    toolExecutionFail$default = (ToolExecution) obj;
                    str = str2;
                    if (toolExecutionFail$default == null) {
                        toolExecutionFail$default = ToolResultsKt.failCode("skipped_for_new_message");
                        str = str2;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (AppAccessDenied e5) {
            throw e5;
        } catch (ArgError e6) {
            e = e6;
        } catch (CancellationException e7) {
            throw e7;
        } catch (Exception e8) {
            e = e8;
        }
        this.this$0.getCtx().setReportsEffect(false);
        this.$mcpConnector.element = this.this$0.getCtx().getMcpConnector();
        this.this$0.getCtx().setMcpConnector(str);
        return toolExecutionFail$default;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.tool.ToolDispatcher$run$result$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: ToolDispatcher.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/tool/ToolExecution;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.tool.ToolDispatcher$run$result$1$1", f = "ToolDispatcher.kt", i = {}, l = {317}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super ToolExecution>, Object> {
        final /* synthetic */ Args $args;
        final /* synthetic */ AgentTool $tool;
        int label;
        final /* synthetic */ ToolDispatcher this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(AgentTool agentTool, Args args, ToolDispatcher toolDispatcher, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$tool = agentTool;
            this.$args = args;
            this.this$0 = toolDispatcher;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(this.$tool, this.$args, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super ToolExecution> continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = this.$tool.execute(this.$args, this.this$0.getCtx(), this);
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

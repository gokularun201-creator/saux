package com.wangzan101.mika.core.device.shell;

import androidx.core.view.MotionEventCompat;
import androidx.exifinterface.media.ExifInterface;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.task.TaskService;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: HelperLink.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0002BA\u0012\u000e\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\b\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b¢\u0006\u0004\b\f\u0010\rJ\u0006\u0010\u001a\u001a\u00020\tJ\u0006\u0010\u001b\u001a\u00020\tJ\u0006\u0010\u001c\u001a\u00020\tR\u0016\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u000e\u0010\u0017\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/wangzan101/mika/core/device/shell/HelperLink;", ExifInterface.GPS_DIRECTION_TRUE, "", TaskService.EXTRA_SOURCE, "Lkotlinx/coroutines/flow/StateFlow;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "release", "Lkotlin/Function1;", "", "need", "Lkotlin/Function0;", "<init>", "(Lkotlinx/coroutines/flow/StateFlow;Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "_shell", "Lkotlinx/coroutines/flow/MutableStateFlow;", "shell", "getShell", "()Lkotlinx/coroutines/flow/StateFlow;", "_dropped", "", "dropped", "getDropped", "wanted", "job", "Lkotlinx/coroutines/Job;", "bind", "unbind", "reconnect", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HelperLink<T> {
    private final MutableStateFlow<Boolean> _dropped;
    private final MutableStateFlow<T> _shell;
    private final StateFlow<Boolean> dropped;
    private Job job;
    private final Function0<Unit> need;
    private final Function1<T, Unit> release;
    private final CoroutineScope scope;
    private final StateFlow<T> shell;
    private final StateFlow<T> source;
    private boolean wanted;

    /* JADX WARN: Multi-variable type inference failed */
    public HelperLink(StateFlow<? extends T> source, CoroutineScope scope, Function1<? super T, Unit> release, Function0<Unit> need) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(release, "release");
        Intrinsics.checkNotNullParameter(need, "need");
        this.source = source;
        this.scope = scope;
        this.release = release;
        this.need = need;
        MutableStateFlow<T> MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this._shell = MutableStateFlow;
        this.shell = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow<Boolean> MutableStateFlow2 = StateFlowKt.MutableStateFlow(false);
        this._dropped = MutableStateFlow2;
        this.dropped = FlowKt.asStateFlow(MutableStateFlow2);
    }

    public final StateFlow<T> getShell() {
        return this.shell;
    }

    public final StateFlow<Boolean> getDropped() {
        return this.dropped;
    }

    public final synchronized void bind() {
        if (this.wanted) {
            return;
        }
        this.wanted = true;
        this.job = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass1(this, new Ref.BooleanRef(), null), 3, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.device.shell.HelperLink$bind$1, reason: invalid class name */
    /* JADX INFO: compiled from: HelperLink.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.device.shell.HelperLink$bind$1", f = "HelperLink.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_7}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.BooleanRef $seen;
        int label;
        final /* synthetic */ HelperLink<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(HelperLink<T> helperLink, Ref.BooleanRef booleanRef, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = helperLink;
            this.$seen = booleanRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$seen, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow stateFlow = ((HelperLink) this.this$0).source;
                final HelperLink<T> helperLink = this.this$0;
                final Ref.BooleanRef booleanRef = this.$seen;
                this.label = 1;
                if (stateFlow.collect(new FlowCollector() { // from class: com.wangzan101.mika.core.device.shell.HelperLink.bind.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(T t, Continuation<? super Unit> continuation) {
                        HelperLink<T> helperLink2 = helperLink;
                        Ref.BooleanRef booleanRef2 = booleanRef;
                        synchronized (helperLink2) {
                            if (!((HelperLink) helperLink2).wanted) {
                                return Unit.INSTANCE;
                            }
                            ((HelperLink) helperLink2)._shell.setValue(t);
                            if (t == null) {
                                ((HelperLink) helperLink2)._dropped.setValue(Boxing.boxBoolean(booleanRef2.element));
                            } else {
                                booleanRef2.element = true;
                                ((HelperLink) helperLink2)._dropped.setValue(Boxing.boxBoolean(false));
                            }
                            Unit unit = Unit.INSTANCE;
                            if (t == null) {
                                ((HelperLink) helperLink).need.invoke();
                            }
                            return Unit.INSTANCE;
                        }
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    public final synchronized void unbind() {
        if (this.wanted) {
            this.wanted = false;
            Job job = this.job;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.job = null;
            T value = this._shell.getValue();
            this._shell.setValue(null);
            this._dropped.setValue(false);
            if (value != null) {
                BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C13511(this, value, null), 3, null);
            }
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.device.shell.HelperLink$unbind$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HelperLink.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.device.shell.HelperLink$unbind$1", f = "HelperLink.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C13511 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ T $last;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ HelperLink<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C13511(HelperLink<T> helperLink, T t, Continuation<? super C13511> continuation) {
            super(2, continuation);
            this.this$0 = helperLink;
            this.$last = t;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C13511 c13511 = new C13511(this.this$0, this.$last, continuation);
            c13511.L$0 = obj;
            return c13511;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C13511) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            HelperLink<T> helperLink = this.this$0;
            T t = this.$last;
            try {
                Result.Companion companion = Result.INSTANCE;
                ((HelperLink) helperLink).release.invoke(t);
                Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            return Unit.INSTANCE;
        }
    }

    public final void reconnect() {
        boolean z;
        synchronized (this) {
            z = this.wanted && this._shell.getValue() == null;
        }
        if (z) {
            this.need.invoke();
        }
    }
}

package com.wangzan101.mika.chat.ui;

import androidx.activity.BackEventCompat;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.material3.DrawerValue;
import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.ui.theme.MikaMotion;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: ChatWithDrawer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00070\u0001¢\u0006\u0002\b\u00022\u0011\u0010\u0003\u001a\r\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlin/jvm/JvmSuppressWildcards;", NotificationCompat.CATEGORY_PROGRESS, "Lkotlinx/coroutines/flow/Flow;", "Landroidx/activity/BackEventCompat;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatWithDrawerKt$ChatWithDrawer$14$8$1", f = "ChatWithDrawer.kt", i = {}, l = {243, 244, 244, 245}, m = "invokeSuspend", n = {}, s = {})
final class ChatWithDrawerKt$ChatWithDrawer$14$8$1 extends SuspendLambda implements Function2<Flow<BackEventCompat>, Continuation<Unit>, Object> {
    final /* synthetic */ Animatable<Float, AnimationVector1D> $backProgress;
    final /* synthetic */ ChatDrawerState $drawer;
    final /* synthetic */ boolean $reduceMotion;
    final /* synthetic */ CoroutineScope $scope;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatWithDrawerKt$ChatWithDrawer$14$8$1(boolean z, ChatDrawerState chatDrawerState, Animatable<Float, AnimationVector1D> animatable, CoroutineScope coroutineScope, Continuation<? super ChatWithDrawerKt$ChatWithDrawer$14$8$1> continuation) {
        super(2, continuation);
        this.$reduceMotion = z;
        this.$drawer = chatDrawerState;
        this.$backProgress = animatable;
        this.$scope = coroutineScope;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ChatWithDrawerKt$ChatWithDrawer$14$8$1 chatWithDrawerKt$ChatWithDrawer$14$8$1 = new ChatWithDrawerKt$ChatWithDrawer$14$8$1(this.$reduceMotion, this.$drawer, this.$backProgress, this.$scope, continuation);
        chatWithDrawerKt$ChatWithDrawer$14$8$1.L$0 = obj;
        return chatWithDrawerKt$ChatWithDrawer$14$8$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Flow<BackEventCompat> flow, Continuation<Unit> continuation) {
        return ((ChatWithDrawerKt$ChatWithDrawer$14$8$1) create(flow, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x007a A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flow = (Flow) this.L$0;
                final Animatable<Float, AnimationVector1D> animatable = this.$backProgress;
                this.label = 1;
                if (flow.collect(new FlowCollector() { // from class: com.wangzan101.mika.chat.ui.ChatWithDrawerKt$ChatWithDrawer$14$8$1.1
                    public final Object emit(BackEventCompat backEventCompat, Continuation<? super Unit> continuation) {
                        Object objSnapTo = animatable.snapTo(Boxing.boxFloat(backEventCompat.getProgress()), continuation);
                        return objSnapTo == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSnapTo : Unit.INSTANCE;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((BackEventCompat) obj2, (Continuation<? super Unit>) continuation);
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else if (i == 2 || i == 3) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 4;
                    if (this.$backProgress.snapTo(Boxing.boxFloat(0.0f), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            if (this.$reduceMotion) {
                this.label = 2;
                if (this.$drawer.snapTo(DrawerValue.Closed, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                this.label = 3;
                if (this.$drawer.close(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            this.label = 4;
            if (this.$backProgress.snapTo(Boxing.boxFloat(0.0f), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        } catch (CancellationException e) {
            BuildersKt__Builders_commonKt.launch$default(this.$scope, null, null, new AnonymousClass2(this.$reduceMotion, this.$backProgress, null), 3, null);
            throw e;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.ChatWithDrawerKt$ChatWithDrawer$14$8$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: ChatWithDrawer.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatWithDrawerKt$ChatWithDrawer$14$8$1$2", f = "ChatWithDrawer.kt", i = {}, l = {248, 249}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Animatable<Float, AnimationVector1D> $backProgress;
        final /* synthetic */ boolean $reduceMotion;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(boolean z, Animatable<Float, AnimationVector1D> animatable, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$reduceMotion = z;
            this.$backProgress = animatable;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$reduceMotion, this.$backProgress, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$reduceMotion) {
                    this.label = 1;
                    if (this.$backProgress.snapTo(Boxing.boxFloat(0.0f), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Unit unit = Unit.INSTANCE;
                } else {
                    this.label = 2;
                    if (Animatable.animateTo$default(this.$backProgress, Boxing.boxFloat(0.0f), AnimationSpecKt.tween$default(180, 0, MikaMotion.INSTANCE.getDecelerate(), 2, null), null, null, this, 12, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
                Unit unit2 = Unit.INSTANCE;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }
}

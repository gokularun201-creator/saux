package com.wangzan101.mika.skills.ui;

import androidx.compose.runtime.ProduceStateScope;
import androidx.exifinterface.media.ExifInterface;
import com.wangzan101.mika.R;
import java.io.IOException;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: compiled from: SkillMarketScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "Landroidx/compose/runtime/ProduceStateScope;", "Lcom/wangzan101/mika/skills/ui/MarketLoad;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.skills.ui.SkillMarketScreenKt$marketLoad$1$1", f = "SkillMarketScreen.kt", i = {}, l = {121}, m = "invokeSuspend", n = {}, s = {})
final class SkillMarketScreenKt$marketLoad$1$1<T> extends SuspendLambda implements Function2<ProduceStateScope<MarketLoad<T>>, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function0<T> $fetch;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    SkillMarketScreenKt$marketLoad$1$1(Function0<? extends T> function0, Continuation<? super SkillMarketScreenKt$marketLoad$1$1> continuation) {
        super(2, continuation);
        this.$fetch = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SkillMarketScreenKt$marketLoad$1$1 skillMarketScreenKt$marketLoad$1$1 = new SkillMarketScreenKt$marketLoad$1$1(this.$fetch, continuation);
        skillMarketScreenKt$marketLoad$1$1.L$0 = obj;
        return skillMarketScreenKt$marketLoad$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProduceStateScope<MarketLoad<T>> produceStateScope, Continuation<? super Unit> continuation) {
        return ((SkillMarketScreenKt$marketLoad$1$1) create(produceStateScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProduceStateScope produceStateScope;
        ProduceStateScope produceStateScope2;
        MarketLoad marketLoad;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ProduceStateScope produceStateScope3 = (ProduceStateScope) this.L$0;
                try {
                    this.L$0 = produceStateScope3;
                    this.L$1 = produceStateScope3;
                    this.label = 1;
                    Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(this.$fetch, null), this);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    produceStateScope2 = produceStateScope3;
                    obj = objWithContext;
                    produceStateScope = produceStateScope2;
                } catch (IOException unused) {
                    produceStateScope = produceStateScope3;
                    marketLoad = new MarketLoad(null, Boxing.boxInt(R.string.market_network_error), 1, null);
                    produceStateScope2 = produceStateScope;
                } catch (IllegalArgumentException unused2) {
                    produceStateScope = produceStateScope3;
                    marketLoad = new MarketLoad(null, Boxing.boxInt(R.string.market_invalid), 1, null);
                    produceStateScope2 = produceStateScope;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                produceStateScope2 = (ProduceStateScope) this.L$1;
                produceStateScope = (ProduceStateScope) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (IOException unused3) {
                    marketLoad = new MarketLoad(null, Boxing.boxInt(R.string.market_network_error), 1, null);
                    produceStateScope2 = produceStateScope;
                } catch (IllegalArgumentException unused4) {
                    marketLoad = new MarketLoad(null, Boxing.boxInt(R.string.market_invalid), 1, null);
                    produceStateScope2 = produceStateScope;
                }
            }
            marketLoad = new MarketLoad(obj, null, 2, null);
            produceStateScope2.setValue(marketLoad);
            return Unit.INSTANCE;
        } catch (CancellationException e) {
            throw e;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.skills.ui.SkillMarketScreenKt$marketLoad$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: SkillMarketScreen.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.skills.ui.SkillMarketScreenKt$marketLoad$1$1$1", f = "SkillMarketScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super T>, Object> {
        final /* synthetic */ Function0<T> $fetch;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(Function0<? extends T> function0, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$fetch = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$fetch, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super T> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return this.$fetch.invoke();
        }
    }
}

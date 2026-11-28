package com.wangzan101.mika.proactive;

import android.content.Context;
import android.util.Log;
import com.wangzan101.mika.MikaApp;
import com.wangzan101.mika.settings.FeatureFlags;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: NoticeHintList.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u0018\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0007\u001a\u00020\bH\u0086@¢\u0006\u0002\u0010\u000bR\u000e\u0010\f\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/wangzan101/mika/proactive/NoticeHintList;", "", "<init>", "()V", "unseenCount", "Lkotlinx/coroutines/flow/Flow;", "", "context", "Landroid/content/Context;", "openTalk", "", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "TAG", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NoticeHintList {
    public static final int $stable = 0;
    public static final NoticeHintList INSTANCE = new NoticeHintList();
    private static final String TAG = "MikaNoticeHint";

    /* JADX INFO: renamed from: com.wangzan101.mika.proactive.NoticeHintList$openTalk$1, reason: invalid class name */
    /* JADX INFO: compiled from: NoticeHintList.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.proactive.NoticeHintList", f = "NoticeHintList.kt", i = {}, l = {41}, m = "openTalk", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NoticeHintList.this.openTalk(null, this);
        }
    }

    private NoticeHintList() {
    }

    public final Flow<Integer> unseenCount(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return FlowKt.distinctUntilChanged(FlowKt.transformLatest(FeatureFlags.INSTANCE.get(context).proactiveChanges(), new NoticeHintList$unseenCount$$inlined$flatMapLatest$1(null, context)));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object openTalk(Context context, Continuation<? super String> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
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
        Object objOpenHintTalk = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objOpenHintTalk);
                Context applicationContext = context.getApplicationContext();
                Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
                ProactiveRuntime proactive = ((MikaApp) applicationContext).getProactive();
                anonymousClass1.label = 1;
                objOpenHintTalk = proactive.openHintTalk(anonymousClass1);
                if (objOpenHintTalk == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objOpenHintTalk);
            }
            return (String) objOpenHintTalk;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            Log.w(TAG, "could not open the notice talk: " + e2.getClass().getSimpleName());
            return null;
        }
    }
}

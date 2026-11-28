package com.wangzan101.mika.task;

import com.wangzan101.mika.cap.phone.a11y.AndroidScreen;
import com.wangzan101.mika.cap.web.cdp.DesktopProfile;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: RunPhoneStage.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001H\n"}, d2 = {"<anonymous>", "", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.task.RunPhoneStageKt$assemblePhone$accessedPhone$1", f = "RunPhoneStage.kt", i = {}, l = {DesktopProfile.WINDOW_CHROME_PX}, m = "invokeSuspend", n = {}, s = {})
final class RunPhoneStageKt$assemblePhone$accessedPhone$1 extends SuspendLambda implements Function1<Continuation<? super List<? extends String>>, Object> {
    final /* synthetic */ TaskRun $this_assemblePhone;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RunPhoneStageKt$assemblePhone$accessedPhone$1(TaskRun taskRun, Continuation<? super RunPhoneStageKt$assemblePhone$accessedPhone$1> continuation) {
        super(1, continuation);
        this.$this_assemblePhone = taskRun;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new RunPhoneStageKt$assemblePhone$accessedPhone$1(this.$this_assemblePhone, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Continuation<? super List<? extends String>> continuation) {
        return invoke2((Continuation<? super List<String>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Continuation<? super List<String>> continuation) {
        return ((RunPhoneStageKt$assemblePhone$accessedPhone$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003a  */
    /* JADX WARN: Code duplicated, block: B:20:? A[RETURN, SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List list;
        AndroidScreen screen;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            PhoneSide phone = this.$this_assemblePhone.getPhone();
            if (phone == null || (screen = phone.getScreen()) == null) {
                list = null;
            } else {
                this.label = 1;
                obj = screen.accessPackages(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            if (list == null) {
                return CollectionsKt.emptyList();
            }
            return list;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        list = (List) obj;
        if (list == null) {
            return CollectionsKt.emptyList();
        }
        return list;
    }
}

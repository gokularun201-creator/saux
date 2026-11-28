package com.wangzan101.mika.selfcheck;

import com.wangzan101.mika.cap.phone.a11y.AndroidScreen;
import com.wangzan101.mika.cap.phone.display.AgentDisplay;
import com.wangzan101.mika.core.screen.uistate.ScreenSnapshot;
import com.wangzan101.mika.core.screen.uistate.UiElement;
import com.wangzan101.mika.shell.IMikaShell;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AndroidSelfCheck.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.selfcheck.AndroidSelfCheck$runScreenOffStages$5$changed$1", f = "AndroidSelfCheck.kt", i = {0}, l = {319}, m = "invokeSuspend", n = {"target"}, s = {"L$0"})
final class AndroidSelfCheck$runScreenOffStages$5$changed$1 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
    final /* synthetic */ AgentDisplay $d;
    final /* synthetic */ AndroidScreen $s;
    final /* synthetic */ IMikaShell $sh;
    final /* synthetic */ Function0<Boolean> $valid;
    final /* synthetic */ ScreenSnapshot $window;
    Object L$0;
    int label;
    final /* synthetic */ AndroidSelfCheck this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AndroidSelfCheck$runScreenOffStages$5$changed$1(AndroidSelfCheck androidSelfCheck, IMikaShell iMikaShell, AgentDisplay agentDisplay, AndroidScreen androidScreen, Function0<Boolean> function0, ScreenSnapshot screenSnapshot, Continuation<? super AndroidSelfCheck$runScreenOffStages$5$changed$1> continuation) {
        super(1, continuation);
        this.this$0 = androidSelfCheck;
        this.$sh = iMikaShell;
        this.$d = agentDisplay;
        this.$s = androidScreen;
        this.$valid = function0;
        this.$window = screenSnapshot;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new AndroidSelfCheck$runScreenOffStages$5$changed$1(this.this$0, this.$sh, this.$d, this.$s, this.$valid, this.$window, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Boolean> continuation) {
        return ((AndroidSelfCheck$runScreenOffStages$5$changed$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00e3  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws AndroidSelfCheck.ScreenOffInterrupted {
        String str;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean z = true;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AndroidSelfCheck.runScreenOffStages$verifyLock(this.$valid);
            String str2 = this.this$0.topPackage(this.$sh, this.$d.getDisplayId());
            if (str2 == null || !this.this$0.systemPackage(str2)) {
                z = false;
            } else {
                this.L$0 = str2;
                this.label = 1;
                Object objPeek = this.$s.peek(this);
                if (objPeek == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str = str2;
                obj = objPeek;
            }
            return Boxing.boxBoolean(z);
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        str = (String) this.L$0;
        ResultKt.throwOnFailure(obj);
        ScreenSnapshot screenSnapshotSelfCheckWindowContent = AndroidSelfCheckKt.selfCheckWindowContent((ScreenSnapshot) obj, str);
        List<UiElement> elements = screenSnapshotSelfCheckWindowContent != null ? screenSnapshotSelfCheckWindowContent.getElements() : null;
        if (elements == null) {
            elements = CollectionsKt.emptyList();
        }
        List<UiElement> list = elements;
        ScreenSnapshot screenSnapshot = this.$window;
        if ((list instanceof Collection) && list.isEmpty()) {
            z = false;
        } else {
            for (UiElement uiElement : list) {
                if (uiElement.getEditable() && !uiElement.getSecret() && (uiElement.getSearchField() || uiElement.getFocused())) {
                    List<UiElement> elements2 = screenSnapshot.getElements();
                    if (!(elements2 instanceof Collection) || !elements2.isEmpty()) {
                        Iterator<T> it = elements2.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                UiElement uiElement2 = (UiElement) it.next();
                                if (uiElement2.getEditable() && Intrinsics.areEqual(uiElement2.getResourceId(), uiElement.getResourceId()) && Intrinsics.areEqual(uiElement2.getName(), uiElement.getName())) {
                                    break;
                                }
                            }
                        }
                    }
                }
            }
            z = false;
        }
        return Boxing.boxBoolean(z);
    }
}

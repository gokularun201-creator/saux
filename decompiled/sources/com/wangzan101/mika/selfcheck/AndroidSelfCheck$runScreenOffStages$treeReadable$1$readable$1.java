package com.wangzan101.mika.selfcheck;

import com.wangzan101.mika.R;
import com.wangzan101.mika.cap.phone.a11y.AndroidScreen;
import com.wangzan101.mika.core.screen.uistate.ScreenSnapshot;
import com.wangzan101.mika.core.screen.uistate.UiElement;
import com.wangzan101.mika.core.screen.uistate.UiWindowTree;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: AndroidSelfCheck.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.selfcheck.AndroidSelfCheck$runScreenOffStages$treeReadable$1$readable$1", f = "AndroidSelfCheck.kt", i = {}, l = {279}, m = "invokeSuspend", n = {}, s = {})
final class AndroidSelfCheck$runScreenOffStages$treeReadable$1$readable$1 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
    final /* synthetic */ String $pkg;
    final /* synthetic */ Ref.IntRef $readFailure;
    final /* synthetic */ AndroidScreen $s;
    final /* synthetic */ Function0<Boolean> $valid;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AndroidSelfCheck$runScreenOffStages$treeReadable$1$readable$1(AndroidScreen androidScreen, String str, Ref.IntRef intRef, Function0<Boolean> function0, Continuation<? super AndroidSelfCheck$runScreenOffStages$treeReadable$1$readable$1> continuation) {
        super(1, continuation);
        this.$s = androidScreen;
        this.$pkg = str;
        this.$readFailure = intRef;
        this.$valid = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new AndroidSelfCheck$runScreenOffStages$treeReadable$1$readable$1(this.$s, this.$pkg, this.$readFailure, this.$valid, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Boolean> continuation) {
        return ((AndroidSelfCheck$runScreenOffStages$treeReadable$1$readable$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x007b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x007d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0080  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws AndroidSelfCheck.ScreenOffInterrupted {
        int i;
        List<UiElement> elements;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            AndroidSelfCheck.runScreenOffStages$verifyLock(this.$valid);
            this.label = 1;
            obj = this.$s.peek(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        ScreenSnapshot screenSnapshot = (ScreenSnapshot) obj;
        ScreenSnapshot screenSnapshotSelfCheckWindowContent = AndroidSelfCheckKt.selfCheckWindowContent(screenSnapshot, this.$pkg);
        Ref.IntRef intRef = this.$readFailure;
        if (!screenSnapshot.getHasWindow()) {
            i = R.string.selfcheck_screen_off_no_app_window;
        } else if (screenSnapshotSelfCheckWindowContent == null) {
            List<UiWindowTree> windows = screenSnapshot.getWindows();
            if (!(windows instanceof Collection) || !windows.isEmpty()) {
                Iterator<T> it = windows.iterator();
                while (true) {
                    if (it.hasNext()) {
                        UiWindowTree uiWindowTree = (UiWindowTree) it.next();
                        if (Intrinsics.areEqual(uiWindowTree.getType(), "application") && uiWindowTree.getPackageName() == null) {
                            i = R.string.selfcheck_screen_off_no_root;
                        }
                    } else if (screenSnapshotSelfCheckWindowContent == null) {
                        i = R.string.selfcheck_screen_off_no_settings_window;
                    } else {
                        i = R.string.selfcheck_screen_off_no_elements;
                    }
                }
            } else if (screenSnapshotSelfCheckWindowContent == null) {
                i = R.string.selfcheck_screen_off_no_settings_window;
            } else {
                i = R.string.selfcheck_screen_off_no_elements;
            }
        } else if (screenSnapshotSelfCheckWindowContent == null) {
            i = R.string.selfcheck_screen_off_no_settings_window;
        } else {
            i = R.string.selfcheck_screen_off_no_elements;
        }
        intRef.element = i;
        return Boxing.boxBoolean((screenSnapshotSelfCheckWindowContent == null || (elements = screenSnapshotSelfCheckWindowContent.getElements()) == null || !(elements.isEmpty() ^ true)) ? false : true);
    }
}

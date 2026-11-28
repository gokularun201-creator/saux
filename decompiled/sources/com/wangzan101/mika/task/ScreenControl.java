package com.wangzan101.mika.task;

import com.wangzan101.mika.core.run.ManualControl;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: ScreenControl.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0007\b`\u0018\u00002\u00020\u0001J\u000e\u0010\n\u001a\u00020\u000bH¦@¢\u0006\u0002\u0010\fJ\u000e\u0010\r\u001a\u00020\u000eH¦@¢\u0006\u0002\u0010\fJ\u001e\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H¦@¢\u0006\u0002\u0010\u0013JN\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u000bH¦@¢\u0006\u0002\u0010\u001cJ\u001e\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H¦@¢\u0006\u0002\u0010\u0013J&\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010 R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006!"}, d2 = {"Lcom/wangzan101/mika/task/ScreenControl;", "", "key", "", "getKey", "()Ljava/lang/String;", "manualControl", "Lcom/wangzan101/mika/core/run/ManualControl;", "getManualControl", "()Lcom/wangzan101/mika/core/run/ManualControl;", "beginScreenControl", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "continueAfterScreenControl", "", "resizeScreen", "width", "", "height", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "touchScreen", "x1", "y1", "x2", "y2", "durationMs", "", "swipe", "(IIIIIIJZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "screenBack", "screenText", "text", "(IILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ScreenControl {
    Object beginScreenControl(Continuation<? super Boolean> continuation);

    Object continueAfterScreenControl(Continuation<? super Unit> continuation);

    String getKey();

    ManualControl getManualControl();

    Object resizeScreen(int i, int i2, Continuation<? super Boolean> continuation);

    Object screenBack(int i, int i2, Continuation<? super Boolean> continuation);

    Object screenText(int i, int i2, String str, Continuation<? super Boolean> continuation);

    Object touchScreen(int i, int i2, int i3, int i4, int i5, int i6, long j, boolean z, Continuation<? super Boolean> continuation);
}

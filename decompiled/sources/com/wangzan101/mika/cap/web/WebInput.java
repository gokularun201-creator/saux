package com.wangzan101.mika.cap.web;

import android.R;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.inputmethod.InputConnection;
import android.webkit.WebView;
import androidx.core.view.InputDeviceCompat;
import androidx.core.view.MotionEventCompat;
import com.wangzan101.mika.BuildConfig;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* JADX INFO: compiled from: WebInput.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 42\u00020\u0001:\u00014B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010\u000fJ8\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\r2\b\b\u0002\u0010\u0015\u001a\u00020\u0016H\u0086@¢\u0006\u0002\u0010\u0017J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0086@¢\u0006\u0002\u0010\u001cJ\u0016\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010\u001fJ\u000e\u0010 \u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010!J\u000e\u0010\"\u001a\u00020\u0019H\u0086@¢\u0006\u0002\u0010!J\u001e\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010#\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010\u000fJ0\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00162\u0006\u0010'\u001a\u00020\u00162\u0006\u0010(\u001a\u00020\r2\u0006\u0010)\u001a\u00020\r2\u0006\u0010#\u001a\u00020\rH\u0002J6\u0010*\u001a\u00020\u00192\u0006\u0010&\u001a\u00020\u00162\u0006\u0010'\u001a\u00020\u00162\u0006\u0010(\u001a\u00020\r2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020,H\u0082@¢\u0006\u0002\u0010.J\"\u0010/\u001a\u00020\u00192\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020\u001901H\u0082@¢\u0006\u0002\u00103R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u00065"}, d2 = {"Lcom/wangzan101/mika/cap/web/WebInput;", "", "tab", "Lcom/wangzan101/mika/cap/web/WebTab;", "<init>", "(Lcom/wangzan101/mika/cap/web/WebTab;)V", "view", "Landroid/webkit/WebView;", "getView", "()Landroid/webkit/WebView;", "tap", "", "xPx", "", "yPx", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "swipe", "x1", "y1", "x2", "y2", "durationMs", "", "(IIIIJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "commitText", "", "text", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "key", "keyCode", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "selectAllAndDelete", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "selectAllAndCommitEmpty", "meta", "keyEvent", "Landroid/view/KeyEvent;", "down", MainScreenWatch.KEY_AT, "action", "code", "touch", "x", "", "y", "(JJIFFLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "withConnection", "block", "Lkotlin/Function1;", "Landroid/view/inputmethod/InputConnection;", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebInput {

    @Deprecated
    public static final long MOVE_INTERVAL_MS = 16;

    @Deprecated
    public static final long TAP_HOLD_MS = 50;
    private final WebTab tab;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebInput$selectAllAndDelete$1, reason: invalid class name */
    /* JADX INFO: compiled from: WebInput.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebInput", f = "WebInput.kt", i = {}, l = {BuildConfig.VERSION_CODE, 53}, m = "selectAllAndDelete", n = {}, s = {})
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
            return WebInput.this.selectAllAndDelete(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebInput$swipe$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebInput.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebInput", f = "WebInput.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2}, l = {36, MotionEventCompat.AXIS_GENERIC_7, 40, MotionEventCompat.AXIS_GENERIC_11}, m = "swipe", n = {"x1", "y1", "x2", "y2", "durationMs", "steps", "down", "x1", "y1", "x2", "y2", "durationMs", "steps", "down", "i", "x1", "y1", "x2", "y2", "durationMs", "steps", "down", "i"}, s = {"I$0", "I$1", "I$2", "I$3", "J$0", "I$4", "J$1", "I$0", "I$1", "I$2", "I$3", "J$0", "I$4", "J$1", "I$5", "I$0", "I$1", "I$2", "I$3", "J$0", "I$4", "J$1", "I$5"})
    static final class C10861 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        int I$5;
        long J$0;
        long J$1;
        int label;
        /* synthetic */ Object result;

        C10861(Continuation<? super C10861> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebInput.this.swipe(0, 0, 0, 0, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebInput$tap$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebInput.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebInput", f = "WebInput.kt", i = {0, 0, 0, 1, 1, 1}, l = {MotionEventCompat.AXIS_RELATIVE_Y, 29, 30}, m = "tap", n = {"xPx", "yPx", "down", "xPx", "yPx", "down"}, s = {"I$0", "I$1", "J$0", "I$0", "I$1", "J$0"})
    static final class C10871 extends ContinuationImpl {
        int I$0;
        int I$1;
        long J$0;
        int label;
        /* synthetic */ Object result;

        C10871(Continuation<? super C10871> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebInput.this.tap(0, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebInput$withConnection$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebInput.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebInput", f = "WebInput.kt", i = {0, 2, 2, 2}, l = {88, 93, 103}, m = "withConnection", n = {"block", "block", "ic", "handler"}, s = {"L$0", "L$0", "L$1", "L$2"})
    static final class C10881 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C10881(Continuation<? super C10881> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebInput.this.withConnection(null, this);
        }
    }

    public WebInput(WebTab tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        this.tab = tab;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WebView getView() {
        return this.tab.getView();
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00b3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    public final Object tap(int i, int i2, Continuation<? super Unit> continuation) {
        C10871 c10871;
        long j;
        long j2;
        int i3;
        int i4 = i;
        int i5 = i2;
        if (continuation instanceof C10871) {
            c10871 = (C10871) continuation;
            if ((c10871.label & Integer.MIN_VALUE) != 0) {
                c10871.label -= Integer.MIN_VALUE;
            } else {
                c10871 = new C10871(continuation);
            }
        } else {
            c10871 = new C10871(continuation);
        }
        Object obj = c10871.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i6 = c10871.label;
        if (i6 == 0) {
            ResultKt.throwOnFailure(obj);
            long jUptimeMillis = SystemClock.uptimeMillis();
            c10871.I$0 = i4;
            c10871.I$1 = i5;
            c10871.J$0 = jUptimeMillis;
            c10871.label = 1;
            if (touch(jUptimeMillis, jUptimeMillis, 0, i4, i5, c10871) == coroutine_suspended) {
                return coroutine_suspended;
            }
            j = jUptimeMillis;
        } else {
            if (i6 == 1) {
                long j3 = c10871.J$0;
                int i7 = c10871.I$1;
                int i8 = c10871.I$0;
                ResultKt.throwOnFailure(obj);
                i5 = i7;
                i4 = i8;
                j = j3;
            } else if (i6 == 2) {
                long j4 = c10871.J$0;
                i3 = c10871.I$1;
                int i9 = c10871.I$0;
                ResultKt.throwOnFailure(obj);
                i4 = i9;
                j2 = j4;
                c10871.label = 3;
                if (touch(j2, SystemClock.uptimeMillis(), 1, i4, i3, c10871) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i6 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
        c10871.I$0 = i4;
        c10871.I$1 = i5;
        c10871.J$0 = j;
        c10871.label = 2;
        if (DelayKt.delay(50L, c10871) == coroutine_suspended) {
            return coroutine_suspended;
        }
        j2 = j;
        i3 = i5;
        c10871.label = 3;
        if (touch(j2, SystemClock.uptimeMillis(), 1, i4, i3, c10871) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00ff A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x0100  */
    /* JADX WARN: Code duplicated, block: B:33:0x0154 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x0155  */
    /* JADX WARN: Code duplicated, block: B:36:0x0163  */
    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0155 -> B:35:0x0161). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object swipe(int r28, int r29, int r30, int r31, long r32, kotlin.coroutines.Continuation<? super kotlin.Unit> r34) {
        /*
            Method dump skipped, instruction units count: 389
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.cap.web.WebInput.swipe(int, int, int, int, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean commitText$lambda$0(String str, InputConnection it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.commitText(str, 1);
    }

    public final Object commitText(final String str, Continuation<? super Boolean> continuation) {
        return withConnection(new Function1() { // from class: com.wangzan101.mika.cap.web.WebInput$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(WebInput.commitText$lambda$0(str, (InputConnection) obj));
            }
        }, continuation);
    }

    public final Object key(int i, Continuation<? super Unit> continuation) {
        Object objKey = key(i, 0, continuation);
        return objKey == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objKey : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object selectAllAndDelete(Continuation<? super Unit> continuation) {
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
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            anonymousClass1.label = 1;
            if (key(29, 12288, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
        anonymousClass1.label = 2;
        if (key(67, 0, anonymousClass1) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    public final Object selectAllAndCommitEmpty(Continuation<? super Boolean> continuation) {
        return withConnection(new Function1() { // from class: com.wangzan101.mika.cap.web.WebInput$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(WebInput.selectAllAndCommitEmpty$lambda$1((InputConnection) obj));
            }
        }, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean selectAllAndCommitEmpty$lambda$1(InputConnection it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.performContextMenuAction(R.id.selectAll);
        return it.commitText("", 1);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebInput$key$3, reason: invalid class name */
    /* JADX INFO: compiled from: WebInput.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebInput$key$3", f = "WebInput.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ long $down;
        final /* synthetic */ int $keyCode;
        final /* synthetic */ int $meta;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(long j, int i, int i2, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$down = j;
            this.$keyCode = i;
            this.$meta = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WebInput.this.new AnonymousClass3(this.$down, this.$keyCode, this.$meta, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                WebView view = WebInput.this.getView();
                WebInput webInput = WebInput.this;
                long j = this.$down;
                view.dispatchKeyEvent(webInput.keyEvent(j, j, 0, this.$keyCode, this.$meta));
                return Boxing.boxBoolean(WebInput.this.getView().dispatchKeyEvent(WebInput.this.keyEvent(this.$down, SystemClock.uptimeMillis(), 1, this.$keyCode, this.$meta)));
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final Object key(int i, int i2, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass3(SystemClock.uptimeMillis(), i, i2, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final KeyEvent keyEvent(long down, long at, int action, int code, int meta) {
        return new KeyEvent(down, at, action, code, 0, meta, -1, 0, 0, 257);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebInput$touch$2, reason: invalid class name */
    /* JADX INFO: compiled from: WebInput.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebInput$touch$2", f = "WebInput.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ int $action;
        final /* synthetic */ long $at;
        final /* synthetic */ long $down;
        final /* synthetic */ float $x;
        final /* synthetic */ float $y;
        int label;
        final /* synthetic */ WebInput this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(long j, long j2, int i, WebInput webInput, float f, float f2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$down = j;
            this.$at = j2;
            this.$action = i;
            this.this$0 = webInput;
            this.$x = f;
            this.$y = f2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$down, this.$at, this.$action, this.this$0, this.$x, this.$y, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MotionEvent.PointerProperties pointerProperties = new MotionEvent.PointerProperties();
            pointerProperties.id = 0;
            pointerProperties.toolType = 1;
            MotionEvent.PointerCoords pointerCoords = new MotionEvent.PointerCoords();
            float f = this.$x;
            float f2 = this.$y;
            pointerCoords.x = f;
            pointerCoords.y = f2;
            pointerCoords.pressure = 1.0f;
            pointerCoords.size = 1.0f;
            MotionEvent motionEventObtain = MotionEvent.obtain(this.$down, this.$at, this.$action, 1, new MotionEvent.PointerProperties[]{pointerProperties}, new MotionEvent.PointerCoords[]{pointerCoords}, 0, 0, 1.0f, 1.0f, 0, 0, InputDeviceCompat.SOURCE_TOUCHSCREEN, 0);
            try {
                return Boxing.boxBoolean(this.this$0.getView().dispatchTouchEvent(motionEventObtain));
            } finally {
                motionEventObtain.recycle();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object touch(long j, long j2, int i, float f, float f2, Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass2(j, j2, i, this, f, f2, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object withConnection(final Function1<? super InputConnection, Boolean> function1, Continuation<? super Boolean> continuation) {
        C10881 c10881;
        if (continuation instanceof C10881) {
            c10881 = (C10881) continuation;
            if ((c10881.label & Integer.MIN_VALUE) != 0) {
                c10881.label -= Integer.MIN_VALUE;
            } else {
                c10881 = new C10881(continuation);
            }
        } else {
            c10881 = new C10881(continuation);
        }
        Object objWithContext = c10881.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10881.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objWithContext);
            MainCoroutineDispatcher main = Dispatchers.getMain();
            WebInput$withConnection$ic$1 webInput$withConnection$ic$1 = new WebInput$withConnection$ic$1(this, null);
            c10881.L$0 = function1;
            c10881.label = 1;
            objWithContext = BuildersKt.withContext(main, webInput$withConnection$ic$1, c10881);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(objWithContext);
                }
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objWithContext);
            }
            function1 = (Function1) c10881.L$0;
            ResultKt.throwOnFailure(objWithContext);
        }
        final InputConnection inputConnection = (InputConnection) objWithContext;
        if (inputConnection == null) {
            return Boxing.boxBoolean(false);
        }
        Handler handler = inputConnection.getHandler();
        if (handler == null || Intrinsics.areEqual(handler.getLooper(), Looper.getMainLooper())) {
            MainCoroutineDispatcher main2 = Dispatchers.getMain();
            C10892 c10892 = new C10892(function1, inputConnection, null);
            c10881.L$0 = null;
            c10881.label = 2;
            objWithContext = BuildersKt.withContext(main2, c10892, c10881);
            return objWithContext == coroutine_suspended ? coroutine_suspended : objWithContext;
        }
        c10881.L$0 = function1;
        c10881.L$1 = inputConnection;
        c10881.L$2 = handler;
        c10881.label = 3;
        C10881 c10882 = c10881;
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(c10882), 1);
        cancellableContinuationImpl.initCancellability();
        final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
        handler.post(new Runnable() { // from class: com.wangzan101.mika.cap.web.WebInput$withConnection$3$1
            @Override // java.lang.Runnable
            public final void run() {
                Object objM9749constructorimpl;
                CancellableContinuation<Boolean> cancellableContinuation = cancellableContinuationImpl2;
                Function1<InputConnection, Boolean> function2 = function1;
                InputConnection inputConnection2 = inputConnection;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(Boolean.valueOf(function2.invoke(inputConnection2).booleanValue()));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                    objM9749constructorimpl = false;
                }
                Result.Companion companion3 = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m9749constructorimpl(objM9749constructorimpl));
            }
        });
        objWithContext = cancellableContinuationImpl.getResult();
        if (objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(c10882);
        }
        return objWithContext == coroutine_suspended ? coroutine_suspended : objWithContext;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebInput$withConnection$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebInput.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebInput$withConnection$2", f = "WebInput.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C10892 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ Function1<InputConnection, Boolean> $block;
        final /* synthetic */ InputConnection $ic;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C10892(Function1<? super InputConnection, Boolean> function1, InputConnection inputConnection, Continuation<? super C10892> continuation) {
            super(2, continuation);
            this.$block = function1;
            this.$ic = inputConnection;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C10892(this.$block, this.$ic, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((C10892) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return this.$block.invoke(this.$ic);
        }
    }

    /* JADX INFO: compiled from: WebInput.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/cap/web/WebInput$Companion;", "", "<init>", "()V", "TAP_HOLD_MS", "", "MOVE_INTERVAL_MS", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

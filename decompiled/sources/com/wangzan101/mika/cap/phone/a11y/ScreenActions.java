package com.wangzan101.mika.cap.phone.a11y;

import android.graphics.Rect;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityWindowInfo;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.screen.uistate.ActionResult;
import com.wangzan101.mika.core.screen.uistate.BackAffordance;
import com.wangzan101.mika.core.screen.uistate.ScreenSnapshot;
import com.wangzan101.mika.core.screen.uistate.SystemCommandResult;
import com.wangzan101.mika.core.screen.uistate.UiElement;
import com.wangzan101.mika.settings.SkinSpec;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: ScreenActions.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\nJ\u001e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\u000fJ\u001e\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010\u0014J\u001e\u0010\u0015\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\u000fJ\u001e\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010\u0014J$\u0010\u0017\u001a\u00020\u00182\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u001aH\u0080@¢\u0006\u0004\b\u001b\u0010\u001cJ8\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u00122\u0006\u0010!\u001a\u00020\u00122\b\b\u0002\u0010\"\u001a\u00020#H\u0086@¢\u0006\u0002\u0010$J6\u0010%\u001a\u00020\f2\u001e\u0010&\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u001a0'0'2\u0006\u0010\"\u001a\u00020#H\u0086@¢\u0006\u0002\u0010(J*\u0010)\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\t2\u0006\u0010*\u001a\u00020\u0018H\u0086@¢\u0006\u0002\u0010+J\u0016\u0010,\u001a\u00020\u00182\u0006\u0010-\u001a\u00020.H\u0086@¢\u0006\u0002\u0010/J\u000e\u00100\u001a\u00020\fH\u0086@¢\u0006\u0002\u00101J\u0018\u00102\u001a\u00020\u00182\u0006\u00103\u001a\u000204H\u0080@¢\u0006\u0004\b5\u00106J\u0016\u00107\u001a\u00020\f2\u0006\u00108\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u00109R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lcom/wangzan101/mika/cap/phone/a11y/ScreenActions;", "", "screen", "Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen;", "<init>", "(Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen;)V", "systemCommand", "Lcom/wangzan101/mika/core/screen/uistate/SystemCommandResult;", "command", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tapRef", "Lcom/wangzan101/mika/core/screen/uistate/ActionResult;", "ref", "snapshotId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tapXY", "x", "", "y", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "doubleTapRef", "doubleTapXY", "doubleTapAt", "", MainScreenWatch.KEY_AT, "Lkotlin/Pair;", "doubleTapAt$app_release", "(Lkotlin/Pair;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "swipe", "x1", "y1", "x2", "y2", "durationMs", "", "(IIIIJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "gesture", "paths", "", "(Ljava/util/List;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "scroll", "down", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "idleScroll", "fraction", "", "(DLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "back", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tapBackControl", "clock", "Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen$EventClock;", "tapBackControl$app_release", "(Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen$EventClock;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pressKey", "keyCode", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScreenActions {
    public static final int $stable = 8;
    private final AndroidScreen screen;

    public ScreenActions(AndroidScreen screen) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        this.screen = screen;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.ScreenActions$systemCommand$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScreenActions.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/screen/uistate/SystemCommandResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenActions$systemCommand$2", f = "ScreenActions.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C09532 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SystemCommandResult>, Object> {
        final /* synthetic */ String $command;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09532(String str, Continuation<? super C09532> continuation) {
            super(2, continuation);
            this.$command = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ScreenActions.this.new C09532(this.$command, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SystemCommandResult> continuation) {
            return ((C09532) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws RemoteException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (!ScreenActions.this.screen.getHasDisplay$app_release()) {
                    return null;
                }
                Bundle bundleRunSystemCommand = ScreenActions.this.screen.getShell().runSystemCommand(ScreenActions.this.screen.getDisplayId$app_release(), this.$command);
                int i = bundleRunSystemCommand.getInt("exitCode", -1);
                String string = bundleRunSystemCommand.getString("output");
                if (string == null) {
                    string = "";
                }
                return new SystemCommandResult(i, string);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final Object systemCommand(String str, Continuation<? super SystemCommandResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C09532(str, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.ScreenActions$tapRef$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScreenActions.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/screen/uistate/ActionResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenActions$tapRef$2", f = "ScreenActions.kt", i = {}, l = {39, 44}, m = "invokeSuspend", n = {}, s = {})
    static final class C09542 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ActionResult>, Object> {
        final /* synthetic */ String $ref;
        final /* synthetic */ String $snapshotId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09542(String str, String str2, Continuation<? super C09542> continuation) {
            super(2, continuation);
            this.$ref = str;
            this.$snapshotId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ScreenActions.this.new C09542(this.$ref, this.$snapshotId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ActionResult> continuation) {
            return ((C09542) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            if (!ScreenActions.this.screen.getHasDisplay$app_release()) {
                return AndroidScreen.INSTANCE.getNO_APP_OPEN();
            }
            Pair<AccessibilityNodeInfo, String> pairResolve$app_release = ScreenActions.this.screen.resolve$app_release(this.$ref, this.$snapshotId);
            if (pairResolve$app_release == null) {
                return new ActionResult.Failed("ref_expired", null, 2, null);
            }
            AccessibilityNodeInfo accessibilityNodeInfoComponent1 = pairResolve$app_release.component1();
            String strComponent2 = pairResolve$app_release.component2();
            AndroidScreen unused = ScreenActions.this.screen;
            ScreenActions screenActions = ScreenActions.this;
            AccessibilityNodeInfo parent = accessibilityNodeInfoComponent1;
            int i2 = 0;
            while (true) {
                if (parent == null || i2 > 8) {
                    parent = null;
                    break;
                }
                if (screenActions.screen.isClickableTarget$app_release(parent)) {
                    break;
                }
                parent = parent.getParent();
                i2++;
            }
            Rect rect = new Rect();
            accessibilityNodeInfoComponent1.getBoundsInScreen(rect);
            ScreenActions$tapRef$2$touchFallback$1 screenActions$tapRef$2$touchFallback$1 = new ScreenActions$tapRef$2$touchFallback$1(ScreenActions.this, rect, null);
            if (parent == null) {
                this.label = 1;
                Object objVerified$app_release$default = AndroidScreen.verified$app_release$default(ScreenActions.this.screen, strComponent2, null, false, new AnonymousClass1(ScreenActions.this, rect, null), this, 6, null);
                return objVerified$app_release$default == coroutine_suspended ? coroutine_suspended : objVerified$app_release$default;
            }
            boolean z = ClickFallback.mayBeOutward$default(ClickFallback.INSTANCE, ScreenReader.labelOf$default(ScreenReader.INSTANCE, accessibilityNodeInfoComponent1, null, 2, null), accessibilityNodeInfoComponent1.getViewIdResourceName(), false, 4, null) || ClickFallback.mayBeOutward$default(ClickFallback.INSTANCE, ScreenReader.labelOf$default(ScreenReader.INSTANCE, parent, null, 2, null), parent.getViewIdResourceName(), false, 4, null);
            this.label = 2;
            Object objVerified$app_release = ScreenActions.this.screen.verified$app_release(strComponent2, screenActions$tapRef$2$touchFallback$1, true ^ z, new C01552(parent, null), this);
            return objVerified$app_release == coroutine_suspended ? coroutine_suspended : objVerified$app_release;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.ScreenActions$tapRef$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: ScreenActions.kt */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenActions$tapRef$2$1", f = "ScreenActions.kt", i = {}, l = {40}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
            final /* synthetic */ Rect $rect;
            int label;
            final /* synthetic */ ScreenActions this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(ScreenActions screenActions, Rect rect, Continuation<? super AnonymousClass1> continuation) {
                super(1, continuation);
                this.this$0 = screenActions;
                this.$rect = rect;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$rect, continuation);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super Boolean> continuation) {
                return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    obj = this.this$0.screen.touch$app_release(this.this$0.screen.getPacing().within(this.$rect.left, this.$rect.top, this.$rect.right, this.$rect.bottom), this);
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

        /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.ScreenActions$tapRef$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: ScreenActions.kt */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenActions$tapRef$2$2", f = "ScreenActions.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C01552 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
            final /* synthetic */ AccessibilityNodeInfo $target;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C01552(AccessibilityNodeInfo accessibilityNodeInfo, Continuation<? super C01552> continuation) {
                super(1, continuation);
                this.$target = accessibilityNodeInfo;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new C01552(this.$target, continuation);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super Boolean> continuation) {
                return ((C01552) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(this.$target.performAction(16));
            }
        }
    }

    public final Object tapRef(String str, String str2, Continuation<? super ActionResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C09542(str, str2, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.ScreenActions$tapXY$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScreenActions.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/screen/uistate/ActionResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenActions$tapXY$2", f = "ScreenActions.kt", i = {}, l = {51}, m = "invokeSuspend", n = {}, s = {})
    static final class C09552 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ActionResult>, Object> {
        final /* synthetic */ int $x;
        final /* synthetic */ int $y;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09552(int i, int i2, Continuation<? super C09552> continuation) {
            super(2, continuation);
            this.$x = i;
            this.$y = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ScreenActions.this.new C09552(this.$x, this.$y, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ActionResult> continuation) {
            return ((C09552) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (!ScreenActions.this.screen.getHasDisplay$app_release()) {
                    return AndroidScreen.INSTANCE.getNO_APP_OPEN();
                }
                this.label = 1;
                obj = AndroidScreen.verified$app_release$default(ScreenActions.this.screen, null, new AnonymousClass1(ScreenActions.this, this.$x, this.$y, null), false, new C01562(ScreenActions.this, this.$x, this.$y, null), this, 5, null);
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

        /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.ScreenActions$tapXY$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: ScreenActions.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "clock", "Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen$EventClock;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenActions$tapXY$2$1", f = "ScreenActions.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<AndroidScreen.EventClock, Continuation<? super Boolean>, Object> {
            final /* synthetic */ int $x;
            final /* synthetic */ int $y;
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ ScreenActions this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(ScreenActions screenActions, int i, int i2, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = screenActions;
                this.$x = i;
                this.$y = i2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$x, this.$y, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(AndroidScreen.EventClock eventClock, Continuation<? super Boolean> continuation) {
                return ((AnonymousClass1) create(eventClock, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(this.this$0.screen.clickNodeAt$app_release(this.$x, this.$y, (AndroidScreen.EventClock) this.L$0));
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.ScreenActions$tapXY$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: ScreenActions.kt */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenActions$tapXY$2$2", f = "ScreenActions.kt", i = {}, l = {51}, m = "invokeSuspend", n = {}, s = {})
        static final class C01562 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
            final /* synthetic */ int $x;
            final /* synthetic */ int $y;
            int label;
            final /* synthetic */ ScreenActions this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C01562(ScreenActions screenActions, int i, int i2, Continuation<? super C01562> continuation) {
                super(1, continuation);
                this.this$0 = screenActions;
                this.$x = i;
                this.$y = i2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new C01562(this.this$0, this.$x, this.$y, continuation);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super Boolean> continuation) {
                return ((C01562) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    obj = this.this$0.screen.tapAt$app_release(this.$x, this.$y, this);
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

    public final Object tapXY(int i, int i2, Continuation<? super ActionResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C09552(i, i2, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.ScreenActions$doubleTapRef$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScreenActions.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/screen/uistate/ActionResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenActions$doubleTapRef$2", f = "ScreenActions.kt", i = {}, l = {58}, m = "invokeSuspend", n = {}, s = {})
    static final class C09462 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ActionResult>, Object> {
        final /* synthetic */ String $ref;
        final /* synthetic */ String $snapshotId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09462(String str, String str2, Continuation<? super C09462> continuation) {
            super(2, continuation);
            this.$ref = str;
            this.$snapshotId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ScreenActions.this.new C09462(this.$ref, this.$snapshotId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ActionResult> continuation) {
            return ((C09462) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (!ScreenActions.this.screen.getHasDisplay$app_release()) {
                    return AndroidScreen.INSTANCE.getNO_APP_OPEN();
                }
                Pair<AccessibilityNodeInfo, String> pairResolve$app_release = ScreenActions.this.screen.resolve$app_release(this.$ref, this.$snapshotId);
                if (pairResolve$app_release == null) {
                    return new ActionResult.Failed("ref_expired", null, 2, null);
                }
                Rect rect = new Rect();
                pairResolve$app_release.getFirst().getBoundsInScreen(rect);
                this.label = 1;
                obj = AndroidScreen.verified$app_release$default(ScreenActions.this.screen, pairResolve$app_release.getSecond(), null, false, new AnonymousClass1(ScreenActions.this, rect, null), this, 6, null);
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

        /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.ScreenActions$doubleTapRef$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: ScreenActions.kt */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenActions$doubleTapRef$2$1", f = "ScreenActions.kt", i = {}, l = {58}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
            final /* synthetic */ Rect $rect;
            int label;
            final /* synthetic */ ScreenActions this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(ScreenActions screenActions, Rect rect, Continuation<? super AnonymousClass1> continuation) {
                super(1, continuation);
                this.this$0 = screenActions;
                this.$rect = rect;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$rect, continuation);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super Boolean> continuation) {
                return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ScreenActions screenActions = this.this$0;
                    this.label = 1;
                    obj = screenActions.doubleTapAt$app_release(screenActions.screen.getPacing().within(this.$rect.left, this.$rect.top, this.$rect.right, this.$rect.bottom), this);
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

    public final Object doubleTapRef(String str, String str2, Continuation<? super ActionResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C09462(str, str2, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.ScreenActions$doubleTapXY$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScreenActions.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/screen/uistate/ActionResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenActions$doubleTapXY$2", f = "ScreenActions.kt", i = {}, l = {63}, m = "invokeSuspend", n = {}, s = {})
    static final class C09472 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ActionResult>, Object> {
        final /* synthetic */ int $x;
        final /* synthetic */ int $y;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09472(int i, int i2, Continuation<? super C09472> continuation) {
            super(2, continuation);
            this.$x = i;
            this.$y = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ScreenActions.this.new C09472(this.$x, this.$y, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ActionResult> continuation) {
            return ((C09472) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (!ScreenActions.this.screen.getHasDisplay$app_release()) {
                    return AndroidScreen.INSTANCE.getNO_APP_OPEN();
                }
                this.label = 1;
                obj = AndroidScreen.verified$app_release$default(ScreenActions.this.screen, null, null, false, new AnonymousClass1(ScreenActions.this, this.$x, this.$y, null), this, 7, null);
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

        /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.ScreenActions$doubleTapXY$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: ScreenActions.kt */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenActions$doubleTapXY$2$1", f = "ScreenActions.kt", i = {}, l = {63}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
            final /* synthetic */ int $x;
            final /* synthetic */ int $y;
            int label;
            final /* synthetic */ ScreenActions this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(ScreenActions screenActions, int i, int i2, Continuation<? super AnonymousClass1> continuation) {
                super(1, continuation);
                this.this$0 = screenActions;
                this.$x = i;
                this.$y = i2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$x, this.$y, continuation);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super Boolean> continuation) {
                return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ScreenActions screenActions = this.this$0;
                    this.label = 1;
                    obj = screenActions.doubleTapAt$app_release(screenActions.screen.getPacing().near(this.$x, this.$y), this);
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

    public final Object doubleTapXY(int i, int i2, Continuation<? super ActionResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C09472(i, i2, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object doubleTapAt$app_release(Pair<Integer, Integer> pair, Continuation<? super Boolean> continuation) {
        ScreenActions$doubleTapAt$1 screenActions$doubleTapAt$1;
        if (continuation instanceof ScreenActions$doubleTapAt$1) {
            screenActions$doubleTapAt$1 = (ScreenActions$doubleTapAt$1) continuation;
            if ((screenActions$doubleTapAt$1.label & Integer.MIN_VALUE) != 0) {
                screenActions$doubleTapAt$1.label -= Integer.MIN_VALUE;
            } else {
                screenActions$doubleTapAt$1 = new ScreenActions$doubleTapAt$1(this, continuation);
            }
        } else {
            screenActions$doubleTapAt$1 = new ScreenActions$doubleTapAt$1(this, continuation);
        }
        ScreenActions$doubleTapAt$1 screenActions$doubleTapAt$2 = screenActions$doubleTapAt$1;
        Object objTaps = screenActions$doubleTapAt$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = screenActions$doubleTapAt$2.label;
        if (i != 0) {
            if (i == 1) {
                pair = (Pair) screenActions$doubleTapAt$2.L$0;
                ResultKt.throwOnFailure(objTaps);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objTaps);
            }
        }
        ResultKt.throwOnFailure(objTaps);
        long jApproach = this.screen.getPacing().approach();
        screenActions$doubleTapAt$2.L$0 = pair;
        screenActions$doubleTapAt$2.label = 1;
        if (DelayKt.delay(jApproach, screenActions$doubleTapAt$2) == coroutine_suspended) {
            return coroutine_suspended;
        }
        ScreenAccessibility a11y = this.screen.getA11y();
        int displayId$app_release = this.screen.getDisplayId$app_release();
        float fIntValue = pair.getFirst().intValue();
        float fIntValue2 = pair.getSecond().intValue();
        long jDoublePress = this.screen.getPacing().doublePress();
        long jDoubleGap = this.screen.getPacing().doubleGap();
        screenActions$doubleTapAt$2.L$0 = null;
        screenActions$doubleTapAt$2.label = 2;
        objTaps = a11y.taps(displayId$app_release, fIntValue, fIntValue2, 2, jDoublePress, jDoubleGap, screenActions$doubleTapAt$2);
        return objTaps == coroutine_suspended ? coroutine_suspended : objTaps;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.ScreenActions$swipe$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScreenActions.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/screen/uistate/ActionResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenActions$swipe$2", f = "ScreenActions.kt", i = {}, l = {74}, m = "invokeSuspend", n = {}, s = {})
    static final class C09522 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ActionResult>, Object> {
        final /* synthetic */ long $durationMs;
        final /* synthetic */ int $x1;
        final /* synthetic */ int $x2;
        final /* synthetic */ int $y1;
        final /* synthetic */ int $y2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09522(int i, int i2, int i3, int i4, long j, Continuation<? super C09522> continuation) {
            super(2, continuation);
            this.$x1 = i;
            this.$y1 = i2;
            this.$x2 = i3;
            this.$y2 = i4;
            this.$durationMs = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ScreenActions.this.new C09522(this.$x1, this.$y1, this.$x2, this.$y2, this.$durationMs, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ActionResult> continuation) {
            return ((C09522) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (!ScreenActions.this.screen.getHasDisplay$app_release()) {
                    return AndroidScreen.INSTANCE.getNO_APP_OPEN();
                }
                this.label = 1;
                obj = AndroidScreen.verified$app_release$default(ScreenActions.this.screen, null, null, false, new AnonymousClass1(ScreenActions.this, this.$x1, this.$y1, this.$x2, this.$y2, this.$durationMs, null), this, 7, null);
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

        /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.ScreenActions$swipe$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: ScreenActions.kt */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenActions$swipe$2$1", f = "ScreenActions.kt", i = {}, l = {74}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
            final /* synthetic */ long $durationMs;
            final /* synthetic */ int $x1;
            final /* synthetic */ int $x2;
            final /* synthetic */ int $y1;
            final /* synthetic */ int $y2;
            int label;
            final /* synthetic */ ScreenActions this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(ScreenActions screenActions, int i, int i2, int i3, int i4, long j, Continuation<? super AnonymousClass1> continuation) {
                super(1, continuation);
                this.this$0 = screenActions;
                this.$x1 = i;
                this.$y1 = i2;
                this.$x2 = i3;
                this.$y2 = i4;
                this.$durationMs = j;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$x1, this.$y1, this.$x2, this.$y2, this.$durationMs, continuation);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super Boolean> continuation) {
                return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    AndroidScreen androidScreen = this.this$0.screen;
                    Pair[] pairArr = {TuplesKt.to(Boxing.boxInt(this.$x1), Boxing.boxInt(this.$y1)), TuplesKt.to(Boxing.boxInt(this.$x2), Boxing.boxInt(this.$y2))};
                    this.label = 1;
                    obj = androidScreen.drag$app_release(CollectionsKt.listOf((Object[]) pairArr), this.$durationMs, true, this);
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

    public static /* synthetic */ Object swipe$default(ScreenActions screenActions, int i, int i2, int i3, int i4, long j, Continuation continuation, int i5, Object obj) {
        return screenActions.swipe(i, i2, i3, i4, (i5 & 16) != 0 ? 400L : j, continuation);
    }

    public final Object swipe(int i, int i2, int i3, int i4, long j, Continuation<? super ActionResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C09522(i, i2, i3, i4, j, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.ScreenActions$gesture$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScreenActions.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/screen/uistate/ActionResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenActions$gesture$2", f = "ScreenActions.kt", i = {}, l = {80}, m = "invokeSuspend", n = {}, s = {})
    static final class C09482 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ActionResult>, Object> {
        final /* synthetic */ long $durationMs;
        final /* synthetic */ List<List<Pair<Integer, Integer>>> $paths;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C09482(List<? extends List<Pair<Integer, Integer>>> list, long j, Continuation<? super C09482> continuation) {
            super(2, continuation);
            this.$paths = list;
            this.$durationMs = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ScreenActions.this.new C09482(this.$paths, this.$durationMs, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ActionResult> continuation) {
            return ((C09482) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (!ScreenActions.this.screen.getHasDisplay$app_release()) {
                    return AndroidScreen.INSTANCE.getNO_APP_OPEN();
                }
                if (!this.$paths.isEmpty() && this.$paths.size() <= 2) {
                    List<List<Pair<Integer, Integer>>> list = this.$paths;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            List list2 = (List) it.next();
                            if (list2.size() < 2 || list2.size() > 32) {
                            }
                        }
                    }
                    this.label = 1;
                    obj = AndroidScreen.verified$app_release$default(ScreenActions.this.screen, null, null, false, new C01542(this.$paths, ScreenActions.this, this.$durationMs, null), this, 7, null);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return new ActionResult.Failed("invalid_gesture", null, 2, null);
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.ScreenActions$gesture$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: ScreenActions.kt */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenActions$gesture$2$2", f = "ScreenActions.kt", i = {}, l = {SkinSpec.DEFAULT_SCRIM, 83, 84}, m = "invokeSuspend", n = {}, s = {})
        static final class C01542 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
            final /* synthetic */ long $durationMs;
            final /* synthetic */ List<List<Pair<Integer, Integer>>> $paths;
            int label;
            final /* synthetic */ ScreenActions this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C01542(List<? extends List<Pair<Integer, Integer>>> list, ScreenActions screenActions, long j, Continuation<? super C01542> continuation) {
                super(1, continuation);
                this.$paths = list;
                this.this$0 = screenActions;
                this.$durationMs = j;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new C01542(this.$paths, this.this$0, this.$durationMs, continuation);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super Boolean> continuation) {
                return ((C01542) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:24:0x009f A[LOOP:0: B:22:0x0099->B:24:0x009f, LOOP_END] */
            /* JADX WARN: Code duplicated, block: B:27:0x00ca A[RETURN] */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                AndroidScreen androidScreen;
                ArrayList arrayList;
                Iterator<T> it;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (this.$paths.size() == 1) {
                        this.label = 1;
                        obj = this.this$0.screen.drag$app_release((List) CollectionsKt.single((List) this.$paths), this.$durationMs, false, this);
                        return obj == coroutine_suspended ? coroutine_suspended : obj;
                    }
                    this.label = 2;
                    if (DelayKt.delay(this.this$0.screen.getPacing().approach(), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    ScreenAccessibility a11y = this.this$0.screen.getA11y();
                    int displayId$app_release = this.this$0.screen.getDisplayId$app_release();
                    List<List<Pair<Integer, Integer>>> list = this.$paths;
                    androidScreen = this.this$0.screen;
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                    it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(androidScreen.pathOf$app_release((List) it.next()));
                    }
                    this.label = 3;
                    obj = a11y.gesture(displayId$app_release, arrayList, this.this$0.screen.getPacing().duration(this.$durationMs), this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                    }
                    if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                        ScreenAccessibility a11y2 = this.this$0.screen.getA11y();
                        int displayId$app_release2 = this.this$0.screen.getDisplayId$app_release();
                        List<List<Pair<Integer, Integer>>> list2 = this.$paths;
                        androidScreen = this.this$0.screen;
                        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                        it = list2.iterator();
                        while (it.hasNext()) {
                            arrayList.add(androidScreen.pathOf$app_release((List) it.next()));
                        }
                        this.label = 3;
                        obj = a11y2.gesture(displayId$app_release2, arrayList, this.this$0.screen.getPacing().duration(this.$durationMs), this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                }
                return obj;
            }
        }
    }

    public final Object gesture(List<? extends List<Pair<Integer, Integer>>> list, long j, Continuation<? super ActionResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C09482(list, j, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.ScreenActions$scroll$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScreenActions.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/screen/uistate/ActionResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenActions$scroll$2", f = "ScreenActions.kt", i = {0}, l = {103, 107}, m = "invokeSuspend", n = {"relocatedTo"}, s = {"L$0"})
    static final class C09512 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ActionResult>, Object> {
        final /* synthetic */ boolean $down;
        final /* synthetic */ String $ref;
        final /* synthetic */ String $snapshotId;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09512(String str, String str2, boolean z, Continuation<? super C09512> continuation) {
            super(2, continuation);
            this.$ref = str;
            this.$snapshotId = str2;
            this.$down = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ScreenActions.this.new C09512(this.$ref, this.$snapshotId, this.$down, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ActionResult> continuation) {
            return ((C09512) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object next;
            AccessibilityNodeInfo node;
            String str;
            Integer numBoxInt;
            int screenHeight$app_release;
            Object objSwipe$default;
            String str2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (!ScreenActions.this.screen.getHasDisplay$app_release()) {
                    return AndroidScreen.INSTANCE.getNO_APP_OPEN();
                }
                if (this.$ref != null && this.$snapshotId != null) {
                    Pair<AccessibilityNodeInfo, String> pairResolve$app_release = ScreenActions.this.screen.resolve$app_release(this.$ref, this.$snapshotId);
                    if (pairResolve$app_release == null) {
                        return new ActionResult.Failed("ref_expired", null, 2, null);
                    }
                    String second = pairResolve$app_release.getSecond();
                    node = pairResolve$app_release.getFirst();
                    str = second;
                } else {
                    Iterator<T> it = ScreenActions.this.screen.read$app_release().getEntries().iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!((NodeEntry) next).getElement().getScrollable());
                    NodeEntry nodeEntry = (NodeEntry) next;
                    if (nodeEntry != null) {
                        node = nodeEntry.getNode();
                        str = null;
                    } else {
                        node = null;
                        str = null;
                    }
                }
                if (node == null) {
                    node = null;
                    break;
                }
                AndroidScreen unused = ScreenActions.this.screen;
                int i2 = 0;
                while (true) {
                    if (node == null || i2 > 8) {
                        node = null;
                        break;
                    }
                    if (node.isScrollable()) {
                        break;
                    }
                    node = node.getParent();
                    i2++;
                }
                if (node == null) {
                    int screenWidth$app_release = ScreenActions.this.screen.getScreenWidth$app_release() / 2;
                    if (this.$down) {
                        numBoxInt = Boxing.boxInt((ScreenActions.this.screen.getScreenHeight$app_release() * 3) / 4);
                        screenHeight$app_release = ScreenActions.this.screen.getScreenHeight$app_release();
                    } else {
                        numBoxInt = Boxing.boxInt(ScreenActions.this.screen.getScreenHeight$app_release() / 4);
                        screenHeight$app_release = ScreenActions.this.screen.getScreenHeight$app_release() * 3;
                    }
                    Pair pair = TuplesKt.to(numBoxInt, Boxing.boxInt(screenHeight$app_release / 4));
                    int iIntValue = ((Number) pair.component1()).intValue();
                    int iIntValue2 = ((Number) pair.component2()).intValue();
                    this.L$0 = str;
                    this.label = 1;
                    objSwipe$default = ScreenActions.swipe$default(ScreenActions.this, screenWidth$app_release, iIntValue, screenWidth$app_release, iIntValue2, 0L, this, 16, null);
                    if (objSwipe$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str2 = str;
                } else {
                    int i3 = this.$down ? 4096 : 8192;
                    this.label = 2;
                    Object objVerified$app_release$default = AndroidScreen.verified$app_release$default(ScreenActions.this.screen, str, null, false, new AnonymousClass1(node, i3, null), this, 6, null);
                    return objVerified$app_release$default == coroutine_suspended ? coroutine_suspended : objVerified$app_release$default;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                String str3 = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
                str2 = str3;
                objSwipe$default = obj;
            }
            ActionResult actionResult = (ActionResult) objSwipe$default;
            if (!(actionResult instanceof ActionResult.Ok) || str2 == null) {
                return actionResult;
            }
            ActionResult.Ok ok = (ActionResult.Ok) actionResult;
            return ok.copy((32237 & 1) != 0 ? ok.changed : null, (32237 & 2) != 0 ? ok.appSwitched : null, (32237 & 4) != 0 ? ok.relocated : true, (32237 & 8) != 0 ? ok.relocatedTo : str2, (32237 & 16) != 0 ? ok.switchedByTarget : false, (32237 & 32) != 0 ? ok.verification : null, (32237 & 64) != 0 ? ok.hint : null, (32237 & 128) != 0 ? ok.secret : false, (32237 & 256) != 0 ? ok.settled : null, (32237 & 512) != 0 ? ok.coveredBy : null, (32237 & 1024) != 0 ? ok.chooser : null, (32237 & 2048) != 0 ? ok.opened : null, (32237 & 4096) != 0 ? ok.inProfile : null, (32237 & 8192) != 0 ? ok.profileUser : null, (32237 & 16384) != 0 ? ok.requestedUser : null);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.ScreenActions$scroll$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: ScreenActions.kt */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenActions$scroll$2$1", f = "ScreenActions.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
            final /* synthetic */ int $action;
            final /* synthetic */ AccessibilityNodeInfo $node;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(AccessibilityNodeInfo accessibilityNodeInfo, int i, Continuation<? super AnonymousClass1> continuation) {
                super(1, continuation);
                this.$node = accessibilityNodeInfo;
                this.$action = i;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new AnonymousClass1(this.$node, this.$action, continuation);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super Boolean> continuation) {
                return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(this.$node.performAction(this.$action));
            }
        }
    }

    public final Object scroll(String str, String str2, boolean z, Continuation<? super ActionResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C09512(str, str2, z, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.ScreenActions$idleScroll$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScreenActions.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenActions$idleScroll$2", f = "ScreenActions.kt", i = {}, l = {127}, m = "invokeSuspend", n = {}, s = {})
    static final class C09492 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ double $fraction;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09492(double d, Continuation<? super C09492> continuation) {
            super(2, continuation);
            this.$fraction = d;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ScreenActions.this.new C09492(this.$fraction, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((C09492) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i;
            Object obj2;
            Integer numBoxInt;
            int i2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i3 = this.label;
            if (i3 == 0) {
                ResultKt.throwOnFailure(obj);
                if (ScreenActions.this.screen.getHasDisplay$app_release() && ScreenActions.this.screen.getTextInput().imeBox$app_release() == null && ScreenActions.this.screen.focusedEditable$app_release() == null) {
                    List<AccessibilityWindowInfo> listContentWindows = ScreenReader.INSTANCE.contentWindows(ScreenActions.this.screen.windows$app_release());
                    if ((listContentWindows instanceof Collection) && listContentWindows.isEmpty()) {
                        i = 0;
                    } else {
                        Iterator<T> it = listContentWindows.iterator();
                        i = 0;
                        while (it.hasNext()) {
                            if ((((AccessibilityWindowInfo) it.next()).getType() == 1) && (i = i + 1) < 0) {
                                CollectionsKt.throwCountOverflow();
                            }
                        }
                    }
                    if (i <= 1) {
                        List<NodeEntry> entries = ScreenActions.this.screen.read$app_release().getEntries();
                        ArrayList arrayList = new ArrayList();
                        for (Object obj3 : entries) {
                            if (((NodeEntry) obj3).getElement().getScrollable()) {
                                arrayList.add(obj3);
                            }
                        }
                        ArrayList<NodeEntry> arrayList2 = arrayList;
                        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
                        for (NodeEntry nodeEntry : arrayList2) {
                            Rect rect = new Rect();
                            nodeEntry.getNode().getBoundsInScreen(rect);
                            arrayList3.add(rect);
                        }
                        Iterator it2 = arrayList3.iterator();
                        if (it2.hasNext()) {
                            Object next = it2.next();
                            if (it2.hasNext()) {
                                Rect rect2 = (Rect) next;
                                long jWidth = ((long) rect2.width()) * ((long) rect2.height());
                                do {
                                    Object next2 = it2.next();
                                    Rect rect3 = (Rect) next2;
                                    long jWidth2 = ((long) rect3.width()) * ((long) rect3.height());
                                    if (jWidth < jWidth2) {
                                        next = next2;
                                        jWidth = jWidth2;
                                    }
                                } while (it2.hasNext());
                            }
                            obj2 = next;
                        } else {
                            obj2 = null;
                        }
                        Rect rect4 = (Rect) obj2;
                        if (rect4 != null && ((long) rect4.width()) * ((long) rect4.height()) >= ((long) ScreenActions.this.screen.getScreenWidth$app_release()) * ((long) ScreenActions.this.screen.getScreenHeight$app_release()) * 0.5d) {
                            int iCoerceAtMost = RangesKt.coerceAtMost(MathKt.roundToInt(((double) ScreenActions.this.screen.getScreenHeight$app_release()) * Math.abs(this.$fraction)), rect4.height() / 2);
                            if (iCoerceAtMost < 8) {
                                return Boxing.boxBoolean(false);
                            }
                            int iCenterX = rect4.centerX();
                            int iCenterY = rect4.centerY();
                            int i4 = iCoerceAtMost / 2;
                            if (this.$fraction > 0.0d) {
                                numBoxInt = Boxing.boxInt(iCenterY + i4);
                                i2 = iCenterY - i4;
                            } else {
                                numBoxInt = Boxing.boxInt(iCenterY - i4);
                                i2 = iCenterY + i4;
                            }
                            Pair pair = TuplesKt.to(numBoxInt, Boxing.boxInt(i2));
                            int iIntValue = ((Number) pair.component1()).intValue();
                            int iIntValue2 = ((Number) pair.component2()).intValue();
                            AndroidScreen androidScreen = ScreenActions.this.screen;
                            Pair[] pairArr = {TuplesKt.to(Boxing.boxInt(iCenterX), Boxing.boxInt(iIntValue)), TuplesKt.to(Boxing.boxInt(iCenterX), Boxing.boxInt(iIntValue2))};
                            this.label = 1;
                            obj = androidScreen.drag$app_release(CollectionsKt.listOf((Object[]) pairArr), 900L, true, this);
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        return Boxing.boxBoolean(false);
                    }
                    return Boxing.boxBoolean(false);
                }
                return Boxing.boxBoolean(false);
            }
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
    }

    public final Object idleScroll(double d, Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C09492(d, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.ScreenActions$back$2, reason: invalid class name */
    /* JADX INFO: compiled from: ScreenActions.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/screen/uistate/ActionResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenActions$back$2", f = "ScreenActions.kt", i = {}, l = {134}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ActionResult>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ScreenActions.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ActionResult> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (!ScreenActions.this.screen.getHasDisplay$app_release()) {
                    return AndroidScreen.INSTANCE.getNO_APP_OPEN();
                }
                this.label = 1;
                obj = AndroidScreen.verified$app_release$default(ScreenActions.this.screen, null, new AnonymousClass1(ScreenActions.this, null), false, new C01532(ScreenActions.this, null), this, 5, null);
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

        /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.ScreenActions$back$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: ScreenActions.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "clock", "Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen$EventClock;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenActions$back$2$1", f = "ScreenActions.kt", i = {}, l = {134}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<AndroidScreen.EventClock, Continuation<? super Boolean>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ ScreenActions this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(ScreenActions screenActions, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = screenActions;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(AndroidScreen.EventClock eventClock, Continuation<? super Boolean> continuation) {
                return ((AnonymousClass1) create(eventClock, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    AndroidScreen.EventClock eventClock = (AndroidScreen.EventClock) this.L$0;
                    this.label = 1;
                    obj = this.this$0.tapBackControl$app_release(eventClock, this);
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

        /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.ScreenActions$back$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: ScreenActions.kt */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenActions$back$2$2", f = "ScreenActions.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C01532 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
            int label;
            final /* synthetic */ ScreenActions this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C01532(ScreenActions screenActions, Continuation<? super C01532> continuation) {
                super(1, continuation);
                this.this$0 = screenActions;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new C01532(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super Boolean> continuation) {
                return ((C01532) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    return Boxing.boxBoolean(this.this$0.screen.getShell().injectKey(this.this$0.screen.getDisplayId$app_release(), 4));
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object back(Continuation<? super ActionResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object tapBackControl$app_release(AndroidScreen.EventClock eventClock, Continuation<? super Boolean> continuation) {
        ScreenActions$tapBackControl$1 screenActions$tapBackControl$1;
        AndroidScreen.EventClock eventClock2;
        BackAffordance backAffordance;
        if (continuation instanceof ScreenActions$tapBackControl$1) {
            screenActions$tapBackControl$1 = (ScreenActions$tapBackControl$1) continuation;
            if ((screenActions$tapBackControl$1.label & Integer.MIN_VALUE) != 0) {
                screenActions$tapBackControl$1.label -= Integer.MIN_VALUE;
            } else {
                screenActions$tapBackControl$1 = new ScreenActions$tapBackControl$1(this, continuation);
            }
        } else {
            screenActions$tapBackControl$1 = new ScreenActions$tapBackControl$1(this, continuation);
        }
        Object objTapAt$app_release = screenActions$tapBackControl$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = screenActions$tapBackControl$1.label;
        if (i != 0) {
            if (i == 1) {
                backAffordance = (BackAffordance) screenActions$tapBackControl$1.L$1;
                eventClock2 = (AndroidScreen.EventClock) screenActions$tapBackControl$1.L$0;
                ResultKt.throwOnFailure(objTapAt$app_release);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objTapAt$app_release);
            }
        }
        ResultKt.throwOnFailure(objTapAt$app_release);
        BackAffordance backAffordance2 = BackAffordance.INSTANCE;
        AndroidScreen androidScreen = this.screen;
        screenActions$tapBackControl$1.L$0 = eventClock;
        screenActions$tapBackControl$1.L$1 = backAffordance2;
        screenActions$tapBackControl$1.label = 1;
        Object objPeek = androidScreen.peek(screenActions$tapBackControl$1);
        if (objPeek == coroutine_suspended) {
            return coroutine_suspended;
        }
        eventClock2 = eventClock;
        backAffordance = backAffordance2;
        objTapAt$app_release = objPeek;
        UiElement uiElementFind = backAffordance.find(((ScreenSnapshot) objTapAt$app_release).getElements(), this.screen.getScreenWidth$app_release(), this.screen.getScreenHeight$app_release());
        if (uiElementFind == null) {
            return Boxing.boxBoolean(false);
        }
        eventClock2.mark();
        AndroidScreen androidScreen2 = this.screen;
        int centerX = uiElementFind.getCenterX();
        int centerY = uiElementFind.getCenterY();
        screenActions$tapBackControl$1.L$0 = null;
        screenActions$tapBackControl$1.L$1 = null;
        screenActions$tapBackControl$1.label = 2;
        objTapAt$app_release = androidScreen2.tapAt$app_release(centerX, centerY, screenActions$tapBackControl$1);
        return objTapAt$app_release == coroutine_suspended ? coroutine_suspended : objTapAt$app_release;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.ScreenActions$pressKey$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScreenActions.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/screen/uistate/ActionResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenActions$pressKey$2", f = "ScreenActions.kt", i = {}, l = {TarConstants.CHKSUM_OFFSET}, m = "invokeSuspend", n = {}, s = {})
    static final class C09502 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ActionResult>, Object> {
        final /* synthetic */ int $keyCode;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09502(int i, Continuation<? super C09502> continuation) {
            super(2, continuation);
            this.$keyCode = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ScreenActions.this.new C09502(this.$keyCode, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ActionResult> continuation) {
            return ((C09502) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (!ScreenActions.this.screen.getHasDisplay$app_release()) {
                    return AndroidScreen.INSTANCE.getNO_APP_OPEN();
                }
                this.label = 1;
                obj = AndroidScreen.verified$app_release$default(ScreenActions.this.screen, null, null, false, new AnonymousClass1(ScreenActions.this, this.$keyCode, null), this, 7, null);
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

        /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.ScreenActions$pressKey$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: ScreenActions.kt */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenActions$pressKey$2$1", f = "ScreenActions.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
            final /* synthetic */ int $keyCode;
            int label;
            final /* synthetic */ ScreenActions this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(ScreenActions screenActions, int i, Continuation<? super AnonymousClass1> continuation) {
                super(1, continuation);
                this.this$0 = screenActions;
                this.$keyCode = i;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$keyCode, continuation);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super Boolean> continuation) {
                return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(this.this$0.screen.getShell().injectKey(this.this$0.screen.getDisplayId$app_release(), this.$keyCode));
            }
        }
    }

    public final Object pressKey(int i, Continuation<? super ActionResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C09502(i, null), continuation);
    }
}

package com.wangzan101.mika.cap.phone.a11y;

import android.content.Intent;
import android.graphics.Rect;
import android.os.RemoteException;
import android.os.SystemClock;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityWindowInfo;
import androidx.core.view.MotionEventCompat;
import com.wangzan101.mika.cap.phone.display.AgentDisplay;
import com.wangzan101.mika.core.screen.uistate.ActionResult;
import com.wangzan101.mika.core.screen.uistate.AppWait;
import com.wangzan101.mika.core.screen.uistate.LaunchChoice;
import com.wangzan101.mika.core.screen.uistate.LaunchChooser;
import com.wangzan101.mika.media.ShareableFile;
import com.wangzan101.mika.shell.IMikaShell;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.MutableStateFlow;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: AppOpening.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\fJ&\u0010\r\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\u0010J(\u0010\u0011\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0013\u001a\u00020\u0014H\u0086@¢\u0006\u0002\u0010\u0015J!\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u000fH\u0000¢\u0006\u0004\b\u0018\u0010\u0019J*\u0010\u001a\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\n\u001a\u00020\u000bH\u0080@¢\u0006\u0004\b\u001b\u0010\u001cJ\u001e\u0010\u001d\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\u001fJ(\u0010%\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010&\u001a\u00020\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\tH\u0086@¢\u0006\u0002\u0010'J(\u0010(\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010&\u001a\u00020\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\tH\u0086@¢\u0006\u0002\u0010'J\u0016\u0010)\u001a\u00020\u00072\u0006\u0010*\u001a\u00020+H\u0086@¢\u0006\u0002\u0010,JL\u0010-\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010.\u001a\u0004\u0018\u00010\t2\b\u0010/\u001a\u0004\u0018\u00010\t2\b\b\u0002\u00100\u001a\u00020\u000b2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u00101\u001a\u00020\u0014H\u0080@¢\u0006\u0004\b2\u00103J4\u00104\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u000f2\b\u0010.\u001a\u0004\u0018\u00010\t2\b\u0010/\u001a\u0004\u0018\u00010\tH\u0080@¢\u0006\u0004\b5\u00106J!\u00107\u001a\u0002082\u0006\u0010\u0017\u001a\u00020\u000f2\b\u00109\u001a\u0004\u0018\u00010\u000fH\u0000¢\u0006\u0004\b:\u0010;J3\u0010<\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0>\u0018\u00010=2\u0006\u0010\b\u001a\u00020\t2\b\u0010.\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0002\b?R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010 \u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0011\u0010#\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b$\u0010\"¨\u0006@"}, d2 = {"Lcom/wangzan101/mika/cap/phone/a11y/AppOpening;", "", "screen", "Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen;", "<init>", "(Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen;)V", "openApp", "Lcom/wangzan101/mika/core/screen/uistate/ActionResult;", "packageName", "", "cold", "", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "openAppCopy", "userId", "", "(Ljava/lang/String;IZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitAppFree", "Lcom/wangzan101/mika/core/screen/uistate/AppWait;", "timeoutMs", "", "(Ljava/lang/String;Ljava/lang/Integer;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onOtherDisplay", "user", "onOtherDisplay$app_release", "(Ljava/lang/String;Ljava/lang/Integer;)Z", AbstractCircuitBreaker.PROPERTY_NAME, "open$app_release", "(Ljava/lang/String;Ljava/lang/Integer;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "shareText", "text", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "canShareAudio", "getCanShareAudio", "()Z", "canShareImage", "getCanShareImage", "shareAudio", "path", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "shareImage", "openOwnPage", "intent", "Landroid/content/Intent;", "(Landroid/content/Intent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitOpened", "before", "hint", "sharing", "launchedAt", "awaitOpened$app_release", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Integer;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resolveCopyChooser", "resolveCopyChooser$app_release", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "copyNotOpened", "Lcom/wangzan101/mika/core/screen/uistate/ActionResult$Failed;", "shown", "copyNotOpened$app_release", "(ILjava/lang/Integer;)Lcom/wangzan101/mika/core/screen/uistate/ActionResult$Failed;", "chooserTargets", "", "Lkotlin/Pair;", "chooserTargets$app_release", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppOpening {
    public static final int $stable = 8;
    private final AndroidScreen screen;

    public AppOpening(AndroidScreen screen) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        this.screen = screen;
    }

    public final Object openApp(String str, boolean z, Continuation<? super ActionResult> continuation) {
        return open$app_release(str, null, z, continuation);
    }

    public final Object openAppCopy(String str, int i, boolean z, Continuation<? super ActionResult> continuation) {
        Integer numBoxInt = Boxing.boxInt(i);
        if (numBoxInt.intValue() == AndroidScreen.INSTANCE.getMyUser()) {
            numBoxInt = null;
        }
        return open$app_release(str, numBoxInt, z, continuation);
    }

    public final Object awaitAppFree(String str, Integer num, long j, Continuation<? super AppWait> continuation) {
        if (!this.screen.getCheckOtherTasks()) {
            return AppWait.Unsupported;
        }
        Integer num2 = (num == null || num.intValue() == AndroidScreen.INSTANCE.getMyUser()) ? null : num;
        return this.screen.getAwaitApp$app_release().invoke(str, num2, Boxing.boxLong(j), new AnonymousClass2(str, num2, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.AppOpening$awaitAppFree$2, reason: invalid class name */
    /* JADX INFO: compiled from: AppOpening.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.AppOpening$awaitAppFree$2", f = "AppOpening.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_7}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        final /* synthetic */ String $packageName;
        final /* synthetic */ Integer $user;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Integer num, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$packageName = str;
            this.$user = num;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AppOpening.this.new AnonymousClass2(this.$packageName, this.$user, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Boolean> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.AppOpening$awaitAppFree$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: AppOpening.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.AppOpening$awaitAppFree$2$1", f = "AppOpening.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
            final /* synthetic */ String $packageName;
            final /* synthetic */ Integer $user;
            int label;
            final /* synthetic */ AppOpening this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(AppOpening appOpening, String str, Integer num, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = appOpening;
                this.$packageName = str;
                this.$user = num;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$packageName, this.$user, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(!this.this$0.onOtherDisplay$app_release(this.$packageName, this.$user) && this.this$0.screen.getAppFree$app_release().invoke(this.$packageName, this.$user).booleanValue());
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(AppOpening.this, this.$packageName, this.$user, null), this);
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

    public final boolean onOtherDisplay$app_release(String packageName, Integer user) {
        Object objM9749constructorimpl;
        AgentDisplay current;
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        try {
            Result.Companion companion = Result.INSTANCE;
            AppOpening appOpening = this;
            objM9749constructorimpl = Result.m9749constructorimpl(Integer.valueOf(user == null ? this.screen.getShell().displayOfPackage(packageName) : this.screen.getShell().displayOfPackageInUser(packageName, user.intValue())));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = -1;
        }
        int iIntValue = ((Number) objM9749constructorimpl).intValue();
        return iIntValue >= 0 && ((current = this.screen.getDisplay$app_release().getCurrent()) == null || iIntValue != current.getDisplayId());
    }

    public final Object open$app_release(String str, Integer num, boolean z, Continuation<? super ActionResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AppOpening$open$2(this, str, num, z, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.AppOpening$shareText$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppOpening.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/screen/uistate/ActionResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.AppOpening$shareText$2", f = "AppOpening.kt", i = {0, 0}, l = {98, 110}, m = "invokeSuspend", n = {"$this$withContext", "before"}, s = {"L$0", "L$1"})
    static final class C09052 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ActionResult>, Object> {
        final /* synthetic */ String $packageName;
        final /* synthetic */ String $text;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09052(String str, String str2, Continuation<? super C09052> continuation) {
            super(2, continuation);
            this.$packageName = str;
            this.$text = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C09052 c09052 = AppOpening.this.new C09052(this.$packageName, this.$text, continuation);
            c09052.L$0 = obj;
            return c09052;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ActionResult> continuation) {
            return ((C09052) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:39:0x00e4  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            String str;
            Object obj2;
            Object objM9749constructorimpl;
            AgentDisplay current;
            Object objM9749constructorimpl2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                if (AppOpening.this.screen.getCheckOtherTasks()) {
                    AppOpening appOpening = AppOpening.this;
                    String str2 = this.$packageName;
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        objM9749constructorimpl = Result.m9749constructorimpl(Boxing.boxInt(appOpening.screen.getShell().displayOfPackage(str2)));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                    }
                    Integer numBoxInt = Boxing.boxInt(-1);
                    if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                        objM9749constructorimpl = numBoxInt;
                    }
                    int iIntValue = ((Number) objM9749constructorimpl).intValue();
                    if (iIntValue >= 0 && ((current = AppOpening.this.screen.getDisplay$app_release().getCurrent()) == null || iIntValue != current.getDisplayId())) {
                        return AndroidScreen.INSTANCE.getIN_USE_BY_OTHER();
                    }
                    if (!AppOpening.this.screen.getReserve$app_release().invoke(this.$packageName).booleanValue()) {
                        return AndroidScreen.INSTANCE.getIN_USE_BY_OTHER();
                    }
                }
                if (AppOpening.this.screen.getHasDisplay$app_release()) {
                    str = AppOpening.this.screen.topWindowPackage$app_release();
                    if (Intrinsics.areEqual(str, AppOpening.this.screen.getChooserPackage())) {
                        str = null;
                    }
                } else {
                    str = null;
                }
                this.L$0 = coroutineScope;
                this.L$1 = str;
                this.label = 1;
                obj2 = AppOpening.this.screen.getDisplay$app_release().get(this);
                if (obj2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                str = (String) this.L$1;
                ResultKt.throwOnFailure(obj);
                obj2 = obj;
            }
            String str3 = str;
            int displayId = ((AgentDisplay) obj2).getDisplayId();
            long jNanoTime = System.nanoTime();
            AppOpening.this.screen.getBeforeOpen$app_release().invoke(this.$packageName, null);
            AppOpening appOpening2 = AppOpening.this;
            String str4 = this.$packageName;
            String str5 = this.$text;
            try {
                Result.Companion companion3 = Result.INSTANCE;
                objM9749constructorimpl2 = Result.m9749constructorimpl(Boxing.boxInt(appOpening2.screen.getShell().startShare(displayId, str4, str5)));
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th2));
            }
            Integer numBoxInt2 = Boxing.boxInt(3);
            if (Result.m9755isFailureimpl(objM9749constructorimpl2)) {
                objM9749constructorimpl2 = numBoxInt2;
            }
            int iIntValue2 = ((Number) objM9749constructorimpl2).intValue();
            if (iIntValue2 != 0) {
                AppOpening.this.screen.getNotOpened$app_release().invoke(this.$packageName, null);
            }
            if (iIntValue2 == 0) {
                this.L$0 = null;
                this.L$1 = null;
                this.label = 2;
                Object objAwaitOpened$app_release$default = AppOpening.awaitOpened$app_release$default(AppOpening.this, this.$packageName, str3, null, true, null, jNanoTime, this, 16, null);
                return objAwaitOpened$app_release$default == coroutine_suspended ? coroutine_suspended : objAwaitOpened$app_release$default;
            }
            if (iIntValue2 == 1) {
                return new ActionResult.Failed("app_in_use_by_user", null, 2, null);
            }
            if (iIntValue2 == 5) {
                return new ActionResult.Failed("cannot_share", null, 2, null);
            }
            if (iIntValue2 == 7) {
                return AndroidScreen.INSTANCE.getIN_USE_BY_OTHER();
            }
            return new ActionResult.Failed("launch_failed", null, 2, null);
        }
    }

    public final Object shareText(String str, String str2, Continuation<? super ActionResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C09052(str, str2, null), continuation);
    }

    public final boolean getCanShareAudio() {
        return this.screen.getShareAudioFile$app_release() != null;
    }

    public final boolean getCanShareImage() {
        return this.screen.getShareImageFile$app_release() != null;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.AppOpening$shareAudio$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppOpening.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/screen/uistate/ActionResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.AppOpening$shareAudio$2", f = "AppOpening.kt", i = {0, 1, 1, 1}, l = {118, 125, 138}, m = "invokeSuspend", n = {"$this$withContext", "$this$withContext", "share", "before"}, s = {"L$0", "L$0", "L$1", "L$2"})
    static final class C09032 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ActionResult>, Object> {
        final /* synthetic */ String $packageName;
        final /* synthetic */ String $path;
        final /* synthetic */ String $text;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09032(String str, String str2, String str3, Continuation<? super C09032> continuation) {
            super(2, continuation);
            this.$path = str;
            this.$packageName = str2;
            this.$text = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C09032 c09032 = AppOpening.this.new C09032(this.$path, this.$packageName, this.$text, continuation);
            c09032.L$0 = obj;
            return c09032;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ActionResult> continuation) {
            return ((C09032) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:50:0x0114  */
        /* JADX WARN: Code duplicated, block: B:57:0x0168  */
        /* JADX WARN: Code duplicated, block: B:58:0x016d  */
        /* JADX WARN: Code duplicated, block: B:65:0x0191  */
        /* JADX WARN: Code duplicated, block: B:68:0x019a  */
        /* JADX WARN: Code duplicated, block: B:70:0x01ab A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:71:0x01ad  */
        /* JADX WARN: Code duplicated, block: B:73:0x01b0  */
        /* JADX WARN: Code duplicated, block: B:75:0x01b3  */
        /* JADX WARN: Code duplicated, block: B:77:0x01bb  */
        /* JADX WARN: Code duplicated, block: B:79:0x01c2  */
        /* JADX WARN: Code duplicated, block: B:81:0x01ca  */
        /* JADX WARN: Code duplicated, block: B:83:0x01d2  */
        /* JADX WARN: Code duplicated, block: B:85:0x01f4 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:93:? A[RETURN, SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            CoroutineScope coroutineScope;
            Object objInvoke;
            ShareableFile shareableFile;
            String str;
            Object obj2;
            Object objM9749constructorimpl;
            AgentDisplay current;
            String str2;
            long jNanoTime;
            String str3;
            Object objM9749constructorimpl2;
            Integer numBoxInt;
            int iIntValue;
            Object objAwaitOpened$app_release$default;
            String str4;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                coroutineScope = (CoroutineScope) this.L$0;
                Function2<String, Continuation<? super ShareableFile>, Object> shareAudioFile$app_release = AppOpening.this.screen.getShareAudioFile$app_release();
                if (shareAudioFile$app_release != null) {
                    String str5 = this.$path;
                    this.L$0 = coroutineScope;
                    this.label = 1;
                    objInvoke = shareAudioFile$app_release.invoke(str5, this);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return new ActionResult.Failed("unsupported", null, 2, null);
            }
            if (i == 1) {
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
                objInvoke = obj;
            } else {
                if (i != 2) {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                str = (String) this.L$2;
                shareableFile = (ShareableFile) this.L$1;
                ResultKt.throwOnFailure(obj);
                obj2 = obj;
            }
            str2 = str;
            int displayId = ((AgentDisplay) obj2).getDisplayId();
            jNanoTime = System.nanoTime();
            AppOpening.this.screen.getBeforeOpen$app_release().invoke(this.$packageName, null);
            AppOpening appOpening = AppOpening.this;
            String str6 = this.$packageName;
            str3 = this.$text;
            try {
                Result.Companion companion = Result.INSTANCE;
                IMikaShell shell = appOpening.screen.getShell();
                String string = shareableFile.getUri().toString();
                String mime = shareableFile.getMime();
                if (str3 == null) {
                    str4 = "";
                } else {
                    str4 = str3;
                }
                objM9749constructorimpl2 = Result.m9749constructorimpl(Boxing.boxInt(shell.startShareFile(displayId, str6, string, mime, str4)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            numBoxInt = Boxing.boxInt(3);
            if (Result.m9755isFailureimpl(objM9749constructorimpl2)) {
                objM9749constructorimpl2 = numBoxInt;
            }
            iIntValue = ((Number) objM9749constructorimpl2).intValue();
            if (iIntValue != 0) {
                AppOpening.this.screen.getNotOpened$app_release().invoke(this.$packageName, null);
            }
            if (iIntValue != 0) {
                if (iIntValue != 1) {
                    return new ActionResult.Failed("app_in_use_by_user", null, 2, null);
                }
                if (iIntValue != 5) {
                    return new ActionResult.Failed("cannot_share", null, 2, null);
                }
                if (iIntValue != 7) {
                    return AndroidScreen.INSTANCE.getIN_USE_BY_OTHER();
                }
                return new ActionResult.Failed("launch_failed", null, 2, null);
            }
            this.L$0 = null;
            this.L$1 = null;
            this.L$2 = null;
            this.label = 3;
            objAwaitOpened$app_release$default = AppOpening.awaitOpened$app_release$default(AppOpening.this, this.$packageName, str2, null, true, null, jNanoTime, this, 16, null);
            if (objAwaitOpened$app_release$default == coroutine_suspended) {
                return coroutine_suspended;
            }
            return objAwaitOpened$app_release$default;
            CoroutineScope coroutineScope2 = coroutineScope;
            shareableFile = (ShareableFile) objInvoke;
            if (shareableFile != null) {
                if (AppOpening.this.screen.getCheckOtherTasks()) {
                    AppOpening appOpening2 = AppOpening.this;
                    String str7 = this.$packageName;
                    try {
                        Result.Companion companion3 = Result.INSTANCE;
                        objM9749constructorimpl = Result.m9749constructorimpl(Boxing.boxInt(appOpening2.screen.getShell().displayOfPackage(str7)));
                    } catch (Throwable th2) {
                        Result.Companion companion4 = Result.INSTANCE;
                        objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th2));
                    }
                    Integer numBoxInt2 = Boxing.boxInt(-1);
                    if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                        objM9749constructorimpl = numBoxInt2;
                    }
                    int iIntValue2 = ((Number) objM9749constructorimpl).intValue();
                    if (iIntValue2 >= 0 && ((current = AppOpening.this.screen.getDisplay$app_release().getCurrent()) == null || iIntValue2 != current.getDisplayId())) {
                        return AndroidScreen.INSTANCE.getIN_USE_BY_OTHER();
                    }
                    if (!AppOpening.this.screen.getReserve$app_release().invoke(this.$packageName).booleanValue()) {
                        return AndroidScreen.INSTANCE.getIN_USE_BY_OTHER();
                    }
                }
                if (AppOpening.this.screen.getHasDisplay$app_release()) {
                    str = AppOpening.this.screen.topWindowPackage$app_release();
                    if (Intrinsics.areEqual(str, AppOpening.this.screen.getChooserPackage())) {
                        str = null;
                    }
                } else {
                    str = null;
                }
                this.L$0 = coroutineScope2;
                this.L$1 = shareableFile;
                this.L$2 = str;
                this.label = 2;
                obj2 = AppOpening.this.screen.getDisplay$app_release().get(this);
                if (obj2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str2 = str;
                int displayId2 = ((AgentDisplay) obj2).getDisplayId();
                jNanoTime = System.nanoTime();
                AppOpening.this.screen.getBeforeOpen$app_release().invoke(this.$packageName, null);
                AppOpening appOpening3 = AppOpening.this;
                String str8 = this.$packageName;
                str3 = this.$text;
                Result.Companion companion5 = Result.INSTANCE;
                IMikaShell shell2 = appOpening3.screen.getShell();
                String string2 = shareableFile.getUri().toString();
                String mime2 = shareableFile.getMime();
                if (str3 == null) {
                    str4 = "";
                } else {
                    str4 = str3;
                }
                objM9749constructorimpl2 = Result.m9749constructorimpl(Boxing.boxInt(shell2.startShareFile(displayId2, str8, string2, mime2, str4)));
                numBoxInt = Boxing.boxInt(3);
                if (Result.m9755isFailureimpl(objM9749constructorimpl2)) {
                    objM9749constructorimpl2 = numBoxInt;
                }
                iIntValue = ((Number) objM9749constructorimpl2).intValue();
                if (iIntValue != 0) {
                    AppOpening.this.screen.getNotOpened$app_release().invoke(this.$packageName, null);
                }
                if (iIntValue != 0) {
                    if (iIntValue != 1) {
                        return new ActionResult.Failed("app_in_use_by_user", null, 2, null);
                    }
                    if (iIntValue != 5) {
                        return new ActionResult.Failed("cannot_share", null, 2, null);
                    }
                    if (iIntValue != 7) {
                        return AndroidScreen.INSTANCE.getIN_USE_BY_OTHER();
                    }
                    return new ActionResult.Failed("launch_failed", null, 2, null);
                }
                this.L$0 = null;
                this.L$1 = null;
                this.L$2 = null;
                this.label = 3;
                objAwaitOpened$app_release$default = AppOpening.awaitOpened$app_release$default(AppOpening.this, this.$packageName, str2, null, true, null, jNanoTime, this, 16, null);
                if (objAwaitOpened$app_release$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objAwaitOpened$app_release$default;
            }
            return new ActionResult.Failed("unsupported", null, 2, null);
        }
    }

    public final Object shareAudio(String str, String str2, String str3, Continuation<? super ActionResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C09032(str2, str, str3, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.AppOpening$shareImage$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppOpening.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/screen/uistate/ActionResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.AppOpening$shareImage$2", f = "AppOpening.kt", i = {0, 1, 1, 1}, l = {143, 150, 163}, m = "invokeSuspend", n = {"$this$withContext", "$this$withContext", "share", "before"}, s = {"L$0", "L$0", "L$1", "L$2"})
    static final class C09042 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ActionResult>, Object> {
        final /* synthetic */ String $packageName;
        final /* synthetic */ String $path;
        final /* synthetic */ String $text;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09042(String str, String str2, String str3, Continuation<? super C09042> continuation) {
            super(2, continuation);
            this.$path = str;
            this.$packageName = str2;
            this.$text = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C09042 c09042 = AppOpening.this.new C09042(this.$path, this.$packageName, this.$text, continuation);
            c09042.L$0 = obj;
            return c09042;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ActionResult> continuation) {
            return ((C09042) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:50:0x0114  */
        /* JADX WARN: Code duplicated, block: B:57:0x0168  */
        /* JADX WARN: Code duplicated, block: B:58:0x016d  */
        /* JADX WARN: Code duplicated, block: B:65:0x0191  */
        /* JADX WARN: Code duplicated, block: B:68:0x019a  */
        /* JADX WARN: Code duplicated, block: B:70:0x01ab A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:71:0x01ad  */
        /* JADX WARN: Code duplicated, block: B:73:0x01b0  */
        /* JADX WARN: Code duplicated, block: B:75:0x01b3  */
        /* JADX WARN: Code duplicated, block: B:77:0x01bb  */
        /* JADX WARN: Code duplicated, block: B:79:0x01c2  */
        /* JADX WARN: Code duplicated, block: B:81:0x01ca  */
        /* JADX WARN: Code duplicated, block: B:83:0x01d2  */
        /* JADX WARN: Code duplicated, block: B:85:0x01f4 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:93:? A[RETURN, SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            CoroutineScope coroutineScope;
            Object objInvoke;
            ShareableFile shareableFile;
            String str;
            Object obj2;
            Object objM9749constructorimpl;
            AgentDisplay current;
            String str2;
            long jNanoTime;
            String str3;
            Object objM9749constructorimpl2;
            Integer numBoxInt;
            int iIntValue;
            Object objAwaitOpened$app_release$default;
            String str4;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                coroutineScope = (CoroutineScope) this.L$0;
                Function2<String, Continuation<? super ShareableFile>, Object> shareImageFile$app_release = AppOpening.this.screen.getShareImageFile$app_release();
                if (shareImageFile$app_release != null) {
                    String str5 = this.$path;
                    this.L$0 = coroutineScope;
                    this.label = 1;
                    objInvoke = shareImageFile$app_release.invoke(str5, this);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return new ActionResult.Failed("unsupported", null, 2, null);
            }
            if (i == 1) {
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
                objInvoke = obj;
            } else {
                if (i != 2) {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                str = (String) this.L$2;
                shareableFile = (ShareableFile) this.L$1;
                ResultKt.throwOnFailure(obj);
                obj2 = obj;
            }
            str2 = str;
            int displayId = ((AgentDisplay) obj2).getDisplayId();
            jNanoTime = System.nanoTime();
            AppOpening.this.screen.getBeforeOpen$app_release().invoke(this.$packageName, null);
            AppOpening appOpening = AppOpening.this;
            String str6 = this.$packageName;
            str3 = this.$text;
            try {
                Result.Companion companion = Result.INSTANCE;
                IMikaShell shell = appOpening.screen.getShell();
                String string = shareableFile.getUri().toString();
                String mime = shareableFile.getMime();
                if (str3 == null) {
                    str4 = "";
                } else {
                    str4 = str3;
                }
                objM9749constructorimpl2 = Result.m9749constructorimpl(Boxing.boxInt(shell.startShareFile(displayId, str6, string, mime, str4)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            numBoxInt = Boxing.boxInt(3);
            if (Result.m9755isFailureimpl(objM9749constructorimpl2)) {
                objM9749constructorimpl2 = numBoxInt;
            }
            iIntValue = ((Number) objM9749constructorimpl2).intValue();
            if (iIntValue != 0) {
                AppOpening.this.screen.getNotOpened$app_release().invoke(this.$packageName, null);
            }
            if (iIntValue != 0) {
                if (iIntValue != 1) {
                    return new ActionResult.Failed("app_in_use_by_user", null, 2, null);
                }
                if (iIntValue != 5) {
                    return new ActionResult.Failed("cannot_share", null, 2, null);
                }
                if (iIntValue != 7) {
                    return AndroidScreen.INSTANCE.getIN_USE_BY_OTHER();
                }
                return new ActionResult.Failed("launch_failed", null, 2, null);
            }
            this.L$0 = null;
            this.L$1 = null;
            this.L$2 = null;
            this.label = 3;
            objAwaitOpened$app_release$default = AppOpening.awaitOpened$app_release$default(AppOpening.this, this.$packageName, str2, null, true, null, jNanoTime, this, 16, null);
            if (objAwaitOpened$app_release$default == coroutine_suspended) {
                return coroutine_suspended;
            }
            return objAwaitOpened$app_release$default;
            CoroutineScope coroutineScope2 = coroutineScope;
            shareableFile = (ShareableFile) objInvoke;
            if (shareableFile != null) {
                if (AppOpening.this.screen.getCheckOtherTasks()) {
                    AppOpening appOpening2 = AppOpening.this;
                    String str7 = this.$packageName;
                    try {
                        Result.Companion companion3 = Result.INSTANCE;
                        objM9749constructorimpl = Result.m9749constructorimpl(Boxing.boxInt(appOpening2.screen.getShell().displayOfPackage(str7)));
                    } catch (Throwable th2) {
                        Result.Companion companion4 = Result.INSTANCE;
                        objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th2));
                    }
                    Integer numBoxInt2 = Boxing.boxInt(-1);
                    if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                        objM9749constructorimpl = numBoxInt2;
                    }
                    int iIntValue2 = ((Number) objM9749constructorimpl).intValue();
                    if (iIntValue2 >= 0 && ((current = AppOpening.this.screen.getDisplay$app_release().getCurrent()) == null || iIntValue2 != current.getDisplayId())) {
                        return AndroidScreen.INSTANCE.getIN_USE_BY_OTHER();
                    }
                    if (!AppOpening.this.screen.getReserve$app_release().invoke(this.$packageName).booleanValue()) {
                        return AndroidScreen.INSTANCE.getIN_USE_BY_OTHER();
                    }
                }
                if (AppOpening.this.screen.getHasDisplay$app_release()) {
                    str = AppOpening.this.screen.topWindowPackage$app_release();
                    if (Intrinsics.areEqual(str, AppOpening.this.screen.getChooserPackage())) {
                        str = null;
                    }
                } else {
                    str = null;
                }
                this.L$0 = coroutineScope2;
                this.L$1 = shareableFile;
                this.L$2 = str;
                this.label = 2;
                obj2 = AppOpening.this.screen.getDisplay$app_release().get(this);
                if (obj2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str2 = str;
                int displayId2 = ((AgentDisplay) obj2).getDisplayId();
                jNanoTime = System.nanoTime();
                AppOpening.this.screen.getBeforeOpen$app_release().invoke(this.$packageName, null);
                AppOpening appOpening3 = AppOpening.this;
                String str8 = this.$packageName;
                str3 = this.$text;
                Result.Companion companion5 = Result.INSTANCE;
                IMikaShell shell2 = appOpening3.screen.getShell();
                String string2 = shareableFile.getUri().toString();
                String mime2 = shareableFile.getMime();
                if (str3 == null) {
                    str4 = "";
                } else {
                    str4 = str3;
                }
                objM9749constructorimpl2 = Result.m9749constructorimpl(Boxing.boxInt(shell2.startShareFile(displayId2, str8, string2, mime2, str4)));
                numBoxInt = Boxing.boxInt(3);
                if (Result.m9755isFailureimpl(objM9749constructorimpl2)) {
                    objM9749constructorimpl2 = numBoxInt;
                }
                iIntValue = ((Number) objM9749constructorimpl2).intValue();
                if (iIntValue != 0) {
                    AppOpening.this.screen.getNotOpened$app_release().invoke(this.$packageName, null);
                }
                if (iIntValue != 0) {
                    if (iIntValue != 1) {
                        return new ActionResult.Failed("app_in_use_by_user", null, 2, null);
                    }
                    if (iIntValue != 5) {
                        return new ActionResult.Failed("cannot_share", null, 2, null);
                    }
                    if (iIntValue != 7) {
                        return AndroidScreen.INSTANCE.getIN_USE_BY_OTHER();
                    }
                    return new ActionResult.Failed("launch_failed", null, 2, null);
                }
                this.L$0 = null;
                this.L$1 = null;
                this.L$2 = null;
                this.label = 3;
                objAwaitOpened$app_release$default = AppOpening.awaitOpened$app_release$default(AppOpening.this, this.$packageName, str2, null, true, null, jNanoTime, this, 16, null);
                if (objAwaitOpened$app_release$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objAwaitOpened$app_release$default;
            }
            return new ActionResult.Failed("unsupported", null, 2, null);
        }
    }

    public final Object shareImage(String str, String str2, String str3, Continuation<? super ActionResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C09042(str2, str, str3, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.AppOpening$openOwnPage$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppOpening.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/screen/uistate/ActionResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.AppOpening$openOwnPage$2", f = "AppOpening.kt", i = {0, 0}, l = {173, 180}, m = "invokeSuspend", n = {"$this$withContext", "before"}, s = {"L$0", "L$1"})
    static final class C09022 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ActionResult>, Object> {
        final /* synthetic */ Intent $intent;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09022(Intent intent, Continuation<? super C09022> continuation) {
            super(2, continuation);
            this.$intent = intent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C09022 c09022 = AppOpening.this.new C09022(this.$intent, continuation);
            c09022.L$0 = obj;
            return c09022;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ActionResult> continuation) {
            return ((C09022) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x005d  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            String str;
            Object obj2;
            String str2;
            Object objM9749constructorimpl;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                if (AppOpening.this.screen.getHasDisplay$app_release()) {
                    str = AppOpening.this.screen.topWindowPackage$app_release();
                    if (Intrinsics.areEqual(str, AppOpening.this.screen.getChooserPackage())) {
                        str = null;
                    }
                } else {
                    str = null;
                }
                this.L$0 = coroutineScope;
                this.L$1 = str;
                this.label = 1;
                obj2 = AppOpening.this.screen.getDisplay$app_release().get(this);
                if (obj2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str2 = str;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                String str3 = (String) this.L$1;
                ResultKt.throwOnFailure(obj);
                str2 = str3;
                obj2 = obj;
            }
            int displayId = ((AgentDisplay) obj2).getDisplayId();
            long jNanoTime = System.nanoTime();
            AppOpening appOpening = AppOpening.this;
            Intent intent = this.$intent;
            try {
                Result.Companion companion = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(Boxing.boxInt(appOpening.screen.getShell().startSystemAction(displayId, intent, null)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            Integer numBoxInt = Boxing.boxInt(3);
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = numBoxInt;
            }
            int iIntValue = ((Number) objM9749constructorimpl).intValue();
            if (iIntValue != 0) {
                if (iIntValue == 6) {
                    return new ActionResult.Failed("own_page_not_allowed", null, 2, null);
                }
                return new ActionResult.Failed("launch_failed", null, 2, null);
            }
            AppOpening appOpening2 = AppOpening.this;
            String packageName = appOpening2.screen.getA11y().getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
            if (Intrinsics.areEqual(str2, AppOpening.this.screen.getA11y().getPackageName())) {
                jNanoTime = 0;
            }
            this.L$0 = null;
            this.L$1 = null;
            this.label = 2;
            Object objAwaitOpened$app_release$default = AppOpening.awaitOpened$app_release$default(appOpening2, packageName, str2, null, false, null, jNanoTime, this, 24, null);
            return objAwaitOpened$app_release$default == coroutine_suspended ? coroutine_suspended : objAwaitOpened$app_release$default;
        }
    }

    public final Object openOwnPage(Intent intent, Continuation<? super ActionResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C09022(intent, null), continuation);
    }

    public static /* synthetic */ Object awaitOpened$app_release$default(AppOpening appOpening, String str, String str2, String str3, boolean z, Integer num, long j, Continuation continuation, int i, Object obj) {
        return appOpening.awaitOpened$app_release(str, str2, str3, (i & 8) != 0 ? false : z, (i & 16) != 0 ? null : num, (i & 32) != 0 ? 0L : j, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:105:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:107:0x0308  */
    /* JADX WARN: Code duplicated, block: B:109:0x0316  */
    /* JADX WARN: Code duplicated, block: B:112:0x031f  */
    /* JADX WARN: Code duplicated, block: B:114:0x0323  */
    /* JADX WARN: Code duplicated, block: B:116:0x033e  */
    /* JADX WARN: Code duplicated, block: B:119:0x0348  */
    /* JADX WARN: Code duplicated, block: B:121:0x0350  */
    /* JADX WARN: Code duplicated, block: B:123:0x0364 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:124:0x0365  */
    /* JADX WARN: Code duplicated, block: B:126:0x036b  */
    /* JADX WARN: Code duplicated, block: B:129:0x037b  */
    /* JADX WARN: Code duplicated, block: B:132:0x0382  */
    /* JADX WARN: Code duplicated, block: B:135:0x03a2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:136:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:139:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:143:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:39:0x014f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x0150  */
    /* JADX WARN: Code duplicated, block: B:43:0x015d  */
    /* JADX WARN: Code duplicated, block: B:44:0x016e  */
    /* JADX WARN: Code duplicated, block: B:47:0x017b  */
    /* JADX WARN: Code duplicated, block: B:48:0x0182 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0184  */
    /* JADX WARN: Code duplicated, block: B:50:0x0189  */
    /* JADX WARN: Code duplicated, block: B:53:0x0192 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:56:0x019a  */
    /* JADX WARN: Code duplicated, block: B:58:0x01be A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:59:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:62:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:64:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:66:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:73:0x0212  */
    /* JADX WARN: Code duplicated, block: B:77:0x022b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:89:0x0260  */
    /* JADX WARN: Code duplicated, block: B:92:0x0289 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:93:0x028a  */
    /* JADX WARN: Code duplicated, block: B:97:0x02a9  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x012f -> B:36:0x0130). Please report as a decompilation issue!!! */
    public final Object awaitOpened$app_release(String str, String str2, String str3, boolean z, Integer num, long j, Continuation<? super ActionResult> continuation) throws RemoteException {
        AppOpening$awaitOpened$1 appOpening$awaitOpened$1;
        String str4;
        Integer num2;
        String str5;
        long j2;
        long jUptimeMillis;
        boolean z2;
        long j3;
        AppOpening$awaitOpened$1 appOpening$awaitOpened$2;
        String str6;
        Integer num3;
        AndroidScreen androidScreen;
        String str7;
        Integer num4;
        long j4;
        long j5;
        String str8;
        String str9;
        boolean zAwaitOpened$launched;
        int i;
        long j6;
        int iIntValue;
        AppOpening$awaitOpened$1 appOpening$awaitOpened$3;
        String str10;
        AndroidScreen androidScreen2;
        String str11;
        String str12;
        String strForegroundTaskPackage$app_release;
        String str13;
        String str14;
        String strAwaitOpened$picker;
        LaunchChoice launchChoiceChooserOf$app_release;
        String str15;
        AppOpening$awaitOpened$1 appOpening$awaitOpened$4;
        LaunchChoice launchChoice;
        String str16;
        Object objM9749constructorimpl;
        Integer numBoxInt;
        String str17;
        long j7;
        LaunchChoice launchChoiceChooserOf$app_release2;
        Object objOk$app_release$default;
        LaunchChoice launchChoice2;
        String str18;
        Object objOk$app_release$default2;
        String str19;
        ActionResult.Ok ok;
        if (continuation instanceof AppOpening$awaitOpened$1) {
            appOpening$awaitOpened$1 = (AppOpening$awaitOpened$1) continuation;
            if ((appOpening$awaitOpened$1.label & Integer.MIN_VALUE) != 0) {
                appOpening$awaitOpened$1.label -= Integer.MIN_VALUE;
            } else {
                appOpening$awaitOpened$1 = new AppOpening$awaitOpened$1(this, continuation);
            }
        } else {
            appOpening$awaitOpened$1 = new AppOpening$awaitOpened$1(this, continuation);
        }
        Object objOk$app_release$default3 = appOpening$awaitOpened$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (appOpening$awaitOpened$1.label) {
            case 0:
                ResultKt.throwOnFailure(objOk$app_release$default3);
                long jTreeHash$app_release = this.screen.treeHash$app_release();
                str4 = str;
                this.screen.setTargetPackage$app_release(str4);
                this.screen.setChooserPackage$app_release(null);
                num2 = num;
                this.screen.setRequestedUser$app_release(num2);
                if (j > 0) {
                    this.screen.setFrameGuardSince$app_release(Boxing.boxLong(j));
                }
                str5 = str2;
                j2 = jTreeHash$app_release;
                jUptimeMillis = SystemClock.uptimeMillis() + 5000;
                z2 = z;
                j3 = j;
                appOpening$awaitOpened$2 = appOpening$awaitOpened$1;
                str6 = str3;
                if (awaitOpened$launched(this, str4, num2) && this.screen.chooserOf$app_release(str4, str5) == null && awaitOpened$picker(z2, this, str4, str5) == null && SystemClock.uptimeMillis() < jUptimeMillis) {
                    appOpening$awaitOpened$2.L$0 = str4;
                    appOpening$awaitOpened$2.L$1 = str5;
                    appOpening$awaitOpened$2.L$2 = str6;
                    appOpening$awaitOpened$2.L$3 = num2;
                    appOpening$awaitOpened$2.Z$0 = z2;
                    appOpening$awaitOpened$2.J$0 = j3;
                    appOpening$awaitOpened$2.J$1 = j2;
                    appOpening$awaitOpened$2.J$2 = jUptimeMillis;
                    appOpening$awaitOpened$2.label = 1;
                    Integer num5 = num2;
                    if (DelayKt.delay(100L, appOpening$awaitOpened$2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    num2 = num5;
                    if (awaitOpened$launched(this, str4, num2)) {
                    }
                    num3 = num2;
                    androidScreen = this.screen;
                    appOpening$awaitOpened$2.L$0 = str4;
                    appOpening$awaitOpened$2.L$1 = str5;
                    appOpening$awaitOpened$2.L$2 = str6;
                    appOpening$awaitOpened$2.L$3 = num3;
                    appOpening$awaitOpened$2.Z$0 = z2;
                    appOpening$awaitOpened$2.J$0 = j3;
                    appOpening$awaitOpened$2.J$1 = j2;
                    appOpening$awaitOpened$2.label = 2;
                    if (androidScreen.waitStable(2000L, appOpening$awaitOpened$2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str7 = str4;
                    num4 = num3;
                    j4 = j3;
                    j5 = j2;
                    str8 = str6;
                    appOpening$awaitOpened$1 = appOpening$awaitOpened$2;
                    str9 = str5;
                    zAwaitOpened$launched = awaitOpened$launched(this, str7, num4);
                    if (zAwaitOpened$launched) {
                        i = this.screen.getShell().topTaskId(this.screen.getDisplayId$app_release());
                    } else {
                        i = -1;
                    }
                    MutableStateFlow<AndroidScreen.TargetApp> mutableStateFlow = this.screen.get_target$app_release();
                    j6 = j4;
                    if (i >= 0) {
                        iIntValue = this.screen.userOf$app_release(i);
                    } else if (num4 != null) {
                        iIntValue = num4.intValue();
                    } else {
                        iIntValue = -1;
                    }
                    mutableStateFlow.setValue(new AndroidScreen.TargetApp(str7, i, iIntValue));
                    if (!zAwaitOpened$launched) {
                        if (chooserTargets$app_release(str7, str9) != null) {
                            int iIntValue2 = num4.intValue();
                            appOpening$awaitOpened$1.L$0 = str9;
                            appOpening$awaitOpened$1.L$1 = null;
                            appOpening$awaitOpened$1.L$2 = null;
                            appOpening$awaitOpened$1.L$3 = null;
                            appOpening$awaitOpened$1.J$0 = j5;
                            appOpening$awaitOpened$1.label = 3;
                            objOk$app_release$default3 = resolveCopyChooser$app_release(str7, iIntValue2, str9, str8, appOpening$awaitOpened$1);
                            if (objOk$app_release$default3 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            str17 = str9;
                            j7 = j5;
                            if (((ActionResult) objOk$app_release$default3) instanceof ActionResult.Failed) {
                                awaitOpened$clearGuardIfUnchanged(this, str17, j7);
                            }
                            return objOk$app_release$default3;
                        }
                        if (Intrinsics.areEqual(this.screen.foregroundTaskPackage$app_release(), str7)) {
                            int iIntValue3 = num4.intValue();
                            AndroidScreen androidScreen3 = this.screen;
                            Result.Companion companion = Result.INSTANCE;
                            AppOpening appOpening = this;
                            objM9749constructorimpl = Result.m9749constructorimpl(Boxing.boxInt(this.screen.getShell().topTaskId(this.screen.getDisplayId$app_release())));
                            numBoxInt = Boxing.boxInt(-1);
                            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                                objM9749constructorimpl = numBoxInt;
                            }
                            ActionResult.Failed failedCopyNotOpened$app_release = copyNotOpened$app_release(iIntValue3, Boxing.boxInt(androidScreen3.userOf$app_release(((Number) objM9749constructorimpl).intValue())));
                            awaitOpened$clearGuardIfUnchanged(this, str9, j5);
                            return failedCopyNotOpened$app_release;
                        }
                    }
                    if (zAwaitOpened$launched) {
                    }
                    if (zAwaitOpened$launched) {
                    }
                    if (!zAwaitOpened$launched) {
                        awaitOpened$clearGuardIfUnchanged(this, str9, j5);
                        strForegroundTaskPackage$app_release = this.screen.foregroundTaskPackage$app_release();
                        if (strForegroundTaskPackage$app_release == null) {
                            strForegroundTaskPackage$app_release = ScreenReader.INSTANCE.topPackage(this.screen.windows$app_release());
                        }
                        if (num4 == null) {
                            str13 = "";
                        } else {
                            str13 = "";
                        }
                        if (strForegroundTaskPackage$app_release != null) {
                            str14 = "Nothing came to the foreground.";
                        } else {
                            str14 = "Nothing came to the foreground.";
                        }
                        return new ActionResult.Failed("app_not_in_front", str14);
                    }
                    if (j6 > 0) {
                        androidScreen2 = this.screen;
                        appOpening$awaitOpened$1.L$0 = str7;
                        appOpening$awaitOpened$1.L$1 = str8;
                        appOpening$awaitOpened$1.L$2 = null;
                        appOpening$awaitOpened$1.L$3 = null;
                        appOpening$awaitOpened$1.label = 7;
                        if (androidScreen2.awaitFrameAfter$app_release(j6, appOpening$awaitOpened$1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str11 = str8;
                        str12 = str7;
                        appOpening$awaitOpened$3 = appOpening$awaitOpened$1;
                        str10 = str11;
                        str7 = str12;
                    } else {
                        appOpening$awaitOpened$3 = appOpening$awaitOpened$1;
                        str10 = str8;
                    }
                    str18 = ScreenReader.INSTANCE.topPackage(this.screen.windows$app_release());
                    if (str18 != null) {
                        str18 = null;
                    } else {
                        str18 = null;
                    }
                    AndroidScreen androidScreen4 = this.screen;
                    appOpening$awaitOpened$3.L$0 = str18;
                    appOpening$awaitOpened$3.L$1 = null;
                    appOpening$awaitOpened$3.L$2 = null;
                    appOpening$awaitOpened$3.L$3 = null;
                    appOpening$awaitOpened$3.label = 8;
                    objOk$app_release$default2 = AndroidScreen.ok$app_release$default(androidScreen4, null, null, null, str10, false, null, null, appOpening$awaitOpened$3, 119, null);
                    if (objOk$app_release$default2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str19 = str18;
                    objOk$app_release$default3 = objOk$app_release$default2;
                    ok = (ActionResult.Ok) objOk$app_release$default3;
                    if (str19 != null) {
                        return ok.copy((32237 & 1) != 0 ? ok.changed : null, (32237 & 2) != 0 ? ok.appSwitched : null, (32237 & 4) != 0 ? ok.relocated : false, (32237 & 8) != 0 ? ok.relocatedTo : null, (32237 & 16) != 0 ? ok.switchedByTarget : false, (32237 & 32) != 0 ? ok.verification : null, (32237 & 64) != 0 ? ok.hint : null, (32237 & 128) != 0 ? ok.secret : false, (32237 & 256) != 0 ? ok.settled : null, (32237 & 512) != 0 ? ok.coveredBy : str19, (32237 & 1024) != 0 ? ok.chooser : null, (32237 & 2048) != 0 ? ok.opened : null, (32237 & 4096) != 0 ? ok.inProfile : null, (32237 & 8192) != 0 ? ok.profileUser : null, (32237 & 16384) != 0 ? ok.requestedUser : null);
                    }
                    return ok;
                }
                num3 = num2;
                androidScreen = this.screen;
                appOpening$awaitOpened$2.L$0 = str4;
                appOpening$awaitOpened$2.L$1 = str5;
                appOpening$awaitOpened$2.L$2 = str6;
                appOpening$awaitOpened$2.L$3 = num3;
                appOpening$awaitOpened$2.Z$0 = z2;
                appOpening$awaitOpened$2.J$0 = j3;
                appOpening$awaitOpened$2.J$1 = j2;
                appOpening$awaitOpened$2.label = 2;
                if (androidScreen.waitStable(2000L, appOpening$awaitOpened$2) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str7 = str4;
                num4 = num3;
                j4 = j3;
                j5 = j2;
                str8 = str6;
                appOpening$awaitOpened$1 = appOpening$awaitOpened$2;
                str9 = str5;
                zAwaitOpened$launched = awaitOpened$launched(this, str7, num4);
                if (zAwaitOpened$launched) {
                    i = this.screen.getShell().topTaskId(this.screen.getDisplayId$app_release());
                } else {
                    i = -1;
                }
                MutableStateFlow<AndroidScreen.TargetApp> mutableStateFlow2 = this.screen.get_target$app_release();
                j6 = j4;
                if (i >= 0) {
                    iIntValue = this.screen.userOf$app_release(i);
                } else if (num4 != null) {
                    iIntValue = num4.intValue();
                } else {
                    iIntValue = -1;
                }
                mutableStateFlow2.setValue(new AndroidScreen.TargetApp(str7, i, iIntValue));
                if (!zAwaitOpened$launched && num4 != null) {
                    if (chooserTargets$app_release(str7, str9) != null) {
                        int iIntValue4 = num4.intValue();
                        appOpening$awaitOpened$1.L$0 = str9;
                        appOpening$awaitOpened$1.L$1 = null;
                        appOpening$awaitOpened$1.L$2 = null;
                        appOpening$awaitOpened$1.L$3 = null;
                        appOpening$awaitOpened$1.J$0 = j5;
                        appOpening$awaitOpened$1.label = 3;
                        objOk$app_release$default3 = resolveCopyChooser$app_release(str7, iIntValue4, str9, str8, appOpening$awaitOpened$1);
                        if (objOk$app_release$default3 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str17 = str9;
                        j7 = j5;
                        if (((ActionResult) objOk$app_release$default3) instanceof ActionResult.Failed) {
                            awaitOpened$clearGuardIfUnchanged(this, str17, j7);
                        }
                        return objOk$app_release$default3;
                    }
                    if (Intrinsics.areEqual(this.screen.foregroundTaskPackage$app_release(), str7)) {
                        int iIntValue5 = num4.intValue();
                        AndroidScreen androidScreen5 = this.screen;
                        try {
                            Result.Companion companion2 = Result.INSTANCE;
                            AppOpening appOpening2 = this;
                            objM9749constructorimpl = Result.m9749constructorimpl(Boxing.boxInt(this.screen.getShell().topTaskId(this.screen.getDisplayId$app_release())));
                            break;
                        } catch (Throwable th) {
                            Result.Companion companion3 = Result.INSTANCE;
                            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                        }
                        numBoxInt = Boxing.boxInt(-1);
                        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                            objM9749constructorimpl = numBoxInt;
                        }
                        ActionResult.Failed failedCopyNotOpened$app_release2 = copyNotOpened$app_release(iIntValue5, Boxing.boxInt(androidScreen5.userOf$app_release(((Number) objM9749constructorimpl).intValue())));
                        awaitOpened$clearGuardIfUnchanged(this, str9, j5);
                        return failedCopyNotOpened$app_release2;
                    }
                }
                if (zAwaitOpened$launched && (launchChoiceChooserOf$app_release = this.screen.chooserOf$app_release(str7, str9)) != null) {
                    if (this.screen.getProfiles$app_release() == null) {
                        AndroidScreen androidScreen6 = this.screen;
                        appOpening$awaitOpened$1.L$0 = str7;
                        appOpening$awaitOpened$1.L$1 = str9;
                        appOpening$awaitOpened$1.L$2 = launchChoiceChooserOf$app_release;
                        appOpening$awaitOpened$1.L$3 = null;
                        appOpening$awaitOpened$1.label = 4;
                        if (androidScreen6.otherProfiles(appOpening$awaitOpened$1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        launchChoice = launchChoiceChooserOf$app_release;
                        str16 = str7;
                        appOpening$awaitOpened$4 = appOpening$awaitOpened$1;
                        str15 = str16;
                        launchChoiceChooserOf$app_release = launchChoice;
                    } else {
                        str15 = str7;
                        appOpening$awaitOpened$4 = appOpening$awaitOpened$1;
                    }
                    launchChoiceChooserOf$app_release2 = this.screen.chooserOf$app_release(str15, str9);
                    if (launchChoiceChooserOf$app_release2 == null) {
                        launchChoiceChooserOf$app_release2 = launchChoiceChooserOf$app_release;
                    }
                    this.screen.setChooserPackage$app_release(launchChoiceChooserOf$app_release2.getPackageName());
                    AndroidScreen androidScreen7 = this.screen;
                    appOpening$awaitOpened$4.L$0 = launchChoiceChooserOf$app_release2;
                    appOpening$awaitOpened$4.L$1 = null;
                    appOpening$awaitOpened$4.L$2 = null;
                    appOpening$awaitOpened$4.L$3 = null;
                    appOpening$awaitOpened$4.label = 5;
                    objOk$app_release$default = AndroidScreen.ok$app_release$default(androidScreen7, null, null, null, null, false, null, null, appOpening$awaitOpened$4, 127, null);
                    if (objOk$app_release$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    launchChoice2 = launchChoiceChooserOf$app_release2;
                    objOk$app_release$default3 = objOk$app_release$default;
                    ActionResult.Ok ok2 = (ActionResult.Ok) objOk$app_release$default3;
                    return ok2.copy((32237 & 1) != 0 ? ok2.changed : null, (32237 & 2) != 0 ? ok2.appSwitched : null, (32237 & 4) != 0 ? ok2.relocated : false, (32237 & 8) != 0 ? ok2.relocatedTo : null, (32237 & 16) != 0 ? ok2.switchedByTarget : false, (32237 & 32) != 0 ? ok2.verification : null, (32237 & 64) != 0 ? ok2.hint : null, (32237 & 128) != 0 ? ok2.secret : false, (32237 & 256) != 0 ? ok2.settled : null, (32237 & 512) != 0 ? ok2.coveredBy : null, (32237 & 1024) != 0 ? ok2.chooser : launchChoice2, (32237 & 2048) != 0 ? ok2.opened : null, (32237 & 4096) != 0 ? ok2.inProfile : null, (32237 & 8192) != 0 ? ok2.profileUser : null, (32237 & 16384) != 0 ? ok2.requestedUser : null);
                }
                if (zAwaitOpened$launched && (strAwaitOpened$picker = awaitOpened$picker(z2, this, str7, str9)) != null) {
                    this.screen.setChooserPackage$app_release(strAwaitOpened$picker);
                    AndroidScreen androidScreen8 = this.screen;
                    appOpening$awaitOpened$1.L$0 = null;
                    appOpening$awaitOpened$1.L$1 = null;
                    appOpening$awaitOpened$1.L$2 = null;
                    appOpening$awaitOpened$1.L$3 = null;
                    appOpening$awaitOpened$1.label = 6;
                    objOk$app_release$default3 = AndroidScreen.ok$app_release$default(androidScreen8, null, null, null, AndroidScreen.HINT_SHARE_PICKER, false, null, null, appOpening$awaitOpened$1, 119, null);
                    if (objOk$app_release$default3 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    ActionResult.Ok ok3 = (ActionResult.Ok) objOk$app_release$default3;
                    return ok3.copy((32237 & 1) != 0 ? ok3.changed : null, (32237 & 2) != 0 ? ok3.appSwitched : null, (32237 & 4) != 0 ? ok3.relocated : false, (32237 & 8) != 0 ? ok3.relocatedTo : null, (32237 & 16) != 0 ? ok3.switchedByTarget : false, (32237 & 32) != 0 ? ok3.verification : null, (32237 & 64) != 0 ? ok3.hint : null, (32237 & 128) != 0 ? ok3.secret : false, (32237 & 256) != 0 ? ok3.settled : null, (32237 & 512) != 0 ? ok3.coveredBy : null, (32237 & 1024) != 0 ? ok3.chooser : null, (32237 & 2048) != 0 ? ok3.opened : null, (32237 & 4096) != 0 ? ok3.inProfile : null, (32237 & 8192) != 0 ? ok3.profileUser : null, (32237 & 16384) != 0 ? ok3.requestedUser : null);
                }
                if (!zAwaitOpened$launched) {
                    awaitOpened$clearGuardIfUnchanged(this, str9, j5);
                    strForegroundTaskPackage$app_release = this.screen.foregroundTaskPackage$app_release();
                    if (strForegroundTaskPackage$app_release == null) {
                        strForegroundTaskPackage$app_release = ScreenReader.INSTANCE.topPackage(this.screen.windows$app_release());
                    }
                    if (num4 == null && Intrinsics.areEqual(strForegroundTaskPackage$app_release, str7)) {
                        str13 = " (a different copy of the app)";
                    } else {
                        str13 = "";
                    }
                    if (strForegroundTaskPackage$app_release != null || (str14 = "In the foreground now: " + strForegroundTaskPackage$app_release + str13 + ".") == null) {
                        str14 = "Nothing came to the foreground.";
                    }
                    return new ActionResult.Failed("app_not_in_front", str14);
                }
                if (j6 > 0) {
                    androidScreen2 = this.screen;
                    appOpening$awaitOpened$1.L$0 = str7;
                    appOpening$awaitOpened$1.L$1 = str8;
                    appOpening$awaitOpened$1.L$2 = null;
                    appOpening$awaitOpened$1.L$3 = null;
                    appOpening$awaitOpened$1.label = 7;
                    if (androidScreen2.awaitFrameAfter$app_release(j6, appOpening$awaitOpened$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str11 = str8;
                    str12 = str7;
                    appOpening$awaitOpened$3 = appOpening$awaitOpened$1;
                    str10 = str11;
                    str7 = str12;
                } else {
                    appOpening$awaitOpened$3 = appOpening$awaitOpened$1;
                    str10 = str8;
                }
                str18 = ScreenReader.INSTANCE.topPackage(this.screen.windows$app_release());
                if (str18 != null || Intrinsics.areEqual(str18, str7)) {
                    str18 = null;
                }
                AndroidScreen androidScreen9 = this.screen;
                appOpening$awaitOpened$3.L$0 = str18;
                appOpening$awaitOpened$3.L$1 = null;
                appOpening$awaitOpened$3.L$2 = null;
                appOpening$awaitOpened$3.L$3 = null;
                appOpening$awaitOpened$3.label = 8;
                objOk$app_release$default2 = AndroidScreen.ok$app_release$default(androidScreen9, null, null, null, str10, false, null, null, appOpening$awaitOpened$3, 119, null);
                if (objOk$app_release$default2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str19 = str18;
                objOk$app_release$default3 = objOk$app_release$default2;
                ok = (ActionResult.Ok) objOk$app_release$default3;
                if (str19 != null) {
                    return ok.copy((32237 & 1) != 0 ? ok.changed : null, (32237 & 2) != 0 ? ok.appSwitched : null, (32237 & 4) != 0 ? ok.relocated : false, (32237 & 8) != 0 ? ok.relocatedTo : null, (32237 & 16) != 0 ? ok.switchedByTarget : false, (32237 & 32) != 0 ? ok.verification : null, (32237 & 64) != 0 ? ok.hint : null, (32237 & 128) != 0 ? ok.secret : false, (32237 & 256) != 0 ? ok.settled : null, (32237 & 512) != 0 ? ok.coveredBy : str19, (32237 & 1024) != 0 ? ok.chooser : null, (32237 & 2048) != 0 ? ok.opened : null, (32237 & 4096) != 0 ? ok.inProfile : null, (32237 & 8192) != 0 ? ok.profileUser : null, (32237 & 16384) != 0 ? ok.requestedUser : null);
                }
                return ok;
            case 1:
                long j8 = appOpening$awaitOpened$1.J$2;
                long j9 = appOpening$awaitOpened$1.J$1;
                long j10 = appOpening$awaitOpened$1.J$0;
                z2 = appOpening$awaitOpened$1.Z$0;
                Integer num6 = (Integer) appOpening$awaitOpened$1.L$3;
                String str20 = (String) appOpening$awaitOpened$1.L$2;
                String str21 = (String) appOpening$awaitOpened$1.L$1;
                str4 = (String) appOpening$awaitOpened$1.L$0;
                ResultKt.throwOnFailure(objOk$app_release$default3);
                str5 = str21;
                appOpening$awaitOpened$2 = appOpening$awaitOpened$1;
                str6 = str20;
                num2 = num6;
                j3 = j10;
                jUptimeMillis = j8;
                j2 = j9;
                if (awaitOpened$launched(this, str4, num2)) {
                    break;
                }
                num3 = num2;
                androidScreen = this.screen;
                appOpening$awaitOpened$2.L$0 = str4;
                appOpening$awaitOpened$2.L$1 = str5;
                appOpening$awaitOpened$2.L$2 = str6;
                appOpening$awaitOpened$2.L$3 = num3;
                appOpening$awaitOpened$2.Z$0 = z2;
                appOpening$awaitOpened$2.J$0 = j3;
                appOpening$awaitOpened$2.J$1 = j2;
                appOpening$awaitOpened$2.label = 2;
                if (androidScreen.waitStable(2000L, appOpening$awaitOpened$2) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str7 = str4;
                num4 = num3;
                j4 = j3;
                j5 = j2;
                str8 = str6;
                appOpening$awaitOpened$1 = appOpening$awaitOpened$2;
                str9 = str5;
                zAwaitOpened$launched = awaitOpened$launched(this, str7, num4);
                if (zAwaitOpened$launched) {
                    i = this.screen.getShell().topTaskId(this.screen.getDisplayId$app_release());
                } else {
                    i = -1;
                }
                MutableStateFlow<AndroidScreen.TargetApp> mutableStateFlow3 = this.screen.get_target$app_release();
                j6 = j4;
                if (i >= 0) {
                    iIntValue = this.screen.userOf$app_release(i);
                } else if (num4 != null) {
                    iIntValue = num4.intValue();
                } else {
                    iIntValue = -1;
                }
                mutableStateFlow3.setValue(new AndroidScreen.TargetApp(str7, i, iIntValue));
                if (!zAwaitOpened$launched) {
                    if (chooserTargets$app_release(str7, str9) != null) {
                        int iIntValue6 = num4.intValue();
                        appOpening$awaitOpened$1.L$0 = str9;
                        appOpening$awaitOpened$1.L$1 = null;
                        appOpening$awaitOpened$1.L$2 = null;
                        appOpening$awaitOpened$1.L$3 = null;
                        appOpening$awaitOpened$1.J$0 = j5;
                        appOpening$awaitOpened$1.label = 3;
                        objOk$app_release$default3 = resolveCopyChooser$app_release(str7, iIntValue6, str9, str8, appOpening$awaitOpened$1);
                        if (objOk$app_release$default3 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str17 = str9;
                        j7 = j5;
                        if (((ActionResult) objOk$app_release$default3) instanceof ActionResult.Failed) {
                            awaitOpened$clearGuardIfUnchanged(this, str17, j7);
                        }
                        return objOk$app_release$default3;
                    }
                    if (Intrinsics.areEqual(this.screen.foregroundTaskPackage$app_release(), str7)) {
                        int iIntValue7 = num4.intValue();
                        AndroidScreen androidScreen10 = this.screen;
                        Result.Companion companion4 = Result.INSTANCE;
                        AppOpening appOpening3 = this;
                        objM9749constructorimpl = Result.m9749constructorimpl(Boxing.boxInt(this.screen.getShell().topTaskId(this.screen.getDisplayId$app_release())));
                        numBoxInt = Boxing.boxInt(-1);
                        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                            objM9749constructorimpl = numBoxInt;
                        }
                        ActionResult.Failed failedCopyNotOpened$app_release3 = copyNotOpened$app_release(iIntValue7, Boxing.boxInt(androidScreen10.userOf$app_release(((Number) objM9749constructorimpl).intValue())));
                        awaitOpened$clearGuardIfUnchanged(this, str9, j5);
                        return failedCopyNotOpened$app_release3;
                    }
                }
                if (zAwaitOpened$launched) {
                    break;
                }
                if (zAwaitOpened$launched) {
                    break;
                }
                if (!zAwaitOpened$launched) {
                    awaitOpened$clearGuardIfUnchanged(this, str9, j5);
                    strForegroundTaskPackage$app_release = this.screen.foregroundTaskPackage$app_release();
                    if (strForegroundTaskPackage$app_release == null) {
                        strForegroundTaskPackage$app_release = ScreenReader.INSTANCE.topPackage(this.screen.windows$app_release());
                    }
                    if (num4 == null) {
                        str13 = "";
                    } else {
                        str13 = "";
                    }
                    if (strForegroundTaskPackage$app_release != null) {
                        str14 = "Nothing came to the foreground.";
                    } else {
                        str14 = "Nothing came to the foreground.";
                    }
                    return new ActionResult.Failed("app_not_in_front", str14);
                }
                if (j6 > 0) {
                    androidScreen2 = this.screen;
                    appOpening$awaitOpened$1.L$0 = str7;
                    appOpening$awaitOpened$1.L$1 = str8;
                    appOpening$awaitOpened$1.L$2 = null;
                    appOpening$awaitOpened$1.L$3 = null;
                    appOpening$awaitOpened$1.label = 7;
                    if (androidScreen2.awaitFrameAfter$app_release(j6, appOpening$awaitOpened$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str11 = str8;
                    str12 = str7;
                    appOpening$awaitOpened$3 = appOpening$awaitOpened$1;
                    str10 = str11;
                    str7 = str12;
                } else {
                    appOpening$awaitOpened$3 = appOpening$awaitOpened$1;
                    str10 = str8;
                }
                str18 = ScreenReader.INSTANCE.topPackage(this.screen.windows$app_release());
                if (str18 != null) {
                    str18 = null;
                } else {
                    str18 = null;
                }
                AndroidScreen androidScreen11 = this.screen;
                appOpening$awaitOpened$3.L$0 = str18;
                appOpening$awaitOpened$3.L$1 = null;
                appOpening$awaitOpened$3.L$2 = null;
                appOpening$awaitOpened$3.L$3 = null;
                appOpening$awaitOpened$3.label = 8;
                objOk$app_release$default2 = AndroidScreen.ok$app_release$default(androidScreen11, null, null, null, str10, false, null, null, appOpening$awaitOpened$3, 119, null);
                if (objOk$app_release$default2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str19 = str18;
                objOk$app_release$default3 = objOk$app_release$default2;
                ok = (ActionResult.Ok) objOk$app_release$default3;
                if (str19 != null) {
                    return ok.copy((32237 & 1) != 0 ? ok.changed : null, (32237 & 2) != 0 ? ok.appSwitched : null, (32237 & 4) != 0 ? ok.relocated : false, (32237 & 8) != 0 ? ok.relocatedTo : null, (32237 & 16) != 0 ? ok.switchedByTarget : false, (32237 & 32) != 0 ? ok.verification : null, (32237 & 64) != 0 ? ok.hint : null, (32237 & 128) != 0 ? ok.secret : false, (32237 & 256) != 0 ? ok.settled : null, (32237 & 512) != 0 ? ok.coveredBy : str19, (32237 & 1024) != 0 ? ok.chooser : null, (32237 & 2048) != 0 ? ok.opened : null, (32237 & 4096) != 0 ? ok.inProfile : null, (32237 & 8192) != 0 ? ok.profileUser : null, (32237 & 16384) != 0 ? ok.requestedUser : null);
                }
                return ok;
            case 2:
                j5 = appOpening$awaitOpened$1.J$1;
                j4 = appOpening$awaitOpened$1.J$0;
                z2 = appOpening$awaitOpened$1.Z$0;
                num4 = (Integer) appOpening$awaitOpened$1.L$3;
                str8 = (String) appOpening$awaitOpened$1.L$2;
                String str22 = (String) appOpening$awaitOpened$1.L$1;
                str7 = (String) appOpening$awaitOpened$1.L$0;
                ResultKt.throwOnFailure(objOk$app_release$default3);
                str9 = str22;
                zAwaitOpened$launched = awaitOpened$launched(this, str7, num4);
                if (zAwaitOpened$launched) {
                    i = this.screen.getShell().topTaskId(this.screen.getDisplayId$app_release());
                } else {
                    i = -1;
                }
                MutableStateFlow<AndroidScreen.TargetApp> mutableStateFlow4 = this.screen.get_target$app_release();
                j6 = j4;
                if (i >= 0) {
                    iIntValue = this.screen.userOf$app_release(i);
                } else if (num4 != null) {
                    iIntValue = num4.intValue();
                } else {
                    iIntValue = -1;
                }
                mutableStateFlow4.setValue(new AndroidScreen.TargetApp(str7, i, iIntValue));
                if (!zAwaitOpened$launched) {
                    if (chooserTargets$app_release(str7, str9) != null) {
                        int iIntValue8 = num4.intValue();
                        appOpening$awaitOpened$1.L$0 = str9;
                        appOpening$awaitOpened$1.L$1 = null;
                        appOpening$awaitOpened$1.L$2 = null;
                        appOpening$awaitOpened$1.L$3 = null;
                        appOpening$awaitOpened$1.J$0 = j5;
                        appOpening$awaitOpened$1.label = 3;
                        objOk$app_release$default3 = resolveCopyChooser$app_release(str7, iIntValue8, str9, str8, appOpening$awaitOpened$1);
                        if (objOk$app_release$default3 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str17 = str9;
                        j7 = j5;
                        if (((ActionResult) objOk$app_release$default3) instanceof ActionResult.Failed) {
                            awaitOpened$clearGuardIfUnchanged(this, str17, j7);
                        }
                        return objOk$app_release$default3;
                    }
                    if (Intrinsics.areEqual(this.screen.foregroundTaskPackage$app_release(), str7)) {
                        int iIntValue9 = num4.intValue();
                        AndroidScreen androidScreen12 = this.screen;
                        Result.Companion companion5 = Result.INSTANCE;
                        AppOpening appOpening4 = this;
                        objM9749constructorimpl = Result.m9749constructorimpl(Boxing.boxInt(this.screen.getShell().topTaskId(this.screen.getDisplayId$app_release())));
                        numBoxInt = Boxing.boxInt(-1);
                        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                            objM9749constructorimpl = numBoxInt;
                        }
                        ActionResult.Failed failedCopyNotOpened$app_release4 = copyNotOpened$app_release(iIntValue9, Boxing.boxInt(androidScreen12.userOf$app_release(((Number) objM9749constructorimpl).intValue())));
                        awaitOpened$clearGuardIfUnchanged(this, str9, j5);
                        return failedCopyNotOpened$app_release4;
                    }
                }
                if (zAwaitOpened$launched) {
                    break;
                }
                if (zAwaitOpened$launched) {
                    break;
                }
                if (!zAwaitOpened$launched) {
                    awaitOpened$clearGuardIfUnchanged(this, str9, j5);
                    strForegroundTaskPackage$app_release = this.screen.foregroundTaskPackage$app_release();
                    if (strForegroundTaskPackage$app_release == null) {
                        strForegroundTaskPackage$app_release = ScreenReader.INSTANCE.topPackage(this.screen.windows$app_release());
                    }
                    if (num4 == null) {
                        str13 = "";
                    } else {
                        str13 = "";
                    }
                    if (strForegroundTaskPackage$app_release != null) {
                        str14 = "Nothing came to the foreground.";
                    } else {
                        str14 = "Nothing came to the foreground.";
                    }
                    return new ActionResult.Failed("app_not_in_front", str14);
                }
                if (j6 > 0) {
                    androidScreen2 = this.screen;
                    appOpening$awaitOpened$1.L$0 = str7;
                    appOpening$awaitOpened$1.L$1 = str8;
                    appOpening$awaitOpened$1.L$2 = null;
                    appOpening$awaitOpened$1.L$3 = null;
                    appOpening$awaitOpened$1.label = 7;
                    if (androidScreen2.awaitFrameAfter$app_release(j6, appOpening$awaitOpened$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str11 = str8;
                    str12 = str7;
                    appOpening$awaitOpened$3 = appOpening$awaitOpened$1;
                    str10 = str11;
                    str7 = str12;
                } else {
                    appOpening$awaitOpened$3 = appOpening$awaitOpened$1;
                    str10 = str8;
                }
                str18 = ScreenReader.INSTANCE.topPackage(this.screen.windows$app_release());
                if (str18 != null) {
                    str18 = null;
                } else {
                    str18 = null;
                }
                AndroidScreen androidScreen13 = this.screen;
                appOpening$awaitOpened$3.L$0 = str18;
                appOpening$awaitOpened$3.L$1 = null;
                appOpening$awaitOpened$3.L$2 = null;
                appOpening$awaitOpened$3.L$3 = null;
                appOpening$awaitOpened$3.label = 8;
                objOk$app_release$default2 = AndroidScreen.ok$app_release$default(androidScreen13, null, null, null, str10, false, null, null, appOpening$awaitOpened$3, 119, null);
                if (objOk$app_release$default2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str19 = str18;
                objOk$app_release$default3 = objOk$app_release$default2;
                ok = (ActionResult.Ok) objOk$app_release$default3;
                if (str19 != null) {
                    return ok.copy((32237 & 1) != 0 ? ok.changed : null, (32237 & 2) != 0 ? ok.appSwitched : null, (32237 & 4) != 0 ? ok.relocated : false, (32237 & 8) != 0 ? ok.relocatedTo : null, (32237 & 16) != 0 ? ok.switchedByTarget : false, (32237 & 32) != 0 ? ok.verification : null, (32237 & 64) != 0 ? ok.hint : null, (32237 & 128) != 0 ? ok.secret : false, (32237 & 256) != 0 ? ok.settled : null, (32237 & 512) != 0 ? ok.coveredBy : str19, (32237 & 1024) != 0 ? ok.chooser : null, (32237 & 2048) != 0 ? ok.opened : null, (32237 & 4096) != 0 ? ok.inProfile : null, (32237 & 8192) != 0 ? ok.profileUser : null, (32237 & 16384) != 0 ? ok.requestedUser : null);
                }
                return ok;
            case 3:
                j7 = appOpening$awaitOpened$1.J$0;
                str17 = (String) appOpening$awaitOpened$1.L$0;
                ResultKt.throwOnFailure(objOk$app_release$default3);
                if (((ActionResult) objOk$app_release$default3) instanceof ActionResult.Failed) {
                    awaitOpened$clearGuardIfUnchanged(this, str17, j7);
                }
                return objOk$app_release$default3;
            case 4:
                launchChoice = (LaunchChoice) appOpening$awaitOpened$1.L$2;
                str9 = (String) appOpening$awaitOpened$1.L$1;
                str16 = (String) appOpening$awaitOpened$1.L$0;
                ResultKt.throwOnFailure(objOk$app_release$default3);
                appOpening$awaitOpened$4 = appOpening$awaitOpened$1;
                str15 = str16;
                launchChoiceChooserOf$app_release = launchChoice;
                launchChoiceChooserOf$app_release2 = this.screen.chooserOf$app_release(str15, str9);
                if (launchChoiceChooserOf$app_release2 == null) {
                    launchChoiceChooserOf$app_release2 = launchChoiceChooserOf$app_release;
                }
                this.screen.setChooserPackage$app_release(launchChoiceChooserOf$app_release2.getPackageName());
                AndroidScreen androidScreen14 = this.screen;
                appOpening$awaitOpened$4.L$0 = launchChoiceChooserOf$app_release2;
                appOpening$awaitOpened$4.L$1 = null;
                appOpening$awaitOpened$4.L$2 = null;
                appOpening$awaitOpened$4.L$3 = null;
                appOpening$awaitOpened$4.label = 5;
                objOk$app_release$default = AndroidScreen.ok$app_release$default(androidScreen14, null, null, null, null, false, null, null, appOpening$awaitOpened$4, 127, null);
                if (objOk$app_release$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                launchChoice2 = launchChoiceChooserOf$app_release2;
                objOk$app_release$default3 = objOk$app_release$default;
                ActionResult.Ok ok4 = (ActionResult.Ok) objOk$app_release$default3;
                return ok4.copy((32237 & 1) != 0 ? ok4.changed : null, (32237 & 2) != 0 ? ok4.appSwitched : null, (32237 & 4) != 0 ? ok4.relocated : false, (32237 & 8) != 0 ? ok4.relocatedTo : null, (32237 & 16) != 0 ? ok4.switchedByTarget : false, (32237 & 32) != 0 ? ok4.verification : null, (32237 & 64) != 0 ? ok4.hint : null, (32237 & 128) != 0 ? ok4.secret : false, (32237 & 256) != 0 ? ok4.settled : null, (32237 & 512) != 0 ? ok4.coveredBy : null, (32237 & 1024) != 0 ? ok4.chooser : launchChoice2, (32237 & 2048) != 0 ? ok4.opened : null, (32237 & 4096) != 0 ? ok4.inProfile : null, (32237 & 8192) != 0 ? ok4.profileUser : null, (32237 & 16384) != 0 ? ok4.requestedUser : null);
            case 5:
                LaunchChoice launchChoice3 = (LaunchChoice) appOpening$awaitOpened$1.L$0;
                ResultKt.throwOnFailure(objOk$app_release$default3);
                launchChoice2 = launchChoice3;
                ActionResult.Ok ok5 = (ActionResult.Ok) objOk$app_release$default3;
                return ok5.copy((32237 & 1) != 0 ? ok5.changed : null, (32237 & 2) != 0 ? ok5.appSwitched : null, (32237 & 4) != 0 ? ok5.relocated : false, (32237 & 8) != 0 ? ok5.relocatedTo : null, (32237 & 16) != 0 ? ok5.switchedByTarget : false, (32237 & 32) != 0 ? ok5.verification : null, (32237 & 64) != 0 ? ok5.hint : null, (32237 & 128) != 0 ? ok5.secret : false, (32237 & 256) != 0 ? ok5.settled : null, (32237 & 512) != 0 ? ok5.coveredBy : null, (32237 & 1024) != 0 ? ok5.chooser : launchChoice2, (32237 & 2048) != 0 ? ok5.opened : null, (32237 & 4096) != 0 ? ok5.inProfile : null, (32237 & 8192) != 0 ? ok5.profileUser : null, (32237 & 16384) != 0 ? ok5.requestedUser : null);
            case 6:
                ResultKt.throwOnFailure(objOk$app_release$default3);
                ActionResult.Ok ok6 = (ActionResult.Ok) objOk$app_release$default3;
                return ok6.copy((32237 & 1) != 0 ? ok6.changed : null, (32237 & 2) != 0 ? ok6.appSwitched : null, (32237 & 4) != 0 ? ok6.relocated : false, (32237 & 8) != 0 ? ok6.relocatedTo : null, (32237 & 16) != 0 ? ok6.switchedByTarget : false, (32237 & 32) != 0 ? ok6.verification : null, (32237 & 64) != 0 ? ok6.hint : null, (32237 & 128) != 0 ? ok6.secret : false, (32237 & 256) != 0 ? ok6.settled : null, (32237 & 512) != 0 ? ok6.coveredBy : null, (32237 & 1024) != 0 ? ok6.chooser : null, (32237 & 2048) != 0 ? ok6.opened : null, (32237 & 4096) != 0 ? ok6.inProfile : null, (32237 & 8192) != 0 ? ok6.profileUser : null, (32237 & 16384) != 0 ? ok6.requestedUser : null);
            case 7:
                str11 = (String) appOpening$awaitOpened$1.L$1;
                str12 = (String) appOpening$awaitOpened$1.L$0;
                ResultKt.throwOnFailure(objOk$app_release$default3);
                appOpening$awaitOpened$3 = appOpening$awaitOpened$1;
                str10 = str11;
                str7 = str12;
                str18 = ScreenReader.INSTANCE.topPackage(this.screen.windows$app_release());
                if (str18 != null) {
                    str18 = null;
                } else {
                    str18 = null;
                }
                AndroidScreen androidScreen15 = this.screen;
                appOpening$awaitOpened$3.L$0 = str18;
                appOpening$awaitOpened$3.L$1 = null;
                appOpening$awaitOpened$3.L$2 = null;
                appOpening$awaitOpened$3.L$3 = null;
                appOpening$awaitOpened$3.label = 8;
                objOk$app_release$default2 = AndroidScreen.ok$app_release$default(androidScreen15, null, null, null, str10, false, null, null, appOpening$awaitOpened$3, 119, null);
                if (objOk$app_release$default2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str19 = str18;
                objOk$app_release$default3 = objOk$app_release$default2;
                ok = (ActionResult.Ok) objOk$app_release$default3;
                if (str19 != null) {
                    return ok.copy((32237 & 1) != 0 ? ok.changed : null, (32237 & 2) != 0 ? ok.appSwitched : null, (32237 & 4) != 0 ? ok.relocated : false, (32237 & 8) != 0 ? ok.relocatedTo : null, (32237 & 16) != 0 ? ok.switchedByTarget : false, (32237 & 32) != 0 ? ok.verification : null, (32237 & 64) != 0 ? ok.hint : null, (32237 & 128) != 0 ? ok.secret : false, (32237 & 256) != 0 ? ok.settled : null, (32237 & 512) != 0 ? ok.coveredBy : str19, (32237 & 1024) != 0 ? ok.chooser : null, (32237 & 2048) != 0 ? ok.opened : null, (32237 & 4096) != 0 ? ok.inProfile : null, (32237 & 8192) != 0 ? ok.profileUser : null, (32237 & 16384) != 0 ? ok.requestedUser : null);
                }
                return ok;
            case 8:
                String str23 = (String) appOpening$awaitOpened$1.L$0;
                ResultKt.throwOnFailure(objOk$app_release$default3);
                str19 = str23;
                ok = (ActionResult.Ok) objOk$app_release$default3;
                if (str19 != null) {
                    return ok.copy((32237 & 1) != 0 ? ok.changed : null, (32237 & 2) != 0 ? ok.appSwitched : null, (32237 & 4) != 0 ? ok.relocated : false, (32237 & 8) != 0 ? ok.relocatedTo : null, (32237 & 16) != 0 ? ok.switchedByTarget : false, (32237 & 32) != 0 ? ok.verification : null, (32237 & 64) != 0 ? ok.hint : null, (32237 & 128) != 0 ? ok.secret : false, (32237 & 256) != 0 ? ok.settled : null, (32237 & 512) != 0 ? ok.coveredBy : str19, (32237 & 1024) != 0 ? ok.chooser : null, (32237 & 2048) != 0 ? ok.opened : null, (32237 & 4096) != 0 ? ok.inProfile : null, (32237 & 8192) != 0 ? ok.profileUser : null, (32237 & 16384) != 0 ? ok.requestedUser : null);
                }
                return ok;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private static final void awaitOpened$clearGuardIfUnchanged(AppOpening appOpening, String str, long j) {
        String strForegroundTaskPackage$app_release = appOpening.screen.foregroundTaskPackage$app_release();
        if (strForegroundTaskPackage$app_release == null) {
            strForegroundTaskPackage$app_release = ScreenReader.INSTANCE.topPackage(appOpening.screen.windows$app_release());
        }
        if (Intrinsics.areEqual(strForegroundTaskPackage$app_release, str) && appOpening.screen.treeHash$app_release() == j) {
            appOpening.screen.setFrameGuardSince$app_release(null);
        }
    }

    private static final boolean awaitOpened$launched(AppOpening appOpening, String str, Integer num) {
        Object objM9749constructorimpl;
        String strForegroundTaskPackage$app_release = appOpening.screen.foregroundTaskPackage$app_release();
        if (strForegroundTaskPackage$app_release == null) {
            strForegroundTaskPackage$app_release = ScreenReader.INSTANCE.topPackage(appOpening.screen.windows$app_release());
        }
        if (!Intrinsics.areEqual(strForegroundTaskPackage$app_release, str)) {
            return false;
        }
        if (num != null) {
            AndroidScreen androidScreen = appOpening.screen;
            try {
                Result.Companion companion = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(Integer.valueOf(appOpening.screen.getShell().topTaskId(appOpening.screen.getDisplayId$app_release())));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = -1;
            }
            int iUserOf$app_release = androidScreen.userOf$app_release(((Number) objM9749constructorimpl).intValue());
            if (!(iUserOf$app_release < 0 || iUserOf$app_release == num.intValue())) {
                return false;
            }
        }
        return true;
    }

    private static final String awaitOpened$picker(boolean z, AppOpening appOpening, String str, String str2) {
        if (z) {
            return appOpening.screen.systemPickerOf$app_release(str, str2);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0167  */
    /* JADX WARN: Code duplicated, block: B:34:0x0170  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:73:0x02b7 -> B:74:0x02c5). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:88:0x031c -> B:89:0x0326). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:36:0x018c
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public final java.lang.Object resolveCopyChooser$app_release(java.lang.String r23, int r24, java.lang.String r25, java.lang.String r26, kotlin.coroutines.Continuation<? super com.wangzan101.mika.core.screen.uistate.ActionResult> r27) {
        /*
            Method dump skipped, instruction units count: 850
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.cap.phone.a11y.AppOpening.resolveCopyChooser$app_release(java.lang.String, int, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private static final int resolveCopyChooser$topTask(AppOpening appOpening) {
        Object objM9749constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(Integer.valueOf(appOpening.screen.getShell().topTaskId(appOpening.screen.getDisplayId$app_release())));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = -1;
        }
        return ((Number) objM9749constructorimpl).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object resolveCopyChooser$opened(AppOpening appOpening, String str, int i, String str2, Continuation<? super ActionResult> continuation) {
        if (!Intrinsics.areEqual(appOpening.screen.foregroundTaskPackage$app_release(), str)) {
            return null;
        }
        int iResolveCopyChooser$topTask = resolveCopyChooser$topTask(appOpening);
        if (appOpening.screen.userOf$app_release(iResolveCopyChooser$topTask) != i) {
            return null;
        }
        appOpening.screen.get_target$app_release().setValue(new AndroidScreen.TargetApp(str, iResolveCopyChooser$topTask, i));
        return AndroidScreen.ok$app_release$default(appOpening.screen, null, null, null, str2, false, null, null, continuation, 119, null);
    }

    public final ActionResult.Failed copyNotOpened$app_release(int user, Integer shown) {
        String str;
        if (shown == null || shown.intValue() < 0) {
            str = "Nothing from the app came to the front.";
        } else {
            str = shown.intValue() == AndroidScreen.INSTANCE.getMyUser() ? "The main app opened instead (user " + shown + ")." : "The copy in user " + shown + " opened instead.";
        }
        return new ActionResult.Failed(AndroidScreen.COPY_NOT_OPENED, str + " Requested: the copy in user " + user + ".");
    }

    public final List<Pair<Integer, Integer>> chooserTargets$app_release(String packageName, String before) {
        Object next;
        AccessibilityNodeInfo root;
        CharSequence packageName2;
        String string;
        String strAppLabel$app_release;
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Iterator<T> it = ScreenReader.INSTANCE.contentWindows(this.screen.windows$app_release()).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((AccessibilityWindowInfo) next).getRoot() == null);
        AccessibilityWindowInfo accessibilityWindowInfo = (AccessibilityWindowInfo) next;
        if (accessibilityWindowInfo == null || (root = accessibilityWindowInfo.getRoot()) == null || (packageName2 = root.getPackageName()) == null || (string = packageName2.toString()) == null || Intrinsics.areEqual(string, packageName) || Intrinsics.areEqual(string, before) || !this.screen.isSystemPackage$app_release(string) || (strAppLabel$app_release = this.screen.appLabel$app_release(packageName)) == null) {
            return null;
        }
        List<NodeEntry> entries = ScreenReader.INSTANCE.read(CollectionsKt.listOf(accessibilityWindowInfo), this.screen.getScreenWidth$app_release(), this.screen.getScreenHeight$app_release()).getEntries();
        LaunchChooser launchChooser = LaunchChooser.INSTANCE;
        List<NodeEntry> list = entries;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(((NodeEntry) it2.next()).getElement());
        }
        List<Integer> listOptionIndices = launchChooser.optionIndices(strAppLabel$app_release, arrayList);
        if (listOptionIndices == null) {
            return null;
        }
        List<Integer> list2 = listOptionIndices;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it3 = list2.iterator();
        while (it3.hasNext()) {
            int iIntValue = ((Number) it3.next()).intValue();
            Rect rect = new Rect();
            entries.get(iIntValue).getNode().getBoundsInScreen(rect);
            arrayList2.add(TuplesKt.to(Integer.valueOf(rect.centerX()), Integer.valueOf(rect.centerY())));
        }
        return arrayList2;
    }
}

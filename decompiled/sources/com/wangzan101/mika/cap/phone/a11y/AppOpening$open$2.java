package com.wangzan101.mika.cap.phone.a11y;

import android.os.SystemClock;
import com.wangzan101.mika.cap.phone.display.AgentDisplay;
import com.wangzan101.mika.core.screen.uistate.ActionResult;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: AppOpening.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/screen/uistate/ActionResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.AppOpening$open$2", f = "AppOpening.kt", i = {0, 1, 1, 1, 1}, l = {57, 69, 83}, m = "invokeSuspend", n = {"before", "before", "id", "startedAt", "retryUntil"}, s = {"L$0", "L$0", "I$0", "J$0", "J$1"})
final class AppOpening$open$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ActionResult>, Object> {
    final /* synthetic */ boolean $cold;
    final /* synthetic */ String $packageName;
    final /* synthetic */ Integer $user;
    int I$0;
    long J$0;
    long J$1;
    Object L$0;
    int label;
    final /* synthetic */ AppOpening this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AppOpening$open$2(AppOpening appOpening, String str, Integer num, boolean z, Continuation<? super AppOpening$open$2> continuation) {
        super(2, continuation);
        this.this$0 = appOpening;
        this.$packageName = str;
        this.$user = num;
        this.$cold = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AppOpening$open$2(this.this$0, this.$packageName, this.$user, this.$cold, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ActionResult> continuation) {
        return ((AppOpening$open$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:37:0x010e  */
    /* JADX WARN: Code duplicated, block: B:45:0x013c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:48:0x0151 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0153 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x0155 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x0157  */
    /* JADX WARN: Code duplicated, block: B:53:0x015a  */
    /* JADX WARN: Code duplicated, block: B:55:0x015e  */
    /* JADX WARN: Code duplicated, block: B:57:0x0166  */
    /* JADX WARN: Code duplicated, block: B:59:0x016e  */
    /* JADX WARN: Code duplicated, block: B:61:0x0175  */
    /* JADX WARN: Code duplicated, block: B:63:0x017d  */
    /* JADX WARN: Code duplicated, block: B:67:0x0189  */
    /* JADX WARN: Code duplicated, block: B:75:0x019d  */
    /* JADX WARN: Code duplicated, block: B:76:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:80:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:83:0x01c1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:85:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x0129 -> B:42:0x012c). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        String str;
        Object obj2;
        String str2;
        int i;
        int iInvokeSuspend$launch;
        long j;
        long jUptimeMillis;
        String str3;
        Object objAwaitOpened$app_release$default;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        boolean z = true;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.this$0.screen.getCheckOtherTasks()) {
                if (this.this$0.onOtherDisplay$app_release(this.$packageName, this.$user)) {
                    return AndroidScreen.INSTANCE.getIN_USE_BY_OTHER();
                }
                if (!(this.$user == null ? this.this$0.screen.getReserve$app_release().invoke(this.$packageName) : this.this$0.screen.getReserveCopy$app_release().invoke(this.$packageName, this.$user)).booleanValue()) {
                    return AndroidScreen.INSTANCE.getIN_USE_BY_OTHER();
                }
            }
            if (this.this$0.screen.getHasDisplay$app_release()) {
                str = this.this$0.screen.topWindowPackage$app_release();
                if (Intrinsics.areEqual(str, this.this$0.screen.getChooserPackage())) {
                    str = null;
                }
            } else {
                str = null;
            }
            this.L$0 = str;
            this.label = 1;
            obj2 = this.this$0.screen.getDisplay$app_release().get(this);
            if (obj2 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 == 1) {
                str = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
                obj2 = obj;
            } else {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                jUptimeMillis = this.J$1;
                j = this.J$0;
                i = this.I$0;
                String str4 = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
                str2 = str4;
            }
            iInvokeSuspend$launch = invokeSuspend$launch(this.$user, this.this$0, i, this.$packageName, this.$cold);
            if (iInvokeSuspend$launch != 1 && SystemClock.uptimeMillis() < jUptimeMillis) {
                this.L$0 = str2;
                this.I$0 = i;
                this.J$0 = j;
                this.J$1 = jUptimeMillis;
                this.label = 2;
                if (DelayKt.delay(500L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                iInvokeSuspend$launch = invokeSuspend$launch(this.$user, this.this$0, i, this.$packageName, this.$cold);
                if (iInvokeSuspend$launch != 1) {
                }
                if (iInvokeSuspend$launch != 0) {
                    this.this$0.screen.getNotOpened$app_release().invoke(this.$packageName, this.$user);
                }
                if (iInvokeSuspend$launch != 0) {
                    if (iInvokeSuspend$launch == 1) {
                        return new ActionResult.Failed("app_in_use_by_user", null, 2, null);
                    }
                    if (iInvokeSuspend$launch == 2) {
                        return new ActionResult.Failed("app_not_found", null, 2, null);
                    }
                    if (iInvokeSuspend$launch != 4) {
                        if (iInvokeSuspend$launch == 7) {
                            return AndroidScreen.INSTANCE.getIN_USE_BY_OTHER();
                        }
                        if (iInvokeSuspend$launch == 8) {
                            return new ActionResult.Failed("copy_not_found", null, 2, null);
                        }
                        return new ActionResult.Failed("launch_failed", null, 2, null);
                    }
                }
                if (!this.$cold) {
                    z = false;
                }
                AppOpening appOpening = this.this$0;
                String str5 = this.$packageName;
                if (iInvokeSuspend$launch == 4) {
                    str3 = AndroidScreen.HINT_COLD_IGNORED;
                } else {
                    str3 = null;
                }
                Integer num = this.$user;
                if (!z) {
                    j = 0;
                }
                this.L$0 = null;
                this.label = 3;
                objAwaitOpened$app_release$default = AppOpening.awaitOpened$app_release$default(appOpening, str5, str2, str3, false, num, j, this, 8, null);
                if (objAwaitOpened$app_release$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objAwaitOpened$app_release$default;
            }
            if (iInvokeSuspend$launch != 0 && iInvokeSuspend$launch != 4) {
                this.this$0.screen.getNotOpened$app_release().invoke(this.$packageName, this.$user);
            }
            if (iInvokeSuspend$launch != 0) {
                if (iInvokeSuspend$launch == 1) {
                    return new ActionResult.Failed("app_in_use_by_user", null, 2, null);
                }
                if (iInvokeSuspend$launch == 2) {
                    return new ActionResult.Failed("app_not_found", null, 2, null);
                }
                if (iInvokeSuspend$launch != 4) {
                    if (iInvokeSuspend$launch == 7) {
                        return AndroidScreen.INSTANCE.getIN_USE_BY_OTHER();
                    }
                    if (iInvokeSuspend$launch == 8) {
                        return new ActionResult.Failed("copy_not_found", null, 2, null);
                    }
                    return new ActionResult.Failed("launch_failed", null, 2, null);
                }
            }
            if (!this.$cold && this.$user == null && Intrinsics.areEqual(str2, this.$packageName)) {
                z = false;
            }
            AppOpening appOpening2 = this.this$0;
            String str6 = this.$packageName;
            if (iInvokeSuspend$launch == 4) {
                str3 = AndroidScreen.HINT_COLD_IGNORED;
            } else {
                str3 = null;
            }
            Integer num2 = this.$user;
            if (!z) {
                j = 0;
            }
            this.L$0 = null;
            this.label = 3;
            objAwaitOpened$app_release$default = AppOpening.awaitOpened$app_release$default(appOpening2, str6, str2, str3, false, num2, j, this, 8, null);
            if (objAwaitOpened$app_release$default == coroutine_suspended) {
                return coroutine_suspended;
            }
            return objAwaitOpened$app_release$default;
        }
        int displayId = ((AgentDisplay) obj2).getDisplayId();
        long jNanoTime = System.nanoTime();
        this.this$0.screen.getBeforeOpen$app_release().invoke(this.$packageName, this.$user);
        str2 = str;
        i = displayId;
        iInvokeSuspend$launch = invokeSuspend$launch(this.$user, this.this$0, displayId, this.$packageName, this.$cold);
        j = jNanoTime;
        jUptimeMillis = SystemClock.uptimeMillis() + 3000;
        if (iInvokeSuspend$launch != 1) {
        }
        if (iInvokeSuspend$launch != 0) {
            this.this$0.screen.getNotOpened$app_release().invoke(this.$packageName, this.$user);
        }
        if (iInvokeSuspend$launch != 0) {
            if (iInvokeSuspend$launch == 1) {
                return new ActionResult.Failed("app_in_use_by_user", null, 2, null);
            }
            if (iInvokeSuspend$launch == 2) {
                return new ActionResult.Failed("app_not_found", null, 2, null);
            }
            if (iInvokeSuspend$launch != 4) {
                if (iInvokeSuspend$launch == 7) {
                    return AndroidScreen.INSTANCE.getIN_USE_BY_OTHER();
                }
                if (iInvokeSuspend$launch == 8) {
                    return new ActionResult.Failed("copy_not_found", null, 2, null);
                }
                return new ActionResult.Failed("launch_failed", null, 2, null);
            }
        }
        if (!this.$cold) {
            z = false;
        }
        AppOpening appOpening3 = this.this$0;
        String str7 = this.$packageName;
        if (iInvokeSuspend$launch == 4) {
            str3 = AndroidScreen.HINT_COLD_IGNORED;
        } else {
            str3 = null;
        }
        Integer num3 = this.$user;
        if (!z) {
            j = 0;
        }
        this.L$0 = null;
        this.label = 3;
        objAwaitOpened$app_release$default = AppOpening.awaitOpened$app_release$default(appOpening3, str7, str2, str3, false, num3, j, this, 8, null);
        if (objAwaitOpened$app_release$default == coroutine_suspended) {
            return coroutine_suspended;
        }
        return objAwaitOpened$app_release$default;
    }

    private static final int invokeSuspend$launch(Integer num, AppOpening appOpening, int i, String str, boolean z) {
        if (num != null) {
            return appOpening.screen.getShell().startAppInUser(i, str, num.intValue(), z);
        }
        return z ? appOpening.screen.getShell().restartApp(i, str) : appOpening.screen.getShell().startApp(i, str);
    }
}

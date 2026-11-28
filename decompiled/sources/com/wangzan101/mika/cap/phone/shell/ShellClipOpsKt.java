package com.wangzan101.mika.cap.phone.shell;

import android.app.AppOpsManager;
import android.content.ClipData;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.os.PersistableBundle;
import android.os.Process;
import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShellClipOps.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0000\u001a\f\u0010\u0005\u001a\u00020\u0006*\u00020\u0002H\u0000\u001a\u0014\u0010\u0007\u001a\u00020\b*\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0000\u001a\u0014\u0010\n\u001a\u00020\b*\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0000\u001a$\u0010\u000b\u001a\u00020\f*\u00020\u00022\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\f0\u000eH\u0080\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0010"}, d2 = {"nowState", "Lcom/wangzan101/mika/cap/phone/shell/ShellClip$Now;", "Lcom/wangzan101/mika/cap/phone/shell/ShellService;", "ours", "", "canReadClipboard", "", "suppressOverlay", "Landroid/content/ClipData;", "clip", "markSensitive", "deviceFileCall", "Landroid/os/Bundle;", "block", "Lkotlin/Function1;", "Lcom/wangzan101/mika/cap/phone/shell/DeviceFilePolicy;", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ShellClipOpsKt {

    /* JADX INFO: compiled from: ShellClipOps.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ShellClip.Read.values().length];
            try {
                iArr[ShellClip.Read.Empty.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ShellClip.Read.Unreadable.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ShellClip.Read.Has.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final ShellClip.Now nowState(ShellService shellService, String str) {
        Intrinsics.checkNotNullParameter(shellService, "<this>");
        ClipData primaryClip = shellService.getClipboard().getPrimaryClip();
        int i = WhenMappings.$EnumSwitchMapping$0[ShellClip.INSTANCE.read(primaryClip != null, shellService.getClipboard().hasPrimaryClip(), shellService.getClipboard().getPrimaryClipDescription() != null).ordinal()];
        if (i == 1) {
            return ShellClip.Now.Empty;
        }
        if (i == 2) {
            return ShellClip.Now.Unreadable;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        Intrinsics.checkNotNull(primaryClip);
        if (Intrinsics.areEqual(primaryClip.getDescription().getLabel(), "Mika") && primaryClip.getItemCount() == 1 && str != null) {
            CharSequence text = primaryClip.getItemAt(0).getText();
            if (Intrinsics.areEqual(text != null ? text.toString() : null, str)) {
                return ShellClip.Now.Ours;
            }
        }
        return ShellClip.Now.Other;
    }

    public static final boolean canReadClipboard(ShellService shellService) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(shellService, "<this>");
        try {
            Result.Companion companion = Result.INSTANCE;
            boolean z = true;
            boolean z2 = shellService.getContext().checkPermission(ShellService.READ_CLIPBOARD_IN_BACKGROUND, Process.myPid(), Process.myUid()) == 0;
            AppOpsManager appOpsManager = (AppOpsManager) shellService.getContext().getSystemService(AppOpsManager.class);
            if (!z2 || appOpsManager.unsafeCheckOpNoThrow(ShellService.OPSTR_READ_CLIPBOARD, Process.myUid(), ShellContext.SHELL_PACKAGE) != 0) {
                z = false;
            }
            objM9749constructorimpl = Result.m9749constructorimpl(Boolean.valueOf(z));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = false;
        }
        return ((Boolean) objM9749constructorimpl).booleanValue();
    }

    public static final ClipData suppressOverlay(ShellService shellService, ClipData clip) {
        Intrinsics.checkNotNullParameter(shellService, "<this>");
        Intrinsics.checkNotNullParameter(clip, "clip");
        PersistableBundle extras = clip.getDescription().getExtras();
        PersistableBundle persistableBundle = extras != null ? new PersistableBundle(extras) : new PersistableBundle();
        persistableBundle.putBoolean(ShellService.EXTRA_SUPPRESS_CLIPBOARD_OVERLAY, true);
        clip.getDescription().setExtras(persistableBundle);
        return clip;
    }

    public static final ClipData markSensitive(ShellService shellService, ClipData clip) {
        Intrinsics.checkNotNullParameter(shellService, "<this>");
        Intrinsics.checkNotNullParameter(clip, "clip");
        if (Build.VERSION.SDK_INT < 33) {
            return clip;
        }
        PersistableBundle extras = clip.getDescription().getExtras();
        PersistableBundle persistableBundle = extras != null ? new PersistableBundle(extras) : new PersistableBundle();
        persistableBundle.putBoolean(ShellService.EXTRA_IS_SENSITIVE, true);
        clip.getDescription().setExtras(persistableBundle);
        return clip;
    }

    public static final Bundle deviceFileCall(ShellService shellService, Function1<? super DeviceFilePolicy, Bundle> block) {
        Bundle bundle;
        Intrinsics.checkNotNullParameter(shellService, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            ShellService.FilePolicyState filePolicy = shellService.getFilePolicy();
            if (filePolicy == null) {
                bundle = new Bundle();
                bundle.putString(NotificationCompat.CATEGORY_STATUS, "policy_unsynced");
            } else {
                Bundle bundleInvoke = block.invoke(filePolicy.getPolicy());
                synchronized (shellService.getFilePolicyLock()) {
                    try {
                        if (shellService.getFilePolicy() != filePolicy) {
                            ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) bundleInvoke.getParcelable("fd");
                            if (parcelFileDescriptor != null) {
                                parcelFileDescriptor.close();
                            }
                            bundle = new Bundle();
                            bundle.putString(NotificationCompat.CATEGORY_STATUS, "policy_changed");
                        } else {
                            ParcelFileDescriptor parcelFileDescriptor2 = (ParcelFileDescriptor) bundleInvoke.getParcelable("fd");
                            if (parcelFileDescriptor2 != null) {
                                shellService.getReturnedCallPipes$app_release().set(CollectionsKt.listOf(parcelFileDescriptor2));
                            }
                            bundle = bundleInvoke;
                        }
                        InlineMarker.finallyStart(1);
                    } finally {
                        InlineMarker.finallyStart(1);
                        InlineMarker.finallyEnd(1);
                    }
                }
                InlineMarker.finallyEnd(1);
            }
            InlineMarker.finallyStart(1);
            Binder.restoreCallingIdentity(jClearCallingIdentity);
            return bundle;
        } catch (Throwable th) {
            InlineMarker.finallyStart(1);
            Binder.restoreCallingIdentity(jClearCallingIdentity);
            InlineMarker.finallyEnd(1);
            throw th;
        }
    }
}

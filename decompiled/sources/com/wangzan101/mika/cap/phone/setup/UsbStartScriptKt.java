package com.wangzan101.mika.cap.phone.setup;

import android.content.Context;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UsbStartScript.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000¨\u0006\u0004"}, d2 = {"ownCertPin", "", "context", "Landroid/content/Context;", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class UsbStartScriptKt {
    public static final String ownCertPin(Context context) {
        ArrayList arrayList;
        Signature[] apkContentsSigners;
        Intrinsics.checkNotNullParameter(context, "context");
        SigningInfo signingInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 134217728).signingInfo;
        if (signingInfo == null || (apkContentsSigners = signingInfo.getApkContentsSigners()) == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList(apkContentsSigners.length);
            for (Signature signature : apkContentsSigners) {
                arrayList2.add(signature.toByteArray());
            }
            arrayList = arrayList2;
        }
        String strCertPin = HelperHandoff.INSTANCE.certPin(arrayList);
        if (strCertPin != null) {
            return strCertPin;
        }
        throw new IllegalStateException("cannot read own signing certificate".toString());
    }
}

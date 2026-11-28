package com.wangzan101.mika.cap.sandbox;

import com.wangzan101.mika.R;
import com.wangzan101.mika.i18n.UiTextKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RootfsInstaller.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"label", "", "Lcom/wangzan101/mika/cap/sandbox/InstallStep;", "getLabel", "(Lcom/wangzan101/mika/cap/sandbox/InstallStep;)Ljava/lang/String;", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class RootfsInstallerKt {

    /* JADX INFO: compiled from: RootfsInstaller.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[InstallStep.values().length];
            try {
                iArr[InstallStep.Check.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InstallStep.Extract.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InstallStep.Configure.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[InstallStep.Skills.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[InstallStep.Done.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final String getLabel(InstallStep installStep) {
        Intrinsics.checkNotNullParameter(installStep, "<this>");
        int i = WhenMappings.$EnumSwitchMapping$0[installStep.ordinal()];
        if (i == 1) {
            return UiTextKt.tr(R.string.install_check, new Object[0]);
        }
        if (i == 2) {
            return UiTextKt.tr(R.string.install_extract, new Object[0]);
        }
        if (i == 3) {
            return UiTextKt.tr(R.string.install_configure, new Object[0]);
        }
        if (i == 4) {
            return UiTextKt.tr(R.string.install_skills, new Object[0]);
        }
        if (i != 5) {
            throw new NoWhenBranchMatchedException();
        }
        return UiTextKt.tr(R.string.result_completed, new Object[0]);
    }
}

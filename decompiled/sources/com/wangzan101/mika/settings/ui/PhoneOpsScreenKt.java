package com.wangzan101.mika.settings.ui;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.ButtonKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.unit.Dp;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.compose.LifecycleEffectKt;
import androidx.profileinstaller.ProfileVerifier;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.device.shell.BuiltinShellStatus;
import com.wangzan101.mika.core.device.shell.ShellTransport;
import com.wangzan101.mika.core.device.shell.ShizukuPlatformState;
import com.wangzan101.mika.settings.Prerequisites;
import com.wangzan101.mika.settings.Problem;
import com.wangzan101.mika.settings.SystemStatus;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.components.DialogKt;
import com.wangzan101.mika.ui.components.PageKt;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.components.TileTone;
import com.wangzan101.mika.ui.components.ValueTone;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.ui.theme.MikaTheme;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: PhoneOpsScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\u001a¡\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\u00072\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\nH\u0007¢\u0006\u0002\u0010\u0012¨\u0006\u0013²\u0006\n\u0010\u0014\u001a\u00020\u0015X\u008a\u008e\u0002"}, d2 = {"PhoneOpsScreen", "", NotificationCompat.CATEGORY_STATUS, "Lcom/wangzan101/mika/settings/SystemStatus;", "androidRelease", "", "onProblem", "Lkotlin/Function1;", "Lcom/wangzan101/mika/settings/Problem;", "onRepair", "Lkotlin/Function0;", "onUnpair", "onBack", "onSelectTransport", "Lcom/wangzan101/mika/core/device/shell/ShellTransport;", "onGrantShizuku", "onOpenShizukuGuide", "onRefreshShizuku", "(Lcom/wangzan101/mika/settings/SystemStatus;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "app_release", "confirmUnpair", ""}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PhoneOpsScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhoneOpsScreen$lambda$15(SystemStatus systemStatus, String str, Function1 function1, Function0 function0, Function0 function2, Function0 function3, Function1 function4, Function0 function5, Function0 function6, Function0 function7, int i, int i2, Composer composer, int i3) {
        PhoneOpsScreen(systemStatus, str, function1, function0, function2, function3, function4, function5, function6, function7, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhoneOpsScreen$lambda$1$lambda$0(ShellTransport it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x012b  */
    /* JADX WARN: Code duplicated, block: B:102:0x0131  */
    /* JADX WARN: Code duplicated, block: B:103:0x0134  */
    /* JADX WARN: Code duplicated, block: B:107:0x0142  */
    /* JADX WARN: Code duplicated, block: B:111:0x0157  */
    /* JADX WARN: Code duplicated, block: B:113:0x015c  */
    /* JADX WARN: Code duplicated, block: B:115:0x016b  */
    /* JADX WARN: Code duplicated, block: B:117:0x017b  */
    /* JADX WARN: Code duplicated, block: B:119:0x017f  */
    /* JADX WARN: Code duplicated, block: B:121:0x018e  */
    /* JADX WARN: Code duplicated, block: B:123:0x019e  */
    /* JADX WARN: Code duplicated, block: B:125:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:127:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:129:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:131:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:133:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:135:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:138:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:141:0x0203  */
    /* JADX WARN: Code duplicated, block: B:142:0x0205  */
    /* JADX WARN: Code duplicated, block: B:145:0x020c  */
    /* JADX WARN: Code duplicated, block: B:147:0x0214  */
    /* JADX WARN: Code duplicated, block: B:150:0x0251  */
    /* JADX WARN: Code duplicated, block: B:153:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:155:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:156:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:160:0x0314  */
    /* JADX WARN: Code duplicated, block: B:164:0x0325  */
    /* JADX WARN: Code duplicated, block: B:166:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:87:0x0102  */
    /* JADX WARN: Code duplicated, block: B:88:0x0107  */
    /* JADX WARN: Code duplicated, block: B:90:0x010d  */
    /* JADX WARN: Code duplicated, block: B:92:0x0113  */
    /* JADX WARN: Code duplicated, block: B:93:0x0116  */
    /* JADX WARN: Code duplicated, block: B:97:0x0120  */
    /* JADX WARN: Code duplicated, block: B:98:0x0125  */
    public static final void PhoneOpsScreen(final SystemStatus status, final String androidRelease, final Function1<? super Problem, Unit> onProblem, final Function0<Unit> onRepair, final Function0<Unit> onUnpair, final Function0<Unit> onBack, Function1<? super ShellTransport, Unit> function1, Function0<Unit> function0, Function0<Unit> function2, Function0<Unit> function3, Composer composer, final int i, final int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        Function1<? super ShellTransport, Unit> function4;
        Function0<Unit> function5;
        Function0<Unit> function6;
        final Function0<Unit> function7;
        boolean z;
        Object objRememberedValue;
        Object objRememberedValue2;
        final MutableState mutableState;
        Composer composer2;
        final Function1<? super ShellTransport, Unit> function8;
        final Function0<Unit> function9;
        final Function0<Unit> function10;
        final Function0<Unit> function11;
        Object objRememberedValue3;
        final MutableState mutableState2;
        Object objRememberedValue4;
        Object objRememberedValue5;
        Object objRememberedValue6;
        Object objRememberedValue7;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(androidRelease, "androidRelease");
        Intrinsics.checkNotNullParameter(onProblem, "onProblem");
        Intrinsics.checkNotNullParameter(onRepair, "onRepair");
        Intrinsics.checkNotNullParameter(onUnpair, "onUnpair");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(456916262);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(status) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(androidRelease) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onProblem) ? 256 : 128;
        }
        if ((i2 & 8) != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onRepair) ? 2048 : 1024;
        }
        if ((i2 & 16) != 0) {
            i3 |= CpioConstants.C_ISBLK;
        } else if ((i & CpioConstants.C_ISBLK) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onUnpair) ? 16384 : 8192;
        }
        if ((i2 & 32) != 0) {
            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onBack) ? 131072 : 65536;
        }
        int i10 = i2 & 64;
        if (i10 == 0) {
            if ((1572864 & i) == 0) {
                i3 |= composerStartRestartGroup.changedInstance(function1) ? 1048576 : 524288;
            }
            i4 = i2 & 128;
            if (i4 != 0) {
                if ((12582912 & i) == 0) {
                    if (composerStartRestartGroup.changedInstance(function0)) {
                        i5 = 8388608;
                    } else {
                        i5 = 4194304;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 256;
                if (i6 != 0) {
                    i3 |= 100663296;
                } else if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changedInstance(function2)) {
                        i7 = 67108864;
                    } else {
                        i7 = 33554432;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 512;
                if (i8 != 0) {
                    i3 |= LZMA2Options.DICT_SIZE_MAX;
                } else if ((i & LZMA2Options.DICT_SIZE_MAX) == 0) {
                    if (composerStartRestartGroup.changedInstance(function3)) {
                        i9 = 536870912;
                    } else {
                        i9 = 268435456;
                    }
                    i3 |= i9;
                }
                if ((i3 & 306783379) == 306783378 || !composerStartRestartGroup.getSkipping()) {
                    if (i10 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue7 = new Function1() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return PhoneOpsScreenKt.PhoneOpsScreen$lambda$1$lambda$0((ShellTransport) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function4 = (Function1) objRememberedValue7;
                    } else {
                        function4 = function1;
                    }
                    if (i4 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function5 = (Function0) objRememberedValue6;
                    } else {
                        function5 = function0;
                    }
                    if (i6 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function6 = (Function0) objRememberedValue5;
                    } else {
                        function6 = function2;
                    }
                    if (i8 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                        }
                        function7 = (Function0) objRememberedValue4;
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        function7 = function3;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(456916262, i3, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen (PhoneOpsScreen.kt:58)");
                    }
                    Lifecycle.Event event = Lifecycle.Event.ON_RESUME;
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    if ((1879048192 & i3) == 536870912) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return PhoneOpsScreenKt.PhoneOpsScreen$lambda$9$lambda$8(function7);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    int i11 = i3;
                    Function0<Unit> function12 = function7;
                    LifecycleEffectKt.LifecycleEventEffect(event, null, (Function0) objRememberedValue, composerStartRestartGroup, 6, 2);
                    final Prerequisites.Check check = Prerequisites.INSTANCE.check(status, true);
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    mutableState = (MutableState) objRememberedValue2;
                    composerStartRestartGroup.endReplaceGroup();
                    String strStringResource = StringResources_androidKt.stringResource(R.string.settings_phone_ops, composerStartRestartGroup, 0);
                    final Function0<Unit> function13 = function5;
                    final Function0<Unit> function14 = function6;
                    composer2 = composerStartRestartGroup;
                    final Function1<? super ShellTransport, Unit> function15 = function4;
                    PageKt.PageScaffold(strStringResource, onBack, null, null, null, ComposableLambdaKt.rememberComposableLambda(-337422401, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt.PhoneOpsScreen.6
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                            invoke(columnScope, composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$1, reason: invalid class name */
                        /* JADX INFO: compiled from: PhoneOpsScreen.kt */
                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                        static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
                            final /* synthetic */ String $androidRelease;
                            final /* synthetic */ Prerequisites.Check $check;
                            final /* synthetic */ Function0<Unit> $onGrantShizuku;
                            final /* synthetic */ Function0<Unit> $onOpenShizukuGuide;
                            final /* synthetic */ Function1<Problem, Unit> $onProblem;
                            final /* synthetic */ SystemStatus $status;

                            /* JADX WARN: Multi-variable type inference failed */
                            AnonymousClass1(SystemStatus systemStatus, Prerequisites.Check check, Function1<? super Problem, Unit> function1, Function0<Unit> function0, Function0<Unit> function2, String str) {
                                this.$status = systemStatus;
                                this.$check = check;
                                this.$onProblem = function1;
                                this.$onGrantShizuku = function0;
                                this.$onOpenShizukuGuide = function2;
                                this.$androidRelease = str;
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                                invoke(columnScope, composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$3$lambda$2$lambda$1(Function1 function1, Problem problem) {
                                function1.invoke(problem);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$5$lambda$4(Function1 function1, BuiltinShellStatus builtinShellStatus) {
                                function1.invoke(new Problem.PhoneHelper(builtinShellStatus));
                                return Unit.INSTANCE;
                            }

                            /* JADX WARN: Code duplicated, block: B:101:0x035e  */
                            /* JADX WARN: Code duplicated, block: B:107:? A[RETURN, SYNTHETIC] */
                            /* JADX WARN: Code duplicated, block: B:84:0x02ba  */
                            /* JADX WARN: Code duplicated, block: B:88:0x02d9  */
                            /* JADX WARN: Code duplicated, block: B:91:0x02ec A[DONT_INVERT] */
                            /* JADX WARN: Code duplicated, block: B:92:0x02ee  */
                            /* JADX WARN: Code duplicated, block: B:96:0x030d  */
                            /* JADX WARN: Code duplicated, block: B:98:0x031e  */
                            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                                Function0 function0;
                                Object next;
                                Function0 function1;
                                String str;
                                String strStringResource;
                                boolean zChanged;
                                final Function1<Problem, Unit> function2;
                                Object objRememberedValue;
                                Function0 function3;
                                boolean zChanged2;
                                final Function1<Problem, Unit> function4;
                                Object objRememberedValue2;
                                int i2;
                                final ValueTone valueTone;
                                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                                if ((i & 17) == 16 && composer.getSkipping()) {
                                    composer.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-681570868, i, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous> (PhoneOpsScreen.kt:65)");
                                }
                                Pair<String, ValueTone> pairAccessibilityValue = StatusCopy.INSTANCE.accessibilityValue(this.$status.getAccessibility());
                                final String strComponent1 = pairAccessibilityValue.component1();
                                final ValueTone valueToneComponent2 = pairAccessibilityValue.component2();
                                ImageVector hand = MikaIcons.INSTANCE.getHand();
                                String strStringResource2 = StringResources_androidKt.stringResource(R.string.settings_a11y, composer, 0);
                                Iterator<T> it = this.$check.getProblems().iterator();
                                do {
                                    function0 = null;
                                    if (!it.hasNext()) {
                                        next = null;
                                        break;
                                    }
                                    next = it.next();
                                } while (!(((Problem) next) instanceof Problem.Accessibility));
                                final Problem problem = (Problem) next;
                                composer.startReplaceGroup(2140401317);
                                if (problem == null) {
                                    function1 = null;
                                } else {
                                    final Function1<Problem, Unit> function5 = this.$onProblem;
                                    composer.startReplaceGroup(-1633490746);
                                    boolean zChanged3 = composer.changed(function5) | composer.changedInstance(problem);
                                    Object objRememberedValue3 = composer.rememberedValue();
                                    if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$1$$ExternalSyntheticLambda0
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass1.invoke$lambda$3$lambda$2$lambda$1(function5, problem);
                                            }
                                        };
                                        composer.updateRememberedValue(objRememberedValue3);
                                    }
                                    composer.endReplaceGroup();
                                    function1 = (Function0) objRememberedValue3;
                                }
                                composer.endReplaceGroup();
                                RowsKt.m9161ListRowkE2Emc(hand, strStringResource2, null, true, 0L, null, null, null, 0L, function1, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-910779509, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt.PhoneOpsScreen.6.1.3
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                        invoke(rowScope, composer2, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(RowScope ListRow, Composer composer2, int i3) {
                                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                        if ((i3 & 17) == 16 && composer2.getSkipping()) {
                                            composer2.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-910779509, i3, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous>.<anonymous> (PhoneOpsScreen.kt:69)");
                                        }
                                        RowsKt.RowValue(strComponent1, valueToneComponent2, composer2, 0, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer, 54), composer, 3078, 3072, 7668);
                                composer.startReplaceGroup(2140407507);
                                if (this.$status.getSdkInt() >= 31) {
                                    final BuiltinShellStatus builtinShell = this.$status.getBuiltinShell();
                                    Pair<String, ValueTone> pairStatusValue = PhoneSetupCopy.INSTANCE.statusValue(builtinShell);
                                    final String strComponent2 = pairStatusValue.component1();
                                    final ValueTone valueToneComponent3 = pairStatusValue.component2();
                                    final boolean zCanReconnect = PhoneSetupCopy.INSTANCE.canReconnect(builtinShell);
                                    ImageVector link = MikaIcons.INSTANCE.getLink();
                                    String row_title = PhoneSetupCopy.INSTANCE.getROW_TITLE();
                                    String title = (zCanReconnect && (builtinShell instanceof BuiltinShellStatus.Failed)) ? PhoneSetupCopy.INSTANCE.failure(((BuiltinShellStatus.Failed) builtinShell).getReason()).getTitle() : null;
                                    composer.startReplaceGroup(-1633490746);
                                    boolean zChanged4 = composer.changed(this.$onProblem) | composer.changedInstance(builtinShell);
                                    final Function1<Problem, Unit> function6 = this.$onProblem;
                                    Object objRememberedValue4 = composer.rememberedValue();
                                    if (zChanged4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$1$$ExternalSyntheticLambda1
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass1.invoke$lambda$5$lambda$4(function6, builtinShell);
                                            }
                                        };
                                        composer.updateRememberedValue(objRememberedValue4);
                                    }
                                    composer.endReplaceGroup();
                                    RowsKt.m9161ListRowkE2Emc(link, row_title, title, false, 0L, null, null, null, 0L, (Function0) objRememberedValue4, null, 0, null, ComposableLambdaKt.rememberComposableLambda(717175910, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt.PhoneOpsScreen.6.1.5
                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                            invoke(rowScope, composer2, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(RowScope ListRow, Composer composer2, int i3) {
                                            Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                            if ((i3 & 17) == 16 && composer2.getSkipping()) {
                                                composer2.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(717175910, i3, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous>.<anonymous> (PhoneOpsScreen.kt:80)");
                                            }
                                            if (zCanReconnect) {
                                                composer2.startReplaceGroup(2011282744);
                                                RowsKt.RowValue(PhoneSetupCopy.INSTANCE.getRECONNECT(), ValueTone.Link, composer2, 48, 0);
                                            } else {
                                                composer2.startReplaceGroup(2011284508);
                                                RowsKt.RowValue(strComponent2, valueToneComponent3, composer2, 0, 0);
                                            }
                                            composer2.endReplaceGroup();
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }, composer, 54), composer, 6, 3072, 7672);
                                    ShizukuPlatformState shizuku = this.$status.getShizuku();
                                    if (!shizuku.getInstalled()) {
                                        i2 = R.string.phone_shizuku_not_installed;
                                    } else if (shizuku.getRunning()) {
                                        i2 = !shizuku.getPermissionGranted() ? R.string.phone_shizuku_perm_needed : R.string.phone_shizuku_ready;
                                    } else {
                                        i2 = R.string.phone_shizuku_not_running;
                                    }
                                    final String strStringResource3 = StringResources_androidKt.stringResource(i2, composer, 0);
                                    if (shizuku.getReady()) {
                                        valueTone = ValueTone.Ok;
                                    } else {
                                        valueTone = ((shizuku.getPermissionGranted() || !shizuku.getRunning()) && this.$status.getShellTransport() != ShellTransport.Shizuku) ? ValueTone.Plain : ValueTone.Bad;
                                    }
                                    RowsKt.m9161ListRowkE2Emc(MikaIcons.INSTANCE.getShield(), StringResources_androidKt.stringResource(R.string.phone_shizuku_group, composer, 0), null, false, 0L, null, null, null, 0L, (shizuku.getInstalled() || shizuku.getRunning()) ? this.$onGrantShizuku : this.$onOpenShizukuGuide, TestTagKt.testTag(Modifier.INSTANCE, "phone-shizuku-status"), 0, null, ComposableLambdaKt.rememberComposableLambda(-1808765859, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt.PhoneOpsScreen.6.1.6
                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                            invoke(rowScope, composer2, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(RowScope ListRow, Composer composer2, int i3) {
                                            Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                            if ((i3 & 17) == 16 && composer2.getSkipping()) {
                                                composer2.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-1808765859, i3, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous>.<anonymous> (PhoneOpsScreen.kt:102)");
                                            }
                                            RowsKt.RowValue(strStringResource3, valueTone, composer2, 0, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }, composer, 54), composer, 390, 3078, 6648);
                                }
                                composer.endReplaceGroup();
                                final boolean z = this.$status.getSdkInt() < 31;
                                final boolean zContains = this.$check.getProblems().contains(Problem.FocusMayLeak.INSTANCE);
                                ImageVector phone = MikaIcons.INSTANCE.getPhone();
                                String strStringResource4 = StringResources_androidKt.stringResource(R.string.settings_system_version, composer, 0);
                                if (!z) {
                                    if (zContains) {
                                        composer.startReplaceGroup(2140478635);
                                        strStringResource = StringResources_androidKt.stringResource(R.string.settings_android_focus, new Object[]{this.$androidRelease}, composer, 0);
                                        composer.endReplaceGroup();
                                    } else {
                                        composer.startReplaceGroup(1930417681);
                                        composer.endReplaceGroup();
                                        str = null;
                                    }
                                    if (z) {
                                        if (zContains) {
                                            composer.startReplaceGroup(1930579347);
                                            composer.startReplaceGroup(5004770);
                                            zChanged = composer.changed(this.$onProblem);
                                            function2 = this.$onProblem;
                                            objRememberedValue = composer.rememberedValue();
                                            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$1$$ExternalSyntheticLambda3
                                                    @Override // kotlin.jvm.functions.Function0
                                                    public final Object invoke() {
                                                        return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass1.invoke$lambda$9$lambda$8(function2);
                                                    }
                                                };
                                                composer.updateRememberedValue(objRememberedValue);
                                            }
                                            function3 = (Function0) objRememberedValue;
                                            composer.endReplaceGroup();
                                            composer.endReplaceGroup();
                                        } else {
                                            composer.startReplaceGroup(1930642865);
                                            composer.endReplaceGroup();
                                        }
                                        final String str2 = this.$androidRelease;
                                        RowsKt.m9161ListRowkE2Emc(phone, strStringResource4, str, false, 0L, null, null, null, 0L, function0, null, 0, null, ComposableLambdaKt.rememberComposableLambda(1271792706, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt.PhoneOpsScreen.6.1.9
                                            @Override // kotlin.jvm.functions.Function3
                                            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                                invoke(rowScope, composer2, num.intValue());
                                                return Unit.INSTANCE;
                                            }

                                            public final void invoke(RowScope ListRow, Composer composer2, int i3) {
                                                Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                                if ((i3 & 17) == 16 && composer2.getSkipping()) {
                                                    composer2.skipToGroupEnd();
                                                    return;
                                                }
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(1271792706, i3, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous>.<anonymous> (PhoneOpsScreen.kt:119)");
                                                }
                                                if (z) {
                                                    composer2.startReplaceGroup(-1872887068);
                                                    RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.pill_unsupported, composer2, 0), ValueTone.Bad, composer2, 48, 0);
                                                    composer2.endReplaceGroup();
                                                } else if (zContains) {
                                                    composer2.startReplaceGroup(-1872883772);
                                                    RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.pill_available, composer2, 0), ValueTone.Plain, composer2, 48, 0);
                                                    composer2.endReplaceGroup();
                                                } else {
                                                    composer2.startReplaceGroup(-1872880731);
                                                    RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.settings_android, new Object[]{str2}, composer2, 0), null, composer2, 0, 2);
                                                    composer2.endReplaceGroup();
                                                }
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                }
                                            }
                                        }, composer, 54), composer, 6, 3072, 7672);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                    composer.startReplaceGroup(1930505939);
                                    composer.startReplaceGroup(5004770);
                                    zChanged2 = composer.changed(this.$onProblem);
                                    function4 = this.$onProblem;
                                    objRememberedValue2 = composer.rememberedValue();
                                    if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$1$$ExternalSyntheticLambda2
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass1.invoke$lambda$7$lambda$6(function4);
                                            }
                                        };
                                        composer.updateRememberedValue(objRememberedValue2);
                                    }
                                    function3 = (Function0) objRememberedValue2;
                                    composer.endReplaceGroup();
                                    composer.endReplaceGroup();
                                    function0 = function3;
                                    final String str3 = this.$androidRelease;
                                    RowsKt.m9161ListRowkE2Emc(phone, strStringResource4, str, false, 0L, null, null, null, 0L, function0, null, 0, null, ComposableLambdaKt.rememberComposableLambda(1271792706, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt.PhoneOpsScreen.6.1.9
                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                            invoke(rowScope, composer2, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(RowScope ListRow, Composer composer2, int i3) {
                                            Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                            if ((i3 & 17) == 16 && composer2.getSkipping()) {
                                                composer2.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(1271792706, i3, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous>.<anonymous> (PhoneOpsScreen.kt:119)");
                                            }
                                            if (z) {
                                                composer2.startReplaceGroup(-1872887068);
                                                RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.pill_unsupported, composer2, 0), ValueTone.Bad, composer2, 48, 0);
                                                composer2.endReplaceGroup();
                                            } else if (zContains) {
                                                composer2.startReplaceGroup(-1872883772);
                                                RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.pill_available, composer2, 0), ValueTone.Plain, composer2, 48, 0);
                                                composer2.endReplaceGroup();
                                            } else {
                                                composer2.startReplaceGroup(-1872880731);
                                                RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.settings_android, new Object[]{str3}, composer2, 0), null, composer2, 0, 2);
                                                composer2.endReplaceGroup();
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }, composer, 54), composer, 6, 3072, 7672);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                                composer.startReplaceGroup(2140475621);
                                strStringResource = StringResources_androidKt.stringResource(R.string.settings_android, new Object[]{this.$androidRelease}, composer, 0);
                                composer.endReplaceGroup();
                                str = strStringResource;
                                if (z) {
                                    if (zContains) {
                                        composer.startReplaceGroup(1930579347);
                                        composer.startReplaceGroup(5004770);
                                        zChanged = composer.changed(this.$onProblem);
                                        function2 = this.$onProblem;
                                        objRememberedValue = composer.rememberedValue();
                                        if (zChanged) {
                                            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$1$$ExternalSyntheticLambda3
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass1.invoke$lambda$9$lambda$8(function2);
                                                }
                                            };
                                            composer.updateRememberedValue(objRememberedValue);
                                        } else {
                                            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$1$$ExternalSyntheticLambda3
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass1.invoke$lambda$9$lambda$8(function2);
                                                }
                                            };
                                            composer.updateRememberedValue(objRememberedValue);
                                        }
                                        function3 = (Function0) objRememberedValue;
                                        composer.endReplaceGroup();
                                        composer.endReplaceGroup();
                                    } else {
                                        composer.startReplaceGroup(1930642865);
                                        composer.endReplaceGroup();
                                    }
                                    final String str4 = this.$androidRelease;
                                    RowsKt.m9161ListRowkE2Emc(phone, strStringResource4, str, false, 0L, null, null, null, 0L, function0, null, 0, null, ComposableLambdaKt.rememberComposableLambda(1271792706, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt.PhoneOpsScreen.6.1.9
                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                            invoke(rowScope, composer2, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(RowScope ListRow, Composer composer2, int i3) {
                                            Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                            if ((i3 & 17) == 16 && composer2.getSkipping()) {
                                                composer2.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(1271792706, i3, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous>.<anonymous> (PhoneOpsScreen.kt:119)");
                                            }
                                            if (z) {
                                                composer2.startReplaceGroup(-1872887068);
                                                RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.pill_unsupported, composer2, 0), ValueTone.Bad, composer2, 48, 0);
                                                composer2.endReplaceGroup();
                                            } else if (zContains) {
                                                composer2.startReplaceGroup(-1872883772);
                                                RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.pill_available, composer2, 0), ValueTone.Plain, composer2, 48, 0);
                                                composer2.endReplaceGroup();
                                            } else {
                                                composer2.startReplaceGroup(-1872880731);
                                                RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.settings_android, new Object[]{str4}, composer2, 0), null, composer2, 0, 2);
                                                composer2.endReplaceGroup();
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }, composer, 54), composer, 6, 3072, 7672);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                                composer.startReplaceGroup(1930505939);
                                composer.startReplaceGroup(5004770);
                                zChanged2 = composer.changed(this.$onProblem);
                                function4 = this.$onProblem;
                                objRememberedValue2 = composer.rememberedValue();
                                if (zChanged2) {
                                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$1$$ExternalSyntheticLambda2
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass1.invoke$lambda$7$lambda$6(function4);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue2);
                                } else {
                                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$1$$ExternalSyntheticLambda2
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass1.invoke$lambda$7$lambda$6(function4);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue2);
                                }
                                function3 = (Function0) objRememberedValue2;
                                composer.endReplaceGroup();
                                composer.endReplaceGroup();
                                function0 = function3;
                                final String str5 = this.$androidRelease;
                                RowsKt.m9161ListRowkE2Emc(phone, strStringResource4, str, false, 0L, null, null, null, 0L, function0, null, 0, null, ComposableLambdaKt.rememberComposableLambda(1271792706, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt.PhoneOpsScreen.6.1.9
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                        invoke(rowScope, composer2, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(RowScope ListRow, Composer composer2, int i3) {
                                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                        if ((i3 & 17) == 16 && composer2.getSkipping()) {
                                            composer2.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1271792706, i3, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous>.<anonymous> (PhoneOpsScreen.kt:119)");
                                        }
                                        if (z) {
                                            composer2.startReplaceGroup(-1872887068);
                                            RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.pill_unsupported, composer2, 0), ValueTone.Bad, composer2, 48, 0);
                                            composer2.endReplaceGroup();
                                        } else if (zContains) {
                                            composer2.startReplaceGroup(-1872883772);
                                            RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.pill_available, composer2, 0), ValueTone.Plain, composer2, 48, 0);
                                            composer2.endReplaceGroup();
                                        } else {
                                            composer2.startReplaceGroup(-1872880731);
                                            RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.settings_android, new Object[]{str5}, composer2, 0), null, composer2, 0, 2);
                                            composer2.endReplaceGroup();
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer, 54), composer, 6, 3072, 7672);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$7$lambda$6(Function1 function1) {
                                function1.invoke(Problem.SystemTooOld.INSTANCE);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$9$lambda$8(Function1 function1) {
                                function1.invoke(Problem.FocusMayLeak.INSTANCE);
                                return Unit.INSTANCE;
                            }
                        }

                        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$2, reason: invalid class name */
                        /* JADX INFO: compiled from: PhoneOpsScreen.kt */
                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                        static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
                            final /* synthetic */ Function1<ShellTransport, Unit> $onSelectTransport;
                            final /* synthetic */ SystemStatus $status;

                            /* JADX WARN: Multi-variable type inference failed */
                            AnonymousClass2(Function1<? super ShellTransport, Unit> function1, SystemStatus systemStatus) {
                                this.$onSelectTransport = function1;
                                this.$status = systemStatus;
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                                invoke(columnScope, composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                                if ((i & 17) == 16 && composer.getSkipping()) {
                                    composer.skipToGroupEnd();
                                    return;
                                }
                                int i2 = -1;
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-418274223, i, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous> (PhoneOpsScreen.kt:130)");
                                }
                                int i3 = 0;
                                final List listListOf = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(ShellTransport.Auto, StringResources_androidKt.stringResource(R.string.phone_transport_auto, composer, 0)), TuplesKt.to(ShellTransport.WirelessDebugging, StringResources_androidKt.stringResource(R.string.phone_transport_wireless, composer, 0)), TuplesKt.to(ShellTransport.Shizuku, StringResources_androidKt.stringResource(R.string.phone_transport_shizuku, composer, 0))});
                                List list = listListOf;
                                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                                Iterator it = list.iterator();
                                while (it.hasNext()) {
                                    arrayList.add((String) ((Pair) it.next()).getSecond());
                                }
                                ArrayList arrayList2 = arrayList;
                                SystemStatus systemStatus = this.$status;
                                Iterator it2 = listListOf.iterator();
                                while (it2.hasNext()) {
                                    if (((Pair) it2.next()).getFirst() == systemStatus.getShellTransport()) {
                                        i2 = i3;
                                        break;
                                    }
                                    i3++;
                                }
                                composer.startReplaceGroup(-1633490746);
                                boolean zChanged = composer.changed(this.$onSelectTransport) | composer.changed(listListOf);
                                final Function1<ShellTransport, Unit> function1 = this.$onSelectTransport;
                                Object objRememberedValue = composer.rememberedValue();
                                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$2$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass2.invoke$lambda$3$lambda$2(function1, listListOf, ((Integer) obj).intValue());
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue);
                                }
                                Function1 function2 = (Function1) objRememberedValue;
                                composer.endReplaceGroup();
                                Modifier modifierM683padding3ABfNKs = PaddingKt.m683padding3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(12));
                                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                                Iterator it3 = list.iterator();
                                while (it3.hasNext()) {
                                    arrayList3.add("phone-transport-" + ((ShellTransport) ((Pair) it3.next()).getFirst()).name());
                                }
                                ControlsKt.SegmentedControl(arrayList2, i2, function2, modifierM683padding3ABfNKs, arrayList3, composer, 3072, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$3$lambda$2(Function1 function1, List list, int i) {
                                function1.invoke(((Pair) list.get(i)).getFirst());
                                return Unit.INSTANCE;
                            }
                        }

                        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$4, reason: invalid class name */
                        /* JADX INFO: compiled from: PhoneOpsScreen.kt */
                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                        static final class AnonymousClass4 implements Function3<ColumnScope, Composer, Integer, Unit> {
                            final /* synthetic */ MutableState<Boolean> $confirmUnpair$delegate;
                            final /* synthetic */ Function0<Unit> $onRepair;
                            final /* synthetic */ SystemStatus $status;

                            AnonymousClass4(Function0<Unit> function0, SystemStatus systemStatus, MutableState<Boolean> mutableState) {
                                this.$onRepair = function0;
                                this.$status = systemStatus;
                                this.$confirmUnpair$delegate = mutableState;
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                                invoke(columnScope, composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                                boolean zBooleanValue;
                                Composer composer2;
                                long ink3;
                                Function0 function0;
                                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                                if ((i & 17) == 16 && composer.getSkipping()) {
                                    composer.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1333667175, i, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous> (PhoneOpsScreen.kt:172)");
                                }
                                RowsKt.m9161ListRowkE2Emc(MikaIcons.INSTANCE.getLink(), PhoneSetupCopy.INSTANCE.getREPAIR(), null, true, 0L, null, null, null, 0L, this.$onRepair, null, 0, null, ComposableSingletons$PhoneOpsScreenKt.INSTANCE.m8483getLambda$265371176$app_release(), composer, 3078, 3072, 7668);
                                Boolean wirelessPaired = this.$status.getWirelessPaired();
                                if (wirelessPaired != null) {
                                    zBooleanValue = wirelessPaired.booleanValue();
                                } else {
                                    zBooleanValue = !Intrinsics.areEqual(this.$status.getBuiltinShell(), BuiltinShellStatus.NotPaired.INSTANCE);
                                }
                                ImageVector close = MikaIcons.INSTANCE.getClose();
                                String unpair = PhoneSetupCopy.INSTANCE.getUNPAIR();
                                if (zBooleanValue) {
                                    composer2 = composer;
                                    composer2.startReplaceGroup(-1753887940);
                                    ink3 = MikaTheme.INSTANCE.getColors(composer2, 6).getBad();
                                } else {
                                    composer2 = composer;
                                    composer2.startReplaceGroup(-1753887107);
                                    ink3 = MikaTheme.INSTANCE.getColors(composer2, 6).getInk3();
                                }
                                composer.endReplaceGroup();
                                long j = ink3;
                                TileTone tileTone = zBooleanValue ? TileTone.Bad : TileTone.Neutral;
                                composer2.startReplaceGroup(-1753883511);
                                if (zBooleanValue) {
                                    composer2.startReplaceGroup(5004770);
                                    final MutableState<Boolean> mutableState = this.$confirmUnpair$delegate;
                                    Object objRememberedValue = composer.rememberedValue();
                                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$4$$ExternalSyntheticLambda0
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass4.invoke$lambda$1$lambda$0(mutableState);
                                            }
                                        };
                                        composer2.updateRememberedValue(objRememberedValue);
                                    }
                                    composer.endReplaceGroup();
                                    function0 = (Function0) objRememberedValue;
                                } else {
                                    function0 = null;
                                }
                                composer.endReplaceGroup();
                                RowsKt.m9161ListRowkE2Emc(close, unpair, null, false, j, tileTone, null, null, 0L, function0, null, 0, null, null, composer, 6, 0, 15820);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
                                PhoneOpsScreenKt.PhoneOpsScreen$lambda$12(mutableState, true);
                                return Unit.INSTANCE;
                            }
                        }

                        public final void invoke(ColumnScope PageScaffold, Composer composer3, int i12) {
                            Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
                            if ((i12 & 17) == 16 && composer3.getSkipping()) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-337422401, i12, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous> (PhoneOpsScreen.kt:63)");
                            }
                            RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.settings_status, composer3, 0), null, composer3, 0, 2);
                            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-681570868, true, new AnonymousClass1(status, check, onProblem, function13, function14, androidRelease), composer3, 54), composer3, 48, 1);
                            if (status.getSdkInt() >= 31) {
                                RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.phone_transport_title, composer3, 0), null, composer3, 0, 2);
                                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-418274223, true, new AnonymousClass2(function15, status), composer3, 54), composer3, 48, 1);
                                RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.phone_transport_sub, composer3, 0), null, 0L, composer3, 0, 6);
                                final ShizukuPlatformState shizuku = status.getShizuku();
                                RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.phone_shizuku_group, composer3, 0), null, composer3, 0, 2);
                                final Function0<Unit> function16 = function13;
                                final Function0<Unit> function17 = function14;
                                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1197639878, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt.PhoneOpsScreen.6.3
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer4, Integer num) {
                                        invoke(columnScope, composer4, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(ColumnScope GroupCard, Composer composer4, int i13) {
                                        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                                        if ((i13 & 17) == 16 && composer4.getSkipping()) {
                                            composer4.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1197639878, i13, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous> (PhoneOpsScreen.kt:148)");
                                        }
                                        RowsKt.m9161ListRowkE2Emc(MikaIcons.INSTANCE.getShield(), StringResources_androidKt.stringResource((!shizuku.getRunning() || shizuku.getPermissionGranted()) ? R.string.phone_shizuku_open_app : R.string.phone_shizuku_grant, composer4, 0), null, true, 0L, null, null, null, 0L, (shizuku.getInstalled() || shizuku.getRunning()) ? function16 : function17, TestTagKt.testTag(Modifier.INSTANCE, "phone-shizuku-action"), 0, null, ComposableSingletons$PhoneOpsScreenKt.INSTANCE.m8481getLambda$129343879$app_release(), composer4, 3078, 3078, 6644);
                                        if (!shizuku.getInstalled() || !shizuku.getRunning()) {
                                            RowsKt.m9161ListRowkE2Emc(MikaIcons.INSTANCE.getBook(), StringResources_androidKt.stringResource(R.string.phone_shizuku_guide, composer4, 0), null, false, 0L, null, null, null, 0L, function17, TestTagKt.testTag(Modifier.INSTANCE, "phone-shizuku-guide"), 0, null, ComposableSingletons$PhoneOpsScreenKt.INSTANCE.m8485getLambda$75919660$app_release(), composer4, 6, 3078, 6652);
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer3, 54), composer3, 48, 1);
                                RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.phone_shizuku_footer, composer3, 0), null, 0L, composer3, 0, 6);
                                RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.phone_channel, composer3, 0), null, composer3, 0, 2);
                                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1333667175, true, new AnonymousClass4(onRepair, status, mutableState), composer3, 54), composer3, 48, 1);
                                float f = 16;
                                RowsKt.DetailNote(PhoneSetupCopy.INSTANCE.usageSummary(status.getHelperRestart()), PhoneSetupCopy.INSTANCE.usageNote(status.getHelperRestart()), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m6302constructorimpl(f), 0.0f, Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(12), 2, null), composer3, 384, 0);
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer2, 54), composer2, ((i11 >> 12) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                    if (PhoneOpsScreen$lambda$11(mutableState)) {
                        composer2.startReplaceGroup(5004770);
                        objRememberedValue3 = composer2.rememberedValue();
                        if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            mutableState2 = mutableState;
                            objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return PhoneOpsScreenKt.PhoneOpsScreen$lambda$14$lambda$13(mutableState2);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue3);
                        } else {
                            mutableState2 = mutableState;
                        }
                        composer2.endReplaceGroup();
                        DialogKt.MikaDialog((Function0) objRememberedValue3, null, ComposableSingletons$PhoneOpsScreenKt.INSTANCE.m8480getLambda$1092971294$app_release(), ComposableSingletons$PhoneOpsScreenKt.INSTANCE.m8482getLambda$2129981695$app_release(), ComposableLambdaKt.rememberComposableLambda(1127975200, true, new AnonymousClass8(onUnpair, mutableState2), composer2, 54), ComposableLambdaKt.rememberComposableLambda(90964799, true, new AnonymousClass9(mutableState2), composer2, 54), null, composer2, 224646, 66);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function8 = function4;
                    function9 = function5;
                    function10 = function6;
                    function11 = function12;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    function9 = function0;
                    function10 = function2;
                    function11 = function3;
                    composer2 = composerStartRestartGroup;
                    function8 = function1;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return PhoneOpsScreenKt.PhoneOpsScreen$lambda$15(status, androidRelease, onProblem, onRepair, onUnpair, onBack, function8, function9, function10, function11, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 12582912;
            i6 = i2 & 256;
            if (i6 != 0) {
                i3 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (composerStartRestartGroup.changedInstance(function2)) {
                    i7 = 67108864;
                } else {
                    i7 = 33554432;
                }
                i3 |= i7;
            }
            i8 = i2 & 512;
            if (i8 != 0) {
                i3 |= LZMA2Options.DICT_SIZE_MAX;
            } else if ((i & LZMA2Options.DICT_SIZE_MAX) == 0) {
                if (composerStartRestartGroup.changedInstance(function3)) {
                    i9 = 536870912;
                } else {
                    i9 = 268435456;
                }
                i3 |= i9;
            }
            if ((i3 & 306783379) == 306783378) {
                if (i10 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue7 = new Function1() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return PhoneOpsScreenKt.PhoneOpsScreen$lambda$1$lambda$0((ShellTransport) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function4 = (Function1) objRememberedValue7;
                } else {
                    function4 = function1;
                }
                if (i4 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function5 = (Function0) objRememberedValue6;
                } else {
                    function5 = function0;
                }
                if (i6 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function6 = (Function0) objRememberedValue5;
                } else {
                    function6 = function2;
                }
                if (i8 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    function7 = (Function0) objRememberedValue4;
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    function7 = function3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(456916262, i3, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen (PhoneOpsScreen.kt:58)");
                }
                Lifecycle.Event event2 = Lifecycle.Event.ON_RESUME;
                composerStartRestartGroup.startReplaceGroup(5004770);
                if ((1879048192 & i3) == 536870912) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PhoneOpsScreenKt.PhoneOpsScreen$lambda$9$lambda$8(function7);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PhoneOpsScreenKt.PhoneOpsScreen$lambda$9$lambda$8(function7);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                int i12 = i3;
                Function0<Unit> function16 = function7;
                LifecycleEffectKt.LifecycleEventEffect(event2, null, (Function0) objRememberedValue, composerStartRestartGroup, 6, 2);
                final Prerequisites.Check check2 = Prerequisites.INSTANCE.check(status, true);
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                mutableState = (MutableState) objRememberedValue2;
                composerStartRestartGroup.endReplaceGroup();
                String strStringResource2 = StringResources_androidKt.stringResource(R.string.settings_phone_ops, composerStartRestartGroup, 0);
                final Function0<Unit> function17 = function5;
                final Function0<Unit> function18 = function6;
                composer2 = composerStartRestartGroup;
                final Function1<? super ShellTransport, Unit> function19 = function4;
                PageKt.PageScaffold(strStringResource2, onBack, null, null, null, ComposableLambdaKt.rememberComposableLambda(-337422401, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt.PhoneOpsScreen.6
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                        invoke(columnScope, composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$1, reason: invalid class name */
                    /* JADX INFO: compiled from: PhoneOpsScreen.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
                        final /* synthetic */ String $androidRelease;
                        final /* synthetic */ Prerequisites.Check $check;
                        final /* synthetic */ Function0<Unit> $onGrantShizuku;
                        final /* synthetic */ Function0<Unit> $onOpenShizukuGuide;
                        final /* synthetic */ Function1<Problem, Unit> $onProblem;
                        final /* synthetic */ SystemStatus $status;

                        /* JADX WARN: Multi-variable type inference failed */
                        AnonymousClass1(SystemStatus systemStatus, Prerequisites.Check check, Function1<? super Problem, Unit> function1, Function0<Unit> function0, Function0<Unit> function2, String str) {
                            this.$status = systemStatus;
                            this.$check = check;
                            this.$onProblem = function1;
                            this.$onGrantShizuku = function0;
                            this.$onOpenShizukuGuide = function2;
                            this.$androidRelease = str;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                            invoke(columnScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$3$lambda$2$lambda$1(Function1 function1, Problem problem) {
                            function1.invoke(problem);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$5$lambda$4(Function1 function1, BuiltinShellStatus builtinShellStatus) {
                            function1.invoke(new Problem.PhoneHelper(builtinShellStatus));
                            return Unit.INSTANCE;
                        }

                        /* JADX WARN: Code duplicated, block: B:101:0x035e  */
                        /* JADX WARN: Code duplicated, block: B:107:? A[RETURN, SYNTHETIC] */
                        /* JADX WARN: Code duplicated, block: B:84:0x02ba  */
                        /* JADX WARN: Code duplicated, block: B:88:0x02d9  */
                        /* JADX WARN: Code duplicated, block: B:91:0x02ec A[DONT_INVERT] */
                        /* JADX WARN: Code duplicated, block: B:92:0x02ee  */
                        /* JADX WARN: Code duplicated, block: B:96:0x030d  */
                        /* JADX WARN: Code duplicated, block: B:98:0x031e  */
                        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                            Function0 function0;
                            Object next;
                            Function0 function1;
                            String str;
                            String strStringResource;
                            boolean zChanged;
                            final Function1 function2;
                            Object objRememberedValue;
                            Function0 function3;
                            boolean zChanged2;
                            final Function1 function4;
                            Object objRememberedValue2;
                            int i2;
                            final ValueTone valueTone;
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i & 17) == 16 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-681570868, i, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous> (PhoneOpsScreen.kt:65)");
                            }
                            Pair<String, ValueTone> pairAccessibilityValue = StatusCopy.INSTANCE.accessibilityValue(this.$status.getAccessibility());
                            final String strComponent1 = pairAccessibilityValue.component1();
                            final ValueTone valueToneComponent2 = pairAccessibilityValue.component2();
                            ImageVector hand = MikaIcons.INSTANCE.getHand();
                            String strStringResource2 = StringResources_androidKt.stringResource(R.string.settings_a11y, composer, 0);
                            Iterator<T> it = this.$check.getProblems().iterator();
                            do {
                                function0 = null;
                                if (!it.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it.next();
                            } while (!(((Problem) next) instanceof Problem.Accessibility));
                            final Problem problem = (Problem) next;
                            composer.startReplaceGroup(2140401317);
                            if (problem == null) {
                                function1 = null;
                            } else {
                                final Function1 function5 = this.$onProblem;
                                composer.startReplaceGroup(-1633490746);
                                boolean zChanged3 = composer.changed(function5) | composer.changedInstance(problem);
                                Object objRememberedValue3 = composer.rememberedValue();
                                if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$1$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass1.invoke$lambda$3$lambda$2$lambda$1(function5, problem);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue3);
                                }
                                composer.endReplaceGroup();
                                function1 = (Function0) objRememberedValue3;
                            }
                            composer.endReplaceGroup();
                            RowsKt.m9161ListRowkE2Emc(hand, strStringResource2, null, true, 0L, null, null, null, 0L, function1, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-910779509, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt.PhoneOpsScreen.6.1.3
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                    invoke(rowScope, composer2, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope ListRow, Composer composer2, int i3) {
                                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                    if ((i3 & 17) == 16 && composer2.getSkipping()) {
                                        composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-910779509, i3, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous>.<anonymous> (PhoneOpsScreen.kt:69)");
                                    }
                                    RowsKt.RowValue(strComponent1, valueToneComponent2, composer2, 0, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer, 54), composer, 3078, 3072, 7668);
                            composer.startReplaceGroup(2140407507);
                            if (this.$status.getSdkInt() >= 31) {
                                final BuiltinShellStatus builtinShell = this.$status.getBuiltinShell();
                                Pair<String, ValueTone> pairStatusValue = PhoneSetupCopy.INSTANCE.statusValue(builtinShell);
                                final String strComponent2 = pairStatusValue.component1();
                                final ValueTone valueToneComponent3 = pairStatusValue.component2();
                                final boolean zCanReconnect = PhoneSetupCopy.INSTANCE.canReconnect(builtinShell);
                                ImageVector link = MikaIcons.INSTANCE.getLink();
                                String row_title = PhoneSetupCopy.INSTANCE.getROW_TITLE();
                                String title = (zCanReconnect && (builtinShell instanceof BuiltinShellStatus.Failed)) ? PhoneSetupCopy.INSTANCE.failure(((BuiltinShellStatus.Failed) builtinShell).getReason()).getTitle() : null;
                                composer.startReplaceGroup(-1633490746);
                                boolean zChanged4 = composer.changed(this.$onProblem) | composer.changedInstance(builtinShell);
                                final Function1 function6 = this.$onProblem;
                                Object objRememberedValue4 = composer.rememberedValue();
                                if (zChanged4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$1$$ExternalSyntheticLambda1
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass1.invoke$lambda$5$lambda$4(function6, builtinShell);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue4);
                                }
                                composer.endReplaceGroup();
                                RowsKt.m9161ListRowkE2Emc(link, row_title, title, false, 0L, null, null, null, 0L, (Function0) objRememberedValue4, null, 0, null, ComposableLambdaKt.rememberComposableLambda(717175910, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt.PhoneOpsScreen.6.1.5
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                        invoke(rowScope, composer2, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(RowScope ListRow, Composer composer2, int i3) {
                                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                        if ((i3 & 17) == 16 && composer2.getSkipping()) {
                                            composer2.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(717175910, i3, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous>.<anonymous> (PhoneOpsScreen.kt:80)");
                                        }
                                        if (zCanReconnect) {
                                            composer2.startReplaceGroup(2011282744);
                                            RowsKt.RowValue(PhoneSetupCopy.INSTANCE.getRECONNECT(), ValueTone.Link, composer2, 48, 0);
                                        } else {
                                            composer2.startReplaceGroup(2011284508);
                                            RowsKt.RowValue(strComponent2, valueToneComponent3, composer2, 0, 0);
                                        }
                                        composer2.endReplaceGroup();
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer, 54), composer, 6, 3072, 7672);
                                ShizukuPlatformState shizuku = this.$status.getShizuku();
                                if (!shizuku.getInstalled()) {
                                    i2 = R.string.phone_shizuku_not_installed;
                                } else if (shizuku.getRunning()) {
                                    i2 = !shizuku.getPermissionGranted() ? R.string.phone_shizuku_perm_needed : R.string.phone_shizuku_ready;
                                } else {
                                    i2 = R.string.phone_shizuku_not_running;
                                }
                                final String strStringResource3 = StringResources_androidKt.stringResource(i2, composer, 0);
                                if (shizuku.getReady()) {
                                    valueTone = ValueTone.Ok;
                                } else {
                                    valueTone = ((shizuku.getPermissionGranted() || !shizuku.getRunning()) && this.$status.getShellTransport() != ShellTransport.Shizuku) ? ValueTone.Plain : ValueTone.Bad;
                                }
                                RowsKt.m9161ListRowkE2Emc(MikaIcons.INSTANCE.getShield(), StringResources_androidKt.stringResource(R.string.phone_shizuku_group, composer, 0), null, false, 0L, null, null, null, 0L, (shizuku.getInstalled() || shizuku.getRunning()) ? this.$onGrantShizuku : this.$onOpenShizukuGuide, TestTagKt.testTag(Modifier.INSTANCE, "phone-shizuku-status"), 0, null, ComposableLambdaKt.rememberComposableLambda(-1808765859, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt.PhoneOpsScreen.6.1.6
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                        invoke(rowScope, composer2, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(RowScope ListRow, Composer composer2, int i3) {
                                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                        if ((i3 & 17) == 16 && composer2.getSkipping()) {
                                            composer2.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1808765859, i3, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous>.<anonymous> (PhoneOpsScreen.kt:102)");
                                        }
                                        RowsKt.RowValue(strStringResource3, valueTone, composer2, 0, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer, 54), composer, 390, 3078, 6648);
                            }
                            composer.endReplaceGroup();
                            final boolean z = this.$status.getSdkInt() < 31;
                            final boolean zContains = this.$check.getProblems().contains(Problem.FocusMayLeak.INSTANCE);
                            ImageVector phone = MikaIcons.INSTANCE.getPhone();
                            String strStringResource4 = StringResources_androidKt.stringResource(R.string.settings_system_version, composer, 0);
                            if (!z) {
                                if (zContains) {
                                    composer.startReplaceGroup(2140478635);
                                    strStringResource = StringResources_androidKt.stringResource(R.string.settings_android_focus, new Object[]{this.$androidRelease}, composer, 0);
                                    composer.endReplaceGroup();
                                } else {
                                    composer.startReplaceGroup(1930417681);
                                    composer.endReplaceGroup();
                                    str = null;
                                }
                                if (z) {
                                    if (zContains) {
                                        composer.startReplaceGroup(1930579347);
                                        composer.startReplaceGroup(5004770);
                                        zChanged = composer.changed(this.$onProblem);
                                        function2 = this.$onProblem;
                                        objRememberedValue = composer.rememberedValue();
                                        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$1$$ExternalSyntheticLambda3
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass1.invoke$lambda$9$lambda$8(function2);
                                                }
                                            };
                                            composer.updateRememberedValue(objRememberedValue);
                                        }
                                        function3 = (Function0) objRememberedValue;
                                        composer.endReplaceGroup();
                                        composer.endReplaceGroup();
                                    } else {
                                        composer.startReplaceGroup(1930642865);
                                        composer.endReplaceGroup();
                                    }
                                    final String str5 = this.$androidRelease;
                                    RowsKt.m9161ListRowkE2Emc(phone, strStringResource4, str, false, 0L, null, null, null, 0L, function0, null, 0, null, ComposableLambdaKt.rememberComposableLambda(1271792706, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt.PhoneOpsScreen.6.1.9
                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                            invoke(rowScope, composer2, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(RowScope ListRow, Composer composer2, int i3) {
                                            Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                            if ((i3 & 17) == 16 && composer2.getSkipping()) {
                                                composer2.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(1271792706, i3, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous>.<anonymous> (PhoneOpsScreen.kt:119)");
                                            }
                                            if (z) {
                                                composer2.startReplaceGroup(-1872887068);
                                                RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.pill_unsupported, composer2, 0), ValueTone.Bad, composer2, 48, 0);
                                                composer2.endReplaceGroup();
                                            } else if (zContains) {
                                                composer2.startReplaceGroup(-1872883772);
                                                RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.pill_available, composer2, 0), ValueTone.Plain, composer2, 48, 0);
                                                composer2.endReplaceGroup();
                                            } else {
                                                composer2.startReplaceGroup(-1872880731);
                                                RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.settings_android, new Object[]{str5}, composer2, 0), null, composer2, 0, 2);
                                                composer2.endReplaceGroup();
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }, composer, 54), composer, 6, 3072, 7672);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                                composer.startReplaceGroup(1930505939);
                                composer.startReplaceGroup(5004770);
                                zChanged2 = composer.changed(this.$onProblem);
                                function4 = this.$onProblem;
                                objRememberedValue2 = composer.rememberedValue();
                                if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$1$$ExternalSyntheticLambda2
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass1.invoke$lambda$7$lambda$6(function4);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue2);
                                }
                                function3 = (Function0) objRememberedValue2;
                                composer.endReplaceGroup();
                                composer.endReplaceGroup();
                                function0 = function3;
                                final String str6 = this.$androidRelease;
                                RowsKt.m9161ListRowkE2Emc(phone, strStringResource4, str, false, 0L, null, null, null, 0L, function0, null, 0, null, ComposableLambdaKt.rememberComposableLambda(1271792706, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt.PhoneOpsScreen.6.1.9
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                        invoke(rowScope, composer2, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(RowScope ListRow, Composer composer2, int i3) {
                                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                        if ((i3 & 17) == 16 && composer2.getSkipping()) {
                                            composer2.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1271792706, i3, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous>.<anonymous> (PhoneOpsScreen.kt:119)");
                                        }
                                        if (z) {
                                            composer2.startReplaceGroup(-1872887068);
                                            RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.pill_unsupported, composer2, 0), ValueTone.Bad, composer2, 48, 0);
                                            composer2.endReplaceGroup();
                                        } else if (zContains) {
                                            composer2.startReplaceGroup(-1872883772);
                                            RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.pill_available, composer2, 0), ValueTone.Plain, composer2, 48, 0);
                                            composer2.endReplaceGroup();
                                        } else {
                                            composer2.startReplaceGroup(-1872880731);
                                            RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.settings_android, new Object[]{str6}, composer2, 0), null, composer2, 0, 2);
                                            composer2.endReplaceGroup();
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer, 54), composer, 6, 3072, 7672);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                            composer.startReplaceGroup(2140475621);
                            strStringResource = StringResources_androidKt.stringResource(R.string.settings_android, new Object[]{this.$androidRelease}, composer, 0);
                            composer.endReplaceGroup();
                            str = strStringResource;
                            if (z) {
                                if (zContains) {
                                    composer.startReplaceGroup(1930579347);
                                    composer.startReplaceGroup(5004770);
                                    zChanged = composer.changed(this.$onProblem);
                                    function2 = this.$onProblem;
                                    objRememberedValue = composer.rememberedValue();
                                    if (zChanged) {
                                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$1$$ExternalSyntheticLambda3
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass1.invoke$lambda$9$lambda$8(function2);
                                            }
                                        };
                                        composer.updateRememberedValue(objRememberedValue);
                                    } else {
                                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$1$$ExternalSyntheticLambda3
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass1.invoke$lambda$9$lambda$8(function2);
                                            }
                                        };
                                        composer.updateRememberedValue(objRememberedValue);
                                    }
                                    function3 = (Function0) objRememberedValue;
                                    composer.endReplaceGroup();
                                    composer.endReplaceGroup();
                                } else {
                                    composer.startReplaceGroup(1930642865);
                                    composer.endReplaceGroup();
                                }
                                final String str7 = this.$androidRelease;
                                RowsKt.m9161ListRowkE2Emc(phone, strStringResource4, str, false, 0L, null, null, null, 0L, function0, null, 0, null, ComposableLambdaKt.rememberComposableLambda(1271792706, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt.PhoneOpsScreen.6.1.9
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                        invoke(rowScope, composer2, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(RowScope ListRow, Composer composer2, int i3) {
                                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                        if ((i3 & 17) == 16 && composer2.getSkipping()) {
                                            composer2.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1271792706, i3, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous>.<anonymous> (PhoneOpsScreen.kt:119)");
                                        }
                                        if (z) {
                                            composer2.startReplaceGroup(-1872887068);
                                            RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.pill_unsupported, composer2, 0), ValueTone.Bad, composer2, 48, 0);
                                            composer2.endReplaceGroup();
                                        } else if (zContains) {
                                            composer2.startReplaceGroup(-1872883772);
                                            RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.pill_available, composer2, 0), ValueTone.Plain, composer2, 48, 0);
                                            composer2.endReplaceGroup();
                                        } else {
                                            composer2.startReplaceGroup(-1872880731);
                                            RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.settings_android, new Object[]{str7}, composer2, 0), null, composer2, 0, 2);
                                            composer2.endReplaceGroup();
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer, 54), composer, 6, 3072, 7672);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                            composer.startReplaceGroup(1930505939);
                            composer.startReplaceGroup(5004770);
                            zChanged2 = composer.changed(this.$onProblem);
                            function4 = this.$onProblem;
                            objRememberedValue2 = composer.rememberedValue();
                            if (zChanged2) {
                                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$1$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass1.invoke$lambda$7$lambda$6(function4);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue2);
                            } else {
                                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$1$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass1.invoke$lambda$7$lambda$6(function4);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue2);
                            }
                            function3 = (Function0) objRememberedValue2;
                            composer.endReplaceGroup();
                            composer.endReplaceGroup();
                            function0 = function3;
                            final String str8 = this.$androidRelease;
                            RowsKt.m9161ListRowkE2Emc(phone, strStringResource4, str, false, 0L, null, null, null, 0L, function0, null, 0, null, ComposableLambdaKt.rememberComposableLambda(1271792706, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt.PhoneOpsScreen.6.1.9
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                    invoke(rowScope, composer2, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope ListRow, Composer composer2, int i3) {
                                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                    if ((i3 & 17) == 16 && composer2.getSkipping()) {
                                        composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1271792706, i3, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous>.<anonymous> (PhoneOpsScreen.kt:119)");
                                    }
                                    if (z) {
                                        composer2.startReplaceGroup(-1872887068);
                                        RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.pill_unsupported, composer2, 0), ValueTone.Bad, composer2, 48, 0);
                                        composer2.endReplaceGroup();
                                    } else if (zContains) {
                                        composer2.startReplaceGroup(-1872883772);
                                        RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.pill_available, composer2, 0), ValueTone.Plain, composer2, 48, 0);
                                        composer2.endReplaceGroup();
                                    } else {
                                        composer2.startReplaceGroup(-1872880731);
                                        RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.settings_android, new Object[]{str8}, composer2, 0), null, composer2, 0, 2);
                                        composer2.endReplaceGroup();
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer, 54), composer, 6, 3072, 7672);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$7$lambda$6(Function1 function1) {
                            function1.invoke(Problem.SystemTooOld.INSTANCE);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$9$lambda$8(Function1 function1) {
                            function1.invoke(Problem.FocusMayLeak.INSTANCE);
                            return Unit.INSTANCE;
                        }
                    }

                    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$2, reason: invalid class name */
                    /* JADX INFO: compiled from: PhoneOpsScreen.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
                        final /* synthetic */ Function1<ShellTransport, Unit> $onSelectTransport;
                        final /* synthetic */ SystemStatus $status;

                        /* JADX WARN: Multi-variable type inference failed */
                        AnonymousClass2(Function1<? super ShellTransport, Unit> function1, SystemStatus systemStatus) {
                            this.$onSelectTransport = function1;
                            this.$status = systemStatus;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                            invoke(columnScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i & 17) == 16 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            int i2 = -1;
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-418274223, i, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous> (PhoneOpsScreen.kt:130)");
                            }
                            int i3 = 0;
                            final List listListOf = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(ShellTransport.Auto, StringResources_androidKt.stringResource(R.string.phone_transport_auto, composer, 0)), TuplesKt.to(ShellTransport.WirelessDebugging, StringResources_androidKt.stringResource(R.string.phone_transport_wireless, composer, 0)), TuplesKt.to(ShellTransport.Shizuku, StringResources_androidKt.stringResource(R.string.phone_transport_shizuku, composer, 0))});
                            List list = listListOf;
                            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                arrayList.add((String) ((Pair) it.next()).getSecond());
                            }
                            ArrayList arrayList2 = arrayList;
                            SystemStatus systemStatus = this.$status;
                            Iterator it2 = listListOf.iterator();
                            while (it2.hasNext()) {
                                if (((Pair) it2.next()).getFirst() == systemStatus.getShellTransport()) {
                                    i2 = i3;
                                    break;
                                }
                                i3++;
                            }
                            composer.startReplaceGroup(-1633490746);
                            boolean zChanged = composer.changed(this.$onSelectTransport) | composer.changed(listListOf);
                            final Function1 function1 = this.$onSelectTransport;
                            Object objRememberedValue = composer.rememberedValue();
                            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$2$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass2.invoke$lambda$3$lambda$2(function1, listListOf, ((Integer) obj).intValue());
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue);
                            }
                            Function1 function2 = (Function1) objRememberedValue;
                            composer.endReplaceGroup();
                            Modifier modifierM683padding3ABfNKs = PaddingKt.m683padding3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(12));
                            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                            Iterator it3 = list.iterator();
                            while (it3.hasNext()) {
                                arrayList3.add("phone-transport-" + ((ShellTransport) ((Pair) it3.next()).getFirst()).name());
                            }
                            ControlsKt.SegmentedControl(arrayList2, i2, function2, modifierM683padding3ABfNKs, arrayList3, composer, 3072, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$3$lambda$2(Function1 function1, List list, int i) {
                            function1.invoke(((Pair) list.get(i)).getFirst());
                            return Unit.INSTANCE;
                        }
                    }

                    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$4, reason: invalid class name */
                    /* JADX INFO: compiled from: PhoneOpsScreen.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass4 implements Function3<ColumnScope, Composer, Integer, Unit> {
                        final /* synthetic */ MutableState<Boolean> $confirmUnpair$delegate;
                        final /* synthetic */ Function0<Unit> $onRepair;
                        final /* synthetic */ SystemStatus $status;

                        AnonymousClass4(Function0<Unit> function0, SystemStatus systemStatus, MutableState<Boolean> mutableState) {
                            this.$onRepair = function0;
                            this.$status = systemStatus;
                            this.$confirmUnpair$delegate = mutableState;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                            invoke(columnScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                            boolean zBooleanValue;
                            Composer composer2;
                            long ink3;
                            Function0 function0;
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i & 17) == 16 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1333667175, i, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous> (PhoneOpsScreen.kt:172)");
                            }
                            RowsKt.m9161ListRowkE2Emc(MikaIcons.INSTANCE.getLink(), PhoneSetupCopy.INSTANCE.getREPAIR(), null, true, 0L, null, null, null, 0L, this.$onRepair, null, 0, null, ComposableSingletons$PhoneOpsScreenKt.INSTANCE.m8483getLambda$265371176$app_release(), composer, 3078, 3072, 7668);
                            Boolean wirelessPaired = this.$status.getWirelessPaired();
                            if (wirelessPaired != null) {
                                zBooleanValue = wirelessPaired.booleanValue();
                            } else {
                                zBooleanValue = !Intrinsics.areEqual(this.$status.getBuiltinShell(), BuiltinShellStatus.NotPaired.INSTANCE);
                            }
                            ImageVector close = MikaIcons.INSTANCE.getClose();
                            String unpair = PhoneSetupCopy.INSTANCE.getUNPAIR();
                            if (zBooleanValue) {
                                composer2 = composer;
                                composer2.startReplaceGroup(-1753887940);
                                ink3 = MikaTheme.INSTANCE.getColors(composer2, 6).getBad();
                            } else {
                                composer2 = composer;
                                composer2.startReplaceGroup(-1753887107);
                                ink3 = MikaTheme.INSTANCE.getColors(composer2, 6).getInk3();
                            }
                            composer.endReplaceGroup();
                            long j = ink3;
                            TileTone tileTone = zBooleanValue ? TileTone.Bad : TileTone.Neutral;
                            composer2.startReplaceGroup(-1753883511);
                            if (zBooleanValue) {
                                composer2.startReplaceGroup(5004770);
                                final MutableState mutableState = this.$confirmUnpair$delegate;
                                Object objRememberedValue = composer.rememberedValue();
                                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$4$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass4.invoke$lambda$1$lambda$0(mutableState);
                                        }
                                    };
                                    composer2.updateRememberedValue(objRememberedValue);
                                }
                                composer.endReplaceGroup();
                                function0 = (Function0) objRememberedValue;
                            } else {
                                function0 = null;
                            }
                            composer.endReplaceGroup();
                            RowsKt.m9161ListRowkE2Emc(close, unpair, null, false, j, tileTone, null, null, 0L, function0, null, 0, null, null, composer, 6, 0, 15820);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
                            PhoneOpsScreenKt.PhoneOpsScreen$lambda$12(mutableState, true);
                            return Unit.INSTANCE;
                        }
                    }

                    public final void invoke(ColumnScope PageScaffold, Composer composer3, int i13) {
                        Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
                        if ((i13 & 17) == 16 && composer3.getSkipping()) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-337422401, i13, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous> (PhoneOpsScreen.kt:63)");
                        }
                        RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.settings_status, composer3, 0), null, composer3, 0, 2);
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-681570868, true, new AnonymousClass1(status, check2, onProblem, function17, function18, androidRelease), composer3, 54), composer3, 48, 1);
                        if (status.getSdkInt() >= 31) {
                            RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.phone_transport_title, composer3, 0), null, composer3, 0, 2);
                            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-418274223, true, new AnonymousClass2(function19, status), composer3, 54), composer3, 48, 1);
                            RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.phone_transport_sub, composer3, 0), null, 0L, composer3, 0, 6);
                            final ShizukuPlatformState shizuku = status.getShizuku();
                            RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.phone_shizuku_group, composer3, 0), null, composer3, 0, 2);
                            final Function0<Unit> function110 = function17;
                            final Function0<Unit> function111 = function18;
                            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1197639878, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt.PhoneOpsScreen.6.3
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer4, Integer num) {
                                    invoke(columnScope, composer4, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(ColumnScope GroupCard, Composer composer4, int i14) {
                                    Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                                    if ((i14 & 17) == 16 && composer4.getSkipping()) {
                                        composer4.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1197639878, i14, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous> (PhoneOpsScreen.kt:148)");
                                    }
                                    RowsKt.m9161ListRowkE2Emc(MikaIcons.INSTANCE.getShield(), StringResources_androidKt.stringResource((!shizuku.getRunning() || shizuku.getPermissionGranted()) ? R.string.phone_shizuku_open_app : R.string.phone_shizuku_grant, composer4, 0), null, true, 0L, null, null, null, 0L, (shizuku.getInstalled() || shizuku.getRunning()) ? function110 : function111, TestTagKt.testTag(Modifier.INSTANCE, "phone-shizuku-action"), 0, null, ComposableSingletons$PhoneOpsScreenKt.INSTANCE.m8481getLambda$129343879$app_release(), composer4, 3078, 3078, 6644);
                                    if (!shizuku.getInstalled() || !shizuku.getRunning()) {
                                        RowsKt.m9161ListRowkE2Emc(MikaIcons.INSTANCE.getBook(), StringResources_androidKt.stringResource(R.string.phone_shizuku_guide, composer4, 0), null, false, 0L, null, null, null, 0L, function111, TestTagKt.testTag(Modifier.INSTANCE, "phone-shizuku-guide"), 0, null, ComposableSingletons$PhoneOpsScreenKt.INSTANCE.m8485getLambda$75919660$app_release(), composer4, 6, 3078, 6652);
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer3, 54), composer3, 48, 1);
                            RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.phone_shizuku_footer, composer3, 0), null, 0L, composer3, 0, 6);
                            RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.phone_channel, composer3, 0), null, composer3, 0, 2);
                            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1333667175, true, new AnonymousClass4(onRepair, status, mutableState), composer3, 54), composer3, 48, 1);
                            float f = 16;
                            RowsKt.DetailNote(PhoneSetupCopy.INSTANCE.usageSummary(status.getHelperRestart()), PhoneSetupCopy.INSTANCE.usageNote(status.getHelperRestart()), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m6302constructorimpl(f), 0.0f, Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(12), 2, null), composer3, 384, 0);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer2, 54), composer2, ((i12 >> 12) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                if (PhoneOpsScreen$lambda$11(mutableState)) {
                    composer2.startReplaceGroup(5004770);
                    objRememberedValue3 = composer2.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        mutableState2 = mutableState;
                        objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return PhoneOpsScreenKt.PhoneOpsScreen$lambda$14$lambda$13(mutableState2);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue3);
                    } else {
                        mutableState2 = mutableState;
                    }
                    composer2.endReplaceGroup();
                    DialogKt.MikaDialog((Function0) objRememberedValue3, null, ComposableSingletons$PhoneOpsScreenKt.INSTANCE.m8480getLambda$1092971294$app_release(), ComposableSingletons$PhoneOpsScreenKt.INSTANCE.m8482getLambda$2129981695$app_release(), ComposableLambdaKt.rememberComposableLambda(1127975200, true, new AnonymousClass8(onUnpair, mutableState2), composer2, 54), ComposableLambdaKt.rememberComposableLambda(90964799, true, new AnonymousClass9(mutableState2), composer2, 54), null, composer2, 224646, 66);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function8 = function4;
                function9 = function5;
                function10 = function6;
                function11 = function16;
            } else {
                if (i10 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue7 = new Function1() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return PhoneOpsScreenKt.PhoneOpsScreen$lambda$1$lambda$0((ShellTransport) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function4 = (Function1) objRememberedValue7;
                } else {
                    function4 = function1;
                }
                if (i4 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function5 = (Function0) objRememberedValue6;
                } else {
                    function5 = function0;
                }
                if (i6 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function6 = (Function0) objRememberedValue5;
                } else {
                    function6 = function2;
                }
                if (i8 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    function7 = (Function0) objRememberedValue4;
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    function7 = function3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(456916262, i3, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen (PhoneOpsScreen.kt:58)");
                }
                Lifecycle.Event event3 = Lifecycle.Event.ON_RESUME;
                composerStartRestartGroup.startReplaceGroup(5004770);
                if ((1879048192 & i3) == 536870912) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PhoneOpsScreenKt.PhoneOpsScreen$lambda$9$lambda$8(function7);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PhoneOpsScreenKt.PhoneOpsScreen$lambda$9$lambda$8(function7);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                int i13 = i3;
                Function0<Unit> function110 = function7;
                LifecycleEffectKt.LifecycleEventEffect(event3, null, (Function0) objRememberedValue, composerStartRestartGroup, 6, 2);
                final Prerequisites.Check check3 = Prerequisites.INSTANCE.check(status, true);
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                mutableState = (MutableState) objRememberedValue2;
                composerStartRestartGroup.endReplaceGroup();
                String strStringResource3 = StringResources_androidKt.stringResource(R.string.settings_phone_ops, composerStartRestartGroup, 0);
                final Function0<Unit> function111 = function5;
                final Function0<Unit> function112 = function6;
                composer2 = composerStartRestartGroup;
                final Function1<? super ShellTransport, Unit> function113 = function4;
                PageKt.PageScaffold(strStringResource3, onBack, null, null, null, ComposableLambdaKt.rememberComposableLambda(-337422401, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt.PhoneOpsScreen.6
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                        invoke(columnScope, composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$1, reason: invalid class name */
                    /* JADX INFO: compiled from: PhoneOpsScreen.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
                        final /* synthetic */ String $androidRelease;
                        final /* synthetic */ Prerequisites.Check $check;
                        final /* synthetic */ Function0<Unit> $onGrantShizuku;
                        final /* synthetic */ Function0<Unit> $onOpenShizukuGuide;
                        final /* synthetic */ Function1<Problem, Unit> $onProblem;
                        final /* synthetic */ SystemStatus $status;

                        /* JADX WARN: Multi-variable type inference failed */
                        AnonymousClass1(SystemStatus systemStatus, Prerequisites.Check check, Function1<? super Problem, Unit> function1, Function0<Unit> function0, Function0<Unit> function2, String str) {
                            this.$status = systemStatus;
                            this.$check = check;
                            this.$onProblem = function1;
                            this.$onGrantShizuku = function0;
                            this.$onOpenShizukuGuide = function2;
                            this.$androidRelease = str;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                            invoke(columnScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$3$lambda$2$lambda$1(Function1 function1, Problem problem) {
                            function1.invoke(problem);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$5$lambda$4(Function1 function1, BuiltinShellStatus builtinShellStatus) {
                            function1.invoke(new Problem.PhoneHelper(builtinShellStatus));
                            return Unit.INSTANCE;
                        }

                        /* JADX WARN: Code duplicated, block: B:101:0x035e  */
                        /* JADX WARN: Code duplicated, block: B:107:? A[RETURN, SYNTHETIC] */
                        /* JADX WARN: Code duplicated, block: B:84:0x02ba  */
                        /* JADX WARN: Code duplicated, block: B:88:0x02d9  */
                        /* JADX WARN: Code duplicated, block: B:91:0x02ec A[DONT_INVERT] */
                        /* JADX WARN: Code duplicated, block: B:92:0x02ee  */
                        /* JADX WARN: Code duplicated, block: B:96:0x030d  */
                        /* JADX WARN: Code duplicated, block: B:98:0x031e  */
                        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                            Function0 function0;
                            Object next;
                            Function0 function1;
                            String str;
                            String strStringResource;
                            boolean zChanged;
                            final Function1 function2;
                            Object objRememberedValue;
                            Function0 function3;
                            boolean zChanged2;
                            final Function1 function4;
                            Object objRememberedValue2;
                            int i2;
                            final ValueTone valueTone;
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i & 17) == 16 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-681570868, i, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous> (PhoneOpsScreen.kt:65)");
                            }
                            Pair<String, ValueTone> pairAccessibilityValue = StatusCopy.INSTANCE.accessibilityValue(this.$status.getAccessibility());
                            final String strComponent1 = pairAccessibilityValue.component1();
                            final ValueTone valueToneComponent2 = pairAccessibilityValue.component2();
                            ImageVector hand = MikaIcons.INSTANCE.getHand();
                            String strStringResource2 = StringResources_androidKt.stringResource(R.string.settings_a11y, composer, 0);
                            Iterator<T> it = this.$check.getProblems().iterator();
                            do {
                                function0 = null;
                                if (!it.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it.next();
                            } while (!(((Problem) next) instanceof Problem.Accessibility));
                            final Problem problem = (Problem) next;
                            composer.startReplaceGroup(2140401317);
                            if (problem == null) {
                                function1 = null;
                            } else {
                                final Function1 function5 = this.$onProblem;
                                composer.startReplaceGroup(-1633490746);
                                boolean zChanged3 = composer.changed(function5) | composer.changedInstance(problem);
                                Object objRememberedValue3 = composer.rememberedValue();
                                if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$1$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass1.invoke$lambda$3$lambda$2$lambda$1(function5, problem);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue3);
                                }
                                composer.endReplaceGroup();
                                function1 = (Function0) objRememberedValue3;
                            }
                            composer.endReplaceGroup();
                            RowsKt.m9161ListRowkE2Emc(hand, strStringResource2, null, true, 0L, null, null, null, 0L, function1, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-910779509, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt.PhoneOpsScreen.6.1.3
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                    invoke(rowScope, composer2, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope ListRow, Composer composer2, int i3) {
                                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                    if ((i3 & 17) == 16 && composer2.getSkipping()) {
                                        composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-910779509, i3, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous>.<anonymous> (PhoneOpsScreen.kt:69)");
                                    }
                                    RowsKt.RowValue(strComponent1, valueToneComponent2, composer2, 0, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer, 54), composer, 3078, 3072, 7668);
                            composer.startReplaceGroup(2140407507);
                            if (this.$status.getSdkInt() >= 31) {
                                final BuiltinShellStatus builtinShell = this.$status.getBuiltinShell();
                                Pair<String, ValueTone> pairStatusValue = PhoneSetupCopy.INSTANCE.statusValue(builtinShell);
                                final String strComponent2 = pairStatusValue.component1();
                                final ValueTone valueToneComponent3 = pairStatusValue.component2();
                                final boolean zCanReconnect = PhoneSetupCopy.INSTANCE.canReconnect(builtinShell);
                                ImageVector link = MikaIcons.INSTANCE.getLink();
                                String row_title = PhoneSetupCopy.INSTANCE.getROW_TITLE();
                                String title = (zCanReconnect && (builtinShell instanceof BuiltinShellStatus.Failed)) ? PhoneSetupCopy.INSTANCE.failure(((BuiltinShellStatus.Failed) builtinShell).getReason()).getTitle() : null;
                                composer.startReplaceGroup(-1633490746);
                                boolean zChanged4 = composer.changed(this.$onProblem) | composer.changedInstance(builtinShell);
                                final Function1 function6 = this.$onProblem;
                                Object objRememberedValue4 = composer.rememberedValue();
                                if (zChanged4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$1$$ExternalSyntheticLambda1
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass1.invoke$lambda$5$lambda$4(function6, builtinShell);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue4);
                                }
                                composer.endReplaceGroup();
                                RowsKt.m9161ListRowkE2Emc(link, row_title, title, false, 0L, null, null, null, 0L, (Function0) objRememberedValue4, null, 0, null, ComposableLambdaKt.rememberComposableLambda(717175910, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt.PhoneOpsScreen.6.1.5
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                        invoke(rowScope, composer2, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(RowScope ListRow, Composer composer2, int i3) {
                                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                        if ((i3 & 17) == 16 && composer2.getSkipping()) {
                                            composer2.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(717175910, i3, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous>.<anonymous> (PhoneOpsScreen.kt:80)");
                                        }
                                        if (zCanReconnect) {
                                            composer2.startReplaceGroup(2011282744);
                                            RowsKt.RowValue(PhoneSetupCopy.INSTANCE.getRECONNECT(), ValueTone.Link, composer2, 48, 0);
                                        } else {
                                            composer2.startReplaceGroup(2011284508);
                                            RowsKt.RowValue(strComponent2, valueToneComponent3, composer2, 0, 0);
                                        }
                                        composer2.endReplaceGroup();
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer, 54), composer, 6, 3072, 7672);
                                ShizukuPlatformState shizuku = this.$status.getShizuku();
                                if (!shizuku.getInstalled()) {
                                    i2 = R.string.phone_shizuku_not_installed;
                                } else if (shizuku.getRunning()) {
                                    i2 = !shizuku.getPermissionGranted() ? R.string.phone_shizuku_perm_needed : R.string.phone_shizuku_ready;
                                } else {
                                    i2 = R.string.phone_shizuku_not_running;
                                }
                                final String strStringResource3 = StringResources_androidKt.stringResource(i2, composer, 0);
                                if (shizuku.getReady()) {
                                    valueTone = ValueTone.Ok;
                                } else {
                                    valueTone = ((shizuku.getPermissionGranted() || !shizuku.getRunning()) && this.$status.getShellTransport() != ShellTransport.Shizuku) ? ValueTone.Plain : ValueTone.Bad;
                                }
                                RowsKt.m9161ListRowkE2Emc(MikaIcons.INSTANCE.getShield(), StringResources_androidKt.stringResource(R.string.phone_shizuku_group, composer, 0), null, false, 0L, null, null, null, 0L, (shizuku.getInstalled() || shizuku.getRunning()) ? this.$onGrantShizuku : this.$onOpenShizukuGuide, TestTagKt.testTag(Modifier.INSTANCE, "phone-shizuku-status"), 0, null, ComposableLambdaKt.rememberComposableLambda(-1808765859, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt.PhoneOpsScreen.6.1.6
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                        invoke(rowScope, composer2, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(RowScope ListRow, Composer composer2, int i3) {
                                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                        if ((i3 & 17) == 16 && composer2.getSkipping()) {
                                            composer2.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1808765859, i3, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous>.<anonymous> (PhoneOpsScreen.kt:102)");
                                        }
                                        RowsKt.RowValue(strStringResource3, valueTone, composer2, 0, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer, 54), composer, 390, 3078, 6648);
                            }
                            composer.endReplaceGroup();
                            final boolean z = this.$status.getSdkInt() < 31;
                            final boolean zContains = this.$check.getProblems().contains(Problem.FocusMayLeak.INSTANCE);
                            ImageVector phone = MikaIcons.INSTANCE.getPhone();
                            String strStringResource4 = StringResources_androidKt.stringResource(R.string.settings_system_version, composer, 0);
                            if (!z) {
                                if (zContains) {
                                    composer.startReplaceGroup(2140478635);
                                    strStringResource = StringResources_androidKt.stringResource(R.string.settings_android_focus, new Object[]{this.$androidRelease}, composer, 0);
                                    composer.endReplaceGroup();
                                } else {
                                    composer.startReplaceGroup(1930417681);
                                    composer.endReplaceGroup();
                                    str = null;
                                }
                                if (z) {
                                    if (zContains) {
                                        composer.startReplaceGroup(1930579347);
                                        composer.startReplaceGroup(5004770);
                                        zChanged = composer.changed(this.$onProblem);
                                        function2 = this.$onProblem;
                                        objRememberedValue = composer.rememberedValue();
                                        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$1$$ExternalSyntheticLambda3
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass1.invoke$lambda$9$lambda$8(function2);
                                                }
                                            };
                                            composer.updateRememberedValue(objRememberedValue);
                                        }
                                        function3 = (Function0) objRememberedValue;
                                        composer.endReplaceGroup();
                                        composer.endReplaceGroup();
                                    } else {
                                        composer.startReplaceGroup(1930642865);
                                        composer.endReplaceGroup();
                                    }
                                    final String str8 = this.$androidRelease;
                                    RowsKt.m9161ListRowkE2Emc(phone, strStringResource4, str, false, 0L, null, null, null, 0L, function0, null, 0, null, ComposableLambdaKt.rememberComposableLambda(1271792706, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt.PhoneOpsScreen.6.1.9
                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                            invoke(rowScope, composer2, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(RowScope ListRow, Composer composer2, int i3) {
                                            Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                            if ((i3 & 17) == 16 && composer2.getSkipping()) {
                                                composer2.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(1271792706, i3, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous>.<anonymous> (PhoneOpsScreen.kt:119)");
                                            }
                                            if (z) {
                                                composer2.startReplaceGroup(-1872887068);
                                                RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.pill_unsupported, composer2, 0), ValueTone.Bad, composer2, 48, 0);
                                                composer2.endReplaceGroup();
                                            } else if (zContains) {
                                                composer2.startReplaceGroup(-1872883772);
                                                RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.pill_available, composer2, 0), ValueTone.Plain, composer2, 48, 0);
                                                composer2.endReplaceGroup();
                                            } else {
                                                composer2.startReplaceGroup(-1872880731);
                                                RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.settings_android, new Object[]{str8}, composer2, 0), null, composer2, 0, 2);
                                                composer2.endReplaceGroup();
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }, composer, 54), composer, 6, 3072, 7672);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                                composer.startReplaceGroup(1930505939);
                                composer.startReplaceGroup(5004770);
                                zChanged2 = composer.changed(this.$onProblem);
                                function4 = this.$onProblem;
                                objRememberedValue2 = composer.rememberedValue();
                                if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$1$$ExternalSyntheticLambda2
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass1.invoke$lambda$7$lambda$6(function4);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue2);
                                }
                                function3 = (Function0) objRememberedValue2;
                                composer.endReplaceGroup();
                                composer.endReplaceGroup();
                                function0 = function3;
                                final String str9 = this.$androidRelease;
                                RowsKt.m9161ListRowkE2Emc(phone, strStringResource4, str, false, 0L, null, null, null, 0L, function0, null, 0, null, ComposableLambdaKt.rememberComposableLambda(1271792706, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt.PhoneOpsScreen.6.1.9
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                        invoke(rowScope, composer2, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(RowScope ListRow, Composer composer2, int i3) {
                                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                        if ((i3 & 17) == 16 && composer2.getSkipping()) {
                                            composer2.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1271792706, i3, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous>.<anonymous> (PhoneOpsScreen.kt:119)");
                                        }
                                        if (z) {
                                            composer2.startReplaceGroup(-1872887068);
                                            RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.pill_unsupported, composer2, 0), ValueTone.Bad, composer2, 48, 0);
                                            composer2.endReplaceGroup();
                                        } else if (zContains) {
                                            composer2.startReplaceGroup(-1872883772);
                                            RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.pill_available, composer2, 0), ValueTone.Plain, composer2, 48, 0);
                                            composer2.endReplaceGroup();
                                        } else {
                                            composer2.startReplaceGroup(-1872880731);
                                            RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.settings_android, new Object[]{str9}, composer2, 0), null, composer2, 0, 2);
                                            composer2.endReplaceGroup();
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer, 54), composer, 6, 3072, 7672);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                            composer.startReplaceGroup(2140475621);
                            strStringResource = StringResources_androidKt.stringResource(R.string.settings_android, new Object[]{this.$androidRelease}, composer, 0);
                            composer.endReplaceGroup();
                            str = strStringResource;
                            if (z) {
                                if (zContains) {
                                    composer.startReplaceGroup(1930579347);
                                    composer.startReplaceGroup(5004770);
                                    zChanged = composer.changed(this.$onProblem);
                                    function2 = this.$onProblem;
                                    objRememberedValue = composer.rememberedValue();
                                    if (zChanged) {
                                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$1$$ExternalSyntheticLambda3
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass1.invoke$lambda$9$lambda$8(function2);
                                            }
                                        };
                                        composer.updateRememberedValue(objRememberedValue);
                                    } else {
                                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$1$$ExternalSyntheticLambda3
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass1.invoke$lambda$9$lambda$8(function2);
                                            }
                                        };
                                        composer.updateRememberedValue(objRememberedValue);
                                    }
                                    function3 = (Function0) objRememberedValue;
                                    composer.endReplaceGroup();
                                    composer.endReplaceGroup();
                                } else {
                                    composer.startReplaceGroup(1930642865);
                                    composer.endReplaceGroup();
                                }
                                final String str10 = this.$androidRelease;
                                RowsKt.m9161ListRowkE2Emc(phone, strStringResource4, str, false, 0L, null, null, null, 0L, function0, null, 0, null, ComposableLambdaKt.rememberComposableLambda(1271792706, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt.PhoneOpsScreen.6.1.9
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                        invoke(rowScope, composer2, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(RowScope ListRow, Composer composer2, int i3) {
                                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                        if ((i3 & 17) == 16 && composer2.getSkipping()) {
                                            composer2.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1271792706, i3, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous>.<anonymous> (PhoneOpsScreen.kt:119)");
                                        }
                                        if (z) {
                                            composer2.startReplaceGroup(-1872887068);
                                            RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.pill_unsupported, composer2, 0), ValueTone.Bad, composer2, 48, 0);
                                            composer2.endReplaceGroup();
                                        } else if (zContains) {
                                            composer2.startReplaceGroup(-1872883772);
                                            RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.pill_available, composer2, 0), ValueTone.Plain, composer2, 48, 0);
                                            composer2.endReplaceGroup();
                                        } else {
                                            composer2.startReplaceGroup(-1872880731);
                                            RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.settings_android, new Object[]{str10}, composer2, 0), null, composer2, 0, 2);
                                            composer2.endReplaceGroup();
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer, 54), composer, 6, 3072, 7672);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                            composer.startReplaceGroup(1930505939);
                            composer.startReplaceGroup(5004770);
                            zChanged2 = composer.changed(this.$onProblem);
                            function4 = this.$onProblem;
                            objRememberedValue2 = composer.rememberedValue();
                            if (zChanged2) {
                                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$1$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass1.invoke$lambda$7$lambda$6(function4);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue2);
                            } else {
                                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$1$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass1.invoke$lambda$7$lambda$6(function4);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue2);
                            }
                            function3 = (Function0) objRememberedValue2;
                            composer.endReplaceGroup();
                            composer.endReplaceGroup();
                            function0 = function3;
                            final String str11 = this.$androidRelease;
                            RowsKt.m9161ListRowkE2Emc(phone, strStringResource4, str, false, 0L, null, null, null, 0L, function0, null, 0, null, ComposableLambdaKt.rememberComposableLambda(1271792706, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt.PhoneOpsScreen.6.1.9
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                    invoke(rowScope, composer2, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope ListRow, Composer composer2, int i3) {
                                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                    if ((i3 & 17) == 16 && composer2.getSkipping()) {
                                        composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1271792706, i3, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous>.<anonymous> (PhoneOpsScreen.kt:119)");
                                    }
                                    if (z) {
                                        composer2.startReplaceGroup(-1872887068);
                                        RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.pill_unsupported, composer2, 0), ValueTone.Bad, composer2, 48, 0);
                                        composer2.endReplaceGroup();
                                    } else if (zContains) {
                                        composer2.startReplaceGroup(-1872883772);
                                        RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.pill_available, composer2, 0), ValueTone.Plain, composer2, 48, 0);
                                        composer2.endReplaceGroup();
                                    } else {
                                        composer2.startReplaceGroup(-1872880731);
                                        RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.settings_android, new Object[]{str11}, composer2, 0), null, composer2, 0, 2);
                                        composer2.endReplaceGroup();
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer, 54), composer, 6, 3072, 7672);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$7$lambda$6(Function1 function1) {
                            function1.invoke(Problem.SystemTooOld.INSTANCE);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$9$lambda$8(Function1 function1) {
                            function1.invoke(Problem.FocusMayLeak.INSTANCE);
                            return Unit.INSTANCE;
                        }
                    }

                    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$2, reason: invalid class name */
                    /* JADX INFO: compiled from: PhoneOpsScreen.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
                        final /* synthetic */ Function1<ShellTransport, Unit> $onSelectTransport;
                        final /* synthetic */ SystemStatus $status;

                        /* JADX WARN: Multi-variable type inference failed */
                        AnonymousClass2(Function1<? super ShellTransport, Unit> function1, SystemStatus systemStatus) {
                            this.$onSelectTransport = function1;
                            this.$status = systemStatus;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                            invoke(columnScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i & 17) == 16 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            int i2 = -1;
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-418274223, i, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous> (PhoneOpsScreen.kt:130)");
                            }
                            int i3 = 0;
                            final List listListOf = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(ShellTransport.Auto, StringResources_androidKt.stringResource(R.string.phone_transport_auto, composer, 0)), TuplesKt.to(ShellTransport.WirelessDebugging, StringResources_androidKt.stringResource(R.string.phone_transport_wireless, composer, 0)), TuplesKt.to(ShellTransport.Shizuku, StringResources_androidKt.stringResource(R.string.phone_transport_shizuku, composer, 0))});
                            List list = listListOf;
                            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                arrayList.add((String) ((Pair) it.next()).getSecond());
                            }
                            ArrayList arrayList2 = arrayList;
                            SystemStatus systemStatus = this.$status;
                            Iterator it2 = listListOf.iterator();
                            while (it2.hasNext()) {
                                if (((Pair) it2.next()).getFirst() == systemStatus.getShellTransport()) {
                                    i2 = i3;
                                    break;
                                }
                                i3++;
                            }
                            composer.startReplaceGroup(-1633490746);
                            boolean zChanged = composer.changed(this.$onSelectTransport) | composer.changed(listListOf);
                            final Function1 function1 = this.$onSelectTransport;
                            Object objRememberedValue = composer.rememberedValue();
                            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$2$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass2.invoke$lambda$3$lambda$2(function1, listListOf, ((Integer) obj).intValue());
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue);
                            }
                            Function1 function2 = (Function1) objRememberedValue;
                            composer.endReplaceGroup();
                            Modifier modifierM683padding3ABfNKs = PaddingKt.m683padding3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(12));
                            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                            Iterator it3 = list.iterator();
                            while (it3.hasNext()) {
                                arrayList3.add("phone-transport-" + ((ShellTransport) ((Pair) it3.next()).getFirst()).name());
                            }
                            ControlsKt.SegmentedControl(arrayList2, i2, function2, modifierM683padding3ABfNKs, arrayList3, composer, 3072, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$3$lambda$2(Function1 function1, List list, int i) {
                            function1.invoke(((Pair) list.get(i)).getFirst());
                            return Unit.INSTANCE;
                        }
                    }

                    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$4, reason: invalid class name */
                    /* JADX INFO: compiled from: PhoneOpsScreen.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass4 implements Function3<ColumnScope, Composer, Integer, Unit> {
                        final /* synthetic */ MutableState<Boolean> $confirmUnpair$delegate;
                        final /* synthetic */ Function0<Unit> $onRepair;
                        final /* synthetic */ SystemStatus $status;

                        AnonymousClass4(Function0<Unit> function0, SystemStatus systemStatus, MutableState<Boolean> mutableState) {
                            this.$onRepair = function0;
                            this.$status = systemStatus;
                            this.$confirmUnpair$delegate = mutableState;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                            invoke(columnScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                            boolean zBooleanValue;
                            Composer composer2;
                            long ink3;
                            Function0 function0;
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i & 17) == 16 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1333667175, i, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous> (PhoneOpsScreen.kt:172)");
                            }
                            RowsKt.m9161ListRowkE2Emc(MikaIcons.INSTANCE.getLink(), PhoneSetupCopy.INSTANCE.getREPAIR(), null, true, 0L, null, null, null, 0L, this.$onRepair, null, 0, null, ComposableSingletons$PhoneOpsScreenKt.INSTANCE.m8483getLambda$265371176$app_release(), composer, 3078, 3072, 7668);
                            Boolean wirelessPaired = this.$status.getWirelessPaired();
                            if (wirelessPaired != null) {
                                zBooleanValue = wirelessPaired.booleanValue();
                            } else {
                                zBooleanValue = !Intrinsics.areEqual(this.$status.getBuiltinShell(), BuiltinShellStatus.NotPaired.INSTANCE);
                            }
                            ImageVector close = MikaIcons.INSTANCE.getClose();
                            String unpair = PhoneSetupCopy.INSTANCE.getUNPAIR();
                            if (zBooleanValue) {
                                composer2 = composer;
                                composer2.startReplaceGroup(-1753887940);
                                ink3 = MikaTheme.INSTANCE.getColors(composer2, 6).getBad();
                            } else {
                                composer2 = composer;
                                composer2.startReplaceGroup(-1753887107);
                                ink3 = MikaTheme.INSTANCE.getColors(composer2, 6).getInk3();
                            }
                            composer.endReplaceGroup();
                            long j = ink3;
                            TileTone tileTone = zBooleanValue ? TileTone.Bad : TileTone.Neutral;
                            composer2.startReplaceGroup(-1753883511);
                            if (zBooleanValue) {
                                composer2.startReplaceGroup(5004770);
                                final MutableState mutableState = this.$confirmUnpair$delegate;
                                Object objRememberedValue = composer.rememberedValue();
                                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$4$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass4.invoke$lambda$1$lambda$0(mutableState);
                                        }
                                    };
                                    composer2.updateRememberedValue(objRememberedValue);
                                }
                                composer.endReplaceGroup();
                                function0 = (Function0) objRememberedValue;
                            } else {
                                function0 = null;
                            }
                            composer.endReplaceGroup();
                            RowsKt.m9161ListRowkE2Emc(close, unpair, null, false, j, tileTone, null, null, 0L, function0, null, 0, null, null, composer, 6, 0, 15820);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
                            PhoneOpsScreenKt.PhoneOpsScreen$lambda$12(mutableState, true);
                            return Unit.INSTANCE;
                        }
                    }

                    public final void invoke(ColumnScope PageScaffold, Composer composer3, int i14) {
                        Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
                        if ((i14 & 17) == 16 && composer3.getSkipping()) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-337422401, i14, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous> (PhoneOpsScreen.kt:63)");
                        }
                        RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.settings_status, composer3, 0), null, composer3, 0, 2);
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-681570868, true, new AnonymousClass1(status, check3, onProblem, function111, function112, androidRelease), composer3, 54), composer3, 48, 1);
                        if (status.getSdkInt() >= 31) {
                            RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.phone_transport_title, composer3, 0), null, composer3, 0, 2);
                            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-418274223, true, new AnonymousClass2(function113, status), composer3, 54), composer3, 48, 1);
                            RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.phone_transport_sub, composer3, 0), null, 0L, composer3, 0, 6);
                            final ShizukuPlatformState shizuku = status.getShizuku();
                            RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.phone_shizuku_group, composer3, 0), null, composer3, 0, 2);
                            final Function0<Unit> function114 = function111;
                            final Function0<Unit> function115 = function112;
                            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1197639878, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt.PhoneOpsScreen.6.3
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer4, Integer num) {
                                    invoke(columnScope, composer4, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(ColumnScope GroupCard, Composer composer4, int i15) {
                                    Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                                    if ((i15 & 17) == 16 && composer4.getSkipping()) {
                                        composer4.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1197639878, i15, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous> (PhoneOpsScreen.kt:148)");
                                    }
                                    RowsKt.m9161ListRowkE2Emc(MikaIcons.INSTANCE.getShield(), StringResources_androidKt.stringResource((!shizuku.getRunning() || shizuku.getPermissionGranted()) ? R.string.phone_shizuku_open_app : R.string.phone_shizuku_grant, composer4, 0), null, true, 0L, null, null, null, 0L, (shizuku.getInstalled() || shizuku.getRunning()) ? function114 : function115, TestTagKt.testTag(Modifier.INSTANCE, "phone-shizuku-action"), 0, null, ComposableSingletons$PhoneOpsScreenKt.INSTANCE.m8481getLambda$129343879$app_release(), composer4, 3078, 3078, 6644);
                                    if (!shizuku.getInstalled() || !shizuku.getRunning()) {
                                        RowsKt.m9161ListRowkE2Emc(MikaIcons.INSTANCE.getBook(), StringResources_androidKt.stringResource(R.string.phone_shizuku_guide, composer4, 0), null, false, 0L, null, null, null, 0L, function115, TestTagKt.testTag(Modifier.INSTANCE, "phone-shizuku-guide"), 0, null, ComposableSingletons$PhoneOpsScreenKt.INSTANCE.m8485getLambda$75919660$app_release(), composer4, 6, 3078, 6652);
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer3, 54), composer3, 48, 1);
                            RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.phone_shizuku_footer, composer3, 0), null, 0L, composer3, 0, 6);
                            RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.phone_channel, composer3, 0), null, composer3, 0, 2);
                            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1333667175, true, new AnonymousClass4(onRepair, status, mutableState), composer3, 54), composer3, 48, 1);
                            float f = 16;
                            RowsKt.DetailNote(PhoneSetupCopy.INSTANCE.usageSummary(status.getHelperRestart()), PhoneSetupCopy.INSTANCE.usageNote(status.getHelperRestart()), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m6302constructorimpl(f), 0.0f, Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(12), 2, null), composer3, 384, 0);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer2, 54), composer2, ((i13 >> 12) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                if (PhoneOpsScreen$lambda$11(mutableState)) {
                    composer2.startReplaceGroup(5004770);
                    objRememberedValue3 = composer2.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        mutableState2 = mutableState;
                        objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return PhoneOpsScreenKt.PhoneOpsScreen$lambda$14$lambda$13(mutableState2);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue3);
                    } else {
                        mutableState2 = mutableState;
                    }
                    composer2.endReplaceGroup();
                    DialogKt.MikaDialog((Function0) objRememberedValue3, null, ComposableSingletons$PhoneOpsScreenKt.INSTANCE.m8480getLambda$1092971294$app_release(), ComposableSingletons$PhoneOpsScreenKt.INSTANCE.m8482getLambda$2129981695$app_release(), ComposableLambdaKt.rememberComposableLambda(1127975200, true, new AnonymousClass8(onUnpair, mutableState2), composer2, 54), ComposableLambdaKt.rememberComposableLambda(90964799, true, new AnonymousClass9(mutableState2), composer2, 54), null, composer2, 224646, 66);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function8 = function4;
                function9 = function5;
                function10 = function6;
                function11 = function110;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PhoneOpsScreenKt.PhoneOpsScreen$lambda$15(status, androidRelease, onProblem, onRepair, onUnpair, onBack, function8, function9, function10, function11, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 1572864;
        i4 = i2 & 128;
        if (i4 != 0) {
            if ((12582912 & i) == 0) {
                if (composerStartRestartGroup.changedInstance(function0)) {
                    i5 = 8388608;
                } else {
                    i5 = 4194304;
                }
                i3 |= i5;
            }
            i6 = i2 & 256;
            if (i6 != 0) {
                i3 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (composerStartRestartGroup.changedInstance(function2)) {
                    i7 = 67108864;
                } else {
                    i7 = 33554432;
                }
                i3 |= i7;
            }
            i8 = i2 & 512;
            if (i8 != 0) {
                i3 |= LZMA2Options.DICT_SIZE_MAX;
            } else if ((i & LZMA2Options.DICT_SIZE_MAX) == 0) {
                if (composerStartRestartGroup.changedInstance(function3)) {
                    i9 = 536870912;
                } else {
                    i9 = 268435456;
                }
                i3 |= i9;
            }
            if ((i3 & 306783379) == 306783378) {
                if (i10 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue7 = new Function1() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return PhoneOpsScreenKt.PhoneOpsScreen$lambda$1$lambda$0((ShellTransport) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function4 = (Function1) objRememberedValue7;
                } else {
                    function4 = function1;
                }
                if (i4 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function5 = (Function0) objRememberedValue6;
                } else {
                    function5 = function0;
                }
                if (i6 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function6 = (Function0) objRememberedValue5;
                } else {
                    function6 = function2;
                }
                if (i8 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    function7 = (Function0) objRememberedValue4;
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    function7 = function3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(456916262, i3, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen (PhoneOpsScreen.kt:58)");
                }
                Lifecycle.Event event4 = Lifecycle.Event.ON_RESUME;
                composerStartRestartGroup.startReplaceGroup(5004770);
                if ((1879048192 & i3) == 536870912) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PhoneOpsScreenKt.PhoneOpsScreen$lambda$9$lambda$8(function7);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PhoneOpsScreenKt.PhoneOpsScreen$lambda$9$lambda$8(function7);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                int i14 = i3;
                Function0<Unit> function114 = function7;
                LifecycleEffectKt.LifecycleEventEffect(event4, null, (Function0) objRememberedValue, composerStartRestartGroup, 6, 2);
                final Prerequisites.Check check4 = Prerequisites.INSTANCE.check(status, true);
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                mutableState = (MutableState) objRememberedValue2;
                composerStartRestartGroup.endReplaceGroup();
                String strStringResource4 = StringResources_androidKt.stringResource(R.string.settings_phone_ops, composerStartRestartGroup, 0);
                final Function0<Unit> function115 = function5;
                final Function0<Unit> function116 = function6;
                composer2 = composerStartRestartGroup;
                final Function1<? super ShellTransport, Unit> function117 = function4;
                PageKt.PageScaffold(strStringResource4, onBack, null, null, null, ComposableLambdaKt.rememberComposableLambda(-337422401, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt.PhoneOpsScreen.6
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                        invoke(columnScope, composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$1, reason: invalid class name */
                    /* JADX INFO: compiled from: PhoneOpsScreen.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
                        final /* synthetic */ String $androidRelease;
                        final /* synthetic */ Prerequisites.Check $check;
                        final /* synthetic */ Function0<Unit> $onGrantShizuku;
                        final /* synthetic */ Function0<Unit> $onOpenShizukuGuide;
                        final /* synthetic */ Function1<Problem, Unit> $onProblem;
                        final /* synthetic */ SystemStatus $status;

                        /* JADX WARN: Multi-variable type inference failed */
                        AnonymousClass1(SystemStatus systemStatus, Prerequisites.Check check, Function1<? super Problem, Unit> function1, Function0<Unit> function0, Function0<Unit> function2, String str) {
                            this.$status = systemStatus;
                            this.$check = check;
                            this.$onProblem = function1;
                            this.$onGrantShizuku = function0;
                            this.$onOpenShizukuGuide = function2;
                            this.$androidRelease = str;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                            invoke(columnScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$3$lambda$2$lambda$1(Function1 function1, Problem problem) {
                            function1.invoke(problem);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$5$lambda$4(Function1 function1, BuiltinShellStatus builtinShellStatus) {
                            function1.invoke(new Problem.PhoneHelper(builtinShellStatus));
                            return Unit.INSTANCE;
                        }

                        /* JADX WARN: Code duplicated, block: B:101:0x035e  */
                        /* JADX WARN: Code duplicated, block: B:107:? A[RETURN, SYNTHETIC] */
                        /* JADX WARN: Code duplicated, block: B:84:0x02ba  */
                        /* JADX WARN: Code duplicated, block: B:88:0x02d9  */
                        /* JADX WARN: Code duplicated, block: B:91:0x02ec A[DONT_INVERT] */
                        /* JADX WARN: Code duplicated, block: B:92:0x02ee  */
                        /* JADX WARN: Code duplicated, block: B:96:0x030d  */
                        /* JADX WARN: Code duplicated, block: B:98:0x031e  */
                        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                            Function0 function0;
                            Object next;
                            Function0 function1;
                            String str;
                            String strStringResource;
                            boolean zChanged;
                            final Function1 function2;
                            Object objRememberedValue;
                            Function0 function3;
                            boolean zChanged2;
                            final Function1 function4;
                            Object objRememberedValue2;
                            int i2;
                            final ValueTone valueTone;
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i & 17) == 16 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-681570868, i, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous> (PhoneOpsScreen.kt:65)");
                            }
                            Pair<String, ValueTone> pairAccessibilityValue = StatusCopy.INSTANCE.accessibilityValue(this.$status.getAccessibility());
                            final String strComponent1 = pairAccessibilityValue.component1();
                            final ValueTone valueToneComponent2 = pairAccessibilityValue.component2();
                            ImageVector hand = MikaIcons.INSTANCE.getHand();
                            String strStringResource2 = StringResources_androidKt.stringResource(R.string.settings_a11y, composer, 0);
                            Iterator<T> it = this.$check.getProblems().iterator();
                            do {
                                function0 = null;
                                if (!it.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it.next();
                            } while (!(((Problem) next) instanceof Problem.Accessibility));
                            final Problem problem = (Problem) next;
                            composer.startReplaceGroup(2140401317);
                            if (problem == null) {
                                function1 = null;
                            } else {
                                final Function1 function5 = this.$onProblem;
                                composer.startReplaceGroup(-1633490746);
                                boolean zChanged3 = composer.changed(function5) | composer.changedInstance(problem);
                                Object objRememberedValue3 = composer.rememberedValue();
                                if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$1$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass1.invoke$lambda$3$lambda$2$lambda$1(function5, problem);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue3);
                                }
                                composer.endReplaceGroup();
                                function1 = (Function0) objRememberedValue3;
                            }
                            composer.endReplaceGroup();
                            RowsKt.m9161ListRowkE2Emc(hand, strStringResource2, null, true, 0L, null, null, null, 0L, function1, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-910779509, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt.PhoneOpsScreen.6.1.3
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                    invoke(rowScope, composer2, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope ListRow, Composer composer2, int i3) {
                                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                    if ((i3 & 17) == 16 && composer2.getSkipping()) {
                                        composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-910779509, i3, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous>.<anonymous> (PhoneOpsScreen.kt:69)");
                                    }
                                    RowsKt.RowValue(strComponent1, valueToneComponent2, composer2, 0, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer, 54), composer, 3078, 3072, 7668);
                            composer.startReplaceGroup(2140407507);
                            if (this.$status.getSdkInt() >= 31) {
                                final BuiltinShellStatus builtinShell = this.$status.getBuiltinShell();
                                Pair<String, ValueTone> pairStatusValue = PhoneSetupCopy.INSTANCE.statusValue(builtinShell);
                                final String strComponent2 = pairStatusValue.component1();
                                final ValueTone valueToneComponent3 = pairStatusValue.component2();
                                final boolean zCanReconnect = PhoneSetupCopy.INSTANCE.canReconnect(builtinShell);
                                ImageVector link = MikaIcons.INSTANCE.getLink();
                                String row_title = PhoneSetupCopy.INSTANCE.getROW_TITLE();
                                String title = (zCanReconnect && (builtinShell instanceof BuiltinShellStatus.Failed)) ? PhoneSetupCopy.INSTANCE.failure(((BuiltinShellStatus.Failed) builtinShell).getReason()).getTitle() : null;
                                composer.startReplaceGroup(-1633490746);
                                boolean zChanged4 = composer.changed(this.$onProblem) | composer.changedInstance(builtinShell);
                                final Function1 function6 = this.$onProblem;
                                Object objRememberedValue4 = composer.rememberedValue();
                                if (zChanged4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$1$$ExternalSyntheticLambda1
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass1.invoke$lambda$5$lambda$4(function6, builtinShell);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue4);
                                }
                                composer.endReplaceGroup();
                                RowsKt.m9161ListRowkE2Emc(link, row_title, title, false, 0L, null, null, null, 0L, (Function0) objRememberedValue4, null, 0, null, ComposableLambdaKt.rememberComposableLambda(717175910, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt.PhoneOpsScreen.6.1.5
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                        invoke(rowScope, composer2, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(RowScope ListRow, Composer composer2, int i3) {
                                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                        if ((i3 & 17) == 16 && composer2.getSkipping()) {
                                            composer2.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(717175910, i3, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous>.<anonymous> (PhoneOpsScreen.kt:80)");
                                        }
                                        if (zCanReconnect) {
                                            composer2.startReplaceGroup(2011282744);
                                            RowsKt.RowValue(PhoneSetupCopy.INSTANCE.getRECONNECT(), ValueTone.Link, composer2, 48, 0);
                                        } else {
                                            composer2.startReplaceGroup(2011284508);
                                            RowsKt.RowValue(strComponent2, valueToneComponent3, composer2, 0, 0);
                                        }
                                        composer2.endReplaceGroup();
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer, 54), composer, 6, 3072, 7672);
                                ShizukuPlatformState shizuku = this.$status.getShizuku();
                                if (!shizuku.getInstalled()) {
                                    i2 = R.string.phone_shizuku_not_installed;
                                } else if (shizuku.getRunning()) {
                                    i2 = !shizuku.getPermissionGranted() ? R.string.phone_shizuku_perm_needed : R.string.phone_shizuku_ready;
                                } else {
                                    i2 = R.string.phone_shizuku_not_running;
                                }
                                final String strStringResource3 = StringResources_androidKt.stringResource(i2, composer, 0);
                                if (shizuku.getReady()) {
                                    valueTone = ValueTone.Ok;
                                } else {
                                    valueTone = ((shizuku.getPermissionGranted() || !shizuku.getRunning()) && this.$status.getShellTransport() != ShellTransport.Shizuku) ? ValueTone.Plain : ValueTone.Bad;
                                }
                                RowsKt.m9161ListRowkE2Emc(MikaIcons.INSTANCE.getShield(), StringResources_androidKt.stringResource(R.string.phone_shizuku_group, composer, 0), null, false, 0L, null, null, null, 0L, (shizuku.getInstalled() || shizuku.getRunning()) ? this.$onGrantShizuku : this.$onOpenShizukuGuide, TestTagKt.testTag(Modifier.INSTANCE, "phone-shizuku-status"), 0, null, ComposableLambdaKt.rememberComposableLambda(-1808765859, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt.PhoneOpsScreen.6.1.6
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                        invoke(rowScope, composer2, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(RowScope ListRow, Composer composer2, int i3) {
                                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                        if ((i3 & 17) == 16 && composer2.getSkipping()) {
                                            composer2.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1808765859, i3, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous>.<anonymous> (PhoneOpsScreen.kt:102)");
                                        }
                                        RowsKt.RowValue(strStringResource3, valueTone, composer2, 0, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer, 54), composer, 390, 3078, 6648);
                            }
                            composer.endReplaceGroup();
                            final boolean z = this.$status.getSdkInt() < 31;
                            final boolean zContains = this.$check.getProblems().contains(Problem.FocusMayLeak.INSTANCE);
                            ImageVector phone = MikaIcons.INSTANCE.getPhone();
                            String strStringResource4 = StringResources_androidKt.stringResource(R.string.settings_system_version, composer, 0);
                            if (!z) {
                                if (zContains) {
                                    composer.startReplaceGroup(2140478635);
                                    strStringResource = StringResources_androidKt.stringResource(R.string.settings_android_focus, new Object[]{this.$androidRelease}, composer, 0);
                                    composer.endReplaceGroup();
                                } else {
                                    composer.startReplaceGroup(1930417681);
                                    composer.endReplaceGroup();
                                    str = null;
                                }
                                if (z) {
                                    if (zContains) {
                                        composer.startReplaceGroup(1930579347);
                                        composer.startReplaceGroup(5004770);
                                        zChanged = composer.changed(this.$onProblem);
                                        function2 = this.$onProblem;
                                        objRememberedValue = composer.rememberedValue();
                                        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$1$$ExternalSyntheticLambda3
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass1.invoke$lambda$9$lambda$8(function2);
                                                }
                                            };
                                            composer.updateRememberedValue(objRememberedValue);
                                        }
                                        function3 = (Function0) objRememberedValue;
                                        composer.endReplaceGroup();
                                        composer.endReplaceGroup();
                                    } else {
                                        composer.startReplaceGroup(1930642865);
                                        composer.endReplaceGroup();
                                    }
                                    final String str11 = this.$androidRelease;
                                    RowsKt.m9161ListRowkE2Emc(phone, strStringResource4, str, false, 0L, null, null, null, 0L, function0, null, 0, null, ComposableLambdaKt.rememberComposableLambda(1271792706, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt.PhoneOpsScreen.6.1.9
                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                            invoke(rowScope, composer2, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(RowScope ListRow, Composer composer2, int i3) {
                                            Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                            if ((i3 & 17) == 16 && composer2.getSkipping()) {
                                                composer2.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(1271792706, i3, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous>.<anonymous> (PhoneOpsScreen.kt:119)");
                                            }
                                            if (z) {
                                                composer2.startReplaceGroup(-1872887068);
                                                RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.pill_unsupported, composer2, 0), ValueTone.Bad, composer2, 48, 0);
                                                composer2.endReplaceGroup();
                                            } else if (zContains) {
                                                composer2.startReplaceGroup(-1872883772);
                                                RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.pill_available, composer2, 0), ValueTone.Plain, composer2, 48, 0);
                                                composer2.endReplaceGroup();
                                            } else {
                                                composer2.startReplaceGroup(-1872880731);
                                                RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.settings_android, new Object[]{str11}, composer2, 0), null, composer2, 0, 2);
                                                composer2.endReplaceGroup();
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }, composer, 54), composer, 6, 3072, 7672);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                                composer.startReplaceGroup(1930505939);
                                composer.startReplaceGroup(5004770);
                                zChanged2 = composer.changed(this.$onProblem);
                                function4 = this.$onProblem;
                                objRememberedValue2 = composer.rememberedValue();
                                if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$1$$ExternalSyntheticLambda2
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass1.invoke$lambda$7$lambda$6(function4);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue2);
                                }
                                function3 = (Function0) objRememberedValue2;
                                composer.endReplaceGroup();
                                composer.endReplaceGroup();
                                function0 = function3;
                                final String str12 = this.$androidRelease;
                                RowsKt.m9161ListRowkE2Emc(phone, strStringResource4, str, false, 0L, null, null, null, 0L, function0, null, 0, null, ComposableLambdaKt.rememberComposableLambda(1271792706, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt.PhoneOpsScreen.6.1.9
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                        invoke(rowScope, composer2, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(RowScope ListRow, Composer composer2, int i3) {
                                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                        if ((i3 & 17) == 16 && composer2.getSkipping()) {
                                            composer2.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1271792706, i3, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous>.<anonymous> (PhoneOpsScreen.kt:119)");
                                        }
                                        if (z) {
                                            composer2.startReplaceGroup(-1872887068);
                                            RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.pill_unsupported, composer2, 0), ValueTone.Bad, composer2, 48, 0);
                                            composer2.endReplaceGroup();
                                        } else if (zContains) {
                                            composer2.startReplaceGroup(-1872883772);
                                            RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.pill_available, composer2, 0), ValueTone.Plain, composer2, 48, 0);
                                            composer2.endReplaceGroup();
                                        } else {
                                            composer2.startReplaceGroup(-1872880731);
                                            RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.settings_android, new Object[]{str12}, composer2, 0), null, composer2, 0, 2);
                                            composer2.endReplaceGroup();
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer, 54), composer, 6, 3072, 7672);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                            composer.startReplaceGroup(2140475621);
                            strStringResource = StringResources_androidKt.stringResource(R.string.settings_android, new Object[]{this.$androidRelease}, composer, 0);
                            composer.endReplaceGroup();
                            str = strStringResource;
                            if (z) {
                                if (zContains) {
                                    composer.startReplaceGroup(1930579347);
                                    composer.startReplaceGroup(5004770);
                                    zChanged = composer.changed(this.$onProblem);
                                    function2 = this.$onProblem;
                                    objRememberedValue = composer.rememberedValue();
                                    if (zChanged) {
                                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$1$$ExternalSyntheticLambda3
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass1.invoke$lambda$9$lambda$8(function2);
                                            }
                                        };
                                        composer.updateRememberedValue(objRememberedValue);
                                    } else {
                                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$1$$ExternalSyntheticLambda3
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass1.invoke$lambda$9$lambda$8(function2);
                                            }
                                        };
                                        composer.updateRememberedValue(objRememberedValue);
                                    }
                                    function3 = (Function0) objRememberedValue;
                                    composer.endReplaceGroup();
                                    composer.endReplaceGroup();
                                } else {
                                    composer.startReplaceGroup(1930642865);
                                    composer.endReplaceGroup();
                                }
                                final String str13 = this.$androidRelease;
                                RowsKt.m9161ListRowkE2Emc(phone, strStringResource4, str, false, 0L, null, null, null, 0L, function0, null, 0, null, ComposableLambdaKt.rememberComposableLambda(1271792706, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt.PhoneOpsScreen.6.1.9
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                        invoke(rowScope, composer2, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(RowScope ListRow, Composer composer2, int i3) {
                                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                        if ((i3 & 17) == 16 && composer2.getSkipping()) {
                                            composer2.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1271792706, i3, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous>.<anonymous> (PhoneOpsScreen.kt:119)");
                                        }
                                        if (z) {
                                            composer2.startReplaceGroup(-1872887068);
                                            RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.pill_unsupported, composer2, 0), ValueTone.Bad, composer2, 48, 0);
                                            composer2.endReplaceGroup();
                                        } else if (zContains) {
                                            composer2.startReplaceGroup(-1872883772);
                                            RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.pill_available, composer2, 0), ValueTone.Plain, composer2, 48, 0);
                                            composer2.endReplaceGroup();
                                        } else {
                                            composer2.startReplaceGroup(-1872880731);
                                            RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.settings_android, new Object[]{str13}, composer2, 0), null, composer2, 0, 2);
                                            composer2.endReplaceGroup();
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer, 54), composer, 6, 3072, 7672);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                            composer.startReplaceGroup(1930505939);
                            composer.startReplaceGroup(5004770);
                            zChanged2 = composer.changed(this.$onProblem);
                            function4 = this.$onProblem;
                            objRememberedValue2 = composer.rememberedValue();
                            if (zChanged2) {
                                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$1$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass1.invoke$lambda$7$lambda$6(function4);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue2);
                            } else {
                                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$1$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass1.invoke$lambda$7$lambda$6(function4);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue2);
                            }
                            function3 = (Function0) objRememberedValue2;
                            composer.endReplaceGroup();
                            composer.endReplaceGroup();
                            function0 = function3;
                            final String str14 = this.$androidRelease;
                            RowsKt.m9161ListRowkE2Emc(phone, strStringResource4, str, false, 0L, null, null, null, 0L, function0, null, 0, null, ComposableLambdaKt.rememberComposableLambda(1271792706, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt.PhoneOpsScreen.6.1.9
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                    invoke(rowScope, composer2, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope ListRow, Composer composer2, int i3) {
                                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                    if ((i3 & 17) == 16 && composer2.getSkipping()) {
                                        composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1271792706, i3, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous>.<anonymous> (PhoneOpsScreen.kt:119)");
                                    }
                                    if (z) {
                                        composer2.startReplaceGroup(-1872887068);
                                        RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.pill_unsupported, composer2, 0), ValueTone.Bad, composer2, 48, 0);
                                        composer2.endReplaceGroup();
                                    } else if (zContains) {
                                        composer2.startReplaceGroup(-1872883772);
                                        RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.pill_available, composer2, 0), ValueTone.Plain, composer2, 48, 0);
                                        composer2.endReplaceGroup();
                                    } else {
                                        composer2.startReplaceGroup(-1872880731);
                                        RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.settings_android, new Object[]{str14}, composer2, 0), null, composer2, 0, 2);
                                        composer2.endReplaceGroup();
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer, 54), composer, 6, 3072, 7672);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$7$lambda$6(Function1 function1) {
                            function1.invoke(Problem.SystemTooOld.INSTANCE);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$9$lambda$8(Function1 function1) {
                            function1.invoke(Problem.FocusMayLeak.INSTANCE);
                            return Unit.INSTANCE;
                        }
                    }

                    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$2, reason: invalid class name */
                    /* JADX INFO: compiled from: PhoneOpsScreen.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
                        final /* synthetic */ Function1<ShellTransport, Unit> $onSelectTransport;
                        final /* synthetic */ SystemStatus $status;

                        /* JADX WARN: Multi-variable type inference failed */
                        AnonymousClass2(Function1<? super ShellTransport, Unit> function1, SystemStatus systemStatus) {
                            this.$onSelectTransport = function1;
                            this.$status = systemStatus;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                            invoke(columnScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i & 17) == 16 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            int i2 = -1;
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-418274223, i, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous> (PhoneOpsScreen.kt:130)");
                            }
                            int i3 = 0;
                            final List listListOf = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(ShellTransport.Auto, StringResources_androidKt.stringResource(R.string.phone_transport_auto, composer, 0)), TuplesKt.to(ShellTransport.WirelessDebugging, StringResources_androidKt.stringResource(R.string.phone_transport_wireless, composer, 0)), TuplesKt.to(ShellTransport.Shizuku, StringResources_androidKt.stringResource(R.string.phone_transport_shizuku, composer, 0))});
                            List list = listListOf;
                            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                arrayList.add((String) ((Pair) it.next()).getSecond());
                            }
                            ArrayList arrayList2 = arrayList;
                            SystemStatus systemStatus = this.$status;
                            Iterator it2 = listListOf.iterator();
                            while (it2.hasNext()) {
                                if (((Pair) it2.next()).getFirst() == systemStatus.getShellTransport()) {
                                    i2 = i3;
                                    break;
                                }
                                i3++;
                            }
                            composer.startReplaceGroup(-1633490746);
                            boolean zChanged = composer.changed(this.$onSelectTransport) | composer.changed(listListOf);
                            final Function1 function1 = this.$onSelectTransport;
                            Object objRememberedValue = composer.rememberedValue();
                            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$2$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass2.invoke$lambda$3$lambda$2(function1, listListOf, ((Integer) obj).intValue());
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue);
                            }
                            Function1 function2 = (Function1) objRememberedValue;
                            composer.endReplaceGroup();
                            Modifier modifierM683padding3ABfNKs = PaddingKt.m683padding3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(12));
                            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                            Iterator it3 = list.iterator();
                            while (it3.hasNext()) {
                                arrayList3.add("phone-transport-" + ((ShellTransport) ((Pair) it3.next()).getFirst()).name());
                            }
                            ControlsKt.SegmentedControl(arrayList2, i2, function2, modifierM683padding3ABfNKs, arrayList3, composer, 3072, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$3$lambda$2(Function1 function1, List list, int i) {
                            function1.invoke(((Pair) list.get(i)).getFirst());
                            return Unit.INSTANCE;
                        }
                    }

                    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$4, reason: invalid class name */
                    /* JADX INFO: compiled from: PhoneOpsScreen.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass4 implements Function3<ColumnScope, Composer, Integer, Unit> {
                        final /* synthetic */ MutableState<Boolean> $confirmUnpair$delegate;
                        final /* synthetic */ Function0<Unit> $onRepair;
                        final /* synthetic */ SystemStatus $status;

                        AnonymousClass4(Function0<Unit> function0, SystemStatus systemStatus, MutableState<Boolean> mutableState) {
                            this.$onRepair = function0;
                            this.$status = systemStatus;
                            this.$confirmUnpair$delegate = mutableState;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                            invoke(columnScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                            boolean zBooleanValue;
                            Composer composer2;
                            long ink3;
                            Function0 function0;
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i & 17) == 16 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1333667175, i, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous> (PhoneOpsScreen.kt:172)");
                            }
                            RowsKt.m9161ListRowkE2Emc(MikaIcons.INSTANCE.getLink(), PhoneSetupCopy.INSTANCE.getREPAIR(), null, true, 0L, null, null, null, 0L, this.$onRepair, null, 0, null, ComposableSingletons$PhoneOpsScreenKt.INSTANCE.m8483getLambda$265371176$app_release(), composer, 3078, 3072, 7668);
                            Boolean wirelessPaired = this.$status.getWirelessPaired();
                            if (wirelessPaired != null) {
                                zBooleanValue = wirelessPaired.booleanValue();
                            } else {
                                zBooleanValue = !Intrinsics.areEqual(this.$status.getBuiltinShell(), BuiltinShellStatus.NotPaired.INSTANCE);
                            }
                            ImageVector close = MikaIcons.INSTANCE.getClose();
                            String unpair = PhoneSetupCopy.INSTANCE.getUNPAIR();
                            if (zBooleanValue) {
                                composer2 = composer;
                                composer2.startReplaceGroup(-1753887940);
                                ink3 = MikaTheme.INSTANCE.getColors(composer2, 6).getBad();
                            } else {
                                composer2 = composer;
                                composer2.startReplaceGroup(-1753887107);
                                ink3 = MikaTheme.INSTANCE.getColors(composer2, 6).getInk3();
                            }
                            composer.endReplaceGroup();
                            long j = ink3;
                            TileTone tileTone = zBooleanValue ? TileTone.Bad : TileTone.Neutral;
                            composer2.startReplaceGroup(-1753883511);
                            if (zBooleanValue) {
                                composer2.startReplaceGroup(5004770);
                                final MutableState mutableState = this.$confirmUnpair$delegate;
                                Object objRememberedValue = composer.rememberedValue();
                                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$4$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass4.invoke$lambda$1$lambda$0(mutableState);
                                        }
                                    };
                                    composer2.updateRememberedValue(objRememberedValue);
                                }
                                composer.endReplaceGroup();
                                function0 = (Function0) objRememberedValue;
                            } else {
                                function0 = null;
                            }
                            composer.endReplaceGroup();
                            RowsKt.m9161ListRowkE2Emc(close, unpair, null, false, j, tileTone, null, null, 0L, function0, null, 0, null, null, composer, 6, 0, 15820);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
                            PhoneOpsScreenKt.PhoneOpsScreen$lambda$12(mutableState, true);
                            return Unit.INSTANCE;
                        }
                    }

                    public final void invoke(ColumnScope PageScaffold, Composer composer3, int i15) {
                        Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
                        if ((i15 & 17) == 16 && composer3.getSkipping()) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-337422401, i15, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous> (PhoneOpsScreen.kt:63)");
                        }
                        RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.settings_status, composer3, 0), null, composer3, 0, 2);
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-681570868, true, new AnonymousClass1(status, check4, onProblem, function115, function116, androidRelease), composer3, 54), composer3, 48, 1);
                        if (status.getSdkInt() >= 31) {
                            RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.phone_transport_title, composer3, 0), null, composer3, 0, 2);
                            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-418274223, true, new AnonymousClass2(function117, status), composer3, 54), composer3, 48, 1);
                            RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.phone_transport_sub, composer3, 0), null, 0L, composer3, 0, 6);
                            final ShizukuPlatformState shizuku = status.getShizuku();
                            RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.phone_shizuku_group, composer3, 0), null, composer3, 0, 2);
                            final Function0<Unit> function118 = function115;
                            final Function0<Unit> function119 = function116;
                            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1197639878, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt.PhoneOpsScreen.6.3
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer4, Integer num) {
                                    invoke(columnScope, composer4, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(ColumnScope GroupCard, Composer composer4, int i16) {
                                    Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                                    if ((i16 & 17) == 16 && composer4.getSkipping()) {
                                        composer4.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1197639878, i16, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous> (PhoneOpsScreen.kt:148)");
                                    }
                                    RowsKt.m9161ListRowkE2Emc(MikaIcons.INSTANCE.getShield(), StringResources_androidKt.stringResource((!shizuku.getRunning() || shizuku.getPermissionGranted()) ? R.string.phone_shizuku_open_app : R.string.phone_shizuku_grant, composer4, 0), null, true, 0L, null, null, null, 0L, (shizuku.getInstalled() || shizuku.getRunning()) ? function118 : function119, TestTagKt.testTag(Modifier.INSTANCE, "phone-shizuku-action"), 0, null, ComposableSingletons$PhoneOpsScreenKt.INSTANCE.m8481getLambda$129343879$app_release(), composer4, 3078, 3078, 6644);
                                    if (!shizuku.getInstalled() || !shizuku.getRunning()) {
                                        RowsKt.m9161ListRowkE2Emc(MikaIcons.INSTANCE.getBook(), StringResources_androidKt.stringResource(R.string.phone_shizuku_guide, composer4, 0), null, false, 0L, null, null, null, 0L, function119, TestTagKt.testTag(Modifier.INSTANCE, "phone-shizuku-guide"), 0, null, ComposableSingletons$PhoneOpsScreenKt.INSTANCE.m8485getLambda$75919660$app_release(), composer4, 6, 3078, 6652);
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer3, 54), composer3, 48, 1);
                            RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.phone_shizuku_footer, composer3, 0), null, 0L, composer3, 0, 6);
                            RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.phone_channel, composer3, 0), null, composer3, 0, 2);
                            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1333667175, true, new AnonymousClass4(onRepair, status, mutableState), composer3, 54), composer3, 48, 1);
                            float f = 16;
                            RowsKt.DetailNote(PhoneSetupCopy.INSTANCE.usageSummary(status.getHelperRestart()), PhoneSetupCopy.INSTANCE.usageNote(status.getHelperRestart()), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m6302constructorimpl(f), 0.0f, Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(12), 2, null), composer3, 384, 0);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer2, 54), composer2, ((i14 >> 12) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                if (PhoneOpsScreen$lambda$11(mutableState)) {
                    composer2.startReplaceGroup(5004770);
                    objRememberedValue3 = composer2.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        mutableState2 = mutableState;
                        objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return PhoneOpsScreenKt.PhoneOpsScreen$lambda$14$lambda$13(mutableState2);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue3);
                    } else {
                        mutableState2 = mutableState;
                    }
                    composer2.endReplaceGroup();
                    DialogKt.MikaDialog((Function0) objRememberedValue3, null, ComposableSingletons$PhoneOpsScreenKt.INSTANCE.m8480getLambda$1092971294$app_release(), ComposableSingletons$PhoneOpsScreenKt.INSTANCE.m8482getLambda$2129981695$app_release(), ComposableLambdaKt.rememberComposableLambda(1127975200, true, new AnonymousClass8(onUnpair, mutableState2), composer2, 54), ComposableLambdaKt.rememberComposableLambda(90964799, true, new AnonymousClass9(mutableState2), composer2, 54), null, composer2, 224646, 66);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function8 = function4;
                function9 = function5;
                function10 = function6;
                function11 = function114;
            } else {
                if (i10 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue7 = new Function1() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return PhoneOpsScreenKt.PhoneOpsScreen$lambda$1$lambda$0((ShellTransport) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function4 = (Function1) objRememberedValue7;
                } else {
                    function4 = function1;
                }
                if (i4 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function5 = (Function0) objRememberedValue6;
                } else {
                    function5 = function0;
                }
                if (i6 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function6 = (Function0) objRememberedValue5;
                } else {
                    function6 = function2;
                }
                if (i8 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    function7 = (Function0) objRememberedValue4;
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    function7 = function3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(456916262, i3, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen (PhoneOpsScreen.kt:58)");
                }
                Lifecycle.Event event5 = Lifecycle.Event.ON_RESUME;
                composerStartRestartGroup.startReplaceGroup(5004770);
                if ((1879048192 & i3) == 536870912) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PhoneOpsScreenKt.PhoneOpsScreen$lambda$9$lambda$8(function7);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PhoneOpsScreenKt.PhoneOpsScreen$lambda$9$lambda$8(function7);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                int i15 = i3;
                Function0<Unit> function118 = function7;
                LifecycleEffectKt.LifecycleEventEffect(event5, null, (Function0) objRememberedValue, composerStartRestartGroup, 6, 2);
                final Prerequisites.Check check5 = Prerequisites.INSTANCE.check(status, true);
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                mutableState = (MutableState) objRememberedValue2;
                composerStartRestartGroup.endReplaceGroup();
                String strStringResource5 = StringResources_androidKt.stringResource(R.string.settings_phone_ops, composerStartRestartGroup, 0);
                final Function0<Unit> function119 = function5;
                final Function0<Unit> function1110 = function6;
                composer2 = composerStartRestartGroup;
                final Function1<? super ShellTransport, Unit> function1111 = function4;
                PageKt.PageScaffold(strStringResource5, onBack, null, null, null, ComposableLambdaKt.rememberComposableLambda(-337422401, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt.PhoneOpsScreen.6
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                        invoke(columnScope, composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$1, reason: invalid class name */
                    /* JADX INFO: compiled from: PhoneOpsScreen.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
                        final /* synthetic */ String $androidRelease;
                        final /* synthetic */ Prerequisites.Check $check;
                        final /* synthetic */ Function0<Unit> $onGrantShizuku;
                        final /* synthetic */ Function0<Unit> $onOpenShizukuGuide;
                        final /* synthetic */ Function1<Problem, Unit> $onProblem;
                        final /* synthetic */ SystemStatus $status;

                        /* JADX WARN: Multi-variable type inference failed */
                        AnonymousClass1(SystemStatus systemStatus, Prerequisites.Check check, Function1<? super Problem, Unit> function1, Function0<Unit> function0, Function0<Unit> function2, String str) {
                            this.$status = systemStatus;
                            this.$check = check;
                            this.$onProblem = function1;
                            this.$onGrantShizuku = function0;
                            this.$onOpenShizukuGuide = function2;
                            this.$androidRelease = str;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                            invoke(columnScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$3$lambda$2$lambda$1(Function1 function1, Problem problem) {
                            function1.invoke(problem);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$5$lambda$4(Function1 function1, BuiltinShellStatus builtinShellStatus) {
                            function1.invoke(new Problem.PhoneHelper(builtinShellStatus));
                            return Unit.INSTANCE;
                        }

                        /* JADX WARN: Code duplicated, block: B:101:0x035e  */
                        /* JADX WARN: Code duplicated, block: B:107:? A[RETURN, SYNTHETIC] */
                        /* JADX WARN: Code duplicated, block: B:84:0x02ba  */
                        /* JADX WARN: Code duplicated, block: B:88:0x02d9  */
                        /* JADX WARN: Code duplicated, block: B:91:0x02ec A[DONT_INVERT] */
                        /* JADX WARN: Code duplicated, block: B:92:0x02ee  */
                        /* JADX WARN: Code duplicated, block: B:96:0x030d  */
                        /* JADX WARN: Code duplicated, block: B:98:0x031e  */
                        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                            Function0 function0;
                            Object next;
                            Function0 function1;
                            String str;
                            String strStringResource;
                            boolean zChanged;
                            final Function1 function2;
                            Object objRememberedValue;
                            Function0 function3;
                            boolean zChanged2;
                            final Function1 function4;
                            Object objRememberedValue2;
                            int i2;
                            final ValueTone valueTone;
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i & 17) == 16 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-681570868, i, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous> (PhoneOpsScreen.kt:65)");
                            }
                            Pair<String, ValueTone> pairAccessibilityValue = StatusCopy.INSTANCE.accessibilityValue(this.$status.getAccessibility());
                            final String strComponent1 = pairAccessibilityValue.component1();
                            final ValueTone valueToneComponent2 = pairAccessibilityValue.component2();
                            ImageVector hand = MikaIcons.INSTANCE.getHand();
                            String strStringResource2 = StringResources_androidKt.stringResource(R.string.settings_a11y, composer, 0);
                            Iterator<T> it = this.$check.getProblems().iterator();
                            do {
                                function0 = null;
                                if (!it.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it.next();
                            } while (!(((Problem) next) instanceof Problem.Accessibility));
                            final Problem problem = (Problem) next;
                            composer.startReplaceGroup(2140401317);
                            if (problem == null) {
                                function1 = null;
                            } else {
                                final Function1 function5 = this.$onProblem;
                                composer.startReplaceGroup(-1633490746);
                                boolean zChanged3 = composer.changed(function5) | composer.changedInstance(problem);
                                Object objRememberedValue3 = composer.rememberedValue();
                                if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$1$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass1.invoke$lambda$3$lambda$2$lambda$1(function5, problem);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue3);
                                }
                                composer.endReplaceGroup();
                                function1 = (Function0) objRememberedValue3;
                            }
                            composer.endReplaceGroup();
                            RowsKt.m9161ListRowkE2Emc(hand, strStringResource2, null, true, 0L, null, null, null, 0L, function1, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-910779509, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt.PhoneOpsScreen.6.1.3
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                    invoke(rowScope, composer2, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope ListRow, Composer composer2, int i3) {
                                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                    if ((i3 & 17) == 16 && composer2.getSkipping()) {
                                        composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-910779509, i3, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous>.<anonymous> (PhoneOpsScreen.kt:69)");
                                    }
                                    RowsKt.RowValue(strComponent1, valueToneComponent2, composer2, 0, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer, 54), composer, 3078, 3072, 7668);
                            composer.startReplaceGroup(2140407507);
                            if (this.$status.getSdkInt() >= 31) {
                                final BuiltinShellStatus builtinShell = this.$status.getBuiltinShell();
                                Pair<String, ValueTone> pairStatusValue = PhoneSetupCopy.INSTANCE.statusValue(builtinShell);
                                final String strComponent2 = pairStatusValue.component1();
                                final ValueTone valueToneComponent3 = pairStatusValue.component2();
                                final boolean zCanReconnect = PhoneSetupCopy.INSTANCE.canReconnect(builtinShell);
                                ImageVector link = MikaIcons.INSTANCE.getLink();
                                String row_title = PhoneSetupCopy.INSTANCE.getROW_TITLE();
                                String title = (zCanReconnect && (builtinShell instanceof BuiltinShellStatus.Failed)) ? PhoneSetupCopy.INSTANCE.failure(((BuiltinShellStatus.Failed) builtinShell).getReason()).getTitle() : null;
                                composer.startReplaceGroup(-1633490746);
                                boolean zChanged4 = composer.changed(this.$onProblem) | composer.changedInstance(builtinShell);
                                final Function1 function6 = this.$onProblem;
                                Object objRememberedValue4 = composer.rememberedValue();
                                if (zChanged4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$1$$ExternalSyntheticLambda1
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass1.invoke$lambda$5$lambda$4(function6, builtinShell);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue4);
                                }
                                composer.endReplaceGroup();
                                RowsKt.m9161ListRowkE2Emc(link, row_title, title, false, 0L, null, null, null, 0L, (Function0) objRememberedValue4, null, 0, null, ComposableLambdaKt.rememberComposableLambda(717175910, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt.PhoneOpsScreen.6.1.5
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                        invoke(rowScope, composer2, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(RowScope ListRow, Composer composer2, int i3) {
                                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                        if ((i3 & 17) == 16 && composer2.getSkipping()) {
                                            composer2.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(717175910, i3, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous>.<anonymous> (PhoneOpsScreen.kt:80)");
                                        }
                                        if (zCanReconnect) {
                                            composer2.startReplaceGroup(2011282744);
                                            RowsKt.RowValue(PhoneSetupCopy.INSTANCE.getRECONNECT(), ValueTone.Link, composer2, 48, 0);
                                        } else {
                                            composer2.startReplaceGroup(2011284508);
                                            RowsKt.RowValue(strComponent2, valueToneComponent3, composer2, 0, 0);
                                        }
                                        composer2.endReplaceGroup();
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer, 54), composer, 6, 3072, 7672);
                                ShizukuPlatformState shizuku = this.$status.getShizuku();
                                if (!shizuku.getInstalled()) {
                                    i2 = R.string.phone_shizuku_not_installed;
                                } else if (shizuku.getRunning()) {
                                    i2 = !shizuku.getPermissionGranted() ? R.string.phone_shizuku_perm_needed : R.string.phone_shizuku_ready;
                                } else {
                                    i2 = R.string.phone_shizuku_not_running;
                                }
                                final String strStringResource3 = StringResources_androidKt.stringResource(i2, composer, 0);
                                if (shizuku.getReady()) {
                                    valueTone = ValueTone.Ok;
                                } else {
                                    valueTone = ((shizuku.getPermissionGranted() || !shizuku.getRunning()) && this.$status.getShellTransport() != ShellTransport.Shizuku) ? ValueTone.Plain : ValueTone.Bad;
                                }
                                RowsKt.m9161ListRowkE2Emc(MikaIcons.INSTANCE.getShield(), StringResources_androidKt.stringResource(R.string.phone_shizuku_group, composer, 0), null, false, 0L, null, null, null, 0L, (shizuku.getInstalled() || shizuku.getRunning()) ? this.$onGrantShizuku : this.$onOpenShizukuGuide, TestTagKt.testTag(Modifier.INSTANCE, "phone-shizuku-status"), 0, null, ComposableLambdaKt.rememberComposableLambda(-1808765859, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt.PhoneOpsScreen.6.1.6
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                        invoke(rowScope, composer2, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(RowScope ListRow, Composer composer2, int i3) {
                                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                        if ((i3 & 17) == 16 && composer2.getSkipping()) {
                                            composer2.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1808765859, i3, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous>.<anonymous> (PhoneOpsScreen.kt:102)");
                                        }
                                        RowsKt.RowValue(strStringResource3, valueTone, composer2, 0, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer, 54), composer, 390, 3078, 6648);
                            }
                            composer.endReplaceGroup();
                            final boolean z = this.$status.getSdkInt() < 31;
                            final boolean zContains = this.$check.getProblems().contains(Problem.FocusMayLeak.INSTANCE);
                            ImageVector phone = MikaIcons.INSTANCE.getPhone();
                            String strStringResource4 = StringResources_androidKt.stringResource(R.string.settings_system_version, composer, 0);
                            if (!z) {
                                if (zContains) {
                                    composer.startReplaceGroup(2140478635);
                                    strStringResource = StringResources_androidKt.stringResource(R.string.settings_android_focus, new Object[]{this.$androidRelease}, composer, 0);
                                    composer.endReplaceGroup();
                                } else {
                                    composer.startReplaceGroup(1930417681);
                                    composer.endReplaceGroup();
                                    str = null;
                                }
                                if (z) {
                                    if (zContains) {
                                        composer.startReplaceGroup(1930579347);
                                        composer.startReplaceGroup(5004770);
                                        zChanged = composer.changed(this.$onProblem);
                                        function2 = this.$onProblem;
                                        objRememberedValue = composer.rememberedValue();
                                        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$1$$ExternalSyntheticLambda3
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass1.invoke$lambda$9$lambda$8(function2);
                                                }
                                            };
                                            composer.updateRememberedValue(objRememberedValue);
                                        }
                                        function3 = (Function0) objRememberedValue;
                                        composer.endReplaceGroup();
                                        composer.endReplaceGroup();
                                    } else {
                                        composer.startReplaceGroup(1930642865);
                                        composer.endReplaceGroup();
                                    }
                                    final String str14 = this.$androidRelease;
                                    RowsKt.m9161ListRowkE2Emc(phone, strStringResource4, str, false, 0L, null, null, null, 0L, function0, null, 0, null, ComposableLambdaKt.rememberComposableLambda(1271792706, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt.PhoneOpsScreen.6.1.9
                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                            invoke(rowScope, composer2, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(RowScope ListRow, Composer composer2, int i3) {
                                            Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                            if ((i3 & 17) == 16 && composer2.getSkipping()) {
                                                composer2.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(1271792706, i3, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous>.<anonymous> (PhoneOpsScreen.kt:119)");
                                            }
                                            if (z) {
                                                composer2.startReplaceGroup(-1872887068);
                                                RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.pill_unsupported, composer2, 0), ValueTone.Bad, composer2, 48, 0);
                                                composer2.endReplaceGroup();
                                            } else if (zContains) {
                                                composer2.startReplaceGroup(-1872883772);
                                                RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.pill_available, composer2, 0), ValueTone.Plain, composer2, 48, 0);
                                                composer2.endReplaceGroup();
                                            } else {
                                                composer2.startReplaceGroup(-1872880731);
                                                RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.settings_android, new Object[]{str14}, composer2, 0), null, composer2, 0, 2);
                                                composer2.endReplaceGroup();
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }, composer, 54), composer, 6, 3072, 7672);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                                composer.startReplaceGroup(1930505939);
                                composer.startReplaceGroup(5004770);
                                zChanged2 = composer.changed(this.$onProblem);
                                function4 = this.$onProblem;
                                objRememberedValue2 = composer.rememberedValue();
                                if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$1$$ExternalSyntheticLambda2
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass1.invoke$lambda$7$lambda$6(function4);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue2);
                                }
                                function3 = (Function0) objRememberedValue2;
                                composer.endReplaceGroup();
                                composer.endReplaceGroup();
                                function0 = function3;
                                final String str15 = this.$androidRelease;
                                RowsKt.m9161ListRowkE2Emc(phone, strStringResource4, str, false, 0L, null, null, null, 0L, function0, null, 0, null, ComposableLambdaKt.rememberComposableLambda(1271792706, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt.PhoneOpsScreen.6.1.9
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                        invoke(rowScope, composer2, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(RowScope ListRow, Composer composer2, int i3) {
                                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                        if ((i3 & 17) == 16 && composer2.getSkipping()) {
                                            composer2.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1271792706, i3, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous>.<anonymous> (PhoneOpsScreen.kt:119)");
                                        }
                                        if (z) {
                                            composer2.startReplaceGroup(-1872887068);
                                            RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.pill_unsupported, composer2, 0), ValueTone.Bad, composer2, 48, 0);
                                            composer2.endReplaceGroup();
                                        } else if (zContains) {
                                            composer2.startReplaceGroup(-1872883772);
                                            RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.pill_available, composer2, 0), ValueTone.Plain, composer2, 48, 0);
                                            composer2.endReplaceGroup();
                                        } else {
                                            composer2.startReplaceGroup(-1872880731);
                                            RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.settings_android, new Object[]{str15}, composer2, 0), null, composer2, 0, 2);
                                            composer2.endReplaceGroup();
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer, 54), composer, 6, 3072, 7672);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                            composer.startReplaceGroup(2140475621);
                            strStringResource = StringResources_androidKt.stringResource(R.string.settings_android, new Object[]{this.$androidRelease}, composer, 0);
                            composer.endReplaceGroup();
                            str = strStringResource;
                            if (z) {
                                if (zContains) {
                                    composer.startReplaceGroup(1930579347);
                                    composer.startReplaceGroup(5004770);
                                    zChanged = composer.changed(this.$onProblem);
                                    function2 = this.$onProblem;
                                    objRememberedValue = composer.rememberedValue();
                                    if (zChanged) {
                                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$1$$ExternalSyntheticLambda3
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass1.invoke$lambda$9$lambda$8(function2);
                                            }
                                        };
                                        composer.updateRememberedValue(objRememberedValue);
                                    } else {
                                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$1$$ExternalSyntheticLambda3
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass1.invoke$lambda$9$lambda$8(function2);
                                            }
                                        };
                                        composer.updateRememberedValue(objRememberedValue);
                                    }
                                    function3 = (Function0) objRememberedValue;
                                    composer.endReplaceGroup();
                                    composer.endReplaceGroup();
                                } else {
                                    composer.startReplaceGroup(1930642865);
                                    composer.endReplaceGroup();
                                }
                                final String str16 = this.$androidRelease;
                                RowsKt.m9161ListRowkE2Emc(phone, strStringResource4, str, false, 0L, null, null, null, 0L, function0, null, 0, null, ComposableLambdaKt.rememberComposableLambda(1271792706, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt.PhoneOpsScreen.6.1.9
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                        invoke(rowScope, composer2, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(RowScope ListRow, Composer composer2, int i3) {
                                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                        if ((i3 & 17) == 16 && composer2.getSkipping()) {
                                            composer2.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1271792706, i3, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous>.<anonymous> (PhoneOpsScreen.kt:119)");
                                        }
                                        if (z) {
                                            composer2.startReplaceGroup(-1872887068);
                                            RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.pill_unsupported, composer2, 0), ValueTone.Bad, composer2, 48, 0);
                                            composer2.endReplaceGroup();
                                        } else if (zContains) {
                                            composer2.startReplaceGroup(-1872883772);
                                            RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.pill_available, composer2, 0), ValueTone.Plain, composer2, 48, 0);
                                            composer2.endReplaceGroup();
                                        } else {
                                            composer2.startReplaceGroup(-1872880731);
                                            RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.settings_android, new Object[]{str16}, composer2, 0), null, composer2, 0, 2);
                                            composer2.endReplaceGroup();
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer, 54), composer, 6, 3072, 7672);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                            composer.startReplaceGroup(1930505939);
                            composer.startReplaceGroup(5004770);
                            zChanged2 = composer.changed(this.$onProblem);
                            function4 = this.$onProblem;
                            objRememberedValue2 = composer.rememberedValue();
                            if (zChanged2) {
                                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$1$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass1.invoke$lambda$7$lambda$6(function4);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue2);
                            } else {
                                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$1$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass1.invoke$lambda$7$lambda$6(function4);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue2);
                            }
                            function3 = (Function0) objRememberedValue2;
                            composer.endReplaceGroup();
                            composer.endReplaceGroup();
                            function0 = function3;
                            final String str17 = this.$androidRelease;
                            RowsKt.m9161ListRowkE2Emc(phone, strStringResource4, str, false, 0L, null, null, null, 0L, function0, null, 0, null, ComposableLambdaKt.rememberComposableLambda(1271792706, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt.PhoneOpsScreen.6.1.9
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                    invoke(rowScope, composer2, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope ListRow, Composer composer2, int i3) {
                                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                    if ((i3 & 17) == 16 && composer2.getSkipping()) {
                                        composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1271792706, i3, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous>.<anonymous> (PhoneOpsScreen.kt:119)");
                                    }
                                    if (z) {
                                        composer2.startReplaceGroup(-1872887068);
                                        RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.pill_unsupported, composer2, 0), ValueTone.Bad, composer2, 48, 0);
                                        composer2.endReplaceGroup();
                                    } else if (zContains) {
                                        composer2.startReplaceGroup(-1872883772);
                                        RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.pill_available, composer2, 0), ValueTone.Plain, composer2, 48, 0);
                                        composer2.endReplaceGroup();
                                    } else {
                                        composer2.startReplaceGroup(-1872880731);
                                        RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.settings_android, new Object[]{str17}, composer2, 0), null, composer2, 0, 2);
                                        composer2.endReplaceGroup();
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer, 54), composer, 6, 3072, 7672);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$7$lambda$6(Function1 function1) {
                            function1.invoke(Problem.SystemTooOld.INSTANCE);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$9$lambda$8(Function1 function1) {
                            function1.invoke(Problem.FocusMayLeak.INSTANCE);
                            return Unit.INSTANCE;
                        }
                    }

                    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$2, reason: invalid class name */
                    /* JADX INFO: compiled from: PhoneOpsScreen.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
                        final /* synthetic */ Function1<ShellTransport, Unit> $onSelectTransport;
                        final /* synthetic */ SystemStatus $status;

                        /* JADX WARN: Multi-variable type inference failed */
                        AnonymousClass2(Function1<? super ShellTransport, Unit> function1, SystemStatus systemStatus) {
                            this.$onSelectTransport = function1;
                            this.$status = systemStatus;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                            invoke(columnScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i & 17) == 16 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            int i2 = -1;
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-418274223, i, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous> (PhoneOpsScreen.kt:130)");
                            }
                            int i3 = 0;
                            final List listListOf = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(ShellTransport.Auto, StringResources_androidKt.stringResource(R.string.phone_transport_auto, composer, 0)), TuplesKt.to(ShellTransport.WirelessDebugging, StringResources_androidKt.stringResource(R.string.phone_transport_wireless, composer, 0)), TuplesKt.to(ShellTransport.Shizuku, StringResources_androidKt.stringResource(R.string.phone_transport_shizuku, composer, 0))});
                            List list = listListOf;
                            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                arrayList.add((String) ((Pair) it.next()).getSecond());
                            }
                            ArrayList arrayList2 = arrayList;
                            SystemStatus systemStatus = this.$status;
                            Iterator it2 = listListOf.iterator();
                            while (it2.hasNext()) {
                                if (((Pair) it2.next()).getFirst() == systemStatus.getShellTransport()) {
                                    i2 = i3;
                                    break;
                                }
                                i3++;
                            }
                            composer.startReplaceGroup(-1633490746);
                            boolean zChanged = composer.changed(this.$onSelectTransport) | composer.changed(listListOf);
                            final Function1 function1 = this.$onSelectTransport;
                            Object objRememberedValue = composer.rememberedValue();
                            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$2$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass2.invoke$lambda$3$lambda$2(function1, listListOf, ((Integer) obj).intValue());
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue);
                            }
                            Function1 function2 = (Function1) objRememberedValue;
                            composer.endReplaceGroup();
                            Modifier modifierM683padding3ABfNKs = PaddingKt.m683padding3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(12));
                            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                            Iterator it3 = list.iterator();
                            while (it3.hasNext()) {
                                arrayList3.add("phone-transport-" + ((ShellTransport) ((Pair) it3.next()).getFirst()).name());
                            }
                            ControlsKt.SegmentedControl(arrayList2, i2, function2, modifierM683padding3ABfNKs, arrayList3, composer, 3072, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$3$lambda$2(Function1 function1, List list, int i) {
                            function1.invoke(((Pair) list.get(i)).getFirst());
                            return Unit.INSTANCE;
                        }
                    }

                    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$4, reason: invalid class name */
                    /* JADX INFO: compiled from: PhoneOpsScreen.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass4 implements Function3<ColumnScope, Composer, Integer, Unit> {
                        final /* synthetic */ MutableState<Boolean> $confirmUnpair$delegate;
                        final /* synthetic */ Function0<Unit> $onRepair;
                        final /* synthetic */ SystemStatus $status;

                        AnonymousClass4(Function0<Unit> function0, SystemStatus systemStatus, MutableState<Boolean> mutableState) {
                            this.$onRepair = function0;
                            this.$status = systemStatus;
                            this.$confirmUnpair$delegate = mutableState;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                            invoke(columnScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                            boolean zBooleanValue;
                            Composer composer2;
                            long ink3;
                            Function0 function0;
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i & 17) == 16 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1333667175, i, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous> (PhoneOpsScreen.kt:172)");
                            }
                            RowsKt.m9161ListRowkE2Emc(MikaIcons.INSTANCE.getLink(), PhoneSetupCopy.INSTANCE.getREPAIR(), null, true, 0L, null, null, null, 0L, this.$onRepair, null, 0, null, ComposableSingletons$PhoneOpsScreenKt.INSTANCE.m8483getLambda$265371176$app_release(), composer, 3078, 3072, 7668);
                            Boolean wirelessPaired = this.$status.getWirelessPaired();
                            if (wirelessPaired != null) {
                                zBooleanValue = wirelessPaired.booleanValue();
                            } else {
                                zBooleanValue = !Intrinsics.areEqual(this.$status.getBuiltinShell(), BuiltinShellStatus.NotPaired.INSTANCE);
                            }
                            ImageVector close = MikaIcons.INSTANCE.getClose();
                            String unpair = PhoneSetupCopy.INSTANCE.getUNPAIR();
                            if (zBooleanValue) {
                                composer2 = composer;
                                composer2.startReplaceGroup(-1753887940);
                                ink3 = MikaTheme.INSTANCE.getColors(composer2, 6).getBad();
                            } else {
                                composer2 = composer;
                                composer2.startReplaceGroup(-1753887107);
                                ink3 = MikaTheme.INSTANCE.getColors(composer2, 6).getInk3();
                            }
                            composer.endReplaceGroup();
                            long j = ink3;
                            TileTone tileTone = zBooleanValue ? TileTone.Bad : TileTone.Neutral;
                            composer2.startReplaceGroup(-1753883511);
                            if (zBooleanValue) {
                                composer2.startReplaceGroup(5004770);
                                final MutableState mutableState = this.$confirmUnpair$delegate;
                                Object objRememberedValue = composer.rememberedValue();
                                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$4$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass4.invoke$lambda$1$lambda$0(mutableState);
                                        }
                                    };
                                    composer2.updateRememberedValue(objRememberedValue);
                                }
                                composer.endReplaceGroup();
                                function0 = (Function0) objRememberedValue;
                            } else {
                                function0 = null;
                            }
                            composer.endReplaceGroup();
                            RowsKt.m9161ListRowkE2Emc(close, unpair, null, false, j, tileTone, null, null, 0L, function0, null, 0, null, null, composer, 6, 0, 15820);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
                            PhoneOpsScreenKt.PhoneOpsScreen$lambda$12(mutableState, true);
                            return Unit.INSTANCE;
                        }
                    }

                    public final void invoke(ColumnScope PageScaffold, Composer composer3, int i16) {
                        Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
                        if ((i16 & 17) == 16 && composer3.getSkipping()) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-337422401, i16, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous> (PhoneOpsScreen.kt:63)");
                        }
                        RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.settings_status, composer3, 0), null, composer3, 0, 2);
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-681570868, true, new AnonymousClass1(status, check5, onProblem, function119, function1110, androidRelease), composer3, 54), composer3, 48, 1);
                        if (status.getSdkInt() >= 31) {
                            RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.phone_transport_title, composer3, 0), null, composer3, 0, 2);
                            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-418274223, true, new AnonymousClass2(function1111, status), composer3, 54), composer3, 48, 1);
                            RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.phone_transport_sub, composer3, 0), null, 0L, composer3, 0, 6);
                            final ShizukuPlatformState shizuku = status.getShizuku();
                            RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.phone_shizuku_group, composer3, 0), null, composer3, 0, 2);
                            final Function0<Unit> function1112 = function119;
                            final Function0<Unit> function1113 = function1110;
                            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1197639878, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt.PhoneOpsScreen.6.3
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer4, Integer num) {
                                    invoke(columnScope, composer4, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(ColumnScope GroupCard, Composer composer4, int i17) {
                                    Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                                    if ((i17 & 17) == 16 && composer4.getSkipping()) {
                                        composer4.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1197639878, i17, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous> (PhoneOpsScreen.kt:148)");
                                    }
                                    RowsKt.m9161ListRowkE2Emc(MikaIcons.INSTANCE.getShield(), StringResources_androidKt.stringResource((!shizuku.getRunning() || shizuku.getPermissionGranted()) ? R.string.phone_shizuku_open_app : R.string.phone_shizuku_grant, composer4, 0), null, true, 0L, null, null, null, 0L, (shizuku.getInstalled() || shizuku.getRunning()) ? function1112 : function1113, TestTagKt.testTag(Modifier.INSTANCE, "phone-shizuku-action"), 0, null, ComposableSingletons$PhoneOpsScreenKt.INSTANCE.m8481getLambda$129343879$app_release(), composer4, 3078, 3078, 6644);
                                    if (!shizuku.getInstalled() || !shizuku.getRunning()) {
                                        RowsKt.m9161ListRowkE2Emc(MikaIcons.INSTANCE.getBook(), StringResources_androidKt.stringResource(R.string.phone_shizuku_guide, composer4, 0), null, false, 0L, null, null, null, 0L, function1113, TestTagKt.testTag(Modifier.INSTANCE, "phone-shizuku-guide"), 0, null, ComposableSingletons$PhoneOpsScreenKt.INSTANCE.m8485getLambda$75919660$app_release(), composer4, 6, 3078, 6652);
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer3, 54), composer3, 48, 1);
                            RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.phone_shizuku_footer, composer3, 0), null, 0L, composer3, 0, 6);
                            RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.phone_channel, composer3, 0), null, composer3, 0, 2);
                            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1333667175, true, new AnonymousClass4(onRepair, status, mutableState), composer3, 54), composer3, 48, 1);
                            float f = 16;
                            RowsKt.DetailNote(PhoneSetupCopy.INSTANCE.usageSummary(status.getHelperRestart()), PhoneSetupCopy.INSTANCE.usageNote(status.getHelperRestart()), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m6302constructorimpl(f), 0.0f, Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(12), 2, null), composer3, 384, 0);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer2, 54), composer2, ((i15 >> 12) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                if (PhoneOpsScreen$lambda$11(mutableState)) {
                    composer2.startReplaceGroup(5004770);
                    objRememberedValue3 = composer2.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        mutableState2 = mutableState;
                        objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return PhoneOpsScreenKt.PhoneOpsScreen$lambda$14$lambda$13(mutableState2);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue3);
                    } else {
                        mutableState2 = mutableState;
                    }
                    composer2.endReplaceGroup();
                    DialogKt.MikaDialog((Function0) objRememberedValue3, null, ComposableSingletons$PhoneOpsScreenKt.INSTANCE.m8480getLambda$1092971294$app_release(), ComposableSingletons$PhoneOpsScreenKt.INSTANCE.m8482getLambda$2129981695$app_release(), ComposableLambdaKt.rememberComposableLambda(1127975200, true, new AnonymousClass8(onUnpair, mutableState2), composer2, 54), ComposableLambdaKt.rememberComposableLambda(90964799, true, new AnonymousClass9(mutableState2), composer2, 54), null, composer2, 224646, 66);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function8 = function4;
                function9 = function5;
                function10 = function6;
                function11 = function118;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PhoneOpsScreenKt.PhoneOpsScreen$lambda$15(status, androidRelease, onProblem, onRepair, onUnpair, onBack, function8, function9, function10, function11, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 12582912;
        i6 = i2 & 256;
        if (i6 != 0) {
            i3 |= 100663296;
        } else if ((i & 100663296) == 0) {
            if (composerStartRestartGroup.changedInstance(function2)) {
                i7 = 67108864;
            } else {
                i7 = 33554432;
            }
            i3 |= i7;
        }
        i8 = i2 & 512;
        if (i8 != 0) {
            i3 |= LZMA2Options.DICT_SIZE_MAX;
        } else if ((i & LZMA2Options.DICT_SIZE_MAX) == 0) {
            if (composerStartRestartGroup.changedInstance(function3)) {
                i9 = 536870912;
            } else {
                i9 = 268435456;
            }
            i3 |= i9;
        }
        if ((i3 & 306783379) == 306783378) {
            if (i10 != 0) {
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue7 = new Function1() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return PhoneOpsScreenKt.PhoneOpsScreen$lambda$1$lambda$0((ShellTransport) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                }
                composerStartRestartGroup.endReplaceGroup();
                function4 = (Function1) objRememberedValue7;
            } else {
                function4 = function1;
            }
            if (i4 != 0) {
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                composerStartRestartGroup.endReplaceGroup();
                function5 = (Function0) objRememberedValue6;
            } else {
                function5 = function0;
            }
            if (i6 != 0) {
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                composerStartRestartGroup.endReplaceGroup();
                function6 = (Function0) objRememberedValue5;
            } else {
                function6 = function2;
            }
            if (i8 != 0) {
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                function7 = (Function0) objRememberedValue4;
                composerStartRestartGroup.endReplaceGroup();
            } else {
                function7 = function3;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(456916262, i3, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen (PhoneOpsScreen.kt:58)");
            }
            Lifecycle.Event event6 = Lifecycle.Event.ON_RESUME;
            composerStartRestartGroup.startReplaceGroup(5004770);
            if ((1879048192 & i3) == 536870912) {
                z = true;
            } else {
                z = false;
            }
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!z) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PhoneOpsScreenKt.PhoneOpsScreen$lambda$9$lambda$8(function7);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PhoneOpsScreenKt.PhoneOpsScreen$lambda$9$lambda$8(function7);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            int i16 = i3;
            Function0<Unit> function1112 = function7;
            LifecycleEffectKt.LifecycleEventEffect(event6, null, (Function0) objRememberedValue, composerStartRestartGroup, 6, 2);
            final Prerequisites.Check check6 = Prerequisites.INSTANCE.check(status, true);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            mutableState = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            String strStringResource6 = StringResources_androidKt.stringResource(R.string.settings_phone_ops, composerStartRestartGroup, 0);
            final Function0<Unit> function1113 = function5;
            final Function0<Unit> function1114 = function6;
            composer2 = composerStartRestartGroup;
            final Function1<? super ShellTransport, Unit> function1115 = function4;
            PageKt.PageScaffold(strStringResource6, onBack, null, null, null, ComposableLambdaKt.rememberComposableLambda(-337422401, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt.PhoneOpsScreen.6
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                    invoke(columnScope, composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$1, reason: invalid class name */
                /* JADX INFO: compiled from: PhoneOpsScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ String $androidRelease;
                    final /* synthetic */ Prerequisites.Check $check;
                    final /* synthetic */ Function0<Unit> $onGrantShizuku;
                    final /* synthetic */ Function0<Unit> $onOpenShizukuGuide;
                    final /* synthetic */ Function1<Problem, Unit> $onProblem;
                    final /* synthetic */ SystemStatus $status;

                    /* JADX WARN: Multi-variable type inference failed */
                    AnonymousClass1(SystemStatus systemStatus, Prerequisites.Check check, Function1<? super Problem, Unit> function1, Function0<Unit> function0, Function0<Unit> function2, String str) {
                        this.$status = systemStatus;
                        this.$check = check;
                        this.$onProblem = function1;
                        this.$onGrantShizuku = function0;
                        this.$onOpenShizukuGuide = function2;
                        this.$androidRelease = str;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$3$lambda$2$lambda$1(Function1 function1, Problem problem) {
                        function1.invoke(problem);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$5$lambda$4(Function1 function1, BuiltinShellStatus builtinShellStatus) {
                        function1.invoke(new Problem.PhoneHelper(builtinShellStatus));
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: Code duplicated, block: B:101:0x035e  */
                    /* JADX WARN: Code duplicated, block: B:107:? A[RETURN, SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:84:0x02ba  */
                    /* JADX WARN: Code duplicated, block: B:88:0x02d9  */
                    /* JADX WARN: Code duplicated, block: B:91:0x02ec A[DONT_INVERT] */
                    /* JADX WARN: Code duplicated, block: B:92:0x02ee  */
                    /* JADX WARN: Code duplicated, block: B:96:0x030d  */
                    /* JADX WARN: Code duplicated, block: B:98:0x031e  */
                    public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                        Function0 function0;
                        Object next;
                        Function0 function1;
                        String str;
                        String strStringResource;
                        boolean zChanged;
                        final Function1 function2;
                        Object objRememberedValue;
                        Function0 function3;
                        boolean zChanged2;
                        final Function1 function4;
                        Object objRememberedValue2;
                        int i2;
                        final ValueTone valueTone;
                        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                        if ((i & 17) == 16 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-681570868, i, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous> (PhoneOpsScreen.kt:65)");
                        }
                        Pair<String, ValueTone> pairAccessibilityValue = StatusCopy.INSTANCE.accessibilityValue(this.$status.getAccessibility());
                        final String strComponent1 = pairAccessibilityValue.component1();
                        final ValueTone valueToneComponent2 = pairAccessibilityValue.component2();
                        ImageVector hand = MikaIcons.INSTANCE.getHand();
                        String strStringResource2 = StringResources_androidKt.stringResource(R.string.settings_a11y, composer, 0);
                        Iterator<T> it = this.$check.getProblems().iterator();
                        do {
                            function0 = null;
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                        } while (!(((Problem) next) instanceof Problem.Accessibility));
                        final Problem problem = (Problem) next;
                        composer.startReplaceGroup(2140401317);
                        if (problem == null) {
                            function1 = null;
                        } else {
                            final Function1 function5 = this.$onProblem;
                            composer.startReplaceGroup(-1633490746);
                            boolean zChanged3 = composer.changed(function5) | composer.changedInstance(problem);
                            Object objRememberedValue3 = composer.rememberedValue();
                            if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$1$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass1.invoke$lambda$3$lambda$2$lambda$1(function5, problem);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue3);
                            }
                            composer.endReplaceGroup();
                            function1 = (Function0) objRememberedValue3;
                        }
                        composer.endReplaceGroup();
                        RowsKt.m9161ListRowkE2Emc(hand, strStringResource2, null, true, 0L, null, null, null, 0L, function1, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-910779509, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt.PhoneOpsScreen.6.1.3
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                invoke(rowScope, composer2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(RowScope ListRow, Composer composer2, int i3) {
                                Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                if ((i3 & 17) == 16 && composer2.getSkipping()) {
                                    composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-910779509, i3, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous>.<anonymous> (PhoneOpsScreen.kt:69)");
                                }
                                RowsKt.RowValue(strComponent1, valueToneComponent2, composer2, 0, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer, 54), composer, 3078, 3072, 7668);
                        composer.startReplaceGroup(2140407507);
                        if (this.$status.getSdkInt() >= 31) {
                            final BuiltinShellStatus builtinShell = this.$status.getBuiltinShell();
                            Pair<String, ValueTone> pairStatusValue = PhoneSetupCopy.INSTANCE.statusValue(builtinShell);
                            final String strComponent2 = pairStatusValue.component1();
                            final ValueTone valueToneComponent3 = pairStatusValue.component2();
                            final boolean zCanReconnect = PhoneSetupCopy.INSTANCE.canReconnect(builtinShell);
                            ImageVector link = MikaIcons.INSTANCE.getLink();
                            String row_title = PhoneSetupCopy.INSTANCE.getROW_TITLE();
                            String title = (zCanReconnect && (builtinShell instanceof BuiltinShellStatus.Failed)) ? PhoneSetupCopy.INSTANCE.failure(((BuiltinShellStatus.Failed) builtinShell).getReason()).getTitle() : null;
                            composer.startReplaceGroup(-1633490746);
                            boolean zChanged4 = composer.changed(this.$onProblem) | composer.changedInstance(builtinShell);
                            final Function1 function6 = this.$onProblem;
                            Object objRememberedValue4 = composer.rememberedValue();
                            if (zChanged4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$1$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass1.invoke$lambda$5$lambda$4(function6, builtinShell);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue4);
                            }
                            composer.endReplaceGroup();
                            RowsKt.m9161ListRowkE2Emc(link, row_title, title, false, 0L, null, null, null, 0L, (Function0) objRememberedValue4, null, 0, null, ComposableLambdaKt.rememberComposableLambda(717175910, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt.PhoneOpsScreen.6.1.5
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                    invoke(rowScope, composer2, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope ListRow, Composer composer2, int i3) {
                                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                    if ((i3 & 17) == 16 && composer2.getSkipping()) {
                                        composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(717175910, i3, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous>.<anonymous> (PhoneOpsScreen.kt:80)");
                                    }
                                    if (zCanReconnect) {
                                        composer2.startReplaceGroup(2011282744);
                                        RowsKt.RowValue(PhoneSetupCopy.INSTANCE.getRECONNECT(), ValueTone.Link, composer2, 48, 0);
                                    } else {
                                        composer2.startReplaceGroup(2011284508);
                                        RowsKt.RowValue(strComponent2, valueToneComponent3, composer2, 0, 0);
                                    }
                                    composer2.endReplaceGroup();
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer, 54), composer, 6, 3072, 7672);
                            ShizukuPlatformState shizuku = this.$status.getShizuku();
                            if (!shizuku.getInstalled()) {
                                i2 = R.string.phone_shizuku_not_installed;
                            } else if (shizuku.getRunning()) {
                                i2 = !shizuku.getPermissionGranted() ? R.string.phone_shizuku_perm_needed : R.string.phone_shizuku_ready;
                            } else {
                                i2 = R.string.phone_shizuku_not_running;
                            }
                            final String strStringResource3 = StringResources_androidKt.stringResource(i2, composer, 0);
                            if (shizuku.getReady()) {
                                valueTone = ValueTone.Ok;
                            } else {
                                valueTone = ((shizuku.getPermissionGranted() || !shizuku.getRunning()) && this.$status.getShellTransport() != ShellTransport.Shizuku) ? ValueTone.Plain : ValueTone.Bad;
                            }
                            RowsKt.m9161ListRowkE2Emc(MikaIcons.INSTANCE.getShield(), StringResources_androidKt.stringResource(R.string.phone_shizuku_group, composer, 0), null, false, 0L, null, null, null, 0L, (shizuku.getInstalled() || shizuku.getRunning()) ? this.$onGrantShizuku : this.$onOpenShizukuGuide, TestTagKt.testTag(Modifier.INSTANCE, "phone-shizuku-status"), 0, null, ComposableLambdaKt.rememberComposableLambda(-1808765859, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt.PhoneOpsScreen.6.1.6
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                    invoke(rowScope, composer2, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope ListRow, Composer composer2, int i3) {
                                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                    if ((i3 & 17) == 16 && composer2.getSkipping()) {
                                        composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1808765859, i3, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous>.<anonymous> (PhoneOpsScreen.kt:102)");
                                    }
                                    RowsKt.RowValue(strStringResource3, valueTone, composer2, 0, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer, 54), composer, 390, 3078, 6648);
                        }
                        composer.endReplaceGroup();
                        final boolean z = this.$status.getSdkInt() < 31;
                        final boolean zContains = this.$check.getProblems().contains(Problem.FocusMayLeak.INSTANCE);
                        ImageVector phone = MikaIcons.INSTANCE.getPhone();
                        String strStringResource4 = StringResources_androidKt.stringResource(R.string.settings_system_version, composer, 0);
                        if (!z) {
                            if (zContains) {
                                composer.startReplaceGroup(2140478635);
                                strStringResource = StringResources_androidKt.stringResource(R.string.settings_android_focus, new Object[]{this.$androidRelease}, composer, 0);
                                composer.endReplaceGroup();
                            } else {
                                composer.startReplaceGroup(1930417681);
                                composer.endReplaceGroup();
                                str = null;
                            }
                            if (z) {
                                if (zContains) {
                                    composer.startReplaceGroup(1930579347);
                                    composer.startReplaceGroup(5004770);
                                    zChanged = composer.changed(this.$onProblem);
                                    function2 = this.$onProblem;
                                    objRememberedValue = composer.rememberedValue();
                                    if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$1$$ExternalSyntheticLambda3
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass1.invoke$lambda$9$lambda$8(function2);
                                            }
                                        };
                                        composer.updateRememberedValue(objRememberedValue);
                                    }
                                    function3 = (Function0) objRememberedValue;
                                    composer.endReplaceGroup();
                                    composer.endReplaceGroup();
                                } else {
                                    composer.startReplaceGroup(1930642865);
                                    composer.endReplaceGroup();
                                }
                                final String str17 = this.$androidRelease;
                                RowsKt.m9161ListRowkE2Emc(phone, strStringResource4, str, false, 0L, null, null, null, 0L, function0, null, 0, null, ComposableLambdaKt.rememberComposableLambda(1271792706, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt.PhoneOpsScreen.6.1.9
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                        invoke(rowScope, composer2, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(RowScope ListRow, Composer composer2, int i3) {
                                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                        if ((i3 & 17) == 16 && composer2.getSkipping()) {
                                            composer2.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1271792706, i3, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous>.<anonymous> (PhoneOpsScreen.kt:119)");
                                        }
                                        if (z) {
                                            composer2.startReplaceGroup(-1872887068);
                                            RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.pill_unsupported, composer2, 0), ValueTone.Bad, composer2, 48, 0);
                                            composer2.endReplaceGroup();
                                        } else if (zContains) {
                                            composer2.startReplaceGroup(-1872883772);
                                            RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.pill_available, composer2, 0), ValueTone.Plain, composer2, 48, 0);
                                            composer2.endReplaceGroup();
                                        } else {
                                            composer2.startReplaceGroup(-1872880731);
                                            RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.settings_android, new Object[]{str17}, composer2, 0), null, composer2, 0, 2);
                                            composer2.endReplaceGroup();
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer, 54), composer, 6, 3072, 7672);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                            composer.startReplaceGroup(1930505939);
                            composer.startReplaceGroup(5004770);
                            zChanged2 = composer.changed(this.$onProblem);
                            function4 = this.$onProblem;
                            objRememberedValue2 = composer.rememberedValue();
                            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$1$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass1.invoke$lambda$7$lambda$6(function4);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue2);
                            }
                            function3 = (Function0) objRememberedValue2;
                            composer.endReplaceGroup();
                            composer.endReplaceGroup();
                            function0 = function3;
                            final String str18 = this.$androidRelease;
                            RowsKt.m9161ListRowkE2Emc(phone, strStringResource4, str, false, 0L, null, null, null, 0L, function0, null, 0, null, ComposableLambdaKt.rememberComposableLambda(1271792706, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt.PhoneOpsScreen.6.1.9
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                    invoke(rowScope, composer2, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope ListRow, Composer composer2, int i3) {
                                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                    if ((i3 & 17) == 16 && composer2.getSkipping()) {
                                        composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1271792706, i3, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous>.<anonymous> (PhoneOpsScreen.kt:119)");
                                    }
                                    if (z) {
                                        composer2.startReplaceGroup(-1872887068);
                                        RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.pill_unsupported, composer2, 0), ValueTone.Bad, composer2, 48, 0);
                                        composer2.endReplaceGroup();
                                    } else if (zContains) {
                                        composer2.startReplaceGroup(-1872883772);
                                        RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.pill_available, composer2, 0), ValueTone.Plain, composer2, 48, 0);
                                        composer2.endReplaceGroup();
                                    } else {
                                        composer2.startReplaceGroup(-1872880731);
                                        RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.settings_android, new Object[]{str18}, composer2, 0), null, composer2, 0, 2);
                                        composer2.endReplaceGroup();
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer, 54), composer, 6, 3072, 7672);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                        composer.startReplaceGroup(2140475621);
                        strStringResource = StringResources_androidKt.stringResource(R.string.settings_android, new Object[]{this.$androidRelease}, composer, 0);
                        composer.endReplaceGroup();
                        str = strStringResource;
                        if (z) {
                            if (zContains) {
                                composer.startReplaceGroup(1930579347);
                                composer.startReplaceGroup(5004770);
                                zChanged = composer.changed(this.$onProblem);
                                function2 = this.$onProblem;
                                objRememberedValue = composer.rememberedValue();
                                if (zChanged) {
                                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$1$$ExternalSyntheticLambda3
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass1.invoke$lambda$9$lambda$8(function2);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue);
                                } else {
                                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$1$$ExternalSyntheticLambda3
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass1.invoke$lambda$9$lambda$8(function2);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue);
                                }
                                function3 = (Function0) objRememberedValue;
                                composer.endReplaceGroup();
                                composer.endReplaceGroup();
                            } else {
                                composer.startReplaceGroup(1930642865);
                                composer.endReplaceGroup();
                            }
                            final String str19 = this.$androidRelease;
                            RowsKt.m9161ListRowkE2Emc(phone, strStringResource4, str, false, 0L, null, null, null, 0L, function0, null, 0, null, ComposableLambdaKt.rememberComposableLambda(1271792706, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt.PhoneOpsScreen.6.1.9
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                    invoke(rowScope, composer2, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope ListRow, Composer composer2, int i3) {
                                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                    if ((i3 & 17) == 16 && composer2.getSkipping()) {
                                        composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1271792706, i3, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous>.<anonymous> (PhoneOpsScreen.kt:119)");
                                    }
                                    if (z) {
                                        composer2.startReplaceGroup(-1872887068);
                                        RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.pill_unsupported, composer2, 0), ValueTone.Bad, composer2, 48, 0);
                                        composer2.endReplaceGroup();
                                    } else if (zContains) {
                                        composer2.startReplaceGroup(-1872883772);
                                        RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.pill_available, composer2, 0), ValueTone.Plain, composer2, 48, 0);
                                        composer2.endReplaceGroup();
                                    } else {
                                        composer2.startReplaceGroup(-1872880731);
                                        RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.settings_android, new Object[]{str19}, composer2, 0), null, composer2, 0, 2);
                                        composer2.endReplaceGroup();
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer, 54), composer, 6, 3072, 7672);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                        composer.startReplaceGroup(1930505939);
                        composer.startReplaceGroup(5004770);
                        zChanged2 = composer.changed(this.$onProblem);
                        function4 = this.$onProblem;
                        objRememberedValue2 = composer.rememberedValue();
                        if (zChanged2) {
                            objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$1$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass1.invoke$lambda$7$lambda$6(function4);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$1$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass1.invoke$lambda$7$lambda$6(function4);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue2);
                        }
                        function3 = (Function0) objRememberedValue2;
                        composer.endReplaceGroup();
                        composer.endReplaceGroup();
                        function0 = function3;
                        final String str110 = this.$androidRelease;
                        RowsKt.m9161ListRowkE2Emc(phone, strStringResource4, str, false, 0L, null, null, null, 0L, function0, null, 0, null, ComposableLambdaKt.rememberComposableLambda(1271792706, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt.PhoneOpsScreen.6.1.9
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                invoke(rowScope, composer2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(RowScope ListRow, Composer composer2, int i3) {
                                Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                if ((i3 & 17) == 16 && composer2.getSkipping()) {
                                    composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1271792706, i3, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous>.<anonymous> (PhoneOpsScreen.kt:119)");
                                }
                                if (z) {
                                    composer2.startReplaceGroup(-1872887068);
                                    RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.pill_unsupported, composer2, 0), ValueTone.Bad, composer2, 48, 0);
                                    composer2.endReplaceGroup();
                                } else if (zContains) {
                                    composer2.startReplaceGroup(-1872883772);
                                    RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.pill_available, composer2, 0), ValueTone.Plain, composer2, 48, 0);
                                    composer2.endReplaceGroup();
                                } else {
                                    composer2.startReplaceGroup(-1872880731);
                                    RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.settings_android, new Object[]{str110}, composer2, 0), null, composer2, 0, 2);
                                    composer2.endReplaceGroup();
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer, 54), composer, 6, 3072, 7672);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$7$lambda$6(Function1 function1) {
                        function1.invoke(Problem.SystemTooOld.INSTANCE);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$9$lambda$8(Function1 function1) {
                        function1.invoke(Problem.FocusMayLeak.INSTANCE);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$2, reason: invalid class name */
                /* JADX INFO: compiled from: PhoneOpsScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ Function1<ShellTransport, Unit> $onSelectTransport;
                    final /* synthetic */ SystemStatus $status;

                    /* JADX WARN: Multi-variable type inference failed */
                    AnonymousClass2(Function1<? super ShellTransport, Unit> function1, SystemStatus systemStatus) {
                        this.$onSelectTransport = function1;
                        this.$status = systemStatus;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                        if ((i & 17) == 16 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        int i2 = -1;
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-418274223, i, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous> (PhoneOpsScreen.kt:130)");
                        }
                        int i3 = 0;
                        final List listListOf = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(ShellTransport.Auto, StringResources_androidKt.stringResource(R.string.phone_transport_auto, composer, 0)), TuplesKt.to(ShellTransport.WirelessDebugging, StringResources_androidKt.stringResource(R.string.phone_transport_wireless, composer, 0)), TuplesKt.to(ShellTransport.Shizuku, StringResources_androidKt.stringResource(R.string.phone_transport_shizuku, composer, 0))});
                        List list = listListOf;
                        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add((String) ((Pair) it.next()).getSecond());
                        }
                        ArrayList arrayList2 = arrayList;
                        SystemStatus systemStatus = this.$status;
                        Iterator it2 = listListOf.iterator();
                        while (it2.hasNext()) {
                            if (((Pair) it2.next()).getFirst() == systemStatus.getShellTransport()) {
                                i2 = i3;
                                break;
                            }
                            i3++;
                        }
                        composer.startReplaceGroup(-1633490746);
                        boolean zChanged = composer.changed(this.$onSelectTransport) | composer.changed(listListOf);
                        final Function1 function1 = this.$onSelectTransport;
                        Object objRememberedValue = composer.rememberedValue();
                        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$2$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass2.invoke$lambda$3$lambda$2(function1, listListOf, ((Integer) obj).intValue());
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue);
                        }
                        Function1 function2 = (Function1) objRememberedValue;
                        composer.endReplaceGroup();
                        Modifier modifierM683padding3ABfNKs = PaddingKt.m683padding3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(12));
                        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                        Iterator it3 = list.iterator();
                        while (it3.hasNext()) {
                            arrayList3.add("phone-transport-" + ((ShellTransport) ((Pair) it3.next()).getFirst()).name());
                        }
                        ControlsKt.SegmentedControl(arrayList2, i2, function2, modifierM683padding3ABfNKs, arrayList3, composer, 3072, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$3$lambda$2(Function1 function1, List list, int i) {
                        function1.invoke(((Pair) list.get(i)).getFirst());
                        return Unit.INSTANCE;
                    }
                }

                /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$4, reason: invalid class name */
                /* JADX INFO: compiled from: PhoneOpsScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass4 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ MutableState<Boolean> $confirmUnpair$delegate;
                    final /* synthetic */ Function0<Unit> $onRepair;
                    final /* synthetic */ SystemStatus $status;

                    AnonymousClass4(Function0<Unit> function0, SystemStatus systemStatus, MutableState<Boolean> mutableState) {
                        this.$onRepair = function0;
                        this.$status = systemStatus;
                        this.$confirmUnpair$delegate = mutableState;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                        boolean zBooleanValue;
                        Composer composer2;
                        long ink3;
                        Function0 function0;
                        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                        if ((i & 17) == 16 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1333667175, i, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous> (PhoneOpsScreen.kt:172)");
                        }
                        RowsKt.m9161ListRowkE2Emc(MikaIcons.INSTANCE.getLink(), PhoneSetupCopy.INSTANCE.getREPAIR(), null, true, 0L, null, null, null, 0L, this.$onRepair, null, 0, null, ComposableSingletons$PhoneOpsScreenKt.INSTANCE.m8483getLambda$265371176$app_release(), composer, 3078, 3072, 7668);
                        Boolean wirelessPaired = this.$status.getWirelessPaired();
                        if (wirelessPaired != null) {
                            zBooleanValue = wirelessPaired.booleanValue();
                        } else {
                            zBooleanValue = !Intrinsics.areEqual(this.$status.getBuiltinShell(), BuiltinShellStatus.NotPaired.INSTANCE);
                        }
                        ImageVector close = MikaIcons.INSTANCE.getClose();
                        String unpair = PhoneSetupCopy.INSTANCE.getUNPAIR();
                        if (zBooleanValue) {
                            composer2 = composer;
                            composer2.startReplaceGroup(-1753887940);
                            ink3 = MikaTheme.INSTANCE.getColors(composer2, 6).getBad();
                        } else {
                            composer2 = composer;
                            composer2.startReplaceGroup(-1753887107);
                            ink3 = MikaTheme.INSTANCE.getColors(composer2, 6).getInk3();
                        }
                        composer.endReplaceGroup();
                        long j = ink3;
                        TileTone tileTone = zBooleanValue ? TileTone.Bad : TileTone.Neutral;
                        composer2.startReplaceGroup(-1753883511);
                        if (zBooleanValue) {
                            composer2.startReplaceGroup(5004770);
                            final MutableState mutableState = this.$confirmUnpair$delegate;
                            Object objRememberedValue = composer.rememberedValue();
                            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$4$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass4.invoke$lambda$1$lambda$0(mutableState);
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue);
                            }
                            composer.endReplaceGroup();
                            function0 = (Function0) objRememberedValue;
                        } else {
                            function0 = null;
                        }
                        composer.endReplaceGroup();
                        RowsKt.m9161ListRowkE2Emc(close, unpair, null, false, j, tileTone, null, null, 0L, function0, null, 0, null, null, composer, 6, 0, 15820);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
                        PhoneOpsScreenKt.PhoneOpsScreen$lambda$12(mutableState, true);
                        return Unit.INSTANCE;
                    }
                }

                public final void invoke(ColumnScope PageScaffold, Composer composer3, int i17) {
                    Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
                    if ((i17 & 17) == 16 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-337422401, i17, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous> (PhoneOpsScreen.kt:63)");
                    }
                    RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.settings_status, composer3, 0), null, composer3, 0, 2);
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-681570868, true, new AnonymousClass1(status, check6, onProblem, function1113, function1114, androidRelease), composer3, 54), composer3, 48, 1);
                    if (status.getSdkInt() >= 31) {
                        RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.phone_transport_title, composer3, 0), null, composer3, 0, 2);
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-418274223, true, new AnonymousClass2(function1115, status), composer3, 54), composer3, 48, 1);
                        RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.phone_transport_sub, composer3, 0), null, 0L, composer3, 0, 6);
                        final ShizukuPlatformState shizuku = status.getShizuku();
                        RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.phone_shizuku_group, composer3, 0), null, composer3, 0, 2);
                        final Function0<Unit> function1116 = function1113;
                        final Function0<Unit> function1117 = function1114;
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1197639878, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt.PhoneOpsScreen.6.3
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer4, Integer num) {
                                invoke(columnScope, composer4, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(ColumnScope GroupCard, Composer composer4, int i18) {
                                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                                if ((i18 & 17) == 16 && composer4.getSkipping()) {
                                    composer4.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1197639878, i18, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous> (PhoneOpsScreen.kt:148)");
                                }
                                RowsKt.m9161ListRowkE2Emc(MikaIcons.INSTANCE.getShield(), StringResources_androidKt.stringResource((!shizuku.getRunning() || shizuku.getPermissionGranted()) ? R.string.phone_shizuku_open_app : R.string.phone_shizuku_grant, composer4, 0), null, true, 0L, null, null, null, 0L, (shizuku.getInstalled() || shizuku.getRunning()) ? function1116 : function1117, TestTagKt.testTag(Modifier.INSTANCE, "phone-shizuku-action"), 0, null, ComposableSingletons$PhoneOpsScreenKt.INSTANCE.m8481getLambda$129343879$app_release(), composer4, 3078, 3078, 6644);
                                if (!shizuku.getInstalled() || !shizuku.getRunning()) {
                                    RowsKt.m9161ListRowkE2Emc(MikaIcons.INSTANCE.getBook(), StringResources_androidKt.stringResource(R.string.phone_shizuku_guide, composer4, 0), null, false, 0L, null, null, null, 0L, function1117, TestTagKt.testTag(Modifier.INSTANCE, "phone-shizuku-guide"), 0, null, ComposableSingletons$PhoneOpsScreenKt.INSTANCE.m8485getLambda$75919660$app_release(), composer4, 6, 3078, 6652);
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer3, 54), composer3, 48, 1);
                        RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.phone_shizuku_footer, composer3, 0), null, 0L, composer3, 0, 6);
                        RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.phone_channel, composer3, 0), null, composer3, 0, 2);
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1333667175, true, new AnonymousClass4(onRepair, status, mutableState), composer3, 54), composer3, 48, 1);
                        float f = 16;
                        RowsKt.DetailNote(PhoneSetupCopy.INSTANCE.usageSummary(status.getHelperRestart()), PhoneSetupCopy.INSTANCE.usageNote(status.getHelperRestart()), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m6302constructorimpl(f), 0.0f, Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(12), 2, null), composer3, 384, 0);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer2, 54), composer2, ((i16 >> 12) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
            if (PhoneOpsScreen$lambda$11(mutableState)) {
                composer2.startReplaceGroup(5004770);
                objRememberedValue3 = composer2.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    mutableState2 = mutableState;
                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PhoneOpsScreenKt.PhoneOpsScreen$lambda$14$lambda$13(mutableState2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue3);
                } else {
                    mutableState2 = mutableState;
                }
                composer2.endReplaceGroup();
                DialogKt.MikaDialog((Function0) objRememberedValue3, null, ComposableSingletons$PhoneOpsScreenKt.INSTANCE.m8480getLambda$1092971294$app_release(), ComposableSingletons$PhoneOpsScreenKt.INSTANCE.m8482getLambda$2129981695$app_release(), ComposableLambdaKt.rememberComposableLambda(1127975200, true, new AnonymousClass8(onUnpair, mutableState2), composer2, 54), ComposableLambdaKt.rememberComposableLambda(90964799, true, new AnonymousClass9(mutableState2), composer2, 54), null, composer2, 224646, 66);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function8 = function4;
            function9 = function5;
            function10 = function6;
            function11 = function1112;
        } else {
            if (i10 != 0) {
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue7 = new Function1() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return PhoneOpsScreenKt.PhoneOpsScreen$lambda$1$lambda$0((ShellTransport) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                }
                composerStartRestartGroup.endReplaceGroup();
                function4 = (Function1) objRememberedValue7;
            } else {
                function4 = function1;
            }
            if (i4 != 0) {
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                composerStartRestartGroup.endReplaceGroup();
                function5 = (Function0) objRememberedValue6;
            } else {
                function5 = function0;
            }
            if (i6 != 0) {
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                composerStartRestartGroup.endReplaceGroup();
                function6 = (Function0) objRememberedValue5;
            } else {
                function6 = function2;
            }
            if (i8 != 0) {
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                function7 = (Function0) objRememberedValue4;
                composerStartRestartGroup.endReplaceGroup();
            } else {
                function7 = function3;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(456916262, i3, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen (PhoneOpsScreen.kt:58)");
            }
            Lifecycle.Event event7 = Lifecycle.Event.ON_RESUME;
            composerStartRestartGroup.startReplaceGroup(5004770);
            if ((1879048192 & i3) == 536870912) {
                z = true;
            } else {
                z = false;
            }
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!z) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PhoneOpsScreenKt.PhoneOpsScreen$lambda$9$lambda$8(function7);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PhoneOpsScreenKt.PhoneOpsScreen$lambda$9$lambda$8(function7);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            int i17 = i3;
            Function0<Unit> function1116 = function7;
            LifecycleEffectKt.LifecycleEventEffect(event7, null, (Function0) objRememberedValue, composerStartRestartGroup, 6, 2);
            final Prerequisites.Check check7 = Prerequisites.INSTANCE.check(status, true);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            mutableState = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            String strStringResource7 = StringResources_androidKt.stringResource(R.string.settings_phone_ops, composerStartRestartGroup, 0);
            final Function0<Unit> function1117 = function5;
            final Function0<Unit> function1118 = function6;
            composer2 = composerStartRestartGroup;
            final Function1<? super ShellTransport, Unit> function1119 = function4;
            PageKt.PageScaffold(strStringResource7, onBack, null, null, null, ComposableLambdaKt.rememberComposableLambda(-337422401, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt.PhoneOpsScreen.6
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                    invoke(columnScope, composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$1, reason: invalid class name */
                /* JADX INFO: compiled from: PhoneOpsScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ String $androidRelease;
                    final /* synthetic */ Prerequisites.Check $check;
                    final /* synthetic */ Function0<Unit> $onGrantShizuku;
                    final /* synthetic */ Function0<Unit> $onOpenShizukuGuide;
                    final /* synthetic */ Function1<Problem, Unit> $onProblem;
                    final /* synthetic */ SystemStatus $status;

                    /* JADX WARN: Multi-variable type inference failed */
                    AnonymousClass1(SystemStatus systemStatus, Prerequisites.Check check, Function1<? super Problem, Unit> function1, Function0<Unit> function0, Function0<Unit> function2, String str) {
                        this.$status = systemStatus;
                        this.$check = check;
                        this.$onProblem = function1;
                        this.$onGrantShizuku = function0;
                        this.$onOpenShizukuGuide = function2;
                        this.$androidRelease = str;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$3$lambda$2$lambda$1(Function1 function1, Problem problem) {
                        function1.invoke(problem);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$5$lambda$4(Function1 function1, BuiltinShellStatus builtinShellStatus) {
                        function1.invoke(new Problem.PhoneHelper(builtinShellStatus));
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: Code duplicated, block: B:101:0x035e  */
                    /* JADX WARN: Code duplicated, block: B:107:? A[RETURN, SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:84:0x02ba  */
                    /* JADX WARN: Code duplicated, block: B:88:0x02d9  */
                    /* JADX WARN: Code duplicated, block: B:91:0x02ec A[DONT_INVERT] */
                    /* JADX WARN: Code duplicated, block: B:92:0x02ee  */
                    /* JADX WARN: Code duplicated, block: B:96:0x030d  */
                    /* JADX WARN: Code duplicated, block: B:98:0x031e  */
                    public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                        Function0 function0;
                        Object next;
                        Function0 function1;
                        String str;
                        String strStringResource;
                        boolean zChanged;
                        final Function1 function2;
                        Object objRememberedValue;
                        Function0 function3;
                        boolean zChanged2;
                        final Function1 function4;
                        Object objRememberedValue2;
                        int i2;
                        final ValueTone valueTone;
                        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                        if ((i & 17) == 16 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-681570868, i, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous> (PhoneOpsScreen.kt:65)");
                        }
                        Pair<String, ValueTone> pairAccessibilityValue = StatusCopy.INSTANCE.accessibilityValue(this.$status.getAccessibility());
                        final String strComponent1 = pairAccessibilityValue.component1();
                        final ValueTone valueToneComponent2 = pairAccessibilityValue.component2();
                        ImageVector hand = MikaIcons.INSTANCE.getHand();
                        String strStringResource2 = StringResources_androidKt.stringResource(R.string.settings_a11y, composer, 0);
                        Iterator<T> it = this.$check.getProblems().iterator();
                        do {
                            function0 = null;
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                        } while (!(((Problem) next) instanceof Problem.Accessibility));
                        final Problem problem = (Problem) next;
                        composer.startReplaceGroup(2140401317);
                        if (problem == null) {
                            function1 = null;
                        } else {
                            final Function1 function5 = this.$onProblem;
                            composer.startReplaceGroup(-1633490746);
                            boolean zChanged3 = composer.changed(function5) | composer.changedInstance(problem);
                            Object objRememberedValue3 = composer.rememberedValue();
                            if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$1$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass1.invoke$lambda$3$lambda$2$lambda$1(function5, problem);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue3);
                            }
                            composer.endReplaceGroup();
                            function1 = (Function0) objRememberedValue3;
                        }
                        composer.endReplaceGroup();
                        RowsKt.m9161ListRowkE2Emc(hand, strStringResource2, null, true, 0L, null, null, null, 0L, function1, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-910779509, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt.PhoneOpsScreen.6.1.3
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                invoke(rowScope, composer2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(RowScope ListRow, Composer composer2, int i3) {
                                Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                if ((i3 & 17) == 16 && composer2.getSkipping()) {
                                    composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-910779509, i3, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous>.<anonymous> (PhoneOpsScreen.kt:69)");
                                }
                                RowsKt.RowValue(strComponent1, valueToneComponent2, composer2, 0, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer, 54), composer, 3078, 3072, 7668);
                        composer.startReplaceGroup(2140407507);
                        if (this.$status.getSdkInt() >= 31) {
                            final BuiltinShellStatus builtinShell = this.$status.getBuiltinShell();
                            Pair<String, ValueTone> pairStatusValue = PhoneSetupCopy.INSTANCE.statusValue(builtinShell);
                            final String strComponent2 = pairStatusValue.component1();
                            final ValueTone valueToneComponent3 = pairStatusValue.component2();
                            final boolean zCanReconnect = PhoneSetupCopy.INSTANCE.canReconnect(builtinShell);
                            ImageVector link = MikaIcons.INSTANCE.getLink();
                            String row_title = PhoneSetupCopy.INSTANCE.getROW_TITLE();
                            String title = (zCanReconnect && (builtinShell instanceof BuiltinShellStatus.Failed)) ? PhoneSetupCopy.INSTANCE.failure(((BuiltinShellStatus.Failed) builtinShell).getReason()).getTitle() : null;
                            composer.startReplaceGroup(-1633490746);
                            boolean zChanged4 = composer.changed(this.$onProblem) | composer.changedInstance(builtinShell);
                            final Function1 function6 = this.$onProblem;
                            Object objRememberedValue4 = composer.rememberedValue();
                            if (zChanged4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$1$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass1.invoke$lambda$5$lambda$4(function6, builtinShell);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue4);
                            }
                            composer.endReplaceGroup();
                            RowsKt.m9161ListRowkE2Emc(link, row_title, title, false, 0L, null, null, null, 0L, (Function0) objRememberedValue4, null, 0, null, ComposableLambdaKt.rememberComposableLambda(717175910, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt.PhoneOpsScreen.6.1.5
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                    invoke(rowScope, composer2, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope ListRow, Composer composer2, int i3) {
                                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                    if ((i3 & 17) == 16 && composer2.getSkipping()) {
                                        composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(717175910, i3, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous>.<anonymous> (PhoneOpsScreen.kt:80)");
                                    }
                                    if (zCanReconnect) {
                                        composer2.startReplaceGroup(2011282744);
                                        RowsKt.RowValue(PhoneSetupCopy.INSTANCE.getRECONNECT(), ValueTone.Link, composer2, 48, 0);
                                    } else {
                                        composer2.startReplaceGroup(2011284508);
                                        RowsKt.RowValue(strComponent2, valueToneComponent3, composer2, 0, 0);
                                    }
                                    composer2.endReplaceGroup();
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer, 54), composer, 6, 3072, 7672);
                            ShizukuPlatformState shizuku = this.$status.getShizuku();
                            if (!shizuku.getInstalled()) {
                                i2 = R.string.phone_shizuku_not_installed;
                            } else if (shizuku.getRunning()) {
                                i2 = !shizuku.getPermissionGranted() ? R.string.phone_shizuku_perm_needed : R.string.phone_shizuku_ready;
                            } else {
                                i2 = R.string.phone_shizuku_not_running;
                            }
                            final String strStringResource3 = StringResources_androidKt.stringResource(i2, composer, 0);
                            if (shizuku.getReady()) {
                                valueTone = ValueTone.Ok;
                            } else {
                                valueTone = ((shizuku.getPermissionGranted() || !shizuku.getRunning()) && this.$status.getShellTransport() != ShellTransport.Shizuku) ? ValueTone.Plain : ValueTone.Bad;
                            }
                            RowsKt.m9161ListRowkE2Emc(MikaIcons.INSTANCE.getShield(), StringResources_androidKt.stringResource(R.string.phone_shizuku_group, composer, 0), null, false, 0L, null, null, null, 0L, (shizuku.getInstalled() || shizuku.getRunning()) ? this.$onGrantShizuku : this.$onOpenShizukuGuide, TestTagKt.testTag(Modifier.INSTANCE, "phone-shizuku-status"), 0, null, ComposableLambdaKt.rememberComposableLambda(-1808765859, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt.PhoneOpsScreen.6.1.6
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                    invoke(rowScope, composer2, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope ListRow, Composer composer2, int i3) {
                                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                    if ((i3 & 17) == 16 && composer2.getSkipping()) {
                                        composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1808765859, i3, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous>.<anonymous> (PhoneOpsScreen.kt:102)");
                                    }
                                    RowsKt.RowValue(strStringResource3, valueTone, composer2, 0, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer, 54), composer, 390, 3078, 6648);
                        }
                        composer.endReplaceGroup();
                        final boolean z = this.$status.getSdkInt() < 31;
                        final boolean zContains = this.$check.getProblems().contains(Problem.FocusMayLeak.INSTANCE);
                        ImageVector phone = MikaIcons.INSTANCE.getPhone();
                        String strStringResource4 = StringResources_androidKt.stringResource(R.string.settings_system_version, composer, 0);
                        if (!z) {
                            if (zContains) {
                                composer.startReplaceGroup(2140478635);
                                strStringResource = StringResources_androidKt.stringResource(R.string.settings_android_focus, new Object[]{this.$androidRelease}, composer, 0);
                                composer.endReplaceGroup();
                            } else {
                                composer.startReplaceGroup(1930417681);
                                composer.endReplaceGroup();
                                str = null;
                            }
                            if (z) {
                                if (zContains) {
                                    composer.startReplaceGroup(1930579347);
                                    composer.startReplaceGroup(5004770);
                                    zChanged = composer.changed(this.$onProblem);
                                    function2 = this.$onProblem;
                                    objRememberedValue = composer.rememberedValue();
                                    if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$1$$ExternalSyntheticLambda3
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass1.invoke$lambda$9$lambda$8(function2);
                                            }
                                        };
                                        composer.updateRememberedValue(objRememberedValue);
                                    }
                                    function3 = (Function0) objRememberedValue;
                                    composer.endReplaceGroup();
                                    composer.endReplaceGroup();
                                } else {
                                    composer.startReplaceGroup(1930642865);
                                    composer.endReplaceGroup();
                                }
                                final String str110 = this.$androidRelease;
                                RowsKt.m9161ListRowkE2Emc(phone, strStringResource4, str, false, 0L, null, null, null, 0L, function0, null, 0, null, ComposableLambdaKt.rememberComposableLambda(1271792706, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt.PhoneOpsScreen.6.1.9
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                        invoke(rowScope, composer2, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(RowScope ListRow, Composer composer2, int i3) {
                                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                        if ((i3 & 17) == 16 && composer2.getSkipping()) {
                                            composer2.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1271792706, i3, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous>.<anonymous> (PhoneOpsScreen.kt:119)");
                                        }
                                        if (z) {
                                            composer2.startReplaceGroup(-1872887068);
                                            RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.pill_unsupported, composer2, 0), ValueTone.Bad, composer2, 48, 0);
                                            composer2.endReplaceGroup();
                                        } else if (zContains) {
                                            composer2.startReplaceGroup(-1872883772);
                                            RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.pill_available, composer2, 0), ValueTone.Plain, composer2, 48, 0);
                                            composer2.endReplaceGroup();
                                        } else {
                                            composer2.startReplaceGroup(-1872880731);
                                            RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.settings_android, new Object[]{str110}, composer2, 0), null, composer2, 0, 2);
                                            composer2.endReplaceGroup();
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer, 54), composer, 6, 3072, 7672);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                            composer.startReplaceGroup(1930505939);
                            composer.startReplaceGroup(5004770);
                            zChanged2 = composer.changed(this.$onProblem);
                            function4 = this.$onProblem;
                            objRememberedValue2 = composer.rememberedValue();
                            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$1$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass1.invoke$lambda$7$lambda$6(function4);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue2);
                            }
                            function3 = (Function0) objRememberedValue2;
                            composer.endReplaceGroup();
                            composer.endReplaceGroup();
                            function0 = function3;
                            final String str111 = this.$androidRelease;
                            RowsKt.m9161ListRowkE2Emc(phone, strStringResource4, str, false, 0L, null, null, null, 0L, function0, null, 0, null, ComposableLambdaKt.rememberComposableLambda(1271792706, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt.PhoneOpsScreen.6.1.9
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                    invoke(rowScope, composer2, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope ListRow, Composer composer2, int i3) {
                                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                    if ((i3 & 17) == 16 && composer2.getSkipping()) {
                                        composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1271792706, i3, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous>.<anonymous> (PhoneOpsScreen.kt:119)");
                                    }
                                    if (z) {
                                        composer2.startReplaceGroup(-1872887068);
                                        RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.pill_unsupported, composer2, 0), ValueTone.Bad, composer2, 48, 0);
                                        composer2.endReplaceGroup();
                                    } else if (zContains) {
                                        composer2.startReplaceGroup(-1872883772);
                                        RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.pill_available, composer2, 0), ValueTone.Plain, composer2, 48, 0);
                                        composer2.endReplaceGroup();
                                    } else {
                                        composer2.startReplaceGroup(-1872880731);
                                        RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.settings_android, new Object[]{str111}, composer2, 0), null, composer2, 0, 2);
                                        composer2.endReplaceGroup();
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer, 54), composer, 6, 3072, 7672);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                        composer.startReplaceGroup(2140475621);
                        strStringResource = StringResources_androidKt.stringResource(R.string.settings_android, new Object[]{this.$androidRelease}, composer, 0);
                        composer.endReplaceGroup();
                        str = strStringResource;
                        if (z) {
                            if (zContains) {
                                composer.startReplaceGroup(1930579347);
                                composer.startReplaceGroup(5004770);
                                zChanged = composer.changed(this.$onProblem);
                                function2 = this.$onProblem;
                                objRememberedValue = composer.rememberedValue();
                                if (zChanged) {
                                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$1$$ExternalSyntheticLambda3
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass1.invoke$lambda$9$lambda$8(function2);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue);
                                } else {
                                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$1$$ExternalSyntheticLambda3
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass1.invoke$lambda$9$lambda$8(function2);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue);
                                }
                                function3 = (Function0) objRememberedValue;
                                composer.endReplaceGroup();
                                composer.endReplaceGroup();
                            } else {
                                composer.startReplaceGroup(1930642865);
                                composer.endReplaceGroup();
                            }
                            final String str112 = this.$androidRelease;
                            RowsKt.m9161ListRowkE2Emc(phone, strStringResource4, str, false, 0L, null, null, null, 0L, function0, null, 0, null, ComposableLambdaKt.rememberComposableLambda(1271792706, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt.PhoneOpsScreen.6.1.9
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                    invoke(rowScope, composer2, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope ListRow, Composer composer2, int i3) {
                                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                    if ((i3 & 17) == 16 && composer2.getSkipping()) {
                                        composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1271792706, i3, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous>.<anonymous> (PhoneOpsScreen.kt:119)");
                                    }
                                    if (z) {
                                        composer2.startReplaceGroup(-1872887068);
                                        RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.pill_unsupported, composer2, 0), ValueTone.Bad, composer2, 48, 0);
                                        composer2.endReplaceGroup();
                                    } else if (zContains) {
                                        composer2.startReplaceGroup(-1872883772);
                                        RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.pill_available, composer2, 0), ValueTone.Plain, composer2, 48, 0);
                                        composer2.endReplaceGroup();
                                    } else {
                                        composer2.startReplaceGroup(-1872880731);
                                        RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.settings_android, new Object[]{str112}, composer2, 0), null, composer2, 0, 2);
                                        composer2.endReplaceGroup();
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer, 54), composer, 6, 3072, 7672);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                        composer.startReplaceGroup(1930505939);
                        composer.startReplaceGroup(5004770);
                        zChanged2 = composer.changed(this.$onProblem);
                        function4 = this.$onProblem;
                        objRememberedValue2 = composer.rememberedValue();
                        if (zChanged2) {
                            objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$1$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass1.invoke$lambda$7$lambda$6(function4);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$1$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass1.invoke$lambda$7$lambda$6(function4);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue2);
                        }
                        function3 = (Function0) objRememberedValue2;
                        composer.endReplaceGroup();
                        composer.endReplaceGroup();
                        function0 = function3;
                        final String str113 = this.$androidRelease;
                        RowsKt.m9161ListRowkE2Emc(phone, strStringResource4, str, false, 0L, null, null, null, 0L, function0, null, 0, null, ComposableLambdaKt.rememberComposableLambda(1271792706, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt.PhoneOpsScreen.6.1.9
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                invoke(rowScope, composer2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(RowScope ListRow, Composer composer2, int i3) {
                                Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                if ((i3 & 17) == 16 && composer2.getSkipping()) {
                                    composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1271792706, i3, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous>.<anonymous> (PhoneOpsScreen.kt:119)");
                                }
                                if (z) {
                                    composer2.startReplaceGroup(-1872887068);
                                    RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.pill_unsupported, composer2, 0), ValueTone.Bad, composer2, 48, 0);
                                    composer2.endReplaceGroup();
                                } else if (zContains) {
                                    composer2.startReplaceGroup(-1872883772);
                                    RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.pill_available, composer2, 0), ValueTone.Plain, composer2, 48, 0);
                                    composer2.endReplaceGroup();
                                } else {
                                    composer2.startReplaceGroup(-1872880731);
                                    RowsKt.RowValue(StringResources_androidKt.stringResource(R.string.settings_android, new Object[]{str113}, composer2, 0), null, composer2, 0, 2);
                                    composer2.endReplaceGroup();
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer, 54), composer, 6, 3072, 7672);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$7$lambda$6(Function1 function1) {
                        function1.invoke(Problem.SystemTooOld.INSTANCE);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$9$lambda$8(Function1 function1) {
                        function1.invoke(Problem.FocusMayLeak.INSTANCE);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$2, reason: invalid class name */
                /* JADX INFO: compiled from: PhoneOpsScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ Function1<ShellTransport, Unit> $onSelectTransport;
                    final /* synthetic */ SystemStatus $status;

                    /* JADX WARN: Multi-variable type inference failed */
                    AnonymousClass2(Function1<? super ShellTransport, Unit> function1, SystemStatus systemStatus) {
                        this.$onSelectTransport = function1;
                        this.$status = systemStatus;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                        if ((i & 17) == 16 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        int i2 = -1;
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-418274223, i, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous> (PhoneOpsScreen.kt:130)");
                        }
                        int i3 = 0;
                        final List listListOf = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(ShellTransport.Auto, StringResources_androidKt.stringResource(R.string.phone_transport_auto, composer, 0)), TuplesKt.to(ShellTransport.WirelessDebugging, StringResources_androidKt.stringResource(R.string.phone_transport_wireless, composer, 0)), TuplesKt.to(ShellTransport.Shizuku, StringResources_androidKt.stringResource(R.string.phone_transport_shizuku, composer, 0))});
                        List list = listListOf;
                        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add((String) ((Pair) it.next()).getSecond());
                        }
                        ArrayList arrayList2 = arrayList;
                        SystemStatus systemStatus = this.$status;
                        Iterator it2 = listListOf.iterator();
                        while (it2.hasNext()) {
                            if (((Pair) it2.next()).getFirst() == systemStatus.getShellTransport()) {
                                i2 = i3;
                                break;
                            }
                            i3++;
                        }
                        composer.startReplaceGroup(-1633490746);
                        boolean zChanged = composer.changed(this.$onSelectTransport) | composer.changed(listListOf);
                        final Function1 function1 = this.$onSelectTransport;
                        Object objRememberedValue = composer.rememberedValue();
                        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$2$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass2.invoke$lambda$3$lambda$2(function1, listListOf, ((Integer) obj).intValue());
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue);
                        }
                        Function1 function2 = (Function1) objRememberedValue;
                        composer.endReplaceGroup();
                        Modifier modifierM683padding3ABfNKs = PaddingKt.m683padding3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(12));
                        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                        Iterator it3 = list.iterator();
                        while (it3.hasNext()) {
                            arrayList3.add("phone-transport-" + ((ShellTransport) ((Pair) it3.next()).getFirst()).name());
                        }
                        ControlsKt.SegmentedControl(arrayList2, i2, function2, modifierM683padding3ABfNKs, arrayList3, composer, 3072, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$3$lambda$2(Function1 function1, List list, int i) {
                        function1.invoke(((Pair) list.get(i)).getFirst());
                        return Unit.INSTANCE;
                    }
                }

                /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$4, reason: invalid class name */
                /* JADX INFO: compiled from: PhoneOpsScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass4 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ MutableState<Boolean> $confirmUnpair$delegate;
                    final /* synthetic */ Function0<Unit> $onRepair;
                    final /* synthetic */ SystemStatus $status;

                    AnonymousClass4(Function0<Unit> function0, SystemStatus systemStatus, MutableState<Boolean> mutableState) {
                        this.$onRepair = function0;
                        this.$status = systemStatus;
                        this.$confirmUnpair$delegate = mutableState;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                        boolean zBooleanValue;
                        Composer composer2;
                        long ink3;
                        Function0 function0;
                        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                        if ((i & 17) == 16 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1333667175, i, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous> (PhoneOpsScreen.kt:172)");
                        }
                        RowsKt.m9161ListRowkE2Emc(MikaIcons.INSTANCE.getLink(), PhoneSetupCopy.INSTANCE.getREPAIR(), null, true, 0L, null, null, null, 0L, this.$onRepair, null, 0, null, ComposableSingletons$PhoneOpsScreenKt.INSTANCE.m8483getLambda$265371176$app_release(), composer, 3078, 3072, 7668);
                        Boolean wirelessPaired = this.$status.getWirelessPaired();
                        if (wirelessPaired != null) {
                            zBooleanValue = wirelessPaired.booleanValue();
                        } else {
                            zBooleanValue = !Intrinsics.areEqual(this.$status.getBuiltinShell(), BuiltinShellStatus.NotPaired.INSTANCE);
                        }
                        ImageVector close = MikaIcons.INSTANCE.getClose();
                        String unpair = PhoneSetupCopy.INSTANCE.getUNPAIR();
                        if (zBooleanValue) {
                            composer2 = composer;
                            composer2.startReplaceGroup(-1753887940);
                            ink3 = MikaTheme.INSTANCE.getColors(composer2, 6).getBad();
                        } else {
                            composer2 = composer;
                            composer2.startReplaceGroup(-1753887107);
                            ink3 = MikaTheme.INSTANCE.getColors(composer2, 6).getInk3();
                        }
                        composer.endReplaceGroup();
                        long j = ink3;
                        TileTone tileTone = zBooleanValue ? TileTone.Bad : TileTone.Neutral;
                        composer2.startReplaceGroup(-1753883511);
                        if (zBooleanValue) {
                            composer2.startReplaceGroup(5004770);
                            final MutableState mutableState = this.$confirmUnpair$delegate;
                            Object objRememberedValue = composer.rememberedValue();
                            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$6$4$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return PhoneOpsScreenKt.AnonymousClass6.AnonymousClass4.invoke$lambda$1$lambda$0(mutableState);
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue);
                            }
                            composer.endReplaceGroup();
                            function0 = (Function0) objRememberedValue;
                        } else {
                            function0 = null;
                        }
                        composer.endReplaceGroup();
                        RowsKt.m9161ListRowkE2Emc(close, unpair, null, false, j, tileTone, null, null, 0L, function0, null, 0, null, null, composer, 6, 0, 15820);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
                        PhoneOpsScreenKt.PhoneOpsScreen$lambda$12(mutableState, true);
                        return Unit.INSTANCE;
                    }
                }

                public final void invoke(ColumnScope PageScaffold, Composer composer3, int i18) {
                    Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
                    if ((i18 & 17) == 16 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-337422401, i18, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous> (PhoneOpsScreen.kt:63)");
                    }
                    RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.settings_status, composer3, 0), null, composer3, 0, 2);
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-681570868, true, new AnonymousClass1(status, check7, onProblem, function1117, function1118, androidRelease), composer3, 54), composer3, 48, 1);
                    if (status.getSdkInt() >= 31) {
                        RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.phone_transport_title, composer3, 0), null, composer3, 0, 2);
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-418274223, true, new AnonymousClass2(function1119, status), composer3, 54), composer3, 48, 1);
                        RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.phone_transport_sub, composer3, 0), null, 0L, composer3, 0, 6);
                        final ShizukuPlatformState shizuku = status.getShizuku();
                        RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.phone_shizuku_group, composer3, 0), null, composer3, 0, 2);
                        final Function0<Unit> function11110 = function1117;
                        final Function0<Unit> function11111 = function1118;
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1197639878, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt.PhoneOpsScreen.6.3
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer4, Integer num) {
                                invoke(columnScope, composer4, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(ColumnScope GroupCard, Composer composer4, int i19) {
                                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                                if ((i19 & 17) == 16 && composer4.getSkipping()) {
                                    composer4.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1197639878, i19, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous>.<anonymous> (PhoneOpsScreen.kt:148)");
                                }
                                RowsKt.m9161ListRowkE2Emc(MikaIcons.INSTANCE.getShield(), StringResources_androidKt.stringResource((!shizuku.getRunning() || shizuku.getPermissionGranted()) ? R.string.phone_shizuku_open_app : R.string.phone_shizuku_grant, composer4, 0), null, true, 0L, null, null, null, 0L, (shizuku.getInstalled() || shizuku.getRunning()) ? function11110 : function11111, TestTagKt.testTag(Modifier.INSTANCE, "phone-shizuku-action"), 0, null, ComposableSingletons$PhoneOpsScreenKt.INSTANCE.m8481getLambda$129343879$app_release(), composer4, 3078, 3078, 6644);
                                if (!shizuku.getInstalled() || !shizuku.getRunning()) {
                                    RowsKt.m9161ListRowkE2Emc(MikaIcons.INSTANCE.getBook(), StringResources_androidKt.stringResource(R.string.phone_shizuku_guide, composer4, 0), null, false, 0L, null, null, null, 0L, function11111, TestTagKt.testTag(Modifier.INSTANCE, "phone-shizuku-guide"), 0, null, ComposableSingletons$PhoneOpsScreenKt.INSTANCE.m8485getLambda$75919660$app_release(), composer4, 6, 3078, 6652);
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer3, 54), composer3, 48, 1);
                        RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.phone_shizuku_footer, composer3, 0), null, 0L, composer3, 0, 6);
                        RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.phone_channel, composer3, 0), null, composer3, 0, 2);
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1333667175, true, new AnonymousClass4(onRepair, status, mutableState), composer3, 54), composer3, 48, 1);
                        float f = 16;
                        RowsKt.DetailNote(PhoneSetupCopy.INSTANCE.usageSummary(status.getHelperRestart()), PhoneSetupCopy.INSTANCE.usageNote(status.getHelperRestart()), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m6302constructorimpl(f), 0.0f, Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(12), 2, null), composer3, 384, 0);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer2, 54), composer2, ((i17 >> 12) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
            if (PhoneOpsScreen$lambda$11(mutableState)) {
                composer2.startReplaceGroup(5004770);
                objRememberedValue3 = composer2.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    mutableState2 = mutableState;
                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PhoneOpsScreenKt.PhoneOpsScreen$lambda$14$lambda$13(mutableState2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue3);
                } else {
                    mutableState2 = mutableState;
                }
                composer2.endReplaceGroup();
                DialogKt.MikaDialog((Function0) objRememberedValue3, null, ComposableSingletons$PhoneOpsScreenKt.INSTANCE.m8480getLambda$1092971294$app_release(), ComposableSingletons$PhoneOpsScreenKt.INSTANCE.m8482getLambda$2129981695$app_release(), ComposableLambdaKt.rememberComposableLambda(1127975200, true, new AnonymousClass8(onUnpair, mutableState2), composer2, 54), ComposableLambdaKt.rememberComposableLambda(90964799, true, new AnonymousClass9(mutableState2), composer2, 54), null, composer2, 224646, 66);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function8 = function4;
            function9 = function5;
            function10 = function6;
            function11 = function1116;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PhoneOpsScreenKt.PhoneOpsScreen$lambda$15(status, androidRelease, onProblem, onRepair, onUnpair, onBack, function8, function9, function10, function11, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhoneOpsScreen$lambda$9$lambda$8(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    private static final boolean PhoneOpsScreen$lambda$11(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PhoneOpsScreen$lambda$12(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhoneOpsScreen$lambda$14$lambda$13(MutableState mutableState) {
        PhoneOpsScreen$lambda$12(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$8, reason: invalid class name */
    /* JADX INFO: compiled from: PhoneOpsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass8 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $confirmUnpair$delegate;
        final /* synthetic */ Function0<Unit> $onUnpair;

        AnonymousClass8(Function0<Unit> function0, MutableState<Boolean> mutableState) {
            this.$onUnpair = function0;
            this.$confirmUnpair$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Function0 function0, MutableState mutableState) {
            PhoneOpsScreenKt.PhoneOpsScreen$lambda$12(mutableState, false);
            function0.invoke();
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1127975200, i, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous> (PhoneOpsScreen.kt:196)");
            }
            composer.startReplaceGroup(-1633490746);
            boolean zChanged = composer.changed(this.$onUnpair);
            final Function0<Unit> function0 = this.$onUnpair;
            final MutableState<Boolean> mutableState = this.$confirmUnpair$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$8$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PhoneOpsScreenKt.AnonymousClass8.invoke$lambda$1$lambda$0(function0, mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$PhoneOpsScreenKt.INSTANCE.m8484getLambda$44107965$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$9, reason: invalid class name */
    /* JADX INFO: compiled from: PhoneOpsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass9 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $confirmUnpair$delegate;

        AnonymousClass9(MutableState<Boolean> mutableState) {
            this.$confirmUnpair$delegate = mutableState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
            PhoneOpsScreenKt.PhoneOpsScreen$lambda$12(mutableState, false);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(90964799, i, -1, "com.wangzan101.mika.settings.ui.PhoneOpsScreen.<anonymous> (PhoneOpsScreen.kt:198)");
            }
            composer.startReplaceGroup(5004770);
            final MutableState<Boolean> mutableState = this.$confirmUnpair$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.PhoneOpsScreenKt$PhoneOpsScreen$9$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PhoneOpsScreenKt.AnonymousClass9.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$PhoneOpsScreenKt.INSTANCE.m8479getLambda$1081118366$app_release(), composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }
}

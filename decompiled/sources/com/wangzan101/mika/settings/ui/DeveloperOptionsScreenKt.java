package com.wangzan101.mika.settings.ui;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.TestTagKt;
import androidx.profileinstaller.ProfileVerifier;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.agent.SpeedFlags;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.task.ui.RunMetricsCopy;
import com.wangzan101.mika.task.ui.RunTraceSectionKt;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.components.PageKt;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.SurfacesKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: DeveloperOptionsScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u009d\u0001\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00050\t2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000b2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00050\t2\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000bH\u0007¢\u0006\u0002\u0010\u0014\u001aD\u0010\u0015\u001a\u00020\u00052\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\t2\u0013\b\u0002\u0010\u0019\u001a\r\u0012\u0004\u0012\u00020\u00050\u000b¢\u0006\u0002\b\u001aH\u0003¢\u0006\u0002\u0010\u001b\"\u0011\u0010\u0000\u001a\u00020\u00018F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u001c"}, d2 = {"DEVELOPER_NOTE", "", "getDEVELOPER_NOTE", "()Ljava/lang/String;", "DeveloperOptionsScreen", "", "speed", "Lcom/wangzan101/mika/core/agent/SpeedFlags;", "onSpeed", "Lkotlin/Function1;", "onBack", "Lkotlin/Function0;", "grounding", "Lcom/wangzan101/mika/settings/ui/GroundingSetting;", "onGrounding", "", "onOpenRunStats", "deviceFiles", "onDeviceFiles", "onDeviceDirectories", "(Lcom/wangzan101/mika/core/agent/SpeedFlags;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lcom/wangzan101/mika/settings/ui/GroundingSetting;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "SwitchGroup", "switches", "", "Lcom/wangzan101/mika/settings/ui/DevSwitch;", "extra", "Landroidx/compose/runtime/Composable;", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class DeveloperOptionsScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DeveloperOptionsScreen$lambda$4(SpeedFlags speedFlags, Function1 function1, Function0 function0, GroundingSetting groundingSetting, Function1 function2, Function0 function3, boolean z, Function1 function4, Function0 function5, int i, int i2, Composer composer, int i3) {
        DeveloperOptionsScreen(speedFlags, function1, function0, groundingSetting, function2, function3, z, function4, function5, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SwitchGroup$lambda$5(List list, Function1 function1, Function2 function2, int i, int i2, Composer composer, int i3) {
        SwitchGroup(list, function1, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final String getDEVELOPER_NOTE() {
        return UiTextKt.tr(R.string.dev_note, new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DeveloperOptionsScreen$lambda$1$lambda$0(boolean z) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DeveloperOptionsScreen$lambda$3$lambda$2(boolean z) {
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0137  */
    /* JADX WARN: Code duplicated, block: B:104:0x013a  */
    /* JADX WARN: Code duplicated, block: B:105:0x013d  */
    /* JADX WARN: Code duplicated, block: B:108:0x0144  */
    /* JADX WARN: Code duplicated, block: B:110:0x0153  */
    /* JADX WARN: Code duplicated, block: B:112:0x0163  */
    /* JADX WARN: Code duplicated, block: B:114:0x0167  */
    /* JADX WARN: Code duplicated, block: B:115:0x016a  */
    /* JADX WARN: Code duplicated, block: B:118:0x016f  */
    /* JADX WARN: Code duplicated, block: B:120:0x0172  */
    /* JADX WARN: Code duplicated, block: B:122:0x0181  */
    /* JADX WARN: Code duplicated, block: B:124:0x0191  */
    /* JADX WARN: Code duplicated, block: B:126:0x0195  */
    /* JADX WARN: Code duplicated, block: B:127:0x0198  */
    /* JADX WARN: Code duplicated, block: B:130:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:133:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:137:0x0205  */
    /* JADX WARN: Code duplicated, block: B:139:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x0087  */
    /* JADX WARN: Code duplicated, block: B:47:0x008a  */
    /* JADX WARN: Code duplicated, block: B:49:0x008e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0096  */
    /* JADX WARN: Code duplicated, block: B:52:0x0099  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:71:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:81:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:88:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:89:0x0103  */
    /* JADX WARN: Code duplicated, block: B:91:0x0109  */
    /* JADX WARN: Code duplicated, block: B:93:0x010f  */
    /* JADX WARN: Code duplicated, block: B:94:0x0112  */
    /* JADX WARN: Code duplicated, block: B:98:0x0120  */
    public static final void DeveloperOptionsScreen(final SpeedFlags speed, final Function1<? super SpeedFlags, Unit> onSpeed, final Function0<Unit> onBack, GroundingSetting groundingSetting, Function1<? super Boolean, Unit> function1, Function0<Unit> function0, boolean z, Function1<? super Boolean, Unit> function2, Function0<Unit> function3, Composer composer, final int i, final int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        boolean z2;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        GroundingSetting groundingSetting2;
        Function1<? super Boolean, Unit> function4;
        Function0<Unit> function5;
        Function1<? super Boolean, Unit> function6;
        Function0<Unit> function7;
        final boolean z3;
        final GroundingSetting groundingSetting3;
        final Function1<? super Boolean, Unit> function8;
        final Function0<Unit> function9;
        final Function1<? super Boolean, Unit> function10;
        final Function0<Unit> function11;
        Object objRememberedValue;
        Object objRememberedValue2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(speed, "speed");
        Intrinsics.checkNotNullParameter(onSpeed, "onSpeed");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1754761858);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(speed) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onSpeed) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onBack) ? 256 : 128;
        }
        int i14 = i2 & 8;
        if (i14 == 0) {
            if ((i & 3072) == 0) {
                i3 |= composerStartRestartGroup.changed(groundingSetting) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((i & CpioConstants.C_ISBLK) == 0) {
                    if (composerStartRestartGroup.changedInstance(function1)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 32;
                if (i6 != 0) {
                    if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                        if (composerStartRestartGroup.changedInstance(function0)) {
                            i7 = 131072;
                        } else {
                            i7 = 65536;
                        }
                        i3 |= i7;
                    }
                    i8 = i2 & 64;
                    if (i8 != 0) {
                        i3 |= 1572864;
                        z2 = z;
                    } else {
                        z2 = z;
                        if ((i & 1572864) == 0) {
                            if (composerStartRestartGroup.changed(z2)) {
                                i9 = 1048576;
                            } else {
                                i9 = 524288;
                            }
                            i3 |= i9;
                        }
                    }
                    i10 = i2 & 128;
                    if (i10 != 0) {
                        i3 |= 12582912;
                    } else if ((i & 12582912) == 0) {
                        if (composerStartRestartGroup.changedInstance(function2)) {
                            i11 = 8388608;
                        } else {
                            i11 = 4194304;
                        }
                        i3 |= i11;
                    }
                    i12 = i2 & 256;
                    if (i12 != 0) {
                        i3 |= 100663296;
                    } else if ((i & 100663296) == 0) {
                        if (composerStartRestartGroup.changedInstance(function3)) {
                            i13 = 67108864;
                        } else {
                            i13 = 33554432;
                        }
                        i3 |= i13;
                    }
                    if ((i3 & 38347923) == 38347922 || !composerStartRestartGroup.getSkipping()) {
                        if (i14 != 0) {
                            groundingSetting2 = null;
                        } else {
                            groundingSetting2 = groundingSetting;
                        }
                        if (i4 != 0) {
                            composerStartRestartGroup.startReplaceGroup(1849434622);
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return DeveloperOptionsScreenKt.DeveloperOptionsScreen$lambda$1$lambda$0(((Boolean) obj).booleanValue());
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            function4 = (Function1) objRememberedValue2;
                        } else {
                            function4 = function1;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        } else {
                            function5 = function0;
                        }
                        if (i8 != 0) {
                            z2 = false;
                        }
                        if (i10 != 0) {
                            composerStartRestartGroup.startReplaceGroup(1849434622);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return DeveloperOptionsScreenKt.DeveloperOptionsScreen$lambda$3$lambda$2(((Boolean) obj).booleanValue());
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            function6 = (Function1) objRememberedValue;
                        } else {
                            function6 = function2;
                        }
                        if (i12 != 0) {
                            function7 = null;
                        } else {
                            function7 = function3;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1754761858, i3, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen (DeveloperOptionsScreen.kt:75)");
                        }
                        final GroundingSetting groundingSetting4 = groundingSetting2;
                        final Function1<? super Boolean, Unit> function12 = function6;
                        final boolean z4 = z2;
                        final Function0<Unit> function13 = function7;
                        final Function1<? super Boolean, Unit> function14 = function4;
                        final Function0<Unit> function15 = function5;
                        PageKt.PageScaffold(UiTextKt.tr(R.string.settings_developer, new Object[0]), onBack, null, null, null, ComposableLambdaKt.rememberComposableLambda(1109897879, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt.DeveloperOptionsScreen.3
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                                invoke(columnScope, composer2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$DeveloperOptionsScreen$3$1, reason: invalid class name */
                            /* JADX INFO: compiled from: DeveloperOptionsScreen.kt */
                            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                            static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
                                final /* synthetic */ boolean $deviceFiles;
                                final /* synthetic */ Function0<Unit> $onDeviceDirectories;
                                final /* synthetic */ Function1<Boolean, Unit> $onDeviceFiles;

                                /* JADX WARN: Multi-variable type inference failed */
                                AnonymousClass1(Function1<? super Boolean, Unit> function1, boolean z, Function0<Unit> function0) {
                                    this.$onDeviceFiles = function1;
                                    this.$deviceFiles = z;
                                    this.$onDeviceDirectories = function0;
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                    invoke(composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Unit invoke$lambda$1$lambda$0(Function1 function1, boolean z) {
                                    function1.invoke(Boolean.valueOf(!z));
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer, int i) {
                                    if ((i & 3) == 2 && composer.getSkipping()) {
                                        composer.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-493809662, i, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:81)");
                                    }
                                    String strTr = UiTextKt.tr(R.string.dev_device_files, new Object[0]);
                                    String strTr2 = UiTextKt.tr(R.string.dev_device_files_sub, new Object[0]);
                                    composer.startReplaceGroup(-1633490746);
                                    boolean zChanged = composer.changed(this.$onDeviceFiles) | composer.changed(this.$deviceFiles);
                                    final Function1<Boolean, Unit> function1 = this.$onDeviceFiles;
                                    final boolean z = this.$deviceFiles;
                                    Object objRememberedValue = composer.rememberedValue();
                                    if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$DeveloperOptionsScreen$3$1$$ExternalSyntheticLambda0
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return DeveloperOptionsScreenKt.AnonymousClass3.AnonymousClass1.invoke$lambda$1$lambda$0(function1, z);
                                            }
                                        };
                                        composer.updateRememberedValue(objRememberedValue);
                                    }
                                    composer.endReplaceGroup();
                                    final boolean z2 = this.$deviceFiles;
                                    final Function1<Boolean, Unit> function2 = this.$onDeviceFiles;
                                    RowsKt.m9161ListRowkE2Emc(null, strTr, null, false, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, strTr2, ComposableLambdaKt.rememberComposableLambda(-2023971263, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt.DeveloperOptionsScreen.3.1.2
                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                            invoke(rowScope, composer2, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                                            Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                            if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                                composer2.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-2023971263, i2, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:82)");
                                            }
                                            ControlsKt.MikaSwitch(z2, function2, TestTagKt.testTag(Modifier.INSTANCE, "dev-device-files"), false, composer2, 384, 8);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }, composer, 54), composer, 6, 3072, 3580);
                                    if (this.$onDeviceDirectories != null) {
                                        RowsKt.m9161ListRowkE2Emc(null, UiTextKt.tr(R.string.device_dirs_entry, new Object[0]), null, false, 0L, null, null, null, 0L, this.$onDeviceDirectories, null, 0, null, ComposableSingletons$DeveloperOptionsScreenKt.INSTANCE.m8458getLambda$14458468$app_release(), composer, 6, 3072, 7676);
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }

                            /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$DeveloperOptionsScreen$3$2, reason: invalid class name */
                            /* JADX INFO: compiled from: DeveloperOptionsScreen.kt */
                            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                            static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
                                final /* synthetic */ GroundingSetting $grounding;
                                final /* synthetic */ Function1<Boolean, Unit> $onGrounding;

                                /* JADX WARN: Multi-variable type inference failed */
                                AnonymousClass2(GroundingSetting groundingSetting, Function1<? super Boolean, Unit> function1) {
                                    this.$grounding = groundingSetting;
                                    this.$onGrounding = function1;
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                                    invoke(columnScope, composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Unit invoke$lambda$1$lambda$0(Function1 function1, GroundingSetting groundingSetting) {
                                    function1.invoke(Boolean.valueOf(!groundingSetting.getVerified()));
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                                    Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                                    if ((i & 17) == 16 && composer.getSkipping()) {
                                        composer.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-721570775, i, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:91)");
                                    }
                                    String title = GroundingCopy.INSTANCE.getTITLE();
                                    String strSubtitle = GroundingCopy.INSTANCE.subtitle(this.$grounding.getModel());
                                    composer.startReplaceGroup(-1633490746);
                                    boolean zChanged = composer.changed(this.$onGrounding) | composer.changed(this.$grounding);
                                    final Function1<Boolean, Unit> function1 = this.$onGrounding;
                                    final GroundingSetting groundingSetting = this.$grounding;
                                    Object objRememberedValue = composer.rememberedValue();
                                    if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$DeveloperOptionsScreen$3$2$$ExternalSyntheticLambda0
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return DeveloperOptionsScreenKt.AnonymousClass3.AnonymousClass2.invoke$lambda$1$lambda$0(function1, groundingSetting);
                                            }
                                        };
                                        composer.updateRememberedValue(objRememberedValue);
                                    }
                                    composer.endReplaceGroup();
                                    final GroundingSetting groundingSetting2 = this.$grounding;
                                    final Function1<Boolean, Unit> function2 = this.$onGrounding;
                                    RowsKt.m9161ListRowkE2Emc(null, title, strSubtitle, true, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, ComposableLambdaKt.rememberComposableLambda(1866324136, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt.DeveloperOptionsScreen.3.2.2
                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                            invoke(rowScope, composer2, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                                            Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                            if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                                composer2.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(1866324136, i2, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:92)");
                                            }
                                            ControlsKt.MikaSwitch(groundingSetting2.getVerified(), function2, TestTagKt.testTag(Modifier.INSTANCE, "dev-grounding-verified"), false, composer2, 384, 8);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }, composer, 54), composer, 3078, 3072, 7664);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }

                            public final void invoke(ColumnScope PageScaffold, Composer composer2, int i15) {
                                Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
                                if ((i15 & 17) == 16 && composer2.getSkipping()) {
                                    composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1109897879, i15, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous> (DeveloperOptionsScreen.kt:77)");
                                }
                                RowsKt.GroupLabel(UiTextKt.tr(R.string.dev_speed, new Object[0]), null, composer2, 0, 2);
                                DeveloperOptionsScreenKt.SwitchGroup(DeveloperSwitches.INSTANCE.speed(speed), onSpeed, null, composer2, 0, 4);
                                RowsKt.GroupLabel(UiTextKt.tr(R.string.dev_experiments, new Object[0]), null, composer2, 0, 2);
                                DeveloperOptionsScreenKt.SwitchGroup(DeveloperSwitches.INSTANCE.experimental(speed), onSpeed, ComposableLambdaKt.rememberComposableLambda(-493809662, true, new AnonymousClass1(function12, z4, function13), composer2, 54), composer2, 384, 0);
                                composer2.startReplaceGroup(1459993989);
                                if (groundingSetting4 != null) {
                                    RowsKt.GroupLabel(GroundingCopy.INSTANCE.getGROUP(), null, composer2, 0, 2);
                                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-721570775, true, new AnonymousClass2(groundingSetting4, function14), composer2, 54), composer2, 48, 1);
                                }
                                composer2.endReplaceGroup();
                                RowsKt.GroupLabel(UiTextKt.tr(R.string.dev_run_log, new Object[0]), null, composer2, 0, 2);
                                final Function0<Unit> function16 = function15;
                                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(384482596, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt.DeveloperOptionsScreen.3.3
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                                        invoke(columnScope, composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(ColumnScope GroupCard, Composer composer3, int i16) {
                                        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                                        if ((i16 & 17) == 16 && composer3.getSkipping()) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(384482596, i16, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:98)");
                                        }
                                        RunTraceSectionKt.TraceSettingsRows(composer3, 0);
                                        if (function16 != null) {
                                            RowsKt.m9161ListRowkE2Emc(null, RunMetricsCopy.INSTANCE.getSTATS_TITLE(), null, false, 0L, null, null, null, 0L, function16, null, 0, null, ComposableSingletons$DeveloperOptionsScreenKt.INSTANCE.getLambda$1506202814$app_release(), composer3, 6, 3072, 7676);
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer2, 54), composer2, 48, 1);
                                RowsKt.m9157FooterNoteFNF3uiM(DeveloperOptionsScreenKt.getDEVELOPER_NOTE(), null, 0L, composer2, 0, 6);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i3 >> 3) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        z3 = z2;
                        groundingSetting3 = groundingSetting2;
                        function8 = function4;
                        function9 = function5;
                        function10 = function6;
                        function11 = function7;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        groundingSetting3 = groundingSetting;
                        function8 = function1;
                        function9 = function0;
                        function10 = function2;
                        function11 = function3;
                        z3 = z2;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return DeveloperOptionsScreenKt.DeveloperOptionsScreen$lambda$4(speed, onSpeed, onBack, groundingSetting3, function8, function9, z3, function10, function11, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                i8 = i2 & 64;
                if (i8 != 0) {
                    i3 |= 1572864;
                    z2 = z;
                } else {
                    z2 = z;
                    if ((i & 1572864) == 0) {
                        if (composerStartRestartGroup.changed(z2)) {
                            i9 = 1048576;
                        } else {
                            i9 = 524288;
                        }
                        i3 |= i9;
                    }
                }
                i10 = i2 & 128;
                if (i10 != 0) {
                    i3 |= 12582912;
                } else if ((i & 12582912) == 0) {
                    if (composerStartRestartGroup.changedInstance(function2)) {
                        i11 = 8388608;
                    } else {
                        i11 = 4194304;
                    }
                    i3 |= i11;
                }
                i12 = i2 & 256;
                if (i12 != 0) {
                    i3 |= 100663296;
                } else if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changedInstance(function3)) {
                        i13 = 67108864;
                    } else {
                        i13 = 33554432;
                    }
                    i3 |= i13;
                }
                if ((i3 & 38347923) == 38347922) {
                    if (i14 != 0) {
                        groundingSetting2 = null;
                    } else {
                        groundingSetting2 = groundingSetting;
                    }
                    if (i4 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return DeveloperOptionsScreenKt.DeveloperOptionsScreen$lambda$1$lambda$0(((Boolean) obj).booleanValue());
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function4 = (Function1) objRememberedValue2;
                    } else {
                        function4 = function1;
                    }
                    if (i6 != 0) {
                        function5 = null;
                    } else {
                        function5 = function0;
                    }
                    if (i8 != 0) {
                        z2 = false;
                    }
                    if (i10 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return DeveloperOptionsScreenKt.DeveloperOptionsScreen$lambda$3$lambda$2(((Boolean) obj).booleanValue());
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function6 = (Function1) objRememberedValue;
                    } else {
                        function6 = function2;
                    }
                    if (i12 != 0) {
                        function7 = null;
                    } else {
                        function7 = function3;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1754761858, i3, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen (DeveloperOptionsScreen.kt:75)");
                    }
                    final GroundingSetting groundingSetting5 = groundingSetting2;
                    final Function1<? super Boolean, Unit> function16 = function6;
                    final boolean z5 = z2;
                    final Function0<Unit> function17 = function7;
                    final Function1<? super Boolean, Unit> function18 = function4;
                    final Function0<Unit> function19 = function5;
                    PageKt.PageScaffold(UiTextKt.tr(R.string.settings_developer, new Object[0]), onBack, null, null, null, ComposableLambdaKt.rememberComposableLambda(1109897879, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt.DeveloperOptionsScreen.3
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                            invoke(columnScope, composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$DeveloperOptionsScreen$3$1, reason: invalid class name */
                        /* JADX INFO: compiled from: DeveloperOptionsScreen.kt */
                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                        static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
                            final /* synthetic */ boolean $deviceFiles;
                            final /* synthetic */ Function0<Unit> $onDeviceDirectories;
                            final /* synthetic */ Function1<Boolean, Unit> $onDeviceFiles;

                            /* JADX WARN: Multi-variable type inference failed */
                            AnonymousClass1(Function1<? super Boolean, Unit> function1, boolean z, Function0<Unit> function0) {
                                this.$onDeviceFiles = function1;
                                this.$deviceFiles = z;
                                this.$onDeviceDirectories = function0;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$1$lambda$0(Function1 function1, boolean z) {
                                function1.invoke(Boolean.valueOf(!z));
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer, int i) {
                                if ((i & 3) == 2 && composer.getSkipping()) {
                                    composer.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-493809662, i, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:81)");
                                }
                                String strTr = UiTextKt.tr(R.string.dev_device_files, new Object[0]);
                                String strTr2 = UiTextKt.tr(R.string.dev_device_files_sub, new Object[0]);
                                composer.startReplaceGroup(-1633490746);
                                boolean zChanged = composer.changed(this.$onDeviceFiles) | composer.changed(this.$deviceFiles);
                                final Function1 function1 = this.$onDeviceFiles;
                                final boolean z = this.$deviceFiles;
                                Object objRememberedValue = composer.rememberedValue();
                                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$DeveloperOptionsScreen$3$1$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return DeveloperOptionsScreenKt.AnonymousClass3.AnonymousClass1.invoke$lambda$1$lambda$0(function1, z);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue);
                                }
                                composer.endReplaceGroup();
                                final boolean z2 = this.$deviceFiles;
                                final Function1<? super Boolean, Unit> function2 = this.$onDeviceFiles;
                                RowsKt.m9161ListRowkE2Emc(null, strTr, null, false, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, strTr2, ComposableLambdaKt.rememberComposableLambda(-2023971263, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt.DeveloperOptionsScreen.3.1.2
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                        invoke(rowScope, composer2, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                        if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                            composer2.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-2023971263, i2, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:82)");
                                        }
                                        ControlsKt.MikaSwitch(z2, function2, TestTagKt.testTag(Modifier.INSTANCE, "dev-device-files"), false, composer2, 384, 8);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer, 54), composer, 6, 3072, 3580);
                                if (this.$onDeviceDirectories != null) {
                                    RowsKt.m9161ListRowkE2Emc(null, UiTextKt.tr(R.string.device_dirs_entry, new Object[0]), null, false, 0L, null, null, null, 0L, this.$onDeviceDirectories, null, 0, null, ComposableSingletons$DeveloperOptionsScreenKt.INSTANCE.m8458getLambda$14458468$app_release(), composer, 6, 3072, 7676);
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }

                        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$DeveloperOptionsScreen$3$2, reason: invalid class name */
                        /* JADX INFO: compiled from: DeveloperOptionsScreen.kt */
                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                        static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
                            final /* synthetic */ GroundingSetting $grounding;
                            final /* synthetic */ Function1<Boolean, Unit> $onGrounding;

                            /* JADX WARN: Multi-variable type inference failed */
                            AnonymousClass2(GroundingSetting groundingSetting, Function1<? super Boolean, Unit> function1) {
                                this.$grounding = groundingSetting;
                                this.$onGrounding = function1;
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                                invoke(columnScope, composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$1$lambda$0(Function1 function1, GroundingSetting groundingSetting) {
                                function1.invoke(Boolean.valueOf(!groundingSetting.getVerified()));
                                return Unit.INSTANCE;
                            }

                            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                                if ((i & 17) == 16 && composer.getSkipping()) {
                                    composer.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-721570775, i, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:91)");
                                }
                                String title = GroundingCopy.INSTANCE.getTITLE();
                                String strSubtitle = GroundingCopy.INSTANCE.subtitle(this.$grounding.getModel());
                                composer.startReplaceGroup(-1633490746);
                                boolean zChanged = composer.changed(this.$onGrounding) | composer.changed(this.$grounding);
                                final Function1 function1 = this.$onGrounding;
                                final GroundingSetting groundingSetting = this.$grounding;
                                Object objRememberedValue = composer.rememberedValue();
                                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$DeveloperOptionsScreen$3$2$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return DeveloperOptionsScreenKt.AnonymousClass3.AnonymousClass2.invoke$lambda$1$lambda$0(function1, groundingSetting);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue);
                                }
                                composer.endReplaceGroup();
                                final GroundingSetting groundingSetting2 = this.$grounding;
                                final Function1<? super Boolean, Unit> function2 = this.$onGrounding;
                                RowsKt.m9161ListRowkE2Emc(null, title, strSubtitle, true, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, ComposableLambdaKt.rememberComposableLambda(1866324136, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt.DeveloperOptionsScreen.3.2.2
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                        invoke(rowScope, composer2, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                        if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                            composer2.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1866324136, i2, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:92)");
                                        }
                                        ControlsKt.MikaSwitch(groundingSetting2.getVerified(), function2, TestTagKt.testTag(Modifier.INSTANCE, "dev-grounding-verified"), false, composer2, 384, 8);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer, 54), composer, 3078, 3072, 7664);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }

                        public final void invoke(ColumnScope PageScaffold, Composer composer2, int i15) {
                            Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
                            if ((i15 & 17) == 16 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1109897879, i15, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous> (DeveloperOptionsScreen.kt:77)");
                            }
                            RowsKt.GroupLabel(UiTextKt.tr(R.string.dev_speed, new Object[0]), null, composer2, 0, 2);
                            DeveloperOptionsScreenKt.SwitchGroup(DeveloperSwitches.INSTANCE.speed(speed), onSpeed, null, composer2, 0, 4);
                            RowsKt.GroupLabel(UiTextKt.tr(R.string.dev_experiments, new Object[0]), null, composer2, 0, 2);
                            DeveloperOptionsScreenKt.SwitchGroup(DeveloperSwitches.INSTANCE.experimental(speed), onSpeed, ComposableLambdaKt.rememberComposableLambda(-493809662, true, new AnonymousClass1(function16, z5, function17), composer2, 54), composer2, 384, 0);
                            composer2.startReplaceGroup(1459993989);
                            if (groundingSetting5 != null) {
                                RowsKt.GroupLabel(GroundingCopy.INSTANCE.getGROUP(), null, composer2, 0, 2);
                                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-721570775, true, new AnonymousClass2(groundingSetting5, function18), composer2, 54), composer2, 48, 1);
                            }
                            composer2.endReplaceGroup();
                            RowsKt.GroupLabel(UiTextKt.tr(R.string.dev_run_log, new Object[0]), null, composer2, 0, 2);
                            final Function0<Unit> function110 = function19;
                            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(384482596, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt.DeveloperOptionsScreen.3.3
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                                    invoke(columnScope, composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(ColumnScope GroupCard, Composer composer3, int i16) {
                                    Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                                    if ((i16 & 17) == 16 && composer3.getSkipping()) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(384482596, i16, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:98)");
                                    }
                                    RunTraceSectionKt.TraceSettingsRows(composer3, 0);
                                    if (function110 != null) {
                                        RowsKt.m9161ListRowkE2Emc(null, RunMetricsCopy.INSTANCE.getSTATS_TITLE(), null, false, 0L, null, null, null, 0L, function110, null, 0, null, ComposableSingletons$DeveloperOptionsScreenKt.INSTANCE.getLambda$1506202814$app_release(), composer3, 6, 3072, 7676);
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer2, 54), composer2, 48, 1);
                            RowsKt.m9157FooterNoteFNF3uiM(DeveloperOptionsScreenKt.getDEVELOPER_NOTE(), null, 0L, composer2, 0, 6);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i3 >> 3) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z3 = z2;
                    groundingSetting3 = groundingSetting2;
                    function8 = function4;
                    function9 = function5;
                    function10 = function6;
                    function11 = function7;
                } else {
                    if (i14 != 0) {
                        groundingSetting2 = null;
                    } else {
                        groundingSetting2 = groundingSetting;
                    }
                    if (i4 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return DeveloperOptionsScreenKt.DeveloperOptionsScreen$lambda$1$lambda$0(((Boolean) obj).booleanValue());
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function4 = (Function1) objRememberedValue2;
                    } else {
                        function4 = function1;
                    }
                    if (i6 != 0) {
                        function5 = null;
                    } else {
                        function5 = function0;
                    }
                    if (i8 != 0) {
                        z2 = false;
                    }
                    if (i10 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return DeveloperOptionsScreenKt.DeveloperOptionsScreen$lambda$3$lambda$2(((Boolean) obj).booleanValue());
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function6 = (Function1) objRememberedValue;
                    } else {
                        function6 = function2;
                    }
                    if (i12 != 0) {
                        function7 = null;
                    } else {
                        function7 = function3;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1754761858, i3, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen (DeveloperOptionsScreen.kt:75)");
                    }
                    final GroundingSetting groundingSetting6 = groundingSetting2;
                    final Function1<? super Boolean, Unit> function110 = function6;
                    final boolean z6 = z2;
                    final Function0<Unit> function111 = function7;
                    final Function1<? super Boolean, Unit> function112 = function4;
                    final Function0<Unit> function113 = function5;
                    PageKt.PageScaffold(UiTextKt.tr(R.string.settings_developer, new Object[0]), onBack, null, null, null, ComposableLambdaKt.rememberComposableLambda(1109897879, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt.DeveloperOptionsScreen.3
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                            invoke(columnScope, composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$DeveloperOptionsScreen$3$1, reason: invalid class name */
                        /* JADX INFO: compiled from: DeveloperOptionsScreen.kt */
                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                        static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
                            final /* synthetic */ boolean $deviceFiles;
                            final /* synthetic */ Function0<Unit> $onDeviceDirectories;
                            final /* synthetic */ Function1<Boolean, Unit> $onDeviceFiles;

                            /* JADX WARN: Multi-variable type inference failed */
                            AnonymousClass1(Function1<? super Boolean, Unit> function1, boolean z, Function0<Unit> function0) {
                                this.$onDeviceFiles = function1;
                                this.$deviceFiles = z;
                                this.$onDeviceDirectories = function0;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$1$lambda$0(Function1 function1, boolean z) {
                                function1.invoke(Boolean.valueOf(!z));
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer, int i) {
                                if ((i & 3) == 2 && composer.getSkipping()) {
                                    composer.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-493809662, i, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:81)");
                                }
                                String strTr = UiTextKt.tr(R.string.dev_device_files, new Object[0]);
                                String strTr2 = UiTextKt.tr(R.string.dev_device_files_sub, new Object[0]);
                                composer.startReplaceGroup(-1633490746);
                                boolean zChanged = composer.changed(this.$onDeviceFiles) | composer.changed(this.$deviceFiles);
                                final Function1 function1 = this.$onDeviceFiles;
                                final boolean z = this.$deviceFiles;
                                Object objRememberedValue = composer.rememberedValue();
                                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$DeveloperOptionsScreen$3$1$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return DeveloperOptionsScreenKt.AnonymousClass3.AnonymousClass1.invoke$lambda$1$lambda$0(function1, z);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue);
                                }
                                composer.endReplaceGroup();
                                final boolean z2 = this.$deviceFiles;
                                final Function1<? super Boolean, Unit> function2 = this.$onDeviceFiles;
                                RowsKt.m9161ListRowkE2Emc(null, strTr, null, false, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, strTr2, ComposableLambdaKt.rememberComposableLambda(-2023971263, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt.DeveloperOptionsScreen.3.1.2
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                        invoke(rowScope, composer2, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                        if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                            composer2.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-2023971263, i2, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:82)");
                                        }
                                        ControlsKt.MikaSwitch(z2, function2, TestTagKt.testTag(Modifier.INSTANCE, "dev-device-files"), false, composer2, 384, 8);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer, 54), composer, 6, 3072, 3580);
                                if (this.$onDeviceDirectories != null) {
                                    RowsKt.m9161ListRowkE2Emc(null, UiTextKt.tr(R.string.device_dirs_entry, new Object[0]), null, false, 0L, null, null, null, 0L, this.$onDeviceDirectories, null, 0, null, ComposableSingletons$DeveloperOptionsScreenKt.INSTANCE.m8458getLambda$14458468$app_release(), composer, 6, 3072, 7676);
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }

                        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$DeveloperOptionsScreen$3$2, reason: invalid class name */
                        /* JADX INFO: compiled from: DeveloperOptionsScreen.kt */
                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                        static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
                            final /* synthetic */ GroundingSetting $grounding;
                            final /* synthetic */ Function1<Boolean, Unit> $onGrounding;

                            /* JADX WARN: Multi-variable type inference failed */
                            AnonymousClass2(GroundingSetting groundingSetting, Function1<? super Boolean, Unit> function1) {
                                this.$grounding = groundingSetting;
                                this.$onGrounding = function1;
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                                invoke(columnScope, composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$1$lambda$0(Function1 function1, GroundingSetting groundingSetting) {
                                function1.invoke(Boolean.valueOf(!groundingSetting.getVerified()));
                                return Unit.INSTANCE;
                            }

                            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                                if ((i & 17) == 16 && composer.getSkipping()) {
                                    composer.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-721570775, i, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:91)");
                                }
                                String title = GroundingCopy.INSTANCE.getTITLE();
                                String strSubtitle = GroundingCopy.INSTANCE.subtitle(this.$grounding.getModel());
                                composer.startReplaceGroup(-1633490746);
                                boolean zChanged = composer.changed(this.$onGrounding) | composer.changed(this.$grounding);
                                final Function1 function1 = this.$onGrounding;
                                final GroundingSetting groundingSetting = this.$grounding;
                                Object objRememberedValue = composer.rememberedValue();
                                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$DeveloperOptionsScreen$3$2$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return DeveloperOptionsScreenKt.AnonymousClass3.AnonymousClass2.invoke$lambda$1$lambda$0(function1, groundingSetting);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue);
                                }
                                composer.endReplaceGroup();
                                final GroundingSetting groundingSetting2 = this.$grounding;
                                final Function1<? super Boolean, Unit> function2 = this.$onGrounding;
                                RowsKt.m9161ListRowkE2Emc(null, title, strSubtitle, true, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, ComposableLambdaKt.rememberComposableLambda(1866324136, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt.DeveloperOptionsScreen.3.2.2
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                        invoke(rowScope, composer2, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                        if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                            composer2.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1866324136, i2, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:92)");
                                        }
                                        ControlsKt.MikaSwitch(groundingSetting2.getVerified(), function2, TestTagKt.testTag(Modifier.INSTANCE, "dev-grounding-verified"), false, composer2, 384, 8);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer, 54), composer, 3078, 3072, 7664);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }

                        public final void invoke(ColumnScope PageScaffold, Composer composer2, int i15) {
                            Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
                            if ((i15 & 17) == 16 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1109897879, i15, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous> (DeveloperOptionsScreen.kt:77)");
                            }
                            RowsKt.GroupLabel(UiTextKt.tr(R.string.dev_speed, new Object[0]), null, composer2, 0, 2);
                            DeveloperOptionsScreenKt.SwitchGroup(DeveloperSwitches.INSTANCE.speed(speed), onSpeed, null, composer2, 0, 4);
                            RowsKt.GroupLabel(UiTextKt.tr(R.string.dev_experiments, new Object[0]), null, composer2, 0, 2);
                            DeveloperOptionsScreenKt.SwitchGroup(DeveloperSwitches.INSTANCE.experimental(speed), onSpeed, ComposableLambdaKt.rememberComposableLambda(-493809662, true, new AnonymousClass1(function110, z6, function111), composer2, 54), composer2, 384, 0);
                            composer2.startReplaceGroup(1459993989);
                            if (groundingSetting6 != null) {
                                RowsKt.GroupLabel(GroundingCopy.INSTANCE.getGROUP(), null, composer2, 0, 2);
                                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-721570775, true, new AnonymousClass2(groundingSetting6, function112), composer2, 54), composer2, 48, 1);
                            }
                            composer2.endReplaceGroup();
                            RowsKt.GroupLabel(UiTextKt.tr(R.string.dev_run_log, new Object[0]), null, composer2, 0, 2);
                            final Function0<Unit> function114 = function113;
                            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(384482596, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt.DeveloperOptionsScreen.3.3
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                                    invoke(columnScope, composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(ColumnScope GroupCard, Composer composer3, int i16) {
                                    Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                                    if ((i16 & 17) == 16 && composer3.getSkipping()) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(384482596, i16, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:98)");
                                    }
                                    RunTraceSectionKt.TraceSettingsRows(composer3, 0);
                                    if (function114 != null) {
                                        RowsKt.m9161ListRowkE2Emc(null, RunMetricsCopy.INSTANCE.getSTATS_TITLE(), null, false, 0L, null, null, null, 0L, function114, null, 0, null, ComposableSingletons$DeveloperOptionsScreenKt.INSTANCE.getLambda$1506202814$app_release(), composer3, 6, 3072, 7676);
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer2, 54), composer2, 48, 1);
                            RowsKt.m9157FooterNoteFNF3uiM(DeveloperOptionsScreenKt.getDEVELOPER_NOTE(), null, 0L, composer2, 0, 6);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i3 >> 3) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z3 = z2;
                    groundingSetting3 = groundingSetting2;
                    function8 = function4;
                    function9 = function5;
                    function10 = function6;
                    function11 = function7;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return DeveloperOptionsScreenKt.DeveloperOptionsScreen$lambda$4(speed, onSpeed, onBack, groundingSetting3, function8, function9, z3, function10, function11, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= CpioConstants.C_ISBLK;
            i6 = i2 & 32;
            if (i6 != 0) {
                if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    if (composerStartRestartGroup.changedInstance(function0)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 64;
                if (i8 != 0) {
                    i3 |= 1572864;
                    z2 = z;
                } else {
                    z2 = z;
                    if ((i & 1572864) == 0) {
                        if (composerStartRestartGroup.changed(z2)) {
                            i9 = 1048576;
                        } else {
                            i9 = 524288;
                        }
                        i3 |= i9;
                    }
                }
                i10 = i2 & 128;
                if (i10 != 0) {
                    i3 |= 12582912;
                } else if ((i & 12582912) == 0) {
                    if (composerStartRestartGroup.changedInstance(function2)) {
                        i11 = 8388608;
                    } else {
                        i11 = 4194304;
                    }
                    i3 |= i11;
                }
                i12 = i2 & 256;
                if (i12 != 0) {
                    i3 |= 100663296;
                } else if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changedInstance(function3)) {
                        i13 = 67108864;
                    } else {
                        i13 = 33554432;
                    }
                    i3 |= i13;
                }
                if ((i3 & 38347923) == 38347922) {
                    if (i14 != 0) {
                        groundingSetting2 = null;
                    } else {
                        groundingSetting2 = groundingSetting;
                    }
                    if (i4 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return DeveloperOptionsScreenKt.DeveloperOptionsScreen$lambda$1$lambda$0(((Boolean) obj).booleanValue());
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function4 = (Function1) objRememberedValue2;
                    } else {
                        function4 = function1;
                    }
                    if (i6 != 0) {
                        function5 = null;
                    } else {
                        function5 = function0;
                    }
                    if (i8 != 0) {
                        z2 = false;
                    }
                    if (i10 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return DeveloperOptionsScreenKt.DeveloperOptionsScreen$lambda$3$lambda$2(((Boolean) obj).booleanValue());
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function6 = (Function1) objRememberedValue;
                    } else {
                        function6 = function2;
                    }
                    if (i12 != 0) {
                        function7 = null;
                    } else {
                        function7 = function3;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1754761858, i3, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen (DeveloperOptionsScreen.kt:75)");
                    }
                    final GroundingSetting groundingSetting7 = groundingSetting2;
                    final Function1<? super Boolean, Unit> function114 = function6;
                    final boolean z7 = z2;
                    final Function0<Unit> function115 = function7;
                    final Function1<? super Boolean, Unit> function116 = function4;
                    final Function0<Unit> function117 = function5;
                    PageKt.PageScaffold(UiTextKt.tr(R.string.settings_developer, new Object[0]), onBack, null, null, null, ComposableLambdaKt.rememberComposableLambda(1109897879, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt.DeveloperOptionsScreen.3
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                            invoke(columnScope, composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$DeveloperOptionsScreen$3$1, reason: invalid class name */
                        /* JADX INFO: compiled from: DeveloperOptionsScreen.kt */
                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                        static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
                            final /* synthetic */ boolean $deviceFiles;
                            final /* synthetic */ Function0<Unit> $onDeviceDirectories;
                            final /* synthetic */ Function1<Boolean, Unit> $onDeviceFiles;

                            /* JADX WARN: Multi-variable type inference failed */
                            AnonymousClass1(Function1<? super Boolean, Unit> function1, boolean z, Function0<Unit> function0) {
                                this.$onDeviceFiles = function1;
                                this.$deviceFiles = z;
                                this.$onDeviceDirectories = function0;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$1$lambda$0(Function1 function1, boolean z) {
                                function1.invoke(Boolean.valueOf(!z));
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer, int i) {
                                if ((i & 3) == 2 && composer.getSkipping()) {
                                    composer.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-493809662, i, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:81)");
                                }
                                String strTr = UiTextKt.tr(R.string.dev_device_files, new Object[0]);
                                String strTr2 = UiTextKt.tr(R.string.dev_device_files_sub, new Object[0]);
                                composer.startReplaceGroup(-1633490746);
                                boolean zChanged = composer.changed(this.$onDeviceFiles) | composer.changed(this.$deviceFiles);
                                final Function1 function1 = this.$onDeviceFiles;
                                final boolean z = this.$deviceFiles;
                                Object objRememberedValue = composer.rememberedValue();
                                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$DeveloperOptionsScreen$3$1$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return DeveloperOptionsScreenKt.AnonymousClass3.AnonymousClass1.invoke$lambda$1$lambda$0(function1, z);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue);
                                }
                                composer.endReplaceGroup();
                                final boolean z2 = this.$deviceFiles;
                                final Function1<? super Boolean, Unit> function2 = this.$onDeviceFiles;
                                RowsKt.m9161ListRowkE2Emc(null, strTr, null, false, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, strTr2, ComposableLambdaKt.rememberComposableLambda(-2023971263, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt.DeveloperOptionsScreen.3.1.2
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                        invoke(rowScope, composer2, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                        if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                            composer2.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-2023971263, i2, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:82)");
                                        }
                                        ControlsKt.MikaSwitch(z2, function2, TestTagKt.testTag(Modifier.INSTANCE, "dev-device-files"), false, composer2, 384, 8);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer, 54), composer, 6, 3072, 3580);
                                if (this.$onDeviceDirectories != null) {
                                    RowsKt.m9161ListRowkE2Emc(null, UiTextKt.tr(R.string.device_dirs_entry, new Object[0]), null, false, 0L, null, null, null, 0L, this.$onDeviceDirectories, null, 0, null, ComposableSingletons$DeveloperOptionsScreenKt.INSTANCE.m8458getLambda$14458468$app_release(), composer, 6, 3072, 7676);
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }

                        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$DeveloperOptionsScreen$3$2, reason: invalid class name */
                        /* JADX INFO: compiled from: DeveloperOptionsScreen.kt */
                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                        static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
                            final /* synthetic */ GroundingSetting $grounding;
                            final /* synthetic */ Function1<Boolean, Unit> $onGrounding;

                            /* JADX WARN: Multi-variable type inference failed */
                            AnonymousClass2(GroundingSetting groundingSetting, Function1<? super Boolean, Unit> function1) {
                                this.$grounding = groundingSetting;
                                this.$onGrounding = function1;
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                                invoke(columnScope, composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$1$lambda$0(Function1 function1, GroundingSetting groundingSetting) {
                                function1.invoke(Boolean.valueOf(!groundingSetting.getVerified()));
                                return Unit.INSTANCE;
                            }

                            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                                if ((i & 17) == 16 && composer.getSkipping()) {
                                    composer.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-721570775, i, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:91)");
                                }
                                String title = GroundingCopy.INSTANCE.getTITLE();
                                String strSubtitle = GroundingCopy.INSTANCE.subtitle(this.$grounding.getModel());
                                composer.startReplaceGroup(-1633490746);
                                boolean zChanged = composer.changed(this.$onGrounding) | composer.changed(this.$grounding);
                                final Function1 function1 = this.$onGrounding;
                                final GroundingSetting groundingSetting = this.$grounding;
                                Object objRememberedValue = composer.rememberedValue();
                                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$DeveloperOptionsScreen$3$2$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return DeveloperOptionsScreenKt.AnonymousClass3.AnonymousClass2.invoke$lambda$1$lambda$0(function1, groundingSetting);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue);
                                }
                                composer.endReplaceGroup();
                                final GroundingSetting groundingSetting2 = this.$grounding;
                                final Function1<? super Boolean, Unit> function2 = this.$onGrounding;
                                RowsKt.m9161ListRowkE2Emc(null, title, strSubtitle, true, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, ComposableLambdaKt.rememberComposableLambda(1866324136, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt.DeveloperOptionsScreen.3.2.2
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                        invoke(rowScope, composer2, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                        if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                            composer2.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1866324136, i2, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:92)");
                                        }
                                        ControlsKt.MikaSwitch(groundingSetting2.getVerified(), function2, TestTagKt.testTag(Modifier.INSTANCE, "dev-grounding-verified"), false, composer2, 384, 8);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer, 54), composer, 3078, 3072, 7664);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }

                        public final void invoke(ColumnScope PageScaffold, Composer composer2, int i15) {
                            Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
                            if ((i15 & 17) == 16 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1109897879, i15, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous> (DeveloperOptionsScreen.kt:77)");
                            }
                            RowsKt.GroupLabel(UiTextKt.tr(R.string.dev_speed, new Object[0]), null, composer2, 0, 2);
                            DeveloperOptionsScreenKt.SwitchGroup(DeveloperSwitches.INSTANCE.speed(speed), onSpeed, null, composer2, 0, 4);
                            RowsKt.GroupLabel(UiTextKt.tr(R.string.dev_experiments, new Object[0]), null, composer2, 0, 2);
                            DeveloperOptionsScreenKt.SwitchGroup(DeveloperSwitches.INSTANCE.experimental(speed), onSpeed, ComposableLambdaKt.rememberComposableLambda(-493809662, true, new AnonymousClass1(function114, z7, function115), composer2, 54), composer2, 384, 0);
                            composer2.startReplaceGroup(1459993989);
                            if (groundingSetting7 != null) {
                                RowsKt.GroupLabel(GroundingCopy.INSTANCE.getGROUP(), null, composer2, 0, 2);
                                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-721570775, true, new AnonymousClass2(groundingSetting7, function116), composer2, 54), composer2, 48, 1);
                            }
                            composer2.endReplaceGroup();
                            RowsKt.GroupLabel(UiTextKt.tr(R.string.dev_run_log, new Object[0]), null, composer2, 0, 2);
                            final Function0<Unit> function118 = function117;
                            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(384482596, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt.DeveloperOptionsScreen.3.3
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                                    invoke(columnScope, composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(ColumnScope GroupCard, Composer composer3, int i16) {
                                    Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                                    if ((i16 & 17) == 16 && composer3.getSkipping()) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(384482596, i16, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:98)");
                                    }
                                    RunTraceSectionKt.TraceSettingsRows(composer3, 0);
                                    if (function118 != null) {
                                        RowsKt.m9161ListRowkE2Emc(null, RunMetricsCopy.INSTANCE.getSTATS_TITLE(), null, false, 0L, null, null, null, 0L, function118, null, 0, null, ComposableSingletons$DeveloperOptionsScreenKt.INSTANCE.getLambda$1506202814$app_release(), composer3, 6, 3072, 7676);
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer2, 54), composer2, 48, 1);
                            RowsKt.m9157FooterNoteFNF3uiM(DeveloperOptionsScreenKt.getDEVELOPER_NOTE(), null, 0L, composer2, 0, 6);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i3 >> 3) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z3 = z2;
                    groundingSetting3 = groundingSetting2;
                    function8 = function4;
                    function9 = function5;
                    function10 = function6;
                    function11 = function7;
                } else {
                    if (i14 != 0) {
                        groundingSetting2 = null;
                    } else {
                        groundingSetting2 = groundingSetting;
                    }
                    if (i4 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return DeveloperOptionsScreenKt.DeveloperOptionsScreen$lambda$1$lambda$0(((Boolean) obj).booleanValue());
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function4 = (Function1) objRememberedValue2;
                    } else {
                        function4 = function1;
                    }
                    if (i6 != 0) {
                        function5 = null;
                    } else {
                        function5 = function0;
                    }
                    if (i8 != 0) {
                        z2 = false;
                    }
                    if (i10 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return DeveloperOptionsScreenKt.DeveloperOptionsScreen$lambda$3$lambda$2(((Boolean) obj).booleanValue());
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function6 = (Function1) objRememberedValue;
                    } else {
                        function6 = function2;
                    }
                    if (i12 != 0) {
                        function7 = null;
                    } else {
                        function7 = function3;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1754761858, i3, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen (DeveloperOptionsScreen.kt:75)");
                    }
                    final GroundingSetting groundingSetting8 = groundingSetting2;
                    final Function1<? super Boolean, Unit> function118 = function6;
                    final boolean z8 = z2;
                    final Function0<Unit> function119 = function7;
                    final Function1<? super Boolean, Unit> function1110 = function4;
                    final Function0<Unit> function1111 = function5;
                    PageKt.PageScaffold(UiTextKt.tr(R.string.settings_developer, new Object[0]), onBack, null, null, null, ComposableLambdaKt.rememberComposableLambda(1109897879, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt.DeveloperOptionsScreen.3
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                            invoke(columnScope, composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$DeveloperOptionsScreen$3$1, reason: invalid class name */
                        /* JADX INFO: compiled from: DeveloperOptionsScreen.kt */
                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                        static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
                            final /* synthetic */ boolean $deviceFiles;
                            final /* synthetic */ Function0<Unit> $onDeviceDirectories;
                            final /* synthetic */ Function1<Boolean, Unit> $onDeviceFiles;

                            /* JADX WARN: Multi-variable type inference failed */
                            AnonymousClass1(Function1<? super Boolean, Unit> function1, boolean z, Function0<Unit> function0) {
                                this.$onDeviceFiles = function1;
                                this.$deviceFiles = z;
                                this.$onDeviceDirectories = function0;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$1$lambda$0(Function1 function1, boolean z) {
                                function1.invoke(Boolean.valueOf(!z));
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer, int i) {
                                if ((i & 3) == 2 && composer.getSkipping()) {
                                    composer.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-493809662, i, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:81)");
                                }
                                String strTr = UiTextKt.tr(R.string.dev_device_files, new Object[0]);
                                String strTr2 = UiTextKt.tr(R.string.dev_device_files_sub, new Object[0]);
                                composer.startReplaceGroup(-1633490746);
                                boolean zChanged = composer.changed(this.$onDeviceFiles) | composer.changed(this.$deviceFiles);
                                final Function1 function1 = this.$onDeviceFiles;
                                final boolean z = this.$deviceFiles;
                                Object objRememberedValue = composer.rememberedValue();
                                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$DeveloperOptionsScreen$3$1$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return DeveloperOptionsScreenKt.AnonymousClass3.AnonymousClass1.invoke$lambda$1$lambda$0(function1, z);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue);
                                }
                                composer.endReplaceGroup();
                                final boolean z2 = this.$deviceFiles;
                                final Function1<? super Boolean, Unit> function2 = this.$onDeviceFiles;
                                RowsKt.m9161ListRowkE2Emc(null, strTr, null, false, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, strTr2, ComposableLambdaKt.rememberComposableLambda(-2023971263, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt.DeveloperOptionsScreen.3.1.2
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                        invoke(rowScope, composer2, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                        if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                            composer2.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-2023971263, i2, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:82)");
                                        }
                                        ControlsKt.MikaSwitch(z2, function2, TestTagKt.testTag(Modifier.INSTANCE, "dev-device-files"), false, composer2, 384, 8);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer, 54), composer, 6, 3072, 3580);
                                if (this.$onDeviceDirectories != null) {
                                    RowsKt.m9161ListRowkE2Emc(null, UiTextKt.tr(R.string.device_dirs_entry, new Object[0]), null, false, 0L, null, null, null, 0L, this.$onDeviceDirectories, null, 0, null, ComposableSingletons$DeveloperOptionsScreenKt.INSTANCE.m8458getLambda$14458468$app_release(), composer, 6, 3072, 7676);
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }

                        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$DeveloperOptionsScreen$3$2, reason: invalid class name */
                        /* JADX INFO: compiled from: DeveloperOptionsScreen.kt */
                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                        static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
                            final /* synthetic */ GroundingSetting $grounding;
                            final /* synthetic */ Function1<Boolean, Unit> $onGrounding;

                            /* JADX WARN: Multi-variable type inference failed */
                            AnonymousClass2(GroundingSetting groundingSetting, Function1<? super Boolean, Unit> function1) {
                                this.$grounding = groundingSetting;
                                this.$onGrounding = function1;
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                                invoke(columnScope, composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$1$lambda$0(Function1 function1, GroundingSetting groundingSetting) {
                                function1.invoke(Boolean.valueOf(!groundingSetting.getVerified()));
                                return Unit.INSTANCE;
                            }

                            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                                if ((i & 17) == 16 && composer.getSkipping()) {
                                    composer.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-721570775, i, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:91)");
                                }
                                String title = GroundingCopy.INSTANCE.getTITLE();
                                String strSubtitle = GroundingCopy.INSTANCE.subtitle(this.$grounding.getModel());
                                composer.startReplaceGroup(-1633490746);
                                boolean zChanged = composer.changed(this.$onGrounding) | composer.changed(this.$grounding);
                                final Function1 function1 = this.$onGrounding;
                                final GroundingSetting groundingSetting = this.$grounding;
                                Object objRememberedValue = composer.rememberedValue();
                                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$DeveloperOptionsScreen$3$2$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return DeveloperOptionsScreenKt.AnonymousClass3.AnonymousClass2.invoke$lambda$1$lambda$0(function1, groundingSetting);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue);
                                }
                                composer.endReplaceGroup();
                                final GroundingSetting groundingSetting2 = this.$grounding;
                                final Function1<? super Boolean, Unit> function2 = this.$onGrounding;
                                RowsKt.m9161ListRowkE2Emc(null, title, strSubtitle, true, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, ComposableLambdaKt.rememberComposableLambda(1866324136, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt.DeveloperOptionsScreen.3.2.2
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                        invoke(rowScope, composer2, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                        if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                            composer2.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1866324136, i2, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:92)");
                                        }
                                        ControlsKt.MikaSwitch(groundingSetting2.getVerified(), function2, TestTagKt.testTag(Modifier.INSTANCE, "dev-grounding-verified"), false, composer2, 384, 8);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer, 54), composer, 3078, 3072, 7664);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }

                        public final void invoke(ColumnScope PageScaffold, Composer composer2, int i15) {
                            Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
                            if ((i15 & 17) == 16 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1109897879, i15, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous> (DeveloperOptionsScreen.kt:77)");
                            }
                            RowsKt.GroupLabel(UiTextKt.tr(R.string.dev_speed, new Object[0]), null, composer2, 0, 2);
                            DeveloperOptionsScreenKt.SwitchGroup(DeveloperSwitches.INSTANCE.speed(speed), onSpeed, null, composer2, 0, 4);
                            RowsKt.GroupLabel(UiTextKt.tr(R.string.dev_experiments, new Object[0]), null, composer2, 0, 2);
                            DeveloperOptionsScreenKt.SwitchGroup(DeveloperSwitches.INSTANCE.experimental(speed), onSpeed, ComposableLambdaKt.rememberComposableLambda(-493809662, true, new AnonymousClass1(function118, z8, function119), composer2, 54), composer2, 384, 0);
                            composer2.startReplaceGroup(1459993989);
                            if (groundingSetting8 != null) {
                                RowsKt.GroupLabel(GroundingCopy.INSTANCE.getGROUP(), null, composer2, 0, 2);
                                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-721570775, true, new AnonymousClass2(groundingSetting8, function1110), composer2, 54), composer2, 48, 1);
                            }
                            composer2.endReplaceGroup();
                            RowsKt.GroupLabel(UiTextKt.tr(R.string.dev_run_log, new Object[0]), null, composer2, 0, 2);
                            final Function0<Unit> function1112 = function1111;
                            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(384482596, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt.DeveloperOptionsScreen.3.3
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                                    invoke(columnScope, composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(ColumnScope GroupCard, Composer composer3, int i16) {
                                    Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                                    if ((i16 & 17) == 16 && composer3.getSkipping()) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(384482596, i16, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:98)");
                                    }
                                    RunTraceSectionKt.TraceSettingsRows(composer3, 0);
                                    if (function1112 != null) {
                                        RowsKt.m9161ListRowkE2Emc(null, RunMetricsCopy.INSTANCE.getSTATS_TITLE(), null, false, 0L, null, null, null, 0L, function1112, null, 0, null, ComposableSingletons$DeveloperOptionsScreenKt.INSTANCE.getLambda$1506202814$app_release(), composer3, 6, 3072, 7676);
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer2, 54), composer2, 48, 1);
                            RowsKt.m9157FooterNoteFNF3uiM(DeveloperOptionsScreenKt.getDEVELOPER_NOTE(), null, 0L, composer2, 0, 6);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i3 >> 3) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z3 = z2;
                    groundingSetting3 = groundingSetting2;
                    function8 = function4;
                    function9 = function5;
                    function10 = function6;
                    function11 = function7;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return DeveloperOptionsScreenKt.DeveloperOptionsScreen$lambda$4(speed, onSpeed, onBack, groundingSetting3, function8, function9, z3, function10, function11, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            i8 = i2 & 64;
            if (i8 != 0) {
                i3 |= 1572864;
                z2 = z;
            } else {
                z2 = z;
                if ((i & 1572864) == 0) {
                    if (composerStartRestartGroup.changed(z2)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                    i3 |= i9;
                }
            }
            i10 = i2 & 128;
            if (i10 != 0) {
                i3 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (composerStartRestartGroup.changedInstance(function2)) {
                    i11 = 8388608;
                } else {
                    i11 = 4194304;
                }
                i3 |= i11;
            }
            i12 = i2 & 256;
            if (i12 != 0) {
                i3 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (composerStartRestartGroup.changedInstance(function3)) {
                    i13 = 67108864;
                } else {
                    i13 = 33554432;
                }
                i3 |= i13;
            }
            if ((i3 & 38347923) == 38347922) {
                if (i14 != 0) {
                    groundingSetting2 = null;
                } else {
                    groundingSetting2 = groundingSetting;
                }
                if (i4 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return DeveloperOptionsScreenKt.DeveloperOptionsScreen$lambda$1$lambda$0(((Boolean) obj).booleanValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function4 = (Function1) objRememberedValue2;
                } else {
                    function4 = function1;
                }
                if (i6 != 0) {
                    function5 = null;
                } else {
                    function5 = function0;
                }
                if (i8 != 0) {
                    z2 = false;
                }
                if (i10 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return DeveloperOptionsScreenKt.DeveloperOptionsScreen$lambda$3$lambda$2(((Boolean) obj).booleanValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function6 = (Function1) objRememberedValue;
                } else {
                    function6 = function2;
                }
                if (i12 != 0) {
                    function7 = null;
                } else {
                    function7 = function3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1754761858, i3, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen (DeveloperOptionsScreen.kt:75)");
                }
                final GroundingSetting groundingSetting9 = groundingSetting2;
                final Function1<? super Boolean, Unit> function1112 = function6;
                final boolean z9 = z2;
                final Function0<Unit> function1113 = function7;
                final Function1<? super Boolean, Unit> function1114 = function4;
                final Function0<Unit> function1115 = function5;
                PageKt.PageScaffold(UiTextKt.tr(R.string.settings_developer, new Object[0]), onBack, null, null, null, ComposableLambdaKt.rememberComposableLambda(1109897879, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt.DeveloperOptionsScreen.3
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                        invoke(columnScope, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$DeveloperOptionsScreen$3$1, reason: invalid class name */
                    /* JADX INFO: compiled from: DeveloperOptionsScreen.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
                        final /* synthetic */ boolean $deviceFiles;
                        final /* synthetic */ Function0<Unit> $onDeviceDirectories;
                        final /* synthetic */ Function1<Boolean, Unit> $onDeviceFiles;

                        /* JADX WARN: Multi-variable type inference failed */
                        AnonymousClass1(Function1<? super Boolean, Unit> function1, boolean z, Function0<Unit> function0) {
                            this.$onDeviceFiles = function1;
                            this.$deviceFiles = z;
                            this.$onDeviceDirectories = function0;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$1$lambda$0(Function1 function1, boolean z) {
                            function1.invoke(Boolean.valueOf(!z));
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer, int i) {
                            if ((i & 3) == 2 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-493809662, i, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:81)");
                            }
                            String strTr = UiTextKt.tr(R.string.dev_device_files, new Object[0]);
                            String strTr2 = UiTextKt.tr(R.string.dev_device_files_sub, new Object[0]);
                            composer.startReplaceGroup(-1633490746);
                            boolean zChanged = composer.changed(this.$onDeviceFiles) | composer.changed(this.$deviceFiles);
                            final Function1 function1 = this.$onDeviceFiles;
                            final boolean z = this.$deviceFiles;
                            Object objRememberedValue = composer.rememberedValue();
                            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$DeveloperOptionsScreen$3$1$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return DeveloperOptionsScreenKt.AnonymousClass3.AnonymousClass1.invoke$lambda$1$lambda$0(function1, z);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue);
                            }
                            composer.endReplaceGroup();
                            final boolean z2 = this.$deviceFiles;
                            final Function1<? super Boolean, Unit> function2 = this.$onDeviceFiles;
                            RowsKt.m9161ListRowkE2Emc(null, strTr, null, false, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, strTr2, ComposableLambdaKt.rememberComposableLambda(-2023971263, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt.DeveloperOptionsScreen.3.1.2
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                    invoke(rowScope, composer2, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                    if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                        composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-2023971263, i2, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:82)");
                                    }
                                    ControlsKt.MikaSwitch(z2, function2, TestTagKt.testTag(Modifier.INSTANCE, "dev-device-files"), false, composer2, 384, 8);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer, 54), composer, 6, 3072, 3580);
                            if (this.$onDeviceDirectories != null) {
                                RowsKt.m9161ListRowkE2Emc(null, UiTextKt.tr(R.string.device_dirs_entry, new Object[0]), null, false, 0L, null, null, null, 0L, this.$onDeviceDirectories, null, 0, null, ComposableSingletons$DeveloperOptionsScreenKt.INSTANCE.m8458getLambda$14458468$app_release(), composer, 6, 3072, 7676);
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }

                    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$DeveloperOptionsScreen$3$2, reason: invalid class name */
                    /* JADX INFO: compiled from: DeveloperOptionsScreen.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
                        final /* synthetic */ GroundingSetting $grounding;
                        final /* synthetic */ Function1<Boolean, Unit> $onGrounding;

                        /* JADX WARN: Multi-variable type inference failed */
                        AnonymousClass2(GroundingSetting groundingSetting, Function1<? super Boolean, Unit> function1) {
                            this.$grounding = groundingSetting;
                            this.$onGrounding = function1;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                            invoke(columnScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$1$lambda$0(Function1 function1, GroundingSetting groundingSetting) {
                            function1.invoke(Boolean.valueOf(!groundingSetting.getVerified()));
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i & 17) == 16 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-721570775, i, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:91)");
                            }
                            String title = GroundingCopy.INSTANCE.getTITLE();
                            String strSubtitle = GroundingCopy.INSTANCE.subtitle(this.$grounding.getModel());
                            composer.startReplaceGroup(-1633490746);
                            boolean zChanged = composer.changed(this.$onGrounding) | composer.changed(this.$grounding);
                            final Function1 function1 = this.$onGrounding;
                            final GroundingSetting groundingSetting = this.$grounding;
                            Object objRememberedValue = composer.rememberedValue();
                            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$DeveloperOptionsScreen$3$2$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return DeveloperOptionsScreenKt.AnonymousClass3.AnonymousClass2.invoke$lambda$1$lambda$0(function1, groundingSetting);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue);
                            }
                            composer.endReplaceGroup();
                            final GroundingSetting groundingSetting2 = this.$grounding;
                            final Function1<? super Boolean, Unit> function2 = this.$onGrounding;
                            RowsKt.m9161ListRowkE2Emc(null, title, strSubtitle, true, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, ComposableLambdaKt.rememberComposableLambda(1866324136, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt.DeveloperOptionsScreen.3.2.2
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                    invoke(rowScope, composer2, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                    if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                        composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1866324136, i2, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:92)");
                                    }
                                    ControlsKt.MikaSwitch(groundingSetting2.getVerified(), function2, TestTagKt.testTag(Modifier.INSTANCE, "dev-grounding-verified"), false, composer2, 384, 8);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer, 54), composer, 3078, 3072, 7664);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }

                    public final void invoke(ColumnScope PageScaffold, Composer composer2, int i15) {
                        Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
                        if ((i15 & 17) == 16 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1109897879, i15, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous> (DeveloperOptionsScreen.kt:77)");
                        }
                        RowsKt.GroupLabel(UiTextKt.tr(R.string.dev_speed, new Object[0]), null, composer2, 0, 2);
                        DeveloperOptionsScreenKt.SwitchGroup(DeveloperSwitches.INSTANCE.speed(speed), onSpeed, null, composer2, 0, 4);
                        RowsKt.GroupLabel(UiTextKt.tr(R.string.dev_experiments, new Object[0]), null, composer2, 0, 2);
                        DeveloperOptionsScreenKt.SwitchGroup(DeveloperSwitches.INSTANCE.experimental(speed), onSpeed, ComposableLambdaKt.rememberComposableLambda(-493809662, true, new AnonymousClass1(function1112, z9, function1113), composer2, 54), composer2, 384, 0);
                        composer2.startReplaceGroup(1459993989);
                        if (groundingSetting9 != null) {
                            RowsKt.GroupLabel(GroundingCopy.INSTANCE.getGROUP(), null, composer2, 0, 2);
                            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-721570775, true, new AnonymousClass2(groundingSetting9, function1114), composer2, 54), composer2, 48, 1);
                        }
                        composer2.endReplaceGroup();
                        RowsKt.GroupLabel(UiTextKt.tr(R.string.dev_run_log, new Object[0]), null, composer2, 0, 2);
                        final Function0<Unit> function1116 = function1115;
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(384482596, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt.DeveloperOptionsScreen.3.3
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                                invoke(columnScope, composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(ColumnScope GroupCard, Composer composer3, int i16) {
                                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                                if ((i16 & 17) == 16 && composer3.getSkipping()) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(384482596, i16, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:98)");
                                }
                                RunTraceSectionKt.TraceSettingsRows(composer3, 0);
                                if (function1116 != null) {
                                    RowsKt.m9161ListRowkE2Emc(null, RunMetricsCopy.INSTANCE.getSTATS_TITLE(), null, false, 0L, null, null, null, 0L, function1116, null, 0, null, ComposableSingletons$DeveloperOptionsScreenKt.INSTANCE.getLambda$1506202814$app_release(), composer3, 6, 3072, 7676);
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer2, 54), composer2, 48, 1);
                        RowsKt.m9157FooterNoteFNF3uiM(DeveloperOptionsScreenKt.getDEVELOPER_NOTE(), null, 0L, composer2, 0, 6);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i3 >> 3) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z3 = z2;
                groundingSetting3 = groundingSetting2;
                function8 = function4;
                function9 = function5;
                function10 = function6;
                function11 = function7;
            } else {
                if (i14 != 0) {
                    groundingSetting2 = null;
                } else {
                    groundingSetting2 = groundingSetting;
                }
                if (i4 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return DeveloperOptionsScreenKt.DeveloperOptionsScreen$lambda$1$lambda$0(((Boolean) obj).booleanValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function4 = (Function1) objRememberedValue2;
                } else {
                    function4 = function1;
                }
                if (i6 != 0) {
                    function5 = null;
                } else {
                    function5 = function0;
                }
                if (i8 != 0) {
                    z2 = false;
                }
                if (i10 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return DeveloperOptionsScreenKt.DeveloperOptionsScreen$lambda$3$lambda$2(((Boolean) obj).booleanValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function6 = (Function1) objRememberedValue;
                } else {
                    function6 = function2;
                }
                if (i12 != 0) {
                    function7 = null;
                } else {
                    function7 = function3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1754761858, i3, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen (DeveloperOptionsScreen.kt:75)");
                }
                final GroundingSetting groundingSetting10 = groundingSetting2;
                final Function1<? super Boolean, Unit> function1116 = function6;
                final boolean z10 = z2;
                final Function0<Unit> function1117 = function7;
                final Function1<? super Boolean, Unit> function1118 = function4;
                final Function0<Unit> function1119 = function5;
                PageKt.PageScaffold(UiTextKt.tr(R.string.settings_developer, new Object[0]), onBack, null, null, null, ComposableLambdaKt.rememberComposableLambda(1109897879, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt.DeveloperOptionsScreen.3
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                        invoke(columnScope, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$DeveloperOptionsScreen$3$1, reason: invalid class name */
                    /* JADX INFO: compiled from: DeveloperOptionsScreen.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
                        final /* synthetic */ boolean $deviceFiles;
                        final /* synthetic */ Function0<Unit> $onDeviceDirectories;
                        final /* synthetic */ Function1<Boolean, Unit> $onDeviceFiles;

                        /* JADX WARN: Multi-variable type inference failed */
                        AnonymousClass1(Function1<? super Boolean, Unit> function1, boolean z, Function0<Unit> function0) {
                            this.$onDeviceFiles = function1;
                            this.$deviceFiles = z;
                            this.$onDeviceDirectories = function0;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$1$lambda$0(Function1 function1, boolean z) {
                            function1.invoke(Boolean.valueOf(!z));
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer, int i) {
                            if ((i & 3) == 2 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-493809662, i, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:81)");
                            }
                            String strTr = UiTextKt.tr(R.string.dev_device_files, new Object[0]);
                            String strTr2 = UiTextKt.tr(R.string.dev_device_files_sub, new Object[0]);
                            composer.startReplaceGroup(-1633490746);
                            boolean zChanged = composer.changed(this.$onDeviceFiles) | composer.changed(this.$deviceFiles);
                            final Function1 function1 = this.$onDeviceFiles;
                            final boolean z = this.$deviceFiles;
                            Object objRememberedValue = composer.rememberedValue();
                            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$DeveloperOptionsScreen$3$1$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return DeveloperOptionsScreenKt.AnonymousClass3.AnonymousClass1.invoke$lambda$1$lambda$0(function1, z);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue);
                            }
                            composer.endReplaceGroup();
                            final boolean z2 = this.$deviceFiles;
                            final Function1<? super Boolean, Unit> function2 = this.$onDeviceFiles;
                            RowsKt.m9161ListRowkE2Emc(null, strTr, null, false, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, strTr2, ComposableLambdaKt.rememberComposableLambda(-2023971263, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt.DeveloperOptionsScreen.3.1.2
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                    invoke(rowScope, composer2, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                    if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                        composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-2023971263, i2, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:82)");
                                    }
                                    ControlsKt.MikaSwitch(z2, function2, TestTagKt.testTag(Modifier.INSTANCE, "dev-device-files"), false, composer2, 384, 8);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer, 54), composer, 6, 3072, 3580);
                            if (this.$onDeviceDirectories != null) {
                                RowsKt.m9161ListRowkE2Emc(null, UiTextKt.tr(R.string.device_dirs_entry, new Object[0]), null, false, 0L, null, null, null, 0L, this.$onDeviceDirectories, null, 0, null, ComposableSingletons$DeveloperOptionsScreenKt.INSTANCE.m8458getLambda$14458468$app_release(), composer, 6, 3072, 7676);
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }

                    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$DeveloperOptionsScreen$3$2, reason: invalid class name */
                    /* JADX INFO: compiled from: DeveloperOptionsScreen.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
                        final /* synthetic */ GroundingSetting $grounding;
                        final /* synthetic */ Function1<Boolean, Unit> $onGrounding;

                        /* JADX WARN: Multi-variable type inference failed */
                        AnonymousClass2(GroundingSetting groundingSetting, Function1<? super Boolean, Unit> function1) {
                            this.$grounding = groundingSetting;
                            this.$onGrounding = function1;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                            invoke(columnScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$1$lambda$0(Function1 function1, GroundingSetting groundingSetting) {
                            function1.invoke(Boolean.valueOf(!groundingSetting.getVerified()));
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i & 17) == 16 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-721570775, i, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:91)");
                            }
                            String title = GroundingCopy.INSTANCE.getTITLE();
                            String strSubtitle = GroundingCopy.INSTANCE.subtitle(this.$grounding.getModel());
                            composer.startReplaceGroup(-1633490746);
                            boolean zChanged = composer.changed(this.$onGrounding) | composer.changed(this.$grounding);
                            final Function1 function1 = this.$onGrounding;
                            final GroundingSetting groundingSetting = this.$grounding;
                            Object objRememberedValue = composer.rememberedValue();
                            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$DeveloperOptionsScreen$3$2$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return DeveloperOptionsScreenKt.AnonymousClass3.AnonymousClass2.invoke$lambda$1$lambda$0(function1, groundingSetting);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue);
                            }
                            composer.endReplaceGroup();
                            final GroundingSetting groundingSetting2 = this.$grounding;
                            final Function1<? super Boolean, Unit> function2 = this.$onGrounding;
                            RowsKt.m9161ListRowkE2Emc(null, title, strSubtitle, true, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, ComposableLambdaKt.rememberComposableLambda(1866324136, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt.DeveloperOptionsScreen.3.2.2
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                    invoke(rowScope, composer2, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                    if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                        composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1866324136, i2, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:92)");
                                    }
                                    ControlsKt.MikaSwitch(groundingSetting2.getVerified(), function2, TestTagKt.testTag(Modifier.INSTANCE, "dev-grounding-verified"), false, composer2, 384, 8);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer, 54), composer, 3078, 3072, 7664);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }

                    public final void invoke(ColumnScope PageScaffold, Composer composer2, int i15) {
                        Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
                        if ((i15 & 17) == 16 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1109897879, i15, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous> (DeveloperOptionsScreen.kt:77)");
                        }
                        RowsKt.GroupLabel(UiTextKt.tr(R.string.dev_speed, new Object[0]), null, composer2, 0, 2);
                        DeveloperOptionsScreenKt.SwitchGroup(DeveloperSwitches.INSTANCE.speed(speed), onSpeed, null, composer2, 0, 4);
                        RowsKt.GroupLabel(UiTextKt.tr(R.string.dev_experiments, new Object[0]), null, composer2, 0, 2);
                        DeveloperOptionsScreenKt.SwitchGroup(DeveloperSwitches.INSTANCE.experimental(speed), onSpeed, ComposableLambdaKt.rememberComposableLambda(-493809662, true, new AnonymousClass1(function1116, z10, function1117), composer2, 54), composer2, 384, 0);
                        composer2.startReplaceGroup(1459993989);
                        if (groundingSetting10 != null) {
                            RowsKt.GroupLabel(GroundingCopy.INSTANCE.getGROUP(), null, composer2, 0, 2);
                            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-721570775, true, new AnonymousClass2(groundingSetting10, function1118), composer2, 54), composer2, 48, 1);
                        }
                        composer2.endReplaceGroup();
                        RowsKt.GroupLabel(UiTextKt.tr(R.string.dev_run_log, new Object[0]), null, composer2, 0, 2);
                        final Function0<Unit> function11110 = function1119;
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(384482596, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt.DeveloperOptionsScreen.3.3
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                                invoke(columnScope, composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(ColumnScope GroupCard, Composer composer3, int i16) {
                                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                                if ((i16 & 17) == 16 && composer3.getSkipping()) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(384482596, i16, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:98)");
                                }
                                RunTraceSectionKt.TraceSettingsRows(composer3, 0);
                                if (function11110 != null) {
                                    RowsKt.m9161ListRowkE2Emc(null, RunMetricsCopy.INSTANCE.getSTATS_TITLE(), null, false, 0L, null, null, null, 0L, function11110, null, 0, null, ComposableSingletons$DeveloperOptionsScreenKt.INSTANCE.getLambda$1506202814$app_release(), composer3, 6, 3072, 7676);
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer2, 54), composer2, 48, 1);
                        RowsKt.m9157FooterNoteFNF3uiM(DeveloperOptionsScreenKt.getDEVELOPER_NOTE(), null, 0L, composer2, 0, 6);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i3 >> 3) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z3 = z2;
                groundingSetting3 = groundingSetting2;
                function8 = function4;
                function9 = function5;
                function10 = function6;
                function11 = function7;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return DeveloperOptionsScreenKt.DeveloperOptionsScreen$lambda$4(speed, onSpeed, onBack, groundingSetting3, function8, function9, z3, function10, function11, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        i4 = i2 & 16;
        if (i4 != 0) {
            if ((i & CpioConstants.C_ISBLK) == 0) {
                if (composerStartRestartGroup.changedInstance(function1)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i3 |= i5;
            }
            i6 = i2 & 32;
            if (i6 != 0) {
                if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    if (composerStartRestartGroup.changedInstance(function0)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 64;
                if (i8 != 0) {
                    i3 |= 1572864;
                    z2 = z;
                } else {
                    z2 = z;
                    if ((i & 1572864) == 0) {
                        if (composerStartRestartGroup.changed(z2)) {
                            i9 = 1048576;
                        } else {
                            i9 = 524288;
                        }
                        i3 |= i9;
                    }
                }
                i10 = i2 & 128;
                if (i10 != 0) {
                    i3 |= 12582912;
                } else if ((i & 12582912) == 0) {
                    if (composerStartRestartGroup.changedInstance(function2)) {
                        i11 = 8388608;
                    } else {
                        i11 = 4194304;
                    }
                    i3 |= i11;
                }
                i12 = i2 & 256;
                if (i12 != 0) {
                    i3 |= 100663296;
                } else if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changedInstance(function3)) {
                        i13 = 67108864;
                    } else {
                        i13 = 33554432;
                    }
                    i3 |= i13;
                }
                if ((i3 & 38347923) == 38347922) {
                    if (i14 != 0) {
                        groundingSetting2 = null;
                    } else {
                        groundingSetting2 = groundingSetting;
                    }
                    if (i4 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return DeveloperOptionsScreenKt.DeveloperOptionsScreen$lambda$1$lambda$0(((Boolean) obj).booleanValue());
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function4 = (Function1) objRememberedValue2;
                    } else {
                        function4 = function1;
                    }
                    if (i6 != 0) {
                        function5 = null;
                    } else {
                        function5 = function0;
                    }
                    if (i8 != 0) {
                        z2 = false;
                    }
                    if (i10 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return DeveloperOptionsScreenKt.DeveloperOptionsScreen$lambda$3$lambda$2(((Boolean) obj).booleanValue());
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function6 = (Function1) objRememberedValue;
                    } else {
                        function6 = function2;
                    }
                    if (i12 != 0) {
                        function7 = null;
                    } else {
                        function7 = function3;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1754761858, i3, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen (DeveloperOptionsScreen.kt:75)");
                    }
                    final GroundingSetting groundingSetting11 = groundingSetting2;
                    final Function1<? super Boolean, Unit> function11110 = function6;
                    final boolean z11 = z2;
                    final Function0<Unit> function11111 = function7;
                    final Function1<? super Boolean, Unit> function11112 = function4;
                    final Function0<Unit> function11113 = function5;
                    PageKt.PageScaffold(UiTextKt.tr(R.string.settings_developer, new Object[0]), onBack, null, null, null, ComposableLambdaKt.rememberComposableLambda(1109897879, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt.DeveloperOptionsScreen.3
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                            invoke(columnScope, composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$DeveloperOptionsScreen$3$1, reason: invalid class name */
                        /* JADX INFO: compiled from: DeveloperOptionsScreen.kt */
                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                        static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
                            final /* synthetic */ boolean $deviceFiles;
                            final /* synthetic */ Function0<Unit> $onDeviceDirectories;
                            final /* synthetic */ Function1<Boolean, Unit> $onDeviceFiles;

                            /* JADX WARN: Multi-variable type inference failed */
                            AnonymousClass1(Function1<? super Boolean, Unit> function1, boolean z, Function0<Unit> function0) {
                                this.$onDeviceFiles = function1;
                                this.$deviceFiles = z;
                                this.$onDeviceDirectories = function0;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$1$lambda$0(Function1 function1, boolean z) {
                                function1.invoke(Boolean.valueOf(!z));
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer, int i) {
                                if ((i & 3) == 2 && composer.getSkipping()) {
                                    composer.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-493809662, i, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:81)");
                                }
                                String strTr = UiTextKt.tr(R.string.dev_device_files, new Object[0]);
                                String strTr2 = UiTextKt.tr(R.string.dev_device_files_sub, new Object[0]);
                                composer.startReplaceGroup(-1633490746);
                                boolean zChanged = composer.changed(this.$onDeviceFiles) | composer.changed(this.$deviceFiles);
                                final Function1 function1 = this.$onDeviceFiles;
                                final boolean z = this.$deviceFiles;
                                Object objRememberedValue = composer.rememberedValue();
                                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$DeveloperOptionsScreen$3$1$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return DeveloperOptionsScreenKt.AnonymousClass3.AnonymousClass1.invoke$lambda$1$lambda$0(function1, z);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue);
                                }
                                composer.endReplaceGroup();
                                final boolean z2 = this.$deviceFiles;
                                final Function1<? super Boolean, Unit> function2 = this.$onDeviceFiles;
                                RowsKt.m9161ListRowkE2Emc(null, strTr, null, false, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, strTr2, ComposableLambdaKt.rememberComposableLambda(-2023971263, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt.DeveloperOptionsScreen.3.1.2
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                        invoke(rowScope, composer2, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                        if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                            composer2.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-2023971263, i2, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:82)");
                                        }
                                        ControlsKt.MikaSwitch(z2, function2, TestTagKt.testTag(Modifier.INSTANCE, "dev-device-files"), false, composer2, 384, 8);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer, 54), composer, 6, 3072, 3580);
                                if (this.$onDeviceDirectories != null) {
                                    RowsKt.m9161ListRowkE2Emc(null, UiTextKt.tr(R.string.device_dirs_entry, new Object[0]), null, false, 0L, null, null, null, 0L, this.$onDeviceDirectories, null, 0, null, ComposableSingletons$DeveloperOptionsScreenKt.INSTANCE.m8458getLambda$14458468$app_release(), composer, 6, 3072, 7676);
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }

                        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$DeveloperOptionsScreen$3$2, reason: invalid class name */
                        /* JADX INFO: compiled from: DeveloperOptionsScreen.kt */
                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                        static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
                            final /* synthetic */ GroundingSetting $grounding;
                            final /* synthetic */ Function1<Boolean, Unit> $onGrounding;

                            /* JADX WARN: Multi-variable type inference failed */
                            AnonymousClass2(GroundingSetting groundingSetting, Function1<? super Boolean, Unit> function1) {
                                this.$grounding = groundingSetting;
                                this.$onGrounding = function1;
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                                invoke(columnScope, composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$1$lambda$0(Function1 function1, GroundingSetting groundingSetting) {
                                function1.invoke(Boolean.valueOf(!groundingSetting.getVerified()));
                                return Unit.INSTANCE;
                            }

                            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                                if ((i & 17) == 16 && composer.getSkipping()) {
                                    composer.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-721570775, i, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:91)");
                                }
                                String title = GroundingCopy.INSTANCE.getTITLE();
                                String strSubtitle = GroundingCopy.INSTANCE.subtitle(this.$grounding.getModel());
                                composer.startReplaceGroup(-1633490746);
                                boolean zChanged = composer.changed(this.$onGrounding) | composer.changed(this.$grounding);
                                final Function1 function1 = this.$onGrounding;
                                final GroundingSetting groundingSetting = this.$grounding;
                                Object objRememberedValue = composer.rememberedValue();
                                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$DeveloperOptionsScreen$3$2$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return DeveloperOptionsScreenKt.AnonymousClass3.AnonymousClass2.invoke$lambda$1$lambda$0(function1, groundingSetting);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue);
                                }
                                composer.endReplaceGroup();
                                final GroundingSetting groundingSetting2 = this.$grounding;
                                final Function1<? super Boolean, Unit> function2 = this.$onGrounding;
                                RowsKt.m9161ListRowkE2Emc(null, title, strSubtitle, true, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, ComposableLambdaKt.rememberComposableLambda(1866324136, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt.DeveloperOptionsScreen.3.2.2
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                        invoke(rowScope, composer2, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                        if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                            composer2.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1866324136, i2, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:92)");
                                        }
                                        ControlsKt.MikaSwitch(groundingSetting2.getVerified(), function2, TestTagKt.testTag(Modifier.INSTANCE, "dev-grounding-verified"), false, composer2, 384, 8);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer, 54), composer, 3078, 3072, 7664);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }

                        public final void invoke(ColumnScope PageScaffold, Composer composer2, int i15) {
                            Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
                            if ((i15 & 17) == 16 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1109897879, i15, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous> (DeveloperOptionsScreen.kt:77)");
                            }
                            RowsKt.GroupLabel(UiTextKt.tr(R.string.dev_speed, new Object[0]), null, composer2, 0, 2);
                            DeveloperOptionsScreenKt.SwitchGroup(DeveloperSwitches.INSTANCE.speed(speed), onSpeed, null, composer2, 0, 4);
                            RowsKt.GroupLabel(UiTextKt.tr(R.string.dev_experiments, new Object[0]), null, composer2, 0, 2);
                            DeveloperOptionsScreenKt.SwitchGroup(DeveloperSwitches.INSTANCE.experimental(speed), onSpeed, ComposableLambdaKt.rememberComposableLambda(-493809662, true, new AnonymousClass1(function11110, z11, function11111), composer2, 54), composer2, 384, 0);
                            composer2.startReplaceGroup(1459993989);
                            if (groundingSetting11 != null) {
                                RowsKt.GroupLabel(GroundingCopy.INSTANCE.getGROUP(), null, composer2, 0, 2);
                                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-721570775, true, new AnonymousClass2(groundingSetting11, function11112), composer2, 54), composer2, 48, 1);
                            }
                            composer2.endReplaceGroup();
                            RowsKt.GroupLabel(UiTextKt.tr(R.string.dev_run_log, new Object[0]), null, composer2, 0, 2);
                            final Function0<Unit> function11114 = function11113;
                            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(384482596, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt.DeveloperOptionsScreen.3.3
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                                    invoke(columnScope, composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(ColumnScope GroupCard, Composer composer3, int i16) {
                                    Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                                    if ((i16 & 17) == 16 && composer3.getSkipping()) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(384482596, i16, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:98)");
                                    }
                                    RunTraceSectionKt.TraceSettingsRows(composer3, 0);
                                    if (function11114 != null) {
                                        RowsKt.m9161ListRowkE2Emc(null, RunMetricsCopy.INSTANCE.getSTATS_TITLE(), null, false, 0L, null, null, null, 0L, function11114, null, 0, null, ComposableSingletons$DeveloperOptionsScreenKt.INSTANCE.getLambda$1506202814$app_release(), composer3, 6, 3072, 7676);
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer2, 54), composer2, 48, 1);
                            RowsKt.m9157FooterNoteFNF3uiM(DeveloperOptionsScreenKt.getDEVELOPER_NOTE(), null, 0L, composer2, 0, 6);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i3 >> 3) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z3 = z2;
                    groundingSetting3 = groundingSetting2;
                    function8 = function4;
                    function9 = function5;
                    function10 = function6;
                    function11 = function7;
                } else {
                    if (i14 != 0) {
                        groundingSetting2 = null;
                    } else {
                        groundingSetting2 = groundingSetting;
                    }
                    if (i4 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return DeveloperOptionsScreenKt.DeveloperOptionsScreen$lambda$1$lambda$0(((Boolean) obj).booleanValue());
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function4 = (Function1) objRememberedValue2;
                    } else {
                        function4 = function1;
                    }
                    if (i6 != 0) {
                        function5 = null;
                    } else {
                        function5 = function0;
                    }
                    if (i8 != 0) {
                        z2 = false;
                    }
                    if (i10 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return DeveloperOptionsScreenKt.DeveloperOptionsScreen$lambda$3$lambda$2(((Boolean) obj).booleanValue());
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function6 = (Function1) objRememberedValue;
                    } else {
                        function6 = function2;
                    }
                    if (i12 != 0) {
                        function7 = null;
                    } else {
                        function7 = function3;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1754761858, i3, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen (DeveloperOptionsScreen.kt:75)");
                    }
                    final GroundingSetting groundingSetting12 = groundingSetting2;
                    final Function1<? super Boolean, Unit> function11114 = function6;
                    final boolean z12 = z2;
                    final Function0<Unit> function11115 = function7;
                    final Function1<? super Boolean, Unit> function11116 = function4;
                    final Function0<Unit> function11117 = function5;
                    PageKt.PageScaffold(UiTextKt.tr(R.string.settings_developer, new Object[0]), onBack, null, null, null, ComposableLambdaKt.rememberComposableLambda(1109897879, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt.DeveloperOptionsScreen.3
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                            invoke(columnScope, composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$DeveloperOptionsScreen$3$1, reason: invalid class name */
                        /* JADX INFO: compiled from: DeveloperOptionsScreen.kt */
                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                        static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
                            final /* synthetic */ boolean $deviceFiles;
                            final /* synthetic */ Function0<Unit> $onDeviceDirectories;
                            final /* synthetic */ Function1<Boolean, Unit> $onDeviceFiles;

                            /* JADX WARN: Multi-variable type inference failed */
                            AnonymousClass1(Function1<? super Boolean, Unit> function1, boolean z, Function0<Unit> function0) {
                                this.$onDeviceFiles = function1;
                                this.$deviceFiles = z;
                                this.$onDeviceDirectories = function0;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$1$lambda$0(Function1 function1, boolean z) {
                                function1.invoke(Boolean.valueOf(!z));
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer, int i) {
                                if ((i & 3) == 2 && composer.getSkipping()) {
                                    composer.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-493809662, i, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:81)");
                                }
                                String strTr = UiTextKt.tr(R.string.dev_device_files, new Object[0]);
                                String strTr2 = UiTextKt.tr(R.string.dev_device_files_sub, new Object[0]);
                                composer.startReplaceGroup(-1633490746);
                                boolean zChanged = composer.changed(this.$onDeviceFiles) | composer.changed(this.$deviceFiles);
                                final Function1 function1 = this.$onDeviceFiles;
                                final boolean z = this.$deviceFiles;
                                Object objRememberedValue = composer.rememberedValue();
                                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$DeveloperOptionsScreen$3$1$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return DeveloperOptionsScreenKt.AnonymousClass3.AnonymousClass1.invoke$lambda$1$lambda$0(function1, z);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue);
                                }
                                composer.endReplaceGroup();
                                final boolean z2 = this.$deviceFiles;
                                final Function1<? super Boolean, Unit> function2 = this.$onDeviceFiles;
                                RowsKt.m9161ListRowkE2Emc(null, strTr, null, false, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, strTr2, ComposableLambdaKt.rememberComposableLambda(-2023971263, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt.DeveloperOptionsScreen.3.1.2
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                        invoke(rowScope, composer2, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                        if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                            composer2.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-2023971263, i2, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:82)");
                                        }
                                        ControlsKt.MikaSwitch(z2, function2, TestTagKt.testTag(Modifier.INSTANCE, "dev-device-files"), false, composer2, 384, 8);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer, 54), composer, 6, 3072, 3580);
                                if (this.$onDeviceDirectories != null) {
                                    RowsKt.m9161ListRowkE2Emc(null, UiTextKt.tr(R.string.device_dirs_entry, new Object[0]), null, false, 0L, null, null, null, 0L, this.$onDeviceDirectories, null, 0, null, ComposableSingletons$DeveloperOptionsScreenKt.INSTANCE.m8458getLambda$14458468$app_release(), composer, 6, 3072, 7676);
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }

                        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$DeveloperOptionsScreen$3$2, reason: invalid class name */
                        /* JADX INFO: compiled from: DeveloperOptionsScreen.kt */
                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                        static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
                            final /* synthetic */ GroundingSetting $grounding;
                            final /* synthetic */ Function1<Boolean, Unit> $onGrounding;

                            /* JADX WARN: Multi-variable type inference failed */
                            AnonymousClass2(GroundingSetting groundingSetting, Function1<? super Boolean, Unit> function1) {
                                this.$grounding = groundingSetting;
                                this.$onGrounding = function1;
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                                invoke(columnScope, composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$1$lambda$0(Function1 function1, GroundingSetting groundingSetting) {
                                function1.invoke(Boolean.valueOf(!groundingSetting.getVerified()));
                                return Unit.INSTANCE;
                            }

                            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                                if ((i & 17) == 16 && composer.getSkipping()) {
                                    composer.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-721570775, i, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:91)");
                                }
                                String title = GroundingCopy.INSTANCE.getTITLE();
                                String strSubtitle = GroundingCopy.INSTANCE.subtitle(this.$grounding.getModel());
                                composer.startReplaceGroup(-1633490746);
                                boolean zChanged = composer.changed(this.$onGrounding) | composer.changed(this.$grounding);
                                final Function1 function1 = this.$onGrounding;
                                final GroundingSetting groundingSetting = this.$grounding;
                                Object objRememberedValue = composer.rememberedValue();
                                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$DeveloperOptionsScreen$3$2$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return DeveloperOptionsScreenKt.AnonymousClass3.AnonymousClass2.invoke$lambda$1$lambda$0(function1, groundingSetting);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue);
                                }
                                composer.endReplaceGroup();
                                final GroundingSetting groundingSetting2 = this.$grounding;
                                final Function1<? super Boolean, Unit> function2 = this.$onGrounding;
                                RowsKt.m9161ListRowkE2Emc(null, title, strSubtitle, true, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, ComposableLambdaKt.rememberComposableLambda(1866324136, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt.DeveloperOptionsScreen.3.2.2
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                        invoke(rowScope, composer2, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                        if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                            composer2.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1866324136, i2, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:92)");
                                        }
                                        ControlsKt.MikaSwitch(groundingSetting2.getVerified(), function2, TestTagKt.testTag(Modifier.INSTANCE, "dev-grounding-verified"), false, composer2, 384, 8);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer, 54), composer, 3078, 3072, 7664);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }

                        public final void invoke(ColumnScope PageScaffold, Composer composer2, int i15) {
                            Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
                            if ((i15 & 17) == 16 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1109897879, i15, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous> (DeveloperOptionsScreen.kt:77)");
                            }
                            RowsKt.GroupLabel(UiTextKt.tr(R.string.dev_speed, new Object[0]), null, composer2, 0, 2);
                            DeveloperOptionsScreenKt.SwitchGroup(DeveloperSwitches.INSTANCE.speed(speed), onSpeed, null, composer2, 0, 4);
                            RowsKt.GroupLabel(UiTextKt.tr(R.string.dev_experiments, new Object[0]), null, composer2, 0, 2);
                            DeveloperOptionsScreenKt.SwitchGroup(DeveloperSwitches.INSTANCE.experimental(speed), onSpeed, ComposableLambdaKt.rememberComposableLambda(-493809662, true, new AnonymousClass1(function11114, z12, function11115), composer2, 54), composer2, 384, 0);
                            composer2.startReplaceGroup(1459993989);
                            if (groundingSetting12 != null) {
                                RowsKt.GroupLabel(GroundingCopy.INSTANCE.getGROUP(), null, composer2, 0, 2);
                                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-721570775, true, new AnonymousClass2(groundingSetting12, function11116), composer2, 54), composer2, 48, 1);
                            }
                            composer2.endReplaceGroup();
                            RowsKt.GroupLabel(UiTextKt.tr(R.string.dev_run_log, new Object[0]), null, composer2, 0, 2);
                            final Function0<Unit> function11118 = function11117;
                            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(384482596, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt.DeveloperOptionsScreen.3.3
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                                    invoke(columnScope, composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(ColumnScope GroupCard, Composer composer3, int i16) {
                                    Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                                    if ((i16 & 17) == 16 && composer3.getSkipping()) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(384482596, i16, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:98)");
                                    }
                                    RunTraceSectionKt.TraceSettingsRows(composer3, 0);
                                    if (function11118 != null) {
                                        RowsKt.m9161ListRowkE2Emc(null, RunMetricsCopy.INSTANCE.getSTATS_TITLE(), null, false, 0L, null, null, null, 0L, function11118, null, 0, null, ComposableSingletons$DeveloperOptionsScreenKt.INSTANCE.getLambda$1506202814$app_release(), composer3, 6, 3072, 7676);
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer2, 54), composer2, 48, 1);
                            RowsKt.m9157FooterNoteFNF3uiM(DeveloperOptionsScreenKt.getDEVELOPER_NOTE(), null, 0L, composer2, 0, 6);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i3 >> 3) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z3 = z2;
                    groundingSetting3 = groundingSetting2;
                    function8 = function4;
                    function9 = function5;
                    function10 = function6;
                    function11 = function7;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return DeveloperOptionsScreenKt.DeveloperOptionsScreen$lambda$4(speed, onSpeed, onBack, groundingSetting3, function8, function9, z3, function10, function11, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            i8 = i2 & 64;
            if (i8 != 0) {
                i3 |= 1572864;
                z2 = z;
            } else {
                z2 = z;
                if ((i & 1572864) == 0) {
                    if (composerStartRestartGroup.changed(z2)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                    i3 |= i9;
                }
            }
            i10 = i2 & 128;
            if (i10 != 0) {
                i3 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (composerStartRestartGroup.changedInstance(function2)) {
                    i11 = 8388608;
                } else {
                    i11 = 4194304;
                }
                i3 |= i11;
            }
            i12 = i2 & 256;
            if (i12 != 0) {
                i3 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (composerStartRestartGroup.changedInstance(function3)) {
                    i13 = 67108864;
                } else {
                    i13 = 33554432;
                }
                i3 |= i13;
            }
            if ((i3 & 38347923) == 38347922) {
                if (i14 != 0) {
                    groundingSetting2 = null;
                } else {
                    groundingSetting2 = groundingSetting;
                }
                if (i4 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return DeveloperOptionsScreenKt.DeveloperOptionsScreen$lambda$1$lambda$0(((Boolean) obj).booleanValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function4 = (Function1) objRememberedValue2;
                } else {
                    function4 = function1;
                }
                if (i6 != 0) {
                    function5 = null;
                } else {
                    function5 = function0;
                }
                if (i8 != 0) {
                    z2 = false;
                }
                if (i10 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return DeveloperOptionsScreenKt.DeveloperOptionsScreen$lambda$3$lambda$2(((Boolean) obj).booleanValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function6 = (Function1) objRememberedValue;
                } else {
                    function6 = function2;
                }
                if (i12 != 0) {
                    function7 = null;
                } else {
                    function7 = function3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1754761858, i3, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen (DeveloperOptionsScreen.kt:75)");
                }
                final GroundingSetting groundingSetting13 = groundingSetting2;
                final Function1<? super Boolean, Unit> function11118 = function6;
                final boolean z13 = z2;
                final Function0<Unit> function11119 = function7;
                final Function1<? super Boolean, Unit> function111110 = function4;
                final Function0<Unit> function111111 = function5;
                PageKt.PageScaffold(UiTextKt.tr(R.string.settings_developer, new Object[0]), onBack, null, null, null, ComposableLambdaKt.rememberComposableLambda(1109897879, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt.DeveloperOptionsScreen.3
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                        invoke(columnScope, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$DeveloperOptionsScreen$3$1, reason: invalid class name */
                    /* JADX INFO: compiled from: DeveloperOptionsScreen.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
                        final /* synthetic */ boolean $deviceFiles;
                        final /* synthetic */ Function0<Unit> $onDeviceDirectories;
                        final /* synthetic */ Function1<Boolean, Unit> $onDeviceFiles;

                        /* JADX WARN: Multi-variable type inference failed */
                        AnonymousClass1(Function1<? super Boolean, Unit> function1, boolean z, Function0<Unit> function0) {
                            this.$onDeviceFiles = function1;
                            this.$deviceFiles = z;
                            this.$onDeviceDirectories = function0;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$1$lambda$0(Function1 function1, boolean z) {
                            function1.invoke(Boolean.valueOf(!z));
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer, int i) {
                            if ((i & 3) == 2 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-493809662, i, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:81)");
                            }
                            String strTr = UiTextKt.tr(R.string.dev_device_files, new Object[0]);
                            String strTr2 = UiTextKt.tr(R.string.dev_device_files_sub, new Object[0]);
                            composer.startReplaceGroup(-1633490746);
                            boolean zChanged = composer.changed(this.$onDeviceFiles) | composer.changed(this.$deviceFiles);
                            final Function1 function1 = this.$onDeviceFiles;
                            final boolean z = this.$deviceFiles;
                            Object objRememberedValue = composer.rememberedValue();
                            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$DeveloperOptionsScreen$3$1$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return DeveloperOptionsScreenKt.AnonymousClass3.AnonymousClass1.invoke$lambda$1$lambda$0(function1, z);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue);
                            }
                            composer.endReplaceGroup();
                            final boolean z2 = this.$deviceFiles;
                            final Function1<? super Boolean, Unit> function2 = this.$onDeviceFiles;
                            RowsKt.m9161ListRowkE2Emc(null, strTr, null, false, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, strTr2, ComposableLambdaKt.rememberComposableLambda(-2023971263, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt.DeveloperOptionsScreen.3.1.2
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                    invoke(rowScope, composer2, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                    if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                        composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-2023971263, i2, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:82)");
                                    }
                                    ControlsKt.MikaSwitch(z2, function2, TestTagKt.testTag(Modifier.INSTANCE, "dev-device-files"), false, composer2, 384, 8);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer, 54), composer, 6, 3072, 3580);
                            if (this.$onDeviceDirectories != null) {
                                RowsKt.m9161ListRowkE2Emc(null, UiTextKt.tr(R.string.device_dirs_entry, new Object[0]), null, false, 0L, null, null, null, 0L, this.$onDeviceDirectories, null, 0, null, ComposableSingletons$DeveloperOptionsScreenKt.INSTANCE.m8458getLambda$14458468$app_release(), composer, 6, 3072, 7676);
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }

                    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$DeveloperOptionsScreen$3$2, reason: invalid class name */
                    /* JADX INFO: compiled from: DeveloperOptionsScreen.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
                        final /* synthetic */ GroundingSetting $grounding;
                        final /* synthetic */ Function1<Boolean, Unit> $onGrounding;

                        /* JADX WARN: Multi-variable type inference failed */
                        AnonymousClass2(GroundingSetting groundingSetting, Function1<? super Boolean, Unit> function1) {
                            this.$grounding = groundingSetting;
                            this.$onGrounding = function1;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                            invoke(columnScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$1$lambda$0(Function1 function1, GroundingSetting groundingSetting) {
                            function1.invoke(Boolean.valueOf(!groundingSetting.getVerified()));
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i & 17) == 16 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-721570775, i, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:91)");
                            }
                            String title = GroundingCopy.INSTANCE.getTITLE();
                            String strSubtitle = GroundingCopy.INSTANCE.subtitle(this.$grounding.getModel());
                            composer.startReplaceGroup(-1633490746);
                            boolean zChanged = composer.changed(this.$onGrounding) | composer.changed(this.$grounding);
                            final Function1 function1 = this.$onGrounding;
                            final GroundingSetting groundingSetting = this.$grounding;
                            Object objRememberedValue = composer.rememberedValue();
                            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$DeveloperOptionsScreen$3$2$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return DeveloperOptionsScreenKt.AnonymousClass3.AnonymousClass2.invoke$lambda$1$lambda$0(function1, groundingSetting);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue);
                            }
                            composer.endReplaceGroup();
                            final GroundingSetting groundingSetting2 = this.$grounding;
                            final Function1<? super Boolean, Unit> function2 = this.$onGrounding;
                            RowsKt.m9161ListRowkE2Emc(null, title, strSubtitle, true, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, ComposableLambdaKt.rememberComposableLambda(1866324136, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt.DeveloperOptionsScreen.3.2.2
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                    invoke(rowScope, composer2, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                    if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                        composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1866324136, i2, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:92)");
                                    }
                                    ControlsKt.MikaSwitch(groundingSetting2.getVerified(), function2, TestTagKt.testTag(Modifier.INSTANCE, "dev-grounding-verified"), false, composer2, 384, 8);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer, 54), composer, 3078, 3072, 7664);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }

                    public final void invoke(ColumnScope PageScaffold, Composer composer2, int i15) {
                        Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
                        if ((i15 & 17) == 16 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1109897879, i15, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous> (DeveloperOptionsScreen.kt:77)");
                        }
                        RowsKt.GroupLabel(UiTextKt.tr(R.string.dev_speed, new Object[0]), null, composer2, 0, 2);
                        DeveloperOptionsScreenKt.SwitchGroup(DeveloperSwitches.INSTANCE.speed(speed), onSpeed, null, composer2, 0, 4);
                        RowsKt.GroupLabel(UiTextKt.tr(R.string.dev_experiments, new Object[0]), null, composer2, 0, 2);
                        DeveloperOptionsScreenKt.SwitchGroup(DeveloperSwitches.INSTANCE.experimental(speed), onSpeed, ComposableLambdaKt.rememberComposableLambda(-493809662, true, new AnonymousClass1(function11118, z13, function11119), composer2, 54), composer2, 384, 0);
                        composer2.startReplaceGroup(1459993989);
                        if (groundingSetting13 != null) {
                            RowsKt.GroupLabel(GroundingCopy.INSTANCE.getGROUP(), null, composer2, 0, 2);
                            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-721570775, true, new AnonymousClass2(groundingSetting13, function111110), composer2, 54), composer2, 48, 1);
                        }
                        composer2.endReplaceGroup();
                        RowsKt.GroupLabel(UiTextKt.tr(R.string.dev_run_log, new Object[0]), null, composer2, 0, 2);
                        final Function0<Unit> function111112 = function111111;
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(384482596, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt.DeveloperOptionsScreen.3.3
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                                invoke(columnScope, composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(ColumnScope GroupCard, Composer composer3, int i16) {
                                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                                if ((i16 & 17) == 16 && composer3.getSkipping()) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(384482596, i16, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:98)");
                                }
                                RunTraceSectionKt.TraceSettingsRows(composer3, 0);
                                if (function111112 != null) {
                                    RowsKt.m9161ListRowkE2Emc(null, RunMetricsCopy.INSTANCE.getSTATS_TITLE(), null, false, 0L, null, null, null, 0L, function111112, null, 0, null, ComposableSingletons$DeveloperOptionsScreenKt.INSTANCE.getLambda$1506202814$app_release(), composer3, 6, 3072, 7676);
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer2, 54), composer2, 48, 1);
                        RowsKt.m9157FooterNoteFNF3uiM(DeveloperOptionsScreenKt.getDEVELOPER_NOTE(), null, 0L, composer2, 0, 6);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i3 >> 3) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z3 = z2;
                groundingSetting3 = groundingSetting2;
                function8 = function4;
                function9 = function5;
                function10 = function6;
                function11 = function7;
            } else {
                if (i14 != 0) {
                    groundingSetting2 = null;
                } else {
                    groundingSetting2 = groundingSetting;
                }
                if (i4 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return DeveloperOptionsScreenKt.DeveloperOptionsScreen$lambda$1$lambda$0(((Boolean) obj).booleanValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function4 = (Function1) objRememberedValue2;
                } else {
                    function4 = function1;
                }
                if (i6 != 0) {
                    function5 = null;
                } else {
                    function5 = function0;
                }
                if (i8 != 0) {
                    z2 = false;
                }
                if (i10 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return DeveloperOptionsScreenKt.DeveloperOptionsScreen$lambda$3$lambda$2(((Boolean) obj).booleanValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function6 = (Function1) objRememberedValue;
                } else {
                    function6 = function2;
                }
                if (i12 != 0) {
                    function7 = null;
                } else {
                    function7 = function3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1754761858, i3, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen (DeveloperOptionsScreen.kt:75)");
                }
                final GroundingSetting groundingSetting14 = groundingSetting2;
                final Function1<? super Boolean, Unit> function111112 = function6;
                final boolean z14 = z2;
                final Function0<Unit> function111113 = function7;
                final Function1<? super Boolean, Unit> function111114 = function4;
                final Function0<Unit> function111115 = function5;
                PageKt.PageScaffold(UiTextKt.tr(R.string.settings_developer, new Object[0]), onBack, null, null, null, ComposableLambdaKt.rememberComposableLambda(1109897879, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt.DeveloperOptionsScreen.3
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                        invoke(columnScope, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$DeveloperOptionsScreen$3$1, reason: invalid class name */
                    /* JADX INFO: compiled from: DeveloperOptionsScreen.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
                        final /* synthetic */ boolean $deviceFiles;
                        final /* synthetic */ Function0<Unit> $onDeviceDirectories;
                        final /* synthetic */ Function1<Boolean, Unit> $onDeviceFiles;

                        /* JADX WARN: Multi-variable type inference failed */
                        AnonymousClass1(Function1<? super Boolean, Unit> function1, boolean z, Function0<Unit> function0) {
                            this.$onDeviceFiles = function1;
                            this.$deviceFiles = z;
                            this.$onDeviceDirectories = function0;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$1$lambda$0(Function1 function1, boolean z) {
                            function1.invoke(Boolean.valueOf(!z));
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer, int i) {
                            if ((i & 3) == 2 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-493809662, i, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:81)");
                            }
                            String strTr = UiTextKt.tr(R.string.dev_device_files, new Object[0]);
                            String strTr2 = UiTextKt.tr(R.string.dev_device_files_sub, new Object[0]);
                            composer.startReplaceGroup(-1633490746);
                            boolean zChanged = composer.changed(this.$onDeviceFiles) | composer.changed(this.$deviceFiles);
                            final Function1 function1 = this.$onDeviceFiles;
                            final boolean z = this.$deviceFiles;
                            Object objRememberedValue = composer.rememberedValue();
                            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$DeveloperOptionsScreen$3$1$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return DeveloperOptionsScreenKt.AnonymousClass3.AnonymousClass1.invoke$lambda$1$lambda$0(function1, z);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue);
                            }
                            composer.endReplaceGroup();
                            final boolean z2 = this.$deviceFiles;
                            final Function1<? super Boolean, Unit> function2 = this.$onDeviceFiles;
                            RowsKt.m9161ListRowkE2Emc(null, strTr, null, false, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, strTr2, ComposableLambdaKt.rememberComposableLambda(-2023971263, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt.DeveloperOptionsScreen.3.1.2
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                    invoke(rowScope, composer2, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                    if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                        composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-2023971263, i2, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:82)");
                                    }
                                    ControlsKt.MikaSwitch(z2, function2, TestTagKt.testTag(Modifier.INSTANCE, "dev-device-files"), false, composer2, 384, 8);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer, 54), composer, 6, 3072, 3580);
                            if (this.$onDeviceDirectories != null) {
                                RowsKt.m9161ListRowkE2Emc(null, UiTextKt.tr(R.string.device_dirs_entry, new Object[0]), null, false, 0L, null, null, null, 0L, this.$onDeviceDirectories, null, 0, null, ComposableSingletons$DeveloperOptionsScreenKt.INSTANCE.m8458getLambda$14458468$app_release(), composer, 6, 3072, 7676);
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }

                    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$DeveloperOptionsScreen$3$2, reason: invalid class name */
                    /* JADX INFO: compiled from: DeveloperOptionsScreen.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
                        final /* synthetic */ GroundingSetting $grounding;
                        final /* synthetic */ Function1<Boolean, Unit> $onGrounding;

                        /* JADX WARN: Multi-variable type inference failed */
                        AnonymousClass2(GroundingSetting groundingSetting, Function1<? super Boolean, Unit> function1) {
                            this.$grounding = groundingSetting;
                            this.$onGrounding = function1;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                            invoke(columnScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$1$lambda$0(Function1 function1, GroundingSetting groundingSetting) {
                            function1.invoke(Boolean.valueOf(!groundingSetting.getVerified()));
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i & 17) == 16 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-721570775, i, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:91)");
                            }
                            String title = GroundingCopy.INSTANCE.getTITLE();
                            String strSubtitle = GroundingCopy.INSTANCE.subtitle(this.$grounding.getModel());
                            composer.startReplaceGroup(-1633490746);
                            boolean zChanged = composer.changed(this.$onGrounding) | composer.changed(this.$grounding);
                            final Function1 function1 = this.$onGrounding;
                            final GroundingSetting groundingSetting = this.$grounding;
                            Object objRememberedValue = composer.rememberedValue();
                            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$DeveloperOptionsScreen$3$2$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return DeveloperOptionsScreenKt.AnonymousClass3.AnonymousClass2.invoke$lambda$1$lambda$0(function1, groundingSetting);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue);
                            }
                            composer.endReplaceGroup();
                            final GroundingSetting groundingSetting2 = this.$grounding;
                            final Function1<? super Boolean, Unit> function2 = this.$onGrounding;
                            RowsKt.m9161ListRowkE2Emc(null, title, strSubtitle, true, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, ComposableLambdaKt.rememberComposableLambda(1866324136, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt.DeveloperOptionsScreen.3.2.2
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                    invoke(rowScope, composer2, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                    if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                        composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1866324136, i2, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:92)");
                                    }
                                    ControlsKt.MikaSwitch(groundingSetting2.getVerified(), function2, TestTagKt.testTag(Modifier.INSTANCE, "dev-grounding-verified"), false, composer2, 384, 8);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer, 54), composer, 3078, 3072, 7664);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }

                    public final void invoke(ColumnScope PageScaffold, Composer composer2, int i15) {
                        Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
                        if ((i15 & 17) == 16 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1109897879, i15, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous> (DeveloperOptionsScreen.kt:77)");
                        }
                        RowsKt.GroupLabel(UiTextKt.tr(R.string.dev_speed, new Object[0]), null, composer2, 0, 2);
                        DeveloperOptionsScreenKt.SwitchGroup(DeveloperSwitches.INSTANCE.speed(speed), onSpeed, null, composer2, 0, 4);
                        RowsKt.GroupLabel(UiTextKt.tr(R.string.dev_experiments, new Object[0]), null, composer2, 0, 2);
                        DeveloperOptionsScreenKt.SwitchGroup(DeveloperSwitches.INSTANCE.experimental(speed), onSpeed, ComposableLambdaKt.rememberComposableLambda(-493809662, true, new AnonymousClass1(function111112, z14, function111113), composer2, 54), composer2, 384, 0);
                        composer2.startReplaceGroup(1459993989);
                        if (groundingSetting14 != null) {
                            RowsKt.GroupLabel(GroundingCopy.INSTANCE.getGROUP(), null, composer2, 0, 2);
                            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-721570775, true, new AnonymousClass2(groundingSetting14, function111114), composer2, 54), composer2, 48, 1);
                        }
                        composer2.endReplaceGroup();
                        RowsKt.GroupLabel(UiTextKt.tr(R.string.dev_run_log, new Object[0]), null, composer2, 0, 2);
                        final Function0<Unit> function111116 = function111115;
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(384482596, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt.DeveloperOptionsScreen.3.3
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                                invoke(columnScope, composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(ColumnScope GroupCard, Composer composer3, int i16) {
                                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                                if ((i16 & 17) == 16 && composer3.getSkipping()) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(384482596, i16, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:98)");
                                }
                                RunTraceSectionKt.TraceSettingsRows(composer3, 0);
                                if (function111116 != null) {
                                    RowsKt.m9161ListRowkE2Emc(null, RunMetricsCopy.INSTANCE.getSTATS_TITLE(), null, false, 0L, null, null, null, 0L, function111116, null, 0, null, ComposableSingletons$DeveloperOptionsScreenKt.INSTANCE.getLambda$1506202814$app_release(), composer3, 6, 3072, 7676);
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer2, 54), composer2, 48, 1);
                        RowsKt.m9157FooterNoteFNF3uiM(DeveloperOptionsScreenKt.getDEVELOPER_NOTE(), null, 0L, composer2, 0, 6);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i3 >> 3) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z3 = z2;
                groundingSetting3 = groundingSetting2;
                function8 = function4;
                function9 = function5;
                function10 = function6;
                function11 = function7;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return DeveloperOptionsScreenKt.DeveloperOptionsScreen$lambda$4(speed, onSpeed, onBack, groundingSetting3, function8, function9, z3, function10, function11, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= CpioConstants.C_ISBLK;
        i6 = i2 & 32;
        if (i6 != 0) {
            if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                if (composerStartRestartGroup.changedInstance(function0)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i3 |= i7;
            }
            i8 = i2 & 64;
            if (i8 != 0) {
                i3 |= 1572864;
                z2 = z;
            } else {
                z2 = z;
                if ((i & 1572864) == 0) {
                    if (composerStartRestartGroup.changed(z2)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                    i3 |= i9;
                }
            }
            i10 = i2 & 128;
            if (i10 != 0) {
                i3 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (composerStartRestartGroup.changedInstance(function2)) {
                    i11 = 8388608;
                } else {
                    i11 = 4194304;
                }
                i3 |= i11;
            }
            i12 = i2 & 256;
            if (i12 != 0) {
                i3 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (composerStartRestartGroup.changedInstance(function3)) {
                    i13 = 67108864;
                } else {
                    i13 = 33554432;
                }
                i3 |= i13;
            }
            if ((i3 & 38347923) == 38347922) {
                if (i14 != 0) {
                    groundingSetting2 = null;
                } else {
                    groundingSetting2 = groundingSetting;
                }
                if (i4 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return DeveloperOptionsScreenKt.DeveloperOptionsScreen$lambda$1$lambda$0(((Boolean) obj).booleanValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function4 = (Function1) objRememberedValue2;
                } else {
                    function4 = function1;
                }
                if (i6 != 0) {
                    function5 = null;
                } else {
                    function5 = function0;
                }
                if (i8 != 0) {
                    z2 = false;
                }
                if (i10 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return DeveloperOptionsScreenKt.DeveloperOptionsScreen$lambda$3$lambda$2(((Boolean) obj).booleanValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function6 = (Function1) objRememberedValue;
                } else {
                    function6 = function2;
                }
                if (i12 != 0) {
                    function7 = null;
                } else {
                    function7 = function3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1754761858, i3, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen (DeveloperOptionsScreen.kt:75)");
                }
                final GroundingSetting groundingSetting15 = groundingSetting2;
                final Function1<? super Boolean, Unit> function111116 = function6;
                final boolean z15 = z2;
                final Function0<Unit> function111117 = function7;
                final Function1<? super Boolean, Unit> function111118 = function4;
                final Function0<Unit> function111119 = function5;
                PageKt.PageScaffold(UiTextKt.tr(R.string.settings_developer, new Object[0]), onBack, null, null, null, ComposableLambdaKt.rememberComposableLambda(1109897879, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt.DeveloperOptionsScreen.3
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                        invoke(columnScope, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$DeveloperOptionsScreen$3$1, reason: invalid class name */
                    /* JADX INFO: compiled from: DeveloperOptionsScreen.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
                        final /* synthetic */ boolean $deviceFiles;
                        final /* synthetic */ Function0<Unit> $onDeviceDirectories;
                        final /* synthetic */ Function1<Boolean, Unit> $onDeviceFiles;

                        /* JADX WARN: Multi-variable type inference failed */
                        AnonymousClass1(Function1<? super Boolean, Unit> function1, boolean z, Function0<Unit> function0) {
                            this.$onDeviceFiles = function1;
                            this.$deviceFiles = z;
                            this.$onDeviceDirectories = function0;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$1$lambda$0(Function1 function1, boolean z) {
                            function1.invoke(Boolean.valueOf(!z));
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer, int i) {
                            if ((i & 3) == 2 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-493809662, i, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:81)");
                            }
                            String strTr = UiTextKt.tr(R.string.dev_device_files, new Object[0]);
                            String strTr2 = UiTextKt.tr(R.string.dev_device_files_sub, new Object[0]);
                            composer.startReplaceGroup(-1633490746);
                            boolean zChanged = composer.changed(this.$onDeviceFiles) | composer.changed(this.$deviceFiles);
                            final Function1 function1 = this.$onDeviceFiles;
                            final boolean z = this.$deviceFiles;
                            Object objRememberedValue = composer.rememberedValue();
                            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$DeveloperOptionsScreen$3$1$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return DeveloperOptionsScreenKt.AnonymousClass3.AnonymousClass1.invoke$lambda$1$lambda$0(function1, z);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue);
                            }
                            composer.endReplaceGroup();
                            final boolean z2 = this.$deviceFiles;
                            final Function1<? super Boolean, Unit> function2 = this.$onDeviceFiles;
                            RowsKt.m9161ListRowkE2Emc(null, strTr, null, false, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, strTr2, ComposableLambdaKt.rememberComposableLambda(-2023971263, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt.DeveloperOptionsScreen.3.1.2
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                    invoke(rowScope, composer2, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                    if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                        composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-2023971263, i2, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:82)");
                                    }
                                    ControlsKt.MikaSwitch(z2, function2, TestTagKt.testTag(Modifier.INSTANCE, "dev-device-files"), false, composer2, 384, 8);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer, 54), composer, 6, 3072, 3580);
                            if (this.$onDeviceDirectories != null) {
                                RowsKt.m9161ListRowkE2Emc(null, UiTextKt.tr(R.string.device_dirs_entry, new Object[0]), null, false, 0L, null, null, null, 0L, this.$onDeviceDirectories, null, 0, null, ComposableSingletons$DeveloperOptionsScreenKt.INSTANCE.m8458getLambda$14458468$app_release(), composer, 6, 3072, 7676);
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }

                    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$DeveloperOptionsScreen$3$2, reason: invalid class name */
                    /* JADX INFO: compiled from: DeveloperOptionsScreen.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
                        final /* synthetic */ GroundingSetting $grounding;
                        final /* synthetic */ Function1<Boolean, Unit> $onGrounding;

                        /* JADX WARN: Multi-variable type inference failed */
                        AnonymousClass2(GroundingSetting groundingSetting, Function1<? super Boolean, Unit> function1) {
                            this.$grounding = groundingSetting;
                            this.$onGrounding = function1;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                            invoke(columnScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$1$lambda$0(Function1 function1, GroundingSetting groundingSetting) {
                            function1.invoke(Boolean.valueOf(!groundingSetting.getVerified()));
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i & 17) == 16 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-721570775, i, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:91)");
                            }
                            String title = GroundingCopy.INSTANCE.getTITLE();
                            String strSubtitle = GroundingCopy.INSTANCE.subtitle(this.$grounding.getModel());
                            composer.startReplaceGroup(-1633490746);
                            boolean zChanged = composer.changed(this.$onGrounding) | composer.changed(this.$grounding);
                            final Function1 function1 = this.$onGrounding;
                            final GroundingSetting groundingSetting = this.$grounding;
                            Object objRememberedValue = composer.rememberedValue();
                            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$DeveloperOptionsScreen$3$2$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return DeveloperOptionsScreenKt.AnonymousClass3.AnonymousClass2.invoke$lambda$1$lambda$0(function1, groundingSetting);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue);
                            }
                            composer.endReplaceGroup();
                            final GroundingSetting groundingSetting2 = this.$grounding;
                            final Function1<? super Boolean, Unit> function2 = this.$onGrounding;
                            RowsKt.m9161ListRowkE2Emc(null, title, strSubtitle, true, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, ComposableLambdaKt.rememberComposableLambda(1866324136, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt.DeveloperOptionsScreen.3.2.2
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                    invoke(rowScope, composer2, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                    if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                        composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1866324136, i2, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:92)");
                                    }
                                    ControlsKt.MikaSwitch(groundingSetting2.getVerified(), function2, TestTagKt.testTag(Modifier.INSTANCE, "dev-grounding-verified"), false, composer2, 384, 8);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer, 54), composer, 3078, 3072, 7664);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }

                    public final void invoke(ColumnScope PageScaffold, Composer composer2, int i15) {
                        Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
                        if ((i15 & 17) == 16 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1109897879, i15, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous> (DeveloperOptionsScreen.kt:77)");
                        }
                        RowsKt.GroupLabel(UiTextKt.tr(R.string.dev_speed, new Object[0]), null, composer2, 0, 2);
                        DeveloperOptionsScreenKt.SwitchGroup(DeveloperSwitches.INSTANCE.speed(speed), onSpeed, null, composer2, 0, 4);
                        RowsKt.GroupLabel(UiTextKt.tr(R.string.dev_experiments, new Object[0]), null, composer2, 0, 2);
                        DeveloperOptionsScreenKt.SwitchGroup(DeveloperSwitches.INSTANCE.experimental(speed), onSpeed, ComposableLambdaKt.rememberComposableLambda(-493809662, true, new AnonymousClass1(function111116, z15, function111117), composer2, 54), composer2, 384, 0);
                        composer2.startReplaceGroup(1459993989);
                        if (groundingSetting15 != null) {
                            RowsKt.GroupLabel(GroundingCopy.INSTANCE.getGROUP(), null, composer2, 0, 2);
                            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-721570775, true, new AnonymousClass2(groundingSetting15, function111118), composer2, 54), composer2, 48, 1);
                        }
                        composer2.endReplaceGroup();
                        RowsKt.GroupLabel(UiTextKt.tr(R.string.dev_run_log, new Object[0]), null, composer2, 0, 2);
                        final Function0<Unit> function1111110 = function111119;
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(384482596, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt.DeveloperOptionsScreen.3.3
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                                invoke(columnScope, composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(ColumnScope GroupCard, Composer composer3, int i16) {
                                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                                if ((i16 & 17) == 16 && composer3.getSkipping()) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(384482596, i16, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:98)");
                                }
                                RunTraceSectionKt.TraceSettingsRows(composer3, 0);
                                if (function1111110 != null) {
                                    RowsKt.m9161ListRowkE2Emc(null, RunMetricsCopy.INSTANCE.getSTATS_TITLE(), null, false, 0L, null, null, null, 0L, function1111110, null, 0, null, ComposableSingletons$DeveloperOptionsScreenKt.INSTANCE.getLambda$1506202814$app_release(), composer3, 6, 3072, 7676);
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer2, 54), composer2, 48, 1);
                        RowsKt.m9157FooterNoteFNF3uiM(DeveloperOptionsScreenKt.getDEVELOPER_NOTE(), null, 0L, composer2, 0, 6);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i3 >> 3) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z3 = z2;
                groundingSetting3 = groundingSetting2;
                function8 = function4;
                function9 = function5;
                function10 = function6;
                function11 = function7;
            } else {
                if (i14 != 0) {
                    groundingSetting2 = null;
                } else {
                    groundingSetting2 = groundingSetting;
                }
                if (i4 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return DeveloperOptionsScreenKt.DeveloperOptionsScreen$lambda$1$lambda$0(((Boolean) obj).booleanValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function4 = (Function1) objRememberedValue2;
                } else {
                    function4 = function1;
                }
                if (i6 != 0) {
                    function5 = null;
                } else {
                    function5 = function0;
                }
                if (i8 != 0) {
                    z2 = false;
                }
                if (i10 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return DeveloperOptionsScreenKt.DeveloperOptionsScreen$lambda$3$lambda$2(((Boolean) obj).booleanValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function6 = (Function1) objRememberedValue;
                } else {
                    function6 = function2;
                }
                if (i12 != 0) {
                    function7 = null;
                } else {
                    function7 = function3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1754761858, i3, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen (DeveloperOptionsScreen.kt:75)");
                }
                final GroundingSetting groundingSetting16 = groundingSetting2;
                final Function1<? super Boolean, Unit> function1111110 = function6;
                final boolean z16 = z2;
                final Function0<Unit> function1111111 = function7;
                final Function1<? super Boolean, Unit> function1111112 = function4;
                final Function0<Unit> function1111113 = function5;
                PageKt.PageScaffold(UiTextKt.tr(R.string.settings_developer, new Object[0]), onBack, null, null, null, ComposableLambdaKt.rememberComposableLambda(1109897879, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt.DeveloperOptionsScreen.3
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                        invoke(columnScope, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$DeveloperOptionsScreen$3$1, reason: invalid class name */
                    /* JADX INFO: compiled from: DeveloperOptionsScreen.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
                        final /* synthetic */ boolean $deviceFiles;
                        final /* synthetic */ Function0<Unit> $onDeviceDirectories;
                        final /* synthetic */ Function1<Boolean, Unit> $onDeviceFiles;

                        /* JADX WARN: Multi-variable type inference failed */
                        AnonymousClass1(Function1<? super Boolean, Unit> function1, boolean z, Function0<Unit> function0) {
                            this.$onDeviceFiles = function1;
                            this.$deviceFiles = z;
                            this.$onDeviceDirectories = function0;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$1$lambda$0(Function1 function1, boolean z) {
                            function1.invoke(Boolean.valueOf(!z));
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer, int i) {
                            if ((i & 3) == 2 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-493809662, i, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:81)");
                            }
                            String strTr = UiTextKt.tr(R.string.dev_device_files, new Object[0]);
                            String strTr2 = UiTextKt.tr(R.string.dev_device_files_sub, new Object[0]);
                            composer.startReplaceGroup(-1633490746);
                            boolean zChanged = composer.changed(this.$onDeviceFiles) | composer.changed(this.$deviceFiles);
                            final Function1 function1 = this.$onDeviceFiles;
                            final boolean z = this.$deviceFiles;
                            Object objRememberedValue = composer.rememberedValue();
                            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$DeveloperOptionsScreen$3$1$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return DeveloperOptionsScreenKt.AnonymousClass3.AnonymousClass1.invoke$lambda$1$lambda$0(function1, z);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue);
                            }
                            composer.endReplaceGroup();
                            final boolean z2 = this.$deviceFiles;
                            final Function1<? super Boolean, Unit> function2 = this.$onDeviceFiles;
                            RowsKt.m9161ListRowkE2Emc(null, strTr, null, false, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, strTr2, ComposableLambdaKt.rememberComposableLambda(-2023971263, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt.DeveloperOptionsScreen.3.1.2
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                    invoke(rowScope, composer2, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                    if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                        composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-2023971263, i2, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:82)");
                                    }
                                    ControlsKt.MikaSwitch(z2, function2, TestTagKt.testTag(Modifier.INSTANCE, "dev-device-files"), false, composer2, 384, 8);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer, 54), composer, 6, 3072, 3580);
                            if (this.$onDeviceDirectories != null) {
                                RowsKt.m9161ListRowkE2Emc(null, UiTextKt.tr(R.string.device_dirs_entry, new Object[0]), null, false, 0L, null, null, null, 0L, this.$onDeviceDirectories, null, 0, null, ComposableSingletons$DeveloperOptionsScreenKt.INSTANCE.m8458getLambda$14458468$app_release(), composer, 6, 3072, 7676);
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }

                    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$DeveloperOptionsScreen$3$2, reason: invalid class name */
                    /* JADX INFO: compiled from: DeveloperOptionsScreen.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
                        final /* synthetic */ GroundingSetting $grounding;
                        final /* synthetic */ Function1<Boolean, Unit> $onGrounding;

                        /* JADX WARN: Multi-variable type inference failed */
                        AnonymousClass2(GroundingSetting groundingSetting, Function1<? super Boolean, Unit> function1) {
                            this.$grounding = groundingSetting;
                            this.$onGrounding = function1;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                            invoke(columnScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$1$lambda$0(Function1 function1, GroundingSetting groundingSetting) {
                            function1.invoke(Boolean.valueOf(!groundingSetting.getVerified()));
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i & 17) == 16 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-721570775, i, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:91)");
                            }
                            String title = GroundingCopy.INSTANCE.getTITLE();
                            String strSubtitle = GroundingCopy.INSTANCE.subtitle(this.$grounding.getModel());
                            composer.startReplaceGroup(-1633490746);
                            boolean zChanged = composer.changed(this.$onGrounding) | composer.changed(this.$grounding);
                            final Function1 function1 = this.$onGrounding;
                            final GroundingSetting groundingSetting = this.$grounding;
                            Object objRememberedValue = composer.rememberedValue();
                            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$DeveloperOptionsScreen$3$2$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return DeveloperOptionsScreenKt.AnonymousClass3.AnonymousClass2.invoke$lambda$1$lambda$0(function1, groundingSetting);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue);
                            }
                            composer.endReplaceGroup();
                            final GroundingSetting groundingSetting2 = this.$grounding;
                            final Function1<? super Boolean, Unit> function2 = this.$onGrounding;
                            RowsKt.m9161ListRowkE2Emc(null, title, strSubtitle, true, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, ComposableLambdaKt.rememberComposableLambda(1866324136, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt.DeveloperOptionsScreen.3.2.2
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                    invoke(rowScope, composer2, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                    if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                        composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1866324136, i2, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:92)");
                                    }
                                    ControlsKt.MikaSwitch(groundingSetting2.getVerified(), function2, TestTagKt.testTag(Modifier.INSTANCE, "dev-grounding-verified"), false, composer2, 384, 8);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer, 54), composer, 3078, 3072, 7664);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }

                    public final void invoke(ColumnScope PageScaffold, Composer composer2, int i15) {
                        Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
                        if ((i15 & 17) == 16 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1109897879, i15, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous> (DeveloperOptionsScreen.kt:77)");
                        }
                        RowsKt.GroupLabel(UiTextKt.tr(R.string.dev_speed, new Object[0]), null, composer2, 0, 2);
                        DeveloperOptionsScreenKt.SwitchGroup(DeveloperSwitches.INSTANCE.speed(speed), onSpeed, null, composer2, 0, 4);
                        RowsKt.GroupLabel(UiTextKt.tr(R.string.dev_experiments, new Object[0]), null, composer2, 0, 2);
                        DeveloperOptionsScreenKt.SwitchGroup(DeveloperSwitches.INSTANCE.experimental(speed), onSpeed, ComposableLambdaKt.rememberComposableLambda(-493809662, true, new AnonymousClass1(function1111110, z16, function1111111), composer2, 54), composer2, 384, 0);
                        composer2.startReplaceGroup(1459993989);
                        if (groundingSetting16 != null) {
                            RowsKt.GroupLabel(GroundingCopy.INSTANCE.getGROUP(), null, composer2, 0, 2);
                            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-721570775, true, new AnonymousClass2(groundingSetting16, function1111112), composer2, 54), composer2, 48, 1);
                        }
                        composer2.endReplaceGroup();
                        RowsKt.GroupLabel(UiTextKt.tr(R.string.dev_run_log, new Object[0]), null, composer2, 0, 2);
                        final Function0<Unit> function1111114 = function1111113;
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(384482596, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt.DeveloperOptionsScreen.3.3
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                                invoke(columnScope, composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(ColumnScope GroupCard, Composer composer3, int i16) {
                                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                                if ((i16 & 17) == 16 && composer3.getSkipping()) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(384482596, i16, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:98)");
                                }
                                RunTraceSectionKt.TraceSettingsRows(composer3, 0);
                                if (function1111114 != null) {
                                    RowsKt.m9161ListRowkE2Emc(null, RunMetricsCopy.INSTANCE.getSTATS_TITLE(), null, false, 0L, null, null, null, 0L, function1111114, null, 0, null, ComposableSingletons$DeveloperOptionsScreenKt.INSTANCE.getLambda$1506202814$app_release(), composer3, 6, 3072, 7676);
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer2, 54), composer2, 48, 1);
                        RowsKt.m9157FooterNoteFNF3uiM(DeveloperOptionsScreenKt.getDEVELOPER_NOTE(), null, 0L, composer2, 0, 6);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i3 >> 3) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z3 = z2;
                groundingSetting3 = groundingSetting2;
                function8 = function4;
                function9 = function5;
                function10 = function6;
                function11 = function7;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return DeveloperOptionsScreenKt.DeveloperOptionsScreen$lambda$4(speed, onSpeed, onBack, groundingSetting3, function8, function9, z3, function10, function11, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        i8 = i2 & 64;
        if (i8 != 0) {
            i3 |= 1572864;
            z2 = z;
        } else {
            z2 = z;
            if ((i & 1572864) == 0) {
                if (composerStartRestartGroup.changed(z2)) {
                    i9 = 1048576;
                } else {
                    i9 = 524288;
                }
                i3 |= i9;
            }
        }
        i10 = i2 & 128;
        if (i10 != 0) {
            i3 |= 12582912;
        } else if ((i & 12582912) == 0) {
            if (composerStartRestartGroup.changedInstance(function2)) {
                i11 = 8388608;
            } else {
                i11 = 4194304;
            }
            i3 |= i11;
        }
        i12 = i2 & 256;
        if (i12 != 0) {
            i3 |= 100663296;
        } else if ((i & 100663296) == 0) {
            if (composerStartRestartGroup.changedInstance(function3)) {
                i13 = 67108864;
            } else {
                i13 = 33554432;
            }
            i3 |= i13;
        }
        if ((i3 & 38347923) == 38347922) {
            if (i14 != 0) {
                groundingSetting2 = null;
            } else {
                groundingSetting2 = groundingSetting;
            }
            if (i4 != 0) {
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return DeveloperOptionsScreenKt.DeveloperOptionsScreen$lambda$1$lambda$0(((Boolean) obj).booleanValue());
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                function4 = (Function1) objRememberedValue2;
            } else {
                function4 = function1;
            }
            if (i6 != 0) {
                function5 = null;
            } else {
                function5 = function0;
            }
            if (i8 != 0) {
                z2 = false;
            }
            if (i10 != 0) {
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return DeveloperOptionsScreenKt.DeveloperOptionsScreen$lambda$3$lambda$2(((Boolean) obj).booleanValue());
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                function6 = (Function1) objRememberedValue;
            } else {
                function6 = function2;
            }
            if (i12 != 0) {
                function7 = null;
            } else {
                function7 = function3;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1754761858, i3, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen (DeveloperOptionsScreen.kt:75)");
            }
            final GroundingSetting groundingSetting17 = groundingSetting2;
            final Function1<? super Boolean, Unit> function1111114 = function6;
            final boolean z17 = z2;
            final Function0<Unit> function1111115 = function7;
            final Function1<? super Boolean, Unit> function1111116 = function4;
            final Function0<Unit> function1111117 = function5;
            PageKt.PageScaffold(UiTextKt.tr(R.string.settings_developer, new Object[0]), onBack, null, null, null, ComposableLambdaKt.rememberComposableLambda(1109897879, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt.DeveloperOptionsScreen.3
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                    invoke(columnScope, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$DeveloperOptionsScreen$3$1, reason: invalid class name */
                /* JADX INFO: compiled from: DeveloperOptionsScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
                    final /* synthetic */ boolean $deviceFiles;
                    final /* synthetic */ Function0<Unit> $onDeviceDirectories;
                    final /* synthetic */ Function1<Boolean, Unit> $onDeviceFiles;

                    /* JADX WARN: Multi-variable type inference failed */
                    AnonymousClass1(Function1<? super Boolean, Unit> function1, boolean z, Function0<Unit> function0) {
                        this.$onDeviceFiles = function1;
                        this.$deviceFiles = z;
                        this.$onDeviceDirectories = function0;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(Function1 function1, boolean z) {
                        function1.invoke(Boolean.valueOf(!z));
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer, int i) {
                        if ((i & 3) == 2 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-493809662, i, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:81)");
                        }
                        String strTr = UiTextKt.tr(R.string.dev_device_files, new Object[0]);
                        String strTr2 = UiTextKt.tr(R.string.dev_device_files_sub, new Object[0]);
                        composer.startReplaceGroup(-1633490746);
                        boolean zChanged = composer.changed(this.$onDeviceFiles) | composer.changed(this.$deviceFiles);
                        final Function1 function1 = this.$onDeviceFiles;
                        final boolean z = this.$deviceFiles;
                        Object objRememberedValue = composer.rememberedValue();
                        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$DeveloperOptionsScreen$3$1$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return DeveloperOptionsScreenKt.AnonymousClass3.AnonymousClass1.invoke$lambda$1$lambda$0(function1, z);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue);
                        }
                        composer.endReplaceGroup();
                        final boolean z2 = this.$deviceFiles;
                        final Function1<? super Boolean, Unit> function2 = this.$onDeviceFiles;
                        RowsKt.m9161ListRowkE2Emc(null, strTr, null, false, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, strTr2, ComposableLambdaKt.rememberComposableLambda(-2023971263, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt.DeveloperOptionsScreen.3.1.2
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                invoke(rowScope, composer2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                                Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                    composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-2023971263, i2, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:82)");
                                }
                                ControlsKt.MikaSwitch(z2, function2, TestTagKt.testTag(Modifier.INSTANCE, "dev-device-files"), false, composer2, 384, 8);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer, 54), composer, 6, 3072, 3580);
                        if (this.$onDeviceDirectories != null) {
                            RowsKt.m9161ListRowkE2Emc(null, UiTextKt.tr(R.string.device_dirs_entry, new Object[0]), null, false, 0L, null, null, null, 0L, this.$onDeviceDirectories, null, 0, null, ComposableSingletons$DeveloperOptionsScreenKt.INSTANCE.m8458getLambda$14458468$app_release(), composer, 6, 3072, 7676);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }

                /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$DeveloperOptionsScreen$3$2, reason: invalid class name */
                /* JADX INFO: compiled from: DeveloperOptionsScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ GroundingSetting $grounding;
                    final /* synthetic */ Function1<Boolean, Unit> $onGrounding;

                    /* JADX WARN: Multi-variable type inference failed */
                    AnonymousClass2(GroundingSetting groundingSetting, Function1<? super Boolean, Unit> function1) {
                        this.$grounding = groundingSetting;
                        this.$onGrounding = function1;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(Function1 function1, GroundingSetting groundingSetting) {
                        function1.invoke(Boolean.valueOf(!groundingSetting.getVerified()));
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                        if ((i & 17) == 16 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-721570775, i, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:91)");
                        }
                        String title = GroundingCopy.INSTANCE.getTITLE();
                        String strSubtitle = GroundingCopy.INSTANCE.subtitle(this.$grounding.getModel());
                        composer.startReplaceGroup(-1633490746);
                        boolean zChanged = composer.changed(this.$onGrounding) | composer.changed(this.$grounding);
                        final Function1 function1 = this.$onGrounding;
                        final GroundingSetting groundingSetting = this.$grounding;
                        Object objRememberedValue = composer.rememberedValue();
                        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$DeveloperOptionsScreen$3$2$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return DeveloperOptionsScreenKt.AnonymousClass3.AnonymousClass2.invoke$lambda$1$lambda$0(function1, groundingSetting);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue);
                        }
                        composer.endReplaceGroup();
                        final GroundingSetting groundingSetting2 = this.$grounding;
                        final Function1<? super Boolean, Unit> function2 = this.$onGrounding;
                        RowsKt.m9161ListRowkE2Emc(null, title, strSubtitle, true, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, ComposableLambdaKt.rememberComposableLambda(1866324136, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt.DeveloperOptionsScreen.3.2.2
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                invoke(rowScope, composer2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                                Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                    composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1866324136, i2, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:92)");
                                }
                                ControlsKt.MikaSwitch(groundingSetting2.getVerified(), function2, TestTagKt.testTag(Modifier.INSTANCE, "dev-grounding-verified"), false, composer2, 384, 8);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer, 54), composer, 3078, 3072, 7664);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }

                public final void invoke(ColumnScope PageScaffold, Composer composer2, int i15) {
                    Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
                    if ((i15 & 17) == 16 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1109897879, i15, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous> (DeveloperOptionsScreen.kt:77)");
                    }
                    RowsKt.GroupLabel(UiTextKt.tr(R.string.dev_speed, new Object[0]), null, composer2, 0, 2);
                    DeveloperOptionsScreenKt.SwitchGroup(DeveloperSwitches.INSTANCE.speed(speed), onSpeed, null, composer2, 0, 4);
                    RowsKt.GroupLabel(UiTextKt.tr(R.string.dev_experiments, new Object[0]), null, composer2, 0, 2);
                    DeveloperOptionsScreenKt.SwitchGroup(DeveloperSwitches.INSTANCE.experimental(speed), onSpeed, ComposableLambdaKt.rememberComposableLambda(-493809662, true, new AnonymousClass1(function1111114, z17, function1111115), composer2, 54), composer2, 384, 0);
                    composer2.startReplaceGroup(1459993989);
                    if (groundingSetting17 != null) {
                        RowsKt.GroupLabel(GroundingCopy.INSTANCE.getGROUP(), null, composer2, 0, 2);
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-721570775, true, new AnonymousClass2(groundingSetting17, function1111116), composer2, 54), composer2, 48, 1);
                    }
                    composer2.endReplaceGroup();
                    RowsKt.GroupLabel(UiTextKt.tr(R.string.dev_run_log, new Object[0]), null, composer2, 0, 2);
                    final Function0<Unit> function1111118 = function1111117;
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(384482596, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt.DeveloperOptionsScreen.3.3
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                            invoke(columnScope, composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope GroupCard, Composer composer3, int i16) {
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i16 & 17) == 16 && composer3.getSkipping()) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(384482596, i16, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:98)");
                            }
                            RunTraceSectionKt.TraceSettingsRows(composer3, 0);
                            if (function1111118 != null) {
                                RowsKt.m9161ListRowkE2Emc(null, RunMetricsCopy.INSTANCE.getSTATS_TITLE(), null, false, 0L, null, null, null, 0L, function1111118, null, 0, null, ComposableSingletons$DeveloperOptionsScreenKt.INSTANCE.getLambda$1506202814$app_release(), composer3, 6, 3072, 7676);
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer2, 54), composer2, 48, 1);
                    RowsKt.m9157FooterNoteFNF3uiM(DeveloperOptionsScreenKt.getDEVELOPER_NOTE(), null, 0L, composer2, 0, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i3 >> 3) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z3 = z2;
            groundingSetting3 = groundingSetting2;
            function8 = function4;
            function9 = function5;
            function10 = function6;
            function11 = function7;
        } else {
            if (i14 != 0) {
                groundingSetting2 = null;
            } else {
                groundingSetting2 = groundingSetting;
            }
            if (i4 != 0) {
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return DeveloperOptionsScreenKt.DeveloperOptionsScreen$lambda$1$lambda$0(((Boolean) obj).booleanValue());
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                function4 = (Function1) objRememberedValue2;
            } else {
                function4 = function1;
            }
            if (i6 != 0) {
                function5 = null;
            } else {
                function5 = function0;
            }
            if (i8 != 0) {
                z2 = false;
            }
            if (i10 != 0) {
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return DeveloperOptionsScreenKt.DeveloperOptionsScreen$lambda$3$lambda$2(((Boolean) obj).booleanValue());
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                function6 = (Function1) objRememberedValue;
            } else {
                function6 = function2;
            }
            if (i12 != 0) {
                function7 = null;
            } else {
                function7 = function3;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1754761858, i3, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen (DeveloperOptionsScreen.kt:75)");
            }
            final GroundingSetting groundingSetting18 = groundingSetting2;
            final Function1<? super Boolean, Unit> function1111118 = function6;
            final boolean z18 = z2;
            final Function0<Unit> function1111119 = function7;
            final Function1<? super Boolean, Unit> function11111110 = function4;
            final Function0<Unit> function11111111 = function5;
            PageKt.PageScaffold(UiTextKt.tr(R.string.settings_developer, new Object[0]), onBack, null, null, null, ComposableLambdaKt.rememberComposableLambda(1109897879, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt.DeveloperOptionsScreen.3
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                    invoke(columnScope, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$DeveloperOptionsScreen$3$1, reason: invalid class name */
                /* JADX INFO: compiled from: DeveloperOptionsScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
                    final /* synthetic */ boolean $deviceFiles;
                    final /* synthetic */ Function0<Unit> $onDeviceDirectories;
                    final /* synthetic */ Function1<Boolean, Unit> $onDeviceFiles;

                    /* JADX WARN: Multi-variable type inference failed */
                    AnonymousClass1(Function1<? super Boolean, Unit> function1, boolean z, Function0<Unit> function0) {
                        this.$onDeviceFiles = function1;
                        this.$deviceFiles = z;
                        this.$onDeviceDirectories = function0;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(Function1 function1, boolean z) {
                        function1.invoke(Boolean.valueOf(!z));
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer, int i) {
                        if ((i & 3) == 2 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-493809662, i, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:81)");
                        }
                        String strTr = UiTextKt.tr(R.string.dev_device_files, new Object[0]);
                        String strTr2 = UiTextKt.tr(R.string.dev_device_files_sub, new Object[0]);
                        composer.startReplaceGroup(-1633490746);
                        boolean zChanged = composer.changed(this.$onDeviceFiles) | composer.changed(this.$deviceFiles);
                        final Function1 function1 = this.$onDeviceFiles;
                        final boolean z = this.$deviceFiles;
                        Object objRememberedValue = composer.rememberedValue();
                        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$DeveloperOptionsScreen$3$1$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return DeveloperOptionsScreenKt.AnonymousClass3.AnonymousClass1.invoke$lambda$1$lambda$0(function1, z);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue);
                        }
                        composer.endReplaceGroup();
                        final boolean z2 = this.$deviceFiles;
                        final Function1<? super Boolean, Unit> function2 = this.$onDeviceFiles;
                        RowsKt.m9161ListRowkE2Emc(null, strTr, null, false, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, strTr2, ComposableLambdaKt.rememberComposableLambda(-2023971263, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt.DeveloperOptionsScreen.3.1.2
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                invoke(rowScope, composer2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                                Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                    composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-2023971263, i2, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:82)");
                                }
                                ControlsKt.MikaSwitch(z2, function2, TestTagKt.testTag(Modifier.INSTANCE, "dev-device-files"), false, composer2, 384, 8);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer, 54), composer, 6, 3072, 3580);
                        if (this.$onDeviceDirectories != null) {
                            RowsKt.m9161ListRowkE2Emc(null, UiTextKt.tr(R.string.device_dirs_entry, new Object[0]), null, false, 0L, null, null, null, 0L, this.$onDeviceDirectories, null, 0, null, ComposableSingletons$DeveloperOptionsScreenKt.INSTANCE.m8458getLambda$14458468$app_release(), composer, 6, 3072, 7676);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }

                /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$DeveloperOptionsScreen$3$2, reason: invalid class name */
                /* JADX INFO: compiled from: DeveloperOptionsScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ GroundingSetting $grounding;
                    final /* synthetic */ Function1<Boolean, Unit> $onGrounding;

                    /* JADX WARN: Multi-variable type inference failed */
                    AnonymousClass2(GroundingSetting groundingSetting, Function1<? super Boolean, Unit> function1) {
                        this.$grounding = groundingSetting;
                        this.$onGrounding = function1;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(Function1 function1, GroundingSetting groundingSetting) {
                        function1.invoke(Boolean.valueOf(!groundingSetting.getVerified()));
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                        if ((i & 17) == 16 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-721570775, i, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:91)");
                        }
                        String title = GroundingCopy.INSTANCE.getTITLE();
                        String strSubtitle = GroundingCopy.INSTANCE.subtitle(this.$grounding.getModel());
                        composer.startReplaceGroup(-1633490746);
                        boolean zChanged = composer.changed(this.$onGrounding) | composer.changed(this.$grounding);
                        final Function1 function1 = this.$onGrounding;
                        final GroundingSetting groundingSetting = this.$grounding;
                        Object objRememberedValue = composer.rememberedValue();
                        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$DeveloperOptionsScreen$3$2$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return DeveloperOptionsScreenKt.AnonymousClass3.AnonymousClass2.invoke$lambda$1$lambda$0(function1, groundingSetting);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue);
                        }
                        composer.endReplaceGroup();
                        final GroundingSetting groundingSetting2 = this.$grounding;
                        final Function1<? super Boolean, Unit> function2 = this.$onGrounding;
                        RowsKt.m9161ListRowkE2Emc(null, title, strSubtitle, true, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, ComposableLambdaKt.rememberComposableLambda(1866324136, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt.DeveloperOptionsScreen.3.2.2
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                invoke(rowScope, composer2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                                Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                    composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1866324136, i2, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:92)");
                                }
                                ControlsKt.MikaSwitch(groundingSetting2.getVerified(), function2, TestTagKt.testTag(Modifier.INSTANCE, "dev-grounding-verified"), false, composer2, 384, 8);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer, 54), composer, 3078, 3072, 7664);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }

                public final void invoke(ColumnScope PageScaffold, Composer composer2, int i15) {
                    Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
                    if ((i15 & 17) == 16 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1109897879, i15, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous> (DeveloperOptionsScreen.kt:77)");
                    }
                    RowsKt.GroupLabel(UiTextKt.tr(R.string.dev_speed, new Object[0]), null, composer2, 0, 2);
                    DeveloperOptionsScreenKt.SwitchGroup(DeveloperSwitches.INSTANCE.speed(speed), onSpeed, null, composer2, 0, 4);
                    RowsKt.GroupLabel(UiTextKt.tr(R.string.dev_experiments, new Object[0]), null, composer2, 0, 2);
                    DeveloperOptionsScreenKt.SwitchGroup(DeveloperSwitches.INSTANCE.experimental(speed), onSpeed, ComposableLambdaKt.rememberComposableLambda(-493809662, true, new AnonymousClass1(function1111118, z18, function1111119), composer2, 54), composer2, 384, 0);
                    composer2.startReplaceGroup(1459993989);
                    if (groundingSetting18 != null) {
                        RowsKt.GroupLabel(GroundingCopy.INSTANCE.getGROUP(), null, composer2, 0, 2);
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-721570775, true, new AnonymousClass2(groundingSetting18, function11111110), composer2, 54), composer2, 48, 1);
                    }
                    composer2.endReplaceGroup();
                    RowsKt.GroupLabel(UiTextKt.tr(R.string.dev_run_log, new Object[0]), null, composer2, 0, 2);
                    final Function0<Unit> function11111112 = function11111111;
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(384482596, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt.DeveloperOptionsScreen.3.3
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                            invoke(columnScope, composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope GroupCard, Composer composer3, int i16) {
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i16 & 17) == 16 && composer3.getSkipping()) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(384482596, i16, -1, "com.wangzan101.mika.settings.ui.DeveloperOptionsScreen.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:98)");
                            }
                            RunTraceSectionKt.TraceSettingsRows(composer3, 0);
                            if (function11111112 != null) {
                                RowsKt.m9161ListRowkE2Emc(null, RunMetricsCopy.INSTANCE.getSTATS_TITLE(), null, false, 0L, null, null, null, 0L, function11111112, null, 0, null, ComposableSingletons$DeveloperOptionsScreenKt.INSTANCE.getLambda$1506202814$app_release(), composer3, 6, 3072, 7676);
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer2, 54), composer2, 48, 1);
                    RowsKt.m9157FooterNoteFNF3uiM(DeveloperOptionsScreenKt.getDEVELOPER_NOTE(), null, 0L, composer2, 0, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i3 >> 3) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z3 = z2;
            groundingSetting3 = groundingSetting2;
            function8 = function4;
            function9 = function5;
            function10 = function6;
            function11 = function7;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DeveloperOptionsScreenKt.DeveloperOptionsScreen$lambda$4(speed, onSpeed, onBack, groundingSetting3, function8, function9, z3, function10, function11, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$SwitchGroup$1, reason: invalid class name */
    /* JADX INFO: compiled from: DeveloperOptionsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ Function2<Composer, Integer, Unit> $extra;
        final /* synthetic */ Function1<SpeedFlags, Unit> $onSpeed;
        final /* synthetic */ List<DevSwitch> $switches;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(List<DevSwitch> list, Function2<? super Composer, ? super Integer, Unit> function2, Function1<? super SpeedFlags, Unit> function1) {
            this.$switches = list;
            this.$extra = function2;
            this.$onSpeed = function1;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function1 function1, DevSwitch devSwitch) {
            function1.invoke(devSwitch.getChange().invoke(Boolean.valueOf(!devSwitch.getChecked())));
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
            Composer composer2 = composer;
            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(344980228, i, -1, "com.wangzan101.mika.settings.ui.SwitchGroup.<anonymous> (DeveloperOptionsScreen.kt:110)");
            }
            composer2.startReplaceGroup(813518208);
            List<DevSwitch> list = this.$switches;
            final Function1<SpeedFlags, Unit> function1 = this.$onSpeed;
            int i2 = 0;
            for (Object obj : list) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                final DevSwitch devSwitch = (DevSwitch) obj;
                String title = devSwitch.getTitle();
                String subtitle = devSwitch.getSubtitle();
                boolean z = i2 == 0;
                composer2.startReplaceGroup(-1633490746);
                boolean zChanged = composer2.changed(function1) | composer2.changed(devSwitch);
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$SwitchGroup$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return DeveloperOptionsScreenKt.AnonymousClass1.invoke$lambda$2$lambda$1$lambda$0(function1, devSwitch);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                RowsKt.m9161ListRowkE2Emc(null, title, subtitle, z, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, ComposableLambdaKt.rememberComposableLambda(972032803, true, new DeveloperOptionsScreenKt$SwitchGroup$1$1$2(devSwitch, function1), composer2, 54), composer, 6, 3072, 7664);
                composer2 = composer;
                i2 = i3;
                function1 = function1;
            }
            composer.endReplaceGroup();
            this.$extra.invoke(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SwitchGroup(final List<DevSwitch> list, final Function1<? super SpeedFlags, Unit> function1, Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i, final int i2) {
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1296572105);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(list) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function1) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function2) ? 256 : 128;
        }
        if ((i3 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (i4 != 0) {
                function2 = ComposableSingletons$DeveloperOptionsScreenKt.INSTANCE.getLambda$18545395$app_release();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1296572105, i3, -1, "com.wangzan101.mika.settings.ui.SwitchGroup (DeveloperOptionsScreen.kt:108)");
            }
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(344980228, true, new AnonymousClass1(list, function2, function1), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        final Function2<? super Composer, ? super Integer, Unit> function3 = function2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DeveloperOptionsScreenKt.SwitchGroup$lambda$5(list, function1, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}

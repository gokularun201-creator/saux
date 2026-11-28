package com.wangzan101.mika.settings.ui;

import android.content.Context;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.profileinstaller.ProfileVerifier;
import com.wangzan101.mika.cap.phone.PhoneServices;
import com.wangzan101.mika.core.device.shell.AutoOnBlock;
import com.wangzan101.mika.core.device.shell.BuiltinShellStatus;
import com.wangzan101.mika.core.device.shell.RecoveryCapability;
import com.wangzan101.mika.core.device.shell.RecoveryConsent;
import com.wangzan101.mika.core.device.shell.RepairOutcome;
import com.wangzan101.mika.core.device.shell.RestoreOutcome;
import com.wangzan101.mika.settings.RecoverySettings;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.ui.theme.MikaType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: RecoverySection.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000`\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\r\u0010\u0000\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0002\u001ao\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0018\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0002\u0010\u0012\u001a\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0007H\u0002\u001a\u001f\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0019H\u0003¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c²\u0006\n\u0010\u0004\u001a\u00020\u0005X\u008a\u0084\u0002²\u0006\n\u0010\u001d\u001a\u00020\u001eX\u008a\u0084\u0002²\u0006\u0010\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00070 X\u008a\u0084\u0002²\u0006\f\u0010\u000b\u001a\u0004\u0018\u00010\fX\u008a\u0084\u0002²\u0006\f\u0010!\u001a\u0004\u0018\u00010\"X\u008a\u0084\u0002²\u0006\f\u0010#\u001a\u0004\u0018\u00010$X\u008a\u0084\u0002²\u0006\f\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u008a\u008e\u0002²\u0006\u0018\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n\u0018\u00010&X\u008a\u008e\u0002²\u0006\n\u0010'\u001a\u00020\u000fX\u008a\u008e\u0002"}, d2 = {"RecoverySwitches", "", "(Landroidx/compose/runtime/Composer;I)V", "RecoverySection", "consent", "Lcom/wangzan101/mika/core/device/shell/RecoveryConsent;", "busy", "Lcom/wangzan101/mika/core/device/shell/RecoveryCapability;", "notes", "", "", "lastRestore", "Lcom/wangzan101/mika/core/device/shell/RestoreOutcome;", "onToggle", "Lkotlin/Function2;", "", "restartNote", "autoOnNote", "(Lcom/wangzan101/mika/core/device/shell/RecoveryConsent;Lcom/wangzan101/mika/core/device/shell/RecoveryCapability;Ljava/util/Map;Lcom/wangzan101/mika/core/device/shell/RestoreOutcome;Lkotlin/jvm/functions/Function2;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)V", "iconOf", "Landroidx/compose/ui/graphics/vector/ImageVector;", "c", "Note", "text", "color", "Landroidx/compose/ui/graphics/Color;", "Note-RPmYEkk", "(Ljava/lang/String;JLandroidx/compose/runtime/Composer;I)V", "app_release", "shell", "Lcom/wangzan101/mika/core/device/shell/BuiltinShellStatus;", "autoFailed", "", "repaired", "Lcom/wangzan101/mika/core/device/shell/RepairOutcome;", "autoOnBlocked", "Lcom/wangzan101/mika/core/device/shell/AutoOnBlock;", "message", "Lkotlin/Pair;", "showExplain"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class RecoverySectionKt {

    /* JADX INFO: compiled from: RecoverySection.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RecoveryCapability.values().length];
            try {
                iArr[RecoveryCapability.Accessibility.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RecoveryCapability.BatteryWhitelist.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RecoveryCapability.RestoreAfterReboot.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RecoveryCapability.AutoWirelessDebugging.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Note_RPmYEkk$lambda$22(String str, long j, int i, Composer composer, int i2) {
        m8613NoteRPmYEkk(str, j, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecoverySection$lambda$21(RecoveryConsent recoveryConsent, RecoveryCapability recoveryCapability, Map map, RestoreOutcome restoreOutcome, Function2 function2, String str, String str2, int i, int i2, Composer composer, int i3) {
        RecoverySection(recoveryConsent, recoveryCapability, map, restoreOutcome, function2, str, str2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecoverySwitches$lambda$17(int i, Composer composer, int i2) {
        RecoverySwitches(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void RecoverySwitches(Composer composer, final int i) {
        String strPending;
        Composer composerStartRestartGroup = composer.startRestartGroup(1265421753);
        if (i != 0 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1265421753, i, -1, "com.wangzan101.mika.settings.ui.RecoverySwitches (RecoverySection.kt:128)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Context context = (Context) objConsume;
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = PhoneServices.INSTANCE.of(context);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final PhoneServices phoneServices = (PhoneServices) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            RecoverySettings recoverySettings = phoneServices.getRecoverySettings();
            RecoveryCapability first = null;
            State stateCollectAsState = SnapshotStateKt.collectAsState(recoverySettings.getConsent(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState2 = SnapshotStateKt.collectAsState(phoneServices.getShellControl().getStatus(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState3 = SnapshotStateKt.collectAsState(phoneServices.getRecovery().getPermissions().getAutoFailed(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState4 = SnapshotStateKt.collectAsState(recoverySettings.getLastRestore(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState5 = SnapshotStateKt.collectAsState(phoneServices.getRecovery().getAccessibilityRepair().getLast(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState6 = SnapshotStateKt.collectAsState(phoneServices.getShellManager().getWirelessAutoOn().getBlocked(), null, composerStartRestartGroup, 0, 1);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final MutableState mutableState = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            final MutableState mutableState2 = (MutableState) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            EnumEntries<RecoveryCapability> entries = RecoveryCapability.getEntries();
            ArrayList arrayList = new ArrayList();
            for (RecoveryCapability recoveryCapability : entries) {
                Pair<RecoveryCapability, String> pairRecoverySwitches$lambda$11 = RecoverySwitches$lambda$11(mutableState2);
                if (pairRecoverySwitches$lambda$11 != null) {
                    first = pairRecoverySwitches$lambda$11.getFirst();
                }
                if (first == recoveryCapability) {
                    strPending = pairRecoverySwitches$lambda$11.getSecond();
                } else {
                    strPending = RecoveryCopy.INSTANCE.pending(recoveryCapability, RecoverySwitches$lambda$1(stateCollectAsState), Intrinsics.areEqual(RecoverySwitches$lambda$2(stateCollectAsState2), BuiltinShellStatus.Running.INSTANCE) || phoneServices.getShellControl().getPaired(), RecoverySwitches$lambda$3(stateCollectAsState3), phoneServices.getShellControl().getRestart());
                }
                Pair pair = strPending != null ? TuplesKt.to(recoveryCapability, strPending) : null;
                if (pair != null) {
                    arrayList.add(pair);
                }
                first = null;
            }
            Map map = MapsKt.toMap(arrayList);
            RecoveryConsent recoveryConsentRecoverySwitches$lambda$1 = RecoverySwitches$lambda$1(stateCollectAsState);
            RecoveryCapability recoveryCapabilityRecoverySwitches$lambda$8 = RecoverySwitches$lambda$8(mutableState);
            RestoreOutcome restoreOutcomeRecoverySwitches$lambda$4 = RecoverySwitches$lambda$4(stateCollectAsState4);
            String strRestarted$default = RecoveryCopy.restarted$default(RecoveryCopy.INSTANCE, RecoverySwitches$lambda$5(stateCollectAsState5), null, 2, null);
            String strAutoOnBlocked = RecoveryCopy.INSTANCE.autoOnBlocked(RecoverySwitches$lambda$6(stateCollectAsState6));
            composerStartRestartGroup.startReplaceGroup(-1746271574);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(phoneServices);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function2() { // from class: com.wangzan101.mika.settings.ui.RecoverySectionKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return RecoverySectionKt.RecoverySwitches$lambda$16$lambda$15(phoneServices, mutableState, mutableState2, (RecoveryCapability) obj, ((Boolean) obj2).booleanValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            composerStartRestartGroup.endReplaceGroup();
            RecoverySection(recoveryConsentRecoverySwitches$lambda$1, recoveryCapabilityRecoverySwitches$lambda$8, map, restoreOutcomeRecoverySwitches$lambda$4, (Function2) objRememberedValue4, strRestarted$default, strAutoOnBlocked, composerStartRestartGroup, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.RecoverySectionKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RecoverySectionKt.RecoverySwitches$lambda$17(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final RecoveryCapability RecoverySwitches$lambda$8(MutableState<RecoveryCapability> mutableState) {
        return mutableState.getValue();
    }

    private static final Pair<RecoveryCapability, String> RecoverySwitches$lambda$11(MutableState<Pair<RecoveryCapability, String>> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecoverySwitches$lambda$16$lambda$15(PhoneServices phoneServices, MutableState mutableState, MutableState mutableState2, RecoveryCapability cap, boolean z) {
        Intrinsics.checkNotNullParameter(cap, "cap");
        mutableState.setValue(cap);
        mutableState2.setValue(null);
        BuildersKt__Builders_commonKt.launch$default(phoneServices.getPairing().getScope(), null, null, new RecoverySectionKt$RecoverySwitches$1$1$1(phoneServices, cap, z, mutableState2, mutableState, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0163  */
    /* JADX WARN: Code duplicated, block: B:106:0x016f  */
    /* JADX WARN: Code duplicated, block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:77:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:78:0x00df  */
    /* JADX WARN: Code duplicated, block: B:83:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:87:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:89:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:90:0x0100  */
    /* JADX WARN: Code duplicated, block: B:92:0x0103  */
    /* JADX WARN: Code duplicated, block: B:93:0x0106  */
    /* JADX WARN: Code duplicated, block: B:96:0x010e  */
    /* JADX WARN: Code duplicated, block: B:99:0x0125  */
    public static final void RecoverySection(final RecoveryConsent consent, final RecoveryCapability recoveryCapability, final Map<RecoveryCapability, String> notes, final RestoreOutcome restoreOutcome, final Function2<? super RecoveryCapability, ? super Boolean, Unit> onToggle, String str, String str2, Composer composer, final int i, final int i2) {
        int i3;
        String str3;
        int i4;
        final String str4;
        int i5;
        String str5;
        String str6;
        Object objRememberedValue;
        final String str7;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(consent, "consent");
        Intrinsics.checkNotNullParameter(notes, "notes");
        Intrinsics.checkNotNullParameter(onToggle, "onToggle");
        Composer composerStartRestartGroup = composer.startRestartGroup(935285096);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(consent) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(recoveryCapability == null ? -1 : recoveryCapability.ordinal()) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(notes) ? 256 : 128;
        }
        if ((i2 & 8) != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changed(restoreOutcome == null ? -1 : restoreOutcome.ordinal()) ? 2048 : 1024;
        }
        if ((i2 & 16) != 0) {
            i3 |= CpioConstants.C_ISBLK;
        } else if ((i & CpioConstants.C_ISBLK) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onToggle) ? 16384 : 8192;
        }
        int i6 = i2 & 32;
        if (i6 == 0) {
            if ((196608 & i) == 0) {
                str3 = str;
                i3 |= composerStartRestartGroup.changed(str3) ? 131072 : 65536;
            }
            i4 = i2 & 64;
            if (i4 != 0) {
                if ((1572864 & i) == 0) {
                    str4 = str2;
                    if (composerStartRestartGroup.changed(str4)) {
                        i5 = 1048576;
                    } else {
                        i5 = 524288;
                    }
                    i3 |= i5;
                }
                if ((599187 & i3) == 599186 || !composerStartRestartGroup.getSkipping()) {
                    if (i6 != 0) {
                        str5 = null;
                    } else {
                        str5 = str3;
                    }
                    if (i4 != 0) {
                        str6 = null;
                    } else {
                        str6 = str4;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(935285096, i3, -1, "com.wangzan101.mika.settings.ui.RecoverySection (RecoverySection.kt:178)");
                    }
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(571267637, true, new AnonymousClass1(consent, recoveryCapability, notes, str5, restoreOutcome, str6, onToggle, (MutableState) objRememberedValue), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    str7 = str5;
                    str4 = str6;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    str7 = str3;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.RecoverySectionKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return RecoverySectionKt.RecoverySection$lambda$21(consent, recoveryCapability, notes, restoreOutcome, onToggle, str7, str4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 1572864;
            str4 = str2;
            if ((599187 & i3) == 599186) {
                if (i6 != 0) {
                    str5 = null;
                } else {
                    str5 = str3;
                }
                if (i4 != 0) {
                    str6 = null;
                } else {
                    str6 = str4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(935285096, i3, -1, "com.wangzan101.mika.settings.ui.RecoverySection (RecoverySection.kt:178)");
                }
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(571267637, true, new AnonymousClass1(consent, recoveryCapability, notes, str5, restoreOutcome, str6, onToggle, (MutableState) objRememberedValue), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                str7 = str5;
                str4 = str6;
            } else {
                if (i6 != 0) {
                    str5 = null;
                } else {
                    str5 = str3;
                }
                if (i4 != 0) {
                    str6 = null;
                } else {
                    str6 = str4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(935285096, i3, -1, "com.wangzan101.mika.settings.ui.RecoverySection (RecoverySection.kt:178)");
                }
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(571267637, true, new AnonymousClass1(consent, recoveryCapability, notes, str5, restoreOutcome, str6, onToggle, (MutableState) objRememberedValue), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                str7 = str5;
                str4 = str6;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.RecoverySectionKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return RecoverySectionKt.RecoverySection$lambda$21(consent, recoveryCapability, notes, restoreOutcome, onToggle, str7, str4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        str3 = str;
        i4 = i2 & 64;
        if (i4 != 0) {
            if ((1572864 & i) == 0) {
                str4 = str2;
                if (composerStartRestartGroup.changed(str4)) {
                    i5 = 1048576;
                } else {
                    i5 = 524288;
                }
                i3 |= i5;
            }
            if ((599187 & i3) == 599186) {
                if (i6 != 0) {
                    str5 = null;
                } else {
                    str5 = str3;
                }
                if (i4 != 0) {
                    str6 = null;
                } else {
                    str6 = str4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(935285096, i3, -1, "com.wangzan101.mika.settings.ui.RecoverySection (RecoverySection.kt:178)");
                }
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(571267637, true, new AnonymousClass1(consent, recoveryCapability, notes, str5, restoreOutcome, str6, onToggle, (MutableState) objRememberedValue), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                str7 = str5;
                str4 = str6;
            } else {
                if (i6 != 0) {
                    str5 = null;
                } else {
                    str5 = str3;
                }
                if (i4 != 0) {
                    str6 = null;
                } else {
                    str6 = str4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(935285096, i3, -1, "com.wangzan101.mika.settings.ui.RecoverySection (RecoverySection.kt:178)");
                }
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(571267637, true, new AnonymousClass1(consent, recoveryCapability, notes, str5, restoreOutcome, str6, onToggle, (MutableState) objRememberedValue), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                str7 = str5;
                str4 = str6;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.RecoverySectionKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return RecoverySectionKt.RecoverySection$lambda$21(consent, recoveryCapability, notes, restoreOutcome, onToggle, str7, str4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 1572864;
        str4 = str2;
        if ((599187 & i3) == 599186) {
            if (i6 != 0) {
                str5 = null;
            } else {
                str5 = str3;
            }
            if (i4 != 0) {
                str6 = null;
            } else {
                str6 = str4;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(935285096, i3, -1, "com.wangzan101.mika.settings.ui.RecoverySection (RecoverySection.kt:178)");
            }
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(571267637, true, new AnonymousClass1(consent, recoveryCapability, notes, str5, restoreOutcome, str6, onToggle, (MutableState) objRememberedValue), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            str7 = str5;
            str4 = str6;
        } else {
            if (i6 != 0) {
                str5 = null;
            } else {
                str5 = str3;
            }
            if (i4 != 0) {
                str6 = null;
            } else {
                str6 = str4;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(935285096, i3, -1, "com.wangzan101.mika.settings.ui.RecoverySection (RecoverySection.kt:178)");
            }
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(571267637, true, new AnonymousClass1(consent, recoveryCapability, notes, str5, restoreOutcome, str6, onToggle, (MutableState) objRememberedValue), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            str7 = str5;
            str4 = str6;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.RecoverySectionKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RecoverySectionKt.RecoverySection$lambda$21(consent, recoveryCapability, notes, restoreOutcome, onToggle, str7, str4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.RecoverySectionKt$RecoverySection$1, reason: invalid class name */
    /* JADX INFO: compiled from: RecoverySection.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ String $autoOnNote;
        final /* synthetic */ RecoveryCapability $busy;
        final /* synthetic */ RecoveryConsent $consent;
        final /* synthetic */ RestoreOutcome $lastRestore;
        final /* synthetic */ Map<RecoveryCapability, String> $notes;
        final /* synthetic */ Function2<RecoveryCapability, Boolean, Unit> $onToggle;
        final /* synthetic */ String $restartNote;
        final /* synthetic */ MutableState<Boolean> $showExplain$delegate;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(RecoveryConsent recoveryConsent, RecoveryCapability recoveryCapability, Map<RecoveryCapability, String> map, String str, RestoreOutcome restoreOutcome, String str2, Function2<? super RecoveryCapability, ? super Boolean, Unit> function2, MutableState<Boolean> mutableState) {
            this.$consent = recoveryConsent;
            this.$busy = recoveryCapability;
            this.$notes = map;
            this.$restartNote = str;
            this.$lastRestore = restoreOutcome;
            this.$autoOnNote = str2;
            this.$onToggle = function2;
            this.$showExplain$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$6$lambda$5(MutableState mutableState) {
            RecoverySectionKt.RecoverySection$lambda$20(mutableState, !RecoverySectionKt.RecoverySection$lambda$19(mutableState));
            return Unit.INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
            int i2;
            int i3;
            String str;
            RestoreOutcome restoreOutcome;
            String str2;
            Composer composer2 = composer;
            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(571267637, i, -1, "com.wangzan101.mika.settings.ui.RecoverySection.<anonymous> (RecoverySection.kt:181)");
            }
            composer2.startReplaceGroup(-767612628);
            EnumEntries<RecoveryCapability> entries = RecoveryCapability.getEntries();
            RecoveryConsent recoveryConsent = this.$consent;
            RecoveryCapability recoveryCapability = this.$busy;
            Map<RecoveryCapability, String> map = this.$notes;
            String str3 = this.$restartNote;
            RestoreOutcome restoreOutcome2 = this.$lastRestore;
            String str4 = this.$autoOnNote;
            Function2<RecoveryCapability, Boolean, Unit> function2 = this.$onToggle;
            int i4 = 0;
            int i5 = 0;
            for (RecoveryCapability recoveryCapability2 : entries) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                RecoveryCapability recoveryCapability3 = recoveryCapability2;
                Function2<RecoveryCapability, Boolean, Unit> function3 = function2;
                String str5 = str4;
                RestoreOutcome restoreOutcome3 = restoreOutcome2;
                String str6 = str3;
                Map<RecoveryCapability, String> map2 = map;
                RecoveryCapability recoveryCapability4 = recoveryCapability;
                RecoveryConsent recoveryConsent2 = recoveryConsent;
                RowsKt.m9161ListRowkE2Emc(RecoverySectionKt.iconOf(recoveryCapability3), RecoveryCopy.INSTANCE.m8612switch(recoveryCapability3).getTitle(), recoveryCapability == recoveryCapability3 ? RecoveryCopy.INSTANCE.getWORKING() : null, i5 == 0 ? 1 : i4, 0L, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-1700151970, true, new RecoverySectionKt$RecoverySection$1$1$1(recoveryConsent.wants(recoveryCapability3), function2, recoveryCapability3, recoveryCapability), composer2, 54), composer, 0, 3072, 8176);
                String str7 = map2.get(recoveryCapability3);
                composer.startReplaceGroup(-767599973);
                if (str7 == null) {
                    i3 = 0;
                    i2 = 6;
                } else {
                    i2 = 6;
                    i3 = 0;
                    RecoverySectionKt.m8613NoteRPmYEkk(str7, MikaTheme.INSTANCE.getColors(composer, 6).getBad(), composer, 0);
                }
                composer.endReplaceGroup();
                composer.startReplaceGroup(-767598282);
                if (recoveryCapability3 == RecoveryCapability.Accessibility) {
                    str = str6;
                    if (str != null) {
                        RecoverySectionKt.m8613NoteRPmYEkk(str, MikaTheme.INSTANCE.getColors(composer, i2).getInk3(), composer, i3);
                    }
                } else {
                    str = str6;
                }
                composer.endReplaceGroup();
                composer.startReplaceGroup(-767594673);
                if (recoveryCapability3 == RecoveryCapability.RestoreAfterReboot) {
                    recoveryConsent = recoveryConsent2;
                    if (recoveryConsent.isApplied(recoveryCapability3)) {
                        restoreOutcome = restoreOutcome3;
                        String strLastRestore = RecoveryCopy.INSTANCE.lastRestore(restoreOutcome);
                        if (strLastRestore != null) {
                            RecoverySectionKt.m8613NoteRPmYEkk(strLastRestore, MikaTheme.INSTANCE.getColors(composer, i2).getWarn(), composer, i3);
                        }
                    } else {
                        restoreOutcome = restoreOutcome3;
                    }
                } else {
                    restoreOutcome = restoreOutcome3;
                    recoveryConsent = recoveryConsent2;
                }
                composer.endReplaceGroup();
                composer.startReplaceGroup(-767588365);
                if (recoveryCapability3 == RecoveryCapability.AutoWirelessDebugging && recoveryConsent.wants(recoveryCapability3)) {
                    str2 = str5;
                    if (str2 != null) {
                        RecoverySectionKt.m8613NoteRPmYEkk(str2, MikaTheme.INSTANCE.getColors(composer, i2).getWarn(), composer, i3);
                    }
                } else {
                    str2 = str5;
                }
                composer.endReplaceGroup();
                str3 = str;
                str4 = str2;
                composer2 = composer;
                recoveryCapability = recoveryCapability4;
                function2 = function3;
                map = map2;
                i4 = i3;
                restoreOutcome2 = restoreOutcome;
                i5 = i6;
            }
            Composer composer3 = composer2;
            composer.endReplaceGroup();
            ImageVector info = MikaIcons.INSTANCE.getInfo();
            String learn = RecoveryCopy.INSTANCE.getLEARN();
            composer3.startReplaceGroup(5004770);
            final MutableState<Boolean> mutableState = this.$showExplain$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.RecoverySectionKt$RecoverySection$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RecoverySectionKt.AnonymousClass1.invoke$lambda$6$lambda$5(mutableState);
                    }
                };
                composer3.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            RowsKt.m9161ListRowkE2Emc(info, learn, null, false, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, ComposableSingletons$RecoverySectionKt.INSTANCE.getLambda$567298612$app_release(), composer, 805306374, 3072, 7676);
            if (RecoverySectionKt.RecoverySection$lambda$19(this.$showExplain$delegate)) {
                Iterator<RecoveryCapability> it = RecoveryCapability.getEntries().iterator();
                while (it.hasNext()) {
                    RecoverySectionKt.m8613NoteRPmYEkk(RecoveryCopy.INSTANCE.m8612switch(it.next()).getExplain(), MikaTheme.INSTANCE.getColors(composer, 6).getInk3(), composer, 0);
                }
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean RecoverySection$lambda$19(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void RecoverySection$lambda$20(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageVector iconOf(RecoveryCapability recoveryCapability) {
        int i = WhenMappings.$EnumSwitchMapping$0[recoveryCapability.ordinal()];
        if (i == 1) {
            return MikaIcons.INSTANCE.getHand();
        }
        if (i == 2) {
            return MikaIcons.INSTANCE.getSun();
        }
        if (i == 3) {
            return MikaIcons.INSTANCE.getWrench();
        }
        if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
        return MikaIcons.INSTANCE.getRefresh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Note-RPmYEkk, reason: not valid java name */
    public static final void m8613NoteRPmYEkk(final String str, final long j, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1664648884);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(j) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 19) != 18 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1664648884, i3, -1, "com.wangzan101.mika.settings.ui.Note (RecoverySection.kt:212)");
            }
            composer2 = composerStartRestartGroup;
            TextKt.m2375Text4IGK_g(str, PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(60), 0.0f, Dp.m6302constructorimpl(16), Dp.m6302constructorimpl(10), 2, null), j, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer2, (i3 & 14) | 48 | ((i3 << 3) & 896), 1572864, 65528);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.RecoverySectionKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RecoverySectionKt.Note_RPmYEkk$lambda$22(str, j, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final RecoveryConsent RecoverySwitches$lambda$1(State<RecoveryConsent> state) {
        return state.getValue();
    }

    private static final BuiltinShellStatus RecoverySwitches$lambda$2(State<? extends BuiltinShellStatus> state) {
        return state.getValue();
    }

    private static final Set<RecoveryCapability> RecoverySwitches$lambda$3(State<? extends Set<? extends RecoveryCapability>> state) {
        return (Set) state.getValue();
    }

    private static final RestoreOutcome RecoverySwitches$lambda$4(State<? extends RestoreOutcome> state) {
        return state.getValue();
    }

    private static final RepairOutcome RecoverySwitches$lambda$5(State<RepairOutcome> state) {
        return state.getValue();
    }

    private static final AutoOnBlock RecoverySwitches$lambda$6(State<? extends AutoOnBlock> state) {
        return state.getValue();
    }
}

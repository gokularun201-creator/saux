package com.wangzan101.mika.chat.ui;

import android.graphics.Bitmap;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnRemeasuredModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSize;
import androidx.profileinstaller.ProfileVerifier;
import com.wangzan101.mika.R;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.ui.theme.MikaType;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: OperationScreenPane.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u001a\u0098\u0001\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\f2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\u0015\b\u0002\u0010\u0011\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\f¢\u0006\u0002\b\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u000f2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u001a\b\u0002\u0010\u0016\u001a\u0014\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00060\u0017H\u0001¢\u0006\u0002\u0010\u0019\"\u001a\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u001a"}, d2 = {"LocalOperationScreenDocked", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "", "getLocalOperationScreenDocked", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "OperationScreenPane", "", "frame", "Landroid/graphics/Bitmap;", "mode", "Lcom/wangzan101/mika/chat/ui/PipMode;", "onConversations", "Lkotlin/Function0;", "onClose", "modifier", "Landroidx/compose/ui/Modifier;", "imageModifier", "controls", "Landroidx/compose/runtime/Composable;", "titleModifier", "statusText", "", "onViewport", "Lkotlin/Function2;", "", "(Landroid/graphics/Bitmap;Lcom/wangzan101/mika/chat/ui/PipMode;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class OperationScreenPaneKt {
    private static final ProvidableCompositionLocal<Boolean> LocalOperationScreenDocked = CompositionLocalKt.staticCompositionLocalOf(new Function0() { // from class: com.wangzan101.mika.chat.ui.OperationScreenPaneKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(OperationScreenPaneKt.LocalOperationScreenDocked$lambda$0());
        }
    });

    /* JADX INFO: compiled from: OperationScreenPane.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PipMode.values().length];
            try {
                iArr[PipMode.Running.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PipMode.NeedsYou.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PipMode.Done.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean LocalOperationScreenDocked$lambda$0() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OperationScreenPane$lambda$8(Bitmap bitmap, PipMode pipMode, Function0 function0, Function0 function1, Modifier modifier, Modifier modifier2, Function2 function2, Modifier modifier3, String str, Function2 function3, int i, int i2, Composer composer, int i3) {
        OperationScreenPane(bitmap, pipMode, function0, function1, modifier, modifier2, function2, modifier3, str, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final ProvidableCompositionLocal<Boolean> getLocalOperationScreenDocked() {
        return LocalOperationScreenDocked;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x012a  */
    /* JADX WARN: Code duplicated, block: B:102:0x0130  */
    /* JADX WARN: Code duplicated, block: B:103:0x0133  */
    /* JADX WARN: Code duplicated, block: B:107:0x0141  */
    /* JADX WARN: Code duplicated, block: B:111:0x0158 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:112:0x015a  */
    /* JADX WARN: Code duplicated, block: B:113:0x0160  */
    /* JADX WARN: Code duplicated, block: B:115:0x0164  */
    /* JADX WARN: Code duplicated, block: B:116:0x016a  */
    /* JADX WARN: Code duplicated, block: B:119:0x016f  */
    /* JADX WARN: Code duplicated, block: B:121:0x0172  */
    /* JADX WARN: Code duplicated, block: B:122:0x0179  */
    /* JADX WARN: Code duplicated, block: B:124:0x017d  */
    /* JADX WARN: Code duplicated, block: B:125:0x017f  */
    /* JADX WARN: Code duplicated, block: B:127:0x0183  */
    /* JADX WARN: Code duplicated, block: B:129:0x0195  */
    /* JADX WARN: Code duplicated, block: B:133:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:136:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:138:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:140:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:141:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:143:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:144:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:147:0x0248  */
    /* JADX WARN: Code duplicated, block: B:150:0x0254  */
    /* JADX WARN: Code duplicated, block: B:151:0x0258  */
    /* JADX WARN: Code duplicated, block: B:154:0x027d  */
    /* JADX WARN: Code duplicated, block: B:156:0x028b  */
    /* JADX WARN: Code duplicated, block: B:159:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:160:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:163:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:164:0x02de  */
    /* JADX WARN: Code duplicated, block: B:167:0x035b  */
    /* JADX WARN: Code duplicated, block: B:168:0x035d  */
    /* JADX WARN: Code duplicated, block: B:171:0x0364  */
    /* JADX WARN: Code duplicated, block: B:175:0x0370  */
    /* JADX WARN: Code duplicated, block: B:178:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:181:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:182:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:185:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:187:0x0409  */
    /* JADX WARN: Code duplicated, block: B:190:0x042e  */
    /* JADX WARN: Code duplicated, block: B:192:0x0444  */
    /* JADX WARN: Code duplicated, block: B:194:0x044c  */
    /* JADX WARN: Code duplicated, block: B:196:0x0498  */
    /* JADX WARN: Code duplicated, block: B:200:0x04f7  */
    /* JADX WARN: Code duplicated, block: B:203:0x051c  */
    /* JADX WARN: Code duplicated, block: B:207:0x052b  */
    /* JADX WARN: Code duplicated, block: B:209:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:87:0x0101  */
    /* JADX WARN: Code duplicated, block: B:88:0x0106  */
    /* JADX WARN: Code duplicated, block: B:90:0x010c  */
    /* JADX WARN: Code duplicated, block: B:92:0x0112  */
    /* JADX WARN: Code duplicated, block: B:93:0x0115  */
    /* JADX WARN: Code duplicated, block: B:97:0x011f  */
    /* JADX WARN: Code duplicated, block: B:98:0x0124  */
    public static final void OperationScreenPane(final Bitmap bitmap, final PipMode mode, final Function0<Unit> onConversations, final Function0<Unit> onClose, Modifier modifier, Modifier modifier2, Function2<? super Composer, ? super Integer, Unit> function2, Modifier modifier3, String str, Function2<? super Integer, ? super Integer, Unit> function3, Composer composer, final int i, final int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        Function2<? super Composer, ? super Integer, Unit> function4;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        Function2<? super Integer, ? super Integer, Unit> function5;
        int i13;
        Modifier modifier4;
        Modifier modifier5;
        Modifier modifier6;
        String str2;
        MikaColors colors;
        int i14;
        int i15;
        Function2<? super Integer, ? super Integer, Unit> function6;
        int currentCompositeKeyHash;
        Function0<ComposeUiNode> constructor;
        Modifier modifier7;
        Composer composerM3335constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        String strStringResource;
        long ok;
        int i16;
        Modifier modifier8;
        boolean z;
        Object objRememberedValue;
        final Function2<? super Integer, ? super Integer, Unit> function7;
        int currentCompositeKeyHash2;
        Function0<ComposeUiNode> constructor2;
        Composer composerM3335constructorimpl2;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2;
        Modifier modifier9;
        Composer composer2;
        Composer composer3;
        final Function2<? super Composer, ? super Integer, Unit> function8;
        final String str3;
        final Modifier modifier10;
        final Modifier modifier11;
        final Function2<? super Integer, ? super Integer, Unit> function9;
        boolean zChanged;
        Object objRememberedValue2;
        Object objRememberedValue3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(onConversations, "onConversations");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1625230555);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(bitmap) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(mode.ordinal()) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onConversations) ? 256 : 128;
        }
        if ((i2 & 8) != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onClose) ? 2048 : 1024;
        }
        int i17 = i2 & 16;
        if (i17 == 0) {
            if ((i & CpioConstants.C_ISBLK) == 0) {
                i3 |= composerStartRestartGroup.changed(modifier) ? 16384 : 8192;
            }
            i4 = i2 & 32;
            if (i4 != 0) {
                if ((196608 & i) == 0) {
                    if (composerStartRestartGroup.changed(modifier2)) {
                        i5 = 131072;
                    } else {
                        i5 = 65536;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 64;
                if (i6 != 0) {
                    i3 |= 1572864;
                    function4 = function2;
                } else {
                    function4 = function2;
                    if ((i & 1572864) == 0) {
                        if (composerStartRestartGroup.changedInstance(function4)) {
                            i7 = 1048576;
                        } else {
                            i7 = 524288;
                        }
                        i3 |= i7;
                    }
                }
                i8 = i2 & 128;
                if (i8 != 0) {
                    i3 |= 12582912;
                } else if ((i & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(modifier3)) {
                        i9 = 8388608;
                    } else {
                        i9 = 4194304;
                    }
                    i3 |= i9;
                }
                i10 = i2 & 256;
                if (i10 != 0) {
                    i3 |= 100663296;
                } else if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(str)) {
                        i11 = 67108864;
                    } else {
                        i11 = 33554432;
                    }
                    i3 |= i11;
                }
                i12 = i2 & 512;
                if (i12 != 0) {
                    i3 |= LZMA2Options.DICT_SIZE_MAX;
                    function5 = function3;
                } else {
                    function5 = function3;
                    if ((i & LZMA2Options.DICT_SIZE_MAX) == 0) {
                        if (composerStartRestartGroup.changedInstance(function5)) {
                            i13 = 536870912;
                        } else {
                            i13 = 268435456;
                        }
                        i3 |= i13;
                    }
                }
                if ((i3 & 306783379) == 306783378 || !composerStartRestartGroup.getSkipping()) {
                    if (i17 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier;
                    }
                    if (i4 != 0) {
                        modifier5 = Modifier.INSTANCE;
                    } else {
                        modifier5 = modifier2;
                    }
                    if (i6 != 0) {
                        function4 = null;
                    }
                    if (i8 != 0) {
                        modifier6 = Modifier.INSTANCE;
                    } else {
                        modifier6 = modifier3;
                    }
                    if (i10 != 0) {
                        str2 = null;
                    } else {
                        str2 = str;
                    }
                    if (i12 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = new Function2() { // from class: com.wangzan101.mika.chat.ui.OperationScreenPaneKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return OperationScreenPaneKt.OperationScreenPane$lambda$2$lambda$1(((Integer) obj).intValue(), ((Integer) obj2).intValue());
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function5 = (Function2) objRememberedValue3;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1625230555, i3, -1, "com.wangzan101.mika.chat.ui.OperationScreenPane (OperationScreenPane.kt:35)");
                    }
                    colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    i14 = WhenMappings.$EnumSwitchMapping$0[mode.ordinal()];
                    if (i14 == 1) {
                        i15 = R.string.task_running;
                    } else if (i14 == 2) {
                        i15 = R.string.screens_needs_you;
                    } else {
                        if (i14 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        i15 = R.string.task_done;
                    }
                    Modifier modifierTestTag = TestTagKt.testTag(WindowInsetsPadding_androidKt.imePadding(BackgroundKt.m238backgroundbw27NRU$default(SizeKt.fillMaxSize$default(modifier4, 0.0f, 1, null), colors.getBg(), null, 2, null)), "operation-screen-pane");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    function6 = function5;
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    modifier7 = modifier5;
                    Modifier modifier12 = modifier4;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    String strStringResource2 = StringResources_androidKt.stringResource(R.string.pip_screen, composerStartRestartGroup, 0);
                    ImageVector menu = MikaIcons.INSTANCE.getMenu();
                    String strStringResource3 = StringResources_androidKt.stringResource(R.string.chat_menu, composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceGroup(-1648710305);
                    if (str2 == null) {
                        strStringResource = StringResources_androidKt.stringResource(i15, composerStartRestartGroup, 0);
                    } else {
                        strStringResource = str2;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    if (mode == PipMode.NeedsYou) {
                        ok = colors.getWarn();
                    } else {
                        ok = colors.getOk();
                    }
                    i16 = i3;
                    modifier8 = modifier12;
                    Function2<? super Composer, ? super Integer, Unit> function10 = function4;
                    ControlsKt.m9138TopBar6oU6zVQ(strStringResource2, menu, onConversations, strStringResource3, false, ComposableLambdaKt.rememberComposableLambda(-2029619117, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.OperationScreenPaneKt$OperationScreenPane$2$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer4, Integer num) {
                            invoke(rowScope, composer4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(RowScope TopBar, Composer composer4, int i18) {
                            Intrinsics.checkNotNullParameter(TopBar, "$this$TopBar");
                            if ((i18 & 17) == 16 && composer4.getSkipping()) {
                                composer4.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-2029619117, i18, -1, "com.wangzan101.mika.chat.ui.OperationScreenPane.<anonymous>.<anonymous> (OperationScreenPane.kt:50)");
                            }
                            ControlsKt.BarIconButton(MikaIcons.INSTANCE.getEyeOff(), StringResources_androidKt.stringResource(R.string.screens_hide_preview, composer4, 0), onClose, false, false, false, composer4, 6, 56);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), strStringResource, ok, 0L, modifier6, composerStartRestartGroup, (i3 & 896) | 196656 | ((i3 << 6) & 1879048192), 272);
                    Modifier modifierM683padding3ABfNKs = PaddingKt.m683padding3ABfNKs(SizeKt.fillMaxSize$default(ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null), Dp.m6302constructorimpl(4));
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    if ((i16 & 1879048192) == 536870912) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        function7 = function6;
                        objRememberedValue = new Function1() { // from class: com.wangzan101.mika.chat.ui.OperationScreenPaneKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return OperationScreenPaneKt.OperationScreenPane$lambda$7$lambda$4$lambda$3(function7, (IntSize) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        function7 = function6;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    Modifier modifierTestTag2 = TestTagKt.testTag(OnRemeasuredModifierKt.onSizeChanged(modifierM683padding3ABfNKs, (Function1) objRememberedValue), "operation-screen-viewport");
                    Alignment center = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag2);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor2);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                    Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    if (bitmap != null) {
                        composerStartRestartGroup.startReplaceGroup(1477643975);
                        composerStartRestartGroup.startReplaceGroup(5004770);
                        zChanged = composerStartRestartGroup.changed(bitmap);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = AndroidImageBitmap_androidKt.asImageBitmap(bitmap);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        modifier9 = modifier7;
                        ImageKt.m294Image5hnEew((ImageBitmap) objRememberedValue2, StringResources_androidKt.stringResource(R.string.pip_screen, composerStartRestartGroup, 0), TestTagKt.testTag(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null).then(modifier7), "operation-screen-frame"), null, ContentScale.INSTANCE.getFit(), 0.0f, null, 0, composerStartRestartGroup, CpioConstants.C_ISBLK, 232);
                        composerStartRestartGroup.endReplaceGroup();
                        composer2 = composerStartRestartGroup;
                    } else {
                        modifier9 = modifier7;
                        composerStartRestartGroup.startReplaceGroup(1477924711);
                        composer2 = composerStartRestartGroup;
                        TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.screens_waiting, composerStartRestartGroup, 0), (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer2, 0, 1572864, 65530);
                        composer2.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer3 = composer2;
                    composer3.startReplaceGroup(-1648679133);
                    function8 = function10;
                    if (function8 != null) {
                        function8.invoke(composer3, Integer.valueOf((i16 >> 18) & 14));
                        Unit unit = Unit.INSTANCE;
                    }
                    composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    str3 = str2;
                    modifier10 = modifier9;
                    modifier11 = modifier6;
                    function9 = function7;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    modifier8 = modifier;
                    modifier10 = modifier2;
                    modifier11 = modifier3;
                    str3 = str;
                    function8 = function4;
                    function9 = function5;
                    composer3 = composerStartRestartGroup;
                }
                scopeUpdateScopeEndRestartGroup = composer3.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final Modifier modifier13 = modifier8;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.chat.ui.OperationScreenPaneKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return OperationScreenPaneKt.OperationScreenPane$lambda$8(bitmap, mode, onConversations, onClose, modifier13, modifier10, function8, modifier11, str3, function9, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            i6 = i2 & 64;
            if (i6 != 0) {
                i3 |= 1572864;
                function4 = function2;
            } else {
                function4 = function2;
                if ((i & 1572864) == 0) {
                    if (composerStartRestartGroup.changedInstance(function4)) {
                        i7 = 1048576;
                    } else {
                        i7 = 524288;
                    }
                    i3 |= i7;
                }
            }
            i8 = i2 & 128;
            if (i8 != 0) {
                i3 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (composerStartRestartGroup.changed(modifier3)) {
                    i9 = 8388608;
                } else {
                    i9 = 4194304;
                }
                i3 |= i9;
            }
            i10 = i2 & 256;
            if (i10 != 0) {
                i3 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (composerStartRestartGroup.changed(str)) {
                    i11 = 67108864;
                } else {
                    i11 = 33554432;
                }
                i3 |= i11;
            }
            i12 = i2 & 512;
            if (i12 != 0) {
                i3 |= LZMA2Options.DICT_SIZE_MAX;
                function5 = function3;
            } else {
                function5 = function3;
                if ((i & LZMA2Options.DICT_SIZE_MAX) == 0) {
                    if (composerStartRestartGroup.changedInstance(function5)) {
                        i13 = 536870912;
                    } else {
                        i13 = 268435456;
                    }
                    i3 |= i13;
                }
            }
            if ((i3 & 306783379) == 306783378) {
                if (i17 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier;
                }
                if (i4 != 0) {
                    modifier5 = Modifier.INSTANCE;
                } else {
                    modifier5 = modifier2;
                }
                if (i6 != 0) {
                    function4 = null;
                }
                if (i8 != 0) {
                    modifier6 = Modifier.INSTANCE;
                } else {
                    modifier6 = modifier3;
                }
                if (i10 != 0) {
                    str2 = null;
                } else {
                    str2 = str;
                }
                if (i12 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = new Function2() { // from class: com.wangzan101.mika.chat.ui.OperationScreenPaneKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return OperationScreenPaneKt.OperationScreenPane$lambda$2$lambda$1(((Integer) obj).intValue(), ((Integer) obj2).intValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function5 = (Function2) objRememberedValue3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1625230555, i3, -1, "com.wangzan101.mika.chat.ui.OperationScreenPane (OperationScreenPane.kt:35)");
                }
                colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                i14 = WhenMappings.$EnumSwitchMapping$0[mode.ordinal()];
                if (i14 == 1) {
                    i15 = R.string.task_running;
                } else if (i14 == 2) {
                    i15 = R.string.screens_needs_you;
                } else {
                    if (i14 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i15 = R.string.task_done;
                }
                Modifier modifierTestTag3 = TestTagKt.testTag(WindowInsetsPadding_androidKt.imePadding(BackgroundKt.m238backgroundbw27NRU$default(SizeKt.fillMaxSize$default(modifier4, 0.0f, 1, null), colors.getBg(), null, 2, null)), "operation-screen-pane");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                function6 = function5;
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag3);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                modifier7 = modifier5;
                Modifier modifier14 = modifier4;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl.getInserting()) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                String strStringResource4 = StringResources_androidKt.stringResource(R.string.pip_screen, composerStartRestartGroup, 0);
                ImageVector menu2 = MikaIcons.INSTANCE.getMenu();
                String strStringResource5 = StringResources_androidKt.stringResource(R.string.chat_menu, composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceGroup(-1648710305);
                if (str2 == null) {
                    strStringResource = StringResources_androidKt.stringResource(i15, composerStartRestartGroup, 0);
                } else {
                    strStringResource = str2;
                }
                composerStartRestartGroup.endReplaceGroup();
                if (mode == PipMode.NeedsYou) {
                    ok = colors.getWarn();
                } else {
                    ok = colors.getOk();
                }
                i16 = i3;
                modifier8 = modifier14;
                Function2<? super Composer, ? super Integer, Unit> function11 = function4;
                ControlsKt.m9138TopBar6oU6zVQ(strStringResource4, menu2, onConversations, strStringResource5, false, ComposableLambdaKt.rememberComposableLambda(-2029619117, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.OperationScreenPaneKt$OperationScreenPane$2$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer4, Integer num) {
                        invoke(rowScope, composer4, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope TopBar, Composer composer4, int i18) {
                        Intrinsics.checkNotNullParameter(TopBar, "$this$TopBar");
                        if ((i18 & 17) == 16 && composer4.getSkipping()) {
                            composer4.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-2029619117, i18, -1, "com.wangzan101.mika.chat.ui.OperationScreenPane.<anonymous>.<anonymous> (OperationScreenPane.kt:50)");
                        }
                        ControlsKt.BarIconButton(MikaIcons.INSTANCE.getEyeOff(), StringResources_androidKt.stringResource(R.string.screens_hide_preview, composer4, 0), onClose, false, false, false, composer4, 6, 56);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), strStringResource, ok, 0L, modifier6, composerStartRestartGroup, (i3 & 896) | 196656 | ((i3 << 6) & 1879048192), 272);
                Modifier modifierM683padding3ABfNKs2 = PaddingKt.m683padding3ABfNKs(SizeKt.fillMaxSize$default(ColumnScope.weight$default(columnScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null), Dp.m6302constructorimpl(4));
                composerStartRestartGroup.startReplaceGroup(5004770);
                if ((i16 & 1879048192) == 536870912) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (z) {
                    function7 = function6;
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.chat.ui.OperationScreenPaneKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return OperationScreenPaneKt.OperationScreenPane$lambda$7$lambda$4$lambda$3(function7, (IntSize) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    function7 = function6;
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.chat.ui.OperationScreenPaneKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return OperationScreenPaneKt.OperationScreenPane$lambda$7$lambda$4$lambda$3(function7, (IntSize) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierTestTag4 = TestTagKt.testTag(OnRemeasuredModifierKt.onSizeChanged(modifierM683padding3ABfNKs2, (Function1) objRememberedValue), "operation-screen-viewport");
                Alignment center2 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center2, false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag4);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor2);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl2.getInserting()) {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                } else {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                if (bitmap != null) {
                    composerStartRestartGroup.startReplaceGroup(1477643975);
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    zChanged = composerStartRestartGroup.changed(bitmap);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue2 = AndroidImageBitmap_androidKt.asImageBitmap(bitmap);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = AndroidImageBitmap_androidKt.asImageBitmap(bitmap);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    modifier9 = modifier7;
                    ImageKt.m294Image5hnEew((ImageBitmap) objRememberedValue2, StringResources_androidKt.stringResource(R.string.pip_screen, composerStartRestartGroup, 0), TestTagKt.testTag(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null).then(modifier7), "operation-screen-frame"), null, ContentScale.INSTANCE.getFit(), 0.0f, null, 0, composerStartRestartGroup, CpioConstants.C_ISBLK, 232);
                    composerStartRestartGroup.endReplaceGroup();
                    composer2 = composerStartRestartGroup;
                } else {
                    modifier9 = modifier7;
                    composerStartRestartGroup.startReplaceGroup(1477924711);
                    composer2 = composerStartRestartGroup;
                    TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.screens_waiting, composerStartRestartGroup, 0), (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer2, 0, 1572864, 65530);
                    composer2.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer3 = composer2;
                composer3.startReplaceGroup(-1648679133);
                function8 = function11;
                if (function8 != null) {
                    function8.invoke(composer3, Integer.valueOf((i16 >> 18) & 14));
                    Unit unit2 = Unit.INSTANCE;
                }
                composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                str3 = str2;
                modifier10 = modifier9;
                modifier11 = modifier6;
                function9 = function7;
            } else {
                if (i17 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier;
                }
                if (i4 != 0) {
                    modifier5 = Modifier.INSTANCE;
                } else {
                    modifier5 = modifier2;
                }
                if (i6 != 0) {
                    function4 = null;
                }
                if (i8 != 0) {
                    modifier6 = Modifier.INSTANCE;
                } else {
                    modifier6 = modifier3;
                }
                if (i10 != 0) {
                    str2 = null;
                } else {
                    str2 = str;
                }
                if (i12 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = new Function2() { // from class: com.wangzan101.mika.chat.ui.OperationScreenPaneKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return OperationScreenPaneKt.OperationScreenPane$lambda$2$lambda$1(((Integer) obj).intValue(), ((Integer) obj2).intValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function5 = (Function2) objRememberedValue3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1625230555, i3, -1, "com.wangzan101.mika.chat.ui.OperationScreenPane (OperationScreenPane.kt:35)");
                }
                colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                i14 = WhenMappings.$EnumSwitchMapping$0[mode.ordinal()];
                if (i14 == 1) {
                    i15 = R.string.task_running;
                } else if (i14 == 2) {
                    i15 = R.string.screens_needs_you;
                } else {
                    if (i14 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i15 = R.string.task_done;
                }
                Modifier modifierTestTag5 = TestTagKt.testTag(WindowInsetsPadding_androidKt.imePadding(BackgroundKt.m238backgroundbw27NRU$default(SizeKt.fillMaxSize$default(modifier4, 0.0f, 1, null), colors.getBg(), null, 2, null)), "operation-screen-pane");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                function6 = function5;
                MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag5);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                modifier7 = modifier5;
                Modifier modifier15 = modifier4;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl.getInserting()) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                String strStringResource6 = StringResources_androidKt.stringResource(R.string.pip_screen, composerStartRestartGroup, 0);
                ImageVector menu3 = MikaIcons.INSTANCE.getMenu();
                String strStringResource7 = StringResources_androidKt.stringResource(R.string.chat_menu, composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceGroup(-1648710305);
                if (str2 == null) {
                    strStringResource = StringResources_androidKt.stringResource(i15, composerStartRestartGroup, 0);
                } else {
                    strStringResource = str2;
                }
                composerStartRestartGroup.endReplaceGroup();
                if (mode == PipMode.NeedsYou) {
                    ok = colors.getWarn();
                } else {
                    ok = colors.getOk();
                }
                i16 = i3;
                modifier8 = modifier15;
                Function2<? super Composer, ? super Integer, Unit> function12 = function4;
                ControlsKt.m9138TopBar6oU6zVQ(strStringResource6, menu3, onConversations, strStringResource7, false, ComposableLambdaKt.rememberComposableLambda(-2029619117, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.OperationScreenPaneKt$OperationScreenPane$2$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer4, Integer num) {
                        invoke(rowScope, composer4, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope TopBar, Composer composer4, int i18) {
                        Intrinsics.checkNotNullParameter(TopBar, "$this$TopBar");
                        if ((i18 & 17) == 16 && composer4.getSkipping()) {
                            composer4.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-2029619117, i18, -1, "com.wangzan101.mika.chat.ui.OperationScreenPane.<anonymous>.<anonymous> (OperationScreenPane.kt:50)");
                        }
                        ControlsKt.BarIconButton(MikaIcons.INSTANCE.getEyeOff(), StringResources_androidKt.stringResource(R.string.screens_hide_preview, composer4, 0), onClose, false, false, false, composer4, 6, 56);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), strStringResource, ok, 0L, modifier6, composerStartRestartGroup, (i3 & 896) | 196656 | ((i3 << 6) & 1879048192), 272);
                Modifier modifierM683padding3ABfNKs3 = PaddingKt.m683padding3ABfNKs(SizeKt.fillMaxSize$default(ColumnScope.weight$default(columnScopeInstance3, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null), Dp.m6302constructorimpl(4));
                composerStartRestartGroup.startReplaceGroup(5004770);
                if ((i16 & 1879048192) == 536870912) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (z) {
                    function7 = function6;
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.chat.ui.OperationScreenPaneKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return OperationScreenPaneKt.OperationScreenPane$lambda$7$lambda$4$lambda$3(function7, (IntSize) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    function7 = function6;
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.chat.ui.OperationScreenPaneKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return OperationScreenPaneKt.OperationScreenPane$lambda$7$lambda$4$lambda$3(function7, (IntSize) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierTestTag6 = TestTagKt.testTag(OnRemeasuredModifierKt.onSizeChanged(modifierM683padding3ABfNKs3, (Function1) objRememberedValue), "operation-screen-viewport");
                Alignment center3 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(center3, false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap6 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag6);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor2);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl2.getInserting()) {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                } else {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                if (bitmap != null) {
                    composerStartRestartGroup.startReplaceGroup(1477643975);
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    zChanged = composerStartRestartGroup.changed(bitmap);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue2 = AndroidImageBitmap_androidKt.asImageBitmap(bitmap);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = AndroidImageBitmap_androidKt.asImageBitmap(bitmap);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    modifier9 = modifier7;
                    ImageKt.m294Image5hnEew((ImageBitmap) objRememberedValue2, StringResources_androidKt.stringResource(R.string.pip_screen, composerStartRestartGroup, 0), TestTagKt.testTag(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null).then(modifier7), "operation-screen-frame"), null, ContentScale.INSTANCE.getFit(), 0.0f, null, 0, composerStartRestartGroup, CpioConstants.C_ISBLK, 232);
                    composerStartRestartGroup.endReplaceGroup();
                    composer2 = composerStartRestartGroup;
                } else {
                    modifier9 = modifier7;
                    composerStartRestartGroup.startReplaceGroup(1477924711);
                    composer2 = composerStartRestartGroup;
                    TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.screens_waiting, composerStartRestartGroup, 0), (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer2, 0, 1572864, 65530);
                    composer2.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer3 = composer2;
                composer3.startReplaceGroup(-1648679133);
                function8 = function12;
                if (function8 != null) {
                    function8.invoke(composer3, Integer.valueOf((i16 >> 18) & 14));
                    Unit unit3 = Unit.INSTANCE;
                }
                composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                str3 = str2;
                modifier10 = modifier9;
                modifier11 = modifier6;
                function9 = function7;
            }
            scopeUpdateScopeEndRestartGroup = composer3.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final Modifier modifier16 = modifier8;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.chat.ui.OperationScreenPaneKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return OperationScreenPaneKt.OperationScreenPane$lambda$8(bitmap, mode, onConversations, onClose, modifier16, modifier10, function8, modifier11, str3, function9, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= CpioConstants.C_ISBLK;
        i4 = i2 & 32;
        if (i4 != 0) {
            if ((196608 & i) == 0) {
                if (composerStartRestartGroup.changed(modifier2)) {
                    i5 = 131072;
                } else {
                    i5 = 65536;
                }
                i3 |= i5;
            }
            i6 = i2 & 64;
            if (i6 != 0) {
                i3 |= 1572864;
                function4 = function2;
            } else {
                function4 = function2;
                if ((i & 1572864) == 0) {
                    if (composerStartRestartGroup.changedInstance(function4)) {
                        i7 = 1048576;
                    } else {
                        i7 = 524288;
                    }
                    i3 |= i7;
                }
            }
            i8 = i2 & 128;
            if (i8 != 0) {
                i3 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (composerStartRestartGroup.changed(modifier3)) {
                    i9 = 8388608;
                } else {
                    i9 = 4194304;
                }
                i3 |= i9;
            }
            i10 = i2 & 256;
            if (i10 != 0) {
                i3 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (composerStartRestartGroup.changed(str)) {
                    i11 = 67108864;
                } else {
                    i11 = 33554432;
                }
                i3 |= i11;
            }
            i12 = i2 & 512;
            if (i12 != 0) {
                i3 |= LZMA2Options.DICT_SIZE_MAX;
                function5 = function3;
            } else {
                function5 = function3;
                if ((i & LZMA2Options.DICT_SIZE_MAX) == 0) {
                    if (composerStartRestartGroup.changedInstance(function5)) {
                        i13 = 536870912;
                    } else {
                        i13 = 268435456;
                    }
                    i3 |= i13;
                }
            }
            if ((i3 & 306783379) == 306783378) {
                if (i17 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier;
                }
                if (i4 != 0) {
                    modifier5 = Modifier.INSTANCE;
                } else {
                    modifier5 = modifier2;
                }
                if (i6 != 0) {
                    function4 = null;
                }
                if (i8 != 0) {
                    modifier6 = Modifier.INSTANCE;
                } else {
                    modifier6 = modifier3;
                }
                if (i10 != 0) {
                    str2 = null;
                } else {
                    str2 = str;
                }
                if (i12 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = new Function2() { // from class: com.wangzan101.mika.chat.ui.OperationScreenPaneKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return OperationScreenPaneKt.OperationScreenPane$lambda$2$lambda$1(((Integer) obj).intValue(), ((Integer) obj2).intValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function5 = (Function2) objRememberedValue3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1625230555, i3, -1, "com.wangzan101.mika.chat.ui.OperationScreenPane (OperationScreenPane.kt:35)");
                }
                colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                i14 = WhenMappings.$EnumSwitchMapping$0[mode.ordinal()];
                if (i14 == 1) {
                    i15 = R.string.task_running;
                } else if (i14 == 2) {
                    i15 = R.string.screens_needs_you;
                } else {
                    if (i14 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i15 = R.string.task_done;
                }
                Modifier modifierTestTag7 = TestTagKt.testTag(WindowInsetsPadding_androidKt.imePadding(BackgroundKt.m238backgroundbw27NRU$default(SizeKt.fillMaxSize$default(modifier4, 0.0f, 1, null), colors.getBg(), null, 2, null)), "operation-screen-pane");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                function6 = function5;
                MeasurePolicy measurePolicyColumnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap7 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag7);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                modifier7 = modifier5;
                Modifier modifier17 = modifier4;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl.getInserting()) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
                String strStringResource8 = StringResources_androidKt.stringResource(R.string.pip_screen, composerStartRestartGroup, 0);
                ImageVector menu4 = MikaIcons.INSTANCE.getMenu();
                String strStringResource9 = StringResources_androidKt.stringResource(R.string.chat_menu, composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceGroup(-1648710305);
                if (str2 == null) {
                    strStringResource = StringResources_androidKt.stringResource(i15, composerStartRestartGroup, 0);
                } else {
                    strStringResource = str2;
                }
                composerStartRestartGroup.endReplaceGroup();
                if (mode == PipMode.NeedsYou) {
                    ok = colors.getWarn();
                } else {
                    ok = colors.getOk();
                }
                i16 = i3;
                modifier8 = modifier17;
                Function2<? super Composer, ? super Integer, Unit> function13 = function4;
                ControlsKt.m9138TopBar6oU6zVQ(strStringResource8, menu4, onConversations, strStringResource9, false, ComposableLambdaKt.rememberComposableLambda(-2029619117, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.OperationScreenPaneKt$OperationScreenPane$2$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer4, Integer num) {
                        invoke(rowScope, composer4, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope TopBar, Composer composer4, int i18) {
                        Intrinsics.checkNotNullParameter(TopBar, "$this$TopBar");
                        if ((i18 & 17) == 16 && composer4.getSkipping()) {
                            composer4.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-2029619117, i18, -1, "com.wangzan101.mika.chat.ui.OperationScreenPane.<anonymous>.<anonymous> (OperationScreenPane.kt:50)");
                        }
                        ControlsKt.BarIconButton(MikaIcons.INSTANCE.getEyeOff(), StringResources_androidKt.stringResource(R.string.screens_hide_preview, composer4, 0), onClose, false, false, false, composer4, 6, 56);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), strStringResource, ok, 0L, modifier6, composerStartRestartGroup, (i3 & 896) | 196656 | ((i3 << 6) & 1879048192), 272);
                Modifier modifierM683padding3ABfNKs4 = PaddingKt.m683padding3ABfNKs(SizeKt.fillMaxSize$default(ColumnScope.weight$default(columnScopeInstance4, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null), Dp.m6302constructorimpl(4));
                composerStartRestartGroup.startReplaceGroup(5004770);
                if ((i16 & 1879048192) == 536870912) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (z) {
                    function7 = function6;
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.chat.ui.OperationScreenPaneKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return OperationScreenPaneKt.OperationScreenPane$lambda$7$lambda$4$lambda$3(function7, (IntSize) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    function7 = function6;
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.chat.ui.OperationScreenPaneKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return OperationScreenPaneKt.OperationScreenPane$lambda$7$lambda$4$lambda$3(function7, (IntSize) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierTestTag8 = TestTagKt.testTag(OnRemeasuredModifierKt.onSizeChanged(modifierM683padding3ABfNKs4, (Function1) objRememberedValue), "operation-screen-viewport");
                Alignment center4 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(center4, false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap8 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag8);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor2);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl2.getInserting()) {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                } else {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier8, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
                if (bitmap != null) {
                    composerStartRestartGroup.startReplaceGroup(1477643975);
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    zChanged = composerStartRestartGroup.changed(bitmap);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue2 = AndroidImageBitmap_androidKt.asImageBitmap(bitmap);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = AndroidImageBitmap_androidKt.asImageBitmap(bitmap);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    modifier9 = modifier7;
                    ImageKt.m294Image5hnEew((ImageBitmap) objRememberedValue2, StringResources_androidKt.stringResource(R.string.pip_screen, composerStartRestartGroup, 0), TestTagKt.testTag(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null).then(modifier7), "operation-screen-frame"), null, ContentScale.INSTANCE.getFit(), 0.0f, null, 0, composerStartRestartGroup, CpioConstants.C_ISBLK, 232);
                    composerStartRestartGroup.endReplaceGroup();
                    composer2 = composerStartRestartGroup;
                } else {
                    modifier9 = modifier7;
                    composerStartRestartGroup.startReplaceGroup(1477924711);
                    composer2 = composerStartRestartGroup;
                    TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.screens_waiting, composerStartRestartGroup, 0), (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer2, 0, 1572864, 65530);
                    composer2.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer3 = composer2;
                composer3.startReplaceGroup(-1648679133);
                function8 = function13;
                if (function8 != null) {
                    function8.invoke(composer3, Integer.valueOf((i16 >> 18) & 14));
                    Unit unit4 = Unit.INSTANCE;
                }
                composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                str3 = str2;
                modifier10 = modifier9;
                modifier11 = modifier6;
                function9 = function7;
            } else {
                if (i17 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier;
                }
                if (i4 != 0) {
                    modifier5 = Modifier.INSTANCE;
                } else {
                    modifier5 = modifier2;
                }
                if (i6 != 0) {
                    function4 = null;
                }
                if (i8 != 0) {
                    modifier6 = Modifier.INSTANCE;
                } else {
                    modifier6 = modifier3;
                }
                if (i10 != 0) {
                    str2 = null;
                } else {
                    str2 = str;
                }
                if (i12 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = new Function2() { // from class: com.wangzan101.mika.chat.ui.OperationScreenPaneKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return OperationScreenPaneKt.OperationScreenPane$lambda$2$lambda$1(((Integer) obj).intValue(), ((Integer) obj2).intValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function5 = (Function2) objRememberedValue3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1625230555, i3, -1, "com.wangzan101.mika.chat.ui.OperationScreenPane (OperationScreenPane.kt:35)");
                }
                colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                i14 = WhenMappings.$EnumSwitchMapping$0[mode.ordinal()];
                if (i14 == 1) {
                    i15 = R.string.task_running;
                } else if (i14 == 2) {
                    i15 = R.string.screens_needs_you;
                } else {
                    if (i14 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i15 = R.string.task_done;
                }
                Modifier modifierTestTag9 = TestTagKt.testTag(WindowInsetsPadding_androidKt.imePadding(BackgroundKt.m238backgroundbw27NRU$default(SizeKt.fillMaxSize$default(modifier4, 0.0f, 1, null), colors.getBg(), null, 2, null)), "operation-screen-pane");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                function6 = function5;
                MeasurePolicy measurePolicyColumnMeasurePolicy5 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap9 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier9 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag9);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                modifier7 = modifier5;
                Modifier modifier18 = modifier4;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl.getInserting()) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier9, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance5 = ColumnScopeInstance.INSTANCE;
                String strStringResource10 = StringResources_androidKt.stringResource(R.string.pip_screen, composerStartRestartGroup, 0);
                ImageVector menu5 = MikaIcons.INSTANCE.getMenu();
                String strStringResource11 = StringResources_androidKt.stringResource(R.string.chat_menu, composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceGroup(-1648710305);
                if (str2 == null) {
                    strStringResource = StringResources_androidKt.stringResource(i15, composerStartRestartGroup, 0);
                } else {
                    strStringResource = str2;
                }
                composerStartRestartGroup.endReplaceGroup();
                if (mode == PipMode.NeedsYou) {
                    ok = colors.getWarn();
                } else {
                    ok = colors.getOk();
                }
                i16 = i3;
                modifier8 = modifier18;
                Function2<? super Composer, ? super Integer, Unit> function14 = function4;
                ControlsKt.m9138TopBar6oU6zVQ(strStringResource10, menu5, onConversations, strStringResource11, false, ComposableLambdaKt.rememberComposableLambda(-2029619117, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.OperationScreenPaneKt$OperationScreenPane$2$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer4, Integer num) {
                        invoke(rowScope, composer4, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope TopBar, Composer composer4, int i18) {
                        Intrinsics.checkNotNullParameter(TopBar, "$this$TopBar");
                        if ((i18 & 17) == 16 && composer4.getSkipping()) {
                            composer4.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-2029619117, i18, -1, "com.wangzan101.mika.chat.ui.OperationScreenPane.<anonymous>.<anonymous> (OperationScreenPane.kt:50)");
                        }
                        ControlsKt.BarIconButton(MikaIcons.INSTANCE.getEyeOff(), StringResources_androidKt.stringResource(R.string.screens_hide_preview, composer4, 0), onClose, false, false, false, composer4, 6, 56);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), strStringResource, ok, 0L, modifier6, composerStartRestartGroup, (i3 & 896) | 196656 | ((i3 << 6) & 1879048192), 272);
                Modifier modifierM683padding3ABfNKs5 = PaddingKt.m683padding3ABfNKs(SizeKt.fillMaxSize$default(ColumnScope.weight$default(columnScopeInstance5, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null), Dp.m6302constructorimpl(4));
                composerStartRestartGroup.startReplaceGroup(5004770);
                if ((i16 & 1879048192) == 536870912) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (z) {
                    function7 = function6;
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.chat.ui.OperationScreenPaneKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return OperationScreenPaneKt.OperationScreenPane$lambda$7$lambda$4$lambda$3(function7, (IntSize) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    function7 = function6;
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.chat.ui.OperationScreenPaneKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return OperationScreenPaneKt.OperationScreenPane$lambda$7$lambda$4$lambda$3(function7, (IntSize) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                Modifier modifierTestTag10 = TestTagKt.testTag(OnRemeasuredModifierKt.onSizeChanged(modifierM683padding3ABfNKs5, (Function1) objRememberedValue), "operation-screen-viewport");
                Alignment center5 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy5 = BoxKt.maybeCachedBoxMeasurePolicy(center5, false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap10 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier10 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag10);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor2);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl2.getInserting()) {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                } else {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier10, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.INSTANCE;
                if (bitmap != null) {
                    composerStartRestartGroup.startReplaceGroup(1477643975);
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    zChanged = composerStartRestartGroup.changed(bitmap);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue2 = AndroidImageBitmap_androidKt.asImageBitmap(bitmap);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = AndroidImageBitmap_androidKt.asImageBitmap(bitmap);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    modifier9 = modifier7;
                    ImageKt.m294Image5hnEew((ImageBitmap) objRememberedValue2, StringResources_androidKt.stringResource(R.string.pip_screen, composerStartRestartGroup, 0), TestTagKt.testTag(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null).then(modifier7), "operation-screen-frame"), null, ContentScale.INSTANCE.getFit(), 0.0f, null, 0, composerStartRestartGroup, CpioConstants.C_ISBLK, 232);
                    composerStartRestartGroup.endReplaceGroup();
                    composer2 = composerStartRestartGroup;
                } else {
                    modifier9 = modifier7;
                    composerStartRestartGroup.startReplaceGroup(1477924711);
                    composer2 = composerStartRestartGroup;
                    TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.screens_waiting, composerStartRestartGroup, 0), (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer2, 0, 1572864, 65530);
                    composer2.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer3 = composer2;
                composer3.startReplaceGroup(-1648679133);
                function8 = function14;
                if (function8 != null) {
                    function8.invoke(composer3, Integer.valueOf((i16 >> 18) & 14));
                    Unit unit5 = Unit.INSTANCE;
                }
                composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                str3 = str2;
                modifier10 = modifier9;
                modifier11 = modifier6;
                function9 = function7;
            }
            scopeUpdateScopeEndRestartGroup = composer3.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final Modifier modifier19 = modifier8;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.chat.ui.OperationScreenPaneKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return OperationScreenPaneKt.OperationScreenPane$lambda$8(bitmap, mode, onConversations, onClose, modifier19, modifier10, function8, modifier11, str3, function9, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        i6 = i2 & 64;
        if (i6 != 0) {
            i3 |= 1572864;
            function4 = function2;
        } else {
            function4 = function2;
            if ((i & 1572864) == 0) {
                if (composerStartRestartGroup.changedInstance(function4)) {
                    i7 = 1048576;
                } else {
                    i7 = 524288;
                }
                i3 |= i7;
            }
        }
        i8 = i2 & 128;
        if (i8 != 0) {
            i3 |= 12582912;
        } else if ((i & 12582912) == 0) {
            if (composerStartRestartGroup.changed(modifier3)) {
                i9 = 8388608;
            } else {
                i9 = 4194304;
            }
            i3 |= i9;
        }
        i10 = i2 & 256;
        if (i10 != 0) {
            i3 |= 100663296;
        } else if ((i & 100663296) == 0) {
            if (composerStartRestartGroup.changed(str)) {
                i11 = 67108864;
            } else {
                i11 = 33554432;
            }
            i3 |= i11;
        }
        i12 = i2 & 512;
        if (i12 != 0) {
            i3 |= LZMA2Options.DICT_SIZE_MAX;
            function5 = function3;
        } else {
            function5 = function3;
            if ((i & LZMA2Options.DICT_SIZE_MAX) == 0) {
                if (composerStartRestartGroup.changedInstance(function5)) {
                    i13 = 536870912;
                } else {
                    i13 = 268435456;
                }
                i3 |= i13;
            }
        }
        if ((i3 & 306783379) == 306783378) {
            if (i17 != 0) {
                modifier4 = Modifier.INSTANCE;
            } else {
                modifier4 = modifier;
            }
            if (i4 != 0) {
                modifier5 = Modifier.INSTANCE;
            } else {
                modifier5 = modifier2;
            }
            if (i6 != 0) {
                function4 = null;
            }
            if (i8 != 0) {
                modifier6 = Modifier.INSTANCE;
            } else {
                modifier6 = modifier3;
            }
            if (i10 != 0) {
                str2 = null;
            } else {
                str2 = str;
            }
            if (i12 != 0) {
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function2() { // from class: com.wangzan101.mika.chat.ui.OperationScreenPaneKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return OperationScreenPaneKt.OperationScreenPane$lambda$2$lambda$1(((Integer) obj).intValue(), ((Integer) obj2).intValue());
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceGroup();
                function5 = (Function2) objRememberedValue3;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1625230555, i3, -1, "com.wangzan101.mika.chat.ui.OperationScreenPane (OperationScreenPane.kt:35)");
            }
            colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            i14 = WhenMappings.$EnumSwitchMapping$0[mode.ordinal()];
            if (i14 == 1) {
                i15 = R.string.task_running;
            } else if (i14 == 2) {
                i15 = R.string.screens_needs_you;
            } else {
                if (i14 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                i15 = R.string.task_done;
            }
            Modifier modifierTestTag11 = TestTagKt.testTag(WindowInsetsPadding_androidKt.imePadding(BackgroundKt.m238backgroundbw27NRU$default(SizeKt.fillMaxSize$default(modifier4, 0.0f, 1, null), colors.getBg(), null, 2, null)), "operation-screen-pane");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            function6 = function5;
            MeasurePolicy measurePolicyColumnMeasurePolicy6 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap11 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier11 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag11);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            modifier7 = modifier5;
            Modifier modifier110 = modifier4;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl.getInserting()) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier11, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance6 = ColumnScopeInstance.INSTANCE;
            String strStringResource12 = StringResources_androidKt.stringResource(R.string.pip_screen, composerStartRestartGroup, 0);
            ImageVector menu6 = MikaIcons.INSTANCE.getMenu();
            String strStringResource13 = StringResources_androidKt.stringResource(R.string.chat_menu, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceGroup(-1648710305);
            if (str2 == null) {
                strStringResource = StringResources_androidKt.stringResource(i15, composerStartRestartGroup, 0);
            } else {
                strStringResource = str2;
            }
            composerStartRestartGroup.endReplaceGroup();
            if (mode == PipMode.NeedsYou) {
                ok = colors.getWarn();
            } else {
                ok = colors.getOk();
            }
            i16 = i3;
            modifier8 = modifier110;
            Function2<? super Composer, ? super Integer, Unit> function15 = function4;
            ControlsKt.m9138TopBar6oU6zVQ(strStringResource12, menu6, onConversations, strStringResource13, false, ComposableLambdaKt.rememberComposableLambda(-2029619117, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.OperationScreenPaneKt$OperationScreenPane$2$1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer4, Integer num) {
                    invoke(rowScope, composer4, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(RowScope TopBar, Composer composer4, int i18) {
                    Intrinsics.checkNotNullParameter(TopBar, "$this$TopBar");
                    if ((i18 & 17) == 16 && composer4.getSkipping()) {
                        composer4.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-2029619117, i18, -1, "com.wangzan101.mika.chat.ui.OperationScreenPane.<anonymous>.<anonymous> (OperationScreenPane.kt:50)");
                    }
                    ControlsKt.BarIconButton(MikaIcons.INSTANCE.getEyeOff(), StringResources_androidKt.stringResource(R.string.screens_hide_preview, composer4, 0), onClose, false, false, false, composer4, 6, 56);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), strStringResource, ok, 0L, modifier6, composerStartRestartGroup, (i3 & 896) | 196656 | ((i3 << 6) & 1879048192), 272);
            Modifier modifierM683padding3ABfNKs6 = PaddingKt.m683padding3ABfNKs(SizeKt.fillMaxSize$default(ColumnScope.weight$default(columnScopeInstance6, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null), Dp.m6302constructorimpl(4));
            composerStartRestartGroup.startReplaceGroup(5004770);
            if ((i16 & 1879048192) == 536870912) {
                z = true;
            } else {
                z = false;
            }
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z) {
                function7 = function6;
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.chat.ui.OperationScreenPaneKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OperationScreenPaneKt.OperationScreenPane$lambda$7$lambda$4$lambda$3(function7, (IntSize) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                function7 = function6;
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.chat.ui.OperationScreenPaneKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OperationScreenPaneKt.OperationScreenPane$lambda$7$lambda$4$lambda$3(function7, (IntSize) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierTestTag12 = TestTagKt.testTag(OnRemeasuredModifierKt.onSizeChanged(modifierM683padding3ABfNKs6, (Function1) objRememberedValue), "operation-screen-viewport");
            Alignment center6 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy6 = BoxKt.maybeCachedBoxMeasurePolicy(center6, false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap12 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier12 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag12);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap12, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl2.getInserting()) {
                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            } else {
                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier12, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.INSTANCE;
            if (bitmap != null) {
                composerStartRestartGroup.startReplaceGroup(1477643975);
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChanged = composerStartRestartGroup.changed(bitmap);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    objRememberedValue2 = AndroidImageBitmap_androidKt.asImageBitmap(bitmap);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = AndroidImageBitmap_androidKt.asImageBitmap(bitmap);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                modifier9 = modifier7;
                ImageKt.m294Image5hnEew((ImageBitmap) objRememberedValue2, StringResources_androidKt.stringResource(R.string.pip_screen, composerStartRestartGroup, 0), TestTagKt.testTag(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null).then(modifier7), "operation-screen-frame"), null, ContentScale.INSTANCE.getFit(), 0.0f, null, 0, composerStartRestartGroup, CpioConstants.C_ISBLK, 232);
                composerStartRestartGroup.endReplaceGroup();
                composer2 = composerStartRestartGroup;
            } else {
                modifier9 = modifier7;
                composerStartRestartGroup.startReplaceGroup(1477924711);
                composer2 = composerStartRestartGroup;
                TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.screens_waiting, composerStartRestartGroup, 0), (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer2, 0, 1572864, 65530);
                composer2.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer3 = composer2;
            composer3.startReplaceGroup(-1648679133);
            function8 = function15;
            if (function8 != null) {
                function8.invoke(composer3, Integer.valueOf((i16 >> 18) & 14));
                Unit unit6 = Unit.INSTANCE;
            }
            composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            str3 = str2;
            modifier10 = modifier9;
            modifier11 = modifier6;
            function9 = function7;
        } else {
            if (i17 != 0) {
                modifier4 = Modifier.INSTANCE;
            } else {
                modifier4 = modifier;
            }
            if (i4 != 0) {
                modifier5 = Modifier.INSTANCE;
            } else {
                modifier5 = modifier2;
            }
            if (i6 != 0) {
                function4 = null;
            }
            if (i8 != 0) {
                modifier6 = Modifier.INSTANCE;
            } else {
                modifier6 = modifier3;
            }
            if (i10 != 0) {
                str2 = null;
            } else {
                str2 = str;
            }
            if (i12 != 0) {
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function2() { // from class: com.wangzan101.mika.chat.ui.OperationScreenPaneKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return OperationScreenPaneKt.OperationScreenPane$lambda$2$lambda$1(((Integer) obj).intValue(), ((Integer) obj2).intValue());
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceGroup();
                function5 = (Function2) objRememberedValue3;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1625230555, i3, -1, "com.wangzan101.mika.chat.ui.OperationScreenPane (OperationScreenPane.kt:35)");
            }
            colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            i14 = WhenMappings.$EnumSwitchMapping$0[mode.ordinal()];
            if (i14 == 1) {
                i15 = R.string.task_running;
            } else if (i14 == 2) {
                i15 = R.string.screens_needs_you;
            } else {
                if (i14 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                i15 = R.string.task_done;
            }
            Modifier modifierTestTag13 = TestTagKt.testTag(WindowInsetsPadding_androidKt.imePadding(BackgroundKt.m238backgroundbw27NRU$default(SizeKt.fillMaxSize$default(modifier4, 0.0f, 1, null), colors.getBg(), null, 2, null)), "operation-screen-pane");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            function6 = function5;
            MeasurePolicy measurePolicyColumnMeasurePolicy7 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap13 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier13 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag13);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            modifier7 = modifier5;
            Modifier modifier111 = modifier4;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap13, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl.getInserting()) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier13, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance7 = ColumnScopeInstance.INSTANCE;
            String strStringResource14 = StringResources_androidKt.stringResource(R.string.pip_screen, composerStartRestartGroup, 0);
            ImageVector menu7 = MikaIcons.INSTANCE.getMenu();
            String strStringResource15 = StringResources_androidKt.stringResource(R.string.chat_menu, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceGroup(-1648710305);
            if (str2 == null) {
                strStringResource = StringResources_androidKt.stringResource(i15, composerStartRestartGroup, 0);
            } else {
                strStringResource = str2;
            }
            composerStartRestartGroup.endReplaceGroup();
            if (mode == PipMode.NeedsYou) {
                ok = colors.getWarn();
            } else {
                ok = colors.getOk();
            }
            i16 = i3;
            modifier8 = modifier111;
            Function2<? super Composer, ? super Integer, Unit> function16 = function4;
            ControlsKt.m9138TopBar6oU6zVQ(strStringResource14, menu7, onConversations, strStringResource15, false, ComposableLambdaKt.rememberComposableLambda(-2029619117, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.OperationScreenPaneKt$OperationScreenPane$2$1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer4, Integer num) {
                    invoke(rowScope, composer4, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(RowScope TopBar, Composer composer4, int i18) {
                    Intrinsics.checkNotNullParameter(TopBar, "$this$TopBar");
                    if ((i18 & 17) == 16 && composer4.getSkipping()) {
                        composer4.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-2029619117, i18, -1, "com.wangzan101.mika.chat.ui.OperationScreenPane.<anonymous>.<anonymous> (OperationScreenPane.kt:50)");
                    }
                    ControlsKt.BarIconButton(MikaIcons.INSTANCE.getEyeOff(), StringResources_androidKt.stringResource(R.string.screens_hide_preview, composer4, 0), onClose, false, false, false, composer4, 6, 56);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), strStringResource, ok, 0L, modifier6, composerStartRestartGroup, (i3 & 896) | 196656 | ((i3 << 6) & 1879048192), 272);
            Modifier modifierM683padding3ABfNKs7 = PaddingKt.m683padding3ABfNKs(SizeKt.fillMaxSize$default(ColumnScope.weight$default(columnScopeInstance7, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null), Dp.m6302constructorimpl(4));
            composerStartRestartGroup.startReplaceGroup(5004770);
            if ((i16 & 1879048192) == 536870912) {
                z = true;
            } else {
                z = false;
            }
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z) {
                function7 = function6;
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.chat.ui.OperationScreenPaneKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OperationScreenPaneKt.OperationScreenPane$lambda$7$lambda$4$lambda$3(function7, (IntSize) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                function7 = function6;
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.chat.ui.OperationScreenPaneKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OperationScreenPaneKt.OperationScreenPane$lambda$7$lambda$4$lambda$3(function7, (IntSize) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierTestTag14 = TestTagKt.testTag(OnRemeasuredModifierKt.onSizeChanged(modifierM683padding3ABfNKs7, (Function1) objRememberedValue), "operation-screen-viewport");
            Alignment center7 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy7 = BoxKt.maybeCachedBoxMeasurePolicy(center7, false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap14 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier14 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag14);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap14, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl2.getInserting()) {
                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            } else {
                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier14, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance7 = BoxScopeInstance.INSTANCE;
            if (bitmap != null) {
                composerStartRestartGroup.startReplaceGroup(1477643975);
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChanged = composerStartRestartGroup.changed(bitmap);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    objRememberedValue2 = AndroidImageBitmap_androidKt.asImageBitmap(bitmap);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = AndroidImageBitmap_androidKt.asImageBitmap(bitmap);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                modifier9 = modifier7;
                ImageKt.m294Image5hnEew((ImageBitmap) objRememberedValue2, StringResources_androidKt.stringResource(R.string.pip_screen, composerStartRestartGroup, 0), TestTagKt.testTag(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null).then(modifier7), "operation-screen-frame"), null, ContentScale.INSTANCE.getFit(), 0.0f, null, 0, composerStartRestartGroup, CpioConstants.C_ISBLK, 232);
                composerStartRestartGroup.endReplaceGroup();
                composer2 = composerStartRestartGroup;
            } else {
                modifier9 = modifier7;
                composerStartRestartGroup.startReplaceGroup(1477924711);
                composer2 = composerStartRestartGroup;
                TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.screens_waiting, composerStartRestartGroup, 0), (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer2, 0, 1572864, 65530);
                composer2.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer3 = composer2;
            composer3.startReplaceGroup(-1648679133);
            function8 = function16;
            if (function8 != null) {
                function8.invoke(composer3, Integer.valueOf((i16 >> 18) & 14));
                Unit unit7 = Unit.INSTANCE;
            }
            composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            str3 = str2;
            modifier10 = modifier9;
            modifier11 = modifier6;
            function9 = function7;
        }
        scopeUpdateScopeEndRestartGroup = composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier112 = modifier8;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.chat.ui.OperationScreenPaneKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OperationScreenPaneKt.OperationScreenPane$lambda$8(bitmap, mode, onConversations, onClose, modifier112, modifier10, function8, modifier11, str3, function9, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OperationScreenPane$lambda$2$lambda$1(int i, int i2) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OperationScreenPane$lambda$7$lambda$4$lambda$3(Function2 function2, IntSize intSize) {
        function2.invoke(Integer.valueOf(IntSize.m6472getWidthimpl(intSize.getPackedValue())), Integer.valueOf(IntSize.m6471getHeightimpl(intSize.getPackedValue())));
        return Unit.INSTANCE;
    }
}

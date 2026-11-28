package com.wangzan101.mika.settings.ui.models;

import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.profileinstaller.ProfileVerifier;
import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import com.wangzan101.mika.core.model.ModelGroup;
import com.wangzan101.mika.core.model.ModelRole;
import com.wangzan101.mika.core.screen.uistate.InterfacesKt;
import com.wangzan101.mika.settings.ModelOption;
import com.wangzan101.mika.settings.Provider;
import com.wangzan101.mika.settings.ProviderConfig;
import com.wangzan101.mika.settings.ProviderPreset;
import com.wangzan101.mika.settings.ProviderPresets;
import com.wangzan101.mika.settings.RoleChoice;
import com.wangzan101.mika.ui.components.PagePartsKt;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.components.TileTone;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.ui.theme.MikaType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: ModelsRolePicker.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000j\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u001a\u0016\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\u0000\u001a£\u0001\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u001c\b\u0002\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00112\u001c\b\u0002\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00112\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\f2\b\b\u0002\u0010\u0015\u001a\u00020\u0012H\u0007¢\u0006\u0002\u0010\u0016\u001aÓ\u0001\u0010\u0017\u001a\u00020\u00062\u001e\u0010\u0018\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u00010\u00190\u00012\u0018\u0010\u001c\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00060\u00112\u0018\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00120\u00112\b\b\u0002\u0010\u001e\u001a\u00020\u00122\u001c\b\u0002\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00112\u001c\b\u0002\u0010\u001f\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00112\u0014\b\u0002\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\"0!2\u0014\b\u0002\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\"0!H\u0001¢\u0006\u0002\u0010$\u001a;\u0010%\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u001a2\b\u0010'\u001a\u0004\u0018\u00010\"2\u0006\u0010(\u001a\u00020\u00122\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00060*H\u0001¢\u0006\u0002\u0010+\"\u000e\u0010,\u001a\u00020-X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010.\u001a\u00020-X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010/\u001a\u00020-X\u0080T¢\u0006\u0002\n\u0000¨\u00060²\u0006\n\u00101\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\n\u00102\u001a\u00020\u000eX\u008a\u008e\u0002"}, d2 = {"fixedChoices", "", "Lcom/wangzan101/mika/settings/RoleChoice;", InterfacesKt.DESCRIBED_ROLE, "Lcom/wangzan101/mika/core/model/ModelRole;", "RolePickerContent", "", "ui", "Lcom/wangzan101/mika/settings/ui/models/ModelSetupUi;", "actions", "Lcom/wangzan101/mika/settings/ui/models/RolePickerActions;", "onBack", "Lkotlin/Function0;", "titleOverride", "", "hintOverride", "pickedOverride", "Lkotlin/Function2;", "", "exclude", "clearAction", "clearSelected", "(Lcom/wangzan101/mika/settings/ui/models/ModelSetupUi;Lcom/wangzan101/mika/core/model/ModelRole;Lcom/wangzan101/mika/settings/ui/models/RolePickerActions;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/Composer;II)V", "ModelPickerRows", "groups", "Lkotlin/Pair;", "Lcom/wangzan101/mika/settings/Provider;", "Lcom/wangzan101/mika/settings/ModelOption;", "pick", "isSelected", "forVision", "pickManual", "manualState", "", "Lcom/wangzan101/mika/settings/ui/models/ListState;", "listing", "(Ljava/util/List;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Ljava/util/Map;Ljava/util/Map;Landroidx/compose/runtime/Composer;II)V", "ManualModel", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "state", "first", "onUse", "Lkotlin/Function1;", "(Lcom/wangzan101/mika/settings/Provider;Lcom/wangzan101/mika/settings/ui/models/ListState;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "FILTER_FROM", "", "PICK_AT_MOST", "MODEL_PREVIEW", "app_release", "filter", "name"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ModelsRolePickerKt {
    private static final int FILTER_FROM = 8;
    public static final int MODEL_PREVIEW = 3;
    private static final int PICK_AT_MOST = 80;

    /* JADX INFO: compiled from: ModelsRolePicker.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ModelRole.values().length];
            try {
                iArr[ModelRole.Main.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ModelRole.Vision.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ModelRole.Light.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ManualModel$lambda$19(Provider provider, ListState listState, boolean z, Function1 function1, int i, Composer composer, int i2) {
        ManualModel(provider, listState, z, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModelPickerRows$lambda$12(List list, Function2 function2, Function2 function3, boolean z, Function2 function4, Function2 function5, Map map, Map map2, int i, int i2, Composer composer, int i3) {
        ModelPickerRows(list, function2, function3, z, function4, function5, map, map2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RolePickerContent$lambda$1(ModelSetupUi modelSetupUi, ModelRole modelRole, RolePickerActions rolePickerActions, Function0 function0, String str, String str2, Function2 function2, Function2 function3, Function0 function1, boolean z, int i, int i2, Composer composer, int i3) {
        RolePickerContent(modelSetupUi, modelRole, rolePickerActions, function0, str, str2, function2, function3, function1, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final List<RoleChoice> fixedChoices(ModelRole role) {
        Intrinsics.checkNotNullParameter(role, "role");
        int i = WhenMappings.$EnumSwitchMapping$0[role.ordinal()];
        if (i == 1) {
            return CollectionsKt.emptyList();
        }
        if (i == 2) {
            return CollectionsKt.listOf((Object[]) new RoleChoice[]{RoleChoice.SameAsMain.INSTANCE, RoleChoice.Off.INSTANCE});
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return CollectionsKt.listOf(RoleChoice.SameAsMain.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x012e  */
    /* JADX WARN: Code duplicated, block: B:103:0x0134  */
    /* JADX WARN: Code duplicated, block: B:104:0x0137  */
    /* JADX WARN: Code duplicated, block: B:108:0x0145  */
    /* JADX WARN: Code duplicated, block: B:112:0x015e  */
    /* JADX WARN: Code duplicated, block: B:114:0x0161  */
    /* JADX WARN: Code duplicated, block: B:115:0x0164  */
    /* JADX WARN: Code duplicated, block: B:117:0x0168  */
    /* JADX WARN: Code duplicated, block: B:118:0x016b  */
    /* JADX WARN: Code duplicated, block: B:120:0x016f  */
    /* JADX WARN: Code duplicated, block: B:121:0x0172  */
    /* JADX WARN: Code duplicated, block: B:123:0x0176  */
    /* JADX WARN: Code duplicated, block: B:124:0x0179  */
    /* JADX WARN: Code duplicated, block: B:126:0x017d  */
    /* JADX WARN: Code duplicated, block: B:127:0x0180  */
    /* JADX WARN: Code duplicated, block: B:129:0x0184  */
    /* JADX WARN: Code duplicated, block: B:130:0x0188  */
    /* JADX WARN: Code duplicated, block: B:133:0x0190  */
    /* JADX WARN: Code duplicated, block: B:137:0x01bf A[LOOP:0: B:135:0x01b9->B:137:0x01bf, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:140:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:141:0x01de  */
    /* JADX WARN: Code duplicated, block: B:144:0x021a  */
    /* JADX WARN: Code duplicated, block: B:148:0x022f  */
    /* JADX WARN: Code duplicated, block: B:151:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x00af  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:61:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:62:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:67:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:68:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:73:0x00db  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:84:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:88:0x0105  */
    /* JADX WARN: Code duplicated, block: B:89:0x010a  */
    /* JADX WARN: Code duplicated, block: B:91:0x0110  */
    /* JADX WARN: Code duplicated, block: B:93:0x0116  */
    /* JADX WARN: Code duplicated, block: B:94:0x0119  */
    /* JADX WARN: Code duplicated, block: B:98:0x0123  */
    /* JADX WARN: Code duplicated, block: B:99:0x0128  */
    public static final void RolePickerContent(final ModelSetupUi ui, final ModelRole role, final RolePickerActions actions, final Function0<Unit> onBack, String str, String str2, Function2<? super String, ? super String, Boolean> function2, Function2<? super String, ? super String, Boolean> function3, Function0<Unit> function0, boolean z, Composer composer, final int i, final int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        String str3;
        String str4;
        Function2<? super String, ? super String, Boolean> function4;
        Function2<? super String, ? super String, Boolean> function5;
        Function0<Unit> function1;
        boolean z2;
        ArrayList arrayList;
        String strRoleName;
        Composer composer2;
        final String str5;
        final String str6;
        final Function2<? super String, ? super String, Boolean> function6;
        final Function2<? super String, ? super String, Boolean> function7;
        final Function0<Unit> function8;
        final boolean z3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(ui, "ui");
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(actions, "actions");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1509638775);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(ui) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(role.ordinal()) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(actions) ? 256 : 128;
        }
        if ((i2 & 8) != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onBack) ? 2048 : 1024;
        }
        int i14 = i2 & 16;
        if (i14 == 0) {
            if ((i & CpioConstants.C_ISBLK) == 0) {
                i3 |= composerStartRestartGroup.changed(str) ? 16384 : 8192;
            }
            i4 = i2 & 32;
            if (i4 != 0) {
                if ((196608 & i) == 0) {
                    if (composerStartRestartGroup.changed(str2)) {
                        i5 = 131072;
                    } else {
                        i5 = 65536;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 64;
                if (i6 != 0) {
                    if ((1572864 & i) == 0) {
                        if (composerStartRestartGroup.changedInstance(function2)) {
                            i7 = 1048576;
                        } else {
                            i7 = 524288;
                        }
                        i3 |= i7;
                    }
                    i8 = i2 & 128;
                    if (i8 != 0) {
                        i3 |= 12582912;
                    } else if ((i & 12582912) == 0) {
                        if (composerStartRestartGroup.changedInstance(function3)) {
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
                        if (composerStartRestartGroup.changedInstance(function0)) {
                            i11 = 67108864;
                        } else {
                            i11 = 33554432;
                        }
                        i3 |= i11;
                    }
                    i12 = i2 & 512;
                    if (i12 != 0) {
                        i3 |= LZMA2Options.DICT_SIZE_MAX;
                    } else if ((i & LZMA2Options.DICT_SIZE_MAX) == 0) {
                        if (composerStartRestartGroup.changed(z)) {
                            i13 = 536870912;
                        } else {
                            i13 = 268435456;
                        }
                        i3 |= i13;
                    }
                    if ((i3 & 306783379) == 306783378 || !composerStartRestartGroup.getSkipping()) {
                        if (i14 != 0) {
                            str3 = null;
                        } else {
                            str3 = str;
                        }
                        if (i4 != 0) {
                            str4 = null;
                        } else {
                            str4 = str2;
                        }
                        if (i6 != 0) {
                            function4 = null;
                        } else {
                            function4 = function2;
                        }
                        if (i8 != 0) {
                            function5 = null;
                        } else {
                            function5 = function3;
                        }
                        if (i10 != 0) {
                            function1 = null;
                        } else {
                            function1 = function0;
                        }
                        if (i12 != 0) {
                            z2 = false;
                        } else {
                            z2 = z;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1509638775, i3, -1, "com.wangzan101.mika.settings.ui.models.RolePickerContent (ModelsRolePicker.kt:63)");
                        }
                        MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                        List<Provider> providers = ui.getProviders();
                        List<Provider> list = providers;
                        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                        for (Provider provider : list) {
                            arrayList.add(TuplesKt.to(provider, ui.options(provider)));
                        }
                        ArrayList arrayList2 = arrayList;
                        if (str3 == null) {
                            strRoleName = ModelsCopy.INSTANCE.roleName(role);
                        } else {
                            strRoleName = str3;
                        }
                        composer2 = composerStartRestartGroup;
                        ModelsScreenKt.Page(strRoleName, onBack, ComposableLambdaKt.rememberComposableLambda(449032359, true, new AnonymousClass1(str4, role, colors, ui, function1, arrayList2, actions, function4, function5, providers, z2), composer2, 54), composer2, ((i3 >> 6) & 112) | 384);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        str5 = str3;
                        str6 = str4;
                        function6 = function4;
                        function7 = function5;
                        function8 = function1;
                        z3 = z2;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        str5 = str;
                        str6 = str2;
                        function6 = function2;
                        function7 = function3;
                        z3 = z;
                        composer2 = composerStartRestartGroup;
                        function8 = function0;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return ModelsRolePickerKt.RolePickerContent$lambda$1(ui, role, actions, onBack, str5, str6, function6, function7, function8, z3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 1572864;
                i8 = i2 & 128;
                if (i8 != 0) {
                    i3 |= 12582912;
                } else if ((i & 12582912) == 0) {
                    if (composerStartRestartGroup.changedInstance(function3)) {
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
                    if (composerStartRestartGroup.changedInstance(function0)) {
                        i11 = 67108864;
                    } else {
                        i11 = 33554432;
                    }
                    i3 |= i11;
                }
                i12 = i2 & 512;
                if (i12 != 0) {
                    i3 |= LZMA2Options.DICT_SIZE_MAX;
                } else if ((i & LZMA2Options.DICT_SIZE_MAX) == 0) {
                    if (composerStartRestartGroup.changed(z)) {
                        i13 = 536870912;
                    } else {
                        i13 = 268435456;
                    }
                    i3 |= i13;
                }
                if ((i3 & 306783379) == 306783378) {
                    if (i14 != 0) {
                        str3 = null;
                    } else {
                        str3 = str;
                    }
                    if (i4 != 0) {
                        str4 = null;
                    } else {
                        str4 = str2;
                    }
                    if (i6 != 0) {
                        function4 = null;
                    } else {
                        function4 = function2;
                    }
                    if (i8 != 0) {
                        function5 = null;
                    } else {
                        function5 = function3;
                    }
                    if (i10 != 0) {
                        function1 = null;
                    } else {
                        function1 = function0;
                    }
                    if (i12 != 0) {
                        z2 = false;
                    } else {
                        z2 = z;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1509638775, i3, -1, "com.wangzan101.mika.settings.ui.models.RolePickerContent (ModelsRolePicker.kt:63)");
                    }
                    MikaColors colors2 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    List<Provider> providers2 = ui.getProviders();
                    List<Provider> list2 = providers2;
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                    while (r0.hasNext()) {
                        arrayList.add(TuplesKt.to(provider, ui.options(provider)));
                    }
                    ArrayList arrayList3 = arrayList;
                    if (str3 == null) {
                        strRoleName = ModelsCopy.INSTANCE.roleName(role);
                    } else {
                        strRoleName = str3;
                    }
                    composer2 = composerStartRestartGroup;
                    ModelsScreenKt.Page(strRoleName, onBack, ComposableLambdaKt.rememberComposableLambda(449032359, true, new AnonymousClass1(str4, role, colors2, ui, function1, arrayList3, actions, function4, function5, providers2, z2), composer2, 54), composer2, ((i3 >> 6) & 112) | 384);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    str5 = str3;
                    str6 = str4;
                    function6 = function4;
                    function7 = function5;
                    function8 = function1;
                    z3 = z2;
                } else {
                    if (i14 != 0) {
                        str3 = null;
                    } else {
                        str3 = str;
                    }
                    if (i4 != 0) {
                        str4 = null;
                    } else {
                        str4 = str2;
                    }
                    if (i6 != 0) {
                        function4 = null;
                    } else {
                        function4 = function2;
                    }
                    if (i8 != 0) {
                        function5 = null;
                    } else {
                        function5 = function3;
                    }
                    if (i10 != 0) {
                        function1 = null;
                    } else {
                        function1 = function0;
                    }
                    if (i12 != 0) {
                        z2 = false;
                    } else {
                        z2 = z;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1509638775, i3, -1, "com.wangzan101.mika.settings.ui.models.RolePickerContent (ModelsRolePicker.kt:63)");
                    }
                    MikaColors colors3 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    List<Provider> providers3 = ui.getProviders();
                    List<Provider> list3 = providers3;
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                    while (r0.hasNext()) {
                        arrayList.add(TuplesKt.to(provider, ui.options(provider)));
                    }
                    ArrayList arrayList4 = arrayList;
                    if (str3 == null) {
                        strRoleName = ModelsCopy.INSTANCE.roleName(role);
                    } else {
                        strRoleName = str3;
                    }
                    composer2 = composerStartRestartGroup;
                    ModelsScreenKt.Page(strRoleName, onBack, ComposableLambdaKt.rememberComposableLambda(449032359, true, new AnonymousClass1(str4, role, colors3, ui, function1, arrayList4, actions, function4, function5, providers3, z2), composer2, 54), composer2, ((i3 >> 6) & 112) | 384);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    str5 = str3;
                    str6 = str4;
                    function6 = function4;
                    function7 = function5;
                    function8 = function1;
                    z3 = z2;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ModelsRolePickerKt.RolePickerContent$lambda$1(ui, role, actions, onBack, str5, str6, function6, function7, function8, z3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            i6 = i2 & 64;
            if (i6 != 0) {
                if ((1572864 & i) == 0) {
                    if (composerStartRestartGroup.changedInstance(function2)) {
                        i7 = 1048576;
                    } else {
                        i7 = 524288;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 128;
                if (i8 != 0) {
                    i3 |= 12582912;
                } else if ((i & 12582912) == 0) {
                    if (composerStartRestartGroup.changedInstance(function3)) {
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
                    if (composerStartRestartGroup.changedInstance(function0)) {
                        i11 = 67108864;
                    } else {
                        i11 = 33554432;
                    }
                    i3 |= i11;
                }
                i12 = i2 & 512;
                if (i12 != 0) {
                    i3 |= LZMA2Options.DICT_SIZE_MAX;
                } else if ((i & LZMA2Options.DICT_SIZE_MAX) == 0) {
                    if (composerStartRestartGroup.changed(z)) {
                        i13 = 536870912;
                    } else {
                        i13 = 268435456;
                    }
                    i3 |= i13;
                }
                if ((i3 & 306783379) == 306783378) {
                    if (i14 != 0) {
                        str3 = null;
                    } else {
                        str3 = str;
                    }
                    if (i4 != 0) {
                        str4 = null;
                    } else {
                        str4 = str2;
                    }
                    if (i6 != 0) {
                        function4 = null;
                    } else {
                        function4 = function2;
                    }
                    if (i8 != 0) {
                        function5 = null;
                    } else {
                        function5 = function3;
                    }
                    if (i10 != 0) {
                        function1 = null;
                    } else {
                        function1 = function0;
                    }
                    if (i12 != 0) {
                        z2 = false;
                    } else {
                        z2 = z;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1509638775, i3, -1, "com.wangzan101.mika.settings.ui.models.RolePickerContent (ModelsRolePicker.kt:63)");
                    }
                    MikaColors colors4 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    List<Provider> providers4 = ui.getProviders();
                    List<Provider> list4 = providers4;
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
                    while (r0.hasNext()) {
                        arrayList.add(TuplesKt.to(provider, ui.options(provider)));
                    }
                    ArrayList arrayList5 = arrayList;
                    if (str3 == null) {
                        strRoleName = ModelsCopy.INSTANCE.roleName(role);
                    } else {
                        strRoleName = str3;
                    }
                    composer2 = composerStartRestartGroup;
                    ModelsScreenKt.Page(strRoleName, onBack, ComposableLambdaKt.rememberComposableLambda(449032359, true, new AnonymousClass1(str4, role, colors4, ui, function1, arrayList5, actions, function4, function5, providers4, z2), composer2, 54), composer2, ((i3 >> 6) & 112) | 384);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    str5 = str3;
                    str6 = str4;
                    function6 = function4;
                    function7 = function5;
                    function8 = function1;
                    z3 = z2;
                } else {
                    if (i14 != 0) {
                        str3 = null;
                    } else {
                        str3 = str;
                    }
                    if (i4 != 0) {
                        str4 = null;
                    } else {
                        str4 = str2;
                    }
                    if (i6 != 0) {
                        function4 = null;
                    } else {
                        function4 = function2;
                    }
                    if (i8 != 0) {
                        function5 = null;
                    } else {
                        function5 = function3;
                    }
                    if (i10 != 0) {
                        function1 = null;
                    } else {
                        function1 = function0;
                    }
                    if (i12 != 0) {
                        z2 = false;
                    } else {
                        z2 = z;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1509638775, i3, -1, "com.wangzan101.mika.settings.ui.models.RolePickerContent (ModelsRolePicker.kt:63)");
                    }
                    MikaColors colors5 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    List<Provider> providers5 = ui.getProviders();
                    List<Provider> list5 = providers5;
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list5, 10));
                    while (r0.hasNext()) {
                        arrayList.add(TuplesKt.to(provider, ui.options(provider)));
                    }
                    ArrayList arrayList6 = arrayList;
                    if (str3 == null) {
                        strRoleName = ModelsCopy.INSTANCE.roleName(role);
                    } else {
                        strRoleName = str3;
                    }
                    composer2 = composerStartRestartGroup;
                    ModelsScreenKt.Page(strRoleName, onBack, ComposableLambdaKt.rememberComposableLambda(449032359, true, new AnonymousClass1(str4, role, colors5, ui, function1, arrayList6, actions, function4, function5, providers5, z2), composer2, 54), composer2, ((i3 >> 6) & 112) | 384);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    str5 = str3;
                    str6 = str4;
                    function6 = function4;
                    function7 = function5;
                    function8 = function1;
                    z3 = z2;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ModelsRolePickerKt.RolePickerContent$lambda$1(ui, role, actions, onBack, str5, str6, function6, function7, function8, z3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 1572864;
            i8 = i2 & 128;
            if (i8 != 0) {
                i3 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (composerStartRestartGroup.changedInstance(function3)) {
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
                if (composerStartRestartGroup.changedInstance(function0)) {
                    i11 = 67108864;
                } else {
                    i11 = 33554432;
                }
                i3 |= i11;
            }
            i12 = i2 & 512;
            if (i12 != 0) {
                i3 |= LZMA2Options.DICT_SIZE_MAX;
            } else if ((i & LZMA2Options.DICT_SIZE_MAX) == 0) {
                if (composerStartRestartGroup.changed(z)) {
                    i13 = 536870912;
                } else {
                    i13 = 268435456;
                }
                i3 |= i13;
            }
            if ((i3 & 306783379) == 306783378) {
                if (i14 != 0) {
                    str3 = null;
                } else {
                    str3 = str;
                }
                if (i4 != 0) {
                    str4 = null;
                } else {
                    str4 = str2;
                }
                if (i6 != 0) {
                    function4 = null;
                } else {
                    function4 = function2;
                }
                if (i8 != 0) {
                    function5 = null;
                } else {
                    function5 = function3;
                }
                if (i10 != 0) {
                    function1 = null;
                } else {
                    function1 = function0;
                }
                if (i12 != 0) {
                    z2 = false;
                } else {
                    z2 = z;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1509638775, i3, -1, "com.wangzan101.mika.settings.ui.models.RolePickerContent (ModelsRolePicker.kt:63)");
                }
                MikaColors colors6 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                List<Provider> providers6 = ui.getProviders();
                List<Provider> list6 = providers6;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list6, 10));
                while (r0.hasNext()) {
                    arrayList.add(TuplesKt.to(provider, ui.options(provider)));
                }
                ArrayList arrayList7 = arrayList;
                if (str3 == null) {
                    strRoleName = ModelsCopy.INSTANCE.roleName(role);
                } else {
                    strRoleName = str3;
                }
                composer2 = composerStartRestartGroup;
                ModelsScreenKt.Page(strRoleName, onBack, ComposableLambdaKt.rememberComposableLambda(449032359, true, new AnonymousClass1(str4, role, colors6, ui, function1, arrayList7, actions, function4, function5, providers6, z2), composer2, 54), composer2, ((i3 >> 6) & 112) | 384);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                str5 = str3;
                str6 = str4;
                function6 = function4;
                function7 = function5;
                function8 = function1;
                z3 = z2;
            } else {
                if (i14 != 0) {
                    str3 = null;
                } else {
                    str3 = str;
                }
                if (i4 != 0) {
                    str4 = null;
                } else {
                    str4 = str2;
                }
                if (i6 != 0) {
                    function4 = null;
                } else {
                    function4 = function2;
                }
                if (i8 != 0) {
                    function5 = null;
                } else {
                    function5 = function3;
                }
                if (i10 != 0) {
                    function1 = null;
                } else {
                    function1 = function0;
                }
                if (i12 != 0) {
                    z2 = false;
                } else {
                    z2 = z;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1509638775, i3, -1, "com.wangzan101.mika.settings.ui.models.RolePickerContent (ModelsRolePicker.kt:63)");
                }
                MikaColors colors7 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                List<Provider> providers7 = ui.getProviders();
                List<Provider> list7 = providers7;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list7, 10));
                while (r0.hasNext()) {
                    arrayList.add(TuplesKt.to(provider, ui.options(provider)));
                }
                ArrayList arrayList8 = arrayList;
                if (str3 == null) {
                    strRoleName = ModelsCopy.INSTANCE.roleName(role);
                } else {
                    strRoleName = str3;
                }
                composer2 = composerStartRestartGroup;
                ModelsScreenKt.Page(strRoleName, onBack, ComposableLambdaKt.rememberComposableLambda(449032359, true, new AnonymousClass1(str4, role, colors7, ui, function1, arrayList8, actions, function4, function5, providers7, z2), composer2, 54), composer2, ((i3 >> 6) & 112) | 384);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                str5 = str3;
                str6 = str4;
                function6 = function4;
                function7 = function5;
                function8 = function1;
                z3 = z2;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ModelsRolePickerKt.RolePickerContent$lambda$1(ui, role, actions, onBack, str5, str6, function6, function7, function8, z3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= CpioConstants.C_ISBLK;
        i4 = i2 & 32;
        if (i4 != 0) {
            if ((196608 & i) == 0) {
                if (composerStartRestartGroup.changed(str2)) {
                    i5 = 131072;
                } else {
                    i5 = 65536;
                }
                i3 |= i5;
            }
            i6 = i2 & 64;
            if (i6 != 0) {
                if ((1572864 & i) == 0) {
                    if (composerStartRestartGroup.changedInstance(function2)) {
                        i7 = 1048576;
                    } else {
                        i7 = 524288;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 128;
                if (i8 != 0) {
                    i3 |= 12582912;
                } else if ((i & 12582912) == 0) {
                    if (composerStartRestartGroup.changedInstance(function3)) {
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
                    if (composerStartRestartGroup.changedInstance(function0)) {
                        i11 = 67108864;
                    } else {
                        i11 = 33554432;
                    }
                    i3 |= i11;
                }
                i12 = i2 & 512;
                if (i12 != 0) {
                    i3 |= LZMA2Options.DICT_SIZE_MAX;
                } else if ((i & LZMA2Options.DICT_SIZE_MAX) == 0) {
                    if (composerStartRestartGroup.changed(z)) {
                        i13 = 536870912;
                    } else {
                        i13 = 268435456;
                    }
                    i3 |= i13;
                }
                if ((i3 & 306783379) == 306783378) {
                    if (i14 != 0) {
                        str3 = null;
                    } else {
                        str3 = str;
                    }
                    if (i4 != 0) {
                        str4 = null;
                    } else {
                        str4 = str2;
                    }
                    if (i6 != 0) {
                        function4 = null;
                    } else {
                        function4 = function2;
                    }
                    if (i8 != 0) {
                        function5 = null;
                    } else {
                        function5 = function3;
                    }
                    if (i10 != 0) {
                        function1 = null;
                    } else {
                        function1 = function0;
                    }
                    if (i12 != 0) {
                        z2 = false;
                    } else {
                        z2 = z;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1509638775, i3, -1, "com.wangzan101.mika.settings.ui.models.RolePickerContent (ModelsRolePicker.kt:63)");
                    }
                    MikaColors colors8 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    List<Provider> providers8 = ui.getProviders();
                    List<Provider> list8 = providers8;
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list8, 10));
                    while (r0.hasNext()) {
                        arrayList.add(TuplesKt.to(provider, ui.options(provider)));
                    }
                    ArrayList arrayList9 = arrayList;
                    if (str3 == null) {
                        strRoleName = ModelsCopy.INSTANCE.roleName(role);
                    } else {
                        strRoleName = str3;
                    }
                    composer2 = composerStartRestartGroup;
                    ModelsScreenKt.Page(strRoleName, onBack, ComposableLambdaKt.rememberComposableLambda(449032359, true, new AnonymousClass1(str4, role, colors8, ui, function1, arrayList9, actions, function4, function5, providers8, z2), composer2, 54), composer2, ((i3 >> 6) & 112) | 384);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    str5 = str3;
                    str6 = str4;
                    function6 = function4;
                    function7 = function5;
                    function8 = function1;
                    z3 = z2;
                } else {
                    if (i14 != 0) {
                        str3 = null;
                    } else {
                        str3 = str;
                    }
                    if (i4 != 0) {
                        str4 = null;
                    } else {
                        str4 = str2;
                    }
                    if (i6 != 0) {
                        function4 = null;
                    } else {
                        function4 = function2;
                    }
                    if (i8 != 0) {
                        function5 = null;
                    } else {
                        function5 = function3;
                    }
                    if (i10 != 0) {
                        function1 = null;
                    } else {
                        function1 = function0;
                    }
                    if (i12 != 0) {
                        z2 = false;
                    } else {
                        z2 = z;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1509638775, i3, -1, "com.wangzan101.mika.settings.ui.models.RolePickerContent (ModelsRolePicker.kt:63)");
                    }
                    MikaColors colors9 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    List<Provider> providers9 = ui.getProviders();
                    List<Provider> list9 = providers9;
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list9, 10));
                    while (r0.hasNext()) {
                        arrayList.add(TuplesKt.to(provider, ui.options(provider)));
                    }
                    ArrayList arrayList10 = arrayList;
                    if (str3 == null) {
                        strRoleName = ModelsCopy.INSTANCE.roleName(role);
                    } else {
                        strRoleName = str3;
                    }
                    composer2 = composerStartRestartGroup;
                    ModelsScreenKt.Page(strRoleName, onBack, ComposableLambdaKt.rememberComposableLambda(449032359, true, new AnonymousClass1(str4, role, colors9, ui, function1, arrayList10, actions, function4, function5, providers9, z2), composer2, 54), composer2, ((i3 >> 6) & 112) | 384);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    str5 = str3;
                    str6 = str4;
                    function6 = function4;
                    function7 = function5;
                    function8 = function1;
                    z3 = z2;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ModelsRolePickerKt.RolePickerContent$lambda$1(ui, role, actions, onBack, str5, str6, function6, function7, function8, z3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 1572864;
            i8 = i2 & 128;
            if (i8 != 0) {
                i3 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (composerStartRestartGroup.changedInstance(function3)) {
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
                if (composerStartRestartGroup.changedInstance(function0)) {
                    i11 = 67108864;
                } else {
                    i11 = 33554432;
                }
                i3 |= i11;
            }
            i12 = i2 & 512;
            if (i12 != 0) {
                i3 |= LZMA2Options.DICT_SIZE_MAX;
            } else if ((i & LZMA2Options.DICT_SIZE_MAX) == 0) {
                if (composerStartRestartGroup.changed(z)) {
                    i13 = 536870912;
                } else {
                    i13 = 268435456;
                }
                i3 |= i13;
            }
            if ((i3 & 306783379) == 306783378) {
                if (i14 != 0) {
                    str3 = null;
                } else {
                    str3 = str;
                }
                if (i4 != 0) {
                    str4 = null;
                } else {
                    str4 = str2;
                }
                if (i6 != 0) {
                    function4 = null;
                } else {
                    function4 = function2;
                }
                if (i8 != 0) {
                    function5 = null;
                } else {
                    function5 = function3;
                }
                if (i10 != 0) {
                    function1 = null;
                } else {
                    function1 = function0;
                }
                if (i12 != 0) {
                    z2 = false;
                } else {
                    z2 = z;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1509638775, i3, -1, "com.wangzan101.mika.settings.ui.models.RolePickerContent (ModelsRolePicker.kt:63)");
                }
                MikaColors colors10 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                List<Provider> providers10 = ui.getProviders();
                List<Provider> list10 = providers10;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list10, 10));
                while (r0.hasNext()) {
                    arrayList.add(TuplesKt.to(provider, ui.options(provider)));
                }
                ArrayList arrayList11 = arrayList;
                if (str3 == null) {
                    strRoleName = ModelsCopy.INSTANCE.roleName(role);
                } else {
                    strRoleName = str3;
                }
                composer2 = composerStartRestartGroup;
                ModelsScreenKt.Page(strRoleName, onBack, ComposableLambdaKt.rememberComposableLambda(449032359, true, new AnonymousClass1(str4, role, colors10, ui, function1, arrayList11, actions, function4, function5, providers10, z2), composer2, 54), composer2, ((i3 >> 6) & 112) | 384);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                str5 = str3;
                str6 = str4;
                function6 = function4;
                function7 = function5;
                function8 = function1;
                z3 = z2;
            } else {
                if (i14 != 0) {
                    str3 = null;
                } else {
                    str3 = str;
                }
                if (i4 != 0) {
                    str4 = null;
                } else {
                    str4 = str2;
                }
                if (i6 != 0) {
                    function4 = null;
                } else {
                    function4 = function2;
                }
                if (i8 != 0) {
                    function5 = null;
                } else {
                    function5 = function3;
                }
                if (i10 != 0) {
                    function1 = null;
                } else {
                    function1 = function0;
                }
                if (i12 != 0) {
                    z2 = false;
                } else {
                    z2 = z;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1509638775, i3, -1, "com.wangzan101.mika.settings.ui.models.RolePickerContent (ModelsRolePicker.kt:63)");
                }
                MikaColors colors11 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                List<Provider> providers11 = ui.getProviders();
                List<Provider> list11 = providers11;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list11, 10));
                while (r0.hasNext()) {
                    arrayList.add(TuplesKt.to(provider, ui.options(provider)));
                }
                ArrayList arrayList12 = arrayList;
                if (str3 == null) {
                    strRoleName = ModelsCopy.INSTANCE.roleName(role);
                } else {
                    strRoleName = str3;
                }
                composer2 = composerStartRestartGroup;
                ModelsScreenKt.Page(strRoleName, onBack, ComposableLambdaKt.rememberComposableLambda(449032359, true, new AnonymousClass1(str4, role, colors11, ui, function1, arrayList12, actions, function4, function5, providers11, z2), composer2, 54), composer2, ((i3 >> 6) & 112) | 384);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                str5 = str3;
                str6 = str4;
                function6 = function4;
                function7 = function5;
                function8 = function1;
                z3 = z2;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ModelsRolePickerKt.RolePickerContent$lambda$1(ui, role, actions, onBack, str5, str6, function6, function7, function8, z3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        i6 = i2 & 64;
        if (i6 != 0) {
            if ((1572864 & i) == 0) {
                if (composerStartRestartGroup.changedInstance(function2)) {
                    i7 = 1048576;
                } else {
                    i7 = 524288;
                }
                i3 |= i7;
            }
            i8 = i2 & 128;
            if (i8 != 0) {
                i3 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (composerStartRestartGroup.changedInstance(function3)) {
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
                if (composerStartRestartGroup.changedInstance(function0)) {
                    i11 = 67108864;
                } else {
                    i11 = 33554432;
                }
                i3 |= i11;
            }
            i12 = i2 & 512;
            if (i12 != 0) {
                i3 |= LZMA2Options.DICT_SIZE_MAX;
            } else if ((i & LZMA2Options.DICT_SIZE_MAX) == 0) {
                if (composerStartRestartGroup.changed(z)) {
                    i13 = 536870912;
                } else {
                    i13 = 268435456;
                }
                i3 |= i13;
            }
            if ((i3 & 306783379) == 306783378) {
                if (i14 != 0) {
                    str3 = null;
                } else {
                    str3 = str;
                }
                if (i4 != 0) {
                    str4 = null;
                } else {
                    str4 = str2;
                }
                if (i6 != 0) {
                    function4 = null;
                } else {
                    function4 = function2;
                }
                if (i8 != 0) {
                    function5 = null;
                } else {
                    function5 = function3;
                }
                if (i10 != 0) {
                    function1 = null;
                } else {
                    function1 = function0;
                }
                if (i12 != 0) {
                    z2 = false;
                } else {
                    z2 = z;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1509638775, i3, -1, "com.wangzan101.mika.settings.ui.models.RolePickerContent (ModelsRolePicker.kt:63)");
                }
                MikaColors colors12 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                List<Provider> providers12 = ui.getProviders();
                List<Provider> list12 = providers12;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list12, 10));
                while (r0.hasNext()) {
                    arrayList.add(TuplesKt.to(provider, ui.options(provider)));
                }
                ArrayList arrayList13 = arrayList;
                if (str3 == null) {
                    strRoleName = ModelsCopy.INSTANCE.roleName(role);
                } else {
                    strRoleName = str3;
                }
                composer2 = composerStartRestartGroup;
                ModelsScreenKt.Page(strRoleName, onBack, ComposableLambdaKt.rememberComposableLambda(449032359, true, new AnonymousClass1(str4, role, colors12, ui, function1, arrayList13, actions, function4, function5, providers12, z2), composer2, 54), composer2, ((i3 >> 6) & 112) | 384);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                str5 = str3;
                str6 = str4;
                function6 = function4;
                function7 = function5;
                function8 = function1;
                z3 = z2;
            } else {
                if (i14 != 0) {
                    str3 = null;
                } else {
                    str3 = str;
                }
                if (i4 != 0) {
                    str4 = null;
                } else {
                    str4 = str2;
                }
                if (i6 != 0) {
                    function4 = null;
                } else {
                    function4 = function2;
                }
                if (i8 != 0) {
                    function5 = null;
                } else {
                    function5 = function3;
                }
                if (i10 != 0) {
                    function1 = null;
                } else {
                    function1 = function0;
                }
                if (i12 != 0) {
                    z2 = false;
                } else {
                    z2 = z;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1509638775, i3, -1, "com.wangzan101.mika.settings.ui.models.RolePickerContent (ModelsRolePicker.kt:63)");
                }
                MikaColors colors13 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                List<Provider> providers13 = ui.getProviders();
                List<Provider> list13 = providers13;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list13, 10));
                while (r0.hasNext()) {
                    arrayList.add(TuplesKt.to(provider, ui.options(provider)));
                }
                ArrayList arrayList14 = arrayList;
                if (str3 == null) {
                    strRoleName = ModelsCopy.INSTANCE.roleName(role);
                } else {
                    strRoleName = str3;
                }
                composer2 = composerStartRestartGroup;
                ModelsScreenKt.Page(strRoleName, onBack, ComposableLambdaKt.rememberComposableLambda(449032359, true, new AnonymousClass1(str4, role, colors13, ui, function1, arrayList14, actions, function4, function5, providers13, z2), composer2, 54), composer2, ((i3 >> 6) & 112) | 384);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                str5 = str3;
                str6 = str4;
                function6 = function4;
                function7 = function5;
                function8 = function1;
                z3 = z2;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ModelsRolePickerKt.RolePickerContent$lambda$1(ui, role, actions, onBack, str5, str6, function6, function7, function8, z3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 1572864;
        i8 = i2 & 128;
        if (i8 != 0) {
            i3 |= 12582912;
        } else if ((i & 12582912) == 0) {
            if (composerStartRestartGroup.changedInstance(function3)) {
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
            if (composerStartRestartGroup.changedInstance(function0)) {
                i11 = 67108864;
            } else {
                i11 = 33554432;
            }
            i3 |= i11;
        }
        i12 = i2 & 512;
        if (i12 != 0) {
            i3 |= LZMA2Options.DICT_SIZE_MAX;
        } else if ((i & LZMA2Options.DICT_SIZE_MAX) == 0) {
            if (composerStartRestartGroup.changed(z)) {
                i13 = 536870912;
            } else {
                i13 = 268435456;
            }
            i3 |= i13;
        }
        if ((i3 & 306783379) == 306783378) {
            if (i14 != 0) {
                str3 = null;
            } else {
                str3 = str;
            }
            if (i4 != 0) {
                str4 = null;
            } else {
                str4 = str2;
            }
            if (i6 != 0) {
                function4 = null;
            } else {
                function4 = function2;
            }
            if (i8 != 0) {
                function5 = null;
            } else {
                function5 = function3;
            }
            if (i10 != 0) {
                function1 = null;
            } else {
                function1 = function0;
            }
            if (i12 != 0) {
                z2 = false;
            } else {
                z2 = z;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1509638775, i3, -1, "com.wangzan101.mika.settings.ui.models.RolePickerContent (ModelsRolePicker.kt:63)");
            }
            MikaColors colors14 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            List<Provider> providers14 = ui.getProviders();
            List<Provider> list14 = providers14;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list14, 10));
            while (r0.hasNext()) {
                arrayList.add(TuplesKt.to(provider, ui.options(provider)));
            }
            ArrayList arrayList15 = arrayList;
            if (str3 == null) {
                strRoleName = ModelsCopy.INSTANCE.roleName(role);
            } else {
                strRoleName = str3;
            }
            composer2 = composerStartRestartGroup;
            ModelsScreenKt.Page(strRoleName, onBack, ComposableLambdaKt.rememberComposableLambda(449032359, true, new AnonymousClass1(str4, role, colors14, ui, function1, arrayList15, actions, function4, function5, providers14, z2), composer2, 54), composer2, ((i3 >> 6) & 112) | 384);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            str5 = str3;
            str6 = str4;
            function6 = function4;
            function7 = function5;
            function8 = function1;
            z3 = z2;
        } else {
            if (i14 != 0) {
                str3 = null;
            } else {
                str3 = str;
            }
            if (i4 != 0) {
                str4 = null;
            } else {
                str4 = str2;
            }
            if (i6 != 0) {
                function4 = null;
            } else {
                function4 = function2;
            }
            if (i8 != 0) {
                function5 = null;
            } else {
                function5 = function3;
            }
            if (i10 != 0) {
                function1 = null;
            } else {
                function1 = function0;
            }
            if (i12 != 0) {
                z2 = false;
            } else {
                z2 = z;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1509638775, i3, -1, "com.wangzan101.mika.settings.ui.models.RolePickerContent (ModelsRolePicker.kt:63)");
            }
            MikaColors colors15 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            List<Provider> providers15 = ui.getProviders();
            List<Provider> list15 = providers15;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list15, 10));
            while (r0.hasNext()) {
                arrayList.add(TuplesKt.to(provider, ui.options(provider)));
            }
            ArrayList arrayList16 = arrayList;
            if (str3 == null) {
                strRoleName = ModelsCopy.INSTANCE.roleName(role);
            } else {
                strRoleName = str3;
            }
            composer2 = composerStartRestartGroup;
            ModelsScreenKt.Page(strRoleName, onBack, ComposableLambdaKt.rememberComposableLambda(449032359, true, new AnonymousClass1(str4, role, colors15, ui, function1, arrayList16, actions, function4, function5, providers15, z2), composer2, 54), composer2, ((i3 >> 6) & 112) | 384);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            str5 = str3;
            str6 = str4;
            function6 = function4;
            function7 = function5;
            function8 = function1;
            z3 = z2;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ModelsRolePickerKt.RolePickerContent$lambda$1(ui, role, actions, onBack, str5, str6, function6, function7, function8, z3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$RolePickerContent$1, reason: invalid class name */
    /* JADX INFO: compiled from: ModelsRolePicker.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ RolePickerActions $actions;
        final /* synthetic */ MikaColors $c;
        final /* synthetic */ Function0<Unit> $clearAction;
        final /* synthetic */ boolean $clearSelected;
        final /* synthetic */ Function2<String, String, Boolean> $exclude;
        final /* synthetic */ List<Pair<Provider, List<ModelOption>>> $groups;
        final /* synthetic */ String $hintOverride;
        final /* synthetic */ Function2<String, String, Boolean> $pickedOverride;
        final /* synthetic */ List<Provider> $providers;
        final /* synthetic */ ModelRole $role;
        final /* synthetic */ ModelSetupUi $ui;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(String str, ModelRole modelRole, MikaColors mikaColors, ModelSetupUi modelSetupUi, Function0<Unit> function0, List<? extends Pair<Provider, ? extends List<ModelOption>>> list, RolePickerActions rolePickerActions, Function2<? super String, ? super String, Boolean> function2, Function2<? super String, ? super String, Boolean> function3, List<Provider> list2, boolean z) {
            this.$hintOverride = str;
            this.$role = modelRole;
            this.$c = mikaColors;
            this.$ui = modelSetupUi;
            this.$clearAction = function0;
            this.$groups = list;
            this.$actions = rolePickerActions;
            this.$pickedOverride = function2;
            this.$exclude = function3;
            this.$providers = list2;
            this.$clearSelected = z;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$RolePickerContent$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: ModelsRolePicker.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class C02661 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ RolePickerActions $actions;
            final /* synthetic */ ModelRole $role;
            final /* synthetic */ ModelSetupUi $ui;

            C02661(ModelSetupUi modelSetupUi, ModelRole modelRole, RolePickerActions rolePickerActions) {
                this.$ui = modelSetupUi;
                this.$role = modelRole;
                this.$actions = rolePickerActions;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$2$lambda$1$lambda$0(boolean z, RolePickerActions rolePickerActions, ModelGroup modelGroup) {
                if (z) {
                    rolePickerActions.getChooseGroup().invoke(modelGroup.getId());
                }
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-296288692, i, -1, "com.wangzan101.mika.settings.ui.models.RolePickerContent.<anonymous>.<anonymous> (ModelsRolePicker.kt:75)");
                }
                List<ModelGroup> groups = this.$ui.getGroups();
                ModelSetupUi modelSetupUi = this.$ui;
                ModelRole modelRole = this.$role;
                final RolePickerActions rolePickerActions = this.$actions;
                int i2 = 0;
                for (Object obj : groups) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    final ModelGroup modelGroup = (ModelGroup) obj;
                    final boolean zUsable = modelSetupUi.usable(modelGroup, modelRole);
                    String name = modelGroup.getName();
                    boolean zAreEqual = Intrinsics.areEqual(modelSetupUi.getRoles().get(modelRole), new RoleChoice.Group(modelGroup.getId()));
                    boolean z = i2 == 0;
                    String strGroupCount = zUsable ? ModelsCopy.INSTANCE.groupCount(modelGroup.getEnabledMembers().size()) : modelRole == ModelRole.Vision ? ModelsCopy.INSTANCE.getGROUP_VISION_NEEDS_EYES() : ModelsCopy.INSTANCE.getGROUP_MAIN_NEEDS_TOOLS();
                    composer.startReplaceGroup(-1746271574);
                    boolean zChanged = composer.changed(zUsable) | composer.changed(rolePickerActions) | composer.changedInstance(modelGroup);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$RolePickerContent$1$1$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ModelsRolePickerKt.AnonymousClass1.C02661.invoke$lambda$2$lambda$1$lambda$0(zUsable, rolePickerActions, modelGroup);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue);
                    }
                    composer.endReplaceGroup();
                    RowsKt.RadioRow(name, zAreEqual, (Function0) objRememberedValue, strGroupCount, z, zUsable, null, null, null, null, null, composer, 0, 0, 1984);
                    i2 = i3;
                    modelSetupUi = modelSetupUi;
                    rolePickerActions = rolePickerActions;
                    modelRole = modelRole;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$RolePickerContent$1$3, reason: invalid class name */
        /* JADX INFO: compiled from: ModelsRolePicker.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass3 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ RolePickerActions $actions;
            final /* synthetic */ List<RoleChoice> $fixed;
            final /* synthetic */ ModelRole $role;
            final /* synthetic */ ModelSetupUi $ui;

            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass3(List<? extends RoleChoice> list, ModelSetupUi modelSetupUi, ModelRole modelRole, RolePickerActions rolePickerActions) {
                this.$fixed = list;
                this.$ui = modelSetupUi;
                this.$role = modelRole;
                this.$actions = rolePickerActions;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$2$lambda$1$lambda$0(RolePickerActions rolePickerActions, RoleChoice roleChoice) {
                rolePickerActions.getChoose().invoke(roleChoice);
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(351938765, i, -1, "com.wangzan101.mika.settings.ui.models.RolePickerContent.<anonymous>.<anonymous> (ModelsRolePicker.kt:92)");
                }
                List<RoleChoice> list = this.$fixed;
                ModelSetupUi modelSetupUi = this.$ui;
                ModelRole modelRole = this.$role;
                final RolePickerActions rolePickerActions = this.$actions;
                int i2 = 0;
                for (Object obj : list) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    final RoleChoice roleChoice = (RoleChoice) obj;
                    String strChoiceTitle = ModelsCopy.INSTANCE.choiceTitle(roleChoice);
                    boolean zAreEqual = Intrinsics.areEqual(modelSetupUi.getRoles().get(modelRole), roleChoice);
                    composer.startReplaceGroup(-1633490746);
                    boolean zChanged = composer.changed(rolePickerActions) | composer.changedInstance(roleChoice);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$RolePickerContent$1$3$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ModelsRolePickerKt.AnonymousClass1.AnonymousClass3.invoke$lambda$2$lambda$1$lambda$0(rolePickerActions, roleChoice);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue);
                    }
                    Function0 function0 = (Function0) objRememberedValue;
                    composer.endReplaceGroup();
                    RowsKt.RadioRow(strChoiceTitle, zAreEqual, function0, ModelsCopy.INSTANCE.choiceNote(modelRole, roleChoice), i2 == 0, false, null, null, null, null, null, composer, 0, 0, 2016);
                    i2 = i3;
                    modelSetupUi = modelSetupUi;
                    rolePickerActions = rolePickerActions;
                    modelRole = modelRole;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invoke$lambda$1$lambda$0(Function2 function2, ModelSetupUi modelSetupUi, ModelRole modelRole, String providerId, String model) {
            Intrinsics.checkNotNullParameter(providerId, "providerId");
            Intrinsics.checkNotNullParameter(model, "model");
            return function2 != null ? ((Boolean) function2.invoke(providerId, model)).booleanValue() : modelSetupUi.picked(modelRole, providerId, model);
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(449032359, i, -1, "com.wangzan101.mika.settings.ui.models.RolePickerContent.<anonymous> (ModelsRolePicker.kt:68)");
            }
            String strRoleHint = this.$hintOverride;
            if (strRoleHint == null) {
                strRoleHint = ModelsCopy.INSTANCE.roleHint(this.$role);
            }
            String str = strRoleHint;
            composer.startReplaceGroup(2023369813);
            if (str.length() > 0) {
                TextKt.m2375Text4IGK_g(str, PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(4), 0.0f, Dp.m6302constructorimpl(12), 5, null), this.$c.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composer, 48, 1572864, 65528);
            }
            composer.endReplaceGroup();
            composer.startReplaceGroup(2023375421);
            if (!this.$ui.getGroups().isEmpty()) {
                RowsKt.GroupLabel(ModelsCopy.INSTANCE.getGROUPS(), null, composer, 0, 2);
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-296288692, true, new C02661(this.$ui, this.$role, this.$actions), composer, 54), composer, 48, 1);
                Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null);
                final MikaColors mikaColors = this.$c;
                final RolePickerActions rolePickerActions = this.$actions;
                SurfacesKt.GroupCard(modifierM687paddingqDBjuR0$default, ComposableLambdaKt.rememberComposableLambda(1503214595, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt.RolePickerContent.1.2
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                        invoke(columnScope, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope GroupCard, Composer composer2, int i2) {
                        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                        if ((i2 & 17) == 16 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1503214595, i2, -1, "com.wangzan101.mika.settings.ui.models.RolePickerContent.<anonymous>.<anonymous> (ModelsRolePicker.kt:86)");
                        }
                        RowsKt.m9161ListRowkE2Emc(MikaIcons.INSTANCE.getPlus(), ModelsCopy.INSTANCE.getGROUPS(), null, true, mikaColors.getAccent(), TileTone.Accent, null, null, 0L, rolePickerActions.getManageGroups(), null, 0, null, null, composer2, 199686, 0, 15812);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), composer, 54, 0);
            }
            composer.endReplaceGroup();
            List<RoleChoice> listFixedChoices = ModelsRolePickerKt.fixedChoices(this.$role);
            composer.startReplaceGroup(2023405829);
            if (!listFixedChoices.isEmpty()) {
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(351938765, true, new AnonymousClass3(listFixedChoices, this.$ui, this.$role, this.$actions), composer, 54), composer, 48, 1);
            }
            composer.endReplaceGroup();
            composer.startReplaceGroup(2023419140);
            if (this.$clearAction != null) {
                final boolean z = this.$clearSelected;
                final Function0<Unit> function0 = this.$clearAction;
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1000166222, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt.RolePickerContent.1.4
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                        invoke(columnScope, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope GroupCard, Composer composer2, int i2) {
                        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                        if ((i2 & 17) == 16 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1000166222, i2, -1, "com.wangzan101.mika.settings.ui.models.RolePickerContent.<anonymous>.<anonymous> (ModelsRolePicker.kt:102)");
                        }
                        RowsKt.RadioRow(ModelsCopy.INSTANCE.getFALLBACK_CLEAR(), z, function0, null, true, false, null, null, null, null, null, composer2, CpioConstants.C_ISBLK, 0, 2024);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), composer, 48, 1);
            }
            composer.endReplaceGroup();
            List<Pair<Provider, List<ModelOption>>> list = this.$groups;
            Function2<String, String, Unit> pick = this.$actions.getPick();
            composer.startReplaceGroup(-1746271574);
            boolean zChanged = composer.changed(this.$pickedOverride) | composer.changedInstance(this.$ui) | composer.changed(this.$role.ordinal());
            final Function2<String, String, Boolean> function2 = this.$pickedOverride;
            final ModelSetupUi modelSetupUi = this.$ui;
            final ModelRole modelRole = this.$role;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$RolePickerContent$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return Boolean.valueOf(ModelsRolePickerKt.AnonymousClass1.invoke$lambda$1$lambda$0(function2, modelSetupUi, modelRole, (String) obj, (String) obj2));
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            Function2 function3 = (Function2) objRememberedValue;
            composer.endReplaceGroup();
            ModelsRolePickerKt.ModelPickerRows(list, pick, function3, this.$role == ModelRole.Vision, this.$exclude, this.$actions.getPickManual(), this.$ui.getManualPick(), this.$ui.getListing(), composer, 0, 0);
            composer.startReplaceGroup(2023439073);
            if (this.$providers.isEmpty()) {
                RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getROLE_EMPTY(), null, 0L, composer, 0, 6);
            }
            composer.endReplaceGroup();
            Modifier modifierM687paddingqDBjuR0$default2 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null);
            final MikaColors mikaColors2 = this.$c;
            final RolePickerActions rolePickerActions2 = this.$actions;
            SurfacesKt.GroupCard(modifierM687paddingqDBjuR0$default2, ComposableLambdaKt.rememberComposableLambda(-1880709510, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt.RolePickerContent.1.6
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                    invoke(columnScope, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope GroupCard, Composer composer2, int i2) {
                    Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                    if ((i2 & 17) == 16 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1880709510, i2, -1, "com.wangzan101.mika.settings.ui.models.RolePickerContent.<anonymous>.<anonymous> (ModelsRolePicker.kt:117)");
                    }
                    RowsKt.m9161ListRowkE2Emc(MikaIcons.INSTANCE.getPlus(), ModelsCopy.INSTANCE.getADD_PROVIDER(), null, true, mikaColors2.getAccent(), TileTone.Accent, null, null, 0L, rolePickerActions2.getAddProvider(), null, 0, null, null, composer2, 199686, 0, 15812);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer, 54), composer, 54, 0);
            RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getPICKER_NOTE(), null, 0L, composer, 0, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0123  */
    /* JADX WARN: Code duplicated, block: B:101:0x0126  */
    /* JADX WARN: Code duplicated, block: B:103:0x012a  */
    /* JADX WARN: Code duplicated, block: B:105:0x0131  */
    /* JADX WARN: Code duplicated, block: B:106:0x0137  */
    /* JADX WARN: Code duplicated, block: B:109:0x013f  */
    /* JADX WARN: Code duplicated, block: B:112:0x0163  */
    /* JADX WARN: Code duplicated, block: B:116:0x01a5 A[LOOP:0: B:114:0x019f->B:116:0x01a5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:119:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:121:0x022f  */
    /* JADX WARN: Code duplicated, block: B:124:0x023b  */
    /* JADX WARN: Code duplicated, block: B:125:0x023f  */
    /* JADX WARN: Code duplicated, block: B:128:0x0264  */
    /* JADX WARN: Code duplicated, block: B:130:0x0272  */
    /* JADX WARN: Code duplicated, block: B:133:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:135:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:137:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:141:0x0306  */
    /* JADX WARN: Code duplicated, block: B:144:0x032d  */
    /* JADX WARN: Code duplicated, block: B:146:0x033e  */
    /* JADX WARN: Code duplicated, block: B:147:0x0341  */
    /* JADX WARN: Code duplicated, block: B:151:0x0352  */
    /* JADX WARN: Code duplicated, block: B:154:0x0367  */
    /* JADX WARN: Code duplicated, block: B:159:0x037e  */
    /* JADX WARN: Code duplicated, block: B:164:0x0398  */
    /* JADX WARN: Code duplicated, block: B:166:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:167:0x0421  */
    /* JADX WARN: Code duplicated, block: B:169:0x042d  */
    /* JADX WARN: Code duplicated, block: B:172:0x045b  */
    /* JADX WARN: Code duplicated, block: B:174:0x0463  */
    /* JADX WARN: Code duplicated, block: B:175:0x047c  */
    /* JADX WARN: Code duplicated, block: B:177:0x0480  */
    /* JADX WARN: Code duplicated, block: B:178:0x04a1  */
    /* JADX WARN: Code duplicated, block: B:180:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:181:0x04c7  */
    /* JADX WARN: Code duplicated, block: B:186:0x04ea A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:190:0x0501  */
    /* JADX WARN: Code duplicated, block: B:194:0x0513  */
    /* JADX WARN: Code duplicated, block: B:204:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x0087  */
    /* JADX WARN: Code duplicated, block: B:47:0x008a  */
    /* JADX WARN: Code duplicated, block: B:49:0x008e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0096  */
    /* JADX WARN: Code duplicated, block: B:52:0x0099  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:60:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b5  */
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
    /* JADX WARN: Code duplicated, block: B:88:0x0102  */
    /* JADX WARN: Code duplicated, block: B:92:0x0115  */
    /* JADX WARN: Code duplicated, block: B:94:0x0118  */
    /* JADX WARN: Code duplicated, block: B:95:0x011b  */
    /* JADX WARN: Code duplicated, block: B:98:0x0120  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void ModelPickerRows(final List<? extends Pair<Provider, ? extends List<ModelOption>>> groups, final Function2<? super String, ? super String, Unit> pick, final Function2<? super String, ? super String, Boolean> isSelected, boolean z, Function2<? super String, ? super String, Boolean> function2, Function2<? super String, ? super String, Unit> function3, Map<String, ? extends ListState> map, Map<String, ? extends ListState> map2, Composer composer, final int i, final int i2) {
        int i3;
        int i4;
        Function2<? super String, ? super String, Boolean> function4;
        int i5;
        int i6;
        Function2<? super String, ? super String, Unit> function5;
        int i7;
        int i8;
        Map<String, ? extends ListState> mapEmptyMap;
        int i9;
        int i10;
        int i11;
        boolean z2;
        Function2<? super String, ? super String, Unit> function6;
        Map<String, ? extends ListState> mapEmptyMap2;
        MikaColors colors;
        Object objRememberedValue;
        Function2<? super String, ? super String, Boolean> function7;
        final MutableState mutableState;
        String string;
        Iterator<T> it;
        int size;
        Iterator<T> it2;
        boolean z3;
        final Function2<? super String, ? super String, Boolean> function8;
        final Map<String, ? extends ListState> map3;
        final boolean z4;
        final Function2<? super String, ? super String, Unit> function9;
        final Map<String, ? extends ListState> map4;
        Provider provider;
        ArrayList arrayList;
        ArrayList arrayList2;
        ListState listState;
        Map<String, ? extends ListState> map5;
        ListState listState2;
        Map<String, ? extends ListState> map6;
        char c;
        String str;
        Function2<? super String, ? super String, Boolean> function10;
        int currentCompositeKeyHash;
        Function0<ComposeUiNode> constructor;
        Composer composerM3335constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        boolean zChanged;
        Object objRememberedValue2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(groups, "groups");
        Intrinsics.checkNotNullParameter(pick, "pick");
        Intrinsics.checkNotNullParameter(isSelected, "isSelected");
        Composer composerStartRestartGroup = composer.startRestartGroup(332352874);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(groups) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(pick) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(isSelected) ? 256 : 128;
        }
        int i12 = i2 & 8;
        if (i12 == 0) {
            if ((i & 3072) == 0) {
                i3 |= composerStartRestartGroup.changed(z) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((i & CpioConstants.C_ISBLK) == 0) {
                    function4 = function2;
                    if (composerStartRestartGroup.changedInstance(function4)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 32;
                if (i6 != 0) {
                    if ((196608 & i) == 0) {
                        function5 = function3;
                        if (composerStartRestartGroup.changedInstance(function5)) {
                            i7 = 131072;
                        } else {
                            i7 = 65536;
                        }
                        i3 |= i7;
                    }
                    i8 = i2 & 64;
                    if (i8 != 0) {
                        i3 |= 1572864;
                        mapEmptyMap = map;
                    } else {
                        mapEmptyMap = map;
                        if ((i & 1572864) == 0) {
                            if (composerStartRestartGroup.changedInstance(mapEmptyMap)) {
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
                        if (composerStartRestartGroup.changedInstance(map2)) {
                            i11 = 8388608;
                        } else {
                            i11 = 4194304;
                        }
                        i3 |= i11;
                    }
                    if ((i3 & 4793491) == 4793490 || !composerStartRestartGroup.getSkipping()) {
                        if (i12 != 0) {
                            z2 = false;
                        } else {
                            z2 = z;
                        }
                        if (i4 != 0) {
                            function4 = null;
                        }
                        if (i6 != 0) {
                            function6 = null;
                        } else {
                            function6 = function5;
                        }
                        if (i8 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        }
                        if (i10 != 0) {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap2 = map2;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(332352874, i3, -1, "com.wangzan101.mika.settings.ui.models.ModelPickerRows (ModelsRolePicker.kt:134)");
                        }
                        colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                        Object[] objArr = new Object[0];
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ModelsRolePickerKt.ModelPickerRows$lambda$3$lambda$2();
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function7 = function4;
                        mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
                        string = StringsKt.trim((CharSequence) ModelPickerRows$lambda$4(mutableState)).toString();
                        composerStartRestartGroup.startReplaceGroup(1563549487);
                        List<? extends Pair<Provider, ? extends List<ModelOption>>> list = groups;
                        it = list.iterator();
                        size = 0;
                        while (it.hasNext()) {
                            size += ((List) ((Pair) it.next()).getSecond()).size();
                        }
                        if (size > 8) {
                            RowsKt.GroupLabel(ModelsCopy.INSTANCE.getPICK_FROM(), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), composerStartRestartGroup, 48, 0);
                            Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m6302constructorimpl(4), 7, null);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM687paddingqDBjuR0$default);
                            constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                            String strModelPickerRows$lambda$4 = ModelPickerRows$lambda$4(mutableState);
                            composerStartRestartGroup.startReplaceGroup(5004770);
                            zChanged = composerStartRestartGroup.changed(mutableState);
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (!zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$$ExternalSyntheticLambda5
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return ModelsRolePickerKt.ModelPickerRows$lambda$9$lambda$8$lambda$7(mutableState, (String) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            PagePartsKt.SearchField(strModelPickerRows$lambda$4, (Function1) objRememberedValue2, ModelsCopy.INSTANCE.getFILTER_HINT(), TestTagKt.testTag(Modifier.INSTANCE, "model-filter"), null, composerStartRestartGroup, 3072, 16);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        composerStartRestartGroup.startReplaceGroup(1563561406);
                        it2 = list.iterator();
                        z3 = false;
                        while (it2.hasNext()) {
                            Pair pair = (Pair) it2.next();
                            provider = (Provider) pair.component1();
                            List list2 = (List) pair.component2();
                            arrayList = new ArrayList();
                            for (Object obj : list2) {
                                ModelOption modelOption = (ModelOption) obj;
                                str = string;
                                if (str.length() == 0 && !StringsKt.contains((CharSequence) modelOption.getId(), (CharSequence) str, true)) {
                                    function10 = function7;
                                } else {
                                    function10 = function7;
                                    if (function10 != null || !function10.invoke(provider.getId(), modelOption.getId()).booleanValue()) {
                                        arrayList.add(obj);
                                    }
                                }
                                function7 = function10;
                            }
                            Function2<? super String, ? super String, Boolean> function11 = function7;
                            arrayList2 = arrayList;
                            if (arrayList2.isEmpty() || (string.length() <= 0 && function6 != null)) {
                                RowsKt.GroupLabel(ModelsCopy.INSTANCE.providerName(provider), null, composerStartRestartGroup, 0, 2);
                                listState = mapEmptyMap.get(provider.getId());
                                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(168146256, true, new ModelsRolePickerKt$ModelPickerRows$3$1(arrayList2, function6, provider, listState, isSelected, pick, z2), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                                map5 = mapEmptyMap2;
                                listState2 = map5.get(provider.getId());
                                if (listState instanceof ListState.Failed) {
                                    composerStartRestartGroup.startReplaceGroup(1572905877);
                                    map6 = map5;
                                    c = '0';
                                    RowsKt.m9157FooterNoteFNF3uiM(((ListState.Failed) listState).getMessage(), TestTagKt.testTag(Modifier.INSTANCE, "manual-model-failed"), colors.getBad(), composerStartRestartGroup, 48, 0);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else {
                                    map6 = map5;
                                    c = '0';
                                    if (!Intrinsics.areEqual(listState, ListState.Running.INSTANCE) && !arrayList2.isEmpty()) {
                                        composerStartRestartGroup.startReplaceGroup(1572911757);
                                        RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.getTESTING(), TestTagKt.testTag(Modifier.INSTANCE, "pick-probe-running"), 0L, composerStartRestartGroup, 48, 4);
                                        composerStartRestartGroup.endReplaceGroup();
                                    } else if (Intrinsics.areEqual(listState2, ListState.Running.INSTANCE)) {
                                        composerStartRestartGroup.startReplaceGroup(1572915457);
                                        RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getLISTING(), null, 0L, composerStartRestartGroup, 0, 6);
                                        composerStartRestartGroup.endReplaceGroup();
                                    } else if (listState2 instanceof ListState.Failed) {
                                        composerStartRestartGroup.startReplaceGroup(1572917794);
                                        RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.failed(((ListState.Failed) listState2).getMessage()), null, colors.getBad(), composerStartRestartGroup, 0, 2);
                                        composerStartRestartGroup.endReplaceGroup();
                                    } else if (arrayList2.size() > 80) {
                                        composerStartRestartGroup.startReplaceGroup(1572921145);
                                        RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.more(arrayList2.size() - 80), null, 0L, composerStartRestartGroup, 0, 6);
                                        composerStartRestartGroup.endReplaceGroup();
                                    } else {
                                        composerStartRestartGroup.startReplaceGroup(1515977055);
                                        composerStartRestartGroup.endReplaceGroup();
                                    }
                                }
                                z3 = true;
                            } else {
                                map6 = mapEmptyMap2;
                                c = '0';
                            }
                            function7 = function11;
                            mapEmptyMap2 = map6;
                        }
                        Function2<? super String, ? super String, Boolean> function12 = function7;
                        Map<String, ? extends ListState> map7 = mapEmptyMap2;
                        composerStartRestartGroup.endReplaceGroup();
                        if (string.length() > 0 && !z3) {
                            RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getNO_MATCH(), null, 0L, composerStartRestartGroup, 0, 6);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function8 = function12;
                        map3 = mapEmptyMap;
                        z4 = z2;
                        function9 = function6;
                        map4 = map7;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        z4 = z;
                        function8 = function4;
                        function9 = function5;
                        map3 = mapEmptyMap;
                        map4 = map2;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                return ModelsRolePickerKt.ModelPickerRows$lambda$12(groups, pick, isSelected, z4, function8, function9, map3, map4, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        });
                    }
                }
                i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                function5 = function3;
                i8 = i2 & 64;
                if (i8 != 0) {
                    i3 |= 1572864;
                    mapEmptyMap = map;
                } else {
                    mapEmptyMap = map;
                    if ((i & 1572864) == 0) {
                        if (composerStartRestartGroup.changedInstance(mapEmptyMap)) {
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
                    if (composerStartRestartGroup.changedInstance(map2)) {
                        i11 = 8388608;
                    } else {
                        i11 = 4194304;
                    }
                    i3 |= i11;
                }
                if ((i3 & 4793491) == 4793490) {
                    if (i12 != 0) {
                        z2 = false;
                    } else {
                        z2 = z;
                    }
                    if (i4 != 0) {
                        function4 = null;
                    }
                    if (i6 != 0) {
                        function6 = null;
                    } else {
                        function6 = function5;
                    }
                    if (i8 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    }
                    if (i10 != 0) {
                        mapEmptyMap2 = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap2 = map2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(332352874, i3, -1, "com.wangzan101.mika.settings.ui.models.ModelPickerRows (ModelsRolePicker.kt:134)");
                    }
                    colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    Object[] objArr2 = new Object[0];
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ModelsRolePickerKt.ModelPickerRows$lambda$3$lambda$2();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function7 = function4;
                    mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr2, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
                    string = StringsKt.trim((CharSequence) ModelPickerRows$lambda$4(mutableState)).toString();
                    composerStartRestartGroup.startReplaceGroup(1563549487);
                    List<? extends Pair<Provider, ? extends List<ModelOption>>> list3 = groups;
                    it = list3.iterator();
                    size = 0;
                    while (it.hasNext()) {
                        size += ((List) ((Pair) it.next()).getSecond()).size();
                    }
                    if (size > 8) {
                        RowsKt.GroupLabel(ModelsCopy.INSTANCE.getPICK_FROM(), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), composerStartRestartGroup, 48, 0);
                        Modifier modifierM687paddingqDBjuR0$default2 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m6302constructorimpl(4), 7, null);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM687paddingqDBjuR0$default2);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                        Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3335constructorimpl.getInserting()) {
                            composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        } else {
                            composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                        String strModelPickerRows$lambda$5 = ModelPickerRows$lambda$4(mutableState);
                        composerStartRestartGroup.startReplaceGroup(5004770);
                        zChanged = composerStartRestartGroup.changed(mutableState);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return ModelsRolePickerKt.ModelPickerRows$lambda$9$lambda$8$lambda$7(mutableState, (String) obj2);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return ModelsRolePickerKt.ModelPickerRows$lambda$9$lambda$8$lambda$7(mutableState, (String) obj2);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        PagePartsKt.SearchField(strModelPickerRows$lambda$5, (Function1) objRememberedValue2, ModelsCopy.INSTANCE.getFILTER_HINT(), TestTagKt.testTag(Modifier.INSTANCE, "model-filter"), null, composerStartRestartGroup, 3072, 16);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(1563561406);
                    it2 = list3.iterator();
                    z3 = false;
                    while (it2.hasNext()) {
                        Pair pair2 = (Pair) it2.next();
                        provider = (Provider) pair2.component1();
                        List list4 = (List) pair2.component2();
                        arrayList = new ArrayList();
                        while (r3.hasNext()) {
                            ModelOption modelOption2 = (ModelOption) obj;
                            str = string;
                            if (str.length() == 0) {
                                function10 = function7;
                                if (function10 != null) {
                                    arrayList.add(obj);
                                } else {
                                    arrayList.add(obj);
                                }
                            } else {
                                function10 = function7;
                            }
                            function7 = function10;
                        }
                        Function2<? super String, ? super String, Boolean> function13 = function7;
                        arrayList2 = arrayList;
                        if (arrayList2.isEmpty()) {
                            RowsKt.GroupLabel(ModelsCopy.INSTANCE.providerName(provider), null, composerStartRestartGroup, 0, 2);
                            listState = mapEmptyMap.get(provider.getId());
                            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(168146256, true, new ModelsRolePickerKt$ModelPickerRows$3$1(arrayList2, function6, provider, listState, isSelected, pick, z2), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                            map5 = mapEmptyMap2;
                            listState2 = map5.get(provider.getId());
                            if (listState instanceof ListState.Failed) {
                                composerStartRestartGroup.startReplaceGroup(1572905877);
                                map6 = map5;
                                c = '0';
                                RowsKt.m9157FooterNoteFNF3uiM(((ListState.Failed) listState).getMessage(), TestTagKt.testTag(Modifier.INSTANCE, "manual-model-failed"), colors.getBad(), composerStartRestartGroup, 48, 0);
                                composerStartRestartGroup.endReplaceGroup();
                            } else {
                                map6 = map5;
                                c = '0';
                                if (!Intrinsics.areEqual(listState, ListState.Running.INSTANCE)) {
                                    if (Intrinsics.areEqual(listState2, ListState.Running.INSTANCE)) {
                                        composerStartRestartGroup.startReplaceGroup(1572915457);
                                        RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getLISTING(), null, 0L, composerStartRestartGroup, 0, 6);
                                        composerStartRestartGroup.endReplaceGroup();
                                    } else if (listState2 instanceof ListState.Failed) {
                                        composerStartRestartGroup.startReplaceGroup(1572917794);
                                        RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.failed(((ListState.Failed) listState2).getMessage()), null, colors.getBad(), composerStartRestartGroup, 0, 2);
                                        composerStartRestartGroup.endReplaceGroup();
                                    } else if (arrayList2.size() > 80) {
                                        composerStartRestartGroup.startReplaceGroup(1572921145);
                                        RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.more(arrayList2.size() - 80), null, 0L, composerStartRestartGroup, 0, 6);
                                        composerStartRestartGroup.endReplaceGroup();
                                    } else {
                                        composerStartRestartGroup.startReplaceGroup(1515977055);
                                        composerStartRestartGroup.endReplaceGroup();
                                    }
                                } else if (Intrinsics.areEqual(listState2, ListState.Running.INSTANCE)) {
                                    composerStartRestartGroup.startReplaceGroup(1572915457);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getLISTING(), null, 0L, composerStartRestartGroup, 0, 6);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else if (listState2 instanceof ListState.Failed) {
                                    composerStartRestartGroup.startReplaceGroup(1572917794);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.failed(((ListState.Failed) listState2).getMessage()), null, colors.getBad(), composerStartRestartGroup, 0, 2);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else if (arrayList2.size() > 80) {
                                    composerStartRestartGroup.startReplaceGroup(1572921145);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.more(arrayList2.size() - 80), null, 0L, composerStartRestartGroup, 0, 6);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else {
                                    composerStartRestartGroup.startReplaceGroup(1515977055);
                                    composerStartRestartGroup.endReplaceGroup();
                                }
                            }
                            z3 = true;
                        } else {
                            RowsKt.GroupLabel(ModelsCopy.INSTANCE.providerName(provider), null, composerStartRestartGroup, 0, 2);
                            listState = mapEmptyMap.get(provider.getId());
                            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(168146256, true, new ModelsRolePickerKt$ModelPickerRows$3$1(arrayList2, function6, provider, listState, isSelected, pick, z2), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                            map5 = mapEmptyMap2;
                            listState2 = map5.get(provider.getId());
                            if (listState instanceof ListState.Failed) {
                                composerStartRestartGroup.startReplaceGroup(1572905877);
                                map6 = map5;
                                c = '0';
                                RowsKt.m9157FooterNoteFNF3uiM(((ListState.Failed) listState).getMessage(), TestTagKt.testTag(Modifier.INSTANCE, "manual-model-failed"), colors.getBad(), composerStartRestartGroup, 48, 0);
                                composerStartRestartGroup.endReplaceGroup();
                            } else {
                                map6 = map5;
                                c = '0';
                                if (!Intrinsics.areEqual(listState, ListState.Running.INSTANCE)) {
                                    if (Intrinsics.areEqual(listState2, ListState.Running.INSTANCE)) {
                                        composerStartRestartGroup.startReplaceGroup(1572915457);
                                        RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getLISTING(), null, 0L, composerStartRestartGroup, 0, 6);
                                        composerStartRestartGroup.endReplaceGroup();
                                    } else if (listState2 instanceof ListState.Failed) {
                                        composerStartRestartGroup.startReplaceGroup(1572917794);
                                        RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.failed(((ListState.Failed) listState2).getMessage()), null, colors.getBad(), composerStartRestartGroup, 0, 2);
                                        composerStartRestartGroup.endReplaceGroup();
                                    } else if (arrayList2.size() > 80) {
                                        composerStartRestartGroup.startReplaceGroup(1572921145);
                                        RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.more(arrayList2.size() - 80), null, 0L, composerStartRestartGroup, 0, 6);
                                        composerStartRestartGroup.endReplaceGroup();
                                    } else {
                                        composerStartRestartGroup.startReplaceGroup(1515977055);
                                        composerStartRestartGroup.endReplaceGroup();
                                    }
                                } else if (Intrinsics.areEqual(listState2, ListState.Running.INSTANCE)) {
                                    composerStartRestartGroup.startReplaceGroup(1572915457);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getLISTING(), null, 0L, composerStartRestartGroup, 0, 6);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else if (listState2 instanceof ListState.Failed) {
                                    composerStartRestartGroup.startReplaceGroup(1572917794);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.failed(((ListState.Failed) listState2).getMessage()), null, colors.getBad(), composerStartRestartGroup, 0, 2);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else if (arrayList2.size() > 80) {
                                    composerStartRestartGroup.startReplaceGroup(1572921145);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.more(arrayList2.size() - 80), null, 0L, composerStartRestartGroup, 0, 6);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else {
                                    composerStartRestartGroup.startReplaceGroup(1515977055);
                                    composerStartRestartGroup.endReplaceGroup();
                                }
                            }
                            z3 = true;
                        }
                        function7 = function13;
                        mapEmptyMap2 = map6;
                    }
                    Function2<? super String, ? super String, Boolean> function14 = function7;
                    Map<String, ? extends ListState> map8 = mapEmptyMap2;
                    composerStartRestartGroup.endReplaceGroup();
                    if (string.length() > 0) {
                        RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getNO_MATCH(), null, 0L, composerStartRestartGroup, 0, 6);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function8 = function14;
                    map3 = mapEmptyMap;
                    z4 = z2;
                    function9 = function6;
                    map4 = map8;
                } else {
                    if (i12 != 0) {
                        z2 = false;
                    } else {
                        z2 = z;
                    }
                    if (i4 != 0) {
                        function4 = null;
                    }
                    if (i6 != 0) {
                        function6 = null;
                    } else {
                        function6 = function5;
                    }
                    if (i8 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    }
                    if (i10 != 0) {
                        mapEmptyMap2 = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap2 = map2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(332352874, i3, -1, "com.wangzan101.mika.settings.ui.models.ModelPickerRows (ModelsRolePicker.kt:134)");
                    }
                    colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    Object[] objArr3 = new Object[0];
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ModelsRolePickerKt.ModelPickerRows$lambda$3$lambda$2();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function7 = function4;
                    mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr3, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
                    string = StringsKt.trim((CharSequence) ModelPickerRows$lambda$4(mutableState)).toString();
                    composerStartRestartGroup.startReplaceGroup(1563549487);
                    List<? extends Pair<Provider, ? extends List<ModelOption>>> list5 = groups;
                    it = list5.iterator();
                    size = 0;
                    while (it.hasNext()) {
                        size += ((List) ((Pair) it.next()).getSecond()).size();
                    }
                    if (size > 8) {
                        RowsKt.GroupLabel(ModelsCopy.INSTANCE.getPICK_FROM(), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), composerStartRestartGroup, 48, 0);
                        Modifier modifierM687paddingqDBjuR0$default3 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m6302constructorimpl(4), 7, null);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM687paddingqDBjuR0$default3);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                        Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3335constructorimpl.getInserting()) {
                            composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        } else {
                            composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                        String strModelPickerRows$lambda$6 = ModelPickerRows$lambda$4(mutableState);
                        composerStartRestartGroup.startReplaceGroup(5004770);
                        zChanged = composerStartRestartGroup.changed(mutableState);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return ModelsRolePickerKt.ModelPickerRows$lambda$9$lambda$8$lambda$7(mutableState, (String) obj2);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return ModelsRolePickerKt.ModelPickerRows$lambda$9$lambda$8$lambda$7(mutableState, (String) obj2);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        PagePartsKt.SearchField(strModelPickerRows$lambda$6, (Function1) objRememberedValue2, ModelsCopy.INSTANCE.getFILTER_HINT(), TestTagKt.testTag(Modifier.INSTANCE, "model-filter"), null, composerStartRestartGroup, 3072, 16);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(1563561406);
                    it2 = list5.iterator();
                    z3 = false;
                    while (it2.hasNext()) {
                        Pair pair3 = (Pair) it2.next();
                        provider = (Provider) pair3.component1();
                        List list6 = (List) pair3.component2();
                        arrayList = new ArrayList();
                        while (r3.hasNext()) {
                            ModelOption modelOption3 = (ModelOption) obj;
                            str = string;
                            if (str.length() == 0) {
                                function10 = function7;
                                if (function10 != null) {
                                    arrayList.add(obj);
                                } else {
                                    arrayList.add(obj);
                                }
                            } else {
                                function10 = function7;
                            }
                            function7 = function10;
                        }
                        Function2<? super String, ? super String, Boolean> function15 = function7;
                        arrayList2 = arrayList;
                        if (arrayList2.isEmpty()) {
                            RowsKt.GroupLabel(ModelsCopy.INSTANCE.providerName(provider), null, composerStartRestartGroup, 0, 2);
                            listState = mapEmptyMap.get(provider.getId());
                            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(168146256, true, new ModelsRolePickerKt$ModelPickerRows$3$1(arrayList2, function6, provider, listState, isSelected, pick, z2), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                            map5 = mapEmptyMap2;
                            listState2 = map5.get(provider.getId());
                            if (listState instanceof ListState.Failed) {
                                composerStartRestartGroup.startReplaceGroup(1572905877);
                                map6 = map5;
                                c = '0';
                                RowsKt.m9157FooterNoteFNF3uiM(((ListState.Failed) listState).getMessage(), TestTagKt.testTag(Modifier.INSTANCE, "manual-model-failed"), colors.getBad(), composerStartRestartGroup, 48, 0);
                                composerStartRestartGroup.endReplaceGroup();
                            } else {
                                map6 = map5;
                                c = '0';
                                if (!Intrinsics.areEqual(listState, ListState.Running.INSTANCE)) {
                                    if (Intrinsics.areEqual(listState2, ListState.Running.INSTANCE)) {
                                        composerStartRestartGroup.startReplaceGroup(1572915457);
                                        RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getLISTING(), null, 0L, composerStartRestartGroup, 0, 6);
                                        composerStartRestartGroup.endReplaceGroup();
                                    } else if (listState2 instanceof ListState.Failed) {
                                        composerStartRestartGroup.startReplaceGroup(1572917794);
                                        RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.failed(((ListState.Failed) listState2).getMessage()), null, colors.getBad(), composerStartRestartGroup, 0, 2);
                                        composerStartRestartGroup.endReplaceGroup();
                                    } else if (arrayList2.size() > 80) {
                                        composerStartRestartGroup.startReplaceGroup(1572921145);
                                        RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.more(arrayList2.size() - 80), null, 0L, composerStartRestartGroup, 0, 6);
                                        composerStartRestartGroup.endReplaceGroup();
                                    } else {
                                        composerStartRestartGroup.startReplaceGroup(1515977055);
                                        composerStartRestartGroup.endReplaceGroup();
                                    }
                                } else if (Intrinsics.areEqual(listState2, ListState.Running.INSTANCE)) {
                                    composerStartRestartGroup.startReplaceGroup(1572915457);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getLISTING(), null, 0L, composerStartRestartGroup, 0, 6);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else if (listState2 instanceof ListState.Failed) {
                                    composerStartRestartGroup.startReplaceGroup(1572917794);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.failed(((ListState.Failed) listState2).getMessage()), null, colors.getBad(), composerStartRestartGroup, 0, 2);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else if (arrayList2.size() > 80) {
                                    composerStartRestartGroup.startReplaceGroup(1572921145);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.more(arrayList2.size() - 80), null, 0L, composerStartRestartGroup, 0, 6);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else {
                                    composerStartRestartGroup.startReplaceGroup(1515977055);
                                    composerStartRestartGroup.endReplaceGroup();
                                }
                            }
                            z3 = true;
                        } else {
                            RowsKt.GroupLabel(ModelsCopy.INSTANCE.providerName(provider), null, composerStartRestartGroup, 0, 2);
                            listState = mapEmptyMap.get(provider.getId());
                            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(168146256, true, new ModelsRolePickerKt$ModelPickerRows$3$1(arrayList2, function6, provider, listState, isSelected, pick, z2), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                            map5 = mapEmptyMap2;
                            listState2 = map5.get(provider.getId());
                            if (listState instanceof ListState.Failed) {
                                composerStartRestartGroup.startReplaceGroup(1572905877);
                                map6 = map5;
                                c = '0';
                                RowsKt.m9157FooterNoteFNF3uiM(((ListState.Failed) listState).getMessage(), TestTagKt.testTag(Modifier.INSTANCE, "manual-model-failed"), colors.getBad(), composerStartRestartGroup, 48, 0);
                                composerStartRestartGroup.endReplaceGroup();
                            } else {
                                map6 = map5;
                                c = '0';
                                if (!Intrinsics.areEqual(listState, ListState.Running.INSTANCE)) {
                                    if (Intrinsics.areEqual(listState2, ListState.Running.INSTANCE)) {
                                        composerStartRestartGroup.startReplaceGroup(1572915457);
                                        RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getLISTING(), null, 0L, composerStartRestartGroup, 0, 6);
                                        composerStartRestartGroup.endReplaceGroup();
                                    } else if (listState2 instanceof ListState.Failed) {
                                        composerStartRestartGroup.startReplaceGroup(1572917794);
                                        RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.failed(((ListState.Failed) listState2).getMessage()), null, colors.getBad(), composerStartRestartGroup, 0, 2);
                                        composerStartRestartGroup.endReplaceGroup();
                                    } else if (arrayList2.size() > 80) {
                                        composerStartRestartGroup.startReplaceGroup(1572921145);
                                        RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.more(arrayList2.size() - 80), null, 0L, composerStartRestartGroup, 0, 6);
                                        composerStartRestartGroup.endReplaceGroup();
                                    } else {
                                        composerStartRestartGroup.startReplaceGroup(1515977055);
                                        composerStartRestartGroup.endReplaceGroup();
                                    }
                                } else if (Intrinsics.areEqual(listState2, ListState.Running.INSTANCE)) {
                                    composerStartRestartGroup.startReplaceGroup(1572915457);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getLISTING(), null, 0L, composerStartRestartGroup, 0, 6);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else if (listState2 instanceof ListState.Failed) {
                                    composerStartRestartGroup.startReplaceGroup(1572917794);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.failed(((ListState.Failed) listState2).getMessage()), null, colors.getBad(), composerStartRestartGroup, 0, 2);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else if (arrayList2.size() > 80) {
                                    composerStartRestartGroup.startReplaceGroup(1572921145);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.more(arrayList2.size() - 80), null, 0L, composerStartRestartGroup, 0, 6);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else {
                                    composerStartRestartGroup.startReplaceGroup(1515977055);
                                    composerStartRestartGroup.endReplaceGroup();
                                }
                            }
                            z3 = true;
                        }
                        function7 = function15;
                        mapEmptyMap2 = map6;
                    }
                    Function2<? super String, ? super String, Boolean> function16 = function7;
                    Map<String, ? extends ListState> map9 = mapEmptyMap2;
                    composerStartRestartGroup.endReplaceGroup();
                    if (string.length() > 0) {
                        RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getNO_MATCH(), null, 0L, composerStartRestartGroup, 0, 6);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function8 = function16;
                    map3 = mapEmptyMap;
                    z4 = z2;
                    function9 = function6;
                    map4 = map9;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return ModelsRolePickerKt.ModelPickerRows$lambda$12(groups, pick, isSelected, z4, function8, function9, map3, map4, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i3 |= CpioConstants.C_ISBLK;
            function4 = function2;
            i6 = i2 & 32;
            if (i6 != 0) {
                if ((196608 & i) == 0) {
                    function5 = function3;
                    if (composerStartRestartGroup.changedInstance(function5)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 64;
                if (i8 != 0) {
                    i3 |= 1572864;
                    mapEmptyMap = map;
                } else {
                    mapEmptyMap = map;
                    if ((i & 1572864) == 0) {
                        if (composerStartRestartGroup.changedInstance(mapEmptyMap)) {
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
                    if (composerStartRestartGroup.changedInstance(map2)) {
                        i11 = 8388608;
                    } else {
                        i11 = 4194304;
                    }
                    i3 |= i11;
                }
                if ((i3 & 4793491) == 4793490) {
                    if (i12 != 0) {
                        z2 = false;
                    } else {
                        z2 = z;
                    }
                    if (i4 != 0) {
                        function4 = null;
                    }
                    if (i6 != 0) {
                        function6 = null;
                    } else {
                        function6 = function5;
                    }
                    if (i8 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    }
                    if (i10 != 0) {
                        mapEmptyMap2 = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap2 = map2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(332352874, i3, -1, "com.wangzan101.mika.settings.ui.models.ModelPickerRows (ModelsRolePicker.kt:134)");
                    }
                    colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    Object[] objArr4 = new Object[0];
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ModelsRolePickerKt.ModelPickerRows$lambda$3$lambda$2();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function7 = function4;
                    mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr4, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
                    string = StringsKt.trim((CharSequence) ModelPickerRows$lambda$4(mutableState)).toString();
                    composerStartRestartGroup.startReplaceGroup(1563549487);
                    List<? extends Pair<Provider, ? extends List<ModelOption>>> list7 = groups;
                    it = list7.iterator();
                    size = 0;
                    while (it.hasNext()) {
                        size += ((List) ((Pair) it.next()).getSecond()).size();
                    }
                    if (size > 8) {
                        RowsKt.GroupLabel(ModelsCopy.INSTANCE.getPICK_FROM(), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), composerStartRestartGroup, 48, 0);
                        Modifier modifierM687paddingqDBjuR0$default4 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m6302constructorimpl(4), 7, null);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM687paddingqDBjuR0$default4);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                        Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3335constructorimpl.getInserting()) {
                            composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        } else {
                            composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
                        String strModelPickerRows$lambda$7 = ModelPickerRows$lambda$4(mutableState);
                        composerStartRestartGroup.startReplaceGroup(5004770);
                        zChanged = composerStartRestartGroup.changed(mutableState);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return ModelsRolePickerKt.ModelPickerRows$lambda$9$lambda$8$lambda$7(mutableState, (String) obj2);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return ModelsRolePickerKt.ModelPickerRows$lambda$9$lambda$8$lambda$7(mutableState, (String) obj2);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        PagePartsKt.SearchField(strModelPickerRows$lambda$7, (Function1) objRememberedValue2, ModelsCopy.INSTANCE.getFILTER_HINT(), TestTagKt.testTag(Modifier.INSTANCE, "model-filter"), null, composerStartRestartGroup, 3072, 16);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(1563561406);
                    it2 = list7.iterator();
                    z3 = false;
                    while (it2.hasNext()) {
                        Pair pair4 = (Pair) it2.next();
                        provider = (Provider) pair4.component1();
                        List list8 = (List) pair4.component2();
                        arrayList = new ArrayList();
                        while (r3.hasNext()) {
                            ModelOption modelOption4 = (ModelOption) obj;
                            str = string;
                            if (str.length() == 0) {
                                function10 = function7;
                                if (function10 != null) {
                                    arrayList.add(obj);
                                } else {
                                    arrayList.add(obj);
                                }
                            } else {
                                function10 = function7;
                            }
                            function7 = function10;
                        }
                        Function2<? super String, ? super String, Boolean> function17 = function7;
                        arrayList2 = arrayList;
                        if (arrayList2.isEmpty()) {
                            RowsKt.GroupLabel(ModelsCopy.INSTANCE.providerName(provider), null, composerStartRestartGroup, 0, 2);
                            listState = mapEmptyMap.get(provider.getId());
                            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(168146256, true, new ModelsRolePickerKt$ModelPickerRows$3$1(arrayList2, function6, provider, listState, isSelected, pick, z2), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                            map5 = mapEmptyMap2;
                            listState2 = map5.get(provider.getId());
                            if (listState instanceof ListState.Failed) {
                                composerStartRestartGroup.startReplaceGroup(1572905877);
                                map6 = map5;
                                c = '0';
                                RowsKt.m9157FooterNoteFNF3uiM(((ListState.Failed) listState).getMessage(), TestTagKt.testTag(Modifier.INSTANCE, "manual-model-failed"), colors.getBad(), composerStartRestartGroup, 48, 0);
                                composerStartRestartGroup.endReplaceGroup();
                            } else {
                                map6 = map5;
                                c = '0';
                                if (!Intrinsics.areEqual(listState, ListState.Running.INSTANCE)) {
                                    if (Intrinsics.areEqual(listState2, ListState.Running.INSTANCE)) {
                                        composerStartRestartGroup.startReplaceGroup(1572915457);
                                        RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getLISTING(), null, 0L, composerStartRestartGroup, 0, 6);
                                        composerStartRestartGroup.endReplaceGroup();
                                    } else if (listState2 instanceof ListState.Failed) {
                                        composerStartRestartGroup.startReplaceGroup(1572917794);
                                        RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.failed(((ListState.Failed) listState2).getMessage()), null, colors.getBad(), composerStartRestartGroup, 0, 2);
                                        composerStartRestartGroup.endReplaceGroup();
                                    } else if (arrayList2.size() > 80) {
                                        composerStartRestartGroup.startReplaceGroup(1572921145);
                                        RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.more(arrayList2.size() - 80), null, 0L, composerStartRestartGroup, 0, 6);
                                        composerStartRestartGroup.endReplaceGroup();
                                    } else {
                                        composerStartRestartGroup.startReplaceGroup(1515977055);
                                        composerStartRestartGroup.endReplaceGroup();
                                    }
                                } else if (Intrinsics.areEqual(listState2, ListState.Running.INSTANCE)) {
                                    composerStartRestartGroup.startReplaceGroup(1572915457);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getLISTING(), null, 0L, composerStartRestartGroup, 0, 6);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else if (listState2 instanceof ListState.Failed) {
                                    composerStartRestartGroup.startReplaceGroup(1572917794);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.failed(((ListState.Failed) listState2).getMessage()), null, colors.getBad(), composerStartRestartGroup, 0, 2);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else if (arrayList2.size() > 80) {
                                    composerStartRestartGroup.startReplaceGroup(1572921145);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.more(arrayList2.size() - 80), null, 0L, composerStartRestartGroup, 0, 6);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else {
                                    composerStartRestartGroup.startReplaceGroup(1515977055);
                                    composerStartRestartGroup.endReplaceGroup();
                                }
                            }
                            z3 = true;
                        } else {
                            RowsKt.GroupLabel(ModelsCopy.INSTANCE.providerName(provider), null, composerStartRestartGroup, 0, 2);
                            listState = mapEmptyMap.get(provider.getId());
                            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(168146256, true, new ModelsRolePickerKt$ModelPickerRows$3$1(arrayList2, function6, provider, listState, isSelected, pick, z2), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                            map5 = mapEmptyMap2;
                            listState2 = map5.get(provider.getId());
                            if (listState instanceof ListState.Failed) {
                                composerStartRestartGroup.startReplaceGroup(1572905877);
                                map6 = map5;
                                c = '0';
                                RowsKt.m9157FooterNoteFNF3uiM(((ListState.Failed) listState).getMessage(), TestTagKt.testTag(Modifier.INSTANCE, "manual-model-failed"), colors.getBad(), composerStartRestartGroup, 48, 0);
                                composerStartRestartGroup.endReplaceGroup();
                            } else {
                                map6 = map5;
                                c = '0';
                                if (!Intrinsics.areEqual(listState, ListState.Running.INSTANCE)) {
                                    if (Intrinsics.areEqual(listState2, ListState.Running.INSTANCE)) {
                                        composerStartRestartGroup.startReplaceGroup(1572915457);
                                        RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getLISTING(), null, 0L, composerStartRestartGroup, 0, 6);
                                        composerStartRestartGroup.endReplaceGroup();
                                    } else if (listState2 instanceof ListState.Failed) {
                                        composerStartRestartGroup.startReplaceGroup(1572917794);
                                        RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.failed(((ListState.Failed) listState2).getMessage()), null, colors.getBad(), composerStartRestartGroup, 0, 2);
                                        composerStartRestartGroup.endReplaceGroup();
                                    } else if (arrayList2.size() > 80) {
                                        composerStartRestartGroup.startReplaceGroup(1572921145);
                                        RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.more(arrayList2.size() - 80), null, 0L, composerStartRestartGroup, 0, 6);
                                        composerStartRestartGroup.endReplaceGroup();
                                    } else {
                                        composerStartRestartGroup.startReplaceGroup(1515977055);
                                        composerStartRestartGroup.endReplaceGroup();
                                    }
                                } else if (Intrinsics.areEqual(listState2, ListState.Running.INSTANCE)) {
                                    composerStartRestartGroup.startReplaceGroup(1572915457);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getLISTING(), null, 0L, composerStartRestartGroup, 0, 6);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else if (listState2 instanceof ListState.Failed) {
                                    composerStartRestartGroup.startReplaceGroup(1572917794);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.failed(((ListState.Failed) listState2).getMessage()), null, colors.getBad(), composerStartRestartGroup, 0, 2);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else if (arrayList2.size() > 80) {
                                    composerStartRestartGroup.startReplaceGroup(1572921145);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.more(arrayList2.size() - 80), null, 0L, composerStartRestartGroup, 0, 6);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else {
                                    composerStartRestartGroup.startReplaceGroup(1515977055);
                                    composerStartRestartGroup.endReplaceGroup();
                                }
                            }
                            z3 = true;
                        }
                        function7 = function17;
                        mapEmptyMap2 = map6;
                    }
                    Function2<? super String, ? super String, Boolean> function18 = function7;
                    Map<String, ? extends ListState> map10 = mapEmptyMap2;
                    composerStartRestartGroup.endReplaceGroup();
                    if (string.length() > 0) {
                        RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getNO_MATCH(), null, 0L, composerStartRestartGroup, 0, 6);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function8 = function18;
                    map3 = mapEmptyMap;
                    z4 = z2;
                    function9 = function6;
                    map4 = map10;
                } else {
                    if (i12 != 0) {
                        z2 = false;
                    } else {
                        z2 = z;
                    }
                    if (i4 != 0) {
                        function4 = null;
                    }
                    if (i6 != 0) {
                        function6 = null;
                    } else {
                        function6 = function5;
                    }
                    if (i8 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    }
                    if (i10 != 0) {
                        mapEmptyMap2 = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap2 = map2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(332352874, i3, -1, "com.wangzan101.mika.settings.ui.models.ModelPickerRows (ModelsRolePicker.kt:134)");
                    }
                    colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    Object[] objArr5 = new Object[0];
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ModelsRolePickerKt.ModelPickerRows$lambda$3$lambda$2();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function7 = function4;
                    mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr5, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
                    string = StringsKt.trim((CharSequence) ModelPickerRows$lambda$4(mutableState)).toString();
                    composerStartRestartGroup.startReplaceGroup(1563549487);
                    List<? extends Pair<Provider, ? extends List<ModelOption>>> list9 = groups;
                    it = list9.iterator();
                    size = 0;
                    while (it.hasNext()) {
                        size += ((List) ((Pair) it.next()).getSecond()).size();
                    }
                    if (size > 8) {
                        RowsKt.GroupLabel(ModelsCopy.INSTANCE.getPICK_FROM(), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), composerStartRestartGroup, 48, 0);
                        Modifier modifierM687paddingqDBjuR0$default5 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m6302constructorimpl(4), 7, null);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy5 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM687paddingqDBjuR0$default5);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                        Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3335constructorimpl.getInserting()) {
                            composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        } else {
                            composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.INSTANCE;
                        String strModelPickerRows$lambda$8 = ModelPickerRows$lambda$4(mutableState);
                        composerStartRestartGroup.startReplaceGroup(5004770);
                        zChanged = composerStartRestartGroup.changed(mutableState);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return ModelsRolePickerKt.ModelPickerRows$lambda$9$lambda$8$lambda$7(mutableState, (String) obj2);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return ModelsRolePickerKt.ModelPickerRows$lambda$9$lambda$8$lambda$7(mutableState, (String) obj2);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        PagePartsKt.SearchField(strModelPickerRows$lambda$8, (Function1) objRememberedValue2, ModelsCopy.INSTANCE.getFILTER_HINT(), TestTagKt.testTag(Modifier.INSTANCE, "model-filter"), null, composerStartRestartGroup, 3072, 16);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(1563561406);
                    it2 = list9.iterator();
                    z3 = false;
                    while (it2.hasNext()) {
                        Pair pair5 = (Pair) it2.next();
                        provider = (Provider) pair5.component1();
                        List list10 = (List) pair5.component2();
                        arrayList = new ArrayList();
                        while (r3.hasNext()) {
                            ModelOption modelOption5 = (ModelOption) obj;
                            str = string;
                            if (str.length() == 0) {
                                function10 = function7;
                                if (function10 != null) {
                                    arrayList.add(obj);
                                } else {
                                    arrayList.add(obj);
                                }
                            } else {
                                function10 = function7;
                            }
                            function7 = function10;
                        }
                        Function2<? super String, ? super String, Boolean> function19 = function7;
                        arrayList2 = arrayList;
                        if (arrayList2.isEmpty()) {
                            RowsKt.GroupLabel(ModelsCopy.INSTANCE.providerName(provider), null, composerStartRestartGroup, 0, 2);
                            listState = mapEmptyMap.get(provider.getId());
                            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(168146256, true, new ModelsRolePickerKt$ModelPickerRows$3$1(arrayList2, function6, provider, listState, isSelected, pick, z2), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                            map5 = mapEmptyMap2;
                            listState2 = map5.get(provider.getId());
                            if (listState instanceof ListState.Failed) {
                                composerStartRestartGroup.startReplaceGroup(1572905877);
                                map6 = map5;
                                c = '0';
                                RowsKt.m9157FooterNoteFNF3uiM(((ListState.Failed) listState).getMessage(), TestTagKt.testTag(Modifier.INSTANCE, "manual-model-failed"), colors.getBad(), composerStartRestartGroup, 48, 0);
                                composerStartRestartGroup.endReplaceGroup();
                            } else {
                                map6 = map5;
                                c = '0';
                                if (!Intrinsics.areEqual(listState, ListState.Running.INSTANCE)) {
                                    if (Intrinsics.areEqual(listState2, ListState.Running.INSTANCE)) {
                                        composerStartRestartGroup.startReplaceGroup(1572915457);
                                        RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getLISTING(), null, 0L, composerStartRestartGroup, 0, 6);
                                        composerStartRestartGroup.endReplaceGroup();
                                    } else if (listState2 instanceof ListState.Failed) {
                                        composerStartRestartGroup.startReplaceGroup(1572917794);
                                        RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.failed(((ListState.Failed) listState2).getMessage()), null, colors.getBad(), composerStartRestartGroup, 0, 2);
                                        composerStartRestartGroup.endReplaceGroup();
                                    } else if (arrayList2.size() > 80) {
                                        composerStartRestartGroup.startReplaceGroup(1572921145);
                                        RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.more(arrayList2.size() - 80), null, 0L, composerStartRestartGroup, 0, 6);
                                        composerStartRestartGroup.endReplaceGroup();
                                    } else {
                                        composerStartRestartGroup.startReplaceGroup(1515977055);
                                        composerStartRestartGroup.endReplaceGroup();
                                    }
                                } else if (Intrinsics.areEqual(listState2, ListState.Running.INSTANCE)) {
                                    composerStartRestartGroup.startReplaceGroup(1572915457);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getLISTING(), null, 0L, composerStartRestartGroup, 0, 6);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else if (listState2 instanceof ListState.Failed) {
                                    composerStartRestartGroup.startReplaceGroup(1572917794);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.failed(((ListState.Failed) listState2).getMessage()), null, colors.getBad(), composerStartRestartGroup, 0, 2);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else if (arrayList2.size() > 80) {
                                    composerStartRestartGroup.startReplaceGroup(1572921145);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.more(arrayList2.size() - 80), null, 0L, composerStartRestartGroup, 0, 6);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else {
                                    composerStartRestartGroup.startReplaceGroup(1515977055);
                                    composerStartRestartGroup.endReplaceGroup();
                                }
                            }
                            z3 = true;
                        } else {
                            RowsKt.GroupLabel(ModelsCopy.INSTANCE.providerName(provider), null, composerStartRestartGroup, 0, 2);
                            listState = mapEmptyMap.get(provider.getId());
                            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(168146256, true, new ModelsRolePickerKt$ModelPickerRows$3$1(arrayList2, function6, provider, listState, isSelected, pick, z2), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                            map5 = mapEmptyMap2;
                            listState2 = map5.get(provider.getId());
                            if (listState instanceof ListState.Failed) {
                                composerStartRestartGroup.startReplaceGroup(1572905877);
                                map6 = map5;
                                c = '0';
                                RowsKt.m9157FooterNoteFNF3uiM(((ListState.Failed) listState).getMessage(), TestTagKt.testTag(Modifier.INSTANCE, "manual-model-failed"), colors.getBad(), composerStartRestartGroup, 48, 0);
                                composerStartRestartGroup.endReplaceGroup();
                            } else {
                                map6 = map5;
                                c = '0';
                                if (!Intrinsics.areEqual(listState, ListState.Running.INSTANCE)) {
                                    if (Intrinsics.areEqual(listState2, ListState.Running.INSTANCE)) {
                                        composerStartRestartGroup.startReplaceGroup(1572915457);
                                        RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getLISTING(), null, 0L, composerStartRestartGroup, 0, 6);
                                        composerStartRestartGroup.endReplaceGroup();
                                    } else if (listState2 instanceof ListState.Failed) {
                                        composerStartRestartGroup.startReplaceGroup(1572917794);
                                        RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.failed(((ListState.Failed) listState2).getMessage()), null, colors.getBad(), composerStartRestartGroup, 0, 2);
                                        composerStartRestartGroup.endReplaceGroup();
                                    } else if (arrayList2.size() > 80) {
                                        composerStartRestartGroup.startReplaceGroup(1572921145);
                                        RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.more(arrayList2.size() - 80), null, 0L, composerStartRestartGroup, 0, 6);
                                        composerStartRestartGroup.endReplaceGroup();
                                    } else {
                                        composerStartRestartGroup.startReplaceGroup(1515977055);
                                        composerStartRestartGroup.endReplaceGroup();
                                    }
                                } else if (Intrinsics.areEqual(listState2, ListState.Running.INSTANCE)) {
                                    composerStartRestartGroup.startReplaceGroup(1572915457);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getLISTING(), null, 0L, composerStartRestartGroup, 0, 6);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else if (listState2 instanceof ListState.Failed) {
                                    composerStartRestartGroup.startReplaceGroup(1572917794);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.failed(((ListState.Failed) listState2).getMessage()), null, colors.getBad(), composerStartRestartGroup, 0, 2);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else if (arrayList2.size() > 80) {
                                    composerStartRestartGroup.startReplaceGroup(1572921145);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.more(arrayList2.size() - 80), null, 0L, composerStartRestartGroup, 0, 6);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else {
                                    composerStartRestartGroup.startReplaceGroup(1515977055);
                                    composerStartRestartGroup.endReplaceGroup();
                                }
                            }
                            z3 = true;
                        }
                        function7 = function19;
                        mapEmptyMap2 = map6;
                    }
                    Function2<? super String, ? super String, Boolean> function110 = function7;
                    Map<String, ? extends ListState> map11 = mapEmptyMap2;
                    composerStartRestartGroup.endReplaceGroup();
                    if (string.length() > 0) {
                        RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getNO_MATCH(), null, 0L, composerStartRestartGroup, 0, 6);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function8 = function110;
                    map3 = mapEmptyMap;
                    z4 = z2;
                    function9 = function6;
                    map4 = map11;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return ModelsRolePickerKt.ModelPickerRows$lambda$12(groups, pick, isSelected, z4, function8, function9, map3, map4, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            function5 = function3;
            i8 = i2 & 64;
            if (i8 != 0) {
                i3 |= 1572864;
                mapEmptyMap = map;
            } else {
                mapEmptyMap = map;
                if ((i & 1572864) == 0) {
                    if (composerStartRestartGroup.changedInstance(mapEmptyMap)) {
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
                if (composerStartRestartGroup.changedInstance(map2)) {
                    i11 = 8388608;
                } else {
                    i11 = 4194304;
                }
                i3 |= i11;
            }
            if ((i3 & 4793491) == 4793490) {
                if (i12 != 0) {
                    z2 = false;
                } else {
                    z2 = z;
                }
                if (i4 != 0) {
                    function4 = null;
                }
                if (i6 != 0) {
                    function6 = null;
                } else {
                    function6 = function5;
                }
                if (i8 != 0) {
                    mapEmptyMap = MapsKt.emptyMap();
                }
                if (i10 != 0) {
                    mapEmptyMap2 = MapsKt.emptyMap();
                } else {
                    mapEmptyMap2 = map2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(332352874, i3, -1, "com.wangzan101.mika.settings.ui.models.ModelPickerRows (ModelsRolePicker.kt:134)");
                }
                colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                Object[] objArr6 = new Object[0];
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ModelsRolePickerKt.ModelPickerRows$lambda$3$lambda$2();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                function7 = function4;
                mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr6, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
                string = StringsKt.trim((CharSequence) ModelPickerRows$lambda$4(mutableState)).toString();
                composerStartRestartGroup.startReplaceGroup(1563549487);
                List<? extends Pair<Provider, ? extends List<ModelOption>>> list11 = groups;
                it = list11.iterator();
                size = 0;
                while (it.hasNext()) {
                    size += ((List) ((Pair) it.next()).getSecond()).size();
                }
                if (size > 8) {
                    RowsKt.GroupLabel(ModelsCopy.INSTANCE.getPICK_FROM(), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), composerStartRestartGroup, 48, 0);
                    Modifier modifierM687paddingqDBjuR0$default6 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m6302constructorimpl(4), 7, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy6 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap6 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM687paddingqDBjuR0$default6);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl.getInserting()) {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.INSTANCE;
                    String strModelPickerRows$lambda$9 = ModelPickerRows$lambda$4(mutableState);
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    zChanged = composerStartRestartGroup.changed(mutableState);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return ModelsRolePickerKt.ModelPickerRows$lambda$9$lambda$8$lambda$7(mutableState, (String) obj2);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return ModelsRolePickerKt.ModelPickerRows$lambda$9$lambda$8$lambda$7(mutableState, (String) obj2);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    PagePartsKt.SearchField(strModelPickerRows$lambda$9, (Function1) objRememberedValue2, ModelsCopy.INSTANCE.getFILTER_HINT(), TestTagKt.testTag(Modifier.INSTANCE, "model-filter"), null, composerStartRestartGroup, 3072, 16);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1563561406);
                it2 = list11.iterator();
                z3 = false;
                while (it2.hasNext()) {
                    Pair pair6 = (Pair) it2.next();
                    provider = (Provider) pair6.component1();
                    List list12 = (List) pair6.component2();
                    arrayList = new ArrayList();
                    while (r3.hasNext()) {
                        ModelOption modelOption6 = (ModelOption) obj;
                        str = string;
                        if (str.length() == 0) {
                            function10 = function7;
                            if (function10 != null) {
                                arrayList.add(obj);
                            } else {
                                arrayList.add(obj);
                            }
                        } else {
                            function10 = function7;
                        }
                        function7 = function10;
                    }
                    Function2<? super String, ? super String, Boolean> function111 = function7;
                    arrayList2 = arrayList;
                    if (arrayList2.isEmpty()) {
                        RowsKt.GroupLabel(ModelsCopy.INSTANCE.providerName(provider), null, composerStartRestartGroup, 0, 2);
                        listState = mapEmptyMap.get(provider.getId());
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(168146256, true, new ModelsRolePickerKt$ModelPickerRows$3$1(arrayList2, function6, provider, listState, isSelected, pick, z2), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                        map5 = mapEmptyMap2;
                        listState2 = map5.get(provider.getId());
                        if (listState instanceof ListState.Failed) {
                            composerStartRestartGroup.startReplaceGroup(1572905877);
                            map6 = map5;
                            c = '0';
                            RowsKt.m9157FooterNoteFNF3uiM(((ListState.Failed) listState).getMessage(), TestTagKt.testTag(Modifier.INSTANCE, "manual-model-failed"), colors.getBad(), composerStartRestartGroup, 48, 0);
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            map6 = map5;
                            c = '0';
                            if (!Intrinsics.areEqual(listState, ListState.Running.INSTANCE)) {
                                if (Intrinsics.areEqual(listState2, ListState.Running.INSTANCE)) {
                                    composerStartRestartGroup.startReplaceGroup(1572915457);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getLISTING(), null, 0L, composerStartRestartGroup, 0, 6);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else if (listState2 instanceof ListState.Failed) {
                                    composerStartRestartGroup.startReplaceGroup(1572917794);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.failed(((ListState.Failed) listState2).getMessage()), null, colors.getBad(), composerStartRestartGroup, 0, 2);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else if (arrayList2.size() > 80) {
                                    composerStartRestartGroup.startReplaceGroup(1572921145);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.more(arrayList2.size() - 80), null, 0L, composerStartRestartGroup, 0, 6);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else {
                                    composerStartRestartGroup.startReplaceGroup(1515977055);
                                    composerStartRestartGroup.endReplaceGroup();
                                }
                            } else if (Intrinsics.areEqual(listState2, ListState.Running.INSTANCE)) {
                                composerStartRestartGroup.startReplaceGroup(1572915457);
                                RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getLISTING(), null, 0L, composerStartRestartGroup, 0, 6);
                                composerStartRestartGroup.endReplaceGroup();
                            } else if (listState2 instanceof ListState.Failed) {
                                composerStartRestartGroup.startReplaceGroup(1572917794);
                                RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.failed(((ListState.Failed) listState2).getMessage()), null, colors.getBad(), composerStartRestartGroup, 0, 2);
                                composerStartRestartGroup.endReplaceGroup();
                            } else if (arrayList2.size() > 80) {
                                composerStartRestartGroup.startReplaceGroup(1572921145);
                                RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.more(arrayList2.size() - 80), null, 0L, composerStartRestartGroup, 0, 6);
                                composerStartRestartGroup.endReplaceGroup();
                            } else {
                                composerStartRestartGroup.startReplaceGroup(1515977055);
                                composerStartRestartGroup.endReplaceGroup();
                            }
                        }
                        z3 = true;
                    } else {
                        RowsKt.GroupLabel(ModelsCopy.INSTANCE.providerName(provider), null, composerStartRestartGroup, 0, 2);
                        listState = mapEmptyMap.get(provider.getId());
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(168146256, true, new ModelsRolePickerKt$ModelPickerRows$3$1(arrayList2, function6, provider, listState, isSelected, pick, z2), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                        map5 = mapEmptyMap2;
                        listState2 = map5.get(provider.getId());
                        if (listState instanceof ListState.Failed) {
                            composerStartRestartGroup.startReplaceGroup(1572905877);
                            map6 = map5;
                            c = '0';
                            RowsKt.m9157FooterNoteFNF3uiM(((ListState.Failed) listState).getMessage(), TestTagKt.testTag(Modifier.INSTANCE, "manual-model-failed"), colors.getBad(), composerStartRestartGroup, 48, 0);
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            map6 = map5;
                            c = '0';
                            if (!Intrinsics.areEqual(listState, ListState.Running.INSTANCE)) {
                                if (Intrinsics.areEqual(listState2, ListState.Running.INSTANCE)) {
                                    composerStartRestartGroup.startReplaceGroup(1572915457);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getLISTING(), null, 0L, composerStartRestartGroup, 0, 6);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else if (listState2 instanceof ListState.Failed) {
                                    composerStartRestartGroup.startReplaceGroup(1572917794);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.failed(((ListState.Failed) listState2).getMessage()), null, colors.getBad(), composerStartRestartGroup, 0, 2);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else if (arrayList2.size() > 80) {
                                    composerStartRestartGroup.startReplaceGroup(1572921145);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.more(arrayList2.size() - 80), null, 0L, composerStartRestartGroup, 0, 6);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else {
                                    composerStartRestartGroup.startReplaceGroup(1515977055);
                                    composerStartRestartGroup.endReplaceGroup();
                                }
                            } else if (Intrinsics.areEqual(listState2, ListState.Running.INSTANCE)) {
                                composerStartRestartGroup.startReplaceGroup(1572915457);
                                RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getLISTING(), null, 0L, composerStartRestartGroup, 0, 6);
                                composerStartRestartGroup.endReplaceGroup();
                            } else if (listState2 instanceof ListState.Failed) {
                                composerStartRestartGroup.startReplaceGroup(1572917794);
                                RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.failed(((ListState.Failed) listState2).getMessage()), null, colors.getBad(), composerStartRestartGroup, 0, 2);
                                composerStartRestartGroup.endReplaceGroup();
                            } else if (arrayList2.size() > 80) {
                                composerStartRestartGroup.startReplaceGroup(1572921145);
                                RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.more(arrayList2.size() - 80), null, 0L, composerStartRestartGroup, 0, 6);
                                composerStartRestartGroup.endReplaceGroup();
                            } else {
                                composerStartRestartGroup.startReplaceGroup(1515977055);
                                composerStartRestartGroup.endReplaceGroup();
                            }
                        }
                        z3 = true;
                    }
                    function7 = function111;
                    mapEmptyMap2 = map6;
                }
                Function2<? super String, ? super String, Boolean> function112 = function7;
                Map<String, ? extends ListState> map12 = mapEmptyMap2;
                composerStartRestartGroup.endReplaceGroup();
                if (string.length() > 0) {
                    RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getNO_MATCH(), null, 0L, composerStartRestartGroup, 0, 6);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function8 = function112;
                map3 = mapEmptyMap;
                z4 = z2;
                function9 = function6;
                map4 = map12;
            } else {
                if (i12 != 0) {
                    z2 = false;
                } else {
                    z2 = z;
                }
                if (i4 != 0) {
                    function4 = null;
                }
                if (i6 != 0) {
                    function6 = null;
                } else {
                    function6 = function5;
                }
                if (i8 != 0) {
                    mapEmptyMap = MapsKt.emptyMap();
                }
                if (i10 != 0) {
                    mapEmptyMap2 = MapsKt.emptyMap();
                } else {
                    mapEmptyMap2 = map2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(332352874, i3, -1, "com.wangzan101.mika.settings.ui.models.ModelPickerRows (ModelsRolePicker.kt:134)");
                }
                colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                Object[] objArr7 = new Object[0];
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ModelsRolePickerKt.ModelPickerRows$lambda$3$lambda$2();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                function7 = function4;
                mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr7, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
                string = StringsKt.trim((CharSequence) ModelPickerRows$lambda$4(mutableState)).toString();
                composerStartRestartGroup.startReplaceGroup(1563549487);
                List<? extends Pair<Provider, ? extends List<ModelOption>>> list13 = groups;
                it = list13.iterator();
                size = 0;
                while (it.hasNext()) {
                    size += ((List) ((Pair) it.next()).getSecond()).size();
                }
                if (size > 8) {
                    RowsKt.GroupLabel(ModelsCopy.INSTANCE.getPICK_FROM(), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), composerStartRestartGroup, 48, 0);
                    Modifier modifierM687paddingqDBjuR0$default7 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m6302constructorimpl(4), 7, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy7 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap7 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM687paddingqDBjuR0$default7);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl.getInserting()) {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance7 = BoxScopeInstance.INSTANCE;
                    String strModelPickerRows$lambda$10 = ModelPickerRows$lambda$4(mutableState);
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    zChanged = composerStartRestartGroup.changed(mutableState);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return ModelsRolePickerKt.ModelPickerRows$lambda$9$lambda$8$lambda$7(mutableState, (String) obj2);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return ModelsRolePickerKt.ModelPickerRows$lambda$9$lambda$8$lambda$7(mutableState, (String) obj2);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    PagePartsKt.SearchField(strModelPickerRows$lambda$10, (Function1) objRememberedValue2, ModelsCopy.INSTANCE.getFILTER_HINT(), TestTagKt.testTag(Modifier.INSTANCE, "model-filter"), null, composerStartRestartGroup, 3072, 16);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1563561406);
                it2 = list13.iterator();
                z3 = false;
                while (it2.hasNext()) {
                    Pair pair7 = (Pair) it2.next();
                    provider = (Provider) pair7.component1();
                    List list14 = (List) pair7.component2();
                    arrayList = new ArrayList();
                    while (r3.hasNext()) {
                        ModelOption modelOption7 = (ModelOption) obj;
                        str = string;
                        if (str.length() == 0) {
                            function10 = function7;
                            if (function10 != null) {
                                arrayList.add(obj);
                            } else {
                                arrayList.add(obj);
                            }
                        } else {
                            function10 = function7;
                        }
                        function7 = function10;
                    }
                    Function2<? super String, ? super String, Boolean> function113 = function7;
                    arrayList2 = arrayList;
                    if (arrayList2.isEmpty()) {
                        RowsKt.GroupLabel(ModelsCopy.INSTANCE.providerName(provider), null, composerStartRestartGroup, 0, 2);
                        listState = mapEmptyMap.get(provider.getId());
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(168146256, true, new ModelsRolePickerKt$ModelPickerRows$3$1(arrayList2, function6, provider, listState, isSelected, pick, z2), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                        map5 = mapEmptyMap2;
                        listState2 = map5.get(provider.getId());
                        if (listState instanceof ListState.Failed) {
                            composerStartRestartGroup.startReplaceGroup(1572905877);
                            map6 = map5;
                            c = '0';
                            RowsKt.m9157FooterNoteFNF3uiM(((ListState.Failed) listState).getMessage(), TestTagKt.testTag(Modifier.INSTANCE, "manual-model-failed"), colors.getBad(), composerStartRestartGroup, 48, 0);
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            map6 = map5;
                            c = '0';
                            if (!Intrinsics.areEqual(listState, ListState.Running.INSTANCE)) {
                                if (Intrinsics.areEqual(listState2, ListState.Running.INSTANCE)) {
                                    composerStartRestartGroup.startReplaceGroup(1572915457);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getLISTING(), null, 0L, composerStartRestartGroup, 0, 6);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else if (listState2 instanceof ListState.Failed) {
                                    composerStartRestartGroup.startReplaceGroup(1572917794);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.failed(((ListState.Failed) listState2).getMessage()), null, colors.getBad(), composerStartRestartGroup, 0, 2);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else if (arrayList2.size() > 80) {
                                    composerStartRestartGroup.startReplaceGroup(1572921145);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.more(arrayList2.size() - 80), null, 0L, composerStartRestartGroup, 0, 6);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else {
                                    composerStartRestartGroup.startReplaceGroup(1515977055);
                                    composerStartRestartGroup.endReplaceGroup();
                                }
                            } else if (Intrinsics.areEqual(listState2, ListState.Running.INSTANCE)) {
                                composerStartRestartGroup.startReplaceGroup(1572915457);
                                RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getLISTING(), null, 0L, composerStartRestartGroup, 0, 6);
                                composerStartRestartGroup.endReplaceGroup();
                            } else if (listState2 instanceof ListState.Failed) {
                                composerStartRestartGroup.startReplaceGroup(1572917794);
                                RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.failed(((ListState.Failed) listState2).getMessage()), null, colors.getBad(), composerStartRestartGroup, 0, 2);
                                composerStartRestartGroup.endReplaceGroup();
                            } else if (arrayList2.size() > 80) {
                                composerStartRestartGroup.startReplaceGroup(1572921145);
                                RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.more(arrayList2.size() - 80), null, 0L, composerStartRestartGroup, 0, 6);
                                composerStartRestartGroup.endReplaceGroup();
                            } else {
                                composerStartRestartGroup.startReplaceGroup(1515977055);
                                composerStartRestartGroup.endReplaceGroup();
                            }
                        }
                        z3 = true;
                    } else {
                        RowsKt.GroupLabel(ModelsCopy.INSTANCE.providerName(provider), null, composerStartRestartGroup, 0, 2);
                        listState = mapEmptyMap.get(provider.getId());
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(168146256, true, new ModelsRolePickerKt$ModelPickerRows$3$1(arrayList2, function6, provider, listState, isSelected, pick, z2), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                        map5 = mapEmptyMap2;
                        listState2 = map5.get(provider.getId());
                        if (listState instanceof ListState.Failed) {
                            composerStartRestartGroup.startReplaceGroup(1572905877);
                            map6 = map5;
                            c = '0';
                            RowsKt.m9157FooterNoteFNF3uiM(((ListState.Failed) listState).getMessage(), TestTagKt.testTag(Modifier.INSTANCE, "manual-model-failed"), colors.getBad(), composerStartRestartGroup, 48, 0);
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            map6 = map5;
                            c = '0';
                            if (!Intrinsics.areEqual(listState, ListState.Running.INSTANCE)) {
                                if (Intrinsics.areEqual(listState2, ListState.Running.INSTANCE)) {
                                    composerStartRestartGroup.startReplaceGroup(1572915457);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getLISTING(), null, 0L, composerStartRestartGroup, 0, 6);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else if (listState2 instanceof ListState.Failed) {
                                    composerStartRestartGroup.startReplaceGroup(1572917794);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.failed(((ListState.Failed) listState2).getMessage()), null, colors.getBad(), composerStartRestartGroup, 0, 2);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else if (arrayList2.size() > 80) {
                                    composerStartRestartGroup.startReplaceGroup(1572921145);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.more(arrayList2.size() - 80), null, 0L, composerStartRestartGroup, 0, 6);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else {
                                    composerStartRestartGroup.startReplaceGroup(1515977055);
                                    composerStartRestartGroup.endReplaceGroup();
                                }
                            } else if (Intrinsics.areEqual(listState2, ListState.Running.INSTANCE)) {
                                composerStartRestartGroup.startReplaceGroup(1572915457);
                                RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getLISTING(), null, 0L, composerStartRestartGroup, 0, 6);
                                composerStartRestartGroup.endReplaceGroup();
                            } else if (listState2 instanceof ListState.Failed) {
                                composerStartRestartGroup.startReplaceGroup(1572917794);
                                RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.failed(((ListState.Failed) listState2).getMessage()), null, colors.getBad(), composerStartRestartGroup, 0, 2);
                                composerStartRestartGroup.endReplaceGroup();
                            } else if (arrayList2.size() > 80) {
                                composerStartRestartGroup.startReplaceGroup(1572921145);
                                RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.more(arrayList2.size() - 80), null, 0L, composerStartRestartGroup, 0, 6);
                                composerStartRestartGroup.endReplaceGroup();
                            } else {
                                composerStartRestartGroup.startReplaceGroup(1515977055);
                                composerStartRestartGroup.endReplaceGroup();
                            }
                        }
                        z3 = true;
                    }
                    function7 = function113;
                    mapEmptyMap2 = map6;
                }
                Function2<? super String, ? super String, Boolean> function114 = function7;
                Map<String, ? extends ListState> map13 = mapEmptyMap2;
                composerStartRestartGroup.endReplaceGroup();
                if (string.length() > 0) {
                    RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getNO_MATCH(), null, 0L, composerStartRestartGroup, 0, 6);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function8 = function114;
                map3 = mapEmptyMap;
                z4 = z2;
                function9 = function6;
                map4 = map13;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return ModelsRolePickerKt.ModelPickerRows$lambda$12(groups, pick, isSelected, z4, function8, function9, map3, map4, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        i4 = i2 & 16;
        if (i4 != 0) {
            if ((i & CpioConstants.C_ISBLK) == 0) {
                function4 = function2;
                if (composerStartRestartGroup.changedInstance(function4)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i3 |= i5;
            }
            i6 = i2 & 32;
            if (i6 != 0) {
                if ((196608 & i) == 0) {
                    function5 = function3;
                    if (composerStartRestartGroup.changedInstance(function5)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 64;
                if (i8 != 0) {
                    i3 |= 1572864;
                    mapEmptyMap = map;
                } else {
                    mapEmptyMap = map;
                    if ((i & 1572864) == 0) {
                        if (composerStartRestartGroup.changedInstance(mapEmptyMap)) {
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
                    if (composerStartRestartGroup.changedInstance(map2)) {
                        i11 = 8388608;
                    } else {
                        i11 = 4194304;
                    }
                    i3 |= i11;
                }
                if ((i3 & 4793491) == 4793490) {
                    if (i12 != 0) {
                        z2 = false;
                    } else {
                        z2 = z;
                    }
                    if (i4 != 0) {
                        function4 = null;
                    }
                    if (i6 != 0) {
                        function6 = null;
                    } else {
                        function6 = function5;
                    }
                    if (i8 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    }
                    if (i10 != 0) {
                        mapEmptyMap2 = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap2 = map2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(332352874, i3, -1, "com.wangzan101.mika.settings.ui.models.ModelPickerRows (ModelsRolePicker.kt:134)");
                    }
                    colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    Object[] objArr8 = new Object[0];
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ModelsRolePickerKt.ModelPickerRows$lambda$3$lambda$2();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function7 = function4;
                    mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr8, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
                    string = StringsKt.trim((CharSequence) ModelPickerRows$lambda$4(mutableState)).toString();
                    composerStartRestartGroup.startReplaceGroup(1563549487);
                    List<? extends Pair<Provider, ? extends List<ModelOption>>> list15 = groups;
                    it = list15.iterator();
                    size = 0;
                    while (it.hasNext()) {
                        size += ((List) ((Pair) it.next()).getSecond()).size();
                    }
                    if (size > 8) {
                        RowsKt.GroupLabel(ModelsCopy.INSTANCE.getPICK_FROM(), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), composerStartRestartGroup, 48, 0);
                        Modifier modifierM687paddingqDBjuR0$default8 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m6302constructorimpl(4), 7, null);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy8 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap8 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM687paddingqDBjuR0$default8);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                        Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3335constructorimpl.getInserting()) {
                            composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        } else {
                            composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier8, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance8 = BoxScopeInstance.INSTANCE;
                        String strModelPickerRows$lambda$11 = ModelPickerRows$lambda$4(mutableState);
                        composerStartRestartGroup.startReplaceGroup(5004770);
                        zChanged = composerStartRestartGroup.changed(mutableState);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return ModelsRolePickerKt.ModelPickerRows$lambda$9$lambda$8$lambda$7(mutableState, (String) obj2);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return ModelsRolePickerKt.ModelPickerRows$lambda$9$lambda$8$lambda$7(mutableState, (String) obj2);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        PagePartsKt.SearchField(strModelPickerRows$lambda$11, (Function1) objRememberedValue2, ModelsCopy.INSTANCE.getFILTER_HINT(), TestTagKt.testTag(Modifier.INSTANCE, "model-filter"), null, composerStartRestartGroup, 3072, 16);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(1563561406);
                    it2 = list15.iterator();
                    z3 = false;
                    while (it2.hasNext()) {
                        Pair pair8 = (Pair) it2.next();
                        provider = (Provider) pair8.component1();
                        List list16 = (List) pair8.component2();
                        arrayList = new ArrayList();
                        while (r3.hasNext()) {
                            ModelOption modelOption8 = (ModelOption) obj;
                            str = string;
                            if (str.length() == 0) {
                                function10 = function7;
                                if (function10 != null) {
                                    arrayList.add(obj);
                                } else {
                                    arrayList.add(obj);
                                }
                            } else {
                                function10 = function7;
                            }
                            function7 = function10;
                        }
                        Function2<? super String, ? super String, Boolean> function115 = function7;
                        arrayList2 = arrayList;
                        if (arrayList2.isEmpty()) {
                            RowsKt.GroupLabel(ModelsCopy.INSTANCE.providerName(provider), null, composerStartRestartGroup, 0, 2);
                            listState = mapEmptyMap.get(provider.getId());
                            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(168146256, true, new ModelsRolePickerKt$ModelPickerRows$3$1(arrayList2, function6, provider, listState, isSelected, pick, z2), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                            map5 = mapEmptyMap2;
                            listState2 = map5.get(provider.getId());
                            if (listState instanceof ListState.Failed) {
                                composerStartRestartGroup.startReplaceGroup(1572905877);
                                map6 = map5;
                                c = '0';
                                RowsKt.m9157FooterNoteFNF3uiM(((ListState.Failed) listState).getMessage(), TestTagKt.testTag(Modifier.INSTANCE, "manual-model-failed"), colors.getBad(), composerStartRestartGroup, 48, 0);
                                composerStartRestartGroup.endReplaceGroup();
                            } else {
                                map6 = map5;
                                c = '0';
                                if (!Intrinsics.areEqual(listState, ListState.Running.INSTANCE)) {
                                    if (Intrinsics.areEqual(listState2, ListState.Running.INSTANCE)) {
                                        composerStartRestartGroup.startReplaceGroup(1572915457);
                                        RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getLISTING(), null, 0L, composerStartRestartGroup, 0, 6);
                                        composerStartRestartGroup.endReplaceGroup();
                                    } else if (listState2 instanceof ListState.Failed) {
                                        composerStartRestartGroup.startReplaceGroup(1572917794);
                                        RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.failed(((ListState.Failed) listState2).getMessage()), null, colors.getBad(), composerStartRestartGroup, 0, 2);
                                        composerStartRestartGroup.endReplaceGroup();
                                    } else if (arrayList2.size() > 80) {
                                        composerStartRestartGroup.startReplaceGroup(1572921145);
                                        RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.more(arrayList2.size() - 80), null, 0L, composerStartRestartGroup, 0, 6);
                                        composerStartRestartGroup.endReplaceGroup();
                                    } else {
                                        composerStartRestartGroup.startReplaceGroup(1515977055);
                                        composerStartRestartGroup.endReplaceGroup();
                                    }
                                } else if (Intrinsics.areEqual(listState2, ListState.Running.INSTANCE)) {
                                    composerStartRestartGroup.startReplaceGroup(1572915457);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getLISTING(), null, 0L, composerStartRestartGroup, 0, 6);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else if (listState2 instanceof ListState.Failed) {
                                    composerStartRestartGroup.startReplaceGroup(1572917794);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.failed(((ListState.Failed) listState2).getMessage()), null, colors.getBad(), composerStartRestartGroup, 0, 2);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else if (arrayList2.size() > 80) {
                                    composerStartRestartGroup.startReplaceGroup(1572921145);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.more(arrayList2.size() - 80), null, 0L, composerStartRestartGroup, 0, 6);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else {
                                    composerStartRestartGroup.startReplaceGroup(1515977055);
                                    composerStartRestartGroup.endReplaceGroup();
                                }
                            }
                            z3 = true;
                        } else {
                            RowsKt.GroupLabel(ModelsCopy.INSTANCE.providerName(provider), null, composerStartRestartGroup, 0, 2);
                            listState = mapEmptyMap.get(provider.getId());
                            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(168146256, true, new ModelsRolePickerKt$ModelPickerRows$3$1(arrayList2, function6, provider, listState, isSelected, pick, z2), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                            map5 = mapEmptyMap2;
                            listState2 = map5.get(provider.getId());
                            if (listState instanceof ListState.Failed) {
                                composerStartRestartGroup.startReplaceGroup(1572905877);
                                map6 = map5;
                                c = '0';
                                RowsKt.m9157FooterNoteFNF3uiM(((ListState.Failed) listState).getMessage(), TestTagKt.testTag(Modifier.INSTANCE, "manual-model-failed"), colors.getBad(), composerStartRestartGroup, 48, 0);
                                composerStartRestartGroup.endReplaceGroup();
                            } else {
                                map6 = map5;
                                c = '0';
                                if (!Intrinsics.areEqual(listState, ListState.Running.INSTANCE)) {
                                    if (Intrinsics.areEqual(listState2, ListState.Running.INSTANCE)) {
                                        composerStartRestartGroup.startReplaceGroup(1572915457);
                                        RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getLISTING(), null, 0L, composerStartRestartGroup, 0, 6);
                                        composerStartRestartGroup.endReplaceGroup();
                                    } else if (listState2 instanceof ListState.Failed) {
                                        composerStartRestartGroup.startReplaceGroup(1572917794);
                                        RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.failed(((ListState.Failed) listState2).getMessage()), null, colors.getBad(), composerStartRestartGroup, 0, 2);
                                        composerStartRestartGroup.endReplaceGroup();
                                    } else if (arrayList2.size() > 80) {
                                        composerStartRestartGroup.startReplaceGroup(1572921145);
                                        RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.more(arrayList2.size() - 80), null, 0L, composerStartRestartGroup, 0, 6);
                                        composerStartRestartGroup.endReplaceGroup();
                                    } else {
                                        composerStartRestartGroup.startReplaceGroup(1515977055);
                                        composerStartRestartGroup.endReplaceGroup();
                                    }
                                } else if (Intrinsics.areEqual(listState2, ListState.Running.INSTANCE)) {
                                    composerStartRestartGroup.startReplaceGroup(1572915457);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getLISTING(), null, 0L, composerStartRestartGroup, 0, 6);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else if (listState2 instanceof ListState.Failed) {
                                    composerStartRestartGroup.startReplaceGroup(1572917794);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.failed(((ListState.Failed) listState2).getMessage()), null, colors.getBad(), composerStartRestartGroup, 0, 2);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else if (arrayList2.size() > 80) {
                                    composerStartRestartGroup.startReplaceGroup(1572921145);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.more(arrayList2.size() - 80), null, 0L, composerStartRestartGroup, 0, 6);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else {
                                    composerStartRestartGroup.startReplaceGroup(1515977055);
                                    composerStartRestartGroup.endReplaceGroup();
                                }
                            }
                            z3 = true;
                        }
                        function7 = function115;
                        mapEmptyMap2 = map6;
                    }
                    Function2<? super String, ? super String, Boolean> function116 = function7;
                    Map<String, ? extends ListState> map14 = mapEmptyMap2;
                    composerStartRestartGroup.endReplaceGroup();
                    if (string.length() > 0) {
                        RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getNO_MATCH(), null, 0L, composerStartRestartGroup, 0, 6);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function8 = function116;
                    map3 = mapEmptyMap;
                    z4 = z2;
                    function9 = function6;
                    map4 = map14;
                } else {
                    if (i12 != 0) {
                        z2 = false;
                    } else {
                        z2 = z;
                    }
                    if (i4 != 0) {
                        function4 = null;
                    }
                    if (i6 != 0) {
                        function6 = null;
                    } else {
                        function6 = function5;
                    }
                    if (i8 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    }
                    if (i10 != 0) {
                        mapEmptyMap2 = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap2 = map2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(332352874, i3, -1, "com.wangzan101.mika.settings.ui.models.ModelPickerRows (ModelsRolePicker.kt:134)");
                    }
                    colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    Object[] objArr9 = new Object[0];
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ModelsRolePickerKt.ModelPickerRows$lambda$3$lambda$2();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function7 = function4;
                    mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr9, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
                    string = StringsKt.trim((CharSequence) ModelPickerRows$lambda$4(mutableState)).toString();
                    composerStartRestartGroup.startReplaceGroup(1563549487);
                    List<? extends Pair<Provider, ? extends List<ModelOption>>> list17 = groups;
                    it = list17.iterator();
                    size = 0;
                    while (it.hasNext()) {
                        size += ((List) ((Pair) it.next()).getSecond()).size();
                    }
                    if (size > 8) {
                        RowsKt.GroupLabel(ModelsCopy.INSTANCE.getPICK_FROM(), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), composerStartRestartGroup, 48, 0);
                        Modifier modifierM687paddingqDBjuR0$default9 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m6302constructorimpl(4), 7, null);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy9 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap9 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier9 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM687paddingqDBjuR0$default9);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                        Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM3335constructorimpl.getInserting()) {
                            composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        } else {
                            composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier9, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance9 = BoxScopeInstance.INSTANCE;
                        String strModelPickerRows$lambda$12 = ModelPickerRows$lambda$4(mutableState);
                        composerStartRestartGroup.startReplaceGroup(5004770);
                        zChanged = composerStartRestartGroup.changed(mutableState);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return ModelsRolePickerKt.ModelPickerRows$lambda$9$lambda$8$lambda$7(mutableState, (String) obj2);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return ModelsRolePickerKt.ModelPickerRows$lambda$9$lambda$8$lambda$7(mutableState, (String) obj2);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        PagePartsKt.SearchField(strModelPickerRows$lambda$12, (Function1) objRememberedValue2, ModelsCopy.INSTANCE.getFILTER_HINT(), TestTagKt.testTag(Modifier.INSTANCE, "model-filter"), null, composerStartRestartGroup, 3072, 16);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(1563561406);
                    it2 = list17.iterator();
                    z3 = false;
                    while (it2.hasNext()) {
                        Pair pair9 = (Pair) it2.next();
                        provider = (Provider) pair9.component1();
                        List list18 = (List) pair9.component2();
                        arrayList = new ArrayList();
                        while (r3.hasNext()) {
                            ModelOption modelOption9 = (ModelOption) obj;
                            str = string;
                            if (str.length() == 0) {
                                function10 = function7;
                                if (function10 != null) {
                                    arrayList.add(obj);
                                } else {
                                    arrayList.add(obj);
                                }
                            } else {
                                function10 = function7;
                            }
                            function7 = function10;
                        }
                        Function2<? super String, ? super String, Boolean> function117 = function7;
                        arrayList2 = arrayList;
                        if (arrayList2.isEmpty()) {
                            RowsKt.GroupLabel(ModelsCopy.INSTANCE.providerName(provider), null, composerStartRestartGroup, 0, 2);
                            listState = mapEmptyMap.get(provider.getId());
                            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(168146256, true, new ModelsRolePickerKt$ModelPickerRows$3$1(arrayList2, function6, provider, listState, isSelected, pick, z2), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                            map5 = mapEmptyMap2;
                            listState2 = map5.get(provider.getId());
                            if (listState instanceof ListState.Failed) {
                                composerStartRestartGroup.startReplaceGroup(1572905877);
                                map6 = map5;
                                c = '0';
                                RowsKt.m9157FooterNoteFNF3uiM(((ListState.Failed) listState).getMessage(), TestTagKt.testTag(Modifier.INSTANCE, "manual-model-failed"), colors.getBad(), composerStartRestartGroup, 48, 0);
                                composerStartRestartGroup.endReplaceGroup();
                            } else {
                                map6 = map5;
                                c = '0';
                                if (!Intrinsics.areEqual(listState, ListState.Running.INSTANCE)) {
                                    if (Intrinsics.areEqual(listState2, ListState.Running.INSTANCE)) {
                                        composerStartRestartGroup.startReplaceGroup(1572915457);
                                        RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getLISTING(), null, 0L, composerStartRestartGroup, 0, 6);
                                        composerStartRestartGroup.endReplaceGroup();
                                    } else if (listState2 instanceof ListState.Failed) {
                                        composerStartRestartGroup.startReplaceGroup(1572917794);
                                        RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.failed(((ListState.Failed) listState2).getMessage()), null, colors.getBad(), composerStartRestartGroup, 0, 2);
                                        composerStartRestartGroup.endReplaceGroup();
                                    } else if (arrayList2.size() > 80) {
                                        composerStartRestartGroup.startReplaceGroup(1572921145);
                                        RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.more(arrayList2.size() - 80), null, 0L, composerStartRestartGroup, 0, 6);
                                        composerStartRestartGroup.endReplaceGroup();
                                    } else {
                                        composerStartRestartGroup.startReplaceGroup(1515977055);
                                        composerStartRestartGroup.endReplaceGroup();
                                    }
                                } else if (Intrinsics.areEqual(listState2, ListState.Running.INSTANCE)) {
                                    composerStartRestartGroup.startReplaceGroup(1572915457);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getLISTING(), null, 0L, composerStartRestartGroup, 0, 6);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else if (listState2 instanceof ListState.Failed) {
                                    composerStartRestartGroup.startReplaceGroup(1572917794);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.failed(((ListState.Failed) listState2).getMessage()), null, colors.getBad(), composerStartRestartGroup, 0, 2);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else if (arrayList2.size() > 80) {
                                    composerStartRestartGroup.startReplaceGroup(1572921145);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.more(arrayList2.size() - 80), null, 0L, composerStartRestartGroup, 0, 6);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else {
                                    composerStartRestartGroup.startReplaceGroup(1515977055);
                                    composerStartRestartGroup.endReplaceGroup();
                                }
                            }
                            z3 = true;
                        } else {
                            RowsKt.GroupLabel(ModelsCopy.INSTANCE.providerName(provider), null, composerStartRestartGroup, 0, 2);
                            listState = mapEmptyMap.get(provider.getId());
                            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(168146256, true, new ModelsRolePickerKt$ModelPickerRows$3$1(arrayList2, function6, provider, listState, isSelected, pick, z2), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                            map5 = mapEmptyMap2;
                            listState2 = map5.get(provider.getId());
                            if (listState instanceof ListState.Failed) {
                                composerStartRestartGroup.startReplaceGroup(1572905877);
                                map6 = map5;
                                c = '0';
                                RowsKt.m9157FooterNoteFNF3uiM(((ListState.Failed) listState).getMessage(), TestTagKt.testTag(Modifier.INSTANCE, "manual-model-failed"), colors.getBad(), composerStartRestartGroup, 48, 0);
                                composerStartRestartGroup.endReplaceGroup();
                            } else {
                                map6 = map5;
                                c = '0';
                                if (!Intrinsics.areEqual(listState, ListState.Running.INSTANCE)) {
                                    if (Intrinsics.areEqual(listState2, ListState.Running.INSTANCE)) {
                                        composerStartRestartGroup.startReplaceGroup(1572915457);
                                        RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getLISTING(), null, 0L, composerStartRestartGroup, 0, 6);
                                        composerStartRestartGroup.endReplaceGroup();
                                    } else if (listState2 instanceof ListState.Failed) {
                                        composerStartRestartGroup.startReplaceGroup(1572917794);
                                        RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.failed(((ListState.Failed) listState2).getMessage()), null, colors.getBad(), composerStartRestartGroup, 0, 2);
                                        composerStartRestartGroup.endReplaceGroup();
                                    } else if (arrayList2.size() > 80) {
                                        composerStartRestartGroup.startReplaceGroup(1572921145);
                                        RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.more(arrayList2.size() - 80), null, 0L, composerStartRestartGroup, 0, 6);
                                        composerStartRestartGroup.endReplaceGroup();
                                    } else {
                                        composerStartRestartGroup.startReplaceGroup(1515977055);
                                        composerStartRestartGroup.endReplaceGroup();
                                    }
                                } else if (Intrinsics.areEqual(listState2, ListState.Running.INSTANCE)) {
                                    composerStartRestartGroup.startReplaceGroup(1572915457);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getLISTING(), null, 0L, composerStartRestartGroup, 0, 6);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else if (listState2 instanceof ListState.Failed) {
                                    composerStartRestartGroup.startReplaceGroup(1572917794);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.failed(((ListState.Failed) listState2).getMessage()), null, colors.getBad(), composerStartRestartGroup, 0, 2);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else if (arrayList2.size() > 80) {
                                    composerStartRestartGroup.startReplaceGroup(1572921145);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.more(arrayList2.size() - 80), null, 0L, composerStartRestartGroup, 0, 6);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else {
                                    composerStartRestartGroup.startReplaceGroup(1515977055);
                                    composerStartRestartGroup.endReplaceGroup();
                                }
                            }
                            z3 = true;
                        }
                        function7 = function117;
                        mapEmptyMap2 = map6;
                    }
                    Function2<? super String, ? super String, Boolean> function118 = function7;
                    Map<String, ? extends ListState> map15 = mapEmptyMap2;
                    composerStartRestartGroup.endReplaceGroup();
                    if (string.length() > 0) {
                        RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getNO_MATCH(), null, 0L, composerStartRestartGroup, 0, 6);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function8 = function118;
                    map3 = mapEmptyMap;
                    z4 = z2;
                    function9 = function6;
                    map4 = map15;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return ModelsRolePickerKt.ModelPickerRows$lambda$12(groups, pick, isSelected, z4, function8, function9, map3, map4, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            function5 = function3;
            i8 = i2 & 64;
            if (i8 != 0) {
                i3 |= 1572864;
                mapEmptyMap = map;
            } else {
                mapEmptyMap = map;
                if ((i & 1572864) == 0) {
                    if (composerStartRestartGroup.changedInstance(mapEmptyMap)) {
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
                if (composerStartRestartGroup.changedInstance(map2)) {
                    i11 = 8388608;
                } else {
                    i11 = 4194304;
                }
                i3 |= i11;
            }
            if ((i3 & 4793491) == 4793490) {
                if (i12 != 0) {
                    z2 = false;
                } else {
                    z2 = z;
                }
                if (i4 != 0) {
                    function4 = null;
                }
                if (i6 != 0) {
                    function6 = null;
                } else {
                    function6 = function5;
                }
                if (i8 != 0) {
                    mapEmptyMap = MapsKt.emptyMap();
                }
                if (i10 != 0) {
                    mapEmptyMap2 = MapsKt.emptyMap();
                } else {
                    mapEmptyMap2 = map2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(332352874, i3, -1, "com.wangzan101.mika.settings.ui.models.ModelPickerRows (ModelsRolePicker.kt:134)");
                }
                colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                Object[] objArr10 = new Object[0];
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ModelsRolePickerKt.ModelPickerRows$lambda$3$lambda$2();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                function7 = function4;
                mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr10, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
                string = StringsKt.trim((CharSequence) ModelPickerRows$lambda$4(mutableState)).toString();
                composerStartRestartGroup.startReplaceGroup(1563549487);
                List<? extends Pair<Provider, ? extends List<ModelOption>>> list19 = groups;
                it = list19.iterator();
                size = 0;
                while (it.hasNext()) {
                    size += ((List) ((Pair) it.next()).getSecond()).size();
                }
                if (size > 8) {
                    RowsKt.GroupLabel(ModelsCopy.INSTANCE.getPICK_FROM(), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), composerStartRestartGroup, 48, 0);
                    Modifier modifierM687paddingqDBjuR0$default10 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m6302constructorimpl(4), 7, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy10 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap10 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier10 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM687paddingqDBjuR0$default10);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy10, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl.getInserting()) {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier10, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance10 = BoxScopeInstance.INSTANCE;
                    String strModelPickerRows$lambda$13 = ModelPickerRows$lambda$4(mutableState);
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    zChanged = composerStartRestartGroup.changed(mutableState);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return ModelsRolePickerKt.ModelPickerRows$lambda$9$lambda$8$lambda$7(mutableState, (String) obj2);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return ModelsRolePickerKt.ModelPickerRows$lambda$9$lambda$8$lambda$7(mutableState, (String) obj2);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    PagePartsKt.SearchField(strModelPickerRows$lambda$13, (Function1) objRememberedValue2, ModelsCopy.INSTANCE.getFILTER_HINT(), TestTagKt.testTag(Modifier.INSTANCE, "model-filter"), null, composerStartRestartGroup, 3072, 16);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1563561406);
                it2 = list19.iterator();
                z3 = false;
                while (it2.hasNext()) {
                    Pair pair10 = (Pair) it2.next();
                    provider = (Provider) pair10.component1();
                    List list110 = (List) pair10.component2();
                    arrayList = new ArrayList();
                    while (r3.hasNext()) {
                        ModelOption modelOption10 = (ModelOption) obj;
                        str = string;
                        if (str.length() == 0) {
                            function10 = function7;
                            if (function10 != null) {
                                arrayList.add(obj);
                            } else {
                                arrayList.add(obj);
                            }
                        } else {
                            function10 = function7;
                        }
                        function7 = function10;
                    }
                    Function2<? super String, ? super String, Boolean> function119 = function7;
                    arrayList2 = arrayList;
                    if (arrayList2.isEmpty()) {
                        RowsKt.GroupLabel(ModelsCopy.INSTANCE.providerName(provider), null, composerStartRestartGroup, 0, 2);
                        listState = mapEmptyMap.get(provider.getId());
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(168146256, true, new ModelsRolePickerKt$ModelPickerRows$3$1(arrayList2, function6, provider, listState, isSelected, pick, z2), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                        map5 = mapEmptyMap2;
                        listState2 = map5.get(provider.getId());
                        if (listState instanceof ListState.Failed) {
                            composerStartRestartGroup.startReplaceGroup(1572905877);
                            map6 = map5;
                            c = '0';
                            RowsKt.m9157FooterNoteFNF3uiM(((ListState.Failed) listState).getMessage(), TestTagKt.testTag(Modifier.INSTANCE, "manual-model-failed"), colors.getBad(), composerStartRestartGroup, 48, 0);
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            map6 = map5;
                            c = '0';
                            if (!Intrinsics.areEqual(listState, ListState.Running.INSTANCE)) {
                                if (Intrinsics.areEqual(listState2, ListState.Running.INSTANCE)) {
                                    composerStartRestartGroup.startReplaceGroup(1572915457);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getLISTING(), null, 0L, composerStartRestartGroup, 0, 6);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else if (listState2 instanceof ListState.Failed) {
                                    composerStartRestartGroup.startReplaceGroup(1572917794);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.failed(((ListState.Failed) listState2).getMessage()), null, colors.getBad(), composerStartRestartGroup, 0, 2);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else if (arrayList2.size() > 80) {
                                    composerStartRestartGroup.startReplaceGroup(1572921145);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.more(arrayList2.size() - 80), null, 0L, composerStartRestartGroup, 0, 6);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else {
                                    composerStartRestartGroup.startReplaceGroup(1515977055);
                                    composerStartRestartGroup.endReplaceGroup();
                                }
                            } else if (Intrinsics.areEqual(listState2, ListState.Running.INSTANCE)) {
                                composerStartRestartGroup.startReplaceGroup(1572915457);
                                RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getLISTING(), null, 0L, composerStartRestartGroup, 0, 6);
                                composerStartRestartGroup.endReplaceGroup();
                            } else if (listState2 instanceof ListState.Failed) {
                                composerStartRestartGroup.startReplaceGroup(1572917794);
                                RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.failed(((ListState.Failed) listState2).getMessage()), null, colors.getBad(), composerStartRestartGroup, 0, 2);
                                composerStartRestartGroup.endReplaceGroup();
                            } else if (arrayList2.size() > 80) {
                                composerStartRestartGroup.startReplaceGroup(1572921145);
                                RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.more(arrayList2.size() - 80), null, 0L, composerStartRestartGroup, 0, 6);
                                composerStartRestartGroup.endReplaceGroup();
                            } else {
                                composerStartRestartGroup.startReplaceGroup(1515977055);
                                composerStartRestartGroup.endReplaceGroup();
                            }
                        }
                        z3 = true;
                    } else {
                        RowsKt.GroupLabel(ModelsCopy.INSTANCE.providerName(provider), null, composerStartRestartGroup, 0, 2);
                        listState = mapEmptyMap.get(provider.getId());
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(168146256, true, new ModelsRolePickerKt$ModelPickerRows$3$1(arrayList2, function6, provider, listState, isSelected, pick, z2), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                        map5 = mapEmptyMap2;
                        listState2 = map5.get(provider.getId());
                        if (listState instanceof ListState.Failed) {
                            composerStartRestartGroup.startReplaceGroup(1572905877);
                            map6 = map5;
                            c = '0';
                            RowsKt.m9157FooterNoteFNF3uiM(((ListState.Failed) listState).getMessage(), TestTagKt.testTag(Modifier.INSTANCE, "manual-model-failed"), colors.getBad(), composerStartRestartGroup, 48, 0);
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            map6 = map5;
                            c = '0';
                            if (!Intrinsics.areEqual(listState, ListState.Running.INSTANCE)) {
                                if (Intrinsics.areEqual(listState2, ListState.Running.INSTANCE)) {
                                    composerStartRestartGroup.startReplaceGroup(1572915457);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getLISTING(), null, 0L, composerStartRestartGroup, 0, 6);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else if (listState2 instanceof ListState.Failed) {
                                    composerStartRestartGroup.startReplaceGroup(1572917794);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.failed(((ListState.Failed) listState2).getMessage()), null, colors.getBad(), composerStartRestartGroup, 0, 2);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else if (arrayList2.size() > 80) {
                                    composerStartRestartGroup.startReplaceGroup(1572921145);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.more(arrayList2.size() - 80), null, 0L, composerStartRestartGroup, 0, 6);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else {
                                    composerStartRestartGroup.startReplaceGroup(1515977055);
                                    composerStartRestartGroup.endReplaceGroup();
                                }
                            } else if (Intrinsics.areEqual(listState2, ListState.Running.INSTANCE)) {
                                composerStartRestartGroup.startReplaceGroup(1572915457);
                                RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getLISTING(), null, 0L, composerStartRestartGroup, 0, 6);
                                composerStartRestartGroup.endReplaceGroup();
                            } else if (listState2 instanceof ListState.Failed) {
                                composerStartRestartGroup.startReplaceGroup(1572917794);
                                RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.failed(((ListState.Failed) listState2).getMessage()), null, colors.getBad(), composerStartRestartGroup, 0, 2);
                                composerStartRestartGroup.endReplaceGroup();
                            } else if (arrayList2.size() > 80) {
                                composerStartRestartGroup.startReplaceGroup(1572921145);
                                RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.more(arrayList2.size() - 80), null, 0L, composerStartRestartGroup, 0, 6);
                                composerStartRestartGroup.endReplaceGroup();
                            } else {
                                composerStartRestartGroup.startReplaceGroup(1515977055);
                                composerStartRestartGroup.endReplaceGroup();
                            }
                        }
                        z3 = true;
                    }
                    function7 = function119;
                    mapEmptyMap2 = map6;
                }
                Function2<? super String, ? super String, Boolean> function1110 = function7;
                Map<String, ? extends ListState> map16 = mapEmptyMap2;
                composerStartRestartGroup.endReplaceGroup();
                if (string.length() > 0) {
                    RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getNO_MATCH(), null, 0L, composerStartRestartGroup, 0, 6);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function8 = function1110;
                map3 = mapEmptyMap;
                z4 = z2;
                function9 = function6;
                map4 = map16;
            } else {
                if (i12 != 0) {
                    z2 = false;
                } else {
                    z2 = z;
                }
                if (i4 != 0) {
                    function4 = null;
                }
                if (i6 != 0) {
                    function6 = null;
                } else {
                    function6 = function5;
                }
                if (i8 != 0) {
                    mapEmptyMap = MapsKt.emptyMap();
                }
                if (i10 != 0) {
                    mapEmptyMap2 = MapsKt.emptyMap();
                } else {
                    mapEmptyMap2 = map2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(332352874, i3, -1, "com.wangzan101.mika.settings.ui.models.ModelPickerRows (ModelsRolePicker.kt:134)");
                }
                colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                Object[] objArr11 = new Object[0];
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ModelsRolePickerKt.ModelPickerRows$lambda$3$lambda$2();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                function7 = function4;
                mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr11, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
                string = StringsKt.trim((CharSequence) ModelPickerRows$lambda$4(mutableState)).toString();
                composerStartRestartGroup.startReplaceGroup(1563549487);
                List<? extends Pair<Provider, ? extends List<ModelOption>>> list111 = groups;
                it = list111.iterator();
                size = 0;
                while (it.hasNext()) {
                    size += ((List) ((Pair) it.next()).getSecond()).size();
                }
                if (size > 8) {
                    RowsKt.GroupLabel(ModelsCopy.INSTANCE.getPICK_FROM(), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), composerStartRestartGroup, 48, 0);
                    Modifier modifierM687paddingqDBjuR0$default11 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m6302constructorimpl(4), 7, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy11 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap11 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier11 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM687paddingqDBjuR0$default11);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy11, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl.getInserting()) {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier11, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance11 = BoxScopeInstance.INSTANCE;
                    String strModelPickerRows$lambda$14 = ModelPickerRows$lambda$4(mutableState);
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    zChanged = composerStartRestartGroup.changed(mutableState);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return ModelsRolePickerKt.ModelPickerRows$lambda$9$lambda$8$lambda$7(mutableState, (String) obj2);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return ModelsRolePickerKt.ModelPickerRows$lambda$9$lambda$8$lambda$7(mutableState, (String) obj2);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    PagePartsKt.SearchField(strModelPickerRows$lambda$14, (Function1) objRememberedValue2, ModelsCopy.INSTANCE.getFILTER_HINT(), TestTagKt.testTag(Modifier.INSTANCE, "model-filter"), null, composerStartRestartGroup, 3072, 16);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1563561406);
                it2 = list111.iterator();
                z3 = false;
                while (it2.hasNext()) {
                    Pair pair11 = (Pair) it2.next();
                    provider = (Provider) pair11.component1();
                    List list112 = (List) pair11.component2();
                    arrayList = new ArrayList();
                    while (r3.hasNext()) {
                        ModelOption modelOption11 = (ModelOption) obj;
                        str = string;
                        if (str.length() == 0) {
                            function10 = function7;
                            if (function10 != null) {
                                arrayList.add(obj);
                            } else {
                                arrayList.add(obj);
                            }
                        } else {
                            function10 = function7;
                        }
                        function7 = function10;
                    }
                    Function2<? super String, ? super String, Boolean> function1111 = function7;
                    arrayList2 = arrayList;
                    if (arrayList2.isEmpty()) {
                        RowsKt.GroupLabel(ModelsCopy.INSTANCE.providerName(provider), null, composerStartRestartGroup, 0, 2);
                        listState = mapEmptyMap.get(provider.getId());
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(168146256, true, new ModelsRolePickerKt$ModelPickerRows$3$1(arrayList2, function6, provider, listState, isSelected, pick, z2), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                        map5 = mapEmptyMap2;
                        listState2 = map5.get(provider.getId());
                        if (listState instanceof ListState.Failed) {
                            composerStartRestartGroup.startReplaceGroup(1572905877);
                            map6 = map5;
                            c = '0';
                            RowsKt.m9157FooterNoteFNF3uiM(((ListState.Failed) listState).getMessage(), TestTagKt.testTag(Modifier.INSTANCE, "manual-model-failed"), colors.getBad(), composerStartRestartGroup, 48, 0);
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            map6 = map5;
                            c = '0';
                            if (!Intrinsics.areEqual(listState, ListState.Running.INSTANCE)) {
                                if (Intrinsics.areEqual(listState2, ListState.Running.INSTANCE)) {
                                    composerStartRestartGroup.startReplaceGroup(1572915457);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getLISTING(), null, 0L, composerStartRestartGroup, 0, 6);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else if (listState2 instanceof ListState.Failed) {
                                    composerStartRestartGroup.startReplaceGroup(1572917794);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.failed(((ListState.Failed) listState2).getMessage()), null, colors.getBad(), composerStartRestartGroup, 0, 2);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else if (arrayList2.size() > 80) {
                                    composerStartRestartGroup.startReplaceGroup(1572921145);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.more(arrayList2.size() - 80), null, 0L, composerStartRestartGroup, 0, 6);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else {
                                    composerStartRestartGroup.startReplaceGroup(1515977055);
                                    composerStartRestartGroup.endReplaceGroup();
                                }
                            } else if (Intrinsics.areEqual(listState2, ListState.Running.INSTANCE)) {
                                composerStartRestartGroup.startReplaceGroup(1572915457);
                                RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getLISTING(), null, 0L, composerStartRestartGroup, 0, 6);
                                composerStartRestartGroup.endReplaceGroup();
                            } else if (listState2 instanceof ListState.Failed) {
                                composerStartRestartGroup.startReplaceGroup(1572917794);
                                RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.failed(((ListState.Failed) listState2).getMessage()), null, colors.getBad(), composerStartRestartGroup, 0, 2);
                                composerStartRestartGroup.endReplaceGroup();
                            } else if (arrayList2.size() > 80) {
                                composerStartRestartGroup.startReplaceGroup(1572921145);
                                RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.more(arrayList2.size() - 80), null, 0L, composerStartRestartGroup, 0, 6);
                                composerStartRestartGroup.endReplaceGroup();
                            } else {
                                composerStartRestartGroup.startReplaceGroup(1515977055);
                                composerStartRestartGroup.endReplaceGroup();
                            }
                        }
                        z3 = true;
                    } else {
                        RowsKt.GroupLabel(ModelsCopy.INSTANCE.providerName(provider), null, composerStartRestartGroup, 0, 2);
                        listState = mapEmptyMap.get(provider.getId());
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(168146256, true, new ModelsRolePickerKt$ModelPickerRows$3$1(arrayList2, function6, provider, listState, isSelected, pick, z2), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                        map5 = mapEmptyMap2;
                        listState2 = map5.get(provider.getId());
                        if (listState instanceof ListState.Failed) {
                            composerStartRestartGroup.startReplaceGroup(1572905877);
                            map6 = map5;
                            c = '0';
                            RowsKt.m9157FooterNoteFNF3uiM(((ListState.Failed) listState).getMessage(), TestTagKt.testTag(Modifier.INSTANCE, "manual-model-failed"), colors.getBad(), composerStartRestartGroup, 48, 0);
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            map6 = map5;
                            c = '0';
                            if (!Intrinsics.areEqual(listState, ListState.Running.INSTANCE)) {
                                if (Intrinsics.areEqual(listState2, ListState.Running.INSTANCE)) {
                                    composerStartRestartGroup.startReplaceGroup(1572915457);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getLISTING(), null, 0L, composerStartRestartGroup, 0, 6);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else if (listState2 instanceof ListState.Failed) {
                                    composerStartRestartGroup.startReplaceGroup(1572917794);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.failed(((ListState.Failed) listState2).getMessage()), null, colors.getBad(), composerStartRestartGroup, 0, 2);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else if (arrayList2.size() > 80) {
                                    composerStartRestartGroup.startReplaceGroup(1572921145);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.more(arrayList2.size() - 80), null, 0L, composerStartRestartGroup, 0, 6);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else {
                                    composerStartRestartGroup.startReplaceGroup(1515977055);
                                    composerStartRestartGroup.endReplaceGroup();
                                }
                            } else if (Intrinsics.areEqual(listState2, ListState.Running.INSTANCE)) {
                                composerStartRestartGroup.startReplaceGroup(1572915457);
                                RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getLISTING(), null, 0L, composerStartRestartGroup, 0, 6);
                                composerStartRestartGroup.endReplaceGroup();
                            } else if (listState2 instanceof ListState.Failed) {
                                composerStartRestartGroup.startReplaceGroup(1572917794);
                                RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.failed(((ListState.Failed) listState2).getMessage()), null, colors.getBad(), composerStartRestartGroup, 0, 2);
                                composerStartRestartGroup.endReplaceGroup();
                            } else if (arrayList2.size() > 80) {
                                composerStartRestartGroup.startReplaceGroup(1572921145);
                                RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.more(arrayList2.size() - 80), null, 0L, composerStartRestartGroup, 0, 6);
                                composerStartRestartGroup.endReplaceGroup();
                            } else {
                                composerStartRestartGroup.startReplaceGroup(1515977055);
                                composerStartRestartGroup.endReplaceGroup();
                            }
                        }
                        z3 = true;
                    }
                    function7 = function1111;
                    mapEmptyMap2 = map6;
                }
                Function2<? super String, ? super String, Boolean> function1112 = function7;
                Map<String, ? extends ListState> map17 = mapEmptyMap2;
                composerStartRestartGroup.endReplaceGroup();
                if (string.length() > 0) {
                    RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getNO_MATCH(), null, 0L, composerStartRestartGroup, 0, 6);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function8 = function1112;
                map3 = mapEmptyMap;
                z4 = z2;
                function9 = function6;
                map4 = map17;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return ModelsRolePickerKt.ModelPickerRows$lambda$12(groups, pick, isSelected, z4, function8, function9, map3, map4, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i3 |= CpioConstants.C_ISBLK;
        function4 = function2;
        i6 = i2 & 32;
        if (i6 != 0) {
            if ((196608 & i) == 0) {
                function5 = function3;
                if (composerStartRestartGroup.changedInstance(function5)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i3 |= i7;
            }
            i8 = i2 & 64;
            if (i8 != 0) {
                i3 |= 1572864;
                mapEmptyMap = map;
            } else {
                mapEmptyMap = map;
                if ((i & 1572864) == 0) {
                    if (composerStartRestartGroup.changedInstance(mapEmptyMap)) {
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
                if (composerStartRestartGroup.changedInstance(map2)) {
                    i11 = 8388608;
                } else {
                    i11 = 4194304;
                }
                i3 |= i11;
            }
            if ((i3 & 4793491) == 4793490) {
                if (i12 != 0) {
                    z2 = false;
                } else {
                    z2 = z;
                }
                if (i4 != 0) {
                    function4 = null;
                }
                if (i6 != 0) {
                    function6 = null;
                } else {
                    function6 = function5;
                }
                if (i8 != 0) {
                    mapEmptyMap = MapsKt.emptyMap();
                }
                if (i10 != 0) {
                    mapEmptyMap2 = MapsKt.emptyMap();
                } else {
                    mapEmptyMap2 = map2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(332352874, i3, -1, "com.wangzan101.mika.settings.ui.models.ModelPickerRows (ModelsRolePicker.kt:134)");
                }
                colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                Object[] objArr12 = new Object[0];
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ModelsRolePickerKt.ModelPickerRows$lambda$3$lambda$2();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                function7 = function4;
                mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr12, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
                string = StringsKt.trim((CharSequence) ModelPickerRows$lambda$4(mutableState)).toString();
                composerStartRestartGroup.startReplaceGroup(1563549487);
                List<? extends Pair<Provider, ? extends List<ModelOption>>> list113 = groups;
                it = list113.iterator();
                size = 0;
                while (it.hasNext()) {
                    size += ((List) ((Pair) it.next()).getSecond()).size();
                }
                if (size > 8) {
                    RowsKt.GroupLabel(ModelsCopy.INSTANCE.getPICK_FROM(), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), composerStartRestartGroup, 48, 0);
                    Modifier modifierM687paddingqDBjuR0$default12 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m6302constructorimpl(4), 7, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy12 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap12 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier12 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM687paddingqDBjuR0$default12);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy12, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap12, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl.getInserting()) {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier12, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance12 = BoxScopeInstance.INSTANCE;
                    String strModelPickerRows$lambda$15 = ModelPickerRows$lambda$4(mutableState);
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    zChanged = composerStartRestartGroup.changed(mutableState);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return ModelsRolePickerKt.ModelPickerRows$lambda$9$lambda$8$lambda$7(mutableState, (String) obj2);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return ModelsRolePickerKt.ModelPickerRows$lambda$9$lambda$8$lambda$7(mutableState, (String) obj2);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    PagePartsKt.SearchField(strModelPickerRows$lambda$15, (Function1) objRememberedValue2, ModelsCopy.INSTANCE.getFILTER_HINT(), TestTagKt.testTag(Modifier.INSTANCE, "model-filter"), null, composerStartRestartGroup, 3072, 16);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1563561406);
                it2 = list113.iterator();
                z3 = false;
                while (it2.hasNext()) {
                    Pair pair12 = (Pair) it2.next();
                    provider = (Provider) pair12.component1();
                    List list114 = (List) pair12.component2();
                    arrayList = new ArrayList();
                    while (r3.hasNext()) {
                        ModelOption modelOption12 = (ModelOption) obj;
                        str = string;
                        if (str.length() == 0) {
                            function10 = function7;
                            if (function10 != null) {
                                arrayList.add(obj);
                            } else {
                                arrayList.add(obj);
                            }
                        } else {
                            function10 = function7;
                        }
                        function7 = function10;
                    }
                    Function2<? super String, ? super String, Boolean> function1113 = function7;
                    arrayList2 = arrayList;
                    if (arrayList2.isEmpty()) {
                        RowsKt.GroupLabel(ModelsCopy.INSTANCE.providerName(provider), null, composerStartRestartGroup, 0, 2);
                        listState = mapEmptyMap.get(provider.getId());
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(168146256, true, new ModelsRolePickerKt$ModelPickerRows$3$1(arrayList2, function6, provider, listState, isSelected, pick, z2), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                        map5 = mapEmptyMap2;
                        listState2 = map5.get(provider.getId());
                        if (listState instanceof ListState.Failed) {
                            composerStartRestartGroup.startReplaceGroup(1572905877);
                            map6 = map5;
                            c = '0';
                            RowsKt.m9157FooterNoteFNF3uiM(((ListState.Failed) listState).getMessage(), TestTagKt.testTag(Modifier.INSTANCE, "manual-model-failed"), colors.getBad(), composerStartRestartGroup, 48, 0);
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            map6 = map5;
                            c = '0';
                            if (!Intrinsics.areEqual(listState, ListState.Running.INSTANCE)) {
                                if (Intrinsics.areEqual(listState2, ListState.Running.INSTANCE)) {
                                    composerStartRestartGroup.startReplaceGroup(1572915457);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getLISTING(), null, 0L, composerStartRestartGroup, 0, 6);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else if (listState2 instanceof ListState.Failed) {
                                    composerStartRestartGroup.startReplaceGroup(1572917794);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.failed(((ListState.Failed) listState2).getMessage()), null, colors.getBad(), composerStartRestartGroup, 0, 2);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else if (arrayList2.size() > 80) {
                                    composerStartRestartGroup.startReplaceGroup(1572921145);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.more(arrayList2.size() - 80), null, 0L, composerStartRestartGroup, 0, 6);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else {
                                    composerStartRestartGroup.startReplaceGroup(1515977055);
                                    composerStartRestartGroup.endReplaceGroup();
                                }
                            } else if (Intrinsics.areEqual(listState2, ListState.Running.INSTANCE)) {
                                composerStartRestartGroup.startReplaceGroup(1572915457);
                                RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getLISTING(), null, 0L, composerStartRestartGroup, 0, 6);
                                composerStartRestartGroup.endReplaceGroup();
                            } else if (listState2 instanceof ListState.Failed) {
                                composerStartRestartGroup.startReplaceGroup(1572917794);
                                RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.failed(((ListState.Failed) listState2).getMessage()), null, colors.getBad(), composerStartRestartGroup, 0, 2);
                                composerStartRestartGroup.endReplaceGroup();
                            } else if (arrayList2.size() > 80) {
                                composerStartRestartGroup.startReplaceGroup(1572921145);
                                RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.more(arrayList2.size() - 80), null, 0L, composerStartRestartGroup, 0, 6);
                                composerStartRestartGroup.endReplaceGroup();
                            } else {
                                composerStartRestartGroup.startReplaceGroup(1515977055);
                                composerStartRestartGroup.endReplaceGroup();
                            }
                        }
                        z3 = true;
                    } else {
                        RowsKt.GroupLabel(ModelsCopy.INSTANCE.providerName(provider), null, composerStartRestartGroup, 0, 2);
                        listState = mapEmptyMap.get(provider.getId());
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(168146256, true, new ModelsRolePickerKt$ModelPickerRows$3$1(arrayList2, function6, provider, listState, isSelected, pick, z2), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                        map5 = mapEmptyMap2;
                        listState2 = map5.get(provider.getId());
                        if (listState instanceof ListState.Failed) {
                            composerStartRestartGroup.startReplaceGroup(1572905877);
                            map6 = map5;
                            c = '0';
                            RowsKt.m9157FooterNoteFNF3uiM(((ListState.Failed) listState).getMessage(), TestTagKt.testTag(Modifier.INSTANCE, "manual-model-failed"), colors.getBad(), composerStartRestartGroup, 48, 0);
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            map6 = map5;
                            c = '0';
                            if (!Intrinsics.areEqual(listState, ListState.Running.INSTANCE)) {
                                if (Intrinsics.areEqual(listState2, ListState.Running.INSTANCE)) {
                                    composerStartRestartGroup.startReplaceGroup(1572915457);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getLISTING(), null, 0L, composerStartRestartGroup, 0, 6);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else if (listState2 instanceof ListState.Failed) {
                                    composerStartRestartGroup.startReplaceGroup(1572917794);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.failed(((ListState.Failed) listState2).getMessage()), null, colors.getBad(), composerStartRestartGroup, 0, 2);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else if (arrayList2.size() > 80) {
                                    composerStartRestartGroup.startReplaceGroup(1572921145);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.more(arrayList2.size() - 80), null, 0L, composerStartRestartGroup, 0, 6);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else {
                                    composerStartRestartGroup.startReplaceGroup(1515977055);
                                    composerStartRestartGroup.endReplaceGroup();
                                }
                            } else if (Intrinsics.areEqual(listState2, ListState.Running.INSTANCE)) {
                                composerStartRestartGroup.startReplaceGroup(1572915457);
                                RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getLISTING(), null, 0L, composerStartRestartGroup, 0, 6);
                                composerStartRestartGroup.endReplaceGroup();
                            } else if (listState2 instanceof ListState.Failed) {
                                composerStartRestartGroup.startReplaceGroup(1572917794);
                                RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.failed(((ListState.Failed) listState2).getMessage()), null, colors.getBad(), composerStartRestartGroup, 0, 2);
                                composerStartRestartGroup.endReplaceGroup();
                            } else if (arrayList2.size() > 80) {
                                composerStartRestartGroup.startReplaceGroup(1572921145);
                                RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.more(arrayList2.size() - 80), null, 0L, composerStartRestartGroup, 0, 6);
                                composerStartRestartGroup.endReplaceGroup();
                            } else {
                                composerStartRestartGroup.startReplaceGroup(1515977055);
                                composerStartRestartGroup.endReplaceGroup();
                            }
                        }
                        z3 = true;
                    }
                    function7 = function1113;
                    mapEmptyMap2 = map6;
                }
                Function2<? super String, ? super String, Boolean> function1114 = function7;
                Map<String, ? extends ListState> map18 = mapEmptyMap2;
                composerStartRestartGroup.endReplaceGroup();
                if (string.length() > 0) {
                    RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getNO_MATCH(), null, 0L, composerStartRestartGroup, 0, 6);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function8 = function1114;
                map3 = mapEmptyMap;
                z4 = z2;
                function9 = function6;
                map4 = map18;
            } else {
                if (i12 != 0) {
                    z2 = false;
                } else {
                    z2 = z;
                }
                if (i4 != 0) {
                    function4 = null;
                }
                if (i6 != 0) {
                    function6 = null;
                } else {
                    function6 = function5;
                }
                if (i8 != 0) {
                    mapEmptyMap = MapsKt.emptyMap();
                }
                if (i10 != 0) {
                    mapEmptyMap2 = MapsKt.emptyMap();
                } else {
                    mapEmptyMap2 = map2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(332352874, i3, -1, "com.wangzan101.mika.settings.ui.models.ModelPickerRows (ModelsRolePicker.kt:134)");
                }
                colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                Object[] objArr13 = new Object[0];
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ModelsRolePickerKt.ModelPickerRows$lambda$3$lambda$2();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                function7 = function4;
                mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr13, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
                string = StringsKt.trim((CharSequence) ModelPickerRows$lambda$4(mutableState)).toString();
                composerStartRestartGroup.startReplaceGroup(1563549487);
                List<? extends Pair<Provider, ? extends List<ModelOption>>> list115 = groups;
                it = list115.iterator();
                size = 0;
                while (it.hasNext()) {
                    size += ((List) ((Pair) it.next()).getSecond()).size();
                }
                if (size > 8) {
                    RowsKt.GroupLabel(ModelsCopy.INSTANCE.getPICK_FROM(), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), composerStartRestartGroup, 48, 0);
                    Modifier modifierM687paddingqDBjuR0$default13 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m6302constructorimpl(4), 7, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy13 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap13 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier13 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM687paddingqDBjuR0$default13);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy13, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap13, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl.getInserting()) {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier13, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance13 = BoxScopeInstance.INSTANCE;
                    String strModelPickerRows$lambda$16 = ModelPickerRows$lambda$4(mutableState);
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    zChanged = composerStartRestartGroup.changed(mutableState);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return ModelsRolePickerKt.ModelPickerRows$lambda$9$lambda$8$lambda$7(mutableState, (String) obj2);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return ModelsRolePickerKt.ModelPickerRows$lambda$9$lambda$8$lambda$7(mutableState, (String) obj2);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    PagePartsKt.SearchField(strModelPickerRows$lambda$16, (Function1) objRememberedValue2, ModelsCopy.INSTANCE.getFILTER_HINT(), TestTagKt.testTag(Modifier.INSTANCE, "model-filter"), null, composerStartRestartGroup, 3072, 16);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1563561406);
                it2 = list115.iterator();
                z3 = false;
                while (it2.hasNext()) {
                    Pair pair13 = (Pair) it2.next();
                    provider = (Provider) pair13.component1();
                    List list116 = (List) pair13.component2();
                    arrayList = new ArrayList();
                    while (r3.hasNext()) {
                        ModelOption modelOption13 = (ModelOption) obj;
                        str = string;
                        if (str.length() == 0) {
                            function10 = function7;
                            if (function10 != null) {
                                arrayList.add(obj);
                            } else {
                                arrayList.add(obj);
                            }
                        } else {
                            function10 = function7;
                        }
                        function7 = function10;
                    }
                    Function2<? super String, ? super String, Boolean> function1115 = function7;
                    arrayList2 = arrayList;
                    if (arrayList2.isEmpty()) {
                        RowsKt.GroupLabel(ModelsCopy.INSTANCE.providerName(provider), null, composerStartRestartGroup, 0, 2);
                        listState = mapEmptyMap.get(provider.getId());
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(168146256, true, new ModelsRolePickerKt$ModelPickerRows$3$1(arrayList2, function6, provider, listState, isSelected, pick, z2), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                        map5 = mapEmptyMap2;
                        listState2 = map5.get(provider.getId());
                        if (listState instanceof ListState.Failed) {
                            composerStartRestartGroup.startReplaceGroup(1572905877);
                            map6 = map5;
                            c = '0';
                            RowsKt.m9157FooterNoteFNF3uiM(((ListState.Failed) listState).getMessage(), TestTagKt.testTag(Modifier.INSTANCE, "manual-model-failed"), colors.getBad(), composerStartRestartGroup, 48, 0);
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            map6 = map5;
                            c = '0';
                            if (!Intrinsics.areEqual(listState, ListState.Running.INSTANCE)) {
                                if (Intrinsics.areEqual(listState2, ListState.Running.INSTANCE)) {
                                    composerStartRestartGroup.startReplaceGroup(1572915457);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getLISTING(), null, 0L, composerStartRestartGroup, 0, 6);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else if (listState2 instanceof ListState.Failed) {
                                    composerStartRestartGroup.startReplaceGroup(1572917794);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.failed(((ListState.Failed) listState2).getMessage()), null, colors.getBad(), composerStartRestartGroup, 0, 2);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else if (arrayList2.size() > 80) {
                                    composerStartRestartGroup.startReplaceGroup(1572921145);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.more(arrayList2.size() - 80), null, 0L, composerStartRestartGroup, 0, 6);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else {
                                    composerStartRestartGroup.startReplaceGroup(1515977055);
                                    composerStartRestartGroup.endReplaceGroup();
                                }
                            } else if (Intrinsics.areEqual(listState2, ListState.Running.INSTANCE)) {
                                composerStartRestartGroup.startReplaceGroup(1572915457);
                                RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getLISTING(), null, 0L, composerStartRestartGroup, 0, 6);
                                composerStartRestartGroup.endReplaceGroup();
                            } else if (listState2 instanceof ListState.Failed) {
                                composerStartRestartGroup.startReplaceGroup(1572917794);
                                RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.failed(((ListState.Failed) listState2).getMessage()), null, colors.getBad(), composerStartRestartGroup, 0, 2);
                                composerStartRestartGroup.endReplaceGroup();
                            } else if (arrayList2.size() > 80) {
                                composerStartRestartGroup.startReplaceGroup(1572921145);
                                RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.more(arrayList2.size() - 80), null, 0L, composerStartRestartGroup, 0, 6);
                                composerStartRestartGroup.endReplaceGroup();
                            } else {
                                composerStartRestartGroup.startReplaceGroup(1515977055);
                                composerStartRestartGroup.endReplaceGroup();
                            }
                        }
                        z3 = true;
                    } else {
                        RowsKt.GroupLabel(ModelsCopy.INSTANCE.providerName(provider), null, composerStartRestartGroup, 0, 2);
                        listState = mapEmptyMap.get(provider.getId());
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(168146256, true, new ModelsRolePickerKt$ModelPickerRows$3$1(arrayList2, function6, provider, listState, isSelected, pick, z2), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                        map5 = mapEmptyMap2;
                        listState2 = map5.get(provider.getId());
                        if (listState instanceof ListState.Failed) {
                            composerStartRestartGroup.startReplaceGroup(1572905877);
                            map6 = map5;
                            c = '0';
                            RowsKt.m9157FooterNoteFNF3uiM(((ListState.Failed) listState).getMessage(), TestTagKt.testTag(Modifier.INSTANCE, "manual-model-failed"), colors.getBad(), composerStartRestartGroup, 48, 0);
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            map6 = map5;
                            c = '0';
                            if (!Intrinsics.areEqual(listState, ListState.Running.INSTANCE)) {
                                if (Intrinsics.areEqual(listState2, ListState.Running.INSTANCE)) {
                                    composerStartRestartGroup.startReplaceGroup(1572915457);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getLISTING(), null, 0L, composerStartRestartGroup, 0, 6);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else if (listState2 instanceof ListState.Failed) {
                                    composerStartRestartGroup.startReplaceGroup(1572917794);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.failed(((ListState.Failed) listState2).getMessage()), null, colors.getBad(), composerStartRestartGroup, 0, 2);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else if (arrayList2.size() > 80) {
                                    composerStartRestartGroup.startReplaceGroup(1572921145);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.more(arrayList2.size() - 80), null, 0L, composerStartRestartGroup, 0, 6);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else {
                                    composerStartRestartGroup.startReplaceGroup(1515977055);
                                    composerStartRestartGroup.endReplaceGroup();
                                }
                            } else if (Intrinsics.areEqual(listState2, ListState.Running.INSTANCE)) {
                                composerStartRestartGroup.startReplaceGroup(1572915457);
                                RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getLISTING(), null, 0L, composerStartRestartGroup, 0, 6);
                                composerStartRestartGroup.endReplaceGroup();
                            } else if (listState2 instanceof ListState.Failed) {
                                composerStartRestartGroup.startReplaceGroup(1572917794);
                                RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.failed(((ListState.Failed) listState2).getMessage()), null, colors.getBad(), composerStartRestartGroup, 0, 2);
                                composerStartRestartGroup.endReplaceGroup();
                            } else if (arrayList2.size() > 80) {
                                composerStartRestartGroup.startReplaceGroup(1572921145);
                                RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.more(arrayList2.size() - 80), null, 0L, composerStartRestartGroup, 0, 6);
                                composerStartRestartGroup.endReplaceGroup();
                            } else {
                                composerStartRestartGroup.startReplaceGroup(1515977055);
                                composerStartRestartGroup.endReplaceGroup();
                            }
                        }
                        z3 = true;
                    }
                    function7 = function1115;
                    mapEmptyMap2 = map6;
                }
                Function2<? super String, ? super String, Boolean> function1116 = function7;
                Map<String, ? extends ListState> map19 = mapEmptyMap2;
                composerStartRestartGroup.endReplaceGroup();
                if (string.length() > 0) {
                    RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getNO_MATCH(), null, 0L, composerStartRestartGroup, 0, 6);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function8 = function1116;
                map3 = mapEmptyMap;
                z4 = z2;
                function9 = function6;
                map4 = map19;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return ModelsRolePickerKt.ModelPickerRows$lambda$12(groups, pick, isSelected, z4, function8, function9, map3, map4, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        function5 = function3;
        i8 = i2 & 64;
        if (i8 != 0) {
            i3 |= 1572864;
            mapEmptyMap = map;
        } else {
            mapEmptyMap = map;
            if ((i & 1572864) == 0) {
                if (composerStartRestartGroup.changedInstance(mapEmptyMap)) {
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
            if (composerStartRestartGroup.changedInstance(map2)) {
                i11 = 8388608;
            } else {
                i11 = 4194304;
            }
            i3 |= i11;
        }
        if ((i3 & 4793491) == 4793490) {
            if (i12 != 0) {
                z2 = false;
            } else {
                z2 = z;
            }
            if (i4 != 0) {
                function4 = null;
            }
            if (i6 != 0) {
                function6 = null;
            } else {
                function6 = function5;
            }
            if (i8 != 0) {
                mapEmptyMap = MapsKt.emptyMap();
            }
            if (i10 != 0) {
                mapEmptyMap2 = MapsKt.emptyMap();
            } else {
                mapEmptyMap2 = map2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(332352874, i3, -1, "com.wangzan101.mika.settings.ui.models.ModelPickerRows (ModelsRolePicker.kt:134)");
            }
            colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            Object[] objArr14 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ModelsRolePickerKt.ModelPickerRows$lambda$3$lambda$2();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            function7 = function4;
            mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr14, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
            string = StringsKt.trim((CharSequence) ModelPickerRows$lambda$4(mutableState)).toString();
            composerStartRestartGroup.startReplaceGroup(1563549487);
            List<? extends Pair<Provider, ? extends List<ModelOption>>> list117 = groups;
            it = list117.iterator();
            size = 0;
            while (it.hasNext()) {
                size += ((List) ((Pair) it.next()).getSecond()).size();
            }
            if (size > 8) {
                RowsKt.GroupLabel(ModelsCopy.INSTANCE.getPICK_FROM(), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), composerStartRestartGroup, 48, 0);
                Modifier modifierM687paddingqDBjuR0$default14 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m6302constructorimpl(4), 7, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy14 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap14 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier14 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM687paddingqDBjuR0$default14);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy14, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap14, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl.getInserting()) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier14, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance14 = BoxScopeInstance.INSTANCE;
                String strModelPickerRows$lambda$17 = ModelPickerRows$lambda$4(mutableState);
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChanged = composerStartRestartGroup.changed(mutableState);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ModelsRolePickerKt.ModelPickerRows$lambda$9$lambda$8$lambda$7(mutableState, (String) obj2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ModelsRolePickerKt.ModelPickerRows$lambda$9$lambda$8$lambda$7(mutableState, (String) obj2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                PagePartsKt.SearchField(strModelPickerRows$lambda$17, (Function1) objRememberedValue2, ModelsCopy.INSTANCE.getFILTER_HINT(), TestTagKt.testTag(Modifier.INSTANCE, "model-filter"), null, composerStartRestartGroup, 3072, 16);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1563561406);
            it2 = list117.iterator();
            z3 = false;
            while (it2.hasNext()) {
                Pair pair14 = (Pair) it2.next();
                provider = (Provider) pair14.component1();
                List list118 = (List) pair14.component2();
                arrayList = new ArrayList();
                while (r3.hasNext()) {
                    ModelOption modelOption14 = (ModelOption) obj;
                    str = string;
                    if (str.length() == 0) {
                        function10 = function7;
                        if (function10 != null) {
                            arrayList.add(obj);
                        } else {
                            arrayList.add(obj);
                        }
                    } else {
                        function10 = function7;
                    }
                    function7 = function10;
                }
                Function2<? super String, ? super String, Boolean> function1117 = function7;
                arrayList2 = arrayList;
                if (arrayList2.isEmpty()) {
                    RowsKt.GroupLabel(ModelsCopy.INSTANCE.providerName(provider), null, composerStartRestartGroup, 0, 2);
                    listState = mapEmptyMap.get(provider.getId());
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(168146256, true, new ModelsRolePickerKt$ModelPickerRows$3$1(arrayList2, function6, provider, listState, isSelected, pick, z2), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                    map5 = mapEmptyMap2;
                    listState2 = map5.get(provider.getId());
                    if (listState instanceof ListState.Failed) {
                        composerStartRestartGroup.startReplaceGroup(1572905877);
                        map6 = map5;
                        c = '0';
                        RowsKt.m9157FooterNoteFNF3uiM(((ListState.Failed) listState).getMessage(), TestTagKt.testTag(Modifier.INSTANCE, "manual-model-failed"), colors.getBad(), composerStartRestartGroup, 48, 0);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        map6 = map5;
                        c = '0';
                        if (!Intrinsics.areEqual(listState, ListState.Running.INSTANCE)) {
                            if (Intrinsics.areEqual(listState2, ListState.Running.INSTANCE)) {
                                composerStartRestartGroup.startReplaceGroup(1572915457);
                                RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getLISTING(), null, 0L, composerStartRestartGroup, 0, 6);
                                composerStartRestartGroup.endReplaceGroup();
                            } else if (listState2 instanceof ListState.Failed) {
                                composerStartRestartGroup.startReplaceGroup(1572917794);
                                RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.failed(((ListState.Failed) listState2).getMessage()), null, colors.getBad(), composerStartRestartGroup, 0, 2);
                                composerStartRestartGroup.endReplaceGroup();
                            } else if (arrayList2.size() > 80) {
                                composerStartRestartGroup.startReplaceGroup(1572921145);
                                RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.more(arrayList2.size() - 80), null, 0L, composerStartRestartGroup, 0, 6);
                                composerStartRestartGroup.endReplaceGroup();
                            } else {
                                composerStartRestartGroup.startReplaceGroup(1515977055);
                                composerStartRestartGroup.endReplaceGroup();
                            }
                        } else if (Intrinsics.areEqual(listState2, ListState.Running.INSTANCE)) {
                            composerStartRestartGroup.startReplaceGroup(1572915457);
                            RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getLISTING(), null, 0L, composerStartRestartGroup, 0, 6);
                            composerStartRestartGroup.endReplaceGroup();
                        } else if (listState2 instanceof ListState.Failed) {
                            composerStartRestartGroup.startReplaceGroup(1572917794);
                            RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.failed(((ListState.Failed) listState2).getMessage()), null, colors.getBad(), composerStartRestartGroup, 0, 2);
                            composerStartRestartGroup.endReplaceGroup();
                        } else if (arrayList2.size() > 80) {
                            composerStartRestartGroup.startReplaceGroup(1572921145);
                            RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.more(arrayList2.size() - 80), null, 0L, composerStartRestartGroup, 0, 6);
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            composerStartRestartGroup.startReplaceGroup(1515977055);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                    }
                    z3 = true;
                } else {
                    RowsKt.GroupLabel(ModelsCopy.INSTANCE.providerName(provider), null, composerStartRestartGroup, 0, 2);
                    listState = mapEmptyMap.get(provider.getId());
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(168146256, true, new ModelsRolePickerKt$ModelPickerRows$3$1(arrayList2, function6, provider, listState, isSelected, pick, z2), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                    map5 = mapEmptyMap2;
                    listState2 = map5.get(provider.getId());
                    if (listState instanceof ListState.Failed) {
                        composerStartRestartGroup.startReplaceGroup(1572905877);
                        map6 = map5;
                        c = '0';
                        RowsKt.m9157FooterNoteFNF3uiM(((ListState.Failed) listState).getMessage(), TestTagKt.testTag(Modifier.INSTANCE, "manual-model-failed"), colors.getBad(), composerStartRestartGroup, 48, 0);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        map6 = map5;
                        c = '0';
                        if (!Intrinsics.areEqual(listState, ListState.Running.INSTANCE)) {
                            if (Intrinsics.areEqual(listState2, ListState.Running.INSTANCE)) {
                                composerStartRestartGroup.startReplaceGroup(1572915457);
                                RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getLISTING(), null, 0L, composerStartRestartGroup, 0, 6);
                                composerStartRestartGroup.endReplaceGroup();
                            } else if (listState2 instanceof ListState.Failed) {
                                composerStartRestartGroup.startReplaceGroup(1572917794);
                                RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.failed(((ListState.Failed) listState2).getMessage()), null, colors.getBad(), composerStartRestartGroup, 0, 2);
                                composerStartRestartGroup.endReplaceGroup();
                            } else if (arrayList2.size() > 80) {
                                composerStartRestartGroup.startReplaceGroup(1572921145);
                                RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.more(arrayList2.size() - 80), null, 0L, composerStartRestartGroup, 0, 6);
                                composerStartRestartGroup.endReplaceGroup();
                            } else {
                                composerStartRestartGroup.startReplaceGroup(1515977055);
                                composerStartRestartGroup.endReplaceGroup();
                            }
                        } else if (Intrinsics.areEqual(listState2, ListState.Running.INSTANCE)) {
                            composerStartRestartGroup.startReplaceGroup(1572915457);
                            RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getLISTING(), null, 0L, composerStartRestartGroup, 0, 6);
                            composerStartRestartGroup.endReplaceGroup();
                        } else if (listState2 instanceof ListState.Failed) {
                            composerStartRestartGroup.startReplaceGroup(1572917794);
                            RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.failed(((ListState.Failed) listState2).getMessage()), null, colors.getBad(), composerStartRestartGroup, 0, 2);
                            composerStartRestartGroup.endReplaceGroup();
                        } else if (arrayList2.size() > 80) {
                            composerStartRestartGroup.startReplaceGroup(1572921145);
                            RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.more(arrayList2.size() - 80), null, 0L, composerStartRestartGroup, 0, 6);
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            composerStartRestartGroup.startReplaceGroup(1515977055);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                    }
                    z3 = true;
                }
                function7 = function1117;
                mapEmptyMap2 = map6;
            }
            Function2<? super String, ? super String, Boolean> function1118 = function7;
            Map<String, ? extends ListState> map110 = mapEmptyMap2;
            composerStartRestartGroup.endReplaceGroup();
            if (string.length() > 0) {
                RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getNO_MATCH(), null, 0L, composerStartRestartGroup, 0, 6);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function8 = function1118;
            map3 = mapEmptyMap;
            z4 = z2;
            function9 = function6;
            map4 = map110;
        } else {
            if (i12 != 0) {
                z2 = false;
            } else {
                z2 = z;
            }
            if (i4 != 0) {
                function4 = null;
            }
            if (i6 != 0) {
                function6 = null;
            } else {
                function6 = function5;
            }
            if (i8 != 0) {
                mapEmptyMap = MapsKt.emptyMap();
            }
            if (i10 != 0) {
                mapEmptyMap2 = MapsKt.emptyMap();
            } else {
                mapEmptyMap2 = map2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(332352874, i3, -1, "com.wangzan101.mika.settings.ui.models.ModelPickerRows (ModelsRolePicker.kt:134)");
            }
            colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            Object[] objArr15 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ModelsRolePickerKt.ModelPickerRows$lambda$3$lambda$2();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            function7 = function4;
            mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr15, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
            string = StringsKt.trim((CharSequence) ModelPickerRows$lambda$4(mutableState)).toString();
            composerStartRestartGroup.startReplaceGroup(1563549487);
            List<? extends Pair<Provider, ? extends List<ModelOption>>> list119 = groups;
            it = list119.iterator();
            size = 0;
            while (it.hasNext()) {
                size += ((List) ((Pair) it.next()).getSecond()).size();
            }
            if (size > 8) {
                RowsKt.GroupLabel(ModelsCopy.INSTANCE.getPICK_FROM(), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), composerStartRestartGroup, 48, 0);
                Modifier modifierM687paddingqDBjuR0$default15 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m6302constructorimpl(4), 7, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy15 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap15 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier15 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM687paddingqDBjuR0$default15);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy15, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap15, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl.getInserting()) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier15, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance15 = BoxScopeInstance.INSTANCE;
                String strModelPickerRows$lambda$18 = ModelPickerRows$lambda$4(mutableState);
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChanged = composerStartRestartGroup.changed(mutableState);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ModelsRolePickerKt.ModelPickerRows$lambda$9$lambda$8$lambda$7(mutableState, (String) obj2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ModelsRolePickerKt.ModelPickerRows$lambda$9$lambda$8$lambda$7(mutableState, (String) obj2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                PagePartsKt.SearchField(strModelPickerRows$lambda$18, (Function1) objRememberedValue2, ModelsCopy.INSTANCE.getFILTER_HINT(), TestTagKt.testTag(Modifier.INSTANCE, "model-filter"), null, composerStartRestartGroup, 3072, 16);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1563561406);
            it2 = list119.iterator();
            z3 = false;
            while (it2.hasNext()) {
                Pair pair15 = (Pair) it2.next();
                provider = (Provider) pair15.component1();
                List list1110 = (List) pair15.component2();
                arrayList = new ArrayList();
                while (r3.hasNext()) {
                    ModelOption modelOption15 = (ModelOption) obj;
                    str = string;
                    if (str.length() == 0) {
                        function10 = function7;
                        if (function10 != null) {
                            arrayList.add(obj);
                        } else {
                            arrayList.add(obj);
                        }
                    } else {
                        function10 = function7;
                    }
                    function7 = function10;
                }
                Function2<? super String, ? super String, Boolean> function1119 = function7;
                arrayList2 = arrayList;
                if (arrayList2.isEmpty()) {
                    RowsKt.GroupLabel(ModelsCopy.INSTANCE.providerName(provider), null, composerStartRestartGroup, 0, 2);
                    listState = mapEmptyMap.get(provider.getId());
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(168146256, true, new ModelsRolePickerKt$ModelPickerRows$3$1(arrayList2, function6, provider, listState, isSelected, pick, z2), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                    map5 = mapEmptyMap2;
                    listState2 = map5.get(provider.getId());
                    if (listState instanceof ListState.Failed) {
                        composerStartRestartGroup.startReplaceGroup(1572905877);
                        map6 = map5;
                        c = '0';
                        RowsKt.m9157FooterNoteFNF3uiM(((ListState.Failed) listState).getMessage(), TestTagKt.testTag(Modifier.INSTANCE, "manual-model-failed"), colors.getBad(), composerStartRestartGroup, 48, 0);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        map6 = map5;
                        c = '0';
                        if (!Intrinsics.areEqual(listState, ListState.Running.INSTANCE)) {
                            if (Intrinsics.areEqual(listState2, ListState.Running.INSTANCE)) {
                                composerStartRestartGroup.startReplaceGroup(1572915457);
                                RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getLISTING(), null, 0L, composerStartRestartGroup, 0, 6);
                                composerStartRestartGroup.endReplaceGroup();
                            } else if (listState2 instanceof ListState.Failed) {
                                composerStartRestartGroup.startReplaceGroup(1572917794);
                                RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.failed(((ListState.Failed) listState2).getMessage()), null, colors.getBad(), composerStartRestartGroup, 0, 2);
                                composerStartRestartGroup.endReplaceGroup();
                            } else if (arrayList2.size() > 80) {
                                composerStartRestartGroup.startReplaceGroup(1572921145);
                                RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.more(arrayList2.size() - 80), null, 0L, composerStartRestartGroup, 0, 6);
                                composerStartRestartGroup.endReplaceGroup();
                            } else {
                                composerStartRestartGroup.startReplaceGroup(1515977055);
                                composerStartRestartGroup.endReplaceGroup();
                            }
                        } else if (Intrinsics.areEqual(listState2, ListState.Running.INSTANCE)) {
                            composerStartRestartGroup.startReplaceGroup(1572915457);
                            RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getLISTING(), null, 0L, composerStartRestartGroup, 0, 6);
                            composerStartRestartGroup.endReplaceGroup();
                        } else if (listState2 instanceof ListState.Failed) {
                            composerStartRestartGroup.startReplaceGroup(1572917794);
                            RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.failed(((ListState.Failed) listState2).getMessage()), null, colors.getBad(), composerStartRestartGroup, 0, 2);
                            composerStartRestartGroup.endReplaceGroup();
                        } else if (arrayList2.size() > 80) {
                            composerStartRestartGroup.startReplaceGroup(1572921145);
                            RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.more(arrayList2.size() - 80), null, 0L, composerStartRestartGroup, 0, 6);
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            composerStartRestartGroup.startReplaceGroup(1515977055);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                    }
                    z3 = true;
                } else {
                    RowsKt.GroupLabel(ModelsCopy.INSTANCE.providerName(provider), null, composerStartRestartGroup, 0, 2);
                    listState = mapEmptyMap.get(provider.getId());
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(168146256, true, new ModelsRolePickerKt$ModelPickerRows$3$1(arrayList2, function6, provider, listState, isSelected, pick, z2), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                    map5 = mapEmptyMap2;
                    listState2 = map5.get(provider.getId());
                    if (listState instanceof ListState.Failed) {
                        composerStartRestartGroup.startReplaceGroup(1572905877);
                        map6 = map5;
                        c = '0';
                        RowsKt.m9157FooterNoteFNF3uiM(((ListState.Failed) listState).getMessage(), TestTagKt.testTag(Modifier.INSTANCE, "manual-model-failed"), colors.getBad(), composerStartRestartGroup, 48, 0);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        map6 = map5;
                        c = '0';
                        if (!Intrinsics.areEqual(listState, ListState.Running.INSTANCE)) {
                            if (Intrinsics.areEqual(listState2, ListState.Running.INSTANCE)) {
                                composerStartRestartGroup.startReplaceGroup(1572915457);
                                RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getLISTING(), null, 0L, composerStartRestartGroup, 0, 6);
                                composerStartRestartGroup.endReplaceGroup();
                            } else if (listState2 instanceof ListState.Failed) {
                                composerStartRestartGroup.startReplaceGroup(1572917794);
                                RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.failed(((ListState.Failed) listState2).getMessage()), null, colors.getBad(), composerStartRestartGroup, 0, 2);
                                composerStartRestartGroup.endReplaceGroup();
                            } else if (arrayList2.size() > 80) {
                                composerStartRestartGroup.startReplaceGroup(1572921145);
                                RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.more(arrayList2.size() - 80), null, 0L, composerStartRestartGroup, 0, 6);
                                composerStartRestartGroup.endReplaceGroup();
                            } else {
                                composerStartRestartGroup.startReplaceGroup(1515977055);
                                composerStartRestartGroup.endReplaceGroup();
                            }
                        } else if (Intrinsics.areEqual(listState2, ListState.Running.INSTANCE)) {
                            composerStartRestartGroup.startReplaceGroup(1572915457);
                            RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getLISTING(), null, 0L, composerStartRestartGroup, 0, 6);
                            composerStartRestartGroup.endReplaceGroup();
                        } else if (listState2 instanceof ListState.Failed) {
                            composerStartRestartGroup.startReplaceGroup(1572917794);
                            RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.failed(((ListState.Failed) listState2).getMessage()), null, colors.getBad(), composerStartRestartGroup, 0, 2);
                            composerStartRestartGroup.endReplaceGroup();
                        } else if (arrayList2.size() > 80) {
                            composerStartRestartGroup.startReplaceGroup(1572921145);
                            RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.more(arrayList2.size() - 80), null, 0L, composerStartRestartGroup, 0, 6);
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            composerStartRestartGroup.startReplaceGroup(1515977055);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                    }
                    z3 = true;
                }
                function7 = function1119;
                mapEmptyMap2 = map6;
            }
            Function2<? super String, ? super String, Boolean> function11110 = function7;
            Map<String, ? extends ListState> map111 = mapEmptyMap2;
            composerStartRestartGroup.endReplaceGroup();
            if (string.length() > 0) {
                RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getNO_MATCH(), null, 0L, composerStartRestartGroup, 0, 6);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function8 = function11110;
            map3 = mapEmptyMap;
            z4 = z2;
            function9 = function6;
            map4 = map111;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return ModelsRolePickerKt.ModelPickerRows$lambda$12(groups, pick, isSelected, z4, function8, function9, map3, map4, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState ModelPickerRows$lambda$3$lambda$2() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
    }

    private static final String ModelPickerRows$lambda$4(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModelPickerRows$lambda$9$lambda$8$lambda$7(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    public static final void ManualModel(final Provider p, final ListState listState, final boolean z, final Function1<? super String, Unit> onUse, Composer composer, final int i) {
        int i2;
        ProviderConfig.Kind kind;
        Intrinsics.checkNotNullParameter(p, "p");
        Intrinsics.checkNotNullParameter(onUse, "onUse");
        Composer composerStartRestartGroup = composer.startRestartGroup(-442024850);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(p) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? composerStartRestartGroup.changed(listState) : composerStartRestartGroup.changedInstance(listState) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onUse) ? 2048 : 1024;
        }
        int i3 = i2;
        if ((i3 & 1171) == 1170 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-442024850, i3, -1, "com.wangzan101.mika.settings.ui.models.ManualModel (ModelsRolePicker.kt:179)");
            }
            boolean z2 = false;
            Object[] objArr = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ModelsRolePickerKt.ManualModel$lambda$14$lambda$13();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            final MutableState mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
            boolean zAreEqual = Intrinsics.areEqual(listState, ListState.Running.INSTANCE);
            if (!StringsKt.isBlank(ManualModel$lambda$15(mutableState)) && !zAreEqual) {
                z2 = true;
            }
            ModelSetupCopy modelSetupCopy = ModelSetupCopy.INSTANCE;
            ProviderPreset providerPresetForHost = ProviderPresets.INSTANCE.forHost(p.getBaseUrl());
            if (providerPresetForHost == null || (kind = providerPresetForHost.getKind()) == null) {
                kind = p.getKind();
            }
            String strModelExample = modelSetupCopy.modelExample(kind);
            String model_name = ModelsCopy.INSTANCE.getMODEL_NAME();
            String strManualModel$lambda$15 = ManualModel$lambda$15(mutableState);
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged = composerStartRestartGroup.changed(mutableState);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ModelsRolePickerKt.ManualModel$lambda$18$lambda$17(mutableState, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            RowsKt.m9160InputRowzpcZPOU(model_name, strManualModel$lambda$15, (Function1) objRememberedValue2, strModelExample, z, 0, false, 0.0f, TestTagKt.testTag(Modifier.INSTANCE, "manual-model"), null, null, null, ComposableLambdaKt.rememberComposableLambda(2024907716, true, new AnonymousClass2(zAreEqual, z2, onUse, mutableState), composerStartRestartGroup, 54), composerStartRestartGroup, (57344 & (i3 << 6)) | 100663296, 384, 3808);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ModelsRolePickerKt.ManualModel$lambda$19(p, listState, z, onUse, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState ManualModel$lambda$14$lambda$13() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ManualModel$lambda$15(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$ManualModel$2, reason: invalid class name */
    /* JADX INFO: compiled from: ModelsRolePicker.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass2 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ boolean $enabled;
        final /* synthetic */ MutableState<String> $name$delegate;
        final /* synthetic */ Function1<String, Unit> $onUse;
        final /* synthetic */ boolean $running;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(boolean z, boolean z2, Function1<? super String, Unit> function1, MutableState<String> mutableState) {
            this.$running = z;
            this.$enabled = z2;
            this.$onUse = function1;
            this.$name$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            long ink3;
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2024907716, i, -1, "com.wangzan101.mika.settings.ui.models.ManualModel.<anonymous> (ModelsRolePicker.kt:185)");
            }
            String testing = this.$running ? ModelSetupCopy.INSTANCE.getTESTING() : ModelsCopy.INSTANCE.getUSE();
            Modifier.Companion companion = Modifier.INSTANCE;
            boolean z = this.$enabled;
            composer.startReplaceGroup(-1633490746);
            boolean zChanged = composer.changed(this.$onUse) | composer.changed(this.$name$delegate);
            final Function1<String, Unit> function1 = this.$onUse;
            final MutableState<String> mutableState = this.$name$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelsRolePickerKt$ManualModel$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ModelsRolePickerKt.AnonymousClass2.invoke$lambda$1$lambda$0(function1, mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            Modifier modifierTestTag = TestTagKt.testTag(ClickableKt.m271clickableXHw0xAI$default(companion, z, null, null, (Function0) objRememberedValue, 6, null), "manual-model-use");
            TextStyle label = MikaType.INSTANCE.getLabel();
            if (this.$enabled) {
                composer.startReplaceGroup(316137962);
                ink3 = MikaTheme.INSTANCE.getColors(composer, 6).getAccent();
            } else {
                composer.startReplaceGroup(316138888);
                ink3 = MikaTheme.INSTANCE.getColors(composer, 6).getInk3();
            }
            composer.endReplaceGroup();
            TextKt.m2375Text4IGK_g(testing, modifierTestTag, ink3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, label, composer, 0, 1572864, 65528);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Function1 function1, MutableState mutableState) {
            function1.invoke(StringsKt.trim((CharSequence) ModelsRolePickerKt.ManualModel$lambda$15(mutableState)).toString());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ManualModel$lambda$18$lambda$17(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }
}

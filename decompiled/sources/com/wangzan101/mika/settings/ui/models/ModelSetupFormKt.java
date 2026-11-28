package com.wangzan101.mika.settings.ui.models;

import android.content.Context;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.FlowLayoutKt;
import androidx.compose.foundation.layout.FlowRowScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.general.HistoryRead;
import com.wangzan101.mika.core.model.ApiKeyText;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.settings.ProviderPreset;
import com.wangzan101.mika.settings.ProviderPresets;
import com.wangzan101.mika.ui.MainActivityKt;
import com.wangzan101.mika.ui.components.ButtonKind;
import com.wangzan101.mika.ui.components.ButtonSize;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.components.DialogKt;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.ui.theme.MikaType;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: ModelSetupForm.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0002\u0010\b\u001a\u001f\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rH\u0001¢\u0006\u0002\u0010\u000e\u001a+\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\r2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00010\u0014H\u0003¢\u0006\u0002\u0010\u0015¨\u0006\u0016²\u0006\n\u0010\u0017\u001a\u00020\u0007X\u008a\u008e\u0002²\u0006\n\u0010\u0018\u001a\u00020\u0007X\u008a\u008e\u0002"}, d2 = {"AddProviderForm", "", "ui", "Lcom/wangzan101/mika/settings/ui/models/ModelSetupUi;", "actions", "Lcom/wangzan101/mika/settings/ui/models/ModelSetupActions;", "standalone", "", "(Lcom/wangzan101/mika/settings/ui/models/ModelSetupUi;Lcom/wangzan101/mika/settings/ui/models/ModelSetupActions;ZLandroidx/compose/runtime/Composer;II)V", "ApiKeyNoticeNote", HistoryRead.NOTICE, "Lcom/wangzan101/mika/core/model/ApiKeyText$Notice;", "tag", "", "(Lcom/wangzan101/mika/core/model/ApiKeyText$Notice;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)V", "PresetSuggestion", "f", "Lcom/wangzan101/mika/settings/ui/models/AddForm;", "label", "onUse", "Lkotlin/Function0;", "(Lcom/wangzan101/mika/settings/ui/models/AddForm;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_release", "showKey", "confirmUntested"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ModelSetupFormKt {

    /* JADX INFO: compiled from: ModelSetupForm.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ApiKeyText.Notice.values().length];
            try {
                iArr[ApiKeyText.Notice.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ApiKeyText.Notice.InvisibleRemoved.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ApiKeyText.Notice.IllegalCharacters.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddProviderForm$lambda$19(ModelSetupUi modelSetupUi, ModelSetupActions modelSetupActions, boolean z, int i, int i2, Composer composer, int i3) {
        AddProviderForm(modelSetupUi, modelSetupActions, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ApiKeyNoticeNote$lambda$20(ApiKeyText.Notice notice, String str, int i, int i2, Composer composer, int i3) {
        ApiKeyNoticeNote(notice, str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PresetSuggestion$lambda$21(AddForm addForm, String str, Function0 function0, int i, Composer composer, int i2) {
        PresetSuggestion(addForm, str, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ boolean access$AddProviderForm$lambda$1(MutableState mutableState) {
        return AddProviderForm$lambda$1(mutableState);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0357  */
    /* JADX WARN: Code duplicated, block: B:102:0x035f  */
    /* JADX WARN: Code duplicated, block: B:106:0x0384  */
    /* JADX WARN: Code duplicated, block: B:109:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:113:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:116:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:117:0x0406  */
    /* JADX WARN: Code duplicated, block: B:120:0x0452  */
    /* JADX WARN: Code duplicated, block: B:121:0x0455  */
    /* JADX WARN: Code duplicated, block: B:124:0x045e  */
    /* JADX WARN: Code duplicated, block: B:125:0x0460  */
    /* JADX WARN: Code duplicated, block: B:128:0x04e1  */
    /* JADX WARN: Code duplicated, block: B:129:0x04ec  */
    /* JADX WARN: Code duplicated, block: B:132:0x0535  */
    /* JADX WARN: Code duplicated, block: B:134:0x0544  */
    /* JADX WARN: Code duplicated, block: B:138:0x05b7  */
    /* JADX WARN: Code duplicated, block: B:141:0x05c0  */
    /* JADX WARN: Code duplicated, block: B:143:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x007c  */
    /* JADX WARN: Code duplicated, block: B:42:0x007f  */
    /* JADX WARN: Code duplicated, block: B:43:0x0082  */
    /* JADX WARN: Code duplicated, block: B:46:0x008a  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:56:0x0154  */
    /* JADX WARN: Code duplicated, block: B:59:0x0208  */
    /* JADX WARN: Code duplicated, block: B:61:0x020e  */
    /* JADX WARN: Code duplicated, block: B:62:0x0215  */
    /* JADX WARN: Code duplicated, block: B:65:0x0241  */
    /* JADX WARN: Code duplicated, block: B:66:0x0243  */
    /* JADX WARN: Code duplicated, block: B:69:0x024f  */
    /* JADX WARN: Code duplicated, block: B:71:0x0257  */
    /* JADX WARN: Code duplicated, block: B:73:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:76:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:81:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:86:0x030e  */
    /* JADX WARN: Code duplicated, block: B:90:0x0318  */
    /* JADX WARN: Code duplicated, block: B:93:0x0336  */
    /* JADX WARN: Code duplicated, block: B:94:0x0339  */
    /* JADX WARN: Code duplicated, block: B:96:0x0349  */
    /* JADX WARN: Code duplicated, block: B:97:0x034b  */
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
    public static final void AddProviderForm(final ModelSetupUi ui, final ModelSetupActions actions, boolean z, Composer composer, final int i, final int i2) {
        int i3;
        boolean z2;
        int i4;
        boolean z3;
        MikaColors colors;
        final AddForm form;
        Object objRememberedValue;
        Object objRememberedValue2;
        MutableState mutableState;
        float f;
        String urlProblem;
        final ProviderPreset suggestedPreset;
        boolean z4;
        boolean zChangedInstance;
        Object objRememberedValue3;
        AddForm addForm;
        String unencryptedWarning;
        String test_and_save;
        ListState test;
        ListState.Failed failed;
        Object objRememberedValue4;
        final MutableState mutableState2;
        Object objRememberedValue5;
        String manual_on;
        boolean z5;
        boolean zChangedInstance2;
        Object objRememberedValue6;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(ui, "ui");
        Intrinsics.checkNotNullParameter(actions, "actions");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1950155977);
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
            i3 |= composerStartRestartGroup.changed(actions) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 == 0) {
            if ((i & 384) == 0) {
                z2 = z;
                i3 |= composerStartRestartGroup.changed(z2) ? 256 : 128;
            }
            i4 = i3;
            if ((i4 & 147) == 146 || !composerStartRestartGroup.getSkipping()) {
                if (i5 != 0) {
                    z3 = false;
                } else {
                    z3 = z2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1950155977, i4, -1, "com.wangzan101.mika.settings.ui.models.AddProviderForm (ModelSetupForm.kt:59)");
                }
                colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                form = ui.getForm();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                MutableState mutableState3 = (MutableState) objRememberedValue;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                mutableState = (MutableState) objRememberedValue2;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1494142243);
                if (!z3) {
                    TextKt.m2375Text4IGK_g(ModelsCopy.INSTANCE.getADD_PROVIDER(), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(16), 0.0f, Dp.m6302constructorimpl(8), 5, null), 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composerStartRestartGroup, 196656, 1572864, 65500);
                }
                composerStartRestartGroup.endReplaceGroup();
                AccountSignInKt.AccountSignInGroup(ui, actions.getOpenSignIn(), actions.getOpenProvider(), composerStartRestartGroup, i4 & 14);
                RowsKt.GroupLabel(ModelsCopy.INSTANCE.getKEY_GROUP(), null, composerStartRestartGroup, 0, 2);
                f = 8;
                FlowLayoutKt.FlowRow(PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, Dp.m6302constructorimpl(12), 7, null), Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f)), Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f)), 0, 0, null, ComposableLambdaKt.rememberComposableLambda(-1806978020, true, new AnonymousClass1(form, actions), composerStartRestartGroup, 54), composerStartRestartGroup, 1573302, 56);
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(329101514, true, new AnonymousClass2(form, actions, colors, mutableState3), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                composerStartRestartGroup.startReplaceGroup(-1493855893);
                if (!form.getNoList()) {
                    if (form.getManual()) {
                        manual_on = ModelSetupCopy.INSTANCE.getMANUAL_OFF();
                    } else {
                        manual_on = ModelSetupCopy.INSTANCE.getMANUAL_ON();
                    }
                    Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m6302constructorimpl(16), Dp.m6302constructorimpl(f), 0.0f, 0.0f, 12, null);
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    if ((i4 & 112) == 32) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    zChangedInstance2 = z5 | composerStartRestartGroup.changedInstance(form);
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance2 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupFormKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ModelSetupFormKt.AddProviderForm$lambda$7$lambda$6(actions, form);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    TextKt.m2375Text4IGK_g(manual_on, TestTagKt.testTag(PaddingKt.m685paddingVpY3zN4$default(ClickableKt.m271clickableXHw0xAI$default(modifierM687paddingqDBjuR0$default, false, null, null, (Function0) objRememberedValue6, 7, null), 0.0f, Dp.m6302constructorimpl(4), 1, null), "setup-manual-model"), colors.getAccent(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composerStartRestartGroup, 0, 1572864, 65528);
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1493845061);
                if (r15.getManual() && !form.getNoList()) {
                    RowsKt.m9157FooterNoteFNF3uiM(UiTextKt.tr(R.string.model_manual_catalog_note, new Object[0]), TestTagKt.testTag(Modifier.INSTANCE, "setup-manual-note"), 0L, composerStartRestartGroup, 48, 4);
                }
                composerStartRestartGroup.endReplaceGroup();
                urlProblem = r15.getUrlProblem();
                if (urlProblem != null || !r15.getUrlEditable() || StringsKt.isBlank(r15.getBaseUrl())) {
                    urlProblem = null;
                }
                composerStartRestartGroup.startReplaceGroup(-1493838660);
                if (urlProblem != null) {
                    RowsKt.m9157FooterNoteFNF3uiM(urlProblem, null, colors.getBad(), composerStartRestartGroup, 0, 2);
                    Unit unit = Unit.INSTANCE;
                    Unit unit2 = Unit.INSTANCE;
                }
                composerStartRestartGroup.endReplaceGroup();
                suggestedPreset = r15.getSuggestedPreset();
                composerStartRestartGroup.startReplaceGroup(-1493836655);
                if (suggestedPreset == null) {
                    addForm = r15;
                } else {
                    String label = suggestedPreset.getLabel();
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    if ((i4 & 112) == 32) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    zChangedInstance = composerStartRestartGroup.changedInstance(suggestedPreset) | z4;
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupFormKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ModelSetupFormKt.AddProviderForm$lambda$12$lambda$11$lambda$10(actions, suggestedPreset);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    addForm = r15;
                    PresetSuggestion(addForm, label, (Function0) objRememberedValue3, composerStartRestartGroup, 0);
                    Unit unit3 = Unit.INSTANCE;
                    Unit unit4 = Unit.INSTANCE;
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1493833594);
                if (addForm.getNoList()) {
                    RowsKt.m9157FooterNoteFNF3uiM(UiTextKt.tr(R.string.model_no_catalog_note, new Object[0]), TestTagKt.testTag(Modifier.INSTANCE, "setup-no-list"), 0L, composerStartRestartGroup, 48, 4);
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1493829891);
                if (addForm.isSelfHosted()) {
                    RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.getSELF_HOSTED_NOTE(), TestTagKt.testTag(Modifier.INSTANCE, "setup-self-hosted"), 0L, composerStartRestartGroup, 48, 4);
                }
                composerStartRestartGroup.endReplaceGroup();
                unencryptedWarning = addForm.getUnencryptedWarning();
                composerStartRestartGroup.startReplaceGroup(-1493825784);
                if (unencryptedWarning != null) {
                    RowsKt.m9157FooterNoteFNF3uiM(unencryptedWarning, TestTagKt.testTag(Modifier.INSTANCE, "setup-url-unencrypted"), colors.getWarn(), composerStartRestartGroup, 48, 0);
                    Unit unit5 = Unit.INSTANCE;
                    Unit unit6 = Unit.INSTANCE;
                }
                composerStartRestartGroup.endReplaceGroup();
                if (Intrinsics.areEqual(addForm.getTest(), ListState.Running.INSTANCE)) {
                    test_and_save = ModelSetupCopy.INSTANCE.getTESTING();
                } else {
                    test_and_save = ModelSetupCopy.INSTANCE.getTEST_AND_SAVE();
                }
                ControlsKt.MikaButton(test_and_save, actions.getTestAndSave(), TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(2), 0.0f, 0.0f, 13, null), "setup-test"), ButtonKind.Secondary, ButtonSize.Medium, addForm.getCanTest(), composerStartRestartGroup, 28032, 0);
                test = addForm.getTest();
                if (test instanceof ListState.Failed) {
                    failed = (ListState.Failed) test;
                } else {
                    failed = null;
                }
                composerStartRestartGroup.startReplaceGroup(-1493812252);
                if (failed != null) {
                    float f2 = 16;
                    TextKt.m2375Text4IGK_g(ModelSetupCopy.INSTANCE.failed(failed.getMessage()), TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m6302constructorimpl(f2), Dp.m6302constructorimpl(10), Dp.m6302constructorimpl(f2), 0.0f, 8, null), "setup-test-failed"), colors.getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composerStartRestartGroup, 0, 1572864, 65528);
                    Unit unit7 = Unit.INSTANCE;
                    Unit unit8 = Unit.INSTANCE;
                }
                composerStartRestartGroup.endReplaceGroup();
                String save_untested = ModelSetupCopy.INSTANCE.getSAVE_UNTESTED();
                composerStartRestartGroup.startReplaceGroup(5004770);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    mutableState2 = mutableState;
                    objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupFormKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ModelSetupFormKt.AddProviderForm$lambda$16$lambda$15(mutableState2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                } else {
                    mutableState2 = mutableState;
                }
                composerStartRestartGroup.endReplaceGroup();
                float f3 = 6;
                ControlsKt.MikaButton(save_untested, (Function0) objRememberedValue4, TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(f3), 0.0f, 0.0f, 13, null), "setup-save-untested"), ButtonKind.Tonal, ButtonSize.Small, addForm.getCanSaveUntested(), composerStartRestartGroup, 28080, 0);
                composerStartRestartGroup.startReplaceGroup(-1493794435);
                if (AddProviderForm$lambda$4(mutableState2)) {
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupFormKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ModelSetupFormKt.AddProviderForm$lambda$18$lambda$17(mutableState2);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    DialogKt.MikaDialog((Function0) objRememberedValue5, null, ComposableSingletons$ModelSetupFormKt.INSTANCE.getLambda$1260458422$app_release(), ComposableSingletons$ModelSetupFormKt.INSTANCE.m8707getLambda$553334281$app_release(), ComposableLambdaKt.rememberComposableLambda(1927840312, true, new AnonymousClass11(actions, mutableState2), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(114047609, true, new AnonymousClass12(mutableState2), composerStartRestartGroup, 54), null, composerStartRestartGroup, 224646, 66);
                }
                composerStartRestartGroup.endReplaceGroup();
                RowsKt.m9157FooterNoteFNF3uiM(UiTextKt.tr(R.string.model_test_catalog_note, new Object[0]), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(f3), 0.0f, 0.0f, 13, null), 0L, composerStartRestartGroup, 48, 4);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                z3 = z2;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final boolean z6 = z3;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupFormKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ModelSetupFormKt.AddProviderForm$lambda$19(ui, actions, z6, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        z2 = z;
        i4 = i3;
        if ((i4 & 147) == 146) {
            if (i5 != 0) {
                z3 = false;
            } else {
                z3 = z2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1950155977, i4, -1, "com.wangzan101.mika.settings.ui.models.AddProviderForm (ModelSetupForm.kt:59)");
            }
            colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            form = ui.getForm();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState4 = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            mutableState = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1494142243);
            if (!z3) {
                TextKt.m2375Text4IGK_g(ModelsCopy.INSTANCE.getADD_PROVIDER(), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(16), 0.0f, Dp.m6302constructorimpl(8), 5, null), 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composerStartRestartGroup, 196656, 1572864, 65500);
            }
            composerStartRestartGroup.endReplaceGroup();
            AccountSignInKt.AccountSignInGroup(ui, actions.getOpenSignIn(), actions.getOpenProvider(), composerStartRestartGroup, i4 & 14);
            RowsKt.GroupLabel(ModelsCopy.INSTANCE.getKEY_GROUP(), null, composerStartRestartGroup, 0, 2);
            f = 8;
            FlowLayoutKt.FlowRow(PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, Dp.m6302constructorimpl(12), 7, null), Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f)), Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f)), 0, 0, null, ComposableLambdaKt.rememberComposableLambda(-1806978020, true, new AnonymousClass1(form, actions), composerStartRestartGroup, 54), composerStartRestartGroup, 1573302, 56);
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(329101514, true, new AnonymousClass2(form, actions, colors, mutableState4), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            composerStartRestartGroup.startReplaceGroup(-1493855893);
            if (!form.getNoList()) {
                if (form.getManual()) {
                    manual_on = ModelSetupCopy.INSTANCE.getMANUAL_OFF();
                } else {
                    manual_on = ModelSetupCopy.INSTANCE.getMANUAL_ON();
                }
                Modifier modifierM687paddingqDBjuR0$default2 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m6302constructorimpl(16), Dp.m6302constructorimpl(f), 0.0f, 0.0f, 12, null);
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                if ((i4 & 112) == 32) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                zChangedInstance2 = z5 | composerStartRestartGroup.changedInstance(form);
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance2) {
                    objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupFormKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ModelSetupFormKt.AddProviderForm$lambda$7$lambda$6(actions, form);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                } else {
                    objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupFormKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ModelSetupFormKt.AddProviderForm$lambda$7$lambda$6(actions, form);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                composerStartRestartGroup.endReplaceGroup();
                TextKt.m2375Text4IGK_g(manual_on, TestTagKt.testTag(PaddingKt.m685paddingVpY3zN4$default(ClickableKt.m271clickableXHw0xAI$default(modifierM687paddingqDBjuR0$default2, false, null, null, (Function0) objRememberedValue6, 7, null), 0.0f, Dp.m6302constructorimpl(4), 1, null), "setup-manual-model"), colors.getAccent(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composerStartRestartGroup, 0, 1572864, 65528);
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1493845061);
            if (r15.getManual()) {
                RowsKt.m9157FooterNoteFNF3uiM(UiTextKt.tr(R.string.model_manual_catalog_note, new Object[0]), TestTagKt.testTag(Modifier.INSTANCE, "setup-manual-note"), 0L, composerStartRestartGroup, 48, 4);
            }
            composerStartRestartGroup.endReplaceGroup();
            urlProblem = r15.getUrlProblem();
            if (urlProblem != null) {
                urlProblem = null;
            } else {
                urlProblem = null;
            }
            composerStartRestartGroup.startReplaceGroup(-1493838660);
            if (urlProblem != null) {
                RowsKt.m9157FooterNoteFNF3uiM(urlProblem, null, colors.getBad(), composerStartRestartGroup, 0, 2);
                Unit unit9 = Unit.INSTANCE;
                Unit unit10 = Unit.INSTANCE;
            }
            composerStartRestartGroup.endReplaceGroup();
            suggestedPreset = r15.getSuggestedPreset();
            composerStartRestartGroup.startReplaceGroup(-1493836655);
            if (suggestedPreset == null) {
                addForm = r15;
            } else {
                String label2 = suggestedPreset.getLabel();
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                if ((i4 & 112) == 32) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                zChangedInstance = composerStartRestartGroup.changedInstance(suggestedPreset) | z4;
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance) {
                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupFormKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ModelSetupFormKt.AddProviderForm$lambda$12$lambda$11$lambda$10(actions, suggestedPreset);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupFormKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ModelSetupFormKt.AddProviderForm$lambda$12$lambda$11$lambda$10(actions, suggestedPreset);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceGroup();
                addForm = r15;
                PresetSuggestion(addForm, label2, (Function0) objRememberedValue3, composerStartRestartGroup, 0);
                Unit unit11 = Unit.INSTANCE;
                Unit unit12 = Unit.INSTANCE;
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1493833594);
            if (addForm.getNoList()) {
                RowsKt.m9157FooterNoteFNF3uiM(UiTextKt.tr(R.string.model_no_catalog_note, new Object[0]), TestTagKt.testTag(Modifier.INSTANCE, "setup-no-list"), 0L, composerStartRestartGroup, 48, 4);
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1493829891);
            if (addForm.isSelfHosted()) {
                RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.getSELF_HOSTED_NOTE(), TestTagKt.testTag(Modifier.INSTANCE, "setup-self-hosted"), 0L, composerStartRestartGroup, 48, 4);
            }
            composerStartRestartGroup.endReplaceGroup();
            unencryptedWarning = addForm.getUnencryptedWarning();
            composerStartRestartGroup.startReplaceGroup(-1493825784);
            if (unencryptedWarning != null) {
                RowsKt.m9157FooterNoteFNF3uiM(unencryptedWarning, TestTagKt.testTag(Modifier.INSTANCE, "setup-url-unencrypted"), colors.getWarn(), composerStartRestartGroup, 48, 0);
                Unit unit13 = Unit.INSTANCE;
                Unit unit14 = Unit.INSTANCE;
            }
            composerStartRestartGroup.endReplaceGroup();
            if (Intrinsics.areEqual(addForm.getTest(), ListState.Running.INSTANCE)) {
                test_and_save = ModelSetupCopy.INSTANCE.getTESTING();
            } else {
                test_and_save = ModelSetupCopy.INSTANCE.getTEST_AND_SAVE();
            }
            ControlsKt.MikaButton(test_and_save, actions.getTestAndSave(), TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(2), 0.0f, 0.0f, 13, null), "setup-test"), ButtonKind.Secondary, ButtonSize.Medium, addForm.getCanTest(), composerStartRestartGroup, 28032, 0);
            test = addForm.getTest();
            if (test instanceof ListState.Failed) {
                failed = (ListState.Failed) test;
            } else {
                failed = null;
            }
            composerStartRestartGroup.startReplaceGroup(-1493812252);
            if (failed != null) {
                float f4 = 16;
                TextKt.m2375Text4IGK_g(ModelSetupCopy.INSTANCE.failed(failed.getMessage()), TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m6302constructorimpl(f4), Dp.m6302constructorimpl(10), Dp.m6302constructorimpl(f4), 0.0f, 8, null), "setup-test-failed"), colors.getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composerStartRestartGroup, 0, 1572864, 65528);
                Unit unit15 = Unit.INSTANCE;
                Unit unit16 = Unit.INSTANCE;
            }
            composerStartRestartGroup.endReplaceGroup();
            String save_untested2 = ModelSetupCopy.INSTANCE.getSAVE_UNTESTED();
            composerStartRestartGroup.startReplaceGroup(5004770);
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                mutableState2 = mutableState;
                objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupFormKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ModelSetupFormKt.AddProviderForm$lambda$16$lambda$15(mutableState2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            } else {
                mutableState2 = mutableState;
            }
            composerStartRestartGroup.endReplaceGroup();
            float f5 = 6;
            ControlsKt.MikaButton(save_untested2, (Function0) objRememberedValue4, TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(f5), 0.0f, 0.0f, 13, null), "setup-save-untested"), ButtonKind.Tonal, ButtonSize.Small, addForm.getCanSaveUntested(), composerStartRestartGroup, 28080, 0);
            composerStartRestartGroup.startReplaceGroup(-1493794435);
            if (AddProviderForm$lambda$4(mutableState2)) {
                composerStartRestartGroup.startReplaceGroup(5004770);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupFormKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ModelSetupFormKt.AddProviderForm$lambda$18$lambda$17(mutableState2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                composerStartRestartGroup.endReplaceGroup();
                DialogKt.MikaDialog((Function0) objRememberedValue5, null, ComposableSingletons$ModelSetupFormKt.INSTANCE.getLambda$1260458422$app_release(), ComposableSingletons$ModelSetupFormKt.INSTANCE.m8707getLambda$553334281$app_release(), ComposableLambdaKt.rememberComposableLambda(1927840312, true, new AnonymousClass11(actions, mutableState2), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(114047609, true, new AnonymousClass12(mutableState2), composerStartRestartGroup, 54), null, composerStartRestartGroup, 224646, 66);
            }
            composerStartRestartGroup.endReplaceGroup();
            RowsKt.m9157FooterNoteFNF3uiM(UiTextKt.tr(R.string.model_test_catalog_note, new Object[0]), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(f5), 0.0f, 0.0f, 13, null), 0L, composerStartRestartGroup, 48, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            if (i5 != 0) {
                z3 = false;
            } else {
                z3 = z2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1950155977, i4, -1, "com.wangzan101.mika.settings.ui.models.AddProviderForm (ModelSetupForm.kt:59)");
            }
            colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            form = ui.getForm();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState5 = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            mutableState = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1494142243);
            if (!z3) {
                TextKt.m2375Text4IGK_g(ModelsCopy.INSTANCE.getADD_PROVIDER(), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(16), 0.0f, Dp.m6302constructorimpl(8), 5, null), 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composerStartRestartGroup, 196656, 1572864, 65500);
            }
            composerStartRestartGroup.endReplaceGroup();
            AccountSignInKt.AccountSignInGroup(ui, actions.getOpenSignIn(), actions.getOpenProvider(), composerStartRestartGroup, i4 & 14);
            RowsKt.GroupLabel(ModelsCopy.INSTANCE.getKEY_GROUP(), null, composerStartRestartGroup, 0, 2);
            f = 8;
            FlowLayoutKt.FlowRow(PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, Dp.m6302constructorimpl(12), 7, null), Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f)), Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f)), 0, 0, null, ComposableLambdaKt.rememberComposableLambda(-1806978020, true, new AnonymousClass1(form, actions), composerStartRestartGroup, 54), composerStartRestartGroup, 1573302, 56);
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(329101514, true, new AnonymousClass2(form, actions, colors, mutableState5), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            composerStartRestartGroup.startReplaceGroup(-1493855893);
            if (!form.getNoList()) {
                if (form.getManual()) {
                    manual_on = ModelSetupCopy.INSTANCE.getMANUAL_OFF();
                } else {
                    manual_on = ModelSetupCopy.INSTANCE.getMANUAL_ON();
                }
                Modifier modifierM687paddingqDBjuR0$default3 = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m6302constructorimpl(16), Dp.m6302constructorimpl(f), 0.0f, 0.0f, 12, null);
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                if ((i4 & 112) == 32) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                zChangedInstance2 = z5 | composerStartRestartGroup.changedInstance(form);
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance2) {
                    objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupFormKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ModelSetupFormKt.AddProviderForm$lambda$7$lambda$6(actions, form);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                } else {
                    objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupFormKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ModelSetupFormKt.AddProviderForm$lambda$7$lambda$6(actions, form);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                composerStartRestartGroup.endReplaceGroup();
                TextKt.m2375Text4IGK_g(manual_on, TestTagKt.testTag(PaddingKt.m685paddingVpY3zN4$default(ClickableKt.m271clickableXHw0xAI$default(modifierM687paddingqDBjuR0$default3, false, null, null, (Function0) objRememberedValue6, 7, null), 0.0f, Dp.m6302constructorimpl(4), 1, null), "setup-manual-model"), colors.getAccent(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composerStartRestartGroup, 0, 1572864, 65528);
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1493845061);
            if (r15.getManual()) {
                RowsKt.m9157FooterNoteFNF3uiM(UiTextKt.tr(R.string.model_manual_catalog_note, new Object[0]), TestTagKt.testTag(Modifier.INSTANCE, "setup-manual-note"), 0L, composerStartRestartGroup, 48, 4);
            }
            composerStartRestartGroup.endReplaceGroup();
            urlProblem = r15.getUrlProblem();
            if (urlProblem != null) {
                urlProblem = null;
            } else {
                urlProblem = null;
            }
            composerStartRestartGroup.startReplaceGroup(-1493838660);
            if (urlProblem != null) {
                RowsKt.m9157FooterNoteFNF3uiM(urlProblem, null, colors.getBad(), composerStartRestartGroup, 0, 2);
                Unit unit17 = Unit.INSTANCE;
                Unit unit18 = Unit.INSTANCE;
            }
            composerStartRestartGroup.endReplaceGroup();
            suggestedPreset = r15.getSuggestedPreset();
            composerStartRestartGroup.startReplaceGroup(-1493836655);
            if (suggestedPreset == null) {
                addForm = r15;
            } else {
                String label3 = suggestedPreset.getLabel();
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                if ((i4 & 112) == 32) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                zChangedInstance = composerStartRestartGroup.changedInstance(suggestedPreset) | z4;
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance) {
                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupFormKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ModelSetupFormKt.AddProviderForm$lambda$12$lambda$11$lambda$10(actions, suggestedPreset);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupFormKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ModelSetupFormKt.AddProviderForm$lambda$12$lambda$11$lambda$10(actions, suggestedPreset);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceGroup();
                addForm = r15;
                PresetSuggestion(addForm, label3, (Function0) objRememberedValue3, composerStartRestartGroup, 0);
                Unit unit19 = Unit.INSTANCE;
                Unit unit110 = Unit.INSTANCE;
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1493833594);
            if (addForm.getNoList()) {
                RowsKt.m9157FooterNoteFNF3uiM(UiTextKt.tr(R.string.model_no_catalog_note, new Object[0]), TestTagKt.testTag(Modifier.INSTANCE, "setup-no-list"), 0L, composerStartRestartGroup, 48, 4);
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1493829891);
            if (addForm.isSelfHosted()) {
                RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.getSELF_HOSTED_NOTE(), TestTagKt.testTag(Modifier.INSTANCE, "setup-self-hosted"), 0L, composerStartRestartGroup, 48, 4);
            }
            composerStartRestartGroup.endReplaceGroup();
            unencryptedWarning = addForm.getUnencryptedWarning();
            composerStartRestartGroup.startReplaceGroup(-1493825784);
            if (unencryptedWarning != null) {
                RowsKt.m9157FooterNoteFNF3uiM(unencryptedWarning, TestTagKt.testTag(Modifier.INSTANCE, "setup-url-unencrypted"), colors.getWarn(), composerStartRestartGroup, 48, 0);
                Unit unit111 = Unit.INSTANCE;
                Unit unit112 = Unit.INSTANCE;
            }
            composerStartRestartGroup.endReplaceGroup();
            if (Intrinsics.areEqual(addForm.getTest(), ListState.Running.INSTANCE)) {
                test_and_save = ModelSetupCopy.INSTANCE.getTESTING();
            } else {
                test_and_save = ModelSetupCopy.INSTANCE.getTEST_AND_SAVE();
            }
            ControlsKt.MikaButton(test_and_save, actions.getTestAndSave(), TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(2), 0.0f, 0.0f, 13, null), "setup-test"), ButtonKind.Secondary, ButtonSize.Medium, addForm.getCanTest(), composerStartRestartGroup, 28032, 0);
            test = addForm.getTest();
            if (test instanceof ListState.Failed) {
                failed = (ListState.Failed) test;
            } else {
                failed = null;
            }
            composerStartRestartGroup.startReplaceGroup(-1493812252);
            if (failed != null) {
                float f6 = 16;
                TextKt.m2375Text4IGK_g(ModelSetupCopy.INSTANCE.failed(failed.getMessage()), TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m6302constructorimpl(f6), Dp.m6302constructorimpl(10), Dp.m6302constructorimpl(f6), 0.0f, 8, null), "setup-test-failed"), colors.getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composerStartRestartGroup, 0, 1572864, 65528);
                Unit unit113 = Unit.INSTANCE;
                Unit unit114 = Unit.INSTANCE;
            }
            composerStartRestartGroup.endReplaceGroup();
            String save_untested3 = ModelSetupCopy.INSTANCE.getSAVE_UNTESTED();
            composerStartRestartGroup.startReplaceGroup(5004770);
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                mutableState2 = mutableState;
                objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupFormKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ModelSetupFormKt.AddProviderForm$lambda$16$lambda$15(mutableState2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            } else {
                mutableState2 = mutableState;
            }
            composerStartRestartGroup.endReplaceGroup();
            float f7 = 6;
            ControlsKt.MikaButton(save_untested3, (Function0) objRememberedValue4, TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(f7), 0.0f, 0.0f, 13, null), "setup-save-untested"), ButtonKind.Tonal, ButtonSize.Small, addForm.getCanSaveUntested(), composerStartRestartGroup, 28080, 0);
            composerStartRestartGroup.startReplaceGroup(-1493794435);
            if (AddProviderForm$lambda$4(mutableState2)) {
                composerStartRestartGroup.startReplaceGroup(5004770);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupFormKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ModelSetupFormKt.AddProviderForm$lambda$18$lambda$17(mutableState2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                composerStartRestartGroup.endReplaceGroup();
                DialogKt.MikaDialog((Function0) objRememberedValue5, null, ComposableSingletons$ModelSetupFormKt.INSTANCE.getLambda$1260458422$app_release(), ComposableSingletons$ModelSetupFormKt.INSTANCE.m8707getLambda$553334281$app_release(), ComposableLambdaKt.rememberComposableLambda(1927840312, true, new AnonymousClass11(actions, mutableState2), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(114047609, true, new AnonymousClass12(mutableState2), composerStartRestartGroup, 54), null, composerStartRestartGroup, 224646, 66);
            }
            composerStartRestartGroup.endReplaceGroup();
            RowsKt.m9157FooterNoteFNF3uiM(UiTextKt.tr(R.string.model_test_catalog_note, new Object[0]), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(f7), 0.0f, 0.0f, 13, null), 0L, composerStartRestartGroup, 48, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final boolean z7 = z3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupFormKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ModelSetupFormKt.AddProviderForm$lambda$19(ui, actions, z7, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean AddProviderForm$lambda$1(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AddProviderForm$lambda$2(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean AddProviderForm$lambda$4(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AddProviderForm$lambda$5(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelSetupFormKt$AddProviderForm$1, reason: invalid class name */
    /* JADX INFO: compiled from: ModelSetupForm.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1 implements Function3<FlowRowScope, Composer, Integer, Unit> {
        final /* synthetic */ ModelSetupActions $actions;
        final /* synthetic */ AddForm $f;

        AnonymousClass1(AddForm addForm, ModelSetupActions modelSetupActions) {
            this.$f = addForm;
            this.$actions = modelSetupActions;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(FlowRowScope flowRowScope, Composer composer, Integer num) {
            invoke(flowRowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1$lambda$0(ModelSetupActions modelSetupActions, ProviderPreset providerPreset) {
            modelSetupActions.getSelectPreset().invoke(providerPreset.getLabel());
            return Unit.INSTANCE;
        }

        public final void invoke(FlowRowScope FlowRow, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1806978020, i, -1, "com.wangzan101.mika.settings.ui.models.AddProviderForm.<anonymous> (ModelSetupForm.kt:78)");
            }
            List<ProviderPreset> all = ProviderPresets.INSTANCE.getAll();
            AddForm addForm = this.$f;
            final ModelSetupActions modelSetupActions = this.$actions;
            for (final ProviderPreset providerPreset : all) {
                composer.startReplaceGroup(-1339087376);
                String strStringResource = Intrinsics.areEqual(providerPreset, ProviderPresets.INSTANCE.getCustom()) ? StringResources_androidKt.stringResource(R.string.preset_custom, composer, 0) : providerPreset.getLabel();
                composer.endReplaceGroup();
                boolean zAreEqual = Intrinsics.areEqual(addForm.getPreset(), providerPreset.getLabel());
                composer.startReplaceGroup(-1633490746);
                boolean zChanged = composer.changed(modelSetupActions) | composer.changedInstance(providerPreset);
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupFormKt$AddProviderForm$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ModelSetupFormKt.AnonymousClass1.invoke$lambda$2$lambda$1$lambda$0(modelSetupActions, providerPreset);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                ControlsKt.SelectChip(strStringResource, zAreEqual, (Function0) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "preset-" + providerPreset.getLabel()), false, false, composer, 0, 48);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelSetupFormKt$AddProviderForm$2, reason: invalid class name */
    /* JADX INFO: compiled from: ModelSetupForm.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ ModelSetupActions $actions;
        final /* synthetic */ MikaColors $c;
        final /* synthetic */ AddForm $f;
        final /* synthetic */ MutableState<Boolean> $showKey$delegate;

        AnonymousClass2(AddForm addForm, ModelSetupActions modelSetupActions, MikaColors mikaColors, MutableState<Boolean> mutableState) {
            this.$f = addForm;
            this.$actions = modelSetupActions;
            this.$c = mikaColors;
            this.$showKey$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$13$lambda$6$lambda$5$lambda$4(MutableState mutableState) {
            ModelSetupFormKt.AddProviderForm$lambda$2(mutableState, !ModelSetupFormKt.AddProviderForm$lambda$1(mutableState));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$13$lambda$9$lambda$8$lambda$7(ModelSetupActions modelSetupActions, String raw) {
            Intrinsics.checkNotNullParameter(raw, "raw");
            modelSetupActions.getSetApiKey().invoke(ApiKeyText.INSTANCE.accept(raw).getText());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$13$lambda$12$lambda$11$lambda$10(Context context, String str) {
            MainActivityKt.openInBrowser(context, str);
            return Unit.INSTANCE;
        }

        /*  JADX ERROR: Type inference failed
            jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 35671. Try increasing type updates limit count.
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
            */
        public final void invoke(androidx.compose.foundation.layout.ColumnScope r94, androidx.compose.runtime.Composer r95, int r96) {
            /*
                Method dump skipped, instruction units count: 3567
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.settings.ui.models.ModelSetupFormKt.AnonymousClass2.invoke(androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):void");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddProviderForm$lambda$7$lambda$6(ModelSetupActions modelSetupActions, AddForm addForm) {
        modelSetupActions.getSetManual().invoke(Boolean.valueOf(!addForm.getManual()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddProviderForm$lambda$12$lambda$11$lambda$10(ModelSetupActions modelSetupActions, ProviderPreset providerPreset) {
        modelSetupActions.getSelectPreset().invoke(providerPreset.getLabel());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddProviderForm$lambda$16$lambda$15(MutableState mutableState) {
        AddProviderForm$lambda$5(mutableState, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddProviderForm$lambda$18$lambda$17(MutableState mutableState) {
        AddProviderForm$lambda$5(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelSetupFormKt$AddProviderForm$11, reason: invalid class name */
    /* JADX INFO: compiled from: ModelSetupForm.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass11 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ ModelSetupActions $actions;
        final /* synthetic */ MutableState<Boolean> $confirmUntested$delegate;

        AnonymousClass11(ModelSetupActions modelSetupActions, MutableState<Boolean> mutableState) {
            this.$actions = modelSetupActions;
            this.$confirmUntested$delegate = mutableState;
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
                ComposerKt.traceEventStart(1927840312, i, -1, "com.wangzan101.mika.settings.ui.models.AddProviderForm.<anonymous> (ModelSetupForm.kt:288)");
            }
            composer.startReplaceGroup(-1633490746);
            boolean zChanged = composer.changed(this.$actions);
            final ModelSetupActions modelSetupActions = this.$actions;
            final MutableState<Boolean> mutableState = this.$confirmUntested$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupFormKt$AddProviderForm$11$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ModelSetupFormKt.AnonymousClass11.invoke$lambda$1$lambda$0(modelSetupActions, mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$ModelSetupFormKt.INSTANCE.getLambda$680447221$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(ModelSetupActions modelSetupActions, MutableState mutableState) {
            ModelSetupFormKt.AddProviderForm$lambda$5(mutableState, false);
            modelSetupActions.getSaveUntested().invoke();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelSetupFormKt$AddProviderForm$12, reason: invalid class name */
    /* JADX INFO: compiled from: ModelSetupForm.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass12 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $confirmUntested$delegate;

        AnonymousClass12(MutableState<Boolean> mutableState) {
            this.$confirmUntested$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
            ModelSetupFormKt.AddProviderForm$lambda$5(mutableState, false);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(114047609, i, -1, "com.wangzan101.mika.settings.ui.models.AddProviderForm.<anonymous> (ModelSetupForm.kt:294)");
            }
            composer.startReplaceGroup(5004770);
            final MutableState<Boolean> mutableState = this.$confirmUntested$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupFormKt$AddProviderForm$12$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ModelSetupFormKt.AnonymousClass12.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$ModelSetupFormKt.INSTANCE.m8706getLambda$1133345482$app_release(), composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    public static final void ApiKeyNoticeNote(final ApiKeyText.Notice notice, final String str, Composer composer, final int i, final int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(notice, "notice");
        Composer composerStartRestartGroup = composer.startRestartGroup(200556798);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(notice.ordinal()) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(str) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                str = "setup-key-notice";
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(200556798, i3, -1, "com.wangzan101.mika.settings.ui.models.ApiKeyNoticeNote (ModelSetupForm.kt:305)");
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            int i5 = WhenMappings.$EnumSwitchMapping$0[notice.ordinal()];
            if (i5 == 1) {
                composerStartRestartGroup.startReplaceGroup(-538439422);
                composerStartRestartGroup.endReplaceGroup();
            } else if (i5 == 2) {
                composerStartRestartGroup.startReplaceGroup(-538437323);
                RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.getKEY_INVISIBLE_REMOVED(), TestTagKt.testTag(Modifier.INSTANCE, str), colors.getInk2(), composerStartRestartGroup, 0, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                if (i5 != 3) {
                    composerStartRestartGroup.startReplaceGroup(-538440673);
                    composerStartRestartGroup.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                composerStartRestartGroup.startReplaceGroup(-538432619);
                RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.getKEY_ILLEGAL(), TestTagKt.testTag(Modifier.INSTANCE, str + "-illegal"), colors.getBad(), composerStartRestartGroup, 0, 0);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupFormKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ModelSetupFormKt.ApiKeyNoticeNote$lambda$20(notice, str, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void PresetSuggestion(final AddForm addForm, final String str, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1773858045);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerStartRestartGroup.changed(addForm) : composerStartRestartGroup.changedInstance(addForm) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        if ((i2 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1773858045, i2, -1, "com.wangzan101.mika.settings.ui.models.PresetSuggestion (ModelSetupForm.kt:318)");
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.presetSuggestion(addForm), TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(2), 0.0f, 0.0f, 13, null), "setup-preset-hint"), colors.getWarn(), composerStartRestartGroup, 48, 0);
            composer2 = composerStartRestartGroup;
            TextKt.m2375Text4IGK_g(ModelSetupCopy.INSTANCE.usePreset(str), PaddingKt.m685paddingVpY3zN4$default(TestTagKt.testTag(ClickableKt.m271clickableXHw0xAI$default(PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m6302constructorimpl(16), 0.0f, 0.0f, Dp.m6302constructorimpl(12), 6, null), false, null, null, function0, 7, null), "setup-use-preset"), 0.0f, Dp.m6302constructorimpl(4), 1, null), colors.getAccent(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getLabel(), composer2, 0, 1572864, 65528);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupFormKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ModelSetupFormKt.PresetSuggestion$lambda$21(addForm, str, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}

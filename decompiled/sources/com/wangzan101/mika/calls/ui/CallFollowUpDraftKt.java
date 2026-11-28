package com.wangzan101.mika.calls.ui;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.widget.Toast;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.foundation.text.selection.SelectionContainerKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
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
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import com.wangzan101.mika.R;
import com.wangzan101.mika.calls.CallActionResult;
import com.wangzan101.mika.ui.components.TextFieldsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: CallFollowUpDraft.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u001aE\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032$\u0010\u0005\u001a \b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0006H\u0001¢\u0006\u0002\u0010\n¨\u0006\u000b²\u0006\n\u0010\f\u001a\u00020\rX\u008a\u008e\u0002²\u0006\n\u0010\u000e\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u0010\u000f\u001a\u00020\rX\u008a\u008e\u0002²\u0006\n\u0010\u0010\u001a\u00020\rX\u008a\u008e\u0002"}, d2 = {"CallFollowUpDraft", "", "recordId", "", "draft", "onSave", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "Lcom/wangzan101/mika/calls/CallActionResult;", "", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "app_release", "editing", "", "text", "saving", "error"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CallFollowUpDraftKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallFollowUpDraft$lambda$24(String str, String str2, Function2 function2, int i, Composer composer, int i2) {
        CallFollowUpDraft(str, str2, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void CallFollowUpDraft(final String recordId, final String str, final Function2<? super String, ? super Continuation<? super CallActionResult>, ? extends Object> function2, Composer composer, final int i) {
        int i2;
        final MutableState mutableState;
        MutableState mutableState2;
        final MutableState mutableState3;
        Composer composer2;
        final MutableState mutableState4;
        MutableState mutableState5;
        boolean z;
        Intrinsics.checkNotNullParameter(recordId, "recordId");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1709217097);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(recordId) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function2) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1709217097, i2, -1, "com.wangzan101.mika.calls.ui.CallFollowUpDraft (CallFollowUpDraft.kt:31)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Context context = (Context) objConsume;
            final String strStringResource = StringResources_androidKt.stringResource(R.string.calls_draft_title, composerStartRestartGroup, 0);
            final String strStringResource2 = StringResources_androidKt.stringResource(R.string.calls_draft_copied, composerStartRestartGroup, 0);
            String strStringResource3 = StringResources_androidKt.stringResource(R.string.calls_draft_save_failed, composerStartRestartGroup, 0);
            Object[] objArr = {recordId};
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallFollowUpDraftKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallFollowUpDraftKt.CallFollowUpDraft$lambda$1$lambda$0();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            final MutableState mutableState6 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
            Object[] objArr2 = {recordId};
            composerStartRestartGroup.startReplaceGroup(5004770);
            int i3 = i2 & 112;
            boolean z2 = i3 == 32;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (z2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallFollowUpDraftKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallFollowUpDraftKt.CallFollowUpDraft$lambda$5$lambda$4(str);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            MutableState mutableState7 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr2, (Saver) null, (String) null, (Function0) objRememberedValue2, composerStartRestartGroup, 0, 6);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            MutableState mutableState8 = (MutableState) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            final MutableState mutableState9 = (MutableState) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
                objRememberedValue5 = compositionScopedCoroutineScopeCanceller;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue5).getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (str != null) {
                composerStartRestartGroup.startReplaceGroup(1846440782);
                mutableState2 = mutableState8;
                TextKt.m2375Text4IGK_g(strStringResource, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getTitleSmall(), composerStartRestartGroup, 0, 0, 65534);
                SelectionContainerKt.SelectionContainer(null, ComposableLambdaKt.rememberComposableLambda(707087545, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallFollowUpDraftKt.CallFollowUpDraft.1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                        invoke(composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i4) {
                        if ((i4 & 3) == 2 && composer3.getSkipping()) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(707087545, i4, -1, "com.wangzan101.mika.calls.ui.CallFollowUpDraft.<anonymous> (CallFollowUpDraft.kt:44)");
                        }
                        TextStyle bodyLarge = MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getBodyLarge();
                        TextKt.m2375Text4IGK_g(str, TestTagKt.testTag(Modifier.INSTANCE, "call-draft-text"), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, bodyLarge, composer3, 48, 0, 65532);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(8));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                Modifier.Companion companion = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, Alignment.INSTANCE.getTop(), composerStartRestartGroup, 6);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(-1692002907);
                if (function2 != null) {
                    composerStartRestartGroup.startReplaceGroup(-1224400529);
                    mutableState = mutableState7;
                    boolean zChanged = composerStartRestartGroup.changed(mutableState) | (i3 == 32) | composerStartRestartGroup.changed(mutableState6);
                    Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (zChanged || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallFollowUpDraftKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallFollowUpDraftKt.CallFollowUpDraft$lambda$19$lambda$15$lambda$14(str, mutableState, mutableState9, mutableState6);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    mutableState5 = mutableState6;
                    z = false;
                    ButtonKt.TextButton((Function0) objRememberedValue6, TestTagKt.testTag(Modifier.INSTANCE, "call-draft-edit"), false, null, null, null, null, null, null, ComposableSingletons$CallFollowUpDraftKt.INSTANCE.m6959getLambda$1829124928$app_release(), composerStartRestartGroup, 805306416, TarConstants.XSTAR_MAGIC_OFFSET);
                } else {
                    mutableState5 = mutableState6;
                    mutableState = mutableState7;
                    z = false;
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1224400529);
                boolean zChangedInstance = composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changed(strStringResource);
                if (i3 == 32) {
                    z = true;
                }
                boolean zChanged2 = zChangedInstance | z | composerStartRestartGroup.changed(strStringResource2);
                Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (zChanged2 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallFollowUpDraftKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallFollowUpDraftKt.CallFollowUpDraft$lambda$19$lambda$18$lambda$17(context, strStringResource, str, strStringResource2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                }
                composerStartRestartGroup.endReplaceGroup();
                ButtonKt.OutlinedButton((Function0) objRememberedValue7, TestTagKt.testTag(Modifier.INSTANCE, "call-draft-copy"), false, null, null, null, null, null, null, ComposableSingletons$CallFollowUpDraftKt.INSTANCE.getLambda$1050347622$app_release(), composerStartRestartGroup, 805306416, TarConstants.XSTAR_MAGIC_OFFSET);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endReplaceGroup();
                mutableState3 = mutableState5;
            } else {
                mutableState = mutableState7;
                mutableState2 = mutableState8;
                if (function2 != null) {
                    composerStartRestartGroup.startReplaceGroup(1847361637);
                    composerStartRestartGroup.startReplaceGroup(-1746271574);
                    mutableState3 = mutableState6;
                    boolean zChanged3 = composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changed(mutableState3);
                    Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                    if (zChanged3 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue8 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallFollowUpDraftKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallFollowUpDraftKt.CallFollowUpDraft$lambda$21$lambda$20(mutableState, mutableState9, mutableState3);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    ButtonKt.TextButton((Function0) objRememberedValue8, TestTagKt.testTag(Modifier.INSTANCE, "call-draft-create"), false, null, null, null, null, null, null, ComposableSingletons$CallFollowUpDraftKt.INSTANCE.m6958getLambda$181182634$app_release(), composerStartRestartGroup, 805306416, TarConstants.XSTAR_MAGIC_OFFSET);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    mutableState3 = mutableState6;
                    composerStartRestartGroup.startReplaceGroup(1847551915);
                    composerStartRestartGroup.endReplaceGroup();
                }
            }
            if (!CallFollowUpDraft$lambda$2(mutableState3) || function2 == null) {
                composer2 = composerStartRestartGroup;
            } else {
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                boolean zChanged4 = composerStartRestartGroup.changed(mutableState3);
                Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                if (zChanged4 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                    mutableState4 = mutableState2;
                    objRememberedValue9 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallFollowUpDraftKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallFollowUpDraftKt.CallFollowUpDraft$lambda$23$lambda$22(mutableState4, mutableState3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                } else {
                    mutableState4 = mutableState2;
                }
                composerStartRestartGroup.endReplaceGroup();
                composer2 = composerStartRestartGroup;
                AndroidAlertDialog_androidKt.m1442AlertDialogOix01E0((Function0) objRememberedValue9, ComposableLambdaKt.rememberComposableLambda(-1862191379, true, new AnonymousClass5(coroutineScope, function2, mutableState, mutableState3, mutableState4, mutableState9), composer2, 54), null, ComposableLambdaKt.rememberComposableLambda(68934255, true, new AnonymousClass6(mutableState3, mutableState4), composer2, 54), null, null, ComposableLambdaKt.rememberComposableLambda(-1329344590, true, new AnonymousClass7(mutableState, strStringResource3, mutableState4, mutableState9, strStringResource), composer2, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, composer2, 1575984, 0, 16308);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.calls.ui.CallFollowUpDraftKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CallFollowUpDraftKt.CallFollowUpDraft$lambda$24(recordId, str, function2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState CallFollowUpDraft$lambda$1$lambda$0() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    private static final boolean CallFollowUpDraft$lambda$2(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CallFollowUpDraft$lambda$3(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState CallFollowUpDraft$lambda$5$lambda$4(String str) {
        if (str == null) {
            str = "";
        }
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(str, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String CallFollowUpDraft$lambda$6(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CallFollowUpDraft$lambda$10(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean CallFollowUpDraft$lambda$9(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean CallFollowUpDraft$lambda$12(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CallFollowUpDraft$lambda$13(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallFollowUpDraft$lambda$19$lambda$15$lambda$14(String str, MutableState mutableState, MutableState mutableState2, MutableState mutableState3) {
        mutableState.setValue(str);
        CallFollowUpDraft$lambda$13(mutableState2, false);
        CallFollowUpDraft$lambda$3(mutableState3, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallFollowUpDraft$lambda$19$lambda$18$lambda$17(Context context, String str, String str2, String str3) {
        ClipboardManager clipboardManager = (ClipboardManager) context.getSystemService(ClipboardManager.class);
        if (clipboardManager != null) {
            clipboardManager.setPrimaryClip(ClipData.newPlainText(str, str2));
            Toast.makeText(context, str3, 0).show();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallFollowUpDraft$lambda$21$lambda$20(MutableState mutableState, MutableState mutableState2, MutableState mutableState3) {
        mutableState.setValue("");
        CallFollowUpDraft$lambda$13(mutableState2, false);
        CallFollowUpDraft$lambda$3(mutableState3, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.ui.CallFollowUpDraftKt$CallFollowUpDraft$7, reason: invalid class name */
    /* JADX INFO: compiled from: CallFollowUpDraft.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass7 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $error$delegate;
        final /* synthetic */ String $saveFailed;
        final /* synthetic */ MutableState<Boolean> $saving$delegate;
        final /* synthetic */ MutableState<String> $text$delegate;
        final /* synthetic */ String $title;

        AnonymousClass7(MutableState<String> mutableState, String str, MutableState<Boolean> mutableState2, MutableState<Boolean> mutableState3, String str2) {
            this.$text$delegate = mutableState;
            this.$saveFailed = str;
            this.$saving$delegate = mutableState2;
            this.$error$delegate = mutableState3;
            this.$title = str2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1$lambda$0(MutableState mutableState, MutableState mutableState2, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (it.length() <= 600) {
                CallFollowUpDraftKt.CallFollowUpDraft$lambda$7(mutableState, it);
                CallFollowUpDraftKt.CallFollowUpDraft$lambda$13(mutableState2, false);
            }
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1329344590, i, -1, "com.wangzan101.mika.calls.ui.CallFollowUpDraft.<anonymous> (CallFollowUpDraft.kt:62)");
            }
            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(8));
            final MutableState<String> mutableState = this.$text$delegate;
            String str = this.$saveFailed;
            MutableState<Boolean> mutableState2 = this.$saving$delegate;
            final MutableState<Boolean> mutableState3 = this.$error$delegate;
            final String str2 = this.$title;
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, companion);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composer);
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            String strCallFollowUpDraft$lambda$6 = CallFollowUpDraftKt.CallFollowUpDraft$lambda$6(mutableState);
            boolean z = !CallFollowUpDraftKt.CallFollowUpDraft$lambda$9(mutableState2);
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "call-draft-input");
            composer.startReplaceGroup(-1633490746);
            boolean zChanged = composer.changed(mutableState);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallFollowUpDraftKt$CallFollowUpDraft$7$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CallFollowUpDraftKt.AnonymousClass7.invoke$lambda$2$lambda$1$lambda$0(mutableState, mutableState3, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            TextFieldsKt.MikaTextField(strCallFollowUpDraft$lambda$6, (Function1<? super String, Unit>) objRememberedValue, modifierTestTag, z, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(452228018, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallFollowUpDraftKt$CallFollowUpDraft$7$1$2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i2) {
                    if ((i2 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(452228018, i2, -1, "com.wangzan101.mika.calls.ui.CallFollowUpDraft.<anonymous>.<anonymous>.<anonymous> (CallFollowUpDraft.kt:65)");
                    }
                    TextKt.m2375Text4IGK_g(str2, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer, 54), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, false, 8, 3, composer, 1573248, 905969664, 262064);
            composer.startReplaceGroup(-2001104436);
            if (CallFollowUpDraftKt.CallFollowUpDraft$lambda$12(mutableState3)) {
                TextKt.m2375Text4IGK_g(str, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getError(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131066);
            }
            composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallFollowUpDraft$lambda$23$lambda$22(MutableState mutableState, MutableState mutableState2) {
        if (!CallFollowUpDraft$lambda$9(mutableState)) {
            CallFollowUpDraft$lambda$3(mutableState2, false);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.ui.CallFollowUpDraftKt$CallFollowUpDraft$5, reason: invalid class name */
    /* JADX INFO: compiled from: CallFollowUpDraft.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass5 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $editing$delegate;
        final /* synthetic */ MutableState<Boolean> $error$delegate;
        final /* synthetic */ Function2<String, Continuation<? super CallActionResult>, Object> $onSave;
        final /* synthetic */ MutableState<Boolean> $saving$delegate;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ MutableState<String> $text$delegate;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass5(CoroutineScope coroutineScope, Function2<? super String, ? super Continuation<? super CallActionResult>, ? extends Object> function2, MutableState<String> mutableState, MutableState<Boolean> mutableState2, MutableState<Boolean> mutableState3, MutableState<Boolean> mutableState4) {
            this.$scope = coroutineScope;
            this.$onSave = function2;
            this.$text$delegate = mutableState;
            this.$editing$delegate = mutableState2;
            this.$saving$delegate = mutableState3;
            this.$error$delegate = mutableState4;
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
                ComposerKt.traceEventStart(-1862191379, i, -1, "com.wangzan101.mika.calls.ui.CallFollowUpDraft.<anonymous> (CallFollowUpDraft.kt:71)");
            }
            boolean z = (CallFollowUpDraftKt.CallFollowUpDraft$lambda$9(this.$saving$delegate) || StringsKt.isBlank(CallFollowUpDraftKt.CallFollowUpDraft$lambda$6(this.$text$delegate))) ? false : true;
            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "call-draft-save");
            composer.startReplaceGroup(-1224400529);
            boolean zChangedInstance = composer.changedInstance(this.$scope) | composer.changedInstance(this.$onSave) | composer.changed(this.$text$delegate) | composer.changed(this.$editing$delegate);
            final CoroutineScope coroutineScope = this.$scope;
            final MutableState<Boolean> mutableState = this.$saving$delegate;
            final Function2<String, Continuation<? super CallActionResult>, Object> function2 = this.$onSave;
            final MutableState<String> mutableState2 = this.$text$delegate;
            final MutableState<Boolean> mutableState3 = this.$error$delegate;
            final MutableState<Boolean> mutableState4 = this.$editing$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallFollowUpDraftKt$CallFollowUpDraft$5$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallFollowUpDraftKt.AnonymousClass5.invoke$lambda$1$lambda$0(coroutineScope, mutableState, function2, mutableState2, mutableState3, mutableState4);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, modifierTestTag, z, null, null, null, null, null, null, ComposableSingletons$CallFollowUpDraftKt.INSTANCE.getLambda$1234957610$app_release(), composer, 805306416, TarConstants.SPARSELEN_GNU_SPARSE);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(CoroutineScope coroutineScope, MutableState mutableState, Function2 function2, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4) {
            CallFollowUpDraftKt.CallFollowUpDraft$lambda$10(mutableState, true);
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new CallFollowUpDraftKt$CallFollowUpDraft$5$1$1$1(function2, mutableState2, mutableState3, mutableState4, mutableState, null), 3, null);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.ui.CallFollowUpDraftKt$CallFollowUpDraft$6, reason: invalid class name */
    /* JADX INFO: compiled from: CallFollowUpDraft.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass6 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $editing$delegate;
        final /* synthetic */ MutableState<Boolean> $saving$delegate;

        AnonymousClass6(MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2) {
            this.$editing$delegate = mutableState;
            this.$saving$delegate = mutableState2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
            CallFollowUpDraftKt.CallFollowUpDraft$lambda$3(mutableState, false);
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
                ComposerKt.traceEventStart(68934255, i, -1, "com.wangzan101.mika.calls.ui.CallFollowUpDraft.<anonymous> (CallFollowUpDraft.kt:84)");
            }
            boolean z = !CallFollowUpDraftKt.CallFollowUpDraft$lambda$9(this.$saving$delegate);
            composer.startReplaceGroup(5004770);
            boolean zChanged = composer.changed(this.$editing$delegate);
            final MutableState<Boolean> mutableState = this.$editing$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallFollowUpDraftKt$CallFollowUpDraft$6$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallFollowUpDraftKt.AnonymousClass6.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, z, null, null, null, null, null, null, ComposableSingletons$CallFollowUpDraftKt.INSTANCE.m6957getLambda$1128884052$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, 506);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CallFollowUpDraft$lambda$7(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }
}

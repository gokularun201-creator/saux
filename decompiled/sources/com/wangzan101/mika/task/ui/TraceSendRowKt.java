package com.wangzan101.mika.task.ui;

import android.view.View;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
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
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.input.PasswordVisualTransformation;
import androidx.compose.ui.text.input.PlatformImeOptions;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.ViewTreeViewModelStoreOwner;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.run.trace.TraceArchive;
import com.wangzan101.mika.record.OtlpReceipt;
import com.wangzan101.mika.record.OtlpSender;
import com.wangzan101.mika.ui.components.DialogKt;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.TextFieldsKt;
import com.wangzan101.mika.ui.theme.MikaType;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: TraceSendRow.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0001¢\u0006\u0002\u0010\u0004¨\u0006\u0005²\u0006\n\u0010\u0006\u001a\u00020\u0007X\u008a\u008e\u0002²\u0006\n\u0010\b\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u0010\n\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u0010\u000b\u001a\u00020\tX\u008a\u008e\u0002"}, d2 = {"TraceSendRow", "", "archive", "Lcom/wangzan101/mika/core/run/trace/TraceArchive;", "(Lcom/wangzan101/mika/core/run/trace/TraceArchive;Landroidx/compose/runtime/Composer;I)V", "app_release", "dialog", "", "address", "", "name", "value"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class TraceSendRowKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TraceSendRow$lambda$17(TraceArchive traceArchive, int i, Composer composer, int i2) {
        TraceSendRow(traceArchive, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void TraceSendRow(final TraceArchive archive, Composer composer, final int i) {
        int i2;
        Function0 function0;
        String strStringResource;
        Composer composer2;
        Intrinsics.checkNotNullParameter(archive, "archive");
        Composer composerStartRestartGroup = composer.startRestartGroup(1500624513);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(archive) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1500624513, i2, -1, "com.wangzan101.mika.task.ui.TraceSendRow (TraceSendRow.kt:56)");
            }
            ProvidableCompositionLocal<View> localView = AndroidCompositionLocals_androidKt.getLocalView();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localView);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ViewModelStoreOwner viewModelStoreOwner = ViewTreeViewModelStoreOwner.get((View) objConsume);
            if (viewModelStoreOwner == null) {
                throw new IllegalStateException("Required value was null.".toString());
            }
            String runId = archive.getRunId();
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean zChanged = composerStartRestartGroup.changed(runId) | composerStartRestartGroup.changed(viewModelStoreOwner);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = (TraceSendState) new ViewModelProvider(viewModelStoreOwner).get("otlp-send:" + archive.getRunId(), TraceSendState.class);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            TraceSendState traceSendState = (TraceSendState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            String runId2 = archive.getRunId();
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged2 = composerStartRestartGroup.changed(runId2);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final MutableState mutableState = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            String strStringResource2 = StringResources_androidKt.stringResource(R.string.trace_send, composerStartRestartGroup, 0);
            String strStringResource3 = StringResources_androidKt.stringResource(R.string.trace_network_hint, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceGroup(-1008838897);
            if (traceSendState.getBusy()) {
                function0 = null;
            } else {
                composerStartRestartGroup.startReplaceGroup(5004770);
                boolean zChanged3 = composerStartRestartGroup.changed(mutableState);
                Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.task.ui.TraceSendRowKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TraceSendRowKt.TraceSendRow$lambda$5$lambda$4(mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceGroup();
                function0 = (Function0) objRememberedValue3;
            }
            composerStartRestartGroup.endReplaceGroup();
            RowsKt.m9161ListRowkE2Emc(null, strStringResource2, null, false, 0L, null, null, null, 0L, function0, null, 0, strStringResource3, ComposableSingletons$TraceSendRowKt.INSTANCE.getLambda$867830336$app_release(), composerStartRestartGroup, 6, 3072, 3580);
            OtlpReceipt receipt = traceSendState.getReceipt();
            if (Intrinsics.areEqual(receipt, OtlpReceipt.Accepted.INSTANCE)) {
                composerStartRestartGroup.startReplaceGroup(-1008834204);
                strStringResource = StringResources_androidKt.stringResource(R.string.trace_sent, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else if (Intrinsics.areEqual(receipt, OtlpReceipt.AcceptedWithWarning.INSTANCE)) {
                composerStartRestartGroup.startReplaceGroup(-1008831668);
                strStringResource = StringResources_androidKt.stringResource(R.string.trace_sent_warning, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else if (receipt instanceof OtlpReceipt.Rejected) {
                composerStartRestartGroup.startReplaceGroup(-1008829135);
                strStringResource = StringResources_androidKt.stringResource(R.string.trace_rejected, new Object[]{Long.valueOf(((OtlpReceipt.Rejected) receipt).getSpans())}, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else if (receipt instanceof OtlpReceipt.HttpError) {
                composerStartRestartGroup.startReplaceGroup(-1008826414);
                strStringResource = StringResources_androidKt.stringResource(R.string.trace_http_error, new Object[]{Integer.valueOf(((OtlpReceipt.HttpError) receipt).getCode())}, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                if (receipt != null) {
                    composerStartRestartGroup.startReplaceGroup(-1008835837);
                    composerStartRestartGroup.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                composerStartRestartGroup.startReplaceGroup(-1208781606);
                strStringResource = traceSendState.getFailed() ? StringResources_androidKt.stringResource(R.string.trace_send_failed, composerStartRestartGroup, 0) : null;
                composerStartRestartGroup.endReplaceGroup();
            }
            String str = strStringResource;
            composerStartRestartGroup.startReplaceGroup(-1008821615);
            if (str != null) {
                TextKt.m2375Text4IGK_g(str, PaddingKt.m684paddingVpY3zN4(Modifier.INSTANCE, Dp.m6302constructorimpl(16), Dp.m6302constructorimpl(6)), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composerStartRestartGroup, 48, 1572864, 65532);
            }
            composerStartRestartGroup.endReplaceGroup();
            if (TraceSendRow$lambda$2(mutableState)) {
                composerStartRestartGroup.startReplaceGroup(1849434622);
                Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                MutableState mutableState2 = (MutableState) objRememberedValue4;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("Authorization", null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                MutableState mutableState3 = (MutableState) objRememberedValue5;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                MutableState mutableState4 = (MutableState) objRememberedValue6;
                composerStartRestartGroup.endReplaceGroup();
                boolean z = OtlpSender.INSTANCE.endpoint(TraceSendRow$lambda$7(mutableState2)) != null;
                boolean zValidHeader = OtlpSender.INSTANCE.validHeader(TraceSendRow$lambda$10(mutableState3), TraceSendRow$lambda$13(mutableState4));
                composerStartRestartGroup.startReplaceGroup(5004770);
                boolean zChanged4 = composerStartRestartGroup.changed(mutableState);
                Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (zChanged4 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.task.ui.TraceSendRowKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TraceSendRowKt.TraceSendRow$lambda$16$lambda$15(mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                }
                composerStartRestartGroup.endReplaceGroup();
                composer2 = composerStartRestartGroup;
                DialogKt.MikaDialog((Function0) objRememberedValue7, null, ComposableSingletons$TraceSendRowKt.INSTANCE.getLambda$620804028$app_release(), ComposableLambdaKt.rememberComposableLambda(1907286333, true, new AnonymousClass3(z, zValidHeader, mutableState2, mutableState3, mutableState4), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1101198658, true, new AnonymousClass4(z, zValidHeader, mutableState, traceSendState, archive, mutableState2, mutableState3, mutableState4), composer2, 54), ComposableLambdaKt.rememberComposableLambda(185283647, true, new AnonymousClass5(mutableState), composer2, 54), null, composer2, 224640, 66);
            } else {
                composer2 = composerStartRestartGroup;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.task.ui.TraceSendRowKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TraceSendRowKt.TraceSendRow$lambda$17(archive, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean TraceSendRow$lambda$2(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TraceSendRow$lambda$3(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TraceSendRow$lambda$5$lambda$4(MutableState mutableState) {
        TraceSendRow$lambda$3(mutableState, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String TraceSendRow$lambda$7(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String TraceSendRow$lambda$10(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String TraceSendRow$lambda$13(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.ui.TraceSendRowKt$TraceSendRow$3, reason: invalid class name */
    /* JADX INFO: compiled from: TraceSendRow.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass3 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $address$delegate;
        final /* synthetic */ MutableState<String> $name$delegate;
        final /* synthetic */ boolean $validAddress;
        final /* synthetic */ boolean $validHeader;
        final /* synthetic */ MutableState<String> $value$delegate;

        AnonymousClass3(boolean z, boolean z2, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3) {
            this.$validAddress = z;
            this.$validHeader = z2;
            this.$address$delegate = mutableState;
            this.$name$delegate = mutableState2;
            this.$value$delegate = mutableState3;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$6$lambda$1$lambda$0(MutableState mutableState, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            TraceSendRowKt.TraceSendRow$lambda$8(mutableState, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$6$lambda$3$lambda$2(MutableState mutableState, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            TraceSendRowKt.TraceSendRow$lambda$11(mutableState, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$6$lambda$5$lambda$4(MutableState mutableState, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            TraceSendRowKt.TraceSendRow$lambda$14(mutableState, it);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1907286333, i, -1, "com.wangzan101.mika.task.ui.TraceSendRow.<anonymous> (TraceSendRow.kt:81)");
            }
            Modifier modifierVerticalScroll$default = ScrollKt.verticalScroll$default(Modifier.INSTANCE, ScrollKt.rememberScrollState(0, composer, 0, 1), false, null, false, 14, null);
            boolean z = this.$validAddress;
            boolean z2 = this.$validHeader;
            final MutableState<String> mutableState = this.$address$delegate;
            final MutableState<String> mutableState2 = this.$name$delegate;
            final MutableState<String> mutableState3 = this.$value$delegate;
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierVerticalScroll$default);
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
            String strTraceSendRow$lambda$7 = TraceSendRowKt.TraceSendRow$lambda$7(mutableState);
            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "trace-endpoint");
            boolean z3 = (StringsKt.isBlank(TraceSendRowKt.TraceSendRow$lambda$7(mutableState)) || z) ? false : true;
            composer.startReplaceGroup(5004770);
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.task.ui.TraceSendRowKt$TraceSendRow$3$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TraceSendRowKt.AnonymousClass3.invoke$lambda$6$lambda$1$lambda$0(mutableState, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            TextFieldsKt.MikaTextField(strTraceSendRow$lambda$7, (Function1<? super String, Unit>) objRememberedValue, modifierTestTag, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$TraceSendRowKt.INSTANCE.getLambda$970360125$app_release(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$TraceSendRowKt.INSTANCE.m8950getLambda$1394335862$app_release(), z3, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, composer, 1573296, 12583296, 905144);
            String strTraceSendRow$lambda$10 = TraceSendRowKt.TraceSendRow$lambda$10(mutableState2);
            Modifier modifierTestTag2 = TestTagKt.testTag(Modifier.INSTANCE, "trace-auth-name");
            boolean z4 = !z2;
            composer.startReplaceGroup(5004770);
            Object objRememberedValue2 = composer.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.task.ui.TraceSendRowKt$TraceSendRow$3$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TraceSendRowKt.AnonymousClass3.invoke$lambda$6$lambda$3$lambda$2(mutableState2, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            composer.endReplaceGroup();
            TextFieldsKt.MikaTextField(strTraceSendRow$lambda$10, (Function1<? super String, Unit>) objRememberedValue2, modifierTestTag2, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$TraceSendRowKt.INSTANCE.m8951getLambda$827691340$app_release(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, z4, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, composer, 1573296, 12582912, 909240);
            String strTraceSendRow$lambda$13 = TraceSendRowKt.TraceSendRow$lambda$13(mutableState3);
            Modifier modifierTestTag3 = TestTagKt.testTag(Modifier.INSTANCE, "trace-auth-value");
            boolean z5 = !z2;
            PasswordVisualTransformation passwordVisualTransformation = new PasswordVisualTransformation((char) 0, 1, null);
            KeyboardOptions keyboardOptions = new KeyboardOptions(0, (Boolean) false, KeyboardType.INSTANCE.m6024getPasswordPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 121, (DefaultConstructorMarker) null);
            composer.startReplaceGroup(5004770);
            Object objRememberedValue3 = composer.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.task.ui.TraceSendRowKt$TraceSendRow$3$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TraceSendRowKt.AnonymousClass3.invoke$lambda$6$lambda$5$lambda$4(mutableState3, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            composer.endReplaceGroup();
            TextFieldsKt.MikaTextField(strTraceSendRow$lambda$13, (Function1<? super String, Unit>) objRememberedValue3, modifierTestTag3, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$TraceSendRowKt.INSTANCE.getLambda$457371189$app_release(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, z5, (VisualTransformation) passwordVisualTransformation, keyboardOptions, (KeyboardActions) null, true, 0, 0, composer, 1573296, 12582912, 860088);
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
    public static final Unit TraceSendRow$lambda$16$lambda$15(MutableState mutableState) {
        TraceSendRow$lambda$3(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.ui.TraceSendRowKt$TraceSendRow$4, reason: invalid class name */
    /* JADX INFO: compiled from: TraceSendRow.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass4 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $address$delegate;
        final /* synthetic */ TraceArchive $archive;
        final /* synthetic */ MutableState<Boolean> $dialog$delegate;
        final /* synthetic */ MutableState<String> $name$delegate;
        final /* synthetic */ TraceSendState $sender;
        final /* synthetic */ boolean $validAddress;
        final /* synthetic */ boolean $validHeader;
        final /* synthetic */ MutableState<String> $value$delegate;

        AnonymousClass4(boolean z, boolean z2, MutableState<Boolean> mutableState, TraceSendState traceSendState, TraceArchive traceArchive, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<String> mutableState4) {
            this.$validAddress = z;
            this.$validHeader = z2;
            this.$dialog$delegate = mutableState;
            this.$sender = traceSendState;
            this.$archive = traceArchive;
            this.$address$delegate = mutableState2;
            this.$name$delegate = mutableState3;
            this.$value$delegate = mutableState4;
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
                ComposerKt.traceEventStart(-1101198658, i, -1, "com.wangzan101.mika.task.ui.TraceSendRow.<anonymous> (TraceSendRow.kt:93)");
            }
            boolean z = this.$validAddress && this.$validHeader;
            composer.startReplaceGroup(-1224400529);
            boolean zChanged = composer.changed(this.$dialog$delegate) | composer.changedInstance(this.$sender) | composer.changedInstance(this.$archive);
            final TraceSendState traceSendState = this.$sender;
            final TraceArchive traceArchive = this.$archive;
            final MutableState<Boolean> mutableState = this.$dialog$delegate;
            final MutableState<String> mutableState2 = this.$address$delegate;
            final MutableState<String> mutableState3 = this.$name$delegate;
            final MutableState<String> mutableState4 = this.$value$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.task.ui.TraceSendRowKt$TraceSendRow$4$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TraceSendRowKt.AnonymousClass4.invoke$lambda$1$lambda$0(traceSendState, traceArchive, mutableState, mutableState2, mutableState3, mutableState4);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, z, null, null, null, null, null, null, ComposableSingletons$TraceSendRowKt.INSTANCE.m8949getLambda$1075551813$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, 506);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(TraceSendState traceSendState, TraceArchive traceArchive, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4) {
            TraceSendRowKt.TraceSendRow$lambda$3(mutableState, false);
            traceSendState.send(traceArchive, TraceSendRowKt.TraceSendRow$lambda$7(mutableState2), TraceSendRowKt.TraceSendRow$lambda$10(mutableState3), TraceSendRowKt.TraceSendRow$lambda$13(mutableState4));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.ui.TraceSendRowKt$TraceSendRow$5, reason: invalid class name */
    /* JADX INFO: compiled from: TraceSendRow.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass5 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $dialog$delegate;

        AnonymousClass5(MutableState<Boolean> mutableState) {
            this.$dialog$delegate = mutableState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
            TraceSendRowKt.TraceSendRow$lambda$3(mutableState, false);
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
                ComposerKt.traceEventStart(185283647, i, -1, "com.wangzan101.mika.task.ui.TraceSendRow.<anonymous> (TraceSendRow.kt:97)");
            }
            composer.startReplaceGroup(5004770);
            boolean zChanged = composer.changed(this.$dialog$delegate);
            final MutableState<Boolean> mutableState = this.$dialog$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.task.ui.TraceSendRowKt$TraceSendRow$5$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TraceSendRowKt.AnonymousClass5.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$TraceSendRowKt.INSTANCE.getLambda$210930492$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TraceSendRow$lambda$8(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TraceSendRow$lambda$11(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TraceSendRow$lambda$14(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }
}

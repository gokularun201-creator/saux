package com.wangzan101.mika.calls.ui;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.selection.ToggleableKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.CheckboxKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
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
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.window.AndroidDialog_androidKt;
import androidx.compose.ui.window.DialogProperties;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.actions.SearchIntents;
import com.wangzan101.mika.R;
import com.wangzan101.mika.calls.CallConfig;
import com.wangzan101.mika.calls.IncomingCallType;
import com.wangzan101.mika.calls.IncomingScope;
import com.wangzan101.mika.core.learn.knowledge.GuideCatalogKt;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.ui.theme.MikaSpace;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.ui.theme.MikaType;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: CallNumberRuleEditor.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\u001am\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072@\u0010\b\u001a<\b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u000b\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00100\tH\u0001¢\u0006\u0002\u0010\u0011¨\u0006\u0012²\u0006\n\u0010\u0013\u001a\u00020\fX\u008a\u008e\u0002²\u0006\n\u0010\u0014\u001a\u00020\nX\u008a\u008e\u0002²\u0006\u0010\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\u000bX\u008a\u008e\u0002²\u0006\n\u0010\u0016\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\n\u0010\u0017\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\n\u0010\u0018\u001a\u00020\fX\u008a\u008e\u0002²\u0006\n\u0010\u0019\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\n\u0010\u001a\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\f\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u008a\u0084\u0002"}, d2 = {"CallNumberRuleEditor", "", "config", "Lcom/wangzan101/mika/calls/CallConfig;", GuideCatalogKt.PERSONAL_KIND, "", "onDismiss", "Lkotlin/Function0;", "onSave", "Lkotlin/Function5;", "Lcom/wangzan101/mika/calls/IncomingScope;", "", "", "Lcom/wangzan101/mika/calls/IncomingCallType;", "", "Lkotlin/coroutines/Continuation;", "", "(Lcom/wangzan101/mika/calls/CallConfig;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function5;Landroidx/compose/runtime/Composer;I)V", "app_release", "text", "mode", "types", "seconds", "manual", SearchIntents.EXTRA_QUERY, "busy", "saveFailed", NotificationCompat.CATEGORY_SERVICE, "Lcom/wangzan101/mika/cap/phone/a11y/ScreenAccessibility;"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CallNumberRuleEditorKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallNumberRuleEditor$lambda$33(CallConfig callConfig, boolean z, Function0 function0, Function5 function5, int i, Composer composer, int i2) {
        CallNumberRuleEditor(callConfig, z, function0, function5, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void CallNumberRuleEditor(final CallConfig config, final boolean z, final Function0<Unit> onDismiss, final Function5<? super IncomingScope, ? super Set<String>, ? super Set<? extends IncomingCallType>, ? super Integer, ? super Continuation<? super Boolean>, ? extends Object> onSave, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(onSave, "onSave");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1841902318);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(config) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onDismiss) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onSave) ? 2048 : 1024;
        }
        int i3 = i2;
        if ((i3 & 1171) != 1170 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1841902318, i3, -1, "com.wangzan101.mika.calls.ui.CallNumberRuleEditor (CallNumberRuleEditor.kt:42)");
            }
            Object[] objArr = new Object[0];
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean zChangedInstance = ((i3 & 112) == 32) | composerStartRestartGroup.changedInstance(config);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallNumberRuleEditorKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallNumberRuleEditorKt.CallNumberRuleEditor$lambda$1$lambda$0(z, config);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            final MutableState mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 0, 6);
            String strCallNumberRuleEditor$lambda$2 = CallNumberRuleEditor$lambda$2(mutableState);
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged = composerStartRestartGroup.changed(strCallNumberRuleEditor$lambda$2);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new CallNumberDraft(CallNumberRuleEditor$lambda$2(mutableState));
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final CallNumberDraft callNumberDraft = (CallNumberDraft) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            Object[] objArr2 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(config);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallNumberRuleEditorKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallNumberRuleEditorKt.CallNumberRuleEditor$lambda$6$lambda$5(config);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceGroup();
            final MutableState mutableState2 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr2, (Saver) null, (String) null, (Function0) objRememberedValue3, composerStartRestartGroup, 0, 6);
            Object[] objArr3 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChangedInstance3 = composerStartRestartGroup.changedInstance(config);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance3 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallNumberRuleEditorKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallNumberRuleEditorKt.CallNumberRuleEditor$lambda$10$lambda$9(config);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            composerStartRestartGroup.endReplaceGroup();
            final MutableState mutableState3 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr3, (Saver) null, (String) null, (Function0) objRememberedValue4, composerStartRestartGroup, 0, 6);
            Object[] objArr4 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(-1746271574);
            boolean zChangedInstance4 = composerStartRestartGroup.changedInstance(config);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            final int i4 = 3;
            final int i5 = 15;
            if (zChangedInstance4 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallNumberRuleEditorKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallNumberRuleEditorKt.CallNumberRuleEditor$lambda$14$lambda$13(config, i4, i5);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            composerStartRestartGroup.endReplaceGroup();
            final MutableIntState mutableIntState = (MutableIntState) RememberSaveableKt.m3428rememberSaveable(objArr4, (Saver) null, (String) null, (Function0) objRememberedValue5, composerStartRestartGroup, 0, 6);
            Object[] objArr5 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallNumberRuleEditorKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallNumberRuleEditorKt.CallNumberRuleEditor$lambda$18$lambda$17();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            composerStartRestartGroup.endReplaceGroup();
            final MutableState mutableState4 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr5, (Saver) null, (String) null, (Function0) objRememberedValue6, composerStartRestartGroup, 3072, 6);
            Object[] objArr6 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallNumberRuleEditorKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallNumberRuleEditorKt.CallNumberRuleEditor$lambda$22$lambda$21();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            composerStartRestartGroup.endReplaceGroup();
            final MutableState mutableState5 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr6, (Saver) null, (String) null, (Function0) objRememberedValue7, composerStartRestartGroup, 3072, 6);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            }
            final MutableState mutableState6 = (MutableState) objRememberedValue8;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue9 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
            }
            final MutableState mutableState7 = (MutableState) objRememberedValue9;
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
            Object objRememberedValue10 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
                objRememberedValue10 = compositionScopedCoroutineScopeCanceller;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue10).getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final String strStringResource = StringResources_androidKt.stringResource(z ? R.string.calls_bypass_title : R.string.calls_rule_scope, composerStartRestartGroup, 0);
            final boolean z2 = z || CallNumberRuleEditor$lambda$7(mutableState2) == IncomingScope.LIST;
            boolean z3 = !z && CallNumberRuleEditor$lambda$7(mutableState2) == IncomingScope.TYPES;
            final boolean z4 = !z && CallNumberRuleEditor$lambda$7(mutableState2) == IncomingScope.STRANGERS;
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean z5 = (i3 & 896) == 256;
            Object objRememberedValue11 = composerStartRestartGroup.rememberedValue();
            if (z5 || objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallNumberRuleEditorKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallNumberRuleEditorKt.CallNumberRuleEditor$lambda$32$lambda$31(onDismiss, mutableState6);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
            }
            final Function0 function0 = (Function0) objRememberedValue11;
            composerStartRestartGroup.endReplaceGroup();
            final int i6 = 3;
            composer2 = composerStartRestartGroup;
            final boolean z6 = z3;
            AndroidDialog_androidKt.Dialog(function0, new DialogProperties(false, false, null, false, false, 7, null), ComposableLambdaKt.rememberComposableLambda(-2076034775, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallNumberRuleEditorKt.CallNumberRuleEditor.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) throws IOException {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: com.wangzan101.mika.calls.ui.CallNumberRuleEditorKt$CallNumberRuleEditor$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: CallNumberRuleEditor.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class C01471 implements Function3<BoxScope, Composer, Integer, Unit> {
                    final /* synthetic */ MutableState<Boolean> $busy$delegate;
                    final /* synthetic */ Function0<Unit> $close;
                    final /* synthetic */ CallContacts $contacts;
                    final /* synthetic */ CallNumberDraft $draft;
                    final /* synthetic */ MutableState<Boolean> $manual$delegate;
                    final /* synthetic */ int $max;
                    final /* synthetic */ int $min;
                    final /* synthetic */ MutableState<IncomingScope> $mode$delegate;
                    final /* synthetic */ Function0<Unit> $onDismiss;
                    final /* synthetic */ Function5<IncomingScope, Set<String>, Set<? extends IncomingCallType>, Integer, Continuation<? super Boolean>, Object> $onSave;
                    final /* synthetic */ CallContacts $permission;
                    final /* synthetic */ boolean $personal;
                    final /* synthetic */ MutableState<String> $query$delegate;
                    final /* synthetic */ MutableState<Boolean> $saveFailed$delegate;
                    final /* synthetic */ CoroutineScope $scope;
                    final /* synthetic */ MutableIntState $seconds$delegate;
                    final /* synthetic */ boolean $showNumbers;
                    final /* synthetic */ boolean $showTypes;
                    final /* synthetic */ boolean $strangers;
                    final /* synthetic */ MutableState<String> $text$delegate;
                    final /* synthetic */ String $title;
                    final /* synthetic */ MutableState<Set<IncomingCallType>> $types$delegate;
                    final /* synthetic */ List<CallContact> $visible;

                    /* JADX WARN: Multi-variable type inference failed */
                    C01471(String str, Function0<Unit> function0, boolean z, MutableState<IncomingScope> mutableState, CallNumberDraft callNumberDraft, boolean z2, CallContacts callContacts, boolean z3, MutableState<Set<IncomingCallType>> mutableState2, MutableIntState mutableIntState, boolean z4, MutableState<Boolean> mutableState3, MutableState<String> mutableState4, CallContacts callContacts2, MutableState<String> mutableState5, List<CallContact> list, CoroutineScope coroutineScope, Function5<? super IncomingScope, ? super Set<String>, ? super Set<? extends IncomingCallType>, ? super Integer, ? super Continuation<? super Boolean>, ? extends Object> function5, Function0<Unit> function1, MutableState<Boolean> mutableState6, MutableState<Boolean> mutableState7, int i, int i2) {
                        this.$title = str;
                        this.$close = function0;
                        this.$personal = z;
                        this.$mode$delegate = mutableState;
                        this.$draft = callNumberDraft;
                        this.$strangers = z2;
                        this.$permission = callContacts;
                        this.$showTypes = z3;
                        this.$types$delegate = mutableState2;
                        this.$seconds$delegate = mutableIntState;
                        this.$showNumbers = z4;
                        this.$manual$delegate = mutableState3;
                        this.$text$delegate = mutableState4;
                        this.$contacts = callContacts2;
                        this.$query$delegate = mutableState5;
                        this.$visible = list;
                        this.$scope = coroutineScope;
                        this.$onSave = function5;
                        this.$onDismiss = function1;
                        this.$busy$delegate = mutableState6;
                        this.$saveFailed$delegate = mutableState7;
                        this.$min = i;
                        this.$max = i2;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(BoxScope boxScope, Composer composer, Integer num) {
                        invoke(boxScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$5$lambda$4$lambda$3(final boolean z, final boolean z2, boolean z3, final CallNumberDraft callNumberDraft, final CallContacts callContacts, final List list, final MutableState mutableState, final boolean z4, final CallContacts callContacts2, final MutableState mutableState2, MutableState mutableState3, final MutableIntState mutableIntState, final int i, final int i2, MutableState mutableState4, final MutableState mutableState5, final MutableState mutableState6, MutableState mutableState7, LazyListScope LazyColumn) {
                        boolean z5;
                        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
                        if (z) {
                            LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$CallNumberRuleEditorKt.INSTANCE.getLambda$1230899686$app_release(), 3, null);
                        } else {
                            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(1202783421, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallNumberRuleEditorKt$CallNumberRuleEditor$1$1$1$2$1$1

                                /* JADX INFO: renamed from: com.wangzan101.mika.calls.ui.CallNumberRuleEditorKt$CallNumberRuleEditor$1$1$1$2$1$1$1, reason: invalid class name */
                                /* JADX INFO: compiled from: CallNumberRuleEditor.kt */
                                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                                static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
                                    final /* synthetic */ MutableState<Boolean> $busy$delegate;
                                    final /* synthetic */ CallNumberDraft $draft;
                                    final /* synthetic */ MutableState<IncomingScope> $mode$delegate;
                                    final /* synthetic */ CallContacts $permission;
                                    final /* synthetic */ boolean $showTypes;
                                    final /* synthetic */ boolean $strangers;

                                    AnonymousClass1(MutableState<IncomingScope> mutableState, CallNumberDraft callNumberDraft, boolean z, CallContacts callContacts, boolean z2, MutableState<Boolean> mutableState2) {
                                        this.$mode$delegate = mutableState;
                                        this.$draft = callNumberDraft;
                                        this.$strangers = z;
                                        this.$permission = callContacts;
                                        this.$showTypes = z2;
                                        this.$busy$delegate = mutableState2;
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                                        invoke(columnScope, composer, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: Access modifiers changed from: private */
                                    public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
                                        mutableState.setValue(IncomingScope.LIST);
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: Access modifiers changed from: private */
                                    public static final Unit invoke$lambda$3$lambda$2(MutableState mutableState) {
                                        mutableState.setValue(IncomingScope.ALL);
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: Access modifiers changed from: private */
                                    public static final Unit invoke$lambda$5$lambda$4(MutableState mutableState) {
                                        mutableState.setValue(IncomingScope.STRANGERS);
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX WARN: Code duplicated, block: B:59:0x01e9  */
                                    public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                                        boolean z;
                                        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                                        if ((i & 17) == 16 && composer.getSkipping()) {
                                            composer.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1156929462, i, -1, "com.wangzan101.mika.calls.ui.CallNumberRuleEditor.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CallNumberRuleEditor.kt:93)");
                                        }
                                        String strStringResource = StringResources_androidKt.stringResource(R.string.calls_only_list, composer, 0);
                                        boolean z2 = CallNumberRuleEditorKt.CallNumberRuleEditor$lambda$7(this.$mode$delegate) == IncomingScope.LIST;
                                        composer.startReplaceGroup(5004770);
                                        boolean zChanged = composer.changed(this.$mode$delegate);
                                        final MutableState<IncomingScope> mutableState = this.$mode$delegate;
                                        Object objRememberedValue = composer.rememberedValue();
                                        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                            objRememberedValue = 
                                            /*  JADX ERROR: Method code generation error
                                                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0061: CONSTRUCTOR (r5v1 'objRememberedValue' java.lang.Object) = (r4v0 'mutableState' androidx.compose.runtime.MutableState<com.wangzan101.mika.calls.IncomingScope> A[DONT_INLINE]) A[MD:(androidx.compose.runtime.MutableState):void (m)] (LINE:94) call: com.wangzan101.mika.calls.ui.CallNumberRuleEditorKt$CallNumberRuleEditor$1$1$1$2$1$1$1$$ExternalSyntheticLambda0.<init>(androidx.compose.runtime.MutableState):void type: CONSTRUCTOR in method: com.wangzan101.mika.calls.ui.CallNumberRuleEditorKt$CallNumberRuleEditor$1$1$1$2$1$1.1.invoke(androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):void, file: classes2.dex
                                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                                                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                                                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                                                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.wangzan101.mika.calls.ui.CallNumberRuleEditorKt$CallNumberRuleEditor$1$1$1$2$1$1$1$$ExternalSyntheticLambda0, state: NOT_LOADED
                                                	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:315)
                                                	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                                	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                                	... 25 more
                                                */
                                            /*
                                                Method dump skipped, instruction units count: 624
                                                To view this dump add '--comments-level debug' option
                                            */
                                            throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.calls.ui.CallNumberRuleEditorKt$CallNumberRuleEditor$1$1$1$2$1$1.AnonymousClass1.invoke(androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):void");
                                        }

                                        /* JADX INFO: Access modifiers changed from: private */
                                        public static final Unit invoke$lambda$8$lambda$7(MutableState mutableState) {
                                            mutableState.setValue(IncomingScope.TYPES);
                                            return Unit.INSTANCE;
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                                        invoke(lazyItemScope, composer, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(LazyItemScope item, Composer composer, int i3) {
                                        Intrinsics.checkNotNullParameter(item, "$this$item");
                                        if ((i3 & 17) == 16 && composer.getSkipping()) {
                                            composer.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1202783421, i3, -1, "com.wangzan101.mika.calls.ui.CallNumberRuleEditor.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CallNumberRuleEditor.kt:92)");
                                        }
                                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1156929462, true, new AnonymousClass1(mutableState, callNumberDraft, z4, callContacts2, z2, mutableState2), composer, 54), composer, 48, 1);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }), 3, null);
                            }
                            if (z2) {
                                LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-1468656305, true, new CallNumberRuleEditorKt$CallNumberRuleEditor$1$1$1$2$1$2(mutableState3, mutableState2)), 3, null);
                            }
                            if (!z) {
                                LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-1236987794, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallNumberRuleEditorKt$CallNumberRuleEditor$1$1$1$2$1$3
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                                        invoke(lazyItemScope, composer, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: com.wangzan101.mika.calls.ui.CallNumberRuleEditorKt$CallNumberRuleEditor$1$1$1$2$1$3$1, reason: invalid class name */
                                    /* JADX INFO: compiled from: CallNumberRuleEditor.kt */
                                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                                    static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
                                        final /* synthetic */ MutableState<Boolean> $busy$delegate;
                                        final /* synthetic */ String $delayLabel;
                                        final /* synthetic */ int $max;
                                        final /* synthetic */ int $min;
                                        final /* synthetic */ MutableIntState $seconds$delegate;

                                        AnonymousClass1(String str, int i, int i2, MutableIntState mutableIntState, MutableState<Boolean> mutableState) {
                                            this.$delayLabel = str;
                                            this.$min = i;
                                            this.$max = i2;
                                            this.$seconds$delegate = mutableIntState;
                                            this.$busy$delegate = mutableState;
                                        }

                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                                            invoke(columnScope, composer, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        /* JADX INFO: Access modifiers changed from: private */
                                        public static final Unit invoke$lambda$4$lambda$3$lambda$2(MutableIntState mutableIntState, float f) {
                                            mutableIntState.setIntValue(MathKt.roundToInt(f));
                                            return Unit.INSTANCE;
                                        }

                                        /* JADX INFO: Access modifiers changed from: private */
                                        public static final Unit invoke$lambda$4$lambda$1$lambda$0(String str, SemanticsPropertyReceiver semantics) {
                                            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                                            SemanticsPropertiesKt.setContentDescription(semantics, str);
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                                            if ((i & 17) == 16 && composer.getSkipping()) {
                                                composer.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-707254917, i, -1, "com.wangzan101.mika.calls.ui.CallNumberRuleEditor.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CallNumberRuleEditor.kt:130)");
                                            }
                                            Modifier modifierM684paddingVpY3zN4 = PaddingKt.m684paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(16), Dp.m6302constructorimpl(8));
                                            final String str = this.$delayLabel;
                                            int i2 = this.$min;
                                            int i3 = this.$max;
                                            final MutableIntState mutableIntState = this.$seconds$delegate;
                                            MutableState<Boolean> mutableState = this.$busy$delegate;
                                            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                                            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
                                            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                                            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM684paddingVpY3zN4);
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
                                            TextKt.m2375Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composer, 0, 1572864, 65534);
                                            float fCallNumberRuleEditor$lambda$15 = CallNumberRuleEditorKt.CallNumberRuleEditor$lambda$15(mutableIntState);
                                            ClosedFloatingPointRange<Float> closedFloatingPointRangeRangeTo = RangesKt.rangeTo(i2, i3);
                                            int i4 = (i3 - i2) - 1;
                                            boolean z = !CallNumberRuleEditorKt.CallNumberRuleEditor$lambda$26(mutableState);
                                            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "call-answer-delay");
                                            composer.startReplaceGroup(5004770);
                                            boolean zChanged = composer.changed(str);
                                            Object objRememberedValue = composer.rememberedValue();
                                            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                                objRememberedValue = 
                                                /*  JADX ERROR: Method code generation error
                                                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0185: CONSTRUCTOR (r10v3 'objRememberedValue' java.lang.Object) = (r11v0 'str' java.lang.String A[DONT_INLINE]) A[MD:(java.lang.String):void (m)] (LINE:136) call: com.wangzan101.mika.calls.ui.CallNumberRuleEditorKt$CallNumberRuleEditor$1$1$1$2$1$3$1$$ExternalSyntheticLambda0.<init>(java.lang.String):void type: CONSTRUCTOR in method: com.wangzan101.mika.calls.ui.CallNumberRuleEditorKt$CallNumberRuleEditor$1$1$1$2$1$3.1.invoke(androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):void, file: classes2.dex
                                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                                                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                                                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                                                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                                                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.wangzan101.mika.calls.ui.CallNumberRuleEditorKt$CallNumberRuleEditor$1$1$1$2$1$3$1$$ExternalSyntheticLambda0, state: NOT_LOADED
                                                    	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:315)
                                                    	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                                    	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                                    	... 25 more
                                                    */
                                                /*
                                                    Method dump skipped, instruction units count: 479
                                                    To view this dump add '--comments-level debug' option
                                                */
                                                throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.calls.ui.CallNumberRuleEditorKt$CallNumberRuleEditor$1$1$1$2$1$3.AnonymousClass1.invoke(androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):void");
                                            }
                                        }

                                        public final void invoke(LazyItemScope item, Composer composer, int i3) {
                                            Intrinsics.checkNotNullParameter(item, "$this$item");
                                            if ((i3 & 17) == 16 && composer.getSkipping()) {
                                                composer.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-1236987794, i3, -1, "com.wangzan101.mika.calls.ui.CallNumberRuleEditor.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CallNumberRuleEditor.kt:128)");
                                            }
                                            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-707254917, true, new AnonymousClass1(StringResources_androidKt.stringResource(R.string.calls_rule_delay_summary, new Object[]{Integer.valueOf(CallNumberRuleEditorKt.CallNumberRuleEditor$lambda$15(mutableIntState))}, composer, 0), i, i2, mutableIntState, mutableState2), composer, 54), composer, 48, 1);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }), 3, null);
                                }
                                if (z3) {
                                    LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-1005319283, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallNumberRuleEditorKt$CallNumberRuleEditor$1$1$1$2$1$4
                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                                            invoke(lazyItemScope, composer, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(LazyItemScope item, Composer composer, int i3) {
                                            Intrinsics.checkNotNullParameter(item, "$this$item");
                                            if ((i3 & 17) == 16 && composer.getSkipping()) {
                                                composer.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-1005319283, i3, -1, "com.wangzan101.mika.calls.ui.CallNumberRuleEditor.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CallNumberRuleEditor.kt:141)");
                                            }
                                            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                            Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
                                            boolean z6 = z;
                                            CallNumberDraft callNumberDraft2 = callNumberDraft;
                                            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                                            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, composer, 54);
                                            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                                            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default);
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
                                            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                            if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                            }
                                            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                                            ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                                            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(z6 ? R.string.calls_number : R.string.calls_allowlist, composer, 0), RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.INSTANCE, 1.0f, false, 2, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleSmall(), composer, 0, 0, 65532);
                                            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.drawer_selected_count, new Object[]{Integer.valueOf(callNumberDraft2.getKeys().size())}, composer, 0) + " / 100", (Modifier) null, MikaTheme.INSTANCE.getColors(composer, 6).getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), composer, 0, 0, 65530);
                                            ComposerKt.sourceInformationMarkerEnd(composer);
                                            composer.endNode();
                                            ComposerKt.sourceInformationMarkerEnd(composer);
                                            ComposerKt.sourceInformationMarkerEnd(composer);
                                            ComposerKt.sourceInformationMarkerEnd(composer);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }), 3, null);
                                    LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-1448931658, true, new CallNumberRuleEditorKt$CallNumberRuleEditor$1$1$1$2$1$5(mutableState4, mutableState2)), 3, null);
                                    if (!callNumberDraft.getValid()) {
                                        LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$CallNumberRuleEditorKt.INSTANCE.getLambda$1057344274$app_release(), 3, null);
                                    }
                                    if (CallNumberRuleEditorKt.CallNumberRuleEditor$lambda$19(mutableState4)) {
                                        z5 = true;
                                        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(790823163, true, new CallNumberRuleEditorKt$CallNumberRuleEditor$1$1$1$2$1$6(z, callNumberDraft, mutableState5, mutableState2, mutableState6)), 3, null);
                                    } else {
                                        z5 = true;
                                    }
                                    if (callContacts != null) {
                                        if (callContacts.getLoading()) {
                                            LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$CallNumberRuleEditorKt.INSTANCE.m6978getLambda$1769151073$app_release(), 3, null);
                                        }
                                        Integer message = callContacts.getMessage();
                                        if (message != null) {
                                            final int iIntValue = message.intValue();
                                            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(911586512, z5, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallNumberRuleEditorKt$CallNumberRuleEditor$1$1$1$2$1$7$1
                                                @Override // kotlin.jvm.functions.Function3
                                                public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                                                    invoke(lazyItemScope, composer, num.intValue());
                                                    return Unit.INSTANCE;
                                                }

                                                public final void invoke(LazyItemScope item, Composer composer, int i3) {
                                                    Intrinsics.checkNotNullParameter(item, "$this$item");
                                                    if ((i3 & 17) == 16 && composer.getSkipping()) {
                                                        composer.skipToGroupEnd();
                                                        return;
                                                    }
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventStart(911586512, i3, -1, "com.wangzan101.mika.calls.ui.CallNumberRuleEditor.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CallNumberRuleEditor.kt:169)");
                                                    }
                                                    final CallContacts callContacts3 = callContacts;
                                                    final int i4 = iIntValue;
                                                    final MutableState<Boolean> mutableState8 = mutableState2;
                                                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(717996317, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallNumberRuleEditorKt$CallNumberRuleEditor$1$1$1$2$1$7$1.1
                                                        @Override // kotlin.jvm.functions.Function3
                                                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                                                            invoke(columnScope, composer2, num.intValue());
                                                            return Unit.INSTANCE;
                                                        }

                                                        public final void invoke(ColumnScope GroupCard, Composer composer2, int i5) {
                                                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                                                            if ((i5 & 17) == 16 && composer2.getSkipping()) {
                                                                composer2.skipToGroupEnd();
                                                                return;
                                                            }
                                                            if (ComposerKt.isTraceInProgress()) {
                                                                ComposerKt.traceEventStart(717996317, i5, -1, "com.wangzan101.mika.calls.ui.CallNumberRuleEditor.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CallNumberRuleEditor.kt:170)");
                                                            }
                                                            Modifier modifierM686paddingqDBjuR0 = PaddingKt.m686paddingqDBjuR0(Modifier.INSTANCE, MikaSpace.INSTANCE.m9248getS16D9Ej5fM(), MikaSpace.INSTANCE.m9252getS8D9Ej5fM(), MikaSpace.INSTANCE.m9248getS16D9Ej5fM(), MikaSpace.INSTANCE.m9248getS16D9Ej5fM());
                                                            CallContacts callContacts4 = callContacts3;
                                                            int i6 = i4;
                                                            MutableState<Boolean> mutableState9 = mutableState8;
                                                            ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                                                            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
                                                            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                                            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                                                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierM686paddingqDBjuR0);
                                                            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                                            ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                                            if (!(composer2.getApplier() instanceof Applier)) {
                                                                ComposablesKt.invalidApplier();
                                                            }
                                                            composer2.startReusableNode();
                                                            if (composer2.getInserting()) {
                                                                composer2.createNode(constructor);
                                                            } else {
                                                                composer2.useNode();
                                                            }
                                                            Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composer2);
                                                            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                                            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                                            if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                                                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                                                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                                            }
                                                            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                                                            ComposerKt.sourceInformationMarkerStart(composer2, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                                                            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                                            Integer actionLabel = callContacts4.getActionLabel();
                                                            composer2.startReplaceGroup(-1220809651);
                                                            if (actionLabel != null) {
                                                                final int iIntValue2 = actionLabel.intValue();
                                                                ButtonKt.TextButton(callContacts4.getAction(), null, !CallNumberRuleEditorKt.CallNumberRuleEditor$lambda$26(mutableState9), null, null, null, null, PaddingKt.m678PaddingValuesYgX7TsA$default(Dp.m6302constructorimpl(0), 0.0f, 2, null), null, ComposableLambdaKt.rememberComposableLambda(1462201818, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallNumberRuleEditorKt$CallNumberRuleEditor$1$1$1$2$1$7$1$1$1$1$1
                                                                    @Override // kotlin.jvm.functions.Function3
                                                                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer3, Integer num) {
                                                                        invoke(rowScope, composer3, num.intValue());
                                                                        return Unit.INSTANCE;
                                                                    }

                                                                    public final void invoke(RowScope TextButton, Composer composer3, int i7) {
                                                                        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
                                                                        if ((i7 & 17) == 16 && composer3.getSkipping()) {
                                                                            composer3.skipToGroupEnd();
                                                                            return;
                                                                        }
                                                                        if (ComposerKt.isTraceInProgress()) {
                                                                            ComposerKt.traceEventStart(1462201818, i7, -1, "com.wangzan101.mika.calls.ui.CallNumberRuleEditor.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CallNumberRuleEditor.kt:175)");
                                                                        }
                                                                        TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(iIntValue2, composer3, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                                                                        if (ComposerKt.isTraceInProgress()) {
                                                                            ComposerKt.traceEventEnd();
                                                                        }
                                                                    }
                                                                }, composer2, 54), composer2, 817889280, 378);
                                                            }
                                                            composer2.endReplaceGroup();
                                                            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(i6, composer2, 0), (Modifier) null, MikaTheme.INSTANCE.getColors(composer2, 6).getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer2, 0, 1572864, 65530);
                                                            ComposerKt.sourceInformationMarkerEnd(composer2);
                                                            composer2.endNode();
                                                            ComposerKt.sourceInformationMarkerEnd(composer2);
                                                            ComposerKt.sourceInformationMarkerEnd(composer2);
                                                            ComposerKt.sourceInformationMarkerEnd(composer2);
                                                            if (ComposerKt.isTraceInProgress()) {
                                                                ComposerKt.traceEventEnd();
                                                            }
                                                        }
                                                    }, composer, 54), composer, 48, 1);
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventEnd();
                                                    }
                                                }
                                            }), 3, null);
                                        }
                                        if (!callContacts.getRows().isEmpty()) {
                                            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(2026079752, z5, new CallNumberRuleEditorKt$CallNumberRuleEditor$1$1$1$2$1$8(mutableState7)), 3, null);
                                        }
                                        if (!callContacts.getRows().isEmpty() && list.isEmpty()) {
                                            LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$CallNumberRuleEditorKt.INSTANCE.m6980getLambda$638921689$app_release(), 3, null);
                                        }
                                        final Function1 function1 = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallNumberRuleEditorKt$CallNumberRuleEditor$1$1$$ExternalSyntheticLambda1
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return CallNumberRuleEditorKt.AnonymousClass1.C01471.invoke$lambda$5$lambda$4$lambda$3$lambda$1((CallContact) obj);
                                            }
                                        };
                                        final CallNumberRuleEditorKt$CallNumberRuleEditor$1$1$invoke$lambda$5$lambda$4$lambda$3$$inlined$items$default$1 callNumberRuleEditorKt$CallNumberRuleEditor$1$1$invoke$lambda$5$lambda$4$lambda$3$$inlined$items$default$1 = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallNumberRuleEditorKt$CallNumberRuleEditor$1$1$invoke$lambda$5$lambda$4$lambda$3$$inlined$items$default$1
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Void invoke(CallContact callContact) {
                                                return null;
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                return invoke((CallContact) obj);
                                            }
                                        };
                                        LazyColumn.items(list.size(), new Function1<Integer, Object>() { // from class: com.wangzan101.mika.calls.ui.CallNumberRuleEditorKt$CallNumberRuleEditor$1$1$invoke$lambda$5$lambda$4$lambda$3$$inlined$items$default$2
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                                                return invoke(num.intValue());
                                            }

                                            public final Object invoke(int i3) {
                                                return function1.invoke(list.get(i3));
                                            }
                                        }, new Function1<Integer, Object>() { // from class: com.wangzan101.mika.calls.ui.CallNumberRuleEditorKt$CallNumberRuleEditor$1$1$invoke$lambda$5$lambda$4$lambda$3$$inlined$items$default$3
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                                                return invoke(num.intValue());
                                            }

                                            public final Object invoke(int i3) {
                                                return callNumberRuleEditorKt$CallNumberRuleEditor$1$1$invoke$lambda$5$lambda$4$lambda$3$$inlined$items$default$1.invoke(list.get(i3));
                                            }
                                        }, ComposableLambdaKt.composableLambdaInstance(-632812321, z5, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallNumberRuleEditorKt$CallNumberRuleEditor$1$1$invoke$lambda$5$lambda$4$lambda$3$$inlined$items$default$4
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(4);
                                            }

                                            @Override // kotlin.jvm.functions.Function4
                                            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                                                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                                                return Unit.INSTANCE;
                                            }

                                            public final void invoke(LazyItemScope lazyItemScope, int i3, Composer composer, int i4) {
                                                int i5;
                                                ComposerKt.sourceInformation(composer, "C152@7074L22:LazyDsl.kt#428nma");
                                                if ((i4 & 6) == 0) {
                                                    i5 = (composer.changed(lazyItemScope) ? 4 : 2) | i4;
                                                } else {
                                                    i5 = i4;
                                                }
                                                if ((i4 & 48) == 0) {
                                                    i5 |= composer.changed(i3) ? 32 : 16;
                                                }
                                                if ((i5 & 147) == 146 && composer.getSkipping()) {
                                                    composer.skipToGroupEnd();
                                                    return;
                                                }
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(-632812321, i5, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:152)");
                                                }
                                                final CallContact callContact = (CallContact) list.get(i3);
                                                composer.startReplaceGroup(757705415);
                                                final boolean zContains = callNumberDraft.getKeys().contains(callContact.getKey());
                                                final boolean z6 = !CallNumberRuleEditorKt.CallNumberRuleEditor$lambda$26(mutableState2) && (zContains || callNumberDraft.getKeys().size() < 100);
                                                final MutableState mutableState8 = mutableState5;
                                                final CallNumberDraft callNumberDraft2 = callNumberDraft;
                                                final MutableState mutableState9 = mutableState6;
                                                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-254562517, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallNumberRuleEditorKt$CallNumberRuleEditor$1$1$1$2$1$10$1
                                                    @Override // kotlin.jvm.functions.Function3
                                                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                                                        invoke(columnScope, composer2, num.intValue());
                                                        return Unit.INSTANCE;
                                                    }

                                                    public final void invoke(ColumnScope GroupCard, Composer composer2, int i6) {
                                                        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                                                        if ((i6 & 17) == 16 && composer2.getSkipping()) {
                                                            composer2.skipToGroupEnd();
                                                            return;
                                                        }
                                                        if (ComposerKt.isTraceInProgress()) {
                                                            ComposerKt.traceEventStart(-254562517, i6, -1, "com.wangzan101.mika.calls.ui.CallNumberRuleEditor.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CallNumberRuleEditor.kt:192)");
                                                        }
                                                        Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                                        boolean z7 = zContains;
                                                        boolean z8 = z6;
                                                        Role roleM5590boximpl = Role.m5590boximpl(Role.INSTANCE.m5598getCheckboxo7Vup1c());
                                                        composer2.startReplaceGroup(-1224400529);
                                                        boolean zChanged = composer2.changed(mutableState8) | composer2.changedInstance(callNumberDraft2) | composer2.changed(callContact);
                                                        final CallNumberDraft callNumberDraft3 = callNumberDraft2;
                                                        final CallContact callContact2 = callContact;
                                                        final MutableState<String> mutableState10 = mutableState8;
                                                        final MutableState<Boolean> mutableState11 = mutableState9;
                                                        Object objRememberedValue = composer2.rememberedValue();
                                                        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                                            objRememberedValue = (Function1) new Function1<Boolean, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallNumberRuleEditorKt$CallNumberRuleEditor$1$1$1$2$1$10$1$1$1
                                                                @Override // kotlin.jvm.functions.Function1
                                                                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                                                                    invoke(bool.booleanValue());
                                                                    return Unit.INSTANCE;
                                                                }

                                                                public final void invoke(boolean z9) {
                                                                    mutableState10.setValue(callNumberDraft3.toggle(callContact2.getNumber()));
                                                                    CallNumberRuleEditorKt.CallNumberRuleEditor$lambda$30(mutableState11, false);
                                                                }
                                                            };
                                                            composer2.updateRememberedValue(objRememberedValue);
                                                        }
                                                        composer2.endReplaceGroup();
                                                        Modifier modifierM684paddingVpY3zN4 = PaddingKt.m684paddingVpY3zN4(SizeKt.m716heightInVpY3zN4$default(ToggleableKt.m941toggleableXHw0xAI(modifierFillMaxWidth$default, z7, z8, roleM5590boximpl, (Function1) objRememberedValue), Dp.m6302constructorimpl(52), 0.0f, 2, null), Dp.m6302constructorimpl(16), Dp.m6302constructorimpl(8));
                                                        Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                                        Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(12));
                                                        boolean z9 = zContains;
                                                        boolean z10 = z6;
                                                        CallContact callContact3 = callContact;
                                                        ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                                                        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, centerVertically, composer2, 54);
                                                        ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                                        CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                                                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierM684paddingVpY3zN4);
                                                        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                                        ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                                        if (!(composer2.getApplier() instanceof Applier)) {
                                                            ComposablesKt.invalidApplier();
                                                        }
                                                        composer2.startReusableNode();
                                                        if (composer2.getInserting()) {
                                                            composer2.createNode(constructor);
                                                        } else {
                                                            composer2.useNode();
                                                        }
                                                        Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composer2);
                                                        Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                                        Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                                        if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                                            composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                                            composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                                        }
                                                        Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                                                        ComposerKt.sourceInformationMarkerStart(composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                                                        Modifier modifierWeight$default = RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.INSTANCE, 1.0f, false, 2, null);
                                                        ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                                                        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
                                                        ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                                        int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                                        CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                                                        Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierWeight$default);
                                                        Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                                        ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                                        if (!(composer2.getApplier() instanceof Applier)) {
                                                            ComposablesKt.invalidApplier();
                                                        }
                                                        composer2.startReusableNode();
                                                        if (composer2.getInserting()) {
                                                            composer2.createNode(constructor2);
                                                        } else {
                                                            composer2.useNode();
                                                        }
                                                        Composer composerM3335constructorimpl2 = Updater.m3335constructorimpl(composer2);
                                                        Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                                        Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                                        if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                                                            composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                                                            composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                                                        }
                                                        Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                                                        ComposerKt.sourceInformationMarkerStart(composer2, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                                                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                                        composer2.startReplaceGroup(200619573);
                                                        if (!StringsKt.isBlank(callContact3.getName()) && !Intrinsics.areEqual(callContact3.getName(), callContact3.getNumber())) {
                                                            TextKt.m2375Text4IGK_g(callContact3.getName(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodyMedium(), composer2, 0, 0, 65534);
                                                        }
                                                        composer2.endReplaceGroup();
                                                        TextKt.m2375Text4IGK_g("\u2066" + callContact3.getNumber() + "\u2069", (Modifier) null, MikaTheme.INSTANCE.getColors(composer2, 6).getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodyMedium(), composer2, 0, 0, 65530);
                                                        ComposerKt.sourceInformationMarkerEnd(composer2);
                                                        composer2.endNode();
                                                        ComposerKt.sourceInformationMarkerEnd(composer2);
                                                        ComposerKt.sourceInformationMarkerEnd(composer2);
                                                        ComposerKt.sourceInformationMarkerEnd(composer2);
                                                        CheckboxKt.Checkbox(z9, null, null, z10, null, null, composer2, 48, 52);
                                                        ComposerKt.sourceInformationMarkerEnd(composer2);
                                                        composer2.endNode();
                                                        ComposerKt.sourceInformationMarkerEnd(composer2);
                                                        ComposerKt.sourceInformationMarkerEnd(composer2);
                                                        ComposerKt.sourceInformationMarkerEnd(composer2);
                                                        if (ComposerKt.isTraceInProgress()) {
                                                            ComposerKt.traceEventEnd();
                                                        }
                                                    }
                                                }, composer, 54), composer, 48, 1);
                                                composer.endReplaceGroup();
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                }
                                            }
                                        }));
                                    }
                                }
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Object invoke$lambda$5$lambda$4$lambda$3$lambda$1(CallContact it) {
                                Intrinsics.checkNotNullParameter(it, "it");
                                return it.getId() + "/" + it.getKey();
                            }

                            public final void invoke(BoxScope PageBackground, Composer composer, int i) {
                                Intrinsics.checkNotNullParameter(PageBackground, "$this$PageBackground");
                                if ((i & 17) == 16 && composer.getSkipping()) {
                                    composer.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1165023829, i, -1, "com.wangzan101.mika.calls.ui.CallNumberRuleEditor.<anonymous>.<anonymous> (CallNumberRuleEditor.kt:76)");
                                }
                                Modifier modifierImePadding = WindowInsetsPadding_androidKt.imePadding(WindowInsetsPadding_androidKt.navigationBarsPadding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null)));
                                String str = this.$title;
                                Function0<Unit> function0 = this.$close;
                                final boolean z = this.$personal;
                                final MutableState<IncomingScope> mutableState = this.$mode$delegate;
                                final CallNumberDraft callNumberDraft = this.$draft;
                                final boolean z2 = this.$strangers;
                                final CallContacts callContacts = this.$permission;
                                final boolean z3 = this.$showTypes;
                                final MutableState<Set<IncomingCallType>> mutableState2 = this.$types$delegate;
                                final MutableIntState mutableIntState = this.$seconds$delegate;
                                final boolean z4 = this.$showNumbers;
                                final MutableState<Boolean> mutableState3 = this.$manual$delegate;
                                final MutableState<String> mutableState4 = this.$text$delegate;
                                final CallContacts callContacts2 = this.$contacts;
                                final MutableState<String> mutableState5 = this.$query$delegate;
                                final List<CallContact> list = this.$visible;
                                CoroutineScope coroutineScope = this.$scope;
                                Function5<IncomingScope, Set<String>, Set<? extends IncomingCallType>, Integer, Continuation<? super Boolean>, Object> function5 = this.$onSave;
                                Function0<Unit> function1 = this.$onDismiss;
                                final MutableState<Boolean> mutableState6 = this.$busy$delegate;
                                final MutableState<Boolean> mutableState7 = this.$saveFailed$delegate;
                                final int i2 = this.$min;
                                final int i3 = this.$max;
                                ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
                                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierImePadding);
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
                                ControlsKt.m9138TopBar6oU6zVQ(str, MikaIcons.INSTANCE.getBack(), function0, StringResources_androidKt.stringResource(R.string.calls_cancel, composer, 0), false, ComposableLambdaKt.rememberComposableLambda(1754011325, true, new CallNumberRuleEditorKt$CallNumberRuleEditor$1$1$1$1(callNumberDraft, z3, callContacts, coroutineScope, function5, mutableState, mutableState2, mutableIntState, function1, mutableState6, mutableState7), composer, 54), null, 0L, 0L, null, composer, 196656, 976);
                                composer.startReplaceGroup(1743438310);
                                if (CallNumberRuleEditorKt.CallNumberRuleEditor$lambda$29(mutableState7)) {
                                    RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.calls_action_failed, composer, 0), null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getError(), composer, 0, 2);
                                }
                                composer.endReplaceGroup();
                                PaddingValues paddingValuesM677PaddingValuesYgX7TsA = PaddingKt.m677PaddingValuesYgX7TsA(MikaSpace.INSTANCE.m9246getPageD9Ej5fM(), Dp.m6302constructorimpl(10));
                                Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(8));
                                composer.startReplaceGroup(-1224400529);
                                boolean zChanged = composer.changed(z) | composer.changed(mutableState) | composer.changedInstance(callNumberDraft) | composer.changed(z2) | composer.changedInstance(callContacts) | composer.changed(z3) | composer.changed(mutableState2) | composer.changed(mutableIntState) | composer.changed(z4) | composer.changed(mutableState3) | composer.changed(mutableState4) | composer.changedInstance(callContacts2) | composer.changed(mutableState5) | composer.changedInstance(list);
                                Object objRememberedValue = composer.rememberedValue();
                                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallNumberRuleEditorKt$CallNumberRuleEditor$1$1$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return CallNumberRuleEditorKt.AnonymousClass1.C01471.invoke$lambda$5$lambda$4$lambda$3(z, z3, z4, callNumberDraft, callContacts2, list, mutableState, z2, callContacts, mutableState6, mutableState2, mutableIntState, i2, i3, mutableState3, mutableState4, mutableState7, mutableState5, (LazyListScope) obj);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue);
                                }
                                composer.endReplaceGroup();
                                LazyDslKt.LazyColumn(null, null, paddingValuesM677PaddingValuesYgX7TsA, false, horizontalOrVerticalM563spacedBy0680j_4, null, null, false, (Function1) objRememberedValue, composer, 24960, 235);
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

                        /* JADX WARN: Code duplicated, block: B:62:0x0136  */
                        public final void invoke(Composer composer3, int i7) throws IOException {
                            if ((i7 & 3) == 2 && composer3.getSkipping()) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-2076034775, i7, -1, "com.wangzan101.mika.calls.ui.CallNumberRuleEditor.<anonymous> (CallNumberRuleEditor.kt:65)");
                            }
                            composer3.startReplaceGroup(2090374725);
                            boolean z7 = true;
                            CallContacts callContactsRememberCallContacts = (!z2 || CallNumberRuleEditorKt.CallNumberRuleEditor$lambda$19(mutableState4)) ? null : CallContactsKt.rememberCallContacts(false, composer3, 0, 1);
                            composer3.endReplaceGroup();
                            composer3.startReplaceGroup(2090377480);
                            CallContacts callContactsRememberCallContacts2 = z4 ? CallContactsKt.rememberCallContacts(false, composer3, 6, 0) : null;
                            composer3.endReplaceGroup();
                            List<CallContact> rows = callContactsRememberCallContacts != null ? callContactsRememberCallContacts.getRows() : null;
                            String strCallNumberRuleEditor$lambda$23 = CallNumberRuleEditorKt.CallNumberRuleEditor$lambda$23(mutableState5);
                            composer3.startReplaceGroup(-1633490746);
                            boolean zChanged2 = composer3.changed(rows) | composer3.changed(strCallNumberRuleEditor$lambda$23);
                            MutableState<String> mutableState8 = mutableState5;
                            ArrayList arrayListRememberedValue = composer3.rememberedValue();
                            if (zChanged2 || arrayListRememberedValue == Composer.INSTANCE.getEmpty()) {
                                String string = StringsKt.trim((CharSequence) CallNumberRuleEditorKt.CallNumberRuleEditor$lambda$23(mutableState8)).toString();
                                StringBuilder sb = new StringBuilder();
                                int length = string.length();
                                for (int i8 = 0; i8 < length; i8++) {
                                    char cCharAt = string.charAt(i8);
                                    if (Character.isDigit(cCharAt)) {
                                        sb.append(cCharAt);
                                    }
                                }
                                String string2 = sb.toString();
                                List<CallContact> rows2 = callContactsRememberCallContacts != null ? callContactsRememberCallContacts.getRows() : null;
                                if (rows2 == null) {
                                    rows2 = CollectionsKt.emptyList();
                                }
                                ArrayList arrayList = new ArrayList();
                                for (Object obj : rows2) {
                                    CallContact callContact = (CallContact) obj;
                                    if (StringsKt.contains(callContact.getName(), string, z7) || StringsKt.contains$default((CharSequence) callContact.getNumber(), (CharSequence) string, false, 2, (Object) null)) {
                                        arrayList.add(obj);
                                        break;
                                    }
                                    String str = string2;
                                    if (str.length() > 0) {
                                        int i9 = 0;
                                        while (true) {
                                            if (i9 >= string.length()) {
                                                if (!StringsKt.contains$default((CharSequence) callContact.getKey(), (CharSequence) str, false, 2, (Object) null)) {
                                                    break;
                                                }
                                                arrayList.add(obj);
                                                break;
                                                break;
                                            }
                                            char cCharAt2 = string.charAt(i9);
                                            if (!Character.isDigit(cCharAt2) && !StringsKt.contains$default((CharSequence) "+ ().-", cCharAt2, false, 2, (Object) null)) {
                                                break;
                                            } else {
                                                i9++;
                                            }
                                        }
                                    }
                                    z7 = true;
                                }
                                arrayListRememberedValue = arrayList;
                                composer3.updateRememberedValue(arrayListRememberedValue);
                            }
                            composer3.endReplaceGroup();
                            SurfacesKt.PageBackground(null, ComposableLambdaKt.rememberComposableLambda(-1165023829, true, new C01471(strStringResource, function0, z, mutableState2, callNumberDraft, z4, callContactsRememberCallContacts2, z6, mutableState3, mutableIntState, z2, mutableState4, mutableState, callContactsRememberCallContacts, mutableState5, (List) arrayListRememberedValue, coroutineScope, onSave, onDismiss, mutableState6, mutableState7, i6, i5), composer3, 54), composer3, 48, 1);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer2, 54), composer2, 432, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    composer2 = composerStartRestartGroup;
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.calls.ui.CallNumberRuleEditorKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CallNumberRuleEditorKt.CallNumberRuleEditor$lambda$33(config, z, onDismiss, onSave, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final String CallNumberRuleEditor$lambda$2(MutableState<String> mutableState) {
                return mutableState.getValue();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final MutableState CallNumberRuleEditor$lambda$1$lambda$0(boolean z, CallConfig callConfig) {
                return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.joinToString$default(CollectionsKt.sorted(z ? callConfig.getBypassIncomingNumbers() : callConfig.getAllowedIncomingNumbers()), StringUtils.LF, null, null, 0, null, null, 62, null), null, 2, null);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final MutableState CallNumberRuleEditor$lambda$6$lambda$5(CallConfig callConfig) {
                return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(callConfig.getIncomingScope(), null, 2, null);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final IncomingScope CallNumberRuleEditor$lambda$7(MutableState<IncomingScope> mutableState) {
                return mutableState.getValue();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final MutableState CallNumberRuleEditor$lambda$10$lambda$9(CallConfig callConfig) {
                return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(callConfig.getAllowedCallTypes(), null, 2, null);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Set<IncomingCallType> CallNumberRuleEditor$lambda$11(MutableState<Set<IncomingCallType>> mutableState) {
                return mutableState.getValue();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final MutableIntState CallNumberRuleEditor$lambda$14$lambda$13(CallConfig callConfig, int i, int i2) {
                return SnapshotIntStateKt.mutableIntStateOf(RangesKt.coerceIn(callConfig.getAutoAnswerDelaySeconds(), i, i2));
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final int CallNumberRuleEditor$lambda$15(MutableIntState mutableIntState) {
                return mutableIntState.getIntValue();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final MutableState CallNumberRuleEditor$lambda$18$lambda$17() {
                return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final boolean CallNumberRuleEditor$lambda$19(MutableState<Boolean> mutableState) {
                return mutableState.getValue().booleanValue();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void CallNumberRuleEditor$lambda$20(MutableState<Boolean> mutableState, boolean z) {
                mutableState.setValue(Boolean.valueOf(z));
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final MutableState CallNumberRuleEditor$lambda$22$lambda$21() {
                return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final String CallNumberRuleEditor$lambda$23(MutableState<String> mutableState) {
                return mutableState.getValue();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final boolean CallNumberRuleEditor$lambda$26(MutableState<Boolean> mutableState) {
                return mutableState.getValue().booleanValue();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void CallNumberRuleEditor$lambda$27(MutableState<Boolean> mutableState, boolean z) {
                mutableState.setValue(Boolean.valueOf(z));
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final boolean CallNumberRuleEditor$lambda$29(MutableState<Boolean> mutableState) {
                return mutableState.getValue().booleanValue();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void CallNumberRuleEditor$lambda$30(MutableState<Boolean> mutableState, boolean z) {
                mutableState.setValue(Boolean.valueOf(z));
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit CallNumberRuleEditor$lambda$32$lambda$31(Function0 function0, MutableState mutableState) {
                if (!CallNumberRuleEditor$lambda$26(mutableState)) {
                    function0.invoke();
                }
                return Unit.INSTANCE;
            }
        }

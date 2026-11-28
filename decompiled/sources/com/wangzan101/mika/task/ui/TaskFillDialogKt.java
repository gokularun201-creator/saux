package com.wangzan101.mika.task.ui;

import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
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
import androidx.compose.ui.window.DialogProperties;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.screen.uistate.PageDialog;
import com.wangzan101.mika.settings.TaskTemplate;
import com.wangzan101.mika.ui.components.DialogKt;
import com.wangzan101.mika.ui.components.TextFieldsKt;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import com.wangzan101.mika.ui.theme.MikaTheme;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: TaskFillDialog.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \u001a?\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\bH\u0001¢\u0006\u0002\u0010\t¨\u0006\n²\u0006\u0010\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\fX\u008a\u008e\u0002"}, d2 = {"TaskFillDialog", "", TerminalActivity.EXTRA_TITLE, "", PageDialog.PROMPT, "onDismiss", "Lkotlin/Function0;", "onFill", "Lkotlin/Function1;", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "app_release", "values", ""}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class TaskFillDialogKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TaskFillDialog$lambda$7(String str, String str2, Function0 function0, Function1 function1, int i, Composer composer, int i2) {
        TaskFillDialog(str, str2, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void TaskFillDialog(final String title, final String prompt, final Function0<Unit> onDismiss, final Function1<? super String, Unit> onFill, Composer composer, final int i) {
        int i2;
        boolean z;
        Composer composer2;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(prompt, "prompt");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(onFill, "onFill");
        Composer composerStartRestartGroup = composer.startRestartGroup(459129391);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(title) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(prompt) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onDismiss) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onFill) ? 2048 : 1024;
        }
        int i3 = i2;
        if ((i3 & 1171) != 1170 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(459129391, i3, -1, "com.wangzan101.mika.task.ui.TaskFillDialog (TaskFillDialog.kt:25)");
            }
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean z2 = (i3 & 112) == 32;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z2 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = TaskTemplate.INSTANCE.fields(prompt);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            List list = (List) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            final List listTake = CollectionsKt.take(list, 12);
            Object[] objArr = {prompt};
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(listTake);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.task.ui.TaskFillDialogKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TaskFillDialogKt.TaskFillDialog$lambda$3$lambda$2(listTake);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            MutableState mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr, (Saver) null, (String) null, (Function0) objRememberedValue2, composerStartRestartGroup, 0, 6);
            if (list.size() <= 12) {
                List<String> listTaskFillDialog$lambda$4 = TaskFillDialog$lambda$4(mutableState);
                if (!(listTaskFillDialog$lambda$4 instanceof Collection) || !listTaskFillDialog$lambda$4.isEmpty()) {
                    Iterator<T> it = listTaskFillDialog$lambda$4.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (StringsKt.isBlank((String) it.next())) {
                                z = false;
                            }
                        }
                    }
                }
                z = true;
            } else {
                z = false;
            }
            composer2 = composerStartRestartGroup;
            DialogKt.MikaDialog(onDismiss, null, ComposableLambdaKt.rememberComposableLambda(-1048109850, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.TaskFillDialogKt.TaskFillDialog.1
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
                        ComposerKt.traceEventStart(-1048109850, i4, -1, "com.wangzan101.mika.task.ui.TaskFillDialog.<anonymous> (TaskFillDialog.kt:32)");
                    }
                    TextKt.m2375Text4IGK_g(title, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(1436953861, true, new AnonymousClass2(listTake, list, mutableState), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-372949724, true, new AnonymousClass3(prompt, listTake, mutableState, onFill, z), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(2112113987, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.TaskFillDialogKt.TaskFillDialog.4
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
                        ComposerKt.traceEventStart(2112113987, i4, -1, "com.wangzan101.mika.task.ui.TaskFillDialog.<anonymous> (TaskFillDialog.kt:55)");
                    }
                    ButtonKt.TextButton(onDismiss, null, false, null, null, null, null, null, null, ComposableSingletons$TaskFillDialogKt.INSTANCE.getLambda$698939750$app_release(), composer3, LZMA2Options.DICT_SIZE_MAX, 510);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), new DialogProperties(false, false, false, 5, (DefaultConstructorMarker) null), composer2, ((i3 >> 6) & 14) | 1797504, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.task.ui.TaskFillDialogKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TaskFillDialogKt.TaskFillDialog$lambda$7(title, prompt, onDismiss, onFill, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState TaskFillDialog$lambda$3$lambda$2(List list) {
        int size = list.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList.add("");
        }
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(arrayList, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<String> TaskFillDialog$lambda$4(MutableState<List<String>> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.ui.TaskFillDialogKt$TaskFillDialog$2, reason: invalid class name */
    /* JADX INFO: compiled from: TaskFillDialog.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass2 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ List<String> $fields;
        final /* synthetic */ MutableState<List<String>> $values$delegate;
        final /* synthetic */ List<String> $visibleFields;

        AnonymousClass2(List<String> list, List<String> list2, MutableState<List<String>> mutableState) {
            this.$visibleFields = list;
            this.$fields = list2;
            this.$values$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$3$lambda$2$lambda$1(MutableState mutableState, int i, String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            List mutableList = CollectionsKt.toMutableList((Collection) TaskFillDialogKt.TaskFillDialog$lambda$4(mutableState));
            mutableList.set(i, text);
            TaskFillDialogKt.TaskFillDialog$lambda$5(mutableState, mutableList);
            return Unit.INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r14v0 */
        /* JADX WARN: Type inference failed for: r14v1, types: [boolean, int] */
        /* JADX WARN: Type inference failed for: r14v3 */
        /* JADX WARN: Type inference failed for: r28v1 */
        /* JADX WARN: Type inference failed for: r28v2 */
        public final void invoke(Composer composer, int i) {
            Composer composer2 = composer;
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1436953861, i, -1, "com.wangzan101.mika.task.ui.TaskFillDialog.<anonymous> (TaskFillDialog.kt:34)");
            }
            int i2 = 0;
            ?? r14 = 1;
            Modifier modifierVerticalScroll$default = ScrollKt.verticalScroll$default(Modifier.INSTANCE, ScrollKt.rememberScrollState(0, composer2, 0, 1), false, null, false, 14, null);
            List<String> list = this.$visibleFields;
            List<String> list2 = this.$fields;
            final MutableState<List<String>> mutableState = this.$values$delegate;
            ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierVerticalScroll$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer2.createNode(constructor);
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
            ComposerKt.sourceInformationMarkerStart(composer2, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            composer2.startReplaceGroup(-1121737270);
            final int i3 = 0;
            for (Object obj : list) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                final String str = (String) obj;
                String str2 = (String) TaskFillDialogKt.TaskFillDialog$lambda$4(mutableState).get(i3);
                Modifier modifierTestTag = TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, r14, null), 0.0f, Dp.m6302constructorimpl(i3 == 0 ? i2 : 8), 0.0f, 0.0f, 13, null), "task-fill-" + i3);
                composer2.startReplaceGroup(-1633490746);
                boolean zChanged = composer2.changed(mutableState) | composer2.changed(i3);
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.task.ui.TaskFillDialogKt$TaskFillDialog$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return TaskFillDialogKt.AnonymousClass2.invoke$lambda$4$lambda$3$lambda$2$lambda$1(mutableState, i3, (String) obj2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                TextFieldsKt.MikaTextField(str2, (Function1<? super String, Unit>) objRememberedValue, modifierTestTag, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(1542137183, r14, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.TaskFillDialogKt$TaskFillDialog$2$1$1$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                        invoke(composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i5) {
                        if ((i5 & 3) == 2 && composer3.getSkipping()) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1542137183, i5, -1, "com.wangzan101.mika.task.ui.TaskFillDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TaskFillDialog.kt:38)");
                        }
                        TextKt.m2375Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer2, 54), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, false, 4, 0, composer, 1572864, 100663296, 786360);
                composer2 = composer;
                i3 = i4;
                list2 = list2;
                r14 = r14 == true ? 1 : 0;
                mutableState = mutableState;
                i2 = 0;
            }
            composer.endReplaceGroup();
            composer.startReplaceGroup(-1121722805);
            if (list2.size() > 12) {
                TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.task_fields_too_many, new Object[]{12}, composer, 0), (Modifier) null, MikaTheme.INSTANCE.getColors(composer, 6).getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131066);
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

    /* JADX INFO: renamed from: com.wangzan101.mika.task.ui.TaskFillDialogKt$TaskFillDialog$3, reason: invalid class name */
    /* JADX INFO: compiled from: TaskFillDialog.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass3 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ boolean $complete;
        final /* synthetic */ Function1<String, Unit> $onFill;
        final /* synthetic */ String $prompt;
        final /* synthetic */ MutableState<List<String>> $values$delegate;
        final /* synthetic */ List<String> $visibleFields;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass3(String str, List<String> list, MutableState<List<String>> mutableState, Function1<? super String, Unit> function1, boolean z) {
            this.$prompt = str;
            this.$visibleFields = list;
            this.$values$delegate = mutableState;
            this.$onFill = function1;
            this.$complete = z;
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
                ComposerKt.traceEventStart(-372949724, i, -1, "com.wangzan101.mika.task.ui.TaskFillDialog.<anonymous> (TaskFillDialog.kt:49)");
            }
            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "task-fill-apply");
            composer.startReplaceGroup(-1224400529);
            boolean zChanged = composer.changed(this.$prompt) | composer.changedInstance(this.$visibleFields) | composer.changed(this.$values$delegate) | composer.changed(this.$onFill);
            final String str = this.$prompt;
            final List<String> list = this.$visibleFields;
            final Function1<String, Unit> function1 = this.$onFill;
            final MutableState<List<String>> mutableState = this.$values$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.task.ui.TaskFillDialogKt$TaskFillDialog$3$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TaskFillDialogKt.AnonymousClass3.invoke$lambda$1$lambda$0(str, list, function1, mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, modifierTestTag, this.$complete, null, null, null, null, null, null, ComposableSingletons$TaskFillDialogKt.INSTANCE.m8945getLambda$1786123961$app_release(), composer, 805306416, TarConstants.SPARSELEN_GNU_SPARSE);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(String str, List list, Function1 function1, MutableState mutableState) {
            String strRender = TaskTemplate.INSTANCE.render(str, MapsKt.toMap(CollectionsKt.zip(list, TaskFillDialogKt.TaskFillDialog$lambda$4(mutableState))));
            if (strRender != null) {
                function1.invoke(strRender);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TaskFillDialog$lambda$5(MutableState<List<String>> mutableState, List<String> list) {
        mutableState.setValue(list);
    }
}

package com.wangzan101.mika.skills.ui;

import android.content.Context;
import android.content.Intent;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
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
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotMutationPolicy;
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
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.learn.knowledge.AppKnowledgeStage;
import com.wangzan101.mika.core.learn.knowledge.FrontMatter;
import com.wangzan101.mika.core.learn.skills.SkillImport;
import com.wangzan101.mika.core.screen.uistate.UiStates;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.memory.ui.AppKnowledgeRow;
import com.wangzan101.mika.memory.ui.MemoryViewModel;
import com.wangzan101.mika.memory.ui.SkillRow;
import com.wangzan101.mika.memory.ui.SkillsUi;
import com.wangzan101.mika.ui.components.ActionSheetKt;
import com.wangzan101.mika.ui.components.DialogKt;
import com.wangzan101.mika.ui.components.KeyboardDismissKt;
import com.wangzan101.mika.ui.components.PagePartsKt;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.SheetAction;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.components.TextFieldsKt;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.ui.theme.MikaType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: SkillsSection.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u001a5\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\tH\u0001¢\u0006\u0002\u0010\n\u001a;\u0010\u000b\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00072\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\tH\u0003¢\u0006\u0002\u0010\u0011\u001a\u001d\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u0007H\u0003¢\u0006\u0002\u0010\u0015\u001a\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0017H\u0000\u001a6\u0010\u0019\u001a\u00020\u00012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00170\u001b2\u0006\u0010\u000f\u001a\u00020\u00072\u0011\u0010\u001c\u001a\r\u0012\u0004\u0012\u00020\u00010\t¢\u0006\u0002\b\u001dH\u0003¢\u0006\u0002\u0010\u001e¨\u0006\u001f²\u0006\f\u0010 \u001a\u0004\u0018\u00010\u0017X\u008a\u008e\u0002²\u0006\f\u0010!\u001a\u0004\u0018\u00010\u0014X\u008a\u008e\u0002²\u0006\f\u0010\"\u001a\u0004\u0018\u00010\u0014X\u008a\u008e\u0002²\u0006\n\u0010#\u001a\u00020\u0007X\u008a\u008e\u0002²\u0006\n\u0010$\u001a\u00020\u0017X\u008a\u008e\u0002²\u0006\f\u0010%\u001a\u0004\u0018\u00010\u0017X\u008a\u008e\u0002²\u0006\n\u0010$\u001a\u00020\u0017X\u008a\u008e\u0002"}, d2 = {"SkillsSection", "", "vm", "Lcom/wangzan101/mika/memory/ui/MemoryViewModel;", "ui", "Lcom/wangzan101/mika/memory/ui/SkillsUi;", "pending", "", "onMarket", "Lkotlin/Function0;", "(Lcom/wangzan101/mika/memory/ui/MemoryViewModel;Lcom/wangzan101/mika/memory/ui/SkillsUi;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "AppKnowledgeItem", "row", "Lcom/wangzan101/mika/memory/ui/AppKnowledgeRow;", "first", UiStates.EXPANDED, "onToggle", "(Lcom/wangzan101/mika/memory/ui/MemoryViewModel;Lcom/wangzan101/mika/memory/ui/AppKnowledgeRow;ZZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "SkillBody", "r", "Lcom/wangzan101/mika/memory/ui/SkillRow;", "(Lcom/wangzan101/mika/memory/ui/SkillRow;ZLandroidx/compose/runtime/Composer;I)V", "skillPreviewBody", "", "markdown", "ChangesAndText", "changed", "", "content", "Landroidx/compose/runtime/Composable;", "(Ljava/util/List;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "app_release", "viewing", "editing", "acting", "importing", "text", "problem"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SkillsSectionKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppKnowledgeItem$lambda$43(MemoryViewModel memoryViewModel, AppKnowledgeRow appKnowledgeRow, boolean z, boolean z2, Function0 function0, int i, Composer composer, int i2) {
        AppKnowledgeItem(memoryViewModel, appKnowledgeRow, z, z2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChangesAndText$lambda$45(List list, boolean z, Function2 function2, int i, Composer composer, int i2) {
        ChangesAndText(list, z, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChangesAndText$lambda$48(List list, boolean z, Function2 function2, int i, Composer composer, int i2) {
        ChangesAndText(list, z, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SkillBody$lambda$44(SkillRow skillRow, boolean z, int i, Composer composer, int i2) {
        SkillBody(skillRow, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SkillsSection$lambda$41(MemoryViewModel memoryViewModel, SkillsUi skillsUi, boolean z, Function0 function0, int i, int i2, Composer composer, int i3) {
        SkillsSection(memoryViewModel, skillsUi, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0298  */
    /* JADX WARN: Code duplicated, block: B:104:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:105:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:108:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:110:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:113:0x031d  */
    /* JADX WARN: Code duplicated, block: B:115:0x0325  */
    /* JADX WARN: Code duplicated, block: B:118:0x0352  */
    /* JADX WARN: Code duplicated, block: B:120:0x036e  */
    /* JADX WARN: Code duplicated, block: B:122:0x0376  */
    /* JADX WARN: Code duplicated, block: B:124:0x0395  */
    /* JADX WARN: Code duplicated, block: B:127:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:129:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:132:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:136:0x041c  */
    /* JADX WARN: Code duplicated, block: B:138:0x042e  */
    /* JADX WARN: Code duplicated, block: B:139:0x043a  */
    /* JADX WARN: Code duplicated, block: B:142:0x0453  */
    /* JADX WARN: Code duplicated, block: B:145:0x0471  */
    /* JADX WARN: Code duplicated, block: B:147:0x04d5  */
    /* JADX WARN: Code duplicated, block: B:151:0x04e7  */
    /* JADX WARN: Code duplicated, block: B:153:0x04f8  */
    /* JADX WARN: Code duplicated, block: B:155:0x0500  */
    /* JADX WARN: Code duplicated, block: B:158:0x0521  */
    /* JADX WARN: Code duplicated, block: B:159:0x052c  */
    /* JADX WARN: Code duplicated, block: B:163:0x0583  */
    /* JADX WARN: Code duplicated, block: B:167:0x058e  */
    /* JADX WARN: Code duplicated, block: B:171:0x01b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:173:0x0256 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:175:0x0241 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:177:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x0091  */
    /* JADX WARN: Code duplicated, block: B:52:0x0096  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:59:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:68:0x0108  */
    /* JADX WARN: Code duplicated, block: B:71:0x0124  */
    /* JADX WARN: Code duplicated, block: B:74:0x014f  */
    /* JADX WARN: Code duplicated, block: B:76:0x0167  */
    /* JADX WARN: Code duplicated, block: B:80:0x019e  */
    /* JADX WARN: Code duplicated, block: B:82:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:86:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:87:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:89:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:92:0x0247  */
    /* JADX WARN: Code duplicated, block: B:97:0x0265  */
    public static final void SkillsSection(final MemoryViewModel vm, final SkillsUi ui, final boolean z, Function0<Unit> function0, Composer composer, final int i, final int i2) {
        int i3;
        Function0<Unit> function1;
        Function0<Unit> function2;
        Object objRememberedValue;
        final MutableState mutableState;
        Object objRememberedValue2;
        MutableState mutableState2;
        Object objRememberedValue3;
        final MutableState mutableState3;
        Object objRememberedValue4;
        final MutableState mutableState4;
        final Context context;
        ArrayList arrayList;
        ArrayList arrayList2;
        final SkillRow skillRowSkillsSection$lambda$9;
        int i4;
        SkillRow skillRowSkillsSection$lambda$6;
        boolean zChanged;
        Object objRememberedValue5;
        Object objRememberedValue6;
        final MutableState mutableState5;
        Object objRememberedValue7;
        SnapshotMutationPolicy snapshotMutationPolicy;
        int i5;
        Object objRememberedValue8;
        Object objRememberedValue9;
        int i6;
        int i7;
        boolean zChangedInstance;
        Object objRememberedValue10;
        boolean zChangedInstance2;
        Object objRememberedValue11;
        SheetAction sheetAction;
        boolean zChangedInstance3;
        Object objRememberedValue12;
        Object objRememberedValue13;
        boolean zChangedInstance4;
        Object objRememberedValue14;
        ArrayList arrayList3;
        ArrayList arrayList4;
        Object objRememberedValue15;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(ui, "ui");
        Composer composerStartRestartGroup = composer.startRestartGroup(1349912560);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(vm) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(ui) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? 256 : 128;
        }
        int i8 = i2 & 8;
        if (i8 == 0) {
            if ((i & 3072) == 0) {
                function1 = function0;
                i3 |= composerStartRestartGroup.changedInstance(function1) ? 2048 : 1024;
            }
            if ((i3 & 1171) == 1170 || !composerStartRestartGroup.getSkipping()) {
                if (i8 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue15 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue15 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue15 = new Function0() { // from class: com.wangzan101.mika.skills.ui.SkillsSectionKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue15);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function2 = (Function0) objRememberedValue15;
                } else {
                    function2 = function1;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1349912560, i3, -1, "com.wangzan101.mika.skills.ui.SkillsSection (SkillsSection.kt:53)");
                }
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableState = (MutableState) objRememberedValue;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                mutableState2 = (MutableState) objRememberedValue2;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                mutableState3 = (MutableState) objRememberedValue3;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                mutableState4 = (MutableState) objRememberedValue4;
                composerStartRestartGroup.endReplaceGroup();
                ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume = composerStartRestartGroup.consume(localContext);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                context = (Context) objConsume;
                if (z) {
                    composerStartRestartGroup.startReplaceGroup(1466826099);
                    composerStartRestartGroup.startReplaceGroup(185864249);
                    if (!ui.getDrafts().isEmpty()) {
                        RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.skills_drafts, composerStartRestartGroup, 0), null, composerStartRestartGroup, 0, 2);
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-801613575, true, new AnonymousClass2(ui, mutableState, vm, mutableState2), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    List<AppKnowledgeRow> appKnowledge = ui.getAppKnowledge();
                    arrayList3 = new ArrayList();
                    for (Object obj : appKnowledge) {
                        if (((AppKnowledgeRow) obj).getStage() == AppKnowledgeStage.Draft) {
                            arrayList3.add(obj);
                        }
                    }
                    arrayList4 = arrayList3;
                    if (!arrayList4.isEmpty()) {
                        RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.skills_app_drafts, composerStartRestartGroup, 0), null, composerStartRestartGroup, 0, 2);
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1842495856, true, new AnonymousClass3(arrayList4, vm, mutableState), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(1468488660);
                    RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.skills_mine, composerStartRestartGroup, 0), null, composerStartRestartGroup, 0, 2);
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1281769433, true, new AnonymousClass4(ui, mutableState3, vm, mutableState), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                    RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.skills_get, composerStartRestartGroup, 0), null, composerStartRestartGroup, 0, 2);
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1669991138, true, new AnonymousClass5(function2, mutableState4), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                    List<AppKnowledgeRow> appKnowledge2 = ui.getAppKnowledge();
                    arrayList = new ArrayList();
                    for (Object obj2 : appKnowledge2) {
                        if (((AppKnowledgeRow) obj2).getStage() != AppKnowledgeStage.Draft) {
                            arrayList.add(obj2);
                        }
                    }
                    arrayList2 = arrayList;
                    if (!arrayList2.isEmpty()) {
                        RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.skills_app_knowledge, composerStartRestartGroup, 0), null, composerStartRestartGroup, 0, 2);
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(174986306, true, new AnonymousClass6(arrayList2, vm, mutableState), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                }
                skillRowSkillsSection$lambda$9 = SkillsSection$lambda$9(mutableState3);
                composerStartRestartGroup.startReplaceGroup(185977790);
                if (skillRowSkillsSection$lambda$9 != null) {
                    String display = skillRowSkillsSection$lambda$9.getDisplay();
                    SheetAction[] sheetActionArr = new SheetAction[4];
                    if (Intrinsics.areEqual(SkillsSection$lambda$3(mutableState), skillRowSkillsSection$lambda$9.getId())) {
                        composerStartRestartGroup.startReplaceGroup(1175120755);
                        i7 = R.string.skills_hide_full;
                        i6 = 0;
                    } else {
                        i6 = 0;
                        composerStartRestartGroup.startReplaceGroup(1175122259);
                        i7 = R.string.skills_view_full;
                    }
                    String strStringResource = StringResources_androidKt.stringResource(i7, composerStartRestartGroup, i6);
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    zChangedInstance = composerStartRestartGroup.changedInstance(skillRowSkillsSection$lambda$9);
                    objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue10 = new Function0() { // from class: com.wangzan101.mika.skills.ui.SkillsSectionKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SkillsSectionKt.SkillsSection$lambda$26$lambda$17$lambda$16(skillRowSkillsSection$lambda$9, mutableState);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    sheetActionArr[0] = new SheetAction(strStringResource, null, false, (Function0) objRememberedValue10, 6, null);
                    String strStringResource2 = StringResources_androidKt.stringResource(R.string.skills_share, composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    zChangedInstance2 = composerStartRestartGroup.changedInstance(skillRowSkillsSection$lambda$9) | composerStartRestartGroup.changedInstance(context);
                    objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance2 || objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.skills.ui.SkillsSectionKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SkillsSectionKt.SkillsSection$lambda$26$lambda$19$lambda$18(skillRowSkillsSection$lambda$9, context);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    sheetActionArr[1] = new SheetAction(strStringResource2, null, false, (Function0) objRememberedValue11, 6, null);
                    composerStartRestartGroup.startReplaceGroup(185997097);
                    if (skillRowSkillsSection$lambda$9.getCanRestore()) {
                        String strStringResource3 = StringResources_androidKt.stringResource(R.string.skills_restore_prev, composerStartRestartGroup, 0);
                        composerStartRestartGroup.startReplaceGroup(-1633490746);
                        zChangedInstance4 = composerStartRestartGroup.changedInstance(vm) | composerStartRestartGroup.changedInstance(skillRowSkillsSection$lambda$9);
                        objRememberedValue14 = composerStartRestartGroup.rememberedValue();
                        if (zChangedInstance4 || objRememberedValue14 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue14 = new Function0() { // from class: com.wangzan101.mika.skills.ui.SkillsSectionKt$$ExternalSyntheticLambda9
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SkillsSectionKt.SkillsSection$lambda$26$lambda$21$lambda$20(vm, skillRowSkillsSection$lambda$9);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue14);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        sheetAction = new SheetAction(strStringResource3, null, false, (Function0) objRememberedValue14, 6, null);
                    } else {
                        sheetAction = null;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    sheetActionArr[2] = sheetAction;
                    String strStringResource4 = StringResources_androidKt.stringResource(R.string.confirm_delete, composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    zChangedInstance3 = composerStartRestartGroup.changedInstance(vm) | composerStartRestartGroup.changedInstance(skillRowSkillsSection$lambda$9);
                    objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance3 || objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.skills.ui.SkillsSectionKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SkillsSectionKt.SkillsSection$lambda$26$lambda$23$lambda$22(vm, skillRowSkillsSection$lambda$9);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    sheetActionArr[3] = new SheetAction(strStringResource4, null, true, (Function0) objRememberedValue12, 2, null);
                    List listListOfNotNull = CollectionsKt.listOfNotNull((Object[]) sheetActionArr);
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    objRememberedValue13 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue13 = new Function0() { // from class: com.wangzan101.mika.skills.ui.SkillsSectionKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SkillsSectionKt.SkillsSection$lambda$26$lambda$25$lambda$24(mutableState3);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue13);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    ActionSheetKt.ActionSheet(display, listListOfNotNull, (Function0) objRememberedValue13, composerStartRestartGroup, 384);
                    Unit unit = Unit.INSTANCE;
                    Unit unit2 = Unit.INSTANCE;
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(186008444);
                if (SkillsSection$lambda$12(mutableState4)) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        snapshotMutationPolicy = null;
                        i5 = 2;
                        objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                    } else {
                        snapshotMutationPolicy = null;
                        i5 = 2;
                    }
                    final MutableState mutableState6 = (MutableState) objRememberedValue7;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(snapshotMutationPolicy, snapshotMutationPolicy, i5, snapshotMutationPolicy);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                    }
                    final MutableState mutableState7 = (MutableState) objRememberedValue8;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue9 = new Function0() { // from class: com.wangzan101.mika.skills.ui.SkillsSectionKt$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SkillsSectionKt.SkillsSection$lambda$34$lambda$33(mutableState4);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    i4 = 5004770;
                    DialogKt.MikaDialog((Function0) objRememberedValue9, null, ComposableSingletons$SkillsSectionKt.INSTANCE.getLambda$83425899$app_release(), ComposableLambdaKt.rememberComposableLambda(806716332, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.skills.ui.SkillsSectionKt.SkillsSection.9

                        /* JADX INFO: renamed from: com.wangzan101.mika.skills.ui.SkillsSectionKt$SkillsSection$9$1, reason: invalid class name */
                        /* JADX INFO: compiled from: SkillsSection.kt */
                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                        static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
                            final /* synthetic */ MutableState<String> $problem$delegate;
                            final /* synthetic */ MutableState<String> $text$delegate;

                            AnonymousClass1(MutableState<String> mutableState, MutableState<String> mutableState2) {
                                this.$text$delegate = mutableState;
                                this.$problem$delegate = mutableState2;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$3$lambda$1$lambda$0(MutableState mutableState, MutableState mutableState2, String it) {
                                Intrinsics.checkNotNullParameter(it, "it");
                                SkillsSectionKt.SkillsSection$lambda$29(mutableState, it);
                                SkillsSectionKt.SkillsSection$lambda$32(mutableState2, null);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer, int i) {
                                final MutableState<String> mutableState;
                                if ((i & 3) == 2 && composer.getSkipping()) {
                                    composer.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(34042992, i, -1, "com.wangzan101.mika.skills.ui.SkillsSection.<anonymous>.<anonymous> (SkillsSection.kt:146)");
                                }
                                final MutableState<String> mutableState2 = this.$text$delegate;
                                MutableState<String> mutableState3 = this.$problem$delegate;
                                ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                                Modifier.Companion companion = Modifier.INSTANCE;
                                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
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
                                TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.skills_import_hint, composer, 0), (Modifier) null, MikaTheme.INSTANCE.getColors(composer, 6).getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer, 0, 1572864, 65530);
                                String strSkillsSection$lambda$28 = SkillsSectionKt.SkillsSection$lambda$28(mutableState2);
                                composer.startReplaceGroup(-1633490746);
                                Object objRememberedValue = composer.rememberedValue();
                                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    mutableState = mutableState3;
                                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.skills.ui.SkillsSectionKt$SkillsSection$9$1$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return SkillsSectionKt.AnonymousClass9.AnonymousClass1.invoke$lambda$3$lambda$1$lambda$0(mutableState2, mutableState, (String) obj);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue);
                                } else {
                                    mutableState = mutableState3;
                                }
                                composer.endReplaceGroup();
                                TextFieldsKt.MikaTextField(strSkillsSection$lambda$28, (Function1<? super String, Unit>) objRememberedValue, TestTagKt.testTag(KeyboardDismissKt.keepsKeyboard(SizeKt.m716heightInVpY3zN4$default(PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), Dp.m6302constructorimpl(240), 0.0f, 2, null), composer, 6), "skill-import"), false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, false, 0, 0, composer, 48, 0, 1048568);
                                String strSkillsSection$lambda$31 = SkillsSectionKt.SkillsSection$lambda$31(mutableState);
                                composer.startReplaceGroup(-1470021667);
                                if (strSkillsSection$lambda$31 != null) {
                                    TextKt.m2375Text4IGK_g(strSkillsSection$lambda$31, PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(6), 0.0f, 0.0f, 13, null), MikaTheme.INSTANCE.getColors(composer, 6).getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer, 48, 1572864, 65528);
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

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                            invoke(composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i9) {
                            if ((i9 & 3) == 2 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(806716332, i9, -1, "com.wangzan101.mika.skills.ui.SkillsSection.<anonymous> (SkillsSection.kt:145)");
                            }
                            KeyboardDismissKt.KeyboardDismissArea(null, ComposableLambdaKt.rememberComposableLambda(34042992, true, new AnonymousClass1(mutableState6, mutableState7), composer2, 54), composer2, 48, 1);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(1530006765, true, new AnonymousClass10(vm, mutableState6, mutableState7, mutableState4), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-2041670098, true, new AnonymousClass11(mutableState4), composerStartRestartGroup, 54), null, composerStartRestartGroup, 224646, 66);
                } else {
                    i4 = 5004770;
                }
                composerStartRestartGroup.endReplaceGroup();
                skillRowSkillsSection$lambda$6 = SkillsSection$lambda$6(mutableState2);
                if (skillRowSkillsSection$lambda$6 != null) {
                    String id = skillRowSkillsSection$lambda$6.getId();
                    composerStartRestartGroup.startReplaceGroup(i4);
                    zChanged = composerStartRestartGroup.changed(id);
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (zChanged || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(skillRowSkillsSection$lambda$6.getMarkdown(), null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    final MutableState mutableState8 = (MutableState) objRememberedValue5;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(i4);
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        mutableState5 = mutableState2;
                        objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.skills.ui.SkillsSectionKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SkillsSectionKt.SkillsSection$lambda$40$lambda$39$lambda$38(mutableState5);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    } else {
                        mutableState5 = mutableState2;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    DialogKt.MikaDialog((Function0) objRememberedValue6, null, ComposableSingletons$SkillsSectionKt.INSTANCE.getLambda$153312536$app_release(), ComposableLambdaKt.rememberComposableLambda(1303144823, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.skills.ui.SkillsSectionKt$SkillsSection$12$2

                        /* JADX INFO: renamed from: com.wangzan101.mika.skills.ui.SkillsSectionKt$SkillsSection$12$2$1, reason: invalid class name */
                        /* JADX INFO: compiled from: SkillsSection.kt */
                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                        static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
                            final /* synthetic */ MutableState<String> $text$delegate;

                            AnonymousClass1(MutableState<String> mutableState) {
                                this.$text$delegate = mutableState;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState, String it) {
                                Intrinsics.checkNotNullParameter(it, "it");
                                mutableState.setValue(it);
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
                                    ComposerKt.traceEventStart(-2086082765, i, -1, "com.wangzan101.mika.skills.ui.SkillsSection.<anonymous>.<anonymous>.<anonymous> (SkillsSection.kt:167)");
                                }
                                String strSkillsSection$lambda$40$lambda$36 = SkillsSectionKt.SkillsSection$lambda$40$lambda$36(this.$text$delegate);
                                composer.startReplaceGroup(5004770);
                                boolean zChanged = composer.changed(this.$text$delegate);
                                final MutableState<String> mutableState = this.$text$delegate;
                                Object objRememberedValue = composer.rememberedValue();
                                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = 
                                    /*  JADX ERROR: Method code generation error
                                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x004a: CONSTRUCTOR (r2v3 'objRememberedValue' java.lang.Object) = (r0v1 'mutableState' androidx.compose.runtime.MutableState<java.lang.String> A[DONT_INLINE]) A[MD:(androidx.compose.runtime.MutableState):void (m)] (LINE:168) call: com.wangzan101.mika.skills.ui.SkillsSectionKt$SkillsSection$12$2$1$$ExternalSyntheticLambda0.<init>(androidx.compose.runtime.MutableState):void type: CONSTRUCTOR in method: com.wangzan101.mika.skills.ui.SkillsSectionKt$SkillsSection$12$2.1.invoke(androidx.compose.runtime.Composer, int):void, file: classes4.dex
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
                                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.wangzan101.mika.skills.ui.SkillsSectionKt$SkillsSection$12$2$1$$ExternalSyntheticLambda0, state: NOT_LOADED
                                        	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:315)
                                        	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                        	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                        	... 25 more
                                        */
                                    /*
                                        this = this;
                                        r0 = r24
                                        r15 = r25
                                        r1 = r26
                                        r2 = r1 & 3
                                        r3 = 2
                                        if (r2 != r3) goto L17
                                        boolean r2 = r25.getSkipping()
                                        if (r2 != 0) goto L12
                                        goto L17
                                    L12:
                                        r25.skipToGroupEnd()
                                        goto La3
                                    L17:
                                        boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
                                        if (r2 == 0) goto L26
                                        r2 = -1
                                        java.lang.String r4 = "com.wangzan101.mika.skills.ui.SkillsSection.<anonymous>.<anonymous>.<anonymous> (SkillsSection.kt:167)"
                                        r5 = -2086082765(0xffffffff83a8e733, float:-9.927233E-37)
                                        androidx.compose.runtime.ComposerKt.traceEventStart(r5, r1, r2, r4)
                                    L26:
                                        androidx.compose.runtime.MutableState<java.lang.String> r1 = r0.$text$delegate
                                        java.lang.String r20 = com.wangzan101.mika.skills.ui.SkillsSectionKt.access$SkillsSection$lambda$40$lambda$36(r1)
                                        r1 = 5004770(0x4c5de2, float:7.013177E-39)
                                        r15.startReplaceGroup(r1)
                                        androidx.compose.runtime.MutableState<java.lang.String> r1 = r0.$text$delegate
                                        boolean r1 = r15.changed(r1)
                                        androidx.compose.runtime.MutableState<java.lang.String> r0 = r0.$text$delegate
                                        java.lang.Object r2 = r25.rememberedValue()
                                        if (r1 != 0) goto L48
                                        androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.INSTANCE
                                        java.lang.Object r1 = r1.getEmpty()
                                        if (r2 != r1) goto L50
                                    L48:
                                        com.wangzan101.mika.skills.ui.SkillsSectionKt$SkillsSection$12$2$1$$ExternalSyntheticLambda0 r2 = new com.wangzan101.mika.skills.ui.SkillsSectionKt$SkillsSection$12$2$1$$ExternalSyntheticLambda0
                                        r2.<init>(r0)
                                        r15.updateRememberedValue(r2)
                                    L50:
                                        r1 = r2
                                        kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
                                        r25.endReplaceGroup()
                                        androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.INSTANCE
                                        androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
                                        r2 = 1
                                        r4 = 0
                                        r5 = 0
                                        androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(r0, r4, r2, r5)
                                        r2 = 240(0xf0, float:3.36E-43)
                                        float r2 = (float) r2
                                        float r2 = androidx.compose.ui.unit.Dp.m6302constructorimpl(r2)
                                        androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.SizeKt.m716heightInVpY3zN4$default(r0, r2, r4, r3, r5)
                                        r2 = 6
                                        androidx.compose.ui.Modifier r0 = com.wangzan101.mika.ui.components.KeyboardDismissKt.keepsKeyboard(r0, r15, r2)
                                        java.lang.String r2 = "skill-markdown"
                                        androidx.compose.ui.Modifier r2 = androidx.compose.ui.platform.TestTagKt.testTag(r0, r2)
                                        r22 = 0
                                        r23 = 1048568(0xffff8, float:1.469357E-39)
                                        r3 = 0
                                        r4 = 0
                                        r6 = 0
                                        r7 = 0
                                        r8 = 0
                                        r9 = 0
                                        r10 = 0
                                        r11 = 0
                                        r12 = 0
                                        r13 = 0
                                        r14 = 0
                                        r0 = 0
                                        r15 = r0
                                        r16 = 0
                                        r17 = 0
                                        r18 = 0
                                        r19 = 0
                                        r21 = 0
                                        r0 = r20
                                        r20 = r25
                                        com.wangzan101.mika.ui.components.TextFieldsKt.MikaTextField(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
                                        boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
                                        if (r0 == 0) goto La3
                                        androidx.compose.runtime.ComposerKt.traceEventEnd()
                                    La3:
                                        return
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.skills.ui.SkillsSectionKt$SkillsSection$12$2.AnonymousClass1.invoke(androidx.compose.runtime.Composer, int):void");
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                                invoke(composer2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i9) {
                                if ((i9 & 3) == 2 && composer2.getSkipping()) {
                                    composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1303144823, i9, -1, "com.wangzan101.mika.skills.ui.SkillsSection.<anonymous>.<anonymous> (SkillsSection.kt:167)");
                                }
                                KeyboardDismissKt.KeyboardDismissArea(null, ComposableLambdaKt.rememberComposableLambda(-2086082765, true, new AnonymousClass1(mutableState8), composer2, 54), composer2, 48, 1);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1841990186, true, new SkillsSectionKt$SkillsSection$12$3(vm, skillRowSkillsSection$lambda$6, mutableState8, mutableState5), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-692157899, true, new SkillsSectionKt$SkillsSection$12$4(mutableState5), composerStartRestartGroup, 54), null, composerStartRestartGroup, 224646, 66);
                        Unit unit3 = Unit.INSTANCE;
                        Unit unit4 = Unit.INSTANCE;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function1 = function2;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final Function0<Unit> function3 = function1;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.skills.ui.SkillsSectionKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj3, Object obj4) {
                            return SkillsSectionKt.SkillsSection$lambda$41(vm, ui, z, function3, i, i2, (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            function1 = function0;
            if ((i3 & 1171) == 1170) {
                if (i8 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue15 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue15 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue15 = new Function0() { // from class: com.wangzan101.mika.skills.ui.SkillsSectionKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue15);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function2 = (Function0) objRememberedValue15;
                } else {
                    function2 = function1;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1349912560, i3, -1, "com.wangzan101.mika.skills.ui.SkillsSection (SkillsSection.kt:53)");
                }
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableState = (MutableState) objRememberedValue;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                mutableState2 = (MutableState) objRememberedValue2;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                mutableState3 = (MutableState) objRememberedValue3;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                mutableState4 = (MutableState) objRememberedValue4;
                composerStartRestartGroup.endReplaceGroup();
                ProvidableCompositionLocal<Context> localContext2 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume2 = composerStartRestartGroup.consume(localContext2);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                context = (Context) objConsume2;
                if (z) {
                    composerStartRestartGroup.startReplaceGroup(1466826099);
                    composerStartRestartGroup.startReplaceGroup(185864249);
                    if (!ui.getDrafts().isEmpty()) {
                        RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.skills_drafts, composerStartRestartGroup, 0), null, composerStartRestartGroup, 0, 2);
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-801613575, true, new AnonymousClass2(ui, mutableState, vm, mutableState2), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    List<AppKnowledgeRow> appKnowledge3 = ui.getAppKnowledge();
                    arrayList3 = new ArrayList();
                    while (r9.hasNext()) {
                        if (((AppKnowledgeRow) obj).getStage() == AppKnowledgeStage.Draft) {
                            arrayList3.add(obj);
                        }
                    }
                    arrayList4 = arrayList3;
                    if (!arrayList4.isEmpty()) {
                        RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.skills_app_drafts, composerStartRestartGroup, 0), null, composerStartRestartGroup, 0, 2);
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1842495856, true, new AnonymousClass3(arrayList4, vm, mutableState), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(1468488660);
                    RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.skills_mine, composerStartRestartGroup, 0), null, composerStartRestartGroup, 0, 2);
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1281769433, true, new AnonymousClass4(ui, mutableState3, vm, mutableState), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                    RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.skills_get, composerStartRestartGroup, 0), null, composerStartRestartGroup, 0, 2);
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1669991138, true, new AnonymousClass5(function2, mutableState4), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                    List<AppKnowledgeRow> appKnowledge4 = ui.getAppKnowledge();
                    arrayList = new ArrayList();
                    while (r9.hasNext()) {
                        if (((AppKnowledgeRow) obj2).getStage() != AppKnowledgeStage.Draft) {
                            arrayList.add(obj2);
                        }
                    }
                    arrayList2 = arrayList;
                    if (!arrayList2.isEmpty()) {
                        RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.skills_app_knowledge, composerStartRestartGroup, 0), null, composerStartRestartGroup, 0, 2);
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(174986306, true, new AnonymousClass6(arrayList2, vm, mutableState), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                }
                skillRowSkillsSection$lambda$9 = SkillsSection$lambda$9(mutableState3);
                composerStartRestartGroup.startReplaceGroup(185977790);
                if (skillRowSkillsSection$lambda$9 != null) {
                    String display2 = skillRowSkillsSection$lambda$9.getDisplay();
                    SheetAction[] sheetActionArr2 = new SheetAction[4];
                    if (Intrinsics.areEqual(SkillsSection$lambda$3(mutableState), skillRowSkillsSection$lambda$9.getId())) {
                        composerStartRestartGroup.startReplaceGroup(1175120755);
                        i7 = R.string.skills_hide_full;
                        i6 = 0;
                    } else {
                        i6 = 0;
                        composerStartRestartGroup.startReplaceGroup(1175122259);
                        i7 = R.string.skills_view_full;
                    }
                    String strStringResource5 = StringResources_androidKt.stringResource(i7, composerStartRestartGroup, i6);
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    zChangedInstance = composerStartRestartGroup.changedInstance(skillRowSkillsSection$lambda$9);
                    objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance) {
                        objRememberedValue10 = new Function0() { // from class: com.wangzan101.mika.skills.ui.SkillsSectionKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SkillsSectionKt.SkillsSection$lambda$26$lambda$17$lambda$16(skillRowSkillsSection$lambda$9, mutableState);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                    } else {
                        objRememberedValue10 = new Function0() { // from class: com.wangzan101.mika.skills.ui.SkillsSectionKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SkillsSectionKt.SkillsSection$lambda$26$lambda$17$lambda$16(skillRowSkillsSection$lambda$9, mutableState);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    sheetActionArr2[0] = new SheetAction(strStringResource5, null, false, (Function0) objRememberedValue10, 6, null);
                    String strStringResource6 = StringResources_androidKt.stringResource(R.string.skills_share, composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    zChangedInstance2 = composerStartRestartGroup.changedInstance(skillRowSkillsSection$lambda$9) | composerStartRestartGroup.changedInstance(context);
                    objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance2) {
                        objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.skills.ui.SkillsSectionKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SkillsSectionKt.SkillsSection$lambda$26$lambda$19$lambda$18(skillRowSkillsSection$lambda$9, context);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                    } else {
                        objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.skills.ui.SkillsSectionKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SkillsSectionKt.SkillsSection$lambda$26$lambda$19$lambda$18(skillRowSkillsSection$lambda$9, context);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    sheetActionArr2[1] = new SheetAction(strStringResource6, null, false, (Function0) objRememberedValue11, 6, null);
                    composerStartRestartGroup.startReplaceGroup(185997097);
                    if (skillRowSkillsSection$lambda$9.getCanRestore()) {
                        String strStringResource7 = StringResources_androidKt.stringResource(R.string.skills_restore_prev, composerStartRestartGroup, 0);
                        composerStartRestartGroup.startReplaceGroup(-1633490746);
                        zChangedInstance4 = composerStartRestartGroup.changedInstance(vm) | composerStartRestartGroup.changedInstance(skillRowSkillsSection$lambda$9);
                        objRememberedValue14 = composerStartRestartGroup.rememberedValue();
                        if (zChangedInstance4) {
                            objRememberedValue14 = new Function0() { // from class: com.wangzan101.mika.skills.ui.SkillsSectionKt$$ExternalSyntheticLambda9
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SkillsSectionKt.SkillsSection$lambda$26$lambda$21$lambda$20(vm, skillRowSkillsSection$lambda$9);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue14);
                        } else {
                            objRememberedValue14 = new Function0() { // from class: com.wangzan101.mika.skills.ui.SkillsSectionKt$$ExternalSyntheticLambda9
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SkillsSectionKt.SkillsSection$lambda$26$lambda$21$lambda$20(vm, skillRowSkillsSection$lambda$9);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue14);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        sheetAction = new SheetAction(strStringResource7, null, false, (Function0) objRememberedValue14, 6, null);
                    } else {
                        sheetAction = null;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    sheetActionArr2[2] = sheetAction;
                    String strStringResource8 = StringResources_androidKt.stringResource(R.string.confirm_delete, composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    zChangedInstance3 = composerStartRestartGroup.changedInstance(vm) | composerStartRestartGroup.changedInstance(skillRowSkillsSection$lambda$9);
                    objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance3) {
                        objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.skills.ui.SkillsSectionKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SkillsSectionKt.SkillsSection$lambda$26$lambda$23$lambda$22(vm, skillRowSkillsSection$lambda$9);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                    } else {
                        objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.skills.ui.SkillsSectionKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SkillsSectionKt.SkillsSection$lambda$26$lambda$23$lambda$22(vm, skillRowSkillsSection$lambda$9);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    sheetActionArr2[3] = new SheetAction(strStringResource8, null, true, (Function0) objRememberedValue12, 2, null);
                    List listListOfNotNull2 = CollectionsKt.listOfNotNull((Object[]) sheetActionArr2);
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    objRememberedValue13 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue13 = new Function0() { // from class: com.wangzan101.mika.skills.ui.SkillsSectionKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SkillsSectionKt.SkillsSection$lambda$26$lambda$25$lambda$24(mutableState3);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue13);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    ActionSheetKt.ActionSheet(display2, listListOfNotNull2, (Function0) objRememberedValue13, composerStartRestartGroup, 384);
                    Unit unit5 = Unit.INSTANCE;
                    Unit unit6 = Unit.INSTANCE;
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(186008444);
                if (SkillsSection$lambda$12(mutableState4)) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        snapshotMutationPolicy = null;
                        i5 = 2;
                        objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                    } else {
                        snapshotMutationPolicy = null;
                        i5 = 2;
                    }
                    final MutableState<String> mutableState9 = (MutableState) objRememberedValue7;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(snapshotMutationPolicy, snapshotMutationPolicy, i5, snapshotMutationPolicy);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                    }
                    final MutableState<String> mutableState10 = (MutableState) objRememberedValue8;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue9 = new Function0() { // from class: com.wangzan101.mika.skills.ui.SkillsSectionKt$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SkillsSectionKt.SkillsSection$lambda$34$lambda$33(mutableState4);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    i4 = 5004770;
                    DialogKt.MikaDialog((Function0) objRememberedValue9, null, ComposableSingletons$SkillsSectionKt.INSTANCE.getLambda$83425899$app_release(), ComposableLambdaKt.rememberComposableLambda(806716332, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.skills.ui.SkillsSectionKt.SkillsSection.9

                        /* JADX INFO: renamed from: com.wangzan101.mika.skills.ui.SkillsSectionKt$SkillsSection$9$1, reason: invalid class name */
                        /* JADX INFO: compiled from: SkillsSection.kt */
                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                        static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
                            final /* synthetic */ MutableState<String> $problem$delegate;
                            final /* synthetic */ MutableState<String> $text$delegate;

                            AnonymousClass1(MutableState<String> mutableState, MutableState<String> mutableState2) {
                                this.$text$delegate = mutableState;
                                this.$problem$delegate = mutableState2;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$3$lambda$1$lambda$0(MutableState mutableState, MutableState mutableState2, String it) {
                                Intrinsics.checkNotNullParameter(it, "it");
                                SkillsSectionKt.SkillsSection$lambda$29(mutableState, it);
                                SkillsSectionKt.SkillsSection$lambda$32(mutableState2, null);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer, int i) {
                                final MutableState mutableState;
                                if ((i & 3) == 2 && composer.getSkipping()) {
                                    composer.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(34042992, i, -1, "com.wangzan101.mika.skills.ui.SkillsSection.<anonymous>.<anonymous> (SkillsSection.kt:146)");
                                }
                                final MutableState mutableState2 = this.$text$delegate;
                                MutableState<String> mutableState3 = this.$problem$delegate;
                                ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                                Modifier.Companion companion = Modifier.INSTANCE;
                                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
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
                                TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.skills_import_hint, composer, 0), (Modifier) null, MikaTheme.INSTANCE.getColors(composer, 6).getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer, 0, 1572864, 65530);
                                String strSkillsSection$lambda$28 = SkillsSectionKt.SkillsSection$lambda$28(mutableState2);
                                composer.startReplaceGroup(-1633490746);
                                Object objRememberedValue = composer.rememberedValue();
                                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    mutableState = mutableState3;
                                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.skills.ui.SkillsSectionKt$SkillsSection$9$1$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return SkillsSectionKt.AnonymousClass9.AnonymousClass1.invoke$lambda$3$lambda$1$lambda$0(mutableState2, mutableState, (String) obj);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue);
                                } else {
                                    mutableState = mutableState3;
                                }
                                composer.endReplaceGroup();
                                TextFieldsKt.MikaTextField(strSkillsSection$lambda$28, (Function1<? super String, Unit>) objRememberedValue, TestTagKt.testTag(KeyboardDismissKt.keepsKeyboard(SizeKt.m716heightInVpY3zN4$default(PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), Dp.m6302constructorimpl(240), 0.0f, 2, null), composer, 6), "skill-import"), false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, false, 0, 0, composer, 48, 0, 1048568);
                                String strSkillsSection$lambda$31 = SkillsSectionKt.SkillsSection$lambda$31(mutableState);
                                composer.startReplaceGroup(-1470021667);
                                if (strSkillsSection$lambda$31 != null) {
                                    TextKt.m2375Text4IGK_g(strSkillsSection$lambda$31, PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(6), 0.0f, 0.0f, 13, null), MikaTheme.INSTANCE.getColors(composer, 6).getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer, 48, 1572864, 65528);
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

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                            invoke(composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i9) {
                            if ((i9 & 3) == 2 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(806716332, i9, -1, "com.wangzan101.mika.skills.ui.SkillsSection.<anonymous> (SkillsSection.kt:145)");
                            }
                            KeyboardDismissKt.KeyboardDismissArea(null, ComposableLambdaKt.rememberComposableLambda(34042992, true, new AnonymousClass1(mutableState9, mutableState10), composer2, 54), composer2, 48, 1);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(1530006765, true, new AnonymousClass10(vm, mutableState9, mutableState10, mutableState4), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-2041670098, true, new AnonymousClass11(mutableState4), composerStartRestartGroup, 54), null, composerStartRestartGroup, 224646, 66);
                } else {
                    i4 = 5004770;
                }
                composerStartRestartGroup.endReplaceGroup();
                skillRowSkillsSection$lambda$6 = SkillsSection$lambda$6(mutableState2);
                if (skillRowSkillsSection$lambda$6 != null) {
                    String id2 = skillRowSkillsSection$lambda$6.getId();
                    composerStartRestartGroup.startReplaceGroup(i4);
                    zChanged = composerStartRestartGroup.changed(id2);
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(skillRowSkillsSection$lambda$6.getMarkdown(), null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    } else {
                        objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(skillRowSkillsSection$lambda$6.getMarkdown(), null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    final MutableState<String> mutableState11 = (MutableState) objRememberedValue5;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(i4);
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        mutableState5 = mutableState2;
                        objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.skills.ui.SkillsSectionKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SkillsSectionKt.SkillsSection$lambda$40$lambda$39$lambda$38(mutableState5);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    } else {
                        mutableState5 = mutableState2;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    DialogKt.MikaDialog((Function0) objRememberedValue6, null, ComposableSingletons$SkillsSectionKt.INSTANCE.getLambda$153312536$app_release(), ComposableLambdaKt.rememberComposableLambda(1303144823, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.skills.ui.SkillsSectionKt$SkillsSection$12$2

                        /* JADX INFO: renamed from: com.wangzan101.mika.skills.ui.SkillsSectionKt$SkillsSection$12$2$1, reason: invalid class name */
                        /* JADX INFO: compiled from: SkillsSection.kt */
                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                        static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
                            final /* synthetic */ MutableState<String> $text$delegate;

                            AnonymousClass1(MutableState<String> mutableState) {
                                this.$text$delegate = mutableState;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState, String it) {
                                Intrinsics.checkNotNullParameter(it, "it");
                                mutableState.setValue(it);
                                return Unit.INSTANCE;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            /*  JADX ERROR: Method code generation error
                                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x004a: CONSTRUCTOR (r2v3 'objRememberedValue' java.lang.Object) = (r0v1 'mutableState' androidx.compose.runtime.MutableState<java.lang.String> A[DONT_INLINE]) A[MD:(androidx.compose.runtime.MutableState):void (m)] (LINE:168) call: com.wangzan101.mika.skills.ui.SkillsSectionKt$SkillsSection$12$2$1$$ExternalSyntheticLambda0.<init>(androidx.compose.runtime.MutableState):void type: CONSTRUCTOR in method: com.wangzan101.mika.skills.ui.SkillsSectionKt$SkillsSection$12$2.1.invoke(androidx.compose.runtime.Composer, int):void, file: classes4.dex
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
                                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.wangzan101.mika.skills.ui.SkillsSectionKt$SkillsSection$12$2$1$$ExternalSyntheticLambda0, state: NOT_LOADED
                                	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:315)
                                	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                	... 20 more
                                */
                            public final void invoke(androidx.compose.runtime.Composer r25, int r26) {
                                /*
                                    r24 = this;
                                    r0 = r24
                                    r15 = r25
                                    r1 = r26
                                    r2 = r1 & 3
                                    r3 = 2
                                    if (r2 != r3) goto L17
                                    boolean r2 = r25.getSkipping()
                                    if (r2 != 0) goto L12
                                    goto L17
                                L12:
                                    r25.skipToGroupEnd()
                                    goto La3
                                L17:
                                    boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
                                    if (r2 == 0) goto L26
                                    r2 = -1
                                    java.lang.String r4 = "com.wangzan101.mika.skills.ui.SkillsSection.<anonymous>.<anonymous>.<anonymous> (SkillsSection.kt:167)"
                                    r5 = -2086082765(0xffffffff83a8e733, float:-9.927233E-37)
                                    androidx.compose.runtime.ComposerKt.traceEventStart(r5, r1, r2, r4)
                                L26:
                                    androidx.compose.runtime.MutableState<java.lang.String> r1 = r0.$text$delegate
                                    java.lang.String r20 = com.wangzan101.mika.skills.ui.SkillsSectionKt.access$SkillsSection$lambda$40$lambda$36(r1)
                                    r1 = 5004770(0x4c5de2, float:7.013177E-39)
                                    r15.startReplaceGroup(r1)
                                    androidx.compose.runtime.MutableState<java.lang.String> r1 = r0.$text$delegate
                                    boolean r1 = r15.changed(r1)
                                    androidx.compose.runtime.MutableState<java.lang.String> r0 = r0.$text$delegate
                                    java.lang.Object r2 = r25.rememberedValue()
                                    if (r1 != 0) goto L48
                                    androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.INSTANCE
                                    java.lang.Object r1 = r1.getEmpty()
                                    if (r2 != r1) goto L50
                                L48:
                                    com.wangzan101.mika.skills.ui.SkillsSectionKt$SkillsSection$12$2$1$$ExternalSyntheticLambda0 r2 = new com.wangzan101.mika.skills.ui.SkillsSectionKt$SkillsSection$12$2$1$$ExternalSyntheticLambda0
                                    r2.<init>(r0)
                                    r15.updateRememberedValue(r2)
                                L50:
                                    r1 = r2
                                    kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
                                    r25.endReplaceGroup()
                                    androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.INSTANCE
                                    androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
                                    r2 = 1
                                    r4 = 0
                                    r5 = 0
                                    androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(r0, r4, r2, r5)
                                    r2 = 240(0xf0, float:3.36E-43)
                                    float r2 = (float) r2
                                    float r2 = androidx.compose.ui.unit.Dp.m6302constructorimpl(r2)
                                    androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.SizeKt.m716heightInVpY3zN4$default(r0, r2, r4, r3, r5)
                                    r2 = 6
                                    androidx.compose.ui.Modifier r0 = com.wangzan101.mika.ui.components.KeyboardDismissKt.keepsKeyboard(r0, r15, r2)
                                    java.lang.String r2 = "skill-markdown"
                                    androidx.compose.ui.Modifier r2 = androidx.compose.ui.platform.TestTagKt.testTag(r0, r2)
                                    r22 = 0
                                    r23 = 1048568(0xffff8, float:1.469357E-39)
                                    r3 = 0
                                    r4 = 0
                                    r6 = 0
                                    r7 = 0
                                    r8 = 0
                                    r9 = 0
                                    r10 = 0
                                    r11 = 0
                                    r12 = 0
                                    r13 = 0
                                    r14 = 0
                                    r0 = 0
                                    r15 = r0
                                    r16 = 0
                                    r17 = 0
                                    r18 = 0
                                    r19 = 0
                                    r21 = 0
                                    r0 = r20
                                    r20 = r25
                                    com.wangzan101.mika.ui.components.TextFieldsKt.MikaTextField(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
                                    boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
                                    if (r0 == 0) goto La3
                                    androidx.compose.runtime.ComposerKt.traceEventEnd()
                                La3:
                                    return
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.skills.ui.SkillsSectionKt$SkillsSection$12$2.AnonymousClass1.invoke(androidx.compose.runtime.Composer, int):void");
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                            invoke(composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i9) {
                            if ((i9 & 3) == 2 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1303144823, i9, -1, "com.wangzan101.mika.skills.ui.SkillsSection.<anonymous>.<anonymous> (SkillsSection.kt:167)");
                            }
                            KeyboardDismissKt.KeyboardDismissArea(null, ComposableLambdaKt.rememberComposableLambda(-2086082765, true, new AnonymousClass1(mutableState11), composer2, 54), composer2, 48, 1);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1841990186, true, new SkillsSectionKt$SkillsSection$12$3(vm, skillRowSkillsSection$lambda$6, mutableState11, mutableState5), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-692157899, true, new SkillsSectionKt$SkillsSection$12$4(mutableState5), composerStartRestartGroup, 54), null, composerStartRestartGroup, 224646, 66);
                    Unit unit7 = Unit.INSTANCE;
                    Unit unit8 = Unit.INSTANCE;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function1 = function2;
            } else {
                if (i8 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue15 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue15 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue15 = new Function0() { // from class: com.wangzan101.mika.skills.ui.SkillsSectionKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue15);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function2 = (Function0) objRememberedValue15;
                } else {
                    function2 = function1;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1349912560, i3, -1, "com.wangzan101.mika.skills.ui.SkillsSection (SkillsSection.kt:53)");
                }
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableState = (MutableState) objRememberedValue;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                mutableState2 = (MutableState) objRememberedValue2;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                mutableState3 = (MutableState) objRememberedValue3;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                mutableState4 = (MutableState) objRememberedValue4;
                composerStartRestartGroup.endReplaceGroup();
                ProvidableCompositionLocal<Context> localContext3 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume3 = composerStartRestartGroup.consume(localContext3);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                context = (Context) objConsume3;
                if (z) {
                    composerStartRestartGroup.startReplaceGroup(1466826099);
                    composerStartRestartGroup.startReplaceGroup(185864249);
                    if (!ui.getDrafts().isEmpty()) {
                        RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.skills_drafts, composerStartRestartGroup, 0), null, composerStartRestartGroup, 0, 2);
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-801613575, true, new AnonymousClass2(ui, mutableState, vm, mutableState2), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    List<AppKnowledgeRow> appKnowledge5 = ui.getAppKnowledge();
                    arrayList3 = new ArrayList();
                    while (r9.hasNext()) {
                        if (((AppKnowledgeRow) obj).getStage() == AppKnowledgeStage.Draft) {
                            arrayList3.add(obj);
                        }
                    }
                    arrayList4 = arrayList3;
                    if (!arrayList4.isEmpty()) {
                        RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.skills_app_drafts, composerStartRestartGroup, 0), null, composerStartRestartGroup, 0, 2);
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1842495856, true, new AnonymousClass3(arrayList4, vm, mutableState), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(1468488660);
                    RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.skills_mine, composerStartRestartGroup, 0), null, composerStartRestartGroup, 0, 2);
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1281769433, true, new AnonymousClass4(ui, mutableState3, vm, mutableState), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                    RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.skills_get, composerStartRestartGroup, 0), null, composerStartRestartGroup, 0, 2);
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1669991138, true, new AnonymousClass5(function2, mutableState4), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                    List<AppKnowledgeRow> appKnowledge6 = ui.getAppKnowledge();
                    arrayList = new ArrayList();
                    while (r9.hasNext()) {
                        if (((AppKnowledgeRow) obj2).getStage() != AppKnowledgeStage.Draft) {
                            arrayList.add(obj2);
                        }
                    }
                    arrayList2 = arrayList;
                    if (!arrayList2.isEmpty()) {
                        RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.skills_app_knowledge, composerStartRestartGroup, 0), null, composerStartRestartGroup, 0, 2);
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(174986306, true, new AnonymousClass6(arrayList2, vm, mutableState), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                }
                skillRowSkillsSection$lambda$9 = SkillsSection$lambda$9(mutableState3);
                composerStartRestartGroup.startReplaceGroup(185977790);
                if (skillRowSkillsSection$lambda$9 != null) {
                    String display3 = skillRowSkillsSection$lambda$9.getDisplay();
                    SheetAction[] sheetActionArr3 = new SheetAction[4];
                    if (Intrinsics.areEqual(SkillsSection$lambda$3(mutableState), skillRowSkillsSection$lambda$9.getId())) {
                        composerStartRestartGroup.startReplaceGroup(1175120755);
                        i7 = R.string.skills_hide_full;
                        i6 = 0;
                    } else {
                        i6 = 0;
                        composerStartRestartGroup.startReplaceGroup(1175122259);
                        i7 = R.string.skills_view_full;
                    }
                    String strStringResource9 = StringResources_androidKt.stringResource(i7, composerStartRestartGroup, i6);
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    zChangedInstance = composerStartRestartGroup.changedInstance(skillRowSkillsSection$lambda$9);
                    objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance) {
                        objRememberedValue10 = new Function0() { // from class: com.wangzan101.mika.skills.ui.SkillsSectionKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SkillsSectionKt.SkillsSection$lambda$26$lambda$17$lambda$16(skillRowSkillsSection$lambda$9, mutableState);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                    } else {
                        objRememberedValue10 = new Function0() { // from class: com.wangzan101.mika.skills.ui.SkillsSectionKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SkillsSectionKt.SkillsSection$lambda$26$lambda$17$lambda$16(skillRowSkillsSection$lambda$9, mutableState);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    sheetActionArr3[0] = new SheetAction(strStringResource9, null, false, (Function0) objRememberedValue10, 6, null);
                    String strStringResource10 = StringResources_androidKt.stringResource(R.string.skills_share, composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    zChangedInstance2 = composerStartRestartGroup.changedInstance(skillRowSkillsSection$lambda$9) | composerStartRestartGroup.changedInstance(context);
                    objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance2) {
                        objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.skills.ui.SkillsSectionKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SkillsSectionKt.SkillsSection$lambda$26$lambda$19$lambda$18(skillRowSkillsSection$lambda$9, context);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                    } else {
                        objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.skills.ui.SkillsSectionKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SkillsSectionKt.SkillsSection$lambda$26$lambda$19$lambda$18(skillRowSkillsSection$lambda$9, context);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    sheetActionArr3[1] = new SheetAction(strStringResource10, null, false, (Function0) objRememberedValue11, 6, null);
                    composerStartRestartGroup.startReplaceGroup(185997097);
                    if (skillRowSkillsSection$lambda$9.getCanRestore()) {
                        String strStringResource11 = StringResources_androidKt.stringResource(R.string.skills_restore_prev, composerStartRestartGroup, 0);
                        composerStartRestartGroup.startReplaceGroup(-1633490746);
                        zChangedInstance4 = composerStartRestartGroup.changedInstance(vm) | composerStartRestartGroup.changedInstance(skillRowSkillsSection$lambda$9);
                        objRememberedValue14 = composerStartRestartGroup.rememberedValue();
                        if (zChangedInstance4) {
                            objRememberedValue14 = new Function0() { // from class: com.wangzan101.mika.skills.ui.SkillsSectionKt$$ExternalSyntheticLambda9
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SkillsSectionKt.SkillsSection$lambda$26$lambda$21$lambda$20(vm, skillRowSkillsSection$lambda$9);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue14);
                        } else {
                            objRememberedValue14 = new Function0() { // from class: com.wangzan101.mika.skills.ui.SkillsSectionKt$$ExternalSyntheticLambda9
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SkillsSectionKt.SkillsSection$lambda$26$lambda$21$lambda$20(vm, skillRowSkillsSection$lambda$9);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue14);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        sheetAction = new SheetAction(strStringResource11, null, false, (Function0) objRememberedValue14, 6, null);
                    } else {
                        sheetAction = null;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    sheetActionArr3[2] = sheetAction;
                    String strStringResource12 = StringResources_androidKt.stringResource(R.string.confirm_delete, composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    zChangedInstance3 = composerStartRestartGroup.changedInstance(vm) | composerStartRestartGroup.changedInstance(skillRowSkillsSection$lambda$9);
                    objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance3) {
                        objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.skills.ui.SkillsSectionKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SkillsSectionKt.SkillsSection$lambda$26$lambda$23$lambda$22(vm, skillRowSkillsSection$lambda$9);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                    } else {
                        objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.skills.ui.SkillsSectionKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SkillsSectionKt.SkillsSection$lambda$26$lambda$23$lambda$22(vm, skillRowSkillsSection$lambda$9);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    sheetActionArr3[3] = new SheetAction(strStringResource12, null, true, (Function0) objRememberedValue12, 2, null);
                    List listListOfNotNull3 = CollectionsKt.listOfNotNull((Object[]) sheetActionArr3);
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    objRememberedValue13 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue13 = new Function0() { // from class: com.wangzan101.mika.skills.ui.SkillsSectionKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SkillsSectionKt.SkillsSection$lambda$26$lambda$25$lambda$24(mutableState3);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue13);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    ActionSheetKt.ActionSheet(display3, listListOfNotNull3, (Function0) objRememberedValue13, composerStartRestartGroup, 384);
                    Unit unit9 = Unit.INSTANCE;
                    Unit unit10 = Unit.INSTANCE;
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(186008444);
                if (SkillsSection$lambda$12(mutableState4)) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        snapshotMutationPolicy = null;
                        i5 = 2;
                        objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                    } else {
                        snapshotMutationPolicy = null;
                        i5 = 2;
                    }
                    final MutableState<String> mutableState12 = (MutableState) objRememberedValue7;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(snapshotMutationPolicy, snapshotMutationPolicy, i5, snapshotMutationPolicy);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                    }
                    final MutableState<String> mutableState13 = (MutableState) objRememberedValue8;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue9 = new Function0() { // from class: com.wangzan101.mika.skills.ui.SkillsSectionKt$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SkillsSectionKt.SkillsSection$lambda$34$lambda$33(mutableState4);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    i4 = 5004770;
                    DialogKt.MikaDialog((Function0) objRememberedValue9, null, ComposableSingletons$SkillsSectionKt.INSTANCE.getLambda$83425899$app_release(), ComposableLambdaKt.rememberComposableLambda(806716332, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.skills.ui.SkillsSectionKt.SkillsSection.9

                        /* JADX INFO: renamed from: com.wangzan101.mika.skills.ui.SkillsSectionKt$SkillsSection$9$1, reason: invalid class name */
                        /* JADX INFO: compiled from: SkillsSection.kt */
                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                        static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
                            final /* synthetic */ MutableState<String> $problem$delegate;
                            final /* synthetic */ MutableState<String> $text$delegate;

                            AnonymousClass1(MutableState<String> mutableState, MutableState<String> mutableState2) {
                                this.$text$delegate = mutableState;
                                this.$problem$delegate = mutableState2;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$3$lambda$1$lambda$0(MutableState mutableState, MutableState mutableState2, String it) {
                                Intrinsics.checkNotNullParameter(it, "it");
                                SkillsSectionKt.SkillsSection$lambda$29(mutableState, it);
                                SkillsSectionKt.SkillsSection$lambda$32(mutableState2, null);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer, int i) {
                                final MutableState mutableState;
                                if ((i & 3) == 2 && composer.getSkipping()) {
                                    composer.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(34042992, i, -1, "com.wangzan101.mika.skills.ui.SkillsSection.<anonymous>.<anonymous> (SkillsSection.kt:146)");
                                }
                                final MutableState mutableState2 = this.$text$delegate;
                                MutableState<String> mutableState3 = this.$problem$delegate;
                                ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                                Modifier.Companion companion = Modifier.INSTANCE;
                                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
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
                                TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.skills_import_hint, composer, 0), (Modifier) null, MikaTheme.INSTANCE.getColors(composer, 6).getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer, 0, 1572864, 65530);
                                String strSkillsSection$lambda$28 = SkillsSectionKt.SkillsSection$lambda$28(mutableState2);
                                composer.startReplaceGroup(-1633490746);
                                Object objRememberedValue = composer.rememberedValue();
                                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    mutableState = mutableState3;
                                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.skills.ui.SkillsSectionKt$SkillsSection$9$1$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return SkillsSectionKt.AnonymousClass9.AnonymousClass1.invoke$lambda$3$lambda$1$lambda$0(mutableState2, mutableState, (String) obj);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue);
                                } else {
                                    mutableState = mutableState3;
                                }
                                composer.endReplaceGroup();
                                TextFieldsKt.MikaTextField(strSkillsSection$lambda$28, (Function1<? super String, Unit>) objRememberedValue, TestTagKt.testTag(KeyboardDismissKt.keepsKeyboard(SizeKt.m716heightInVpY3zN4$default(PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), Dp.m6302constructorimpl(240), 0.0f, 2, null), composer, 6), "skill-import"), false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, false, 0, 0, composer, 48, 0, 1048568);
                                String strSkillsSection$lambda$31 = SkillsSectionKt.SkillsSection$lambda$31(mutableState);
                                composer.startReplaceGroup(-1470021667);
                                if (strSkillsSection$lambda$31 != null) {
                                    TextKt.m2375Text4IGK_g(strSkillsSection$lambda$31, PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(6), 0.0f, 0.0f, 13, null), MikaTheme.INSTANCE.getColors(composer, 6).getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer, 48, 1572864, 65528);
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

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                            invoke(composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i9) {
                            if ((i9 & 3) == 2 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(806716332, i9, -1, "com.wangzan101.mika.skills.ui.SkillsSection.<anonymous> (SkillsSection.kt:145)");
                            }
                            KeyboardDismissKt.KeyboardDismissArea(null, ComposableLambdaKt.rememberComposableLambda(34042992, true, new AnonymousClass1(mutableState12, mutableState13), composer2, 54), composer2, 48, 1);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(1530006765, true, new AnonymousClass10(vm, mutableState12, mutableState13, mutableState4), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-2041670098, true, new AnonymousClass11(mutableState4), composerStartRestartGroup, 54), null, composerStartRestartGroup, 224646, 66);
                } else {
                    i4 = 5004770;
                }
                composerStartRestartGroup.endReplaceGroup();
                skillRowSkillsSection$lambda$6 = SkillsSection$lambda$6(mutableState2);
                if (skillRowSkillsSection$lambda$6 != null) {
                    String id3 = skillRowSkillsSection$lambda$6.getId();
                    composerStartRestartGroup.startReplaceGroup(i4);
                    zChanged = composerStartRestartGroup.changed(id3);
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(skillRowSkillsSection$lambda$6.getMarkdown(), null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    } else {
                        objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(skillRowSkillsSection$lambda$6.getMarkdown(), null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    final MutableState<String> mutableState14 = (MutableState) objRememberedValue5;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(i4);
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        mutableState5 = mutableState2;
                        objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.skills.ui.SkillsSectionKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SkillsSectionKt.SkillsSection$lambda$40$lambda$39$lambda$38(mutableState5);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    } else {
                        mutableState5 = mutableState2;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    DialogKt.MikaDialog((Function0) objRememberedValue6, null, ComposableSingletons$SkillsSectionKt.INSTANCE.getLambda$153312536$app_release(), ComposableLambdaKt.rememberComposableLambda(1303144823, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.skills.ui.SkillsSectionKt$SkillsSection$12$2

                        /* JADX INFO: renamed from: com.wangzan101.mika.skills.ui.SkillsSectionKt$SkillsSection$12$2$1, reason: invalid class name */
                        /* JADX INFO: compiled from: SkillsSection.kt */
                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                        static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
                            final /* synthetic */ MutableState<String> $text$delegate;

                            AnonymousClass1(MutableState<String> mutableState) {
                                this.$text$delegate = mutableState;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState, String it) {
                                Intrinsics.checkNotNullParameter(it, "it");
                                mutableState.setValue(it);
                                return Unit.INSTANCE;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            /*  JADX ERROR: Method code generation error
                                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x004a: CONSTRUCTOR (r2v3 'objRememberedValue' java.lang.Object) = (r0v1 'mutableState' androidx.compose.runtime.MutableState<java.lang.String> A[DONT_INLINE]) A[MD:(androidx.compose.runtime.MutableState):void (m)] (LINE:168) call: com.wangzan101.mika.skills.ui.SkillsSectionKt$SkillsSection$12$2$1$$ExternalSyntheticLambda0.<init>(androidx.compose.runtime.MutableState):void type: CONSTRUCTOR in method: com.wangzan101.mika.skills.ui.SkillsSectionKt$SkillsSection$12$2.1.invoke(androidx.compose.runtime.Composer, int):void, file: classes4.dex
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
                                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.wangzan101.mika.skills.ui.SkillsSectionKt$SkillsSection$12$2$1$$ExternalSyntheticLambda0, state: NOT_LOADED
                                	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:315)
                                	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                	... 19 more
                                */
                            public final void invoke(androidx.compose.runtime.Composer r25, int r26) {
                                /*
                                    r24 = this;
                                    r0 = r24
                                    r15 = r25
                                    r1 = r26
                                    r2 = r1 & 3
                                    r3 = 2
                                    if (r2 != r3) goto L17
                                    boolean r2 = r25.getSkipping()
                                    if (r2 != 0) goto L12
                                    goto L17
                                L12:
                                    r25.skipToGroupEnd()
                                    goto La3
                                L17:
                                    boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
                                    if (r2 == 0) goto L26
                                    r2 = -1
                                    java.lang.String r4 = "com.wangzan101.mika.skills.ui.SkillsSection.<anonymous>.<anonymous>.<anonymous> (SkillsSection.kt:167)"
                                    r5 = -2086082765(0xffffffff83a8e733, float:-9.927233E-37)
                                    androidx.compose.runtime.ComposerKt.traceEventStart(r5, r1, r2, r4)
                                L26:
                                    androidx.compose.runtime.MutableState<java.lang.String> r1 = r0.$text$delegate
                                    java.lang.String r20 = com.wangzan101.mika.skills.ui.SkillsSectionKt.access$SkillsSection$lambda$40$lambda$36(r1)
                                    r1 = 5004770(0x4c5de2, float:7.013177E-39)
                                    r15.startReplaceGroup(r1)
                                    androidx.compose.runtime.MutableState<java.lang.String> r1 = r0.$text$delegate
                                    boolean r1 = r15.changed(r1)
                                    androidx.compose.runtime.MutableState<java.lang.String> r0 = r0.$text$delegate
                                    java.lang.Object r2 = r25.rememberedValue()
                                    if (r1 != 0) goto L48
                                    androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.INSTANCE
                                    java.lang.Object r1 = r1.getEmpty()
                                    if (r2 != r1) goto L50
                                L48:
                                    com.wangzan101.mika.skills.ui.SkillsSectionKt$SkillsSection$12$2$1$$ExternalSyntheticLambda0 r2 = new com.wangzan101.mika.skills.ui.SkillsSectionKt$SkillsSection$12$2$1$$ExternalSyntheticLambda0
                                    r2.<init>(r0)
                                    r15.updateRememberedValue(r2)
                                L50:
                                    r1 = r2
                                    kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
                                    r25.endReplaceGroup()
                                    androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.INSTANCE
                                    androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
                                    r2 = 1
                                    r4 = 0
                                    r5 = 0
                                    androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(r0, r4, r2, r5)
                                    r2 = 240(0xf0, float:3.36E-43)
                                    float r2 = (float) r2
                                    float r2 = androidx.compose.ui.unit.Dp.m6302constructorimpl(r2)
                                    androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.SizeKt.m716heightInVpY3zN4$default(r0, r2, r4, r3, r5)
                                    r2 = 6
                                    androidx.compose.ui.Modifier r0 = com.wangzan101.mika.ui.components.KeyboardDismissKt.keepsKeyboard(r0, r15, r2)
                                    java.lang.String r2 = "skill-markdown"
                                    androidx.compose.ui.Modifier r2 = androidx.compose.ui.platform.TestTagKt.testTag(r0, r2)
                                    r22 = 0
                                    r23 = 1048568(0xffff8, float:1.469357E-39)
                                    r3 = 0
                                    r4 = 0
                                    r6 = 0
                                    r7 = 0
                                    r8 = 0
                                    r9 = 0
                                    r10 = 0
                                    r11 = 0
                                    r12 = 0
                                    r13 = 0
                                    r14 = 0
                                    r0 = 0
                                    r15 = r0
                                    r16 = 0
                                    r17 = 0
                                    r18 = 0
                                    r19 = 0
                                    r21 = 0
                                    r0 = r20
                                    r20 = r25
                                    com.wangzan101.mika.ui.components.TextFieldsKt.MikaTextField(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
                                    boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
                                    if (r0 == 0) goto La3
                                    androidx.compose.runtime.ComposerKt.traceEventEnd()
                                La3:
                                    return
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.skills.ui.SkillsSectionKt$SkillsSection$12$2.AnonymousClass1.invoke(androidx.compose.runtime.Composer, int):void");
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                            invoke(composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i9) {
                            if ((i9 & 3) == 2 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1303144823, i9, -1, "com.wangzan101.mika.skills.ui.SkillsSection.<anonymous>.<anonymous> (SkillsSection.kt:167)");
                            }
                            KeyboardDismissKt.KeyboardDismissArea(null, ComposableLambdaKt.rememberComposableLambda(-2086082765, true, new AnonymousClass1(mutableState14), composer2, 54), composer2, 48, 1);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1841990186, true, new SkillsSectionKt$SkillsSection$12$3(vm, skillRowSkillsSection$lambda$6, mutableState14, mutableState5), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-692157899, true, new SkillsSectionKt$SkillsSection$12$4(mutableState5), composerStartRestartGroup, 54), null, composerStartRestartGroup, 224646, 66);
                    Unit unit11 = Unit.INSTANCE;
                    Unit unit12 = Unit.INSTANCE;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function1 = function2;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final Function0 function4 = function1;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.skills.ui.SkillsSectionKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj3, Object obj4) {
                        return SkillsSectionKt.SkillsSection$lambda$41(vm, ui, z, function4, i, i2, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String SkillsSection$lambda$3(MutableState<String> mutableState) {
            return mutableState.getValue();
        }

        private static final SkillRow SkillsSection$lambda$6(MutableState<SkillRow> mutableState) {
            return mutableState.getValue();
        }

        private static final SkillRow SkillsSection$lambda$9(MutableState<SkillRow> mutableState) {
            return mutableState.getValue();
        }

        private static final boolean SkillsSection$lambda$12(MutableState<Boolean> mutableState) {
            return mutableState.getValue().booleanValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void SkillsSection$lambda$13(MutableState<Boolean> mutableState, boolean z) {
            mutableState.setValue(Boolean.valueOf(z));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void SkillsSection$toggle(MutableState<String> mutableState, String str) {
            if (Intrinsics.areEqual(SkillsSection$lambda$3(mutableState), str)) {
                str = null;
            }
            mutableState.setValue(str);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.skills.ui.SkillsSectionKt$SkillsSection$2, reason: invalid class name */
        /* JADX INFO: compiled from: SkillsSection.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ MutableState<SkillRow> $editing$delegate;
            final /* synthetic */ SkillsUi $ui;
            final /* synthetic */ MutableState<String> $viewing$delegate;
            final /* synthetic */ MemoryViewModel $vm;

            AnonymousClass2(SkillsUi skillsUi, MutableState<String> mutableState, MemoryViewModel memoryViewModel, MutableState<SkillRow> mutableState2) {
                this.$ui = skillsUi;
                this.$viewing$delegate = mutableState;
                this.$vm = memoryViewModel;
                this.$editing$delegate = mutableState2;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$5$lambda$4$lambda$3$lambda$2(SkillRow skillRow, MutableState mutableState) {
                SkillsSectionKt.SkillsSection$toggle(mutableState, skillRow.getId());
                return Unit.INSTANCE;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                Composer composer2 = composer;
                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-801613575, i, -1, "com.wangzan101.mika.skills.ui.SkillsSection.<anonymous> (SkillsSection.kt:65)");
                }
                List<SkillRow> drafts = this.$ui.getDrafts();
                final MutableState<String> mutableState = this.$viewing$delegate;
                MemoryViewModel memoryViewModel = this.$vm;
                MutableState<SkillRow> mutableState2 = this.$editing$delegate;
                int i2 = 0;
                int i3 = 0;
                for (Object obj : drafts) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    final SkillRow skillRow = (SkillRow) obj;
                    Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "skill-row");
                    ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, i2);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, i2);
                    CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierTestTag);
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
                    String display = skillRow.getDisplay();
                    String description = skillRow.getDescription();
                    if (StringsKt.isBlank(description)) {
                        description = null;
                    }
                    String str = description;
                    int i5 = i3 == 0 ? 1 : i2;
                    String strStringResource = skillRow.getImported() ? StringResources_androidKt.stringResource(R.string.skills_imported, composer2, i2) : null;
                    composer2.startReplaceGroup(-1633490746);
                    boolean zChangedInstance = composer2.changedInstance(skillRow);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.skills.ui.SkillsSectionKt$SkillsSection$2$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SkillsSectionKt.AnonymousClass2.invoke$lambda$5$lambda$4$lambda$3$lambda$2(skillRow, mutableState);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue);
                    }
                    composer.endReplaceGroup();
                    MutableState<SkillRow> mutableState3 = mutableState2;
                    MemoryViewModel memoryViewModel2 = memoryViewModel;
                    MutableState<String> mutableState4 = mutableState;
                    RowsKt.m9161ListRowkE2Emc(null, display, str, i5, 0L, null, null, strStringResource, 0L, (Function0) objRememberedValue, null, 0, null, null, composer, 6, 0, 15728);
                    SkillsSectionKt.SkillBody(skillRow, Intrinsics.areEqual(SkillsSectionKt.SkillsSection$lambda$3(mutableState4), skillRow.getId()), composer, 0);
                    mutableState = mutableState4;
                    PagePartsKt.RowActions(null, ComposableLambdaKt.rememberComposableLambda(-1768900188, true, new SkillsSectionKt$SkillsSection$2$1$1$4(memoryViewModel2, skillRow, mutableState3, mutableState), composer, 54), composer, 48, 1);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    composer2 = composer;
                    i2 = 0;
                    memoryViewModel = memoryViewModel2;
                    mutableState2 = mutableState3;
                    i3 = i4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.skills.ui.SkillsSectionKt$SkillsSection$3, reason: invalid class name */
        /* JADX INFO: compiled from: SkillsSection.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass3 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ List<AppKnowledgeRow> $drafts;
            final /* synthetic */ MutableState<String> $viewing$delegate;
            final /* synthetic */ MemoryViewModel $vm;

            AnonymousClass3(List<AppKnowledgeRow> list, MemoryViewModel memoryViewModel, MutableState<String> mutableState) {
                this.$drafts = list;
                this.$vm = memoryViewModel;
                this.$viewing$delegate = mutableState;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$2$lambda$1$lambda$0(AppKnowledgeRow appKnowledgeRow, MutableState mutableState) {
                SkillsSectionKt.SkillsSection$toggle(mutableState, appKnowledgeRow.getId());
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1842495856, i, -1, "com.wangzan101.mika.skills.ui.SkillsSection.<anonymous> (SkillsSection.kt:84)");
                }
                List<AppKnowledgeRow> list = this.$drafts;
                MemoryViewModel memoryViewModel = this.$vm;
                final MutableState<String> mutableState = this.$viewing$delegate;
                int i2 = 0;
                for (Object obj : list) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    final AppKnowledgeRow appKnowledgeRow = (AppKnowledgeRow) obj;
                    boolean z = i2 == 0;
                    boolean zAreEqual = Intrinsics.areEqual(SkillsSectionKt.SkillsSection$lambda$3(mutableState), appKnowledgeRow.getId());
                    composer.startReplaceGroup(-1633490746);
                    boolean zChangedInstance = composer.changedInstance(appKnowledgeRow);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.skills.ui.SkillsSectionKt$SkillsSection$3$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SkillsSectionKt.AnonymousClass3.invoke$lambda$2$lambda$1$lambda$0(appKnowledgeRow, mutableState);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue);
                    }
                    composer.endReplaceGroup();
                    SkillsSectionKt.AppKnowledgeItem(memoryViewModel, appKnowledgeRow, z, zAreEqual, (Function0) objRememberedValue, composer, 0);
                    i2 = i3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.skills.ui.SkillsSectionKt$SkillsSection$4, reason: invalid class name */
        /* JADX INFO: compiled from: SkillsSection.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass4 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ MutableState<SkillRow> $acting$delegate;
            final /* synthetic */ SkillsUi $ui;
            final /* synthetic */ MutableState<String> $viewing$delegate;
            final /* synthetic */ MemoryViewModel $vm;

            AnonymousClass4(SkillsUi skillsUi, MutableState<SkillRow> mutableState, MemoryViewModel memoryViewModel, MutableState<String> mutableState2) {
                this.$ui = skillsUi;
                this.$acting$delegate = mutableState;
                this.$vm = memoryViewModel;
                this.$viewing$delegate = mutableState2;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$8$lambda$7$lambda$6$lambda$5(SkillRow skillRow, MutableState mutableState) {
                SkillsSectionKt.SkillsSection$lambda$10(mutableState, skillRow);
                return Unit.INSTANCE;
            }

            /* JADX WARN: Code duplicated, block: B:31:0x00b4  */
            /* JADX WARN: Code duplicated, block: B:35:0x00c4  */
            /* JADX WARN: Code duplicated, block: B:39:0x00d8  */
            /* JADX WARN: Code duplicated, block: B:42:0x00e3  */
            /* JADX WARN: Code duplicated, block: B:43:0x00e5  */
            /* JADX WARN: Code duplicated, block: B:46:0x0179  */
            /* JADX WARN: Code duplicated, block: B:49:0x0185  */
            /* JADX WARN: Code duplicated, block: B:50:0x0189  */
            /* JADX WARN: Code duplicated, block: B:55:0x01bc  */
            /* JADX WARN: Code duplicated, block: B:58:0x01ef  */
            /* JADX WARN: Code duplicated, block: B:61:0x01f6  */
            /* JADX WARN: Code duplicated, block: B:62:0x01f9  */
            /* JADX WARN: Code duplicated, block: B:67:0x0213  */
            /* JADX WARN: Multi-variable type inference failed */
            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                String strStringResource;
                int i2;
                String strStringResource2;
                String strStringResource3;
                Object recent;
                String strStringResource4;
                int currentCompositeKeyHash;
                Function0<ComposeUiNode> constructor;
                Composer composerM3335constructorimpl;
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
                String description;
                int i3;
                boolean zChangedInstance;
                Object objRememberedValue;
                Composer composer2 = composer;
                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1281769433, i, -1, "com.wangzan101.mika.skills.ui.SkillsSection.<anonymous> (SkillsSection.kt:90)");
                }
                composer2.startReplaceGroup(875189363);
                char c = 2;
                String str = null;
                int i4 = 0;
                if (this.$ui.getInstalled().isEmpty()) {
                    PagePartsKt.EmptyNote(StringResources_androidKt.stringResource(R.string.skills_empty, composer2, 0), null, composer2, 0, 2);
                }
                composer.endReplaceGroup();
                List<SkillRow> installed = this.$ui.getInstalled();
                final MutableState<SkillRow> mutableState = this.$acting$delegate;
                MemoryViewModel memoryViewModel = this.$vm;
                MutableState<String> mutableState2 = this.$viewing$delegate;
                int i5 = 0;
                for (Object obj : installed) {
                    int i6 = i5 + 1;
                    if (i5 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    final SkillRow skillRow = (SkillRow) obj;
                    if (skillRow.getSuspended()) {
                        composer2.startReplaceGroup(-649880798);
                        i2 = R.string.skills_suspended;
                    } else {
                        if (skillRow.getTrial()) {
                            composer2.startReplaceGroup(-649879074);
                            i2 = R.string.skills_trial;
                        } else {
                            composer2.startReplaceGroup(1328630788);
                            composer.endReplaceGroup();
                            strStringResource = str;
                        }
                        String[] strArr = new String[4];
                        strStringResource2 = StringResources_androidKt.stringResource(R.string.skills_user_created, composer2, i4);
                        if (!skillRow.getUserCreated()) {
                            strStringResource2 = str;
                        }
                        strArr[i4] = strStringResource2;
                        strStringResource3 = StringResources_androidKt.stringResource(R.string.skills_imported, composer2, i4);
                        if (!skillRow.getImported()) {
                            strStringResource3 = str;
                        }
                        strArr[1] = strStringResource3;
                        strArr[c] = strStringResource;
                        recent = skillRow.getRecent();
                        if (((Collection) recent).isEmpty()) {
                            recent = str;
                        }
                        composer2.startReplaceGroup(875206221);
                        if (recent == null) {
                            strStringResource4 = str;
                        } else {
                            strStringResource4 = StringResources_androidKt.stringResource(R.string.skills_recent, new Object[]{CollectionsKt.joinToString$default((Iterable) recent, " · ", null, null, 0, null, null, 62, null)}, composer2, i4);
                        }
                        composer.endReplaceGroup();
                        strArr[3] = strStringResource4;
                        String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr), " · ", null, null, 0, null, null, 62, null);
                        Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "skill-row");
                        ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, i4);
                        ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, i4);
                        CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierTestTag);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                        composerM3335constructorimpl = Updater.m3335constructorimpl(composer);
                        Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                            composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer2, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                        String display = skillRow.getDisplay();
                        description = skillRow.getDescription();
                        if (StringsKt.isBlank(description)) {
                            description = null;
                        }
                        String str2 = description;
                        if (i5 == 0) {
                            i3 = 1;
                        } else {
                            i3 = i4;
                        }
                        composer2.startReplaceGroup(-1633490746);
                        zChangedInstance = composer2.changedInstance(skillRow);
                        objRememberedValue = composer.rememberedValue();
                        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.skills.ui.SkillsSectionKt$SkillsSection$4$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SkillsSectionKt.AnonymousClass4.invoke$lambda$8$lambda$7$lambda$6$lambda$5(skillRow, mutableState);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue);
                        }
                        composer.endReplaceGroup();
                        MutableState<String> mutableState3 = mutableState2;
                        RowsKt.m9161ListRowkE2Emc(null, display, str2, i3, 0L, null, null, strJoinToString$default, 0L, (Function0) objRememberedValue, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-1787370332, true, new SkillsSectionKt$SkillsSection$4$1$1$3(skillRow, memoryViewModel), composer2, 54), composer, 6, 3072, 7536);
                        SkillsSectionKt.SkillBody(skillRow, Intrinsics.areEqual(SkillsSectionKt.SkillsSection$lambda$3(mutableState3), skillRow.getId()), composer, 0);
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        composer2 = composer;
                        i4 = 0;
                        i5 = i6;
                        c = c;
                        memoryViewModel = memoryViewModel;
                        mutableState = mutableState;
                        mutableState2 = mutableState3;
                        str = null;
                    }
                    strStringResource = StringResources_androidKt.stringResource(i2, composer2, i4);
                    composer.endReplaceGroup();
                    String[] strArr2 = new String[4];
                    strStringResource2 = StringResources_androidKt.stringResource(R.string.skills_user_created, composer2, i4);
                    if (!skillRow.getUserCreated()) {
                        strStringResource2 = str;
                    }
                    strArr2[i4] = strStringResource2;
                    strStringResource3 = StringResources_androidKt.stringResource(R.string.skills_imported, composer2, i4);
                    if (!skillRow.getImported()) {
                        strStringResource3 = str;
                    }
                    strArr2[1] = strStringResource3;
                    strArr2[c] = strStringResource;
                    recent = skillRow.getRecent();
                    if (((Collection) recent).isEmpty()) {
                        recent = str;
                    }
                    composer2.startReplaceGroup(875206221);
                    if (recent == null) {
                        strStringResource4 = str;
                    } else {
                        strStringResource4 = StringResources_androidKt.stringResource(R.string.skills_recent, new Object[]{CollectionsKt.joinToString$default((Iterable) recent, " · ", null, null, 0, null, null, 62, null)}, composer2, i4);
                    }
                    composer.endReplaceGroup();
                    strArr2[3] = strStringResource4;
                    String strJoinToString$default2 = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr2), " · ", null, null, 0, null, null, 62, null);
                    Modifier modifierTestTag2 = TestTagKt.testTag(Modifier.INSTANCE, "skill-row");
                    ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, i4);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, i4);
                    CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierTestTag2);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                    composerM3335constructorimpl = Updater.m3335constructorimpl(composer);
                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3335constructorimpl.getInserting()) {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer2, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                    String display2 = skillRow.getDisplay();
                    description = skillRow.getDescription();
                    if (StringsKt.isBlank(description)) {
                        description = null;
                    }
                    String str3 = description;
                    if (i5 == 0) {
                        i3 = 1;
                    } else {
                        i3 = i4;
                    }
                    composer2.startReplaceGroup(-1633490746);
                    zChangedInstance = composer2.changedInstance(skillRow);
                    objRememberedValue = composer.rememberedValue();
                    if (zChangedInstance) {
                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.skills.ui.SkillsSectionKt$SkillsSection$4$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SkillsSectionKt.AnonymousClass4.invoke$lambda$8$lambda$7$lambda$6$lambda$5(skillRow, mutableState);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.skills.ui.SkillsSectionKt$SkillsSection$4$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SkillsSectionKt.AnonymousClass4.invoke$lambda$8$lambda$7$lambda$6$lambda$5(skillRow, mutableState);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue);
                    }
                    composer.endReplaceGroup();
                    MutableState<String> mutableState4 = mutableState2;
                    RowsKt.m9161ListRowkE2Emc(null, display2, str3, i3, 0L, null, null, strJoinToString$default2, 0L, (Function0) objRememberedValue, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-1787370332, true, new SkillsSectionKt$SkillsSection$4$1$1$3(skillRow, memoryViewModel), composer2, 54), composer, 6, 3072, 7536);
                    SkillsSectionKt.SkillBody(skillRow, Intrinsics.areEqual(SkillsSectionKt.SkillsSection$lambda$3(mutableState4), skillRow.getId()), composer, 0);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    composer2 = composer;
                    i4 = 0;
                    i5 = i6;
                    c = c;
                    memoryViewModel = memoryViewModel;
                    mutableState = mutableState;
                    mutableState2 = mutableState4;
                    str = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.skills.ui.SkillsSectionKt$SkillsSection$5, reason: invalid class name */
        /* JADX INFO: compiled from: SkillsSection.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass5 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ MutableState<Boolean> $importing$delegate;
            final /* synthetic */ Function0<Unit> $onMarket;

            AnonymousClass5(Function0<Unit> function0, MutableState<Boolean> mutableState) {
                this.$onMarket = function0;
                this.$importing$delegate = mutableState;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
                SkillsSectionKt.SkillsSection$lambda$13(mutableState, true);
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1669991138, i, -1, "com.wangzan101.mika.skills.ui.SkillsSection.<anonymous> (SkillsSection.kt:105)");
                }
                String strStringResource = StringResources_androidKt.stringResource(R.string.skills_import, composer, 0);
                composer.startReplaceGroup(5004770);
                final MutableState<Boolean> mutableState = this.$importing$delegate;
                Object objRememberedValue = composer.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.skills.ui.SkillsSectionKt$SkillsSection$5$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SkillsSectionKt.AnonymousClass5.invoke$lambda$1$lambda$0(mutableState);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                RowsKt.m9161ListRowkE2Emc(null, strStringResource, null, true, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, ComposableSingletons$SkillsSectionKt.INSTANCE.m8829getLambda$258979585$app_release(), composer, 805309446, 3072, 7668);
                RowsKt.m9161ListRowkE2Emc(null, StringResources_androidKt.stringResource(R.string.market_title, composer, 0), null, false, 0L, null, null, null, 0L, this.$onMarket, null, 0, null, ComposableSingletons$SkillsSectionKt.INSTANCE.m8827getLambda$1754812696$app_release(), composer, 6, 3072, 7676);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.skills.ui.SkillsSectionKt$SkillsSection$6, reason: invalid class name */
        /* JADX INFO: compiled from: SkillsSection.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass6 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ List<AppKnowledgeRow> $inUse;
            final /* synthetic */ MutableState<String> $viewing$delegate;
            final /* synthetic */ MemoryViewModel $vm;

            AnonymousClass6(List<AppKnowledgeRow> list, MemoryViewModel memoryViewModel, MutableState<String> mutableState) {
                this.$inUse = list;
                this.$vm = memoryViewModel;
                this.$viewing$delegate = mutableState;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$2$lambda$1$lambda$0(AppKnowledgeRow appKnowledgeRow, MutableState mutableState) {
                SkillsSectionKt.SkillsSection$toggle(mutableState, appKnowledgeRow.getId());
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(174986306, i, -1, "com.wangzan101.mika.skills.ui.SkillsSection.<anonymous> (SkillsSection.kt:116)");
                }
                List<AppKnowledgeRow> list = this.$inUse;
                MemoryViewModel memoryViewModel = this.$vm;
                final MutableState<String> mutableState = this.$viewing$delegate;
                int i2 = 0;
                for (Object obj : list) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    final AppKnowledgeRow appKnowledgeRow = (AppKnowledgeRow) obj;
                    boolean z = i2 == 0;
                    boolean zAreEqual = Intrinsics.areEqual(SkillsSectionKt.SkillsSection$lambda$3(mutableState), appKnowledgeRow.getId());
                    composer.startReplaceGroup(-1633490746);
                    boolean zChangedInstance = composer.changedInstance(appKnowledgeRow);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.skills.ui.SkillsSectionKt$SkillsSection$6$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SkillsSectionKt.AnonymousClass6.invoke$lambda$2$lambda$1$lambda$0(appKnowledgeRow, mutableState);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue);
                    }
                    composer.endReplaceGroup();
                    SkillsSectionKt.AppKnowledgeItem(memoryViewModel, appKnowledgeRow, z, zAreEqual, (Function0) objRememberedValue, composer, 0);
                    i2 = i3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit SkillsSection$lambda$26$lambda$17$lambda$16(SkillRow skillRow, MutableState mutableState) {
            SkillsSection$toggle(mutableState, skillRow.getId());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit SkillsSection$lambda$26$lambda$19$lambda$18(SkillRow skillRow, Context context) {
            Intent intentPutExtra = new Intent("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.SUBJECT", skillRow.getDisplay()).putExtra("android.intent.extra.TEXT", SkillImport.INSTANCE.shareable(skillRow.getMarkdown()));
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
            context.startActivity(Intent.createChooser(intentPutExtra, null));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit SkillsSection$lambda$26$lambda$21$lambda$20(MemoryViewModel memoryViewModel, SkillRow skillRow) {
            memoryViewModel.restorePreviousSkill(skillRow.getName());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit SkillsSection$lambda$26$lambda$23$lambda$22(MemoryViewModel memoryViewModel, SkillRow skillRow) {
            memoryViewModel.deleteSkill(skillRow.getName());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit SkillsSection$lambda$26$lambda$25$lambda$24(MutableState mutableState) {
            mutableState.setValue(null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String SkillsSection$lambda$28(MutableState<String> mutableState) {
            return mutableState.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String SkillsSection$lambda$31(MutableState<String> mutableState) {
            return mutableState.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit SkillsSection$lambda$34$lambda$33(MutableState mutableState) {
            SkillsSection$lambda$13(mutableState, false);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.skills.ui.SkillsSectionKt$SkillsSection$10, reason: invalid class name */
        /* JADX INFO: compiled from: SkillsSection.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass10 implements Function2<Composer, Integer, Unit> {
            final /* synthetic */ MutableState<Boolean> $importing$delegate;
            final /* synthetic */ MutableState<String> $problem$delegate;
            final /* synthetic */ MutableState<String> $text$delegate;
            final /* synthetic */ MemoryViewModel $vm;

            AnonymousClass10(MemoryViewModel memoryViewModel, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<Boolean> mutableState3) {
                this.$vm = memoryViewModel;
                this.$text$delegate = mutableState;
                this.$problem$delegate = mutableState2;
                this.$importing$delegate = mutableState3;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                invoke(composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(MemoryViewModel memoryViewModel, MutableState mutableState, MutableState mutableState2, MutableState mutableState3) {
                SkillsSectionKt.SkillsSection$lambda$32(mutableState2, memoryViewModel.importSkill(SkillsSectionKt.SkillsSection$lambda$28(mutableState)));
                if (SkillsSectionKt.SkillsSection$lambda$31(mutableState2) == null) {
                    SkillsSectionKt.SkillsSection$lambda$13(mutableState3, false);
                }
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer, int i) {
                if ((i & 3) == 2 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1530006765, i, -1, "com.wangzan101.mika.skills.ui.SkillsSection.<anonymous> (SkillsSection.kt:154)");
                }
                composer.startReplaceGroup(-1224400529);
                boolean zChangedInstance = composer.changedInstance(this.$vm);
                final MemoryViewModel memoryViewModel = this.$vm;
                final MutableState<String> mutableState = this.$text$delegate;
                final MutableState<String> mutableState2 = this.$problem$delegate;
                final MutableState<Boolean> mutableState3 = this.$importing$delegate;
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.skills.ui.SkillsSectionKt$SkillsSection$10$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SkillsSectionKt.AnonymousClass10.invoke$lambda$1$lambda$0(memoryViewModel, mutableState, mutableState2, mutableState3);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                ButtonKt.TextButton((Function0) objRememberedValue, null, !StringsKt.isBlank(SkillsSectionKt.SkillsSection$lambda$28(this.$text$delegate)), null, null, null, null, null, null, ComposableSingletons$SkillsSectionKt.INSTANCE.m8826getLambda$1348901718$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, 506);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.skills.ui.SkillsSectionKt$SkillsSection$11, reason: invalid class name */
        /* JADX INFO: compiled from: SkillsSection.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass11 implements Function2<Composer, Integer, Unit> {
            final /* synthetic */ MutableState<Boolean> $importing$delegate;

            AnonymousClass11(MutableState<Boolean> mutableState) {
                this.$importing$delegate = mutableState;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
                SkillsSectionKt.SkillsSection$lambda$13(mutableState, false);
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
                    ComposerKt.traceEventStart(-2041670098, i, -1, "com.wangzan101.mika.skills.ui.SkillsSection.<anonymous> (SkillsSection.kt:158)");
                }
                composer.startReplaceGroup(5004770);
                final MutableState<Boolean> mutableState = this.$importing$delegate;
                Object objRememberedValue = composer.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.skills.ui.SkillsSectionKt$SkillsSection$11$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SkillsSectionKt.AnonymousClass11.invoke$lambda$1$lambda$0(mutableState);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$SkillsSectionKt.INSTANCE.m8830getLambda$625611285$app_release(), composer, 805306374, 510);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String SkillsSection$lambda$40$lambda$36(MutableState<String> mutableState) {
            return mutableState.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit SkillsSection$lambda$40$lambda$39$lambda$38(MutableState mutableState) {
            mutableState.setValue(null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void AppKnowledgeItem(final MemoryViewModel memoryViewModel, final AppKnowledgeRow appKnowledgeRow, final boolean z, final boolean z2, final Function0<Unit> function0, Composer composer, final int i) {
            int i2;
            String strTr;
            Composer composer2;
            Composer composerStartRestartGroup = composer.startRestartGroup(1255527132);
            if ((i & 6) == 0) {
                i2 = (composerStartRestartGroup.changedInstance(memoryViewModel) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            if ((i & 48) == 0) {
                i2 |= composerStartRestartGroup.changedInstance(appKnowledgeRow) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                i2 |= composerStartRestartGroup.changed(z) ? 256 : 128;
            }
            if ((i & 3072) == 0) {
                i2 |= composerStartRestartGroup.changed(z2) ? 2048 : 1024;
            }
            if ((i & CpioConstants.C_ISBLK) == 0) {
                i2 |= composerStartRestartGroup.changedInstance(function0) ? 16384 : 8192;
            }
            int i3 = i2;
            if ((i3 & 9363) != 9362 || !composerStartRestartGroup.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1255527132, i3, -1, "com.wangzan101.mika.skills.ui.AppKnowledgeItem (SkillsSection.kt:176)");
                }
                composerStartRestartGroup.startReplaceGroup(-324230829);
                if (appKnowledgeRow.getReplaced()) {
                    strTr = UiTextKt.tr(R.string.skills_app_replaced, new Object[0]);
                } else {
                    AppKnowledgeStage stage = appKnowledgeRow.getStage();
                    if (stage == AppKnowledgeStage.Draft) {
                        strTr = UiTextKt.tr(appKnowledgeRow.getRevision() ? R.string.skills_app_revision : R.string.skills_app_addition, new Object[0]);
                    } else if (stage == AppKnowledgeStage.Trial) {
                        strTr = StringResources_androidKt.stringResource(R.string.skills_trial, composerStartRestartGroup, 0);
                    } else if (stage == AppKnowledgeStage.Verified) {
                        strTr = UiTextKt.tr(R.string.skills_verified, new Object[0]);
                    } else {
                        if (stage != AppKnowledgeStage.Archived) {
                            throw new NoWhenBranchMatchedException();
                        }
                        strTr = UiTextKt.tr(R.string.skills_archived, new Object[0]);
                    }
                }
                String str = strTr;
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                Modifier.Companion companion = Modifier.INSTANCE;
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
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
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                RowsKt.m9161ListRowkE2Emc(null, appKnowledgeRow.getName(), str, z, 0L, null, null, null, 0L, function0, null, 0, null, null, composerStartRestartGroup, ((i3 << 3) & 7168) | 6 | ((i3 << 15) & 1879048192), 0, 15856);
                composer2 = composerStartRestartGroup;
                ChangesAndText(appKnowledgeRow.getChangedLines(), z2, ComposableLambdaKt.rememberComposableLambda(866723778, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.skills.ui.SkillsSectionKt$AppKnowledgeItem$1$1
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
                            ComposerKt.traceEventStart(866723778, i4, -1, "com.wangzan101.mika.skills.ui.AppKnowledgeItem.<anonymous>.<anonymous> (SkillsSection.kt:186)");
                        }
                        TextKt.m2375Text4IGK_g(appKnowledgeRow.getMarkdown(), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(6), 0.0f, 0.0f, 13, null), MikaTheme.INSTANCE.getColors(composer3, 6).getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer3, 48, 1572864, 65528);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer2, 54), composer2, ((i3 >> 6) & 112) | 384);
                PagePartsKt.RowActions(null, ComposableLambdaKt.rememberComposableLambda(526768931, true, new SkillsSectionKt$AppKnowledgeItem$1$2(z2, function0, appKnowledgeRow, memoryViewModel), composer2, 54), composer2, 48, 1);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                composer2 = composerStartRestartGroup;
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.skills.ui.SkillsSectionKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SkillsSectionKt.AppKnowledgeItem$lambda$43(memoryViewModel, appKnowledgeRow, z, z2, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void SkillBody(final SkillRow skillRow, final boolean z, Composer composer, final int i) {
            int i2;
            Composer composerStartRestartGroup = composer.startRestartGroup(76479714);
            if ((i & 6) == 0) {
                i2 = (composerStartRestartGroup.changedInstance(skillRow) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            if ((i & 48) == 0) {
                i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
            }
            if ((i2 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
                composerStartRestartGroup.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(76479714, i2, -1, "com.wangzan101.mika.skills.ui.SkillBody (SkillsSection.kt:198)");
                }
                ChangesAndText(skillRow.getChangedLines(), z, ComposableLambdaKt.rememberComposableLambda(-817329710, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.skills.ui.SkillsSectionKt.SkillBody.1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i3) {
                        if ((i3 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-817329710, i3, -1, "com.wangzan101.mika.skills.ui.SkillBody.<anonymous> (SkillsSection.kt:199)");
                        }
                        String markdown = skillRow.getMarkdown();
                        composer2.startReplaceGroup(5004770);
                        boolean zChanged = composer2.changed(markdown);
                        SkillRow skillRow2 = skillRow;
                        Object objRememberedValue = composer2.rememberedValue();
                        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = SkillsSectionKt.skillPreviewBody(skillRow2.getMarkdown());
                            composer2.updateRememberedValue(objRememberedValue);
                        }
                        composer2.endReplaceGroup();
                        SkillReadingViewKt.SkillReadingView((String) objRememberedValue, composer2, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, (i2 & 112) | 384);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.skills.ui.SkillsSectionKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SkillsSectionKt.SkillBody$lambda$44(skillRow, z, i, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }

        public static final String skillPreviewBody(String markdown) {
            Intrinsics.checkNotNullParameter(markdown, "markdown");
            Pair<Map<String, Object>, String> pair = FrontMatter.INSTANCE.parse(markdown);
            Map<String, Object> mapComponent1 = pair.component1();
            String strComponent2 = pair.component2();
            return (!(mapComponent1.get("name") instanceof String) || StringsKt.isBlank(strComponent2)) ? markdown : strComponent2;
        }

        private static final void ChangesAndText(final List<String> list, final boolean z, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i) {
            Composer composer2;
            Composer composer3;
            Composer composerStartRestartGroup = composer.startRestartGroup(123538680);
            int i2 = (i & 6) == 0 ? (composerStartRestartGroup.changedInstance(list) ? 4 : 2) | i : i;
            if ((i & 48) == 0) {
                i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                i2 |= composerStartRestartGroup.changedInstance(function2) ? 256 : 128;
            }
            int i3 = i2;
            if ((i3 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(123538680, i3, -1, "com.wangzan101.mika.skills.ui.ChangesAndText (SkillsSection.kt:211)");
                }
                MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                if (list.isEmpty() && !z) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.skills.ui.SkillsSectionKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return SkillsSectionKt.ChangesAndText$lambda$45(list, z, function2, i, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                float f = 16;
                Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(f), 0.0f, Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(12), 2, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM687paddingqDBjuR0$default);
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
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(967350399);
                if (list.isEmpty()) {
                    composer2 = composerStartRestartGroup;
                } else {
                    composer2 = composerStartRestartGroup;
                    TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.skills_changed_lines, composerStartRestartGroup, 0), (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer2, 0, 1572864, 65530);
                    for (String str : list) {
                        TextKt.m2375Text4IGK_g(str, (Modifier) null, StringsKt.startsWith$default(str, "+", false, 2, (Object) null) ? colors.getOk() : colors.getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer2, 0, 1572864, 65530);
                    }
                }
                composer2.endReplaceGroup();
                composer3 = composer2;
                composer3.startReplaceGroup(967358553);
                if (z) {
                    function2.invoke(composer3, Integer.valueOf((i3 >> 6) & 14));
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
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                composer3 = composerStartRestartGroup;
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composer3.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup2 != null) {
                scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.wangzan101.mika.skills.ui.SkillsSectionKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SkillsSectionKt.ChangesAndText$lambda$48(list, z, function2, i, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void SkillsSection$lambda$10(MutableState<SkillRow> mutableState, SkillRow skillRow) {
            mutableState.setValue(skillRow);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void SkillsSection$lambda$29(MutableState<String> mutableState, String str) {
            mutableState.setValue(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void SkillsSection$lambda$32(MutableState<String> mutableState, String str) {
            mutableState.setValue(str);
        }
    }

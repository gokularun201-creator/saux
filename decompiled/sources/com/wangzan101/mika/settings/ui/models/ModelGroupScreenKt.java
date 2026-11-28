package com.wangzan101.mika.settings.ui.models;

import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.ListSaverKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.saveable.SaverScope;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.vector.ImageVector;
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
import androidx.compose.ui.unit.TextUnitKt;
import androidx.profileinstaller.ProfileVerifier;
import com.wangzan101.mika.core.model.Capabilities;
import com.wangzan101.mika.core.model.GroupLimits;
import com.wangzan101.mika.core.model.GroupMember;
import com.wangzan101.mika.core.model.GroupStrategy;
import com.wangzan101.mika.core.model.ModelGroup;
import com.wangzan101.mika.core.model.ModelRole;
import com.wangzan101.mika.settings.ModelContextSettings;
import com.wangzan101.mika.settings.ModelOption;
import com.wangzan101.mika.settings.Provider;
import com.wangzan101.mika.settings.ProviderConfig;
import com.wangzan101.mika.settings.RoleChoices;
import com.wangzan101.mika.ui.components.ButtonKind;
import com.wangzan101.mika.ui.components.ButtonSize;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.components.TileTone;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.ui.theme.MikaType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.compress.archivers.zip.UnixStat;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: ModelGroupScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000^\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0010\u001aE\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00060\rH\u0007¢\u0006\u0002\u0010\u000f\u001a½\u0001\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\"\u0010\u0012\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00132\"\u0010\u0017\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00132*\u0010\u0018\u001a&\b\u0001\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00192\u001a\b\u0002\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00160\u0013H\u0007¢\u0006\u0002\u0010\u001c\u001a(\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001fH\u0002\u001aK\u0010!\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\u0018\u0010$\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00060\u0013H\u0003¢\u0006\u0002\u0010%\" \u0010\u0000\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0004\u0012\u00020\u00040\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&²\u0006\n\u0010'\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\n\u0010(\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\n\u0010)\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\u0010\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002X\u008a\u008e\u0002²\u0006\n\u0010+\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\f\u0010,\u001a\u0004\u0018\u00010\u000eX\u008a\u008e\u0002²\u0006\f\u0010-\u001a\u0004\u0018\u00010\u000eX\u008a\u008e\u0002²\u0006\n\u0010.\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\n\u0010/\u001a\u00020\u0016X\u008a\u008e\u0002"}, d2 = {"GroupMembersSaver", "Landroidx/compose/runtime/saveable/Saver;", "", "Lcom/wangzan101/mika/core/model/GroupMember;", "", "ModelGroupsScreen", "", "ui", "Lcom/wangzan101/mika/settings/ui/models/ModelSetupUi;", "onBack", "Lkotlin/Function0;", "onNew", "onEdit", "Lkotlin/Function1;", "", "(Lcom/wangzan101/mika/settings/ui/models/ModelSetupUi;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "ModelGroupEditorScreen", "groupId", "onSave", "Lkotlin/Function2;", "Lcom/wangzan101/mika/core/model/ModelGroup;", "Lkotlin/coroutines/Continuation;", "", "onDelete", "ensureConfig", "Lkotlin/Function3;", "onSetContext", "Lcom/wangzan101/mika/settings/ModelContextSettings;", "(Lcom/wangzan101/mika/settings/ui/models/ModelSetupUi;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "swapped", "i", "", "j", "AddMemberDialog", "existing", "onDismiss", "onAdd", "(Lcom/wangzan101/mika/settings/ui/models/ModelSetupUi;Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "app_release", "name", "strategy", "sticky", "members", "adding", "contextFor", "error", "saving", "confirmDelete"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ModelGroupScreenKt {
    private static final Saver<List<GroupMember>, Object> GroupMembersSaver = ListSaverKt.listSaver(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ModelGroupScreenKt.GroupMembersSaver$lambda$1((SaverScope) obj, (List) obj2);
        }
    }, new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda8
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ModelGroupScreenKt.GroupMembersSaver$lambda$4((List) obj);
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddMemberDialog$lambda$62(ModelSetupUi modelSetupUi, List list, Function0 function0, Function2 function2, int i, Composer composer, int i2) {
        AddMemberDialog(modelSetupUi, list, function0, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModelGroupEditorScreen$lambda$60(ModelSetupUi modelSetupUi, String str, Function0 function0, Function2 function2, Function2 function3, Function3 function4, Function2 function5, int i, int i2, Composer composer, int i3) {
        ModelGroupEditorScreen(modelSetupUi, str, function0, function2, function3, function4, function5, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ModelGroupEditorScreen$lambda$7$lambda$6(String str, ModelContextSettings modelContextSettings) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(modelContextSettings, "<unused var>");
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModelGroupsScreen$lambda$5(ModelSetupUi modelSetupUi, Function0 function0, Function0 function1, Function1 function2, int i, Composer composer, int i2) {
        ModelGroupsScreen(modelSetupUi, function0, function1, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List GroupMembersSaver$lambda$1(SaverScope listSaver, List members) {
        Intrinsics.checkNotNullParameter(listSaver, "$this$listSaver");
        Intrinsics.checkNotNullParameter(members, "members");
        List<GroupMember> list = members;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (GroupMember groupMember : list) {
            String[] strArr = new String[6];
            strArr[0] = groupMember.getConfigId();
            strArr[1] = String.valueOf(groupMember.getPriority());
            strArr[2] = String.valueOf(groupMember.getWeight());
            strArr[3] = String.valueOf(groupMember.getEnabled());
            String reasoningEffort = groupMember.getReasoningEffort();
            String str = "";
            if (reasoningEffort == null) {
                reasoningEffort = "";
            }
            strArr[4] = reasoningEffort;
            Integer costRank = groupMember.getCostRank();
            String string = costRank != null ? costRank.toString() : null;
            if (string != null) {
                str = string;
            }
            strArr[5] = str;
            arrayList.add(CollectionsKt.joinToString$default(CollectionsKt.listOf((Object[]) strArr), "\u001f", null, null, 0, null, null, 62, null));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List GroupMembersSaver$lambda$4(List rows) {
        Intrinsics.checkNotNullParameter(rows, "rows");
        ArrayList arrayList = new ArrayList();
        Iterator it = rows.iterator();
        while (it.hasNext()) {
            List listSplit$default = StringsKt.split$default((CharSequence) it.next(), new char[]{31}, false, 0, 6, (Object) null);
            Object groupMember = null;
            if (listSplit$default.size() >= 6 && ((CharSequence) listSplit$default.get(0)).length() != 0) {
                String str = (String) listSplit$default.get(0);
                Integer intOrNull = StringsKt.toIntOrNull((String) listSplit$default.get(1));
                int iIntValue = intOrNull != null ? intOrNull.intValue() : 0;
                Integer intOrNull2 = StringsKt.toIntOrNull((String) listSplit$default.get(2));
                int iCoerceIn = RangesKt.coerceIn(intOrNull2 != null ? intOrNull2.intValue() : 1, 1, 100);
                Boolean booleanStrictOrNull = StringsKt.toBooleanStrictOrNull((String) listSplit$default.get(3));
                boolean zBooleanValue = booleanStrictOrNull != null ? booleanStrictOrNull.booleanValue() : true;
                CharSequence charSequence = (CharSequence) listSplit$default.get(4);
                groupMember = new GroupMember(str, iIntValue, iCoerceIn, zBooleanValue, (String) (StringsKt.isBlank(charSequence) ? null : charSequence), StringsKt.toIntOrNull((String) listSplit$default.get(5)));
            }
            if (groupMember != null) {
                arrayList.add(groupMember);
            }
        }
        return arrayList;
    }

    public static final void ModelGroupsScreen(final ModelSetupUi ui, final Function0<Unit> onBack, final Function0<Unit> onNew, final Function1<? super String, Unit> onEdit, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(ui, "ui");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Intrinsics.checkNotNullParameter(onNew, "onNew");
        Intrinsics.checkNotNullParameter(onEdit, "onEdit");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1862337452);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(ui) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onBack) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onNew) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onEdit) ? 2048 : 1024;
        }
        if ((i2 & 1171) != 1170 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1862337452, i2, -1, "com.wangzan101.mika.settings.ui.models.ModelGroupsScreen (ModelGroupScreen.kt:88)");
            }
            final MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            ModelsScreenKt.Page(ModelsCopy.INSTANCE.getGROUPS(), onBack, ComposableLambdaKt.rememberComposableLambda(-278716302, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt.ModelGroupsScreen.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$ModelGroupsScreen$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: ModelGroupScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class C02531 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ MikaColors $c;
                    final /* synthetic */ Function1<String, Unit> $onEdit;
                    final /* synthetic */ ModelSetupUi $ui;

                    /* JADX WARN: Multi-variable type inference failed */
                    C02531(ModelSetupUi modelSetupUi, Function1<? super String, Unit> function1, MikaColors mikaColors) {
                        this.$ui = modelSetupUi;
                        this.$onEdit = function1;
                        this.$c = mikaColors;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$4$lambda$1$lambda$0(Function1 function1, ModelGroup modelGroup) {
                        function1.invoke(modelGroup.getId());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                        char c;
                        boolean z;
                        Composer composer2 = composer;
                        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                        if ((i & 17) == 16 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(950741353, i, -1, "com.wangzan101.mika.settings.ui.models.ModelGroupsScreen.<anonymous>.<anonymous> (ModelGroupScreen.kt:96)");
                        }
                        List<ModelGroup> groups = this.$ui.getGroups();
                        final Function1<String, Unit> function1 = this.$onEdit;
                        ModelSetupUi modelSetupUi = this.$ui;
                        MikaColors mikaColors = this.$c;
                        boolean z2 = false;
                        int i2 = 0;
                        for (Object obj : groups) {
                            int i3 = i2 + 1;
                            if (i2 < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            final ModelGroup modelGroup = (ModelGroup) obj;
                            String name = modelGroup.getName();
                            boolean z3 = i2 == 0 ? true : z2;
                            composer2.startReplaceGroup(-1633490746);
                            boolean zChanged = composer2.changed(function1) | composer2.changedInstance(modelGroup);
                            Object objRememberedValue = composer.rememberedValue();
                            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$ModelGroupsScreen$1$1$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return ModelGroupScreenKt.C16601.C02531.invoke$lambda$4$lambda$1$lambda$0(function1, modelGroup);
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue);
                            }
                            composer.endReplaceGroup();
                            MikaColors mikaColors2 = mikaColors;
                            int i4 = i2;
                            ModelSetupUi modelSetupUi2 = modelSetupUi;
                            Function1<String, Unit> function2 = function1;
                            RowsKt.m9161ListRowkE2Emc(null, name, null, z3, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, ComposableLambdaKt.rememberComposableLambda(174174569, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$ModelGroupsScreen$1$1$1$2
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer3, Integer num) {
                                    invoke(rowScope, composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope ListRow, Composer composer3, int i5) {
                                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                    if ((i5 & 17) == 16 && composer3.getSkipping()) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(174174569, i5, -1, "com.wangzan101.mika.settings.ui.models.ModelGroupsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ModelGroupScreen.kt:98)");
                                    }
                                    RowsKt.RowValue(ModelsCopy.INSTANCE.groupCount(modelGroup.getEnabledMembers().size()), null, composer3, 0, 2);
                                    RowsKt.RowChevron(composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer2, 54), composer, 6, 3072, 7668);
                            String id = modelGroup.getId();
                            RoleChoices roles = modelSetupUi2.getRoles();
                            composer.startReplaceGroup(-1633490746);
                            boolean zChanged2 = composer.changed(id) | composer.changed(roles);
                            Object objRememberedValue2 = composer.rememberedValue();
                            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue2 = ModelsCopy.INSTANCE.groupRoles(modelSetupUi2.getRoles(), modelGroup.getId());
                                composer.updateRememberedValue(objRememberedValue2);
                            }
                            String str = (String) objRememberedValue2;
                            composer.endReplaceGroup();
                            composer.startReplaceGroup(-1165580017);
                            if (str.length() > 0) {
                                float f = 16;
                                Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(f), 0.0f, Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(10), 2, null);
                                ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer, 0);
                                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM687paddingqDBjuR0$default);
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
                                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                                c = 16;
                                TextKt.m2375Text4IGK_g(str, (Modifier) null, mikaColors2.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer, 0, 1572864, 65530);
                                ComposerKt.sourceInformationMarkerEnd(composer);
                                composer.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer);
                                ComposerKt.sourceInformationMarkerEnd(composer);
                                ComposerKt.sourceInformationMarkerEnd(composer);
                            } else {
                                c = 16;
                            }
                            composer.endReplaceGroup();
                            composer.startReplaceGroup(-1165571183);
                            if (i4 != CollectionsKt.getLastIndex(modelSetupUi2.getGroups())) {
                                z = false;
                                RowsKt.m9158HairlinekHDZbjc(0.0f, composer, 0, 1);
                            } else {
                                z = false;
                            }
                            composer.endReplaceGroup();
                            i2 = i3;
                            mikaColors = mikaColors2;
                            modelSetupUi = modelSetupUi2;
                            function1 = function2;
                            boolean z4 = z;
                            composer2 = composer;
                            z2 = z4;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }

                public final void invoke(Composer composer2, int i3) {
                    Composer composer3;
                    if ((i3 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-278716302, i3, -1, "com.wangzan101.mika.settings.ui.models.ModelGroupsScreen.<anonymous> (ModelGroupScreen.kt:91)");
                    }
                    TextKt.m2375Text4IGK_g(ModelsCopy.INSTANCE.getGroupLead(), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(4), 0.0f, Dp.m6302constructorimpl(12), 5, null), colors.getInk2(), TextUnitKt.getSp(14.5d), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(22), 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 3120, 6, 130032);
                    if (ui.getGroups().isEmpty()) {
                        composer3 = composer2;
                        composer3.startReplaceGroup(-1065397321);
                        RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getGroupEmpty(), null, 0L, composer2, 0, 6);
                        composer2.endReplaceGroup();
                    } else {
                        composer3 = composer2;
                        composer3.startReplaceGroup(-1065311420);
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(950741353, true, new C02531(ui, onEdit, colors), composer3, 54), composer3, 48, 1);
                        composer2.endReplaceGroup();
                    }
                    Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null);
                    final MikaColors mikaColors = colors;
                    final Function0<Unit> function0 = onNew;
                    SurfacesKt.GroupCard(modifierM687paddingqDBjuR0$default, ComposableLambdaKt.rememberComposableLambda(-1678963515, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt.ModelGroupsScreen.1.2
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer4, Integer num) {
                            invoke(columnScope, composer4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope GroupCard, Composer composer4, int i4) {
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i4 & 17) == 16 && composer4.getSkipping()) {
                                composer4.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1678963515, i4, -1, "com.wangzan101.mika.settings.ui.models.ModelGroupsScreen.<anonymous>.<anonymous> (ModelGroupScreen.kt:112)");
                            }
                            RowsKt.m9161ListRowkE2Emc(MikaIcons.INSTANCE.getPlus(), ModelsCopy.INSTANCE.getNEW_GROUP(), null, true, mikaColors.getAccent(), TileTone.Accent, null, null, 0L, function0, null, 0, null, null, composer4, 199686, 0, 15812);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer3, 54), composer3, 54, 0);
                    RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getGroupFooter(), null, 0L, composer2, 0, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, (i2 & 112) | 384);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ModelGroupScreenKt.ModelGroupsScreen$lambda$5(ui, onBack, onNew, onEdit, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0187 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:101:0x0189  */
    /* JADX WARN: Code duplicated, block: B:104:0x0199  */
    /* JADX WARN: Code duplicated, block: B:109:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:113:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:115:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:118:0x021a  */
    /* JADX WARN: Code duplicated, block: B:120:0x0222  */
    /* JADX WARN: Code duplicated, block: B:123:0x0256  */
    /* JADX WARN: Code duplicated, block: B:125:0x025e  */
    /* JADX WARN: Code duplicated, block: B:128:0x028c  */
    /* JADX WARN: Code duplicated, block: B:130:0x0294  */
    /* JADX WARN: Code duplicated, block: B:133:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:134:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:137:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:140:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:143:0x0319  */
    /* JADX WARN: Code duplicated, block: B:146:0x033b  */
    /* JADX WARN: Code duplicated, block: B:149:0x034f  */
    /* JADX WARN: Code duplicated, block: B:151:0x0355  */
    /* JADX WARN: Code duplicated, block: B:155:0x0390  */
    /* JADX WARN: Code duplicated, block: B:157:0x0398  */
    /* JADX WARN: Code duplicated, block: B:161:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:162:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:164:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:168:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:171:0x0402  */
    /* JADX WARN: Code duplicated, block: B:173:0x040a  */
    /* JADX WARN: Code duplicated, block: B:176:0x042d  */
    /* JADX WARN: Code duplicated, block: B:179:0x0438  */
    /* JADX WARN: Code duplicated, block: B:183:0x044d  */
    /* JADX WARN: Code duplicated, block: B:186:0x0463  */
    /* JADX WARN: Code duplicated, block: B:189:0x0471  */
    /* JADX WARN: Code duplicated, block: B:196:0x048a  */
    /* JADX WARN: Code duplicated, block: B:199:0x0490  */
    /* JADX WARN: Code duplicated, block: B:201:0x0496  */
    /* JADX WARN: Code duplicated, block: B:203:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:207:0x0516  */
    /* JADX WARN: Code duplicated, block: B:209:0x052c  */
    /* JADX WARN: Code duplicated, block: B:210:0x0537  */
    /* JADX WARN: Code duplicated, block: B:213:0x055f  */
    /* JADX WARN: Code duplicated, block: B:215:0x0567  */
    /* JADX WARN: Code duplicated, block: B:217:0x0589  */
    /* JADX WARN: Code duplicated, block: B:220:0x059f  */
    /* JADX WARN: Code duplicated, block: B:221:0x05a5  */
    /* JADX WARN: Code duplicated, block: B:223:0x05b3  */
    /* JADX WARN: Code duplicated, block: B:224:0x05b7  */
    /* JADX WARN: Code duplicated, block: B:226:0x05bd  */
    /* JADX WARN: Code duplicated, block: B:232:0x05d2  */
    /* JADX WARN: Code duplicated, block: B:235:0x05eb  */
    /* JADX WARN: Code duplicated, block: B:238:0x05f9  */
    /* JADX WARN: Code duplicated, block: B:242:0x0605  */
    /* JADX WARN: Code duplicated, block: B:245:0x0624  */
    /* JADX WARN: Code duplicated, block: B:250:0x064c  */
    /* JADX WARN: Code duplicated, block: B:257:0x06d7  */
    /* JADX WARN: Code duplicated, block: B:260:0x06e0  */
    /* JADX WARN: Code duplicated, block: B:264:0x06eb  */
    /* JADX WARN: Code duplicated, block: B:268:0x039b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:269:0x01ac A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:272:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:84:0x0105  */
    /* JADX WARN: Code duplicated, block: B:88:0x0119  */
    /* JADX WARN: Code duplicated, block: B:91:0x0142  */
    /* JADX WARN: Code duplicated, block: B:94:0x0170  */
    /* JADX WARN: Code duplicated, block: B:95:0x0172  */
    /* JADX WARN: Code duplicated, block: B:98:0x017f  */
    public static final void ModelGroupEditorScreen(final ModelSetupUi ui, final String str, final Function0<Unit> onBack, final Function2<? super ModelGroup, ? super Continuation<? super Boolean>, ? extends Object> onSave, final Function2<? super String, ? super Continuation<? super Unit>, ? extends Object> onDelete, final Function3<? super String, ? super String, ? super Continuation<? super String>, ? extends Object> ensureConfig, Function2<? super String, ? super ModelContextSettings, Boolean> function2, Composer composer, final int i, final int i2) {
        int i3;
        Function2<? super String, ? super ModelContextSettings, Boolean> function3;
        int i4;
        Object objRememberedValue;
        CoroutineScope coroutineScope;
        boolean z;
        boolean zChanged;
        Object objRememberedValue2;
        Iterator<T> it;
        Object next;
        final ModelGroup modelGroup;
        boolean zChangedInstance;
        Object objRememberedValue3;
        Function2<? super String, ? super ModelContextSettings, Boolean> function4;
        MutableState mutableState;
        boolean zChangedInstance2;
        Object objRememberedValue4;
        boolean zChangedInstance3;
        Object objRememberedValue5;
        boolean zChangedInstance4;
        Object objRememberedValue6;
        final MutableState mutableStateRememberSaveable;
        Object objRememberedValue7;
        int i5;
        SnapshotMutationPolicy snapshotMutationPolicy;
        MutableState mutableState2;
        Object objRememberedValue8;
        MutableState mutableState3;
        Object objRememberedValue9;
        final MutableState mutableState4;
        Object objRememberedValue10;
        Object objRememberedValue11;
        MutableState mutableState5;
        String id;
        ArrayList arrayList;
        int i6;
        boolean raceReadOnly;
        GroupLimits groupLimits;
        boolean zChangedInstance5;
        Object objRememberedValue12;
        boolean zChangedInstance6;
        Object objRememberedValue13;
        MutableState mutableState6;
        boolean z2;
        boolean z3;
        ModelsCopy modelsCopy;
        String strModelGroupEditorScreen$lambda$13;
        String strEditGroup;
        final MutableState mutableState7;
        final CoroutineScope coroutineScope2;
        int i7;
        String strModelGroupEditorScreen$lambda$31;
        final ProviderConfig providerConfigConfigOf;
        Provider providerProviderOf;
        ModelContextSettings modelContextSettings;
        boolean zChangedInstance7;
        Object objRememberedValue14;
        final Function2<? super String, ? super ModelContextSettings, Boolean> function5;
        Object objRememberedValue15;
        Map<String, ModelContextSettings> contextSettings;
        ModelContextSettings modelContextSettings2;
        Composer composer2;
        final Function2<? super String, ? super ModelContextSettings, Boolean> function6;
        final MutableState mutableState8;
        Object objRememberedValue16;
        final MutableState mutableState9;
        boolean zChangedInstance8;
        Object objRememberedValue17;
        GroupLimits limits;
        Object objRememberedValue18;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(ui, "ui");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Intrinsics.checkNotNullParameter(onSave, "onSave");
        Intrinsics.checkNotNullParameter(onDelete, "onDelete");
        Intrinsics.checkNotNullParameter(ensureConfig, "ensureConfig");
        Composer composerStartRestartGroup = composer.startRestartGroup(-955241300);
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
            i3 |= composerStartRestartGroup.changed(str) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onBack) ? 256 : 128;
        }
        if ((i2 & 8) != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onSave) ? 2048 : 1024;
        }
        if ((i2 & 16) != 0) {
            i3 |= CpioConstants.C_ISBLK;
        } else if ((i & CpioConstants.C_ISBLK) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onDelete) ? 16384 : 8192;
        }
        if ((i2 & 32) != 0) {
            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(ensureConfig) ? 131072 : 65536;
        }
        int i8 = i2 & 64;
        if (i8 == 0) {
            if ((1572864 & i) == 0) {
                function3 = function2;
                i3 |= composerStartRestartGroup.changedInstance(function3) ? 1048576 : 524288;
            }
            i4 = i3;
            if ((599187 & i4) == 599186 || !composerStartRestartGroup.getSkipping()) {
                if (i8 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue18 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue18 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue18 = new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return Boolean.valueOf(ModelGroupScreenKt.ModelGroupEditorScreen$lambda$7$lambda$6((String) obj, (ModelContextSettings) obj2));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue18);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function3 = (Function2) objRememberedValue18;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-955241300, i4, -1, "com.wangzan101.mika.settings.ui.models.ModelGroupEditorScreen (ModelGroupScreen.kt:130)");
                }
                MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                    composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
                    objRememberedValue = compositionScopedCoroutineScopeCanceller;
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                List<ModelGroup> groups = ui.getGroups();
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                if ((i4 & 112) == 32) {
                    z = true;
                } else {
                    z = false;
                }
                zChanged = composerStartRestartGroup.changed(groups) | z;
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    if (str != null) {
                        it = ui.getGroups().iterator();
                        do {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                        } while (!Intrinsics.areEqual(((ModelGroup) next).getId(), str));
                        objRememberedValue2 = (ModelGroup) next;
                    } else {
                        objRememberedValue2 = null;
                    }
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                modelGroup = (ModelGroup) objRememberedValue2;
                composerStartRestartGroup.endReplaceGroup();
                Object[] objArr = {str};
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChangedInstance = composerStartRestartGroup.changedInstance(modelGroup);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ModelGroupScreenKt.ModelGroupEditorScreen$lambda$12$lambda$11(modelGroup);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceGroup();
                function4 = function3;
                mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr, (Saver) null, (String) null, (Function0) objRememberedValue3, composerStartRestartGroup, 0, 6);
                Object[] objArr2 = {str};
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChangedInstance2 = composerStartRestartGroup.changedInstance(modelGroup);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance2 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ModelGroupScreenKt.ModelGroupEditorScreen$lambda$16$lambda$15(modelGroup);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                composerStartRestartGroup.endReplaceGroup();
                MutableState mutableState10 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr2, (Saver) null, (String) null, (Function0) objRememberedValue4, composerStartRestartGroup, 0, 6);
                Object[] objArr3 = {str};
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChangedInstance3 = composerStartRestartGroup.changedInstance(modelGroup);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance3 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ModelGroupScreenKt.ModelGroupEditorScreen$lambda$20$lambda$19(modelGroup);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                composerStartRestartGroup.endReplaceGroup();
                MutableState mutableState11 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr3, (Saver) null, (String) null, (Function0) objRememberedValue5, composerStartRestartGroup, 0, 6);
                Object[] objArr4 = {str};
                Saver<List<GroupMember>, Object> saver = GroupMembersSaver;
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChangedInstance4 = composerStartRestartGroup.changedInstance(modelGroup);
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance4 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ModelGroupScreenKt.ModelGroupEditorScreen$lambda$24$lambda$23(modelGroup);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                composerStartRestartGroup.endReplaceGroup();
                mutableStateRememberSaveable = RememberSaveableKt.rememberSaveable(objArr4, (Saver) saver, (String) null, (Function0) objRememberedValue6, composerStartRestartGroup, 0, 4);
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    i5 = 2;
                    snapshotMutationPolicy = null;
                    objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                } else {
                    i5 = 2;
                    snapshotMutationPolicy = null;
                }
                mutableState2 = (MutableState) objRememberedValue7;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(snapshotMutationPolicy, snapshotMutationPolicy, i5, snapshotMutationPolicy);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                }
                mutableState3 = (MutableState) objRememberedValue8;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue9 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(snapshotMutationPolicy, snapshotMutationPolicy, i5, snapshotMutationPolicy);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                }
                mutableState4 = (MutableState) objRememberedValue9;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue10 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, snapshotMutationPolicy, 2, snapshotMutationPolicy);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                }
                MutableState mutableState12 = (MutableState) objRememberedValue10;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue11 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, snapshotMutationPolicy, 2, snapshotMutationPolicy);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                }
                mutableState5 = (MutableState) objRememberedValue11;
                composerStartRestartGroup.endReplaceGroup();
                if (modelGroup != null || (id = modelGroup.getId()) == null) {
                    id = "";
                }
                String str2 = id;
                String string = StringsKt.trim((CharSequence) ModelGroupEditorScreen$lambda$13(mutableState)).toString();
                GroupStrategy groupStrategyOf = GroupStrategy.INSTANCE.of(ModelGroupEditorScreen$lambda$17(mutableState10));
                List<GroupMember> listModelGroupEditorScreen$lambda$25 = ModelGroupEditorScreen$lambda$25(mutableStateRememberSaveable);
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listModelGroupEditorScreen$lambda$25, 10));
                i6 = 0;
                for (Object obj : listModelGroupEditorScreen$lambda$25) {
                    int i9 = i6 + 1;
                    if (i6 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    arrayList.add(GroupMember.copy$default((GroupMember) obj, null, i6, 0, false, null, null, 61, null));
                    i6 = i9;
                }
                ArrayList arrayList2 = arrayList;
                boolean zModelGroupEditorScreen$lambda$21 = ModelGroupEditorScreen$lambda$21(mutableState11);
                if (modelGroup != null) {
                    raceReadOnly = modelGroup.getRaceReadOnly();
                } else {
                    raceReadOnly = false;
                }
                if (modelGroup != null || (limits = modelGroup.getLimits()) == null) {
                    groupLimits = new GroupLimits(null, null, null, null, 15, null);
                } else {
                    groupLimits = limits;
                }
                ModelGroup modelGroup2 = new ModelGroup(str2, string, groupStrategyOf, arrayList2, zModelGroupEditorScreen$lambda$21, raceReadOnly, groupLimits);
                ModelRole modelRole = ModelRole.Main;
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChangedInstance5 = composerStartRestartGroup.changedInstance(ui);
                objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance5 || objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue12 = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ModelGroupScreenKt.ModelGroupEditorScreen$lambda$44$lambda$43(ui, (String) obj2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                }
                composerStartRestartGroup.endReplaceGroup();
                boolean zUsableFor = modelGroup2.usableFor(modelRole, (Function1) objRememberedValue12);
                ModelRole modelRole2 = ModelRole.Vision;
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChangedInstance6 = composerStartRestartGroup.changedInstance(ui);
                objRememberedValue13 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance6) {
                    mutableState6 = mutableState3;
                } else {
                    mutableState6 = mutableState3;
                    if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    boolean zUsableFor2 = modelGroup2.usableFor(modelRole2, (Function1) objRememberedValue13);
                    if (modelGroup == null && Intrinsics.areEqual(ui.getRoles().resolveGroup(ModelRole.Main), modelGroup.getId())) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (!StringsKt.isBlank(ModelGroupEditorScreen$lambda$13(mutableState)) || ModelGroupEditorScreen$lambda$25(mutableStateRememberSaveable).isEmpty() || ModelGroupEditorScreen$lambda$37(mutableState12) || (z2 && !zUsableFor)) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    modelsCopy = ModelsCopy.INSTANCE;
                    if (modelGroup == null) {
                        strEditGroup = modelsCopy.getNEW_GROUP();
                    } else {
                        strModelGroupEditorScreen$lambda$13 = ModelGroupEditorScreen$lambda$13(mutableState);
                        if (StringsKt.isBlank(strModelGroupEditorScreen$lambda$13)) {
                            strModelGroupEditorScreen$lambda$13 = modelGroup.getName();
                        }
                        strEditGroup = modelsCopy.editGroup(strModelGroupEditorScreen$lambda$13);
                    }
                    mutableState7 = mutableState6;
                    ModelsScreenKt.Page(strEditGroup, onBack, ComposableLambdaKt.rememberComposableLambda(-1942790322, true, new AnonymousClass3(mutableState, zUsableFor, colors, zUsableFor2, coroutineScope, modelGroup, onSave, modelGroup2, onBack, z3, mutableState4, mutableState10, mutableState11, mutableStateRememberSaveable, ui, mutableState7, mutableState2, mutableState12, mutableState5), composerStartRestartGroup, 54), composerStartRestartGroup, ((i4 >> 3) & 112) | 384);
                    composerStartRestartGroup.startReplaceGroup(1136313865);
                    if (ModelGroupEditorScreen$lambda$28(mutableState2)) {
                        List<GroupMember> listModelGroupEditorScreen$lambda$26 = ModelGroupEditorScreen$lambda$25(mutableStateRememberSaveable);
                        i7 = 5004770;
                        composerStartRestartGroup.startReplaceGroup(5004770);
                        objRememberedValue16 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue16 == Composer.INSTANCE.getEmpty()) {
                            mutableState9 = mutableState2;
                            objRememberedValue16 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ModelGroupScreenKt.ModelGroupEditorScreen$lambda$49$lambda$48(mutableState9);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue16);
                        } else {
                            mutableState9 = mutableState2;
                        }
                        Function0 function0 = (Function0) objRememberedValue16;
                        composerStartRestartGroup.endReplaceGroup();
                        composerStartRestartGroup.startReplaceGroup(-1224400529);
                        coroutineScope2 = coroutineScope;
                        zChangedInstance8 = composerStartRestartGroup.changedInstance(coroutineScope2) | composerStartRestartGroup.changedInstance(ensureConfig) | composerStartRestartGroup.changed(mutableStateRememberSaveable);
                        objRememberedValue17 = composerStartRestartGroup.rememberedValue();
                        if (zChangedInstance8 || objRememberedValue17 == Composer.INSTANCE.getEmpty()) {
                            Function2 function7 = new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda6
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj2, Object obj3) {
                                    return ModelGroupScreenKt.ModelGroupEditorScreen$lambda$51$lambda$50(coroutineScope2, ensureConfig, mutableState4, mutableStateRememberSaveable, mutableState9, (String) obj2, (String) obj3);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(function7);
                            objRememberedValue17 = function7;
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        AddMemberDialog(ui, listModelGroupEditorScreen$lambda$26, function0, (Function2) objRememberedValue17, composerStartRestartGroup, (i4 & 14) | 384);
                    } else {
                        coroutineScope2 = coroutineScope;
                        i7 = 5004770;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    strModelGroupEditorScreen$lambda$31 = ModelGroupEditorScreen$lambda$31(mutableState7);
                    composerStartRestartGroup.startReplaceGroup(1136331477);
                    if (strModelGroupEditorScreen$lambda$31 == null) {
                        function5 = function4;
                    } else {
                        providerConfigConfigOf = ui.configOf(strModelGroupEditorScreen$lambda$31);
                        composerStartRestartGroup.startReplaceGroup(1136332618);
                        if (providerConfigConfigOf == null) {
                            function5 = function4;
                        } else {
                            providerProviderOf = ui.providerOf(providerConfigConfigOf);
                            if (providerProviderOf != null || (contextSettings = providerProviderOf.getContextSettings()) == null || (modelContextSettings2 = contextSettings.get(providerConfigConfigOf.getModel())) == null) {
                                modelContextSettings = new ModelContextSettings(null, null, null, 7, null);
                            } else {
                                modelContextSettings = modelContextSettings2;
                            }
                            composerStartRestartGroup.startReplaceGroup(-1633490746);
                            zChangedInstance7 = ((i4 & 3670016) == 1048576) | composerStartRestartGroup.changedInstance(providerConfigConfigOf);
                            objRememberedValue14 = composerStartRestartGroup.rememberedValue();
                            if (!zChangedInstance7 || objRememberedValue14 == Composer.INSTANCE.getEmpty()) {
                                function5 = function4;
                                objRememberedValue14 = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda7
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        return Boolean.valueOf(ModelGroupScreenKt.ModelGroupEditorScreen$lambda$57$lambda$56$lambda$53$lambda$52(function5, providerConfigConfigOf, (ModelContextSettings) obj2));
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue14);
                            } else {
                                function5 = function4;
                            }
                            Function1 function1 = (Function1) objRememberedValue14;
                            composerStartRestartGroup.endReplaceGroup();
                            composerStartRestartGroup.startReplaceGroup(i7);
                            objRememberedValue15 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue15 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue15 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda12
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return ModelGroupScreenKt.ModelGroupEditorScreen$lambda$57$lambda$56$lambda$55$lambda$54(mutableState7);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue15);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            ModelContextControlsKt.ModelContextDialog(providerConfigConfigOf, modelContextSettings, "group-context", function1, (Function0) objRememberedValue15, composerStartRestartGroup, 24960);
                            Unit unit = Unit.INSTANCE;
                            Unit unit2 = Unit.INSTANCE;
                        }
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    if (ModelGroupEditorScreen$lambda$40(mutableState5) || modelGroup == null) {
                        composer2 = composerStartRestartGroup;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(i7);
                        Object objRememberedValue19 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue19 == Composer.INSTANCE.getEmpty()) {
                            mutableState8 = mutableState5;
                            objRememberedValue19 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda13
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ModelGroupScreenKt.ModelGroupEditorScreen$lambda$59$lambda$58(mutableState8);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue19);
                        } else {
                            mutableState8 = mutableState5;
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        composer2 = composerStartRestartGroup;
                        AndroidAlertDialog_androidKt.m1442AlertDialogOix01E0((Function0) objRememberedValue19, ComposableLambdaKt.rememberComposableLambda(-2122318494, true, new AnonymousClass8(coroutineScope2, onDelete, modelGroup, onBack, mutableState8, colors), composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(-1346070940, true, new AnonymousClass9(mutableState8), composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(-569823386, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt.ModelGroupEditorScreen.10
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i10) {
                                if ((i10 & 3) == 2 && composer3.getSkipping()) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-569823386, i10, -1, "com.wangzan101.mika.settings.ui.models.ModelGroupEditorScreen.<anonymous> (ModelGroupScreen.kt:250)");
                                }
                                TextKt.m2375Text4IGK_g(ModelsCopy.INSTANCE.groupDeleteTitle(modelGroup.getName()), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54), ComposableSingletons$ModelGroupScreenKt.INSTANCE.getLambda$1965784039$app_release(), null, 0L, 0L, 0L, 0L, 0.0f, null, composer2, 1772598, 0, 16276);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function6 = function5;
                }
                objRememberedValue13 = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return ModelGroupScreenKt.ModelGroupEditorScreen$lambda$46$lambda$45(ui, (String) obj2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue13);
                composerStartRestartGroup.endReplaceGroup();
                boolean zUsableFor3 = modelGroup2.usableFor(modelRole2, (Function1) objRememberedValue13);
                if (modelGroup == null) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                if (StringsKt.isBlank(ModelGroupEditorScreen$lambda$13(mutableState))) {
                    z3 = false;
                } else {
                    z3 = false;
                }
                modelsCopy = ModelsCopy.INSTANCE;
                if (modelGroup == null) {
                    strEditGroup = modelsCopy.getNEW_GROUP();
                } else {
                    strModelGroupEditorScreen$lambda$13 = ModelGroupEditorScreen$lambda$13(mutableState);
                    if (StringsKt.isBlank(strModelGroupEditorScreen$lambda$13)) {
                        strModelGroupEditorScreen$lambda$13 = modelGroup.getName();
                    }
                    strEditGroup = modelsCopy.editGroup(strModelGroupEditorScreen$lambda$13);
                }
                mutableState7 = mutableState6;
                ModelsScreenKt.Page(strEditGroup, onBack, ComposableLambdaKt.rememberComposableLambda(-1942790322, true, new AnonymousClass3(mutableState, zUsableFor, colors, zUsableFor3, coroutineScope, modelGroup, onSave, modelGroup2, onBack, z3, mutableState4, mutableState10, mutableState11, mutableStateRememberSaveable, ui, mutableState7, mutableState2, mutableState12, mutableState5), composerStartRestartGroup, 54), composerStartRestartGroup, ((i4 >> 3) & 112) | 384);
                composerStartRestartGroup.startReplaceGroup(1136313865);
                if (ModelGroupEditorScreen$lambda$28(mutableState2)) {
                    List<GroupMember> listModelGroupEditorScreen$lambda$27 = ModelGroupEditorScreen$lambda$25(mutableStateRememberSaveable);
                    i7 = 5004770;
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    objRememberedValue16 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue16 == Composer.INSTANCE.getEmpty()) {
                        mutableState9 = mutableState2;
                        objRememberedValue16 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ModelGroupScreenKt.ModelGroupEditorScreen$lambda$49$lambda$48(mutableState9);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue16);
                    } else {
                        mutableState9 = mutableState2;
                    }
                    Function0 function8 = (Function0) objRememberedValue16;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-1224400529);
                    coroutineScope2 = coroutineScope;
                    zChangedInstance8 = composerStartRestartGroup.changedInstance(coroutineScope2) | composerStartRestartGroup.changedInstance(ensureConfig) | composerStartRestartGroup.changed(mutableStateRememberSaveable);
                    objRememberedValue17 = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance8) {
                        Function2 function9 = new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                return ModelGroupScreenKt.ModelGroupEditorScreen$lambda$51$lambda$50(coroutineScope2, ensureConfig, mutableState4, mutableStateRememberSaveable, mutableState9, (String) obj2, (String) obj3);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(function9);
                        objRememberedValue17 = function9;
                    } else {
                        Function2 function10 = new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                return ModelGroupScreenKt.ModelGroupEditorScreen$lambda$51$lambda$50(coroutineScope2, ensureConfig, mutableState4, mutableStateRememberSaveable, mutableState9, (String) obj2, (String) obj3);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(function10);
                        objRememberedValue17 = function10;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    AddMemberDialog(ui, listModelGroupEditorScreen$lambda$27, function8, (Function2) objRememberedValue17, composerStartRestartGroup, (i4 & 14) | 384);
                } else {
                    coroutineScope2 = coroutineScope;
                    i7 = 5004770;
                }
                composerStartRestartGroup.endReplaceGroup();
                strModelGroupEditorScreen$lambda$31 = ModelGroupEditorScreen$lambda$31(mutableState7);
                composerStartRestartGroup.startReplaceGroup(1136331477);
                if (strModelGroupEditorScreen$lambda$31 == null) {
                    function5 = function4;
                } else {
                    providerConfigConfigOf = ui.configOf(strModelGroupEditorScreen$lambda$31);
                    composerStartRestartGroup.startReplaceGroup(1136332618);
                    if (providerConfigConfigOf == null) {
                        function5 = function4;
                    } else {
                        providerProviderOf = ui.providerOf(providerConfigConfigOf);
                        if (providerProviderOf != null) {
                            modelContextSettings = new ModelContextSettings(null, null, null, 7, null);
                        } else {
                            modelContextSettings = new ModelContextSettings(null, null, null, 7, null);
                        }
                        composerStartRestartGroup.startReplaceGroup(-1633490746);
                        zChangedInstance7 = ((i4 & 3670016) == 1048576) | composerStartRestartGroup.changedInstance(providerConfigConfigOf);
                        objRememberedValue14 = composerStartRestartGroup.rememberedValue();
                        if (zChangedInstance7) {
                            function5 = function4;
                            objRememberedValue14 = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda7
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return Boolean.valueOf(ModelGroupScreenKt.ModelGroupEditorScreen$lambda$57$lambda$56$lambda$53$lambda$52(function5, providerConfigConfigOf, (ModelContextSettings) obj2));
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue14);
                        } else {
                            function5 = function4;
                            objRememberedValue14 = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda7
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return Boolean.valueOf(ModelGroupScreenKt.ModelGroupEditorScreen$lambda$57$lambda$56$lambda$53$lambda$52(function5, providerConfigConfigOf, (ModelContextSettings) obj2));
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue14);
                        }
                        Function1 function11 = (Function1) objRememberedValue14;
                        composerStartRestartGroup.endReplaceGroup();
                        composerStartRestartGroup.startReplaceGroup(i7);
                        objRememberedValue15 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue15 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue15 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda12
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ModelGroupScreenKt.ModelGroupEditorScreen$lambda$57$lambda$56$lambda$55$lambda$54(mutableState7);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue15);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        ModelContextControlsKt.ModelContextDialog(providerConfigConfigOf, modelContextSettings, "group-context", function11, (Function0) objRememberedValue15, composerStartRestartGroup, 24960);
                        Unit unit3 = Unit.INSTANCE;
                        Unit unit4 = Unit.INSTANCE;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                }
                composerStartRestartGroup.endReplaceGroup();
                if (ModelGroupEditorScreen$lambda$40(mutableState5)) {
                    composer2 = composerStartRestartGroup;
                } else {
                    composer2 = composerStartRestartGroup;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function6 = function5;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                function6 = function3;
                composer2 = composerStartRestartGroup;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return ModelGroupScreenKt.ModelGroupEditorScreen$lambda$60(ui, str, onBack, onSave, onDelete, ensureConfig, function6, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i3 |= 1572864;
        function3 = function2;
        i4 = i3;
        if ((599187 & i4) == 599186) {
            if (i8 != 0) {
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue18 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue18 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue18 = new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return Boolean.valueOf(ModelGroupScreenKt.ModelGroupEditorScreen$lambda$7$lambda$6((String) obj2, (ModelContextSettings) obj3));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue18);
                }
                composerStartRestartGroup.endReplaceGroup();
                function3 = (Function2) objRememberedValue18;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-955241300, i4, -1, "com.wangzan101.mika.settings.ui.models.ModelGroupEditorScreen (ModelGroupScreen.kt:130)");
            }
            MikaColors colors2 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller2 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller2);
                objRememberedValue = compositionScopedCoroutineScopeCanceller2;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            List<ModelGroup> groups2 = ui.getGroups();
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            if ((i4 & 112) == 32) {
                z = true;
            } else {
                z = false;
            }
            zChanged = composerStartRestartGroup.changed(groups2) | z;
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged) {
                if (str != null) {
                    it = ui.getGroups().iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!Intrinsics.areEqual(((ModelGroup) next).getId(), str));
                    objRememberedValue2 = (ModelGroup) next;
                } else {
                    objRememberedValue2 = null;
                }
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                if (str != null) {
                    it = ui.getGroups().iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!Intrinsics.areEqual(((ModelGroup) next).getId(), str));
                    objRememberedValue2 = (ModelGroup) next;
                } else {
                    objRememberedValue2 = null;
                }
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            modelGroup = (ModelGroup) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            Object[] objArr5 = {str};
            composerStartRestartGroup.startReplaceGroup(5004770);
            zChangedInstance = composerStartRestartGroup.changedInstance(modelGroup);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance) {
                objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ModelGroupScreenKt.ModelGroupEditorScreen$lambda$12$lambda$11(modelGroup);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            } else {
                objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ModelGroupScreenKt.ModelGroupEditorScreen$lambda$12$lambda$11(modelGroup);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceGroup();
            function4 = function3;
            mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr5, (Saver) null, (String) null, (Function0) objRememberedValue3, composerStartRestartGroup, 0, 6);
            Object[] objArr6 = {str};
            composerStartRestartGroup.startReplaceGroup(5004770);
            zChangedInstance2 = composerStartRestartGroup.changedInstance(modelGroup);
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2) {
                objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ModelGroupScreenKt.ModelGroupEditorScreen$lambda$16$lambda$15(modelGroup);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            } else {
                objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ModelGroupScreenKt.ModelGroupEditorScreen$lambda$16$lambda$15(modelGroup);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            composerStartRestartGroup.endReplaceGroup();
            MutableState mutableState13 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr6, (Saver) null, (String) null, (Function0) objRememberedValue4, composerStartRestartGroup, 0, 6);
            Object[] objArr7 = {str};
            composerStartRestartGroup.startReplaceGroup(5004770);
            zChangedInstance3 = composerStartRestartGroup.changedInstance(modelGroup);
            objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance3) {
                objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ModelGroupScreenKt.ModelGroupEditorScreen$lambda$20$lambda$19(modelGroup);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            } else {
                objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ModelGroupScreenKt.ModelGroupEditorScreen$lambda$20$lambda$19(modelGroup);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            composerStartRestartGroup.endReplaceGroup();
            MutableState mutableState14 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr7, (Saver) null, (String) null, (Function0) objRememberedValue5, composerStartRestartGroup, 0, 6);
            Object[] objArr8 = {str};
            Saver<List<GroupMember>, Object> saver2 = GroupMembersSaver;
            composerStartRestartGroup.startReplaceGroup(5004770);
            zChangedInstance4 = composerStartRestartGroup.changedInstance(modelGroup);
            objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance4) {
                objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ModelGroupScreenKt.ModelGroupEditorScreen$lambda$24$lambda$23(modelGroup);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            } else {
                objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ModelGroupScreenKt.ModelGroupEditorScreen$lambda$24$lambda$23(modelGroup);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            composerStartRestartGroup.endReplaceGroup();
            mutableStateRememberSaveable = RememberSaveableKt.rememberSaveable(objArr8, (Saver) saver2, (String) null, (Function0) objRememberedValue6, composerStartRestartGroup, 0, 4);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                i5 = 2;
                snapshotMutationPolicy = null;
                objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            } else {
                i5 = 2;
                snapshotMutationPolicy = null;
            }
            mutableState2 = (MutableState) objRememberedValue7;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(snapshotMutationPolicy, snapshotMutationPolicy, i5, snapshotMutationPolicy);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            }
            mutableState3 = (MutableState) objRememberedValue8;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue9 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue9 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(snapshotMutationPolicy, snapshotMutationPolicy, i5, snapshotMutationPolicy);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
            }
            mutableState4 = (MutableState) objRememberedValue9;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue10 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue10 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, snapshotMutationPolicy, 2, snapshotMutationPolicy);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
            }
            MutableState mutableState15 = (MutableState) objRememberedValue10;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue11 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue11 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, snapshotMutationPolicy, 2, snapshotMutationPolicy);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
            }
            mutableState5 = (MutableState) objRememberedValue11;
            composerStartRestartGroup.endReplaceGroup();
            if (modelGroup != null) {
                id = "";
            } else {
                id = "";
            }
            String str3 = id;
            String string2 = StringsKt.trim((CharSequence) ModelGroupEditorScreen$lambda$13(mutableState)).toString();
            GroupStrategy groupStrategyOf2 = GroupStrategy.INSTANCE.of(ModelGroupEditorScreen$lambda$17(mutableState13));
            List<GroupMember> listModelGroupEditorScreen$lambda$28 = ModelGroupEditorScreen$lambda$25(mutableStateRememberSaveable);
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listModelGroupEditorScreen$lambda$28, 10));
            i6 = 0;
            while (r1.hasNext()) {
                int i10 = i6 + 1;
                if (i6 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                arrayList.add(GroupMember.copy$default((GroupMember) obj, null, i6, 0, false, null, null, 61, null));
                i6 = i10;
            }
            ArrayList arrayList3 = arrayList;
            boolean zModelGroupEditorScreen$lambda$22 = ModelGroupEditorScreen$lambda$21(mutableState14);
            if (modelGroup != null) {
                raceReadOnly = modelGroup.getRaceReadOnly();
            } else {
                raceReadOnly = false;
            }
            if (modelGroup != null) {
                groupLimits = new GroupLimits(null, null, null, null, 15, null);
            } else {
                groupLimits = new GroupLimits(null, null, null, null, 15, null);
            }
            ModelGroup modelGroup3 = new ModelGroup(str3, string2, groupStrategyOf2, arrayList3, zModelGroupEditorScreen$lambda$22, raceReadOnly, groupLimits);
            ModelRole modelRole3 = ModelRole.Main;
            composerStartRestartGroup.startReplaceGroup(5004770);
            zChangedInstance5 = composerStartRestartGroup.changedInstance(ui);
            objRememberedValue12 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance5) {
                objRememberedValue12 = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return ModelGroupScreenKt.ModelGroupEditorScreen$lambda$44$lambda$43(ui, (String) obj2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
            } else {
                objRememberedValue12 = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return ModelGroupScreenKt.ModelGroupEditorScreen$lambda$44$lambda$43(ui, (String) obj2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
            }
            composerStartRestartGroup.endReplaceGroup();
            boolean zUsableFor4 = modelGroup3.usableFor(modelRole3, (Function1) objRememberedValue12);
            ModelRole modelRole4 = ModelRole.Vision;
            composerStartRestartGroup.startReplaceGroup(5004770);
            zChangedInstance6 = composerStartRestartGroup.changedInstance(ui);
            objRememberedValue13 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance6) {
                mutableState6 = mutableState3;
                if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                }
                composerStartRestartGroup.endReplaceGroup();
                boolean zUsableFor5 = modelGroup3.usableFor(modelRole4, (Function1) objRememberedValue13);
                if (modelGroup == null) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                if (StringsKt.isBlank(ModelGroupEditorScreen$lambda$13(mutableState))) {
                    z3 = false;
                } else {
                    z3 = false;
                }
                modelsCopy = ModelsCopy.INSTANCE;
                if (modelGroup == null) {
                    strEditGroup = modelsCopy.getNEW_GROUP();
                } else {
                    strModelGroupEditorScreen$lambda$13 = ModelGroupEditorScreen$lambda$13(mutableState);
                    if (StringsKt.isBlank(strModelGroupEditorScreen$lambda$13)) {
                        strModelGroupEditorScreen$lambda$13 = modelGroup.getName();
                    }
                    strEditGroup = modelsCopy.editGroup(strModelGroupEditorScreen$lambda$13);
                }
                mutableState7 = mutableState6;
                ModelsScreenKt.Page(strEditGroup, onBack, ComposableLambdaKt.rememberComposableLambda(-1942790322, true, new AnonymousClass3(mutableState, zUsableFor4, colors2, zUsableFor5, coroutineScope, modelGroup, onSave, modelGroup3, onBack, z3, mutableState4, mutableState13, mutableState14, mutableStateRememberSaveable, ui, mutableState7, mutableState2, mutableState15, mutableState5), composerStartRestartGroup, 54), composerStartRestartGroup, ((i4 >> 3) & 112) | 384);
                composerStartRestartGroup.startReplaceGroup(1136313865);
                if (ModelGroupEditorScreen$lambda$28(mutableState2)) {
                    List<GroupMember> listModelGroupEditorScreen$lambda$29 = ModelGroupEditorScreen$lambda$25(mutableStateRememberSaveable);
                    i7 = 5004770;
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    objRememberedValue16 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue16 == Composer.INSTANCE.getEmpty()) {
                        mutableState9 = mutableState2;
                        objRememberedValue16 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ModelGroupScreenKt.ModelGroupEditorScreen$lambda$49$lambda$48(mutableState9);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue16);
                    } else {
                        mutableState9 = mutableState2;
                    }
                    Function0 function12 = (Function0) objRememberedValue16;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-1224400529);
                    coroutineScope2 = coroutineScope;
                    zChangedInstance8 = composerStartRestartGroup.changedInstance(coroutineScope2) | composerStartRestartGroup.changedInstance(ensureConfig) | composerStartRestartGroup.changed(mutableStateRememberSaveable);
                    objRememberedValue17 = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance8) {
                        Function2 function13 = new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                return ModelGroupScreenKt.ModelGroupEditorScreen$lambda$51$lambda$50(coroutineScope2, ensureConfig, mutableState4, mutableStateRememberSaveable, mutableState9, (String) obj2, (String) obj3);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(function13);
                        objRememberedValue17 = function13;
                    } else {
                        Function2 function14 = new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                return ModelGroupScreenKt.ModelGroupEditorScreen$lambda$51$lambda$50(coroutineScope2, ensureConfig, mutableState4, mutableStateRememberSaveable, mutableState9, (String) obj2, (String) obj3);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(function14);
                        objRememberedValue17 = function14;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    AddMemberDialog(ui, listModelGroupEditorScreen$lambda$29, function12, (Function2) objRememberedValue17, composerStartRestartGroup, (i4 & 14) | 384);
                } else {
                    coroutineScope2 = coroutineScope;
                    i7 = 5004770;
                }
                composerStartRestartGroup.endReplaceGroup();
                strModelGroupEditorScreen$lambda$31 = ModelGroupEditorScreen$lambda$31(mutableState7);
                composerStartRestartGroup.startReplaceGroup(1136331477);
                if (strModelGroupEditorScreen$lambda$31 == null) {
                    function5 = function4;
                } else {
                    providerConfigConfigOf = ui.configOf(strModelGroupEditorScreen$lambda$31);
                    composerStartRestartGroup.startReplaceGroup(1136332618);
                    if (providerConfigConfigOf == null) {
                        function5 = function4;
                    } else {
                        providerProviderOf = ui.providerOf(providerConfigConfigOf);
                        if (providerProviderOf != null) {
                            modelContextSettings = new ModelContextSettings(null, null, null, 7, null);
                        } else {
                            modelContextSettings = new ModelContextSettings(null, null, null, 7, null);
                        }
                        composerStartRestartGroup.startReplaceGroup(-1633490746);
                        zChangedInstance7 = ((i4 & 3670016) == 1048576) | composerStartRestartGroup.changedInstance(providerConfigConfigOf);
                        objRememberedValue14 = composerStartRestartGroup.rememberedValue();
                        if (zChangedInstance7) {
                            function5 = function4;
                            objRememberedValue14 = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda7
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return Boolean.valueOf(ModelGroupScreenKt.ModelGroupEditorScreen$lambda$57$lambda$56$lambda$53$lambda$52(function5, providerConfigConfigOf, (ModelContextSettings) obj2));
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue14);
                        } else {
                            function5 = function4;
                            objRememberedValue14 = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda7
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return Boolean.valueOf(ModelGroupScreenKt.ModelGroupEditorScreen$lambda$57$lambda$56$lambda$53$lambda$52(function5, providerConfigConfigOf, (ModelContextSettings) obj2));
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue14);
                        }
                        Function1 function15 = (Function1) objRememberedValue14;
                        composerStartRestartGroup.endReplaceGroup();
                        composerStartRestartGroup.startReplaceGroup(i7);
                        objRememberedValue15 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue15 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue15 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda12
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ModelGroupScreenKt.ModelGroupEditorScreen$lambda$57$lambda$56$lambda$55$lambda$54(mutableState7);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue15);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        ModelContextControlsKt.ModelContextDialog(providerConfigConfigOf, modelContextSettings, "group-context", function15, (Function0) objRememberedValue15, composerStartRestartGroup, 24960);
                        Unit unit5 = Unit.INSTANCE;
                        Unit unit6 = Unit.INSTANCE;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                }
                composerStartRestartGroup.endReplaceGroup();
                if (ModelGroupEditorScreen$lambda$40(mutableState5)) {
                    composer2 = composerStartRestartGroup;
                } else {
                    composer2 = composerStartRestartGroup;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function6 = function5;
            } else {
                mutableState6 = mutableState3;
            }
            objRememberedValue13 = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return ModelGroupScreenKt.ModelGroupEditorScreen$lambda$46$lambda$45(ui, (String) obj2);
                }
            };
            composerStartRestartGroup.updateRememberedValue(objRememberedValue13);
            composerStartRestartGroup.endReplaceGroup();
            boolean zUsableFor6 = modelGroup3.usableFor(modelRole4, (Function1) objRememberedValue13);
            if (modelGroup == null) {
                z2 = false;
            } else {
                z2 = false;
            }
            if (StringsKt.isBlank(ModelGroupEditorScreen$lambda$13(mutableState))) {
                z3 = false;
            } else {
                z3 = false;
            }
            modelsCopy = ModelsCopy.INSTANCE;
            if (modelGroup == null) {
                strEditGroup = modelsCopy.getNEW_GROUP();
            } else {
                strModelGroupEditorScreen$lambda$13 = ModelGroupEditorScreen$lambda$13(mutableState);
                if (StringsKt.isBlank(strModelGroupEditorScreen$lambda$13)) {
                    strModelGroupEditorScreen$lambda$13 = modelGroup.getName();
                }
                strEditGroup = modelsCopy.editGroup(strModelGroupEditorScreen$lambda$13);
            }
            mutableState7 = mutableState6;
            ModelsScreenKt.Page(strEditGroup, onBack, ComposableLambdaKt.rememberComposableLambda(-1942790322, true, new AnonymousClass3(mutableState, zUsableFor4, colors2, zUsableFor6, coroutineScope, modelGroup, onSave, modelGroup3, onBack, z3, mutableState4, mutableState13, mutableState14, mutableStateRememberSaveable, ui, mutableState7, mutableState2, mutableState15, mutableState5), composerStartRestartGroup, 54), composerStartRestartGroup, ((i4 >> 3) & 112) | 384);
            composerStartRestartGroup.startReplaceGroup(1136313865);
            if (ModelGroupEditorScreen$lambda$28(mutableState2)) {
                List<GroupMember> listModelGroupEditorScreen$lambda$210 = ModelGroupEditorScreen$lambda$25(mutableStateRememberSaveable);
                i7 = 5004770;
                composerStartRestartGroup.startReplaceGroup(5004770);
                objRememberedValue16 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue16 == Composer.INSTANCE.getEmpty()) {
                    mutableState9 = mutableState2;
                    objRememberedValue16 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ModelGroupScreenKt.ModelGroupEditorScreen$lambda$49$lambda$48(mutableState9);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue16);
                } else {
                    mutableState9 = mutableState2;
                }
                Function0 function16 = (Function0) objRememberedValue16;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1224400529);
                coroutineScope2 = coroutineScope;
                zChangedInstance8 = composerStartRestartGroup.changedInstance(coroutineScope2) | composerStartRestartGroup.changedInstance(ensureConfig) | composerStartRestartGroup.changed(mutableStateRememberSaveable);
                objRememberedValue17 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance8) {
                    Function2 function17 = new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return ModelGroupScreenKt.ModelGroupEditorScreen$lambda$51$lambda$50(coroutineScope2, ensureConfig, mutableState4, mutableStateRememberSaveable, mutableState9, (String) obj2, (String) obj3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(function17);
                    objRememberedValue17 = function17;
                } else {
                    Function2 function18 = new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return ModelGroupScreenKt.ModelGroupEditorScreen$lambda$51$lambda$50(coroutineScope2, ensureConfig, mutableState4, mutableStateRememberSaveable, mutableState9, (String) obj2, (String) obj3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(function18);
                    objRememberedValue17 = function18;
                }
                composerStartRestartGroup.endReplaceGroup();
                AddMemberDialog(ui, listModelGroupEditorScreen$lambda$210, function16, (Function2) objRememberedValue17, composerStartRestartGroup, (i4 & 14) | 384);
            } else {
                coroutineScope2 = coroutineScope;
                i7 = 5004770;
            }
            composerStartRestartGroup.endReplaceGroup();
            strModelGroupEditorScreen$lambda$31 = ModelGroupEditorScreen$lambda$31(mutableState7);
            composerStartRestartGroup.startReplaceGroup(1136331477);
            if (strModelGroupEditorScreen$lambda$31 == null) {
                function5 = function4;
            } else {
                providerConfigConfigOf = ui.configOf(strModelGroupEditorScreen$lambda$31);
                composerStartRestartGroup.startReplaceGroup(1136332618);
                if (providerConfigConfigOf == null) {
                    function5 = function4;
                } else {
                    providerProviderOf = ui.providerOf(providerConfigConfigOf);
                    if (providerProviderOf != null) {
                        modelContextSettings = new ModelContextSettings(null, null, null, 7, null);
                    } else {
                        modelContextSettings = new ModelContextSettings(null, null, null, 7, null);
                    }
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    zChangedInstance7 = ((i4 & 3670016) == 1048576) | composerStartRestartGroup.changedInstance(providerConfigConfigOf);
                    objRememberedValue14 = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance7) {
                        function5 = function4;
                        objRememberedValue14 = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return Boolean.valueOf(ModelGroupScreenKt.ModelGroupEditorScreen$lambda$57$lambda$56$lambda$53$lambda$52(function5, providerConfigConfigOf, (ModelContextSettings) obj2));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue14);
                    } else {
                        function5 = function4;
                        objRememberedValue14 = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return Boolean.valueOf(ModelGroupScreenKt.ModelGroupEditorScreen$lambda$57$lambda$56$lambda$53$lambda$52(function5, providerConfigConfigOf, (ModelContextSettings) obj2));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue14);
                    }
                    Function1 function19 = (Function1) objRememberedValue14;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(i7);
                    objRememberedValue15 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue15 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue15 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ModelGroupScreenKt.ModelGroupEditorScreen$lambda$57$lambda$56$lambda$55$lambda$54(mutableState7);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue15);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    ModelContextControlsKt.ModelContextDialog(providerConfigConfigOf, modelContextSettings, "group-context", function19, (Function0) objRememberedValue15, composerStartRestartGroup, 24960);
                    Unit unit7 = Unit.INSTANCE;
                    Unit unit8 = Unit.INSTANCE;
                }
                composerStartRestartGroup.endReplaceGroup();
            }
            composerStartRestartGroup.endReplaceGroup();
            if (ModelGroupEditorScreen$lambda$40(mutableState5)) {
                composer2 = composerStartRestartGroup;
            } else {
                composer2 = composerStartRestartGroup;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function6 = function5;
        } else {
            if (i8 != 0) {
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue18 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue18 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue18 = new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return Boolean.valueOf(ModelGroupScreenKt.ModelGroupEditorScreen$lambda$7$lambda$6((String) obj2, (ModelContextSettings) obj3));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue18);
                }
                composerStartRestartGroup.endReplaceGroup();
                function3 = (Function2) objRememberedValue18;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-955241300, i4, -1, "com.wangzan101.mika.settings.ui.models.ModelGroupEditorScreen (ModelGroupScreen.kt:130)");
            }
            MikaColors colors3 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller3 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller3);
                objRememberedValue = compositionScopedCoroutineScopeCanceller3;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            List<ModelGroup> groups3 = ui.getGroups();
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            if ((i4 & 112) == 32) {
                z = true;
            } else {
                z = false;
            }
            zChanged = composerStartRestartGroup.changed(groups3) | z;
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged) {
                if (str != null) {
                    it = ui.getGroups().iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!Intrinsics.areEqual(((ModelGroup) next).getId(), str));
                    objRememberedValue2 = (ModelGroup) next;
                } else {
                    objRememberedValue2 = null;
                }
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                if (str != null) {
                    it = ui.getGroups().iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!Intrinsics.areEqual(((ModelGroup) next).getId(), str));
                    objRememberedValue2 = (ModelGroup) next;
                } else {
                    objRememberedValue2 = null;
                }
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            modelGroup = (ModelGroup) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            Object[] objArr9 = {str};
            composerStartRestartGroup.startReplaceGroup(5004770);
            zChangedInstance = composerStartRestartGroup.changedInstance(modelGroup);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance) {
                objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ModelGroupScreenKt.ModelGroupEditorScreen$lambda$12$lambda$11(modelGroup);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            } else {
                objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ModelGroupScreenKt.ModelGroupEditorScreen$lambda$12$lambda$11(modelGroup);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceGroup();
            function4 = function3;
            mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr9, (Saver) null, (String) null, (Function0) objRememberedValue3, composerStartRestartGroup, 0, 6);
            Object[] objArr10 = {str};
            composerStartRestartGroup.startReplaceGroup(5004770);
            zChangedInstance2 = composerStartRestartGroup.changedInstance(modelGroup);
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2) {
                objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ModelGroupScreenKt.ModelGroupEditorScreen$lambda$16$lambda$15(modelGroup);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            } else {
                objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ModelGroupScreenKt.ModelGroupEditorScreen$lambda$16$lambda$15(modelGroup);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            composerStartRestartGroup.endReplaceGroup();
            MutableState mutableState16 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr10, (Saver) null, (String) null, (Function0) objRememberedValue4, composerStartRestartGroup, 0, 6);
            Object[] objArr11 = {str};
            composerStartRestartGroup.startReplaceGroup(5004770);
            zChangedInstance3 = composerStartRestartGroup.changedInstance(modelGroup);
            objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance3) {
                objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ModelGroupScreenKt.ModelGroupEditorScreen$lambda$20$lambda$19(modelGroup);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            } else {
                objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ModelGroupScreenKt.ModelGroupEditorScreen$lambda$20$lambda$19(modelGroup);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            composerStartRestartGroup.endReplaceGroup();
            MutableState mutableState17 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr11, (Saver) null, (String) null, (Function0) objRememberedValue5, composerStartRestartGroup, 0, 6);
            Object[] objArr12 = {str};
            Saver<List<GroupMember>, Object> saver3 = GroupMembersSaver;
            composerStartRestartGroup.startReplaceGroup(5004770);
            zChangedInstance4 = composerStartRestartGroup.changedInstance(modelGroup);
            objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance4) {
                objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ModelGroupScreenKt.ModelGroupEditorScreen$lambda$24$lambda$23(modelGroup);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            } else {
                objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ModelGroupScreenKt.ModelGroupEditorScreen$lambda$24$lambda$23(modelGroup);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            composerStartRestartGroup.endReplaceGroup();
            mutableStateRememberSaveable = RememberSaveableKt.rememberSaveable(objArr12, (Saver) saver3, (String) null, (Function0) objRememberedValue6, composerStartRestartGroup, 0, 4);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                i5 = 2;
                snapshotMutationPolicy = null;
                objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            } else {
                i5 = 2;
                snapshotMutationPolicy = null;
            }
            mutableState2 = (MutableState) objRememberedValue7;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(snapshotMutationPolicy, snapshotMutationPolicy, i5, snapshotMutationPolicy);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            }
            mutableState3 = (MutableState) objRememberedValue8;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue9 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue9 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(snapshotMutationPolicy, snapshotMutationPolicy, i5, snapshotMutationPolicy);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
            }
            mutableState4 = (MutableState) objRememberedValue9;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue10 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue10 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, snapshotMutationPolicy, 2, snapshotMutationPolicy);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
            }
            MutableState mutableState18 = (MutableState) objRememberedValue10;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue11 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue11 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, snapshotMutationPolicy, 2, snapshotMutationPolicy);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
            }
            mutableState5 = (MutableState) objRememberedValue11;
            composerStartRestartGroup.endReplaceGroup();
            if (modelGroup != null) {
                id = "";
            } else {
                id = "";
            }
            String str4 = id;
            String string3 = StringsKt.trim((CharSequence) ModelGroupEditorScreen$lambda$13(mutableState)).toString();
            GroupStrategy groupStrategyOf3 = GroupStrategy.INSTANCE.of(ModelGroupEditorScreen$lambda$17(mutableState16));
            List<GroupMember> listModelGroupEditorScreen$lambda$211 = ModelGroupEditorScreen$lambda$25(mutableStateRememberSaveable);
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listModelGroupEditorScreen$lambda$211, 10));
            i6 = 0;
            while (r1.hasNext()) {
                int i11 = i6 + 1;
                if (i6 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                arrayList.add(GroupMember.copy$default((GroupMember) obj, null, i6, 0, false, null, null, 61, null));
                i6 = i11;
            }
            ArrayList arrayList4 = arrayList;
            boolean zModelGroupEditorScreen$lambda$23 = ModelGroupEditorScreen$lambda$21(mutableState17);
            if (modelGroup != null) {
                raceReadOnly = modelGroup.getRaceReadOnly();
            } else {
                raceReadOnly = false;
            }
            if (modelGroup != null) {
                groupLimits = new GroupLimits(null, null, null, null, 15, null);
            } else {
                groupLimits = new GroupLimits(null, null, null, null, 15, null);
            }
            ModelGroup modelGroup4 = new ModelGroup(str4, string3, groupStrategyOf3, arrayList4, zModelGroupEditorScreen$lambda$23, raceReadOnly, groupLimits);
            ModelRole modelRole5 = ModelRole.Main;
            composerStartRestartGroup.startReplaceGroup(5004770);
            zChangedInstance5 = composerStartRestartGroup.changedInstance(ui);
            objRememberedValue12 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance5) {
                objRememberedValue12 = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return ModelGroupScreenKt.ModelGroupEditorScreen$lambda$44$lambda$43(ui, (String) obj2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
            } else {
                objRememberedValue12 = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return ModelGroupScreenKt.ModelGroupEditorScreen$lambda$44$lambda$43(ui, (String) obj2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
            }
            composerStartRestartGroup.endReplaceGroup();
            boolean zUsableFor7 = modelGroup4.usableFor(modelRole5, (Function1) objRememberedValue12);
            ModelRole modelRole6 = ModelRole.Vision;
            composerStartRestartGroup.startReplaceGroup(5004770);
            zChangedInstance6 = composerStartRestartGroup.changedInstance(ui);
            objRememberedValue13 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance6) {
                mutableState6 = mutableState3;
                if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                }
                composerStartRestartGroup.endReplaceGroup();
                boolean zUsableFor8 = modelGroup4.usableFor(modelRole6, (Function1) objRememberedValue13);
                if (modelGroup == null) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                if (StringsKt.isBlank(ModelGroupEditorScreen$lambda$13(mutableState))) {
                    z3 = false;
                } else {
                    z3 = false;
                }
                modelsCopy = ModelsCopy.INSTANCE;
                if (modelGroup == null) {
                    strEditGroup = modelsCopy.getNEW_GROUP();
                } else {
                    strModelGroupEditorScreen$lambda$13 = ModelGroupEditorScreen$lambda$13(mutableState);
                    if (StringsKt.isBlank(strModelGroupEditorScreen$lambda$13)) {
                        strModelGroupEditorScreen$lambda$13 = modelGroup.getName();
                    }
                    strEditGroup = modelsCopy.editGroup(strModelGroupEditorScreen$lambda$13);
                }
                mutableState7 = mutableState6;
                ModelsScreenKt.Page(strEditGroup, onBack, ComposableLambdaKt.rememberComposableLambda(-1942790322, true, new AnonymousClass3(mutableState, zUsableFor7, colors3, zUsableFor8, coroutineScope, modelGroup, onSave, modelGroup4, onBack, z3, mutableState4, mutableState16, mutableState17, mutableStateRememberSaveable, ui, mutableState7, mutableState2, mutableState18, mutableState5), composerStartRestartGroup, 54), composerStartRestartGroup, ((i4 >> 3) & 112) | 384);
                composerStartRestartGroup.startReplaceGroup(1136313865);
                if (ModelGroupEditorScreen$lambda$28(mutableState2)) {
                    List<GroupMember> listModelGroupEditorScreen$lambda$212 = ModelGroupEditorScreen$lambda$25(mutableStateRememberSaveable);
                    i7 = 5004770;
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    objRememberedValue16 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue16 == Composer.INSTANCE.getEmpty()) {
                        mutableState9 = mutableState2;
                        objRememberedValue16 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ModelGroupScreenKt.ModelGroupEditorScreen$lambda$49$lambda$48(mutableState9);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue16);
                    } else {
                        mutableState9 = mutableState2;
                    }
                    Function0 function110 = (Function0) objRememberedValue16;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-1224400529);
                    coroutineScope2 = coroutineScope;
                    zChangedInstance8 = composerStartRestartGroup.changedInstance(coroutineScope2) | composerStartRestartGroup.changedInstance(ensureConfig) | composerStartRestartGroup.changed(mutableStateRememberSaveable);
                    objRememberedValue17 = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance8) {
                        Function2 function111 = new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                return ModelGroupScreenKt.ModelGroupEditorScreen$lambda$51$lambda$50(coroutineScope2, ensureConfig, mutableState4, mutableStateRememberSaveable, mutableState9, (String) obj2, (String) obj3);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(function111);
                        objRememberedValue17 = function111;
                    } else {
                        Function2 function112 = new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                return ModelGroupScreenKt.ModelGroupEditorScreen$lambda$51$lambda$50(coroutineScope2, ensureConfig, mutableState4, mutableStateRememberSaveable, mutableState9, (String) obj2, (String) obj3);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(function112);
                        objRememberedValue17 = function112;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    AddMemberDialog(ui, listModelGroupEditorScreen$lambda$212, function110, (Function2) objRememberedValue17, composerStartRestartGroup, (i4 & 14) | 384);
                } else {
                    coroutineScope2 = coroutineScope;
                    i7 = 5004770;
                }
                composerStartRestartGroup.endReplaceGroup();
                strModelGroupEditorScreen$lambda$31 = ModelGroupEditorScreen$lambda$31(mutableState7);
                composerStartRestartGroup.startReplaceGroup(1136331477);
                if (strModelGroupEditorScreen$lambda$31 == null) {
                    function5 = function4;
                } else {
                    providerConfigConfigOf = ui.configOf(strModelGroupEditorScreen$lambda$31);
                    composerStartRestartGroup.startReplaceGroup(1136332618);
                    if (providerConfigConfigOf == null) {
                        function5 = function4;
                    } else {
                        providerProviderOf = ui.providerOf(providerConfigConfigOf);
                        if (providerProviderOf != null) {
                            modelContextSettings = new ModelContextSettings(null, null, null, 7, null);
                        } else {
                            modelContextSettings = new ModelContextSettings(null, null, null, 7, null);
                        }
                        composerStartRestartGroup.startReplaceGroup(-1633490746);
                        zChangedInstance7 = ((i4 & 3670016) == 1048576) | composerStartRestartGroup.changedInstance(providerConfigConfigOf);
                        objRememberedValue14 = composerStartRestartGroup.rememberedValue();
                        if (zChangedInstance7) {
                            function5 = function4;
                            objRememberedValue14 = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda7
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return Boolean.valueOf(ModelGroupScreenKt.ModelGroupEditorScreen$lambda$57$lambda$56$lambda$53$lambda$52(function5, providerConfigConfigOf, (ModelContextSettings) obj2));
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue14);
                        } else {
                            function5 = function4;
                            objRememberedValue14 = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda7
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return Boolean.valueOf(ModelGroupScreenKt.ModelGroupEditorScreen$lambda$57$lambda$56$lambda$53$lambda$52(function5, providerConfigConfigOf, (ModelContextSettings) obj2));
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue14);
                        }
                        Function1 function113 = (Function1) objRememberedValue14;
                        composerStartRestartGroup.endReplaceGroup();
                        composerStartRestartGroup.startReplaceGroup(i7);
                        objRememberedValue15 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue15 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue15 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda12
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ModelGroupScreenKt.ModelGroupEditorScreen$lambda$57$lambda$56$lambda$55$lambda$54(mutableState7);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue15);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        ModelContextControlsKt.ModelContextDialog(providerConfigConfigOf, modelContextSettings, "group-context", function113, (Function0) objRememberedValue15, composerStartRestartGroup, 24960);
                        Unit unit9 = Unit.INSTANCE;
                        Unit unit10 = Unit.INSTANCE;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                }
                composerStartRestartGroup.endReplaceGroup();
                if (ModelGroupEditorScreen$lambda$40(mutableState5)) {
                    composer2 = composerStartRestartGroup;
                } else {
                    composer2 = composerStartRestartGroup;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function6 = function5;
            } else {
                mutableState6 = mutableState3;
            }
            objRememberedValue13 = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return ModelGroupScreenKt.ModelGroupEditorScreen$lambda$46$lambda$45(ui, (String) obj2);
                }
            };
            composerStartRestartGroup.updateRememberedValue(objRememberedValue13);
            composerStartRestartGroup.endReplaceGroup();
            boolean zUsableFor9 = modelGroup4.usableFor(modelRole6, (Function1) objRememberedValue13);
            if (modelGroup == null) {
                z2 = false;
            } else {
                z2 = false;
            }
            if (StringsKt.isBlank(ModelGroupEditorScreen$lambda$13(mutableState))) {
                z3 = false;
            } else {
                z3 = false;
            }
            modelsCopy = ModelsCopy.INSTANCE;
            if (modelGroup == null) {
                strEditGroup = modelsCopy.getNEW_GROUP();
            } else {
                strModelGroupEditorScreen$lambda$13 = ModelGroupEditorScreen$lambda$13(mutableState);
                if (StringsKt.isBlank(strModelGroupEditorScreen$lambda$13)) {
                    strModelGroupEditorScreen$lambda$13 = modelGroup.getName();
                }
                strEditGroup = modelsCopy.editGroup(strModelGroupEditorScreen$lambda$13);
            }
            mutableState7 = mutableState6;
            ModelsScreenKt.Page(strEditGroup, onBack, ComposableLambdaKt.rememberComposableLambda(-1942790322, true, new AnonymousClass3(mutableState, zUsableFor7, colors3, zUsableFor9, coroutineScope, modelGroup, onSave, modelGroup4, onBack, z3, mutableState4, mutableState16, mutableState17, mutableStateRememberSaveable, ui, mutableState7, mutableState2, mutableState18, mutableState5), composerStartRestartGroup, 54), composerStartRestartGroup, ((i4 >> 3) & 112) | 384);
            composerStartRestartGroup.startReplaceGroup(1136313865);
            if (ModelGroupEditorScreen$lambda$28(mutableState2)) {
                List<GroupMember> listModelGroupEditorScreen$lambda$213 = ModelGroupEditorScreen$lambda$25(mutableStateRememberSaveable);
                i7 = 5004770;
                composerStartRestartGroup.startReplaceGroup(5004770);
                objRememberedValue16 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue16 == Composer.INSTANCE.getEmpty()) {
                    mutableState9 = mutableState2;
                    objRememberedValue16 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ModelGroupScreenKt.ModelGroupEditorScreen$lambda$49$lambda$48(mutableState9);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue16);
                } else {
                    mutableState9 = mutableState2;
                }
                Function0 function114 = (Function0) objRememberedValue16;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1224400529);
                coroutineScope2 = coroutineScope;
                zChangedInstance8 = composerStartRestartGroup.changedInstance(coroutineScope2) | composerStartRestartGroup.changedInstance(ensureConfig) | composerStartRestartGroup.changed(mutableStateRememberSaveable);
                objRememberedValue17 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance8) {
                    Function2 function115 = new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return ModelGroupScreenKt.ModelGroupEditorScreen$lambda$51$lambda$50(coroutineScope2, ensureConfig, mutableState4, mutableStateRememberSaveable, mutableState9, (String) obj2, (String) obj3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(function115);
                    objRememberedValue17 = function115;
                } else {
                    Function2 function116 = new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return ModelGroupScreenKt.ModelGroupEditorScreen$lambda$51$lambda$50(coroutineScope2, ensureConfig, mutableState4, mutableStateRememberSaveable, mutableState9, (String) obj2, (String) obj3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(function116);
                    objRememberedValue17 = function116;
                }
                composerStartRestartGroup.endReplaceGroup();
                AddMemberDialog(ui, listModelGroupEditorScreen$lambda$213, function114, (Function2) objRememberedValue17, composerStartRestartGroup, (i4 & 14) | 384);
            } else {
                coroutineScope2 = coroutineScope;
                i7 = 5004770;
            }
            composerStartRestartGroup.endReplaceGroup();
            strModelGroupEditorScreen$lambda$31 = ModelGroupEditorScreen$lambda$31(mutableState7);
            composerStartRestartGroup.startReplaceGroup(1136331477);
            if (strModelGroupEditorScreen$lambda$31 == null) {
                function5 = function4;
            } else {
                providerConfigConfigOf = ui.configOf(strModelGroupEditorScreen$lambda$31);
                composerStartRestartGroup.startReplaceGroup(1136332618);
                if (providerConfigConfigOf == null) {
                    function5 = function4;
                } else {
                    providerProviderOf = ui.providerOf(providerConfigConfigOf);
                    if (providerProviderOf != null) {
                        modelContextSettings = new ModelContextSettings(null, null, null, 7, null);
                    } else {
                        modelContextSettings = new ModelContextSettings(null, null, null, 7, null);
                    }
                    composerStartRestartGroup.startReplaceGroup(-1633490746);
                    zChangedInstance7 = ((i4 & 3670016) == 1048576) | composerStartRestartGroup.changedInstance(providerConfigConfigOf);
                    objRememberedValue14 = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance7) {
                        function5 = function4;
                        objRememberedValue14 = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return Boolean.valueOf(ModelGroupScreenKt.ModelGroupEditorScreen$lambda$57$lambda$56$lambda$53$lambda$52(function5, providerConfigConfigOf, (ModelContextSettings) obj2));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue14);
                    } else {
                        function5 = function4;
                        objRememberedValue14 = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return Boolean.valueOf(ModelGroupScreenKt.ModelGroupEditorScreen$lambda$57$lambda$56$lambda$53$lambda$52(function5, providerConfigConfigOf, (ModelContextSettings) obj2));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue14);
                    }
                    Function1 function117 = (Function1) objRememberedValue14;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(i7);
                    objRememberedValue15 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue15 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue15 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ModelGroupScreenKt.ModelGroupEditorScreen$lambda$57$lambda$56$lambda$55$lambda$54(mutableState7);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue15);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    ModelContextControlsKt.ModelContextDialog(providerConfigConfigOf, modelContextSettings, "group-context", function117, (Function0) objRememberedValue15, composerStartRestartGroup, 24960);
                    Unit unit11 = Unit.INSTANCE;
                    Unit unit12 = Unit.INSTANCE;
                }
                composerStartRestartGroup.endReplaceGroup();
            }
            composerStartRestartGroup.endReplaceGroup();
            if (ModelGroupEditorScreen$lambda$40(mutableState5)) {
                composer2 = composerStartRestartGroup;
            } else {
                composer2 = composerStartRestartGroup;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function6 = function5;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return ModelGroupScreenKt.ModelGroupEditorScreen$lambda$60(ui, str, onBack, onSave, onDelete, ensureConfig, function6, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState ModelGroupEditorScreen$lambda$12$lambda$11(ModelGroup modelGroup) {
        String name = modelGroup != null ? modelGroup.getName() : null;
        if (name == null) {
            name = "";
        }
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(name, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ModelGroupEditorScreen$lambda$13(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState ModelGroupEditorScreen$lambda$16$lambda$15(ModelGroup modelGroup) {
        GroupStrategy strategy;
        if (modelGroup == null || (strategy = modelGroup.getStrategy()) == null) {
            strategy = GroupStrategy.Failover;
        }
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(strategy.getWire(), null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ModelGroupEditorScreen$lambda$17(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState ModelGroupEditorScreen$lambda$20$lambda$19(ModelGroup modelGroup) {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(modelGroup != null ? modelGroup.getSticky() : true), null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ModelGroupEditorScreen$lambda$21(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ModelGroupEditorScreen$lambda$22(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState ModelGroupEditorScreen$lambda$24$lambda$23(ModelGroup modelGroup) {
        List<GroupMember> listEmptyList;
        if (modelGroup == null || (listEmptyList = modelGroup.getMembers()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(listEmptyList, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<GroupMember> ModelGroupEditorScreen$lambda$25(MutableState<List<GroupMember>> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean ModelGroupEditorScreen$lambda$28(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ModelGroupEditorScreen$lambda$29(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String ModelGroupEditorScreen$lambda$31(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ModelGroupEditorScreen$lambda$34(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean ModelGroupEditorScreen$lambda$37(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ModelGroupEditorScreen$lambda$38(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean ModelGroupEditorScreen$lambda$40(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ModelGroupEditorScreen$lambda$41(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Capabilities ModelGroupEditorScreen$lambda$44$lambda$43(ModelSetupUi modelSetupUi, String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        ProviderConfig providerConfigConfigOf = modelSetupUi.configOf(id);
        if (providerConfigConfigOf != null) {
            return providerConfigConfigOf.getCapabilities();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Capabilities ModelGroupEditorScreen$lambda$46$lambda$45(ModelSetupUi modelSetupUi, String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        ProviderConfig providerConfigConfigOf = modelSetupUi.configOf(id);
        if (providerConfigConfigOf != null) {
            return providerConfigConfigOf.getCapabilities();
        }
        return null;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$ModelGroupEditorScreen$3, reason: invalid class name */
    /* JADX INFO: compiled from: ModelGroupScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass3 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $adding$delegate;
        final /* synthetic */ MikaColors $c;
        final /* synthetic */ boolean $canSave;
        final /* synthetic */ MutableState<Boolean> $confirmDelete$delegate;
        final /* synthetic */ MutableState<String> $contextFor$delegate;
        final /* synthetic */ MutableState<String> $error$delegate;
        final /* synthetic */ ModelGroup $existing;
        final /* synthetic */ ModelGroup $group;
        final /* synthetic */ MutableState<List<GroupMember>> $members$delegate;
        final /* synthetic */ MutableState<String> $name$delegate;
        final /* synthetic */ Function0<Unit> $onBack;
        final /* synthetic */ Function2<ModelGroup, Continuation<? super Boolean>, Object> $onSave;
        final /* synthetic */ MutableState<Boolean> $saving$delegate;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ MutableState<Boolean> $sticky$delegate;
        final /* synthetic */ MutableState<String> $strategy$delegate;
        final /* synthetic */ ModelSetupUi $ui;
        final /* synthetic */ boolean $validMain;
        final /* synthetic */ boolean $validVision;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass3(MutableState<String> mutableState, boolean z, MikaColors mikaColors, boolean z2, CoroutineScope coroutineScope, ModelGroup modelGroup, Function2<? super ModelGroup, ? super Continuation<? super Boolean>, ? extends Object> function2, ModelGroup modelGroup2, Function0<Unit> function0, boolean z3, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<Boolean> mutableState4, MutableState<List<GroupMember>> mutableState5, ModelSetupUi modelSetupUi, MutableState<String> mutableState6, MutableState<Boolean> mutableState7, MutableState<Boolean> mutableState8, MutableState<Boolean> mutableState9) {
            this.$name$delegate = mutableState;
            this.$validMain = z;
            this.$c = mikaColors;
            this.$validVision = z2;
            this.$scope = coroutineScope;
            this.$existing = modelGroup;
            this.$onSave = function2;
            this.$group = modelGroup2;
            this.$onBack = function0;
            this.$canSave = z3;
            this.$error$delegate = mutableState2;
            this.$strategy$delegate = mutableState3;
            this.$sticky$delegate = mutableState4;
            this.$members$delegate = mutableState5;
            this.$ui = modelSetupUi;
            this.$contextFor$delegate = mutableState6;
            this.$adding$delegate = mutableState7;
            this.$saving$delegate = mutableState8;
            this.$confirmDelete$delegate = mutableState9;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState, MutableState mutableState2, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            ModelGroupScreenKt.ModelGroupEditorScreen$lambda$14(mutableState, it);
            ModelGroupScreenKt.ModelGroupEditorScreen$lambda$35(mutableState2, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$ModelGroupEditorScreen$3$2, reason: invalid class name */
        /* JADX INFO: compiled from: ModelGroupScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ MutableState<String> $strategy$delegate;

            AnonymousClass2(MutableState<String> mutableState) {
                this.$strategy$delegate = mutableState;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$3$lambda$2$lambda$1(GroupStrategy groupStrategy, MutableState mutableState) {
                ModelGroupScreenKt.ModelGroupEditorScreen$lambda$18(mutableState, groupStrategy.getWire());
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-219217701, i, -1, "com.wangzan101.mika.settings.ui.models.ModelGroupEditorScreen.<anonymous>.<anonymous> (ModelGroupScreen.kt:164)");
                }
                EnumEntries<GroupStrategy> entries = GroupStrategy.getEntries();
                ArrayList arrayList = new ArrayList();
                for (GroupStrategy groupStrategy : entries) {
                    if (groupStrategy != GroupStrategy.CostFirst) {
                        arrayList.add(groupStrategy);
                    }
                }
                final MutableState<String> mutableState = this.$strategy$delegate;
                int i2 = 0;
                for (Object obj : arrayList) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    final GroupStrategy groupStrategy2 = (GroupStrategy) obj;
                    String strStrategyTitle = ModelsCopy.INSTANCE.strategyTitle(groupStrategy2);
                    boolean zAreEqual = Intrinsics.areEqual(ModelGroupScreenKt.ModelGroupEditorScreen$lambda$17(mutableState), groupStrategy2.getWire());
                    boolean z = i2 == 0;
                    String strStrategyNote = ModelsCopy.INSTANCE.strategyNote(groupStrategy2);
                    composer.startReplaceGroup(-1633490746);
                    boolean zChanged = composer.changed(mutableState) | composer.changed(groupStrategy2.ordinal());
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$ModelGroupEditorScreen$3$2$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ModelGroupScreenKt.AnonymousClass3.AnonymousClass2.invoke$lambda$3$lambda$2$lambda$1(groupStrategy2, mutableState);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue);
                    }
                    composer.endReplaceGroup();
                    RowsKt.RadioRow(strStrategyTitle, zAreEqual, (Function0) objRememberedValue, strStrategyNote, z, false, null, null, null, null, null, composer, 0, 0, 2016);
                    i2 = i3;
                    mutableState = mutableState;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$ModelGroupEditorScreen$3$4, reason: invalid class name */
        /* JADX INFO: compiled from: ModelGroupScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass4 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ MikaColors $c;
            final /* synthetic */ MutableState<String> $contextFor$delegate;
            final /* synthetic */ MutableState<List<GroupMember>> $members$delegate;
            final /* synthetic */ ModelSetupUi $ui;

            AnonymousClass4(MutableState<List<GroupMember>> mutableState, ModelSetupUi modelSetupUi, MikaColors mikaColors, MutableState<String> mutableState2) {
                this.$members$delegate = mutableState;
                this.$ui = modelSetupUi;
                this.$c = mikaColors;
                this.$contextFor$delegate = mutableState2;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$11$lambda$10$lambda$2$lambda$1(int i, MutableState mutableState) {
                ModelGroupScreenKt.ModelGroupEditorScreen$lambda$26(mutableState, ModelGroupScreenKt.swapped(ModelGroupScreenKt.ModelGroupEditorScreen$lambda$25(mutableState), i, i - 1));
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$11$lambda$10$lambda$4$lambda$3(int i, MutableState mutableState) {
                ModelGroupScreenKt.ModelGroupEditorScreen$lambda$26(mutableState, ModelGroupScreenKt.swapped(ModelGroupScreenKt.ModelGroupEditorScreen$lambda$25(mutableState), i, i + 1));
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$11$lambda$10$lambda$6$lambda$5(GroupMember groupMember, MutableState mutableState) {
                ModelGroupScreenKt.ModelGroupEditorScreen$lambda$32(mutableState, groupMember.getConfigId());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$11$lambda$10$lambda$9$lambda$8(MutableState mutableState, int i) {
                List listModelGroupEditorScreen$lambda$25 = ModelGroupScreenKt.ModelGroupEditorScreen$lambda$25(mutableState);
                ArrayList arrayList = new ArrayList();
                int i2 = 0;
                for (Object obj : listModelGroupEditorScreen$lambda$25) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    if (i2 != i) {
                        arrayList.add(obj);
                    }
                    i2 = i3;
                }
                ModelGroupScreenKt.ModelGroupEditorScreen$lambda$26(mutableState, arrayList);
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                String configId;
                final MutableState<String> mutableState;
                Composer composer2 = composer;
                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(958995747, i, -1, "com.wangzan101.mika.settings.ui.models.ModelGroupEditorScreen.<anonymous>.<anonymous> (ModelGroupScreen.kt:178)");
                }
                List listModelGroupEditorScreen$lambda$25 = ModelGroupScreenKt.ModelGroupEditorScreen$lambda$25(this.$members$delegate);
                ModelSetupUi modelSetupUi = this.$ui;
                MutableState<List<GroupMember>> mutableState2 = this.$members$delegate;
                MikaColors mikaColors = this.$c;
                MutableState<String> mutableState3 = this.$contextFor$delegate;
                boolean z = false;
                int i2 = 0;
                for (Object obj : listModelGroupEditorScreen$lambda$25) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    final GroupMember groupMember = (GroupMember) obj;
                    ProviderConfig providerConfigConfigOf = modelSetupUi.configOf(groupMember.getConfigId());
                    Provider providerProviderOf = providerConfigConfigOf != null ? modelSetupUi.providerOf(providerConfigConfigOf) : null;
                    if (providerConfigConfigOf == null || (configId = providerConfigConfigOf.getModel()) == null) {
                        configId = groupMember.getConfigId();
                    }
                    MutableState<String> mutableState4 = mutableState3;
                    final int i4 = i2;
                    final MikaColors mikaColors2 = mikaColors;
                    final MutableState<List<GroupMember>> mutableState5 = mutableState2;
                    ModelSetupUi modelSetupUi2 = modelSetupUi;
                    RowsKt.m9161ListRowkE2Emc(null, configId, null, i2 == 0 ? true : z, 0L, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(134226994, true, new ModelGroupScreenKt$ModelGroupEditorScreen$3$4$1$1(providerProviderOf, groupMember, mutableState2, i2), composer2, 54), composer, 6, 3072, 8180);
                    Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(16), 0.0f, Dp.m6302constructorimpl(8), Dp.m6302constructorimpl(6), 2, null);
                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(4));
                    ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, centerVertically, composer, 54);
                    ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                    CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM687paddingqDBjuR0$default);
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
                    TextKt.m2375Text4IGK_g(ModelsCopy.INSTANCE.groupPriority(i3), RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.INSTANCE, 1.0f, false, 2, null), mikaColors2.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer, 0, 1572864, 65528);
                    boolean z2 = i4 > 0;
                    Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "group-up-" + i4);
                    composer.startReplaceGroup(-1633490746);
                    boolean zChanged = composer.changed(mutableState5) | composer.changed(i4);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$ModelGroupEditorScreen$3$4$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ModelGroupScreenKt.AnonymousClass3.AnonymousClass4.invoke$lambda$11$lambda$10$lambda$2$lambda$1(i4, mutableState5);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue);
                    }
                    composer.endReplaceGroup();
                    ButtonKt.TextButton((Function0) objRememberedValue, modifierTestTag, z2, null, null, null, null, null, null, ComposableSingletons$ModelGroupScreenKt.INSTANCE.getLambda$1642144912$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, TarConstants.SPARSELEN_GNU_SPARSE);
                    boolean z3 = i4 < CollectionsKt.getLastIndex(ModelGroupScreenKt.ModelGroupEditorScreen$lambda$25(mutableState5));
                    Modifier modifierTestTag2 = TestTagKt.testTag(Modifier.INSTANCE, "group-down-" + i4);
                    composer.startReplaceGroup(-1633490746);
                    boolean zChanged2 = composer.changed(mutableState5) | composer.changed(i4);
                    Object objRememberedValue2 = composer.rememberedValue();
                    if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$ModelGroupEditorScreen$3$4$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ModelGroupScreenKt.AnonymousClass3.AnonymousClass4.invoke$lambda$11$lambda$10$lambda$4$lambda$3(i4, mutableState5);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue2);
                    }
                    composer.endReplaceGroup();
                    ButtonKt.TextButton((Function0) objRememberedValue2, modifierTestTag2, z3, null, null, null, null, null, null, ComposableSingletons$ModelGroupScreenKt.INSTANCE.getLambda$1819346937$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, TarConstants.SPARSELEN_GNU_SPARSE);
                    composer.startReplaceGroup(-1633490746);
                    boolean zChangedInstance = composer.changedInstance(groupMember);
                    Object objRememberedValue3 = composer.rememberedValue();
                    if (zChangedInstance || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        mutableState = mutableState4;
                        objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$ModelGroupEditorScreen$3$4$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ModelGroupScreenKt.AnonymousClass3.AnonymousClass4.invoke$lambda$11$lambda$10$lambda$6$lambda$5(groupMember, mutableState);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue3);
                    } else {
                        mutableState = mutableState4;
                    }
                    composer.endReplaceGroup();
                    MutableState<String> mutableState6 = mutableState;
                    ButtonKt.TextButton((Function0) objRememberedValue3, TestTagKt.testTag(Modifier.INSTANCE, "group-context-" + i4), false, null, null, null, null, null, null, ComposableSingletons$ModelGroupScreenKt.INSTANCE.m8703getLambda$1094460072$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, TarConstants.XSTAR_MAGIC_OFFSET);
                    composer.startReplaceGroup(-1633490746);
                    boolean zChanged3 = composer.changed(mutableState5) | composer.changed(i4);
                    Object objRememberedValue4 = composer.rememberedValue();
                    if (zChanged3 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$ModelGroupEditorScreen$3$4$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ModelGroupScreenKt.AnonymousClass3.AnonymousClass4.invoke$lambda$11$lambda$10$lambda$9$lambda$8(mutableState5, i4);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue4);
                    }
                    composer.endReplaceGroup();
                    ButtonKt.TextButton((Function0) objRememberedValue4, TestTagKt.testTag(Modifier.INSTANCE, "group-remove-" + i4), false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(286700215, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$ModelGroupEditorScreen$3$4$1$2$5
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer3, Integer num) {
                            invoke(rowScope, composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(RowScope TextButton, Composer composer3, int i5) {
                            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
                            if ((i5 & 17) == 16 && composer3.getSkipping()) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(286700215, i5, -1, "com.wangzan101.mika.settings.ui.models.ModelGroupEditorScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ModelGroupScreen.kt:193)");
                            }
                            TextKt.m2375Text4IGK_g(ModelsCopy.INSTANCE.getGROUP_REMOVE(), (Modifier) null, mikaColors2.getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131066);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer, 54), composer, LZMA2Options.DICT_SIZE_MAX, TarConstants.XSTAR_MAGIC_OFFSET);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    mikaColors = mikaColors2;
                    mutableState2 = mutableState5;
                    composer2 = composer;
                    mutableState3 = mutableState6;
                    i2 = i3;
                    z = false;
                    modelSetupUi = modelSetupUi2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$ModelGroupEditorScreen$3$5, reason: invalid class name */
        /* JADX INFO: compiled from: ModelGroupScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass5 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ MutableState<Boolean> $adding$delegate;
            final /* synthetic */ MikaColors $c;

            AnonymousClass5(MikaColors mikaColors, MutableState<Boolean> mutableState) {
                this.$c = mikaColors;
                this.$adding$delegate = mutableState;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
                ModelGroupScreenKt.ModelGroupEditorScreen$lambda$29(mutableState, true);
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1860063682, i, -1, "com.wangzan101.mika.settings.ui.models.ModelGroupEditorScreen.<anonymous>.<anonymous> (ModelGroupScreen.kt:199)");
                }
                ImageVector plus = MikaIcons.INSTANCE.getPlus();
                String group_add_member = ModelsCopy.INSTANCE.getGROUP_ADD_MEMBER();
                long accent = this.$c.getAccent();
                TileTone tileTone = TileTone.Accent;
                composer.startReplaceGroup(5004770);
                final MutableState<Boolean> mutableState = this.$adding$delegate;
                Object objRememberedValue = composer.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$ModelGroupEditorScreen$3$5$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ModelGroupScreenKt.AnonymousClass3.AnonymousClass5.invoke$lambda$1$lambda$0(mutableState);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                RowsKt.m9161ListRowkE2Emc(plus, group_add_member, null, true, accent, tileTone, null, null, 0L, (Function0) objRememberedValue, null, 0, null, null, composer, 805506054, 0, 15812);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$3(CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, ModelGroup modelGroup, Function2 function2, ModelGroup modelGroup2, Function0 function0) {
            ModelGroupScreenKt.ModelGroupEditorScreen$lambda$38(mutableState, true);
            ModelGroupScreenKt.ModelGroupEditorScreen$lambda$35(mutableState2, null);
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new ModelGroupScreenKt$ModelGroupEditorScreen$3$7$1$1(modelGroup, function2, modelGroup2, function0, mutableState, mutableState2, null), 3, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$ModelGroupEditorScreen$3$8, reason: invalid class name */
        /* JADX INFO: compiled from: ModelGroupScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass8 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ MikaColors $c;
            final /* synthetic */ MutableState<Boolean> $confirmDelete$delegate;

            AnonymousClass8(MikaColors mikaColors, MutableState<Boolean> mutableState) {
                this.$c = mikaColors;
                this.$confirmDelete$delegate = mutableState;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
                ModelGroupScreenKt.ModelGroupEditorScreen$lambda$41(mutableState, true);
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(847010439, i, -1, "com.wangzan101.mika.settings.ui.models.ModelGroupEditorScreen.<anonymous>.<anonymous> (ModelGroupScreen.kt:222)");
                }
                ImageVector trash = MikaIcons.INSTANCE.getTrash();
                String group_delete = ModelsCopy.INSTANCE.getGROUP_DELETE();
                long bad = this.$c.getBad();
                TileTone tileTone = TileTone.Bad;
                composer.startReplaceGroup(5004770);
                final MutableState<Boolean> mutableState = this.$confirmDelete$delegate;
                Object objRememberedValue = composer.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$ModelGroupEditorScreen$3$8$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ModelGroupScreenKt.AnonymousClass3.AnonymousClass8.invoke$lambda$1$lambda$0(mutableState);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                RowsKt.m9161ListRowkE2Emc(trash, group_delete, null, true, bad, tileTone, null, null, 0L, (Function0) objRememberedValue, null, 0, null, null, composer, 805506054, 0, 15812);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1942790322, i, -1, "com.wangzan101.mika.settings.ui.models.ModelGroupEditorScreen.<anonymous> (ModelGroupScreen.kt:160)");
            }
            String group_name = ModelsCopy.INSTANCE.getGROUP_NAME();
            String strModelGroupEditorScreen$lambda$13 = ModelGroupScreenKt.ModelGroupEditorScreen$lambda$13(this.$name$delegate);
            composer.startReplaceGroup(-1633490746);
            boolean zChanged = composer.changed(this.$name$delegate);
            final MutableState<String> mutableState = this.$name$delegate;
            final MutableState<String> mutableState2 = this.$error$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$ModelGroupEditorScreen$3$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ModelGroupScreenKt.AnonymousClass3.invoke$lambda$1$lambda$0(mutableState, mutableState2, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            RowsKt.m9160InputRowzpcZPOU(group_name, strModelGroupEditorScreen$lambda$13, (Function1) objRememberedValue, ModelsCopy.INSTANCE.getGROUP_NAME_HINT(), true, 0, false, 0.0f, null, null, null, null, null, composer, CpioConstants.C_ISBLK, 0, 8160);
            float f = 8;
            RowsKt.GroupLabel(ModelsCopy.INSTANCE.getGROUP_STRATEGY(), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(f), 0.0f, 0.0f, 13, null), composer, 48, 0);
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-219217701, true, new AnonymousClass2(this.$strategy$delegate), composer, 54), composer, 48, 1);
            Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(f), 0.0f, 0.0f, 13, null);
            final MutableState<Boolean> mutableState3 = this.$sticky$delegate;
            SurfacesKt.GroupCard(modifierM687paddingqDBjuR0$default, ComposableLambdaKt.rememberComposableLambda(57927812, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt.ModelGroupEditorScreen.3.3

                /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$ModelGroupEditorScreen$3$3$1, reason: invalid class name */
                /* JADX INFO: compiled from: ModelGroupScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass1 implements Function3<RowScope, Composer, Integer, Unit> {
                    final /* synthetic */ MutableState<Boolean> $sticky$delegate;

                    AnonymousClass1(MutableState<Boolean> mutableState) {
                        this.$sticky$delegate = mutableState;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                        invoke(rowScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState, boolean z) {
                        ModelGroupScreenKt.ModelGroupEditorScreen$lambda$22(mutableState, z);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope ListRow, Composer composer, int i) {
                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                        if ((i & 17) == 16 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1892824829, i, -1, "com.wangzan101.mika.settings.ui.models.ModelGroupEditorScreen.<anonymous>.<anonymous>.<anonymous> (ModelGroupScreen.kt:170)");
                        }
                        boolean zModelGroupEditorScreen$lambda$21 = ModelGroupScreenKt.ModelGroupEditorScreen$lambda$21(this.$sticky$delegate);
                        composer.startReplaceGroup(5004770);
                        boolean zChanged = composer.changed(this.$sticky$delegate);
                        final MutableState<Boolean> mutableState = this.$sticky$delegate;
                        Object objRememberedValue = composer.rememberedValue();
                        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$ModelGroupEditorScreen$3$3$1$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return ModelGroupScreenKt.AnonymousClass3.C02523.AnonymousClass1.invoke$lambda$1$lambda$0(mutableState, ((Boolean) obj).booleanValue());
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue);
                        }
                        composer.endReplaceGroup();
                        ControlsKt.MikaSwitch(zModelGroupEditorScreen$lambda$21, (Function1) objRememberedValue, null, false, composer, 0, 12);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }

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
                        ComposerKt.traceEventStart(57927812, i2, -1, "com.wangzan101.mika.settings.ui.models.ModelGroupEditorScreen.<anonymous>.<anonymous> (ModelGroupScreen.kt:169)");
                    }
                    RowsKt.m9161ListRowkE2Emc(null, ModelsCopy.INSTANCE.getGROUP_STICKY(), null, true, 0L, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-1892824829, true, new AnonymousClass1(mutableState3), composer2, 54), composer2, 3078, 3072, 8180);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer, 54), composer, 54, 0);
            RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getGROUP_STICKY_NOTE(), null, 0L, composer, 0, 6);
            RowsKt.GroupLabel(ModelsCopy.INSTANCE.getGROUP_MEMBERS(), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(f), 0.0f, 0.0f, 13, null), composer, 48, 0);
            composer.startReplaceGroup(1289302988);
            if (ModelGroupScreenKt.ModelGroupEditorScreen$lambda$25(this.$members$delegate).isEmpty()) {
                RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getGROUP_NO_MEMBERS(), null, 0L, composer, 0, 6);
            }
            composer.endReplaceGroup();
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(958995747, true, new AnonymousClass4(this.$members$delegate, this.$ui, this.$c, this.$contextFor$delegate), composer, 54), composer, 48, 1);
            SurfacesKt.GroupCard(PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(f), 0.0f, 0.0f, 13, null), ComposableLambdaKt.rememberComposableLambda(1860063682, true, new AnonymousClass5(this.$c, this.$adding$delegate), composer, 54), composer, 54, 0);
            composer.startReplaceGroup(1289363634);
            if (!this.$validMain && !ModelGroupScreenKt.ModelGroupEditorScreen$lambda$25(this.$members$delegate).isEmpty()) {
                RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getGROUP_MAIN_NEEDS_TOOLS(), null, this.$c.getBad(), composer, 0, 2);
            }
            composer.endReplaceGroup();
            composer.startReplaceGroup(1289367126);
            if (!this.$validVision && !ModelGroupScreenKt.ModelGroupEditorScreen$lambda$25(this.$members$delegate).isEmpty()) {
                RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getGROUP_VISION_NEEDS_EYES(), null, this.$c.getWarn(), composer, 0, 2);
            }
            composer.endReplaceGroup();
            RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getGROUP_PRIVACY(), null, 0L, composer, 0, 6);
            String strModelGroupEditorScreen$lambda$34 = ModelGroupScreenKt.ModelGroupEditorScreen$lambda$34(this.$error$delegate);
            composer.startReplaceGroup(1289372372);
            if (strModelGroupEditorScreen$lambda$34 != null) {
                RowsKt.m9157FooterNoteFNF3uiM(strModelGroupEditorScreen$lambda$34, TestTagKt.testTag(Modifier.INSTANCE, "group-error"), this.$c.getBad(), composer, 48, 0);
                Unit unit = Unit.INSTANCE;
            }
            composer.endReplaceGroup();
            String save = ModelsCopy.INSTANCE.getSAVE();
            composer.startReplaceGroup(-1224400529);
            boolean zChangedInstance = composer.changedInstance(this.$scope) | composer.changedInstance(this.$existing) | composer.changedInstance(this.$onSave) | composer.changedInstance(this.$group) | composer.changed(this.$onBack);
            final CoroutineScope coroutineScope = this.$scope;
            final MutableState<Boolean> mutableState4 = this.$saving$delegate;
            final MutableState<String> mutableState5 = this.$error$delegate;
            final ModelGroup modelGroup = this.$existing;
            final Function2<ModelGroup, Continuation<? super Boolean>, Object> function2 = this.$onSave;
            final ModelGroup modelGroup2 = this.$group;
            final Function0<Unit> function0 = this.$onBack;
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$ModelGroupEditorScreen$3$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ModelGroupScreenKt.AnonymousClass3.invoke$lambda$4$lambda$3(coroutineScope, mutableState4, mutableState5, modelGroup, function2, modelGroup2, function0);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            composer.endReplaceGroup();
            ControlsKt.MikaButton(save, (Function0) objRememberedValue2, TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(f), 0.0f, 0.0f, 13, null), "group-save"), ButtonKind.Primary, ButtonSize.Medium, this.$canSave, composer, 28032, 0);
            if (this.$existing != null) {
                SurfacesKt.GroupCard(PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(f), 0.0f, 0.0f, 13, null), ComposableLambdaKt.rememberComposableLambda(847010439, true, new AnonymousClass8(this.$c, this.$confirmDelete$delegate), composer, 54), composer, 54, 0);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModelGroupEditorScreen$lambda$49$lambda$48(MutableState mutableState) {
        ModelGroupEditorScreen$lambda$29(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModelGroupEditorScreen$lambda$51$lambda$50(CoroutineScope coroutineScope, Function3 function3, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, String providerId, String model) {
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(model, "model");
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new ModelGroupScreenKt$ModelGroupEditorScreen$5$1$1(function3, providerId, model, mutableState, mutableState2, mutableState3, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ModelGroupEditorScreen$lambda$57$lambda$56$lambda$53$lambda$52(Function2 function2, ProviderConfig providerConfig, ModelContextSettings settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        return ((Boolean) function2.invoke(providerConfig.getId(), settings)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModelGroupEditorScreen$lambda$57$lambda$56$lambda$55$lambda$54(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModelGroupEditorScreen$lambda$59$lambda$58(MutableState mutableState) {
        ModelGroupEditorScreen$lambda$41(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$ModelGroupEditorScreen$8, reason: invalid class name */
    /* JADX INFO: compiled from: ModelGroupScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass8 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MikaColors $c;
        final /* synthetic */ MutableState<Boolean> $confirmDelete$delegate;
        final /* synthetic */ ModelGroup $existing;
        final /* synthetic */ Function0<Unit> $onBack;
        final /* synthetic */ Function2<String, Continuation<? super Unit>, Object> $onDelete;
        final /* synthetic */ CoroutineScope $scope;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass8(CoroutineScope coroutineScope, Function2<? super String, ? super Continuation<? super Unit>, ? extends Object> function2, ModelGroup modelGroup, Function0<Unit> function0, MutableState<Boolean> mutableState, MikaColors mikaColors) {
            this.$scope = coroutineScope;
            this.$onDelete = function2;
            this.$existing = modelGroup;
            this.$onBack = function0;
            this.$confirmDelete$delegate = mutableState;
            this.$c = mikaColors;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v7 ??, still in use, count: 1, list:
              (r1v7 ?? I:java.lang.Object) from 0x0063: INVOKE (r15v0 ?? I:androidx.compose.runtime.Composer), (r1v7 ?? I:java.lang.Object) INTERFACE call: androidx.compose.runtime.Composer.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:304)
            	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
            	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
            	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
            	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
            	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
            	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
            */
        public final void invoke(
        /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v7 ??, still in use, count: 1, list:
              (r1v7 ?? I:java.lang.Object) from 0x0063: INVOKE (r15v0 ?? I:androidx.compose.runtime.Composer), (r1v7 ?? I:java.lang.Object) INTERFACE call: androidx.compose.runtime.Composer.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:304)
            	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
            	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
            	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
            	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
            	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
            */
        /*  JADX ERROR: Method generation error
            jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r15v0 ??
            	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
            	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
            	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
            */

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(CoroutineScope coroutineScope, MutableState mutableState, Function2 function2, ModelGroup modelGroup, Function0 function0) {
            ModelGroupScreenKt.ModelGroupEditorScreen$lambda$41(mutableState, false);
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new ModelGroupScreenKt$ModelGroupEditorScreen$8$1$1$1(function2, modelGroup, function0, null), 3, null);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$ModelGroupEditorScreen$9, reason: invalid class name */
    /* JADX INFO: compiled from: ModelGroupScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass9 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $confirmDelete$delegate;

        AnonymousClass9(MutableState<Boolean> mutableState) {
            this.$confirmDelete$delegate = mutableState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
            ModelGroupScreenKt.ModelGroupEditorScreen$lambda$41(mutableState, false);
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
                ComposerKt.traceEventStart(-1346070940, i, -1, "com.wangzan101.mika.settings.ui.models.ModelGroupEditorScreen.<anonymous> (ModelGroupScreen.kt:258)");
            }
            composer.startReplaceGroup(5004770);
            final MutableState<Boolean> mutableState = this.$confirmDelete$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$ModelGroupEditorScreen$9$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ModelGroupScreenKt.AnonymousClass9.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$ModelGroupScreenKt.INSTANCE.m8704getLambda$1273363359$app_release(), composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<GroupMember> swapped(List<GroupMember> list, int i, int i2) {
        if (i < 0 || i >= list.size() || i2 < 0 || i2 >= list.size()) {
            return list;
        }
        List<GroupMember> mutableList = CollectionsKt.toMutableList((Collection) list);
        mutableList.set(i, list.get(i2));
        mutableList.set(i2, list.get(i));
        return mutableList;
    }

    private static final void AddMemberDialog(final ModelSetupUi modelSetupUi, final List<GroupMember> list, final Function0<Unit> function0, final Function2<? super String, ? super String, Unit> function2, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(712031941);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(modelSetupUi) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(list) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function2) ? 2048 : 1024;
        }
        if ((i2 & 1171) != 1170 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(712031941, i2, -1, "com.wangzan101.mika.settings.ui.models.AddMemberDialog (ModelGroupScreen.kt:272)");
            }
            composer2 = composerStartRestartGroup;
            AndroidAlertDialog_androidKt.m1442AlertDialogOix01E0(function0, ComposableLambdaKt.rememberComposableLambda(-1825343219, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt.AddMemberDialog.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i3) {
                    if ((i3 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1825343219, i3, -1, "com.wangzan101.mika.settings.ui.models.AddMemberDialog.<anonymous> (ModelGroupScreen.kt:296)");
                    }
                    ButtonKt.TextButton(function0, null, false, null, null, null, null, null, null, ComposableSingletons$ModelGroupScreenKt.INSTANCE.m8705getLambda$1877500918$app_release(), composer3, LZMA2Options.DICT_SIZE_MAX, 510);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), null, null, null, ComposableSingletons$ModelGroupScreenKt.INSTANCE.m8702getLambda$1053618415$app_release(), ComposableLambdaKt.rememberComposableLambda(-860687214, true, new AnonymousClass2(modelSetupUi, list, function2, MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6)), composerStartRestartGroup, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, composer2, ((i2 >> 6) & 14) | 1769520, 0, 16284);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ModelGroupScreenKt.AddMemberDialog$lambda$62(modelSetupUi, list, function0, function2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$AddMemberDialog$2, reason: invalid class name */
    /* JADX INFO: compiled from: ModelGroupScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass2 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MikaColors $c;
        final /* synthetic */ List<GroupMember> $existing;
        final /* synthetic */ Function2<String, String, Unit> $onAdd;
        final /* synthetic */ ModelSetupUi $ui;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(ModelSetupUi modelSetupUi, List<GroupMember> list, Function2<? super String, ? super String, Unit> function2, MikaColors mikaColors) {
            this.$ui = modelSetupUi;
            this.$existing = list;
            this.$onAdd = function2;
            this.$c = mikaColors;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$3$lambda$2(Function2 function2, Provider provider, ModelOption modelOption) {
            function2.invoke(provider.getId(), modelOption.getId());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            Composer composer2 = composer;
            int i2 = 2;
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-860687214, i, -1, "com.wangzan101.mika.settings.ui.models.AddMemberDialog.<anonymous> (ModelGroupScreen.kt:278)");
            }
            Modifier modifier = null;
            int i3 = 0;
            Modifier modifierVerticalScroll$default = ScrollKt.verticalScroll$default(SizeKt.m716heightInVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(UnixStat.DEFAULT_FILE_PERM), 1, null), ScrollKt.rememberScrollState(0, composer2, 0, 1), false, null, false, 14, null);
            ModelSetupUi modelSetupUi = this.$ui;
            List<GroupMember> list = this.$existing;
            final Function2<String, String, Unit> function2 = this.$onAdd;
            MikaColors mikaColors = this.$c;
            ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
            String str = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierVerticalScroll$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            String str2 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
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
            composer2.startReplaceGroup(-1514704379);
            if (modelSetupUi.getProviders().isEmpty()) {
                RowsKt.m9157FooterNoteFNF3uiM(ModelsCopy.INSTANCE.getROLE_EMPTY(), null, 0L, composer, 0, 6);
            }
            composer.endReplaceGroup();
            composer2.startReplaceGroup(-1514701067);
            Iterator<Provider> it = modelSetupUi.getProviders().iterator();
            while (it.hasNext()) {
                final Provider next = it.next();
                RowsKt.GroupLabel(ModelsCopy.INSTANCE.providerName(next), modifier, composer2, i3, i2);
                composer2.startReplaceGroup(-1514697830);
                for (final ModelOption modelOption : modelSetupUi.options(next)) {
                    composer2.startReplaceGroup(289031553);
                    List<GroupMember> list2 = list;
                    if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                        Iterator<T> it2 = list2.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                ProviderConfig providerConfigConfigOf = modelSetupUi.configOf(((GroupMember) it2.next()).getConfigId());
                                if (providerConfigConfigOf != null && Intrinsics.areEqual(providerConfigConfigOf.getProviderId(), next.getId()) && Intrinsics.areEqual(providerConfigConfigOf.getModel(), modelOption.getId())) {
                                    composer.endReplaceGroup();
                                }
                            }
                        }
                    }
                    Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, modifier);
                    composer2.startReplaceGroup(-1746271574);
                    boolean zChanged = composer2.changed(function2) | composer2.changedInstance(next) | composer2.changedInstance(modelOption);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$AddMemberDialog$2$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ModelGroupScreenKt.AnonymousClass2.invoke$lambda$5$lambda$3$lambda$2(function2, next, modelOption);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue);
                    }
                    composer.endReplaceGroup();
                    Modifier modifierM684paddingVpY3zN4 = PaddingKt.m684paddingVpY3zN4(ClickableKt.m271clickableXHw0xAI$default(modifierFillMaxWidth$default, false, null, null, (Function0) objRememberedValue, 7, null), Dp.m6302constructorimpl(4), Dp.m6302constructorimpl(10));
                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer2, 48);
                    String str3 = str;
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, str3);
                    int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, i3);
                    CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierM684paddingVpY3zN4);
                    Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer2, -692256719, str2);
                    if (!(composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer.startReusableNode();
                    if (composer.getInserting()) {
                        composer2.createNode(constructor2);
                    } else {
                        composer.useNode();
                    }
                    Composer composerM3335constructorimpl2 = Updater.m3335constructorimpl(composer);
                    Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    String id = modelOption.getId();
                    TextStyle body = MikaType.INSTANCE.getBody();
                    TextStyle textStyleM5813copyp1EtxEg = body.m5813copyp1EtxEg((16777183 & 1) != 0 ? body.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? body.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? body.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? body.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? body.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? body.spanStyle.getFontFamily() : FontFamily.INSTANCE.getMonospace(), (16777183 & 64) != 0 ? body.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? body.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? body.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? body.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? body.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? body.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? body.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? body.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? body.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? body.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? body.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? body.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? body.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? body.platformStyle : null, (16777183 & 1048576) != 0 ? body.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? body.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? body.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? body.paragraphStyle.getTextMotion() : null);
                    TextKt.m2375Text4IGK_g(id, RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), mikaColors.getInk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyleM5813copyp1EtxEg, composer, 0, 0, 65528);
                    TextKt.m2375Text4IGK_g(ModelsCopy.INSTANCE.getADD(), (Modifier) null, mikaColors.getAccent(), TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 3072, 0, 131058);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    composer.endReplaceGroup();
                    composer2 = composer;
                    str = str3;
                    function2 = function2;
                    list = list;
                    modelSetupUi = modelSetupUi;
                    i3 = i3;
                    modifier = modifier;
                    next = next;
                    str2 = str2;
                    i2 = 2;
                }
                composer.endReplaceGroup();
                composer2 = composer;
                str = str;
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
    public static final void ModelGroupEditorScreen$lambda$14(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ModelGroupEditorScreen$lambda$18(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ModelGroupEditorScreen$lambda$26(MutableState<List<GroupMember>> mutableState, List<GroupMember> list) {
        mutableState.setValue(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ModelGroupEditorScreen$lambda$32(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ModelGroupEditorScreen$lambda$35(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }
}

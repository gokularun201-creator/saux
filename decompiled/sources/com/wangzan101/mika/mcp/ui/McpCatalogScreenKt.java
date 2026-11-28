package com.wangzan101.mika.mcp.ui;

import android.content.Context;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FlowLayoutKt;
import androidx.compose.foundation.layout.FlowRowScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsPaddingKt;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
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
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.unit.Dp;
import androidx.core.view.PointerIconCompat;
import com.google.android.gms.actions.SearchIntents;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.cap.mcp.McpCatalog;
import com.wangzan101.mika.core.cap.mcp.McpPreset;
import com.wangzan101.mika.core.screen.uistate.UiStates;
import com.wangzan101.mika.i18n.AppLanguage;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.components.PagePartsKt;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.components.TileTone;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.ui.theme.MikaRadius;
import com.wangzan101.mika.ui.theme.MikaTheme;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: McpCatalogScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u001aE\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0007¢\u0006\u0002\u0010\n\u001a)\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u00062\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010\u000e\u001a\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¨\u0006\u0014²\u0006\n\u0010\u0015\u001a\u00020\u0006X\u008a\u008e\u0002²\u0006\n\u0010\u0016\u001a\u00020\u0006X\u008a\u008e\u0002"}, d2 = {"McpCatalogScreen", "", "catalog", "Lcom/wangzan101/mika/core/cap/mcp/McpCatalog;", "onOpenPreset", "Lkotlin/Function1;", "", "onCustomServer", "Lkotlin/Function0;", "onBack", "(Lcom/wangzan101/mika/core/cap/mcp/McpCatalog;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "CategoryChips", UiStates.SELECTED, "onSelect", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "rowShape", "Landroidx/compose/foundation/shape/RoundedCornerShape;", "i", "", "n", "app_release", SearchIntents.EXTRA_QUERY, "category"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class McpCatalogScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CategoryChips$lambda$13(String str, Function1 function1, int i, Composer composer, int i2) {
        CategoryChips(str, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit McpCatalogScreen$lambda$12(McpCatalog mcpCatalog, Function1 function1, Function0 function0, Function0 function2, int i, Composer composer, int i2) {
        McpCatalogScreen(mcpCatalog, function1, function0, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void McpCatalogScreen(final McpCatalog catalog, final Function1<? super String, Unit> onOpenPreset, final Function0<Unit> onCustomServer, final Function0<Unit> onBack, Composer composer, final int i) {
        int i2;
        boolean z;
        Composer composer2;
        Intrinsics.checkNotNullParameter(catalog, "catalog");
        Intrinsics.checkNotNullParameter(onOpenPreset, "onOpenPreset");
        Intrinsics.checkNotNullParameter(onCustomServer, "onCustomServer");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(-517870525);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(catalog) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onOpenPreset) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onCustomServer) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onBack) ? 2048 : 1024;
        }
        if ((i2 & 1171) != 1170 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-517870525, i2, -1, "com.wangzan101.mika.mcp.ui.McpCatalogScreen (McpCatalogScreen.kt:123)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Context context = (Context) objConsume;
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged = composerStartRestartGroup.changed(context);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                String tag = AppLanguage.INSTANCE.resolved(context).getTag();
                if (tag == null) {
                    tag = "en";
                }
                objRememberedValue = tag;
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            String str = (String) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged2 = composerStartRestartGroup.changed(context);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = McpLogos.INSTANCE.load(context);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            McpLogos mcpLogos = (McpLogos) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            Object[] objArr = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.mcp.ui.McpCatalogScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return McpCatalogScreenKt.McpCatalogScreen$lambda$3$lambda$2();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceGroup();
            MutableState mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr, (Saver) null, (String) null, (Function0) objRememberedValue3, composerStartRestartGroup, 3072, 6);
            Object[] objArr2 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.mcp.ui.McpCatalogScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return McpCatalogScreenKt.McpCatalogScreen$lambda$7$lambda$6();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            composerStartRestartGroup.endReplaceGroup();
            MutableState mutableState2 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr2, (Saver) null, (String) null, (Function0) objRememberedValue4, composerStartRestartGroup, 3072, 6);
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            String string = StringsKt.trim((CharSequence) McpCatalogScreen$lambda$4(mutableState)).toString();
            String strMcpCatalogScreen$lambda$8 = McpCatalogScreen$lambda$8(mutableState2);
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            boolean zChanged3 = composerStartRestartGroup.changed(strMcpCatalogScreen$lambda$8) | composerStartRestartGroup.changed(catalog) | composerStartRestartGroup.changed(string) | composerStartRestartGroup.changed(str);
            ArrayList arrayListRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged3 || arrayListRememberedValue == Composer.INSTANCE.getEmpty()) {
                List<McpPreset> presets = catalog.getPresets();
                ArrayList arrayList = new ArrayList();
                Iterator it = presets.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    McpPreset mcpPreset = (McpPreset) next;
                    String strOf = McpCategory.INSTANCE.of(mcpPreset);
                    Iterator it2 = it;
                    if (Intrinsics.areEqual(McpCatalogScreen$lambda$8(mutableState2), McpCategory.ALL) || Intrinsics.areEqual(strOf, McpCatalogScreen$lambda$8(mutableState2))) {
                        String str2 = string;
                        if (str2.length() == 0 || StringsKt.contains((CharSequence) mcpPreset.getName(), (CharSequence) str2, true) || StringsKt.contains((CharSequence) mcpPreset.getSummary().resolve(str), (CharSequence) str2, true)) {
                            arrayList.add(next);
                        }
                    }
                    it = it2;
                }
                z = true;
                arrayListRememberedValue = arrayList;
                composerStartRestartGroup.updateRememberedValue(arrayListRememberedValue);
            } else {
                z = true;
            }
            composerStartRestartGroup.endReplaceGroup();
            boolean z2 = z;
            composer2 = composerStartRestartGroup;
            SurfacesKt.PageBackground(null, ComposableLambdaKt.rememberComposableLambda(1878450689, z2, new C15361(onBack, mutableState2, (List) arrayListRememberedValue, mcpLogos, colors, str, onOpenPreset, mutableState, onCustomServer), composer2, 54), composer2, 48, z2 ? 1 : 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.mcp.ui.McpCatalogScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return McpCatalogScreenKt.McpCatalogScreen$lambda$12(catalog, onOpenPreset, onCustomServer, onBack, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState McpCatalogScreen$lambda$3$lambda$2() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String McpCatalogScreen$lambda$4(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState McpCatalogScreen$lambda$7$lambda$6() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(McpCategory.ALL, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String McpCatalogScreen$lambda$8(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.mcp.ui.McpCatalogScreenKt$McpCatalogScreen$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: McpCatalogScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C15361 implements Function3<BoxScope, Composer, Integer, Unit> {
        final /* synthetic */ MikaColors $c;
        final /* synthetic */ MutableState<String> $category$delegate;
        final /* synthetic */ List<McpPreset> $filtered;
        final /* synthetic */ String $langTag;
        final /* synthetic */ McpLogos $logos;
        final /* synthetic */ Function0<Unit> $onBack;
        final /* synthetic */ Function0<Unit> $onCustomServer;
        final /* synthetic */ Function1<String, Unit> $onOpenPreset;
        final /* synthetic */ MutableState<String> $query$delegate;

        /* JADX WARN: Multi-variable type inference failed */
        C15361(Function0<Unit> function0, MutableState<String> mutableState, List<McpPreset> list, McpLogos mcpLogos, MikaColors mikaColors, String str, Function1<? super String, Unit> function1, MutableState<String> mutableState2, Function0<Unit> function2) {
            this.$onBack = function0;
            this.$category$delegate = mutableState;
            this.$filtered = list;
            this.$logos = mcpLogos;
            this.$c = mikaColors;
            this.$langTag = str;
            this.$onOpenPreset = function1;
            this.$query$delegate = mutableState2;
            this.$onCustomServer = function2;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(BoxScope boxScope, Composer composer, Integer num) {
            invoke(boxScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$11$lambda$2$lambda$1$lambda$0(MutableState mutableState, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            McpCatalogScreenKt.McpCatalogScreen$lambda$5(mutableState, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$11$lambda$4$lambda$3(MutableState mutableState, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            McpCatalogScreenKt.McpCatalogScreen$lambda$9(mutableState, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$11$lambda$10$lambda$9(final List list, final McpLogos mcpLogos, final MikaColors mikaColors, final String str, final Function1 function1, LazyListScope LazyColumn) {
            Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
            if (list.isEmpty()) {
                LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$McpCatalogScreenKt.INSTANCE.m8044getLambda$543606746$app_release(), 3, null);
            } else {
                final Function2 function2 = new Function2() { // from class: com.wangzan101.mika.mcp.ui.McpCatalogScreenKt$McpCatalogScreen$1$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return McpCatalogScreenKt.C15361.invoke$lambda$11$lambda$10$lambda$9$lambda$5(((Integer) obj).intValue(), (McpPreset) obj2);
                    }
                };
                LazyColumn.items(list.size(), new Function1<Integer, Object>() { // from class: com.wangzan101.mika.mcp.ui.McpCatalogScreenKt$McpCatalogScreen$1$invoke$lambda$11$lambda$10$lambda$9$$inlined$itemsIndexed$default$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                        return invoke(num.intValue());
                    }

                    public final Object invoke(int i) {
                        return function2.invoke(Integer.valueOf(i), list.get(i));
                    }
                }, new Function1<Integer, Object>() { // from class: com.wangzan101.mika.mcp.ui.McpCatalogScreenKt$McpCatalogScreen$1$invoke$lambda$11$lambda$10$lambda$9$$inlined$itemsIndexed$default$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                        return invoke(num.intValue());
                    }

                    public final Object invoke(int i) {
                        list.get(i);
                        return null;
                    }
                }, ComposableLambdaKt.composableLambdaInstance(-1091073711, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.mcp.ui.McpCatalogScreenKt$McpCatalogScreen$1$invoke$lambda$11$lambda$10$lambda$9$$inlined$itemsIndexed$default$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(4);
                    }

                    @Override // kotlin.jvm.functions.Function4
                    public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                        invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(LazyItemScope lazyItemScope, int i, Composer composer, int i2) {
                        int i3;
                        ComposerKt.sourceInformation(composer, "C188@8866L26:LazyDsl.kt#428nma");
                        if ((i2 & 6) == 0) {
                            i3 = i2 | (composer.changed(lazyItemScope) ? 4 : 2);
                        } else {
                            i3 = i2;
                        }
                        if ((i2 & 48) == 0) {
                            i3 |= composer.changed(i) ? 32 : 16;
                        }
                        if ((i3 & 147) == 146 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1091073711, i3, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:188)");
                        }
                        final McpPreset mcpPreset = (McpPreset) list.get(i);
                        composer.startReplaceGroup(1795489612);
                        ImageVector imageVectorLogo = mcpLogos.logo(mcpPreset.getId());
                        Modifier modifierM238backgroundbw27NRU$default = BackgroundKt.m238backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), McpCatalogScreenKt.rowShape(i, list.size())), mikaColors.getSurface(), null, 2, null);
                        ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                        CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM238backgroundbw27NRU$default);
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
                        Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                            composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                        if (imageVectorLogo == null) {
                            imageVectorLogo = McpCategory.INSTANCE.icon(McpCategory.INSTANCE.of(mcpPreset));
                        }
                        String name = mcpPreset.getName();
                        String strResolve = mcpPreset.getSummary().resolve(str);
                        boolean z = i == 0;
                        Color colorM8085tileijrfgN4 = mcpLogos.m8085tileijrfgN4(mcpPreset.getId());
                        composer.startReplaceGroup(-1633490746);
                        boolean zChanged = composer.changed(function1) | composer.changedInstance(mcpPreset);
                        Object objRememberedValue = composer.rememberedValue();
                        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            final Function1 function3 = function1;
                            objRememberedValue = (Function0) new Function0<Unit>() { // from class: com.wangzan101.mika.mcp.ui.McpCatalogScreenKt$McpCatalogScreen$1$1$4$1$2$1$1$1
                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    invoke2();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2() {
                                    function3.invoke(mcpPreset.getId());
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue);
                        }
                        composer.endReplaceGroup();
                        RowsKt.m9161ListRowkE2Emc(imageVectorLogo, name, strResolve, z, 0L, null, colorM8085tileijrfgN4, null, 0L, (Function0) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "mcp-preset-" + mcpPreset.getId()), 0, null, ComposableSingletons$McpCatalogScreenKt.INSTANCE.getLambda$55879653$app_release(), composer, 0, 3072, 6576);
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        composer.endReplaceGroup();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object invoke$lambda$11$lambda$10$lambda$9$lambda$5(int i, McpPreset p) {
            Intrinsics.checkNotNullParameter(p, "p");
            return p.getId();
        }

        public final void invoke(BoxScope PageBackground, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(PageBackground, "$this$PageBackground");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1878450689, i, -1, "com.wangzan101.mika.mcp.ui.McpCatalogScreen.<anonymous> (McpCatalogScreen.kt:142)");
            }
            Modifier modifierWindowInsetsPadding = WindowInsetsPaddingKt.windowInsetsPadding(WindowInsetsPaddingKt.windowInsetsPadding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), WindowInsets_androidKt.getNavigationBars(WindowInsets.INSTANCE, composer, 6)), WindowInsets_androidKt.getIme(WindowInsets.INSTANCE, composer, 6));
            Function0<Unit> function0 = this.$onBack;
            final MutableState<String> mutableState = this.$category$delegate;
            final List<McpPreset> list = this.$filtered;
            final McpLogos mcpLogos = this.$logos;
            final MikaColors mikaColors = this.$c;
            final String str = this.$langTag;
            final Function1<String, Unit> function1 = this.$onOpenPreset;
            final MutableState<String> mutableState2 = this.$query$delegate;
            final Function0<Unit> function2 = this.$onCustomServer;
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierWindowInsetsPadding);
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
            ControlsKt.m9138TopBar6oU6zVQ(StringResources_androidKt.stringResource(R.string.mcp_catalog_title, composer, 0), MikaIcons.INSTANCE.getBack(), function0, StringResources_androidKt.stringResource(R.string.back, composer, 0), false, null, null, 0L, 0L, null, composer, 48, PointerIconCompat.TYPE_TEXT);
            float f = 16;
            Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(4), Dp.m6302constructorimpl(f), 0.0f, 8, null);
            ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierM687paddingqDBjuR0$default);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor2);
            } else {
                composer.useNode();
            }
            Composer composerM3335constructorimpl2 = Updater.m3335constructorimpl(composer);
            Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            String strMcpCatalogScreen$lambda$4 = McpCatalogScreenKt.McpCatalogScreen$lambda$4(mutableState2);
            composer.startReplaceGroup(5004770);
            boolean zChanged = composer.changed(mutableState2);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.mcp.ui.McpCatalogScreenKt$McpCatalogScreen$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return McpCatalogScreenKt.C15361.invoke$lambda$11$lambda$2$lambda$1$lambda$0(mutableState2, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            PagePartsKt.SearchField(strMcpCatalogScreen$lambda$4, (Function1) objRememberedValue, StringResources_androidKt.stringResource(R.string.mcp_catalog_search_hint, composer, 0), TestTagKt.testTag(Modifier.INSTANCE, "mcp-catalog-search"), null, composer, 3072, 16);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            String strMcpCatalogScreen$lambda$8 = McpCatalogScreenKt.McpCatalogScreen$lambda$8(mutableState);
            composer.startReplaceGroup(5004770);
            boolean zChanged2 = composer.changed(mutableState);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.mcp.ui.McpCatalogScreenKt$McpCatalogScreen$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return McpCatalogScreenKt.C15361.invoke$lambda$11$lambda$4$lambda$3(mutableState, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            composer.endReplaceGroup();
            McpCatalogScreenKt.CategoryChips(strMcpCatalogScreen$lambda$8, (Function1) objRememberedValue2, composer, 0);
            SurfacesKt.GroupCard(PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(12), 0.0f, 0.0f, 13, null), ComposableLambdaKt.rememberComposableLambda(272829258, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.mcp.ui.McpCatalogScreenKt$McpCatalogScreen$1$1$3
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
                        ComposerKt.traceEventStart(272829258, i2, -1, "com.wangzan101.mika.mcp.ui.McpCatalogScreen.<anonymous>.<anonymous>.<anonymous> (McpCatalogScreen.kt:149)");
                    }
                    RowsKt.m9161ListRowkE2Emc(MikaIcons.INSTANCE.getLink(), StringResources_androidKt.stringResource(R.string.mcp_catalog_custom, composer2, 0), null, true, mikaColors.getAccent(), TileTone.Accent, null, null, 0L, function2, TestTagKt.testTag(Modifier.INSTANCE, "mcp-catalog-custom"), 0, null, ComposableSingletons$McpCatalogScreenKt.INSTANCE.m8045getLambda$70960469$app_release(), composer2, 199686, 3078, 6596);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer, 54), composer, 54, 0);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null);
            PaddingValues paddingValuesM680PaddingValuesa9UjIt4$default = PaddingKt.m680PaddingValuesa9UjIt4$default(Dp.m6302constructorimpl(f), 0.0f, Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(24), 2, null);
            composer.startReplaceGroup(-1224400529);
            boolean zChangedInstance = composer.changedInstance(list) | composer.changedInstance(mcpLogos) | composer.changed(mikaColors) | composer.changed(str) | composer.changed(function1);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                Object obj = new Function1() { // from class: com.wangzan101.mika.mcp.ui.McpCatalogScreenKt$McpCatalogScreen$1$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return McpCatalogScreenKt.C15361.invoke$lambda$11$lambda$10$lambda$9(list, mcpLogos, mikaColors, str, function1, (LazyListScope) obj2);
                    }
                };
                composer.updateRememberedValue(obj);
                objRememberedValue3 = obj;
            }
            composer.endReplaceGroup();
            LazyDslKt.LazyColumn(modifierFillMaxWidth$default, null, paddingValuesM680PaddingValuesa9UjIt4$default, false, null, null, null, false, (Function1) objRememberedValue3, composer, 384, 250);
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
    public static final void CategoryChips(final String str, final Function1<? super String, Unit> function1, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1639842795);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 32 : 16;
        }
        if ((i2 & 19) != 18 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1639842795, i2, -1, "com.wangzan101.mika.mcp.ui.CategoryChips (McpCatalogScreen.kt:190)");
            }
            float f = 16;
            float f2 = 7;
            FlowLayoutKt.FlowRow(PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(10), Dp.m6302constructorimpl(f), 0.0f, 8, null), Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f2)), Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f2)), 0, 0, null, ComposableLambdaKt.rememberComposableLambda(-2133621232, true, new AnonymousClass1(str, function1), composerStartRestartGroup, 54), composerStartRestartGroup, 1573296, 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.mcp.ui.McpCatalogScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return McpCatalogScreenKt.CategoryChips$lambda$13(str, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.mcp.ui.McpCatalogScreenKt$CategoryChips$1, reason: invalid class name */
    /* JADX INFO: compiled from: McpCatalogScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1 implements Function3<FlowRowScope, Composer, Integer, Unit> {
        final /* synthetic */ Function1<String, Unit> $onSelect;
        final /* synthetic */ String $selected;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(String str, Function1<? super String, Unit> function1) {
            this.$selected = str;
            this.$onSelect = function1;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(FlowRowScope flowRowScope, Composer composer, Integer num) {
            invoke(flowRowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Function1 function1) {
            function1.invoke(McpCategory.ALL);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$3$lambda$2(Function1 function1, String str) {
            function1.invoke(str);
            return Unit.INSTANCE;
        }

        public final void invoke(FlowRowScope FlowRow, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2133621232, i, -1, "com.wangzan101.mika.mcp.ui.CategoryChips.<anonymous> (McpCatalogScreen.kt:196)");
            }
            String strStringResource = StringResources_androidKt.stringResource(R.string.mcp_category_all, composer, 0);
            boolean zAreEqual = Intrinsics.areEqual(this.$selected, McpCategory.ALL);
            composer.startReplaceGroup(5004770);
            boolean zChanged = composer.changed(this.$onSelect);
            final Function1<String, Unit> function1 = this.$onSelect;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.mcp.ui.McpCatalogScreenKt$CategoryChips$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return McpCatalogScreenKt.AnonymousClass1.invoke$lambda$1$lambda$0(function1);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ControlsKt.SelectChip(strStringResource, zAreEqual, (Function0) objRememberedValue, null, true, false, composer, CpioConstants.C_ISBLK, 40);
            List<String> order = McpCategory.INSTANCE.getOrder();
            String str = this.$selected;
            final Function1<String, Unit> function2 = this.$onSelect;
            for (final String str2 : order) {
                String strStringResource2 = StringResources_androidKt.stringResource(McpCategory.INSTANCE.labelRes(str2), composer, 0);
                boolean zAreEqual2 = Intrinsics.areEqual(str, str2);
                composer.startReplaceGroup(-1633490746);
                boolean zChanged2 = composer.changed(function2) | composer.changed(str2);
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.mcp.ui.McpCatalogScreenKt$CategoryChips$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return McpCatalogScreenKt.AnonymousClass1.invoke$lambda$4$lambda$3$lambda$2(function2, str2);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                composer.endReplaceGroup();
                ControlsKt.SelectChip(strStringResource2, zAreEqual2, (Function0) objRememberedValue2, null, true, false, composer, CpioConstants.C_ISBLK, 40);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RoundedCornerShape rowShape(int i, int i2) {
        float fM9231getCardD9Ej5fM = MikaRadius.INSTANCE.m9231getCardD9Ej5fM();
        float fM6302constructorimpl = i == 0 ? fM9231getCardD9Ej5fM : Dp.m6302constructorimpl(0);
        float fM6302constructorimpl2 = i == 0 ? fM9231getCardD9Ej5fM : Dp.m6302constructorimpl(0);
        int i3 = i2 - 1;
        float fM6302constructorimpl3 = i == i3 ? fM9231getCardD9Ej5fM : Dp.m6302constructorimpl(0);
        if (i != i3) {
            fM9231getCardD9Ej5fM = Dp.m6302constructorimpl(0);
        }
        return RoundedCornerShapeKt.m967RoundedCornerShapea9UjIt4(fM6302constructorimpl, fM6302constructorimpl2, fM9231getCardD9Ej5fM, fM6302constructorimpl3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void McpCatalogScreen$lambda$5(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void McpCatalogScreen$lambda$9(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }
}

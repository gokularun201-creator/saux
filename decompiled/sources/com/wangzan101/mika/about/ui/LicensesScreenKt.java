package com.wangzan101.mika.about.ui;

import android.content.Context;
import androidx.activity.compose.BackHandlerKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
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
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import com.wangzan101.mika.R;
import com.wangzan101.mika.ui.components.PagePartsKt;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.ui.theme.MikaType;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: LicensesScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u001a\u001b\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0007¢\u0006\u0002\u0010\u0004\"\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"LicensesScreen", "", "onBack", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "LICENSE_ASSET", "", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class LicensesScreenKt {
    private static final String LICENSE_ASSET = "licenses/Apache-2.0.txt";

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LicensesScreen$lambda$7(Function0 function0, int i, Composer composer, int i2) {
        LicensesScreen(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void LicensesScreen(final Function0<Unit> onBack, Composer composer, final int i) {
        Object objM9749constructorimpl;
        Object objM9749constructorimpl2;
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(504194170);
        int i2 = (i & 6) == 0 ? (composerStartRestartGroup.changedInstance(onBack) ? 4 : 2) | i : i;
        if ((i2 & 3) != 2 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(504194170, i2, -1, "com.wangzan101.mika.about.ui.LicensesScreen (LicensesScreen.kt:86)");
            }
            int i3 = (i2 << 3) & 112;
            BackHandlerKt.BackHandler(false, onBack, composerStartRestartGroup, i3, 1);
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Context context = (Context) objConsume;
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    InputStream inputStreamOpen = context.getAssets().open(LICENSE_ASSET);
                    try {
                        InputStream inputStream = inputStreamOpen;
                        Intrinsics.checkNotNull(inputStream);
                        String strDecodeToString = StringsKt.decodeToString(ByteStreamsKt.readBytes(inputStream));
                        CloseableKt.closeFinally(inputStreamOpen, null);
                        objM9749constructorimpl = Result.m9749constructorimpl(strDecodeToString);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(inputStreamOpen, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th3));
                }
                if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                    objM9749constructorimpl = "";
                }
                objRememberedValue = (String) objM9749constructorimpl;
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final String str = (String) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    InputStream inputStreamOpen2 = context.getAssets().open("runtime/packages.json");
                    try {
                        InputStream inputStream2 = inputStreamOpen2;
                        Licenses licenses = Licenses.INSTANCE;
                        Intrinsics.checkNotNull(inputStream2);
                        List<Licenses.Entry> listRuntimePackages = licenses.runtimePackages(StringsKt.decodeToString(ByteStreamsKt.readBytes(inputStream2)));
                        CloseableKt.closeFinally(inputStreamOpen2, null);
                        objM9749constructorimpl2 = Result.m9749constructorimpl(listRuntimePackages);
                        List listEmptyList = CollectionsKt.emptyList();
                        if (Result.m9755isFailureimpl(objM9749constructorimpl2)) {
                            objM9749constructorimpl2 = listEmptyList;
                        }
                        objRememberedValue2 = (List) objM9749constructorimpl2;
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } catch (Throwable th4) {
                        try {
                            throw th4;
                        } catch (Throwable th5) {
                            CloseableKt.closeFinally(inputStreamOpen2, th4);
                            throw th5;
                        }
                    }
                } catch (Throwable th6) {
                    Result.Companion companion4 = Result.INSTANCE;
                    objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th6));
                }
            }
            List list = (List) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            List<Licenses.Entry> entries = Licenses.INSTANCE.getENTRIES();
            ArrayList arrayList = new ArrayList();
            for (Object obj : entries) {
                if (!Intrinsics.areEqual(((Licenses.Entry) obj).getName(), "Mika")) {
                    arrayList.add(obj);
                }
            }
            final List listPlus = CollectionsKt.plus((Collection) arrayList, (Iterable) list);
            PagePartsKt.SubPage(AboutCopy.INSTANCE.getLICENSE_TITLE(), onBack, null, null, ComposableLambdaKt.rememberComposableLambda(-682931414, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.about.ui.LicensesScreenKt.LicensesScreen.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                    invoke(columnScope, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope SubPage, Composer composer2, int i4) {
                    Intrinsics.checkNotNullParameter(SubPage, "$this$SubPage");
                    if ((i4 & 17) == 16 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-682931414, i4, -1, "com.wangzan101.mika.about.ui.LicensesScreen.<anonymous> (LicensesScreen.kt:98)");
                    }
                    composer2.startReplaceGroup(832908133);
                    if (str.length() > 0) {
                        Modifier modifierTestTag = TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m6302constructorimpl(12), 7, null), "license-text");
                        final String str2 = str;
                        SurfacesKt.MikaCard(modifierTestTag, null, ComposableLambdaKt.rememberComposableLambda(833229966, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.about.ui.LicensesScreenKt.LicensesScreen.1.1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                                invoke(columnScope, composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(ColumnScope MikaCard, Composer composer3, int i5) {
                                Intrinsics.checkNotNullParameter(MikaCard, "$this$MikaCard");
                                if ((i5 & 17) == 16 && composer3.getSkipping()) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(833229966, i5, -1, "com.wangzan101.mika.about.ui.LicensesScreen.<anonymous>.<anonymous> (LicensesScreen.kt:100)");
                                }
                                String string = StringsKt.trimEnd((CharSequence) str2).toString();
                                Modifier modifierM683padding3ABfNKs = PaddingKt.m683padding3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(16));
                                TextStyle micro = MikaType.INSTANCE.getMicro();
                                TextKt.m2375Text4IGK_g(string, modifierM683padding3ABfNKs, MikaTheme.INSTANCE.getColors(composer3, 6).getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, micro.m5813copyp1EtxEg((16777183 & 1) != 0 ? micro.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? micro.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? micro.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? micro.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? micro.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? micro.spanStyle.getFontFamily() : FontFamily.INSTANCE.getMonospace(), (16777183 & 64) != 0 ? micro.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? micro.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? micro.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? micro.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? micro.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? micro.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? micro.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? micro.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? micro.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? micro.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? micro.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? micro.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? micro.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? micro.platformStyle : null, (16777183 & 1048576) != 0 ? micro.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? micro.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? micro.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? micro.paragraphStyle.getTextMotion() : null), composer3, 48, 0, 65528);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer2, 54), composer2, 390, 2);
                    }
                    composer2.endReplaceGroup();
                    RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.licenses_third_party, new Object[]{Integer.valueOf(listPlus.size())}, composer2, 0), null, composer2, 0, 2);
                    final List<Licenses.Entry> list2 = listPlus;
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-476480393, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.about.ui.LicensesScreenKt.LicensesScreen.1.2
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                            invoke(columnScope, composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        public final void invoke(ColumnScope GroupCard, Composer composer3, int i5) {
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i5 & 17) == 16 && composer3.getSkipping()) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-476480393, i5, -1, "com.wangzan101.mika.about.ui.LicensesScreen.<anonymous>.<anonymous> (LicensesScreen.kt:109)");
                            }
                            int i6 = 0;
                            int i7 = 0;
                            for (Object obj2 : list2) {
                                int i8 = i7 + 1;
                                if (i7 < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                Licenses.Entry entry = (Licenses.Entry) obj2;
                                ComposerKt.sourceInformationMarkerStart(composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                                Modifier.Companion companion5 = Modifier.INSTANCE;
                                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, i6);
                                ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, i6);
                                CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, companion5);
                                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                ComposerKt.sourceInformationMarkerStart(composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                if (!(composer3.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                composer3.startReusableNode();
                                if (composer3.getInserting()) {
                                    composer3.createNode(constructor);
                                } else {
                                    composer3.useNode();
                                }
                                Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composer3);
                                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                }
                                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                                ComposerKt.sourceInformationMarkerStart(composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                int i9 = i6;
                                RowsKt.m9161ListRowkE2Emc(null, entry.getName(), entry.getLicense(), i7 == 0 ? 1 : i6, 0L, null, null, null, 0L, null, null, 0, null, null, composer3, 6, 0, 16368);
                                float f = 16;
                                TextKt.m2375Text4IGK_g(entry.getNote(), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m6302constructorimpl(f), 0.0f, Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(12), 2, null), MikaTheme.INSTANCE.getColors(composer3, 6).getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer3, 48, 1572864, 65528);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                i7 = i8;
                                i6 = i9;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer2, 54), composer2, 48, 1);
                    RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.licenses_footer, composer2, 0), null, 0L, composer2, 0, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, i3 | CpioConstants.C_ISBLK, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.about.ui.LicensesScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return LicensesScreenKt.LicensesScreen$lambda$7(onBack, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }
}

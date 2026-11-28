package com.wangzan101.mika.skills.ui;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.activity.compose.BackHandlerKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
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
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt;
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
import androidx.exifinterface.media.ExifInterface;
import com.google.android.gms.actions.SearchIntents;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.learn.knowledge.FrontMatter;
import com.wangzan101.mika.core.screen.uistate.UiStates;
import com.wangzan101.mika.skills.MarketEntry;
import com.wangzan101.mika.skills.SkillMarket;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.components.DialogKt;
import com.wangzan101.mika.ui.components.PagePartsKt;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.components.TextFieldsKt;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.ui.theme.MikaType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import okhttp3.OkHttpClient;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: SkillMarketScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u001a1\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005H\u0001¢\u0006\u0002\u0010\u0007\u001a'\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\n0\t\"\u0004\b\u0000\u0010\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\n0\u0003H\u0003¢\u0006\u0002\u0010\f\u001aH\u0010\r\u001a\u00020\u0001\"\u0004\b\u0000\u0010\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\n0\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0017\u0010\u0010\u001a\u0013\u0012\u0004\u0012\u0002H\n\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u0011H\u0003¢\u0006\u0002\u0010\u0012¨\u0006\u0013²\u0006\n\u0010\u0014\u001a\u00020\u0006X\u008a\u008e\u0002²\u0006\n\u0010\u0015\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\n\u0010\u0017\u001a\u00020\u0006X\u008a\u008e\u0002²\u0006\f\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u008a\u008e\u0002²\u0006\n\u0010\u001a\u001a\u00020\u001bX\u008a\u008e\u0002²\u0006\n\u0010\u000f\u001a\u00020\u001bX\u008a\u008e\u0002²\u0006\f\u0010\u001c\u001a\u0004\u0018\u00010\u0006X\u008a\u008e\u0002²\u0006\n\u0010\u001d\u001a\u00020\u0006X\u008a\u008e\u0002"}, d2 = {"SkillMarketScreen", "", "onBack", "Lkotlin/Function0;", "onImport", "Lkotlin/Function1;", "", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "marketLoad", "Lcom/wangzan101/mika/skills/ui/MarketLoad;", ExifInterface.GPS_DIRECTION_TRUE, "fetch", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)Lcom/wangzan101/mika/skills/ui/MarketLoad;", "MarketContent", "load", "retry", "content", "Landroidx/compose/runtime/Composable;", "(Lcom/wangzan101/mika/skills/ui/MarketLoad;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "app_release", "repo", "editing", "", SearchIntents.EXTRA_QUERY, UiStates.SELECTED, "Lcom/wangzan101/mika/skills/MarketEntry;", "refresh", "", "problem", "value"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SkillMarketScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MarketContent$lambda$31(MarketLoad marketLoad, Function0 function0, Function3 function3, int i, Composer composer, int i2) {
        MarketContent(marketLoad, function0, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SkillMarketScreen$lambda$29(Function0 function0, Function1 function1, int i, Composer composer, int i2) {
        SkillMarketScreen(function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void SkillMarketScreen(final Function0<Unit> onBack, final Function1<? super String, String> onImport, Composer composer, final int i) {
        int i2;
        final MutableState mutableState;
        final MutableState mutableState2;
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Intrinsics.checkNotNullParameter(onImport, "onImport");
        Composer composerStartRestartGroup = composer.startRestartGroup(-133621204);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(onBack) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onImport) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-133621204, i3, -1, "com.wangzan101.mika.skills.ui.SkillMarketScreen (SkillMarketScreen.kt:31)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Context context = (Context) objConsume;
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = context.getSharedPreferences("skill_market", 0);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            SharedPreferences sharedPreferences = (SharedPreferences) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            int i4 = 1;
            OkHttpClient okHttpClient = null;
            Object[] objArr = 0;
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new SkillMarket(okHttpClient, i4, objArr == true ? 1 : 0);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final SkillMarket skillMarket = (SkillMarket) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                String string = sharedPreferences.getString("repo", null);
                if (string == null) {
                    string = "";
                }
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(string, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            MutableState mutableState3 = (MutableState) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            Object[] objArr2 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.skills.ui.SkillMarketScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SkillMarketScreenKt.SkillMarketScreen$lambda$6$lambda$5();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            composerStartRestartGroup.endReplaceGroup();
            final MutableState mutableState4 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr2, (Saver) null, (String) null, (Function0) objRememberedValue4, composerStartRestartGroup, 3072, 6);
            Object[] objArr3 = {SkillMarketScreen$lambda$3(mutableState3)};
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.skills.ui.SkillMarketScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SkillMarketScreenKt.SkillMarketScreen$lambda$10$lambda$9();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            composerStartRestartGroup.endReplaceGroup();
            MutableState mutableState5 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr3, (Saver) null, (String) null, (Function0) objRememberedValue5, composerStartRestartGroup, 3072, 6);
            Object objSkillMarketScreen$lambda$3 = SkillMarketScreen$lambda$3(mutableState3);
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged = composerStartRestartGroup.changed(objSkillMarketScreen$lambda$3);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            final MutableState mutableState6 = (MutableState) objRememberedValue6;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = SnapshotIntStateKt.mutableIntStateOf(0);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            MutableIntState mutableIntState = (MutableIntState) objRememberedValue7;
            composerStartRestartGroup.endReplaceGroup();
            MarketEntry marketEntrySkillMarketScreen$lambda$14 = SkillMarketScreen$lambda$14(mutableState6);
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean zChanged2 = composerStartRestartGroup.changed(mutableState6) | ((i3 & 14) == 4);
            Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue8 = new Function0() { // from class: com.wangzan101.mika.skills.ui.SkillMarketScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SkillMarketScreenKt.SkillMarketScreen$lambda$20$lambda$19(onBack, mutableState6);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            }
            Function0 function0 = (Function0) objRememberedValue8;
            composerStartRestartGroup.endReplaceGroup();
            BackHandlerKt.BackHandler(false, function0, composerStartRestartGroup, 0, 1);
            composerStartRestartGroup.startMovableGroup(439070115, composerStartRestartGroup.joinKey(SkillMarketScreen$lambda$3(mutableState3), Integer.valueOf(SkillMarketScreen$lambda$17(mutableIntState))));
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(skillMarket);
            Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                mutableState = mutableState3;
                objRememberedValue9 = new Function0() { // from class: com.wangzan101.mika.skills.ui.SkillMarketScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SkillMarketScreenKt.SkillMarketScreen$lambda$22$lambda$21(skillMarket, mutableState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
            } else {
                mutableState = mutableState3;
            }
            composerStartRestartGroup.endReplaceGroup();
            MarketLoad marketLoad = marketLoad((Function0) objRememberedValue9, composerStartRestartGroup, 0);
            composerStartRestartGroup.endMovableGroup();
            composerStartRestartGroup.startMovableGroup(439075078, composerStartRestartGroup.joinKey(SkillMarketScreen$lambda$3(mutableState), marketEntrySkillMarketScreen$lambda$14));
            String display = marketEntrySkillMarketScreen$lambda$14 != null ? marketEntrySkillMarketScreen$lambda$14.getDisplay() : null;
            if (display == null) {
                display = StringResources_androidKt.stringResource(R.string.market_title, composerStartRestartGroup, 0);
            }
            MutableState mutableState7 = mutableState;
            PagePartsKt.SubPage(display, function0, null, null, ComposableLambdaKt.rememberComposableLambda(-391981943, true, new C16901(marketEntrySkillMarketScreen$lambda$14, mutableState5, skillMarket, mutableState4, mutableState7, marketLoad, mutableIntState, mutableState6, onImport, onBack), composerStartRestartGroup, 54), composerStartRestartGroup, CpioConstants.C_ISBLK, 12);
            composerStartRestartGroup.endMovableGroup();
            if (SkillMarketScreen$lambda$7(mutableState4)) {
                Object[] objArr4 = new Object[0];
                composerStartRestartGroup.startReplaceGroup(5004770);
                Object objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                    mutableState2 = mutableState7;
                    objRememberedValue10 = new Function0() { // from class: com.wangzan101.mika.skills.ui.SkillMarketScreenKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SkillMarketScreenKt.SkillMarketScreen$lambda$24$lambda$23(mutableState2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                } else {
                    mutableState2 = mutableState7;
                }
                composerStartRestartGroup.endReplaceGroup();
                MutableState mutableState8 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr4, (Saver) null, (String) null, (Function0) objRememberedValue10, composerStartRestartGroup, 3072, 6);
                composerStartRestartGroup.startReplaceGroup(5004770);
                boolean zChanged3 = composerStartRestartGroup.changed(mutableState4);
                Object objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                if (zChanged3 || objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.skills.ui.SkillMarketScreenKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SkillMarketScreenKt.SkillMarketScreen$lambda$28$lambda$27(mutableState4);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                }
                composerStartRestartGroup.endReplaceGroup();
                DialogKt.MikaDialog((Function0) objRememberedValue11, null, ComposableSingletons$SkillMarketScreenKt.INSTANCE.getLambda$1649167336$app_release(), ComposableLambdaKt.rememberComposableLambda(-1307036537, true, new AnonymousClass3(mutableState8), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(31726886, true, new AnonymousClass4(mutableState8, sharedPreferences, mutableState4, mutableState2), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(1370490309, true, new AnonymousClass5(mutableState4), composerStartRestartGroup, 54), null, composerStartRestartGroup, 224640, 66);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.skills.ui.SkillMarketScreenKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SkillMarketScreenKt.SkillMarketScreen$lambda$29(onBack, onImport, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String SkillMarketScreen$lambda$3(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState SkillMarketScreen$lambda$6$lambda$5() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    private static final boolean SkillMarketScreen$lambda$7(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SkillMarketScreen$lambda$8(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState SkillMarketScreen$lambda$10$lambda$9() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String SkillMarketScreen$lambda$11(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final MarketEntry SkillMarketScreen$lambda$14(MutableState<MarketEntry> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int SkillMarketScreen$lambda$17(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SkillMarketScreen$lambda$20$lambda$19(Function0 function0, MutableState mutableState) {
        if (SkillMarketScreen$lambda$14(mutableState) != null) {
            mutableState.setValue(null);
        } else {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List SkillMarketScreen$lambda$22$lambda$21(SkillMarket skillMarket, MutableState mutableState) {
        return skillMarket.list(SkillMarketScreen$lambda$3(mutableState));
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.skills.ui.SkillMarketScreenKt$SkillMarketScreen$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SkillMarketScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C16901 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $editing$delegate;
        final /* synthetic */ MarketEntry $entry;
        final /* synthetic */ MarketLoad<List<MarketEntry>> $index;
        final /* synthetic */ SkillMarket $market;
        final /* synthetic */ Function0<Unit> $onBack;
        final /* synthetic */ Function1<String, String> $onImport;
        final /* synthetic */ MutableState<String> $query$delegate;
        final /* synthetic */ MutableIntState $refresh$delegate;
        final /* synthetic */ MutableState<String> $repo$delegate;
        final /* synthetic */ MutableState<MarketEntry> $selected$delegate;

        /* JADX WARN: Multi-variable type inference failed */
        C16901(MarketEntry marketEntry, MutableState<String> mutableState, SkillMarket skillMarket, MutableState<Boolean> mutableState2, MutableState<String> mutableState3, MarketLoad<List<MarketEntry>> marketLoad, MutableIntState mutableIntState, MutableState<MarketEntry> mutableState4, Function1<? super String, String> function1, Function0<Unit> function0) {
            this.$entry = marketEntry;
            this.$query$delegate = mutableState;
            this.$market = skillMarket;
            this.$editing$delegate = mutableState2;
            this.$repo$delegate = mutableState3;
            this.$index = marketLoad;
            this.$refresh$delegate = mutableIntState;
            this.$selected$delegate = mutableState4;
            this.$onImport = function1;
            this.$onBack = function0;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.skills.ui.SkillMarketScreenKt$SkillMarketScreen$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: SkillMarketScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class C02671 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ MutableState<Boolean> $editing$delegate;
            final /* synthetic */ MarketEntry $entry;
            final /* synthetic */ MutableState<String> $repo$delegate;

            C02671(MarketEntry marketEntry, MutableState<Boolean> mutableState, MutableState<String> mutableState2) {
                this.$entry = marketEntry;
                this.$editing$delegate = mutableState;
                this.$repo$delegate = mutableState2;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
                SkillMarketScreenKt.SkillMarketScreen$lambda$8(mutableState, true);
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                Function0 function0;
                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-2128614890, i, -1, "com.wangzan101.mika.skills.ui.SkillMarketScreen.<anonymous>.<anonymous>.<anonymous> (SkillMarketScreen.kt:50)");
                }
                String strSkillMarketScreen$lambda$3 = SkillMarketScreenKt.SkillMarketScreen$lambda$3(this.$repo$delegate);
                composer.startReplaceGroup(-1194474361);
                if (this.$entry == null) {
                    composer.startReplaceGroup(5004770);
                    boolean zChanged = composer.changed(this.$editing$delegate);
                    final MutableState<Boolean> mutableState = this.$editing$delegate;
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.skills.ui.SkillMarketScreenKt$SkillMarketScreen$1$1$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SkillMarketScreenKt.C16901.C02671.invoke$lambda$1$lambda$0(mutableState);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue);
                    }
                    composer.endReplaceGroup();
                    function0 = (Function0) objRememberedValue;
                } else {
                    function0 = null;
                }
                composer.endReplaceGroup();
                final MarketEntry marketEntry = this.$entry;
                RowsKt.m9161ListRowkE2Emc(null, strSkillMarketScreen$lambda$3, null, true, 0L, null, null, null, 0L, function0, null, 0, null, ComposableLambdaKt.rememberComposableLambda(1026464341, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.skills.ui.SkillMarketScreenKt.SkillMarketScreen.1.1.2
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                        invoke(rowScope, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                        if ((i2 & 17) == 16 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1026464341, i2, -1, "com.wangzan101.mika.skills.ui.SkillMarketScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SkillMarketScreen.kt:51)");
                        }
                        if (marketEntry == null) {
                            RowsKt.RowChevron(composer2, 0);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), composer, 3078, 3072, 7668);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.skills.ui.SkillMarketScreenKt$SkillMarketScreen$1$3, reason: invalid class name */
        /* JADX INFO: compiled from: SkillMarketScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass3 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ MarketLoad<List<MarketEntry>> $index;
            final /* synthetic */ MutableState<String> $query$delegate;
            final /* synthetic */ MutableIntState $refresh$delegate;
            final /* synthetic */ MutableState<MarketEntry> $selected$delegate;

            AnonymousClass3(MarketLoad<List<MarketEntry>> marketLoad, MutableIntState mutableIntState, MutableState<String> mutableState, MutableState<MarketEntry> mutableState2) {
                this.$index = marketLoad;
                this.$refresh$delegate = mutableIntState;
                this.$query$delegate = mutableState;
                this.$selected$delegate = mutableState2;
            }

            /* JADX INFO: renamed from: com.wangzan101.mika.skills.ui.SkillMarketScreenKt$SkillMarketScreen$1$3$2, reason: invalid class name */
            /* JADX INFO: compiled from: SkillMarketScreen.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            static final class AnonymousClass2 implements Function3<List<? extends MarketEntry>, Composer, Integer, Unit> {
                final /* synthetic */ MutableState<String> $query$delegate;
                final /* synthetic */ MutableState<MarketEntry> $selected$delegate;

                AnonymousClass2(MutableState<String> mutableState, MutableState<MarketEntry> mutableState2) {
                    this.$query$delegate = mutableState;
                    this.$selected$delegate = mutableState2;
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(List<? extends MarketEntry> list, Composer composer, Integer num) {
                    invoke((List<MarketEntry>) list, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(List<MarketEntry> entries, Composer composer, int i) {
                    boolean z;
                    Composer composer2 = composer;
                    Intrinsics.checkNotNullParameter(entries, "entries");
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1856402313, i, -1, "com.wangzan101.mika.skills.ui.SkillMarketScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SkillMarketScreen.kt:59)");
                    }
                    MutableState<String> mutableState = this.$query$delegate;
                    ArrayList arrayList = new ArrayList();
                    Iterator<T> it = entries.iterator();
                    while (true) {
                        z = true;
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        MarketEntry marketEntry = (MarketEntry) next;
                        if (StringsKt.contains((CharSequence) marketEntry.getDisplay(), (CharSequence) StringsKt.trim((CharSequence) SkillMarketScreenKt.SkillMarketScreen$lambda$11(mutableState)).toString(), true) || StringsKt.contains((CharSequence) marketEntry.getDescription(), (CharSequence) StringsKt.trim((CharSequence) SkillMarketScreenKt.SkillMarketScreen$lambda$11(mutableState)).toString(), true) || StringsKt.contains((CharSequence) marketEntry.getName(), (CharSequence) StringsKt.trim((CharSequence) SkillMarketScreenKt.SkillMarketScreen$lambda$11(mutableState)).toString(), true)) {
                            arrayList.add(next);
                        }
                    }
                    ArrayList arrayList2 = arrayList;
                    composer2.startReplaceGroup(1591202989);
                    boolean z2 = false;
                    if (arrayList2.isEmpty()) {
                        PagePartsKt.EmptyNote(StringResources_androidKt.stringResource(R.string.not_found, composer2, 0), null, composer2, 0, 2);
                    }
                    composer.endReplaceGroup();
                    final MutableState<MarketEntry> mutableState2 = this.$selected$delegate;
                    int i2 = 0;
                    for (Object obj : arrayList2) {
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        final MarketEntry marketEntry2 = (MarketEntry) obj;
                        String display = marketEntry2.getDisplay();
                        String description = marketEntry2.getDescription();
                        boolean z3 = i2 == 0 ? z : z2;
                        composer2.startReplaceGroup(-1633490746);
                        boolean zChanged = composer2.changed(mutableState2) | composer2.changed(marketEntry2);
                        Object objRememberedValue = composer.rememberedValue();
                        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.skills.ui.SkillMarketScreenKt$SkillMarketScreen$1$3$2$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SkillMarketScreenKt.C16901.AnonymousClass3.AnonymousClass2.invoke$lambda$3$lambda$2$lambda$1(marketEntry2, mutableState2);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue);
                        }
                        composer.endReplaceGroup();
                        RowsKt.m9161ListRowkE2Emc(null, display, description, z3, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, ComposableSingletons$SkillMarketScreenKt.INSTANCE.getLambda$1137648567$app_release(), composer, 6, 3072, 7664);
                        composer2 = composer;
                        i2 = i3;
                        z = z;
                        mutableState2 = mutableState2;
                        z2 = z2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$3$lambda$2$lambda$1(MarketEntry marketEntry, MutableState mutableState) {
                    SkillMarketScreenKt.SkillMarketScreen$lambda$15(mutableState, marketEntry);
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(MutableIntState mutableIntState) {
                SkillMarketScreenKt.SkillMarketScreen$lambda$18(mutableIntState, SkillMarketScreenKt.SkillMarketScreen$lambda$17(mutableIntState) + 1);
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(3453979, i, -1, "com.wangzan101.mika.skills.ui.SkillMarketScreen.<anonymous>.<anonymous>.<anonymous> (SkillMarketScreen.kt:58)");
                }
                MarketLoad<List<MarketEntry>> marketLoad = this.$index;
                composer.startReplaceGroup(5004770);
                final MutableIntState mutableIntState = this.$refresh$delegate;
                Object objRememberedValue = composer.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.skills.ui.SkillMarketScreenKt$SkillMarketScreen$1$3$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SkillMarketScreenKt.C16901.AnonymousClass3.invoke$lambda$1$lambda$0(mutableIntState);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                SkillMarketScreenKt.MarketContent(marketLoad, (Function0) objRememberedValue, ComposableLambdaKt.rememberComposableLambda(1856402313, true, new AnonymousClass2(this.$query$delegate, this.$selected$delegate), composer, 54), composer, 432);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            SkillMarketScreenKt.SkillMarketScreen$lambda$12(mutableState, it);
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope SubPage, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(SubPage, "$this$SubPage");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-391981943, i, -1, "com.wangzan101.mika.skills.ui.SkillMarketScreen.<anonymous>.<anonymous> (SkillMarketScreen.kt:48)");
            }
            RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.market_source, composer, 0), null, composer, 0, 2);
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-2128614890, true, new C02671(this.$entry, this.$editing$delegate, this.$repo$delegate), composer, 54), composer, 48, 1);
            if (this.$entry == null) {
                composer.startReplaceGroup(482354169);
                RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.memory_skills, composer, 0), null, composer, 0, 2);
                String strSkillMarketScreen$lambda$11 = SkillMarketScreenKt.SkillMarketScreen$lambda$11(this.$query$delegate);
                composer.startReplaceGroup(5004770);
                boolean zChanged = composer.changed(this.$query$delegate);
                final MutableState<String> mutableState = this.$query$delegate;
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.skills.ui.SkillMarketScreenKt$SkillMarketScreen$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SkillMarketScreenKt.C16901.invoke$lambda$1$lambda$0(mutableState, (String) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                PagePartsKt.SearchField(strSkillMarketScreen$lambda$11, (Function1) objRememberedValue, StringResources_androidKt.stringResource(R.string.search, composer, 0), null, null, composer, 0, 24);
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(3453979, true, new AnonymousClass3(this.$index, this.$refresh$delegate, this.$query$delegate, this.$selected$delegate), composer, 54), composer, 48, 1);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(483216372);
                composer.startReplaceGroup(1849434622);
                Object objRememberedValue2 = composer.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = SnapshotIntStateKt.mutableIntStateOf(0);
                    composer.updateRememberedValue(objRememberedValue2);
                }
                MutableIntState mutableIntState = (MutableIntState) objRememberedValue2;
                composer.endReplaceGroup();
                composer.startMovableGroup(1262514882, Integer.valueOf(invoke$lambda$3(mutableIntState)));
                composer.startReplaceGroup(-1746271574);
                boolean zChangedInstance = composer.changedInstance(this.$market) | composer.changed(this.$entry);
                final SkillMarket skillMarket = this.$market;
                final MarketEntry marketEntry = this.$entry;
                final MutableState<String> mutableState2 = this.$repo$delegate;
                Object objRememberedValue3 = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.skills.ui.SkillMarketScreenKt$SkillMarketScreen$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SkillMarketScreenKt.C16901.invoke$lambda$6$lambda$5(skillMarket, marketEntry, mutableState2);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue3);
                }
                composer.endReplaceGroup();
                MarketLoad marketLoad = SkillMarketScreenKt.marketLoad((Function0) objRememberedValue3, composer, 0);
                composer.endMovableGroup();
                composer.startReplaceGroup(1849434622);
                Object objRememberedValue4 = composer.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composer.updateRememberedValue(objRememberedValue4);
                }
                composer.endReplaceGroup();
                RowsKt.GroupLabel(this.$entry.getDisplay(), null, composer, 0, 2);
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1254695950, true, new AnonymousClass4(marketLoad, this.$selected$delegate, this.$refresh$delegate, mutableIntState, this.$entry, (MutableState) objRememberedValue4, this.$onImport, this.$onBack), composer, 54), composer, 48, 1);
                PagePartsKt.EmptyNote(StringResources_androidKt.stringResource(R.string.skills_import_hint, composer, 0), null, composer, 0, 2);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int invoke$lambda$3(MutableIntState mutableIntState) {
            return mutableIntState.getIntValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String invoke$lambda$6$lambda$5(SkillMarket skillMarket, MarketEntry marketEntry, MutableState mutableState) {
            return skillMarket.preview(SkillMarketScreenKt.SkillMarketScreen$lambda$3(mutableState), marketEntry);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String invoke$lambda$8(MutableState<String> mutableState) {
            return mutableState.getValue();
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.skills.ui.SkillMarketScreenKt$SkillMarketScreen$1$4, reason: invalid class name */
        /* JADX INFO: compiled from: SkillMarketScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass4 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ MarketEntry $entry;
            final /* synthetic */ Function0<Unit> $onBack;
            final /* synthetic */ Function1<String, String> $onImport;
            final /* synthetic */ MarketLoad<String> $preview;
            final /* synthetic */ MutableState<String> $problem$delegate;
            final /* synthetic */ MutableIntState $refresh$delegate;
            final /* synthetic */ MutableIntState $retry$delegate;
            final /* synthetic */ MutableState<MarketEntry> $selected$delegate;

            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass4(MarketLoad<String> marketLoad, MutableState<MarketEntry> mutableState, MutableIntState mutableIntState, MutableIntState mutableIntState2, MarketEntry marketEntry, MutableState<String> mutableState2, Function1<? super String, String> function1, Function0<Unit> function0) {
                this.$preview = marketLoad;
                this.$selected$delegate = mutableState;
                this.$refresh$delegate = mutableIntState;
                this.$retry$delegate = mutableIntState2;
                this.$entry = marketEntry;
                this.$problem$delegate = mutableState2;
                this.$onImport = function1;
                this.$onBack = function0;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1254695950, i, -1, "com.wangzan101.mika.skills.ui.SkillMarketScreen.<anonymous>.<anonymous>.<anonymous> (SkillMarketScreen.kt:73)");
                }
                MarketLoad<String> marketLoad = this.$preview;
                composer.startReplaceGroup(-1224400529);
                boolean zChanged = composer.changed(this.$preview) | composer.changed(this.$selected$delegate);
                final MarketLoad<String> marketLoad2 = this.$preview;
                final MutableState<MarketEntry> mutableState = this.$selected$delegate;
                final MutableIntState mutableIntState = this.$refresh$delegate;
                final MutableIntState mutableIntState2 = this.$retry$delegate;
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.skills.ui.SkillMarketScreenKt$SkillMarketScreen$1$4$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SkillMarketScreenKt.C16901.AnonymousClass4.invoke$lambda$1$lambda$0(marketLoad2, mutableState, mutableIntState, mutableIntState2);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                SkillMarketScreenKt.MarketContent(marketLoad, (Function0) objRememberedValue, ComposableLambdaKt.rememberComposableLambda(2079596243, true, new AnonymousClass2(this.$entry, this.$problem$delegate, this.$onImport, this.$onBack), composer, 54), composer, 384);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }

            /* JADX INFO: renamed from: com.wangzan101.mika.skills.ui.SkillMarketScreenKt$SkillMarketScreen$1$4$2, reason: invalid class name */
            /* JADX INFO: compiled from: SkillMarketScreen.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            static final class AnonymousClass2 implements Function3<String, Composer, Integer, Unit> {
                final /* synthetic */ MarketEntry $entry;
                final /* synthetic */ Function0<Unit> $onBack;
                final /* synthetic */ Function1<String, String> $onImport;
                final /* synthetic */ MutableState<String> $problem$delegate;

                /* JADX WARN: Multi-variable type inference failed */
                AnonymousClass2(MarketEntry marketEntry, MutableState<String> mutableState, Function1<? super String, String> function1, Function0<Unit> function0) {
                    this.$entry = marketEntry;
                    this.$problem$delegate = mutableState;
                    this.$onImport = function1;
                    this.$onBack = function0;
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(String str, Composer composer, Integer num) {
                    invoke(str, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final boolean invoke$lambda$3$lambda$2$lambda$1(String it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return !StringsKt.isBlank(it);
                }

                /* JADX INFO: renamed from: com.wangzan101.mika.skills.ui.SkillMarketScreenKt$SkillMarketScreen$1$4$2$3, reason: invalid class name */
                /* JADX INFO: compiled from: SkillMarketScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass3 implements Function2<Composer, Integer, Unit> {
                    final /* synthetic */ Function0<Unit> $onBack;
                    final /* synthetic */ Function1<String, String> $onImport;
                    final /* synthetic */ MutableState<String> $problem$delegate;
                    final /* synthetic */ String $text;

                    /* JADX WARN: Multi-variable type inference failed */
                    AnonymousClass3(Function1<? super String, String> function1, String str, Function0<Unit> function0, MutableState<String> mutableState) {
                        this.$onImport = function1;
                        this.$text = str;
                        this.$onBack = function0;
                        this.$problem$delegate = mutableState;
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
                            ComposerKt.traceEventStart(558657442, i, -1, "com.wangzan101.mika.skills.ui.SkillMarketScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SkillMarketScreen.kt:89)");
                        }
                        String strStringResource = StringResources_androidKt.stringResource(R.string.market_add, composer, 0);
                        composer.startReplaceGroup(-1224400529);
                        boolean zChanged = composer.changed(this.$onImport) | composer.changed(this.$text) | composer.changed(this.$onBack);
                        final Function1<String, String> function1 = this.$onImport;
                        final String str = this.$text;
                        final Function0<Unit> function0 = this.$onBack;
                        final MutableState<String> mutableState = this.$problem$delegate;
                        Object objRememberedValue = composer.rememberedValue();
                        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.skills.ui.SkillMarketScreenKt$SkillMarketScreen$1$4$2$3$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SkillMarketScreenKt.C16901.AnonymousClass4.AnonymousClass2.AnonymousClass3.invoke$lambda$1$lambda$0(function1, str, function0, mutableState);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue);
                        }
                        composer.endReplaceGroup();
                        ControlsKt.MikaButton(strStringResource, (Function0) objRememberedValue, null, null, null, false, composer, 0, 60);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(Function1 function1, String str, Function0 function0, MutableState mutableState) {
                        C16901.invoke$lambda$9(mutableState, (String) function1.invoke(str));
                        if (C16901.invoke$lambda$8(mutableState) == null) {
                            function0.invoke();
                        }
                        return Unit.INSTANCE;
                    }
                }

                public final void invoke(String text, Composer composer, int i) {
                    char c;
                    float fM6302constructorimpl;
                    Intrinsics.checkNotNullParameter(text, "text");
                    int i2 = (i & 6) == 0 ? i | (composer.changed(text) ? 4 : 2) : i;
                    if ((i2 & 19) == 18 && composer.getSkipping()) {
                        composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(2079596243, i2, -1, "com.wangzan101.mika.skills.ui.SkillMarketScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SkillMarketScreen.kt:76)");
                    }
                    composer.startReplaceGroup(5004770);
                    boolean z = (i2 & 14) == 4;
                    String strRememberedValue = composer.rememberedValue();
                    if (z || strRememberedValue == Composer.INSTANCE.getEmpty()) {
                        strRememberedValue = FrontMatter.INSTANCE.parse(text).getSecond();
                        composer.updateRememberedValue(strRememberedValue);
                    }
                    String str = (String) strRememberedValue;
                    composer.endReplaceGroup();
                    Modifier modifierM683padding3ABfNKs = PaddingKt.m683padding3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(16));
                    MarketEntry marketEntry = this.$entry;
                    ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
                    ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                    CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM683padding3ABfNKs);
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
                    TextKt.m2375Text4IGK_g(marketEntry.getDescription(), (Modifier) null, MikaTheme.INSTANCE.getColors(composer, 6).getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer, 0, 1572864, 65530);
                    Composer composer2 = composer;
                    composer2.startReplaceGroup(2131092577);
                    Sequence<String> sequenceLineSequence = StringsKt.lineSequence(str);
                    composer2.startReplaceGroup(1849434622);
                    Object objRememberedValue = composer.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function1() { // from class: com.wangzan101.mika.skills.ui.SkillMarketScreenKt$SkillMarketScreen$1$4$2$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Boolean.valueOf(SkillMarketScreenKt.C16901.AnonymousClass4.AnonymousClass2.invoke$lambda$3$lambda$2$lambda$1((String) obj));
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue);
                    }
                    composer.endReplaceGroup();
                    for (String strDrop : SequencesKt.filter(sequenceLineSequence, (Function1) objRememberedValue)) {
                        boolean zStartsWith$default = StringsKt.startsWith$default(strDrop, "## ", false, 2, (Object) null);
                        if (zStartsWith$default) {
                            strDrop = StringsKt.drop(strDrop, 3);
                        }
                        Modifier.Companion companion = Modifier.INSTANCE;
                        if (zStartsWith$default) {
                            fM6302constructorimpl = Dp.m6302constructorimpl(12);
                            c = 4;
                        } else {
                            c = 4;
                            fM6302constructorimpl = Dp.m6302constructorimpl(4);
                        }
                        TextKt.m2375Text4IGK_g(strDrop, PaddingKt.m687paddingqDBjuR0$default(companion, 0.0f, fM6302constructorimpl, 0.0f, 0.0f, 13, null), MikaTheme.INSTANCE.getColors(composer2, 6).getInk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, zStartsWith$default ? MikaType.INSTANCE.getBodyStrong() : MikaType.INSTANCE.getBody(), composer, 0, 0, 65528);
                        composer2 = composer;
                    }
                    composer.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    String strInvoke$lambda$8 = C16901.invoke$lambda$8(this.$problem$delegate);
                    composer.startReplaceGroup(1332226120);
                    if (strInvoke$lambda$8 != null) {
                        PagePartsKt.EmptyNote(strInvoke$lambda$8, null, composer, 0, 2);
                        Unit unit = Unit.INSTANCE;
                    }
                    composer.endReplaceGroup();
                    PagePartsKt.RowActions(null, ComposableLambdaKt.rememberComposableLambda(558657442, true, new AnonymousClass3(this.$onImport, text, this.$onBack, this.$problem$delegate), composer, 54), composer, 48, 1);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(MarketLoad marketLoad, MutableState mutableState, MutableIntState mutableIntState, MutableIntState mutableIntState2) {
                Integer error = marketLoad.getError();
                int i = R.string.market_invalid;
                if (error != null && error.intValue() == i) {
                    SkillMarketScreenKt.SkillMarketScreen$lambda$15(mutableState, null);
                    SkillMarketScreenKt.SkillMarketScreen$lambda$18(mutableIntState, SkillMarketScreenKt.SkillMarketScreen$lambda$17(mutableIntState) + 1);
                } else {
                    C16901.invoke$lambda$4(mutableIntState2, C16901.invoke$lambda$3(mutableIntState2) + 1);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$4(MutableIntState mutableIntState, int i) {
            mutableIntState.setIntValue(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$9(MutableState<String> mutableState, String str) {
            mutableState.setValue(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState SkillMarketScreen$lambda$24$lambda$23(MutableState mutableState) {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(SkillMarketScreen$lambda$3(mutableState), null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String SkillMarketScreen$lambda$25(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.skills.ui.SkillMarketScreenKt$SkillMarketScreen$3, reason: invalid class name */
    /* JADX INFO: compiled from: SkillMarketScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass3 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $value$delegate;

        AnonymousClass3(MutableState<String> mutableState) {
            this.$value$delegate = mutableState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            SkillMarketScreenKt.SkillMarketScreen$lambda$26(mutableState, it);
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
                ComposerKt.traceEventStart(-1307036537, i, -1, "com.wangzan101.mika.skills.ui.SkillMarketScreen.<anonymous> (SkillMarketScreen.kt:103)");
            }
            String strSkillMarketScreen$lambda$25 = SkillMarketScreenKt.SkillMarketScreen$lambda$25(this.$value$delegate);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            composer.startReplaceGroup(5004770);
            boolean zChanged = composer.changed(this.$value$delegate);
            final MutableState<String> mutableState = this.$value$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.skills.ui.SkillMarketScreenKt$SkillMarketScreen$3$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SkillMarketScreenKt.AnonymousClass3.invoke$lambda$1$lambda$0(mutableState, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            TextFieldsKt.MikaTextField(strSkillMarketScreen$lambda$25, (Function1<? super String, Unit>) objRememberedValue, modifierFillMaxWidth$default, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$SkillMarketScreenKt.INSTANCE.m8824getLambda$1579259459$app_release(), (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$SkillMarketScreenKt.INSTANCE.getLambda$1447037758$app_release(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, composer, 14156160, 12582912, 917304);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SkillMarketScreen$lambda$28$lambda$27(MutableState mutableState) {
        SkillMarketScreen$lambda$8(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.skills.ui.SkillMarketScreenKt$SkillMarketScreen$4, reason: invalid class name */
    /* JADX INFO: compiled from: SkillMarketScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass4 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $editing$delegate;
        final /* synthetic */ SharedPreferences $prefs;
        final /* synthetic */ MutableState<String> $repo$delegate;
        final /* synthetic */ MutableState<String> $value$delegate;

        AnonymousClass4(MutableState<String> mutableState, SharedPreferences sharedPreferences, MutableState<Boolean> mutableState2, MutableState<String> mutableState3) {
            this.$value$delegate = mutableState;
            this.$prefs = sharedPreferences;
            this.$editing$delegate = mutableState2;
            this.$repo$delegate = mutableState3;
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
                ComposerKt.traceEventStart(31726886, i, -1, "com.wangzan101.mika.skills.ui.SkillMarketScreen.<anonymous> (SkillMarketScreen.kt:105)");
            }
            composer.startReplaceGroup(-1224400529);
            boolean zChanged = composer.changed(this.$value$delegate) | composer.changedInstance(this.$prefs) | composer.changed(this.$editing$delegate);
            final SharedPreferences sharedPreferences = this.$prefs;
            final MutableState<String> mutableState = this.$value$delegate;
            final MutableState<String> mutableState2 = this.$repo$delegate;
            final MutableState<Boolean> mutableState3 = this.$editing$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.skills.ui.SkillMarketScreenKt$SkillMarketScreen$4$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SkillMarketScreenKt.AnonymousClass4.invoke$lambda$1$lambda$0(sharedPreferences, mutableState, mutableState2, mutableState3);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, SkillMarket.INSTANCE.validRepo(StringsKt.trim((CharSequence) SkillMarketScreenKt.SkillMarketScreen$lambda$25(this.$value$delegate)).toString()), null, null, null, null, null, null, ComposableSingletons$SkillMarketScreenKt.INSTANCE.m8823getLambda$1520435255$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, 506);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(SharedPreferences sharedPreferences, MutableState mutableState, MutableState mutableState2, MutableState mutableState3) {
            SkillMarketScreenKt.SkillMarketScreen$lambda$4(mutableState2, StringsKt.trim((CharSequence) SkillMarketScreenKt.SkillMarketScreen$lambda$25(mutableState)).toString());
            sharedPreferences.edit().putString("repo", SkillMarketScreenKt.SkillMarketScreen$lambda$3(mutableState2)).apply();
            SkillMarketScreenKt.SkillMarketScreen$lambda$8(mutableState3, false);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.skills.ui.SkillMarketScreenKt$SkillMarketScreen$5, reason: invalid class name */
    /* JADX INFO: compiled from: SkillMarketScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass5 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $editing$delegate;

        AnonymousClass5(MutableState<Boolean> mutableState) {
            this.$editing$delegate = mutableState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
            SkillMarketScreenKt.SkillMarketScreen$lambda$8(mutableState, false);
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
                ComposerKt.traceEventStart(1370490309, i, -1, "com.wangzan101.mika.skills.ui.SkillMarketScreen.<anonymous> (SkillMarketScreen.kt:110)");
            }
            composer.startReplaceGroup(5004770);
            boolean zChanged = composer.changed(this.$editing$delegate);
            final MutableState<Boolean> mutableState = this.$editing$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.skills.ui.SkillMarketScreenKt$SkillMarketScreen$5$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SkillMarketScreenKt.AnonymousClass5.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$SkillMarketScreenKt.INSTANCE.m8825getLambda$181671832$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> MarketLoad<T> marketLoad(Function0<? extends T> function0, Composer composer, int i) {
        composer.startReplaceGroup(1402250162);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1402250162, i, -1, "com.wangzan101.mika.skills.ui.marketLoad (SkillMarketScreen.kt:118)");
        }
        MarketLoad marketLoad = new MarketLoad(null, null, 3, null);
        composer.startReplaceGroup(5004770);
        boolean z = (((i & 14) ^ 6) > 4 && composer.changed(function0)) || (i & 6) == 4;
        SkillMarketScreenKt$marketLoad$1$1 skillMarketScreenKt$marketLoad$1$1RememberedValue = composer.rememberedValue();
        if (z || skillMarketScreenKt$marketLoad$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
            skillMarketScreenKt$marketLoad$1$1RememberedValue = new SkillMarketScreenKt$marketLoad$1$1(function0, null);
            composer.updateRememberedValue(skillMarketScreenKt$marketLoad$1$1RememberedValue);
        }
        composer.endReplaceGroup();
        MarketLoad<T> marketLoad2 = (MarketLoad) SnapshotStateKt.produceState(marketLoad, (Function2) skillMarketScreenKt$marketLoad$1$1RememberedValue, composer, 0).getValue();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return marketLoad2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> void MarketContent(final MarketLoad<T> marketLoad, final Function0<Unit> function0, final Function3<? super T, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-192083155);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerStartRestartGroup.changed(marketLoad) : composerStartRestartGroup.changedInstance(marketLoad) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function3) ? 256 : 128;
        }
        if ((i2 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-192083155, i2, -1, "com.wangzan101.mika.skills.ui.MarketContent (SkillMarketScreen.kt:131)");
            }
            if (marketLoad.getError() != null) {
                composerStartRestartGroup.startReplaceGroup(-1452670325);
                PagePartsKt.EmptyNote(StringResources_androidKt.stringResource(marketLoad.getError().intValue(), composerStartRestartGroup, 0), null, composerStartRestartGroup, 0, 2);
                PagePartsKt.RowActions(null, ComposableLambdaKt.rememberComposableLambda(1767702518, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.skills.ui.SkillMarketScreenKt.MarketContent.1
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
                            ComposerKt.traceEventStart(1767702518, i3, -1, "com.wangzan101.mika.skills.ui.MarketContent.<anonymous> (SkillMarketScreen.kt:135)");
                        }
                        ControlsKt.MikaButton(StringResources_androidKt.stringResource(R.string.retry, composer2, 0), function0, null, null, null, false, composer2, 0, 60);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                composerStartRestartGroup.endReplaceGroup();
            } else if (marketLoad.getValue() != null) {
                composerStartRestartGroup.startReplaceGroup(91692288);
                function3.invoke(marketLoad.getValue(), composerStartRestartGroup, Integer.valueOf((i2 >> 3) & 112));
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(91693464);
                PagePartsKt.EmptyNote(StringResources_androidKt.stringResource(R.string.loading, composerStartRestartGroup, 0), null, composerStartRestartGroup, 0, 2);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.skills.ui.SkillMarketScreenKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SkillMarketScreenKt.MarketContent$lambda$31(marketLoad, function0, function3, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SkillMarketScreen$lambda$4(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SkillMarketScreen$lambda$12(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SkillMarketScreen$lambda$15(MutableState<MarketEntry> mutableState, MarketEntry marketEntry) {
        mutableState.setValue(marketEntry);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SkillMarketScreen$lambda$18(MutableIntState mutableIntState, int i) {
        mutableIntState.setIntValue(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SkillMarketScreen$lambda$26(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }
}

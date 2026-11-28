package com.wangzan101.mika.settings.ui;

import android.content.Context;
import android.content.res.Configuration;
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
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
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
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.profileinstaller.ProfileVerifier;
import com.wangzan101.mika.MikaApp;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.device.access.AppAccessState;
import com.wangzan101.mika.core.device.access.AppCategory;
import com.wangzan101.mika.core.device.access.AppClassification;
import com.wangzan101.mika.settings.AppAccessStore;
import com.wangzan101.mika.task.ui.TaskReportViewModel;
import com.wangzan101.mika.ui.components.DialogKt;
import com.wangzan101.mika.ui.components.PageKt;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: AppAccessScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0003¢\u0006\u0002\u0010\u0003\u001a\u0010\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0006H\u0000\u001a%\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n2\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0007¢\u0006\u0002\u0010\r¨\u0006\u000e²\u0006\n\u0010\u000f\u001a\u00020\u0010X\u008a\u0084\u0002²\u0006\u001c\u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00130\u0012X\u008a\u008e\u0002²\u0006\n\u0010\u0014\u001a\u00020\u0001X\u008a\u008e\u0002²\u0006\n\u0010\u0015\u001a\u00020\fX\u008a\u008e\u0002²\u0006\f\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u008a\u008e\u0002²\u0006\n\u0010\u0018\u001a\u00020\fX\u008a\u008e\u0002²\u0006\n\u0010\u0019\u001a\u00020\fX\u008a\u008e\u0002²\u0006\f\u0010\u001a\u001a\u0004\u0018\u00010\u0001X\u008a\u008e\u0002"}, d2 = {TerminalActivity.EXTRA_TITLE, "", "Lcom/wangzan101/mika/core/device/access/AppCategory;", "(Lcom/wangzan101/mika/core/device/access/AppCategory;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "classifierLanguage", "locale", "Ljava/util/Locale;", "AppAccessScreen", "", "onBack", "Lkotlin/Function0;", "classifyApps", "", "(Lkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/Composer;II)V", "app_release", "state", "Lcom/wangzan101/mika/core/device/access/AppAccessState;", "apps", "", "Lkotlin/Pair;", "search", "busy", "failure", "Lcom/wangzan101/mika/settings/ui/Failure;", "confirmingClassify", "recommending", "editing"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AppAccessScreenKt {

    /* JADX INFO: compiled from: AppAccessScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AppCategory.values().length];
            try {
                iArr[AppCategory.Finance.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AppCategory.Social.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AppCategory.Game.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AppCategory.Shopping.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AppCategory.Productivity.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AppCategory.Media.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[AppCategory.Other.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[AppCategory.Unknown.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppAccessScreen$lambda$38(Function0 function0, boolean z, int i, int i2, Composer composer, int i3) {
        AppAccessScreen(function0, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ AppAccessState access$AppAccessScreen$lambda$0(State state) {
        return AppAccessScreen$lambda$0(state);
    }

    public static final /* synthetic */ Failure access$AppAccessScreen$lambda$11(MutableState mutableState) {
        return AppAccessScreen$lambda$11(mutableState);
    }

    public static final /* synthetic */ List access$AppAccessScreen$lambda$2(MutableState mutableState) {
        return AppAccessScreen$lambda$2(mutableState);
    }

    public static final /* synthetic */ String access$AppAccessScreen$lambda$5(MutableState mutableState) {
        return AppAccessScreen$lambda$5(mutableState);
    }

    public static final /* synthetic */ boolean access$AppAccessScreen$lambda$8(MutableState mutableState) {
        return AppAccessScreen$lambda$8(mutableState);
    }

    public static final /* synthetic */ String access$title(AppCategory appCategory, Composer composer, int i) {
        return title(appCategory, composer, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String title(AppCategory appCategory, Composer composer, int i) {
        int i2;
        composer.startReplaceGroup(-1699675845);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1699675845, i, -1, "com.wangzan101.mika.settings.ui.title (AppAccessScreen.kt:32)");
        }
        switch (WhenMappings.$EnumSwitchMapping$0[appCategory.ordinal()]) {
            case 1:
                i2 = R.string.appaccess_category_finance;
                break;
            case 2:
                i2 = R.string.appaccess_category_social;
                break;
            case 3:
                i2 = R.string.appaccess_category_game;
                break;
            case 4:
                i2 = R.string.appaccess_category_shopping;
                break;
            case 5:
                i2 = R.string.appaccess_category_productivity;
                break;
            case 6:
                i2 = R.string.appaccess_category_media;
                break;
            case 7:
                i2 = R.string.appaccess_category_other;
                break;
            case 8:
                i2 = R.string.appaccess_category_unknown;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        String strStringResource = StringResources_androidKt.stringResource(i2, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return strStringResource;
    }

    public static final String classifierLanguage(Locale locale) {
        Intrinsics.checkNotNullParameter(locale, "locale");
        if (Intrinsics.areEqual(locale.getScript(), "Hant") || SetsKt.setOf((Object[]) new String[]{"TW", "HK", "MO"}).contains(locale.getCountry())) {
            return "Traditional Chinese";
        }
        if (Intrinsics.areEqual(locale.getLanguage(), "zh")) {
            return "Simplified Chinese";
        }
        String displayLanguage = locale.getDisplayLanguage(Locale.ENGLISH);
        Intrinsics.checkNotNullExpressionValue(displayLanguage, "getDisplayLanguage(...)");
        return displayLanguage;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:104:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:105:0x040a  */
    /* JADX WARN: Code duplicated, block: B:109:0x044f  */
    /* JADX WARN: Code duplicated, block: B:113:0x045a  */
    /* JADX WARN: Code duplicated, block: B:117:0x0253 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x005b  */
    /* JADX WARN: Code duplicated, block: B:32:0x005e  */
    /* JADX WARN: Code duplicated, block: B:33:0x0061  */
    /* JADX WARN: Code duplicated, block: B:36:0x0069  */
    /* JADX WARN: Code duplicated, block: B:39:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:42:0x010e  */
    /* JADX WARN: Code duplicated, block: B:45:0x012e  */
    /* JADX WARN: Code duplicated, block: B:48:0x014d  */
    /* JADX WARN: Code duplicated, block: B:51:0x016e  */
    /* JADX WARN: Code duplicated, block: B:54:0x018a  */
    /* JADX WARN: Code duplicated, block: B:57:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:60:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:63:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:65:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:69:0x0216  */
    /* JADX WARN: Code duplicated, block: B:71:0x0238  */
    /* JADX WARN: Code duplicated, block: B:72:0x023d  */
    /* JADX WARN: Code duplicated, block: B:75:0x0242  */
    /* JADX WARN: Code duplicated, block: B:81:0x026f  */
    /* JADX WARN: Code duplicated, block: B:83:0x0277  */
    /* JADX WARN: Code duplicated, block: B:86:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:88:0x0301  */
    /* JADX WARN: Code duplicated, block: B:89:0x030c  */
    /* JADX WARN: Code duplicated, block: B:91:0x036a  */
    /* JADX WARN: Code duplicated, block: B:94:0x0382  */
    /* JADX WARN: Code duplicated, block: B:96:0x0391  */
    /* JADX WARN: Code duplicated, block: B:98:0x03e4  */
    public static final void AppAccessScreen(final Function0<Unit> onBack, boolean z, Composer composer, final int i, final int i2) {
        int i3;
        final boolean z2;
        boolean z3;
        MikaApp mikaApp;
        final AppAccessStore appAccess;
        State stateCollectAsState;
        Object objRememberedValue;
        CoroutineScope coroutineScope;
        String strClassifierLanguage;
        Object objRememberedValue2;
        MutableState mutableState;
        Object objRememberedValue3;
        Object objRememberedValue4;
        MutableState mutableState2;
        Object objRememberedValue5;
        MutableState mutableState3;
        Object objRememberedValue6;
        MutableState mutableState4;
        Object objRememberedValue7;
        final MutableState mutableState5;
        Object objRememberedValue8;
        MutableState mutableState6;
        boolean zChangedInstance;
        Object objRememberedValue9;
        Iterator it;
        ArrayList arrayList;
        boolean zChangedInstance2;
        AppAccessScreenKt$AppAccessScreen$2$1 appAccessScreenKt$AppAccessScreen$2$1RememberedValue;
        Composer composer2;
        int i4;
        boolean z4;
        int i5;
        MutableState mutableState7;
        String strAppAccessScreen$lambda$20;
        Object objRememberedValue10;
        final MutableState mutableState8;
        Object objRememberedValue11;
        Object objRememberedValue12;
        final MutableState mutableState9;
        AppClassification appClassification;
        AppCategory category;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1216760052);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(onBack) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 == 0) {
            if ((i & 48) == 0) {
                z2 = z;
                i3 |= composerStartRestartGroup.changed(z2) ? 32 : 16;
            }
            if ((i3 & 19) == 18 || !composerStartRestartGroup.getSkipping()) {
                if (i6 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1216760052, i3, -1, "com.wangzan101.mika.settings.ui.AppAccessScreen (AppAccessScreen.kt:59)");
                }
                ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume = composerStartRestartGroup.consume(localContext);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Context applicationContext = ((Context) objConsume).getApplicationContext();
                Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
                mikaApp = (MikaApp) applicationContext;
                appAccess = mikaApp.getAppAccess();
                stateCollectAsState = SnapshotStateKt.collectAsState(appAccess.getState(), null, composerStartRestartGroup, 0, 1);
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
                ProvidableCompositionLocal<Configuration> localConfiguration = AndroidCompositionLocals_androidKt.getLocalConfiguration();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume2 = composerStartRestartGroup.consume(localConfiguration);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Locale locale = ((Configuration) objConsume2).getLocales().get(0);
                Intrinsics.checkNotNullExpressionValue(locale, "get(...)");
                strClassifierLanguage = classifierLanguage(locale);
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                mutableState = (MutableState) objRememberedValue2;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                MutableState mutableState10 = (MutableState) objRememberedValue3;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                mutableState2 = (MutableState) objRememberedValue4;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                mutableState3 = (MutableState) objRememberedValue5;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                mutableState4 = (MutableState) objRememberedValue6;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                }
                mutableState5 = (MutableState) objRememberedValue7;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                }
                mutableState6 = (MutableState) objRememberedValue8;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChangedInstance = composerStartRestartGroup.changedInstance(appAccess);
                objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue9 = new Function1() { // from class: com.wangzan101.mika.settings.ui.AppAccessScreenKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return AppAccessScreenKt.AppAccessScreen$lambda$24$lambda$23(appAccess, (DisposableEffectScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.DisposableEffect(appAccess, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue9, composerStartRestartGroup, 0);
                List<Pair<String, String>> listAppAccessScreen$lambda$2 = AppAccessScreen$lambda$2(mutableState);
                ArrayList arrayList2 = new ArrayList();
                it = listAppAccessScreen$lambda$2.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    String str = (String) ((Pair) next).component1();
                    Iterator it2 = it;
                    appClassification = AppAccessScreen$lambda$0(stateCollectAsState).getClassifications().get(str);
                    if (appClassification != null) {
                        category = appClassification.getCategory();
                    } else {
                        category = null;
                    }
                    if (category != AppCategory.Finance && !AppAccessScreen$lambda$0(stateCollectAsState).getBlocked().contains(str)) {
                        arrayList2.add(next);
                    }
                    it = it2;
                }
                arrayList = arrayList2;
                Unit unit = Unit.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(-1746271574);
                zChangedInstance2 = composerStartRestartGroup.changedInstance(mikaApp);
                appAccessScreenKt$AppAccessScreen$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance2 || appAccessScreenKt$AppAccessScreen$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    appAccessScreenKt$AppAccessScreen$2$1RememberedValue = new AppAccessScreenKt$AppAccessScreen$2$1(mikaApp, mutableState, mutableState3, null);
                    composerStartRestartGroup.updateRememberedValue(appAccessScreenKt$AppAccessScreen$2$1RememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) appAccessScreenKt$AppAccessScreen$2$1RememberedValue, composerStartRestartGroup, 6);
                PageKt.PageScaffold(StringResources_androidKt.stringResource(R.string.appaccess_title, composerStartRestartGroup, 0), onBack, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1650152539, true, new AnonymousClass3(appAccess, stateCollectAsState, z3, coroutineScope, mikaApp, strClassifierLanguage, mutableState3, mutableState10, mutableState2, mutableState, mutableState4, mutableState5, arrayList, mutableState6), composerStartRestartGroup, 54), composerStartRestartGroup, ((i3 << 3) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                composerStartRestartGroup.startReplaceGroup(-1075096559);
                if (AppAccessScreen$lambda$14(mutableState4)) {
                    i4 = 5004770;
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                        mutableState9 = mutableState4;
                        objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.settings.ui.AppAccessScreenKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return AppAccessScreenKt.AppAccessScreen$lambda$32$lambda$31(mutableState9);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                    } else {
                        mutableState9 = mutableState4;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    Function2<Composer, Integer, Unit> function2M8447getLambda$1078778168$app_release = ComposableSingletons$AppAccessScreenKt.INSTANCE.m8447getLambda$1078778168$app_release();
                    Function2<Composer, Integer, Unit> lambda$1406285543$app_release = ComposableSingletons$AppAccessScreenKt.INSTANCE.getLambda$1406285543$app_release();
                    AnonymousClass5 anonymousClass5 = new AnonymousClass5(coroutineScope, mikaApp, z3, appAccess, strClassifierLanguage, mutableState9, mutableState2, mutableState3, mutableState);
                    i5 = 54;
                    z4 = true;
                    composer2 = composerStartRestartGroup;
                    DialogKt.MikaDialog((Function0) objRememberedValue12, null, function2M8447getLambda$1078778168$app_release, lambda$1406285543$app_release, ComposableLambdaKt.rememberComposableLambda(-403618042, true, anonymousClass5, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(2081445669, true, new AnonymousClass6(mutableState9), composerStartRestartGroup, 54), null, composer2, 224646, 66);
                } else {
                    composer2 = composerStartRestartGroup;
                    i4 = 5004770;
                    z4 = true;
                    i5 = 54;
                }
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(-1075075835);
                if (AppAccessScreen$lambda$17(mutableState5)) {
                    composer2.startReplaceGroup(i4);
                    objRememberedValue11 = composer2.rememberedValue();
                    if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.settings.ui.AppAccessScreenKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return AppAccessScreenKt.AppAccessScreen$lambda$34$lambda$33(mutableState5);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue11);
                    }
                    composer2.endReplaceGroup();
                    mutableState7 = mutableState3;
                    DialogKt.MikaDialog((Function0) objRememberedValue11, null, ComposableSingletons$AppAccessScreenKt.INSTANCE.getLambda$176601201$app_release(), ComposableLambdaKt.rememberComposableLambda(321010896, z4, new AnonymousClass8(arrayList, appAccess, mutableState7), composer2, i5), ComposableLambdaKt.rememberComposableLambda(465420591, z4, new AnonymousClass9(appAccess, arrayList, mutableState7, mutableState5), composer2, i5), ComposableLambdaKt.rememberComposableLambda(609830286, z4, new AnonymousClass10(mutableState5), composer2, i5), null, composer2, 224646, 66);
                } else {
                    mutableState7 = mutableState3;
                }
                composer2.endReplaceGroup();
                strAppAccessScreen$lambda$20 = AppAccessScreen$lambda$20(mutableState6);
                if (strAppAccessScreen$lambda$20 != null) {
                    composer2.startReplaceGroup(i4);
                    objRememberedValue10 = composer2.rememberedValue();
                    if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                        mutableState8 = mutableState6;
                        objRememberedValue10 = new Function0() { // from class: com.wangzan101.mika.settings.ui.AppAccessScreenKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return AppAccessScreenKt.AppAccessScreen$lambda$37$lambda$36$lambda$35(mutableState8);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue10);
                    } else {
                        mutableState8 = mutableState6;
                    }
                    composer2.endReplaceGroup();
                    DialogKt.MikaDialog((Function0) objRememberedValue10, null, ComposableSingletons$AppAccessScreenKt.INSTANCE.getLambda$565560371$app_release(), ComposableLambdaKt.rememberComposableLambda(829257396, z4, new AppAccessScreenKt$AppAccessScreen$11$2(appAccess, strAppAccessScreen$lambda$20, mutableState7, mutableState8), composer2, i5), ComposableLambdaKt.rememberComposableLambda(1092954421, z4, new AppAccessScreenKt$AppAccessScreen$11$3(mutableState8), composer2, i5), null, null, composer2, 28038, 98);
                    Unit unit2 = Unit.INSTANCE;
                    Unit unit3 = Unit.INSTANCE;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z2 = z3;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                composer2 = composerStartRestartGroup;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.AppAccessScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return AppAccessScreenKt.AppAccessScreen$lambda$38(onBack, z2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        z2 = z;
        if ((i3 & 19) == 18) {
            if (i6 != 0) {
                z3 = true;
            } else {
                z3 = z2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1216760052, i3, -1, "com.wangzan101.mika.settings.ui.AppAccessScreen (AppAccessScreen.kt:59)");
            }
            ProvidableCompositionLocal<Context> localContext2 = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume3 = composerStartRestartGroup.consume(localContext2);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Context applicationContext2 = ((Context) objConsume3).getApplicationContext();
            Intrinsics.checkNotNull(applicationContext2, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
            mikaApp = (MikaApp) applicationContext2;
            appAccess = mikaApp.getAppAccess();
            stateCollectAsState = SnapshotStateKt.collectAsState(appAccess.getState(), null, composerStartRestartGroup, 0, 1);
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
            ProvidableCompositionLocal<Configuration> localConfiguration2 = AndroidCompositionLocals_androidKt.getLocalConfiguration();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume4 = composerStartRestartGroup.consume(localConfiguration2);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Locale locale2 = ((Configuration) objConsume4).getLocales().get(0);
            Intrinsics.checkNotNullExpressionValue(locale2, "get(...)");
            strClassifierLanguage = classifierLanguage(locale2);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            mutableState = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            MutableState mutableState11 = (MutableState) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            mutableState2 = (MutableState) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            mutableState3 = (MutableState) objRememberedValue5;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            mutableState4 = (MutableState) objRememberedValue6;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            mutableState5 = (MutableState) objRememberedValue7;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            }
            mutableState6 = (MutableState) objRememberedValue8;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(5004770);
            zChangedInstance = composerStartRestartGroup.changedInstance(appAccess);
            objRememberedValue9 = composerStartRestartGroup.rememberedValue();
            if (!zChangedInstance) {
                objRememberedValue9 = new Function1() { // from class: com.wangzan101.mika.settings.ui.AppAccessScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AppAccessScreenKt.AppAccessScreen$lambda$24$lambda$23(appAccess, (DisposableEffectScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
            } else {
                objRememberedValue9 = new Function1() { // from class: com.wangzan101.mika.settings.ui.AppAccessScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AppAccessScreenKt.AppAccessScreen$lambda$24$lambda$23(appAccess, (DisposableEffectScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.DisposableEffect(appAccess, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue9, composerStartRestartGroup, 0);
            List<Pair<String, String>> listAppAccessScreen$lambda$3 = AppAccessScreen$lambda$2(mutableState);
            ArrayList arrayList3 = new ArrayList();
            it = listAppAccessScreen$lambda$3.iterator();
            while (it.hasNext()) {
                Object next2 = it.next();
                String str2 = (String) ((Pair) next2).component1();
                Iterator it3 = it;
                appClassification = AppAccessScreen$lambda$0(stateCollectAsState).getClassifications().get(str2);
                if (appClassification != null) {
                    category = appClassification.getCategory();
                } else {
                    category = null;
                }
                if (category != AppCategory.Finance) {
                }
                it = it3;
            }
            arrayList = arrayList3;
            Unit unit4 = Unit.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(-1746271574);
            zChangedInstance2 = composerStartRestartGroup.changedInstance(mikaApp);
            appAccessScreenKt$AppAccessScreen$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChangedInstance2) {
                appAccessScreenKt$AppAccessScreen$2$1RememberedValue = new AppAccessScreenKt$AppAccessScreen$2$1(mikaApp, mutableState, mutableState3, null);
                composerStartRestartGroup.updateRememberedValue(appAccessScreenKt$AppAccessScreen$2$1RememberedValue);
            } else {
                appAccessScreenKt$AppAccessScreen$2$1RememberedValue = new AppAccessScreenKt$AppAccessScreen$2$1(mikaApp, mutableState, mutableState3, null);
                composerStartRestartGroup.updateRememberedValue(appAccessScreenKt$AppAccessScreen$2$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit4, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) appAccessScreenKt$AppAccessScreen$2$1RememberedValue, composerStartRestartGroup, 6);
            PageKt.PageScaffold(StringResources_androidKt.stringResource(R.string.appaccess_title, composerStartRestartGroup, 0), onBack, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1650152539, true, new AnonymousClass3(appAccess, stateCollectAsState, z3, coroutineScope, mikaApp, strClassifierLanguage, mutableState3, mutableState11, mutableState2, mutableState, mutableState4, mutableState5, arrayList, mutableState6), composerStartRestartGroup, 54), composerStartRestartGroup, ((i3 << 3) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
            composerStartRestartGroup.startReplaceGroup(-1075096559);
            if (AppAccessScreen$lambda$14(mutableState4)) {
                i4 = 5004770;
                composerStartRestartGroup.startReplaceGroup(5004770);
                objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                    mutableState9 = mutableState4;
                    objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.settings.ui.AppAccessScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AppAccessScreenKt.AppAccessScreen$lambda$32$lambda$31(mutableState9);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                } else {
                    mutableState9 = mutableState4;
                }
                composerStartRestartGroup.endReplaceGroup();
                Function2<Composer, Integer, Unit> function2M8447getLambda$1078778168$app_release2 = ComposableSingletons$AppAccessScreenKt.INSTANCE.m8447getLambda$1078778168$app_release();
                Function2<Composer, Integer, Unit> lambda$1406285543$app_release2 = ComposableSingletons$AppAccessScreenKt.INSTANCE.getLambda$1406285543$app_release();
                AnonymousClass5 anonymousClass6 = new AnonymousClass5(coroutineScope, mikaApp, z3, appAccess, strClassifierLanguage, mutableState9, mutableState2, mutableState3, mutableState);
                i5 = 54;
                z4 = true;
                composer2 = composerStartRestartGroup;
                DialogKt.MikaDialog((Function0) objRememberedValue12, null, function2M8447getLambda$1078778168$app_release2, lambda$1406285543$app_release2, ComposableLambdaKt.rememberComposableLambda(-403618042, true, anonymousClass6, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(2081445669, true, new AnonymousClass6(mutableState9), composerStartRestartGroup, 54), null, composer2, 224646, 66);
            } else {
                composer2 = composerStartRestartGroup;
                i4 = 5004770;
                z4 = true;
                i5 = 54;
            }
            composer2.endReplaceGroup();
            composer2.startReplaceGroup(-1075075835);
            if (AppAccessScreen$lambda$17(mutableState5)) {
                composer2.startReplaceGroup(i4);
                objRememberedValue11 = composer2.rememberedValue();
                if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.settings.ui.AppAccessScreenKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AppAccessScreenKt.AppAccessScreen$lambda$34$lambda$33(mutableState5);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue11);
                }
                composer2.endReplaceGroup();
                mutableState7 = mutableState3;
                DialogKt.MikaDialog((Function0) objRememberedValue11, null, ComposableSingletons$AppAccessScreenKt.INSTANCE.getLambda$176601201$app_release(), ComposableLambdaKt.rememberComposableLambda(321010896, z4, new AnonymousClass8(arrayList, appAccess, mutableState7), composer2, i5), ComposableLambdaKt.rememberComposableLambda(465420591, z4, new AnonymousClass9(appAccess, arrayList, mutableState7, mutableState5), composer2, i5), ComposableLambdaKt.rememberComposableLambda(609830286, z4, new AnonymousClass10(mutableState5), composer2, i5), null, composer2, 224646, 66);
            } else {
                mutableState7 = mutableState3;
            }
            composer2.endReplaceGroup();
            strAppAccessScreen$lambda$20 = AppAccessScreen$lambda$20(mutableState6);
            if (strAppAccessScreen$lambda$20 != null) {
                composer2.startReplaceGroup(i4);
                objRememberedValue10 = composer2.rememberedValue();
                if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                    mutableState8 = mutableState6;
                    objRememberedValue10 = new Function0() { // from class: com.wangzan101.mika.settings.ui.AppAccessScreenKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AppAccessScreenKt.AppAccessScreen$lambda$37$lambda$36$lambda$35(mutableState8);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue10);
                } else {
                    mutableState8 = mutableState6;
                }
                composer2.endReplaceGroup();
                DialogKt.MikaDialog((Function0) objRememberedValue10, null, ComposableSingletons$AppAccessScreenKt.INSTANCE.getLambda$565560371$app_release(), ComposableLambdaKt.rememberComposableLambda(829257396, z4, new AppAccessScreenKt$AppAccessScreen$11$2(appAccess, strAppAccessScreen$lambda$20, mutableState7, mutableState8), composer2, i5), ComposableLambdaKt.rememberComposableLambda(1092954421, z4, new AppAccessScreenKt$AppAccessScreen$11$3(mutableState8), composer2, i5), null, null, composer2, 28038, 98);
                Unit unit5 = Unit.INSTANCE;
                Unit unit6 = Unit.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z2 = z3;
        } else {
            if (i6 != 0) {
                z3 = true;
            } else {
                z3 = z2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1216760052, i3, -1, "com.wangzan101.mika.settings.ui.AppAccessScreen (AppAccessScreen.kt:59)");
            }
            ProvidableCompositionLocal<Context> localContext3 = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume5 = composerStartRestartGroup.consume(localContext3);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Context applicationContext3 = ((Context) objConsume5).getApplicationContext();
            Intrinsics.checkNotNull(applicationContext3, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
            mikaApp = (MikaApp) applicationContext3;
            appAccess = mikaApp.getAppAccess();
            stateCollectAsState = SnapshotStateKt.collectAsState(appAccess.getState(), null, composerStartRestartGroup, 0, 1);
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
            ProvidableCompositionLocal<Configuration> localConfiguration3 = AndroidCompositionLocals_androidKt.getLocalConfiguration();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume6 = composerStartRestartGroup.consume(localConfiguration3);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Locale locale3 = ((Configuration) objConsume6).getLocales().get(0);
            Intrinsics.checkNotNullExpressionValue(locale3, "get(...)");
            strClassifierLanguage = classifierLanguage(locale3);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            mutableState = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            MutableState mutableState12 = (MutableState) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            mutableState2 = (MutableState) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            mutableState3 = (MutableState) objRememberedValue5;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            mutableState4 = (MutableState) objRememberedValue6;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            mutableState5 = (MutableState) objRememberedValue7;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            }
            mutableState6 = (MutableState) objRememberedValue8;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(5004770);
            zChangedInstance = composerStartRestartGroup.changedInstance(appAccess);
            objRememberedValue9 = composerStartRestartGroup.rememberedValue();
            if (!zChangedInstance) {
                objRememberedValue9 = new Function1() { // from class: com.wangzan101.mika.settings.ui.AppAccessScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AppAccessScreenKt.AppAccessScreen$lambda$24$lambda$23(appAccess, (DisposableEffectScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
            } else {
                objRememberedValue9 = new Function1() { // from class: com.wangzan101.mika.settings.ui.AppAccessScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AppAccessScreenKt.AppAccessScreen$lambda$24$lambda$23(appAccess, (DisposableEffectScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.DisposableEffect(appAccess, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue9, composerStartRestartGroup, 0);
            List<Pair<String, String>> listAppAccessScreen$lambda$4 = AppAccessScreen$lambda$2(mutableState);
            ArrayList arrayList4 = new ArrayList();
            it = listAppAccessScreen$lambda$4.iterator();
            while (it.hasNext()) {
                Object next3 = it.next();
                String str3 = (String) ((Pair) next3).component1();
                Iterator it4 = it;
                appClassification = AppAccessScreen$lambda$0(stateCollectAsState).getClassifications().get(str3);
                if (appClassification != null) {
                    category = appClassification.getCategory();
                } else {
                    category = null;
                }
                if (category != AppCategory.Finance) {
                }
                it = it4;
            }
            arrayList = arrayList4;
            Unit unit7 = Unit.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(-1746271574);
            zChangedInstance2 = composerStartRestartGroup.changedInstance(mikaApp);
            appAccessScreenKt$AppAccessScreen$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChangedInstance2) {
                appAccessScreenKt$AppAccessScreen$2$1RememberedValue = new AppAccessScreenKt$AppAccessScreen$2$1(mikaApp, mutableState, mutableState3, null);
                composerStartRestartGroup.updateRememberedValue(appAccessScreenKt$AppAccessScreen$2$1RememberedValue);
            } else {
                appAccessScreenKt$AppAccessScreen$2$1RememberedValue = new AppAccessScreenKt$AppAccessScreen$2$1(mikaApp, mutableState, mutableState3, null);
                composerStartRestartGroup.updateRememberedValue(appAccessScreenKt$AppAccessScreen$2$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit7, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) appAccessScreenKt$AppAccessScreen$2$1RememberedValue, composerStartRestartGroup, 6);
            PageKt.PageScaffold(StringResources_androidKt.stringResource(R.string.appaccess_title, composerStartRestartGroup, 0), onBack, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1650152539, true, new AnonymousClass3(appAccess, stateCollectAsState, z3, coroutineScope, mikaApp, strClassifierLanguage, mutableState3, mutableState12, mutableState2, mutableState, mutableState4, mutableState5, arrayList, mutableState6), composerStartRestartGroup, 54), composerStartRestartGroup, ((i3 << 3) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
            composerStartRestartGroup.startReplaceGroup(-1075096559);
            if (AppAccessScreen$lambda$14(mutableState4)) {
                i4 = 5004770;
                composerStartRestartGroup.startReplaceGroup(5004770);
                objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                    mutableState9 = mutableState4;
                    objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.settings.ui.AppAccessScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AppAccessScreenKt.AppAccessScreen$lambda$32$lambda$31(mutableState9);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                } else {
                    mutableState9 = mutableState4;
                }
                composerStartRestartGroup.endReplaceGroup();
                Function2<Composer, Integer, Unit> function2M8447getLambda$1078778168$app_release3 = ComposableSingletons$AppAccessScreenKt.INSTANCE.m8447getLambda$1078778168$app_release();
                Function2<Composer, Integer, Unit> lambda$1406285543$app_release3 = ComposableSingletons$AppAccessScreenKt.INSTANCE.getLambda$1406285543$app_release();
                AnonymousClass5 anonymousClass7 = new AnonymousClass5(coroutineScope, mikaApp, z3, appAccess, strClassifierLanguage, mutableState9, mutableState2, mutableState3, mutableState);
                i5 = 54;
                z4 = true;
                composer2 = composerStartRestartGroup;
                DialogKt.MikaDialog((Function0) objRememberedValue12, null, function2M8447getLambda$1078778168$app_release3, lambda$1406285543$app_release3, ComposableLambdaKt.rememberComposableLambda(-403618042, true, anonymousClass7, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(2081445669, true, new AnonymousClass6(mutableState9), composerStartRestartGroup, 54), null, composer2, 224646, 66);
            } else {
                composer2 = composerStartRestartGroup;
                i4 = 5004770;
                z4 = true;
                i5 = 54;
            }
            composer2.endReplaceGroup();
            composer2.startReplaceGroup(-1075075835);
            if (AppAccessScreen$lambda$17(mutableState5)) {
                composer2.startReplaceGroup(i4);
                objRememberedValue11 = composer2.rememberedValue();
                if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.settings.ui.AppAccessScreenKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AppAccessScreenKt.AppAccessScreen$lambda$34$lambda$33(mutableState5);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue11);
                }
                composer2.endReplaceGroup();
                mutableState7 = mutableState3;
                DialogKt.MikaDialog((Function0) objRememberedValue11, null, ComposableSingletons$AppAccessScreenKt.INSTANCE.getLambda$176601201$app_release(), ComposableLambdaKt.rememberComposableLambda(321010896, z4, new AnonymousClass8(arrayList, appAccess, mutableState7), composer2, i5), ComposableLambdaKt.rememberComposableLambda(465420591, z4, new AnonymousClass9(appAccess, arrayList, mutableState7, mutableState5), composer2, i5), ComposableLambdaKt.rememberComposableLambda(609830286, z4, new AnonymousClass10(mutableState5), composer2, i5), null, composer2, 224646, 66);
            } else {
                mutableState7 = mutableState3;
            }
            composer2.endReplaceGroup();
            strAppAccessScreen$lambda$20 = AppAccessScreen$lambda$20(mutableState6);
            if (strAppAccessScreen$lambda$20 != null) {
                composer2.startReplaceGroup(i4);
                objRememberedValue10 = composer2.rememberedValue();
                if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                    mutableState8 = mutableState6;
                    objRememberedValue10 = new Function0() { // from class: com.wangzan101.mika.settings.ui.AppAccessScreenKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AppAccessScreenKt.AppAccessScreen$lambda$37$lambda$36$lambda$35(mutableState8);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue10);
                } else {
                    mutableState8 = mutableState6;
                }
                composer2.endReplaceGroup();
                DialogKt.MikaDialog((Function0) objRememberedValue10, null, ComposableSingletons$AppAccessScreenKt.INSTANCE.getLambda$565560371$app_release(), ComposableLambdaKt.rememberComposableLambda(829257396, z4, new AppAccessScreenKt$AppAccessScreen$11$2(appAccess, strAppAccessScreen$lambda$20, mutableState7, mutableState8), composer2, i5), ComposableLambdaKt.rememberComposableLambda(1092954421, z4, new AppAccessScreenKt$AppAccessScreen$11$3(mutableState8), composer2, i5), null, null, composer2, 28038, 98);
                Unit unit8 = Unit.INSTANCE;
                Unit unit9 = Unit.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z2 = z3;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.AppAccessScreenKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AppAccessScreenKt.AppAccessScreen$lambda$38(onBack, z2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<Pair<String, String>> AppAccessScreen$lambda$2(MutableState<List<Pair<String, String>>> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String AppAccessScreen$lambda$5(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean AppAccessScreen$lambda$8(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void AppAccessScreen$lambda$9(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Failure AppAccessScreen$lambda$11(MutableState<Failure> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean AppAccessScreen$lambda$14(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AppAccessScreen$lambda$15(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean AppAccessScreen$lambda$17(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AppAccessScreen$lambda$18(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String AppAccessScreen$lambda$20(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult AppAccessScreen$lambda$24$lambda$23(AppAccessStore appAccessStore, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        final AutoCloseable autoCloseableProtectUi = appAccessStore.protectUi();
        return new DisposableEffectResult() { // from class: com.wangzan101.mika.settings.ui.AppAccessScreenKt$AppAccessScreen$lambda$24$lambda$23$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() throws Exception {
                autoCloseableProtectUi.close();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AppAccessScreen$save(MutableState<Failure> mutableState, Function0<Unit> function0) {
        Object objM9749constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(function0.invoke());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
        if (thM9752exceptionOrNullimpl != null) {
            mutableState.setValue(new Failure(R.string.appaccess_error_save, thM9752exceptionOrNullimpl.getMessage()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object AppAccessScreen$loadApps(MikaApp mikaApp, MutableState<List<Pair<String, String>>> mutableState, Continuation<? super Unit> continuation) {
        AppAccessScreenKt$AppAccessScreen$loadApps$1 appAccessScreenKt$AppAccessScreen$loadApps$1;
        if (continuation instanceof AppAccessScreenKt$AppAccessScreen$loadApps$1) {
            appAccessScreenKt$AppAccessScreen$loadApps$1 = (AppAccessScreenKt$AppAccessScreen$loadApps$1) continuation;
            if ((appAccessScreenKt$AppAccessScreen$loadApps$1.label & Integer.MIN_VALUE) != 0) {
                appAccessScreenKt$AppAccessScreen$loadApps$1.label -= Integer.MIN_VALUE;
            } else {
                appAccessScreenKt$AppAccessScreen$loadApps$1 = new AppAccessScreenKt$AppAccessScreen$loadApps$1(continuation);
            }
        } else {
            appAccessScreenKt$AppAccessScreen$loadApps$1 = new AppAccessScreenKt$AppAccessScreen$loadApps$1(continuation);
        }
        Object objWithContext = appAccessScreenKt$AppAccessScreen$loadApps$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = appAccessScreenKt$AppAccessScreen$loadApps$1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objWithContext);
            CoroutineDispatcher io2 = Dispatchers.getIO();
            AppAccessScreenKt$AppAccessScreen$loadApps$2 appAccessScreenKt$AppAccessScreen$loadApps$2 = new AppAccessScreenKt$AppAccessScreen$loadApps$2(mikaApp, null);
            appAccessScreenKt$AppAccessScreen$loadApps$1.L$0 = mutableState;
            appAccessScreenKt$AppAccessScreen$loadApps$1.label = 1;
            objWithContext = BuildersKt.withContext(io2, appAccessScreenKt$AppAccessScreen$loadApps$2, appAccessScreenKt$AppAccessScreen$loadApps$1);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutableState = (MutableState) appAccessScreenKt$AppAccessScreen$loadApps$1.L$0;
            ResultKt.throwOnFailure(objWithContext);
        }
        mutableState.setValue((List) objWithContext);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:53:0x0139 A[Catch: all -> 0x0172, Exception -> 0x0174, CancellationException -> 0x0189, TryCatch #1 {CancellationException -> 0x0189, blocks: (B:13:0x0045, B:56:0x0161, B:51:0x0133, B:53:0x0139, B:18:0x0073, B:27:0x009f, B:29:0x00a9, B:32:0x00af, B:33:0x00c0, B:35:0x00c6, B:37:0x00db, B:38:0x00df, B:40:0x00e7, B:43:0x00ed, B:45:0x00f9, B:47:0x0105, B:50:0x0115, B:57:0x016c, B:21:0x0080), top: B:70:0x0025, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x0160 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x015e -> B:56:0x0161). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object AppAccessScreen$refresh(boolean r7, com.wangzan101.mika.settings.AppAccessStore r8, com.wangzan101.mika.MikaApp r9, java.lang.String r10, androidx.compose.runtime.MutableState<java.lang.Boolean> r11, androidx.compose.runtime.MutableState<com.wangzan101.mika.settings.ui.Failure> r12, androidx.compose.runtime.MutableState<java.util.List<kotlin.Pair<java.lang.String, java.lang.String>>> r13, boolean r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
        /*
            Method dump skipped, instruction units count: 399
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.settings.ui.AppAccessScreenKt.AppAccessScreen$refresh(boolean, com.wangzan101.mika.settings.AppAccessStore, com.wangzan101.mika.MikaApp, java.lang.String, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppAccessScreen$refresh$lambda$29(AppAccessStore appAccessStore, List list, Map map) {
        List<Pair> list2 = list;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list2, 10)), 16));
        for (Pair pair : list2) {
            Object first = pair.getFirst();
            AppClassification appClassification = (AppClassification) map.get(pair.getFirst());
            if (appClassification == null) {
                appClassification = new AppClassification(AppCategory.Unknown, null, false, 6, null);
            }
            Pair pair2 = TuplesKt.to(first, appClassification);
            linkedHashMap.put(pair2.getFirst(), pair2.getSecond());
        }
        appAccessStore.classify(linkedHashMap);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.AppAccessScreenKt$AppAccessScreen$3, reason: invalid class name */
    /* JADX INFO: compiled from: AppAccessScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass3 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ MikaApp $app;
        final /* synthetic */ MutableState<List<Pair<String, String>>> $apps$delegate;
        final /* synthetic */ MutableState<Boolean> $busy$delegate;
        final /* synthetic */ boolean $classifyApps;
        final /* synthetic */ MutableState<Boolean> $confirmingClassify$delegate;
        final /* synthetic */ MutableState<String> $editing$delegate;
        final /* synthetic */ MutableState<Failure> $failure$delegate;
        final /* synthetic */ String $language;
        final /* synthetic */ List<Pair<String, String>> $recommended;
        final /* synthetic */ MutableState<Boolean> $recommending$delegate;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ MutableState<String> $search$delegate;
        final /* synthetic */ State<AppAccessState> $state$delegate;
        final /* synthetic */ AppAccessStore $store;

        AnonymousClass3(AppAccessStore appAccessStore, State<AppAccessState> state, boolean z, CoroutineScope coroutineScope, MikaApp mikaApp, String str, MutableState<Failure> mutableState, MutableState<String> mutableState2, MutableState<Boolean> mutableState3, MutableState<List<Pair<String, String>>> mutableState4, MutableState<Boolean> mutableState5, MutableState<Boolean> mutableState6, List<Pair<String, String>> list, MutableState<String> mutableState7) {
            this.$store = appAccessStore;
            this.$state$delegate = state;
            this.$classifyApps = z;
            this.$scope = coroutineScope;
            this.$app = mikaApp;
            this.$language = str;
            this.$failure$delegate = mutableState;
            this.$search$delegate = mutableState2;
            this.$busy$delegate = mutableState3;
            this.$apps$delegate = mutableState4;
            this.$confirmingClassify$delegate = mutableState5;
            this.$recommending$delegate = mutableState6;
            this.$recommended = list;
            this.$editing$delegate = mutableState7;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$3(final AppAccessStore appAccessStore, MutableState mutableState) {
            AppAccessScreenKt.AppAccessScreen$save(mutableState, new Function0() { // from class: com.wangzan101.mika.settings.ui.AppAccessScreenKt$AppAccessScreen$3$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AppAccessScreenKt.AnonymousClass3.invoke$lambda$4$lambda$3$lambda$2(appAccessStore);
                }
            });
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$3$lambda$2(AppAccessStore appAccessStore) {
            appAccessStore.reset();
            return Unit.INSTANCE;
        }

        /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v20 ??, still in use, count: 1, list:
              (r1v20 ?? I:java.lang.Object) from 0x0257: INVOKE (r15v5 ?? I:androidx.compose.runtime.Composer), (r1v20 ?? I:java.lang.Object) INTERFACE call: androidx.compose.runtime.Composer.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:258)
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
            jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v20 ??, still in use, count: 1, list:
              (r1v20 ?? I:java.lang.Object) from 0x0257: INVOKE (r15v5 ?? I:androidx.compose.runtime.Composer), (r1v20 ?? I:java.lang.Object) INTERFACE call: androidx.compose.runtime.Composer.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:258)
            	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
            	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
            	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
            	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
            	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
            */
        /*  JADX ERROR: Method generation error
            jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r35v0 ??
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
        public static final Unit invoke$lambda$6$lambda$5(MutableState mutableState, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            AppAccessScreenKt.AppAccessScreen$lambda$6(mutableState, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$9$lambda$8(boolean z, CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, State state, MutableState mutableState3, AppAccessStore appAccessStore, MikaApp mikaApp, String str, MutableState mutableState4) {
            if (AppAccessScreenKt.AppAccessScreen$lambda$8(mutableState)) {
                return Unit.INSTANCE;
            }
            List listAppAccessScreen$lambda$2 = AppAccessScreenKt.AppAccessScreen$lambda$2(mutableState2);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listAppAccessScreen$lambda$2) {
                if (AppAccessScreenKt.AppAccessScreen$lambda$0(state).getClassifications().get(((Pair) obj).getFirst()) == null) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = arrayList;
            if (!z || arrayList2.isEmpty()) {
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AppAccessScreenKt$AppAccessScreen$3$4$1$1(z, appAccessStore, mikaApp, str, mutableState, mutableState4, mutableState2, null), 3, null);
            } else {
                AppAccessScreenKt.AppAccessScreen$lambda$15(mutableState3, true);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$11$lambda$10(MutableState mutableState) {
            AppAccessScreenKt.AppAccessScreen$lambda$18(mutableState, true);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$14$lambda$13(final AppAccessStore appAccessStore, MutableState mutableState) {
            AppAccessScreenKt.AppAccessScreen$save(mutableState, new Function0() { // from class: com.wangzan101.mika.settings.ui.AppAccessScreenKt$AppAccessScreen$3$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AppAccessScreenKt.AnonymousClass3.invoke$lambda$14$lambda$13$lambda$12(appAccessStore);
                }
            });
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$14$lambda$13$lambda$12(AppAccessStore appAccessStore) {
            appAccessStore.allowAll();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppAccessScreen$lambda$32$lambda$31(MutableState mutableState) {
        AppAccessScreen$lambda$15(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.AppAccessScreenKt$AppAccessScreen$5, reason: invalid class name */
    /* JADX INFO: compiled from: AppAccessScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass5 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MikaApp $app;
        final /* synthetic */ MutableState<List<Pair<String, String>>> $apps$delegate;
        final /* synthetic */ MutableState<Boolean> $busy$delegate;
        final /* synthetic */ boolean $classifyApps;
        final /* synthetic */ MutableState<Boolean> $confirmingClassify$delegate;
        final /* synthetic */ MutableState<Failure> $failure$delegate;
        final /* synthetic */ String $language;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ AppAccessStore $store;

        AnonymousClass5(CoroutineScope coroutineScope, MikaApp mikaApp, boolean z, AppAccessStore appAccessStore, String str, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, MutableState<Failure> mutableState3, MutableState<List<Pair<String, String>>> mutableState4) {
            this.$scope = coroutineScope;
            this.$app = mikaApp;
            this.$classifyApps = z;
            this.$store = appAccessStore;
            this.$language = str;
            this.$confirmingClassify$delegate = mutableState;
            this.$busy$delegate = mutableState2;
            this.$failure$delegate = mutableState3;
            this.$apps$delegate = mutableState4;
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
                ComposerKt.traceEventStart(-403618042, i, -1, "com.wangzan101.mika.settings.ui.AppAccessScreen.<anonymous> (AppAccessScreen.kt:192)");
            }
            composer.startReplaceGroup(-1224400529);
            boolean zChangedInstance = composer.changedInstance(this.$scope) | composer.changedInstance(this.$app) | composer.changed(this.$classifyApps) | composer.changedInstance(this.$store) | composer.changed(this.$language);
            final CoroutineScope coroutineScope = this.$scope;
            final MutableState<Boolean> mutableState = this.$confirmingClassify$delegate;
            final boolean z = this.$classifyApps;
            final AppAccessStore appAccessStore = this.$store;
            final MikaApp mikaApp = this.$app;
            final String str = this.$language;
            final MutableState<Boolean> mutableState2 = this.$busy$delegate;
            final MutableState<Failure> mutableState3 = this.$failure$delegate;
            final MutableState<List<Pair<String, String>>> mutableState4 = this.$apps$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.AppAccessScreenKt$AppAccessScreen$5$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AppAccessScreenKt.AnonymousClass5.invoke$lambda$1$lambda$0(coroutineScope, mutableState, z, appAccessStore, mikaApp, str, mutableState2, mutableState3, mutableState4);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$AppAccessScreenKt.INSTANCE.m8448getLambda$1816792279$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(CoroutineScope coroutineScope, MutableState mutableState, boolean z, AppAccessStore appAccessStore, MikaApp mikaApp, String str, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4) {
            AppAccessScreenKt.AppAccessScreen$lambda$15(mutableState, false);
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AppAccessScreenKt$AppAccessScreen$5$1$1$1(z, appAccessStore, mikaApp, str, mutableState2, mutableState3, mutableState4, null), 3, null);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.AppAccessScreenKt$AppAccessScreen$6, reason: invalid class name */
    /* JADX INFO: compiled from: AppAccessScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass6 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $confirmingClassify$delegate;

        AnonymousClass6(MutableState<Boolean> mutableState) {
            this.$confirmingClassify$delegate = mutableState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
            AppAccessScreenKt.AppAccessScreen$lambda$15(mutableState, false);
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
                ComposerKt.traceEventStart(2081445669, i, -1, "com.wangzan101.mika.settings.ui.AppAccessScreen.<anonymous> (AppAccessScreen.kt:196)");
            }
            composer.startReplaceGroup(5004770);
            final MutableState<Boolean> mutableState = this.$confirmingClassify$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.AppAccessScreenKt$AppAccessScreen$6$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AppAccessScreenKt.AnonymousClass6.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$AppAccessScreenKt.INSTANCE.getLambda$668271432$app_release(), composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppAccessScreen$lambda$34$lambda$33(MutableState mutableState) {
        AppAccessScreen$lambda$18(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.AppAccessScreenKt$AppAccessScreen$8, reason: invalid class name */
    /* JADX INFO: compiled from: AppAccessScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass8 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Failure> $failure$delegate;
        final /* synthetic */ List<Pair<String, String>> $recommended;
        final /* synthetic */ AppAccessStore $store;

        AnonymousClass8(List<Pair<String, String>> list, AppAccessStore appAccessStore, MutableState<Failure> mutableState) {
            this.$recommended = list;
            this.$store = appAccessStore;
            this.$failure$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2(final AppAccessStore appAccessStore, final String str, MutableState mutableState) {
            AppAccessScreenKt.AppAccessScreen$save(mutableState, new Function0() { // from class: com.wangzan101.mika.settings.ui.AppAccessScreenKt$AppAccessScreen$8$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AppAccessScreenKt.AnonymousClass8.invoke$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2$lambda$1(appAccessStore, str);
                }
            });
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2$lambda$1(AppAccessStore appAccessStore, String str) {
            appAccessStore.blockPackages(SetsKt.setOf(str));
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            final MutableState<Failure> mutableState;
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(321010896, i, -1, "com.wangzan101.mika.settings.ui.AppAccessScreen.<anonymous> (AppAccessScreen.kt:204)");
            }
            Modifier modifierVerticalScroll$default = ScrollKt.verticalScroll$default(SizeKt.m716heightInVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(TaskReportViewModel.TRANSITION_MS), 1, null), ScrollKt.rememberScrollState(0, composer, 0, 1), false, null, false, 14, null);
            List<Pair<String, String>> list = this.$recommended;
            AppAccessStore appAccessStore = this.$store;
            MutableState<Failure> mutableState2 = this.$failure$delegate;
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
            String str = "C88@4444L9:Column.kt#2w3rfo";
            String str2 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
            String str3 = "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo";
            MutableState<Failure> mutableState3 = mutableState2;
            AppAccessStore appAccessStore2 = appAccessStore;
            String str4 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.appaccess_recommend_body, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            composer.startReplaceGroup(1228147580);
            if (list.isEmpty()) {
                TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.appaccess_recommend_empty, composer, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(12), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 48, 0, 131068);
            }
            composer.endReplaceGroup();
            Composer composer2 = composer;
            composer2.startReplaceGroup(1228154145);
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                final String str5 = (String) pair.component1();
                String str6 = (String) pair.component2();
                Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null);
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer2, 48);
                String str7 = str2;
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, str7);
                int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierM687paddingqDBjuR0$default);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                String str8 = str4;
                ComposerKt.sourceInformationMarkerStart(composer2, -692256719, str8);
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
                Modifier modifierWeight$default = RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.INSTANCE, 1.0f, false, 2, null);
                String str9 = str3;
                ComposerKt.sourceInformationMarkerStart(composer2, -483455358, str9);
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, str7);
                int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer2, modifierWeight$default);
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer2, -692256719, str8);
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer2.createNode(constructor3);
                } else {
                    composer.useNode();
                }
                Composer composerM3335constructorimpl3 = Updater.m3335constructorimpl(composer);
                Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                    composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                    composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                }
                Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                String str10 = str;
                ComposerKt.sourceInformationMarkerStart(composer2, -384784025, str10);
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                TextKt.m2375Text4IGK_g(str6, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.startReplaceGroup(-1746271574);
                final AppAccessStore appAccessStore3 = appAccessStore2;
                boolean zChangedInstance = composer.changedInstance(appAccessStore3) | composer.changed(str5);
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    mutableState = mutableState3;
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.AppAccessScreenKt$AppAccessScreen$8$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AppAccessScreenKt.AnonymousClass8.invoke$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2(appAccessStore3, str5, mutableState);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                } else {
                    mutableState = mutableState3;
                }
                composer.endReplaceGroup();
                ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$AppAccessScreenKt.INSTANCE.getLambda$1025284418$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, 510);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                appAccessStore2 = appAccessStore3;
                mutableState3 = mutableState;
                str = str10;
                str4 = str8;
                str2 = str7;
                str3 = str9;
                composer2 = composer;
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

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.AppAccessScreenKt$AppAccessScreen$9, reason: invalid class name */
    /* JADX INFO: compiled from: AppAccessScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass9 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Failure> $failure$delegate;
        final /* synthetic */ List<Pair<String, String>> $recommended;
        final /* synthetic */ MutableState<Boolean> $recommending$delegate;
        final /* synthetic */ AppAccessStore $store;

        AnonymousClass9(AppAccessStore appAccessStore, List<Pair<String, String>> list, MutableState<Failure> mutableState, MutableState<Boolean> mutableState2) {
            this.$store = appAccessStore;
            this.$recommended = list;
            this.$failure$delegate = mutableState;
            this.$recommending$delegate = mutableState2;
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
                ComposerKt.traceEventStart(465420591, i, -1, "com.wangzan101.mika.settings.ui.AppAccessScreen.<anonymous> (AppAccessScreen.kt:221)");
            }
            composer.startReplaceGroup(-1224400529);
            boolean zChangedInstance = composer.changedInstance(this.$store) | composer.changedInstance(this.$recommended);
            final AppAccessStore appAccessStore = this.$store;
            final List<Pair<String, String>> list = this.$recommended;
            final MutableState<Failure> mutableState = this.$failure$delegate;
            final MutableState<Boolean> mutableState2 = this.$recommending$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.AppAccessScreenKt$AppAccessScreen$9$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AppAccessScreenKt.AnonymousClass9.invoke$lambda$3$lambda$2(appAccessStore, list, mutableState, mutableState2);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, !this.$recommended.isEmpty(), null, null, null, null, null, null, ComposableSingletons$AppAccessScreenKt.INSTANCE.m8450getLambda$385355630$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, 506);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(final AppAccessStore appAccessStore, final List list, MutableState mutableState, MutableState mutableState2) {
            AppAccessScreenKt.AppAccessScreen$save(mutableState, new Function0() { // from class: com.wangzan101.mika.settings.ui.AppAccessScreenKt$AppAccessScreen$9$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AppAccessScreenKt.AnonymousClass9.invoke$lambda$3$lambda$2$lambda$1(appAccessStore, list);
                }
            });
            AppAccessScreenKt.AppAccessScreen$lambda$18(mutableState2, false);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2$lambda$1(AppAccessStore appAccessStore, List list) {
            List list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add((String) ((Pair) it.next()).getFirst());
            }
            appAccessStore.blockPackages(CollectionsKt.toSet(arrayList));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.AppAccessScreenKt$AppAccessScreen$10, reason: invalid class name */
    /* JADX INFO: compiled from: AppAccessScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass10 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $recommending$delegate;

        AnonymousClass10(MutableState<Boolean> mutableState) {
            this.$recommending$delegate = mutableState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
            AppAccessScreenKt.AppAccessScreen$lambda$18(mutableState, false);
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
                ComposerKt.traceEventStart(609830286, i, -1, "com.wangzan101.mika.settings.ui.AppAccessScreen.<anonymous> (AppAccessScreen.kt:226)");
            }
            composer.startReplaceGroup(5004770);
            final MutableState<Boolean> mutableState = this.$recommending$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.AppAccessScreenKt$AppAccessScreen$10$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AppAccessScreenKt.AnonymousClass10.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$AppAccessScreenKt.INSTANCE.m8449getLambda$240945935$app_release(), composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppAccessScreen$lambda$37$lambda$36$lambda$35(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AppAccessState AppAccessScreen$lambda$0(State<AppAccessState> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AppAccessScreen$lambda$6(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }
}

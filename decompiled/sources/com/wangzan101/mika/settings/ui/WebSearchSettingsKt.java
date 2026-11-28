package com.wangzan101.mika.settings.ui;

import android.content.Context;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.material3.ButtonKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.TestTagKt;
import com.wangzan101.mika.core.search.WebSearchProvider;
import com.wangzan101.mika.pocket.PocketGuardManager;
import com.wangzan101.mika.settings.GroundingStatus;
import com.wangzan101.mika.settings.WebSearchConfig;
import com.wangzan101.mika.settings.WebSearchEntry;
import com.wangzan101.mika.ui.MainActivityKt;
import com.wangzan101.mika.ui.components.DialogKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: WebSearchSettings.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a7\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010\b¨\u0006\t²\u0006\n\u0010\n\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\n\u0010\f\u001a\u00020\rX\u008a\u008e\u0002²\u0006\n\u0010\u000e\u001a\u00020\u000bX\u008a\u008e\u0002"}, d2 = {"WebSearchDialog", "", "initial", "Lcom/wangzan101/mika/settings/WebSearchConfig;", "onDismiss", "Lkotlin/Function0;", "onSave", "Lkotlin/Function1;", "(Lcom/wangzan101/mika/settings/WebSearchConfig;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "app_release", PocketGuardManager.ENABLED, "", "provider", "Lcom/wangzan101/mika/core/search/WebSearchProvider;", "tried"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class WebSearchSettingsKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WebSearchDialog$lambda$14(WebSearchConfig webSearchConfig, Function0 function0, Function1 function1, int i, Composer composer, int i2) {
        WebSearchDialog(webSearchConfig, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ boolean access$WebSearchDialog$lambda$1(MutableState mutableState) {
        return WebSearchDialog$lambda$1(mutableState);
    }

    public static final /* synthetic */ WebSearchProvider access$WebSearchDialog$lambda$4(MutableState mutableState) {
        return WebSearchDialog$lambda$4(mutableState);
    }

    public static final /* synthetic */ boolean access$WebSearchDialog$shows(WebSearchProvider.Problem problem, SnapshotStateMap snapshotStateMap, MutableState mutableState, MutableState mutableState2, WebSearchProvider.Problem problem2) {
        return WebSearchDialog$shows(problem, snapshotStateMap, mutableState, mutableState2, problem2);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00db  */
    public static final void WebSearchDialog(final WebSearchConfig initial, final Function0<Unit> onDismiss, final Function1<? super WebSearchConfig, Unit> onSave, Composer composer, final int i) {
        int i2;
        Object obj;
        Intrinsics.checkNotNullParameter(initial, "initial");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(onSave, "onSave");
        Composer composerStartRestartGroup = composer.startRestartGroup(1267076584);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(initial) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onDismiss) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onSave) ? 256 : 128;
        }
        int i3 = i2;
        if ((i3 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1267076584, i3, -1, "com.wangzan101.mika.settings.ui.WebSearchDialog (WebSearchSettings.kt:117)");
            }
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged = composerStartRestartGroup.changed(initial);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(initial.getEnabled()), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged2 = composerStartRestartGroup.changed(initial);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(initial.getProvider(), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            MutableState mutableState2 = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged3 = composerStartRestartGroup.changed(initial);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChanged3) {
                SnapshotStateMap snapshotStateMapMutableStateMapOf = SnapshotStateKt.mutableStateMapOf();
                snapshotStateMapMutableStateMapOf.putAll(initial.getEntries());
                composerStartRestartGroup.updateRememberedValue(snapshotStateMapMutableStateMapOf);
                obj = snapshotStateMapMutableStateMapOf;
            } else {
                obj = objRememberedValue3;
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    SnapshotStateMap snapshotStateMapMutableStateMapOf2 = SnapshotStateKt.mutableStateMapOf();
                    snapshotStateMapMutableStateMapOf2.putAll(initial.getEntries());
                    composerStartRestartGroup.updateRememberedValue(snapshotStateMapMutableStateMapOf2);
                    obj = snapshotStateMapMutableStateMapOf2;
                }
            }
            SnapshotStateMap snapshotStateMap = (SnapshotStateMap) obj;
            composerStartRestartGroup.endReplaceGroup();
            GroundingStatus grounding = initial.getGrounding();
            WebSearchEntry webSearchEntry = (WebSearchEntry) snapshotStateMap.get(WebSearchDialog$lambda$4(mutableState2));
            if (webSearchEntry == null) {
                webSearchEntry = new WebSearchEntry(null, null, 3, null);
            }
            WebSearchEntry webSearchEntry2 = webSearchEntry;
            WebSearchConfig webSearchConfig = new WebSearchConfig(WebSearchDialog$lambda$1(mutableState), WebSearchDialog$lambda$4(mutableState2), snapshotStateMap.toMap(), grounding);
            WebSearchProvider.Problem problem = webSearchConfig.getProblem();
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged4 = composerStartRestartGroup.changed(initial);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChanged4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            MutableState mutableState3 = (MutableState) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged5 = composerStartRestartGroup.changed(initial);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (zChanged5 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt.mutableStateMapOf();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            SnapshotStateMap snapshotStateMap2 = (SnapshotStateMap) objRememberedValue5;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = new FocusRequester();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            FocusRequester focusRequester = (FocusRequester) objRememberedValue6;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = new FocusRequester();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            FocusRequester focusRequester2 = (FocusRequester) objRememberedValue7;
            composerStartRestartGroup.endReplaceGroup();
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            DialogKt.MikaDialog(onDismiss, null, ComposableSingletons$WebSearchSettingsKt.INSTANCE.m8519getLambda$389894177$app_release(), ComposableLambdaKt.rememberComposableLambda(1962894654, true, new AnonymousClass1(grounding, webSearchEntry2, focusRequester, snapshotStateMap, mutableState2, snapshotStateMap2, focusRequester2, mutableState, mutableState3, problem, (Context) objConsume), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(20716189, true, new AnonymousClass2(problem, onSave, webSearchConfig, mutableState3, focusRequester2, focusRequester), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1921462276, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.WebSearchSettingsKt.WebSearchDialog.3
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i4) {
                    if ((i4 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1921462276, i4, -1, "com.wangzan101.mika.settings.ui.WebSearchDialog.<anonymous> (WebSearchSettings.kt:271)");
                    }
                    ButtonKt.TextButton(onDismiss, null, false, null, null, null, null, null, null, ComposableSingletons$WebSearchSettingsKt.INSTANCE.getLambda$1469770847$app_release(), composer2, LZMA2Options.DICT_SIZE_MAX, 510);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), null, composerStartRestartGroup, ((i3 >> 3) & 14) | 224640, 66);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.WebSearchSettingsKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return WebSearchSettingsKt.WebSearchDialog$lambda$14(initial, onDismiss, onSave, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean WebSearchDialog$lambda$1(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void WebSearchDialog$lambda$2(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WebSearchProvider WebSearchDialog$lambda$4(MutableState<WebSearchProvider> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void WebSearchDialog$lambda$10(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean WebSearchDialog$lambda$9(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean WebSearchDialog$shows(WebSearchProvider.Problem problem, SnapshotStateMap<Pair<WebSearchProvider, WebSearchProvider.Problem>, Boolean> snapshotStateMap, MutableState<Boolean> mutableState, MutableState<WebSearchProvider> mutableState2, WebSearchProvider.Problem problem2) {
        return problem == problem2 && (WebSearchDialog$lambda$9(mutableState) || Intrinsics.areEqual((Object) snapshotStateMap.get(TuplesKt.to(WebSearchDialog$lambda$4(mutableState2), problem2)), (Object) true));
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.WebSearchSettingsKt$WebSearchDialog$1, reason: invalid class name */
    /* JADX INFO: compiled from: WebSearchSettings.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Context $context;
        final /* synthetic */ MutableState<Boolean> $enabled$delegate;
        final /* synthetic */ FocusRequester $endpointFocus;
        final /* synthetic */ SnapshotStateMap<WebSearchProvider, WebSearchEntry> $entries;
        final /* synthetic */ WebSearchEntry $entry;
        final /* synthetic */ GroundingStatus $grounding;
        final /* synthetic */ FocusRequester $keyFocus;
        final /* synthetic */ WebSearchProvider.Problem $problem;
        final /* synthetic */ MutableState<WebSearchProvider> $provider$delegate;
        final /* synthetic */ SnapshotStateMap<Pair<WebSearchProvider, WebSearchProvider.Problem>, Boolean> $touched;
        final /* synthetic */ MutableState<Boolean> $tried$delegate;

        AnonymousClass1(GroundingStatus groundingStatus, WebSearchEntry webSearchEntry, FocusRequester focusRequester, SnapshotStateMap<WebSearchProvider, WebSearchEntry> snapshotStateMap, MutableState<WebSearchProvider> mutableState, SnapshotStateMap<Pair<WebSearchProvider, WebSearchProvider.Problem>, Boolean> snapshotStateMap2, FocusRequester focusRequester2, MutableState<Boolean> mutableState2, MutableState<Boolean> mutableState3, WebSearchProvider.Problem problem, Context context) {
            this.$grounding = groundingStatus;
            this.$entry = webSearchEntry;
            this.$endpointFocus = focusRequester;
            this.$entries = snapshotStateMap;
            this.$provider$delegate = mutableState;
            this.$touched = snapshotStateMap2;
            this.$keyFocus = focusRequester2;
            this.$enabled$delegate = mutableState2;
            this.$tried$delegate = mutableState3;
            this.$problem = problem;
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:19:0x0038  */
        public static final Unit invoke$lambda$15$lambda$2$lambda$1$lambda$0(GroundingStatus groundingStatus, SnapshotStateMap snapshotStateMap, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, boolean z) {
            if (!WebSearchSettingsKt.WebSearchDialog$lambda$1(mutableState) && z && groundingStatus.getAvailable()) {
                if (WebSearchSettingsKt.WebSearchDialog$lambda$4(mutableState2) == WebSearchProvider.Google) {
                    WebSearchSettingsKt.WebSearchDialog$lambda$5(mutableState2, WebSearchProvider.Google);
                    WebSearchSettingsKt.WebSearchDialog$lambda$10(mutableState3, false);
                } else if (WebSearchSettingsKt.WebSearchDialog$lambda$4(mutableState2) == WebSearchProvider.You) {
                    WebSearchEntry webSearchEntry = (WebSearchEntry) snapshotStateMap.get(WebSearchProvider.You);
                    String apiKey = webSearchEntry != null ? webSearchEntry.getApiKey() : null;
                    if (apiKey == null || StringsKt.isBlank(apiKey)) {
                        WebSearchSettingsKt.WebSearchDialog$lambda$5(mutableState2, WebSearchProvider.Google);
                        WebSearchSettingsKt.WebSearchDialog$lambda$10(mutableState3, false);
                    }
                }
            }
            WebSearchSettingsKt.WebSearchDialog$lambda$2(mutableState, z);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$15$lambda$6$lambda$5$lambda$4(GroundingStatus groundingStatus, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, boolean z) {
            if (!z || !groundingStatus.getAvailable()) {
                if (!z && WebSearchSettingsKt.WebSearchDialog$lambda$4(mutableState2) == WebSearchProvider.Google) {
                    WebSearchSettingsKt.WebSearchDialog$lambda$2(mutableState, false);
                }
            } else {
                WebSearchSettingsKt.WebSearchDialog$lambda$2(mutableState, true);
                WebSearchSettingsKt.WebSearchDialog$lambda$5(mutableState2, WebSearchProvider.Google);
                WebSearchSettingsKt.WebSearchDialog$lambda$10(mutableState3, false);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$15$lambda$8$lambda$7(SnapshotStateMap snapshotStateMap, WebSearchEntry webSearchEntry, SnapshotStateMap snapshotStateMap2, MutableState mutableState, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            snapshotStateMap.put(WebSearchSettingsKt.WebSearchDialog$lambda$4(mutableState), WebSearchEntry.copy$default(webSearchEntry, it, null, 2, null));
            snapshotStateMap2.put(TuplesKt.to(WebSearchSettingsKt.WebSearchDialog$lambda$4(mutableState), WebSearchProvider.Problem.Endpoint), true);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$15$lambda$10$lambda$9(SnapshotStateMap snapshotStateMap, WebSearchEntry webSearchEntry, SnapshotStateMap snapshotStateMap2, MutableState mutableState, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            snapshotStateMap.put(WebSearchSettingsKt.WebSearchDialog$lambda$4(mutableState), WebSearchEntry.copy$default(webSearchEntry, null, it, 1, null));
            snapshotStateMap2.put(TuplesKt.to(WebSearchSettingsKt.WebSearchDialog$lambda$4(mutableState), WebSearchProvider.Problem.Key), true);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$15$lambda$14$lambda$13$lambda$12(ColumnScope columnScope, Context context, String str) {
            try {
                Result.Companion companion = Result.INSTANCE;
                MainActivityKt.openInBrowser(context, str);
                Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            return Unit.INSTANCE;
        }

        /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v24 ??, still in use, count: 1, list:
              (r1v24 ?? I:java.lang.Object) from 0x027e: INVOKE (r72v0 ?? I:androidx.compose.runtime.Composer), (r1v24 ?? I:java.lang.Object) INTERFACE call: androidx.compose.runtime.Composer.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:351)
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
            jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v24 ??, still in use, count: 1, list:
              (r1v24 ?? I:java.lang.Object) from 0x027e: INVOKE (r72v0 ?? I:androidx.compose.runtime.Composer), (r1v24 ?? I:java.lang.Object) INTERFACE call: androidx.compose.runtime.Composer.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:351)
            	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
            	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
            	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
            	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
            	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
            */
        /*  JADX ERROR: Method generation error
            jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r72v0 ??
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
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.WebSearchSettingsKt$WebSearchDialog$2, reason: invalid class name */
    /* JADX INFO: compiled from: WebSearchSettings.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass2 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ WebSearchConfig $config;
        final /* synthetic */ FocusRequester $endpointFocus;
        final /* synthetic */ FocusRequester $keyFocus;
        final /* synthetic */ Function1<WebSearchConfig, Unit> $onSave;
        final /* synthetic */ WebSearchProvider.Problem $problem;
        final /* synthetic */ MutableState<Boolean> $tried$delegate;

        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.WebSearchSettingsKt$WebSearchDialog$2$WhenMappings */
        /* JADX INFO: compiled from: WebSearchSettings.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[WebSearchProvider.Problem.values().length];
                try {
                    iArr[WebSearchProvider.Problem.Key.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[WebSearchProvider.Problem.Endpoint.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[WebSearchProvider.Problem.UnsupportedProvider.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(WebSearchProvider.Problem problem, Function1<? super WebSearchConfig, Unit> function1, WebSearchConfig webSearchConfig, MutableState<Boolean> mutableState, FocusRequester focusRequester, FocusRequester focusRequester2) {
            this.$problem = problem;
            this.$onSave = function1;
            this.$config = webSearchConfig;
            this.$tried$delegate = mutableState;
            this.$keyFocus = focusRequester;
            this.$endpointFocus = focusRequester2;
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
                ComposerKt.traceEventStart(20716189, i, -1, "com.wangzan101.mika.settings.ui.WebSearchDialog.<anonymous> (WebSearchSettings.kt:255)");
            }
            composer.startReplaceGroup(-1224400529);
            WebSearchProvider.Problem problem = this.$problem;
            boolean zChanged = composer.changed(problem != null ? problem.ordinal() : -1) | composer.changed(this.$onSave) | composer.changedInstance(this.$config) | composer.changed(this.$tried$delegate);
            final WebSearchProvider.Problem problem2 = this.$problem;
            final Function1<WebSearchConfig, Unit> function1 = this.$onSave;
            final WebSearchConfig webSearchConfig = this.$config;
            final MutableState<Boolean> mutableState = this.$tried$delegate;
            final FocusRequester focusRequester = this.$keyFocus;
            final FocusRequester focusRequester2 = this.$endpointFocus;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.WebSearchSettingsKt$WebSearchDialog$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WebSearchSettingsKt.AnonymousClass2.invoke$lambda$2$lambda$1(problem2, function1, webSearchConfig, mutableState, focusRequester, focusRequester2);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "web-search-save"), false, null, null, null, null, null, null, ComposableSingletons$WebSearchSettingsKt.INSTANCE.m8521getLambda$883017984$app_release(), composer, 805306416, TarConstants.XSTAR_MAGIC_OFFSET);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(WebSearchProvider.Problem problem, Function1 function1, WebSearchConfig webSearchConfig, MutableState mutableState, FocusRequester focusRequester, FocusRequester focusRequester2) {
            Object objM9749constructorimpl;
            int i = -1;
            if ((problem == null ? -1 : WhenMappings.$EnumSwitchMapping$0[problem.ordinal()]) != -1) {
                WebSearchSettingsKt.WebSearchDialog$lambda$10(mutableState, true);
                try {
                    Result.Companion companion = Result.INSTANCE;
                    if (problem != null) {
                        i = WhenMappings.$EnumSwitchMapping$0[problem.ordinal()];
                    }
                    if (i == 1) {
                        focusRequester.requestFocus();
                    } else if (i == 2) {
                        focusRequester2.requestFocus();
                    } else if (i != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
                Result.m9748boximpl(objM9749constructorimpl);
            } else {
                function1.invoke(webSearchConfig);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void WebSearchDialog$lambda$5(MutableState<WebSearchProvider> mutableState, WebSearchProvider webSearchProvider) {
        mutableState.setValue(webSearchProvider);
    }
}

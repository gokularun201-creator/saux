package com.wangzan101.mika.cap.phone.a11y;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.R;
import com.wangzan101.mika.settings.AppAccessStore;
import com.wangzan101.mika.ui.theme.ThemeKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: ScreenShareConsent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a.\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0080@¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"requestScreenShare", "", NotificationCompat.CATEGORY_SERVICE, "Lcom/wangzan101/mika/cap/phone/a11y/ScreenAccessibility;", "store", "Lcom/wangzan101/mika/settings/AppAccessStore;", "pkg", "", "label", "(Lcom/wangzan101/mika/cap/phone/a11y/ScreenAccessibility;Lcom/wangzan101/mika/settings/AppAccessStore;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ScreenShareConsentKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestScreenShare$lambda$1$finish(CancellableContinuation<? super Boolean> cancellableContinuation, Ref.ObjectRef<OverlayWindow> objectRef, AutoCloseable autoCloseable, String str, AppAccessStore appAccessStore, int i) throws Exception {
        Object objM9749constructorimpl;
        if (cancellableContinuation.isActive()) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(Boolean.valueOf(ShareChoiceKt.applyShareChoice(i, str, appAccessStore)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = false;
            }
            boolean zBooleanValue = ((Boolean) objM9749constructorimpl).booleanValue();
            OverlayWindow overlayWindow = objectRef.element;
            if (overlayWindow != null) {
                overlayWindow.close();
            }
            autoCloseable.close();
            Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
            Result.Companion companion3 = Result.INSTANCE;
            cancellableContinuation.resumeWith(Result.m9749constructorimpl(boolValueOf));
        }
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [T, com.wangzan101.mika.cap.phone.a11y.OverlayWindow] */
    public static final Object requestScreenShare(ScreenAccessibility screenAccessibility, final AppAccessStore appAccessStore, final String str, final String str2, Continuation<? super Boolean> continuation) throws Exception {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
        final AutoCloseable autoCloseableProtectUi = appAccessStore.protectUi();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = OverlayHost.open$default(screenAccessibility.overlays(), new OverlayPlacement(17, 0, 0, 6, null), new Function0<Unit>() { // from class: com.wangzan101.mika.cap.phone.a11y.ScreenShareConsentKt$requestScreenShare$2$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws Exception {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() throws Exception {
                ScreenShareConsentKt.requestScreenShare$lambda$1$finish(cancellableContinuationImpl2, objectRef, autoCloseableProtectUi, str, appAccessStore, 0);
            }
        }, false, false, ComposableLambdaKt.composableLambdaInstance(-1692536937, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.cap.phone.a11y.ScreenShareConsentKt$requestScreenShare$2$2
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
                    ComposerKt.traceEventStart(-1692536937, i, -1, "com.wangzan101.mika.cap.phone.a11y.requestScreenShare.<anonymous>.<anonymous> (ScreenShareConsent.kt:31)");
                }
                final String str3 = str2;
                final CancellableContinuation<Boolean> cancellableContinuation = cancellableContinuationImpl2;
                final Ref.ObjectRef<OverlayWindow> objectRef2 = objectRef;
                final AutoCloseable autoCloseable = autoCloseableProtectUi;
                final String str4 = str;
                final AppAccessStore appAccessStore2 = appAccessStore;
                ThemeKt.MikaTheme(false, null, false, ComposableLambdaKt.rememberComposableLambda(-1353116914, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.cap.phone.a11y.ScreenShareConsentKt$requestScreenShare$2$2.1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i2) {
                        if ((i2 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1353116914, i2, -1, "com.wangzan101.mika.cap.phone.a11y.requestScreenShare.<anonymous>.<anonymous>.<anonymous> (ScreenShareConsent.kt:32)");
                        }
                        final String str5 = str3;
                        final CancellableContinuation<Boolean> cancellableContinuation2 = cancellableContinuation;
                        final Ref.ObjectRef<OverlayWindow> objectRef3 = objectRef2;
                        final AutoCloseable autoCloseable2 = autoCloseable;
                        final String str6 = str4;
                        final AppAccessStore appAccessStore3 = appAccessStore2;
                        SurfaceKt.m2225SurfaceT9BRK9s(null, null, 0L, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(1765629225, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.cap.phone.a11y.ScreenShareConsentKt.requestScreenShare.2.2.1.1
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
                                    ComposerKt.traceEventStart(1765629225, i3, -1, "com.wangzan101.mika.cap.phone.a11y.requestScreenShare.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ScreenShareConsent.kt:32)");
                                }
                                Modifier modifierM683padding3ABfNKs = PaddingKt.m683padding3ABfNKs(SizeKt.m735widthInVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(340), 1, null), Dp.m6302constructorimpl(20));
                                String str7 = str5;
                                final CancellableContinuation<Boolean> cancellableContinuation3 = cancellableContinuation2;
                                final Ref.ObjectRef<OverlayWindow> objectRef4 = objectRef3;
                                final AutoCloseable autoCloseable3 = autoCloseable2;
                                final String str8 = str6;
                                final AppAccessStore appAccessStore4 = appAccessStore3;
                                ComposerKt.sourceInformationMarkerStart(composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, 0);
                                ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierM683padding3ABfNKs);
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
                                TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.appaccess_share_title, new Object[]{str7}, composer3, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                                TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.appaccess_share_body, composer3, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                                ButtonKt.TextButton(new Function0<Unit>() { // from class: com.wangzan101.mika.cap.phone.a11y.ScreenShareConsentKt$requestScreenShare$2$2$1$1$1$1
                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Unit invoke() throws Exception {
                                        invoke2();
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2() throws Exception {
                                        ScreenShareConsentKt.requestScreenShare$lambda$1$finish(cancellableContinuation3, objectRef4, autoCloseable3, str8, appAccessStore4, 1);
                                    }
                                }, null, false, null, null, null, null, null, null, ComposableSingletons$ScreenShareConsentKt.INSTANCE.getLambda$294370774$app_release(), composer3, LZMA2Options.DICT_SIZE_MAX, 510);
                                ButtonKt.TextButton(new Function0<Unit>() { // from class: com.wangzan101.mika.cap.phone.a11y.ScreenShareConsentKt$requestScreenShare$2$2$1$1$1$2
                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Unit invoke() throws Exception {
                                        invoke2();
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2() throws Exception {
                                        ScreenShareConsentKt.requestScreenShare$lambda$1$finish(cancellableContinuation3, objectRef4, autoCloseable3, str8, appAccessStore4, 2);
                                    }
                                }, null, false, null, null, null, null, null, null, ComposableSingletons$ScreenShareConsentKt.INSTANCE.getLambda$185127615$app_release(), composer3, LZMA2Options.DICT_SIZE_MAX, 510);
                                ButtonKt.TextButton(new Function0<Unit>() { // from class: com.wangzan101.mika.cap.phone.a11y.ScreenShareConsentKt$requestScreenShare$2$2$1$1$1$3
                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Unit invoke() throws Exception {
                                        invoke2();
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2() throws Exception {
                                        ScreenShareConsentKt.requestScreenShare$lambda$1$finish(cancellableContinuation3, objectRef4, autoCloseable3, str8, appAccessStore4, 0);
                                    }
                                }, null, false, null, null, null, null, null, null, ComposableSingletons$ScreenShareConsentKt.INSTANCE.m7012getLambda$245218658$app_release(), composer3, LZMA2Options.DICT_SIZE_MAX, 510);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer2, 54), composer2, 12582912, 127);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), composer, 3072, 7);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }), 12, null);
        if (objectRef.element == 0) {
            requestScreenShare$lambda$1$finish(cancellableContinuationImpl2, objectRef, autoCloseableProtectUi, str, appAccessStore, 0);
        }
        cancellableContinuationImpl2.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: com.wangzan101.mika.cap.phone.a11y.ScreenShareConsentKt$requestScreenShare$2$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) throws Exception {
                invoke2(th);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th) throws Exception {
                OverlayWindow overlayWindow = objectRef.element;
                if (overlayWindow != null) {
                    overlayWindow.close();
                }
                autoCloseableProtectUi.close();
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}

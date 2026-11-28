package com.wangzan101.mika.browser.ui;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.format.Formatter;
import android.widget.Toast;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.ModalBottomSheetKt;
import androidx.compose.material3.SheetState;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import com.wangzan101.mika.R;
import com.wangzan101.mika.browser.BrowserDownload;
import com.wangzan101.mika.browser.BrowserDownloads;
import com.wangzan101.mika.core.proactive.LearnBuffer;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.ui.components.DialogKt;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.ui.theme.MikaShapes;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.ui.theme.MikaType;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: BrowserDownloadsSheet.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\u001a#\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001aU\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010\u0010\u001a+\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010\u0017\u001a\u0018\u0010\u0018\u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002\u001a\"\u0010\u0019\u001a\u0004\u0018\u00010\u00152\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH\u0002\u001a\"\u0010\u001a\u001a\u0004\u0018\u00010\u00152\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH\u0002¨\u0006\u001b²\u0006\u0010\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001dX\u008a\u008e\u0002²\u0006\n\u0010\u001e\u001a\u00020\u001fX\u008a\u008e\u0002²\u0006\f\u0010 \u001a\u0004\u0018\u00010\u000bX\u008a\u008e\u0002"}, d2 = {"DownloadsSheet", "", "downloads", "Lcom/wangzan101/mika/browser/BrowserDownloads;", "onDismiss", "Lkotlin/Function0;", "(Lcom/wangzan101/mika/browser/BrowserDownloads;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "DownloadRow", "context", "Landroid/content/Context;", "item", "Lcom/wangzan101/mika/browser/BrowserDownload;", "onOpen", "onShare", "onCancel", "onDelete", "(Landroid/content/Context;Lcom/wangzan101/mika/browser/BrowserDownload;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "SheetAction", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "label", "", "onClick", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "statusText", "openDownload", "shareDownload", "app_release", "items", "", "loaded", "", "deleting"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class BrowserDownloadsSheetKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DownloadRow$lambda$20(Context context, BrowserDownload browserDownload, Function0 function0, Function0 function1, Function0 function2, Function0 function3, int i, Composer composer, int i2) {
        DownloadRow(context, browserDownload, function0, function1, function2, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DownloadsSheet$lambda$15(BrowserDownloads browserDownloads, Function0 function0, int i, Composer composer, int i2) {
        DownloadsSheet(browserDownloads, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SheetAction$lambda$22(ImageVector imageVector, String str, Function0 function0, int i, Composer composer, int i2) {
        SheetAction(imageVector, str, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void DownloadsSheet(final BrowserDownloads downloads, Function0<Unit> onDismiss, Composer composer, int i) {
        int i2;
        Composer composer2;
        final int i3;
        final Function0<Unit> function0;
        final MutableState mutableState;
        Intrinsics.checkNotNullParameter(downloads, "downloads");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1119961608);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(downloads) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onDismiss) ? 32 : 16;
        }
        int i4 = i2;
        if ((i4 & 19) != 18 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1119961608, i4, -1, "com.wangzan101.mika.browser.ui.DownloadsSheet (BrowserDownloadsSheet.kt:65)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Context context = (Context) objConsume;
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState2 = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            MutableState mutableState3 = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            MutableState mutableState4 = (MutableState) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(context);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.browser.ui.BrowserDownloadsSheetKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BrowserDownloadsSheetKt.DownloadsSheet$lambda$10$lambda$9(context, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            Function1 function1 = (Function1) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            Unit unit = Unit.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(-1746271574);
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(downloads);
            BrowserDownloadsSheetKt$DownloadsSheet$1$1 browserDownloadsSheetKt$DownloadsSheet$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || browserDownloadsSheetKt$DownloadsSheet$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                browserDownloadsSheetKt$DownloadsSheet$1$1RememberedValue = new BrowserDownloadsSheetKt$DownloadsSheet$1$1(downloads, mutableState2, mutableState3, null);
                composerStartRestartGroup.updateRememberedValue(browserDownloadsSheetKt$DownloadsSheet$1$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) browserDownloadsSheetKt$DownloadsSheet$1$1RememberedValue, composerStartRestartGroup, 6);
            SheetState sheetStateRememberModalBottomSheetState = ModalBottomSheetKt.rememberModalBottomSheetState(true, null, composerStartRestartGroup, 6, 2);
            long surface = colors.getSurface();
            composer2 = composerStartRestartGroup;
            i3 = i;
            function0 = onDismiss;
            ModalBottomSheetKt.m1924ModalBottomSheetdYc4hso(onDismiss, null, sheetStateRememberModalBottomSheetState, 0.0f, MikaShapes.INSTANCE.getSheetTop(), surface, 0L, 0.0f, 0L, null, null, null, ComposableLambdaKt.rememberComposableLambda(2132139029, true, new AnonymousClass2(colors, mutableState3, mutableState2, context, downloads, function1, mutableState4), composerStartRestartGroup, 54), composer2, ((i4 >> 3) & 14) | CpioConstants.C_ISBLK, 384, 4042);
            final BrowserDownload browserDownloadDownloadsSheet$lambda$7 = DownloadsSheet$lambda$7(mutableState4);
            if (browserDownloadDownloadsSheet$lambda$7 != null) {
                composer2.startReplaceGroup(5004770);
                Object objRememberedValue5 = composer2.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    mutableState = mutableState4;
                    objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserDownloadsSheetKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserDownloadsSheetKt.DownloadsSheet$lambda$14$lambda$13$lambda$12(mutableState);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue5);
                } else {
                    mutableState = mutableState4;
                }
                composer2.endReplaceGroup();
                DialogKt.MikaDialog((Function0) objRememberedValue5, null, ComposableSingletons$BrowserDownloadsSheetKt.INSTANCE.m6794getLambda$880657524$app_release(), ComposableLambdaKt.rememberComposableLambda(126265165, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.browser.ui.BrowserDownloadsSheetKt$DownloadsSheet$3$2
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
                            ComposerKt.traceEventStart(126265165, i5, -1, "com.wangzan101.mika.browser.ui.DownloadsSheet.<anonymous>.<anonymous> (BrowserDownloadsSheet.kt:121)");
                        }
                        TextKt.m2375Text4IGK_g(browserDownloadDownloadsSheet$lambda$7.getTitle(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer2, 54), ComposableLambdaKt.rememberComposableLambda(1133187854, true, new BrowserDownloadsSheetKt$DownloadsSheet$3$3(downloads, browserDownloadDownloadsSheet$lambda$7, mutableState2, mutableState), composer2, 54), ComposableLambdaKt.rememberComposableLambda(2140110543, true, new BrowserDownloadsSheetKt$DownloadsSheet$3$4(mutableState), composer2, 54), null, composer2, 224646, 66);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            function0 = onDismiss;
            composer2 = composerStartRestartGroup;
            i3 = i;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.browser.ui.BrowserDownloadsSheetKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BrowserDownloadsSheetKt.DownloadsSheet$lambda$15(downloads, function0, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<BrowserDownload> DownloadsSheet$lambda$1(MutableState<List<BrowserDownload>> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean DownloadsSheet$lambda$4(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DownloadsSheet$lambda$5(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final BrowserDownload DownloadsSheet$lambda$7(MutableState<BrowserDownload> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DownloadsSheet$lambda$10$lambda$9(Context context, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Toast.makeText(context, it, 0).show();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.browser.ui.BrowserDownloadsSheetKt$DownloadsSheet$2, reason: invalid class name */
    /* JADX INFO: compiled from: BrowserDownloadsSheet.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ MikaColors $c;
        final /* synthetic */ Context $context;
        final /* synthetic */ MutableState<BrowserDownload> $deleting$delegate;
        final /* synthetic */ BrowserDownloads $downloads;
        final /* synthetic */ MutableState<List<BrowserDownload>> $items$delegate;
        final /* synthetic */ MutableState<Boolean> $loaded$delegate;
        final /* synthetic */ Function1<String, Unit> $toast;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(MikaColors mikaColors, MutableState<Boolean> mutableState, MutableState<List<BrowserDownload>> mutableState2, Context context, BrowserDownloads browserDownloads, Function1<? super String, Unit> function1, MutableState<BrowserDownload> mutableState3) {
            this.$c = mikaColors;
            this.$loaded$delegate = mutableState;
            this.$items$delegate = mutableState2;
            this.$context = context;
            this.$downloads = browserDownloads;
            this.$toast = function1;
            this.$deleting$delegate = mutableState3;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$13$lambda$12$lambda$11$lambda$2$lambda$1(Context context, BrowserDownloads browserDownloads, BrowserDownload browserDownload, Function1 function1) {
            String strOpenDownload = BrowserDownloadsSheetKt.openDownload(context, browserDownloads, browserDownload);
            if (strOpenDownload != null) {
                function1.invoke(strOpenDownload);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$13$lambda$12$lambda$11$lambda$5$lambda$4(Context context, BrowserDownloads browserDownloads, BrowserDownload browserDownload, Function1 function1) {
            String strShareDownload = BrowserDownloadsSheetKt.shareDownload(context, browserDownloads, browserDownload);
            if (strShareDownload != null) {
                function1.invoke(strShareDownload);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$13$lambda$12$lambda$11$lambda$8$lambda$7(BrowserDownloads browserDownloads, BrowserDownload browserDownload, MutableState mutableState) {
            browserDownloads.remove(browserDownload.getId());
            List listDownloadsSheet$lambda$1 = BrowserDownloadsSheetKt.DownloadsSheet$lambda$1(mutableState);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listDownloadsSheet$lambda$1) {
                if (((BrowserDownload) obj).getId() != browserDownload.getId()) {
                    arrayList.add(obj);
                }
            }
            BrowserDownloadsSheetKt.DownloadsSheet$lambda$2(mutableState, arrayList);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9(BrowserDownload browserDownload, MutableState mutableState) {
            BrowserDownloadsSheetKt.DownloadsSheet$lambda$8(mutableState, browserDownload);
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope ModalBottomSheet, Composer composer, int i) {
            final MutableState<List<BrowserDownload>> mutableState;
            final MutableState<BrowserDownload> mutableState2;
            Intrinsics.checkNotNullParameter(ModalBottomSheet, "$this$ModalBottomSheet");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2132139029, i, -1, "com.wangzan101.mika.browser.ui.DownloadsSheet.<anonymous> (BrowserDownloadsSheet.kt:87)");
            }
            Modifier modifierTestTag = TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(WindowInsetsPadding_androidKt.navigationBarsPadding(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null)), 0.0f, 0.0f, 0.0f, Dp.m6302constructorimpl(8), 7, null), "browser-downloads");
            MikaColors mikaColors = this.$c;
            MutableState<Boolean> mutableState3 = this.$loaded$delegate;
            MutableState<List<BrowserDownload>> mutableState4 = this.$items$delegate;
            Context context = this.$context;
            BrowserDownloads browserDownloads = this.$downloads;
            Function1<String, Unit> function1 = this.$toast;
            MutableState<BrowserDownload> mutableState5 = this.$deleting$delegate;
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierTestTag);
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
            String strTr = UiTextKt.tr(R.string.browser_downloads, new Object[0]);
            Modifier.Companion companion = Modifier.INSTANCE;
            float f = 20;
            float fM6302constructorimpl = Dp.m6302constructorimpl(f);
            float fM6302constructorimpl2 = Dp.m6302constructorimpl(f);
            float f2 = 4;
            Function1<String, Unit> function2 = function1;
            MutableState<BrowserDownload> mutableState6 = mutableState5;
            BrowserDownloads browserDownloads2 = browserDownloads;
            Context context2 = context;
            MutableState<List<BrowserDownload>> mutableState7 = mutableState4;
            TextKt.m2375Text4IGK_g(strTr, PaddingKt.m686paddingqDBjuR0(companion, fM6302constructorimpl, Dp.m6302constructorimpl(f2), fM6302constructorimpl2, Dp.m6302constructorimpl(10)), mikaColors.getInk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getTitle(), composer, 0, 1572864, 65528);
            composer.startReplaceGroup(75642000);
            if (BrowserDownloadsSheetKt.DownloadsSheet$lambda$4(mutableState3) && BrowserDownloadsSheetKt.DownloadsSheet$lambda$1(mutableState7).isEmpty()) {
                TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.browser_download_empty, new Object[0]), PaddingKt.m684paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(16)), mikaColors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composer, 48, 1572864, 65528);
            }
            composer.endReplaceGroup();
            Modifier modifierVerticalScroll$default = ScrollKt.verticalScroll$default(SizeKt.m716heightInVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(480), 1, null), ScrollKt.rememberScrollState(0, composer, 0, 1), false, null, false, 14, null);
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierVerticalScroll$default);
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
            Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            composer.startReplaceGroup(250026242);
            int i2 = 0;
            for (Object obj : BrowserDownloadsSheetKt.DownloadsSheet$lambda$1(mutableState7)) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                final BrowserDownload browserDownload = (BrowserDownload) obj;
                composer.startReplaceGroup(250027147);
                if (i2 > 0) {
                    RowsKt.m9158HairlinekHDZbjc(Dp.m6302constructorimpl(f), composer, 6, 0);
                }
                composer.endReplaceGroup();
                composer.startReplaceGroup(-1224400529);
                final Context context3 = context2;
                final BrowserDownloads browserDownloads3 = browserDownloads2;
                final Function1<String, Unit> function3 = function2;
                boolean zChangedInstance = composer.changedInstance(context3) | composer.changedInstance(browserDownloads3) | composer.changed(browserDownload) | composer.changed(function3);
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserDownloadsSheetKt$DownloadsSheet$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserDownloadsSheetKt.AnonymousClass2.invoke$lambda$13$lambda$12$lambda$11$lambda$2$lambda$1(context3, browserDownloads3, browserDownload, function3);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                Function0 function0 = (Function0) objRememberedValue;
                composer.endReplaceGroup();
                composer.startReplaceGroup(-1224400529);
                boolean zChangedInstance2 = composer.changedInstance(context3) | composer.changedInstance(browserDownloads3) | composer.changed(browserDownload) | composer.changed(function3);
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserDownloadsSheetKt$DownloadsSheet$2$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserDownloadsSheetKt.AnonymousClass2.invoke$lambda$13$lambda$12$lambda$11$lambda$5$lambda$4(context3, browserDownloads3, browserDownload, function3);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                Function0 function4 = (Function0) objRememberedValue2;
                composer.endReplaceGroup();
                composer.startReplaceGroup(-1746271574);
                boolean zChangedInstance3 = composer.changedInstance(browserDownloads3) | composer.changed(browserDownload);
                Object objRememberedValue3 = composer.rememberedValue();
                if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    mutableState = mutableState7;
                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserDownloadsSheetKt$DownloadsSheet$2$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserDownloadsSheetKt.AnonymousClass2.invoke$lambda$13$lambda$12$lambda$11$lambda$8$lambda$7(browserDownloads3, browserDownload, mutableState);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue3);
                } else {
                    mutableState = mutableState7;
                }
                Function0 function5 = (Function0) objRememberedValue3;
                composer.endReplaceGroup();
                composer.startReplaceGroup(-1633490746);
                boolean zChanged = composer.changed(browserDownload);
                Object objRememberedValue4 = composer.rememberedValue();
                if (zChanged || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    mutableState2 = mutableState6;
                    objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.browser.ui.BrowserDownloadsSheetKt$DownloadsSheet$2$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BrowserDownloadsSheetKt.AnonymousClass2.invoke$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9(browserDownload, mutableState2);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue4);
                } else {
                    mutableState2 = mutableState6;
                }
                composer.endReplaceGroup();
                BrowserDownloadsSheetKt.DownloadRow(context3, browserDownload, function0, function4, function5, (Function0) objRememberedValue4, composer, 0);
                i2 = i3;
                context2 = context3;
                browserDownloads2 = browserDownloads3;
                function2 = function3;
                mutableState7 = mutableState;
                mutableState6 = mutableState2;
            }
            composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f2)), composer, 6);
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
    public static final Unit DownloadsSheet$lambda$14$lambda$13$lambda$12(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DownloadRow(final Context context, final BrowserDownload browserDownload, final Function0<Unit> function0, final Function0<Unit> function1, final Function0<Unit> function2, final Function0<Unit> function3, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1836497470);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(context) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(browserDownload) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 2048 : 1024;
        }
        if ((i & CpioConstants.C_ISBLK) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function3) ? 131072 : 65536;
        }
        int i3 = i2;
        if ((74899 & i3) != 74898 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1836497470, i3, -1, "com.wangzan101.mika.browser.ui.DownloadRow (BrowserDownloadsSheet.kt:142)");
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            float f = 12;
            Modifier modifierM686paddingqDBjuR0 = PaddingKt.m686paddingqDBjuR0(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null).then(browserDownload.getDone() ? ClickableKt.m271clickableXHw0xAI$default(Modifier.INSTANCE, false, null, Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c()), function0, 3, null) : Modifier.INSTANCE), Dp.m6302constructorimpl(20), Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM686paddingqDBjuR0);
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
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            float f2 = 8;
            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f2));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, centerVertically, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            Modifier modifierWeight$default = RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWeight$default);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor3);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM3335constructorimpl3 = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            TextKt.m2375Text4IGK_g(browserDownload.getTitle(), (Modifier) null, colors.getInk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composerStartRestartGroup, 0, 1575984, 55290);
            TextKt.m2375Text4IGK_g(statusText(context, browserDownload), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(2), 0.0f, 0.0f, 13, null), browserDownload.getFailed() ? colors.getBad() : colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composerStartRestartGroup, 48, 1575984, 55288);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (browserDownload.getRunning()) {
                composerStartRestartGroup.startReplaceGroup(463233096);
                SheetAction(MikaIcons.INSTANCE.getClose(), UiTextKt.tr(R.string.browser_download_cancel, new Object[0]), function2, composerStartRestartGroup, ((i3 >> 6) & 896) | 6);
                composerStartRestartGroup.endReplaceGroup();
            } else if (browserDownload.getDone()) {
                composerStartRestartGroup.startReplaceGroup(1475432900);
                SheetAction(MikaIcons.INSTANCE.getShare(), UiTextKt.tr(R.string.share, new Object[0]), function1, composerStartRestartGroup, ((i3 >> 3) & 896) | 6);
                SheetAction(MikaIcons.INSTANCE.getTrash(), UiTextKt.tr(R.string.browser_download_delete, new Object[0]), function3, composerStartRestartGroup, ((i3 >> 9) & 896) | 6);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(463243496);
                SheetAction(MikaIcons.INSTANCE.getTrash(), UiTextKt.tr(R.string.browser_download_delete, new Object[0]), function3, composerStartRestartGroup, ((i3 >> 9) & 896) | 6);
                composerStartRestartGroup.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Integer percent = browserDownload.getPercent();
            composerStartRestartGroup.startReplaceGroup(1567236732);
            if (percent != null) {
                Modifier modifierM238backgroundbw27NRU$default = BackgroundKt.m238backgroundbw27NRU$default(ClipKt.clip(SizeKt.m714height3ABfNKs(PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(f2), 0.0f, 0.0f, 13, null), Dp.m6302constructorimpl(3)), MikaShapes.INSTANCE.getMicro()), colors.getFill(), null, 2, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM238backgroundbw27NRU$default);
                Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor4);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM3335constructorimpl4 = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                    composerM3335constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                    composerM3335constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                }
                Updater.m3342setimpl(composerM3335constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                BoxKt.Box(BackgroundKt.m238backgroundbw27NRU$default(SizeKt.fillMaxWidth(SizeKt.fillMaxHeight$default(Modifier.INSTANCE, 0.0f, 1, null), percent.intValue() / 100.0f), colors.getAccent(), null, 2, null), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            }
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.browser.ui.BrowserDownloadsSheetKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BrowserDownloadsSheetKt.DownloadRow$lambda$20(context, browserDownload, function0, function1, function2, function3, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void SheetAction(final ImageVector imageVector, final String str, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(798223151);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(imageVector) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        if ((i2 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(798223151, i2, -1, "com.wangzan101.mika.browser.ui.SheetAction (BrowserDownloadsSheet.kt:176)");
            }
            Modifier modifierM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(ClipKt.clip(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(36)), RoundedCornerShapeKt.getCircleShape()), false, str, Role.m5590boximpl(Role.INSTANCE.m5597getButtono7Vup1c()), function0, 1, null);
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM271clickableXHw0xAI$default);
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
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            IconKt.m1832Iconww6aTOc(imageVector, str, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(17)), MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getInk3(), composerStartRestartGroup, (i2 & 14) | 384 | (i2 & 112), 0);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.browser.ui.BrowserDownloadsSheetKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BrowserDownloadsSheetKt.SheetAction$lambda$22(imageVector, str, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final String statusText(Context context, BrowserDownload browserDownload) {
        if (browserDownload.getDone()) {
            return UiTextKt.tr(R.string.browser_download_done, new Object[0]) + " · " + Formatter.formatFileSize(context, browserDownload.getTotal() > 0 ? browserDownload.getTotal() : browserDownload.getSoFar());
        }
        if (browserDownload.getFailed()) {
            return UiTextKt.tr(R.string.browser_download_failed, new Object[0]);
        }
        if (browserDownload.getPercent() != null) {
            return browserDownload.getPercent() + "% · " + (Formatter.formatFileSize(context, browserDownload.getSoFar()) + LearnBuffer.LINE_BREAK + Formatter.formatFileSize(context, browserDownload.getTotal()));
        }
        return UiTextKt.tr(R.string.browser_download_running, new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:13:0x002f  */
    public static final String openDownload(Context context, BrowserDownloads browserDownloads, BrowserDownload browserDownload) {
        Uri uriContentUri = browserDownloads.contentUri(browserDownload.getId());
        if (uriContentUri == null) {
            return UiTextKt.tr(R.string.browser_download_open_failed, new Object[0]);
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        String mime = browserDownload.getMime();
        if (mime == null) {
            mime = "*/*";
        } else {
            if (StringsKt.isBlank(mime)) {
                mime = null;
            }
            if (mime == null) {
                mime = "*/*";
            }
        }
        Intent intentAddFlags = intent.setDataAndType(uriContentUri, mime).addFlags(1);
        Intrinsics.checkNotNullExpressionValue(intentAddFlags, "addFlags(...)");
        try {
            context.startActivity(intentAddFlags);
            return null;
        } catch (ActivityNotFoundException unused) {
            return UiTextKt.tr(R.string.browser_download_open_failed, new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:13:0x002f  */
    public static final String shareDownload(Context context, BrowserDownloads browserDownloads, BrowserDownload browserDownload) {
        Uri uriContentUri = browserDownloads.contentUri(browserDownload.getId());
        if (uriContentUri == null) {
            return UiTextKt.tr(R.string.browser_download_open_failed, new Object[0]);
        }
        Intent intent = new Intent("android.intent.action.SEND");
        String mime = browserDownload.getMime();
        if (mime == null) {
            mime = "*/*";
        } else {
            if (StringsKt.isBlank(mime)) {
                mime = null;
            }
            if (mime == null) {
                mime = "*/*";
            }
        }
        Intent intentAddFlags = intent.setType(mime).putExtra("android.intent.extra.STREAM", uriContentUri).addFlags(1);
        Intrinsics.checkNotNullExpressionValue(intentAddFlags, "addFlags(...)");
        try {
            context.startActivity(Intent.createChooser(intentAddFlags, null));
            return null;
        } catch (ActivityNotFoundException unused) {
            return UiTextKt.tr(R.string.browser_no_share_app, new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DownloadsSheet$lambda$2(MutableState<List<BrowserDownload>> mutableState, List<BrowserDownload> list) {
        mutableState.setValue(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DownloadsSheet$lambda$8(MutableState<BrowserDownload> mutableState, BrowserDownload browserDownload) {
        mutableState.setValue(browserDownload);
    }
}
